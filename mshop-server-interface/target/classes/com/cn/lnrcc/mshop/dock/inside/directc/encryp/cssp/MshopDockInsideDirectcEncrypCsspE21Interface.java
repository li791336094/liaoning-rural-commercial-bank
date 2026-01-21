package com.cn.lnrcc.mshop.dock.inside.directc.encryp.cssp;

/**
 * @金信微金融--对接服务层--内部直连--加密平台--加密算法--E21--服务接口
 * @author 包洪利
 */
public interface MshopDockInsideDirectcEncrypCsspE21Interface {

//  /** 金信微金融--对接服务层--内部直连--加密平台--加密算法--E21--服务接口 */
//  @Reference(timeout = 120000)
//  private MshopDockInsideDirectcEncrypCsspE21Interface mshopDockInsideDirectcEncrypCsspE21Interface;
	
	/**
	 * @功能:服务E214特殊PIN转换
	 * @param pinBlock 密文PIN
	 * @param accNo 账号
	 * @param clientRandom 客户端随机数
	 * @param serverRandom 服务端随机数
	 * @param keyName1 密码PIN的密钥名
	 * @param keyName2 转PIN后的密钥名
	 * @return 密文
	 */
	public String unionAPIServiceE214(String pinBlock, String accNo, String clientRandom, String serverRandom, 
			String keyName1, String keyName2) throws Exception;
	
	/**
	 * @功能:服务E215CFCA控件转加密接口
	 * @param pinBlock 密文PIN
	 * @param accNo 账号
	 * @param clientRandom 客户端随机数
	 * @param serverRandom 服务端随机数
	 * @param keyName1 密码PIN的密钥名
	 * @param keyName2 转PIN后的密钥名
	 * @return true-通过 false-密码过于简单
	 */
	public String unionAPIServiceE215(String pinBlock, String accNo, 
			String clientRandom, String serverRandom, String keyName1, String keyName2) throws Exception;
    
}
