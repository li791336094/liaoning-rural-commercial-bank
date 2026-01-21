package com.cn.lnrcc.mshop.bean.mobile;

import java.io.Serializable;

/**
 * @数据层--微信消息模板表--主键实体
 * @author 包洪利
 * @date 2022-08-29 16:29:48
 */
public class TblWechatNewsMouldKey implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 微信APPID */
    private String wechatAppId = null;

    /** 消息模板ID */
    private String newsMouldId = null;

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
	 * @return 消息模板ID
	 */
	public String getNewsMouldId() {
		return this.newsMouldId;
	}

	/**
	 * @param 消息模板ID
	 */
	public void setNewsMouldId(String newsMouldId) {
		this.newsMouldId = newsMouldId;
	}

}
