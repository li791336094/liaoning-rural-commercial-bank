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
import com.cn.lnrcc.mshop.entity.app.cust.applet.GetDepositProductListRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.GetDepositProductListResponseEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.GetDepositProductDetailsRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.GetDepositProductDetailsResponseEntity;

/**
 * @金信微金融客户小程序存款产品服务类
 * @author 包洪利
 */
@RestController
@RequestMapping(value = "/app/cust/applet")
public class MshopCustAppletDepositProductServerController extends BaseMshopController {

	private final static Logger logger = LoggerFactory.getLogger(MshopCustAppletDepositProductServerController.class);

	/** 金信微金融对接客户小程序模块参数配置类 */
	@Autowired
	private AppCustAppletConfig appCustAppletConfig;

	/** Redis缓存操作类 */
	@Reference(timeout = 120000)
	private CacheInterface cacheInterface;

    /**
     * @获取存款产品列表
     * @param request
     * @param resp
     */
    @RequestMapping(value = "/getDepositProductList/", method = RequestMethod.POST)
    public void getDepositProductList(HttpServletRequest request, HttpServletResponse resp) {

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
            GetDepositProductListRequestEntity getDepositProductListRequestEntity = GetDepositProductListRequestEntity.getGetDepositProductListRequestEntity(appCustAppletConfig.getAppKey(), reqMap);

            // 应答报文
            GetDepositProductListResponseEntity getDepositProductListResponseEntity = new GetDepositProductListResponseEntity();

            // 校验请求重复
            if (cacheInterface.checkToken(getDepositProductListRequestEntity.getNonceStr())) {
                logger.info(MessageConst.RETURN_MSG_0000000003);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000003);
                return;
            }

            // 请求报文是否合法校验
            if (!appCustAppletConfig.getMchntNo().equals(getDepositProductListRequestEntity.getMchntNo())) {
                logger.info(MessageConst.RETURN_MSG_1000000023);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_1000000023);
                return;
            }

            // 请求报文非空字段校验
            if (!getDepositProductListRequestEntity.checkIsEmpty()) {
                logger.info(getDepositProductListRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000006, getDepositProductListResponseEntity.getGetDepositProductListResponseEntityMap());
                return;
            }

            // 摘要
            if (!getDepositProductListRequestEntity.checkDigest()) {
                logger.info(MessageConst.RETURN_MSG_0000000008);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000008, getDepositProductListResponseEntity.getGetDepositProductListResponseEntityMap());
                return;
            }

            // 规定最大长度的字段
            if (!getDepositProductListRequestEntity.checkOverBit()) {
                logger.info(getDepositProductListRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000009, getDepositProductListResponseEntity.getGetDepositProductListResponseEntityMap());
                return;
            }

            getDepositProductListResponseEntity.setErrorCode(MessageConst.RETURN_CODE_0);
            getDepositProductListResponseEntity.setErrorMsg("校验成功，业务功能未开通");
            // 随机字符串
            getDepositProductListResponseEntity.setNonceStr(getDepositProductListRequestEntity.getNonceStr());
            logger.info(getDepositProductListResponseEntity.getErrorMsg());
            super.responseCommitSuccess(resp, request, getDepositProductListResponseEntity.getGetDepositProductListResponseEntityMap());
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000001);
        }
    }

    /**
     * @获取存款产品详情
     * @param request
     * @param resp
     */
    @RequestMapping(value = "/getDepositProductDetails/", method = RequestMethod.POST)
    public void getDepositProductDetails(HttpServletRequest request, HttpServletResponse resp) {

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
            GetDepositProductDetailsRequestEntity getDepositProductDetailsRequestEntity = GetDepositProductDetailsRequestEntity.getGetDepositProductDetailsRequestEntity(appCustAppletConfig.getAppKey(), reqMap);

            // 应答报文
            GetDepositProductDetailsResponseEntity getDepositProductDetailsResponseEntity = new GetDepositProductDetailsResponseEntity();

            // 校验请求重复
            if (cacheInterface.checkToken(getDepositProductDetailsRequestEntity.getNonceStr())) {
                logger.info(MessageConst.RETURN_MSG_0000000003);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000003);
                return;
            }

            // 请求报文是否合法校验
            if (!appCustAppletConfig.getMchntNo().equals(getDepositProductDetailsRequestEntity.getMchntNo())) {
                logger.info(MessageConst.RETURN_MSG_1000000023);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_1000000023);
                return;
            }

            // 请求报文非空字段校验
            if (!getDepositProductDetailsRequestEntity.checkIsEmpty()) {
                logger.info(getDepositProductDetailsRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000006, getDepositProductDetailsResponseEntity.getGetDepositProductDetailsResponseEntityMap());
                return;
            }

            // 摘要
            if (!getDepositProductDetailsRequestEntity.checkDigest()) {
                logger.info(MessageConst.RETURN_MSG_0000000008);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000008, getDepositProductDetailsResponseEntity.getGetDepositProductDetailsResponseEntityMap());
                return;
            }

            // 规定最大长度的字段
            if (!getDepositProductDetailsRequestEntity.checkOverBit()) {
                logger.info(getDepositProductDetailsRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000009, getDepositProductDetailsResponseEntity.getGetDepositProductDetailsResponseEntityMap());
                return;
            }

            getDepositProductDetailsResponseEntity.setErrorCode(MessageConst.RETURN_CODE_0);
            getDepositProductDetailsResponseEntity.setErrorMsg("校验成功，业务功能未开通");
            // 随机字符串
            getDepositProductDetailsResponseEntity.setNonceStr(getDepositProductDetailsRequestEntity.getNonceStr());
            logger.info(getDepositProductDetailsResponseEntity.getErrorMsg());
            super.responseCommitSuccess(resp, request, getDepositProductDetailsResponseEntity.getGetDepositProductDetailsResponseEntityMap());
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000001);
        }
    }

}
