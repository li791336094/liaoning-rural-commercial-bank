package com.cn.lnrcc.mshop.entity.app.cust.applet;

import java.util.HashMap;
import java.util.Map;

import com.cn.lnrcc.mshop.entity.BaseReqEntity;
/** 调用申请排队请求报文 */
public class CallApplyLiveUpRequestEntity extends BaseReqEntity {

	/** 随机字符串 */
	private String nonceStr = null;

	/** 商户号 */
	private String mchntNo = null;

	/** 客户唯一标识 */
	private String custTokenId = null;

	/** 位置信息 */
	private String location = null;

	/** 业务类型 */
	private String busType = null;

	/** 登入状态 */
	private String loginState = null;

	/** 设备编号 */
	private String deviceNum = null;

	/** 用户ID */
	private String userId = null;

	/** 证件类型 */
	private String idType = null;

	/** 证件号码 */
	private String idNo = null;

	/** 账号 */
	private String accountNum = null;

	/** 交易码 */
	private String tranCode = null;

	/** 交易名称 */
	private String tranName = null;

	/** token */
	private String token = null;

	/** 设备IP */
	private String devIp = null;

	/** 设备指纹 */
	private String devFingerprint = null;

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
	 * @return 位置信息
	 */
	public String getLocation() {
		return this.location;
	}

	/**
	 * @param 位置信息
	 */
	public void setLocation(String location) {
		this.location = location;
	}

	/**
	 * @return 业务类型
	 */
	public String getBusType() {
		return this.busType;
	}

	/**
	 * @param 业务类型
	 */
	public void setBusType(String busType) {
		this.busType = busType;
	}

	/**
	 * @return 登入状态
	 */
	public String getLoginState() {
		return this.loginState;
	}

	/**
	 * @param 登入状态
	 */
	public void setLoginState(String loginState) {
		this.loginState = loginState;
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
	 * @return 证件类型
	 */
	public String getIdType() {
		return this.idType;
	}

	/**
	 * @param 证件类型
	 */
	public void setIdType(String idType) {
		this.idType = idType;
	}

	/**
	 * @return 证件号码
	 */
	public String getIdNo() {
		return this.idNo;
	}

	/**
	 * @param 证件号码
	 */
	public void setIdNo(String idNo) {
		this.idNo = idNo;
	}

	/**
	 * @return 账号
	 */
	public String getAccountNum() {
		return this.accountNum;
	}

	/**
	 * @param 账号
	 */
	public void setAccountNum(String accountNum) {
		this.accountNum = accountNum;
	}

	/**
	 * @return 交易码
	 */
	public String getTranCode() {
		return this.tranCode;
	}

	/**
	 * @param 交易码
	 */
	public void setTranCode(String tranCode) {
		this.tranCode = tranCode;
	}

	/**
	 * @return 交易名称
	 */
	public String getTranName() {
		return this.tranName;
	}

	/**
	 * @param 交易名称
	 */
	public void setTranName(String tranName) {
		this.tranName = tranName;
	}

	/**
	 * @return token
	 */
	public String getToken() {
		return this.token;
	}

	/**
	 * @param token
	 */
	public void setToken(String token) {
		this.token = token;
	}

	/**
	 * @return 设备IP
	 */
	public String getDevIp() {
		return this.devIp;
	}

	/**
	 * @param 设备IP
	 */
	public void setDevIp(String devIp) {
		this.devIp = devIp;
	}

	/**
	 * @return 设备指纹
	 */
	public String getDevFingerprint() {
		return this.devFingerprint;
	}

	/**
	 * @param 设备指纹
	 */
	public void setDevFingerprint(String devFingerprint) {
		this.devFingerprint = devFingerprint;
	}

	/**
	 * 实例化接口
	 * @param mpParam 接收到的Map格式报文
	 */
	public static CallApplyLiveUpRequestEntity getCallApplyLiveUpRequestEntity(String appKey, Map<String, Object> mpParam) {
		CallApplyLiveUpRequestEntity callApplyLiveUpRequestEntity = new CallApplyLiveUpRequestEntity();
		callApplyLiveUpRequestEntity.setAppKey(appKey);
		callApplyLiveUpRequestEntity.setCallApplyLiveUpRequestEntityMap(mpParam);
		return callApplyLiveUpRequestEntity;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getCallApplyLiveUpRequestEntityMap() {

		Map<String, Object> callApplyLiveUpRequestEntityMap = new HashMap<String, Object>();
		callApplyLiveUpRequestEntityMap.put("header", this.getCallApplyLiveUpRequestEntityHeaderMap());
		callApplyLiveUpRequestEntityMap.put("body", this.getCallApplyLiveUpRequestEntityBodyMap());
		return callApplyLiveUpRequestEntityMap;
	}

	/**
	 * @返回报文头Map报文格式
	 */
	public Map<String, Object> getCallApplyLiveUpRequestEntityHeaderMap() {

		return super.getReqEntityMap();
	}

	/**
	 * @返回报文体Map报文格式
	 */
	public Map<String, Object> getCallApplyLiveUpRequestEntityBodyMap() {

		Map<String, Object> callApplyLiveUpRequestEntityBodyMap = new HashMap<String, Object>();
		if (super.isNotEmpty(this.nonceStr)) {
			// 随机字符串
			callApplyLiveUpRequestEntityBodyMap.put("nonceStr", this.nonceStr);
		}
		if (super.isNotEmpty(this.mchntNo)) {
			// 商户号
			callApplyLiveUpRequestEntityBodyMap.put("mchntNo", this.mchntNo);
		}
		if (super.isNotEmpty(this.custTokenId)) {
			// 客户唯一标识
			callApplyLiveUpRequestEntityBodyMap.put("custTokenId", this.custTokenId);
		}
		if (super.isNotEmpty(this.location)) {
			// 位置信息
			callApplyLiveUpRequestEntityBodyMap.put("location", this.location);
		}
		if (super.isNotEmpty(this.busType)) {
			// 业务类型
			callApplyLiveUpRequestEntityBodyMap.put("busType", this.busType);
		}
		if (super.isNotEmpty(this.loginState)) {
			// 登入状态
			callApplyLiveUpRequestEntityBodyMap.put("loginState", this.loginState);
		}
		if (super.isNotEmpty(this.deviceNum)) {
			// 设备编号
			callApplyLiveUpRequestEntityBodyMap.put("deviceNum", this.deviceNum);
		}
		if (super.isNotEmpty(this.userId)) {
			// 用户ID
			callApplyLiveUpRequestEntityBodyMap.put("userId", this.userId);
		}
		if (super.isNotEmpty(this.idType)) {
			// 证件类型
			callApplyLiveUpRequestEntityBodyMap.put("idType", this.idType);
		}
		if (super.isNotEmpty(this.idNo)) {
			// 证件号码
			callApplyLiveUpRequestEntityBodyMap.put("idNo", this.idNo);
		}
		if (super.isNotEmpty(this.accountNum)) {
			// 账号
			callApplyLiveUpRequestEntityBodyMap.put("accountNum", this.accountNum);
		}
		if (super.isNotEmpty(this.tranCode)) {
			// 交易码
			callApplyLiveUpRequestEntityBodyMap.put("tranCode", this.tranCode);
		}
		if (super.isNotEmpty(this.tranName)) {
			// 交易名称
			callApplyLiveUpRequestEntityBodyMap.put("tranName", this.tranName);
		}
		if (super.isNotEmpty(this.token)) {
			// token
			callApplyLiveUpRequestEntityBodyMap.put("token", this.token);
		}
		if (super.isNotEmpty(this.devIp)) {
			// 设备IP
			callApplyLiveUpRequestEntityBodyMap.put("devIp", this.devIp);
		}
		if (super.isNotEmpty(this.devFingerprint)) {
			// 设备指纹
			callApplyLiveUpRequestEntityBodyMap.put("devFingerprint", this.devFingerprint);
		}
		return callApplyLiveUpRequestEntityBodyMap;
	}

	/**
	 * @Map报文
	 */
	public void setCallApplyLiveUpRequestEntityMap(Map<String, Object> callApplyLiveUpRequestEntityMap) {

        this.setCallApplyLiveUpRequestEntityHeaderMap((Map<String, Object>) callApplyLiveUpRequestEntityMap.get("header"));
        this.setCallApplyLiveUpRequestEntityBodyMap((Map<String, Object>) callApplyLiveUpRequestEntityMap.get("body"));
	}

	/**
	 * @报文头Map报文
	 */
	public void setCallApplyLiveUpRequestEntityHeaderMap(Map<String, Object> callApplyLiveUpRequestEntityHeaderMap) {

        super.setReqEntityMap(callApplyLiveUpRequestEntityHeaderMap);
	}

	/**
	 * @报文体Map报文
	 */
	public void setCallApplyLiveUpRequestEntityBodyMap(Map<String, Object> callApplyLiveUpRequestEntityBodyMap) {

		// 随机字符串
		if (super.isNotEmpty(callApplyLiveUpRequestEntityBodyMap.get("nonceStr"))) {
			this.nonceStr = objToString(callApplyLiveUpRequestEntityBodyMap.get("nonceStr"));
		}

		// 商户号
		if (super.isNotEmpty(callApplyLiveUpRequestEntityBodyMap.get("mchntNo"))) {
			this.mchntNo = objToString(callApplyLiveUpRequestEntityBodyMap.get("mchntNo"));
		}

		// 客户唯一标识
		if (super.isNotEmpty(callApplyLiveUpRequestEntityBodyMap.get("custTokenId"))) {
			this.custTokenId = objToString(callApplyLiveUpRequestEntityBodyMap.get("custTokenId"));
		}

		// 位置信息
		if (super.isNotEmpty(callApplyLiveUpRequestEntityBodyMap.get("location"))) {
			this.location = objToString(callApplyLiveUpRequestEntityBodyMap.get("location"));
		}

		// 业务类型
		if (super.isNotEmpty(callApplyLiveUpRequestEntityBodyMap.get("busType"))) {
			this.busType = objToString(callApplyLiveUpRequestEntityBodyMap.get("busType"));
		}

		// 登入状态
		if (super.isNotEmpty(callApplyLiveUpRequestEntityBodyMap.get("loginState"))) {
			this.loginState = objToString(callApplyLiveUpRequestEntityBodyMap.get("loginState"));
		}

		// 设备编号
		if (super.isNotEmpty(callApplyLiveUpRequestEntityBodyMap.get("deviceNum"))) {
			this.deviceNum = objToString(callApplyLiveUpRequestEntityBodyMap.get("deviceNum"));
		}

		// 用户ID
		if (super.isNotEmpty(callApplyLiveUpRequestEntityBodyMap.get("userId"))) {
			this.userId = objToString(callApplyLiveUpRequestEntityBodyMap.get("userId"));
		}

		// 证件类型
		if (super.isNotEmpty(callApplyLiveUpRequestEntityBodyMap.get("idType"))) {
			this.idType = objToString(callApplyLiveUpRequestEntityBodyMap.get("idType"));
		}

		// 证件号码
		if (super.isNotEmpty(callApplyLiveUpRequestEntityBodyMap.get("idNo"))) {
			this.idNo = objToString(callApplyLiveUpRequestEntityBodyMap.get("idNo"));
		}

		// 账号
		if (super.isNotEmpty(callApplyLiveUpRequestEntityBodyMap.get("accountNum"))) {
			this.accountNum = objToString(callApplyLiveUpRequestEntityBodyMap.get("accountNum"));
		}

		// 交易码
		if (super.isNotEmpty(callApplyLiveUpRequestEntityBodyMap.get("tranCode"))) {
			this.tranCode = objToString(callApplyLiveUpRequestEntityBodyMap.get("tranCode"));
		}

		// 交易名称
		if (super.isNotEmpty(callApplyLiveUpRequestEntityBodyMap.get("tranName"))) {
			this.tranName = objToString(callApplyLiveUpRequestEntityBodyMap.get("tranName"));
		}

		// token
		if (super.isNotEmpty(callApplyLiveUpRequestEntityBodyMap.get("token"))) {
			this.token = objToString(callApplyLiveUpRequestEntityBodyMap.get("token"));
		}

		// 设备IP
		if (super.isNotEmpty(callApplyLiveUpRequestEntityBodyMap.get("devIp"))) {
			this.devIp = objToString(callApplyLiveUpRequestEntityBodyMap.get("devIp"));
		}

		// 设备指纹
		if (super.isNotEmpty(callApplyLiveUpRequestEntityBodyMap.get("devFingerprint"))) {
			this.devFingerprint = objToString(callApplyLiveUpRequestEntityBodyMap.get("devFingerprint"));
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
		if (this.isEmpty(this.busType)) {
			super.setMessage("该请求参数busType为空！");
			return false;
		}
		if (this.isEmpty(this.loginState)) {
			super.setMessage("该请求参数loginState为空！");
			return false;
		}
		if (this.isEmpty(this.deviceNum)) {
			super.setMessage("该请求参数deviceNum为空！");
			return false;
		}
		if (this.isEmpty(this.userId)) {
			super.setMessage("该请求参数userId为空！");
			return false;
		}
		if (this.isEmpty(this.token)) {
			super.setMessage("该请求参数token为空！");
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
		if (this.isNotEmpty(this.location) && this.location.length() > 64) {
			super.setMessage("该请求参数location:[" + this.location + "]超过规定最大长度（64位）！");
			return false;
		}
		if (this.isNotEmpty(this.busType) && this.busType.length() > 1) {
			super.setMessage("该请求参数busType:[" + this.busType + "]超过规定最大长度（1位）！");
			return false;
		}
		if (this.isNotEmpty(this.loginState) && this.loginState.length() > 20) {
			super.setMessage("该请求参数loginState:[" + this.loginState + "]超过规定最大长度（20位）！");
			return false;
		}
		if (this.isNotEmpty(this.deviceNum) && this.deviceNum.length() > 128) {
			super.setMessage("该请求参数deviceNum:[" + this.deviceNum + "]超过规定最大长度（128位）！");
			return false;
		}
		if (this.isNotEmpty(this.userId) && this.userId.length() > 300) {
			super.setMessage("该请求参数userId:[" + this.userId + "]超过规定最大长度（300位）！");
			return false;
		}
		if (this.isNotEmpty(this.idType) && this.idType.length() > 8) {
			super.setMessage("该请求参数idType:[" + this.idType + "]超过规定最大长度（8位）！");
			return false;
		}
		if (this.isNotEmpty(this.idNo) && this.idNo.length() > 24) {
			super.setMessage("该请求参数idNo:[" + this.idNo + "]超过规定最大长度（24位）！");
			return false;
		}
		if (this.isNotEmpty(this.accountNum) && this.accountNum.length() > 30) {
			super.setMessage("该请求参数accountNum:[" + this.accountNum + "]超过规定最大长度（30位）！");
			return false;
		}
		if (this.isNotEmpty(this.tranCode) && this.tranCode.length() > 10) {
			super.setMessage("该请求参数tranCode:[" + this.tranCode + "]超过规定最大长度（10位）！");
			return false;
		}
		if (this.isNotEmpty(this.tranName) && this.tranName.length() > 50) {
			super.setMessage("该请求参数tranName:[" + this.tranName + "]超过规定最大长度（50位）！");
			return false;
		}
		if (this.isNotEmpty(this.token) && this.token.length() > 256) {
			super.setMessage("该请求参数token:[" + this.token + "]超过规定最大长度（256位）！");
			return false;
		}
		if (this.isNotEmpty(this.devIp) && this.devIp.length() > 30) {
			super.setMessage("该请求参数devIp:[" + this.devIp + "]超过规定最大长度（30位）！");
			return false;
		}
		if (this.isNotEmpty(this.devFingerprint) && this.devFingerprint.length() > 200) {
			super.setMessage("该请求参数devFingerprint:[" + this.devFingerprint + "]超过规定最大长度（200位）！");
			return false;
		}
		return true;
	}

	public String toString() {
		StringBuilder sb = new StringBuilder();
		if(super.isNotEmpty(accountNum)) {
			sb.append("&accountNum=" + accountNum);
		}
		if(super.isNotEmpty(busType)) {
			sb.append("&busType=" + busType);
		}
		if(super.isNotEmpty(custTokenId)) {
			sb.append("&custTokenId=" + custTokenId);
		}
		if(super.isNotEmpty(devFingerprint)) {
			sb.append("&devFingerprint=" + devFingerprint);
		}
		if(super.isNotEmpty(devIp)) {
			sb.append("&devIp=" + devIp);
		}
		if(super.isNotEmpty(deviceNum)) {
			sb.append("&deviceNum=" + deviceNum);
		}
		if(super.isNotEmpty(idNo)) {
			sb.append("&idNo=" + idNo);
		}
		if(super.isNotEmpty(idType)) {
			sb.append("&idType=" + idType);
		}
		if(super.isNotEmpty(location)) {
			sb.append("&location=" + location);
		}
		if(super.isNotEmpty(loginState)) {
			sb.append("&loginState=" + loginState);
		}
		if(super.isNotEmpty(mchntNo)) {
			sb.append("&mchntNo=" + mchntNo);
		}
		if(super.isNotEmpty(nonceStr)) {
			sb.append("&nonceStr=" + nonceStr);
		}
		if(super.isNotEmpty(token)) {
			sb.append("&token=" + token);
		}
		if(super.isNotEmpty(tranCode)) {
			sb.append("&tranCode=" + tranCode);
		}
		if(super.isNotEmpty(tranName)) {
			sb.append("&tranName=" + tranName);
		}
		if(super.isNotEmpty(userId)) {
			sb.append("&userId=" + userId);
		}
		String value = sb.toString();
		value = value.substring(1);
		return value;
	}

}
