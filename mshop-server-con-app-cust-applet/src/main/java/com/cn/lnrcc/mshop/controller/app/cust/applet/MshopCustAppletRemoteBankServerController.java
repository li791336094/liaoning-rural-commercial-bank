package com.cn.lnrcc.mshop.controller.app.cust.applet;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.cn.lnrcc.mshop.common.RedisKeyConst;
import com.cn.lnrcc.mshop.dock.esb.bss.MshopDockEsbBSSS0130006Interface;
import com.cn.lnrcc.mshop.dock.esb.entity.bss.MshopDockEsbBSSS013000608ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.bss.MshopDockEsbBSSS013000608RespEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.ostp.MshopDockEsbOSTPM012001002BookRespEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.ostp.MshopDockEsbOSTPM012001002DataRespEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.ostp.MshopDockEsbOSTPM012001002FlagsRespEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.ostp.MshopDockEsbOSTPM012001002RespEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.cfts.MshopDockEsbCFTSG012001502RespEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.cfts.MshopDockEsbCFTSG012001503ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.cfts.MshopDockEsbCFTSG012001503RespEntity;


import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.List;

import javax.imageio.ImageIO;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.cn.lnrcc.mshop.dock.esb.entity.cfts.MshopDockEsbCFTSG012001502ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.cfts.*;
import com.cn.lnrcc.mshop.dock.esb.entity.ostp.MshopDockEsbOSTPM012001002ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.ostp.MshopDockEsbOSTPM012001002ResultRespEntity;
import com.cn.lnrcc.mshop.dock.esb.ostp.MshopDockEsbOSTPM0120010Interface;
import com.cn.lnrcc.mshop.dock.inside.directc.encryp.cssp.MshopDockInsideDirectcEncrypCsspE14Interface;
import com.cn.lnrcc.mshop.dock.inside.directc.encryp.cssp.MshopDockInsideDirectcEncrypCsspE21Interface;
import com.cn.lnrcc.mshop.dock.inside.directc.ibis.MshopDockInsideDirectcIbisOcrEngineInterface;
import com.cn.lnrcc.mshop.dock.inside.directc.ibis.MshopDockInsideDirectcIbisOcrInterface;
import com.cn.lnrcc.utils.base.Base64Util;
import org.apache.dubbo.config.annotation.Reference;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.cn.lnrcc.framework.controller.BaseMshopController;
import com.cn.lnrcc.mshop.common.CommonsConst;
import com.cn.lnrcc.mshop.common.MessageConst;
import com.cn.lnrcc.mshop.config.AppCustAppletConfig;
import com.cn.lnrcc.mshop.dock.esb.cfts.MshopDockEsbCFTSC0220023Interface;
import com.cn.lnrcc.mshop.dock.esb.cfts.MshopDockEsbCFTSC0230020Interface;
import com.cn.lnrcc.mshop.dock.esb.cfts.MshopDockEsbCFTSG0120015Interface;
import com.cn.lnrcc.mshop.plug.redis.CacheInterface;
import com.cn.lnrcc.mshop.entity.app.cust.applet.AccnoAffirmRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.AccnoAffirmResponseEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.AspirationAffirmRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.AspirationAffirmResponseEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.BankCardOAffirmByOCRRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.BankCardOAffirmByOCRResponseEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.BranchAffirmRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.BranchAffirmResponseEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.BusinessAffirmRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.BusinessAffirmResponseEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.BussinessInfoDistBackRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.BussinessInfoDistBackResponseEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.BussinessLicenseConfirmRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.BussinessLicenseConfirmResponseEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.BussinessNetworkInfoListRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.BussinessNetworkInfoListResponseEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.CallApplyLiveUpRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.CallApplyLiveUpResponseEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.CallLiveUpTaskQueryRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.CallLiveUpTaskQueryResponseEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.CallUserApplyRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.CallUserApplyResponseEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.ClientAgreementAffirmRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.ClientAgreementAffirmResponseEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.CustCommentRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.CustCommentResponseEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.CustJoinMeetingSuccessRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.CustJoinMeetingSuccessResponseEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.CustLeavingRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.CustLeavingResponseEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.CustomerQueueCancelRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.CustomerQueueCancelResponseEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.DateAffirmByMobilePhoneRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.DateAffirmByMobilePhoneResponseEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.DateAffirmRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.DateAffirmResponseEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.EnterOutRoomCallbackRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.EnterOutRoomCallbackResponseEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.GetBusinessHoursRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.GetBusinessHoursResponseEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.GetServiceListQueryRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.GetServiceListQueryResponseEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.IdCardAffirmRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.IdCardAffirmResponseEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.MobileVerificationConfirmationRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.MobileVerificationConfirmationResponseEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.PasswordResetValidationRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.PasswordResetValidationResponseEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.PasswordValidationRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.PasswordValidationResponseEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.RemoteBankSessionInfoRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.RemoteBankSessionInfoResponseEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.ReturnLivePhotoRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.ReturnLivePhotoResponseEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.SendVerificationCodeRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.SendVerificationCodeResponseEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.SignatureInformationConfirmationRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.SignatureInformationConfirmationResponseEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.TestRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.TestResponseEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.TransactionInformationConfirmationRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.TransactionInformationConfirmationResponseEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.UserMessageAffirmRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.UserMessageAffirmResponseEntity;

/**
 * @author 包洪利
 * @金信微金融客户小程序远程银行服务类
 */
@RestController
@RequestMapping(value = "/app/cust/applet/remote/bank")
public class MshopCustAppletRemoteBankServerController extends BaseMshopController {

    private final static Logger logger = LoggerFactory.getLogger(MshopCustAppletRemoteBankServerController.class);

    /*金信微金融对接客户小程序模块参数配置类*/
    @Autowired
    private AppCustAppletConfig appCustAppletConfig;

    /**
     * Redis缓存服务群--缓存业务增删改查接口
     */
    @Reference(timeout = 120000)
    private CacheInterface cacheInterface;

    /**
     * 金信微金融--对接服务层--ESB代理--线上营业厅--线上营业厅业务管理--服务接口
     */
    @Reference(timeout = 120000)
    private MshopDockEsbCFTSG0120015Interface mshopDockEsbCFTSG0120015Interface;

    /**
     * 金信微金融--对接服务层--ESB代理--线上营业厅--客户自助排队管理--服务接口
     */
    @Reference(timeout = 120000)
    private MshopDockEsbCFTSC0220023Interface mshopDockEsbCFTSC0220023Interface;

    /**
     * 金信微金融--对接服务层--ESB代理--线上营业厅--客户自助排队信息查询--服务接口
     */
    @Reference(timeout = 120000)
    private MshopDockEsbCFTSC0230020Interface mshopDockEsbCFTSC0230020Interface;

    /**
     * 金信微金融--对接服务层--内部直连--加密平台--加密算法--E21--服务接口
     */
    @Reference(timeout = 120000)
    MshopDockInsideDirectcEncrypCsspE21Interface mshopDockInsideDirectcEncrypCsspE21Interface;

    /*金信微金融--对接服务层--内部直连--生物识别平台--OCR引擎--服务接口*/
    @Reference(timeout = 120000)
    MshopDockInsideDirectcIbisOcrEngineInterface mshopDockInsideDirectcIbisOcrEngineInterface;

    /**
     * 金信微金融--对接服务层--内部直连--加密平台--加密算法--PIN验证服务--服务接口
     */
    @Reference(timeout = 120000)
    private MshopDockInsideDirectcEncrypCsspE14Interface mshopDockInsideDirectcEncrypCsspE14Interface;

    /**
     * 金信微金融--对接服务层--ESB代理--自训练平台--自训练平台业务处理--服务接口
     */
    @Reference(timeout = 120000)
    private MshopDockEsbOSTPM0120010Interface mshopDockEsbOSTPM0120010Interface;

    @Reference(timeout = 120000)
    private MshopDockInsideDirectcIbisOcrInterface mshopDockInsideDirectcIbisOcrInterface;

    /**
     * 金信微金融--对接服务层--ESB代理--智能厅堂系统--服务接口
     */
    @Reference(timeout = 12000)
    private MshopDockEsbBSSS0130006Interface mshopDockEsbBSSS0130006Interface;

    /**
     * @param request
     * @param resp
     * @调用用户申请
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

            MshopDockEsbCFTSG012001524ReqEntity mshopDockEsbCFTSG012001524ReqEntity = new MshopDockEsbCFTSG012001524ReqEntity();
            // 客户名称
            mshopDockEsbCFTSG012001524ReqEntity.setANOTHERNAME(callUserApplyRequestEntity.getCustName());
            // 设备类型
            mshopDockEsbCFTSG012001524ReqEntity.setDeviceType(appCustAppletConfig.getRemoteBankDeviceType());
            // 设备编号
            mshopDockEsbCFTSG012001524ReqEntity.setDeviceNum(callUserApplyRequestEntity.getDeviceNum());
            // 用户唯一标识
            mshopDockEsbCFTSG012001524ReqEntity.setUSERFLAG(callUserApplyRequestEntity.getUserUniqueIdent());
            // 客户身份标识
            mshopDockEsbCFTSG012001524ReqEntity.setCONFERUNIID(callUserApplyRequestEntity.getCustIdentIdent());
            // 应用ID
            mshopDockEsbCFTSG012001524ReqEntity.setAPPID(appCustAppletConfig.getRemoteBankAppId());
            // 应用渠道
            mshopDockEsbCFTSG012001524ReqEntity.setAPPLYCHANNELCODE(appCustAppletConfig.getRemoteBankAPPLYCHANNELCODE());

            MshopDockEsbCFTSG012001524RespEntity mshopDockEsbCFTSG012001524RespEntity =
                    mshopDockEsbCFTSG0120015Interface.call24ToCTFS009(mshopDockEsbCFTSG012001524ReqEntity);
            if (MessageConst.RETURN_CODE_S.equals(mshopDockEsbCFTSG012001524RespEntity.getRspSt())) {
                // 用户设备唯一标识
                callUserApplyResponseEntity.setUserflag(mshopDockEsbCFTSG012001524RespEntity.getUSERFLAG());
                // 软视频接入服务器IP
                callUserApplyResponseEntity.setIp(mshopDockEsbCFTSG012001524RespEntity.getIP());
                // 动态签名密码
                callUserApplyResponseEntity.setPassword(mshopDockEsbCFTSG012001524RespEntity.getPASSWORD());
                // 多媒体用户名
                callUserApplyResponseEntity.setUsername(mshopDockEsbCFTSG012001524RespEntity.getUSERNAME());
                // 多媒体用户ID
                callUserApplyResponseEntity.setUserid(mshopDockEsbCFTSG012001524RespEntity.getUSERID());
                // 异常会话ID
                callUserApplyResponseEntity.setMmid(mshopDockEsbCFTSG012001524RespEntity.getMMID());
                // 视频类型（avc  AVC软视频anychat  佰锐AnyChat软视频juphoon  菊风软视频）
                callUserApplyResponseEntity.setServicetype(mshopDockEsbCFTSG012001524RespEntity.getSERVICETYPE());
                // 接入公钥
                callUserApplyResponseEntity.setAccessPublicKey(mshopDockEsbCFTSG012001524RespEntity.getAccess_public_key());
                // 用户签名
                callUserApplyResponseEntity.setSkey(mshopDockEsbCFTSG012001524RespEntity.getSkey());
                // 接入ip
                callUserApplyResponseEntity.setAccessIp(mshopDockEsbCFTSG012001524RespEntity.getAccess_ip());
                // 时间戳
                callUserApplyResponseEntity.setTimestamp(mshopDockEsbCFTSG012001524RespEntity.getTIMESTAMP());
                // 软视频APPID
                callUserApplyResponseEntity.setVideoappid(mshopDockEsbCFTSG012001524RespEntity.getVIDEOAPPID());
                // 软视频接入服务器PORT
                callUserApplyResponseEntity.setPort(mshopDockEsbCFTSG012001524RespEntity.getPORT());
                // 异常会话日期
                callUserApplyResponseEntity.setMmdate(mshopDockEsbCFTSG012001524RespEntity.getMMDATE());
                // 视频技能
                callUserApplyResponseEntity.setVideoflag(mshopDockEsbCFTSG012001524RespEntity.getVIDEOFLAG());
                // 视频流程标志
                callUserApplyResponseEntity.setJudgeflag(mshopDockEsbCFTSG012001524RespEntity.getJUDGEFLAG());
                callUserApplyResponseEntity.setErrorCode(MessageConst.RETURN_CODE_0);
                callUserApplyResponseEntity.setErrorMsg(mshopDockEsbCFTSG012001524RespEntity.getRspMsg());
            } else {
                callUserApplyResponseEntity.setErrorCode(MessageConst.RETURN_CODE_2);
                callUserApplyResponseEntity.setErrorMsg(mshopDockEsbCFTSG012001524RespEntity.getRspMsg());
            }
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
     * @param request
     * @param resp
     * @调用申请排队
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

            MshopDockEsbCFTSC022002301ReqEntity mshopDockEsbCFTSC022002301ReqEntity = new MshopDockEsbCFTSC022002301ReqEntity();
            // 位置信息
            mshopDockEsbCFTSC022002301ReqEntity.setLocation(callApplyLiveUpRequestEntity.getLocation());
            // 业务类型
            mshopDockEsbCFTSC022002301ReqEntity.setBusType(callApplyLiveUpRequestEntity.getBusType());
            // 登入状态
            mshopDockEsbCFTSC022002301ReqEntity.setLoginState(callApplyLiveUpRequestEntity.getLoginState());
            // 设备类型
            mshopDockEsbCFTSC022002301ReqEntity.setDeviceType(appCustAppletConfig.getRemoteBankDeviceType());
            // 设备编号
            mshopDockEsbCFTSC022002301ReqEntity.setDeviceNum(callApplyLiveUpRequestEntity.getDeviceNum());
            // 用户ID
            mshopDockEsbCFTSC022002301ReqEntity.setUserId(callApplyLiveUpRequestEntity.getUserId());
            // 视频流程标志
            mshopDockEsbCFTSC022002301ReqEntity.setJudgeFlag(appCustAppletConfig.getRemoteBankJudgeFlag());
            // 证件类型
            mshopDockEsbCFTSC022002301ReqEntity.setIdType(callApplyLiveUpRequestEntity.getIdType());
            // 证件号码
            mshopDockEsbCFTSC022002301ReqEntity.setIdNo(callApplyLiveUpRequestEntity.getIdNo());
            // 账号
            mshopDockEsbCFTSC022002301ReqEntity.setAccountNum(callApplyLiveUpRequestEntity.getAccountNum());
            // 交易码
            mshopDockEsbCFTSC022002301ReqEntity.setTranCode(callApplyLiveUpRequestEntity.getTranCode());
            // 交易名称
            mshopDockEsbCFTSC022002301ReqEntity.setTranName(callApplyLiveUpRequestEntity.getTranName());
            // token
            mshopDockEsbCFTSC022002301ReqEntity.setToken(callApplyLiveUpRequestEntity.getToken());

            mshopDockEsbCFTSC022002301ReqEntity.setSendDeviceIP(callApplyLiveUpRequestEntity.getDevIp());

            mshopDockEsbCFTSC022002301ReqEntity.setSendDeviceOID(callApplyLiveUpRequestEntity.getDevFingerprint());

            MshopDockEsbCFTSC022002301RespEntity shopDockEsbCFTSC022002301RespEntity =
                    mshopDockEsbCFTSC0220023Interface.call01ToCFTS002(mshopDockEsbCFTSC022002301ReqEntity);
            if (MessageConst.RETURN_CODE_S.equals(shopDockEsbCFTSC022002301RespEntity.getRspSt())) {
                // 队列日期
                callApplyLiveUpResponseEntity.setQueueDate(shopDockEsbCFTSC022002301RespEntity.getQueueDate());
                // 队列号
                callApplyLiveUpResponseEntity.setQueueNum(shopDockEsbCFTSC022002301RespEntity.getQueueNum());
                // 队列标志
                callApplyLiveUpResponseEntity.setQueueFlag(shopDockEsbCFTSC022002301RespEntity.getQueueFlag());
                // 排队人数
                callApplyLiveUpResponseEntity.setWaitingNum(shopDockEsbCFTSC022002301RespEntity.getWaitingNum());
                callApplyLiveUpResponseEntity.setErrorCode(MessageConst.RETURN_CODE_0);
                callApplyLiveUpResponseEntity.setErrorMsg(shopDockEsbCFTSC022002301RespEntity.getRspMsg());
            } else {
                callApplyLiveUpResponseEntity.setErrorCode(MessageConst.RETURN_CODE_2);
                callApplyLiveUpResponseEntity.setErrorMsg(shopDockEsbCFTSC022002301RespEntity.getRspMsg());
            }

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
     * @param request
     * @param resp
     * @调用排队任务查询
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

            MshopDockEsbCFTSC023002001ReqEntity mshopDockEsbCFTSC023002001ReqEntity = new MshopDockEsbCFTSC023002001ReqEntity();
            // 队列日期
            mshopDockEsbCFTSC023002001ReqEntity.setQueueDate(callLiveUpTaskQueryRequestEntity.getQueueDate());
            // 队列号
            mshopDockEsbCFTSC023002001ReqEntity.setQueueNum(callLiveUpTaskQueryRequestEntity.getQueueNum());
            // 设备类型
            mshopDockEsbCFTSC023002001ReqEntity.setDeviceType(appCustAppletConfig.getRemoteBankDeviceType());
            // 设备编号
            mshopDockEsbCFTSC023002001ReqEntity.setDeviceNum(callLiveUpTaskQueryRequestEntity.getDeviceNum());

            MshopDockEsbCFTSC023002001RespEntity mshopDockEsbCFTSC023002001RespEntity =
                    mshopDockEsbCFTSC0230020Interface.call01ToCFTS004(mshopDockEsbCFTSC023002001ReqEntity);
            if (MessageConst.RETURN_CODE_S.equals(mshopDockEsbCFTSC023002001RespEntity.getRspSt())) {
                // 排队人数
                callLiveUpTaskQueryResponseEntity.setWaitingNum(mshopDockEsbCFTSC023002001RespEntity.getWaitingNum());
                callLiveUpTaskQueryResponseEntity.setErrorCode(MessageConst.RETURN_CODE_0);
                callLiveUpTaskQueryResponseEntity.setErrorMsg(mshopDockEsbCFTSC023002001RespEntity.getRspMsg());
            } else {
                callLiveUpTaskQueryResponseEntity.setErrorCode(MessageConst.RETURN_CODE_2);
                callLiveUpTaskQueryResponseEntity.setErrorMsg(mshopDockEsbCFTSC023002001RespEntity.getRspMsg());
            }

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
     * @param request
     * @param resp
     * @客户加入会议成功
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
            MshopDockEsbCFTSG012001502ReqEntity mshopDockEsbCFTSG012001502ReqEntity = new MshopDockEsbCFTSG012001502ReqEntity();
            //设备号
            mshopDockEsbCFTSG012001502ReqEntity.setDeviceNum(custJoinMeetingSuccessRequestEntity.getDeviceNum());
            //设备类型
            mshopDockEsbCFTSG012001502ReqEntity.setDeviceType(appCustAppletConfig.getRemoteBankDeviceType());
            //队列号
            mshopDockEsbCFTSG012001502ReqEntity.setQueueNum(custJoinMeetingSuccessRequestEntity.getQueueNum());
            //坐席柜员号
            mshopDockEsbCFTSG012001502ReqEntity.setTellerNo(custJoinMeetingSuccessRequestEntity.getTellerNo());
            //交易码
            mshopDockEsbCFTSG012001502ReqEntity.setTradeCode(custJoinMeetingSuccessRequestEntity.getTradeCode());

            Object obj = cacheInterface.get(RedisKeyConst.CON_APP_CUST_APPLET_REMOTE_BANK_SESSION_INFO_KEY
                    + custJoinMeetingSuccessRequestEntity.getMchntNo()
                    + custJoinMeetingSuccessRequestEntity.getCustTokenId());
            if (obj != null) {
                Map<String, Object> mpSession = (Map<String, Object>) obj;
                //会话ID
                mshopDockEsbCFTSG012001502ReqEntity.setMMID((String) mpSession.get("MMID"));
                //会话日期
                mshopDockEsbCFTSG012001502ReqEntity.setMMDATE((String) mpSession.get("MMDATE"));
                //用户IP
                mshopDockEsbCFTSG012001502ReqEntity.setUSERIP((String) mpSession.get("USERIP"));
                //用户MAC
                mshopDockEsbCFTSG012001502ReqEntity.setUSERMAC((String) mpSession.get("USERMAC"));
                //柜员号
                mshopDockEsbCFTSG012001502ReqEntity.setUSERNUM((String) mpSession.get("USERNUM"));
                //机构号
                mshopDockEsbCFTSG012001502ReqEntity.setBRANHNO((String) mpSession.get("BRANHNO"));

                //延长一个小时
                cacheInterface.expire(RedisKeyConst.CON_APP_CUST_APPLET_REMOTE_BANK_SESSION_INFO_KEY
                        + custJoinMeetingSuccessRequestEntity.getMchntNo()
                        + custJoinMeetingSuccessRequestEntity.getCustTokenId(), RedisKeyConst.CON_APP_CUST_APPLET_REMOTE_BANK_SESSION_INFO_TIME_OUT);
            } else {
                //会话ID
                mshopDockEsbCFTSG012001502ReqEntity.setMMID("");
                //会话日期
                mshopDockEsbCFTSG012001502ReqEntity.setMMDATE("");
            }

            MshopDockEsbCFTSG012001502RespEntity mshopDockEsbCFTSG012001502RespEntity =
                    mshopDockEsbCFTSG0120015Interface.call02ToC003(mshopDockEsbCFTSG012001502ReqEntity);

            if (MessageConst.RETURN_CODE_S.equals(mshopDockEsbCFTSG012001502RespEntity.getRspSt())) {
                custJoinMeetingSuccessResponseEntity.setErrorCode(MessageConst.RETURN_CODE_0);
                custJoinMeetingSuccessResponseEntity.setErrorMsg(mshopDockEsbCFTSG012001502RespEntity.getRspMsg());
            } else {
                custJoinMeetingSuccessResponseEntity.setErrorCode(MessageConst.RETURN_CODE_2);
                custJoinMeetingSuccessResponseEntity.setErrorMsg(mshopDockEsbCFTSG012001502RespEntity.getRspMsg());
            }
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
     * @param request
     * @param resp
     * @客户离开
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

            MshopDockEsbCFTSG012001503ReqEntity mshopDockEsbCFTSG012001503ReqEntity = new MshopDockEsbCFTSG012001503ReqEntity();
            //设备号（用户id）
            mshopDockEsbCFTSG012001503ReqEntity.setDeviceNum(custLeavingRequestEntity.getDeviceNum());
            //设备类型
            mshopDockEsbCFTSG012001503ReqEntity.setDeviceType(appCustAppletConfig.getRemoteBankDeviceType());
            //坐席柜员号
            mshopDockEsbCFTSG012001503ReqEntity.setTellerNo(custLeavingRequestEntity.getTellerNo());
            //交易码
            mshopDockEsbCFTSG012001503ReqEntity.setTradeCode(custLeavingRequestEntity.getTradeCode());
            //客户id
            mshopDockEsbCFTSG012001503ReqEntity.setCustomerId(custLeavingRequestEntity.getCustomerId());
            //结束原因
            mshopDockEsbCFTSG012001503ReqEntity.setEndType(custLeavingRequestEntity.getEndType());

            Object obj = cacheInterface.get(RedisKeyConst.CON_APP_CUST_APPLET_REMOTE_BANK_SESSION_INFO_KEY
                    + custLeavingRequestEntity.getMchntNo()
                    + custLeavingRequestEntity.getCustTokenId());
            if (obj != null) {
                Map<String, Object> mpSession = (Map<String, Object>) obj;
                //会话ID
                mshopDockEsbCFTSG012001503ReqEntity.setMMID((String) mpSession.get("MMID"));
                //会话日期
                mshopDockEsbCFTSG012001503ReqEntity.setMMDATE((String) mpSession.get("MMDATE"));
                //用户IP
                mshopDockEsbCFTSG012001503ReqEntity.setUSERIP((String) mpSession.get("USERIP"));
                //用户MAC
                mshopDockEsbCFTSG012001503ReqEntity.setUSERMAC((String) mpSession.get("USERMAC"));
                //柜员号
                mshopDockEsbCFTSG012001503ReqEntity.setUSERNUM((String) mpSession.get("USERNUM"));
                //机构号
                mshopDockEsbCFTSG012001503ReqEntity.setBRANHNO((String) mpSession.get("BRANHNO"));
            } else {
                //会话ID
                mshopDockEsbCFTSG012001503ReqEntity.setMMID("");
                //会话日期
                mshopDockEsbCFTSG012001503ReqEntity.setMMDATE("");
            }

            MshopDockEsbCFTSG012001503RespEntity mshopDockEsbCFTSG012001503RespEntity =
                    mshopDockEsbCFTSG0120015Interface.call03ToC901(mshopDockEsbCFTSG012001503ReqEntity);

            if (MessageConst.RETURN_CODE_S.equals(mshopDockEsbCFTSG012001503RespEntity.getRspSt())) {
                custLeavingResponseEntity.setErrorCode(MessageConst.RETURN_CODE_0);
                custLeavingResponseEntity.setErrorMsg(mshopDockEsbCFTSG012001503RespEntity.getRspMsg());

            } else {
                custLeavingResponseEntity.setErrorCode(MessageConst.RETURN_CODE_2);
                custLeavingResponseEntity.setErrorMsg(mshopDockEsbCFTSG012001503RespEntity.getRspMsg());
            }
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
     * @param request
     * @param resp
     * @客户评价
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

            MshopDockEsbCFTSG012001514ReqEntity mshopDockEsbCFTSG012001514ReqEntity = new MshopDockEsbCFTSG012001514ReqEntity();
            if (StringUtils.isEmpty(custCommentRequestEntity.getCommentLevel())){
                mshopDockEsbCFTSG012001514ReqEntity.setCommentLevel("");
            }
            // 评价等级
            mshopDockEsbCFTSG012001514ReqEntity.setCommentLevel(getCommentLevel(custCommentRequestEntity.getCommentLevel()));
            // 评价内容
            mshopDockEsbCFTSG012001514ReqEntity.setCommentContent(custCommentRequestEntity.getCommentContent());
            // 设备号
            mshopDockEsbCFTSG012001514ReqEntity.setDeviceNum(custCommentRequestEntity.getDeviceNum());
            // 坐席柜员号
            mshopDockEsbCFTSG012001514ReqEntity.setTellerNo(custCommentRequestEntity.getTellerNo());
            // 交易码
            mshopDockEsbCFTSG012001514ReqEntity.setTradeCode(custCommentRequestEntity.getTradeCode());
            // 设备类型
            mshopDockEsbCFTSG012001514ReqEntity.setDeviceType(appCustAppletConfig.getRemoteBankDeviceType());

            Object obj = cacheInterface.get(RedisKeyConst.CON_APP_CUST_APPLET_REMOTE_BANK_SESSION_INFO_KEY
                    + custCommentRequestEntity.getMchntNo()
                    + custCommentRequestEntity.getCustTokenId());
            if (obj != null) {
                Map<String, Object> mpSession = (Map<String, Object>) obj;
                //会话ID
                mshopDockEsbCFTSG012001514ReqEntity.setMMID((String) mpSession.get("MMID"));
                //会话日期
                mshopDockEsbCFTSG012001514ReqEntity.setMMDATE((String) mpSession.get("MMDATE"));
                //用户IP
                mshopDockEsbCFTSG012001514ReqEntity.setUSERIP((String) mpSession.get("USERIP"));
                //用户MAC
                mshopDockEsbCFTSG012001514ReqEntity.setUSERMAC((String) mpSession.get("USERMAC"));
                //柜员号
                mshopDockEsbCFTSG012001514ReqEntity.setUSERNUM((String) mpSession.get("USERNUM"));
                //机构号
                mshopDockEsbCFTSG012001514ReqEntity.setBRANHNO((String) mpSession.get("BRANHNO"));
            }else{
                mshopDockEsbCFTSG012001514ReqEntity.setMMID("");
                //会话日期
                mshopDockEsbCFTSG012001514ReqEntity.setMMDATE("");
            }

            MshopDockEsbCFTSG012001514RespEntity mshopDockEsbCFTSG012001514RespEntity = mshopDockEsbCFTSG0120015Interface.call14ToC109(mshopDockEsbCFTSG012001514ReqEntity);

            if (MessageConst.RETURN_CODE_S.equals(mshopDockEsbCFTSG012001514RespEntity.getRspSt())) {
                custCommentResponseEntity.setErrorCode(MessageConst.RETURN_CODE_0);
                custCommentResponseEntity.setErrorMsg(mshopDockEsbCFTSG012001514RespEntity.getRspMsg());
                //客户评价，删除会话id缓存
                cacheInterface.del(RedisKeyConst.CON_APP_CUST_APPLET_REMOTE_BANK_SESSION_INFO_KEY
                        + custCommentRequestEntity.getMchntNo()
                        + custCommentRequestEntity.getCustTokenId());
            } else {
                custCommentResponseEntity.setErrorCode(MessageConst.RETURN_CODE_2);
                custCommentResponseEntity.setErrorMsg(mshopDockEsbCFTSG012001514RespEntity.getRspMsg());
            }
            // 随机字符串
            custCommentResponseEntity.setNonceStr(custCommentRequestEntity.getNonceStr());
            logger.info(custCommentResponseEntity.getErrorMsg());
            super.responseCommitSuccess(resp, request, custCommentResponseEntity.getCustCommentResponseEntityMap());
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000001);
        }
    }
    private String getCommentLevel(String commentLevelKey){
        HashMap<String, String> map = new HashMap<>();
        map.put("1", "非常满意");
        map.put("", "非常满意");
        map.put("null", "非常满意");
        map.put("2", "满意");
        map.put("3", "一般");
        map.put("4", "不满意");
        return map.get(commentLevelKey);
    }
    /**
     * @param request
     * @param resp
     * @意愿核实确认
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
            MshopDockEsbCFTSG012001522ReqEntity mshopDockEsbCFTSG012001522ReqEntity = new MshopDockEsbCFTSG012001522ReqEntity();
            //信息是否有误
            mshopDockEsbCFTSG012001522ReqEntity.setIsSuccess(aspirationAffirmRequestEntity.getIsSuccess());
            //设备型号
            mshopDockEsbCFTSG012001522ReqEntity.setDeviceType(appCustAppletConfig.getRemoteBankDeviceType());
            //设备号
            mshopDockEsbCFTSG012001522ReqEntity.setDeviceNum(aspirationAffirmRequestEntity.getDeviceNum());
            //坐席柜员好
            mshopDockEsbCFTSG012001522ReqEntity.setTellerNo(aspirationAffirmRequestEntity.getTellerNo());
            //交易码
            mshopDockEsbCFTSG012001522ReqEntity.setTradeCode(aspirationAffirmRequestEntity.getTradeCode());

            Object obj = cacheInterface.get(RedisKeyConst.CON_APP_CUST_APPLET_REMOTE_BANK_SESSION_INFO_KEY
                    + aspirationAffirmRequestEntity.getMchntNo()
                    + aspirationAffirmRequestEntity.getCustTokenId());
            if (obj != null) {
                Map<String, Object> mpSession = (Map<String, Object>) obj;
                //会话ID
                mshopDockEsbCFTSG012001522ReqEntity.setMMID((String) mpSession.get("MMID"));
                //会话日期
                mshopDockEsbCFTSG012001522ReqEntity.setMMDATE((String) mpSession.get("MMDATE"));
                //用户IP
                mshopDockEsbCFTSG012001522ReqEntity.setUSERIP((String) mpSession.get("USERIP"));
                //用户MAC
                mshopDockEsbCFTSG012001522ReqEntity.setUSERMAC((String) mpSession.get("USERMAC"));
                //柜员号
                mshopDockEsbCFTSG012001522ReqEntity.setUSERNUM((String) mpSession.get("USERNUM"));
                //机构号
                mshopDockEsbCFTSG012001522ReqEntity.setBRANHNO((String) mpSession.get("BRANHNO"));

                //延长一个小时
                cacheInterface.expire(RedisKeyConst.CON_APP_CUST_APPLET_REMOTE_BANK_SESSION_INFO_KEY
                        + aspirationAffirmRequestEntity.getMchntNo()
                        + aspirationAffirmRequestEntity.getCustTokenId(), RedisKeyConst.CON_APP_CUST_APPLET_REMOTE_BANK_SESSION_INFO_TIME_OUT);
            }else{
                mshopDockEsbCFTSG012001522ReqEntity.setMMID("");
                //会话日期
                mshopDockEsbCFTSG012001522ReqEntity.setMMDATE("");
            }
            MshopDockEsbCFTSG012001522RespEntity mshopDockEsbCFTSG012001522RespEntity = mshopDockEsbCFTSG0120015Interface.call22ToC115(mshopDockEsbCFTSG012001522ReqEntity);

            if (MessageConst.RETURN_CODE_S.equals(mshopDockEsbCFTSG012001522RespEntity.getRspSt())) {
                aspirationAffirmResponseEntity.setErrorCode(MessageConst.RETURN_CODE_0);
                aspirationAffirmResponseEntity.setErrorMsg(mshopDockEsbCFTSG012001522RespEntity.getRspMsg());
            } else {
                aspirationAffirmResponseEntity.setErrorCode(MessageConst.RETURN_CODE_2);
                aspirationAffirmResponseEntity.setErrorMsg(mshopDockEsbCFTSG012001522RespEntity.getRspMsg());
            }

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
     * @param request
     * @param resp
     * @返回截取现场照片的结果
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

            MshopDockEsbCFTSG012001504ReqEntity mshopDockEsbCFTSG012001504ReqEntity = new MshopDockEsbCFTSG012001504ReqEntity();
            //base64图片
            mshopDockEsbCFTSG012001504ReqEntity.setData(compress(1800, (returnLivePhotoRequestEntity.getData1() + returnLivePhotoRequestEntity.getData2())));
            //经度
            mshopDockEsbCFTSG012001504ReqEntity.setLongitude(returnLivePhotoRequestEntity.getLongitude());
            //纬度
            mshopDockEsbCFTSG012001504ReqEntity.setLatitude(returnLivePhotoRequestEntity.getLatitude());
            //设备号
            mshopDockEsbCFTSG012001504ReqEntity.setDeviceNum(returnLivePhotoRequestEntity.getDeviceNum());
            //坐席柜员号
            mshopDockEsbCFTSG012001504ReqEntity.setTellerNo(returnLivePhotoRequestEntity.getTellerNo());
            //交易码
            mshopDockEsbCFTSG012001504ReqEntity.setTradeCode(returnLivePhotoRequestEntity.getTradeCode());
            //设备类型
            mshopDockEsbCFTSG012001504ReqEntity.setDeviceType(appCustAppletConfig.getRemoteBankDeviceType());

            Object obj = cacheInterface.get(RedisKeyConst.CON_APP_CUST_APPLET_REMOTE_BANK_SESSION_INFO_KEY
                    + returnLivePhotoRequestEntity.getMchntNo()
                    + returnLivePhotoRequestEntity.getCustTokenId());
            if (obj != null) {
                Map<String, Object> mpSession = (Map<String, Object>) obj;
                //会话ID
                mshopDockEsbCFTSG012001504ReqEntity.setMMID((String) mpSession.get("MMID"));
                //会话日期
                mshopDockEsbCFTSG012001504ReqEntity.setMMDATE((String) mpSession.get("MMDATE"));
                //用户IP
                mshopDockEsbCFTSG012001504ReqEntity.setUSERIP((String) mpSession.get("USERIP"));
                //用户MAC
                mshopDockEsbCFTSG012001504ReqEntity.setUSERMAC((String) mpSession.get("USERMAC"));
                //柜员号
                mshopDockEsbCFTSG012001504ReqEntity.setUSERNUM((String) mpSession.get("USERNUM"));
                //机构号
                mshopDockEsbCFTSG012001504ReqEntity.setBRANHNO((String) mpSession.get("BRANHNO"));

                //延长一个小时
                cacheInterface.expire(RedisKeyConst.CON_APP_CUST_APPLET_REMOTE_BANK_SESSION_INFO_KEY
                        + returnLivePhotoRequestEntity.getMchntNo()
                        + returnLivePhotoRequestEntity.getCustTokenId(), RedisKeyConst.CON_APP_CUST_APPLET_REMOTE_BANK_SESSION_INFO_TIME_OUT);
            }else{
                mshopDockEsbCFTSG012001504ReqEntity.setMMID("");
                //会话日期
                mshopDockEsbCFTSG012001504ReqEntity.setMMDATE("");
            }

            MshopDockEsbCFTSG012001504RespEntity mshopDockEsbCFTSG012001504RespEntity = mshopDockEsbCFTSG0120015Interface.call04ToC004(mshopDockEsbCFTSG012001504ReqEntity);

            if (MessageConst.RETURN_CODE_S.equals(mshopDockEsbCFTSG012001504RespEntity.getRspSt())) {
                returnLivePhotoResponseEntity.setErrorCode(MessageConst.RETURN_CODE_0);
                returnLivePhotoResponseEntity.setErrorMsg(mshopDockEsbCFTSG012001504RespEntity.getRspMsg());
            } else {
                returnLivePhotoResponseEntity.setErrorCode(MessageConst.RETURN_CODE_2);
                returnLivePhotoResponseEntity.setErrorMsg(mshopDockEsbCFTSG012001504RespEntity.getRspMsg());
            }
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
     * @param request
     * @param resp
     * @身份证确认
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

            //身份证正面ocr识别
//            Map<String, Object> idCardBefData = mshopDockInsideDirectcIbisOcrEngineInterface.pidDistEngine(idCardAffirmRequestEntity.getBefBase64_1() + idCardAffirmRequestEntity.getBefBase64_2(), "1", null, null);
//            Map<String, Object> idCardAftData = mshopDockInsideDirectcIbisOcrEngineInterface.pidDistEngine(idCardAffirmRequestEntity.getAftBase64_1() + idCardAffirmRequestEntity.getAftBase64_2(), null, null, null);

//            if (!BaseConst.RETURN_CODE_0.equals(idCardBefData.get("errorCode"))) {
//                logger.info((String) idCardBefData.get("errorMsg"));
//                super.responseCommitError(resp, request, (String) idCardBefData.get("errorMsg"));
//                return;
//            }
//            if (!BaseConst.RETURN_CODE_0.equals(idCardAftData.get("errorCode"))) {
//                logger.info((String) idCardAftData.get("errorMsg"));
//                super.responseCommitError(resp, request, (String) idCardBefData.get("errorMsg"));
//                return;
//            }
            MshopDockEsbCFTSG012001506ReqEntity mshopDockEsbCFTSG012001506ReqEntity = new MshopDockEsbCFTSG012001506ReqEntity();
            //身份证号
            mshopDockEsbCFTSG012001506ReqEntity.setIdentNo(idCardAffirmRequestEntity.getIdentNo());
            //姓名
            mshopDockEsbCFTSG012001506ReqEntity.setCustomname(idCardAffirmRequestEntity.getCustomname());
            //性别
            mshopDockEsbCFTSG012001506ReqEntity.setGender(idCardAffirmRequestEntity.getGender());
            //民族
            mshopDockEsbCFTSG012001506ReqEntity.setNationality(idCardAffirmRequestEntity.getNationality());
            //出生日期
            Date dateBirth = new SimpleDateFormat("yyyy年MM月dd日").parse(idCardAffirmRequestEntity.getBirthday());
            String formatBirth = new SimpleDateFormat("yyyyMMdd").format(dateBirth);
            mshopDockEsbCFTSG012001506ReqEntity.setBirthday(formatBirth);
            //地址
            mshopDockEsbCFTSG012001506ReqEntity.setAdr(idCardAffirmRequestEntity.getAdr());
            //签发机关
            mshopDockEsbCFTSG012001506ReqEntity.setIdentOrg(idCardAffirmRequestEntity.getIdentOrg());
            //证件生效期
            mshopDockEsbCFTSG012001506ReqEntity.setIdentEffectiveDate(idCardAffirmRequestEntity.getIdentEffectiveDate());
            //证件失效期
            mshopDockEsbCFTSG012001506ReqEntity.setIdentExpiredDate(idCardAffirmRequestEntity.getIdentExpiredDate());

//            Map<String, Object> map = (Map<String, Object>) idCardBefData.get("face");
            //证件照片（前）头像
            String IdCardImgBase64 = compress(1800, idCardAffirmRequestEntity.getIdcardImgBase641() + idCardAffirmRequestEntity.getIdcardImgBase642());
            mshopDockEsbCFTSG012001506ReqEntity.setIdcardImgBase64(IdCardImgBase64);
            //证件照片（正面）
            String befBase64=compress(1800,idCardAffirmRequestEntity.getBefBase64_1() + idCardAffirmRequestEntity.getBefBase64_2());
            mshopDockEsbCFTSG012001506ReqEntity.setBefBase64(befBase64);
            //证件照片（背面）
            String aftBase64=compress(1800,idCardAffirmRequestEntity.getAftBase64_1() + idCardAffirmRequestEntity.getAftBase64_2());
            mshopDockEsbCFTSG012001506ReqEntity.setAftBase64(aftBase64);
            //设备号
            mshopDockEsbCFTSG012001506ReqEntity.setDeviceNum(idCardAffirmRequestEntity.getDeviceNum());
            //坐席柜员号
            mshopDockEsbCFTSG012001506ReqEntity.setTellerNo(idCardAffirmRequestEntity.getTellerNo());
            //交易码
            mshopDockEsbCFTSG012001506ReqEntity.setTradeCode(idCardAffirmRequestEntity.getTradeCode());
            //设备类型
            mshopDockEsbCFTSG012001506ReqEntity.setDeviceType(appCustAppletConfig.getRemoteBankDeviceType());

            mshopDockEsbCFTSG012001506ReqEntity.setSendDeviceIP(idCardAffirmRequestEntity.getDevIp());

            mshopDockEsbCFTSG012001506ReqEntity.setSendDeviceOID(idCardAffirmRequestEntity.getDevFingerprint());

            Object obj = cacheInterface.get(RedisKeyConst.CON_APP_CUST_APPLET_REMOTE_BANK_SESSION_INFO_KEY
                    + idCardAffirmRequestEntity.getMchntNo()
                    + idCardAffirmRequestEntity.getCustTokenId());
            if (obj != null) {
                Map<String, Object> mpSession = (Map<String, Object>) obj;
                //会话ID
                mshopDockEsbCFTSG012001506ReqEntity.setMMID((String) mpSession.get("MMID"));
                //会话日期
                mshopDockEsbCFTSG012001506ReqEntity.setMMDATE((String) mpSession.get("MMDATE"));
                //用户IP
                mshopDockEsbCFTSG012001506ReqEntity.setUSERIP((String) mpSession.get("USERIP"));
                //用户MAC
                mshopDockEsbCFTSG012001506ReqEntity.setUSERMAC((String) mpSession.get("USERMAC"));
                //柜员号
                mshopDockEsbCFTSG012001506ReqEntity.setUSERNUM((String) mpSession.get("USERNUM"));
                //机构号
                mshopDockEsbCFTSG012001506ReqEntity.setBRANHNO((String) mpSession.get("BRANHNO"));

                //延长一个小时
                cacheInterface.expire(RedisKeyConst.CON_APP_CUST_APPLET_REMOTE_BANK_SESSION_INFO_KEY
                        + idCardAffirmRequestEntity.getMchntNo()
                        + idCardAffirmRequestEntity.getCustTokenId(), RedisKeyConst.CON_APP_CUST_APPLET_REMOTE_BANK_SESSION_INFO_TIME_OUT);
            }else{
                mshopDockEsbCFTSG012001506ReqEntity.setMMID("");
                //会话日期
                mshopDockEsbCFTSG012001506ReqEntity.setMMDATE("");
            }

            MshopDockEsbCFTSG012001506RespEntity mshopDockEsbCFTSG012001506RespEntity = mshopDockEsbCFTSG0120015Interface.call06ToC102(mshopDockEsbCFTSG012001506ReqEntity);

            if (MessageConst.RETURN_CODE_S.equals(mshopDockEsbCFTSG012001506RespEntity.getRspSt())) {
                idCardAffirmResponseEntity.setErrorCode(MessageConst.RETURN_CODE_0);
                idCardAffirmResponseEntity.setErrorMsg(mshopDockEsbCFTSG012001506RespEntity.getRspMsg());
            } else {
                idCardAffirmResponseEntity.setErrorCode(MessageConst.RETURN_CODE_2);
                idCardAffirmResponseEntity.setErrorMsg(mshopDockEsbCFTSG012001506RespEntity.getRspMsg());
            }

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
     * @param request
     * @param resp
     * @银行卡OCR识别信息确认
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

            //银行卡ocr识别
//            Map<String, Object> bankCardDate = mshopDockInsideDirectcIbisOcrInterface.bankCardDist(bankCardOAffirmByOCRRequestEntity.getTradeCode(),"","",bankCardOAffirmByOCRRequestEntity.getDeviceNum(),
//                    bankCardOAffirmByOCRRequestEntity.getTellerNo(),bankCardOAffirmByOCRRequestEntity.getBefBase64_1() + bankCardOAffirmByOCRRequestEntity.getBefBase65_2());
//
//            if (!BaseConst.RETURN_CODE_0.equals(bankCardDate.get("errorCode"))) {
//                logger.info((String) bankCardDate.get("errorMsg"));
//                super.responseCommitError(resp, request, (String) bankCardDate.get("errorMsg"));
//                return;
//            }
            MshopDockEsbCFTSG012001521ReqEntity mshopDockEsbCFTSG012001521ReqEntity = new MshopDockEsbCFTSG012001521ReqEntity();
            //银行卡号
            mshopDockEsbCFTSG012001521ReqEntity.setCardNo(bankCardOAffirmByOCRRequestEntity.getCardNo());
            //银行卡张片（前）
            String befBase64=compress(1800,bankCardOAffirmByOCRRequestEntity.getBefBase64_1() + bankCardOAffirmByOCRRequestEntity.getBefBase65_2());
            mshopDockEsbCFTSG012001521ReqEntity.setBefBase64(befBase64);
            //设备号
            mshopDockEsbCFTSG012001521ReqEntity.setDeviceNum(bankCardOAffirmByOCRRequestEntity.getDeviceNum());
            //坐席柜员号
            mshopDockEsbCFTSG012001521ReqEntity.setTellerNo(bankCardOAffirmByOCRRequestEntity.getTellerNo());
            //交易码
            mshopDockEsbCFTSG012001521ReqEntity.setTradeCode(bankCardOAffirmByOCRRequestEntity.getTradeCode());
            //设备类型
            mshopDockEsbCFTSG012001521ReqEntity.setDeviceType(appCustAppletConfig.getRemoteBankDeviceType());

            Object obj = cacheInterface.get(RedisKeyConst.CON_APP_CUST_APPLET_REMOTE_BANK_SESSION_INFO_KEY
                    + bankCardOAffirmByOCRRequestEntity.getMchntNo()
                    + bankCardOAffirmByOCRRequestEntity.getCustTokenId());
            if (obj != null) {
                Map<String, Object> mpSession = (Map<String, Object>) obj;
                //会话ID
                mshopDockEsbCFTSG012001521ReqEntity.setMMID((String) mpSession.get("MMID"));
                //会话日期
                mshopDockEsbCFTSG012001521ReqEntity.setMMDATE((String) mpSession.get("MMDATE"));
                //用户IP
                mshopDockEsbCFTSG012001521ReqEntity.setUSERIP((String) mpSession.get("USERIP"));
                //用户MAC
                mshopDockEsbCFTSG012001521ReqEntity.setUSERMAC((String) mpSession.get("USERMAC"));
                //柜员号
                mshopDockEsbCFTSG012001521ReqEntity.setUSERNUM((String) mpSession.get("USERNUM"));
                //机构号
                mshopDockEsbCFTSG012001521ReqEntity.setBRANHNO((String) mpSession.get("BRANHNO"));

                //延长一个小时
                cacheInterface.expire(RedisKeyConst.CON_APP_CUST_APPLET_REMOTE_BANK_SESSION_INFO_KEY
                        + bankCardOAffirmByOCRRequestEntity.getMchntNo()
                        + bankCardOAffirmByOCRRequestEntity.getCustTokenId(), RedisKeyConst.CON_APP_CUST_APPLET_REMOTE_BANK_SESSION_INFO_TIME_OUT);
            }else{
                mshopDockEsbCFTSG012001521ReqEntity.setMMID("");
                //会话日期
                mshopDockEsbCFTSG012001521ReqEntity.setMMDATE("");
            }

            MshopDockEsbCFTSG012001521RespEntity mshopDockEsbCFTSG012001521RespEntity = mshopDockEsbCFTSG0120015Interface.call21ToC113(mshopDockEsbCFTSG012001521ReqEntity);

            if (MessageConst.RETURN_CODE_S.equals(mshopDockEsbCFTSG012001521RespEntity.getRspSt())) {
                bankCardOAffirmByOCRResponseEntity.setErrorCode(MessageConst.RETURN_CODE_0);
                bankCardOAffirmByOCRResponseEntity.setErrorMsg(mshopDockEsbCFTSG012001521RespEntity.getRspMsg());
            } else {
                bankCardOAffirmByOCRResponseEntity.setErrorCode(MessageConst.RETURN_CODE_2);
                bankCardOAffirmByOCRResponseEntity.setErrorMsg(mshopDockEsbCFTSG012001521RespEntity.getRspMsg());
            }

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
     * @param request
     * @param resp
     * @密码验证确认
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

            MshopDockEsbCFTSG012001508ReqEntity mshopDockEsbCFTSG012001508ReqEntity = new MshopDockEsbCFTSG012001508ReqEntity();

            Object objServer = cacheInterface.get(RedisKeyConst.CON_APP_CUST_APPLET_BASE_FUN_SERVER_TOKEN_KEY +
                    passwordValidationRequestEntity.getMchntNo() +
                    passwordValidationRequestEntity.getCustTokenId() + passwordValidationRequestEntity.getServerTokenId());
            if (objServer == null) {
                logger.info(MessageConst.RETURN_MSG_2000130012);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_2000130012);
                return;
            }

            //用户输入的新密码 16进制 32位
            String pwd = bytesToHex(Base64Util.decodeByte(passwordValidationRequestEntity.getPwd())).toUpperCase();
            //账号
            String accNo = passwordValidationRequestEntity.getAccno();
            //服务端密码随机数，32位
            String serverPwdSalt = (String) objServer;
            String serverPwdSalt16 = bytesToHex(Base64Util.decodeByte(serverPwdSalt)).substring(0, 32);
            //客户端密码随机数 16进制 224位
            String clientPwdSalt = bytesToHex(Base64Util.decodeByte(passwordValidationRequestEntity.getClientPwdSalt())).toUpperCase();

            //加密密码
            String encryptionPwd = mshopDockInsideDirectcEncrypCsspE21Interface.unionAPIServiceE215(pwd, accNo, clientPwdSalt, serverPwdSalt16, CommonsConst.ENCRYP_KEY_NAME_CFCA, CommonsConst.ENCRYP_KEY_NAME_LNNX);
            if (StringUtils.isEmpty(encryptionPwd)) {
                logger.info("E215调用加密机错误！");
                super.responseCommitError(resp, request, "密码校验错误！", passwordValidationResponseEntity.getPasswordValidationResponseEntityMap());
                return;
            }
            //密码
            mshopDockEsbCFTSG012001508ReqEntity.setPwd(encryptionPwd);
            //账号
            mshopDockEsbCFTSG012001508ReqEntity.setAccno(accNo);
            //设备号
            mshopDockEsbCFTSG012001508ReqEntity.setDeviceNum(passwordValidationRequestEntity.getDeviceNum());
            //坐席柜员号
            mshopDockEsbCFTSG012001508ReqEntity.setTellerNo(passwordValidationRequestEntity.getTellerNo());
            //交易吗
            mshopDockEsbCFTSG012001508ReqEntity.setTradeCode(passwordValidationRequestEntity.getTradeCode());
            //设备类型
            mshopDockEsbCFTSG012001508ReqEntity.setDeviceType(appCustAppletConfig.getRemoteBankDeviceType());

            Object obj = cacheInterface.get(RedisKeyConst.CON_APP_CUST_APPLET_REMOTE_BANK_SESSION_INFO_KEY
                    + passwordValidationRequestEntity.getMchntNo()
                    + passwordValidationRequestEntity.getCustTokenId());
            if (obj != null) {
                Map<String, Object> mpSession = (Map<String, Object>) obj;
                //会话ID
                mshopDockEsbCFTSG012001508ReqEntity.setMMID((String) mpSession.get("MMID"));
                //会话日期
                mshopDockEsbCFTSG012001508ReqEntity.setMMDATE((String) mpSession.get("MMDATE"));
                //用户IP
                mshopDockEsbCFTSG012001508ReqEntity.setUSERIP((String) mpSession.get("USERIP"));
                //用户MAC
                mshopDockEsbCFTSG012001508ReqEntity.setUSERMAC((String) mpSession.get("USERMAC"));
                //柜员号
                mshopDockEsbCFTSG012001508ReqEntity.setUSERNUM((String) mpSession.get("USERNUM"));
                //机构号
                mshopDockEsbCFTSG012001508ReqEntity.setBRANHNO((String) mpSession.get("BRANHNO"));

                //延长一个小时
                cacheInterface.expire(RedisKeyConst.CON_APP_CUST_APPLET_REMOTE_BANK_SESSION_INFO_KEY
                        + passwordValidationRequestEntity.getMchntNo()
                        + passwordValidationRequestEntity.getCustTokenId(), RedisKeyConst.CON_APP_CUST_APPLET_REMOTE_BANK_SESSION_INFO_TIME_OUT);
            }else{
                mshopDockEsbCFTSG012001508ReqEntity.setMMID("");
                //会话日期
                mshopDockEsbCFTSG012001508ReqEntity.setMMDATE("");
            }

            MshopDockEsbCFTSG012001508RespEntity mshopDockEsbCFTSG012001508RespEntity = mshopDockEsbCFTSG0120015Interface.call08ToC104(mshopDockEsbCFTSG012001508ReqEntity);

            if (MessageConst.RETURN_CODE_S.equals(mshopDockEsbCFTSG012001508RespEntity.getRspSt())) {
                passwordValidationResponseEntity.setErrorCode(MessageConst.RETURN_CODE_0);
                passwordValidationResponseEntity.setErrorMsg(mshopDockEsbCFTSG012001508RespEntity.getRspMsg());
            } else {
                passwordValidationResponseEntity.setErrorCode(MessageConst.RETURN_CODE_2);
                passwordValidationResponseEntity.setErrorMsg(mshopDockEsbCFTSG012001508RespEntity.getRspMsg());
            }

            // 删除缓存
            cacheInterface.del(RedisKeyConst.CON_APP_CUST_APPLET_BASE_FUN_SERVER_TOKEN_KEY +
                    passwordValidationRequestEntity.getMchntNo() +
                    passwordValidationRequestEntity.getCustTokenId() + passwordValidationRequestEntity.getServerTokenId());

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
     * @param request
     * @param resp
     * @密码重置确认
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

            Object objServer = cacheInterface.get(RedisKeyConst.CON_APP_CUST_APPLET_BASE_FUN_SERVER_TOKEN_KEY +
                    passwordResetValidationRequestEntity.getMchntNo() +
                    passwordResetValidationRequestEntity.getCustTokenId() + passwordResetValidationRequestEntity.getServerTokenId());
            if (objServer == null) {
                logger.info(MessageConst.RETURN_MSG_2000130012);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_2000130012);
                return;
            }

            //用户输入的新密码
            String newPwd = bytesToHex(Base64Util.decodeByte(passwordResetValidationRequestEntity.getNewPwd())).toUpperCase();
            //账号
            String accNo = passwordResetValidationRequestEntity.getAccno();
            //服务端密码随机数
            String serverPwdSalt = (String) objServer;
            String serverPwdSalt16 = bytesToHex(Base64Util.decodeByte(serverPwdSalt)).substring(0, 32);
            //客户端密码随机数
            String clientPwdSalt = bytesToHex(Base64Util.decodeByte(passwordResetValidationRequestEntity.getClientPwdSalt())).toUpperCase();

            //加密密码
            String encryptionPwd = mshopDockInsideDirectcEncrypCsspE21Interface.unionAPIServiceE215(newPwd, accNo, clientPwdSalt, serverPwdSalt16, CommonsConst.ENCRYP_KEY_NAME_CFCA, CommonsConst.ENCRYP_KEY_NAME_LNNX);
            if (StringUtils.isEmpty(encryptionPwd)) {
                logger.info("E215调用加密机错误！");
                super.responseCommitError(resp, request, "密码校验错误！", passwordResetValidationResponseEntity.getPasswordResetValidationResponseEntityMap());
                return;
            }
            //校验密码是否过于简单
            boolean isOk = mshopDockInsideDirectcEncrypCsspE14Interface.unionAPIServiceE149(CommonsConst.ENCRYP_KEY_NAME_LNNX, encryptionPwd, accNo, "18825630592", "11001119820909673X", "130808", "140707");
            if (!isOk) {
                logger.info(MessageConst.RETURN_MSG_2000130008);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_2000130008);
                return;
            }

            MshopDockEsbCFTSG012001509ReqEntity mshopDockEsbCFTSG012001509ReqEntity = new MshopDockEsbCFTSG012001509ReqEntity();

            //新密码
            mshopDockEsbCFTSG012001509ReqEntity.setNewPwd(encryptionPwd);
            //账号
            mshopDockEsbCFTSG012001509ReqEntity.setAccno(passwordResetValidationRequestEntity.getAccno());
            //设备号
            mshopDockEsbCFTSG012001509ReqEntity.setDeviceNum(passwordResetValidationRequestEntity.getDeviceNum());
            //坐席柜员号
            mshopDockEsbCFTSG012001509ReqEntity.setTellerNo(passwordResetValidationRequestEntity.getTellerNo());
            //交易码
            mshopDockEsbCFTSG012001509ReqEntity.setTradeCode(passwordResetValidationRequestEntity.getTradeCode());
            //设备类型
            mshopDockEsbCFTSG012001509ReqEntity.setDeviceType(appCustAppletConfig.getRemoteBankDeviceType());

            Object obj = cacheInterface.get(RedisKeyConst.CON_APP_CUST_APPLET_REMOTE_BANK_SESSION_INFO_KEY
                    + passwordResetValidationRequestEntity.getMchntNo()
                    + passwordResetValidationRequestEntity.getCustTokenId());
            if (obj != null) {
                Map<String, Object> mpSession = (Map<String, Object>) obj;
                //会话ID
                mshopDockEsbCFTSG012001509ReqEntity.setMMID((String) mpSession.get("MMID"));
                //会话日期
                mshopDockEsbCFTSG012001509ReqEntity.setMMDATE((String) mpSession.get("MMDATE"));
                //用户IP
                mshopDockEsbCFTSG012001509ReqEntity.setUSERIP((String) mpSession.get("USERIP"));
                //用户MAC
                mshopDockEsbCFTSG012001509ReqEntity.setUSERMAC((String) mpSession.get("USERMAC"));
                //柜员号
                mshopDockEsbCFTSG012001509ReqEntity.setUSERNUM((String) mpSession.get("USERNUM"));
                //机构号
                mshopDockEsbCFTSG012001509ReqEntity.setBRANHNO((String) mpSession.get("BRANHNO"));

                //延长一个小时
                cacheInterface.expire(RedisKeyConst.CON_APP_CUST_APPLET_REMOTE_BANK_SESSION_INFO_KEY
                        + passwordResetValidationRequestEntity.getMchntNo()
                        + passwordResetValidationRequestEntity.getCustTokenId(), RedisKeyConst.CON_APP_CUST_APPLET_REMOTE_BANK_SESSION_INFO_TIME_OUT);
            }else{
                mshopDockEsbCFTSG012001509ReqEntity.setMMID("");
                //会话日期
                mshopDockEsbCFTSG012001509ReqEntity.setMMDATE("");
            }

            MshopDockEsbCFTSG012001509RespEntity mshopDockEsbCFTSG012001509RespEntity = mshopDockEsbCFTSG0120015Interface.call09ToC105(mshopDockEsbCFTSG012001509ReqEntity);
            if (MessageConst.RETURN_CODE_S.equals(mshopDockEsbCFTSG012001509RespEntity.getRspSt())) {
                passwordResetValidationResponseEntity.setErrorCode(MessageConst.RETURN_CODE_0);
                passwordResetValidationResponseEntity.setErrorMsg(mshopDockEsbCFTSG012001509RespEntity.getRspMsg());
            } else {
                passwordResetValidationResponseEntity.setErrorCode(MessageConst.RETURN_CODE_2);
                passwordResetValidationResponseEntity.setErrorMsg(mshopDockEsbCFTSG012001509RespEntity.getRspMsg());
            }

            // 删除缓存
            cacheInterface.del(RedisKeyConst.CON_APP_CUST_APPLET_BASE_FUN_SERVER_TOKEN_KEY +
                    passwordResetValidationRequestEntity.getMchntNo() +
                    passwordResetValidationRequestEntity.getCustTokenId() + passwordResetValidationRequestEntity.getServerTokenId());

            // 随机字符串
            passwordResetValidationResponseEntity.setNonceStr(passwordResetValidationRequestEntity.getNonceStr());
            logger.info(passwordResetValidationResponseEntity.getErrorMsg());
            super.responseCommitSuccess(resp, request, passwordResetValidationResponseEntity.getPasswordResetValidationResponseEntityMap());
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000001);
        }
    }
    public static String bytesToHex(byte[] bytes) {
        StringBuilder result = new StringBuilder();
        for (byte b : bytes) {
            result.append(String.format("%02x", b));
        }
        return result.toString();
    }
    /**
     * @param request
     * @param resp
     * @发送手机验证码请求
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

            MshopDockEsbCFTSG012001510ReqEntity mshopDockEsbCFTSG012001510ReqEntity = new MshopDockEsbCFTSG012001510ReqEntity();
            //手机号
            mshopDockEsbCFTSG012001510ReqEntity.setPhone(sendVerificationCodeRequestEntity.getPhone());
            //设备号（用户id）
            mshopDockEsbCFTSG012001510ReqEntity.setDeviceNum(sendVerificationCodeRequestEntity.getDeviceNum());
            //坐席柜员号
            mshopDockEsbCFTSG012001510ReqEntity.setTellerNo(sendVerificationCodeRequestEntity.getTellerNo());
            //交易码
            mshopDockEsbCFTSG012001510ReqEntity.setTradeCode(sendVerificationCodeRequestEntity.getTradeCode());
            //设备型号
            mshopDockEsbCFTSG012001510ReqEntity.setDeviceType(appCustAppletConfig.getRemoteBankDeviceType());

            Object obj = cacheInterface.get(RedisKeyConst.CON_APP_CUST_APPLET_REMOTE_BANK_SESSION_INFO_KEY
                    + sendVerificationCodeRequestEntity.getMchntNo()
                    + sendVerificationCodeRequestEntity.getCustTokenId());
            if (obj != null) {
                Map<String, Object> mpSession = (Map<String, Object>) obj;
                //会话ID
                mshopDockEsbCFTSG012001510ReqEntity.setMMID((String) mpSession.get("MMID"));
                //会话日期
                mshopDockEsbCFTSG012001510ReqEntity.setMMDATE((String) mpSession.get("MMDATE"));
                //用户IP
                mshopDockEsbCFTSG012001510ReqEntity.setUSERIP((String) mpSession.get("USERIP"));
                //用户MAC
                mshopDockEsbCFTSG012001510ReqEntity.setUSERMAC((String) mpSession.get("USERMAC"));
                //柜员号
                mshopDockEsbCFTSG012001510ReqEntity.setUSERNUM((String) mpSession.get("USERNUM"));
                //机构号
                mshopDockEsbCFTSG012001510ReqEntity.setBRANHNO((String) mpSession.get("BRANHNO"));

                //延长一个小时
                cacheInterface.expire(RedisKeyConst.CON_APP_CUST_APPLET_REMOTE_BANK_SESSION_INFO_KEY
                        + sendVerificationCodeRequestEntity.getMchntNo()
                        + sendVerificationCodeRequestEntity.getCustTokenId(), RedisKeyConst.CON_APP_CUST_APPLET_REMOTE_BANK_SESSION_INFO_TIME_OUT);
            }else{
                mshopDockEsbCFTSG012001510ReqEntity.setMMID("");
                //会话日期
                mshopDockEsbCFTSG012001510ReqEntity.setMMDATE("");
            }

            MshopDockEsbCFTSG012001510RespEntity mshopDockEsbCFTSG012001510RespEntity = mshopDockEsbCFTSG0120015Interface.call10ToC1061(mshopDockEsbCFTSG012001510ReqEntity);

            if (MessageConst.RETURN_CODE_S.equals(mshopDockEsbCFTSG012001510RespEntity.getRspSt())) {
                sendVerificationCodeResponseEntity.setErrorCode(MessageConst.RETURN_CODE_0);
                sendVerificationCodeResponseEntity.setErrorMsg(mshopDockEsbCFTSG012001510RespEntity.getRspMsg());
            } else {
                sendVerificationCodeResponseEntity.setErrorCode(MessageConst.RETURN_CODE_2);
                sendVerificationCodeResponseEntity.setErrorMsg(mshopDockEsbCFTSG012001510RespEntity.getRspMsg());
            }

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
     * @param request
     * @param resp
     * @手机验证确认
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

            MshopDockEsbCFTSG012001511ReqEntity mshopDockEsbCFTSG012001511ReqEntity = new MshopDockEsbCFTSG012001511ReqEntity();
            //用户编写的验证码
            mshopDockEsbCFTSG012001511ReqEntity.setAuthCode(mobileVerificationConfirmationRequestEntity.getAuthCode());
            //设备号（用户id）
            mshopDockEsbCFTSG012001511ReqEntity.setDeviceNum(mobileVerificationConfirmationRequestEntity.getDeviceNum());
            //坐席柜员号
            mshopDockEsbCFTSG012001511ReqEntity.setTellerNo(mobileVerificationConfirmationRequestEntity.getTellerNo());
            //交易码
            mshopDockEsbCFTSG012001511ReqEntity.setTradeCode(mobileVerificationConfirmationRequestEntity.getTradeCode());
            //设备类型
            mshopDockEsbCFTSG012001511ReqEntity.setDeviceType(appCustAppletConfig.getRemoteBankDeviceType());

            Object obj = cacheInterface.get(RedisKeyConst.CON_APP_CUST_APPLET_REMOTE_BANK_SESSION_INFO_KEY
                    + mobileVerificationConfirmationRequestEntity.getMchntNo()
                    + mobileVerificationConfirmationRequestEntity.getCustTokenId());
            if (obj != null) {
                Map<String, Object> mpSession = (Map<String, Object>) obj;
                //会话ID
                mshopDockEsbCFTSG012001511ReqEntity.setMMID((String) mpSession.get("MMID"));
                //会话日期
                mshopDockEsbCFTSG012001511ReqEntity.setMMDATE((String) mpSession.get("MMDATE"));
                //用户IP
                mshopDockEsbCFTSG012001511ReqEntity.setUSERIP((String) mpSession.get("USERIP"));
                //用户MAC
                mshopDockEsbCFTSG012001511ReqEntity.setUSERMAC((String) mpSession.get("USERMAC"));
                //柜员号
                mshopDockEsbCFTSG012001511ReqEntity.setUSERNUM((String) mpSession.get("USERNUM"));
                //机构号
                mshopDockEsbCFTSG012001511ReqEntity.setBRANHNO((String) mpSession.get("BRANHNO"));

                //延长一个小时
                cacheInterface.expire(RedisKeyConst.CON_APP_CUST_APPLET_REMOTE_BANK_SESSION_INFO_KEY
                        + mobileVerificationConfirmationRequestEntity.getMchntNo()
                        + mobileVerificationConfirmationRequestEntity.getCustTokenId(), RedisKeyConst.CON_APP_CUST_APPLET_REMOTE_BANK_SESSION_INFO_TIME_OUT);
            }else{
                mshopDockEsbCFTSG012001511ReqEntity.setMMID("");
                //会话日期
                mshopDockEsbCFTSG012001511ReqEntity.setMMDATE("");
            }

            MshopDockEsbCFTSG012001511RespEntity mshopDockEsbCFTSG012001511RespEntity = mshopDockEsbCFTSG0120015Interface.call11ToC1062(mshopDockEsbCFTSG012001511ReqEntity);

            if (MessageConst.RETURN_CODE_S.equals(mshopDockEsbCFTSG012001511RespEntity.getRspSt())) {
                mobileVerificationConfirmationResponseEntity.setErrorCode(MessageConst.RETURN_CODE_0);
                mobileVerificationConfirmationResponseEntity.setErrorMsg(mshopDockEsbCFTSG012001511RespEntity.getRspMsg());
            } else {
                mobileVerificationConfirmationResponseEntity.setErrorCode(MessageConst.RETURN_CODE_2);
                mobileVerificationConfirmationResponseEntity.setErrorMsg(mshopDockEsbCFTSG012001511RespEntity.getRspMsg());
            }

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
     * @param request
     * @param resp
     * @交易信息确认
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

            MshopDockEsbCFTSG012001512ReqEntity mshopDockEsbCFTSG012001512ReqEntity = new MshopDockEsbCFTSG012001512ReqEntity();
            //信息是否有误
            mshopDockEsbCFTSG012001512ReqEntity.setIsSuccess(transactionInformationConfirmationRequestEntity.getIsSuccess());
            //设备号（用户id）
            mshopDockEsbCFTSG012001512ReqEntity.setDeviceNum(transactionInformationConfirmationRequestEntity.getDeviceNum());
            //坐席柜员号
            mshopDockEsbCFTSG012001512ReqEntity.setTellerNo(transactionInformationConfirmationRequestEntity.getTellerNo());
            //交易码
            mshopDockEsbCFTSG012001512ReqEntity.setTradeCode(transactionInformationConfirmationRequestEntity.getTradeCode());
            //设备类型
            mshopDockEsbCFTSG012001512ReqEntity.setDeviceType(appCustAppletConfig.getRemoteBankDeviceType());

            Object obj = cacheInterface.get(RedisKeyConst.CON_APP_CUST_APPLET_REMOTE_BANK_SESSION_INFO_KEY
                    + transactionInformationConfirmationRequestEntity.getMchntNo()
                    + transactionInformationConfirmationRequestEntity.getCustTokenId());
            if (obj != null) {
                Map<String, Object> mpSession = (Map<String, Object>) obj;
                //会话ID
                mshopDockEsbCFTSG012001512ReqEntity.setMMID((String) mpSession.get("MMID"));
                //会话日期
                mshopDockEsbCFTSG012001512ReqEntity.setMMDATE((String) mpSession.get("MMDATE"));
                //用户IP
                mshopDockEsbCFTSG012001512ReqEntity.setUSERIP((String) mpSession.get("USERIP"));
                //用户MAC
                mshopDockEsbCFTSG012001512ReqEntity.setUSERMAC((String) mpSession.get("USERMAC"));
                //柜员号
                mshopDockEsbCFTSG012001512ReqEntity.setUSERNUM((String) mpSession.get("USERNUM"));
                //机构号
                mshopDockEsbCFTSG012001512ReqEntity.setBRANHNO((String) mpSession.get("BRANHNO"));

                //延长一个小时
                cacheInterface.expire(RedisKeyConst.CON_APP_CUST_APPLET_REMOTE_BANK_SESSION_INFO_KEY
                        + transactionInformationConfirmationRequestEntity.getMchntNo()
                        + transactionInformationConfirmationRequestEntity.getCustTokenId(), RedisKeyConst.CON_APP_CUST_APPLET_REMOTE_BANK_SESSION_INFO_TIME_OUT);
            }else{
                mshopDockEsbCFTSG012001512ReqEntity.setMMID("");
                //会话日期
                mshopDockEsbCFTSG012001512ReqEntity.setMMDATE("");
            }

            MshopDockEsbCFTSG012001512RespEntity mshopDockEsbCFTSG012001512RespEntity = mshopDockEsbCFTSG0120015Interface.call12ToC107(mshopDockEsbCFTSG012001512ReqEntity);

            if (MessageConst.RETURN_CODE_S.equals(mshopDockEsbCFTSG012001512RespEntity.getRspSt())) {
                transactionInformationConfirmationResponseEntity.setErrorCode(MessageConst.RETURN_CODE_0);
                transactionInformationConfirmationResponseEntity.setErrorMsg(mshopDockEsbCFTSG012001512RespEntity.getRspMsg());
            } else {
                transactionInformationConfirmationResponseEntity.setErrorCode(MessageConst.RETURN_CODE_2);
                transactionInformationConfirmationResponseEntity.setErrorMsg(mshopDockEsbCFTSG012001512RespEntity.getRspMsg());
            }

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
     * @param request
     * @param resp
     * @签名信息确认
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

            MshopDockEsbCFTSG012001513ReqEntity mshopDockEsbCFTSG012001513ReqEntity = new MshopDockEsbCFTSG012001513ReqEntity();
            //签名base64
            String[] base64_1 = signatureInformationConfirmationRequestEntity.getSignBase64_1().split(",");
            mshopDockEsbCFTSG012001513ReqEntity.setSignBase64(base64_1[1] + signatureInformationConfirmationRequestEntity.getSignBase65_2());
            //设备号
            mshopDockEsbCFTSG012001513ReqEntity.setDeviceNum(signatureInformationConfirmationRequestEntity.getDeviceNum());
            //坐席柜员号
            mshopDockEsbCFTSG012001513ReqEntity.setTellerNo(signatureInformationConfirmationRequestEntity.getTellerNo());
            //交易码
            mshopDockEsbCFTSG012001513ReqEntity.setTradeCode(signatureInformationConfirmationRequestEntity.getTradeCode());
            //设备类型
            mshopDockEsbCFTSG012001513ReqEntity.setDeviceType(appCustAppletConfig.getRemoteBankDeviceType());

            Object obj = cacheInterface.get(RedisKeyConst.CON_APP_CUST_APPLET_REMOTE_BANK_SESSION_INFO_KEY
                    + signatureInformationConfirmationRequestEntity.getMchntNo()
                    + signatureInformationConfirmationRequestEntity.getCustTokenId());
            if (obj != null) {
                Map<String, Object> mpSession = (Map<String, Object>) obj;
                //会话ID
                mshopDockEsbCFTSG012001513ReqEntity.setMMID((String) mpSession.get("MMID"));
                //会话日期
                mshopDockEsbCFTSG012001513ReqEntity.setMMDATE((String) mpSession.get("MMDATE"));
                //用户IP
                mshopDockEsbCFTSG012001513ReqEntity.setUSERIP((String) mpSession.get("USERIP"));
                //用户MAC
                mshopDockEsbCFTSG012001513ReqEntity.setUSERMAC((String) mpSession.get("USERMAC"));
                //柜员号
                mshopDockEsbCFTSG012001513ReqEntity.setUSERNUM((String) mpSession.get("USERNUM"));
                //机构号
                mshopDockEsbCFTSG012001513ReqEntity.setBRANHNO((String) mpSession.get("BRANHNO"));

                //延长一个小时
                cacheInterface.expire(RedisKeyConst.CON_APP_CUST_APPLET_REMOTE_BANK_SESSION_INFO_KEY
                        + signatureInformationConfirmationRequestEntity.getMchntNo()
                        + signatureInformationConfirmationRequestEntity.getCustTokenId(), RedisKeyConst.CON_APP_CUST_APPLET_REMOTE_BANK_SESSION_INFO_TIME_OUT);
            }else{
                mshopDockEsbCFTSG012001513ReqEntity.setMMID("");
                //会话日期
                mshopDockEsbCFTSG012001513ReqEntity.setMMDATE("");
            }

            MshopDockEsbCFTSG012001513RespEntity mshopDockEsbCFTSG012001513RespEntity = mshopDockEsbCFTSG0120015Interface.call13ToC108(mshopDockEsbCFTSG012001513ReqEntity);

            if (MessageConst.RETURN_CODE_S.equals(mshopDockEsbCFTSG012001513RespEntity.getRspSt())) {
                signatureInformationConfirmationResponseEntity.setErrorCode(MessageConst.RETURN_CODE_0);
                signatureInformationConfirmationResponseEntity.setErrorMsg(mshopDockEsbCFTSG012001513RespEntity.getRspMsg());
            } else {
                signatureInformationConfirmationResponseEntity.setErrorCode(MessageConst.RETURN_CODE_2);
                signatureInformationConfirmationResponseEntity.setErrorMsg(mshopDockEsbCFTSG012001513RespEntity.getRspMsg());
            }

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
     * @param request
     * @param resp
     * @预约日期选择确认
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

            MshopDockEsbCFTSG012001518ReqEntity mshopDockEsbCFTSG012001518ReqEntity = new MshopDockEsbCFTSG012001518ReqEntity();
            Object obj = cacheInterface.get(RedisKeyConst.CON_APP_CUST_APPLET_REMOTE_BANK_SESSION_INFO_KEY
                    + dateAffirmRequestEntity.getMchntNo()
                    + dateAffirmRequestEntity.getCustTokenId());
            if (obj != null) {
                Map<String, Object> mpSession = (Map<String, Object>) obj;
                //会话ID
                mshopDockEsbCFTSG012001518ReqEntity.setMMID((String) mpSession.get("MMID"));
                //会话日期
                mshopDockEsbCFTSG012001518ReqEntity.setMMDATE((String) mpSession.get("MMDATE"));
                //用户IP
                mshopDockEsbCFTSG012001518ReqEntity.setUSERIP((String) mpSession.get("USERIP"));
                //用户MAC
                mshopDockEsbCFTSG012001518ReqEntity.setUSERMAC((String) mpSession.get("USERMAC"));
                //柜员号
                mshopDockEsbCFTSG012001518ReqEntity.setUSERNUM((String) mpSession.get("USERNUM"));
                //机构号
                mshopDockEsbCFTSG012001518ReqEntity.setBRANHNO((String) mpSession.get("BRANHNO"));
                //延长一个小时
                cacheInterface.expire(RedisKeyConst.CON_APP_CUST_APPLET_REMOTE_BANK_SESSION_INFO_KEY
                        + dateAffirmRequestEntity.getMchntNo()
                        + dateAffirmRequestEntity.getCustTokenId(), RedisKeyConst.CON_APP_CUST_APPLET_REMOTE_BANK_SESSION_INFO_TIME_OUT);
            }else{
                mshopDockEsbCFTSG012001518ReqEntity.setMMID("");
                //会话日期
                mshopDockEsbCFTSG012001518ReqEntity.setMMDATE("");
            }
            //预约时间
            mshopDockEsbCFTSG012001518ReqEntity.setBookDate(dateAffirmRequestEntity.getBookDate());
            //信息是否有误
            mshopDockEsbCFTSG012001518ReqEntity.setIsSuccess(dateAffirmRequestEntity.getIsSuccess());
            //设备号
            mshopDockEsbCFTSG012001518ReqEntity.setDeviceNum(dateAffirmRequestEntity.getDeviceNum());
            //坐席柜员号
            mshopDockEsbCFTSG012001518ReqEntity.setTellerNo(dateAffirmRequestEntity.getTellerNo());
            //交易码
            mshopDockEsbCFTSG012001518ReqEntity.setTradeCode(dateAffirmRequestEntity.getTradeCode());
            //设备类型
            mshopDockEsbCFTSG012001518ReqEntity.setDeviceType(appCustAppletConfig.getRemoteBankDeviceType());

            MshopDockEsbCFTSG012001518RespEntity mshopDockEsbCFTSG012001518RespEntity = mshopDockEsbCFTSG0120015Interface.call18ToC116(mshopDockEsbCFTSG012001518ReqEntity);
            if (MessageConst.RETURN_CODE_S.equals(mshopDockEsbCFTSG012001518RespEntity.getRspSt())) {
                dateAffirmResponseEntity.setErrorCode(MessageConst.RETURN_CODE_0);
                dateAffirmResponseEntity.setErrorMsg(mshopDockEsbCFTSG012001518RespEntity.getRspMsg());
            } else {
                dateAffirmResponseEntity.setErrorCode(MessageConst.RETURN_CODE_2);
                dateAffirmResponseEntity.setErrorMsg(mshopDockEsbCFTSG012001518RespEntity.getRspMsg());
            }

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
     * @param request
     * @param resp
     * @手机端选择时间段确认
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

            MshopDockEsbCFTSG012001519ReqEntity mshopDockEsbCFTSG012001519ReqEntity = new MshopDockEsbCFTSG012001519ReqEntity();
            Object obj = cacheInterface.get(RedisKeyConst.CON_APP_CUST_APPLET_REMOTE_BANK_SESSION_INFO_KEY
                    + dateAffirmByMobilePhoneRequestEntity.getMchntNo()
                    + dateAffirmByMobilePhoneRequestEntity.getCustTokenId());
            if (obj != null) {
                Map<String, Object> mpSession = (Map<String, Object>) obj;
                //会话ID
                mshopDockEsbCFTSG012001519ReqEntity.setMMID((String) mpSession.get("MMID"));
                //会话日期
                mshopDockEsbCFTSG012001519ReqEntity.setMMDATE((String) mpSession.get("MMDATE"));
                //用户IP
                mshopDockEsbCFTSG012001519ReqEntity.setUSERIP((String) mpSession.get("USERIP"));
                //用户MAC
                mshopDockEsbCFTSG012001519ReqEntity.setUSERMAC((String) mpSession.get("USERMAC"));
                //柜员号
                mshopDockEsbCFTSG012001519ReqEntity.setUSERNUM((String) mpSession.get("USERNUM"));
                //机构号
                mshopDockEsbCFTSG012001519ReqEntity.setBRANHNO((String) mpSession.get("BRANHNO"));

                //延长一个小时
                cacheInterface.expire(RedisKeyConst.CON_APP_CUST_APPLET_REMOTE_BANK_SESSION_INFO_KEY
                        + dateAffirmByMobilePhoneRequestEntity.getMchntNo()
                        + dateAffirmByMobilePhoneRequestEntity.getCustTokenId(), RedisKeyConst.CON_APP_CUST_APPLET_REMOTE_BANK_SESSION_INFO_TIME_OUT);
            }else{
                mshopDockEsbCFTSG012001519ReqEntity.setMMID("");
                //会话日期
                mshopDockEsbCFTSG012001519ReqEntity.setMMDATE("");
            }
            //预约时间段
            mshopDockEsbCFTSG012001519ReqEntity.setTimeRange(dateAffirmByMobilePhoneRequestEntity.getTimeRange());
            //信息是否有误
            mshopDockEsbCFTSG012001519ReqEntity.setIsSuccess(dateAffirmByMobilePhoneRequestEntity.getIsSuccess());
            //设备号
            mshopDockEsbCFTSG012001519ReqEntity.setDeviceNum(dateAffirmByMobilePhoneRequestEntity.getDeviceNum());
            //坐席柜员号
            mshopDockEsbCFTSG012001519ReqEntity.setTellerNo(dateAffirmByMobilePhoneRequestEntity.getTellerNo());
            //交易码
            mshopDockEsbCFTSG012001519ReqEntity.setTradeCode(dateAffirmByMobilePhoneRequestEntity.getTradeCode());
            //设备类型
            mshopDockEsbCFTSG012001519ReqEntity.setDeviceType(appCustAppletConfig.getRemoteBankDeviceType());

            MshopDockEsbCFTSG012001519RespEntity mshopDockEsbCFTSG012001519RespEntity = mshopDockEsbCFTSG0120015Interface.call19ToC117(mshopDockEsbCFTSG012001519ReqEntity);
            if (MessageConst.RETURN_CODE_S.equals(mshopDockEsbCFTSG012001519RespEntity.getRspSt())) {
                dateAffirmByMobilePhoneResponseEntity.setErrorCode(MessageConst.RETURN_CODE_0);
                dateAffirmByMobilePhoneResponseEntity.setErrorMsg(mshopDockEsbCFTSG012001519RespEntity.getRspMsg());
            } else {
                dateAffirmByMobilePhoneResponseEntity.setErrorCode(MessageConst.RETURN_CODE_2);
                dateAffirmByMobilePhoneResponseEntity.setErrorMsg(mshopDockEsbCFTSG012001519RespEntity.getRspMsg());
            }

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
     * @param request
     * @param resp
     * @客户端确认协议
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
            MshopDockEsbCFTSG012001505ReqEntity mshopDockEsbCFTSG012001505ReqEntity = new MshopDockEsbCFTSG012001505ReqEntity();

            Object obj = cacheInterface.get(RedisKeyConst.CON_APP_CUST_APPLET_REMOTE_BANK_SESSION_INFO_KEY
                    + clientAgreementAffirmRequestEntity.getMchntNo()
                    + clientAgreementAffirmRequestEntity.getCustTokenId());
            if (obj != null) {
                Map<String, Object> mpSession = (Map<String, Object>) obj;
                //会话ID
                mshopDockEsbCFTSG012001505ReqEntity.setMMID((String) mpSession.get("MMID"));
                //会话日期
                mshopDockEsbCFTSG012001505ReqEntity.setMMDATE((String) mpSession.get("MMDATE"));
                //用户IP
                mshopDockEsbCFTSG012001505ReqEntity.setUSERIP((String) mpSession.get("USERIP"));
                //用户MAC
                mshopDockEsbCFTSG012001505ReqEntity.setUSERMAC((String) mpSession.get("USERMAC"));
                //柜员号
                mshopDockEsbCFTSG012001505ReqEntity.setUSERNUM((String) mpSession.get("USERNUM"));
                //机构号
                mshopDockEsbCFTSG012001505ReqEntity.setBRANHNO((String) mpSession.get("BRANHNO"));
                //延长一个小时
                cacheInterface.expire(RedisKeyConst.CON_APP_CUST_APPLET_REMOTE_BANK_SESSION_INFO_KEY
                        + clientAgreementAffirmRequestEntity.getMchntNo()
                        + clientAgreementAffirmRequestEntity.getCustTokenId(), RedisKeyConst.CON_APP_CUST_APPLET_REMOTE_BANK_SESSION_INFO_TIME_OUT);

            }else{
                mshopDockEsbCFTSG012001505ReqEntity.setMMID("");
                //会话日期
                mshopDockEsbCFTSG012001505ReqEntity.setMMDATE("");
            }
            //设备类型
            mshopDockEsbCFTSG012001505ReqEntity.setDeviceType(appCustAppletConfig.getRemoteBankDeviceType());
            //设备号
            mshopDockEsbCFTSG012001505ReqEntity.setDeviceNum(clientAgreementAffirmRequestEntity.getDeviceNum());
            //坐席柜员号
            mshopDockEsbCFTSG012001505ReqEntity.setTellerNo(clientAgreementAffirmRequestEntity.getTellerNo());
            //交易码
            mshopDockEsbCFTSG012001505ReqEntity.setTradeCode(clientAgreementAffirmRequestEntity.getTradeCode());
            //队列号
            mshopDockEsbCFTSG012001505ReqEntity.setQueueNum(clientAgreementAffirmRequestEntity.getQueueNum());

            MshopDockEsbCFTSG012001505RespEntity mshopDockEsbCFTSG012001505RespEntity =
                    mshopDockEsbCFTSG0120015Interface.call05ToC101(mshopDockEsbCFTSG012001505ReqEntity);
            if (MessageConst.RETURN_CODE_S.equals(mshopDockEsbCFTSG012001505RespEntity.getRspSt())) {
                clientAgreementAffirmResponseEntity.setErrorCode(MessageConst.RETURN_CODE_0);
                clientAgreementAffirmResponseEntity.setErrorMsg(mshopDockEsbCFTSG012001505RespEntity.getRspMsg());
            } else {
                clientAgreementAffirmResponseEntity.setErrorCode(MessageConst.RETURN_CODE_2);
                clientAgreementAffirmResponseEntity.setErrorMsg(mshopDockEsbCFTSG012001505RespEntity.getRspMsg());
            }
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
     * @param request
     * @param resp
     * @账号信息确认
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

            MshopDockEsbCFTSG012001507ReqEntity mshopDockEsbCFTSG012001507ReqEntity = new MshopDockEsbCFTSG012001507ReqEntity();
            Object obj = cacheInterface.get(RedisKeyConst.CON_APP_CUST_APPLET_REMOTE_BANK_SESSION_INFO_KEY
                    + accnoAffirmRequestEntity.getMchntNo()
                    + accnoAffirmRequestEntity.getCustTokenId());
            if (obj != null) {
                Map<String, Object> mpSession = (Map<String, Object>) obj;
                //会话ID
                mshopDockEsbCFTSG012001507ReqEntity.setMMID((String) mpSession.get("MMID"));
                //会话日期
                mshopDockEsbCFTSG012001507ReqEntity.setMMDATE((String) mpSession.get("MMDATE"));
                //用户IP
                mshopDockEsbCFTSG012001507ReqEntity.setUSERIP((String) mpSession.get("USERIP"));
                //用户MAC
                mshopDockEsbCFTSG012001507ReqEntity.setUSERMAC((String) mpSession.get("USERMAC"));
                //柜员号
                mshopDockEsbCFTSG012001507ReqEntity.setUSERNUM((String) mpSession.get("USERNUM"));
                //机构号
                mshopDockEsbCFTSG012001507ReqEntity.setBRANHNO((String) mpSession.get("BRANHNO"));
                //延长一个小时
                cacheInterface.expire(RedisKeyConst.CON_APP_CUST_APPLET_REMOTE_BANK_SESSION_INFO_KEY
                        + accnoAffirmRequestEntity.getMchntNo()
                        + accnoAffirmRequestEntity.getCustTokenId(), RedisKeyConst.CON_APP_CUST_APPLET_REMOTE_BANK_SESSION_INFO_TIME_OUT);
            }else{
                mshopDockEsbCFTSG012001507ReqEntity.setMMID("");
                //会话日期
                mshopDockEsbCFTSG012001507ReqEntity.setMMDATE("");
            }
            //设备类型
            mshopDockEsbCFTSG012001507ReqEntity.setDeviceType(appCustAppletConfig.getRemoteBankDeviceType());
            //设备号
            mshopDockEsbCFTSG012001507ReqEntity.setDeviceNum(accnoAffirmRequestEntity.getDeviceNum());
            //坐席柜员号
            mshopDockEsbCFTSG012001507ReqEntity.setTellerNo(accnoAffirmRequestEntity.getTellerNo());
            //交易码
            mshopDockEsbCFTSG012001507ReqEntity.setTradeCode(accnoAffirmRequestEntity.getTradeCode());
            //列表展示字段值
            mshopDockEsbCFTSG012001507ReqEntity.setAccno(accnoAffirmRequestEntity.getAccno());
            //列表展示字段
            mshopDockEsbCFTSG012001507ReqEntity.setAccType(accnoAffirmRequestEntity.getAccType());
            //列表业务字段值
            mshopDockEsbCFTSG012001507ReqEntity.setSubAccno(accnoAffirmRequestEntity.getSubAccno());

            MshopDockEsbCFTSG012001507RespEntity mshopDockEsbCFTSG012001507RespEntity =
                    mshopDockEsbCFTSG0120015Interface.call07ToC103(mshopDockEsbCFTSG012001507ReqEntity);
            if (MessageConst.RETURN_CODE_S.equals(mshopDockEsbCFTSG012001507RespEntity.getRspSt())) {
                accnoAffirmResponseEntity.setErrorCode(MessageConst.RETURN_CODE_0);
                accnoAffirmResponseEntity.setErrorMsg(mshopDockEsbCFTSG012001507RespEntity.getRspMsg());
            } else {
                accnoAffirmResponseEntity.setErrorCode(MessageConst.RETURN_CODE_2);
                accnoAffirmResponseEntity.setErrorMsg(mshopDockEsbCFTSG012001507RespEntity.getRspMsg());
            }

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
     * @param request
     * @param resp
     * @业务信息选择确认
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


            MshopDockEsbCFTSG012001515ReqEntity mshopDockEsbCFTSG012001515ReqEntity = new MshopDockEsbCFTSG012001515ReqEntity();

            Object obj = cacheInterface.get(RedisKeyConst.CON_APP_CUST_APPLET_REMOTE_BANK_SESSION_INFO_KEY
                    + businessAffirmRequestEntity.getMchntNo()
                    + businessAffirmRequestEntity.getCustTokenId());
            if (obj != null) {
                Map<String, Object> mpSession = (Map<String, Object>) obj;
                //会话ID
                mshopDockEsbCFTSG012001515ReqEntity.setMMID((String) mpSession.get("MMID"));
                //会话日期
                mshopDockEsbCFTSG012001515ReqEntity.setMMDATE((String) mpSession.get("MMDATE"));
                //用户IP
                mshopDockEsbCFTSG012001515ReqEntity.setUSERIP((String) mpSession.get("USERIP"));
                //用户MAC
                mshopDockEsbCFTSG012001515ReqEntity.setUSERMAC((String) mpSession.get("USERMAC"));
                //柜员号
                mshopDockEsbCFTSG012001515ReqEntity.setUSERNUM((String) mpSession.get("USERNUM"));
                //机构号
                mshopDockEsbCFTSG012001515ReqEntity.setBRANHNO((String) mpSession.get("BRANHNO"));
                //延长一个小时
                cacheInterface.expire(RedisKeyConst.CON_APP_CUST_APPLET_REMOTE_BANK_SESSION_INFO_KEY
                        + businessAffirmRequestEntity.getMchntNo()
                        + businessAffirmRequestEntity.getCustTokenId(), RedisKeyConst.CON_APP_CUST_APPLET_REMOTE_BANK_SESSION_INFO_TIME_OUT);
            }else{
                mshopDockEsbCFTSG012001515ReqEntity.setMMID("");
                //会话日期
                mshopDockEsbCFTSG012001515ReqEntity.setMMDATE("");
            }
            //设备类型
            mshopDockEsbCFTSG012001515ReqEntity.setDeviceType(appCustAppletConfig.getRemoteBankDeviceType());
            //设备号
            mshopDockEsbCFTSG012001515ReqEntity.setDeviceNum(businessAffirmRequestEntity.getDeviceNum());
            //坐席柜员号
            mshopDockEsbCFTSG012001515ReqEntity.setTellerNo(businessAffirmRequestEntity.getTellerNo());
            //交易码
            mshopDockEsbCFTSG012001515ReqEntity.setTradeCode(businessAffirmRequestEntity.getTradeCode());
            //是否成功
            mshopDockEsbCFTSG012001515ReqEntity.setIsSuccess(businessAffirmRequestEntity.getIsSuccess());

            JSONObject jsonObject = JSON.parseObject((String) businessAffirmRequestEntity.getBusiList());
            List<MshopDockEsbCFTSG012001515InfoListReqEntity> infoList = jsonObject.getJSONArray("infoList").toJavaList(MshopDockEsbCFTSG012001515InfoListReqEntity.class);
            List<MshopDockEsbCFTSG012001515BusiListReqEntity> lstMshopDockEsbCFTSG012001515BusiListReqEntity = new ArrayList<>();
            MshopDockEsbCFTSG012001515BusiListReqEntity mshopDockEsbCFTSG012001515BusiListReqEntity = new MshopDockEsbCFTSG012001515BusiListReqEntity();
            mshopDockEsbCFTSG012001515BusiListReqEntity.setBusiValue(jsonObject.getString("busiValue"));
            mshopDockEsbCFTSG012001515BusiListReqEntity.setInfoList(infoList);
            //busiList
            lstMshopDockEsbCFTSG012001515BusiListReqEntity.add(mshopDockEsbCFTSG012001515BusiListReqEntity);
            mshopDockEsbCFTSG012001515ReqEntity.setBusiList(lstMshopDockEsbCFTSG012001515BusiListReqEntity);
            MshopDockEsbCFTSG012001515RespEntity mshopDockEsbCFTSG012001515RespEntity =
                    mshopDockEsbCFTSG0120015Interface.call15ToC110(mshopDockEsbCFTSG012001515ReqEntity);

            if (MessageConst.RETURN_CODE_S.equals(mshopDockEsbCFTSG012001515RespEntity.getRspSt())) {
                businessAffirmResponseEntity.setErrorCode(MessageConst.RETURN_CODE_0);
                businessAffirmResponseEntity.setErrorMsg(mshopDockEsbCFTSG012001515RespEntity.getRspMsg());
            } else {
                businessAffirmResponseEntity.setErrorCode(MessageConst.RETURN_CODE_2);
                businessAffirmResponseEntity.setErrorMsg(mshopDockEsbCFTSG012001515RespEntity.getRspMsg());
            }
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
     * @param request
     * @param resp
     * @用户输入信息确认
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

            MshopDockEsbCFTSG012001516ReqEntity mshopDockEsbCFTSG012001516ReqEntity = new MshopDockEsbCFTSG012001516ReqEntity();

            Object obj = cacheInterface.get(RedisKeyConst.CON_APP_CUST_APPLET_REMOTE_BANK_SESSION_INFO_KEY
                    + userMessageAffirmRequestEntity.getMchntNo()
                    + userMessageAffirmRequestEntity.getCustTokenId());
            if (obj != null) {
                Map<String, Object> mpSession = (Map<String, Object>) obj;
                //会话ID
                mshopDockEsbCFTSG012001516ReqEntity.setMMID((String) mpSession.get("MMID"));
                //会话日期
                mshopDockEsbCFTSG012001516ReqEntity.setMMDATE((String) mpSession.get("MMDATE"));
                //用户IP
                mshopDockEsbCFTSG012001516ReqEntity.setUSERIP((String) mpSession.get("USERIP"));
                //用户MAC
                mshopDockEsbCFTSG012001516ReqEntity.setUSERMAC((String) mpSession.get("USERMAC"));
                //柜员号
                mshopDockEsbCFTSG012001516ReqEntity.setUSERNUM((String) mpSession.get("USERNUM"));
                //机构号
                mshopDockEsbCFTSG012001516ReqEntity.setBRANHNO((String) mpSession.get("BRANHNO"));
                //延长一个小时
                cacheInterface.expire(RedisKeyConst.CON_APP_CUST_APPLET_REMOTE_BANK_SESSION_INFO_KEY
                        + userMessageAffirmRequestEntity.getMchntNo()
                        + userMessageAffirmRequestEntity.getCustTokenId(), RedisKeyConst.CON_APP_CUST_APPLET_REMOTE_BANK_SESSION_INFO_TIME_OUT);
            }else{
                mshopDockEsbCFTSG012001516ReqEntity.setMMID("");
                //会话日期
                mshopDockEsbCFTSG012001516ReqEntity.setMMDATE("");
            }
            //设备类型
            mshopDockEsbCFTSG012001516ReqEntity.setDeviceType(appCustAppletConfig.getRemoteBankDeviceType());
            //设备号
            mshopDockEsbCFTSG012001516ReqEntity.setDeviceNum(userMessageAffirmRequestEntity.getDeviceNum());
            //坐席柜员号
            mshopDockEsbCFTSG012001516ReqEntity.setTellerNo(userMessageAffirmRequestEntity.getTellerNo());
            //交易码
            mshopDockEsbCFTSG012001516ReqEntity.setTradeCode(userMessageAffirmRequestEntity.getTradeCode());
            //todo 待确认
//            JSONObject jsonObject = JSON.parseObject((String) userMessageAffirmRequestEntity.getInfoList());
//            List<MshopDockEsbCFTSG012001516InfoListReqEntity> infoList = jsonObject.getJSONArray("infoList").toJavaList(MshopDockEsbCFTSG012001516InfoListReqEntity.class);
//            List<MshopDockEsbCFTSG012001516InfoListReqEntity> infoList = new ArrayList<>();
//            MshopDockEsbCFTSG012001516InfoListReqEntity mshopDockEsbCFTSG012001516InfoListReqEntity = new MshopDockEsbCFTSG012001516InfoListReqEntity();
//            mshopDockEsbCFTSG012001516InfoListReqEntity.setKey(userMessageAffirmRequestEntity.getKey());
//            mshopDockEsbCFTSG012001516InfoListReqEntity.setValue(userMessageAffirmRequestEntity.getValue());
//            infoList.add(mshopDockEsbCFTSG012001516InfoListReqEntity);

            JSONArray objects = JSON.parseArray(userMessageAffirmRequestEntity.getInfoList());
            List<MshopDockEsbCFTSG012001516InfoListReqEntity> infoList = objects.toJavaList(MshopDockEsbCFTSG012001516InfoListReqEntity.class);


            //列表展示字段
            mshopDockEsbCFTSG012001516ReqEntity.setInfoList(infoList);
            //信息是否有误
            mshopDockEsbCFTSG012001516ReqEntity.setIsSuccess(userMessageAffirmRequestEntity.getIsSuccess());


            MshopDockEsbCFTSG012001516RespEntity mshopDockEsbCFTSG012001516RespEntity =
                    mshopDockEsbCFTSG0120015Interface.call16ToC111(mshopDockEsbCFTSG012001516ReqEntity);

            if (MessageConst.RETURN_CODE_S.equals(mshopDockEsbCFTSG012001516RespEntity.getRspSt())) {
                userMessageAffirmResponseEntity.setErrorCode(MessageConst.RETURN_CODE_0);
                userMessageAffirmResponseEntity.setErrorMsg(mshopDockEsbCFTSG012001516RespEntity.getRspMsg());
            } else {
                userMessageAffirmResponseEntity.setErrorCode(MessageConst.RETURN_CODE_2);
                userMessageAffirmResponseEntity.setErrorMsg(mshopDockEsbCFTSG012001516RespEntity.getRspMsg());
            }

            // 随机字符串
            userMessageAffirmResponseEntity.setNonceStr(userMessageAffirmRequestEntity.getNonceStr());
            logger.info(userMessageAffirmResponseEntity.getErrorMsg());
            super.responseCommitSuccess(resp, request, userMessageAffirmResponseEntity.getUserMessageAffirmResponseEntityMap());
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000001);
        }
    }
    public static void main(String[] args) {
        String  a = "[{\"key\":\"PhoeNum1\",\"value\":\"18704087999\"}]";

        JSONArray objects = JSON.parseArray(a);
        System.out.println(objects.toJSONString());
        List<MshopDockEsbCFTSG012001516InfoListReqEntity> mshopDockEsbCFTSG012001516InfoListReqEntities = objects.toJavaList(MshopDockEsbCFTSG012001516InfoListReqEntity.class);

        mshopDockEsbCFTSG012001516InfoListReqEntities.forEach(mshopDockEsbCFTSG012001516InfoListReqEntity -> {
            System.out.println(mshopDockEsbCFTSG012001516InfoListReqEntity.getKey());
        });
    }
    /**
     * @param request
     * @param resp
     * @营业网点选择数据确认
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

            MshopDockEsbCFTSG012001517ReqEntity mshopDockEsbCFTSG012001517ReqEntity = new MshopDockEsbCFTSG012001517ReqEntity();
            //设备类型
            mshopDockEsbCFTSG012001517ReqEntity.setDeviceType(appCustAppletConfig.getRemoteBankDeviceType());
            //设备号
            mshopDockEsbCFTSG012001517ReqEntity.setDeviceNum(branchAffirmRequestEntity.getDeviceNum());
            //坐席柜员号
            mshopDockEsbCFTSG012001517ReqEntity.setTellerNo(branchAffirmRequestEntity.getTellerNo());
            //交易码
            mshopDockEsbCFTSG012001517ReqEntity.setTradeCode(branchAffirmRequestEntity.getTradeCode());
            //机构号
            mshopDockEsbCFTSG012001517ReqEntity.setOrgNo(branchAffirmRequestEntity.getOrgNo());
            //机构名称
            mshopDockEsbCFTSG012001517ReqEntity.setOrgName(branchAffirmRequestEntity.getOrgName());
            //查询关键字
            mshopDockEsbCFTSG012001517ReqEntity.setKeyWords(branchAffirmRequestEntity.getKeyWords());
            //信息是否有误
            mshopDockEsbCFTSG012001517ReqEntity.setIsSuccess(branchAffirmRequestEntity.getIsSuccess());

            Object obj = cacheInterface.get(RedisKeyConst.CON_APP_CUST_APPLET_REMOTE_BANK_SESSION_INFO_KEY
                    + branchAffirmRequestEntity.getMchntNo()
                    + branchAffirmRequestEntity.getCustTokenId());
            if (obj != null) {
                Map<String, Object> mpSession = (Map<String, Object>) obj;
                //会话ID
                mshopDockEsbCFTSG012001517ReqEntity.setMMID((String) mpSession.get("MMID"));
                //会话日期
                mshopDockEsbCFTSG012001517ReqEntity.setMMDATE((String) mpSession.get("MMDATE"));
                //用户IP
                mshopDockEsbCFTSG012001517ReqEntity.setUSERIP((String) mpSession.get("USERIP"));
                //用户MAC
                mshopDockEsbCFTSG012001517ReqEntity.setUSERMAC((String) mpSession.get("USERMAC"));
                //柜员号
                mshopDockEsbCFTSG012001517ReqEntity.setUSERNUM((String) mpSession.get("USERNUM"));
                //机构号
                mshopDockEsbCFTSG012001517ReqEntity.setBRANHNO((String) mpSession.get("BRANHNO"));

                //延长一个小时
                cacheInterface.expire(RedisKeyConst.CON_APP_CUST_APPLET_REMOTE_BANK_SESSION_INFO_KEY
                        + branchAffirmRequestEntity.getMchntNo()
                        + branchAffirmRequestEntity.getCustTokenId(), RedisKeyConst.CON_APP_CUST_APPLET_REMOTE_BANK_SESSION_INFO_TIME_OUT);
            }else{
                mshopDockEsbCFTSG012001517ReqEntity.setMMID("");
                //会话日期
                mshopDockEsbCFTSG012001517ReqEntity.setMMDATE("");
            }

            MshopDockEsbCFTSG012001517RespEntity mshopDockEsbCFTSG012001517RespEntity =
                    mshopDockEsbCFTSG0120015Interface.call17ToC114(mshopDockEsbCFTSG012001517ReqEntity);


            if (MessageConst.RETURN_CODE_S.equals(mshopDockEsbCFTSG012001517RespEntity.getRspSt())) {
                branchAffirmResponseEntity.setErrorCode(MessageConst.RETURN_CODE_0);
                branchAffirmResponseEntity.setErrorMsg(mshopDockEsbCFTSG012001517RespEntity.getRspMsg());
            } else {
                branchAffirmResponseEntity.setErrorCode(MessageConst.RETURN_CODE_2);
                branchAffirmResponseEntity.setErrorMsg(mshopDockEsbCFTSG012001517RespEntity.getRspMsg());
            }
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
     * @param request
     * @param resp
     * @营业执照信息确认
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
                MshopDockEsbCFTSG012001520ReqEntity mshopDockEsbCFTSG012001520ReqEntity = new MshopDockEsbCFTSG012001520ReqEntity();
                //统一社会信用代码
                mshopDockEsbCFTSG012001520ReqEntity.setRegistNo(bussinessLicenseConfirmRequestEntity.getRegistNo());
                //证照编号
                //企业名称
                mshopDockEsbCFTSG012001520ReqEntity.setFirmName(bussinessLicenseConfirmRequestEntity.getFirmName());
                //类型
                mshopDockEsbCFTSG012001520ReqEntity.setBusiType(bussinessLicenseConfirmRequestEntity.getBusiType());
                //住所
                mshopDockEsbCFTSG012001520ReqEntity.setResidence(bussinessLicenseConfirmRequestEntity.getResidence());
                //法定代表人
                mshopDockEsbCFTSG012001520ReqEntity.setLegalRep(bussinessLicenseConfirmRequestEntity.getLegalRep());
                //注册资本
                //成立日期
                mshopDockEsbCFTSG012001520ReqEntity.setEstabDate(bussinessLicenseConfirmRequestEntity.getEstabDate());
                //营业期限
                //经营范围
                mshopDockEsbCFTSG012001520ReqEntity.setBusiScope(bussinessLicenseConfirmRequestEntity.getBusiScope());
                //登记机关
                //发证日期
                //营业执照照片（前）
                String befBase64 = compress(1800, bussinessLicenseConfirmRequestEntity.getBefBase64_1()+ bussinessLicenseConfirmRequestEntity.getBefBase64_2());
                mshopDockEsbCFTSG012001520ReqEntity.setBefBase64(befBase64);
                //设备类型
                mshopDockEsbCFTSG012001520ReqEntity.setDeviceType(appCustAppletConfig.getRemoteBankDeviceType());
                //设备号（用户id）
                mshopDockEsbCFTSG012001520ReqEntity.setDeviceNum(bussinessLicenseConfirmRequestEntity.getDeviceNum());
                //坐席柜员号
                mshopDockEsbCFTSG012001520ReqEntity.setTellerNo(bussinessLicenseConfirmRequestEntity.getTellerNo());
                //交易码
                mshopDockEsbCFTSG012001520ReqEntity.setTradeCode(bussinessLicenseConfirmRequestEntity.getTradeCode());
            Object obj = cacheInterface.get(RedisKeyConst.CON_APP_CUST_APPLET_REMOTE_BANK_SESSION_INFO_KEY
                    + bussinessLicenseConfirmRequestEntity.getMchntNo()
                    + bussinessLicenseConfirmRequestEntity.getCustTokenId());
            if (obj != null) {
                Map<String, Object> mpSession = (Map<String, Object>) obj;
                //会话ID
                mshopDockEsbCFTSG012001520ReqEntity.setMMID((String) mpSession.get("MMID"));
                //会话日期
                mshopDockEsbCFTSG012001520ReqEntity.setMMDATE((String) mpSession.get("MMDATE"));
                //用户IP
                mshopDockEsbCFTSG012001520ReqEntity.setUSERIP((String) mpSession.get("USERIP"));
                //用户MAC
                mshopDockEsbCFTSG012001520ReqEntity.setUSERMAC((String) mpSession.get("USERMAC"));
                //柜员号
                mshopDockEsbCFTSG012001520ReqEntity.setUSERNUM((String) mpSession.get("USERNUM"));
                //机构号
                mshopDockEsbCFTSG012001520ReqEntity.setBRANHNO((String) mpSession.get("BRANHNO"));

                //延长一个小时
                cacheInterface.expire(RedisKeyConst.CON_APP_CUST_APPLET_REMOTE_BANK_SESSION_INFO_KEY
                        + bussinessLicenseConfirmRequestEntity.getMchntNo()
                        + bussinessLicenseConfirmRequestEntity.getCustTokenId(), RedisKeyConst.CON_APP_CUST_APPLET_REMOTE_BANK_SESSION_INFO_TIME_OUT);
            }else{
                mshopDockEsbCFTSG012001520ReqEntity.setMMID("");
                //会话日期
                mshopDockEsbCFTSG012001520ReqEntity.setMMDATE("");
            }
                //调用esb传入识别后信息
                MshopDockEsbCFTSG012001520RespEntity mshopDockEsbCFTSG012001520RespEntity =
                        mshopDockEsbCFTSG0120015Interface.call20ToC112(mshopDockEsbCFTSG012001520ReqEntity);

                if (MessageConst.RETURN_CODE_S.equals(mshopDockEsbCFTSG012001520RespEntity.getRspSt())) {
                    bussinessLicenseConfirmResponseEntity.setErrorCode(MessageConst.RETURN_CODE_0);
                    bussinessLicenseConfirmResponseEntity.setErrorMsg(mshopDockEsbCFTSG012001520RespEntity.getRspMsg());
                } else {
                    //ocr调用失败
                    bussinessLicenseConfirmResponseEntity.setErrorCode(MessageConst.RETURN_MSG_2000130011);
                    bussinessLicenseConfirmResponseEntity.setErrorMsg(mshopDockEsbCFTSG012001520RespEntity.getRspMsg());
                }
//            }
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
     * @param request
     * @param resp
     * @远程银行会话信息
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

            Map<String, String> conAppCustAppletRemoteBankSessionInfoValue = new HashMap<>();
            conAppCustAppletRemoteBankSessionInfoValue.put("MMID", remoteBankSessionInfoRequestEntity.getMMID());
            conAppCustAppletRemoteBankSessionInfoValue.put("MMDATE", remoteBankSessionInfoRequestEntity.getMMDATE());
            conAppCustAppletRemoteBankSessionInfoValue.put("USERIP", remoteBankSessionInfoRequestEntity.getUSERIP());
            conAppCustAppletRemoteBankSessionInfoValue.put("USERMAC", remoteBankSessionInfoRequestEntity.getUSERMAC());
            conAppCustAppletRemoteBankSessionInfoValue.put("USERNUM", remoteBankSessionInfoRequestEntity.getUSERNUM());
            conAppCustAppletRemoteBankSessionInfoValue.put("BRANHNO", remoteBankSessionInfoRequestEntity.getBRANHNO());

            cacheInterface.set(RedisKeyConst.CON_APP_CUST_APPLET_REMOTE_BANK_SESSION_INFO_KEY
                            + remoteBankSessionInfoRequestEntity.getMchntNo()
                            + remoteBankSessionInfoRequestEntity.getCustTokenId(),
                    conAppCustAppletRemoteBankSessionInfoValue,
                    RedisKeyConst.CON_APP_CUST_APPLET_REMOTE_BANK_SESSION_INFO_TIME_OUT);
            remoteBankSessionInfoResponseEntity.setErrorCode(MessageConst.RETURN_CODE_0);
            remoteBankSessionInfoResponseEntity.setErrorMsg(MessageConst.RETURN_MSG_2000000004);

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
            MshopDockEsbCFTSG012001525ReqEntity mshopDockEsbCFTSG012001525ReqEntity = new MshopDockEsbCFTSG012001525ReqEntity();
            mshopDockEsbCFTSG012001525ReqEntity.setEVENTTYPE(enterOutRoomCallbackRequestEntity.getEventType());
            mshopDockEsbCFTSG012001525ReqEntity.setUSERID(enterOutRoomCallbackRequestEntity.getUserId());
            mshopDockEsbCFTSG012001525ReqEntity.setROOMID(enterOutRoomCallbackRequestEntity.getRoomId());
            mshopDockEsbCFTSG012001525ReqEntity.setROLE(enterOutRoomCallbackRequestEntity.getRole());
            mshopDockEsbCFTSG012001525ReqEntity.setREASON(enterOutRoomCallbackRequestEntity.getReason());
            Object obj = cacheInterface.get(RedisKeyConst.CON_APP_CUST_APPLET_REMOTE_BANK_SESSION_INFO_KEY
                    + enterOutRoomCallbackRequestEntity.getMchntNo()
                    + enterOutRoomCallbackRequestEntity.getCustTokenId());
            if (obj != null) {
                Map<String, Object> mpSession = (Map<String, Object>) obj;
                //会话ID
                mshopDockEsbCFTSG012001525ReqEntity.setMMID((String) mpSession.get("MMID"));
                //会话日期
                mshopDockEsbCFTSG012001525ReqEntity.setMMDATE((String) mpSession.get("MMDATE"));
                //用户IP
                mshopDockEsbCFTSG012001525ReqEntity.setUSERIP((String) mpSession.get("USERIP"));
                //用户MAC
                mshopDockEsbCFTSG012001525ReqEntity.setUSERMAC((String) mpSession.get("USERMAC"));
                //柜员号
                mshopDockEsbCFTSG012001525ReqEntity.setUSERNUM((String) mpSession.get("USERNUM"));
                //机构号
                mshopDockEsbCFTSG012001525ReqEntity.setBRANHNO((String) mpSession.get("BRANHNO"));

                //延长一个小时
                cacheInterface.expire(RedisKeyConst.CON_APP_CUST_APPLET_REMOTE_BANK_SESSION_INFO_KEY
                        + enterOutRoomCallbackRequestEntity.getMchntNo()
                        + enterOutRoomCallbackRequestEntity.getCustTokenId(), RedisKeyConst.CON_APP_CUST_APPLET_REMOTE_BANK_SESSION_INFO_TIME_OUT);
            }else{
                mshopDockEsbCFTSG012001525ReqEntity.setMMID("");
                //会话日期
                mshopDockEsbCFTSG012001525ReqEntity.setMMDATE("");
            }

            MshopDockEsbCFTSG012001525RespEntity mshopDockEsbCFTSG012001525RespEntity = mshopDockEsbCFTSG0120015Interface.call25ToCFTS010(mshopDockEsbCFTSG012001525ReqEntity);
            if (MessageConst.RETURN_CODE_S.equals(mshopDockEsbCFTSG012001525RespEntity.getRspSt())) {
                enterOutRoomCallbackResponseEntity.setErrorCode(MessageConst.RETURN_CODE_0);
                enterOutRoomCallbackResponseEntity.setErrorMsg(mshopDockEsbCFTSG012001525RespEntity.getRspMsg());
            } else {
                enterOutRoomCallbackResponseEntity.setErrorCode(MessageConst.RETURN_CODE_2);
                enterOutRoomCallbackResponseEntity.setErrorMsg(mshopDockEsbCFTSG012001525RespEntity.getRspMsg());
            }
            // 随机字符串
            enterOutRoomCallbackResponseEntity.setNonceStr(enterOutRoomCallbackRequestEntity.getNonceStr());
            logger.info(enterOutRoomCallbackResponseEntity.getErrorMsg());
            super.responseCommitSuccess(resp, request, enterOutRoomCallbackResponseEntity.getEnterOutRoomCallbackResponseEntityMap());        } catch (Exception e) {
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
            MshopDockEsbOSTPM012001002ReqEntity mshopDockEsbOSTPM012001002ReqEntity = new MshopDockEsbOSTPM012001002ReqEntity();
            //渠道号
            mshopDockEsbOSTPM012001002ReqEntity.setChannel("MSHOP");
            //ocr识别类型
            mshopDockEsbOSTPM012001002ReqEntity.setOcrType("business");
            //图片base64
            mshopDockEsbOSTPM012001002ReqEntity.setImage(bussinessInfoDistBackRequestEntity.getBefBase64_1()
                    + bussinessInfoDistBackRequestEntity.getBefBase64_2());

            //流水号
            mshopDockEsbOSTPM012001002ReqEntity.setTradingFlowNo(super.getKey0_Z(64));

            //ocr识别调用
            MshopDockEsbOSTPM012001002RespEntity mshopDockEsbOSTPM012001002RespEntity =
                    mshopDockEsbOSTPM0120010Interface.call02ToOcr03(mshopDockEsbOSTPM012001002ReqEntity);
            if (!MessageConst.RETURN_CODE_S.equals(mshopDockEsbOSTPM012001002RespEntity.getRspSt())) {
                bussinessInfoDistBackResponseEntity.setErrorCode(MessageConst.RETURN_CODE_2);
                bussinessInfoDistBackResponseEntity.setErrorMsg(mshopDockEsbOSTPM012001002RespEntity.getRspMsg());
            } else {
                //识别成功操作
                MshopDockEsbOSTPM012001002DataRespEntity mshopDockEsbOSTPM012001002DataRespEntity = mshopDockEsbOSTPM012001002RespEntity.getMshopDockEsbOSTPM012001002DataRespEntity();
                MshopDockEsbOSTPM012001002ResultRespEntity mshopDockEsbOSTPM012001002ResultRespEntity = mshopDockEsbOSTPM012001002DataRespEntity.getMshopDockEsbOSTPM012001002ResultRespEntity();
                MshopDockEsbOSTPM012001002FlagsRespEntity mshopDockEsbOSTPM012001002FlagsRespEntity = mshopDockEsbOSTPM012001002ResultRespEntity.getMshopDockEsbOSTPM012001002FlagsRespEntity();
                MshopDockEsbOSTPM012001002BookRespEntity book = mshopDockEsbOSTPM012001002FlagsRespEntity.getMshopDockEsbOSTPM012001002BookRespEntity();
//                MshopDockEsbCFTSG012001520ReqEntity mshopDockEsbCFTSG012001520ReqEntity = new MshopDockEsbCFTSG012001520ReqEntity();
                //统一社会信用代码
                bussinessInfoDistBackResponseEntity.setRegistNo(book.getCreditCode());
                //证照编号
                //企业名称
                bussinessInfoDistBackResponseEntity.setFirmName(book.getBusinessName());
                //类型
                bussinessInfoDistBackResponseEntity.setBusiType(book.getBusinessType());
                //住所
                bussinessInfoDistBackResponseEntity.setResidence(book.getAddress());
                //法定代表人
                bussinessInfoDistBackResponseEntity.setFirmName(book.getCorporation());
                //注册资本
                //成立日期
                bussinessInfoDistBackResponseEntity.setEstabDate(book.getFoundedDate());
                //营业期限
                //经营范围
                bussinessInfoDistBackResponseEntity.setBusiScope(book.getBusinessScope());
                //登记机关
                //发证日期
                //营业执照照片（前）
//                bussinessInfoDistBackResponseEntity.setBefBase64(mshopDockEsbOSTPM012001002ReqEntity.getImage());

                //调用esb传入识别后信息
//                MshopDockEsbCFTSG012001520RespEntity mshopDockEsbCFTSG012001520RespEntity =
//                        mshopDockEsbCFTSG0120015Interface.call20ToC112(mshopDockEsbCFTSG012001520ReqEntity);
//
//                if (MessageConst.RETURN_CODE_S.equals(mshopDockEsbCFTSG012001520RespEntity.getRspSt())) {
//                    bussinessInfoDistBackResponseEntity.setErrorCode(MessageConst.RETURN_CODE_0);
//                    bussinessInfoDistBackResponseEntity.setErrorMsg(mshopDockEsbCFTSG012001520RespEntity.getRspMsg());
//                } else {
//                    //ocr调用失败
//                    bussinessInfoDistBackResponseEntity.setErrorCode(MessageConst.RETURN_MSG_2000130011);
//                    bussinessInfoDistBackResponseEntity.setErrorMsg(mshopDockEsbOSTPM012001002RespEntity.getRspMsg());
//                }
            }

            // 随机字符串
            bussinessInfoDistBackResponseEntity.setNonceStr(bussinessInfoDistBackRequestEntity.getNonceStr());
            bussinessInfoDistBackResponseEntity.setErrorCode(MessageConst.RETURN_CODE_0);
            bussinessInfoDistBackResponseEntity.setErrorMsg(mshopDockEsbOSTPM012001002RespEntity.getRspMsg());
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
            MshopDockEsbBSSS013000608ReqEntity mshopDockEsbBSSS013000608ReqEntity = new MshopDockEsbBSSS013000608ReqEntity();
            if (!super.isEmpty(bussinessNetworkInfoListRequestEntity.getBranchName())){
                mshopDockEsbBSSS013000608ReqEntity.setBRANCHNAME(bussinessNetworkInfoListRequestEntity.getBranchName());
            }
            mshopDockEsbBSSS013000608ReqEntity.setGPSCOORLATI(bussinessNetworkInfoListRequestEntity.getLatiCoorGps());
            mshopDockEsbBSSS013000608ReqEntity.setGPSCOORLONG(bussinessNetworkInfoListRequestEntity.getLongCoorGps());
            Object obj = cacheInterface.get(RedisKeyConst.CON_APP_CUST_APPLET_REMOTE_BANK_SESSION_INFO_KEY
                    + bussinessNetworkInfoListRequestEntity.getMchntNo()
                    + bussinessNetworkInfoListRequestEntity.getCustTokenId());
            if (obj != null) {
                //延长一个小时
                cacheInterface.expire(RedisKeyConst.CON_APP_CUST_APPLET_REMOTE_BANK_SESSION_INFO_KEY
                        + bussinessNetworkInfoListRequestEntity.getMchntNo()
                        + bussinessNetworkInfoListRequestEntity.getCustTokenId(), RedisKeyConst.CON_APP_CUST_APPLET_REMOTE_BANK_SESSION_INFO_TIME_OUT);
            }
            MshopDockEsbBSSS013000608RespEntity mshopDockEsbBSSS013000608RespEntity = mshopDockEsbBSSS0130006Interface.call08ToYGCR008(mshopDockEsbBSSS013000608ReqEntity);
            if (MessageConst.RETURN_CODE_S.equals(mshopDockEsbBSSS013000608RespEntity.getRspSt())) {
                bussinessNetworkInfoListResponseEntity.setErrorCode(MessageConst.RETURN_CODE_0);
                bussinessNetworkInfoListResponseEntity.setErrorMsg(bussinessNetworkInfoListResponseEntity.getErrorMsg());
                bussinessNetworkInfoListResponseEntity.setBranchInfoList(mshopDockEsbBSSS013000608RespEntity.getLstMshopDockEsbBSSS013000608ListRespEntity());
            } else {
                bussinessNetworkInfoListResponseEntity.setErrorCode(MessageConst.RETURN_MSG_2000000002);
                bussinessNetworkInfoListResponseEntity.setErrorMsg(bussinessNetworkInfoListResponseEntity.getErrorMsg());
            }
            // 随机字符串
            bussinessNetworkInfoListResponseEntity.setNonceStr(bussinessNetworkInfoListResponseEntity.getNonceStr());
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
            MshopDockEsbCFTSC022002302ReqEntity mshopDockEsbCFTSC022002302ReqEntity = new MshopDockEsbCFTSC022002302ReqEntity();
            Object obj = cacheInterface.get(RedisKeyConst.CON_APP_CUST_APPLET_REMOTE_BANK_SESSION_INFO_KEY
                    + customerQueueCancelRequestEntity.getMchntNo()
                    + customerQueueCancelRequestEntity.getCustTokenId());
            if (obj != null) {
                Map<String, Object> mpSession = (Map<String, Object>) obj;
                //会话ID
                mshopDockEsbCFTSC022002302ReqEntity.setMMID((String) mpSession.get("MMID"));
                //会话日期
                mshopDockEsbCFTSC022002302ReqEntity.setMMDATE((String) mpSession.get("MMDATE"));
                //用户IP
                mshopDockEsbCFTSC022002302ReqEntity.setUSERIP((String) mpSession.get("USERIP"));
                //用户MAC
                mshopDockEsbCFTSC022002302ReqEntity.setUSERMAC((String) mpSession.get("USERMAC"));
                //柜员号
                mshopDockEsbCFTSC022002302ReqEntity.setUSERNUM((String) mpSession.get("USERNUM"));
                //机构号
                mshopDockEsbCFTSC022002302ReqEntity.setBRANHNO((String) mpSession.get("BRANHNO"));
            }
            mshopDockEsbCFTSC022002302ReqEntity.setDeviceNum(customerQueueCancelRequestEntity.getDeviceNum());
            mshopDockEsbCFTSC022002302ReqEntity.setQueueDate(customerQueueCancelRequestEntity.getQueueDate());
            mshopDockEsbCFTSC022002302ReqEntity.setQueueNum(customerQueueCancelRequestEntity.getQueueNum());
            mshopDockEsbCFTSC022002302ReqEntity.setDeviceType(appCustAppletConfig.getRemoteBankDeviceType());
            MshopDockEsbCFTSC022002302RespEntity mshopDockEsbCFTSC022002302RespEntity = mshopDockEsbCFTSC0220023Interface.call02ToCFTS003(mshopDockEsbCFTSC022002302ReqEntity);
            if (MessageConst.RETURN_CODE_S.equals(mshopDockEsbCFTSC022002302RespEntity.getRspSt())){
                customerQueueCancelResponseEntity.setErrorCode(MessageConst.RETURN_CODE_0);
                customerQueueCancelResponseEntity.setErrorMsg(mshopDockEsbCFTSC022002302RespEntity.getRspMsg());
            }else {
                customerQueueCancelResponseEntity.setErrorCode(MessageConst.RETURN_CODE_2);
                customerQueueCancelResponseEntity.setErrorMsg(mshopDockEsbCFTSC022002302RespEntity.getRspMsg());
            }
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
            Object obj = cacheInterface.get(RedisKeyConst.CON_APP_CUST_APPLET_REMOTE_BANK_SESSION_INFO_KEY
                    + getServiceListQueryRequestEntity.getMchntNo()
                    + getServiceListQueryRequestEntity.getCustTokenId());

            MshopDockEsbCFTSC023002002ReqEntity mshopDockEsbCFTSC023002002ReqEntity = new MshopDockEsbCFTSC023002002ReqEntity();
            if (obj != null) {
                Map<String, Object> mpSession = (Map<String, Object>) obj;
                //会话ID
                mshopDockEsbCFTSC023002002ReqEntity.setMMID((String) mpSession.get("MMID"));
                //会话日期
                mshopDockEsbCFTSC023002002ReqEntity.setMMDATE((String) mpSession.get("MMDATE"));
                //用户IP
                mshopDockEsbCFTSC023002002ReqEntity.setUSERIP((String) mpSession.get("USERIP"));
                //用户MAC
                mshopDockEsbCFTSC023002002ReqEntity.setUSERMAC((String) mpSession.get("USERMAC"));
                //柜员号
                mshopDockEsbCFTSC023002002ReqEntity.setUSERNUM((String) mpSession.get("USERNUM"));
                //机构号
                mshopDockEsbCFTSC023002002ReqEntity.setBRANHNO((String) mpSession.get("BRANHNO"));

                //延长一个小时
                cacheInterface.expire(RedisKeyConst.CON_APP_CUST_APPLET_REMOTE_BANK_SESSION_INFO_KEY
                        + getServiceListQueryRequestEntity.getMchntNo()
                        + getServiceListQueryRequestEntity.getCustTokenId(), RedisKeyConst.CON_APP_CUST_APPLET_REMOTE_BANK_SESSION_INFO_TIME_OUT);
            }else{
                mshopDockEsbCFTSC023002002ReqEntity.setMMID("");
                //会话日期
                mshopDockEsbCFTSC023002002ReqEntity.setMMDATE("");
            }
            mshopDockEsbCFTSC023002002ReqEntity.setTranChannel(getServiceListQueryRequestEntity.getTranChannel());
            MshopDockEsbCFTSC023002002RespEntity mshopDockEsbCFTSC023002002RespEntity = mshopDockEsbCFTSC0230020Interface.call02ToCFTS001(mshopDockEsbCFTSC023002002ReqEntity);
            if (MessageConst.RETURN_CODE_S.equals(mshopDockEsbCFTSC023002002RespEntity.getRspSt())){
                getServiceListQueryResponseEntity.setErrorCode(MessageConst.RETURN_CODE_0);
                getServiceListQueryResponseEntity.setErrorMsg(mshopDockEsbCFTSC023002002RespEntity.getRspMsg());
                List<MshopDockEsbCFTSC023002002ListRespEntity> lstMshopDockEsbCFTSC023002002ListRespEntity = mshopDockEsbCFTSC023002002RespEntity.getLstMshopDockEsbCFTSC023002002ListRespEntity();
                Map<String, List<Map<String,String>>> map = new HashMap<>();
                if (lstMshopDockEsbCFTSC023002002ListRespEntity.size() > 0){
                    for (MshopDockEsbCFTSC023002002ListRespEntity entity: lstMshopDockEsbCFTSC023002002ListRespEntity) {
                        String[] tranName = entity.getTranName().replaceAll("\\s*|\t|\r|\n", "").split("!!");
                        if (map.containsKey(tranName[0])){
                            List<Map<String, String>> maps = map.get(tranName[0]);
                            Map<String,String> map1 = new HashMap<>();
                            map1.put("tranName", tranName[1]);
                            map1.put("tranCode", entity.getTranCode());
                            map1.put("remark", entity.getRemark());
                            map1.put("text1", getRedInfo(entity.getTranCode() + "1"));
                            map1.put("text2", getRedInfo(entity.getTranCode() + "2"));
                            //map1.put("text3", getRedInfo(entity.getTranCode() + "3"));
                            map1.put("isOnline", "N".equals(getRedInfo(entity.getTranCode())) ? "N" :"Y");
                            maps.add(map1);
                            map.put(tranName[0], maps);

                        }else{
                            Map<String,String> map2 = new HashMap<>();
                            map2.put("tranName", tranName[1]);
                            map2.put("tranCode", entity.getTranCode());
                            map2.put("remark", entity.getRemark());
                            map2.put("text1", getRedInfo(entity.getTranCode() + "1"));
                            map2.put("text2", getRedInfo(entity.getTranCode() + "2"));
                            //map2.put("text3", getRedInfo(entity.getTranCode() + "3"));
                            map2.put("isOnline", "N".equals(getRedInfo(entity.getTranCode())) ? "N" :"Y");
                            List<Map<String,String>> list1 = new ArrayList<>();
                            list1.add(map2);
                            map.put(tranName[0], list1);
                        }

                    }
                }
                //getServiceListQueryResponseEntity.setServiceList(mshopDockEsbCFTSC023002002RespEntity.getLstMshopDockEsbCFTSC023002002ListRespEntity());
                getServiceListQueryResponseEntity.setServiceList(map);
            }else {
                getServiceListQueryResponseEntity.setErrorCode(MessageConst.RETURN_CODE_2);
                getServiceListQueryResponseEntity.setErrorMsg(mshopDockEsbCFTSC023002002RespEntity.getRspMsg());
            }
            // 随机字符串
            getServiceListQueryResponseEntity.setNonceStr(getServiceListQueryRequestEntity.getNonceStr());
            logger.info(getServiceListQueryResponseEntity.getErrorMsg());
            super.responseCommitSuccess(resp, request, getServiceListQueryResponseEntity.getGetServiceListQueryResponseEntityMap());
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000001);
        }
    }

    /**
     * @营业时间段查询
     * @param request
     * @param resp
     */
    @RequestMapping(value = "/getBusinessHours/", method = RequestMethod.POST)
    public void getBusinessHours(HttpServletRequest request, HttpServletResponse resp) {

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
            GetBusinessHoursRequestEntity getBusinessHoursRequestEntity = GetBusinessHoursRequestEntity.getGetBusinessHoursRequestEntity(appCustAppletConfig.getAppKey(), reqMap);

            // 应答报文
            GetBusinessHoursResponseEntity getBusinessHoursResponseEntity = new GetBusinessHoursResponseEntity();

            // 校验请求重复
            if (cacheInterface.checkToken(getBusinessHoursRequestEntity.getNonceStr())) {
                logger.info(MessageConst.RETURN_MSG_0000000003);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000003);
                return;
            }

            // 请求报文是否合法校验
            if (!appCustAppletConfig.getMchntNo().equals(getBusinessHoursRequestEntity.getMchntNo())) {
                logger.info(MessageConst.RETURN_MSG_1000000023);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_1000000023);
                return;
            }

            // 请求报文非空字段校验
            if (!getBusinessHoursRequestEntity.checkIsEmpty()) {
                logger.info(getBusinessHoursRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000006, getBusinessHoursResponseEntity.getGetBusinessHoursResponseEntityMap());
                return;
            }

            // 摘要
            if (!getBusinessHoursRequestEntity.checkDigest()) {
                logger.info(MessageConst.RETURN_MSG_0000000008);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000008, getBusinessHoursResponseEntity.getGetBusinessHoursResponseEntityMap());
                return;
            }

            // 规定最大长度的字段
            if (!getBusinessHoursRequestEntity.checkOverBit()) {
                logger.info(getBusinessHoursRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000009, getBusinessHoursResponseEntity.getGetBusinessHoursResponseEntityMap());
                return;
            }

            getBusinessHoursResponseEntity.setErrorCode(MessageConst.RETURN_CODE_0);
            getBusinessHoursResponseEntity.setErrorMsg("校验成功，业务功能未开通");
            // 随机字符串
            getBusinessHoursResponseEntity.setNonceStr(getBusinessHoursRequestEntity.getNonceStr());
            logger.info(getBusinessHoursResponseEntity.getErrorMsg());
            super.responseCommitSuccess(resp, request, getBusinessHoursResponseEntity.getGetBusinessHoursResponseEntityMap());
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000001);
        }
    }

    private String getRedInfo(String tranCode){
        Map<String, String> map = new HashMap<String, String>();
        map.put("107005", "Y");
        map.put("1070051", "本功能支持为您提供银行卡的升降级功能，");
        map.put("1070052", "暂不支持需要注销或开通账户类的银行卡升降级业务。办理前请准备好本人有效身份证及银行卡原件，不能他人代办。");
        map.put("1070053", "");
        map.put("107005", "Y");
        map.put("1070031", "本功能支持为您变更久悬户。");
        map.put("1070032", "办理前请准备好本人有效身份证和需要解除账户控制的银行卡，不能他人代办。");
        map.put("1070033", "");
        map.put("1070041", "本功能支持为您查询并设置您的账户限额。");
        map.put("1070042", "办理前请准备好本人有效身份证及银行卡原件，不能他人代办。");
        map.put("1070043", "");
        map.put("1020051", "本功能支持为您办理卡内定期存款转存为活期存款。");
        map.put("1020052", "办理前请准备好本人有效身份证及银行卡原件，不能他人代办。");
        map.put("1020053", "");
        map.put("1020071", "本功能支持为您激活社保卡金融功能和社保功能，暂不支持单独激活一项功能。");
        map.put("1020072", "办理前请准备好本人有效身份证及社保卡原件，不能他人代办。");
        map.put("1020073", "");
        map.put("103001", "Y");
        map.put("1030011", "本功能支持为您办理信用卡激活。");
        map.put("1030012", "办理前请准备好本人有效身份证及信用卡原件，不能他人代办。");
        map.put("1030013", "");
        map.put("1020081", "本功能支持为您激活我行银行卡。");
        map.put("1020082", "办理前请准备好本人有效身份证及银行卡原件，不能他人代办。");
        map.put("1020083", "");
        map.put("1020041", "本功能支持为您办理卡内活期存款转存为定期存款。");
        map.put("1020042", "办理前请准备好本人有效身份证及银行卡原件，不能他人代办。");
        map.put("1020043", "");
        map.put("1040011", "本功能支持为您的银行卡开通短信服务。");
        map.put("1040012", "办理前请准备好本人有效身份证及银行卡原件，不能他人代办。");
        map.put("1040013", "");
        map.put("1040021", "本功能支持为您修改短信服务的手机号码、计费方式及起点通知金额等。");
        map.put("1040022", "办理前请准备好本人有效身份证及银行卡原件，不能他人代办。");
        map.put("1040023", "");
        map.put("1040031", "本功能支持为您的银行卡取消短信服务。");
        map.put("1040032", "办理前请准备好本人有效身份证及银行卡原件，不能他人代办。");
        map.put("1040033", "");
        map.put("1010011", "本功能支持您维护在我行的个人客户信息，包括证件到期日，银行卡预留手机号，证件地址，常住地址，职业类别，工作单位名称，工作单位地址等，暂不支持手机银行预留手机号码变更以及账户九要素更改。");
        map.put("1010012", "办理前请准备好本人有效身份证原件，不能他人代办。");
        map.put("1010013", "");
        map.put("1050011", "本功能支持修改您的对公账户法定代表人证件到期日。");
        map.put("1050012", "须法定代表人本人办理，办理前请准备好本人有效身份证原件及营业执照原件。");
        map.put("1050013", "");
        map.put("1030031", "本功能支持您维护信用卡预留电子邮箱地址。");
        map.put("1030032", "办理前请准备好本人有效身份证原件，不能他人代办。");
        map.put("1030033", "");
        map.put("106001", "N");
        map.put("1060011", "");
        map.put("1060012", "");
        map.put("1060013", "");
        map.put("106003", "N");
        map.put("1060031", "");
        map.put("1060032", "");
        map.put("1060033", "");
        map.put("106002", "N");
        map.put("1060021", "");
        map.put("1060022", "");
        map.put("1060023", "");
        map.put("106005", "N");
        map.put("1060051", "本功能支持为您重新设置手机银行登录密码。");
        map.put("1060052", "办理前请准备好本人有效身份证及银行卡原件，不能他人代办。");
        map.put("1060053", "");
        map.put("104006", "Y");
        map.put("1040061", "本功能支持为您重新设置手机银行登录密码。");
        map.put("1040062", "办理前请准备好本人有效身份证及银行卡原件，不能他人代办。");
        map.put("1040063", "");
        map.put("106006", "N");
        map.put("1060061", "");
        map.put("1060062", "");
        map.put("1060063", "");
        map.put("106004", "N");
        map.put("1060041", "");
        map.put("1060042", "");
        map.put("1060043", "");
        map.put("104005", "N");
        map.put("1040051", "");
        map.put("1040052", "");
        map.put("1040053", "");
        map.put("1040041", "本功能支持为您解除手机银行与原手机设备的绑定关系。");
        map.put("1040042", "办理前请准备好本人有效身份证及银行卡原件，不能他人代办。");
        map.put("1040043", "");
        map.put("105002", "N");
        map.put("1050021", "");
        map.put("1050022", "");
        map.put("1050023", "");
        map.put("1050031", "本功能支持法定代表人本人办理核实企业网银相关信息业务。");
        map.put("1050032", "请提前准备好法定代表人有效身份证原件，不能他人代办。");
        map.put("1050033", "");
        map.put("1020021", "本功能支持为您口头挂失我行银行账户，暂不支持永久挂失。");
        map.put("1020022", "办理前请准备好本人有效身份证原件，不能他人代办。");
        map.put("1020023", "");
        map.put("1020031", "本功能支持为您撤销银行卡挂失状态。");
        map.put("1020032", "办理前请准备好本人有效身份证及银行卡原件，不能他人代办。");
        map.put("1020033", "");
        map.put("1020011", "本功能支持为您重置银行卡密码。");
        map.put("1020012", "办理前请准备好本人有效身份证及银行卡原件，不能他人代办。");
        map.put("1020013", "");
        map.put("1020061", "本功能支持为您解除银行卡密码解锁状态，须您知道正确密码才能解锁。");
        map.put("1020062", "办理前请准备好本人有效身份证及银行卡原件，不能代办。");
        map.put("1020063", "");
        map.put("1030021", "本功能支持为您办理信用卡挂失。");
        map.put("1030022", "办理前请准备好本人有效身份证原件，不能他人代办。");
        map.put("1030023", "");
        return map.get(tranCode);
    }
    private String compress(int targetSize, String base64Code){
        String base64Image = "";
        try {
            Base64.Decoder decoder = Base64.getDecoder();
            byte[] imageByte = decoder.decode(base64Code);
            InputStream stream = new ByteArrayInputStream(imageByte);

            // 加载原始图片
            BufferedImage sourceImage = ImageIO.read(stream);

            // 计算压缩比例
            double scaleFactor = Math.sqrt(targetSize * 1024 / (double)sourceImage.getData().getDataBuffer().getSize());

            // 创建新的BufferedImage对象
            int targetWidth = (int)(sourceImage.getWidth() * scaleFactor);
            int targetHeight = (int)(sourceImage.getHeight() * scaleFactor);
            BufferedImage targetImage = new BufferedImage(targetWidth, targetHeight, BufferedImage.TYPE_INT_RGB);

            // 绘制原始图片到新图片对象上，并进行压缩
            Graphics2D graphics2D = targetImage.createGraphics();
            graphics2D.drawImage(sourceImage, 0, 0, targetWidth, targetHeight, null);
            graphics2D.dispose();

            // 保存压缩图片
            ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
            ImageIO.write(targetImage, "jpg", outputStream);
            base64Image = Base64.getEncoder().encodeToString(outputStream.toByteArray());

        } catch (IOException e) {
            e.printStackTrace();
        }
        return base64Image;

    }

}
