package com.cn.lnrcc.mshop.dock.outside.directc.wechat;

import java.util.HashMap;
import java.util.Map;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.dubbo.config.annotation.Reference;
import org.apache.dubbo.config.annotation.Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.cn.lnrcc.mshop.common.CommonsConst;
import com.cn.lnrcc.mshop.config.DockOutsideDirectcConfig;
import com.cn.lnrcc.mshop.plug.redis.CacheInterface;
import com.cn.lnrcc.utils.http.LnrccHttpUtil;
import com.cn.lnrcc.utils.json.JsonUtil;

/**
 * @微信授权业务实现类
 * @author 包洪利
 * @version 2020.06.24
 */
@Service(interfaceClass = MshopDockOutsideDirectcWeChatPushInterface.class)
@Component
public class MshopDockOutsideDirectcWechatPushService extends MshopDockOutsideDirectcWechatCommonService implements MshopDockOutsideDirectcWeChatPushInterface {

	private static final Log logger = LogFactory.getLog(MshopDockOutsideDirectcWechatPushService.class);

	@Reference(timeout = 120000)
	private CacheInterface cacheInterface;

	@Autowired
	private DockOutsideDirectcConfig dockOutsideDirectcConfig;
	
    /** 微信授权业务实现接口 */
    @Reference(timeout = 120000)
    private MshopDockOutsideDirectcWeChatAuthInterface mshopDockOutsideDirectcWeChatAuthInterface;
	
    /**
	 * @发通知到客户微信
	 * @param mpParam
	 * @return
     * @throws Exception 
	 */
    public boolean sendWXMessage(Map<String, Object> mpParam) {
    	logger.info("发通知到客户微信业务--" + mpParam.toString());

    	// 小程序appId
		String appId = (String) mpParam.get("appId");
    	// 小程序appSecret
		String appSecret = CommonsConst.MP_WECHAT_APP_ID.get(appId);
		// 小程序openId
		String openId = (String) mpParam.get("openId");
		// 微信模板ID
		String wechatMouldId = (String) mpParam.get("wechatMouldId");
		// 消息模板跳转URL
		String newsMouldJumpURL = (String) mpParam.get("newsMouldJumpURL");
		// 消息模板关键字Json格式
		String newsMouldKeyword = (String) mpParam.get("newsMouldKeyword");
		// 消息模板参数Json格式
		String newsMouldParam = (String) mpParam.get("newsMouldParam");
		// 小程序发行版本 trial体验  formal正式
		String appletIssueVer  = (String) mpParam.get("appletIssueVer");
        try {

        	if (super.isNotEmpty(newsMouldParam)) {
    	        Map<String, Object> mpMouldParam = JsonUtil.jsonToMap(newsMouldParam);
    	        if (mpMouldParam != null && mpMouldParam.size() > 0) {
    	        	newsMouldJumpURL = newsMouldJumpURL + "?" + super.getWechatNoticeParam(mpParam, mpMouldParam);
    	        }
        	}
		
	        Map<String, Object> mpWechat = new HashMap<String, Object>();
	        mpWechat.put("touser", openId);
	        mpWechat.put("template_id", wechatMouldId);
	        mpWechat.put("page", newsMouldJumpURL);
	        if (super.isEmpty(appletIssueVer)) {
	        	appletIssueVer = "formal";
	        }
	        mpWechat.put("miniprogram_state", appletIssueVer);
	        mpWechat.put("lang", "zh_CN");
	
	        Map<String, Object> mpWechatData = JsonUtil.jsonToMap(newsMouldKeyword);
	        if (mpWechatData != null && mpWechatData.size() > 0) {
	        	mpWechatData = super.getWechatNoticeInfo(mpParam, mpWechatData);
	        }
	        mpWechat.put("data", mpWechatData);

        	// 小程序accessToken
    		String accessToken = mshopDockOutsideDirectcWeChatAuthInterface.getWXAccessToken(appId, appSecret);
    		
            String url = dockOutsideDirectcConfig.getBaseUrl() + "/cgi-bin/message/subscribe/send?access_token=" + accessToken;
            
        	String req = JsonUtil.mapToJson(mpWechat);
        	logger.info("微信订阅请求报文:" + req);
            String resp = LnrccHttpUtil.sendHttp(url, req, 60);
        	logger.info("微信订阅响应报文:" + resp);
        	Map<String, Object> mpWechatResp = JsonUtil.jsonToMap(resp);
            if(mpWechatResp != null && super.isNotEmpty(mpWechatResp.get("errcode"))){
            	double errcode = (Double) mpWechatResp.get("errcode");
            	if (errcode == 0) {
                    return true;
            	}
            }
            
        } catch (Exception e) {
        	logger.error("微信订阅报错" + e.getMessage(), e);
        }
        return false;
    }
}
