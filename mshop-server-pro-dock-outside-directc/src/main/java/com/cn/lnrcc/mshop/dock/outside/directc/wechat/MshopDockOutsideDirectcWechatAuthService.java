package com.cn.lnrcc.mshop.dock.outside.directc.wechat;

import java.util.HashMap;
import java.util.Map;


import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.dubbo.config.annotation.Reference;
import org.apache.dubbo.config.annotation.Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import com.alibaba.fastjson.JSONObject;
import com.cn.lnrcc.mshop.common.RedisKeyConst;
import com.cn.lnrcc.mshop.config.DockOutsideDirectcConfig;
import com.cn.lnrcc.mshop.plug.redis.CacheInterface;
import com.cn.lnrcc.utils.http.LnrccHttpUtil;
import com.cn.lnrcc.utils.json.JsonUtil;

/**
 * @微信授权业务实现类
 * @author 包洪利
 * @version 2020.06.24
 */
@Service(interfaceClass = MshopDockOutsideDirectcWeChatAuthInterface.class)
@Component
public class MshopDockOutsideDirectcWechatAuthService extends MshopDockOutsideDirectcWechatCommonService implements MshopDockOutsideDirectcWeChatAuthInterface {

	private static final Log logger = LogFactory.getLog(MshopDockOutsideDirectcWechatAuthService.class);

    /** 对接服务层--金信微金融对接服务层外部直连服务群模块配置 */
    @Autowired
    private DockOutsideDirectcConfig dockOutsideDirectcConfig;

	@Reference(timeout = 120000)
	private CacheInterface cacheInterface;

    /**
     * @获取微信授权access_token
     * @param appId     小程序appId
     * @param appSecret 小程序appSecret
     * @return
     */
    public String getWXAccessToken(String appId, String appSecret) {
        logger.info("获取微信授权access_token业务--appId:" + appId);
        try {
	    	Object obj = cacheInterface.hgetOri(RedisKeyConst.DOCK_OUTSIDE_DIRECTC_WECHAT_ACCESS_TOKEN_KEY + appId, RedisKeyConst.DOCK_OUTSIDE_DIRECTC_WECHAT_ACCESS_TOKEN_FIELD2);
	    	if (obj == null) {
	            logger.info("获取微信授权access_token业务--未发现Token");
	            return super.getWechatAccessToken(appId, appSecret);
	    	} else {
		    	long timeMills = Long.parseLong((String) obj);
		    	long time = System.currentTimeMillis();
		    	if((time - 10000) > timeMills){
		            logger.info("获取微信授权access_token业务--Token已过期");
		    		return super.getWechatAccessToken(appId, appSecret);
		    	}else{
		    		return (String) cacheInterface.hgetOri(RedisKeyConst.DOCK_OUTSIDE_DIRECTC_WECHAT_ACCESS_TOKEN_KEY + appId, RedisKeyConst.DOCK_OUTSIDE_DIRECTC_WECHAT_ACCESS_TOKEN_FIELD1);
		    	}
	    	}
        } catch (Exception e) {
        	logger.error("微信获取到access_token报错" + e.getMessage(), e);
        }
        return null;
    }
    
    /**
     * @获取openId
     * @param appId 小程序appId
     * @param appSecret 小程序appSecret
     * @param jsCode 小程序jsCode
     * @return
     * @throws Exception 
     */
    public Map<String, Object> getWXOpenId(String appId, String appSecret, String jsCode) throws Exception {
    	logger.info("获取openId开始");
    	Map<String, Object> mpResp = super.getWechatopenId(appId, appSecret, jsCode);
		if (mpResp == null || mpResp.size() == 0) {
			return null;
		}
		String openId = (String) mpResp.get("openid");
		cacheInterface.set(RedisKeyConst.DOCK_OUTSIDE_DIRECTC_WECHAT_OPEN_ID_KEY + appId + openId, mpResp, 
				RedisKeyConst.DOCK_OUTSIDE_DIRECTC_WECHAT_OPEN_ID_TIME_OUT);
    	logger.info("获取openId结束");
        return mpResp;
    }
    
    /**
     * @获取openId
     * @param appId 小程序appId
     * @param appSecret 小程序appSecret
     * @param openId OpenId
     * @param jsCode 小程序jsCode
     * @return
     * @throws Exception 
     */
    public Map<String, Object> getWXOpenId(String appId, String appSecret, String openId, String jsCode) throws Exception {
    	logger.info("获取openId开始");
    	Map<String, Object> mpResp = new HashMap<String, Object>();
    	if (super.isEmpty(openId)) {
    		mpResp = super.getWechatopenId(appId, appSecret, jsCode);
    		if (mpResp == null || mpResp.size() == 0) {
    			return null;
    		}
    		openId = (String) mpResp.get("openid");
    		cacheInterface.set(RedisKeyConst.DOCK_OUTSIDE_DIRECTC_WECHAT_OPEN_ID_KEY + appId + openId, mpResp, 
    				RedisKeyConst.DOCK_OUTSIDE_DIRECTC_WECHAT_OPEN_ID_TIME_OUT);
    	} else {
        	Object obj = cacheInterface.get(RedisKeyConst.DOCK_OUTSIDE_DIRECTC_WECHAT_OPEN_ID_KEY + appId + openId);
        	if (obj == null) {
        		mpResp = super.getWechatopenId(appId, appSecret, jsCode);
        		if (mpResp == null || mpResp.size() == 0) {
        			return null;
        		}
        		openId = (String) mpResp.get("openid");
        		cacheInterface.set(RedisKeyConst.DOCK_OUTSIDE_DIRECTC_WECHAT_OPEN_ID_KEY + appId + openId, mpResp, 
        				RedisKeyConst.DOCK_OUTSIDE_DIRECTC_WECHAT_OPEN_ID_TIME_OUT);
        	} else {
        		mpResp = (Map<String, Object>) obj;
        	}
    	}
    	logger.info("获取openId结束");
        return mpResp;
    }
}
