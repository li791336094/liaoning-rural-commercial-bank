package com.cn.lnrcc.mshop.entity.app.cust.applet;

import java.util.HashMap;
import java.util.Map;

import com.cn.lnrcc.mshop.entity.BaseReqEntity;
/** 获取添加企微客户经理二维码手机号通过Token请求报文 */
public class GetCustMngQRCodePhoneByPhoneAndIdNoSixTokenRequestEntity extends BaseReqEntity {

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
	public static GetCustMngQRCodePhoneByPhoneAndIdNoSixTokenRequestEntity getGetCustMngQRCodePhoneByPhoneAndIdNoSixTokenRequestEntity(String appKey, Map<String, Object> mpParam) {
		GetCustMngQRCodePhoneByPhoneAndIdNoSixTokenRequestEntity getCustMngQRCodePhoneByPhoneAndIdNoSixTokenRequestEntity = new GetCustMngQRCodePhoneByPhoneAndIdNoSixTokenRequestEntity();
		getCustMngQRCodePhoneByPhoneAndIdNoSixTokenRequestEntity.setAppKey(appKey);
		getCustMngQRCodePhoneByPhoneAndIdNoSixTokenRequestEntity.setGetCustMngQRCodePhoneByPhoneAndIdNoSixTokenRequestEntityMap(mpParam);
		return getCustMngQRCodePhoneByPhoneAndIdNoSixTokenRequestEntity;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getGetCustMngQRCodePhoneByPhoneAndIdNoSixTokenRequestEntityMap() {

		Map<String, Object> getCustMngQRCodePhoneByPhoneAndIdNoSixTokenRequestEntityMap = new HashMap<String, Object>();
		getCustMngQRCodePhoneByPhoneAndIdNoSixTokenRequestEntityMap.put("header", this.getGetCustMngQRCodePhoneByPhoneAndIdNoSixTokenRequestEntityHeaderMap());
		getCustMngQRCodePhoneByPhoneAndIdNoSixTokenRequestEntityMap.put("body", this.getGetCustMngQRCodePhoneByPhoneAndIdNoSixTokenRequestEntityBodyMap());
		return getCustMngQRCodePhoneByPhoneAndIdNoSixTokenRequestEntityMap;
	}

	/**
	 * @返回报文头Map报文格式
	 */
	public Map<String, Object> getGetCustMngQRCodePhoneByPhoneAndIdNoSixTokenRequestEntityHeaderMap() {

		return super.getReqEntityMap();
	}

	/**
	 * @返回报文体Map报文格式
	 */
	public Map<String, Object> getGetCustMngQRCodePhoneByPhoneAndIdNoSixTokenRequestEntityBodyMap() {

		Map<String, Object> getCustMngQRCodePhoneByPhoneAndIdNoSixTokenRequestEntityBodyMap = new HashMap<String, Object>();
		if (super.isNotEmpty(this.nonceStr)) {
			// 随机字符串
			getCustMngQRCodePhoneByPhoneAndIdNoSixTokenRequestEntityBodyMap.put("nonceStr", this.nonceStr);
		}
		if (super.isNotEmpty(this.mchntNo)) {
			// 商户号
			getCustMngQRCodePhoneByPhoneAndIdNoSixTokenRequestEntityBodyMap.put("mchntNo", this.mchntNo);
		}
		if (super.isNotEmpty(this.custTokenId)) {
			// 客户唯一标识
			getCustMngQRCodePhoneByPhoneAndIdNoSixTokenRequestEntityBodyMap.put("custTokenId", this.custTokenId);
		}
		if (super.isNotEmpty(this.tokenId)) {
			// tokenId
			getCustMngQRCodePhoneByPhoneAndIdNoSixTokenRequestEntityBodyMap.put("tokenId", this.tokenId);
		}
		return getCustMngQRCodePhoneByPhoneAndIdNoSixTokenRequestEntityBodyMap;
	}

	/**
	 * @Map报文
	 */
	public void setGetCustMngQRCodePhoneByPhoneAndIdNoSixTokenRequestEntityMap(Map<String, Object> getCustMngQRCodePhoneByPhoneAndIdNoSixTokenRequestEntityMap) {

        this.setGetCustMngQRCodePhoneByPhoneAndIdNoSixTokenRequestEntityHeaderMap((Map<String, Object>) getCustMngQRCodePhoneByPhoneAndIdNoSixTokenRequestEntityMap.get("header"));
        this.setGetCustMngQRCodePhoneByPhoneAndIdNoSixTokenRequestEntityBodyMap((Map<String, Object>) getCustMngQRCodePhoneByPhoneAndIdNoSixTokenRequestEntityMap.get("body"));
	}

	/**
	 * @报文头Map报文
	 */
	public void setGetCustMngQRCodePhoneByPhoneAndIdNoSixTokenRequestEntityHeaderMap(Map<String, Object> getCustMngQRCodePhoneByPhoneAndIdNoSixTokenRequestEntityHeaderMap) {

        super.setReqEntityMap(getCustMngQRCodePhoneByPhoneAndIdNoSixTokenRequestEntityHeaderMap);
	}

	/**
	 * @报文体Map报文
	 */
	public void setGetCustMngQRCodePhoneByPhoneAndIdNoSixTokenRequestEntityBodyMap(Map<String, Object> getCustMngQRCodePhoneByPhoneAndIdNoSixTokenRequestEntityBodyMap) {

		// 随机字符串
		if (super.isNotEmpty(getCustMngQRCodePhoneByPhoneAndIdNoSixTokenRequestEntityBodyMap.get("nonceStr"))) {
			this.nonceStr = objToString(getCustMngQRCodePhoneByPhoneAndIdNoSixTokenRequestEntityBodyMap.get("nonceStr"));
		}

		// 商户号
		if (super.isNotEmpty(getCustMngQRCodePhoneByPhoneAndIdNoSixTokenRequestEntityBodyMap.get("mchntNo"))) {
			this.mchntNo = objToString(getCustMngQRCodePhoneByPhoneAndIdNoSixTokenRequestEntityBodyMap.get("mchntNo"));
		}

		// 客户唯一标识
		if (super.isNotEmpty(getCustMngQRCodePhoneByPhoneAndIdNoSixTokenRequestEntityBodyMap.get("custTokenId"))) {
			this.custTokenId = objToString(getCustMngQRCodePhoneByPhoneAndIdNoSixTokenRequestEntityBodyMap.get("custTokenId"));
		}

		// tokenId
		if (super.isNotEmpty(getCustMngQRCodePhoneByPhoneAndIdNoSixTokenRequestEntityBodyMap.get("tokenId"))) {
			this.tokenId = objToString(getCustMngQRCodePhoneByPhoneAndIdNoSixTokenRequestEntityBodyMap.get("tokenId"));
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
