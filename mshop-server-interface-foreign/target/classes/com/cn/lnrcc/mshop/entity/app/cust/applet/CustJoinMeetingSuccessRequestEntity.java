package com.cn.lnrcc.mshop.entity.app.cust.applet;

import java.util.HashMap;
import java.util.Map;

import com.cn.lnrcc.mshop.entity.BaseReqEntity;
/** 客户加入会议成功请求报文 */
public class CustJoinMeetingSuccessRequestEntity extends BaseReqEntity {

	/** 随机字符串 */
	private String nonceStr = null;

	/** 商户号 */
	private String mchntNo = null;

	/** 客户唯一标识 */
	private String custTokenId = null;

	/** 设备号（用户id） */
	private String deviceNum = null;

	/** 坐席柜员号 */
	private String tellerNo = null;

	/** 交易码 */
	private String tradeCode = null;

	/** 队列号 */
	private String queueNum = null;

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
	 * @return 队列号
	 */
	public String getQueueNum() {
		return this.queueNum;
	}

	/**
	 * @param 队列号
	 */
	public void setQueueNum(String queueNum) {
		this.queueNum = queueNum;
	}

	/**
	 * 实例化接口
	 * @param mpParam 接收到的Map格式报文
	 */
	public static CustJoinMeetingSuccessRequestEntity getCustJoinMeetingSuccessRequestEntity(String appKey, Map<String, Object> mpParam) {
		CustJoinMeetingSuccessRequestEntity custJoinMeetingSuccessRequestEntity = new CustJoinMeetingSuccessRequestEntity();
		custJoinMeetingSuccessRequestEntity.setAppKey(appKey);
		custJoinMeetingSuccessRequestEntity.setCustJoinMeetingSuccessRequestEntityMap(mpParam);
		return custJoinMeetingSuccessRequestEntity;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getCustJoinMeetingSuccessRequestEntityMap() {

		Map<String, Object> custJoinMeetingSuccessRequestEntityMap = new HashMap<String, Object>();
		custJoinMeetingSuccessRequestEntityMap.put("header", this.getCustJoinMeetingSuccessRequestEntityHeaderMap());
		custJoinMeetingSuccessRequestEntityMap.put("body", this.getCustJoinMeetingSuccessRequestEntityBodyMap());
		return custJoinMeetingSuccessRequestEntityMap;
	}

	/**
	 * @返回报文头Map报文格式
	 */
	public Map<String, Object> getCustJoinMeetingSuccessRequestEntityHeaderMap() {

		return super.getReqEntityMap();
	}

	/**
	 * @返回报文体Map报文格式
	 */
	public Map<String, Object> getCustJoinMeetingSuccessRequestEntityBodyMap() {

		Map<String, Object> custJoinMeetingSuccessRequestEntityBodyMap = new HashMap<String, Object>();
		if (super.isNotEmpty(this.nonceStr)) {
			// 随机字符串
			custJoinMeetingSuccessRequestEntityBodyMap.put("nonceStr", this.nonceStr);
		}
		if (super.isNotEmpty(this.mchntNo)) {
			// 商户号
			custJoinMeetingSuccessRequestEntityBodyMap.put("mchntNo", this.mchntNo);
		}
		if (super.isNotEmpty(this.custTokenId)) {
			// 客户唯一标识
			custJoinMeetingSuccessRequestEntityBodyMap.put("custTokenId", this.custTokenId);
		}
		if (super.isNotEmpty(this.deviceNum)) {
			// 设备号（用户id）
			custJoinMeetingSuccessRequestEntityBodyMap.put("deviceNum", this.deviceNum);
		}
		if (super.isNotEmpty(this.tellerNo)) {
			// 坐席柜员号
			custJoinMeetingSuccessRequestEntityBodyMap.put("tellerNo", this.tellerNo);
		}
		if (super.isNotEmpty(this.tradeCode)) {
			// 交易码
			custJoinMeetingSuccessRequestEntityBodyMap.put("tradeCode", this.tradeCode);
		}
		if (super.isNotEmpty(this.queueNum)) {
			// 队列号
			custJoinMeetingSuccessRequestEntityBodyMap.put("queueNum", this.queueNum);
		}
		return custJoinMeetingSuccessRequestEntityBodyMap;
	}

	/**
	 * @Map报文
	 */
	public void setCustJoinMeetingSuccessRequestEntityMap(Map<String, Object> custJoinMeetingSuccessRequestEntityMap) {

        this.setCustJoinMeetingSuccessRequestEntityHeaderMap((Map<String, Object>) custJoinMeetingSuccessRequestEntityMap.get("header"));
        this.setCustJoinMeetingSuccessRequestEntityBodyMap((Map<String, Object>) custJoinMeetingSuccessRequestEntityMap.get("body"));
	}

	/**
	 * @报文头Map报文
	 */
	public void setCustJoinMeetingSuccessRequestEntityHeaderMap(Map<String, Object> custJoinMeetingSuccessRequestEntityHeaderMap) {

        super.setReqEntityMap(custJoinMeetingSuccessRequestEntityHeaderMap);
	}

	/**
	 * @报文体Map报文
	 */
	public void setCustJoinMeetingSuccessRequestEntityBodyMap(Map<String, Object> custJoinMeetingSuccessRequestEntityBodyMap) {

		// 随机字符串
		if (super.isNotEmpty(custJoinMeetingSuccessRequestEntityBodyMap.get("nonceStr"))) {
			this.nonceStr = objToString(custJoinMeetingSuccessRequestEntityBodyMap.get("nonceStr"));
		}

		// 商户号
		if (super.isNotEmpty(custJoinMeetingSuccessRequestEntityBodyMap.get("mchntNo"))) {
			this.mchntNo = objToString(custJoinMeetingSuccessRequestEntityBodyMap.get("mchntNo"));
		}

		// 客户唯一标识
		if (super.isNotEmpty(custJoinMeetingSuccessRequestEntityBodyMap.get("custTokenId"))) {
			this.custTokenId = objToString(custJoinMeetingSuccessRequestEntityBodyMap.get("custTokenId"));
		}

		// 设备号（用户id）
		if (super.isNotEmpty(custJoinMeetingSuccessRequestEntityBodyMap.get("deviceNum"))) {
			this.deviceNum = objToString(custJoinMeetingSuccessRequestEntityBodyMap.get("deviceNum"));
		}

		// 坐席柜员号
		if (super.isNotEmpty(custJoinMeetingSuccessRequestEntityBodyMap.get("tellerNo"))) {
			this.tellerNo = objToString(custJoinMeetingSuccessRequestEntityBodyMap.get("tellerNo"));
		}

		// 交易码
		if (super.isNotEmpty(custJoinMeetingSuccessRequestEntityBodyMap.get("tradeCode"))) {
			this.tradeCode = objToString(custJoinMeetingSuccessRequestEntityBodyMap.get("tradeCode"));
		}

		// 队列号
		if (super.isNotEmpty(custJoinMeetingSuccessRequestEntityBodyMap.get("queueNum"))) {
			this.queueNum = objToString(custJoinMeetingSuccessRequestEntityBodyMap.get("queueNum"));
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
		if (this.isEmpty(this.deviceNum)) {
			super.setMessage("该请求参数deviceNum为空！");
			return false;
		}
		if (this.isEmpty(this.queueNum)) {
			super.setMessage("该请求参数queueNum为空！");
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
		if (this.isNotEmpty(this.queueNum) && this.queueNum.length() > 50) {
			super.setMessage("该请求参数queueNum:[" + this.queueNum + "]超过规定最大长度（50位）！");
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
