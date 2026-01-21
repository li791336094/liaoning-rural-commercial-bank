package com.cn.lnrcc.mshop.entity.app.cust.applet;

import java.util.HashMap;
import java.util.Map;

import com.cn.lnrcc.mshop.entity.BaseReqEntity;
/** 获取附近商户列表请求报文 */
public class GetNearbyMchntListRequestEntity extends BaseReqEntity {

	/** 随机字符串 */
	private String nonceStr = null;

	/** 商户号 */
	private String mchntNo = null;

	/** 客户唯一标识 */
	private String custTokenId = null;

	/** 距离等级 */
	private String distanceGrade = null;

	/** 纬度 */
	private String latitude = null;

	/** 经度 */
	private String longitude = null;

	/** 一级标签 */
	private String oneLevelTag = null;

	/** 二级标签 */
	private String twoLevelTag = null;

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
	 * @return 距离等级
	 */
	public String getDistanceGrade() {
		return this.distanceGrade;
	}

	/**
	 * @param 距离等级
	 */
	public void setDistanceGrade(String distanceGrade) {
		this.distanceGrade = distanceGrade;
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
	 * @return 一级标签
	 */
	public String getOneLevelTag() {
		return this.oneLevelTag;
	}

	/**
	 * @param 一级标签
	 */
	public void setOneLevelTag(String oneLevelTag) {
		this.oneLevelTag = oneLevelTag;
	}

	/**
	 * @return 二级标签
	 */
	public String getTwoLevelTag() {
		return this.twoLevelTag;
	}

	/**
	 * @param 二级标签
	 */
	public void setTwoLevelTag(String twoLevelTag) {
		this.twoLevelTag = twoLevelTag;
	}

	/**
	 * 实例化接口
	 * @param mpParam 接收到的Map格式报文
	 */
	public static GetNearbyMchntListRequestEntity getGetNearbyMchntListRequestEntity(String appKey, Map<String, Object> mpParam) {
		GetNearbyMchntListRequestEntity getNearbyMchntListRequestEntity = new GetNearbyMchntListRequestEntity();
		getNearbyMchntListRequestEntity.setAppKey(appKey);
		getNearbyMchntListRequestEntity.setGetNearbyMchntListRequestEntityMap(mpParam);
		return getNearbyMchntListRequestEntity;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getGetNearbyMchntListRequestEntityMap() {

		Map<String, Object> getNearbyMchntListRequestEntityMap = new HashMap<String, Object>();
		getNearbyMchntListRequestEntityMap.put("header", this.getGetNearbyMchntListRequestEntityHeaderMap());
		getNearbyMchntListRequestEntityMap.put("body", this.getGetNearbyMchntListRequestEntityBodyMap());
		return getNearbyMchntListRequestEntityMap;
	}

	/**
	 * @返回报文头Map报文格式
	 */
	public Map<String, Object> getGetNearbyMchntListRequestEntityHeaderMap() {

		return super.getReqEntityMap();
	}

	/**
	 * @返回报文体Map报文格式
	 */
	public Map<String, Object> getGetNearbyMchntListRequestEntityBodyMap() {

		Map<String, Object> getNearbyMchntListRequestEntityBodyMap = new HashMap<String, Object>();
		if (super.isNotEmpty(this.nonceStr)) {
			// 随机字符串
			getNearbyMchntListRequestEntityBodyMap.put("nonceStr", this.nonceStr);
		}
		if (super.isNotEmpty(this.mchntNo)) {
			// 商户号
			getNearbyMchntListRequestEntityBodyMap.put("mchntNo", this.mchntNo);
		}
		if (super.isNotEmpty(this.custTokenId)) {
			// 客户唯一标识
			getNearbyMchntListRequestEntityBodyMap.put("custTokenId", this.custTokenId);
		}
		if (super.isNotEmpty(this.distanceGrade)) {
			// 距离等级
			getNearbyMchntListRequestEntityBodyMap.put("distanceGrade", this.distanceGrade);
		}
		if (super.isNotEmpty(this.latitude)) {
			// 纬度
			getNearbyMchntListRequestEntityBodyMap.put("latitude", this.latitude);
		}
		if (super.isNotEmpty(this.longitude)) {
			// 经度
			getNearbyMchntListRequestEntityBodyMap.put("longitude", this.longitude);
		}
		if (super.isNotEmpty(this.oneLevelTag)) {
			// 一级标签
			getNearbyMchntListRequestEntityBodyMap.put("oneLevelTag", this.oneLevelTag);
		}
		if (super.isNotEmpty(this.twoLevelTag)) {
			// 二级标签
			getNearbyMchntListRequestEntityBodyMap.put("twoLevelTag", this.twoLevelTag);
		}
		return getNearbyMchntListRequestEntityBodyMap;
	}

	/**
	 * @Map报文
	 */
	public void setGetNearbyMchntListRequestEntityMap(Map<String, Object> getNearbyMchntListRequestEntityMap) {

        this.setGetNearbyMchntListRequestEntityHeaderMap((Map<String, Object>) getNearbyMchntListRequestEntityMap.get("header"));
        this.setGetNearbyMchntListRequestEntityBodyMap((Map<String, Object>) getNearbyMchntListRequestEntityMap.get("body"));
	}

	/**
	 * @报文头Map报文
	 */
	public void setGetNearbyMchntListRequestEntityHeaderMap(Map<String, Object> getNearbyMchntListRequestEntityHeaderMap) {

        super.setReqEntityMap(getNearbyMchntListRequestEntityHeaderMap);
	}

	/**
	 * @报文体Map报文
	 */
	public void setGetNearbyMchntListRequestEntityBodyMap(Map<String, Object> getNearbyMchntListRequestEntityBodyMap) {

		// 随机字符串
		if (super.isNotEmpty(getNearbyMchntListRequestEntityBodyMap.get("nonceStr"))) {
			this.nonceStr = objToString(getNearbyMchntListRequestEntityBodyMap.get("nonceStr"));
		}

		// 商户号
		if (super.isNotEmpty(getNearbyMchntListRequestEntityBodyMap.get("mchntNo"))) {
			this.mchntNo = objToString(getNearbyMchntListRequestEntityBodyMap.get("mchntNo"));
		}

		// 客户唯一标识
		if (super.isNotEmpty(getNearbyMchntListRequestEntityBodyMap.get("custTokenId"))) {
			this.custTokenId = objToString(getNearbyMchntListRequestEntityBodyMap.get("custTokenId"));
		}

		// 距离等级
		if (super.isNotEmpty(getNearbyMchntListRequestEntityBodyMap.get("distanceGrade"))) {
			this.distanceGrade = objToString(getNearbyMchntListRequestEntityBodyMap.get("distanceGrade"));
		}

		// 纬度
		if (super.isNotEmpty(getNearbyMchntListRequestEntityBodyMap.get("latitude"))) {
			this.latitude = objToString(getNearbyMchntListRequestEntityBodyMap.get("latitude"));
		}

		// 经度
		if (super.isNotEmpty(getNearbyMchntListRequestEntityBodyMap.get("longitude"))) {
			this.longitude = objToString(getNearbyMchntListRequestEntityBodyMap.get("longitude"));
		}

		// 一级标签
		if (super.isNotEmpty(getNearbyMchntListRequestEntityBodyMap.get("oneLevelTag"))) {
			this.oneLevelTag = objToString(getNearbyMchntListRequestEntityBodyMap.get("oneLevelTag"));
		}

		// 二级标签
		if (super.isNotEmpty(getNearbyMchntListRequestEntityBodyMap.get("twoLevelTag"))) {
			this.twoLevelTag = objToString(getNearbyMchntListRequestEntityBodyMap.get("twoLevelTag"));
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
		if (this.isEmpty(this.latitude)) {
			super.setMessage("该请求参数latitude为空！");
			return false;
		}
		if (this.isEmpty(this.longitude)) {
			super.setMessage("该请求参数longitude为空！");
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
		if (this.isNotEmpty(this.distanceGrade) && this.distanceGrade.length() > 1) {
			super.setMessage("该请求参数distanceGrade:[" + this.distanceGrade + "]超过规定最大长度（1位）！");
			return false;
		}
		if (this.isNotEmpty(this.latitude) && this.latitude.length() > 100) {
			super.setMessage("该请求参数latitude:[" + this.latitude + "]超过规定最大长度（100位）！");
			return false;
		}
		if (this.isNotEmpty(this.longitude) && this.longitude.length() > 100) {
			super.setMessage("该请求参数longitude:[" + this.longitude + "]超过规定最大长度（100位）！");
			return false;
		}
		if (this.isNotEmpty(this.oneLevelTag) && this.oneLevelTag.length() > 5) {
			super.setMessage("该请求参数oneLevelTag:[" + this.oneLevelTag + "]超过规定最大长度（5位）！");
			return false;
		}
		if (this.isNotEmpty(this.twoLevelTag) && this.twoLevelTag.length() > 5) {
			super.setMessage("该请求参数twoLevelTag:[" + this.twoLevelTag + "]超过规定最大长度（5位）！");
			return false;
		}
		return true;
	}

	public String toString() {
		StringBuilder sb = new StringBuilder();
		if(super.isNotEmpty(custTokenId)) {
			sb.append("&custTokenId=" + custTokenId);
		}
		if(super.isNotEmpty(distanceGrade)) {
			sb.append("&distanceGrade=" + distanceGrade);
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
		if(super.isNotEmpty(oneLevelTag)) {
			sb.append("&oneLevelTag=" + oneLevelTag);
		}
		if(super.isNotEmpty(twoLevelTag)) {
			sb.append("&twoLevelTag=" + twoLevelTag);
		}
		String value = sb.toString();
		value = value.substring(1);
		return value;
	}

}
