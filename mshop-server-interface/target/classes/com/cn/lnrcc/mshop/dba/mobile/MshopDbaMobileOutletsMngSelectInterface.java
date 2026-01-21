package com.cn.lnrcc.mshop.dba.mobile;

import java.util.Map;

import com.cn.lnrcc.mshop.dba.mobile.base.*;

/**
 * @金信微金融数据层手机端网点管理接口
 * @author 包洪利
 */
public interface MshopDbaMobileOutletsMngSelectInterface extends MshopDbaMobileOutletsMngSelectBaseInterface {

//    /** 金信微金融数据层手机端网点管理接口 */
//    @Reference(timeout = 120000)
//    private MshopDbaMobileOutletsMngSelectInterface mshopDbaMobileOutletsMngSelectInterface;
	
	/**
	 * @根据所属支行编号获取网点信息
	 * @param branchId 所属支行编号
	 * @return
	 * @throws Exception
	 */
	public Map<String, Object> getOutletsInfoByBranchId(String branchId) throws Exception;
	
	/**
	 * @根据客户经理ID获取客户经理机构信息
	 * @param custMngNo 客户经理ID
	 * @return
	 * @throws Exception
	 */
	public Map<String, Object> getCustMngOrgInfoByCustMngNo(String custMngNo) throws Exception;

	/**
	 * @author 牟林
	 * @ 通过客户经理ID、网点机构ID、法人机构ID统计对应关注客户经理客户数
	 * @param totalDate 统计日期
	 * @param wechatAppId 微信小程序ID
	 * @param artifOrg 法人机构
	 * @param outletsOrg 网点机构
	 * @param custMngId 客户经理
	 * @return
	 * @throws Exception
	 */
	public Map<String, Object> getFollowCustMngCustCount(String totalDate, String wechatAppId, 
			String artifOrg, String outletsOrg, String custMngId) throws Exception;
	
	/**
	 * @author 牟林
	 * @通过客户经理柜员号获取客户经理ID
	 * @param tellerNo 柜员号或人力资源编号
	 * @return custMngInfo
	 * @throws Exception
	 */
	public Map<String, Object> getFollowCustMngIdByCustMngTellerNo(String tellerNo) throws Exception;
	
	/**
	 * @根据户经理柜员号获取客户经理机构信息
	 * @param tellerNo 客户经理柜员号或人力资源编号
	 * @return
	 * @throws Exception
	 */
	public Map<String, Object> getCustMngOrgInfoByCustMngTellerNo(String tellerNo) throws Exception;
}
