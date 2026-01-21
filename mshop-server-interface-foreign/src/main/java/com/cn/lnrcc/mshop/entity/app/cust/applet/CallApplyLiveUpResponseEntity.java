package com.cn.lnrcc.mshop.entity.app.cust.applet;

import java.util.HashMap;
import java.util.Map;

import com.cn.lnrcc.mshop.entity.BaseRespEntity;
/** 调用申请排队应答报文 */
public class CallApplyLiveUpResponseEntity extends BaseRespEntity {

	/** 错误码 */
	private String errorCode = null;

	/** 错误信息 */
	private String errorMsg = null;

	/** 随机字符串 */
	private String nonceStr = null;

	/** 队列日期 */
	private String queueDate = null;

	/** 队列号 */
	private String queueNum = null;

	/** 队列标志 */
	private String queueFlag = null;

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
	 * @return 队列日期
	 */
	public String getQueueDate() {
		return this.queueDate;
	}

	/**
	 * @param 队列日期
	 */
	public void setQueueDate(String queueDate) {
		this.queueDate = queueDate;
	}

	/**
	 * @return 队列号
	 */
	public String getQueueNum() {
		return this.queueNum;
	}

	/**
	 * @param 队列号
	 */
	public void setQueueNum(String queueNum) {
		this.queueNum = queueNum;
	}

	/**
	 * @return 队列标志
	 */
	public String getQueueFlag() {
		return this.queueFlag;
	}

	/**
	 * @param 队列标志
	 */
	public void setQueueFlag(String queueFlag) {
		this.queueFlag = queueFlag;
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
	public Map<String, Object> getCallApplyLiveUpResponseEntityMap() {

		Map<String, Object> callApplyLiveUpResponseEntityMap = new HashMap<String, Object>();
		callApplyLiveUpResponseEntityMap.put("header", this.getCallApplyLiveUpResponseEntityHeaderMap());
		callApplyLiveUpResponseEntityMap.put("body", this.getCallApplyLiveUpResponseEntityBodyMap());
		return callApplyLiveUpResponseEntityMap;
	}

	/**
	 * @返回报文头Map报文格式
	 */
	public Map<String, Object> getCallApplyLiveUpResponseEntityHeaderMap() {

		return super.getRespEntityMap();
	}

	/**
	 * @返回报文体Map报文格式
	 */
	public Map<String, Object> getCallApplyLiveUpResponseEntityBodyMap() {

		Map<String, Object> callApplyLiveUpResponseEntityBodyMap = new HashMap<String, Object>();
		if (super.isNotEmpty(this.errorCode)) {
			// 错误码
			callApplyLiveUpResponseEntityBodyMap.put("errorCode", this.errorCode);
		}
		if (super.isNotEmpty(this.errorMsg)) {
			// 错误信息
			callApplyLiveUpResponseEntityBodyMap.put("errorMsg", this.errorMsg);
		}
		if (super.isNotEmpty(this.nonceStr)) {
			// 随机字符串
			callApplyLiveUpResponseEntityBodyMap.put("nonceStr", this.nonceStr);
		}
		if (super.isNotEmpty(this.queueDate)) {
			// 队列日期
			callApplyLiveUpResponseEntityBodyMap.put("queueDate", this.queueDate);
		}
		if (super.isNotEmpty(this.queueNum)) {
			// 队列号
			callApplyLiveUpResponseEntityBodyMap.put("queueNum", this.queueNum);
		}
		if (super.isNotEmpty(this.queueFlag)) {
			// 队列标志
			callApplyLiveUpResponseEntityBodyMap.put("queueFlag", this.queueFlag);
		}
		if (super.isNotEmpty(this.waitingNum)) {
			// 排队人数
			callApplyLiveUpResponseEntityBodyMap.put("waitingNum", this.waitingNum);
		}
		return callApplyLiveUpResponseEntityBodyMap;
	}

	/**
	 * @Map报文
	 */
	public void setCallApplyLiveUpResponseEntityMap(Map<String, Object> callApplyLiveUpResponseEntityMap) {

        this.setCallApplyLiveUpResponseEntityHeaderMap((Map<String, Object>) callApplyLiveUpResponseEntityMap.get("header"));
        this.setCallApplyLiveUpResponseEntityBodyMap((Map<String, Object>) callApplyLiveUpResponseEntityMap.get("body"));
	}

	/**
	 * @报文头Map报文
	 */
	public void setCallApplyLiveUpResponseEntityHeaderMap(Map<String, Object> callApplyLiveUpResponseEntityHeaderMap) {

        super.setRespEntityMap(callApplyLiveUpResponseEntityHeaderMap);
	}

	/**
	 * @报文体Map报文
	 */
	public void setCallApplyLiveUpResponseEntityBodyMap(Map<String, Object> callApplyLiveUpResponseEntityBodyMap) {

		// 错误码
		if (super.isNotEmpty(callApplyLiveUpResponseEntityBodyMap.get("errorCode"))) {
			this.errorCode = objToString(callApplyLiveUpResponseEntityBodyMap.get("errorCode"));
		}

		// 错误信息
		if (super.isNotEmpty(callApplyLiveUpResponseEntityBodyMap.get("errorMsg"))) {
			this.errorMsg = objToString(callApplyLiveUpResponseEntityBodyMap.get("errorMsg"));
		}

		// 随机字符串
		if (super.isNotEmpty(callApplyLiveUpResponseEntityBodyMap.get("nonceStr"))) {
			this.nonceStr = objToString(callApplyLiveUpResponseEntityBodyMap.get("nonceStr"));
		}

		// 队列日期
		if (super.isNotEmpty(callApplyLiveUpResponseEntityBodyMap.get("queueDate"))) {
			this.queueDate = objToString(callApplyLiveUpResponseEntityBodyMap.get("queueDate"));
		}

		// 队列号
		if (super.isNotEmpty(callApplyLiveUpResponseEntityBodyMap.get("queueNum"))) {
			this.queueNum = objToString(callApplyLiveUpResponseEntityBodyMap.get("queueNum"));
		}

		// 队列标志
		if (super.isNotEmpty(callApplyLiveUpResponseEntityBodyMap.get("queueFlag"))) {
			this.queueFlag = objToString(callApplyLiveUpResponseEntityBodyMap.get("queueFlag"));
		}

		// 排队人数
		if (super.isNotEmpty(callApplyLiveUpResponseEntityBodyMap.get("waitingNum"))) {
			this.waitingNum = objToString(callApplyLiveUpResponseEntityBodyMap.get("waitingNum"));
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
		if (this.isNotEmpty(this.queueDate) && this.queueDate.length() > 8) {
			super.setMessage("该请求参数queueDate:[" + this.queueDate + "]超过规定最大长度（8位）！");
			return false;
		}
		if (this.isNotEmpty(this.queueNum) && this.queueNum.length() > 16) {
			super.setMessage("该请求参数queueNum:[" + this.queueNum + "]超过规定最大长度（16位）！");
			return false;
		}
		if (this.isNotEmpty(this.queueFlag) && this.queueFlag.length() > 1) {
			super.setMessage("该请求参数queueFlag:[" + this.queueFlag + "]超过规定最大长度（1位）！");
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
		if(super.isNotEmpty(queueDate)) {
			sb.append("&queueDate=" + queueDate);
		}
		if(super.isNotEmpty(queueFlag)) {
			sb.append("&queueFlag=" + queueFlag);
		}
		if(super.isNotEmpty(queueNum)) {
			sb.append("&queueNum=" + queueNum);
		}
		if(super.isNotEmpty(waitingNum)) {
			sb.append("&waitingNum=" + waitingNum);
		}
		String value = sb.toString();
		value = value.substring(1);
		return value;
	}

}
