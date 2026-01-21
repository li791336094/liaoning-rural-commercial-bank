package com.cn.lnrcc.mshop.entity.app.cust.applet;

import java.util.HashMap;
import java.util.Map;

import com.cn.lnrcc.mshop.entity.BaseReqEntity;
/** Token是否过期(扫码加微和多平台绑卡等场景复用)请求报文 */
public class TokenIsExpireRequestEntity extends BaseReqEntity {

	/** 随机字符串 */
	private String nonceStr = null;

	/** 商户号 */
	private String mchntNo = null;

	/** 客户唯一标识 */
	private String custTokenId = null;

	/** tokenId */
	private String tokenId = null;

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
	 * @return tokenId
	 */
	public String getTokenId() {
		return this.tokenId;
	}

	/**
	 * @param tokenId
	 */
	public void setTokenId(String tokenId) {
		this.tokenId = tokenId;
	}

	/**
	 * 实例化接口
	 * @param mpParam 接收到的Map格式报文
	 */
	public static TokenIsExpireRequestEntity getTokenIsExpireRequestEntity(String appKey, Map<String, Object> mpParam) {
		TokenIsExpireRequestEntity tokenIsExpireRequestEntity = new TokenIsExpireRequestEntity();
		tokenIsExpireRequestEntity.setAppKey(appKey);
		tokenIsExpireRequestEntity.setTokenIsExpireRequestEntityMap(mpParam);
		return tokenIsExpireRequestEntity;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getTokenIsExpireRequestEntityMap() {

		Map<String, Object> tokenIsExpireRequestEntityMap = new HashMap<String, Object>();
		tokenIsExpireRequestEntityMap.put("header", this.getTokenIsExpireRequestEntityHeaderMap());
		tokenIsExpireRequestEntityMap.put("body", this.getTokenIsExpireRequestEntityBodyMap());
		return tokenIsExpireRequestEntityMap;
	}

	/**
	 * @返回报文头Map报文格式
	 */
	public Map<String, Object> getTokenIsExpireRequestEntityHeaderMap() {

		return super.getReqEntityMap();
	}

	/**
	 * @返回报文体Map报文格式
	 */
	public Map<String, Object> getTokenIsExpireRequestEntityBodyMap() {

		Map<String, Object> tokenIsExpireRequestEntityBodyMap = new HashMap<String, Object>();
		if (super.isNotEmpty(this.nonceStr)) {
			// 随机字符串
			tokenIsExpireRequestEntityBodyMap.put("nonceStr", this.nonceStr);
		}
		if (super.isNotEmpty(this.mchntNo)) {
			// 商户号
			tokenIsExpireRequestEntityBodyMap.put("mchntNo", this.mchntNo);
		}
		if (super.isNotEmpty(this.custTokenId)) {
			// 客户唯一标识
			tokenIsExpireRequestEntityBodyMap.put("custTokenId", this.custTokenId);
		}
		if (super.isNotEmpty(this.tokenId)) {
			// tokenId
			tokenIsExpireRequestEntityBodyMap.put("tokenId", this.tokenId);
		}
		return tokenIsExpireRequestEntityBodyMap;
	}

	/**
	 * @Map报文
	 */
	public void setTokenIsExpireRequestEntityMap(Map<String, Object> tokenIsExpireRequestEntityMap) {

        this.setTokenIsExpireRequestEntityHeaderMap((Map<String, Object>) tokenIsExpireRequestEntityMap.get("header"));
        this.setTokenIsExpireRequestEntityBodyMap((Map<String, Object>) tokenIsExpireRequestEntityMap.get("body"));
	}

	/**
	 * @报文头Map报文
	 */
	public void setTokenIsExpireRequestEntityHeaderMap(Map<String, Object> tokenIsExpireRequestEntityHeaderMap) {

        super.setReqEntityMap(tokenIsExpireRequestEntityHeaderMap);
	}

	/**
	 * @报文体Map报文
	 */
	public void setTokenIsExpireRequestEntityBodyMap(Map<String, Object> tokenIsExpireRequestEntityBodyMap) {

		// 随机字符串
		if (super.isNotEmpty(tokenIsExpireRequestEntityBodyMap.get("nonceStr"))) {
			this.nonceStr = objToString(tokenIsExpireRequestEntityBodyMap.get("nonceStr"));
		}

		// 商户号
		if (super.isNotEmpty(tokenIsExpireRequestEntityBodyMap.get("mchntNo"))) {
			this.mchntNo = objToString(tokenIsExpireRequestEntityBodyMap.get("mchntNo"));
		}

		// 客户唯一标识
		if (super.isNotEmpty(tokenIsExpireRequestEntityBodyMap.get("custTokenId"))) {
			this.custTokenId = objToString(tokenIsExpireRequestEntityBodyMap.get("custTokenId"));
		}

		// tokenId
		if (super.isNotEmpty(tokenIsExpireRequestEntityBodyMap.get("tokenId"))) {
			this.tokenId = objToString(tokenIsExpireRequestEntityBodyMap.get("tokenId"));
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
		if (this.isEmpty(this.tokenId)) {
			super.setMessage("该请求参数tokenId为空！");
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
		if (this.isNotEmpty(this.tokenId) && this.tokenId.length() > 50) {
			super.setMessage("该请求参数tokenId:[" + this.tokenId + "]超过规定最大长度（50位）！");
			return false;
		}
		return true;
	}

	public String toString() {
		StringBuilder sb = new StringBuilder();
		if(super.isNotEmpty(custTokenId)) {
			sb.append("&custTokenId=" + custTokenId);
		}
		if(super.isNotEmpty(mchntNo)) {
			sb.append("&mchntNo=" + mchntNo);
		}
		if(super.isNotEmpty(nonceStr)) {
			sb.append("&nonceStr=" + nonceStr);
		}
		if(super.isNotEmpty(tokenId)) {
			sb.append("&tokenId=" + tokenId);
		}
		String value = sb.toString();
		value = value.substring(1);
		return value;
	}

}
