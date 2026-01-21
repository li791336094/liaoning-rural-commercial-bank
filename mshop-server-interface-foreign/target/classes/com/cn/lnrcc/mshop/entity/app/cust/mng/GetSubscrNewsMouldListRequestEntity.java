package com.cn.lnrcc.mshop.entity.app.cust.mng;

import java.util.HashMap;
import java.util.Map;

import com.cn.lnrcc.utils.json.JsonUtil;
import com.cn.lnrcc.mshop.entity.BaseReqEntity;
/** 获取订阅消息模板列表请求报文 */
public class GetSubscrNewsMouldListRequestEntity extends BaseReqEntity {

	/** 随机字符串 */
	private String nonceStr = null;

	/** 机构号 */
	private String orgNo = null;

	/** 客户经理号 */
	private String custMngNo = null;

	/** 客户唯一标识 */
	private String custTokenId = null;

	/** 业务类型 A001-实时叫号 A002-经理营销 */
	private String serviceType = null;

	/** 消息模板类型 0-一次性订阅 1-长期订阅 */
	private String newsMouldType = null;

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
	 * @return 客户经理号
	 */
	public String getCustMngNo() {
		return this.custMngNo;
	}

	/**
	 * @param 客户经理号
	 */
	public void setCustMngNo(String custMngNo) {
		this.custMngNo = custMngNo;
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
	 * @return 业务类型 A001-实时叫号 A002-经理营销
	 */
	public String getServiceType() {
		return this.serviceType;
	}

	/**
	 * @param 业务类型 A001-实时叫号 A002-经理营销
	 */
	public void setServiceType(String serviceType) {
		this.serviceType = serviceType;
	}

	/**
	 * @return 消息模板类型 0-一次性订阅 1-长期订阅
	 */
	public String getNewsMouldType() {
		return this.newsMouldType;
	}

	/**
	 * @param 消息模板类型 0-一次性订阅 1-长期订阅
	 */
	public void setNewsMouldType(String newsMouldType) {
		this.newsMouldType = newsMouldType;
	}

	/**
	 * 实例化接口
	 * @param mpParam 接收到的Map格式报文
	 */
	public static GetSubscrNewsMouldListRequestEntity getGetSubscrNewsMouldListRequestEntity(String appKey, Map<String, Object> mpParam) {
		GetSubscrNewsMouldListRequestEntity getSubscrNewsMouldListRequestEntity = new GetSubscrNewsMouldListRequestEntity();
		getSubscrNewsMouldListRequestEntity.setAppKey(appKey);
		getSubscrNewsMouldListRequestEntity.setGetSubscrNewsMouldListRequestEntityMap(mpParam);
		return getSubscrNewsMouldListRequestEntity;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getGetSubscrNewsMouldListRequestEntityMap() {

		Map<String, Object> getSubscrNewsMouldListRequestEntityMap = new HashMap<String, Object>();
		getSubscrNewsMouldListRequestEntityMap.put("header", this.getGetSubscrNewsMouldListRequestEntityHeaderMap());
		getSubscrNewsMouldListRequestEntityMap.put("body", this.getGetSubscrNewsMouldListRequestEntityBodyMap());
		return getSubscrNewsMouldListRequestEntityMap;
	}

	/**
	 * @返回报文头Map报文格式
	 */
	public Map<String, Object> getGetSubscrNewsMouldListRequestEntityHeaderMap() {

		return super.getReqEntityMap();
	}

	/**
	 * @返回报文体Map报文格式
	 */
	public Map<String, Object> getGetSubscrNewsMouldListRequestEntityBodyMap() {

		Map<String, Object> getSubscrNewsMouldListRequestEntityBodyMap = new HashMap<String, Object>();
		if (super.isNotEmpty(this.nonceStr)) {
			// 随机字符串
			getSubscrNewsMouldListRequestEntityBodyMap.put("nonceStr", this.nonceStr);
		}
		if (super.isNotEmpty(this.orgNo)) {
			// 机构号
			getSubscrNewsMouldListRequestEntityBodyMap.put("orgNo", this.orgNo);
		}
		if (super.isNotEmpty(this.custMngNo)) {
			// 客户经理号
			getSubscrNewsMouldListRequestEntityBodyMap.put("custMngNo", this.custMngNo);
		}
		if (super.isNotEmpty(this.custTokenId)) {
			// 客户唯一标识
			getSubscrNewsMouldListRequestEntityBodyMap.put("custTokenId", this.custTokenId);
		}
		if (super.isNotEmpty(this.serviceType)) {
			// 业务类型 A001实时叫号 A002经理营销
			getSubscrNewsMouldListRequestEntityBodyMap.put("serviceType", this.serviceType);
		}
		if (super.isNotEmpty(this.newsMouldType)) {
			// 消息模板类型 0一次性订阅 1长期订阅
			getSubscrNewsMouldListRequestEntityBodyMap.put("newsMouldType", this.newsMouldType);
		}
		return getSubscrNewsMouldListRequestEntityBodyMap;
	}

	/**
	 * @Map报文
	 */
	public void setGetSubscrNewsMouldListRequestEntityMap(Map<String, Object> getSubscrNewsMouldListRequestEntityMap) {

        this.setGetSubscrNewsMouldListRequestEntityHeaderMap((Map<String, Object>) getSubscrNewsMouldListRequestEntityMap.get("header"));
        this.setGetSubscrNewsMouldListRequestEntityBodyMap((Map<String, Object>) getSubscrNewsMouldListRequestEntityMap.get("body"));
	}

	/**
	 * @报文头Map报文
	 */
	public void setGetSubscrNewsMouldListRequestEntityHeaderMap(Map<String, Object> getSubscrNewsMouldListRequestEntityHeaderMap) {

        super.setReqEntityMap(getSubscrNewsMouldListRequestEntityHeaderMap);
	}

	/**
	 * @报文体Map报文
	 */
	public void setGetSubscrNewsMouldListRequestEntityBodyMap(Map<String, Object> getSubscrNewsMouldListRequestEntityBodyMap) {

        String encryptContent = (String) getSubscrNewsMouldListRequestEntityBodyMap.get("encryptContent");
        String encryptContent0 = super.decryptSm2("04" + encryptContent);
        getSubscrNewsMouldListRequestEntityBodyMap.putAll(JsonUtil.jsonToMap(encryptContent0));
		// 随机字符串
		if (super.isNotEmpty(getSubscrNewsMouldListRequestEntityBodyMap.get("nonceStr"))) {
			this.nonceStr = objToString(getSubscrNewsMouldListRequestEntityBodyMap.get("nonceStr"));
		}

		// 机构号
		if (super.isNotEmpty(getSubscrNewsMouldListRequestEntityBodyMap.get("orgNo"))) {
			this.orgNo = objToString(getSubscrNewsMouldListRequestEntityBodyMap.get("orgNo"));
		}

		// 客户经理号
		if (super.isNotEmpty(getSubscrNewsMouldListRequestEntityBodyMap.get("custMngNo"))) {
			this.custMngNo = objToString(getSubscrNewsMouldListRequestEntityBodyMap.get("custMngNo"));
		}

		// 客户唯一标识
		if (super.isNotEmpty(getSubscrNewsMouldListRequestEntityBodyMap.get("custTokenId"))) {
			this.custTokenId = objToString(getSubscrNewsMouldListRequestEntityBodyMap.get("custTokenId"));
		}

		// 业务类型 A001实时叫号 A002经理营销
		if (super.isNotEmpty(getSubscrNewsMouldListRequestEntityBodyMap.get("serviceType"))) {
			this.serviceType = objToString(getSubscrNewsMouldListRequestEntityBodyMap.get("serviceType"));
		}

		// 消息模板类型 0一次性订阅 1长期订阅
		if (super.isNotEmpty(getSubscrNewsMouldListRequestEntityBodyMap.get("newsMouldType"))) {
			this.newsMouldType = objToString(getSubscrNewsMouldListRequestEntityBodyMap.get("newsMouldType"));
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
		if (this.isEmpty(this.orgNo)) {
			super.setMessage("该请求参数orgNo为空！");
			return false;
		}
		if (this.isEmpty(this.custMngNo)) {
			super.setMessage("该请求参数custMngNo为空！");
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
		if (this.isNotEmpty(this.orgNo) && this.orgNo.length() > 10) {
			super.setMessage("该请求参数orgNo:[" + this.orgNo + "]超过规定最大长度（10位）！");
			return false;
		}
		if (this.isNotEmpty(this.custMngNo) && this.custMngNo.length() > 32) {
			super.setMessage("该请求参数custMngNo:[" + this.custMngNo + "]超过规定最大长度（32位）！");
			return false;
		}
		if (this.isNotEmpty(this.serviceType) && this.serviceType.length() > 4) {
			super.setMessage("该请求参数serviceType:[" + this.serviceType + "]超过规定最大长度（4位）！");
			return false;
		}
		if (this.isNotEmpty(this.newsMouldType) && this.newsMouldType.length() > 1) {
			super.setMessage("该请求参数newsMouldType:[" + this.newsMouldType + "]超过规定最大长度（1位）！");
			return false;
		}
		return true;
	}

	public String toString() {
		StringBuilder sb = new StringBuilder();
		if(super.isNotEmpty(custMngNo)) {
			sb.append("&custMngNo=" + custMngNo);
		}
		if(super.isNotEmpty(custTokenId)) {
			sb.append("&custTokenId=" + custTokenId);
		}
		if(super.isNotEmpty(newsMouldType)) {
			sb.append("&newsMouldType=" + newsMouldType);
		}
		if(super.isNotEmpty(nonceStr)) {
			sb.append("&nonceStr=" + nonceStr);
		}
		if(super.isNotEmpty(orgNo)) {
			sb.append("&orgNo=" + orgNo);
		}
		if(super.isNotEmpty(serviceType)) {
			sb.append("&serviceType=" + serviceType);
		}
		String value = sb.toString();
		value = value.substring(1);
		return value;
	}

}
