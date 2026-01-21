package com.cn.lnrcc.mshop.entity.app.cust.mng;

import java.util.HashMap;
import java.util.Map;

import com.cn.lnrcc.utils.json.JsonUtil;
import com.cn.lnrcc.mshop.entity.BaseReqEntity;
/** 查询客户实时排队信息请求报文 */
public class QueryCustRtimeLiveUpInfoRequestEntity extends BaseReqEntity {

	/** 随机字符串 */
	private String nonceStr = null;

	/** 机构号 */
	private String orgNo = null;

	/** 客户经理号 */
	private String custMngNo = null;

	/** 排队号 */
	private String liveUpNo = null;

	/** 队列号校验码 */
	private String queuenmCheckc = null;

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
	 * @return 排队号
	 */
	public String getLiveUpNo() {
		return this.liveUpNo;
	}

	/**
	 * @param 排队号
	 */
	public void setLiveUpNo(String liveUpNo) {
		this.liveUpNo = liveUpNo;
	}

	/**
	 * @return 队列号校验码
	 */
	public String getQueuenmCheckc() {
		return this.queuenmCheckc;
	}

	/**
	 * @param 队列号校验码
	 */
	public void setQueuenmCheckc(String queuenmCheckc) {
		this.queuenmCheckc = queuenmCheckc;
	}

	/**
	 * 实例化接口
	 * @param mpParam 接收到的Map格式报文
	 */
	public static QueryCustRtimeLiveUpInfoRequestEntity getQueryCustRtimeLiveUpInfoRequestEntity(String appKey, Map<String, Object> mpParam) {
		QueryCustRtimeLiveUpInfoRequestEntity queryCustRtimeLiveUpInfoRequestEntity = new QueryCustRtimeLiveUpInfoRequestEntity();
		queryCustRtimeLiveUpInfoRequestEntity.setAppKey(appKey);
		queryCustRtimeLiveUpInfoRequestEntity.setQueryCustRtimeLiveUpInfoRequestEntityMap(mpParam);
		return queryCustRtimeLiveUpInfoRequestEntity;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getQueryCustRtimeLiveUpInfoRequestEntityMap() {

		Map<String, Object> queryCustRtimeLiveUpInfoRequestEntityMap = new HashMap<String, Object>();
		queryCustRtimeLiveUpInfoRequestEntityMap.put("header", this.getQueryCustRtimeLiveUpInfoRequestEntityHeaderMap());
		queryCustRtimeLiveUpInfoRequestEntityMap.put("body", this.getQueryCustRtimeLiveUpInfoRequestEntityBodyMap());
		return queryCustRtimeLiveUpInfoRequestEntityMap;
	}

	/**
	 * @返回报文头Map报文格式
	 */
	public Map<String, Object> getQueryCustRtimeLiveUpInfoRequestEntityHeaderMap() {

		return super.getReqEntityMap();
	}

	/**
	 * @返回报文体Map报文格式
	 */
	public Map<String, Object> getQueryCustRtimeLiveUpInfoRequestEntityBodyMap() {

		Map<String, Object> queryCustRtimeLiveUpInfoRequestEntityBodyMap = new HashMap<String, Object>();
		if (super.isNotEmpty(this.nonceStr)) {
			// 随机字符串
			queryCustRtimeLiveUpInfoRequestEntityBodyMap.put("nonceStr", this.nonceStr);
		}
		if (super.isNotEmpty(this.orgNo)) {
			// 机构号
			queryCustRtimeLiveUpInfoRequestEntityBodyMap.put("orgNo", this.orgNo);
		}
		if (super.isNotEmpty(this.custMngNo)) {
			// 客户经理号
			queryCustRtimeLiveUpInfoRequestEntityBodyMap.put("custMngNo", this.custMngNo);
		}
		if (super.isNotEmpty(this.liveUpNo)) {
			// 排队号
			queryCustRtimeLiveUpInfoRequestEntityBodyMap.put("liveUpNo", this.liveUpNo);
		}
		if (super.isNotEmpty(this.queuenmCheckc)) {
			// 队列号校验码
			queryCustRtimeLiveUpInfoRequestEntityBodyMap.put("queuenmCheckc", this.queuenmCheckc);
		}
		return queryCustRtimeLiveUpInfoRequestEntityBodyMap;
	}

	/**
	 * @Map报文
	 */
	public void setQueryCustRtimeLiveUpInfoRequestEntityMap(Map<String, Object> queryCustRtimeLiveUpInfoRequestEntityMap) {

        this.setQueryCustRtimeLiveUpInfoRequestEntityHeaderMap((Map<String, Object>) queryCustRtimeLiveUpInfoRequestEntityMap.get("header"));
        this.setQueryCustRtimeLiveUpInfoRequestEntityBodyMap((Map<String, Object>) queryCustRtimeLiveUpInfoRequestEntityMap.get("body"));
	}

	/**
	 * @报文头Map报文
	 */
	public void setQueryCustRtimeLiveUpInfoRequestEntityHeaderMap(Map<String, Object> queryCustRtimeLiveUpInfoRequestEntityHeaderMap) {

        super.setReqEntityMap(queryCustRtimeLiveUpInfoRequestEntityHeaderMap);
	}

	/**
	 * @报文体Map报文
	 */
	public void setQueryCustRtimeLiveUpInfoRequestEntityBodyMap(Map<String, Object> queryCustRtimeLiveUpInfoRequestEntityBodyMap) {

        String encryptContent = (String) queryCustRtimeLiveUpInfoRequestEntityBodyMap.get("encryptContent");
        String encryptContent0 = super.decryptSm2("04" + encryptContent);
        queryCustRtimeLiveUpInfoRequestEntityBodyMap.putAll(JsonUtil.jsonToMap(encryptContent0));
		// 随机字符串
		if (super.isNotEmpty(queryCustRtimeLiveUpInfoRequestEntityBodyMap.get("nonceStr"))) {
			this.nonceStr = objToString(queryCustRtimeLiveUpInfoRequestEntityBodyMap.get("nonceStr"));
		}

		// 机构号
		if (super.isNotEmpty(queryCustRtimeLiveUpInfoRequestEntityBodyMap.get("orgNo"))) {
			this.orgNo = objToString(queryCustRtimeLiveUpInfoRequestEntityBodyMap.get("orgNo"));
		}

		// 客户经理号
		if (super.isNotEmpty(queryCustRtimeLiveUpInfoRequestEntityBodyMap.get("custMngNo"))) {
			this.custMngNo = objToString(queryCustRtimeLiveUpInfoRequestEntityBodyMap.get("custMngNo"));
		}

		// 排队号
		if (super.isNotEmpty(queryCustRtimeLiveUpInfoRequestEntityBodyMap.get("liveUpNo"))) {
			this.liveUpNo = objToString(queryCustRtimeLiveUpInfoRequestEntityBodyMap.get("liveUpNo"));
		}

		// 队列号校验码
		if (super.isNotEmpty(queryCustRtimeLiveUpInfoRequestEntityBodyMap.get("queuenmCheckc"))) {
			this.queuenmCheckc = objToString(queryCustRtimeLiveUpInfoRequestEntityBodyMap.get("queuenmCheckc"));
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
		if (this.isEmpty(this.liveUpNo)) {
			super.setMessage("该请求参数liveUpNo为空！");
			return false;
		}
		if (this.isEmpty(this.queuenmCheckc)) {
			super.setMessage("该请求参数queuenmCheckc为空！");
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
		if (this.isNotEmpty(this.liveUpNo) && this.liveUpNo.length() > 36) {
			super.setMessage("该请求参数liveUpNo:[" + this.liveUpNo + "]超过规定最大长度（36位）！");
			return false;
		}
		if (this.isNotEmpty(this.queuenmCheckc) && this.queuenmCheckc.length() > 10) {
			super.setMessage("该请求参数queuenmCheckc:[" + this.queuenmCheckc + "]超过规定最大长度（10位）！");
			return false;
		}
		return true;
	}

	public String toString() {
		StringBuilder sb = new StringBuilder();
		if(super.isNotEmpty(custMngNo)) {
			sb.append("&custMngNo=" + custMngNo);
		}
		if(super.isNotEmpty(liveUpNo)) {
			sb.append("&liveUpNo=" + liveUpNo);
		}
		if(super.isNotEmpty(nonceStr)) {
			sb.append("&nonceStr=" + nonceStr);
		}
		if(super.isNotEmpty(orgNo)) {
			sb.append("&orgNo=" + orgNo);
		}
		if(super.isNotEmpty(queuenmCheckc)) {
			sb.append("&queuenmCheckc=" + queuenmCheckc);
		}
		String value = sb.toString();
		value = value.substring(1);
		return value;
	}

}
