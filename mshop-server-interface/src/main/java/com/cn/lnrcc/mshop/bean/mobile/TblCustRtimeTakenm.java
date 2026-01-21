package com.cn.lnrcc.mshop.bean.mobile;

import java.io.Serializable;

/**
 * @数据层--客户实时取号表
 * @author 包洪利
 * @date 2022-06-23 17:48:18
 */
public class TblCustRtimeTakenm implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 实时取号ID */
    private String rtimeTakenmId = null;

    /** 微信APPID */
    private String wechatAppId = null;

    /** 微信OPENID/客户经理编号 */
    private String wechatOpenId = null;

    /** 机构号 */
    private String orgNo = null;

    /** 手机号 */
    private String phone = null;

    /** 排队号 */
    private String liveupNo = null;

    /** 队列号校验码 */
    private String queuenmCheckc = null;

    /** 取号日期yyyyMMdd */
    private String takenmDate = null;

    /** 取号时间HHmmss */
    private String takenmTime = null;

    /** 排队状态 0-取号中 1-等候中 2-正在办理业务 3-业务已办理 */
    private String liveupStatus = null;

    /** 业务ID BS7391-个人业务;BS7392-对公业务 */
    private String serviceId = null;

    /** 业务名称 */
    private String serviceName = null;

    /** 可办理窗口 */
    private String canHandleWindow = null;

    /** 当前办理窗口 */
    private String curHandleWindow = null;

    /** 等待人数 */
    private String waitNemop = null;

    /** 网点总等待人数 */
    private String outletsTotalWaitNemop = null;

    /** 预约换号标识 0或空-不是 1-是 */
    private String subsChagenoIdent = null;

    /** 预约号 */
    private String subsNo = null;

    /** 设备编号 */
    private String deviceNum = null;

    /** 客户姓名 */
    private String reserve1 = null;

    /** 身份证号 */
    private String reserve2 = null;

    /** 取号渠道 0-客户取号 1-客户经理取号 2-客户预约转号 */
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
	 * @return 实时取号ID
	 */
	public String getRtimeTakenmId() {
		return this.rtimeTakenmId;
	}

	/**
	 * @param 实时取号ID
	 */
	public void setRtimeTakenmId(String rtimeTakenmId) {
		this.rtimeTakenmId = rtimeTakenmId;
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
	 * @return 微信OPENID/客户经理编号
	 */
	public String getWechatOpenId() {
		return this.wechatOpenId;
	}

	/**
	 * @param 微信OPENID/客户经理编号
	 */
	public void setWechatOpenId(String wechatOpenId) {
		this.wechatOpenId = wechatOpenId;
	}

	/**
	 * @return 机构号
	 */
	public String getOrgNo() {
		return this.orgNo;
	}

	/**
	 * @param 机构号
	 */
	public void setOrgNo(String orgNo) {
		this.orgNo = orgNo;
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
	 * @return 排队号
	 */
	public String getLiveupNo() {
		return this.liveupNo;
	}

	/**
	 * @param 排队号
	 */
	public void setLiveupNo(String liveupNo) {
		this.liveupNo = liveupNo;
	}

	/**
	 * @return 队列号校验码
	 */
	public String getQueuenmCheckc() {
		return this.queuenmCheckc;
	}

	/**
	 * @param 队列号校验码
	 */
	public void setQueuenmCheckc(String queuenmCheckc) {
		this.queuenmCheckc = queuenmCheckc;
	}

	/**
	 * @return 取号日期yyyyMMdd
	 */
	public String getTakenmDate() {
		return this.takenmDate;
	}

	/**
	 * @param 取号日期yyyyMMdd
	 */
	public void setTakenmDate(String takenmDate) {
		this.takenmDate = takenmDate;
	}

	/**
	 * @return 取号时间HHmmss
	 */
	public String getTakenmTime() {
		return this.takenmTime;
	}

	/**
	 * @param 取号时间HHmmss
	 */
	public void setTakenmTime(String takenmTime) {
		this.takenmTime = takenmTime;
	}

	/**
	 * @return 排队状态 0-取号中 1-等候中 2-正在办理业务 3-业务已办理
	 */
	public String getLiveupStatus() {
		return this.liveupStatus;
	}

	/**
	 * @param 排队状态 0-取号中 1-等候中 2-正在办理业务 3-业务已办理
	 */
	public void setLiveupStatus(String liveupStatus) {
		this.liveupStatus = liveupStatus;
	}

	/**
	 * @return 业务ID BS7391-个人业务;BS7392-对公业务
	 */
	public String getServiceId() {
		return this.serviceId;
	}

	/**
	 * @param 业务ID BS7391-个人业务;BS7392-对公业务
	 */
	public void setServiceId(String serviceId) {
		this.serviceId = serviceId;
	}

	/**
	 * @return 业务名称
	 */
	public String getServiceName() {
		return this.serviceName;
	}

	/**
	 * @param 业务名称
	 */
	public void setServiceName(String serviceName) {
		this.serviceName = serviceName;
	}

	/**
	 * @return 可办理窗口
	 */
	public String getCanHandleWindow() {
		return this.canHandleWindow;
	}

	/**
	 * @param 可办理窗口
	 */
	public void setCanHandleWindow(String canHandleWindow) {
		this.canHandleWindow = canHandleWindow;
	}

	/**
	 * @return 当前办理窗口
	 */
	public String getCurHandleWindow() {
		return this.curHandleWindow;
	}

	/**
	 * @param 当前办理窗口
	 */
	public void setCurHandleWindow(String curHandleWindow) {
		this.curHandleWindow = curHandleWindow;
	}

	/**
	 * @return 等待人数
	 */
	public String getWaitNemop() {
		return this.waitNemop;
	}

	/**
	 * @param 等待人数
	 */
	public void setWaitNemop(String waitNemop) {
		this.waitNemop = waitNemop;
	}

	/**
	 * @return 网点总等待人数
	 */
	public String getOutletsTotalWaitNemop() {
		return this.outletsTotalWaitNemop;
	}

	/**
	 * @param 网点总等待人数
	 */
	public void setOutletsTotalWaitNemop(String outletsTotalWaitNemop) {
		this.outletsTotalWaitNemop = outletsTotalWaitNemop;
	}

	/**
	 * @return 预约换号标识 0或空-不是 1-是
	 */
	public String getSubsChagenoIdent() {
		return this.subsChagenoIdent;
	}

	/**
	 * @param 预约换号标识 0或空-不是 1-是
	 */
	public void setSubsChagenoIdent(String subsChagenoIdent) {
		this.subsChagenoIdent = subsChagenoIdent;
	}

	/**
	 * @return 预约号
	 */
	public String getSubsNo() {
		return this.subsNo;
	}

	/**
	 * @param 预约号
	 */
	public void setSubsNo(String subsNo) {
		this.subsNo = subsNo;
	}

	/**
	 * @return 设备编号
	 */
	public String getDeviceNum() {
		return this.deviceNum;
	}

	/**
	 * @param 设备编号
	 */
	public void setDeviceNum(String deviceNum) {
		this.deviceNum = deviceNum;
	}

	/**
	 * @return 客户姓名
	 */
	public String getReserve1() {
		return this.reserve1;
	}

	/**
	 * @param 客户姓名
	 */
	public void setReserve1(String reserve1) {
		this.reserve1 = reserve1;
	}

	/**
	 * @return 身份证号
	 */
	public String getReserve2() {
		return this.reserve2;
	}

	/**
	 * @param 身份证号
	 */
	public void setReserve2(String reserve2) {
		this.reserve2 = reserve2;
	}

	/**
	 * @return 取号渠道 0-客户取号 1-客户经理取号 2-客户预约转号
	 */
	public String getReserve3() {
		return this.reserve3;
	}

	/**
	 * @param 取号渠道 0-客户取号 1-客户经理取号 2-客户预约转号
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
