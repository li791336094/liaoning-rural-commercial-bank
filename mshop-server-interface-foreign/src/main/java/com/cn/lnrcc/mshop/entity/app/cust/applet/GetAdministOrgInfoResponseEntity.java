package com.cn.lnrcc.mshop.entity.app.cust.applet;

import java.util.HashMap;
import java.util.Map;

import com.cn.lnrcc.mshop.entity.BaseRespEntity;
/** 获取行政区机构信息应答报文 */
public class GetAdministOrgInfoResponseEntity extends BaseRespEntity {

	/** 错误码 */
	private String errorCode = null;

	/** 错误信息 */
	private String errorMsg = null;

	/** 随机字符串 */
	private String nonceStr = null;

	/** 机构号 */
	private String orgNo = null;

	/** 经度 */
	private String longitude = null;

	/** 纬度 */
	private String latitude = null;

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
	 * @return 机构号
	 */
	public String getOrgNo() {
		return this.orgNo;
	}

	/**
	 * @param 机构号
	 */
	public void setOrgNo(String orgNo) {
		this.orgNo = orgNo;
	}

	/**
	 * @return 经度
	 */
	public String getLongitude() {
		return this.longitude;
	}

	/**
	 * @param 经度
	 */
	public void setLongitude(String longitude) {
		this.longitude = longitude;
	}

	/**
	 * @return 纬度
	 */
	public String getLatitude() {
		return this.latitude;
	}

	/**
	 * @param 纬度
	 */
	public void setLatitude(String latitude) {
		this.latitude = latitude;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getGetAdministOrgInfoResponseEntityMap() {

		Map<String, Object> getAdministOrgInfoResponseEntityMap = new HashMap<String, Object>();
		getAdministOrgInfoResponseEntityMap.put("header", this.getGetAdministOrgInfoResponseEntityHeaderMap());
		getAdministOrgInfoResponseEntityMap.put("body", this.getGetAdministOrgInfoResponseEntityBodyMap());
		return getAdministOrgInfoResponseEntityMap;
	}

	/**
	 * @返回报文头Map报文格式
	 */
	public Map<String, Object> getGetAdministOrgInfoResponseEntityHeaderMap() {

		return super.getRespEntityMap();
	}

	/**
	 * @返回报文体Map报文格式
	 */
	public Map<String, Object> getGetAdministOrgInfoResponseEntityBodyMap() {

		Map<String, Object> getAdministOrgInfoResponseEntityBodyMap = new HashMap<String, Object>();
		if (super.isNotEmpty(this.errorCode)) {
			// 错误码
			getAdministOrgInfoResponseEntityBodyMap.put("errorCode", this.errorCode);
		}
		if (super.isNotEmpty(this.errorMsg)) {
			// 错误信息
			getAdministOrgInfoResponseEntityBodyMap.put("errorMsg", this.errorMsg);
		}
		if (super.isNotEmpty(this.nonceStr)) {
			// 随机字符串
			getAdministOrgInfoResponseEntityBodyMap.put("nonceStr", this.nonceStr);
		}
		if (super.isNotEmpty(this.orgNo)) {
			// 机构号
			getAdministOrgInfoResponseEntityBodyMap.put("orgNo", this.orgNo);
		}
		if (super.isNotEmpty(this.longitude)) {
			// 经度
			getAdministOrgInfoResponseEntityBodyMap.put("longitude", this.longitude);
		}
		if (super.isNotEmpty(this.latitude)) {
			// 纬度
			getAdministOrgInfoResponseEntityBodyMap.put("latitude", this.latitude);
		}
		return getAdministOrgInfoResponseEntityBodyMap;
	}

	/**
	 * @Map报文
	 */
	public void setGetAdministOrgInfoResponseEntityMap(Map<String, Object> getAdministOrgInfoResponseEntityMap) {

        this.setGetAdministOrgInfoResponseEntityHeaderMap((Map<String, Object>) getAdministOrgInfoResponseEntityMap.get("header"));
        this.setGetAdministOrgInfoResponseEntityBodyMap((Map<String, Object>) getAdministOrgInfoResponseEntityMap.get("body"));
	}

	/**
	 * @报文头Map报文
	 */
	public void setGetAdministOrgInfoResponseEntityHeaderMap(Map<String, Object> getAdministOrgInfoResponseEntityHeaderMap) {

        super.setRespEntityMap(getAdministOrgInfoResponseEntityHeaderMap);
	}

	/**
	 * @报文体Map报文
	 */
	public void setGetAdministOrgInfoResponseEntityBodyMap(Map<String, Object> getAdministOrgInfoResponseEntityBodyMap) {

		// 错误码
		if (super.isNotEmpty(getAdministOrgInfoResponseEntityBodyMap.get("errorCode"))) {
			this.errorCode = objToString(getAdministOrgInfoResponseEntityBodyMap.get("errorCode"));
		}

		// 错误信息
		if (super.isNotEmpty(getAdministOrgInfoResponseEntityBodyMap.get("errorMsg"))) {
			this.errorMsg = objToString(getAdministOrgInfoResponseEntityBodyMap.get("errorMsg"));
		}

		// 随机字符串
		if (super.isNotEmpty(getAdministOrgInfoResponseEntityBodyMap.get("nonceStr"))) {
			this.nonceStr = objToString(getAdministOrgInfoResponseEntityBodyMap.get("nonceStr"));
		}

		// 机构号
		if (super.isNotEmpty(getAdministOrgInfoResponseEntityBodyMap.get("orgNo"))) {
			this.orgNo = objToString(getAdministOrgInfoResponseEntityBodyMap.get("orgNo"));
		}

		// 经度
		if (super.isNotEmpty(getAdministOrgInfoResponseEntityBodyMap.get("longitude"))) {
			this.longitude = objToString(getAdministOrgInfoResponseEntityBodyMap.get("longitude"));
		}

		// 纬度
		if (super.isNotEmpty(getAdministOrgInfoResponseEntityBodyMap.get("latitude"))) {
			this.latitude = objToString(getAdministOrgInfoResponseEntityBodyMap.get("latitude"));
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
		if (this.isNotEmpty(this.nonceStr) && this.nonceStr.length() > 20) {
			super.setMessage("该请求参数nonceStr:[" + this.nonceStr + "]超过规定最大长度（20位）！");
			return false;
		}
		if (this.isNotEmpty(this.orgNo) && this.orgNo.length() > 20) {
			super.setMessage("该请求参数orgNo:[" + this.orgNo + "]超过规定最大长度（20位）！");
			return false;
		}
		if (this.isNotEmpty(this.longitude) && this.longitude.length() > 20) {
			super.setMessage("该请求参数longitude:[" + this.longitude + "]超过规定最大长度（20位）！");
			return false;
		}
		if (this.isNotEmpty(this.latitude) && this.latitude.length() > 20) {
			super.setMessage("该请求参数latitude:[" + this.latitude + "]超过规定最大长度（20位）！");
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
		if(super.isNotEmpty(latitude)) {
			sb.append("&latitude=" + latitude);
		}
		if(super.isNotEmpty(longitude)) {
			sb.append("&longitude=" + longitude);
		}
		if(super.isNotEmpty(nonceStr)) {
			sb.append("&nonceStr=" + nonceStr);
		}
		if(super.isNotEmpty(orgNo)) {
			sb.append("&orgNo=" + orgNo);
		}
		String value = sb.toString();
		value = value.substring(1);
		return value;
	}

}
