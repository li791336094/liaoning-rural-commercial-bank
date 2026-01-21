package com.cn.lnrcc.mshop.entity.app.cust.applet;

import java.util.HashMap;
import java.util.Map;

import com.cn.lnrcc.mshop.entity.BaseRespEntity;
/** 获取网点信息应答报文 */
public class GetOutletsInfoResponseEntity extends BaseRespEntity {

	/** 错误码 */
	private String errorCode = null;

	/** 错误信息 */
	private String errorMsg = null;

	/** 随机字符串 */
	private String nonceStr = null;

	/** 网点中文名称 */
	private String outletsCnName = null;

	/** 网点营业开始时间 */
	private String outletsDobusiStartTime = null;

	/** 网点营业结束时间 */
	private String outletsDobusiEndTime = null;

	/** 网点服务电话 */
	private String outletsServerTel = null;

	/** 网点网点地址 */
	private String outletsOutletsAddr = null;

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
	 * @return 网点中文名称
	 */
	public String getOutletsCnName() {
		return this.outletsCnName;
	}

	/**
	 * @param 网点中文名称
	 */
	public void setOutletsCnName(String outletsCnName) {
		this.outletsCnName = outletsCnName;
	}

	/**
	 * @return 网点营业开始时间
	 */
	public String getOutletsDobusiStartTime() {
		return this.outletsDobusiStartTime;
	}

	/**
	 * @param 网点营业开始时间
	 */
	public void setOutletsDobusiStartTime(String outletsDobusiStartTime) {
		this.outletsDobusiStartTime = outletsDobusiStartTime;
	}

	/**
	 * @return 网点营业结束时间
	 */
	public String getOutletsDobusiEndTime() {
		return this.outletsDobusiEndTime;
	}

	/**
	 * @param 网点营业结束时间
	 */
	public void setOutletsDobusiEndTime(String outletsDobusiEndTime) {
		this.outletsDobusiEndTime = outletsDobusiEndTime;
	}

	/**
	 * @return 网点服务电话
	 */
	public String getOutletsServerTel() {
		return this.outletsServerTel;
	}

	/**
	 * @param 网点服务电话
	 */
	public void setOutletsServerTel(String outletsServerTel) {
		this.outletsServerTel = outletsServerTel;
	}

	/**
	 * @return 网点网点地址
	 */
	public String getOutletsOutletsAddr() {
		return this.outletsOutletsAddr;
	}

	/**
	 * @param 网点网点地址
	 */
	public void setOutletsOutletsAddr(String outletsOutletsAddr) {
		this.outletsOutletsAddr = outletsOutletsAddr;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getGetOutletsInfoResponseEntityMap() {

		Map<String, Object> getOutletsInfoResponseEntityMap = new HashMap<String, Object>();
		getOutletsInfoResponseEntityMap.put("header", this.getGetOutletsInfoResponseEntityHeaderMap());
		getOutletsInfoResponseEntityMap.put("body", this.getGetOutletsInfoResponseEntityBodyMap());
		return getOutletsInfoResponseEntityMap;
	}

	/**
	 * @返回报文头Map报文格式
	 */
	public Map<String, Object> getGetOutletsInfoResponseEntityHeaderMap() {

		return super.getRespEntityMap();
	}

	/**
	 * @返回报文体Map报文格式
	 */
	public Map<String, Object> getGetOutletsInfoResponseEntityBodyMap() {

		Map<String, Object> getOutletsInfoResponseEntityBodyMap = new HashMap<String, Object>();
		if (super.isNotEmpty(this.errorCode)) {
			// 错误码
			getOutletsInfoResponseEntityBodyMap.put("errorCode", this.errorCode);
		}
		if (super.isNotEmpty(this.errorMsg)) {
			// 错误信息
			getOutletsInfoResponseEntityBodyMap.put("errorMsg", this.errorMsg);
		}
		if (super.isNotEmpty(this.nonceStr)) {
			// 随机字符串
			getOutletsInfoResponseEntityBodyMap.put("nonceStr", this.nonceStr);
		}
		if (super.isNotEmpty(this.outletsCnName)) {
			// 网点中文名称
			getOutletsInfoResponseEntityBodyMap.put("outletsCnName", this.outletsCnName);
		}
		if (super.isNotEmpty(this.outletsDobusiStartTime)) {
			// 网点营业开始时间
			getOutletsInfoResponseEntityBodyMap.put("outletsDobusiStartTime", this.outletsDobusiStartTime);
		}
		if (super.isNotEmpty(this.outletsDobusiEndTime)) {
			// 网点营业结束时间
			getOutletsInfoResponseEntityBodyMap.put("outletsDobusiEndTime", this.outletsDobusiEndTime);
		}
		if (super.isNotEmpty(this.outletsServerTel)) {
			// 网点服务电话
			getOutletsInfoResponseEntityBodyMap.put("outletsServerTel", this.outletsServerTel);
		}
		if (super.isNotEmpty(this.outletsOutletsAddr)) {
			// 网点网点地址
			getOutletsInfoResponseEntityBodyMap.put("outletsOutletsAddr", this.outletsOutletsAddr);
		}
		return getOutletsInfoResponseEntityBodyMap;
	}

	/**
	 * @Map报文
	 */
	public void setGetOutletsInfoResponseEntityMap(Map<String, Object> getOutletsInfoResponseEntityMap) {

        this.setGetOutletsInfoResponseEntityHeaderMap((Map<String, Object>) getOutletsInfoResponseEntityMap.get("header"));
        this.setGetOutletsInfoResponseEntityBodyMap((Map<String, Object>) getOutletsInfoResponseEntityMap.get("body"));
	}

	/**
	 * @报文头Map报文
	 */
	public void setGetOutletsInfoResponseEntityHeaderMap(Map<String, Object> getOutletsInfoResponseEntityHeaderMap) {

        super.setRespEntityMap(getOutletsInfoResponseEntityHeaderMap);
	}

	/**
	 * @报文体Map报文
	 */
	public void setGetOutletsInfoResponseEntityBodyMap(Map<String, Object> getOutletsInfoResponseEntityBodyMap) {

		// 错误码
		if (super.isNotEmpty(getOutletsInfoResponseEntityBodyMap.get("errorCode"))) {
			this.errorCode = objToString(getOutletsInfoResponseEntityBodyMap.get("errorCode"));
		}

		// 错误信息
		if (super.isNotEmpty(getOutletsInfoResponseEntityBodyMap.get("errorMsg"))) {
			this.errorMsg = objToString(getOutletsInfoResponseEntityBodyMap.get("errorMsg"));
		}

		// 随机字符串
		if (super.isNotEmpty(getOutletsInfoResponseEntityBodyMap.get("nonceStr"))) {
			this.nonceStr = objToString(getOutletsInfoResponseEntityBodyMap.get("nonceStr"));
		}

		// 网点中文名称
		if (super.isNotEmpty(getOutletsInfoResponseEntityBodyMap.get("outletsCnName"))) {
			this.outletsCnName = objToString(getOutletsInfoResponseEntityBodyMap.get("outletsCnName"));
		}

		// 网点营业开始时间
		if (super.isNotEmpty(getOutletsInfoResponseEntityBodyMap.get("outletsDobusiStartTime"))) {
			this.outletsDobusiStartTime = objToString(getOutletsInfoResponseEntityBodyMap.get("outletsDobusiStartTime"));
		}

		// 网点营业结束时间
		if (super.isNotEmpty(getOutletsInfoResponseEntityBodyMap.get("outletsDobusiEndTime"))) {
			this.outletsDobusiEndTime = objToString(getOutletsInfoResponseEntityBodyMap.get("outletsDobusiEndTime"));
		}

		// 网点服务电话
		if (super.isNotEmpty(getOutletsInfoResponseEntityBodyMap.get("outletsServerTel"))) {
			this.outletsServerTel = objToString(getOutletsInfoResponseEntityBodyMap.get("outletsServerTel"));
		}

		// 网点网点地址
		if (super.isNotEmpty(getOutletsInfoResponseEntityBodyMap.get("outletsOutletsAddr"))) {
			this.outletsOutletsAddr = objToString(getOutletsInfoResponseEntityBodyMap.get("outletsOutletsAddr"));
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
		if(super.isNotEmpty(errorCode)) {
			sb.append("&errorCode=" + errorCode);
		}
		if(super.isNotEmpty(errorMsg)) {
			sb.append("&errorMsg=" + errorMsg);
		}
		if(super.isNotEmpty(nonceStr)) {
			sb.append("&nonceStr=" + nonceStr);
		}
		if(super.isNotEmpty(outletsCnName)) {
			sb.append("&outletsCnName=" + outletsCnName);
		}
		if(super.isNotEmpty(outletsDobusiEndTime)) {
			sb.append("&outletsDobusiEndTime=" + outletsDobusiEndTime);
		}
		if(super.isNotEmpty(outletsDobusiStartTime)) {
			sb.append("&outletsDobusiStartTime=" + outletsDobusiStartTime);
		}
		if(super.isNotEmpty(outletsOutletsAddr)) {
			sb.append("&outletsOutletsAddr=" + outletsOutletsAddr);
		}
		if(super.isNotEmpty(outletsServerTel)) {
			sb.append("&outletsServerTel=" + outletsServerTel);
		}
		String value = sb.toString();
		value = value.substring(1);
		return value;
	}

}
