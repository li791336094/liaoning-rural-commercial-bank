package com.cn.lnrcc.mshop.entity.app.cust.applet;

import java.util.HashMap;
import java.util.Map;

import com.cn.lnrcc.mshop.entity.BaseReqEntity;
/** 获取客户网点信息请求报文 */
public class GetCustOutletsInfoRequestEntity extends BaseReqEntity {

	/** 随机字符串 */
	private String nonceStr = null;

	/** 定位标识 0-开启 1-未开启 */
	private String fixBitIdent = null;

	/** 当前机构 */
	private String curOrg = null;

	/** 商户号 */
	private String mchntNo = null;

	/** 客户唯一标识 */
	private String custTokenId = null;

	/** 网点编号 */
	private String networkId = null;

	/** 网点名称 */
	private String name = null;

	/** 所属支行编号 */
	private String branchId = null;

	/** 所属省份编号 */
	private String provinceId = null;

	/** 所属城市编号 */
	private String cityId = null;

	/** 所属区编号 */
	private String reginalId = null;

	/** 网点详细地址 */
	private String address = null;

	/** 网点状态 */
	private String status = null;

	/** 经度 */
	private String longitude = null;

	/** 纬度 */
	private String latitude = null;

	/** 距离 */
	private String distance = null;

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
	 * @return 当前机构
	 */
	public String getCurOrg() {
		return this.curOrg;
	}

	/**
	 * @param 当前机构
	 */
	public void setCurOrg(String curOrg) {
		this.curOrg = curOrg;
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
	 * @return 网点编号
	 */
	public String getNetworkId() {
		return this.networkId;
	}

	/**
	 * @param 网点编号
	 */
	public void setNetworkId(String networkId) {
		this.networkId = networkId;
	}

	/**
	 * @return 网点名称
	 */
	public String getName() {
		return this.name;
	}

	/**
	 * @param 网点名称
	 */
	public void setName(String name) {
		this.name = name;
	}

	/**
	 * @return 所属支行编号
	 */
	public String getBranchId() {
		return this.branchId;
	}

	/**
	 * @param 所属支行编号
	 */
	public void setBranchId(String branchId) {
		this.branchId = branchId;
	}

	/**
	 * @return 所属省份编号
	 */
	public String getProvinceId() {
		return this.provinceId;
	}

	/**
	 * @param 所属省份编号
	 */
	public void setProvinceId(String provinceId) {
		this.provinceId = provinceId;
	}

	/**
	 * @return 所属城市编号
	 */
	public String getCityId() {
		return this.cityId;
	}

	/**
	 * @param 所属城市编号
	 */
	public void setCityId(String cityId) {
		this.cityId = cityId;
	}

	/**
	 * @return 所属区编号
	 */
	public String getReginalId() {
		return this.reginalId;
	}

	/**
	 * @param 所属区编号
	 */
	public void setReginalId(String reginalId) {
		this.reginalId = reginalId;
	}

	/**
	 * @return 网点详细地址
	 */
	public String getAddress() {
		return this.address;
	}

	/**
	 * @param 网点详细地址
	 */
	public void setAddress(String address) {
		this.address = address;
	}

	/**
	 * @return 网点状态
	 */
	public String getStatus() {
		return this.status;
	}

	/**
	 * @param 网点状态
	 */
	public void setStatus(String status) {
		this.status = status;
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
	 * @return 距离
	 */
	public String getDistance() {
		return this.distance;
	}

	/**
	 * @param 距离
	 */
	public void setDistance(String distance) {
		this.distance = distance;
	}

	/**
	 * 实例化接口
	 * @param mpParam 接收到的Map格式报文
	 */
	public static GetCustOutletsInfoRequestEntity getGetCustOutletsInfoRequestEntity(String appKey, Map<String, Object> mpParam) {
		GetCustOutletsInfoRequestEntity getCustOutletsInfoRequestEntity = new GetCustOutletsInfoRequestEntity();
		getCustOutletsInfoRequestEntity.setAppKey(appKey);
		getCustOutletsInfoRequestEntity.setGetCustOutletsInfoRequestEntityMap(mpParam);
		return getCustOutletsInfoRequestEntity;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getGetCustOutletsInfoRequestEntityMap() {

		Map<String, Object> getCustOutletsInfoRequestEntityMap = new HashMap<String, Object>();
		getCustOutletsInfoRequestEntityMap.put("header", this.getGetCustOutletsInfoRequestEntityHeaderMap());
		getCustOutletsInfoRequestEntityMap.put("body", this.getGetCustOutletsInfoRequestEntityBodyMap());
		return getCustOutletsInfoRequestEntityMap;
	}

	/**
	 * @返回报文头Map报文格式
	 */
	public Map<String, Object> getGetCustOutletsInfoRequestEntityHeaderMap() {

		return super.getReqEntityMap();
	}

	/**
	 * @返回报文体Map报文格式
	 */
	public Map<String, Object> getGetCustOutletsInfoRequestEntityBodyMap() {

		Map<String, Object> getCustOutletsInfoRequestEntityBodyMap = new HashMap<String, Object>();
		if (super.isNotEmpty(this.nonceStr)) {
			// 随机字符串
			getCustOutletsInfoRequestEntityBodyMap.put("nonceStr", this.nonceStr);
		}
		if (super.isNotEmpty(this.fixBitIdent)) {
			// 定位标识 0开启 1未开启
			getCustOutletsInfoRequestEntityBodyMap.put("fixBitIdent", this.fixBitIdent);
		}
		if (super.isNotEmpty(this.curOrg)) {
			// 当前机构
			getCustOutletsInfoRequestEntityBodyMap.put("curOrg", this.curOrg);
		}
		if (super.isNotEmpty(this.mchntNo)) {
			// 商户号
			getCustOutletsInfoRequestEntityBodyMap.put("mchntNo", this.mchntNo);
		}
		if (super.isNotEmpty(this.custTokenId)) {
			// 客户唯一标识
			getCustOutletsInfoRequestEntityBodyMap.put("custTokenId", this.custTokenId);
		}
		if (super.isNotEmpty(this.networkId)) {
			// 网点编号
			getCustOutletsInfoRequestEntityBodyMap.put("networkId", this.networkId);
		}
		if (super.isNotEmpty(this.name)) {
			// 网点名称
			getCustOutletsInfoRequestEntityBodyMap.put("name", this.name);
		}
		if (super.isNotEmpty(this.branchId)) {
			// 所属支行编号
			getCustOutletsInfoRequestEntityBodyMap.put("branchId", this.branchId);
		}
		if (super.isNotEmpty(this.provinceId)) {
			// 所属省份编号
			getCustOutletsInfoRequestEntityBodyMap.put("provinceId", this.provinceId);
		}
		if (super.isNotEmpty(this.cityId)) {
			// 所属城市编号
			getCustOutletsInfoRequestEntityBodyMap.put("cityId", this.cityId);
		}
		if (super.isNotEmpty(this.reginalId)) {
			// 所属区编号
			getCustOutletsInfoRequestEntityBodyMap.put("reginalId", this.reginalId);
		}
		if (super.isNotEmpty(this.address)) {
			// 网点详细地址
			getCustOutletsInfoRequestEntityBodyMap.put("address", this.address);
		}
		if (super.isNotEmpty(this.status)) {
			// 网点状态
			getCustOutletsInfoRequestEntityBodyMap.put("status", this.status);
		}
		if (super.isNotEmpty(this.longitude)) {
			// 经度
			getCustOutletsInfoRequestEntityBodyMap.put("longitude", this.longitude);
		}
		if (super.isNotEmpty(this.latitude)) {
			// 纬度
			getCustOutletsInfoRequestEntityBodyMap.put("latitude", this.latitude);
		}
		if (super.isNotEmpty(this.distance)) {
			// 距离
			getCustOutletsInfoRequestEntityBodyMap.put("distance", this.distance);
		}
		return getCustOutletsInfoRequestEntityBodyMap;
	}

	/**
	 * @Map报文
	 */
	public void setGetCustOutletsInfoRequestEntityMap(Map<String, Object> getCustOutletsInfoRequestEntityMap) {

        this.setGetCustOutletsInfoRequestEntityHeaderMap((Map<String, Object>) getCustOutletsInfoRequestEntityMap.get("header"));
        this.setGetCustOutletsInfoRequestEntityBodyMap((Map<String, Object>) getCustOutletsInfoRequestEntityMap.get("body"));
	}

	/**
	 * @报文头Map报文
	 */
	public void setGetCustOutletsInfoRequestEntityHeaderMap(Map<String, Object> getCustOutletsInfoRequestEntityHeaderMap) {

        super.setReqEntityMap(getCustOutletsInfoRequestEntityHeaderMap);
	}

	/**
	 * @报文体Map报文
	 */
	public void setGetCustOutletsInfoRequestEntityBodyMap(Map<String, Object> getCustOutletsInfoRequestEntityBodyMap) {

		// 随机字符串
		if (super.isNotEmpty(getCustOutletsInfoRequestEntityBodyMap.get("nonceStr"))) {
			this.nonceStr = objToString(getCustOutletsInfoRequestEntityBodyMap.get("nonceStr"));
		}

		// 定位标识 0开启 1未开启
		if (super.isNotEmpty(getCustOutletsInfoRequestEntityBodyMap.get("fixBitIdent"))) {
			this.fixBitIdent = objToString(getCustOutletsInfoRequestEntityBodyMap.get("fixBitIdent"));
		}

		// 当前机构
		if (super.isNotEmpty(getCustOutletsInfoRequestEntityBodyMap.get("curOrg"))) {
			this.curOrg = objToString(getCustOutletsInfoRequestEntityBodyMap.get("curOrg"));
		}

		// 商户号
		if (super.isNotEmpty(getCustOutletsInfoRequestEntityBodyMap.get("mchntNo"))) {
			this.mchntNo = objToString(getCustOutletsInfoRequestEntityBodyMap.get("mchntNo"));
		}

		// 客户唯一标识
		if (super.isNotEmpty(getCustOutletsInfoRequestEntityBodyMap.get("custTokenId"))) {
			this.custTokenId = objToString(getCustOutletsInfoRequestEntityBodyMap.get("custTokenId"));
		}

		// 网点编号
		if (super.isNotEmpty(getCustOutletsInfoRequestEntityBodyMap.get("networkId"))) {
			this.networkId = objToString(getCustOutletsInfoRequestEntityBodyMap.get("networkId"));
		}

		// 网点名称
		if (super.isNotEmpty(getCustOutletsInfoRequestEntityBodyMap.get("name"))) {
			this.name = objToString(getCustOutletsInfoRequestEntityBodyMap.get("name"));
		}

		// 所属支行编号
		if (super.isNotEmpty(getCustOutletsInfoRequestEntityBodyMap.get("branchId"))) {
			this.branchId = objToString(getCustOutletsInfoRequestEntityBodyMap.get("branchId"));
		}

		// 所属省份编号
		if (super.isNotEmpty(getCustOutletsInfoRequestEntityBodyMap.get("provinceId"))) {
			this.provinceId = objToString(getCustOutletsInfoRequestEntityBodyMap.get("provinceId"));
		}

		// 所属城市编号
		if (super.isNotEmpty(getCustOutletsInfoRequestEntityBodyMap.get("cityId"))) {
			this.cityId = objToString(getCustOutletsInfoRequestEntityBodyMap.get("cityId"));
		}

		// 所属区编号
		if (super.isNotEmpty(getCustOutletsInfoRequestEntityBodyMap.get("reginalId"))) {
			this.reginalId = objToString(getCustOutletsInfoRequestEntityBodyMap.get("reginalId"));
		}

		// 网点详细地址
		if (super.isNotEmpty(getCustOutletsInfoRequestEntityBodyMap.get("address"))) {
			this.address = objToString(getCustOutletsInfoRequestEntityBodyMap.get("address"));
		}

		// 网点状态
		if (super.isNotEmpty(getCustOutletsInfoRequestEntityBodyMap.get("status"))) {
			this.status = objToString(getCustOutletsInfoRequestEntityBodyMap.get("status"));
		}

		// 经度
		if (super.isNotEmpty(getCustOutletsInfoRequestEntityBodyMap.get("longitude"))) {
			this.longitude = objToString(getCustOutletsInfoRequestEntityBodyMap.get("longitude"));
		}

		// 纬度
		if (super.isNotEmpty(getCustOutletsInfoRequestEntityBodyMap.get("latitude"))) {
			this.latitude = objToString(getCustOutletsInfoRequestEntityBodyMap.get("latitude"));
		}

		// 距离
		if (super.isNotEmpty(getCustOutletsInfoRequestEntityBodyMap.get("distance"))) {
			this.distance = objToString(getCustOutletsInfoRequestEntityBodyMap.get("distance"));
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
		if (this.isEmpty(this.fixBitIdent)) {
			super.setMessage("该请求参数fixBitIdent为空！");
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
		if (this.isNotEmpty(this.fixBitIdent) && this.fixBitIdent.length() > 1) {
			super.setMessage("该请求参数fixBitIdent:[" + this.fixBitIdent + "]超过规定最大长度（1位）！");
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
		return true;
	}

	public String toString() {
		StringBuilder sb = new StringBuilder();
		if(super.isNotEmpty(address)) {
			sb.append("&address=" + address);
		}
		if(super.isNotEmpty(branchId)) {
			sb.append("&branchId=" + branchId);
		}
		if(super.isNotEmpty(cityId)) {
			sb.append("&cityId=" + cityId);
		}
		if(super.isNotEmpty(curOrg)) {
			sb.append("&curOrg=" + curOrg);
		}
		if(super.isNotEmpty(custTokenId)) {
			sb.append("&custTokenId=" + custTokenId);
		}
		if(super.isNotEmpty(distance)) {
			sb.append("&distance=" + distance);
		}
		if(super.isNotEmpty(fixBitIdent)) {
			sb.append("&fixBitIdent=" + fixBitIdent);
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
		if(super.isNotEmpty(name)) {
			sb.append("&name=" + name);
		}
		if(super.isNotEmpty(networkId)) {
			sb.append("&networkId=" + networkId);
		}
		if(super.isNotEmpty(nonceStr)) {
			sb.append("&nonceStr=" + nonceStr);
		}
		if(super.isNotEmpty(provinceId)) {
			sb.append("&provinceId=" + provinceId);
		}
		if(super.isNotEmpty(reginalId)) {
			sb.append("&reginalId=" + reginalId);
		}
		if(super.isNotEmpty(status)) {
			sb.append("&status=" + status);
		}
		String value = sb.toString();
		value = value.substring(1);
		return value;
	}

}
