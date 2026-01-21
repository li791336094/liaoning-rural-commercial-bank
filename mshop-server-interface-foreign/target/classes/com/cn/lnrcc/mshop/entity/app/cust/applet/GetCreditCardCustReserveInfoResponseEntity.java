package com.cn.lnrcc.mshop.entity.app.cust.applet;

import java.util.HashMap;
import java.util.Map;

import com.cn.lnrcc.mshop.entity.BaseRespEntity;
/** 获取信用卡客户预留信息应答报文 */
public class GetCreditCardCustReserveInfoResponseEntity extends BaseRespEntity {

	/** 错误码 */
	private String errorCode = null;

	/** 错误信息 */
	private String errorMsg = null;

	/** 随机字符串 */
	private String nonceStr = null;

	/** 手机号 */
	private String phone = null;

	/** 手机号TokenId */
	private String phoneTokenId = null;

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
	 * @return 手机号
	 */
	public String getPhone() {
		return this.phone;
	}

	/**
	 * @param 手机号
	 */
	public void setPhone(String phone) {
		this.phone = phone;
	}

	/**
	 * @return 手机号TokenId
	 */
	public String getPhoneTokenId() {
		return this.phoneTokenId;
	}

	/**
	 * @param 手机号TokenId
	 */
	public void setPhoneTokenId(String phoneTokenId) {
		this.phoneTokenId = phoneTokenId;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getGetCreditCardCustReserveInfoResponseEntityMap() {

		Map<String, Object> getCreditCardCustReserveInfoResponseEntityMap = new HashMap<String, Object>();
		getCreditCardCustReserveInfoResponseEntityMap.put("header", this.getGetCreditCardCustReserveInfoResponseEntityHeaderMap());
		getCreditCardCustReserveInfoResponseEntityMap.put("body", this.getGetCreditCardCustReserveInfoResponseEntityBodyMap());
		return getCreditCardCustReserveInfoResponseEntityMap;
	}

	/**
	 * @返回报文头Map报文格式
	 */
	public Map<String, Object> getGetCreditCardCustReserveInfoResponseEntityHeaderMap() {

		return super.getRespEntityMap();
	}

	/**
	 * @返回报文体Map报文格式
	 */
	public Map<String, Object> getGetCreditCardCustReserveInfoResponseEntityBodyMap() {

		Map<String, Object> getCreditCardCustReserveInfoResponseEntityBodyMap = new HashMap<String, Object>();
		if (super.isNotEmpty(this.errorCode)) {
			// 错误码
			getCreditCardCustReserveInfoResponseEntityBodyMap.put("errorCode", this.errorCode);
		}
		if (super.isNotEmpty(this.errorMsg)) {
			// 错误信息
			getCreditCardCustReserveInfoResponseEntityBodyMap.put("errorMsg", this.errorMsg);
		}
		if (super.isNotEmpty(this.nonceStr)) {
			// 随机字符串
			getCreditCardCustReserveInfoResponseEntityBodyMap.put("nonceStr", this.nonceStr);
		}
		if (super.isNotEmpty(this.phone)) {
			// 手机号
			getCreditCardCustReserveInfoResponseEntityBodyMap.put("phone", this.phone);
		}
		if (super.isNotEmpty(this.phoneTokenId)) {
			// 手机号TokenId
			getCreditCardCustReserveInfoResponseEntityBodyMap.put("phoneTokenId", this.phoneTokenId);
		}
		return getCreditCardCustReserveInfoResponseEntityBodyMap;
	}

	/**
	 * @Map报文
	 */
	public void setGetCreditCardCustReserveInfoResponseEntityMap(Map<String, Object> getCreditCardCustReserveInfoResponseEntityMap) {

        this.setGetCreditCardCustReserveInfoResponseEntityHeaderMap((Map<String, Object>) getCreditCardCustReserveInfoResponseEntityMap.get("header"));
        this.setGetCreditCardCustReserveInfoResponseEntityBodyMap((Map<String, Object>) getCreditCardCustReserveInfoResponseEntityMap.get("body"));
	}

	/**
	 * @报文头Map报文
	 */
	public void setGetCreditCardCustReserveInfoResponseEntityHeaderMap(Map<String, Object> getCreditCardCustReserveInfoResponseEntityHeaderMap) {

        super.setRespEntityMap(getCreditCardCustReserveInfoResponseEntityHeaderMap);
	}

	/**
	 * @报文体Map报文
	 */
	public void setGetCreditCardCustReserveInfoResponseEntityBodyMap(Map<String, Object> getCreditCardCustReserveInfoResponseEntityBodyMap) {

		// 错误码
		if (super.isNotEmpty(getCreditCardCustReserveInfoResponseEntityBodyMap.get("errorCode"))) {
			this.errorCode = objToString(getCreditCardCustReserveInfoResponseEntityBodyMap.get("errorCode"));
		}

		// 错误信息
		if (super.isNotEmpty(getCreditCardCustReserveInfoResponseEntityBodyMap.get("errorMsg"))) {
			this.errorMsg = objToString(getCreditCardCustReserveInfoResponseEntityBodyMap.get("errorMsg"));
		}

		// 随机字符串
		if (super.isNotEmpty(getCreditCardCustReserveInfoResponseEntityBodyMap.get("nonceStr"))) {
			this.nonceStr = objToString(getCreditCardCustReserveInfoResponseEntityBodyMap.get("nonceStr"));
		}

		// 手机号
		if (super.isNotEmpty(getCreditCardCustReserveInfoResponseEntityBodyMap.get("phone"))) {
			this.phone = objToString(getCreditCardCustReserveInfoResponseEntityBodyMap.get("phone"));
		}

		// 手机号TokenId
		if (super.isNotEmpty(getCreditCardCustReserveInfoResponseEntityBodyMap.get("phoneTokenId"))) {
			this.phoneTokenId = objToString(getCreditCardCustReserveInfoResponseEntityBodyMap.get("phoneTokenId"));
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
		if (this.isEmpty(this.phone)) {
			super.setMessage("该请求参数phone为空！");
			return false;
		}
		if (this.isEmpty(this.phoneTokenId)) {
			super.setMessage("该请求参数phoneTokenId为空！");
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
		if (this.isNotEmpty(this.phone) && this.phone.length() > 11) {
			super.setMessage("该请求参数phone:[" + this.phone + "]超过规定最大长度（11位）！");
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
		if(super.isNotEmpty(phone)) {
			sb.append("&phone=" + phone);
		}
		if(super.isNotEmpty(phoneTokenId)) {
			sb.append("&phoneTokenId=" + phoneTokenId);
		}
		String value = sb.toString();
		value = value.substring(1);
		return value;
	}

}
