package com.cn.lnrcc.mshop.entity.app.cust.applet;

import java.util.HashMap;
import java.util.Map;

import com.cn.lnrcc.mshop.entity.BaseRespEntity;
/** 调用排队任务查询应答报文 */
public class CallLiveUpTaskQueryResponseEntity extends BaseRespEntity {

	/** 错误码 */
	private String errorCode = null;

	/** 错误信息 */
	private String errorMsg = null;

	/** 随机字符串 */
	private String nonceStr = null;

	/** 排队人数 */
	private String waitingNum = null;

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
	 * @return 排队人数
	 */
	public String getWaitingNum() {
		return this.waitingNum;
	}

	/**
	 * @param 排队人数
	 */
	public void setWaitingNum(String waitingNum) {
		this.waitingNum = waitingNum;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getCallLiveUpTaskQueryResponseEntityMap() {

		Map<String, Object> callLiveUpTaskQueryResponseEntityMap = new HashMap<String, Object>();
		callLiveUpTaskQueryResponseEntityMap.put("header", this.getCallLiveUpTaskQueryResponseEntityHeaderMap());
		callLiveUpTaskQueryResponseEntityMap.put("body", this.getCallLiveUpTaskQueryResponseEntityBodyMap());
		return callLiveUpTaskQueryResponseEntityMap;
	}

	/**
	 * @返回报文头Map报文格式
	 */
	public Map<String, Object> getCallLiveUpTaskQueryResponseEntityHeaderMap() {

		return super.getRespEntityMap();
	}

	/**
	 * @返回报文体Map报文格式
	 */
	public Map<String, Object> getCallLiveUpTaskQueryResponseEntityBodyMap() {

		Map<String, Object> callLiveUpTaskQueryResponseEntityBodyMap = new HashMap<String, Object>();
		if (super.isNotEmpty(this.errorCode)) {
			// 错误码
			callLiveUpTaskQueryResponseEntityBodyMap.put("errorCode", this.errorCode);
		}
		if (super.isNotEmpty(this.errorMsg)) {
			// 错误信息
			callLiveUpTaskQueryResponseEntityBodyMap.put("errorMsg", this.errorMsg);
		}
		if (super.isNotEmpty(this.nonceStr)) {
			// 随机字符串
			callLiveUpTaskQueryResponseEntityBodyMap.put("nonceStr", this.nonceStr);
		}
		if (super.isNotEmpty(this.waitingNum)) {
			// 排队人数
			callLiveUpTaskQueryResponseEntityBodyMap.put("waitingNum", this.waitingNum);
		}
		return callLiveUpTaskQueryResponseEntityBodyMap;
	}

	/**
	 * @Map报文
	 */
	public void setCallLiveUpTaskQueryResponseEntityMap(Map<String, Object> callLiveUpTaskQueryResponseEntityMap) {

        this.setCallLiveUpTaskQueryResponseEntityHeaderMap((Map<String, Object>) callLiveUpTaskQueryResponseEntityMap.get("header"));
        this.setCallLiveUpTaskQueryResponseEntityBodyMap((Map<String, Object>) callLiveUpTaskQueryResponseEntityMap.get("body"));
	}

	/**
	 * @报文头Map报文
	 */
	public void setCallLiveUpTaskQueryResponseEntityHeaderMap(Map<String, Object> callLiveUpTaskQueryResponseEntityHeaderMap) {

        super.setRespEntityMap(callLiveUpTaskQueryResponseEntityHeaderMap);
	}

	/**
	 * @报文体Map报文
	 */
	public void setCallLiveUpTaskQueryResponseEntityBodyMap(Map<String, Object> callLiveUpTaskQueryResponseEntityBodyMap) {

		// 错误码
		if (super.isNotEmpty(callLiveUpTaskQueryResponseEntityBodyMap.get("errorCode"))) {
			this.errorCode = objToString(callLiveUpTaskQueryResponseEntityBodyMap.get("errorCode"));
		}

		// 错误信息
		if (super.isNotEmpty(callLiveUpTaskQueryResponseEntityBodyMap.get("errorMsg"))) {
			this.errorMsg = objToString(callLiveUpTaskQueryResponseEntityBodyMap.get("errorMsg"));
		}

		// 随机字符串
		if (super.isNotEmpty(callLiveUpTaskQueryResponseEntityBodyMap.get("nonceStr"))) {
			this.nonceStr = objToString(callLiveUpTaskQueryResponseEntityBodyMap.get("nonceStr"));
		}

		// 排队人数
		if (super.isNotEmpty(callLiveUpTaskQueryResponseEntityBodyMap.get("waitingNum"))) {
			this.waitingNum = objToString(callLiveUpTaskQueryResponseEntityBodyMap.get("waitingNum"));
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
		if (this.isNotEmpty(this.waitingNum) && this.waitingNum.length() > 4) {
			super.setMessage("该请求参数waitingNum:[" + this.waitingNum + "]超过规定最大长度（4位）！");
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
		if(super.isNotEmpty(waitingNum)) {
			sb.append("&waitingNum=" + waitingNum);
		}
		String value = sb.toString();
		value = value.substring(1);
		return value;
	}

}
