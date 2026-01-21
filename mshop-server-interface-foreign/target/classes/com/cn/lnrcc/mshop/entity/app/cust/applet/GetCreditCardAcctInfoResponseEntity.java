package com.cn.lnrcc.mshop.entity.app.cust.applet;

import java.util.HashMap;
import java.util.Map;

import com.cn.lnrcc.mshop.entity.BaseRespEntity;
/** 获取信用卡账户信息应答报文 */
public class GetCreditCardAcctInfoResponseEntity extends BaseRespEntity {

	/** 错误码 */
	private String errorCode = null;

	/** 错误信息 */
	private String errorMsg = null;

	/** 随机字符串 */
	private String nonceStr = null;

	/** 账户状态 */
	private String acctStatus = null;

	/** 未出账单金额 */
	private String outstdBillAmt = null;

	/** 未出账单开始日 */
	private String outstdBillStartDay = null;

	/** 未出账单结束日 */
	private String outstdBillEndDay = null;

	/** 未出账单年月 */
	private String outstdBillYearMonth = null;

	/** 应还金额 */
	private String sbrtAmt = null;

	/** 已出还款日 */
	private String issuedRepaymDay = null;

	/** 已出账单年月 */
	private String issuedBillYearMonth = null;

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
	 * @return 账户状态
	 */
	public String getAcctStatus() {
		return this.acctStatus;
	}

	/**
	 * @param 账户状态
	 */
	public void setAcctStatus(String acctStatus) {
		this.acctStatus = acctStatus;
	}

	/**
	 * @return 未出账单金额
	 */
	public String getOutstdBillAmt() {
		return this.outstdBillAmt;
	}

	/**
	 * @param 未出账单金额
	 */
	public void setOutstdBillAmt(String outstdBillAmt) {
		this.outstdBillAmt = outstdBillAmt;
	}

	/**
	 * @return 未出账单开始日
	 */
	public String getOutstdBillStartDay() {
		return this.outstdBillStartDay;
	}

	/**
	 * @param 未出账单开始日
	 */
	public void setOutstdBillStartDay(String outstdBillStartDay) {
		this.outstdBillStartDay = outstdBillStartDay;
	}

	/**
	 * @return 未出账单结束日
	 */
	public String getOutstdBillEndDay() {
		return this.outstdBillEndDay;
	}

	/**
	 * @param 未出账单结束日
	 */
	public void setOutstdBillEndDay(String outstdBillEndDay) {
		this.outstdBillEndDay = outstdBillEndDay;
	}

	/**
	 * @return 未出账单年月
	 */
	public String getOutstdBillYearMonth() {
		return this.outstdBillYearMonth;
	}

	/**
	 * @param 未出账单年月
	 */
	public void setOutstdBillYearMonth(String outstdBillYearMonth) {
		this.outstdBillYearMonth = outstdBillYearMonth;
	}

	/**
	 * @return 应还金额
	 */
	public String getSbrtAmt() {
		return this.sbrtAmt;
	}

	/**
	 * @param 应还金额
	 */
	public void setSbrtAmt(String sbrtAmt) {
		this.sbrtAmt = sbrtAmt;
	}

	/**
	 * @return 已出还款日
	 */
	public String getIssuedRepaymDay() {
		return this.issuedRepaymDay;
	}

	/**
	 * @param 已出还款日
	 */
	public void setIssuedRepaymDay(String issuedRepaymDay) {
		this.issuedRepaymDay = issuedRepaymDay;
	}

	/**
	 * @return 已出账单年月
	 */
	public String getIssuedBillYearMonth() {
		return this.issuedBillYearMonth;
	}

	/**
	 * @param 已出账单年月
	 */
	public void setIssuedBillYearMonth(String issuedBillYearMonth) {
		this.issuedBillYearMonth = issuedBillYearMonth;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getGetCreditCardAcctInfoResponseEntityMap() {

		Map<String, Object> getCreditCardAcctInfoResponseEntityMap = new HashMap<String, Object>();
		getCreditCardAcctInfoResponseEntityMap.put("header", this.getGetCreditCardAcctInfoResponseEntityHeaderMap());
		getCreditCardAcctInfoResponseEntityMap.put("body", this.getGetCreditCardAcctInfoResponseEntityBodyMap());
		return getCreditCardAcctInfoResponseEntityMap;
	}

	/**
	 * @返回报文头Map报文格式
	 */
	public Map<String, Object> getGetCreditCardAcctInfoResponseEntityHeaderMap() {

		return super.getRespEntityMap();
	}

	/**
	 * @返回报文体Map报文格式
	 */
	public Map<String, Object> getGetCreditCardAcctInfoResponseEntityBodyMap() {

		Map<String, Object> getCreditCardAcctInfoResponseEntityBodyMap = new HashMap<String, Object>();
		if (super.isNotEmpty(this.errorCode)) {
			// 错误码
			getCreditCardAcctInfoResponseEntityBodyMap.put("errorCode", this.errorCode);
		}
		if (super.isNotEmpty(this.errorMsg)) {
			// 错误信息
			getCreditCardAcctInfoResponseEntityBodyMap.put("errorMsg", this.errorMsg);
		}
		if (super.isNotEmpty(this.nonceStr)) {
			// 随机字符串
			getCreditCardAcctInfoResponseEntityBodyMap.put("nonceStr", this.nonceStr);
		}
		if (super.isNotEmpty(this.acctStatus)) {
			// 账户状态
			getCreditCardAcctInfoResponseEntityBodyMap.put("acctStatus", this.acctStatus);
		}
		if (super.isNotEmpty(this.outstdBillAmt)) {
			// 未出账单金额
			getCreditCardAcctInfoResponseEntityBodyMap.put("outstdBillAmt", this.outstdBillAmt);
		}
		if (super.isNotEmpty(this.outstdBillStartDay)) {
			// 未出账单开始日
			getCreditCardAcctInfoResponseEntityBodyMap.put("outstdBillStartDay", this.outstdBillStartDay);
		}
		if (super.isNotEmpty(this.outstdBillEndDay)) {
			// 未出账单结束日
			getCreditCardAcctInfoResponseEntityBodyMap.put("outstdBillEndDay", this.outstdBillEndDay);
		}
		if (super.isNotEmpty(this.outstdBillYearMonth)) {
			// 未出账单年月
			getCreditCardAcctInfoResponseEntityBodyMap.put("outstdBillYearMonth", this.outstdBillYearMonth);
		}
		if (super.isNotEmpty(this.sbrtAmt)) {
			// 应还金额
			getCreditCardAcctInfoResponseEntityBodyMap.put("sbrtAmt", this.sbrtAmt);
		}
		if (super.isNotEmpty(this.issuedRepaymDay)) {
			// 已出还款日
			getCreditCardAcctInfoResponseEntityBodyMap.put("issuedRepaymDay", this.issuedRepaymDay);
		}
		if (super.isNotEmpty(this.issuedBillYearMonth)) {
			// 已出账单年月
			getCreditCardAcctInfoResponseEntityBodyMap.put("issuedBillYearMonth", this.issuedBillYearMonth);
		}
		return getCreditCardAcctInfoResponseEntityBodyMap;
	}

	/**
	 * @Map报文
	 */
	public void setGetCreditCardAcctInfoResponseEntityMap(Map<String, Object> getCreditCardAcctInfoResponseEntityMap) {

        this.setGetCreditCardAcctInfoResponseEntityHeaderMap((Map<String, Object>) getCreditCardAcctInfoResponseEntityMap.get("header"));
        this.setGetCreditCardAcctInfoResponseEntityBodyMap((Map<String, Object>) getCreditCardAcctInfoResponseEntityMap.get("body"));
	}

	/**
	 * @报文头Map报文
	 */
	public void setGetCreditCardAcctInfoResponseEntityHeaderMap(Map<String, Object> getCreditCardAcctInfoResponseEntityHeaderMap) {

        super.setRespEntityMap(getCreditCardAcctInfoResponseEntityHeaderMap);
	}

	/**
	 * @报文体Map报文
	 */
	public void setGetCreditCardAcctInfoResponseEntityBodyMap(Map<String, Object> getCreditCardAcctInfoResponseEntityBodyMap) {

		// 错误码
		if (super.isNotEmpty(getCreditCardAcctInfoResponseEntityBodyMap.get("errorCode"))) {
			this.errorCode = objToString(getCreditCardAcctInfoResponseEntityBodyMap.get("errorCode"));
		}

		// 错误信息
		if (super.isNotEmpty(getCreditCardAcctInfoResponseEntityBodyMap.get("errorMsg"))) {
			this.errorMsg = objToString(getCreditCardAcctInfoResponseEntityBodyMap.get("errorMsg"));
		}

		// 随机字符串
		if (super.isNotEmpty(getCreditCardAcctInfoResponseEntityBodyMap.get("nonceStr"))) {
			this.nonceStr = objToString(getCreditCardAcctInfoResponseEntityBodyMap.get("nonceStr"));
		}

		// 账户状态
		if (super.isNotEmpty(getCreditCardAcctInfoResponseEntityBodyMap.get("acctStatus"))) {
			this.acctStatus = objToString(getCreditCardAcctInfoResponseEntityBodyMap.get("acctStatus"));
		}

		// 未出账单金额
		if (super.isNotEmpty(getCreditCardAcctInfoResponseEntityBodyMap.get("outstdBillAmt"))) {
			this.outstdBillAmt = objToString(getCreditCardAcctInfoResponseEntityBodyMap.get("outstdBillAmt"));
		}

		// 未出账单开始日
		if (super.isNotEmpty(getCreditCardAcctInfoResponseEntityBodyMap.get("outstdBillStartDay"))) {
			this.outstdBillStartDay = objToString(getCreditCardAcctInfoResponseEntityBodyMap.get("outstdBillStartDay"));
		}

		// 未出账单结束日
		if (super.isNotEmpty(getCreditCardAcctInfoResponseEntityBodyMap.get("outstdBillEndDay"))) {
			this.outstdBillEndDay = objToString(getCreditCardAcctInfoResponseEntityBodyMap.get("outstdBillEndDay"));
		}

		// 未出账单年月
		if (super.isNotEmpty(getCreditCardAcctInfoResponseEntityBodyMap.get("outstdBillYearMonth"))) {
			this.outstdBillYearMonth = objToString(getCreditCardAcctInfoResponseEntityBodyMap.get("outstdBillYearMonth"));
		}

		// 应还金额
		if (super.isNotEmpty(getCreditCardAcctInfoResponseEntityBodyMap.get("sbrtAmt"))) {
			this.sbrtAmt = objToString(getCreditCardAcctInfoResponseEntityBodyMap.get("sbrtAmt"));
		}

		// 已出还款日
		if (super.isNotEmpty(getCreditCardAcctInfoResponseEntityBodyMap.get("issuedRepaymDay"))) {
			this.issuedRepaymDay = objToString(getCreditCardAcctInfoResponseEntityBodyMap.get("issuedRepaymDay"));
		}

		// 已出账单年月
		if (super.isNotEmpty(getCreditCardAcctInfoResponseEntityBodyMap.get("issuedBillYearMonth"))) {
			this.issuedBillYearMonth = objToString(getCreditCardAcctInfoResponseEntityBodyMap.get("issuedBillYearMonth"));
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
		if (this.isEmpty(this.acctStatus)) {
			super.setMessage("该请求参数acctStatus为空！");
			return false;
		}
		if (this.isEmpty(this.outstdBillAmt)) {
			super.setMessage("该请求参数outstdBillAmt为空！");
			return false;
		}
		if (this.isEmpty(this.outstdBillStartDay)) {
			super.setMessage("该请求参数outstdBillStartDay为空！");
			return false;
		}
		if (this.isEmpty(this.outstdBillEndDay)) {
			super.setMessage("该请求参数outstdBillEndDay为空！");
			return false;
		}
		if (this.isEmpty(this.outstdBillYearMonth)) {
			super.setMessage("该请求参数outstdBillYearMonth为空！");
			return false;
		}
		if (this.isEmpty(this.sbrtAmt)) {
			super.setMessage("该请求参数sbrtAmt为空！");
			return false;
		}
		if (this.isEmpty(this.issuedRepaymDay)) {
			super.setMessage("该请求参数issuedRepaymDay为空！");
			return false;
		}
		if (this.isEmpty(this.issuedBillYearMonth)) {
			super.setMessage("该请求参数issuedBillYearMonth为空！");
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
		if(super.isNotEmpty(acctStatus)) {
			sb.append("&acctStatus=" + acctStatus);
		}
		if(super.isNotEmpty(errorCode)) {
			sb.append("&errorCode=" + errorCode);
		}
		if(super.isNotEmpty(errorMsg)) {
			sb.append("&errorMsg=" + errorMsg);
		}
		if(super.isNotEmpty(issuedBillYearMonth)) {
			sb.append("&issuedBillYearMonth=" + issuedBillYearMonth);
		}
		if(super.isNotEmpty(issuedRepaymDay)) {
			sb.append("&issuedRepaymDay=" + issuedRepaymDay);
		}
		if(super.isNotEmpty(nonceStr)) {
			sb.append("&nonceStr=" + nonceStr);
		}
		if(super.isNotEmpty(outstdBillAmt)) {
			sb.append("&outstdBillAmt=" + outstdBillAmt);
		}
		if(super.isNotEmpty(outstdBillEndDay)) {
			sb.append("&outstdBillEndDay=" + outstdBillEndDay);
		}
		if(super.isNotEmpty(outstdBillStartDay)) {
			sb.append("&outstdBillStartDay=" + outstdBillStartDay);
		}
		if(super.isNotEmpty(outstdBillYearMonth)) {
			sb.append("&outstdBillYearMonth=" + outstdBillYearMonth);
		}
		if(super.isNotEmpty(sbrtAmt)) {
			sb.append("&sbrtAmt=" + sbrtAmt);
		}
		String value = sb.toString();
		value = value.substring(1);
		return value;
	}

}
