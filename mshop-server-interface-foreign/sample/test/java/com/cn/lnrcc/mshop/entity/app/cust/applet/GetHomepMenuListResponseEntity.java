package com.cn.lnrcc.mshop.entity.app.cust.applet;

import java.util.HashMap;
import java.util.Map;

import com.cn.lnrcc.mshop.entity.BaseRespEntity;
/** 获取首页菜单列表应答报文 */
public class GetHomepMenuListResponseEntity extends BaseRespEntity {

	/** 错误码 */
	private String errorCode = null;

	/** 错误信息 */
	private String errorMsg = null;

	/** 随机字符串 */
	private String nonceStr = null;

	/** 跳转名称 */
	private String jumpName = null;

	/** 跳转地址 */
	private String jumpAddr = null;

	/** 客户经理名称 */
	private String custMngName = null;

	/** 客户经理柜员号 */
	private String tellerNo = null;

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
	 * @return 跳转名称
	 */
	public String getJumpName() {
		return this.jumpName;
	}

	/**
	 * @param 跳转名称
	 */
	public void setJumpName(String jumpName) {
		this.jumpName = jumpName;
	}

	/**
	 * @return 跳转地址
	 */
	public String getJumpAddr() {
		return this.jumpAddr;
	}

	/**
	 * @param 跳转地址
	 */
	public void setJumpAddr(String jumpAddr) {
		this.jumpAddr = jumpAddr;
	}

	/**
	 * @return 客户经理名称
	 */
	public String getCustMngName() {
		return this.custMngName;
	}

	/**
	 * @param 客户经理名称
	 */
	public void setCustMngName(String custMngName) {
		this.custMngName = custMngName;
	}

	/**
	 * @return 客户经理柜员号
	 */
	public String getTellerNo() {
		return this.tellerNo;
	}

	/**
	 * @param 客户经理柜员号
	 */
	public void setTellerNo(String tellerNo) {
		this.tellerNo = tellerNo;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getGetHomepMenuListResponseEntityMap() {

		Map<String, Object> getHomepMenuListResponseEntityMap = new HashMap<String, Object>();
		getHomepMenuListResponseEntityMap.put("header", this.getGetHomepMenuListResponseEntityHeaderMap());
		getHomepMenuListResponseEntityMap.put("body", this.getGetHomepMenuListResponseEntityBodyMap());
		return getHomepMenuListResponseEntityMap;
	}

	/**
	 * @返回报文头Map报文格式
	 */
	public Map<String, Object> getGetHomepMenuListResponseEntityHeaderMap() {

		return super.getRespEntityMap();
	}

	/**
	 * @返回报文体Map报文格式
	 */
	public Map<String, Object> getGetHomepMenuListResponseEntityBodyMap() {

		Map<String, Object> getHomepMenuListResponseEntityBodyMap = new HashMap<String, Object>();
		if (super.isNotEmpty(this.errorCode)) {
			// 错误码
			getHomepMenuListResponseEntityBodyMap.put("errorCode", this.errorCode);
		}
		if (super.isNotEmpty(this.errorMsg)) {
			// 错误信息
			getHomepMenuListResponseEntityBodyMap.put("errorMsg", this.errorMsg);
		}
		if (super.isNotEmpty(this.nonceStr)) {
			// 随机字符串
			getHomepMenuListResponseEntityBodyMap.put("nonceStr", this.nonceStr);
		}
		if (super.isNotEmpty(this.jumpName)) {
			// 跳转名称
			getHomepMenuListResponseEntityBodyMap.put("jumpName", this.jumpName);
		}
		if (super.isNotEmpty(this.jumpAddr)) {
			// 跳转地址
			getHomepMenuListResponseEntityBodyMap.put("jumpAddr", this.jumpAddr);
		}
		if (super.isNotEmpty(this.custMngName)) {
			// 客户经理名称
			getHomepMenuListResponseEntityBodyMap.put("custMngName", this.custMngName);
		}
		if (super.isNotEmpty(this.tellerNo)) {
			// 客户经理柜员号
			getHomepMenuListResponseEntityBodyMap.put("tellerNo", this.tellerNo);
		}
		return getHomepMenuListResponseEntityBodyMap;
	}

	/**
	 * @Map报文
	 */
	public void setGetHomepMenuListResponseEntityMap(Map<String, Object> getHomepMenuListResponseEntityMap) {

        this.setGetHomepMenuListResponseEntityHeaderMap((Map<String, Object>) getHomepMenuListResponseEntityMap.get("header"));
        this.setGetHomepMenuListResponseEntityBodyMap((Map<String, Object>) getHomepMenuListResponseEntityMap.get("body"));
	}

	/**
	 * @报文头Map报文
	 */
	public void setGetHomepMenuListResponseEntityHeaderMap(Map<String, Object> getHomepMenuListResponseEntityHeaderMap) {

        super.setRespEntityMap(getHomepMenuListResponseEntityHeaderMap);
	}

	/**
	 * @报文体Map报文
	 */
	public void setGetHomepMenuListResponseEntityBodyMap(Map<String, Object> getHomepMenuListResponseEntityBodyMap) {

		// 错误码
		if (super.isNotEmpty(getHomepMenuListResponseEntityBodyMap.get("errorCode"))) {
			this.errorCode = objToString(getHomepMenuListResponseEntityBodyMap.get("errorCode"));
		}

		// 错误信息
		if (super.isNotEmpty(getHomepMenuListResponseEntityBodyMap.get("errorMsg"))) {
			this.errorMsg = objToString(getHomepMenuListResponseEntityBodyMap.get("errorMsg"));
		}

		// 随机字符串
		if (super.isNotEmpty(getHomepMenuListResponseEntityBodyMap.get("nonceStr"))) {
			this.nonceStr = objToString(getHomepMenuListResponseEntityBodyMap.get("nonceStr"));
		}

		// 跳转名称
		if (super.isNotEmpty(getHomepMenuListResponseEntityBodyMap.get("jumpName"))) {
			this.jumpName = objToString(getHomepMenuListResponseEntityBodyMap.get("jumpName"));
		}

		// 跳转地址
		if (super.isNotEmpty(getHomepMenuListResponseEntityBodyMap.get("jumpAddr"))) {
			this.jumpAddr = objToString(getHomepMenuListResponseEntityBodyMap.get("jumpAddr"));
		}

		// 客户经理名称
		if (super.isNotEmpty(getHomepMenuListResponseEntityBodyMap.get("custMngName"))) {
			this.custMngName = objToString(getHomepMenuListResponseEntityBodyMap.get("custMngName"));
		}

		// 客户经理柜员号
		if (super.isNotEmpty(getHomepMenuListResponseEntityBodyMap.get("tellerNo"))) {
			this.tellerNo = objToString(getHomepMenuListResponseEntityBodyMap.get("tellerNo"));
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
		if (this.isEmpty(this.jumpName)) {
			super.setMessage("该请求参数jumpName为空！");
			return false;
		}
		if (this.isEmpty(this.jumpAddr)) {
			super.setMessage("该请求参数jumpAddr为空！");
			return false;
		}
		if (this.isEmpty(this.custMngName)) {
			super.setMessage("该请求参数custMngName为空！");
			return false;
		}
		if (this.isEmpty(this.tellerNo)) {
			super.setMessage("该请求参数tellerNo为空！");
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
		if (this.isNotEmpty(this.jumpName) && this.jumpName.length() > 100) {
			super.setMessage("该请求参数jumpName:[" + this.jumpName + "]超过规定最大长度（100位）！");
			return false;
		}
		if (this.isNotEmpty(this.jumpAddr) && this.jumpAddr.length() > 500) {
			super.setMessage("该请求参数jumpAddr:[" + this.jumpAddr + "]超过规定最大长度（500位）！");
			return false;
		}
		if (this.isNotEmpty(this.custMngName) && this.custMngName.length() > 50) {
			super.setMessage("该请求参数custMngName:[" + this.custMngName + "]超过规定最大长度（50位）！");
			return false;
		}
		if (this.isNotEmpty(this.tellerNo) && this.tellerNo.length() > 10) {
			super.setMessage("该请求参数tellerNo:[" + this.tellerNo + "]超过规定最大长度（10位）！");
			return false;
		}
		return true;
	}

	public String toString() {
		StringBuilder sb = new StringBuilder();
		if(super.isNotEmpty(custMngName)) {
			sb.append("&custMngName=" + custMngName);
		}
		if(super.isNotEmpty(errorCode)) {
			sb.append("&errorCode=" + errorCode);
		}
		if(super.isNotEmpty(errorMsg)) {
			sb.append("&errorMsg=" + errorMsg);
		}
		if(super.isNotEmpty(jumpAddr)) {
			sb.append("&jumpAddr=" + jumpAddr);
		}
		if(super.isNotEmpty(jumpName)) {
			sb.append("&jumpName=" + jumpName);
		}
		if(super.isNotEmpty(nonceStr)) {
			sb.append("&nonceStr=" + nonceStr);
		}
		if(super.isNotEmpty(tellerNo)) {
			sb.append("&tellerNo=" + tellerNo);
		}
		String value = sb.toString();
		value = value.substring(1);
		return value;
	}

}
