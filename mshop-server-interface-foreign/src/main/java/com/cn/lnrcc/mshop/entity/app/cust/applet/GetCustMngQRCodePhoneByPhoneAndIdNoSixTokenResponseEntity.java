package com.cn.lnrcc.mshop.entity.app.cust.applet;

import java.util.HashMap;
import java.util.Map;

import com.cn.lnrcc.mshop.entity.BaseRespEntity;
/** 获取添加企微客户经理二维码手机号通过Token应答报文 */
public class GetCustMngQRCodePhoneByPhoneAndIdNoSixTokenResponseEntity extends BaseRespEntity {

	/** 错误码 */
	private String errorCode = null;

	/** 错误信息 */
	private String errorMsg = null;

	/** 随机字符串 */
	private String nonceStr = null;

	/** 人力资源编号 */
	private String hrNum = null;

	/** 员工名称 */
	private String staffName = null;

	/** 网点机构 */
	private String outletsOrg = null;

	/** 网点名称 */
	private String outletsName = null;

	/** 客户经理类型 */
	private String custMngType = null;

	/** 企微二维码地址 */
	private String qwsQRCodeAddr = null;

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
	 * @return 人力资源编号
	 */
	public String getHrNum() {
		return this.hrNum;
	}

	/**
	 * @param 人力资源编号
	 */
	public void setHrNum(String hrNum) {
		this.hrNum = hrNum;
	}

	/**
	 * @return 员工名称
	 */
	public String getStaffName() {
		return this.staffName;
	}

	/**
	 * @param 员工名称
	 */
	public void setStaffName(String staffName) {
		this.staffName = staffName;
	}

	/**
	 * @return 网点机构
	 */
	public String getOutletsOrg() {
		return this.outletsOrg;
	}

	/**
	 * @param 网点机构
	 */
	public void setOutletsOrg(String outletsOrg) {
		this.outletsOrg = outletsOrg;
	}

	/**
	 * @return 网点名称
	 */
	public String getOutletsName() {
		return this.outletsName;
	}

	/**
	 * @param 网点名称
	 */
	public void setOutletsName(String outletsName) {
		this.outletsName = outletsName;
	}

	/**
	 * @return 客户经理类型
	 */
	public String getCustMngType() {
		return this.custMngType;
	}

	/**
	 * @param 客户经理类型
	 */
	public void setCustMngType(String custMngType) {
		this.custMngType = custMngType;
	}

	/**
	 * @return 企微二维码地址
	 */
	public String getQwsQRCodeAddr() {
		return this.qwsQRCodeAddr;
	}

	/**
	 * @param 企微二维码地址
	 */
	public void setQwsQRCodeAddr(String qwsQRCodeAddr) {
		this.qwsQRCodeAddr = qwsQRCodeAddr;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getGetCustMngQRCodePhoneByPhoneAndIdNoSixTokenResponseEntityMap() {

		Map<String, Object> getCustMngQRCodePhoneByPhoneAndIdNoSixTokenResponseEntityMap = new HashMap<String, Object>();
		getCustMngQRCodePhoneByPhoneAndIdNoSixTokenResponseEntityMap.put("header", this.getGetCustMngQRCodePhoneByPhoneAndIdNoSixTokenResponseEntityHeaderMap());
		getCustMngQRCodePhoneByPhoneAndIdNoSixTokenResponseEntityMap.put("body", this.getGetCustMngQRCodePhoneByPhoneAndIdNoSixTokenResponseEntityBodyMap());
		return getCustMngQRCodePhoneByPhoneAndIdNoSixTokenResponseEntityMap;
	}

	/**
	 * @返回报文头Map报文格式
	 */
	public Map<String, Object> getGetCustMngQRCodePhoneByPhoneAndIdNoSixTokenResponseEntityHeaderMap() {

		return super.getRespEntityMap();
	}

	/**
	 * @返回报文体Map报文格式
	 */
	public Map<String, Object> getGetCustMngQRCodePhoneByPhoneAndIdNoSixTokenResponseEntityBodyMap() {

		Map<String, Object> getCustMngQRCodePhoneByPhoneAndIdNoSixTokenResponseEntityBodyMap = new HashMap<String, Object>();
		if (super.isNotEmpty(this.errorCode)) {
			// 错误码
			getCustMngQRCodePhoneByPhoneAndIdNoSixTokenResponseEntityBodyMap.put("errorCode", this.errorCode);
		}
		if (super.isNotEmpty(this.errorMsg)) {
			// 错误信息
			getCustMngQRCodePhoneByPhoneAndIdNoSixTokenResponseEntityBodyMap.put("errorMsg", this.errorMsg);
		}
		if (super.isNotEmpty(this.nonceStr)) {
			// 随机字符串
			getCustMngQRCodePhoneByPhoneAndIdNoSixTokenResponseEntityBodyMap.put("nonceStr", this.nonceStr);
		}
		if (super.isNotEmpty(this.hrNum)) {
			// 人力资源编号
			getCustMngQRCodePhoneByPhoneAndIdNoSixTokenResponseEntityBodyMap.put("hrNum", this.hrNum);
		}
		if (super.isNotEmpty(this.staffName)) {
			// 员工名称
			getCustMngQRCodePhoneByPhoneAndIdNoSixTokenResponseEntityBodyMap.put("staffName", this.staffName);
		}
		if (super.isNotEmpty(this.outletsOrg)) {
			// 网点机构
			getCustMngQRCodePhoneByPhoneAndIdNoSixTokenResponseEntityBodyMap.put("outletsOrg", this.outletsOrg);
		}
		if (super.isNotEmpty(this.outletsName)) {
			// 网点名称
			getCustMngQRCodePhoneByPhoneAndIdNoSixTokenResponseEntityBodyMap.put("outletsName", this.outletsName);
		}
		if (super.isNotEmpty(this.custMngType)) {
			// 客户经理类型
			getCustMngQRCodePhoneByPhoneAndIdNoSixTokenResponseEntityBodyMap.put("custMngType", this.custMngType);
		}
		if (super.isNotEmpty(this.qwsQRCodeAddr)) {
			// 企微二维码地址
			getCustMngQRCodePhoneByPhoneAndIdNoSixTokenResponseEntityBodyMap.put("qwsQRCodeAddr", this.qwsQRCodeAddr);
		}
		return getCustMngQRCodePhoneByPhoneAndIdNoSixTokenResponseEntityBodyMap;
	}

	/**
	 * @Map报文
	 */
	public void setGetCustMngQRCodePhoneByPhoneAndIdNoSixTokenResponseEntityMap(Map<String, Object> getCustMngQRCodePhoneByPhoneAndIdNoSixTokenResponseEntityMap) {

        this.setGetCustMngQRCodePhoneByPhoneAndIdNoSixTokenResponseEntityHeaderMap((Map<String, Object>) getCustMngQRCodePhoneByPhoneAndIdNoSixTokenResponseEntityMap.get("header"));
        this.setGetCustMngQRCodePhoneByPhoneAndIdNoSixTokenResponseEntityBodyMap((Map<String, Object>) getCustMngQRCodePhoneByPhoneAndIdNoSixTokenResponseEntityMap.get("body"));
	}

	/**
	 * @报文头Map报文
	 */
	public void setGetCustMngQRCodePhoneByPhoneAndIdNoSixTokenResponseEntityHeaderMap(Map<String, Object> getCustMngQRCodePhoneByPhoneAndIdNoSixTokenResponseEntityHeaderMap) {

        super.setRespEntityMap(getCustMngQRCodePhoneByPhoneAndIdNoSixTokenResponseEntityHeaderMap);
	}

	/**
	 * @报文体Map报文
	 */
	public void setGetCustMngQRCodePhoneByPhoneAndIdNoSixTokenResponseEntityBodyMap(Map<String, Object> getCustMngQRCodePhoneByPhoneAndIdNoSixTokenResponseEntityBodyMap) {

		// 错误码
		if (super.isNotEmpty(getCustMngQRCodePhoneByPhoneAndIdNoSixTokenResponseEntityBodyMap.get("errorCode"))) {
			this.errorCode = objToString(getCustMngQRCodePhoneByPhoneAndIdNoSixTokenResponseEntityBodyMap.get("errorCode"));
		}

		// 错误信息
		if (super.isNotEmpty(getCustMngQRCodePhoneByPhoneAndIdNoSixTokenResponseEntityBodyMap.get("errorMsg"))) {
			this.errorMsg = objToString(getCustMngQRCodePhoneByPhoneAndIdNoSixTokenResponseEntityBodyMap.get("errorMsg"));
		}

		// 随机字符串
		if (super.isNotEmpty(getCustMngQRCodePhoneByPhoneAndIdNoSixTokenResponseEntityBodyMap.get("nonceStr"))) {
			this.nonceStr = objToString(getCustMngQRCodePhoneByPhoneAndIdNoSixTokenResponseEntityBodyMap.get("nonceStr"));
		}

		// 人力资源编号
		if (super.isNotEmpty(getCustMngQRCodePhoneByPhoneAndIdNoSixTokenResponseEntityBodyMap.get("hrNum"))) {
			this.hrNum = objToString(getCustMngQRCodePhoneByPhoneAndIdNoSixTokenResponseEntityBodyMap.get("hrNum"));
		}

		// 员工名称
		if (super.isNotEmpty(getCustMngQRCodePhoneByPhoneAndIdNoSixTokenResponseEntityBodyMap.get("staffName"))) {
			this.staffName = objToString(getCustMngQRCodePhoneByPhoneAndIdNoSixTokenResponseEntityBodyMap.get("staffName"));
		}

		// 网点机构
		if (super.isNotEmpty(getCustMngQRCodePhoneByPhoneAndIdNoSixTokenResponseEntityBodyMap.get("outletsOrg"))) {
			this.outletsOrg = objToString(getCustMngQRCodePhoneByPhoneAndIdNoSixTokenResponseEntityBodyMap.get("outletsOrg"));
		}

		// 网点名称
		if (super.isNotEmpty(getCustMngQRCodePhoneByPhoneAndIdNoSixTokenResponseEntityBodyMap.get("outletsName"))) {
			this.outletsName = objToString(getCustMngQRCodePhoneByPhoneAndIdNoSixTokenResponseEntityBodyMap.get("outletsName"));
		}

		// 客户经理类型
		if (super.isNotEmpty(getCustMngQRCodePhoneByPhoneAndIdNoSixTokenResponseEntityBodyMap.get("custMngType"))) {
			this.custMngType = objToString(getCustMngQRCodePhoneByPhoneAndIdNoSixTokenResponseEntityBodyMap.get("custMngType"));
		}

		// 企微二维码地址
		if (super.isNotEmpty(getCustMngQRCodePhoneByPhoneAndIdNoSixTokenResponseEntityBodyMap.get("qwsQRCodeAddr"))) {
			this.qwsQRCodeAddr = objToString(getCustMngQRCodePhoneByPhoneAndIdNoSixTokenResponseEntityBodyMap.get("qwsQRCodeAddr"));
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
		if (this.isEmpty(this.custMngType)) {
			super.setMessage("该请求参数custMngType为空！");
			return false;
		}
		if (this.isEmpty(this.qwsQRCodeAddr)) {
			super.setMessage("该请求参数qwsQRCodeAddr为空！");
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
		if(super.isNotEmpty(custMngType)) {
			sb.append("&custMngType=" + custMngType);
		}
		if(super.isNotEmpty(errorCode)) {
			sb.append("&errorCode=" + errorCode);
		}
		if(super.isNotEmpty(errorMsg)) {
			sb.append("&errorMsg=" + errorMsg);
		}
		if(super.isNotEmpty(hrNum)) {
			sb.append("&hrNum=" + hrNum);
		}
		if(super.isNotEmpty(nonceStr)) {
			sb.append("&nonceStr=" + nonceStr);
		}
		if(super.isNotEmpty(outletsName)) {
			sb.append("&outletsName=" + outletsName);
		}
		if(super.isNotEmpty(outletsOrg)) {
			sb.append("&outletsOrg=" + outletsOrg);
		}
		if(super.isNotEmpty(qwsQRCodeAddr)) {
			sb.append("&qwsQRCodeAddr=" + qwsQRCodeAddr);
		}
		if(super.isNotEmpty(staffName)) {
			sb.append("&staffName=" + staffName);
		}
		String value = sb.toString();
		value = value.substring(1);
		return value;
	}

}
