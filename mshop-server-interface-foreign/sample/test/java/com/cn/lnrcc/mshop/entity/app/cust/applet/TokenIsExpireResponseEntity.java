package com.cn.lnrcc.mshop.entity.app.cust.applet;

import java.util.HashMap;
import java.util.Map;

import com.cn.lnrcc.mshop.entity.BaseRespEntity;
/** Token是否过期(扫码加微和多平台绑卡等场景复用)应答报文 */
public class TokenIsExpireResponseEntity extends BaseRespEntity {

	/** 错误码 */
	private String errorCode = null;

	/** 错误信息 */
	private String errorMsg = null;

	/** 随机字符串 */
	private String nonceStr = null;

	/** 是否失效 */
	private String isExpire = null;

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
	 * @return 是否失效
	 */
	public String getIsExpire() {
		return this.isExpire;
	}

	/**
	 * @param 是否失效
	 */
	public void setIsExpire(String isExpire) {
		this.isExpire = isExpire;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getTokenIsExpireResponseEntityMap() {

		Map<String, Object> tokenIsExpireResponseEntityMap = new HashMap<String, Object>();
		tokenIsExpireResponseEntityMap.put("header", this.getTokenIsExpireResponseEntityHeaderMap());
		tokenIsExpireResponseEntityMap.put("body", this.getTokenIsExpireResponseEntityBodyMap());
		return tokenIsExpireResponseEntityMap;
	}

	/**
	 * @返回报文头Map报文格式
	 */
	public Map<String, Object> getTokenIsExpireResponseEntityHeaderMap() {

		return super.getRespEntityMap();
	}

	/**
	 * @返回报文体Map报文格式
	 */
	public Map<String, Object> getTokenIsExpireResponseEntityBodyMap() {

		Map<String, Object> tokenIsExpireResponseEntityBodyMap = new HashMap<String, Object>();
		if (super.isNotEmpty(this.errorCode)) {
			// 错误码
			tokenIsExpireResponseEntityBodyMap.put("errorCode", this.errorCode);
		}
		if (super.isNotEmpty(this.errorMsg)) {
			// 错误信息
			tokenIsExpireResponseEntityBodyMap.put("errorMsg", this.errorMsg);
		}
		if (super.isNotEmpty(this.nonceStr)) {
			// 随机字符串
			tokenIsExpireResponseEntityBodyMap.put("nonceStr", this.nonceStr);
		}
		if (super.isNotEmpty(this.isExpire)) {
			// 是否失效
			tokenIsExpireResponseEntityBodyMap.put("isExpire", this.isExpire);
		}
		return tokenIsExpireResponseEntityBodyMap;
	}

	/**
	 * @Map报文
	 */
	public void setTokenIsExpireResponseEntityMap(Map<String, Object> tokenIsExpireResponseEntityMap) {

        this.setTokenIsExpireResponseEntityHeaderMap((Map<String, Object>) tokenIsExpireResponseEntityMap.get("header"));
        this.setTokenIsExpireResponseEntityBodyMap((Map<String, Object>) tokenIsExpireResponseEntityMap.get("body"));
	}

	/**
	 * @报文头Map报文
	 */
	public void setTokenIsExpireResponseEntityHeaderMap(Map<String, Object> tokenIsExpireResponseEntityHeaderMap) {

        super.setRespEntityMap(tokenIsExpireResponseEntityHeaderMap);
	}

	/**
	 * @报文体Map报文
	 */
	public void setTokenIsExpireResponseEntityBodyMap(Map<String, Object> tokenIsExpireResponseEntityBodyMap) {

		// 错误码
		if (super.isNotEmpty(tokenIsExpireResponseEntityBodyMap.get("errorCode"))) {
			this.errorCode = objToString(tokenIsExpireResponseEntityBodyMap.get("errorCode"));
		}

		// 错误信息
		if (super.isNotEmpty(tokenIsExpireResponseEntityBodyMap.get("errorMsg"))) {
			this.errorMsg = objToString(tokenIsExpireResponseEntityBodyMap.get("errorMsg"));
		}

		// 随机字符串
		if (super.isNotEmpty(tokenIsExpireResponseEntityBodyMap.get("nonceStr"))) {
			this.nonceStr = objToString(tokenIsExpireResponseEntityBodyMap.get("nonceStr"));
		}

		// 是否失效
		if (super.isNotEmpty(tokenIsExpireResponseEntityBodyMap.get("isExpire"))) {
			this.isExpire = objToString(tokenIsExpireResponseEntityBodyMap.get("isExpire"));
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
		if (this.isEmpty(this.isExpire)) {
			super.setMessage("该请求参数isExpire为空！");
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
		if (this.isNotEmpty(this.isExpire) && this.isExpire.length() > 1) {
			super.setMessage("该请求参数isExpire:[" + this.isExpire + "]超过规定最大长度（1位）！");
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
		if(super.isNotEmpty(isExpire)) {
			sb.append("&isExpire=" + isExpire);
		}
		if(super.isNotEmpty(nonceStr)) {
			sb.append("&nonceStr=" + nonceStr);
		}
		String value = sb.toString();
		value = value.substring(1);
		return value;
	}

}
