package com.cn.lnrcc.mshop.entity.app.cust.applet;

import java.util.HashMap;
import java.util.Map;

import com.cn.lnrcc.mshop.entity.BaseReqEntity;
/** 获取客户卡号随机TOKEN请求报文 */
public class GetCustCardNoRandomTokenRequestEntity extends BaseReqEntity {

	/** 随机字符串 */
	private String nonceStr = null;

	/** 商户号 */
	private String mchntNo = null;

	/** 客户唯一标识 */
	private String custTokenId = null;

	/** 签约卡号唯一标识 */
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
	 * @return 签约卡号唯一标识
	 */
	public String getCardNoTokenId() {
		return this.cardNoTokenId;
	}

	/**
	 * @param 签约卡号唯一标识
	 */
	public void setCardNoTokenId(String cardNoTokenId) {
		this.cardNoTokenId = cardNoTokenId;
	}

	/**
	 * 实例化接口
	 * @param mpParam 接收到的Map格式报文
	 */
	public static GetCustCardNoRandomTokenRequestEntity getGetCustCardNoRandomTokenRequestEntity(String appKey, Map<String, Object> mpParam) {
		GetCustCardNoRandomTokenRequestEntity getCustCardNoRandomTokenRequestEntity = new GetCustCardNoRandomTokenRequestEntity();
		getCustCardNoRandomTokenRequestEntity.setAppKey(appKey);
		getCustCardNoRandomTokenRequestEntity.setGetCustCardNoRandomTokenRequestEntityMap(mpParam);
		return getCustCardNoRandomTokenRequestEntity;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getGetCustCardNoRandomTokenRequestEntityMap() {

		Map<String, Object> getCustCardNoRandomTokenRequestEntityMap = new HashMap<String, Object>();
		getCustCardNoRandomTokenRequestEntityMap.put("header", this.getGetCustCardNoRandomTokenRequestEntityHeaderMap());
		getCustCardNoRandomTokenRequestEntityMap.put("body", this.getGetCustCardNoRandomTokenRequestEntityBodyMap());
		return getCustCardNoRandomTokenRequestEntityMap;
	}

	/**
	 * @返回报文头Map报文格式
	 */
	public Map<String, Object> getGetCustCardNoRandomTokenRequestEntityHeaderMap() {

		return super.getReqEntityMap();
	}

	/**
	 * @返回报文体Map报文格式
	 */
	public Map<String, Object> getGetCustCardNoRandomTokenRequestEntityBodyMap() {

		Map<String, Object> getCustCardNoRandomTokenRequestEntityBodyMap = new HashMap<String, Object>();
		if (super.isNotEmpty(this.nonceStr)) {
			// 随机字符串
			getCustCardNoRandomTokenRequestEntityBodyMap.put("nonceStr", this.nonceStr);
		}
		if (super.isNotEmpty(this.mchntNo)) {
			// 商户号
			getCustCardNoRandomTokenRequestEntityBodyMap.put("mchntNo", this.mchntNo);
		}
		if (super.isNotEmpty(this.custTokenId)) {
			// 客户唯一标识
			getCustCardNoRandomTokenRequestEntityBodyMap.put("custTokenId", this.custTokenId);
		}
		if (super.isNotEmpty(this.cardNoTokenId)) {
			// 签约卡号唯一标识
			getCustCardNoRandomTokenRequestEntityBodyMap.put("cardNoTokenId", this.cardNoTokenId);
		}
		return getCustCardNoRandomTokenRequestEntityBodyMap;
	}

	/**
	 * @Map报文
	 */
	public void setGetCustCardNoRandomTokenRequestEntityMap(Map<String, Object> getCustCardNoRandomTokenRequestEntityMap) {

        this.setGetCustCardNoRandomTokenRequestEntityHeaderMap((Map<String, Object>) getCustCardNoRandomTokenRequestEntityMap.get("header"));
        this.setGetCustCardNoRandomTokenRequestEntityBodyMap((Map<String, Object>) getCustCardNoRandomTokenRequestEntityMap.get("body"));
	}

	/**
	 * @报文头Map报文
	 */
	public void setGetCustCardNoRandomTokenRequestEntityHeaderMap(Map<String, Object> getCustCardNoRandomTokenRequestEntityHeaderMap) {

        super.setReqEntityMap(getCustCardNoRandomTokenRequestEntityHeaderMap);
	}

	/**
	 * @报文体Map报文
	 */
	public void setGetCustCardNoRandomTokenRequestEntityBodyMap(Map<String, Object> getCustCardNoRandomTokenRequestEntityBodyMap) {

		// 随机字符串
		if (super.isNotEmpty(getCustCardNoRandomTokenRequestEntityBodyMap.get("nonceStr"))) {
			this.nonceStr = objToString(getCustCardNoRandomTokenRequestEntityBodyMap.get("nonceStr"));
		}

		// 商户号
		if (super.isNotEmpty(getCustCardNoRandomTokenRequestEntityBodyMap.get("mchntNo"))) {
			this.mchntNo = objToString(getCustCardNoRandomTokenRequestEntityBodyMap.get("mchntNo"));
		}

		// 客户唯一标识
		if (super.isNotEmpty(getCustCardNoRandomTokenRequestEntityBodyMap.get("custTokenId"))) {
			this.custTokenId = objToString(getCustCardNoRandomTokenRequestEntityBodyMap.get("custTokenId"));
		}

		// 签约卡号唯一标识
		if (super.isNotEmpty(getCustCardNoRandomTokenRequestEntityBodyMap.get("cardNoTokenId"))) {
			this.cardNoTokenId = objToString(getCustCardNoRandomTokenRequestEntityBodyMap.get("cardNoTokenId"));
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
		if (this.isNotEmpty(this.cardNoTokenId) && this.cardNoTokenId.length() > 32) {
			super.setMessage("该请求参数cardNoTokenId:[" + this.cardNoTokenId + "]超过规定最大长度（32位）！");
			return false;
		}
		return true;
	}

	public String toString() {
		StringBuilder sb = new StringBuilder();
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
