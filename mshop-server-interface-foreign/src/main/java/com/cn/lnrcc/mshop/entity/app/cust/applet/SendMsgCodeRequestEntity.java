package com.cn.lnrcc.mshop.entity.app.cust.applet;

import java.util.HashMap;
import java.util.Map;

import com.cn.lnrcc.mshop.entity.BaseReqEntity;
/** 发送短信验证码请求报文 */
public class SendMsgCodeRequestEntity extends BaseReqEntity {

	/** 随机字符串 */
	private String nonceStr = null;

	/** 商户号 */
	private String mchntNo = null;

	/** 短信标识 */
	private String messageFlag = null;

	/** 发送机构 */
	private String sendOrg = null;

	/** 手机号 */
	private String phone = null;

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
	 * @return 短信标识
	 */
	public String getMessageFlag() {
		return this.messageFlag;
	}

	/**
	 * @param 短信标识
	 */
	public void setMessageFlag(String messageFlag) {
		this.messageFlag = messageFlag;
	}

	/**
	 * @return 发送机构
	 */
	public String getSendOrg() {
		return this.sendOrg;
	}

	/**
	 * @param 发送机构
	 */
	public void setSendOrg(String sendOrg) {
		this.sendOrg = sendOrg;
	}

	/**
	 * @return 手机号
	 */
	public String getPhone() {
		return this.phone;
	}

	/**
	 * @param 手机号
	 */
	public void setPhone(String phone) {
		this.phone = phone;
	}

	/**
	 * 实例化接口
	 * @param mpParam 接收到的Map格式报文
	 */
	public static SendMsgCodeRequestEntity getSendMsgCodeRequestEntity(String appKey, Map<String, Object> mpParam) {
		SendMsgCodeRequestEntity sendMsgCodeRequestEntity = new SendMsgCodeRequestEntity();
		sendMsgCodeRequestEntity.setAppKey(appKey);
		sendMsgCodeRequestEntity.setSendMsgCodeRequestEntityMap(mpParam);
		return sendMsgCodeRequestEntity;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getSendMsgCodeRequestEntityMap() {

		Map<String, Object> sendMsgCodeRequestEntityMap = new HashMap<String, Object>();
		sendMsgCodeRequestEntityMap.put("header", this.getSendMsgCodeRequestEntityHeaderMap());
		sendMsgCodeRequestEntityMap.put("body", this.getSendMsgCodeRequestEntityBodyMap());
		return sendMsgCodeRequestEntityMap;
	}

	/**
	 * @返回报文头Map报文格式
	 */
	public Map<String, Object> getSendMsgCodeRequestEntityHeaderMap() {

		return super.getReqEntityMap();
	}

	/**
	 * @返回报文体Map报文格式
	 */
	public Map<String, Object> getSendMsgCodeRequestEntityBodyMap() {

		Map<String, Object> sendMsgCodeRequestEntityBodyMap = new HashMap<String, Object>();
		if (super.isNotEmpty(this.nonceStr)) {
			// 随机字符串
			sendMsgCodeRequestEntityBodyMap.put("nonceStr", this.nonceStr);
		}
		if (super.isNotEmpty(this.mchntNo)) {
			// 商户号
			sendMsgCodeRequestEntityBodyMap.put("mchntNo", this.mchntNo);
		}
		if (super.isNotEmpty(this.messageFlag)) {
			// 短信标识
			sendMsgCodeRequestEntityBodyMap.put("messageFlag", this.messageFlag);
		}
		if (super.isNotEmpty(this.sendOrg)) {
			// 发送机构
			sendMsgCodeRequestEntityBodyMap.put("sendOrg", this.sendOrg);
		}
		if (super.isNotEmpty(this.phone)) {
			// 手机号
			sendMsgCodeRequestEntityBodyMap.put("phone", this.phone);
		}
		return sendMsgCodeRequestEntityBodyMap;
	}

	/**
	 * @Map报文
	 */
	public void setSendMsgCodeRequestEntityMap(Map<String, Object> sendMsgCodeRequestEntityMap) {

        this.setSendMsgCodeRequestEntityHeaderMap((Map<String, Object>) sendMsgCodeRequestEntityMap.get("header"));
        this.setSendMsgCodeRequestEntityBodyMap((Map<String, Object>) sendMsgCodeRequestEntityMap.get("body"));
	}

	/**
	 * @报文头Map报文
	 */
	public void setSendMsgCodeRequestEntityHeaderMap(Map<String, Object> sendMsgCodeRequestEntityHeaderMap) {

        super.setReqEntityMap(sendMsgCodeRequestEntityHeaderMap);
	}

	/**
	 * @报文体Map报文
	 */
	public void setSendMsgCodeRequestEntityBodyMap(Map<String, Object> sendMsgCodeRequestEntityBodyMap) {

		// 随机字符串
		if (super.isNotEmpty(sendMsgCodeRequestEntityBodyMap.get("nonceStr"))) {
			this.nonceStr = objToString(sendMsgCodeRequestEntityBodyMap.get("nonceStr"));
		}

		// 商户号
		if (super.isNotEmpty(sendMsgCodeRequestEntityBodyMap.get("mchntNo"))) {
			this.mchntNo = objToString(sendMsgCodeRequestEntityBodyMap.get("mchntNo"));
		}

		// 短信标识
		if (super.isNotEmpty(sendMsgCodeRequestEntityBodyMap.get("messageFlag"))) {
			this.messageFlag = objToString(sendMsgCodeRequestEntityBodyMap.get("messageFlag"));
		}

		// 发送机构
		if (super.isNotEmpty(sendMsgCodeRequestEntityBodyMap.get("sendOrg"))) {
			this.sendOrg = objToString(sendMsgCodeRequestEntityBodyMap.get("sendOrg"));
		}

		// 手机号
		if (super.isNotEmpty(sendMsgCodeRequestEntityBodyMap.get("phone"))) {
			this.phone = objToString(sendMsgCodeRequestEntityBodyMap.get("phone"));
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
		if (this.isEmpty(this.messageFlag)) {
			super.setMessage("该请求参数messageFlag为空！");
			return false;
		}
		if (this.isEmpty(this.phone)) {
			super.setMessage("该请求参数phone为空！");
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
		if (this.isNotEmpty(this.messageFlag) && this.messageFlag.length() > 32) {
			super.setMessage("该请求参数messageFlag:[" + this.messageFlag + "]超过规定最大长度（32位）！");
			return false;
		}
		if (this.isNotEmpty(this.sendOrg) && this.sendOrg.length() > 4) {
			super.setMessage("该请求参数sendOrg:[" + this.sendOrg + "]超过规定最大长度（4位）！");
			return false;
		}
		if (this.isNotEmpty(this.phone) && this.phone.length() > 11) {
			super.setMessage("该请求参数phone:[" + this.phone + "]超过规定最大长度（11位）！");
			return false;
		}
		return true;
	}

	public String toString() {
		StringBuilder sb = new StringBuilder();
		if(super.isNotEmpty(mchntNo)) {
			sb.append("&mchntNo=" + mchntNo);
		}
		if(super.isNotEmpty(messageFlag)) {
			sb.append("&messageFlag=" + messageFlag);
		}
		if(super.isNotEmpty(nonceStr)) {
			sb.append("&nonceStr=" + nonceStr);
		}
		if(super.isNotEmpty(phone)) {
			sb.append("&phone=" + phone);
		}
		if(super.isNotEmpty(sendOrg)) {
			sb.append("&sendOrg=" + sendOrg);
		}
		String value = sb.toString();
		value = value.substring(1);
		return value;
	}

}
