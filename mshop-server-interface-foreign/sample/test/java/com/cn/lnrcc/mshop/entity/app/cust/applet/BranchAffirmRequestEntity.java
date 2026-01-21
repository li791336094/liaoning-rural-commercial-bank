package com.cn.lnrcc.mshop.entity.app.cust.applet;

import java.util.HashMap;
import java.util.Map;

import com.cn.lnrcc.mshop.entity.BaseReqEntity;
/** 营业网点选择数据确认请求报文 */
public class BranchAffirmRequestEntity extends BaseReqEntity {

	/** 随机字符串 */
	private String nonceStr = null;

	/** 商户号 */
	private String mchntNo = null;

	/** 客户唯一标识 */
	private String custTokenId = null;

	/** 机构号 */
	private String orgNo = null;

	/** 机构名称 */
	private String orgName = null;

	/** 查询关键字 */
	private String keyWords = null;

	/** 信息是否有误 */
	private String isSuccess = null;

	/** 设备号（用户id） */
	private String deviceNum = null;

	/** 坐席柜员号 */
	private String tellerNo = null;

	/** 交易码 */
	private String tradeCode = null;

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
	 * @return 机构名称
	 */
	public String getOrgName() {
		return this.orgName;
	}

	/**
	 * @param 机构名称
	 */
	public void setOrgName(String orgName) {
		this.orgName = orgName;
	}

	/**
	 * @return 查询关键字
	 */
	public String getKeyWords() {
		return this.keyWords;
	}

	/**
	 * @param 查询关键字
	 */
	public void setKeyWords(String keyWords) {
		this.keyWords = keyWords;
	}

	/**
	 * @return 信息是否有误
	 */
	public String getIsSuccess() {
		return this.isSuccess;
	}

	/**
	 * @param 信息是否有误
	 */
	public void setIsSuccess(String isSuccess) {
		this.isSuccess = isSuccess;
	}

	/**
	 * @return 设备号（用户id）
	 */
	public String getDeviceNum() {
		return this.deviceNum;
	}

	/**
	 * @param 设备号（用户id）
	 */
	public void setDeviceNum(String deviceNum) {
		this.deviceNum = deviceNum;
	}

	/**
	 * @return 坐席柜员号
	 */
	public String getTellerNo() {
		return this.tellerNo;
	}

	/**
	 * @param 坐席柜员号
	 */
	public void setTellerNo(String tellerNo) {
		this.tellerNo = tellerNo;
	}

	/**
	 * @return 交易码
	 */
	public String getTradeCode() {
		return this.tradeCode;
	}

	/**
	 * @param 交易码
	 */
	public void setTradeCode(String tradeCode) {
		this.tradeCode = tradeCode;
	}

	/**
	 * 实例化接口
	 * @param mpParam 接收到的Map格式报文
	 */
	public static BranchAffirmRequestEntity getBranchAffirmRequestEntity(String appKey, Map<String, Object> mpParam) {
		BranchAffirmRequestEntity branchAffirmRequestEntity = new BranchAffirmRequestEntity();
		branchAffirmRequestEntity.setAppKey(appKey);
		branchAffirmRequestEntity.setBranchAffirmRequestEntityMap(mpParam);
		return branchAffirmRequestEntity;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getBranchAffirmRequestEntityMap() {

		Map<String, Object> branchAffirmRequestEntityMap = new HashMap<String, Object>();
		branchAffirmRequestEntityMap.put("header", this.getBranchAffirmRequestEntityHeaderMap());
		branchAffirmRequestEntityMap.put("body", this.getBranchAffirmRequestEntityBodyMap());
		return branchAffirmRequestEntityMap;
	}

	/**
	 * @返回报文头Map报文格式
	 */
	public Map<String, Object> getBranchAffirmRequestEntityHeaderMap() {

		return super.getReqEntityMap();
	}

	/**
	 * @返回报文体Map报文格式
	 */
	public Map<String, Object> getBranchAffirmRequestEntityBodyMap() {

		Map<String, Object> branchAffirmRequestEntityBodyMap = new HashMap<String, Object>();
		if (super.isNotEmpty(this.nonceStr)) {
			// 随机字符串
			branchAffirmRequestEntityBodyMap.put("nonceStr", this.nonceStr);
		}
		if (super.isNotEmpty(this.mchntNo)) {
			// 商户号
			branchAffirmRequestEntityBodyMap.put("mchntNo", this.mchntNo);
		}
		if (super.isNotEmpty(this.custTokenId)) {
			// 客户唯一标识
			branchAffirmRequestEntityBodyMap.put("custTokenId", this.custTokenId);
		}
		if (super.isNotEmpty(this.orgNo)) {
			// 机构号
			branchAffirmRequestEntityBodyMap.put("orgNo", this.orgNo);
		}
		if (super.isNotEmpty(this.orgName)) {
			// 机构名称
			branchAffirmRequestEntityBodyMap.put("orgName", this.orgName);
		}
		//if (super.isNotEmpty(this.keyWords)) {
			// 查询关键字
			branchAffirmRequestEntityBodyMap.put("keyWords", this.keyWords);
		//}
		if (super.isNotEmpty(this.isSuccess)) {
			// 信息是否有误
			branchAffirmRequestEntityBodyMap.put("isSuccess", this.isSuccess);
		}
		if (super.isNotEmpty(this.deviceNum)) {
			// 设备号（用户id）
			branchAffirmRequestEntityBodyMap.put("deviceNum", this.deviceNum);
		}
		if (super.isNotEmpty(this.tellerNo)) {
			// 坐席柜员号
			branchAffirmRequestEntityBodyMap.put("tellerNo", this.tellerNo);
		}
		if (super.isNotEmpty(this.tradeCode)) {
			// 交易码
			branchAffirmRequestEntityBodyMap.put("tradeCode", this.tradeCode);
		}
		return branchAffirmRequestEntityBodyMap;
	}

	/**
	 * @Map报文
	 */
	public void setBranchAffirmRequestEntityMap(Map<String, Object> branchAffirmRequestEntityMap) {

        this.setBranchAffirmRequestEntityHeaderMap((Map<String, Object>) branchAffirmRequestEntityMap.get("header"));
        this.setBranchAffirmRequestEntityBodyMap((Map<String, Object>) branchAffirmRequestEntityMap.get("body"));
	}

	/**
	 * @报文头Map报文
	 */
	public void setBranchAffirmRequestEntityHeaderMap(Map<String, Object> branchAffirmRequestEntityHeaderMap) {

        super.setReqEntityMap(branchAffirmRequestEntityHeaderMap);
	}

	/**
	 * @报文体Map报文
	 */
	public void setBranchAffirmRequestEntityBodyMap(Map<String, Object> branchAffirmRequestEntityBodyMap) {

		// 随机字符串
		if (super.isNotEmpty(branchAffirmRequestEntityBodyMap.get("nonceStr"))) {
			this.nonceStr = objToString(branchAffirmRequestEntityBodyMap.get("nonceStr"));
		}

		// 商户号
		if (super.isNotEmpty(branchAffirmRequestEntityBodyMap.get("mchntNo"))) {
			this.mchntNo = objToString(branchAffirmRequestEntityBodyMap.get("mchntNo"));
		}

		// 客户唯一标识
		if (super.isNotEmpty(branchAffirmRequestEntityBodyMap.get("custTokenId"))) {
			this.custTokenId = objToString(branchAffirmRequestEntityBodyMap.get("custTokenId"));
		}

		// 机构号
		if (super.isNotEmpty(branchAffirmRequestEntityBodyMap.get("orgNo"))) {
			this.orgNo = objToString(branchAffirmRequestEntityBodyMap.get("orgNo"));
		}

		// 机构名称
		if (super.isNotEmpty(branchAffirmRequestEntityBodyMap.get("orgName"))) {
			this.orgName = objToString(branchAffirmRequestEntityBodyMap.get("orgName"));
		}

		// 查询关键字
		//if (super.isNotEmpty(branchAffirmRequestEntityBodyMap.get("keyWords"))) {
			this.keyWords = objToString(branchAffirmRequestEntityBodyMap.get("keyWords"));
		//}

		// 信息是否有误
		if (super.isNotEmpty(branchAffirmRequestEntityBodyMap.get("isSuccess"))) {
			this.isSuccess = objToString(branchAffirmRequestEntityBodyMap.get("isSuccess"));
		}

		// 设备号（用户id）
		if (super.isNotEmpty(branchAffirmRequestEntityBodyMap.get("deviceNum"))) {
			this.deviceNum = objToString(branchAffirmRequestEntityBodyMap.get("deviceNum"));
		}

		// 坐席柜员号
		if (super.isNotEmpty(branchAffirmRequestEntityBodyMap.get("tellerNo"))) {
			this.tellerNo = objToString(branchAffirmRequestEntityBodyMap.get("tellerNo"));
		}

		// 交易码
		if (super.isNotEmpty(branchAffirmRequestEntityBodyMap.get("tradeCode"))) {
			this.tradeCode = objToString(branchAffirmRequestEntityBodyMap.get("tradeCode"));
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
		if (this.isEmpty(this.orgName)) {
			super.setMessage("该请求参数orgName为空！");
			return false;
		}
//		if (this.isEmpty(this.keyWords)) {
//			super.setMessage("该请求参数keyWords为空！");
//			return false;
//		}
		if (this.isEmpty(this.isSuccess)) {
			super.setMessage("该请求参数isSuccess为空！");
			return false;
		}
		if (this.isEmpty(this.deviceNum)) {
			super.setMessage("该请求参数deviceNum为空！");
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
		if (this.isNotEmpty(this.orgNo) && this.orgNo.length() > 10) {
			super.setMessage("该请求参数orgNo:[" + this.orgNo + "]超过规定最大长度（10位）！");
			return false;
		}
		if (this.isNotEmpty(this.orgName) && this.orgName.length() > 200) {
			super.setMessage("该请求参数orgName:[" + this.orgName + "]超过规定最大长度（200位）！");
			return false;
		}
//		if (this.isNotEmpty(this.keyWords) && this.keyWords.length() > 16) {
//			super.setMessage("该请求参数keyWords:[" + this.keyWords + "]超过规定最大长度（16位）！");
//			return false;
//		}
		if (this.isNotEmpty(this.isSuccess) && this.isSuccess.length() > 8) {
			super.setMessage("该请求参数isSuccess:[" + this.isSuccess + "]超过规定最大长度（8位）！");
			return false;
		}
		if (this.isNotEmpty(this.deviceNum) && this.deviceNum.length() > 50) {
			super.setMessage("该请求参数deviceNum:[" + this.deviceNum + "]超过规定最大长度（50位）！");
			return false;
		}
		if (this.isNotEmpty(this.tellerNo) && this.tellerNo.length() > 10) {
			super.setMessage("该请求参数tellerNo:[" + this.tellerNo + "]超过规定最大长度（10位）！");
			return false;
		}
		if (this.isNotEmpty(this.tradeCode) && this.tradeCode.length() > 10) {
			super.setMessage("该请求参数tradeCode:[" + this.tradeCode + "]超过规定最大长度（10位）！");
			return false;
		}
		return true;
	}

	public String toString() {
		StringBuilder sb = new StringBuilder();
		if(super.isNotEmpty(custTokenId)) {
			sb.append("&custTokenId=" + custTokenId);
		}
		if(super.isNotEmpty(deviceNum)) {
			sb.append("&deviceNum=" + deviceNum);
		}
		if(super.isNotEmpty(isSuccess)) {
			sb.append("&isSuccess=" + isSuccess);
		}
		//if(super.isNotEmpty(keyWords)) {
			sb.append("&keyWords=" + keyWords);
		//}
		if(super.isNotEmpty(mchntNo)) {
			sb.append("&mchntNo=" + mchntNo);
		}
		if(super.isNotEmpty(nonceStr)) {
			sb.append("&nonceStr=" + nonceStr);
		}
		if(super.isNotEmpty(orgName)) {
			sb.append("&orgName=" + orgName);
		}
		if(super.isNotEmpty(orgNo)) {
			sb.append("&orgNo=" + orgNo);
		}
		if(super.isNotEmpty(tellerNo)) {
			sb.append("&tellerNo=" + tellerNo);
		}
		if(super.isNotEmpty(tradeCode)) {
			sb.append("&tradeCode=" + tradeCode);
		}
		String value = sb.toString();
		value = value.substring(1);
		return value;
	}

}
