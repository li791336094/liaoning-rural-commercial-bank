package com.cn.lnrcc.mshop.bean.mobile;

import java.io.Serializable;

/**
 * @数据层--微信小程序用户表
 * @author 包洪利
 * @date 2022-06-23 17:48:18
 */
public class TblWechatAppletUser extends TblWechatAppletUserKey implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 微信号 */
    private String wechatNo = null;

    /** 微信唯一标识客户在微信平台的唯一标识 */
    private String wechatUniqueIdent = null;

    /** 微信用户ID */
    private String wechatUserId = null;

    /** 用户姓名 */
    private String userSname = null;

    /** 手机号 */
    private String phone = null;

    /** 身份证号 */
    private String pidNo = null;

    /** 用户性别 */
    private String userSex = null;

    /** 用户密码 */
    private String userPass = null;

    /** 密钥ID */
    private String secretId = null;

    /** 密码修改时间 */
    private String passModifyTime = null;

    /** 密码错误次数限制(默认6次) */
    private String passErrorCountLimit = null;

    /** 密码错误次数(成功后重置0) */
    private String passErrorCount = null;

    /** 用户密码1 */
    private String userPass1 = null;

    /** 用户密码2 */
    private String userPass2 = null;

    /** 用户密码3 */
    private String userPass3 = null;

    /** 客户来源渠道 */
    private String custOriginChannel = null;

    /** 客户变更渠道 */
    private String custChangeChannel = null;

    /** 所属客户经理 */
    private String belongCustMng = null;

    /** 最近经度 */
    private String lateLongitude = null;

    /** 最近纬度 */
    private String lateLatitude = null;

    /** 最近网点机构 */
    private String lateOutletsOrg = null;

    /** 最近法人机构 */
    private String lateArtifOrg = null;

    /** 最近客户端IP */
    private String lateClientIp = null;

    /** 用户类型 0-游客、1-用户、2-签约客户 */
    private String userType = null;

    /** 客户昵称 */
    private String reserve1 = null;

    /** 预留2 */
    private String reserve2 = null;

    /** 预留3 */
    private String reserve3 = null;

    /** 预留4 */
    private String reserve4 = null;

    /** 预留5 */
    private String reserve5 = null;

    /** 1-是、2-否(或空)逻辑删除标识 */
    private String delIdent = null;

    /** 创建时间 */
    private String createTime = null;

    /** 创建用户 */
    private String createUser = null;

    /** 更新时间 */
    private String updateTime = null;

    /** 更新用户 */
    private String updateUser = null;

	/**
	 * @return 微信号
	 */
	public String getWechatNo() {
		return this.wechatNo;
	}

	/**
	 * @param 微信号
	 */
	public void setWechatNo(String wechatNo) {
		this.wechatNo = wechatNo;
	}

	/**
	 * @return 微信唯一标识客户在微信平台的唯一标识
	 */
	public String getWechatUniqueIdent() {
		return this.wechatUniqueIdent;
	}

	/**
	 * @param 微信唯一标识客户在微信平台的唯一标识
	 */
	public void setWechatUniqueIdent(String wechatUniqueIdent) {
		this.wechatUniqueIdent = wechatUniqueIdent;
	}

	/**
	 * @return 微信用户ID
	 */
	public String getWechatUserId() {
		return this.wechatUserId;
	}

	/**
	 * @param 微信用户ID
	 */
	public void setWechatUserId(String wechatUserId) {
		this.wechatUserId = wechatUserId;
	}

	/**
	 * @return 用户姓名
	 */
	public String getUserSname() {
		return this.userSname;
	}

	/**
	 * @param 用户姓名
	 */
	public void setUserSname(String userSname) {
		this.userSname = userSname;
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
	 * @return 身份证号
	 */
	public String getPidNo() {
		return this.pidNo;
	}

	/**
	 * @param 身份证号
	 */
	public void setPidNo(String pidNo) {
		this.pidNo = pidNo;
	}

	/**
	 * @return 用户性别
	 */
	public String getUserSex() {
		return this.userSex;
	}

	/**
	 * @param 用户性别
	 */
	public void setUserSex(String userSex) {
		this.userSex = userSex;
	}

	/**
	 * @return 用户密码
	 */
	public String getUserPass() {
		return this.userPass;
	}

	/**
	 * @param 用户密码
	 */
	public void setUserPass(String userPass) {
		this.userPass = userPass;
	}

	/**
	 * @return 密钥ID
	 */
	public String getSecretId() {
		return this.secretId;
	}

	/**
	 * @param 密钥ID
	 */
	public void setSecretId(String secretId) {
		this.secretId = secretId;
	}

	/**
	 * @return 密码修改时间
	 */
	public String getPassModifyTime() {
		return this.passModifyTime;
	}

	/**
	 * @param 密码修改时间
	 */
	public void setPassModifyTime(String passModifyTime) {
		this.passModifyTime = passModifyTime;
	}

	/**
	 * @return 密码错误次数限制(默认6次)
	 */
	public String getPassErrorCountLimit() {
		return this.passErrorCountLimit;
	}

	/**
	 * @param 密码错误次数限制(默认6次)
	 */
	public void setPassErrorCountLimit(String passErrorCountLimit) {
		this.passErrorCountLimit = passErrorCountLimit;
	}

	/**
	 * @return 密码错误次数(成功后重置0)
	 */
	public String getPassErrorCount() {
		return this.passErrorCount;
	}

	/**
	 * @param 密码错误次数(成功后重置0)
	 */
	public void setPassErrorCount(String passErrorCount) {
		this.passErrorCount = passErrorCount;
	}

	/**
	 * @return 用户密码1
	 */
	public String getUserPass1() {
		return this.userPass1;
	}

	/**
	 * @param 用户密码1
	 */
	public void setUserPass1(String userPass1) {
		this.userPass1 = userPass1;
	}

	/**
	 * @return 用户密码2
	 */
	public String getUserPass2() {
		return this.userPass2;
	}

	/**
	 * @param 用户密码2
	 */
	public void setUserPass2(String userPass2) {
		this.userPass2 = userPass2;
	}

	/**
	 * @return 用户密码3
	 */
	public String getUserPass3() {
		return this.userPass3;
	}

	/**
	 * @param 用户密码3
	 */
	public void setUserPass3(String userPass3) {
		this.userPass3 = userPass3;
	}

	/**
	 * @return 客户来源渠道
	 */
	public String getCustOriginChannel() {
		return this.custOriginChannel;
	}

	/**
	 * @param 客户来源渠道
	 */
	public void setCustOriginChannel(String custOriginChannel) {
		this.custOriginChannel = custOriginChannel;
	}

	/**
	 * @return 客户变更渠道
	 */
	public String getCustChangeChannel() {
		return this.custChangeChannel;
	}

	/**
	 * @param 客户变更渠道
	 */
	public void setCustChangeChannel(String custChangeChannel) {
		this.custChangeChannel = custChangeChannel;
	}

	/**
	 * @return 所属客户经理
	 */
	public String getBelongCustMng() {
		return this.belongCustMng;
	}

	/**
	 * @param 所属客户经理
	 */
	public void setBelongCustMng(String belongCustMng) {
		this.belongCustMng = belongCustMng;
	}

	/**
	 * @return 最近经度
	 */
	public String getLateLongitude() {
		return this.lateLongitude;
	}

	/**
	 * @param 最近经度
	 */
	public void setLateLongitude(String lateLongitude) {
		this.lateLongitude = lateLongitude;
	}

	/**
	 * @return 最近纬度
	 */
	public String getLateLatitude() {
		return this.lateLatitude;
	}

	/**
	 * @param 最近纬度
	 */
	public void setLateLatitude(String lateLatitude) {
		this.lateLatitude = lateLatitude;
	}

	/**
	 * @return 最近网点机构
	 */
	public String getLateOutletsOrg() {
		return this.lateOutletsOrg;
	}

	/**
	 * @param 最近网点机构
	 */
	public void setLateOutletsOrg(String lateOutletsOrg) {
		this.lateOutletsOrg = lateOutletsOrg;
	}

	/**
	 * @return 最近法人机构
	 */
	public String getLateArtifOrg() {
		return this.lateArtifOrg;
	}

	/**
	 * @param 最近法人机构
	 */
	public void setLateArtifOrg(String lateArtifOrg) {
		this.lateArtifOrg = lateArtifOrg;
	}

	/**
	 * @return 最近客户端IP
	 */
	public String getLateClientIp() {
		return this.lateClientIp;
	}

	/**
	 * @param 最近客户端IP
	 */
	public void setLateClientIp(String lateClientIp) {
		this.lateClientIp = lateClientIp;
	}

	/**
	 * @return 用户类型 0-游客、1-用户、2-签约客户
	 */
	public String getUserType() {
		return this.userType;
	}

	/**
	 * @param 用户类型 0-游客、1-用户、2-签约客户
	 */
	public void setUserType(String userType) {
		this.userType = userType;
	}

	/**
	 * @return 客户昵称
	 */
	public String getReserve1() {
		return this.reserve1;
	}

	/**
	 * @param 客户昵称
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
	 * @return 预留4
	 */
	public String getReserve4() {
		return this.reserve4;
	}

	/**
	 * @param 预留4
	 */
	public void setReserve4(String reserve4) {
		this.reserve4 = reserve4;
	}

	/**
	 * @return 预留5
	 */
	public String getReserve5() {
		return this.reserve5;
	}

	/**
	 * @param 预留5
	 */
	public void setReserve5(String reserve5) {
		this.reserve5 = reserve5;
	}

	/**
	 * @return 1-是、2-否(或空)逻辑删除标识
	 */
	public String getDelIdent() {
		return this.delIdent;
	}

	/**
	 * @param 1-是、2-否(或空)逻辑删除标识
	 */
	public void setDelIdent(String delIdent) {
		this.delIdent = delIdent;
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

}
