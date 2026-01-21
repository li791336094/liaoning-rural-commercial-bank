package com.cn.lnrcc.mshop.entity.app.cust.applet;

import java.util.HashMap;
import java.util.Map;

import com.cn.lnrcc.mshop.entity.BaseReqEntity;
/** 调查问卷登记请求报文 */
public class QuestionRegisterRequestEntity extends BaseReqEntity {

	/** 随机字符串 */
	private String nonceStr = null;

	/** 商户号 */
	private String mchntNo = null;

	/** 客户唯一标识 */
	private String custTokenId = null;

	/** 手机号 */
	private String mobile = null;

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
	 * @return 手机号
	 */
	public String getMobile() {
		return this.mobile;
	}

	/**
	 * @param 手机号
	 */
	public void setMobile(String mobile) {
		this.mobile = mobile;
	}

	/**
	 * 实例化接口
	 * @param mpParam 接收到的Map格式报文
	 */
	public static QuestionRegisterRequestEntity getQuestionRegisterRequestEntity(String appKey, Map<String, Object> mpParam) {
		QuestionRegisterRequestEntity questionRegisterRequestEntity = new QuestionRegisterRequestEntity();
		questionRegisterRequestEntity.setAppKey(appKey);
		questionRegisterRequestEntity.setQuestionRegisterRequestEntityMap(mpParam);
		return questionRegisterRequestEntity;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getQuestionRegisterRequestEntityMap() {

		Map<String, Object> questionRegisterRequestEntityMap = new HashMap<String, Object>();
		questionRegisterRequestEntityMap.put("header", this.getQuestionRegisterRequestEntityHeaderMap());
		questionRegisterRequestEntityMap.put("body", this.getQuestionRegisterRequestEntityBodyMap());
		return questionRegisterRequestEntityMap;
	}

	/**
	 * @返回报文头Map报文格式
	 */
	public Map<String, Object> getQuestionRegisterRequestEntityHeaderMap() {

		return super.getReqEntityMap();
	}

	/**
	 * @返回报文体Map报文格式
	 */
	public Map<String, Object> getQuestionRegisterRequestEntityBodyMap() {

		Map<String, Object> questionRegisterRequestEntityBodyMap = new HashMap<String, Object>();
		if (super.isNotEmpty(this.nonceStr)) {
			// 随机字符串
			questionRegisterRequestEntityBodyMap.put("nonceStr", this.nonceStr);
		}
		if (super.isNotEmpty(this.mchntNo)) {
			// 商户号
			questionRegisterRequestEntityBodyMap.put("mchntNo", this.mchntNo);
		}
		if (super.isNotEmpty(this.custTokenId)) {
			// 客户唯一标识
			questionRegisterRequestEntityBodyMap.put("custTokenId", this.custTokenId);
		}
		if (super.isNotEmpty(this.mobile)) {
			// 手机号
			questionRegisterRequestEntityBodyMap.put("mobile", this.mobile);
		}
		return questionRegisterRequestEntityBodyMap;
	}

	/**
	 * @Map报文
	 */
	public void setQuestionRegisterRequestEntityMap(Map<String, Object> questionRegisterRequestEntityMap) {

        this.setQuestionRegisterRequestEntityHeaderMap((Map<String, Object>) questionRegisterRequestEntityMap.get("header"));
        this.setQuestionRegisterRequestEntityBodyMap((Map<String, Object>) questionRegisterRequestEntityMap.get("body"));
	}

	/**
	 * @报文头Map报文
	 */
	public void setQuestionRegisterRequestEntityHeaderMap(Map<String, Object> questionRegisterRequestEntityHeaderMap) {

        super.setReqEntityMap(questionRegisterRequestEntityHeaderMap);
	}

	/**
	 * @报文体Map报文
	 */
	public void setQuestionRegisterRequestEntityBodyMap(Map<String, Object> questionRegisterRequestEntityBodyMap) {

		// 随机字符串
		if (super.isNotEmpty(questionRegisterRequestEntityBodyMap.get("nonceStr"))) {
			this.nonceStr = objToString(questionRegisterRequestEntityBodyMap.get("nonceStr"));
		}

		// 商户号
		if (super.isNotEmpty(questionRegisterRequestEntityBodyMap.get("mchntNo"))) {
			this.mchntNo = objToString(questionRegisterRequestEntityBodyMap.get("mchntNo"));
		}

		// 客户唯一标识
		if (super.isNotEmpty(questionRegisterRequestEntityBodyMap.get("custTokenId"))) {
			this.custTokenId = objToString(questionRegisterRequestEntityBodyMap.get("custTokenId"));
		}

		// 手机号
		if (super.isNotEmpty(questionRegisterRequestEntityBodyMap.get("mobile"))) {
			this.mobile = objToString(questionRegisterRequestEntityBodyMap.get("mobile"));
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
		if (this.isEmpty(this.mobile)) {
			super.setMessage("该请求参数mobile为空！");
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
		if (this.isNotEmpty(this.mobile) && this.mobile.length() > 11) {
			super.setMessage("该请求参数mobile:[" + this.mobile + "]超过规定最大长度（11位）！");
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
		if(super.isNotEmpty(mobile)) {
			sb.append("&mobile=" + mobile);
		}
		if(super.isNotEmpty(nonceStr)) {
			sb.append("&nonceStr=" + nonceStr);
		}
		String value = sb.toString();
		value = value.substring(1);
		return value;
	}

}
