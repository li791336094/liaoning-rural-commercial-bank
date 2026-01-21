package com.cn.lnrcc.mshop.entity.app.cust.applet;

import java.util.HashMap;
import java.util.Map;

import com.cn.lnrcc.mshop.entity.BaseReqEntity;
/** 获取持卡人信用卡列表请求报文 */
public class GetCardhdCreditCardListRequestEntity extends BaseReqEntity {

	/** 随机字符串 */
	private String nonceStr = null;

	/** 商户号 */
	private String mchntNo = null;

	/** 客户唯一标识 */
	private String custTokenId = null;

	/** 权限TokenId */
	private String authTokenId = null;

	/** 翻页标志 */
	private String pagingMark  = null;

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
	 * @return 翻页标志
	 */
	public String getPagingMark () {
		return this.pagingMark ;
	}

	/**
	 * @param 翻页标志
	 */
	public void setPagingMark (String pagingMark ) {
		this.pagingMark  = pagingMark ;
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
	public static GetCardhdCreditCardListRequestEntity getGetCardhdCreditCardListRequestEntity(String appKey, Map<String, Object> mpParam) {
		GetCardhdCreditCardListRequestEntity getCardhdCreditCardListRequestEntity = new GetCardhdCreditCardListRequestEntity();
		getCardhdCreditCardListRequestEntity.setAppKey(appKey);
		getCardhdCreditCardListRequestEntity.setGetCardhdCreditCardListRequestEntityMap(mpParam);
		return getCardhdCreditCardListRequestEntity;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getGetCardhdCreditCardListRequestEntityMap() {

		Map<String, Object> getCardhdCreditCardListRequestEntityMap = new HashMap<String, Object>();
		getCardhdCreditCardListRequestEntityMap.put("header", this.getGetCardhdCreditCardListRequestEntityHeaderMap());
		getCardhdCreditCardListRequestEntityMap.put("body", this.getGetCardhdCreditCardListRequestEntityBodyMap());
		return getCardhdCreditCardListRequestEntityMap;
	}

	/**
	 * @返回报文头Map报文格式
	 */
	public Map<String, Object> getGetCardhdCreditCardListRequestEntityHeaderMap() {

		return super.getReqEntityMap();
	}

	/**
	 * @返回报文体Map报文格式
	 */
	public Map<String, Object> getGetCardhdCreditCardListRequestEntityBodyMap() {

		Map<String, Object> getCardhdCreditCardListRequestEntityBodyMap = new HashMap<String, Object>();
		if (super.isNotEmpty(this.nonceStr)) {
			// 随机字符串
			getCardhdCreditCardListRequestEntityBodyMap.put("nonceStr", this.nonceStr);
		}
		if (super.isNotEmpty(this.mchntNo)) {
			// 商户号
			getCardhdCreditCardListRequestEntityBodyMap.put("mchntNo", this.mchntNo);
		}
		if (super.isNotEmpty(this.custTokenId)) {
			// 客户唯一标识
			getCardhdCreditCardListRequestEntityBodyMap.put("custTokenId", this.custTokenId);
		}
		if (super.isNotEmpty(this.authTokenId)) {
			// 权限TokenId
			getCardhdCreditCardListRequestEntityBodyMap.put("authTokenId", this.authTokenId);
		}
		if (super.isNotEmpty(this.pagingMark )) {
			// 翻页标志
			getCardhdCreditCardListRequestEntityBodyMap.put("pagingMark ", this.pagingMark );
		}
		if (super.isNotEmpty(this.cardNoTokenId)) {
			// 卡号TokenId
			getCardhdCreditCardListRequestEntityBodyMap.put("cardNoTokenId", this.cardNoTokenId);
		}
		return getCardhdCreditCardListRequestEntityBodyMap;
	}

	/**
	 * @Map报文
	 */
	public void setGetCardhdCreditCardListRequestEntityMap(Map<String, Object> getCardhdCreditCardListRequestEntityMap) {

        this.setGetCardhdCreditCardListRequestEntityHeaderMap((Map<String, Object>) getCardhdCreditCardListRequestEntityMap.get("header"));
        this.setGetCardhdCreditCardListRequestEntityBodyMap((Map<String, Object>) getCardhdCreditCardListRequestEntityMap.get("body"));
	}

	/**
	 * @报文头Map报文
	 */
	public void setGetCardhdCreditCardListRequestEntityHeaderMap(Map<String, Object> getCardhdCreditCardListRequestEntityHeaderMap) {

        super.setReqEntityMap(getCardhdCreditCardListRequestEntityHeaderMap);
	}

	/**
	 * @报文体Map报文
	 */
	public void setGetCardhdCreditCardListRequestEntityBodyMap(Map<String, Object> getCardhdCreditCardListRequestEntityBodyMap) {

		// 随机字符串
		if (super.isNotEmpty(getCardhdCreditCardListRequestEntityBodyMap.get("nonceStr"))) {
			this.nonceStr = objToString(getCardhdCreditCardListRequestEntityBodyMap.get("nonceStr"));
		}

		// 商户号
		if (super.isNotEmpty(getCardhdCreditCardListRequestEntityBodyMap.get("mchntNo"))) {
			this.mchntNo = objToString(getCardhdCreditCardListRequestEntityBodyMap.get("mchntNo"));
		}

		// 客户唯一标识
		if (super.isNotEmpty(getCardhdCreditCardListRequestEntityBodyMap.get("custTokenId"))) {
			this.custTokenId = objToString(getCardhdCreditCardListRequestEntityBodyMap.get("custTokenId"));
		}

		// 权限TokenId
		if (super.isNotEmpty(getCardhdCreditCardListRequestEntityBodyMap.get("authTokenId"))) {
			this.authTokenId = objToString(getCardhdCreditCardListRequestEntityBodyMap.get("authTokenId"));
		}

		// 翻页标志
		if (super.isNotEmpty(getCardhdCreditCardListRequestEntityBodyMap.get("pagingMark "))) {
			this.pagingMark  = objToString(getCardhdCreditCardListRequestEntityBodyMap.get("pagingMark "));
		}

		// 卡号TokenId
		if (super.isNotEmpty(getCardhdCreditCardListRequestEntityBodyMap.get("cardNoTokenId"))) {
			this.cardNoTokenId = objToString(getCardhdCreditCardListRequestEntityBodyMap.get("cardNoTokenId"));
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
		if (this.isNotEmpty(this.pagingMark ) && this.pagingMark .length() > 1) {
			super.setMessage("该请求参数pagingMark :[" + this.pagingMark  + "]超过规定最大长度（1位）！");
			return false;
		}
		if (this.isNotEmpty(this.cardNoTokenId) && this.cardNoTokenId.length() > 10) {
			super.setMessage("该请求参数cardNoTokenId:[" + this.cardNoTokenId + "]超过规定最大长度（10位）！");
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
		if(super.isNotEmpty(pagingMark )) {
			sb.append("&pagingMark =" + pagingMark );
		}
		String value = sb.toString();
		value = value.substring(1);
		return value;
	}

}
