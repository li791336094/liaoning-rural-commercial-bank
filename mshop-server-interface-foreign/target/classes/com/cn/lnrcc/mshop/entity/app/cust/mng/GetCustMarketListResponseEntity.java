package com.cn.lnrcc.mshop.entity.app.cust.mng;

import java.util.HashMap;
import java.util.Map;

import com.cn.lnrcc.mshop.entity.BaseRespEntity;
/** 获取客户营销列表应答报文 */
public class GetCustMarketListResponseEntity extends BaseRespEntity {

	/** 返回状态码 */
	private String errorCode = null;

	/** 业务状态码 */
	private String errorMsg = null;

	/** 随机字符串 */
	private String nonceStr = null;

	/** 客户营销列表 */
	private Object custMarketList = null;

	/**
	 * @return 返回状态码
	 */
	public String getErrorCode() {
		return this.errorCode;
	}

	/**
	 * @param 返回状态码
	 */
	public void setErrorCode(String errorCode) {
		this.errorCode = errorCode;
	}

	/**
	 * @return 业务状态码
	 */
	public String getErrorMsg() {
		return this.errorMsg;
	}

	/**
	 * @param 业务状态码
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
	 * @return 客户营销列表
	 */
	public Object getCustMarketList() {
		return this.custMarketList;
	}

	/**
	 * @param 客户营销列表
	 */
	public void setCustMarketList(Object custMarketList) {
		this.custMarketList = custMarketList;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getGetCustMarketListResponseEntityMap() {

		Map<String, Object> getCustMarketListResponseEntityMap = new HashMap<String, Object>();
		getCustMarketListResponseEntityMap.put("header", this.getGetCustMarketListResponseEntityHeaderMap());
		getCustMarketListResponseEntityMap.put("body", this.getGetCustMarketListResponseEntityBodyMap());
		return getCustMarketListResponseEntityMap;
	}

	/**
	 * @返回报文头Map报文格式
	 */
	public Map<String, Object> getGetCustMarketListResponseEntityHeaderMap() {

		return super.getRespEntityMap();
	}

	/**
	 * @返回报文体Map报文格式
	 */
	public Map<String, Object> getGetCustMarketListResponseEntityBodyMap() {

		Map<String, Object> getCustMarketListResponseEntityBodyMap = new HashMap<String, Object>();
		if (super.isNotEmpty(this.errorCode)) {
			// 返回状态码
			getCustMarketListResponseEntityBodyMap.put("errorCode", this.errorCode);
		}
		if (super.isNotEmpty(this.errorMsg)) {
			// 业务状态码
			getCustMarketListResponseEntityBodyMap.put("errorMsg", this.errorMsg);
		}
		if (super.isNotEmpty(this.nonceStr)) {
			// 随机字符串
			getCustMarketListResponseEntityBodyMap.put("nonceStr", this.nonceStr);
		}
		if (super.isNotEmpty(this.custMarketList)) {
			// 客户营销列表
			getCustMarketListResponseEntityBodyMap.put("custMarketList", this.custMarketList);
		}
		return getCustMarketListResponseEntityBodyMap;
	}

	/**
	 * @Map报文
	 */
	public void setGetCustMarketListResponseEntityMap(Map<String, Object> getCustMarketListResponseEntityMap) {

        this.setGetCustMarketListResponseEntityHeaderMap((Map<String, Object>) getCustMarketListResponseEntityMap.get("header"));
        this.setGetCustMarketListResponseEntityBodyMap((Map<String, Object>) getCustMarketListResponseEntityMap.get("body"));
	}

	/**
	 * @报文头Map报文
	 */
	public void setGetCustMarketListResponseEntityHeaderMap(Map<String, Object> getCustMarketListResponseEntityHeaderMap) {

        super.setRespEntityMap(getCustMarketListResponseEntityHeaderMap);
	}

	/**
	 * @报文体Map报文
	 */
	public void setGetCustMarketListResponseEntityBodyMap(Map<String, Object> getCustMarketListResponseEntityBodyMap) {

		// 返回状态码
		if (super.isNotEmpty(getCustMarketListResponseEntityBodyMap.get("errorCode"))) {
			this.errorCode = objToString(getCustMarketListResponseEntityBodyMap.get("errorCode"));
		}

		// 业务状态码
		if (super.isNotEmpty(getCustMarketListResponseEntityBodyMap.get("errorMsg"))) {
			this.errorMsg = objToString(getCustMarketListResponseEntityBodyMap.get("errorMsg"));
		}

		// 随机字符串
		if (super.isNotEmpty(getCustMarketListResponseEntityBodyMap.get("nonceStr"))) {
			this.nonceStr = objToString(getCustMarketListResponseEntityBodyMap.get("nonceStr"));
		}

		// 客户营销列表
		if (super.isNotEmpty(getCustMarketListResponseEntityBodyMap.get("custMarketList"))) {
			this.custMarketList = getCustMarketListResponseEntityBodyMap.get("custMarketList");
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
		if (this.isEmpty(this.custMarketList)) {
			super.setMessage("该请求参数custMarketList为空！");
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
		if(super.isNotEmpty(custMarketList)) {
			sb.append("&custMarketList=" + custMarketList);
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
