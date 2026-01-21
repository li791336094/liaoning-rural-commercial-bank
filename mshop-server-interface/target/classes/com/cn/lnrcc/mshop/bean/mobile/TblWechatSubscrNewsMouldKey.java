package com.cn.lnrcc.mshop.bean.mobile;

import java.io.Serializable;

/**
 * @数据层--微信订阅消息模板表--主键实体
 * @author 包洪利
 * @date 2022-08-29 16:29:48
 */
public class TblWechatSubscrNewsMouldKey implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 微信APPID */
    private String wechatAppId = null;

    /** 微信模板ID */
    private String wechatMouldId = null;

    /** 微信OPENID */
    private String wechatOpenId = null;

	/**
	 * @return 微信APPID
	 */
	public String getWechatAppId() {
		return this.wechatAppId;
	}

	/**
	 * @param 微信APPID
	 */
	public void setWechatAppId(String wechatAppId) {
		this.wechatAppId = wechatAppId;
	}

	/**
	 * @return 微信模板ID
	 */
	public String getWechatMouldId() {
		return this.wechatMouldId;
	}

	/**
	 * @param 微信模板ID
	 */
	public void setWechatMouldId(String wechatMouldId) {
		this.wechatMouldId = wechatMouldId;
	}

	/**
	 * @return 微信OPENID
	 */
	public String getWechatOpenId() {
		return this.wechatOpenId;
	}

	/**
	 * @param 微信OPENID
	 */
	public void setWechatOpenId(String wechatOpenId) {
		this.wechatOpenId = wechatOpenId;
	}

}
