package com.cn.lnrcc.mshop.controller.app.cust.applet;

import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.dubbo.config.annotation.Reference;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.cn.lnrcc.framework.controller.BaseMshopController;
import com.cn.lnrcc.mshop.common.MessageConst;
import com.cn.lnrcc.mshop.config.AppCustAppletConfig;
import com.cn.lnrcc.mshop.plug.kafka.MshopPlugKafkaProInterface;
import com.cn.lnrcc.mshop.plug.redis.CacheInterface;
import com.cn.lnrcc.mshop.entity.app.cust.applet.DeliverBuryptDataRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.DeliverBuryptDataResponseEntity;

/**
 * @金信微金融客户小程序埋点数据服务类
 * @author 包洪利
 */
@RestController
@RequestMapping(value = "/app/cust/applet/burypt/data")
public class MshopCustAppletBuryptDataServerController extends BaseMshopController {

	private final static Logger logger = LoggerFactory.getLogger(MshopCustAppletBuryptDataServerController.class);

	/** 金信微金融对接客户小程序模块参数配置类 */
	@Autowired
	private AppCustAppletConfig appCustAppletConfig;

	/** Redis缓存操作类 */
	@Reference(timeout = 120000)
	private CacheInterface cacheInterface;
	
	/** 微信埋点写入kafka操作类 */
	@Reference(timeout = 120000)
	private MshopPlugKafkaProInterface mshopPlugKafkaProInterface;

    /**
     * @上送埋点数据
     * @param request
     * @param resp
     */
    @RequestMapping(value = "/deliverBuryptData/", method = RequestMethod.POST)
    public void deliverBuryptData(HttpServletRequest request, HttpServletResponse resp) {

        try {
            // 解析请求参数
            Map<String, Object> reqMap = super.requestToMap(request);

            // 校验请求是否为空
            if (super.isEmpty(reqMap)) {
                logger.info(MessageConst.RETURN_MSG_0000000002);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000002);
                return;
            }

            // 请求报文
            DeliverBuryptDataRequestEntity deliverBuryptDataRequestEntity = DeliverBuryptDataRequestEntity.getDeliverBuryptDataRequestEntity(appCustAppletConfig.getAppKey(), reqMap);

            // 应答报文
            DeliverBuryptDataResponseEntity deliverBuryptDataResponseEntity = new DeliverBuryptDataResponseEntity();

            // 校验请求重复
            if (cacheInterface.checkToken(deliverBuryptDataRequestEntity.getNonceStr())) {
                logger.info(MessageConst.RETURN_MSG_0000000003);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000003);
                return;
            }

            // 请求报文是否合法校验
            if (!appCustAppletConfig.getMchntNo().equals(deliverBuryptDataRequestEntity.getMchntNo())) {
                logger.info(MessageConst.RETURN_MSG_1000000023);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_1000000023);
                return;
            }

            // 请求报文非空字段校验
            if (!deliverBuryptDataRequestEntity.checkIsEmpty()) {
                logger.info(deliverBuryptDataRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000006, deliverBuryptDataResponseEntity.getDeliverBuryptDataResponseEntityMap());
                return;
            }

            // 摘要
            if (!deliverBuryptDataRequestEntity.checkDigest()) {
                logger.info(MessageConst.RETURN_MSG_0000000008);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000008, deliverBuryptDataResponseEntity.getDeliverBuryptDataResponseEntityMap());
                return;
            }

            // 规定最大长度的字段
            if (!deliverBuryptDataRequestEntity.checkOverBit()) {
                logger.info(deliverBuryptDataRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000009, deliverBuryptDataResponseEntity.getDeliverBuryptDataResponseEntityMap());
                return;
            }
            
            Map<String, Object> mpDeliverBuryptDataRequestEntityBody = deliverBuryptDataRequestEntity.getDeliverBuryptDataRequestEntityBodyMap();
            mpDeliverBuryptDataRequestEntityBody.put("wechatAppId", appCustAppletConfig.getAppId());
        	boolean bl = mshopPlugKafkaProInterface.deliverBuryptData(mpDeliverBuryptDataRequestEntityBody);
        	
        	if (bl) {
                logger.info("上送埋点数据成功");
        	} else {
                logger.info("上送埋点数据失败");
        	}
        	deliverBuryptDataResponseEntity.setErrorCode(MessageConst.RETURN_CODE_0);
        	deliverBuryptDataResponseEntity.setErrorMsg(MessageConst.RETURN_MSG_0000000000);

            // 随机字符串
            deliverBuryptDataResponseEntity.setNonceStr(deliverBuryptDataRequestEntity.getNonceStr());
            logger.info(deliverBuryptDataResponseEntity.getErrorMsg());
            super.responseCommitSuccess(resp, request, deliverBuryptDataResponseEntity.getDeliverBuryptDataResponseEntityMap());
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000001);
        }
    }

}
