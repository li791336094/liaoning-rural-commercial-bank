package com.cn.lnrcc.mshop.entity.app.cust.applet;

import java.util.HashMap;
import java.util.Map;

import com.cn.lnrcc.mshop.entity.BaseReqEntity;
/** 账号信息确认请求报文 */
public class AccnoAffirmRequestEntity extends BaseReqEntity {

	/** 随机字符串 */
	private String nonceStr = null;

	/** 商户号 */
	private String mchntNo = null;

	/** 客户唯一标识 */
	private String custTokenId = null;

	/** 账号 */
	private String accno = null;

	/** 子账户序号 */
	private String subAccno = null;

	/** 账户类型 */
	private String accType = null;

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
	 * @return 账号
	 */
	public String getAccno() {
		return this.accno;
	}

	/**
	 * @param 账号
	 */
	public void setAccno(String accno) {
		this.accno = accno;
	}

	/**
	 * @return 子账户序号
	 */
	public String getSubAccno() {
		return this.subAccno;
	}

	/**
	 * @param 子账户序号
	 */
	public void setSubAccno(String subAccno) {
		this.subAccno = subAccno;
	}

	/**
	 * @return 账户类型
	 */
	public String getAccType() {
		return this.accType;
	}

	/**
	 * @param 账户类型
	 */
	public void setAccType(String accType) {
		this.accType = accType;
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
	public static AccnoAffirmRequestEntity getAccnoAffirmRequestEntity(String appKey, Map<String, Object> mpParam) {
		AccnoAffirmRequestEntity accnoAffirmRequestEntity = new AccnoAffirmRequestEntity();
		accnoAffirmRequestEntity.setAppKey(appKey);
		accnoAffirmRequestEntity.setAccnoAffirmRequestEntityMap(mpParam);
		return accnoAffirmRequestEntity;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getAccnoAffirmRequestEntityMap() {

		Map<String, Object> accnoAffirmRequestEntityMap = new HashMap<String, Object>();
		accnoAffirmRequestEntityMap.put("header", this.getAccnoAffirmRequestEntityHeaderMap());
		accnoAffirmRequestEntityMap.put("body", this.getAccnoAffirmRequestEntityBodyMap());
		return accnoAffirmRequestEntityMap;
	}

	/**
	 * @返回报文头Map报文格式
	 */
	public Map<String, Object> getAccnoAffirmRequestEntityHeaderMap() {

		return super.getReqEntityMap();
	}

	/**
	 * @返回报文体Map报文格式
	 */
	public Map<String, Object> getAccnoAffirmRequestEntityBodyMap() {

		Map<String, Object> accnoAffirmRequestEntityBodyMap = new HashMap<String, Object>();
		if (super.isNotEmpty(this.nonceStr)) {
			// 随机字符串
			accnoAffirmRequestEntityBodyMap.put("nonceStr", this.nonceStr);
		}
		if (super.isNotEmpty(this.mchntNo)) {
			// 商户号
			accnoAffirmRequestEntityBodyMap.put("mchntNo", this.mchntNo);
		}
		if (super.isNotEmpty(this.custTokenId)) {
			// 客户唯一标识
			accnoAffirmRequestEntityBodyMap.put("custTokenId", this.custTokenId);
		}
		if (super.isNotEmpty(this.accno)) {
			// 账号
			accnoAffirmRequestEntityBodyMap.put("accno", this.accno);
		}
		if (super.isNotEmpty(this.subAccno)) {
			// 子账户序号
			accnoAffirmRequestEntityBodyMap.put("subAccno", this.subAccno);
		}
		if (super.isNotEmpty(this.accType)) {
			// 账户类型
			accnoAffirmRequestEntityBodyMap.put("accType", this.accType);
		}
		if (super.isNotEmpty(this.deviceNum)) {
			// 设备号（用户id）
			accnoAffirmRequestEntityBodyMap.put("deviceNum", this.deviceNum);
		}
		if (super.isNotEmpty(this.tellerNo)) {
			// 坐席柜员号
			accnoAffirmRequestEntityBodyMap.put("tellerNo", this.tellerNo);
		}
		if (super.isNotEmpty(this.tradeCode)) {
			// 交易码
			accnoAffirmRequestEntityBodyMap.put("tradeCode", this.tradeCode);
		}
		return accnoAffirmRequestEntityBodyMap;
	}

	/**
	 * @Map报文
	 */
	public void setAccnoAffirmRequestEntityMap(Map<String, Object> accnoAffirmRequestEntityMap) {

        this.setAccnoAffirmRequestEntityHeaderMap((Map<String, Object>) accnoAffirmRequestEntityMap.get("header"));
        this.setAccnoAffirmRequestEntityBodyMap((Map<String, Object>) accnoAffirmRequestEntityMap.get("body"));
	}

	/**
	 * @报文头Map报文
	 */
	public void setAccnoAffirmRequestEntityHeaderMap(Map<String, Object> accnoAffirmRequestEntityHeaderMap) {

        super.setReqEntityMap(accnoAffirmRequestEntityHeaderMap);
	}

	/**
	 * @报文体Map报文
	 */
	public void setAccnoAffirmRequestEntityBodyMap(Map<String, Object> accnoAffirmRequestEntityBodyMap) {

		// 随机字符串
		if (super.isNotEmpty(accnoAffirmRequestEntityBodyMap.get("nonceStr"))) {
			this.nonceStr = objToString(accnoAffirmRequestEntityBodyMap.get("nonceStr"));
		}

		// 商户号
		if (super.isNotEmpty(accnoAffirmRequestEntityBodyMap.get("mchntNo"))) {
			this.mchntNo = objToString(accnoAffirmRequestEntityBodyMap.get("mchntNo"));
		}

		// 客户唯一标识
		if (super.isNotEmpty(accnoAffirmRequestEntityBodyMap.get("custTokenId"))) {
			this.custTokenId = objToString(accnoAffirmRequestEntityBodyMap.get("custTokenId"));
		}

		// 账号
		if (super.isNotEmpty(accnoAffirmRequestEntityBodyMap.get("accno"))) {
			this.accno = objToString(accnoAffirmRequestEntityBodyMap.get("accno"));
		}

		// 子账户序号
		if (super.isNotEmpty(accnoAffirmRequestEntityBodyMap.get("subAccno"))) {
			this.subAccno = objToString(accnoAffirmRequestEntityBodyMap.get("subAccno"));
		}

		// 账户类型
		if (super.isNotEmpty(accnoAffirmRequestEntityBodyMap.get("accType"))) {
			this.accType = objToString(accnoAffirmRequestEntityBodyMap.get("accType"));
		}

		// 设备号（用户id）
		if (super.isNotEmpty(accnoAffirmRequestEntityBodyMap.get("deviceNum"))) {
			this.deviceNum = objToString(accnoAffirmRequestEntityBodyMap.get("deviceNum"));
		}

		// 坐席柜员号
		if (super.isNotEmpty(accnoAffirmRequestEntityBodyMap.get("tellerNo"))) {
			this.tellerNo = objToString(accnoAffirmRequestEntityBodyMap.get("tellerNo"));
		}

		// 交易码
		if (super.isNotEmpty(accnoAffirmRequestEntityBodyMap.get("tradeCode"))) {
			this.tradeCode = objToString(accnoAffirmRequestEntityBodyMap.get("tradeCode"));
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
		if (this.isEmpty(this.accno)) {
			super.setMessage("该请求参数accno为空！");
			return false;
		}
		if (this.isEmpty(this.subAccno)) {
			super.setMessage("该请求参数subAccno为空！");
			return false;
		}
		if (this.isEmpty(this.accType)) {
			super.setMessage("该请求参数accType为空！");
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
		if (this.isNotEmpty(this.accno) && this.accno.length() > 30) {
			super.setMessage("该请求参数accno:[" + this.accno + "]超过规定最大长度（30位）！");
			return false;
		}
		if (this.isNotEmpty(this.subAccno) && this.subAccno.length() > 10) {
			super.setMessage("该请求参数subAccno:[" + this.subAccno + "]超过规定最大长度（10位）！");
			return false;
		}
		if (this.isNotEmpty(this.accType) && this.accType.length() > 20) {
			super.setMessage("该请求参数accType:[" + this.accType + "]超过规定最大长度（20位）！");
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
		if(super.isNotEmpty(accType)) {
			sb.append("&accType=" + accType);
		}
		if(super.isNotEmpty(accno)) {
			sb.append("&accno=" + accno);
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
		if(super.isNotEmpty(subAccno)) {
			sb.append("&subAccno=" + subAccno);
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
