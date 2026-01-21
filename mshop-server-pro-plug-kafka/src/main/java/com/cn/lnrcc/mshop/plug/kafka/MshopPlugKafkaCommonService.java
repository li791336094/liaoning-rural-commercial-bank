package com.cn.lnrcc.mshop.plug.kafka;

import java.util.List;
import java.util.Map;

import org.apache.kafka.clients.producer.RecordMetadata;
import org.apache.kafka.common.PartitionInfo;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;
import org.springframework.stereotype.Component;
import org.springframework.util.concurrent.ListenableFuture;
import org.springframework.util.concurrent.ListenableFutureCallback;

import com.cn.lnrcc.framework.service.BaseService;
import com.cn.lnrcc.mshop.common.KafkaQueueConst;
import com.cn.lnrcc.mshop.config.PlugKafkaConfig;
import com.cn.lnrcc.utils.json.JsonUtil;

/**
 * @插件层--金信微金融插件层Kafka队列服务群通用模块
 * @author 包洪利
 */
@Component
public class MshopPlugKafkaCommonService extends BaseService {

    private final static Logger logger = LoggerFactory.getLogger(MshopPlugKafkaCommonService.class);

    /** 插件层--金信微金融插件层Kafka队列服务群模块配置 */
    @Autowired
    private PlugKafkaConfig plugKafkaConfig;

	@Autowired
	private KafkaTemplate<String, Object> kafkaTemplate;
	
	/**
	 * @获取分区信息
	 * @param part 分区 true-启用 false-关闭
	 * @param queueNewsId 队列消息ID
	 * @return
	 * @throws Exception
	 */
	protected int getPartition(boolean part, String themeQueue, String queueNewsId) throws Exception {
		int partition = 0;
		if (part) {
			int partCount = plugKafkaConfig.getPartCount();
			List<PartitionInfo> lstPartitionInfo = kafkaTemplate.partitionsFor(themeQueue);
			if (lstPartitionInfo != null && lstPartitionInfo.size() > 0) {
				partCount = lstPartitionInfo.size();
			}
			partition = Math.abs(queueNewsId.hashCode()) % partCount;
		}
		return partition;
	}
	
	/**
	 * @kafka使用规则说明
	 * @author 包洪利 2022-07-15
	 * @6.1 不允许的消息丢失或消息重复，允许一点点的延迟
	 * @在信用卡事务处理系统里，消息丢失或消息重复是不允许的，可以接受的延迟最大为 500ms ，对吞吐量要求较高 我们希望每秒钟可以处理一百万个消息。
	 * @这种情况下，实现方案： 建议生产者端可以使用 同步发送 解决消息丢失问题，同时给消息 添加唯一标识，来解决消息的重复消费问题。
	 * @6.2 允许丢失少量的消息或出现少量的消息重复，追求高响应和高吞吐
	 * @保存网站的点击信息是另一种使用场景。在这个场景里，允许丢失少量的消息或出现少量的消息重复，只要不影响用户体验就行，在数以千万计的点击量中，丢失少量的消息并不会有什么影响。
	 * @这种情况下，实现方案： 建议生产者使用 发送并忘记的方式 来发送消息，如果系统要对发送失败的消息进行处理，则可以使用 异步发送 的方式，在回调中处理异常，以追求最大的吞吐量。
	 */

	/**
	 * @发送消息到主题队列-忽略结果
	 * @param part 分区 true-启用 false-关闭
	 * @param themeQueue 队列
	 * @param themeQueueName 队列名称
	 * @param mpParam-参数说明
	 * @return true-成功 false-失败
	 * @throws Exception
	 */
	protected boolean sendThemeQueue(boolean part, String themeQueue, String themeQueueName, Map<String, Object> mpParam) throws Exception {
		try {
			// 队列消息ID
			String queueNewsId = super.getKey0_Z("NEWS", 40);
			int partition = this.getPartition(part, themeQueue, queueNewsId);
			logger.warn("发送消息到主题队列-忽略结果-业务--队列主题：" + themeQueue + "--主题名称：" + themeQueueName + "--分区：" + partition + "--队列消息ID：" + queueNewsId + "--" + mpParam.toString());
			kafkaTemplate.send(themeQueue, partition, queueNewsId, JsonUtil.mapToJson(mpParam));
        } catch (Exception e) {
        	logger.error("发送消息到主题队列-忽略结果-业务--发送异常--队列主题：" + themeQueue + "--主题名称：" + themeQueueName + e.getMessage(), e);
        	return false;
        }
		return true;
	}

	/**
	 * @发送消息到主题队列-同步
	 * @param part 分区 true-启用 false-关闭
	 * @param themeQueue 队列
	 * @param themeQueueName 队列名称
	 * @param mpParam-参数说明
	 * @return true-成功 false-失败
	 * @throws Exception
	 */
	protected boolean sendThemeQueueSync(boolean part, String themeQueue, String themeQueueName, Map<String, Object> mpParam) throws Exception {
		try {
			// 队列消息ID
			String queueNewsId = super.getKey0_Z("NEWS", 40);
			int partition = this.getPartition(part, themeQueue, queueNewsId);
			logger.warn("发送消息到主题队列-同步-业务--队列主题：" + themeQueue + "--主题名称：" + themeQueueName + "--分区：" + partition + "--队列消息ID：" + queueNewsId + "--" + mpParam.toString());
			ListenableFuture<SendResult<String, Object>> future = kafkaTemplate.send(themeQueue, partition, queueNewsId, JsonUtil.mapToJson(mpParam));
			if (future != null) {
		        SendResult<String, Object> sendResult = future.get();
		        if (sendResult != null) {
		            RecordMetadata recordMetadata = sendResult.getRecordMetadata();
		            if (recordMetadata != null) {
		        		logger.warn("发送消息到主题队列-同步-业务--发送成功--队列主题：" + recordMetadata.topic() + "--分区：" + recordMetadata.partition() + "--偏移量：" + recordMetadata.offset());
		            } else {
		                logger.error("发送消息到主题队列-同步-业务--发送异常");
		            	return false;
		            }
	            } else {
	                logger.error("发送消息到主题队列-同步-业务--发送异常");
	            	return false;
	            }
	        } else {
	            logger.error("发送消息到主题队列-同步-业务--发送异常");
	        	return false;
	        }
        } catch (Exception e) {
        	logger.error("发送消息到主题队列-同步-业务--发送异常--队列主题：" + themeQueue + "--主题名称：" + themeQueueName + e.getMessage(), e);
        	return false;
        }
		return true;
	}

	/**
	 * @发送消息到主题队列-异步
	 * @param part 分区 true-启用 false-关闭
	 * @param themeQueue 队列
	 * @param themeQueueName 队列名称
	 * @param mpParam-参数说明
	 * @return true-成功 false-失败
	 * @throws Exception
	 */
	protected boolean sendThemeQueueAsync(boolean part, String themeQueue, String themeQueueName, Map<String, Object> mpParam) throws Exception {
		try {
			// 队列消息ID
			String queueNewsId = super.getKey0_Z("NEWS", 40);
			int partition = this.getPartition(part, themeQueue, queueNewsId);
			logger.warn("发送消息到主题队列-异步-业务--队列主题：" + themeQueue + "--主题名称：" + themeQueueName + "--分区：" + partition + "--队列消息ID：" + queueNewsId + "--" + mpParam.toString());
	        kafkaTemplate.send(themeQueue, partition, queueNewsId, JsonUtil.mapToJson(mpParam)).addCallback(new ListenableFutureCallback<SendResult<String, Object>>() {
	            public void onFailure(Throwable throwable) {
	                logger.error("发送消息到主题队列-异步-业务--发送异常", throwable);
	            }
	            public void onSuccess(SendResult<String, Object> sendResult) {
	                RecordMetadata recordMetadata = sendResult.getRecordMetadata();
	        		logger.warn("发送消息到主题队列-异步-业务--发送成功--队列主题：" + recordMetadata.topic() + "--分区：" + recordMetadata.partition() + "--偏移量：" + recordMetadata.offset());
	            }
	        });
        } catch (Exception e) {
        	logger.error("发送消息到主题队列-异步-业务--发送异常--队列主题：" + themeQueue + "--主题名称：" + themeQueueName + e.getMessage(), e);
        	return false;
        }
		return true;
	}
		
}
