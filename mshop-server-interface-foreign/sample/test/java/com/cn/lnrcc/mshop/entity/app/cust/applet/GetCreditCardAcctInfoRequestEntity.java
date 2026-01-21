package com.cn.lnrcc.mshop.entity.app.cust.applet;

import java.util.HashMap;
import java.util.Map;

import com.cn.lnrcc.mshop.entity.BaseReqEntity;
/** 获取信用卡账户信息请求报文 */
public class GetCreditCardAcctInfoRequestEntity extends BaseReqEntity {

	/** 随机字符串 */
	private String nonceStr = null;

	/** 商户号 */
	private String mchntNo = null;

	/** 客户唯一标识 */
	private String custTokenId = null;

	/** 网点机构 */
	private String outletsOrg = null;

	/** 签约卡号唯一标识 */
	private String cardNoTokenId = null;

	/** 安全校验标识 */
	private String secCheckIdent = null;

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
	 * @return 网点机构
	 */
	public String getOutletsOrg() {
		return this.outletsOrg;
	}

	/**
	 * @param 网点机构
	 */
	public void setOutletsOrg(String outletsOrg) {
		this.outletsOrg = outletsOrg;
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
	 * @return 安全校验标识
	 */
	public String getSecCheckIdent() {
		return this.secCheckIdent;
	}

	/**
	 * @param 安全校验标识
	 */
	public void setSecCheckIdent(String secCheckIdent) {
		this.secCheckIdent = secCheckIdent;
	}

	/**
	 * 实例化接口
	 * @param mpParam 接收到的Map格式报文
	 */
	public static GetCreditCardAcctInfoRequestEntity getGetCreditCardAcctInfoRequestEntity(String appKey, Map<String, Object> mpParam) {
		GetCreditCardAcctInfoRequestEntity getCreditCardAcctInfoRequestEntity = new GetCreditCardAcctInfoRequestEntity();
		getCreditCardAcctInfoRequestEntity.setAppKey(appKey);
		getCreditCardAcctInfoRequestEntity.setGetCreditCardAcctInfoRequestEntityMap(mpParam);
		return getCreditCardAcctInfoRequestEntity;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getGetCreditCardAcctInfoRequestEntityMap() {

		Map<String, Object> getCreditCardAcctInfoRequestEntityMap = new HashMap<String, Object>();
		getCreditCardAcctInfoRequestEntityMap.put("header", this.getGetCreditCardAcctInfoRequestEntityHeaderMap());
		getCreditCardAcctInfoRequestEntityMap.put("body", this.getGetCreditCardAcctInfoRequestEntityBodyMap());
		return getCreditCardAcctInfoRequestEntityMap;
	}

	/**
	 * @返回报文头Map报文格式
	 */
	public Map<String, Object> getGetCreditCardAcctInfoRequestEntityHeaderMap() {

		return super.getReqEntityMap();
	}

	/**
	 * @返回报文体Map报文格式
	 */
	public Map<String, Object> getGetCreditCardAcctInfoRequestEntityBodyMap() {

		Map<String, Object> getCreditCardAcctInfoRequestEntityBodyMap = new HashMap<String, Object>();
		if (super.isNotEmpty(this.nonceStr)) {
			// 随机字符串
			getCreditCardAcctInfoRequestEntityBodyMap.put("nonceStr", this.nonceStr);
		}
		if (super.isNotEmpty(this.mchntNo)) {
			// 商户号
			getCreditCardAcctInfoRequestEntityBodyMap.put("mchntNo", this.mchntNo);
		}
		if (super.isNotEmpty(this.custTokenId)) {
			// 客户唯一标识
			getCreditCardAcctInfoRequestEntityBodyMap.put("custTokenId", this.custTokenId);
		}
		if (super.isNotEmpty(this.outletsOrg)) {
			// 网点机构
			getCreditCardAcctInfoRequestEntityBodyMap.put("outletsOrg", this.outletsOrg);
		}
		if (super.isNotEmpty(this.cardNoTokenId)) {
			// 签约卡号唯一标识
			getCreditCardAcctInfoRequestEntityBodyMap.put("cardNoTokenId", this.cardNoTokenId);
		}
		if (super.isNotEmpty(this.secCheckIdent)) {
			// 安全校验标识
			getCreditCardAcctInfoRequestEntityBodyMap.put("secCheckIdent", this.secCheckIdent);
		}
		return getCreditCardAcctInfoRequestEntityBodyMap;
	}

	/**
	 * @Map报文
	 */
	public void setGetCreditCardAcctInfoRequestEntityMap(Map<String, Object> getCreditCardAcctInfoRequestEntityMap) {

        this.setGetCreditCardAcctInfoRequestEntityHeaderMap((Map<String, Object>) getCreditCardAcctInfoRequestEntityMap.get("header"));
        this.setGetCreditCardAcctInfoRequestEntityBodyMap((Map<String, Object>) getCreditCardAcctInfoRequestEntityMap.get("body"));
	}

	/**
	 * @报文头Map报文
	 */
	public void setGetCreditCardAcctInfoRequestEntityHeaderMap(Map<String, Object> getCreditCardAcctInfoRequestEntityHeaderMap) {

        super.setReqEntityMap(getCreditCardAcctInfoRequestEntityHeaderMap);
	}

	/**
	 * @报文体Map报文
	 */
	public void setGetCreditCardAcctInfoRequestEntityBodyMap(Map<String, Object> getCreditCardAcctInfoRequestEntityBodyMap) {

		// 随机字符串
		if (super.isNotEmpty(getCreditCardAcctInfoRequestEntityBodyMap.get("nonceStr"))) {
			this.nonceStr = objToString(getCreditCardAcctInfoRequestEntityBodyMap.get("nonceStr"));
		}

		// 商户号
		if (super.isNotEmpty(getCreditCardAcctInfoRequestEntityBodyMap.get("mchntNo"))) {
			this.mchntNo = objToString(getCreditCardAcctInfoRequestEntityBodyMap.get("mchntNo"));
		}

		// 客户唯一标识
		if (super.isNotEmpty(getCreditCardAcctInfoRequestEntityBodyMap.get("custTokenId"))) {
			this.custTokenId = objToString(getCreditCardAcctInfoRequestEntityBodyMap.get("custTokenId"));
		}

		// 网点机构
		if (super.isNotEmpty(getCreditCardAcctInfoRequestEntityBodyMap.get("outletsOrg"))) {
			this.outletsOrg = objToString(getCreditCardAcctInfoRequestEntityBodyMap.get("outletsOrg"));
		}

		// 签约卡号唯一标识
		if (super.isNotEmpty(getCreditCardAcctInfoRequestEntityBodyMap.get("cardNoTokenId"))) {
			this.cardNoTokenId = objToString(getCreditCardAcctInfoRequestEntityBodyMap.get("cardNoTokenId"));
		}

		// 安全校验标识
		if (super.isNotEmpty(getCreditCardAcctInfoRequestEntityBodyMap.get("secCheckIdent"))) {
			this.secCheckIdent = objToString(getCreditCardAcctInfoRequestEntityBodyMap.get("secCheckIdent"));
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
		if (this.isEmpty(this.secCheckIdent)) {
			super.setMessage("该请求参数secCheckIdent为空！");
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
		if (this.isNotEmpty(this.outletsOrg) && this.outletsOrg.length() > 15) {
			super.setMessage("该请求参数outletsOrg:[" + this.outletsOrg + "]超过规定最大长度（15位）！");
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
		if(super.isNotEmpty(outletsOrg)) {
			sb.append("&outletsOrg=" + outletsOrg);
		}
		if(super.isNotEmpty(secCheckIdent)) {
			sb.append("&secCheckIdent=" + secCheckIdent);
		}
		String value = sb.toString();
		value = value.substring(1);
		return value;
	}

}
