package com.cn.lnrcc.mshop.entity.app.cust.applet;

import java.util.HashMap;
import java.util.Map;

import com.cn.lnrcc.mshop.entity.BaseRespEntity;
/** 取消预约应答报文 */
public class CannelSubsResponseEntity extends BaseRespEntity {

	/** 错误码 */
	private String errorCode = null;

	/** 错误信息 */
	private String errorMsg = null;

	/** 随机字符串 */
	private String nonceStr = null;

	/** 预约码 */
	private String subsCode = null;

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
	 * @return 预约码
	 */
	public String getSubsCode() {
		return this.subsCode;
	}

	/**
	 * @param 预约码
	 */
	public void setSubsCode(String subsCode) {
		this.subsCode = subsCode;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getCannelSubsResponseEntityMap() {

		Map<String, Object> cannelSubsResponseEntityMap = new HashMap<String, Object>();
		cannelSubsResponseEntityMap.put("header", this.getCannelSubsResponseEntityHeaderMap());
		cannelSubsResponseEntityMap.put("body", this.getCannelSubsResponseEntityBodyMap());
		return cannelSubsResponseEntityMap;
	}

	/**
	 * @返回报文头Map报文格式
	 */
	public Map<String, Object> getCannelSubsResponseEntityHeaderMap() {

		return super.getRespEntityMap();
	}

	/**
	 * @返回报文体Map报文格式
	 */
	public Map<String, Object> getCannelSubsResponseEntityBodyMap() {

		Map<String, Object> cannelSubsResponseEntityBodyMap = new HashMap<String, Object>();
		if (super.isNotEmpty(this.errorCode)) {
			// 错误码
			cannelSubsResponseEntityBodyMap.put("errorCode", this.errorCode);
		}
		if (super.isNotEmpty(this.errorMsg)) {
			// 错误信息
			cannelSubsResponseEntityBodyMap.put("errorMsg", this.errorMsg);
		}
		if (super.isNotEmpty(this.nonceStr)) {
			// 随机字符串
			cannelSubsResponseEntityBodyMap.put("nonceStr", this.nonceStr);
		}
		if (super.isNotEmpty(this.subsCode)) {
			// 预约码
			cannelSubsResponseEntityBodyMap.put("subsCode", this.subsCode);
		}
		return cannelSubsResponseEntityBodyMap;
	}

	/**
	 * @Map报文
	 */
	public void setCannelSubsResponseEntityMap(Map<String, Object> cannelSubsResponseEntityMap) {

        this.setCannelSubsResponseEntityHeaderMap((Map<String, Object>) cannelSubsResponseEntityMap.get("header"));
        this.setCannelSubsResponseEntityBodyMap((Map<String, Object>) cannelSubsResponseEntityMap.get("body"));
	}

	/**
	 * @报文头Map报文
	 */
	public void setCannelSubsResponseEntityHeaderMap(Map<String, Object> cannelSubsResponseEntityHeaderMap) {

        super.setRespEntityMap(cannelSubsResponseEntityHeaderMap);
	}

	/**
	 * @报文体Map报文
	 */
	public void setCannelSubsResponseEntityBodyMap(Map<String, Object> cannelSubsResponseEntityBodyMap) {

		// 错误码
		if (super.isNotEmpty(cannelSubsResponseEntityBodyMap.get("errorCode"))) {
			this.errorCode = objToString(cannelSubsResponseEntityBodyMap.get("errorCode"));
		}

		// 错误信息
		if (super.isNotEmpty(cannelSubsResponseEntityBodyMap.get("errorMsg"))) {
			this.errorMsg = objToString(cannelSubsResponseEntityBodyMap.get("errorMsg"));
		}

		// 随机字符串
		if (super.isNotEmpty(cannelSubsResponseEntityBodyMap.get("nonceStr"))) {
			this.nonceStr = objToString(cannelSubsResponseEntityBodyMap.get("nonceStr"));
		}

		// 预约码
		if (super.isNotEmpty(cannelSubsResponseEntityBodyMap.get("subsCode"))) {
			this.subsCode = objToString(cannelSubsResponseEntityBodyMap.get("subsCode"));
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
		if (this.isNotEmpty(this.subsCode) && this.subsCode.length() > 32) {
			super.setMessage("该请求参数subsCode:[" + this.subsCode + "]超过规定最大长度（32位）！");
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
		if(super.isNotEmpty(subsCode)) {
			sb.append("&subsCode=" + subsCode);
		}
		String value = sb.toString();
		value = value.substring(1);
		return value;
	}

}
