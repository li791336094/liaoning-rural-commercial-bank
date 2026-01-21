package com.cn.lnrcc.mshop.entity.app.cust.applet;

import java.util.HashMap;
import java.util.Map;

import com.cn.lnrcc.mshop.entity.BaseReqEntity;
/** 获取网点信息请求报文 */
public class GetOutletsInfoRequestEntity extends BaseReqEntity {

	/** 随机字符串 */
	private String nonceStr = null;

	/** 商户号 */
	private String mchntNo = null;

	/** 客户唯一标识 */
	private String custTokenId = null;

	/** 机构号 */
	private String orgNo = null;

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
	 * @return 机构号
	 */
	public String getOrgNo() {
		return this.orgNo;
	}

	/**
	 * @param 机构号
	 */
	public void setOrgNo(String orgNo) {
		this.orgNo = orgNo;
	}

	/**
	 * 实例化接口
	 * @param mpParam 接收到的Map格式报文
	 */
	public static GetOutletsInfoRequestEntity getGetOutletsInfoRequestEntity(String appKey, Map<String, Object> mpParam) {
		GetOutletsInfoRequestEntity getOutletsInfoRequestEntity = new GetOutletsInfoRequestEntity();
		getOutletsInfoRequestEntity.setAppKey(appKey);
		getOutletsInfoRequestEntity.setGetOutletsInfoRequestEntityMap(mpParam);
		return getOutletsInfoRequestEntity;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getGetOutletsInfoRequestEntityMap() {

		Map<String, Object> getOutletsInfoRequestEntityMap = new HashMap<String, Object>();
		getOutletsInfoRequestEntityMap.put("header", this.getGetOutletsInfoRequestEntityHeaderMap());
		getOutletsInfoRequestEntityMap.put("body", this.getGetOutletsInfoRequestEntityBodyMap());
		return getOutletsInfoRequestEntityMap;
	}

	/**
	 * @返回报文头Map报文格式
	 */
	public Map<String, Object> getGetOutletsInfoRequestEntityHeaderMap() {

		return super.getReqEntityMap();
	}

	/**
	 * @返回报文体Map报文格式
	 */
	public Map<String, Object> getGetOutletsInfoRequestEntityBodyMap() {

		Map<String, Object> getOutletsInfoRequestEntityBodyMap = new HashMap<String, Object>();
		if (super.isNotEmpty(this.nonceStr)) {
			// 随机字符串
			getOutletsInfoRequestEntityBodyMap.put("nonceStr", this.nonceStr);
		}
		if (super.isNotEmpty(this.mchntNo)) {
			// 商户号
			getOutletsInfoRequestEntityBodyMap.put("mchntNo", this.mchntNo);
		}
		if (super.isNotEmpty(this.custTokenId)) {
			// 客户唯一标识
			getOutletsInfoRequestEntityBodyMap.put("custTokenId", this.custTokenId);
		}
		if (super.isNotEmpty(this.orgNo)) {
			// 机构号
			getOutletsInfoRequestEntityBodyMap.put("orgNo", this.orgNo);
		}
		return getOutletsInfoRequestEntityBodyMap;
	}

	/**
	 * @Map报文
	 */
	public void setGetOutletsInfoRequestEntityMap(Map<String, Object> getOutletsInfoRequestEntityMap) {

        this.setGetOutletsInfoRequestEntityHeaderMap((Map<String, Object>) getOutletsInfoRequestEntityMap.get("header"));
        this.setGetOutletsInfoRequestEntityBodyMap((Map<String, Object>) getOutletsInfoRequestEntityMap.get("body"));
	}

	/**
	 * @报文头Map报文
	 */
	public void setGetOutletsInfoRequestEntityHeaderMap(Map<String, Object> getOutletsInfoRequestEntityHeaderMap) {

        super.setReqEntityMap(getOutletsInfoRequestEntityHeaderMap);
	}

	/**
	 * @报文体Map报文
	 */
	public void setGetOutletsInfoRequestEntityBodyMap(Map<String, Object> getOutletsInfoRequestEntityBodyMap) {

		// 随机字符串
		if (super.isNotEmpty(getOutletsInfoRequestEntityBodyMap.get("nonceStr"))) {
			this.nonceStr = objToString(getOutletsInfoRequestEntityBodyMap.get("nonceStr"));
		}

		// 商户号
		if (super.isNotEmpty(getOutletsInfoRequestEntityBodyMap.get("mchntNo"))) {
			this.mchntNo = objToString(getOutletsInfoRequestEntityBodyMap.get("mchntNo"));
		}

		// 客户唯一标识
		if (super.isNotEmpty(getOutletsInfoRequestEntityBodyMap.get("custTokenId"))) {
			this.custTokenId = objToString(getOutletsInfoRequestEntityBodyMap.get("custTokenId"));
		}

		// 机构号
		if (super.isNotEmpty(getOutletsInfoRequestEntityBodyMap.get("orgNo"))) {
			this.orgNo = objToString(getOutletsInfoRequestEntityBodyMap.get("orgNo"));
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
		if (this.isEmpty(this.orgNo)) {
			super.setMessage("该请求参数orgNo为空！");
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
		if (this.isNotEmpty(this.orgNo) && this.orgNo.length() > 4) {
			super.setMessage("该请求参数orgNo:[" + this.orgNo + "]超过规定最大长度（4位）！");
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
		if(super.isNotEmpty(orgNo)) {
			sb.append("&orgNo=" + orgNo);
		}
		String value = sb.toString();
		value = value.substring(1);
		return value;
	}

}
