package com.cn.lnrcc.mshop.entity.app.cust.applet;

import java.util.HashMap;
import java.util.Map;

import com.cn.lnrcc.mshop.entity.BaseReqEntity;
/** 获取存款产品详情请求报文 */
public class GetDepositProductDetailsRequestEntity extends BaseReqEntity {

	/** 随机字符串 */
	private String nonceStr = null;

	/** 商户号 */
	private String mchntNo = null;

	/** 客户唯一标识 */
	private String custTokenId = null;

	/** 客户经理ID */
	private String managerId = null;

	/** 所属支行编号 */
	private String branchId = null;

	/** 当前页 */
	private String currentPage = null;

	/** 每页条数 */
	private String turnPageShowNum = null;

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
	 * @return 客户经理ID
	 */
	public String getManagerId() {
		return this.managerId;
	}

	/**
	 * @param 客户经理ID
	 */
	public void setManagerId(String managerId) {
		this.managerId = managerId;
	}

	/**
	 * @return 所属支行编号
	 */
	public String getBranchId() {
		return this.branchId;
	}

	/**
	 * @param 所属支行编号
	 */
	public void setBranchId(String branchId) {
		this.branchId = branchId;
	}

	/**
	 * @return 当前页
	 */
	public String getCurrentPage() {
		return this.currentPage;
	}

	/**
	 * @param 当前页
	 */
	public void setCurrentPage(String currentPage) {
		this.currentPage = currentPage;
	}

	/**
	 * @return 每页条数
	 */
	public String getTurnPageShowNum() {
		return this.turnPageShowNum;
	}

	/**
	 * @param 每页条数
	 */
	public void setTurnPageShowNum(String turnPageShowNum) {
		this.turnPageShowNum = turnPageShowNum;
	}

	/**
	 * 实例化接口
	 * @param mpParam 接收到的Map格式报文
	 */
	public static GetDepositProductDetailsRequestEntity getGetDepositProductDetailsRequestEntity(String appKey, Map<String, Object> mpParam) {
		GetDepositProductDetailsRequestEntity getDepositProductDetailsRequestEntity = new GetDepositProductDetailsRequestEntity();
		getDepositProductDetailsRequestEntity.setAppKey(appKey);
		getDepositProductDetailsRequestEntity.setGetDepositProductDetailsRequestEntityMap(mpParam);
		return getDepositProductDetailsRequestEntity;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getGetDepositProductDetailsRequestEntityMap() {

		Map<String, Object> getDepositProductDetailsRequestEntityMap = new HashMap<String, Object>();
		getDepositProductDetailsRequestEntityMap.put("header", this.getGetDepositProductDetailsRequestEntityHeaderMap());
		getDepositProductDetailsRequestEntityMap.put("body", this.getGetDepositProductDetailsRequestEntityBodyMap());
		return getDepositProductDetailsRequestEntityMap;
	}

	/**
	 * @返回报文头Map报文格式
	 */
	public Map<String, Object> getGetDepositProductDetailsRequestEntityHeaderMap() {

		return super.getReqEntityMap();
	}

	/**
	 * @返回报文体Map报文格式
	 */
	public Map<String, Object> getGetDepositProductDetailsRequestEntityBodyMap() {

		Map<String, Object> getDepositProductDetailsRequestEntityBodyMap = new HashMap<String, Object>();
		if (super.isNotEmpty(this.nonceStr)) {
			// 随机字符串
			getDepositProductDetailsRequestEntityBodyMap.put("nonceStr", this.nonceStr);
		}
		if (super.isNotEmpty(this.mchntNo)) {
			// 商户号
			getDepositProductDetailsRequestEntityBodyMap.put("mchntNo", this.mchntNo);
		}
		if (super.isNotEmpty(this.custTokenId)) {
			// 客户唯一标识
			getDepositProductDetailsRequestEntityBodyMap.put("custTokenId", this.custTokenId);
		}
		if (super.isNotEmpty(this.managerId)) {
			// 客户经理ID
			getDepositProductDetailsRequestEntityBodyMap.put("managerId", this.managerId);
		}
		if (super.isNotEmpty(this.branchId)) {
			// 所属支行编号
			getDepositProductDetailsRequestEntityBodyMap.put("branchId", this.branchId);
		}
		if (super.isNotEmpty(this.currentPage)) {
			// 当前页
			getDepositProductDetailsRequestEntityBodyMap.put("currentPage", this.currentPage);
		}
		if (super.isNotEmpty(this.turnPageShowNum)) {
			// 每页条数
			getDepositProductDetailsRequestEntityBodyMap.put("turnPageShowNum", this.turnPageShowNum);
		}
		return getDepositProductDetailsRequestEntityBodyMap;
	}

	/**
	 * @Map报文
	 */
	public void setGetDepositProductDetailsRequestEntityMap(Map<String, Object> getDepositProductDetailsRequestEntityMap) {

        this.setGetDepositProductDetailsRequestEntityHeaderMap((Map<String, Object>) getDepositProductDetailsRequestEntityMap.get("header"));
        this.setGetDepositProductDetailsRequestEntityBodyMap((Map<String, Object>) getDepositProductDetailsRequestEntityMap.get("body"));
	}

	/**
	 * @报文头Map报文
	 */
	public void setGetDepositProductDetailsRequestEntityHeaderMap(Map<String, Object> getDepositProductDetailsRequestEntityHeaderMap) {

        super.setReqEntityMap(getDepositProductDetailsRequestEntityHeaderMap);
	}

	/**
	 * @报文体Map报文
	 */
	public void setGetDepositProductDetailsRequestEntityBodyMap(Map<String, Object> getDepositProductDetailsRequestEntityBodyMap) {

		// 随机字符串
		if (super.isNotEmpty(getDepositProductDetailsRequestEntityBodyMap.get("nonceStr"))) {
			this.nonceStr = objToString(getDepositProductDetailsRequestEntityBodyMap.get("nonceStr"));
		}

		// 商户号
		if (super.isNotEmpty(getDepositProductDetailsRequestEntityBodyMap.get("mchntNo"))) {
			this.mchntNo = objToString(getDepositProductDetailsRequestEntityBodyMap.get("mchntNo"));
		}

		// 客户唯一标识
		if (super.isNotEmpty(getDepositProductDetailsRequestEntityBodyMap.get("custTokenId"))) {
			this.custTokenId = objToString(getDepositProductDetailsRequestEntityBodyMap.get("custTokenId"));
		}

		// 客户经理ID
		if (super.isNotEmpty(getDepositProductDetailsRequestEntityBodyMap.get("managerId"))) {
			this.managerId = objToString(getDepositProductDetailsRequestEntityBodyMap.get("managerId"));
		}

		// 所属支行编号
		if (super.isNotEmpty(getDepositProductDetailsRequestEntityBodyMap.get("branchId"))) {
			this.branchId = objToString(getDepositProductDetailsRequestEntityBodyMap.get("branchId"));
		}

		// 当前页
		if (super.isNotEmpty(getDepositProductDetailsRequestEntityBodyMap.get("currentPage"))) {
			this.currentPage = objToString(getDepositProductDetailsRequestEntityBodyMap.get("currentPage"));
		}

		// 每页条数
		if (super.isNotEmpty(getDepositProductDetailsRequestEntityBodyMap.get("turnPageShowNum"))) {
			this.turnPageShowNum = objToString(getDepositProductDetailsRequestEntityBodyMap.get("turnPageShowNum"));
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
		return true;
	}

	public String toString() {
		StringBuilder sb = new StringBuilder();
		if(super.isNotEmpty(branchId)) {
			sb.append("&branchId=" + branchId);
		}
		if(super.isNotEmpty(currentPage)) {
			sb.append("&currentPage=" + currentPage);
		}
		if(super.isNotEmpty(custTokenId)) {
			sb.append("&custTokenId=" + custTokenId);
		}
		if(super.isNotEmpty(managerId)) {
			sb.append("&managerId=" + managerId);
		}
		if(super.isNotEmpty(mchntNo)) {
			sb.append("&mchntNo=" + mchntNo);
		}
		if(super.isNotEmpty(nonceStr)) {
			sb.append("&nonceStr=" + nonceStr);
		}
		if(super.isNotEmpty(turnPageShowNum)) {
			sb.append("&turnPageShowNum=" + turnPageShowNum);
		}
		String value = sb.toString();
		value = value.substring(1);
		return value;
	}

}
