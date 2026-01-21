package com.cn.lnrcc.mshop.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

/**
 * @应用接口层--金信微金融应用接口层客户经理服务群模块配置
 * @author 包洪利
 */
@Configuration
public class AppCustMngConfig {

    private final static Logger logger = LoggerFactory.getLogger(AppCustMngConfig.class);

//    /** 应用接口层--金信微金融应用接口层客户经理服务群模块配置 */
//    @Autowired
//    private AppCustMngConfig appCustMngConfig;

    /** 应用接口层--金信微金融应用接口层客户经理服务群--参数--样例 */
    @Value("${app.cust.mng.param.sample}")
    private String sample;
    /** 应用接口层--金信微金融应用接口层客户经理服务群--参数--SM2密钥 */
    @Value("${app.cust.mng.param.appPriKey}")
    private String appPriKey;
    /** 应用接口层--金信微金融应用接口层客户经理服务群--参数--SM2密钥 */
    @Value("${app.cust.mng.param.appPubKey}")
    private String appPubKey;
    /** 应用接口层--金信微金融应用接口层客户经理服务群--参数--微信APPID */
    @Value("${app.cust.mng.param.appId}")
    private String appId;
    /** 应用接口层--金信微金融应用接口层客户经理服务群--参数--微信APPID密钥 */
    @Value("${app.cust.mng.param.appSecret}")
    private String appSecret;
    /** 应用接口层--金信微金融应用接口层客户经理服务群--参数--Session信息 */
    @Value("${app.cust.mng.param.token}")
    private String token;
    /** 应用接口层--金信微金融应用接口层客户经理服务群--参数--web服务登陆有效时间（单位秒） */
    @Value("${app.cust.mng.param.webLoginTimeOut}")
    private int webLoginTimeOut;

	/**
	 * @return 样例
	 */
	public String getSample() {
		return this.sample;
	}

	/**
	 * @param 样例
	 */
	public void setSample(String sample) {
		this.sample = sample;
	}

	public String getAppPriKey() {
		return appPriKey;
	}

	public void setAppPriKey(String appPriKey) {
		this.appPriKey = appPriKey;
	}

	public String getAppPubKey() {
		return appPubKey;
	}

	public void setAppPubKey(String appPubKey) {
		this.appPubKey = appPubKey;
	}

	public String getAppId() {
		return appId;
	}

	public void setAppId(String appId) {
		this.appId = appId;
	}

	public String getAppSecret() {
		return appSecret;
	}

	public void setAppSecret(String appSecret) {
		this.appSecret = appSecret;
	}

	public String getToken() {
		return token;
	}

	public void setToken(String token) {
		this.token = token;
	}

	public int getWebLoginTimeOut() {
		return webLoginTimeOut;
	}

	public void setWebLoginTimeOut(int webLoginTimeOut) {
		this.webLoginTimeOut = webLoginTimeOut;
	}

}
