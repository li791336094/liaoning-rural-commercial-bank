package com.cn.lnrcc.mshop.entity.app.cust.applet;

import java.util.HashMap;
import java.util.Map;

import com.cn.lnrcc.mshop.entity.BaseReqEntity;
/** 营业网点信息列表请求报文 */
public class BussinessNetworkInfoListRequestEntity extends BaseReqEntity {

	/** 随机字符串 */
	private String nonceStr = null;

	/** 商户号 */
	private String mchntNo = null;

	/** 客户唯一标识 */
	private String custTokenId = null;

	/** 经度坐标 */
	private String longCoorGps = null;

	/** 纬度坐标 */
	private String latiCoorGps = null;

	/** 机构名称 */
	private String branchName = null;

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
	 * @return 经度坐标
	 */
	public String getLongCoorGps() {
		return this.longCoorGps;
	}

	/**
	 * @param 经度坐标
	 */
	public void setLongCoorGps(String longCoorGps) {
		this.longCoorGps = longCoorGps;
	}

	/**
	 * @return 纬度坐标
	 */
	public String getLatiCoorGps() {
		return this.latiCoorGps;
	}

	/**
	 * @param 纬度坐标
	 */
	public void setLatiCoorGps(String latiCoorGps) {
		this.latiCoorGps = latiCoorGps;
	}

	/**
	 * @return 机构名称
	 */
	public String getBranchName() {
		return this.branchName;
	}

	/**
	 * @param 机构名称
	 */
	public void setBranchName(String branchName) {
		this.branchName = branchName;
	}

	/**
	 * 实例化接口
	 * @param mpParam 接收到的Map格式报文
	 */
	public static BussinessNetworkInfoListRequestEntity getBussinessNetworkInfoListRequestEntity(String appKey, Map<String, Object> mpParam) {
		BussinessNetworkInfoListRequestEntity bussinessNetworkInfoListRequestEntity = new BussinessNetworkInfoListRequestEntity();
		bussinessNetworkInfoListRequestEntity.setAppKey(appKey);
		bussinessNetworkInfoListRequestEntity.setBussinessNetworkInfoListRequestEntityMap(mpParam);
		return bussinessNetworkInfoListRequestEntity;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getBussinessNetworkInfoListRequestEntityMap() {

		Map<String, Object> bussinessNetworkInfoListRequestEntityMap = new HashMap<String, Object>();
		bussinessNetworkInfoListRequestEntityMap.put("header", this.getBussinessNetworkInfoListRequestEntityHeaderMap());
		bussinessNetworkInfoListRequestEntityMap.put("body", this.getBussinessNetworkInfoListRequestEntityBodyMap());
		return bussinessNetworkInfoListRequestEntityMap;
	}

	/**
	 * @返回报文头Map报文格式
	 */
	public Map<String, Object> getBussinessNetworkInfoListRequestEntityHeaderMap() {

		return super.getReqEntityMap();
	}

	/**
	 * @返回报文体Map报文格式
	 */
	public Map<String, Object> getBussinessNetworkInfoListRequestEntityBodyMap() {

		Map<String, Object> bussinessNetworkInfoListRequestEntityBodyMap = new HashMap<String, Object>();
		if (super.isNotEmpty(this.nonceStr)) {
			// 随机字符串
			bussinessNetworkInfoListRequestEntityBodyMap.put("nonceStr", this.nonceStr);
		}
		if (super.isNotEmpty(this.mchntNo)) {
			// 商户号
			bussinessNetworkInfoListRequestEntityBodyMap.put("mchntNo", this.mchntNo);
		}
		if (super.isNotEmpty(this.custTokenId)) {
			// 客户唯一标识
			bussinessNetworkInfoListRequestEntityBodyMap.put("custTokenId", this.custTokenId);
		}
		if (super.isNotEmpty(this.longCoorGps)) {
			// 经度坐标
			bussinessNetworkInfoListRequestEntityBodyMap.put("longCoorGps", this.longCoorGps);
		}
		if (super.isNotEmpty(this.latiCoorGps)) {
			// 纬度坐标
			bussinessNetworkInfoListRequestEntityBodyMap.put("latiCoorGps", this.latiCoorGps);
		}
		if (super.isNotEmpty(this.branchName)) {
			// 机构名称
			bussinessNetworkInfoListRequestEntityBodyMap.put("branchName", this.branchName);
		}
		return bussinessNetworkInfoListRequestEntityBodyMap;
	}

	/**
	 * @Map报文
	 */
	public void setBussinessNetworkInfoListRequestEntityMap(Map<String, Object> bussinessNetworkInfoListRequestEntityMap) {

        this.setBussinessNetworkInfoListRequestEntityHeaderMap((Map<String, Object>) bussinessNetworkInfoListRequestEntityMap.get("header"));
        this.setBussinessNetworkInfoListRequestEntityBodyMap((Map<String, Object>) bussinessNetworkInfoListRequestEntityMap.get("body"));
	}

	/**
	 * @报文头Map报文
	 */
	public void setBussinessNetworkInfoListRequestEntityHeaderMap(Map<String, Object> bussinessNetworkInfoListRequestEntityHeaderMap) {

        super.setReqEntityMap(bussinessNetworkInfoListRequestEntityHeaderMap);
	}

	/**
	 * @报文体Map报文
	 */
	public void setBussinessNetworkInfoListRequestEntityBodyMap(Map<String, Object> bussinessNetworkInfoListRequestEntityBodyMap) {

		// 随机字符串
		if (super.isNotEmpty(bussinessNetworkInfoListRequestEntityBodyMap.get("nonceStr"))) {
			this.nonceStr = objToString(bussinessNetworkInfoListRequestEntityBodyMap.get("nonceStr"));
		}

		// 商户号
		if (super.isNotEmpty(bussinessNetworkInfoListRequestEntityBodyMap.get("mchntNo"))) {
			this.mchntNo = objToString(bussinessNetworkInfoListRequestEntityBodyMap.get("mchntNo"));
		}

		// 客户唯一标识
		if (super.isNotEmpty(bussinessNetworkInfoListRequestEntityBodyMap.get("custTokenId"))) {
			this.custTokenId = objToString(bussinessNetworkInfoListRequestEntityBodyMap.get("custTokenId"));
		}

		// 经度坐标
		if (super.isNotEmpty(bussinessNetworkInfoListRequestEntityBodyMap.get("longCoorGps"))) {
			this.longCoorGps = objToString(bussinessNetworkInfoListRequestEntityBodyMap.get("longCoorGps"));
		}

		// 纬度坐标
		if (super.isNotEmpty(bussinessNetworkInfoListRequestEntityBodyMap.get("latiCoorGps"))) {
			this.latiCoorGps = objToString(bussinessNetworkInfoListRequestEntityBodyMap.get("latiCoorGps"));
		}

		// 机构名称
		if (super.isNotEmpty(bussinessNetworkInfoListRequestEntityBodyMap.get("branchName"))) {
			this.branchName = objToString(bussinessNetworkInfoListRequestEntityBodyMap.get("branchName"));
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
		if (this.isEmpty(this.longCoorGps)) {
			super.setMessage("该请求参数longCoorGps为空！");
			return false;
		}
		if (this.isEmpty(this.latiCoorGps)) {
			super.setMessage("该请求参数latiCoorGps为空！");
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
		if (this.isNotEmpty(this.longCoorGps) && this.longCoorGps.length() > 20) {
			super.setMessage("该请求参数longCoorGps:[" + this.longCoorGps + "]超过规定最大长度（20位）！");
			return false;
		}
		if (this.isNotEmpty(this.latiCoorGps) && this.latiCoorGps.length() > 20) {
			super.setMessage("该请求参数latiCoorGps:[" + this.latiCoorGps + "]超过规定最大长度（20位）！");
			return false;
		}
		if (this.isNotEmpty(this.branchName) && this.branchName.length() > 200) {
			super.setMessage("该请求参数branchName:[" + this.branchName + "]超过规定最大长度（200位）！");
			return false;
		}
		return true;
	}

	public String toString() {
		StringBuilder sb = new StringBuilder();
		if(super.isNotEmpty(branchName)) {
			sb.append("&branchName=" + branchName);
		}
		if(super.isNotEmpty(custTokenId)) {
			sb.append("&custTokenId=" + custTokenId);
		}
		if(super.isNotEmpty(latiCoorGps)) {
			sb.append("&latiCoorGps=" + latiCoorGps);
		}
		if(super.isNotEmpty(longCoorGps)) {
			sb.append("&longCoorGps=" + longCoorGps);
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
