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
import com.cn.lnrcc.mshop.entity.app.cust.applet.GetCustCardListRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.GetCustCardListResponseEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.GetCardBalanceRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.GetCardBalanceResponseEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.GetCardTransListRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.GetCardTransListResponseEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.GetUserInfoRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.GetUserInfoResponseEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.GetCustCardNoRandomTokenRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.GetCustCardNoRandomTokenResponseEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.GetCustAllowBindCardListRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.GetCustAllowBindCardListResponseEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.WechatOnekeyCustBindCardRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.WechatOnekeyCustBindCardResponseEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.GetCustAcctInfoRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.GetCustAcctInfoResponseEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.GetCustRegularDepositListRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.GetCustRegularDepositListResponseEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.GetLocalChannelRegularDepositParticularDataRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.GetLocalChannelRegularDepositParticularDataResponseEntity;

/**
 * @金信微金融客户小程序客户管理服务类
 * @author 包洪利
 */
@RestController
@RequestMapping(value = "/app/cust/applet")
public class MshopCustAppletCustMngServerController extends BaseMshopController {

	private final static Logger logger = LoggerFactory.getLogger(MshopCustAppletCustMngServerController.class);

	/** 金信微金融对接客户小程序模块参数配置类 */
	@Autowired
	private AppCustAppletConfig appCustAppletConfig;

	/** Redis缓存操作类 */
	@Reference(timeout = 120000)
	private CacheInterface cacheInterface;

    /**
     * @获取客户卡列表
     * @param request
     * @param resp
     */
    @RequestMapping(value = "/getCustCardList/", method = RequestMethod.POST)
    public void getCustCardList(HttpServletRequest request, HttpServletResponse resp) {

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
            GetCustCardListRequestEntity getCustCardListRequestEntity = GetCustCardListRequestEntity.getGetCustCardListRequestEntity(appCustAppletConfig.getAppKey(), reqMap);

            // 应答报文
            GetCustCardListResponseEntity getCustCardListResponseEntity = new GetCustCardListResponseEntity();

            // 校验请求重复
            if (cacheInterface.checkToken(getCustCardListRequestEntity.getNonceStr())) {
                logger.info(MessageConst.RETURN_MSG_0000000003);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000003);
                return;
            }

            // 请求报文是否合法校验
            if (!appCustAppletConfig.getMchntNo().equals(getCustCardListRequestEntity.getMchntNo())) {
                logger.info(MessageConst.RETURN_MSG_1000000023);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_1000000023);
                return;
            }

            // 请求报文非空字段校验
            if (!getCustCardListRequestEntity.checkIsEmpty()) {
                logger.info(getCustCardListRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000006, getCustCardListResponseEntity.getGetCustCardListResponseEntityMap());
                return;
            }

            // 摘要
            if (!getCustCardListRequestEntity.checkDigest()) {
                logger.info(MessageConst.RETURN_MSG_0000000008);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000008, getCustCardListResponseEntity.getGetCustCardListResponseEntityMap());
                return;
            }

            // 规定最大长度的字段
            if (!getCustCardListRequestEntity.checkOverBit()) {
                logger.info(getCustCardListRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000009, getCustCardListResponseEntity.getGetCustCardListResponseEntityMap());
                return;
            }

            getCustCardListResponseEntity.setErrorCode(MessageConst.RETURN_CODE_0);
            getCustCardListResponseEntity.setErrorMsg("校验成功，业务功能未开通");
            // 随机字符串
            getCustCardListResponseEntity.setNonceStr(getCustCardListRequestEntity.getNonceStr());
            logger.info(getCustCardListResponseEntity.getErrorMsg());
            super.responseCommitSuccess(resp, request, getCustCardListResponseEntity.getGetCustCardListResponseEntityMap());
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000001);
        }
    }

    /**
     * @获取卡余额
     * @param request
     * @param resp
     */
    @RequestMapping(value = "/getCardBalance/", method = RequestMethod.POST)
    public void getCardBalance(HttpServletRequest request, HttpServletResponse resp) {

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
            GetCardBalanceRequestEntity getCardBalanceRequestEntity = GetCardBalanceRequestEntity.getGetCardBalanceRequestEntity(appCustAppletConfig.getAppKey(), reqMap);

            // 应答报文
            GetCardBalanceResponseEntity getCardBalanceResponseEntity = new GetCardBalanceResponseEntity();

            // 校验请求重复
            if (cacheInterface.checkToken(getCardBalanceRequestEntity.getNonceStr())) {
                logger.info(MessageConst.RETURN_MSG_0000000003);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000003);
                return;
            }

            // 请求报文是否合法校验
            if (!appCustAppletConfig.getMchntNo().equals(getCardBalanceRequestEntity.getMchntNo())) {
                logger.info(MessageConst.RETURN_MSG_1000000023);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_1000000023);
                return;
            }

            // 请求报文非空字段校验
            if (!getCardBalanceRequestEntity.checkIsEmpty()) {
                logger.info(getCardBalanceRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000006, getCardBalanceResponseEntity.getGetCardBalanceResponseEntityMap());
                return;
            }

            // 摘要
            if (!getCardBalanceRequestEntity.checkDigest()) {
                logger.info(MessageConst.RETURN_MSG_0000000008);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000008, getCardBalanceResponseEntity.getGetCardBalanceResponseEntityMap());
                return;
            }

            // 规定最大长度的字段
            if (!getCardBalanceRequestEntity.checkOverBit()) {
                logger.info(getCardBalanceRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000009, getCardBalanceResponseEntity.getGetCardBalanceResponseEntityMap());
                return;
            }

            getCardBalanceResponseEntity.setErrorCode(MessageConst.RETURN_CODE_0);
            getCardBalanceResponseEntity.setErrorMsg("校验成功，业务功能未开通");
            // 随机字符串
            getCardBalanceResponseEntity.setNonceStr(getCardBalanceRequestEntity.getNonceStr());
            logger.info(getCardBalanceResponseEntity.getErrorMsg());
            super.responseCommitSuccess(resp, request, getCardBalanceResponseEntity.getGetCardBalanceResponseEntityMap());
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000001);
        }
    }

    /**
     * @获取卡交易列表
     * @param request
     * @param resp
     */
    @RequestMapping(value = "/getCardTransList/", method = RequestMethod.POST)
    public void getCardTransList(HttpServletRequest request, HttpServletResponse resp) {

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
            GetCardTransListRequestEntity getCardTransListRequestEntity = GetCardTransListRequestEntity.getGetCardTransListRequestEntity(appCustAppletConfig.getAppKey(), reqMap);

            // 应答报文
            GetCardTransListResponseEntity getCardTransListResponseEntity = new GetCardTransListResponseEntity();

            // 校验请求重复
            if (cacheInterface.checkToken(getCardTransListRequestEntity.getNonceStr())) {
                logger.info(MessageConst.RETURN_MSG_0000000003);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000003);
                return;
            }

            // 请求报文是否合法校验
            if (!appCustAppletConfig.getMchntNo().equals(getCardTransListRequestEntity.getMchntNo())) {
                logger.info(MessageConst.RETURN_MSG_1000000023);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_1000000023);
                return;
            }

            // 请求报文非空字段校验
            if (!getCardTransListRequestEntity.checkIsEmpty()) {
                logger.info(getCardTransListRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000006, getCardTransListResponseEntity.getGetCardTransListResponseEntityMap());
                return;
            }

            // 摘要
            if (!getCardTransListRequestEntity.checkDigest()) {
                logger.info(MessageConst.RETURN_MSG_0000000008);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000008, getCardTransListResponseEntity.getGetCardTransListResponseEntityMap());
                return;
            }

            // 规定最大长度的字段
            if (!getCardTransListRequestEntity.checkOverBit()) {
                logger.info(getCardTransListRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000009, getCardTransListResponseEntity.getGetCardTransListResponseEntityMap());
                return;
            }

            getCardTransListResponseEntity.setErrorCode(MessageConst.RETURN_CODE_0);
            getCardTransListResponseEntity.setErrorMsg("校验成功，业务功能未开通");
            // 随机字符串
            getCardTransListResponseEntity.setNonceStr(getCardTransListRequestEntity.getNonceStr());
            logger.info(getCardTransListResponseEntity.getErrorMsg());
            super.responseCommitSuccess(resp, request, getCardTransListResponseEntity.getGetCardTransListResponseEntityMap());
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000001);
        }
    }

    /**
     * @获取用户信息
     * @param request
     * @param resp
     */
    @RequestMapping(value = "/getUserInfo/", method = RequestMethod.POST)
    public void getUserInfo(HttpServletRequest request, HttpServletResponse resp) {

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
            GetUserInfoRequestEntity getUserInfoRequestEntity = GetUserInfoRequestEntity.getGetUserInfoRequestEntity(appCustAppletConfig.getAppKey(), reqMap);

            // 应答报文
            GetUserInfoResponseEntity getUserInfoResponseEntity = new GetUserInfoResponseEntity();

            // 校验请求重复
            if (cacheInterface.checkToken(getUserInfoRequestEntity.getNonceStr())) {
                logger.info(MessageConst.RETURN_MSG_0000000003);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000003);
                return;
            }

            // 请求报文是否合法校验
            if (!appCustAppletConfig.getMchntNo().equals(getUserInfoRequestEntity.getMchntNo())) {
                logger.info(MessageConst.RETURN_MSG_1000000023);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_1000000023);
                return;
            }

            // 请求报文非空字段校验
            if (!getUserInfoRequestEntity.checkIsEmpty()) {
                logger.info(getUserInfoRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000006, getUserInfoResponseEntity.getGetUserInfoResponseEntityMap());
                return;
            }

            // 摘要
            if (!getUserInfoRequestEntity.checkDigest()) {
                logger.info(MessageConst.RETURN_MSG_0000000008);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000008, getUserInfoResponseEntity.getGetUserInfoResponseEntityMap());
                return;
            }

            // 规定最大长度的字段
            if (!getUserInfoRequestEntity.checkOverBit()) {
                logger.info(getUserInfoRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000009, getUserInfoResponseEntity.getGetUserInfoResponseEntityMap());
                return;
            }

            getUserInfoResponseEntity.setErrorCode(MessageConst.RETURN_CODE_0);
            getUserInfoResponseEntity.setErrorMsg("校验成功，业务功能未开通");
            // 随机字符串
            getUserInfoResponseEntity.setNonceStr(getUserInfoRequestEntity.getNonceStr());
            logger.info(getUserInfoResponseEntity.getErrorMsg());
            super.responseCommitSuccess(resp, request, getUserInfoResponseEntity.getGetUserInfoResponseEntityMap());
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000001);
        }
    }

    /**
     * @获取客户卡号随机TOKEN
     * @param request
     * @param resp
     */
    @RequestMapping(value = "/getCustCardNoRandomToken/", method = RequestMethod.POST)
    public void getCustCardNoRandomToken(HttpServletRequest request, HttpServletResponse resp) {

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
            GetCustCardNoRandomTokenRequestEntity getCustCardNoRandomTokenRequestEntity = GetCustCardNoRandomTokenRequestEntity.getGetCustCardNoRandomTokenRequestEntity(appCustAppletConfig.getAppKey(), reqMap);

            // 应答报文
            GetCustCardNoRandomTokenResponseEntity getCustCardNoRandomTokenResponseEntity = new GetCustCardNoRandomTokenResponseEntity();

            // 校验请求重复
            if (cacheInterface.checkToken(getCustCardNoRandomTokenRequestEntity.getNonceStr())) {
                logger.info(MessageConst.RETURN_MSG_0000000003);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000003);
                return;
            }

            // 请求报文是否合法校验
            if (!appCustAppletConfig.getMchntNo().equals(getCustCardNoRandomTokenRequestEntity.getMchntNo())) {
                logger.info(MessageConst.RETURN_MSG_1000000023);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_1000000023);
                return;
            }

            // 请求报文非空字段校验
            if (!getCustCardNoRandomTokenRequestEntity.checkIsEmpty()) {
                logger.info(getCustCardNoRandomTokenRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000006, getCustCardNoRandomTokenResponseEntity.getGetCustCardNoRandomTokenResponseEntityMap());
                return;
            }

            // 摘要
            if (!getCustCardNoRandomTokenRequestEntity.checkDigest()) {
                logger.info(MessageConst.RETURN_MSG_0000000008);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000008, getCustCardNoRandomTokenResponseEntity.getGetCustCardNoRandomTokenResponseEntityMap());
                return;
            }

            // 规定最大长度的字段
            if (!getCustCardNoRandomTokenRequestEntity.checkOverBit()) {
                logger.info(getCustCardNoRandomTokenRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000009, getCustCardNoRandomTokenResponseEntity.getGetCustCardNoRandomTokenResponseEntityMap());
                return;
            }

            getCustCardNoRandomTokenResponseEntity.setErrorCode(MessageConst.RETURN_CODE_0);
            getCustCardNoRandomTokenResponseEntity.setErrorMsg("校验成功，业务功能未开通");
            // 随机字符串
            getCustCardNoRandomTokenResponseEntity.setNonceStr(getCustCardNoRandomTokenRequestEntity.getNonceStr());
            logger.info(getCustCardNoRandomTokenResponseEntity.getErrorMsg());
            super.responseCommitSuccess(resp, request, getCustCardNoRandomTokenResponseEntity.getGetCustCardNoRandomTokenResponseEntityMap());
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000001);
        }
    }

    /**
     * @获取客户允许绑卡列表
     * @param request
     * @param resp
     */
    @RequestMapping(value = "/getCustAllowBindCardList/", method = RequestMethod.POST)
    public void getCustAllowBindCardList(HttpServletRequest request, HttpServletResponse resp) {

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
            GetCustAllowBindCardListRequestEntity getCustAllowBindCardListRequestEntity = GetCustAllowBindCardListRequestEntity.getGetCustAllowBindCardListRequestEntity(appCustAppletConfig.getAppKey(), reqMap);

            // 应答报文
            GetCustAllowBindCardListResponseEntity getCustAllowBindCardListResponseEntity = new GetCustAllowBindCardListResponseEntity();

            // 校验请求重复
            if (cacheInterface.checkToken(getCustAllowBindCardListRequestEntity.getNonceStr())) {
                logger.info(MessageConst.RETURN_MSG_0000000003);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000003);
                return;
            }

            // 请求报文是否合法校验
            if (!appCustAppletConfig.getMchntNo().equals(getCustAllowBindCardListRequestEntity.getMchntNo())) {
                logger.info(MessageConst.RETURN_MSG_1000000023);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_1000000023);
                return;
            }

            // 请求报文非空字段校验
            if (!getCustAllowBindCardListRequestEntity.checkIsEmpty()) {
                logger.info(getCustAllowBindCardListRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000006, getCustAllowBindCardListResponseEntity.getGetCustAllowBindCardListResponseEntityMap());
                return;
            }

            // 摘要
            if (!getCustAllowBindCardListRequestEntity.checkDigest()) {
                logger.info(MessageConst.RETURN_MSG_0000000008);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000008, getCustAllowBindCardListResponseEntity.getGetCustAllowBindCardListResponseEntityMap());
                return;
            }

            // 规定最大长度的字段
            if (!getCustAllowBindCardListRequestEntity.checkOverBit()) {
                logger.info(getCustAllowBindCardListRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000009, getCustAllowBindCardListResponseEntity.getGetCustAllowBindCardListResponseEntityMap());
                return;
            }

            getCustAllowBindCardListResponseEntity.setErrorCode(MessageConst.RETURN_CODE_0);
            getCustAllowBindCardListResponseEntity.setErrorMsg("校验成功，业务功能未开通");
            // 随机字符串
            getCustAllowBindCardListResponseEntity.setNonceStr(getCustAllowBindCardListRequestEntity.getNonceStr());
            logger.info(getCustAllowBindCardListResponseEntity.getErrorMsg());
            super.responseCommitSuccess(resp, request, getCustAllowBindCardListResponseEntity.getGetCustAllowBindCardListResponseEntityMap());
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000001);
        }
    }

    /**
     * @微信一键客户绑卡
     * @param request
     * @param resp
     */
    @RequestMapping(value = "/wechatOnekeyCustBindCard/", method = RequestMethod.POST)
    public void wechatOnekeyCustBindCard(HttpServletRequest request, HttpServletResponse resp) {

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
            WechatOnekeyCustBindCardRequestEntity wechatOnekeyCustBindCardRequestEntity = WechatOnekeyCustBindCardRequestEntity.getWechatOnekeyCustBindCardRequestEntity(appCustAppletConfig.getAppKey(), reqMap);

            // 应答报文
            WechatOnekeyCustBindCardResponseEntity wechatOnekeyCustBindCardResponseEntity = new WechatOnekeyCustBindCardResponseEntity();

            // 校验请求重复
            if (cacheInterface.checkToken(wechatOnekeyCustBindCardRequestEntity.getNonceStr())) {
                logger.info(MessageConst.RETURN_MSG_0000000003);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000003);
                return;
            }

            // 请求报文是否合法校验
            if (!appCustAppletConfig.getMchntNo().equals(wechatOnekeyCustBindCardRequestEntity.getMchntNo())) {
                logger.info(MessageConst.RETURN_MSG_1000000023);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_1000000023);
                return;
            }

            // 请求报文非空字段校验
            if (!wechatOnekeyCustBindCardRequestEntity.checkIsEmpty()) {
                logger.info(wechatOnekeyCustBindCardRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000006, wechatOnekeyCustBindCardResponseEntity.getWechatOnekeyCustBindCardResponseEntityMap());
                return;
            }

            // 摘要
            if (!wechatOnekeyCustBindCardRequestEntity.checkDigest()) {
                logger.info(MessageConst.RETURN_MSG_0000000008);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000008, wechatOnekeyCustBindCardResponseEntity.getWechatOnekeyCustBindCardResponseEntityMap());
                return;
            }

            // 规定最大长度的字段
            if (!wechatOnekeyCustBindCardRequestEntity.checkOverBit()) {
                logger.info(wechatOnekeyCustBindCardRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000009, wechatOnekeyCustBindCardResponseEntity.getWechatOnekeyCustBindCardResponseEntityMap());
                return;
            }

            wechatOnekeyCustBindCardResponseEntity.setErrorCode(MessageConst.RETURN_CODE_0);
            wechatOnekeyCustBindCardResponseEntity.setErrorMsg("校验成功，业务功能未开通");
            // 随机字符串
            wechatOnekeyCustBindCardResponseEntity.setNonceStr(wechatOnekeyCustBindCardRequestEntity.getNonceStr());
            logger.info(wechatOnekeyCustBindCardResponseEntity.getErrorMsg());
            super.responseCommitSuccess(resp, request, wechatOnekeyCustBindCardResponseEntity.getWechatOnekeyCustBindCardResponseEntityMap());
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000001);
        }
    }

    /**
     * @获取客户账户信息
     * @param request
     * @param resp
     */
    @RequestMapping(value = "/getCustAcctInfo/", method = RequestMethod.POST)
    public void getCustAcctInfo(HttpServletRequest request, HttpServletResponse resp) {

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
            GetCustAcctInfoRequestEntity getCustAcctInfoRequestEntity = GetCustAcctInfoRequestEntity.getGetCustAcctInfoRequestEntity(appCustAppletConfig.getAppKey(), reqMap);

            // 应答报文
            GetCustAcctInfoResponseEntity getCustAcctInfoResponseEntity = new GetCustAcctInfoResponseEntity();

            // 校验请求重复
            if (cacheInterface.checkToken(getCustAcctInfoRequestEntity.getNonceStr())) {
                logger.info(MessageConst.RETURN_MSG_0000000003);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000003);
                return;
            }

            // 请求报文是否合法校验
            if (!appCustAppletConfig.getMchntNo().equals(getCustAcctInfoRequestEntity.getMchntNo())) {
                logger.info(MessageConst.RETURN_MSG_1000000023);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_1000000023);
                return;
            }

            // 请求报文非空字段校验
            if (!getCustAcctInfoRequestEntity.checkIsEmpty()) {
                logger.info(getCustAcctInfoRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000006, getCustAcctInfoResponseEntity.getGetCustAcctInfoResponseEntityMap());
                return;
            }

            // 摘要
            if (!getCustAcctInfoRequestEntity.checkDigest()) {
                logger.info(MessageConst.RETURN_MSG_0000000008);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000008, getCustAcctInfoResponseEntity.getGetCustAcctInfoResponseEntityMap());
                return;
            }

            // 规定最大长度的字段
            if (!getCustAcctInfoRequestEntity.checkOverBit()) {
                logger.info(getCustAcctInfoRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000009, getCustAcctInfoResponseEntity.getGetCustAcctInfoResponseEntityMap());
                return;
            }

            getCustAcctInfoResponseEntity.setErrorCode(MessageConst.RETURN_CODE_0);
            getCustAcctInfoResponseEntity.setErrorMsg("校验成功，业务功能未开通");
            // 随机字符串
            getCustAcctInfoResponseEntity.setNonceStr(getCustAcctInfoRequestEntity.getNonceStr());
            logger.info(getCustAcctInfoResponseEntity.getErrorMsg());
            super.responseCommitSuccess(resp, request, getCustAcctInfoResponseEntity.getGetCustAcctInfoResponseEntityMap());
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000001);
        }
    }

    /**
     * @获取客户定期存款列表
     * @param request
     * @param resp
     */
    @RequestMapping(value = "/getCustRegularDepositList/", method = RequestMethod.POST)
    public void getCustRegularDepositList(HttpServletRequest request, HttpServletResponse resp) {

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
            GetCustRegularDepositListRequestEntity getCustRegularDepositListRequestEntity = GetCustRegularDepositListRequestEntity.getGetCustRegularDepositListRequestEntity(appCustAppletConfig.getAppKey(), reqMap);

            // 应答报文
            GetCustRegularDepositListResponseEntity getCustRegularDepositListResponseEntity = new GetCustRegularDepositListResponseEntity();

            // 校验请求重复
            if (cacheInterface.checkToken(getCustRegularDepositListRequestEntity.getNonceStr())) {
                logger.info(MessageConst.RETURN_MSG_0000000003);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000003);
                return;
            }

            // 请求报文是否合法校验
            if (!appCustAppletConfig.getMchntNo().equals(getCustRegularDepositListRequestEntity.getMchntNo())) {
                logger.info(MessageConst.RETURN_MSG_1000000023);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_1000000023);
                return;
            }

            // 请求报文非空字段校验
            if (!getCustRegularDepositListRequestEntity.checkIsEmpty()) {
                logger.info(getCustRegularDepositListRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000006, getCustRegularDepositListResponseEntity.getGetCustRegularDepositListResponseEntityMap());
                return;
            }

            // 摘要
            if (!getCustRegularDepositListRequestEntity.checkDigest()) {
                logger.info(MessageConst.RETURN_MSG_0000000008);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000008, getCustRegularDepositListResponseEntity.getGetCustRegularDepositListResponseEntityMap());
                return;
            }

            // 规定最大长度的字段
            if (!getCustRegularDepositListRequestEntity.checkOverBit()) {
                logger.info(getCustRegularDepositListRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000009, getCustRegularDepositListResponseEntity.getGetCustRegularDepositListResponseEntityMap());
                return;
            }

            getCustRegularDepositListResponseEntity.setErrorCode(MessageConst.RETURN_CODE_0);
            getCustRegularDepositListResponseEntity.setErrorMsg("校验成功，业务功能未开通");
            // 随机字符串
            getCustRegularDepositListResponseEntity.setNonceStr(getCustRegularDepositListRequestEntity.getNonceStr());
            logger.info(getCustRegularDepositListResponseEntity.getErrorMsg());
            super.responseCommitSuccess(resp, request, getCustRegularDepositListResponseEntity.getGetCustRegularDepositListResponseEntityMap());
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000001);
        }
    }

    /**
     * @获取本地渠道定期存款详情数据
     * @param request
     * @param resp
     */
    @RequestMapping(value = "/getLocalChannelRegularDepositParticularData/", method = RequestMethod.POST)
    public void getLocalChannelRegularDepositParticularData(HttpServletRequest request, HttpServletResponse resp) {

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
            GetLocalChannelRegularDepositParticularDataRequestEntity getLocalChannelRegularDepositParticularDataRequestEntity = GetLocalChannelRegularDepositParticularDataRequestEntity.getGetLocalChannelRegularDepositParticularDataRequestEntity(appCustAppletConfig.getAppKey(), reqMap);

            // 应答报文
            GetLocalChannelRegularDepositParticularDataResponseEntity getLocalChannelRegularDepositParticularDataResponseEntity = new GetLocalChannelRegularDepositParticularDataResponseEntity();

            // 校验请求重复
            if (cacheInterface.checkToken(getLocalChannelRegularDepositParticularDataRequestEntity.getNonceStr())) {
                logger.info(MessageConst.RETURN_MSG_0000000003);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000003);
                return;
            }

            // 请求报文是否合法校验
            if (!appCustAppletConfig.getMchntNo().equals(getLocalChannelRegularDepositParticularDataRequestEntity.getMchntNo())) {
                logger.info(MessageConst.RETURN_MSG_1000000023);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_1000000023);
                return;
            }

            // 请求报文非空字段校验
            if (!getLocalChannelRegularDepositParticularDataRequestEntity.checkIsEmpty()) {
                logger.info(getLocalChannelRegularDepositParticularDataRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000006, getLocalChannelRegularDepositParticularDataResponseEntity.getGetLocalChannelRegularDepositParticularDataResponseEntityMap());
                return;
            }

            // 摘要
            if (!getLocalChannelRegularDepositParticularDataRequestEntity.checkDigest()) {
                logger.info(MessageConst.RETURN_MSG_0000000008);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000008, getLocalChannelRegularDepositParticularDataResponseEntity.getGetLocalChannelRegularDepositParticularDataResponseEntityMap());
                return;
            }

            // 规定最大长度的字段
            if (!getLocalChannelRegularDepositParticularDataRequestEntity.checkOverBit()) {
                logger.info(getLocalChannelRegularDepositParticularDataRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000009, getLocalChannelRegularDepositParticularDataResponseEntity.getGetLocalChannelRegularDepositParticularDataResponseEntityMap());
                return;
            }

            getLocalChannelRegularDepositParticularDataResponseEntity.setErrorCode(MessageConst.RETURN_CODE_0);
            getLocalChannelRegularDepositParticularDataResponseEntity.setErrorMsg("校验成功，业务功能未开通");
            // 随机字符串
            getLocalChannelRegularDepositParticularDataResponseEntity.setNonceStr(getLocalChannelRegularDepositParticularDataRequestEntity.getNonceStr());
            logger.info(getLocalChannelRegularDepositParticularDataResponseEntity.getErrorMsg());
            super.responseCommitSuccess(resp, request, getLocalChannelRegularDepositParticularDataResponseEntity.getGetLocalChannelRegularDepositParticularDataResponseEntityMap());
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000001);
        }
    }

}
