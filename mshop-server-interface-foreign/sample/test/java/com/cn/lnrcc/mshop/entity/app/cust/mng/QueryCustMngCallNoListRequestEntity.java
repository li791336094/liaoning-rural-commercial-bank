package com.cn.lnrcc.mshop.entity.app.cust.mng;

import java.util.HashMap;
import java.util.Map;

import com.cn.lnrcc.utils.json.JsonUtil;
import com.cn.lnrcc.mshop.entity.BaseReqEntity;
/** 查询客户经理代叫号列表请求报文 */
public class QueryCustMngCallNoListRequestEntity extends BaseReqEntity {

	/** 随机字符串 */
	private String nonceStr = null;

	/** 机构号 */
	private String orgNo = null;

	/** 客户经理号 */
	private String custMngNo = null;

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
	 * 实例化接口
	 * @param mpParam 接收到的Map格式报文
	 */
	public static QueryCustMngCallNoListRequestEntity getQueryCustMngCallNoListRequestEntity(String appKey, Map<String, Object> mpParam) {
		QueryCustMngCallNoListRequestEntity queryCustMngCallNoListRequestEntity = new QueryCustMngCallNoListRequestEntity();
		queryCustMngCallNoListRequestEntity.setAppKey(appKey);
		queryCustMngCallNoListRequestEntity.setQueryCustMngCallNoListRequestEntityMap(mpParam);
		return queryCustMngCallNoListRequestEntity;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getQueryCustMngCallNoListRequestEntityMap() {

		Map<String, Object> queryCustMngCallNoListRequestEntityMap = new HashMap<String, Object>();
		queryCustMngCallNoListRequestEntityMap.put("header", this.getQueryCustMngCallNoListRequestEntityHeaderMap());
		queryCustMngCallNoListRequestEntityMap.put("body", this.getQueryCustMngCallNoListRequestEntityBodyMap());
		return queryCustMngCallNoListRequestEntityMap;
	}

	/**
	 * @返回报文头Map报文格式
	 */
	public Map<String, Object> getQueryCustMngCallNoListRequestEntityHeaderMap() {

		return super.getReqEntityMap();
	}

	/**
	 * @返回报文体Map报文格式
	 */
	public Map<String, Object> getQueryCustMngCallNoListRequestEntityBodyMap() {

		Map<String, Object> queryCustMngCallNoListRequestEntityBodyMap = new HashMap<String, Object>();
		if (super.isNotEmpty(this.nonceStr)) {
			// 随机字符串
			queryCustMngCallNoListRequestEntityBodyMap.put("nonceStr", this.nonceStr);
		}
		if (super.isNotEmpty(this.orgNo)) {
			// 机构号
			queryCustMngCallNoListRequestEntityBodyMap.put("orgNo", this.orgNo);
		}
		if (super.isNotEmpty(this.custMngNo)) {
			// 客户经理号
			queryCustMngCallNoListRequestEntityBodyMap.put("custMngNo", this.custMngNo);
		}
		return queryCustMngCallNoListRequestEntityBodyMap;
	}

	/**
	 * @Map报文
	 */
	public void setQueryCustMngCallNoListRequestEntityMap(Map<String, Object> queryCustMngCallNoListRequestEntityMap) {

        this.setQueryCustMngCallNoListRequestEntityHeaderMap((Map<String, Object>) queryCustMngCallNoListRequestEntityMap.get("header"));
        this.setQueryCustMngCallNoListRequestEntityBodyMap((Map<String, Object>) queryCustMngCallNoListRequestEntityMap.get("body"));
	}

	/**
	 * @报文头Map报文
	 */
	public void setQueryCustMngCallNoListRequestEntityHeaderMap(Map<String, Object> queryCustMngCallNoListRequestEntityHeaderMap) {

        super.setReqEntityMap(queryCustMngCallNoListRequestEntityHeaderMap);
	}

	/**
	 * @报文体Map报文
	 */
	public void setQueryCustMngCallNoListRequestEntityBodyMap(Map<String, Object> queryCustMngCallNoListRequestEntityBodyMap) {

        String encryptContent = (String) queryCustMngCallNoListRequestEntityBodyMap.get("encryptContent");
        String encryptContent0 = super.decryptSm2("04" + encryptContent);
        queryCustMngCallNoListRequestEntityBodyMap.putAll(JsonUtil.jsonToMap(encryptContent0));
		// 随机字符串
		if (super.isNotEmpty(queryCustMngCallNoListRequestEntityBodyMap.get("nonceStr"))) {
			this.nonceStr = objToString(queryCustMngCallNoListRequestEntityBodyMap.get("nonceStr"));
		}

		// 机构号
		if (super.isNotEmpty(queryCustMngCallNoListRequestEntityBodyMap.get("orgNo"))) {
			this.orgNo = objToString(queryCustMngCallNoListRequestEntityBodyMap.get("orgNo"));
		}

		// 客户经理号
		if (super.isNotEmpty(queryCustMngCallNoListRequestEntityBodyMap.get("custMngNo"))) {
			this.custMngNo = objToString(queryCustMngCallNoListRequestEntityBodyMap.get("custMngNo"));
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
		return true;
	}

	public String toString() {
		StringBuilder sb = new StringBuilder();
		if(super.isNotEmpty(custMngNo)) {
			sb.append("&custMngNo=" + custMngNo);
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
