package com.cn.lnrcc.mshop.entity.app.cust.applet;

import java.util.HashMap;
import java.util.Map;

import com.cn.lnrcc.mshop.entity.BaseReqEntity;
/** 启用停车码牌信息请求报文 */
public class EnableParkCodeplateInfoRequestEntity extends BaseReqEntity {

	/** 随机字符串 */
	private String nonceStr = null;

	/** 商户号 */
	private String mchntNo = null;

	/** 客户唯一标识 */
	private String custTokenId = null;

	/** 签约ID */
	private String signId = null;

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
	 * @return 签约ID
	 */
	public String getSignId() {
		return this.signId;
	}

	/**
	 * @param 签约ID
	 */
	public void setSignId(String signId) {
		this.signId = signId;
	}

	/**
	 * 实例化接口
	 * @param mpParam 接收到的Map格式报文
	 */
	public static EnableParkCodeplateInfoRequestEntity getEnableParkCodeplateInfoRequestEntity(String appKey, Map<String, Object> mpParam) {
		EnableParkCodeplateInfoRequestEntity enableParkCodeplateInfoRequestEntity = new EnableParkCodeplateInfoRequestEntity();
		enableParkCodeplateInfoRequestEntity.setAppKey(appKey);
		enableParkCodeplateInfoRequestEntity.setEnableParkCodeplateInfoRequestEntityMap(mpParam);
		return enableParkCodeplateInfoRequestEntity;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getEnableParkCodeplateInfoRequestEntityMap() {

		Map<String, Object> enableParkCodeplateInfoRequestEntityMap = new HashMap<String, Object>();
		enableParkCodeplateInfoRequestEntityMap.put("header", this.getEnableParkCodeplateInfoRequestEntityHeaderMap());
		enableParkCodeplateInfoRequestEntityMap.put("body", this.getEnableParkCodeplateInfoRequestEntityBodyMap());
		return enableParkCodeplateInfoRequestEntityMap;
	}

	/**
	 * @返回报文头Map报文格式
	 */
	public Map<String, Object> getEnableParkCodeplateInfoRequestEntityHeaderMap() {

		return super.getReqEntityMap();
	}

	/**
	 * @返回报文体Map报文格式
	 */
	public Map<String, Object> getEnableParkCodeplateInfoRequestEntityBodyMap() {

		Map<String, Object> enableParkCodeplateInfoRequestEntityBodyMap = new HashMap<String, Object>();
		if (super.isNotEmpty(this.nonceStr)) {
			// 随机字符串
			enableParkCodeplateInfoRequestEntityBodyMap.put("nonceStr", this.nonceStr);
		}
		if (super.isNotEmpty(this.mchntNo)) {
			// 商户号
			enableParkCodeplateInfoRequestEntityBodyMap.put("mchntNo", this.mchntNo);
		}
		if (super.isNotEmpty(this.custTokenId)) {
			// 客户唯一标识
			enableParkCodeplateInfoRequestEntityBodyMap.put("custTokenId", this.custTokenId);
		}
		if (super.isNotEmpty(this.signId)) {
			// 签约ID
			enableParkCodeplateInfoRequestEntityBodyMap.put("signId", this.signId);
		}
		return enableParkCodeplateInfoRequestEntityBodyMap;
	}

	/**
	 * @Map报文
	 */
	public void setEnableParkCodeplateInfoRequestEntityMap(Map<String, Object> enableParkCodeplateInfoRequestEntityMap) {

        this.setEnableParkCodeplateInfoRequestEntityHeaderMap((Map<String, Object>) enableParkCodeplateInfoRequestEntityMap.get("header"));
        this.setEnableParkCodeplateInfoRequestEntityBodyMap((Map<String, Object>) enableParkCodeplateInfoRequestEntityMap.get("body"));
	}

	/**
	 * @报文头Map报文
	 */
	public void setEnableParkCodeplateInfoRequestEntityHeaderMap(Map<String, Object> enableParkCodeplateInfoRequestEntityHeaderMap) {

        super.setReqEntityMap(enableParkCodeplateInfoRequestEntityHeaderMap);
	}

	/**
	 * @报文体Map报文
	 */
	public void setEnableParkCodeplateInfoRequestEntityBodyMap(Map<String, Object> enableParkCodeplateInfoRequestEntityBodyMap) {

		// 随机字符串
		if (super.isNotEmpty(enableParkCodeplateInfoRequestEntityBodyMap.get("nonceStr"))) {
			this.nonceStr = objToString(enableParkCodeplateInfoRequestEntityBodyMap.get("nonceStr"));
		}

		// 商户号
		if (super.isNotEmpty(enableParkCodeplateInfoRequestEntityBodyMap.get("mchntNo"))) {
			this.mchntNo = objToString(enableParkCodeplateInfoRequestEntityBodyMap.get("mchntNo"));
		}

		// 客户唯一标识
		if (super.isNotEmpty(enableParkCodeplateInfoRequestEntityBodyMap.get("custTokenId"))) {
			this.custTokenId = objToString(enableParkCodeplateInfoRequestEntityBodyMap.get("custTokenId"));
		}

		// 签约ID
		if (super.isNotEmpty(enableParkCodeplateInfoRequestEntityBodyMap.get("signId"))) {
			this.signId = objToString(enableParkCodeplateInfoRequestEntityBodyMap.get("signId"));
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
		if (this.isEmpty(this.signId)) {
			super.setMessage("该请求参数signId为空！");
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
		if (this.isNotEmpty(this.signId) && this.signId.length() > 40) {
			super.setMessage("该请求参数signId:[" + this.signId + "]超过规定最大长度（40位）！");
			return false;
		}
		return true;
	}

	public String toString() {
		StringBuilder sb = new StringBuilder();
		if(super.isNotEmpty(custTokenId)) {
			sb.append("&custTokenId=" + custTokenId);
		}
		if(super.isNotEmpty(mchntNo)) {
			sb.append("&mchntNo=" + mchntNo);
		}
		if(super.isNotEmpty(nonceStr)) {
			sb.append("&nonceStr=" + nonceStr);
		}
		if(super.isNotEmpty(signId)) {
			sb.append("&signId=" + signId);
		}
		String value = sb.toString();
		value = value.substring(1);
		return value;
	}

}
