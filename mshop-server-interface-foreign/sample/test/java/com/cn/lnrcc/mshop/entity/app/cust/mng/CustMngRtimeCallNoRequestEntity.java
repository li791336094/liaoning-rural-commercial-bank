package com.cn.lnrcc.mshop.entity.app.cust.mng;

import java.util.HashMap;
import java.util.Map;

import com.cn.lnrcc.utils.json.JsonUtil;
import com.cn.lnrcc.mshop.entity.BaseReqEntity;
/** 客户经理实时代叫号请求报文 */
public class CustMngRtimeCallNoRequestEntity extends BaseReqEntity {

	/** 随机字符串 */
	private String nonceStr = null;

	/** 机构号 */
	private String orgNo = null;

	/** 客户经理号 */
	private String custMngNo = null;

	/** 设备唯一标识 */
	private String deviceUniqueIdent = null;

	/** 业务ID */
	private String serviceId = null;

	/** 客户名称 */
	private String custName = null;

	/** 客户手机号 */
	private String custPhone = null;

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
	 * @return 客户经理号
	 */
	public String getCustMngNo() {
		return this.custMngNo;
	}

	/**
	 * @param 客户经理号
	 */
	public void setCustMngNo(String custMngNo) {
		this.custMngNo = custMngNo;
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
	 * @return 客户名称
	 */
	public String getCustName() {
		return this.custName;
	}

	/**
	 * @param 客户名称
	 */
	public void setCustName(String custName) {
		this.custName = custName;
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
	public static CustMngRtimeCallNoRequestEntity getCustMngRtimeCallNoRequestEntity(String appKey, Map<String, Object> mpParam) {
		CustMngRtimeCallNoRequestEntity custMngRtimeCallNoRequestEntity = new CustMngRtimeCallNoRequestEntity();
		custMngRtimeCallNoRequestEntity.setAppKey(appKey);
		custMngRtimeCallNoRequestEntity.setCustMngRtimeCallNoRequestEntityMap(mpParam);
		return custMngRtimeCallNoRequestEntity;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getCustMngRtimeCallNoRequestEntityMap() {

		Map<String, Object> custMngRtimeCallNoRequestEntityMap = new HashMap<String, Object>();
		custMngRtimeCallNoRequestEntityMap.put("header", this.getCustMngRtimeCallNoRequestEntityHeaderMap());
		custMngRtimeCallNoRequestEntityMap.put("body", this.getCustMngRtimeCallNoRequestEntityBodyMap());
		return custMngRtimeCallNoRequestEntityMap;
	}

	/**
	 * @返回报文头Map报文格式
	 */
	public Map<String, Object> getCustMngRtimeCallNoRequestEntityHeaderMap() {

		return super.getReqEntityMap();
	}

	/**
	 * @返回报文体Map报文格式
	 */
	public Map<String, Object> getCustMngRtimeCallNoRequestEntityBodyMap() {

		Map<String, Object> custMngRtimeCallNoRequestEntityBodyMap = new HashMap<String, Object>();
		if (super.isNotEmpty(this.nonceStr)) {
			// 随机字符串
			custMngRtimeCallNoRequestEntityBodyMap.put("nonceStr", this.nonceStr);
		}
		if (super.isNotEmpty(this.orgNo)) {
			// 机构号
			custMngRtimeCallNoRequestEntityBodyMap.put("orgNo", this.orgNo);
		}
		if (super.isNotEmpty(this.custMngNo)) {
			// 客户经理号
			custMngRtimeCallNoRequestEntityBodyMap.put("custMngNo", this.custMngNo);
		}
		if (super.isNotEmpty(this.deviceUniqueIdent)) {
			// 设备唯一标识
			custMngRtimeCallNoRequestEntityBodyMap.put("deviceUniqueIdent", this.deviceUniqueIdent);
		}
		if (super.isNotEmpty(this.serviceId)) {
			// 业务ID
			custMngRtimeCallNoRequestEntityBodyMap.put("serviceId", this.serviceId);
		}
		if (super.isNotEmpty(this.custName)) {
			// 客户名称
			custMngRtimeCallNoRequestEntityBodyMap.put("custName", this.custName);
		}
		if (super.isNotEmpty(this.custPhone)) {
			// 客户手机号
			custMngRtimeCallNoRequestEntityBodyMap.put("custPhone", this.custPhone);
		}
		if (super.isNotEmpty(this.acctNo)) {
			// 账号
			custMngRtimeCallNoRequestEntityBodyMap.put("acctNo", this.acctNo);
		}
		if (super.isNotEmpty(this.certType)) {
			// 证件类型
			custMngRtimeCallNoRequestEntityBodyMap.put("certType", this.certType);
		}
		if (super.isNotEmpty(this.certNumber)) {
			// 证件号码
			custMngRtimeCallNoRequestEntityBodyMap.put("certNumber", this.certNumber);
		}
		return custMngRtimeCallNoRequestEntityBodyMap;
	}

	/**
	 * @Map报文
	 */
	public void setCustMngRtimeCallNoRequestEntityMap(Map<String, Object> custMngRtimeCallNoRequestEntityMap) {

        this.setCustMngRtimeCallNoRequestEntityHeaderMap((Map<String, Object>) custMngRtimeCallNoRequestEntityMap.get("header"));
        this.setCustMngRtimeCallNoRequestEntityBodyMap((Map<String, Object>) custMngRtimeCallNoRequestEntityMap.get("body"));
	}

	/**
	 * @报文头Map报文
	 */
	public void setCustMngRtimeCallNoRequestEntityHeaderMap(Map<String, Object> custMngRtimeCallNoRequestEntityHeaderMap) {

        super.setReqEntityMap(custMngRtimeCallNoRequestEntityHeaderMap);
	}

	/**
	 * @报文体Map报文
	 */
	public void setCustMngRtimeCallNoRequestEntityBodyMap(Map<String, Object> custMngRtimeCallNoRequestEntityBodyMap) {

        String encryptContent = (String) custMngRtimeCallNoRequestEntityBodyMap.get("encryptContent");
        String encryptContent0 = super.decryptSm2("04" + encryptContent);
        custMngRtimeCallNoRequestEntityBodyMap.putAll(JsonUtil.jsonToMap(encryptContent0));
		// 随机字符串
		if (super.isNotEmpty(custMngRtimeCallNoRequestEntityBodyMap.get("nonceStr"))) {
			this.nonceStr = objToString(custMngRtimeCallNoRequestEntityBodyMap.get("nonceStr"));
		}

		// 机构号
		if (super.isNotEmpty(custMngRtimeCallNoRequestEntityBodyMap.get("orgNo"))) {
			this.orgNo = objToString(custMngRtimeCallNoRequestEntityBodyMap.get("orgNo"));
		}

		// 客户经理号
		if (super.isNotEmpty(custMngRtimeCallNoRequestEntityBodyMap.get("custMngNo"))) {
			this.custMngNo = objToString(custMngRtimeCallNoRequestEntityBodyMap.get("custMngNo"));
		}

		// 设备唯一标识
		if (super.isNotEmpty(custMngRtimeCallNoRequestEntityBodyMap.get("deviceUniqueIdent"))) {
			this.deviceUniqueIdent = objToString(custMngRtimeCallNoRequestEntityBodyMap.get("deviceUniqueIdent"));
		}

		// 业务ID
		if (super.isNotEmpty(custMngRtimeCallNoRequestEntityBodyMap.get("serviceId"))) {
			this.serviceId = objToString(custMngRtimeCallNoRequestEntityBodyMap.get("serviceId"));
		}

		// 客户名称
		if (super.isNotEmpty(custMngRtimeCallNoRequestEntityBodyMap.get("custName"))) {
			this.custName = objToString(custMngRtimeCallNoRequestEntityBodyMap.get("custName"));
		}

		// 客户手机号
		if (super.isNotEmpty(custMngRtimeCallNoRequestEntityBodyMap.get("custPhone"))) {
			this.custPhone = objToString(custMngRtimeCallNoRequestEntityBodyMap.get("custPhone"));
		}

		// 账号
		if (super.isNotEmpty(custMngRtimeCallNoRequestEntityBodyMap.get("acctNo"))) {
			this.acctNo = objToString(custMngRtimeCallNoRequestEntityBodyMap.get("acctNo"));
		}

		// 证件类型
		if (super.isNotEmpty(custMngRtimeCallNoRequestEntityBodyMap.get("certType"))) {
			this.certType = objToString(custMngRtimeCallNoRequestEntityBodyMap.get("certType"));
		}

		// 证件号码
		if (super.isNotEmpty(custMngRtimeCallNoRequestEntityBodyMap.get("certNumber"))) {
			this.certNumber = objToString(custMngRtimeCallNoRequestEntityBodyMap.get("certNumber"));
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
		if (this.isEmpty(this.orgNo)) {
			super.setMessage("该请求参数orgNo为空！");
			return false;
		}
		if (this.isEmpty(this.custMngNo)) {
			super.setMessage("该请求参数custMngNo为空！");
			return false;
		}
		if (this.isEmpty(this.deviceUniqueIdent)) {
			super.setMessage("该请求参数deviceUniqueIdent为空！");
			return false;
		}
		if (this.isEmpty(this.serviceId)) {
			super.setMessage("该请求参数serviceId为空！");
			return false;
		}
		if (this.isEmpty(this.custName)) {
			super.setMessage("该请求参数custName为空！");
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
		if (this.isNotEmpty(this.orgNo) && this.orgNo.length() > 4) {
			super.setMessage("该请求参数orgNo:[" + this.orgNo + "]超过规定最大长度（4位）！");
			return false;
		}
		if (this.isNotEmpty(this.custMngNo) && this.custMngNo.length() > 32) {
			super.setMessage("该请求参数custMngNo:[" + this.custMngNo + "]超过规定最大长度（32位）！");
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
		if (this.isNotEmpty(this.custName) && this.custName.length() > 20) {
			super.setMessage("该请求参数custName:[" + this.custName + "]超过规定最大长度（20位）！");
			return false;
		}
		if (this.isNotEmpty(this.custPhone) && this.custPhone.length() > 11) {
			super.setMessage("该请求参数custPhone:[" + this.custPhone + "]超过规定最大长度（11位）！");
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
		if(super.isNotEmpty(custMngNo)) {
			sb.append("&custMngNo=" + custMngNo);
		}
		if(super.isNotEmpty(custName)) {
			sb.append("&custName=" + custName);
		}
		if(super.isNotEmpty(custPhone)) {
			sb.append("&custPhone=" + custPhone);
		}
		if(super.isNotEmpty(deviceUniqueIdent)) {
			sb.append("&deviceUniqueIdent=" + deviceUniqueIdent);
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
