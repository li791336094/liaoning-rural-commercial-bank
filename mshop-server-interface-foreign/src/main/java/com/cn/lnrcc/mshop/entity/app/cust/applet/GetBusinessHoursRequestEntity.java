package com.cn.lnrcc.mshop.entity.app.cust.applet;

import java.util.HashMap;
import java.util.Map;

import com.cn.lnrcc.mshop.entity.BaseReqEntity;
/** 营业时间段查询请求报文 */
public class GetBusinessHoursRequestEntity extends BaseReqEntity {

	/** 随机字符串 */
	private String nonceStr = null;

	/** 商户号 */
	private String mchntNo = null;

	/** 客户唯一标识 */
	private String custTokenId = null;

	/** 交易渠道 */
	private String tranChannel = null;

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
	 * @return 交易渠道
	 */
	public String getTranChannel() {
		return this.tranChannel;
	}

	/**
	 * @param 交易渠道
	 */
	public void setTranChannel(String tranChannel) {
		this.tranChannel = tranChannel;
	}

	/**
	 * 实例化接口
	 * @param mpParam 接收到的Map格式报文
	 */
	public static GetBusinessHoursRequestEntity getGetBusinessHoursRequestEntity(String appKey, Map<String, Object> mpParam) {
		GetBusinessHoursRequestEntity getBusinessHoursRequestEntity = new GetBusinessHoursRequestEntity();
		getBusinessHoursRequestEntity.setAppKey(appKey);
		getBusinessHoursRequestEntity.setGetBusinessHoursRequestEntityMap(mpParam);
		return getBusinessHoursRequestEntity;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getGetBusinessHoursRequestEntityMap() {

		Map<String, Object> getBusinessHoursRequestEntityMap = new HashMap<String, Object>();
		getBusinessHoursRequestEntityMap.put("header", this.getGetBusinessHoursRequestEntityHeaderMap());
		getBusinessHoursRequestEntityMap.put("body", this.getGetBusinessHoursRequestEntityBodyMap());
		return getBusinessHoursRequestEntityMap;
	}

	/**
	 * @返回报文头Map报文格式
	 */
	public Map<String, Object> getGetBusinessHoursRequestEntityHeaderMap() {

		return super.getReqEntityMap();
	}

	/**
	 * @返回报文体Map报文格式
	 */
	public Map<String, Object> getGetBusinessHoursRequestEntityBodyMap() {

		Map<String, Object> getBusinessHoursRequestEntityBodyMap = new HashMap<String, Object>();
		if (super.isNotEmpty(this.nonceStr)) {
			// 随机字符串
			getBusinessHoursRequestEntityBodyMap.put("nonceStr", this.nonceStr);
		}
		if (super.isNotEmpty(this.mchntNo)) {
			// 商户号
			getBusinessHoursRequestEntityBodyMap.put("mchntNo", this.mchntNo);
		}
		if (super.isNotEmpty(this.custTokenId)) {
			// 客户唯一标识
			getBusinessHoursRequestEntityBodyMap.put("custTokenId", this.custTokenId);
		}
		if (super.isNotEmpty(this.tranChannel)) {
			// 交易渠道
			getBusinessHoursRequestEntityBodyMap.put("tranChannel", this.tranChannel);
		}
		return getBusinessHoursRequestEntityBodyMap;
	}

	/**
	 * @Map报文
	 */
	public void setGetBusinessHoursRequestEntityMap(Map<String, Object> getBusinessHoursRequestEntityMap) {

        this.setGetBusinessHoursRequestEntityHeaderMap((Map<String, Object>) getBusinessHoursRequestEntityMap.get("header"));
        this.setGetBusinessHoursRequestEntityBodyMap((Map<String, Object>) getBusinessHoursRequestEntityMap.get("body"));
	}

	/**
	 * @报文头Map报文
	 */
	public void setGetBusinessHoursRequestEntityHeaderMap(Map<String, Object> getBusinessHoursRequestEntityHeaderMap) {

        super.setReqEntityMap(getBusinessHoursRequestEntityHeaderMap);
	}

	/**
	 * @报文体Map报文
	 */
	public void setGetBusinessHoursRequestEntityBodyMap(Map<String, Object> getBusinessHoursRequestEntityBodyMap) {

		// 随机字符串
		if (super.isNotEmpty(getBusinessHoursRequestEntityBodyMap.get("nonceStr"))) {
			this.nonceStr = objToString(getBusinessHoursRequestEntityBodyMap.get("nonceStr"));
		}

		// 商户号
		if (super.isNotEmpty(getBusinessHoursRequestEntityBodyMap.get("mchntNo"))) {
			this.mchntNo = objToString(getBusinessHoursRequestEntityBodyMap.get("mchntNo"));
		}

		// 客户唯一标识
		if (super.isNotEmpty(getBusinessHoursRequestEntityBodyMap.get("custTokenId"))) {
			this.custTokenId = objToString(getBusinessHoursRequestEntityBodyMap.get("custTokenId"));
		}

		// 交易渠道
		if (super.isNotEmpty(getBusinessHoursRequestEntityBodyMap.get("tranChannel"))) {
			this.tranChannel = objToString(getBusinessHoursRequestEntityBodyMap.get("tranChannel"));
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
		if (this.isEmpty(this.tranChannel)) {
			super.setMessage("该请求参数tranChannel为空！");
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
		if (this.isNotEmpty(this.tranChannel) && this.tranChannel.length() > 8) {
			super.setMessage("该请求参数tranChannel:[" + this.tranChannel + "]超过规定最大长度（8位）！");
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
		if(super.isNotEmpty(tranChannel)) {
			sb.append("&tranChannel=" + tranChannel);
		}
		String value = sb.toString();
		value = value.substring(1);
		return value;
	}

}
