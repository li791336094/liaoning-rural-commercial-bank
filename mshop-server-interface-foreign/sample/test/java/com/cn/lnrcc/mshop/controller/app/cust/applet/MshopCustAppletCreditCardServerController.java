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
import com.cn.lnrcc.mshop.entity.app.cust.applet.GetCreditCardAcctInfoRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.GetCreditCardAcctInfoResponseEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.GetCreditCardBillInfoRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.GetCreditCardBillInfoResponseEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.GetCreditCardBillDetailedListRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.GetCreditCardBillDetailedListResponseEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.GetCreditCardCustReserveInfoRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.GetCreditCardCustReserveInfoResponseEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.SendCreditCardReservePhoneVerCodeRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.SendCreditCardReservePhoneVerCodeResponseEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.CheckCreditCardCustIdentInfoRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.CheckCreditCardCustIdentInfoResponseEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.GetCreditCardApplySopListRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.GetCreditCardApplySopListResponseEntity;

/**
 * @金信微金融客户小程序信用卡服务类
 * @author 包洪利
 */
@RestController
@RequestMapping(value = "/app/cust/applet")
public class MshopCustAppletCreditCardServerController extends BaseMshopController {

	private final static Logger logger = LoggerFactory.getLogger(MshopCustAppletCreditCardServerController.class);

	/** 金信微金融对接客户小程序模块参数配置类 */
	@Autowired
	private AppCustAppletConfig appCustAppletConfig;

	/** Redis缓存操作类 */
	@Reference(timeout = 120000)
	private CacheInterface cacheInterface;

    /**
     * @获取信用卡账户信息
     * @param request
     * @param resp
     */
    @RequestMapping(value = "/getCreditCardAcctInfo/", method = RequestMethod.POST)
    public void getCreditCardAcctInfo(HttpServletRequest request, HttpServletResponse resp) {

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
            GetCreditCardAcctInfoRequestEntity getCreditCardAcctInfoRequestEntity = GetCreditCardAcctInfoRequestEntity.getGetCreditCardAcctInfoRequestEntity(appCustAppletConfig.getAppKey(), reqMap);

            // 应答报文
            GetCreditCardAcctInfoResponseEntity getCreditCardAcctInfoResponseEntity = new GetCreditCardAcctInfoResponseEntity();

            // 校验请求重复
            if (cacheInterface.checkToken(getCreditCardAcctInfoRequestEntity.getNonceStr())) {
                logger.info(MessageConst.RETURN_MSG_0000000003);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000003);
                return;
            }

            // 请求报文是否合法校验
            if (!appCustAppletConfig.getMchntNo().equals(getCreditCardAcctInfoRequestEntity.getMchntNo())) {
                logger.info(MessageConst.RETURN_MSG_1000000023);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_1000000023);
                return;
            }

            // 请求报文非空字段校验
            if (!getCreditCardAcctInfoRequestEntity.checkIsEmpty()) {
                logger.info(getCreditCardAcctInfoRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000006, getCreditCardAcctInfoResponseEntity.getGetCreditCardAcctInfoResponseEntityMap());
                return;
            }

            // 摘要
            if (!getCreditCardAcctInfoRequestEntity.checkDigest()) {
                logger.info(MessageConst.RETURN_MSG_0000000008);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000008, getCreditCardAcctInfoResponseEntity.getGetCreditCardAcctInfoResponseEntityMap());
                return;
            }

            // 规定最大长度的字段
            if (!getCreditCardAcctInfoRequestEntity.checkOverBit()) {
                logger.info(getCreditCardAcctInfoRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000009, getCreditCardAcctInfoResponseEntity.getGetCreditCardAcctInfoResponseEntityMap());
                return;
            }

            getCreditCardAcctInfoResponseEntity.setErrorCode(MessageConst.RETURN_CODE_0);
            getCreditCardAcctInfoResponseEntity.setErrorMsg("校验成功，业务功能未开通");
            // 随机字符串
            getCreditCardAcctInfoResponseEntity.setNonceStr(getCreditCardAcctInfoRequestEntity.getNonceStr());
            logger.info(getCreditCardAcctInfoResponseEntity.getErrorMsg());
            super.responseCommitSuccess(resp, request, getCreditCardAcctInfoResponseEntity.getGetCreditCardAcctInfoResponseEntityMap());
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000001);
        }
    }

    /**
     * @获取信用卡账单信息
     * @param request
     * @param resp
     */
    @RequestMapping(value = "/getCreditCardBillInfo/", method = RequestMethod.POST)
    public void getCreditCardBillInfo(HttpServletRequest request, HttpServletResponse resp) {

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
            GetCreditCardBillInfoRequestEntity getCreditCardBillInfoRequestEntity = GetCreditCardBillInfoRequestEntity.getGetCreditCardBillInfoRequestEntity(appCustAppletConfig.getAppKey(), reqMap);

            // 应答报文
            GetCreditCardBillInfoResponseEntity getCreditCardBillInfoResponseEntity = new GetCreditCardBillInfoResponseEntity();

            // 校验请求重复
            if (cacheInterface.checkToken(getCreditCardBillInfoRequestEntity.getNonceStr())) {
                logger.info(MessageConst.RETURN_MSG_0000000003);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000003);
                return;
            }

            // 请求报文是否合法校验
            if (!appCustAppletConfig.getMchntNo().equals(getCreditCardBillInfoRequestEntity.getMchntNo())) {
                logger.info(MessageConst.RETURN_MSG_1000000023);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_1000000023);
                return;
            }

            // 请求报文非空字段校验
            if (!getCreditCardBillInfoRequestEntity.checkIsEmpty()) {
                logger.info(getCreditCardBillInfoRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000006, getCreditCardBillInfoResponseEntity.getGetCreditCardBillInfoResponseEntityMap());
                return;
            }

            // 摘要
            if (!getCreditCardBillInfoRequestEntity.checkDigest()) {
                logger.info(MessageConst.RETURN_MSG_0000000008);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000008, getCreditCardBillInfoResponseEntity.getGetCreditCardBillInfoResponseEntityMap());
                return;
            }

            // 规定最大长度的字段
            if (!getCreditCardBillInfoRequestEntity.checkOverBit()) {
                logger.info(getCreditCardBillInfoRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000009, getCreditCardBillInfoResponseEntity.getGetCreditCardBillInfoResponseEntityMap());
                return;
            }

            getCreditCardBillInfoResponseEntity.setErrorCode(MessageConst.RETURN_CODE_0);
            getCreditCardBillInfoResponseEntity.setErrorMsg("校验成功，业务功能未开通");
            // 随机字符串
            getCreditCardBillInfoResponseEntity.setNonceStr(getCreditCardBillInfoRequestEntity.getNonceStr());
            logger.info(getCreditCardBillInfoResponseEntity.getErrorMsg());
            super.responseCommitSuccess(resp, request, getCreditCardBillInfoResponseEntity.getGetCreditCardBillInfoResponseEntityMap());
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000001);
        }
    }

    /**
     * @获取信用卡账单明细列表
     * @param request
     * @param resp
     */
    @RequestMapping(value = "/getCreditCardBillDetailedList/", method = RequestMethod.POST)
    public void getCreditCardBillDetailedList(HttpServletRequest request, HttpServletResponse resp) {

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
            GetCreditCardBillDetailedListRequestEntity getCreditCardBillDetailedListRequestEntity = GetCreditCardBillDetailedListRequestEntity.getGetCreditCardBillDetailedListRequestEntity(appCustAppletConfig.getAppKey(), reqMap);

            // 应答报文
            GetCreditCardBillDetailedListResponseEntity getCreditCardBillDetailedListResponseEntity = new GetCreditCardBillDetailedListResponseEntity();

            // 校验请求重复
            if (cacheInterface.checkToken(getCreditCardBillDetailedListRequestEntity.getNonceStr())) {
                logger.info(MessageConst.RETURN_MSG_0000000003);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000003);
                return;
            }

            // 请求报文是否合法校验
            if (!appCustAppletConfig.getMchntNo().equals(getCreditCardBillDetailedListRequestEntity.getMchntNo())) {
                logger.info(MessageConst.RETURN_MSG_1000000023);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_1000000023);
                return;
            }

            // 请求报文非空字段校验
            if (!getCreditCardBillDetailedListRequestEntity.checkIsEmpty()) {
                logger.info(getCreditCardBillDetailedListRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000006, getCreditCardBillDetailedListResponseEntity.getGetCreditCardBillDetailedListResponseEntityMap());
                return;
            }

            // 摘要
            if (!getCreditCardBillDetailedListRequestEntity.checkDigest()) {
                logger.info(MessageConst.RETURN_MSG_0000000008);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000008, getCreditCardBillDetailedListResponseEntity.getGetCreditCardBillDetailedListResponseEntityMap());
                return;
            }

            // 规定最大长度的字段
            if (!getCreditCardBillDetailedListRequestEntity.checkOverBit()) {
                logger.info(getCreditCardBillDetailedListRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000009, getCreditCardBillDetailedListResponseEntity.getGetCreditCardBillDetailedListResponseEntityMap());
                return;
            }

            getCreditCardBillDetailedListResponseEntity.setErrorCode(MessageConst.RETURN_CODE_0);
            getCreditCardBillDetailedListResponseEntity.setErrorMsg("校验成功，业务功能未开通");
            // 随机字符串
            getCreditCardBillDetailedListResponseEntity.setNonceStr(getCreditCardBillDetailedListRequestEntity.getNonceStr());
            logger.info(getCreditCardBillDetailedListResponseEntity.getErrorMsg());
            super.responseCommitSuccess(resp, request, getCreditCardBillDetailedListResponseEntity.getGetCreditCardBillDetailedListResponseEntityMap());
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000001);
        }
    }

    /**
     * @获取信用卡客户预留信息
     * @param request
     * @param resp
     */
    @RequestMapping(value = "/getCreditCardCustReserveInfo/", method = RequestMethod.POST)
    public void getCreditCardCustReserveInfo(HttpServletRequest request, HttpServletResponse resp) {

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
            GetCreditCardCustReserveInfoRequestEntity getCreditCardCustReserveInfoRequestEntity = GetCreditCardCustReserveInfoRequestEntity.getGetCreditCardCustReserveInfoRequestEntity(appCustAppletConfig.getAppKey(), reqMap);

            // 应答报文
            GetCreditCardCustReserveInfoResponseEntity getCreditCardCustReserveInfoResponseEntity = new GetCreditCardCustReserveInfoResponseEntity();

            // 校验请求重复
            if (cacheInterface.checkToken(getCreditCardCustReserveInfoRequestEntity.getNonceStr())) {
                logger.info(MessageConst.RETURN_MSG_0000000003);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000003);
                return;
            }

            // 请求报文是否合法校验
            if (!appCustAppletConfig.getMchntNo().equals(getCreditCardCustReserveInfoRequestEntity.getMchntNo())) {
                logger.info(MessageConst.RETURN_MSG_1000000023);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_1000000023);
                return;
            }

            // 请求报文非空字段校验
            if (!getCreditCardCustReserveInfoRequestEntity.checkIsEmpty()) {
                logger.info(getCreditCardCustReserveInfoRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000006, getCreditCardCustReserveInfoResponseEntity.getGetCreditCardCustReserveInfoResponseEntityMap());
                return;
            }

            // 摘要
            if (!getCreditCardCustReserveInfoRequestEntity.checkDigest()) {
                logger.info(MessageConst.RETURN_MSG_0000000008);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000008, getCreditCardCustReserveInfoResponseEntity.getGetCreditCardCustReserveInfoResponseEntityMap());
                return;
            }

            // 规定最大长度的字段
            if (!getCreditCardCustReserveInfoRequestEntity.checkOverBit()) {
                logger.info(getCreditCardCustReserveInfoRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000009, getCreditCardCustReserveInfoResponseEntity.getGetCreditCardCustReserveInfoResponseEntityMap());
                return;
            }

            getCreditCardCustReserveInfoResponseEntity.setErrorCode(MessageConst.RETURN_CODE_0);
            getCreditCardCustReserveInfoResponseEntity.setErrorMsg("校验成功，业务功能未开通");
            // 随机字符串
            getCreditCardCustReserveInfoResponseEntity.setNonceStr(getCreditCardCustReserveInfoRequestEntity.getNonceStr());
            logger.info(getCreditCardCustReserveInfoResponseEntity.getErrorMsg());
            super.responseCommitSuccess(resp, request, getCreditCardCustReserveInfoResponseEntity.getGetCreditCardCustReserveInfoResponseEntityMap());
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000001);
        }
    }

    /**
     * @发送信用卡预留手机号验证码
     * @param request
     * @param resp
     */
    @RequestMapping(value = "/sendCreditCardReservePhoneVerCode/", method = RequestMethod.POST)
    public void sendCreditCardReservePhoneVerCode(HttpServletRequest request, HttpServletResponse resp) {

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
            SendCreditCardReservePhoneVerCodeRequestEntity sendCreditCardReservePhoneVerCodeRequestEntity = SendCreditCardReservePhoneVerCodeRequestEntity.getSendCreditCardReservePhoneVerCodeRequestEntity(appCustAppletConfig.getAppKey(), reqMap);

            // 应答报文
            SendCreditCardReservePhoneVerCodeResponseEntity sendCreditCardReservePhoneVerCodeResponseEntity = new SendCreditCardReservePhoneVerCodeResponseEntity();

            // 校验请求重复
            if (cacheInterface.checkToken(sendCreditCardReservePhoneVerCodeRequestEntity.getNonceStr())) {
                logger.info(MessageConst.RETURN_MSG_0000000003);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000003);
                return;
            }

            // 请求报文是否合法校验
            if (!appCustAppletConfig.getMchntNo().equals(sendCreditCardReservePhoneVerCodeRequestEntity.getMchntNo())) {
                logger.info(MessageConst.RETURN_MSG_1000000023);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_1000000023);
                return;
            }

            // 请求报文非空字段校验
            if (!sendCreditCardReservePhoneVerCodeRequestEntity.checkIsEmpty()) {
                logger.info(sendCreditCardReservePhoneVerCodeRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000006, sendCreditCardReservePhoneVerCodeResponseEntity.getSendCreditCardReservePhoneVerCodeResponseEntityMap());
                return;
            }

            // 摘要
            if (!sendCreditCardReservePhoneVerCodeRequestEntity.checkDigest()) {
                logger.info(MessageConst.RETURN_MSG_0000000008);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000008, sendCreditCardReservePhoneVerCodeResponseEntity.getSendCreditCardReservePhoneVerCodeResponseEntityMap());
                return;
            }

            // 规定最大长度的字段
            if (!sendCreditCardReservePhoneVerCodeRequestEntity.checkOverBit()) {
                logger.info(sendCreditCardReservePhoneVerCodeRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000009, sendCreditCardReservePhoneVerCodeResponseEntity.getSendCreditCardReservePhoneVerCodeResponseEntityMap());
                return;
            }

            sendCreditCardReservePhoneVerCodeResponseEntity.setErrorCode(MessageConst.RETURN_CODE_0);
            sendCreditCardReservePhoneVerCodeResponseEntity.setErrorMsg("校验成功，业务功能未开通");
            // 随机字符串
            sendCreditCardReservePhoneVerCodeResponseEntity.setNonceStr(sendCreditCardReservePhoneVerCodeRequestEntity.getNonceStr());
            logger.info(sendCreditCardReservePhoneVerCodeResponseEntity.getErrorMsg());
            super.responseCommitSuccess(resp, request, sendCreditCardReservePhoneVerCodeResponseEntity.getSendCreditCardReservePhoneVerCodeResponseEntityMap());
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000001);
        }
    }

    /**
     * @校验信用卡客户身份信息
     * @param request
     * @param resp
     */
    @RequestMapping(value = "/checkCreditCardCustIdentInfo/", method = RequestMethod.POST)
    public void checkCreditCardCustIdentInfo(HttpServletRequest request, HttpServletResponse resp) {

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
            CheckCreditCardCustIdentInfoRequestEntity checkCreditCardCustIdentInfoRequestEntity = CheckCreditCardCustIdentInfoRequestEntity.getCheckCreditCardCustIdentInfoRequestEntity(appCustAppletConfig.getAppKey(), reqMap);

            // 应答报文
            CheckCreditCardCustIdentInfoResponseEntity checkCreditCardCustIdentInfoResponseEntity = new CheckCreditCardCustIdentInfoResponseEntity();

            // 校验请求重复
            if (cacheInterface.checkToken(checkCreditCardCustIdentInfoRequestEntity.getNonceStr())) {
                logger.info(MessageConst.RETURN_MSG_0000000003);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000003);
                return;
            }

            // 请求报文是否合法校验
            if (!appCustAppletConfig.getMchntNo().equals(checkCreditCardCustIdentInfoRequestEntity.getMchntNo())) {
                logger.info(MessageConst.RETURN_MSG_1000000023);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_1000000023);
                return;
            }

            // 请求报文非空字段校验
            if (!checkCreditCardCustIdentInfoRequestEntity.checkIsEmpty()) {
                logger.info(checkCreditCardCustIdentInfoRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000006, checkCreditCardCustIdentInfoResponseEntity.getCheckCreditCardCustIdentInfoResponseEntityMap());
                return;
            }

            // 摘要
            if (!checkCreditCardCustIdentInfoRequestEntity.checkDigest()) {
                logger.info(MessageConst.RETURN_MSG_0000000008);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000008, checkCreditCardCustIdentInfoResponseEntity.getCheckCreditCardCustIdentInfoResponseEntityMap());
                return;
            }

            // 规定最大长度的字段
            if (!checkCreditCardCustIdentInfoRequestEntity.checkOverBit()) {
                logger.info(checkCreditCardCustIdentInfoRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000009, checkCreditCardCustIdentInfoResponseEntity.getCheckCreditCardCustIdentInfoResponseEntityMap());
                return;
            }

            checkCreditCardCustIdentInfoResponseEntity.setErrorCode(MessageConst.RETURN_CODE_0);
            checkCreditCardCustIdentInfoResponseEntity.setErrorMsg("校验成功，业务功能未开通");
            // 随机字符串
            checkCreditCardCustIdentInfoResponseEntity.setNonceStr(checkCreditCardCustIdentInfoRequestEntity.getNonceStr());
            logger.info(checkCreditCardCustIdentInfoResponseEntity.getErrorMsg());
            super.responseCommitSuccess(resp, request, checkCreditCardCustIdentInfoResponseEntity.getCheckCreditCardCustIdentInfoResponseEntityMap());
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000001);
        }
    }

    /**
     * @获取信用卡申请进度列表
     * @param request
     * @param resp
     */
    @RequestMapping(value = "/getCreditCardApplySopList/", method = RequestMethod.POST)
    public void getCreditCardApplySopList(HttpServletRequest request, HttpServletResponse resp) {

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
            GetCreditCardApplySopListRequestEntity getCreditCardApplySopListRequestEntity = GetCreditCardApplySopListRequestEntity.getGetCreditCardApplySopListRequestEntity(appCustAppletConfig.getAppKey(), reqMap);

            // 应答报文
            GetCreditCardApplySopListResponseEntity getCreditCardApplySopListResponseEntity = new GetCreditCardApplySopListResponseEntity();

            // 校验请求重复
            if (cacheInterface.checkToken(getCreditCardApplySopListRequestEntity.getNonceStr())) {
                logger.info(MessageConst.RETURN_MSG_0000000003);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000003);
                return;
            }

            // 请求报文是否合法校验
            if (!appCustAppletConfig.getMchntNo().equals(getCreditCardApplySopListRequestEntity.getMchntNo())) {
                logger.info(MessageConst.RETURN_MSG_1000000023);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_1000000023);
                return;
            }

            // 请求报文非空字段校验
            if (!getCreditCardApplySopListRequestEntity.checkIsEmpty()) {
                logger.info(getCreditCardApplySopListRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000006, getCreditCardApplySopListResponseEntity.getGetCreditCardApplySopListResponseEntityMap());
                return;
            }

            // 摘要
            if (!getCreditCardApplySopListRequestEntity.checkDigest()) {
                logger.info(MessageConst.RETURN_MSG_0000000008);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000008, getCreditCardApplySopListResponseEntity.getGetCreditCardApplySopListResponseEntityMap());
                return;
            }

            // 规定最大长度的字段
            if (!getCreditCardApplySopListRequestEntity.checkOverBit()) {
                logger.info(getCreditCardApplySopListRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000009, getCreditCardApplySopListResponseEntity.getGetCreditCardApplySopListResponseEntityMap());
                return;
            }

            getCreditCardApplySopListResponseEntity.setErrorCode(MessageConst.RETURN_CODE_0);
            getCreditCardApplySopListResponseEntity.setErrorMsg("校验成功，业务功能未开通");
            // 随机字符串
            getCreditCardApplySopListResponseEntity.setNonceStr(getCreditCardApplySopListRequestEntity.getNonceStr());
            logger.info(getCreditCardApplySopListResponseEntity.getErrorMsg());
            super.responseCommitSuccess(resp, request, getCreditCardApplySopListResponseEntity.getGetCreditCardApplySopListResponseEntityMap());
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000001);
        }
    }

}
