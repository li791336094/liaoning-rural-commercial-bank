package com.cn.lnrcc.mshop.entity.app.cust.applet;

import java.util.HashMap;
import java.util.Map;

import com.cn.lnrcc.mshop.entity.BaseReqEntity;
/** 获取客户允许绑卡列表请求报文 */
public class GetCustAllowBindCardListRequestEntity extends BaseReqEntity {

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

	/** 已绑卡号 */
	private String finishBindCardNo = null;

	/** 客户信息 */
	private String custInfo = null;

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
	 * @return 已绑卡号
	 */
	public String getFinishBindCardNo() {
		return this.finishBindCardNo;
	}

	/**
	 * @param 已绑卡号
	 */
	public void setFinishBindCardNo(String finishBindCardNo) {
		this.finishBindCardNo = finishBindCardNo;
	}

	/**
	 * @return 客户信息
	 */
	public String getCustInfo() {
		return this.custInfo;
	}

	/**
	 * @param 客户信息
	 */
	public void setCustInfo(String custInfo) {
		this.custInfo = custInfo;
	}

	/**
	 * 实例化接口
	 * @param mpParam 接收到的Map格式报文
	 */
	public static GetCustAllowBindCardListRequestEntity getGetCustAllowBindCardListRequestEntity(String appKey, Map<String, Object> mpParam) {
		GetCustAllowBindCardListRequestEntity getCustAllowBindCardListRequestEntity = new GetCustAllowBindCardListRequestEntity();
		getCustAllowBindCardListRequestEntity.setAppKey(appKey);
		getCustAllowBindCardListRequestEntity.setGetCustAllowBindCardListRequestEntityMap(mpParam);
		return getCustAllowBindCardListRequestEntity;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getGetCustAllowBindCardListRequestEntityMap() {

		Map<String, Object> getCustAllowBindCardListRequestEntityMap = new HashMap<String, Object>();
		getCustAllowBindCardListRequestEntityMap.put("header", this.getGetCustAllowBindCardListRequestEntityHeaderMap());
		getCustAllowBindCardListRequestEntityMap.put("body", this.getGetCustAllowBindCardListRequestEntityBodyMap());
		return getCustAllowBindCardListRequestEntityMap;
	}

	/**
	 * @返回报文头Map报文格式
	 */
	public Map<String, Object> getGetCustAllowBindCardListRequestEntityHeaderMap() {

		return super.getReqEntityMap();
	}

	/**
	 * @返回报文体Map报文格式
	 */
	public Map<String, Object> getGetCustAllowBindCardListRequestEntityBodyMap() {

		Map<String, Object> getCustAllowBindCardListRequestEntityBodyMap = new HashMap<String, Object>();
		if (super.isNotEmpty(this.nonceStr)) {
			// 随机字符串
			getCustAllowBindCardListRequestEntityBodyMap.put("nonceStr", this.nonceStr);
		}
		if (super.isNotEmpty(this.mchntNo)) {
			// 商户号
			getCustAllowBindCardListRequestEntityBodyMap.put("mchntNo", this.mchntNo);
		}
		if (super.isNotEmpty(this.custTokenId)) {
			// 客户唯一标识
			getCustAllowBindCardListRequestEntityBodyMap.put("custTokenId", this.custTokenId);
		}
		if (super.isNotEmpty(this.reqId)) {
			// 请求ID
			getCustAllowBindCardListRequestEntityBodyMap.put("reqId", this.reqId);
		}
		if (super.isNotEmpty(this.appletId)) {
			// 小程序ID
			getCustAllowBindCardListRequestEntityBodyMap.put("appletId", this.appletId);
		}
		if (super.isNotEmpty(this.finishBindCardNo)) {
			// 已绑卡号
			getCustAllowBindCardListRequestEntityBodyMap.put("finishBindCardNo", this.finishBindCardNo);
		}
		if (super.isNotEmpty(this.custInfo)) {
			// 客户信息
			getCustAllowBindCardListRequestEntityBodyMap.put("custInfo", this.custInfo);
		}
		return getCustAllowBindCardListRequestEntityBodyMap;
	}

	/**
	 * @Map报文
	 */
	public void setGetCustAllowBindCardListRequestEntityMap(Map<String, Object> getCustAllowBindCardListRequestEntityMap) {

        this.setGetCustAllowBindCardListRequestEntityHeaderMap((Map<String, Object>) getCustAllowBindCardListRequestEntityMap.get("header"));
        this.setGetCustAllowBindCardListRequestEntityBodyMap((Map<String, Object>) getCustAllowBindCardListRequestEntityMap.get("body"));
	}

	/**
	 * @报文头Map报文
	 */
	public void setGetCustAllowBindCardListRequestEntityHeaderMap(Map<String, Object> getCustAllowBindCardListRequestEntityHeaderMap) {

        super.setReqEntityMap(getCustAllowBindCardListRequestEntityHeaderMap);
	}

	/**
	 * @报文体Map报文
	 */
	public void setGetCustAllowBindCardListRequestEntityBodyMap(Map<String, Object> getCustAllowBindCardListRequestEntityBodyMap) {

		// 随机字符串
		if (super.isNotEmpty(getCustAllowBindCardListRequestEntityBodyMap.get("nonceStr"))) {
			this.nonceStr = objToString(getCustAllowBindCardListRequestEntityBodyMap.get("nonceStr"));
		}

		// 商户号
		if (super.isNotEmpty(getCustAllowBindCardListRequestEntityBodyMap.get("mchntNo"))) {
			this.mchntNo = objToString(getCustAllowBindCardListRequestEntityBodyMap.get("mchntNo"));
		}

		// 客户唯一标识
		if (super.isNotEmpty(getCustAllowBindCardListRequestEntityBodyMap.get("custTokenId"))) {
			this.custTokenId = objToString(getCustAllowBindCardListRequestEntityBodyMap.get("custTokenId"));
		}

		// 请求ID
		if (super.isNotEmpty(getCustAllowBindCardListRequestEntityBodyMap.get("reqId"))) {
			this.reqId = objToString(getCustAllowBindCardListRequestEntityBodyMap.get("reqId"));
		}

		// 小程序ID
		if (super.isNotEmpty(getCustAllowBindCardListRequestEntityBodyMap.get("appletId"))) {
			this.appletId = objToString(getCustAllowBindCardListRequestEntityBodyMap.get("appletId"));
		}

		// 已绑卡号
		if (super.isNotEmpty(getCustAllowBindCardListRequestEntityBodyMap.get("finishBindCardNo"))) {
			this.finishBindCardNo = objToString(getCustAllowBindCardListRequestEntityBodyMap.get("finishBindCardNo"));
		}

		// 客户信息
		if (super.isNotEmpty(getCustAllowBindCardListRequestEntityBodyMap.get("custInfo"))) {
			this.custInfo = objToString(getCustAllowBindCardListRequestEntityBodyMap.get("custInfo"));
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
		if (this.isEmpty(this.custInfo)) {
			super.setMessage("该请求参数custInfo为空！");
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
		return true;
	}

	public String toString() {
		StringBuilder sb = new StringBuilder();
		if(super.isNotEmpty(appletId)) {
			sb.append("&appletId=" + appletId);
		}
		if(super.isNotEmpty(custInfo)) {
			sb.append("&custInfo=" + custInfo);
		}
		if(super.isNotEmpty(custTokenId)) {
			sb.append("&custTokenId=" + custTokenId);
		}
		if(super.isNotEmpty(finishBindCardNo)) {
			sb.append("&finishBindCardNo=" + finishBindCardNo);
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
		String value = sb.toString();
		value = value.substring(1);
		return value;
	}

}
