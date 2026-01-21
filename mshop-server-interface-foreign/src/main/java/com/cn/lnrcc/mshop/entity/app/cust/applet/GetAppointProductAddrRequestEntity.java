package com.cn.lnrcc.mshop.entity.app.cust.applet;

import java.util.HashMap;
import java.util.Map;

import com.cn.lnrcc.mshop.entity.BaseReqEntity;
/** 获取指定产品地址请求报文 */
public class GetAppointProductAddrRequestEntity extends BaseReqEntity {

	/** 随机字符串 */
	private String nonceStr = null;

	/** 商户号 */
	private String mchntNo = null;

	/** 客户唯一标识 */
	private String custTokenId = null;

	/** 营销类型 */
	private String marketType = null;

	/** 目标界面 */
	private String targetInterface = null;

	/** 业务跳转ID */
	private String serviceJumpId = null;

	/** 动态参数 */
	private String dynamicParam = null;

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
	 * @return 营销类型
	 */
	public String getMarketType() {
		return this.marketType;
	}

	/**
	 * @param 营销类型
	 */
	public void setMarketType(String marketType) {
		this.marketType = marketType;
	}

	/**
	 * @return 目标界面
	 */
	public String getTargetInterface() {
		return this.targetInterface;
	}

	/**
	 * @param 目标界面
	 */
	public void setTargetInterface(String targetInterface) {
		this.targetInterface = targetInterface;
	}

	/**
	 * @return 业务跳转ID
	 */
	public String getServiceJumpId() {
		return this.serviceJumpId;
	}

	/**
	 * @param 业务跳转ID
	 */
	public void setServiceJumpId(String serviceJumpId) {
		this.serviceJumpId = serviceJumpId;
	}

	/**
	 * @return 动态参数
	 */
	public String getDynamicParam() {
		return this.dynamicParam;
	}

	/**
	 * @param 动态参数
	 */
	public void setDynamicParam(String dynamicParam) {
		this.dynamicParam = dynamicParam;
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
	public static GetAppointProductAddrRequestEntity getGetAppointProductAddrRequestEntity(String appKey, Map<String, Object> mpParam) {
		GetAppointProductAddrRequestEntity getAppointProductAddrRequestEntity = new GetAppointProductAddrRequestEntity();
		getAppointProductAddrRequestEntity.setAppKey(appKey);
		getAppointProductAddrRequestEntity.setGetAppointProductAddrRequestEntityMap(mpParam);
		return getAppointProductAddrRequestEntity;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getGetAppointProductAddrRequestEntityMap() {

		Map<String, Object> getAppointProductAddrRequestEntityMap = new HashMap<String, Object>();
		getAppointProductAddrRequestEntityMap.put("header", this.getGetAppointProductAddrRequestEntityHeaderMap());
		getAppointProductAddrRequestEntityMap.put("body", this.getGetAppointProductAddrRequestEntityBodyMap());
		return getAppointProductAddrRequestEntityMap;
	}

	/**
	 * @返回报文头Map报文格式
	 */
	public Map<String, Object> getGetAppointProductAddrRequestEntityHeaderMap() {

		return super.getReqEntityMap();
	}

	/**
	 * @返回报文体Map报文格式
	 */
	public Map<String, Object> getGetAppointProductAddrRequestEntityBodyMap() {

		Map<String, Object> getAppointProductAddrRequestEntityBodyMap = new HashMap<String, Object>();
		if (super.isNotEmpty(this.nonceStr)) {
			// 随机字符串
			getAppointProductAddrRequestEntityBodyMap.put("nonceStr", this.nonceStr);
		}
		if (super.isNotEmpty(this.mchntNo)) {
			// 商户号
			getAppointProductAddrRequestEntityBodyMap.put("mchntNo", this.mchntNo);
		}
		if (super.isNotEmpty(this.custTokenId)) {
			// 客户唯一标识
			getAppointProductAddrRequestEntityBodyMap.put("custTokenId", this.custTokenId);
		}
		if (super.isNotEmpty(this.marketType)) {
			// 营销类型
			getAppointProductAddrRequestEntityBodyMap.put("marketType", this.marketType);
		}
		if (super.isNotEmpty(this.targetInterface)) {
			// 目标界面
			getAppointProductAddrRequestEntityBodyMap.put("targetInterface", this.targetInterface);
		}
		if (super.isNotEmpty(this.serviceJumpId)) {
			// 业务跳转ID
			getAppointProductAddrRequestEntityBodyMap.put("serviceJumpId", this.serviceJumpId);
		}
		if (super.isNotEmpty(this.dynamicParam)) {
			// 动态参数
			getAppointProductAddrRequestEntityBodyMap.put("dynamicParam", this.dynamicParam);
		}
		if (super.isNotEmpty(this.ori)) {
			// 来源渠道
			getAppointProductAddrRequestEntityBodyMap.put("ori", this.ori);
		}
		return getAppointProductAddrRequestEntityBodyMap;
	}

	/**
	 * @Map报文
	 */
	public void setGetAppointProductAddrRequestEntityMap(Map<String, Object> getAppointProductAddrRequestEntityMap) {

        this.setGetAppointProductAddrRequestEntityHeaderMap((Map<String, Object>) getAppointProductAddrRequestEntityMap.get("header"));
        this.setGetAppointProductAddrRequestEntityBodyMap((Map<String, Object>) getAppointProductAddrRequestEntityMap.get("body"));
	}

	/**
	 * @报文头Map报文
	 */
	public void setGetAppointProductAddrRequestEntityHeaderMap(Map<String, Object> getAppointProductAddrRequestEntityHeaderMap) {

        super.setReqEntityMap(getAppointProductAddrRequestEntityHeaderMap);
	}

	/**
	 * @报文体Map报文
	 */
	public void setGetAppointProductAddrRequestEntityBodyMap(Map<String, Object> getAppointProductAddrRequestEntityBodyMap) {

		// 随机字符串
		if (super.isNotEmpty(getAppointProductAddrRequestEntityBodyMap.get("nonceStr"))) {
			this.nonceStr = objToString(getAppointProductAddrRequestEntityBodyMap.get("nonceStr"));
		}

		// 商户号
		if (super.isNotEmpty(getAppointProductAddrRequestEntityBodyMap.get("mchntNo"))) {
			this.mchntNo = objToString(getAppointProductAddrRequestEntityBodyMap.get("mchntNo"));
		}

		// 客户唯一标识
		if (super.isNotEmpty(getAppointProductAddrRequestEntityBodyMap.get("custTokenId"))) {
			this.custTokenId = objToString(getAppointProductAddrRequestEntityBodyMap.get("custTokenId"));
		}

		// 营销类型
		if (super.isNotEmpty(getAppointProductAddrRequestEntityBodyMap.get("marketType"))) {
			this.marketType = objToString(getAppointProductAddrRequestEntityBodyMap.get("marketType"));
		}

		// 目标界面
		if (super.isNotEmpty(getAppointProductAddrRequestEntityBodyMap.get("targetInterface"))) {
			this.targetInterface = objToString(getAppointProductAddrRequestEntityBodyMap.get("targetInterface"));
		}

		// 业务跳转ID
		if (super.isNotEmpty(getAppointProductAddrRequestEntityBodyMap.get("serviceJumpId"))) {
			this.serviceJumpId = objToString(getAppointProductAddrRequestEntityBodyMap.get("serviceJumpId"));
		}

		// 动态参数
		if (super.isNotEmpty(getAppointProductAddrRequestEntityBodyMap.get("dynamicParam"))) {
			this.dynamicParam = objToString(getAppointProductAddrRequestEntityBodyMap.get("dynamicParam"));
		}

		// 来源渠道
		if (super.isNotEmpty(getAppointProductAddrRequestEntityBodyMap.get("ori"))) {
			this.ori = objToString(getAppointProductAddrRequestEntityBodyMap.get("ori"));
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
		if (this.isEmpty(this.marketType)) {
			super.setMessage("该请求参数marketType为空！");
			return false;
		}
		if (this.isEmpty(this.targetInterface)) {
			super.setMessage("该请求参数targetInterface为空！");
			return false;
		}
		if (this.isEmpty(this.serviceJumpId)) {
			super.setMessage("该请求参数serviceJumpId为空！");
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
		if (this.isNotEmpty(this.marketType) && this.marketType.length() > 1) {
			super.setMessage("该请求参数marketType:[" + this.marketType + "]超过规定最大长度（1位）！");
			return false;
		}
		if (this.isNotEmpty(this.targetInterface) && this.targetInterface.length() > 1) {
			super.setMessage("该请求参数targetInterface:[" + this.targetInterface + "]超过规定最大长度（1位）！");
			return false;
		}
		if (this.isNotEmpty(this.serviceJumpId) && this.serviceJumpId.length() > 10) {
			super.setMessage("该请求参数serviceJumpId:[" + this.serviceJumpId + "]超过规定最大长度（10位）！");
			return false;
		}
		if (this.isNotEmpty(this.dynamicParam) && this.dynamicParam.length() > 500) {
			super.setMessage("该请求参数dynamicParam:[" + this.dynamicParam + "]超过规定最大长度（500位）！");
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
		if(super.isNotEmpty(custTokenId)) {
			sb.append("&custTokenId=" + custTokenId);
		}
		if(super.isNotEmpty(dynamicParam)) {
			sb.append("&dynamicParam=" + dynamicParam);
		}
		if(super.isNotEmpty(marketType)) {
			sb.append("&marketType=" + marketType);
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
		if(super.isNotEmpty(serviceJumpId)) {
			sb.append("&serviceJumpId=" + serviceJumpId);
		}
		if(super.isNotEmpty(targetInterface)) {
			sb.append("&targetInterface=" + targetInterface);
		}
		String value = sb.toString();
		value = value.substring(1);
		return value;
	}

}
