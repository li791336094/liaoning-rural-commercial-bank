package com.cn.lnrcc.mshop.entity.app.cust.applet;

import java.util.HashMap;
import java.util.Map;

import com.cn.lnrcc.mshop.entity.BaseReqEntity;
/** 获取行政区机构信息请求报文 */
public class GetAdministOrgInfoRequestEntity extends BaseReqEntity {

	/** 随机字符串 */
	private String nonceStr = null;

	/** 商户号 */
	private String mchntNo = null;

	/** 客户唯一标识 */
	private String custTokenId = null;

	/** 行政区代码 */
	private String areaNumber = null;

	/** 定位标识 0-开启 1-未开启 */
	private String fixBitIdent = null;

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
	 * @return 行政区代码
	 */
	public String getAreaNumber() {
		return this.areaNumber;
	}

	/**
	 * @param 行政区代码
	 */
	public void setAreaNumber(String areaNumber) {
		this.areaNumber = areaNumber;
	}

	/**
	 * @return 定位标识 0-开启 1-未开启
	 */
	public String getFixBitIdent() {
		return this.fixBitIdent;
	}

	/**
	 * @param 定位标识 0-开启 1-未开启
	 */
	public void setFixBitIdent(String fixBitIdent) {
		this.fixBitIdent = fixBitIdent;
	}

	/**
	 * 实例化接口
	 * @param mpParam 接收到的Map格式报文
	 */
	public static GetAdministOrgInfoRequestEntity getGetAdministOrgInfoRequestEntity(String appKey, Map<String, Object> mpParam) {
		GetAdministOrgInfoRequestEntity getAdministOrgInfoRequestEntity = new GetAdministOrgInfoRequestEntity();
		getAdministOrgInfoRequestEntity.setAppKey(appKey);
		getAdministOrgInfoRequestEntity.setGetAdministOrgInfoRequestEntityMap(mpParam);
		return getAdministOrgInfoRequestEntity;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getGetAdministOrgInfoRequestEntityMap() {

		Map<String, Object> getAdministOrgInfoRequestEntityMap = new HashMap<String, Object>();
		getAdministOrgInfoRequestEntityMap.put("header", this.getGetAdministOrgInfoRequestEntityHeaderMap());
		getAdministOrgInfoRequestEntityMap.put("body", this.getGetAdministOrgInfoRequestEntityBodyMap());
		return getAdministOrgInfoRequestEntityMap;
	}

	/**
	 * @返回报文头Map报文格式
	 */
	public Map<String, Object> getGetAdministOrgInfoRequestEntityHeaderMap() {

		return super.getReqEntityMap();
	}

	/**
	 * @返回报文体Map报文格式
	 */
	public Map<String, Object> getGetAdministOrgInfoRequestEntityBodyMap() {

		Map<String, Object> getAdministOrgInfoRequestEntityBodyMap = new HashMap<String, Object>();
		if (super.isNotEmpty(this.nonceStr)) {
			// 随机字符串
			getAdministOrgInfoRequestEntityBodyMap.put("nonceStr", this.nonceStr);
		}
		if (super.isNotEmpty(this.mchntNo)) {
			// 商户号
			getAdministOrgInfoRequestEntityBodyMap.put("mchntNo", this.mchntNo);
		}
		if (super.isNotEmpty(this.custTokenId)) {
			// 客户唯一标识
			getAdministOrgInfoRequestEntityBodyMap.put("custTokenId", this.custTokenId);
		}
		if (super.isNotEmpty(this.areaNumber)) {
			// 行政区代码
			getAdministOrgInfoRequestEntityBodyMap.put("areaNumber", this.areaNumber);
		}
		if (super.isNotEmpty(this.fixBitIdent)) {
			// 定位标识 0开启 1未开启
			getAdministOrgInfoRequestEntityBodyMap.put("fixBitIdent", this.fixBitIdent);
		}
		return getAdministOrgInfoRequestEntityBodyMap;
	}

	/**
	 * @Map报文
	 */
	public void setGetAdministOrgInfoRequestEntityMap(Map<String, Object> getAdministOrgInfoRequestEntityMap) {

        this.setGetAdministOrgInfoRequestEntityHeaderMap((Map<String, Object>) getAdministOrgInfoRequestEntityMap.get("header"));
        this.setGetAdministOrgInfoRequestEntityBodyMap((Map<String, Object>) getAdministOrgInfoRequestEntityMap.get("body"));
	}

	/**
	 * @报文头Map报文
	 */
	public void setGetAdministOrgInfoRequestEntityHeaderMap(Map<String, Object> getAdministOrgInfoRequestEntityHeaderMap) {

        super.setReqEntityMap(getAdministOrgInfoRequestEntityHeaderMap);
	}

	/**
	 * @报文体Map报文
	 */
	public void setGetAdministOrgInfoRequestEntityBodyMap(Map<String, Object> getAdministOrgInfoRequestEntityBodyMap) {

		// 随机字符串
		if (super.isNotEmpty(getAdministOrgInfoRequestEntityBodyMap.get("nonceStr"))) {
			this.nonceStr = objToString(getAdministOrgInfoRequestEntityBodyMap.get("nonceStr"));
		}

		// 商户号
		if (super.isNotEmpty(getAdministOrgInfoRequestEntityBodyMap.get("mchntNo"))) {
			this.mchntNo = objToString(getAdministOrgInfoRequestEntityBodyMap.get("mchntNo"));
		}

		// 客户唯一标识
		if (super.isNotEmpty(getAdministOrgInfoRequestEntityBodyMap.get("custTokenId"))) {
			this.custTokenId = objToString(getAdministOrgInfoRequestEntityBodyMap.get("custTokenId"));
		}

		// 行政区代码
		if (super.isNotEmpty(getAdministOrgInfoRequestEntityBodyMap.get("areaNumber"))) {
			this.areaNumber = objToString(getAdministOrgInfoRequestEntityBodyMap.get("areaNumber"));
		}

		// 定位标识 0开启 1未开启
		if (super.isNotEmpty(getAdministOrgInfoRequestEntityBodyMap.get("fixBitIdent"))) {
			this.fixBitIdent = objToString(getAdministOrgInfoRequestEntityBodyMap.get("fixBitIdent"));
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
		if (this.isEmpty(this.areaNumber)) {
			super.setMessage("该请求参数areaNumber为空！");
			return false;
		}
		if (this.isEmpty(this.fixBitIdent)) {
			super.setMessage("该请求参数fixBitIdent为空！");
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
		if (this.isNotEmpty(this.areaNumber) && this.areaNumber.length() > 20) {
			super.setMessage("该请求参数areaNumber:[" + this.areaNumber + "]超过规定最大长度（20位）！");
			return false;
		}
		if (this.isNotEmpty(this.fixBitIdent) && this.fixBitIdent.length() > 1) {
			super.setMessage("该请求参数fixBitIdent:[" + this.fixBitIdent + "]超过规定最大长度（1位）！");
			return false;
		}
		return true;
	}

	public String toString() {
		StringBuilder sb = new StringBuilder();
		if(super.isNotEmpty(areaNumber)) {
			sb.append("&areaNumber=" + areaNumber);
		}
		if(super.isNotEmpty(custTokenId)) {
			sb.append("&custTokenId=" + custTokenId);
		}
		if(super.isNotEmpty(fixBitIdent)) {
			sb.append("&fixBitIdent=" + fixBitIdent);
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
