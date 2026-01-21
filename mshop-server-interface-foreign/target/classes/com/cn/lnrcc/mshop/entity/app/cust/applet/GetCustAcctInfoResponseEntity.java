package com.cn.lnrcc.mshop.entity.app.cust.applet;

import java.util.HashMap;
import java.util.Map;

import com.cn.lnrcc.mshop.entity.BaseRespEntity;
/** 获取客户账户信息应答报文 */
public class GetCustAcctInfoResponseEntity extends BaseRespEntity {

	/** 错误码 */
	private String errorCode = null;

	/** 错误信息 */
	private String errorMsg = null;

	/** 随机字符串 */
	private String nonceStr = null;

	/** 账号 */
	private String acctNo = null;

	/** 账户余额 */
	private String acctBalance = null;

	/** 开户行号 */
	private String openAcctLineNo = null;

	/** 开户行名称 */
	private String openAcctLineName = null;

	/** 开户日期 */
	private String openAcctDate = null;

	/** 账户状态 */
	private String acctStatus = null;

	/** 账户类型 */
	private String acctType = null;

	/** 存期 */
	private String depositPeriod = null;

	/** 利率 */
	private String interesRate = null;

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
	 * @return 账号
	 */
	public String getAcctNo() {
		return this.acctNo;
	}

	/**
	 * @param 账号
	 */
	public void setAcctNo(String acctNo) {
		this.acctNo = acctNo;
	}

	/**
	 * @return 账户余额
	 */
	public String getAcctBalance() {
		return this.acctBalance;
	}

	/**
	 * @param 账户余额
	 */
	public void setAcctBalance(String acctBalance) {
		this.acctBalance = acctBalance;
	}

	/**
	 * @return 开户行号
	 */
	public String getOpenAcctLineNo() {
		return this.openAcctLineNo;
	}

	/**
	 * @param 开户行号
	 */
	public void setOpenAcctLineNo(String openAcctLineNo) {
		this.openAcctLineNo = openAcctLineNo;
	}

	/**
	 * @return 开户行名称
	 */
	public String getOpenAcctLineName() {
		return this.openAcctLineName;
	}

	/**
	 * @param 开户行名称
	 */
	public void setOpenAcctLineName(String openAcctLineName) {
		this.openAcctLineName = openAcctLineName;
	}

	/**
	 * @return 开户日期
	 */
	public String getOpenAcctDate() {
		return this.openAcctDate;
	}

	/**
	 * @param 开户日期
	 */
	public void setOpenAcctDate(String openAcctDate) {
		this.openAcctDate = openAcctDate;
	}

	/**
	 * @return 账户状态
	 */
	public String getAcctStatus() {
		return this.acctStatus;
	}

	/**
	 * @param 账户状态
	 */
	public void setAcctStatus(String acctStatus) {
		this.acctStatus = acctStatus;
	}

	/**
	 * @return 账户类型
	 */
	public String getAcctType() {
		return this.acctType;
	}

	/**
	 * @param 账户类型
	 */
	public void setAcctType(String acctType) {
		this.acctType = acctType;
	}

	/**
	 * @return 存期
	 */
	public String getDepositPeriod() {
		return this.depositPeriod;
	}

	/**
	 * @param 存期
	 */
	public void setDepositPeriod(String depositPeriod) {
		this.depositPeriod = depositPeriod;
	}

	/**
	 * @return 利率
	 */
	public String getInteresRate() {
		return this.interesRate;
	}

	/**
	 * @param 利率
	 */
	public void setInteresRate(String interesRate) {
		this.interesRate = interesRate;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getGetCustAcctInfoResponseEntityMap() {

		Map<String, Object> getCustAcctInfoResponseEntityMap = new HashMap<String, Object>();
		getCustAcctInfoResponseEntityMap.put("header", this.getGetCustAcctInfoResponseEntityHeaderMap());
		getCustAcctInfoResponseEntityMap.put("body", this.getGetCustAcctInfoResponseEntityBodyMap());
		return getCustAcctInfoResponseEntityMap;
	}

	/**
	 * @返回报文头Map报文格式
	 */
	public Map<String, Object> getGetCustAcctInfoResponseEntityHeaderMap() {

		return super.getRespEntityMap();
	}

	/**
	 * @返回报文体Map报文格式
	 */
	public Map<String, Object> getGetCustAcctInfoResponseEntityBodyMap() {

		Map<String, Object> getCustAcctInfoResponseEntityBodyMap = new HashMap<String, Object>();
		if (super.isNotEmpty(this.errorCode)) {
			// 错误码
			getCustAcctInfoResponseEntityBodyMap.put("errorCode", this.errorCode);
		}
		if (super.isNotEmpty(this.errorMsg)) {
			// 错误信息
			getCustAcctInfoResponseEntityBodyMap.put("errorMsg", this.errorMsg);
		}
		if (super.isNotEmpty(this.nonceStr)) {
			// 随机字符串
			getCustAcctInfoResponseEntityBodyMap.put("nonceStr", this.nonceStr);
		}
		if (super.isNotEmpty(this.acctNo)) {
			// 账号
			getCustAcctInfoResponseEntityBodyMap.put("acctNo", this.acctNo);
		}
		if (super.isNotEmpty(this.acctBalance)) {
			// 账户余额
			getCustAcctInfoResponseEntityBodyMap.put("acctBalance", this.acctBalance);
		}
		if (super.isNotEmpty(this.openAcctLineNo)) {
			// 开户行号
			getCustAcctInfoResponseEntityBodyMap.put("openAcctLineNo", this.openAcctLineNo);
		}
		if (super.isNotEmpty(this.openAcctLineName)) {
			// 开户行名称
			getCustAcctInfoResponseEntityBodyMap.put("openAcctLineName", this.openAcctLineName);
		}
		if (super.isNotEmpty(this.openAcctDate)) {
			// 开户日期
			getCustAcctInfoResponseEntityBodyMap.put("openAcctDate", this.openAcctDate);
		}
		if (super.isNotEmpty(this.acctStatus)) {
			// 账户状态
			getCustAcctInfoResponseEntityBodyMap.put("acctStatus", this.acctStatus);
		}
		if (super.isNotEmpty(this.acctType)) {
			// 账户类型
			getCustAcctInfoResponseEntityBodyMap.put("acctType", this.acctType);
		}
		if (super.isNotEmpty(this.depositPeriod)) {
			// 存期
			getCustAcctInfoResponseEntityBodyMap.put("depositPeriod", this.depositPeriod);
		}
		if (super.isNotEmpty(this.interesRate)) {
			// 利率
			getCustAcctInfoResponseEntityBodyMap.put("interesRate", this.interesRate);
		}
		return getCustAcctInfoResponseEntityBodyMap;
	}

	/**
	 * @Map报文
	 */
	public void setGetCustAcctInfoResponseEntityMap(Map<String, Object> getCustAcctInfoResponseEntityMap) {

        this.setGetCustAcctInfoResponseEntityHeaderMap((Map<String, Object>) getCustAcctInfoResponseEntityMap.get("header"));
        this.setGetCustAcctInfoResponseEntityBodyMap((Map<String, Object>) getCustAcctInfoResponseEntityMap.get("body"));
	}

	/**
	 * @报文头Map报文
	 */
	public void setGetCustAcctInfoResponseEntityHeaderMap(Map<String, Object> getCustAcctInfoResponseEntityHeaderMap) {

        super.setRespEntityMap(getCustAcctInfoResponseEntityHeaderMap);
	}

	/**
	 * @报文体Map报文
	 */
	public void setGetCustAcctInfoResponseEntityBodyMap(Map<String, Object> getCustAcctInfoResponseEntityBodyMap) {

		// 错误码
		if (super.isNotEmpty(getCustAcctInfoResponseEntityBodyMap.get("errorCode"))) {
			this.errorCode = objToString(getCustAcctInfoResponseEntityBodyMap.get("errorCode"));
		}

		// 错误信息
		if (super.isNotEmpty(getCustAcctInfoResponseEntityBodyMap.get("errorMsg"))) {
			this.errorMsg = objToString(getCustAcctInfoResponseEntityBodyMap.get("errorMsg"));
		}

		// 随机字符串
		if (super.isNotEmpty(getCustAcctInfoResponseEntityBodyMap.get("nonceStr"))) {
			this.nonceStr = objToString(getCustAcctInfoResponseEntityBodyMap.get("nonceStr"));
		}

		// 账号
		if (super.isNotEmpty(getCustAcctInfoResponseEntityBodyMap.get("acctNo"))) {
			this.acctNo = objToString(getCustAcctInfoResponseEntityBodyMap.get("acctNo"));
		}

		// 账户余额
		if (super.isNotEmpty(getCustAcctInfoResponseEntityBodyMap.get("acctBalance"))) {
			this.acctBalance = objToString(getCustAcctInfoResponseEntityBodyMap.get("acctBalance"));
		}

		// 开户行号
		if (super.isNotEmpty(getCustAcctInfoResponseEntityBodyMap.get("openAcctLineNo"))) {
			this.openAcctLineNo = objToString(getCustAcctInfoResponseEntityBodyMap.get("openAcctLineNo"));
		}

		// 开户行名称
		if (super.isNotEmpty(getCustAcctInfoResponseEntityBodyMap.get("openAcctLineName"))) {
			this.openAcctLineName = objToString(getCustAcctInfoResponseEntityBodyMap.get("openAcctLineName"));
		}

		// 开户日期
		if (super.isNotEmpty(getCustAcctInfoResponseEntityBodyMap.get("openAcctDate"))) {
			this.openAcctDate = objToString(getCustAcctInfoResponseEntityBodyMap.get("openAcctDate"));
		}

		// 账户状态
		if (super.isNotEmpty(getCustAcctInfoResponseEntityBodyMap.get("acctStatus"))) {
			this.acctStatus = objToString(getCustAcctInfoResponseEntityBodyMap.get("acctStatus"));
		}

		// 账户类型
		if (super.isNotEmpty(getCustAcctInfoResponseEntityBodyMap.get("acctType"))) {
			this.acctType = objToString(getCustAcctInfoResponseEntityBodyMap.get("acctType"));
		}

		// 存期
		if (super.isNotEmpty(getCustAcctInfoResponseEntityBodyMap.get("depositPeriod"))) {
			this.depositPeriod = objToString(getCustAcctInfoResponseEntityBodyMap.get("depositPeriod"));
		}

		// 利率
		if (super.isNotEmpty(getCustAcctInfoResponseEntityBodyMap.get("interesRate"))) {
			this.interesRate = objToString(getCustAcctInfoResponseEntityBodyMap.get("interesRate"));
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
		if (this.isNotEmpty(this.nonceStr) && this.nonceStr.length() > 32) {
			super.setMessage("该请求参数nonceStr:[" + this.nonceStr + "]超过规定最大长度（32位）！");
			return false;
		}
		return true;
	}

	public String toString() {
		StringBuilder sb = new StringBuilder();
		if(super.isNotEmpty(acctBalance)) {
			sb.append("&acctBalance=" + acctBalance);
		}
		if(super.isNotEmpty(acctNo)) {
			sb.append("&acctNo=" + acctNo);
		}
		if(super.isNotEmpty(acctStatus)) {
			sb.append("&acctStatus=" + acctStatus);
		}
		if(super.isNotEmpty(acctType)) {
			sb.append("&acctType=" + acctType);
		}
		if(super.isNotEmpty(depositPeriod)) {
			sb.append("&depositPeriod=" + depositPeriod);
		}
		if(super.isNotEmpty(errorCode)) {
			sb.append("&errorCode=" + errorCode);
		}
		if(super.isNotEmpty(errorMsg)) {
			sb.append("&errorMsg=" + errorMsg);
		}
		if(super.isNotEmpty(interesRate)) {
			sb.append("&interesRate=" + interesRate);
		}
		if(super.isNotEmpty(nonceStr)) {
			sb.append("&nonceStr=" + nonceStr);
		}
		if(super.isNotEmpty(openAcctDate)) {
			sb.append("&openAcctDate=" + openAcctDate);
		}
		if(super.isNotEmpty(openAcctLineName)) {
			sb.append("&openAcctLineName=" + openAcctLineName);
		}
		if(super.isNotEmpty(openAcctLineNo)) {
			sb.append("&openAcctLineNo=" + openAcctLineNo);
		}
		String value = sb.toString();
		value = value.substring(1);
		return value;
	}

}
