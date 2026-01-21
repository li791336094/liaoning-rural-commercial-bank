package com.cn.lnrcc.mshop.dock.inside.directc.encryp.cssp;

/**
 * @金信微金融--对接服务层--内部直连--加密平台--加密算法--PIN验证服务--服务接口
 * @author 包洪利
 */
public interface MshopDockInsideDirectcEncrypCsspE14Interface {

//  /** 金信微金融--对接服务层--内部直连--加密平台--加密算法--PIN验证服务--服务接口 */
//  @Reference(timeout = 120000)
//  private MshopDockInsideDirectcEncrypCsspE14Interface mshopDockInsideDirectcEncrypCsspE14Interface;
	
	/**
	 * @功能:服务E142转加密PIN
	 * @param pinBlock 密文PIN
	 * @param accNo1 源账号
	 * @param accNo2 目的账号
	 * @param keyName1 密码PIN的密钥名(为空时为聚合支付密钥)
	 * @param keyName2 转PIN后的密钥名(为空时为行内传输密钥)
	 * @return 密文
	 */
	public String unionAPIServiceE142(String pinBlock, String accNo1, String accNo2, String keyName1, String keyName2) throws Exception;
	
	/**
	 * @功能:服务E149弱密码检查(只支持交易密码)
	 * @param keyName 密码PIN的密钥名
	 * @param pinBlock 密文PIN
	 * @param accNo 账号
	 * @param phone 手机号
	 * @param identityCard 证件号码
	 * @param verifyData1 校验数据1（允许为空）
	 * @param verifyData2 校验数据2（允许为空）
	 * @return true-通过 false-密码过于简单
	 */
	public boolean unionAPIServiceE149(String keyName, String pinBlock, String accNo, String phone,
			String identityCard, String verifyData1, String verifyData2) throws Exception;
    
}
