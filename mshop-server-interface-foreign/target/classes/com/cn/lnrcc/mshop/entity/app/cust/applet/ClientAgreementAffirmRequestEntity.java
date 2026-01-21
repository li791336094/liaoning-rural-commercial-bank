package com.cn.lnrcc.mshop.entity.app.cust.applet;

import java.util.HashMap;
import java.util.Map;

import com.cn.lnrcc.mshop.entity.BaseReqEntity;
/** 客户端确认协议请求报文 */
public class ClientAgreementAffirmRequestEntity extends BaseReqEntity {

	/** 随机字符串 */
	private String nonceStr = null;

	/** 商户号 */
	private String mchntNo = null;

	/** 客户唯一标识 */
	private String custTokenId = null;

	/** 对列号 */
	private String queueNum = null;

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
	 * @return 对列号
	 */
	public String getQueueNum() {
		return this.queueNum;
	}

	/**
	 * @param 对列号
	 */
	public void setQueueNum(String queueNum) {
		this.queueNum = queueNum;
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
	public static ClientAgreementAffirmRequestEntity getClientAgreementAffirmRequestEntity(String appKey, Map<String, Object> mpParam) {
		ClientAgreementAffirmRequestEntity clientAgreementAffirmRequestEntity = new ClientAgreementAffirmRequestEntity();
		clientAgreementAffirmRequestEntity.setAppKey(appKey);
		clientAgreementAffirmRequestEntity.setClientAgreementAffirmRequestEntityMap(mpParam);
		return clientAgreementAffirmRequestEntity;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getClientAgreementAffirmRequestEntityMap() {

		Map<String, Object> clientAgreementAffirmRequestEntityMap = new HashMap<String, Object>();
		clientAgreementAffirmRequestEntityMap.put("header", this.getClientAgreementAffirmRequestEntityHeaderMap());
		clientAgreementAffirmRequestEntityMap.put("body", this.getClientAgreementAffirmRequestEntityBodyMap());
		return clientAgreementAffirmRequestEntityMap;
	}

	/**
	 * @返回报文头Map报文格式
	 */
	public Map<String, Object> getClientAgreementAffirmRequestEntityHeaderMap() {

		return super.getReqEntityMap();
	}

	/**
	 * @返回报文体Map报文格式
	 */
	public Map<String, Object> getClientAgreementAffirmRequestEntityBodyMap() {

		Map<String, Object> clientAgreementAffirmRequestEntityBodyMap = new HashMap<String, Object>();
		if (super.isNotEmpty(this.nonceStr)) {
			// 随机字符串
			clientAgreementAffirmRequestEntityBodyMap.put("nonceStr", this.nonceStr);
		}
		if (super.isNotEmpty(this.mchntNo)) {
			// 商户号
			clientAgreementAffirmRequestEntityBodyMap.put("mchntNo", this.mchntNo);
		}
		if (super.isNotEmpty(this.custTokenId)) {
			// 客户唯一标识
			clientAgreementAffirmRequestEntityBodyMap.put("custTokenId", this.custTokenId);
		}
		if (super.isNotEmpty(this.queueNum)) {
			// 对列号
			clientAgreementAffirmRequestEntityBodyMap.put("queueNum", this.queueNum);
		}
		if (super.isNotEmpty(this.deviceNum)) {
			// 设备号（用户id）
			clientAgreementAffirmRequestEntityBodyMap.put("deviceNum", this.deviceNum);
		}
		if (super.isNotEmpty(this.tellerNo)) {
			// 坐席柜员号
			clientAgreementAffirmRequestEntityBodyMap.put("tellerNo", this.tellerNo);
		}
		if (super.isNotEmpty(this.tradeCode)) {
			// 交易码
			clientAgreementAffirmRequestEntityBodyMap.put("tradeCode", this.tradeCode);
		}
		return clientAgreementAffirmRequestEntityBodyMap;
	}

	/**
	 * @Map报文
	 */
	public void setClientAgreementAffirmRequestEntityMap(Map<String, Object> clientAgreementAffirmRequestEntityMap) {

        this.setClientAgreementAffirmRequestEntityHeaderMap((Map<String, Object>) clientAgreementAffirmRequestEntityMap.get("header"));
        this.setClientAgreementAffirmRequestEntityBodyMap((Map<String, Object>) clientAgreementAffirmRequestEntityMap.get("body"));
	}

	/**
	 * @报文头Map报文
	 */
	public void setClientAgreementAffirmRequestEntityHeaderMap(Map<String, Object> clientAgreementAffirmRequestEntityHeaderMap) {

        super.setReqEntityMap(clientAgreementAffirmRequestEntityHeaderMap);
	}

	/**
	 * @报文体Map报文
	 */
	public void setClientAgreementAffirmRequestEntityBodyMap(Map<String, Object> clientAgreementAffirmRequestEntityBodyMap) {

		// 随机字符串
		if (super.isNotEmpty(clientAgreementAffirmRequestEntityBodyMap.get("nonceStr"))) {
			this.nonceStr = objToString(clientAgreementAffirmRequestEntityBodyMap.get("nonceStr"));
		}

		// 商户号
		if (super.isNotEmpty(clientAgreementAffirmRequestEntityBodyMap.get("mchntNo"))) {
			this.mchntNo = objToString(clientAgreementAffirmRequestEntityBodyMap.get("mchntNo"));
		}

		// 客户唯一标识
		if (super.isNotEmpty(clientAgreementAffirmRequestEntityBodyMap.get("custTokenId"))) {
			this.custTokenId = objToString(clientAgreementAffirmRequestEntityBodyMap.get("custTokenId"));
		}

		// 对列号
		if (super.isNotEmpty(clientAgreementAffirmRequestEntityBodyMap.get("queueNum"))) {
			this.queueNum = objToString(clientAgreementAffirmRequestEntityBodyMap.get("queueNum"));
		}

		// 设备号（用户id）
		if (super.isNotEmpty(clientAgreementAffirmRequestEntityBodyMap.get("deviceNum"))) {
			this.deviceNum = objToString(clientAgreementAffirmRequestEntityBodyMap.get("deviceNum"));
		}

		// 坐席柜员号
		if (super.isNotEmpty(clientAgreementAffirmRequestEntityBodyMap.get("tellerNo"))) {
			this.tellerNo = objToString(clientAgreementAffirmRequestEntityBodyMap.get("tellerNo"));
		}

		// 交易码
		if (super.isNotEmpty(clientAgreementAffirmRequestEntityBodyMap.get("tradeCode"))) {
			this.tradeCode = objToString(clientAgreementAffirmRequestEntityBodyMap.get("tradeCode"));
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
		if (this.isEmpty(this.queueNum)) {
			super.setMessage("该请求参数queueNum为空！");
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
		if (this.isNotEmpty(this.queueNum) && this.queueNum.length() > 50) {
			super.setMessage("该请求参数queueNum:[" + this.queueNum + "]超过规定最大长度（50位）！");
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
		if(super.isNotEmpty(queueNum)) {
			sb.append("&queueNum=" + queueNum);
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
