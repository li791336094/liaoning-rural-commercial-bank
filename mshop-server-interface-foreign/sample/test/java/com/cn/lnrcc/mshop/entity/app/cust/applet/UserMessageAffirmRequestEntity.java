package com.cn.lnrcc.mshop.entity.app.cust.applet;

import java.util.HashMap;
import java.util.Map;

import com.cn.lnrcc.mshop.entity.BaseReqEntity;
/** 用户输入信息确认请求报文 */
public class UserMessageAffirmRequestEntity extends BaseReqEntity {

	/** 随机字符串 */
	private String nonceStr = null;

	/** 商户号 */
	private String mchntNo = null;

	/** 客户唯一标识 */
	private String custTokenId = null;

	/** 信息列表 */
	private String infoList = null;

	/** 信息是否有误 */
	private String isSuccess = null;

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
	 * @return 信息列表
	 */
	public String getInfoList() {
		return this.infoList;
	}

	/**
	 * @param 信息列表
	 */
	public void setInfoList(String infoList) {
		this.infoList = infoList;
	}

	/**
	 * @return 信息是否有误
	 */
	public String getIsSuccess() {
		return this.isSuccess;
	}

	/**
	 * @param 信息是否有误
	 */
	public void setIsSuccess(String isSuccess) {
		this.isSuccess = isSuccess;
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
	public static UserMessageAffirmRequestEntity getUserMessageAffirmRequestEntity(String appKey, Map<String, Object> mpParam) {
		UserMessageAffirmRequestEntity userMessageAffirmRequestEntity = new UserMessageAffirmRequestEntity();
		userMessageAffirmRequestEntity.setAppKey(appKey);
		userMessageAffirmRequestEntity.setUserMessageAffirmRequestEntityMap(mpParam);
		return userMessageAffirmRequestEntity;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getUserMessageAffirmRequestEntityMap() {

		Map<String, Object> userMessageAffirmRequestEntityMap = new HashMap<String, Object>();
		userMessageAffirmRequestEntityMap.put("header", this.getUserMessageAffirmRequestEntityHeaderMap());
		userMessageAffirmRequestEntityMap.put("body", this.getUserMessageAffirmRequestEntityBodyMap());
		return userMessageAffirmRequestEntityMap;
	}

	/**
	 * @返回报文头Map报文格式
	 */
	public Map<String, Object> getUserMessageAffirmRequestEntityHeaderMap() {

		return super.getReqEntityMap();
	}

	/**
	 * @返回报文体Map报文格式
	 */
	public Map<String, Object> getUserMessageAffirmRequestEntityBodyMap() {

		Map<String, Object> userMessageAffirmRequestEntityBodyMap = new HashMap<String, Object>();
		if (super.isNotEmpty(this.nonceStr)) {
			// 随机字符串
			userMessageAffirmRequestEntityBodyMap.put("nonceStr", this.nonceStr);
		}
		if (super.isNotEmpty(this.mchntNo)) {
			// 商户号
			userMessageAffirmRequestEntityBodyMap.put("mchntNo", this.mchntNo);
		}
		if (super.isNotEmpty(this.custTokenId)) {
			// 客户唯一标识
			userMessageAffirmRequestEntityBodyMap.put("custTokenId", this.custTokenId);
		}
		if (super.isNotEmpty(this.infoList)) {
			// 信息列表
			userMessageAffirmRequestEntityBodyMap.put("infoList", this.infoList);
		}
		if (super.isNotEmpty(this.isSuccess)) {
			// 信息是否有误
			userMessageAffirmRequestEntityBodyMap.put("isSuccess", this.isSuccess);
		}
		if (super.isNotEmpty(this.deviceNum)) {
			// 设备号（用户id）
			userMessageAffirmRequestEntityBodyMap.put("deviceNum", this.deviceNum);
		}
		if (super.isNotEmpty(this.tellerNo)) {
			// 坐席柜员号
			userMessageAffirmRequestEntityBodyMap.put("tellerNo", this.tellerNo);
		}
		if (super.isNotEmpty(this.tradeCode)) {
			// 交易码
			userMessageAffirmRequestEntityBodyMap.put("tradeCode", this.tradeCode);
		}
		return userMessageAffirmRequestEntityBodyMap;
	}

	/**
	 * @Map报文
	 */
	public void setUserMessageAffirmRequestEntityMap(Map<String, Object> userMessageAffirmRequestEntityMap) {

        this.setUserMessageAffirmRequestEntityHeaderMap((Map<String, Object>) userMessageAffirmRequestEntityMap.get("header"));
        this.setUserMessageAffirmRequestEntityBodyMap((Map<String, Object>) userMessageAffirmRequestEntityMap.get("body"));
	}

	/**
	 * @报文头Map报文
	 */
	public void setUserMessageAffirmRequestEntityHeaderMap(Map<String, Object> userMessageAffirmRequestEntityHeaderMap) {

        super.setReqEntityMap(userMessageAffirmRequestEntityHeaderMap);
	}

	/**
	 * @报文体Map报文
	 */
	public void setUserMessageAffirmRequestEntityBodyMap(Map<String, Object> userMessageAffirmRequestEntityBodyMap) {

		// 随机字符串
		if (super.isNotEmpty(userMessageAffirmRequestEntityBodyMap.get("nonceStr"))) {
			this.nonceStr = objToString(userMessageAffirmRequestEntityBodyMap.get("nonceStr"));
		}

		// 商户号
		if (super.isNotEmpty(userMessageAffirmRequestEntityBodyMap.get("mchntNo"))) {
			this.mchntNo = objToString(userMessageAffirmRequestEntityBodyMap.get("mchntNo"));
		}

		// 客户唯一标识
		if (super.isNotEmpty(userMessageAffirmRequestEntityBodyMap.get("custTokenId"))) {
			this.custTokenId = objToString(userMessageAffirmRequestEntityBodyMap.get("custTokenId"));
		}

		// 信息列表
		if (super.isNotEmpty(userMessageAffirmRequestEntityBodyMap.get("infoList"))) {
			this.infoList = objToString(userMessageAffirmRequestEntityBodyMap.get("infoList"));
		}

		// 信息是否有误
		if (super.isNotEmpty(userMessageAffirmRequestEntityBodyMap.get("isSuccess"))) {
			this.isSuccess = objToString(userMessageAffirmRequestEntityBodyMap.get("isSuccess"));
		}

		// 设备号（用户id）
		if (super.isNotEmpty(userMessageAffirmRequestEntityBodyMap.get("deviceNum"))) {
			this.deviceNum = objToString(userMessageAffirmRequestEntityBodyMap.get("deviceNum"));
		}

		// 坐席柜员号
		if (super.isNotEmpty(userMessageAffirmRequestEntityBodyMap.get("tellerNo"))) {
			this.tellerNo = objToString(userMessageAffirmRequestEntityBodyMap.get("tellerNo"));
		}

		// 交易码
		if (super.isNotEmpty(userMessageAffirmRequestEntityBodyMap.get("tradeCode"))) {
			this.tradeCode = objToString(userMessageAffirmRequestEntityBodyMap.get("tradeCode"));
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
		if (this.isEmpty(this.infoList)) {
			super.setMessage("该请求参数infoList为空！");
			return false;
		}
		if (this.isEmpty(this.isSuccess)) {
			super.setMessage("该请求参数isSuccess为空！");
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
		if (this.isNotEmpty(this.isSuccess) && this.isSuccess.length() > 10) {
			super.setMessage("该请求参数isSuccess:[" + this.isSuccess + "]超过规定最大长度（10位）！");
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
		if(super.isNotEmpty(infoList)) {
			sb.append("&infoList=" + infoList);
		}
		if(super.isNotEmpty(isSuccess)) {
			sb.append("&isSuccess=" + isSuccess);
		}
		if(super.isNotEmpty(mchntNo)) {
			sb.append("&mchntNo=" + mchntNo);
		}
		if(super.isNotEmpty(nonceStr)) {
			sb.append("&nonceStr=" + nonceStr);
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
