package com.cn.lnrcc.mshop.entity.app.cust.applet;

import java.util.HashMap;
import java.util.Map;

import com.cn.lnrcc.mshop.entity.BaseRespEntity;
/** 获取客户允许绑卡列表应答报文 */
public class GetCustAllowBindCardListResponseEntity extends BaseRespEntity {

	/** 错误码 */
	private String errorCode = null;

	/** 错误信息 */
	private String errorMsg = null;

	/** 随机字符串 */
	private String nonceStr = null;

	/** 未绑卡号列表 */
	private Object notBindCardNoList = null;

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
	 * @return 未绑卡号列表
	 */
	public Object getNotBindCardNoList() {
		return this.notBindCardNoList;
	}

	/**
	 * @param 未绑卡号列表
	 */
	public void setNotBindCardNoList(Object notBindCardNoList) {
		this.notBindCardNoList = notBindCardNoList;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getGetCustAllowBindCardListResponseEntityMap() {

		Map<String, Object> getCustAllowBindCardListResponseEntityMap = new HashMap<String, Object>();
		getCustAllowBindCardListResponseEntityMap.put("header", this.getGetCustAllowBindCardListResponseEntityHeaderMap());
		getCustAllowBindCardListResponseEntityMap.put("body", this.getGetCustAllowBindCardListResponseEntityBodyMap());
		return getCustAllowBindCardListResponseEntityMap;
	}

	/**
	 * @返回报文头Map报文格式
	 */
	public Map<String, Object> getGetCustAllowBindCardListResponseEntityHeaderMap() {

		return super.getRespEntityMap();
	}

	/**
	 * @返回报文体Map报文格式
	 */
	public Map<String, Object> getGetCustAllowBindCardListResponseEntityBodyMap() {

		Map<String, Object> getCustAllowBindCardListResponseEntityBodyMap = new HashMap<String, Object>();
		if (super.isNotEmpty(this.errorCode)) {
			// 错误码
			getCustAllowBindCardListResponseEntityBodyMap.put("errorCode", this.errorCode);
		}
		if (super.isNotEmpty(this.errorMsg)) {
			// 错误信息
			getCustAllowBindCardListResponseEntityBodyMap.put("errorMsg", this.errorMsg);
		}
		if (super.isNotEmpty(this.nonceStr)) {
			// 随机字符串
			getCustAllowBindCardListResponseEntityBodyMap.put("nonceStr", this.nonceStr);
		}
		if (super.isNotEmpty(this.notBindCardNoList)) {
			// 未绑卡号列表
			getCustAllowBindCardListResponseEntityBodyMap.put("notBindCardNoList", this.notBindCardNoList);
		}
		return getCustAllowBindCardListResponseEntityBodyMap;
	}

	/**
	 * @Map报文
	 */
	public void setGetCustAllowBindCardListResponseEntityMap(Map<String, Object> getCustAllowBindCardListResponseEntityMap) {

        this.setGetCustAllowBindCardListResponseEntityHeaderMap((Map<String, Object>) getCustAllowBindCardListResponseEntityMap.get("header"));
        this.setGetCustAllowBindCardListResponseEntityBodyMap((Map<String, Object>) getCustAllowBindCardListResponseEntityMap.get("body"));
	}

	/**
	 * @报文头Map报文
	 */
	public void setGetCustAllowBindCardListResponseEntityHeaderMap(Map<String, Object> getCustAllowBindCardListResponseEntityHeaderMap) {

        super.setRespEntityMap(getCustAllowBindCardListResponseEntityHeaderMap);
	}

	/**
	 * @报文体Map报文
	 */
	public void setGetCustAllowBindCardListResponseEntityBodyMap(Map<String, Object> getCustAllowBindCardListResponseEntityBodyMap) {

		// 错误码
		if (super.isNotEmpty(getCustAllowBindCardListResponseEntityBodyMap.get("errorCode"))) {
			this.errorCode = objToString(getCustAllowBindCardListResponseEntityBodyMap.get("errorCode"));
		}

		// 错误信息
		if (super.isNotEmpty(getCustAllowBindCardListResponseEntityBodyMap.get("errorMsg"))) {
			this.errorMsg = objToString(getCustAllowBindCardListResponseEntityBodyMap.get("errorMsg"));
		}

		// 随机字符串
		if (super.isNotEmpty(getCustAllowBindCardListResponseEntityBodyMap.get("nonceStr"))) {
			this.nonceStr = objToString(getCustAllowBindCardListResponseEntityBodyMap.get("nonceStr"));
		}

		// 未绑卡号列表
		if (super.isNotEmpty(getCustAllowBindCardListResponseEntityBodyMap.get("notBindCardNoList"))) {
			this.notBindCardNoList = getCustAllowBindCardListResponseEntityBodyMap.get("notBindCardNoList");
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
		if (this.isEmpty(this.notBindCardNoList)) {
			super.setMessage("该请求参数notBindCardNoList为空！");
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
		if(super.isNotEmpty(notBindCardNoList)) {
			sb.append("&notBindCardNoList=" + notBindCardNoList);
		}
		String value = sb.toString();
		value = value.substring(1);
		return value;
	}

}
