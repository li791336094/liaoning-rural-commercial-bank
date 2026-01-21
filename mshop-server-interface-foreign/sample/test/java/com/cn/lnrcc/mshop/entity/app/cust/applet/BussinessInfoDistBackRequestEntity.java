package com.cn.lnrcc.mshop.entity.app.cust.applet;

import java.util.HashMap;
import java.util.Map;

import com.cn.lnrcc.mshop.entity.BaseReqEntity;
/** 营业执照信息识别返显请求报文 */
public class BussinessInfoDistBackRequestEntity extends BaseReqEntity {

	/** 随机字符串 */
	private String nonceStr = null;

	/** 商户号 */
	private String mchntNo = null;

	/** 客户唯一标识 */
	private String custTokenId = null;

	/** 营业执照照片（前）-1 */
	private String befBase64_1 = null;

	/** 营业执照照片（前）-2 */
	private String befBase64_2 = null;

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
	 * @return 营业执照照片（前）-1
	 */
	public String getBefBase64_1() {
		return this.befBase64_1;
	}

	/**
	 * @param 营业执照照片（前）-1
	 */
	public void setBefBase64_1(String befBase64_1) {
		this.befBase64_1 = befBase64_1;
	}

	/**
	 * @return 营业执照照片（前）-2
	 */
	public String getBefBase64_2() {
		return this.befBase64_2;
	}

	/**
	 * @param 营业执照照片（前）-2
	 */
	public void setBefBase64_2(String befBase64_2) {
		this.befBase64_2 = befBase64_2;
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
	public static BussinessInfoDistBackRequestEntity getBussinessInfoDistBackRequestEntity(String appKey, Map<String, Object> mpParam) {
		BussinessInfoDistBackRequestEntity bussinessInfoDistBackRequestEntity = new BussinessInfoDistBackRequestEntity();
		bussinessInfoDistBackRequestEntity.setAppKey(appKey);
		bussinessInfoDistBackRequestEntity.setBussinessInfoDistBackRequestEntityMap(mpParam);
		return bussinessInfoDistBackRequestEntity;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getBussinessInfoDistBackRequestEntityMap() {

		Map<String, Object> bussinessInfoDistBackRequestEntityMap = new HashMap<String, Object>();
		bussinessInfoDistBackRequestEntityMap.put("header", this.getBussinessInfoDistBackRequestEntityHeaderMap());
		bussinessInfoDistBackRequestEntityMap.put("body", this.getBussinessInfoDistBackRequestEntityBodyMap());
		return bussinessInfoDistBackRequestEntityMap;
	}

	/**
	 * @返回报文头Map报文格式
	 */
	public Map<String, Object> getBussinessInfoDistBackRequestEntityHeaderMap() {

		return super.getReqEntityMap();
	}

	/**
	 * @返回报文体Map报文格式
	 */
	public Map<String, Object> getBussinessInfoDistBackRequestEntityBodyMap() {

		Map<String, Object> bussinessInfoDistBackRequestEntityBodyMap = new HashMap<String, Object>();
		if (super.isNotEmpty(this.nonceStr)) {
			// 随机字符串
			bussinessInfoDistBackRequestEntityBodyMap.put("nonceStr", this.nonceStr);
		}
		if (super.isNotEmpty(this.mchntNo)) {
			// 商户号
			bussinessInfoDistBackRequestEntityBodyMap.put("mchntNo", this.mchntNo);
		}
		if (super.isNotEmpty(this.custTokenId)) {
			// 客户唯一标识
			bussinessInfoDistBackRequestEntityBodyMap.put("custTokenId", this.custTokenId);
		}
		if (super.isNotEmpty(this.befBase64_1)) {
			// 营业执照照片（前）1
			bussinessInfoDistBackRequestEntityBodyMap.put("befBase64_1", this.befBase64_1);
		}
		if (super.isNotEmpty(this.befBase64_2)) {
			// 营业执照照片（前）2
			bussinessInfoDistBackRequestEntityBodyMap.put("befBase64_2", this.befBase64_2);
		}
		if (super.isNotEmpty(this.deviceNum)) {
			// 设备号（用户id）
			bussinessInfoDistBackRequestEntityBodyMap.put("deviceNum", this.deviceNum);
		}
		if (super.isNotEmpty(this.tellerNo)) {
			// 坐席柜员号
			bussinessInfoDistBackRequestEntityBodyMap.put("tellerNo", this.tellerNo);
		}
		if (super.isNotEmpty(this.tradeCode)) {
			// 交易码
			bussinessInfoDistBackRequestEntityBodyMap.put("tradeCode", this.tradeCode);
		}
		return bussinessInfoDistBackRequestEntityBodyMap;
	}

	/**
	 * @Map报文
	 */
	public void setBussinessInfoDistBackRequestEntityMap(Map<String, Object> bussinessInfoDistBackRequestEntityMap) {

        this.setBussinessInfoDistBackRequestEntityHeaderMap((Map<String, Object>) bussinessInfoDistBackRequestEntityMap.get("header"));
        this.setBussinessInfoDistBackRequestEntityBodyMap((Map<String, Object>) bussinessInfoDistBackRequestEntityMap.get("body"));
	}

	/**
	 * @报文头Map报文
	 */
	public void setBussinessInfoDistBackRequestEntityHeaderMap(Map<String, Object> bussinessInfoDistBackRequestEntityHeaderMap) {

        super.setReqEntityMap(bussinessInfoDistBackRequestEntityHeaderMap);
	}

	/**
	 * @报文体Map报文
	 */
	public void setBussinessInfoDistBackRequestEntityBodyMap(Map<String, Object> bussinessInfoDistBackRequestEntityBodyMap) {

		// 随机字符串
		if (super.isNotEmpty(bussinessInfoDistBackRequestEntityBodyMap.get("nonceStr"))) {
			this.nonceStr = objToString(bussinessInfoDistBackRequestEntityBodyMap.get("nonceStr"));
		}

		// 商户号
		if (super.isNotEmpty(bussinessInfoDistBackRequestEntityBodyMap.get("mchntNo"))) {
			this.mchntNo = objToString(bussinessInfoDistBackRequestEntityBodyMap.get("mchntNo"));
		}

		// 客户唯一标识
		if (super.isNotEmpty(bussinessInfoDistBackRequestEntityBodyMap.get("custTokenId"))) {
			this.custTokenId = objToString(bussinessInfoDistBackRequestEntityBodyMap.get("custTokenId"));
		}

		// 营业执照照片（前）1
		if (super.isNotEmpty(bussinessInfoDistBackRequestEntityBodyMap.get("befBase64_1"))) {
			this.befBase64_1 = objToString(bussinessInfoDistBackRequestEntityBodyMap.get("befBase64_1"));
		}

		// 营业执照照片（前）2
		if (super.isNotEmpty(bussinessInfoDistBackRequestEntityBodyMap.get("befBase64_2"))) {
			this.befBase64_2 = objToString(bussinessInfoDistBackRequestEntityBodyMap.get("befBase64_2"));
		}

		// 设备号（用户id）
		if (super.isNotEmpty(bussinessInfoDistBackRequestEntityBodyMap.get("deviceNum"))) {
			this.deviceNum = objToString(bussinessInfoDistBackRequestEntityBodyMap.get("deviceNum"));
		}

		// 坐席柜员号
		if (super.isNotEmpty(bussinessInfoDistBackRequestEntityBodyMap.get("tellerNo"))) {
			this.tellerNo = objToString(bussinessInfoDistBackRequestEntityBodyMap.get("tellerNo"));
		}

		// 交易码
		if (super.isNotEmpty(bussinessInfoDistBackRequestEntityBodyMap.get("tradeCode"))) {
			this.tradeCode = objToString(bussinessInfoDistBackRequestEntityBodyMap.get("tradeCode"));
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
		if (this.isEmpty(this.befBase64_2)) {
			super.setMessage("该请求参数befBase64_2为空！");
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
		if (this.isNotEmpty(this.befBase64_2) && this.befBase64_2.length() > 400000) {
			super.setMessage("该请求参数befBase64_2:[" + this.befBase64_2 + "]超过规定最大长度（400000位）！");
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
		if(super.isNotEmpty(befBase64_2)) {
			sb.append("&befBase64_2=" + befBase64_2);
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
