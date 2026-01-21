package com.cn.lnrcc.mshop.entity.app.cust.applet;

import java.util.HashMap;
import java.util.Map;

import com.cn.lnrcc.mshop.entity.BaseReqEntity;
/** 取消预约请求报文 */
public class CannelSubsRequestEntity extends BaseReqEntity {

	/** 随机字符串 */
	private String nonceStr = null;

	/** 商户号 */
	private String mchntNo = null;

	/** 客户唯一标识 */
	private String custTokenId = null;

	/** 机构号 */
	private String orgNo = null;

	/** 预约日期 */
	private String subsDate = null;

	/** 手机号 */
	private String phone = null;

	/** 预约码 */
	private String subsCode = null;

	/** 设备唯一标识 */
	private String deviceUniqueIdent = null;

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
	 * @return 预约日期
	 */
	public String getSubsDate() {
		return this.subsDate;
	}

	/**
	 * @param 预约日期
	 */
	public void setSubsDate(String subsDate) {
		this.subsDate = subsDate;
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
	 * @return 预约码
	 */
	public String getSubsCode() {
		return this.subsCode;
	}

	/**
	 * @param 预约码
	 */
	public void setSubsCode(String subsCode) {
		this.subsCode = subsCode;
	}

	/**
	 * @return 设备唯一标识
	 */
	public String getDeviceUniqueIdent() {
		return this.deviceUniqueIdent;
	}

	/**
	 * @param 设备唯一标识
	 */
	public void setDeviceUniqueIdent(String deviceUniqueIdent) {
		this.deviceUniqueIdent = deviceUniqueIdent;
	}

	/**
	 * 实例化接口
	 * @param mpParam 接收到的Map格式报文
	 */
	public static CannelSubsRequestEntity getCannelSubsRequestEntity(String appKey, Map<String, Object> mpParam) {
		CannelSubsRequestEntity cannelSubsRequestEntity = new CannelSubsRequestEntity();
		cannelSubsRequestEntity.setAppKey(appKey);
		cannelSubsRequestEntity.setCannelSubsRequestEntityMap(mpParam);
		return cannelSubsRequestEntity;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getCannelSubsRequestEntityMap() {

		Map<String, Object> cannelSubsRequestEntityMap = new HashMap<String, Object>();
		cannelSubsRequestEntityMap.put("header", this.getCannelSubsRequestEntityHeaderMap());
		cannelSubsRequestEntityMap.put("body", this.getCannelSubsRequestEntityBodyMap());
		return cannelSubsRequestEntityMap;
	}

	/**
	 * @返回报文头Map报文格式
	 */
	public Map<String, Object> getCannelSubsRequestEntityHeaderMap() {

		return super.getReqEntityMap();
	}

	/**
	 * @返回报文体Map报文格式
	 */
	public Map<String, Object> getCannelSubsRequestEntityBodyMap() {

		Map<String, Object> cannelSubsRequestEntityBodyMap = new HashMap<String, Object>();
		if (super.isNotEmpty(this.nonceStr)) {
			// 随机字符串
			cannelSubsRequestEntityBodyMap.put("nonceStr", this.nonceStr);
		}
		if (super.isNotEmpty(this.mchntNo)) {
			// 商户号
			cannelSubsRequestEntityBodyMap.put("mchntNo", this.mchntNo);
		}
		if (super.isNotEmpty(this.custTokenId)) {
			// 客户唯一标识
			cannelSubsRequestEntityBodyMap.put("custTokenId", this.custTokenId);
		}
		if (super.isNotEmpty(this.orgNo)) {
			// 机构号
			cannelSubsRequestEntityBodyMap.put("orgNo", this.orgNo);
		}
		if (super.isNotEmpty(this.subsDate)) {
			// 预约日期
			cannelSubsRequestEntityBodyMap.put("subsDate", this.subsDate);
		}
		if (super.isNotEmpty(this.phone)) {
			// 手机号
			cannelSubsRequestEntityBodyMap.put("phone", this.phone);
		}
		if (super.isNotEmpty(this.subsCode)) {
			// 预约码
			cannelSubsRequestEntityBodyMap.put("subsCode", this.subsCode);
		}
		if (super.isNotEmpty(this.deviceUniqueIdent)) {
			// 设备唯一标识
			cannelSubsRequestEntityBodyMap.put("deviceUniqueIdent", this.deviceUniqueIdent);
		}
		return cannelSubsRequestEntityBodyMap;
	}

	/**
	 * @Map报文
	 */
	public void setCannelSubsRequestEntityMap(Map<String, Object> cannelSubsRequestEntityMap) {

        this.setCannelSubsRequestEntityHeaderMap((Map<String, Object>) cannelSubsRequestEntityMap.get("header"));
        this.setCannelSubsRequestEntityBodyMap((Map<String, Object>) cannelSubsRequestEntityMap.get("body"));
	}

	/**
	 * @报文头Map报文
	 */
	public void setCannelSubsRequestEntityHeaderMap(Map<String, Object> cannelSubsRequestEntityHeaderMap) {

        super.setReqEntityMap(cannelSubsRequestEntityHeaderMap);
	}

	/**
	 * @报文体Map报文
	 */
	public void setCannelSubsRequestEntityBodyMap(Map<String, Object> cannelSubsRequestEntityBodyMap) {

		// 随机字符串
		if (super.isNotEmpty(cannelSubsRequestEntityBodyMap.get("nonceStr"))) {
			this.nonceStr = objToString(cannelSubsRequestEntityBodyMap.get("nonceStr"));
		}

		// 商户号
		if (super.isNotEmpty(cannelSubsRequestEntityBodyMap.get("mchntNo"))) {
			this.mchntNo = objToString(cannelSubsRequestEntityBodyMap.get("mchntNo"));
		}

		// 客户唯一标识
		if (super.isNotEmpty(cannelSubsRequestEntityBodyMap.get("custTokenId"))) {
			this.custTokenId = objToString(cannelSubsRequestEntityBodyMap.get("custTokenId"));
		}

		// 机构号
		if (super.isNotEmpty(cannelSubsRequestEntityBodyMap.get("orgNo"))) {
			this.orgNo = objToString(cannelSubsRequestEntityBodyMap.get("orgNo"));
		}

		// 预约日期
		if (super.isNotEmpty(cannelSubsRequestEntityBodyMap.get("subsDate"))) {
			this.subsDate = objToString(cannelSubsRequestEntityBodyMap.get("subsDate"));
		}

		// 手机号
		if (super.isNotEmpty(cannelSubsRequestEntityBodyMap.get("phone"))) {
			this.phone = objToString(cannelSubsRequestEntityBodyMap.get("phone"));
		}

		// 预约码
		if (super.isNotEmpty(cannelSubsRequestEntityBodyMap.get("subsCode"))) {
			this.subsCode = objToString(cannelSubsRequestEntityBodyMap.get("subsCode"));
		}

		// 设备唯一标识
		if (super.isNotEmpty(cannelSubsRequestEntityBodyMap.get("deviceUniqueIdent"))) {
			this.deviceUniqueIdent = objToString(cannelSubsRequestEntityBodyMap.get("deviceUniqueIdent"));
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
		if (this.isEmpty(this.orgNo)) {
			super.setMessage("该请求参数orgNo为空！");
			return false;
		}
		if (this.isEmpty(this.subsDate)) {
			super.setMessage("该请求参数subsDate为空！");
			return false;
		}
		if (this.isEmpty(this.phone)) {
			super.setMessage("该请求参数phone为空！");
			return false;
		}
		if (this.isEmpty(this.subsCode)) {
			super.setMessage("该请求参数subsCode为空！");
			return false;
		}
		if (this.isEmpty(this.deviceUniqueIdent)) {
			super.setMessage("该请求参数deviceUniqueIdent为空！");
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
		if (this.isNotEmpty(this.orgNo) && this.orgNo.length() > 4) {
			super.setMessage("该请求参数orgNo:[" + this.orgNo + "]超过规定最大长度（4位）！");
			return false;
		}
		if (this.isNotEmpty(this.subsDate) && this.subsDate.length() > 16) {
			super.setMessage("该请求参数subsDate:[" + this.subsDate + "]超过规定最大长度（16位）！");
			return false;
		}
		if (this.isNotEmpty(this.phone) && this.phone.length() > 13) {
			super.setMessage("该请求参数phone:[" + this.phone + "]超过规定最大长度（13位）！");
			return false;
		}
		if (this.isNotEmpty(this.subsCode) && this.subsCode.length() > 32) {
			super.setMessage("该请求参数subsCode:[" + this.subsCode + "]超过规定最大长度（32位）！");
			return false;
		}
		if (this.isNotEmpty(this.deviceUniqueIdent) && this.deviceUniqueIdent.length() > 30) {
			super.setMessage("该请求参数deviceUniqueIdent:[" + this.deviceUniqueIdent + "]超过规定最大长度（30位）！");
			return false;
		}
		return true;
	}

	public String toString() {
		StringBuilder sb = new StringBuilder();
		if(super.isNotEmpty(custTokenId)) {
			sb.append("&custTokenId=" + custTokenId);
		}
		if(super.isNotEmpty(deviceUniqueIdent)) {
			sb.append("&deviceUniqueIdent=" + deviceUniqueIdent);
		}
		if(super.isNotEmpty(mchntNo)) {
			sb.append("&mchntNo=" + mchntNo);
		}
		if(super.isNotEmpty(nonceStr)) {
			sb.append("&nonceStr=" + nonceStr);
		}
		if(super.isNotEmpty(orgNo)) {
			sb.append("&orgNo=" + orgNo);
		}
		if(super.isNotEmpty(phone)) {
			sb.append("&phone=" + phone);
		}
		if(super.isNotEmpty(subsCode)) {
			sb.append("&subsCode=" + subsCode);
		}
		if(super.isNotEmpty(subsDate)) {
			sb.append("&subsDate=" + subsDate);
		}
		String value = sb.toString();
		value = value.substring(1);
		return value;
	}

}
