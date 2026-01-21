package com.cn.lnrcc.mshop.entity.app.cust.applet;

import java.util.HashMap;
import java.util.Map;

import com.cn.lnrcc.mshop.entity.BaseReqEntity;
/** 获取添加企微客户经理二维码请求报文 */
public class GetAddQwsCustMngQRCodeRequestEntity extends BaseReqEntity {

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
	 * 实例化接口
	 * @param mpParam 接收到的Map格式报文
	 */
	public static GetAddQwsCustMngQRCodeRequestEntity getGetAddQwsCustMngQRCodeRequestEntity(String appKey, Map<String, Object> mpParam) {
		GetAddQwsCustMngQRCodeRequestEntity getAddQwsCustMngQRCodeRequestEntity = new GetAddQwsCustMngQRCodeRequestEntity();
		getAddQwsCustMngQRCodeRequestEntity.setAppKey(appKey);
		getAddQwsCustMngQRCodeRequestEntity.setGetAddQwsCustMngQRCodeRequestEntityMap(mpParam);
		return getAddQwsCustMngQRCodeRequestEntity;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getGetAddQwsCustMngQRCodeRequestEntityMap() {

		Map<String, Object> getAddQwsCustMngQRCodeRequestEntityMap = new HashMap<String, Object>();
		getAddQwsCustMngQRCodeRequestEntityMap.put("header", this.getGetAddQwsCustMngQRCodeRequestEntityHeaderMap());
		getAddQwsCustMngQRCodeRequestEntityMap.put("body", this.getGetAddQwsCustMngQRCodeRequestEntityBodyMap());
		return getAddQwsCustMngQRCodeRequestEntityMap;
	}

	/**
	 * @返回报文头Map报文格式
	 */
	public Map<String, Object> getGetAddQwsCustMngQRCodeRequestEntityHeaderMap() {

		return super.getReqEntityMap();
	}

	/**
	 * @返回报文体Map报文格式
	 */
	public Map<String, Object> getGetAddQwsCustMngQRCodeRequestEntityBodyMap() {

		Map<String, Object> getAddQwsCustMngQRCodeRequestEntityBodyMap = new HashMap<String, Object>();
		if (super.isNotEmpty(this.nonceStr)) {
			// 随机字符串
			getAddQwsCustMngQRCodeRequestEntityBodyMap.put("nonceStr", this.nonceStr);
		}
		if (super.isNotEmpty(this.mchntNo)) {
			// 商户号
			getAddQwsCustMngQRCodeRequestEntityBodyMap.put("mchntNo", this.mchntNo);
		}
		if (super.isNotEmpty(this.custTokenId)) {
			// 客户唯一标识
			getAddQwsCustMngQRCodeRequestEntityBodyMap.put("custTokenId", this.custTokenId);
		}
		if (super.isNotEmpty(this.custMngId)) {
			// 客户经理ID
			getAddQwsCustMngQRCodeRequestEntityBodyMap.put("custMngId", this.custMngId);
		}
		if (super.isNotEmpty(this.ori)) {
			// 来源渠道
			getAddQwsCustMngQRCodeRequestEntityBodyMap.put("ori", this.ori);
		}
		return getAddQwsCustMngQRCodeRequestEntityBodyMap;
	}

	/**
	 * @Map报文
	 */
	public void setGetAddQwsCustMngQRCodeRequestEntityMap(Map<String, Object> getAddQwsCustMngQRCodeRequestEntityMap) {

        this.setGetAddQwsCustMngQRCodeRequestEntityHeaderMap((Map<String, Object>) getAddQwsCustMngQRCodeRequestEntityMap.get("header"));
        this.setGetAddQwsCustMngQRCodeRequestEntityBodyMap((Map<String, Object>) getAddQwsCustMngQRCodeRequestEntityMap.get("body"));
	}

	/**
	 * @报文头Map报文
	 */
	public void setGetAddQwsCustMngQRCodeRequestEntityHeaderMap(Map<String, Object> getAddQwsCustMngQRCodeRequestEntityHeaderMap) {

        super.setReqEntityMap(getAddQwsCustMngQRCodeRequestEntityHeaderMap);
	}

	/**
	 * @报文体Map报文
	 */
	public void setGetAddQwsCustMngQRCodeRequestEntityBodyMap(Map<String, Object> getAddQwsCustMngQRCodeRequestEntityBodyMap) {

		// 随机字符串
		if (super.isNotEmpty(getAddQwsCustMngQRCodeRequestEntityBodyMap.get("nonceStr"))) {
			this.nonceStr = objToString(getAddQwsCustMngQRCodeRequestEntityBodyMap.get("nonceStr"));
		}

		// 商户号
		if (super.isNotEmpty(getAddQwsCustMngQRCodeRequestEntityBodyMap.get("mchntNo"))) {
			this.mchntNo = objToString(getAddQwsCustMngQRCodeRequestEntityBodyMap.get("mchntNo"));
		}

		// 客户唯一标识
		if (super.isNotEmpty(getAddQwsCustMngQRCodeRequestEntityBodyMap.get("custTokenId"))) {
			this.custTokenId = objToString(getAddQwsCustMngQRCodeRequestEntityBodyMap.get("custTokenId"));
		}

		// 客户经理ID
		if (super.isNotEmpty(getAddQwsCustMngQRCodeRequestEntityBodyMap.get("custMngId"))) {
			this.custMngId = objToString(getAddQwsCustMngQRCodeRequestEntityBodyMap.get("custMngId"));
		}

		// 来源渠道
		if (super.isNotEmpty(getAddQwsCustMngQRCodeRequestEntityBodyMap.get("ori"))) {
			this.ori = objToString(getAddQwsCustMngQRCodeRequestEntityBodyMap.get("ori"));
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
		String value = sb.toString();
		value = value.substring(1);
		return value;
	}

}
