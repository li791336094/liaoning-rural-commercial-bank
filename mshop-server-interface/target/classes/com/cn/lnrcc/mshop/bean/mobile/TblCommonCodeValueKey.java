package com.cn.lnrcc.mshop.bean.mobile;

import java.io.Serializable;

/**
 * @数据层--通用码值表--主键实体
 * @author 包洪利
 * @date 2022-08-30 17:59:06
 */
public class TblCommonCodeValueKey implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 应用ID */
    private String appId = null;

    /** 类型区分 1001-微信小程序进入场景值、1002-营销微信推送场景值、1003-业务场景码、1004-凭证种类场景值、1005-小程序营销码类型 */
    private String typeDiff = null;

    /** 定量ID */
    private String constId = null;

	/**
	 * @return 应用ID
	 */
	public String getAppId() {
		return this.appId;
	}

	/**
	 * @param 应用ID
	 */
	public void setAppId(String appId) {
		this.appId = appId;
	}

	/**
	 * @return 类型区分 1001-微信小程序进入场景值、1002-营销微信推送场景值、1003-业务场景码、1004-凭证种类场景值、1005-小程序营销码类型
	 */
	public String getTypeDiff() {
		return this.typeDiff;
	}

	/**
	 * @param 类型区分 1001-微信小程序进入场景值、1002-营销微信推送场景值、1003-业务场景码、1004-凭证种类场景值、1005-小程序营销码类型
	 */
	public void setTypeDiff(String typeDiff) {
		this.typeDiff = typeDiff;
	}

	/**
	 * @return 定量ID
	 */
	public String getConstId() {
		return this.constId;
	}

	/**
	 * @param 定量ID
	 */
	public void setConstId(String constId) {
		this.constId = constId;
	}

}
