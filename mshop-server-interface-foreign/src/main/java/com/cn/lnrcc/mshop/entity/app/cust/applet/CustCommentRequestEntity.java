package com.cn.lnrcc.mshop.entity.app.cust.applet;

import java.util.HashMap;
import java.util.Map;

import com.cn.lnrcc.mshop.entity.BaseReqEntity;
/** 客户评价请求报文 */
public class CustCommentRequestEntity extends BaseReqEntity {

	/** 随机字符串 */
	private String nonceStr = null;

	/** 商户号 */
	private String mchntNo = null;

	/** 客户唯一标识 */
	private String custTokenId = null;

	/** 评价等级 */
	private String commentLevel = null;

	/** 评价内容 */
	private String commentContent = null;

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
	 * @return 评价等级
	 */
	public String getCommentLevel() {
		return this.commentLevel;
	}

	/**
	 * @param 评价等级
	 */
	public void setCommentLevel(String commentLevel) {
		this.commentLevel = commentLevel;
	}

	/**
	 * @return 评价内容
	 */
	public String getCommentContent() {
		return this.commentContent;
	}

	/**
	 * @param 评价内容
	 */
	public void setCommentContent(String commentContent) {
		this.commentContent = commentContent;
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
	public static CustCommentRequestEntity getCustCommentRequestEntity(String appKey, Map<String, Object> mpParam) {
		CustCommentRequestEntity custCommentRequestEntity = new CustCommentRequestEntity();
		custCommentRequestEntity.setAppKey(appKey);
		custCommentRequestEntity.setCustCommentRequestEntityMap(mpParam);
		return custCommentRequestEntity;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getCustCommentRequestEntityMap() {

		Map<String, Object> custCommentRequestEntityMap = new HashMap<String, Object>();
		custCommentRequestEntityMap.put("header", this.getCustCommentRequestEntityHeaderMap());
		custCommentRequestEntityMap.put("body", this.getCustCommentRequestEntityBodyMap());
		return custCommentRequestEntityMap;
	}

	/**
	 * @返回报文头Map报文格式
	 */
	public Map<String, Object> getCustCommentRequestEntityHeaderMap() {

		return super.getReqEntityMap();
	}

	/**
	 * @返回报文体Map报文格式
	 */
	public Map<String, Object> getCustCommentRequestEntityBodyMap() {

		Map<String, Object> custCommentRequestEntityBodyMap = new HashMap<String, Object>();
		if (super.isNotEmpty(this.nonceStr)) {
			// 随机字符串
			custCommentRequestEntityBodyMap.put("nonceStr", this.nonceStr);
		}
		if (super.isNotEmpty(this.mchntNo)) {
			// 商户号
			custCommentRequestEntityBodyMap.put("mchntNo", this.mchntNo);
		}
		if (super.isNotEmpty(this.custTokenId)) {
			// 客户唯一标识
			custCommentRequestEntityBodyMap.put("custTokenId", this.custTokenId);
		}
		if (super.isNotEmpty(this.commentLevel)) {
			// 评价等级
			custCommentRequestEntityBodyMap.put("commentLevel", this.commentLevel);
		}
		if (super.isNotEmpty(this.commentContent)) {
			// 评价内容
			custCommentRequestEntityBodyMap.put("commentContent", this.commentContent);
		}
		if (super.isNotEmpty(this.deviceNum)) {
			// 设备号（用户id）
			custCommentRequestEntityBodyMap.put("deviceNum", this.deviceNum);
		}
		if (super.isNotEmpty(this.tellerNo)) {
			// 坐席柜员号
			custCommentRequestEntityBodyMap.put("tellerNo", this.tellerNo);
		}
		if (super.isNotEmpty(this.tradeCode)) {
			// 交易码
			custCommentRequestEntityBodyMap.put("tradeCode", this.tradeCode);
		}
		return custCommentRequestEntityBodyMap;
	}

	/**
	 * @Map报文
	 */
	public void setCustCommentRequestEntityMap(Map<String, Object> custCommentRequestEntityMap) {

        this.setCustCommentRequestEntityHeaderMap((Map<String, Object>) custCommentRequestEntityMap.get("header"));
        this.setCustCommentRequestEntityBodyMap((Map<String, Object>) custCommentRequestEntityMap.get("body"));
	}

	/**
	 * @报文头Map报文
	 */
	public void setCustCommentRequestEntityHeaderMap(Map<String, Object> custCommentRequestEntityHeaderMap) {

        super.setReqEntityMap(custCommentRequestEntityHeaderMap);
	}

	/**
	 * @报文体Map报文
	 */
	public void setCustCommentRequestEntityBodyMap(Map<String, Object> custCommentRequestEntityBodyMap) {

		// 随机字符串
		if (super.isNotEmpty(custCommentRequestEntityBodyMap.get("nonceStr"))) {
			this.nonceStr = objToString(custCommentRequestEntityBodyMap.get("nonceStr"));
		}

		// 商户号
		if (super.isNotEmpty(custCommentRequestEntityBodyMap.get("mchntNo"))) {
			this.mchntNo = objToString(custCommentRequestEntityBodyMap.get("mchntNo"));
		}

		// 客户唯一标识
		if (super.isNotEmpty(custCommentRequestEntityBodyMap.get("custTokenId"))) {
			this.custTokenId = objToString(custCommentRequestEntityBodyMap.get("custTokenId"));
		}

		// 评价等级
		if (super.isNotEmpty(custCommentRequestEntityBodyMap.get("commentLevel"))) {
			this.commentLevel = objToString(custCommentRequestEntityBodyMap.get("commentLevel"));
		}

		// 评价内容
		if (super.isNotEmpty(custCommentRequestEntityBodyMap.get("commentContent"))) {
			this.commentContent = objToString(custCommentRequestEntityBodyMap.get("commentContent"));
		}

		// 设备号（用户id）
		if (super.isNotEmpty(custCommentRequestEntityBodyMap.get("deviceNum"))) {
			this.deviceNum = objToString(custCommentRequestEntityBodyMap.get("deviceNum"));
		}

		// 坐席柜员号
		if (super.isNotEmpty(custCommentRequestEntityBodyMap.get("tellerNo"))) {
			this.tellerNo = objToString(custCommentRequestEntityBodyMap.get("tellerNo"));
		}

		// 交易码
		if (super.isNotEmpty(custCommentRequestEntityBodyMap.get("tradeCode"))) {
			this.tradeCode = objToString(custCommentRequestEntityBodyMap.get("tradeCode"));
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
		if (this.isNotEmpty(this.commentLevel) && this.commentLevel.length() > 6) {
			super.setMessage("该请求参数commentLevel:[" + this.commentLevel + "]超过规定最大长度（6位）！");
			return false;
		}
		if (this.isNotEmpty(this.commentContent) && this.commentContent.length() > 200) {
			super.setMessage("该请求参数commentContent:[" + this.commentContent + "]超过规定最大长度（200位）！");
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
		if(super.isNotEmpty(commentContent)) {
			sb.append("&commentContent=" + commentContent);
		}
		if(super.isNotEmpty(commentLevel)) {
			sb.append("&commentLevel=" + commentLevel);
		}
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
