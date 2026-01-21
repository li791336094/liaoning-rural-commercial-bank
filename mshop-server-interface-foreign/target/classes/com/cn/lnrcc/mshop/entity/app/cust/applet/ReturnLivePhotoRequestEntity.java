package com.cn.lnrcc.mshop.entity.app.cust.applet;

import java.util.HashMap;
import java.util.Map;

import com.cn.lnrcc.mshop.entity.BaseReqEntity;
/** 返回截取现场照片的结果请求报文 */
public class ReturnLivePhotoRequestEntity extends BaseReqEntity {

	/** 随机字符串 */
	private String nonceStr = null;

	/** 商户号 */
	private String mchntNo = null;

	/** 客户唯一标识 */
	private String custTokenId = null;

	/** 图片BASE64-1 */
	private String data1 = null;

	/** 图片BASE65-2 */
	private String data2 = null;

	/** 经度 */
	private String longitude = null;

	/** 纬度 */
	private String latitude = null;

	/** 设备号（用户id） */
	private String deviceNum = null;

	/** 坐席柜员号 */
	private String tellerNo = null;

	/** 交易码 */
	private String tradeCode = null;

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
	 * @return 客户唯一标识
	 */
	public String getCustTokenId() {
		return this.custTokenId;
	}

	/**
	 * @param 客户唯一标识
	 */
	public void setCustTokenId(String custTokenId) {
		this.custTokenId = custTokenId;
	}

	/**
	 * @return 图片BASE64-1
	 */
	public String getData1() {
		return this.data1;
	}

	/**
	 * @param 图片BASE64-1
	 */
	public void setData1(String data1) {
		this.data1 = data1;
	}

	/**
	 * @return 图片BASE65-2
	 */
	public String getData2() {
		return this.data2;
	}

	/**
	 * @param 图片BASE65-2
	 */
	public void setData2(String data2) {
		this.data2 = data2;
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
	 * @return 设备号（用户id）
	 */
	public String getDeviceNum() {
		return this.deviceNum;
	}

	/**
	 * @param 设备号（用户id）
	 */
	public void setDeviceNum(String deviceNum) {
		this.deviceNum = deviceNum;
	}

	/**
	 * @return 坐席柜员号
	 */
	public String getTellerNo() {
		return this.tellerNo;
	}

	/**
	 * @param 坐席柜员号
	 */
	public void setTellerNo(String tellerNo) {
		this.tellerNo = tellerNo;
	}

	/**
	 * @return 交易码
	 */
	public String getTradeCode() {
		return this.tradeCode;
	}

	/**
	 * @param 交易码
	 */
	public void setTradeCode(String tradeCode) {
		this.tradeCode = tradeCode;
	}

	/**
	 * 实例化接口
	 * @param mpParam 接收到的Map格式报文
	 */
	public static ReturnLivePhotoRequestEntity getReturnLivePhotoRequestEntity(String appKey, Map<String, Object> mpParam) {
		ReturnLivePhotoRequestEntity returnLivePhotoRequestEntity = new ReturnLivePhotoRequestEntity();
		returnLivePhotoRequestEntity.setAppKey(appKey);
		returnLivePhotoRequestEntity.setReturnLivePhotoRequestEntityMap(mpParam);
		return returnLivePhotoRequestEntity;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getReturnLivePhotoRequestEntityMap() {

		Map<String, Object> returnLivePhotoRequestEntityMap = new HashMap<String, Object>();
		returnLivePhotoRequestEntityMap.put("header", this.getReturnLivePhotoRequestEntityHeaderMap());
		returnLivePhotoRequestEntityMap.put("body", this.getReturnLivePhotoRequestEntityBodyMap());
		return returnLivePhotoRequestEntityMap;
	}

	/**
	 * @返回报文头Map报文格式
	 */
	public Map<String, Object> getReturnLivePhotoRequestEntityHeaderMap() {

		return super.getReqEntityMap();
	}

	/**
	 * @返回报文体Map报文格式
	 */
	public Map<String, Object> getReturnLivePhotoRequestEntityBodyMap() {

		Map<String, Object> returnLivePhotoRequestEntityBodyMap = new HashMap<String, Object>();
		if (super.isNotEmpty(this.nonceStr)) {
			// 随机字符串
			returnLivePhotoRequestEntityBodyMap.put("nonceStr", this.nonceStr);
		}
		if (super.isNotEmpty(this.mchntNo)) {
			// 商户号
			returnLivePhotoRequestEntityBodyMap.put("mchntNo", this.mchntNo);
		}
		if (super.isNotEmpty(this.custTokenId)) {
			// 客户唯一标识
			returnLivePhotoRequestEntityBodyMap.put("custTokenId", this.custTokenId);
		}
		if (super.isNotEmpty(this.data1)) {
			// 图片BASE641
			returnLivePhotoRequestEntityBodyMap.put("data1", this.data1);
		}
		if (super.isNotEmpty(this.data2)) {
			// 图片BASE652
			returnLivePhotoRequestEntityBodyMap.put("data2", this.data2);
		}
		if (super.isNotEmpty(this.longitude)) {
			// 经度
			returnLivePhotoRequestEntityBodyMap.put("longitude", this.longitude);
		}
		if (super.isNotEmpty(this.latitude)) {
			// 纬度
			returnLivePhotoRequestEntityBodyMap.put("latitude", this.latitude);
		}
		if (super.isNotEmpty(this.deviceNum)) {
			// 设备号（用户id）
			returnLivePhotoRequestEntityBodyMap.put("deviceNum", this.deviceNum);
		}
		if (super.isNotEmpty(this.tellerNo)) {
			// 坐席柜员号
			returnLivePhotoRequestEntityBodyMap.put("tellerNo", this.tellerNo);
		}
		if (super.isNotEmpty(this.tradeCode)) {
			// 交易码
			returnLivePhotoRequestEntityBodyMap.put("tradeCode", this.tradeCode);
		}
		return returnLivePhotoRequestEntityBodyMap;
	}

	/**
	 * @Map报文
	 */
	public void setReturnLivePhotoRequestEntityMap(Map<String, Object> returnLivePhotoRequestEntityMap) {

        this.setReturnLivePhotoRequestEntityHeaderMap((Map<String, Object>) returnLivePhotoRequestEntityMap.get("header"));
        this.setReturnLivePhotoRequestEntityBodyMap((Map<String, Object>) returnLivePhotoRequestEntityMap.get("body"));
	}

	/**
	 * @报文头Map报文
	 */
	public void setReturnLivePhotoRequestEntityHeaderMap(Map<String, Object> returnLivePhotoRequestEntityHeaderMap) {

        super.setReqEntityMap(returnLivePhotoRequestEntityHeaderMap);
	}

	/**
	 * @报文体Map报文
	 */
	public void setReturnLivePhotoRequestEntityBodyMap(Map<String, Object> returnLivePhotoRequestEntityBodyMap) {

		// 随机字符串
		if (super.isNotEmpty(returnLivePhotoRequestEntityBodyMap.get("nonceStr"))) {
			this.nonceStr = objToString(returnLivePhotoRequestEntityBodyMap.get("nonceStr"));
		}

		// 商户号
		if (super.isNotEmpty(returnLivePhotoRequestEntityBodyMap.get("mchntNo"))) {
			this.mchntNo = objToString(returnLivePhotoRequestEntityBodyMap.get("mchntNo"));
		}

		// 客户唯一标识
		if (super.isNotEmpty(returnLivePhotoRequestEntityBodyMap.get("custTokenId"))) {
			this.custTokenId = objToString(returnLivePhotoRequestEntityBodyMap.get("custTokenId"));
		}

		// 图片BASE641
		if (super.isNotEmpty(returnLivePhotoRequestEntityBodyMap.get("data1"))) {
			this.data1 = objToString(returnLivePhotoRequestEntityBodyMap.get("data1"));
		}

		// 图片BASE652
		if (super.isNotEmpty(returnLivePhotoRequestEntityBodyMap.get("data2"))) {
			this.data2 = objToString(returnLivePhotoRequestEntityBodyMap.get("data2"));
		}

		// 经度
		if (super.isNotEmpty(returnLivePhotoRequestEntityBodyMap.get("longitude"))) {
			this.longitude = objToString(returnLivePhotoRequestEntityBodyMap.get("longitude"));
		}

		// 纬度
		if (super.isNotEmpty(returnLivePhotoRequestEntityBodyMap.get("latitude"))) {
			this.latitude = objToString(returnLivePhotoRequestEntityBodyMap.get("latitude"));
		}

		// 设备号（用户id）
		if (super.isNotEmpty(returnLivePhotoRequestEntityBodyMap.get("deviceNum"))) {
			this.deviceNum = objToString(returnLivePhotoRequestEntityBodyMap.get("deviceNum"));
		}

		// 坐席柜员号
		if (super.isNotEmpty(returnLivePhotoRequestEntityBodyMap.get("tellerNo"))) {
			this.tellerNo = objToString(returnLivePhotoRequestEntityBodyMap.get("tellerNo"));
		}

		// 交易码
		if (super.isNotEmpty(returnLivePhotoRequestEntityBodyMap.get("tradeCode"))) {
			this.tradeCode = objToString(returnLivePhotoRequestEntityBodyMap.get("tradeCode"));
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
		if (this.isEmpty(this.custTokenId)) {
			super.setMessage("该请求参数custTokenId为空！");
			return false;
		}
		if (this.isEmpty(this.data1)) {
			super.setMessage("该请求参数data1为空！");
			return false;
		}
		if (this.isEmpty(this.data2)) {
			super.setMessage("该请求参数data2为空！");
			return false;
		}
		if (this.isEmpty(this.longitude)) {
			super.setMessage("该请求参数longitude为空！");
			return false;
		}
		if (this.isEmpty(this.latitude)) {
			super.setMessage("该请求参数latitude为空！");
			return false;
		}
		if (this.isEmpty(this.deviceNum)) {
			super.setMessage("该请求参数deviceNum为空！");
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
		if (this.isNotEmpty(this.custTokenId) && this.custTokenId.length() > 32) {
			super.setMessage("该请求参数custTokenId:[" + this.custTokenId + "]超过规定最大长度（32位）！");
			return false;
		}
		if (this.isNotEmpty(this.data1) && this.data1.length() > 5000) {
			super.setMessage("该请求参数data1:[" + this.data1 + "]超过规定最大长度（5000位）！");
			return false;
		}
		if (this.isNotEmpty(this.data2) && this.data2.length() > 2000000) {
			super.setMessage("该请求参数data2:[" + this.data2 + "]超过规定最大长度（2000000位）！");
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
		if (this.isNotEmpty(this.deviceNum) && this.deviceNum.length() > 50) {
			super.setMessage("该请求参数deviceNum:[" + this.deviceNum + "]超过规定最大长度（50位）！");
			return false;
		}
		if (this.isNotEmpty(this.tellerNo) && this.tellerNo.length() > 10) {
			super.setMessage("该请求参数tellerNo:[" + this.tellerNo + "]超过规定最大长度（10位）！");
			return false;
		}
		if (this.isNotEmpty(this.tradeCode) && this.tradeCode.length() > 10) {
			super.setMessage("该请求参数tradeCode:[" + this.tradeCode + "]超过规定最大长度（10位）！");
			return false;
		}
		return true;
	}

	public String toString() {
		StringBuilder sb = new StringBuilder();
		if(super.isNotEmpty(custTokenId)) {
			sb.append("&custTokenId=" + custTokenId);
		}
		if(super.isNotEmpty(data1)) {
			sb.append("&data1=" + data1);
		}
		if(super.isNotEmpty(data2)) {
			sb.append("&data2=" + data2);
		}
		if(super.isNotEmpty(deviceNum)) {
			sb.append("&deviceNum=" + deviceNum);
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
		if(super.isNotEmpty(tellerNo)) {
			sb.append("&tellerNo=" + tellerNo);
		}
		if(super.isNotEmpty(tradeCode)) {
			sb.append("&tradeCode=" + tradeCode);
		}
		String value = sb.toString();
		value = value.substring(1);
		return value;
	}

}
