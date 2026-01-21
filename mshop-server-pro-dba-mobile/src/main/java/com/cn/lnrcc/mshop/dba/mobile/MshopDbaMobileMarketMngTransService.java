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

import com.cn.lnrcc.mshop.bean.mobile.TblMarketClueMngWithBLOBs;
import com.cn.lnrcc.mshop.bean.mobile.TblMarketClueTotal;
import com.cn.lnrcc.mshop.bean.mobile.TblMarketWechatPush;
import com.cn.lnrcc.mshop.bean.mobile.TblMarketWechatPushTotal;
import com.cn.lnrcc.mshop.common.CommonsConst;
import com.cn.lnrcc.mshop.common.DbTblKeyConst;
import com.cn.lnrcc.mshop.common.MessageConst;
import com.cn.lnrcc.mshop.config.DbaMobileConfig;
import com.cn.lnrcc.mshop.dba.mobile.base.MshopDbaMobileMarketMngTransBaseService;
import com.cn.lnrcc.mshop.plug.redis.CacheInterface;
import com.cn.lnrcc.utils.file.FileUtil;
import com.cn.lnrcc.utils.json.JsonUtil;
import com.cn.lnrcc.utils.zip.ZipUtil;

/**
 * @金信微金融数据层手机端营销管理事务业务层
 * @author 包洪利
 */
@Service(interfaceClass = MshopDbaMobileMarketMngTransInterface.class, timeout = 120000)
@Component
@Transactional
public class MshopDbaMobileMarketMngTransService extends MshopDbaMobileMarketMngTransBaseService implements MshopDbaMobileMarketMngTransInterface {

    private final static Logger logger = LoggerFactory.getLogger(MshopDbaMobileMarketMngTransService.class);

    /** 数据层--mshop数据层手机端服务群配置 */
    @Autowired
    private DbaMobileConfig dbaMobileConfig;

    /** Redis缓存服务 */
    @Reference(timeout = 120000)
    private CacheInterface cacheInterface;

    /** 金信微金融数据层手机端网点管理接口 */
    @Reference(timeout = 120000)
    private MshopDbaMobileOutletsMngSelectInterface mshopDbaMobileOutletsMngSelectInterface;
    
    /**
     * @数据层-营销微信推送统计表 数据统计
     * jiang66 2022-09-01 初版
	 * @return boolean 数据更新结果
	 * @throws Exception
	 */
	public boolean insertMarketWechatPushTotalData(String totalDate) throws Exception {
        logger.info("营销微信推送统计表数据--统计业务--开始--");
        //step1 根据当前统计日期查询当前日期统计表中是否已有数据，如果有，跳过程序
        Map<String, String> totalQueryMap = new HashMap<String, String>();
        totalQueryMap.put("totalDate", totalDate);
        int totalQryNum = this.tblMarketWechatPushTotalMapper.selectCountByTotalDate(totalQueryMap);
        if(totalQryNum > 0) {
        	logger.warn("营销微信推送统计表数据--统计业务--当前统计日期：" + totalDate + "，统计表中已存在数据--存在条目数：" + totalQryNum + "，当前日期执行跳过");
        	return true;
        }
        // 数据插入更新结果
        boolean insertResult = false;
        // 数据插入更新条数
        int insertCount = 0;
        // step2 获取统计日期为totalDate，交易日期TRANS_DATE
        Map<String, Object> queryMap = new HashMap<String, Object>();
        queryMap.put("totalDate", totalDate);
        queryMap.put("wechatAppId", "wechatAppId");
        queryMap.put("marketStatus", "marketStatus");
        queryMap.put("artifOrg", "artifOrg");
        queryMap.put("outletsOrg", "outletsOrg");
        queryMap.put("marketStaff", "marketStaff");
        queryMap.put("serviceType", "serviceType");
        
        // step3 select语句 group分组查询当前数据，WECHAT_APP_ID,MARKET_STATUS,ARTIF_ORG,OUTLETS_ORG,MARKET_STAFF,SERVICE_TYPE
        List<Map<String, Object>> lstWechatPushTotal = this.tblMarketWechatPushMapper.selectWechatPushTotalByGroup(queryMap);
        // step4 判断查询结果list，如果为空，打印日志，当前T日期 无需统计数据，返回true
        if(lstWechatPushTotal.size() < 1) {
        	logger.warn("营销微信推送统计表数据--统计业务--lstWechatPushTotal查询结果为空");
        	return true;
        }
        //batchInsert list列表
        List<TblMarketWechatPushTotal> lstTblMarketWechatPushTotal = new ArrayList<TblMarketWechatPushTotal>();
        // step5 循环查询结果list，增加赋值TOTAL_ID
        for(Map<String, Object> userVisitTotalMap : lstWechatPushTotal) {
        	TblMarketWechatPushTotal tblMarketWechatPushTotal = new TblMarketWechatPushTotal();
        	// 统计ID
        	tblMarketWechatPushTotal.setTotalId(super.getKey0_Z(DbTblKeyConst.DB_TBL_KEY_TOTAL_ID, 32));
        	// 微信APPID
            tblMarketWechatPushTotal.setWechatAppId((String)userVisitTotalMap.get("wechatAppId"));
            // 统计日期-yyyyMMdd
            tblMarketWechatPushTotal.setTotalDate((String)userVisitTotalMap.get("transDate"));
            // 营销状态 0-已发送 1-触达客户经理 2-客户经理已处理
            tblMarketWechatPushTotal.setMarketStatus((String)userVisitTotalMap.get("marketStatus"));
            // 法人机构 为空-省社
            tblMarketWechatPushTotal.setArtifOrg((String)userVisitTotalMap.get("artifOrg"));
            // 网点机构 为空-省社
            tblMarketWechatPushTotal.setOutletsOrg((String)userVisitTotalMap.get("outletsOrg"));
            // 营销人员 
            tblMarketWechatPushTotal.setMarketStaff((String)userVisitTotalMap.get("marketStaff"));
            // 业务类型 1001-叫号营销
            tblMarketWechatPushTotal.setServiceType((String)userVisitTotalMap.get("serviceType"));
            // 营销数
            tblMarketWechatPushTotal.setMarketCount(String.valueOf(userVisitTotalMap.get("marketCount")));
        	// 放入lst中
            lstTblMarketWechatPushTotal.add(tblMarketWechatPushTotal);
        }
        // step6 插入统计数据 batchInsert
        insertCount = this.tblMarketWechatPushTotalMapper.insertBatch(lstTblMarketWechatPushTotal);
        logger.info("营销微信推送统计表数据--统计业务--插入统计数据条数--insertCount：" + insertCount);
        if(insertCount > 0) {
        	insertResult = true;
        }
        logger.info("营销微信推送统计表数据--统计业务--结束--insertResult：" + insertResult);
        return insertResult;
	}

	/**
	 * @营销微信推送表 根据交易日期删除数据
	 * @param transDate 交易日期
	 * @param delCount 删除数量
	 * @return
	 * @throws Exception
	 */
	public boolean delWechatPushTblInfo(String transDate, int delCount) throws Exception {
		logger.info("营销微信推送表--删除--业务开始--transDate：" + transDate);
		// 数据删除结果
        boolean delResult = false;
        // 数据删除-根目录 mshop/appuser/backup
        String rootFilePath = dbaMobileConfig.getDatabackupFilePath();
        // 删除文件前缀--prefix
        String visitFilePrefix = "TBL_MARKET_WECHAT_PUSH_DEL_";		
        // step1 如果mshop/appuser/backup/20220823目录下，TBL_MARKET_WECHAT_PUSH_DEL_20220823_OK.txt文件存在，当前删除任务跳过
        String okFileName = visitFilePrefix + transDate + "_OK.txt";
        // totalDate备份日期的ok文件路径
        String okFilePath = rootFilePath + "/" + transDate;
        String okFilePathName = okFilePath + "/" + okFileName;
        if(FileUtil.fileExists(okFilePathName)) {
        	logger.warn("营销微信推送表--删除--业务--" + okFilePathName + "已存在，当前删除任务跳过");
        	return true;
        }
        int count = delCount;
        Map<String, Object> mpParam = new HashMap<String, Object>();
		// 访问日期
		mpParam.put("transDate", transDate);
		// 删除数量
		mpParam.put("delCount", delCount);
		// step2 根据日期删除数据
        while (count >= delCount) {
			count = super.tblMarketWechatPushMapper.deleteInfoByTransDate(mpParam);
			logger.info("营销微信推送表--删除--业务--本次删除count：" + count);
		}
        // step3 生成ok文件 文件名称：【表名+日期+ok】
     	FileUtil.fileCreate(okFilePath, okFilePathName);
     	delResult = true;
     	logger.info("营销微信推送表--删除--业务结束--");
     	return delResult;
	}
	
	/**
	 * @更新:营销微信推送表-性能优化
	 * @return
	 * @throws Exception
	 */
	public int wechatPushPerformOptim() throws Exception {
		return super.tblMarketWechatPushMapper.updatePerformOptim();
	}
	
	/**
	 * @根据压缩文件重新导入营销微信推送表
	 * @param bakDate 备份日期
	 * @return
	 * @throws Exception
	 */
	public boolean reInsertWechatPushTblInfo(String bakDate) throws Exception {
		logger.info("营销微信推送表--重新导入--业务开始--bakDate：" + bakDate);
		
		//step1 根据当前统计日期查询当前日期统计表中是否已有数据，如果有，跳过程序
        Map<String, String> pushQueryMap = new HashMap<String, String>();
        pushQueryMap.put("transDate", bakDate);
        int pushQryNum = this.tblMarketWechatPushMapper.selectCountByTransDate(pushQueryMap);
        if(pushQryNum > 0) {
        	logger.warn("营销微信推送表--重新导入--业务--当前备份日期：" + bakDate + "，表中已存在数据--存在条目数：" + pushQryNum + "，当前日期导入数据跳过");
        	return true;
        }
		// 数据导入结果
        boolean insertResult = false;
        // 数据文件-根目录 mshop/appuser/backup
        String rootFilePath = dbaMobileConfig.getDatabackupFilePath();
        String zipFilePath = rootFilePath + "/" + bakDate;
        String unzipFilePath = rootFilePath + "/" + bakDate + "/" + "push";
        // 数据文件前缀--prefix
        String visitFilePrefix = "TBL_MARKET_WECHAT_PUSH_BACK_UP_";		
        // step1 如果mshop/appuser/backup/20220823目录下，TBL_MARKET_WECHAT_PUSH_REINSERT_20220823_REINSERT_OK.txt文件存在，当前任务跳过
        String okFileName = visitFilePrefix + bakDate + "_REINSERT_OK.txt";
        // totalDate备份日期的ok文件路径
        String okFilePath = rootFilePath + "/" + bakDate;
        String okFilePathName = okFilePath + "/" + okFileName;
        if(FileUtil.fileExists(okFilePathName)) {
        	logger.warn("营销微信推送表--重新导入--业务--" + okFilePathName + "已存在，当前任务跳过");
        	return true;
        }
        String zipFilePathName = zipFilePath + "/" + visitFilePrefix + bakDate + ".zip";
        ZipUtil.unzip(zipFilePathName, unzipFilePath);
        logger.info("营销微信推送表--重新导入--业务--zipFilePathName：" + zipFilePathName + "--unzipFilePath：" + unzipFilePath + "文件解压完成");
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
    		List<TblMarketWechatPush> batchLst = new ArrayList<TblMarketWechatPush>();
    		//step2 
    		for(String brhInfo : lstBrhInfo) {
    			TblMarketWechatPush pushAmount = new TblMarketWechatPush();
    			Map<String, Object> brhMap = JsonUtil.jsonToMap(brhInfo);
    			// 营销ID
    			pushAmount.setMarketId((String)brhMap.get("marketId"));
    			// 营销人员 
    			pushAmount.setMarketStaff((String)brhMap.get("marketStaff"));
    			// 业务类型 1001-叫号营销
    			pushAmount.setServiceType((String)brhMap.get("serviceType"));
    		    // 营销状态 0-已发送 1-触达客户经理 2-客户经理已处理 
    		    pushAmount.setMarketStatus((String)brhMap.get("marketStatus"));
    		    // 营销信息 填写错误信息 
    		    pushAmount.setMarketInfo((String)brhMap.get("marketInfo"));
    		    // 微信APPID
    		    pushAmount.setWechatAppId((String)brhMap.get("wechatAppId"));
    		    // 消息模板ID
    		    pushAmount.setNewsMouldId((String)brhMap.get("newsMouldId"));
    		    // 微信OPENID
    		    pushAmount.setWechatOpenId((String)brhMap.get("wechatOpenId"));
    		    // 手机号
    		    pushAmount.setPhone((String)brhMap.get("phone"));
    		    // 证件号
    		    pushAmount.setCertNo((String)brhMap.get("certNo"));
    		    // 交易日期
    		    pushAmount.setTransDate((String)brhMap.get("transDate"));
    		    // 交易时间
    		    pushAmount.setTransTime((String)brhMap.get("transTime"));
    		    // 网点机构
    		    pushAmount.setOutletsOrg((String)brhMap.get("outletsOrg"));
    		    // 法人机构
    		    pushAmount.setArtifOrg((String)brhMap.get("artifOrg"));
    		    // 法人代码
    		    pushAmount.setArtifCode((String)brhMap.get("artifCode"));
    		    // 推送话术
    		    pushAmount.setPushScript((String)brhMap.get("pushScript"));
    		    // 所属客户经理
    		    pushAmount.setBelongCustMng((String)brhMap.get("belongCustMng"));
    		    // 所属机构
    		    pushAmount.setBelongOrg((String)brhMap.get("belongOrg"));
    		    // 客户等级 0-未评级 1-普通客户 2-金卡客户 3-白金客户 4-钻石客户
    		    pushAmount.setCustGrade((String)brhMap.get("custGrade"));
    		    // 三个月手机银行交易次数
    		    pushAmount.setThreemsPhoneBankTransCount((String)brhMap.get("threemsPhoneBankTransCount"));
    		    // 手机银行年交易次数
    		    pushAmount.setPhoneBankYearTransCount((String)brhMap.get("phoneBankYearTransCount"));
    		    // 标识存款客户 0-是 1-否
    		    pushAmount.setIdentDepositCust((String)brhMap.get("identDepositCust"));
    		    // 标识贷款客户 0-是 1-否
    		    pushAmount.setIdentLoanCust((String)brhMap.get("identLoanCust"));
    		    // 标识活期存款 0-是 1-否
    		    pushAmount.setIdentCurrentDeposit((String)brhMap.get("identCurrentDeposit"));
    		    // 标识代发工资客户 0-是 1-否
    		    pushAmount.setIdentIoboSalaryCust((String)brhMap.get("identIoboSalaryCust"));
    		    // 标识手机银行 0-是 1-否
    		    pushAmount.setIdentPhoneBank((String)brhMap.get("identPhoneBank"));
    		    // 标识网银 0-是 1-否
    		    pushAmount.setIdentEbank((String)brhMap.get("identEbank"));
    		    // 标识短信 0-是 1-否
    		    pushAmount.setIdentMsg((String)brhMap.get("identMsg"));
    		    // 标识云闪付 0-是 1-否
    		    pushAmount.setIdentYunshanfu((String)brhMap.get("identYunshanfu"));
    		    // 标识支付宝 0-是 1-否
    		    pushAmount.setIdentAlipay((String)brhMap.get("identAlipay"));
    		    // 标识微信银行 0-是 1-否
    		    pushAmount.setIdentWechatBank((String)brhMap.get("identWechatBank"));
    		    // 标识抖音快手 0-是 1-否
    		    pushAmount.setIdentDouyinKuaishou((String)brhMap.get("identDouyinKuaishou"));
    		    // 标识金信微金融 0-是 1-否
    		    pushAmount.setIdentMshop((String)brhMap.get("identMshop"));
    		    // 标识借记卡 0-是 1-否
    		    pushAmount.setIdentDebitCard((String)brhMap.get("identDebitCard"));
    		    // 标识收单商户 0-是 1-否
    		    pushAmount.setIdentReceiptMchnt((String)brhMap.get("identReceiptMchnt"));
    		    // 标识购买保险(全省） 0-是 1-否
    		    pushAmount.setIdentBuyInsure((String)brhMap.get("identBuyInsure"));
    		    // 标识购买贵金属(全省） 0-是 1-否
    		    pushAmount.setIdentBuyNmetal((String)brhMap.get("identBuyNmetal"));
    		    // 标识一个月定期 0-是 1-否
    		    pushAmount.setIdentOnemsRegular((String)brhMap.get("identOnemsRegular"));
    		    // 标识已授信未用信 0-是 1-否
    		    pushAmount.setIdentFinishCreditNotLetter((String)brhMap.get("identFinishCreditNotLetter"));
    		    // 预留1
    		    pushAmount.setReserve1((String)brhMap.get("reserve1"));
    		    // 预留2
    		    pushAmount.setReserve2((String)brhMap.get("reserve2"));
    		    // 预留3
    		    pushAmount.setReserve3((String)brhMap.get("reserve3"));
    		    // 预留4
    		    pushAmount.setReserve4((String)brhMap.get("reserve4"));
    		    // 预留5
    		    pushAmount.setReserve5((String)brhMap.get("reserve5"));
    		    // 预留6
    		    pushAmount.setReserve6((String)brhMap.get("reserve6"));
    		    // 预留7
    		    pushAmount.setReserve7((String)brhMap.get("reserve7"));
    		    // 预留8
    		    pushAmount.setReserve8((String)brhMap.get("reserve8"));
    		    // 预留9
    		    pushAmount.setReserve9((String)brhMap.get("reserve9"));
    		    // 预留10
    		    pushAmount.setReserve10((String)brhMap.get("reserve10"));
    		    // 创建时间
    		    pushAmount.setCreateTime((String)brhMap.get("createTime"));
    		    // 创建用户
    		    pushAmount.setCreateUser((String)brhMap.get("createUser"));
    		    // 更新时间
    		    pushAmount.setUpdateTime((String)brhMap.get("updateTime"));
    		    // 更新用户
    		    pushAmount.setUpdateUser((String)brhMap.get("updateUser"));
    			batchLst.add(pushAmount);
    		}
    		int batchCount = super.tblMarketWechatPushMapper.insertBatch(batchLst);
    		logger.info("营销微信推送表--重新导入--业务--本次插入--batchCount：" + batchCount);
        }

        // step3 生成ok文件 文件名称：【表名+日期+ok】
     	FileUtil.fileCreate(okFilePath, okFilePathName);
     	insertResult = true;
     	logger.info("营销微信推送表--重新导入--业务结束--");
     	return insertResult;
	}
    
    /**
     * @插入营销线索数据
	 * @param clueOriginChannel 线索来源渠道
	 * @param clueType 线索类型
	 * @param userId 用户ID
	 * @param mpMarkeyClue 营销线索
	 * @return TblMarketClueMngWithBLOBs 数据插入结果
	 * @throws Exception
	 */
	public TblMarketClueMngWithBLOBs insertMarketClueData(String clueOriginChannel, String clueType, String userId,
			Map<String, Object> mpMarkeyClue) throws Exception {
        logger.info("插入营销线索数据业务开始--" + mpMarkeyClue.toString());
        TblMarketClueMngWithBLOBs tblMarketClueMngWithBLOBs = new TblMarketClueMngWithBLOBs();
        // 线索ID
        tblMarketClueMngWithBLOBs.setClueId(super.getKey0_Z(DbTblKeyConst.DB_TBL_KEY_CLUE_ID, 40));
        // 线索来源渠道 MSHOP
        tblMarketClueMngWithBLOBs.setClueOriginChannel(clueOriginChannel);
	     // 线索类型
        tblMarketClueMngWithBLOBs.setClueType(clueType);
	     // 微信APPID
        tblMarketClueMngWithBLOBs.setWechatAppId((String) mpMarkeyClue.get("wechatAppId"));
	     // 微信OPENID
        tblMarketClueMngWithBLOBs.setWechatOpenId((String) mpMarkeyClue.get("wechatOpenId"));
	     // 微信UNIONID
        tblMarketClueMngWithBLOBs.setWechatUnionId((String) mpMarkeyClue.get("wechatUnionId"));
	     // 客户姓名
        tblMarketClueMngWithBLOBs.setCustSname((String) mpMarkeyClue.get("custSname"));
	     // 手机号
        tblMarketClueMngWithBLOBs.setPhone((String) mpMarkeyClue.get("phone"));
	     // 证件号
        tblMarketClueMngWithBLOBs.setCertNo((String) mpMarkeyClue.get("certNo"));
	     // 网点机构
        tblMarketClueMngWithBLOBs.setOutletsOrg((String) mpMarkeyClue.get("outletsOrg"));
	     // 法人机构
        tblMarketClueMngWithBLOBs.setArtifOrg((String) mpMarkeyClue.get("artifOrg"));
	     // 法人代码
        tblMarketClueMngWithBLOBs.setArtifCode((String) mpMarkeyClue.get("artifCode"));
	     // 客户经理
        tblMarketClueMngWithBLOBs.setCustMng((String) mpMarkeyClue.get("custMng"));
	     // 所属机构
        tblMarketClueMngWithBLOBs.setBelongOrg((String) mpMarkeyClue.get("belongOrg"));
	     // 线索状态 0-已办理 1-新线索 2-待领用 3-待办理 
        tblMarketClueMngWithBLOBs.setClueStatus(CommonsConst.CLUE_STATUS_1);
	     // 线索日期
        tblMarketClueMngWithBLOBs.setClueDate(super.getDate());
	     // 客户线索标签
        tblMarketClueMngWithBLOBs.setCustClueTag((String) mpMarkeyClue.get("custClueTag"));
	     // 创建时间
        tblMarketClueMngWithBLOBs.setCreateTime(super.getDatetime());
	     // 创建用户
        tblMarketClueMngWithBLOBs.setCreateUser(userId);
        int insertCount = this.tblMarketClueMngMapper.insertSelective(tblMarketClueMngWithBLOBs);
        logger.info("插入营销线索数据业务--插入统计数据条数--insertCount：" + insertCount);
        if(insertCount > 0) {
            logger.info("插入营销线索数据业务结束--成功");
        	return tblMarketClueMngWithBLOBs;
        } else {
            logger.info("插入营销线索数据业务结束--失败");
            return null;
        }
	}
    
    /**
     * @处理营销线索数据
	 * @param handleIdent 处理标识 1-领用 2-办理 3-放弃
	 * @param mpMarkeyClue 营销线索
	 * @return boolean 数据更新结果
	 * @throws Exception
	 */
	public Map<String, Object> handleMarketClueData(String handleIdent, Map<String, Object> mpMarkeyClue) throws Exception {
        logger.info("处理营销线索数据业务开始--handleIdent:" + handleIdent + "--内容:" + mpMarkeyClue.toString());
		// 返回结果
        Map<String, Object> mpResp = new HashMap<String, Object>();
        String clueId = (String) mpMarkeyClue.get("clueId");
        String clueStatus = (String) mpMarkeyClue.get("clueStatus");
        String userId = (String) mpMarkeyClue.get("custMngTellerNo");
        TblMarketClueMngWithBLOBs tblMarketClueMngWithBLOBs = this.tblMarketClueMngMapper.selectByPrimaryKey(clueId);

        // 客户经理柜员号
    	Map<String, Object> mpOrgInfo = mshopDbaMobileOutletsMngSelectInterface.getCustMngOrgInfoByCustMngTellerNo(userId);
    	String outletsOrg = "";
    	if (MessageConst.RETURN_CODE_0.equals(mpOrgInfo.get("errorCode"))) {
    		outletsOrg = (String) mpOrgInfo.get("orgNo");
    	}
        if (tblMarketClueMngWithBLOBs == null) {
            logger.info("处理营销线索数据业务--未发现该线索--" + MessageConst.RETURN_MSG_2000000005);
            // 返回状态码
            mpResp.put("errorCode", MessageConst.RETURN_CODE_1);
            // 业务状态码
            mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000000005);
            return mpResp;
        }
		mpMarkeyClue.put("clueStatus", "");
        // 处理标识 1-领用 2-办理 3-放弃
        if ("1".equals(handleIdent)) {
        	if (CommonsConst.CLUE_STATUS_2.equals(tblMarketClueMngWithBLOBs.getClueStatus())
        			&& CommonsConst.CLUE_STATUS_2.equals(clueStatus)) {
    			// 线索状态 0-已办理 1-新线索 2-待领用 3-待办理
        		mpMarkeyClue.put("clueStatus", CommonsConst.CLUE_STATUS_3);
        		// 领用日期
        		mpMarkeyClue.put("collectDate", super.getDate());
        		// 客户经理
        		mpMarkeyClue.put("custMng", userId);
        		// 网点机构
        		mpMarkeyClue.put("outletsOrg", outletsOrg);
        		// 客户经理列表 Json格式(客户经理ID，操作，时间)
        		mpMarkeyClue.put("custMngList", super.getCustMngList(tblMarketClueMngWithBLOBs.getCustMngList(), userId, "领用"));
        	} else {
                logger.info("处理营销线索数据业务--线索状态不正确--" + MessageConst.RETURN_MSG_2000120004 + tblMarketClueMngWithBLOBs.getClueStatus() + "--" + clueStatus);
                // 返回状态码
                mpResp.put("errorCode", MessageConst.RETURN_CODE_1);
                // 业务状态码
                mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000120004);
                return mpResp;
        	}
        } else if ("2".equals(handleIdent)) {
        	if (CommonsConst.CLUE_STATUS_3.equals(tblMarketClueMngWithBLOBs.getClueStatus())
        			&& CommonsConst.CLUE_STATUS_3.equals(clueStatus)) {
    			// 线索状态 0-已办理 1-新线索 2-待领用 3-待办理
        		mpMarkeyClue.put("clueStatus", CommonsConst.CLUE_STATUS_0);
        		// 已办理日期
        		mpMarkeyClue.put("finishHandleDate", super.getDate());
        		// 客户经理列表 Json格式(客户经理ID，操作，时间)
        		mpMarkeyClue.put("custMngList", super.getCustMngList(tblMarketClueMngWithBLOBs.getCustMngList(), userId, "办理"));
        	} else {
                logger.info("处理营销线索数据业务--线索状态不正确--" + MessageConst.RETURN_MSG_2000120004 + tblMarketClueMngWithBLOBs.getClueStatus() + "--" + clueStatus);
                // 返回状态码
                mpResp.put("errorCode", MessageConst.RETURN_CODE_1);
                // 业务状态码
                mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000120004);
                return mpResp;
        	}
        	if (!userId.equals(tblMarketClueMngWithBLOBs.getCustMng())) {
                logger.info("处理营销线索数据业务--客户经理与领用时不是一个人--" + MessageConst.RETURN_MSG_2000120004 + tblMarketClueMngWithBLOBs.getCustMng() + "--" + userId);
                // 返回状态码
                mpResp.put("errorCode", MessageConst.RETURN_CODE_1);
                // 业务状态码
                mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000120004);
                return mpResp;
        	}
        } else if ("3".equals(handleIdent)) {
        	if (CommonsConst.CLUE_STATUS_3.equals(tblMarketClueMngWithBLOBs.getClueStatus())
        			&& CommonsConst.CLUE_STATUS_3.equals(clueStatus)) {
    			// 线索状态 0-已办理 1-新线索 2-待领用 3-待办理
        		mpMarkeyClue.put("clueStatus", CommonsConst.CLUE_STATUS_2);
        		// 领用日期
        		mpMarkeyClue.put("collectDate", "");
        		// 客户经理
        		mpMarkeyClue.put("custMng", "");
        		// 网点机构
        		mpMarkeyClue.put("outletsOrg", "");
        		// 客户经理列表 Json格式(客户经理ID，操作，时间)
        		mpMarkeyClue.put("custMngList", super.getCustMngList(tblMarketClueMngWithBLOBs.getCustMngList(), userId, "放弃"));
        	} else {
                logger.info("处理营销线索数据业务--线索状态不正确--" + MessageConst.RETURN_MSG_2000120004 + tblMarketClueMngWithBLOBs.getClueStatus() + "--" + clueStatus);
                // 返回状态码
                mpResp.put("errorCode", MessageConst.RETURN_CODE_1);
                // 业务状态码
                mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000120004);
                return mpResp;
        	}
        	if (!userId.equals(tblMarketClueMngWithBLOBs.getCustMng())) {
                logger.info("处理营销线索数据业务--客户经理与领用时不是一个人--" + MessageConst.RETURN_MSG_2000120004 + tblMarketClueMngWithBLOBs.getCustMng() + "--" + userId);
                // 返回状态码
                mpResp.put("errorCode", MessageConst.RETURN_CODE_1);
                // 业务状态码
                mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000120004);
                return mpResp;
        	}
        } else {
            logger.info("处理营销线索数据业务--处理标识不正确--" + MessageConst.RETURN_MSG_2000000005);
            // 返回状态码
            mpResp.put("errorCode", MessageConst.RETURN_CODE_1);
            // 业务状态码
            mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000000005);
            return mpResp;
        }
        boolean insertResult = this.updateMarketClueData(clueId, clueStatus, userId, mpMarkeyClue);
        logger.info("处理营销线索数据业务--结束：" + insertResult);
        // 返回状态码
        mpResp.put("errorCode", MessageConst.RETURN_CODE_0);
        // 业务状态码
        mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000000004);
        logger.info("处理营销线索放弃--结束--" + mpResp.toString());
        return mpResp;
	}
    
    /**
     * @更新营销线索数据
	 * @param clueId 线索ID
	 * @param clueStatus 更新条件 线索状态 0-已办理 1-新线索 2-待领用 3-待办理
	 * @param userId 用户ID
	 * @param mpMarkeyClue 营销线索
	 * @return boolean 数据更新结果
	 * @throws Exception
	 */
	public boolean updateMarketClueData(String clueId, String clueStatus, String userId, Map<String, Object> mpMarkeyClue) throws Exception {
        logger.info("更新营销线索数据业务开始--clueId:" + clueId + "--clueStatus:" + clueStatus
        		+ "--userId:" + userId + "--内容:" + mpMarkeyClue.toString());
        mpMarkeyClue.put("clueId", clueId);
        mpMarkeyClue.put("clueStatusWhere", clueStatus);
        mpMarkeyClue.put("updateTime", super.getDatetime());
        mpMarkeyClue.put("updateUser", userId);
        int insertCount = this.tblMarketClueMngMapper.updateSelectiveByPrimaryKeyAndStatus(mpMarkeyClue);
        logger.info("更新营销线索数据业务--更新统计数据条数：" + insertCount);
        boolean insertResult = false;
        if(insertCount > 0) {
        	insertResult = true;
        }
        logger.info("更新营销线索数据业务--结束：" + insertResult);
        return insertResult;
	}
	
	/**
     * @数据层-营销线索表 数据统计
     * @牟林 2022-12-01 初版
	 * @return boolean 数据更新结果
	 * @throws Exception
	 */
	public boolean insertMarketClueTotalData(String totalDate) throws Exception {
        logger.info("营销线索统表数据--统计业务--开始--totalDate:" + totalDate);
        //step1 根据当前统计日期查询当前日期统计表中是否已有数据，如果有，跳过程序
        Map<String, String> totalQueryMap = new HashMap<String, String>();
        totalQueryMap.put("totalDate", totalDate);
        int totalQryNum = this.tblMarketClueTotalMapper.selectCountByTotalDate(totalQueryMap);
        if (totalQryNum > 0) {
        	logger.warn("营销线索统表数据--统计业务--当前统计日期：" + totalDate + "，统计表中已存在数据--存在条目数：" + totalQryNum + "，当前日期执行跳过");
        	return true;
        }
        // 数据插入更新结果
        boolean insertResult = false;
        // 数据插入更新条数
        int insertCount = 0;
        // step2 获取统计日期为totalDate，交易日期TRANS_DATE
        Map<String, Object> queryMap = new HashMap<String, Object>();
        queryMap.put("totalDate", totalDate);
        queryMap.put("clueOriginChannel", "clueOriginChannel");
        queryMap.put("clueStatus", "clueStatus");
        queryMap.put("artifOrg", "artifOrg");
        queryMap.put("outletsOrg", "outletsOrg");
        queryMap.put("marketStaff", "marketStaff");
        queryMap.put("clueType", "clueType");
        
        // step3 select语句 group分组查询当前数据，CLUE_ORIGIN_CHANNEL,CLUE_STATUS,ARTIF_ORG,OUTLETS_ORG,MARKET_STAFF,CLUE_TYPE
        List<Map<String, Object>> lstMarketClueTotal = this.tblMarketClueMngMapper.selectMarketClueTotalByGroup(queryMap);
        // step4 判断查询结果list，如果为空，打印日志，当前T日期 无需统计数据，返回true
        if (lstMarketClueTotal == null || lstMarketClueTotal.size() < 1) {
        	logger.warn("营销线索统表数据--统计业务--lstMarketClueTotal查询结果为空");
        	return true;
        }
        //batchInsert list列表
        List<TblMarketClueTotal> lstTblMarketClueTotal = new ArrayList<TblMarketClueTotal>();
        // step5 循环查询结果list，增加赋值TOTAL_ID
        for(Map<String, Object> marketClueTotalMap : lstMarketClueTotal) {
        	TblMarketClueTotal tblMarketClueTotal = new TblMarketClueTotal();
            //  统计ID
        	tblMarketClueTotal.setTotalId(super.getKey0_Z(DbTblKeyConst.DB_TBL_KEY_TOTAL_ID, 32));
            //  线索来源渠道 MSHOP
        	tblMarketClueTotal.setClueOriginChannel((String)marketClueTotalMap.get("clueOriginChannel"));
            //  统计日期-yyyyMMdd
        	tblMarketClueTotal.setTotalDate((String)marketClueTotalMap.get("clueDate"));
            //  线索状态 0-已办理 1-新线索 2-待领用 3-已领用 4-待办理
            tblMarketClueTotal.setClueType((String)marketClueTotalMap.get("clueStatus"));
            //  法人机构 为空-省社
            tblMarketClueTotal.setArtifOrg((String)marketClueTotalMap.get("artifOrg"));
            //  网点机构 为空-省社
            tblMarketClueTotal.setOutletsOrg((String)marketClueTotalMap.get("outletsOrg"));
            //  营销人员
            tblMarketClueTotal.setMarketStaff((String)marketClueTotalMap.get("marketStaff"));
            //  线索类型
            tblMarketClueTotal.setClueType((String)marketClueTotalMap.get("clueType"));
            //  营销数
            tblMarketClueTotal.setMarketCount(String.valueOf(marketClueTotalMap.get("marketCount")));
        	// 放入lst中
            lstTblMarketClueTotal.add(tblMarketClueTotal);
        }
        // step6 插入统计数据 batchInsert
        insertCount = this.tblMarketClueTotalMapper.insertBatch(lstTblMarketClueTotal);
        logger.info("营销线索统表数据--统计业务--插入统计数据条数--insertCount：" + insertCount);
        if(insertCount > 0) {
        	insertResult = true;
        }
        logger.info("营销线索统表数据--统计业务--结束--insertResult：" + insertResult);
        return insertResult;
	}
	
	/**
	 * @根据已办理日期删除营销线索管理表数据
	 * @param transDate 已办理日期
	 * @param delCount 删除数量
	 * @return
	 * @throws Exception
	 */
	public boolean delTblMarketClueMng(String transDate, int delCount) throws Exception {
		logger.info("营销线索管理表--删除--业务开始--transDate：" + transDate);
		// 数据删除结果
        boolean delResult = false;
        // 数据删除-根目录 mshop/appuser/backup
        String rootFilePath = dbaMobileConfig.getDatabackupFilePath();
        // 删除文件前缀--prefix
        String visitFilePrefix = "TBL_MARKET_CLUE_MNG_DEL_";		
        // step1 如果mshop/appuser/backup/20220823目录下，TBL_MARKET_CLUE_MNG_DEL_20220823_OK.txt文件存在，当前删除任务跳过
        String okFileName = visitFilePrefix + transDate + "_OK.txt";
        // totalDate备份日期的ok文件路径
        String okFilePath = rootFilePath + "/" + transDate;
        String okFilePathName = okFilePath + "/" + okFileName;
        if(FileUtil.fileExists(okFilePathName)) {
        	logger.warn("营销线索管理表--删除--业务--" + okFilePathName + "已存在，当前删除任务跳过");
        	return true;
        }
        int count = delCount;
        Map<String, Object> mpParam = new HashMap<String, Object>();
		// 访问日期
		mpParam.put("transDate", transDate);
		// 删除数量
		mpParam.put("delCount", delCount);
		// step2 根据日期删除数据
        while (count >= delCount) {
			count = super.tblMarketClueMngMapper.deleteMarketClueMngByTotalDate(mpParam);
			logger.info("营销线索管理表--删除--业务--本次删除count：" + count);
		}
        // step3 生成ok文件 文件名称：【表名+日期+ok】
     	FileUtil.fileCreate(okFilePath, okFilePathName);
     	delResult = true;
     	logger.info("营销线索管理表--删除--业务结束--");
     	return delResult;
	}
	
	/**
	 * @更新:营销微信推送表-性能优化
	 * @return
	 * @throws Exception
	 */
	public int updateMarketClueMngOptim() throws Exception {
		return super.tblMarketClueMngMapper.updateMarketClueMngOptim();
	}
}
