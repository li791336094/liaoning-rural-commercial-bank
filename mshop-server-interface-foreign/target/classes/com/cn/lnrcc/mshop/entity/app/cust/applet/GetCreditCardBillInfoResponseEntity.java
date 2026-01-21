package com.cn.lnrcc.mshop.entity.app.cust.applet;

import java.util.HashMap;
import java.util.Map;

import com.cn.lnrcc.mshop.entity.BaseRespEntity;
/** 获取信用卡账单信息应答报文 */
public class GetCreditCardBillInfoResponseEntity extends BaseRespEntity {

	/** 错误码 */
	private String errorCode = null;

	/** 错误信息 */
	private String errorMsg = null;

	/** 随机字符串 */
	private String nonceStr = null;

	/** 账单金额 */
	private String billAmt = null;

	/** 账单开始日 */
	private String billStartDay = null;

	/** 账单结束日 */
	private String billEndDay = null;

	/** 已出账单年月 */
	private String billYearMonth = null;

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
	 * @return 账单金额
	 */
	public String getBillAmt() {
		return this.billAmt;
	}

	/**
	 * @param 账单金额
	 */
	public void setBillAmt(String billAmt) {
		this.billAmt = billAmt;
	}

	/**
	 * @return 账单开始日
	 */
	public String getBillStartDay() {
		return this.billStartDay;
	}

	/**
	 * @param 账单开始日
	 */
	public void setBillStartDay(String billStartDay) {
		this.billStartDay = billStartDay;
	}

	/**
	 * @return 账单结束日
	 */
	public String getBillEndDay() {
		return this.billEndDay;
	}

	/**
	 * @param 账单结束日
	 */
	public void setBillEndDay(String billEndDay) {
		this.billEndDay = billEndDay;
	}

	/**
	 * @return 已出账单年月
	 */
	public String getBillYearMonth() {
		return this.billYearMonth;
	}

	/**
	 * @param 已出账单年月
	 */
	public void setBillYearMonth(String billYearMonth) {
		this.billYearMonth = billYearMonth;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getGetCreditCardBillInfoResponseEntityMap() {

		Map<String, Object> getCreditCardBillInfoResponseEntityMap = new HashMap<String, Object>();
		getCreditCardBillInfoResponseEntityMap.put("header", this.getGetCreditCardBillInfoResponseEntityHeaderMap());
		getCreditCardBillInfoResponseEntityMap.put("body", this.getGetCreditCardBillInfoResponseEntityBodyMap());
		return getCreditCardBillInfoResponseEntityMap;
	}

	/**
	 * @返回报文头Map报文格式
	 */
	public Map<String, Object> getGetCreditCardBillInfoResponseEntityHeaderMap() {

		return super.getRespEntityMap();
	}

	/**
	 * @返回报文体Map报文格式
	 */
	public Map<String, Object> getGetCreditCardBillInfoResponseEntityBodyMap() {

		Map<String, Object> getCreditCardBillInfoResponseEntityBodyMap = new HashMap<String, Object>();
		if (super.isNotEmpty(this.errorCode)) {
			// 错误码
			getCreditCardBillInfoResponseEntityBodyMap.put("errorCode", this.errorCode);
		}
		if (super.isNotEmpty(this.errorMsg)) {
			// 错误信息
			getCreditCardBillInfoResponseEntityBodyMap.put("errorMsg", this.errorMsg);
		}
		if (super.isNotEmpty(this.nonceStr)) {
			// 随机字符串
			getCreditCardBillInfoResponseEntityBodyMap.put("nonceStr", this.nonceStr);
		}
		if (super.isNotEmpty(this.billAmt)) {
			// 账单金额
			getCreditCardBillInfoResponseEntityBodyMap.put("billAmt", this.billAmt);
		}
		if (super.isNotEmpty(this.billStartDay)) {
			// 账单开始日
			getCreditCardBillInfoResponseEntityBodyMap.put("billStartDay", this.billStartDay);
		}
		if (super.isNotEmpty(this.billEndDay)) {
			// 账单结束日
			getCreditCardBillInfoResponseEntityBodyMap.put("billEndDay", this.billEndDay);
		}
		if (super.isNotEmpty(this.billYearMonth)) {
			// 已出账单年月
			getCreditCardBillInfoResponseEntityBodyMap.put("billYearMonth", this.billYearMonth);
		}
		return getCreditCardBillInfoResponseEntityBodyMap;
	}

	/**
	 * @Map报文
	 */
	public void setGetCreditCardBillInfoResponseEntityMap(Map<String, Object> getCreditCardBillInfoResponseEntityMap) {

        this.setGetCreditCardBillInfoResponseEntityHeaderMap((Map<String, Object>) getCreditCardBillInfoResponseEntityMap.get("header"));
        this.setGetCreditCardBillInfoResponseEntityBodyMap((Map<String, Object>) getCreditCardBillInfoResponseEntityMap.get("body"));
	}

	/**
	 * @报文头Map报文
	 */
	public void setGetCreditCardBillInfoResponseEntityHeaderMap(Map<String, Object> getCreditCardBillInfoResponseEntityHeaderMap) {

        super.setRespEntityMap(getCreditCardBillInfoResponseEntityHeaderMap);
	}

	/**
	 * @报文体Map报文
	 */
	public void setGetCreditCardBillInfoResponseEntityBodyMap(Map<String, Object> getCreditCardBillInfoResponseEntityBodyMap) {

		// 错误码
		if (super.isNotEmpty(getCreditCardBillInfoResponseEntityBodyMap.get("errorCode"))) {
			this.errorCode = objToString(getCreditCardBillInfoResponseEntityBodyMap.get("errorCode"));
		}

		// 错误信息
		if (super.isNotEmpty(getCreditCardBillInfoResponseEntityBodyMap.get("errorMsg"))) {
			this.errorMsg = objToString(getCreditCardBillInfoResponseEntityBodyMap.get("errorMsg"));
		}

		// 随机字符串
		if (super.isNotEmpty(getCreditCardBillInfoResponseEntityBodyMap.get("nonceStr"))) {
			this.nonceStr = objToString(getCreditCardBillInfoResponseEntityBodyMap.get("nonceStr"));
		}

		// 账单金额
		if (super.isNotEmpty(getCreditCardBillInfoResponseEntityBodyMap.get("billAmt"))) {
			this.billAmt = objToString(getCreditCardBillInfoResponseEntityBodyMap.get("billAmt"));
		}

		// 账单开始日
		if (super.isNotEmpty(getCreditCardBillInfoResponseEntityBodyMap.get("billStartDay"))) {
			this.billStartDay = objToString(getCreditCardBillInfoResponseEntityBodyMap.get("billStartDay"));
		}

		// 账单结束日
		if (super.isNotEmpty(getCreditCardBillInfoResponseEntityBodyMap.get("billEndDay"))) {
			this.billEndDay = objToString(getCreditCardBillInfoResponseEntityBodyMap.get("billEndDay"));
		}

		// 已出账单年月
		if (super.isNotEmpty(getCreditCardBillInfoResponseEntityBodyMap.get("billYearMonth"))) {
			this.billYearMonth = objToString(getCreditCardBillInfoResponseEntityBodyMap.get("billYearMonth"));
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
		if (this.isEmpty(this.billAmt)) {
			super.setMessage("该请求参数billAmt为空！");
			return false;
		}
		if (this.isEmpty(this.billStartDay)) {
			super.setMessage("该请求参数billStartDay为空！");
			return false;
		}
		if (this.isEmpty(this.billEndDay)) {
			super.setMessage("该请求参数billEndDay为空！");
			return false;
		}
		if (this.isEmpty(this.billYearMonth)) {
			super.setMessage("该请求参数billYearMonth为空！");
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
		if(super.isNotEmpty(billAmt)) {
			sb.append("&billAmt=" + billAmt);
		}
		if(super.isNotEmpty(billEndDay)) {
			sb.append("&billEndDay=" + billEndDay);
		}
		if(super.isNotEmpty(billStartDay)) {
			sb.append("&billStartDay=" + billStartDay);
		}
		if(super.isNotEmpty(billYearMonth)) {
			sb.append("&billYearMonth=" + billYearMonth);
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
