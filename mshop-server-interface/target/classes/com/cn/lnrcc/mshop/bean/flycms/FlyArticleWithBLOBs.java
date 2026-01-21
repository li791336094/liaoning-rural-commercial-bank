package com.cn.lnrcc.mshop.bean.flycms;

import java.io.Serializable;

/**
 * @数据层--文章表--数据块实体
 * @author 包洪利
 * @date 2022-09-30 16:50:52
 */
public class FlyArticleWithBLOBs extends FlyArticle implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 文章内容 */
    private String content = null;

    /** 审核人id */
    private String reviewUserId = null;

	/**
	 * @return 文章内容
	 */
	public String getContent() {
		return this.content;
	}

	/**
	 * @param 文章内容
	 */
	public void setContent(String content) {
		this.content = content;
	}

	/**
	 * @return 审核人id
	 */
	public String getReviewUserId() {
		return this.reviewUserId;
	}

	/**
	 * @param 审核人id
	 */
	public void setReviewUserId(String reviewUserId) {
		this.reviewUserId = reviewUserId;
	}

}
