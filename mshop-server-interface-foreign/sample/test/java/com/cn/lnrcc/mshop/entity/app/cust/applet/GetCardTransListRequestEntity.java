package com.cn.lnrcc.mshop.entity.app.cust.applet;

import java.util.HashMap;
import java.util.Map;

import com.cn.lnrcc.mshop.entity.BaseReqEntity;
/** 获取卡交易列表请求报文 */
public class GetCardTransListRequestEntity extends BaseReqEntity {

	/** 随机字符串 */
	private String nonceStr = null;

	/** 商户号 */
	private String mchntNo = null;

	/** 客户唯一标识 */
	private String custTokenId = null;

	/** 签约卡号唯一标识 */
	private String cardNoTokenId = null;

	/** 时间段 0-日期 1-本周 2-本月 3-近半年 */
	private String timeSegmt = null;

	/** 开始日期 */
	private String beginDate = null;

	/** 结束日期 */
	private String endDate = null;

	/** 页号 */
	private String pageNo = null;

	/** 页件数 */
	private String pageSize = null;

	/** 安全校验标识 */
	private String secCheckIdent = null;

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
	 * @return 时间段 0-日期 1-本周 2-本月 3-近半年
	 */
	public String getTimeSegmt() {
		return this.timeSegmt;
	}

	/**
	 * @param 时间段 0-日期 1-本周 2-本月 3-近半年
	 */
	public void setTimeSegmt(String timeSegmt) {
		this.timeSegmt = timeSegmt;
	}

	/**
	 * @return 开始日期
	 */
	public String getBeginDate() {
		return this.beginDate;
	}

	/**
	 * @param 开始日期
	 */
	public void setBeginDate(String beginDate) {
		this.beginDate = beginDate;
	}

	/**
	 * @return 结束日期
	 */
	public String getEndDate() {
		return this.endDate;
	}

	/**
	 * @param 结束日期
	 */
	public void setEndDate(String endDate) {
		this.endDate = endDate;
	}

	/**
	 * @return 页号
	 */
	public String getPageNo() {
		return this.pageNo;
	}

	/**
	 * @param 页号
	 */
	public void setPageNo(String pageNo) {
		this.pageNo = pageNo;
	}

	/**
	 * @return 页件数
	 */
	public String getPageSize() {
		return this.pageSize;
	}

	/**
	 * @param 页件数
	 */
	public void setPageSize(String pageSize) {
		this.pageSize = pageSize;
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
	 * 实例化接口
	 * @param mpParam 接收到的Map格式报文
	 */
	public static GetCardTransListRequestEntity getGetCardTransListRequestEntity(String appKey, Map<String, Object> mpParam) {
		GetCardTransListRequestEntity getCardTransListRequestEntity = new GetCardTransListRequestEntity();
		getCardTransListRequestEntity.setAppKey(appKey);
		getCardTransListRequestEntity.setGetCardTransListRequestEntityMap(mpParam);
		return getCardTransListRequestEntity;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getGetCardTransListRequestEntityMap() {

		Map<String, Object> getCardTransListRequestEntityMap = new HashMap<String, Object>();
		getCardTransListRequestEntityMap.put("header", this.getGetCardTransListRequestEntityHeaderMap());
		getCardTransListRequestEntityMap.put("body", this.getGetCardTransListRequestEntityBodyMap());
		return getCardTransListRequestEntityMap;
	}

	/**
	 * @返回报文头Map报文格式
	 */
	public Map<String, Object> getGetCardTransListRequestEntityHeaderMap() {

		return super.getReqEntityMap();
	}

	/**
	 * @返回报文体Map报文格式
	 */
	public Map<String, Object> getGetCardTransListRequestEntityBodyMap() {

		Map<String, Object> getCardTransListRequestEntityBodyMap = new HashMap<String, Object>();
		if (super.isNotEmpty(this.nonceStr)) {
			// 随机字符串
			getCardTransListRequestEntityBodyMap.put("nonceStr", this.nonceStr);
		}
		if (super.isNotEmpty(this.mchntNo)) {
			// 商户号
			getCardTransListRequestEntityBodyMap.put("mchntNo", this.mchntNo);
		}
		if (super.isNotEmpty(this.custTokenId)) {
			// 客户唯一标识
			getCardTransListRequestEntityBodyMap.put("custTokenId", this.custTokenId);
		}
		if (super.isNotEmpty(this.cardNoTokenId)) {
			// 签约卡号唯一标识
			getCardTransListRequestEntityBodyMap.put("cardNoTokenId", this.cardNoTokenId);
		}
		if (super.isNotEmpty(this.timeSegmt)) {
			// 时间段 0日期 1本周 2本月 3近半年
			getCardTransListRequestEntityBodyMap.put("timeSegmt", this.timeSegmt);
		}
		if (super.isNotEmpty(this.beginDate)) {
			// 开始日期
			getCardTransListRequestEntityBodyMap.put("beginDate", this.beginDate);
		}
		if (super.isNotEmpty(this.endDate)) {
			// 结束日期
			getCardTransListRequestEntityBodyMap.put("endDate", this.endDate);
		}
		if (super.isNotEmpty(this.pageNo)) {
			// 页号
			getCardTransListRequestEntityBodyMap.put("pageNo", this.pageNo);
		}
		if (super.isNotEmpty(this.pageSize)) {
			// 页件数
			getCardTransListRequestEntityBodyMap.put("pageSize", this.pageSize);
		}
		if (super.isNotEmpty(this.secCheckIdent)) {
			// 安全校验标识
			getCardTransListRequestEntityBodyMap.put("secCheckIdent", this.secCheckIdent);
		}
		return getCardTransListRequestEntityBodyMap;
	}

	/**
	 * @Map报文
	 */
	public void setGetCardTransListRequestEntityMap(Map<String, Object> getCardTransListRequestEntityMap) {

        this.setGetCardTransListRequestEntityHeaderMap((Map<String, Object>) getCardTransListRequestEntityMap.get("header"));
        this.setGetCardTransListRequestEntityBodyMap((Map<String, Object>) getCardTransListRequestEntityMap.get("body"));
	}

	/**
	 * @报文头Map报文
	 */
	public void setGetCardTransListRequestEntityHeaderMap(Map<String, Object> getCardTransListRequestEntityHeaderMap) {

        super.setReqEntityMap(getCardTransListRequestEntityHeaderMap);
	}

	/**
	 * @报文体Map报文
	 */
	public void setGetCardTransListRequestEntityBodyMap(Map<String, Object> getCardTransListRequestEntityBodyMap) {

		// 随机字符串
		if (super.isNotEmpty(getCardTransListRequestEntityBodyMap.get("nonceStr"))) {
			this.nonceStr = objToString(getCardTransListRequestEntityBodyMap.get("nonceStr"));
		}

		// 商户号
		if (super.isNotEmpty(getCardTransListRequestEntityBodyMap.get("mchntNo"))) {
			this.mchntNo = objToString(getCardTransListRequestEntityBodyMap.get("mchntNo"));
		}

		// 客户唯一标识
		if (super.isNotEmpty(getCardTransListRequestEntityBodyMap.get("custTokenId"))) {
			this.custTokenId = objToString(getCardTransListRequestEntityBodyMap.get("custTokenId"));
		}

		// 签约卡号唯一标识
		if (super.isNotEmpty(getCardTransListRequestEntityBodyMap.get("cardNoTokenId"))) {
			this.cardNoTokenId = objToString(getCardTransListRequestEntityBodyMap.get("cardNoTokenId"));
		}

		// 时间段 0日期 1本周 2本月 3近半年
		if (super.isNotEmpty(getCardTransListRequestEntityBodyMap.get("timeSegmt"))) {
			this.timeSegmt = objToString(getCardTransListRequestEntityBodyMap.get("timeSegmt"));
		}

		// 开始日期
		if (super.isNotEmpty(getCardTransListRequestEntityBodyMap.get("beginDate"))) {
			this.beginDate = objToString(getCardTransListRequestEntityBodyMap.get("beginDate"));
		}

		// 结束日期
		if (super.isNotEmpty(getCardTransListRequestEntityBodyMap.get("endDate"))) {
			this.endDate = objToString(getCardTransListRequestEntityBodyMap.get("endDate"));
		}

		// 页号
		if (super.isNotEmpty(getCardTransListRequestEntityBodyMap.get("pageNo"))) {
			this.pageNo = objToString(getCardTransListRequestEntityBodyMap.get("pageNo"));
		}

		// 页件数
		if (super.isNotEmpty(getCardTransListRequestEntityBodyMap.get("pageSize"))) {
			this.pageSize = objToString(getCardTransListRequestEntityBodyMap.get("pageSize"));
		}

		// 安全校验标识
		if (super.isNotEmpty(getCardTransListRequestEntityBodyMap.get("secCheckIdent"))) {
			this.secCheckIdent = objToString(getCardTransListRequestEntityBodyMap.get("secCheckIdent"));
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
		if (this.isEmpty(this.timeSegmt)) {
			super.setMessage("该请求参数timeSegmt为空！");
			return false;
		}
		if (this.isEmpty(this.pageNo)) {
			super.setMessage("该请求参数pageNo为空！");
			return false;
		}
		if (this.isEmpty(this.pageSize)) {
			super.setMessage("该请求参数pageSize为空！");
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
		if (this.isNotEmpty(this.timeSegmt) && this.timeSegmt.length() > 1) {
			super.setMessage("该请求参数timeSegmt:[" + this.timeSegmt + "]超过规定最大长度（1位）！");
			return false;
		}
		if (this.isNotEmpty(this.beginDate) && this.beginDate.length() > 8) {
			super.setMessage("该请求参数beginDate:[" + this.beginDate + "]超过规定最大长度（8位）！");
			return false;
		}
		if (this.isNotEmpty(this.endDate) && this.endDate.length() > 8) {
			super.setMessage("该请求参数endDate:[" + this.endDate + "]超过规定最大长度（8位）！");
			return false;
		}
		if (this.isNotEmpty(this.pageNo) && this.pageNo.length() > 5) {
			super.setMessage("该请求参数pageNo:[" + this.pageNo + "]超过规定最大长度（5位）！");
			return false;
		}
		if (this.isNotEmpty(this.pageSize) && this.pageSize.length() > 5) {
			super.setMessage("该请求参数pageSize:[" + this.pageSize + "]超过规定最大长度（5位）！");
			return false;
		}
		return true;
	}

	public String toString() {
		StringBuilder sb = new StringBuilder();
		if(super.isNotEmpty(beginDate)) {
			sb.append("&beginDate=" + beginDate);
		}
		if(super.isNotEmpty(cardNoTokenId)) {
			sb.append("&cardNoTokenId=" + cardNoTokenId);
		}
		if(super.isNotEmpty(custTokenId)) {
			sb.append("&custTokenId=" + custTokenId);
		}
		if(super.isNotEmpty(endDate)) {
			sb.append("&endDate=" + endDate);
		}
		if(super.isNotEmpty(mchntNo)) {
			sb.append("&mchntNo=" + mchntNo);
		}
		if(super.isNotEmpty(nonceStr)) {
			sb.append("&nonceStr=" + nonceStr);
		}
		if(super.isNotEmpty(pageNo)) {
			sb.append("&pageNo=" + pageNo);
		}
		if(super.isNotEmpty(pageSize)) {
			sb.append("&pageSize=" + pageSize);
		}
		if(super.isNotEmpty(secCheckIdent)) {
			sb.append("&secCheckIdent=" + secCheckIdent);
		}
		if(super.isNotEmpty(timeSegmt)) {
			sb.append("&timeSegmt=" + timeSegmt);
		}
		String value = sb.toString();
		value = value.substring(1);
		return value;
	}

}
