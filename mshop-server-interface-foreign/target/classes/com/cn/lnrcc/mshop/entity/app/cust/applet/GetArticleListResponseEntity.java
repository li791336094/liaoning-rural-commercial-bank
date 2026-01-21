package com.cn.lnrcc.mshop.entity.app.cust.applet;

import java.util.HashMap;
import java.util.Map;

import com.cn.lnrcc.mshop.entity.BaseRespEntity;
/** 获取文章列表应答报文 */
public class GetArticleListResponseEntity extends BaseRespEntity {

	/** 错误码 */
	private String errorCode = null;

	/** 错误信息 */
	private String errorMsg = null;

	/** 随机字符串 */
	private String nonceStr = null;

	/** 文章列表 */
	private Object articleList = null;

	/**
	 * @return 错误码
	 */
	public String getErrorCode() {
		return this.errorCode;
	}

	/**
	 * @param 错误码
	 */
	public void setErrorCode(String errorCode) {
		this.errorCode = errorCode;
	}

	/**
	 * @return 错误信息
	 */
	public String getErrorMsg() {
		return this.errorMsg;
	}

	/**
	 * @param 错误信息
	 */
	public void setErrorMsg(String errorMsg) {
		this.errorMsg = errorMsg;
	}

	/**
	 * @return 随机字符串
	 */
	public String getNonceStr() {
		return this.nonceStr;
	}

	/**
	 * @param 随机字符串
	 */
	public void setNonceStr(String nonceStr) {
		this.nonceStr = nonceStr;
	}

	/**
	 * @return 文章列表
	 */
	public Object getArticleList() {
		return this.articleList;
	}

	/**
	 * @param 文章列表
	 */
	public void setArticleList(Object articleList) {
		this.articleList = articleList;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getGetArticleListResponseEntityMap() {

		Map<String, Object> getArticleListResponseEntityMap = new HashMap<String, Object>();
		getArticleListResponseEntityMap.put("header", this.getGetArticleListResponseEntityHeaderMap());
		getArticleListResponseEntityMap.put("body", this.getGetArticleListResponseEntityBodyMap());
		return getArticleListResponseEntityMap;
	}

	/**
	 * @返回报文头Map报文格式
	 */
	public Map<String, Object> getGetArticleListResponseEntityHeaderMap() {

		return super.getRespEntityMap();
	}

	/**
	 * @返回报文体Map报文格式
	 */
	public Map<String, Object> getGetArticleListResponseEntityBodyMap() {

		Map<String, Object> getArticleListResponseEntityBodyMap = new HashMap<String, Object>();
		if (super.isNotEmpty(this.errorCode)) {
			// 错误码
			getArticleListResponseEntityBodyMap.put("errorCode", this.errorCode);
		}
		if (super.isNotEmpty(this.errorMsg)) {
			// 错误信息
			getArticleListResponseEntityBodyMap.put("errorMsg", this.errorMsg);
		}
		if (super.isNotEmpty(this.nonceStr)) {
			// 随机字符串
			getArticleListResponseEntityBodyMap.put("nonceStr", this.nonceStr);
		}
		if (super.isNotEmpty(this.articleList)) {
			// 文章列表
			getArticleListResponseEntityBodyMap.put("articleList", this.articleList);
		}
		return getArticleListResponseEntityBodyMap;
	}

	/**
	 * @Map报文
	 */
	public void setGetArticleListResponseEntityMap(Map<String, Object> getArticleListResponseEntityMap) {

        this.setGetArticleListResponseEntityHeaderMap((Map<String, Object>) getArticleListResponseEntityMap.get("header"));
        this.setGetArticleListResponseEntityBodyMap((Map<String, Object>) getArticleListResponseEntityMap.get("body"));
	}

	/**
	 * @报文头Map报文
	 */
	public void setGetArticleListResponseEntityHeaderMap(Map<String, Object> getArticleListResponseEntityHeaderMap) {

        super.setRespEntityMap(getArticleListResponseEntityHeaderMap);
	}

	/**
	 * @报文体Map报文
	 */
	public void setGetArticleListResponseEntityBodyMap(Map<String, Object> getArticleListResponseEntityBodyMap) {

		// 错误码
		if (super.isNotEmpty(getArticleListResponseEntityBodyMap.get("errorCode"))) {
			this.errorCode = objToString(getArticleListResponseEntityBodyMap.get("errorCode"));
		}

		// 错误信息
		if (super.isNotEmpty(getArticleListResponseEntityBodyMap.get("errorMsg"))) {
			this.errorMsg = objToString(getArticleListResponseEntityBodyMap.get("errorMsg"));
		}

		// 随机字符串
		if (super.isNotEmpty(getArticleListResponseEntityBodyMap.get("nonceStr"))) {
			this.nonceStr = objToString(getArticleListResponseEntityBodyMap.get("nonceStr"));
		}

		// 文章列表
		if (super.isNotEmpty(getArticleListResponseEntityBodyMap.get("articleList"))) {
			this.articleList = getArticleListResponseEntityBodyMap.get("articleList");
		}

	}

	/**
	 * 对报文中非空字段校验
	 * @return true:校验必须字段正常 false:校验必须字段异常
	 */
	public boolean checkIsEmpty() {
		if (this.isEmpty(this.errorCode)) {
			super.setMessage("该请求参数errorCode为空！");
			return false;
		}
		if (this.isEmpty(this.errorMsg)) {
			super.setMessage("该请求参数errorMsg为空！");
			return false;
		}
		if (this.isEmpty(this.nonceStr)) {
			super.setMessage("该请求参数nonceStr为空！");
			return false;
		}
		if (this.isEmpty(this.articleList)) {
			super.setMessage("该请求参数articleList为空！");
			return false;
		}
		return true;
	}

	/**
	 * 对报文中规定最大长度的字段校验
	 * @return true:校验规定最大长度的字段正常 false:校验规定最大长度的字段异常
	 */
	public boolean checkOverBit() {
		if (this.isNotEmpty(this.errorCode) && this.errorCode.length() > 10) {
			super.setMessage("该请求参数errorCode:[" + this.errorCode + "]超过规定最大长度（10位）！");
			return false;
		}
		if (this.isNotEmpty(this.errorMsg) && this.errorMsg.length() > 1) {
			super.setMessage("该请求参数errorMsg:[" + this.errorMsg + "]超过规定最大长度（1位）！");
			return false;
		}
		if (this.isNotEmpty(this.nonceStr) && this.nonceStr.length() > 32) {
			super.setMessage("该请求参数nonceStr:[" + this.nonceStr + "]超过规定最大长度（32位）！");
			return false;
		}
		return true;
	}

	public String toString() {
		StringBuilder sb = new StringBuilder();
		if(super.isNotEmpty(articleList)) {
			sb.append("&articleList=" + articleList);
		}
		if(super.isNotEmpty(errorCode)) {
			sb.append("&errorCode=" + errorCode);
		}
		if(super.isNotEmpty(errorMsg)) {
			sb.append("&errorMsg=" + errorMsg);
		}
		if(super.isNotEmpty(nonceStr)) {
			sb.append("&nonceStr=" + nonceStr);
		}
		String value = sb.toString();
		value = value.substring(1);
		return value;
	}

}
