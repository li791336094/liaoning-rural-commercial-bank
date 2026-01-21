package com.cn.lnrcc.mshop.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

/**
 * @插件层--金信微金融插件层Kafka队列-偶数-准实时服务群模块配置
 * @author 包洪利
 */
@Configuration
public class PlugKafkaOushuConfig {

    private final static Logger logger = LoggerFactory.getLogger(PlugKafkaOushuConfig.class);

//    /** 插件层--金信微金融插件层Kafka队列-偶数-准实时服务群模块配置 */
//    @Autowired
//    private PlugKafkaOushuConfig plugKafkaOushuConfig;

    /** 插件层--金信微金融插件层Kafka队列-偶数-准实时服务群--参数--样例 */
    @Value("${plug.kafka.oushu.param.sample}")
    private String sample;
    
    /** 插件层--金信微金融插件层Kafka队列-偶数-准实时服务群--分区数 */
    @Value("${plug.kafka.oushu.partCount}")
    private int partCount;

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

	public int getPartCount() {
		return partCount;
	}

	public void setPartCount(int partCount) {
		this.partCount = partCount;
	}

}
