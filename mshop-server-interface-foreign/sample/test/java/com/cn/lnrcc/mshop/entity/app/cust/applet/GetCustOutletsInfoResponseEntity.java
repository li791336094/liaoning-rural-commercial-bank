package com.cn.lnrcc.mshop.entity.app.cust.applet;

import java.util.HashMap;
import java.util.Map;

import com.cn.lnrcc.mshop.entity.BaseRespEntity;
/** 获取客户网点信息应答报文 */
public class GetCustOutletsInfoResponseEntity extends BaseRespEntity {

	/** 错误码 */
	private String errorCode = null;

	/** 错误信息 */
	private String errorMsg = null;

	/** 随机字符串 */
	private String nonceStr = null;

	/** 网点机构信息 */
	private Object networkList = null;

	/** 当前机构信息 */
	private Object branch = null;

	/** 视图机构列表 */
	private Object viewOrgList = null;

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
	 * @return 网点机构信息
	 */
	public Object getNetworkList() {
		return this.networkList;
	}

	/**
	 * @param 网点机构信息
	 */
	public void setNetworkList(Object networkList) {
		this.networkList = networkList;
	}

	/**
	 * @return 当前机构信息
	 */
	public Object getBranch() {
		return this.branch;
	}

	/**
	 * @param 当前机构信息
	 */
	public void setBranch(Object branch) {
		this.branch = branch;
	}

	/**
	 * @return 视图机构列表
	 */
	public Object getViewOrgList() {
		return this.viewOrgList;
	}

	/**
	 * @param 视图机构列表
	 */
	public void setViewOrgList(Object viewOrgList) {
		this.viewOrgList = viewOrgList;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getGetCustOutletsInfoResponseEntityMap() {

		Map<String, Object> getCustOutletsInfoResponseEntityMap = new HashMap<String, Object>();
		getCustOutletsInfoResponseEntityMap.put("header", this.getGetCustOutletsInfoResponseEntityHeaderMap());
		getCustOutletsInfoResponseEntityMap.put("body", this.getGetCustOutletsInfoResponseEntityBodyMap());
		return getCustOutletsInfoResponseEntityMap;
	}

	/**
	 * @返回报文头Map报文格式
	 */
	public Map<String, Object> getGetCustOutletsInfoResponseEntityHeaderMap() {

		return super.getRespEntityMap();
	}

	/**
	 * @返回报文体Map报文格式
	 */
	public Map<String, Object> getGetCustOutletsInfoResponseEntityBodyMap() {

		Map<String, Object> getCustOutletsInfoResponseEntityBodyMap = new HashMap<String, Object>();
		if (super.isNotEmpty(this.errorCode)) {
			// 错误码
			getCustOutletsInfoResponseEntityBodyMap.put("errorCode", this.errorCode);
		}
		if (super.isNotEmpty(this.errorMsg)) {
			// 错误信息
			getCustOutletsInfoResponseEntityBodyMap.put("errorMsg", this.errorMsg);
		}
		if (super.isNotEmpty(this.nonceStr)) {
			// 随机字符串
			getCustOutletsInfoResponseEntityBodyMap.put("nonceStr", this.nonceStr);
		}
		if (super.isNotEmpty(this.networkList)) {
			// 网点机构信息
			getCustOutletsInfoResponseEntityBodyMap.put("networkList", this.networkList);
		}
		if (super.isNotEmpty(this.branch)) {
			// 当前机构信息
			getCustOutletsInfoResponseEntityBodyMap.put("branch", this.branch);
		}
		if (super.isNotEmpty(this.viewOrgList)) {
			// 视图机构列表
			getCustOutletsInfoResponseEntityBodyMap.put("viewOrgList", this.viewOrgList);
		}
		return getCustOutletsInfoResponseEntityBodyMap;
	}

	/**
	 * @Map报文
	 */
	public void setGetCustOutletsInfoResponseEntityMap(Map<String, Object> getCustOutletsInfoResponseEntityMap) {

        this.setGetCustOutletsInfoResponseEntityHeaderMap((Map<String, Object>) getCustOutletsInfoResponseEntityMap.get("header"));
        this.setGetCustOutletsInfoResponseEntityBodyMap((Map<String, Object>) getCustOutletsInfoResponseEntityMap.get("body"));
	}

	/**
	 * @报文头Map报文
	 */
	public void setGetCustOutletsInfoResponseEntityHeaderMap(Map<String, Object> getCustOutletsInfoResponseEntityHeaderMap) {

        super.setRespEntityMap(getCustOutletsInfoResponseEntityHeaderMap);
	}

	/**
	 * @报文体Map报文
	 */
	public void setGetCustOutletsInfoResponseEntityBodyMap(Map<String, Object> getCustOutletsInfoResponseEntityBodyMap) {

		// 错误码
		if (super.isNotEmpty(getCustOutletsInfoResponseEntityBodyMap.get("errorCode"))) {
			this.errorCode = objToString(getCustOutletsInfoResponseEntityBodyMap.get("errorCode"));
		}

		// 错误信息
		if (super.isNotEmpty(getCustOutletsInfoResponseEntityBodyMap.get("errorMsg"))) {
			this.errorMsg = objToString(getCustOutletsInfoResponseEntityBodyMap.get("errorMsg"));
		}

		// 随机字符串
		if (super.isNotEmpty(getCustOutletsInfoResponseEntityBodyMap.get("nonceStr"))) {
			this.nonceStr = objToString(getCustOutletsInfoResponseEntityBodyMap.get("nonceStr"));
		}

		// 网点机构信息
		if (super.isNotEmpty(getCustOutletsInfoResponseEntityBodyMap.get("networkList"))) {
			this.networkList = getCustOutletsInfoResponseEntityBodyMap.get("networkList");
		}

		// 当前机构信息
		if (super.isNotEmpty(getCustOutletsInfoResponseEntityBodyMap.get("branch"))) {
			this.branch = getCustOutletsInfoResponseEntityBodyMap.get("branch");
		}

		// 视图机构列表
		if (super.isNotEmpty(getCustOutletsInfoResponseEntityBodyMap.get("viewOrgList"))) {
			this.viewOrgList = getCustOutletsInfoResponseEntityBodyMap.get("viewOrgList");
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
		if (this.isEmpty(this.networkList)) {
			super.setMessage("该请求参数networkList为空！");
			return false;
		}
		if (this.isEmpty(this.branch)) {
			super.setMessage("该请求参数branch为空！");
			return false;
		}
		if (this.isEmpty(this.viewOrgList)) {
			super.setMessage("该请求参数viewOrgList为空！");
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
		if(super.isNotEmpty(branch)) {
			sb.append("&branch=" + branch);
		}
		if(super.isNotEmpty(errorCode)) {
			sb.append("&errorCode=" + errorCode);
		}
		if(super.isNotEmpty(errorMsg)) {
			sb.append("&errorMsg=" + errorMsg);
		}
		if(super.isNotEmpty(networkList)) {
			sb.append("&networkList=" + networkList);
		}
		if(super.isNotEmpty(nonceStr)) {
			sb.append("&nonceStr=" + nonceStr);
		}
		if(super.isNotEmpty(viewOrgList)) {
			sb.append("&viewOrgList=" + viewOrgList);
		}
		String value = sb.toString();
		value = value.substring(1);
		return value;
	}

}
