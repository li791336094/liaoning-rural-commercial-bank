package com.cn.lnrcc.mshop.entity.app.cust.applet;

import java.util.HashMap;
import java.util.Map;

import com.cn.lnrcc.mshop.entity.BaseReqEntity;
/** 短信验证码预约请求报文 */
public class MsgVerCodeSubsRequestEntity extends BaseReqEntity {

	/** 随机字符串 */
	private String nonceStr = null;

	/** 商户号 */
	private String mchntNo = null;

	/** 客户唯一标识 */
	private String custTokenId = null;

	/** 手机号 */
	private String phone = null;

	/** 短信标识 */
	private String messageFlag = null;

	/** 发送机构 */
	private String sendOrg = null;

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
	 * 实例化接口
	 * @param mpParam 接收到的Map格式报文
	 */
	public static MsgVerCodeSubsRequestEntity getMsgVerCodeSubsRequestEntity(String appKey, Map<String, Object> mpParam) {
		MsgVerCodeSubsRequestEntity msgVerCodeSubsRequestEntity = new MsgVerCodeSubsRequestEntity();
		msgVerCodeSubsRequestEntity.setAppKey(appKey);
		msgVerCodeSubsRequestEntity.setMsgVerCodeSubsRequestEntityMap(mpParam);
		return msgVerCodeSubsRequestEntity;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMsgVerCodeSubsRequestEntityMap() {

		Map<String, Object> msgVerCodeSubsRequestEntityMap = new HashMap<String, Object>();
		msgVerCodeSubsRequestEntityMap.put("header", this.getMsgVerCodeSubsRequestEntityHeaderMap());
		msgVerCodeSubsRequestEntityMap.put("body", this.getMsgVerCodeSubsRequestEntityBodyMap());
		return msgVerCodeSubsRequestEntityMap;
	}

	/**
	 * @返回报文头Map报文格式
	 */
	public Map<String, Object> getMsgVerCodeSubsRequestEntityHeaderMap() {

		return super.getReqEntityMap();
	}

	/**
	 * @返回报文体Map报文格式
	 */
	public Map<String, Object> getMsgVerCodeSubsRequestEntityBodyMap() {

		Map<String, Object> msgVerCodeSubsRequestEntityBodyMap = new HashMap<String, Object>();
		if (super.isNotEmpty(this.nonceStr)) {
			// 随机字符串
			msgVerCodeSubsRequestEntityBodyMap.put("nonceStr", this.nonceStr);
		}
		if (super.isNotEmpty(this.mchntNo)) {
			// 商户号
			msgVerCodeSubsRequestEntityBodyMap.put("mchntNo", this.mchntNo);
		}
		if (super.isNotEmpty(this.custTokenId)) {
			// 客户唯一标识
			msgVerCodeSubsRequestEntityBodyMap.put("custTokenId", this.custTokenId);
		}
		if (super.isNotEmpty(this.phone)) {
			// 手机号
			msgVerCodeSubsRequestEntityBodyMap.put("phone", this.phone);
		}
		if (super.isNotEmpty(this.messageFlag)) {
			// 短信标识
			msgVerCodeSubsRequestEntityBodyMap.put("messageFlag", this.messageFlag);
		}
		if (super.isNotEmpty(this.sendOrg)) {
			// 发送机构
			msgVerCodeSubsRequestEntityBodyMap.put("sendOrg", this.sendOrg);
		}
		return msgVerCodeSubsRequestEntityBodyMap;
	}

	/**
	 * @Map报文
	 */
	public void setMsgVerCodeSubsRequestEntityMap(Map<String, Object> msgVerCodeSubsRequestEntityMap) {

        this.setMsgVerCodeSubsRequestEntityHeaderMap((Map<String, Object>) msgVerCodeSubsRequestEntityMap.get("header"));
        this.setMsgVerCodeSubsRequestEntityBodyMap((Map<String, Object>) msgVerCodeSubsRequestEntityMap.get("body"));
	}

	/**
	 * @报文头Map报文
	 */
	public void setMsgVerCodeSubsRequestEntityHeaderMap(Map<String, Object> msgVerCodeSubsRequestEntityHeaderMap) {

        super.setReqEntityMap(msgVerCodeSubsRequestEntityHeaderMap);
	}

	/**
	 * @报文体Map报文
	 */
	public void setMsgVerCodeSubsRequestEntityBodyMap(Map<String, Object> msgVerCodeSubsRequestEntityBodyMap) {

		// 随机字符串
		if (super.isNotEmpty(msgVerCodeSubsRequestEntityBodyMap.get("nonceStr"))) {
			this.nonceStr = objToString(msgVerCodeSubsRequestEntityBodyMap.get("nonceStr"));
		}

		// 商户号
		if (super.isNotEmpty(msgVerCodeSubsRequestEntityBodyMap.get("mchntNo"))) {
			this.mchntNo = objToString(msgVerCodeSubsRequestEntityBodyMap.get("mchntNo"));
		}

		// 客户唯一标识
		if (super.isNotEmpty(msgVerCodeSubsRequestEntityBodyMap.get("custTokenId"))) {
			this.custTokenId = objToString(msgVerCodeSubsRequestEntityBodyMap.get("custTokenId"));
		}

		// 手机号
		if (super.isNotEmpty(msgVerCodeSubsRequestEntityBodyMap.get("phone"))) {
			this.phone = objToString(msgVerCodeSubsRequestEntityBodyMap.get("phone"));
		}

		// 短信标识
		if (super.isNotEmpty(msgVerCodeSubsRequestEntityBodyMap.get("messageFlag"))) {
			this.messageFlag = objToString(msgVerCodeSubsRequestEntityBodyMap.get("messageFlag"));
		}

		// 发送机构
		if (super.isNotEmpty(msgVerCodeSubsRequestEntityBodyMap.get("sendOrg"))) {
			this.sendOrg = objToString(msgVerCodeSubsRequestEntityBodyMap.get("sendOrg"));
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
		if (this.isEmpty(this.phone)) {
			super.setMessage("该请求参数phone为空！");
			return false;
		}
		if (this.isEmpty(this.messageFlag)) {
			super.setMessage("该请求参数messageFlag为空！");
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
		if (this.isNotEmpty(this.phone) && this.phone.length() > 13) {
			super.setMessage("该请求参数phone:[" + this.phone + "]超过规定最大长度（13位）！");
			return false;
		}
		if (this.isNotEmpty(this.messageFlag) && this.messageFlag.length() > 50) {
			super.setMessage("该请求参数messageFlag:[" + this.messageFlag + "]超过规定最大长度（50位）！");
			return false;
		}
		if (this.isNotEmpty(this.sendOrg) && this.sendOrg.length() > 10) {
			super.setMessage("该请求参数sendOrg:[" + this.sendOrg + "]超过规定最大长度（10位）！");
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
