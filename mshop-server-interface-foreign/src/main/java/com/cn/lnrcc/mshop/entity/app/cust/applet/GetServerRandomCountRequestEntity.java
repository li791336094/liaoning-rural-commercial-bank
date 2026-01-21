package com.cn.lnrcc.mshop.entity.app.cust.applet;

import java.util.HashMap;
import java.util.Map;

import com.cn.lnrcc.mshop.entity.BaseReqEntity;
/** 获取服务端随机数请求报文 */
public class GetServerRandomCountRequestEntity extends BaseReqEntity {

	/** 随机字符串 */
	private String nonceStr = null;

	/** 商户号 */
	private String mchntNo = null;

	/** 客户唯一标识 */
	private String custTokenId = null;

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
	 * 实例化接口
	 * @param mpParam 接收到的Map格式报文
	 */
	public static GetServerRandomCountRequestEntity getGetServerRandomCountRequestEntity(String appKey, Map<String, Object> mpParam) {
		GetServerRandomCountRequestEntity getServerRandomCountRequestEntity = new GetServerRandomCountRequestEntity();
		getServerRandomCountRequestEntity.setAppKey(appKey);
		getServerRandomCountRequestEntity.setGetServerRandomCountRequestEntityMap(mpParam);
		return getServerRandomCountRequestEntity;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getGetServerRandomCountRequestEntityMap() {

		Map<String, Object> getServerRandomCountRequestEntityMap = new HashMap<String, Object>();
		getServerRandomCountRequestEntityMap.put("header", this.getGetServerRandomCountRequestEntityHeaderMap());
		getServerRandomCountRequestEntityMap.put("body", this.getGetServerRandomCountRequestEntityBodyMap());
		return getServerRandomCountRequestEntityMap;
	}

	/**
	 * @返回报文头Map报文格式
	 */
	public Map<String, Object> getGetServerRandomCountRequestEntityHeaderMap() {

		return super.getReqEntityMap();
	}

	/**
	 * @返回报文体Map报文格式
	 */
	public Map<String, Object> getGetServerRandomCountRequestEntityBodyMap() {

		Map<String, Object> getServerRandomCountRequestEntityBodyMap = new HashMap<String, Object>();
		if (super.isNotEmpty(this.nonceStr)) {
			// 随机字符串
			getServerRandomCountRequestEntityBodyMap.put("nonceStr", this.nonceStr);
		}
		if (super.isNotEmpty(this.mchntNo)) {
			// 商户号
			getServerRandomCountRequestEntityBodyMap.put("mchntNo", this.mchntNo);
		}
		if (super.isNotEmpty(this.custTokenId)) {
			// 客户唯一标识
			getServerRandomCountRequestEntityBodyMap.put("custTokenId", this.custTokenId);
		}
		return getServerRandomCountRequestEntityBodyMap;
	}

	/**
	 * @Map报文
	 */
	public void setGetServerRandomCountRequestEntityMap(Map<String, Object> getServerRandomCountRequestEntityMap) {

        this.setGetServerRandomCountRequestEntityHeaderMap((Map<String, Object>) getServerRandomCountRequestEntityMap.get("header"));
        this.setGetServerRandomCountRequestEntityBodyMap((Map<String, Object>) getServerRandomCountRequestEntityMap.get("body"));
	}

	/**
	 * @报文头Map报文
	 */
	public void setGetServerRandomCountRequestEntityHeaderMap(Map<String, Object> getServerRandomCountRequestEntityHeaderMap) {

        super.setReqEntityMap(getServerRandomCountRequestEntityHeaderMap);
	}

	/**
	 * @报文体Map报文
	 */
	public void setGetServerRandomCountRequestEntityBodyMap(Map<String, Object> getServerRandomCountRequestEntityBodyMap) {

		// 随机字符串
		if (super.isNotEmpty(getServerRandomCountRequestEntityBodyMap.get("nonceStr"))) {
			this.nonceStr = objToString(getServerRandomCountRequestEntityBodyMap.get("nonceStr"));
		}

		// 商户号
		if (super.isNotEmpty(getServerRandomCountRequestEntityBodyMap.get("mchntNo"))) {
			this.mchntNo = objToString(getServerRandomCountRequestEntityBodyMap.get("mchntNo"));
		}

		// 客户唯一标识
		if (super.isNotEmpty(getServerRandomCountRequestEntityBodyMap.get("custTokenId"))) {
			this.custTokenId = objToString(getServerRandomCountRequestEntityBodyMap.get("custTokenId"));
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
		String value = sb.toString();
		value = value.substring(1);
		return value;
	}

}
