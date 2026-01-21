package com.cn.lnrcc.mshop.plug.kafka.oushu;

import java.util.Map;

/**
 * @插件层--金信微金融插件层Kafka偶数准实时队列服务生产者服务接口
 * @author 包洪利
 */
public interface MshopPlugKafkaOushuProInterface {

//	/** 插件层--金信微金融插件层Kafka偶数准实时队列服务生产者服务接口 */
//	@Reference(timeout = 120000)
//	private MshopPlugKafkaOushuProInterface mshopPlugKafkaOushuProInterface;

	/**
	 * @上送埋点数据
	 * @param mpParam-参数说明
	 * @param 必输项目：{buryptType-埋点类型 1-访问量 2-业务量 3-时效统计、mchntNo-商户号、wechatAppId-微信APPID、serviceType-业务类型}
     * @param 非必输项目：{signIdent-签约标识 0-已签约 1-未签约、outletsOrg-网点机构、artifOrg-法人机构、custMngId-客户经理ID、clientIp-客户端IP、
     *                    longitude-经度、latitude-纬度、startTime-开始时间、endTime-结束时间、nicknm-昵称、placePosition-所在位置、headscp-头像、
     *                    productId-产品ID、productType-产品类型、productName-产品名称、productGroup-产品组}
     * @param 特殊控制项目：{custTokenId-客户唯一标识、visitorRandomId-游客随机ID，客户唯一标识为空时必输并且两个同时存在时代表游客与用户创建关系}
	 * @return true-成功 false-失败
	 * @throws Exception
	 */
	public boolean deliverBuryptData(Map<String, Object> mpParam) throws Exception;
}
