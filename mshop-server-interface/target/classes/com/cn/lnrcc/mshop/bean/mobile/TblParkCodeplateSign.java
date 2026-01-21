package com.cn.lnrcc.mshop.bean.mobile;

import java.io.Serializable;

/**
 * @数据层--停车码牌签约表
 * @author 包洪利
 * @date 2023-01-13 16:33:36
 */
public class TblParkCodeplateSign implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 签约ID */
    private String signId = null;

    /** 微信APPID */
    private String wechatAppId = null;

    /** 微信OPENID */
    private String wechatOpenId = null;

    /** 客户昵称 */
    private String custNicknm = null;

    /** 手机号 */
    private String phone = null;

    /** 车牌类型 0-蓝牌（默认） 1-绿牌 2-黄牌 */
    private String licplateType = null;

    /** 车牌号 */
    private String licplateNo = null;

    /** 使用标识0-删除，1-使用 */
    private String useIdent = null;

    /** 签约时间 */
    private String signTime = null;

    /** 解约时间 */
    private String dissTime = null;

    /** 是否微信授权手机号0-否，1-是 */
    private String wechatAuth = null;

    /** 预留1 */
    private String reserve1 = null;

    /** 预留2 */
    private String reserve2 = null;

    /** 预留3 */
    private String reserve3 = null;

    /** 更新用户 */
    private String updateUser = null;

    /** 创建用户 */
    private String createUser = null;

    /** 更新时间 */
    private String updateTime = null;

    /** 创建时间 */
    private String createTime = null;

	/**
	 * @return 签约ID
	 */
	public String getSignId() {
		return this.signId;
	}

	/**
	 * @param 签约ID
	 */
	public void setSignId(String signId) {
		this.signId = signId;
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

	/**
	 * @return 客户昵称
	 */
	public String getCustNicknm() {
		return this.custNicknm;
	}

	/**
	 * @param 客户昵称
	 */
	public void setCustNicknm(String custNicknm) {
		this.custNicknm = custNicknm;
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

	/**
	 * @return 车牌类型 0-蓝牌（默认） 1-绿牌 2-黄牌
	 */
	public String getLicplateType() {
		return this.licplateType;
	}

	/**
	 * @param 车牌类型 0-蓝牌（默认） 1-绿牌 2-黄牌
	 */
	public void setLicplateType(String licplateType) {
		this.licplateType = licplateType;
	}

	/**
	 * @return 车牌号
	 */
	public String getLicplateNo() {
		return this.licplateNo;
	}

	/**
	 * @param 车牌号
	 */
	public void setLicplateNo(String licplateNo) {
		this.licplateNo = licplateNo;
	}

	/**
	 * @return 使用标识0-删除，1-使用
	 */
	public String getUseIdent() {
		return this.useIdent;
	}

	/**
	 * @param 使用标识0-删除，1-使用
	 */
	public void setUseIdent(String useIdent) {
		this.useIdent = useIdent;
	}

	/**
	 * @return 签约时间
	 */
	public String getSignTime() {
		return this.signTime;
	}

	/**
	 * @param 签约时间
	 */
	public void setSignTime(String signTime) {
		this.signTime = signTime;
	}

	/**
	 * @return 解约时间
	 */
	public String getDissTime() {
		return this.dissTime;
	}

	/**
	 * @param 解约时间
	 */
	public void setDissTime(String dissTime) {
		this.dissTime = dissTime;
	}

	/**
	 * @return 是否微信授权手机号0-否，1-是
	 */
	public String getWechatAuth() {
		return this.wechatAuth;
	}

	/**
	 * @param 是否微信授权手机号0-否，1-是
	 */
	public void setWechatAuth(String wechatAuth) {
		this.wechatAuth = wechatAuth;
	}

	/**
	 * @return 预留1
	 */
	public String getReserve1() {
		return this.reserve1;
	}

	/**
	 * @param 预留1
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
	 * @return 更新用户
	 */
	public String getUpdateUser() {
		return this.updateUser;
	}

	/**
	 * @param 更新用户
	 */
	public void setUpdateUser(String updateUser) {
		this.updateUser = updateUser;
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

	/**
	 * @return 更新时间
	 */
	public String getUpdateTime() {
		return this.updateTime;
	}

	/**
	 * @param 更新时间
	 */
	public void setUpdateTime(String updateTime) {
		this.updateTime = updateTime;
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

}
