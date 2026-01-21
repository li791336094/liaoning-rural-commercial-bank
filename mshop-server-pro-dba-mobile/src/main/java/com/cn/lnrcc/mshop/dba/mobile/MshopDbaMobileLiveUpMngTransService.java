package com.cn.lnrcc.mshop.dba.mobile;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.dubbo.config.annotation.Reference;
import org.apache.dubbo.config.annotation.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import com.cn.lnrcc.mshop.bean.mobile.TblCustRtimeTakenm;
import com.cn.lnrcc.mshop.config.DbaMobileConfig;
import com.cn.lnrcc.mshop.dba.mobile.base.MshopDbaMobileLiveUpMngTransBaseService;
import com.cn.lnrcc.mshop.plug.redis.CacheInterface;
import com.cn.lnrcc.utils.file.FileUtil;
import com.cn.lnrcc.utils.json.JsonUtil;
import com.cn.lnrcc.utils.zip.ZipUtil;

/**
 * @金信微金融数据层手机端排队管理事务业务层
 * @author 包洪利
 */
@Service(interfaceClass = MshopDbaMobileLiveUpMngTransInterface.class, timeout = 120000)
@Component
@Transactional
public class MshopDbaMobileLiveUpMngTransService extends MshopDbaMobileLiveUpMngTransBaseService implements MshopDbaMobileLiveUpMngTransInterface {

    private final static Logger logger = LoggerFactory.getLogger(MshopDbaMobileLiveUpMngTransService.class);

    /** 数据层--mshop数据层手机端服务群配置 */
    @Autowired
    private DbaMobileConfig dbaMobileConfig;

    /** Redis缓存服务 */
    @Reference(timeout = 120000)
    private CacheInterface cacheInterface;
	
	/**
	 * @根据取号日期删除客户实时取号表信息
	 * @param takenmDate 取号日期
	 * @param delCount 删除数量
	 * @return
	 * @throws Exception
	 */
	public boolean delCustRtimeTakenmTblInfo(String takenmDate, int delCount) throws Exception {
		logger.info("客户实时取号表-删除--业务开始--takenmDate：" + takenmDate);
		// 数据删除结果
        boolean delResult = false;
        // 数据删除-根目录 mshop/appuser/backup
        String rootFilePath = dbaMobileConfig.getDatabackupFilePath();
        // 删除文件前缀--prefix
        String visitFilePrefix = "TBL_CUST_RTIME_TAKENM_DEL_";		
        // step1 如果mshop/appuser/backup/20220823目录下，TBL_CUST_RTIME_TAKENM_DEL_20220823_OK.txt文件存在，当前删除任务跳过
        String okFileName = visitFilePrefix + takenmDate + "_OK.txt";
        // totalDate备份日期的ok文件路径
        String okFilePath = rootFilePath + "/" + takenmDate;
        String okFilePathName = okFilePath + "/" + okFileName;
        if(FileUtil.fileExists(okFilePathName)) {
        	logger.warn("客户实时取号表--删除--业务--" + okFilePathName + "已存在，当前删除任务跳过");
        	return true;
        }
        int count = delCount;
        Map<String, Object> mpParam = new HashMap<String, Object>();
		// 访问日期
		mpParam.put("takenmDate", takenmDate);
		// 删除数量
		mpParam.put("delCount", delCount);
		// step2 根据日期删除数据
        while (count >= delCount) {
			count = super.tblCustRtimeTakenmMapper.deleteInfoByTakenmDate(mpParam);
			logger.info("客户实时取号表--删除--业务--本次删除count：" + count);
		}
        // step3 生成ok文件 文件名称：【表名+日期+ok】
     	FileUtil.fileCreate(okFilePath, okFilePathName);
     	delResult = true;
     	logger.info("客户实时取号表--删除--业务结束--");
     	return delResult;
	}
	
	/**
	 * @更新:客户实时取号表-性能优化
	 * @return
	 * @throws Exception
	 */
	public int custRtimeTakenmPerformOptim() throws Exception {
		return super.tblCustRtimeTakenmMapper.updatePerformOptim();
	}

	/**
	 * @根据压缩文件重新导入客户实时取号表
	 * @param bakDate 备份日期
	 * @return
	 * @throws Exception
	 */
	public boolean reInsertRtimeTakenmTblInfo(String bakDate) throws Exception {
		logger.info("客户实时取号表--重新导入--业务开始--bakDate：" + bakDate);
		
		//step1 根据当前统计日期查询当前日期统计表中是否已有数据，如果有，跳过程序
        Map<String, String> takenmQueryMap = new HashMap<String, String>();
        takenmQueryMap.put("takenmDate", bakDate);
        int takenmQryNum = this.tblCustRtimeTakenmMapper.selectCountByTakenmDate(takenmQueryMap);
        if(takenmQryNum > 0) {
        	logger.warn("客户实时取号表--重新导入--业务--当前备份日期：" + bakDate + "，表中已存在数据--存在条目数：" + takenmQryNum + "，当前日期导入数据跳过");
        	return true;
        }
		// 数据导入结果
        boolean insertResult = false;
        // 数据文件-根目录 mshop/appuser/backup
        String rootFilePath = dbaMobileConfig.getDatabackupFilePath();
        String zipFilePath = rootFilePath + "/" + bakDate;
        String unzipFilePath = rootFilePath + "/" + bakDate + "/" + "rtime";
        // 数据文件前缀--prefix
        String visitFilePrefix = "TBL_CUST_RTIME_TAKENM_BACK_UP_";		
        // step1 如果mshop/appuser/backup/20220823目录下，TBL_CUST_RTIME_TAKENM_BACK_UP_REINSERT_20220823_REINSERT_OK.txt文件存在，当前任务跳过
        String okFileName = visitFilePrefix + bakDate + "_REINSERT_OK.txt";
        // totalDate备份日期的ok文件路径
        String okFilePath = rootFilePath + "/" + bakDate;
        String okFilePathName = okFilePath + "/" + okFileName;
        if(FileUtil.fileExists(okFilePathName)) {
        	logger.warn("客户实时取号表--重新导入--业务--" + okFilePathName + "已存在，当前任务跳过");
        	return true;
        }
        String zipFilePathName = zipFilePath + "/" + visitFilePrefix + bakDate + ".zip";
        ZipUtil.unzip(zipFilePathName, unzipFilePath);
        logger.info("客户实时取号表--重新导入--业务--zipFilePathName：" + zipFilePathName + "--unzipFilePath：" + unzipFilePath + "文件解压完成");
        File zipFile = new File(unzipFilePath);
        File[] fileLst = zipFile.listFiles();
        for(File file : fileLst) {
        	String filePathName = file.getAbsolutePath();
        	//step1 读取txt文件，获取
    		List<String> lstBrhInfo = FileUtil.fileRead(filePathName, "UTF-8");
    		if(lstBrhInfo == null && lstBrhInfo.size() == 0) {
    			logger.info("读取文件--读取文件：" + filePathName + "--文件内容为空");
    			break;
    		}
    		List<TblCustRtimeTakenm> batchLst = new ArrayList<TblCustRtimeTakenm>();
    		//step2 
    		for(String brhInfo : lstBrhInfo) {
    			TblCustRtimeTakenm takenmAmount = new TblCustRtimeTakenm();
    			Map<String, Object> brhMap = JsonUtil.jsonToMap(brhInfo);
    			// 实时取号ID
    			takenmAmount.setRtimeTakenmId((String)brhMap.get("rtimeTakenmId"));
    		    // 微信APPID
    		    takenmAmount.setWechatAppId((String)brhMap.get("wechatAppId"));
    		    // 微信OPENID
    		    takenmAmount.setWechatOpenId((String)brhMap.get("wechatOpenId"));
    		    // 机构号
    		    takenmAmount.setOrgNo((String)brhMap.get("orgNo"));
    		    // 手机号
    		    takenmAmount.setPhone((String)brhMap.get("phone"));
    		    // 排队号
    		    takenmAmount.setLiveupNo((String)brhMap.get("liveupNo"));
    		    // 队列号校验码
    		    takenmAmount.setQueuenmCheckc((String)brhMap.get("queuenmCheckc"));
    		    // 取号日期yyyyMMdd
    		    takenmAmount.setTakenmDate((String)brhMap.get("takenmDate"));
    		    // 取号时间HHmmss
    		    takenmAmount.setTakenmTime((String)brhMap.get("takenmTime"));
    		    // 排队状态 0-取号中 1-等候中 2-正在办理业务 3-业务已办理
    		    takenmAmount.setLiveupStatus((String)brhMap.get("liveupStatus"));
    		    // 业务ID BS7391-个人业务;BS7392-对公业务
    		    takenmAmount.setServiceId((String)brhMap.get("serviceId"));
    		    // 业务名称
    		    takenmAmount.setServiceName((String)brhMap.get("serviceName"));
    		    // 可办理窗口
    		    takenmAmount.setCanHandleWindow((String)brhMap.get("canHandleWindow"));
    		    // 当前办理窗口
    		    takenmAmount.setCurHandleWindow((String)brhMap.get("curHandleWindow"));
    		    // 等待人数
    		    takenmAmount.setWaitNemop((String)brhMap.get("waitNemop"));
    		    // 网点总等待人数 
    		    takenmAmount.setOutletsTotalWaitNemop((String)brhMap.get("outletsTotalWaitNemop"));
    		    // 预约换号标识 0或空-不是 1-是
    		    takenmAmount.setSubsChagenoIdent((String)brhMap.get("subsChagenoIdent"));
    		    // 预约号
    		    takenmAmount.setSubsNo((String)brhMap.get("subsNo"));
    		    // 设备编号
    		    takenmAmount.setDeviceNum((String)brhMap.get("deviceNum"));
    		    // 预留1
    		    takenmAmount.setReserve1((String)brhMap.get("reserve1"));
    		    // 预留2
    		    takenmAmount.setReserve2((String)brhMap.get("reserve2"));
    		    // 预留3
    		    takenmAmount.setReserve3((String)brhMap.get("reserve3"));
    		    // 预留4
    		    takenmAmount.setReserve4((String)brhMap.get("reserve4"));
    		    // 预留5
    		    takenmAmount.setReserve5((String)brhMap.get("reserve5"));
    		    // 1-是、2-否(或空)逻辑删除标识
    		    takenmAmount.setDelIdent((String)brhMap.get("delIdent"));
    		    // 创建时间 
    		    takenmAmount.setCreateTime((String)brhMap.get("createTime"));
    		    // 创建用户 
    		    takenmAmount.setCreateUser((String)brhMap.get("createUser"));
    		    // 更新时间 
    		    takenmAmount.setUpdateTime((String)brhMap.get("updateTime"));
    		    // 更新用户
    		    takenmAmount.setUpdateUser((String)brhMap.get("updateUser"));
    			batchLst.add(takenmAmount);
    		}
    		int batchCount = super.tblCustRtimeTakenmMapper.insertBatch(batchLst);
    		logger.info("客户实时取号表--重新导入--业务--本次插入--batchCount：" + batchCount);
        }

        // step3 生成ok文件 文件名称：【表名+日期+ok】
     	FileUtil.fileCreate(okFilePath, okFilePathName);
     	insertResult = true;
     	logger.info("客户实时取号表--重新导入--业务结束--");
     	return insertResult;
	}
}
