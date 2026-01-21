package com.cn.lnrcc.mshop.dba.mobile;

import java.math.BigDecimal;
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
import com.cn.lnrcc.mshop.bean.mobile.ImManager;
import com.cn.lnrcc.mshop.bean.mobile.ImNetwork;
import com.cn.lnrcc.mshop.bean.mobile.ImNetworkWithBLOBs;
import com.cn.lnrcc.mshop.common.MessageConst;
import com.cn.lnrcc.mshop.common.RedisKeyConst;
import com.cn.lnrcc.mshop.dba.mobile.base.*;

/**
 * @金信微金融数据层手机端网点管理业务层
 * @author 包洪利
 */
@Service(interfaceClass = MshopDbaMobileOutletsMngSelectInterface.class, timeout = 120000)
@Component
public class MshopDbaMobileOutletsMngSelectService extends MshopDbaMobileOutletsMngSelectBaseService implements MshopDbaMobileOutletsMngSelectInterface {

    private final static Logger logger = LoggerFactory.getLogger(MshopDbaMobileOutletsMngSelectService.class);

    /** 数据层--mshop数据层手机端服务群配置 */
    @Autowired
    private DbaMobileConfig dbaMobileConfig;

    /** Redis缓存服务 */
    @Reference(timeout = 120000)
    private CacheInterface cacheInterface;

    /** 金信微金融数据层手机端机构管理接口 */
    @Reference(timeout = 120000)
    private MshopDbaMobileOrgMngSelectInterface mshopDbaMobileOrgMngSelectInterface;
	
	/**
	 * @根据所属支行编号获取网点信息
	 * @param branchId 所属支行编号
	 * @return
	 * @throws Exception
	 */
	public Map<String, Object> getOutletsInfoByBranchId(String branchId) throws Exception {

        logger.info("根据所属支行编号获取网点信息业务开始--branchId:" + branchId);
		Map<String, Object> mpResp = new HashMap<String, Object>();
		
		Object obj = cacheInterface.get(RedisKeyConst.DBA_MOBILE_OUTLETS_INFO_KEY + branchId);
		if (obj == null) {
			ImNetworkWithBLOBs imNetworkWithBLOBs = super.imNetworkMapper.selectByBranchId(branchId);
			if (imNetworkWithBLOBs == null) {
		        logger.info(MessageConst.RETURN_MSG_2000000003);
				mpResp.put("errorCode", MessageConst.RETURN_CODE_2);
				mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000000003);
		        return mpResp;
			} else {
				// 网点中文名称
				mpResp.put("outletsCnName", imNetworkWithBLOBs.getName());
				// 网点营业开始时间
				mpResp.put("outletsDobusiStartTime", imNetworkWithBLOBs.getOpeningTime());
				// 网点营业结束时间
				mpResp.put("outletsDobusiEndTime", imNetworkWithBLOBs.getClosingTime());
				// 网点服务电话
				mpResp.put("outletsServerTel", imNetworkWithBLOBs.getTel());
				// 网点网点地址
				mpResp.put("outletsOutletsAddr", imNetworkWithBLOBs.getAddress());
				cacheInterface.set(RedisKeyConst.DBA_MOBILE_OUTLETS_INFO_KEY + branchId,
						mpResp, RedisKeyConst.DBA_MOBILE_OUTLETS_INFO_TIME_OUT);
			}

		} else {
			mpResp = (Map<String, Object>) obj;
		}

        // 返回状态码
        mpResp.put("errorCode", MessageConst.RETURN_CODE_0);
        // 业务状态码
        mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000000001);
        logger.info("根据所属支行编号获取网点信息业务结束");
        return mpResp;
	}
	
	/**
	 * @根据客户经理ID获取客户经理机构信息
	 * @param custMngNo 客户经理ID
	 * @return
	 * @throws Exception
	 */
	public Map<String, Object> getCustMngOrgInfoByCustMngNo(String custMngNo) throws Exception {

        logger.info("根据客户经理ID获取客户经理机构信息业务开始--custMngNo:" + custMngNo);
		Map<String, Object> mpResp = new HashMap<String, Object>();

		Object obj = cacheInterface.get(RedisKeyConst.DBA_MOBILE_OUTLETS_ORG_NO_KEY + custMngNo);
		
		if (obj == null) {
			ImManager imManager = super.selectByPrimaryKeyImManagerMapper(new BigDecimal(custMngNo));
			if (imManager == null) {
		        logger.info(MessageConst.RETURN_MSG_2000000003);
				mpResp.put("errorCode", MessageConst.RETURN_CODE_2);
				mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000000003);
		        return mpResp;
			} else {
				ImNetwork imNetwork = super.selectByPrimaryKeyImNetworkMapper(imManager.getNetworkId());
				if (imNetwork == null) {
			        logger.info(MessageConst.RETURN_MSG_2000000003);
					mpResp.put("errorCode", MessageConst.RETURN_CODE_2);
					mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000000003);
			        return mpResp;
				} else {
					// 机构号
					mpResp.put("orgNo", imNetwork.getBranchId());
					cacheInterface.set(RedisKeyConst.DBA_MOBILE_OUTLETS_ORG_NO_KEY + custMngNo,
							imNetwork.getBranchId(), RedisKeyConst.DBA_MOBILE_OUTLETS_ORG_NO_TIME_OUT);
				}
			}
		} else {
			// 机构号
			mpResp.put("orgNo", (String) obj);
		}

        // 返回状态码
        mpResp.put("errorCode", MessageConst.RETURN_CODE_0);
        // 业务状态码
        mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000000001);
        logger.info("根据客户经理ID获取客户经理机构信息业务结束");
        return mpResp;
	}

	/**
	 * @author 牟林
	 * @ 通过客户经理ID、网点机构ID、法人机构ID获取关注客户经理客户数
	 * @param totalDate 统计日期
	 * @param wechatAppId 微信小程序ID
	 * @param artifOrg 法人机构
	 * @param outletsOrg 网点机构
	 * @param custMngId 客户经理
	 * @return
	 * @throws Exception
	 */
	public Map<String, Object> getFollowCustMngCustCount(String totalDate, String wechatAppId, 
			String artifOrg, String outletsOrg, String custMngId) throws Exception {
        logger.info("通过客户经理ID、网点机构ID、法人机构ID获取关注客户经理客户数业务开始--totalDate:" + totalDate
        		+ "--wechatAppId:" + wechatAppId + "--artifOrg:" + artifOrg + "--outletsOrg:" + outletsOrg + "--custMngId:" + custMngId);

        Map<String, Object> mpResp = new HashMap<String, Object>();
        
        try {
	        Map<String, Object> userTotalMap = new HashMap<String, Object>();
			if (super.isNotEmpty(custMngId)) {
				userTotalMap = (Map<String, Object>) super.getCustMngIdTotalAndDateCount(super.imFollowMapper, custMngId, totalDate);
			} else if (super.isNotEmpty(outletsOrg)) {
				userTotalMap = (Map<String, Object>) super.getOutletsOrgTotalAndDateCount(super.imFollowMapper, outletsOrg, totalDate);
			} else if (super.isNotEmpty(artifOrg)) {
				userTotalMap = (Map<String, Object>) super.getArtifOrgTotalAndDateCount(super.imFollowMapper, artifOrg, totalDate);
			} else {
				userTotalMap = (Map<String, Object>) super.getEveryTotalAndDateCount(super.imFollowMapper, totalDate);
			}
			//返回所需数据
			mpResp.put("userTotalInfo",userTotalMap);
	        // 返回状态码
	        mpResp.put("errorCode", MessageConst.RETURN_CODE_0);
	        // 业务状态码
	        mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000000001);
        } catch (Exception e) {
        	logger.error("通过客户经理ID、网点机构ID、法人机构ID获取关注客户经理客户数业务异常--" + e.getMessage(), e);
	        // 返回状态码
	        mpResp.put("errorCode", MessageConst.RETURN_CODE_1);
	        // 业务状态码
	        mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000000002);
        }
        
        logger.info("通过客户经理ID、网点机构ID、法人机构ID获取关注客户经理客户数业务业务结束");
		return mpResp;
	}
	
	/**
	 * @author 牟林
	 * @通过客户经理柜员号获取客户经理ID
	 * @param tellerNo 柜员号或人力资源编号
	 * @return custMngInfo
	 * @throws Exception
	 */
	public Map<String, Object> getFollowCustMngIdByCustMngTellerNo(String tellerNo) throws Exception {
        logger.info("通过客户经理柜员号获取客户经理ID业务开始--custMngTellerNo:" + tellerNo);
		Map<String, Object> mpResp = new HashMap<String, Object>();

		Object obj = cacheInterface.get(RedisKeyConst.DBA_MOBILE_CUST_MNG_INFO_KEY + tellerNo);
		
		if (obj == null) {
			List<Map<String, Object>> lstCustMngInfo = null;
			if (super.isNotEmpty(tellerNo) && tellerNo.length() >= 8) {
				lstCustMngInfo = super.imManagerMapper.selectCustMngInfoByHrNum(tellerNo);
			} else {
				lstCustMngInfo = super.imManagerMapper.selectCustMngInfoByTellerNo(tellerNo);
			}
			if (lstCustMngInfo == null || lstCustMngInfo.size() == 0 || lstCustMngInfo.size() > 1) {
		        logger.info(MessageConst.RETURN_MSG_2000000003);
				mpResp.put("errorCode", MessageConst.RETURN_CODE_2);
				mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000000003);
		        return mpResp;
			}
			// 客户经理ID
	        mpResp.put("custMngId", super.objToString(lstCustMngInfo.get(0).get("manager_id")));
			// 客户名称
	        mpResp.put("custName", lstCustMngInfo.get(0).get("name"));
			// 手机号
	        mpResp.put("phone", lstCustMngInfo.get(0).get("mobile"));
			// 网点ID
	        mpResp.put("outletsId", lstCustMngInfo.get(0).get("network_id"));
			// 柜员号
	        mpResp.put("tellerNo", lstCustMngInfo.get(0).get("emp_no"));
			// 人力资源编号
	        mpResp.put("hrNum", lstCustMngInfo.get(0).get("hr_num"));
	        

			if (super.isNotEmpty(lstCustMngInfo.get(0).get("network_id"))) {
				ImNetwork imNetwork = super.selectByPrimaryKeyImNetworkMapper(new BigDecimal((Long) lstCustMngInfo.get(0).get("network_id")));
				if (imNetwork != null) {
					// 机构号
					mpResp.put("orgNo", imNetwork.getBranchId());
					
					Map<String, Object> mpResp0 = mshopDbaMobileOrgMngSelectInterface.getOrgInfoByArtifAndOutletsOrg(null, imNetwork.getBranchId());
					if (MessageConst.RETURN_CODE_0.equals(mpResp0.get("errorCode"))) {
						// 机构号
						mpResp.put("orgNo", mpResp0.get("orgNo"));
						// 机构中文名称
						mpResp.put("orgCnName", mpResp0.get("orgCnName"));
						// 法人机构号
						mpResp.put("artifOrgNo", mpResp0.get("artifOrgNo"));
						// 法人机构中文名称
						mpResp.put("artifOrgCnName", mpResp0.get("artifOrgCnName"));
						// 法人代码
						mpResp.put("artifCode", mpResp0.get("artifCode"));
						// 机构网点简称
						mpResp.put("orgOutletsShortName", mpResp0.get("orgOutletsShortName"));
						// 机构网点地址
						mpResp.put("orgOutletsAddr", mpResp0.get("orgOutletsAddr"));
						// 法人图标
						mpResp.put("artiIcon", mpResp0.get("artiIcon"));
					}
				}
			}
	        
			cacheInterface.set(RedisKeyConst.DBA_MOBILE_CUST_MNG_INFO_KEY + tellerNo,
					mpResp, RedisKeyConst.DBA_MOBILE_CUST_MNG_INFO_TIME_OUT);
		} else {
			mpResp.putAll((Map<String, Object>) obj);
		}

        // 返回状态码
        mpResp.put("errorCode", MessageConst.RETURN_CODE_0);
        // 业务状态码
        mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000000001);
        logger.info("通过客户经理柜员号获取客户经理ID业务结束");
        return mpResp;
	}
	
	/**
	 * @根据户经理柜员号获取客户经理机构信息
	 * @param tellerNo 客户经理柜员号或人力资源编号
	 * @return
	 * @throws Exception
	 */
	public Map<String, Object> getCustMngOrgInfoByCustMngTellerNo(String tellerNo) throws Exception {

        logger.info("根据户经理柜员号获取客户经理机构信息业务开始--tellerNo:" + tellerNo);
		Map<String, Object> mpResp = new HashMap<String, Object>();

		Object obj = cacheInterface.get(RedisKeyConst.DBA_MOBILE_OUTLETS_ORG_NO_KEY + tellerNo);
		
		if (obj == null) {

			List<Map<String, Object>> lstCustMngInfo = null;
			if (super.isNotEmpty(tellerNo) && tellerNo.length() >= 8) {
				lstCustMngInfo = super.imManagerMapper.selectCustMngInfoByHrNum(tellerNo);
			} else {
				lstCustMngInfo = super.imManagerMapper.selectCustMngInfoByTellerNo(tellerNo);
			}
			if (lstCustMngInfo == null || lstCustMngInfo.size() == 0 || lstCustMngInfo.size() > 1) {
		        logger.info(MessageConst.RETURN_MSG_2000000003);
				mpResp.put("errorCode", MessageConst.RETURN_CODE_2);
				mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000000003);
		        return mpResp;
			} else {
				if (super.isNotEmpty(lstCustMngInfo.get(0).get("network_id"))) {
					ImNetwork imNetwork = super.selectByPrimaryKeyImNetworkMapper(new BigDecimal((Long) lstCustMngInfo.get(0).get("network_id")));
					if (imNetwork == null) {
				        logger.info(MessageConst.RETURN_MSG_2000000003);
						mpResp.put("errorCode", MessageConst.RETURN_CODE_2);
						mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000000003);
				        return mpResp;
					} else {
						// 机构号
						mpResp.put("orgNo", imNetwork.getBranchId());
						cacheInterface.set(RedisKeyConst.DBA_MOBILE_OUTLETS_ORG_NO_KEY + tellerNo,
								imNetwork.getBranchId(), RedisKeyConst.DBA_MOBILE_OUTLETS_ORG_NO_TIME_OUT);
					}
				}
			}
		} else {
			// 机构号
			mpResp.put("orgNo", (String) obj);
		}

        // 返回状态码
        mpResp.put("errorCode", MessageConst.RETURN_CODE_0);
        // 业务状态码
        mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000000001);
        logger.info("根据户经理柜员号获取客户经理机构信息业务结束--" + mpResp.toString());
        return mpResp;
	}
}
