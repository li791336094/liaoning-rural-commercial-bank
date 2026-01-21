package com.cn.lnrcc.mshop.plug.kafka.oushu;

import java.util.Map;

import org.apache.dubbo.config.annotation.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.cn.lnrcc.mshop.common.KafkaQueueConst;
import com.cn.lnrcc.mshop.config.PlugKafkaOushuConfig;
import com.cn.lnrcc.mshop.plug.kafka.MshopPlugKafkaCommonService;

/**
 * @插件层--金信微金融插件层Kafka队列服务生产者服务类
 * @author 包洪利
 */
@Service(interfaceClass = MshopPlugKafkaOushuProInterface.class, timeout = 30000)
@Component
public class MshopPlugKafkaOushuProService extends MshopPlugKafkaCommonService implements MshopPlugKafkaOushuProInterface {

    private final static Logger logger = LoggerFactory.getLogger(MshopPlugKafkaOushuProService.class);

    /** 插件层--金信微金融插件层Kafka队列-偶数-准实时服务群模块配置 */
    @Autowired
    private PlugKafkaOushuConfig plugKafkaOushuConfig;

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
	public boolean deliverBuryptData(Map<String, Object> mpParam) throws Exception {
		return super.sendThemeQueueSync(true, KafkaQueueConst.THEME_QUEUE_RT_MSHOP_TRANS_ACCESS_KEY, KafkaQueueConst.THEME_QUEUE_RT_MSHOP_TRANS_ACCESS_NAME, mpParam);
	}
}
