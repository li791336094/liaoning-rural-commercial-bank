package com.cn.lnrcc.mshop.entity.app.cust.mng;

import java.util.HashMap;
import java.util.Map;

import com.cn.lnrcc.mshop.entity.BaseRespEntity;
/** 客户经理办理营销内容应答报文 */
public class CustMngHandleMarketContentResponseEntity extends BaseRespEntity {

	/** 返回状态码 */
	private String errorCode = null;

	/** 业务状态码 */
	private String errorMsg = null;

	/** 随机字符串 */
	private String nonceStr = null;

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
	 * 返回Map报文格式
	 */
	public Map<String, Object> getCustMngHandleMarketContentResponseEntityMap() {

		Map<String, Object> custMngHandleMarketContentResponseEntityMap = new HashMap<String, Object>();
		custMngHandleMarketContentResponseEntityMap.put("header", this.getCustMngHandleMarketContentResponseEntityHeaderMap());
		custMngHandleMarketContentResponseEntityMap.put("body", this.getCustMngHandleMarketContentResponseEntityBodyMap());
		return custMngHandleMarketContentResponseEntityMap;
	}

	/**
	 * @返回报文头Map报文格式
	 */
	public Map<String, Object> getCustMngHandleMarketContentResponseEntityHeaderMap() {

		return super.getRespEntityMap();
	}

	/**
	 * @返回报文体Map报文格式
	 */
	public Map<String, Object> getCustMngHandleMarketContentResponseEntityBodyMap() {

		Map<String, Object> custMngHandleMarketContentResponseEntityBodyMap = new HashMap<String, Object>();
		if (super.isNotEmpty(this.errorCode)) {
			// 返回状态码
			custMngHandleMarketContentResponseEntityBodyMap.put("errorCode", this.errorCode);
		}
		if (super.isNotEmpty(this.errorMsg)) {
			// 业务状态码
			custMngHandleMarketContentResponseEntityBodyMap.put("errorMsg", this.errorMsg);
		}
		if (super.isNotEmpty(this.nonceStr)) {
			// 随机字符串
			custMngHandleMarketContentResponseEntityBodyMap.put("nonceStr", this.nonceStr);
		}
		return custMngHandleMarketContentResponseEntityBodyMap;
	}

	/**
	 * @Map报文
	 */
	public void setCustMngHandleMarketContentResponseEntityMap(Map<String, Object> custMngHandleMarketContentResponseEntityMap) {

        this.setCustMngHandleMarketContentResponseEntityHeaderMap((Map<String, Object>) custMngHandleMarketContentResponseEntityMap.get("header"));
        this.setCustMngHandleMarketContentResponseEntityBodyMap((Map<String, Object>) custMngHandleMarketContentResponseEntityMap.get("body"));
	}

	/**
	 * @报文头Map报文
	 */
	public void setCustMngHandleMarketContentResponseEntityHeaderMap(Map<String, Object> custMngHandleMarketContentResponseEntityHeaderMap) {

        super.setRespEntityMap(custMngHandleMarketContentResponseEntityHeaderMap);
	}

	/**
	 * @报文体Map报文
	 */
	public void setCustMngHandleMarketContentResponseEntityBodyMap(Map<String, Object> custMngHandleMarketContentResponseEntityBodyMap) {

		// 返回状态码
		if (super.isNotEmpty(custMngHandleMarketContentResponseEntityBodyMap.get("errorCode"))) {
			this.errorCode = objToString(custMngHandleMarketContentResponseEntityBodyMap.get("errorCode"));
		}

		// 业务状态码
		if (super.isNotEmpty(custMngHandleMarketContentResponseEntityBodyMap.get("errorMsg"))) {
			this.errorMsg = objToString(custMngHandleMarketContentResponseEntityBodyMap.get("errorMsg"));
		}

		// 随机字符串
		if (super.isNotEmpty(custMngHandleMarketContentResponseEntityBodyMap.get("nonceStr"))) {
			this.nonceStr = objToString(custMngHandleMarketContentResponseEntityBodyMap.get("nonceStr"));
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
