package com.cn.lnrcc.mshop.entity.app.cust.applet;

import java.util.HashMap;
import java.util.Map;

import com.cn.lnrcc.mshop.entity.BaseRespEntity;
/** 获取二维码跳转参数应答报文 */
public class GetQRCodeJumpParamResponseEntity extends BaseRespEntity {

	/** 错误码 */
	private String errorCode = null;

	/** 错误信息 */
	private String errorMsg = null;

	/** 随机字符串 */
	private String nonceStr = null;

	/** 业务类型 1-小程序 2-开放平台H5 */
	private String serviceType = null;

	/** 跳转名称 */
	private String jumpName = null;

	/** 跳转地址 */
	private String jumpAddr = null;

	/** 跳转路由 */
	private String jumpRoute = null;

	/** 业务埋点 */
	private String serviceBurypt = null;

	/** 业务名称 */
	private String serviceName = null;

	/** 时效埋点 */
	private String peroftmBurypt = null;

	/** 时效名称 */
	private String peroftmName = null;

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
	 * @return 业务类型 1-小程序 2-开放平台H5
	 */
	public String getServiceType() {
		return this.serviceType;
	}

	/**
	 * @param 业务类型 1-小程序 2-开放平台H5
	 */
	public void setServiceType(String serviceType) {
		this.serviceType = serviceType;
	}

	/**
	 * @return 跳转名称
	 */
	public String getJumpName() {
		return this.jumpName;
	}

	/**
	 * @param 跳转名称
	 */
	public void setJumpName(String jumpName) {
		this.jumpName = jumpName;
	}

	/**
	 * @return 跳转地址
	 */
	public String getJumpAddr() {
		return this.jumpAddr;
	}

	/**
	 * @param 跳转地址
	 */
	public void setJumpAddr(String jumpAddr) {
		this.jumpAddr = jumpAddr;
	}

	/**
	 * @return 跳转路由
	 */
	public String getJumpRoute() {
		return this.jumpRoute;
	}

	/**
	 * @param 跳转路由
	 */
	public void setJumpRoute(String jumpRoute) {
		this.jumpRoute = jumpRoute;
	}

	/**
	 * @return 业务埋点
	 */
	public String getServiceBurypt() {
		return this.serviceBurypt;
	}

	/**
	 * @param 业务埋点
	 */
	public void setServiceBurypt(String serviceBurypt) {
		this.serviceBurypt = serviceBurypt;
	}

	/**
	 * @return 业务名称
	 */
	public String getServiceName() {
		return this.serviceName;
	}

	/**
	 * @param 业务名称
	 */
	public void setServiceName(String serviceName) {
		this.serviceName = serviceName;
	}

	/**
	 * @return 时效埋点
	 */
	public String getPeroftmBurypt() {
		return this.peroftmBurypt;
	}

	/**
	 * @param 时效埋点
	 */
	public void setPeroftmBurypt(String peroftmBurypt) {
		this.peroftmBurypt = peroftmBurypt;
	}

	/**
	 * @return 时效名称
	 */
	public String getPeroftmName() {
		return this.peroftmName;
	}

	/**
	 * @param 时效名称
	 */
	public void setPeroftmName(String peroftmName) {
		this.peroftmName = peroftmName;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getGetQRCodeJumpParamResponseEntityMap() {

		Map<String, Object> getQRCodeJumpParamResponseEntityMap = new HashMap<String, Object>();
		getQRCodeJumpParamResponseEntityMap.put("header", this.getGetQRCodeJumpParamResponseEntityHeaderMap());
		getQRCodeJumpParamResponseEntityMap.put("body", this.getGetQRCodeJumpParamResponseEntityBodyMap());
		return getQRCodeJumpParamResponseEntityMap;
	}

	/**
	 * @返回报文头Map报文格式
	 */
	public Map<String, Object> getGetQRCodeJumpParamResponseEntityHeaderMap() {

		return super.getRespEntityMap();
	}

	/**
	 * @返回报文体Map报文格式
	 */
	public Map<String, Object> getGetQRCodeJumpParamResponseEntityBodyMap() {

		Map<String, Object> getQRCodeJumpParamResponseEntityBodyMap = new HashMap<String, Object>();
		if (super.isNotEmpty(this.errorCode)) {
			// 错误码
			getQRCodeJumpParamResponseEntityBodyMap.put("errorCode", this.errorCode);
		}
		if (super.isNotEmpty(this.errorMsg)) {
			// 错误信息
			getQRCodeJumpParamResponseEntityBodyMap.put("errorMsg", this.errorMsg);
		}
		if (super.isNotEmpty(this.nonceStr)) {
			// 随机字符串
			getQRCodeJumpParamResponseEntityBodyMap.put("nonceStr", this.nonceStr);
		}
		if (super.isNotEmpty(this.serviceType)) {
			// 业务类型 1小程序 2开放平台H5
			getQRCodeJumpParamResponseEntityBodyMap.put("serviceType", this.serviceType);
		}
		if (super.isNotEmpty(this.jumpName)) {
			// 跳转名称
			getQRCodeJumpParamResponseEntityBodyMap.put("jumpName", this.jumpName);
		}
		if (super.isNotEmpty(this.jumpAddr)) {
			// 跳转地址
			getQRCodeJumpParamResponseEntityBodyMap.put("jumpAddr", this.jumpAddr);
		}
		if (super.isNotEmpty(this.jumpRoute)) {
			// 跳转路由
			getQRCodeJumpParamResponseEntityBodyMap.put("jumpRoute", this.jumpRoute);
		}
		if (super.isNotEmpty(this.serviceBurypt)) {
			// 业务埋点
			getQRCodeJumpParamResponseEntityBodyMap.put("serviceBurypt", this.serviceBurypt);
		}
		if (super.isNotEmpty(this.serviceName)) {
			// 业务名称
			getQRCodeJumpParamResponseEntityBodyMap.put("serviceName", this.serviceName);
		}
		if (super.isNotEmpty(this.peroftmBurypt)) {
			// 时效埋点
			getQRCodeJumpParamResponseEntityBodyMap.put("peroftmBurypt", this.peroftmBurypt);
		}
		if (super.isNotEmpty(this.peroftmName)) {
			// 时效名称
			getQRCodeJumpParamResponseEntityBodyMap.put("peroftmName", this.peroftmName);
		}
		return getQRCodeJumpParamResponseEntityBodyMap;
	}

	/**
	 * @Map报文
	 */
	public void setGetQRCodeJumpParamResponseEntityMap(Map<String, Object> getQRCodeJumpParamResponseEntityMap) {

        this.setGetQRCodeJumpParamResponseEntityHeaderMap((Map<String, Object>) getQRCodeJumpParamResponseEntityMap.get("header"));
        this.setGetQRCodeJumpParamResponseEntityBodyMap((Map<String, Object>) getQRCodeJumpParamResponseEntityMap.get("body"));
	}

	/**
	 * @报文头Map报文
	 */
	public void setGetQRCodeJumpParamResponseEntityHeaderMap(Map<String, Object> getQRCodeJumpParamResponseEntityHeaderMap) {

        super.setRespEntityMap(getQRCodeJumpParamResponseEntityHeaderMap);
	}

	/**
	 * @报文体Map报文
	 */
	public void setGetQRCodeJumpParamResponseEntityBodyMap(Map<String, Object> getQRCodeJumpParamResponseEntityBodyMap) {

		// 错误码
		if (super.isNotEmpty(getQRCodeJumpParamResponseEntityBodyMap.get("errorCode"))) {
			this.errorCode = objToString(getQRCodeJumpParamResponseEntityBodyMap.get("errorCode"));
		}

		// 错误信息
		if (super.isNotEmpty(getQRCodeJumpParamResponseEntityBodyMap.get("errorMsg"))) {
			this.errorMsg = objToString(getQRCodeJumpParamResponseEntityBodyMap.get("errorMsg"));
		}

		// 随机字符串
		if (super.isNotEmpty(getQRCodeJumpParamResponseEntityBodyMap.get("nonceStr"))) {
			this.nonceStr = objToString(getQRCodeJumpParamResponseEntityBodyMap.get("nonceStr"));
		}

		// 业务类型 1小程序 2开放平台H5
		if (super.isNotEmpty(getQRCodeJumpParamResponseEntityBodyMap.get("serviceType"))) {
			this.serviceType = objToString(getQRCodeJumpParamResponseEntityBodyMap.get("serviceType"));
		}

		// 跳转名称
		if (super.isNotEmpty(getQRCodeJumpParamResponseEntityBodyMap.get("jumpName"))) {
			this.jumpName = objToString(getQRCodeJumpParamResponseEntityBodyMap.get("jumpName"));
		}

		// 跳转地址
		if (super.isNotEmpty(getQRCodeJumpParamResponseEntityBodyMap.get("jumpAddr"))) {
			this.jumpAddr = objToString(getQRCodeJumpParamResponseEntityBodyMap.get("jumpAddr"));
		}

		// 跳转路由
		if (super.isNotEmpty(getQRCodeJumpParamResponseEntityBodyMap.get("jumpRoute"))) {
			this.jumpRoute = objToString(getQRCodeJumpParamResponseEntityBodyMap.get("jumpRoute"));
		}

		// 业务埋点
		if (super.isNotEmpty(getQRCodeJumpParamResponseEntityBodyMap.get("serviceBurypt"))) {
			this.serviceBurypt = objToString(getQRCodeJumpParamResponseEntityBodyMap.get("serviceBurypt"));
		}

		// 业务名称
		if (super.isNotEmpty(getQRCodeJumpParamResponseEntityBodyMap.get("serviceName"))) {
			this.serviceName = objToString(getQRCodeJumpParamResponseEntityBodyMap.get("serviceName"));
		}

		// 时效埋点
		if (super.isNotEmpty(getQRCodeJumpParamResponseEntityBodyMap.get("peroftmBurypt"))) {
			this.peroftmBurypt = objToString(getQRCodeJumpParamResponseEntityBodyMap.get("peroftmBurypt"));
		}

		// 时效名称
		if (super.isNotEmpty(getQRCodeJumpParamResponseEntityBodyMap.get("peroftmName"))) {
			this.peroftmName = objToString(getQRCodeJumpParamResponseEntityBodyMap.get("peroftmName"));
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
		if (this.isEmpty(this.serviceType)) {
			super.setMessage("该请求参数serviceType为空！");
			return false;
		}
		if (this.isEmpty(this.jumpName)) {
			super.setMessage("该请求参数jumpName为空！");
			return false;
		}
		if (this.isEmpty(this.jumpAddr)) {
			super.setMessage("该请求参数jumpAddr为空！");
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
		if (this.isNotEmpty(this.serviceType) && this.serviceType.length() > 1) {
			super.setMessage("该请求参数serviceType:[" + this.serviceType + "]超过规定最大长度（1位）！");
			return false;
		}
		if (this.isNotEmpty(this.jumpName) && this.jumpName.length() > 100) {
			super.setMessage("该请求参数jumpName:[" + this.jumpName + "]超过规定最大长度（100位）！");
			return false;
		}
		if (this.isNotEmpty(this.jumpAddr) && this.jumpAddr.length() > 500) {
			super.setMessage("该请求参数jumpAddr:[" + this.jumpAddr + "]超过规定最大长度（500位）！");
			return false;
		}
		if (this.isNotEmpty(this.jumpRoute) && this.jumpRoute.length() > 100) {
			super.setMessage("该请求参数jumpRoute:[" + this.jumpRoute + "]超过规定最大长度（100位）！");
			return false;
		}
		if (this.isNotEmpty(this.serviceBurypt) && this.serviceBurypt.length() > 4) {
			super.setMessage("该请求参数serviceBurypt:[" + this.serviceBurypt + "]超过规定最大长度（4位）！");
			return false;
		}
		if (this.isNotEmpty(this.serviceName) && this.serviceName.length() > 50) {
			super.setMessage("该请求参数serviceName:[" + this.serviceName + "]超过规定最大长度（50位）！");
			return false;
		}
		if (this.isNotEmpty(this.peroftmBurypt) && this.peroftmBurypt.length() > 4) {
			super.setMessage("该请求参数peroftmBurypt:[" + this.peroftmBurypt + "]超过规定最大长度（4位）！");
			return false;
		}
		if (this.isNotEmpty(this.peroftmName) && this.peroftmName.length() > 50) {
			super.setMessage("该请求参数peroftmName:[" + this.peroftmName + "]超过规定最大长度（50位）！");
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
		if(super.isNotEmpty(jumpAddr)) {
			sb.append("&jumpAddr=" + jumpAddr);
		}
		if(super.isNotEmpty(jumpName)) {
			sb.append("&jumpName=" + jumpName);
		}
		if(super.isNotEmpty(jumpRoute)) {
			sb.append("&jumpRoute=" + jumpRoute);
		}
		if(super.isNotEmpty(nonceStr)) {
			sb.append("&nonceStr=" + nonceStr);
		}
		if(super.isNotEmpty(peroftmBurypt)) {
			sb.append("&peroftmBurypt=" + peroftmBurypt);
		}
		if(super.isNotEmpty(peroftmName)) {
			sb.append("&peroftmName=" + peroftmName);
		}
		if(super.isNotEmpty(serviceBurypt)) {
			sb.append("&serviceBurypt=" + serviceBurypt);
		}
		if(super.isNotEmpty(serviceName)) {
			sb.append("&serviceName=" + serviceName);
		}
		if(super.isNotEmpty(serviceType)) {
			sb.append("&serviceType=" + serviceType);
		}
		String value = sb.toString();
		value = value.substring(1);
		return value;
	}

}
