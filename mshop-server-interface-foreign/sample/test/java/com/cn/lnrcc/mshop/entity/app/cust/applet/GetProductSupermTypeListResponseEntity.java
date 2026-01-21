package com.cn.lnrcc.mshop.entity.app.cust.applet;

import java.util.HashMap;
import java.util.Map;

import com.cn.lnrcc.mshop.entity.BaseRespEntity;
/** 获取产品超市类型列表应答报文 */
public class GetProductSupermTypeListResponseEntity extends BaseRespEntity {

	/** 错误码 */
	private String errorCode = null;

	/** 错误信息 */
	private String errorMsg = null;

	/** 随机字符串 */
	private String nonceStr = null;

	/** 产品超市类型列表 */
	private Object productSupermTypeList = null;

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
	 * @return 产品超市类型列表
	 */
	public Object getProductSupermTypeList() {
		return this.productSupermTypeList;
	}

	/**
	 * @param 产品超市类型列表
	 */
	public void setProductSupermTypeList(Object productSupermTypeList) {
		this.productSupermTypeList = productSupermTypeList;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getGetProductSupermTypeListResponseEntityMap() {

		Map<String, Object> getProductSupermTypeListResponseEntityMap = new HashMap<String, Object>();
		getProductSupermTypeListResponseEntityMap.put("header", this.getGetProductSupermTypeListResponseEntityHeaderMap());
		getProductSupermTypeListResponseEntityMap.put("body", this.getGetProductSupermTypeListResponseEntityBodyMap());
		return getProductSupermTypeListResponseEntityMap;
	}

	/**
	 * @返回报文头Map报文格式
	 */
	public Map<String, Object> getGetProductSupermTypeListResponseEntityHeaderMap() {

		return super.getRespEntityMap();
	}

	/**
	 * @返回报文体Map报文格式
	 */
	public Map<String, Object> getGetProductSupermTypeListResponseEntityBodyMap() {

		Map<String, Object> getProductSupermTypeListResponseEntityBodyMap = new HashMap<String, Object>();
		if (super.isNotEmpty(this.errorCode)) {
			// 错误码
			getProductSupermTypeListResponseEntityBodyMap.put("errorCode", this.errorCode);
		}
		if (super.isNotEmpty(this.errorMsg)) {
			// 错误信息
			getProductSupermTypeListResponseEntityBodyMap.put("errorMsg", this.errorMsg);
		}
		if (super.isNotEmpty(this.nonceStr)) {
			// 随机字符串
			getProductSupermTypeListResponseEntityBodyMap.put("nonceStr", this.nonceStr);
		}
		if (super.isNotEmpty(this.productSupermTypeList)) {
			// 产品超市类型列表
			getProductSupermTypeListResponseEntityBodyMap.put("productSupermTypeList", this.productSupermTypeList);
		}
		return getProductSupermTypeListResponseEntityBodyMap;
	}

	/**
	 * @Map报文
	 */
	public void setGetProductSupermTypeListResponseEntityMap(Map<String, Object> getProductSupermTypeListResponseEntityMap) {

        this.setGetProductSupermTypeListResponseEntityHeaderMap((Map<String, Object>) getProductSupermTypeListResponseEntityMap.get("header"));
        this.setGetProductSupermTypeListResponseEntityBodyMap((Map<String, Object>) getProductSupermTypeListResponseEntityMap.get("body"));
	}

	/**
	 * @报文头Map报文
	 */
	public void setGetProductSupermTypeListResponseEntityHeaderMap(Map<String, Object> getProductSupermTypeListResponseEntityHeaderMap) {

        super.setRespEntityMap(getProductSupermTypeListResponseEntityHeaderMap);
	}

	/**
	 * @报文体Map报文
	 */
	public void setGetProductSupermTypeListResponseEntityBodyMap(Map<String, Object> getProductSupermTypeListResponseEntityBodyMap) {

		// 错误码
		if (super.isNotEmpty(getProductSupermTypeListResponseEntityBodyMap.get("errorCode"))) {
			this.errorCode = objToString(getProductSupermTypeListResponseEntityBodyMap.get("errorCode"));
		}

		// 错误信息
		if (super.isNotEmpty(getProductSupermTypeListResponseEntityBodyMap.get("errorMsg"))) {
			this.errorMsg = objToString(getProductSupermTypeListResponseEntityBodyMap.get("errorMsg"));
		}

		// 随机字符串
		if (super.isNotEmpty(getProductSupermTypeListResponseEntityBodyMap.get("nonceStr"))) {
			this.nonceStr = objToString(getProductSupermTypeListResponseEntityBodyMap.get("nonceStr"));
		}

		// 产品超市类型列表
		if (super.isNotEmpty(getProductSupermTypeListResponseEntityBodyMap.get("productSupermTypeList"))) {
			this.productSupermTypeList = getProductSupermTypeListResponseEntityBodyMap.get("productSupermTypeList");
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
		if(super.isNotEmpty(errorCode)) {
			sb.append("&errorCode=" + errorCode);
		}
		if(super.isNotEmpty(errorMsg)) {
			sb.append("&errorMsg=" + errorMsg);
		}
		if(super.isNotEmpty(nonceStr)) {
			sb.append("&nonceStr=" + nonceStr);
		}
		if(super.isNotEmpty(productSupermTypeList)) {
			sb.append("&productSupermTypeList=" + productSupermTypeList);
		}
		String value = sb.toString();
		value = value.substring(1);
		return value;
	}

}
