package com.cn.lnrcc.mshop.entity.app.cust.applet;

import java.util.HashMap;
import java.util.Map;

import com.cn.lnrcc.mshop.entity.BaseReqEntity;
/** 获取信用卡账单明细列表请求报文 */
public class GetCreditCardBillDetailedListRequestEntity extends BaseReqEntity {

	/** 随机字符串 */
	private String nonceStr = null;

	/** 商户号 */
	private String mchntNo = null;

	/** 客户唯一标识 */
	private String custTokenId = null;

	/** 签约卡号唯一标识 */
	private String cardNoTokenId = null;

	/** 安全校验标识 */
	private String secCheckIdent = null;

	/** 账单年月 */
	private String billYearMonth = null;

	/** 翻页标志 */
	private String pagingMark = null;

	/** 入账日期 */
	private String entryDate = null;

	/** 记录日期 */
	private String recordDate = null;

	/** 消费时间 */
	private String conTime = null;

	/** 交易流水号 */
	private String transSeqNo = null;

	/** 网点机构 */
	private String outletsOrg = null;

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
	 * @return 签约卡号唯一标识
	 */
	public String getCardNoTokenId() {
		return this.cardNoTokenId;
	}

	/**
	 * @param 签约卡号唯一标识
	 */
	public void setCardNoTokenId(String cardNoTokenId) {
		this.cardNoTokenId = cardNoTokenId;
	}

	/**
	 * @return 安全校验标识
	 */
	public String getSecCheckIdent() {
		return this.secCheckIdent;
	}

	/**
	 * @param 安全校验标识
	 */
	public void setSecCheckIdent(String secCheckIdent) {
		this.secCheckIdent = secCheckIdent;
	}

	/**
	 * @return 账单年月
	 */
	public String getBillYearMonth() {
		return this.billYearMonth;
	}

	/**
	 * @param 账单年月
	 */
	public void setBillYearMonth(String billYearMonth) {
		this.billYearMonth = billYearMonth;
	}

	/**
	 * @return 翻页标志
	 */
	public String getPagingMark() {
		return this.pagingMark;
	}

	/**
	 * @param 翻页标志
	 */
	public void setPagingMark(String pagingMark) {
		this.pagingMark = pagingMark;
	}

	/**
	 * @return 入账日期
	 */
	public String getEntryDate() {
		return this.entryDate;
	}

	/**
	 * @param 入账日期
	 */
	public void setEntryDate(String entryDate) {
		this.entryDate = entryDate;
	}

	/**
	 * @return 记录日期
	 */
	public String getRecordDate() {
		return this.recordDate;
	}

	/**
	 * @param 记录日期
	 */
	public void setRecordDate(String recordDate) {
		this.recordDate = recordDate;
	}

	/**
	 * @return 消费时间
	 */
	public String getConTime() {
		return this.conTime;
	}

	/**
	 * @param 消费时间
	 */
	public void setConTime(String conTime) {
		this.conTime = conTime;
	}

	/**
	 * @return 交易流水号
	 */
	public String getTransSeqNo() {
		return this.transSeqNo;
	}

	/**
	 * @param 交易流水号
	 */
	public void setTransSeqNo(String transSeqNo) {
		this.transSeqNo = transSeqNo;
	}

	/**
	 * @return 网点机构
	 */
	public String getOutletsOrg() {
		return this.outletsOrg;
	}

	/**
	 * @param 网点机构
	 */
	public void setOutletsOrg(String outletsOrg) {
		this.outletsOrg = outletsOrg;
	}

	/**
	 * 实例化接口
	 * @param mpParam 接收到的Map格式报文
	 */
	public static GetCreditCardBillDetailedListRequestEntity getGetCreditCardBillDetailedListRequestEntity(String appKey, Map<String, Object> mpParam) {
		GetCreditCardBillDetailedListRequestEntity getCreditCardBillDetailedListRequestEntity = new GetCreditCardBillDetailedListRequestEntity();
		getCreditCardBillDetailedListRequestEntity.setAppKey(appKey);
		getCreditCardBillDetailedListRequestEntity.setGetCreditCardBillDetailedListRequestEntityMap(mpParam);
		return getCreditCardBillDetailedListRequestEntity;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getGetCreditCardBillDetailedListRequestEntityMap() {

		Map<String, Object> getCreditCardBillDetailedListRequestEntityMap = new HashMap<String, Object>();
		getCreditCardBillDetailedListRequestEntityMap.put("header", this.getGetCreditCardBillDetailedListRequestEntityHeaderMap());
		getCreditCardBillDetailedListRequestEntityMap.put("body", this.getGetCreditCardBillDetailedListRequestEntityBodyMap());
		return getCreditCardBillDetailedListRequestEntityMap;
	}

	/**
	 * @返回报文头Map报文格式
	 */
	public Map<String, Object> getGetCreditCardBillDetailedListRequestEntityHeaderMap() {

		return super.getReqEntityMap();
	}

	/**
	 * @返回报文体Map报文格式
	 */
	public Map<String, Object> getGetCreditCardBillDetailedListRequestEntityBodyMap() {

		Map<String, Object> getCreditCardBillDetailedListRequestEntityBodyMap = new HashMap<String, Object>();
		if (super.isNotEmpty(this.nonceStr)) {
			// 随机字符串
			getCreditCardBillDetailedListRequestEntityBodyMap.put("nonceStr", this.nonceStr);
		}
		if (super.isNotEmpty(this.mchntNo)) {
			// 商户号
			getCreditCardBillDetailedListRequestEntityBodyMap.put("mchntNo", this.mchntNo);
		}
		if (super.isNotEmpty(this.custTokenId)) {
			// 客户唯一标识
			getCreditCardBillDetailedListRequestEntityBodyMap.put("custTokenId", this.custTokenId);
		}
		if (super.isNotEmpty(this.cardNoTokenId)) {
			// 签约卡号唯一标识
			getCreditCardBillDetailedListRequestEntityBodyMap.put("cardNoTokenId", this.cardNoTokenId);
		}
		if (super.isNotEmpty(this.secCheckIdent)) {
			// 安全校验标识
			getCreditCardBillDetailedListRequestEntityBodyMap.put("secCheckIdent", this.secCheckIdent);
		}
		if (super.isNotEmpty(this.billYearMonth)) {
			// 账单年月
			getCreditCardBillDetailedListRequestEntityBodyMap.put("billYearMonth", this.billYearMonth);
		}
		if (super.isNotEmpty(this.pagingMark)) {
			// 翻页标志
			getCreditCardBillDetailedListRequestEntityBodyMap.put("pagingMark", this.pagingMark);
		}
		if (super.isNotEmpty(this.entryDate)) {
			// 入账日期
			getCreditCardBillDetailedListRequestEntityBodyMap.put("entryDate", this.entryDate);
		}
		if (super.isNotEmpty(this.recordDate)) {
			// 记录日期
			getCreditCardBillDetailedListRequestEntityBodyMap.put("recordDate", this.recordDate);
		}
		if (super.isNotEmpty(this.conTime)) {
			// 消费时间
			getCreditCardBillDetailedListRequestEntityBodyMap.put("conTime", this.conTime);
		}
		if (super.isNotEmpty(this.transSeqNo)) {
			// 交易流水号
			getCreditCardBillDetailedListRequestEntityBodyMap.put("transSeqNo", this.transSeqNo);
		}
		if (super.isNotEmpty(this.outletsOrg)) {
			// 网点机构
			getCreditCardBillDetailedListRequestEntityBodyMap.put("outletsOrg", this.outletsOrg);
		}
		return getCreditCardBillDetailedListRequestEntityBodyMap;
	}

	/**
	 * @Map报文
	 */
	public void setGetCreditCardBillDetailedListRequestEntityMap(Map<String, Object> getCreditCardBillDetailedListRequestEntityMap) {

        this.setGetCreditCardBillDetailedListRequestEntityHeaderMap((Map<String, Object>) getCreditCardBillDetailedListRequestEntityMap.get("header"));
        this.setGetCreditCardBillDetailedListRequestEntityBodyMap((Map<String, Object>) getCreditCardBillDetailedListRequestEntityMap.get("body"));
	}

	/**
	 * @报文头Map报文
	 */
	public void setGetCreditCardBillDetailedListRequestEntityHeaderMap(Map<String, Object> getCreditCardBillDetailedListRequestEntityHeaderMap) {

        super.setReqEntityMap(getCreditCardBillDetailedListRequestEntityHeaderMap);
	}

	/**
	 * @报文体Map报文
	 */
	public void setGetCreditCardBillDetailedListRequestEntityBodyMap(Map<String, Object> getCreditCardBillDetailedListRequestEntityBodyMap) {

		// 随机字符串
		if (super.isNotEmpty(getCreditCardBillDetailedListRequestEntityBodyMap.get("nonceStr"))) {
			this.nonceStr = objToString(getCreditCardBillDetailedListRequestEntityBodyMap.get("nonceStr"));
		}

		// 商户号
		if (super.isNotEmpty(getCreditCardBillDetailedListRequestEntityBodyMap.get("mchntNo"))) {
			this.mchntNo = objToString(getCreditCardBillDetailedListRequestEntityBodyMap.get("mchntNo"));
		}

		// 客户唯一标识
		if (super.isNotEmpty(getCreditCardBillDetailedListRequestEntityBodyMap.get("custTokenId"))) {
			this.custTokenId = objToString(getCreditCardBillDetailedListRequestEntityBodyMap.get("custTokenId"));
		}

		// 签约卡号唯一标识
		if (super.isNotEmpty(getCreditCardBillDetailedListRequestEntityBodyMap.get("cardNoTokenId"))) {
			this.cardNoTokenId = objToString(getCreditCardBillDetailedListRequestEntityBodyMap.get("cardNoTokenId"));
		}

		// 安全校验标识
		if (super.isNotEmpty(getCreditCardBillDetailedListRequestEntityBodyMap.get("secCheckIdent"))) {
			this.secCheckIdent = objToString(getCreditCardBillDetailedListRequestEntityBodyMap.get("secCheckIdent"));
		}

		// 账单年月
		if (super.isNotEmpty(getCreditCardBillDetailedListRequestEntityBodyMap.get("billYearMonth"))) {
			this.billYearMonth = objToString(getCreditCardBillDetailedListRequestEntityBodyMap.get("billYearMonth"));
		}

		// 翻页标志
		if (super.isNotEmpty(getCreditCardBillDetailedListRequestEntityBodyMap.get("pagingMark"))) {
			this.pagingMark = objToString(getCreditCardBillDetailedListRequestEntityBodyMap.get("pagingMark"));
		}

		// 入账日期
		if (super.isNotEmpty(getCreditCardBillDetailedListRequestEntityBodyMap.get("entryDate"))) {
			this.entryDate = objToString(getCreditCardBillDetailedListRequestEntityBodyMap.get("entryDate"));
		}

		// 记录日期
		if (super.isNotEmpty(getCreditCardBillDetailedListRequestEntityBodyMap.get("recordDate"))) {
			this.recordDate = objToString(getCreditCardBillDetailedListRequestEntityBodyMap.get("recordDate"));
		}

		// 消费时间
		if (super.isNotEmpty(getCreditCardBillDetailedListRequestEntityBodyMap.get("conTime"))) {
			this.conTime = objToString(getCreditCardBillDetailedListRequestEntityBodyMap.get("conTime"));
		}

		// 交易流水号
		if (super.isNotEmpty(getCreditCardBillDetailedListRequestEntityBodyMap.get("transSeqNo"))) {
			this.transSeqNo = objToString(getCreditCardBillDetailedListRequestEntityBodyMap.get("transSeqNo"));
		}

		// 网点机构
		if (super.isNotEmpty(getCreditCardBillDetailedListRequestEntityBodyMap.get("outletsOrg"))) {
			this.outletsOrg = objToString(getCreditCardBillDetailedListRequestEntityBodyMap.get("outletsOrg"));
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
		if (this.isEmpty(this.cardNoTokenId)) {
			super.setMessage("该请求参数cardNoTokenId为空！");
			return false;
		}
		if (this.isEmpty(this.secCheckIdent)) {
			super.setMessage("该请求参数secCheckIdent为空！");
			return false;
		}
		if (this.isEmpty(this.billYearMonth)) {
			super.setMessage("该请求参数billYearMonth为空！");
			return false;
		}
		if (this.isEmpty(this.pagingMark)) {
			super.setMessage("该请求参数pagingMark为空！");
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
		if (this.isNotEmpty(this.billYearMonth) && this.billYearMonth.length() > 6) {
			super.setMessage("该请求参数billYearMonth:[" + this.billYearMonth + "]超过规定最大长度（6位）！");
			return false;
		}
		if (this.isNotEmpty(this.pagingMark) && this.pagingMark.length() > 1) {
			super.setMessage("该请求参数pagingMark:[" + this.pagingMark + "]超过规定最大长度（1位）！");
			return false;
		}
		if (this.isNotEmpty(this.entryDate) && this.entryDate.length() > 8) {
			super.setMessage("该请求参数entryDate:[" + this.entryDate + "]超过规定最大长度（8位）！");
			return false;
		}
		if (this.isNotEmpty(this.recordDate) && this.recordDate.length() > 8) {
			super.setMessage("该请求参数recordDate:[" + this.recordDate + "]超过规定最大长度（8位）！");
			return false;
		}
		if (this.isNotEmpty(this.conTime) && this.conTime.length() > 8) {
			super.setMessage("该请求参数conTime:[" + this.conTime + "]超过规定最大长度（8位）！");
			return false;
		}
		if (this.isNotEmpty(this.transSeqNo) && this.transSeqNo.length() > 6) {
			super.setMessage("该请求参数transSeqNo:[" + this.transSeqNo + "]超过规定最大长度（6位）！");
			return false;
		}
		if (this.isNotEmpty(this.outletsOrg) && this.outletsOrg.length() > 15) {
			super.setMessage("该请求参数outletsOrg:[" + this.outletsOrg + "]超过规定最大长度（15位）！");
			return false;
		}
		return true;
	}

	public String toString() {
		StringBuilder sb = new StringBuilder();
		if(super.isNotEmpty(billYearMonth)) {
			sb.append("&billYearMonth=" + billYearMonth);
		}
		if(super.isNotEmpty(cardNoTokenId)) {
			sb.append("&cardNoTokenId=" + cardNoTokenId);
		}
		if(super.isNotEmpty(conTime)) {
			sb.append("&conTime=" + conTime);
		}
		if(super.isNotEmpty(custTokenId)) {
			sb.append("&custTokenId=" + custTokenId);
		}
		if(super.isNotEmpty(entryDate)) {
			sb.append("&entryDate=" + entryDate);
		}
		if(super.isNotEmpty(mchntNo)) {
			sb.append("&mchntNo=" + mchntNo);
		}
		if(super.isNotEmpty(nonceStr)) {
			sb.append("&nonceStr=" + nonceStr);
		}
		if(super.isNotEmpty(outletsOrg)) {
			sb.append("&outletsOrg=" + outletsOrg);
		}
		if(super.isNotEmpty(pagingMark)) {
			sb.append("&pagingMark=" + pagingMark);
		}
		if(super.isNotEmpty(recordDate)) {
			sb.append("&recordDate=" + recordDate);
		}
		if(super.isNotEmpty(secCheckIdent)) {
			sb.append("&secCheckIdent=" + secCheckIdent);
		}
		if(super.isNotEmpty(transSeqNo)) {
			sb.append("&transSeqNo=" + transSeqNo);
		}
		String value = sb.toString();
		value = value.substring(1);
		return value;
	}

}
