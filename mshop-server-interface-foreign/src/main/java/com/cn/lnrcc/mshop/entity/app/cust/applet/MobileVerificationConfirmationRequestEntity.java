package com.cn.lnrcc.mshop.entity.app.cust.applet;

import java.util.HashMap;
import java.util.Map;

import com.cn.lnrcc.mshop.entity.BaseReqEntity;
/** 手机验证确认请求报文 */
public class MobileVerificationConfirmationRequestEntity extends BaseReqEntity {

	/** 随机字符串 */
	private String nonceStr = null;

	/** 商户号 */
	private String mchntNo = null;

	/** 客户唯一标识 */
	private String custTokenId = null;

	/** 用户填写的验证码 */
	private String authCode = null;

	/** 设备号（用户id） */
	private String deviceNum = null;

	/** 坐席柜员号 */
	private String tellerNo = null;

	/** 交易码 */
	private String tradeCode = null;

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
	 * @return 用户填写的验证码
	 */
	public String getAuthCode() {
		return this.authCode;
	}

	/**
	 * @param 用户填写的验证码
	 */
	public void setAuthCode(String authCode) {
		this.authCode = authCode;
	}

	/**
	 * @return 设备号（用户id）
	 */
	public String getDeviceNum() {
		return this.deviceNum;
	}

	/**
	 * @param 设备号（用户id）
	 */
	public void setDeviceNum(String deviceNum) {
		this.deviceNum = deviceNum;
	}

	/**
	 * @return 坐席柜员号
	 */
	public String getTellerNo() {
		return this.tellerNo;
	}

	/**
	 * @param 坐席柜员号
	 */
	public void setTellerNo(String tellerNo) {
		this.tellerNo = tellerNo;
	}

	/**
	 * @return 交易码
	 */
	public String getTradeCode() {
		return this.tradeCode;
	}

	/**
	 * @param 交易码
	 */
	public void setTradeCode(String tradeCode) {
		this.tradeCode = tradeCode;
	}

	/**
	 * 实例化接口
	 * @param mpParam 接收到的Map格式报文
	 */
	public static MobileVerificationConfirmationRequestEntity getMobileVerificationConfirmationRequestEntity(String appKey, Map<String, Object> mpParam) {
		MobileVerificationConfirmationRequestEntity mobileVerificationConfirmationRequestEntity = new MobileVerificationConfirmationRequestEntity();
		mobileVerificationConfirmationRequestEntity.setAppKey(appKey);
		mobileVerificationConfirmationRequestEntity.setMobileVerificationConfirmationRequestEntityMap(mpParam);
		return mobileVerificationConfirmationRequestEntity;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMobileVerificationConfirmationRequestEntityMap() {

		Map<String, Object> mobileVerificationConfirmationRequestEntityMap = new HashMap<String, Object>();
		mobileVerificationConfirmationRequestEntityMap.put("header", this.getMobileVerificationConfirmationRequestEntityHeaderMap());
		mobileVerificationConfirmationRequestEntityMap.put("body", this.getMobileVerificationConfirmationRequestEntityBodyMap());
		return mobileVerificationConfirmationRequestEntityMap;
	}

	/**
	 * @返回报文头Map报文格式
	 */
	public Map<String, Object> getMobileVerificationConfirmationRequestEntityHeaderMap() {

		return super.getReqEntityMap();
	}

	/**
	 * @返回报文体Map报文格式
	 */
	public Map<String, Object> getMobileVerificationConfirmationRequestEntityBodyMap() {

		Map<String, Object> mobileVerificationConfirmationRequestEntityBodyMap = new HashMap<String, Object>();
		if (super.isNotEmpty(this.nonceStr)) {
			// 随机字符串
			mobileVerificationConfirmationRequestEntityBodyMap.put("nonceStr", this.nonceStr);
		}
		if (super.isNotEmpty(this.mchntNo)) {
			// 商户号
			mobileVerificationConfirmationRequestEntityBodyMap.put("mchntNo", this.mchntNo);
		}
		if (super.isNotEmpty(this.custTokenId)) {
			// 客户唯一标识
			mobileVerificationConfirmationRequestEntityBodyMap.put("custTokenId", this.custTokenId);
		}
		if (super.isNotEmpty(this.authCode)) {
			// 用户填写的验证码
			mobileVerificationConfirmationRequestEntityBodyMap.put("authCode", this.authCode);
		}
		if (super.isNotEmpty(this.deviceNum)) {
			// 设备号（用户id）
			mobileVerificationConfirmationRequestEntityBodyMap.put("deviceNum", this.deviceNum);
		}
		if (super.isNotEmpty(this.tellerNo)) {
			// 坐席柜员号
			mobileVerificationConfirmationRequestEntityBodyMap.put("tellerNo", this.tellerNo);
		}
		if (super.isNotEmpty(this.tradeCode)) {
			// 交易码
			mobileVerificationConfirmationRequestEntityBodyMap.put("tradeCode", this.tradeCode);
		}
		return mobileVerificationConfirmationRequestEntityBodyMap;
	}

	/**
	 * @Map报文
	 */
	public void setMobileVerificationConfirmationRequestEntityMap(Map<String, Object> mobileVerificationConfirmationRequestEntityMap) {

        this.setMobileVerificationConfirmationRequestEntityHeaderMap((Map<String, Object>) mobileVerificationConfirmationRequestEntityMap.get("header"));
        this.setMobileVerificationConfirmationRequestEntityBodyMap((Map<String, Object>) mobileVerificationConfirmationRequestEntityMap.get("body"));
	}

	/**
	 * @报文头Map报文
	 */
	public void setMobileVerificationConfirmationRequestEntityHeaderMap(Map<String, Object> mobileVerificationConfirmationRequestEntityHeaderMap) {

        super.setReqEntityMap(mobileVerificationConfirmationRequestEntityHeaderMap);
	}

	/**
	 * @报文体Map报文
	 */
	public void setMobileVerificationConfirmationRequestEntityBodyMap(Map<String, Object> mobileVerificationConfirmationRequestEntityBodyMap) {

		// 随机字符串
		if (super.isNotEmpty(mobileVerificationConfirmationRequestEntityBodyMap.get("nonceStr"))) {
			this.nonceStr = objToString(mobileVerificationConfirmationRequestEntityBodyMap.get("nonceStr"));
		}

		// 商户号
		if (super.isNotEmpty(mobileVerificationConfirmationRequestEntityBodyMap.get("mchntNo"))) {
			this.mchntNo = objToString(mobileVerificationConfirmationRequestEntityBodyMap.get("mchntNo"));
		}

		// 客户唯一标识
		if (super.isNotEmpty(mobileVerificationConfirmationRequestEntityBodyMap.get("custTokenId"))) {
			this.custTokenId = objToString(mobileVerificationConfirmationRequestEntityBodyMap.get("custTokenId"));
		}

		// 用户填写的验证码
		if (super.isNotEmpty(mobileVerificationConfirmationRequestEntityBodyMap.get("authCode"))) {
			this.authCode = objToString(mobileVerificationConfirmationRequestEntityBodyMap.get("authCode"));
		}

		// 设备号（用户id）
		if (super.isNotEmpty(mobileVerificationConfirmationRequestEntityBodyMap.get("deviceNum"))) {
			this.deviceNum = objToString(mobileVerificationConfirmationRequestEntityBodyMap.get("deviceNum"));
		}

		// 坐席柜员号
		if (super.isNotEmpty(mobileVerificationConfirmationRequestEntityBodyMap.get("tellerNo"))) {
			this.tellerNo = objToString(mobileVerificationConfirmationRequestEntityBodyMap.get("tellerNo"));
		}

		// 交易码
		if (super.isNotEmpty(mobileVerificationConfirmationRequestEntityBodyMap.get("tradeCode"))) {
			this.tradeCode = objToString(mobileVerificationConfirmationRequestEntityBodyMap.get("tradeCode"));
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
		if (this.isEmpty(this.authCode)) {
			super.setMessage("该请求参数authCode为空！");
			return false;
		}
		if (this.isEmpty(this.deviceNum)) {
			super.setMessage("该请求参数deviceNum为空！");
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
		if (this.isNotEmpty(this.authCode) && this.authCode.length() > 6) {
			super.setMessage("该请求参数authCode:[" + this.authCode + "]超过规定最大长度（6位）！");
			return false;
		}
		if (this.isNotEmpty(this.deviceNum) && this.deviceNum.length() > 50) {
			super.setMessage("该请求参数deviceNum:[" + this.deviceNum + "]超过规定最大长度（50位）！");
			return false;
		}
		if (this.isNotEmpty(this.tellerNo) && this.tellerNo.length() > 10) {
			super.setMessage("该请求参数tellerNo:[" + this.tellerNo + "]超过规定最大长度（10位）！");
			return false;
		}
		if (this.isNotEmpty(this.tradeCode) && this.tradeCode.length() > 10) {
			super.setMessage("该请求参数tradeCode:[" + this.tradeCode + "]超过规定最大长度（10位）！");
			return false;
		}
		return true;
	}

	public String toString() {
		StringBuilder sb = new StringBuilder();
		if(super.isNotEmpty(authCode)) {
			sb.append("&authCode=" + authCode);
		}
		if(super.isNotEmpty(custTokenId)) {
			sb.append("&custTokenId=" + custTokenId);
		}
		if(super.isNotEmpty(deviceNum)) {
			sb.append("&deviceNum=" + deviceNum);
		}
		if(super.isNotEmpty(mchntNo)) {
			sb.append("&mchntNo=" + mchntNo);
		}
		if(super.isNotEmpty(nonceStr)) {
			sb.append("&nonceStr=" + nonceStr);
		}
		if(super.isNotEmpty(tellerNo)) {
			sb.append("&tellerNo=" + tellerNo);
		}
		if(super.isNotEmpty(tradeCode)) {
			sb.append("&tradeCode=" + tradeCode);
		}
		String value = sb.toString();
		value = value.substring(1);
		return value;
	}

}
