package com.cn.lnrcc.mshop.entity.app.cust.applet;

import java.util.HashMap;
import java.util.Map;

import com.cn.lnrcc.mshop.entity.BaseRespEntity;
/** 营业网点信息列表应答报文 */
public class BussinessNetworkInfoListResponseEntity extends BaseRespEntity {

	/** 错误码 */
	private String errorCode = null;

	/** 错误信息 */
	private String errorMsg = null;

	/** 随机字符串 */
	private String nonceStr = null;

	/** 机构信息列表 */
	private Object branchInfoList = null;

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
	 * @return 机构信息列表
	 */
	public Object getBranchInfoList() {
		return this.branchInfoList;
	}

	/**
	 * @param 机构信息列表
	 */
	public void setBranchInfoList(Object branchInfoList) {
		this.branchInfoList = branchInfoList;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getBussinessNetworkInfoListResponseEntityMap() {

		Map<String, Object> bussinessNetworkInfoListResponseEntityMap = new HashMap<String, Object>();
		bussinessNetworkInfoListResponseEntityMap.put("header", this.getBussinessNetworkInfoListResponseEntityHeaderMap());
		bussinessNetworkInfoListResponseEntityMap.put("body", this.getBussinessNetworkInfoListResponseEntityBodyMap());
		return bussinessNetworkInfoListResponseEntityMap;
	}

	/**
	 * @返回报文头Map报文格式
	 */
	public Map<String, Object> getBussinessNetworkInfoListResponseEntityHeaderMap() {

		return super.getRespEntityMap();
	}

	/**
	 * @返回报文体Map报文格式
	 */
	public Map<String, Object> getBussinessNetworkInfoListResponseEntityBodyMap() {

		Map<String, Object> bussinessNetworkInfoListResponseEntityBodyMap = new HashMap<String, Object>();
		if (super.isNotEmpty(this.errorCode)) {
			// 错误码
			bussinessNetworkInfoListResponseEntityBodyMap.put("errorCode", this.errorCode);
		}
		if (super.isNotEmpty(this.errorMsg)) {
			// 错误信息
			bussinessNetworkInfoListResponseEntityBodyMap.put("errorMsg", this.errorMsg);
		}
		if (super.isNotEmpty(this.nonceStr)) {
			// 随机字符串
			bussinessNetworkInfoListResponseEntityBodyMap.put("nonceStr", this.nonceStr);
		}
		if (super.isNotEmpty(this.branchInfoList)) {
			// 机构信息列表
			bussinessNetworkInfoListResponseEntityBodyMap.put("branchInfoList", this.branchInfoList);
		}
		return bussinessNetworkInfoListResponseEntityBodyMap;
	}

	/**
	 * @Map报文
	 */
	public void setBussinessNetworkInfoListResponseEntityMap(Map<String, Object> bussinessNetworkInfoListResponseEntityMap) {

        this.setBussinessNetworkInfoListResponseEntityHeaderMap((Map<String, Object>) bussinessNetworkInfoListResponseEntityMap.get("header"));
        this.setBussinessNetworkInfoListResponseEntityBodyMap((Map<String, Object>) bussinessNetworkInfoListResponseEntityMap.get("body"));
	}

	/**
	 * @报文头Map报文
	 */
	public void setBussinessNetworkInfoListResponseEntityHeaderMap(Map<String, Object> bussinessNetworkInfoListResponseEntityHeaderMap) {

        super.setRespEntityMap(bussinessNetworkInfoListResponseEntityHeaderMap);
	}

	/**
	 * @报文体Map报文
	 */
	public void setBussinessNetworkInfoListResponseEntityBodyMap(Map<String, Object> bussinessNetworkInfoListResponseEntityBodyMap) {

		// 错误码
		if (super.isNotEmpty(bussinessNetworkInfoListResponseEntityBodyMap.get("errorCode"))) {
			this.errorCode = objToString(bussinessNetworkInfoListResponseEntityBodyMap.get("errorCode"));
		}

		// 错误信息
		if (super.isNotEmpty(bussinessNetworkInfoListResponseEntityBodyMap.get("errorMsg"))) {
			this.errorMsg = objToString(bussinessNetworkInfoListResponseEntityBodyMap.get("errorMsg"));
		}

		// 随机字符串
		if (super.isNotEmpty(bussinessNetworkInfoListResponseEntityBodyMap.get("nonceStr"))) {
			this.nonceStr = objToString(bussinessNetworkInfoListResponseEntityBodyMap.get("nonceStr"));
		}

		// 机构信息列表
		if (super.isNotEmpty(bussinessNetworkInfoListResponseEntityBodyMap.get("branchInfoList"))) {
			this.branchInfoList = bussinessNetworkInfoListResponseEntityBodyMap.get("branchInfoList");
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
		if (this.isEmpty(this.branchInfoList)) {
			super.setMessage("该请求参数branchInfoList为空！");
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
		if(super.isNotEmpty(branchInfoList)) {
			sb.append("&branchInfoList=" + branchInfoList);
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
		String value = sb.toString();
		value = value.substring(1);
		return value;
	}

}
