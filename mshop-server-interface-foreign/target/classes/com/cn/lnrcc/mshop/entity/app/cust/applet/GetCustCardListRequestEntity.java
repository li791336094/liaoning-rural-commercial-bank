package com.cn.lnrcc.mshop.entity.app.cust.applet;

import java.util.HashMap;
import java.util.Map;

import com.cn.lnrcc.mshop.entity.BaseReqEntity;
/** 获取客户卡列表请求报文 */
public class GetCustCardListRequestEntity extends BaseReqEntity {

	/** 随机字符串 */
	private String nonceStr = null;

	/** 商户号 */
	private String mchntNo = null;

	/** 客户唯一标识 */
	private String custTokenId = null;

	/** 卡类型 */
	private String cardType = null;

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
	 * @return 卡类型
	 */
	public String getCardType() {
		return this.cardType;
	}

	/**
	 * @param 卡类型
	 */
	public void setCardType(String cardType) {
		this.cardType = cardType;
	}

	/**
	 * 实例化接口
	 * @param mpParam 接收到的Map格式报文
	 */
	public static GetCustCardListRequestEntity getGetCustCardListRequestEntity(String appKey, Map<String, Object> mpParam) {
		GetCustCardListRequestEntity getCustCardListRequestEntity = new GetCustCardListRequestEntity();
		getCustCardListRequestEntity.setAppKey(appKey);
		getCustCardListRequestEntity.setGetCustCardListRequestEntityMap(mpParam);
		return getCustCardListRequestEntity;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getGetCustCardListRequestEntityMap() {

		Map<String, Object> getCustCardListRequestEntityMap = new HashMap<String, Object>();
		getCustCardListRequestEntityMap.put("header", this.getGetCustCardListRequestEntityHeaderMap());
		getCustCardListRequestEntityMap.put("body", this.getGetCustCardListRequestEntityBodyMap());
		return getCustCardListRequestEntityMap;
	}

	/**
	 * @返回报文头Map报文格式
	 */
	public Map<String, Object> getGetCustCardListRequestEntityHeaderMap() {

		return super.getReqEntityMap();
	}

	/**
	 * @返回报文体Map报文格式
	 */
	public Map<String, Object> getGetCustCardListRequestEntityBodyMap() {

		Map<String, Object> getCustCardListRequestEntityBodyMap = new HashMap<String, Object>();
		if (super.isNotEmpty(this.nonceStr)) {
			// 随机字符串
			getCustCardListRequestEntityBodyMap.put("nonceStr", this.nonceStr);
		}
		if (super.isNotEmpty(this.mchntNo)) {
			// 商户号
			getCustCardListRequestEntityBodyMap.put("mchntNo", this.mchntNo);
		}
		if (super.isNotEmpty(this.custTokenId)) {
			// 客户唯一标识
			getCustCardListRequestEntityBodyMap.put("custTokenId", this.custTokenId);
		}
		if (super.isNotEmpty(this.cardType)) {
			// 卡类型
			getCustCardListRequestEntityBodyMap.put("cardType", this.cardType);
		}
		return getCustCardListRequestEntityBodyMap;
	}

	/**
	 * @Map报文
	 */
	public void setGetCustCardListRequestEntityMap(Map<String, Object> getCustCardListRequestEntityMap) {

        this.setGetCustCardListRequestEntityHeaderMap((Map<String, Object>) getCustCardListRequestEntityMap.get("header"));
        this.setGetCustCardListRequestEntityBodyMap((Map<String, Object>) getCustCardListRequestEntityMap.get("body"));
	}

	/**
	 * @报文头Map报文
	 */
	public void setGetCustCardListRequestEntityHeaderMap(Map<String, Object> getCustCardListRequestEntityHeaderMap) {

        super.setReqEntityMap(getCustCardListRequestEntityHeaderMap);
	}

	/**
	 * @报文体Map报文
	 */
	public void setGetCustCardListRequestEntityBodyMap(Map<String, Object> getCustCardListRequestEntityBodyMap) {

		// 随机字符串
		if (super.isNotEmpty(getCustCardListRequestEntityBodyMap.get("nonceStr"))) {
			this.nonceStr = objToString(getCustCardListRequestEntityBodyMap.get("nonceStr"));
		}

		// 商户号
		if (super.isNotEmpty(getCustCardListRequestEntityBodyMap.get("mchntNo"))) {
			this.mchntNo = objToString(getCustCardListRequestEntityBodyMap.get("mchntNo"));
		}

		// 客户唯一标识
		if (super.isNotEmpty(getCustCardListRequestEntityBodyMap.get("custTokenId"))) {
			this.custTokenId = objToString(getCustCardListRequestEntityBodyMap.get("custTokenId"));
		}

		// 卡类型
		if (super.isNotEmpty(getCustCardListRequestEntityBodyMap.get("cardType"))) {
			this.cardType = objToString(getCustCardListRequestEntityBodyMap.get("cardType"));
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
		if (this.isNotEmpty(this.cardType) && this.cardType.length() > 2) {
			super.setMessage("该请求参数cardType:[" + this.cardType + "]超过规定最大长度（2位）！");
			return false;
		}
		return true;
	}

	public String toString() {
		StringBuilder sb = new StringBuilder();
		if(super.isNotEmpty(cardType)) {
			sb.append("&cardType=" + cardType);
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
