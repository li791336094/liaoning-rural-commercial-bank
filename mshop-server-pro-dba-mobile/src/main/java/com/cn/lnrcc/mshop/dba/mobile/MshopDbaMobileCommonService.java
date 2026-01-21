package com.cn.lnrcc.mshop.dba.mobile;

import java.math.BigDecimal;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.dubbo.config.annotation.Reference;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import com.cn.lnrcc.mshop.config.DbaMobileConfig;
import com.cn.lnrcc.mshop.mapper.mobile.ImFollowMapper;
import com.cn.lnrcc.mshop.plug.redis.CacheInterface;
import com.cn.lnrcc.utils.json.JsonUtil;
import com.cn.lnrcc.framework.service.BaseService;
import com.cn.lnrcc.mshop.common.MessageConst;

/**
 * @金信微金融数据层手机端通用业务层
 * @author 包洪利
 */
@Component
public class MshopDbaMobileCommonService extends BaseService {

    private final static Logger logger = LoggerFactory.getLogger(MshopDbaMobileCommonService.class);

    /** 数据层--mshop数据层手机端服务群配置 */
    @Autowired
    private DbaMobileConfig dbaMobileConfig;

    /** Redis缓存服务 */
    @Reference(timeout = 120000)
    private CacheInterface cacheInterface;
    
    /**
     * @客户经理列表 Json格式(客户经理ID，操作，时间)
     * @param custMngList
     * @param custMng
     * @param opr
     * @return
     * @throws Exception
     */
    protected String getCustMngList(String custMngList, String custMng, String opr) throws Exception {
    	List<Map<String, Object>> lstCustMng = null;
    	if (super.isEmpty(custMngList)) {
    		lstCustMng = new ArrayList<Map<String, Object>>();
    	} else {
    		lstCustMng = (List<Map<String, Object>>) JsonUtil.jsonToObject(custMngList, List.class);
    	}
		Map<String, Object> mpCustMng = new HashMap<String, Object>();
		mpCustMng.put("客户经理ID", custMng);
		mpCustMng.put("操作", opr);
		mpCustMng.put("时间", super.getDatetime());
		lstCustMng.add(mpCustMng);
		return JsonUtil.lstMapToJson(lstCustMng);
    }

	/**
	 * @获取客户经理机构信息
	 * @param custMngNo 客户经理ID
	 * @param outletsOrg 网点机构
	 * @param artifOrg 法人机构
	 * @return
	 * @throws Exception
	 */
	public Map<String, Object> getCustMngOrgInfo(MshopDbaMobileOrgMngSelectInterface mshopDbaMobileOrgMngSelectInterface, 
			MshopDbaMobileOutletsMngSelectInterface mshopDbaMobileOutletsMngSelectInterface, 
			String custMngNo, String outletsOrg, String artifOrg) throws Exception {

        logger.info("获取客户经理机构信息业务开始--custMngNo:" + custMngNo + "--outletsOrg:" + outletsOrg + "--artifOrg:" + artifOrg);
		Map<String, Object> mpResp = new HashMap<String, Object>();

        // 客户经理ID
        mpResp.put("custMngNo", custMngNo);

		if (super.isEmpty(outletsOrg)) {
			if (super.isNotEmpty(custMngNo)) {
				Map<String, Object> mpCustOrgInfo= mshopDbaMobileOutletsMngSelectInterface.getCustMngOrgInfoByCustMngNo(custMngNo);
				if (MessageConst.RETURN_CODE_0.equals(mpCustOrgInfo.get("errorCode"))) {
			        // 网点机构
			        mpResp.put("outletsOrg", mpCustOrgInfo.get("orgNo"));
			        outletsOrg = (String) mpCustOrgInfo.get("orgNo");
				}
			}
		} else {
	        // 网点机构
	        mpResp.put("outletsOrg", outletsOrg);
		}
		
		if (super.isEmpty(artifOrg)) {
			if (super.isNotEmpty(outletsOrg)) {
				Map<String, Object> mpArtifOrgInfo= mshopDbaMobileOrgMngSelectInterface.getOrgInfoByOrgNo(outletsOrg);
				if (MessageConst.RETURN_CODE_0.equals(mpArtifOrgInfo.get("errorCode"))) {
			        // 法人机构
			        mpResp.put("artifOrg", mpArtifOrgInfo.get("artifOrgNo"));
				}
			}
		} else {
	        // 法人机构
	        mpResp.put("artifOrg", artifOrg);
		}
		
        // 返回状态码
        mpResp.put("errorCode", MessageConst.RETURN_CODE_0);
        // 业务状态码
        mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000000001);
        logger.info("获取客户经理机构信息业务结束--" + mpResp.toString());
        return mpResp;
	}
	
    /**
     * @获取更新标识 
     * @param value1
     * @param value2
     * @return true-不更新 false-更新
     */
    protected boolean getUpdateFlag(String value1, Object value2) {
    	boolean bl = false;
    	
    	if (super.isEmpty(value1) && super.isEmpty(value2)) {
    		bl = true;
    	} else {
    		if (super.isNotEmpty(value1) && super.isNotEmpty(value2)) {
    	    	if (value1.equals(value2)) {
    	    		bl = true;
    	    	}
    		} else {
        		if (super.isNotEmpty(value1) && super.isEmpty(value2)) {
    	    		bl = true;
        		}
    		}
    	}
    	
    	return bl;
    }

	/**
	 * 获取时间间隔
	 * @param startTimeStr yyyyMMddHHmmss
	 * @param endTimeStr yyyyMMddHHmmss
	 * @return timeLen 时间间隔 返回以秒s为单位
	 */
	protected long getTimeLen(String startTimeStr, String endTimeStr){
		SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMddHHmmss");
		long timeLenInt = 0L;
		try {
			Date startTime = sdf.parse(startTimeStr);
			Date endTime = sdf.parse(endTimeStr);
			timeLenInt = endTime.getTime() - startTime.getTime();
		} catch (ParseException e) {
			logger.error("获取时间间隔--时间类型转换失败--startTimeStr：" + startTimeStr + "--endTimeStr:" + endTimeStr);
		}
		return timeLenInt/1000;
	}
	
	/**
	 * 根据客户经理号查询该客户经理客户总数和日增
	 * @author 牟林
	 * @param custMngId 客户经理id
	 * @param totalDate 日期
	 * @return userTotalMap
	 */
	protected Map<String, Object> getCustMngIdTotalAndDateCount(ImFollowMapper imFollowMapper, String custMngId, String  totalDate) throws Exception {
		//step1.根据客户经理号查询客户总数和日增
        Map<String, Object> queryMap = new HashMap<String, Object>();
        Map<String, Object> userTotalMap = new HashMap<String, Object>();
        queryMap.put("custMngId", custMngId);
	 	long totalCount = (long) imFollowMapper.selectUserTotalInfoByManagerId(queryMap);
		queryMap.put("queryBeginTime", super.formatDate(totalDate + "000000", "yyyyMMddHHmmss"));
		queryMap.put("queryEndTime", super.formatDate(totalDate + "235959", "yyyyMMddHHmmss"));
		long dateCount = (long) imFollowMapper.selectUserTotalInfoByManagerId(queryMap);
		userTotalMap.put("totalCount", String.valueOf(totalCount));
		userTotalMap.put("dateCount", String.valueOf(dateCount));
		return userTotalMap;
	}
	
	/**
	 * 一、根据网点机构号查询该网点的客户总数和日增	二、根据网点机构号查询该网点所属客户经理的客户总数和日增
	 * @author 牟林
	 * @param outletsOrg 网点机构id
	 * @param totalDate 日期
	 * @return userTotalMap
	 */
	protected Map<String, Object> getOutletsOrgTotalAndDateCount(ImFollowMapper imFollowMapper, String outletsOrg, String  totalDate) throws Exception {
		//step1.根据网点机构号不分组查询该网点机构的客户总数和日增	
        Map<String, Object> queryMap = new HashMap<String, Object>();
        Map<String, Object> queryMap1 = new HashMap<String, Object>();
        Map<String, Object> userTotalMap = new HashMap<String, Object>();
		Map<String, Object> userAttentionMap = new HashMap<String, Object>();
		List<Map<String, Object>>  userAttentionTotalLst = new ArrayList<Map<String, Object>>();
		// 统计总数  日增量总数
		long totalCount = 0l;
		long dateCount = 0l;
        queryMap.put("outletsOrg", outletsOrg);
        List<Map<String, Object>> userAttentionDate = imFollowMapper.selectUserTotalInfoByBranchId(queryMap);
        for (Map<String, Object> userAttention : userAttentionDate) {
        	long totalCountSub = (long) userAttention.get("attentionCount");
        	totalCount = totalCount + totalCountSub;
        }
        userTotalMap.put("totalCount", String.valueOf(totalCount));
		totalCount = 0;
		queryMap.put("queryBeginTime", super.formatDate(totalDate + "000000", "yyyyMMddHHmmss"));
		queryMap.put("queryEndTime", super.formatDate(totalDate + "235959", "yyyyMMddHHmmss"));
		List<Map<String, Object>> userAttentionDate1 = imFollowMapper.selectUserTotalInfoByBranchId(queryMap);
		if (userAttentionDate1 != null && userAttentionDate1.size() > 0) {
			for (Map<String, Object> userAttention1 : userAttentionDate1) {
				long dateCountSub = (long) userAttention1.get("attentionCount");
				dateCount = dateCount + dateCountSub;
			}
			userTotalMap.put("dateCount", String.valueOf(dateCount));
		} else {
			dateCount = 0;
			userTotalMap.put("dateCount", String.valueOf(dateCount));
		}
		dateCount = 0;
		//step2.根据网点机构号分组查询该网点机构下属客户经理的客户总数和日增
		queryMap1.put("outletsOrg", outletsOrg);
		List<Map<String, Object>> userAttentionDateLst = imFollowMapper.selectUserTotalInfoByBranchId(queryMap1);
		queryMap1.put("queryBeginTime", super.formatDate(totalDate + "000000", "yyyyMMddHHmmss"));
		queryMap1.put("queryEndTime", super.formatDate(totalDate + "235959", "yyyyMMddHHmmss"));
		List<Map<String, Object>> userAttentionDateLst1 = imFollowMapper.selectUserTotalInfoByBranchId(queryMap1);
		if (userAttentionDateLst != null && userAttentionDateLst.size() > 0) {
			for (Map<String, Object> userAttentionDateMap : userAttentionDateLst) {
				Map<String, Object> userAttentionMapSub = new HashMap<String, Object>();
				String managerName = (String) userAttentionDateMap.get("managerName");
				long totalCount1 = (Long) userAttentionDateMap.get("attentionCount");
				long dateCount1 = 0;
				userAttentionMapSub.put("userName", String.valueOf(managerName));
				userAttentionMapSub.put("totalCount", String.valueOf(totalCount1));
				userAttentionMapSub.put("dateCount", String.valueOf(dateCount1));
				userAttentionMap.put(managerName, userAttentionMapSub);
			}
		}
		if (userAttentionDateLst1 != null && userAttentionDateLst1.size() > 0) {
			for (Map<String, Object> userAttentionDateMap1 : userAttentionDateLst1) {
				String managerName = (String) userAttentionDateMap1.get("managerName");
				Map<String, Object> userAttentionMapSub = (Map<String, Object>) userAttentionMap.get(managerName);
				long dateCount1 = (Long) userAttentionDateMap1.get("attentionCount");
				userAttentionMapSub.put("dateCount", String.valueOf(dateCount1));
				userAttentionMap.put(managerName, userAttentionMapSub);
			}
		}
		if (userAttentionMap.size() > 0) {
			for (String key : userAttentionMap.keySet()) {
				userAttentionTotalLst.add((Map<String, Object>) userAttentionMap.get(key));
			}
		}
		userTotalMap.put("subTotal", userAttentionTotalLst);
		return userTotalMap;
	}
	
	/**
	 * 一、根据法人机构号查询该法人的客户总数和日增	二、根据法人机构号查询该法人所属客户经理的客户总数和日增
	 * @author 牟林
	 * @param artifOrg 法人机构id
	 * @param totalDate 日期
	 * @return userTotalMap
	 */
	protected Map<String, Object> getArtifOrgTotalAndDateCount(ImFollowMapper imFollowMapper, String artifOrg, String  totalDate) throws Exception {
		//step1.根据法人机构号不分组查询该法人机构客户总数和日增
        Map<String, Object> queryMap = new HashMap<String, Object>();
        Map<String, Object> queryMap1 = new HashMap<String, Object>();
        Map<String, Object> userTotalMap = new HashMap<String, Object>();
		Map<String, Object> userAttentionMap = new HashMap<String, Object>();
		List<Map<String, Object>>  userAttentionTotalLst = new ArrayList<Map<String, Object>>();
		// 统计总数  日增量总数
		long totalCount = 0l;
		long dateCount = 0l;
		queryMap.put("artifOrg", artifOrg);
        List<Map<String, Object>> userAttentionDate = imFollowMapper.selectUserTotalInfoByBrhParentId(queryMap);
        for (Map<String, Object> userAttention : userAttentionDate) {
        	long totalCountSub = (long) userAttention.get("attentionCount");
        	totalCount = totalCount + totalCountSub;
        }
		userTotalMap.put("totalCount", String.valueOf(totalCount));	
		totalCount = 0;
		queryMap.put("queryBeginTime", super.formatDate(totalDate + "000000", "yyyyMMddHHmmss"));
		queryMap.put("queryEndTime", super.formatDate(totalDate + "235959", "yyyyMMddHHmmss"));
		List<Map<String, Object>> userAttentionDate1 = imFollowMapper.selectUserTotalInfoByBrhParentId(queryMap);
		if (userAttentionDate1 != null && userAttentionDate1.size() > 0) {
			for (Map<String, Object> userAttention1 : userAttentionDate1) {
				long dateCountSub = (long) userAttention1.get("attentionCount");
				dateCount = dateCount + dateCountSub;
			}
			userTotalMap.put("dateCount", String.valueOf(dateCount));
		} else {
			dateCount = 0;
			userTotalMap.put("dateCount", String.valueOf(dateCount));
		}
		dateCount = 0;
		//step2.根据法人机构号分组查询该法人机构下属网点客户总数和日增
        queryMap1.put("artifOrg", artifOrg);
        List<Map<String, Object>> userAttentionDateLst = imFollowMapper.selectUserTotalInfoByBrhParentId(queryMap1);
		queryMap1.put("queryBeginTime", super.formatDate(totalDate + "000000", "yyyyMMddHHmmss"));
		queryMap1.put("queryEndTime", super.formatDate(totalDate + "235959", "yyyyMMddHHmmss"));
		List<Map<String, Object>> userAttentionDateLst1 = imFollowMapper.selectUserTotalInfoByBrhParentId(queryMap1);
		if (userAttentionDateLst != null && userAttentionDateLst.size() > 0) {
			for (Map<String, Object> userAttentionDateMap : userAttentionDateLst) {
				Map<String, Object> userAttentionMapSub = new HashMap<String, Object>();
				String networkName = (String) userAttentionDateMap.get("networkName");
				long totalCount1 = (Long) userAttentionDateMap.get("attentionCount");
				long dateCount1 = 0;
				userAttentionMapSub.put("userName", String.valueOf(networkName));
				userAttentionMapSub.put("totalCount", String.valueOf(totalCount1));
				userAttentionMapSub.put("dateCount", String.valueOf(dateCount1));
				userAttentionMap.put(networkName, userAttentionMapSub);
			}
		}
		if (userAttentionDateLst1 != null && userAttentionDateLst1.size() > 0) {
			for (Map<String, Object> userAttentionDateMap1 : userAttentionDateLst1) {
				String networkName = (String) userAttentionDateMap1.get("networkName");
				Map<String, Object> userAttentionMapSub = (Map<String, Object>) userAttentionMap.get(networkName);
				long dateCount1 = (Long) userAttentionDateMap1.get("attentionCount");
				userAttentionMapSub.put("dateCount", String.valueOf(dateCount1));
				userAttentionMap.put(networkName, userAttentionMapSub);
			}
		}
		if (userAttentionMap.size() > 0) {
			for (String key : userAttentionMap.keySet()) {
				userAttentionTotalLst.add((Map<String, Object>) userAttentionMap.get(key));
			}
		}
		userTotalMap.put("subTotal", userAttentionTotalLst);
		return userTotalMap;
	}
	
	/**
	 * 一、不根据任何ID号查询所有客户总数和日增 	二、不根据任何ID号查询各个法人机构的客户总数和日增
	 * @author 牟林
	 * @param totalDate 日期
	 * @return userTotalMap
	 */
	protected Map<String, Object> getEveryTotalAndDateCount(ImFollowMapper imFollowMapper, String totalDate) throws Exception {
		//step1.根据法人机构号不分组查询该法人机构客户总数和日增
        Map<String, Object> queryMap = new HashMap<String, Object>();
        Map<String, Object> queryMap1 = new HashMap<String, Object>();
        Map<String, Object> userTotalMap = new HashMap<String, Object>();
		Map<String, Object> userAttentionMap = new HashMap<String, Object>();
		List<Map<String, Object>>  userAttentionTotalLst = new ArrayList<Map<String, Object>>();
		// 统计总数  日增量总数
		long totalCount = 0l;
		long dateCount = 0l;
		totalCount = (long) imFollowMapper.selectUserTotalInfoByManagerId(queryMap);
		userTotalMap.put("totalCount", String.valueOf(totalCount));
		queryMap.put("queryBeginTime", super.formatDate(totalDate + "000000", "yyyyMMddHHmmss"));
		queryMap.put("queryEndTime", super.formatDate(totalDate + "235959", "yyyyMMddHHmmss"));
		dateCount = (long) imFollowMapper.selectUserTotalInfoByManagerId(queryMap);
        userTotalMap.put("dateCount", String.valueOf(dateCount));
        //step2.不根据任何ID号分组查询所有法人机构的客户总数和日增
		List<Map<String, Object>> userAttentionDateLst = imFollowMapper.selectUserTotalInfoByBrhParentId(queryMap1);
		queryMap1.put("queryBeginTime", super.formatDate(totalDate + "000000", "yyyyMMddHHmmss"));
		queryMap1.put("queryEndTime", super.formatDate(totalDate + "235959", "yyyyMMddHHmmss"));
		List<Map<String, Object>> userAttentionDateLst1 = imFollowMapper.selectUserTotalInfoByBrhParentId(queryMap1);
		if (userAttentionDateLst != null && userAttentionDateLst.size() > 0) {
			for (Map<String, Object> userAttentionDateMap : userAttentionDateLst) {
				Map<String, Object> userAttentionMapSub = new HashMap<String, Object>();
				String userName = (String) userAttentionDateMap.get("frenMinc");
				long totalCount1 = (Long) userAttentionDateMap.get("attentionCount");
				long dateCount1 = 0;
				userAttentionMapSub.put("userName", String.valueOf(userName));
				userAttentionMapSub.put("totalCount", String.valueOf(totalCount1));
				userAttentionMapSub.put("dateCount", String.valueOf(dateCount1));
				userAttentionMap.put(userName, userAttentionMapSub);
			}
		}
		if (userAttentionDateLst1 != null && userAttentionDateLst1.size() > 0) {
			for (Map<String, Object> userAttentionDateMap : userAttentionDateLst1) {
				String userName = (String) userAttentionDateMap.get("frenMinc");
				Map<String, Object> userAttentionMapSub = (Map<String, Object>) userAttentionMap.get(userName);
				long dateCount1 = (Long) userAttentionDateMap.get("attentionCount");
				userAttentionMapSub.put("dateCount", String.valueOf(dateCount1));
				userAttentionMap.put(userName, userAttentionMapSub);
			}
		}
		if (userAttentionMap.size() > 0) {
			for (String key : userAttentionMap.keySet()) {
				userAttentionTotalLst.add((Map<String, Object>) userAttentionMap.get(key));
			}
		}
		userTotalMap.put("subTotal", userAttentionTotalLst);
		return userTotalMap;
	}
}
