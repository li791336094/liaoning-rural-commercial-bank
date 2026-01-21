package com.cn.lnrcc.mshop.bean.mobile;

import java.io.Serializable;

/**
 * @数据层--客户经理扩展功能签约表--主键实体
 * @author 包洪利
 * @date 2023-02-20 14:31:55
 */
public class TblCustMngExtendFuncSignKey implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 业务标识 码值表（1012-业务标识）B009-产品超市 */
    private String serviceIdent = null;

    /** 微信APPID */
    private String wechatAppId = null;

    /** 微信OPENID */
    private String wechatOpenId = null;

	/**
	 * @return 业务标识 码值表（1012-业务标识）B009-产品超市
	 */
	public String getServiceIdent() {
		return this.serviceIdent;
	}

	/**
	 * @param 业务标识 码值表（1012-业务标识）B009-产品超市
	 */
	public void setServiceIdent(String serviceIdent) {
		this.serviceIdent = serviceIdent;
	}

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
