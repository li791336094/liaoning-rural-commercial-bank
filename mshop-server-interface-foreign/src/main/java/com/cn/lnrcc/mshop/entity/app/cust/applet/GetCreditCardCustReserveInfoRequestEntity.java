package com.cn.lnrcc.mshop.entity.app.cust.applet;

import java.util.HashMap;
import java.util.Map;

import com.cn.lnrcc.mshop.entity.BaseReqEntity;
/** 获取信用卡客户预留信息请求报文 */
public class GetCreditCardCustReserveInfoRequestEntity extends BaseReqEntity {

	/** 随机字符串 */
	private String nonceStr = null;

	/** 商户号 */
	private String mchntNo = null;

	/** 客户唯一标识 */
	private String custTokenId = null;

	/** 身份证 */
	private String pidNo = null;

	/** 姓名 */
	private String name = null;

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
	 * @return 身份证
	 */
	public String getPidNo() {
		return this.pidNo;
	}

	/**
	 * @param 身份证
	 */
	public void setPidNo(String pidNo) {
		this.pidNo = pidNo;
	}

	/**
	 * @return 姓名
	 */
	public String getName() {
		return this.name;
	}

	/**
	 * @param 姓名
	 */
	public void setName(String name) {
		this.name = name;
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
	public static GetCreditCardCustReserveInfoRequestEntity getGetCreditCardCustReserveInfoRequestEntity(String appKey, Map<String, Object> mpParam) {
		GetCreditCardCustReserveInfoRequestEntity getCreditCardCustReserveInfoRequestEntity = new GetCreditCardCustReserveInfoRequestEntity();
		getCreditCardCustReserveInfoRequestEntity.setAppKey(appKey);
		getCreditCardCustReserveInfoRequestEntity.setGetCreditCardCustReserveInfoRequestEntityMap(mpParam);
		return getCreditCardCustReserveInfoRequestEntity;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getGetCreditCardCustReserveInfoRequestEntityMap() {

		Map<String, Object> getCreditCardCustReserveInfoRequestEntityMap = new HashMap<String, Object>();
		getCreditCardCustReserveInfoRequestEntityMap.put("header", this.getGetCreditCardCustReserveInfoRequestEntityHeaderMap());
		getCreditCardCustReserveInfoRequestEntityMap.put("body", this.getGetCreditCardCustReserveInfoRequestEntityBodyMap());
		return getCreditCardCustReserveInfoRequestEntityMap;
	}

	/**
	 * @返回报文头Map报文格式
	 */
	public Map<String, Object> getGetCreditCardCustReserveInfoRequestEntityHeaderMap() {

		return super.getReqEntityMap();
	}

	/**
	 * @返回报文体Map报文格式
	 */
	public Map<String, Object> getGetCreditCardCustReserveInfoRequestEntityBodyMap() {

		Map<String, Object> getCreditCardCustReserveInfoRequestEntityBodyMap = new HashMap<String, Object>();
		if (super.isNotEmpty(this.nonceStr)) {
			// 随机字符串
			getCreditCardCustReserveInfoRequestEntityBodyMap.put("nonceStr", this.nonceStr);
		}
		if (super.isNotEmpty(this.mchntNo)) {
			// 商户号
			getCreditCardCustReserveInfoRequestEntityBodyMap.put("mchntNo", this.mchntNo);
		}
		if (super.isNotEmpty(this.custTokenId)) {
			// 客户唯一标识
			getCreditCardCustReserveInfoRequestEntityBodyMap.put("custTokenId", this.custTokenId);
		}
		if (super.isNotEmpty(this.pidNo)) {
			// 身份证
			getCreditCardCustReserveInfoRequestEntityBodyMap.put("pidNo", this.pidNo);
		}
		if (super.isNotEmpty(this.name)) {
			// 姓名
			getCreditCardCustReserveInfoRequestEntityBodyMap.put("name", this.name);
		}
		if (super.isNotEmpty(this.outletsOrg)) {
			// 网点机构
			getCreditCardCustReserveInfoRequestEntityBodyMap.put("outletsOrg", this.outletsOrg);
		}
		return getCreditCardCustReserveInfoRequestEntityBodyMap;
	}

	/**
	 * @Map报文
	 */
	public void setGetCreditCardCustReserveInfoRequestEntityMap(Map<String, Object> getCreditCardCustReserveInfoRequestEntityMap) {

        this.setGetCreditCardCustReserveInfoRequestEntityHeaderMap((Map<String, Object>) getCreditCardCustReserveInfoRequestEntityMap.get("header"));
        this.setGetCreditCardCustReserveInfoRequestEntityBodyMap((Map<String, Object>) getCreditCardCustReserveInfoRequestEntityMap.get("body"));
	}

	/**
	 * @报文头Map报文
	 */
	public void setGetCreditCardCustReserveInfoRequestEntityHeaderMap(Map<String, Object> getCreditCardCustReserveInfoRequestEntityHeaderMap) {

        super.setReqEntityMap(getCreditCardCustReserveInfoRequestEntityHeaderMap);
	}

	/**
	 * @报文体Map报文
	 */
	public void setGetCreditCardCustReserveInfoRequestEntityBodyMap(Map<String, Object> getCreditCardCustReserveInfoRequestEntityBodyMap) {

		// 随机字符串
		if (super.isNotEmpty(getCreditCardCustReserveInfoRequestEntityBodyMap.get("nonceStr"))) {
			this.nonceStr = objToString(getCreditCardCustReserveInfoRequestEntityBodyMap.get("nonceStr"));
		}

		// 商户号
		if (super.isNotEmpty(getCreditCardCustReserveInfoRequestEntityBodyMap.get("mchntNo"))) {
			this.mchntNo = objToString(getCreditCardCustReserveInfoRequestEntityBodyMap.get("mchntNo"));
		}

		// 客户唯一标识
		if (super.isNotEmpty(getCreditCardCustReserveInfoRequestEntityBodyMap.get("custTokenId"))) {
			this.custTokenId = objToString(getCreditCardCustReserveInfoRequestEntityBodyMap.get("custTokenId"));
		}

		// 身份证
		if (super.isNotEmpty(getCreditCardCustReserveInfoRequestEntityBodyMap.get("pidNo"))) {
			this.pidNo = objToString(getCreditCardCustReserveInfoRequestEntityBodyMap.get("pidNo"));
		}

		// 姓名
		if (super.isNotEmpty(getCreditCardCustReserveInfoRequestEntityBodyMap.get("name"))) {
			this.name = objToString(getCreditCardCustReserveInfoRequestEntityBodyMap.get("name"));
		}

		// 网点机构
		if (super.isNotEmpty(getCreditCardCustReserveInfoRequestEntityBodyMap.get("outletsOrg"))) {
			this.outletsOrg = objToString(getCreditCardCustReserveInfoRequestEntityBodyMap.get("outletsOrg"));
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
		if (this.isEmpty(this.pidNo)) {
			super.setMessage("该请求参数pidNo为空！");
			return false;
		}
		if (this.isEmpty(this.name)) {
			super.setMessage("该请求参数name为空！");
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
		if (this.isNotEmpty(this.pidNo) && this.pidNo.length() > 20) {
			super.setMessage("该请求参数pidNo:[" + this.pidNo + "]超过规定最大长度（20位）！");
			return false;
		}
		if (this.isNotEmpty(this.name) && this.name.length() > 100) {
			super.setMessage("该请求参数name:[" + this.name + "]超过规定最大长度（100位）！");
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
		if(super.isNotEmpty(custTokenId)) {
			sb.append("&custTokenId=" + custTokenId);
		}
		if(super.isNotEmpty(mchntNo)) {
			sb.append("&mchntNo=" + mchntNo);
		}
		if(super.isNotEmpty(name)) {
			sb.append("&name=" + name);
		}
		if(super.isNotEmpty(nonceStr)) {
			sb.append("&nonceStr=" + nonceStr);
		}
		if(super.isNotEmpty(outletsOrg)) {
			sb.append("&outletsOrg=" + outletsOrg);
		}
		if(super.isNotEmpty(pidNo)) {
			sb.append("&pidNo=" + pidNo);
		}
		String value = sb.toString();
		value = value.substring(1);
		return value;
	}

}
