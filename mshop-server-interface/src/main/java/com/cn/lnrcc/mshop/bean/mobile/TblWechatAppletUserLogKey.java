package com.cn.lnrcc.mshop.bean.mobile;

import java.io.Serializable;

/**
 * @数据层--微信小程序用户日志表--主键实体
 * @author 包洪利
 * @date 2022-08-10 17:01:48
 */
public class TblWechatAppletUserLogKey implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 微信APPID */
    private String wechatAppId = null;

    /** 微信OPENID */
    private String wechatOpenId = null;

    /** 手机号 */
    private String phone = null;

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

	/**
	 * @return 手机号
	 */
	public String getPhone() {
		return this.phone;
	}

	/**
	 * @param 手机号
	 */
	public void setPhone(String phone) {
		this.phone = phone;
	}

}
