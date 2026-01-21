package com.cn.lnrcc.mshop.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

/**
 * @插件层--金信微金融插件层Kafka队列服务群模块配置
 * @author 包洪利
 */
@Configuration
public class PlugKafkaConfig {

    private final static Logger logger = LoggerFactory.getLogger(PlugKafkaConfig.class);

//    /** 插件层--金信微金融插件层Kafka队列服务群模块配置 */
//    @Autowired
//    private PlugKafkaConfig plugKafkaConfig;
    
    /** 异步任务层--金信微金融异步任务层管理服务群--参数--样例 */
    @Value("${plug.kafka.param.sample}")
    private String sample;
    
    /** 异步任务层--金信微金融异步任务层管理服务群--分区数 */
    @Value("${plug.kafka.partCount}")
    private int partCount;
    
	public String getSample() {
		return sample;
	}
	public void setSample(String sample) {
		this.sample = sample;
	}
	public int getPartCount() {
		return partCount;
	}
	public void setPartCount(int partCount) {
		this.partCount = partCount;
	}
}
