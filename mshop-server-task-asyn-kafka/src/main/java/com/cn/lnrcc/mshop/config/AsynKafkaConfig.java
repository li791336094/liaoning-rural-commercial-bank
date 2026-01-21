package com.cn.lnrcc.mshop.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

/**
 * @异步任务层--金信微金融异步任务层Kafka队列服务群模块配置
 * @author 包洪利
 */
@Configuration
public class AsynKafkaConfig {

    private final static Logger logger = LoggerFactory.getLogger(AsynKafkaConfig.class);

//    /** 异步任务层--金信微金融异步任务层Kafka队列服务群模块配置 */
//    @Autowired
//    private AsynKafkaConfig asynKafkaConfig;

    /** 异步任务层--金信微金融异步任务层Kafka队列服务群--参数--样例 */
    @Value("${asyn.kafka.param.sample}")
    private String sample;
    
	public String getSample() {
		return sample;
	}
	public void setSample(String sample) {
		this.sample = sample;
	}
}
