package com.cn.lnrcc.mshop.entity.app.cust.applet;

import java.util.HashMap;
import java.util.Map;

import com.cn.lnrcc.mshop.entity.BaseReqEntity;
/** 获取客户OPENID请求报文 */
public class GetCustOpenIdRequestEntity extends BaseReqEntity {

	/** 随机字符串 */
	private String nonceStr = null;

	/** 商户号 */
	private String mchntNo = null;

	/** 客户权限码 */
	private String jsCode = null;

	/** 客户端IP */
	private String clientIp = null;

	/** 定位标识 0-开启 1-未开启 */
	private String fixBitIdent = null;

	/** 经度 */
	private String longitude = null;

	/** 纬度 */
	private String latitude = null;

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
	 * @return 商户号
	 */
	public String getMchntNo() {
		return this.mchntNo;
	}

	/**
	 * @param 商户号
	 */
	public void setMchntNo(String mchntNo) {
		this.mchntNo = mchntNo;
	}

	/**
	 * @return 客户权限码
	 */
	public String getJsCode() {
		return this.jsCode;
	}

	/**
	 * @param 客户权限码
	 */
	public void setJsCode(String jsCode) {
		this.jsCode = jsCode;
	}

	/**
	 * @return 客户端IP
	 */
	public String getClientIp() {
		return this.clientIp;
	}

	/**
	 * @param 客户端IP
	 */
	public void setClientIp(String clientIp) {
		this.clientIp = clientIp;
	}

	/**
	 * @return 定位标识 0-开启 1-未开启
	 */
	public String getFixBitIdent() {
		return this.fixBitIdent;
	}

	/**
	 * @param 定位标识 0-开启 1-未开启
	 */
	public void setFixBitIdent(String fixBitIdent) {
		this.fixBitIdent = fixBitIdent;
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
	 * 实例化接口
	 * @param mpParam 接收到的Map格式报文
	 */
	public static GetCustOpenIdRequestEntity getGetCustOpenIdRequestEntity(String appKey, Map<String, Object> mpParam) {
		GetCustOpenIdRequestEntity getCustOpenIdRequestEntity = new GetCustOpenIdRequestEntity();
		getCustOpenIdRequestEntity.setAppKey(appKey);
		getCustOpenIdRequestEntity.setGetCustOpenIdRequestEntityMap(mpParam);
		return getCustOpenIdRequestEntity;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getGetCustOpenIdRequestEntityMap() {

		Map<String, Object> getCustOpenIdRequestEntityMap = new HashMap<String, Object>();
		getCustOpenIdRequestEntityMap.put("header", this.getGetCustOpenIdRequestEntityHeaderMap());
		getCustOpenIdRequestEntityMap.put("body", this.getGetCustOpenIdRequestEntityBodyMap());
		return getCustOpenIdRequestEntityMap;
	}

	/**
	 * @返回报文头Map报文格式
	 */
	public Map<String, Object> getGetCustOpenIdRequestEntityHeaderMap() {

		return super.getReqEntityMap();
	}

	/**
	 * @返回报文体Map报文格式
	 */
	public Map<String, Object> getGetCustOpenIdRequestEntityBodyMap() {

		Map<String, Object> getCustOpenIdRequestEntityBodyMap = new HashMap<String, Object>();
		if (super.isNotEmpty(this.nonceStr)) {
			// 随机字符串
			getCustOpenIdRequestEntityBodyMap.put("nonceStr", this.nonceStr);
		}
		if (super.isNotEmpty(this.mchntNo)) {
			// 商户号
			getCustOpenIdRequestEntityBodyMap.put("mchntNo", this.mchntNo);
		}
		if (super.isNotEmpty(this.jsCode)) {
			// 客户权限码
			getCustOpenIdRequestEntityBodyMap.put("jsCode", this.jsCode);
		}
		if (super.isNotEmpty(this.clientIp)) {
			// 客户端IP
			getCustOpenIdRequestEntityBodyMap.put("clientIp", this.clientIp);
		}
		if (super.isNotEmpty(this.fixBitIdent)) {
			// 定位标识 0开启 1未开启
			getCustOpenIdRequestEntityBodyMap.put("fixBitIdent", this.fixBitIdent);
		}
		if (super.isNotEmpty(this.longitude)) {
			// 经度
			getCustOpenIdRequestEntityBodyMap.put("longitude", this.longitude);
		}
		if (super.isNotEmpty(this.latitude)) {
			// 纬度
			getCustOpenIdRequestEntityBodyMap.put("latitude", this.latitude);
		}
		return getCustOpenIdRequestEntityBodyMap;
	}

	/**
	 * @Map报文
	 */
	public void setGetCustOpenIdRequestEntityMap(Map<String, Object> getCustOpenIdRequestEntityMap) {

        this.setGetCustOpenIdRequestEntityHeaderMap((Map<String, Object>) getCustOpenIdRequestEntityMap.get("header"));
        this.setGetCustOpenIdRequestEntityBodyMap((Map<String, Object>) getCustOpenIdRequestEntityMap.get("body"));
	}

	/**
	 * @报文头Map报文
	 */
	public void setGetCustOpenIdRequestEntityHeaderMap(Map<String, Object> getCustOpenIdRequestEntityHeaderMap) {

        super.setReqEntityMap(getCustOpenIdRequestEntityHeaderMap);
	}

	/**
	 * @报文体Map报文
	 */
	public void setGetCustOpenIdRequestEntityBodyMap(Map<String, Object> getCustOpenIdRequestEntityBodyMap) {

		// 随机字符串
		if (super.isNotEmpty(getCustOpenIdRequestEntityBodyMap.get("nonceStr"))) {
			this.nonceStr = objToString(getCustOpenIdRequestEntityBodyMap.get("nonceStr"));
		}

		// 商户号
		if (super.isNotEmpty(getCustOpenIdRequestEntityBodyMap.get("mchntNo"))) {
			this.mchntNo = objToString(getCustOpenIdRequestEntityBodyMap.get("mchntNo"));
		}

		// 客户权限码
		if (super.isNotEmpty(getCustOpenIdRequestEntityBodyMap.get("jsCode"))) {
			this.jsCode = objToString(getCustOpenIdRequestEntityBodyMap.get("jsCode"));
		}

		// 客户端IP
		if (super.isNotEmpty(getCustOpenIdRequestEntityBodyMap.get("clientIp"))) {
			this.clientIp = objToString(getCustOpenIdRequestEntityBodyMap.get("clientIp"));
		}

		// 定位标识 0开启 1未开启
		if (super.isNotEmpty(getCustOpenIdRequestEntityBodyMap.get("fixBitIdent"))) {
			this.fixBitIdent = objToString(getCustOpenIdRequestEntityBodyMap.get("fixBitIdent"));
		}

		// 经度
		if (super.isNotEmpty(getCustOpenIdRequestEntityBodyMap.get("longitude"))) {
			this.longitude = objToString(getCustOpenIdRequestEntityBodyMap.get("longitude"));
		}

		// 纬度
		if (super.isNotEmpty(getCustOpenIdRequestEntityBodyMap.get("latitude"))) {
			this.latitude = objToString(getCustOpenIdRequestEntityBodyMap.get("latitude"));
		}

	}

	/**
	 * 对报文摘要信息校验
	 * @return true:校验摘要信息正常 false:校验摘要信息异常
	 */
	public boolean checkDigest() {
		String digest = this.toString() + "&timestamp=" + super.getTimestamp() + super.getAppKey();
		return super.checkDigest(digest);
	}

	/**
	 * 对报文中非空字段校验
	 * @return true:校验必须字段正常 false:校验必须字段异常
	 */
	public boolean checkIsEmpty() {
		if (this.isEmpty(this.nonceStr)) {
			super.setMessage("该请求参数nonceStr为空！");
			return false;
		}
		if (this.isEmpty(this.mchntNo)) {
			super.setMessage("该请求参数mchntNo为空！");
			return false;
		}
		if (this.isEmpty(this.jsCode)) {
			super.setMessage("该请求参数jsCode为空！");
			return false;
		}
		return true;
	}

	/**
	 * 对报文中规定最大长度的字段校验
	 * @return true:校验规定最大长度的字段正常 false:校验规定最大长度的字段异常
	 */
	public boolean checkOverBit() {
		if (this.isNotEmpty(this.nonceStr) && this.nonceStr.length() > 32) {
			super.setMessage("该请求参数nonceStr:[" + this.nonceStr + "]超过规定最大长度（32位）！");
			return false;
		}
		if (this.isNotEmpty(this.mchntNo) && this.mchntNo.length() > 15) {
			super.setMessage("该请求参数mchntNo:[" + this.mchntNo + "]超过规定最大长度（15位）！");
			return false;
		}
		if (this.isNotEmpty(this.clientIp) && this.clientIp.length() > 50) {
			super.setMessage("该请求参数clientIp:[" + this.clientIp + "]超过规定最大长度（50位）！");
			return false;
		}
		if (this.isNotEmpty(this.fixBitIdent) && this.fixBitIdent.length() > 20) {
			super.setMessage("该请求参数fixBitIdent:[" + this.fixBitIdent + "]超过规定最大长度（20位）！");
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
		if(super.isNotEmpty(clientIp)) {
			sb.append("&clientIp=" + clientIp);
		}
		if(super.isNotEmpty(fixBitIdent)) {
			sb.append("&fixBitIdent=" + fixBitIdent);
		}
		if(super.isNotEmpty(jsCode)) {
			sb.append("&jsCode=" + jsCode);
		}
		if(super.isNotEmpty(latitude)) {
			sb.append("&latitude=" + latitude);
		}
		if(super.isNotEmpty(longitude)) {
			sb.append("&longitude=" + longitude);
		}
		if(super.isNotEmpty(mchntNo)) {
			sb.append("&mchntNo=" + mchntNo);
		}
		if(super.isNotEmpty(nonceStr)) {
			sb.append("&nonceStr=" + nonceStr);
		}
		String value = sb.toString();
		value = value.substring(1);
		return value;
	}

}
