package com.cn.lnrcc.mshop.entity.app.cust.applet;

import java.util.HashMap;
import java.util.Map;

import com.cn.lnrcc.mshop.entity.BaseRespEntity;
/** 获取客户OPENID应答报文 */
public class GetCustOpenIdResponseEntity extends BaseRespEntity {

	/** 错误码 */
	private String errorCode = null;

	/** 错误信息 */
	private String errorMsg = null;

	/** 随机字符串 */
	private String nonceStr = null;

	/** 客户OPENID */
	private String custOpenId = null;

	/** 客户SESSIONKEY */
	private String custSessionKey = null;

	/** 手机号 */
	private String phone = null;

	/** 网点机构 */
	private String outletsOrg = null;

	/** 法人机构 */
	private String artifOrg = null;

	/** 经度 */
	private String longitude = null;

	/** 纬度 */
	private String latitude = null;

	/** 客户昵称 */
	private String custNicknm = null;

	/** 头像图片 */
	private String headscpImg = null;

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
	 * @return 客户OPENID
	 */
	public String getCustOpenId() {
		return this.custOpenId;
	}

	/**
	 * @param 客户OPENID
	 */
	public void setCustOpenId(String custOpenId) {
		this.custOpenId = custOpenId;
	}

	/**
	 * @return 客户SESSIONKEY
	 */
	public String getCustSessionKey() {
		return this.custSessionKey;
	}

	/**
	 * @param 客户SESSIONKEY
	 */
	public void setCustSessionKey(String custSessionKey) {
		this.custSessionKey = custSessionKey;
	}

	/**
	 * @return 手机号
	 */
	public String getPhone() {
		return this.phone;
	}

	/**
	 * @param 手机号
	 */
	public void setPhone(String phone) {
		this.phone = phone;
	}

	/**
	 * @return 网点机构
	 */
	public String getOutletsOrg() {
		return this.outletsOrg;
	}

	/**
	 * @param 网点机构
	 */
	public void setOutletsOrg(String outletsOrg) {
		this.outletsOrg = outletsOrg;
	}

	/**
	 * @return 法人机构
	 */
	public String getArtifOrg() {
		return this.artifOrg;
	}

	/**
	 * @param 法人机构
	 */
	public void setArtifOrg(String artifOrg) {
		this.artifOrg = artifOrg;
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
	 * @return 客户昵称
	 */
	public String getCustNicknm() {
		return this.custNicknm;
	}

	/**
	 * @param 客户昵称
	 */
	public void setCustNicknm(String custNicknm) {
		this.custNicknm = custNicknm;
	}

	/**
	 * @return 头像图片
	 */
	public String getHeadscpImg() {
		return this.headscpImg;
	}

	/**
	 * @param 头像图片
	 */
	public void setHeadscpImg(String headscpImg) {
		this.headscpImg = headscpImg;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getGetCustOpenIdResponseEntityMap() {

		Map<String, Object> getCustOpenIdResponseEntityMap = new HashMap<String, Object>();
		getCustOpenIdResponseEntityMap.put("header", this.getGetCustOpenIdResponseEntityHeaderMap());
		getCustOpenIdResponseEntityMap.put("body", this.getGetCustOpenIdResponseEntityBodyMap());
		return getCustOpenIdResponseEntityMap;
	}

	/**
	 * @返回报文头Map报文格式
	 */
	public Map<String, Object> getGetCustOpenIdResponseEntityHeaderMap() {

		return super.getRespEntityMap();
	}

	/**
	 * @返回报文体Map报文格式
	 */
	public Map<String, Object> getGetCustOpenIdResponseEntityBodyMap() {

		Map<String, Object> getCustOpenIdResponseEntityBodyMap = new HashMap<String, Object>();
		if (super.isNotEmpty(this.errorCode)) {
			// 错误码
			getCustOpenIdResponseEntityBodyMap.put("errorCode", this.errorCode);
		}
		if (super.isNotEmpty(this.errorMsg)) {
			// 错误信息
			getCustOpenIdResponseEntityBodyMap.put("errorMsg", this.errorMsg);
		}
		if (super.isNotEmpty(this.nonceStr)) {
			// 随机字符串
			getCustOpenIdResponseEntityBodyMap.put("nonceStr", this.nonceStr);
		}
		if (super.isNotEmpty(this.custOpenId)) {
			// 客户OPENID
			getCustOpenIdResponseEntityBodyMap.put("custOpenId", this.custOpenId);
		}
		if (super.isNotEmpty(this.custSessionKey)) {
			// 客户SESSIONKEY
			getCustOpenIdResponseEntityBodyMap.put("custSessionKey", this.custSessionKey);
		}
		if (super.isNotEmpty(this.phone)) {
			// 手机号
			getCustOpenIdResponseEntityBodyMap.put("phone", this.phone);
		}
		if (super.isNotEmpty(this.outletsOrg)) {
			// 网点机构
			getCustOpenIdResponseEntityBodyMap.put("outletsOrg", this.outletsOrg);
		}
		if (super.isNotEmpty(this.artifOrg)) {
			// 法人机构
			getCustOpenIdResponseEntityBodyMap.put("artifOrg", this.artifOrg);
		}
		if (super.isNotEmpty(this.longitude)) {
			// 经度
			getCustOpenIdResponseEntityBodyMap.put("longitude", this.longitude);
		}
		if (super.isNotEmpty(this.latitude)) {
			// 纬度
			getCustOpenIdResponseEntityBodyMap.put("latitude", this.latitude);
		}
		if (super.isNotEmpty(this.custNicknm)) {
			// 客户昵称
			getCustOpenIdResponseEntityBodyMap.put("custNicknm", this.custNicknm);
		}
		if (super.isNotEmpty(this.headscpImg)) {
			// 头像图片
			getCustOpenIdResponseEntityBodyMap.put("headscpImg", this.headscpImg);
		}
		return getCustOpenIdResponseEntityBodyMap;
	}

	/**
	 * @Map报文
	 */
	public void setGetCustOpenIdResponseEntityMap(Map<String, Object> getCustOpenIdResponseEntityMap) {

        this.setGetCustOpenIdResponseEntityHeaderMap((Map<String, Object>) getCustOpenIdResponseEntityMap.get("header"));
        this.setGetCustOpenIdResponseEntityBodyMap((Map<String, Object>) getCustOpenIdResponseEntityMap.get("body"));
	}

	/**
	 * @报文头Map报文
	 */
	public void setGetCustOpenIdResponseEntityHeaderMap(Map<String, Object> getCustOpenIdResponseEntityHeaderMap) {

        super.setRespEntityMap(getCustOpenIdResponseEntityHeaderMap);
	}

	/**
	 * @报文体Map报文
	 */
	public void setGetCustOpenIdResponseEntityBodyMap(Map<String, Object> getCustOpenIdResponseEntityBodyMap) {

		// 错误码
		if (super.isNotEmpty(getCustOpenIdResponseEntityBodyMap.get("errorCode"))) {
			this.errorCode = objToString(getCustOpenIdResponseEntityBodyMap.get("errorCode"));
		}

		// 错误信息
		if (super.isNotEmpty(getCustOpenIdResponseEntityBodyMap.get("errorMsg"))) {
			this.errorMsg = objToString(getCustOpenIdResponseEntityBodyMap.get("errorMsg"));
		}

		// 随机字符串
		if (super.isNotEmpty(getCustOpenIdResponseEntityBodyMap.get("nonceStr"))) {
			this.nonceStr = objToString(getCustOpenIdResponseEntityBodyMap.get("nonceStr"));
		}

		// 客户OPENID
		if (super.isNotEmpty(getCustOpenIdResponseEntityBodyMap.get("custOpenId"))) {
			this.custOpenId = objToString(getCustOpenIdResponseEntityBodyMap.get("custOpenId"));
		}

		// 客户SESSIONKEY
		if (super.isNotEmpty(getCustOpenIdResponseEntityBodyMap.get("custSessionKey"))) {
			this.custSessionKey = objToString(getCustOpenIdResponseEntityBodyMap.get("custSessionKey"));
		}

		// 手机号
		if (super.isNotEmpty(getCustOpenIdResponseEntityBodyMap.get("phone"))) {
			this.phone = objToString(getCustOpenIdResponseEntityBodyMap.get("phone"));
		}

		// 网点机构
		if (super.isNotEmpty(getCustOpenIdResponseEntityBodyMap.get("outletsOrg"))) {
			this.outletsOrg = objToString(getCustOpenIdResponseEntityBodyMap.get("outletsOrg"));
		}

		// 法人机构
		if (super.isNotEmpty(getCustOpenIdResponseEntityBodyMap.get("artifOrg"))) {
			this.artifOrg = objToString(getCustOpenIdResponseEntityBodyMap.get("artifOrg"));
		}

		// 经度
		if (super.isNotEmpty(getCustOpenIdResponseEntityBodyMap.get("longitude"))) {
			this.longitude = objToString(getCustOpenIdResponseEntityBodyMap.get("longitude"));
		}

		// 纬度
		if (super.isNotEmpty(getCustOpenIdResponseEntityBodyMap.get("latitude"))) {
			this.latitude = objToString(getCustOpenIdResponseEntityBodyMap.get("latitude"));
		}

		// 客户昵称
		if (super.isNotEmpty(getCustOpenIdResponseEntityBodyMap.get("custNicknm"))) {
			this.custNicknm = objToString(getCustOpenIdResponseEntityBodyMap.get("custNicknm"));
		}

		// 头像图片
		if (super.isNotEmpty(getCustOpenIdResponseEntityBodyMap.get("headscpImg"))) {
			this.headscpImg = objToString(getCustOpenIdResponseEntityBodyMap.get("headscpImg"));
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
		if (this.isEmpty(this.custOpenId)) {
			super.setMessage("该请求参数custOpenId为空！");
			return false;
		}
		if (this.isEmpty(this.custSessionKey)) {
			super.setMessage("该请求参数custSessionKey为空！");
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
		if (this.isNotEmpty(this.phone) && this.phone.length() > 11) {
			super.setMessage("该请求参数phone:[" + this.phone + "]超过规定最大长度（11位）！");
			return false;
		}
		if (this.isNotEmpty(this.outletsOrg) && this.outletsOrg.length() > 10) {
			super.setMessage("该请求参数outletsOrg:[" + this.outletsOrg + "]超过规定最大长度（10位）！");
			return false;
		}
		if (this.isNotEmpty(this.artifOrg) && this.artifOrg.length() > 10) {
			super.setMessage("该请求参数artifOrg:[" + this.artifOrg + "]超过规定最大长度（10位）！");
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
		if(super.isNotEmpty(artifOrg)) {
			sb.append("&artifOrg=" + artifOrg);
		}
		if(super.isNotEmpty(custNicknm)) {
			sb.append("&custNicknm=" + custNicknm);
		}
		if(super.isNotEmpty(custOpenId)) {
			sb.append("&custOpenId=" + custOpenId);
		}
		if(super.isNotEmpty(custSessionKey)) {
			sb.append("&custSessionKey=" + custSessionKey);
		}
		if(super.isNotEmpty(errorCode)) {
			sb.append("&errorCode=" + errorCode);
		}
		if(super.isNotEmpty(errorMsg)) {
			sb.append("&errorMsg=" + errorMsg);
		}
		if(super.isNotEmpty(headscpImg)) {
			sb.append("&headscpImg=" + headscpImg);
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
		if(super.isNotEmpty(outletsOrg)) {
			sb.append("&outletsOrg=" + outletsOrg);
		}
		if(super.isNotEmpty(phone)) {
			sb.append("&phone=" + phone);
		}
		String value = sb.toString();
		value = value.substring(1);
		return value;
	}

}
