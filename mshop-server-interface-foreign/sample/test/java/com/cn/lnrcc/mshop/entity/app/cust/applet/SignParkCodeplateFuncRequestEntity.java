package com.cn.lnrcc.mshop.entity.app.cust.applet;

import java.util.HashMap;
import java.util.Map;

import com.cn.lnrcc.mshop.entity.BaseReqEntity;
/** 签约停车码牌功能请求报文 */
public class SignParkCodeplateFuncRequestEntity extends BaseReqEntity {

	/** 随机字符串 */
	private String nonceStr = null;

	/** 商户号 */
	private String mchntNo = null;

	/** 客户唯一标识 */
	private String custTokenId = null;

	/** 客户昵称 */
	private String custNicknm = null;

	/** 手机号 */
	private String phone = null;

	/** 车牌类型 0-蓝牌（默认） 1-绿牌 2-黄牌 */
	private String licplateType = null;

	/** 车牌号 */
	private String licplateNo = null;

	/** 是否微信授权手机号0-否，1-是 */
	private String wechatAuth = null;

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
	 * @return 客户昵称
	 */
	public String getCustNicknm() {
		return this.custNicknm;
	}

	/**
	 * @param 客户昵称
	 */
	public void setCustNicknm(String custNicknm) {
		this.custNicknm = custNicknm;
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
	 * @return 车牌类型 0-蓝牌（默认） 1-绿牌 2-黄牌
	 */
	public String getLicplateType() {
		return this.licplateType;
	}

	/**
	 * @param 车牌类型 0-蓝牌（默认） 1-绿牌 2-黄牌
	 */
	public void setLicplateType(String licplateType) {
		this.licplateType = licplateType;
	}

	/**
	 * @return 车牌号
	 */
	public String getLicplateNo() {
		return this.licplateNo;
	}

	/**
	 * @param 车牌号
	 */
	public void setLicplateNo(String licplateNo) {
		this.licplateNo = licplateNo;
	}

	/**
	 * @return 是否微信授权手机号0-否，1-是
	 */
	public String getWechatAuth() {
		return this.wechatAuth;
	}

	/**
	 * @param 是否微信授权手机号0-否，1-是
	 */
	public void setWechatAuth(String wechatAuth) {
		this.wechatAuth = wechatAuth;
	}

	/**
	 * 实例化接口
	 * @param mpParam 接收到的Map格式报文
	 */
	public static SignParkCodeplateFuncRequestEntity getSignParkCodeplateFuncRequestEntity(String appKey, Map<String, Object> mpParam) {
		SignParkCodeplateFuncRequestEntity signParkCodeplateFuncRequestEntity = new SignParkCodeplateFuncRequestEntity();
		signParkCodeplateFuncRequestEntity.setAppKey(appKey);
		signParkCodeplateFuncRequestEntity.setSignParkCodeplateFuncRequestEntityMap(mpParam);
		return signParkCodeplateFuncRequestEntity;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getSignParkCodeplateFuncRequestEntityMap() {

		Map<String, Object> signParkCodeplateFuncRequestEntityMap = new HashMap<String, Object>();
		signParkCodeplateFuncRequestEntityMap.put("header", this.getSignParkCodeplateFuncRequestEntityHeaderMap());
		signParkCodeplateFuncRequestEntityMap.put("body", this.getSignParkCodeplateFuncRequestEntityBodyMap());
		return signParkCodeplateFuncRequestEntityMap;
	}

	/**
	 * @返回报文头Map报文格式
	 */
	public Map<String, Object> getSignParkCodeplateFuncRequestEntityHeaderMap() {

		return super.getReqEntityMap();
	}

	/**
	 * @返回报文体Map报文格式
	 */
	public Map<String, Object> getSignParkCodeplateFuncRequestEntityBodyMap() {

		Map<String, Object> signParkCodeplateFuncRequestEntityBodyMap = new HashMap<String, Object>();
		if (super.isNotEmpty(this.nonceStr)) {
			// 随机字符串
			signParkCodeplateFuncRequestEntityBodyMap.put("nonceStr", this.nonceStr);
		}
		if (super.isNotEmpty(this.mchntNo)) {
			// 商户号
			signParkCodeplateFuncRequestEntityBodyMap.put("mchntNo", this.mchntNo);
		}
		if (super.isNotEmpty(this.custTokenId)) {
			// 客户唯一标识
			signParkCodeplateFuncRequestEntityBodyMap.put("custTokenId", this.custTokenId);
		}
		if (super.isNotEmpty(this.custNicknm)) {
			// 客户昵称
			signParkCodeplateFuncRequestEntityBodyMap.put("custNicknm", this.custNicknm);
		}
		if (super.isNotEmpty(this.phone)) {
			// 手机号
			signParkCodeplateFuncRequestEntityBodyMap.put("phone", this.phone);
		}
		if (super.isNotEmpty(this.licplateType)) {
			// 车牌类型 0蓝牌（默认） 1绿牌 2黄牌
			signParkCodeplateFuncRequestEntityBodyMap.put("licplateType", this.licplateType);
		}
		if (super.isNotEmpty(this.licplateNo)) {
			// 车牌号
			signParkCodeplateFuncRequestEntityBodyMap.put("licplateNo", this.licplateNo);
		}
		if (super.isNotEmpty(this.wechatAuth)) {
			// 是否微信授权手机号0否，1是
			signParkCodeplateFuncRequestEntityBodyMap.put("wechatAuth", this.wechatAuth);
		}
		return signParkCodeplateFuncRequestEntityBodyMap;
	}

	/**
	 * @Map报文
	 */
	public void setSignParkCodeplateFuncRequestEntityMap(Map<String, Object> signParkCodeplateFuncRequestEntityMap) {

        this.setSignParkCodeplateFuncRequestEntityHeaderMap((Map<String, Object>) signParkCodeplateFuncRequestEntityMap.get("header"));
        this.setSignParkCodeplateFuncRequestEntityBodyMap((Map<String, Object>) signParkCodeplateFuncRequestEntityMap.get("body"));
	}

	/**
	 * @报文头Map报文
	 */
	public void setSignParkCodeplateFuncRequestEntityHeaderMap(Map<String, Object> signParkCodeplateFuncRequestEntityHeaderMap) {

        super.setReqEntityMap(signParkCodeplateFuncRequestEntityHeaderMap);
	}

	/**
	 * @报文体Map报文
	 */
	public void setSignParkCodeplateFuncRequestEntityBodyMap(Map<String, Object> signParkCodeplateFuncRequestEntityBodyMap) {

		// 随机字符串
		if (super.isNotEmpty(signParkCodeplateFuncRequestEntityBodyMap.get("nonceStr"))) {
			this.nonceStr = objToString(signParkCodeplateFuncRequestEntityBodyMap.get("nonceStr"));
		}

		// 商户号
		if (super.isNotEmpty(signParkCodeplateFuncRequestEntityBodyMap.get("mchntNo"))) {
			this.mchntNo = objToString(signParkCodeplateFuncRequestEntityBodyMap.get("mchntNo"));
		}

		// 客户唯一标识
		if (super.isNotEmpty(signParkCodeplateFuncRequestEntityBodyMap.get("custTokenId"))) {
			this.custTokenId = objToString(signParkCodeplateFuncRequestEntityBodyMap.get("custTokenId"));
		}

		// 客户昵称
		if (super.isNotEmpty(signParkCodeplateFuncRequestEntityBodyMap.get("custNicknm"))) {
			this.custNicknm = objToString(signParkCodeplateFuncRequestEntityBodyMap.get("custNicknm"));
		}

		// 手机号
		if (super.isNotEmpty(signParkCodeplateFuncRequestEntityBodyMap.get("phone"))) {
			this.phone = objToString(signParkCodeplateFuncRequestEntityBodyMap.get("phone"));
		}

		// 车牌类型 0蓝牌（默认） 1绿牌 2黄牌
		if (super.isNotEmpty(signParkCodeplateFuncRequestEntityBodyMap.get("licplateType"))) {
			this.licplateType = objToString(signParkCodeplateFuncRequestEntityBodyMap.get("licplateType"));
		}

		// 车牌号
		if (super.isNotEmpty(signParkCodeplateFuncRequestEntityBodyMap.get("licplateNo"))) {
			this.licplateNo = objToString(signParkCodeplateFuncRequestEntityBodyMap.get("licplateNo"));
		}

		// 是否微信授权手机号0否，1是
		if (super.isNotEmpty(signParkCodeplateFuncRequestEntityBodyMap.get("wechatAuth"))) {
			this.wechatAuth = objToString(signParkCodeplateFuncRequestEntityBodyMap.get("wechatAuth"));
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
		if (this.isEmpty(this.phone)) {
			super.setMessage("该请求参数phone为空！");
			return false;
		}
		if (this.isEmpty(this.licplateType)) {
			super.setMessage("该请求参数licplateType为空！");
			return false;
		}
		if (this.isEmpty(this.licplateNo)) {
			super.setMessage("该请求参数licplateNo为空！");
			return false;
		}
		if (this.isEmpty(this.wechatAuth)) {
			super.setMessage("该请求参数wechatAuth为空！");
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
		if (this.isNotEmpty(this.custNicknm) && this.custNicknm.length() > 50) {
			super.setMessage("该请求参数custNicknm:[" + this.custNicknm + "]超过规定最大长度（50位）！");
			return false;
		}
		if (this.isNotEmpty(this.phone) && this.phone.length() > 20) {
			super.setMessage("该请求参数phone:[" + this.phone + "]超过规定最大长度（20位）！");
			return false;
		}
		if (this.isNotEmpty(this.licplateType) && this.licplateType.length() > 1) {
			super.setMessage("该请求参数licplateType:[" + this.licplateType + "]超过规定最大长度（1位）！");
			return false;
		}
		if (this.isNotEmpty(this.licplateNo) && this.licplateNo.length() > 20) {
			super.setMessage("该请求参数licplateNo:[" + this.licplateNo + "]超过规定最大长度（20位）！");
			return false;
		}
		if (this.isNotEmpty(this.wechatAuth) && this.wechatAuth.length() > 32) {
			super.setMessage("该请求参数wechatAuth:[" + this.wechatAuth + "]超过规定最大长度（32位）！");
			return false;
		}
		return true;
	}

	public String toString() {
		StringBuilder sb = new StringBuilder();
		if(super.isNotEmpty(custNicknm)) {
			sb.append("&custNicknm=" + custNicknm);
		}
		if(super.isNotEmpty(custTokenId)) {
			sb.append("&custTokenId=" + custTokenId);
		}
		if(super.isNotEmpty(licplateNo)) {
			sb.append("&licplateNo=" + licplateNo);
		}
		if(super.isNotEmpty(licplateType)) {
			sb.append("&licplateType=" + licplateType);
		}
		if(super.isNotEmpty(mchntNo)) {
			sb.append("&mchntNo=" + mchntNo);
		}
		if(super.isNotEmpty(nonceStr)) {
			sb.append("&nonceStr=" + nonceStr);
		}
		if(super.isNotEmpty(phone)) {
			sb.append("&phone=" + phone);
		}
		if(super.isNotEmpty(wechatAuth)) {
			sb.append("&wechatAuth=" + wechatAuth);
		}
		String value = sb.toString();
		value = value.substring(1);
		return value;
	}

}
