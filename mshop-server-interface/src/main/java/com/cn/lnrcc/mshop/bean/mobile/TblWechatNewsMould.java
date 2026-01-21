package com.cn.lnrcc.mshop.bean.mobile;

import java.io.Serializable;

/**
 * @数据层--微信消息模板表
 * @author 包洪利
 * @date 2022-08-29 16:29:48
 */
public class TblWechatNewsMould extends TblWechatNewsMouldKey implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 微信APP名称 */
    private String wechatAppName = null;

    /** 微信模板ID */
    private String wechatMouldId = null;

    /** 消息模板标识 0-启用 1-关闭 */
    private String newsMouldIdent = null;

    /** 消息模板类型 0-一次性订阅 1-长期订阅 */
    private String newsMouldType = null;

    /** 消息模板业务类型 A001-实时叫号 A002-经理营销 */
    private String newsMouldServiceType = null;

    /** 消息模板标题 */
    private String newsMouldTitle = null;

    /** 消息模板关键字Json格式 */
    private String newsMouldKeyword = null;

    /** 消息模板参数Json格式 */
    private String newsMouldParam = null;

    /** 消息模板跳转URL */
    private String newsMouldJumpUrl = null;

    /** 消息模板样例 */
    private String newsMouldSample = null;

    /** 消息模板说明 */
    private String newsMouldExplain = null;

    /** 小程序发行版本 trial体验  formal正式 */
    private String reserve1 = null;

    /** 预留2 */
    private String reserve2 = null;

    /** 预留3 */
    private String reserve3 = null;

    /** 创建时间 */
    private String createTime = null;

    /** 创建用户 */
    private String createUser = null;

	/**
	 * @return 微信APP名称
	 */
	public String getWechatAppName() {
		return this.wechatAppName;
	}

	/**
	 * @param 微信APP名称
	 */
	public void setWechatAppName(String wechatAppName) {
		this.wechatAppName = wechatAppName;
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
	 * @return 消息模板标识 0-启用 1-关闭
	 */
	public String getNewsMouldIdent() {
		return this.newsMouldIdent;
	}

	/**
	 * @param 消息模板标识 0-启用 1-关闭
	 */
	public void setNewsMouldIdent(String newsMouldIdent) {
		this.newsMouldIdent = newsMouldIdent;
	}

	/**
	 * @return 消息模板类型 0-一次性订阅 1-长期订阅
	 */
	public String getNewsMouldType() {
		return this.newsMouldType;
	}

	/**
	 * @param 消息模板类型 0-一次性订阅 1-长期订阅
	 */
	public void setNewsMouldType(String newsMouldType) {
		this.newsMouldType = newsMouldType;
	}

	/**
	 * @return 消息模板业务类型 A001-实时叫号 A002-经理营销
	 */
	public String getNewsMouldServiceType() {
		return this.newsMouldServiceType;
	}

	/**
	 * @param 消息模板业务类型 A001-实时叫号 A002-经理营销
	 */
	public void setNewsMouldServiceType(String newsMouldServiceType) {
		this.newsMouldServiceType = newsMouldServiceType;
	}

	/**
	 * @return 消息模板标题
	 */
	public String getNewsMouldTitle() {
		return this.newsMouldTitle;
	}

	/**
	 * @param 消息模板标题
	 */
	public void setNewsMouldTitle(String newsMouldTitle) {
		this.newsMouldTitle = newsMouldTitle;
	}

	/**
	 * @return 消息模板关键字Json格式
	 */
	public String getNewsMouldKeyword() {
		return this.newsMouldKeyword;
	}

	/**
	 * @param 消息模板关键字Json格式
	 */
	public void setNewsMouldKeyword(String newsMouldKeyword) {
		this.newsMouldKeyword = newsMouldKeyword;
	}

	/**
	 * @return 消息模板参数Json格式
	 */
	public String getNewsMouldParam() {
		return this.newsMouldParam;
	}

	/**
	 * @param 消息模板参数Json格式
	 */
	public void setNewsMouldParam(String newsMouldParam) {
		this.newsMouldParam = newsMouldParam;
	}

	/**
	 * @return 消息模板跳转URL
	 */
	public String getNewsMouldJumpUrl() {
		return this.newsMouldJumpUrl;
	}

	/**
	 * @param 消息模板跳转URL
	 */
	public void setNewsMouldJumpUrl(String newsMouldJumpUrl) {
		this.newsMouldJumpUrl = newsMouldJumpUrl;
	}

	/**
	 * @return 消息模板样例
	 */
	public String getNewsMouldSample() {
		return this.newsMouldSample;
	}

	/**
	 * @param 消息模板样例
	 */
	public void setNewsMouldSample(String newsMouldSample) {
		this.newsMouldSample = newsMouldSample;
	}

	/**
	 * @return 消息模板说明
	 */
	public String getNewsMouldExplain() {
		return this.newsMouldExplain;
	}

	/**
	 * @param 消息模板说明
	 */
	public void setNewsMouldExplain(String newsMouldExplain) {
		this.newsMouldExplain = newsMouldExplain;
	}

	/**
	 * @return 小程序发行版本 trial体验  formal正式
	 */
	public String getReserve1() {
		return this.reserve1;
	}

	/**
	 * @param 小程序发行版本 trial体验  formal正式
	 */
	public void setReserve1(String reserve1) {
		this.reserve1 = reserve1;
	}

	/**
	 * @return 预留2
	 */
	public String getReserve2() {
		return this.reserve2;
	}

	/**
	 * @param 预留2
	 */
	public void setReserve2(String reserve2) {
		this.reserve2 = reserve2;
	}

	/**
	 * @return 预留3
	 */
	public String getReserve3() {
		return this.reserve3;
	}

	/**
	 * @param 预留3
	 */
	public void setReserve3(String reserve3) {
		this.reserve3 = reserve3;
	}

	/**
	 * @return 创建时间
	 */
	public String getCreateTime() {
		return this.createTime;
	}

	/**
	 * @param 创建时间
	 */
	public void setCreateTime(String createTime) {
		this.createTime = createTime;
	}

	/**
	 * @return 创建用户
	 */
	public String getCreateUser() {
		return this.createUser;
	}

	/**
	 * @param 创建用户
	 */
	public void setCreateUser(String createUser) {
		this.createUser = createUser;
	}

}
