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
import com.cn.lnrcc.mshop.entity.app.cust.applet.CallUserApplyRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.CallUserApplyResponseEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.CallApplyLiveUpRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.CallApplyLiveUpResponseEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.CallLiveUpTaskQueryRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.CallLiveUpTaskQueryResponseEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.CustJoinMeetingSuccessRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.CustJoinMeetingSuccessResponseEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.CustLeavingRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.CustLeavingResponseEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.CustCommentRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.CustCommentResponseEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.AspirationAffirmRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.AspirationAffirmResponseEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.ReturnLivePhotoRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.ReturnLivePhotoResponseEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.IdCardAffirmRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.IdCardAffirmResponseEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.BankCardOAffirmByOCRRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.BankCardOAffirmByOCRResponseEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.PasswordValidationRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.PasswordValidationResponseEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.PasswordResetValidationRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.PasswordResetValidationResponseEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.SendVerificationCodeRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.SendVerificationCodeResponseEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.MobileVerificationConfirmationRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.MobileVerificationConfirmationResponseEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.TransactionInformationConfirmationRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.TransactionInformationConfirmationResponseEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.SignatureInformationConfirmationRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.SignatureInformationConfirmationResponseEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.DateAffirmRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.DateAffirmResponseEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.DateAffirmByMobilePhoneRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.DateAffirmByMobilePhoneResponseEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.ClientAgreementAffirmRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.ClientAgreementAffirmResponseEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.AccnoAffirmRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.AccnoAffirmResponseEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.BusinessAffirmRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.BusinessAffirmResponseEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.UserMessageAffirmRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.UserMessageAffirmResponseEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.BranchAffirmRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.BranchAffirmResponseEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.BussinessLicenseConfirmRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.BussinessLicenseConfirmResponseEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.RemoteBankSessionInfoRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.RemoteBankSessionInfoResponseEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.EnterOutRoomCallbackRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.EnterOutRoomCallbackResponseEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.BussinessInfoDistBackRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.BussinessInfoDistBackResponseEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.BussinessNetworkInfoListRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.BussinessNetworkInfoListResponseEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.CustomerQueueCancelRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.CustomerQueueCancelResponseEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.GetServiceListQueryRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.GetServiceListQueryResponseEntity;

/**
 * @金信微金融客户小程序远程银行服务类
 * @author 包洪利
 */
@RestController
@RequestMapping(value = "/app/cust/applet")
public class MshopCustAppletRemoteBankServerController extends BaseMshopController {

	private final static Logger logger = LoggerFactory.getLogger(MshopCustAppletRemoteBankServerController.class);

	/** 金信微金融对接客户小程序模块参数配置类 */
	@Autowired
	private AppCustAppletConfig appCustAppletConfig;

	/** Redis缓存操作类 */
	@Reference(timeout = 120000)
	private CacheInterface cacheInterface;

    /**
     * @调用用户申请
     * @param request
     * @param resp
     */
    @RequestMapping(value = "/callUserApply/", method = RequestMethod.POST)
    public void callUserApply(HttpServletRequest request, HttpServletResponse resp) {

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
            CallUserApplyRequestEntity callUserApplyRequestEntity = CallUserApplyRequestEntity.getCallUserApplyRequestEntity(appCustAppletConfig.getAppKey(), reqMap);

            // 应答报文
            CallUserApplyResponseEntity callUserApplyResponseEntity = new CallUserApplyResponseEntity();

            // 校验请求重复
            if (cacheInterface.checkToken(callUserApplyRequestEntity.getNonceStr())) {
                logger.info(MessageConst.RETURN_MSG_0000000003);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000003);
                return;
            }

            // 请求报文是否合法校验
            if (!appCustAppletConfig.getMchntNo().equals(callUserApplyRequestEntity.getMchntNo())) {
                logger.info(MessageConst.RETURN_MSG_1000000023);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_1000000023);
                return;
            }

            // 请求报文非空字段校验
            if (!callUserApplyRequestEntity.checkIsEmpty()) {
                logger.info(callUserApplyRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000006, callUserApplyResponseEntity.getCallUserApplyResponseEntityMap());
                return;
            }

            // 摘要
            if (!callUserApplyRequestEntity.checkDigest()) {
                logger.info(MessageConst.RETURN_MSG_0000000008);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000008, callUserApplyResponseEntity.getCallUserApplyResponseEntityMap());
                return;
            }

            // 规定最大长度的字段
            if (!callUserApplyRequestEntity.checkOverBit()) {
                logger.info(callUserApplyRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000009, callUserApplyResponseEntity.getCallUserApplyResponseEntityMap());
                return;
            }

            callUserApplyResponseEntity.setErrorCode(MessageConst.RETURN_CODE_0);
            callUserApplyResponseEntity.setErrorMsg("校验成功，业务功能未开通");
            // 随机字符串
            callUserApplyResponseEntity.setNonceStr(callUserApplyRequestEntity.getNonceStr());
            logger.info(callUserApplyResponseEntity.getErrorMsg());
            super.responseCommitSuccess(resp, request, callUserApplyResponseEntity.getCallUserApplyResponseEntityMap());
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000001);
        }
    }

    /**
     * @调用申请排队
     * @param request
     * @param resp
     */
    @RequestMapping(value = "/callApplyLiveUp/", method = RequestMethod.POST)
    public void callApplyLiveUp(HttpServletRequest request, HttpServletResponse resp) {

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
            CallApplyLiveUpRequestEntity callApplyLiveUpRequestEntity = CallApplyLiveUpRequestEntity.getCallApplyLiveUpRequestEntity(appCustAppletConfig.getAppKey(), reqMap);

            // 应答报文
            CallApplyLiveUpResponseEntity callApplyLiveUpResponseEntity = new CallApplyLiveUpResponseEntity();

            // 校验请求重复
            if (cacheInterface.checkToken(callApplyLiveUpRequestEntity.getNonceStr())) {
                logger.info(MessageConst.RETURN_MSG_0000000003);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000003);
                return;
            }

            // 请求报文是否合法校验
            if (!appCustAppletConfig.getMchntNo().equals(callApplyLiveUpRequestEntity.getMchntNo())) {
                logger.info(MessageConst.RETURN_MSG_1000000023);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_1000000023);
                return;
            }

            // 请求报文非空字段校验
            if (!callApplyLiveUpRequestEntity.checkIsEmpty()) {
                logger.info(callApplyLiveUpRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000006, callApplyLiveUpResponseEntity.getCallApplyLiveUpResponseEntityMap());
                return;
            }

            // 摘要
            if (!callApplyLiveUpRequestEntity.checkDigest()) {
                logger.info(MessageConst.RETURN_MSG_0000000008);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000008, callApplyLiveUpResponseEntity.getCallApplyLiveUpResponseEntityMap());
                return;
            }

            // 规定最大长度的字段
            if (!callApplyLiveUpRequestEntity.checkOverBit()) {
                logger.info(callApplyLiveUpRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000009, callApplyLiveUpResponseEntity.getCallApplyLiveUpResponseEntityMap());
                return;
            }

            callApplyLiveUpResponseEntity.setErrorCode(MessageConst.RETURN_CODE_0);
            callApplyLiveUpResponseEntity.setErrorMsg("校验成功，业务功能未开通");
            // 随机字符串
            callApplyLiveUpResponseEntity.setNonceStr(callApplyLiveUpRequestEntity.getNonceStr());
            logger.info(callApplyLiveUpResponseEntity.getErrorMsg());
            super.responseCommitSuccess(resp, request, callApplyLiveUpResponseEntity.getCallApplyLiveUpResponseEntityMap());
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000001);
        }
    }

    /**
     * @调用排队任务查询
     * @param request
     * @param resp
     */
    @RequestMapping(value = "/callLiveUpTaskQuery/", method = RequestMethod.POST)
    public void callLiveUpTaskQuery(HttpServletRequest request, HttpServletResponse resp) {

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
            CallLiveUpTaskQueryRequestEntity callLiveUpTaskQueryRequestEntity = CallLiveUpTaskQueryRequestEntity.getCallLiveUpTaskQueryRequestEntity(appCustAppletConfig.getAppKey(), reqMap);

            // 应答报文
            CallLiveUpTaskQueryResponseEntity callLiveUpTaskQueryResponseEntity = new CallLiveUpTaskQueryResponseEntity();

            // 校验请求重复
            if (cacheInterface.checkToken(callLiveUpTaskQueryRequestEntity.getNonceStr())) {
                logger.info(MessageConst.RETURN_MSG_0000000003);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000003);
                return;
            }

            // 请求报文是否合法校验
            if (!appCustAppletConfig.getMchntNo().equals(callLiveUpTaskQueryRequestEntity.getMchntNo())) {
                logger.info(MessageConst.RETURN_MSG_1000000023);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_1000000023);
                return;
            }

            // 请求报文非空字段校验
            if (!callLiveUpTaskQueryRequestEntity.checkIsEmpty()) {
                logger.info(callLiveUpTaskQueryRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000006, callLiveUpTaskQueryResponseEntity.getCallLiveUpTaskQueryResponseEntityMap());
                return;
            }

            // 摘要
            if (!callLiveUpTaskQueryRequestEntity.checkDigest()) {
                logger.info(MessageConst.RETURN_MSG_0000000008);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000008, callLiveUpTaskQueryResponseEntity.getCallLiveUpTaskQueryResponseEntityMap());
                return;
            }

            // 规定最大长度的字段
            if (!callLiveUpTaskQueryRequestEntity.checkOverBit()) {
                logger.info(callLiveUpTaskQueryRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000009, callLiveUpTaskQueryResponseEntity.getCallLiveUpTaskQueryResponseEntityMap());
                return;
            }

            callLiveUpTaskQueryResponseEntity.setErrorCode(MessageConst.RETURN_CODE_0);
            callLiveUpTaskQueryResponseEntity.setErrorMsg("校验成功，业务功能未开通");
            // 随机字符串
            callLiveUpTaskQueryResponseEntity.setNonceStr(callLiveUpTaskQueryRequestEntity.getNonceStr());
            logger.info(callLiveUpTaskQueryResponseEntity.getErrorMsg());
            super.responseCommitSuccess(resp, request, callLiveUpTaskQueryResponseEntity.getCallLiveUpTaskQueryResponseEntityMap());
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000001);
        }
    }

    /**
     * @客户加入会议成功
     * @param request
     * @param resp
     */
    @RequestMapping(value = "/custJoinMeetingSuccess/", method = RequestMethod.POST)
    public void custJoinMeetingSuccess(HttpServletRequest request, HttpServletResponse resp) {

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
            CustJoinMeetingSuccessRequestEntity custJoinMeetingSuccessRequestEntity = CustJoinMeetingSuccessRequestEntity.getCustJoinMeetingSuccessRequestEntity(appCustAppletConfig.getAppKey(), reqMap);

            // 应答报文
            CustJoinMeetingSuccessResponseEntity custJoinMeetingSuccessResponseEntity = new CustJoinMeetingSuccessResponseEntity();

            // 校验请求重复
            if (cacheInterface.checkToken(custJoinMeetingSuccessRequestEntity.getNonceStr())) {
                logger.info(MessageConst.RETURN_MSG_0000000003);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000003);
                return;
            }

            // 请求报文是否合法校验
            if (!appCustAppletConfig.getMchntNo().equals(custJoinMeetingSuccessRequestEntity.getMchntNo())) {
                logger.info(MessageConst.RETURN_MSG_1000000023);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_1000000023);
                return;
            }

            // 请求报文非空字段校验
            if (!custJoinMeetingSuccessRequestEntity.checkIsEmpty()) {
                logger.info(custJoinMeetingSuccessRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000006, custJoinMeetingSuccessResponseEntity.getCustJoinMeetingSuccessResponseEntityMap());
                return;
            }

            // 摘要
            if (!custJoinMeetingSuccessRequestEntity.checkDigest()) {
                logger.info(MessageConst.RETURN_MSG_0000000008);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000008, custJoinMeetingSuccessResponseEntity.getCustJoinMeetingSuccessResponseEntityMap());
                return;
            }

            // 规定最大长度的字段
            if (!custJoinMeetingSuccessRequestEntity.checkOverBit()) {
                logger.info(custJoinMeetingSuccessRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000009, custJoinMeetingSuccessResponseEntity.getCustJoinMeetingSuccessResponseEntityMap());
                return;
            }

            custJoinMeetingSuccessResponseEntity.setErrorCode(MessageConst.RETURN_CODE_0);
            custJoinMeetingSuccessResponseEntity.setErrorMsg("校验成功，业务功能未开通");
            // 随机字符串
            custJoinMeetingSuccessResponseEntity.setNonceStr(custJoinMeetingSuccessRequestEntity.getNonceStr());
            logger.info(custJoinMeetingSuccessResponseEntity.getErrorMsg());
            super.responseCommitSuccess(resp, request, custJoinMeetingSuccessResponseEntity.getCustJoinMeetingSuccessResponseEntityMap());
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000001);
        }
    }

    /**
     * @客户离开
     * @param request
     * @param resp
     */
    @RequestMapping(value = "/custLeaving/", method = RequestMethod.POST)
    public void custLeaving(HttpServletRequest request, HttpServletResponse resp) {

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
            CustLeavingRequestEntity custLeavingRequestEntity = CustLeavingRequestEntity.getCustLeavingRequestEntity(appCustAppletConfig.getAppKey(), reqMap);

            // 应答报文
            CustLeavingResponseEntity custLeavingResponseEntity = new CustLeavingResponseEntity();

            // 校验请求重复
            if (cacheInterface.checkToken(custLeavingRequestEntity.getNonceStr())) {
                logger.info(MessageConst.RETURN_MSG_0000000003);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000003);
                return;
            }

            // 请求报文是否合法校验
            if (!appCustAppletConfig.getMchntNo().equals(custLeavingRequestEntity.getMchntNo())) {
                logger.info(MessageConst.RETURN_MSG_1000000023);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_1000000023);
                return;
            }

            // 请求报文非空字段校验
            if (!custLeavingRequestEntity.checkIsEmpty()) {
                logger.info(custLeavingRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000006, custLeavingResponseEntity.getCustLeavingResponseEntityMap());
                return;
            }

            // 摘要
            if (!custLeavingRequestEntity.checkDigest()) {
                logger.info(MessageConst.RETURN_MSG_0000000008);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000008, custLeavingResponseEntity.getCustLeavingResponseEntityMap());
                return;
            }

            // 规定最大长度的字段
            if (!custLeavingRequestEntity.checkOverBit()) {
                logger.info(custLeavingRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000009, custLeavingResponseEntity.getCustLeavingResponseEntityMap());
                return;
            }

            custLeavingResponseEntity.setErrorCode(MessageConst.RETURN_CODE_0);
            custLeavingResponseEntity.setErrorMsg("校验成功，业务功能未开通");
            // 随机字符串
            custLeavingResponseEntity.setNonceStr(custLeavingRequestEntity.getNonceStr());
            logger.info(custLeavingResponseEntity.getErrorMsg());
            super.responseCommitSuccess(resp, request, custLeavingResponseEntity.getCustLeavingResponseEntityMap());
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000001);
        }
    }

    /**
     * @客户评价
     * @param request
     * @param resp
     */
    @RequestMapping(value = "/custComment/", method = RequestMethod.POST)
    public void custComment(HttpServletRequest request, HttpServletResponse resp) {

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
            CustCommentRequestEntity custCommentRequestEntity = CustCommentRequestEntity.getCustCommentRequestEntity(appCustAppletConfig.getAppKey(), reqMap);

            // 应答报文
            CustCommentResponseEntity custCommentResponseEntity = new CustCommentResponseEntity();

            // 校验请求重复
            if (cacheInterface.checkToken(custCommentRequestEntity.getNonceStr())) {
                logger.info(MessageConst.RETURN_MSG_0000000003);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000003);
                return;
            }

            // 请求报文是否合法校验
            if (!appCustAppletConfig.getMchntNo().equals(custCommentRequestEntity.getMchntNo())) {
                logger.info(MessageConst.RETURN_MSG_1000000023);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_1000000023);
                return;
            }

            // 请求报文非空字段校验
            if (!custCommentRequestEntity.checkIsEmpty()) {
                logger.info(custCommentRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000006, custCommentResponseEntity.getCustCommentResponseEntityMap());
                return;
            }

            // 摘要
            if (!custCommentRequestEntity.checkDigest()) {
                logger.info(MessageConst.RETURN_MSG_0000000008);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000008, custCommentResponseEntity.getCustCommentResponseEntityMap());
                return;
            }

            // 规定最大长度的字段
            if (!custCommentRequestEntity.checkOverBit()) {
                logger.info(custCommentRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000009, custCommentResponseEntity.getCustCommentResponseEntityMap());
                return;
            }

            custCommentResponseEntity.setErrorCode(MessageConst.RETURN_CODE_0);
            custCommentResponseEntity.setErrorMsg("校验成功，业务功能未开通");
            // 随机字符串
            custCommentResponseEntity.setNonceStr(custCommentRequestEntity.getNonceStr());
            logger.info(custCommentResponseEntity.getErrorMsg());
            super.responseCommitSuccess(resp, request, custCommentResponseEntity.getCustCommentResponseEntityMap());
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000001);
        }
    }

    /**
     * @意愿核实确认
     * @param request
     * @param resp
     */
    @RequestMapping(value = "/aspirationAffirm/", method = RequestMethod.POST)
    public void aspirationAffirm(HttpServletRequest request, HttpServletResponse resp) {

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
            AspirationAffirmRequestEntity aspirationAffirmRequestEntity = AspirationAffirmRequestEntity.getAspirationAffirmRequestEntity(appCustAppletConfig.getAppKey(), reqMap);

            // 应答报文
            AspirationAffirmResponseEntity aspirationAffirmResponseEntity = new AspirationAffirmResponseEntity();

            // 校验请求重复
            if (cacheInterface.checkToken(aspirationAffirmRequestEntity.getNonceStr())) {
                logger.info(MessageConst.RETURN_MSG_0000000003);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000003);
                return;
            }

            // 请求报文是否合法校验
            if (!appCustAppletConfig.getMchntNo().equals(aspirationAffirmRequestEntity.getMchntNo())) {
                logger.info(MessageConst.RETURN_MSG_1000000023);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_1000000023);
                return;
            }

            // 请求报文非空字段校验
            if (!aspirationAffirmRequestEntity.checkIsEmpty()) {
                logger.info(aspirationAffirmRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000006, aspirationAffirmResponseEntity.getAspirationAffirmResponseEntityMap());
                return;
            }

            // 摘要
            if (!aspirationAffirmRequestEntity.checkDigest()) {
                logger.info(MessageConst.RETURN_MSG_0000000008);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000008, aspirationAffirmResponseEntity.getAspirationAffirmResponseEntityMap());
                return;
            }

            // 规定最大长度的字段
            if (!aspirationAffirmRequestEntity.checkOverBit()) {
                logger.info(aspirationAffirmRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000009, aspirationAffirmResponseEntity.getAspirationAffirmResponseEntityMap());
                return;
            }

            aspirationAffirmResponseEntity.setErrorCode(MessageConst.RETURN_CODE_0);
            aspirationAffirmResponseEntity.setErrorMsg("校验成功，业务功能未开通");
            // 随机字符串
            aspirationAffirmResponseEntity.setNonceStr(aspirationAffirmRequestEntity.getNonceStr());
            logger.info(aspirationAffirmResponseEntity.getErrorMsg());
            super.responseCommitSuccess(resp, request, aspirationAffirmResponseEntity.getAspirationAffirmResponseEntityMap());
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000001);
        }
    }

    /**
     * @返回截取现场照片的结果
     * @param request
     * @param resp
     */
    @RequestMapping(value = "/returnLivePhoto/", method = RequestMethod.POST)
    public void returnLivePhoto(HttpServletRequest request, HttpServletResponse resp) {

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
            ReturnLivePhotoRequestEntity returnLivePhotoRequestEntity = ReturnLivePhotoRequestEntity.getReturnLivePhotoRequestEntity(appCustAppletConfig.getAppKey(), reqMap);

            // 应答报文
            ReturnLivePhotoResponseEntity returnLivePhotoResponseEntity = new ReturnLivePhotoResponseEntity();

            // 校验请求重复
            if (cacheInterface.checkToken(returnLivePhotoRequestEntity.getNonceStr())) {
                logger.info(MessageConst.RETURN_MSG_0000000003);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000003);
                return;
            }

            // 请求报文是否合法校验
            if (!appCustAppletConfig.getMchntNo().equals(returnLivePhotoRequestEntity.getMchntNo())) {
                logger.info(MessageConst.RETURN_MSG_1000000023);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_1000000023);
                return;
            }

            // 请求报文非空字段校验
            if (!returnLivePhotoRequestEntity.checkIsEmpty()) {
                logger.info(returnLivePhotoRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000006, returnLivePhotoResponseEntity.getReturnLivePhotoResponseEntityMap());
                return;
            }

            // 摘要
            if (!returnLivePhotoRequestEntity.checkDigest()) {
                logger.info(MessageConst.RETURN_MSG_0000000008);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000008, returnLivePhotoResponseEntity.getReturnLivePhotoResponseEntityMap());
                return;
            }

            // 规定最大长度的字段
            if (!returnLivePhotoRequestEntity.checkOverBit()) {
                logger.info(returnLivePhotoRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000009, returnLivePhotoResponseEntity.getReturnLivePhotoResponseEntityMap());
                return;
            }

            returnLivePhotoResponseEntity.setErrorCode(MessageConst.RETURN_CODE_0);
            returnLivePhotoResponseEntity.setErrorMsg("校验成功，业务功能未开通");
            // 随机字符串
            returnLivePhotoResponseEntity.setNonceStr(returnLivePhotoRequestEntity.getNonceStr());
            logger.info(returnLivePhotoResponseEntity.getErrorMsg());
            super.responseCommitSuccess(resp, request, returnLivePhotoResponseEntity.getReturnLivePhotoResponseEntityMap());
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000001);
        }
    }

    /**
     * @身份证确认
     * @param request
     * @param resp
     */
    @RequestMapping(value = "/idCardAffirm/", method = RequestMethod.POST)
    public void idCardAffirm(HttpServletRequest request, HttpServletResponse resp) {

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
            IdCardAffirmRequestEntity idCardAffirmRequestEntity = IdCardAffirmRequestEntity.getIdCardAffirmRequestEntity(appCustAppletConfig.getAppKey(), reqMap);

            // 应答报文
            IdCardAffirmResponseEntity idCardAffirmResponseEntity = new IdCardAffirmResponseEntity();

            // 校验请求重复
            if (cacheInterface.checkToken(idCardAffirmRequestEntity.getNonceStr())) {
                logger.info(MessageConst.RETURN_MSG_0000000003);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000003);
                return;
            }

            // 请求报文是否合法校验
            if (!appCustAppletConfig.getMchntNo().equals(idCardAffirmRequestEntity.getMchntNo())) {
                logger.info(MessageConst.RETURN_MSG_1000000023);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_1000000023);
                return;
            }

            // 请求报文非空字段校验
            if (!idCardAffirmRequestEntity.checkIsEmpty()) {
                logger.info(idCardAffirmRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000006, idCardAffirmResponseEntity.getIdCardAffirmResponseEntityMap());
                return;
            }

            // 摘要
            if (!idCardAffirmRequestEntity.checkDigest()) {
                logger.info(MessageConst.RETURN_MSG_0000000008);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000008, idCardAffirmResponseEntity.getIdCardAffirmResponseEntityMap());
                return;
            }

            // 规定最大长度的字段
            if (!idCardAffirmRequestEntity.checkOverBit()) {
                logger.info(idCardAffirmRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000009, idCardAffirmResponseEntity.getIdCardAffirmResponseEntityMap());
                return;
            }

            idCardAffirmResponseEntity.setErrorCode(MessageConst.RETURN_CODE_0);
            idCardAffirmResponseEntity.setErrorMsg("校验成功，业务功能未开通");
            // 随机字符串
            idCardAffirmResponseEntity.setNonceStr(idCardAffirmRequestEntity.getNonceStr());
            logger.info(idCardAffirmResponseEntity.getErrorMsg());
            super.responseCommitSuccess(resp, request, idCardAffirmResponseEntity.getIdCardAffirmResponseEntityMap());
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000001);
        }
    }

    /**
     * @银行卡OCR识别信息确认
     * @param request
     * @param resp
     */
    @RequestMapping(value = "/bankCardOAffirmByOCR/", method = RequestMethod.POST)
    public void bankCardOAffirmByOCR(HttpServletRequest request, HttpServletResponse resp) {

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
            BankCardOAffirmByOCRRequestEntity bankCardOAffirmByOCRRequestEntity = BankCardOAffirmByOCRRequestEntity.getBankCardOAffirmByOCRRequestEntity(appCustAppletConfig.getAppKey(), reqMap);

            // 应答报文
            BankCardOAffirmByOCRResponseEntity bankCardOAffirmByOCRResponseEntity = new BankCardOAffirmByOCRResponseEntity();

            // 校验请求重复
            if (cacheInterface.checkToken(bankCardOAffirmByOCRRequestEntity.getNonceStr())) {
                logger.info(MessageConst.RETURN_MSG_0000000003);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000003);
                return;
            }

            // 请求报文是否合法校验
            if (!appCustAppletConfig.getMchntNo().equals(bankCardOAffirmByOCRRequestEntity.getMchntNo())) {
                logger.info(MessageConst.RETURN_MSG_1000000023);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_1000000023);
                return;
            }

            // 请求报文非空字段校验
            if (!bankCardOAffirmByOCRRequestEntity.checkIsEmpty()) {
                logger.info(bankCardOAffirmByOCRRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000006, bankCardOAffirmByOCRResponseEntity.getBankCardOAffirmByOCRResponseEntityMap());
                return;
            }

            // 摘要
            if (!bankCardOAffirmByOCRRequestEntity.checkDigest()) {
                logger.info(MessageConst.RETURN_MSG_0000000008);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000008, bankCardOAffirmByOCRResponseEntity.getBankCardOAffirmByOCRResponseEntityMap());
                return;
            }

            // 规定最大长度的字段
            if (!bankCardOAffirmByOCRRequestEntity.checkOverBit()) {
                logger.info(bankCardOAffirmByOCRRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000009, bankCardOAffirmByOCRResponseEntity.getBankCardOAffirmByOCRResponseEntityMap());
                return;
            }

            bankCardOAffirmByOCRResponseEntity.setErrorCode(MessageConst.RETURN_CODE_0);
            bankCardOAffirmByOCRResponseEntity.setErrorMsg("校验成功，业务功能未开通");
            // 随机字符串
            bankCardOAffirmByOCRResponseEntity.setNonceStr(bankCardOAffirmByOCRRequestEntity.getNonceStr());
            logger.info(bankCardOAffirmByOCRResponseEntity.getErrorMsg());
            super.responseCommitSuccess(resp, request, bankCardOAffirmByOCRResponseEntity.getBankCardOAffirmByOCRResponseEntityMap());
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000001);
        }
    }

    /**
     * @密码验证确认
     * @param request
     * @param resp
     */
    @RequestMapping(value = "/passwordValidation/", method = RequestMethod.POST)
    public void passwordValidation(HttpServletRequest request, HttpServletResponse resp) {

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
            PasswordValidationRequestEntity passwordValidationRequestEntity = PasswordValidationRequestEntity.getPasswordValidationRequestEntity(appCustAppletConfig.getAppKey(), reqMap);

            // 应答报文
            PasswordValidationResponseEntity passwordValidationResponseEntity = new PasswordValidationResponseEntity();

            // 校验请求重复
            if (cacheInterface.checkToken(passwordValidationRequestEntity.getNonceStr())) {
                logger.info(MessageConst.RETURN_MSG_0000000003);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000003);
                return;
            }

            // 请求报文是否合法校验
            if (!appCustAppletConfig.getMchntNo().equals(passwordValidationRequestEntity.getMchntNo())) {
                logger.info(MessageConst.RETURN_MSG_1000000023);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_1000000023);
                return;
            }

            // 请求报文非空字段校验
            if (!passwordValidationRequestEntity.checkIsEmpty()) {
                logger.info(passwordValidationRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000006, passwordValidationResponseEntity.getPasswordValidationResponseEntityMap());
                return;
            }

            // 摘要
            if (!passwordValidationRequestEntity.checkDigest()) {
                logger.info(MessageConst.RETURN_MSG_0000000008);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000008, passwordValidationResponseEntity.getPasswordValidationResponseEntityMap());
                return;
            }

            // 规定最大长度的字段
            if (!passwordValidationRequestEntity.checkOverBit()) {
                logger.info(passwordValidationRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000009, passwordValidationResponseEntity.getPasswordValidationResponseEntityMap());
                return;
            }

            passwordValidationResponseEntity.setErrorCode(MessageConst.RETURN_CODE_0);
            passwordValidationResponseEntity.setErrorMsg("校验成功，业务功能未开通");
            // 随机字符串
            passwordValidationResponseEntity.setNonceStr(passwordValidationRequestEntity.getNonceStr());
            logger.info(passwordValidationResponseEntity.getErrorMsg());
            super.responseCommitSuccess(resp, request, passwordValidationResponseEntity.getPasswordValidationResponseEntityMap());
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000001);
        }
    }

    /**
     * @密码重置确认
     * @param request
     * @param resp
     */
    @RequestMapping(value = "/passwordResetValidation/", method = RequestMethod.POST)
    public void passwordResetValidation(HttpServletRequest request, HttpServletResponse resp) {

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
            PasswordResetValidationRequestEntity passwordResetValidationRequestEntity = PasswordResetValidationRequestEntity.getPasswordResetValidationRequestEntity(appCustAppletConfig.getAppKey(), reqMap);

            // 应答报文
            PasswordResetValidationResponseEntity passwordResetValidationResponseEntity = new PasswordResetValidationResponseEntity();

            // 校验请求重复
            if (cacheInterface.checkToken(passwordResetValidationRequestEntity.getNonceStr())) {
                logger.info(MessageConst.RETURN_MSG_0000000003);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000003);
                return;
            }

            // 请求报文是否合法校验
            if (!appCustAppletConfig.getMchntNo().equals(passwordResetValidationRequestEntity.getMchntNo())) {
                logger.info(MessageConst.RETURN_MSG_1000000023);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_1000000023);
                return;
            }

            // 请求报文非空字段校验
            if (!passwordResetValidationRequestEntity.checkIsEmpty()) {
                logger.info(passwordResetValidationRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000006, passwordResetValidationResponseEntity.getPasswordResetValidationResponseEntityMap());
                return;
            }

            // 摘要
            if (!passwordResetValidationRequestEntity.checkDigest()) {
                logger.info(MessageConst.RETURN_MSG_0000000008);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000008, passwordResetValidationResponseEntity.getPasswordResetValidationResponseEntityMap());
                return;
            }

            // 规定最大长度的字段
            if (!passwordResetValidationRequestEntity.checkOverBit()) {
                logger.info(passwordResetValidationRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000009, passwordResetValidationResponseEntity.getPasswordResetValidationResponseEntityMap());
                return;
            }

            passwordResetValidationResponseEntity.setErrorCode(MessageConst.RETURN_CODE_0);
            passwordResetValidationResponseEntity.setErrorMsg("校验成功，业务功能未开通");
            // 随机字符串
            passwordResetValidationResponseEntity.setNonceStr(passwordResetValidationRequestEntity.getNonceStr());
            logger.info(passwordResetValidationResponseEntity.getErrorMsg());
            super.responseCommitSuccess(resp, request, passwordResetValidationResponseEntity.getPasswordResetValidationResponseEntityMap());
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000001);
        }
    }

    /**
     * @发送手机验证码请求
     * @param request
     * @param resp
     */
    @RequestMapping(value = "/sendVerificationCode/", method = RequestMethod.POST)
    public void sendVerificationCode(HttpServletRequest request, HttpServletResponse resp) {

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
            SendVerificationCodeRequestEntity sendVerificationCodeRequestEntity = SendVerificationCodeRequestEntity.getSendVerificationCodeRequestEntity(appCustAppletConfig.getAppKey(), reqMap);

            // 应答报文
            SendVerificationCodeResponseEntity sendVerificationCodeResponseEntity = new SendVerificationCodeResponseEntity();

            // 校验请求重复
            if (cacheInterface.checkToken(sendVerificationCodeRequestEntity.getNonceStr())) {
                logger.info(MessageConst.RETURN_MSG_0000000003);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000003);
                return;
            }

            // 请求报文是否合法校验
            if (!appCustAppletConfig.getMchntNo().equals(sendVerificationCodeRequestEntity.getMchntNo())) {
                logger.info(MessageConst.RETURN_MSG_1000000023);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_1000000023);
                return;
            }

            // 请求报文非空字段校验
            if (!sendVerificationCodeRequestEntity.checkIsEmpty()) {
                logger.info(sendVerificationCodeRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000006, sendVerificationCodeResponseEntity.getSendVerificationCodeResponseEntityMap());
                return;
            }

            // 摘要
            if (!sendVerificationCodeRequestEntity.checkDigest()) {
                logger.info(MessageConst.RETURN_MSG_0000000008);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000008, sendVerificationCodeResponseEntity.getSendVerificationCodeResponseEntityMap());
                return;
            }

            // 规定最大长度的字段
            if (!sendVerificationCodeRequestEntity.checkOverBit()) {
                logger.info(sendVerificationCodeRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000009, sendVerificationCodeResponseEntity.getSendVerificationCodeResponseEntityMap());
                return;
            }

            sendVerificationCodeResponseEntity.setErrorCode(MessageConst.RETURN_CODE_0);
            sendVerificationCodeResponseEntity.setErrorMsg("校验成功，业务功能未开通");
            // 随机字符串
            sendVerificationCodeResponseEntity.setNonceStr(sendVerificationCodeRequestEntity.getNonceStr());
            logger.info(sendVerificationCodeResponseEntity.getErrorMsg());
            super.responseCommitSuccess(resp, request, sendVerificationCodeResponseEntity.getSendVerificationCodeResponseEntityMap());
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000001);
        }
    }

    /**
     * @手机验证确认
     * @param request
     * @param resp
     */
    @RequestMapping(value = "/mobileVerificationConfirmation/", method = RequestMethod.POST)
    public void mobileVerificationConfirmation(HttpServletRequest request, HttpServletResponse resp) {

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
            MobileVerificationConfirmationRequestEntity mobileVerificationConfirmationRequestEntity = MobileVerificationConfirmationRequestEntity.getMobileVerificationConfirmationRequestEntity(appCustAppletConfig.getAppKey(), reqMap);

            // 应答报文
            MobileVerificationConfirmationResponseEntity mobileVerificationConfirmationResponseEntity = new MobileVerificationConfirmationResponseEntity();

            // 校验请求重复
            if (cacheInterface.checkToken(mobileVerificationConfirmationRequestEntity.getNonceStr())) {
                logger.info(MessageConst.RETURN_MSG_0000000003);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000003);
                return;
            }

            // 请求报文是否合法校验
            if (!appCustAppletConfig.getMchntNo().equals(mobileVerificationConfirmationRequestEntity.getMchntNo())) {
                logger.info(MessageConst.RETURN_MSG_1000000023);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_1000000023);
                return;
            }

            // 请求报文非空字段校验
            if (!mobileVerificationConfirmationRequestEntity.checkIsEmpty()) {
                logger.info(mobileVerificationConfirmationRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000006, mobileVerificationConfirmationResponseEntity.getMobileVerificationConfirmationResponseEntityMap());
                return;
            }

            // 摘要
            if (!mobileVerificationConfirmationRequestEntity.checkDigest()) {
                logger.info(MessageConst.RETURN_MSG_0000000008);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000008, mobileVerificationConfirmationResponseEntity.getMobileVerificationConfirmationResponseEntityMap());
                return;
            }

            // 规定最大长度的字段
            if (!mobileVerificationConfirmationRequestEntity.checkOverBit()) {
                logger.info(mobileVerificationConfirmationRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000009, mobileVerificationConfirmationResponseEntity.getMobileVerificationConfirmationResponseEntityMap());
                return;
            }

            mobileVerificationConfirmationResponseEntity.setErrorCode(MessageConst.RETURN_CODE_0);
            mobileVerificationConfirmationResponseEntity.setErrorMsg("校验成功，业务功能未开通");
            // 随机字符串
            mobileVerificationConfirmationResponseEntity.setNonceStr(mobileVerificationConfirmationRequestEntity.getNonceStr());
            logger.info(mobileVerificationConfirmationResponseEntity.getErrorMsg());
            super.responseCommitSuccess(resp, request, mobileVerificationConfirmationResponseEntity.getMobileVerificationConfirmationResponseEntityMap());
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000001);
        }
    }

    /**
     * @交易信息确认
     * @param request
     * @param resp
     */
    @RequestMapping(value = "/transactionInformationConfirmation/", method = RequestMethod.POST)
    public void transactionInformationConfirmation(HttpServletRequest request, HttpServletResponse resp) {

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
            TransactionInformationConfirmationRequestEntity transactionInformationConfirmationRequestEntity = TransactionInformationConfirmationRequestEntity.getTransactionInformationConfirmationRequestEntity(appCustAppletConfig.getAppKey(), reqMap);

            // 应答报文
            TransactionInformationConfirmationResponseEntity transactionInformationConfirmationResponseEntity = new TransactionInformationConfirmationResponseEntity();

            // 校验请求重复
            if (cacheInterface.checkToken(transactionInformationConfirmationRequestEntity.getNonceStr())) {
                logger.info(MessageConst.RETURN_MSG_0000000003);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000003);
                return;
            }

            // 请求报文是否合法校验
            if (!appCustAppletConfig.getMchntNo().equals(transactionInformationConfirmationRequestEntity.getMchntNo())) {
                logger.info(MessageConst.RETURN_MSG_1000000023);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_1000000023);
                return;
            }

            // 请求报文非空字段校验
            if (!transactionInformationConfirmationRequestEntity.checkIsEmpty()) {
                logger.info(transactionInformationConfirmationRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000006, transactionInformationConfirmationResponseEntity.getTransactionInformationConfirmationResponseEntityMap());
                return;
            }

            // 摘要
            if (!transactionInformationConfirmationRequestEntity.checkDigest()) {
                logger.info(MessageConst.RETURN_MSG_0000000008);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000008, transactionInformationConfirmationResponseEntity.getTransactionInformationConfirmationResponseEntityMap());
                return;
            }

            // 规定最大长度的字段
            if (!transactionInformationConfirmationRequestEntity.checkOverBit()) {
                logger.info(transactionInformationConfirmationRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000009, transactionInformationConfirmationResponseEntity.getTransactionInformationConfirmationResponseEntityMap());
                return;
            }

            transactionInformationConfirmationResponseEntity.setErrorCode(MessageConst.RETURN_CODE_0);
            transactionInformationConfirmationResponseEntity.setErrorMsg("校验成功，业务功能未开通");
            // 随机字符串
            transactionInformationConfirmationResponseEntity.setNonceStr(transactionInformationConfirmationRequestEntity.getNonceStr());
            logger.info(transactionInformationConfirmationResponseEntity.getErrorMsg());
            super.responseCommitSuccess(resp, request, transactionInformationConfirmationResponseEntity.getTransactionInformationConfirmationResponseEntityMap());
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000001);
        }
    }

    /**
     * @签名信息确认
     * @param request
     * @param resp
     */
    @RequestMapping(value = "/signatureInformationConfirmation/", method = RequestMethod.POST)
    public void signatureInformationConfirmation(HttpServletRequest request, HttpServletResponse resp) {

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
            SignatureInformationConfirmationRequestEntity signatureInformationConfirmationRequestEntity = SignatureInformationConfirmationRequestEntity.getSignatureInformationConfirmationRequestEntity(appCustAppletConfig.getAppKey(), reqMap);

            // 应答报文
            SignatureInformationConfirmationResponseEntity signatureInformationConfirmationResponseEntity = new SignatureInformationConfirmationResponseEntity();

            // 校验请求重复
            if (cacheInterface.checkToken(signatureInformationConfirmationRequestEntity.getNonceStr())) {
                logger.info(MessageConst.RETURN_MSG_0000000003);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000003);
                return;
            }

            // 请求报文是否合法校验
            if (!appCustAppletConfig.getMchntNo().equals(signatureInformationConfirmationRequestEntity.getMchntNo())) {
                logger.info(MessageConst.RETURN_MSG_1000000023);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_1000000023);
                return;
            }

            // 请求报文非空字段校验
            if (!signatureInformationConfirmationRequestEntity.checkIsEmpty()) {
                logger.info(signatureInformationConfirmationRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000006, signatureInformationConfirmationResponseEntity.getSignatureInformationConfirmationResponseEntityMap());
                return;
            }

            // 摘要
            if (!signatureInformationConfirmationRequestEntity.checkDigest()) {
                logger.info(MessageConst.RETURN_MSG_0000000008);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000008, signatureInformationConfirmationResponseEntity.getSignatureInformationConfirmationResponseEntityMap());
                return;
            }

            // 规定最大长度的字段
            if (!signatureInformationConfirmationRequestEntity.checkOverBit()) {
                logger.info(signatureInformationConfirmationRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000009, signatureInformationConfirmationResponseEntity.getSignatureInformationConfirmationResponseEntityMap());
                return;
            }

            signatureInformationConfirmationResponseEntity.setErrorCode(MessageConst.RETURN_CODE_0);
            signatureInformationConfirmationResponseEntity.setErrorMsg("校验成功，业务功能未开通");
            // 随机字符串
            signatureInformationConfirmationResponseEntity.setNonceStr(signatureInformationConfirmationRequestEntity.getNonceStr());
            logger.info(signatureInformationConfirmationResponseEntity.getErrorMsg());
            super.responseCommitSuccess(resp, request, signatureInformationConfirmationResponseEntity.getSignatureInformationConfirmationResponseEntityMap());
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000001);
        }
    }

    /**
     * @预约日期选择确认
     * @param request
     * @param resp
     */
    @RequestMapping(value = "/dateAffirm/", method = RequestMethod.POST)
    public void dateAffirm(HttpServletRequest request, HttpServletResponse resp) {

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
            DateAffirmRequestEntity dateAffirmRequestEntity = DateAffirmRequestEntity.getDateAffirmRequestEntity(appCustAppletConfig.getAppKey(), reqMap);

            // 应答报文
            DateAffirmResponseEntity dateAffirmResponseEntity = new DateAffirmResponseEntity();

            // 校验请求重复
            if (cacheInterface.checkToken(dateAffirmRequestEntity.getNonceStr())) {
                logger.info(MessageConst.RETURN_MSG_0000000003);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000003);
                return;
            }

            // 请求报文是否合法校验
            if (!appCustAppletConfig.getMchntNo().equals(dateAffirmRequestEntity.getMchntNo())) {
                logger.info(MessageConst.RETURN_MSG_1000000023);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_1000000023);
                return;
            }

            // 请求报文非空字段校验
            if (!dateAffirmRequestEntity.checkIsEmpty()) {
                logger.info(dateAffirmRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000006, dateAffirmResponseEntity.getDateAffirmResponseEntityMap());
                return;
            }

            // 摘要
            if (!dateAffirmRequestEntity.checkDigest()) {
                logger.info(MessageConst.RETURN_MSG_0000000008);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000008, dateAffirmResponseEntity.getDateAffirmResponseEntityMap());
                return;
            }

            // 规定最大长度的字段
            if (!dateAffirmRequestEntity.checkOverBit()) {
                logger.info(dateAffirmRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000009, dateAffirmResponseEntity.getDateAffirmResponseEntityMap());
                return;
            }

            dateAffirmResponseEntity.setErrorCode(MessageConst.RETURN_CODE_0);
            dateAffirmResponseEntity.setErrorMsg("校验成功，业务功能未开通");
            // 随机字符串
            dateAffirmResponseEntity.setNonceStr(dateAffirmRequestEntity.getNonceStr());
            logger.info(dateAffirmResponseEntity.getErrorMsg());
            super.responseCommitSuccess(resp, request, dateAffirmResponseEntity.getDateAffirmResponseEntityMap());
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000001);
        }
    }

    /**
     * @手机端选择时间段确认
     * @param request
     * @param resp
     */
    @RequestMapping(value = "/dateAffirmByMobilePhone/", method = RequestMethod.POST)
    public void dateAffirmByMobilePhone(HttpServletRequest request, HttpServletResponse resp) {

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
            DateAffirmByMobilePhoneRequestEntity dateAffirmByMobilePhoneRequestEntity = DateAffirmByMobilePhoneRequestEntity.getDateAffirmByMobilePhoneRequestEntity(appCustAppletConfig.getAppKey(), reqMap);

            // 应答报文
            DateAffirmByMobilePhoneResponseEntity dateAffirmByMobilePhoneResponseEntity = new DateAffirmByMobilePhoneResponseEntity();

            // 校验请求重复
            if (cacheInterface.checkToken(dateAffirmByMobilePhoneRequestEntity.getNonceStr())) {
                logger.info(MessageConst.RETURN_MSG_0000000003);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000003);
                return;
            }

            // 请求报文是否合法校验
            if (!appCustAppletConfig.getMchntNo().equals(dateAffirmByMobilePhoneRequestEntity.getMchntNo())) {
                logger.info(MessageConst.RETURN_MSG_1000000023);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_1000000023);
                return;
            }

            // 请求报文非空字段校验
            if (!dateAffirmByMobilePhoneRequestEntity.checkIsEmpty()) {
                logger.info(dateAffirmByMobilePhoneRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000006, dateAffirmByMobilePhoneResponseEntity.getDateAffirmByMobilePhoneResponseEntityMap());
                return;
            }

            // 摘要
            if (!dateAffirmByMobilePhoneRequestEntity.checkDigest()) {
                logger.info(MessageConst.RETURN_MSG_0000000008);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000008, dateAffirmByMobilePhoneResponseEntity.getDateAffirmByMobilePhoneResponseEntityMap());
                return;
            }

            // 规定最大长度的字段
            if (!dateAffirmByMobilePhoneRequestEntity.checkOverBit()) {
                logger.info(dateAffirmByMobilePhoneRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000009, dateAffirmByMobilePhoneResponseEntity.getDateAffirmByMobilePhoneResponseEntityMap());
                return;
            }

            dateAffirmByMobilePhoneResponseEntity.setErrorCode(MessageConst.RETURN_CODE_0);
            dateAffirmByMobilePhoneResponseEntity.setErrorMsg("校验成功，业务功能未开通");
            // 随机字符串
            dateAffirmByMobilePhoneResponseEntity.setNonceStr(dateAffirmByMobilePhoneRequestEntity.getNonceStr());
            logger.info(dateAffirmByMobilePhoneResponseEntity.getErrorMsg());
            super.responseCommitSuccess(resp, request, dateAffirmByMobilePhoneResponseEntity.getDateAffirmByMobilePhoneResponseEntityMap());
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000001);
        }
    }

    /**
     * @客户端确认协议
     * @param request
     * @param resp
     */
    @RequestMapping(value = "/clientAgreementAffirm/", method = RequestMethod.POST)
    public void clientAgreementAffirm(HttpServletRequest request, HttpServletResponse resp) {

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
            ClientAgreementAffirmRequestEntity clientAgreementAffirmRequestEntity = ClientAgreementAffirmRequestEntity.getClientAgreementAffirmRequestEntity(appCustAppletConfig.getAppKey(), reqMap);

            // 应答报文
            ClientAgreementAffirmResponseEntity clientAgreementAffirmResponseEntity = new ClientAgreementAffirmResponseEntity();

            // 校验请求重复
            if (cacheInterface.checkToken(clientAgreementAffirmRequestEntity.getNonceStr())) {
                logger.info(MessageConst.RETURN_MSG_0000000003);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000003);
                return;
            }

            // 请求报文是否合法校验
            if (!appCustAppletConfig.getMchntNo().equals(clientAgreementAffirmRequestEntity.getMchntNo())) {
                logger.info(MessageConst.RETURN_MSG_1000000023);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_1000000023);
                return;
            }

            // 请求报文非空字段校验
            if (!clientAgreementAffirmRequestEntity.checkIsEmpty()) {
                logger.info(clientAgreementAffirmRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000006, clientAgreementAffirmResponseEntity.getClientAgreementAffirmResponseEntityMap());
                return;
            }

            // 摘要
            if (!clientAgreementAffirmRequestEntity.checkDigest()) {
                logger.info(MessageConst.RETURN_MSG_0000000008);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000008, clientAgreementAffirmResponseEntity.getClientAgreementAffirmResponseEntityMap());
                return;
            }

            // 规定最大长度的字段
            if (!clientAgreementAffirmRequestEntity.checkOverBit()) {
                logger.info(clientAgreementAffirmRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000009, clientAgreementAffirmResponseEntity.getClientAgreementAffirmResponseEntityMap());
                return;
            }

            clientAgreementAffirmResponseEntity.setErrorCode(MessageConst.RETURN_CODE_0);
            clientAgreementAffirmResponseEntity.setErrorMsg("校验成功，业务功能未开通");
            // 随机字符串
            clientAgreementAffirmResponseEntity.setNonceStr(clientAgreementAffirmRequestEntity.getNonceStr());
            logger.info(clientAgreementAffirmResponseEntity.getErrorMsg());
            super.responseCommitSuccess(resp, request, clientAgreementAffirmResponseEntity.getClientAgreementAffirmResponseEntityMap());
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000001);
        }
    }

    /**
     * @账号信息确认
     * @param request
     * @param resp
     */
    @RequestMapping(value = "/accnoAffirm/", method = RequestMethod.POST)
    public void accnoAffirm(HttpServletRequest request, HttpServletResponse resp) {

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
            AccnoAffirmRequestEntity accnoAffirmRequestEntity = AccnoAffirmRequestEntity.getAccnoAffirmRequestEntity(appCustAppletConfig.getAppKey(), reqMap);

            // 应答报文
            AccnoAffirmResponseEntity accnoAffirmResponseEntity = new AccnoAffirmResponseEntity();

            // 校验请求重复
            if (cacheInterface.checkToken(accnoAffirmRequestEntity.getNonceStr())) {
                logger.info(MessageConst.RETURN_MSG_0000000003);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000003);
                return;
            }

            // 请求报文是否合法校验
            if (!appCustAppletConfig.getMchntNo().equals(accnoAffirmRequestEntity.getMchntNo())) {
                logger.info(MessageConst.RETURN_MSG_1000000023);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_1000000023);
                return;
            }

            // 请求报文非空字段校验
            if (!accnoAffirmRequestEntity.checkIsEmpty()) {
                logger.info(accnoAffirmRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000006, accnoAffirmResponseEntity.getAccnoAffirmResponseEntityMap());
                return;
            }

            // 摘要
            if (!accnoAffirmRequestEntity.checkDigest()) {
                logger.info(MessageConst.RETURN_MSG_0000000008);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000008, accnoAffirmResponseEntity.getAccnoAffirmResponseEntityMap());
                return;
            }

            // 规定最大长度的字段
            if (!accnoAffirmRequestEntity.checkOverBit()) {
                logger.info(accnoAffirmRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000009, accnoAffirmResponseEntity.getAccnoAffirmResponseEntityMap());
                return;
            }

            accnoAffirmResponseEntity.setErrorCode(MessageConst.RETURN_CODE_0);
            accnoAffirmResponseEntity.setErrorMsg("校验成功，业务功能未开通");
            // 随机字符串
            accnoAffirmResponseEntity.setNonceStr(accnoAffirmRequestEntity.getNonceStr());
            logger.info(accnoAffirmResponseEntity.getErrorMsg());
            super.responseCommitSuccess(resp, request, accnoAffirmResponseEntity.getAccnoAffirmResponseEntityMap());
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000001);
        }
    }

    /**
     * @业务信息选择确认
     * @param request
     * @param resp
     */
    @RequestMapping(value = "/businessAffirm/", method = RequestMethod.POST)
    public void businessAffirm(HttpServletRequest request, HttpServletResponse resp) {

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
            BusinessAffirmRequestEntity businessAffirmRequestEntity = BusinessAffirmRequestEntity.getBusinessAffirmRequestEntity(appCustAppletConfig.getAppKey(), reqMap);

            // 应答报文
            BusinessAffirmResponseEntity businessAffirmResponseEntity = new BusinessAffirmResponseEntity();

            // 校验请求重复
            if (cacheInterface.checkToken(businessAffirmRequestEntity.getNonceStr())) {
                logger.info(MessageConst.RETURN_MSG_0000000003);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000003);
                return;
            }

            // 请求报文是否合法校验
            if (!appCustAppletConfig.getMchntNo().equals(businessAffirmRequestEntity.getMchntNo())) {
                logger.info(MessageConst.RETURN_MSG_1000000023);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_1000000023);
                return;
            }

            // 请求报文非空字段校验
            if (!businessAffirmRequestEntity.checkIsEmpty()) {
                logger.info(businessAffirmRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000006, businessAffirmResponseEntity.getBusinessAffirmResponseEntityMap());
                return;
            }

            // 摘要
            if (!businessAffirmRequestEntity.checkDigest()) {
                logger.info(MessageConst.RETURN_MSG_0000000008);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000008, businessAffirmResponseEntity.getBusinessAffirmResponseEntityMap());
                return;
            }

            // 规定最大长度的字段
            if (!businessAffirmRequestEntity.checkOverBit()) {
                logger.info(businessAffirmRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000009, businessAffirmResponseEntity.getBusinessAffirmResponseEntityMap());
                return;
            }

            businessAffirmResponseEntity.setErrorCode(MessageConst.RETURN_CODE_0);
            businessAffirmResponseEntity.setErrorMsg("校验成功，业务功能未开通");
            // 随机字符串
            businessAffirmResponseEntity.setNonceStr(businessAffirmRequestEntity.getNonceStr());
            logger.info(businessAffirmResponseEntity.getErrorMsg());
            super.responseCommitSuccess(resp, request, businessAffirmResponseEntity.getBusinessAffirmResponseEntityMap());
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000001);
        }
    }

    /**
     * @用户输入信息确认
     * @param request
     * @param resp
     */
    @RequestMapping(value = "/userMessageAffirm/", method = RequestMethod.POST)
    public void userMessageAffirm(HttpServletRequest request, HttpServletResponse resp) {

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
            UserMessageAffirmRequestEntity userMessageAffirmRequestEntity = UserMessageAffirmRequestEntity.getUserMessageAffirmRequestEntity(appCustAppletConfig.getAppKey(), reqMap);

            // 应答报文
            UserMessageAffirmResponseEntity userMessageAffirmResponseEntity = new UserMessageAffirmResponseEntity();

            // 校验请求重复
            if (cacheInterface.checkToken(userMessageAffirmRequestEntity.getNonceStr())) {
                logger.info(MessageConst.RETURN_MSG_0000000003);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000003);
                return;
            }

            // 请求报文是否合法校验
            if (!appCustAppletConfig.getMchntNo().equals(userMessageAffirmRequestEntity.getMchntNo())) {
                logger.info(MessageConst.RETURN_MSG_1000000023);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_1000000023);
                return;
            }

            // 请求报文非空字段校验
            if (!userMessageAffirmRequestEntity.checkIsEmpty()) {
                logger.info(userMessageAffirmRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000006, userMessageAffirmResponseEntity.getUserMessageAffirmResponseEntityMap());
                return;
            }

            // 摘要
            if (!userMessageAffirmRequestEntity.checkDigest()) {
                logger.info(MessageConst.RETURN_MSG_0000000008);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000008, userMessageAffirmResponseEntity.getUserMessageAffirmResponseEntityMap());
                return;
            }

            // 规定最大长度的字段
            if (!userMessageAffirmRequestEntity.checkOverBit()) {
                logger.info(userMessageAffirmRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000009, userMessageAffirmResponseEntity.getUserMessageAffirmResponseEntityMap());
                return;
            }

            userMessageAffirmResponseEntity.setErrorCode(MessageConst.RETURN_CODE_0);
            userMessageAffirmResponseEntity.setErrorMsg("校验成功，业务功能未开通");
            // 随机字符串
            userMessageAffirmResponseEntity.setNonceStr(userMessageAffirmRequestEntity.getNonceStr());
            logger.info(userMessageAffirmResponseEntity.getErrorMsg());
            super.responseCommitSuccess(resp, request, userMessageAffirmResponseEntity.getUserMessageAffirmResponseEntityMap());
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000001);
        }
    }

    /**
     * @营业网点选择数据确认
     * @param request
     * @param resp
     */
    @RequestMapping(value = "/branchAffirm/", method = RequestMethod.POST)
    public void branchAffirm(HttpServletRequest request, HttpServletResponse resp) {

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
            BranchAffirmRequestEntity branchAffirmRequestEntity = BranchAffirmRequestEntity.getBranchAffirmRequestEntity(appCustAppletConfig.getAppKey(), reqMap);

            // 应答报文
            BranchAffirmResponseEntity branchAffirmResponseEntity = new BranchAffirmResponseEntity();

            // 校验请求重复
            if (cacheInterface.checkToken(branchAffirmRequestEntity.getNonceStr())) {
                logger.info(MessageConst.RETURN_MSG_0000000003);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000003);
                return;
            }

            // 请求报文是否合法校验
            if (!appCustAppletConfig.getMchntNo().equals(branchAffirmRequestEntity.getMchntNo())) {
                logger.info(MessageConst.RETURN_MSG_1000000023);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_1000000023);
                return;
            }

            // 请求报文非空字段校验
            if (!branchAffirmRequestEntity.checkIsEmpty()) {
                logger.info(branchAffirmRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000006, branchAffirmResponseEntity.getBranchAffirmResponseEntityMap());
                return;
            }

            // 摘要
            if (!branchAffirmRequestEntity.checkDigest()) {
                logger.info(MessageConst.RETURN_MSG_0000000008);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000008, branchAffirmResponseEntity.getBranchAffirmResponseEntityMap());
                return;
            }

            // 规定最大长度的字段
            if (!branchAffirmRequestEntity.checkOverBit()) {
                logger.info(branchAffirmRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000009, branchAffirmResponseEntity.getBranchAffirmResponseEntityMap());
                return;
            }

            branchAffirmResponseEntity.setErrorCode(MessageConst.RETURN_CODE_0);
            branchAffirmResponseEntity.setErrorMsg("校验成功，业务功能未开通");
            // 随机字符串
            branchAffirmResponseEntity.setNonceStr(branchAffirmRequestEntity.getNonceStr());
            logger.info(branchAffirmResponseEntity.getErrorMsg());
            super.responseCommitSuccess(resp, request, branchAffirmResponseEntity.getBranchAffirmResponseEntityMap());
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000001);
        }
    }

    /**
     * @营业执照信息确认
     * @param request
     * @param resp
     */
    @RequestMapping(value = "/bussinessLicenseConfirm/", method = RequestMethod.POST)
    public void bussinessLicenseConfirm(HttpServletRequest request, HttpServletResponse resp) {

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
            BussinessLicenseConfirmRequestEntity bussinessLicenseConfirmRequestEntity = BussinessLicenseConfirmRequestEntity.getBussinessLicenseConfirmRequestEntity(appCustAppletConfig.getAppKey(), reqMap);

            // 应答报文
            BussinessLicenseConfirmResponseEntity bussinessLicenseConfirmResponseEntity = new BussinessLicenseConfirmResponseEntity();

            // 校验请求重复
            if (cacheInterface.checkToken(bussinessLicenseConfirmRequestEntity.getNonceStr())) {
                logger.info(MessageConst.RETURN_MSG_0000000003);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000003);
                return;
            }

            // 请求报文是否合法校验
            if (!appCustAppletConfig.getMchntNo().equals(bussinessLicenseConfirmRequestEntity.getMchntNo())) {
                logger.info(MessageConst.RETURN_MSG_1000000023);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_1000000023);
                return;
            }

            // 请求报文非空字段校验
            if (!bussinessLicenseConfirmRequestEntity.checkIsEmpty()) {
                logger.info(bussinessLicenseConfirmRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000006, bussinessLicenseConfirmResponseEntity.getBussinessLicenseConfirmResponseEntityMap());
                return;
            }

            // 摘要
            if (!bussinessLicenseConfirmRequestEntity.checkDigest()) {
                logger.info(MessageConst.RETURN_MSG_0000000008);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000008, bussinessLicenseConfirmResponseEntity.getBussinessLicenseConfirmResponseEntityMap());
                return;
            }

            // 规定最大长度的字段
            if (!bussinessLicenseConfirmRequestEntity.checkOverBit()) {
                logger.info(bussinessLicenseConfirmRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000009, bussinessLicenseConfirmResponseEntity.getBussinessLicenseConfirmResponseEntityMap());
                return;
            }

            bussinessLicenseConfirmResponseEntity.setErrorCode(MessageConst.RETURN_CODE_0);
            bussinessLicenseConfirmResponseEntity.setErrorMsg("校验成功，业务功能未开通");
            // 随机字符串
            bussinessLicenseConfirmResponseEntity.setNonceStr(bussinessLicenseConfirmRequestEntity.getNonceStr());
            logger.info(bussinessLicenseConfirmResponseEntity.getErrorMsg());
            super.responseCommitSuccess(resp, request, bussinessLicenseConfirmResponseEntity.getBussinessLicenseConfirmResponseEntityMap());
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000001);
        }
    }

    /**
     * @远程银行会话信息
     * @param request
     * @param resp
     */
    @RequestMapping(value = "/remoteBankSessionInfo/", method = RequestMethod.POST)
    public void remoteBankSessionInfo(HttpServletRequest request, HttpServletResponse resp) {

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
            RemoteBankSessionInfoRequestEntity remoteBankSessionInfoRequestEntity = RemoteBankSessionInfoRequestEntity.getRemoteBankSessionInfoRequestEntity(appCustAppletConfig.getAppKey(), reqMap);

            // 应答报文
            RemoteBankSessionInfoResponseEntity remoteBankSessionInfoResponseEntity = new RemoteBankSessionInfoResponseEntity();

            // 校验请求重复
            if (cacheInterface.checkToken(remoteBankSessionInfoRequestEntity.getNonceStr())) {
                logger.info(MessageConst.RETURN_MSG_0000000003);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000003);
                return;
            }

            // 请求报文是否合法校验
            if (!appCustAppletConfig.getMchntNo().equals(remoteBankSessionInfoRequestEntity.getMchntNo())) {
                logger.info(MessageConst.RETURN_MSG_1000000023);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_1000000023);
                return;
            }

            // 请求报文非空字段校验
            if (!remoteBankSessionInfoRequestEntity.checkIsEmpty()) {
                logger.info(remoteBankSessionInfoRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000006, remoteBankSessionInfoResponseEntity.getRemoteBankSessionInfoResponseEntityMap());
                return;
            }

            // 摘要
            if (!remoteBankSessionInfoRequestEntity.checkDigest()) {
                logger.info(MessageConst.RETURN_MSG_0000000008);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000008, remoteBankSessionInfoResponseEntity.getRemoteBankSessionInfoResponseEntityMap());
                return;
            }

            // 规定最大长度的字段
            if (!remoteBankSessionInfoRequestEntity.checkOverBit()) {
                logger.info(remoteBankSessionInfoRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000009, remoteBankSessionInfoResponseEntity.getRemoteBankSessionInfoResponseEntityMap());
                return;
            }

            remoteBankSessionInfoResponseEntity.setErrorCode(MessageConst.RETURN_CODE_0);
            remoteBankSessionInfoResponseEntity.setErrorMsg("校验成功，业务功能未开通");
            // 随机字符串
            remoteBankSessionInfoResponseEntity.setNonceStr(remoteBankSessionInfoRequestEntity.getNonceStr());
            logger.info(remoteBankSessionInfoResponseEntity.getErrorMsg());
            super.responseCommitSuccess(resp, request, remoteBankSessionInfoResponseEntity.getRemoteBankSessionInfoResponseEntityMap());
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000001);
        }
    }

    /**
     * @进出房间回调
     * @param request
     * @param resp
     */
    @RequestMapping(value = "/enterOutRoomCallback/", method = RequestMethod.POST)
    public void enterOutRoomCallback(HttpServletRequest request, HttpServletResponse resp) {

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
            EnterOutRoomCallbackRequestEntity enterOutRoomCallbackRequestEntity = EnterOutRoomCallbackRequestEntity.getEnterOutRoomCallbackRequestEntity(appCustAppletConfig.getAppKey(), reqMap);

            // 应答报文
            EnterOutRoomCallbackResponseEntity enterOutRoomCallbackResponseEntity = new EnterOutRoomCallbackResponseEntity();

            // 校验请求重复
            if (cacheInterface.checkToken(enterOutRoomCallbackRequestEntity.getNonceStr())) {
                logger.info(MessageConst.RETURN_MSG_0000000003);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000003);
                return;
            }

            // 请求报文是否合法校验
            if (!appCustAppletConfig.getMchntNo().equals(enterOutRoomCallbackRequestEntity.getMchntNo())) {
                logger.info(MessageConst.RETURN_MSG_1000000023);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_1000000023);
                return;
            }

            // 请求报文非空字段校验
            if (!enterOutRoomCallbackRequestEntity.checkIsEmpty()) {
                logger.info(enterOutRoomCallbackRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000006, enterOutRoomCallbackResponseEntity.getEnterOutRoomCallbackResponseEntityMap());
                return;
            }

            // 摘要
            if (!enterOutRoomCallbackRequestEntity.checkDigest()) {
                logger.info(MessageConst.RETURN_MSG_0000000008);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000008, enterOutRoomCallbackResponseEntity.getEnterOutRoomCallbackResponseEntityMap());
                return;
            }

            // 规定最大长度的字段
            if (!enterOutRoomCallbackRequestEntity.checkOverBit()) {
                logger.info(enterOutRoomCallbackRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000009, enterOutRoomCallbackResponseEntity.getEnterOutRoomCallbackResponseEntityMap());
                return;
            }

            enterOutRoomCallbackResponseEntity.setErrorCode(MessageConst.RETURN_CODE_0);
            enterOutRoomCallbackResponseEntity.setErrorMsg("校验成功，业务功能未开通");
            // 随机字符串
            enterOutRoomCallbackResponseEntity.setNonceStr(enterOutRoomCallbackRequestEntity.getNonceStr());
            logger.info(enterOutRoomCallbackResponseEntity.getErrorMsg());
            super.responseCommitSuccess(resp, request, enterOutRoomCallbackResponseEntity.getEnterOutRoomCallbackResponseEntityMap());
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000001);
        }
    }

    /**
     * @营业执照信息识别返显
     * @param request
     * @param resp
     */
    @RequestMapping(value = "/bussinessInfoDistBack/", method = RequestMethod.POST)
    public void bussinessInfoDistBack(HttpServletRequest request, HttpServletResponse resp) {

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
            BussinessInfoDistBackRequestEntity bussinessInfoDistBackRequestEntity = BussinessInfoDistBackRequestEntity.getBussinessInfoDistBackRequestEntity(appCustAppletConfig.getAppKey(), reqMap);

            // 应答报文
            BussinessInfoDistBackResponseEntity bussinessInfoDistBackResponseEntity = new BussinessInfoDistBackResponseEntity();

            // 校验请求重复
            if (cacheInterface.checkToken(bussinessInfoDistBackRequestEntity.getNonceStr())) {
                logger.info(MessageConst.RETURN_MSG_0000000003);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000003);
                return;
            }

            // 请求报文是否合法校验
            if (!appCustAppletConfig.getMchntNo().equals(bussinessInfoDistBackRequestEntity.getMchntNo())) {
                logger.info(MessageConst.RETURN_MSG_1000000023);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_1000000023);
                return;
            }

            // 请求报文非空字段校验
            if (!bussinessInfoDistBackRequestEntity.checkIsEmpty()) {
                logger.info(bussinessInfoDistBackRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000006, bussinessInfoDistBackResponseEntity.getBussinessInfoDistBackResponseEntityMap());
                return;
            }

            // 摘要
            if (!bussinessInfoDistBackRequestEntity.checkDigest()) {
                logger.info(MessageConst.RETURN_MSG_0000000008);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000008, bussinessInfoDistBackResponseEntity.getBussinessInfoDistBackResponseEntityMap());
                return;
            }

            // 规定最大长度的字段
            if (!bussinessInfoDistBackRequestEntity.checkOverBit()) {
                logger.info(bussinessInfoDistBackRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000009, bussinessInfoDistBackResponseEntity.getBussinessInfoDistBackResponseEntityMap());
                return;
            }

            bussinessInfoDistBackResponseEntity.setErrorCode(MessageConst.RETURN_CODE_0);
            bussinessInfoDistBackResponseEntity.setErrorMsg("校验成功，业务功能未开通");
            // 随机字符串
            bussinessInfoDistBackResponseEntity.setNonceStr(bussinessInfoDistBackRequestEntity.getNonceStr());
            logger.info(bussinessInfoDistBackResponseEntity.getErrorMsg());
            super.responseCommitSuccess(resp, request, bussinessInfoDistBackResponseEntity.getBussinessInfoDistBackResponseEntityMap());
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000001);
        }
    }

    /**
     * @营业网点信息列表
     * @param request
     * @param resp
     */
    @RequestMapping(value = "/bussinessNetworkInfoList/", method = RequestMethod.POST)
    public void bussinessNetworkInfoList(HttpServletRequest request, HttpServletResponse resp) {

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
            BussinessNetworkInfoListRequestEntity bussinessNetworkInfoListRequestEntity = BussinessNetworkInfoListRequestEntity.getBussinessNetworkInfoListRequestEntity(appCustAppletConfig.getAppKey(), reqMap);

            // 应答报文
            BussinessNetworkInfoListResponseEntity bussinessNetworkInfoListResponseEntity = new BussinessNetworkInfoListResponseEntity();

            // 校验请求重复
            if (cacheInterface.checkToken(bussinessNetworkInfoListRequestEntity.getNonceStr())) {
                logger.info(MessageConst.RETURN_MSG_0000000003);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000003);
                return;
            }

            // 请求报文是否合法校验
            if (!appCustAppletConfig.getMchntNo().equals(bussinessNetworkInfoListRequestEntity.getMchntNo())) {
                logger.info(MessageConst.RETURN_MSG_1000000023);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_1000000023);
                return;
            }

            // 请求报文非空字段校验
            if (!bussinessNetworkInfoListRequestEntity.checkIsEmpty()) {
                logger.info(bussinessNetworkInfoListRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000006, bussinessNetworkInfoListResponseEntity.getBussinessNetworkInfoListResponseEntityMap());
                return;
            }

            // 摘要
            if (!bussinessNetworkInfoListRequestEntity.checkDigest()) {
                logger.info(MessageConst.RETURN_MSG_0000000008);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000008, bussinessNetworkInfoListResponseEntity.getBussinessNetworkInfoListResponseEntityMap());
                return;
            }

            // 规定最大长度的字段
            if (!bussinessNetworkInfoListRequestEntity.checkOverBit()) {
                logger.info(bussinessNetworkInfoListRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000009, bussinessNetworkInfoListResponseEntity.getBussinessNetworkInfoListResponseEntityMap());
                return;
            }

            bussinessNetworkInfoListResponseEntity.setErrorCode(MessageConst.RETURN_CODE_0);
            bussinessNetworkInfoListResponseEntity.setErrorMsg("校验成功，业务功能未开通");
            // 随机字符串
            bussinessNetworkInfoListResponseEntity.setNonceStr(bussinessNetworkInfoListRequestEntity.getNonceStr());
            logger.info(bussinessNetworkInfoListResponseEntity.getErrorMsg());
            super.responseCommitSuccess(resp, request, bussinessNetworkInfoListResponseEntity.getBussinessNetworkInfoListResponseEntityMap());
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000001);
        }
    }

    /**
     * @客户排队取消
     * @param request
     * @param resp
     */
    @RequestMapping(value = "/customerQueueCancel/", method = RequestMethod.POST)
    public void customerQueueCancel(HttpServletRequest request, HttpServletResponse resp) {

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
            CustomerQueueCancelRequestEntity customerQueueCancelRequestEntity = CustomerQueueCancelRequestEntity.getCustomerQueueCancelRequestEntity(appCustAppletConfig.getAppKey(), reqMap);

            // 应答报文
            CustomerQueueCancelResponseEntity customerQueueCancelResponseEntity = new CustomerQueueCancelResponseEntity();

            // 校验请求重复
            if (cacheInterface.checkToken(customerQueueCancelRequestEntity.getNonceStr())) {
                logger.info(MessageConst.RETURN_MSG_0000000003);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000003);
                return;
            }

            // 请求报文是否合法校验
            if (!appCustAppletConfig.getMchntNo().equals(customerQueueCancelRequestEntity.getMchntNo())) {
                logger.info(MessageConst.RETURN_MSG_1000000023);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_1000000023);
                return;
            }

            // 请求报文非空字段校验
            if (!customerQueueCancelRequestEntity.checkIsEmpty()) {
                logger.info(customerQueueCancelRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000006, customerQueueCancelResponseEntity.getCustomerQueueCancelResponseEntityMap());
                return;
            }

            // 摘要
            if (!customerQueueCancelRequestEntity.checkDigest()) {
                logger.info(MessageConst.RETURN_MSG_0000000008);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000008, customerQueueCancelResponseEntity.getCustomerQueueCancelResponseEntityMap());
                return;
            }

            // 规定最大长度的字段
            if (!customerQueueCancelRequestEntity.checkOverBit()) {
                logger.info(customerQueueCancelRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000009, customerQueueCancelResponseEntity.getCustomerQueueCancelResponseEntityMap());
                return;
            }

            customerQueueCancelResponseEntity.setErrorCode(MessageConst.RETURN_CODE_0);
            customerQueueCancelResponseEntity.setErrorMsg("校验成功，业务功能未开通");
            // 随机字符串
            customerQueueCancelResponseEntity.setNonceStr(customerQueueCancelRequestEntity.getNonceStr());
            logger.info(customerQueueCancelResponseEntity.getErrorMsg());
            super.responseCommitSuccess(resp, request, customerQueueCancelResponseEntity.getCustomerQueueCancelResponseEntityMap());
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000001);
        }
    }

    /**
     * @可预约服务列表查询
     * @param request
     * @param resp
     */
    @RequestMapping(value = "/getServiceListQuery/", method = RequestMethod.POST)
    public void getServiceListQuery(HttpServletRequest request, HttpServletResponse resp) {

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
            GetServiceListQueryRequestEntity getServiceListQueryRequestEntity = GetServiceListQueryRequestEntity.getGetServiceListQueryRequestEntity(appCustAppletConfig.getAppKey(), reqMap);

            // 应答报文
            GetServiceListQueryResponseEntity getServiceListQueryResponseEntity = new GetServiceListQueryResponseEntity();

            // 校验请求重复
            if (cacheInterface.checkToken(getServiceListQueryRequestEntity.getNonceStr())) {
                logger.info(MessageConst.RETURN_MSG_0000000003);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000003);
                return;
            }

            // 请求报文是否合法校验
            if (!appCustAppletConfig.getMchntNo().equals(getServiceListQueryRequestEntity.getMchntNo())) {
                logger.info(MessageConst.RETURN_MSG_1000000023);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_1000000023);
                return;
            }

            // 请求报文非空字段校验
            if (!getServiceListQueryRequestEntity.checkIsEmpty()) {
                logger.info(getServiceListQueryRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000006, getServiceListQueryResponseEntity.getGetServiceListQueryResponseEntityMap());
                return;
            }

            // 摘要
            if (!getServiceListQueryRequestEntity.checkDigest()) {
                logger.info(MessageConst.RETURN_MSG_0000000008);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000008, getServiceListQueryResponseEntity.getGetServiceListQueryResponseEntityMap());
                return;
            }

            // 规定最大长度的字段
            if (!getServiceListQueryRequestEntity.checkOverBit()) {
                logger.info(getServiceListQueryRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000009, getServiceListQueryResponseEntity.getGetServiceListQueryResponseEntityMap());
                return;
            }

            getServiceListQueryResponseEntity.setErrorCode(MessageConst.RETURN_CODE_0);
            getServiceListQueryResponseEntity.setErrorMsg("校验成功，业务功能未开通");
            // 随机字符串
            getServiceListQueryResponseEntity.setNonceStr(getServiceListQueryRequestEntity.getNonceStr());
            logger.info(getServiceListQueryResponseEntity.getErrorMsg());
            super.responseCommitSuccess(resp, request, getServiceListQueryResponseEntity.getGetServiceListQueryResponseEntityMap());
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000001);
        }
    }

}
