package com.cn.lnrcc.mshop.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

/**
 * @对接服务层--金信微金融对接服务层外部直连服务群模块配置
 * @author 包洪利
 */
@Configuration
public class DockOutsideDirectcConfig {

    private final static Logger logger = LoggerFactory.getLogger(DockOutsideDirectcConfig.class);

//    /** 对接服务层--金信微金融对接服务层外部直连服务群模块配置 */
//    @Autowired
//    private DockOutsideDirectcConfig dockOutsideDirectcConfig;

    /** 对接服务层--金信微金融对接服务层外部直连服务群--参数--样例 */
    @Value("${dock.outside.directc.param.sample}")
    private String sample;
    
    /** 对接服务层--金信微金融对接服务层外部直连服务群--微信--微信nginx访问地址 */
    @Value("${dock.outside.directc.weChat.baseUrl}")
    private String baseUrl;
    /** 对接服务层--金信微金融对接服务层外部直连服务群--微信--微信nginx访问地址 */
    @Value("${dock.outside.directc.weChat.jsCodeUrl}")
    private String jsCodeUrl;
    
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


	public String getBaseUrl() {
		return baseUrl;
	}

	public void setBaseUrl(String baseUrl) {
		this.baseUrl = baseUrl;
	}

	public String getJsCodeUrl() {
		return jsCodeUrl;
	}

	public void setJsCodeUrl(String jsCodeUrl) {
		this.jsCodeUrl = jsCodeUrl;
	}
	
}
