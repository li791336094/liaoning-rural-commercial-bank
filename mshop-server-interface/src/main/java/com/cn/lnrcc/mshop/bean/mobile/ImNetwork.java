package com.cn.lnrcc.mshop.bean.mobile;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

/**
 * @数据层--网点表
 * @author 包洪利
 * @date 2022-06-22 20:07:33
 */
public class ImNetwork implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 网点编号 */
    private BigDecimal networkId = null;

    /** 网点名称 */
    private String name = null;

    /** 所属支行编号 */
    private String branchId = null;

    /** 所属省份编号 */
    private String provinceId = null;

    /** 所属城市编号 */
    private String cityId = null;

    /** 所属区编号 */
    private String reginalId = null;

    /** 网点详细地址 */
    private String address = null;

    /** 网点地址经度 */
    private String longitude = null;

    /** 网点地址纬度 */
    private String latitude = null;

    /** 联系电话 */
    private String tel = null;

    /** 开始营业时间 格式：HH:mm */
    private String openingTime = null;

    /** 结束营业时间 格式：HH:mm */
    private String closingTime = null;

    /** 网点状态 枚举：0：禁用，1：启用 */
    private String status = null;

    /** 创建时间 */
    private Date gmtCreate = null;

    /** 更新时间 */
    private Date gmtModified = null;

    /** 网点地址 */
    private String point = null;

	/**
	 * @return 网点编号
	 */
	public BigDecimal getNetworkId() {
		return this.networkId;
	}

	/**
	 * @param 网点编号
	 */
	public void setNetworkId(BigDecimal networkId) {
		this.networkId = networkId;
	}

	/**
	 * @return 网点名称
	 */
	public String getName() {
		return this.name;
	}

	/**
	 * @param 网点名称
	 */
	public void setName(String name) {
		this.name = name;
	}

	/**
	 * @return 所属支行编号
	 */
	public String getBranchId() {
		return this.branchId;
	}

	/**
	 * @param 所属支行编号
	 */
	public void setBranchId(String branchId) {
		this.branchId = branchId;
	}

	/**
	 * @return 所属省份编号
	 */
	public String getProvinceId() {
		return this.provinceId;
	}

	/**
	 * @param 所属省份编号
	 */
	public void setProvinceId(String provinceId) {
		this.provinceId = provinceId;
	}

	/**
	 * @return 所属城市编号
	 */
	public String getCityId() {
		return this.cityId;
	}

	/**
	 * @param 所属城市编号
	 */
	public void setCityId(String cityId) {
		this.cityId = cityId;
	}

	/**
	 * @return 所属区编号
	 */
	public String getReginalId() {
		return this.reginalId;
	}

	/**
	 * @param 所属区编号
	 */
	public void setReginalId(String reginalId) {
		this.reginalId = reginalId;
	}

	/**
	 * @return 网点详细地址
	 */
	public String getAddress() {
		return this.address;
	}

	/**
	 * @param 网点详细地址
	 */
	public void setAddress(String address) {
		this.address = address;
	}

	/**
	 * @return 网点地址经度
	 */
	public String getLongitude() {
		return this.longitude;
	}

	/**
	 * @param 网点地址经度
	 */
	public void setLongitude(String longitude) {
		this.longitude = longitude;
	}

	/**
	 * @return 网点地址纬度
	 */
	public String getLatitude() {
		return this.latitude;
	}

	/**
	 * @param 网点地址纬度
	 */
	public void setLatitude(String latitude) {
		this.latitude = latitude;
	}

	/**
	 * @return 联系电话
	 */
	public String getTel() {
		return this.tel;
	}

	/**
	 * @param 联系电话
	 */
	public void setTel(String tel) {
		this.tel = tel;
	}

	/**
	 * @return 开始营业时间 格式：HH:mm
	 */
	public String getOpeningTime() {
		return this.openingTime;
	}

	/**
	 * @param 开始营业时间 格式：HH:mm
	 */
	public void setOpeningTime(String openingTime) {
		this.openingTime = openingTime;
	}

	/**
	 * @return 结束营业时间 格式：HH:mm
	 */
	public String getClosingTime() {
		return this.closingTime;
	}

	/**
	 * @param 结束营业时间 格式：HH:mm
	 */
	public void setClosingTime(String closingTime) {
		this.closingTime = closingTime;
	}

	/**
	 * @return 网点状态 枚举：0：禁用，1：启用
	 */
	public String getStatus() {
		return this.status;
	}

	/**
	 * @param 网点状态 枚举：0：禁用，1：启用
	 */
	public void setStatus(String status) {
		this.status = status;
	}

	/**
	 * @return 创建时间
	 */
	public Date getGmtCreate() {
		return this.gmtCreate;
	}

	/**
	 * @param 创建时间
	 */
	public void setGmtCreate(Date gmtCreate) {
		this.gmtCreate = gmtCreate;
	}

	/**
	 * @return 更新时间
	 */
	public Date getGmtModified() {
		return this.gmtModified;
	}

	/**
	 * @param 更新时间
	 */
	public void setGmtModified(Date gmtModified) {
		this.gmtModified = gmtModified;
	}

	/**
	 * @return 网点地址
	 */
	public String getPoint() {
		return this.point;
	}

	/**
	 * @param 网点地址
	 */
	public void setPoint(String point) {
		this.point = point;
	}

}
