package com.cn.lnrcc.mshop.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

/**
 * @数据层--金信微金融数据层任务服务群模块配置
 * @author 包洪利
 */
@Configuration
public class DbaTaskConfig {

    private final static Logger logger = LoggerFactory.getLogger(DbaTaskConfig.class);

//    /** 数据层--金信微金融数据层任务服务群模块配置 */
//    @Autowired
//    private DbaTaskConfig dbaTaskConfig;

    /** 数据层--金信微金融数据层任务服务群--参数--样例 */
    @Value("${dba.task.param.sample}")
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
