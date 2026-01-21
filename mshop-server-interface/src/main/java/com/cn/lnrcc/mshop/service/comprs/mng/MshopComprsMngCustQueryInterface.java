package com.cn.lnrcc.mshop.service.comprs.mng;

import java.util.Map;

/**
 * @金信微金融客户管理客户信息查询服务接口
 * @author 包洪利
 */
public interface MshopComprsMngCustQueryInterface {

//	/** 金信微金融客户管理客户信息查询服务接口 */
//	@Reference(timeout = 120000)
//	private MshopComprsMngCustQueryInterface mshopComprsMngCustQueryInterface;
	
	/**
     * jiang66 2022-07-29 初版
     * @调用开放平台sdk-获取获取客户签约卡列表信息
     * @param mpParam 金信微金融--对接服务层--内部直连--开放平台--获取获取客户签约卡列表信息--请求--实体
     *                {mchntNo：商户号；custTokenId：客户唯一标识}
     * @return rspParam 金信微金融--对接服务层--内部直连--开放平台--获取获取客户签约卡列表信息--应答--实体
     *                {custName：客户姓名；custSignCardInfo：客户签约卡信息}
     * @throws Exception
     */
    public Map<String, Object> getCustCardList(Map<String, Object> mpParam) throws Exception;
    
    /**
     * 2023-03-15
     * @调用开放平台sdk-同步快捷支付客户签约数据
     * @param mpParam 金信微金融--对接服务层--内部直连--开放平台--同步快捷支付客户签约数据--请求--实体
     *                {mrchN：商户号；appId: appId；sysDt：同步日期}
     * @return rspParam 金信微金融--对接服务层--内部直连--开放平台--同步快捷支付客户签约数据--应答--实体
     *                {}
     * @throws Exception
     */
    public boolean getSyncQuickPayCustSignDataList(String sysDt,String appId,String mrchN) throws Exception;
    
    /**
     * 2023-05-17 牟林
     * @从个人财富获取指定日期的指定业务类型数据 
     * @param mpParam {Trans_Date：交易日期；appid：appid；Module_Id：业务类型}
     * @throws Exception
     */
    public boolean getAppointDateTypeDataListFromPersonalWealth(String Trans_Date, String appid, String Module_Id) throws Exception;
    
	/**
	 * 牟林 2023-01-16 
	 * @调用开放平台SDK-获取客户定期存款列表
	 * @param mpParam 金信微金融--对接服务层--内部直连--开放平台--获取客户定期存款列表--请求--实体
	 *                {versionName：版本；encode：字符编码；nonceStr：随机字符串；txnChannel：渠道类型；mchntNo：商户号；custTokenId：客户唯一标识}
	 * @return rspParam 金信微金融--对接服务层--内部直连--开放平台--获取客户定期存款列表--应答--实体
	 *                {custRegularDepositList：客户定期存款列表}
	 * @throws Exception
	 */
	public Map<String, Object> getCustRegularDepositList(Map<String, Object> mpParam) throws Exception;
    
    /**
     * 牟林 2023-07-11 
     * @获取本地渠道客户定期存款列表信息
     * @param mpParam {mchntNo：商户号；custTokenId：客户唯一标识}
     * @throws Exception
     */
    public Map<String, Object> getLocalChannelCustRegularDepositList(Map<String, Object> mpParam) throws Exception;
    
    /**
     * 牟林 2023-07-19 
     * @获取本地渠道定期存款详情数据
     * @param mpParam  {term_acct_no_token : 账户号token; term_acct_serno_token : 子账户序号token; secCheckIdent : 安全校验标识}
     * @throws Exception
     */
    public Map<String, Object> getLocalChannelRegularDepositParticularData(Map<String, Object> mpParam) throws Exception;
	
}
