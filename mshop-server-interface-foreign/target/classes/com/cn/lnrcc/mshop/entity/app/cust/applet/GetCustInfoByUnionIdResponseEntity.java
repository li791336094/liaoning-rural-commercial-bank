package com.cn.lnrcc.mshop.entity.app.cust.applet;

import java.util.HashMap;
import java.util.Map;

import com.cn.lnrcc.mshop.entity.BaseRespEntity;
/** 获取客户基本信息通过UnionId应答报文 */
public class GetCustInfoByUnionIdResponseEntity extends BaseRespEntity {

	/** 错误码 */
	private String errorCode = null;

	/** 错误信息 */
	private String errorMsg = null;

	/** 随机字符串 */
	private String nonceStr = null;

	/** tokenId */
	private String tokenId = null;

	/**
	 * @return 错误码
	 */
	public String getErrorCode() {
		return this.errorCode;
	}

	/**
	 * @param 错误码
	 */
	public void setErrorCode(String errorCode) {
		this.errorCode = errorCode;
	}

	/**
	 * @return 错误信息
	 */
	public String getErrorMsg() {
		return this.errorMsg;
	}

	/**
	 * @param 错误信息
	 */
	public void setErrorMsg(String errorMsg) {
		this.errorMsg = errorMsg;
	}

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
	 * 返回Map报文格式
	 */
	public Map<String, Object> getGetCustInfoByUnionIdResponseEntityMap() {

		Map<String, Object> getCustInfoByUnionIdResponseEntityMap = new HashMap<String, Object>();
		getCustInfoByUnionIdResponseEntityMap.put("header", this.getGetCustInfoByUnionIdResponseEntityHeaderMap());
		getCustInfoByUnionIdResponseEntityMap.put("body", this.getGetCustInfoByUnionIdResponseEntityBodyMap());
		return getCustInfoByUnionIdResponseEntityMap;
	}

	/**
	 * @返回报文头Map报文格式
	 */
	public Map<String, Object> getGetCustInfoByUnionIdResponseEntityHeaderMap() {

		return super.getRespEntityMap();
	}

	/**
	 * @返回报文体Map报文格式
	 */
	public Map<String, Object> getGetCustInfoByUnionIdResponseEntityBodyMap() {

		Map<String, Object> getCustInfoByUnionIdResponseEntityBodyMap = new HashMap<String, Object>();
		if (super.isNotEmpty(this.errorCode)) {
			// 错误码
			getCustInfoByUnionIdResponseEntityBodyMap.put("errorCode", this.errorCode);
		}
		if (super.isNotEmpty(this.errorMsg)) {
			// 错误信息
			getCustInfoByUnionIdResponseEntityBodyMap.put("errorMsg", this.errorMsg);
		}
		if (super.isNotEmpty(this.nonceStr)) {
			// 随机字符串
			getCustInfoByUnionIdResponseEntityBodyMap.put("nonceStr", this.nonceStr);
		}
		if (super.isNotEmpty(this.tokenId)) {
			// tokenId
			getCustInfoByUnionIdResponseEntityBodyMap.put("tokenId", this.tokenId);
		}
		return getCustInfoByUnionIdResponseEntityBodyMap;
	}

	/**
	 * @Map报文
	 */
	public void setGetCustInfoByUnionIdResponseEntityMap(Map<String, Object> getCustInfoByUnionIdResponseEntityMap) {

        this.setGetCustInfoByUnionIdResponseEntityHeaderMap((Map<String, Object>) getCustInfoByUnionIdResponseEntityMap.get("header"));
        this.setGetCustInfoByUnionIdResponseEntityBodyMap((Map<String, Object>) getCustInfoByUnionIdResponseEntityMap.get("body"));
	}

	/**
	 * @报文头Map报文
	 */
	public void setGetCustInfoByUnionIdResponseEntityHeaderMap(Map<String, Object> getCustInfoByUnionIdResponseEntityHeaderMap) {

        super.setRespEntityMap(getCustInfoByUnionIdResponseEntityHeaderMap);
	}

	/**
	 * @报文体Map报文
	 */
	public void setGetCustInfoByUnionIdResponseEntityBodyMap(Map<String, Object> getCustInfoByUnionIdResponseEntityBodyMap) {

		// 错误码
		if (super.isNotEmpty(getCustInfoByUnionIdResponseEntityBodyMap.get("errorCode"))) {
			this.errorCode = objToString(getCustInfoByUnionIdResponseEntityBodyMap.get("errorCode"));
		}

		// 错误信息
		if (super.isNotEmpty(getCustInfoByUnionIdResponseEntityBodyMap.get("errorMsg"))) {
			this.errorMsg = objToString(getCustInfoByUnionIdResponseEntityBodyMap.get("errorMsg"));
		}

		// 随机字符串
		if (super.isNotEmpty(getCustInfoByUnionIdResponseEntityBodyMap.get("nonceStr"))) {
			this.nonceStr = objToString(getCustInfoByUnionIdResponseEntityBodyMap.get("nonceStr"));
		}

		// tokenId
		if (super.isNotEmpty(getCustInfoByUnionIdResponseEntityBodyMap.get("tokenId"))) {
			this.tokenId = objToString(getCustInfoByUnionIdResponseEntityBodyMap.get("tokenId"));
		}

	}

	/**
	 * 对报文中非空字段校验
	 * @return true:校验必须字段正常 false:校验必须字段异常
	 */
	public boolean checkIsEmpty() {
		if (this.isEmpty(this.errorCode)) {
			super.setMessage("该请求参数errorCode为空！");
			return false;
		}
		if (this.isEmpty(this.errorMsg)) {
			super.setMessage("该请求参数errorMsg为空！");
			return false;
		}
		if (this.isEmpty(this.nonceStr)) {
			super.setMessage("该请求参数nonceStr为空！");
			return false;
		}
		return true;
	}

	/**
	 * 对报文中规定最大长度的字段校验
	 * @return true:校验规定最大长度的字段正常 false:校验规定最大长度的字段异常
	 */
	public boolean checkOverBit() {
		if (this.isNotEmpty(this.errorCode) && this.errorCode.length() > 10) {
			super.setMessage("该请求参数errorCode:[" + this.errorCode + "]超过规定最大长度（10位）！");
			return false;
		}
		if (this.isNotEmpty(this.errorMsg) && this.errorMsg.length() > 1) {
			super.setMessage("该请求参数errorMsg:[" + this.errorMsg + "]超过规定最大长度（1位）！");
			return false;
		}
		if (this.isNotEmpty(this.nonceStr) && this.nonceStr.length() > 32) {
			super.setMessage("该请求参数nonceStr:[" + this.nonceStr + "]超过规定最大长度（32位）！");
			return false;
		}
		return true;
	}

	public String toString() {
		StringBuilder sb = new StringBuilder();
		if(super.isNotEmpty(errorCode)) {
			sb.append("&errorCode=" + errorCode);
		}
		if(super.isNotEmpty(errorMsg)) {
			sb.append("&errorMsg=" + errorMsg);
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
