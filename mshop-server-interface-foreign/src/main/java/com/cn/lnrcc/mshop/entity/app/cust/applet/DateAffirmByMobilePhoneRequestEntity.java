package com.cn.lnrcc.mshop.entity.app.cust.applet;

import java.util.HashMap;
import java.util.Map;

import com.cn.lnrcc.mshop.entity.BaseReqEntity;
/** 手机端选择时间段确认请求报文 */
public class DateAffirmByMobilePhoneRequestEntity extends BaseReqEntity {

	/** 随机字符串 */
	private String nonceStr = null;

	/** 商户号 */
	private String mchntNo = null;

	/** 客户唯一标识 */
	private String custTokenId = null;

	/** 预约时间段 */
	private String timeRange = null;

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
	 * @return 预约时间段
	 */
	public String getTimeRange() {
		return this.timeRange;
	}

	/**
	 * @param 预约时间段
	 */
	public void setTimeRange(String timeRange) {
		this.timeRange = timeRange;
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
	public static DateAffirmByMobilePhoneRequestEntity getDateAffirmByMobilePhoneRequestEntity(String appKey, Map<String, Object> mpParam) {
		DateAffirmByMobilePhoneRequestEntity dateAffirmByMobilePhoneRequestEntity = new DateAffirmByMobilePhoneRequestEntity();
		dateAffirmByMobilePhoneRequestEntity.setAppKey(appKey);
		dateAffirmByMobilePhoneRequestEntity.setDateAffirmByMobilePhoneRequestEntityMap(mpParam);
		return dateAffirmByMobilePhoneRequestEntity;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getDateAffirmByMobilePhoneRequestEntityMap() {

		Map<String, Object> dateAffirmByMobilePhoneRequestEntityMap = new HashMap<String, Object>();
		dateAffirmByMobilePhoneRequestEntityMap.put("header", this.getDateAffirmByMobilePhoneRequestEntityHeaderMap());
		dateAffirmByMobilePhoneRequestEntityMap.put("body", this.getDateAffirmByMobilePhoneRequestEntityBodyMap());
		return dateAffirmByMobilePhoneRequestEntityMap;
	}

	/**
	 * @返回报文头Map报文格式
	 */
	public Map<String, Object> getDateAffirmByMobilePhoneRequestEntityHeaderMap() {

		return super.getReqEntityMap();
	}

	/**
	 * @返回报文体Map报文格式
	 */
	public Map<String, Object> getDateAffirmByMobilePhoneRequestEntityBodyMap() {

		Map<String, Object> dateAffirmByMobilePhoneRequestEntityBodyMap = new HashMap<String, Object>();
		if (super.isNotEmpty(this.nonceStr)) {
			// 随机字符串
			dateAffirmByMobilePhoneRequestEntityBodyMap.put("nonceStr", this.nonceStr);
		}
		if (super.isNotEmpty(this.mchntNo)) {
			// 商户号
			dateAffirmByMobilePhoneRequestEntityBodyMap.put("mchntNo", this.mchntNo);
		}
		if (super.isNotEmpty(this.custTokenId)) {
			// 客户唯一标识
			dateAffirmByMobilePhoneRequestEntityBodyMap.put("custTokenId", this.custTokenId);
		}
		if (super.isNotEmpty(this.timeRange)) {
			// 预约时间段
			dateAffirmByMobilePhoneRequestEntityBodyMap.put("timeRange", this.timeRange);
		}
		if (super.isNotEmpty(this.isSuccess)) {
			// 信息是否有误
			dateAffirmByMobilePhoneRequestEntityBodyMap.put("isSuccess", this.isSuccess);
		}
		if (super.isNotEmpty(this.deviceNum)) {
			// 设备号（用户id）
			dateAffirmByMobilePhoneRequestEntityBodyMap.put("deviceNum", this.deviceNum);
		}
		if (super.isNotEmpty(this.tellerNo)) {
			// 坐席柜员号
			dateAffirmByMobilePhoneRequestEntityBodyMap.put("tellerNo", this.tellerNo);
		}
		if (super.isNotEmpty(this.tradeCode)) {
			// 交易码
			dateAffirmByMobilePhoneRequestEntityBodyMap.put("tradeCode", this.tradeCode);
		}
		return dateAffirmByMobilePhoneRequestEntityBodyMap;
	}

	/**
	 * @Map报文
	 */
	public void setDateAffirmByMobilePhoneRequestEntityMap(Map<String, Object> dateAffirmByMobilePhoneRequestEntityMap) {

        this.setDateAffirmByMobilePhoneRequestEntityHeaderMap((Map<String, Object>) dateAffirmByMobilePhoneRequestEntityMap.get("header"));
        this.setDateAffirmByMobilePhoneRequestEntityBodyMap((Map<String, Object>) dateAffirmByMobilePhoneRequestEntityMap.get("body"));
	}

	/**
	 * @报文头Map报文
	 */
	public void setDateAffirmByMobilePhoneRequestEntityHeaderMap(Map<String, Object> dateAffirmByMobilePhoneRequestEntityHeaderMap) {

        super.setReqEntityMap(dateAffirmByMobilePhoneRequestEntityHeaderMap);
	}

	/**
	 * @报文体Map报文
	 */
	public void setDateAffirmByMobilePhoneRequestEntityBodyMap(Map<String, Object> dateAffirmByMobilePhoneRequestEntityBodyMap) {

		// 随机字符串
		if (super.isNotEmpty(dateAffirmByMobilePhoneRequestEntityBodyMap.get("nonceStr"))) {
			this.nonceStr = objToString(dateAffirmByMobilePhoneRequestEntityBodyMap.get("nonceStr"));
		}

		// 商户号
		if (super.isNotEmpty(dateAffirmByMobilePhoneRequestEntityBodyMap.get("mchntNo"))) {
			this.mchntNo = objToString(dateAffirmByMobilePhoneRequestEntityBodyMap.get("mchntNo"));
		}

		// 客户唯一标识
		if (super.isNotEmpty(dateAffirmByMobilePhoneRequestEntityBodyMap.get("custTokenId"))) {
			this.custTokenId = objToString(dateAffirmByMobilePhoneRequestEntityBodyMap.get("custTokenId"));
		}

		// 预约时间段
		if (super.isNotEmpty(dateAffirmByMobilePhoneRequestEntityBodyMap.get("timeRange"))) {
			this.timeRange = objToString(dateAffirmByMobilePhoneRequestEntityBodyMap.get("timeRange"));
		}

		// 信息是否有误
		if (super.isNotEmpty(dateAffirmByMobilePhoneRequestEntityBodyMap.get("isSuccess"))) {
			this.isSuccess = objToString(dateAffirmByMobilePhoneRequestEntityBodyMap.get("isSuccess"));
		}

		// 设备号（用户id）
		if (super.isNotEmpty(dateAffirmByMobilePhoneRequestEntityBodyMap.get("deviceNum"))) {
			this.deviceNum = objToString(dateAffirmByMobilePhoneRequestEntityBodyMap.get("deviceNum"));
		}

		// 坐席柜员号
		if (super.isNotEmpty(dateAffirmByMobilePhoneRequestEntityBodyMap.get("tellerNo"))) {
			this.tellerNo = objToString(dateAffirmByMobilePhoneRequestEntityBodyMap.get("tellerNo"));
		}

		// 交易码
		if (super.isNotEmpty(dateAffirmByMobilePhoneRequestEntityBodyMap.get("tradeCode"))) {
			this.tradeCode = objToString(dateAffirmByMobilePhoneRequestEntityBodyMap.get("tradeCode"));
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
		if (this.isEmpty(this.timeRange)) {
			super.setMessage("该请求参数timeRange为空！");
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
		if (this.isNotEmpty(this.timeRange) && this.timeRange.length() > 32) {
			super.setMessage("该请求参数timeRange:[" + this.timeRange + "]超过规定最大长度（32位）！");
			return false;
		}
		if (this.isNotEmpty(this.isSuccess) && this.isSuccess.length() > 8) {
			super.setMessage("该请求参数isSuccess:[" + this.isSuccess + "]超过规定最大长度（8位）！");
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
		if(super.isNotEmpty(timeRange)) {
			sb.append("&timeRange=" + timeRange);
		}
		if(super.isNotEmpty(tradeCode)) {
			sb.append("&tradeCode=" + tradeCode);
		}
		String value = sb.toString();
		value = value.substring(1);
		return value;
	}

}
