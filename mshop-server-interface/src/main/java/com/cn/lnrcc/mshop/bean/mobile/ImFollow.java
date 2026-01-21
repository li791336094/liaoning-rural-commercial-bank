package com.cn.lnrcc.mshop.bean.mobile;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

/**
 * @数据层--客户关注客户经理表
 * @author 包洪利
 * @date 2022-09-19 14:04:11
 */
public class ImFollow implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 待办事项编号 */
    private BigDecimal followId = null;

    /** 用户编号 */
    private String userId = null;

    /** 客户经理编号 */
    private BigDecimal managerId = null;

    /** 创建时间 */
    private Date gmtCreate = null;

    /** 更新时间 */
    private Date gmtModified = null;

    /** 关注日期 */
    private String followDate = null;

    /** 关注时间 */
    private String followTime = null;

	/**
	 * @return 待办事项编号
	 */
	public BigDecimal getFollowId() {
		return this.followId;
	}

	/**
	 * @param 待办事项编号
	 */
	public void setFollowId(BigDecimal followId) {
		this.followId = followId;
	}

	/**
	 * @return 用户编号
	 */
	public String getUserId() {
		return this.userId;
	}

	/**
	 * @param 用户编号
	 */
	public void setUserId(String userId) {
		this.userId = userId;
	}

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
	 * @return 关注日期
	 */
	public String getFollowDate() {
		return this.followDate;
	}

	/**
	 * @param 关注日期
	 */
	public void setFollowDate(String followDate) {
		this.followDate = followDate;
	}

	/**
	 * @return 关注时间
	 */
	public String getFollowTime() {
		return this.followTime;
	}

	/**
	 * @param 关注时间
	 */
	public void setFollowTime(String followTime) {
		this.followTime = followTime;
	}

}
