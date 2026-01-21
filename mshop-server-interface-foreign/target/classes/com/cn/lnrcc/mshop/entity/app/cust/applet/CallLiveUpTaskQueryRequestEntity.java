package com.cn.lnrcc.mshop.entity.app.cust.applet;

import java.util.HashMap;
import java.util.Map;

import com.cn.lnrcc.mshop.entity.BaseReqEntity;
/** 调用排队任务查询请求报文 */
public class CallLiveUpTaskQueryRequestEntity extends BaseReqEntity {

	/** 随机字符串 */
	private String nonceStr = null;

	/** 商户号 */
	private String mchntNo = null;

	/** 客户唯一标识 */
	private String custTokenId = null;

	/** 队列日期 */
	private String queueDate = null;

	/** 队列号 */
	private String queueNum = null;

	/** 设备编号 */
	private String deviceNum = null;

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
	 * @return 商户号
	 */
	public String getMchntNo() {
		return this.mchntNo;
	}

	/**
	 * @param 商户号
	 */
	public void setMchntNo(String mchntNo) {
		this.mchntNo = mchntNo;
	}

	/**
	 * @return 客户唯一标识
	 */
	public String getCustTokenId() {
		return this.custTokenId;
	}

	/**
	 * @param 客户唯一标识
	 */
	public void setCustTokenId(String custTokenId) {
		this.custTokenId = custTokenId;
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
	 * @return 设备编号
	 */
	public String getDeviceNum() {
		return this.deviceNum;
	}

	/**
	 * @param 设备编号
	 */
	public void setDeviceNum(String deviceNum) {
		this.deviceNum = deviceNum;
	}

	/**
	 * 实例化接口
	 * @param mpParam 接收到的Map格式报文
	 */
	public static CallLiveUpTaskQueryRequestEntity getCallLiveUpTaskQueryRequestEntity(String appKey, Map<String, Object> mpParam) {
		CallLiveUpTaskQueryRequestEntity callLiveUpTaskQueryRequestEntity = new CallLiveUpTaskQueryRequestEntity();
		callLiveUpTaskQueryRequestEntity.setAppKey(appKey);
		callLiveUpTaskQueryRequestEntity.setCallLiveUpTaskQueryRequestEntityMap(mpParam);
		return callLiveUpTaskQueryRequestEntity;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getCallLiveUpTaskQueryRequestEntityMap() {

		Map<String, Object> callLiveUpTaskQueryRequestEntityMap = new HashMap<String, Object>();
		callLiveUpTaskQueryRequestEntityMap.put("header", this.getCallLiveUpTaskQueryRequestEntityHeaderMap());
		callLiveUpTaskQueryRequestEntityMap.put("body", this.getCallLiveUpTaskQueryRequestEntityBodyMap());
		return callLiveUpTaskQueryRequestEntityMap;
	}

	/**
	 * @返回报文头Map报文格式
	 */
	public Map<String, Object> getCallLiveUpTaskQueryRequestEntityHeaderMap() {

		return super.getReqEntityMap();
	}

	/**
	 * @返回报文体Map报文格式
	 */
	public Map<String, Object> getCallLiveUpTaskQueryRequestEntityBodyMap() {

		Map<String, Object> callLiveUpTaskQueryRequestEntityBodyMap = new HashMap<String, Object>();
		if (super.isNotEmpty(this.nonceStr)) {
			// 随机字符串
			callLiveUpTaskQueryRequestEntityBodyMap.put("nonceStr", this.nonceStr);
		}
		if (super.isNotEmpty(this.mchntNo)) {
			// 商户号
			callLiveUpTaskQueryRequestEntityBodyMap.put("mchntNo", this.mchntNo);
		}
		if (super.isNotEmpty(this.custTokenId)) {
			// 客户唯一标识
			callLiveUpTaskQueryRequestEntityBodyMap.put("custTokenId", this.custTokenId);
		}
		if (super.isNotEmpty(this.queueDate)) {
			// 队列日期
			callLiveUpTaskQueryRequestEntityBodyMap.put("queueDate", this.queueDate);
		}
		if (super.isNotEmpty(this.queueNum)) {
			// 队列号
			callLiveUpTaskQueryRequestEntityBodyMap.put("queueNum", this.queueNum);
		}
		if (super.isNotEmpty(this.deviceNum)) {
			// 设备编号
			callLiveUpTaskQueryRequestEntityBodyMap.put("deviceNum", this.deviceNum);
		}
		return callLiveUpTaskQueryRequestEntityBodyMap;
	}

	/**
	 * @Map报文
	 */
	public void setCallLiveUpTaskQueryRequestEntityMap(Map<String, Object> callLiveUpTaskQueryRequestEntityMap) {

        this.setCallLiveUpTaskQueryRequestEntityHeaderMap((Map<String, Object>) callLiveUpTaskQueryRequestEntityMap.get("header"));
        this.setCallLiveUpTaskQueryRequestEntityBodyMap((Map<String, Object>) callLiveUpTaskQueryRequestEntityMap.get("body"));
	}

	/**
	 * @报文头Map报文
	 */
	public void setCallLiveUpTaskQueryRequestEntityHeaderMap(Map<String, Object> callLiveUpTaskQueryRequestEntityHeaderMap) {

        super.setReqEntityMap(callLiveUpTaskQueryRequestEntityHeaderMap);
	}

	/**
	 * @报文体Map报文
	 */
	public void setCallLiveUpTaskQueryRequestEntityBodyMap(Map<String, Object> callLiveUpTaskQueryRequestEntityBodyMap) {

		// 随机字符串
		if (super.isNotEmpty(callLiveUpTaskQueryRequestEntityBodyMap.get("nonceStr"))) {
			this.nonceStr = objToString(callLiveUpTaskQueryRequestEntityBodyMap.get("nonceStr"));
		}

		// 商户号
		if (super.isNotEmpty(callLiveUpTaskQueryRequestEntityBodyMap.get("mchntNo"))) {
			this.mchntNo = objToString(callLiveUpTaskQueryRequestEntityBodyMap.get("mchntNo"));
		}

		// 客户唯一标识
		if (super.isNotEmpty(callLiveUpTaskQueryRequestEntityBodyMap.get("custTokenId"))) {
			this.custTokenId = objToString(callLiveUpTaskQueryRequestEntityBodyMap.get("custTokenId"));
		}

		// 队列日期
		if (super.isNotEmpty(callLiveUpTaskQueryRequestEntityBodyMap.get("queueDate"))) {
			this.queueDate = objToString(callLiveUpTaskQueryRequestEntityBodyMap.get("queueDate"));
		}

		// 队列号
		if (super.isNotEmpty(callLiveUpTaskQueryRequestEntityBodyMap.get("queueNum"))) {
			this.queueNum = objToString(callLiveUpTaskQueryRequestEntityBodyMap.get("queueNum"));
		}

		// 设备编号
		if (super.isNotEmpty(callLiveUpTaskQueryRequestEntityBodyMap.get("deviceNum"))) {
			this.deviceNum = objToString(callLiveUpTaskQueryRequestEntityBodyMap.get("deviceNum"));
		}

	}

	/**
	 * 对报文摘要信息校验
	 * @return true:校验摘要信息正常 false:校验摘要信息异常
	 */
	public boolean checkDigest() {
		String digest = this.toString() + "&timestamp=" + super.getTimestamp() + super.getAppKey();
		return super.checkDigest(digest);
	}

	/**
	 * 对报文中非空字段校验
	 * @return true:校验必须字段正常 false:校验必须字段异常
	 */
	public boolean checkIsEmpty() {
		if (this.isEmpty(this.nonceStr)) {
			super.setMessage("该请求参数nonceStr为空！");
			return false;
		}
		if (this.isEmpty(this.mchntNo)) {
			super.setMessage("该请求参数mchntNo为空！");
			return false;
		}
		if (this.isEmpty(this.custTokenId)) {
			super.setMessage("该请求参数custTokenId为空！");
			return false;
		}
		if (this.isEmpty(this.deviceNum)) {
			super.setMessage("该请求参数deviceNum为空！");
			return false;
		}
		return true;
	}

	/**
	 * 对报文中规定最大长度的字段校验
	 * @return true:校验规定最大长度的字段正常 false:校验规定最大长度的字段异常
	 */
	public boolean checkOverBit() {
		if (this.isNotEmpty(this.nonceStr) && this.nonceStr.length() > 32) {
			super.setMessage("该请求参数nonceStr:[" + this.nonceStr + "]超过规定最大长度（32位）！");
			return false;
		}
		if (this.isNotEmpty(this.mchntNo) && this.mchntNo.length() > 15) {
			super.setMessage("该请求参数mchntNo:[" + this.mchntNo + "]超过规定最大长度（15位）！");
			return false;
		}
		if (this.isNotEmpty(this.custTokenId) && this.custTokenId.length() > 32) {
			super.setMessage("该请求参数custTokenId:[" + this.custTokenId + "]超过规定最大长度（32位）！");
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
		if (this.isNotEmpty(this.deviceNum) && this.deviceNum.length() > 128) {
			super.setMessage("该请求参数deviceNum:[" + this.deviceNum + "]超过规定最大长度（128位）！");
			return false;
		}
		return true;
	}

	public String toString() {
		StringBuilder sb = new StringBuilder();
		if(super.isNotEmpty(custTokenId)) {
			sb.append("&custTokenId=" + custTokenId);
		}
		if(super.isNotEmpty(deviceNum)) {
			sb.append("&deviceNum=" + deviceNum);
		}
		if(super.isNotEmpty(mchntNo)) {
			sb.append("&mchntNo=" + mchntNo);
		}
		if(super.isNotEmpty(nonceStr)) {
			sb.append("&nonceStr=" + nonceStr);
		}
		if(super.isNotEmpty(queueDate)) {
			sb.append("&queueDate=" + queueDate);
		}
		if(super.isNotEmpty(queueNum)) {
			sb.append("&queueNum=" + queueNum);
		}
		String value = sb.toString();
		value = value.substring(1);
		return value;
	}

}
