package com.cn.lnrcc.mshop.entity.app.cust.applet;

import java.util.HashMap;
import java.util.Map;

import com.cn.lnrcc.mshop.entity.BaseRespEntity;
/** 获取客户卡号随机TOKEN应答报文 */
public class GetCustCardNoRandomTokenResponseEntity extends BaseRespEntity {

	/** 错误码 */
	private String errorCode = null;

	/** 错误信息 */
	private String errorMsg = null;

	/** 随机字符串 */
	private String nonceStr = null;

	/** 签约卡号随机ID */
	private String signCardNoRandomId = null;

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
	 * @return 签约卡号随机ID
	 */
	public String getSignCardNoRandomId() {
		return this.signCardNoRandomId;
	}

	/**
	 * @param 签约卡号随机ID
	 */
	public void setSignCardNoRandomId(String signCardNoRandomId) {
		this.signCardNoRandomId = signCardNoRandomId;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getGetCustCardNoRandomTokenResponseEntityMap() {

		Map<String, Object> getCustCardNoRandomTokenResponseEntityMap = new HashMap<String, Object>();
		getCustCardNoRandomTokenResponseEntityMap.put("header", this.getGetCustCardNoRandomTokenResponseEntityHeaderMap());
		getCustCardNoRandomTokenResponseEntityMap.put("body", this.getGetCustCardNoRandomTokenResponseEntityBodyMap());
		return getCustCardNoRandomTokenResponseEntityMap;
	}

	/**
	 * @返回报文头Map报文格式
	 */
	public Map<String, Object> getGetCustCardNoRandomTokenResponseEntityHeaderMap() {

		return super.getRespEntityMap();
	}

	/**
	 * @返回报文体Map报文格式
	 */
	public Map<String, Object> getGetCustCardNoRandomTokenResponseEntityBodyMap() {

		Map<String, Object> getCustCardNoRandomTokenResponseEntityBodyMap = new HashMap<String, Object>();
		if (super.isNotEmpty(this.errorCode)) {
			// 错误码
			getCustCardNoRandomTokenResponseEntityBodyMap.put("errorCode", this.errorCode);
		}
		if (super.isNotEmpty(this.errorMsg)) {
			// 错误信息
			getCustCardNoRandomTokenResponseEntityBodyMap.put("errorMsg", this.errorMsg);
		}
		if (super.isNotEmpty(this.nonceStr)) {
			// 随机字符串
			getCustCardNoRandomTokenResponseEntityBodyMap.put("nonceStr", this.nonceStr);
		}
		if (super.isNotEmpty(this.signCardNoRandomId)) {
			// 签约卡号随机ID
			getCustCardNoRandomTokenResponseEntityBodyMap.put("signCardNoRandomId", this.signCardNoRandomId);
		}
		return getCustCardNoRandomTokenResponseEntityBodyMap;
	}

	/**
	 * @Map报文
	 */
	public void setGetCustCardNoRandomTokenResponseEntityMap(Map<String, Object> getCustCardNoRandomTokenResponseEntityMap) {

        this.setGetCustCardNoRandomTokenResponseEntityHeaderMap((Map<String, Object>) getCustCardNoRandomTokenResponseEntityMap.get("header"));
        this.setGetCustCardNoRandomTokenResponseEntityBodyMap((Map<String, Object>) getCustCardNoRandomTokenResponseEntityMap.get("body"));
	}

	/**
	 * @报文头Map报文
	 */
	public void setGetCustCardNoRandomTokenResponseEntityHeaderMap(Map<String, Object> getCustCardNoRandomTokenResponseEntityHeaderMap) {

        super.setRespEntityMap(getCustCardNoRandomTokenResponseEntityHeaderMap);
	}

	/**
	 * @报文体Map报文
	 */
	public void setGetCustCardNoRandomTokenResponseEntityBodyMap(Map<String, Object> getCustCardNoRandomTokenResponseEntityBodyMap) {

		// 错误码
		if (super.isNotEmpty(getCustCardNoRandomTokenResponseEntityBodyMap.get("errorCode"))) {
			this.errorCode = objToString(getCustCardNoRandomTokenResponseEntityBodyMap.get("errorCode"));
		}

		// 错误信息
		if (super.isNotEmpty(getCustCardNoRandomTokenResponseEntityBodyMap.get("errorMsg"))) {
			this.errorMsg = objToString(getCustCardNoRandomTokenResponseEntityBodyMap.get("errorMsg"));
		}

		// 随机字符串
		if (super.isNotEmpty(getCustCardNoRandomTokenResponseEntityBodyMap.get("nonceStr"))) {
			this.nonceStr = objToString(getCustCardNoRandomTokenResponseEntityBodyMap.get("nonceStr"));
		}

		// 签约卡号随机ID
		if (super.isNotEmpty(getCustCardNoRandomTokenResponseEntityBodyMap.get("signCardNoRandomId"))) {
			this.signCardNoRandomId = objToString(getCustCardNoRandomTokenResponseEntityBodyMap.get("signCardNoRandomId"));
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
		if (this.isEmpty(this.signCardNoRandomId)) {
			super.setMessage("该请求参数signCardNoRandomId为空！");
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
		if (this.isNotEmpty(this.signCardNoRandomId) && this.signCardNoRandomId.length() > 32) {
			super.setMessage("该请求参数signCardNoRandomId:[" + this.signCardNoRandomId + "]超过规定最大长度（32位）！");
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
		if(super.isNotEmpty(signCardNoRandomId)) {
			sb.append("&signCardNoRandomId=" + signCardNoRandomId);
		}
		String value = sb.toString();
		value = value.substring(1);
		return value;
	}

}
