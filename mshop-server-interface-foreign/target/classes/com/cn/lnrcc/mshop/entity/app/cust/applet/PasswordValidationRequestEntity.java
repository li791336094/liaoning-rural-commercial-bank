package com.cn.lnrcc.mshop.entity.app.cust.applet;

import java.util.HashMap;
import java.util.Map;

import com.cn.lnrcc.mshop.entity.BaseReqEntity;
/** 密码验证确认请求报文 */
public class PasswordValidationRequestEntity extends BaseReqEntity {

	/** 随机字符串 */
	private String nonceStr = null;

	/** 商户号 */
	private String mchntNo = null;

	/** 客户唯一标识 */
	private String custTokenId = null;

	/** 服务端随机数唯一标识 */
	private String serverTokenId = null;

	/** 客户端密码随机数 */
	private String clientPwdSalt = null;

	/** 密码 */
	private String pwd = null;

	/** 账号 */
	private String accno = null;

	/** 设备号（用户id） */
	private String deviceNum = null;

	/** 坐席柜员号 */
	private String tellerNo = null;

	/** 交易码 */
	private String tradeCode = null;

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
	 * @return 服务端随机数唯一标识
	 */
	public String getServerTokenId() {
		return this.serverTokenId;
	}

	/**
	 * @param 服务端随机数唯一标识
	 */
	public void setServerTokenId(String serverTokenId) {
		this.serverTokenId = serverTokenId;
	}

	/**
	 * @return 客户端密码随机数
	 */
	public String getClientPwdSalt() {
		return this.clientPwdSalt;
	}

	/**
	 * @param 客户端密码随机数
	 */
	public void setClientPwdSalt(String clientPwdSalt) {
		this.clientPwdSalt = clientPwdSalt;
	}

	/**
	 * @return 密码
	 */
	public String getPwd() {
		return this.pwd;
	}

	/**
	 * @param 密码
	 */
	public void setPwd(String pwd) {
		this.pwd = pwd;
	}

	/**
	 * @return 账号
	 */
	public String getAccno() {
		return this.accno;
	}

	/**
	 * @param 账号
	 */
	public void setAccno(String accno) {
		this.accno = accno;
	}

	/**
	 * @return 设备号（用户id）
	 */
	public String getDeviceNum() {
		return this.deviceNum;
	}

	/**
	 * @param 设备号（用户id）
	 */
	public void setDeviceNum(String deviceNum) {
		this.deviceNum = deviceNum;
	}

	/**
	 * @return 坐席柜员号
	 */
	public String getTellerNo() {
		return this.tellerNo;
	}

	/**
	 * @param 坐席柜员号
	 */
	public void setTellerNo(String tellerNo) {
		this.tellerNo = tellerNo;
	}

	/**
	 * @return 交易码
	 */
	public String getTradeCode() {
		return this.tradeCode;
	}

	/**
	 * @param 交易码
	 */
	public void setTradeCode(String tradeCode) {
		this.tradeCode = tradeCode;
	}

	/**
	 * 实例化接口
	 * @param mpParam 接收到的Map格式报文
	 */
	public static PasswordValidationRequestEntity getPasswordValidationRequestEntity(String appKey, Map<String, Object> mpParam) {
		PasswordValidationRequestEntity passwordValidationRequestEntity = new PasswordValidationRequestEntity();
		passwordValidationRequestEntity.setAppKey(appKey);
		passwordValidationRequestEntity.setPasswordValidationRequestEntityMap(mpParam);
		return passwordValidationRequestEntity;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getPasswordValidationRequestEntityMap() {

		Map<String, Object> passwordValidationRequestEntityMap = new HashMap<String, Object>();
		passwordValidationRequestEntityMap.put("header", this.getPasswordValidationRequestEntityHeaderMap());
		passwordValidationRequestEntityMap.put("body", this.getPasswordValidationRequestEntityBodyMap());
		return passwordValidationRequestEntityMap;
	}

	/**
	 * @返回报文头Map报文格式
	 */
	public Map<String, Object> getPasswordValidationRequestEntityHeaderMap() {

		return super.getReqEntityMap();
	}

	/**
	 * @返回报文体Map报文格式
	 */
	public Map<String, Object> getPasswordValidationRequestEntityBodyMap() {

		Map<String, Object> passwordValidationRequestEntityBodyMap = new HashMap<String, Object>();
		if (super.isNotEmpty(this.nonceStr)) {
			// 随机字符串
			passwordValidationRequestEntityBodyMap.put("nonceStr", this.nonceStr);
		}
		if (super.isNotEmpty(this.mchntNo)) {
			// 商户号
			passwordValidationRequestEntityBodyMap.put("mchntNo", this.mchntNo);
		}
		if (super.isNotEmpty(this.custTokenId)) {
			// 客户唯一标识
			passwordValidationRequestEntityBodyMap.put("custTokenId", this.custTokenId);
		}
		if (super.isNotEmpty(this.serverTokenId)) {
			// 服务端随机数唯一标识
			passwordValidationRequestEntityBodyMap.put("serverTokenId", this.serverTokenId);
		}
		if (super.isNotEmpty(this.clientPwdSalt)) {
			// 客户端密码随机数
			passwordValidationRequestEntityBodyMap.put("clientPwdSalt", this.clientPwdSalt);
		}
		if (super.isNotEmpty(this.pwd)) {
			// 密码
			passwordValidationRequestEntityBodyMap.put("pwd", this.pwd);
		}
		if (super.isNotEmpty(this.accno)) {
			// 账号
			passwordValidationRequestEntityBodyMap.put("accno", this.accno);
		}
		if (super.isNotEmpty(this.deviceNum)) {
			// 设备号（用户id）
			passwordValidationRequestEntityBodyMap.put("deviceNum", this.deviceNum);
		}
		if (super.isNotEmpty(this.tellerNo)) {
			// 坐席柜员号
			passwordValidationRequestEntityBodyMap.put("tellerNo", this.tellerNo);
		}
		if (super.isNotEmpty(this.tradeCode)) {
			// 交易码
			passwordValidationRequestEntityBodyMap.put("tradeCode", this.tradeCode);
		}
		return passwordValidationRequestEntityBodyMap;
	}

	/**
	 * @Map报文
	 */
	public void setPasswordValidationRequestEntityMap(Map<String, Object> passwordValidationRequestEntityMap) {

        this.setPasswordValidationRequestEntityHeaderMap((Map<String, Object>) passwordValidationRequestEntityMap.get("header"));
        this.setPasswordValidationRequestEntityBodyMap((Map<String, Object>) passwordValidationRequestEntityMap.get("body"));
	}

	/**
	 * @报文头Map报文
	 */
	public void setPasswordValidationRequestEntityHeaderMap(Map<String, Object> passwordValidationRequestEntityHeaderMap) {

        super.setReqEntityMap(passwordValidationRequestEntityHeaderMap);
	}

	/**
	 * @报文体Map报文
	 */
	public void setPasswordValidationRequestEntityBodyMap(Map<String, Object> passwordValidationRequestEntityBodyMap) {

		// 随机字符串
		if (super.isNotEmpty(passwordValidationRequestEntityBodyMap.get("nonceStr"))) {
			this.nonceStr = objToString(passwordValidationRequestEntityBodyMap.get("nonceStr"));
		}

		// 商户号
		if (super.isNotEmpty(passwordValidationRequestEntityBodyMap.get("mchntNo"))) {
			this.mchntNo = objToString(passwordValidationRequestEntityBodyMap.get("mchntNo"));
		}

		// 客户唯一标识
		if (super.isNotEmpty(passwordValidationRequestEntityBodyMap.get("custTokenId"))) {
			this.custTokenId = objToString(passwordValidationRequestEntityBodyMap.get("custTokenId"));
		}

		// 服务端随机数唯一标识
		if (super.isNotEmpty(passwordValidationRequestEntityBodyMap.get("serverTokenId"))) {
			this.serverTokenId = objToString(passwordValidationRequestEntityBodyMap.get("serverTokenId"));
		}

		// 客户端密码随机数
		if (super.isNotEmpty(passwordValidationRequestEntityBodyMap.get("clientPwdSalt"))) {
			this.clientPwdSalt = objToString(passwordValidationRequestEntityBodyMap.get("clientPwdSalt"));
		}

		// 密码
		if (super.isNotEmpty(passwordValidationRequestEntityBodyMap.get("pwd"))) {
			this.pwd = objToString(passwordValidationRequestEntityBodyMap.get("pwd"));
		}

		// 账号
		if (super.isNotEmpty(passwordValidationRequestEntityBodyMap.get("accno"))) {
			this.accno = objToString(passwordValidationRequestEntityBodyMap.get("accno"));
		}

		// 设备号（用户id）
		if (super.isNotEmpty(passwordValidationRequestEntityBodyMap.get("deviceNum"))) {
			this.deviceNum = objToString(passwordValidationRequestEntityBodyMap.get("deviceNum"));
		}

		// 坐席柜员号
		if (super.isNotEmpty(passwordValidationRequestEntityBodyMap.get("tellerNo"))) {
			this.tellerNo = objToString(passwordValidationRequestEntityBodyMap.get("tellerNo"));
		}

		// 交易码
		if (super.isNotEmpty(passwordValidationRequestEntityBodyMap.get("tradeCode"))) {
			this.tradeCode = objToString(passwordValidationRequestEntityBodyMap.get("tradeCode"));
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
		if (this.isEmpty(this.serverTokenId)) {
			super.setMessage("该请求参数serverTokenId为空！");
			return false;
		}
		if (this.isEmpty(this.clientPwdSalt)) {
			super.setMessage("该请求参数clientPwdSalt为空！");
			return false;
		}
		if (this.isEmpty(this.pwd)) {
			super.setMessage("该请求参数pwd为空！");
			return false;
		}
		if (this.isEmpty(this.accno)) {
			super.setMessage("该请求参数accno为空！");
			return false;
		}
		if (this.isEmpty(this.deviceNum)) {
			super.setMessage("该请求参数deviceNum为空！");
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
		if (this.isNotEmpty(this.accno) && this.accno.length() > 30) {
			super.setMessage("该请求参数accno:[" + this.accno + "]超过规定最大长度（30位）！");
			return false;
		}
		if (this.isNotEmpty(this.deviceNum) && this.deviceNum.length() > 50) {
			super.setMessage("该请求参数deviceNum:[" + this.deviceNum + "]超过规定最大长度（50位）！");
			return false;
		}
		if (this.isNotEmpty(this.tellerNo) && this.tellerNo.length() > 10) {
			super.setMessage("该请求参数tellerNo:[" + this.tellerNo + "]超过规定最大长度（10位）！");
			return false;
		}
		if (this.isNotEmpty(this.tradeCode) && this.tradeCode.length() > 10) {
			super.setMessage("该请求参数tradeCode:[" + this.tradeCode + "]超过规定最大长度（10位）！");
			return false;
		}
		return true;
	}

	public String toString() {
		StringBuilder sb = new StringBuilder();
		if(super.isNotEmpty(accno)) {
			sb.append("&accno=" + accno);
		}
		if(super.isNotEmpty(clientPwdSalt)) {
			sb.append("&clientPwdSalt=" + clientPwdSalt);
		}
		if(super.isNotEmpty(custTokenId)) {
			sb.append("&custTokenId=" + custTokenId);
		}
		if(super.isNotEmpty(deviceNum)) {
			sb.append("&deviceNum=" + deviceNum);
		}
		if(super.isNotEmpty(mchntNo)) {
			sb.append("&mchntNo=" + mchntNo);
		}
		if(super.isNotEmpty(nonceStr)) {
			sb.append("&nonceStr=" + nonceStr);
		}
		if(super.isNotEmpty(pwd)) {
			sb.append("&pwd=" + pwd);
		}
		if(super.isNotEmpty(serverTokenId)) {
			sb.append("&serverTokenId=" + serverTokenId);
		}
		if(super.isNotEmpty(tellerNo)) {
			sb.append("&tellerNo=" + tellerNo);
		}
		if(super.isNotEmpty(tradeCode)) {
			sb.append("&tradeCode=" + tradeCode);
		}
		String value = sb.toString();
		value = value.substring(1);
		return value;
	}

}
