package com.cn.lnrcc.mshop.entity.app.cust.applet;

import java.util.HashMap;
import java.util.Map;

import com.cn.lnrcc.mshop.entity.BaseReqEntity;
/** 预约号转排队号请求报文 */
public class SubsNoRevLiveUpNoRequestEntity extends BaseReqEntity {

	/** 随机字符串 */
	private String nonceStr = null;

	/** 商户号 */
	private String mchntNo = null;

	/** 客户唯一标识 */
	private String custTokenId = null;

	/** 预约号 */
	private String orderNo = null;

	/** 预约机构号 */
	private String orgNo = null;

	/** 预约人手机号 */
	private String orderPhoneNo = null;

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
	 * @return 预约号
	 */
	public String getOrderNo() {
		return this.orderNo;
	}

	/**
	 * @param 预约号
	 */
	public void setOrderNo(String orderNo) {
		this.orderNo = orderNo;
	}

	/**
	 * @return 预约机构号
	 */
	public String getOrgNo() {
		return this.orgNo;
	}

	/**
	 * @param 预约机构号
	 */
	public void setOrgNo(String orgNo) {
		this.orgNo = orgNo;
	}

	/**
	 * @return 预约人手机号
	 */
	public String getOrderPhoneNo() {
		return this.orderPhoneNo;
	}

	/**
	 * @param 预约人手机号
	 */
	public void setOrderPhoneNo(String orderPhoneNo) {
		this.orderPhoneNo = orderPhoneNo;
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
	public static SubsNoRevLiveUpNoRequestEntity getSubsNoRevLiveUpNoRequestEntity(String appKey, Map<String, Object> mpParam) {
		SubsNoRevLiveUpNoRequestEntity subsNoRevLiveUpNoRequestEntity = new SubsNoRevLiveUpNoRequestEntity();
		subsNoRevLiveUpNoRequestEntity.setAppKey(appKey);
		subsNoRevLiveUpNoRequestEntity.setSubsNoRevLiveUpNoRequestEntityMap(mpParam);
		return subsNoRevLiveUpNoRequestEntity;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getSubsNoRevLiveUpNoRequestEntityMap() {

		Map<String, Object> subsNoRevLiveUpNoRequestEntityMap = new HashMap<String, Object>();
		subsNoRevLiveUpNoRequestEntityMap.put("header", this.getSubsNoRevLiveUpNoRequestEntityHeaderMap());
		subsNoRevLiveUpNoRequestEntityMap.put("body", this.getSubsNoRevLiveUpNoRequestEntityBodyMap());
		return subsNoRevLiveUpNoRequestEntityMap;
	}

	/**
	 * @返回报文头Map报文格式
	 */
	public Map<String, Object> getSubsNoRevLiveUpNoRequestEntityHeaderMap() {

		return super.getReqEntityMap();
	}

	/**
	 * @返回报文体Map报文格式
	 */
	public Map<String, Object> getSubsNoRevLiveUpNoRequestEntityBodyMap() {

		Map<String, Object> subsNoRevLiveUpNoRequestEntityBodyMap = new HashMap<String, Object>();
		if (super.isNotEmpty(this.nonceStr)) {
			// 随机字符串
			subsNoRevLiveUpNoRequestEntityBodyMap.put("nonceStr", this.nonceStr);
		}
		if (super.isNotEmpty(this.mchntNo)) {
			// 商户号
			subsNoRevLiveUpNoRequestEntityBodyMap.put("mchntNo", this.mchntNo);
		}
		if (super.isNotEmpty(this.custTokenId)) {
			// 客户唯一标识
			subsNoRevLiveUpNoRequestEntityBodyMap.put("custTokenId", this.custTokenId);
		}
		if (super.isNotEmpty(this.orderNo)) {
			// 预约号
			subsNoRevLiveUpNoRequestEntityBodyMap.put("orderNo", this.orderNo);
		}
		if (super.isNotEmpty(this.orgNo)) {
			// 预约机构号
			subsNoRevLiveUpNoRequestEntityBodyMap.put("orgNo", this.orgNo);
		}
		if (super.isNotEmpty(this.orderPhoneNo)) {
			// 预约人手机号
			subsNoRevLiveUpNoRequestEntityBodyMap.put("orderPhoneNo", this.orderPhoneNo);
		}
		if (super.isNotEmpty(this.deviceUniqueIdent)) {
			// 设备唯一标识
			subsNoRevLiveUpNoRequestEntityBodyMap.put("deviceUniqueIdent", this.deviceUniqueIdent);
		}
		return subsNoRevLiveUpNoRequestEntityBodyMap;
	}

	/**
	 * @Map报文
	 */
	public void setSubsNoRevLiveUpNoRequestEntityMap(Map<String, Object> subsNoRevLiveUpNoRequestEntityMap) {

        this.setSubsNoRevLiveUpNoRequestEntityHeaderMap((Map<String, Object>) subsNoRevLiveUpNoRequestEntityMap.get("header"));
        this.setSubsNoRevLiveUpNoRequestEntityBodyMap((Map<String, Object>) subsNoRevLiveUpNoRequestEntityMap.get("body"));
	}

	/**
	 * @报文头Map报文
	 */
	public void setSubsNoRevLiveUpNoRequestEntityHeaderMap(Map<String, Object> subsNoRevLiveUpNoRequestEntityHeaderMap) {

        super.setReqEntityMap(subsNoRevLiveUpNoRequestEntityHeaderMap);
	}

	/**
	 * @报文体Map报文
	 */
	public void setSubsNoRevLiveUpNoRequestEntityBodyMap(Map<String, Object> subsNoRevLiveUpNoRequestEntityBodyMap) {

		// 随机字符串
		if (super.isNotEmpty(subsNoRevLiveUpNoRequestEntityBodyMap.get("nonceStr"))) {
			this.nonceStr = objToString(subsNoRevLiveUpNoRequestEntityBodyMap.get("nonceStr"));
		}

		// 商户号
		if (super.isNotEmpty(subsNoRevLiveUpNoRequestEntityBodyMap.get("mchntNo"))) {
			this.mchntNo = objToString(subsNoRevLiveUpNoRequestEntityBodyMap.get("mchntNo"));
		}

		// 客户唯一标识
		if (super.isNotEmpty(subsNoRevLiveUpNoRequestEntityBodyMap.get("custTokenId"))) {
			this.custTokenId = objToString(subsNoRevLiveUpNoRequestEntityBodyMap.get("custTokenId"));
		}

		// 预约号
		if (super.isNotEmpty(subsNoRevLiveUpNoRequestEntityBodyMap.get("orderNo"))) {
			this.orderNo = objToString(subsNoRevLiveUpNoRequestEntityBodyMap.get("orderNo"));
		}

		// 预约机构号
		if (super.isNotEmpty(subsNoRevLiveUpNoRequestEntityBodyMap.get("orgNo"))) {
			this.orgNo = objToString(subsNoRevLiveUpNoRequestEntityBodyMap.get("orgNo"));
		}

		// 预约人手机号
		if (super.isNotEmpty(subsNoRevLiveUpNoRequestEntityBodyMap.get("orderPhoneNo"))) {
			this.orderPhoneNo = objToString(subsNoRevLiveUpNoRequestEntityBodyMap.get("orderPhoneNo"));
		}

		// 设备唯一标识
		if (super.isNotEmpty(subsNoRevLiveUpNoRequestEntityBodyMap.get("deviceUniqueIdent"))) {
			this.deviceUniqueIdent = objToString(subsNoRevLiveUpNoRequestEntityBodyMap.get("deviceUniqueIdent"));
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
		if (this.isEmpty(this.orderNo)) {
			super.setMessage("该请求参数orderNo为空！");
			return false;
		}
		if (this.isEmpty(this.orgNo)) {
			super.setMessage("该请求参数orgNo为空！");
			return false;
		}
		if (this.isEmpty(this.orderPhoneNo)) {
			super.setMessage("该请求参数orderPhoneNo为空！");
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
		if (this.isNotEmpty(this.orderNo) && this.orderNo.length() > 36) {
			super.setMessage("该请求参数orderNo:[" + this.orderNo + "]超过规定最大长度（36位）！");
			return false;
		}
		if (this.isNotEmpty(this.orgNo) && this.orgNo.length() > 4) {
			super.setMessage("该请求参数orgNo:[" + this.orgNo + "]超过规定最大长度（4位）！");
			return false;
		}
		if (this.isNotEmpty(this.orderPhoneNo) && this.orderPhoneNo.length() > 13) {
			super.setMessage("该请求参数orderPhoneNo:[" + this.orderPhoneNo + "]超过规定最大长度（13位）！");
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
		if(super.isNotEmpty(orderNo)) {
			sb.append("&orderNo=" + orderNo);
		}
		if(super.isNotEmpty(orderPhoneNo)) {
			sb.append("&orderPhoneNo=" + orderPhoneNo);
		}
		if(super.isNotEmpty(orgNo)) {
			sb.append("&orgNo=" + orgNo);
		}
		String value = sb.toString();
		value = value.substring(1);
		return value;
	}

}
