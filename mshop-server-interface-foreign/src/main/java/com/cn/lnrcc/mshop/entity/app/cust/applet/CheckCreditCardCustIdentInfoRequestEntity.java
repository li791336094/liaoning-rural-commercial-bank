package com.cn.lnrcc.mshop.entity.app.cust.applet;

import java.util.HashMap;
import java.util.Map;

import com.cn.lnrcc.mshop.entity.BaseReqEntity;
/** 校验信用卡客户身份信息请求报文 */
public class CheckCreditCardCustIdentInfoRequestEntity extends BaseReqEntity {

	/** 随机字符串 */
	private String nonceStr = null;

	/** 商户号 */
	private String mchntNo = null;

	/** 客户唯一标识 */
	private String custTokenId = null;

	/** 身份证号 */
	private String idCard = null;

	/** 客户姓名 */
	private String custName = null;

	/** 手机号TokenId */
	private String phoneTokenId = null;

	/** 短信唯一标识 */
	private String smsTokenId = null;

	/** 短信验证码 */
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
	 * @return 身份证号
	 */
	public String getIdCard() {
		return this.idCard;
	}

	/**
	 * @param 身份证号
	 */
	public void setIdCard(String idCard) {
		this.idCard = idCard;
	}

	/**
	 * @return 客户姓名
	 */
	public String getCustName() {
		return this.custName;
	}

	/**
	 * @param 客户姓名
	 */
	public void setCustName(String custName) {
		this.custName = custName;
	}

	/**
	 * @return 手机号TokenId
	 */
	public String getPhoneTokenId() {
		return this.phoneTokenId;
	}

	/**
	 * @param 手机号TokenId
	 */
	public void setPhoneTokenId(String phoneTokenId) {
		this.phoneTokenId = phoneTokenId;
	}

	/**
	 * @return 短信唯一标识
	 */
	public String getSmsTokenId() {
		return this.smsTokenId;
	}

	/**
	 * @param 短信唯一标识
	 */
	public void setSmsTokenId(String smsTokenId) {
		this.smsTokenId = smsTokenId;
	}

	/**
	 * @return 短信验证码
	 */
	public String getSmsVerCode() {
		return this.smsVerCode;
	}

	/**
	 * @param 短信验证码
	 */
	public void setSmsVerCode(String smsVerCode) {
		this.smsVerCode = smsVerCode;
	}

	/**
	 * 实例化接口
	 * @param mpParam 接收到的Map格式报文
	 */
	public static CheckCreditCardCustIdentInfoRequestEntity getCheckCreditCardCustIdentInfoRequestEntity(String appKey, Map<String, Object> mpParam) {
		CheckCreditCardCustIdentInfoRequestEntity checkCreditCardCustIdentInfoRequestEntity = new CheckCreditCardCustIdentInfoRequestEntity();
		checkCreditCardCustIdentInfoRequestEntity.setAppKey(appKey);
		checkCreditCardCustIdentInfoRequestEntity.setCheckCreditCardCustIdentInfoRequestEntityMap(mpParam);
		return checkCreditCardCustIdentInfoRequestEntity;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getCheckCreditCardCustIdentInfoRequestEntityMap() {

		Map<String, Object> checkCreditCardCustIdentInfoRequestEntityMap = new HashMap<String, Object>();
		checkCreditCardCustIdentInfoRequestEntityMap.put("header", this.getCheckCreditCardCustIdentInfoRequestEntityHeaderMap());
		checkCreditCardCustIdentInfoRequestEntityMap.put("body", this.getCheckCreditCardCustIdentInfoRequestEntityBodyMap());
		return checkCreditCardCustIdentInfoRequestEntityMap;
	}

	/**
	 * @返回报文头Map报文格式
	 */
	public Map<String, Object> getCheckCreditCardCustIdentInfoRequestEntityHeaderMap() {

		return super.getReqEntityMap();
	}

	/**
	 * @返回报文体Map报文格式
	 */
	public Map<String, Object> getCheckCreditCardCustIdentInfoRequestEntityBodyMap() {

		Map<String, Object> checkCreditCardCustIdentInfoRequestEntityBodyMap = new HashMap<String, Object>();
		if (super.isNotEmpty(this.nonceStr)) {
			// 随机字符串
			checkCreditCardCustIdentInfoRequestEntityBodyMap.put("nonceStr", this.nonceStr);
		}
		if (super.isNotEmpty(this.mchntNo)) {
			// 商户号
			checkCreditCardCustIdentInfoRequestEntityBodyMap.put("mchntNo", this.mchntNo);
		}
		if (super.isNotEmpty(this.custTokenId)) {
			// 客户唯一标识
			checkCreditCardCustIdentInfoRequestEntityBodyMap.put("custTokenId", this.custTokenId);
		}
		if (super.isNotEmpty(this.idCard)) {
			// 身份证号
			checkCreditCardCustIdentInfoRequestEntityBodyMap.put("idCard", this.idCard);
		}
		if (super.isNotEmpty(this.custName)) {
			// 客户姓名
			checkCreditCardCustIdentInfoRequestEntityBodyMap.put("custName", this.custName);
		}
		if (super.isNotEmpty(this.phoneTokenId)) {
			// 手机号TokenId
			checkCreditCardCustIdentInfoRequestEntityBodyMap.put("phoneTokenId", this.phoneTokenId);
		}
		if (super.isNotEmpty(this.smsTokenId)) {
			// 短信唯一标识
			checkCreditCardCustIdentInfoRequestEntityBodyMap.put("smsTokenId", this.smsTokenId);
		}
		if (super.isNotEmpty(this.smsVerCode)) {
			// 短信验证码
			checkCreditCardCustIdentInfoRequestEntityBodyMap.put("smsVerCode", this.smsVerCode);
		}
		return checkCreditCardCustIdentInfoRequestEntityBodyMap;
	}

	/**
	 * @Map报文
	 */
	public void setCheckCreditCardCustIdentInfoRequestEntityMap(Map<String, Object> checkCreditCardCustIdentInfoRequestEntityMap) {

        this.setCheckCreditCardCustIdentInfoRequestEntityHeaderMap((Map<String, Object>) checkCreditCardCustIdentInfoRequestEntityMap.get("header"));
        this.setCheckCreditCardCustIdentInfoRequestEntityBodyMap((Map<String, Object>) checkCreditCardCustIdentInfoRequestEntityMap.get("body"));
	}

	/**
	 * @报文头Map报文
	 */
	public void setCheckCreditCardCustIdentInfoRequestEntityHeaderMap(Map<String, Object> checkCreditCardCustIdentInfoRequestEntityHeaderMap) {

        super.setReqEntityMap(checkCreditCardCustIdentInfoRequestEntityHeaderMap);
	}

	/**
	 * @报文体Map报文
	 */
	public void setCheckCreditCardCustIdentInfoRequestEntityBodyMap(Map<String, Object> checkCreditCardCustIdentInfoRequestEntityBodyMap) {

		// 随机字符串
		if (super.isNotEmpty(checkCreditCardCustIdentInfoRequestEntityBodyMap.get("nonceStr"))) {
			this.nonceStr = objToString(checkCreditCardCustIdentInfoRequestEntityBodyMap.get("nonceStr"));
		}

		// 商户号
		if (super.isNotEmpty(checkCreditCardCustIdentInfoRequestEntityBodyMap.get("mchntNo"))) {
			this.mchntNo = objToString(checkCreditCardCustIdentInfoRequestEntityBodyMap.get("mchntNo"));
		}

		// 客户唯一标识
		if (super.isNotEmpty(checkCreditCardCustIdentInfoRequestEntityBodyMap.get("custTokenId"))) {
			this.custTokenId = objToString(checkCreditCardCustIdentInfoRequestEntityBodyMap.get("custTokenId"));
		}

		// 身份证号
		if (super.isNotEmpty(checkCreditCardCustIdentInfoRequestEntityBodyMap.get("idCard"))) {
			this.idCard = objToString(checkCreditCardCustIdentInfoRequestEntityBodyMap.get("idCard"));
		}

		// 客户姓名
		if (super.isNotEmpty(checkCreditCardCustIdentInfoRequestEntityBodyMap.get("custName"))) {
			this.custName = objToString(checkCreditCardCustIdentInfoRequestEntityBodyMap.get("custName"));
		}

		// 手机号TokenId
		if (super.isNotEmpty(checkCreditCardCustIdentInfoRequestEntityBodyMap.get("phoneTokenId"))) {
			this.phoneTokenId = objToString(checkCreditCardCustIdentInfoRequestEntityBodyMap.get("phoneTokenId"));
		}

		// 短信唯一标识
		if (super.isNotEmpty(checkCreditCardCustIdentInfoRequestEntityBodyMap.get("smsTokenId"))) {
			this.smsTokenId = objToString(checkCreditCardCustIdentInfoRequestEntityBodyMap.get("smsTokenId"));
		}

		// 短信验证码
		if (super.isNotEmpty(checkCreditCardCustIdentInfoRequestEntityBodyMap.get("smsVerCode"))) {
			this.smsVerCode = objToString(checkCreditCardCustIdentInfoRequestEntityBodyMap.get("smsVerCode"));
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
		if (this.isEmpty(this.idCard)) {
			super.setMessage("该请求参数idCard为空！");
			return false;
		}
		if (this.isEmpty(this.custName)) {
			super.setMessage("该请求参数custName为空！");
			return false;
		}
		if (this.isEmpty(this.phoneTokenId)) {
			super.setMessage("该请求参数phoneTokenId为空！");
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
		if (this.isNotEmpty(this.idCard) && this.idCard.length() > 18) {
			super.setMessage("该请求参数idCard:[" + this.idCard + "]超过规定最大长度（18位）！");
			return false;
		}
		if (this.isNotEmpty(this.custName) && this.custName.length() > 200) {
			super.setMessage("该请求参数custName:[" + this.custName + "]超过规定最大长度（200位）！");
			return false;
		}
		if (this.isNotEmpty(this.smsTokenId) && this.smsTokenId.length() > 512) {
			super.setMessage("该请求参数smsTokenId:[" + this.smsTokenId + "]超过规定最大长度（512位）！");
			return false;
		}
		return true;
	}

	public String toString() {
		StringBuilder sb = new StringBuilder();
		if(super.isNotEmpty(custName)) {
			sb.append("&custName=" + custName);
		}
		if(super.isNotEmpty(custTokenId)) {
			sb.append("&custTokenId=" + custTokenId);
		}
		if(super.isNotEmpty(idCard)) {
			sb.append("&idCard=" + idCard);
		}
		if(super.isNotEmpty(mchntNo)) {
			sb.append("&mchntNo=" + mchntNo);
		}
		if(super.isNotEmpty(nonceStr)) {
			sb.append("&nonceStr=" + nonceStr);
		}
		if(super.isNotEmpty(phoneTokenId)) {
			sb.append("&phoneTokenId=" + phoneTokenId);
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
