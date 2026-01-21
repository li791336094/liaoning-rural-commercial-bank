package com.cn.lnrcc.mshop.bean.mobile;

import java.io.Serializable;

/**
 * @数据层--数字转型数据统计表
 * @author 包洪利
 * @date 2023-02-24 09:23:09
 */
public class TblNumTransfDataTotal implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 统计ID */
    private String totalId = null;

    /** 微信APPID */
    private String wechatAppId = null;

    /** 统计日期-yyyyMMdd */
    private String totalDate = null;

    /** 统计分类 1001-营销任务线索、1002-存款产品、1003贷款产品 */
    private String totalClassify = null;

    /** 来源渠道 */
    private String originChannel = null;

    /** 法人机构 为空-省社 */
    private String artifOrg = null;

    /** 网点机构 为空-省社 */
    private String outletsOrg = null;

    /** 客户经理ID 为空-省社 */
    private String custMngId = null;

    /** 类型ID */
    private String typeId = null;

    /** 类型名称 */
    private String typeName = null;

    /** 日统计数1 */
    private String dayTotalCount1 = null;

    /** 日统计数2 */
    private String dayTotalCount2 = null;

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
	 * @return 统计分类 1001-营销任务线索、1002-存款产品、1003贷款产品
	 */
	public String getTotalClassify() {
		return this.totalClassify;
	}

	/**
	 * @param 统计分类 1001-营销任务线索、1002-存款产品、1003贷款产品
	 */
	public void setTotalClassify(String totalClassify) {
		this.totalClassify = totalClassify;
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
	 * @return 类型ID
	 */
	public String getTypeId() {
		return this.typeId;
	}

	/**
	 * @param 类型ID
	 */
	public void setTypeId(String typeId) {
		this.typeId = typeId;
	}

	/**
	 * @return 类型名称
	 */
	public String getTypeName() {
		return this.typeName;
	}

	/**
	 * @param 类型名称
	 */
	public void setTypeName(String typeName) {
		this.typeName = typeName;
	}

	/**
	 * @return 日统计数1
	 */
	public String getDayTotalCount1() {
		return this.dayTotalCount1;
	}

	/**
	 * @param 日统计数1
	 */
	public void setDayTotalCount1(String dayTotalCount1) {
		this.dayTotalCount1 = dayTotalCount1;
	}

	/**
	 * @return 日统计数2
	 */
	public String getDayTotalCount2() {
		return this.dayTotalCount2;
	}

	/**
	 * @param 日统计数2
	 */
	public void setDayTotalCount2(String dayTotalCount2) {
		this.dayTotalCount2 = dayTotalCount2;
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
