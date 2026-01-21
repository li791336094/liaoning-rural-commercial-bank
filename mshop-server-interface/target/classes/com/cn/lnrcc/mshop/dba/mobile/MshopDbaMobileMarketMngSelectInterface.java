package com.cn.lnrcc.mshop.dba.mobile;

import java.util.List;
import java.util.Map;

import com.cn.lnrcc.mshop.bean.mobile.TblMarketClueRuleWithBLOBs;
import com.cn.lnrcc.mshop.dba.mobile.base.MshopDbaMobileMarketMngSelectBaseInterface;

/**
 * @金信微金融数据层手机端营销管理接口
 * @author 包洪利
 */
public interface MshopDbaMobileMarketMngSelectInterface extends MshopDbaMobileMarketMngSelectBaseInterface {

//    /** 金信微金融数据层手机端营销管理接口 */
//    @Reference(timeout = 120000)
//    private MshopDbaMobileMarketMngSelectInterface mshopDbaMobileMarketMngSelectInterface;

	/**
	 * @客户经理获取客户营销信息
	 * @param marketStaff 营销人员
	 * @return
	 * @throws Exception
	 */
	public Map<String, Object> getCustMarketInfo(String marketStaff) throws Exception;
	
	/**
	 * 备份-营销微信推送统计表数据备份
	 * @author jiang66
	 * @version v1.0 2022-09-02
	 * @param visitDate 要备份的数据日期
	 * @param bakCount 一次备份条目数
	 * @return
	 * @throws Exception
	 */
	public boolean  backUpWechatPushData(String transDate, int bakCount) throws Exception;
	
	/**
	 * @获取营销微信推送统计信息
	 * @param totalDate 统计日期
	 * @param wechatAppId 微信小程序ID
	 * @param artifOrg 法人机构
	 * @param outletsOrg 网点机构
	 * @param custMngId 客户经理ID--MARKET_STAFF
	 * @return
	 * @throws Exception
	 */
	public Map<String, Object> getWechatPushTotalInfo(String totalDate, String wechatAppId, String artifOrg, String outletsOrg, String custMngId) throws Exception;
	
	/**
	 * @获取营销线索列表
	 * @param custSname 客户姓名
	 * @param phone 手机号
	 * @param certNo 证件号
	 * @param clueStatus 线索状态
	 * @param clueDate 线索日期
	 * @param collectDate 领用日期
	 * @param finishHandleDate 已办理日期
	 * @return
	 * @throws Exception
	 */
	public Map<String, Object> getMarketClueList(Map<String, Object> mpParam) throws Exception;

	/**
	 * @获取营销线索详情
	 * @param clueId 线索ID
	 * @param custMngTellerNo 客户经理柜员号
	 * @return
	 * @throws Exception
	 */
	public Map<String, Object> getMarketClueDetails(Map<String, Object> mpParam) throws Exception;
	
	/**
	 * @根据线索类型获取营销线索规则列表
	 * @param clueType 线索类型
	 * @return
	 * @throws Exception
	 */
	public List<TblMarketClueRuleWithBLOBs> getMarketClueRuleList(String clueType) throws Exception;

	/**
	 * @获取营销线索数
	 * @param mpParam
	 * @return
	 * @throws Exception
	 */
	public Map<String, Object> getMarketClueCount(Map<String, Object> mpParam) throws Exception;
	
	/**
	 * @获取线索统计量信息
	 * @author 牟林
	 * @param totalDate 统计日期
	 * @param artifOrg 法人机构
	 * @param outletsOrg 网点机构
	 * @param custMngId 客户经理ID
	 * @return
	 * @throws Exception
	 */
	public Map<String, Object> getClueTotalInfo(String totalDate, String artifOrg, String outletsOrg, String custMngId) throws Exception;
	
	/**
	 * @客户经理营销推送量
	 * @param totalDate 统计日期
	 * @param wechatAppId 微信小程序ID
	 * @param manageWechatAppId 客户经理微信小程序ID
	 * @param artifOrg 法人机构
	 * @param outletsOrg 网点机构
	 * @param custMngId 客户经理ID--MARKET_STAFF
	 * @return
	 * @throws Exception
	 */
	public Map<String, Object> getCustmngCustPushTotalInfo(String totalDate, String wechatAppId, String manageWechatAppId, String artifOrg, String outletsOrg, String custMngId) throws Exception;

	/**
	 * 备份-营销微信推送统计表数据备份
	 * @author jiang66
	 * @version v1.0 2022-09-02
	 * @param FINISH_HANDLE_DATE 要备份的数据日期
	 * @param bakCount 一次备份条目数
	 * @return
	 * @throws Exception
	 */
	public boolean backUpTblMarketClueMng(String exeDate, int count) throws Exception;

    /**
     * @查询:营销线索管理表-数字转型统计
     * @param totalDate 统计日期
     * @param clueDate 统计方式，为空时为已完成日期
     * @param wechatAppId 微信小程序ID
     * @param wechatAppId0 微信小程序ID-分组标识
     * @param artifOrg 法人机构
     * @param artifOrg0 法人机构-机构分组标识
     * @param outletsOrg 网点机构
     * @param marketStaff 客户经理
     * @param clueType 营销类型
     * @return
     */
	public List<Map<String, Object>> getMarketClueNumTransfTotal(String totalDate, String clueDate, String wechatAppId, String wechatAppId0, 
			String artifOrg, String artifOrg0, String outletsOrg, String marketStaff, String clueType) throws Exception;

}
