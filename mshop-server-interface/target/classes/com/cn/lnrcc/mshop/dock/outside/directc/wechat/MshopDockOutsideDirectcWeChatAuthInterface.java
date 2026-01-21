package com.cn.lnrcc.mshop.dock.outside.directc.wechat;

import java.util.Map;

/**
 * @微信授权业务实现接口
 * @author 包洪利
 * @version 2020.06.24
 */
public interface MshopDockOutsideDirectcWeChatAuthInterface {

//  /** 微信授权业务实现接口 */
//  @Reference(timeout = 120000)
//  private MshopDockOutsideDirectcWeChatAuthInterface mshopDockOutsideDirectcWeChatAuthInterface;
	
    /**
     * @获取微信授权access_token
     * @param appId     小程序appId
     * @param appSecret 小程序appSecret
     * @return
     */
    public String getWXAccessToken(String appId, String appSecret);
	
    /**
     * @获取微信授权openId
     * @param baseUrl   跳转外部nginx地址
     * @param appId     小程序appId
     * @param appSecret 小程序appSecret
     * @param accessTokenKey 小程序redis accessToken
     * @param accessTokenKey 小程序redis accessToken feild1 域值1
     * @param accessTokenKey 小程序redis accessToken feild2 域值2
     * @return
     */
	public Map<String, Object> getWXOpenId(String appId, String appSecret, String jsCode) throws Exception;
    
    /**
     * @获取openId
     * @param appId 小程序appId
     * @param appSecret 小程序appSecret
     * @param openId OpenId
     * @param jsCode 小程序jsCode
     * @return
     * @throws Exception 
     */
    public Map<String, Object> getWXOpenId(String appId, String appSecret, String openId, String jsCode) throws Exception;
}
