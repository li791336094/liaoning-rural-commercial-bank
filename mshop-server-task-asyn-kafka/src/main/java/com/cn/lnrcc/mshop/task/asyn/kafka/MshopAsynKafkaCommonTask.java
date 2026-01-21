package com.cn.lnrcc.mshop.task.asyn.kafka;

import java.util.Map;

import org.apache.dubbo.config.annotation.Reference;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.support.Acknowledgment;

import com.cn.lnrcc.mshop.common.KafkaQueueConst;
import com.cn.lnrcc.mshop.plug.kafka.MshopPlugKafkaProInterface;
import com.cn.lnrcc.mshop.task.asyn.MshopAsynCommonTask;
import com.cn.lnrcc.utils.json.JsonUtil;

public class MshopAsynKafkaCommonTask extends MshopAsynCommonTask {
	
	private final static Logger logger = LoggerFactory.getLogger(MshopAsynKafkaCommonTask.class);

	/** 插件层--金信微金融插件层Kafka队列服务生产者服务接口 */
	@Reference(timeout = 120000)
	private MshopPlugKafkaProInterface mshopPlugKafkaProInterface;
	
	/**
	 * @获取队列信息
	 * @param record
	 * @param ack
	 * @param themeGroup
	 * @param themeQueueKey
	 * @param themeQueueName
	 * @return
	 * @throws Exception
	 */
	protected Map<String, Object> getRecordMap(ConsumerRecord<String, String> record, Acknowledgment ack, String themeGroup, String themeQueueKey, String themeQueueName) throws Exception {

    	logger.warn("主题队列" + themeQueueName + "业务开始--" + themeGroup + "--" + themeQueueKey + "--" + record);
		
		// 提交游标
		ack.acknowledge();
    	logger.warn("主题队列" + themeQueueName + "业务--" + themeGroup + "--" + themeQueueKey);
		
		// 获取队列消息
    	Map<String, Object> mpParam = JsonUtil.jsonToMap(record.value());
		// 队列消息ID
		mpParam.put("queueNewsId", record.key());
		return mpParam;
	}
	
	protected boolean towardsExcepQueueIncreaseNews() throws Exception {
		boolean bl = true;
		
		return bl;
	}
}
