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
import com.cn.lnrcc.mshop.config.DbaMobileConfig;
import com.cn.lnrcc.mshop.plug.redis.CacheInterface;
import com.cn.lnrcc.utils.file.FileUtil;
import com.cn.lnrcc.utils.json.JsonUtil;
import com.cn.lnrcc.utils.zip.ZipUtil;
import com.cn.lnrcc.mshop.bean.mobile.ImBranch;
import com.cn.lnrcc.mshop.bean.mobile.TblCustRtimeTakenm;
import com.cn.lnrcc.mshop.bean.mobile.TblMarketWechatPush;
import com.cn.lnrcc.mshop.common.MessageConst;
import com.cn.lnrcc.mshop.common.RedisKeyConst;
import com.cn.lnrcc.mshop.config.DbaMobileConfig;
import com.cn.lnrcc.mshop.dba.mobile.base.*;

/**
 * @金信微金融数据层手机端排队管理业务层
 * @author 包洪利
 */
@Service(interfaceClass = MshopDbaMobileLiveUpMngSelectInterface.class, timeout = 120000)
@Component
public class MshopDbaMobileLiveUpMngSelectService extends MshopDbaMobileLiveUpMngSelectBaseService implements MshopDbaMobileLiveUpMngSelectInterface {

    private final static Logger logger = LoggerFactory.getLogger(MshopDbaMobileLiveUpMngSelectService.class);

    /** 数据层--mshop数据层手机端服务群配置 */
    @Autowired
    private DbaMobileConfig dbaMobileConfig;

    /** Redis缓存服务 */
    @Reference(timeout = 120000)
    private CacheInterface cacheInterface;
	
	/**
	 * @根据机构号获取实时排队信息列表
	 * @param orgNo 机构号
	 * @param custMngNo 客户经理号 允许为空
	 * @param takenmDate 取号日期
	 * @param liveupStatus 排队状态 为空时返回排队中和已经办理的信息
	 * @return
	 * @throws Exception
	 */
	public Map<String, Object> getRtimeLiveUpInfoList(String orgNo, String custMngNo, String takenmDate, String liveupStatus) throws Exception {

        logger.info("根据机构号获取实时排队信息列表业务开始--orgNo:" + orgNo + "--custMngNo:" + custMngNo + "--takenmDate:" + takenmDate + "--liveupStatus:" + liveupStatus);
		Map<String, Object> mpResp = new HashMap<String, Object>();

		Map<String, Object> mpParam = new HashMap<String, Object>();
		// 机构号
		mpParam.put("orgNo", orgNo);
		// 客户经理号
		mpParam.put("custMngNo", custMngNo);
		// 取号日期
		mpParam.put("takenmDate", takenmDate);
		// 排队状态
		mpParam.put("liveupStatus", liveupStatus);
		List<Map<String, Object>> lstOrgLiveUpInfo = super.tblCustRtimeTakenmMapper.selectOrgLiveUpInfoByOrgCustMng(mpParam);
		if (lstOrgLiveUpInfo == null || lstOrgLiveUpInfo.size() == 0) {
	        logger.info(MessageConst.RETURN_MSG_2000000003);
			mpResp.put("errorCode", MessageConst.RETURN_CODE_1);
			mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000000003);
	        return mpResp;
		}

        // 客户经理代叫号列表
        mpResp.put("custMngCallNoList", lstOrgLiveUpInfo);
        // 返回状态码
        mpResp.put("errorCode", MessageConst.RETURN_CODE_0);
        // 业务状态码
        mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000000001);
        logger.info("根据机构号获取实时排队信息列表业务结束");
        return mpResp;
	}
	
	/**
	 * @根据机构号和柜面参数查询客户实时取号信息
	 * @param orgNo 机构号
	 * @param liveupNo 客户经理号 允许为空
	 * @param queuenmCheckc 取号日期
	 * @return TblCustRtimeTakenm
	 * @throws Exception
	 */
	public TblCustRtimeTakenm getCustRtimeTakenmInfoByOrgFtsParam(String orgNo, String liveupNo, String queuenmCheckc) throws Exception {

        logger.info("根据机构号和柜面参数查询客户实时取号信息业务--orgNo:" + orgNo + "--liveupNo:" + liveupNo + "--queuenmCheckc:" + queuenmCheckc);
		Map<String, Object> mpParam = new HashMap<String, Object>();
		// 机构号
		mpParam.put("orgNo", orgNo);
		// 客户经理号
		mpParam.put("liveupNo", liveupNo);
		// 排队状态
		mpParam.put("queuenmCheckc", queuenmCheckc);
		// 取号日期
		mpParam.put("takenmDate", super.getDate());
		return super.tblCustRtimeTakenmMapper.selectCustRtimeTakenmInfoByOrgFtsParam(mpParam);
	}

	
	/**
	 * 备份-客户实时取号表-数据备份
	 * @author jiang66
	 * @version v1.0 2022-09-06
	 * @param visitDate 要备份的数据日期
	 * @param bakCount 一次备份条目数
	 * @return
	 * @throws Exception
	 */
	public boolean  backUpRtimeTakenmData(String takenmDate, int bakCount) throws Exception{
		logger.info("客户实时取号表数据--备份--业务开始--takenmDate：" + takenmDate);
		// 数据备份结果
        boolean backUpResult = false;
        // 数据备份-根目录 mshop/appuser/backup
        String rootFilePath = dbaMobileConfig.getDatabackupFilePath();
        // 本次数据备份文件目录：根目录+/20220823/visit
        String visitFilePath = rootFilePath + "/" + takenmDate + "/" + "rtime";
        // 备份文件前缀--prefix
        String visitFilePrefix = "TBL_CUST_RTIME_TAKENM_BACK_UP_";		
        // step1 如果mshop/appuser/backup/20220823目录下，TBL_CUST_RTIME_TAKENM_BACK_UP_20220823_OK.txt文件存在，当前备份任务跳过
        String okFileName = visitFilePrefix + takenmDate + "_OK.txt";
        // visitDate备份日期的ok文件路径
        String okFilePath = rootFilePath + "/" + takenmDate;
        String okFilePathName = okFilePath + "/" + okFileName;
        if(FileUtil.fileExists(okFilePathName)) {
        	logger.warn("客户实时取号表数据--备份--业务--" + okFilePathName + "已存在，当前备份任务跳过");
        	return true;
        }
        // 循环条件
        boolean continueSearch = true;
        // 开始行 （包含当前行）
        int startCount = 0;
        // 文件数
        int fileNum = 1;
        Map<String, Object> queryMap = new HashMap<String, Object>();
        queryMap.put("takenmDate", takenmDate);
        queryMap.put("bakCount", bakCount);
        while(continueSearch) {
        	queryMap.put("startCount", startCount);
            // step2 根据takenmDate startCount returnCount 查询数据【orderby RTIME_TAKENM_ID】
        	List<TblCustRtimeTakenm> takenmLst = super.tblCustRtimeTakenmMapper.selectBackUpByRow(queryMap);
            // step3 判断查询返回lst是否为空，如果为空，打印日志，返回true
        	if(takenmLst.size() < 1) {
        		// 不在继续查询
        		continueSearch = false;
        		logger.warn("客户实时取号表数据--备份--业务--" + takenmLst + "查询返回为空，循环结束");
        		break;
        	}
        	// step4 循环lst，转为json格式，存入待写lstBrhInfo中
        	//写入txt文档的每一行数据的list集合
    		List<String> writeLstBrhInfo = new ArrayList<String>();
        	for(TblCustRtimeTakenm pushAmount : takenmLst) {
        		String writeBrhInfo = JsonUtil.beanToJson(pushAmount);
        		writeLstBrhInfo.add(writeBrhInfo);
        	}
            // step5 写入文件  文件名称：【表名+日期+序号】
        	String strPathName = visitFilePath + "/" + visitFilePrefix + takenmDate + "_" + fileNum + ".txt";
        	FileUtil.fileWrite(strPathName, writeLstBrhInfo);
        	startCount = bakCount * fileNum;
        	fileNum = fileNum + 1;
        }
        // step7 生成ok文件 文件名称：【表名+日期+ok】
		FileUtil.fileCreate(okFilePath, okFilePathName);
        // step8 生成压缩文件  文件名称：【表名+ 日期】
		String zipFilePath = okFilePath;
		String zipFilePathName = zipFilePath + "/" + visitFilePrefix + takenmDate + ".zip";
		String filePathName = visitFilePath;
		boolean zipResult = ZipUtil.zipFile(filePathName, zipFilePathName, "");
		logger.info("客户实时取号表数据--备份--业务--压缩文件--压缩结果zipResult：" + zipResult);
		if(zipResult) {
			// 备份成功后删除文件
			FileUtil.pathDelete(visitFilePath);
			// step9 备份成功
			backUpResult = true;
		}
        logger.info("客户实时取号表数据--备份--业务结束--");
		return backUpResult;
	}
	
	/**
	 * 备份-客户实时取号表-数仓备份
	 * @author jiang66
	 * @version v1.0 2022-10-08
	 * @param visitDate 要备份的数据日期
	 * @return
	 * @throws Exception
	 */
	public boolean  backUpRtimeTakenmDataStorage(String bakDate) throws Exception{
		logger.info("客户实时取号表数据--数仓备份--业务开始--bakDate：" + bakDate);
		// 数据备份结果
        boolean backUpResult = false;
        // 数据备份-根目录 mshop/appuser/backup
        String rootFilePath = dbaMobileConfig.getDatabackupFilePath();
        // 原压缩文件路径
        String zipFilePath = rootFilePath + "/" + bakDate;
        // 原压缩文件前缀--prefix
        String zipFilePrefix = "TBL_CUST_RTIME_TAKENM_BACK_UP_";
        // 原压缩文件-解压路径
        String unzipFilePath = rootFilePath + "/" + bakDate + "/" + "rtime";
        // 本次数据备份文件目录：根目录+/20220823/datastoragertime
        String storageFilePath = rootFilePath + "/" + bakDate + "/" + "datastoragertime";
        // 数仓备份文件前缀--prefix
        String storageFilePrefix = "DATA_STORAGE_TBL_CUST_RTIME_TAKENM_BACK_UP_";
        // step1 如果mshop/appuser/backup/20220823目录下，DATA_STORAGE_TBL_CUST_RTIME_TAKENM_BACK_UP_20220823_OK.txt文件存在，当前备份任务跳过
        String okFileName = storageFilePrefix + bakDate + "_OK.txt";
        // visitDate备份日期的ok文件路径
        String okFilePath = rootFilePath + "/" + bakDate;
        String okFilePathName = okFilePath + "/" + okFileName;
        if(FileUtil.fileExists(okFilePathName)) {
        	logger.warn("客户实时取号表数据--数仓备份--业务--" + okFilePathName + "已存在，当前备份任务跳过");
        	return true;
        }
        //读取已备份的zip文件
        String zipFilePathName = zipFilePath + "/" + zipFilePrefix + bakDate + ".zip";
        if (!FileUtil.fileExists(zipFilePathName)) {
        	logger.warn("客户实时取号表数据--数仓备份--业务--" + zipFilePathName + "不存在，当前备份任务跳过");
        	return true;
        }
        
        // 获取 TBL_CUST_RTIME_TAKENM column 集合
        String datastorageConfPath = dbaMobileConfig.getStorageConfigPath();
        String rtimeConfName = dbaMobileConfig.getRtimeConfigName();
		List<String> lstColunmInfo = FileUtil.fileRead(datastorageConfPath  + "/" + rtimeConfName, "UTF-8");
		
		// 文件分隔符  十六进制0x03
		byte bsep[] = {0x03};
		String separator = new String(bsep);
		
        // 文件数
        int fileNum = 1;
        //解压
        ZipUtil.unzip(zipFilePathName, unzipFilePath);
        logger.info("客户实时取号表--数仓备份--重新导入--业务--zipFilePathName：" + zipFilePathName + "--unzipFilePath：" + unzipFilePath + "文件解压完成");
        File zipFile = new File(unzipFilePath);
        File[] fileLst = zipFile.listFiles();
        for(File file : fileLst) {
        	String filePathName = file.getAbsolutePath();
        	//step1 读取文件（json格式）
    		List<String> lstBrhInfo = FileUtil.fileRead(filePathName, "UTF-8");
    		if(lstBrhInfo == null && lstBrhInfo.size() == 0) {
    			logger.info("读取文件--读取文件：" + filePathName + "--文件内容为空");
    			break;
    		}
    		//step2 
    		//写入txt文档的每一行数据的list集合
    		List<String> writeLstBrhInfo = new ArrayList<String>();
    		
    		for(String brhInfo : lstBrhInfo) {
    			Map<String, Object> brhMap = JsonUtil.jsonToMap(brhInfo);
    			StringBuffer writeBrhInfoBuffer = new StringBuffer();
    			writeBrhInfoBuffer.append("0").append(separator);
    			for(int i = 0; i < lstColunmInfo.size(); i++) {
    			     String colunmValue = (String)brhMap.get(lstColunmInfo.get(i));
        			if(i == lstColunmInfo.size() - 1){
        				writeBrhInfoBuffer.append(colunmValue == null ? "" : colunmValue);
        			}else {
        				writeBrhInfoBuffer.append(colunmValue == null ? "" : colunmValue).append(separator);
        			}
    			}
    			writeLstBrhInfo.add(writeBrhInfoBuffer.toString());
    		}
    		// step5 写入文件 
        	String strPathName = storageFilePath + "/" + storageFilePrefix + bakDate + "_" + fileNum + ".txt";
        	FileUtil.fileWrite(strPathName, writeLstBrhInfo, "GBK");
        	fileNum = fileNum + 1;
        }
        // 删除解压文件
     	FileUtil.pathDelete(unzipFilePath);
     			
        // step7 生成ok文件 文件名称：【表名+日期+ok】
		FileUtil.fileCreate(okFilePath, okFilePathName);
        // step8 生成压缩文件  文件名称：【表名+ 日期】
		String storageZipFilePath = okFilePath;
		String storageZipFilePathName = storageZipFilePath + "/" + storageFilePrefix + bakDate + ".zip";

		String storageFilePathName = storageFilePath;
		boolean zipResult = ZipUtil.zipFile(storageFilePathName, storageZipFilePathName, "");
		logger.info("客户实时取号表数据--数仓备份--业务--压缩文件--压缩结果zipResult：" + zipResult);
		if(zipResult) {
			// 备份成功后删除文件
			FileUtil.pathDelete(storageFilePath);
			// step9 备份成功
			backUpResult = true;
		}
        logger.info("客户实时取号表数据--数仓备份--业务结束--");
		return backUpResult;
	}
}
