package com.cn.lnrcc.mshop.entity.app.cust.applet;

import java.util.HashMap;
import java.util.Map;

import com.cn.lnrcc.mshop.entity.BaseReqEntity;
/** 预约日期选择确认请求报文 */
public class DateAffirmRequestEntity extends BaseReqEntity {

	/** 随机字符串 */
	private String nonceStr = null;

	/** 商户号 */
	private String mchntNo = null;

	/** 客户唯一标识 */
	private String custTokenId = null;

	/** 预约日期 */
	private String bookDate = null;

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
	 * @return 预约日期
	 */
	public String getBookDate() {
		return this.bookDate;
	}

	/**
	 * @param 预约日期
	 */
	public void setBookDate(String bookDate) {
		this.bookDate = bookDate;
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
	public static DateAffirmRequestEntity getDateAffirmRequestEntity(String appKey, Map<String, Object> mpParam) {
		DateAffirmRequestEntity dateAffirmRequestEntity = new DateAffirmRequestEntity();
		dateAffirmRequestEntity.setAppKey(appKey);
		dateAffirmRequestEntity.setDateAffirmRequestEntityMap(mpParam);
		return dateAffirmRequestEntity;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getDateAffirmRequestEntityMap() {

		Map<String, Object> dateAffirmRequestEntityMap = new HashMap<String, Object>();
		dateAffirmRequestEntityMap.put("header", this.getDateAffirmRequestEntityHeaderMap());
		dateAffirmRequestEntityMap.put("body", this.getDateAffirmRequestEntityBodyMap());
		return dateAffirmRequestEntityMap;
	}

	/**
	 * @返回报文头Map报文格式
	 */
	public Map<String, Object> getDateAffirmRequestEntityHeaderMap() {

		return super.getReqEntityMap();
	}

	/**
	 * @返回报文体Map报文格式
	 */
	public Map<String, Object> getDateAffirmRequestEntityBodyMap() {

		Map<String, Object> dateAffirmRequestEntityBodyMap = new HashMap<String, Object>();
		if (super.isNotEmpty(this.nonceStr)) {
			// 随机字符串
			dateAffirmRequestEntityBodyMap.put("nonceStr", this.nonceStr);
		}
		if (super.isNotEmpty(this.mchntNo)) {
			// 商户号
			dateAffirmRequestEntityBodyMap.put("mchntNo", this.mchntNo);
		}
		if (super.isNotEmpty(this.custTokenId)) {
			// 客户唯一标识
			dateAffirmRequestEntityBodyMap.put("custTokenId", this.custTokenId);
		}
		if (super.isNotEmpty(this.bookDate)) {
			// 预约日期
			dateAffirmRequestEntityBodyMap.put("bookDate", this.bookDate);
		}
		if (super.isNotEmpty(this.isSuccess)) {
			// 信息是否有误
			dateAffirmRequestEntityBodyMap.put("isSuccess", this.isSuccess);
		}
		if (super.isNotEmpty(this.deviceNum)) {
			// 设备号（用户id）
			dateAffirmRequestEntityBodyMap.put("deviceNum", this.deviceNum);
		}
		if (super.isNotEmpty(this.tellerNo)) {
			// 坐席柜员号
			dateAffirmRequestEntityBodyMap.put("tellerNo", this.tellerNo);
		}
		if (super.isNotEmpty(this.tradeCode)) {
			// 交易码
			dateAffirmRequestEntityBodyMap.put("tradeCode", this.tradeCode);
		}
		return dateAffirmRequestEntityBodyMap;
	}

	/**
	 * @Map报文
	 */
	public void setDateAffirmRequestEntityMap(Map<String, Object> dateAffirmRequestEntityMap) {

        this.setDateAffirmRequestEntityHeaderMap((Map<String, Object>) dateAffirmRequestEntityMap.get("header"));
        this.setDateAffirmRequestEntityBodyMap((Map<String, Object>) dateAffirmRequestEntityMap.get("body"));
	}

	/**
	 * @报文头Map报文
	 */
	public void setDateAffirmRequestEntityHeaderMap(Map<String, Object> dateAffirmRequestEntityHeaderMap) {

        super.setReqEntityMap(dateAffirmRequestEntityHeaderMap);
	}

	/**
	 * @报文体Map报文
	 */
	public void setDateAffirmRequestEntityBodyMap(Map<String, Object> dateAffirmRequestEntityBodyMap) {

		// 随机字符串
		if (super.isNotEmpty(dateAffirmRequestEntityBodyMap.get("nonceStr"))) {
			this.nonceStr = objToString(dateAffirmRequestEntityBodyMap.get("nonceStr"));
		}

		// 商户号
		if (super.isNotEmpty(dateAffirmRequestEntityBodyMap.get("mchntNo"))) {
			this.mchntNo = objToString(dateAffirmRequestEntityBodyMap.get("mchntNo"));
		}

		// 客户唯一标识
		if (super.isNotEmpty(dateAffirmRequestEntityBodyMap.get("custTokenId"))) {
			this.custTokenId = objToString(dateAffirmRequestEntityBodyMap.get("custTokenId"));
		}

		// 预约日期
		if (super.isNotEmpty(dateAffirmRequestEntityBodyMap.get("bookDate"))) {
			this.bookDate = objToString(dateAffirmRequestEntityBodyMap.get("bookDate"));
		}

		// 信息是否有误
		if (super.isNotEmpty(dateAffirmRequestEntityBodyMap.get("isSuccess"))) {
			this.isSuccess = objToString(dateAffirmRequestEntityBodyMap.get("isSuccess"));
		}

		// 设备号（用户id）
		if (super.isNotEmpty(dateAffirmRequestEntityBodyMap.get("deviceNum"))) {
			this.deviceNum = objToString(dateAffirmRequestEntityBodyMap.get("deviceNum"));
		}

		// 坐席柜员号
		if (super.isNotEmpty(dateAffirmRequestEntityBodyMap.get("tellerNo"))) {
			this.tellerNo = objToString(dateAffirmRequestEntityBodyMap.get("tellerNo"));
		}

		// 交易码
		if (super.isNotEmpty(dateAffirmRequestEntityBodyMap.get("tradeCode"))) {
			this.tradeCode = objToString(dateAffirmRequestEntityBodyMap.get("tradeCode"));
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
		if (this.isEmpty(this.bookDate)) {
			super.setMessage("该请求参数bookDate为空！");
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
		if (this.isNotEmpty(this.bookDate) && this.bookDate.length() > 64) {
			super.setMessage("该请求参数bookDate:[" + this.bookDate + "]超过规定最大长度（64位）！");
			return false;
		}
		if (this.isNotEmpty(this.isSuccess) && this.isSuccess.length() > 64) {
			super.setMessage("该请求参数isSuccess:[" + this.isSuccess + "]超过规定最大长度（64位）！");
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
		if(super.isNotEmpty(bookDate)) {
			sb.append("&bookDate=" + bookDate);
		}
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
		if(super.isNotEmpty(tradeCode)) {
			sb.append("&tradeCode=" + tradeCode);
		}
		String value = sb.toString();
		value = value.substring(1);
		return value;
	}

}
