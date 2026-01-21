package com.cn.lnrcc.mshop.entity.app.cust.applet;

import java.util.HashMap;
import java.util.Map;

import com.cn.lnrcc.mshop.entity.BaseRespEntity;
/** 获取指定类别产品列表应答报文 */
public class GetAppointTypeProductListResponseEntity extends BaseRespEntity {

	/** 错误码 */
	private String errorCode = null;

	/** 错误信息 */
	private String errorMsg = null;

	/** 随机字符串 */
	private String nonceStr = null;

	/** 指定类别产品列表 */
	private Object appointTypeProductList = null;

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
	 * @return 指定类别产品列表
	 */
	public Object getAppointTypeProductList() {
		return this.appointTypeProductList;
	}

	/**
	 * @param 指定类别产品列表
	 */
	public void setAppointTypeProductList(Object appointTypeProductList) {
		this.appointTypeProductList = appointTypeProductList;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getGetAppointTypeProductListResponseEntityMap() {

		Map<String, Object> getAppointTypeProductListResponseEntityMap = new HashMap<String, Object>();
		getAppointTypeProductListResponseEntityMap.put("header", this.getGetAppointTypeProductListResponseEntityHeaderMap());
		getAppointTypeProductListResponseEntityMap.put("body", this.getGetAppointTypeProductListResponseEntityBodyMap());
		return getAppointTypeProductListResponseEntityMap;
	}

	/**
	 * @返回报文头Map报文格式
	 */
	public Map<String, Object> getGetAppointTypeProductListResponseEntityHeaderMap() {

		return super.getRespEntityMap();
	}

	/**
	 * @返回报文体Map报文格式
	 */
	public Map<String, Object> getGetAppointTypeProductListResponseEntityBodyMap() {

		Map<String, Object> getAppointTypeProductListResponseEntityBodyMap = new HashMap<String, Object>();
		if (super.isNotEmpty(this.errorCode)) {
			// 错误码
			getAppointTypeProductListResponseEntityBodyMap.put("errorCode", this.errorCode);
		}
		if (super.isNotEmpty(this.errorMsg)) {
			// 错误信息
			getAppointTypeProductListResponseEntityBodyMap.put("errorMsg", this.errorMsg);
		}
		if (super.isNotEmpty(this.nonceStr)) {
			// 随机字符串
			getAppointTypeProductListResponseEntityBodyMap.put("nonceStr", this.nonceStr);
		}
		if (super.isNotEmpty(this.appointTypeProductList)) {
			// 指定类别产品列表
			getAppointTypeProductListResponseEntityBodyMap.put("appointTypeProductList", this.appointTypeProductList);
		}
		return getAppointTypeProductListResponseEntityBodyMap;
	}

	/**
	 * @Map报文
	 */
	public void setGetAppointTypeProductListResponseEntityMap(Map<String, Object> getAppointTypeProductListResponseEntityMap) {

        this.setGetAppointTypeProductListResponseEntityHeaderMap((Map<String, Object>) getAppointTypeProductListResponseEntityMap.get("header"));
        this.setGetAppointTypeProductListResponseEntityBodyMap((Map<String, Object>) getAppointTypeProductListResponseEntityMap.get("body"));
	}

	/**
	 * @报文头Map报文
	 */
	public void setGetAppointTypeProductListResponseEntityHeaderMap(Map<String, Object> getAppointTypeProductListResponseEntityHeaderMap) {

        super.setRespEntityMap(getAppointTypeProductListResponseEntityHeaderMap);
	}

	/**
	 * @报文体Map报文
	 */
	public void setGetAppointTypeProductListResponseEntityBodyMap(Map<String, Object> getAppointTypeProductListResponseEntityBodyMap) {

		// 错误码
		if (super.isNotEmpty(getAppointTypeProductListResponseEntityBodyMap.get("errorCode"))) {
			this.errorCode = objToString(getAppointTypeProductListResponseEntityBodyMap.get("errorCode"));
		}

		// 错误信息
		if (super.isNotEmpty(getAppointTypeProductListResponseEntityBodyMap.get("errorMsg"))) {
			this.errorMsg = objToString(getAppointTypeProductListResponseEntityBodyMap.get("errorMsg"));
		}

		// 随机字符串
		if (super.isNotEmpty(getAppointTypeProductListResponseEntityBodyMap.get("nonceStr"))) {
			this.nonceStr = objToString(getAppointTypeProductListResponseEntityBodyMap.get("nonceStr"));
		}

		// 指定类别产品列表
		if (super.isNotEmpty(getAppointTypeProductListResponseEntityBodyMap.get("appointTypeProductList"))) {
			this.appointTypeProductList = getAppointTypeProductListResponseEntityBodyMap.get("appointTypeProductList");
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
		if(super.isNotEmpty(appointTypeProductList)) {
			sb.append("&appointTypeProductList=" + appointTypeProductList);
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
