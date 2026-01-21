package com.cn.lnrcc.mshop.entity.app.cust.applet;

import java.util.HashMap;
import java.util.Map;

import com.cn.lnrcc.mshop.entity.BaseRespEntity;
/** 获取本地渠道定期存款详情数据应答报文 */
public class GetLocalChannelRegularDepositParticularDataResponseEntity extends BaseRespEntity {

	/** 错误码 */
	private String errorCode = null;

	/** 错误信息 */
	private String errorMsg = null;

	/** 随机字符串 */
	private String nonceStr = null;

	/** 存期 */
	private String depositPeriod = null;

	/** 客户账号 */
	private String term_acct_no = null;

	/** 子账户序号 */
	private String term_acct_serno = null;

	/** 到期日期 */
	private String expire_date = null;

	/** 产品代码 */
	private String prod_code = null;

	/** 利率 */
	private String rate = null;

	/** 账户余额 */
	private String balance = null;

	/** 起息日期 */
	private String open_date = null;

	/** 产品名称 */
	private String prod_name = null;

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
	 * @return 客户账号
	 */
	public String getTerm_acct_no() {
		return this.term_acct_no;
	}

	/**
	 * @param 客户账号
	 */
	public void setTerm_acct_no(String term_acct_no) {
		this.term_acct_no = term_acct_no;
	}

	/**
	 * @return 子账户序号
	 */
	public String getTerm_acct_serno() {
		return this.term_acct_serno;
	}

	/**
	 * @param 子账户序号
	 */
	public void setTerm_acct_serno(String term_acct_serno) {
		this.term_acct_serno = term_acct_serno;
	}

	/**
	 * @return 到期日期
	 */
	public String getExpire_date() {
		return this.expire_date;
	}

	/**
	 * @param 到期日期
	 */
	public void setExpire_date(String expire_date) {
		this.expire_date = expire_date;
	}

	/**
	 * @return 产品代码
	 */
	public String getProd_code() {
		return this.prod_code;
	}

	/**
	 * @param 产品代码
	 */
	public void setProd_code(String prod_code) {
		this.prod_code = prod_code;
	}

	/**
	 * @return 利率
	 */
	public String getRate() {
		return this.rate;
	}

	/**
	 * @param 利率
	 */
	public void setRate(String rate) {
		this.rate = rate;
	}

	/**
	 * @return 账户余额
	 */
	public String getBalance() {
		return this.balance;
	}

	/**
	 * @param 账户余额
	 */
	public void setBalance(String balance) {
		this.balance = balance;
	}

	/**
	 * @return 起息日期
	 */
	public String getOpen_date() {
		return this.open_date;
	}

	/**
	 * @param 起息日期
	 */
	public void setOpen_date(String open_date) {
		this.open_date = open_date;
	}

	/**
	 * @return 产品名称
	 */
	public String getProd_name() {
		return this.prod_name;
	}

	/**
	 * @param 产品名称
	 */
	public void setProd_name(String prod_name) {
		this.prod_name = prod_name;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getGetLocalChannelRegularDepositParticularDataResponseEntityMap() {

		Map<String, Object> getLocalChannelRegularDepositParticularDataResponseEntityMap = new HashMap<String, Object>();
		getLocalChannelRegularDepositParticularDataResponseEntityMap.put("header", this.getGetLocalChannelRegularDepositParticularDataResponseEntityHeaderMap());
		getLocalChannelRegularDepositParticularDataResponseEntityMap.put("body", this.getGetLocalChannelRegularDepositParticularDataResponseEntityBodyMap());
		return getLocalChannelRegularDepositParticularDataResponseEntityMap;
	}

	/**
	 * @返回报文头Map报文格式
	 */
	public Map<String, Object> getGetLocalChannelRegularDepositParticularDataResponseEntityHeaderMap() {

		return super.getRespEntityMap();
	}

	/**
	 * @返回报文体Map报文格式
	 */
	public Map<String, Object> getGetLocalChannelRegularDepositParticularDataResponseEntityBodyMap() {

		Map<String, Object> getLocalChannelRegularDepositParticularDataResponseEntityBodyMap = new HashMap<String, Object>();
		if (super.isNotEmpty(this.errorCode)) {
			// 错误码
			getLocalChannelRegularDepositParticularDataResponseEntityBodyMap.put("errorCode", this.errorCode);
		}
		if (super.isNotEmpty(this.errorMsg)) {
			// 错误信息
			getLocalChannelRegularDepositParticularDataResponseEntityBodyMap.put("errorMsg", this.errorMsg);
		}
		if (super.isNotEmpty(this.nonceStr)) {
			// 随机字符串
			getLocalChannelRegularDepositParticularDataResponseEntityBodyMap.put("nonceStr", this.nonceStr);
		}
		if (super.isNotEmpty(this.depositPeriod)) {
			// 存期
			getLocalChannelRegularDepositParticularDataResponseEntityBodyMap.put("depositPeriod", this.depositPeriod);
		}
		if (super.isNotEmpty(this.term_acct_no)) {
			// 客户账号
			getLocalChannelRegularDepositParticularDataResponseEntityBodyMap.put("term_acct_no", this.term_acct_no);
		}
		if (super.isNotEmpty(this.term_acct_serno)) {
			// 子账户序号
			getLocalChannelRegularDepositParticularDataResponseEntityBodyMap.put("term_acct_serno", this.term_acct_serno);
		}
		if (super.isNotEmpty(this.expire_date)) {
			// 到期日期
			getLocalChannelRegularDepositParticularDataResponseEntityBodyMap.put("expire_date", this.expire_date);
		}
		if (super.isNotEmpty(this.prod_code)) {
			// 产品代码
			getLocalChannelRegularDepositParticularDataResponseEntityBodyMap.put("prod_code", this.prod_code);
		}
		if (super.isNotEmpty(this.rate)) {
			// 利率
			getLocalChannelRegularDepositParticularDataResponseEntityBodyMap.put("rate", this.rate);
		}
		if (super.isNotEmpty(this.balance)) {
			// 账户余额
			getLocalChannelRegularDepositParticularDataResponseEntityBodyMap.put("balance", this.balance);
		}
		if (super.isNotEmpty(this.open_date)) {
			// 起息日期
			getLocalChannelRegularDepositParticularDataResponseEntityBodyMap.put("open_date", this.open_date);
		}
		if (super.isNotEmpty(this.prod_name)) {
			// 产品名称
			getLocalChannelRegularDepositParticularDataResponseEntityBodyMap.put("prod_name", this.prod_name);
		}
		return getLocalChannelRegularDepositParticularDataResponseEntityBodyMap;
	}

	/**
	 * @Map报文
	 */
	public void setGetLocalChannelRegularDepositParticularDataResponseEntityMap(Map<String, Object> getLocalChannelRegularDepositParticularDataResponseEntityMap) {

        this.setGetLocalChannelRegularDepositParticularDataResponseEntityHeaderMap((Map<String, Object>) getLocalChannelRegularDepositParticularDataResponseEntityMap.get("header"));
        this.setGetLocalChannelRegularDepositParticularDataResponseEntityBodyMap((Map<String, Object>) getLocalChannelRegularDepositParticularDataResponseEntityMap.get("body"));
	}

	/**
	 * @报文头Map报文
	 */
	public void setGetLocalChannelRegularDepositParticularDataResponseEntityHeaderMap(Map<String, Object> getLocalChannelRegularDepositParticularDataResponseEntityHeaderMap) {

        super.setRespEntityMap(getLocalChannelRegularDepositParticularDataResponseEntityHeaderMap);
	}

	/**
	 * @报文体Map报文
	 */
	public void setGetLocalChannelRegularDepositParticularDataResponseEntityBodyMap(Map<String, Object> getLocalChannelRegularDepositParticularDataResponseEntityBodyMap) {

		// 错误码
		if (super.isNotEmpty(getLocalChannelRegularDepositParticularDataResponseEntityBodyMap.get("errorCode"))) {
			this.errorCode = objToString(getLocalChannelRegularDepositParticularDataResponseEntityBodyMap.get("errorCode"));
		}

		// 错误信息
		if (super.isNotEmpty(getLocalChannelRegularDepositParticularDataResponseEntityBodyMap.get("errorMsg"))) {
			this.errorMsg = objToString(getLocalChannelRegularDepositParticularDataResponseEntityBodyMap.get("errorMsg"));
		}

		// 随机字符串
		if (super.isNotEmpty(getLocalChannelRegularDepositParticularDataResponseEntityBodyMap.get("nonceStr"))) {
			this.nonceStr = objToString(getLocalChannelRegularDepositParticularDataResponseEntityBodyMap.get("nonceStr"));
		}

		// 存期
		if (super.isNotEmpty(getLocalChannelRegularDepositParticularDataResponseEntityBodyMap.get("depositPeriod"))) {
			this.depositPeriod = objToString(getLocalChannelRegularDepositParticularDataResponseEntityBodyMap.get("depositPeriod"));
		}

		// 客户账号
		if (super.isNotEmpty(getLocalChannelRegularDepositParticularDataResponseEntityBodyMap.get("term_acct_no"))) {
			this.term_acct_no = objToString(getLocalChannelRegularDepositParticularDataResponseEntityBodyMap.get("term_acct_no"));
		}

		// 子账户序号
		if (super.isNotEmpty(getLocalChannelRegularDepositParticularDataResponseEntityBodyMap.get("term_acct_serno"))) {
			this.term_acct_serno = objToString(getLocalChannelRegularDepositParticularDataResponseEntityBodyMap.get("term_acct_serno"));
		}

		// 到期日期
		if (super.isNotEmpty(getLocalChannelRegularDepositParticularDataResponseEntityBodyMap.get("expire_date"))) {
			this.expire_date = objToString(getLocalChannelRegularDepositParticularDataResponseEntityBodyMap.get("expire_date"));
		}

		// 产品代码
		if (super.isNotEmpty(getLocalChannelRegularDepositParticularDataResponseEntityBodyMap.get("prod_code"))) {
			this.prod_code = objToString(getLocalChannelRegularDepositParticularDataResponseEntityBodyMap.get("prod_code"));
		}

		// 利率
		if (super.isNotEmpty(getLocalChannelRegularDepositParticularDataResponseEntityBodyMap.get("rate"))) {
			this.rate = objToString(getLocalChannelRegularDepositParticularDataResponseEntityBodyMap.get("rate"));
		}

		// 账户余额
		if (super.isNotEmpty(getLocalChannelRegularDepositParticularDataResponseEntityBodyMap.get("balance"))) {
			this.balance = objToString(getLocalChannelRegularDepositParticularDataResponseEntityBodyMap.get("balance"));
		}

		// 起息日期
		if (super.isNotEmpty(getLocalChannelRegularDepositParticularDataResponseEntityBodyMap.get("open_date"))) {
			this.open_date = objToString(getLocalChannelRegularDepositParticularDataResponseEntityBodyMap.get("open_date"));
		}

		// 产品名称
		if (super.isNotEmpty(getLocalChannelRegularDepositParticularDataResponseEntityBodyMap.get("prod_name"))) {
			this.prod_name = objToString(getLocalChannelRegularDepositParticularDataResponseEntityBodyMap.get("prod_name"));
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
		if (this.isEmpty(this.depositPeriod)) {
			super.setMessage("该请求参数depositPeriod为空！");
			return false;
		}
		if (this.isEmpty(this.term_acct_no)) {
			super.setMessage("该请求参数term_acct_no为空！");
			return false;
		}
		if (this.isEmpty(this.term_acct_serno)) {
			super.setMessage("该请求参数term_acct_serno为空！");
			return false;
		}
		if (this.isEmpty(this.expire_date)) {
			super.setMessage("该请求参数expire_date为空！");
			return false;
		}
		if (this.isEmpty(this.prod_code)) {
			super.setMessage("该请求参数prod_code为空！");
			return false;
		}
		if (this.isEmpty(this.rate)) {
			super.setMessage("该请求参数rate为空！");
			return false;
		}
		if (this.isEmpty(this.balance)) {
			super.setMessage("该请求参数balance为空！");
			return false;
		}
		if (this.isEmpty(this.open_date)) {
			super.setMessage("该请求参数open_date为空！");
			return false;
		}
		if (this.isEmpty(this.prod_name)) {
			super.setMessage("该请求参数prod_name为空！");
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
		if (this.isNotEmpty(this.depositPeriod) && this.depositPeriod.length() > 50) {
			super.setMessage("该请求参数depositPeriod:[" + this.depositPeriod + "]超过规定最大长度（50位）！");
			return false;
		}
		if (this.isNotEmpty(this.term_acct_no) && this.term_acct_no.length() > 50) {
			super.setMessage("该请求参数term_acct_no:[" + this.term_acct_no + "]超过规定最大长度（50位）！");
			return false;
		}
		if (this.isNotEmpty(this.term_acct_serno) && this.term_acct_serno.length() > 50) {
			super.setMessage("该请求参数term_acct_serno:[" + this.term_acct_serno + "]超过规定最大长度（50位）！");
			return false;
		}
		if (this.isNotEmpty(this.expire_date) && this.expire_date.length() > 20) {
			super.setMessage("该请求参数expire_date:[" + this.expire_date + "]超过规定最大长度（20位）！");
			return false;
		}
		if (this.isNotEmpty(this.prod_code) && this.prod_code.length() > 50) {
			super.setMessage("该请求参数prod_code:[" + this.prod_code + "]超过规定最大长度（50位）！");
			return false;
		}
		if (this.isNotEmpty(this.rate) && this.rate.length() > 20) {
			super.setMessage("该请求参数rate:[" + this.rate + "]超过规定最大长度（20位）！");
			return false;
		}
		if (this.isNotEmpty(this.balance) && this.balance.length() > 20) {
			super.setMessage("该请求参数balance:[" + this.balance + "]超过规定最大长度（20位）！");
			return false;
		}
		if (this.isNotEmpty(this.open_date) && this.open_date.length() > 20) {
			super.setMessage("该请求参数open_date:[" + this.open_date + "]超过规定最大长度（20位）！");
			return false;
		}
		if (this.isNotEmpty(this.prod_name) && this.prod_name.length() > 50) {
			super.setMessage("该请求参数prod_name:[" + this.prod_name + "]超过规定最大长度（50位）！");
			return false;
		}
		return true;
	}

	public String toString() {
		StringBuilder sb = new StringBuilder();
		if(super.isNotEmpty(balance)) {
			sb.append("&balance=" + balance);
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
		if(super.isNotEmpty(expire_date)) {
			sb.append("&expire_date=" + expire_date);
		}
		if(super.isNotEmpty(nonceStr)) {
			sb.append("&nonceStr=" + nonceStr);
		}
		if(super.isNotEmpty(open_date)) {
			sb.append("&open_date=" + open_date);
		}
		if(super.isNotEmpty(prod_code)) {
			sb.append("&prod_code=" + prod_code);
		}
		if(super.isNotEmpty(prod_name)) {
			sb.append("&prod_name=" + prod_name);
		}
		if(super.isNotEmpty(rate)) {
			sb.append("&rate=" + rate);
		}
		if(super.isNotEmpty(term_acct_no)) {
			sb.append("&term_acct_no=" + term_acct_no);
		}
		if(super.isNotEmpty(term_acct_serno)) {
			sb.append("&term_acct_serno=" + term_acct_serno);
		}
		String value = sb.toString();
		value = value.substring(1);
		return value;
	}

}
