package com.cn.lnrcc.mshop.entity.app.cust.applet;

import java.util.HashMap;
import java.util.Map;

import com.cn.lnrcc.mshop.entity.BaseRespEntity;
/** 发送短信验证码应答报文 */
public class SendMsgCodeResponseEntity extends BaseRespEntity {

	/** 错误码 */
	private String errorCode = null;

	/** 错误信息 */
	private String errorMsg = null;

	/** 随机字符串 */
	private String nonceStr = null;

	/** 短信验证码唯一标识 */
	private String smsTokenId = null;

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
	 * @return 短信验证码唯一标识
	 */
	public String getSmsTokenId() {
		return this.smsTokenId;
	}

	/**
	 * @param 短信验证码唯一标识
	 */
	public void setSmsTokenId(String smsTokenId) {
		this.smsTokenId = smsTokenId;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getSendMsgCodeResponseEntityMap() {

		Map<String, Object> sendMsgCodeResponseEntityMap = new HashMap<String, Object>();
		sendMsgCodeResponseEntityMap.put("header", this.getSendMsgCodeResponseEntityHeaderMap());
		sendMsgCodeResponseEntityMap.put("body", this.getSendMsgCodeResponseEntityBodyMap());
		return sendMsgCodeResponseEntityMap;
	}

	/**
	 * @返回报文头Map报文格式
	 */
	public Map<String, Object> getSendMsgCodeResponseEntityHeaderMap() {

		return super.getRespEntityMap();
	}

	/**
	 * @返回报文体Map报文格式
	 */
	public Map<String, Object> getSendMsgCodeResponseEntityBodyMap() {

		Map<String, Object> sendMsgCodeResponseEntityBodyMap = new HashMap<String, Object>();
		if (super.isNotEmpty(this.errorCode)) {
			// 错误码
			sendMsgCodeResponseEntityBodyMap.put("errorCode", this.errorCode);
		}
		if (super.isNotEmpty(this.errorMsg)) {
			// 错误信息
			sendMsgCodeResponseEntityBodyMap.put("errorMsg", this.errorMsg);
		}
		if (super.isNotEmpty(this.nonceStr)) {
			// 随机字符串
			sendMsgCodeResponseEntityBodyMap.put("nonceStr", this.nonceStr);
		}
		if (super.isNotEmpty(this.smsTokenId)) {
			// 短信验证码唯一标识
			sendMsgCodeResponseEntityBodyMap.put("smsTokenId", this.smsTokenId);
		}
		return sendMsgCodeResponseEntityBodyMap;
	}

	/**
	 * @Map报文
	 */
	public void setSendMsgCodeResponseEntityMap(Map<String, Object> sendMsgCodeResponseEntityMap) {

        this.setSendMsgCodeResponseEntityHeaderMap((Map<String, Object>) sendMsgCodeResponseEntityMap.get("header"));
        this.setSendMsgCodeResponseEntityBodyMap((Map<String, Object>) sendMsgCodeResponseEntityMap.get("body"));
	}

	/**
	 * @报文头Map报文
	 */
	public void setSendMsgCodeResponseEntityHeaderMap(Map<String, Object> sendMsgCodeResponseEntityHeaderMap) {

        super.setRespEntityMap(sendMsgCodeResponseEntityHeaderMap);
	}

	/**
	 * @报文体Map报文
	 */
	public void setSendMsgCodeResponseEntityBodyMap(Map<String, Object> sendMsgCodeResponseEntityBodyMap) {

		// 错误码
		if (super.isNotEmpty(sendMsgCodeResponseEntityBodyMap.get("errorCode"))) {
			this.errorCode = objToString(sendMsgCodeResponseEntityBodyMap.get("errorCode"));
		}

		// 错误信息
		if (super.isNotEmpty(sendMsgCodeResponseEntityBodyMap.get("errorMsg"))) {
			this.errorMsg = objToString(sendMsgCodeResponseEntityBodyMap.get("errorMsg"));
		}

		// 随机字符串
		if (super.isNotEmpty(sendMsgCodeResponseEntityBodyMap.get("nonceStr"))) {
			this.nonceStr = objToString(sendMsgCodeResponseEntityBodyMap.get("nonceStr"));
		}

		// 短信验证码唯一标识
		if (super.isNotEmpty(sendMsgCodeResponseEntityBodyMap.get("smsTokenId"))) {
			this.smsTokenId = objToString(sendMsgCodeResponseEntityBodyMap.get("smsTokenId"));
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
		if (this.isEmpty(this.smsTokenId)) {
			super.setMessage("该请求参数smsTokenId为空！");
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
		if (this.isNotEmpty(this.smsTokenId) && this.smsTokenId.length() > 512) {
			super.setMessage("该请求参数smsTokenId:[" + this.smsTokenId + "]超过规定最大长度（512位）！");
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
		if(super.isNotEmpty(smsTokenId)) {
			sb.append("&smsTokenId=" + smsTokenId);
		}
		String value = sb.toString();
		value = value.substring(1);
		return value;
	}

}
