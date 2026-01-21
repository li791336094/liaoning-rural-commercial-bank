package com.cn.lnrcc.mshop.entity.app.cust.applet;

import java.util.HashMap;
import java.util.Map;

import com.cn.lnrcc.mshop.entity.BaseReqEntity;
/** 挂失持卡人信用卡请求报文 */
public class RtloCardhdCreditCardRequestEntity extends BaseReqEntity {

	/** 随机字符串 */
	private String nonceStr = null;

	/** 商户号 */
	private String mchntNo = null;

	/** 客户唯一标识 */
	private String custTokenId = null;

	/** 权限TokenId */
	private String authTokenId = null;

	/** 卡号TokenId */
	private String cardNoTokenId = null;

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
	 * @return 权限TokenId
	 */
	public String getAuthTokenId() {
		return this.authTokenId;
	}

	/**
	 * @param 权限TokenId
	 */
	public void setAuthTokenId(String authTokenId) {
		this.authTokenId = authTokenId;
	}

	/**
	 * @return 卡号TokenId
	 */
	public String getCardNoTokenId() {
		return this.cardNoTokenId;
	}

	/**
	 * @param 卡号TokenId
	 */
	public void setCardNoTokenId(String cardNoTokenId) {
		this.cardNoTokenId = cardNoTokenId;
	}

	/**
	 * 实例化接口
	 * @param mpParam 接收到的Map格式报文
	 */
	public static RtloCardhdCreditCardRequestEntity getRtloCardhdCreditCardRequestEntity(String appKey, Map<String, Object> mpParam) {
		RtloCardhdCreditCardRequestEntity rtloCardhdCreditCardRequestEntity = new RtloCardhdCreditCardRequestEntity();
		rtloCardhdCreditCardRequestEntity.setAppKey(appKey);
		rtloCardhdCreditCardRequestEntity.setRtloCardhdCreditCardRequestEntityMap(mpParam);
		return rtloCardhdCreditCardRequestEntity;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getRtloCardhdCreditCardRequestEntityMap() {

		Map<String, Object> rtloCardhdCreditCardRequestEntityMap = new HashMap<String, Object>();
		rtloCardhdCreditCardRequestEntityMap.put("header", this.getRtloCardhdCreditCardRequestEntityHeaderMap());
		rtloCardhdCreditCardRequestEntityMap.put("body", this.getRtloCardhdCreditCardRequestEntityBodyMap());
		return rtloCardhdCreditCardRequestEntityMap;
	}

	/**
	 * @返回报文头Map报文格式
	 */
	public Map<String, Object> getRtloCardhdCreditCardRequestEntityHeaderMap() {

		return super.getReqEntityMap();
	}

	/**
	 * @返回报文体Map报文格式
	 */
	public Map<String, Object> getRtloCardhdCreditCardRequestEntityBodyMap() {

		Map<String, Object> rtloCardhdCreditCardRequestEntityBodyMap = new HashMap<String, Object>();
		if (super.isNotEmpty(this.nonceStr)) {
			// 随机字符串
			rtloCardhdCreditCardRequestEntityBodyMap.put("nonceStr", this.nonceStr);
		}
		if (super.isNotEmpty(this.mchntNo)) {
			// 商户号
			rtloCardhdCreditCardRequestEntityBodyMap.put("mchntNo", this.mchntNo);
		}
		if (super.isNotEmpty(this.custTokenId)) {
			// 客户唯一标识
			rtloCardhdCreditCardRequestEntityBodyMap.put("custTokenId", this.custTokenId);
		}
		if (super.isNotEmpty(this.authTokenId)) {
			// 权限TokenId
			rtloCardhdCreditCardRequestEntityBodyMap.put("authTokenId", this.authTokenId);
		}
		if (super.isNotEmpty(this.cardNoTokenId)) {
			// 卡号TokenId
			rtloCardhdCreditCardRequestEntityBodyMap.put("cardNoTokenId", this.cardNoTokenId);
		}
		return rtloCardhdCreditCardRequestEntityBodyMap;
	}

	/**
	 * @Map报文
	 */
	public void setRtloCardhdCreditCardRequestEntityMap(Map<String, Object> rtloCardhdCreditCardRequestEntityMap) {

        this.setRtloCardhdCreditCardRequestEntityHeaderMap((Map<String, Object>) rtloCardhdCreditCardRequestEntityMap.get("header"));
        this.setRtloCardhdCreditCardRequestEntityBodyMap((Map<String, Object>) rtloCardhdCreditCardRequestEntityMap.get("body"));
	}

	/**
	 * @报文头Map报文
	 */
	public void setRtloCardhdCreditCardRequestEntityHeaderMap(Map<String, Object> rtloCardhdCreditCardRequestEntityHeaderMap) {

        super.setReqEntityMap(rtloCardhdCreditCardRequestEntityHeaderMap);
	}

	/**
	 * @报文体Map报文
	 */
	public void setRtloCardhdCreditCardRequestEntityBodyMap(Map<String, Object> rtloCardhdCreditCardRequestEntityBodyMap) {

		// 随机字符串
		if (super.isNotEmpty(rtloCardhdCreditCardRequestEntityBodyMap.get("nonceStr"))) {
			this.nonceStr = objToString(rtloCardhdCreditCardRequestEntityBodyMap.get("nonceStr"));
		}

		// 商户号
		if (super.isNotEmpty(rtloCardhdCreditCardRequestEntityBodyMap.get("mchntNo"))) {
			this.mchntNo = objToString(rtloCardhdCreditCardRequestEntityBodyMap.get("mchntNo"));
		}

		// 客户唯一标识
		if (super.isNotEmpty(rtloCardhdCreditCardRequestEntityBodyMap.get("custTokenId"))) {
			this.custTokenId = objToString(rtloCardhdCreditCardRequestEntityBodyMap.get("custTokenId"));
		}

		// 权限TokenId
		if (super.isNotEmpty(rtloCardhdCreditCardRequestEntityBodyMap.get("authTokenId"))) {
			this.authTokenId = objToString(rtloCardhdCreditCardRequestEntityBodyMap.get("authTokenId"));
		}

		// 卡号TokenId
		if (super.isNotEmpty(rtloCardhdCreditCardRequestEntityBodyMap.get("cardNoTokenId"))) {
			this.cardNoTokenId = objToString(rtloCardhdCreditCardRequestEntityBodyMap.get("cardNoTokenId"));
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
		if (this.isEmpty(this.authTokenId)) {
			super.setMessage("该请求参数authTokenId为空！");
			return false;
		}
		if (this.isEmpty(this.cardNoTokenId)) {
			super.setMessage("该请求参数cardNoTokenId为空！");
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
		return true;
	}

	public String toString() {
		StringBuilder sb = new StringBuilder();
		if(super.isNotEmpty(authTokenId)) {
			sb.append("&authTokenId=" + authTokenId);
		}
		if(super.isNotEmpty(cardNoTokenId)) {
			sb.append("&cardNoTokenId=" + cardNoTokenId);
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
		String value = sb.toString();
		value = value.substring(1);
		return value;
	}

}
