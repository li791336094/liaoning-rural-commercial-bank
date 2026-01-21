package com.cn.lnrcc.mshop.entity.app.cust.applet;

import java.util.HashMap;
import java.util.Map;

import com.cn.lnrcc.mshop.entity.BaseReqEntity;
/** 短信验证码预约验证请求报文 */
public class MsgVerCodeSubsVerRequestEntity extends BaseReqEntity {

	/** 随机字符串 */
	private String nonceStr = null;

	/** 商户号 */
	private String mchntNo = null;

	/** 客户唯一标识 */
	private String custTokenId = null;

	/** 短信唯一标识 */
	private String smsTokenId = null;

	/** 短信验证码 */
	private String msgVerCode = null;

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
	 * @return 短信唯一标识
	 */
	public String getSmsTokenId() {
		return this.smsTokenId;
	}

	/**
	 * @param 短信唯一标识
	 */
	public void setSmsTokenId(String smsTokenId) {
		this.smsTokenId = smsTokenId;
	}

	/**
	 * @return 短信验证码
	 */
	public String getMsgVerCode() {
		return this.msgVerCode;
	}

	/**
	 * @param 短信验证码
	 */
	public void setMsgVerCode(String msgVerCode) {
		this.msgVerCode = msgVerCode;
	}

	/**
	 * 实例化接口
	 * @param mpParam 接收到的Map格式报文
	 */
	public static MsgVerCodeSubsVerRequestEntity getMsgVerCodeSubsVerRequestEntity(String appKey, Map<String, Object> mpParam) {
		MsgVerCodeSubsVerRequestEntity msgVerCodeSubsVerRequestEntity = new MsgVerCodeSubsVerRequestEntity();
		msgVerCodeSubsVerRequestEntity.setAppKey(appKey);
		msgVerCodeSubsVerRequestEntity.setMsgVerCodeSubsVerRequestEntityMap(mpParam);
		return msgVerCodeSubsVerRequestEntity;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMsgVerCodeSubsVerRequestEntityMap() {

		Map<String, Object> msgVerCodeSubsVerRequestEntityMap = new HashMap<String, Object>();
		msgVerCodeSubsVerRequestEntityMap.put("header", this.getMsgVerCodeSubsVerRequestEntityHeaderMap());
		msgVerCodeSubsVerRequestEntityMap.put("body", this.getMsgVerCodeSubsVerRequestEntityBodyMap());
		return msgVerCodeSubsVerRequestEntityMap;
	}

	/**
	 * @返回报文头Map报文格式
	 */
	public Map<String, Object> getMsgVerCodeSubsVerRequestEntityHeaderMap() {

		return super.getReqEntityMap();
	}

	/**
	 * @返回报文体Map报文格式
	 */
	public Map<String, Object> getMsgVerCodeSubsVerRequestEntityBodyMap() {

		Map<String, Object> msgVerCodeSubsVerRequestEntityBodyMap = new HashMap<String, Object>();
		if (super.isNotEmpty(this.nonceStr)) {
			// 随机字符串
			msgVerCodeSubsVerRequestEntityBodyMap.put("nonceStr", this.nonceStr);
		}
		if (super.isNotEmpty(this.mchntNo)) {
			// 商户号
			msgVerCodeSubsVerRequestEntityBodyMap.put("mchntNo", this.mchntNo);
		}
		if (super.isNotEmpty(this.custTokenId)) {
			// 客户唯一标识
			msgVerCodeSubsVerRequestEntityBodyMap.put("custTokenId", this.custTokenId);
		}
		if (super.isNotEmpty(this.smsTokenId)) {
			// 短信唯一标识
			msgVerCodeSubsVerRequestEntityBodyMap.put("smsTokenId", this.smsTokenId);
		}
		if (super.isNotEmpty(this.msgVerCode)) {
			// 短信验证码
			msgVerCodeSubsVerRequestEntityBodyMap.put("msgVerCode", this.msgVerCode);
		}
		return msgVerCodeSubsVerRequestEntityBodyMap;
	}

	/**
	 * @Map报文
	 */
	public void setMsgVerCodeSubsVerRequestEntityMap(Map<String, Object> msgVerCodeSubsVerRequestEntityMap) {

        this.setMsgVerCodeSubsVerRequestEntityHeaderMap((Map<String, Object>) msgVerCodeSubsVerRequestEntityMap.get("header"));
        this.setMsgVerCodeSubsVerRequestEntityBodyMap((Map<String, Object>) msgVerCodeSubsVerRequestEntityMap.get("body"));
	}

	/**
	 * @报文头Map报文
	 */
	public void setMsgVerCodeSubsVerRequestEntityHeaderMap(Map<String, Object> msgVerCodeSubsVerRequestEntityHeaderMap) {

        super.setReqEntityMap(msgVerCodeSubsVerRequestEntityHeaderMap);
	}

	/**
	 * @报文体Map报文
	 */
	public void setMsgVerCodeSubsVerRequestEntityBodyMap(Map<String, Object> msgVerCodeSubsVerRequestEntityBodyMap) {

		// 随机字符串
		if (super.isNotEmpty(msgVerCodeSubsVerRequestEntityBodyMap.get("nonceStr"))) {
			this.nonceStr = objToString(msgVerCodeSubsVerRequestEntityBodyMap.get("nonceStr"));
		}

		// 商户号
		if (super.isNotEmpty(msgVerCodeSubsVerRequestEntityBodyMap.get("mchntNo"))) {
			this.mchntNo = objToString(msgVerCodeSubsVerRequestEntityBodyMap.get("mchntNo"));
		}

		// 客户唯一标识
		if (super.isNotEmpty(msgVerCodeSubsVerRequestEntityBodyMap.get("custTokenId"))) {
			this.custTokenId = objToString(msgVerCodeSubsVerRequestEntityBodyMap.get("custTokenId"));
		}

		// 短信唯一标识
		if (super.isNotEmpty(msgVerCodeSubsVerRequestEntityBodyMap.get("smsTokenId"))) {
			this.smsTokenId = objToString(msgVerCodeSubsVerRequestEntityBodyMap.get("smsTokenId"));
		}

		// 短信验证码
		if (super.isNotEmpty(msgVerCodeSubsVerRequestEntityBodyMap.get("msgVerCode"))) {
			this.msgVerCode = objToString(msgVerCodeSubsVerRequestEntityBodyMap.get("msgVerCode"));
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
		if (this.isEmpty(this.smsTokenId)) {
			super.setMessage("该请求参数smsTokenId为空！");
			return false;
		}
		if (this.isEmpty(this.msgVerCode)) {
			super.setMessage("该请求参数msgVerCode为空！");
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
		if (this.isNotEmpty(this.smsTokenId) && this.smsTokenId.length() > 512) {
			super.setMessage("该请求参数smsTokenId:[" + this.smsTokenId + "]超过规定最大长度（512位）！");
			return false;
		}
		if (this.isNotEmpty(this.msgVerCode) && this.msgVerCode.length() > 6) {
			super.setMessage("该请求参数msgVerCode:[" + this.msgVerCode + "]超过规定最大长度（6位）！");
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
		if(super.isNotEmpty(msgVerCode)) {
			sb.append("&msgVerCode=" + msgVerCode);
		}
		if(super.isNotEmpty(nonceStr)) {
			sb.append("&nonceStr=" + nonceStr);
		}
		if(super.isNotEmpty(smsTokenId)) {
			sb.append("&smsTokenId=" + smsTokenId);
		}
		String value = sb.toString();
		value = value.substring(1);
		return value;
	}

}
