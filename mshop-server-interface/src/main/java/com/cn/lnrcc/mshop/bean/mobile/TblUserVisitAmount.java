package com.cn.lnrcc.mshop.bean.mobile;

import java.io.Serializable;

/**
 * @数据层--用户访问量表
 * @author 包洪利
 * @date 2022-08-09 23:22:02
 */
public class TblUserVisitAmount implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 访问ID */
    private String visitId = null;

    /** 访问日期 */
    private String visitDate = null;

    /** 业务类型 1007-通过单人聊天会话分享进入、1008-通过群聊会话分享进入、1001-通过发现栏小程序进入、1047-通过扫描小程序码进入、1011-通过扫描二维码进入、1012-通过长按图片识别二维码进入、1013-通过扫描手机相册中选取的二维码进入、1107-通过订阅消息进入、1089-通过微信聊天主界面下拉进入 */
    private String serviceType = null;

    /** 微信APPID */
    private String wechatAppId = null;

    /** 微信OPENID */
    private String wechatOpenId = null;

    /** 游客随机ID */
    private String visitorRandomId = null;

    /** 微信昵称 */
    private String wechatNicknm = null;

    /** 微信所在位置 */
    private String wechatPlacePosition = null;

    /** 微信头像 */
    private String wechatHeadscp = null;

    /** 签约标识 0-已签约 1-未签约 */
    private String signIdent = null;

    /** 网点机构 */
    private String outletsOrg = null;

    /** 法人机构 */
    private String artifOrg = null;

    /** 客户经理ID */
    private String custMngId = null;

    /** 客户端IP */
    private String clientIp = null;

    /** 经度 */
    private String longitude = null;

    /** 纬度 */
    private String latitude = null;

    /** 来源渠道 */
    private String originChannel = null;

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
	 * @return 访问ID
	 */
	public String getVisitId() {
		return this.visitId;
	}

	/**
	 * @param 访问ID
	 */
	public void setVisitId(String visitId) {
		this.visitId = visitId;
	}

	/**
	 * @return 访问日期
	 */
	public String getVisitDate() {
		return this.visitDate;
	}

	/**
	 * @param 访问日期
	 */
	public void setVisitDate(String visitDate) {
		this.visitDate = visitDate;
	}

	/**
	 * @return 业务类型 1007-通过单人聊天会话分享进入、1008-通过群聊会话分享进入、1001-通过发现栏小程序进入、1047-通过扫描小程序码进入、1011-通过扫描二维码进入、1012-通过长按图片识别二维码进入、1013-通过扫描手机相册中选取的二维码进入、1107-通过订阅消息进入、1089-通过微信聊天主界面下拉进入
	 */
	public String getServiceType() {
		return this.serviceType;
	}

	/**
	 * @param 业务类型 1007-通过单人聊天会话分享进入、1008-通过群聊会话分享进入、1001-通过发现栏小程序进入、1047-通过扫描小程序码进入、1011-通过扫描二维码进入、1012-通过长按图片识别二维码进入、1013-通过扫描手机相册中选取的二维码进入、1107-通过订阅消息进入、1089-通过微信聊天主界面下拉进入
	 */
	public void setServiceType(String serviceType) {
		this.serviceType = serviceType;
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
	 * @return 游客随机ID
	 */
	public String getVisitorRandomId() {
		return this.visitorRandomId;
	}

	/**
	 * @param 游客随机ID
	 */
	public void setVisitorRandomId(String visitorRandomId) {
		this.visitorRandomId = visitorRandomId;
	}

	/**
	 * @return 微信昵称
	 */
	public String getWechatNicknm() {
		return this.wechatNicknm;
	}

	/**
	 * @param 微信昵称
	 */
	public void setWechatNicknm(String wechatNicknm) {
		this.wechatNicknm = wechatNicknm;
	}

	/**
	 * @return 微信所在位置
	 */
	public String getWechatPlacePosition() {
		return this.wechatPlacePosition;
	}

	/**
	 * @param 微信所在位置
	 */
	public void setWechatPlacePosition(String wechatPlacePosition) {
		this.wechatPlacePosition = wechatPlacePosition;
	}

	/**
	 * @return 微信头像
	 */
	public String getWechatHeadscp() {
		return this.wechatHeadscp;
	}

	/**
	 * @param 微信头像
	 */
	public void setWechatHeadscp(String wechatHeadscp) {
		this.wechatHeadscp = wechatHeadscp;
	}

	/**
	 * @return 签约标识 0-已签约 1-未签约
	 */
	public String getSignIdent() {
		return this.signIdent;
	}

	/**
	 * @param 签约标识 0-已签约 1-未签约
	 */
	public void setSignIdent(String signIdent) {
		this.signIdent = signIdent;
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
	 * @return 客户经理ID
	 */
	public String getCustMngId() {
		return this.custMngId;
	}

	/**
	 * @param 客户经理ID
	 */
	public void setCustMngId(String custMngId) {
		this.custMngId = custMngId;
	}

	/**
	 * @return 客户端IP
	 */
	public String getClientIp() {
		return this.clientIp;
	}

	/**
	 * @param 客户端IP
	 */
	public void setClientIp(String clientIp) {
		this.clientIp = clientIp;
	}

	/**
	 * @return 经度
	 */
	public String getLongitude() {
		return this.longitude;
	}

	/**
	 * @param 经度
	 */
	public void setLongitude(String longitude) {
		this.longitude = longitude;
	}

	/**
	 * @return 纬度
	 */
	public String getLatitude() {
		return this.latitude;
	}

	/**
	 * @param 纬度
	 */
	public void setLatitude(String latitude) {
		this.latitude = latitude;
	}

	/**
	 * @return 来源渠道
	 */
	public String getOriginChannel() {
		return this.originChannel;
	}

	/**
	 * @param 来源渠道
	 */
	public void setOriginChannel(String originChannel) {
		this.originChannel = originChannel;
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
