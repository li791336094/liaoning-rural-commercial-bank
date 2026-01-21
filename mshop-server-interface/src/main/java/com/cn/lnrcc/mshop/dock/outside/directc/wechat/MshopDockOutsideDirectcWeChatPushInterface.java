package com.cn.lnrcc.mshop.dock.outside.directc.wechat;

import java.util.Map;

/**
 * @微信授权业务实现接口
 */
public interface MshopDockOutsideDirectcWeChatPushInterface {

//  /** 微信授权业务实现接口 */
//  @Reference(timeout = 120000)
//  private MshopDockOutsideDirectcWeChatPushInterface mshopDockOutsideDirectcWeChatPushInterface;
	
    /**
	 * @发通知到客户微信
	 * @param mpParam
	 * @return
     * @throws Exception 
	 */
    public boolean sendWXMessage(Map<String, Object> mpParam);

}
