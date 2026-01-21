package com.cn.lnrcc.mshop.dock.outside.directc.wechat;

import java.util.HashMap;
import java.util.Map;

import org.apache.dubbo.config.annotation.Reference;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.cn.lnrcc.mshop.common.RedisKeyConst;
import com.cn.lnrcc.mshop.config.DockOutsideDirectcConfig;
import com.cn.lnrcc.mshop.dock.outside.directc.MshopDockOutsideDirectcCommonService;
import com.cn.lnrcc.mshop.plug.redis.CacheInterface;
import com.cn.lnrcc.utils.http.LnrccHttpUtil;
import com.cn.lnrcc.utils.json.JsonUtil;

/**
 * @对接服务层--金信微金融对接服务层内部直连微信服务群通用模块
 * @author 包洪利
 */
@Component
public class MshopDockOutsideDirectcWechatCommonService extends MshopDockOutsideDirectcCommonService {

    private final static Logger logger = LoggerFactory.getLogger(MshopDockOutsideDirectcWechatCommonService.class);

    /** 对接服务层--金信微金融对接服务层外部直连服务群模块配置 */
    @Autowired
    private DockOutsideDirectcConfig dockOutsideDirectcConfig;

	/** Redis缓存服务群--缓存业务增删改查接口 */
	@Reference(timeout = 120000)
	private CacheInterface cacheInterface;
    
    /**
     * @获取微信openId
     * @param appId 小程序appId
     * @param appSecret 小程序appSecret
     * @param jsCode 小程序jsCode
     * @return
     */
	protected Map<String, Object> getWechatopenId(String appId, String appSecret, String jsCode) throws Exception {
    	logger.info("获取微信openId业务开始");
        try {
            String url = dockOutsideDirectcConfig.getJsCodeUrl() + "?grant_type=authorization_code&appid=" + appId +  "&secret=" + appSecret + "&js_code=" + jsCode;
        	logger.info("获取微信openId业务请求报文:" + url);
        	String resp = LnrccHttpUtil.findHttpGetContent(url);
        	logger.info("获取微信openId业务响应报文:" + resp);
        	Map<String, Object> respmap = JsonUtil.jsonToMap(resp);
            if (respmap.containsKey("errcode")) {
            	logger.info("获取微信openId业务失败");
            	return null;
            } else {
            	logger.info("获取微信openId业务成功");
            	Map<String, Object> map = new HashMap<String, Object>();
                map.put("openid", respmap.get("openid"));
                map.put("unionid", respmap.get("unionid"));
                map.put("session_key", respmap.get("session_key"));
                return map ;
            }
        } catch(Exception e) {
        	e.printStackTrace();
        	logger.error("获取微信openId异常--" + e.getMessage(), e);
        }
        return null;
    }
	
	/**
	 * @获取微信通知参数
	 * @param mpParam
	 * @param mpWechatData
	 * @return
	 * @throws Exception
	 */
	protected String getWechatNoticeParam(Map<String, Object> mpParam, Map<String, Object> mpWechatData) throws Exception {
        if (mpWechatData != null && mpWechatData.size() > 0) {
        	StringBuilder sb = new StringBuilder("");
        	int i = 0;
        	for (String key : mpWechatData.keySet()) {
        		Object value = mpWechatData.get(key);
    			if (super.isNotEmpty(mpParam.get(value))) {
    				if (i > 0) {
                		sb.append("&");
    				}
            		sb.append(key);
            		sb.append("=");
            		sb.append(mpParam.get(value));
    			}
    			i = i + 1;
        	}
        	return sb.toString();
        }
        return null;
	}
	
	/**
	 * @获取微信通知信息
	 * @param mpParam
	 * @param mpWechatData
	 * @return
	 * @throws Exception
	 */
	protected Map<String, Object> getWechatNoticeInfo(Map<String, Object> mpParam, Map<String, Object> mpWechatData) throws Exception {
        if (mpWechatData != null && mpWechatData.size() > 0) {
        	for (String key : mpWechatData.keySet()) {
        		Object value = mpWechatData.get(key);
        		if (value instanceof String) {
        			if (super.isEmpty(mpParam.get(value))) {
        				mpWechatData.put(key, "");
        			} else {
        				mpWechatData.put(key, mpParam.get(value));
        			}
        			mpWechatData.remove(value);
        		} else if (value instanceof Map) {
    				mpWechatData.put(key, this.getWechatNoticeInfo(mpParam, (Map<String, Object>) value));
        		} else {
        			mpWechatData.remove(key);
        			mpWechatData.remove(value);
        		}
        	}
        }
        return mpWechatData;
	}

    /**
     * @获取微信授权access_token
     * @param appId     小程序appId
     * @param appSecret 小程序appSecret
     * @return
     */
    public String getWechatAccessToken(String appId, String appSecret) {
        logger.info("获取微信授权access_token业务--appId:" + appId);
        boolean bl = true;
        try {
        	bl = cacheInterface.lock(RedisKeyConst.DOCK_OUTSIDE_DIRECTC_WECHAT_ACCESS_TOKEN_KEY_LOCK);
            logger.info("获取微信授权access_token业务--获取锁-" + bl);
            String url = dockOutsideDirectcConfig.getBaseUrl() + "/cgi-bin/token?grant_type=client_credential&appid=" + appId + "&secret=" + appSecret;
        	String resp = LnrccHttpUtil.findHttpGetContent(url);
        	if (resp != null) {
        		Map<String, Object> mpResp = JsonUtil.jsonToMap(resp);
                if(mpResp.containsKey("access_token")){
                    String access_token = mpResp.get("access_token").toString();
                    logger.info("获取微信授权access_token业务--access_token:" + access_token);
                    cacheInterface.hsetOri(RedisKeyConst.DOCK_OUTSIDE_DIRECTC_WECHAT_ACCESS_TOKEN_KEY + appId, RedisKeyConst.DOCK_OUTSIDE_DIRECTC_WECHAT_ACCESS_TOKEN_FIELD1, access_token);
                    cacheInterface.hsetOri(RedisKeyConst.DOCK_OUTSIDE_DIRECTC_WECHAT_ACCESS_TOKEN_KEY + appId, RedisKeyConst.DOCK_OUTSIDE_DIRECTC_WECHAT_ACCESS_TOKEN_FIELD2, System.currentTimeMillis() + 7200000);
                    return access_token ;
                }
        	}
        } catch(Exception e) {
        	logger.error("微信获取到access_token报错" + e.getMessage(), e);
        } finally {
        	if (bl) {
            	cacheInterface.unlock(RedisKeyConst.DOCK_OUTSIDE_DIRECTC_WECHAT_ACCESS_TOKEN_KEY_LOCK);
        	}
        } 
        return null;
    }
}
