package com.cn.lnrcc.mshop.plug.kafka;

import java.util.Map;

import org.apache.dubbo.config.annotation.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.cn.lnrcc.mshop.common.KafkaQueueConst;
import com.cn.lnrcc.mshop.config.PlugKafkaConfig;

/**
 * @插件层--金信微金融插件层Kafka队列服务生产者服务类
 * @author 包洪利
 */
@Service(interfaceClass = MshopPlugKafkaProInterface.class, timeout = 30000)
@Component
public class MshopPlugKafkaProService extends MshopPlugKafkaCommonService implements MshopPlugKafkaProInterface {

    private final static Logger logger = LoggerFactory.getLogger(MshopPlugKafkaProService.class);

    /** 插件层--金信微金融插件层Kafka队列服务群模块配置 */
    @Autowired
    private PlugKafkaConfig plugKafkaConfig;

//	/**
//	 * @样例
//	 * @param mpParam-参数说明
//	 * @param 必输项目：{sample-样例}
//   * @param 非必输项目：{sample-样例}
//   * @param 特殊控制项目：{sample-样例}
//	 * @return true-成功 false-失败
//	 * @throws Exception
//	 */
//	public boolean sample(Map<String, Object> mpParam) throws Exception {
//	    return super.sendThemeQueueSync(plugKafkaConfig.getSample(), plugKafkaConfig.getSample(), mpParam);
//	}

	/**
	 * @实时取号通知消息
	 * @param mpParam-参数说明
	 * @param 必输项目：{orgNo-机构号、liveUpNo-排队号、queuenmCheckc-队列号校验码}
     * @param 非必输项目：{phone-手机号}
     * @param 特殊控制项目：{(waitNemop-等待人数、curHandleWindow-当前办理窗口）-二选一必填}
	 * @return true-成功 false-失败
	 * @throws Exception
	 */
	public boolean rtimeTakenmNoticeNews(Map<String, Object> mpParam) throws Exception {
		return super.sendThemeQueue(true, KafkaQueueConst.THEME_QUEUE_RTIME_TAKENM_NOTICE_NEWS_KEY, KafkaQueueConst.THEME_QUEUE_RTIME_TAKENM_NOTICE_NEWS_NAME, mpParam);
	}

	/**
	 * @电视APP消息推送
	 * @param mpParam-参数说明
	 * @param 必输项目：{orgNo-机构号、liveUpNo-排队号、queuenmCheckc-队列号校验码、curHandleWindow-当前办理窗口}
	 * @param 非必输项目：{serviceName-业务名称、waitNemop-等待人数、custSname-客户姓名} 
     * @param 特殊控制项目：无
	 * @return true-成功 false-失败
	 * @throws Exception
	 */
	public boolean tvAppNewsPush(Map<String, Object> mpParam) throws Exception {
		return super.sendThemeQueueAsync(true, KafkaQueueConst.THEME_QUEUE_TV_APP_NEWS_PUSH_KEY, KafkaQueueConst.THEME_QUEUE_TV_APP_NEWS_PUSH_NAME, mpParam);
	}

	/**
	 * @客户微信银行推送
	 * @param mpParam-参数说明
	 * @param 必输项目：{orgNo-机构号、phone-手机号、liveUpNo-排队号、queuenmCheckc-队列号校验码、curHandleWindow-当前办理窗口}
	 * @param 非必输项目：{waitNemop-等待人数、takenmTime-取号时间} 
     * @param 特殊控制项目：无
	 * @return true-成功 false-失败
	 * @throws Exception
	 */
	public boolean custWechatBankPush(Map<String, Object> mpParam) throws Exception {
		return super.sendThemeQueueAsync(true, KafkaQueueConst.THEME_QUEUE_CUST_WECHAT_BANK_PUSH_KEY, KafkaQueueConst.THEME_QUEUE_CUST_WECHAT_BANK_PUSH_NAME, mpParam);
	}

	/**
	 * @客户微信消息推送
	 * @param mpParam
	 * @param 必输项目：{appId-小程序appId、openId-小程序openId、newsMouldId-消息模板ID}
     * @param 非必输项目：{根据模板输入参数
     * @param 非必输项目：1001-排队到号通知--{"character_string1":{"liveUpNo":"排队票号","value":"liveUpNo"},"thing12":{"curHandleWindow":"叫号窗口","value":"curHandleWindow"}}
     * @param 非必输项目：1002-用卡风险提醒--{"thing7":{"handleProposal":"处理建议","value":"handleProposal"},"date3":{"transTime":"交易时间","value":"transTime"},"thing4":{"transType":"交易类型","value":"transType"}}
     * @param 非必输项目：}
     * @param 特殊控制项目：无
	 * @return true-成功 false-失败
	 * @throws Exception
	 */
	public boolean custWechatNewsPush(Map<String, Object> mpParam) throws Exception {
		return super.sendThemeQueueAsync(true, KafkaQueueConst.THEME_QUEUE_CUST_WECHAT_NEWS_PUSH_KEY, KafkaQueueConst.THEME_QUEUE_CUST_WECHAT_NEWS_PUSH_NAME, mpParam);
	}

	/**
	 * @客户短信消息推送
	 * @param mpParam
	 * @param 必输项目：{service_code-消息模板ID、branch_id-法人机构、sms_type-短信业务类型、tel_number-客户手机号}
	 * @param 非必输项目：{cust_no-客户编号} 
     * @param 特殊控制项目：{不能全为空：(key_word1-预留字段1、key_word2-预留字段2、key_word3-预留字段3、key_word4-预留字段4、key_word5-预留字段5、
     *                      key_word6-预留字段6、key_word7-预留字段7、key_word8-预留字段8、key_word9-预留字段9、key_word10-预留字段10)}
	 * @throws Exception
	 */
	public boolean custMsgNewsPush(Map<String, Object> mpParam) throws Exception {
		return super.sendThemeQueueSync(true, KafkaQueueConst.THEME_QUEUE_CUST_MSG_NEWS_PUSH_KEY, KafkaQueueConst.THEME_QUEUE_CUST_MSG_NEWS_PUSH_NAME, mpParam);
	}

	/**
	 * @微信客户信息维护
	 * @param mpParam-参数说明
	 * @param 必输项目：{custOriginChannel-客户来源渠道、wechatAppId-微信APPID、wechatOpenId-微信OPENID}
     * @param 非必输项目：{wechatNo-微信号、wechatUniqueIdent-微信唯一标识客户在微信平台的唯一标识、wechatUserId-微信用户ID、
     *                    userSname-用户姓名、phone-手机号、signPhone-签约手机号、pidNo-身份证号、custCardNo-客户卡号、userSex-用户性别、
     *                    lateOutletsOrg-最近网点机构、lateArtifOrg-最近法人机构、belongCustMng-所属客户经理、lateClientIp-最近客户端IP、
     *                    lateLongitude-最近经度、lateLatitude-最近纬度、userType-用户类型}
     * @param 特殊控制项目：{没有指定项目}
     * @param 特殊说明:客户信息来源-{系统标识+ "-" +4位渠道标识}
	 * @return true-成功 false-失败
	 * @throws Exception
	 */
	public boolean wechatCustInfoDefend(Map<String, Object> mpParam) throws Exception {
		return super.sendThemeQueueSync(true, KafkaQueueConst.THEME_QUEUE_WECHAT_CUST_INFO_DEFEND_KEY, KafkaQueueConst.THEME_QUEUE_WECHAT_CUST_INFO_DEFEND_NAME, mpParam);
	}

	/**
	 * @上送埋点数据
	 * @param mpParam-参数说明
	 * @param 必输项目：{buryptType-埋点类型 1-访问量 2-业务量 3-时效统计、mchntNo-商户号、wechatAppId-微信APPID、serviceType-业务类型}
     * @param 非必输项目：{signIdent-签约标识 0-已签约 1-未签约、outletsOrg-网点机构、artifOrg-法人机构、custMngId-客户经理ID、clientIp-客户端IP、
     *                    longitude-经度、latitude-纬度、startTime-开始时间、endTime-结束时间、nicknm-昵称、placePosition-所在位置、headscp-头像、
     *                    productId-产品ID、productType-产品类型、productName-产品名称、productGroup-产品组、ori-来源渠道}
     * @param 特殊控制项目：{custTokenId-客户唯一标识、visitorRandomId-游客随机ID，客户唯一标识为空时必输并且两个同时存在时代表游客与用户创建关系}
	 * @return true-成功 false-失败
	 * @throws Exception
	 */
	public boolean deliverBuryptData(Map<String, Object> mpParam) throws Exception {
		return super.sendThemeQueue(true, KafkaQueueConst.THEME_QUEUE_DELIVER_BURYPT_DATA_KEY, KafkaQueueConst.THEME_QUEUE_DELIVER_BURYPT_DATA_NAME, mpParam);
	}

	/**
	 * @收集营销数据
	 * @param mpParam-参数说明
	 * @param 必输项目：{serviceType-业务类型、newsMouldId-消息模板ID、outletsOrg-网点机构、pushScript-推送话术}
     * @param 非必输项目：{wechatAppId-微信APPID、wechatOpenId-微信OPENID}
     * @param 特殊控制项目：{phone-手机号、certNo-证件号，不能同时为空}
	 * @return true-成功 false-失败
	 * @throws Exception
	 */
	public boolean collectMarketData(Map<String, Object> mpParam) throws Exception {
		return super.sendThemeQueue(true, KafkaQueueConst.THEME_QUEUE_COLLECT_MARKET_DATA_KEY, KafkaQueueConst.THEME_QUEUE_COLLECT_MARKET_DATA_NAME, mpParam);
	}

	/**
	 * @营销线索推送
	 * @param mpParam-参数说明
	 * @param 必输项目：{clueId-线索ID}
	 * @return true-成功 false-失败
	 * @throws Exception
	 */
	public boolean marketCluePush(Map<String, Object> mpParam) throws Exception {
		return super.sendThemeQueue(true, KafkaQueueConst.THEME_QUEUE_MARKET_CLUE_PUSH_KEY, KafkaQueueConst.THEME_QUEUE_MARKET_CLUE_PUSH_NAME, mpParam);
	}
}
