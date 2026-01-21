package com.cn.lnrcc.mshop.service.comprs.mng;

import java.util.Map;

/**
 * @金信微金融客户管理用户信息查询服务接口
 * @author 包洪利
 */
public interface MshopComprsMngUserQueryInterface {

//	/** 金信微金融客户管理用户信息查询服务接口 */
//	@Reference(timeout = 120000)
//	private MshopComprsMngUserQueryInterface mshopComprsMngUserQueryInterface;
	
    /**
     * @查询:用户访问量表-最新用户信息
     * @param visitDate 访问日期
     * @param returnCount 返回条数
     * @return
     */
	public boolean selectUserInfoByVisitDate(String visitDate, int returnCount) throws Exception;
	
	/**
	 * @获取用户统计信息
	 * @param mpParam
	 * @return
	 * @throws Exception
	 */
	public Map<String, Object> getUserTotalInfo(Map<String, Object> mpParam) throws Exception;
	
	/**
	 * @获取指定类别产品列表
	 * @param mpParam
	 * @return
	 * @throws Exception
	 */
	public Map<String, Object> getAppointTypeProductList(Map<String, Object> mpParam) throws Exception;
	
	/**
	 * @获取客户账户信息
	 * @author 牟林、包洪利
	 * @param mpParam
	 * @return
	 * @throws Exception
	 */
	public Map<String, Object> getCustAcctInfo(Map<String, Object> mpParam) throws Exception;
	
	/**
	 * @获取数字转型统计信息
	 * @param mpParam
	 * @return
	 * @throws Exception
	 */
	public Map<String, Object> getNumTransfTotalInfo(Map<String, Object> mpParam) throws Exception;

    /**
     * @根据统计日期获取存款产品统计数据
     * @param totalDate 统计日期
     * @param wechatAppId 微信APPID
     * @return
     */
	public boolean getDepositProductTotalData(String totalDate, String wechatAppId) throws Exception;
}
