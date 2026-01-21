package com.cn.lnrcc.mshop.controller.app.cust.applet;

import java.io.File;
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

import com.cn.lnrcc.framework.controller.BaseMshopController;
import com.cn.lnrcc.mshop.bean.mobile.TblWechatAppletUser;
import com.cn.lnrcc.mshop.bean.mobile.TblWechatAppletUserKey;
import com.cn.lnrcc.mshop.common.CommonsConst;
import com.cn.lnrcc.mshop.common.MessageConst;
import com.cn.lnrcc.mshop.config.AppCustAppletConfig;
import com.cn.lnrcc.mshop.dba.mobile.MshopDbaMobileCustMngSelectInterface;
import com.cn.lnrcc.mshop.dock.outside.directc.wechat.MshopDockOutsideDirectcWeChatAuthInterface;
import com.cn.lnrcc.mshop.plug.kafka.MshopPlugKafkaProInterface;
import com.cn.lnrcc.mshop.plug.redis.CacheInterface;
import com.cn.lnrcc.utils.base.Base64Util;
import com.cn.lnrcc.utils.file.FileUtil;
import com.cn.lnrcc.mshop.entity.app.cust.applet.GetCustOpenIdRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.GetCustOpenIdResponseEntity;

/**
 * @金信微金融客户小程序客户权限服务类
 * @author 包洪利
 */
@RestController
@RequestMapping(value = "/app/cust/applet/cust/auth/")
public class MshopCustAppletCustAuthServerController extends BaseMshopController {

	private final static Logger logger = LoggerFactory.getLogger(MshopCustAppletCustAuthServerController.class);

	/** 金信微金融对接客户小程序模块参数配置类 */
	@Autowired
	private AppCustAppletConfig appCustAppletConfig;

	/** Redis缓存操作类 */
	@Reference(timeout = 120000)
	private CacheInterface cacheInterface;
	
	/** 微信埋点写入kafka操作类 */
	@Reference(timeout = 120000)
	private MshopPlugKafkaProInterface mshopPlugKafkaProInterface;
	
	/** 微信调用获取openId操作类 */
	@Reference(timeout = 120000)
	private MshopDockOutsideDirectcWeChatAuthInterface mshopDockOutsideDirectcWeChatAuthInterface;

    /** 金信微金融数据层手机端客户管理接口 */
    @Reference(timeout = 120000)
    private MshopDbaMobileCustMngSelectInterface mshopDbaMobileCustMngSelectInterface;
	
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
            GetCustOpenIdRequestEntity getCustOpenIdRequestEntity = GetCustOpenIdRequestEntity.getGetCustOpenIdRequestEntity(appCustAppletConfig.getAppKey(), reqMap);

            // 应答报文
            GetCustOpenIdResponseEntity getCustOpenIdResponseEntity = new GetCustOpenIdResponseEntity();

            // 校验请求重复
            if (cacheInterface.checkToken(getCustOpenIdRequestEntity.getNonceStr())) {
                logger.info(MessageConst.RETURN_MSG_0000000003);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000003);
                return;
            }

            // 请求报文是否合法校验
            if (!appCustAppletConfig.getMchntNo().equals(getCustOpenIdRequestEntity.getMchntNo())) {
                logger.info(MessageConst.RETURN_MSG_1000000023);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_1000000023);
                return;
            }

            // 请求报文非空字段校验
            if (!getCustOpenIdRequestEntity.checkIsEmpty()) {
                logger.info(getCustOpenIdRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000006, getCustOpenIdResponseEntity.getGetCustOpenIdResponseEntityMap());
                return;
            }

            // 摘要
            if (!getCustOpenIdRequestEntity.checkDigest()) {
                logger.info(MessageConst.RETURN_MSG_0000000008);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000008, getCustOpenIdResponseEntity.getGetCustOpenIdResponseEntityMap());
                return;
            }

            // 规定最大长度的字段
            if (!getCustOpenIdRequestEntity.checkOverBit()) {
                logger.info(getCustOpenIdRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000009, getCustOpenIdResponseEntity.getGetCustOpenIdResponseEntityMap());
                return;
            }
            
            Map<String, Object> map = mshopDockOutsideDirectcWeChatAuthInterface.getWXOpenId(appCustAppletConfig.getAppId(), appCustAppletConfig.getAppSecret(), getCustOpenIdRequestEntity.getJsCode());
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
            	mpParam.put("wechatAppId", appCustAppletConfig.getAppId());
            	mpParam.put("wechatOpenId", openId);
            	mpParam.put("wechatUniqueIdent", wechatUniqueIdent);
            	// 客户端IP
            	mpParam.put("lateClientIp", getCustOpenIdRequestEntity.getClientIp());
            	// 定位标识 0-开启 1-未开启
            	if (CommonsConst.FIX_BIT_IDENT_0.equals(getCustOpenIdRequestEntity.getFixBitIdent())) {
                	// 经度
                	mpParam.put("lateLongitude", getCustOpenIdRequestEntity.getLongitude());
                	// 纬度
                	mpParam.put("lateLatitude", getCustOpenIdRequestEntity.getLatitude());
            	}
            	// 用户类型
            	mpParam.put("userType", CommonsConst.USER_TYPE_1);
            	boolean bl = mshopPlugKafkaProInterface.wechatCustInfoDefend(mpParam);
            	if (bl) {
                    logger.info("获取客户OPENID后加入客户维护队列成功");
            	} else {
                    logger.info("获取客户OPENID后加入客户维护队列失败");
            	}
            	
            	TblWechatAppletUserKey tblWechatAppletUserKey = new TblWechatAppletUserKey();
            	tblWechatAppletUserKey.setWechatAppId(appCustAppletConfig.getAppId());
            	tblWechatAppletUserKey.setWechatOpenId(openId);
            	TblWechatAppletUser tblWechatAppletUser = mshopDbaMobileCustMngSelectInterface.selectByPrimaryKeyTblWechatAppletUserMapper(tblWechatAppletUserKey);
            	if (tblWechatAppletUser != null) {
            		getCustOpenIdResponseEntity.setPhone(tblWechatAppletUser.getPhone());
            		getCustOpenIdResponseEntity.setOutletsOrg(tblWechatAppletUser.getLateOutletsOrg());
            		getCustOpenIdResponseEntity.setArtifOrg(tblWechatAppletUser.getLateArtifOrg());
            		getCustOpenIdResponseEntity.setLongitude(tblWechatAppletUser.getLateLongitude());
            		getCustOpenIdResponseEntity.setLatitude(tblWechatAppletUser.getLateLatitude());
            		getCustOpenIdResponseEntity.setCustNicknm(tblWechatAppletUser.getReserve1());
                    String part1 = openId.substring(0, 2);
                    String part2 = openId.substring(0, 4);
                    String path = appCustAppletConfig.getHeadscpStorePath() + appCustAppletConfig.getAppId() + File.separator + part1 + File.separator + part2 + File.separator;
                    String fileName = appCustAppletConfig.getHeadscpFileHead() + openId + "." + tblWechatAppletUser.getReserve2();
                    logger.info(path + fileName);
                    if (FileUtil.fileExists(path + fileName)) {
                        getCustOpenIdResponseEntity.setHeadscpImg(Base64Util.encode(FileUtil.fileReadByte(path + fileName)));
                    }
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

}
