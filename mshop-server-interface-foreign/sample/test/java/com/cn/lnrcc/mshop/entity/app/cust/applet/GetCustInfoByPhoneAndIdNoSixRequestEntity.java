package com.cn.lnrcc.mshop.entity.app.cust.applet;

import java.util.HashMap;
import java.util.Map;

import com.cn.lnrcc.mshop.entity.BaseReqEntity;
/** 获取客户基本信息通过手机号和身份证后六位并验证短信验证码请求报文 */
public class GetCustInfoByPhoneAndIdNoSixRequestEntity extends BaseReqEntity {

	/** 随机字符串 */
	private String nonceStr = null;

	/** 商户号 */
	private String mchntNo = null;

	/** 客户唯一标识 */
	private String custTokenId = null;

	/** 客户经理ID */
	private String custMngId = null;

	/** 来源渠道 */
	private String ori = null;

	/** 身份证号 */
	private String pidNo = null;

	/** 手机号 */
	private String phone = null;

	/** 短信验证码唯一标识 */
	private String smsTokenId = null;

	/** 验证码 */
	private String smsVerCode = null;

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
	 * @return 客户经理ID
	 */
	public String getCustMngId() {
		return this.custMngId;
	}

	/**
	 * @param 客户经理ID
	 */
	public void setCustMngId(String custMngId) {
		this.custMngId = custMngId;
	}

	/**
	 * @return 来源渠道
	 */
	public String getOri() {
		return this.ori;
	}

	/**
	 * @param 来源渠道
	 */
	public void setOri(String ori) {
		this.ori = ori;
	}

	/**
	 * @return 身份证号
	 */
	public String getPidNo() {
		return this.pidNo;
	}

	/**
	 * @param 身份证号
	 */
	public void setPidNo(String pidNo) {
		this.pidNo = pidNo;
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
	 * @return 短信验证码唯一标识
	 */
	public String getSmsTokenId() {
		return this.smsTokenId;
	}

	/**
	 * @param 短信验证码唯一标识
	 */
	public void setSmsTokenId(String smsTokenId) {
		this.smsTokenId = smsTokenId;
	}

	/**
	 * @return 验证码
	 */
	public String getSmsVerCode() {
		return this.smsVerCode;
	}

	/**
	 * @param 验证码
	 */
	public void setSmsVerCode(String smsVerCode) {
		this.smsVerCode = smsVerCode;
	}

	/**
	 * 实例化接口
	 * @param mpParam 接收到的Map格式报文
	 */
	public static GetCustInfoByPhoneAndIdNoSixRequestEntity getGetCustInfoByPhoneAndIdNoSixRequestEntity(String appKey, Map<String, Object> mpParam) {
		GetCustInfoByPhoneAndIdNoSixRequestEntity getCustInfoByPhoneAndIdNoSixRequestEntity = new GetCustInfoByPhoneAndIdNoSixRequestEntity();
		getCustInfoByPhoneAndIdNoSixRequestEntity.setAppKey(appKey);
		getCustInfoByPhoneAndIdNoSixRequestEntity.setGetCustInfoByPhoneAndIdNoSixRequestEntityMap(mpParam);
		return getCustInfoByPhoneAndIdNoSixRequestEntity;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getGetCustInfoByPhoneAndIdNoSixRequestEntityMap() {

		Map<String, Object> getCustInfoByPhoneAndIdNoSixRequestEntityMap = new HashMap<String, Object>();
		getCustInfoByPhoneAndIdNoSixRequestEntityMap.put("header", this.getGetCustInfoByPhoneAndIdNoSixRequestEntityHeaderMap());
		getCustInfoByPhoneAndIdNoSixRequestEntityMap.put("body", this.getGetCustInfoByPhoneAndIdNoSixRequestEntityBodyMap());
		return getCustInfoByPhoneAndIdNoSixRequestEntityMap;
	}

	/**
	 * @返回报文头Map报文格式
	 */
	public Map<String, Object> getGetCustInfoByPhoneAndIdNoSixRequestEntityHeaderMap() {

		return super.getReqEntityMap();
	}

	/**
	 * @返回报文体Map报文格式
	 */
	public Map<String, Object> getGetCustInfoByPhoneAndIdNoSixRequestEntityBodyMap() {

		Map<String, Object> getCustInfoByPhoneAndIdNoSixRequestEntityBodyMap = new HashMap<String, Object>();
		if (super.isNotEmpty(this.nonceStr)) {
			// 随机字符串
			getCustInfoByPhoneAndIdNoSixRequestEntityBodyMap.put("nonceStr", this.nonceStr);
		}
		if (super.isNotEmpty(this.mchntNo)) {
			// 商户号
			getCustInfoByPhoneAndIdNoSixRequestEntityBodyMap.put("mchntNo", this.mchntNo);
		}
		if (super.isNotEmpty(this.custTokenId)) {
			// 客户唯一标识
			getCustInfoByPhoneAndIdNoSixRequestEntityBodyMap.put("custTokenId", this.custTokenId);
		}
		if (super.isNotEmpty(this.custMngId)) {
			// 客户经理ID
			getCustInfoByPhoneAndIdNoSixRequestEntityBodyMap.put("custMngId", this.custMngId);
		}
		if (super.isNotEmpty(this.ori)) {
			// 来源渠道
			getCustInfoByPhoneAndIdNoSixRequestEntityBodyMap.put("ori", this.ori);
		}
		if (super.isNotEmpty(this.pidNo)) {
			// 身份证号
			getCustInfoByPhoneAndIdNoSixRequestEntityBodyMap.put("pidNo", this.pidNo);
		}
		if (super.isNotEmpty(this.phone)) {
			// 手机号
			getCustInfoByPhoneAndIdNoSixRequestEntityBodyMap.put("phone", this.phone);
		}
		if (super.isNotEmpty(this.smsTokenId)) {
			// 短信验证码唯一标识
			getCustInfoByPhoneAndIdNoSixRequestEntityBodyMap.put("smsTokenId", this.smsTokenId);
		}
		if (super.isNotEmpty(this.smsVerCode)) {
			// 验证码
			getCustInfoByPhoneAndIdNoSixRequestEntityBodyMap.put("smsVerCode", this.smsVerCode);
		}
		return getCustInfoByPhoneAndIdNoSixRequestEntityBodyMap;
	}

	/**
	 * @Map报文
	 */
	public void setGetCustInfoByPhoneAndIdNoSixRequestEntityMap(Map<String, Object> getCustInfoByPhoneAndIdNoSixRequestEntityMap) {

        this.setGetCustInfoByPhoneAndIdNoSixRequestEntityHeaderMap((Map<String, Object>) getCustInfoByPhoneAndIdNoSixRequestEntityMap.get("header"));
        this.setGetCustInfoByPhoneAndIdNoSixRequestEntityBodyMap((Map<String, Object>) getCustInfoByPhoneAndIdNoSixRequestEntityMap.get("body"));
	}

	/**
	 * @报文头Map报文
	 */
	public void setGetCustInfoByPhoneAndIdNoSixRequestEntityHeaderMap(Map<String, Object> getCustInfoByPhoneAndIdNoSixRequestEntityHeaderMap) {

        super.setReqEntityMap(getCustInfoByPhoneAndIdNoSixRequestEntityHeaderMap);
	}

	/**
	 * @报文体Map报文
	 */
	public void setGetCustInfoByPhoneAndIdNoSixRequestEntityBodyMap(Map<String, Object> getCustInfoByPhoneAndIdNoSixRequestEntityBodyMap) {

		// 随机字符串
		if (super.isNotEmpty(getCustInfoByPhoneAndIdNoSixRequestEntityBodyMap.get("nonceStr"))) {
			this.nonceStr = objToString(getCustInfoByPhoneAndIdNoSixRequestEntityBodyMap.get("nonceStr"));
		}

		// 商户号
		if (super.isNotEmpty(getCustInfoByPhoneAndIdNoSixRequestEntityBodyMap.get("mchntNo"))) {
			this.mchntNo = objToString(getCustInfoByPhoneAndIdNoSixRequestEntityBodyMap.get("mchntNo"));
		}

		// 客户唯一标识
		if (super.isNotEmpty(getCustInfoByPhoneAndIdNoSixRequestEntityBodyMap.get("custTokenId"))) {
			this.custTokenId = objToString(getCustInfoByPhoneAndIdNoSixRequestEntityBodyMap.get("custTokenId"));
		}

		// 客户经理ID
		if (super.isNotEmpty(getCustInfoByPhoneAndIdNoSixRequestEntityBodyMap.get("custMngId"))) {
			this.custMngId = objToString(getCustInfoByPhoneAndIdNoSixRequestEntityBodyMap.get("custMngId"));
		}

		// 来源渠道
		if (super.isNotEmpty(getCustInfoByPhoneAndIdNoSixRequestEntityBodyMap.get("ori"))) {
			this.ori = objToString(getCustInfoByPhoneAndIdNoSixRequestEntityBodyMap.get("ori"));
		}

		// 身份证号
		if (super.isNotEmpty(getCustInfoByPhoneAndIdNoSixRequestEntityBodyMap.get("pidNo"))) {
			this.pidNo = objToString(getCustInfoByPhoneAndIdNoSixRequestEntityBodyMap.get("pidNo"));
		}

		// 手机号
		if (super.isNotEmpty(getCustInfoByPhoneAndIdNoSixRequestEntityBodyMap.get("phone"))) {
			this.phone = objToString(getCustInfoByPhoneAndIdNoSixRequestEntityBodyMap.get("phone"));
		}

		// 短信验证码唯一标识
		if (super.isNotEmpty(getCustInfoByPhoneAndIdNoSixRequestEntityBodyMap.get("smsTokenId"))) {
			this.smsTokenId = objToString(getCustInfoByPhoneAndIdNoSixRequestEntityBodyMap.get("smsTokenId"));
		}

		// 验证码
		if (super.isNotEmpty(getCustInfoByPhoneAndIdNoSixRequestEntityBodyMap.get("smsVerCode"))) {
			this.smsVerCode = objToString(getCustInfoByPhoneAndIdNoSixRequestEntityBodyMap.get("smsVerCode"));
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
		if (this.isEmpty(this.custMngId)) {
			super.setMessage("该请求参数custMngId为空！");
			return false;
		}
		if (this.isEmpty(this.ori)) {
			super.setMessage("该请求参数ori为空！");
			return false;
		}
		if (this.isEmpty(this.pidNo)) {
			super.setMessage("该请求参数pidNo为空！");
			return false;
		}
		if (this.isEmpty(this.phone)) {
			super.setMessage("该请求参数phone为空！");
			return false;
		}
		if (this.isEmpty(this.smsTokenId)) {
			super.setMessage("该请求参数smsTokenId为空！");
			return false;
		}
		if (this.isEmpty(this.smsVerCode)) {
			super.setMessage("该请求参数smsVerCode为空！");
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
		if (this.isNotEmpty(this.custMngId) && this.custMngId.length() > 50) {
			super.setMessage("该请求参数custMngId:[" + this.custMngId + "]超过规定最大长度（50位）！");
			return false;
		}
		if (this.isNotEmpty(this.ori) && this.ori.length() > 10) {
			super.setMessage("该请求参数ori:[" + this.ori + "]超过规定最大长度（10位）！");
			return false;
		}
		if (this.isNotEmpty(this.pidNo) && this.pidNo.length() > 6) {
			super.setMessage("该请求参数pidNo:[" + this.pidNo + "]超过规定最大长度（6位）！");
			return false;
		}
		if (this.isNotEmpty(this.phone) && this.phone.length() > 11) {
			super.setMessage("该请求参数phone:[" + this.phone + "]超过规定最大长度（11位）！");
			return false;
		}
		if (this.isNotEmpty(this.smsTokenId) && this.smsTokenId.length() > 512) {
			super.setMessage("该请求参数smsTokenId:[" + this.smsTokenId + "]超过规定最大长度（512位）！");
			return false;
		}
		if (this.isNotEmpty(this.smsVerCode) && this.smsVerCode.length() > 6) {
			super.setMessage("该请求参数smsVerCode:[" + this.smsVerCode + "]超过规定最大长度（6位）！");
			return false;
		}
		return true;
	}

	public String toString() {
		StringBuilder sb = new StringBuilder();
		if(super.isNotEmpty(custMngId)) {
			sb.append("&custMngId=" + custMngId);
		}
		if(super.isNotEmpty(custTokenId)) {
			sb.append("&custTokenId=" + custTokenId);
		}
		if(super.isNotEmpty(mchntNo)) {
			sb.append("&mchntNo=" + mchntNo);
		}
		if(super.isNotEmpty(nonceStr)) {
			sb.append("&nonceStr=" + nonceStr);
		}
		if(super.isNotEmpty(ori)) {
			sb.append("&ori=" + ori);
		}
		if(super.isNotEmpty(phone)) {
			sb.append("&phone=" + phone);
		}
		if(super.isNotEmpty(pidNo)) {
			sb.append("&pidNo=" + pidNo);
		}
		if(super.isNotEmpty(smsTokenId)) {
			sb.append("&smsTokenId=" + smsTokenId);
		}
		if(super.isNotEmpty(smsVerCode)) {
			sb.append("&smsVerCode=" + smsVerCode);
		}
		String value = sb.toString();
		value = value.substring(1);
		return value;
	}

}
