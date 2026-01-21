package com.cn.lnrcc.mshop.entity.app.cust.applet;

import java.util.HashMap;
import java.util.Map;

import com.cn.lnrcc.mshop.entity.BaseReqEntity;
/** 获取二维码跳转参数请求报文 */
public class GetQRCodeJumpParamRequestEntity extends BaseReqEntity {

	/** 随机字符串 */
	private String nonceStr = null;

	/** 商户号 */
	private String mchntNo = null;

	/** 客户唯一标识 */
	private String custTokenId = null;

	/** 跳转ID */
	private String jumpId = null;

	/** 场景参数 */
	private String sceneParam = null;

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
	 * @return 跳转ID
	 */
	public String getJumpId() {
		return this.jumpId;
	}

	/**
	 * @param 跳转ID
	 */
	public void setJumpId(String jumpId) {
		this.jumpId = jumpId;
	}

	/**
	 * @return 场景参数
	 */
	public String getSceneParam() {
		return this.sceneParam;
	}

	/**
	 * @param 场景参数
	 */
	public void setSceneParam(String sceneParam) {
		this.sceneParam = sceneParam;
	}

	/**
	 * 实例化接口
	 * @param mpParam 接收到的Map格式报文
	 */
	public static GetQRCodeJumpParamRequestEntity getGetQRCodeJumpParamRequestEntity(String appKey, Map<String, Object> mpParam) {
		GetQRCodeJumpParamRequestEntity getQRCodeJumpParamRequestEntity = new GetQRCodeJumpParamRequestEntity();
		getQRCodeJumpParamRequestEntity.setAppKey(appKey);
		getQRCodeJumpParamRequestEntity.setGetQRCodeJumpParamRequestEntityMap(mpParam);
		return getQRCodeJumpParamRequestEntity;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getGetQRCodeJumpParamRequestEntityMap() {

		Map<String, Object> getQRCodeJumpParamRequestEntityMap = new HashMap<String, Object>();
		getQRCodeJumpParamRequestEntityMap.put("header", this.getGetQRCodeJumpParamRequestEntityHeaderMap());
		getQRCodeJumpParamRequestEntityMap.put("body", this.getGetQRCodeJumpParamRequestEntityBodyMap());
		return getQRCodeJumpParamRequestEntityMap;
	}

	/**
	 * @返回报文头Map报文格式
	 */
	public Map<String, Object> getGetQRCodeJumpParamRequestEntityHeaderMap() {

		return super.getReqEntityMap();
	}

	/**
	 * @返回报文体Map报文格式
	 */
	public Map<String, Object> getGetQRCodeJumpParamRequestEntityBodyMap() {

		Map<String, Object> getQRCodeJumpParamRequestEntityBodyMap = new HashMap<String, Object>();
		if (super.isNotEmpty(this.nonceStr)) {
			// 随机字符串
			getQRCodeJumpParamRequestEntityBodyMap.put("nonceStr", this.nonceStr);
		}
		if (super.isNotEmpty(this.mchntNo)) {
			// 商户号
			getQRCodeJumpParamRequestEntityBodyMap.put("mchntNo", this.mchntNo);
		}
		if (super.isNotEmpty(this.custTokenId)) {
			// 客户唯一标识
			getQRCodeJumpParamRequestEntityBodyMap.put("custTokenId", this.custTokenId);
		}
		if (super.isNotEmpty(this.jumpId)) {
			// 跳转ID
			getQRCodeJumpParamRequestEntityBodyMap.put("jumpId", this.jumpId);
		}
		if (super.isNotEmpty(this.sceneParam)) {
			// 场景参数
			getQRCodeJumpParamRequestEntityBodyMap.put("sceneParam", this.sceneParam);
		}
		return getQRCodeJumpParamRequestEntityBodyMap;
	}

	/**
	 * @Map报文
	 */
	public void setGetQRCodeJumpParamRequestEntityMap(Map<String, Object> getQRCodeJumpParamRequestEntityMap) {

        this.setGetQRCodeJumpParamRequestEntityHeaderMap((Map<String, Object>) getQRCodeJumpParamRequestEntityMap.get("header"));
        this.setGetQRCodeJumpParamRequestEntityBodyMap((Map<String, Object>) getQRCodeJumpParamRequestEntityMap.get("body"));
	}

	/**
	 * @报文头Map报文
	 */
	public void setGetQRCodeJumpParamRequestEntityHeaderMap(Map<String, Object> getQRCodeJumpParamRequestEntityHeaderMap) {

        super.setReqEntityMap(getQRCodeJumpParamRequestEntityHeaderMap);
	}

	/**
	 * @报文体Map报文
	 */
	public void setGetQRCodeJumpParamRequestEntityBodyMap(Map<String, Object> getQRCodeJumpParamRequestEntityBodyMap) {

		// 随机字符串
		if (super.isNotEmpty(getQRCodeJumpParamRequestEntityBodyMap.get("nonceStr"))) {
			this.nonceStr = objToString(getQRCodeJumpParamRequestEntityBodyMap.get("nonceStr"));
		}

		// 商户号
		if (super.isNotEmpty(getQRCodeJumpParamRequestEntityBodyMap.get("mchntNo"))) {
			this.mchntNo = objToString(getQRCodeJumpParamRequestEntityBodyMap.get("mchntNo"));
		}

		// 客户唯一标识
		if (super.isNotEmpty(getQRCodeJumpParamRequestEntityBodyMap.get("custTokenId"))) {
			this.custTokenId = objToString(getQRCodeJumpParamRequestEntityBodyMap.get("custTokenId"));
		}

		// 跳转ID
		if (super.isNotEmpty(getQRCodeJumpParamRequestEntityBodyMap.get("jumpId"))) {
			this.jumpId = objToString(getQRCodeJumpParamRequestEntityBodyMap.get("jumpId"));
		}

		// 场景参数
		if (super.isNotEmpty(getQRCodeJumpParamRequestEntityBodyMap.get("sceneParam"))) {
			this.sceneParam = objToString(getQRCodeJumpParamRequestEntityBodyMap.get("sceneParam"));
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
		if (this.isEmpty(this.jumpId)) {
			super.setMessage("该请求参数jumpId为空！");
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
		if (this.isNotEmpty(this.jumpId) && this.jumpId.length() > 4) {
			super.setMessage("该请求参数jumpId:[" + this.jumpId + "]超过规定最大长度（4位）！");
			return false;
		}
		if (this.isNotEmpty(this.sceneParam) && this.sceneParam.length() > 500) {
			super.setMessage("该请求参数sceneParam:[" + this.sceneParam + "]超过规定最大长度（500位）！");
			return false;
		}
		return true;
	}

	public String toString() {
		StringBuilder sb = new StringBuilder();
		if(super.isNotEmpty(custTokenId)) {
			sb.append("&custTokenId=" + custTokenId);
		}
		if(super.isNotEmpty(jumpId)) {
			sb.append("&jumpId=" + jumpId);
		}
		if(super.isNotEmpty(mchntNo)) {
			sb.append("&mchntNo=" + mchntNo);
		}
		if(super.isNotEmpty(nonceStr)) {
			sb.append("&nonceStr=" + nonceStr);
		}
		if(super.isNotEmpty(sceneParam)) {
			sb.append("&sceneParam=" + sceneParam);
		}
		String value = sb.toString();
		value = value.substring(1);
		return value;
	}

}
