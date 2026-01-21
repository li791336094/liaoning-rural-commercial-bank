package com.cn.lnrcc.mshop.entity.app.xltl.applet;

import java.util.HashMap;
import java.util.Map;

import com.cn.lnrcc.mshop.entity.BaseRespEntity;
/** 解密客户手机号应答报文 */
public class DecryptCustPhoneResponseEntity extends BaseRespEntity {

	/** 错误码 */
	private String errorCode = null;

	/** 错误信息 */
	private String errorMsg = null;

	/** 随机字符串 */
	private String nonceStr = null;

	/** 客户OPENID */
	private String custOpenId = null;

	/** 手机号 */
	private String phone = null;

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
	 * @return 客户OPENID
	 */
	public String getCustOpenId() {
		return this.custOpenId;
	}

	/**
	 * @param 客户OPENID
	 */
	public void setCustOpenId(String custOpenId) {
		this.custOpenId = custOpenId;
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
	 * 返回Map报文格式
	 */
	public Map<String, Object> getDecryptCustPhoneResponseEntityMap() {

		Map<String, Object> decryptCustPhoneResponseEntityMap = new HashMap<String, Object>();
		decryptCustPhoneResponseEntityMap.put("header", this.getDecryptCustPhoneResponseEntityHeaderMap());
		decryptCustPhoneResponseEntityMap.put("body", this.getDecryptCustPhoneResponseEntityBodyMap());
		return decryptCustPhoneResponseEntityMap;
	}

	/**
	 * @返回报文头Map报文格式
	 */
	public Map<String, Object> getDecryptCustPhoneResponseEntityHeaderMap() {

		return super.getRespEntityMap();
	}

	/**
	 * @返回报文体Map报文格式
	 */
	public Map<String, Object> getDecryptCustPhoneResponseEntityBodyMap() {

		Map<String, Object> decryptCustPhoneResponseEntityBodyMap = new HashMap<String, Object>();
		if (super.isNotEmpty(this.errorCode)) {
			// 错误码
			decryptCustPhoneResponseEntityBodyMap.put("errorCode", this.errorCode);
		}
		if (super.isNotEmpty(this.errorMsg)) {
			// 错误信息
			decryptCustPhoneResponseEntityBodyMap.put("errorMsg", this.errorMsg);
		}
		if (super.isNotEmpty(this.nonceStr)) {
			// 随机字符串
			decryptCustPhoneResponseEntityBodyMap.put("nonceStr", this.nonceStr);
		}
		if (super.isNotEmpty(this.custOpenId)) {
			// 客户OPENID
			decryptCustPhoneResponseEntityBodyMap.put("custOpenId", this.custOpenId);
		}
		if (super.isNotEmpty(this.phone)) {
			// 手机号
			decryptCustPhoneResponseEntityBodyMap.put("phone", this.phone);
		}
		return decryptCustPhoneResponseEntityBodyMap;
	}

	/**
	 * @Map报文
	 */
	public void setDecryptCustPhoneResponseEntityMap(Map<String, Object> decryptCustPhoneResponseEntityMap) {

        this.setDecryptCustPhoneResponseEntityHeaderMap((Map<String, Object>) decryptCustPhoneResponseEntityMap.get("header"));
        this.setDecryptCustPhoneResponseEntityBodyMap((Map<String, Object>) decryptCustPhoneResponseEntityMap.get("body"));
	}

	/**
	 * @报文头Map报文
	 */
	public void setDecryptCustPhoneResponseEntityHeaderMap(Map<String, Object> decryptCustPhoneResponseEntityHeaderMap) {

        super.setRespEntityMap(decryptCustPhoneResponseEntityHeaderMap);
	}

	/**
	 * @报文体Map报文
	 */
	public void setDecryptCustPhoneResponseEntityBodyMap(Map<String, Object> decryptCustPhoneResponseEntityBodyMap) {

		// 错误码
		if (super.isNotEmpty(decryptCustPhoneResponseEntityBodyMap.get("errorCode"))) {
			this.errorCode = objToString(decryptCustPhoneResponseEntityBodyMap.get("errorCode"));
		}

		// 错误信息
		if (super.isNotEmpty(decryptCustPhoneResponseEntityBodyMap.get("errorMsg"))) {
			this.errorMsg = objToString(decryptCustPhoneResponseEntityBodyMap.get("errorMsg"));
		}

		// 随机字符串
		if (super.isNotEmpty(decryptCustPhoneResponseEntityBodyMap.get("nonceStr"))) {
			this.nonceStr = objToString(decryptCustPhoneResponseEntityBodyMap.get("nonceStr"));
		}

		// 客户OPENID
		if (super.isNotEmpty(decryptCustPhoneResponseEntityBodyMap.get("custOpenId"))) {
			this.custOpenId = objToString(decryptCustPhoneResponseEntityBodyMap.get("custOpenId"));
		}

		// 手机号
		if (super.isNotEmpty(decryptCustPhoneResponseEntityBodyMap.get("phone"))) {
			this.phone = objToString(decryptCustPhoneResponseEntityBodyMap.get("phone"));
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
		if (this.isEmpty(this.custOpenId)) {
			super.setMessage("该请求参数custOpenId为空！");
			return false;
		}
		if (this.isEmpty(this.phone)) {
			super.setMessage("该请求参数phone为空！");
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
		if(super.isNotEmpty(custOpenId)) {
			sb.append("&custOpenId=" + custOpenId);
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
		if(super.isNotEmpty(phone)) {
			sb.append("&phone=" + phone);
		}
		String value = sb.toString();
		value = value.substring(1);
		return value;
	}

}
