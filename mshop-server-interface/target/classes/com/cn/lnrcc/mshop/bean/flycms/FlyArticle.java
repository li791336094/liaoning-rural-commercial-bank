package com.cn.lnrcc.mshop.bean.flycms;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

/**
 * @数据层--文章表
 * @author 包洪利
 * @date 2022-09-30 16:50:52
 */
public class FlyArticle extends FlyArticleKey implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 创建人用户id */
    private BigDecimal userId = null;

    /** 创建人真实姓名 */
    private String userName = null;

    /** 创建人用户类型 */
    private BigDecimal userType = null;

    /** 文章标题 */
    private String title = null;

    /** 关键词 */
    private String keywords = null;

    /** 描述 */
    private String description = null;

    /** 标题字体 0正常 1粗体,2斜体 */
    private BigDecimal style = null;

    /** 标题颜色 */
    private String color = null;

    /** 推荐设置，数字越大越靠前 */
    private BigDecimal recommend = null;

    /** 发布时间 */
    private Date createTime = null;

    /** 最后更新时间 */
    private Date updateTime = null;

    /** 状态 0未审核 1正常状态 2审核未通过 3删除 */
    private BigDecimal status = null;

    /** 来源/作者 */
    private String author = null;

    /** 所属专栏 */
    private String articleColumn = null;

    /** 关联标签 */
    private String articleLabel = null;

    /** 文章封面 */
    private String articleCover = null;

    /** 文章摘要 */
    private String articleOutline = null;

    /** 同步至企业文章库 0-是 1-否 */
    private BigDecimal syncEnterpriseArticle = null;

    /** 阅读文章自动打标签  0-是 1-否 */
    private BigDecimal autoTag = null;

    /** 浏览时间自动打标签（单位秒） */
    private BigDecimal browseTime = null;

    /** 客户标签 */
    private String customerLabel = null;

    /** 机构编号 */
    private String branchId = null;

    /** 审核意见 */
    private String suggestion = null;

    /** 审核人 */
    private String reviewUserName = null;

    /** 审核时间 */
    private Date reviewDate = null;

	/**
	 * @return 创建人用户id
	 */
	public BigDecimal getUserId() {
		return this.userId;
	}

	/**
	 * @param 创建人用户id
	 */
	public void setUserId(BigDecimal userId) {
		this.userId = userId;
	}

	/**
	 * @return 创建人真实姓名
	 */
	public String getUserName() {
		return this.userName;
	}

	/**
	 * @param 创建人真实姓名
	 */
	public void setUserName(String userName) {
		this.userName = userName;
	}

	/**
	 * @return 创建人用户类型
	 */
	public BigDecimal getUserType() {
		return this.userType;
	}

	/**
	 * @param 创建人用户类型
	 */
	public void setUserType(BigDecimal userType) {
		this.userType = userType;
	}

	/**
	 * @return 文章标题
	 */
	public String getTitle() {
		return this.title;
	}

	/**
	 * @param 文章标题
	 */
	public void setTitle(String title) {
		this.title = title;
	}

	/**
	 * @return 关键词
	 */
	public String getKeywords() {
		return this.keywords;
	}

	/**
	 * @param 关键词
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
	 * @return 标题字体 0正常 1粗体,2斜体
	 */
	public BigDecimal getStyle() {
		return this.style;
	}

	/**
	 * @param 标题字体 0正常 1粗体,2斜体
	 */
	public void setStyle(BigDecimal style) {
		this.style = style;
	}

	/**
	 * @return 标题颜色
	 */
	public String getColor() {
		return this.color;
	}

	/**
	 * @param 标题颜色
	 */
	public void setColor(String color) {
		this.color = color;
	}

	/**
	 * @return 推荐设置，数字越大越靠前
	 */
	public BigDecimal getRecommend() {
		return this.recommend;
	}

	/**
	 * @param 推荐设置，数字越大越靠前
	 */
	public void setRecommend(BigDecimal recommend) {
		this.recommend = recommend;
	}

	/**
	 * @return 发布时间
	 */
	public Date getCreateTime() {
		return this.createTime;
	}

	/**
	 * @param 发布时间
	 */
	public void setCreateTime(Date createTime) {
		this.createTime = createTime;
	}

	/**
	 * @return 最后更新时间
	 */
	public Date getUpdateTime() {
		return this.updateTime;
	}

	/**
	 * @param 最后更新时间
	 */
	public void setUpdateTime(Date updateTime) {
		this.updateTime = updateTime;
	}

	/**
	 * @return 状态 0未审核 1正常状态 2审核未通过 3删除
	 */
	public BigDecimal getStatus() {
		return this.status;
	}

	/**
	 * @param 状态 0未审核 1正常状态 2审核未通过 3删除
	 */
	public void setStatus(BigDecimal status) {
		this.status = status;
	}

	/**
	 * @return 来源/作者
	 */
	public String getAuthor() {
		return this.author;
	}

	/**
	 * @param 来源/作者
	 */
	public void setAuthor(String author) {
		this.author = author;
	}

	/**
	 * @return 所属专栏
	 */
	public String getArticleColumn() {
		return this.articleColumn;
	}

	/**
	 * @param 所属专栏
	 */
	public void setArticleColumn(String articleColumn) {
		this.articleColumn = articleColumn;
	}

	/**
	 * @return 关联标签
	 */
	public String getArticleLabel() {
		return this.articleLabel;
	}

	/**
	 * @param 关联标签
	 */
	public void setArticleLabel(String articleLabel) {
		this.articleLabel = articleLabel;
	}

	/**
	 * @return 文章封面
	 */
	public String getArticleCover() {
		return this.articleCover;
	}

	/**
	 * @param 文章封面
	 */
	public void setArticleCover(String articleCover) {
		this.articleCover = articleCover;
	}

	/**
	 * @return 文章摘要
	 */
	public String getArticleOutline() {
		return this.articleOutline;
	}

	/**
	 * @param 文章摘要
	 */
	public void setArticleOutline(String articleOutline) {
		this.articleOutline = articleOutline;
	}

	/**
	 * @return 同步至企业文章库 0-是 1-否
	 */
	public BigDecimal getSyncEnterpriseArticle() {
		return this.syncEnterpriseArticle;
	}

	/**
	 * @param 同步至企业文章库 0-是 1-否
	 */
	public void setSyncEnterpriseArticle(BigDecimal syncEnterpriseArticle) {
		this.syncEnterpriseArticle = syncEnterpriseArticle;
	}

	/**
	 * @return 阅读文章自动打标签  0-是 1-否
	 */
	public BigDecimal getAutoTag() {
		return this.autoTag;
	}

	/**
	 * @param 阅读文章自动打标签  0-是 1-否
	 */
	public void setAutoTag(BigDecimal autoTag) {
		this.autoTag = autoTag;
	}

	/**
	 * @return 浏览时间自动打标签（单位秒）
	 */
	public BigDecimal getBrowseTime() {
		return this.browseTime;
	}

	/**
	 * @param 浏览时间自动打标签（单位秒）
	 */
	public void setBrowseTime(BigDecimal browseTime) {
		this.browseTime = browseTime;
	}

	/**
	 * @return 客户标签
	 */
	public String getCustomerLabel() {
		return this.customerLabel;
	}

	/**
	 * @param 客户标签
	 */
	public void setCustomerLabel(String customerLabel) {
		this.customerLabel = customerLabel;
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

	/**
	 * @return 审核意见
	 */
	public String getSuggestion() {
		return this.suggestion;
	}

	/**
	 * @param 审核意见
	 */
	public void setSuggestion(String suggestion) {
		this.suggestion = suggestion;
	}

	/**
	 * @return 审核人
	 */
	public String getReviewUserName() {
		return this.reviewUserName;
	}

	/**
	 * @param 审核人
	 */
	public void setReviewUserName(String reviewUserName) {
		this.reviewUserName = reviewUserName;
	}

	/**
	 * @return 审核时间
	 */
	public Date getReviewDate() {
		return this.reviewDate;
	}

	/**
	 * @param 审核时间
	 */
	public void setReviewDate(Date reviewDate) {
		this.reviewDate = reviewDate;
	}

}
