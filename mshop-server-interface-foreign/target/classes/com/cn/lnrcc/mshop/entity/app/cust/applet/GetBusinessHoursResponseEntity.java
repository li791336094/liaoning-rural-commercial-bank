package com.cn.lnrcc.mshop.entity.app.cust.applet;

import java.util.HashMap;
import java.util.Map;

import com.cn.lnrcc.mshop.entity.BaseRespEntity;
/** 营业时间段查询应答报文 */
public class GetBusinessHoursResponseEntity extends BaseRespEntity {

	/** 错误码 */
	private String errorCode = null;

	/** 错误信息 */
	private String errorMsg = null;

	/** 随机字符串 */
	private String nonceStr = null;

	/** 开始营业时间 */
	private String startTime = null;

	/** 结束营业时间 */
	private String endTime = null;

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
	 * @return 开始营业时间
	 */
	public String getStartTime() {
		return this.startTime;
	}

	/**
	 * @param 开始营业时间
	 */
	public void setStartTime(String startTime) {
		this.startTime = startTime;
	}

	/**
	 * @return 结束营业时间
	 */
	public String getEndTime() {
		return this.endTime;
	}

	/**
	 * @param 结束营业时间
	 */
	public void setEndTime(String endTime) {
		this.endTime = endTime;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getGetBusinessHoursResponseEntityMap() {

		Map<String, Object> getBusinessHoursResponseEntityMap = new HashMap<String, Object>();
		getBusinessHoursResponseEntityMap.put("header", this.getGetBusinessHoursResponseEntityHeaderMap());
		getBusinessHoursResponseEntityMap.put("body", this.getGetBusinessHoursResponseEntityBodyMap());
		return getBusinessHoursResponseEntityMap;
	}

	/**
	 * @返回报文头Map报文格式
	 */
	public Map<String, Object> getGetBusinessHoursResponseEntityHeaderMap() {

		return super.getRespEntityMap();
	}

	/**
	 * @返回报文体Map报文格式
	 */
	public Map<String, Object> getGetBusinessHoursResponseEntityBodyMap() {

		Map<String, Object> getBusinessHoursResponseEntityBodyMap = new HashMap<String, Object>();
		if (super.isNotEmpty(this.errorCode)) {
			// 错误码
			getBusinessHoursResponseEntityBodyMap.put("errorCode", this.errorCode);
		}
		if (super.isNotEmpty(this.errorMsg)) {
			// 错误信息
			getBusinessHoursResponseEntityBodyMap.put("errorMsg", this.errorMsg);
		}
		if (super.isNotEmpty(this.nonceStr)) {
			// 随机字符串
			getBusinessHoursResponseEntityBodyMap.put("nonceStr", this.nonceStr);
		}
		if (super.isNotEmpty(this.startTime)) {
			// 开始营业时间
			getBusinessHoursResponseEntityBodyMap.put("startTime", this.startTime);
		}
		if (super.isNotEmpty(this.endTime)) {
			// 结束营业时间
			getBusinessHoursResponseEntityBodyMap.put("endTime", this.endTime);
		}
		return getBusinessHoursResponseEntityBodyMap;
	}

	/**
	 * @Map报文
	 */
	public void setGetBusinessHoursResponseEntityMap(Map<String, Object> getBusinessHoursResponseEntityMap) {

        this.setGetBusinessHoursResponseEntityHeaderMap((Map<String, Object>) getBusinessHoursResponseEntityMap.get("header"));
        this.setGetBusinessHoursResponseEntityBodyMap((Map<String, Object>) getBusinessHoursResponseEntityMap.get("body"));
	}

	/**
	 * @报文头Map报文
	 */
	public void setGetBusinessHoursResponseEntityHeaderMap(Map<String, Object> getBusinessHoursResponseEntityHeaderMap) {

        super.setRespEntityMap(getBusinessHoursResponseEntityHeaderMap);
	}

	/**
	 * @报文体Map报文
	 */
	public void setGetBusinessHoursResponseEntityBodyMap(Map<String, Object> getBusinessHoursResponseEntityBodyMap) {

		// 错误码
		if (super.isNotEmpty(getBusinessHoursResponseEntityBodyMap.get("errorCode"))) {
			this.errorCode = objToString(getBusinessHoursResponseEntityBodyMap.get("errorCode"));
		}

		// 错误信息
		if (super.isNotEmpty(getBusinessHoursResponseEntityBodyMap.get("errorMsg"))) {
			this.errorMsg = objToString(getBusinessHoursResponseEntityBodyMap.get("errorMsg"));
		}

		// 随机字符串
		if (super.isNotEmpty(getBusinessHoursResponseEntityBodyMap.get("nonceStr"))) {
			this.nonceStr = objToString(getBusinessHoursResponseEntityBodyMap.get("nonceStr"));
		}

		// 开始营业时间
		if (super.isNotEmpty(getBusinessHoursResponseEntityBodyMap.get("startTime"))) {
			this.startTime = objToString(getBusinessHoursResponseEntityBodyMap.get("startTime"));
		}

		// 结束营业时间
		if (super.isNotEmpty(getBusinessHoursResponseEntityBodyMap.get("endTime"))) {
			this.endTime = objToString(getBusinessHoursResponseEntityBodyMap.get("endTime"));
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
		if (this.isNotEmpty(this.startTime) && this.startTime.length() > 8) {
			super.setMessage("该请求参数startTime:[" + this.startTime + "]超过规定最大长度（8位）！");
			return false;
		}
		if (this.isNotEmpty(this.endTime) && this.endTime.length() > 8) {
			super.setMessage("该请求参数endTime:[" + this.endTime + "]超过规定最大长度（8位）！");
			return false;
		}
		return true;
	}

	public String toString() {
		StringBuilder sb = new StringBuilder();
		if(super.isNotEmpty(endTime)) {
			sb.append("&endTime=" + endTime);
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
		if(super.isNotEmpty(startTime)) {
			sb.append("&startTime=" + startTime);
		}
		String value = sb.toString();
		value = value.substring(1);
		return value;
	}

}
