package com.cn.lnrcc.mshop.entity.app.cust.applet;

import java.util.HashMap;
import java.util.Map;

import com.cn.lnrcc.mshop.entity.BaseReqEntity;
/** 获取添加企微客户经理二维码手机号请求报文 */
public class GetAddQwsCustMngQRCodePhoneRequestEntity extends BaseReqEntity {

	/** 随机字符串 */
	private String nonceStr = null;

	/** 商户号 */
	private String mchntNo = null;

	/** 客户唯一标识 */
	private String custTokenId = null;

	/** 客户经理ID */
	private String custMngId = null;

	/** 来源渠道 */
	private String ori = null;

	/** 身份证号 */
	private String pidNo = null;

	/** 手机号 */
	private String phone = null;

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
	public String getCustMngId() {
		return this.custMngId;
	}

	/**
	 * @param 客户经理ID
	 */
	public void setCustMngId(String custMngId) {
		this.custMngId = custMngId;
	}

	/**
	 * @return 来源渠道
	 */
	public String getOri() {
		return this.ori;
	}

	/**
	 * @param 来源渠道
	 */
	public void setOri(String ori) {
		this.ori = ori;
	}

	/**
	 * @return 身份证号
	 */
	public String getPidNo() {
		return this.pidNo;
	}

	/**
	 * @param 身份证号
	 */
	public void setPidNo(String pidNo) {
		this.pidNo = pidNo;
	}

	/**
	 * @return 手机号
	 */
	public String getPhone() {
		return this.phone;
	}

	/**
	 * @param 手机号
	 */
	public void setPhone(String phone) {
		this.phone = phone;
	}

	/**
	 * 实例化接口
	 * @param mpParam 接收到的Map格式报文
	 */
	public static GetAddQwsCustMngQRCodePhoneRequestEntity getGetAddQwsCustMngQRCodePhoneRequestEntity(String appKey, Map<String, Object> mpParam) {
		GetAddQwsCustMngQRCodePhoneRequestEntity getAddQwsCustMngQRCodePhoneRequestEntity = new GetAddQwsCustMngQRCodePhoneRequestEntity();
		getAddQwsCustMngQRCodePhoneRequestEntity.setAppKey(appKey);
		getAddQwsCustMngQRCodePhoneRequestEntity.setGetAddQwsCustMngQRCodePhoneRequestEntityMap(mpParam);
		return getAddQwsCustMngQRCodePhoneRequestEntity;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getGetAddQwsCustMngQRCodePhoneRequestEntityMap() {

		Map<String, Object> getAddQwsCustMngQRCodePhoneRequestEntityMap = new HashMap<String, Object>();
		getAddQwsCustMngQRCodePhoneRequestEntityMap.put("header", this.getGetAddQwsCustMngQRCodePhoneRequestEntityHeaderMap());
		getAddQwsCustMngQRCodePhoneRequestEntityMap.put("body", this.getGetAddQwsCustMngQRCodePhoneRequestEntityBodyMap());
		return getAddQwsCustMngQRCodePhoneRequestEntityMap;
	}

	/**
	 * @返回报文头Map报文格式
	 */
	public Map<String, Object> getGetAddQwsCustMngQRCodePhoneRequestEntityHeaderMap() {

		return super.getReqEntityMap();
	}

	/**
	 * @返回报文体Map报文格式
	 */
	public Map<String, Object> getGetAddQwsCustMngQRCodePhoneRequestEntityBodyMap() {

		Map<String, Object> getAddQwsCustMngQRCodePhoneRequestEntityBodyMap = new HashMap<String, Object>();
		if (super.isNotEmpty(this.nonceStr)) {
			// 随机字符串
			getAddQwsCustMngQRCodePhoneRequestEntityBodyMap.put("nonceStr", this.nonceStr);
		}
		if (super.isNotEmpty(this.mchntNo)) {
			// 商户号
			getAddQwsCustMngQRCodePhoneRequestEntityBodyMap.put("mchntNo", this.mchntNo);
		}
		if (super.isNotEmpty(this.custTokenId)) {
			// 客户唯一标识
			getAddQwsCustMngQRCodePhoneRequestEntityBodyMap.put("custTokenId", this.custTokenId);
		}
		if (super.isNotEmpty(this.custMngId)) {
			// 客户经理ID
			getAddQwsCustMngQRCodePhoneRequestEntityBodyMap.put("custMngId", this.custMngId);
		}
		if (super.isNotEmpty(this.ori)) {
			// 来源渠道
			getAddQwsCustMngQRCodePhoneRequestEntityBodyMap.put("ori", this.ori);
		}
		if (super.isNotEmpty(this.pidNo)) {
			// 身份证号
			getAddQwsCustMngQRCodePhoneRequestEntityBodyMap.put("pidNo", this.pidNo);
		}
		if (super.isNotEmpty(this.phone)) {
			// 手机号
			getAddQwsCustMngQRCodePhoneRequestEntityBodyMap.put("phone", this.phone);
		}
		return getAddQwsCustMngQRCodePhoneRequestEntityBodyMap;
	}

	/**
	 * @Map报文
	 */
	public void setGetAddQwsCustMngQRCodePhoneRequestEntityMap(Map<String, Object> getAddQwsCustMngQRCodePhoneRequestEntityMap) {

        this.setGetAddQwsCustMngQRCodePhoneRequestEntityHeaderMap((Map<String, Object>) getAddQwsCustMngQRCodePhoneRequestEntityMap.get("header"));
        this.setGetAddQwsCustMngQRCodePhoneRequestEntityBodyMap((Map<String, Object>) getAddQwsCustMngQRCodePhoneRequestEntityMap.get("body"));
	}

	/**
	 * @报文头Map报文
	 */
	public void setGetAddQwsCustMngQRCodePhoneRequestEntityHeaderMap(Map<String, Object> getAddQwsCustMngQRCodePhoneRequestEntityHeaderMap) {

        super.setReqEntityMap(getAddQwsCustMngQRCodePhoneRequestEntityHeaderMap);
	}

	/**
	 * @报文体Map报文
	 */
	public void setGetAddQwsCustMngQRCodePhoneRequestEntityBodyMap(Map<String, Object> getAddQwsCustMngQRCodePhoneRequestEntityBodyMap) {

		// 随机字符串
		if (super.isNotEmpty(getAddQwsCustMngQRCodePhoneRequestEntityBodyMap.get("nonceStr"))) {
			this.nonceStr = objToString(getAddQwsCustMngQRCodePhoneRequestEntityBodyMap.get("nonceStr"));
		}

		// 商户号
		if (super.isNotEmpty(getAddQwsCustMngQRCodePhoneRequestEntityBodyMap.get("mchntNo"))) {
			this.mchntNo = objToString(getAddQwsCustMngQRCodePhoneRequestEntityBodyMap.get("mchntNo"));
		}

		// 客户唯一标识
		if (super.isNotEmpty(getAddQwsCustMngQRCodePhoneRequestEntityBodyMap.get("custTokenId"))) {
			this.custTokenId = objToString(getAddQwsCustMngQRCodePhoneRequestEntityBodyMap.get("custTokenId"));
		}

		// 客户经理ID
		if (super.isNotEmpty(getAddQwsCustMngQRCodePhoneRequestEntityBodyMap.get("custMngId"))) {
			this.custMngId = objToString(getAddQwsCustMngQRCodePhoneRequestEntityBodyMap.get("custMngId"));
		}

		// 来源渠道
		if (super.isNotEmpty(getAddQwsCustMngQRCodePhoneRequestEntityBodyMap.get("ori"))) {
			this.ori = objToString(getAddQwsCustMngQRCodePhoneRequestEntityBodyMap.get("ori"));
		}

		// 身份证号
		if (super.isNotEmpty(getAddQwsCustMngQRCodePhoneRequestEntityBodyMap.get("pidNo"))) {
			this.pidNo = objToString(getAddQwsCustMngQRCodePhoneRequestEntityBodyMap.get("pidNo"));
		}

		// 手机号
		if (super.isNotEmpty(getAddQwsCustMngQRCodePhoneRequestEntityBodyMap.get("phone"))) {
			this.phone = objToString(getAddQwsCustMngQRCodePhoneRequestEntityBodyMap.get("phone"));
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
		if (this.isEmpty(this.custMngId)) {
			super.setMessage("该请求参数custMngId为空！");
			return false;
		}
		if (this.isEmpty(this.ori)) {
			super.setMessage("该请求参数ori为空！");
			return false;
		}
		if (this.isEmpty(this.pidNo)) {
			super.setMessage("该请求参数pidNo为空！");
			return false;
		}
		if (this.isEmpty(this.phone)) {
			super.setMessage("该请求参数phone为空！");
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
		if (this.isNotEmpty(this.custMngId) && this.custMngId.length() > 50) {
			super.setMessage("该请求参数custMngId:[" + this.custMngId + "]超过规定最大长度（50位）！");
			return false;
		}
		if (this.isNotEmpty(this.ori) && this.ori.length() > 10) {
			super.setMessage("该请求参数ori:[" + this.ori + "]超过规定最大长度（10位）！");
			return false;
		}
		if (this.isNotEmpty(this.pidNo) && this.pidNo.length() > 6) {
			super.setMessage("该请求参数pidNo:[" + this.pidNo + "]超过规定最大长度（6位）！");
			return false;
		}
		if (this.isNotEmpty(this.phone) && this.phone.length() > 11) {
			super.setMessage("该请求参数phone:[" + this.phone + "]超过规定最大长度（11位）！");
			return false;
		}
		return true;
	}

	public String toString() {
		StringBuilder sb = new StringBuilder();
		if(super.isNotEmpty(custMngId)) {
			sb.append("&custMngId=" + custMngId);
		}
		if(super.isNotEmpty(custTokenId)) {
			sb.append("&custTokenId=" + custTokenId);
		}
		if(super.isNotEmpty(mchntNo)) {
			sb.append("&mchntNo=" + mchntNo);
		}
		if(super.isNotEmpty(nonceStr)) {
			sb.append("&nonceStr=" + nonceStr);
		}
		if(super.isNotEmpty(ori)) {
			sb.append("&ori=" + ori);
		}
		if(super.isNotEmpty(phone)) {
			sb.append("&phone=" + phone);
		}
		if(super.isNotEmpty(pidNo)) {
			sb.append("&pidNo=" + pidNo);
		}
		String value = sb.toString();
		value = value.substring(1);
		return value;
	}

}
