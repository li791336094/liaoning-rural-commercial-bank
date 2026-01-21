package com.cn.lnrcc.mshop.entity.app.cust.mng;

import java.util.HashMap;
import java.util.Map;

import com.cn.lnrcc.utils.json.JsonUtil;
import com.cn.lnrcc.mshop.entity.BaseReqEntity;
/** 客户经理退出登录请求报文 */
public class CustMngQuitLoginRequestEntity extends BaseReqEntity {

	/** 随机字符串 */
	private String nonceStr = null;

	/** 机构号 */
	private String orgNo = null;

	/** 客户经理号 */
	private String custMngNo = null;

	/** 客户唯一标识 */
	private String custTokenId = null;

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
	 * 实例化接口
	 * @param mpParam 接收到的Map格式报文
	 */
	public static CustMngQuitLoginRequestEntity getCustMngQuitLoginRequestEntity(String appKey, Map<String, Object> mpParam) {
		CustMngQuitLoginRequestEntity custMngQuitLoginRequestEntity = new CustMngQuitLoginRequestEntity();
		custMngQuitLoginRequestEntity.setAppKey(appKey);
		custMngQuitLoginRequestEntity.setCustMngQuitLoginRequestEntityMap(mpParam);
		return custMngQuitLoginRequestEntity;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getCustMngQuitLoginRequestEntityMap() {

		Map<String, Object> custMngQuitLoginRequestEntityMap = new HashMap<String, Object>();
		custMngQuitLoginRequestEntityMap.put("header", this.getCustMngQuitLoginRequestEntityHeaderMap());
		custMngQuitLoginRequestEntityMap.put("body", this.getCustMngQuitLoginRequestEntityBodyMap());
		return custMngQuitLoginRequestEntityMap;
	}

	/**
	 * @返回报文头Map报文格式
	 */
	public Map<String, Object> getCustMngQuitLoginRequestEntityHeaderMap() {

		return super.getReqEntityMap();
	}

	/**
	 * @返回报文体Map报文格式
	 */
	public Map<String, Object> getCustMngQuitLoginRequestEntityBodyMap() {

		Map<String, Object> custMngQuitLoginRequestEntityBodyMap = new HashMap<String, Object>();
		if (super.isNotEmpty(this.nonceStr)) {
			// 随机字符串
			custMngQuitLoginRequestEntityBodyMap.put("nonceStr", this.nonceStr);
		}
		if (super.isNotEmpty(this.orgNo)) {
			// 机构号
			custMngQuitLoginRequestEntityBodyMap.put("orgNo", this.orgNo);
		}
		if (super.isNotEmpty(this.custMngNo)) {
			// 客户经理号
			custMngQuitLoginRequestEntityBodyMap.put("custMngNo", this.custMngNo);
		}
		if (super.isNotEmpty(this.custTokenId)) {
			// 客户唯一标识
			custMngQuitLoginRequestEntityBodyMap.put("custTokenId", this.custTokenId);
		}
		return custMngQuitLoginRequestEntityBodyMap;
	}

	/**
	 * @Map报文
	 */
	public void setCustMngQuitLoginRequestEntityMap(Map<String, Object> custMngQuitLoginRequestEntityMap) {

        this.setCustMngQuitLoginRequestEntityHeaderMap((Map<String, Object>) custMngQuitLoginRequestEntityMap.get("header"));
        this.setCustMngQuitLoginRequestEntityBodyMap((Map<String, Object>) custMngQuitLoginRequestEntityMap.get("body"));
	}

	/**
	 * @报文头Map报文
	 */
	public void setCustMngQuitLoginRequestEntityHeaderMap(Map<String, Object> custMngQuitLoginRequestEntityHeaderMap) {

        super.setReqEntityMap(custMngQuitLoginRequestEntityHeaderMap);
	}

	/**
	 * @报文体Map报文
	 */
	public void setCustMngQuitLoginRequestEntityBodyMap(Map<String, Object> custMngQuitLoginRequestEntityBodyMap) {

        String encryptContent = (String) custMngQuitLoginRequestEntityBodyMap.get("encryptContent");
        String encryptContent0 = super.decryptSm2("04" + encryptContent);
        custMngQuitLoginRequestEntityBodyMap.putAll(JsonUtil.jsonToMap(encryptContent0));
		// 随机字符串
		if (super.isNotEmpty(custMngQuitLoginRequestEntityBodyMap.get("nonceStr"))) {
			this.nonceStr = objToString(custMngQuitLoginRequestEntityBodyMap.get("nonceStr"));
		}

		// 机构号
		if (super.isNotEmpty(custMngQuitLoginRequestEntityBodyMap.get("orgNo"))) {
			this.orgNo = objToString(custMngQuitLoginRequestEntityBodyMap.get("orgNo"));
		}

		// 客户经理号
		if (super.isNotEmpty(custMngQuitLoginRequestEntityBodyMap.get("custMngNo"))) {
			this.custMngNo = objToString(custMngQuitLoginRequestEntityBodyMap.get("custMngNo"));
		}

		// 客户唯一标识
		if (super.isNotEmpty(custMngQuitLoginRequestEntityBodyMap.get("custTokenId"))) {
			this.custTokenId = objToString(custMngQuitLoginRequestEntityBodyMap.get("custTokenId"));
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
