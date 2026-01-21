package com.cn.lnrcc.mshop.entity.app.cust.applet;

import java.util.HashMap;
import java.util.Map;

import com.cn.lnrcc.mshop.entity.BaseRespEntity;
/** 获取客户卡列表应答报文 */
public class GetCustCardListResponseEntity extends BaseRespEntity {

	/** 错误码 */
	private String errorCode = null;

	/** 错误信息 */
	private String errorMsg = null;

	/** 随机字符串 */
	private String nonceStr = null;

	/** 客户姓名 */
	private String custName = null;

	/** 客户签约卡信息 */
	private Object custSignCardInfo = null;

	/**
	 * @return 错误码
	 */
	public String getErrorCode() {
		return this.errorCode;
	}

	/**
	 * @param 错误码
	 */
	public void setErrorCode(String errorCode) {
		this.errorCode = errorCode;
	}

	/**
	 * @return 错误信息
	 */
	public String getErrorMsg() {
		return this.errorMsg;
	}

	/**
	 * @param 错误信息
	 */
	public void setErrorMsg(String errorMsg) {
		this.errorMsg = errorMsg;
	}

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
	 * @return 客户姓名
	 */
	public String getCustName() {
		return this.custName;
	}

	/**
	 * @param 客户姓名
	 */
	public void setCustName(String custName) {
		this.custName = custName;
	}

	/**
	 * @return 客户签约卡信息
	 */
	public Object getCustSignCardInfo() {
		return this.custSignCardInfo;
	}

	/**
	 * @param 客户签约卡信息
	 */
	public void setCustSignCardInfo(Object custSignCardInfo) {
		this.custSignCardInfo = custSignCardInfo;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getGetCustCardListResponseEntityMap() {

		Map<String, Object> getCustCardListResponseEntityMap = new HashMap<String, Object>();
		getCustCardListResponseEntityMap.put("header", this.getGetCustCardListResponseEntityHeaderMap());
		getCustCardListResponseEntityMap.put("body", this.getGetCustCardListResponseEntityBodyMap());
		return getCustCardListResponseEntityMap;
	}

	/**
	 * @返回报文头Map报文格式
	 */
	public Map<String, Object> getGetCustCardListResponseEntityHeaderMap() {

		return super.getRespEntityMap();
	}

	/**
	 * @返回报文体Map报文格式
	 */
	public Map<String, Object> getGetCustCardListResponseEntityBodyMap() {

		Map<String, Object> getCustCardListResponseEntityBodyMap = new HashMap<String, Object>();
		if (super.isNotEmpty(this.errorCode)) {
			// 错误码
			getCustCardListResponseEntityBodyMap.put("errorCode", this.errorCode);
		}
		if (super.isNotEmpty(this.errorMsg)) {
			// 错误信息
			getCustCardListResponseEntityBodyMap.put("errorMsg", this.errorMsg);
		}
		if (super.isNotEmpty(this.nonceStr)) {
			// 随机字符串
			getCustCardListResponseEntityBodyMap.put("nonceStr", this.nonceStr);
		}
		if (super.isNotEmpty(this.custName)) {
			// 客户姓名
			getCustCardListResponseEntityBodyMap.put("custName", this.custName);
		}
		if (super.isNotEmpty(this.custSignCardInfo)) {
			// 客户签约卡信息
			getCustCardListResponseEntityBodyMap.put("custSignCardInfo", this.custSignCardInfo);
		}
		return getCustCardListResponseEntityBodyMap;
	}

	/**
	 * @Map报文
	 */
	public void setGetCustCardListResponseEntityMap(Map<String, Object> getCustCardListResponseEntityMap) {

        this.setGetCustCardListResponseEntityHeaderMap((Map<String, Object>) getCustCardListResponseEntityMap.get("header"));
        this.setGetCustCardListResponseEntityBodyMap((Map<String, Object>) getCustCardListResponseEntityMap.get("body"));
	}

	/**
	 * @报文头Map报文
	 */
	public void setGetCustCardListResponseEntityHeaderMap(Map<String, Object> getCustCardListResponseEntityHeaderMap) {

        super.setRespEntityMap(getCustCardListResponseEntityHeaderMap);
	}

	/**
	 * @报文体Map报文
	 */
	public void setGetCustCardListResponseEntityBodyMap(Map<String, Object> getCustCardListResponseEntityBodyMap) {

		// 错误码
		if (super.isNotEmpty(getCustCardListResponseEntityBodyMap.get("errorCode"))) {
			this.errorCode = objToString(getCustCardListResponseEntityBodyMap.get("errorCode"));
		}

		// 错误信息
		if (super.isNotEmpty(getCustCardListResponseEntityBodyMap.get("errorMsg"))) {
			this.errorMsg = objToString(getCustCardListResponseEntityBodyMap.get("errorMsg"));
		}

		// 随机字符串
		if (super.isNotEmpty(getCustCardListResponseEntityBodyMap.get("nonceStr"))) {
			this.nonceStr = objToString(getCustCardListResponseEntityBodyMap.get("nonceStr"));
		}

		// 客户姓名
		if (super.isNotEmpty(getCustCardListResponseEntityBodyMap.get("custName"))) {
			this.custName = objToString(getCustCardListResponseEntityBodyMap.get("custName"));
		}

		// 客户签约卡信息
		if (super.isNotEmpty(getCustCardListResponseEntityBodyMap.get("custSignCardInfo"))) {
			this.custSignCardInfo = getCustCardListResponseEntityBodyMap.get("custSignCardInfo");
		}

	}

	/**
	 * 对报文中非空字段校验
	 * @return true:校验必须字段正常 false:校验必须字段异常
	 */
	public boolean checkIsEmpty() {
		if (this.isEmpty(this.errorCode)) {
			super.setMessage("该请求参数errorCode为空！");
			return false;
		}
		if (this.isEmpty(this.errorMsg)) {
			super.setMessage("该请求参数errorMsg为空！");
			return false;
		}
		if (this.isEmpty(this.nonceStr)) {
			super.setMessage("该请求参数nonceStr为空！");
			return false;
		}
		if (this.isEmpty(this.custName)) {
			super.setMessage("该请求参数custName为空！");
			return false;
		}
		if (this.isEmpty(this.custSignCardInfo)) {
			super.setMessage("该请求参数custSignCardInfo为空！");
			return false;
		}
		return true;
	}

	/**
	 * 对报文中规定最大长度的字段校验
	 * @return true:校验规定最大长度的字段正常 false:校验规定最大长度的字段异常
	 */
	public boolean checkOverBit() {
		if (this.isNotEmpty(this.errorCode) && this.errorCode.length() > 10) {
			super.setMessage("该请求参数errorCode:[" + this.errorCode + "]超过规定最大长度（10位）！");
			return false;
		}
		if (this.isNotEmpty(this.errorMsg) && this.errorMsg.length() > 1) {
			super.setMessage("该请求参数errorMsg:[" + this.errorMsg + "]超过规定最大长度（1位）！");
			return false;
		}
		if (this.isNotEmpty(this.nonceStr) && this.nonceStr.length() > 20) {
			super.setMessage("该请求参数nonceStr:[" + this.nonceStr + "]超过规定最大长度（20位）！");
			return false;
		}
		return true;
	}

	public String toString() {
		StringBuilder sb = new StringBuilder();
		if(super.isNotEmpty(custName)) {
			sb.append("&custName=" + custName);
		}
		if(super.isNotEmpty(custSignCardInfo)) {
			sb.append("&custSignCardInfo=" + custSignCardInfo);
		}
		if(super.isNotEmpty(errorCode)) {
			sb.append("&errorCode=" + errorCode);
		}
		if(super.isNotEmpty(errorMsg)) {
			sb.append("&errorMsg=" + errorMsg);
		}
		if(super.isNotEmpty(nonceStr)) {
			sb.append("&nonceStr=" + nonceStr);
		}
		String value = sb.toString();
		value = value.substring(1);
		return value;
	}

}
