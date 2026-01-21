package com.cn.lnrcc.mshop.bean.mobile;

import java.io.Serializable;

/**
 * @数据层--微信小程序用户日志表
 * @author 包洪利
 * @date 2022-08-10 17:01:48
 */
public class TblWechatAppletUserLog extends TblWechatAppletUserLogKey implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 用户姓名 */
    private String userSname = null;

    /** 身份证号 */
    private String pidNo = null;

    /** 用户性别 */
    private String userSex = null;

    /** 客户来源渠道 */
    private String custOriginChannel = null;

    /** 客户变更渠道 */
    private String custChangeChannel = null;

    /** 所属客户经理 */
    private String belongCustMng = null;

    /** 最近客户端IP */
    private String lateClientIp = null;

    /** 最近经度 */
    private String lateLongitude = null;

    /** 最近纬度 */
    private String lateLatitude = null;

    /** 最近网点机构 */
    private String lateOutletsOrg = null;

    /** 最近法人机构 */
    private String lateArtifOrg = null;

    /** 预留1 */
    private String reserve1 = null;

    /** 预留2 */
    private String reserve2 = null;

    /** 预留3 */
    private String reserve3 = null;

    /** 预留4 */
    private String reserve4 = null;

    /** 预留5 */
    private String reserve5 = null;

    /** 创建时间 */
    private String createTime = null;

    /** 创建用户 */
    private String createUser = null;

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
