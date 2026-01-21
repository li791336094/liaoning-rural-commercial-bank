package com.cn.lnrcc.mshop.entity.app.cust.applet;

import java.util.HashMap;
import java.util.Map;

import com.cn.lnrcc.mshop.entity.BaseRespEntity;
/** 获取用户信息应答报文 */
public class GetUserInfoResponseEntity extends BaseRespEntity {

	/** 错误码 */
	private String errorCode = null;

	/** 错误信息 */
	private String errorMsg = null;

	/** 随机字符串 */
	private String nonceStr = null;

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
	public Map<String, Object> getGetUserInfoResponseEntityMap() {

		Map<String, Object> getUserInfoResponseEntityMap = new HashMap<String, Object>();
		getUserInfoResponseEntityMap.put("header", this.getGetUserInfoResponseEntityHeaderMap());
		getUserInfoResponseEntityMap.put("body", this.getGetUserInfoResponseEntityBodyMap());
		return getUserInfoResponseEntityMap;
	}

	/**
	 * @返回报文头Map报文格式
	 */
	public Map<String, Object> getGetUserInfoResponseEntityHeaderMap() {

		return super.getRespEntityMap();
	}

	/**
	 * @返回报文体Map报文格式
	 */
	public Map<String, Object> getGetUserInfoResponseEntityBodyMap() {

		Map<String, Object> getUserInfoResponseEntityBodyMap = new HashMap<String, Object>();
		if (super.isNotEmpty(this.errorCode)) {
			// 错误码
			getUserInfoResponseEntityBodyMap.put("errorCode", this.errorCode);
		}
		if (super.isNotEmpty(this.errorMsg)) {
			// 错误信息
			getUserInfoResponseEntityBodyMap.put("errorMsg", this.errorMsg);
		}
		if (super.isNotEmpty(this.nonceStr)) {
			// 随机字符串
			getUserInfoResponseEntityBodyMap.put("nonceStr", this.nonceStr);
		}
		if (super.isNotEmpty(this.phone)) {
			// 手机号
			getUserInfoResponseEntityBodyMap.put("phone", this.phone);
		}
		return getUserInfoResponseEntityBodyMap;
	}

	/**
	 * @Map报文
	 */
	public void setGetUserInfoResponseEntityMap(Map<String, Object> getUserInfoResponseEntityMap) {

        this.setGetUserInfoResponseEntityHeaderMap((Map<String, Object>) getUserInfoResponseEntityMap.get("header"));
        this.setGetUserInfoResponseEntityBodyMap((Map<String, Object>) getUserInfoResponseEntityMap.get("body"));
	}

	/**
	 * @报文头Map报文
	 */
	public void setGetUserInfoResponseEntityHeaderMap(Map<String, Object> getUserInfoResponseEntityHeaderMap) {

        super.setRespEntityMap(getUserInfoResponseEntityHeaderMap);
	}

	/**
	 * @报文体Map报文
	 */
	public void setGetUserInfoResponseEntityBodyMap(Map<String, Object> getUserInfoResponseEntityBodyMap) {

		// 错误码
		if (super.isNotEmpty(getUserInfoResponseEntityBodyMap.get("errorCode"))) {
			this.errorCode = objToString(getUserInfoResponseEntityBodyMap.get("errorCode"));
		}

		// 错误信息
		if (super.isNotEmpty(getUserInfoResponseEntityBodyMap.get("errorMsg"))) {
			this.errorMsg = objToString(getUserInfoResponseEntityBodyMap.get("errorMsg"));
		}

		// 随机字符串
		if (super.isNotEmpty(getUserInfoResponseEntityBodyMap.get("nonceStr"))) {
			this.nonceStr = objToString(getUserInfoResponseEntityBodyMap.get("nonceStr"));
		}

		// 手机号
		if (super.isNotEmpty(getUserInfoResponseEntityBodyMap.get("phone"))) {
			this.phone = objToString(getUserInfoResponseEntityBodyMap.get("phone"));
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
		if (this.isNotEmpty(this.phone) && this.phone.length() > 15) {
			super.setMessage("该请求参数phone:[" + this.phone + "]超过规定最大长度（15位）！");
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
		String value = sb.toString();
		value = value.substring(1);
		return value;
	}

}
