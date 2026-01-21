package com.cn.lnrcc.mshop.entity.app.cust.applet;

import java.util.HashMap;
import java.util.Map;

import com.cn.lnrcc.mshop.entity.BaseRespEntity;
/** 营业执照信息识别返显应答报文 */
public class BussinessInfoDistBackResponseEntity extends BaseRespEntity {

	/** 错误码 */
	private String errorCode = null;

	/** 错误信息 */
	private String errorMsg = null;

	/** 随机字符串 */
	private String nonceStr = null;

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
	 * 返回Map报文格式
	 */
	public Map<String, Object> getBussinessInfoDistBackResponseEntityMap() {

		Map<String, Object> bussinessInfoDistBackResponseEntityMap = new HashMap<String, Object>();
		bussinessInfoDistBackResponseEntityMap.put("header", this.getBussinessInfoDistBackResponseEntityHeaderMap());
		bussinessInfoDistBackResponseEntityMap.put("body", this.getBussinessInfoDistBackResponseEntityBodyMap());
		return bussinessInfoDistBackResponseEntityMap;
	}

	/**
	 * @返回报文头Map报文格式
	 */
	public Map<String, Object> getBussinessInfoDistBackResponseEntityHeaderMap() {

		return super.getRespEntityMap();
	}

	/**
	 * @返回报文体Map报文格式
	 */
	public Map<String, Object> getBussinessInfoDistBackResponseEntityBodyMap() {

		Map<String, Object> bussinessInfoDistBackResponseEntityBodyMap = new HashMap<String, Object>();
		if (super.isNotEmpty(this.errorCode)) {
			// 错误码
			bussinessInfoDistBackResponseEntityBodyMap.put("errorCode", this.errorCode);
		}
		if (super.isNotEmpty(this.errorMsg)) {
			// 错误信息
			bussinessInfoDistBackResponseEntityBodyMap.put("errorMsg", this.errorMsg);
		}
		if (super.isNotEmpty(this.nonceStr)) {
			// 随机字符串
			bussinessInfoDistBackResponseEntityBodyMap.put("nonceStr", this.nonceStr);
		}
		if (super.isNotEmpty(this.registNo)) {
			// 统一社会信用代码
			bussinessInfoDistBackResponseEntityBodyMap.put("registNo", this.registNo);
		}
		if (super.isNotEmpty(this.certifyNo)) {
			// 证照编号
			bussinessInfoDistBackResponseEntityBodyMap.put("certifyNo", this.certifyNo);
		}
		if (super.isNotEmpty(this.firmName)) {
			// 企业名称
			bussinessInfoDistBackResponseEntityBodyMap.put("firmName", this.firmName);
		}
		if (super.isNotEmpty(this.busiType)) {
			// 类型
			bussinessInfoDistBackResponseEntityBodyMap.put("busiType", this.busiType);
		}
		if (super.isNotEmpty(this.residence)) {
			// 住所
			bussinessInfoDistBackResponseEntityBodyMap.put("residence", this.residence);
		}
		if (super.isNotEmpty(this.legalRep)) {
			// 法定代表人
			bussinessInfoDistBackResponseEntityBodyMap.put("legalRep", this.legalRep);
		}
		if (super.isNotEmpty(this.registCapital)) {
			// 注册资本
			bussinessInfoDistBackResponseEntityBodyMap.put("registCapital", this.registCapital);
		}
		if (super.isNotEmpty(this.estabDate)) {
			// 成立日期
			bussinessInfoDistBackResponseEntityBodyMap.put("estabDate", this.estabDate);
		}
		if (super.isNotEmpty(this.durationOper)) {
			// 营业期限
			bussinessInfoDistBackResponseEntityBodyMap.put("durationOper", this.durationOper);
		}
		if (super.isNotEmpty(this.busiScope)) {
			// 经营范围
			bussinessInfoDistBackResponseEntityBodyMap.put("busiScope", this.busiScope);
		}
		if (super.isNotEmpty(this.registOrg)) {
			// 登记机关
			bussinessInfoDistBackResponseEntityBodyMap.put("registOrg", this.registOrg);
		}
		if (super.isNotEmpty(this.certifyDate)) {
			// 发证日期
			bussinessInfoDistBackResponseEntityBodyMap.put("certifyDate", this.certifyDate);
		}
		return bussinessInfoDistBackResponseEntityBodyMap;
	}

	/**
	 * @Map报文
	 */
	public void setBussinessInfoDistBackResponseEntityMap(Map<String, Object> bussinessInfoDistBackResponseEntityMap) {

        this.setBussinessInfoDistBackResponseEntityHeaderMap((Map<String, Object>) bussinessInfoDistBackResponseEntityMap.get("header"));
        this.setBussinessInfoDistBackResponseEntityBodyMap((Map<String, Object>) bussinessInfoDistBackResponseEntityMap.get("body"));
	}

	/**
	 * @报文头Map报文
	 */
	public void setBussinessInfoDistBackResponseEntityHeaderMap(Map<String, Object> bussinessInfoDistBackResponseEntityHeaderMap) {

        super.setRespEntityMap(bussinessInfoDistBackResponseEntityHeaderMap);
	}

	/**
	 * @报文体Map报文
	 */
	public void setBussinessInfoDistBackResponseEntityBodyMap(Map<String, Object> bussinessInfoDistBackResponseEntityBodyMap) {

		// 错误码
		if (super.isNotEmpty(bussinessInfoDistBackResponseEntityBodyMap.get("errorCode"))) {
			this.errorCode = objToString(bussinessInfoDistBackResponseEntityBodyMap.get("errorCode"));
		}

		// 错误信息
		if (super.isNotEmpty(bussinessInfoDistBackResponseEntityBodyMap.get("errorMsg"))) {
			this.errorMsg = objToString(bussinessInfoDistBackResponseEntityBodyMap.get("errorMsg"));
		}

		// 随机字符串
		if (super.isNotEmpty(bussinessInfoDistBackResponseEntityBodyMap.get("nonceStr"))) {
			this.nonceStr = objToString(bussinessInfoDistBackResponseEntityBodyMap.get("nonceStr"));
		}

		// 统一社会信用代码
		if (super.isNotEmpty(bussinessInfoDistBackResponseEntityBodyMap.get("registNo"))) {
			this.registNo = objToString(bussinessInfoDistBackResponseEntityBodyMap.get("registNo"));
		}

		// 证照编号
		if (super.isNotEmpty(bussinessInfoDistBackResponseEntityBodyMap.get("certifyNo"))) {
			this.certifyNo = objToString(bussinessInfoDistBackResponseEntityBodyMap.get("certifyNo"));
		}

		// 企业名称
		if (super.isNotEmpty(bussinessInfoDistBackResponseEntityBodyMap.get("firmName"))) {
			this.firmName = objToString(bussinessInfoDistBackResponseEntityBodyMap.get("firmName"));
		}

		// 类型
		if (super.isNotEmpty(bussinessInfoDistBackResponseEntityBodyMap.get("busiType"))) {
			this.busiType = objToString(bussinessInfoDistBackResponseEntityBodyMap.get("busiType"));
		}

		// 住所
		if (super.isNotEmpty(bussinessInfoDistBackResponseEntityBodyMap.get("residence"))) {
			this.residence = objToString(bussinessInfoDistBackResponseEntityBodyMap.get("residence"));
		}

		// 法定代表人
		if (super.isNotEmpty(bussinessInfoDistBackResponseEntityBodyMap.get("legalRep"))) {
			this.legalRep = objToString(bussinessInfoDistBackResponseEntityBodyMap.get("legalRep"));
		}

		// 注册资本
		if (super.isNotEmpty(bussinessInfoDistBackResponseEntityBodyMap.get("registCapital"))) {
			this.registCapital = objToString(bussinessInfoDistBackResponseEntityBodyMap.get("registCapital"));
		}

		// 成立日期
		if (super.isNotEmpty(bussinessInfoDistBackResponseEntityBodyMap.get("estabDate"))) {
			this.estabDate = objToString(bussinessInfoDistBackResponseEntityBodyMap.get("estabDate"));
		}

		// 营业期限
		if (super.isNotEmpty(bussinessInfoDistBackResponseEntityBodyMap.get("durationOper"))) {
			this.durationOper = objToString(bussinessInfoDistBackResponseEntityBodyMap.get("durationOper"));
		}

		// 经营范围
		if (super.isNotEmpty(bussinessInfoDistBackResponseEntityBodyMap.get("busiScope"))) {
			this.busiScope = objToString(bussinessInfoDistBackResponseEntityBodyMap.get("busiScope"));
		}

		// 登记机关
		if (super.isNotEmpty(bussinessInfoDistBackResponseEntityBodyMap.get("registOrg"))) {
			this.registOrg = objToString(bussinessInfoDistBackResponseEntityBodyMap.get("registOrg"));
		}

		// 发证日期
		if (super.isNotEmpty(bussinessInfoDistBackResponseEntityBodyMap.get("certifyDate"))) {
			this.certifyDate = objToString(bussinessInfoDistBackResponseEntityBodyMap.get("certifyDate"));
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
		if (this.isEmpty(this.registNo)) {
			super.setMessage("该请求参数registNo为空！");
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
		return true;
	}

	public String toString() {
		StringBuilder sb = new StringBuilder();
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
		if(super.isNotEmpty(durationOper)) {
			sb.append("&durationOper=" + durationOper);
		}
		if(super.isNotEmpty(errorCode)) {
			sb.append("&errorCode=" + errorCode);
		}
		if(super.isNotEmpty(errorMsg)) {
			sb.append("&errorMsg=" + errorMsg);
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
		String value = sb.toString();
		value = value.substring(1);
		return value;
	}

}
