package com.cn.lnrcc.mshop.dba.mobile;

import java.io.File;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collection;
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
import com.cn.lnrcc.mshop.bean.mobile.ImBranch;
import com.cn.lnrcc.mshop.bean.mobile.TblWechatAppletUser;
import com.cn.lnrcc.mshop.bean.mobile.TblWechatAppletUserKey;
import com.cn.lnrcc.mshop.bean.mobile.TblWechatNewsMould;
import com.cn.lnrcc.mshop.bean.mobile.TblWechatNewsMouldKey;
import com.cn.lnrcc.mshop.bean.mobile.TblWechatQuestion;
import com.cn.lnrcc.mshop.bean.mobile.TblWechatSubscrNewsMould;
import com.cn.lnrcc.mshop.bean.mobile.TblWechatSubscrNewsMouldKey;
import com.cn.lnrcc.mshop.common.CommonsConst;
import com.cn.lnrcc.mshop.common.MessageConst;
import com.cn.lnrcc.mshop.common.RedisKeyConst;
import com.cn.lnrcc.mshop.config.DbaMobileConfig;
import com.cn.lnrcc.mshop.dba.mobile.base.MshopDbaMobileCustMngSelectBaseService;
import com.cn.lnrcc.mshop.plug.redis.CacheInterface;
import com.cn.lnrcc.utils.file.FileUtil;
import com.cn.lnrcc.utils.json.JsonUtil;
import com.cn.lnrcc.utils.zip.ZipUtil;

/**
 * @金信微金融数据层手机端客户管理业务层
 * @author 包洪利
 */
@Service(interfaceClass = MshopDbaMobileCustMngSelectInterface.class, timeout = 120000)
@Component
public class MshopDbaMobileCustMngSelectService extends MshopDbaMobileCustMngSelectBaseService implements MshopDbaMobileCustMngSelectInterface {

    private final static Logger logger = LoggerFactory.getLogger(MshopDbaMobileCustMngSelectService.class);

    /** 数据层--mshop数据层手机端服务群配置 */
    @Autowired
    private DbaMobileConfig dbaMobileConfig;

    /** Redis缓存服务 */
    @Reference(timeout = 120000)
    private CacheInterface cacheInterface;

	/**
	 * @获取用户统计信息
	 * @param totalDate 统计日期
	 * @param wechatAppId 微信小程序ID
	 * @param artifOrg 法人机构
	 * @param outletsOrg 网点机构
	 * @param custMngId 客户经理ID
	 * @return
	 * @throws Exception
	 */
	public Map<String, Object> getUserTotalInfo(String totalDate, String wechatAppId, String artifOrg, String outletsOrg, String custMngId) throws Exception {

        logger.info("获取用户统计信息业务开始--totalDate:" + totalDate + "--wechatAppId:" + wechatAppId + "--artifOrg:" + artifOrg + "--outletsOrg:" + outletsOrg + "--custMngId:" + custMngId);
		Map<String, Object> mpResp = new HashMap<String, Object>();

        try {
			Map<String, Object> queryMap = new HashMap<String, Object>();
			queryMap.put("wechatAppId", wechatAppId);
			queryMap.put("artifOrg", artifOrg);
			queryMap.put("outletsOrg", outletsOrg);
			queryMap.put("custMngId", custMngId);
			List<Map<String, Object>> lstWechatUserTotal = super.tblWechatUserTotalMapper.selectWechatUserTotalByGroupCondit(queryMap);
			queryMap.put("queryBeginTime", totalDate + "000000");
			queryMap.put("queryEndTime", totalDate + "235959");
			List<Map<String, Object>> lstWechatUserTotalDate = super.tblWechatAppletUserMapper.selectWechatUserTotalByGroupCondit(queryMap);
	
			Map<String, Object> mpWechatUserTotal = new HashMap<String, Object>();
			Map<String, Object> mpWechatUserTypeTotal = new HashMap<String, Object>();
	
			long totalCount1 = 0l;
			long dateCount1 = 0l;
			if (lstWechatUserTotal != null && lstWechatUserTotal.size() > 0) {
				logger.info("获取用户统计信息业务开始--用户总计:" + lstWechatUserTotal.toString());
				for (Map<String, Object> mpWechatUser : lstWechatUserTotal) {
					String userType = (String) mpWechatUser.get("userType");
					Double totalCount00 = (Double) mpWechatUser.get("totalCount");
					long totalCount0 = new BigDecimal(totalCount00.toString()).divide(new BigDecimal("1"), 0, BigDecimal.ROUND_HALF_UP).longValue();
					totalCount1 = totalCount1 + totalCount0;
					if (mpWechatUserTypeTotal.containsKey(userType)) {
						Map<String, Object> mpWechatUserTypeTotalSub = (Map<String, Object>) mpWechatUserTypeTotal.get(userType);
						String totalCount = (String) mpWechatUserTypeTotalSub.get("totalCount");
						if (super.isEmpty(totalCount)) {
							mpWechatUserTypeTotalSub.put("totalCount", String.valueOf(totalCount0));
						} else {
							mpWechatUserTypeTotalSub.put("totalCount", String.valueOf(Long.valueOf(totalCount) + totalCount0));
						}
						mpWechatUserTypeTotal.put(userType, mpWechatUserTypeTotalSub);
					} else {
						Map<String, Object> mpWechatUserTypeTotalSub = new HashMap<String, Object>();
						mpWechatUserTypeTotalSub.put("userType", userType);
						mpWechatUserTypeTotalSub.put("userName", CommonsConst.USER_TYPE_NAME.get(userType));
						mpWechatUserTypeTotalSub.put("totalCount", String.valueOf(totalCount0));
						mpWechatUserTypeTotalSub.put("dateCount", "0");
						mpWechatUserTypeTotal.put(userType, mpWechatUserTypeTotalSub);
					}
				}
			}
			if (lstWechatUserTotalDate != null && lstWechatUserTotalDate.size() > 0) {
				logger.info("获取用户统计信息业务开始--用户日增:" + lstWechatUserTotalDate.toString());
				for (Map<String, Object> mpWechatUserDate : lstWechatUserTotalDate) {
					String userType = (String) mpWechatUserDate.get("userType");
					long totalCount0 = (Long) mpWechatUserDate.get("totalCount");
					dateCount1 = dateCount1 + totalCount0;
					if (mpWechatUserTypeTotal.containsKey(userType)) {
						Map<String, Object> mpWechatUserTypeTotalSub = (Map<String, Object>) mpWechatUserTypeTotal.get(userType);
						String totalCount = (String) mpWechatUserTypeTotalSub.get("totalCount");
						String dateCount = (String) mpWechatUserTypeTotalSub.get("dateCount");
						if (super.isEmpty(dateCount)) {
							mpWechatUserTypeTotalSub.put("dateCount", String.valueOf(totalCount0));
						} else {
							mpWechatUserTypeTotalSub.put("dateCount", String.valueOf(Long.valueOf(dateCount) + totalCount0));
						}
						if (super.isEmpty(totalCount)) {
							mpWechatUserTypeTotalSub.put("totalCount", String.valueOf(totalCount0));
						} else {
							mpWechatUserTypeTotalSub.put("totalCount", String.valueOf(Long.valueOf(totalCount) + totalCount0));
						}
						mpWechatUserTypeTotal.put(userType, mpWechatUserTypeTotalSub);
					} else {
						Map<String, Object> mpWechatUserTypeTotalSub = new HashMap<String, Object>();
						mpWechatUserTypeTotalSub.put("userType", userType);
						mpWechatUserTypeTotalSub.put("userName", CommonsConst.USER_TYPE_NAME.get(userType));
						mpWechatUserTypeTotalSub.put("totalCount", String.valueOf(totalCount0));
						mpWechatUserTypeTotalSub.put("dateCount", String.valueOf(totalCount0));
						mpWechatUserTypeTotal.put(userType, mpWechatUserTypeTotalSub);
					}
				}
			}
			
			totalCount1 = totalCount1 + dateCount1;
			mpWechatUserTotal.put("totalCount", String.valueOf(totalCount1));
			mpWechatUserTotal.put("dateCount", String.valueOf(dateCount1));
			if (mpWechatUserTypeTotal.size() > 0) {
				List<Map<String, Object>> lstWechatUserTypeTotal = new ArrayList<Map<String, Object>>();
				for (String key : mpWechatUserTypeTotal.keySet()) {
					lstWechatUserTypeTotal.add((Map<String, Object>) mpWechatUserTypeTotal.get(key));
				}
				mpWechatUserTotal.put("subTotal", lstWechatUserTypeTotal);
			}
	
	        // 用户统计信息
	        mpResp.put("userTotalInfo", mpWechatUserTotal);
	        // 返回状态码
	        mpResp.put("errorCode", MessageConst.RETURN_CODE_0);
	        // 业务状态码
	        mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000000001);
        } catch (Exception e) {
        	logger.error("获取用户统计信息业务结束异常--" + e.getMessage(), e);
	        // 返回状态码
	        mpResp.put("errorCode", MessageConst.RETURN_CODE_1);
	        // 业务状态码
	        mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000000002);
        }
        logger.info("获取用户统计信息业务结束");
        return mpResp;
	}

	/**
	 * @获取客户订阅消息模板信息
	 * @param wechatAppId 微信小程序ID
	 * @param wechatOpenId 客户经理ID
	 * @param newsMouldType 法人机构
	 * @param newsMouldServiceType 网点机构
	 * @return
	 * @throws Exception
	 */
	public Map<String, Object> getCustSubscrNewsMouldInfo(String wechatAppId, String wechatOpenId,
			String newsMouldType, String newsMouldServiceType) throws Exception {

        logger.info("获取客户订阅消息模板信息业务开始--wechatAppId:" + wechatAppId + "--wechatOpenId:" + wechatOpenId
        		+ "--newsMouldType:" + newsMouldType + "--newsMouldServiceType:" + newsMouldServiceType);
		Map<String, Object> mpResp = new HashMap<String, Object>();
		
		List<Map<String, Object>> lstNewsMouldInfo = null;
		Object obj = cacheInterface.get(RedisKeyConst.DBA_MOBILE_NEWS_MOULD_KEY + wechatAppId);
		if (obj == null) {
			lstNewsMouldInfo = super.tblWechatNewsMouldMapper.selectNewsMouldInfoByAppId(wechatAppId);
			if (lstNewsMouldInfo == null || lstNewsMouldInfo.size() == 0) {
		        logger.info(MessageConst.RETURN_MSG_2000000003);
				mpResp.put("errorCode", MessageConst.RETURN_CODE_1);
				mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000000003);
		        return mpResp;
			}
			cacheInterface.set(RedisKeyConst.DBA_MOBILE_NEWS_MOULD_KEY + wechatAppId, lstNewsMouldInfo, RedisKeyConst.DBA_MOBILE_NEWS_MOULD_TIME_OUT);
		} else {
			lstNewsMouldInfo = (List<Map<String, Object>>) obj;
		}

		Map<String, Object> queryMap = new HashMap<String, Object>();
		queryMap.put("wechatAppId", wechatAppId);
		queryMap.put("wechatOpenId", wechatOpenId);
		queryMap.put("newsMouldType", newsMouldType);
		queryMap.put("newsMouldServiceType", newsMouldServiceType);
		List<Map<String, Object>> lstSubscrNewsMouldInfo = super.tblWechatSubscrNewsMouldMapper.selectSubscrNewsMouldInfoByAppId(queryMap);

		if (lstNewsMouldInfo != null && lstNewsMouldInfo.size() > 0) {
			List<Map<String, Object>> newsMouldList = new ArrayList<Map<String, Object>>();
			logger.info("消息模板信息:" + lstNewsMouldInfo.toString());
			for (Map<String, Object> mpNewsMouldInfo : lstNewsMouldInfo) {
				String wechatMouldId = (String) mpNewsMouldInfo.get("wechatMouldId");
				String newsMouldType0 = (String) mpNewsMouldInfo.get("newsMouldType");
				String newsMouldServiceType0 = (String) mpNewsMouldInfo.get("newsMouldServiceType");
				
				// 消息模板类型 0-一次性订阅 1-长期订阅
				if (!newsMouldType0.equals(newsMouldType) && !newsMouldServiceType0.equals(newsMouldServiceType)) {
					continue;
				}
				
				boolean bl = true;
				if (lstSubscrNewsMouldInfo != null && lstSubscrNewsMouldInfo.size() > 0) {
					for (int i = 0; i < lstSubscrNewsMouldInfo.size(); i++) {
						Map<String, Object> mpSubscrNewsMouldInfo = lstSubscrNewsMouldInfo.get(i);
						String wechatMouldIdSub = (String) mpSubscrNewsMouldInfo.get("wechatMouldId");
						if (wechatMouldId.equals(wechatMouldIdSub)) {
							String newsMouldSubscrIdent = (String) mpSubscrNewsMouldInfo.get("newsMouldSubscrIdent");
					        // 订阅标识 0-未订阅 1-已订阅
							mpNewsMouldInfo.put("subscrIdent", newsMouldSubscrIdent);
							lstSubscrNewsMouldInfo.remove(i);
							bl = false;
							break;
						}
					}
				}
				
				if (bl) {
			        // 订阅标识 0-未订阅 1-已订阅
					mpNewsMouldInfo.put("subscrIdent", CommonsConst.SUBSCR_IDENT_0);
				}
				newsMouldList.add(mpNewsMouldInfo);
			}
	        // 消息模板列表
	        mpResp.put("newsMouldList", newsMouldList);
		}

        // 返回状态码
        mpResp.put("errorCode", MessageConst.RETURN_CODE_0);
        // 业务状态码
        mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000000001);
        logger.info("获取客户订阅消息模板信息业务结束");
        return mpResp;
	}

	/**
	 * @获取客户订阅消息模板详情
	 * @param wechatAppId 微信小程序ID
	 * @param wechatOpenId 客户经理ID
	 * @param newsMouldId 消息模板ID
	 * @return
	 * @throws Exception
	 */
	public Map<String, Object> getCustSubscrNewsMouldDetails(String wechatAppId, String wechatOpenId, String newsMouldId) throws Exception {

        logger.info("获取客户订阅消息模板详情业务开始--wechatAppId:" + wechatAppId + "--wechatOpenId:" + wechatOpenId + "--newsMouldId:" + newsMouldId);
		Map<String, Object> mpResp = new HashMap<String, Object>();
		
		TblWechatNewsMouldKey tblWechatNewsMouldKey = new TblWechatNewsMouldKey();
		tblWechatNewsMouldKey.setWechatAppId(wechatAppId);
		tblWechatNewsMouldKey.setNewsMouldId(newsMouldId);
		TblWechatNewsMould tblWechatNewsMould = super.tblWechatNewsMouldMapper.selectByPrimaryKey(tblWechatNewsMouldKey);
		
		if (tblWechatNewsMould == null) {
	        logger.info(MessageConst.RETURN_MSG_2000000003);
			mpResp.put("errorCode", MessageConst.RETURN_CODE_1);
			mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000000003);
	        return mpResp;
		}
		
		// 消息模板类型 0-一次性订阅 1-长期订阅
		mpResp.put("newsMouldType", tblWechatNewsMould.getNewsMouldType());
		// 消息模板业务类型
		mpResp.put("newsMouldServiceType", tblWechatNewsMould.getNewsMouldServiceType());
		// 消息模板标题
		mpResp.put("newsMouldTitle", tblWechatNewsMould.getNewsMouldTitle());
		// 消息模板关键字Json格式
		mpResp.put("newsMouldKeyword", tblWechatNewsMould.getNewsMouldKeyword());
		// 消息模板样例
		mpResp.put("newsMouldSample", tblWechatNewsMould.getNewsMouldSample());
		// 消息模板说明
		mpResp.put("newsMouldExplain", tblWechatNewsMould.getNewsMouldExplain());

		TblWechatSubscrNewsMouldKey tblWechatSubscrNewsMouldKey = new TblWechatSubscrNewsMouldKey();
		tblWechatSubscrNewsMouldKey.setWechatAppId(wechatAppId);
		tblWechatSubscrNewsMouldKey.setWechatMouldId(tblWechatNewsMould.getWechatMouldId());
		tblWechatSubscrNewsMouldKey.setWechatOpenId(wechatOpenId);
		TblWechatSubscrNewsMould tblWechatSubscrNewsMould = super.tblWechatSubscrNewsMouldMapper.selectByPrimaryKey(tblWechatSubscrNewsMouldKey);
		
		if (tblWechatSubscrNewsMould == null) {
			// subscrIdent	订阅标识 0-未订阅 1-已订阅
			mpResp.put("subscrIdent", CommonsConst.SUBSCR_IDENT_0);
		} else {
			// 消息模板有效次数
			mpResp.put("newsMouldValidCount", tblWechatSubscrNewsMould.getNewsMouldNotUseCount());
			// 消息模板已使用次数
			mpResp.put("newsMouldUsedCount", tblWechatSubscrNewsMould.getNewsMouldUsedCount());
			// 订阅标识 0-未订阅 1-已订阅
			mpResp.put("subscrIdent", tblWechatSubscrNewsMould.getNewsMouldSubscrIdent());
		}

        // 返回状态码
        mpResp.put("errorCode", MessageConst.RETURN_CODE_0);
        // 业务状态码
        mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000000001);
        logger.info("获取客户订阅消息模板详情业务结束");
        return mpResp;
	}

	/**
	 * @根据网点机构获取客户经理签到信息
	 * @param outletsOrg 网点机构
	 * @return
	 * @throws Exception
	 */
	public Map<String, Object> getCustMngSigninInfo(String outletsOrg) throws Exception {

        logger.info("根据网点机构获取客户经理签到信息业务开始--outletsOrg:" + outletsOrg);
		Map<String, Object> mpResp = new HashMap<String, Object>();
		
		List<Map<String, Object>> lstCustMngSigninInfo = null;
		Object obj = cacheInterface.get(RedisKeyConst.DBA_MOBILE_CUST_MNG_SIGNIN_KEY + outletsOrg);
		if (obj == null) {
			lstCustMngSigninInfo = super.tblCustMngSigninMapper.selectCustMngSigninInfoByOutletsOrg(outletsOrg);
			if (lstCustMngSigninInfo == null || lstCustMngSigninInfo.size() == 0) {
		        logger.info(MessageConst.RETURN_MSG_2000000003);
				mpResp.put("errorCode", MessageConst.RETURN_CODE_1);
				mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000000003);
		        return mpResp;
			}
			cacheInterface.set(RedisKeyConst.DBA_MOBILE_CUST_MNG_SIGNIN_KEY + outletsOrg, lstCustMngSigninInfo, RedisKeyConst.DBA_MOBILE_CUST_MNG_SIGNIN_TIME_OUT);
		} else {
			lstCustMngSigninInfo = (List<Map<String, Object>>) obj;
		}

        // 客户经理签到信息
        mpResp.put("custMngSigninInfo", lstCustMngSigninInfo);
        // 返回状态码
        mpResp.put("errorCode", MessageConst.RETURN_CODE_0);
        // 业务状态码
        mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000000001);
        logger.info("根据网点机构获取客户经理签到信息业务结束--" + lstCustMngSigninInfo.toString());
        return mpResp;
	}
	
	/**
	 * 备份-微信小程序用户表备份
	 * @author jiang66
	 * @version v1.0 2022-10-13
	 * @param bakDate 要备份的数据日期
	 * @param bakCount 一次备份条目数
	 * @return
	 * @throws Exception
	 */
	public boolean  backUpAppletUserData(String bakDate, int bakCount) throws Exception{
		logger.info("微信小程序用户表数据--备份--业务开始--bakDate：" + bakDate);
		// 数据备份结果
        boolean backUpResult = false;
        // 数据备份-根目录 mshop/appuser/backup
        String rootFilePath = dbaMobileConfig.getDatabackupFilePath();
        // 本次数据备份文件目录：根目录+/20220823/appletuser
        String thisFilePath = rootFilePath + "/" + bakDate + "/" + "appletuser";
        // 备份文件前缀--prefix
        String thisFilePrefix = "TBL_WECHAT_APPLET_USER_BACK_UP_";		
        // step1 如果mshop/appuser/backup/20220823目录下，TBL_WECHAT_APPLET_USER_BACK_UP_20220823_OK.txt文件存在，当前备份任务跳过
        String okFileName = thisFilePrefix + bakDate + "_OK.txt";
        // visitDate备份日期的ok文件路径
        String okFilePath = rootFilePath + "/" + bakDate;
        String okFilePathName = okFilePath + "/" + okFileName;
        if(FileUtil.fileExists(okFilePathName)) {
        	logger.warn("微信小程序用户表数据--备份--业务--" + okFilePathName + "已存在，当前备份任务跳过");
        	return true;
        }
        // 循环条件
        boolean continueSearch = true;
        // 开始行 （包含当前行）
        int startCount = 0;
        // 文件数
        int fileNum = 1;
        Map<String, Object> queryMap = new HashMap<String, Object>();
        queryMap.put("bakDate", bakDate);
        queryMap.put("bakCount", bakCount);
        while(continueSearch) {
        	queryMap.put("startCount", startCount);
            // step2 根据bakDate startCount returnCount 查询数据【orderby WECHAT_OPEN_ID】
        	List<Map<String, Object>> userLst = super.tblWechatAppletUserMapper.selectBackUpByRow(queryMap);
            // step3 判断查询返回lst是否为空，如果为空，打印日志，返回true
        	if(userLst.size() < 1) {
        		// 不在继续查询
        		continueSearch = false;
        		logger.warn("微信小程序用户表数据--备份--业务--" + userLst + "查询返回为空，循环结束");
        		break;
        	}
        	// step4 循环lst，转为json格式，存入待写lstBrhInfo中
        	//写入txt文档的每一行数据的list集合
    		List<String> writeLstBrhInfo = new ArrayList<String>();
        	for(Map<String, Object> userInfo : userLst) {
        		String writeBrhInfo = JsonUtil.mapToJson(userInfo);
        		writeLstBrhInfo.add(writeBrhInfo);
        	}
            // step5 写入文件  文件名称：【表名+日期+序号】
        	String strPathName = thisFilePath + "/" + thisFilePrefix + bakDate + "_" + fileNum + ".txt";
        	FileUtil.fileWrite(strPathName, writeLstBrhInfo);
        	startCount = bakCount * fileNum;
        	fileNum = fileNum + 1;
        }
        // step7 生成ok文件 文件名称：【表名+日期+ok】
		FileUtil.fileCreate(okFilePath, okFilePathName);
        // step8 生成压缩文件  文件名称：【表名+ 日期】
		String zipFilePath = okFilePath;
		String zipFilePathName = zipFilePath + "/" + thisFilePrefix + bakDate + ".zip";
		String filePathName = thisFilePath;
		boolean zipResult = ZipUtil.zipFile(filePathName, zipFilePathName, "");
		logger.info("微信小程序用户表数据--备份--业务--压缩文件--压缩结果zipResult：" + zipResult);
		if(zipResult) {
			// 备份成功后删除文件
			FileUtil.pathDelete(thisFilePath);
			// step9 备份成功
			backUpResult = true;
		}
        logger.info("微信小程序用户表数据--备份--业务结束--");
		return backUpResult;
	}
	
	/**
	 * 备份-微信小程序用户-数仓备份
	 * @author jiang66
	 * @version v1.0 2022-10-13
	 * @param bakDate 要备份的数据日期
	 * @return
	 * @throws Exception
	 */
	public boolean  backUpAppletUserDataStorage(String bakDate) throws Exception{
		logger.info("微信小程序用户表数据--数仓备份--业务开始--bakDate：" + bakDate);
		// 数据备份结果
        boolean backUpResult = false;
        // 数据备份-根目录 mshop/appuser/backup
        String rootFilePath = dbaMobileConfig.getDatabackupFilePath();
        // 原压缩文件路径
        String zipFilePath = rootFilePath + "/" + bakDate;
        // 原压缩文件前缀--prefix
        String zipFilePrefix = "TBL_WECHAT_APPLET_USER_BACK_UP_";
        // 原压缩文件-解压路径
        String unzipFilePath = rootFilePath + "/" + bakDate + "/" + "rtime";
        // 本次数据备份文件目录：根目录+/20220823/datastoragertime
        String storageFilePath = rootFilePath + "/" + bakDate + "/" + "datastoragertime";
        // 数仓备份文件前缀--prefix
        String storageFilePrefix = "DATA_STORAGE_TBL_WECHAT_APPLET_USER_BACK_UP_";
        // step1 如果mshop/appuser/backup/20220823目录下，DATA_STORAGE_TBL_CUST_RTIME_TAKENM_BACK_UP_20220823_OK.txt文件存在，当前备份任务跳过
        String okFileName = storageFilePrefix + bakDate + "_OK.txt";
        // visitDate备份日期的ok文件路径
        String okFilePath = rootFilePath + "/" + bakDate;
        String okFilePathName = okFilePath + "/" + okFileName;
        if(FileUtil.fileExists(okFilePathName)) {
        	logger.warn("微信小程序用户表数据--数仓备份--业务--" + okFilePathName + "已存在，当前备份任务跳过");
        	return true;
        }
        //读取已备份的zip文件
        String zipFilePathName = zipFilePath + "/" + zipFilePrefix + bakDate + ".zip";
        if(!FileUtil.fileExists(zipFilePathName)) {
        	logger.warn("微信小程序用户表数据--数仓备份--业务--" + zipFilePathName + "不存在，当前备份任务跳过");
        	return true;
        }
        
        // 获取TBL_WECHAT_APPLET_USER column 集合
        String datastorageConfPath = dbaMobileConfig.getStorageConfigPath();
        String appletuserConfName = dbaMobileConfig.getAppletuserConfigName();
		List<String> lstColunmInfo = FileUtil.fileRead(datastorageConfPath  + "/" + appletuserConfName, "UTF-8");

		// 文件分隔符  十六进制0x03
		byte bsep[] = {0x03};
		String separator = new String(bsep);
		
        // 文件数
        int fileNum = 1;
        //解压
        ZipUtil.unzip(zipFilePathName, unzipFilePath);
        logger.info("微信小程序用户表数据--数仓备份--重新导入--业务--zipFilePathName：" + zipFilePathName + "--unzipFilePath：" + unzipFilePath + "文件解压完成");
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
		logger.info("微信小程序用户表数据--数仓备份--业务--压缩文件--压缩结果zipResult：" + zipResult);
		if(zipResult) {
			// 备份成功后删除文件
			FileUtil.pathDelete(storageFilePath);
			// step9 备份成功
			backUpResult = true;
		}
        logger.info("微信小程序用户表数据--数仓备份--业务结束--");
		return backUpResult;
	}

    /**
     * @微信小程序用户表-根据UnionId获取用户信息
     * @param wechatAppId 微信应用APPID
     * @param wechatUniqueIdent UnionId-微信唯一标识
     * @return TblWechatAppletUser 微信小程序用户表
     * @throws Exception
     */
    public TblWechatAppletUser getUserInfoByUnionId(String wechatAppId, String wechatUniqueIdent) throws Exception {
    	Map<String, Object> mpParam = new HashMap<String, Object>();
    	mpParam.put("wechatAppId", wechatAppId);
    	mpParam.put("wechatUniqueIdent", wechatUniqueIdent);
        logger.info("微信小程序用户表-根据UnionId获取用户信息-请求参数-" + mpParam.toString());
        return tblWechatAppletUserMapper.selectByUnionId(mpParam);
    }

    /**
     * @微信调查问卷表-基础查询
     * @param wechatOpenId 主键ID
     * @return TblWechatQuestion 微信调查问卷表
     * @throws Exception
     */
    public TblWechatQuestion selectByOpenIdTblWechatQuestionMapper(String wechatOpenId) throws Exception {

        return tblWechatQuestionMapper.selectByOpenId(wechatOpenId);
    }

    /**
     * @微信调查问卷表-基础查询
     * @param phone phone
     * @return TblWechatQuestion 微信调查问卷表
     * @throws Exception
     */
    public TblWechatQuestion selectByPhoneTblWechatQuestionMapper(String phone) throws Exception {

        return tblWechatQuestionMapper.selectByPhone(phone);
    }
}
