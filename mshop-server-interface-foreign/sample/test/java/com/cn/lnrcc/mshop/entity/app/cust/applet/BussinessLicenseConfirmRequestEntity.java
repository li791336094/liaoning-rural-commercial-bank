package com.cn.lnrcc.mshop.entity.app.cust.applet;

import java.util.HashMap;
import java.util.Map;

import com.cn.lnrcc.mshop.entity.BaseReqEntity;
/** 营业执照信息确认请求报文 */
public class BussinessLicenseConfirmRequestEntity extends BaseReqEntity {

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

	/** 统一社会信用代码 */
	private String registNo = null;

	/** 证照编号 */
	private String certifyNo = null;

	/** 企业名称 */
	private String firmName = null;

	/** 类型 */
	private String busiType = null;

	/** 住所 */
	private String residence = null;

	/** 法定代表人 */
	private String legalRep = null;

	/** 注册资本 */
	private String registCapital = null;

	/** 成立日期 */
	private String estabDate = null;

	/** 营业期限 */
	private String durationOper = null;

	/** 经营范围 */
	private String busiScope = null;

	/** 登记机关 */
	private String registOrg = null;

	/** 发证日期 */
	private String certifyDate = null;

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
	 * @return 统一社会信用代码
	 */
	public String getRegistNo() {
		return this.registNo;
	}

	/**
	 * @param 统一社会信用代码
	 */
	public void setRegistNo(String registNo) {
		this.registNo = registNo;
	}

	/**
	 * @return 证照编号
	 */
	public String getCertifyNo() {
		return this.certifyNo;
	}

	/**
	 * @param 证照编号
	 */
	public void setCertifyNo(String certifyNo) {
		this.certifyNo = certifyNo;
	}

	/**
	 * @return 企业名称
	 */
	public String getFirmName() {
		return this.firmName;
	}

	/**
	 * @param 企业名称
	 */
	public void setFirmName(String firmName) {
		this.firmName = firmName;
	}

	/**
	 * @return 类型
	 */
	public String getBusiType() {
		return this.busiType;
	}

	/**
	 * @param 类型
	 */
	public void setBusiType(String busiType) {
		this.busiType = busiType;
	}

	/**
	 * @return 住所
	 */
	public String getResidence() {
		return this.residence;
	}

	/**
	 * @param 住所
	 */
	public void setResidence(String residence) {
		this.residence = residence;
	}

	/**
	 * @return 法定代表人
	 */
	public String getLegalRep() {
		return this.legalRep;
	}

	/**
	 * @param 法定代表人
	 */
	public void setLegalRep(String legalRep) {
		this.legalRep = legalRep;
	}

	/**
	 * @return 注册资本
	 */
	public String getRegistCapital() {
		return this.registCapital;
	}

	/**
	 * @param 注册资本
	 */
	public void setRegistCapital(String registCapital) {
		this.registCapital = registCapital;
	}

	/**
	 * @return 成立日期
	 */
	public String getEstabDate() {
		return this.estabDate;
	}

	/**
	 * @param 成立日期
	 */
	public void setEstabDate(String estabDate) {
		this.estabDate = estabDate;
	}

	/**
	 * @return 营业期限
	 */
	public String getDurationOper() {
		return this.durationOper;
	}

	/**
	 * @param 营业期限
	 */
	public void setDurationOper(String durationOper) {
		this.durationOper = durationOper;
	}

	/**
	 * @return 经营范围
	 */
	public String getBusiScope() {
		return this.busiScope;
	}

	/**
	 * @param 经营范围
	 */
	public void setBusiScope(String busiScope) {
		this.busiScope = busiScope;
	}

	/**
	 * @return 登记机关
	 */
	public String getRegistOrg() {
		return this.registOrg;
	}

	/**
	 * @param 登记机关
	 */
	public void setRegistOrg(String registOrg) {
		this.registOrg = registOrg;
	}

	/**
	 * @return 发证日期
	 */
	public String getCertifyDate() {
		return this.certifyDate;
	}

	/**
	 * @param 发证日期
	 */
	public void setCertifyDate(String certifyDate) {
		this.certifyDate = certifyDate;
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
	public static BussinessLicenseConfirmRequestEntity getBussinessLicenseConfirmRequestEntity(String appKey, Map<String, Object> mpParam) {
		BussinessLicenseConfirmRequestEntity bussinessLicenseConfirmRequestEntity = new BussinessLicenseConfirmRequestEntity();
		bussinessLicenseConfirmRequestEntity.setAppKey(appKey);
		bussinessLicenseConfirmRequestEntity.setBussinessLicenseConfirmRequestEntityMap(mpParam);
		return bussinessLicenseConfirmRequestEntity;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getBussinessLicenseConfirmRequestEntityMap() {

		Map<String, Object> bussinessLicenseConfirmRequestEntityMap = new HashMap<String, Object>();
		bussinessLicenseConfirmRequestEntityMap.put("header", this.getBussinessLicenseConfirmRequestEntityHeaderMap());
		bussinessLicenseConfirmRequestEntityMap.put("body", this.getBussinessLicenseConfirmRequestEntityBodyMap());
		return bussinessLicenseConfirmRequestEntityMap;
	}

	/**
	 * @返回报文头Map报文格式
	 */
	public Map<String, Object> getBussinessLicenseConfirmRequestEntityHeaderMap() {

		return super.getReqEntityMap();
	}

	/**
	 * @返回报文体Map报文格式
	 */
	public Map<String, Object> getBussinessLicenseConfirmRequestEntityBodyMap() {

		Map<String, Object> bussinessLicenseConfirmRequestEntityBodyMap = new HashMap<String, Object>();
		if (super.isNotEmpty(this.nonceStr)) {
			// 随机字符串
			bussinessLicenseConfirmRequestEntityBodyMap.put("nonceStr", this.nonceStr);
		}
		if (super.isNotEmpty(this.mchntNo)) {
			// 商户号
			bussinessLicenseConfirmRequestEntityBodyMap.put("mchntNo", this.mchntNo);
		}
		if (super.isNotEmpty(this.custTokenId)) {
			// 客户唯一标识
			bussinessLicenseConfirmRequestEntityBodyMap.put("custTokenId", this.custTokenId);
		}
		if (super.isNotEmpty(this.befBase64_1)) {
			// 营业执照照片（前）1
			bussinessLicenseConfirmRequestEntityBodyMap.put("befBase64_1", this.befBase64_1);
		}
		if (super.isNotEmpty(this.befBase64_2)) {
			// 营业执照照片（前）2
			bussinessLicenseConfirmRequestEntityBodyMap.put("befBase64_2", this.befBase64_2);
		}
		if (super.isNotEmpty(this.registNo)) {
			// 统一社会信用代码
			bussinessLicenseConfirmRequestEntityBodyMap.put("registNo", this.registNo);
		}
		if (super.isNotEmpty(this.certifyNo)) {
			// 证照编号
			bussinessLicenseConfirmRequestEntityBodyMap.put("certifyNo", this.certifyNo);
		}
		if (super.isNotEmpty(this.firmName)) {
			// 企业名称
			bussinessLicenseConfirmRequestEntityBodyMap.put("firmName", this.firmName);
		}
		if (super.isNotEmpty(this.busiType)) {
			// 类型
			bussinessLicenseConfirmRequestEntityBodyMap.put("busiType", this.busiType);
		}
		if (super.isNotEmpty(this.residence)) {
			// 住所
			bussinessLicenseConfirmRequestEntityBodyMap.put("residence", this.residence);
		}
		if (super.isNotEmpty(this.legalRep)) {
			// 法定代表人
			bussinessLicenseConfirmRequestEntityBodyMap.put("legalRep", this.legalRep);
		}
		if (super.isNotEmpty(this.registCapital)) {
			// 注册资本
			bussinessLicenseConfirmRequestEntityBodyMap.put("registCapital", this.registCapital);
		}
		if (super.isNotEmpty(this.estabDate)) {
			// 成立日期
			bussinessLicenseConfirmRequestEntityBodyMap.put("estabDate", this.estabDate);
		}
		if (super.isNotEmpty(this.durationOper)) {
			// 营业期限
			bussinessLicenseConfirmRequestEntityBodyMap.put("durationOper", this.durationOper);
		}
		if (super.isNotEmpty(this.busiScope)) {
			// 经营范围
			bussinessLicenseConfirmRequestEntityBodyMap.put("busiScope", this.busiScope);
		}
		if (super.isNotEmpty(this.registOrg)) {
			// 登记机关
			bussinessLicenseConfirmRequestEntityBodyMap.put("registOrg", this.registOrg);
		}
		if (super.isNotEmpty(this.certifyDate)) {
			// 发证日期
			bussinessLicenseConfirmRequestEntityBodyMap.put("certifyDate", this.certifyDate);
		}
		if (super.isNotEmpty(this.deviceNum)) {
			// 设备号（用户id）
			bussinessLicenseConfirmRequestEntityBodyMap.put("deviceNum", this.deviceNum);
		}
		if (super.isNotEmpty(this.tellerNo)) {
			// 坐席柜员号
			bussinessLicenseConfirmRequestEntityBodyMap.put("tellerNo", this.tellerNo);
		}
		if (super.isNotEmpty(this.tradeCode)) {
			// 交易码
			bussinessLicenseConfirmRequestEntityBodyMap.put("tradeCode", this.tradeCode);
		}
		return bussinessLicenseConfirmRequestEntityBodyMap;
	}

	/**
	 * @Map报文
	 */
	public void setBussinessLicenseConfirmRequestEntityMap(Map<String, Object> bussinessLicenseConfirmRequestEntityMap) {

        this.setBussinessLicenseConfirmRequestEntityHeaderMap((Map<String, Object>) bussinessLicenseConfirmRequestEntityMap.get("header"));
        this.setBussinessLicenseConfirmRequestEntityBodyMap((Map<String, Object>) bussinessLicenseConfirmRequestEntityMap.get("body"));
	}

	/**
	 * @报文头Map报文
	 */
	public void setBussinessLicenseConfirmRequestEntityHeaderMap(Map<String, Object> bussinessLicenseConfirmRequestEntityHeaderMap) {

        super.setReqEntityMap(bussinessLicenseConfirmRequestEntityHeaderMap);
	}

	/**
	 * @报文体Map报文
	 */
	public void setBussinessLicenseConfirmRequestEntityBodyMap(Map<String, Object> bussinessLicenseConfirmRequestEntityBodyMap) {

		// 随机字符串
		if (super.isNotEmpty(bussinessLicenseConfirmRequestEntityBodyMap.get("nonceStr"))) {
			this.nonceStr = objToString(bussinessLicenseConfirmRequestEntityBodyMap.get("nonceStr"));
		}

		// 商户号
		if (super.isNotEmpty(bussinessLicenseConfirmRequestEntityBodyMap.get("mchntNo"))) {
			this.mchntNo = objToString(bussinessLicenseConfirmRequestEntityBodyMap.get("mchntNo"));
		}

		// 客户唯一标识
		if (super.isNotEmpty(bussinessLicenseConfirmRequestEntityBodyMap.get("custTokenId"))) {
			this.custTokenId = objToString(bussinessLicenseConfirmRequestEntityBodyMap.get("custTokenId"));
		}

		// 营业执照照片（前）1
		if (super.isNotEmpty(bussinessLicenseConfirmRequestEntityBodyMap.get("befBase64_1"))) {
			this.befBase64_1 = objToString(bussinessLicenseConfirmRequestEntityBodyMap.get("befBase64_1"));
		}

		// 营业执照照片（前）2
		if (super.isNotEmpty(bussinessLicenseConfirmRequestEntityBodyMap.get("befBase64_2"))) {
			this.befBase64_2 = objToString(bussinessLicenseConfirmRequestEntityBodyMap.get("befBase64_2"));
		}

		// 统一社会信用代码
		if (super.isNotEmpty(bussinessLicenseConfirmRequestEntityBodyMap.get("registNo"))) {
			this.registNo = objToString(bussinessLicenseConfirmRequestEntityBodyMap.get("registNo"));
		}

		// 证照编号
		if (super.isNotEmpty(bussinessLicenseConfirmRequestEntityBodyMap.get("certifyNo"))) {
			this.certifyNo = objToString(bussinessLicenseConfirmRequestEntityBodyMap.get("certifyNo"));
		}

		// 企业名称
		if (super.isNotEmpty(bussinessLicenseConfirmRequestEntityBodyMap.get("firmName"))) {
			this.firmName = objToString(bussinessLicenseConfirmRequestEntityBodyMap.get("firmName"));
		}

		// 类型
		if (super.isNotEmpty(bussinessLicenseConfirmRequestEntityBodyMap.get("busiType"))) {
			this.busiType = objToString(bussinessLicenseConfirmRequestEntityBodyMap.get("busiType"));
		}

		// 住所
		if (super.isNotEmpty(bussinessLicenseConfirmRequestEntityBodyMap.get("residence"))) {
			this.residence = objToString(bussinessLicenseConfirmRequestEntityBodyMap.get("residence"));
		}

		// 法定代表人
		if (super.isNotEmpty(bussinessLicenseConfirmRequestEntityBodyMap.get("legalRep"))) {
			this.legalRep = objToString(bussinessLicenseConfirmRequestEntityBodyMap.get("legalRep"));
		}

		// 注册资本
		if (super.isNotEmpty(bussinessLicenseConfirmRequestEntityBodyMap.get("registCapital"))) {
			this.registCapital = objToString(bussinessLicenseConfirmRequestEntityBodyMap.get("registCapital"));
		}

		// 成立日期
		if (super.isNotEmpty(bussinessLicenseConfirmRequestEntityBodyMap.get("estabDate"))) {
			this.estabDate = objToString(bussinessLicenseConfirmRequestEntityBodyMap.get("estabDate"));
		}

		// 营业期限
		if (super.isNotEmpty(bussinessLicenseConfirmRequestEntityBodyMap.get("durationOper"))) {
			this.durationOper = objToString(bussinessLicenseConfirmRequestEntityBodyMap.get("durationOper"));
		}

		// 经营范围
		if (super.isNotEmpty(bussinessLicenseConfirmRequestEntityBodyMap.get("busiScope"))) {
			this.busiScope = objToString(bussinessLicenseConfirmRequestEntityBodyMap.get("busiScope"));
		}

		// 登记机关
		if (super.isNotEmpty(bussinessLicenseConfirmRequestEntityBodyMap.get("registOrg"))) {
			this.registOrg = objToString(bussinessLicenseConfirmRequestEntityBodyMap.get("registOrg"));
		}

		// 发证日期
		if (super.isNotEmpty(bussinessLicenseConfirmRequestEntityBodyMap.get("certifyDate"))) {
			this.certifyDate = objToString(bussinessLicenseConfirmRequestEntityBodyMap.get("certifyDate"));
		}

		// 设备号（用户id）
		if (super.isNotEmpty(bussinessLicenseConfirmRequestEntityBodyMap.get("deviceNum"))) {
			this.deviceNum = objToString(bussinessLicenseConfirmRequestEntityBodyMap.get("deviceNum"));
		}

		// 坐席柜员号
		if (super.isNotEmpty(bussinessLicenseConfirmRequestEntityBodyMap.get("tellerNo"))) {
			this.tellerNo = objToString(bussinessLicenseConfirmRequestEntityBodyMap.get("tellerNo"));
		}

		// 交易码
		if (super.isNotEmpty(bussinessLicenseConfirmRequestEntityBodyMap.get("tradeCode"))) {
			this.tradeCode = objToString(bussinessLicenseConfirmRequestEntityBodyMap.get("tradeCode"));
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
		if (this.isEmpty(this.registNo)) {
			super.setMessage("该请求参数registNo为空！");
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
		if (this.isNotEmpty(this.registNo) && this.registNo.length() > 64) {
			super.setMessage("该请求参数registNo:[" + this.registNo + "]超过规定最大长度（64位）！");
			return false;
		}
		if (this.isNotEmpty(this.certifyNo) && this.certifyNo.length() > 64) {
			super.setMessage("该请求参数certifyNo:[" + this.certifyNo + "]超过规定最大长度（64位）！");
			return false;
		}
		if (this.isNotEmpty(this.firmName) && this.firmName.length() > 200) {
			super.setMessage("该请求参数firmName:[" + this.firmName + "]超过规定最大长度（200位）！");
			return false;
		}
		if (this.isNotEmpty(this.busiType) && this.busiType.length() > 30) {
			super.setMessage("该请求参数busiType:[" + this.busiType + "]超过规定最大长度（30位）！");
			return false;
		}
		if (this.isNotEmpty(this.residence) && this.residence.length() > 200) {
			super.setMessage("该请求参数residence:[" + this.residence + "]超过规定最大长度（200位）！");
			return false;
		}
		if (this.isNotEmpty(this.legalRep) && this.legalRep.length() > 50) {
			super.setMessage("该请求参数legalRep:[" + this.legalRep + "]超过规定最大长度（50位）！");
			return false;
		}
		if (this.isNotEmpty(this.registCapital) && this.registCapital.length() > 50) {
			super.setMessage("该请求参数registCapital:[" + this.registCapital + "]超过规定最大长度（50位）！");
			return false;
		}
		if (this.isNotEmpty(this.estabDate) && this.estabDate.length() > 15) {
			super.setMessage("该请求参数estabDate:[" + this.estabDate + "]超过规定最大长度（15位）！");
			return false;
		}
		if (this.isNotEmpty(this.durationOper) && this.durationOper.length() > 500) {
			super.setMessage("该请求参数durationOper:[" + this.durationOper + "]超过规定最大长度（500位）！");
			return false;
		}
		if (this.isNotEmpty(this.busiScope) && this.busiScope.length() > 500) {
			super.setMessage("该请求参数busiScope:[" + this.busiScope + "]超过规定最大长度（500位）！");
			return false;
		}
		if (this.isNotEmpty(this.registOrg) && this.registOrg.length() > 500) {
			super.setMessage("该请求参数registOrg:[" + this.registOrg + "]超过规定最大长度（500位）！");
			return false;
		}
		if (this.isNotEmpty(this.certifyDate) && this.certifyDate.length() > 15) {
			super.setMessage("该请求参数certifyDate:[" + this.certifyDate + "]超过规定最大长度（15位）！");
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
		if(super.isNotEmpty(busiScope)) {
			sb.append("&busiScope=" + busiScope);
		}
		if(super.isNotEmpty(busiType)) {
			sb.append("&busiType=" + busiType);
		}
		if(super.isNotEmpty(certifyDate)) {
			sb.append("&certifyDate=" + certifyDate);
		}
		if(super.isNotEmpty(certifyNo)) {
			sb.append("&certifyNo=" + certifyNo);
		}
		if(super.isNotEmpty(custTokenId)) {
			sb.append("&custTokenId=" + custTokenId);
		}
		if(super.isNotEmpty(deviceNum)) {
			sb.append("&deviceNum=" + deviceNum);
		}
		if(super.isNotEmpty(durationOper)) {
			sb.append("&durationOper=" + durationOper);
		}
		if(super.isNotEmpty(estabDate)) {
			sb.append("&estabDate=" + estabDate);
		}
		if(super.isNotEmpty(firmName)) {
			sb.append("&firmName=" + firmName);
		}
		if(super.isNotEmpty(legalRep)) {
			sb.append("&legalRep=" + legalRep);
		}
		if(super.isNotEmpty(mchntNo)) {
			sb.append("&mchntNo=" + mchntNo);
		}
		if(super.isNotEmpty(nonceStr)) {
			sb.append("&nonceStr=" + nonceStr);
		}
		if(super.isNotEmpty(registCapital)) {
			sb.append("&registCapital=" + registCapital);
		}
		if(super.isNotEmpty(registNo)) {
			sb.append("&registNo=" + registNo);
		}
		if(super.isNotEmpty(registOrg)) {
			sb.append("&registOrg=" + registOrg);
		}
		if(super.isNotEmpty(residence)) {
			sb.append("&residence=" + residence);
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
