package com.cn.lnrcc.mshop.bean.flycms;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * @数据层--文章栏目表
 * @author 包洪利
 * @date 2022-09-30 16:50:53
 */
public class FlyArticleCategory implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 栏目ID */
    private BigDecimal id = null;

    /** 上级类目ID，顶级栏目为0 */
    private BigDecimal fatherId = null;

    /** 栏目名称 */
    private String name = null;

    /** key */
    private String keywords = null;

    /** 描述 */
    private String description = null;

    /** 变量 */
    private BigDecimal recomment = null;

    /** 状态，0禁用，1启用 */
    private BigDecimal status = null;

    /** 排序，越大越靠前 */
    private BigDecimal sort = null;

	/**
	 * @return 栏目ID
	 */
	public BigDecimal getId() {
		return this.id;
	}

	/**
	 * @param 栏目ID
	 */
	public void setId(BigDecimal id) {
		this.id = id;
	}

	/**
	 * @return 上级类目ID，顶级栏目为0
	 */
	public BigDecimal getFatherId() {
		return this.fatherId;
	}

	/**
	 * @param 上级类目ID，顶级栏目为0
	 */
	public void setFatherId(BigDecimal fatherId) {
		this.fatherId = fatherId;
	}

	/**
	 * @return 栏目名称
	 */
	public String getName() {
		return this.name;
	}

	/**
	 * @param 栏目名称
	 */
	public void setName(String name) {
		this.name = name;
	}

	/**
	 * @return key
	 */
	public String getKeywords() {
		return this.keywords;
	}

	/**
	 * @param key
	 */
	public void setKeywords(String keywords) {
		this.keywords = keywords;
	}

	/**
	 * @return 描述
	 */
	public String getDescription() {
		return this.description;
	}

	/**
	 * @param 描述
	 */
	public void setDescription(String description) {
		this.description = description;
	}

	/**
	 * @return 变量
	 */
	public BigDecimal getRecomment() {
		return this.recomment;
	}

	/**
	 * @param 变量
	 */
	public void setRecomment(BigDecimal recomment) {
		this.recomment = recomment;
	}

	/**
	 * @return 状态，0禁用，1启用
	 */
	public BigDecimal getStatus() {
		return this.status;
	}

	/**
	 * @param 状态，0禁用，1启用
	 */
	public void setStatus(BigDecimal status) {
		this.status = status;
	}

	/**
	 * @return 排序，越大越靠前
	 */
	public BigDecimal getSort() {
		return this.sort;
	}

	/**
	 * @param 排序，越大越靠前
	 */
	public void setSort(BigDecimal sort) {
		this.sort = sort;
	}

}
