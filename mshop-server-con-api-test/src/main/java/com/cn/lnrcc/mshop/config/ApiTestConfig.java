package com.cn.lnrcc.mshop.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

/**
 * @API接口层--金信微金融API接口层测试服务群模块配置
 * @author 包洪利
 */
@Configuration
public class ApiTestConfig {

    private final static Logger logger = LoggerFactory.getLogger(ApiTestConfig.class);

//    /** API接口层--金信微金融API接口层测试服务群模块配置 */
//    @Autowired
//    private ApiTestConfig apiTestConfig;

    /** API接口层--金信微金融API接口层测试服务群--参数--样例 */
    @Value("${api.test.param.sample}")
    private String sample;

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

}
