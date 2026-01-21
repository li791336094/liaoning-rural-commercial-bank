package com.cn.lnrcc.mshop.entity.app.cust.applet;

import java.util.HashMap;
import java.util.Map;

import com.cn.lnrcc.mshop.entity.BaseReqEntity;
/** 密码重置确认请求报文 */
public class PasswordResetValidationRequestEntity extends BaseReqEntity {

	/** 随机字符串 */
	private String nonceStr = null;

	/** 商户号 */
	private String mchntNo = null;

	/** 客户唯一标识 */
	private String custTokenId = null;

	/** 重置密码 */
	private String newPwd = null;

	/** 服务端随机数唯一标识 */
	private String serverTokenId = null;

	/** 客户端密码随机数 */
	private String clientPwdSalt = null;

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
	 * @return 重置密码
	 */
	public String getNewPwd() {
		return this.newPwd;
	}

	/**
	 * @param 重置密码
	 */
	public void setNewPwd(String newPwd) {
		this.newPwd = newPwd;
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
	public static PasswordResetValidationRequestEntity getPasswordResetValidationRequestEntity(String appKey, Map<String, Object> mpParam) {
		PasswordResetValidationRequestEntity passwordResetValidationRequestEntity = new PasswordResetValidationRequestEntity();
		passwordResetValidationRequestEntity.setAppKey(appKey);
		passwordResetValidationRequestEntity.setPasswordResetValidationRequestEntityMap(mpParam);
		return passwordResetValidationRequestEntity;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getPasswordResetValidationRequestEntityMap() {

		Map<String, Object> passwordResetValidationRequestEntityMap = new HashMap<String, Object>();
		passwordResetValidationRequestEntityMap.put("header", this.getPasswordResetValidationRequestEntityHeaderMap());
		passwordResetValidationRequestEntityMap.put("body", this.getPasswordResetValidationRequestEntityBodyMap());
		return passwordResetValidationRequestEntityMap;
	}

	/**
	 * @返回报文头Map报文格式
	 */
	public Map<String, Object> getPasswordResetValidationRequestEntityHeaderMap() {

		return super.getReqEntityMap();
	}

	/**
	 * @返回报文体Map报文格式
	 */
	public Map<String, Object> getPasswordResetValidationRequestEntityBodyMap() {

		Map<String, Object> passwordResetValidationRequestEntityBodyMap = new HashMap<String, Object>();
		if (super.isNotEmpty(this.nonceStr)) {
			// 随机字符串
			passwordResetValidationRequestEntityBodyMap.put("nonceStr", this.nonceStr);
		}
		if (super.isNotEmpty(this.mchntNo)) {
			// 商户号
			passwordResetValidationRequestEntityBodyMap.put("mchntNo", this.mchntNo);
		}
		if (super.isNotEmpty(this.custTokenId)) {
			// 客户唯一标识
			passwordResetValidationRequestEntityBodyMap.put("custTokenId", this.custTokenId);
		}
		if (super.isNotEmpty(this.newPwd)) {
			// 重置密码
			passwordResetValidationRequestEntityBodyMap.put("newPwd", this.newPwd);
		}
		if (super.isNotEmpty(this.serverTokenId)) {
			// 服务端随机数唯一标识
			passwordResetValidationRequestEntityBodyMap.put("serverTokenId", this.serverTokenId);
		}
		if (super.isNotEmpty(this.clientPwdSalt)) {
			// 客户端密码随机数
			passwordResetValidationRequestEntityBodyMap.put("clientPwdSalt", this.clientPwdSalt);
		}
		if (super.isNotEmpty(this.accno)) {
			// 账号
			passwordResetValidationRequestEntityBodyMap.put("accno", this.accno);
		}
		if (super.isNotEmpty(this.deviceNum)) {
			// 设备号（用户id）
			passwordResetValidationRequestEntityBodyMap.put("deviceNum", this.deviceNum);
		}
		if (super.isNotEmpty(this.tellerNo)) {
			// 坐席柜员号
			passwordResetValidationRequestEntityBodyMap.put("tellerNo", this.tellerNo);
		}
		if (super.isNotEmpty(this.tradeCode)) {
			// 交易码
			passwordResetValidationRequestEntityBodyMap.put("tradeCode", this.tradeCode);
		}
		return passwordResetValidationRequestEntityBodyMap;
	}

	/**
	 * @Map报文
	 */
	public void setPasswordResetValidationRequestEntityMap(Map<String, Object> passwordResetValidationRequestEntityMap) {

        this.setPasswordResetValidationRequestEntityHeaderMap((Map<String, Object>) passwordResetValidationRequestEntityMap.get("header"));
        this.setPasswordResetValidationRequestEntityBodyMap((Map<String, Object>) passwordResetValidationRequestEntityMap.get("body"));
	}

	/**
	 * @报文头Map报文
	 */
	public void setPasswordResetValidationRequestEntityHeaderMap(Map<String, Object> passwordResetValidationRequestEntityHeaderMap) {

        super.setReqEntityMap(passwordResetValidationRequestEntityHeaderMap);
	}

	/**
	 * @报文体Map报文
	 */
	public void setPasswordResetValidationRequestEntityBodyMap(Map<String, Object> passwordResetValidationRequestEntityBodyMap) {

		// 随机字符串
		if (super.isNotEmpty(passwordResetValidationRequestEntityBodyMap.get("nonceStr"))) {
			this.nonceStr = objToString(passwordResetValidationRequestEntityBodyMap.get("nonceStr"));
		}

		// 商户号
		if (super.isNotEmpty(passwordResetValidationRequestEntityBodyMap.get("mchntNo"))) {
			this.mchntNo = objToString(passwordResetValidationRequestEntityBodyMap.get("mchntNo"));
		}

		// 客户唯一标识
		if (super.isNotEmpty(passwordResetValidationRequestEntityBodyMap.get("custTokenId"))) {
			this.custTokenId = objToString(passwordResetValidationRequestEntityBodyMap.get("custTokenId"));
		}

		// 重置密码
		if (super.isNotEmpty(passwordResetValidationRequestEntityBodyMap.get("newPwd"))) {
			this.newPwd = objToString(passwordResetValidationRequestEntityBodyMap.get("newPwd"));
		}

		// 服务端随机数唯一标识
		if (super.isNotEmpty(passwordResetValidationRequestEntityBodyMap.get("serverTokenId"))) {
			this.serverTokenId = objToString(passwordResetValidationRequestEntityBodyMap.get("serverTokenId"));
		}

		// 客户端密码随机数
		if (super.isNotEmpty(passwordResetValidationRequestEntityBodyMap.get("clientPwdSalt"))) {
			this.clientPwdSalt = objToString(passwordResetValidationRequestEntityBodyMap.get("clientPwdSalt"));
		}

		// 账号
		if (super.isNotEmpty(passwordResetValidationRequestEntityBodyMap.get("accno"))) {
			this.accno = objToString(passwordResetValidationRequestEntityBodyMap.get("accno"));
		}

		// 设备号（用户id）
		if (super.isNotEmpty(passwordResetValidationRequestEntityBodyMap.get("deviceNum"))) {
			this.deviceNum = objToString(passwordResetValidationRequestEntityBodyMap.get("deviceNum"));
		}

		// 坐席柜员号
		if (super.isNotEmpty(passwordResetValidationRequestEntityBodyMap.get("tellerNo"))) {
			this.tellerNo = objToString(passwordResetValidationRequestEntityBodyMap.get("tellerNo"));
		}

		// 交易码
		if (super.isNotEmpty(passwordResetValidationRequestEntityBodyMap.get("tradeCode"))) {
			this.tradeCode = objToString(passwordResetValidationRequestEntityBodyMap.get("tradeCode"));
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
		if (this.isEmpty(this.newPwd)) {
			super.setMessage("该请求参数newPwd为空！");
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
		if(super.isNotEmpty(newPwd)) {
			sb.append("&newPwd=" + newPwd);
		}
		if(super.isNotEmpty(nonceStr)) {
			sb.append("&nonceStr=" + nonceStr);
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
