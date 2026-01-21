package com.cn.lnrcc.mshop.entity.app.cust.applet;

import java.util.HashMap;
import java.util.Map;

import com.cn.lnrcc.mshop.entity.BaseRespEntity;
/** 获取服务端随机数应答报文 */
public class GetServerRandomCountResponseEntity extends BaseRespEntity {

	/** 错误码 */
	private String errorCode = null;

	/** 错误信息 */
	private String errorMsg = null;

	/** 随机字符串 */
	private String nonceStr = null;

	/** 唯一标识 */
	private String tokenId = null;

	/** 随机因子 */
	private String randomFactor = null;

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
	 * @return 唯一标识
	 */
	public String getTokenId() {
		return this.tokenId;
	}

	/**
	 * @param 唯一标识
	 */
	public void setTokenId(String tokenId) {
		this.tokenId = tokenId;
	}

	/**
	 * @return 随机因子
	 */
	public String getRandomFactor() {
		return this.randomFactor;
	}

	/**
	 * @param 随机因子
	 */
	public void setRandomFactor(String randomFactor) {
		this.randomFactor = randomFactor;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getGetServerRandomCountResponseEntityMap() {

		Map<String, Object> getServerRandomCountResponseEntityMap = new HashMap<String, Object>();
		getServerRandomCountResponseEntityMap.put("header", this.getGetServerRandomCountResponseEntityHeaderMap());
		getServerRandomCountResponseEntityMap.put("body", this.getGetServerRandomCountResponseEntityBodyMap());
		return getServerRandomCountResponseEntityMap;
	}

	/**
	 * @返回报文头Map报文格式
	 */
	public Map<String, Object> getGetServerRandomCountResponseEntityHeaderMap() {

		return super.getRespEntityMap();
	}

	/**
	 * @返回报文体Map报文格式
	 */
	public Map<String, Object> getGetServerRandomCountResponseEntityBodyMap() {

		Map<String, Object> getServerRandomCountResponseEntityBodyMap = new HashMap<String, Object>();
		if (super.isNotEmpty(this.errorCode)) {
			// 错误码
			getServerRandomCountResponseEntityBodyMap.put("errorCode", this.errorCode);
		}
		if (super.isNotEmpty(this.errorMsg)) {
			// 错误信息
			getServerRandomCountResponseEntityBodyMap.put("errorMsg", this.errorMsg);
		}
		if (super.isNotEmpty(this.nonceStr)) {
			// 随机字符串
			getServerRandomCountResponseEntityBodyMap.put("nonceStr", this.nonceStr);
		}
		if (super.isNotEmpty(this.tokenId)) {
			// 唯一标识
			getServerRandomCountResponseEntityBodyMap.put("tokenId", this.tokenId);
		}
		if (super.isNotEmpty(this.randomFactor)) {
			// 随机因子
			getServerRandomCountResponseEntityBodyMap.put("randomFactor", this.randomFactor);
		}
		return getServerRandomCountResponseEntityBodyMap;
	}

	/**
	 * @Map报文
	 */
	public void setGetServerRandomCountResponseEntityMap(Map<String, Object> getServerRandomCountResponseEntityMap) {

        this.setGetServerRandomCountResponseEntityHeaderMap((Map<String, Object>) getServerRandomCountResponseEntityMap.get("header"));
        this.setGetServerRandomCountResponseEntityBodyMap((Map<String, Object>) getServerRandomCountResponseEntityMap.get("body"));
	}

	/**
	 * @报文头Map报文
	 */
	public void setGetServerRandomCountResponseEntityHeaderMap(Map<String, Object> getServerRandomCountResponseEntityHeaderMap) {

        super.setRespEntityMap(getServerRandomCountResponseEntityHeaderMap);
	}

	/**
	 * @报文体Map报文
	 */
	public void setGetServerRandomCountResponseEntityBodyMap(Map<String, Object> getServerRandomCountResponseEntityBodyMap) {

		// 错误码
		if (super.isNotEmpty(getServerRandomCountResponseEntityBodyMap.get("errorCode"))) {
			this.errorCode = objToString(getServerRandomCountResponseEntityBodyMap.get("errorCode"));
		}

		// 错误信息
		if (super.isNotEmpty(getServerRandomCountResponseEntityBodyMap.get("errorMsg"))) {
			this.errorMsg = objToString(getServerRandomCountResponseEntityBodyMap.get("errorMsg"));
		}

		// 随机字符串
		if (super.isNotEmpty(getServerRandomCountResponseEntityBodyMap.get("nonceStr"))) {
			this.nonceStr = objToString(getServerRandomCountResponseEntityBodyMap.get("nonceStr"));
		}

		// 唯一标识
		if (super.isNotEmpty(getServerRandomCountResponseEntityBodyMap.get("tokenId"))) {
			this.tokenId = objToString(getServerRandomCountResponseEntityBodyMap.get("tokenId"));
		}

		// 随机因子
		if (super.isNotEmpty(getServerRandomCountResponseEntityBodyMap.get("randomFactor"))) {
			this.randomFactor = objToString(getServerRandomCountResponseEntityBodyMap.get("randomFactor"));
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
		if (this.isEmpty(this.tokenId)) {
			super.setMessage("该请求参数tokenId为空！");
			return false;
		}
		if (this.isEmpty(this.randomFactor)) {
			super.setMessage("该请求参数randomFactor为空！");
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
		if(super.isNotEmpty(randomFactor)) {
			sb.append("&randomFactor=" + randomFactor);
		}
		if(super.isNotEmpty(tokenId)) {
			sb.append("&tokenId=" + tokenId);
		}
		String value = sb.toString();
		value = value.substring(1);
		return value;
	}

}
