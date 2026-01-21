package com.cn.lnrcc.mshop.bean.mobile;

import java.io.Serializable;

/**
 * @数据层--用户时效数据统计表
 * @author 包洪利
 * @date 2022-08-15 10:01:07
 */
public class TblUserPeroftmDataTotal implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 统计ID */
    private String totalId = null;

    /** 微信APPID */
    private String wechatAppId = null;

    /** 统计日期-yyyyMMdd */
    private String totalDate = null;

    /** 用户类型 0-游客、1-用户、2-签约客户 */
    private String userType = null;

    /** 来源渠道 */
    private String originChannel = null;

    /** 法人机构 为空-省社 */
    private String artifOrg = null;

    /** 网点机构 为空-省社 */
    private String outletsOrg = null;

    /** 客户经理ID 为空-省社 */
    private String custMngId = null;

    /** 业务类型 1001-资讯 */
    private String serviceType = null;

    /** 访问数 */
    private String visitCount = null;

    /** 总时长 单位：秒，最小1秒 */
    private String totalTimeLen = null;

    /** 平均时长 单位：秒，最小1秒 */
    private String avgTimeLen = null;

    /** 最大时长 单位：秒，最小1秒 */
    private String maxTimeLen = null;

    /** 预留1 */
    private String reserve1 = null;

    /** 预留2 */
    private String reserve2 = null;

    /** 预留3 */
    private String reserve3 = null;

	/**
	 * @return 统计ID
	 */
	public String getTotalId() {
		return this.totalId;
	}

	/**
	 * @param 统计ID
	 */
	public void setTotalId(String totalId) {
		this.totalId = totalId;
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
	 * @return 统计日期-yyyyMMdd
	 */
	public String getTotalDate() {
		return this.totalDate;
	}

	/**
	 * @param 统计日期-yyyyMMdd
	 */
	public void setTotalDate(String totalDate) {
		this.totalDate = totalDate;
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
	 * @return 法人机构 为空-省社
	 */
	public String getArtifOrg() {
		return this.artifOrg;
	}

	/**
	 * @param 法人机构 为空-省社
	 */
	public void setArtifOrg(String artifOrg) {
		this.artifOrg = artifOrg;
	}

	/**
	 * @return 网点机构 为空-省社
	 */
	public String getOutletsOrg() {
		return this.outletsOrg;
	}

	/**
	 * @param 网点机构 为空-省社
	 */
	public void setOutletsOrg(String outletsOrg) {
		this.outletsOrg = outletsOrg;
	}

	/**
	 * @return 客户经理ID 为空-省社
	 */
	public String getCustMngId() {
		return this.custMngId;
	}

	/**
	 * @param 客户经理ID 为空-省社
	 */
	public void setCustMngId(String custMngId) {
		this.custMngId = custMngId;
	}

	/**
	 * @return 业务类型 1001-资讯
	 */
	public String getServiceType() {
		return this.serviceType;
	}

	/**
	 * @param 业务类型 1001-资讯
	 */
	public void setServiceType(String serviceType) {
		this.serviceType = serviceType;
	}

	/**
	 * @return 访问数
	 */
	public String getVisitCount() {
		return this.visitCount;
	}

	/**
	 * @param 访问数
	 */
	public void setVisitCount(String visitCount) {
		this.visitCount = visitCount;
	}

	/**
	 * @return 总时长 单位：秒，最小1秒
	 */
	public String getTotalTimeLen() {
		return this.totalTimeLen;
	}

	/**
	 * @param 总时长 单位：秒，最小1秒
	 */
	public void setTotalTimeLen(String totalTimeLen) {
		this.totalTimeLen = totalTimeLen;
	}

	/**
	 * @return 平均时长 单位：秒，最小1秒
	 */
	public String getAvgTimeLen() {
		return this.avgTimeLen;
	}

	/**
	 * @param 平均时长 单位：秒，最小1秒
	 */
	public void setAvgTimeLen(String avgTimeLen) {
		this.avgTimeLen = avgTimeLen;
	}

	/**
	 * @return 最大时长 单位：秒，最小1秒
	 */
	public String getMaxTimeLen() {
		return this.maxTimeLen;
	}

	/**
	 * @param 最大时长 单位：秒，最小1秒
	 */
	public void setMaxTimeLen(String maxTimeLen) {
		this.maxTimeLen = maxTimeLen;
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

}
