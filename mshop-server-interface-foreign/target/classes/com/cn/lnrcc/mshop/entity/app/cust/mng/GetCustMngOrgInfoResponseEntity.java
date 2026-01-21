package com.cn.lnrcc.mshop.entity.app.cust.mng;

import java.util.HashMap;
import java.util.Map;

import com.cn.lnrcc.mshop.entity.BaseRespEntity;
/** 获取客户经理机构信息应答报文 */
public class GetCustMngOrgInfoResponseEntity extends BaseRespEntity {

	/** 返回状态码 */
	private String errorCode = null;

	/** 业务状态码 */
	private String errorMsg = null;

	/** 随机字符串 */
	private String nonceStr = null;

	/** 机构号 */
	private String orgNo = null;

	/** 机构中文名称 */
	private String orgCnName = null;

	/** 法人机构号 */
	private String artifOrgNo = null;

	/** 法人机构中文名称 */
	private String artifOrgCnName = null;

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
	 * @return 机构号
	 */
	public String getOrgNo() {
		return this.orgNo;
	}

	/**
	 * @param 机构号
	 */
	public void setOrgNo(String orgNo) {
		this.orgNo = orgNo;
	}

	/**
	 * @return 机构中文名称
	 */
	public String getOrgCnName() {
		return this.orgCnName;
	}

	/**
	 * @param 机构中文名称
	 */
	public void setOrgCnName(String orgCnName) {
		this.orgCnName = orgCnName;
	}

	/**
	 * @return 法人机构号
	 */
	public String getArtifOrgNo() {
		return this.artifOrgNo;
	}

	/**
	 * @param 法人机构号
	 */
	public void setArtifOrgNo(String artifOrgNo) {
		this.artifOrgNo = artifOrgNo;
	}

	/**
	 * @return 法人机构中文名称
	 */
	public String getArtifOrgCnName() {
		return this.artifOrgCnName;
	}

	/**
	 * @param 法人机构中文名称
	 */
	public void setArtifOrgCnName(String artifOrgCnName) {
		this.artifOrgCnName = artifOrgCnName;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getGetCustMngOrgInfoResponseEntityMap() {

		Map<String, Object> getCustMngOrgInfoResponseEntityMap = new HashMap<String, Object>();
		getCustMngOrgInfoResponseEntityMap.put("header", this.getGetCustMngOrgInfoResponseEntityHeaderMap());
		getCustMngOrgInfoResponseEntityMap.put("body", this.getGetCustMngOrgInfoResponseEntityBodyMap());
		return getCustMngOrgInfoResponseEntityMap;
	}

	/**
	 * @返回报文头Map报文格式
	 */
	public Map<String, Object> getGetCustMngOrgInfoResponseEntityHeaderMap() {

		return super.getRespEntityMap();
	}

	/**
	 * @返回报文体Map报文格式
	 */
	public Map<String, Object> getGetCustMngOrgInfoResponseEntityBodyMap() {

		Map<String, Object> getCustMngOrgInfoResponseEntityBodyMap = new HashMap<String, Object>();
		if (super.isNotEmpty(this.errorCode)) {
			// 返回状态码
			getCustMngOrgInfoResponseEntityBodyMap.put("errorCode", this.errorCode);
		}
		if (super.isNotEmpty(this.errorMsg)) {
			// 业务状态码
			getCustMngOrgInfoResponseEntityBodyMap.put("errorMsg", this.errorMsg);
		}
		if (super.isNotEmpty(this.nonceStr)) {
			// 随机字符串
			getCustMngOrgInfoResponseEntityBodyMap.put("nonceStr", this.nonceStr);
		}
		if (super.isNotEmpty(this.orgNo)) {
			// 机构号
			getCustMngOrgInfoResponseEntityBodyMap.put("orgNo", this.orgNo);
		}
		if (super.isNotEmpty(this.orgCnName)) {
			// 机构中文名称
			getCustMngOrgInfoResponseEntityBodyMap.put("orgCnName", this.orgCnName);
		}
		if (super.isNotEmpty(this.artifOrgNo)) {
			// 法人机构号
			getCustMngOrgInfoResponseEntityBodyMap.put("artifOrgNo", this.artifOrgNo);
		}
		if (super.isNotEmpty(this.artifOrgCnName)) {
			// 法人机构中文名称
			getCustMngOrgInfoResponseEntityBodyMap.put("artifOrgCnName", this.artifOrgCnName);
		}
		return getCustMngOrgInfoResponseEntityBodyMap;
	}

	/**
	 * @Map报文
	 */
	public void setGetCustMngOrgInfoResponseEntityMap(Map<String, Object> getCustMngOrgInfoResponseEntityMap) {

        this.setGetCustMngOrgInfoResponseEntityHeaderMap((Map<String, Object>) getCustMngOrgInfoResponseEntityMap.get("header"));
        this.setGetCustMngOrgInfoResponseEntityBodyMap((Map<String, Object>) getCustMngOrgInfoResponseEntityMap.get("body"));
	}

	/**
	 * @报文头Map报文
	 */
	public void setGetCustMngOrgInfoResponseEntityHeaderMap(Map<String, Object> getCustMngOrgInfoResponseEntityHeaderMap) {

        super.setRespEntityMap(getCustMngOrgInfoResponseEntityHeaderMap);
	}

	/**
	 * @报文体Map报文
	 */
	public void setGetCustMngOrgInfoResponseEntityBodyMap(Map<String, Object> getCustMngOrgInfoResponseEntityBodyMap) {

		// 返回状态码
		if (super.isNotEmpty(getCustMngOrgInfoResponseEntityBodyMap.get("errorCode"))) {
			this.errorCode = objToString(getCustMngOrgInfoResponseEntityBodyMap.get("errorCode"));
		}

		// 业务状态码
		if (super.isNotEmpty(getCustMngOrgInfoResponseEntityBodyMap.get("errorMsg"))) {
			this.errorMsg = objToString(getCustMngOrgInfoResponseEntityBodyMap.get("errorMsg"));
		}

		// 随机字符串
		if (super.isNotEmpty(getCustMngOrgInfoResponseEntityBodyMap.get("nonceStr"))) {
			this.nonceStr = objToString(getCustMngOrgInfoResponseEntityBodyMap.get("nonceStr"));
		}

		// 机构号
		if (super.isNotEmpty(getCustMngOrgInfoResponseEntityBodyMap.get("orgNo"))) {
			this.orgNo = objToString(getCustMngOrgInfoResponseEntityBodyMap.get("orgNo"));
		}

		// 机构中文名称
		if (super.isNotEmpty(getCustMngOrgInfoResponseEntityBodyMap.get("orgCnName"))) {
			this.orgCnName = objToString(getCustMngOrgInfoResponseEntityBodyMap.get("orgCnName"));
		}

		// 法人机构号
		if (super.isNotEmpty(getCustMngOrgInfoResponseEntityBodyMap.get("artifOrgNo"))) {
			this.artifOrgNo = objToString(getCustMngOrgInfoResponseEntityBodyMap.get("artifOrgNo"));
		}

		// 法人机构中文名称
		if (super.isNotEmpty(getCustMngOrgInfoResponseEntityBodyMap.get("artifOrgCnName"))) {
			this.artifOrgCnName = objToString(getCustMngOrgInfoResponseEntityBodyMap.get("artifOrgCnName"));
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
		if (this.isEmpty(this.orgNo)) {
			super.setMessage("该请求参数orgNo为空！");
			return false;
		}
		if (this.isEmpty(this.orgCnName)) {
			super.setMessage("该请求参数orgCnName为空！");
			return false;
		}
		if (this.isEmpty(this.artifOrgNo)) {
			super.setMessage("该请求参数artifOrgNo为空！");
			return false;
		}
		if (this.isEmpty(this.artifOrgCnName)) {
			super.setMessage("该请求参数artifOrgCnName为空！");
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
		if (this.isNotEmpty(this.orgNo) && this.orgNo.length() > 10) {
			super.setMessage("该请求参数orgNo:[" + this.orgNo + "]超过规定最大长度（10位）！");
			return false;
		}
		if (this.isNotEmpty(this.artifOrgNo) && this.artifOrgNo.length() > 10) {
			super.setMessage("该请求参数artifOrgNo:[" + this.artifOrgNo + "]超过规定最大长度（10位）！");
			return false;
		}
		return true;
	}

	public String toString() {
		StringBuilder sb = new StringBuilder();
		if(super.isNotEmpty(artifOrgCnName)) {
			sb.append("&artifOrgCnName=" + artifOrgCnName);
		}
		if(super.isNotEmpty(artifOrgNo)) {
			sb.append("&artifOrgNo=" + artifOrgNo);
		}
		if(super.isNotEmpty(errorCode)) {
			sb.append("&errorCode=" + errorCode);
		}
		if(super.isNotEmpty(errorMsg)) {
			sb.append("&errorMsg=" + errorMsg);
		}
		if(super.isNotEmpty(nonceStr)) {
			sb.append("&nonceStr=" + nonceStr);
		}
		if(super.isNotEmpty(orgCnName)) {
			sb.append("&orgCnName=" + orgCnName);
		}
		if(super.isNotEmpty(orgNo)) {
			sb.append("&orgNo=" + orgNo);
		}
		String value = sb.toString();
		value = value.substring(1);
		return value;
	}

}
