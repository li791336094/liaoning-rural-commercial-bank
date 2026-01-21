package com.cn.lnrcc.mshop.controller.app.xltl.applet;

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
import com.cn.lnrcc.mshop.config.AppXltlAppletConfig;
import com.cn.lnrcc.mshop.plug.redis.CacheInterface;
import com.cn.lnrcc.mshop.entity.app.xltl.applet.GetCustOpenIdRequestEntity;
import com.cn.lnrcc.mshop.entity.app.xltl.applet.GetCustOpenIdResponseEntity;
import com.cn.lnrcc.mshop.entity.app.xltl.applet.DecryptCustPhoneRequestEntity;
import com.cn.lnrcc.mshop.entity.app.xltl.applet.DecryptCustPhoneResponseEntity;

/**
 * @金信微金融兴辽人才贷小程序客户权限服务类
 * @author 包洪利
 */
@RestController
@RequestMapping(value = "/app/xltl/applet")
public class MshopXltlAppletCustAuthServerController extends BaseMshopController {

	private final static Logger logger = LoggerFactory.getLogger(MshopXltlAppletCustAuthServerController.class);

	/** 金信微金融对接兴辽人才贷小程序模块参数配置类 */
	@Autowired
	private AppXltlAppletConfig appXltlAppletConfig;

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
            GetCustOpenIdRequestEntity getCustOpenIdRequestEntity = GetCustOpenIdRequestEntity.getGetCustOpenIdRequestEntity(appXltlAppletConfig.getAppKey(), reqMap);

            // 应答报文
            GetCustOpenIdResponseEntity getCustOpenIdResponseEntity = new GetCustOpenIdResponseEntity();

            // 校验请求重复
            if (cacheInterface.checkToken(getCustOpenIdRequestEntity.getNonceStr())) {
                logger.info(MessageConst.RETURN_MSG_0000000003);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000003);
                return;
            }

            // 请求报文是否合法校验
            if (!appXltlAppletConfig.getMchntNo().equals(getCustOpenIdRequestEntity.getMchntNo())) {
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

    /**
     * @解密客户手机号
     * @param request
     * @param resp
     */
    @RequestMapping(value = "/decryptCustPhone/", method = RequestMethod.POST)
    public void decryptCustPhone(HttpServletRequest request, HttpServletResponse resp) {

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
            DecryptCustPhoneRequestEntity decryptCustPhoneRequestEntity = DecryptCustPhoneRequestEntity.getDecryptCustPhoneRequestEntity(appXltlAppletConfig.getAppKey(), reqMap);

            // 应答报文
            DecryptCustPhoneResponseEntity decryptCustPhoneResponseEntity = new DecryptCustPhoneResponseEntity();

            // 校验请求重复
            if (cacheInterface.checkToken(decryptCustPhoneRequestEntity.getNonceStr())) {
                logger.info(MessageConst.RETURN_MSG_0000000003);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000003);
                return;
            }

            // 请求报文是否合法校验
            if (!appXltlAppletConfig.getMchntNo().equals(decryptCustPhoneRequestEntity.getMchntNo())) {
                logger.info(MessageConst.RETURN_MSG_1000000023);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_1000000023);
                return;
            }

            // 请求报文非空字段校验
            if (!decryptCustPhoneRequestEntity.checkIsEmpty()) {
                logger.info(decryptCustPhoneRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000006, decryptCustPhoneResponseEntity.getDecryptCustPhoneResponseEntityMap());
                return;
            }

            // 摘要
            if (!decryptCustPhoneRequestEntity.checkDigest()) {
                logger.info(MessageConst.RETURN_MSG_0000000008);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000008, decryptCustPhoneResponseEntity.getDecryptCustPhoneResponseEntityMap());
                return;
            }

            // 规定最大长度的字段
            if (!decryptCustPhoneRequestEntity.checkOverBit()) {
                logger.info(decryptCustPhoneRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000009, decryptCustPhoneResponseEntity.getDecryptCustPhoneResponseEntityMap());
                return;
            }

            decryptCustPhoneResponseEntity.setErrorCode(MessageConst.RETURN_CODE_0);
            decryptCustPhoneResponseEntity.setErrorMsg("校验成功，业务功能未开通");
            // 随机字符串
            decryptCustPhoneResponseEntity.setNonceStr(decryptCustPhoneRequestEntity.getNonceStr());
            logger.info(decryptCustPhoneResponseEntity.getErrorMsg());
            super.responseCommitSuccess(resp, request, decryptCustPhoneResponseEntity.getDecryptCustPhoneResponseEntityMap());
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000001);
        }
    }

}
