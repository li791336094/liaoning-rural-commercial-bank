package com.cn.lnrcc.mshop.entity.app.cust.applet;

import java.util.HashMap;
import java.util.Map;

import com.cn.lnrcc.mshop.entity.BaseReqEntity;
/** 调用用户申请请求报文 */
public class CallUserApplyRequestEntity extends BaseReqEntity {

	/** 随机字符串 */
	private String nonceStr = null;

	/** 商户号 */
	private String mchntNo = null;

	/** 客户唯一标识 */
	private String custTokenId = null;

	/** 客户名称 */
	private String custName = null;

	/** 设备编号 */
	private String deviceNum = null;

	/** 用户唯一标识 */
	private String userUniqueIdent = null;

	/** 客户身份标识 */
	private String custIdentIdent = null;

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
	 * @return 客户名称
	 */
	public String getCustName() {
		return this.custName;
	}

	/**
	 * @param 客户名称
	 */
	public void setCustName(String custName) {
		this.custName = custName;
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
	 * @return 用户唯一标识
	 */
	public String getUserUniqueIdent() {
		return this.userUniqueIdent;
	}

	/**
	 * @param 用户唯一标识
	 */
	public void setUserUniqueIdent(String userUniqueIdent) {
		this.userUniqueIdent = userUniqueIdent;
	}

	/**
	 * @return 客户身份标识
	 */
	public String getCustIdentIdent() {
		return this.custIdentIdent;
	}

	/**
	 * @param 客户身份标识
	 */
	public void setCustIdentIdent(String custIdentIdent) {
		this.custIdentIdent = custIdentIdent;
	}

	/**
	 * 实例化接口
	 * @param mpParam 接收到的Map格式报文
	 */
	public static CallUserApplyRequestEntity getCallUserApplyRequestEntity(String appKey, Map<String, Object> mpParam) {
		CallUserApplyRequestEntity callUserApplyRequestEntity = new CallUserApplyRequestEntity();
		callUserApplyRequestEntity.setAppKey(appKey);
		callUserApplyRequestEntity.setCallUserApplyRequestEntityMap(mpParam);
		return callUserApplyRequestEntity;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getCallUserApplyRequestEntityMap() {

		Map<String, Object> callUserApplyRequestEntityMap = new HashMap<String, Object>();
		callUserApplyRequestEntityMap.put("header", this.getCallUserApplyRequestEntityHeaderMap());
		callUserApplyRequestEntityMap.put("body", this.getCallUserApplyRequestEntityBodyMap());
		return callUserApplyRequestEntityMap;
	}

	/**
	 * @返回报文头Map报文格式
	 */
	public Map<String, Object> getCallUserApplyRequestEntityHeaderMap() {

		return super.getReqEntityMap();
	}

	/**
	 * @返回报文体Map报文格式
	 */
	public Map<String, Object> getCallUserApplyRequestEntityBodyMap() {

		Map<String, Object> callUserApplyRequestEntityBodyMap = new HashMap<String, Object>();
		if (super.isNotEmpty(this.nonceStr)) {
			// 随机字符串
			callUserApplyRequestEntityBodyMap.put("nonceStr", this.nonceStr);
		}
		if (super.isNotEmpty(this.mchntNo)) {
			// 商户号
			callUserApplyRequestEntityBodyMap.put("mchntNo", this.mchntNo);
		}
		if (super.isNotEmpty(this.custTokenId)) {
			// 客户唯一标识
			callUserApplyRequestEntityBodyMap.put("custTokenId", this.custTokenId);
		}
		if (super.isNotEmpty(this.custName)) {
			// 客户名称
			callUserApplyRequestEntityBodyMap.put("custName", this.custName);
		}
		if (super.isNotEmpty(this.deviceNum)) {
			// 设备编号
			callUserApplyRequestEntityBodyMap.put("deviceNum", this.deviceNum);
		}
		if (super.isNotEmpty(this.userUniqueIdent)) {
			// 用户唯一标识
			callUserApplyRequestEntityBodyMap.put("userUniqueIdent", this.userUniqueIdent);
		}
		if (super.isNotEmpty(this.custIdentIdent)) {
			// 客户身份标识
			callUserApplyRequestEntityBodyMap.put("custIdentIdent", this.custIdentIdent);
		}
		return callUserApplyRequestEntityBodyMap;
	}

	/**
	 * @Map报文
	 */
	public void setCallUserApplyRequestEntityMap(Map<String, Object> callUserApplyRequestEntityMap) {

        this.setCallUserApplyRequestEntityHeaderMap((Map<String, Object>) callUserApplyRequestEntityMap.get("header"));
        this.setCallUserApplyRequestEntityBodyMap((Map<String, Object>) callUserApplyRequestEntityMap.get("body"));
	}

	/**
	 * @报文头Map报文
	 */
	public void setCallUserApplyRequestEntityHeaderMap(Map<String, Object> callUserApplyRequestEntityHeaderMap) {

        super.setReqEntityMap(callUserApplyRequestEntityHeaderMap);
	}

	/**
	 * @报文体Map报文
	 */
	public void setCallUserApplyRequestEntityBodyMap(Map<String, Object> callUserApplyRequestEntityBodyMap) {

		// 随机字符串
		if (super.isNotEmpty(callUserApplyRequestEntityBodyMap.get("nonceStr"))) {
			this.nonceStr = objToString(callUserApplyRequestEntityBodyMap.get("nonceStr"));
		}

		// 商户号
		if (super.isNotEmpty(callUserApplyRequestEntityBodyMap.get("mchntNo"))) {
			this.mchntNo = objToString(callUserApplyRequestEntityBodyMap.get("mchntNo"));
		}

		// 客户唯一标识
		if (super.isNotEmpty(callUserApplyRequestEntityBodyMap.get("custTokenId"))) {
			this.custTokenId = objToString(callUserApplyRequestEntityBodyMap.get("custTokenId"));
		}

		// 客户名称
		if (super.isNotEmpty(callUserApplyRequestEntityBodyMap.get("custName"))) {
			this.custName = objToString(callUserApplyRequestEntityBodyMap.get("custName"));
		}

		// 设备编号
		if (super.isNotEmpty(callUserApplyRequestEntityBodyMap.get("deviceNum"))) {
			this.deviceNum = objToString(callUserApplyRequestEntityBodyMap.get("deviceNum"));
		}

		// 用户唯一标识
		if (super.isNotEmpty(callUserApplyRequestEntityBodyMap.get("userUniqueIdent"))) {
			this.userUniqueIdent = objToString(callUserApplyRequestEntityBodyMap.get("userUniqueIdent"));
		}

		// 客户身份标识
		if (super.isNotEmpty(callUserApplyRequestEntityBodyMap.get("custIdentIdent"))) {
			this.custIdentIdent = objToString(callUserApplyRequestEntityBodyMap.get("custIdentIdent"));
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
		if (this.isEmpty(this.custName)) {
			super.setMessage("该请求参数custName为空！");
			return false;
		}
		if (this.isEmpty(this.deviceNum)) {
			super.setMessage("该请求参数deviceNum为空！");
			return false;
		}
		if (this.isEmpty(this.userUniqueIdent)) {
			super.setMessage("该请求参数userUniqueIdent为空！");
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
		if (this.isNotEmpty(this.custName) && this.custName.length() > 20) {
			super.setMessage("该请求参数custName:[" + this.custName + "]超过规定最大长度（20位）！");
			return false;
		}
		if (this.isNotEmpty(this.deviceNum) && this.deviceNum.length() > 50) {
			super.setMessage("该请求参数deviceNum:[" + this.deviceNum + "]超过规定最大长度（50位）！");
			return false;
		}
		if (this.isNotEmpty(this.userUniqueIdent) && this.userUniqueIdent.length() > 20) {
			super.setMessage("该请求参数userUniqueIdent:[" + this.userUniqueIdent + "]超过规定最大长度（20位）！");
			return false;
		}
		if (this.isNotEmpty(this.custIdentIdent) && this.custIdentIdent.length() > 20) {
			super.setMessage("该请求参数custIdentIdent:[" + this.custIdentIdent + "]超过规定最大长度（20位）！");
			return false;
		}
		return true;
	}

	public String toString() {
		StringBuilder sb = new StringBuilder();
		if(super.isNotEmpty(custIdentIdent)) {
			sb.append("&custIdentIdent=" + custIdentIdent);
		}
		if(super.isNotEmpty(custName)) {
			sb.append("&custName=" + custName);
		}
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
		if(super.isNotEmpty(userUniqueIdent)) {
			sb.append("&userUniqueIdent=" + userUniqueIdent);
		}
		String value = sb.toString();
		value = value.substring(1);
		return value;
	}

}
