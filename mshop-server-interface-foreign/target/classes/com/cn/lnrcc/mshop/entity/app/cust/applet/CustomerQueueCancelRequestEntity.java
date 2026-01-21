package com.cn.lnrcc.mshop.entity.app.cust.applet;

import java.util.HashMap;
import java.util.Map;

import com.cn.lnrcc.mshop.entity.BaseReqEntity;
/** 客户排队取消请求报文 */
public class CustomerQueueCancelRequestEntity extends BaseReqEntity {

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

	/** 设备类型 */
	private String deviceType = null;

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
	 * @return 设备类型
	 */
	public String getDeviceType() {
		return this.deviceType;
	}

	/**
	 * @param 设备类型
	 */
	public void setDeviceType(String deviceType) {
		this.deviceType = deviceType;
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
	public static CustomerQueueCancelRequestEntity getCustomerQueueCancelRequestEntity(String appKey, Map<String, Object> mpParam) {
		CustomerQueueCancelRequestEntity customerQueueCancelRequestEntity = new CustomerQueueCancelRequestEntity();
		customerQueueCancelRequestEntity.setAppKey(appKey);
		customerQueueCancelRequestEntity.setCustomerQueueCancelRequestEntityMap(mpParam);
		return customerQueueCancelRequestEntity;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getCustomerQueueCancelRequestEntityMap() {

		Map<String, Object> customerQueueCancelRequestEntityMap = new HashMap<String, Object>();
		customerQueueCancelRequestEntityMap.put("header", this.getCustomerQueueCancelRequestEntityHeaderMap());
		customerQueueCancelRequestEntityMap.put("body", this.getCustomerQueueCancelRequestEntityBodyMap());
		return customerQueueCancelRequestEntityMap;
	}

	/**
	 * @返回报文头Map报文格式
	 */
	public Map<String, Object> getCustomerQueueCancelRequestEntityHeaderMap() {

		return super.getReqEntityMap();
	}

	/**
	 * @返回报文体Map报文格式
	 */
	public Map<String, Object> getCustomerQueueCancelRequestEntityBodyMap() {

		Map<String, Object> customerQueueCancelRequestEntityBodyMap = new HashMap<String, Object>();
		if (super.isNotEmpty(this.nonceStr)) {
			// 随机字符串
			customerQueueCancelRequestEntityBodyMap.put("nonceStr", this.nonceStr);
		}
		if (super.isNotEmpty(this.mchntNo)) {
			// 商户号
			customerQueueCancelRequestEntityBodyMap.put("mchntNo", this.mchntNo);
		}
		if (super.isNotEmpty(this.custTokenId)) {
			// 客户唯一标识
			customerQueueCancelRequestEntityBodyMap.put("custTokenId", this.custTokenId);
		}
		if (super.isNotEmpty(this.queueDate)) {
			// 队列日期
			customerQueueCancelRequestEntityBodyMap.put("queueDate", this.queueDate);
		}
		if (super.isNotEmpty(this.queueNum)) {
			// 队列号
			customerQueueCancelRequestEntityBodyMap.put("queueNum", this.queueNum);
		}
		if (super.isNotEmpty(this.deviceType)) {
			// 设备类型
			customerQueueCancelRequestEntityBodyMap.put("deviceType", this.deviceType);
		}
		if (super.isNotEmpty(this.deviceNum)) {
			// 设备编号
			customerQueueCancelRequestEntityBodyMap.put("deviceNum", this.deviceNum);
		}
		return customerQueueCancelRequestEntityBodyMap;
	}

	/**
	 * @Map报文
	 */
	public void setCustomerQueueCancelRequestEntityMap(Map<String, Object> customerQueueCancelRequestEntityMap) {

        this.setCustomerQueueCancelRequestEntityHeaderMap((Map<String, Object>) customerQueueCancelRequestEntityMap.get("header"));
        this.setCustomerQueueCancelRequestEntityBodyMap((Map<String, Object>) customerQueueCancelRequestEntityMap.get("body"));
	}

	/**
	 * @报文头Map报文
	 */
	public void setCustomerQueueCancelRequestEntityHeaderMap(Map<String, Object> customerQueueCancelRequestEntityHeaderMap) {

        super.setReqEntityMap(customerQueueCancelRequestEntityHeaderMap);
	}

	/**
	 * @报文体Map报文
	 */
	public void setCustomerQueueCancelRequestEntityBodyMap(Map<String, Object> customerQueueCancelRequestEntityBodyMap) {

		// 随机字符串
		if (super.isNotEmpty(customerQueueCancelRequestEntityBodyMap.get("nonceStr"))) {
			this.nonceStr = objToString(customerQueueCancelRequestEntityBodyMap.get("nonceStr"));
		}

		// 商户号
		if (super.isNotEmpty(customerQueueCancelRequestEntityBodyMap.get("mchntNo"))) {
			this.mchntNo = objToString(customerQueueCancelRequestEntityBodyMap.get("mchntNo"));
		}

		// 客户唯一标识
		if (super.isNotEmpty(customerQueueCancelRequestEntityBodyMap.get("custTokenId"))) {
			this.custTokenId = objToString(customerQueueCancelRequestEntityBodyMap.get("custTokenId"));
		}

		// 队列日期
		if (super.isNotEmpty(customerQueueCancelRequestEntityBodyMap.get("queueDate"))) {
			this.queueDate = objToString(customerQueueCancelRequestEntityBodyMap.get("queueDate"));
		}

		// 队列号
		if (super.isNotEmpty(customerQueueCancelRequestEntityBodyMap.get("queueNum"))) {
			this.queueNum = objToString(customerQueueCancelRequestEntityBodyMap.get("queueNum"));
		}

		// 设备类型
		if (super.isNotEmpty(customerQueueCancelRequestEntityBodyMap.get("deviceType"))) {
			this.deviceType = objToString(customerQueueCancelRequestEntityBodyMap.get("deviceType"));
		}

		// 设备编号
		if (super.isNotEmpty(customerQueueCancelRequestEntityBodyMap.get("deviceNum"))) {
			this.deviceNum = objToString(customerQueueCancelRequestEntityBodyMap.get("deviceNum"));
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
		if (this.isEmpty(this.queueNum)) {
			super.setMessage("该请求参数queueNum为空！");
			return false;
		}
		if (this.isEmpty(this.deviceType)) {
			super.setMessage("该请求参数deviceType为空！");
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
		if (this.isNotEmpty(this.deviceType) && this.deviceType.length() > 8) {
			super.setMessage("该请求参数deviceType:[" + this.deviceType + "]超过规定最大长度（8位）！");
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
		if(super.isNotEmpty(deviceType)) {
			sb.append("&deviceType=" + deviceType);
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
