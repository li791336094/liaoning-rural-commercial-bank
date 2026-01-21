package com.cn.lnrcc.mshop.entity.app.cust.applet;

import java.util.HashMap;
import java.util.Map;

import com.cn.lnrcc.mshop.entity.BaseReqEntity;
/** 微信一键客户绑卡请求报文 */
public class WechatOnekeyCustBindCardRequestEntity extends BaseReqEntity {

	/** 随机字符串 */
	private String nonceStr = null;

	/** 商户号 */
	private String mchntNo = null;

	/** 客户唯一标识 */
	private String custTokenId = null;

	/** 请求ID */
	private String reqId = null;

	/** 小程序ID */
	private String appletId = null;

	/** TOKENID */
	private String tokenId = null;

	/** 卡号 */
	private String cardNo = null;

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
	 * @return 请求ID
	 */
	public String getReqId() {
		return this.reqId;
	}

	/**
	 * @param 请求ID
	 */
	public void setReqId(String reqId) {
		this.reqId = reqId;
	}

	/**
	 * @return 小程序ID
	 */
	public String getAppletId() {
		return this.appletId;
	}

	/**
	 * @param 小程序ID
	 */
	public void setAppletId(String appletId) {
		this.appletId = appletId;
	}

	/**
	 * @return TOKENID
	 */
	public String getTokenId() {
		return this.tokenId;
	}

	/**
	 * @param TOKENID
	 */
	public void setTokenId(String tokenId) {
		this.tokenId = tokenId;
	}

	/**
	 * @return 卡号
	 */
	public String getCardNo() {
		return this.cardNo;
	}

	/**
	 * @param 卡号
	 */
	public void setCardNo(String cardNo) {
		this.cardNo = cardNo;
	}

	/**
	 * 实例化接口
	 * @param mpParam 接收到的Map格式报文
	 */
	public static WechatOnekeyCustBindCardRequestEntity getWechatOnekeyCustBindCardRequestEntity(String appKey, Map<String, Object> mpParam) {
		WechatOnekeyCustBindCardRequestEntity wechatOnekeyCustBindCardRequestEntity = new WechatOnekeyCustBindCardRequestEntity();
		wechatOnekeyCustBindCardRequestEntity.setAppKey(appKey);
		wechatOnekeyCustBindCardRequestEntity.setWechatOnekeyCustBindCardRequestEntityMap(mpParam);
		return wechatOnekeyCustBindCardRequestEntity;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getWechatOnekeyCustBindCardRequestEntityMap() {

		Map<String, Object> wechatOnekeyCustBindCardRequestEntityMap = new HashMap<String, Object>();
		wechatOnekeyCustBindCardRequestEntityMap.put("header", this.getWechatOnekeyCustBindCardRequestEntityHeaderMap());
		wechatOnekeyCustBindCardRequestEntityMap.put("body", this.getWechatOnekeyCustBindCardRequestEntityBodyMap());
		return wechatOnekeyCustBindCardRequestEntityMap;
	}

	/**
	 * @返回报文头Map报文格式
	 */
	public Map<String, Object> getWechatOnekeyCustBindCardRequestEntityHeaderMap() {

		return super.getReqEntityMap();
	}

	/**
	 * @返回报文体Map报文格式
	 */
	public Map<String, Object> getWechatOnekeyCustBindCardRequestEntityBodyMap() {

		Map<String, Object> wechatOnekeyCustBindCardRequestEntityBodyMap = new HashMap<String, Object>();
		if (super.isNotEmpty(this.nonceStr)) {
			// 随机字符串
			wechatOnekeyCustBindCardRequestEntityBodyMap.put("nonceStr", this.nonceStr);
		}
		if (super.isNotEmpty(this.mchntNo)) {
			// 商户号
			wechatOnekeyCustBindCardRequestEntityBodyMap.put("mchntNo", this.mchntNo);
		}
		if (super.isNotEmpty(this.custTokenId)) {
			// 客户唯一标识
			wechatOnekeyCustBindCardRequestEntityBodyMap.put("custTokenId", this.custTokenId);
		}
		if (super.isNotEmpty(this.reqId)) {
			// 请求ID
			wechatOnekeyCustBindCardRequestEntityBodyMap.put("reqId", this.reqId);
		}
		if (super.isNotEmpty(this.appletId)) {
			// 小程序ID
			wechatOnekeyCustBindCardRequestEntityBodyMap.put("appletId", this.appletId);
		}
		if (super.isNotEmpty(this.tokenId)) {
			// TOKENID
			wechatOnekeyCustBindCardRequestEntityBodyMap.put("tokenId", this.tokenId);
		}
		if (super.isNotEmpty(this.cardNo)) {
			// 卡号
			wechatOnekeyCustBindCardRequestEntityBodyMap.put("cardNo", this.cardNo);
		}
		return wechatOnekeyCustBindCardRequestEntityBodyMap;
	}

	/**
	 * @Map报文
	 */
	public void setWechatOnekeyCustBindCardRequestEntityMap(Map<String, Object> wechatOnekeyCustBindCardRequestEntityMap) {

        this.setWechatOnekeyCustBindCardRequestEntityHeaderMap((Map<String, Object>) wechatOnekeyCustBindCardRequestEntityMap.get("header"));
        this.setWechatOnekeyCustBindCardRequestEntityBodyMap((Map<String, Object>) wechatOnekeyCustBindCardRequestEntityMap.get("body"));
	}

	/**
	 * @报文头Map报文
	 */
	public void setWechatOnekeyCustBindCardRequestEntityHeaderMap(Map<String, Object> wechatOnekeyCustBindCardRequestEntityHeaderMap) {

        super.setReqEntityMap(wechatOnekeyCustBindCardRequestEntityHeaderMap);
	}

	/**
	 * @报文体Map报文
	 */
	public void setWechatOnekeyCustBindCardRequestEntityBodyMap(Map<String, Object> wechatOnekeyCustBindCardRequestEntityBodyMap) {

		// 随机字符串
		if (super.isNotEmpty(wechatOnekeyCustBindCardRequestEntityBodyMap.get("nonceStr"))) {
			this.nonceStr = objToString(wechatOnekeyCustBindCardRequestEntityBodyMap.get("nonceStr"));
		}

		// 商户号
		if (super.isNotEmpty(wechatOnekeyCustBindCardRequestEntityBodyMap.get("mchntNo"))) {
			this.mchntNo = objToString(wechatOnekeyCustBindCardRequestEntityBodyMap.get("mchntNo"));
		}

		// 客户唯一标识
		if (super.isNotEmpty(wechatOnekeyCustBindCardRequestEntityBodyMap.get("custTokenId"))) {
			this.custTokenId = objToString(wechatOnekeyCustBindCardRequestEntityBodyMap.get("custTokenId"));
		}

		// 请求ID
		if (super.isNotEmpty(wechatOnekeyCustBindCardRequestEntityBodyMap.get("reqId"))) {
			this.reqId = objToString(wechatOnekeyCustBindCardRequestEntityBodyMap.get("reqId"));
		}

		// 小程序ID
		if (super.isNotEmpty(wechatOnekeyCustBindCardRequestEntityBodyMap.get("appletId"))) {
			this.appletId = objToString(wechatOnekeyCustBindCardRequestEntityBodyMap.get("appletId"));
		}

		// TOKENID
		if (super.isNotEmpty(wechatOnekeyCustBindCardRequestEntityBodyMap.get("tokenId"))) {
			this.tokenId = objToString(wechatOnekeyCustBindCardRequestEntityBodyMap.get("tokenId"));
		}

		// 卡号
		if (super.isNotEmpty(wechatOnekeyCustBindCardRequestEntityBodyMap.get("cardNo"))) {
			this.cardNo = objToString(wechatOnekeyCustBindCardRequestEntityBodyMap.get("cardNo"));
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
		if (this.isEmpty(this.reqId)) {
			super.setMessage("该请求参数reqId为空！");
			return false;
		}
		if (this.isEmpty(this.appletId)) {
			super.setMessage("该请求参数appletId为空！");
			return false;
		}
		if (this.isEmpty(this.tokenId)) {
			super.setMessage("该请求参数tokenId为空！");
			return false;
		}
		if (this.isEmpty(this.cardNo)) {
			super.setMessage("该请求参数cardNo为空！");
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
		if (this.isNotEmpty(this.reqId) && this.reqId.length() > 40) {
			super.setMessage("该请求参数reqId:[" + this.reqId + "]超过规定最大长度（40位）！");
			return false;
		}
		if (this.isNotEmpty(this.appletId) && this.appletId.length() > 40) {
			super.setMessage("该请求参数appletId:[" + this.appletId + "]超过规定最大长度（40位）！");
			return false;
		}
		if (this.isNotEmpty(this.tokenId) && this.tokenId.length() > 40) {
			super.setMessage("该请求参数tokenId:[" + this.tokenId + "]超过规定最大长度（40位）！");
			return false;
		}
		if (this.isNotEmpty(this.cardNo) && this.cardNo.length() > 25) {
			super.setMessage("该请求参数cardNo:[" + this.cardNo + "]超过规定最大长度（25位）！");
			return false;
		}
		return true;
	}

	public String toString() {
		StringBuilder sb = new StringBuilder();
		if(super.isNotEmpty(appletId)) {
			sb.append("&appletId=" + appletId);
		}
		if(super.isNotEmpty(cardNo)) {
			sb.append("&cardNo=" + cardNo);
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
		if(super.isNotEmpty(reqId)) {
			sb.append("&reqId=" + reqId);
		}
		if(super.isNotEmpty(tokenId)) {
			sb.append("&tokenId=" + tokenId);
		}
		String value = sb.toString();
		value = value.substring(1);
		return value;
	}

}
