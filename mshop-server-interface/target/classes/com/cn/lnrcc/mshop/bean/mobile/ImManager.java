package com.cn.lnrcc.mshop.bean.mobile;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

/**
 * @数据层--客户经理表
 * @author 包洪利
 * @date 2022-07-29 10:49:49
 */
public class ImManager implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 客户经理编号 */
    private BigDecimal managerId = null;

    /** 姓名 */
    private String name = null;

    /** 工号 */
    private String empNo = null;

    /** 手机号 */
    private String mobile = null;

    /** 所在地省份编号 */
    private String provinceId = null;

    /** 所在地城市编号 */
    private String cityId = null;

    /** 所在地地区编号 */
    private String reginalId = null;

    /** 所属网点编号 */
    private BigDecimal networkId = null;

    /** 职务 00：网点行长 01：理财经理 02：柜员 03：大堂经理 04：个贷客户经理 05：营业主管 */
    private String title = null;

    /** 邮箱 */
    private String email = null;

    /** 座机号 */
    private String tel = null;

    /** 微信号 */
    private String wechatNo = null;

    /** 头像图片链接 */
    private String avatarUrl = null;

    /** 登录名 */
    private String loginName = null;

    /** 登录密码 */
    private String loginPwd = null;

    /** 备注 */
    private String remark = null;

    /** 海报地址 */
    private String posterUrl = null;

    /** 账号有效开始时间 */
    private Date validStartTime = null;

    /** 账号有效结束时间 */
    private Date validEndTime = null;

    /** 客户经理状态 0-禁用 1-启用 */
    private String status = null;

    /** 微店标识 0-无 1-有 */
    private String shop = null;

    /** 创建时间 */
    private Date gmtCreate = null;

    /** 更新时间 */
    private Date gmtModified = null;

	/**
	 * @return 客户经理编号
	 */
	public BigDecimal getManagerId() {
		return this.managerId;
	}

	/**
	 * @param 客户经理编号
	 */
	public void setManagerId(BigDecimal managerId) {
		this.managerId = managerId;
	}

	/**
	 * @return 姓名
	 */
	public String getName() {
		return this.name;
	}

	/**
	 * @param 姓名
	 */
	public void setName(String name) {
		this.name = name;
	}

	/**
	 * @return 工号
	 */
	public String getEmpNo() {
		return this.empNo;
	}

	/**
	 * @param 工号
	 */
	public void setEmpNo(String empNo) {
		this.empNo = empNo;
	}

	/**
	 * @return 手机号
	 */
	public String getMobile() {
		return this.mobile;
	}

	/**
	 * @param 手机号
	 */
	public void setMobile(String mobile) {
		this.mobile = mobile;
	}

	/**
	 * @return 所在地省份编号
	 */
	public String getProvinceId() {
		return this.provinceId;
	}

	/**
	 * @param 所在地省份编号
	 */
	public void setProvinceId(String provinceId) {
		this.provinceId = provinceId;
	}

	/**
	 * @return 所在地城市编号
	 */
	public String getCityId() {
		return this.cityId;
	}

	/**
	 * @param 所在地城市编号
	 */
	public void setCityId(String cityId) {
		this.cityId = cityId;
	}

	/**
	 * @return 所在地地区编号
	 */
	public String getReginalId() {
		return this.reginalId;
	}

	/**
	 * @param 所在地地区编号
	 */
	public void setReginalId(String reginalId) {
		this.reginalId = reginalId;
	}

	/**
	 * @return 所属网点编号
	 */
	public BigDecimal getNetworkId() {
		return this.networkId;
	}

	/**
	 * @param 所属网点编号
	 */
	public void setNetworkId(BigDecimal networkId) {
		this.networkId = networkId;
	}

	/**
	 * @return 职务 00：网点行长 01：理财经理 02：柜员 03：大堂经理 04：个贷客户经理 05：营业主管
	 */
	public String getTitle() {
		return this.title;
	}

	/**
	 * @param 职务 00：网点行长 01：理财经理 02：柜员 03：大堂经理 04：个贷客户经理 05：营业主管
	 */
	public void setTitle(String title) {
		this.title = title;
	}

	/**
	 * @return 邮箱
	 */
	public String getEmail() {
		return this.email;
	}

	/**
	 * @param 邮箱
	 */
	public void setEmail(String email) {
		this.email = email;
	}

	/**
	 * @return 座机号
	 */
	public String getTel() {
		return this.tel;
	}

	/**
	 * @param 座机号
	 */
	public void setTel(String tel) {
		this.tel = tel;
	}

	/**
	 * @return 微信号
	 */
	public String getWechatNo() {
		return this.wechatNo;
	}

	/**
	 * @param 微信号
	 */
	public void setWechatNo(String wechatNo) {
		this.wechatNo = wechatNo;
	}

	/**
	 * @return 头像图片链接
	 */
	public String getAvatarUrl() {
		return this.avatarUrl;
	}

	/**
	 * @param 头像图片链接
	 */
	public void setAvatarUrl(String avatarUrl) {
		this.avatarUrl = avatarUrl;
	}

	/**
	 * @return 登录名
	 */
	public String getLoginName() {
		return this.loginName;
	}

	/**
	 * @param 登录名
	 */
	public void setLoginName(String loginName) {
		this.loginName = loginName;
	}

	/**
	 * @return 登录密码
	 */
	public String getLoginPwd() {
		return this.loginPwd;
	}

	/**
	 * @param 登录密码
	 */
	public void setLoginPwd(String loginPwd) {
		this.loginPwd = loginPwd;
	}

	/**
	 * @return 备注
	 */
	public String getRemark() {
		return this.remark;
	}

	/**
	 * @param 备注
	 */
	public void setRemark(String remark) {
		this.remark = remark;
	}

	/**
	 * @return 海报地址
	 */
	public String getPosterUrl() {
		return this.posterUrl;
	}

	/**
	 * @param 海报地址
	 */
	public void setPosterUrl(String posterUrl) {
		this.posterUrl = posterUrl;
	}

	/**
	 * @return 账号有效开始时间
	 */
	public Date getValidStartTime() {
		return this.validStartTime;
	}

	/**
	 * @param 账号有效开始时间
	 */
	public void setValidStartTime(Date validStartTime) {
		this.validStartTime = validStartTime;
	}

	/**
	 * @return 账号有效结束时间
	 */
	public Date getValidEndTime() {
		return this.validEndTime;
	}

	/**
	 * @param 账号有效结束时间
	 */
	public void setValidEndTime(Date validEndTime) {
		this.validEndTime = validEndTime;
	}

	/**
	 * @return 客户经理状态 0-禁用 1-启用
	 */
	public String getStatus() {
		return this.status;
	}

	/**
	 * @param 客户经理状态 0-禁用 1-启用
	 */
	public void setStatus(String status) {
		this.status = status;
	}

	/**
	 * @return 微店标识 0-无 1-有
	 */
	public String getShop() {
		return this.shop;
	}

	/**
	 * @param 微店标识 0-无 1-有
	 */
	public void setShop(String shop) {
		this.shop = shop;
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

}
