package com.cn.lnrcc.mshop.entity.app.cust.applet;

import java.util.HashMap;
import java.util.Map;

import com.cn.lnrcc.mshop.entity.BaseRespEntity;
/** 获取信用卡账单明细列表应答报文 */
public class GetCreditCardBillDetailedListResponseEntity extends BaseRespEntity {

	/** 错误码 */
	private String errorCode = null;

	/** 错误信息 */
	private String errorMsg = null;

	/** 随机字符串 */
	private String nonceStr = null;

	/** 翻页标志 */
	private String pagingMarkResp = null;

	/** 信用卡账单明细列表 */
	private Object creditCardBillDetailedList = null;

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
	 * @return 翻页标志
	 */
	public String getPagingMarkResp() {
		return this.pagingMarkResp;
	}

	/**
	 * @param 翻页标志
	 */
	public void setPagingMarkResp(String pagingMarkResp) {
		this.pagingMarkResp = pagingMarkResp;
	}

	/**
	 * @return 信用卡账单明细列表
	 */
	public Object getCreditCardBillDetailedList() {
		return this.creditCardBillDetailedList;
	}

	/**
	 * @param 信用卡账单明细列表
	 */
	public void setCreditCardBillDetailedList(Object creditCardBillDetailedList) {
		this.creditCardBillDetailedList = creditCardBillDetailedList;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getGetCreditCardBillDetailedListResponseEntityMap() {

		Map<String, Object> getCreditCardBillDetailedListResponseEntityMap = new HashMap<String, Object>();
		getCreditCardBillDetailedListResponseEntityMap.put("header", this.getGetCreditCardBillDetailedListResponseEntityHeaderMap());
		getCreditCardBillDetailedListResponseEntityMap.put("body", this.getGetCreditCardBillDetailedListResponseEntityBodyMap());
		return getCreditCardBillDetailedListResponseEntityMap;
	}

	/**
	 * @返回报文头Map报文格式
	 */
	public Map<String, Object> getGetCreditCardBillDetailedListResponseEntityHeaderMap() {

		return super.getRespEntityMap();
	}

	/**
	 * @返回报文体Map报文格式
	 */
	public Map<String, Object> getGetCreditCardBillDetailedListResponseEntityBodyMap() {

		Map<String, Object> getCreditCardBillDetailedListResponseEntityBodyMap = new HashMap<String, Object>();
		if (super.isNotEmpty(this.errorCode)) {
			// 错误码
			getCreditCardBillDetailedListResponseEntityBodyMap.put("errorCode", this.errorCode);
		}
		if (super.isNotEmpty(this.errorMsg)) {
			// 错误信息
			getCreditCardBillDetailedListResponseEntityBodyMap.put("errorMsg", this.errorMsg);
		}
		if (super.isNotEmpty(this.nonceStr)) {
			// 随机字符串
			getCreditCardBillDetailedListResponseEntityBodyMap.put("nonceStr", this.nonceStr);
		}
		if (super.isNotEmpty(this.pagingMarkResp)) {
			// 翻页标志
			getCreditCardBillDetailedListResponseEntityBodyMap.put("pagingMarkResp", this.pagingMarkResp);
		}
		if (super.isNotEmpty(this.creditCardBillDetailedList)) {
			// 信用卡账单明细列表
			getCreditCardBillDetailedListResponseEntityBodyMap.put("creditCardBillDetailedList", this.creditCardBillDetailedList);
		}
		return getCreditCardBillDetailedListResponseEntityBodyMap;
	}

	/**
	 * @Map报文
	 */
	public void setGetCreditCardBillDetailedListResponseEntityMap(Map<String, Object> getCreditCardBillDetailedListResponseEntityMap) {

        this.setGetCreditCardBillDetailedListResponseEntityHeaderMap((Map<String, Object>) getCreditCardBillDetailedListResponseEntityMap.get("header"));
        this.setGetCreditCardBillDetailedListResponseEntityBodyMap((Map<String, Object>) getCreditCardBillDetailedListResponseEntityMap.get("body"));
	}

	/**
	 * @报文头Map报文
	 */
	public void setGetCreditCardBillDetailedListResponseEntityHeaderMap(Map<String, Object> getCreditCardBillDetailedListResponseEntityHeaderMap) {

        super.setRespEntityMap(getCreditCardBillDetailedListResponseEntityHeaderMap);
	}

	/**
	 * @报文体Map报文
	 */
	public void setGetCreditCardBillDetailedListResponseEntityBodyMap(Map<String, Object> getCreditCardBillDetailedListResponseEntityBodyMap) {

		// 错误码
		if (super.isNotEmpty(getCreditCardBillDetailedListResponseEntityBodyMap.get("errorCode"))) {
			this.errorCode = objToString(getCreditCardBillDetailedListResponseEntityBodyMap.get("errorCode"));
		}

		// 错误信息
		if (super.isNotEmpty(getCreditCardBillDetailedListResponseEntityBodyMap.get("errorMsg"))) {
			this.errorMsg = objToString(getCreditCardBillDetailedListResponseEntityBodyMap.get("errorMsg"));
		}

		// 随机字符串
		if (super.isNotEmpty(getCreditCardBillDetailedListResponseEntityBodyMap.get("nonceStr"))) {
			this.nonceStr = objToString(getCreditCardBillDetailedListResponseEntityBodyMap.get("nonceStr"));
		}

		// 翻页标志
		if (super.isNotEmpty(getCreditCardBillDetailedListResponseEntityBodyMap.get("pagingMarkResp"))) {
			this.pagingMarkResp = objToString(getCreditCardBillDetailedListResponseEntityBodyMap.get("pagingMarkResp"));
		}

		// 信用卡账单明细列表
		if (super.isNotEmpty(getCreditCardBillDetailedListResponseEntityBodyMap.get("creditCardBillDetailedList"))) {
			this.creditCardBillDetailedList = getCreditCardBillDetailedListResponseEntityBodyMap.get("creditCardBillDetailedList");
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
		if (this.isEmpty(this.creditCardBillDetailedList)) {
			super.setMessage("该请求参数creditCardBillDetailedList为空！");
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
		if (this.isNotEmpty(this.pagingMarkResp) && this.pagingMarkResp.length() > 1) {
			super.setMessage("该请求参数pagingMarkResp:[" + this.pagingMarkResp + "]超过规定最大长度（1位）！");
			return false;
		}
		return true;
	}

	public String toString() {
		StringBuilder sb = new StringBuilder();
		if(super.isNotEmpty(creditCardBillDetailedList)) {
			sb.append("&creditCardBillDetailedList=" + creditCardBillDetailedList);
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
		if(super.isNotEmpty(pagingMarkResp)) {
			sb.append("&pagingMarkResp=" + pagingMarkResp);
		}
		String value = sb.toString();
		value = value.substring(1);
		return value;
	}

}
