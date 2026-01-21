package com.cn.lnrcc.mshop.entity.app.cust.applet;

import java.util.HashMap;
import java.util.Map;

import com.cn.lnrcc.mshop.entity.BaseRespEntity;
/** 获取指定产品地址应答报文 */
public class GetAppointProductAddrResponseEntity extends BaseRespEntity {

	/** 错误码 */
	private String errorCode = null;

	/** 错误信息 */
	private String errorMsg = null;

	/** 随机字符串 */
	private String nonceStr = null;

	/** 地址 */
	private String addr = null;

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
	 * @return 地址
	 */
	public String getAddr() {
		return this.addr;
	}

	/**
	 * @param 地址
	 */
	public void setAddr(String addr) {
		this.addr = addr;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getGetAppointProductAddrResponseEntityMap() {

		Map<String, Object> getAppointProductAddrResponseEntityMap = new HashMap<String, Object>();
		getAppointProductAddrResponseEntityMap.put("header", this.getGetAppointProductAddrResponseEntityHeaderMap());
		getAppointProductAddrResponseEntityMap.put("body", this.getGetAppointProductAddrResponseEntityBodyMap());
		return getAppointProductAddrResponseEntityMap;
	}

	/**
	 * @返回报文头Map报文格式
	 */
	public Map<String, Object> getGetAppointProductAddrResponseEntityHeaderMap() {

		return super.getRespEntityMap();
	}

	/**
	 * @返回报文体Map报文格式
	 */
	public Map<String, Object> getGetAppointProductAddrResponseEntityBodyMap() {

		Map<String, Object> getAppointProductAddrResponseEntityBodyMap = new HashMap<String, Object>();
		if (super.isNotEmpty(this.errorCode)) {
			// 错误码
			getAppointProductAddrResponseEntityBodyMap.put("errorCode", this.errorCode);
		}
		if (super.isNotEmpty(this.errorMsg)) {
			// 错误信息
			getAppointProductAddrResponseEntityBodyMap.put("errorMsg", this.errorMsg);
		}
		if (super.isNotEmpty(this.nonceStr)) {
			// 随机字符串
			getAppointProductAddrResponseEntityBodyMap.put("nonceStr", this.nonceStr);
		}
		if (super.isNotEmpty(this.addr)) {
			// 地址
			getAppointProductAddrResponseEntityBodyMap.put("addr", this.addr);
		}
		return getAppointProductAddrResponseEntityBodyMap;
	}

	/**
	 * @Map报文
	 */
	public void setGetAppointProductAddrResponseEntityMap(Map<String, Object> getAppointProductAddrResponseEntityMap) {

        this.setGetAppointProductAddrResponseEntityHeaderMap((Map<String, Object>) getAppointProductAddrResponseEntityMap.get("header"));
        this.setGetAppointProductAddrResponseEntityBodyMap((Map<String, Object>) getAppointProductAddrResponseEntityMap.get("body"));
	}

	/**
	 * @报文头Map报文
	 */
	public void setGetAppointProductAddrResponseEntityHeaderMap(Map<String, Object> getAppointProductAddrResponseEntityHeaderMap) {

        super.setRespEntityMap(getAppointProductAddrResponseEntityHeaderMap);
	}

	/**
	 * @报文体Map报文
	 */
	public void setGetAppointProductAddrResponseEntityBodyMap(Map<String, Object> getAppointProductAddrResponseEntityBodyMap) {

		// 错误码
		if (super.isNotEmpty(getAppointProductAddrResponseEntityBodyMap.get("errorCode"))) {
			this.errorCode = objToString(getAppointProductAddrResponseEntityBodyMap.get("errorCode"));
		}

		// 错误信息
		if (super.isNotEmpty(getAppointProductAddrResponseEntityBodyMap.get("errorMsg"))) {
			this.errorMsg = objToString(getAppointProductAddrResponseEntityBodyMap.get("errorMsg"));
		}

		// 随机字符串
		if (super.isNotEmpty(getAppointProductAddrResponseEntityBodyMap.get("nonceStr"))) {
			this.nonceStr = objToString(getAppointProductAddrResponseEntityBodyMap.get("nonceStr"));
		}

		// 地址
		if (super.isNotEmpty(getAppointProductAddrResponseEntityBodyMap.get("addr"))) {
			this.addr = objToString(getAppointProductAddrResponseEntityBodyMap.get("addr"));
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
		if (this.isNotEmpty(this.addr) && this.addr.length() > 500) {
			super.setMessage("该请求参数addr:[" + this.addr + "]超过规定最大长度（500位）！");
			return false;
		}
		return true;
	}

	public String toString() {
		StringBuilder sb = new StringBuilder();
		if(super.isNotEmpty(addr)) {
			sb.append("&addr=" + addr);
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
