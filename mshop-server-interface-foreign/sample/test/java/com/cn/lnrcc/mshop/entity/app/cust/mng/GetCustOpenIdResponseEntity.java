package com.cn.lnrcc.mshop.entity.app.cust.mng;

import java.util.HashMap;
import java.util.Map;

import com.cn.lnrcc.mshop.entity.BaseRespEntity;
/** 获取客户OPENID应答报文 */
public class GetCustOpenIdResponseEntity extends BaseRespEntity {

	/** 返回状态码 */
	private String errorCode = null;

	/** 业务状态码 */
	private String errorMsg = null;

	/** 随机字符串 */
	private String nonceStr = null;

	/** 客户OPENID */
	private String custOpenId = null;

	/** 客户SESSIONKEY */
	private String custSessionKey = null;

	/**
	 * @return 返回状态码
	 */
	public String getErrorCode() {
		return this.errorCode;
	}

	/**
	 * @param 返回状态码
	 */
	public void setErrorCode(String errorCode) {
		this.errorCode = errorCode;
	}

	/**
	 * @return 业务状态码
	 */
	public String getErrorMsg() {
		return this.errorMsg;
	}

	/**
	 * @param 业务状态码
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
	 * @return 客户SESSIONKEY
	 */
	public String getCustSessionKey() {
		return this.custSessionKey;
	}

	/**
	 * @param 客户SESSIONKEY
	 */
	public void setCustSessionKey(String custSessionKey) {
		this.custSessionKey = custSessionKey;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getGetCustOpenIdResponseEntityMap() {

		Map<String, Object> getCustOpenIdResponseEntityMap = new HashMap<String, Object>();
		getCustOpenIdResponseEntityMap.put("header", this.getGetCustOpenIdResponseEntityHeaderMap());
		getCustOpenIdResponseEntityMap.put("body", this.getGetCustOpenIdResponseEntityBodyMap());
		return getCustOpenIdResponseEntityMap;
	}

	/**
	 * @返回报文头Map报文格式
	 */
	public Map<String, Object> getGetCustOpenIdResponseEntityHeaderMap() {

		return super.getRespEntityMap();
	}

	/**
	 * @返回报文体Map报文格式
	 */
	public Map<String, Object> getGetCustOpenIdResponseEntityBodyMap() {

		Map<String, Object> getCustOpenIdResponseEntityBodyMap = new HashMap<String, Object>();
		if (super.isNotEmpty(this.errorCode)) {
			// 返回状态码
			getCustOpenIdResponseEntityBodyMap.put("errorCode", this.errorCode);
		}
		if (super.isNotEmpty(this.errorMsg)) {
			// 业务状态码
			getCustOpenIdResponseEntityBodyMap.put("errorMsg", this.errorMsg);
		}
		if (super.isNotEmpty(this.nonceStr)) {
			// 随机字符串
			getCustOpenIdResponseEntityBodyMap.put("nonceStr", this.nonceStr);
		}
		if (super.isNotEmpty(this.custOpenId)) {
			// 客户OPENID
			getCustOpenIdResponseEntityBodyMap.put("custOpenId", this.custOpenId);
		}
		if (super.isNotEmpty(this.custSessionKey)) {
			// 客户SESSIONKEY
			getCustOpenIdResponseEntityBodyMap.put("custSessionKey", this.custSessionKey);
		}
		return getCustOpenIdResponseEntityBodyMap;
	}

	/**
	 * @Map报文
	 */
	public void setGetCustOpenIdResponseEntityMap(Map<String, Object> getCustOpenIdResponseEntityMap) {

        this.setGetCustOpenIdResponseEntityHeaderMap((Map<String, Object>) getCustOpenIdResponseEntityMap.get("header"));
        this.setGetCustOpenIdResponseEntityBodyMap((Map<String, Object>) getCustOpenIdResponseEntityMap.get("body"));
	}

	/**
	 * @报文头Map报文
	 */
	public void setGetCustOpenIdResponseEntityHeaderMap(Map<String, Object> getCustOpenIdResponseEntityHeaderMap) {

        super.setRespEntityMap(getCustOpenIdResponseEntityHeaderMap);
	}

	/**
	 * @报文体Map报文
	 */
	public void setGetCustOpenIdResponseEntityBodyMap(Map<String, Object> getCustOpenIdResponseEntityBodyMap) {

		// 返回状态码
		if (super.isNotEmpty(getCustOpenIdResponseEntityBodyMap.get("errorCode"))) {
			this.errorCode = objToString(getCustOpenIdResponseEntityBodyMap.get("errorCode"));
		}

		// 业务状态码
		if (super.isNotEmpty(getCustOpenIdResponseEntityBodyMap.get("errorMsg"))) {
			this.errorMsg = objToString(getCustOpenIdResponseEntityBodyMap.get("errorMsg"));
		}

		// 随机字符串
		if (super.isNotEmpty(getCustOpenIdResponseEntityBodyMap.get("nonceStr"))) {
			this.nonceStr = objToString(getCustOpenIdResponseEntityBodyMap.get("nonceStr"));
		}

		// 客户OPENID
		if (super.isNotEmpty(getCustOpenIdResponseEntityBodyMap.get("custOpenId"))) {
			this.custOpenId = objToString(getCustOpenIdResponseEntityBodyMap.get("custOpenId"));
		}

		// 客户SESSIONKEY
		if (super.isNotEmpty(getCustOpenIdResponseEntityBodyMap.get("custSessionKey"))) {
			this.custSessionKey = objToString(getCustOpenIdResponseEntityBodyMap.get("custSessionKey"));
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
		if (this.isEmpty(this.custSessionKey)) {
			super.setMessage("该请求参数custSessionKey为空！");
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
		if(super.isNotEmpty(custSessionKey)) {
			sb.append("&custSessionKey=" + custSessionKey);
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
