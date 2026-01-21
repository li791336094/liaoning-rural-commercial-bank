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
import com.cn.lnrcc.mshop.entity.app.cust.applet.GetQRCodeJumpParamRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.GetQRCodeJumpParamResponseEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.GetCustMngExtendFuncAddrRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.GetCustMngExtendFuncAddrResponseEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.SignCustMngExtendFuncRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.SignCustMngExtendFuncResponseEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.DissCustMngExtendFuncRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.DissCustMngExtendFuncResponseEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.GetHomepMenuListRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.GetHomepMenuListResponseEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.GetHomepActListRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.GetHomepActListResponseEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.GetAddQwsCustMngQRCodeRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.GetAddQwsCustMngQRCodeResponseEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.GetAddQwsCustMngQRCodePhoneRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.GetAddQwsCustMngQRCodePhoneResponseEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.GetCustInfoByUnionIdRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.GetCustInfoByUnionIdResponseEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.GetCustMngQRCodeByUnionIdTokenRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.GetCustMngQRCodeByUnionIdTokenResponseEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.GetCustInfoByPhoneAndIdNoSixRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.GetCustInfoByPhoneAndIdNoSixResponseEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.GetCustMngQRCodePhoneByPhoneAndIdNoSixTokenRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.GetCustMngQRCodePhoneByPhoneAndIdNoSixTokenResponseEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.SendMsgCodeRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.SendMsgCodeResponseEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.MobileBankGetCustMngByTokenRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.MobileBankGetCustMngByTokenResponseEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.TokenIsExpireRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.TokenIsExpireResponseEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.QuestionRegisterRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.QuestionRegisterResponseEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.QuestionQueryRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.QuestionQueryResponseEntity;

/**
 * @金信微金融客户小程序综合管理服务类
 * @author 包洪利
 */
@RestController
@RequestMapping(value = "/app/cust/applet")
public class MshopCustAppletComprsMngServerController extends BaseMshopController {

	private final static Logger logger = LoggerFactory.getLogger(MshopCustAppletComprsMngServerController.class);

	/** 金信微金融对接客户小程序模块参数配置类 */
	@Autowired
	private AppCustAppletConfig appCustAppletConfig;

	/** Redis缓存操作类 */
	@Reference(timeout = 120000)
	private CacheInterface cacheInterface;

    /**
     * @获取二维码跳转参数
     * @param request
     * @param resp
     */
    @RequestMapping(value = "/getQRCodeJumpParam/", method = RequestMethod.POST)
    public void getQRCodeJumpParam(HttpServletRequest request, HttpServletResponse resp) {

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
            GetQRCodeJumpParamRequestEntity getQRCodeJumpParamRequestEntity = GetQRCodeJumpParamRequestEntity.getGetQRCodeJumpParamRequestEntity(appCustAppletConfig.getAppKey(), reqMap);

            // 应答报文
            GetQRCodeJumpParamResponseEntity getQRCodeJumpParamResponseEntity = new GetQRCodeJumpParamResponseEntity();

            // 校验请求重复
            if (cacheInterface.checkToken(getQRCodeJumpParamRequestEntity.getNonceStr())) {
                logger.info(MessageConst.RETURN_MSG_0000000003);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000003);
                return;
            }

            // 请求报文是否合法校验
            if (!appCustAppletConfig.getMchntNo().equals(getQRCodeJumpParamRequestEntity.getMchntNo())) {
                logger.info(MessageConst.RETURN_MSG_1000000023);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_1000000023);
                return;
            }

            // 请求报文非空字段校验
            if (!getQRCodeJumpParamRequestEntity.checkIsEmpty()) {
                logger.info(getQRCodeJumpParamRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000006, getQRCodeJumpParamResponseEntity.getGetQRCodeJumpParamResponseEntityMap());
                return;
            }

            // 摘要
            if (!getQRCodeJumpParamRequestEntity.checkDigest()) {
                logger.info(MessageConst.RETURN_MSG_0000000008);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000008, getQRCodeJumpParamResponseEntity.getGetQRCodeJumpParamResponseEntityMap());
                return;
            }

            // 规定最大长度的字段
            if (!getQRCodeJumpParamRequestEntity.checkOverBit()) {
                logger.info(getQRCodeJumpParamRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000009, getQRCodeJumpParamResponseEntity.getGetQRCodeJumpParamResponseEntityMap());
                return;
            }

            getQRCodeJumpParamResponseEntity.setErrorCode(MessageConst.RETURN_CODE_0);
            getQRCodeJumpParamResponseEntity.setErrorMsg("校验成功，业务功能未开通");
            // 随机字符串
            getQRCodeJumpParamResponseEntity.setNonceStr(getQRCodeJumpParamRequestEntity.getNonceStr());
            logger.info(getQRCodeJumpParamResponseEntity.getErrorMsg());
            super.responseCommitSuccess(resp, request, getQRCodeJumpParamResponseEntity.getGetQRCodeJumpParamResponseEntityMap());
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000001);
        }
    }

    /**
     * @获取客户经理扩展功能地址
     * @param request
     * @param resp
     */
    @RequestMapping(value = "/getCustMngExtendFuncAddr/", method = RequestMethod.POST)
    public void getCustMngExtendFuncAddr(HttpServletRequest request, HttpServletResponse resp) {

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
            GetCustMngExtendFuncAddrRequestEntity getCustMngExtendFuncAddrRequestEntity = GetCustMngExtendFuncAddrRequestEntity.getGetCustMngExtendFuncAddrRequestEntity(appCustAppletConfig.getAppKey(), reqMap);

            // 应答报文
            GetCustMngExtendFuncAddrResponseEntity getCustMngExtendFuncAddrResponseEntity = new GetCustMngExtendFuncAddrResponseEntity();

            // 校验请求重复
            if (cacheInterface.checkToken(getCustMngExtendFuncAddrRequestEntity.getNonceStr())) {
                logger.info(MessageConst.RETURN_MSG_0000000003);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000003);
                return;
            }

            // 请求报文是否合法校验
            if (!appCustAppletConfig.getMchntNo().equals(getCustMngExtendFuncAddrRequestEntity.getMchntNo())) {
                logger.info(MessageConst.RETURN_MSG_1000000023);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_1000000023);
                return;
            }

            // 请求报文非空字段校验
            if (!getCustMngExtendFuncAddrRequestEntity.checkIsEmpty()) {
                logger.info(getCustMngExtendFuncAddrRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000006, getCustMngExtendFuncAddrResponseEntity.getGetCustMngExtendFuncAddrResponseEntityMap());
                return;
            }

            // 摘要
            if (!getCustMngExtendFuncAddrRequestEntity.checkDigest()) {
                logger.info(MessageConst.RETURN_MSG_0000000008);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000008, getCustMngExtendFuncAddrResponseEntity.getGetCustMngExtendFuncAddrResponseEntityMap());
                return;
            }

            // 规定最大长度的字段
            if (!getCustMngExtendFuncAddrRequestEntity.checkOverBit()) {
                logger.info(getCustMngExtendFuncAddrRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000009, getCustMngExtendFuncAddrResponseEntity.getGetCustMngExtendFuncAddrResponseEntityMap());
                return;
            }

            getCustMngExtendFuncAddrResponseEntity.setErrorCode(MessageConst.RETURN_CODE_0);
            getCustMngExtendFuncAddrResponseEntity.setErrorMsg("校验成功，业务功能未开通");
            // 随机字符串
            getCustMngExtendFuncAddrResponseEntity.setNonceStr(getCustMngExtendFuncAddrRequestEntity.getNonceStr());
            logger.info(getCustMngExtendFuncAddrResponseEntity.getErrorMsg());
            super.responseCommitSuccess(resp, request, getCustMngExtendFuncAddrResponseEntity.getGetCustMngExtendFuncAddrResponseEntityMap());
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000001);
        }
    }

    /**
     * @签约客户经理扩展功能
     * @param request
     * @param resp
     */
    @RequestMapping(value = "/signCustMngExtendFunc/", method = RequestMethod.POST)
    public void signCustMngExtendFunc(HttpServletRequest request, HttpServletResponse resp) {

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
            SignCustMngExtendFuncRequestEntity signCustMngExtendFuncRequestEntity = SignCustMngExtendFuncRequestEntity.getSignCustMngExtendFuncRequestEntity(appCustAppletConfig.getAppKey(), reqMap);

            // 应答报文
            SignCustMngExtendFuncResponseEntity signCustMngExtendFuncResponseEntity = new SignCustMngExtendFuncResponseEntity();

            // 校验请求重复
            if (cacheInterface.checkToken(signCustMngExtendFuncRequestEntity.getNonceStr())) {
                logger.info(MessageConst.RETURN_MSG_0000000003);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000003);
                return;
            }

            // 请求报文是否合法校验
            if (!appCustAppletConfig.getMchntNo().equals(signCustMngExtendFuncRequestEntity.getMchntNo())) {
                logger.info(MessageConst.RETURN_MSG_1000000023);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_1000000023);
                return;
            }

            // 请求报文非空字段校验
            if (!signCustMngExtendFuncRequestEntity.checkIsEmpty()) {
                logger.info(signCustMngExtendFuncRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000006, signCustMngExtendFuncResponseEntity.getSignCustMngExtendFuncResponseEntityMap());
                return;
            }

            // 摘要
            if (!signCustMngExtendFuncRequestEntity.checkDigest()) {
                logger.info(MessageConst.RETURN_MSG_0000000008);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000008, signCustMngExtendFuncResponseEntity.getSignCustMngExtendFuncResponseEntityMap());
                return;
            }

            // 规定最大长度的字段
            if (!signCustMngExtendFuncRequestEntity.checkOverBit()) {
                logger.info(signCustMngExtendFuncRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000009, signCustMngExtendFuncResponseEntity.getSignCustMngExtendFuncResponseEntityMap());
                return;
            }

            signCustMngExtendFuncResponseEntity.setErrorCode(MessageConst.RETURN_CODE_0);
            signCustMngExtendFuncResponseEntity.setErrorMsg("校验成功，业务功能未开通");
            // 随机字符串
            signCustMngExtendFuncResponseEntity.setNonceStr(signCustMngExtendFuncRequestEntity.getNonceStr());
            logger.info(signCustMngExtendFuncResponseEntity.getErrorMsg());
            super.responseCommitSuccess(resp, request, signCustMngExtendFuncResponseEntity.getSignCustMngExtendFuncResponseEntityMap());
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000001);
        }
    }

    /**
     * @解约客户经理扩展功能
     * @param request
     * @param resp
     */
    @RequestMapping(value = "/dissCustMngExtendFunc/", method = RequestMethod.POST)
    public void dissCustMngExtendFunc(HttpServletRequest request, HttpServletResponse resp) {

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
            DissCustMngExtendFuncRequestEntity dissCustMngExtendFuncRequestEntity = DissCustMngExtendFuncRequestEntity.getDissCustMngExtendFuncRequestEntity(appCustAppletConfig.getAppKey(), reqMap);

            // 应答报文
            DissCustMngExtendFuncResponseEntity dissCustMngExtendFuncResponseEntity = new DissCustMngExtendFuncResponseEntity();

            // 校验请求重复
            if (cacheInterface.checkToken(dissCustMngExtendFuncRequestEntity.getNonceStr())) {
                logger.info(MessageConst.RETURN_MSG_0000000003);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000003);
                return;
            }

            // 请求报文是否合法校验
            if (!appCustAppletConfig.getMchntNo().equals(dissCustMngExtendFuncRequestEntity.getMchntNo())) {
                logger.info(MessageConst.RETURN_MSG_1000000023);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_1000000023);
                return;
            }

            // 请求报文非空字段校验
            if (!dissCustMngExtendFuncRequestEntity.checkIsEmpty()) {
                logger.info(dissCustMngExtendFuncRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000006, dissCustMngExtendFuncResponseEntity.getDissCustMngExtendFuncResponseEntityMap());
                return;
            }

            // 摘要
            if (!dissCustMngExtendFuncRequestEntity.checkDigest()) {
                logger.info(MessageConst.RETURN_MSG_0000000008);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000008, dissCustMngExtendFuncResponseEntity.getDissCustMngExtendFuncResponseEntityMap());
                return;
            }

            // 规定最大长度的字段
            if (!dissCustMngExtendFuncRequestEntity.checkOverBit()) {
                logger.info(dissCustMngExtendFuncRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000009, dissCustMngExtendFuncResponseEntity.getDissCustMngExtendFuncResponseEntityMap());
                return;
            }

            dissCustMngExtendFuncResponseEntity.setErrorCode(MessageConst.RETURN_CODE_0);
            dissCustMngExtendFuncResponseEntity.setErrorMsg("校验成功，业务功能未开通");
            // 随机字符串
            dissCustMngExtendFuncResponseEntity.setNonceStr(dissCustMngExtendFuncRequestEntity.getNonceStr());
            logger.info(dissCustMngExtendFuncResponseEntity.getErrorMsg());
            super.responseCommitSuccess(resp, request, dissCustMngExtendFuncResponseEntity.getDissCustMngExtendFuncResponseEntityMap());
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000001);
        }
    }

    /**
     * @获取首页菜单列表
     * @param request
     * @param resp
     */
    @RequestMapping(value = "/getHomepMenuList/", method = RequestMethod.POST)
    public void getHomepMenuList(HttpServletRequest request, HttpServletResponse resp) {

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
            GetHomepMenuListRequestEntity getHomepMenuListRequestEntity = GetHomepMenuListRequestEntity.getGetHomepMenuListRequestEntity(appCustAppletConfig.getAppKey(), reqMap);

            // 应答报文
            GetHomepMenuListResponseEntity getHomepMenuListResponseEntity = new GetHomepMenuListResponseEntity();

            // 校验请求重复
            if (cacheInterface.checkToken(getHomepMenuListRequestEntity.getNonceStr())) {
                logger.info(MessageConst.RETURN_MSG_0000000003);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000003);
                return;
            }

            // 请求报文是否合法校验
            if (!appCustAppletConfig.getMchntNo().equals(getHomepMenuListRequestEntity.getMchntNo())) {
                logger.info(MessageConst.RETURN_MSG_1000000023);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_1000000023);
                return;
            }

            // 请求报文非空字段校验
            if (!getHomepMenuListRequestEntity.checkIsEmpty()) {
                logger.info(getHomepMenuListRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000006, getHomepMenuListResponseEntity.getGetHomepMenuListResponseEntityMap());
                return;
            }

            // 摘要
            if (!getHomepMenuListRequestEntity.checkDigest()) {
                logger.info(MessageConst.RETURN_MSG_0000000008);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000008, getHomepMenuListResponseEntity.getGetHomepMenuListResponseEntityMap());
                return;
            }

            // 规定最大长度的字段
            if (!getHomepMenuListRequestEntity.checkOverBit()) {
                logger.info(getHomepMenuListRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000009, getHomepMenuListResponseEntity.getGetHomepMenuListResponseEntityMap());
                return;
            }

            getHomepMenuListResponseEntity.setErrorCode(MessageConst.RETURN_CODE_0);
            getHomepMenuListResponseEntity.setErrorMsg("校验成功，业务功能未开通");
            // 随机字符串
            getHomepMenuListResponseEntity.setNonceStr(getHomepMenuListRequestEntity.getNonceStr());
            logger.info(getHomepMenuListResponseEntity.getErrorMsg());
            super.responseCommitSuccess(resp, request, getHomepMenuListResponseEntity.getGetHomepMenuListResponseEntityMap());
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000001);
        }
    }

    /**
     * @获取首页活动列表
     * @param request
     * @param resp
     */
    @RequestMapping(value = "/getHomepActList/", method = RequestMethod.POST)
    public void getHomepActList(HttpServletRequest request, HttpServletResponse resp) {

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
            GetHomepActListRequestEntity getHomepActListRequestEntity = GetHomepActListRequestEntity.getGetHomepActListRequestEntity(appCustAppletConfig.getAppKey(), reqMap);

            // 应答报文
            GetHomepActListResponseEntity getHomepActListResponseEntity = new GetHomepActListResponseEntity();

            // 校验请求重复
            if (cacheInterface.checkToken(getHomepActListRequestEntity.getNonceStr())) {
                logger.info(MessageConst.RETURN_MSG_0000000003);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000003);
                return;
            }

            // 请求报文是否合法校验
            if (!appCustAppletConfig.getMchntNo().equals(getHomepActListRequestEntity.getMchntNo())) {
                logger.info(MessageConst.RETURN_MSG_1000000023);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_1000000023);
                return;
            }

            // 请求报文非空字段校验
            if (!getHomepActListRequestEntity.checkIsEmpty()) {
                logger.info(getHomepActListRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000006, getHomepActListResponseEntity.getGetHomepActListResponseEntityMap());
                return;
            }

            // 摘要
            if (!getHomepActListRequestEntity.checkDigest()) {
                logger.info(MessageConst.RETURN_MSG_0000000008);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000008, getHomepActListResponseEntity.getGetHomepActListResponseEntityMap());
                return;
            }

            // 规定最大长度的字段
            if (!getHomepActListRequestEntity.checkOverBit()) {
                logger.info(getHomepActListRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000009, getHomepActListResponseEntity.getGetHomepActListResponseEntityMap());
                return;
            }

            getHomepActListResponseEntity.setErrorCode(MessageConst.RETURN_CODE_0);
            getHomepActListResponseEntity.setErrorMsg("校验成功，业务功能未开通");
            // 随机字符串
            getHomepActListResponseEntity.setNonceStr(getHomepActListRequestEntity.getNonceStr());
            logger.info(getHomepActListResponseEntity.getErrorMsg());
            super.responseCommitSuccess(resp, request, getHomepActListResponseEntity.getGetHomepActListResponseEntityMap());
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000001);
        }
    }

    /**
     * @获取添加企微客户经理二维码
     * @param request
     * @param resp
     */
    @RequestMapping(value = "/getAddQwsCustMngQRCode/", method = RequestMethod.POST)
    public void getAddQwsCustMngQRCode(HttpServletRequest request, HttpServletResponse resp) {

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
            GetAddQwsCustMngQRCodeRequestEntity getAddQwsCustMngQRCodeRequestEntity = GetAddQwsCustMngQRCodeRequestEntity.getGetAddQwsCustMngQRCodeRequestEntity(appCustAppletConfig.getAppKey(), reqMap);

            // 应答报文
            GetAddQwsCustMngQRCodeResponseEntity getAddQwsCustMngQRCodeResponseEntity = new GetAddQwsCustMngQRCodeResponseEntity();

            // 校验请求重复
            if (cacheInterface.checkToken(getAddQwsCustMngQRCodeRequestEntity.getNonceStr())) {
                logger.info(MessageConst.RETURN_MSG_0000000003);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000003);
                return;
            }

            // 请求报文是否合法校验
            if (!appCustAppletConfig.getMchntNo().equals(getAddQwsCustMngQRCodeRequestEntity.getMchntNo())) {
                logger.info(MessageConst.RETURN_MSG_1000000023);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_1000000023);
                return;
            }

            // 请求报文非空字段校验
            if (!getAddQwsCustMngQRCodeRequestEntity.checkIsEmpty()) {
                logger.info(getAddQwsCustMngQRCodeRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000006, getAddQwsCustMngQRCodeResponseEntity.getGetAddQwsCustMngQRCodeResponseEntityMap());
                return;
            }

            // 摘要
            if (!getAddQwsCustMngQRCodeRequestEntity.checkDigest()) {
                logger.info(MessageConst.RETURN_MSG_0000000008);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000008, getAddQwsCustMngQRCodeResponseEntity.getGetAddQwsCustMngQRCodeResponseEntityMap());
                return;
            }

            // 规定最大长度的字段
            if (!getAddQwsCustMngQRCodeRequestEntity.checkOverBit()) {
                logger.info(getAddQwsCustMngQRCodeRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000009, getAddQwsCustMngQRCodeResponseEntity.getGetAddQwsCustMngQRCodeResponseEntityMap());
                return;
            }

            getAddQwsCustMngQRCodeResponseEntity.setErrorCode(MessageConst.RETURN_CODE_0);
            getAddQwsCustMngQRCodeResponseEntity.setErrorMsg("校验成功，业务功能未开通");
            // 随机字符串
            getAddQwsCustMngQRCodeResponseEntity.setNonceStr(getAddQwsCustMngQRCodeRequestEntity.getNonceStr());
            logger.info(getAddQwsCustMngQRCodeResponseEntity.getErrorMsg());
            super.responseCommitSuccess(resp, request, getAddQwsCustMngQRCodeResponseEntity.getGetAddQwsCustMngQRCodeResponseEntityMap());
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000001);
        }
    }

    /**
     * @获取添加企微客户经理二维码手机号
     * @param request
     * @param resp
     */
    @RequestMapping(value = "/getAddQwsCustMngQRCodePhone/", method = RequestMethod.POST)
    public void getAddQwsCustMngQRCodePhone(HttpServletRequest request, HttpServletResponse resp) {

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
            GetAddQwsCustMngQRCodePhoneRequestEntity getAddQwsCustMngQRCodePhoneRequestEntity = GetAddQwsCustMngQRCodePhoneRequestEntity.getGetAddQwsCustMngQRCodePhoneRequestEntity(appCustAppletConfig.getAppKey(), reqMap);

            // 应答报文
            GetAddQwsCustMngQRCodePhoneResponseEntity getAddQwsCustMngQRCodePhoneResponseEntity = new GetAddQwsCustMngQRCodePhoneResponseEntity();

            // 校验请求重复
            if (cacheInterface.checkToken(getAddQwsCustMngQRCodePhoneRequestEntity.getNonceStr())) {
                logger.info(MessageConst.RETURN_MSG_0000000003);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000003);
                return;
            }

            // 请求报文是否合法校验
            if (!appCustAppletConfig.getMchntNo().equals(getAddQwsCustMngQRCodePhoneRequestEntity.getMchntNo())) {
                logger.info(MessageConst.RETURN_MSG_1000000023);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_1000000023);
                return;
            }

            // 请求报文非空字段校验
            if (!getAddQwsCustMngQRCodePhoneRequestEntity.checkIsEmpty()) {
                logger.info(getAddQwsCustMngQRCodePhoneRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000006, getAddQwsCustMngQRCodePhoneResponseEntity.getGetAddQwsCustMngQRCodePhoneResponseEntityMap());
                return;
            }

            // 摘要
            if (!getAddQwsCustMngQRCodePhoneRequestEntity.checkDigest()) {
                logger.info(MessageConst.RETURN_MSG_0000000008);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000008, getAddQwsCustMngQRCodePhoneResponseEntity.getGetAddQwsCustMngQRCodePhoneResponseEntityMap());
                return;
            }

            // 规定最大长度的字段
            if (!getAddQwsCustMngQRCodePhoneRequestEntity.checkOverBit()) {
                logger.info(getAddQwsCustMngQRCodePhoneRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000009, getAddQwsCustMngQRCodePhoneResponseEntity.getGetAddQwsCustMngQRCodePhoneResponseEntityMap());
                return;
            }

            getAddQwsCustMngQRCodePhoneResponseEntity.setErrorCode(MessageConst.RETURN_CODE_0);
            getAddQwsCustMngQRCodePhoneResponseEntity.setErrorMsg("校验成功，业务功能未开通");
            // 随机字符串
            getAddQwsCustMngQRCodePhoneResponseEntity.setNonceStr(getAddQwsCustMngQRCodePhoneRequestEntity.getNonceStr());
            logger.info(getAddQwsCustMngQRCodePhoneResponseEntity.getErrorMsg());
            super.responseCommitSuccess(resp, request, getAddQwsCustMngQRCodePhoneResponseEntity.getGetAddQwsCustMngQRCodePhoneResponseEntityMap());
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000001);
        }
    }

    /**
     * @获取客户基本信息通过UnionId
     * @param request
     * @param resp
     */
    @RequestMapping(value = "/getCustInfoByUnionId/", method = RequestMethod.POST)
    public void getCustInfoByUnionId(HttpServletRequest request, HttpServletResponse resp) {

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
            GetCustInfoByUnionIdRequestEntity getCustInfoByUnionIdRequestEntity = GetCustInfoByUnionIdRequestEntity.getGetCustInfoByUnionIdRequestEntity(appCustAppletConfig.getAppKey(), reqMap);

            // 应答报文
            GetCustInfoByUnionIdResponseEntity getCustInfoByUnionIdResponseEntity = new GetCustInfoByUnionIdResponseEntity();

            // 校验请求重复
            if (cacheInterface.checkToken(getCustInfoByUnionIdRequestEntity.getNonceStr())) {
                logger.info(MessageConst.RETURN_MSG_0000000003);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000003);
                return;
            }

            // 请求报文是否合法校验
            if (!appCustAppletConfig.getMchntNo().equals(getCustInfoByUnionIdRequestEntity.getMchntNo())) {
                logger.info(MessageConst.RETURN_MSG_1000000023);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_1000000023);
                return;
            }

            // 请求报文非空字段校验
            if (!getCustInfoByUnionIdRequestEntity.checkIsEmpty()) {
                logger.info(getCustInfoByUnionIdRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000006, getCustInfoByUnionIdResponseEntity.getGetCustInfoByUnionIdResponseEntityMap());
                return;
            }

            // 摘要
            if (!getCustInfoByUnionIdRequestEntity.checkDigest()) {
                logger.info(MessageConst.RETURN_MSG_0000000008);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000008, getCustInfoByUnionIdResponseEntity.getGetCustInfoByUnionIdResponseEntityMap());
                return;
            }

            // 规定最大长度的字段
            if (!getCustInfoByUnionIdRequestEntity.checkOverBit()) {
                logger.info(getCustInfoByUnionIdRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000009, getCustInfoByUnionIdResponseEntity.getGetCustInfoByUnionIdResponseEntityMap());
                return;
            }

            getCustInfoByUnionIdResponseEntity.setErrorCode(MessageConst.RETURN_CODE_0);
            getCustInfoByUnionIdResponseEntity.setErrorMsg("校验成功，业务功能未开通");
            // 随机字符串
            getCustInfoByUnionIdResponseEntity.setNonceStr(getCustInfoByUnionIdRequestEntity.getNonceStr());
            logger.info(getCustInfoByUnionIdResponseEntity.getErrorMsg());
            super.responseCommitSuccess(resp, request, getCustInfoByUnionIdResponseEntity.getGetCustInfoByUnionIdResponseEntityMap());
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000001);
        }
    }

    /**
     * @获取添加企微客户经理二维码通过Token
     * @param request
     * @param resp
     */
    @RequestMapping(value = "/getCustMngQRCodeByUnionIdToken/", method = RequestMethod.POST)
    public void getCustMngQRCodeByUnionIdToken(HttpServletRequest request, HttpServletResponse resp) {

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
            GetCustMngQRCodeByUnionIdTokenRequestEntity getCustMngQRCodeByUnionIdTokenRequestEntity = GetCustMngQRCodeByUnionIdTokenRequestEntity.getGetCustMngQRCodeByUnionIdTokenRequestEntity(appCustAppletConfig.getAppKey(), reqMap);

            // 应答报文
            GetCustMngQRCodeByUnionIdTokenResponseEntity getCustMngQRCodeByUnionIdTokenResponseEntity = new GetCustMngQRCodeByUnionIdTokenResponseEntity();

            // 校验请求重复
            if (cacheInterface.checkToken(getCustMngQRCodeByUnionIdTokenRequestEntity.getNonceStr())) {
                logger.info(MessageConst.RETURN_MSG_0000000003);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000003);
                return;
            }

            // 请求报文是否合法校验
            if (!appCustAppletConfig.getMchntNo().equals(getCustMngQRCodeByUnionIdTokenRequestEntity.getMchntNo())) {
                logger.info(MessageConst.RETURN_MSG_1000000023);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_1000000023);
                return;
            }

            // 请求报文非空字段校验
            if (!getCustMngQRCodeByUnionIdTokenRequestEntity.checkIsEmpty()) {
                logger.info(getCustMngQRCodeByUnionIdTokenRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000006, getCustMngQRCodeByUnionIdTokenResponseEntity.getGetCustMngQRCodeByUnionIdTokenResponseEntityMap());
                return;
            }

            // 摘要
            if (!getCustMngQRCodeByUnionIdTokenRequestEntity.checkDigest()) {
                logger.info(MessageConst.RETURN_MSG_0000000008);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000008, getCustMngQRCodeByUnionIdTokenResponseEntity.getGetCustMngQRCodeByUnionIdTokenResponseEntityMap());
                return;
            }

            // 规定最大长度的字段
            if (!getCustMngQRCodeByUnionIdTokenRequestEntity.checkOverBit()) {
                logger.info(getCustMngQRCodeByUnionIdTokenRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000009, getCustMngQRCodeByUnionIdTokenResponseEntity.getGetCustMngQRCodeByUnionIdTokenResponseEntityMap());
                return;
            }

            getCustMngQRCodeByUnionIdTokenResponseEntity.setErrorCode(MessageConst.RETURN_CODE_0);
            getCustMngQRCodeByUnionIdTokenResponseEntity.setErrorMsg("校验成功，业务功能未开通");
            // 随机字符串
            getCustMngQRCodeByUnionIdTokenResponseEntity.setNonceStr(getCustMngQRCodeByUnionIdTokenRequestEntity.getNonceStr());
            logger.info(getCustMngQRCodeByUnionIdTokenResponseEntity.getErrorMsg());
            super.responseCommitSuccess(resp, request, getCustMngQRCodeByUnionIdTokenResponseEntity.getGetCustMngQRCodeByUnionIdTokenResponseEntityMap());
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000001);
        }
    }

    /**
     * @获取客户基本信息通过手机号和身份证后六位并验证短信验证码
     * @param request
     * @param resp
     */
    @RequestMapping(value = "/getCustInfoByPhoneAndIdNoSix/", method = RequestMethod.POST)
    public void getCustInfoByPhoneAndIdNoSix(HttpServletRequest request, HttpServletResponse resp) {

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
            GetCustInfoByPhoneAndIdNoSixRequestEntity getCustInfoByPhoneAndIdNoSixRequestEntity = GetCustInfoByPhoneAndIdNoSixRequestEntity.getGetCustInfoByPhoneAndIdNoSixRequestEntity(appCustAppletConfig.getAppKey(), reqMap);

            // 应答报文
            GetCustInfoByPhoneAndIdNoSixResponseEntity getCustInfoByPhoneAndIdNoSixResponseEntity = new GetCustInfoByPhoneAndIdNoSixResponseEntity();

            // 校验请求重复
            if (cacheInterface.checkToken(getCustInfoByPhoneAndIdNoSixRequestEntity.getNonceStr())) {
                logger.info(MessageConst.RETURN_MSG_0000000003);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000003);
                return;
            }

            // 请求报文是否合法校验
            if (!appCustAppletConfig.getMchntNo().equals(getCustInfoByPhoneAndIdNoSixRequestEntity.getMchntNo())) {
                logger.info(MessageConst.RETURN_MSG_1000000023);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_1000000023);
                return;
            }

            // 请求报文非空字段校验
            if (!getCustInfoByPhoneAndIdNoSixRequestEntity.checkIsEmpty()) {
                logger.info(getCustInfoByPhoneAndIdNoSixRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000006, getCustInfoByPhoneAndIdNoSixResponseEntity.getGetCustInfoByPhoneAndIdNoSixResponseEntityMap());
                return;
            }

            // 摘要
            if (!getCustInfoByPhoneAndIdNoSixRequestEntity.checkDigest()) {
                logger.info(MessageConst.RETURN_MSG_0000000008);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000008, getCustInfoByPhoneAndIdNoSixResponseEntity.getGetCustInfoByPhoneAndIdNoSixResponseEntityMap());
                return;
            }

            // 规定最大长度的字段
            if (!getCustInfoByPhoneAndIdNoSixRequestEntity.checkOverBit()) {
                logger.info(getCustInfoByPhoneAndIdNoSixRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000009, getCustInfoByPhoneAndIdNoSixResponseEntity.getGetCustInfoByPhoneAndIdNoSixResponseEntityMap());
                return;
            }

            getCustInfoByPhoneAndIdNoSixResponseEntity.setErrorCode(MessageConst.RETURN_CODE_0);
            getCustInfoByPhoneAndIdNoSixResponseEntity.setErrorMsg("校验成功，业务功能未开通");
            // 随机字符串
            getCustInfoByPhoneAndIdNoSixResponseEntity.setNonceStr(getCustInfoByPhoneAndIdNoSixRequestEntity.getNonceStr());
            logger.info(getCustInfoByPhoneAndIdNoSixResponseEntity.getErrorMsg());
            super.responseCommitSuccess(resp, request, getCustInfoByPhoneAndIdNoSixResponseEntity.getGetCustInfoByPhoneAndIdNoSixResponseEntityMap());
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000001);
        }
    }

    /**
     * @获取添加企微客户经理二维码手机号通过Token
     * @param request
     * @param resp
     */
    @RequestMapping(value = "/getCustMngQRCodePhoneByPhoneAndIdNoSixToken/", method = RequestMethod.POST)
    public void getCustMngQRCodePhoneByPhoneAndIdNoSixToken(HttpServletRequest request, HttpServletResponse resp) {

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
            GetCustMngQRCodePhoneByPhoneAndIdNoSixTokenRequestEntity getCustMngQRCodePhoneByPhoneAndIdNoSixTokenRequestEntity = GetCustMngQRCodePhoneByPhoneAndIdNoSixTokenRequestEntity.getGetCustMngQRCodePhoneByPhoneAndIdNoSixTokenRequestEntity(appCustAppletConfig.getAppKey(), reqMap);

            // 应答报文
            GetCustMngQRCodePhoneByPhoneAndIdNoSixTokenResponseEntity getCustMngQRCodePhoneByPhoneAndIdNoSixTokenResponseEntity = new GetCustMngQRCodePhoneByPhoneAndIdNoSixTokenResponseEntity();

            // 校验请求重复
            if (cacheInterface.checkToken(getCustMngQRCodePhoneByPhoneAndIdNoSixTokenRequestEntity.getNonceStr())) {
                logger.info(MessageConst.RETURN_MSG_0000000003);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000003);
                return;
            }

            // 请求报文是否合法校验
            if (!appCustAppletConfig.getMchntNo().equals(getCustMngQRCodePhoneByPhoneAndIdNoSixTokenRequestEntity.getMchntNo())) {
                logger.info(MessageConst.RETURN_MSG_1000000023);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_1000000023);
                return;
            }

            // 请求报文非空字段校验
            if (!getCustMngQRCodePhoneByPhoneAndIdNoSixTokenRequestEntity.checkIsEmpty()) {
                logger.info(getCustMngQRCodePhoneByPhoneAndIdNoSixTokenRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000006, getCustMngQRCodePhoneByPhoneAndIdNoSixTokenResponseEntity.getGetCustMngQRCodePhoneByPhoneAndIdNoSixTokenResponseEntityMap());
                return;
            }

            // 摘要
            if (!getCustMngQRCodePhoneByPhoneAndIdNoSixTokenRequestEntity.checkDigest()) {
                logger.info(MessageConst.RETURN_MSG_0000000008);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000008, getCustMngQRCodePhoneByPhoneAndIdNoSixTokenResponseEntity.getGetCustMngQRCodePhoneByPhoneAndIdNoSixTokenResponseEntityMap());
                return;
            }

            // 规定最大长度的字段
            if (!getCustMngQRCodePhoneByPhoneAndIdNoSixTokenRequestEntity.checkOverBit()) {
                logger.info(getCustMngQRCodePhoneByPhoneAndIdNoSixTokenRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000009, getCustMngQRCodePhoneByPhoneAndIdNoSixTokenResponseEntity.getGetCustMngQRCodePhoneByPhoneAndIdNoSixTokenResponseEntityMap());
                return;
            }

            getCustMngQRCodePhoneByPhoneAndIdNoSixTokenResponseEntity.setErrorCode(MessageConst.RETURN_CODE_0);
            getCustMngQRCodePhoneByPhoneAndIdNoSixTokenResponseEntity.setErrorMsg("校验成功，业务功能未开通");
            // 随机字符串
            getCustMngQRCodePhoneByPhoneAndIdNoSixTokenResponseEntity.setNonceStr(getCustMngQRCodePhoneByPhoneAndIdNoSixTokenRequestEntity.getNonceStr());
            logger.info(getCustMngQRCodePhoneByPhoneAndIdNoSixTokenResponseEntity.getErrorMsg());
            super.responseCommitSuccess(resp, request, getCustMngQRCodePhoneByPhoneAndIdNoSixTokenResponseEntity.getGetCustMngQRCodePhoneByPhoneAndIdNoSixTokenResponseEntityMap());
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000001);
        }
    }

    /**
     * @发送短信验证码
     * @param request
     * @param resp
     */
    @RequestMapping(value = "/sendMsgCode/", method = RequestMethod.POST)
    public void sendMsgCode(HttpServletRequest request, HttpServletResponse resp) {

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
            SendMsgCodeRequestEntity sendMsgCodeRequestEntity = SendMsgCodeRequestEntity.getSendMsgCodeRequestEntity(appCustAppletConfig.getAppKey(), reqMap);

            // 应答报文
            SendMsgCodeResponseEntity sendMsgCodeResponseEntity = new SendMsgCodeResponseEntity();

            // 校验请求重复
            if (cacheInterface.checkToken(sendMsgCodeRequestEntity.getNonceStr())) {
                logger.info(MessageConst.RETURN_MSG_0000000003);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000003);
                return;
            }

            // 请求报文是否合法校验
            if (!appCustAppletConfig.getMchntNo().equals(sendMsgCodeRequestEntity.getMchntNo())) {
                logger.info(MessageConst.RETURN_MSG_1000000023);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_1000000023);
                return;
            }

            // 请求报文非空字段校验
            if (!sendMsgCodeRequestEntity.checkIsEmpty()) {
                logger.info(sendMsgCodeRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000006, sendMsgCodeResponseEntity.getSendMsgCodeResponseEntityMap());
                return;
            }

            // 摘要
            if (!sendMsgCodeRequestEntity.checkDigest()) {
                logger.info(MessageConst.RETURN_MSG_0000000008);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000008, sendMsgCodeResponseEntity.getSendMsgCodeResponseEntityMap());
                return;
            }

            // 规定最大长度的字段
            if (!sendMsgCodeRequestEntity.checkOverBit()) {
                logger.info(sendMsgCodeRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000009, sendMsgCodeResponseEntity.getSendMsgCodeResponseEntityMap());
                return;
            }

            sendMsgCodeResponseEntity.setErrorCode(MessageConst.RETURN_CODE_0);
            sendMsgCodeResponseEntity.setErrorMsg("校验成功，业务功能未开通");
            // 随机字符串
            sendMsgCodeResponseEntity.setNonceStr(sendMsgCodeRequestEntity.getNonceStr());
            logger.info(sendMsgCodeResponseEntity.getErrorMsg());
            super.responseCommitSuccess(resp, request, sendMsgCodeResponseEntity.getSendMsgCodeResponseEntityMap());
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000001);
        }
    }

    /**
     * @手机银行专属获取客户经理二维码根据Token
     * @param request
     * @param resp
     */
    @RequestMapping(value = "/mobileBankGetCustMngByToken/", method = RequestMethod.POST)
    public void mobileBankGetCustMngByToken(HttpServletRequest request, HttpServletResponse resp) {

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
            MobileBankGetCustMngByTokenRequestEntity mobileBankGetCustMngByTokenRequestEntity = MobileBankGetCustMngByTokenRequestEntity.getMobileBankGetCustMngByTokenRequestEntity(appCustAppletConfig.getAppKey(), reqMap);

            // 应答报文
            MobileBankGetCustMngByTokenResponseEntity mobileBankGetCustMngByTokenResponseEntity = new MobileBankGetCustMngByTokenResponseEntity();

            // 校验请求重复
            if (cacheInterface.checkToken(mobileBankGetCustMngByTokenRequestEntity.getNonceStr())) {
                logger.info(MessageConst.RETURN_MSG_0000000003);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000003);
                return;
            }

            // 请求报文是否合法校验
            if (!appCustAppletConfig.getMchntNo().equals(mobileBankGetCustMngByTokenRequestEntity.getMchntNo())) {
                logger.info(MessageConst.RETURN_MSG_1000000023);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_1000000023);
                return;
            }

            // 请求报文非空字段校验
            if (!mobileBankGetCustMngByTokenRequestEntity.checkIsEmpty()) {
                logger.info(mobileBankGetCustMngByTokenRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000006, mobileBankGetCustMngByTokenResponseEntity.getMobileBankGetCustMngByTokenResponseEntityMap());
                return;
            }

            // 摘要
            if (!mobileBankGetCustMngByTokenRequestEntity.checkDigest()) {
                logger.info(MessageConst.RETURN_MSG_0000000008);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000008, mobileBankGetCustMngByTokenResponseEntity.getMobileBankGetCustMngByTokenResponseEntityMap());
                return;
            }

            // 规定最大长度的字段
            if (!mobileBankGetCustMngByTokenRequestEntity.checkOverBit()) {
                logger.info(mobileBankGetCustMngByTokenRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000009, mobileBankGetCustMngByTokenResponseEntity.getMobileBankGetCustMngByTokenResponseEntityMap());
                return;
            }

            mobileBankGetCustMngByTokenResponseEntity.setErrorCode(MessageConst.RETURN_CODE_0);
            mobileBankGetCustMngByTokenResponseEntity.setErrorMsg("校验成功，业务功能未开通");
            // 随机字符串
            mobileBankGetCustMngByTokenResponseEntity.setNonceStr(mobileBankGetCustMngByTokenRequestEntity.getNonceStr());
            logger.info(mobileBankGetCustMngByTokenResponseEntity.getErrorMsg());
            super.responseCommitSuccess(resp, request, mobileBankGetCustMngByTokenResponseEntity.getMobileBankGetCustMngByTokenResponseEntityMap());
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000001);
        }
    }

    /**
     * @Token是否过期(扫码加微和多平台绑卡等场景复用)
     * @param request
     * @param resp
     */
    @RequestMapping(value = "/tokenIsExpire/", method = RequestMethod.POST)
    public void tokenIsExpire(HttpServletRequest request, HttpServletResponse resp) {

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
            TokenIsExpireRequestEntity tokenIsExpireRequestEntity = TokenIsExpireRequestEntity.getTokenIsExpireRequestEntity(appCustAppletConfig.getAppKey(), reqMap);

            // 应答报文
            TokenIsExpireResponseEntity tokenIsExpireResponseEntity = new TokenIsExpireResponseEntity();

            // 校验请求重复
            if (cacheInterface.checkToken(tokenIsExpireRequestEntity.getNonceStr())) {
                logger.info(MessageConst.RETURN_MSG_0000000003);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000003);
                return;
            }

            // 请求报文是否合法校验
            if (!appCustAppletConfig.getMchntNo().equals(tokenIsExpireRequestEntity.getMchntNo())) {
                logger.info(MessageConst.RETURN_MSG_1000000023);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_1000000023);
                return;
            }

            // 请求报文非空字段校验
            if (!tokenIsExpireRequestEntity.checkIsEmpty()) {
                logger.info(tokenIsExpireRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000006, tokenIsExpireResponseEntity.getTokenIsExpireResponseEntityMap());
                return;
            }

            // 摘要
            if (!tokenIsExpireRequestEntity.checkDigest()) {
                logger.info(MessageConst.RETURN_MSG_0000000008);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000008, tokenIsExpireResponseEntity.getTokenIsExpireResponseEntityMap());
                return;
            }

            // 规定最大长度的字段
            if (!tokenIsExpireRequestEntity.checkOverBit()) {
                logger.info(tokenIsExpireRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000009, tokenIsExpireResponseEntity.getTokenIsExpireResponseEntityMap());
                return;
            }

            tokenIsExpireResponseEntity.setErrorCode(MessageConst.RETURN_CODE_0);
            tokenIsExpireResponseEntity.setErrorMsg("校验成功，业务功能未开通");
            // 随机字符串
            tokenIsExpireResponseEntity.setNonceStr(tokenIsExpireRequestEntity.getNonceStr());
            logger.info(tokenIsExpireResponseEntity.getErrorMsg());
            super.responseCommitSuccess(resp, request, tokenIsExpireResponseEntity.getTokenIsExpireResponseEntityMap());
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000001);
        }
    }

    /**
     * @调查问卷登记
     * @param request
     * @param resp
     */
    @RequestMapping(value = "/questionRegister/", method = RequestMethod.POST)
    public void questionRegister(HttpServletRequest request, HttpServletResponse resp) {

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
            QuestionRegisterRequestEntity questionRegisterRequestEntity = QuestionRegisterRequestEntity.getQuestionRegisterRequestEntity(appCustAppletConfig.getAppKey(), reqMap);

            // 应答报文
            QuestionRegisterResponseEntity questionRegisterResponseEntity = new QuestionRegisterResponseEntity();

            // 校验请求重复
            if (cacheInterface.checkToken(questionRegisterRequestEntity.getNonceStr())) {
                logger.info(MessageConst.RETURN_MSG_0000000003);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000003);
                return;
            }

            // 请求报文是否合法校验
            if (!appCustAppletConfig.getMchntNo().equals(questionRegisterRequestEntity.getMchntNo())) {
                logger.info(MessageConst.RETURN_MSG_1000000023);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_1000000023);
                return;
            }

            // 请求报文非空字段校验
            if (!questionRegisterRequestEntity.checkIsEmpty()) {
                logger.info(questionRegisterRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000006, questionRegisterResponseEntity.getQuestionRegisterResponseEntityMap());
                return;
            }

            // 摘要
            if (!questionRegisterRequestEntity.checkDigest()) {
                logger.info(MessageConst.RETURN_MSG_0000000008);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000008, questionRegisterResponseEntity.getQuestionRegisterResponseEntityMap());
                return;
            }

            // 规定最大长度的字段
            if (!questionRegisterRequestEntity.checkOverBit()) {
                logger.info(questionRegisterRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000009, questionRegisterResponseEntity.getQuestionRegisterResponseEntityMap());
                return;
            }

            questionRegisterResponseEntity.setErrorCode(MessageConst.RETURN_CODE_0);
            questionRegisterResponseEntity.setErrorMsg("校验成功，业务功能未开通");
            // 随机字符串
            questionRegisterResponseEntity.setNonceStr(questionRegisterRequestEntity.getNonceStr());
            logger.info(questionRegisterResponseEntity.getErrorMsg());
            super.responseCommitSuccess(resp, request, questionRegisterResponseEntity.getQuestionRegisterResponseEntityMap());
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000001);
        }
    }

    /**
     * @调查问卷查询
     * @param request
     * @param resp
     */
    @RequestMapping(value = "/questionQuery/", method = RequestMethod.POST)
    public void questionQuery(HttpServletRequest request, HttpServletResponse resp) {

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
            QuestionQueryRequestEntity questionQueryRequestEntity = QuestionQueryRequestEntity.getQuestionQueryRequestEntity(appCustAppletConfig.getAppKey(), reqMap);

            // 应答报文
            QuestionQueryResponseEntity questionQueryResponseEntity = new QuestionQueryResponseEntity();

            // 校验请求重复
            if (cacheInterface.checkToken(questionQueryRequestEntity.getNonceStr())) {
                logger.info(MessageConst.RETURN_MSG_0000000003);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000003);
                return;
            }

            // 请求报文是否合法校验
            if (!appCustAppletConfig.getMchntNo().equals(questionQueryRequestEntity.getMchntNo())) {
                logger.info(MessageConst.RETURN_MSG_1000000023);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_1000000023);
                return;
            }

            // 请求报文非空字段校验
            if (!questionQueryRequestEntity.checkIsEmpty()) {
                logger.info(questionQueryRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000006, questionQueryResponseEntity.getQuestionQueryResponseEntityMap());
                return;
            }

            // 摘要
            if (!questionQueryRequestEntity.checkDigest()) {
                logger.info(MessageConst.RETURN_MSG_0000000008);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000008, questionQueryResponseEntity.getQuestionQueryResponseEntityMap());
                return;
            }

            // 规定最大长度的字段
            if (!questionQueryRequestEntity.checkOverBit()) {
                logger.info(questionQueryRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000009, questionQueryResponseEntity.getQuestionQueryResponseEntityMap());
                return;
            }

            questionQueryResponseEntity.setErrorCode(MessageConst.RETURN_CODE_0);
            questionQueryResponseEntity.setErrorMsg("校验成功，业务功能未开通");
            // 随机字符串
            questionQueryResponseEntity.setNonceStr(questionQueryRequestEntity.getNonceStr());
            logger.info(questionQueryResponseEntity.getErrorMsg());
            super.responseCommitSuccess(resp, request, questionQueryResponseEntity.getQuestionQueryResponseEntityMap());
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000001);
        }
    }

}
