package com.cn.lnrcc.mshop.entity.app.cust.applet;

import java.util.HashMap;
import java.util.Map;

import com.cn.lnrcc.mshop.entity.BaseRespEntity;
/** 获取存款产品列表应答报文 */
public class GetDepositProductListResponseEntity extends BaseRespEntity {

	/** 错误码 */
	private String errorCode = null;

	/** 错误信息 */
	private String errorMsg = null;

	/** 随机字符串 */
	private String nonceStr = null;

	/** 存款产品列表 */
	private Object productList = null;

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
	 * @return 存款产品列表
	 */
	public Object getProductList() {
		return this.productList;
	}

	/**
	 * @param 存款产品列表
	 */
	public void setProductList(Object productList) {
		this.productList = productList;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getGetDepositProductListResponseEntityMap() {

		Map<String, Object> getDepositProductListResponseEntityMap = new HashMap<String, Object>();
		getDepositProductListResponseEntityMap.put("header", this.getGetDepositProductListResponseEntityHeaderMap());
		getDepositProductListResponseEntityMap.put("body", this.getGetDepositProductListResponseEntityBodyMap());
		return getDepositProductListResponseEntityMap;
	}

	/**
	 * @返回报文头Map报文格式
	 */
	public Map<String, Object> getGetDepositProductListResponseEntityHeaderMap() {

		return super.getRespEntityMap();
	}

	/**
	 * @返回报文体Map报文格式
	 */
	public Map<String, Object> getGetDepositProductListResponseEntityBodyMap() {

		Map<String, Object> getDepositProductListResponseEntityBodyMap = new HashMap<String, Object>();
		if (super.isNotEmpty(this.errorCode)) {
			// 错误码
			getDepositProductListResponseEntityBodyMap.put("errorCode", this.errorCode);
		}
		if (super.isNotEmpty(this.errorMsg)) {
			// 错误信息
			getDepositProductListResponseEntityBodyMap.put("errorMsg", this.errorMsg);
		}
		if (super.isNotEmpty(this.nonceStr)) {
			// 随机字符串
			getDepositProductListResponseEntityBodyMap.put("nonceStr", this.nonceStr);
		}
		if (super.isNotEmpty(this.productList)) {
			// 存款产品列表
			getDepositProductListResponseEntityBodyMap.put("productList", this.productList);
		}
		return getDepositProductListResponseEntityBodyMap;
	}

	/**
	 * @Map报文
	 */
	public void setGetDepositProductListResponseEntityMap(Map<String, Object> getDepositProductListResponseEntityMap) {

        this.setGetDepositProductListResponseEntityHeaderMap((Map<String, Object>) getDepositProductListResponseEntityMap.get("header"));
        this.setGetDepositProductListResponseEntityBodyMap((Map<String, Object>) getDepositProductListResponseEntityMap.get("body"));
	}

	/**
	 * @报文头Map报文
	 */
	public void setGetDepositProductListResponseEntityHeaderMap(Map<String, Object> getDepositProductListResponseEntityHeaderMap) {

        super.setRespEntityMap(getDepositProductListResponseEntityHeaderMap);
	}

	/**
	 * @报文体Map报文
	 */
	public void setGetDepositProductListResponseEntityBodyMap(Map<String, Object> getDepositProductListResponseEntityBodyMap) {

		// 错误码
		if (super.isNotEmpty(getDepositProductListResponseEntityBodyMap.get("errorCode"))) {
			this.errorCode = objToString(getDepositProductListResponseEntityBodyMap.get("errorCode"));
		}

		// 错误信息
		if (super.isNotEmpty(getDepositProductListResponseEntityBodyMap.get("errorMsg"))) {
			this.errorMsg = objToString(getDepositProductListResponseEntityBodyMap.get("errorMsg"));
		}

		// 随机字符串
		if (super.isNotEmpty(getDepositProductListResponseEntityBodyMap.get("nonceStr"))) {
			this.nonceStr = objToString(getDepositProductListResponseEntityBodyMap.get("nonceStr"));
		}

		// 存款产品列表
		if (super.isNotEmpty(getDepositProductListResponseEntityBodyMap.get("productList"))) {
			this.productList = getDepositProductListResponseEntityBodyMap.get("productList");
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
		if (this.isEmpty(this.productList)) {
			super.setMessage("该请求参数productList为空！");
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
		if(super.isNotEmpty(productList)) {
			sb.append("&productList=" + productList);
		}
		String value = sb.toString();
		value = value.substring(1);
		return value;
	}

}
