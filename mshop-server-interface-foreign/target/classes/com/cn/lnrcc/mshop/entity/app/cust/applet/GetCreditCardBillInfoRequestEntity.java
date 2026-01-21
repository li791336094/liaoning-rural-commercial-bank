package com.cn.lnrcc.mshop.entity.app.cust.applet;

import java.util.HashMap;
import java.util.Map;

import com.cn.lnrcc.mshop.entity.BaseReqEntity;
/** 获取信用卡账单信息请求报文 */
public class GetCreditCardBillInfoRequestEntity extends BaseReqEntity {

	/** 随机字符串 */
	private String nonceStr = null;

	/** 商户号 */
	private String mchntNo = null;

	/** 客户唯一标识 */
	private String custTokenId = null;

	/** 签约卡号唯一标识 */
	private String cardNoTokenId = null;

	/** 安全校验标识 */
	private String secCheckIdent = null;

	/** 账单年月 */
	private String billYearMonth  = null;

	/** 网点机构 */
	private String outletsOrg = null;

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
	 * @return 账单年月
	 */
	public String getBillYearMonth () {
		return this.billYearMonth ;
	}

	/**
	 * @param 账单年月
	 */
	public void setBillYearMonth (String billYearMonth ) {
		this.billYearMonth  = billYearMonth ;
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
	 * 实例化接口
	 * @param mpParam 接收到的Map格式报文
	 */
	public static GetCreditCardBillInfoRequestEntity getGetCreditCardBillInfoRequestEntity(String appKey, Map<String, Object> mpParam) {
		GetCreditCardBillInfoRequestEntity getCreditCardBillInfoRequestEntity = new GetCreditCardBillInfoRequestEntity();
		getCreditCardBillInfoRequestEntity.setAppKey(appKey);
		getCreditCardBillInfoRequestEntity.setGetCreditCardBillInfoRequestEntityMap(mpParam);
		return getCreditCardBillInfoRequestEntity;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getGetCreditCardBillInfoRequestEntityMap() {

		Map<String, Object> getCreditCardBillInfoRequestEntityMap = new HashMap<String, Object>();
		getCreditCardBillInfoRequestEntityMap.put("header", this.getGetCreditCardBillInfoRequestEntityHeaderMap());
		getCreditCardBillInfoRequestEntityMap.put("body", this.getGetCreditCardBillInfoRequestEntityBodyMap());
		return getCreditCardBillInfoRequestEntityMap;
	}

	/**
	 * @返回报文头Map报文格式
	 */
	public Map<String, Object> getGetCreditCardBillInfoRequestEntityHeaderMap() {

		return super.getReqEntityMap();
	}

	/**
	 * @返回报文体Map报文格式
	 */
	public Map<String, Object> getGetCreditCardBillInfoRequestEntityBodyMap() {

		Map<String, Object> getCreditCardBillInfoRequestEntityBodyMap = new HashMap<String, Object>();
		if (super.isNotEmpty(this.nonceStr)) {
			// 随机字符串
			getCreditCardBillInfoRequestEntityBodyMap.put("nonceStr", this.nonceStr);
		}
		if (super.isNotEmpty(this.mchntNo)) {
			// 商户号
			getCreditCardBillInfoRequestEntityBodyMap.put("mchntNo", this.mchntNo);
		}
		if (super.isNotEmpty(this.custTokenId)) {
			// 客户唯一标识
			getCreditCardBillInfoRequestEntityBodyMap.put("custTokenId", this.custTokenId);
		}
		if (super.isNotEmpty(this.cardNoTokenId)) {
			// 签约卡号唯一标识
			getCreditCardBillInfoRequestEntityBodyMap.put("cardNoTokenId", this.cardNoTokenId);
		}
		if (super.isNotEmpty(this.secCheckIdent)) {
			// 安全校验标识
			getCreditCardBillInfoRequestEntityBodyMap.put("secCheckIdent", this.secCheckIdent);
		}
		if (super.isNotEmpty(this.billYearMonth )) {
			// 账单年月
			getCreditCardBillInfoRequestEntityBodyMap.put("billYearMonth ", this.billYearMonth );
		}
		if (super.isNotEmpty(this.outletsOrg)) {
			// 网点机构
			getCreditCardBillInfoRequestEntityBodyMap.put("outletsOrg", this.outletsOrg);
		}
		return getCreditCardBillInfoRequestEntityBodyMap;
	}

	/**
	 * @Map报文
	 */
	public void setGetCreditCardBillInfoRequestEntityMap(Map<String, Object> getCreditCardBillInfoRequestEntityMap) {

        this.setGetCreditCardBillInfoRequestEntityHeaderMap((Map<String, Object>) getCreditCardBillInfoRequestEntityMap.get("header"));
        this.setGetCreditCardBillInfoRequestEntityBodyMap((Map<String, Object>) getCreditCardBillInfoRequestEntityMap.get("body"));
	}

	/**
	 * @报文头Map报文
	 */
	public void setGetCreditCardBillInfoRequestEntityHeaderMap(Map<String, Object> getCreditCardBillInfoRequestEntityHeaderMap) {

        super.setReqEntityMap(getCreditCardBillInfoRequestEntityHeaderMap);
	}

	/**
	 * @报文体Map报文
	 */
	public void setGetCreditCardBillInfoRequestEntityBodyMap(Map<String, Object> getCreditCardBillInfoRequestEntityBodyMap) {

		// 随机字符串
		if (super.isNotEmpty(getCreditCardBillInfoRequestEntityBodyMap.get("nonceStr"))) {
			this.nonceStr = objToString(getCreditCardBillInfoRequestEntityBodyMap.get("nonceStr"));
		}

		// 商户号
		if (super.isNotEmpty(getCreditCardBillInfoRequestEntityBodyMap.get("mchntNo"))) {
			this.mchntNo = objToString(getCreditCardBillInfoRequestEntityBodyMap.get("mchntNo"));
		}

		// 客户唯一标识
		if (super.isNotEmpty(getCreditCardBillInfoRequestEntityBodyMap.get("custTokenId"))) {
			this.custTokenId = objToString(getCreditCardBillInfoRequestEntityBodyMap.get("custTokenId"));
		}

		// 签约卡号唯一标识
		if (super.isNotEmpty(getCreditCardBillInfoRequestEntityBodyMap.get("cardNoTokenId"))) {
			this.cardNoTokenId = objToString(getCreditCardBillInfoRequestEntityBodyMap.get("cardNoTokenId"));
		}

		// 安全校验标识
		if (super.isNotEmpty(getCreditCardBillInfoRequestEntityBodyMap.get("secCheckIdent"))) {
			this.secCheckIdent = objToString(getCreditCardBillInfoRequestEntityBodyMap.get("secCheckIdent"));
		}

		// 账单年月
		if (super.isNotEmpty(getCreditCardBillInfoRequestEntityBodyMap.get("billYearMonth "))) {
			this.billYearMonth  = objToString(getCreditCardBillInfoRequestEntityBodyMap.get("billYearMonth "));
		}

		// 网点机构
		if (super.isNotEmpty(getCreditCardBillInfoRequestEntityBodyMap.get("outletsOrg"))) {
			this.outletsOrg = objToString(getCreditCardBillInfoRequestEntityBodyMap.get("outletsOrg"));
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
		if (this.isEmpty(this.billYearMonth )) {
			super.setMessage("该请求参数billYearMonth 为空！");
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
		if (this.isNotEmpty(this.billYearMonth ) && this.billYearMonth .length() > 6) {
			super.setMessage("该请求参数billYearMonth :[" + this.billYearMonth  + "]超过规定最大长度（6位）！");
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
		if(super.isNotEmpty(billYearMonth )) {
			sb.append("&billYearMonth =" + billYearMonth );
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
