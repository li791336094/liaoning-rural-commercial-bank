package com.cn.lnrcc.mshop.entity.app.cust.applet;

import java.util.HashMap;
import java.util.Map;

import com.cn.lnrcc.mshop.entity.BaseRespEntity;
/** ORC识别预约应答报文 */
public class ORCDistSubsResponseEntity extends BaseRespEntity {

	/** 错误码 */
	private String errorCode = null;

	/** 错误信息 */
	private String errorMsg = null;

	/** 随机字符串 */
	private String nonceStr = null;

	/** 姓名 */
	private String sname = null;

	/** 身份证号 */
	private String pidNo = null;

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
	 * @return 姓名
	 */
	public String getSname() {
		return this.sname;
	}

	/**
	 * @param 姓名
	 */
	public void setSname(String sname) {
		this.sname = sname;
	}

	/**
	 * @return 身份证号
	 */
	public String getPidNo() {
		return this.pidNo;
	}

	/**
	 * @param 身份证号
	 */
	public void setPidNo(String pidNo) {
		this.pidNo = pidNo;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getORCDistSubsResponseEntityMap() {

		Map<String, Object> oRCDistSubsResponseEntityMap = new HashMap<String, Object>();
		oRCDistSubsResponseEntityMap.put("header", this.getORCDistSubsResponseEntityHeaderMap());
		oRCDistSubsResponseEntityMap.put("body", this.getORCDistSubsResponseEntityBodyMap());
		return oRCDistSubsResponseEntityMap;
	}

	/**
	 * @返回报文头Map报文格式
	 */
	public Map<String, Object> getORCDistSubsResponseEntityHeaderMap() {

		return super.getRespEntityMap();
	}

	/**
	 * @返回报文体Map报文格式
	 */
	public Map<String, Object> getORCDistSubsResponseEntityBodyMap() {

		Map<String, Object> oRCDistSubsResponseEntityBodyMap = new HashMap<String, Object>();
		if (super.isNotEmpty(this.errorCode)) {
			// 错误码
			oRCDistSubsResponseEntityBodyMap.put("errorCode", this.errorCode);
		}
		if (super.isNotEmpty(this.errorMsg)) {
			// 错误信息
			oRCDistSubsResponseEntityBodyMap.put("errorMsg", this.errorMsg);
		}
		if (super.isNotEmpty(this.nonceStr)) {
			// 随机字符串
			oRCDistSubsResponseEntityBodyMap.put("nonceStr", this.nonceStr);
		}
		if (super.isNotEmpty(this.sname)) {
			// 姓名
			oRCDistSubsResponseEntityBodyMap.put("sname", this.sname);
		}
		if (super.isNotEmpty(this.pidNo)) {
			// 身份证号
			oRCDistSubsResponseEntityBodyMap.put("pidNo", this.pidNo);
		}
		return oRCDistSubsResponseEntityBodyMap;
	}

	/**
	 * @Map报文
	 */
	public void setORCDistSubsResponseEntityMap(Map<String, Object> oRCDistSubsResponseEntityMap) {

        this.setORCDistSubsResponseEntityHeaderMap((Map<String, Object>) oRCDistSubsResponseEntityMap.get("header"));
        this.setORCDistSubsResponseEntityBodyMap((Map<String, Object>) oRCDistSubsResponseEntityMap.get("body"));
	}

	/**
	 * @报文头Map报文
	 */
	public void setORCDistSubsResponseEntityHeaderMap(Map<String, Object> oRCDistSubsResponseEntityHeaderMap) {

        super.setRespEntityMap(oRCDistSubsResponseEntityHeaderMap);
	}

	/**
	 * @报文体Map报文
	 */
	public void setORCDistSubsResponseEntityBodyMap(Map<String, Object> oRCDistSubsResponseEntityBodyMap) {

		// 错误码
		if (super.isNotEmpty(oRCDistSubsResponseEntityBodyMap.get("errorCode"))) {
			this.errorCode = objToString(oRCDistSubsResponseEntityBodyMap.get("errorCode"));
		}

		// 错误信息
		if (super.isNotEmpty(oRCDistSubsResponseEntityBodyMap.get("errorMsg"))) {
			this.errorMsg = objToString(oRCDistSubsResponseEntityBodyMap.get("errorMsg"));
		}

		// 随机字符串
		if (super.isNotEmpty(oRCDistSubsResponseEntityBodyMap.get("nonceStr"))) {
			this.nonceStr = objToString(oRCDistSubsResponseEntityBodyMap.get("nonceStr"));
		}

		// 姓名
		if (super.isNotEmpty(oRCDistSubsResponseEntityBodyMap.get("sname"))) {
			this.sname = objToString(oRCDistSubsResponseEntityBodyMap.get("sname"));
		}

		// 身份证号
		if (super.isNotEmpty(oRCDistSubsResponseEntityBodyMap.get("pidNo"))) {
			this.pidNo = objToString(oRCDistSubsResponseEntityBodyMap.get("pidNo"));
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
		if (this.isEmpty(this.sname)) {
			super.setMessage("该请求参数sname为空！");
			return false;
		}
		if (this.isEmpty(this.pidNo)) {
			super.setMessage("该请求参数pidNo为空！");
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
		if(super.isNotEmpty(errorCode)) {
			sb.append("&errorCode=" + errorCode);
		}
		if(super.isNotEmpty(errorMsg)) {
			sb.append("&errorMsg=" + errorMsg);
		}
		if(super.isNotEmpty(nonceStr)) {
			sb.append("&nonceStr=" + nonceStr);
		}
		if(super.isNotEmpty(pidNo)) {
			sb.append("&pidNo=" + pidNo);
		}
		if(super.isNotEmpty(sname)) {
			sb.append("&sname=" + sname);
		}
		String value = sb.toString();
		value = value.substring(1);
		return value;
	}

}
