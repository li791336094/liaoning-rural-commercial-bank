package com.cn.lnrcc.mshop.controller.app.cust.applet;

import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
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
import com.cn.lnrcc.mshop.bean.mobile.TblWechatAppletUser;
import com.cn.lnrcc.mshop.bean.mobile.TblWechatAppletUserKey;
import com.cn.lnrcc.mshop.common.CommonsConst;
import com.cn.lnrcc.mshop.common.MessageConst;
import com.cn.lnrcc.mshop.common.RedisKeyConst;
import com.cn.lnrcc.mshop.config.AppCustAppletConfig;
import com.cn.lnrcc.mshop.dba.mobile.MshopDbaMobileCustMngSelectInterface;
import com.cn.lnrcc.mshop.dock.esb.entity.nacs.MshopDockEsbNACSC022000912ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.nacs.MshopDockEsbNACSC022000912RespEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.nacs.MshopDockEsbNACSP033000912RESULT_INFORespEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.nacs.MshopDockEsbNACSP033000912ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.nacs.MshopDockEsbNACSP033000912RespEntity;
import com.cn.lnrcc.mshop.dock.esb.nacs.MshopDockEsbNACSC0220009Interface;
import com.cn.lnrcc.mshop.dock.esb.nacs.MshopDockEsbNACSP0330009Interface;
import com.cn.lnrcc.mshop.dock.inside.directc.open.MshopDockInsideDirectcOpenQueryInterface;
import com.cn.lnrcc.mshop.entity.app.cust.applet.GetCardBalanceRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.GetCardBalanceResponseEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.GetCardTransListRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.GetCardTransListResponseEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.GetCustAcctInfoRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.GetCustAcctInfoResponseEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.GetCustAllowBindCardListRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.GetCustAllowBindCardListResponseEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.GetCustCardListRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.GetCustCardListResponseEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.GetCustCardNoRandomTokenRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.GetCustCardNoRandomTokenResponseEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.GetCustRegularDepositListRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.GetCustRegularDepositListResponseEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.GetLocalChannelRegularDepositParticularDataRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.GetLocalChannelRegularDepositParticularDataResponseEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.GetUserInfoRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.GetUserInfoResponseEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.WechatOnekeyCustBindCardRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.WechatOnekeyCustBindCardResponseEntity;
import com.cn.lnrcc.mshop.plug.kafka.MshopPlugKafkaProInterface;
import com.cn.lnrcc.mshop.plug.redis.CacheInterface;
import com.cn.lnrcc.mshop.service.comprs.mng.MshopComprsMngCustQueryInterface;
import com.cn.lnrcc.mshop.service.comprs.mng.MshopComprsMngUserQueryInterface;
import com.cn.lnrcc.utils.base.Base64Util;
import com.cn.lnrcc.utils.keyvalue.KeyValueUtil;
import com.cn.lnrcc.utils.rsa.RSAUtil;

/**
 * @金信微金融客户小程序客户管理服务类
 * @author 包洪利
 */
@RestController
@RequestMapping(value = "/app/cust/applet/cust/mng")
public class MshopCustAppletCustMngServerController extends BaseMshopController {

	private final static Logger logger = LoggerFactory.getLogger(MshopCustAppletCustMngServerController.class);

	/** 金信微金融对接客户小程序模块参数配置类 */
	@Autowired
	private AppCustAppletConfig appCustAppletConfig;

	/** Redis缓存操作类 */
	@Reference(timeout = 120000)
	private CacheInterface cacheInterface;
	
	/** 金信微金融--对接服务层--内部直连--开放平台--查询--服务接口 */
	@Reference(timeout = 120000)
	private MshopDockInsideDirectcOpenQueryInterface mshopDockInsideDirectcOpenQueryInterface;
	
	/** 金信微金融客户管理客户信息查询服务接口 */
	@Reference(timeout = 120000)
	private MshopComprsMngCustQueryInterface mshopComprsMngCustQueryInterface;

    /** 金信微金融数据层手机端客户管理接口 */
    @Reference(timeout = 120000)
    private MshopDbaMobileCustMngSelectInterface mshopDbaMobileCustMngSelectInterface;

    /** 金信微金融--对接服务层--ESB代理--农信银网联系统--网联综合信息查询--服务接口 */
    @Reference(timeout = 120000)
    private MshopDockEsbNACSP0330009Interface mshopDockEsbNACSP0330009Interface;
    
    /** 金信微金融--对接服务层--ESB代理--农信银网联系统--客户签约管理--服务接口 */
    @Reference(timeout = 120000)
    private MshopDockEsbNACSC0220009Interface mshopDockEsbNACSC0220009Interface;

	/** 插件层--金信微金融插件层Kafka队列服务生产者服务接口 */
	@Reference(timeout = 120000)
	private MshopPlugKafkaProInterface mshopPlugKafkaProInterface;

	/** 金信微金融客户管理用户信息查询服务接口 */
	@Reference(timeout = 120000)
	private MshopComprsMngUserQueryInterface mshopComprsMngUserQueryInterface;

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
            // 调用接口获取签约卡列表
            getCustCardListResponseEntity.setGetCustCardListResponseEntityBodyMap(
            		mshopComprsMngCustQueryInterface.getCustCardList(getCustCardListRequestEntity.getGetCustCardListRequestEntityBodyMap()));
            
        	/// 随机字符串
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

    	    // 涉密功能安全校验
    	    boolean bl = mshopDockInsideDirectcOpenQueryInterface.invsrFuncPayPassCheck(
    	    		getCardBalanceRequestEntity.getMchntNo(), 
    	    		getCardBalanceRequestEntity.getCustTokenId(),
    	    		getCardBalanceRequestEntity.getSecCheckIdent());
    	    if (!bl) {
    	    	logger.info(MessageConst.RETURN_MSG_2000120006);
    	    	// 状态码
    	    	getCardBalanceResponseEntity.setErrorCode(MessageConst.RETURN_CODE_4);
    	        // 错误信息
    	    	getCardBalanceResponseEntity.setErrorMsg(MessageConst.RETURN_MSG_2000120006);
                super.responseCommitCheck(resp, request, getCardBalanceResponseEntity.getGetCardBalanceResponseEntityMap());
                return;
    	    }
            // 调用接口获取卡余额
            getCardBalanceResponseEntity.setGetCardBalanceResponseEntityBodyMap(
            		mshopDockInsideDirectcOpenQueryInterface.getCardBalance(getCardBalanceRequestEntity.getGetCardBalanceRequestEntityBodyMap()));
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

    	    // 涉密功能安全校验
    	    boolean bl = mshopDockInsideDirectcOpenQueryInterface.invsrFuncPayPassCheck(
    	    		getCardTransListRequestEntity.getMchntNo(), 
    	    		getCardTransListRequestEntity.getCustTokenId(),
    	    		getCardTransListRequestEntity.getSecCheckIdent());
    	    if (!bl) {
    	    	logger.info(MessageConst.RETURN_MSG_2000120006);
    	    	// 状态码
    	    	getCardTransListResponseEntity.setErrorCode(MessageConst.RETURN_CODE_4);
    	        // 错误信息
    	    	getCardTransListResponseEntity.setErrorMsg(MessageConst.RETURN_MSG_2000120006);
                super.responseCommitCheck(resp, request, getCardTransListResponseEntity.getGetCardTransListResponseEntityMap());
                return;
    	    }
            // 调用接口获取卡交易明细
            getCardTransListResponseEntity.setGetCardTransListResponseEntityBodyMap(
            		mshopDockInsideDirectcOpenQueryInterface.getCardTransList(getCardTransListRequestEntity.getGetCardTransListRequestEntityBodyMap()));
            // 随机字符串
    		getCardTransListResponseEntity.setNonceStr(getCardTransListResponseEntity.getNonceStr());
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
            
            String phone = "";
            Map<String, Object> mpParam = new HashMap<String, Object>();
            mpParam.put("mchntNo", getUserInfoRequestEntity.getMchntNo());
            mpParam.put("custTokenId", getUserInfoRequestEntity.getCustTokenId());
            Map<String, Object> mpResp = mshopDockInsideDirectcOpenQueryInterface.getCustInfo(mpParam);
            if (MessageConst.RETURN_CODE_0.equals(mpResp.get("errorCode"))) {
            	// 手机号
            	phone = (String) mpResp.get("phone");
            }

            if (super.isEmpty(phone)) {
	        	TblWechatAppletUserKey tblWechatAppletUserKey = new TblWechatAppletUserKey();
	        	tblWechatAppletUserKey.setWechatAppId(appCustAppletConfig.getAppId());
	        	tblWechatAppletUserKey.setWechatOpenId(getUserInfoRequestEntity.getCustTokenId());
	        	TblWechatAppletUser tblWechatAppletUser = mshopDbaMobileCustMngSelectInterface.selectByPrimaryKeyTblWechatAppletUserMapper(tblWechatAppletUserKey);
	        	if (tblWechatAppletUser == null) {
	        		getUserInfoResponseEntity.setErrorCode(MessageConst.RETURN_CODE_2);
	            	getUserInfoResponseEntity.setErrorMsg(MessageConst.RETURN_MSG_2000000003);
	        	} else {
	        		phone = tblWechatAppletUser.getPhone();
	        		getUserInfoResponseEntity.setErrorCode(MessageConst.RETURN_CODE_0);
	            	getUserInfoResponseEntity.setErrorMsg(MessageConst.RETURN_MSG_2000000001);
	        	}
            } else {
        		getUserInfoResponseEntity.setErrorCode(MessageConst.RETURN_CODE_0);
            	getUserInfoResponseEntity.setErrorMsg(MessageConst.RETURN_MSG_2000000001);
            }
    		getUserInfoResponseEntity.setPhone(phone);
    		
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

            // 调用服务
            getCustCardNoRandomTokenResponseEntity.setGetCustCardNoRandomTokenResponseEntityBodyMap(
            		mshopDockInsideDirectcOpenQueryInterface.getCustCardNoRandomToken(getCustCardNoRandomTokenRequestEntity.getGetCustCardNoRandomTokenRequestEntityBodyMap()));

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

        Map<String, Object> mpWechatUser = new HashMap<String, Object>();
        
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

            // 请求报文是否合法校验
            if (!appCustAppletConfig.getAppId().equals(getCustAllowBindCardListRequestEntity.getAppletId())) {
                logger.info(MessageConst.RETURN_MSG_1000000023);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_1000000023);
                return;
            }
            
            String custInfo = Base64Util.decodeString(RSAUtil.decrypt(RSAUtil.getRsaPrivateKey(appCustAppletConfig.getWechatBindCardPrivatekeyName()),
            		getCustAllowBindCardListRequestEntity.getCustInfo()));
            
            Map<String, Object> mpCustInfo = KeyValueUtil.coverResultString2Map(custInfo);
            
            // 客户来源渠道
            mpWechatUser.put("custOriginChannel", "MSHOP" + CommonsConst.CUST_ORIGIN_CHANNEL_1008);
            // 微信APPID
            mpWechatUser.put("wechatAppId", getCustAllowBindCardListRequestEntity.getAppletId());
            // 微信OPENID
            mpWechatUser.put("wechatOpenId", getCustAllowBindCardListRequestEntity.getCustTokenId());
            // 用户姓名
            mpWechatUser.put("userSname", mpCustInfo.get("true_name"));
            // 身份证号
            mpWechatUser.put("pidNo", mpCustInfo.get("cre_id"));
            
            MshopDockEsbNACSP033000912ReqEntity mshopDockEsbNACSP033000912ReqEntity = new MshopDockEsbNACSP033000912ReqEntity();
            // 报文代码
            mshopDockEsbNACSP033000912ReqEntity.setMESSAGECODE("596087");
            // 服务代码
            mshopDockEsbNACSP033000912ReqEntity.setSERVICE_CODE("PTS");
            // 报文类型
            mshopDockEsbNACSP033000912ReqEntity.setMESSAGETYPE("1400");
        	// 已绑定卡尾号
            mshopDockEsbNACSP033000912ReqEntity.setACCT_NUM(getCustAllowBindCardListRequestEntity.getFinishBindCardNo());
        	// 证件类型 1：身份证  2：护照  5：回乡证  9：台胞证  17：港澳居民居住证  18：台湾居民居住证
            mshopDockEsbNACSP033000912ReqEntity.setDOCUMENT_TYPE((String) mpCustInfo.get("cre_type"));
        	// 证件号码
            mshopDockEsbNACSP033000912ReqEntity.setDOCUMENT_NUM((String) mpCustInfo.get("cre_id"));
        	// 客户姓名
            mshopDockEsbNACSP033000912ReqEntity.setCUSTOMER_NAME((String) mpCustInfo.get("true_name"));
            MshopDockEsbNACSP033000912RespEntity mshopDockEsbNACSP033000912RespEntity = mshopDockEsbNACSP0330009Interface.call12To1400596087(mshopDockEsbNACSP033000912ReqEntity);
			if (mshopDockEsbNACSP033000912RespEntity != null
        			&& MessageConst.ESB_RSP_ST_S.equals(mshopDockEsbNACSP033000912RespEntity.getRspSt())) {
				List<MshopDockEsbNACSP033000912RESULT_INFORespEntity> lstMshopDockEsbNACSP033000912RESULT_INFORespEntity = mshopDockEsbNACSP033000912RespEntity.getLstMshopDockEsbNACSP033000912RESULT_INFORespEntity();
				if (lstMshopDockEsbNACSP033000912RESULT_INFORespEntity != null && lstMshopDockEsbNACSP033000912RESULT_INFORespEntity.size() > 0) {
					List<Map<String, Object>> lstNotBindCardNo = new ArrayList<Map<String, Object>>();
					for (MshopDockEsbNACSP033000912RESULT_INFORespEntity mshopDockEsbNACSP033000912RESULT_INFORespEntity : lstMshopDockEsbNACSP033000912RESULT_INFORespEntity) {
						Map<String, Object> mpCardNoList = new HashMap<String, Object>();
						Map<String, Object> mpCardNoList0 = new HashMap<String, Object>();
						// TOKENID
						String tokenId = super.getKey0_Z(40);
						mpCardNoList.put("tokenId", tokenId);
						// 卡号
						mpCardNoList.put("cardNumber", "**** **** **** "
						+ mshopDockEsbNACSP033000912RESULT_INFORespEntity.getPAY_ACCOUNT().substring(mshopDockEsbNACSP033000912RESULT_INFORespEntity.getPAY_ACCOUNT().length() - 4));
						// 卡类型名称 PT05借记卡，PT06贷记卡
						if ("PT05".equals(mshopDockEsbNACSP033000912RESULT_INFORespEntity.getCUST_TYPE())) {
							mpCardNoList.put("cardType", "DEBIT");
						} else {
							mpCardNoList.put("cardType", "CREDIT");
						}
						lstNotBindCardNo.add(mpCardNoList);
						// 本次行为标识-sessionid
						mpCardNoList0.put("reqId", getCustAllowBindCardListRequestEntity.getReqId());
						// 证件类型
						mpCardNoList0.put("CERT_TYPE", mshopDockEsbNACSP033000912RESULT_INFORespEntity.getCERT_TYPE());
						// 证件号码
						mpCardNoList0.put("CERT_NO", (String) mpCustInfo.get("cre_id"));
						// 户名
						mpCardNoList0.put("CUST_NAME", mshopDockEsbNACSP033000912RESULT_INFORespEntity.getCUST_NAME());
						// 签约账号
						mpCardNoList0.put("PAY_ACCOUNT", mshopDockEsbNACSP033000912RESULT_INFORespEntity.getPAY_ACCOUNT());
						// 付款人账户类型
						mpCardNoList0.put("CUST_TYPE", mshopDockEsbNACSP033000912RESULT_INFORespEntity.getCUST_TYPE());
						// 手机号
						mpCardNoList0.put("MOBILE_NO", mshopDockEsbNACSP033000912RESULT_INFORespEntity.getMOBILE_NO());
						
			            // 手机号
			            mpWechatUser.put("phone", mshopDockEsbNACSP033000912RESULT_INFORespEntity.getMOBILE_NO());
			            // 签约手机号
			            mpWechatUser.put("signPhone", mshopDockEsbNACSP033000912RESULT_INFORespEntity.getMOBILE_NO());
						
						cacheInterface.set(
								RedisKeyConst.CON_APP_CUST_APPLET_CARD_LIST_KEY + tokenId,
								mpCardNoList0, RedisKeyConst.CON_APP_CUST_APPLET_CARD_LIST_TIME_OUT);
					}
					// 未绑卡号列表
					getCustAllowBindCardListResponseEntity.setNotBindCardNoList(lstNotBindCardNo);
	                getCustAllowBindCardListResponseEntity.setErrorMsg(MessageConst.RETURN_MSG_2000000001);
				} else {
	                getCustAllowBindCardListResponseEntity.setErrorMsg(MessageConst.RETURN_MSG_2000120005);
				}
                getCustAllowBindCardListResponseEntity.setErrorCode(MessageConst.RETURN_CODE_0);
        	} else {
                getCustAllowBindCardListResponseEntity.setErrorCode(MessageConst.RETURN_CODE_0);
                getCustAllowBindCardListResponseEntity.setErrorMsg(MessageConst.RETURN_MSG_2000120005);
        	}

            // 随机字符串
            getCustAllowBindCardListResponseEntity.setNonceStr(getCustAllowBindCardListRequestEntity.getNonceStr());
            logger.info(getCustAllowBindCardListResponseEntity.getErrorMsg());
            super.responseCommitSuccess(resp, request, getCustAllowBindCardListResponseEntity.getGetCustAllowBindCardListResponseEntityMap());
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000001);
        } finally {
            try {
				mshopPlugKafkaProInterface.wechatCustInfoDefend(mpWechatUser);
			} catch (Exception e) {
	            logger.error(e.getMessage(), e);
			}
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
            
            Object obj = cacheInterface.get(RedisKeyConst.CON_APP_CUST_APPLET_CARD_LIST_KEY + wechatOnekeyCustBindCardRequestEntity.getTokenId());
            if (obj == null) {
                logger.info(MessageConst.RETURN_MSG_1000000023);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_1000000023);
                return;
            }
            
            Map<String, Object> mpCardNoList = (Map<String, Object>) obj;

            // 请求报文是否合法校验
            if (!mpCardNoList.get("reqId").equals(wechatOnekeyCustBindCardRequestEntity.getReqId())) {
                logger.info(MessageConst.RETURN_MSG_1000000023);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_1000000023);
                return;
            }
            
            MshopDockEsbNACSC022000912ReqEntity mshopDockEsbNACSC022000912ReqEntity = new MshopDockEsbNACSC022000912ReqEntity();
            // 报文代码
            mshopDockEsbNACSC022000912ReqEntity.setMESSAGECODE("596022");
            // 服务代码
            mshopDockEsbNACSC022000912ReqEntity.setSERVICE_CODE("PTS");
            // 报文类型
            mshopDockEsbNACSC022000912ReqEntity.setMESSAGETYPE("1200");
            // 操作类型 0-查询;1-签约
            mshopDockEsbNACSC022000912ReqEntity.setOpType("1");
            // 证件类型
            mshopDockEsbNACSC022000912ReqEntity.setCertType((String) mpCardNoList.get("CERT_TYPE"));
            // 证件号码
            mshopDockEsbNACSC022000912ReqEntity.setCertNo((String) mpCardNoList.get("CERT_NO"));
            // 户名
            mshopDockEsbNACSC022000912ReqEntity.setCustName((String) mpCardNoList.get("CUST_NAME"));
            // 签约账号
            mshopDockEsbNACSC022000912ReqEntity.setPayAccount((String) mpCardNoList.get("PAY_ACCOUNT"));
            // 付款人账户类型
            mshopDockEsbNACSC022000912ReqEntity.setCustType((String) mpCardNoList.get("CUST_TYPE"));
            // 手机号
            mshopDockEsbNACSC022000912ReqEntity.setMobileNo((String) mpCardNoList.get("MOBILE_NO"));
            // 三方支付机构号
            mshopDockEsbNACSC022000912ReqEntity.setThrPtyBankId("900584000014");
            // 商户回跳地址
            mshopDockEsbNACSC022000912ReqEntity.setCallBackUrl(URLEncoder.encode("bind_scene=NO_CARD_BIND&sessionid=" + (String) mpCardNoList.get("reqId")));
            MshopDockEsbNACSC022000912RespEntity mshopDockEsbNACSC022000912RespEntity = mshopDockEsbNACSC0220009Interface.call12To1200596022(mshopDockEsbNACSC022000912ReqEntity);
			if (mshopDockEsbNACSC022000912RespEntity != null
        			&& MessageConst.ESB_RSP_ST_S.equals(mshopDockEsbNACSC022000912RespEntity.getRspSt())) {
	            wechatOnekeyCustBindCardResponseEntity.setErrorCode(MessageConst.RETURN_CODE_0);
	            wechatOnekeyCustBindCardResponseEntity.setErrorMsg(MessageConst.RETURN_MSG_2000000004);
			} else {
	            wechatOnekeyCustBindCardResponseEntity.setErrorCode(MessageConst.RETURN_CODE_2);
	            wechatOnekeyCustBindCardResponseEntity.setErrorMsg(MessageConst.RETURN_MSG_2000000006);
			}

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

    	    // 涉密功能安全校验
    	    boolean bl = mshopDockInsideDirectcOpenQueryInterface.invsrFuncPayPassCheck(
    	    		getCustAcctInfoRequestEntity.getMchntNo(), 
    	    		getCustAcctInfoRequestEntity.getCustTokenId(),
    	    		getCustAcctInfoRequestEntity.getSecCheckIdent());
    	    if (!bl) {
    	    	logger.info(MessageConst.RETURN_MSG_2000120006);
    	    	// 状态码
    	        getCustAcctInfoResponseEntity.setErrorCode(MessageConst.RETURN_CODE_4);
    	        // 错误信息
    	        getCustAcctInfoResponseEntity.setErrorMsg(MessageConst.RETURN_MSG_2000120006);
                super.responseCommitCheck(resp, request, getCustAcctInfoResponseEntity.getGetCustAcctInfoResponseEntityMap());
                return;
    	    }
            getCustAcctInfoResponseEntity.setGetCustAcctInfoResponseEntityBodyMap(
            		mshopComprsMngUserQueryInterface.getCustAcctInfo(getCustAcctInfoRequestEntity.getGetCustAcctInfoRequestEntityBodyMap()));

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

    	    // 涉密功能安全校验
    	    boolean bl = mshopDockInsideDirectcOpenQueryInterface.invsrFuncPayPassCheck(
    	    		getCustRegularDepositListRequestEntity.getMchntNo(), 
    	    		getCustRegularDepositListRequestEntity.getCustTokenId(),
    	    		getCustRegularDepositListRequestEntity.getSecCheckIdent());
    	    if (!bl) {
    	    	logger.info(MessageConst.RETURN_MSG_2000120006);
    	    	// 状态码
    	        getCustRegularDepositListResponseEntity.setErrorCode(MessageConst.RETURN_CODE_4);
    	        // 错误信息
    	        getCustRegularDepositListResponseEntity.setErrorMsg(MessageConst.RETURN_MSG_2000120006);
                super.responseCommitCheck(resp, request, getCustRegularDepositListResponseEntity.getGetCustRegularDepositListResponseEntityMap());
                return;
    	    }
            // 调用服务
            getCustRegularDepositListResponseEntity.setGetCustRegularDepositListResponseEntityBodyMap(
            		mshopComprsMngCustQueryInterface.getCustRegularDepositList(getCustRegularDepositListRequestEntity.getGetCustRegularDepositListRequestEntityBodyMap()));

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

    	    // 涉密功能安全校验
    	    boolean bl = mshopDockInsideDirectcOpenQueryInterface.invsrFuncPayPassCheck(
    	    		getLocalChannelRegularDepositParticularDataRequestEntity.getMchntNo(), 
    	    		getLocalChannelRegularDepositParticularDataRequestEntity.getCustTokenId(),
    	    		getLocalChannelRegularDepositParticularDataRequestEntity.getSecCheckIdent());
    	    if (!bl) {
    	    	logger.info(MessageConst.RETURN_MSG_2000120006);
    	    	// 状态码
    	    	getLocalChannelRegularDepositParticularDataResponseEntity.setErrorCode(MessageConst.RETURN_CODE_4);
    	        // 错误信息
    	        getLocalChannelRegularDepositParticularDataResponseEntity.setErrorMsg(MessageConst.RETURN_MSG_2000120006);
                super.responseCommitCheck(resp, request, getLocalChannelRegularDepositParticularDataResponseEntity.getGetLocalChannelRegularDepositParticularDataResponseEntityMap());
                return;
    	    }
            // 调用服务
            getLocalChannelRegularDepositParticularDataResponseEntity.setGetLocalChannelRegularDepositParticularDataResponseEntityBodyMap(
            		mshopComprsMngCustQueryInterface.getLocalChannelRegularDepositParticularData(getLocalChannelRegularDepositParticularDataRequestEntity.getGetLocalChannelRegularDepositParticularDataRequestEntityBodyMap()));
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
