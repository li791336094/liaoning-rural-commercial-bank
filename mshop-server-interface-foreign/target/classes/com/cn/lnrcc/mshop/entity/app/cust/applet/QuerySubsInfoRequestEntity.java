package com.cn.lnrcc.mshop.entity.app.cust.applet;

import java.util.HashMap;
import java.util.Map;

import com.cn.lnrcc.mshop.entity.BaseReqEntity;
/** 查询预约信息请求报文 */
public class QuerySubsInfoRequestEntity extends BaseReqEntity {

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

	/** 证件类型 */
	private String certType = null;

	/** 证件号码 */
	private String certNumber = null;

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
	public static QuerySubsInfoRequestEntity getQuerySubsInfoRequestEntity(String appKey, Map<String, Object> mpParam) {
		QuerySubsInfoRequestEntity querySubsInfoRequestEntity = new QuerySubsInfoRequestEntity();
		querySubsInfoRequestEntity.setAppKey(appKey);
		querySubsInfoRequestEntity.setQuerySubsInfoRequestEntityMap(mpParam);
		return querySubsInfoRequestEntity;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getQuerySubsInfoRequestEntityMap() {

		Map<String, Object> querySubsInfoRequestEntityMap = new HashMap<String, Object>();
		querySubsInfoRequestEntityMap.put("header", this.getQuerySubsInfoRequestEntityHeaderMap());
		querySubsInfoRequestEntityMap.put("body", this.getQuerySubsInfoRequestEntityBodyMap());
		return querySubsInfoRequestEntityMap;
	}

	/**
	 * @返回报文头Map报文格式
	 */
	public Map<String, Object> getQuerySubsInfoRequestEntityHeaderMap() {

		return super.getReqEntityMap();
	}

	/**
	 * @返回报文体Map报文格式
	 */
	public Map<String, Object> getQuerySubsInfoRequestEntityBodyMap() {

		Map<String, Object> querySubsInfoRequestEntityBodyMap = new HashMap<String, Object>();
		if (super.isNotEmpty(this.nonceStr)) {
			// 随机字符串
			querySubsInfoRequestEntityBodyMap.put("nonceStr", this.nonceStr);
		}
		if (super.isNotEmpty(this.mchntNo)) {
			// 商户号
			querySubsInfoRequestEntityBodyMap.put("mchntNo", this.mchntNo);
		}
		if (super.isNotEmpty(this.custTokenId)) {
			// 客户唯一标识
			querySubsInfoRequestEntityBodyMap.put("custTokenId", this.custTokenId);
		}
		if (super.isNotEmpty(this.orgNo)) {
			// 机构号
			querySubsInfoRequestEntityBodyMap.put("orgNo", this.orgNo);
		}
		if (super.isNotEmpty(this.subsDate)) {
			// 预约日期
			querySubsInfoRequestEntityBodyMap.put("subsDate", this.subsDate);
		}
		if (super.isNotEmpty(this.certType)) {
			// 证件类型
			querySubsInfoRequestEntityBodyMap.put("certType", this.certType);
		}
		if (super.isNotEmpty(this.certNumber)) {
			// 证件号码
			querySubsInfoRequestEntityBodyMap.put("certNumber", this.certNumber);
		}
		if (super.isNotEmpty(this.subsCode)) {
			// 预约码
			querySubsInfoRequestEntityBodyMap.put("subsCode", this.subsCode);
		}
		if (super.isNotEmpty(this.deviceUniqueIdent)) {
			// 设备唯一标识
			querySubsInfoRequestEntityBodyMap.put("deviceUniqueIdent", this.deviceUniqueIdent);
		}
		return querySubsInfoRequestEntityBodyMap;
	}

	/**
	 * @Map报文
	 */
	public void setQuerySubsInfoRequestEntityMap(Map<String, Object> querySubsInfoRequestEntityMap) {

        this.setQuerySubsInfoRequestEntityHeaderMap((Map<String, Object>) querySubsInfoRequestEntityMap.get("header"));
        this.setQuerySubsInfoRequestEntityBodyMap((Map<String, Object>) querySubsInfoRequestEntityMap.get("body"));
	}

	/**
	 * @报文头Map报文
	 */
	public void setQuerySubsInfoRequestEntityHeaderMap(Map<String, Object> querySubsInfoRequestEntityHeaderMap) {

        super.setReqEntityMap(querySubsInfoRequestEntityHeaderMap);
	}

	/**
	 * @报文体Map报文
	 */
	public void setQuerySubsInfoRequestEntityBodyMap(Map<String, Object> querySubsInfoRequestEntityBodyMap) {

		// 随机字符串
		if (super.isNotEmpty(querySubsInfoRequestEntityBodyMap.get("nonceStr"))) {
			this.nonceStr = objToString(querySubsInfoRequestEntityBodyMap.get("nonceStr"));
		}

		// 商户号
		if (super.isNotEmpty(querySubsInfoRequestEntityBodyMap.get("mchntNo"))) {
			this.mchntNo = objToString(querySubsInfoRequestEntityBodyMap.get("mchntNo"));
		}

		// 客户唯一标识
		if (super.isNotEmpty(querySubsInfoRequestEntityBodyMap.get("custTokenId"))) {
			this.custTokenId = objToString(querySubsInfoRequestEntityBodyMap.get("custTokenId"));
		}

		// 机构号
		if (super.isNotEmpty(querySubsInfoRequestEntityBodyMap.get("orgNo"))) {
			this.orgNo = objToString(querySubsInfoRequestEntityBodyMap.get("orgNo"));
		}

		// 预约日期
		if (super.isNotEmpty(querySubsInfoRequestEntityBodyMap.get("subsDate"))) {
			this.subsDate = objToString(querySubsInfoRequestEntityBodyMap.get("subsDate"));
		}

		// 证件类型
		if (super.isNotEmpty(querySubsInfoRequestEntityBodyMap.get("certType"))) {
			this.certType = objToString(querySubsInfoRequestEntityBodyMap.get("certType"));
		}

		// 证件号码
		if (super.isNotEmpty(querySubsInfoRequestEntityBodyMap.get("certNumber"))) {
			this.certNumber = objToString(querySubsInfoRequestEntityBodyMap.get("certNumber"));
		}

		// 预约码
		if (super.isNotEmpty(querySubsInfoRequestEntityBodyMap.get("subsCode"))) {
			this.subsCode = objToString(querySubsInfoRequestEntityBodyMap.get("subsCode"));
		}

		// 设备唯一标识
		if (super.isNotEmpty(querySubsInfoRequestEntityBodyMap.get("deviceUniqueIdent"))) {
			this.deviceUniqueIdent = objToString(querySubsInfoRequestEntityBodyMap.get("deviceUniqueIdent"));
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
		if (this.isNotEmpty(this.certType) && this.certType.length() > 4) {
			super.setMessage("该请求参数certType:[" + this.certType + "]超过规定最大长度（4位）！");
			return false;
		}
		if (this.isNotEmpty(this.certNumber) && this.certNumber.length() > 32) {
			super.setMessage("该请求参数certNumber:[" + this.certNumber + "]超过规定最大长度（32位）！");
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
		if(super.isNotEmpty(certNumber)) {
			sb.append("&certNumber=" + certNumber);
		}
		if(super.isNotEmpty(certType)) {
			sb.append("&certType=" + certType);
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
