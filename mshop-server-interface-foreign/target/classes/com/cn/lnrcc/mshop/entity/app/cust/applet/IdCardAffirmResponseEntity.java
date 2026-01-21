package com.cn.lnrcc.mshop.entity.app.cust.applet;

import java.util.HashMap;
import java.util.Map;

import com.cn.lnrcc.mshop.entity.BaseRespEntity;
/** 身份证确认应答报文 */
public class IdCardAffirmResponseEntity extends BaseRespEntity {

	/** 错误码 */
	private String errorCode = null;

	/** 错误信息 */
	private String errorMsg = null;

	/** 随机字符串 */
	private String nonceStr = null;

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
	 * 返回Map报文格式
	 */
	public Map<String, Object> getIdCardAffirmResponseEntityMap() {

		Map<String, Object> idCardAffirmResponseEntityMap = new HashMap<String, Object>();
		idCardAffirmResponseEntityMap.put("header", this.getIdCardAffirmResponseEntityHeaderMap());
		idCardAffirmResponseEntityMap.put("body", this.getIdCardAffirmResponseEntityBodyMap());
		return idCardAffirmResponseEntityMap;
	}

	/**
	 * @返回报文头Map报文格式
	 */
	public Map<String, Object> getIdCardAffirmResponseEntityHeaderMap() {

		return super.getRespEntityMap();
	}

	/**
	 * @返回报文体Map报文格式
	 */
	public Map<String, Object> getIdCardAffirmResponseEntityBodyMap() {

		Map<String, Object> idCardAffirmResponseEntityBodyMap = new HashMap<String, Object>();
		if (super.isNotEmpty(this.errorCode)) {
			// 错误码
			idCardAffirmResponseEntityBodyMap.put("errorCode", this.errorCode);
		}
		if (super.isNotEmpty(this.errorMsg)) {
			// 错误信息
			idCardAffirmResponseEntityBodyMap.put("errorMsg", this.errorMsg);
		}
		if (super.isNotEmpty(this.nonceStr)) {
			// 随机字符串
			idCardAffirmResponseEntityBodyMap.put("nonceStr", this.nonceStr);
		}
		return idCardAffirmResponseEntityBodyMap;
	}

	/**
	 * @Map报文
	 */
	public void setIdCardAffirmResponseEntityMap(Map<String, Object> idCardAffirmResponseEntityMap) {

        this.setIdCardAffirmResponseEntityHeaderMap((Map<String, Object>) idCardAffirmResponseEntityMap.get("header"));
        this.setIdCardAffirmResponseEntityBodyMap((Map<String, Object>) idCardAffirmResponseEntityMap.get("body"));
	}

	/**
	 * @报文头Map报文
	 */
	public void setIdCardAffirmResponseEntityHeaderMap(Map<String, Object> idCardAffirmResponseEntityHeaderMap) {

        super.setRespEntityMap(idCardAffirmResponseEntityHeaderMap);
	}

	/**
	 * @报文体Map报文
	 */
	public void setIdCardAffirmResponseEntityBodyMap(Map<String, Object> idCardAffirmResponseEntityBodyMap) {

		// 错误码
		if (super.isNotEmpty(idCardAffirmResponseEntityBodyMap.get("errorCode"))) {
			this.errorCode = objToString(idCardAffirmResponseEntityBodyMap.get("errorCode"));
		}

		// 错误信息
		if (super.isNotEmpty(idCardAffirmResponseEntityBodyMap.get("errorMsg"))) {
			this.errorMsg = objToString(idCardAffirmResponseEntityBodyMap.get("errorMsg"));
		}

		// 随机字符串
		if (super.isNotEmpty(idCardAffirmResponseEntityBodyMap.get("nonceStr"))) {
			this.nonceStr = objToString(idCardAffirmResponseEntityBodyMap.get("nonceStr"));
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
		if (this.isNotEmpty(this.nonceStr) && this.nonceStr.length() > 32) {
			super.setMessage("该请求参数nonceStr:[" + this.nonceStr + "]超过规定最大长度（32位）！");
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
