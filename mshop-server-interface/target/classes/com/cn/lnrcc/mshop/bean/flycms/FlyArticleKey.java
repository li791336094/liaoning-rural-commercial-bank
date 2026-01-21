package com.cn.lnrcc.mshop.bean.flycms;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * @数据层--文章表--主键实体
 * @author 包洪利
 * @date 2022-09-30 16:50:52
 */
public class FlyArticleKey implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 文章ID */
    private BigDecimal id = null;

    /** 短域名 */
    private String shortUrl = null;

	/**
	 * @return 文章ID
	 */
	public BigDecimal getId() {
		return this.id;
	}

	/**
	 * @param 文章ID
	 */
	public void setId(BigDecimal id) {
		this.id = id;
	}

	/**
	 * @return 短域名
	 */
	public String getShortUrl() {
		return this.shortUrl;
	}

	/**
	 * @param 短域名
	 */
	public void setShortUrl(String shortUrl) {
		this.shortUrl = shortUrl;
	}

}
