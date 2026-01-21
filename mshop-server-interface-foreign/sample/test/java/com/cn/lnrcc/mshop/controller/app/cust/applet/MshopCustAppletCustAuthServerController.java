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
import com.cn.lnrcc.mshop.plug.redis.CacheInterface;
import com.cn.lnrcc.mshop.entity.app.cust.applet.GetCustOpenIdRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.GetCustOpenIdResponseEntity;

/**
 * @金信微金融客户小程序客户权限服务类
 * @author 包洪利
 */
@RestController
@RequestMapping(value = "/app/cust/applet")
public class MshopCustAppletCustAuthServerController extends BaseMshopController {

	private final static Logger logger = LoggerFactory.getLogger(MshopCustAppletCustAuthServerController.class);

	/** 金信微金融对接客户小程序模块参数配置类 */
	@Autowired
	private AppCustAppletConfig appCustAppletConfig;

	/** Redis缓存操作类 */
	@Reference(timeout = 120000)
	private CacheInterface cacheInterface;

    /**
     * @获取客户OPENID
     * @param request
     * @param resp
     */
    @RequestMapping(value = "/getCustOpenId/", method = RequestMethod.POST)
    public void getCustOpenId(HttpServletRequest request, HttpServletResponse resp) {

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
            GetCustOpenIdRequestEntity getCustOpenIdRequestEntity = GetCustOpenIdRequestEntity.getGetCustOpenIdRequestEntity(appCustAppletConfig.getAppKey(), reqMap);

            // 应答报文
            GetCustOpenIdResponseEntity getCustOpenIdResponseEntity = new GetCustOpenIdResponseEntity();

            // 校验请求重复
            if (cacheInterface.checkToken(getCustOpenIdRequestEntity.getNonceStr())) {
                logger.info(MessageConst.RETURN_MSG_0000000003);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000003);
                return;
            }

            // 请求报文是否合法校验
            if (!appCustAppletConfig.getMchntNo().equals(getCustOpenIdRequestEntity.getMchntNo())) {
                logger.info(MessageConst.RETURN_MSG_1000000023);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_1000000023);
                return;
            }

            // 请求报文非空字段校验
            if (!getCustOpenIdRequestEntity.checkIsEmpty()) {
                logger.info(getCustOpenIdRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000006, getCustOpenIdResponseEntity.getGetCustOpenIdResponseEntityMap());
                return;
            }

            // 摘要
            if (!getCustOpenIdRequestEntity.checkDigest()) {
                logger.info(MessageConst.RETURN_MSG_0000000008);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000008, getCustOpenIdResponseEntity.getGetCustOpenIdResponseEntityMap());
                return;
            }

            // 规定最大长度的字段
            if (!getCustOpenIdRequestEntity.checkOverBit()) {
                logger.info(getCustOpenIdRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000009, getCustOpenIdResponseEntity.getGetCustOpenIdResponseEntityMap());
                return;
            }

            getCustOpenIdResponseEntity.setErrorCode(MessageConst.RETURN_CODE_0);
            getCustOpenIdResponseEntity.setErrorMsg("校验成功，业务功能未开通");
            // 随机字符串
            getCustOpenIdResponseEntity.setNonceStr(getCustOpenIdRequestEntity.getNonceStr());
            logger.info(getCustOpenIdResponseEntity.getErrorMsg());
            super.responseCommitSuccess(resp, request, getCustOpenIdResponseEntity.getGetCustOpenIdResponseEntityMap());
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000001);
        }
    }

}
