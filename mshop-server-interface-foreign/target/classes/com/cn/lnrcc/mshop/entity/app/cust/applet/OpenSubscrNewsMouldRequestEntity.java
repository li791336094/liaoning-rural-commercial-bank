package com.cn.lnrcc.mshop.entity.app.cust.applet;

import java.util.HashMap;
import java.util.Map;

import com.cn.lnrcc.mshop.entity.BaseReqEntity;
/** 开通订阅消息模板请求报文 */
public class OpenSubscrNewsMouldRequestEntity extends BaseReqEntity {

	/** 随机字符串 */
	private String nonceStr = null;

	/** 商户号 */
	private String mchntNo = null;

	/** 客户唯一标识 */
	private String custTokenId = null;

	/** 消息模板ID数组 */
	private String newsMouldIdS = null;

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
	 * @return 消息模板ID数组
	 */
	public String getNewsMouldIdS() {
		return this.newsMouldIdS;
	}

	/**
	 * @param 消息模板ID数组
	 */
	public void setNewsMouldIdS(String newsMouldIdS) {
		this.newsMouldIdS = newsMouldIdS;
	}

	/**
	 * 实例化接口
	 * @param mpParam 接收到的Map格式报文
	 */
	public static OpenSubscrNewsMouldRequestEntity getOpenSubscrNewsMouldRequestEntity(String appKey, Map<String, Object> mpParam) {
		OpenSubscrNewsMouldRequestEntity openSubscrNewsMouldRequestEntity = new OpenSubscrNewsMouldRequestEntity();
		openSubscrNewsMouldRequestEntity.setAppKey(appKey);
		openSubscrNewsMouldRequestEntity.setOpenSubscrNewsMouldRequestEntityMap(mpParam);
		return openSubscrNewsMouldRequestEntity;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getOpenSubscrNewsMouldRequestEntityMap() {

		Map<String, Object> openSubscrNewsMouldRequestEntityMap = new HashMap<String, Object>();
		openSubscrNewsMouldRequestEntityMap.put("header", this.getOpenSubscrNewsMouldRequestEntityHeaderMap());
		openSubscrNewsMouldRequestEntityMap.put("body", this.getOpenSubscrNewsMouldRequestEntityBodyMap());
		return openSubscrNewsMouldRequestEntityMap;
	}

	/**
	 * @返回报文头Map报文格式
	 */
	public Map<String, Object> getOpenSubscrNewsMouldRequestEntityHeaderMap() {

		return super.getReqEntityMap();
	}

	/**
	 * @返回报文体Map报文格式
	 */
	public Map<String, Object> getOpenSubscrNewsMouldRequestEntityBodyMap() {

		Map<String, Object> openSubscrNewsMouldRequestEntityBodyMap = new HashMap<String, Object>();
		if (super.isNotEmpty(this.nonceStr)) {
			// 随机字符串
			openSubscrNewsMouldRequestEntityBodyMap.put("nonceStr", this.nonceStr);
		}
		if (super.isNotEmpty(this.mchntNo)) {
			// 商户号
			openSubscrNewsMouldRequestEntityBodyMap.put("mchntNo", this.mchntNo);
		}
		if (super.isNotEmpty(this.custTokenId)) {
			// 客户唯一标识
			openSubscrNewsMouldRequestEntityBodyMap.put("custTokenId", this.custTokenId);
		}
		if (super.isNotEmpty(this.newsMouldIdS)) {
			// 消息模板ID数组
			openSubscrNewsMouldRequestEntityBodyMap.put("newsMouldIdS", this.newsMouldIdS);
		}
		return openSubscrNewsMouldRequestEntityBodyMap;
	}

	/**
	 * @Map报文
	 */
	public void setOpenSubscrNewsMouldRequestEntityMap(Map<String, Object> openSubscrNewsMouldRequestEntityMap) {

        this.setOpenSubscrNewsMouldRequestEntityHeaderMap((Map<String, Object>) openSubscrNewsMouldRequestEntityMap.get("header"));
        this.setOpenSubscrNewsMouldRequestEntityBodyMap((Map<String, Object>) openSubscrNewsMouldRequestEntityMap.get("body"));
	}

	/**
	 * @报文头Map报文
	 */
	public void setOpenSubscrNewsMouldRequestEntityHeaderMap(Map<String, Object> openSubscrNewsMouldRequestEntityHeaderMap) {

        super.setReqEntityMap(openSubscrNewsMouldRequestEntityHeaderMap);
	}

	/**
	 * @报文体Map报文
	 */
	public void setOpenSubscrNewsMouldRequestEntityBodyMap(Map<String, Object> openSubscrNewsMouldRequestEntityBodyMap) {

		// 随机字符串
		if (super.isNotEmpty(openSubscrNewsMouldRequestEntityBodyMap.get("nonceStr"))) {
			this.nonceStr = objToString(openSubscrNewsMouldRequestEntityBodyMap.get("nonceStr"));
		}

		// 商户号
		if (super.isNotEmpty(openSubscrNewsMouldRequestEntityBodyMap.get("mchntNo"))) {
			this.mchntNo = objToString(openSubscrNewsMouldRequestEntityBodyMap.get("mchntNo"));
		}

		// 客户唯一标识
		if (super.isNotEmpty(openSubscrNewsMouldRequestEntityBodyMap.get("custTokenId"))) {
			this.custTokenId = objToString(openSubscrNewsMouldRequestEntityBodyMap.get("custTokenId"));
		}

		// 消息模板ID数组
		if (super.isNotEmpty(openSubscrNewsMouldRequestEntityBodyMap.get("newsMouldIdS"))) {
			this.newsMouldIdS = objToString(openSubscrNewsMouldRequestEntityBodyMap.get("newsMouldIdS"));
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
		if (this.isEmpty(this.newsMouldIdS)) {
			super.setMessage("该请求参数newsMouldIdS为空！");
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
		if(super.isNotEmpty(newsMouldIdS)) {
			sb.append("&newsMouldIdS=" + newsMouldIdS);
		}
		if(super.isNotEmpty(nonceStr)) {
			sb.append("&nonceStr=" + nonceStr);
		}
		String value = sb.toString();
		value = value.substring(1);
		return value;
	}

}
