package com.cn.lnrcc.mshop.entity.app.cust.applet;

import java.util.HashMap;
import java.util.Map;

import com.cn.lnrcc.mshop.entity.BaseReqEntity;
/** 获取信用卡申请进度列表请求报文 */
public class GetCreditCardApplySopListRequestEntity extends BaseReqEntity {

	/** 随机字符串 */
	private String nonceStr = null;

	/** 商户号 */
	private String mchntNo = null;

	/** 客户唯一标识 */
	private String custTokenId = null;

	/** 权限TokenId */
	private String authTokenId = null;

	/** 翻页标志 */
	private String pagingMark  = null;

	/** 申请书编号 */
	private String applyBookNum = null;

	/** 录入日期 */
	private String inputDate  = null;

	/** 网点机构 */
	private String outletsOrg = null;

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
	 * @return 权限TokenId
	 */
	public String getAuthTokenId() {
		return this.authTokenId;
	}

	/**
	 * @param 权限TokenId
	 */
	public void setAuthTokenId(String authTokenId) {
		this.authTokenId = authTokenId;
	}

	/**
	 * @return 翻页标志
	 */
	public String getPagingMark () {
		return this.pagingMark ;
	}

	/**
	 * @param 翻页标志
	 */
	public void setPagingMark (String pagingMark ) {
		this.pagingMark  = pagingMark ;
	}

	/**
	 * @return 申请书编号
	 */
	public String getApplyBookNum() {
		return this.applyBookNum;
	}

	/**
	 * @param 申请书编号
	 */
	public void setApplyBookNum(String applyBookNum) {
		this.applyBookNum = applyBookNum;
	}

	/**
	 * @return 录入日期
	 */
	public String getInputDate () {
		return this.inputDate ;
	}

	/**
	 * @param 录入日期
	 */
	public void setInputDate (String inputDate ) {
		this.inputDate  = inputDate ;
	}

	/**
	 * @return 网点机构
	 */
	public String getOutletsOrg() {
		return this.outletsOrg;
	}

	/**
	 * @param 网点机构
	 */
	public void setOutletsOrg(String outletsOrg) {
		this.outletsOrg = outletsOrg;
	}

	/**
	 * 实例化接口
	 * @param mpParam 接收到的Map格式报文
	 */
	public static GetCreditCardApplySopListRequestEntity getGetCreditCardApplySopListRequestEntity(String appKey, Map<String, Object> mpParam) {
		GetCreditCardApplySopListRequestEntity getCreditCardApplySopListRequestEntity = new GetCreditCardApplySopListRequestEntity();
		getCreditCardApplySopListRequestEntity.setAppKey(appKey);
		getCreditCardApplySopListRequestEntity.setGetCreditCardApplySopListRequestEntityMap(mpParam);
		return getCreditCardApplySopListRequestEntity;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getGetCreditCardApplySopListRequestEntityMap() {

		Map<String, Object> getCreditCardApplySopListRequestEntityMap = new HashMap<String, Object>();
		getCreditCardApplySopListRequestEntityMap.put("header", this.getGetCreditCardApplySopListRequestEntityHeaderMap());
		getCreditCardApplySopListRequestEntityMap.put("body", this.getGetCreditCardApplySopListRequestEntityBodyMap());
		return getCreditCardApplySopListRequestEntityMap;
	}

	/**
	 * @返回报文头Map报文格式
	 */
	public Map<String, Object> getGetCreditCardApplySopListRequestEntityHeaderMap() {

		return super.getReqEntityMap();
	}

	/**
	 * @返回报文体Map报文格式
	 */
	public Map<String, Object> getGetCreditCardApplySopListRequestEntityBodyMap() {

		Map<String, Object> getCreditCardApplySopListRequestEntityBodyMap = new HashMap<String, Object>();
		if (super.isNotEmpty(this.nonceStr)) {
			// 随机字符串
			getCreditCardApplySopListRequestEntityBodyMap.put("nonceStr", this.nonceStr);
		}
		if (super.isNotEmpty(this.mchntNo)) {
			// 商户号
			getCreditCardApplySopListRequestEntityBodyMap.put("mchntNo", this.mchntNo);
		}
		if (super.isNotEmpty(this.custTokenId)) {
			// 客户唯一标识
			getCreditCardApplySopListRequestEntityBodyMap.put("custTokenId", this.custTokenId);
		}
		if (super.isNotEmpty(this.authTokenId)) {
			// 权限TokenId
			getCreditCardApplySopListRequestEntityBodyMap.put("authTokenId", this.authTokenId);
		}
		if (super.isNotEmpty(this.pagingMark )) {
			// 翻页标志
			getCreditCardApplySopListRequestEntityBodyMap.put("pagingMark ", this.pagingMark );
		}
		if (super.isNotEmpty(this.applyBookNum)) {
			// 申请书编号
			getCreditCardApplySopListRequestEntityBodyMap.put("applyBookNum", this.applyBookNum);
		}
		if (super.isNotEmpty(this.inputDate )) {
			// 录入日期
			getCreditCardApplySopListRequestEntityBodyMap.put("inputDate ", this.inputDate );
		}
		if (super.isNotEmpty(this.outletsOrg)) {
			// 网点机构
			getCreditCardApplySopListRequestEntityBodyMap.put("outletsOrg", this.outletsOrg);
		}
		return getCreditCardApplySopListRequestEntityBodyMap;
	}

	/**
	 * @Map报文
	 */
	public void setGetCreditCardApplySopListRequestEntityMap(Map<String, Object> getCreditCardApplySopListRequestEntityMap) {

        this.setGetCreditCardApplySopListRequestEntityHeaderMap((Map<String, Object>) getCreditCardApplySopListRequestEntityMap.get("header"));
        this.setGetCreditCardApplySopListRequestEntityBodyMap((Map<String, Object>) getCreditCardApplySopListRequestEntityMap.get("body"));
	}

	/**
	 * @报文头Map报文
	 */
	public void setGetCreditCardApplySopListRequestEntityHeaderMap(Map<String, Object> getCreditCardApplySopListRequestEntityHeaderMap) {

        super.setReqEntityMap(getCreditCardApplySopListRequestEntityHeaderMap);
	}

	/**
	 * @报文体Map报文
	 */
	public void setGetCreditCardApplySopListRequestEntityBodyMap(Map<String, Object> getCreditCardApplySopListRequestEntityBodyMap) {

		// 随机字符串
		if (super.isNotEmpty(getCreditCardApplySopListRequestEntityBodyMap.get("nonceStr"))) {
			this.nonceStr = objToString(getCreditCardApplySopListRequestEntityBodyMap.get("nonceStr"));
		}

		// 商户号
		if (super.isNotEmpty(getCreditCardApplySopListRequestEntityBodyMap.get("mchntNo"))) {
			this.mchntNo = objToString(getCreditCardApplySopListRequestEntityBodyMap.get("mchntNo"));
		}

		// 客户唯一标识
		if (super.isNotEmpty(getCreditCardApplySopListRequestEntityBodyMap.get("custTokenId"))) {
			this.custTokenId = objToString(getCreditCardApplySopListRequestEntityBodyMap.get("custTokenId"));
		}

		// 权限TokenId
		if (super.isNotEmpty(getCreditCardApplySopListRequestEntityBodyMap.get("authTokenId"))) {
			this.authTokenId = objToString(getCreditCardApplySopListRequestEntityBodyMap.get("authTokenId"));
		}

		// 翻页标志
		if (super.isNotEmpty(getCreditCardApplySopListRequestEntityBodyMap.get("pagingMark "))) {
			this.pagingMark  = objToString(getCreditCardApplySopListRequestEntityBodyMap.get("pagingMark "));
		}

		// 申请书编号
		if (super.isNotEmpty(getCreditCardApplySopListRequestEntityBodyMap.get("applyBookNum"))) {
			this.applyBookNum = objToString(getCreditCardApplySopListRequestEntityBodyMap.get("applyBookNum"));
		}

		// 录入日期
		if (super.isNotEmpty(getCreditCardApplySopListRequestEntityBodyMap.get("inputDate "))) {
			this.inputDate  = objToString(getCreditCardApplySopListRequestEntityBodyMap.get("inputDate "));
		}

		// 网点机构
		if (super.isNotEmpty(getCreditCardApplySopListRequestEntityBodyMap.get("outletsOrg"))) {
			this.outletsOrg = objToString(getCreditCardApplySopListRequestEntityBodyMap.get("outletsOrg"));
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
		if (this.isEmpty(this.authTokenId)) {
			super.setMessage("该请求参数authTokenId为空！");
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
		if (this.isNotEmpty(this.pagingMark ) && this.pagingMark .length() > 1) {
			super.setMessage("该请求参数pagingMark :[" + this.pagingMark  + "]超过规定最大长度（1位）！");
			return false;
		}
		if (this.isNotEmpty(this.applyBookNum) && this.applyBookNum.length() > 10) {
			super.setMessage("该请求参数applyBookNum:[" + this.applyBookNum + "]超过规定最大长度（10位）！");
			return false;
		}
		if (this.isNotEmpty(this.inputDate ) && this.inputDate .length() > 8) {
			super.setMessage("该请求参数inputDate :[" + this.inputDate  + "]超过规定最大长度（8位）！");
			return false;
		}
		if (this.isNotEmpty(this.outletsOrg) && this.outletsOrg.length() > 15) {
			super.setMessage("该请求参数outletsOrg:[" + this.outletsOrg + "]超过规定最大长度（15位）！");
			return false;
		}
		return true;
	}

	public String toString() {
		StringBuilder sb = new StringBuilder();
		if(super.isNotEmpty(applyBookNum)) {
			sb.append("&applyBookNum=" + applyBookNum);
		}
		if(super.isNotEmpty(authTokenId)) {
			sb.append("&authTokenId=" + authTokenId);
		}
		if(super.isNotEmpty(custTokenId)) {
			sb.append("&custTokenId=" + custTokenId);
		}
		if(super.isNotEmpty(inputDate )) {
			sb.append("&inputDate =" + inputDate );
		}
		if(super.isNotEmpty(mchntNo)) {
			sb.append("&mchntNo=" + mchntNo);
		}
		if(super.isNotEmpty(nonceStr)) {
			sb.append("&nonceStr=" + nonceStr);
		}
		if(super.isNotEmpty(outletsOrg)) {
			sb.append("&outletsOrg=" + outletsOrg);
		}
		if(super.isNotEmpty(pagingMark )) {
			sb.append("&pagingMark =" + pagingMark );
		}
		String value = sb.toString();
		value = value.substring(1);
		return value;
	}

}
