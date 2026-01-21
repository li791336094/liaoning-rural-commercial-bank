package com.cn.lnrcc.mshop.controller.app.cust.applet;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.alibaba.fastjson.JSONObject;
import com.cn.lnrcc.mshop.bean.mobile.*;
import com.cn.lnrcc.mshop.common.RedisKeyConst;
import com.cn.lnrcc.mshop.dba.mobile.base.MshopDbaMobileCustMngSelectBaseInterface;
import com.cn.lnrcc.mshop.dba.mobile.base.MshopDbaMobileCustMngTransBaseInterface;
import com.cn.lnrcc.mshop.dock.esb.entity.prms.MshopDockEsbPRMSP102000802ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.prms.MshopDockEsbPRMSP1020008Interface;
import com.cn.lnrcc.mshop.dock.inside.directc.open.MshopDockInsideDirectcOpenQueryInterface;
import com.cn.lnrcc.utils.image.qrcode.qr.StringUtils;
import com.cn.lnrcc.utils.json.JsonUtil;
import org.apache.dubbo.config.annotation.Reference;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.cn.lnrcc.framework.controller.BaseMshopController;
import com.cn.lnrcc.mshop.bean.mobile.ImManager;
import com.cn.lnrcc.mshop.bean.mobile.TblCustMngExtendFuncSign;
import com.cn.lnrcc.mshop.bean.mobile.TblWechatAppletUser;
import com.cn.lnrcc.mshop.bean.mobile.TblWechatAppletUserKey;
import com.cn.lnrcc.mshop.common.CommonsConst;
import com.cn.lnrcc.mshop.common.MessageConst;
import com.cn.lnrcc.mshop.config.AppCustAppletConfig;
import com.cn.lnrcc.mshop.dba.mobile.MshopDbaMobileCommonMngSelectInterface;
import com.cn.lnrcc.mshop.dba.mobile.MshopDbaMobileCommonMngTransInterface;
import com.cn.lnrcc.mshop.dba.mobile.MshopDbaMobileCustMngSelectInterface;
import com.cn.lnrcc.mshop.dba.mobile.MshopDbaMobileCustMngTransInterface;
import com.cn.lnrcc.mshop.dba.mobile.MshopDbaMobileOrgMngSelectInterface;
import com.cn.lnrcc.mshop.dba.mobile.MshopDbaMobileOutletsMngSelectInterface;
import com.cn.lnrcc.mshop.dock.esb.crm.MshopDockEsbCRMC0130004Interface;
import com.cn.lnrcc.mshop.dock.esb.ecif.MshopDockEsbECIFC0130001Interface;
import com.cn.lnrcc.mshop.dock.esb.ecif.MshopDockEsbECIFC0130004Interface;
import com.cn.lnrcc.mshop.dock.esb.entity.crm.MshopDockEsbCRMC013000449ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.crm.MshopDockEsbCRMC013000449RespEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.ecif.MshopDockEsbECIFC013000116ContmentListRespEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.ecif.MshopDockEsbECIFC013000116ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.ecif.MshopDockEsbECIFC013000116RespEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.ecif.MshopDockEsbECIFC013000446CustListRespEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.ecif.MshopDockEsbECIFC013000446ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.ecif.MshopDockEsbECIFC013000446RespEntity;
import com.cn.lnrcc.mshop.dock.inside.directc.qws.MshopDockInsideDirectcQwsQueryInterface;
import com.cn.lnrcc.mshop.plug.kafka.MshopPlugKafkaProInterface;
import com.cn.lnrcc.mshop.plug.redis.CacheInterface;
import com.cn.lnrcc.mshop.entity.app.cust.applet.DissCustMngExtendFuncRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.DissCustMngExtendFuncResponseEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.GetAddQwsCustMngQRCodePhoneRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.GetAddQwsCustMngQRCodePhoneResponseEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.GetAddQwsCustMngQRCodeRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.GetAddQwsCustMngQRCodeResponseEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.GetCustInfoByPhoneAndIdNoSixRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.GetCustInfoByPhoneAndIdNoSixResponseEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.GetCustInfoByUnionIdRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.GetCustInfoByUnionIdResponseEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.GetCustMngExtendFuncAddrRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.GetCustMngExtendFuncAddrResponseEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.GetCustMngQRCodeByUnionIdTokenRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.GetCustMngQRCodeByUnionIdTokenResponseEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.GetCustMngQRCodePhoneByPhoneAndIdNoSixTokenRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.GetCustMngQRCodePhoneByPhoneAndIdNoSixTokenResponseEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.GetQRCodeJumpParamRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.GetQRCodeJumpParamResponseEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.MobileBankGetCustMngByTokenRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.MobileBankGetCustMngByTokenResponseEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.QuestionQueryRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.QuestionQueryResponseEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.QuestionRegisterRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.QuestionRegisterResponseEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.SendMsgCodeRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.SendMsgCodeResponseEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.SignCustMngExtendFuncRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.SignCustMngExtendFuncResponseEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.TokenIsExpireRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.TokenIsExpireResponseEntity;

/**
 * @金信微金融客户小程序综合管理服务类
 * @author 包洪利
 */
@RestController
@RequestMapping(value = "/app/cust/applet/comprs/mng")
public class MshopCustAppletComprsMngServerController extends BaseMshopController {

	private final static Logger logger = LoggerFactory.getLogger(MshopCustAppletComprsMngServerController.class);

	/** 金信微金融对接客户小程序模块参数配置类 */
	@Autowired
	private AppCustAppletConfig appCustAppletConfig;

	/** Redis缓存操作类 */
	@Reference(timeout = 120000)
	private CacheInterface cacheInterface;

    /** 金信微金融数据层手机端通用管理接口 */
    @Reference(timeout = 120000)
    private MshopDbaMobileCommonMngSelectInterface mshopDbaMobileCommonMngSelectInterface;

    /** 金信微金融数据层手机端通用管理事务接口 */
    @Reference(timeout = 120000)
    private MshopDbaMobileCommonMngTransInterface mshopDbaMobileCommonMngTransInterface;

    /** 金信微金融数据层手机端网点管理接口 */
    @Reference(timeout = 120000)
    private MshopDbaMobileOutletsMngSelectInterface mshopDbaMobileOutletsMngSelectInterface;

    /** 金信微金融--对接层--ESB代理--企业级客户信息管理系统--对私客户信息查询--服务接口 */
    @Reference(timeout = 120000)
    private MshopDockEsbECIFC0130001Interface mshopDockEsbECIFC0130001Interface;

    /** 金信微金融--对接层--ESB代理--企业级客户信息管理系统--通用客户信息查询--服务接口 */
    @Reference(timeout = 120000)
    private MshopDockEsbECIFC0130004Interface mshopDockEsbECIFC0130004Interface;

    /** 金信微金融数据层手机端客户管理接口 */
    @Reference(timeout = 120000)
    private MshopDbaMobileCustMngSelectInterface mshopDbaMobileCustMngSelectInterface;

    /** 金信微金融--对接服务层--内部直连--qws--查询--服务接口 */
    @Reference(timeout = 120000)
    private MshopDockInsideDirectcQwsQueryInterface mshopDockInsideDirectcQwsQueryInterface;

    /** 金信微金融--对接层--ESB代理--客户关系管理系统--通用客户信息查询--服务接口 */
    @Reference(timeout = 120000)
    private MshopDockEsbCRMC0130004Interface mshopDockEsbCRMC0130004Interface;

    /** 金信微金融数据层手机端机构管理接口 */
    @Reference(timeout = 120000)
    private MshopDbaMobileOrgMngSelectInterface mshopDbaMobileOrgMngSelectInterface;

	/** 微信埋点写入kafka操作类 */
	@Reference(timeout = 120000)
	private MshopPlugKafkaProInterface mshopPlugKafkaProInterface;

	/** 金信微金融--对接层--内部直连--开放银行--服务接口 */
    @Reference(timeout = 120000)
	private MshopDockInsideDirectcOpenQueryInterface mshopDockInsideDirectcOpenQueryInterface;

    /** 金信微金融数据层手机端客户管理事务接口 */
    @Reference(timeout = 120000)
    private MshopDbaMobileCustMngTransInterface mshopDbaMobileCustMngTransInterface;

    /** 金信微金融--对接层--ESB代理--客户关系管理系统--通用客户信息查询--服务接口 */
    @Reference(timeout = 120000)
    private MshopDockEsbPRMSP1020008Interface mshopDockEsbPRMSP1020008Interface;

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

            getQRCodeJumpParamResponseEntity.setGetQRCodeJumpParamResponseEntityBodyMap(
            		mshopDbaMobileCommonMngSelectInterface.getQRCodeJumpParam(getQRCodeJumpParamRequestEntity.getJumpId()));

            if(isNotEmpty(getQRCodeJumpParamRequestEntity.getSceneParam())){
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                JSONObject parse = JSONObject.parseObject(getQRCodeJumpParamRequestEntity.getSceneParam());
                MshopDockEsbPRMSP102000802ReqEntity mshopDockEsbPRMSP102000802ReqEntity = new MshopDockEsbPRMSP102000802ReqEntity();
                mshopDockEsbPRMSP102000802ReqEntity.setActivityId(parse.getString("activityId"));
                mshopDockEsbPRMSP102000802ReqEntity.setEmployeeId(parse.getString("employeeId"));
                mshopDockEsbPRMSP102000802ReqEntity.setTenantId(parse.getString("tenantId"));
                mshopDockEsbPRMSP102000802ReqEntity.setCustomerOpenId(getQRCodeJumpParamRequestEntity.getCustTokenId());
                mshopDockEsbPRMSP102000802ReqEntity.setWxappid(parse.getString("wxappid"));
                mshopDockEsbPRMSP102000802ReqEntity.setScanTime(simpleDateFormat.format(new Date()));
                mshopDockEsbPRMSP1020008Interface.call02ToPoster001(mshopDockEsbPRMSP102000802ReqEntity);
            }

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

            Map<String, Object> mpCodeValue = mshopDbaMobileCommonMngSelectInterface.getCodeValueInfo(CommonsConst.APP_ID_MSHOP, CommonsConst.TYPE_DIFF_1012, getCustMngExtendFuncAddrRequestEntity.getServiceIdent());
            if (mpCodeValue == null || mpCodeValue.size() == 0 || mpCodeValue.isEmpty() || super.isEmpty(mpCodeValue.get("constName"))) {
                logger.info(MessageConst.RETURN_MSG_2000130003);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_2000130003, getCustMngExtendFuncAddrResponseEntity.getGetCustMngExtendFuncAddrResponseEntityMap());
                return;
            }

            TblCustMngExtendFuncSign tblCustMngExtendFuncSign = mshopDbaMobileCommonMngSelectInterface.getCustMngExtendFuncSignInfo(
            		getCustMngExtendFuncAddrRequestEntity.getServiceIdent(), appCustAppletConfig.getAppId(), getCustMngExtendFuncAddrRequestEntity.getCustTokenId());
            if (tblCustMngExtendFuncSign == null) {
                logger.info(MessageConst.RETURN_MSG_2000130002);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_2000130002, getCustMngExtendFuncAddrResponseEntity.getGetCustMngExtendFuncAddrResponseEntityMap());
                return;
            }

            // 跳转名称
            getCustMngExtendFuncAddrResponseEntity.setJumpName((String) mpCodeValue.get("constName"));
            // 跳转地址
            getCustMngExtendFuncAddrResponseEntity.setJumpAddr(super.getJumpAddr(
            		appCustAppletConfig.getAppletAddr(), CommonsConst.MARKET_TYPE_2,
            		getCustMngExtendFuncAddrRequestEntity.getServiceIdent(), super.objToString(tblCustMngExtendFuncSign.getCustMngId()), null, null, "MSHOP"));
            // 客户经理名称
            getCustMngExtendFuncAddrResponseEntity.setCustMngName(tblCustMngExtendFuncSign.getTellerName());
            // 客户经理柜员号
            getCustMngExtendFuncAddrResponseEntity.setTellerNo(tblCustMngExtendFuncSign.getTellerNo());
            // 客户经理图标
            ImManager imManager = mshopDbaMobileOutletsMngSelectInterface.selectByPrimaryKeyImManagerMapper(tblCustMngExtendFuncSign.getCustMngId());
            if (imManager != null) {
            	if (super.isNotEmpty(imManager.getAvatarUrl())) {
                    getCustMngExtendFuncAddrResponseEntity.setCustMngIcon(imManager.getAvatarUrl());
            	}
            	// 客户经理职务名称
            	if (super.isNotEmpty(imManager.getTitle())) {
                	Map<String, Object> mpTitleName = mshopDbaMobileCommonMngSelectInterface.getCodeValueInfo(CommonsConst.APP_ID_MSHOP, CommonsConst.TYPE_DIFF_1016, imManager.getTitle());
                	if (MessageConst.RETURN_CODE_0.equals(mpTitleName.get("errorCode")) && super.isNotEmpty(mpTitleName.get("constValue"))) {
                		getCustMngExtendFuncAddrResponseEntity.setCustMngPostName((String) mpTitleName.get("constValue"));
                	}
            	}
            }
            if (super.isEmpty(getCustMngExtendFuncAddrResponseEntity.getCustMngIcon())) {
                getCustMngExtendFuncAddrResponseEntity.setCustMngIcon(appCustAppletConfig.getHeadscpDefaultIcon());
            }

            getCustMngExtendFuncAddrResponseEntity.setErrorCode(MessageConst.RETURN_CODE_0);
            getCustMngExtendFuncAddrResponseEntity.setErrorMsg(MessageConst.RETURN_MSG_2000000001);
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

            TblCustMngExtendFuncSign tblCustMngExtendFuncSign = mshopDbaMobileCommonMngSelectInterface.getCustMngExtendFuncSignInfo(
            		signCustMngExtendFuncRequestEntity.getServiceIdent(), appCustAppletConfig.getAppId(), signCustMngExtendFuncRequestEntity.getCustTokenId());
            if (tblCustMngExtendFuncSign == null) {
                Map<String, Object> mpRespSignCustMngExtendFunc = mshopDbaMobileCommonMngTransInterface.signCustMngExtendFunc(
                		appCustAppletConfig.getAppId(),
                		signCustMngExtendFuncRequestEntity.getCustTokenId(),
                		signCustMngExtendFuncRequestEntity.getServiceIdent(),
                		signCustMngExtendFuncRequestEntity.getCustMngName(),
                		signCustMngExtendFuncRequestEntity.getTellerNo());
                if (!MessageConst.RETURN_CODE_0.equals(mpRespSignCustMngExtendFunc.get("errorCode"))) {
                    logger.info((String) mpRespSignCustMngExtendFunc.get("errorMsg"));
                    super.responseCommitError(resp, request, (String) mpRespSignCustMngExtendFunc.get("errorMsg"), signCustMngExtendFuncResponseEntity.getSignCustMngExtendFuncResponseEntityMap());
                    return;
                }

                tblCustMngExtendFuncSign = mshopDbaMobileCommonMngSelectInterface.getCustMngExtendFuncSignInfo(
                		signCustMngExtendFuncRequestEntity.getServiceIdent(), appCustAppletConfig.getAppId(), signCustMngExtendFuncRequestEntity.getCustTokenId());
                if (tblCustMngExtendFuncSign == null) {
                    logger.info(MessageConst.RETURN_MSG_2000130002);
                    super.responseCommitError(resp, request, MessageConst.RETURN_MSG_2000130002, signCustMngExtendFuncResponseEntity.getSignCustMngExtendFuncResponseEntityMap());
                    return;
                }
            }

            Map<String, Object> mpCodeValue = mshopDbaMobileCommonMngSelectInterface.getCodeValueInfo(
            		CommonsConst.APP_ID_MSHOP, CommonsConst.TYPE_DIFF_1012, signCustMngExtendFuncRequestEntity.getServiceIdent());
            if (mpCodeValue == null || mpCodeValue.size() == 0 || mpCodeValue.isEmpty() || super.isEmpty(mpCodeValue.get("constName"))) {
                logger.info(MessageConst.RETURN_MSG_2000130003);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_2000130003, signCustMngExtendFuncResponseEntity.getSignCustMngExtendFuncResponseEntityMap());
                return;
            }

            // 跳转名称
            signCustMngExtendFuncResponseEntity.setJumpName((String) mpCodeValue.get("constName"));
            // 跳转地址
            signCustMngExtendFuncResponseEntity.setJumpAddr(super.getJumpAddr(
            		appCustAppletConfig.getAppletAddr(), CommonsConst.MARKET_TYPE_2,
            		signCustMngExtendFuncRequestEntity.getServiceIdent(), super.objToString(tblCustMngExtendFuncSign.getCustMngId()), null, null, "MSHOP"));
            // 客户经理名称
            signCustMngExtendFuncResponseEntity.setCustMngName(tblCustMngExtendFuncSign.getTellerName());
            // 客户经理柜员号
            signCustMngExtendFuncResponseEntity.setTellerNo(tblCustMngExtendFuncSign.getTellerNo());

            signCustMngExtendFuncResponseEntity.setErrorCode(MessageConst.RETURN_CODE_0);
            signCustMngExtendFuncResponseEntity.setErrorMsg(MessageConst.RETURN_MSG_2000000001);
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

            dissCustMngExtendFuncResponseEntity.setDissCustMngExtendFuncResponseEntityBodyMap(
            		mshopDbaMobileCommonMngTransInterface.dissCustMngExtendFunc(
            		appCustAppletConfig.getAppId(),
            		dissCustMngExtendFuncRequestEntity.getCustTokenId(),
            		dissCustMngExtendFuncRequestEntity.getServiceIdent()));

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

            Map<String, Object> mpDeliverBuryptData =
            		getAddQwsCustMngQRCodeRequestEntity.getGetAddQwsCustMngQRCodeRequestEntityBodyMap();
            mpDeliverBuryptData.put("wechatAppId", appCustAppletConfig.getAppId());
            // 埋点类型 1-访问量 2-业务量 3-时效统计
            mpDeliverBuryptData.put("buryptType", "2");
            // 业务类型 8702-扫码加微营销码
            mpDeliverBuryptData.put("serviceType", "8702");
        	boolean bl1 = mshopPlugKafkaProInterface.deliverBuryptData(mpDeliverBuryptData);
        	if (bl1) {
                logger.info("上送埋点数据成功--扫码加微营销码");
        	} else {
                logger.info("上送埋点数据失败--扫码加微营销码");
        	}

            // 根据OpenId获取UnionId
            TblWechatAppletUserKey tblWechatAppletUserKey = new TblWechatAppletUserKey();
            tblWechatAppletUserKey.setWechatAppId(appCustAppletConfig.getAppId());
            tblWechatAppletUserKey.setWechatOpenId(getAddQwsCustMngQRCodeRequestEntity.getCustTokenId());
            TblWechatAppletUser tblWechatAppletUser = mshopDbaMobileCustMngSelectInterface.selectByPrimaryKeyTblWechatAppletUserMapper(tblWechatAppletUserKey);
            if (tblWechatAppletUser == null) {
            	logger.info(MessageConst.RETURN_MSG_2000120007 + MessageConst.RETURN_MSG_2000120009);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_2000120009, getAddQwsCustMngQRCodeResponseEntity.getGetAddQwsCustMngQRCodeResponseEntityMap());
                return;
            }
            if (super.isEmpty(tblWechatAppletUser.getWechatUniqueIdent())) {
            	logger.info(MessageConst.RETURN_MSG_2000120008 + MessageConst.RETURN_MSG_2000120009);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_2000120009, getAddQwsCustMngQRCodeResponseEntity.getGetAddQwsCustMngQRCodeResponseEntityMap());
                return;
            }

            // 根据UnionId获取ECIF客户号
            MshopDockEsbECIFC013000446ReqEntity mshopDockEsbECIFC013000446ReqEntity = new MshopDockEsbECIFC013000446ReqEntity();
            mshopDockEsbECIFC013000446ReqEntity.setUnionId(tblWechatAppletUser.getWechatUniqueIdent());
            mshopDockEsbECIFC013000446ReqEntity.setLableType("101");
            MshopDockEsbECIFC013000446RespEntity mshopDockEsbECIFC013000446RespEntity
            		= mshopDockEsbECIFC0130004Interface.call46ToECIF152(mshopDockEsbECIFC013000446ReqEntity);
            if (!MessageConst.RETURN_CODE_S.equals(mshopDockEsbECIFC013000446RespEntity.getRspSt())) {
            	logger.info(mshopDockEsbECIFC013000446RespEntity.getRspMsg() + MessageConst.RETURN_MSG_2000120009);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_2000120009, getAddQwsCustMngQRCodeResponseEntity.getGetAddQwsCustMngQRCodeResponseEntityMap());
                return;
            }
            String hrNum = null;
            String phone = null;
            String pidNo = null;
            String identCustName = null;
            String hrNumName = null;
            // 8704-加微营销码展示客户经理二维码数
            String serviceType = "8704";
            String productType = CommonsConst.PRODUCT_TYPE_PERSONE_MNG;
            String custId = null; // add by nty
            if (mshopDockEsbECIFC013000446RespEntity.getLstMshopDockEsbECIFC013000446CustListRespEntity() != null
            		&& mshopDockEsbECIFC013000446RespEntity.getLstMshopDockEsbECIFC013000446CustListRespEntity().size() > 0) {
                MshopDockEsbECIFC013000446CustListRespEntity mshopDockEsbECIFC013000446CustListRespEntity
                		= mshopDockEsbECIFC013000446RespEntity.getLstMshopDockEsbECIFC013000446CustListRespEntity().get(0);

        		phone = mshopDockEsbECIFC013000446CustListRespEntity.getPhne();
        		pidNo = mshopDockEsbECIFC013000446CustListRespEntity.getIdentNo();
        		identCustName = mshopDockEsbECIFC013000446CustListRespEntity.getIdentCustName();
        		custId = mshopDockEsbECIFC013000446CustListRespEntity.getCustId();  // add by nty

                // 根据客户号查询CRM系统得客户所属客户经理
        		MshopDockEsbCRMC013000449ReqEntity mshopDockEsbCRMC013000449ReqEntity = new MshopDockEsbCRMC013000449ReqEntity();
                mshopDockEsbCRMC013000449ReqEntity.setCustId(mshopDockEsbECIFC013000446CustListRespEntity.getCustId());
                MshopDockEsbCRMC013000449RespEntity mshopDockEsbCRMC013000449RespEntity
                		= mshopDockEsbCRMC0130004Interface.call49To2001(mshopDockEsbCRMC013000449ReqEntity);
                if (!MessageConst.RETURN_CODE_S.equals(mshopDockEsbCRMC013000449RespEntity.getRspSt())) {
                	logger.info(MessageConst.RETURN_MSG_2000000003 + mshopDockEsbCRMC013000449RespEntity.getRspMsg());
                    super.responseCommitError(resp, request, MessageConst.RETURN_MSG_2000120009, getAddQwsCustMngQRCodeResponseEntity.getGetAddQwsCustMngQRCodeResponseEntityMap());
                    return;
                }
                if (!"0000".equals(mshopDockEsbCRMC013000449RespEntity.getCode())) {
                	logger.info(MessageConst.RETURN_MSG_2000000003 + mshopDockEsbCRMC013000449RespEntity.getMsg());
                    super.responseCommitError(resp, request, MessageConst.RETURN_MSG_2000120009, getAddQwsCustMngQRCodeResponseEntity.getGetAddQwsCustMngQRCodeResponseEntityMap());
                    return;
                }

                // 机构编号
        		getAddQwsCustMngQRCodeResponseEntity.setOutletsOrg(mshopDockEsbCRMC013000449RespEntity.getOrgId());
                // 机构名称
        		getAddQwsCustMngQRCodeResponseEntity.setOutletsName(mshopDockEsbCRMC013000449RespEntity.getOrgName());
                // 员工名称
        		getAddQwsCustMngQRCodeResponseEntity.setStaffName(mshopDockEsbCRMC013000449RespEntity.getMgrName());
                // 客户经理编号
        		if (super.isNotEmpty(mshopDockEsbCRMC013000449RespEntity.getMgrId())
        				&& mshopDockEsbCRMC013000449RespEntity.getMgrId().startsWith("V")) {
                	logger.info(MessageConst.RETURN_MSG_2000120011 + mshopDockEsbCRMC013000449RespEntity.getMgrId());
        		} else {
        			getAddQwsCustMngQRCodeResponseEntity.setHrNum(mshopDockEsbCRMC013000449RespEntity.getMgrId());
                    hrNum = getAddQwsCustMngQRCodeResponseEntity.getHrNum();
        		}

                // 如CRM未返回客户经理信息，则根据网点机构查支行机构在查询直营经理信息
                if (super.isEmpty(hrNum)) {

                	if (super.isEmpty(mshopDockEsbCRMC013000449RespEntity.getOrgId())) {
                    	logger.info(MessageConst.RETURN_MSG_2000120010 + mshopDockEsbCRMC013000449RespEntity.getMsg() + MessageConst.RETURN_MSG_2000120009);
                        super.responseCommitError(resp, request, MessageConst.RETURN_MSG_2000120009, getAddQwsCustMngQRCodeResponseEntity.getGetAddQwsCustMngQRCodeResponseEntityMap());
                        return;
                	} else {
                		Map<String, Object> mpRespArtif = mshopDbaMobileOrgMngSelectInterface.getOrgInfoByOrgNo(
                				mshopDockEsbCRMC013000449RespEntity.getOrgId());
                		if (!MessageConst.RETURN_CODE_0.equals(mpRespArtif.get("errorCode"))) {
                        	logger.info(MessageConst.RETURN_MSG_2000120010 + mpRespArtif.get("errorMsg") + MessageConst.RETURN_MSG_2000120009);
                            super.responseCommitError(resp, request, MessageConst.RETURN_MSG_2000120009, getAddQwsCustMngQRCodeResponseEntity.getGetAddQwsCustMngQRCodeResponseEntityMap());
                            return;
                		}
        				// 法人机构号
                		String artifOrgNo = (String) mpRespArtif.get("artifOrgNo");
                		if ("0000".equals(artifOrgNo)) {
                			artifOrgNo = mshopDockEsbCRMC013000449RespEntity.getOrgId();
                		}
                    	Map<String, Object> mpRespHrNum = mshopDbaMobileCommonMngSelectInterface.getCodeValueInfo(
                    			CommonsConst.APP_ID_MSHOP, "1017", artifOrgNo);
                		if (!MessageConst.RETURN_CODE_0.equals(mpRespHrNum.get("errorCode"))) {
                        	logger.info(MessageConst.RETURN_MSG_2000120010 + mpRespHrNum.get("errorMsg") + MessageConst.RETURN_MSG_2000120009);
                            super.responseCommitError(resp, request, MessageConst.RETURN_MSG_2000120009, getAddQwsCustMngQRCodeResponseEntity.getGetAddQwsCustMngQRCodeResponseEntityMap());
                            return;
                		}
                		String constName = (String) mpRespHrNum.get("constName");
                		String constValue = (String) mpRespHrNum.get("constValue");
                		if (super.isNotEmpty(constName)) {
                			if (constName.indexOf(",") >= 0) {
                    			String[] constNameN = constName.split(",");
                    			String[] constValueN = constValue.split(",");
                    			int i = super.random(constNameN.length);
                    			if (i == 0) {
                    				hrNum = constNameN[i];
                    				hrNumName = constValueN[i];
                    			} else {
                    				hrNum = constNameN[i - 1];
                    				hrNumName = constValueN[i - 1];
                    			}
                			} else {
                				hrNum = constName;
                				hrNumName = constValue;
                			}
                			// 8706-加微营销码展示直营经理二维码数
                			serviceType = "8706";
                			productType = CommonsConst.PRODUCT_TYPE_DIRECTSA_MNG;
                			getAddQwsCustMngQRCodeResponseEntity.setCustMngType(CommonsConst.CUST_MNG_TYPE_2);
                            // 员工名称
                    		getAddQwsCustMngQRCodeResponseEntity.setStaffName(hrNumName);
                            // 客户经理编号
                    		getAddQwsCustMngQRCodeResponseEntity.setHrNum(hrNum);
                		}
                	}
                }

            } else {
            	logger.info(MessageConst.RETURN_MSG_2000000003 + MessageConst.RETURN_MSG_2000120009);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_2000120009, getAddQwsCustMngQRCodeResponseEntity.getGetAddQwsCustMngQRCodeResponseEntityMap());
                return;
            }

            // 根据客户经理信息在企微获取企微活码信息
            if (super.isNotEmpty(hrNum)) {
            	Map<String, Object> mpCustMng = mshopDockInsideDirectcQwsQueryInterface.getQwsTokenInfo(appCustAppletConfig.getMerchantId(), hrNum);
            	String qwsQRCodeAddr = null;
            	if (mpCustMng != null && mpCustMng.size() > 0) {
                	// 企微二维码地址
            		qwsQRCodeAddr = (String) mpCustMng.get("qwsQRCodeAddr");
            	}
            	if (super.isNotEmpty(qwsQRCodeAddr)) {
            		getAddQwsCustMngQRCodeResponseEntity.setCustMngType(CommonsConst.CUST_MNG_TYPE_1);
            		getAddQwsCustMngQRCodeResponseEntity.setQwsQRCodeAddr(qwsQRCodeAddr);
                    getAddQwsCustMngQRCodeResponseEntity.setErrorCode(MessageConst.RETURN_CODE_0);
                    getAddQwsCustMngQRCodeResponseEntity.setErrorMsg(MessageConst.RETURN_MSG_2000000001);
                    // 埋点类型 1-访问量 2-业务量 3-时效统计
                    mpDeliverBuryptData.put("buryptType", "2");
                    // 业务类型 8704-加微营销码展示客户经理二维码数
                    mpDeliverBuryptData.put("serviceType", serviceType);
                    // 加微营销码 该字段为身份证号
                    mpDeliverBuryptData.put("productId", custId);
                    // 加微营销码 该字段为手机号
                    mpDeliverBuryptData.put("productName", identCustName);
                    // 加微营销码 该字段为手机号
                    mpDeliverBuryptData.put("productGroup", phone);
                    // 加微营销码 该字段为产品类型 直营经理、管户经理
                    mpDeliverBuryptData.put("productType", productType);
                    // 加微营销码 该字段为6位人力资源编号
                    mpDeliverBuryptData.put("reserve1", hrNum);

                	boolean bl = mshopPlugKafkaProInterface.deliverBuryptData(mpDeliverBuryptData);
                	if (bl) {
                        logger.info("上送埋点数据成功--加微营销码展示客户经理二维码数");
                	} else {
                        logger.info("上送埋点数据失败--加微营销码展示客户经理二维码数");
                	}
            	} else {
                	logger.info(MessageConst.RETURN_MSG_2000000003 + MessageConst.RETURN_MSG_2000120009);
                    super.responseCommitError(resp, request, MessageConst.RETURN_MSG_2000120009, getAddQwsCustMngQRCodeResponseEntity.getGetAddQwsCustMngQRCodeResponseEntityMap());
                    return;
            	}
            // 以上都没有的场合返回报错，直接到通过输入身份证后6位和手机号查询所属客户经理--在各个位置返回
            } else {
            	logger.info(MessageConst.RETURN_MSG_2000000003 + MessageConst.RETURN_MSG_2000120009);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_2000120009, getAddQwsCustMngQRCodeResponseEntity.getGetAddQwsCustMngQRCodeResponseEntityMap());
                return;
            }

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

    	boolean bl = false;
    	Map<String, Object> mpDeliverBuryptData = new HashMap<String, Object>();
    	GetAddQwsCustMngQRCodePhoneResponseEntity getAddQwsCustMngQRCodePhoneResponseEntity = null;
        String phone = null;
        String pidNo = null;
        String identCustName = null;
        String custId = null;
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
            getAddQwsCustMngQRCodePhoneResponseEntity = new GetAddQwsCustMngQRCodePhoneResponseEntity();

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

            // 随机字符串
            getAddQwsCustMngQRCodePhoneResponseEntity.setNonceStr(getAddQwsCustMngQRCodePhoneRequestEntity.getNonceStr());

            mpDeliverBuryptData = getAddQwsCustMngQRCodePhoneRequestEntity.getGetAddQwsCustMngQRCodePhoneRequestEntityBodyMap();
            mpDeliverBuryptData.put("wechatAppId", appCustAppletConfig.getAppId());
            phone = getAddQwsCustMngQRCodePhoneRequestEntity.getPhone();

            // 根据手机号获取ECIF客户号
            MshopDockEsbECIFC013000116ReqEntity mshopDockEsbECIFC013000116ReqEntity = new MshopDockEsbECIFC013000116ReqEntity();
            mshopDockEsbECIFC013000116ReqEntity.setCurPag("1");
            mshopDockEsbECIFC013000116ReqEntity.setPagNo("20");
            mshopDockEsbECIFC013000116ReqEntity.setContmethInfo(
            		getAddQwsCustMngQRCodePhoneRequestEntity.getPhone());
            MshopDockEsbECIFC013000116RespEntity mshopDockEsbECIFC013000116RespEntity
            		= mshopDockEsbECIFC0130001Interface.call16ToECIF123(mshopDockEsbECIFC013000116ReqEntity);
            if (!MessageConst.RETURN_CODE_S.equals(mshopDockEsbECIFC013000116RespEntity.getRspSt())) {
            	logger.info(MessageConst.RETURN_MSG_2000120010 + mshopDockEsbECIFC013000116RespEntity.getRspMsg());
            	bl = true;
                return;
            }
            if (mshopDockEsbECIFC013000116RespEntity.getLstMshopDockEsbECIFC013000116ContmentListRespEntity() != null
            		&& mshopDockEsbECIFC013000116RespEntity.getLstMshopDockEsbECIFC013000116ContmentListRespEntity().size() > 0) {
            	for (MshopDockEsbECIFC013000116ContmentListRespEntity mshopDockEsbECIFC013000116ContmentListRespEntity
            			: mshopDockEsbECIFC013000116RespEntity.getLstMshopDockEsbECIFC013000116ContmentListRespEntity()) {
            		if (super.isNotEmpty(mshopDockEsbECIFC013000116ContmentListRespEntity.getIdentNo())
            				&& mshopDockEsbECIFC013000116ContmentListRespEntity.getIdentNo().endsWith(
            						getAddQwsCustMngQRCodePhoneRequestEntity.getPidNo())) {
            			custId = mshopDockEsbECIFC013000116ContmentListRespEntity.getCustId();
            			pidNo = mshopDockEsbECIFC013000116ContmentListRespEntity.getIdentNo();
            			identCustName = mshopDockEsbECIFC013000116ContmentListRespEntity.getCustomname();
            			break;
            		}
            	}

            	if (super.isEmpty(custId)) {
                	logger.info(MessageConst.RETURN_MSG_2000120010 + "ECIF客户信息未匹配到身份证后6位-" + getAddQwsCustMngQRCodePhoneRequestEntity.getPidNo());
                	bl = true;
                    return;
            	}

                String hrNum = null;
                String hrNumName = null;
                // 8704-加微营销码展示客户经理二维码数
                String serviceType = "8704";
                String productType = CommonsConst.PRODUCT_TYPE_PERSONE_MNG;

                // 根据客户号查询CRM系统得客户所属客户经理
                MshopDockEsbCRMC013000449ReqEntity mshopDockEsbCRMC013000449ReqEntity = new MshopDockEsbCRMC013000449ReqEntity();
                mshopDockEsbCRMC013000449ReqEntity.setCustId(custId);
                MshopDockEsbCRMC013000449RespEntity mshopDockEsbCRMC013000449RespEntity
                		= mshopDockEsbCRMC0130004Interface.call49To2001(mshopDockEsbCRMC013000449ReqEntity);
                if (!MessageConst.RETURN_CODE_S.equals(mshopDockEsbCRMC013000449RespEntity.getRspSt())) {
                	logger.info(MessageConst.RETURN_MSG_2000120010 + mshopDockEsbCRMC013000449RespEntity.getRspMsg());
                	bl = true;
                    return;
                }
                if (!"0000".equals(mshopDockEsbCRMC013000449RespEntity.getCode())) {
                	logger.info(MessageConst.RETURN_MSG_2000120010 + mshopDockEsbCRMC013000449RespEntity.getMsg());
                	bl = true;
                    return;
                }

                // 机构编号
                getAddQwsCustMngQRCodePhoneResponseEntity.setOutletsOrg(mshopDockEsbCRMC013000449RespEntity.getOrgId());
                // 机构名称
                getAddQwsCustMngQRCodePhoneResponseEntity.setOutletsName(mshopDockEsbCRMC013000449RespEntity.getOrgName());
                // 员工名称
        		getAddQwsCustMngQRCodePhoneResponseEntity.setStaffName(mshopDockEsbCRMC013000449RespEntity.getMgrName());
                // 客户经理编号
        		if (super.isNotEmpty(mshopDockEsbCRMC013000449RespEntity.getMgrId())
        				&& mshopDockEsbCRMC013000449RespEntity.getMgrId().startsWith("V")) {
                	logger.info(MessageConst.RETURN_MSG_2000120011 + mshopDockEsbCRMC013000449RespEntity.getMgrId());
        		} else {
            		getAddQwsCustMngQRCodePhoneResponseEntity.setHrNum(mshopDockEsbCRMC013000449RespEntity.getMgrId());
                    hrNum = getAddQwsCustMngQRCodePhoneResponseEntity.getHrNum();
        		}
        		getAddQwsCustMngQRCodePhoneResponseEntity.setCustMngType(CommonsConst.CUST_MNG_TYPE_1);
                // 如CRM未返回客户经理信息，则根据网点机构查支行机构在查询直营经理信息
                if (super.isEmpty(hrNum)) {

                	if (super.isEmpty(mshopDockEsbCRMC013000449RespEntity.getOrgId())) {
                    	logger.info(MessageConst.RETURN_MSG_2000120010 + mshopDockEsbCRMC013000449RespEntity.getMsg());
                    	bl = true;
                        return;
                	} else {
                		Map<String, Object> mpRespArtif = mshopDbaMobileOrgMngSelectInterface.getOrgInfoByOrgNo(
                				mshopDockEsbCRMC013000449RespEntity.getOrgId());
                		if (!MessageConst.RETURN_CODE_0.equals(mpRespArtif.get("errorCode"))) {
                        	logger.info(MessageConst.RETURN_MSG_2000120010 + mpRespArtif.get("errorMsg"));
                        	bl = true;
                            return;
                		}
        				// 法人机构号
                		String artifOrgNo = (String) mpRespArtif.get("artifOrgNo");
                		if ("0000".equals(artifOrgNo)) {
                			artifOrgNo = mshopDockEsbCRMC013000449RespEntity.getOrgId();
                		}
                    	Map<String, Object> mpRespHrNum = mshopDbaMobileCommonMngSelectInterface.getCodeValueInfo(
                    			CommonsConst.APP_ID_MSHOP, "1017", artifOrgNo);
                		if (!MessageConst.RETURN_CODE_0.equals(mpRespHrNum.get("errorCode"))) {
                        	logger.info(MessageConst.RETURN_MSG_2000120010 + mpRespHrNum.get("errorMsg"));
                        	bl = true;
                            return;
                		}
                		String constName = (String) mpRespHrNum.get("constName");
                		String constValue = (String) mpRespHrNum.get("constValue");
                		if (super.isNotEmpty(constName)) {
                			if (constName.indexOf(",") >= 0) {
                    			String[] constNameN = constName.split(",");
                    			String[] constValueN = constValue.split(",");
                    			int i = super.random(constNameN.length);
                    			if (i == 0) {
                    				hrNum = constNameN[i];
                    				hrNumName = constValueN[i];
                    			} else {
                    				hrNum = constNameN[i - 1];
                    				hrNumName = constValueN[i - 1];
                    			}
                			} else {
                				hrNum = constName;
                				hrNumName = constValue;
                			}
                			// 8706-加微营销码展示直营经理二维码数
                			serviceType = "8706";
                			productType = CommonsConst.PRODUCT_TYPE_DIRECTSA_MNG;
                    		getAddQwsCustMngQRCodePhoneResponseEntity.setCustMngType(CommonsConst.CUST_MNG_TYPE_2);
                            // 员工名称
                    		getAddQwsCustMngQRCodePhoneResponseEntity.setStaffName(hrNumName);
                            // 客户经理编号
                    		getAddQwsCustMngQRCodePhoneResponseEntity.setHrNum(hrNum);
                		}
                	}
                }

                // 根据客户经理信息在企微获取企微活码信息
                if (super.isNotEmpty(hrNum)) {
                	Map<String, Object> mpCustMng = mshopDockInsideDirectcQwsQueryInterface.getQwsTokenInfo(appCustAppletConfig.getMerchantId(), hrNum);
                	String qwsQRCodeAddr = null;
                	if (mpCustMng != null && mpCustMng.size() > 0) {
                        // 网点机构
                		getAddQwsCustMngQRCodePhoneResponseEntity.setOutletsOrg((String) mpCustMng.get("outletsOrg"));
                    	// 企微二维码地址
                		qwsQRCodeAddr = (String) mpCustMng.get("qwsQRCodeAddr");
                	}
                	if (super.isNotEmpty(qwsQRCodeAddr)) {
                		getAddQwsCustMngQRCodePhoneResponseEntity.setQwsQRCodeAddr(qwsQRCodeAddr);
                		getAddQwsCustMngQRCodePhoneResponseEntity.setErrorCode(MessageConst.RETURN_CODE_0);
                        getAddQwsCustMngQRCodePhoneResponseEntity.setErrorMsg(MessageConst.RETURN_MSG_2000000001);

                        // 埋点类型 1-访问量 2-业务量 3-时效统计
                        mpDeliverBuryptData.put("buryptType", "2");
                        // 业务类型 8704-加微营销码展示客户经理二维码数 8406-加微营销码展示直营经理二维码数
                        mpDeliverBuryptData.put("serviceType", serviceType);
                        // 加微营销码 该字段为身份证号
                        mpDeliverBuryptData.put("productId", custId);
                        // 加微营销码 该字段为手机号
                        mpDeliverBuryptData.put("productName", identCustName);
                        // 加微营销码 该字段为手机号
                        mpDeliverBuryptData.put("productGroup", phone);
                        // 加微营销码 该字段为产品类型 直营经理、管户经理
                        mpDeliverBuryptData.put("productType", productType);
                        // 加人力资源编号
                        mpDeliverBuryptData.put("reserve1", hrNum);

                        boolean bl0 = mshopPlugKafkaProInterface.deliverBuryptData(mpDeliverBuryptData);
    	            	if (bl0) {
    	            		if ("8704".equals(serviceType)) {
        	                    logger.info("上送埋点数据成功--加微营销码展示客户经理二维码数");
    	            		} else {
        	                    logger.info("上送埋点数据成功--加微营销码展示客户经理二维码数");
    	            		}
    	            	} else {
    	            		if ("8704".equals(serviceType)) {
        	                    logger.info("上送埋点数据失败--加微营销码展示客户经理二维码数");
    	            		} else {
        	                    logger.info("上送埋点数据失败--加微营销码展示客户经理二维码数");
    	            		}
    	            	}
                	} else {
                        // 以上都没有的场合返回公众号信息
                    	logger.info(MessageConst.RETURN_MSG_2000120010);
                    	bl = true;
                        return;
                	}
                } else {
                    // 以上都没有的场合返回公众号信息
                	logger.info(MessageConst.RETURN_MSG_2000120010);
                	bl = true;
                    return;
                }
            } else {
                // 以上都没有的场合返回公众号信息
            	logger.info(MessageConst.RETURN_MSG_2000120010);
            	bl = true;
                return;
            }

            getAddQwsCustMngQRCodePhoneResponseEntity.setErrorCode(MessageConst.RETURN_CODE_0);
        	getAddQwsCustMngQRCodePhoneResponseEntity.setErrorMsg(MessageConst.RETURN_MSG_2000000001);

            logger.info(getAddQwsCustMngQRCodePhoneResponseEntity.getErrorMsg());
            super.responseCommitSuccess(resp, request, getAddQwsCustMngQRCodePhoneResponseEntity.getGetAddQwsCustMngQRCodePhoneResponseEntityMap());
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000001);
        } finally {
        	if (bl) {
                // 以上都没有的场合返回公众号信息
            	logger.info(MessageConst.RETURN_MSG_2000120010);
        		getAddQwsCustMngQRCodePhoneResponseEntity.setCustMngType(CommonsConst.CUST_MNG_TYPE_3);
            	getAddQwsCustMngQRCodePhoneResponseEntity.setQwsQRCodeAddr(appCustAppletConfig.getWechatOfficlNoQRCode());
                getAddQwsCustMngQRCodePhoneResponseEntity.setErrorCode(MessageConst.RETURN_CODE_0);
            	getAddQwsCustMngQRCodePhoneResponseEntity.setErrorMsg(MessageConst.RETURN_MSG_2000000001);
                super.responseCommitSuccess(resp, request, getAddQwsCustMngQRCodePhoneResponseEntity.getGetAddQwsCustMngQRCodePhoneResponseEntityMap());

                // 埋点类型 1-访问量 2-业务量 3-时效统计
                mpDeliverBuryptData.put("buryptType", "2");
                // 业务类型 8708-加微营销码展示公众号二维码数
                mpDeliverBuryptData.put("serviceType", "8708");
                // 加微营销码 该字段为身份证号
                mpDeliverBuryptData.put("productId", custId);
                // 加微营销码 该字段为手机号
                mpDeliverBuryptData.put("productName", identCustName);
                // 加微营销码 该字段为手机号
                mpDeliverBuryptData.put("productGroup", phone);
                // 加微营销码 该字段为产品类型 直营经理、管户经理
                mpDeliverBuryptData.put("productType", CommonsConst.PRODUCT_TYPE_OFFICL_NO);
				try {
	            	boolean bl0 = mshopPlugKafkaProInterface.deliverBuryptData(mpDeliverBuryptData);
	            	if (bl0) {
	                    logger.info("上送埋点数据成功--加微营销码展示公众号二维码数");
	            	} else {
	                    logger.info("上送埋点数据失败--加微营销码展示公众号二维码数");
	            	}
				} catch (Exception e) {
		            logger.error(e.getMessage(), e);
		            super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000001);
				}
                return;
        	}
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


//            Map<String, Object> mpDeliverBuryptData =
//                    getCustInfoByUnionIdRequestEntity.getGetCustInfoByUnionIdRequestEntityBodyMap();
//            mpDeliverBuryptData.put("wechatAppId", appCustAppletConfig.getAppId());
//            // 埋点类型 1-访问量 2-业务量 3-时效统计
//            mpDeliverBuryptData.put("buryptType", "2");
//            // 业务类型 8702-扫码加微营销码
//            mpDeliverBuryptData.put("serviceType", "8702");
//            boolean bl1 = mshopPlugKafkaProInterface.deliverBuryptData(mpDeliverBuryptData);
//            if (bl1) {
//                logger.info("上送埋点数据成功--扫码加微营销码");
//            } else {
//                logger.info("上送埋点数据失败--扫码加微营销码");
//            }

            // 根据OpenId获取UnionId
            TblWechatAppletUserKey tblWechatAppletUserKey = new TblWechatAppletUserKey();
            tblWechatAppletUserKey.setWechatAppId(appCustAppletConfig.getAppId());
            tblWechatAppletUserKey.setWechatOpenId(getCustInfoByUnionIdRequestEntity.getCustTokenId());
            TblWechatAppletUser tblWechatAppletUser = mshopDbaMobileCustMngSelectInterface.selectByPrimaryKeyTblWechatAppletUserMapper(tblWechatAppletUserKey);
            if (tblWechatAppletUser == null) {
                logger.info(MessageConst.RETURN_MSG_2000120007 + MessageConst.RETURN_MSG_2000120009);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_2000120009, getCustInfoByUnionIdResponseEntity.getGetCustInfoByUnionIdResponseEntityMap());
                return;
            }
            if (super.isEmpty(tblWechatAppletUser.getWechatUniqueIdent())) {
                logger.info(MessageConst.RETURN_MSG_2000120008 + MessageConst.RETURN_MSG_2000120009);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_2000120009, getCustInfoByUnionIdResponseEntity.getGetCustInfoByUnionIdResponseEntityMap());
                return;
            }

            // 根据UnionId获取ECIF客户号
            MshopDockEsbECIFC013000446ReqEntity mshopDockEsbECIFC013000446ReqEntity = new MshopDockEsbECIFC013000446ReqEntity();
            mshopDockEsbECIFC013000446ReqEntity.setUnionId(tblWechatAppletUser.getWechatUniqueIdent());
            mshopDockEsbECIFC013000446ReqEntity.setLableType("101");
            MshopDockEsbECIFC013000446RespEntity mshopDockEsbECIFC013000446RespEntity
                    = mshopDockEsbECIFC0130004Interface.call46ToECIF152(mshopDockEsbECIFC013000446ReqEntity);
            if (!MessageConst.RETURN_CODE_S.equals(mshopDockEsbECIFC013000446RespEntity.getRspSt())) {
                logger.info(mshopDockEsbECIFC013000446RespEntity.getRspMsg() + MessageConst.RETURN_MSG_2000120009);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_2000120009, getCustInfoByUnionIdResponseEntity.getGetCustInfoByUnionIdResponseEntityMap());
                return;
            }

            String phone = null;  // 手机号
            String pidNo = null;  // 身份证号
            String identCustName = null; // 客户姓名
            String custId = null;  // 客户号
            String custMngId = null; // 客户经理Id
            String tokenId = null;
            String idType = null;
            if (mshopDockEsbECIFC013000446RespEntity.getLstMshopDockEsbECIFC013000446CustListRespEntity() != null
                    && mshopDockEsbECIFC013000446RespEntity.getLstMshopDockEsbECIFC013000446CustListRespEntity().size() > 0) {
                MshopDockEsbECIFC013000446CustListRespEntity mshopDockEsbECIFC013000446CustListRespEntity
                        = mshopDockEsbECIFC013000446RespEntity.getLstMshopDockEsbECIFC013000446CustListRespEntity().get(0);
                phone = mshopDockEsbECIFC013000446CustListRespEntity.getPhne();
                pidNo = mshopDockEsbECIFC013000446CustListRespEntity.getIdentNo();
                identCustName = mshopDockEsbECIFC013000446CustListRespEntity.getIdentCustName();
                custId = mshopDockEsbECIFC013000446CustListRespEntity.getCustId();
                custMngId = getCustInfoByUnionIdRequestEntity.getCustMngId();
                idType = mshopDockEsbECIFC013000446CustListRespEntity.getIdentType();
                tokenId = super.getTokenId32();

                // 存入redis
                Map<String, Object> mpParamRedis = new HashMap<String, Object>();
                mpParamRedis.put("phone", phone);
                mpParamRedis.put("pidNo", pidNo);
                mpParamRedis.put("identCustName", identCustName);
                mpParamRedis.put("custId", custId);
                mpParamRedis.put("custMngId", custMngId);
                mpParamRedis.put("idType", idType);
                cacheInterface.set(
                        RedisKeyConst.CON_APP_CUST_APPLET_COMPRS_MNG_CUSTINFO_TOKEN_KEY + tokenId,
                        mpParamRedis,
                        RedisKeyConst.CON_APP_CUST_APPLET_COMPRS_MNG_CUSTINFO_TOKEN_KEY_TIME_OUT);

            }else {
                logger.info(MessageConst.RETURN_MSG_2000000003 + MessageConst.RETURN_MSG_2000120009);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_2000120009, getCustInfoByUnionIdResponseEntity.getGetCustInfoByUnionIdResponseEntityMap());
                return;
            }

            getCustInfoByUnionIdResponseEntity.setTokenId(tokenId);
            getCustInfoByUnionIdResponseEntity.setErrorCode(MessageConst.RETURN_CODE_0);
            getCustInfoByUnionIdResponseEntity.setErrorMsg(MessageConst.RETURN_MSG_0000000000);
            getCustInfoByUnionIdResponseEntity.setNonceStr(getCustInfoByUnionIdRequestEntity.getNonceStr());
            logger.info(getCustInfoByUnionIdResponseEntity.getErrorMsg());
            super.responseCommitSuccess(resp, request, getCustInfoByUnionIdResponseEntity.getGetCustInfoByUnionIdResponseEntityMap());
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000001);
        }
    }

    /**
     * @获取添加企微客户经理二维码通过Token + 8708
     * @param request
     * @param resp
     */
    @RequestMapping(value = "/getCustMngQRCodeByUnionIdToken/", method = RequestMethod.POST)
    public void getCustMngQRCodeByUnionIdToken(HttpServletRequest request, HttpServletResponse resp) {
        Map<String, Object> mpDeliverBuryptData = new HashMap<String, Object>();


        boolean bl0 = false;
        // 请求报文
        GetCustMngQRCodeByUnionIdTokenRequestEntity getCustMngQRCodeByUnionIdTokenRequestEntity = null;
        // 应答报文
        GetCustMngQRCodeByUnionIdTokenResponseEntity getCustMngQRCodeByUnionIdTokenResponseEntity = null;

        String custId = null;
        String identCustName = null;
        String phone = null;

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
            getCustMngQRCodeByUnionIdTokenRequestEntity = GetCustMngQRCodeByUnionIdTokenRequestEntity.getGetCustMngQRCodeByUnionIdTokenRequestEntity(appCustAppletConfig.getAppKey(), reqMap);

            // 应答报文
            getCustMngQRCodeByUnionIdTokenResponseEntity = new GetCustMngQRCodeByUnionIdTokenResponseEntity();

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
            mpDeliverBuryptData = getCustMngQRCodeByUnionIdTokenRequestEntity.getGetCustMngQRCodeByUnionIdTokenRequestEntityBodyMap();

            // 获取token
            String tokenId = getCustMngQRCodeByUnionIdTokenRequestEntity.getTokenId();
            // 根据token 获取redis数据
            Object obj = cacheInterface.get(RedisKeyConst.CON_APP_CUST_APPLET_COMPRS_MNG_CUSTINFO_TOKEN_KEY + tokenId);
            if(obj == null){
                logger.info("getCustMngQRCodeByUnionIdToken--redis数据过期");
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000014, getCustMngQRCodeByUnionIdTokenResponseEntity.getGetCustMngQRCodeByUnionIdTokenResponseEntityMap());
                return;
            }

            Map<String, Object> mpParam = (Map<String, Object>) obj;
            phone = (String) mpParam.get("phone");  // 手机号
            String pidNo = (String) mpParam.get("pidNo");  // 身份证号
            identCustName = (String) mpParam.get("identCustName"); // 客户姓名
            custId = (String) mpParam.get("custId");  // 客户号
            String custMngId = (String) mpParam.get("custMngId"); // 客户经理Id
            mpDeliverBuryptData.put("wechatAppId", appCustAppletConfig.getAppId());
            mpDeliverBuryptData.put("custMngId", custMngId);
            mpDeliverBuryptData.put("ori","QWS");

            String hrNum = null;
            String hrNumName = null;
            // 8704-加微营销码展示客户经理二维码数
            String serviceType = "8704";
            String productType = CommonsConst.PRODUCT_TYPE_PERSONE_MNG;

            // 根据客户号查询CRM系统得客户所属客户经理
            MshopDockEsbCRMC013000449ReqEntity mshopDockEsbCRMC013000449ReqEntity = new MshopDockEsbCRMC013000449ReqEntity();
            mshopDockEsbCRMC013000449ReqEntity.setCustId(custId);
            MshopDockEsbCRMC013000449RespEntity mshopDockEsbCRMC013000449RespEntity
                    = mshopDockEsbCRMC0130004Interface.call49To2001(mshopDockEsbCRMC013000449ReqEntity);
            if (!MessageConst.RETURN_CODE_S.equals(mshopDockEsbCRMC013000449RespEntity.getRspSt())) {
                logger.info(MessageConst.RETURN_MSG_2000000003 + mshopDockEsbCRMC013000449RespEntity.getRspMsg());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_2000120009, getCustMngQRCodeByUnionIdTokenResponseEntity.getGetCustMngQRCodeByUnionIdTokenResponseEntityMap());
                bl0 = true;
                return;
            }
            if (!"0000".equals(mshopDockEsbCRMC013000449RespEntity.getCode())) {
                logger.info(MessageConst.RETURN_MSG_2000000003 + mshopDockEsbCRMC013000449RespEntity.getMsg());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_2000120009, getCustMngQRCodeByUnionIdTokenResponseEntity.getGetCustMngQRCodeByUnionIdTokenResponseEntityMap());
                bl0 = true;
                return;
            }

            // 机构编号
            getCustMngQRCodeByUnionIdTokenResponseEntity.setOutletsOrg(mshopDockEsbCRMC013000449RespEntity.getOrgId());
            // 机构名称
            getCustMngQRCodeByUnionIdTokenResponseEntity.setOutletsName(mshopDockEsbCRMC013000449RespEntity.getOrgName());
            // 员工名称
            getCustMngQRCodeByUnionIdTokenResponseEntity.setStaffName(mshopDockEsbCRMC013000449RespEntity.getMgrName());
            // 客户经理编号
            if (super.isNotEmpty(mshopDockEsbCRMC013000449RespEntity.getMgrId())
                    && mshopDockEsbCRMC013000449RespEntity.getMgrId().startsWith("V")) {
                logger.info(MessageConst.RETURN_MSG_2000120011 + mshopDockEsbCRMC013000449RespEntity.getMgrId());
            } else {
                getCustMngQRCodeByUnionIdTokenResponseEntity.setHrNum(mshopDockEsbCRMC013000449RespEntity.getMgrId());
                hrNum = getCustMngQRCodeByUnionIdTokenResponseEntity.getHrNum();
                mpDeliverBuryptData.put("reserve1", getCustMngQRCodeByUnionIdTokenResponseEntity.getHrNum());

            }

            // 如CRM未返回客户经理信息，则根据网点机构查支行机构在查询直营经理信息
            if (super.isEmpty(hrNum)) {

                if (super.isEmpty(mshopDockEsbCRMC013000449RespEntity.getOrgId())) {
                    logger.info(MessageConst.RETURN_MSG_2000120010 + mshopDockEsbCRMC013000449RespEntity.getMsg() + MessageConst.RETURN_MSG_2000120009);
                    super.responseCommitError(resp, request, MessageConst.RETURN_MSG_2000120009, getCustMngQRCodeByUnionIdTokenResponseEntity.getGetCustMngQRCodeByUnionIdTokenResponseEntityMap());
                    bl0 = true;
                    return;
                } else {
                    Map<String, Object> mpRespArtif = mshopDbaMobileOrgMngSelectInterface.getOrgInfoByOrgNo(
                            mshopDockEsbCRMC013000449RespEntity.getOrgId());
                    if (!MessageConst.RETURN_CODE_0.equals(mpRespArtif.get("errorCode"))) {
                        logger.info(MessageConst.RETURN_MSG_2000120010 + mpRespArtif.get("errorMsg") + MessageConst.RETURN_MSG_2000120009);
                        super.responseCommitError(resp, request, MessageConst.RETURN_MSG_2000120009, getCustMngQRCodeByUnionIdTokenResponseEntity.getGetCustMngQRCodeByUnionIdTokenResponseEntityMap());
                        bl0 = true;
                        return;
                    }
                    // 法人机构号
                    String artifOrgNo = (String) mpRespArtif.get("artifOrgNo");
                    if ("0000".equals(artifOrgNo)) {
                        artifOrgNo = mshopDockEsbCRMC013000449RespEntity.getOrgId();
                    }
                    Map<String, Object> mpRespHrNum = mshopDbaMobileCommonMngSelectInterface.getCodeValueInfo(
                            CommonsConst.APP_ID_MSHOP, "1017", artifOrgNo);
                    if (!MessageConst.RETURN_CODE_0.equals(mpRespHrNum.get("errorCode"))) {
                        logger.info(MessageConst.RETURN_MSG_2000120010 + mpRespHrNum.get("errorMsg") + MessageConst.RETURN_MSG_2000120009);
                        super.responseCommitError(resp, request, MessageConst.RETURN_MSG_2000120009, getCustMngQRCodeByUnionIdTokenResponseEntity.getGetCustMngQRCodeByUnionIdTokenResponseEntityMap());
                        bl0 = true;
                        return;
                    }
                    String constName = (String) mpRespHrNum.get("constName");
                    String constValue = (String) mpRespHrNum.get("constValue");
                    if (super.isNotEmpty(constName)) {
                        if (constName.indexOf(",") >= 0) {
                            String[] constNameN = constName.split(",");
                            String[] constValueN = constValue.split(",");
                            int i = super.random(constNameN.length);
                            if (i == 0) {
                                hrNum = constNameN[i];
                                hrNumName = constValueN[i];
                            } else {
                                hrNum = constNameN[i - 1];
                                hrNumName = constValueN[i - 1];
                            }
                        } else {
                            hrNum = constName;
                            hrNumName = constValue;
                        }
                        // 8706-加微营销码展示直营经理二维码数
                        serviceType = "8706";
                        productType = CommonsConst.PRODUCT_TYPE_DIRECTSA_MNG;
                        getCustMngQRCodeByUnionIdTokenResponseEntity.setCustMngType(CommonsConst.CUST_MNG_TYPE_2);
                        // 员工名称
                        getCustMngQRCodeByUnionIdTokenResponseEntity.setStaffName(hrNumName);
                        // 客户经理编号
                        getCustMngQRCodeByUnionIdTokenResponseEntity.setHrNum(hrNum);
                    }
                }
            }


            // 根据客户经理信息在企微获取企微活码信息
            if (super.isNotEmpty(hrNum)) {
                Map<String, Object> mpCustMng = mshopDockInsideDirectcQwsQueryInterface.getQwsTokenInfo(appCustAppletConfig.getMerchantId(), hrNum);
                String qwsQRCodeAddr = null;
                if (mpCustMng != null && mpCustMng.size() > 0) {
                    // 企微二维码地址
                    qwsQRCodeAddr = (String) mpCustMng.get("qwsQRCodeAddr");
                }
                if (super.isNotEmpty(qwsQRCodeAddr)) {
                    getCustMngQRCodeByUnionIdTokenResponseEntity.setCustMngType(CommonsConst.CUST_MNG_TYPE_1);
                    getCustMngQRCodeByUnionIdTokenResponseEntity.setQwsQRCodeAddr(qwsQRCodeAddr);
                    getCustMngQRCodeByUnionIdTokenResponseEntity.setErrorCode(MessageConst.RETURN_CODE_0);
                    getCustMngQRCodeByUnionIdTokenResponseEntity.setErrorMsg(MessageConst.RETURN_MSG_2000000001);
                    // 埋点类型 1-访问量 2-业务量 3-时效统计
                    mpDeliverBuryptData.put("buryptType", "2");
                    // 业务类型 8704-加微营销码展示客户经理二维码数
                    mpDeliverBuryptData.put("serviceType", serviceType);
                    // 加微营销码 该字段为身份证号
                    mpDeliverBuryptData.put("productId", custId);
                    // 加微营销码 该字段为手机号
                    mpDeliverBuryptData.put("productName", identCustName);
                    // 加微营销码 该字段为手机号
                    mpDeliverBuryptData.put("productGroup", phone);
                    // 加微营销码 该字段为产品类型 直营经理、管户经理
                    mpDeliverBuryptData.put("productType", productType);

                    mpDeliverBuryptData.put("reserve1", hrNum);

                    boolean bl = mshopPlugKafkaProInterface.deliverBuryptData(mpDeliverBuryptData);
                    if (bl) {
                        logger.info("上送埋点数据成功--加微营销码展示客户经理二维码数");
                    } else {
                        logger.info("上送埋点数据失败--加微营销码展示客户经理二维码数");
                    }
                } else {
                    logger.info(MessageConst.RETURN_MSG_2000000003 + MessageConst.RETURN_MSG_2000120009);
                    super.responseCommitError(resp, request, MessageConst.RETURN_MSG_2000120009, getCustMngQRCodeByUnionIdTokenResponseEntity.getGetCustMngQRCodeByUnionIdTokenResponseEntityMap());
                    bl0 = true;
                    return;
                }
                // 以上都没有的场合返回报错，直接展示公众号二维码 与原逻辑不一样了
            } else {
                logger.info(MessageConst.RETURN_MSG_2000000003 + MessageConst.RETURN_MSG_2000120009);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_2000120009, getCustMngQRCodeByUnionIdTokenResponseEntity.getGetCustMngQRCodeByUnionIdTokenResponseEntityMap());
                bl0 = true;
                return;
            }
            // 随机字符串
            getCustMngQRCodeByUnionIdTokenResponseEntity.setNonceStr(getCustMngQRCodeByUnionIdTokenRequestEntity.getNonceStr());
            logger.info(getCustMngQRCodeByUnionIdTokenResponseEntity.getErrorMsg());
            super.responseCommitSuccess(resp, request, getCustMngQRCodeByUnionIdTokenResponseEntity.getGetCustMngQRCodeByUnionIdTokenResponseEntityMap());
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000001);
        } finally {
            if(bl0){
                // 以上都没有的场合返回公众号信息
                logger.info(MessageConst.RETURN_MSG_2000120010);
                // 应答报文
                getCustMngQRCodeByUnionIdTokenResponseEntity.setNonceStr(getCustMngQRCodeByUnionIdTokenRequestEntity.getNonceStr());
                getCustMngQRCodeByUnionIdTokenResponseEntity.setCustMngType(CommonsConst.CUST_MNG_TYPE_3);
                getCustMngQRCodeByUnionIdTokenResponseEntity.setQwsQRCodeAddr(appCustAppletConfig.getWechatOfficlNoQRCode());
                getCustMngQRCodeByUnionIdTokenResponseEntity.setErrorCode(MessageConst.RETURN_CODE_0);
                getCustMngQRCodeByUnionIdTokenResponseEntity.setErrorMsg(MessageConst.RETURN_MSG_2000000001);
                super.responseCommitSuccess(resp, request, getCustMngQRCodeByUnionIdTokenResponseEntity.getGetCustMngQRCodeByUnionIdTokenResponseEntityMap());

                mpDeliverBuryptData.put("wechatAppId", appCustAppletConfig.getAppId());


                // 埋点类型 1-访问量 2-业务量 3-时效统计
                mpDeliverBuryptData.put("buryptType", "2");
                // 业务类型 8708-加微营销码展示公众号二维码数
                mpDeliverBuryptData.put("serviceType", "8708");
                // 加微营销码 该字段为身份证号
                mpDeliverBuryptData.put("productId", custId);
                // 加微营销码 该字段为手机号
                mpDeliverBuryptData.put("productName", identCustName);
                // 加微营销码 该字段为手机号
                mpDeliverBuryptData.put("productGroup", phone);
                // 加微营销码 该字段为产品类型 直营经理、管户经理
                mpDeliverBuryptData.put("productType", CommonsConst.PRODUCT_TYPE_OFFICL_NO);
                try {
                    boolean bl1 = mshopPlugKafkaProInterface.deliverBuryptData(mpDeliverBuryptData);
                    if (bl1) {
                        logger.info("上送埋点数据成功--加微营销码展示公众号二维码数");
                    } else {
                        logger.info("上送埋点数据失败--加微营销码展示公众号二维码数");
                    }
                } catch (Exception e) {
                    logger.error(e.getMessage(), e);
                    super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000001);
                }
                return;
            }
        }
    }

    /**
     * @获取客户基本信息通过手机号和身份证后六位并验证短信验证码
     * @param request
     * @param resp
     */
    @RequestMapping(value = "/getCustInfoByPhoneAndIdNoSix/", method = RequestMethod.POST)
    public void getCustInfoByPhoneAndIdNoSix(HttpServletRequest request, HttpServletResponse resp) {
        boolean bl = false;
        Map<String, Object> mpDeliverBuryptData = new HashMap<String, Object>();
        GetCustInfoByPhoneAndIdNoSixRequestEntity getCustInfoByPhoneAndIdNoSixRequestEntity = null;
        GetCustInfoByPhoneAndIdNoSixResponseEntity getCustInfoByPhoneAndIdNoSixResponseEntity = null;
        String phone = null;
        String pidNo = null;
        String identCustName = null;
        String custId = null;
        String idType = null;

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
            getCustInfoByPhoneAndIdNoSixRequestEntity = GetCustInfoByPhoneAndIdNoSixRequestEntity.getGetCustInfoByPhoneAndIdNoSixRequestEntity(appCustAppletConfig.getAppKey(), reqMap);

            // 应答报文
            getCustInfoByPhoneAndIdNoSixResponseEntity = new GetCustInfoByPhoneAndIdNoSixResponseEntity();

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

            mpDeliverBuryptData = getCustInfoByPhoneAndIdNoSixRequestEntity.getGetCustInfoByPhoneAndIdNoSixRequestEntityBodyMap();
            mpDeliverBuryptData.put("wechatAppId", appCustAppletConfig.getAppId());

            phone = getCustInfoByPhoneAndIdNoSixRequestEntity.getPhone();
            //验短信验证码
            Map<String, Object> mpParam = new HashMap<String, Object>();
            mpParam.put("phone", phone);
            mpParam.put("mchntNo", getCustInfoByPhoneAndIdNoSixRequestEntity.getMchntNo());
            mpParam.put("smsTokenId", getCustInfoByPhoneAndIdNoSixRequestEntity.getSmsTokenId());
            mpParam.put("smsVerCode", getCustInfoByPhoneAndIdNoSixRequestEntity.getSmsVerCode());
            Map<String, Object> respMap = mshopDockInsideDirectcOpenQueryInterface.verPhoneVerCode(mpParam);
            if(!MessageConst.RETURN_CODE_0.equals((String) respMap.get("errorCode"))){
                logger.info("短信验证失败! 错误码: " + (String) respMap.get("errorCode") + " 错误信息: " + (String) respMap.get("errorMsg"));
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_2000130013, getCustInfoByPhoneAndIdNoSixResponseEntity.getGetCustInfoByPhoneAndIdNoSixResponseEntityMap());
                return;
            }
            // 根据手机号获取ECIF客户号
            MshopDockEsbECIFC013000116ReqEntity mshopDockEsbECIFC013000116ReqEntity = new MshopDockEsbECIFC013000116ReqEntity();
            mshopDockEsbECIFC013000116ReqEntity.setCurPag("1");
            mshopDockEsbECIFC013000116ReqEntity.setPagNo("20");
            mshopDockEsbECIFC013000116ReqEntity.setContmethInfo(
                    getCustInfoByPhoneAndIdNoSixRequestEntity.getPhone());
            MshopDockEsbECIFC013000116RespEntity mshopDockEsbECIFC013000116RespEntity
                    = mshopDockEsbECIFC0130001Interface.call16ToECIF123(mshopDockEsbECIFC013000116ReqEntity);
            if (!MessageConst.RETURN_CODE_S.equals(mshopDockEsbECIFC013000116RespEntity.getRspSt())) {
                logger.info(MessageConst.RETURN_MSG_2000120010 + mshopDockEsbECIFC013000116RespEntity.getRspMsg());
                bl = true;
                return;
            }
            if (mshopDockEsbECIFC013000116RespEntity.getLstMshopDockEsbECIFC013000116ContmentListRespEntity() != null
                    && mshopDockEsbECIFC013000116RespEntity.getLstMshopDockEsbECIFC013000116ContmentListRespEntity().size() > 0) {
                for (MshopDockEsbECIFC013000116ContmentListRespEntity mshopDockEsbECIFC013000116ContmentListRespEntity
                        : mshopDockEsbECIFC013000116RespEntity.getLstMshopDockEsbECIFC013000116ContmentListRespEntity()) {
                    if (super.isNotEmpty(mshopDockEsbECIFC013000116ContmentListRespEntity.getIdentNo())
                            && mshopDockEsbECIFC013000116ContmentListRespEntity.getIdentNo().endsWith(
                            getCustInfoByPhoneAndIdNoSixRequestEntity.getPidNo())) {
                        custId = mshopDockEsbECIFC013000116ContmentListRespEntity.getCustId();
                        pidNo = mshopDockEsbECIFC013000116ContmentListRespEntity.getIdentNo();
                        identCustName = mshopDockEsbECIFC013000116ContmentListRespEntity.getCustomname();
                        idType = mshopDockEsbECIFC013000116ContmentListRespEntity.getIdentType();
                        break;
                    }
                }

                if (super.isEmpty(custId)) {
                    logger.info(MessageConst.RETURN_MSG_2000120010 + "ECIF客户信息未匹配到身份证后6位-" + getCustInfoByPhoneAndIdNoSixRequestEntity.getPidNo());
                    bl = true;
                    return;
                }
            }else {
                logger.info(MessageConst.RETURN_MSG_2000120010 + mshopDockEsbECIFC013000116RespEntity.getRspMsg());
                bl = true;
                return;
            }
            String tokenId = super.getTokenId32();
            // 存入redis
            Map<String, Object> mpParamRedis = new HashMap<String, Object>();
            mpParamRedis.put("phone", phone);
            mpParamRedis.put("pidNo", pidNo);
            mpParamRedis.put("identCustName", identCustName);
            mpParamRedis.put("custId", custId);
            mpParamRedis.put("custMngId", getCustInfoByPhoneAndIdNoSixRequestEntity.getCustMngId());
            mpParamRedis.put("idType",idType);

            cacheInterface.set(
                    RedisKeyConst.CON_APP_CUST_APPLET_COMPRS_MNG_CUSTINFO_TOKEN_KEY + tokenId,
                    mpParamRedis,
                    RedisKeyConst.CON_APP_CUST_APPLET_COMPRS_MNG_CUSTINFO_TOKEN_KEY_TIME_OUT);

            getCustInfoByPhoneAndIdNoSixResponseEntity.setTokenId(tokenId);
            getCustInfoByPhoneAndIdNoSixResponseEntity.setNonceStr(getCustInfoByPhoneAndIdNoSixRequestEntity.getNonceStr());
            getCustInfoByPhoneAndIdNoSixResponseEntity.setErrorCode(MessageConst.RETURN_CODE_0);
            getCustInfoByPhoneAndIdNoSixResponseEntity.setErrorMsg(MessageConst.RETURN_MSG_2000000001);
            logger.info(getCustInfoByPhoneAndIdNoSixResponseEntity.getErrorMsg());
            super.responseCommitSuccess(resp, request, getCustInfoByPhoneAndIdNoSixResponseEntity.getGetCustInfoByPhoneAndIdNoSixResponseEntityMap());
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000001);
        } finally {
            if (bl) {
                // 以上都没有的场合返回公众号信息
                logger.info(MessageConst.RETURN_MSG_2000120010);
                getCustInfoByPhoneAndIdNoSixResponseEntity.setNonceStr(getCustInfoByPhoneAndIdNoSixRequestEntity.getNonceStr());
                getCustInfoByPhoneAndIdNoSixResponseEntity.setCustMngType(CommonsConst.CUST_MNG_TYPE_3);
                getCustInfoByPhoneAndIdNoSixResponseEntity.setQwsQRCodeAddr(appCustAppletConfig.getWechatOfficlNoQRCode());
                getCustInfoByPhoneAndIdNoSixResponseEntity.setErrorCode(MessageConst.RETURN_CODE_0);
                getCustInfoByPhoneAndIdNoSixResponseEntity.setErrorMsg(MessageConst.RETURN_MSG_2000000001);
                super.responseCommitSuccess(resp, request, getCustInfoByPhoneAndIdNoSixResponseEntity.getGetCustInfoByPhoneAndIdNoSixResponseEntityMap());

                // 埋点类型 1-访问量 2-业务量 3-时效统计
                mpDeliverBuryptData.put("buryptType", "2");
                // 业务类型 8708-加微营销码展示公众号二维码数
                mpDeliverBuryptData.put("serviceType", "8708");
                // 加微营销码 该字段为身份证号
                mpDeliverBuryptData.put("productId", custId);
                // 加微营销码 该字段为手机号
                mpDeliverBuryptData.put("productName", identCustName);
                // 加微营销码 该字段为手机号
                mpDeliverBuryptData.put("productGroup", phone);
                // 加微营销码 该字段为产品类型 直营经理、管户经理
                mpDeliverBuryptData.put("productType", CommonsConst.PRODUCT_TYPE_OFFICL_NO);
                try {
                    boolean bl0 = mshopPlugKafkaProInterface.deliverBuryptData(mpDeliverBuryptData);
                    if (bl0) {
                        logger.info("上送埋点数据成功--加微营销码展示公众号二维码数");
                    } else {
                        logger.info("上送埋点数据失败--加微营销码展示公众号二维码数");
                    }
                } catch (Exception e) {
                    logger.error(e.getMessage(), e);
                    super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000001);
                }
                return;
            }
        }
    }

    /**
     * @获取添加企微客户经理二维码手机号通过Token
     * @param request
     * @param resp
     */
    @RequestMapping(value = "/getCustMngQRCodePhoneByPhoneAndIdNoSixToken/", method = RequestMethod.POST)
    public void getCustMngQRCodePhoneByPhoneAndIdNoSixToken(HttpServletRequest request, HttpServletResponse resp) {
        boolean bl = false;
        Map<String, Object> mpDeliverBuryptData = new HashMap<String, Object>();
        GetCustMngQRCodePhoneByPhoneAndIdNoSixTokenResponseEntity
                getCustMngQRCodePhoneByPhoneAndIdNoSixTokenResponseEntity = null;

        GetCustMngQRCodePhoneByPhoneAndIdNoSixTokenRequestEntity
                getCustMngQRCodePhoneByPhoneAndIdNoSixTokenRequestEntity = null;
        String phone = null;
        String pidNo = null;
        String identCustName = null;
        String custId = null;
        String custMngId = null;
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
            getCustMngQRCodePhoneByPhoneAndIdNoSixTokenRequestEntity = GetCustMngQRCodePhoneByPhoneAndIdNoSixTokenRequestEntity.getGetCustMngQRCodePhoneByPhoneAndIdNoSixTokenRequestEntity(appCustAppletConfig.getAppKey(), reqMap);

            // 应答报文
            getCustMngQRCodePhoneByPhoneAndIdNoSixTokenResponseEntity = new GetCustMngQRCodePhoneByPhoneAndIdNoSixTokenResponseEntity();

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

            String tokenId = getCustMngQRCodePhoneByPhoneAndIdNoSixTokenRequestEntity.getTokenId();
            Object obj = cacheInterface.get(RedisKeyConst.CON_APP_CUST_APPLET_COMPRS_MNG_CUSTINFO_TOKEN_KEY + tokenId);
            if(obj == null){
                logger.info("getCustMngQRCodePhoneByPhoneAndIdNoSixToken--redis数据过期");
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000014, getCustMngQRCodePhoneByPhoneAndIdNoSixTokenResponseEntity.getGetCustMngQRCodePhoneByPhoneAndIdNoSixTokenResponseEntityMap());
                return;
            }

            Map<String, Object> mpParam = (Map<String, Object>) obj;
            phone = (String) mpParam.get("phone");  // 手机号
            pidNo = (String) mpParam.get("pidNo");  // 身份证号
            identCustName = (String) mpParam.get("identCustName"); // 客户姓名
            custId = (String) mpParam.get("custId");  // 客户号
            custMngId = (String) mpParam.get("custMngId");  // 客户号
            mpDeliverBuryptData = getCustMngQRCodePhoneByPhoneAndIdNoSixTokenRequestEntity.getGetCustMngQRCodePhoneByPhoneAndIdNoSixTokenRequestEntityBodyMap();
            mpDeliverBuryptData.put("wechatAppId", appCustAppletConfig.getAppId());
            mpDeliverBuryptData.put("custMngId", custMngId);
            mpDeliverBuryptData.put("ori","QWS");
            mpDeliverBuryptData.put("reserve1", getCustMngQRCodePhoneByPhoneAndIdNoSixTokenResponseEntity.getHrNum());

            String hrNum = null;
            String hrNumName = null;
            // 8704-加微营销码展示客户经理二维码数
            String serviceType = "8704";
            String productType = CommonsConst.PRODUCT_TYPE_PERSONE_MNG;

            // 根据客户号查询CRM系统得客户所属客户经理
            MshopDockEsbCRMC013000449ReqEntity mshopDockEsbCRMC013000449ReqEntity = new MshopDockEsbCRMC013000449ReqEntity();
            mshopDockEsbCRMC013000449ReqEntity.setCustId(custId);
            MshopDockEsbCRMC013000449RespEntity mshopDockEsbCRMC013000449RespEntity
                    = mshopDockEsbCRMC0130004Interface.call49To2001(mshopDockEsbCRMC013000449ReqEntity);
            if (!MessageConst.RETURN_CODE_S.equals(mshopDockEsbCRMC013000449RespEntity.getRspSt())) {
                logger.info(MessageConst.RETURN_MSG_2000120010 + mshopDockEsbCRMC013000449RespEntity.getRspMsg());
                bl = true;
                return;
            }
            if (!"0000".equals(mshopDockEsbCRMC013000449RespEntity.getCode())) {
                logger.info(MessageConst.RETURN_MSG_2000120010 + mshopDockEsbCRMC013000449RespEntity.getMsg());
                bl = true;
                return;
            }
            // 机构编号
            getCustMngQRCodePhoneByPhoneAndIdNoSixTokenResponseEntity.setOutletsOrg(mshopDockEsbCRMC013000449RespEntity.getOrgId());
            // 机构名称
            getCustMngQRCodePhoneByPhoneAndIdNoSixTokenResponseEntity.setOutletsName(mshopDockEsbCRMC013000449RespEntity.getOrgName());
            // 员工名称
            getCustMngQRCodePhoneByPhoneAndIdNoSixTokenResponseEntity.setStaffName(mshopDockEsbCRMC013000449RespEntity.getMgrName());
            // 客户经理编号
            if (super.isNotEmpty(mshopDockEsbCRMC013000449RespEntity.getMgrId())
                    && mshopDockEsbCRMC013000449RespEntity.getMgrId().startsWith("V")) {
                logger.info(MessageConst.RETURN_MSG_2000120011 + mshopDockEsbCRMC013000449RespEntity.getMgrId());
            } else {
                getCustMngQRCodePhoneByPhoneAndIdNoSixTokenResponseEntity.setHrNum(mshopDockEsbCRMC013000449RespEntity.getMgrId());
                hrNum = getCustMngQRCodePhoneByPhoneAndIdNoSixTokenResponseEntity.getHrNum();
            }
            getCustMngQRCodePhoneByPhoneAndIdNoSixTokenResponseEntity.setCustMngType(CommonsConst.CUST_MNG_TYPE_1);

            // 如CRM未返回客户经理信息，则根据网点机构查支行机构在查询直营经理信息
            if (super.isEmpty(hrNum)) {

                if (super.isEmpty(mshopDockEsbCRMC013000449RespEntity.getOrgId())) {
                    logger.info(MessageConst.RETURN_MSG_2000120010 + mshopDockEsbCRMC013000449RespEntity.getMsg());
                    bl = true;
                    return;
                } else {
                    Map<String, Object> mpRespArtif = mshopDbaMobileOrgMngSelectInterface.getOrgInfoByOrgNo(
                            mshopDockEsbCRMC013000449RespEntity.getOrgId());
                    if (!MessageConst.RETURN_CODE_0.equals(mpRespArtif.get("errorCode"))) {
                        logger.info(MessageConst.RETURN_MSG_2000120010 + mpRespArtif.get("errorMsg"));
                        bl = true;
                        return;
                    }
                    // 法人机构号
                    String artifOrgNo = (String) mpRespArtif.get("artifOrgNo");
                    if ("0000".equals(artifOrgNo)) {
                        artifOrgNo = mshopDockEsbCRMC013000449RespEntity.getOrgId();
                    }
                    Map<String, Object> mpRespHrNum = mshopDbaMobileCommonMngSelectInterface.getCodeValueInfo(
                            CommonsConst.APP_ID_MSHOP, "1017", artifOrgNo);
                    if (!MessageConst.RETURN_CODE_0.equals(mpRespHrNum.get("errorCode"))) {
                        logger.info(MessageConst.RETURN_MSG_2000120010 + mpRespHrNum.get("errorMsg"));
                        bl = true;
                        return;
                    }
                    String constName = (String) mpRespHrNum.get("constName");
                    String constValue = (String) mpRespHrNum.get("constValue");
                    if (super.isNotEmpty(constName)) {
                        if (constName.indexOf(",") >= 0) {
                            String[] constNameN = constName.split(",");
                            String[] constValueN = constValue.split(",");
                            int i = super.random(constNameN.length);
                            if (i == 0) {
                                hrNum = constNameN[i];
                                hrNumName = constValueN[i];
                            } else {
                                hrNum = constNameN[i - 1];
                                hrNumName = constValueN[i - 1];
                            }
                        } else {
                            hrNum = constName;
                            hrNumName = constValue;
                        }
                        // 8706-加微营销码展示直营经理二维码数
                        serviceType = "8706";
                        productType = CommonsConst.PRODUCT_TYPE_DIRECTSA_MNG;
                        getCustMngQRCodePhoneByPhoneAndIdNoSixTokenResponseEntity.setCustMngType(CommonsConst.CUST_MNG_TYPE_2);
                        // 员工名称
                        getCustMngQRCodePhoneByPhoneAndIdNoSixTokenResponseEntity.setStaffName(hrNumName);
                        // 客户经理编号
                        getCustMngQRCodePhoneByPhoneAndIdNoSixTokenResponseEntity.setHrNum(hrNum);
                    }
                }
            }

            // 根据客户经理信息在企微获取企微活码信息
            if (super.isNotEmpty(hrNum)) {
                Map<String, Object> mpCustMng = mshopDockInsideDirectcQwsQueryInterface.getQwsTokenInfo(appCustAppletConfig.getMerchantId(), hrNum);
                String qwsQRCodeAddr = null;
                if (mpCustMng != null && mpCustMng.size() > 0) {
                    // 网点机构
                    getCustMngQRCodePhoneByPhoneAndIdNoSixTokenResponseEntity.setOutletsOrg((String) mpCustMng.get("outletsOrg"));
                    // 企微二维码地址
                    qwsQRCodeAddr = (String) mpCustMng.get("qwsQRCodeAddr");
                }
                if (super.isNotEmpty(qwsQRCodeAddr)) {
                    getCustMngQRCodePhoneByPhoneAndIdNoSixTokenResponseEntity.setQwsQRCodeAddr(qwsQRCodeAddr);
                    getCustMngQRCodePhoneByPhoneAndIdNoSixTokenResponseEntity.setErrorCode(MessageConst.RETURN_CODE_0);
                    getCustMngQRCodePhoneByPhoneAndIdNoSixTokenResponseEntity.setErrorMsg(MessageConst.RETURN_MSG_2000000001);

                    // 埋点类型 1-访问量 2-业务量 3-时效统计
                    mpDeliverBuryptData.put("buryptType", "2");
                    // 业务类型 8704-加微营销码展示客户经理二维码数 8406-加微营销码展示直营经理二维码数
                    mpDeliverBuryptData.put("serviceType", serviceType);
                    // 加微营销码 该字段为身份证号
                    mpDeliverBuryptData.put("productId", custId);
                    // 加微营销码 该字段为手机号
                    mpDeliverBuryptData.put("productName", identCustName);
                    // 加微营销码 该字段为手机号
                    mpDeliverBuryptData.put("productGroup", phone);
                    // 加微营销码 该字段为产品类型 直营经理、管户经理
                    mpDeliverBuryptData.put("productType", productType);
                    // 加微营销码 该字段为6位人力资源编号
                    mpDeliverBuryptData.put("reserve1", hrNum);
                    boolean bl0 = mshopPlugKafkaProInterface.deliverBuryptData(mpDeliverBuryptData);
                    if (bl0) {
                        if ("8704".equals(serviceType)) {
                            logger.info("上送埋点数据成功--加微营销码展示客户经理二维码数");
                        } else {
                            logger.info("上送埋点数据成功--加微营销码展示直营经理二维码数");
                        }
                    } else {
                        if ("8704".equals(serviceType)) {
                            logger.info("上送埋点数据失败--加微营销码展示客户经理二维码数");
                        } else {
                            logger.info("上送埋点数据失败--加微营销码展示直营经理二维码数");
                        }
                    }
                } else {
                    // 以上都没有的场合返回公众号信息
                    logger.info(MessageConst.RETURN_MSG_2000120010);
                    bl = true;
                    return;
                }
            }
            getCustMngQRCodePhoneByPhoneAndIdNoSixTokenResponseEntity.setErrorCode(MessageConst.RETURN_CODE_0);
            getCustMngQRCodePhoneByPhoneAndIdNoSixTokenResponseEntity.setErrorMsg(MessageConst.RETURN_MSG_2000000001);
            // 随机字符串
            getCustMngQRCodePhoneByPhoneAndIdNoSixTokenResponseEntity.setNonceStr(getCustMngQRCodePhoneByPhoneAndIdNoSixTokenRequestEntity.getNonceStr());
            logger.info(getCustMngQRCodePhoneByPhoneAndIdNoSixTokenResponseEntity.getErrorMsg());
            super.responseCommitSuccess(resp, request, getCustMngQRCodePhoneByPhoneAndIdNoSixTokenResponseEntity.getGetCustMngQRCodePhoneByPhoneAndIdNoSixTokenResponseEntityMap());
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000001);
        } finally {
            if (bl) {
                // 以上都没有的场合返回公众号信息
                logger.info(MessageConst.RETURN_MSG_2000120010);
                getCustMngQRCodePhoneByPhoneAndIdNoSixTokenResponseEntity.setNonceStr(getCustMngQRCodePhoneByPhoneAndIdNoSixTokenRequestEntity.getNonceStr());
                getCustMngQRCodePhoneByPhoneAndIdNoSixTokenResponseEntity.setCustMngType(CommonsConst.CUST_MNG_TYPE_3);
                getCustMngQRCodePhoneByPhoneAndIdNoSixTokenResponseEntity.setQwsQRCodeAddr(appCustAppletConfig.getWechatOfficlNoQRCode());
                getCustMngQRCodePhoneByPhoneAndIdNoSixTokenResponseEntity.setErrorCode(MessageConst.RETURN_CODE_0);
                getCustMngQRCodePhoneByPhoneAndIdNoSixTokenResponseEntity.setErrorMsg(MessageConst.RETURN_MSG_2000000001);
                super.responseCommitSuccess(resp, request, getCustMngQRCodePhoneByPhoneAndIdNoSixTokenResponseEntity.getGetCustMngQRCodePhoneByPhoneAndIdNoSixTokenResponseEntityMap());

                // 埋点类型 1-访问量 2-业务量 3-时效统计
                mpDeliverBuryptData.put("buryptType", "2");
                // 业务类型 8708-加微营销码展示公众号二维码数
                mpDeliverBuryptData.put("serviceType", "8708");
                // 加微营销码 该字段为身份证号
                mpDeliverBuryptData.put("productId", custId);
                // 加微营销码 该字段为手机号
                mpDeliverBuryptData.put("productName", identCustName);
                // 加微营销码 该字段为手机号
                mpDeliverBuryptData.put("productGroup", phone);
                // 加微营销码 该字段为产品类型 直营经理、管户经理
                mpDeliverBuryptData.put("productType", CommonsConst.PRODUCT_TYPE_OFFICL_NO);
                try {
                    boolean bl0 = mshopPlugKafkaProInterface.deliverBuryptData(mpDeliverBuryptData);
                    if (bl0) {
                        logger.info("上送埋点数据成功--加微营销码展示公众号二维码数");
                    } else {
                        logger.info("上送埋点数据失败--加微营销码展示公众号二维码数");
                    }
                } catch (Exception e) {
                    logger.error(e.getMessage(), e);
                    super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000001);
                }
                return;
            }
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
            // 发送短信验证码
            Map<String, Object> mpParam = new HashMap<String, Object>();
            mpParam.put("mchntNo", sendMsgCodeRequestEntity.getMchntNo());
            mpParam.put("phone", sendMsgCodeRequestEntity.getPhone());
            mpParam.put("messageFlag", sendMsgCodeRequestEntity.getMessageFlag());
            mpParam.put("sendOrg", sendMsgCodeRequestEntity.getSendOrg());
            Map<String, Object> respMap = mshopDockInsideDirectcOpenQueryInterface.sendPhoneVerCode(mpParam);
            logger.info("验证短信验证码返回信息: " + respMap.toString());
            if(!MessageConst.RETURN_CODE_0.equals((String) respMap.get("errorCode"))){
                logger.info("短信验证失败! 错误码: " + (String) respMap.get("errorCode") + " 错误信息: " + (String) respMap.get("errorMsg"));
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000001, sendMsgCodeResponseEntity.getSendMsgCodeResponseEntityMap());
                return;
            }
            sendMsgCodeResponseEntity.setSmsTokenId((String) respMap.get("smsTokenId"));
            sendMsgCodeResponseEntity.setErrorCode(MessageConst.RETURN_CODE_0);
            sendMsgCodeResponseEntity.setErrorMsg(MessageConst.RETURN_MSG_2000000001);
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
        boolean bl = false;
        Map<String, Object> mpDeliverBuryptData = new HashMap<String, Object>();
        MobileBankGetCustMngByTokenResponseEntity mobileBankGetCustMngByTokenResponseEntity = null;
        MobileBankGetCustMngByTokenRequestEntity mobileBankGetCustMngByTokenRequestEntity = null;
        String phone = null;
        String pidNo = null;
        String identCustName = null;
        String custId = null;
        String custMngId = null;
        String ori = null;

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
            mobileBankGetCustMngByTokenRequestEntity = MobileBankGetCustMngByTokenRequestEntity.getMobileBankGetCustMngByTokenRequestEntity(appCustAppletConfig.getAppKey(), reqMap);

            // 应答报文
            mobileBankGetCustMngByTokenResponseEntity = new MobileBankGetCustMngByTokenResponseEntity();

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

            String tokenId = mobileBankGetCustMngByTokenRequestEntity.getTokenId();
            Object obj = cacheInterface.get(RedisKeyConst.CON_APP_CUST_APPLET_COMPRS_MNG_CUSTINFO_TOKEN_KEY + tokenId);
            if(obj == null){
                logger.info(" mobileBankGetCustMngByToken--redis数据过期");
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000014, mobileBankGetCustMngByTokenResponseEntity.getMobileBankGetCustMngByTokenResponseEntityMap());
                return;
            }

            Map<String, Object> mpParam = (Map<String, Object>) obj;
            phone = (String) mpParam.get("phone");  // 手机号
            pidNo = (String) mpParam.get("pidNo");  // 身份证号
            identCustName = (String) mpParam.get("identCustName"); // 客户姓名
            custId = (String) mpParam.get("custId");  // 客户号
            custMngId = (String) mpParam.get("custMngId");  // 客户经理号
            ori = (String) mpParam.get("ori");

            mpDeliverBuryptData = mobileBankGetCustMngByTokenRequestEntity.getMobileBankGetCustMngByTokenRequestEntityBodyMap();
            mpDeliverBuryptData.put("wechatAppId", appCustAppletConfig.getAppId());
            mpDeliverBuryptData.put("custMngId", custMngId);
            mpDeliverBuryptData.put("ori",ori);

            String hrNum = null;
            String hrNumName = null;
            // 8704-加微营销码展示客户经理二维码数
            String serviceType = "8704";
            String productType = CommonsConst.PRODUCT_TYPE_PERSONE_MNG;

            // 根据客户号查询CRM系统得客户所属客户经理
            MshopDockEsbCRMC013000449ReqEntity mshopDockEsbCRMC013000449ReqEntity = new MshopDockEsbCRMC013000449ReqEntity();
            mshopDockEsbCRMC013000449ReqEntity.setCustId(custId);
            MshopDockEsbCRMC013000449RespEntity mshopDockEsbCRMC013000449RespEntity
                    = mshopDockEsbCRMC0130004Interface.call49To2001(mshopDockEsbCRMC013000449ReqEntity);
            if (!MessageConst.RETURN_CODE_S.equals(mshopDockEsbCRMC013000449RespEntity.getRspSt())) {
                logger.info(MessageConst.RETURN_MSG_2000120010 + mshopDockEsbCRMC013000449RespEntity.getRspMsg());
                bl = true;
                return;
            }
            if (!"0000".equals(mshopDockEsbCRMC013000449RespEntity.getCode())) {
                logger.info(MessageConst.RETURN_MSG_2000120010 + mshopDockEsbCRMC013000449RespEntity.getMsg());
                bl = true;
                return;
            }

            // 机构编号
            mobileBankGetCustMngByTokenResponseEntity.setOutletsOrg(mshopDockEsbCRMC013000449RespEntity.getOrgId());
            // 机构名称
            mobileBankGetCustMngByTokenResponseEntity.setOutletsName(mshopDockEsbCRMC013000449RespEntity.getOrgName());
            // 员工名称
            mobileBankGetCustMngByTokenResponseEntity.setStaffName(mshopDockEsbCRMC013000449RespEntity.getMgrName());

            // 客户经理编号
            if (super.isNotEmpty(mshopDockEsbCRMC013000449RespEntity.getMgrId())
                    && mshopDockEsbCRMC013000449RespEntity.getMgrId().startsWith("V")) {
                logger.info(MessageConst.RETURN_MSG_2000120011 + mshopDockEsbCRMC013000449RespEntity.getMgrId());

            } else {
                mobileBankGetCustMngByTokenResponseEntity.setHrNum(mshopDockEsbCRMC013000449RespEntity.getMgrId());
                hrNum = mobileBankGetCustMngByTokenResponseEntity.getHrNum();
                mpDeliverBuryptData.put("reserve1",mshopDockEsbCRMC013000449RespEntity.getMgrId());

            }
            mobileBankGetCustMngByTokenResponseEntity.setCustMngType(CommonsConst.CUST_MNG_TYPE_1);

            // 如CRM未返回客户经理信息，则根据网点机构查支行机构在查询直营经理信息
            if (super.isEmpty(hrNum)) {

                if (super.isEmpty(mshopDockEsbCRMC013000449RespEntity.getOrgId())) {
                    logger.info(MessageConst.RETURN_MSG_2000120010 + mshopDockEsbCRMC013000449RespEntity.getMsg());
                    bl = true;
                    return;
                } else {
                    Map<String, Object> mpRespArtif = mshopDbaMobileOrgMngSelectInterface.getOrgInfoByOrgNo(
                            mshopDockEsbCRMC013000449RespEntity.getOrgId());
                    if (!MessageConst.RETURN_CODE_0.equals(mpRespArtif.get("errorCode"))) {
                        logger.info(MessageConst.RETURN_MSG_2000120010 + mpRespArtif.get("errorMsg"));
                        bl = true;
                        return;
                    }
                    // 法人机构号
                    String artifOrgNo = (String) mpRespArtif.get("artifOrgNo");
                    if ("0000".equals(artifOrgNo)) {
                        artifOrgNo = mshopDockEsbCRMC013000449RespEntity.getOrgId();
                    }
                    Map<String, Object> mpRespHrNum = mshopDbaMobileCommonMngSelectInterface.getCodeValueInfo(
                            CommonsConst.APP_ID_MSHOP, "1017", artifOrgNo);
                    if (!MessageConst.RETURN_CODE_0.equals(mpRespHrNum.get("errorCode"))) {
                        logger.info(MessageConst.RETURN_MSG_2000120010 + mpRespHrNum.get("errorMsg"));
                        bl = true;
                        return;
                    }
                    String constName = (String) mpRespHrNum.get("constName");
                    String constValue = (String) mpRespHrNum.get("constValue");
                    if (super.isNotEmpty(constName)) {
                        if (constName.indexOf(",") >= 0) {
                            String[] constNameN = constName.split(",");
                            String[] constValueN = constValue.split(",");
                            int i = super.random(constNameN.length);
                            if (i == 0) {
                                hrNum = constNameN[i];
                                hrNumName = constValueN[i];
                            } else {
                                hrNum = constNameN[i - 1];
                                hrNumName = constValueN[i - 1];
                            }
                        } else {
                            hrNum = constName;
                            hrNumName = constValue;
                        }
                        // 8706-加微营销码展示直营经理二维码数
                        serviceType = "8706";
                        productType = CommonsConst.PRODUCT_TYPE_DIRECTSA_MNG;
                        mobileBankGetCustMngByTokenResponseEntity.setCustMngType(CommonsConst.CUST_MNG_TYPE_2);
                        // 员工名称
                        mobileBankGetCustMngByTokenResponseEntity.setStaffName(hrNumName);
                        // 客户经理编号
                        mobileBankGetCustMngByTokenResponseEntity.setHrNum(hrNum);
                    }
                }
            }

            // 根据客户经理信息在企微获取企微活码信息
            if (super.isNotEmpty(hrNum)) {
                Map<String, Object> mpCustMng = mshopDockInsideDirectcQwsQueryInterface.getQwsTokenInfo(appCustAppletConfig.getMerchantId(), hrNum);
                String qwsQRCodeAddr = null;
                if (mpCustMng != null && mpCustMng.size() > 0) {
                    // 网点机构
                    mobileBankGetCustMngByTokenResponseEntity.setOutletsOrg((String) mpCustMng.get("outletsOrg"));
                    // 企微二维码地址
                    qwsQRCodeAddr = (String) mpCustMng.get("qwsQRCodeAddr");
                }
                if (super.isNotEmpty(qwsQRCodeAddr)) {
                    mobileBankGetCustMngByTokenResponseEntity.setQwsQRCodeAddr(qwsQRCodeAddr);
                    mobileBankGetCustMngByTokenResponseEntity.setErrorCode(MessageConst.RETURN_CODE_0);
                    mobileBankGetCustMngByTokenResponseEntity.setErrorMsg(MessageConst.RETURN_MSG_2000000001);

                    // 埋点类型 1-访问量 2-业务量 3-时效统计
                    mpDeliverBuryptData.put("buryptType", "2");
                    // 业务类型 8704-加微营销码展示客户经理二维码数 8406-加微营销码展示直营经理二维码数
                    mpDeliverBuryptData.put("serviceType", serviceType);
                    // 加微营销码 该字段为身份证号
                    mpDeliverBuryptData.put("productId", custId);
                    // 加微营销码 该字段为手机号
                    mpDeliverBuryptData.put("productName", identCustName);
                    // 加微营销码 该字段为手机号
                    mpDeliverBuryptData.put("productGroup", phone);
                    // 加微营销码 该字段为产品类型 直营经理、管户经理
                    mpDeliverBuryptData.put("productType", productType);
                    // 加微营销码 该字段为6位人力资源编号
                    mpDeliverBuryptData.put("reserve1", hrNum);
                    boolean bl0 = mshopPlugKafkaProInterface.deliverBuryptData(mpDeliverBuryptData);
                    if (bl0) {
                        if ("8704".equals(serviceType)) {
                            logger.info("上送埋点数据成功--加微营销码展示客户经理二维码数");
                        } else {
                            logger.info("上送埋点数据成功--加微营销码展示客户经理二维码数");
                        }
                    } else {
                        if ("8704".equals(serviceType)) {
                            logger.info("上送埋点数据失败--加微营销码展示客户经理二维码数");
                        } else {
                            logger.info("上送埋点数据失败--加微营销码展示客户经理二维码数");
                        }
                    }
                } else {
                    // 以上都没有的场合返回公众号信息
                    logger.info(MessageConst.RETURN_MSG_2000120010);
                    bl = true;
                    return;
                }
            }

            mobileBankGetCustMngByTokenResponseEntity.setErrorCode(MessageConst.RETURN_CODE_0);
            mobileBankGetCustMngByTokenResponseEntity.setErrorMsg(MessageConst.RETURN_MSG_2000000001);
            // 随机字符串
            mobileBankGetCustMngByTokenResponseEntity.setNonceStr(mobileBankGetCustMngByTokenRequestEntity.getNonceStr());
            logger.info(mobileBankGetCustMngByTokenResponseEntity.getErrorMsg());

            super.responseCommitSuccess(resp, request, mobileBankGetCustMngByTokenResponseEntity.getMobileBankGetCustMngByTokenResponseEntityMap());
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000001);
        } finally {
            // 最终删除
            cacheInterface.del(RedisKeyConst.CON_APP_CUST_APPLET_COMPRS_MNG_CUSTINFO_TOKEN_KEY + mobileBankGetCustMngByTokenRequestEntity.getTokenId());
            if (bl) {
                // 以上都没有的场合返回公众号信息
                logger.info(MessageConst.RETURN_MSG_2000120010);
                mobileBankGetCustMngByTokenResponseEntity.setNonceStr(mobileBankGetCustMngByTokenRequestEntity.getNonceStr());
                mobileBankGetCustMngByTokenResponseEntity.setCustMngType(CommonsConst.CUST_MNG_TYPE_3);
                mobileBankGetCustMngByTokenResponseEntity.setQwsQRCodeAddr(appCustAppletConfig.getWechatOfficlNoQRCode());
                mobileBankGetCustMngByTokenResponseEntity.setErrorCode(MessageConst.RETURN_CODE_0);
                mobileBankGetCustMngByTokenResponseEntity.setErrorMsg(MessageConst.RETURN_MSG_2000000001);
                super.responseCommitSuccess(resp, request, mobileBankGetCustMngByTokenResponseEntity.getMobileBankGetCustMngByTokenResponseEntityMap());

                // 埋点类型 1-访问量 2-业务量 3-时效统计
                mpDeliverBuryptData.put("buryptType", "2");
                // 业务类型 8708-加微营销码展示公众号二维码数
                mpDeliverBuryptData.put("serviceType", "8708");
                // 加微营销码 该字段为身份证号
                mpDeliverBuryptData.put("productId", custId);
                // 加微营销码 该字段为手机号
                mpDeliverBuryptData.put("productName", identCustName);
                // 加微营销码 该字段为手机号
                mpDeliverBuryptData.put("productGroup", phone);
                // 加微营销码 该字段为产品类型 直营经理、管户经理
                mpDeliverBuryptData.put("productType", CommonsConst.PRODUCT_TYPE_OFFICL_NO);
                try {
                    boolean bl0 = mshopPlugKafkaProInterface.deliverBuryptData(mpDeliverBuryptData);
                    if (bl0) {
                        logger.info("上送埋点数据成功--加微营销码展示公众号二维码数");
                    } else {
                        logger.info("上送埋点数据失败--加微营销码展示公众号二维码数");
                    }
                } catch (Exception e) {
                    logger.error(e.getMessage(), e);
                    super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000001);
                }
                return;
            }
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

            String tokenId = tokenIsExpireRequestEntity.getTokenId();
            Object obj = cacheInterface.get(RedisKeyConst.CON_APP_CUST_APPLET_COMPRS_MNG_CUSTINFO_TOKEN_KEY + tokenId);
            if(obj == null){
                logger.info("redis数据过期");
                tokenIsExpireResponseEntity.setIsExpire("0");
            }else {
                logger.info("redis数据未过期");
                tokenIsExpireResponseEntity.setIsExpire("1");
            }
            tokenIsExpireResponseEntity.setErrorCode(MessageConst.RETURN_CODE_0);
            tokenIsExpireResponseEntity.setErrorMsg(MessageConst.RETURN_MSG_0000000000);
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
            TblWechatQuestion tblWechatQuestion = mshopDbaMobileCustMngSelectInterface.selectByPhoneTblWechatQuestionMapper(questionRegisterRequestEntity.getMobile());
            if(tblWechatQuestion == null){
                TblWechatQuestion tblWechatQuestion0 = new TblWechatQuestion();
                tblWechatQuestion0.setKeyId(super.getKey0_Z(40));
                tblWechatQuestion0.setWechatOpenId(questionRegisterRequestEntity.getCustTokenId());
                tblWechatQuestion0.setWechatAppId(appCustAppletConfig.getAppId());
                tblWechatQuestion0.setPhone(questionRegisterRequestEntity.getMobile());
                tblWechatQuestion0.setCreateTime(super.getDatetime());
                tblWechatQuestion0.setCreateUser(questionRegisterRequestEntity.getCustTokenId());
                int i = mshopDbaMobileCustMngTransInterface.insertTblWechatQuestionMapper(tblWechatQuestion0);
            }else {
                super.responseCommitError(resp, request, "此手机号已登记,无法重复登记",questionRegisterResponseEntity.getQuestionRegisterResponseEntityMap());
                return;
            }

            questionRegisterResponseEntity.setErrorCode(MessageConst.RETURN_CODE_0);
            questionRegisterResponseEntity.setErrorMsg(MessageConst.RETURN_MSG_0000000000);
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
            TblWechatQuestion tblWechatQuestion = mshopDbaMobileCustMngSelectInterface.selectByOpenIdTblWechatQuestionMapper(questionQueryRequestEntity.getCustTokenId());
            if(tblWechatQuestion == null){
                questionQueryResponseEntity.setFlag("0");
            }else {
                questionQueryResponseEntity.setFlag("1");
            }
            questionQueryResponseEntity.setErrorCode(MessageConst.RETURN_CODE_0);
            questionQueryResponseEntity.setErrorMsg(MessageConst.RETURN_MSG_0000000000);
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
