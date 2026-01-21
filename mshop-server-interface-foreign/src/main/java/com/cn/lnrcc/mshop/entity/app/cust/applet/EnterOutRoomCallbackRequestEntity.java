package com.cn.lnrcc.mshop.entity.app.cust.applet;

import java.util.HashMap;
import java.util.Map;

import com.cn.lnrcc.mshop.entity.BaseReqEntity;
/** 进出房间回调请求报文 */
public class EnterOutRoomCallbackRequestEntity extends BaseReqEntity {

	/** 随机字符串 */
	private String nonceStr = null;

	/** 商户号 */
	private String mchntNo = null;

	/** 客户唯一标识 */
	private String custTokenId = null;

	/** 事件类型 */
	private String eventType = null;

	/** 用户ID */
	private String userId = null;

	/** 房间号 */
	private String roomId = null;

	/** 角色类型 */
	private String role = null;

	/** 原因 */
	private String reason = null;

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
	 * @return 事件类型
	 */
	public String getEventType() {
		return this.eventType;
	}

	/**
	 * @param 事件类型
	 */
	public void setEventType(String eventType) {
		this.eventType = eventType;
	}

	/**
	 * @return 用户ID
	 */
	public String getUserId() {
		return this.userId;
	}

	/**
	 * @param 用户ID
	 */
	public void setUserId(String userId) {
		this.userId = userId;
	}

	/**
	 * @return 房间号
	 */
	public String getRoomId() {
		return this.roomId;
	}

	/**
	 * @param 房间号
	 */
	public void setRoomId(String roomId) {
		this.roomId = roomId;
	}

	/**
	 * @return 角色类型
	 */
	public String getRole() {
		return this.role;
	}

	/**
	 * @param 角色类型
	 */
	public void setRole(String role) {
		this.role = role;
	}

	/**
	 * @return 原因
	 */
	public String getReason() {
		return this.reason;
	}

	/**
	 * @param 原因
	 */
	public void setReason(String reason) {
		this.reason = reason;
	}

	/**
	 * 实例化接口
	 * @param mpParam 接收到的Map格式报文
	 */
	public static EnterOutRoomCallbackRequestEntity getEnterOutRoomCallbackRequestEntity(String appKey, Map<String, Object> mpParam) {
		EnterOutRoomCallbackRequestEntity enterOutRoomCallbackRequestEntity = new EnterOutRoomCallbackRequestEntity();
		enterOutRoomCallbackRequestEntity.setAppKey(appKey);
		enterOutRoomCallbackRequestEntity.setEnterOutRoomCallbackRequestEntityMap(mpParam);
		return enterOutRoomCallbackRequestEntity;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getEnterOutRoomCallbackRequestEntityMap() {

		Map<String, Object> enterOutRoomCallbackRequestEntityMap = new HashMap<String, Object>();
		enterOutRoomCallbackRequestEntityMap.put("header", this.getEnterOutRoomCallbackRequestEntityHeaderMap());
		enterOutRoomCallbackRequestEntityMap.put("body", this.getEnterOutRoomCallbackRequestEntityBodyMap());
		return enterOutRoomCallbackRequestEntityMap;
	}

	/**
	 * @返回报文头Map报文格式
	 */
	public Map<String, Object> getEnterOutRoomCallbackRequestEntityHeaderMap() {

		return super.getReqEntityMap();
	}

	/**
	 * @返回报文体Map报文格式
	 */
	public Map<String, Object> getEnterOutRoomCallbackRequestEntityBodyMap() {

		Map<String, Object> enterOutRoomCallbackRequestEntityBodyMap = new HashMap<String, Object>();
		if (super.isNotEmpty(this.nonceStr)) {
			// 随机字符串
			enterOutRoomCallbackRequestEntityBodyMap.put("nonceStr", this.nonceStr);
		}
		if (super.isNotEmpty(this.mchntNo)) {
			// 商户号
			enterOutRoomCallbackRequestEntityBodyMap.put("mchntNo", this.mchntNo);
		}
		if (super.isNotEmpty(this.custTokenId)) {
			// 客户唯一标识
			enterOutRoomCallbackRequestEntityBodyMap.put("custTokenId", this.custTokenId);
		}
		if (super.isNotEmpty(this.eventType)) {
			// 事件类型
			enterOutRoomCallbackRequestEntityBodyMap.put("eventType", this.eventType);
		}
		if (super.isNotEmpty(this.userId)) {
			// 用户ID
			enterOutRoomCallbackRequestEntityBodyMap.put("userId", this.userId);
		}
		if (super.isNotEmpty(this.roomId)) {
			// 房间号
			enterOutRoomCallbackRequestEntityBodyMap.put("roomId", this.roomId);
		}
		if (super.isNotEmpty(this.role)) {
			// 角色类型
			enterOutRoomCallbackRequestEntityBodyMap.put("role", this.role);
		}
		if (super.isNotEmpty(this.reason)) {
			// 原因
			enterOutRoomCallbackRequestEntityBodyMap.put("reason", this.reason);
		}
		return enterOutRoomCallbackRequestEntityBodyMap;
	}

	/**
	 * @Map报文
	 */
	public void setEnterOutRoomCallbackRequestEntityMap(Map<String, Object> enterOutRoomCallbackRequestEntityMap) {

        this.setEnterOutRoomCallbackRequestEntityHeaderMap((Map<String, Object>) enterOutRoomCallbackRequestEntityMap.get("header"));
        this.setEnterOutRoomCallbackRequestEntityBodyMap((Map<String, Object>) enterOutRoomCallbackRequestEntityMap.get("body"));
	}

	/**
	 * @报文头Map报文
	 */
	public void setEnterOutRoomCallbackRequestEntityHeaderMap(Map<String, Object> enterOutRoomCallbackRequestEntityHeaderMap) {

        super.setReqEntityMap(enterOutRoomCallbackRequestEntityHeaderMap);
	}

	/**
	 * @报文体Map报文
	 */
	public void setEnterOutRoomCallbackRequestEntityBodyMap(Map<String, Object> enterOutRoomCallbackRequestEntityBodyMap) {

		// 随机字符串
		if (super.isNotEmpty(enterOutRoomCallbackRequestEntityBodyMap.get("nonceStr"))) {
			this.nonceStr = objToString(enterOutRoomCallbackRequestEntityBodyMap.get("nonceStr"));
		}

		// 商户号
		if (super.isNotEmpty(enterOutRoomCallbackRequestEntityBodyMap.get("mchntNo"))) {
			this.mchntNo = objToString(enterOutRoomCallbackRequestEntityBodyMap.get("mchntNo"));
		}

		// 客户唯一标识
		if (super.isNotEmpty(enterOutRoomCallbackRequestEntityBodyMap.get("custTokenId"))) {
			this.custTokenId = objToString(enterOutRoomCallbackRequestEntityBodyMap.get("custTokenId"));
		}

		// 事件类型
		if (super.isNotEmpty(enterOutRoomCallbackRequestEntityBodyMap.get("eventType"))) {
			this.eventType = objToString(enterOutRoomCallbackRequestEntityBodyMap.get("eventType"));
		}

		// 用户ID
		if (super.isNotEmpty(enterOutRoomCallbackRequestEntityBodyMap.get("userId"))) {
			this.userId = objToString(enterOutRoomCallbackRequestEntityBodyMap.get("userId"));
		}

		// 房间号
		if (super.isNotEmpty(enterOutRoomCallbackRequestEntityBodyMap.get("roomId"))) {
			this.roomId = objToString(enterOutRoomCallbackRequestEntityBodyMap.get("roomId"));
		}

		// 角色类型
		if (super.isNotEmpty(enterOutRoomCallbackRequestEntityBodyMap.get("role"))) {
			this.role = objToString(enterOutRoomCallbackRequestEntityBodyMap.get("role"));
		}

		// 原因
		if (super.isNotEmpty(enterOutRoomCallbackRequestEntityBodyMap.get("reason"))) {
			this.reason = objToString(enterOutRoomCallbackRequestEntityBodyMap.get("reason"));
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
		if (this.isEmpty(this.eventType)) {
			super.setMessage("该请求参数eventType为空！");
			return false;
		}
		if (this.isEmpty(this.userId)) {
			super.setMessage("该请求参数userId为空！");
			return false;
		}
		if (this.isEmpty(this.roomId)) {
			super.setMessage("该请求参数roomId为空！");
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
		if (this.isNotEmpty(this.eventType) && this.eventType.length() > 20) {
			super.setMessage("该请求参数eventType:[" + this.eventType + "]超过规定最大长度（20位）！");
			return false;
		}
		if (this.isNotEmpty(this.userId) && this.userId.length() > 20) {
			super.setMessage("该请求参数userId:[" + this.userId + "]超过规定最大长度（20位）！");
			return false;
		}
		if (this.isNotEmpty(this.roomId) && this.roomId.length() > 20) {
			super.setMessage("该请求参数roomId:[" + this.roomId + "]超过规定最大长度（20位）！");
			return false;
		}
		if (this.isNotEmpty(this.role) && this.role.length() > 10) {
			super.setMessage("该请求参数role:[" + this.role + "]超过规定最大长度（10位）！");
			return false;
		}
		if (this.isNotEmpty(this.reason) && this.reason.length() > 2) {
			super.setMessage("该请求参数reason:[" + this.reason + "]超过规定最大长度（2位）！");
			return false;
		}
		return true;
	}

	public String toString() {
		StringBuilder sb = new StringBuilder();
		if(super.isNotEmpty(custTokenId)) {
			sb.append("&custTokenId=" + custTokenId);
		}
		if(super.isNotEmpty(eventType)) {
			sb.append("&eventType=" + eventType);
		}
		if(super.isNotEmpty(mchntNo)) {
			sb.append("&mchntNo=" + mchntNo);
		}
		if(super.isNotEmpty(nonceStr)) {
			sb.append("&nonceStr=" + nonceStr);
		}
		if(super.isNotEmpty(reason)) {
			sb.append("&reason=" + reason);
		}
		if(super.isNotEmpty(role)) {
			sb.append("&role=" + role);
		}
		if(super.isNotEmpty(roomId)) {
			sb.append("&roomId=" + roomId);
		}
		if(super.isNotEmpty(userId)) {
			sb.append("&userId=" + userId);
		}
		String value = sb.toString();
		value = value.substring(1);
		return value;
	}

}
