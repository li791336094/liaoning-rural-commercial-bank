package com.cn.lnrcc.mshop.entity.app.cust.applet;

import java.util.HashMap;
import java.util.Map;

import com.cn.lnrcc.mshop.entity.BaseReqEntity;
/** 获取地图加密签名请求报文 */
public class GetMapSecretKeySignRequestEntity extends BaseReqEntity {

	/** 随机字符串 */
	private String nonceStr = null;

	/** 商户号 */
	private String mchntNo = null;

	/** 客户唯一标识 */
	private String custTokenId = null;

	/** 请求字符串 */
	private String signNoSk = null;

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
	 * @return 请求字符串
	 */
	public String getSignNoSk() {
		return this.signNoSk;
	}

	/**
	 * @param 请求字符串
	 */
	public void setSignNoSk(String signNoSk) {
		this.signNoSk = signNoSk;
	}

	/**
	 * 实例化接口
	 * @param mpParam 接收到的Map格式报文
	 */
	public static GetMapSecretKeySignRequestEntity getGetMapSecretKeySignRequestEntity(String appKey, Map<String, Object> mpParam) {
		GetMapSecretKeySignRequestEntity getMapSecretKeySignRequestEntity = new GetMapSecretKeySignRequestEntity();
		getMapSecretKeySignRequestEntity.setAppKey(appKey);
		getMapSecretKeySignRequestEntity.setGetMapSecretKeySignRequestEntityMap(mpParam);
		return getMapSecretKeySignRequestEntity;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getGetMapSecretKeySignRequestEntityMap() {

		Map<String, Object> getMapSecretKeySignRequestEntityMap = new HashMap<String, Object>();
		getMapSecretKeySignRequestEntityMap.put("header", this.getGetMapSecretKeySignRequestEntityHeaderMap());
		getMapSecretKeySignRequestEntityMap.put("body", this.getGetMapSecretKeySignRequestEntityBodyMap());
		return getMapSecretKeySignRequestEntityMap;
	}

	/**
	 * @返回报文头Map报文格式
	 */
	public Map<String, Object> getGetMapSecretKeySignRequestEntityHeaderMap() {

		return super.getReqEntityMap();
	}

	/**
	 * @返回报文体Map报文格式
	 */
	public Map<String, Object> getGetMapSecretKeySignRequestEntityBodyMap() {

		Map<String, Object> getMapSecretKeySignRequestEntityBodyMap = new HashMap<String, Object>();
		if (super.isNotEmpty(this.nonceStr)) {
			// 随机字符串
			getMapSecretKeySignRequestEntityBodyMap.put("nonceStr", this.nonceStr);
		}
		if (super.isNotEmpty(this.mchntNo)) {
			// 商户号
			getMapSecretKeySignRequestEntityBodyMap.put("mchntNo", this.mchntNo);
		}
		//if (super.isNotEmpty(this.custTokenId)) {
			// 客户唯一标识
			getMapSecretKeySignRequestEntityBodyMap.put("custTokenId", this.custTokenId);
		//}
		if (super.isNotEmpty(this.signNoSk)) {
			// 请求字符串
			getMapSecretKeySignRequestEntityBodyMap.put("signNoSk", this.signNoSk);
		}
		return getMapSecretKeySignRequestEntityBodyMap;
	}

	/**
	 * @Map报文
	 */
	public void setGetMapSecretKeySignRequestEntityMap(Map<String, Object> getMapSecretKeySignRequestEntityMap) {

        this.setGetMapSecretKeySignRequestEntityHeaderMap((Map<String, Object>) getMapSecretKeySignRequestEntityMap.get("header"));
        this.setGetMapSecretKeySignRequestEntityBodyMap((Map<String, Object>) getMapSecretKeySignRequestEntityMap.get("body"));
	}

	/**
	 * @报文头Map报文
	 */
	public void setGetMapSecretKeySignRequestEntityHeaderMap(Map<String, Object> getMapSecretKeySignRequestEntityHeaderMap) {

        super.setReqEntityMap(getMapSecretKeySignRequestEntityHeaderMap);
	}

	/**
	 * @报文体Map报文
	 */
	public void setGetMapSecretKeySignRequestEntityBodyMap(Map<String, Object> getMapSecretKeySignRequestEntityBodyMap) {

		// 随机字符串
		if (super.isNotEmpty(getMapSecretKeySignRequestEntityBodyMap.get("nonceStr"))) {
			this.nonceStr = objToString(getMapSecretKeySignRequestEntityBodyMap.get("nonceStr"));
		}

		// 商户号
		if (super.isNotEmpty(getMapSecretKeySignRequestEntityBodyMap.get("mchntNo"))) {
			this.mchntNo = objToString(getMapSecretKeySignRequestEntityBodyMap.get("mchntNo"));
		}

		// 客户唯一标识
		//if (super.isNotEmpty(getMapSecretKeySignRequestEntityBodyMap.get("custTokenId"))) {
			this.custTokenId = objToString(getMapSecretKeySignRequestEntityBodyMap.get("custTokenId"));
		//}

		// 请求字符串
		if (super.isNotEmpty(getMapSecretKeySignRequestEntityBodyMap.get("signNoSk"))) {
			this.signNoSk = objToString(getMapSecretKeySignRequestEntityBodyMap.get("signNoSk"));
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
		if (this.isEmpty(this.signNoSk)) {
			super.setMessage("该请求参数signNoSk为空！");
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
//		if (this.isNotEmpty(this.custTokenId) && this.custTokenId.length() > 32) {
//			super.setMessage("该请求参数custTokenId:[" + this.custTokenId + "]超过规定最大长度（32位）！");
//			return false;
//		}
		if (this.isNotEmpty(this.signNoSk) && this.signNoSk.length() > 512) {
			super.setMessage("该请求参数signNoSk:[" + this.signNoSk + "]超过规定最大长度（512位）！");
			return false;
		}
		return true;
	}

	public String toString() {
		StringBuilder sb = new StringBuilder();
		//if(super.isNotEmpty(custTokenId)) {
			sb.append("&custTokenId=" + custTokenId);
		///}
		if(super.isNotEmpty(mchntNo)) {
			sb.append("&mchntNo=" + mchntNo);
		}
		if(super.isNotEmpty(nonceStr)) {
			sb.append("&nonceStr=" + nonceStr);
		}
		if(super.isNotEmpty(signNoSk)) {
			sb.append("&signNoSk=" + signNoSk);
		}
		String value = sb.toString();
		value = value.substring(1);
		return value;
	}

}
