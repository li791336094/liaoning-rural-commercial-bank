package com.cn.lnrcc.mshop.entity.app.cust.applet;

import java.util.HashMap;
import java.util.Map;

import com.cn.lnrcc.mshop.entity.BaseRespEntity;
/** 获取卡交易列表应答报文 */
public class GetCardTransListResponseEntity extends BaseRespEntity {

	/** 错误码 */
	private String errorCode = null;

	/** 错误信息 */
	private String errorMsg = null;

	/** 随机字符串 */
	private String nonceStr = null;

	/** 交易明细列表 */
	private Object transDetailedList = null;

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
	 * @return 交易明细列表
	 */
	public Object getTransDetailedList() {
		return this.transDetailedList;
	}

	/**
	 * @param 交易明细列表
	 */
	public void setTransDetailedList(Object transDetailedList) {
		this.transDetailedList = transDetailedList;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getGetCardTransListResponseEntityMap() {

		Map<String, Object> getCardTransListResponseEntityMap = new HashMap<String, Object>();
		getCardTransListResponseEntityMap.put("header", this.getGetCardTransListResponseEntityHeaderMap());
		getCardTransListResponseEntityMap.put("body", this.getGetCardTransListResponseEntityBodyMap());
		return getCardTransListResponseEntityMap;
	}

	/**
	 * @返回报文头Map报文格式
	 */
	public Map<String, Object> getGetCardTransListResponseEntityHeaderMap() {

		return super.getRespEntityMap();
	}

	/**
	 * @返回报文体Map报文格式
	 */
	public Map<String, Object> getGetCardTransListResponseEntityBodyMap() {

		Map<String, Object> getCardTransListResponseEntityBodyMap = new HashMap<String, Object>();
		if (super.isNotEmpty(this.errorCode)) {
			// 错误码
			getCardTransListResponseEntityBodyMap.put("errorCode", this.errorCode);
		}
		if (super.isNotEmpty(this.errorMsg)) {
			// 错误信息
			getCardTransListResponseEntityBodyMap.put("errorMsg", this.errorMsg);
		}
		if (super.isNotEmpty(this.nonceStr)) {
			// 随机字符串
			getCardTransListResponseEntityBodyMap.put("nonceStr", this.nonceStr);
		}
		if (super.isNotEmpty(this.transDetailedList)) {
			// 交易明细列表
			getCardTransListResponseEntityBodyMap.put("transDetailedList", this.transDetailedList);
		}
		return getCardTransListResponseEntityBodyMap;
	}

	/**
	 * @Map报文
	 */
	public void setGetCardTransListResponseEntityMap(Map<String, Object> getCardTransListResponseEntityMap) {

        this.setGetCardTransListResponseEntityHeaderMap((Map<String, Object>) getCardTransListResponseEntityMap.get("header"));
        this.setGetCardTransListResponseEntityBodyMap((Map<String, Object>) getCardTransListResponseEntityMap.get("body"));
	}

	/**
	 * @报文头Map报文
	 */
	public void setGetCardTransListResponseEntityHeaderMap(Map<String, Object> getCardTransListResponseEntityHeaderMap) {

        super.setRespEntityMap(getCardTransListResponseEntityHeaderMap);
	}

	/**
	 * @报文体Map报文
	 */
	public void setGetCardTransListResponseEntityBodyMap(Map<String, Object> getCardTransListResponseEntityBodyMap) {

		// 错误码
		if (super.isNotEmpty(getCardTransListResponseEntityBodyMap.get("errorCode"))) {
			this.errorCode = objToString(getCardTransListResponseEntityBodyMap.get("errorCode"));
		}

		// 错误信息
		if (super.isNotEmpty(getCardTransListResponseEntityBodyMap.get("errorMsg"))) {
			this.errorMsg = objToString(getCardTransListResponseEntityBodyMap.get("errorMsg"));
		}

		// 随机字符串
		if (super.isNotEmpty(getCardTransListResponseEntityBodyMap.get("nonceStr"))) {
			this.nonceStr = objToString(getCardTransListResponseEntityBodyMap.get("nonceStr"));
		}

		// 交易明细列表
		if (super.isNotEmpty(getCardTransListResponseEntityBodyMap.get("transDetailedList"))) {
			this.transDetailedList = getCardTransListResponseEntityBodyMap.get("transDetailedList");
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
		if (this.isNotEmpty(this.nonceStr) && this.nonceStr.length() > 20) {
			super.setMessage("该请求参数nonceStr:[" + this.nonceStr + "]超过规定最大长度（20位）！");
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
		if(super.isNotEmpty(transDetailedList)) {
			sb.append("&transDetailedList=" + transDetailedList);
		}
		String value = sb.toString();
		value = value.substring(1);
		return value;
	}

}
