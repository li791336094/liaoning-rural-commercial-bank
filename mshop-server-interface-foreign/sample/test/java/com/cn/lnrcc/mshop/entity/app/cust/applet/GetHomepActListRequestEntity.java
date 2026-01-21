package com.cn.lnrcc.mshop.entity.app.cust.applet;

import java.util.HashMap;
import java.util.Map;

import com.cn.lnrcc.mshop.entity.BaseReqEntity;
/** 获取首页活动列表请求报文 */
public class GetHomepActListRequestEntity extends BaseReqEntity {

	/** 随机字符串 */
	private String nonceStr = null;

	/** 商户号 */
	private String mchntNo = null;

	/** 客户唯一标识 */
	private String custTokenId = null;

	/** 业务标识 */
	private String serviceIdent = null;

	/** 客户经理名称 */
	private String custMngName = null;

	/** 客户经理柜员号 */
	private String tellerNo = null;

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
	 * @return 业务标识
	 */
	public String getServiceIdent() {
		return this.serviceIdent;
	}

	/**
	 * @param 业务标识
	 */
	public void setServiceIdent(String serviceIdent) {
		this.serviceIdent = serviceIdent;
	}

	/**
	 * @return 客户经理名称
	 */
	public String getCustMngName() {
		return this.custMngName;
	}

	/**
	 * @param 客户经理名称
	 */
	public void setCustMngName(String custMngName) {
		this.custMngName = custMngName;
	}

	/**
	 * @return 客户经理柜员号
	 */
	public String getTellerNo() {
		return this.tellerNo;
	}

	/**
	 * @param 客户经理柜员号
	 */
	public void setTellerNo(String tellerNo) {
		this.tellerNo = tellerNo;
	}

	/**
	 * 实例化接口
	 * @param mpParam 接收到的Map格式报文
	 */
	public static GetHomepActListRequestEntity getGetHomepActListRequestEntity(String appKey, Map<String, Object> mpParam) {
		GetHomepActListRequestEntity getHomepActListRequestEntity = new GetHomepActListRequestEntity();
		getHomepActListRequestEntity.setAppKey(appKey);
		getHomepActListRequestEntity.setGetHomepActListRequestEntityMap(mpParam);
		return getHomepActListRequestEntity;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getGetHomepActListRequestEntityMap() {

		Map<String, Object> getHomepActListRequestEntityMap = new HashMap<String, Object>();
		getHomepActListRequestEntityMap.put("header", this.getGetHomepActListRequestEntityHeaderMap());
		getHomepActListRequestEntityMap.put("body", this.getGetHomepActListRequestEntityBodyMap());
		return getHomepActListRequestEntityMap;
	}

	/**
	 * @返回报文头Map报文格式
	 */
	public Map<String, Object> getGetHomepActListRequestEntityHeaderMap() {

		return super.getReqEntityMap();
	}

	/**
	 * @返回报文体Map报文格式
	 */
	public Map<String, Object> getGetHomepActListRequestEntityBodyMap() {

		Map<String, Object> getHomepActListRequestEntityBodyMap = new HashMap<String, Object>();
		if (super.isNotEmpty(this.nonceStr)) {
			// 随机字符串
			getHomepActListRequestEntityBodyMap.put("nonceStr", this.nonceStr);
		}
		if (super.isNotEmpty(this.mchntNo)) {
			// 商户号
			getHomepActListRequestEntityBodyMap.put("mchntNo", this.mchntNo);
		}
		if (super.isNotEmpty(this.custTokenId)) {
			// 客户唯一标识
			getHomepActListRequestEntityBodyMap.put("custTokenId", this.custTokenId);
		}
		if (super.isNotEmpty(this.serviceIdent)) {
			// 业务标识
			getHomepActListRequestEntityBodyMap.put("serviceIdent", this.serviceIdent);
		}
		if (super.isNotEmpty(this.custMngName)) {
			// 客户经理名称
			getHomepActListRequestEntityBodyMap.put("custMngName", this.custMngName);
		}
		if (super.isNotEmpty(this.tellerNo)) {
			// 客户经理柜员号
			getHomepActListRequestEntityBodyMap.put("tellerNo", this.tellerNo);
		}
		return getHomepActListRequestEntityBodyMap;
	}

	/**
	 * @Map报文
	 */
	public void setGetHomepActListRequestEntityMap(Map<String, Object> getHomepActListRequestEntityMap) {

        this.setGetHomepActListRequestEntityHeaderMap((Map<String, Object>) getHomepActListRequestEntityMap.get("header"));
        this.setGetHomepActListRequestEntityBodyMap((Map<String, Object>) getHomepActListRequestEntityMap.get("body"));
	}

	/**
	 * @报文头Map报文
	 */
	public void setGetHomepActListRequestEntityHeaderMap(Map<String, Object> getHomepActListRequestEntityHeaderMap) {

        super.setReqEntityMap(getHomepActListRequestEntityHeaderMap);
	}

	/**
	 * @报文体Map报文
	 */
	public void setGetHomepActListRequestEntityBodyMap(Map<String, Object> getHomepActListRequestEntityBodyMap) {

		// 随机字符串
		if (super.isNotEmpty(getHomepActListRequestEntityBodyMap.get("nonceStr"))) {
			this.nonceStr = objToString(getHomepActListRequestEntityBodyMap.get("nonceStr"));
		}

		// 商户号
		if (super.isNotEmpty(getHomepActListRequestEntityBodyMap.get("mchntNo"))) {
			this.mchntNo = objToString(getHomepActListRequestEntityBodyMap.get("mchntNo"));
		}

		// 客户唯一标识
		if (super.isNotEmpty(getHomepActListRequestEntityBodyMap.get("custTokenId"))) {
			this.custTokenId = objToString(getHomepActListRequestEntityBodyMap.get("custTokenId"));
		}

		// 业务标识
		if (super.isNotEmpty(getHomepActListRequestEntityBodyMap.get("serviceIdent"))) {
			this.serviceIdent = objToString(getHomepActListRequestEntityBodyMap.get("serviceIdent"));
		}

		// 客户经理名称
		if (super.isNotEmpty(getHomepActListRequestEntityBodyMap.get("custMngName"))) {
			this.custMngName = objToString(getHomepActListRequestEntityBodyMap.get("custMngName"));
		}

		// 客户经理柜员号
		if (super.isNotEmpty(getHomepActListRequestEntityBodyMap.get("tellerNo"))) {
			this.tellerNo = objToString(getHomepActListRequestEntityBodyMap.get("tellerNo"));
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
		if (this.isEmpty(this.serviceIdent)) {
			super.setMessage("该请求参数serviceIdent为空！");
			return false;
		}
		if (this.isEmpty(this.custMngName)) {
			super.setMessage("该请求参数custMngName为空！");
			return false;
		}
		if (this.isEmpty(this.tellerNo)) {
			super.setMessage("该请求参数tellerNo为空！");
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
		if (this.isNotEmpty(this.serviceIdent) && this.serviceIdent.length() > 4) {
			super.setMessage("该请求参数serviceIdent:[" + this.serviceIdent + "]超过规定最大长度（4位）！");
			return false;
		}
		if (this.isNotEmpty(this.custMngName) && this.custMngName.length() > 50) {
			super.setMessage("该请求参数custMngName:[" + this.custMngName + "]超过规定最大长度（50位）！");
			return false;
		}
		if (this.isNotEmpty(this.tellerNo) && this.tellerNo.length() > 10) {
			super.setMessage("该请求参数tellerNo:[" + this.tellerNo + "]超过规定最大长度（10位）！");
			return false;
		}
		return true;
	}

	public String toString() {
		StringBuilder sb = new StringBuilder();
		if(super.isNotEmpty(custMngName)) {
			sb.append("&custMngName=" + custMngName);
		}
		if(super.isNotEmpty(custTokenId)) {
			sb.append("&custTokenId=" + custTokenId);
		}
		if(super.isNotEmpty(mchntNo)) {
			sb.append("&mchntNo=" + mchntNo);
		}
		if(super.isNotEmpty(nonceStr)) {
			sb.append("&nonceStr=" + nonceStr);
		}
		if(super.isNotEmpty(serviceIdent)) {
			sb.append("&serviceIdent=" + serviceIdent);
		}
		if(super.isNotEmpty(tellerNo)) {
			sb.append("&tellerNo=" + tellerNo);
		}
		String value = sb.toString();
		value = value.substring(1);
		return value;
	}

}
