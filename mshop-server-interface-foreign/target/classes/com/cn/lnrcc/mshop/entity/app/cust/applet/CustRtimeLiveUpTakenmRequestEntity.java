package com.cn.lnrcc.mshop.entity.app.cust.applet;

import java.util.HashMap;
import java.util.Map;

import com.cn.lnrcc.mshop.entity.BaseReqEntity;
/** 客户实时排队取号请求报文 */
public class CustRtimeLiveUpTakenmRequestEntity extends BaseReqEntity {

	/** 随机字符串 */
	private String nonceStr = null;

	/** 商户号 */
	private String mchntNo = null;

	/** 客户唯一标识 */
	private String custTokenId = null;

	/** 客户手机号 */
	private String custPhone = null;

	/** 机构号 */
	private String orgNo = null;

	/** 设备唯一标识 */
	private String deviceUniqueIdent = null;

	/** 业务ID */
	private String serviceId = null;

	/** 客户号 */
	private String custNo = null;

	/** 账号 */
	private String acctNo = null;

	/** 证件类型 */
	private String certType = null;

	/** 证件号码 */
	private String certNumber = null;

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
	 * @return 客户手机号
	 */
	public String getCustPhone() {
		return this.custPhone;
	}

	/**
	 * @param 客户手机号
	 */
	public void setCustPhone(String custPhone) {
		this.custPhone = custPhone;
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
	 * @return 业务ID
	 */
	public String getServiceId() {
		return this.serviceId;
	}

	/**
	 * @param 业务ID
	 */
	public void setServiceId(String serviceId) {
		this.serviceId = serviceId;
	}

	/**
	 * @return 客户号
	 */
	public String getCustNo() {
		return this.custNo;
	}

	/**
	 * @param 客户号
	 */
	public void setCustNo(String custNo) {
		this.custNo = custNo;
	}

	/**
	 * @return 账号
	 */
	public String getAcctNo() {
		return this.acctNo;
	}

	/**
	 * @param 账号
	 */
	public void setAcctNo(String acctNo) {
		this.acctNo = acctNo;
	}

	/**
	 * @return 证件类型
	 */
	public String getCertType() {
		return this.certType;
	}

	/**
	 * @param 证件类型
	 */
	public void setCertType(String certType) {
		this.certType = certType;
	}

	/**
	 * @return 证件号码
	 */
	public String getCertNumber() {
		return this.certNumber;
	}

	/**
	 * @param 证件号码
	 */
	public void setCertNumber(String certNumber) {
		this.certNumber = certNumber;
	}

	/**
	 * 实例化接口
	 * @param mpParam 接收到的Map格式报文
	 */
	public static CustRtimeLiveUpTakenmRequestEntity getCustRtimeLiveUpTakenmRequestEntity(String appKey, Map<String, Object> mpParam) {
		CustRtimeLiveUpTakenmRequestEntity custRtimeLiveUpTakenmRequestEntity = new CustRtimeLiveUpTakenmRequestEntity();
		custRtimeLiveUpTakenmRequestEntity.setAppKey(appKey);
		custRtimeLiveUpTakenmRequestEntity.setCustRtimeLiveUpTakenmRequestEntityMap(mpParam);
		return custRtimeLiveUpTakenmRequestEntity;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getCustRtimeLiveUpTakenmRequestEntityMap() {

		Map<String, Object> custRtimeLiveUpTakenmRequestEntityMap = new HashMap<String, Object>();
		custRtimeLiveUpTakenmRequestEntityMap.put("header", this.getCustRtimeLiveUpTakenmRequestEntityHeaderMap());
		custRtimeLiveUpTakenmRequestEntityMap.put("body", this.getCustRtimeLiveUpTakenmRequestEntityBodyMap());
		return custRtimeLiveUpTakenmRequestEntityMap;
	}

	/**
	 * @返回报文头Map报文格式
	 */
	public Map<String, Object> getCustRtimeLiveUpTakenmRequestEntityHeaderMap() {

		return super.getReqEntityMap();
	}

	/**
	 * @返回报文体Map报文格式
	 */
	public Map<String, Object> getCustRtimeLiveUpTakenmRequestEntityBodyMap() {

		Map<String, Object> custRtimeLiveUpTakenmRequestEntityBodyMap = new HashMap<String, Object>();
		if (super.isNotEmpty(this.nonceStr)) {
			// 随机字符串
			custRtimeLiveUpTakenmRequestEntityBodyMap.put("nonceStr", this.nonceStr);
		}
		if (super.isNotEmpty(this.mchntNo)) {
			// 商户号
			custRtimeLiveUpTakenmRequestEntityBodyMap.put("mchntNo", this.mchntNo);
		}
		if (super.isNotEmpty(this.custTokenId)) {
			// 客户唯一标识
			custRtimeLiveUpTakenmRequestEntityBodyMap.put("custTokenId", this.custTokenId);
		}
		if (super.isNotEmpty(this.custPhone)) {
			// 客户手机号
			custRtimeLiveUpTakenmRequestEntityBodyMap.put("custPhone", this.custPhone);
		}
		if (super.isNotEmpty(this.orgNo)) {
			// 机构号
			custRtimeLiveUpTakenmRequestEntityBodyMap.put("orgNo", this.orgNo);
		}
		if (super.isNotEmpty(this.deviceUniqueIdent)) {
			// 设备唯一标识
			custRtimeLiveUpTakenmRequestEntityBodyMap.put("deviceUniqueIdent", this.deviceUniqueIdent);
		}
		if (super.isNotEmpty(this.serviceId)) {
			// 业务ID
			custRtimeLiveUpTakenmRequestEntityBodyMap.put("serviceId", this.serviceId);
		}
		if (super.isNotEmpty(this.custNo)) {
			// 客户号
			custRtimeLiveUpTakenmRequestEntityBodyMap.put("custNo", this.custNo);
		}
		if (super.isNotEmpty(this.acctNo)) {
			// 账号
			custRtimeLiveUpTakenmRequestEntityBodyMap.put("acctNo", this.acctNo);
		}
		if (super.isNotEmpty(this.certType)) {
			// 证件类型
			custRtimeLiveUpTakenmRequestEntityBodyMap.put("certType", this.certType);
		}
		if (super.isNotEmpty(this.certNumber)) {
			// 证件号码
			custRtimeLiveUpTakenmRequestEntityBodyMap.put("certNumber", this.certNumber);
		}
		return custRtimeLiveUpTakenmRequestEntityBodyMap;
	}

	/**
	 * @Map报文
	 */
	public void setCustRtimeLiveUpTakenmRequestEntityMap(Map<String, Object> custRtimeLiveUpTakenmRequestEntityMap) {

        this.setCustRtimeLiveUpTakenmRequestEntityHeaderMap((Map<String, Object>) custRtimeLiveUpTakenmRequestEntityMap.get("header"));
        this.setCustRtimeLiveUpTakenmRequestEntityBodyMap((Map<String, Object>) custRtimeLiveUpTakenmRequestEntityMap.get("body"));
	}

	/**
	 * @报文头Map报文
	 */
	public void setCustRtimeLiveUpTakenmRequestEntityHeaderMap(Map<String, Object> custRtimeLiveUpTakenmRequestEntityHeaderMap) {

        super.setReqEntityMap(custRtimeLiveUpTakenmRequestEntityHeaderMap);
	}

	/**
	 * @报文体Map报文
	 */
	public void setCustRtimeLiveUpTakenmRequestEntityBodyMap(Map<String, Object> custRtimeLiveUpTakenmRequestEntityBodyMap) {

		// 随机字符串
		if (super.isNotEmpty(custRtimeLiveUpTakenmRequestEntityBodyMap.get("nonceStr"))) {
			this.nonceStr = objToString(custRtimeLiveUpTakenmRequestEntityBodyMap.get("nonceStr"));
		}

		// 商户号
		if (super.isNotEmpty(custRtimeLiveUpTakenmRequestEntityBodyMap.get("mchntNo"))) {
			this.mchntNo = objToString(custRtimeLiveUpTakenmRequestEntityBodyMap.get("mchntNo"));
		}

		// 客户唯一标识
		if (super.isNotEmpty(custRtimeLiveUpTakenmRequestEntityBodyMap.get("custTokenId"))) {
			this.custTokenId = objToString(custRtimeLiveUpTakenmRequestEntityBodyMap.get("custTokenId"));
		}

		// 客户手机号
		if (super.isNotEmpty(custRtimeLiveUpTakenmRequestEntityBodyMap.get("custPhone"))) {
			this.custPhone = objToString(custRtimeLiveUpTakenmRequestEntityBodyMap.get("custPhone"));
		}

		// 机构号
		if (super.isNotEmpty(custRtimeLiveUpTakenmRequestEntityBodyMap.get("orgNo"))) {
			this.orgNo = objToString(custRtimeLiveUpTakenmRequestEntityBodyMap.get("orgNo"));
		}

		// 设备唯一标识
		if (super.isNotEmpty(custRtimeLiveUpTakenmRequestEntityBodyMap.get("deviceUniqueIdent"))) {
			this.deviceUniqueIdent = objToString(custRtimeLiveUpTakenmRequestEntityBodyMap.get("deviceUniqueIdent"));
		}

		// 业务ID
		if (super.isNotEmpty(custRtimeLiveUpTakenmRequestEntityBodyMap.get("serviceId"))) {
			this.serviceId = objToString(custRtimeLiveUpTakenmRequestEntityBodyMap.get("serviceId"));
		}

		// 客户号
		if (super.isNotEmpty(custRtimeLiveUpTakenmRequestEntityBodyMap.get("custNo"))) {
			this.custNo = objToString(custRtimeLiveUpTakenmRequestEntityBodyMap.get("custNo"));
		}

		// 账号
		if (super.isNotEmpty(custRtimeLiveUpTakenmRequestEntityBodyMap.get("acctNo"))) {
			this.acctNo = objToString(custRtimeLiveUpTakenmRequestEntityBodyMap.get("acctNo"));
		}

		// 证件类型
		if (super.isNotEmpty(custRtimeLiveUpTakenmRequestEntityBodyMap.get("certType"))) {
			this.certType = objToString(custRtimeLiveUpTakenmRequestEntityBodyMap.get("certType"));
		}

		// 证件号码
		if (super.isNotEmpty(custRtimeLiveUpTakenmRequestEntityBodyMap.get("certNumber"))) {
			this.certNumber = objToString(custRtimeLiveUpTakenmRequestEntityBodyMap.get("certNumber"));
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
		if (this.isEmpty(this.custPhone)) {
			super.setMessage("该请求参数custPhone为空！");
			return false;
		}
		if (this.isEmpty(this.orgNo)) {
			super.setMessage("该请求参数orgNo为空！");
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
		if (this.isNotEmpty(this.custPhone) && this.custPhone.length() > 11) {
			super.setMessage("该请求参数custPhone:[" + this.custPhone + "]超过规定最大长度（11位）！");
			return false;
		}
		if (this.isNotEmpty(this.orgNo) && this.orgNo.length() > 4) {
			super.setMessage("该请求参数orgNo:[" + this.orgNo + "]超过规定最大长度（4位）！");
			return false;
		}
		if (this.isNotEmpty(this.deviceUniqueIdent) && this.deviceUniqueIdent.length() > 30) {
			super.setMessage("该请求参数deviceUniqueIdent:[" + this.deviceUniqueIdent + "]超过规定最大长度（30位）！");
			return false;
		}
		if (this.isNotEmpty(this.serviceId) && this.serviceId.length() > 20) {
			super.setMessage("该请求参数serviceId:[" + this.serviceId + "]超过规定最大长度（20位）！");
			return false;
		}
		if (this.isNotEmpty(this.custNo) && this.custNo.length() > 20) {
			super.setMessage("该请求参数custNo:[" + this.custNo + "]超过规定最大长度（20位）！");
			return false;
		}
		if (this.isNotEmpty(this.acctNo) && this.acctNo.length() > 20) {
			super.setMessage("该请求参数acctNo:[" + this.acctNo + "]超过规定最大长度（20位）！");
			return false;
		}
		if (this.isNotEmpty(this.certType) && this.certType.length() > 5) {
			super.setMessage("该请求参数certType:[" + this.certType + "]超过规定最大长度（5位）！");
			return false;
		}
		if (this.isNotEmpty(this.certNumber) && this.certNumber.length() > 30) {
			super.setMessage("该请求参数certNumber:[" + this.certNumber + "]超过规定最大长度（30位）！");
			return false;
		}
		return true;
	}

	public String toString() {
		StringBuilder sb = new StringBuilder();
		if(super.isNotEmpty(acctNo)) {
			sb.append("&acctNo=" + acctNo);
		}
		if(super.isNotEmpty(certNumber)) {
			sb.append("&certNumber=" + certNumber);
		}
		if(super.isNotEmpty(certType)) {
			sb.append("&certType=" + certType);
		}
		if(super.isNotEmpty(custNo)) {
			sb.append("&custNo=" + custNo);
		}
		if(super.isNotEmpty(custPhone)) {
			sb.append("&custPhone=" + custPhone);
		}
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
		if(super.isNotEmpty(serviceId)) {
			sb.append("&serviceId=" + serviceId);
		}
		String value = sb.toString();
		value = value.substring(1);
		return value;
	}

}
