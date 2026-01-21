package com.cn.lnrcc.mshop.entity.app.cust.applet;

import java.util.HashMap;
import java.util.Map;

import com.cn.lnrcc.mshop.entity.BaseRespEntity;
/** 签约客户经理扩展功能应答报文 */
public class SignCustMngExtendFuncResponseEntity extends BaseRespEntity {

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
	public Map<String, Object> getSignCustMngExtendFuncResponseEntityMap() {

		Map<String, Object> signCustMngExtendFuncResponseEntityMap = new HashMap<String, Object>();
		signCustMngExtendFuncResponseEntityMap.put("header", this.getSignCustMngExtendFuncResponseEntityHeaderMap());
		signCustMngExtendFuncResponseEntityMap.put("body", this.getSignCustMngExtendFuncResponseEntityBodyMap());
		return signCustMngExtendFuncResponseEntityMap;
	}

	/**
	 * @返回报文头Map报文格式
	 */
	public Map<String, Object> getSignCustMngExtendFuncResponseEntityHeaderMap() {

		return super.getRespEntityMap();
	}

	/**
	 * @返回报文体Map报文格式
	 */
	public Map<String, Object> getSignCustMngExtendFuncResponseEntityBodyMap() {

		Map<String, Object> signCustMngExtendFuncResponseEntityBodyMap = new HashMap<String, Object>();
		if (super.isNotEmpty(this.errorCode)) {
			// 错误码
			signCustMngExtendFuncResponseEntityBodyMap.put("errorCode", this.errorCode);
		}
		if (super.isNotEmpty(this.errorMsg)) {
			// 错误信息
			signCustMngExtendFuncResponseEntityBodyMap.put("errorMsg", this.errorMsg);
		}
		if (super.isNotEmpty(this.nonceStr)) {
			// 随机字符串
			signCustMngExtendFuncResponseEntityBodyMap.put("nonceStr", this.nonceStr);
		}
		if (super.isNotEmpty(this.jumpName)) {
			// 跳转名称
			signCustMngExtendFuncResponseEntityBodyMap.put("jumpName", this.jumpName);
		}
		if (super.isNotEmpty(this.jumpAddr)) {
			// 跳转地址
			signCustMngExtendFuncResponseEntityBodyMap.put("jumpAddr", this.jumpAddr);
		}
		if (super.isNotEmpty(this.custMngName)) {
			// 客户经理名称
			signCustMngExtendFuncResponseEntityBodyMap.put("custMngName", this.custMngName);
		}
		if (super.isNotEmpty(this.tellerNo)) {
			// 客户经理柜员号
			signCustMngExtendFuncResponseEntityBodyMap.put("tellerNo", this.tellerNo);
		}
		return signCustMngExtendFuncResponseEntityBodyMap;
	}

	/**
	 * @Map报文
	 */
	public void setSignCustMngExtendFuncResponseEntityMap(Map<String, Object> signCustMngExtendFuncResponseEntityMap) {

        this.setSignCustMngExtendFuncResponseEntityHeaderMap((Map<String, Object>) signCustMngExtendFuncResponseEntityMap.get("header"));
        this.setSignCustMngExtendFuncResponseEntityBodyMap((Map<String, Object>) signCustMngExtendFuncResponseEntityMap.get("body"));
	}

	/**
	 * @报文头Map报文
	 */
	public void setSignCustMngExtendFuncResponseEntityHeaderMap(Map<String, Object> signCustMngExtendFuncResponseEntityHeaderMap) {

        super.setRespEntityMap(signCustMngExtendFuncResponseEntityHeaderMap);
	}

	/**
	 * @报文体Map报文
	 */
	public void setSignCustMngExtendFuncResponseEntityBodyMap(Map<String, Object> signCustMngExtendFuncResponseEntityBodyMap) {

		// 错误码
		if (super.isNotEmpty(signCustMngExtendFuncResponseEntityBodyMap.get("errorCode"))) {
			this.errorCode = objToString(signCustMngExtendFuncResponseEntityBodyMap.get("errorCode"));
		}

		// 错误信息
		if (super.isNotEmpty(signCustMngExtendFuncResponseEntityBodyMap.get("errorMsg"))) {
			this.errorMsg = objToString(signCustMngExtendFuncResponseEntityBodyMap.get("errorMsg"));
		}

		// 随机字符串
		if (super.isNotEmpty(signCustMngExtendFuncResponseEntityBodyMap.get("nonceStr"))) {
			this.nonceStr = objToString(signCustMngExtendFuncResponseEntityBodyMap.get("nonceStr"));
		}

		// 跳转名称
		if (super.isNotEmpty(signCustMngExtendFuncResponseEntityBodyMap.get("jumpName"))) {
			this.jumpName = objToString(signCustMngExtendFuncResponseEntityBodyMap.get("jumpName"));
		}

		// 跳转地址
		if (super.isNotEmpty(signCustMngExtendFuncResponseEntityBodyMap.get("jumpAddr"))) {
			this.jumpAddr = objToString(signCustMngExtendFuncResponseEntityBodyMap.get("jumpAddr"));
		}

		// 客户经理名称
		if (super.isNotEmpty(signCustMngExtendFuncResponseEntityBodyMap.get("custMngName"))) {
			this.custMngName = objToString(signCustMngExtendFuncResponseEntityBodyMap.get("custMngName"));
		}

		// 客户经理柜员号
		if (super.isNotEmpty(signCustMngExtendFuncResponseEntityBodyMap.get("tellerNo"))) {
			this.tellerNo = objToString(signCustMngExtendFuncResponseEntityBodyMap.get("tellerNo"));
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
