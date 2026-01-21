package com.cn.lnrcc.mshop.bean.mobile;

import java.io.Serializable;

/**
 * @数据层--营销线索管理表
 * @author 包洪利
 * @date 2022-11-14 10:18:35
 */
public class TblMarketClueMng implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 线索ID */
    private String clueId = null;

    /** 线索来源渠道 MSHOP */
    private String clueOriginChannel = null;

    /** 线索类型 */
    private String clueType = null;

    /** 微信APPID */
    private String wechatAppId = null;

    /** 微信OPENID */
    private String wechatOpenId = null;

    /** 微信UNIONID */
    private String wechatUnionId = null;

    /** 客户姓名 */
    private String custSname = null;

    /** 手机号 */
    private String phone = null;

    /** 证件号 */
    private String certNo = null;

    /** 网点机构 */
    private String outletsOrg = null;

    /** 法人机构 */
    private String artifOrg = null;

    /** 法人代码 */
    private String artifCode = null;

    /** 客户经理 */
    private String custMng = null;

    /** 所属机构 */
    private String belongOrg = null;

    /** 线索状态 0-已办理 1-新线索 2-待领用 3-待办理 */
    private String clueStatus = null;

    /** 线索日期 */
    private String clueDate = null;

    /** 领用日期 */
    private String collectDate = null;

    /** 已办理日期 */
    private String finishHandleDate = null;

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

    /** 预留6 */
    private String reserve6 = null;

    /** 预留7 */
    private String reserve7 = null;

    /** 预留8 */
    private String reserve8 = null;

    /** 创建时间 */
    private String createTime = null;

    /** 创建用户 */
    private String createUser = null;

    /** 更新时间 */
    private String updateTime = null;

    /** 更新用户 */
    private String updateUser = null;

	/**
	 * @return 线索ID
	 */
	public String getClueId() {
		return this.clueId;
	}

	/**
	 * @param 线索ID
	 */
	public void setClueId(String clueId) {
		this.clueId = clueId;
	}

	/**
	 * @return 线索来源渠道 MSHOP
	 */
	public String getClueOriginChannel() {
		return this.clueOriginChannel;
	}

	/**
	 * @param 线索来源渠道 MSHOP
	 */
	public void setClueOriginChannel(String clueOriginChannel) {
		this.clueOriginChannel = clueOriginChannel;
	}

	/**
	 * @return 线索类型
	 */
	public String getClueType() {
		return this.clueType;
	}

	/**
	 * @param 线索类型
	 */
	public void setClueType(String clueType) {
		this.clueType = clueType;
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
	 * @return 微信UNIONID
	 */
	public String getWechatUnionId() {
		return this.wechatUnionId;
	}

	/**
	 * @param 微信UNIONID
	 */
	public void setWechatUnionId(String wechatUnionId) {
		this.wechatUnionId = wechatUnionId;
	}

	/**
	 * @return 客户姓名
	 */
	public String getCustSname() {
		return this.custSname;
	}

	/**
	 * @param 客户姓名
	 */
	public void setCustSname(String custSname) {
		this.custSname = custSname;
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
	 * @return 证件号
	 */
	public String getCertNo() {
		return this.certNo;
	}

	/**
	 * @param 证件号
	 */
	public void setCertNo(String certNo) {
		this.certNo = certNo;
	}

	/**
	 * @return 网点机构
	 */
	public String getOutletsOrg() {
		return this.outletsOrg;
	}

	/**
	 * @param 网点机构
	 */
	public void setOutletsOrg(String outletsOrg) {
		this.outletsOrg = outletsOrg;
	}

	/**
	 * @return 法人机构
	 */
	public String getArtifOrg() {
		return this.artifOrg;
	}

	/**
	 * @param 法人机构
	 */
	public void setArtifOrg(String artifOrg) {
		this.artifOrg = artifOrg;
	}

	/**
	 * @return 法人代码
	 */
	public String getArtifCode() {
		return this.artifCode;
	}

	/**
	 * @param 法人代码
	 */
	public void setArtifCode(String artifCode) {
		this.artifCode = artifCode;
	}

	/**
	 * @return 客户经理
	 */
	public String getCustMng() {
		return this.custMng;
	}

	/**
	 * @param 客户经理
	 */
	public void setCustMng(String custMng) {
		this.custMng = custMng;
	}

	/**
	 * @return 所属机构
	 */
	public String getBelongOrg() {
		return this.belongOrg;
	}

	/**
	 * @param 所属机构
	 */
	public void setBelongOrg(String belongOrg) {
		this.belongOrg = belongOrg;
	}

	/**
	 * @return 线索状态 0-已办理 1-新线索 2-待领用 3-待办理
	 */
	public String getClueStatus() {
		return this.clueStatus;
	}

	/**
	 * @param 线索状态 0-已办理 1-新线索 2-待领用 3-待办理
	 */
	public void setClueStatus(String clueStatus) {
		this.clueStatus = clueStatus;
	}

	/**
	 * @return 线索日期
	 */
	public String getClueDate() {
		return this.clueDate;
	}

	/**
	 * @param 线索日期
	 */
	public void setClueDate(String clueDate) {
		this.clueDate = clueDate;
	}

	/**
	 * @return 领用日期
	 */
	public String getCollectDate() {
		return this.collectDate;
	}

	/**
	 * @param 领用日期
	 */
	public void setCollectDate(String collectDate) {
		this.collectDate = collectDate;
	}

	/**
	 * @return 已办理日期
	 */
	public String getFinishHandleDate() {
		return this.finishHandleDate;
	}

	/**
	 * @param 已办理日期
	 */
	public void setFinishHandleDate(String finishHandleDate) {
		this.finishHandleDate = finishHandleDate;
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
	 * @return 预留6
	 */
	public String getReserve6() {
		return this.reserve6;
	}

	/**
	 * @param 预留6
	 */
	public void setReserve6(String reserve6) {
		this.reserve6 = reserve6;
	}

	/**
	 * @return 预留7
	 */
	public String getReserve7() {
		return this.reserve7;
	}

	/**
	 * @param 预留7
	 */
	public void setReserve7(String reserve7) {
		this.reserve7 = reserve7;
	}

	/**
	 * @return 预留8
	 */
	public String getReserve8() {
		return this.reserve8;
	}

	/**
	 * @param 预留8
	 */
	public void setReserve8(String reserve8) {
		this.reserve8 = reserve8;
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
