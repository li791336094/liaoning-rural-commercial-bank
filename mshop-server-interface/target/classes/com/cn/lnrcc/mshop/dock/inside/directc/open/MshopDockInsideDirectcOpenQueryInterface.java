package com.cn.lnrcc.mshop.dock.inside.directc.open;

import java.util.Map;

/**
 * @金信微金融--对接服务层--内部直连--开放平台--查询--服务接口
 * @author 包洪利
 */
public interface MshopDockInsideDirectcOpenQueryInterface {

//  /** 金信微金融--对接服务层--内部直连--开放平台--查询--服务接口 */
//  @Reference(timeout = 120000)
//  private MshopDockInsideDirectcOpenQueryInterface mshopDockInsideDirectcOpenQueryInterface;
	
    /**
     * jiang66 2022-07-14 初版
     * @调用开放平台--客户签约查询
     * @param mpParam 金信微金融--对接服务层--内部直连--开放平台--客户签约查询--请求--实体
     *                {mchntNo:商户号；custTokenId：客户唯一标识}
     * @return rspParam 金信微金融--对接服务层--内部直连--开放平台--客户签约查询--应答--实体
     * @throws Exception
     */
	public Map<String, Object> customerSignQuery(Map<String, Object> mpParam) throws Exception;
	
	/**
     * jiang66 2022-07-27 初版
     * @调用开放平台--获取行政区机构信息
     * @param mpParam 金信微金融--对接服务层--内部直连--开放平台--客户签约查询--请求--实体
     *                {areaNumber：行政区代码}
     * @return rspParam 金信微金融--对接服务层--内部直连--开放平台--客户签约查询--应答--实体
     * @throws Exception
     */
    public Map<String, Object> administOrgInfoQuery(Map<String, Object> mpParam) throws Exception;
    
    /**
     * @jiang66 2022-08-02 v1.0 查询开放平台sdk调用模式
     * @调用开放平台--客户签约查询
     * @param mpParam 金信微金融--对接服务层--内部直连--开放平台--客户签约查询--请求--实体
     *                {mchntNo:商户号；custTokenId：客户唯一标识}
     * @return rspParam 金信微金融--对接服务层--内部直连--开放平台--客户签约查询--应答--实体
     *                {custName--客户姓名；certNo--证件号码；custSignCardInfo--客户签约卡信息}
     * @throws Exception
     */
    public Map<String, Object> getCustInfo(Map<String, Object> mpParam) throws Exception;
    
    /**
     * jiang66 2022-08-01 初版
     * @调用开放平台sdk-获取获取客户卡余额
     * @param mpParam 金信微金融--对接服务层--内部直连--开放平台--获取获取客户卡余额--请求--实体
     *                {mchntNo：商户号；custTokenId：客户唯一标识；cardNoTokenId：签约卡号唯一标识}
     * @return rspParam 金信微金融--对接服务层--内部直连--开放平台--获取获取客户卡余额息--应答--实体
     *                {cardBalance：卡余额}
     * @throws Exception
     */
    public Map<String, Object> getCardBalance(Map<String, Object> mpParam) throws Exception;
    
    /**
     * jiang66 2022-08-01 初版
     * @调用开放平台sdk-获取获取客户账户交易明细
     * @param mpParam 金信微金融--对接服务层--内部直连--开放平台--获取获取客户账户交易明细--请求--实体
     *                {mchntNo：商户号；custTokenId：客户唯一标识；cardNoTokenId：签约卡号唯一标识；timeSegmt：时间段 0-日期 1-本周 2-本月 3-近半年；pageNo：页号；pageSize：页件数}
     * @return rspParam 金信微金融--对接服务层--内部直连--开放平台--获取获取客户账户交易明细--应答--实体
     *                {transDetailedList：交易明细列表}
     * @throws Exception
     */
    public Map<String, Object> getCardTransList(Map<String, Object> mpParam) throws Exception;
    
    /**
     * jiang66 2022-09-29 初版
     * @调用开放平台sdk-获取客户卡号随机TOKEN
     * @param mpParam 金信微金融--对接服务层--内部直连--开放平台--获取获取客户卡余额--请求--实体
     *                {mchntNo：商户号；custTokenId：客户唯一标识；cardNoTokenId：签约卡号唯一标识}
     * @return rspParam 金信微金融--对接服务层--内部直连--开放平台--获取获取客户卡余额息--应答--实体
     *                {signCardNoRandomId：签约卡号随机ID}
     * @throws Exception
     */
    public Map<String, Object> getCustCardNoRandomToken(Map<String, Object> mpParam) throws Exception;
    
    /**
         * 牟林 2022-11-08 
     * @调用开放平台-获取生活缴费列表
     * @param mpParam 金信微金融--对接服务层--内部直连--开放平台--获取生活缴费列表--请求--实体
     *                {branchId：法人机构号}
     * @return rspParam 金信微金融--对接服务层--内部直连--开放平台--获取获取客户卡余额息--应答--实体
     *                {lifePayList：生活缴费列表}
     * @throws Exception
     */
    public Map<String, Object> getLifePaytalInfoList(Map<String, Object> mpParam) throws Exception;
    	
	/**
	 * 牟林 2023-03-14 
	 * @调用开放平台SDK-同步快捷支付客户签约数据
	 * @param mpParam 金信微金融--对接服务层--内部直连--开放平台--获取客户定期存款列表--请求--实体
	 *                {}
	 * @return rspParam 金信微金融--对接服务层--内部直连--开放平台--获取客户定期存款列表--应答--实体
	 *                {custSignDataList：客户签约数据列表}
	 * @throws Exception
	 */
	public Map<String, Object> getSyncQuickPayCustSignData(Map<String, Object> mpParam) throws Exception;
	
	/**
	  *  牟林 2023-08-09 
	 * @调用开放平台SDK-查询全部渠道定期存款数据
	 * @param mpParam 金信微金融--对接服务层--内部直连--开放平台--涉密功能安全校验--请求--实体
	 *                {mchntNo:商户号；custTokenId：客户唯一标识}
	 * @return rspParam 金信微金融--对接服务层--内部直连--开放平台--涉密功能安全校验--应答--实体
	 *                {custRegularDepositList：客户定期存款列表}
	 * @throws Exception
	 */
	public Map<String, Object> selectAllChannelRegularDepositList(String mchntNo, String custTokenId) throws Exception;
	
	/**
	  *  牟林 2023-06-16 
	 * @调用开放平台SDK-涉密功能安全校验
	 * @param mpParam 金信微金融--对接服务层--内部直连--开放平台--涉密功能安全校验--请求--实体
	 *                {mchntNo:商户号；custTokenId：客户唯一标识；secCheckIdent安全校验标识}
	 * @return rspParam 金信微金融--对接服务层--内部直连--开放平台--涉密功能安全校验--应答--实体
	 *                {True：通过；False：不通过}
	 * @throws Exception
	 */
	public boolean invsrFuncPayPassCheck(String mchntNo, String custTokenId, String secCheckIdent) throws Exception;

	/**
	 * 于蛟 20240909
	 * @调用开放平台SDK-发送信用卡预留手机号验证码
	 * @param mpParam 金信微金融--对接服务层--内部直连--开放平台--发送信用卡预留手机号验证码--请求--实体
	 * @throws Exception
	 */
	public  Map<String, Object> sendCreditCardReservePhoneVerCode(Map<String, Object> mpParam) throws Exception;

	/**
	 * 张翼龙 20240910 modyfu by nty 20240115
	 * @调用开放平台SDK-验证手机验证码
	 * @param mpParam 金信微金融--对接服务层--内部直连--开放平台--验证手机验证码--请求--实体
	 * @throws Exception
	 */
	public Map<String, Object> verPhoneVerCode(Map<String, Object> mpParam) throws Exception;

	/**
	 * nty 20240115
	 * @调用开放平台SDK-发送信用卡预留手机号验证码
	 * @param mpParam 金信微金融--对接服务层--内部直连--开放平台--发送信用卡预留手机号验证码--请求--实体
	 * @throws Exception
	 */
	public  Map<String, Object> sendPhoneVerCode(Map<String, Object> mpParam) throws Exception;

}
