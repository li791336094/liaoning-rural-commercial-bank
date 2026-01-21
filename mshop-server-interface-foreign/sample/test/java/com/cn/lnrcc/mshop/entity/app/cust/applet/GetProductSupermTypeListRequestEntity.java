package com.cn.lnrcc.mshop.entity.app.cust.applet;

import java.util.HashMap;
import java.util.Map;

import com.cn.lnrcc.mshop.entity.BaseReqEntity;
/** 获取产品超市类型列表请求报文 */
public class GetProductSupermTypeListRequestEntity extends BaseReqEntity {

	/** 随机字符串 */
	private String nonceStr = null;

	/** 商户号 */
	private String mchntNo = null;

	/** 客户唯一标识 */
	private String custTokenId = null;

	/** 类别ID */
	private String typeId = null;

	/** 来源渠道 */
	private String ori = null;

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
	 * @return 类别ID
	 */
	public String getTypeId() {
		return this.typeId;
	}

	/**
	 * @param 类别ID
	 */
	public void setTypeId(String typeId) {
		this.typeId = typeId;
	}

	/**
	 * @return 来源渠道
	 */
	public String getOri() {
		return this.ori;
	}

	/**
	 * @param 来源渠道
	 */
	public void setOri(String ori) {
		this.ori = ori;
	}

	/**
	 * 实例化接口
	 * @param mpParam 接收到的Map格式报文
	 */
	public static GetProductSupermTypeListRequestEntity getGetProductSupermTypeListRequestEntity(String appKey, Map<String, Object> mpParam) {
		GetProductSupermTypeListRequestEntity getProductSupermTypeListRequestEntity = new GetProductSupermTypeListRequestEntity();
		getProductSupermTypeListRequestEntity.setAppKey(appKey);
		getProductSupermTypeListRequestEntity.setGetProductSupermTypeListRequestEntityMap(mpParam);
		return getProductSupermTypeListRequestEntity;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getGetProductSupermTypeListRequestEntityMap() {

		Map<String, Object> getProductSupermTypeListRequestEntityMap = new HashMap<String, Object>();
		getProductSupermTypeListRequestEntityMap.put("header", this.getGetProductSupermTypeListRequestEntityHeaderMap());
		getProductSupermTypeListRequestEntityMap.put("body", this.getGetProductSupermTypeListRequestEntityBodyMap());
		return getProductSupermTypeListRequestEntityMap;
	}

	/**
	 * @返回报文头Map报文格式
	 */
	public Map<String, Object> getGetProductSupermTypeListRequestEntityHeaderMap() {

		return super.getReqEntityMap();
	}

	/**
	 * @返回报文体Map报文格式
	 */
	public Map<String, Object> getGetProductSupermTypeListRequestEntityBodyMap() {

		Map<String, Object> getProductSupermTypeListRequestEntityBodyMap = new HashMap<String, Object>();
		if (super.isNotEmpty(this.nonceStr)) {
			// 随机字符串
			getProductSupermTypeListRequestEntityBodyMap.put("nonceStr", this.nonceStr);
		}
		if (super.isNotEmpty(this.mchntNo)) {
			// 商户号
			getProductSupermTypeListRequestEntityBodyMap.put("mchntNo", this.mchntNo);
		}
		if (super.isNotEmpty(this.custTokenId)) {
			// 客户唯一标识
			getProductSupermTypeListRequestEntityBodyMap.put("custTokenId", this.custTokenId);
		}
		if (super.isNotEmpty(this.typeId)) {
			// 类别ID
			getProductSupermTypeListRequestEntityBodyMap.put("typeId", this.typeId);
		}
		if (super.isNotEmpty(this.ori)) {
			// 来源渠道
			getProductSupermTypeListRequestEntityBodyMap.put("ori", this.ori);
		}
		return getProductSupermTypeListRequestEntityBodyMap;
	}

	/**
	 * @Map报文
	 */
	public void setGetProductSupermTypeListRequestEntityMap(Map<String, Object> getProductSupermTypeListRequestEntityMap) {

        this.setGetProductSupermTypeListRequestEntityHeaderMap((Map<String, Object>) getProductSupermTypeListRequestEntityMap.get("header"));
        this.setGetProductSupermTypeListRequestEntityBodyMap((Map<String, Object>) getProductSupermTypeListRequestEntityMap.get("body"));
	}

	/**
	 * @报文头Map报文
	 */
	public void setGetProductSupermTypeListRequestEntityHeaderMap(Map<String, Object> getProductSupermTypeListRequestEntityHeaderMap) {

        super.setReqEntityMap(getProductSupermTypeListRequestEntityHeaderMap);
	}

	/**
	 * @报文体Map报文
	 */
	public void setGetProductSupermTypeListRequestEntityBodyMap(Map<String, Object> getProductSupermTypeListRequestEntityBodyMap) {

		// 随机字符串
		if (super.isNotEmpty(getProductSupermTypeListRequestEntityBodyMap.get("nonceStr"))) {
			this.nonceStr = objToString(getProductSupermTypeListRequestEntityBodyMap.get("nonceStr"));
		}

		// 商户号
		if (super.isNotEmpty(getProductSupermTypeListRequestEntityBodyMap.get("mchntNo"))) {
			this.mchntNo = objToString(getProductSupermTypeListRequestEntityBodyMap.get("mchntNo"));
		}

		// 客户唯一标识
		if (super.isNotEmpty(getProductSupermTypeListRequestEntityBodyMap.get("custTokenId"))) {
			this.custTokenId = objToString(getProductSupermTypeListRequestEntityBodyMap.get("custTokenId"));
		}

		// 类别ID
		if (super.isNotEmpty(getProductSupermTypeListRequestEntityBodyMap.get("typeId"))) {
			this.typeId = objToString(getProductSupermTypeListRequestEntityBodyMap.get("typeId"));
		}

		// 来源渠道
		if (super.isNotEmpty(getProductSupermTypeListRequestEntityBodyMap.get("ori"))) {
			this.ori = objToString(getProductSupermTypeListRequestEntityBodyMap.get("ori"));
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
		if (this.isNotEmpty(this.typeId) && this.typeId.length() > 1) {
			super.setMessage("该请求参数typeId:[" + this.typeId + "]超过规定最大长度（1位）！");
			return false;
		}
		if (this.isNotEmpty(this.ori) && this.ori.length() > 10) {
			super.setMessage("该请求参数ori:[" + this.ori + "]超过规定最大长度（10位）！");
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
		if(super.isNotEmpty(ori)) {
			sb.append("&ori=" + ori);
		}
		if(super.isNotEmpty(typeId)) {
			sb.append("&typeId=" + typeId);
		}
		String value = sb.toString();
		value = value.substring(1);
		return value;
	}

}
