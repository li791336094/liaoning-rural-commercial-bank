package com.cn.lnrcc.mshop.entity.app.cust.mng;

import java.util.HashMap;
import java.util.Map;

import com.cn.lnrcc.utils.json.JsonUtil;
import com.cn.lnrcc.mshop.entity.BaseReqEntity;
/** 获取客户OPENID请求报文 */
public class GetCustOpenIdRequestEntity extends BaseReqEntity {

	/** 随机字符串 */
	private String nonceStr = null;

	/** 客户权限码 */
	private String jsCode = null;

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
	 * @return 客户权限码
	 */
	public String getJsCode() {
		return this.jsCode;
	}

	/**
	 * @param 客户权限码
	 */
	public void setJsCode(String jsCode) {
		this.jsCode = jsCode;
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
	public static GetCustOpenIdRequestEntity getGetCustOpenIdRequestEntity(String appKey, Map<String, Object> mpParam) {
		GetCustOpenIdRequestEntity getCustOpenIdRequestEntity = new GetCustOpenIdRequestEntity();
		getCustOpenIdRequestEntity.setAppKey(appKey);
		getCustOpenIdRequestEntity.setGetCustOpenIdRequestEntityMap(mpParam);
		return getCustOpenIdRequestEntity;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getGetCustOpenIdRequestEntityMap() {

		Map<String, Object> getCustOpenIdRequestEntityMap = new HashMap<String, Object>();
		getCustOpenIdRequestEntityMap.put("header", this.getGetCustOpenIdRequestEntityHeaderMap());
		getCustOpenIdRequestEntityMap.put("body", this.getGetCustOpenIdRequestEntityBodyMap());
		return getCustOpenIdRequestEntityMap;
	}

	/**
	 * @返回报文头Map报文格式
	 */
	public Map<String, Object> getGetCustOpenIdRequestEntityHeaderMap() {

		return super.getReqEntityMap();
	}

	/**
	 * @返回报文体Map报文格式
	 */
	public Map<String, Object> getGetCustOpenIdRequestEntityBodyMap() {

		Map<String, Object> getCustOpenIdRequestEntityBodyMap = new HashMap<String, Object>();
		if (super.isNotEmpty(this.nonceStr)) {
			// 随机字符串
			getCustOpenIdRequestEntityBodyMap.put("nonceStr", this.nonceStr);
		}
		if (super.isNotEmpty(this.jsCode)) {
			// 客户权限码
			getCustOpenIdRequestEntityBodyMap.put("jsCode", this.jsCode);
		}
		if (super.isNotEmpty(this.orgNo)) {
			// 机构号
			getCustOpenIdRequestEntityBodyMap.put("orgNo", this.orgNo);
		}
		if (super.isNotEmpty(this.custMngNo)) {
			// 客户经理号
			getCustOpenIdRequestEntityBodyMap.put("custMngNo", this.custMngNo);
		}
		return getCustOpenIdRequestEntityBodyMap;
	}

	/**
	 * @Map报文
	 */
	public void setGetCustOpenIdRequestEntityMap(Map<String, Object> getCustOpenIdRequestEntityMap) {

        this.setGetCustOpenIdRequestEntityHeaderMap((Map<String, Object>) getCustOpenIdRequestEntityMap.get("header"));
        this.setGetCustOpenIdRequestEntityBodyMap((Map<String, Object>) getCustOpenIdRequestEntityMap.get("body"));
	}

	/**
	 * @报文头Map报文
	 */
	public void setGetCustOpenIdRequestEntityHeaderMap(Map<String, Object> getCustOpenIdRequestEntityHeaderMap) {

        super.setReqEntityMap(getCustOpenIdRequestEntityHeaderMap);
	}

	/**
	 * @报文体Map报文
	 */
	public void setGetCustOpenIdRequestEntityBodyMap(Map<String, Object> getCustOpenIdRequestEntityBodyMap) {

        String encryptContent = (String) getCustOpenIdRequestEntityBodyMap.get("encryptContent");
        String encryptContent0 = super.decryptSm2("04" + encryptContent);
        getCustOpenIdRequestEntityBodyMap.putAll(JsonUtil.jsonToMap(encryptContent0));
		// 随机字符串
		if (super.isNotEmpty(getCustOpenIdRequestEntityBodyMap.get("nonceStr"))) {
			this.nonceStr = objToString(getCustOpenIdRequestEntityBodyMap.get("nonceStr"));
		}

		// 客户权限码
		if (super.isNotEmpty(getCustOpenIdRequestEntityBodyMap.get("jsCode"))) {
			this.jsCode = objToString(getCustOpenIdRequestEntityBodyMap.get("jsCode"));
		}

		// 机构号
		if (super.isNotEmpty(getCustOpenIdRequestEntityBodyMap.get("orgNo"))) {
			this.orgNo = objToString(getCustOpenIdRequestEntityBodyMap.get("orgNo"));
		}

		// 客户经理号
		if (super.isNotEmpty(getCustOpenIdRequestEntityBodyMap.get("custMngNo"))) {
			this.custMngNo = objToString(getCustOpenIdRequestEntityBodyMap.get("custMngNo"));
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
		if (this.isEmpty(this.jsCode)) {
			super.setMessage("该请求参数jsCode为空！");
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
		if(super.isNotEmpty(jsCode)) {
			sb.append("&jsCode=" + jsCode);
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
