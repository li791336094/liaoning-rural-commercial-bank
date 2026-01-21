package com.cn.lnrcc.mshop.entity.app.cust.mng;

import java.util.HashMap;
import java.util.Map;

import com.cn.lnrcc.mshop.entity.BaseRespEntity;
/** 获取客户营销详情应答报文 */
public class GetCustMarketDetailsResponseEntity extends BaseRespEntity {

	/** 返回状态码 */
	private String errorCode = null;

	/** 业务状态码 */
	private String errorMsg = null;

	/** 随机字符串 */
	private String nonceStr = null;

	/** 交易日期 */
	private String transDate = null;

	/** 交易时间 */
	private String transTime = null;

	/** 营销ID */
	private String marketId = null;

	/** 业务类型 1001-叫号营销 */
	private String serviceType = null;

	/** 营销状态 2-已办理 2以外-未办理 */
	private String marketStatus = null;

	/** 推送话术-营销内容 */
	private String pushScript = null;

	/** 客户等级 0-未评级 1-普通客户 2-金卡客户 3-白金客户 4-钻石客户 */
	private String custGrade = null;

	/** 三个月手机银行交易次数 */
	private String threemsPhoneBankTransCount = null;

	/** 手机银行一年交易次数 */
	private String phoneBankOneYearTransCount = null;

	/** 客户待营销列表 */
	private Object custWaitMarketList = null;

	/**
	 * @return 返回状态码
	 */
	public String getErrorCode() {
		return this.errorCode;
	}

	/**
	 * @param 返回状态码
	 */
	public void setErrorCode(String errorCode) {
		this.errorCode = errorCode;
	}

	/**
	 * @return 业务状态码
	 */
	public String getErrorMsg() {
		return this.errorMsg;
	}

	/**
	 * @param 业务状态码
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
	 * @return 交易日期
	 */
	public String getTransDate() {
		return this.transDate;
	}

	/**
	 * @param 交易日期
	 */
	public void setTransDate(String transDate) {
		this.transDate = transDate;
	}

	/**
	 * @return 交易时间
	 */
	public String getTransTime() {
		return this.transTime;
	}

	/**
	 * @param 交易时间
	 */
	public void setTransTime(String transTime) {
		this.transTime = transTime;
	}

	/**
	 * @return 营销ID
	 */
	public String getMarketId() {
		return this.marketId;
	}

	/**
	 * @param 营销ID
	 */
	public void setMarketId(String marketId) {
		this.marketId = marketId;
	}

	/**
	 * @return 业务类型 1001-叫号营销
	 */
	public String getServiceType() {
		return this.serviceType;
	}

	/**
	 * @param 业务类型 1001-叫号营销
	 */
	public void setServiceType(String serviceType) {
		this.serviceType = serviceType;
	}

	/**
	 * @return 营销状态 2-已办理 2以外-未办理
	 */
	public String getMarketStatus() {
		return this.marketStatus;
	}

	/**
	 * @param 营销状态 2-已办理 2以外-未办理
	 */
	public void setMarketStatus(String marketStatus) {
		this.marketStatus = marketStatus;
	}

	/**
	 * @return 推送话术-营销内容
	 */
	public String getPushScript() {
		return this.pushScript;
	}

	/**
	 * @param 推送话术-营销内容
	 */
	public void setPushScript(String pushScript) {
		this.pushScript = pushScript;
	}

	/**
	 * @return 客户等级 0-未评级 1-普通客户 2-金卡客户 3-白金客户 4-钻石客户
	 */
	public String getCustGrade() {
		return this.custGrade;
	}

	/**
	 * @param 客户等级 0-未评级 1-普通客户 2-金卡客户 3-白金客户 4-钻石客户
	 */
	public void setCustGrade(String custGrade) {
		this.custGrade = custGrade;
	}

	/**
	 * @return 三个月手机银行交易次数
	 */
	public String getThreemsPhoneBankTransCount() {
		return this.threemsPhoneBankTransCount;
	}

	/**
	 * @param 三个月手机银行交易次数
	 */
	public void setThreemsPhoneBankTransCount(String threemsPhoneBankTransCount) {
		this.threemsPhoneBankTransCount = threemsPhoneBankTransCount;
	}

	/**
	 * @return 手机银行一年交易次数
	 */
	public String getPhoneBankOneYearTransCount() {
		return this.phoneBankOneYearTransCount;
	}

	/**
	 * @param 手机银行一年交易次数
	 */
	public void setPhoneBankOneYearTransCount(String phoneBankOneYearTransCount) {
		this.phoneBankOneYearTransCount = phoneBankOneYearTransCount;
	}

	/**
	 * @return 客户待营销列表
	 */
	public Object getCustWaitMarketList() {
		return this.custWaitMarketList;
	}

	/**
	 * @param 客户待营销列表
	 */
	public void setCustWaitMarketList(Object custWaitMarketList) {
		this.custWaitMarketList = custWaitMarketList;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getGetCustMarketDetailsResponseEntityMap() {

		Map<String, Object> getCustMarketDetailsResponseEntityMap = new HashMap<String, Object>();
		getCustMarketDetailsResponseEntityMap.put("header", this.getGetCustMarketDetailsResponseEntityHeaderMap());
		getCustMarketDetailsResponseEntityMap.put("body", this.getGetCustMarketDetailsResponseEntityBodyMap());
		return getCustMarketDetailsResponseEntityMap;
	}

	/**
	 * @返回报文头Map报文格式
	 */
	public Map<String, Object> getGetCustMarketDetailsResponseEntityHeaderMap() {

		return super.getRespEntityMap();
	}

	/**
	 * @返回报文体Map报文格式
	 */
	public Map<String, Object> getGetCustMarketDetailsResponseEntityBodyMap() {

		Map<String, Object> getCustMarketDetailsResponseEntityBodyMap = new HashMap<String, Object>();
		if (super.isNotEmpty(this.errorCode)) {
			// 返回状态码
			getCustMarketDetailsResponseEntityBodyMap.put("errorCode", this.errorCode);
		}
		if (super.isNotEmpty(this.errorMsg)) {
			// 业务状态码
			getCustMarketDetailsResponseEntityBodyMap.put("errorMsg", this.errorMsg);
		}
		if (super.isNotEmpty(this.nonceStr)) {
			// 随机字符串
			getCustMarketDetailsResponseEntityBodyMap.put("nonceStr", this.nonceStr);
		}
		if (super.isNotEmpty(this.transDate)) {
			// 交易日期
			getCustMarketDetailsResponseEntityBodyMap.put("transDate", this.transDate);
		}
		if (super.isNotEmpty(this.transTime)) {
			// 交易时间
			getCustMarketDetailsResponseEntityBodyMap.put("transTime", this.transTime);
		}
		if (super.isNotEmpty(this.marketId)) {
			// 营销ID
			getCustMarketDetailsResponseEntityBodyMap.put("marketId", this.marketId);
		}
		if (super.isNotEmpty(this.serviceType)) {
			// 业务类型 1001叫号营销
			getCustMarketDetailsResponseEntityBodyMap.put("serviceType", this.serviceType);
		}
		if (super.isNotEmpty(this.marketStatus)) {
			// 营销状态 2已办理 2以外未办理
			getCustMarketDetailsResponseEntityBodyMap.put("marketStatus", this.marketStatus);
		}
		if (super.isNotEmpty(this.pushScript)) {
			// 推送话术营销内容
			getCustMarketDetailsResponseEntityBodyMap.put("pushScript", this.pushScript);
		}
		if (super.isNotEmpty(this.custGrade)) {
			// 客户等级 0未评级 1普通客户 2金卡客户 3白金客户 4钻石客户
			getCustMarketDetailsResponseEntityBodyMap.put("custGrade", this.custGrade);
		}
		if (super.isNotEmpty(this.threemsPhoneBankTransCount)) {
			// 三个月手机银行交易次数
			getCustMarketDetailsResponseEntityBodyMap.put("threemsPhoneBankTransCount", this.threemsPhoneBankTransCount);
		}
		if (super.isNotEmpty(this.phoneBankOneYearTransCount)) {
			// 手机银行一年交易次数
			getCustMarketDetailsResponseEntityBodyMap.put("phoneBankOneYearTransCount", this.phoneBankOneYearTransCount);
		}
		if (super.isNotEmpty(this.custWaitMarketList)) {
			// 客户待营销列表
			getCustMarketDetailsResponseEntityBodyMap.put("custWaitMarketList", this.custWaitMarketList);
		}
		return getCustMarketDetailsResponseEntityBodyMap;
	}

	/**
	 * @Map报文
	 */
	public void setGetCustMarketDetailsResponseEntityMap(Map<String, Object> getCustMarketDetailsResponseEntityMap) {

        this.setGetCustMarketDetailsResponseEntityHeaderMap((Map<String, Object>) getCustMarketDetailsResponseEntityMap.get("header"));
        this.setGetCustMarketDetailsResponseEntityBodyMap((Map<String, Object>) getCustMarketDetailsResponseEntityMap.get("body"));
	}

	/**
	 * @报文头Map报文
	 */
	public void setGetCustMarketDetailsResponseEntityHeaderMap(Map<String, Object> getCustMarketDetailsResponseEntityHeaderMap) {

        super.setRespEntityMap(getCustMarketDetailsResponseEntityHeaderMap);
	}

	/**
	 * @报文体Map报文
	 */
	public void setGetCustMarketDetailsResponseEntityBodyMap(Map<String, Object> getCustMarketDetailsResponseEntityBodyMap) {

		// 返回状态码
		if (super.isNotEmpty(getCustMarketDetailsResponseEntityBodyMap.get("errorCode"))) {
			this.errorCode = objToString(getCustMarketDetailsResponseEntityBodyMap.get("errorCode"));
		}

		// 业务状态码
		if (super.isNotEmpty(getCustMarketDetailsResponseEntityBodyMap.get("errorMsg"))) {
			this.errorMsg = objToString(getCustMarketDetailsResponseEntityBodyMap.get("errorMsg"));
		}

		// 随机字符串
		if (super.isNotEmpty(getCustMarketDetailsResponseEntityBodyMap.get("nonceStr"))) {
			this.nonceStr = objToString(getCustMarketDetailsResponseEntityBodyMap.get("nonceStr"));
		}

		// 交易日期
		if (super.isNotEmpty(getCustMarketDetailsResponseEntityBodyMap.get("transDate"))) {
			this.transDate = objToString(getCustMarketDetailsResponseEntityBodyMap.get("transDate"));
		}

		// 交易时间
		if (super.isNotEmpty(getCustMarketDetailsResponseEntityBodyMap.get("transTime"))) {
			this.transTime = objToString(getCustMarketDetailsResponseEntityBodyMap.get("transTime"));
		}

		// 营销ID
		if (super.isNotEmpty(getCustMarketDetailsResponseEntityBodyMap.get("marketId"))) {
			this.marketId = objToString(getCustMarketDetailsResponseEntityBodyMap.get("marketId"));
		}

		// 业务类型 1001叫号营销
		if (super.isNotEmpty(getCustMarketDetailsResponseEntityBodyMap.get("serviceType"))) {
			this.serviceType = objToString(getCustMarketDetailsResponseEntityBodyMap.get("serviceType"));
		}

		// 营销状态 2已办理 2以外未办理
		if (super.isNotEmpty(getCustMarketDetailsResponseEntityBodyMap.get("marketStatus"))) {
			this.marketStatus = objToString(getCustMarketDetailsResponseEntityBodyMap.get("marketStatus"));
		}

		// 推送话术营销内容
		if (super.isNotEmpty(getCustMarketDetailsResponseEntityBodyMap.get("pushScript"))) {
			this.pushScript = objToString(getCustMarketDetailsResponseEntityBodyMap.get("pushScript"));
		}

		// 客户等级 0未评级 1普通客户 2金卡客户 3白金客户 4钻石客户
		if (super.isNotEmpty(getCustMarketDetailsResponseEntityBodyMap.get("custGrade"))) {
			this.custGrade = objToString(getCustMarketDetailsResponseEntityBodyMap.get("custGrade"));
		}

		// 三个月手机银行交易次数
		if (super.isNotEmpty(getCustMarketDetailsResponseEntityBodyMap.get("threemsPhoneBankTransCount"))) {
			this.threemsPhoneBankTransCount = objToString(getCustMarketDetailsResponseEntityBodyMap.get("threemsPhoneBankTransCount"));
		}

		// 手机银行一年交易次数
		if (super.isNotEmpty(getCustMarketDetailsResponseEntityBodyMap.get("phoneBankOneYearTransCount"))) {
			this.phoneBankOneYearTransCount = objToString(getCustMarketDetailsResponseEntityBodyMap.get("phoneBankOneYearTransCount"));
		}

		// 客户待营销列表
		if (super.isNotEmpty(getCustMarketDetailsResponseEntityBodyMap.get("custWaitMarketList"))) {
			this.custWaitMarketList = getCustMarketDetailsResponseEntityBodyMap.get("custWaitMarketList");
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
		if (this.isEmpty(this.transDate)) {
			super.setMessage("该请求参数transDate为空！");
			return false;
		}
		if (this.isEmpty(this.transTime)) {
			super.setMessage("该请求参数transTime为空！");
			return false;
		}
		if (this.isEmpty(this.marketId)) {
			super.setMessage("该请求参数marketId为空！");
			return false;
		}
		if (this.isEmpty(this.serviceType)) {
			super.setMessage("该请求参数serviceType为空！");
			return false;
		}
		if (this.isEmpty(this.marketStatus)) {
			super.setMessage("该请求参数marketStatus为空！");
			return false;
		}
		if (this.isEmpty(this.pushScript)) {
			super.setMessage("该请求参数pushScript为空！");
			return false;
		}
		if (this.isEmpty(this.custGrade)) {
			super.setMessage("该请求参数custGrade为空！");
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
		if (this.isNotEmpty(this.transDate) && this.transDate.length() > 8) {
			super.setMessage("该请求参数transDate:[" + this.transDate + "]超过规定最大长度（8位）！");
			return false;
		}
		if (this.isNotEmpty(this.transTime) && this.transTime.length() > 6) {
			super.setMessage("该请求参数transTime:[" + this.transTime + "]超过规定最大长度（6位）！");
			return false;
		}
		if (this.isNotEmpty(this.marketId) && this.marketId.length() > 40) {
			super.setMessage("该请求参数marketId:[" + this.marketId + "]超过规定最大长度（40位）！");
			return false;
		}
		if (this.isNotEmpty(this.serviceType) && this.serviceType.length() > 10) {
			super.setMessage("该请求参数serviceType:[" + this.serviceType + "]超过规定最大长度（10位）！");
			return false;
		}
		if (this.isNotEmpty(this.marketStatus) && this.marketStatus.length() > 1) {
			super.setMessage("该请求参数marketStatus:[" + this.marketStatus + "]超过规定最大长度（1位）！");
			return false;
		}
		if (this.isNotEmpty(this.pushScript) && this.pushScript.length() > 200) {
			super.setMessage("该请求参数pushScript:[" + this.pushScript + "]超过规定最大长度（200位）！");
			return false;
		}
		if (this.isNotEmpty(this.custGrade) && this.custGrade.length() > 1) {
			super.setMessage("该请求参数custGrade:[" + this.custGrade + "]超过规定最大长度（1位）！");
			return false;
		}
		if (this.isNotEmpty(this.threemsPhoneBankTransCount) && this.threemsPhoneBankTransCount.length() > 10) {
			super.setMessage("该请求参数threemsPhoneBankTransCount:[" + this.threemsPhoneBankTransCount + "]超过规定最大长度（10位）！");
			return false;
		}
		if (this.isNotEmpty(this.phoneBankOneYearTransCount) && this.phoneBankOneYearTransCount.length() > 10) {
			super.setMessage("该请求参数phoneBankOneYearTransCount:[" + this.phoneBankOneYearTransCount + "]超过规定最大长度（10位）！");
			return false;
		}
		return true;
	}

	public String toString() {
		StringBuilder sb = new StringBuilder();
		if(super.isNotEmpty(custGrade)) {
			sb.append("&custGrade=" + custGrade);
		}
		if(super.isNotEmpty(custWaitMarketList)) {
			sb.append("&custWaitMarketList=" + custWaitMarketList);
		}
		if(super.isNotEmpty(errorCode)) {
			sb.append("&errorCode=" + errorCode);
		}
		if(super.isNotEmpty(errorMsg)) {
			sb.append("&errorMsg=" + errorMsg);
		}
		if(super.isNotEmpty(marketId)) {
			sb.append("&marketId=" + marketId);
		}
		if(super.isNotEmpty(marketStatus)) {
			sb.append("&marketStatus=" + marketStatus);
		}
		if(super.isNotEmpty(nonceStr)) {
			sb.append("&nonceStr=" + nonceStr);
		}
		if(super.isNotEmpty(phoneBankOneYearTransCount)) {
			sb.append("&phoneBankOneYearTransCount=" + phoneBankOneYearTransCount);
		}
		if(super.isNotEmpty(pushScript)) {
			sb.append("&pushScript=" + pushScript);
		}
		if(super.isNotEmpty(serviceType)) {
			sb.append("&serviceType=" + serviceType);
		}
		if(super.isNotEmpty(threemsPhoneBankTransCount)) {
			sb.append("&threemsPhoneBankTransCount=" + threemsPhoneBankTransCount);
		}
		if(super.isNotEmpty(transDate)) {
			sb.append("&transDate=" + transDate);
		}
		if(super.isNotEmpty(transTime)) {
			sb.append("&transTime=" + transTime);
		}
		String value = sb.toString();
		value = value.substring(1);
		return value;
	}

}
