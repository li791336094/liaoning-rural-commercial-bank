package com.cn.lnrcc.mshop.entity.app.cust.applet;

import java.util.HashMap;
import java.util.Map;

import com.cn.lnrcc.mshop.entity.BaseReqEntity;
/** 获取客户账户信息请求报文 */
public class GetCustAcctInfoRequestEntity extends BaseReqEntity {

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
	 * 实例化接口
	 * @param mpParam 接收到的Map格式报文
	 */
	public static GetCustAcctInfoRequestEntity getGetCustAcctInfoRequestEntity(String appKey, Map<String, Object> mpParam) {
		GetCustAcctInfoRequestEntity getCustAcctInfoRequestEntity = new GetCustAcctInfoRequestEntity();
		getCustAcctInfoRequestEntity.setAppKey(appKey);
		getCustAcctInfoRequestEntity.setGetCustAcctInfoRequestEntityMap(mpParam);
		return getCustAcctInfoRequestEntity;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getGetCustAcctInfoRequestEntityMap() {

		Map<String, Object> getCustAcctInfoRequestEntityMap = new HashMap<String, Object>();
		getCustAcctInfoRequestEntityMap.put("header", this.getGetCustAcctInfoRequestEntityHeaderMap());
		getCustAcctInfoRequestEntityMap.put("body", this.getGetCustAcctInfoRequestEntityBodyMap());
		return getCustAcctInfoRequestEntityMap;
	}

	/**
	 * @返回报文头Map报文格式
	 */
	public Map<String, Object> getGetCustAcctInfoRequestEntityHeaderMap() {

		return super.getReqEntityMap();
	}

	/**
	 * @返回报文体Map报文格式
	 */
	public Map<String, Object> getGetCustAcctInfoRequestEntityBodyMap() {

		Map<String, Object> getCustAcctInfoRequestEntityBodyMap = new HashMap<String, Object>();
		if (super.isNotEmpty(this.nonceStr)) {
			// 随机字符串
			getCustAcctInfoRequestEntityBodyMap.put("nonceStr", this.nonceStr);
		}
		if (super.isNotEmpty(this.mchntNo)) {
			// 商户号
			getCustAcctInfoRequestEntityBodyMap.put("mchntNo", this.mchntNo);
		}
		if (super.isNotEmpty(this.custTokenId)) {
			// 客户唯一标识
			getCustAcctInfoRequestEntityBodyMap.put("custTokenId", this.custTokenId);
		}
		if (super.isNotEmpty(this.cardNoTokenId)) {
			// 签约卡号唯一标识
			getCustAcctInfoRequestEntityBodyMap.put("cardNoTokenId", this.cardNoTokenId);
		}
		if (super.isNotEmpty(this.secCheckIdent)) {
			// 安全校验标识
			getCustAcctInfoRequestEntityBodyMap.put("secCheckIdent", this.secCheckIdent);
		}
		return getCustAcctInfoRequestEntityBodyMap;
	}

	/**
	 * @Map报文
	 */
	public void setGetCustAcctInfoRequestEntityMap(Map<String, Object> getCustAcctInfoRequestEntityMap) {

        this.setGetCustAcctInfoRequestEntityHeaderMap((Map<String, Object>) getCustAcctInfoRequestEntityMap.get("header"));
        this.setGetCustAcctInfoRequestEntityBodyMap((Map<String, Object>) getCustAcctInfoRequestEntityMap.get("body"));
	}

	/**
	 * @报文头Map报文
	 */
	public void setGetCustAcctInfoRequestEntityHeaderMap(Map<String, Object> getCustAcctInfoRequestEntityHeaderMap) {

        super.setReqEntityMap(getCustAcctInfoRequestEntityHeaderMap);
	}

	/**
	 * @报文体Map报文
	 */
	public void setGetCustAcctInfoRequestEntityBodyMap(Map<String, Object> getCustAcctInfoRequestEntityBodyMap) {

		// 随机字符串
		if (super.isNotEmpty(getCustAcctInfoRequestEntityBodyMap.get("nonceStr"))) {
			this.nonceStr = objToString(getCustAcctInfoRequestEntityBodyMap.get("nonceStr"));
		}

		// 商户号
		if (super.isNotEmpty(getCustAcctInfoRequestEntityBodyMap.get("mchntNo"))) {
			this.mchntNo = objToString(getCustAcctInfoRequestEntityBodyMap.get("mchntNo"));
		}

		// 客户唯一标识
		if (super.isNotEmpty(getCustAcctInfoRequestEntityBodyMap.get("custTokenId"))) {
			this.custTokenId = objToString(getCustAcctInfoRequestEntityBodyMap.get("custTokenId"));
		}

		// 签约卡号唯一标识
		if (super.isNotEmpty(getCustAcctInfoRequestEntityBodyMap.get("cardNoTokenId"))) {
			this.cardNoTokenId = objToString(getCustAcctInfoRequestEntityBodyMap.get("cardNoTokenId"));
		}

		// 安全校验标识
		if (super.isNotEmpty(getCustAcctInfoRequestEntityBodyMap.get("secCheckIdent"))) {
			this.secCheckIdent = objToString(getCustAcctInfoRequestEntityBodyMap.get("secCheckIdent"));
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
		if(super.isNotEmpty(secCheckIdent)) {
			sb.append("&secCheckIdent=" + secCheckIdent);
		}
		String value = sb.toString();
		value = value.substring(1);
		return value;
	}

}
