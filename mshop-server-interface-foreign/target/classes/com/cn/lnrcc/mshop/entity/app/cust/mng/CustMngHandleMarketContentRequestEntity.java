package com.cn.lnrcc.mshop.entity.app.cust.mng;

import java.util.HashMap;
import java.util.Map;

import com.cn.lnrcc.utils.json.JsonUtil;
import com.cn.lnrcc.mshop.entity.BaseReqEntity;
/** 客户经理办理营销内容请求报文 */
public class CustMngHandleMarketContentRequestEntity extends BaseReqEntity {

	/** 随机字符串 */
	private String nonceStr = null;

	/** 机构号 */
	private String orgNo = null;

	/** 客户经理号 */
	private String custMngNo = null;

	/** 客户唯一标识 */
	private String custTokenId = null;

	/** 营销ID */
	private String marketId = null;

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
	 * @return 营销ID
	 */
	public String getMarketId() {
		return this.marketId;
	}

	/**
	 * @param 营销ID
	 */
	public void setMarketId(String marketId) {
		this.marketId = marketId;
	}

	/**
	 * 实例化接口
	 * @param mpParam 接收到的Map格式报文
	 */
	public static CustMngHandleMarketContentRequestEntity getCustMngHandleMarketContentRequestEntity(String appKey, Map<String, Object> mpParam) {
		CustMngHandleMarketContentRequestEntity custMngHandleMarketContentRequestEntity = new CustMngHandleMarketContentRequestEntity();
		custMngHandleMarketContentRequestEntity.setAppKey(appKey);
		custMngHandleMarketContentRequestEntity.setCustMngHandleMarketContentRequestEntityMap(mpParam);
		return custMngHandleMarketContentRequestEntity;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getCustMngHandleMarketContentRequestEntityMap() {

		Map<String, Object> custMngHandleMarketContentRequestEntityMap = new HashMap<String, Object>();
		custMngHandleMarketContentRequestEntityMap.put("header", this.getCustMngHandleMarketContentRequestEntityHeaderMap());
		custMngHandleMarketContentRequestEntityMap.put("body", this.getCustMngHandleMarketContentRequestEntityBodyMap());
		return custMngHandleMarketContentRequestEntityMap;
	}

	/**
	 * @返回报文头Map报文格式
	 */
	public Map<String, Object> getCustMngHandleMarketContentRequestEntityHeaderMap() {

		return super.getReqEntityMap();
	}

	/**
	 * @返回报文体Map报文格式
	 */
	public Map<String, Object> getCustMngHandleMarketContentRequestEntityBodyMap() {

		Map<String, Object> custMngHandleMarketContentRequestEntityBodyMap = new HashMap<String, Object>();
		if (super.isNotEmpty(this.nonceStr)) {
			// 随机字符串
			custMngHandleMarketContentRequestEntityBodyMap.put("nonceStr", this.nonceStr);
		}
		if (super.isNotEmpty(this.orgNo)) {
			// 机构号
			custMngHandleMarketContentRequestEntityBodyMap.put("orgNo", this.orgNo);
		}
		if (super.isNotEmpty(this.custMngNo)) {
			// 客户经理号
			custMngHandleMarketContentRequestEntityBodyMap.put("custMngNo", this.custMngNo);
		}
		if (super.isNotEmpty(this.custTokenId)) {
			// 客户唯一标识
			custMngHandleMarketContentRequestEntityBodyMap.put("custTokenId", this.custTokenId);
		}
		if (super.isNotEmpty(this.marketId)) {
			// 营销ID
			custMngHandleMarketContentRequestEntityBodyMap.put("marketId", this.marketId);
		}
		return custMngHandleMarketContentRequestEntityBodyMap;
	}

	/**
	 * @Map报文
	 */
	public void setCustMngHandleMarketContentRequestEntityMap(Map<String, Object> custMngHandleMarketContentRequestEntityMap) {

        this.setCustMngHandleMarketContentRequestEntityHeaderMap((Map<String, Object>) custMngHandleMarketContentRequestEntityMap.get("header"));
        this.setCustMngHandleMarketContentRequestEntityBodyMap((Map<String, Object>) custMngHandleMarketContentRequestEntityMap.get("body"));
	}

	/**
	 * @报文头Map报文
	 */
	public void setCustMngHandleMarketContentRequestEntityHeaderMap(Map<String, Object> custMngHandleMarketContentRequestEntityHeaderMap) {

        super.setReqEntityMap(custMngHandleMarketContentRequestEntityHeaderMap);
	}

	/**
	 * @报文体Map报文
	 */
	public void setCustMngHandleMarketContentRequestEntityBodyMap(Map<String, Object> custMngHandleMarketContentRequestEntityBodyMap) {

        String encryptContent = (String) custMngHandleMarketContentRequestEntityBodyMap.get("encryptContent");
        String encryptContent0 = super.decryptSm2("04" + encryptContent);
        custMngHandleMarketContentRequestEntityBodyMap.putAll(JsonUtil.jsonToMap(encryptContent0));
		// 随机字符串
		if (super.isNotEmpty(custMngHandleMarketContentRequestEntityBodyMap.get("nonceStr"))) {
			this.nonceStr = objToString(custMngHandleMarketContentRequestEntityBodyMap.get("nonceStr"));
		}

		// 机构号
		if (super.isNotEmpty(custMngHandleMarketContentRequestEntityBodyMap.get("orgNo"))) {
			this.orgNo = objToString(custMngHandleMarketContentRequestEntityBodyMap.get("orgNo"));
		}

		// 客户经理号
		if (super.isNotEmpty(custMngHandleMarketContentRequestEntityBodyMap.get("custMngNo"))) {
			this.custMngNo = objToString(custMngHandleMarketContentRequestEntityBodyMap.get("custMngNo"));
		}

		// 客户唯一标识
		if (super.isNotEmpty(custMngHandleMarketContentRequestEntityBodyMap.get("custTokenId"))) {
			this.custTokenId = objToString(custMngHandleMarketContentRequestEntityBodyMap.get("custTokenId"));
		}

		// 营销ID
		if (super.isNotEmpty(custMngHandleMarketContentRequestEntityBodyMap.get("marketId"))) {
			this.marketId = objToString(custMngHandleMarketContentRequestEntityBodyMap.get("marketId"));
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
		if (this.isEmpty(this.marketId)) {
			super.setMessage("该请求参数marketId为空！");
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
		if (this.isNotEmpty(this.marketId) && this.marketId.length() > 40) {
			super.setMessage("该请求参数marketId:[" + this.marketId + "]超过规定最大长度（40位）！");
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
		if(super.isNotEmpty(marketId)) {
			sb.append("&marketId=" + marketId);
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
