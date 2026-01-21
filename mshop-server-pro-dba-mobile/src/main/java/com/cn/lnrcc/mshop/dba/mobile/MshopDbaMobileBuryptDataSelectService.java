package com.cn.lnrcc.mshop.dba.mobile;

import java.math.BigDecimal;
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

import com.cn.lnrcc.mshop.bean.mobile.ImNetworkWithBLOBs;
import com.cn.lnrcc.mshop.bean.mobile.TblUserPeroftmData;
import com.cn.lnrcc.mshop.bean.mobile.TblUserServiceAmount;
import com.cn.lnrcc.mshop.bean.mobile.TblUserVisitAmount;
import com.cn.lnrcc.mshop.common.CommonsConst;
import com.cn.lnrcc.mshop.common.MessageConst;
import com.cn.lnrcc.mshop.config.DbaMobileConfig;
import com.cn.lnrcc.mshop.dba.mobile.base.MshopDbaMobileBuryptDataSelectBaseService;
import com.cn.lnrcc.mshop.plug.redis.CacheInterface;
import com.cn.lnrcc.utils.file.FileUtil;
import com.cn.lnrcc.utils.json.JsonUtil;
import com.cn.lnrcc.utils.zip.ZipUtil;

/**
 * @金信微金融数据层手机端埋点数据业务层
 * @author 包洪利
 */
@Service(interfaceClass = MshopDbaMobileBuryptDataSelectInterface.class, timeout = 120000)
@Component
public class MshopDbaMobileBuryptDataSelectService extends MshopDbaMobileBuryptDataSelectBaseService implements MshopDbaMobileBuryptDataSelectInterface {

    private final static Logger logger = LoggerFactory.getLogger(MshopDbaMobileBuryptDataSelectService.class);

    /** 数据层--mshop数据层手机端服务群配置 */
    @Autowired
    private DbaMobileConfig dbaMobileConfig;

    /** Redis缓存服务 */
    @Reference(timeout = 120000)
    private CacheInterface cacheInterface;
    
    /** 金信微金融数据层手机端通用管理接口 */
    @Reference(timeout = 120000)
    private MshopDbaMobileCommonMngSelectInterface mshopDbaMobileCommonMngSelectInterface;
    
    /** 金信微金融数据层手机端营销管理接口 */
    @Reference(timeout = 120000)
    private MshopDbaMobileMarketMngSelectInterface mshopDbaMobileMarketMngSelectInterface;

    /** 金信微金融数据层手机端网点管理接口 */
    @Reference(timeout = 120000)
    private MshopDbaMobileOutletsMngSelectInterface mshopDbaMobileOutletsMngSelectInterface;

    /**
     * @查询:用户访问量表-最新用户信息
     * @param visitDate 访问日期
     * @param startCount 开始行（大于0并且包含当前行）
     * @param returnCount 返回条数
     * @return
     */
	public List<Map<String, Object>> selectUserInfoByVisitDate(String visitDate,
			int startCount, int returnCount) throws Exception {
		logger.info("查询:用户访问量表-最新用户信息业务开始--visitDate:" + visitDate + "--startCount:" + startCount + "--returnCount:" + returnCount);
		Map<String, Object> mpParam = new HashMap<String, Object>();
		mpParam.put("visitDate", visitDate);
		mpParam.put("startCount", startCount - 1);
		mpParam.put("returnCount", returnCount);
		return super.tblUserVisitAmountMapper.selectUserInfoByVisitDate(mpParam);
	}
	
	/**
	 * 备份-用户访问数据备份
	 * @author jiang66
	 * @version v1.0
	 * @param visitDate 要备份的数据日期
	 * @param bakCount 一次备份条目数
	 * @return
	 * @throws Exception
	 */
	public boolean  backUpUserVisitData(String visitDate, int bakCount) throws Exception{
		logger.info("用户访问量表数据--备份--业务开始--visitDate：" + visitDate);
		// 数据备份结果
        boolean backUpResult = false;
        // 数据备份-根目录 mshop/appuser/backup
        String rootFilePath = dbaMobileConfig.getDatabackupFilePath();
        // 本次数据备份文件目录：根目录+/20220823/visit
        String visitFilePath = rootFilePath + "/" + visitDate + "/" + "visit";
        // 备份文件前缀--prefix
        String visitFilePrefix = "TBL_USER_VISIT_AMOUNT_BACK_UP_";		
        // step1 如果mshop/appuser/backup/20220823目录下，TBL_USER_VISIT_AMOUNT_TOTAL_BACK_UP_20220823_OK.txt文件存在，当前备份任务跳过
        String okFileName = visitFilePrefix + visitDate + "_OK.txt";
        // visitDate备份日期的ok文件路径
        String okFilePath = rootFilePath + "/" + visitDate;
        String okFilePathName = okFilePath + "/" + okFileName;
        if(FileUtil.fileExists(okFilePathName)) {
        	logger.warn("用户访问量表数据--备份--业务--" + okFilePathName + "已存在，当前备份任务跳过");
        	return true;
        }
        // 循环条件
        boolean continueSearch = true;
        // 开始行 （包含当前行）
        int startCount = 0;
        // 文件数
        int fileNum = 1;
        Map<String, Object> queryMap = new HashMap<String, Object>();
        queryMap.put("visitDate", visitDate);
        queryMap.put("bakCount", bakCount);
        while(continueSearch) {
        	queryMap.put("startCount", startCount);
            // step2 根据visitDate startCount returnCount 查询数据【orderby totalId】
        	List<TblUserVisitAmount> visitLst = super.tblUserVisitAmountMapper.selectBackUpByRow(queryMap);
            // step3 判断查询返回lst是否为空，如果为空，打印日志，返回true
        	if(visitLst.size() < 1) {
        		// 不在继续查询
        		continueSearch = false;
        		logger.warn("用户访问量表数据--备份--业务--" + visitLst + "查询返回为空，循环结束");
        		break;
        	}
        	// step4 循环lst，转为json格式，存入待写lstBrhInfo中
        	//写入txt文档的每一行数据的list集合
    		List<String> writeLstBrhInfo = new ArrayList<String>();
        	for(TblUserVisitAmount visitAmount : visitLst) {
        		String writeBrhInfo = JsonUtil.beanToJson(visitAmount);
        		writeLstBrhInfo.add(writeBrhInfo);
        	}
            // step5 写入文件  文件名称：【表名+日期+序号】
        	String strPathName = visitFilePath + "/" + visitFilePrefix + visitDate + "_" + fileNum + ".txt";
        	FileUtil.fileWrite(strPathName, writeLstBrhInfo);
        	startCount = bakCount * fileNum;
        	fileNum = fileNum + 1;
        }
        // step7 生成ok文件 文件名称：【表名+日期+ok】
		FileUtil.fileCreate(okFilePath, okFilePathName);
        // step8 生成压缩文件  文件名称：【表名+ 日期】
		String zipFilePath = okFilePath;
		String zipFilePathName = zipFilePath + "/" + visitFilePrefix + visitDate + ".zip";
		String filePathName = visitFilePath;
		boolean zipResult = ZipUtil.zipFile(filePathName, zipFilePathName, "");
		logger.info("用户访问量表数据--备份--业务--压缩文件--压缩结果zipResult：" + zipResult);
		if(zipResult) {
			// 备份成功后删除文件
			FileUtil.pathDelete(visitFilePath);
			// step9 备份成功
			backUpResult = true;
		}
        logger.info("用户访问量表数据--备份--业务结束--");
		return backUpResult;
	}
	
	/**
	 * 备份-用户业务数据备份
	 * @author jiang66 
	 * @version v1.0 2022-11-02
	 * @param visitDate 要备份的数据日期
	 * @param bakCount 一次备份条目数
	 * @return
	 * @throws Exception
	 */
	public boolean backUpUserServiceData(String visitDate, int bakCount) throws Exception{
		logger.info("用户业务量表数据--备份--业务开始--visitDate：" + visitDate);
		// 数据备份结果
        boolean backUpResult = false;
        // 数据备份-根目录 mshop/appuser/backup
        String rootFilePath = dbaMobileConfig.getDatabackupFilePath();
        // 本次数据备份文件目录：根目录+/20220823/service
        String serviceFilePath = rootFilePath + "/" + visitDate + "/" + "service";
        // 备份文件前缀--prefix
        String serviceFilePrefix = "TBL_USER_SERVICE_AMOUNT_BACK_UP_";		
        // step1 如果mshop/appuser/backup/20220823目录下，TBL_USER_SERVICE_AMOUNT_BACK_UP_20220823_OK.txt文件存在，当前备份任务跳过
        String okFileName = serviceFilePrefix + visitDate + "_OK.txt";
        // visitDate备份日期的ok文件路径
        String okFilePath = rootFilePath + "/" + visitDate;
        String okFilePathName = okFilePath + "/" + okFileName;
        if (FileUtil.fileExists(okFilePathName)) {
        	logger.warn("用户业务量表数据--备份--业务--" + okFilePathName + "已存在，当前备份任务跳过");
        	return true;
        }
        // 循环条件
        boolean continueSearch = true;
        // 开始行 （包含当前行）
        int startCount = 0;
        // 文件数
        int fileNum = 1;
        Map<String, Object> queryMap = new HashMap<String, Object>();
        queryMap.put("visitDate", visitDate);
        queryMap.put("bakCount", bakCount);
        while(continueSearch) {
        	queryMap.put("startCount", startCount);
            // step2 根据visitDate startCount returnCount 查询数据【orderby totalId】
        	List<TblUserServiceAmount> serviceLst = super.tblUserServiceAmountMapper.selectBackUpByRow(queryMap);
            // step3 判断查询返回lst是否为空，如果为空，打印日志，返回true
        	if(serviceLst.size() < 1) {
        		// 不在继续查询
        		continueSearch = false;
        		logger.warn("用户业务量表数据--备份--业务--" + serviceLst + "查询返回为空，循环结束");
        		break;
        	}
        	// step4 循环lst，转为json格式，存入待写lstBrhInfo中
        	//写入txt文档的每一行数据的list集合
    		List<String> writeLstBrhInfo = new ArrayList<String>();
        	for(TblUserServiceAmount serviceAmount : serviceLst) {
        		String writeBrhInfo = JsonUtil.beanToJson(serviceAmount);
        		writeLstBrhInfo.add(writeBrhInfo);
        	}
            // step5 写入文件  文件名称：【表名+日期+序号】
        	String strPathName = serviceFilePath + "/" + serviceFilePrefix + visitDate + "_" + fileNum + ".txt";
        	FileUtil.fileWrite(strPathName, writeLstBrhInfo);
        	startCount = bakCount * fileNum;
        	fileNum = fileNum + 1;
        }
        // step7 生成ok文件 文件名称：【表名+日期+ok】
		FileUtil.fileCreate(okFilePath, okFilePathName);
        // step8 生成压缩文件  文件名称：【表名+ 日期】
		String zipFilePath = okFilePath;
		String zipFilePathName = zipFilePath + "/" + serviceFilePrefix + visitDate + ".zip";
		String filePathName = serviceFilePath;
		boolean zipResult = ZipUtil.zipFile(filePathName, zipFilePathName, "");
		logger.info("用户业务量表数据--备份--业务--压缩文件--压缩结果zipResult：" + zipResult);
		if(zipResult) {
			// 备份成功后删除文件
			FileUtil.pathDelete(serviceFilePath);
			// step9 备份成功
			backUpResult = true;
		}
        logger.info("用户业务量表数据--备份--业务结束--");
		return backUpResult;
	}
	
	/**
	 * @获取用户访问统计信息
	 * @param totalDate 统计日期
	 * @param wechatAppId 微信小程序ID
	 * @param artifOrg 法人机构
	 * @param outletsOrg 网点机构
	 * @param custMngId 客户经理ID
	 * @return
	 * @throws Exception
	 */
	public Map<String, Object> getUserVisitTotalInfo(String totalDate, String wechatAppId, String artifOrg, String outletsOrg, String custMngId) throws Exception {
        logger.info("获取用户访问统计信息业务--开始--totalDate:" + totalDate + "--wechatAppId:" + wechatAppId + "--artifOrg:" + artifOrg + "--outletsOrg:" + outletsOrg + "--custMngId:" + custMngId);
		// 返回结果
        Map<String, Object> mpResp = new HashMap<String, Object>();
        
        try {
        	
			// 查询参数
			Map<String, Object> queryMap = new HashMap<String, Object>();
			// 微信APPID
			queryMap.put("wechatAppId", wechatAppId);
			// 法人机构
			queryMap.put("artifOrg", artifOrg);
			// 网点机构
			queryMap.put("outletsOrg", outletsOrg);
			// 客户经理
			queryMap.put("custMngId", custMngId);
			// step1. 统计表查询总数【根据业务类型分组】
			List<Map<String, Object>> userVisitLst = super.tblUserVisitAmountTotalMapper.selectUserVisitTotalByGroupCondit(queryMap);
			// 统计日期，查询visit_date=totalDate
			queryMap.put("totalDate", totalDate);
			// step2. 访问表查询日增【根据业务类型分组】
			List<Map<String, Object>> userVisitDateLst = super.tblUserVisitAmountMapper.selectUserVisitTotalByGroupCondit(queryMap);
			// 访问量统计表 map组合【总数：1000；日增：100；业务类型列表：[{业务类型：1， 业务名称：XXX，总数：10，新增：5}， {业务类型：2， 业务名称：XXX，总数：10，新增：5}]】
			Map<String, Object> userVisitTotalMap = new HashMap<String, Object>();
			// 访问量业务类型map【{业务类型：1， 业务名称：XXX，总数：10，新增：5}， {业务类型：2， 业务名称：XXX，总数：10，新增：5}】
			Map<String, Object> visitServiceTypeMap = new HashMap<String, Object>();
			// 统计表总数
			long totalCount = 0l;
			// 日增量总数
			long dateCount = 0l;
			// 应用ID
			String dataStatisticsAppId = dbaMobileConfig.getAppid();
			// 访问服务--类型区分
			String dataStatisticsTypeDiff = dbaMobileConfig.getVisitTypeDiff();
			
			if (userVisitLst != null && userVisitLst.size() > 0) {
				logger.info("获取用户访问统计信息业务--用户总计:" + userVisitLst.toString());
				for (Map<String, Object> userVisitMap : userVisitLst) {
					// serviceType ,wechatAppId ,artifOrg ,outletsOrg ,custMngId ,totalCount 
					String serviceType = (String) userVisitMap.get("serviceType");
					Double visitMaptotalCountDouble = (Double) userVisitMap.get("totalCount");
					long visitMaptotalCountLong = new BigDecimal(visitMaptotalCountDouble.toString()).divide(new BigDecimal("1"), 0, BigDecimal.ROUND_HALF_UP).longValue();
					totalCount = totalCount + visitMaptotalCountLong;
					if (visitServiceTypeMap.containsKey(serviceType)) {
						Map<String, Object> visitServiceTypeMapSub = (Map<String, Object>) visitServiceTypeMap.get(serviceType);
						String totalCountSub = (String) visitServiceTypeMapSub.get("totalCount");
						if (super.isEmpty(totalCountSub)) {
							visitServiceTypeMapSub.put("totalCount", String.valueOf(totalCountSub));
						} else {
							visitServiceTypeMapSub.put("totalCount", String.valueOf(Long.valueOf(totalCountSub) + visitMaptotalCountLong));
						}
						visitServiceTypeMap.put(serviceType, visitServiceTypeMapSub);
					} else {
						Map<String, Object> visitServiceTypeMapSub = new HashMap<String, Object>();
						visitServiceTypeMapSub.put("userType", serviceType);
						Map<String, Object> codeMap = mshopDbaMobileCommonMngSelectInterface.getCodeValueInfo(dataStatisticsAppId, dataStatisticsTypeDiff, serviceType);
						if(MessageConst.RETURN_CODE_0.equals((String)codeMap.get("errorCode"))) {
							String serviceName = (String)codeMap.get("constValue");
							visitServiceTypeMapSub.put("userName", serviceName);
						}
						visitServiceTypeMapSub.put("totalCount", String.valueOf(visitMaptotalCountLong));
						visitServiceTypeMapSub.put("dateCount", "0");
						visitServiceTypeMap.put(serviceType, visitServiceTypeMapSub);
					}
				}
			}
			
			if (userVisitDateLst != null && userVisitDateLst.size() > 0) {
				logger.info("获取用户访问统计信息业务--用户日增:" + userVisitDateLst.toString());
				for (Map<String, Object> userVisitDateMap : userVisitDateLst) {
					String serviceType = (String) userVisitDateMap.get("serviceType");
					long visitDateMaptotalCount = (Long) userVisitDateMap.get("visitCount");
					dateCount = dateCount + visitDateMaptotalCount;
					if (visitServiceTypeMap.containsKey(serviceType)) {
						Map<String, Object> visitServiceTypeMapSub = (Map<String, Object>) visitServiceTypeMap.get(serviceType);
						String visitMapdateCount = (String) visitServiceTypeMapSub.get("dateCount");
						if (super.isEmpty(visitMapdateCount)) {
							visitServiceTypeMapSub.put("dateCount", String.valueOf(visitDateMaptotalCount));
						} else {
							visitServiceTypeMapSub.put("dateCount", String.valueOf(Long.valueOf(visitMapdateCount) + visitDateMaptotalCount));
						}
						String visitMaptotalCount = (String) visitServiceTypeMapSub.get("totalCount");
						if (super.isEmpty(visitMaptotalCount)) {
							visitServiceTypeMapSub.put("totalCount", String.valueOf(visitDateMaptotalCount));
						} else {
							visitServiceTypeMapSub.put("totalCount", String.valueOf(Long.valueOf(visitMaptotalCount) + visitDateMaptotalCount));
						}
						visitServiceTypeMap.put(serviceType, visitServiceTypeMapSub);
					} else {
						Map<String, Object> visitServiceTypeMapSub = new HashMap<String, Object>();
						visitServiceTypeMapSub.put("userType", serviceType);
						Map<String, Object> codeMap = mshopDbaMobileCommonMngSelectInterface.getCodeValueInfo(dataStatisticsAppId, dataStatisticsTypeDiff, serviceType);
						if(MessageConst.RETURN_CODE_0.equals((String)codeMap.get("errorCode"))) {
							String serviceName = (String)codeMap.get("constValue");
							visitServiceTypeMapSub.put("userName", serviceName);
						}
						visitServiceTypeMapSub.put("totalCount", String.valueOf(visitDateMaptotalCount));
						visitServiceTypeMapSub.put("dateCount", String.valueOf(visitDateMaptotalCount));
						visitServiceTypeMap.put(serviceType, visitServiceTypeMapSub);
					}
				}
			}
			
			// 返回页面总数为 统计表总数+日增总数
			totalCount = totalCount + dateCount;
			// 访问量总数
			userVisitTotalMap.put("totalCount", String.valueOf(totalCount));
			// 访问量日增
			userVisitTotalMap.put("dateCount", String.valueOf(dateCount));
			if (visitServiceTypeMap.size() > 0) {
				List<Map<String, Object>>  visitServiceTotalLst = new ArrayList<Map<String, Object>>();
				for (String key : visitServiceTypeMap.keySet()) {
					visitServiceTotalLst.add((Map<String, Object>) visitServiceTypeMap.get(key));
				}
				userVisitTotalMap.put("subTotal", visitServiceTotalLst);
			}
	
	        // 用户访问统计信息
	        mpResp.put("userTotalInfo", userVisitTotalMap);
	        // 返回状态码
	        mpResp.put("errorCode", MessageConst.RETURN_CODE_0);
	        // 业务状态码
	        mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000000001);
	    } catch (Exception e) {
	    	logger.error("获取用户访问统计信息业务异常--" + e.getMessage(), e);
	        // 返回状态码
	        mpResp.put("errorCode", MessageConst.RETURN_CODE_1);
	        // 业务状态码
	        mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000000002);
	    }
        logger.info("获取用户访问统计信息业务--结束");
        return mpResp;
	}
	
	/**
	 * @获取业务统计量信息
	 * @author 牟林
	 * @param totalDate 统计日期
	 * @param wechatAppId 微信小程序ID
	 * @param artifOrg 法人机构
	 * @param outletsOrg 网点机构
	 * @param custMngId 客户经理ID
	 * @return
	 * @throws Exception
	 */
	public Map<String, Object> getServiceTotalInfo(String totalDate, String wechatAppId, String artifOrg, String outletsOrg, String custMngId) throws Exception {
	    logger.info("获取统计业务信息--开始--totalDate:" + totalDate + "--wechatAppId:" + wechatAppId + "--artifOrg:" + artifOrg + "--outletsOrg:" + outletsOrg + "--custMngId:" + custMngId);
		// 返回结果
        Map<String, Object> mpResp = new HashMap<String, Object>();
        try {
        	
			// 查询参数
			Map<String, Object> queryMap = new HashMap<String, Object>();
			// 微信APPID
			queryMap.put("wechatAppId", wechatAppId);
			// 法人机构
			queryMap.put("artifOrg", artifOrg);
			// 网点机构
			queryMap.put("outletsOrg", outletsOrg);
			// 客户经理
			queryMap.put("custMngId", custMngId);
			// step1. 统计表查询总数【根据业务类型分组】
			List<Map<String, Object>> userVisitLst = super.tblUserServiceAmountTotalMapper.selectUserServiceTotal(queryMap);
			// 统计日期，查询visit_date=totalDate
			queryMap.put("totalDate", totalDate);
			// step2. 访问表查询日增【根据业务类型分组】
			List<Map<String, Object>> userVisitDateLst = super.tblUserServiceAmountMapper.selectUserServiceTotal(queryMap);
			// 访问量统计表 map组合【总数：1000；日增：100；业务类型列表：[{业务类型：1， 业务名称：XXX，总数：10，新增：5}， {业务类型：2， 业务名称：XXX，总数：10，新增：5}]】
			Map<String, Object> userVisitTotalMap = new HashMap<String, Object>();
			// 访问量业务类型map【{业务类型：1， 业务名称：XXX，总数：10，新增：5}， {业务类型：2， 业务名称：XXX，总数：10，新增：5}】
			Map<String, Object> visitServiceTypeMap = new HashMap<String, Object>();
			// 统计表总数
			long totalCount = 0l;
			// 日增量总数
			long dateCount = 0l;
			// 应用ID
			String dataStatisticsAppId = dbaMobileConfig.getAppid();
			// 访问服务--类型区分
			String dataStatisticsTypeDiff = dbaMobileConfig.getServiceTypeDiff();
			//logger.info("获取业务类型:" + dataStatisticsTypeDiff);
			//String dataStatisticsTypeDiff = "1003";
			
			if (userVisitLst != null && userVisitLst.size() > 0) {
				logger.info("获取统计业务--基于TOTAL表:" + userVisitLst.toString());
				for (Map<String, Object> userVisitMap : userVisitLst) {
					// serviceType ,wechatAppId ,artifOrg ,outletsOrg ,custMngId ,totalCount 
					String serviceType = (String) userVisitMap.get("serviceType");
					Double visitMaptotalCountDouble = (Double) userVisitMap.get("totalCount");
					long visitMaptotalCountLong = new BigDecimal(visitMaptotalCountDouble.toString()).divide(new BigDecimal("1"), 0, BigDecimal.ROUND_HALF_UP).longValue();
					totalCount = totalCount + visitMaptotalCountLong;
					if (visitServiceTypeMap.containsKey(serviceType)) {
						Map<String, Object> visitServiceTypeMapSub = (Map<String, Object>) visitServiceTypeMap.get(serviceType);
						String totalCountSub = (String) visitServiceTypeMapSub.get("totalCount");
						if (super.isEmpty(totalCountSub)) {
							visitServiceTypeMapSub.put("totalCount", String.valueOf(totalCountSub));
						} else {
							visitServiceTypeMapSub.put("totalCount", String.valueOf(Long.valueOf(totalCountSub) + visitMaptotalCountLong));
						}
						visitServiceTypeMap.put(serviceType, visitServiceTypeMapSub);
					} else {
						Map<String, Object> visitServiceTypeMapSub = new HashMap<String, Object>();
						visitServiceTypeMapSub.put("userType", serviceType);
						Map<String, Object> codeMap = mshopDbaMobileCommonMngSelectInterface.getCodeValueInfo(dataStatisticsAppId, dataStatisticsTypeDiff, serviceType);
						if(MessageConst.RETURN_CODE_0.equals((String)codeMap.get("errorCode"))) {
							String serviceName = (String)codeMap.get("constValue");
							visitServiceTypeMapSub.put("userName", serviceName);
						}
						visitServiceTypeMapSub.put("totalCount", String.valueOf(visitMaptotalCountLong));
						visitServiceTypeMapSub.put("dateCount", "0");
						visitServiceTypeMap.put(serviceType, visitServiceTypeMapSub);
					}
				}
			}
			
			if (userVisitDateLst != null && userVisitDateLst.size() > 0) {
				logger.info("获取统计业务--基于非TOTAL表:" + userVisitDateLst.toString());
				for (Map<String, Object> userVisitDateMap : userVisitDateLst) {
					String serviceType = (String) userVisitDateMap.get("serviceType");
					long visitDateMaptotalCount = (Long) userVisitDateMap.get("visitCount");
					dateCount = dateCount + visitDateMaptotalCount;
					if (visitServiceTypeMap.containsKey(serviceType)) {
						Map<String, Object> visitServiceTypeMapSub = (Map<String, Object>) visitServiceTypeMap.get(serviceType);
						String visitMapdateCount = (String) visitServiceTypeMapSub.get("dateCount");
						if (super.isEmpty(visitMapdateCount)) {
							visitServiceTypeMapSub.put("dateCount", String.valueOf(visitDateMaptotalCount));
						} else {
							visitServiceTypeMapSub.put("dateCount", String.valueOf(Long.valueOf(visitMapdateCount) + visitDateMaptotalCount));
						}
						String visitMaptotalCount = (String) visitServiceTypeMapSub.get("totalCount");
						if (super.isEmpty(visitMaptotalCount)) {
							visitServiceTypeMapSub.put("totalCount", String.valueOf(visitDateMaptotalCount));
						} else {
							visitServiceTypeMapSub.put("totalCount", String.valueOf(Long.valueOf(visitMaptotalCount) + visitDateMaptotalCount));
						}
						visitServiceTypeMap.put(serviceType, visitServiceTypeMapSub);
					} else {
						Map<String, Object> visitServiceTypeMapSub = new HashMap<String, Object>();
						visitServiceTypeMapSub.put("userType", serviceType);
						Map<String, Object> codeMap = mshopDbaMobileCommonMngSelectInterface.getCodeValueInfo(dataStatisticsAppId, dataStatisticsTypeDiff, serviceType);
						if(MessageConst.RETURN_CODE_0.equals((String)codeMap.get("errorCode"))) {
							String serviceName = (String)codeMap.get("constValue");
							visitServiceTypeMapSub.put("userName", serviceName);
						}
						visitServiceTypeMapSub.put("totalCount", String.valueOf(visitDateMaptotalCount));
						visitServiceTypeMapSub.put("dateCount", String.valueOf(visitDateMaptotalCount));
						visitServiceTypeMap.put(serviceType, visitServiceTypeMapSub);
					}
				}
			}
			
			// 返回页面总数为 统计表总数+日增总数
			totalCount = totalCount + dateCount;
			// 访问量总数
			userVisitTotalMap.put("totalCount", String.valueOf(totalCount));
			// 访问量日增
			userVisitTotalMap.put("dateCount", String.valueOf(dateCount));
			if (visitServiceTypeMap.size() > 0) {
				List<Map<String, Object>>  visitServiceTotalLst = new ArrayList<Map<String, Object>>();
				for (String key : visitServiceTypeMap.keySet()) {
					visitServiceTotalLst.add((Map<String, Object>) visitServiceTypeMap.get(key));
				}
				userVisitTotalMap.put("subTotal", visitServiceTotalLst);
			}

	        // 用户访问统计信息
	        mpResp.put("userTotalInfo", userVisitTotalMap);
	        // 返回状态码
	        mpResp.put("errorCode", MessageConst.RETURN_CODE_0);
	        // 业务状态码
	        mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000000001);
        } catch (Exception e) {
        	logger.error("获取统计业务信息业务异常--" + e.getMessage(), e);
	        // 返回状态码
	        mpResp.put("errorCode", MessageConst.RETURN_CODE_1);
	        // 业务状态码
	        mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000000002);
        }
        logger.info("获取统计业务信息--结束");
        return mpResp;
	}
	
	/**
	 * @获取活跃客户数据
	 * @param wechatAppId 微信小程序ID
	 * @param artifOrg 法人机构
	 * @param outletsOrg 网点机构
	 * @param mpClueRule 线索规则
	 * @return
	 * @throws Exception
	 */
	public Map<String, Object> getActiveCustData(String wechatAppId, String artifOrg, 
			String outletsOrg, Map<String, Object> mpClueRule) throws Exception {
	    logger.info("获取活跃客户数据业务开始--wechatAppId:" + wechatAppId + "--artifOrg:" + artifOrg + 
	    		"--outletsOrg:" + outletsOrg + "--线索规则:" + mpClueRule.toString());
		// 返回结果
        Map<String, Object> mpResp = new HashMap<String, Object>();
        try {
			// 查询参数
			Map<String, Object> queryMap = new HashMap<String, Object>();
			// 微信APPID
			queryMap.put("wechatAppId", wechatAppId);
			// 法人机构
			if (super.isNotEmpty(artifOrg)) {
				queryMap.put("artifOrg", artifOrg);
			}
			// 网点机构
			if (super.isNotEmpty(outletsOrg)) {
				queryMap.put("outletsOrg", outletsOrg);
			}
		    // 统计时间长度 默认60分钟
		    int totalTimeLength = dbaMobileConfig.getTotalTimeLength();
		    if (mpClueRule.get("totalTimeLength") != null) {
		    	totalTimeLength = Integer.valueOf((String) mpClueRule.get("totalTimeLength"));
		    }
		    String startTime = super.getCompareDate(super.getDatetime(), "yyyyMMddHHmmss", 2, false, totalTimeLength);
		    String startDate = super.formatDate(startTime, "yyyyMMddHHmmss", "yyyyMMdd");
		    String visitDate = super.getDate();
		    if (startDate.equals(visitDate)) {
				// 跨日标识 非即标识跨日
				queryMap.put("ident", "0");
				// 当前访问日期
				queryMap.put("visitDate", super.getDate());
		    }
			// 统计访问的开始时间
			queryMap.put("startTime", startTime);
			// 访问的业务场景量
		    if (mpClueRule.get("serviceSceneAmount") != null) {
				queryMap.put("serviceCount", Integer.valueOf((String) mpClueRule.get("serviceSceneAmount")));
		    } else {
				queryMap.put("serviceCount", dbaMobileConfig.getServiceSceneAmount());
		    }
			// 访问的业务量
		    if (mpClueRule.get("serviceAmount") != null) {
				queryMap.put("visitCount", Integer.valueOf((String) mpClueRule.get("serviceAmount")));
		    } else {
				queryMap.put("visitCount", dbaMobileConfig.getServiceAmount());
		    }
			List<Map<String, Object>> custData = super.tblUserServiceAmountMapper.selectActiveCustDataByDynamicCondit(queryMap);
	        // 活跃客户数据 
	        mpResp.put("custData", custData);
	        // 返回状态码
	        mpResp.put("errorCode", MessageConst.RETURN_CODE_0);
	        // 业务状态码
	        mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000000001);
        } catch (Exception e) {
        	logger.error("获取活跃客户数据业务异常--" + e.getMessage(), e);
	        // 返回状态码
	        mpResp.put("errorCode", MessageConst.RETURN_CODE_1);
	        // 业务状态码
	        mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000000002);
        }
        logger.info("获取活跃客户数据业务结束");
        return mpResp;
    }
	
	/**
	 * @获取客户营销产品数据
	 * @param wechatAppId 微信小程序ID
	 * @param artifOrg 法人机构
	 * @param outletsOrg 网点机构
	 * @param mpClueRule 线索规则
	 * @return
	 * @throws Exception
	 */
	public Map<String, Object> getCustMarketProductData(String wechatAppId, String artifOrg, 
			String outletsOrg, Map<String, Object> mpClueRule) throws Exception {
	    logger.info("获取客户营销产品数据业务开始--wechatAppId:" + wechatAppId + "--artifOrg:" + artifOrg + 
	    		"--outletsOrg:" + outletsOrg + "--线索规则:" + mpClueRule.toString());
		// 返回结果
        Map<String, Object> mpResp = new HashMap<String, Object>();
        try {
			// 查询参数
			Map<String, Object> queryMap = new HashMap<String, Object>();
			// 微信APPID
			queryMap.put("wechatAppId", wechatAppId);
			// 法人机构
			if (super.isNotEmpty(artifOrg)) {
				queryMap.put("artifOrg", artifOrg);
			}
			// 网点机构
			if (super.isNotEmpty(outletsOrg)) {
				queryMap.put("outletsOrg", outletsOrg);
			}
		    // 统计时间长度 默认60分钟
		    int totalTimeLength = dbaMobileConfig.getTotalTimeLength();
		    if (mpClueRule.get("totalTimeLength") != null) {
		    	totalTimeLength = Integer.valueOf((String) mpClueRule.get("totalTimeLength"));
		    }
		    String startTime = super.getCompareDate(super.getDatetime(), "yyyyMMddHHmmss", 2, false, totalTimeLength);
		    String startDate = super.formatDate(startTime, "yyyyMMddHHmmss", "yyyyMMdd");
		    String visitDate = super.getDate();
		    if (startDate.equals(visitDate)) {
				// 跨日标识 非即标识跨日
				queryMap.put("ident", "0");
				// 当前访问日期
				queryMap.put("visitDate", super.getDate());
		    }
			// 统计访问的开始时间
			queryMap.put("startTime", startTime);
			// 访问的业务场景量
		    if (mpClueRule.get("peroftmSceneAmount") != null) {
				queryMap.put("serviceCount", Integer.valueOf((String) mpClueRule.get("peroftmSceneAmount")));
		    } else {
				queryMap.put("serviceCount", dbaMobileConfig.getServiceSceneAmount());
		    }
			// 访问的业务量
		    if (mpClueRule.get("peroftmAmount") != null) {
				queryMap.put("visitCount", Integer.valueOf((String) mpClueRule.get("peroftmAmount")));
		    } else {
				queryMap.put("visitCount", dbaMobileConfig.getServiceAmount());
		    }
			// 浏览时长
		    if (mpClueRule.get("browseTimeLen") != null) {
				queryMap.put("browseTimeLen", Integer.valueOf((String) mpClueRule.get("browseTimeLen")));
		    } else {
				queryMap.put("browseTimeLen", dbaMobileConfig.getServiceAmount());
		    }
		    
			List<Map<String, Object>> custData = super.tblUserPeroftmDataMapper.selectMarketProductCustDataByDynamicCondit(queryMap);
	        // 客户营销产品数据
	        mpResp.put("custData", custData);
	        // 返回状态码
	        mpResp.put("errorCode", MessageConst.RETURN_CODE_0);
	        // 业务状态码
	        mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000000001);
        } catch (Exception e) {
        	logger.error("获取客户营销产品数据业务异常--" + e.getMessage(), e);
	        // 返回状态码
	        mpResp.put("errorCode", MessageConst.RETURN_CODE_1);
	        // 业务状态码
	        mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000000002);
        }
        logger.info("获取客户营销产品数据业务结束");
        return mpResp;
    }
	
	/**
	 * @获取活跃客户数据详情
	 * @param wechatAppId 微信小程序ID
	 * @param wechatOpenId 微信OPENID
	 * @param artifOrg 法人机构
	 * @param outletsOrg 网点机构
	 * @param custMngId 客户经理ID
	 * @param mpClueRule 线索规则
	 * @return
	 * @throws Exception
	 */
	public Map<String, Object> getActiveCustDataDetails(String wechatAppId, String wechatOpenId, String artifOrg, 
			String outletsOrg, String custMngId, Map<String, Object> mpClueRule) throws Exception {
	    logger.info("获取活跃客户数据详情业务开始--wechatAppId:" + wechatAppId + "--wechatOpenId:" + wechatOpenId + "--artifOrg:" + artifOrg
	    		+ "--outletsOrg:" + outletsOrg + "--custMngId:" + custMngId + "--线索规则:" + mpClueRule.toString());
		// 返回结果
        Map<String, Object> mpResp = new HashMap<String, Object>();
        try {
			// 查询参数
			Map<String, Object> queryMap = new HashMap<String, Object>();
			// 微信APPID
			queryMap.put("wechatAppId", wechatAppId);
			// 微信OPENID
			queryMap.put("wechatOpenId", wechatOpenId);
			// 法人机构
			if (super.isNotEmpty(artifOrg)) {
				queryMap.put("artifOrg", artifOrg);
			}
			// 网点机构
			if (super.isNotEmpty(outletsOrg)) {
				queryMap.put("outletsOrg", outletsOrg);
			}
			// 客户经理ID
			if (super.isNotEmpty(custMngId)) {
				queryMap.put("custMngId", custMngId);
			}
		    // 统计时间长度 默认60分钟
		    int totalTimeLength = dbaMobileConfig.getTotalTimeLength();
		    if (mpClueRule.get("totalTimeLength") != null) {
		    	totalTimeLength = Integer.valueOf((String) mpClueRule.get("totalTimeLength"));
		    }
		    String startTime = super.getCompareDate(super.getDatetime(), "yyyyMMddHHmmss", 2, false, totalTimeLength);
		    String startDate = super.formatDate(startTime, "yyyyMMddHHmmss", "yyyyMMdd");
		    String visitDate = super.getDate();
		    if (startDate.equals(visitDate)) {
				// 跨日标识 非即标识跨日
				queryMap.put("ident", "0");
				// 当前访问日期
				queryMap.put("visitDate", super.getDate());
		    }
			// 统计访问的开始时间
			queryMap.put("startTime", startTime);
			List<Map<String, Object>> custDataDetails = super.tblUserServiceAmountMapper.selectActiveCustDataDetailsByDynamicCondit(queryMap);
	        // 活跃客户数据 
	        mpResp.put("custDataDetails", custDataDetails);
	        // 返回状态码
	        mpResp.put("errorCode", MessageConst.RETURN_CODE_0);
	        // 业务状态码
	        mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000000001);
        } catch (Exception e) {
        	logger.error("获取活跃客户数据详情业务异常--" + e.getMessage(), e);
	        // 返回状态码
	        mpResp.put("errorCode", MessageConst.RETURN_CODE_1);
	        // 业务状态码
	        mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000000002);
        }
        logger.info("获取活跃客户数据详情业务结束");
        return mpResp;
    }
	
	/**
	 * @获取营销产品客户数据详情
	 * @param wechatAppId 微信小程序ID
	 * @param wechatOpenId 微信OPENID
	 * @param artifOrg 法人机构
	 * @param outletsOrg 网点机构
	 * @param custMngId 客户经理ID
	 * @param mpClueRule 线索规则
	 * @return
	 * @throws Exception
	 */
	public Map<String, Object> getMarketProductCustDataDetails(String wechatAppId, String wechatOpenId, String artifOrg, 
			String outletsOrg, String custMngId, Map<String, Object> mpClueRule) throws Exception {
	    logger.info("获取营销产品客户数据详情业务开始--wechatAppId:" + wechatAppId + "--wechatOpenId:" + wechatOpenId + "--artifOrg:" + artifOrg
	    		+ "--outletsOrg:" + outletsOrg + "--custMngId:" + custMngId + "--线索规则:" + mpClueRule.toString());
	    
		// 返回结果
        Map<String, Object> mpResp = new HashMap<String, Object>();
        try {
			// 查询参数
			Map<String, Object> queryMap = new HashMap<String, Object>();
			// 微信APPID
			queryMap.put("wechatAppId", wechatAppId);
			// 微信OPENID
			queryMap.put("wechatOpenId", wechatOpenId);
			// 法人机构
			if (super.isNotEmpty(artifOrg)) {
				queryMap.put("artifOrg", artifOrg);
			}
			// 网点机构
			if (super.isNotEmpty(outletsOrg)) {
				queryMap.put("outletsOrg", outletsOrg);
			}
			// 客户经理ID
			if (super.isNotEmpty(custMngId)) {
				queryMap.put("custMngId", custMngId);
			}
		    // 统计时间长度 默认60分钟
		    int totalTimeLength = dbaMobileConfig.getTotalTimeLength();
		    if (mpClueRule.get("totalTimeLength") != null) {
		    	totalTimeLength = Integer.valueOf((String) mpClueRule.get("totalTimeLength"));
		    }
		    String startTime = super.getCompareDate(super.getDatetime(), "yyyyMMddHHmmss", 2, false, totalTimeLength);
		    String startDate = super.formatDate(startTime, "yyyyMMddHHmmss", "yyyyMMdd");
		    String visitDate = super.getDate();
		    if (startDate.equals(visitDate)) {
				// 跨日标识 非即标识跨日
				queryMap.put("ident", "0");
				// 当前访问日期
				queryMap.put("visitDate", super.getDate());
		    }
			// 统计访问的开始时间
			queryMap.put("startTime", startTime);
			// 浏览时长
		    if (mpClueRule.get("browseTimeLen") != null) {
				queryMap.put("browseTimeLen", Integer.valueOf((String) mpClueRule.get("browseTimeLen")));
		    } else {
				queryMap.put("browseTimeLen", dbaMobileConfig.getServiceAmount());
		    }
			List<Map<String, Object>> custDataDetails = super.tblUserPeroftmDataMapper.selectMarketProductCustDataDetailsByDynamicCondit(queryMap);
	        // 客户营销产品数据
	        mpResp.put("custDataDetails", custDataDetails);
	        // 返回状态码
	        mpResp.put("errorCode", MessageConst.RETURN_CODE_0);
	        // 业务状态码
	        mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000000001);
        } catch (Exception e) {
        	logger.error("获取营销产品客户数据详情业务异常--" + e.getMessage(), e);
	        // 返回状态码
	        mpResp.put("errorCode", MessageConst.RETURN_CODE_1);
	        // 业务状态码
	        mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000000002);
        }
        logger.info("获取营销产品客户数据详情业务结束");
        return mpResp;
    }
	
	/**
	 * @备份-用户时效数据表备份
	 * @author zhangxiang
	 * @version v1.0 2022-12-08
	 * @param bakDate 要备份的数据日期
	 * @param bakCount 一次备份条目数
	 * @return
	 * @throws Exception 
	 */
	public boolean backUpUserPeroftmData(String totalDate, int bakCount) throws Exception{
		logger.info("用户时效数据表--备份--业务开始--totalDate：" + totalDate);
		// 数据备份结果
        boolean backUpResult = false;
        // 数据备份-根目录 mshop/appuser/backup
        String rootFilePath = dbaMobileConfig.getDatabackupFilePath();
        // 本次数据备份文件目录：根目录+/20220823/appletuser
        String thisFilePath = rootFilePath + "/" + totalDate + "/" + "appletuser";
        // 备份文件前缀--prefix TBL_USER_PEROFTM_DATA_TOTAL
        String thisFilePrefix = "TBL_USER_PEROFTM_DATA_BACK_UP_";		
        // step1 如果mshop/appuser/backup/20220823目录下，TBL_USER_PEROFTM_DATA_TOTAL_BACK_UP_20220823_OK.txt文件存在，当前备份任务跳过
        String okFileName = thisFilePrefix + totalDate + "_OK.txt";
        // visitDate备份日期的ok文件路径
        String okFilePath = rootFilePath + "/" + totalDate;
        String okFilePathName = okFilePath + "/" + okFileName;
        if (FileUtil.fileExists(okFilePathName)) {
        	logger.warn("用户时效数据表数据--备份--业务--" + okFilePathName + "已存在，当前备份任务跳过");
        	return true;
        }
        // 循环条件
        boolean continueSearch = true;
        // 开始行 （包含当前行）
        int startCount = 0;
        // 文件数
        int fileNum = 1;
        Map<String, Object> queryMap = new HashMap<String, Object>();
        queryMap.put("totalDate", totalDate);
        queryMap.put("bakCount", bakCount);
        while (continueSearch) {
        	queryMap.put("startCount", startCount);
            // step2 根据bakDate startCount returnCount 查询数据【orderby WECHAT_OPEN_ID】
        	List<TblUserPeroftmData> userLst = super.tblUserPeroftmDataMapper.selectBackUpByRow(queryMap);
            // step3 判断查询返回lst是否为空，如果为空，打印日志，返回true
        	if(userLst.size() < 1) {
        		// 不在继续查询
        		continueSearch = false;
        		logger.warn("用户时效数据表数据--备份--业务--" + userLst + "查询返回为空，循环结束");
        		break;
        	}
        	// step4 循环lst，转为json格式，存入待写lstBrhInfo中
        	//写入txt文档的每一行数据的list集合
    		List<String> writeLstBrhInfo = new ArrayList<String>();
        	for (TblUserPeroftmData userInfo : userLst) {
        		String writeBrhInfo = JsonUtil.beanToJson(userInfo);
        		writeLstBrhInfo.add(writeBrhInfo);
        	}
            // step5 写入文件  文件名称：【表名+日期+序号】
        	String strPathName = thisFilePath + "/" + thisFilePrefix + totalDate + "_" + fileNum + ".txt";
        	FileUtil.fileWrite(strPathName, writeLstBrhInfo);
        	startCount = bakCount * fileNum;
        	fileNum = fileNum + 1;
        }
        // step7 生成ok文件 文件名称：【表名+日期+ok】
		FileUtil.fileCreate(okFilePath, okFilePathName);
        // step8 生成压缩文件  文件名称：【表名+ 日期】
		String zipFilePath = okFilePath;
		String zipFilePathName = zipFilePath + "/" + thisFilePrefix + totalDate + ".zip";
		String filePathName = thisFilePath;
		boolean zipResult = ZipUtil.zipFile(filePathName, zipFilePathName, "");
		logger.info("用户时效数据表数据--备份--业务--压缩文件--压缩结果zipResult：" + zipResult);
		if (zipResult) {
			// 备份成功后删除文件
			FileUtil.pathDelete(thisFilePath);
			// step9 备份成功
			backUpResult = true;
		}
        logger.info("用户时效数据表数据--备份--业务结束");
		return backUpResult;
	}
	
	/**
	 * @根据日期和统计分类获取数字化转型数据统计条数
	 * @param totalDate 统计日期-yyyyMMdd
	 * @param totalClassify 统计分类 1001-营销任务线索、1002-存款产品、1003贷款产品
	 * @return 统计条数
	 * @throws Exception
	 */
	public int getNumTransfDataTotalItemCount(String totalDate, String totalClassify) throws Exception {
	    logger.info("根据日期和统计分类获取数字化转型数据统计条数业务开始--totalDate:" + totalDate + "--totalClassify:" + totalClassify);
		// 查询参数
		Map<String, Object> queryMap = new HashMap<String, Object>();
		// 统计日期-yyyyMMdd
		queryMap.put("totalDate", totalDate);
		// 统计分类 1001-营销任务线索、1002-存款产品、1003贷款产品
		queryMap.put("totalClassify", totalClassify);
		int count = super.tblNumTransfDataTotalMapper.selectCountByTotalDate(queryMap);
        logger.info("根据日期和统计分类获取数字化转型数据统计条数业务结束--" + count);
        return count;
    }
	
	/**
	 * @获取数字转型统计信息
	 * @author 牟林
	 * @param totalDate 统计日期
	 * @param wechatAppId 微信小程序ID
	 * @param artifOrg 法人机构
	 * @param outletsOrg 网点机构
	 * @param custMngId 客户经理ID
	 * @param typeName 类别名称
	 * @param totalClassify 统计分类 1001-营销任务线索 1002-存款产品 1003贷款产品 
	 * @param startDate 开始时间 
	 * @param totalIdent 统计标识 0-机构 1-人员 2-产品
	 * @return
	 * @throws Exception
	 */
	public Map<String, Object> getNumTransfDataTotalInfo(String totalDate, String wechatAppId, String artifOrg, String outletsOrg, 
			String custMngId, String typeName, String totalClassify, String startDate, String totalIdent) throws Exception {
	    logger.info("获取数字转型统计信息--开始--totalDate:" + totalDate + "--wechatAppId:" + wechatAppId + "--artifOrg:" + artifOrg 
	    		+ "--outletsOrg:" + outletsOrg + "--custMngId:" + custMngId + "--typeName:" + typeName + "--totalClassify" + totalClassify 
	    		+ "--startDate" + startDate + "--totalIdent" + totalIdent);
		// 返回结果
        Map<String, Object> mpResp = new HashMap<String, Object>();

        try {
        	
			// 查询参数
			Map<String, Object> queryMap = new HashMap<String, Object>();
			// 微信APPID
			queryMap.put("wechatAppId", wechatAppId);
			// 法人机构
			if (super.isNotEmpty(artifOrg)) {
				queryMap.put("artifOrg", artifOrg);
				// 网点机构
				if (super.isNotEmpty(outletsOrg)) {
					queryMap.put("outletsOrg", outletsOrg);
				}
			} else {
				if (CommonsConst.TOTAL_IDENT_0.equals(totalIdent)) {
					queryMap.put("artifOrg0", "artifOrg");
				}
			}
			// 客户经理
			if (super.isNotEmpty(custMngId)) {
				queryMap.put("custMngId", custMngId);
			}
			// 类别名称
			if (super.isNotEmpty(typeName)) {
				queryMap.put("typeName", typeName);
			}
			// 统计分类
			queryMap.put("totalClassify", totalClassify);
			// 开始时间
			if (super.isNotEmpty(startDate)) {
				queryMap.put("startDate", startDate);
			}
			// 统计日期
			if (super.isNotEmpty(totalDate)) {
				queryMap.put("totalDate", totalDate);
			}
			// step1. 查询总数
			List<Map<String, Object>> numTransfLst = super.tblNumTransfDataTotalMapper.selectNumTransfTotal(queryMap);
			// 统计表 -> 子表
			Map<String, Object> subNumTransfTotalMap = new HashMap<String, Object>();
			// 总数1
			BigDecimal totalCount1 = new BigDecimal("0");
			// 总数2
			BigDecimal totalCount2 = new BigDecimal("0");
			// 识别ID
			String identId = null;
			// 识别名称
			String identName = null;
			// 识别名称
			String notAppoint = null;
			if (CommonsConst.TOTAL_IDENT_0.equals(totalIdent)) {
				if (super.isNotEmpty(artifOrg)) {
					identId = "outletsOrg";
					identName = "outletsOrgName";
				} else {
					identId = "artifOrg";
					identName = "artifOrgName";
				}
				notAppoint = CommonsConst.TOTAL_IDENT_NAME_3;
			} else if (CommonsConst.TOTAL_IDENT_1.equals(totalIdent)) {
				identId = "custMngId";
				identName = "custMngName";
				notAppoint = CommonsConst.TOTAL_IDENT_NAME_4;
			} else {
				identId = "typeName";
				identName = "typeName";
			}
			
			if (numTransfLst != null && numTransfLst.size() > 0) {
				logger.info("获取统计业务--总量:" + numTransfLst.toString());
				for (Map<String, Object> numTransfMap : numTransfLst) {
					// serviceType ,wechatAppId ,artifOrg ,outletsOrg ,custMngId ,totalCount 
					String id = (String) numTransfMap.get(identId);
					String name = (String) numTransfMap.get(identName);
					if (super.isEmpty(id) && super.isEmpty(name)) {
						id = notAppoint;
						name = notAppoint;
					} else if (super.isNotEmpty(id) && super.isEmpty(name)) {
						name = id;
					}
					BigDecimal totalCount1BigDecimal = new BigDecimal((Double) numTransfMap.get("totalCount1"));
					BigDecimal totalCount2BigDecimal = new BigDecimal((Double) numTransfMap.get("totalCount2"));
					totalCount1 = totalCount1.add(totalCount1BigDecimal);
					totalCount2 = totalCount2.add(totalCount2BigDecimal);
					if (subNumTransfTotalMap.containsKey(id)) {
						Map<String, Object> numTransfTotalMapSub = (Map<String, Object>) subNumTransfTotalMap.get(id);
						BigDecimal totalCountBigDecimalSub1 = (BigDecimal) numTransfTotalMapSub.get(CommonsConst.TOTAL_TYPE_KEYT1);
						BigDecimal totalCountBigDecimalSub2 = (BigDecimal) numTransfTotalMapSub.get(CommonsConst.TOTAL_TYPE_KEYT2);
						if (super.isEmpty(totalCountBigDecimalSub1)) {
							numTransfTotalMapSub.put(CommonsConst.TOTAL_TYPE_KEYT1, totalCountBigDecimalSub1);
						} else {
							numTransfTotalMapSub.put(CommonsConst.TOTAL_TYPE_KEYT1, totalCountBigDecimalSub1.add(totalCount1BigDecimal));
						}
						if (super.isEmpty(totalCountBigDecimalSub2)) {
							numTransfTotalMapSub.put(CommonsConst.TOTAL_TYPE_KEYT2, totalCountBigDecimalSub2);
						} else {
							numTransfTotalMapSub.put(CommonsConst.TOTAL_TYPE_KEYT2, totalCountBigDecimalSub2.add(totalCount2BigDecimal));
						}
						subNumTransfTotalMap.put(id, numTransfTotalMapSub);
					} else {
						Map<String, Object> numTransfTotalMapSub = new HashMap<String, Object>();
						numTransfTotalMapSub.put(CommonsConst.TOTAL_TYPE_KEYF, name);
						numTransfTotalMapSub.put(CommonsConst.TOTAL_TYPE_KEYT1, totalCount1BigDecimal);
						numTransfTotalMapSub.put(CommonsConst.TOTAL_TYPE_KEYT2, totalCount2BigDecimal);
						numTransfTotalMapSub.put(CommonsConst.TOTAL_TYPE_KEYD1, new BigDecimal("0"));
						numTransfTotalMapSub.put(CommonsConst.TOTAL_TYPE_KEYD2, new BigDecimal("0"));
						subNumTransfTotalMap.put(id, numTransfTotalMapSub);
					}
				}
			}
			
	        // 统计总数1
	        mpResp.put("totalCount1", totalCount1);
	        // 统计总数2
	        mpResp.put("totalCount2", totalCount2);
	        // 子数字转型统计
	        mpResp.put("subNumTransfTotal", subNumTransfTotalMap);
	        // 返回状态码
	        mpResp.put("errorCode", MessageConst.RETURN_CODE_0);
	        // 业务状态码
	        mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000000001);
        } catch (Exception e) {
        	logger.error("获取数字转型统计信息异常--" + e.getMessage(), e);
	        // 返回状态码
	        mpResp.put("errorCode", MessageConst.RETURN_CODE_1);
	        // 业务状态码
	        mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000000002);
        }
        logger.info("获取数字转型统计信息--结束");
        return mpResp;
	}
	
	/**
	 * @获取客户经理业务量列表
	 * @param networkId 网点ID
	 * @return
	 * @throws Exception
	 */
	public Map<String, Object> getCustMngServiceAmountList(long networkId) throws Exception {
	    logger.info("获取客户经理业务量列表--开始--networkId:" + networkId);
		// 返回结果
        Map<String, Object> mpResp = new HashMap<String, Object>();

        try {
        	
        	ImNetworkWithBLOBs imNetworkWithBLOBs = mshopDbaMobileOutletsMngSelectInterface.selectByPrimaryKeyImNetworkMapper(new BigDecimal(networkId));
        	
			// 查询参数
			Map<String, Object> queryMap = new HashMap<String, Object>();
			// 网点机构
			queryMap.put("outletsOrg", imNetworkWithBLOBs.getBranchId());
			// 客户经理业务统计量列表
			List<Map<String, Object>> mpCustMngServiceAmountList = super.tblUserServiceAmountTotalMapper.selectCustMngServiceAmountList(queryMap);
	        // 客户经理业务统计量列表
	        mpResp.put("custMngServiceAmountList", mpCustMngServiceAmountList);
	        // 返回状态码
	        mpResp.put("errorCode", MessageConst.RETURN_CODE_0);
	        // 业务状态码
	        mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000000001);
        } catch (Exception e) {
        	logger.error("获取客户经理业务量列表异常--" + e.getMessage(), e);
	        // 返回状态码
	        mpResp.put("errorCode", MessageConst.RETURN_CODE_1);
	        // 业务状态码
	        mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000000002);
        }
        logger.info("获取客户经理业务量列表--结束--" + mpResp.toString());
        return mpResp;
	}

    /**
     * @查询:用户业务量表-根据微信用户和业务类型查询最近一条埋点信息
     * @param wechatAppId 微信AppId
     * @param wechatOpenId 用户OpenId
     * @param serviceType 业务类型
     * @param startDate 统计开日日期
     * @param endDate 统计结束日期
     * @param TblUserServiceAmount
     * @return
     */
	public TblUserServiceAmount getLateOneItemBuryptInfo(String wechatAppId, 
			String wechatOpenId, String serviceType, String startDate, String endDate) throws Exception {
		Map<String, Object> mpParam = new HashMap<String, Object>();
		mpParam.put("wechatAppId", wechatAppId);
		mpParam.put("wechatOpenId", wechatOpenId);
		mpParam.put("serviceType", serviceType);
		mpParam.put("startDate", startDate);
		mpParam.put("endDate", endDate);
		logger.info("查询:用户业务量表-根据微信用户和业务类型查询最近一条埋点信息业务--" + mpParam.toString());
		return super.tblUserServiceAmountMapper.selectLateOneItemBuryptInfo(mpParam);
	}
}
