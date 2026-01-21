package com.cn.lnrcc.mshop.bean.flycms;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

/**
 * @数据层--文章栏目关系表
 * @author 包洪利
 * @date 2022-09-30 16:50:53
 */
public class FlyArticleColumn implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 主键 */
    private BigDecimal id = null;

    /** 专栏名称 */
    private String title = null;

    /** 标记颜色 */
    private String color = null;

    /** 状态，0-启用，1-禁用 */
    private BigDecimal status = null;

    /** 创建时间 */
    private Date createTime = null;

    /** 更新时间 */
    private Date updateTime = null;

    /** 机构编号 */
    private String branchId = null;

	/**
	 * @return 主键
	 */
	public BigDecimal getId() {
		return this.id;
	}

	/**
	 * @param 主键
	 */
	public void setId(BigDecimal id) {
		this.id = id;
	}

	/**
	 * @return 专栏名称
	 */
	public String getTitle() {
		return this.title;
	}

	/**
	 * @param 专栏名称
	 */
	public void setTitle(String title) {
		this.title = title;
	}

	/**
	 * @return 标记颜色
	 */
	public String getColor() {
		return this.color;
	}

	/**
	 * @param 标记颜色
	 */
	public void setColor(String color) {
		this.color = color;
	}

	/**
	 * @return 状态，0-启用，1-禁用
	 */
	public BigDecimal getStatus() {
		return this.status;
	}

	/**
	 * @param 状态，0-启用，1-禁用
	 */
	public void setStatus(BigDecimal status) {
		this.status = status;
	}

	/**
	 * @return 创建时间
	 */
	public Date getCreateTime() {
		return this.createTime;
	}

	/**
	 * @param 创建时间
	 */
	public void setCreateTime(Date createTime) {
		this.createTime = createTime;
	}

	/**
	 * @return 更新时间
	 */
	public Date getUpdateTime() {
		return this.updateTime;
	}

	/**
	 * @param 更新时间
	 */
	public void setUpdateTime(Date updateTime) {
		this.updateTime = updateTime;
	}

	/**
	 * @return 机构编号
	 */
	public String getBranchId() {
		return this.branchId;
	}

	/**
	 * @param 机构编号
	 */
	public void setBranchId(String branchId) {
		this.branchId = branchId;
	}

}
