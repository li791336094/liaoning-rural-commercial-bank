package com.cn.lnrcc.mshop.bean.mobile;

import java.io.Serializable;

/**
 * @数据层--微信小程序用户表--主键实体
 * @author 包洪利
 * @date 2022-06-23 17:48:18
 */
public class TblWechatAppletUserKey implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 微信APPID */
    private String wechatAppId = null;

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
