package com.cn.lnrcc.mshop.controller.app.cust.applet;

import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.cn.lnrcc.mshop.common.RedisKeyConst;
import com.cn.lnrcc.utils.digestAlgorithm.Md5DigestUtil;
import org.apache.dubbo.config.annotation.Reference;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.cn.lnrcc.framework.controller.BaseMshopController;
import com.cn.lnrcc.mshop.common.MessageConst;
import com.cn.lnrcc.mshop.config.AppCustAppletConfig;
import com.cn.lnrcc.mshop.plug.redis.CacheInterface;
import com.cn.lnrcc.utils.base.Base64Util;
import com.cn.lnrcc.mshop.entity.app.cust.applet.GetMapSecretKeySignRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.GetMapSecretKeySignResponseEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.GetServerRandomCountRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.GetServerRandomCountResponseEntity;

/**
 * @author 包洪利
 * @金信微金融客户小程序基础功能服务类
 */
@RestController
@RequestMapping(value = "/app/cust/applet/base/func")
public class MshopCustAppletBaseFuncServerController extends BaseMshopController {

    private final static Logger logger = LoggerFactory.getLogger(MshopCustAppletBaseFuncServerController.class);

    /**
     * 金信微金融对接客户小程序模块参数配置类
     */
    @Autowired
    private AppCustAppletConfig appCustAppletConfig;

    /**
     * Redis缓存操作类
     */
    @Reference(timeout = 120000)
    private CacheInterface cacheInterface;

    /**
     * @param request
     * @param resp
     * @获取服务端随机数
     */
    @RequestMapping(value = "/getServerRandomCount/", method = RequestMethod.POST)
    public void getServerRandomCount(HttpServletRequest request, HttpServletResponse resp) {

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
            GetServerRandomCountRequestEntity getServerRandomCountRequestEntity = GetServerRandomCountRequestEntity.getGetServerRandomCountRequestEntity(appCustAppletConfig.getAppKey(), reqMap);

            // 应答报文
            GetServerRandomCountResponseEntity getServerRandomCountResponseEntity = new GetServerRandomCountResponseEntity();

            // 校验请求重复
            if (cacheInterface.checkToken(getServerRandomCountRequestEntity.getNonceStr())) {
                logger.info(MessageConst.RETURN_MSG_0000000003);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000003);
                return;
            }

            // 请求报文是否合法校验
            if (!appCustAppletConfig.getMchntNo().equals(getServerRandomCountRequestEntity.getMchntNo())) {
                logger.info(MessageConst.RETURN_MSG_1000000023);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_1000000023);
                return;
            }

            // 请求报文非空字段校验
            if (!getServerRandomCountRequestEntity.checkIsEmpty()) {
                logger.info(getServerRandomCountRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000006, getServerRandomCountResponseEntity.getGetServerRandomCountResponseEntityMap());
                return;
            }

            // 摘要
            if (!getServerRandomCountRequestEntity.checkDigest()) {
                logger.info(MessageConst.RETURN_MSG_0000000008);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000008, getServerRandomCountResponseEntity.getGetServerRandomCountResponseEntityMap());
                return;
            }

            // 规定最大长度的字段
            if (!getServerRandomCountRequestEntity.checkOverBit()) {
                logger.info(getServerRandomCountRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000009, getServerRandomCountResponseEntity.getGetServerRandomCountResponseEntityMap());
                return;
            }

            //生成64位tokenId
            String tokenId = super.getNonceStr0_Z(64);

            //生成 base64编码格式 64位纯数字
            //String randomFactor = super.getNonceStr0_Z(64, 16).toUpperCase();
            //String randomFactor64 = Base64Util.encode(randomFactor);
            //logger.info("服务端密码随机数：" + randomFactor);
            //logger.info("服务端密码随机数Base64：" + randomFactor64);
            String randomFactor = Base64Util.encode(super.getNonceStr0_Z(64, 10));
            //String randomFactor = "MzAzMTMyMzMzNDM1MzYzNzM4Mzk2MTYyNjM2NDY1NjY=";
            //放入redis缓存
            cacheInterface.set(RedisKeyConst.CON_APP_CUST_APPLET_BASE_FUN_SERVER_TOKEN_KEY +
            		getServerRandomCountRequestEntity.getMchntNo() +
            		getServerRandomCountRequestEntity.getCustTokenId() + tokenId,
                    randomFactor, RedisKeyConst.CON_APP_CUST_APPLET_BASE_FUN_SERVER_TOKEN_TIME_OUT);

            //返回参数拼接
            getServerRandomCountResponseEntity.setTokenId(tokenId);
            getServerRandomCountResponseEntity.setRandomFactor(randomFactor);
            getServerRandomCountResponseEntity.setErrorCode(MessageConst.RETURN_CODE_0);
            getServerRandomCountResponseEntity.setErrorMsg(MessageConst.RETURN_MSG_2000000001);
            // 随机字符串
            getServerRandomCountResponseEntity.setNonceStr(getServerRandomCountRequestEntity.getNonceStr());
            logger.info(getServerRandomCountResponseEntity.getErrorMsg());
            super.responseCommitSuccess(resp, request, getServerRandomCountResponseEntity.getGetServerRandomCountResponseEntityMap());
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000001);
        }
    }

    /**
     * @获取地图加密签名
     * @param request
     * @param resp
     */
    @RequestMapping(value = "/getMapSecretKeySign/", method = RequestMethod.POST)
    public void getMapSecretKeySign(HttpServletRequest request, HttpServletResponse resp) {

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
            GetMapSecretKeySignRequestEntity getMapSecretKeySignRequestEntity = GetMapSecretKeySignRequestEntity.getGetMapSecretKeySignRequestEntity(appCustAppletConfig.getAppKey(), reqMap);

            // 应答报文
            GetMapSecretKeySignResponseEntity getMapSecretKeySignResponseEntity = new GetMapSecretKeySignResponseEntity();

            // 校验请求重复
            if (cacheInterface.checkToken(getMapSecretKeySignRequestEntity.getNonceStr())) {
                logger.info(MessageConst.RETURN_MSG_0000000003);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000003);
                return;
            }

            // 请求报文是否合法校验
            if (!appCustAppletConfig.getMchntNo().equals(getMapSecretKeySignRequestEntity.getMchntNo())) {
                logger.info(MessageConst.RETURN_MSG_1000000023);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_1000000023);
                return;
            }

            // 请求报文非空字段校验
            if (!getMapSecretKeySignRequestEntity.checkIsEmpty()) {
                logger.info(getMapSecretKeySignRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000006, getMapSecretKeySignResponseEntity.getGetMapSecretKeySignResponseEntityMap());
                return;
            }

            // 摘要
            if (!getMapSecretKeySignRequestEntity.checkDigest()) {
                logger.info(MessageConst.RETURN_MSG_0000000008);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000008, getMapSecretKeySignResponseEntity.getGetMapSecretKeySignResponseEntityMap());
                return;
            }

            // 规定最大长度的字段
            if (!getMapSecretKeySignRequestEntity.checkOverBit()) {
                logger.info(getMapSecretKeySignRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000009, getMapSecretKeySignResponseEntity.getGetMapSecretKeySignResponseEntityMap());
                return;
            }

            //将入参和sk拼接
            String signNoSecret = getMapSecretKeySignRequestEntity.getSignNoSk() + appCustAppletConfig.getTencentMapSk();
            //拼接后进行MD5加密
            String sign = Md5DigestUtil.getMD5(signNoSecret);
            //加密串赋值
            getMapSecretKeySignResponseEntity.setSign(sign);
            getMapSecretKeySignResponseEntity.setErrorCode(MessageConst.RETURN_CODE_0);
            getMapSecretKeySignResponseEntity.setErrorMsg(MessageConst.RETURN_MSG_2000000001);
            // 随机字符串
            getMapSecretKeySignResponseEntity.setNonceStr(getMapSecretKeySignRequestEntity.getNonceStr());
            logger.info(getMapSecretKeySignResponseEntity.getErrorMsg());
            super.responseCommitSuccess(resp, request, getMapSecretKeySignResponseEntity.getGetMapSecretKeySignResponseEntityMap());
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000001);
        }
    }

}
