package com.cn.lnrcc.mshop.entity.app.cust.applet;

import java.util.HashMap;
import java.util.Map;

import com.cn.lnrcc.mshop.entity.BaseReqEntity;
/** 解约客户经理扩展功能请求报文 */
public class DissCustMngExtendFuncRequestEntity extends BaseReqEntity {

	/** 随机字符串 */
	private String nonceStr = null;

	/** 商户号 */
	private String mchntNo = null;

	/** 客户唯一标识 */
	private String custTokenId = null;

	/** 业务标识 */
	private String serviceIdent = null;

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
	 * @return 业务标识
	 */
	public String getServiceIdent() {
		return this.serviceIdent;
	}

	/**
	 * @param 业务标识
	 */
	public void setServiceIdent(String serviceIdent) {
		this.serviceIdent = serviceIdent;
	}

	/**
	 * 实例化接口
	 * @param mpParam 接收到的Map格式报文
	 */
	public static DissCustMngExtendFuncRequestEntity getDissCustMngExtendFuncRequestEntity(String appKey, Map<String, Object> mpParam) {
		DissCustMngExtendFuncRequestEntity dissCustMngExtendFuncRequestEntity = new DissCustMngExtendFuncRequestEntity();
		dissCustMngExtendFuncRequestEntity.setAppKey(appKey);
		dissCustMngExtendFuncRequestEntity.setDissCustMngExtendFuncRequestEntityMap(mpParam);
		return dissCustMngExtendFuncRequestEntity;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getDissCustMngExtendFuncRequestEntityMap() {

		Map<String, Object> dissCustMngExtendFuncRequestEntityMap = new HashMap<String, Object>();
		dissCustMngExtendFuncRequestEntityMap.put("header", this.getDissCustMngExtendFuncRequestEntityHeaderMap());
		dissCustMngExtendFuncRequestEntityMap.put("body", this.getDissCustMngExtendFuncRequestEntityBodyMap());
		return dissCustMngExtendFuncRequestEntityMap;
	}

	/**
	 * @返回报文头Map报文格式
	 */
	public Map<String, Object> getDissCustMngExtendFuncRequestEntityHeaderMap() {

		return super.getReqEntityMap();
	}

	/**
	 * @返回报文体Map报文格式
	 */
	public Map<String, Object> getDissCustMngExtendFuncRequestEntityBodyMap() {

		Map<String, Object> dissCustMngExtendFuncRequestEntityBodyMap = new HashMap<String, Object>();
		if (super.isNotEmpty(this.nonceStr)) {
			// 随机字符串
			dissCustMngExtendFuncRequestEntityBodyMap.put("nonceStr", this.nonceStr);
		}
		if (super.isNotEmpty(this.mchntNo)) {
			// 商户号
			dissCustMngExtendFuncRequestEntityBodyMap.put("mchntNo", this.mchntNo);
		}
		if (super.isNotEmpty(this.custTokenId)) {
			// 客户唯一标识
			dissCustMngExtendFuncRequestEntityBodyMap.put("custTokenId", this.custTokenId);
		}
		if (super.isNotEmpty(this.serviceIdent)) {
			// 业务标识
			dissCustMngExtendFuncRequestEntityBodyMap.put("serviceIdent", this.serviceIdent);
		}
		return dissCustMngExtendFuncRequestEntityBodyMap;
	}

	/**
	 * @Map报文
	 */
	public void setDissCustMngExtendFuncRequestEntityMap(Map<String, Object> dissCustMngExtendFuncRequestEntityMap) {

        this.setDissCustMngExtendFuncRequestEntityHeaderMap((Map<String, Object>) dissCustMngExtendFuncRequestEntityMap.get("header"));
        this.setDissCustMngExtendFuncRequestEntityBodyMap((Map<String, Object>) dissCustMngExtendFuncRequestEntityMap.get("body"));
	}

	/**
	 * @报文头Map报文
	 */
	public void setDissCustMngExtendFuncRequestEntityHeaderMap(Map<String, Object> dissCustMngExtendFuncRequestEntityHeaderMap) {

        super.setReqEntityMap(dissCustMngExtendFuncRequestEntityHeaderMap);
	}

	/**
	 * @报文体Map报文
	 */
	public void setDissCustMngExtendFuncRequestEntityBodyMap(Map<String, Object> dissCustMngExtendFuncRequestEntityBodyMap) {

		// 随机字符串
		if (super.isNotEmpty(dissCustMngExtendFuncRequestEntityBodyMap.get("nonceStr"))) {
			this.nonceStr = objToString(dissCustMngExtendFuncRequestEntityBodyMap.get("nonceStr"));
		}

		// 商户号
		if (super.isNotEmpty(dissCustMngExtendFuncRequestEntityBodyMap.get("mchntNo"))) {
			this.mchntNo = objToString(dissCustMngExtendFuncRequestEntityBodyMap.get("mchntNo"));
		}

		// 客户唯一标识
		if (super.isNotEmpty(dissCustMngExtendFuncRequestEntityBodyMap.get("custTokenId"))) {
			this.custTokenId = objToString(dissCustMngExtendFuncRequestEntityBodyMap.get("custTokenId"));
		}

		// 业务标识
		if (super.isNotEmpty(dissCustMngExtendFuncRequestEntityBodyMap.get("serviceIdent"))) {
			this.serviceIdent = objToString(dissCustMngExtendFuncRequestEntityBodyMap.get("serviceIdent"));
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
		if (this.isEmpty(this.serviceIdent)) {
			super.setMessage("该请求参数serviceIdent为空！");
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
		if (this.isNotEmpty(this.serviceIdent) && this.serviceIdent.length() > 4) {
			super.setMessage("该请求参数serviceIdent:[" + this.serviceIdent + "]超过规定最大长度（4位）！");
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
		if(super.isNotEmpty(serviceIdent)) {
			sb.append("&serviceIdent=" + serviceIdent);
		}
		String value = sb.toString();
		value = value.substring(1);
		return value;
	}

}
