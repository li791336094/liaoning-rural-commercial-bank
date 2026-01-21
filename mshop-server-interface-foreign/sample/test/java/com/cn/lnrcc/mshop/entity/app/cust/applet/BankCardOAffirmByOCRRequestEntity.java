package com.cn.lnrcc.mshop.entity.app.cust.applet;

import java.util.HashMap;
import java.util.Map;

import com.cn.lnrcc.mshop.entity.BaseReqEntity;
/** 银行卡OCR识别信息确认请求报文 */
public class BankCardOAffirmByOCRRequestEntity extends BaseReqEntity {

	/** 随机字符串 */
	private String nonceStr = null;

	/** 商户号 */
	private String mchntNo = null;

	/** 客户唯一标识 */
	private String custTokenId = null;

	/** 银行卡照片（前）-1 */
	private String befBase64_1 = null;

	/** 银行卡照片（前）-2 */
	private String befBase65_2 = null;

	/** 银行卡卡号 */
	private String cardNo = null;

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
	 * @return 银行卡照片（前）-1
	 */
	public String getBefBase64_1() {
		return this.befBase64_1;
	}

	/**
	 * @param 银行卡照片（前）-1
	 */
	public void setBefBase64_1(String befBase64_1) {
		this.befBase64_1 = befBase64_1;
	}

	/**
	 * @return 银行卡照片（前）-2
	 */
	public String getBefBase65_2() {
		return this.befBase65_2;
	}

	/**
	 * @param 银行卡照片（前）-2
	 */
	public void setBefBase65_2(String befBase65_2) {
		this.befBase65_2 = befBase65_2;
	}

	/**
	 * @return 银行卡卡号
	 */
	public String getCardNo() {
		return this.cardNo;
	}

	/**
	 * @param 银行卡卡号
	 */
	public void setCardNo(String cardNo) {
		this.cardNo = cardNo;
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
	public static BankCardOAffirmByOCRRequestEntity getBankCardOAffirmByOCRRequestEntity(String appKey, Map<String, Object> mpParam) {
		BankCardOAffirmByOCRRequestEntity bankCardOAffirmByOCRRequestEntity = new BankCardOAffirmByOCRRequestEntity();
		bankCardOAffirmByOCRRequestEntity.setAppKey(appKey);
		bankCardOAffirmByOCRRequestEntity.setBankCardOAffirmByOCRRequestEntityMap(mpParam);
		return bankCardOAffirmByOCRRequestEntity;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getBankCardOAffirmByOCRRequestEntityMap() {

		Map<String, Object> bankCardOAffirmByOCRRequestEntityMap = new HashMap<String, Object>();
		bankCardOAffirmByOCRRequestEntityMap.put("header", this.getBankCardOAffirmByOCRRequestEntityHeaderMap());
		bankCardOAffirmByOCRRequestEntityMap.put("body", this.getBankCardOAffirmByOCRRequestEntityBodyMap());
		return bankCardOAffirmByOCRRequestEntityMap;
	}

	/**
	 * @返回报文头Map报文格式
	 */
	public Map<String, Object> getBankCardOAffirmByOCRRequestEntityHeaderMap() {

		return super.getReqEntityMap();
	}

	/**
	 * @返回报文体Map报文格式
	 */
	public Map<String, Object> getBankCardOAffirmByOCRRequestEntityBodyMap() {

		Map<String, Object> bankCardOAffirmByOCRRequestEntityBodyMap = new HashMap<String, Object>();
		if (super.isNotEmpty(this.nonceStr)) {
			// 随机字符串
			bankCardOAffirmByOCRRequestEntityBodyMap.put("nonceStr", this.nonceStr);
		}
		if (super.isNotEmpty(this.mchntNo)) {
			// 商户号
			bankCardOAffirmByOCRRequestEntityBodyMap.put("mchntNo", this.mchntNo);
		}
		if (super.isNotEmpty(this.custTokenId)) {
			// 客户唯一标识
			bankCardOAffirmByOCRRequestEntityBodyMap.put("custTokenId", this.custTokenId);
		}
		if (super.isNotEmpty(this.befBase64_1)) {
			// 银行卡照片（前）1
			bankCardOAffirmByOCRRequestEntityBodyMap.put("befBase64_1", this.befBase64_1);
		}
		if (super.isNotEmpty(this.befBase65_2)) {
			// 银行卡照片（前）2
			bankCardOAffirmByOCRRequestEntityBodyMap.put("befBase65_2", this.befBase65_2);
		}
		if (super.isNotEmpty(this.cardNo)) {
			// 银行卡卡号
			bankCardOAffirmByOCRRequestEntityBodyMap.put("cardNo", this.cardNo);
		}
		if (super.isNotEmpty(this.deviceNum)) {
			// 设备号（用户id）
			bankCardOAffirmByOCRRequestEntityBodyMap.put("deviceNum", this.deviceNum);
		}
		if (super.isNotEmpty(this.tellerNo)) {
			// 坐席柜员号
			bankCardOAffirmByOCRRequestEntityBodyMap.put("tellerNo", this.tellerNo);
		}
		if (super.isNotEmpty(this.tradeCode)) {
			// 交易码
			bankCardOAffirmByOCRRequestEntityBodyMap.put("tradeCode", this.tradeCode);
		}
		return bankCardOAffirmByOCRRequestEntityBodyMap;
	}

	/**
	 * @Map报文
	 */
	public void setBankCardOAffirmByOCRRequestEntityMap(Map<String, Object> bankCardOAffirmByOCRRequestEntityMap) {

        this.setBankCardOAffirmByOCRRequestEntityHeaderMap((Map<String, Object>) bankCardOAffirmByOCRRequestEntityMap.get("header"));
        this.setBankCardOAffirmByOCRRequestEntityBodyMap((Map<String, Object>) bankCardOAffirmByOCRRequestEntityMap.get("body"));
	}

	/**
	 * @报文头Map报文
	 */
	public void setBankCardOAffirmByOCRRequestEntityHeaderMap(Map<String, Object> bankCardOAffirmByOCRRequestEntityHeaderMap) {

        super.setReqEntityMap(bankCardOAffirmByOCRRequestEntityHeaderMap);
	}

	/**
	 * @报文体Map报文
	 */
	public void setBankCardOAffirmByOCRRequestEntityBodyMap(Map<String, Object> bankCardOAffirmByOCRRequestEntityBodyMap) {

		// 随机字符串
		if (super.isNotEmpty(bankCardOAffirmByOCRRequestEntityBodyMap.get("nonceStr"))) {
			this.nonceStr = objToString(bankCardOAffirmByOCRRequestEntityBodyMap.get("nonceStr"));
		}

		// 商户号
		if (super.isNotEmpty(bankCardOAffirmByOCRRequestEntityBodyMap.get("mchntNo"))) {
			this.mchntNo = objToString(bankCardOAffirmByOCRRequestEntityBodyMap.get("mchntNo"));
		}

		// 客户唯一标识
		if (super.isNotEmpty(bankCardOAffirmByOCRRequestEntityBodyMap.get("custTokenId"))) {
			this.custTokenId = objToString(bankCardOAffirmByOCRRequestEntityBodyMap.get("custTokenId"));
		}

		// 银行卡照片（前）1
		if (super.isNotEmpty(bankCardOAffirmByOCRRequestEntityBodyMap.get("befBase64_1"))) {
			this.befBase64_1 = objToString(bankCardOAffirmByOCRRequestEntityBodyMap.get("befBase64_1"));
		}

		// 银行卡照片（前）2
		if (super.isNotEmpty(bankCardOAffirmByOCRRequestEntityBodyMap.get("befBase65_2"))) {
			this.befBase65_2 = objToString(bankCardOAffirmByOCRRequestEntityBodyMap.get("befBase65_2"));
		}

		// 银行卡卡号
		if (super.isNotEmpty(bankCardOAffirmByOCRRequestEntityBodyMap.get("cardNo"))) {
			this.cardNo = objToString(bankCardOAffirmByOCRRequestEntityBodyMap.get("cardNo"));
		}

		// 设备号（用户id）
		if (super.isNotEmpty(bankCardOAffirmByOCRRequestEntityBodyMap.get("deviceNum"))) {
			this.deviceNum = objToString(bankCardOAffirmByOCRRequestEntityBodyMap.get("deviceNum"));
		}

		// 坐席柜员号
		if (super.isNotEmpty(bankCardOAffirmByOCRRequestEntityBodyMap.get("tellerNo"))) {
			this.tellerNo = objToString(bankCardOAffirmByOCRRequestEntityBodyMap.get("tellerNo"));
		}

		// 交易码
		if (super.isNotEmpty(bankCardOAffirmByOCRRequestEntityBodyMap.get("tradeCode"))) {
			this.tradeCode = objToString(bankCardOAffirmByOCRRequestEntityBodyMap.get("tradeCode"));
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
		if (this.isEmpty(this.befBase64_1)) {
			super.setMessage("该请求参数befBase64_1为空！");
			return false;
		}
		if (this.isEmpty(this.befBase65_2)) {
			super.setMessage("该请求参数befBase65_2为空！");
			return false;
		}
		if (this.isEmpty(this.cardNo)) {
			super.setMessage("该请求参数cardNo为空！");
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
		if (this.isNotEmpty(this.befBase64_1) && this.befBase64_1.length() > 5000) {
			super.setMessage("该请求参数befBase64_1:[" + this.befBase64_1 + "]超过规定最大长度（5000位）！");
			return false;
		}
		if (this.isNotEmpty(this.befBase65_2) && this.befBase65_2.length() > 2000000) {
			super.setMessage("该请求参数befBase65_2:[" + this.befBase65_2 + "]超过规定最大长度（2000000位）！");
			return false;
		}
		if (this.isNotEmpty(this.cardNo) && this.cardNo.length() > 32) {
			super.setMessage("该请求参数cardNo:[" + this.cardNo + "]超过规定最大长度（32位）！");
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
		if(super.isNotEmpty(befBase64_1)) {
			sb.append("&befBase64_1=" + befBase64_1);
		}
		if(super.isNotEmpty(befBase65_2)) {
			sb.append("&befBase65_2=" + befBase65_2);
		}
		if(super.isNotEmpty(cardNo)) {
			sb.append("&cardNo=" + cardNo);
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
