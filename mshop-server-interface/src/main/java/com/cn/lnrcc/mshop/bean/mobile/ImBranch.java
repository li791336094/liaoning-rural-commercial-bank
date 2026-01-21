package com.cn.lnrcc.mshop.bean.mobile;

import java.io.Serializable;
import java.util.Date;
import java.math.BigDecimal;

/**
 * @数据层--机构表
 * @author 包洪利
 * @date 2022-06-22 20:07:28
 */
public class ImBranch implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 机构id */
    private String brhId = null;

    /** 法人代码 */
    private String brhFarendma = null;

    /** 法人名称 */
    private String brhFrenminc = null;

    /** 机构名称 */
    private String brhName = null;

    /** 机构级别 */
    private String brhLevel = null;

    /** 父机构id */
    private String brhParentid = null;

    /** 机构区域id */
    private String brhRegionid = null;

    /** 机构描述 */
    private String brhDesc = null;

    /** 部门地址 */
    private String brhAddress = null;

    /** 分行 */
    private String brhDealbranch = null;

    /** 机构状态(0=停用，1=启用) */
    private String brhStt = null;

    /** 联系人 */
    private String brhPerson = null;

    /** 联系电话 */
    private String brhPhone = null;

    /** 机构分支 */
    private String brhLiquidatebranch = null;

    /** 机构简称 */
    private String brhShortname = null;

    /** 机构商户 */
    private String brhMerchant = null;

    /** 创建时间 */
    private Date brhCreatetime = null;

    /** 更新时间 */
    private Date brhUpdatetime = null;

    /** 排序字段 */
    private BigDecimal brhOrdernumber = null;

    /** 父机构名字 */
    private String brhParentname = null;

    /** 程序使用机构编号：一级编号 ：10，二级：100101，100102等 */
    private String gmtBranchCode = null;

	/**
	 * @return 机构id
	 */
	public String getBrhId() {
		return this.brhId;
	}

	/**
	 * @param 机构id
	 */
	public void setBrhId(String brhId) {
		this.brhId = brhId;
	}

	/**
	 * @return 法人代码
	 */
	public String getBrhFarendma() {
		return this.brhFarendma;
	}

	/**
	 * @param 法人代码
	 */
	public void setBrhFarendma(String brhFarendma) {
		this.brhFarendma = brhFarendma;
	}

	/**
	 * @return 法人名称
	 */
	public String getBrhFrenminc() {
		return this.brhFrenminc;
	}

	/**
	 * @param 法人名称
	 */
	public void setBrhFrenminc(String brhFrenminc) {
		this.brhFrenminc = brhFrenminc;
	}

	/**
	 * @return 机构名称
	 */
	public String getBrhName() {
		return this.brhName;
	}

	/**
	 * @param 机构名称
	 */
	public void setBrhName(String brhName) {
		this.brhName = brhName;
	}

	/**
	 * @return 机构级别
	 */
	public String getBrhLevel() {
		return this.brhLevel;
	}

	/**
	 * @param 机构级别
	 */
	public void setBrhLevel(String brhLevel) {
		this.brhLevel = brhLevel;
	}

	/**
	 * @return 父机构id
	 */
	public String getBrhParentid() {
		return this.brhParentid;
	}

	/**
	 * @param 父机构id
	 */
	public void setBrhParentid(String brhParentid) {
		this.brhParentid = brhParentid;
	}

	/**
	 * @return 机构区域id
	 */
	public String getBrhRegionid() {
		return this.brhRegionid;
	}

	/**
	 * @param 机构区域id
	 */
	public void setBrhRegionid(String brhRegionid) {
		this.brhRegionid = brhRegionid;
	}

	/**
	 * @return 机构描述
	 */
	public String getBrhDesc() {
		return this.brhDesc;
	}

	/**
	 * @param 机构描述
	 */
	public void setBrhDesc(String brhDesc) {
		this.brhDesc = brhDesc;
	}

	/**
	 * @return 部门地址
	 */
	public String getBrhAddress() {
		return this.brhAddress;
	}

	/**
	 * @param 部门地址
	 */
	public void setBrhAddress(String brhAddress) {
		this.brhAddress = brhAddress;
	}

	/**
	 * @return 分行
	 */
	public String getBrhDealbranch() {
		return this.brhDealbranch;
	}

	/**
	 * @param 分行
	 */
	public void setBrhDealbranch(String brhDealbranch) {
		this.brhDealbranch = brhDealbranch;
	}

	/**
	 * @return 机构状态(0=停用，1=启用)
	 */
	public String getBrhStt() {
		return this.brhStt;
	}

	/**
	 * @param 机构状态(0=停用，1=启用)
	 */
	public void setBrhStt(String brhStt) {
		this.brhStt = brhStt;
	}

	/**
	 * @return 联系人
	 */
	public String getBrhPerson() {
		return this.brhPerson;
	}

	/**
	 * @param 联系人
	 */
	public void setBrhPerson(String brhPerson) {
		this.brhPerson = brhPerson;
	}

	/**
	 * @return 联系电话
	 */
	public String getBrhPhone() {
		return this.brhPhone;
	}

	/**
	 * @param 联系电话
	 */
	public void setBrhPhone(String brhPhone) {
		this.brhPhone = brhPhone;
	}

	/**
	 * @return 机构分支
	 */
	public String getBrhLiquidatebranch() {
		return this.brhLiquidatebranch;
	}

	/**
	 * @param 机构分支
	 */
	public void setBrhLiquidatebranch(String brhLiquidatebranch) {
		this.brhLiquidatebranch = brhLiquidatebranch;
	}

	/**
	 * @return 机构简称
	 */
	public String getBrhShortname() {
		return this.brhShortname;
	}

	/**
	 * @param 机构简称
	 */
	public void setBrhShortname(String brhShortname) {
		this.brhShortname = brhShortname;
	}

	/**
	 * @return 机构商户
	 */
	public String getBrhMerchant() {
		return this.brhMerchant;
	}

	/**
	 * @param 机构商户
	 */
	public void setBrhMerchant(String brhMerchant) {
		this.brhMerchant = brhMerchant;
	}

	/**
	 * @return 创建时间
	 */
	public Date getBrhCreatetime() {
		return this.brhCreatetime;
	}

	/**
	 * @param 创建时间
	 */
	public void setBrhCreatetime(Date brhCreatetime) {
		this.brhCreatetime = brhCreatetime;
	}

	/**
	 * @return 更新时间
	 */
	public Date getBrhUpdatetime() {
		return this.brhUpdatetime;
	}

	/**
	 * @param 更新时间
	 */
	public void setBrhUpdatetime(Date brhUpdatetime) {
		this.brhUpdatetime = brhUpdatetime;
	}

	/**
	 * @return 排序字段
	 */
	public BigDecimal getBrhOrdernumber() {
		return this.brhOrdernumber;
	}

	/**
	 * @param 排序字段
	 */
	public void setBrhOrdernumber(BigDecimal brhOrdernumber) {
		this.brhOrdernumber = brhOrdernumber;
	}

	/**
	 * @return 父机构名字
	 */
	public String getBrhParentname() {
		return this.brhParentname;
	}

	/**
	 * @param 父机构名字
	 */
	public void setBrhParentname(String brhParentname) {
		this.brhParentname = brhParentname;
	}

	/**
	 * @return 程序使用机构编号：一级编号 ：10，二级：100101，100102等
	 */
	public String getGmtBranchCode() {
		return this.gmtBranchCode;
	}

	/**
	 * @param 程序使用机构编号：一级编号 ：10，二级：100101，100102等
	 */
	public void setGmtBranchCode(String gmtBranchCode) {
		this.gmtBranchCode = gmtBranchCode;
	}

}
