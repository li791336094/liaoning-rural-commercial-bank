package com.cn.lnrcc.mshop.entity.app.cust.mng;

import java.util.HashMap;
import java.util.Map;

import com.cn.lnrcc.utils.json.JsonUtil;
import com.cn.lnrcc.mshop.entity.BaseReqEntity;
/** 获取订阅消息模板详情请求报文 */
public class GetSubscrNewsMouldDetailsRequestEntity extends BaseReqEntity {

	/** 随机字符串 */
	private String nonceStr = null;

	/** 机构号 */
	private String orgNo = null;

	/** 客户经理号 */
	private String custMngNo = null;

	/** 客户唯一标识 */
	private String custTokenId = null;

	/** 消息模板ID */
	private String newsMouldId = null;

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
	 * @return 消息模板ID
	 */
	public String getNewsMouldId() {
		return this.newsMouldId;
	}

	/**
	 * @param 消息模板ID
	 */
	public void setNewsMouldId(String newsMouldId) {
		this.newsMouldId = newsMouldId;
	}

	/**
	 * 实例化接口
	 * @param mpParam 接收到的Map格式报文
	 */
	public static GetSubscrNewsMouldDetailsRequestEntity getGetSubscrNewsMouldDetailsRequestEntity(String appKey, Map<String, Object> mpParam) {
		GetSubscrNewsMouldDetailsRequestEntity getSubscrNewsMouldDetailsRequestEntity = new GetSubscrNewsMouldDetailsRequestEntity();
		getSubscrNewsMouldDetailsRequestEntity.setAppKey(appKey);
		getSubscrNewsMouldDetailsRequestEntity.setGetSubscrNewsMouldDetailsRequestEntityMap(mpParam);
		return getSubscrNewsMouldDetailsRequestEntity;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getGetSubscrNewsMouldDetailsRequestEntityMap() {

		Map<String, Object> getSubscrNewsMouldDetailsRequestEntityMap = new HashMap<String, Object>();
		getSubscrNewsMouldDetailsRequestEntityMap.put("header", this.getGetSubscrNewsMouldDetailsRequestEntityHeaderMap());
		getSubscrNewsMouldDetailsRequestEntityMap.put("body", this.getGetSubscrNewsMouldDetailsRequestEntityBodyMap());
		return getSubscrNewsMouldDetailsRequestEntityMap;
	}

	/**
	 * @返回报文头Map报文格式
	 */
	public Map<String, Object> getGetSubscrNewsMouldDetailsRequestEntityHeaderMap() {

		return super.getReqEntityMap();
	}

	/**
	 * @返回报文体Map报文格式
	 */
	public Map<String, Object> getGetSubscrNewsMouldDetailsRequestEntityBodyMap() {

		Map<String, Object> getSubscrNewsMouldDetailsRequestEntityBodyMap = new HashMap<String, Object>();
		if (super.isNotEmpty(this.nonceStr)) {
			// 随机字符串
			getSubscrNewsMouldDetailsRequestEntityBodyMap.put("nonceStr", this.nonceStr);
		}
		if (super.isNotEmpty(this.orgNo)) {
			// 机构号
			getSubscrNewsMouldDetailsRequestEntityBodyMap.put("orgNo", this.orgNo);
		}
		if (super.isNotEmpty(this.custMngNo)) {
			// 客户经理号
			getSubscrNewsMouldDetailsRequestEntityBodyMap.put("custMngNo", this.custMngNo);
		}
		if (super.isNotEmpty(this.custTokenId)) {
			// 客户唯一标识
			getSubscrNewsMouldDetailsRequestEntityBodyMap.put("custTokenId", this.custTokenId);
		}
		if (super.isNotEmpty(this.newsMouldId)) {
			// 消息模板ID
			getSubscrNewsMouldDetailsRequestEntityBodyMap.put("newsMouldId", this.newsMouldId);
		}
		return getSubscrNewsMouldDetailsRequestEntityBodyMap;
	}

	/**
	 * @Map报文
	 */
	public void setGetSubscrNewsMouldDetailsRequestEntityMap(Map<String, Object> getSubscrNewsMouldDetailsRequestEntityMap) {

        this.setGetSubscrNewsMouldDetailsRequestEntityHeaderMap((Map<String, Object>) getSubscrNewsMouldDetailsRequestEntityMap.get("header"));
        this.setGetSubscrNewsMouldDetailsRequestEntityBodyMap((Map<String, Object>) getSubscrNewsMouldDetailsRequestEntityMap.get("body"));
	}

	/**
	 * @报文头Map报文
	 */
	public void setGetSubscrNewsMouldDetailsRequestEntityHeaderMap(Map<String, Object> getSubscrNewsMouldDetailsRequestEntityHeaderMap) {

        super.setReqEntityMap(getSubscrNewsMouldDetailsRequestEntityHeaderMap);
	}

	/**
	 * @报文体Map报文
	 */
	public void setGetSubscrNewsMouldDetailsRequestEntityBodyMap(Map<String, Object> getSubscrNewsMouldDetailsRequestEntityBodyMap) {

        String encryptContent = (String) getSubscrNewsMouldDetailsRequestEntityBodyMap.get("encryptContent");
        String encryptContent0 = super.decryptSm2("04" + encryptContent);
        getSubscrNewsMouldDetailsRequestEntityBodyMap.putAll(JsonUtil.jsonToMap(encryptContent0));
		// 随机字符串
		if (super.isNotEmpty(getSubscrNewsMouldDetailsRequestEntityBodyMap.get("nonceStr"))) {
			this.nonceStr = objToString(getSubscrNewsMouldDetailsRequestEntityBodyMap.get("nonceStr"));
		}

		// 机构号
		if (super.isNotEmpty(getSubscrNewsMouldDetailsRequestEntityBodyMap.get("orgNo"))) {
			this.orgNo = objToString(getSubscrNewsMouldDetailsRequestEntityBodyMap.get("orgNo"));
		}

		// 客户经理号
		if (super.isNotEmpty(getSubscrNewsMouldDetailsRequestEntityBodyMap.get("custMngNo"))) {
			this.custMngNo = objToString(getSubscrNewsMouldDetailsRequestEntityBodyMap.get("custMngNo"));
		}

		// 客户唯一标识
		if (super.isNotEmpty(getSubscrNewsMouldDetailsRequestEntityBodyMap.get("custTokenId"))) {
			this.custTokenId = objToString(getSubscrNewsMouldDetailsRequestEntityBodyMap.get("custTokenId"));
		}

		// 消息模板ID
		if (super.isNotEmpty(getSubscrNewsMouldDetailsRequestEntityBodyMap.get("newsMouldId"))) {
			this.newsMouldId = objToString(getSubscrNewsMouldDetailsRequestEntityBodyMap.get("newsMouldId"));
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
		if (this.isEmpty(this.newsMouldId)) {
			super.setMessage("该请求参数newsMouldId为空！");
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
		if (this.isNotEmpty(this.newsMouldId) && this.newsMouldId.length() > 4) {
			super.setMessage("该请求参数newsMouldId:[" + this.newsMouldId + "]超过规定最大长度（4位）！");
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
		if(super.isNotEmpty(newsMouldId)) {
			sb.append("&newsMouldId=" + newsMouldId);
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
