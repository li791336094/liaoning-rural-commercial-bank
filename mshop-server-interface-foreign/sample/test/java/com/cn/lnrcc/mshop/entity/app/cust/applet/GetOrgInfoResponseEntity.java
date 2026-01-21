package com.cn.lnrcc.mshop.entity.app.cust.applet;

import java.util.HashMap;
import java.util.Map;

import com.cn.lnrcc.mshop.entity.BaseRespEntity;
/** 查询客户实时排队信息应答报文 */
public class GetOrgInfoResponseEntity extends BaseRespEntity {

	/** 错误码 */
	private String errorCode = null;

	/** 错误信息 */
	private String errorMsg = null;

	/** 随机字符串 */
	private String nonceStr = null;

	/** 机构中文名称 */
	private String orgCnName = null;

	/** 法人机构号 */
	private String artifOrgNo = null;

	/** 法人机构中文名称 */
	private String artifOrgCnName = null;

	/** 法人代码 */
	private String artifCode = null;

	/** 机构网点简称 */
	private String orgOutletsShortName = null;

	/** 机构网点地址 */
	private String orgOutletsAddr = null;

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
	 * @return 法人代码
	 */
	public String getArtifCode() {
		return this.artifCode;
	}

	/**
	 * @param 法人代码
	 */
	public void setArtifCode(String artifCode) {
		this.artifCode = artifCode;
	}

	/**
	 * @return 机构网点简称
	 */
	public String getOrgOutletsShortName() {
		return this.orgOutletsShortName;
	}

	/**
	 * @param 机构网点简称
	 */
	public void setOrgOutletsShortName(String orgOutletsShortName) {
		this.orgOutletsShortName = orgOutletsShortName;
	}

	/**
	 * @return 机构网点地址
	 */
	public String getOrgOutletsAddr() {
		return this.orgOutletsAddr;
	}

	/**
	 * @param 机构网点地址
	 */
	public void setOrgOutletsAddr(String orgOutletsAddr) {
		this.orgOutletsAddr = orgOutletsAddr;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getGetOrgInfoResponseEntityMap() {

		Map<String, Object> getOrgInfoResponseEntityMap = new HashMap<String, Object>();
		getOrgInfoResponseEntityMap.put("header", this.getGetOrgInfoResponseEntityHeaderMap());
		getOrgInfoResponseEntityMap.put("body", this.getGetOrgInfoResponseEntityBodyMap());
		return getOrgInfoResponseEntityMap;
	}

	/**
	 * @返回报文头Map报文格式
	 */
	public Map<String, Object> getGetOrgInfoResponseEntityHeaderMap() {

		return super.getRespEntityMap();
	}

	/**
	 * @返回报文体Map报文格式
	 */
	public Map<String, Object> getGetOrgInfoResponseEntityBodyMap() {

		Map<String, Object> getOrgInfoResponseEntityBodyMap = new HashMap<String, Object>();
		if (super.isNotEmpty(this.errorCode)) {
			// 错误码
			getOrgInfoResponseEntityBodyMap.put("errorCode", this.errorCode);
		}
		if (super.isNotEmpty(this.errorMsg)) {
			// 错误信息
			getOrgInfoResponseEntityBodyMap.put("errorMsg", this.errorMsg);
		}
		if (super.isNotEmpty(this.nonceStr)) {
			// 随机字符串
			getOrgInfoResponseEntityBodyMap.put("nonceStr", this.nonceStr);
		}
		if (super.isNotEmpty(this.orgCnName)) {
			// 机构中文名称
			getOrgInfoResponseEntityBodyMap.put("orgCnName", this.orgCnName);
		}
		if (super.isNotEmpty(this.artifOrgNo)) {
			// 法人机构号
			getOrgInfoResponseEntityBodyMap.put("artifOrgNo", this.artifOrgNo);
		}
		if (super.isNotEmpty(this.artifOrgCnName)) {
			// 法人机构中文名称
			getOrgInfoResponseEntityBodyMap.put("artifOrgCnName", this.artifOrgCnName);
		}
		if (super.isNotEmpty(this.artifCode)) {
			// 法人代码
			getOrgInfoResponseEntityBodyMap.put("artifCode", this.artifCode);
		}
		if (super.isNotEmpty(this.orgOutletsShortName)) {
			// 机构网点简称
			getOrgInfoResponseEntityBodyMap.put("orgOutletsShortName", this.orgOutletsShortName);
		}
		if (super.isNotEmpty(this.orgOutletsAddr)) {
			// 机构网点地址
			getOrgInfoResponseEntityBodyMap.put("orgOutletsAddr", this.orgOutletsAddr);
		}
		return getOrgInfoResponseEntityBodyMap;
	}

	/**
	 * @Map报文
	 */
	public void setGetOrgInfoResponseEntityMap(Map<String, Object> getOrgInfoResponseEntityMap) {

        this.setGetOrgInfoResponseEntityHeaderMap((Map<String, Object>) getOrgInfoResponseEntityMap.get("header"));
        this.setGetOrgInfoResponseEntityBodyMap((Map<String, Object>) getOrgInfoResponseEntityMap.get("body"));
	}

	/**
	 * @报文头Map报文
	 */
	public void setGetOrgInfoResponseEntityHeaderMap(Map<String, Object> getOrgInfoResponseEntityHeaderMap) {

        super.setRespEntityMap(getOrgInfoResponseEntityHeaderMap);
	}

	/**
	 * @报文体Map报文
	 */
	public void setGetOrgInfoResponseEntityBodyMap(Map<String, Object> getOrgInfoResponseEntityBodyMap) {

		// 错误码
		if (super.isNotEmpty(getOrgInfoResponseEntityBodyMap.get("errorCode"))) {
			this.errorCode = objToString(getOrgInfoResponseEntityBodyMap.get("errorCode"));
		}

		// 错误信息
		if (super.isNotEmpty(getOrgInfoResponseEntityBodyMap.get("errorMsg"))) {
			this.errorMsg = objToString(getOrgInfoResponseEntityBodyMap.get("errorMsg"));
		}

		// 随机字符串
		if (super.isNotEmpty(getOrgInfoResponseEntityBodyMap.get("nonceStr"))) {
			this.nonceStr = objToString(getOrgInfoResponseEntityBodyMap.get("nonceStr"));
		}

		// 机构中文名称
		if (super.isNotEmpty(getOrgInfoResponseEntityBodyMap.get("orgCnName"))) {
			this.orgCnName = objToString(getOrgInfoResponseEntityBodyMap.get("orgCnName"));
		}

		// 法人机构号
		if (super.isNotEmpty(getOrgInfoResponseEntityBodyMap.get("artifOrgNo"))) {
			this.artifOrgNo = objToString(getOrgInfoResponseEntityBodyMap.get("artifOrgNo"));
		}

		// 法人机构中文名称
		if (super.isNotEmpty(getOrgInfoResponseEntityBodyMap.get("artifOrgCnName"))) {
			this.artifOrgCnName = objToString(getOrgInfoResponseEntityBodyMap.get("artifOrgCnName"));
		}

		// 法人代码
		if (super.isNotEmpty(getOrgInfoResponseEntityBodyMap.get("artifCode"))) {
			this.artifCode = objToString(getOrgInfoResponseEntityBodyMap.get("artifCode"));
		}

		// 机构网点简称
		if (super.isNotEmpty(getOrgInfoResponseEntityBodyMap.get("orgOutletsShortName"))) {
			this.orgOutletsShortName = objToString(getOrgInfoResponseEntityBodyMap.get("orgOutletsShortName"));
		}

		// 机构网点地址
		if (super.isNotEmpty(getOrgInfoResponseEntityBodyMap.get("orgOutletsAddr"))) {
			this.orgOutletsAddr = objToString(getOrgInfoResponseEntityBodyMap.get("orgOutletsAddr"));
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
		return true;
	}

	public String toString() {
		StringBuilder sb = new StringBuilder();
		if(super.isNotEmpty(artifCode)) {
			sb.append("&artifCode=" + artifCode);
		}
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
		if(super.isNotEmpty(orgOutletsAddr)) {
			sb.append("&orgOutletsAddr=" + orgOutletsAddr);
		}
		if(super.isNotEmpty(orgOutletsShortName)) {
			sb.append("&orgOutletsShortName=" + orgOutletsShortName);
		}
		String value = sb.toString();
		value = value.substring(1);
		return value;
	}

}
