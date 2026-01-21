package com.cn.lnrcc.mshop.task.asyn.kafka;

import java.util.Map;

import org.apache.dubbo.config.annotation.Reference;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.support.Acknowledgment;
import org.springframework.stereotype.Component;
import org.springframework.kafka.annotation.TopicPartition;

import com.cn.lnrcc.mshop.common.KafkaQueueConst;
import com.cn.lnrcc.mshop.config.AsynKafkaConfig;
import com.cn.lnrcc.mshop.dock.outside.directc.wechat.MshopDockOutsideDirectcWeChatAuthInterface;
import com.cn.lnrcc.mshop.dock.outside.directc.wechat.MshopDockOutsideDirectcWeChatPushInterface;
import com.cn.lnrcc.mshop.service.comprs.mng.MshopComprsMngLiveUpMngInterface;
import com.cn.lnrcc.mshop.service.comprs.mng.MshopComprsMngMarketMngInterface;
import com.cn.lnrcc.utils.json.JsonUtil;

@Component
public class MshopAsynKafkaOutsideConTask extends MshopAsynKafkaCommonTask {
	
	private final static Logger logger = LoggerFactory.getLogger(MshopAsynKafkaOutsideConTask.class);

    /** 异步任务层--金信微金融异步任务层Kafka队列服务群模块配置 */
    @Autowired
    private AsynKafkaConfig asynKafkaConfig;

	/** 金信微金融综合管理排队管理服务接口 */
	@Reference(timeout = 120000)
	private MshopComprsMngLiveUpMngInterface mshopComprsMngLiveUpMngInterface;
	
	/** 金信微金融微信授权接口 */
	@Reference(timeout = 120000)
	private MshopDockOutsideDirectcWeChatAuthInterface mshopDockOutsideDirectcWeChatAuthInterface;
	
	/** 金信微金融微信推送接口 */
	@Reference(timeout = 120000)
	private MshopDockOutsideDirectcWeChatPushInterface mshopDockOutsideDirectcWeChatPushInterface;

	/** 金信微金融综合管理营销管理服务接口 */
	@Reference(timeout = 120000)
	private MshopComprsMngMarketMngInterface mshopComprsMngMarketMngInterface;
	
	/**
	 * @消费队列实时取号通知消息
	 * @param record
	 * @param ack
	 * @throws Exception 
	 */
	@KafkaListener(topics = KafkaQueueConst.THEME_QUEUE_RTIME_TAKENM_NOTICE_NEWS_KEY, groupId = KafkaQueueConst.THEME_GROUP_OUTSIDE_CON_KEY)
	public void conQueueRtimeTakenmNoticeNews(ConsumerRecord<String, String> record, Acknowledgment ack) throws Exception {
		super.preHandle();
		try {
			
			// 获取队列消息
			Map<String, Object> mpParam = super.getRecordMap(record, ack, KafkaQueueConst.THEME_GROUP_OUTSIDE_CON_KEY, 
					KafkaQueueConst.THEME_QUEUE_RTIME_TAKENM_NOTICE_NEWS_KEY, KafkaQueueConst.THEME_QUEUE_RTIME_TAKENM_NOTICE_NEWS_NAME);
			
			// 分发柜面实时取号通知消息
		    boolean bl = mshopComprsMngLiveUpMngInterface.distbFtsRtimeTakenmNoticeNews(mpParam);
		    if (!bl) {
		    	super.towardsExcepQueueIncreaseNews();
		    }
        } catch(Exception e){
        	logger.error("消费队列" + KafkaQueueConst.THEME_QUEUE_RTIME_TAKENM_NOTICE_NEWS_NAME + "业务异常--" + e.getMessage(), e);
        }
    	logger.warn("消费队列" + KafkaQueueConst.THEME_QUEUE_RTIME_TAKENM_NOTICE_NEWS_NAME + "业务结束");
	}
	
	/**
	 * @消费队列营销线索推送
	 * @param record
	 * @param ack
	 * @throws Exception 
	 */
	@KafkaListener(topics = KafkaQueueConst.THEME_QUEUE_MARKET_CLUE_PUSH_KEY, groupId = KafkaQueueConst.THEME_GROUP_OUTSIDE_CON_KEY)
	public void conQueueMarketCluePush(ConsumerRecord<String, String> record, Acknowledgment ack) throws Exception {
		super.preHandle();
		try {
			
			// 获取队列消息
			Map<String, Object> mpParam = super.getRecordMap(record, ack, KafkaQueueConst.THEME_GROUP_OUTSIDE_CON_KEY, 
					KafkaQueueConst.THEME_QUEUE_MARKET_CLUE_PUSH_KEY, KafkaQueueConst.THEME_QUEUE_MARKET_CLUE_PUSH_NAME);
			
			// 营销线索推送
		    boolean bl = mshopComprsMngMarketMngInterface.marketCluePush(mpParam);
		    if (!bl) {
		    	super.towardsExcepQueueIncreaseNews();
		    }
        } catch(Exception e){
        	logger.error("消费队列" + KafkaQueueConst.THEME_QUEUE_MARKET_CLUE_PUSH_NAME + "业务异常--" + e.getMessage(), e);
        }
    	logger.warn("消费队列" + KafkaQueueConst.THEME_QUEUE_MARKET_CLUE_PUSH_NAME + "业务结束");
	}
}
