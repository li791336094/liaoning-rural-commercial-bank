package com.cn.lnrcc.mshop.entity.app.cust.mng;

import java.util.HashMap;
import java.util.Map;

import com.cn.lnrcc.utils.json.JsonUtil;
import com.cn.lnrcc.mshop.entity.BaseReqEntity;
/** 获取客户经理机构信息请求报文 */
public class GetCustMngOrgInfoRequestEntity extends BaseReqEntity {

	/** 随机字符串 */
	private String nonceStr = null;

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
	public static GetCustMngOrgInfoRequestEntity getGetCustMngOrgInfoRequestEntity(String appKey, Map<String, Object> mpParam) {
		GetCustMngOrgInfoRequestEntity getCustMngOrgInfoRequestEntity = new GetCustMngOrgInfoRequestEntity();
		getCustMngOrgInfoRequestEntity.setAppKey(appKey);
		getCustMngOrgInfoRequestEntity.setGetCustMngOrgInfoRequestEntityMap(mpParam);
		return getCustMngOrgInfoRequestEntity;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getGetCustMngOrgInfoRequestEntityMap() {

		Map<String, Object> getCustMngOrgInfoRequestEntityMap = new HashMap<String, Object>();
		getCustMngOrgInfoRequestEntityMap.put("header", this.getGetCustMngOrgInfoRequestEntityHeaderMap());
		getCustMngOrgInfoRequestEntityMap.put("body", this.getGetCustMngOrgInfoRequestEntityBodyMap());
		return getCustMngOrgInfoRequestEntityMap;
	}

	/**
	 * @返回报文头Map报文格式
	 */
	public Map<String, Object> getGetCustMngOrgInfoRequestEntityHeaderMap() {

		return super.getReqEntityMap();
	}

	/**
	 * @返回报文体Map报文格式
	 */
	public Map<String, Object> getGetCustMngOrgInfoRequestEntityBodyMap() {

		Map<String, Object> getCustMngOrgInfoRequestEntityBodyMap = new HashMap<String, Object>();
		if (super.isNotEmpty(this.nonceStr)) {
			// 随机字符串
			getCustMngOrgInfoRequestEntityBodyMap.put("nonceStr", this.nonceStr);
		}
		if (super.isNotEmpty(this.custMngNo)) {
			// 客户经理号
			getCustMngOrgInfoRequestEntityBodyMap.put("custMngNo", this.custMngNo);
		}
		return getCustMngOrgInfoRequestEntityBodyMap;
	}

	/**
	 * @Map报文
	 */
	public void setGetCustMngOrgInfoRequestEntityMap(Map<String, Object> getCustMngOrgInfoRequestEntityMap) {

        this.setGetCustMngOrgInfoRequestEntityHeaderMap((Map<String, Object>) getCustMngOrgInfoRequestEntityMap.get("header"));
        this.setGetCustMngOrgInfoRequestEntityBodyMap((Map<String, Object>) getCustMngOrgInfoRequestEntityMap.get("body"));
	}

	/**
	 * @报文头Map报文
	 */
	public void setGetCustMngOrgInfoRequestEntityHeaderMap(Map<String, Object> getCustMngOrgInfoRequestEntityHeaderMap) {

        super.setReqEntityMap(getCustMngOrgInfoRequestEntityHeaderMap);
	}

	/**
	 * @报文体Map报文
	 */
	public void setGetCustMngOrgInfoRequestEntityBodyMap(Map<String, Object> getCustMngOrgInfoRequestEntityBodyMap) {

        String encryptContent = (String) getCustMngOrgInfoRequestEntityBodyMap.get("encryptContent");
        String encryptContent0 = super.decryptSm2("04" + encryptContent);
        getCustMngOrgInfoRequestEntityBodyMap.putAll(JsonUtil.jsonToMap(encryptContent0));
		// 随机字符串
		if (super.isNotEmpty(getCustMngOrgInfoRequestEntityBodyMap.get("nonceStr"))) {
			this.nonceStr = objToString(getCustMngOrgInfoRequestEntityBodyMap.get("nonceStr"));
		}

		// 客户经理号
		if (super.isNotEmpty(getCustMngOrgInfoRequestEntityBodyMap.get("custMngNo"))) {
			this.custMngNo = objToString(getCustMngOrgInfoRequestEntityBodyMap.get("custMngNo"));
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
		if (this.isEmpty(this.custMngNo)) {
			super.setMessage("该请求参数custMngNo为空！");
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
		String value = sb.toString();
		value = value.substring(1);
		return value;
	}

}
