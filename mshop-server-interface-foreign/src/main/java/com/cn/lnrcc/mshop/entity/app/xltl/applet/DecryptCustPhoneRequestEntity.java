package com.cn.lnrcc.mshop.entity.app.xltl.applet;

import java.util.HashMap;
import java.util.Map;

import com.cn.lnrcc.mshop.entity.BaseReqEntity;
/** 解密客户手机号请求报文 */
public class DecryptCustPhoneRequestEntity extends BaseReqEntity {

	/** 随机字符串 */
	private String nonceStr = null;

	/** 客户权限码 */
	private String jsCode = null;

	/** 客户OPENID */
	private String custOpenId = null;

	/** 密文数据 */
	private String cipherData = null;

	/** 解密密钥 */
	private String decryptSecret = null;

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
	 * @return 客户权限码
	 */
	public String getJsCode() {
		return this.jsCode;
	}

	/**
	 * @param 客户权限码
	 */
	public void setJsCode(String jsCode) {
		this.jsCode = jsCode;
	}

	/**
	 * @return 客户OPENID
	 */
	public String getCustOpenId() {
		return this.custOpenId;
	}

	/**
	 * @param 客户OPENID
	 */
	public void setCustOpenId(String custOpenId) {
		this.custOpenId = custOpenId;
	}

	/**
	 * @return 密文数据
	 */
	public String getCipherData() {
		return this.cipherData;
	}

	/**
	 * @param 密文数据
	 */
	public void setCipherData(String cipherData) {
		this.cipherData = cipherData;
	}

	/**
	 * @return 解密密钥
	 */
	public String getDecryptSecret() {
		return this.decryptSecret;
	}

	/**
	 * @param 解密密钥
	 */
	public void setDecryptSecret(String decryptSecret) {
		this.decryptSecret = decryptSecret;
	}

	/**
	 * 实例化接口
	 * @param mpParam 接收到的Map格式报文
	 */
	public static DecryptCustPhoneRequestEntity getDecryptCustPhoneRequestEntity(String appKey, Map<String, Object> mpParam) {
		DecryptCustPhoneRequestEntity decryptCustPhoneRequestEntity = new DecryptCustPhoneRequestEntity();
		decryptCustPhoneRequestEntity.setAppKey(appKey);
		decryptCustPhoneRequestEntity.setDecryptCustPhoneRequestEntityMap(mpParam);
		return decryptCustPhoneRequestEntity;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getDecryptCustPhoneRequestEntityMap() {

		Map<String, Object> decryptCustPhoneRequestEntityMap = new HashMap<String, Object>();
		decryptCustPhoneRequestEntityMap.put("header", this.getDecryptCustPhoneRequestEntityHeaderMap());
		decryptCustPhoneRequestEntityMap.put("body", this.getDecryptCustPhoneRequestEntityBodyMap());
		return decryptCustPhoneRequestEntityMap;
	}

	/**
	 * @返回报文头Map报文格式
	 */
	public Map<String, Object> getDecryptCustPhoneRequestEntityHeaderMap() {

		return super.getReqEntityMap();
	}

	/**
	 * @返回报文体Map报文格式
	 */
	public Map<String, Object> getDecryptCustPhoneRequestEntityBodyMap() {

		Map<String, Object> decryptCustPhoneRequestEntityBodyMap = new HashMap<String, Object>();
		if (super.isNotEmpty(this.nonceStr)) {
			// 随机字符串
			decryptCustPhoneRequestEntityBodyMap.put("nonceStr", this.nonceStr);
		}
		if (super.isNotEmpty(this.jsCode)) {
			// 客户权限码
			decryptCustPhoneRequestEntityBodyMap.put("jsCode", this.jsCode);
		}
		if (super.isNotEmpty(this.custOpenId)) {
			// 客户OPENID
			decryptCustPhoneRequestEntityBodyMap.put("custOpenId", this.custOpenId);
		}
		if (super.isNotEmpty(this.cipherData)) {
			// 密文数据
			decryptCustPhoneRequestEntityBodyMap.put("cipherData", this.cipherData);
		}
		if (super.isNotEmpty(this.decryptSecret)) {
			// 解密密钥
			decryptCustPhoneRequestEntityBodyMap.put("decryptSecret", this.decryptSecret);
		}
		return decryptCustPhoneRequestEntityBodyMap;
	}

	/**
	 * @Map报文
	 */
	public void setDecryptCustPhoneRequestEntityMap(Map<String, Object> decryptCustPhoneRequestEntityMap) {

        this.setDecryptCustPhoneRequestEntityHeaderMap((Map<String, Object>) decryptCustPhoneRequestEntityMap.get("header"));
        this.setDecryptCustPhoneRequestEntityBodyMap((Map<String, Object>) decryptCustPhoneRequestEntityMap.get("body"));
	}

	/**
	 * @报文头Map报文
	 */
	public void setDecryptCustPhoneRequestEntityHeaderMap(Map<String, Object> decryptCustPhoneRequestEntityHeaderMap) {

        super.setReqEntityMap(decryptCustPhoneRequestEntityHeaderMap);
	}

	/**
	 * @报文体Map报文
	 */
	public void setDecryptCustPhoneRequestEntityBodyMap(Map<String, Object> decryptCustPhoneRequestEntityBodyMap) {

		// 随机字符串
		if (super.isNotEmpty(decryptCustPhoneRequestEntityBodyMap.get("nonceStr"))) {
			this.nonceStr = objToString(decryptCustPhoneRequestEntityBodyMap.get("nonceStr"));
		}

		// 客户权限码
		if (super.isNotEmpty(decryptCustPhoneRequestEntityBodyMap.get("jsCode"))) {
			this.jsCode = objToString(decryptCustPhoneRequestEntityBodyMap.get("jsCode"));
		}

		// 客户OPENID
		if (super.isNotEmpty(decryptCustPhoneRequestEntityBodyMap.get("custOpenId"))) {
			this.custOpenId = objToString(decryptCustPhoneRequestEntityBodyMap.get("custOpenId"));
		}

		// 密文数据
		if (super.isNotEmpty(decryptCustPhoneRequestEntityBodyMap.get("cipherData"))) {
			this.cipherData = objToString(decryptCustPhoneRequestEntityBodyMap.get("cipherData"));
		}

		// 解密密钥
		if (super.isNotEmpty(decryptCustPhoneRequestEntityBodyMap.get("decryptSecret"))) {
			this.decryptSecret = objToString(decryptCustPhoneRequestEntityBodyMap.get("decryptSecret"));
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
		if (this.isEmpty(this.jsCode)) {
			super.setMessage("该请求参数jsCode为空！");
			return false;
		}
		if (this.isEmpty(this.cipherData)) {
			super.setMessage("该请求参数cipherData为空！");
			return false;
		}
		if (this.isEmpty(this.decryptSecret)) {
			super.setMessage("该请求参数decryptSecret为空！");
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
		return true;
	}

	public String toString() {
		StringBuilder sb = new StringBuilder();
		if(super.isNotEmpty(cipherData)) {
			sb.append("&cipherData=" + cipherData);
		}
		if(super.isNotEmpty(custOpenId)) {
			sb.append("&custOpenId=" + custOpenId);
		}
		if(super.isNotEmpty(decryptSecret)) {
			sb.append("&decryptSecret=" + decryptSecret);
		}
		if(super.isNotEmpty(jsCode)) {
			sb.append("&jsCode=" + jsCode);
		}
		if(super.isNotEmpty(nonceStr)) {
			sb.append("&nonceStr=" + nonceStr);
		}
		String value = sb.toString();
		value = value.substring(1);
		return value;
	}

}
