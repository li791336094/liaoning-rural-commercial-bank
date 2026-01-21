package com.cn.lnrcc.mshop.task.asyn.kafka;

import java.util.HashMap;
import java.util.Map;

import org.apache.dubbo.config.annotation.Reference;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.support.Acknowledgment;
import org.springframework.stereotype.Component;

import com.cn.lnrcc.mshop.bean.mobile.TblWechatNewsMould;
import com.cn.lnrcc.mshop.bean.mobile.TblWechatNewsMouldKey;
import com.cn.lnrcc.mshop.bean.mobile.TblWechatSubscrNewsMould;
import com.cn.lnrcc.mshop.bean.mobile.TblWechatSubscrNewsMouldKey;
import com.cn.lnrcc.mshop.common.CommonsConst;
import com.cn.lnrcc.mshop.common.KafkaQueueConst;
import com.cn.lnrcc.mshop.common.MessageConst;
import com.cn.lnrcc.mshop.common.RedisKeyConst;
import com.cn.lnrcc.mshop.config.AsynKafkaConfig;
import com.cn.lnrcc.mshop.dba.mobile.MshopDbaMobileBuryptDataTransInterface;
import com.cn.lnrcc.mshop.dba.mobile.MshopDbaMobileCustMngSelectInterface;
import com.cn.lnrcc.mshop.dba.mobile.MshopDbaMobileCustMngTransInterface;
import com.cn.lnrcc.mshop.dock.esb.ccsp.MshopDockEsbCCSPC0220023Interface;
import com.cn.lnrcc.mshop.dock.esb.entity.ccsp.MshopDockEsbCCSPC022002306ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.ccsp.MshopDockEsbCCSPC022002306RespEntity;
import com.cn.lnrcc.mshop.dock.inside.directc.quec.MshopDockInsideDirectcQuecNoticeInterface;
import com.cn.lnrcc.mshop.dock.outside.directc.wechat.MshopDockOutsideDirectcWeChatPushInterface;
//import com.cn.lnrcc.mshop.plug.kafka.oushu.MshopPlugKafkaOushuProInterface;
import com.cn.lnrcc.mshop.plug.redis.CacheInterface;
import com.cn.lnrcc.mshop.service.comprs.mng.MshopComprsMngLiveUpMngInterface;
import com.cn.lnrcc.mshop.service.comprs.mng.MshopComprsMngMarketMngInterface;

@Component
public class MshopAsynKafkaInsideConTask extends MshopAsynKafkaCommonTask {
	
	private final static Logger logger = LoggerFactory.getLogger(MshopAsynKafkaInsideConTask.class);

    /** 异步任务层--金信微金融异步任务层Kafka队列服务群模块配置 */
    @Autowired
    private AsynKafkaConfig asynKafkaConfig;

	/** Redis缓存操作类 */
	@Reference(timeout = 120000)
	private CacheInterface cacheInterface;

	/** 金信微金融综合管理排队管理服务接口 */
	@Reference(timeout = 120000)
	private MshopComprsMngLiveUpMngInterface mshopComprsMngLiveUpMngInterface;
	
	/** 金信微金融--对接服务层--内部直连--排队叫号系统--通知--服务接口 */
	@Reference(timeout = 120000)
	private MshopDockInsideDirectcQuecNoticeInterface mshopDockInsideDirectcQuecNoticeInterface;
	
	/** 金信微金融--对接数据层--手机端客户管理--微信客户信息维护--服务接口 */
	@Reference(timeout = 120000)
	private MshopDbaMobileCustMngTransInterface mshopDbaMobileCustMngTransInterface;
	
    /** 微信授权业务实现接口 */
    @Reference(timeout = 120000)
    private MshopDockOutsideDirectcWeChatPushInterface mshopDockOutsideDirectcWeChatPushInterface;
    
    /** 金信微金融--对接数据层--手机端埋点--服务接口 */
	@Reference(timeout = 120000)
	private MshopDbaMobileBuryptDataTransInterface mshopDbaMobileBuryptDataTransInterface;

	/** 金信微金融综合管理营销管理服务接口 */
	@Reference(timeout = 120000)
	private MshopComprsMngMarketMngInterface mshopComprsMngMarketMngInterface;

    /** 金信微金融数据层手机端客户管理接口 */
    @Reference(timeout = 120000)
    private MshopDbaMobileCustMngSelectInterface mshopDbaMobileCustMngSelectInterface;

//	/** 插件层--金信微金融插件层Kafka偶数准实时队列服务生产者服务接口 */
//	@Reference(timeout = 120000)
//	private MshopPlugKafkaOushuProInterface mshopPlugKafkaOushuProInterface;

    /** 金信微金融--对接层--ESB代理--法人特色服务平台--客户自助排队管理--服务接口 */
    @Reference(timeout = 120000)
    private MshopDockEsbCCSPC0220023Interface mshopDockEsbCCSPC0220023Interface;

	/**
	 * @主题队列客户微信消息推送
	 * @param record
	 * @param ack
	 * @throws Exception 
	 */
	@KafkaListener(topics = KafkaQueueConst.THEME_QUEUE_CUST_WECHAT_NEWS_PUSH_KEY, groupId = KafkaQueueConst.THEME_GROUP_INSIDE_CON_KEY)
	public void themeQueueCustWechatNewsPush(ConsumerRecord<String, String> record, Acknowledgment ack) throws Exception {
		super.preHandle();
		try {
			
			// 获取队列消息
			Map<String, Object> mpParam = super.getRecordMap(record, ack, KafkaQueueConst.THEME_GROUP_INSIDE_CON_KEY, 
					KafkaQueueConst.THEME_QUEUE_CUST_WECHAT_NEWS_PUSH_KEY, KafkaQueueConst.THEME_QUEUE_CUST_WECHAT_NEWS_PUSH_NAME);

			String appId = (String) mpParam.get("appId");
			String newsMouldId = (String) mpParam.get("newsMouldId");
			Object obj = cacheInterface.get(RedisKeyConst.TASK_ASYN_KAFKA_NEWS_MOULD_APPID_KEY + appId + newsMouldId);
			Map<String, Object> mpNewsMould = null;
			if (obj == null) {
				TblWechatNewsMouldKey tblWechatNewsMouldKey = new TblWechatNewsMouldKey();
				tblWechatNewsMouldKey.setWechatAppId(appId);
				tblWechatNewsMouldKey.setNewsMouldId(newsMouldId);
				TblWechatNewsMould tblWechatNewsMould = mshopDbaMobileCustMngSelectInterface.selectByPrimaryKeyTblWechatNewsMouldMapper(tblWechatNewsMouldKey);
				if (tblWechatNewsMould == null) {
			        logger.error(MessageConst.RETURN_MSG_2000000003 + appId + "--" + newsMouldId);
					return;
				}
				mpNewsMould = new HashMap<String, Object>();
				// 微信模板ID
				mpNewsMould.put("wechatMouldId", tblWechatNewsMould.getWechatMouldId());
				// 消息模板跳转URL
				mpNewsMould.put("newsMouldJumpURL", tblWechatNewsMould.getNewsMouldJumpUrl());
				// 消息模板关键字Json格式
				mpNewsMould.put("newsMouldKeyword", tblWechatNewsMould.getNewsMouldKeyword());
				// 消息模板参数Json格式
				mpNewsMould.put("newsMouldParam", tblWechatNewsMould.getNewsMouldParam());
				// 小程序发行版本 trial体验  formal正式
				mpNewsMould.put("appletIssueVer", tblWechatNewsMould.getReserve1());
				cacheInterface.set(RedisKeyConst.TASK_ASYN_KAFKA_NEWS_MOULD_APPID_KEY + appId + newsMouldId, mpNewsMould, RedisKeyConst.TASK_ASYN_KAFKA_NEWS_MOULD_APPID_TIME_OUT);
			} else {
				mpNewsMould = (Map<String, Object>) obj;
			}
			mpParam.putAll(mpNewsMould);

			// 发通知到客户微信
			boolean bl = mshopDockOutsideDirectcWeChatPushInterface.sendWXMessage(mpParam);
		    if (!bl) {
		    	super.towardsExcepQueueIncreaseNews();
		    } else {
				TblWechatSubscrNewsMouldKey tblWechatSubscrNewsMouldKey = new TblWechatSubscrNewsMouldKey();
				tblWechatSubscrNewsMouldKey.setWechatAppId(appId);
				tblWechatSubscrNewsMouldKey.setWechatMouldId((String) mpParam.get("wechatMouldId"));
				tblWechatSubscrNewsMouldKey.setWechatOpenId((String) mpParam.get("openId"));
				TblWechatSubscrNewsMould tblWechatSubscrNewsMould = mshopDbaMobileCustMngSelectInterface.selectByPrimaryKeyTblWechatSubscrNewsMouldMapper(tblWechatSubscrNewsMouldKey);

				if (tblWechatSubscrNewsMould != null) {
					// 消息模板类型 0-一次性订阅 1-长期订阅
					if (CommonsConst.NEWS_MOULD_TYPE_0.equals(tblWechatSubscrNewsMould.getNewsMouldType())) {
						String newsMouldNotUseCount = tblWechatSubscrNewsMould.getNewsMouldNotUseCount();
						tblWechatSubscrNewsMould.setNewsMouldNotUseCount(String.valueOf(Integer.valueOf(newsMouldNotUseCount) - 1));
					}
					// 消息模板已使用次数
					String newsMouldUsedCount = tblWechatSubscrNewsMould.getNewsMouldUsedCount();
					tblWechatSubscrNewsMould.setNewsMouldUsedCount(String.valueOf(Long.valueOf(newsMouldUsedCount) +1));

				    tblWechatSubscrNewsMould.setUpdateTime(super.getDatetime());
				    tblWechatSubscrNewsMould.setUpdateUser((String) mpParam.get("openId"));
				    mshopDbaMobileCustMngTransInterface.updateByPrimaryKeySelectiveTblWechatSubscrNewsMouldMapper(tblWechatSubscrNewsMould);
				}
		    }
			
        } catch(Exception e){
        	logger.error("主题队列" + KafkaQueueConst.THEME_QUEUE_CUST_WECHAT_NEWS_PUSH_NAME + "业务异常--" + e.getMessage(), e);
        }
    	logger.warn("主题队列" + KafkaQueueConst.THEME_QUEUE_CUST_WECHAT_NEWS_PUSH_NAME + "业务结束");
	}
	
	/**
	 * @主题队列电视APP消息推送
	 * jiang66 2022-07-11 初版
	 * @排队叫号系统-推送叫号
	 * @param record
	 * @param ack
	 * @throws Exception 
	 */
	@KafkaListener(topics = KafkaQueueConst.THEME_QUEUE_TV_APP_NEWS_PUSH_KEY, groupId = KafkaQueueConst.THEME_GROUP_INSIDE_CON_KEY)
	public void themeQueueTvAppNewsPush(ConsumerRecord<String, String> record, Acknowledgment ack) throws Exception {
		super.preHandle();
		try {
			
			// 获取队列消息
			Map<String, Object> mpParam = super.getRecordMap(record, ack, KafkaQueueConst.THEME_GROUP_INSIDE_CON_KEY, 
					KafkaQueueConst.THEME_QUEUE_TV_APP_NEWS_PUSH_KEY, KafkaQueueConst.THEME_QUEUE_TV_APP_NEWS_PUSH_NAME);
			
			// 排队叫号-推送叫号
		    boolean bl = mshopDockInsideDirectcQuecNoticeInterface.callLiveUpConsumer(mpParam);
		    if (!bl) {
		    	super.towardsExcepQueueIncreaseNews();
		    }
        } catch(Exception e){
        	logger.error("主题队列" + KafkaQueueConst.THEME_QUEUE_TV_APP_NEWS_PUSH_NAME + "业务异常--" + e.getMessage(), e);
        }
    	logger.warn("主题队列" + KafkaQueueConst.THEME_QUEUE_TV_APP_NEWS_PUSH_NAME + "业务结束");
	}
	
	/**
	 * @主题队列客户微信银行推送
	 * @排队叫号系统-推送叫号
	 * @param record
	 * @param ack
	 * @throws Exception 
	 */
	@KafkaListener(topics = KafkaQueueConst.THEME_QUEUE_CUST_WECHAT_BANK_PUSH_KEY, groupId = KafkaQueueConst.THEME_GROUP_INSIDE_CON_KEY)
	public void themeCustWechatBankPush(ConsumerRecord<String, String> record, Acknowledgment ack) throws Exception {
		super.preHandle();
		try {
			
			// 获取队列消息
			Map<String, Object> mpParam = super.getRecordMap(record, ack, KafkaQueueConst.THEME_GROUP_INSIDE_CON_KEY, 
					KafkaQueueConst.THEME_QUEUE_CUST_WECHAT_BANK_PUSH_KEY, KafkaQueueConst.THEME_QUEUE_CUST_WECHAT_BANK_PUSH_NAME);
			
			// 排队叫号-推送叫号
			MshopDockEsbCCSPC022002306ReqEntity mshopDockEsbCCSPC022002306ReqEntity = new MshopDockEsbCCSPC022002306ReqEntity();
		    // 随机字符串
			mshopDockEsbCCSPC022002306ReqEntity.setNonceStr(super.getNonceStr0_Z(32));
		    // 机构号
			mshopDockEsbCCSPC022002306ReqEntity.setOrgNo((String) mpParam.get("orgNo"));
		    // 手机号
			mshopDockEsbCCSPC022002306ReqEntity.setPhone((String) mpParam.get("phone"));
		    // 排队号
			mshopDockEsbCCSPC022002306ReqEntity.setLiveUpNo((String) mpParam.get("liveUpNo"));
		    // 队列号校验码
			mshopDockEsbCCSPC022002306ReqEntity.setQueuenmCheckc((String) mpParam.get("queuenmCheckc"));
		    // 等待人数
			mshopDockEsbCCSPC022002306ReqEntity.setWaitNemop((String) mpParam.get("waitNemop"));
		    // 取号时间
			mshopDockEsbCCSPC022002306ReqEntity.setTakenmTime((String) mpParam.get("takenmTime"));
		    // 当前办理窗口
			mshopDockEsbCCSPC022002306ReqEntity.setCurHandleWindow((String) mpParam.get("curHandleWindow"));
			MshopDockEsbCCSPC022002306RespEntity mshopDockEsbCCSPC022002306RespEntity = mshopDockEsbCCSPC0220023Interface.call06To9409(mshopDockEsbCCSPC022002306ReqEntity);
			boolean bl = true;
			if (!MessageConst.RETURN_CODE_S.equals(mshopDockEsbCCSPC022002306RespEntity.getRspSt())) {
		    	logger.warn("主题队列" + KafkaQueueConst.THEME_QUEUE_TV_APP_NEWS_PUSH_NAME + "业务结束--业务处理异常");
				bl = false;
			}
		    if (!bl) {
		    	super.towardsExcepQueueIncreaseNews();
		    }
        } catch(Exception e){
        	logger.error("主题队列" + KafkaQueueConst.THEME_QUEUE_CUST_WECHAT_BANK_PUSH_NAME + "业务异常--" + e.getMessage(), e);
        }
    	logger.warn("主题队列" + KafkaQueueConst.THEME_QUEUE_CUST_WECHAT_BANK_PUSH_NAME + "业务结束");
	}
	
	/**
	 * @主题队列客户短信消息推送
	 * @param record
	 * @param ack
	 * @throws Exception 
	 */
	@KafkaListener(topics = KafkaQueueConst.THEME_QUEUE_CUST_MSG_NEWS_PUSH_KEY, groupId = KafkaQueueConst.THEME_GROUP_INSIDE_CON_KEY)
	public void themeQueueCustMsgNewsPush(ConsumerRecord<String, String> record, Acknowledgment ack) throws Exception {
		super.preHandle();
		try {
			
			// 获取队列消息
			Map<String, Object> mpParam = super.getRecordMap(record, ack, KafkaQueueConst.THEME_GROUP_INSIDE_CON_KEY, 
					KafkaQueueConst.THEME_QUEUE_CUST_MSG_NEWS_PUSH_KEY, KafkaQueueConst.THEME_QUEUE_CUST_MSG_NEWS_PUSH_NAME);
			
			// 排队叫号-推送叫号
//		    boolean bl = mshopDockInsideDirectcQuecNoticeInterface.callLiveUpConsumer(mpParam);
//		    if (!bl) {
//		    	super.towardsExcepQueueIncreaseNews();
//		    }
        } catch(Exception e){
        	logger.error("主题队列" + KafkaQueueConst.THEME_QUEUE_CUST_MSG_NEWS_PUSH_NAME + "业务异常--" + e.getMessage(), e);
        }
    	logger.warn("主题队列" + KafkaQueueConst.THEME_QUEUE_CUST_MSG_NEWS_PUSH_NAME + "业务结束");
	}
	
	/**
	 * @主题队列微信客户信息维护
	 * jiang66 2022-07-12 初版
	 * @数据层-微信客户信息维护
	 * @param record
	 * @param ack
	 * @throws Exception 
	 */
	@KafkaListener(topics = KafkaQueueConst.THEME_QUEUE_WECHAT_CUST_INFO_DEFEND_KEY, groupId = KafkaQueueConst.THEME_GROUP_INSIDE_CON_KEY)
	public void themeQueueWechatCustInfoDefend(ConsumerRecord<String, String> record, Acknowledgment ack) throws Exception {
		super.preHandle();
		try {
			
			// 获取队列消息
			Map<String, Object> mpParam = super.getRecordMap(record, ack, KafkaQueueConst.THEME_GROUP_INSIDE_CON_KEY, 
					KafkaQueueConst.THEME_QUEUE_WECHAT_CUST_INFO_DEFEND_KEY, KafkaQueueConst.THEME_QUEUE_WECHAT_CUST_INFO_DEFEND_NAME);
			
			// 数据层-微信客户信息维护
		    boolean bl = mshopDbaMobileCustMngTransInterface.modifyWechatAppletUserTblInfo(mpParam);
		    if (!bl) {
		    	super.towardsExcepQueueIncreaseNews();
		    }
        } catch(Exception e){
        	logger.error("主题队列" + KafkaQueueConst.THEME_QUEUE_WECHAT_CUST_INFO_DEFEND_NAME + "业务异常--" + e.getMessage(), e);
        }
    	logger.warn("主题队列" + KafkaQueueConst.THEME_QUEUE_WECHAT_CUST_INFO_DEFEND_NAME + "业务结束");
	}
	
	/**
	 * @主题队列上送埋点数据
	 * 包洪利 2022-08-09 初版
	 * @数据层-上送埋点数据
	 * @param record
	 * @param ack
	 * @throws Exception 
	 */
	@KafkaListener(topics = KafkaQueueConst.THEME_QUEUE_DELIVER_BURYPT_DATA_KEY, groupId = KafkaQueueConst.THEME_GROUP_INSIDE_CON_KEY)
	public void themeQueueDeliverBuryptData(ConsumerRecord<String, String> record, Acknowledgment ack) throws Exception {
		super.preHandle();
		try {
			
			// 获取队列消息
			Map<String, Object> mpParam = super.getRecordMap(record, ack, KafkaQueueConst.THEME_GROUP_INSIDE_CON_KEY, 
					KafkaQueueConst.THEME_QUEUE_DELIVER_BURYPT_DATA_KEY, KafkaQueueConst.THEME_QUEUE_DELIVER_BURYPT_DATA_NAME);
			
			// 数据层-手机端埋点数据
		    boolean bl = mshopDbaMobileBuryptDataTransInterface.insertBuryptData(mpParam);
		    if (!bl) {
		    	super.towardsExcepQueueIncreaseNews();
		    }
		    
		    // 向数仓分发-偶数-准实时-TODO
//		    mshopPlugKafkaOushuProInterface.deliverBuryptData(mpParam);
        } catch(Exception e){
        	logger.error("主题队列" + KafkaQueueConst.THEME_QUEUE_DELIVER_BURYPT_DATA_NAME + "业务异常--" + e.getMessage(), e);
        }
    	logger.warn("主题队列" + KafkaQueueConst.THEME_QUEUE_DELIVER_BURYPT_DATA_NAME + "业务结束");
	}
	
	/**
	 * @主题队列收集营销数据
	 * 包洪利 2022-08-31 初版
	 * @数据层-收集营销数据
	 * @param record
	 * @param ack
	 * @throws Exception 
	 */
	@KafkaListener(topics = KafkaQueueConst.THEME_QUEUE_COLLECT_MARKET_DATA_KEY, groupId = KafkaQueueConst.THEME_GROUP_INSIDE_CON_KEY)
	public void themeQueueCollectMarketData(ConsumerRecord<String, String> record, Acknowledgment ack) throws Exception {
		super.preHandle();
		try {
			
			// 获取队列消息
			Map<String, Object> mpParam = super.getRecordMap(record, ack, KafkaQueueConst.THEME_GROUP_INSIDE_CON_KEY, 
					KafkaQueueConst.THEME_QUEUE_COLLECT_MARKET_DATA_KEY, KafkaQueueConst.THEME_QUEUE_COLLECT_MARKET_DATA_NAME);
			
			// 数据层-收集营销数据
		    boolean bl = mshopComprsMngMarketMngInterface.arrangeCollectMarketData(mpParam);
		    if (!bl) {
		    	super.towardsExcepQueueIncreaseNews();
		    }
        } catch(Exception e){
        	logger.error("主题队列" + KafkaQueueConst.THEME_QUEUE_COLLECT_MARKET_DATA_NAME + "业务异常--" + e.getMessage(), e);
        }
    	logger.warn("主题队列" + KafkaQueueConst.THEME_QUEUE_COLLECT_MARKET_DATA_NAME + "业务结束");
	}
}
