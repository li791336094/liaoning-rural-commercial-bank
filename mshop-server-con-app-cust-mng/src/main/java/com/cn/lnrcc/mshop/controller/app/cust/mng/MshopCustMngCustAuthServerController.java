package com.cn.lnrcc.mshop.controller.app.cust.mng;

import java.util.HashMap;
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

import com.cn.lnrcc.framework.controller.BaseController;
import com.cn.lnrcc.mshop.bean.mobile.TblCustMngSignin;
import com.cn.lnrcc.mshop.common.CommonsConst;
import com.cn.lnrcc.mshop.common.MessageConst;
import com.cn.lnrcc.mshop.common.RedisKeyConst;
import com.cn.lnrcc.mshop.config.AppCustMngConfig;
import com.cn.lnrcc.mshop.dba.mobile.MshopDbaMobileCustMngSelectInterface;
import com.cn.lnrcc.mshop.dba.mobile.MshopDbaMobileCustMngTransInterface;
import com.cn.lnrcc.mshop.dba.mobile.MshopDbaMobileOrgMngSelectInterface;
import com.cn.lnrcc.mshop.dock.outside.directc.wechat.MshopDockOutsideDirectcWeChatAuthInterface;
import com.cn.lnrcc.mshop.plug.kafka.MshopPlugKafkaProInterface;
import com.cn.lnrcc.mshop.plug.redis.CacheInterface;
import com.cn.lnrcc.mshop.entity.app.cust.mng.CustMngQuitLoginRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.mng.CustMngQuitLoginResponseEntity;
import com.cn.lnrcc.mshop.entity.app.cust.mng.GetCustOpenIdRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.mng.GetCustOpenIdResponseEntity;

/**
 * @金信微金融客户经理客户权限服务类
 * @author 包洪利
 */
@RestController
@RequestMapping(value = "/app/cust/mng/cust/auth")
public class MshopCustMngCustAuthServerController extends BaseController {

	private final static Logger logger = LoggerFactory.getLogger(MshopCustMngCustAuthServerController.class);

	/** 金信微金融对接客户经理小程序模块参数配置类 */
	@Autowired
	private AppCustMngConfig appCustMngConfig;

	/** Redis缓存操作类 */
	@Reference(timeout = 120000)
	private CacheInterface cacheInterface;
	
	/** 微信埋点写入kafka操作类 */
	@Reference(timeout = 120000)
	private MshopPlugKafkaProInterface mshopPlugKafkaProInterface;
	
	/** 微信调用获取openId操作类 */
	@Reference(timeout = 120000)
	private MshopDockOutsideDirectcWeChatAuthInterface mshopDockOutsideDirectcWeChatAuthInterface;

    /** 金信微金融数据层手机端机构管理接口 */
    @Reference(timeout = 120000)
    private MshopDbaMobileOrgMngSelectInterface mshopDbaMobileOrgMngSelectInterface;

    /** 金信微金融数据层手机端客户管理接口 */
    @Reference(timeout = 120000)
    private MshopDbaMobileCustMngSelectInterface mshopDbaMobileCustMngSelectInterface;

    /** 金信微金融数据层手机端客户管理事务接口 */
    @Reference(timeout = 120000)
    private MshopDbaMobileCustMngTransInterface mshopDbaMobileCustMngTransInterface;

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
            GetCustOpenIdRequestEntity getCustOpenIdRequestEntity = GetCustOpenIdRequestEntity.getGetCustOpenIdRequestEntity(appCustMngConfig.getAppPriKey(), reqMap);

            // 应答报文
            GetCustOpenIdResponseEntity getCustOpenIdResponseEntity = new GetCustOpenIdResponseEntity();

            // 校验请求重复
            if (cacheInterface.checkToken(getCustOpenIdRequestEntity.getNonceStr())) {
                logger.info(MessageConst.RETURN_MSG_0000000003);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000003);
                return;
            }

            // 请求报文非空字段校验
            if (!getCustOpenIdRequestEntity.checkIsEmpty()) {
                logger.info(getCustOpenIdRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000006, getCustOpenIdResponseEntity.getGetCustOpenIdResponseEntityMap());
                return;
            }

            // 规定最大长度的字段
            if (!getCustOpenIdRequestEntity.checkOverBit()) {
                logger.info(getCustOpenIdRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000009, getCustOpenIdResponseEntity.getGetCustOpenIdResponseEntityMap());
                return;
            }
            
            Map<String, Object> map = mshopDockOutsideDirectcWeChatAuthInterface.getWXOpenId(appCustMngConfig.getAppId(), appCustMngConfig.getAppSecret(), getCustOpenIdRequestEntity.getJsCode());
            if(null == map){
            	getCustOpenIdResponseEntity.setErrorCode(MessageConst.RETURN_CODE_1);
                getCustOpenIdResponseEntity.setErrorMsg(MessageConst.RETURN_MSG_2000000005);
            }else{
            	String openId = (String) map.get("openid");
            	String custSessionKey = (String) map.get("session_key");
            	String wechatUniqueIdent = (String) map.get("unionid");
            	getCustOpenIdResponseEntity.setCustOpenId(openId);
            	getCustOpenIdResponseEntity.setCustSessionKey(custSessionKey);
            	getCustOpenIdResponseEntity.setErrorCode(MessageConst.RETURN_CODE_0);
                getCustOpenIdResponseEntity.setErrorMsg(MessageConst.RETURN_MSG_0000000000);
            	Map<String, Object> mpParam = new HashMap<String, Object>();
            	// 客户来源渠道
            	mpParam.put("custOriginChannel", "MSHOP-" + CommonsConst.CUST_ORIGIN_CHANNEL_1001);
            	mpParam.put("wechatAppId", appCustMngConfig.getAppId());
            	mpParam.put("wechatOpenId", openId);
            	mpParam.put("wechatUniqueIdent", wechatUniqueIdent);
            	// 最近网点机构
            	mpParam.put("lateOutletsOrg", getCustOpenIdRequestEntity.getOrgNo());
            	// 机构信息
            	Map<String, Object> mpOrgInfo = mshopDbaMobileOrgMngSelectInterface.getOrgInfoByOrgNo(getCustOpenIdRequestEntity.getOrgNo());
        		// 法人机构
        		String artifOrgNo = (String) mpOrgInfo.get("artifOrgNo");
        		mpParam.put("lateArtifOrg", artifOrgNo);
        		// 法人代码
        		String artifCode = (String) mpOrgInfo.get("artifCode");
        		mpParam.put("lateArtifOrg", artifCode);
            	
            	TblCustMngSignin tblCustMngSignin = mshopDbaMobileCustMngSelectInterface.selectByPrimaryKeyTblCustMngSigninMapper(getCustOpenIdRequestEntity.getCustMngNo());
            	if (tblCustMngSignin == null) {
            		tblCustMngSignin = new TblCustMngSignin();
            		// 客户经理ID
            		tblCustMngSignin.setCustMngId(getCustOpenIdRequestEntity.getCustMngNo());
            		// 微信APPID
            		tblCustMngSignin.setWechatAppId(appCustMngConfig.getAppId());
            		// 微信OPENID
            		tblCustMngSignin.setWechatOpenId(openId);
            		// 网点机构
            		tblCustMngSignin.setOutletsOrg(getCustOpenIdRequestEntity.getOrgNo());
            		// 法人机构
            		tblCustMngSignin.setArtifOrg(artifOrgNo);
            		// 法人代码
            		tblCustMngSignin.setArtifCode(artifCode);
            		// 签到标识 0-签到 1-签退
            		tblCustMngSignin.setSigninIdent(CommonsConst.SIGNIN_IDENT_0);
            		// 创建时间
            		tblCustMngSignin.setCreateTime(super.getDatetime());
            		// 创建用户
            		tblCustMngSignin.setCreateUser(openId);
            		// 更新时间
            		tblCustMngSignin.setUpdateTime(super.getDatetime());
            		// 更新用户
            		tblCustMngSignin.setUpdateUser(openId);
            		mshopDbaMobileCustMngTransInterface.insertSelectiveTblCustMngSigninMapper(tblCustMngSignin);
            	} else {
            		// 微信APPID
            		tblCustMngSignin.setWechatAppId(appCustMngConfig.getAppId());
            		// 微信OPENID
            		tblCustMngSignin.setWechatOpenId(openId);
            		// 网点机构
            		tblCustMngSignin.setOutletsOrg(getCustOpenIdRequestEntity.getOrgNo());
            		// 法人机构
            		tblCustMngSignin.setArtifOrg(artifOrgNo);
            		// 法人代码
            		tblCustMngSignin.setArtifCode(artifCode);
            		// 签到标识 0-签到 1-签退
            		tblCustMngSignin.setSigninIdent(CommonsConst.SIGNIN_IDENT_0);
            		// 更新时间
            		tblCustMngSignin.setUpdateTime(super.getDatetime());
            		// 更新用户
            		tblCustMngSignin.setUpdateUser(openId);
            		mshopDbaMobileCustMngTransInterface.updateByPrimaryKeySelectiveTblCustMngSigninMapper(tblCustMngSignin);
            	}
        		cacheInterface.del(RedisKeyConst.DBA_MOBILE_CUST_MNG_SIGNIN_KEY + getCustOpenIdRequestEntity.getOrgNo());
            	
            	// 所属客户经理
            	mpParam.put("belongCustMng", getCustOpenIdRequestEntity.getCustMngNo());
            	// 用户类型
            	mpParam.put("userType", CommonsConst.USER_TYPE_1);
            	boolean bl = mshopPlugKafkaProInterface.wechatCustInfoDefend(mpParam);
            	if (bl) {
                    logger.info("获取客户OPENID后加入客户维护队列成功");
            	} else {
                    logger.info("获取客户OPENID后加入客户维护队列失败");
            	}
            	
            }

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
     * @客户经理退出登录
     * @param request
     * @param resp
     */
    @RequestMapping(value = "/custMngQuitLogin/", method = RequestMethod.POST)
    public void custMngQuitLogin(HttpServletRequest request, HttpServletResponse resp) {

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
            CustMngQuitLoginRequestEntity custMngQuitLoginRequestEntity = CustMngQuitLoginRequestEntity.getCustMngQuitLoginRequestEntity(appCustMngConfig.getAppPriKey(), reqMap);

            // 应答报文
            CustMngQuitLoginResponseEntity custMngQuitLoginResponseEntity = new CustMngQuitLoginResponseEntity();

            // 校验请求重复
            if (cacheInterface.checkToken(custMngQuitLoginRequestEntity.getNonceStr())) {
                logger.info(MessageConst.RETURN_MSG_0000000003);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000003);
                return;
            }

            // 请求报文非空字段校验
            if (!custMngQuitLoginRequestEntity.checkIsEmpty()) {
                logger.info(custMngQuitLoginRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000006, custMngQuitLoginResponseEntity.getCustMngQuitLoginResponseEntityMap());
                return;
            }

            // 规定最大长度的字段
            if (!custMngQuitLoginRequestEntity.checkOverBit()) {
                logger.info(custMngQuitLoginRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000009, custMngQuitLoginResponseEntity.getCustMngQuitLoginResponseEntityMap());
                return;
            }
            
        	TblCustMngSignin tblCustMngSignin = mshopDbaMobileCustMngSelectInterface.selectByPrimaryKeyTblCustMngSigninMapper(custMngQuitLoginRequestEntity.getCustMngNo());
        	if (tblCustMngSignin != null) {
        		// 判定是否为同一个微信，并且是签到状态，才可以签退
        		if (tblCustMngSignin.getWechatOpenId().equals(custMngQuitLoginRequestEntity.getCustTokenId())
        				&& CommonsConst.SIGNIN_IDENT_0.equals(tblCustMngSignin.getSigninIdent())) {
            		// 签到标识 0-签到 1-签退
            		tblCustMngSignin.setSigninIdent(CommonsConst.SIGNIN_IDENT_1);
            		// 更新时间
            		tblCustMngSignin.setUpdateTime(super.getDatetime());
            		// 更新用户
            		tblCustMngSignin.setUpdateUser(custMngQuitLoginRequestEntity.getCustTokenId());
            		mshopDbaMobileCustMngTransInterface.updateByPrimaryKeySelectiveTblCustMngSigninMapper(tblCustMngSignin);
            		cacheInterface.del(RedisKeyConst.DBA_MOBILE_CUST_MNG_SIGNIN_KEY + custMngQuitLoginRequestEntity.getOrgNo());
        		}
        		
        	}

            custMngQuitLoginResponseEntity.setErrorCode(MessageConst.RETURN_CODE_0);
            custMngQuitLoginResponseEntity.setErrorMsg(MessageConst.RETURN_MSG_2000000004);
            // 随机字符串
            custMngQuitLoginResponseEntity.setNonceStr(custMngQuitLoginRequestEntity.getNonceStr());
            logger.info(custMngQuitLoginResponseEntity.getErrorMsg());
            super.responseCommitSuccess(resp, request, custMngQuitLoginResponseEntity.getCustMngQuitLoginResponseEntityMap());
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000001);
        }
    }

}
