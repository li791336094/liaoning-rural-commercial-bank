package com.cn.lnrcc.mshop.entity.app.cust.applet;

import java.util.HashMap;
import java.util.Map;

import com.cn.lnrcc.mshop.entity.BaseRespEntity;
/** 获取地图加密签名应答报文 */
public class GetMapSecretKeySignResponseEntity extends BaseRespEntity {

	/** 错误码 */
	private String errorCode = null;

	/** 错误信息 */
	private String errorMsg = null;

	/** 随机字符串 */
	private String nonceStr = null;

	/** 地图加密签名 */
	private String sign = null;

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
	 * @return 地图加密签名
	 */
	public String getSign() {
		return this.sign;
	}

	/**
	 * @param 地图加密签名
	 */
	public void setSign(String sign) {
		this.sign = sign;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getGetMapSecretKeySignResponseEntityMap() {

		Map<String, Object> getMapSecretKeySignResponseEntityMap = new HashMap<String, Object>();
		getMapSecretKeySignResponseEntityMap.put("header", this.getGetMapSecretKeySignResponseEntityHeaderMap());
		getMapSecretKeySignResponseEntityMap.put("body", this.getGetMapSecretKeySignResponseEntityBodyMap());
		return getMapSecretKeySignResponseEntityMap;
	}

	/**
	 * @返回报文头Map报文格式
	 */
	public Map<String, Object> getGetMapSecretKeySignResponseEntityHeaderMap() {

		return super.getRespEntityMap();
	}

	/**
	 * @返回报文体Map报文格式
	 */
	public Map<String, Object> getGetMapSecretKeySignResponseEntityBodyMap() {

		Map<String, Object> getMapSecretKeySignResponseEntityBodyMap = new HashMap<String, Object>();
		if (super.isNotEmpty(this.errorCode)) {
			// 错误码
			getMapSecretKeySignResponseEntityBodyMap.put("errorCode", this.errorCode);
		}
		if (super.isNotEmpty(this.errorMsg)) {
			// 错误信息
			getMapSecretKeySignResponseEntityBodyMap.put("errorMsg", this.errorMsg);
		}
		if (super.isNotEmpty(this.nonceStr)) {
			// 随机字符串
			getMapSecretKeySignResponseEntityBodyMap.put("nonceStr", this.nonceStr);
		}
		if (super.isNotEmpty(this.sign)) {
			// 地图加密签名
			getMapSecretKeySignResponseEntityBodyMap.put("sign", this.sign);
		}
		return getMapSecretKeySignResponseEntityBodyMap;
	}

	/**
	 * @Map报文
	 */
	public void setGetMapSecretKeySignResponseEntityMap(Map<String, Object> getMapSecretKeySignResponseEntityMap) {

        this.setGetMapSecretKeySignResponseEntityHeaderMap((Map<String, Object>) getMapSecretKeySignResponseEntityMap.get("header"));
        this.setGetMapSecretKeySignResponseEntityBodyMap((Map<String, Object>) getMapSecretKeySignResponseEntityMap.get("body"));
	}

	/**
	 * @报文头Map报文
	 */
	public void setGetMapSecretKeySignResponseEntityHeaderMap(Map<String, Object> getMapSecretKeySignResponseEntityHeaderMap) {

        super.setRespEntityMap(getMapSecretKeySignResponseEntityHeaderMap);
	}

	/**
	 * @报文体Map报文
	 */
	public void setGetMapSecretKeySignResponseEntityBodyMap(Map<String, Object> getMapSecretKeySignResponseEntityBodyMap) {

		// 错误码
		if (super.isNotEmpty(getMapSecretKeySignResponseEntityBodyMap.get("errorCode"))) {
			this.errorCode = objToString(getMapSecretKeySignResponseEntityBodyMap.get("errorCode"));
		}

		// 错误信息
		if (super.isNotEmpty(getMapSecretKeySignResponseEntityBodyMap.get("errorMsg"))) {
			this.errorMsg = objToString(getMapSecretKeySignResponseEntityBodyMap.get("errorMsg"));
		}

		// 随机字符串
		if (super.isNotEmpty(getMapSecretKeySignResponseEntityBodyMap.get("nonceStr"))) {
			this.nonceStr = objToString(getMapSecretKeySignResponseEntityBodyMap.get("nonceStr"));
		}

		// 地图加密签名
		if (super.isNotEmpty(getMapSecretKeySignResponseEntityBodyMap.get("sign"))) {
			this.sign = objToString(getMapSecretKeySignResponseEntityBodyMap.get("sign"));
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
		if (this.isEmpty(this.sign)) {
			super.setMessage("该请求参数sign为空！");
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
		if (this.isNotEmpty(this.sign) && this.sign.length() > 32) {
			super.setMessage("该请求参数sign:[" + this.sign + "]超过规定最大长度（32位）！");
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
		String value = sb.toString();
		value = value.substring(1);
		return value;
	}

}
