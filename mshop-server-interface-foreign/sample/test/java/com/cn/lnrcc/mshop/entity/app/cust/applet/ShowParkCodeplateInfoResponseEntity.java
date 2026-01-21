package com.cn.lnrcc.mshop.entity.app.cust.applet;

import java.util.HashMap;
import java.util.Map;

import com.cn.lnrcc.mshop.entity.BaseRespEntity;
/** 展示停车码牌信息应答报文 */
public class ShowParkCodeplateInfoResponseEntity extends BaseRespEntity {

	/** 错误码 */
	private String errorCode = null;

	/** 错误信息 */
	private String errorMsg = null;

	/** 随机字符串 */
	private String nonceStr = null;

	/** 客户昵称 */
	private String custNicknm = null;

	/** 手机号 */
	private String phone = null;

	/** 车牌类型 0-蓝牌（默认） 1-绿牌 2-黄牌 */
	private String licplateType = null;

	/** 车牌号 */
	private String licplateNo = null;

	/** 是否微信授权手机号0-否，1-是 */
	private String wechatAuth = null;

	/** 使用标识0-删除，1使用 */
	private String useldent = null;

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
	 * @return 客户昵称
	 */
	public String getCustNicknm() {
		return this.custNicknm;
	}

	/**
	 * @param 客户昵称
	 */
	public void setCustNicknm(String custNicknm) {
		this.custNicknm = custNicknm;
	}

	/**
	 * @return 手机号
	 */
	public String getPhone() {
		return this.phone;
	}

	/**
	 * @param 手机号
	 */
	public void setPhone(String phone) {
		this.phone = phone;
	}

	/**
	 * @return 车牌类型 0-蓝牌（默认） 1-绿牌 2-黄牌
	 */
	public String getLicplateType() {
		return this.licplateType;
	}

	/**
	 * @param 车牌类型 0-蓝牌（默认） 1-绿牌 2-黄牌
	 */
	public void setLicplateType(String licplateType) {
		this.licplateType = licplateType;
	}

	/**
	 * @return 车牌号
	 */
	public String getLicplateNo() {
		return this.licplateNo;
	}

	/**
	 * @param 车牌号
	 */
	public void setLicplateNo(String licplateNo) {
		this.licplateNo = licplateNo;
	}

	/**
	 * @return 是否微信授权手机号0-否，1-是
	 */
	public String getWechatAuth() {
		return this.wechatAuth;
	}

	/**
	 * @param 是否微信授权手机号0-否，1-是
	 */
	public void setWechatAuth(String wechatAuth) {
		this.wechatAuth = wechatAuth;
	}

	/**
	 * @return 使用标识0-删除，1使用
	 */
	public String getUseldent() {
		return this.useldent;
	}

	/**
	 * @param 使用标识0-删除，1使用
	 */
	public void setUseldent(String useldent) {
		this.useldent = useldent;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getShowParkCodeplateInfoResponseEntityMap() {

		Map<String, Object> showParkCodeplateInfoResponseEntityMap = new HashMap<String, Object>();
		showParkCodeplateInfoResponseEntityMap.put("header", this.getShowParkCodeplateInfoResponseEntityHeaderMap());
		showParkCodeplateInfoResponseEntityMap.put("body", this.getShowParkCodeplateInfoResponseEntityBodyMap());
		return showParkCodeplateInfoResponseEntityMap;
	}

	/**
	 * @返回报文头Map报文格式
	 */
	public Map<String, Object> getShowParkCodeplateInfoResponseEntityHeaderMap() {

		return super.getRespEntityMap();
	}

	/**
	 * @返回报文体Map报文格式
	 */
	public Map<String, Object> getShowParkCodeplateInfoResponseEntityBodyMap() {

		Map<String, Object> showParkCodeplateInfoResponseEntityBodyMap = new HashMap<String, Object>();
		if (super.isNotEmpty(this.errorCode)) {
			// 错误码
			showParkCodeplateInfoResponseEntityBodyMap.put("errorCode", this.errorCode);
		}
		if (super.isNotEmpty(this.errorMsg)) {
			// 错误信息
			showParkCodeplateInfoResponseEntityBodyMap.put("errorMsg", this.errorMsg);
		}
		if (super.isNotEmpty(this.nonceStr)) {
			// 随机字符串
			showParkCodeplateInfoResponseEntityBodyMap.put("nonceStr", this.nonceStr);
		}
		if (super.isNotEmpty(this.custNicknm)) {
			// 客户昵称
			showParkCodeplateInfoResponseEntityBodyMap.put("custNicknm", this.custNicknm);
		}
		if (super.isNotEmpty(this.phone)) {
			// 手机号
			showParkCodeplateInfoResponseEntityBodyMap.put("phone", this.phone);
		}
		if (super.isNotEmpty(this.licplateType)) {
			// 车牌类型 0蓝牌（默认） 1绿牌 2黄牌
			showParkCodeplateInfoResponseEntityBodyMap.put("licplateType", this.licplateType);
		}
		if (super.isNotEmpty(this.licplateNo)) {
			// 车牌号
			showParkCodeplateInfoResponseEntityBodyMap.put("licplateNo", this.licplateNo);
		}
		if (super.isNotEmpty(this.wechatAuth)) {
			// 是否微信授权手机号0否，1是
			showParkCodeplateInfoResponseEntityBodyMap.put("wechatAuth", this.wechatAuth);
		}
		if (super.isNotEmpty(this.useldent)) {
			// 使用标识0删除，1使用
			showParkCodeplateInfoResponseEntityBodyMap.put("useldent", this.useldent);
		}
		return showParkCodeplateInfoResponseEntityBodyMap;
	}

	/**
	 * @Map报文
	 */
	public void setShowParkCodeplateInfoResponseEntityMap(Map<String, Object> showParkCodeplateInfoResponseEntityMap) {

        this.setShowParkCodeplateInfoResponseEntityHeaderMap((Map<String, Object>) showParkCodeplateInfoResponseEntityMap.get("header"));
        this.setShowParkCodeplateInfoResponseEntityBodyMap((Map<String, Object>) showParkCodeplateInfoResponseEntityMap.get("body"));
	}

	/**
	 * @报文头Map报文
	 */
	public void setShowParkCodeplateInfoResponseEntityHeaderMap(Map<String, Object> showParkCodeplateInfoResponseEntityHeaderMap) {

        super.setRespEntityMap(showParkCodeplateInfoResponseEntityHeaderMap);
	}

	/**
	 * @报文体Map报文
	 */
	public void setShowParkCodeplateInfoResponseEntityBodyMap(Map<String, Object> showParkCodeplateInfoResponseEntityBodyMap) {

		// 错误码
		if (super.isNotEmpty(showParkCodeplateInfoResponseEntityBodyMap.get("errorCode"))) {
			this.errorCode = objToString(showParkCodeplateInfoResponseEntityBodyMap.get("errorCode"));
		}

		// 错误信息
		if (super.isNotEmpty(showParkCodeplateInfoResponseEntityBodyMap.get("errorMsg"))) {
			this.errorMsg = objToString(showParkCodeplateInfoResponseEntityBodyMap.get("errorMsg"));
		}

		// 随机字符串
		if (super.isNotEmpty(showParkCodeplateInfoResponseEntityBodyMap.get("nonceStr"))) {
			this.nonceStr = objToString(showParkCodeplateInfoResponseEntityBodyMap.get("nonceStr"));
		}

		// 客户昵称
		if (super.isNotEmpty(showParkCodeplateInfoResponseEntityBodyMap.get("custNicknm"))) {
			this.custNicknm = objToString(showParkCodeplateInfoResponseEntityBodyMap.get("custNicknm"));
		}

		// 手机号
		if (super.isNotEmpty(showParkCodeplateInfoResponseEntityBodyMap.get("phone"))) {
			this.phone = objToString(showParkCodeplateInfoResponseEntityBodyMap.get("phone"));
		}

		// 车牌类型 0蓝牌（默认） 1绿牌 2黄牌
		if (super.isNotEmpty(showParkCodeplateInfoResponseEntityBodyMap.get("licplateType"))) {
			this.licplateType = objToString(showParkCodeplateInfoResponseEntityBodyMap.get("licplateType"));
		}

		// 车牌号
		if (super.isNotEmpty(showParkCodeplateInfoResponseEntityBodyMap.get("licplateNo"))) {
			this.licplateNo = objToString(showParkCodeplateInfoResponseEntityBodyMap.get("licplateNo"));
		}

		// 是否微信授权手机号0否，1是
		if (super.isNotEmpty(showParkCodeplateInfoResponseEntityBodyMap.get("wechatAuth"))) {
			this.wechatAuth = objToString(showParkCodeplateInfoResponseEntityBodyMap.get("wechatAuth"));
		}

		// 使用标识0删除，1使用
		if (super.isNotEmpty(showParkCodeplateInfoResponseEntityBodyMap.get("useldent"))) {
			this.useldent = objToString(showParkCodeplateInfoResponseEntityBodyMap.get("useldent"));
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
		if (this.isEmpty(this.phone)) {
			super.setMessage("该请求参数phone为空！");
			return false;
		}
		if (this.isEmpty(this.licplateType)) {
			super.setMessage("该请求参数licplateType为空！");
			return false;
		}
		if (this.isEmpty(this.licplateNo)) {
			super.setMessage("该请求参数licplateNo为空！");
			return false;
		}
		if (this.isEmpty(this.wechatAuth)) {
			super.setMessage("该请求参数wechatAuth为空！");
			return false;
		}
		if (this.isEmpty(this.useldent)) {
			super.setMessage("该请求参数useldent为空！");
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
		if (this.isNotEmpty(this.custNicknm) && this.custNicknm.length() > 50) {
			super.setMessage("该请求参数custNicknm:[" + this.custNicknm + "]超过规定最大长度（50位）！");
			return false;
		}
		if (this.isNotEmpty(this.phone) && this.phone.length() > 20) {
			super.setMessage("该请求参数phone:[" + this.phone + "]超过规定最大长度（20位）！");
			return false;
		}
		if (this.isNotEmpty(this.licplateType) && this.licplateType.length() > 1) {
			super.setMessage("该请求参数licplateType:[" + this.licplateType + "]超过规定最大长度（1位）！");
			return false;
		}
		if (this.isNotEmpty(this.licplateNo) && this.licplateNo.length() > 20) {
			super.setMessage("该请求参数licplateNo:[" + this.licplateNo + "]超过规定最大长度（20位）！");
			return false;
		}
		if (this.isNotEmpty(this.wechatAuth) && this.wechatAuth.length() > 32) {
			super.setMessage("该请求参数wechatAuth:[" + this.wechatAuth + "]超过规定最大长度（32位）！");
			return false;
		}
		if (this.isNotEmpty(this.useldent) && this.useldent.length() > 1) {
			super.setMessage("该请求参数useldent:[" + this.useldent + "]超过规定最大长度（1位）！");
			return false;
		}
		return true;
	}

	public String toString() {
		StringBuilder sb = new StringBuilder();
		if(super.isNotEmpty(custNicknm)) {
			sb.append("&custNicknm=" + custNicknm);
		}
		if(super.isNotEmpty(errorCode)) {
			sb.append("&errorCode=" + errorCode);
		}
		if(super.isNotEmpty(errorMsg)) {
			sb.append("&errorMsg=" + errorMsg);
		}
		if(super.isNotEmpty(licplateNo)) {
			sb.append("&licplateNo=" + licplateNo);
		}
		if(super.isNotEmpty(licplateType)) {
			sb.append("&licplateType=" + licplateType);
		}
		if(super.isNotEmpty(nonceStr)) {
			sb.append("&nonceStr=" + nonceStr);
		}
		if(super.isNotEmpty(phone)) {
			sb.append("&phone=" + phone);
		}
		if(super.isNotEmpty(useldent)) {
			sb.append("&useldent=" + useldent);
		}
		if(super.isNotEmpty(wechatAuth)) {
			sb.append("&wechatAuth=" + wechatAuth);
		}
		String value = sb.toString();
		value = value.substring(1);
		return value;
	}

}
