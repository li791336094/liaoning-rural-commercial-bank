package com.cn.lnrcc.mshop.bean.mobile;

import java.io.Serializable;

/**
 * @数据层--营销微信推送统计表
 * @author 包洪利
 * @date 2022-08-30 17:59:07
 */
public class TblMarketWechatPushTotal implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 统计ID */
    private String totalId = null;

    /** 微信APPID */
    private String wechatAppId = null;

    /** 统计日期-yyyyMMdd */
    private String totalDate = null;

    /** 营销状态 0-已发送 1-触达客户经理 2-客户经理已处理 */
    private String marketStatus = null;

    /** 法人机构 为空-省社 */
    private String artifOrg = null;

    /** 网点机构 为空-省社 */
    private String outletsOrg = null;

    /** 营销人员 */
    private String marketStaff = null;

    /** 业务类型 1001-叫号营销 */
    private String serviceType = null;

    /** 营销数 */
    private String marketCount = null;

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
	 * @return 营销状态 0-已发送 1-触达客户经理 2-客户经理已处理
	 */
	public String getMarketStatus() {
		return this.marketStatus;
	}

	/**
	 * @param 营销状态 0-已发送 1-触达客户经理 2-客户经理已处理
	 */
	public void setMarketStatus(String marketStatus) {
		this.marketStatus = marketStatus;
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
	 * @return 营销人员
	 */
	public String getMarketStaff() {
		return this.marketStaff;
	}

	/**
	 * @param 营销人员
	 */
	public void setMarketStaff(String marketStaff) {
		this.marketStaff = marketStaff;
	}

	/**
	 * @return 业务类型 1001-叫号营销
	 */
	public String getServiceType() {
		return this.serviceType;
	}

	/**
	 * @param 业务类型 1001-叫号营销
	 */
	public void setServiceType(String serviceType) {
		this.serviceType = serviceType;
	}

	/**
	 * @return 营销数
	 */
	public String getMarketCount() {
		return this.marketCount;
	}

	/**
	 * @param 营销数
	 */
	public void setMarketCount(String marketCount) {
		this.marketCount = marketCount;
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
