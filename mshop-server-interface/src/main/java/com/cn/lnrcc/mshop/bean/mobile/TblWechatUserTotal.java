package com.cn.lnrcc.mshop.bean.mobile;

import java.io.Serializable;

/**
 * @数据层--微信用户统计表
 * @author 包洪利
 * @date 2022-08-15 10:01:07
 */
public class TblWechatUserTotal implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 统计ID */
    private String totalId = null;

    /** 微信APPID */
    private String wechatAppId = null;

    /** 统计日期-yyyyMMdd */
    private String totalDate = null;

    /** 用户类型 0-游客、1-用户、2-签约客户 */
    private String userType = null;

    /** 法人机构 为空-省社 */
    private String artifOrg = null;

    /** 网点机构 为空-省社 */
    private String outletsOrg = null;

    /** 客户经理ID 为空-省社 */
    private String custMngId = null;

    /** 用户总数 */
    private String userTotalCount = null;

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
	 * @return 用户总数
	 */
	public String getUserTotalCount() {
		return this.userTotalCount;
	}

	/**
	 * @param 用户总数
	 */
	public void setUserTotalCount(String userTotalCount) {
		this.userTotalCount = userTotalCount;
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
