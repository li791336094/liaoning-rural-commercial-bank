package com.cn.lnrcc.mshop.entity.app.cust.applet;

import java.util.HashMap;
import java.util.Map;

import com.cn.lnrcc.mshop.entity.BaseReqEntity;
/** 获取客户定期存款列表请求报文 */
public class GetCustRegularDepositListRequestEntity extends BaseReqEntity {

	/** 随机字符串 */
	private String nonceStr = null;

	/** 商户号 */
	private String mchntNo = null;

	/** 客户唯一标识 */
	private String custTokenId = null;

	/** 安全校验标识 */
	private String secCheckIdent = null;

	/** 渠道标识 */
	private String channelIdent = null;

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
	 * @return 安全校验标识
	 */
	public String getSecCheckIdent() {
		return this.secCheckIdent;
	}

	/**
	 * @param 安全校验标识
	 */
	public void setSecCheckIdent(String secCheckIdent) {
		this.secCheckIdent = secCheckIdent;
	}

	/**
	 * @return 渠道标识
	 */
	public String getChannelIdent() {
		return this.channelIdent;
	}

	/**
	 * @param 渠道标识
	 */
	public void setChannelIdent(String channelIdent) {
		this.channelIdent = channelIdent;
	}

	/**
	 * 实例化接口
	 * @param mpParam 接收到的Map格式报文
	 */
	public static GetCustRegularDepositListRequestEntity getGetCustRegularDepositListRequestEntity(String appKey, Map<String, Object> mpParam) {
		GetCustRegularDepositListRequestEntity getCustRegularDepositListRequestEntity = new GetCustRegularDepositListRequestEntity();
		getCustRegularDepositListRequestEntity.setAppKey(appKey);
		getCustRegularDepositListRequestEntity.setGetCustRegularDepositListRequestEntityMap(mpParam);
		return getCustRegularDepositListRequestEntity;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getGetCustRegularDepositListRequestEntityMap() {

		Map<String, Object> getCustRegularDepositListRequestEntityMap = new HashMap<String, Object>();
		getCustRegularDepositListRequestEntityMap.put("header", this.getGetCustRegularDepositListRequestEntityHeaderMap());
		getCustRegularDepositListRequestEntityMap.put("body", this.getGetCustRegularDepositListRequestEntityBodyMap());
		return getCustRegularDepositListRequestEntityMap;
	}

	/**
	 * @返回报文头Map报文格式
	 */
	public Map<String, Object> getGetCustRegularDepositListRequestEntityHeaderMap() {

		return super.getReqEntityMap();
	}

	/**
	 * @返回报文体Map报文格式
	 */
	public Map<String, Object> getGetCustRegularDepositListRequestEntityBodyMap() {

		Map<String, Object> getCustRegularDepositListRequestEntityBodyMap = new HashMap<String, Object>();
		if (super.isNotEmpty(this.nonceStr)) {
			// 随机字符串
			getCustRegularDepositListRequestEntityBodyMap.put("nonceStr", this.nonceStr);
		}
		if (super.isNotEmpty(this.mchntNo)) {
			// 商户号
			getCustRegularDepositListRequestEntityBodyMap.put("mchntNo", this.mchntNo);
		}
		if (super.isNotEmpty(this.custTokenId)) {
			// 客户唯一标识
			getCustRegularDepositListRequestEntityBodyMap.put("custTokenId", this.custTokenId);
		}
		if (super.isNotEmpty(this.secCheckIdent)) {
			// 安全校验标识
			getCustRegularDepositListRequestEntityBodyMap.put("secCheckIdent", this.secCheckIdent);
		}
		if (super.isNotEmpty(this.channelIdent)) {
			// 渠道标识
			getCustRegularDepositListRequestEntityBodyMap.put("channelIdent", this.channelIdent);
		}
		return getCustRegularDepositListRequestEntityBodyMap;
	}

	/**
	 * @Map报文
	 */
	public void setGetCustRegularDepositListRequestEntityMap(Map<String, Object> getCustRegularDepositListRequestEntityMap) {

        this.setGetCustRegularDepositListRequestEntityHeaderMap((Map<String, Object>) getCustRegularDepositListRequestEntityMap.get("header"));
        this.setGetCustRegularDepositListRequestEntityBodyMap((Map<String, Object>) getCustRegularDepositListRequestEntityMap.get("body"));
	}

	/**
	 * @报文头Map报文
	 */
	public void setGetCustRegularDepositListRequestEntityHeaderMap(Map<String, Object> getCustRegularDepositListRequestEntityHeaderMap) {

        super.setReqEntityMap(getCustRegularDepositListRequestEntityHeaderMap);
	}

	/**
	 * @报文体Map报文
	 */
	public void setGetCustRegularDepositListRequestEntityBodyMap(Map<String, Object> getCustRegularDepositListRequestEntityBodyMap) {

		// 随机字符串
		if (super.isNotEmpty(getCustRegularDepositListRequestEntityBodyMap.get("nonceStr"))) {
			this.nonceStr = objToString(getCustRegularDepositListRequestEntityBodyMap.get("nonceStr"));
		}

		// 商户号
		if (super.isNotEmpty(getCustRegularDepositListRequestEntityBodyMap.get("mchntNo"))) {
			this.mchntNo = objToString(getCustRegularDepositListRequestEntityBodyMap.get("mchntNo"));
		}

		// 客户唯一标识
		if (super.isNotEmpty(getCustRegularDepositListRequestEntityBodyMap.get("custTokenId"))) {
			this.custTokenId = objToString(getCustRegularDepositListRequestEntityBodyMap.get("custTokenId"));
		}

		// 安全校验标识
		if (super.isNotEmpty(getCustRegularDepositListRequestEntityBodyMap.get("secCheckIdent"))) {
			this.secCheckIdent = objToString(getCustRegularDepositListRequestEntityBodyMap.get("secCheckIdent"));
		}

		// 渠道标识
		if (super.isNotEmpty(getCustRegularDepositListRequestEntityBodyMap.get("channelIdent"))) {
			this.channelIdent = objToString(getCustRegularDepositListRequestEntityBodyMap.get("channelIdent"));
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
		if (this.isEmpty(this.secCheckIdent)) {
			super.setMessage("该请求参数secCheckIdent为空！");
			return false;
		}
		if (this.isEmpty(this.channelIdent)) {
			super.setMessage("该请求参数channelIdent为空！");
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
		if (this.isNotEmpty(this.channelIdent) && this.channelIdent.length() > 1) {
			super.setMessage("该请求参数channelIdent:[" + this.channelIdent + "]超过规定最大长度（1位）！");
			return false;
		}
		return true;
	}

	public String toString() {
		StringBuilder sb = new StringBuilder();
		if(super.isNotEmpty(channelIdent)) {
			sb.append("&channelIdent=" + channelIdent);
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
		if(super.isNotEmpty(secCheckIdent)) {
			sb.append("&secCheckIdent=" + secCheckIdent);
		}
		String value = sb.toString();
		value = value.substring(1);
		return value;
	}

}
