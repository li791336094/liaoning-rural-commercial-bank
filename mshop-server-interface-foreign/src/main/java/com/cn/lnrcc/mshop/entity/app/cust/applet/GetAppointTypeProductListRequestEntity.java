package com.cn.lnrcc.mshop.entity.app.cust.applet;

import java.util.HashMap;
import java.util.Map;

import com.cn.lnrcc.mshop.entity.BaseReqEntity;
/** 获取指定类别产品列表请求报文 */
public class GetAppointTypeProductListRequestEntity extends BaseReqEntity {

	/** 随机字符串 */
	private String nonceStr = null;

	/** 商户号 */
	private String mchntNo = null;

	/** 客户唯一标识 */
	private String custTokenId = null;

	/** 业务跳转ID */
	private String serviceJumpId = null;

	/** 来源渠道 */
	private String ori = null;

	/** 起始存期 */
	private String periodbeg = null;

	/** 终止存期 */
	private String periodend = null;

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
	 * @return 起始存期
	 */
	public String getPeriodbeg() {
		return this.periodbeg;
	}

	/**
	 * @param 起始存期
	 */
	public void setPeriodbeg(String periodbeg) {
		this.periodbeg = periodbeg;
	}

	/**
	 * @return 终止存期
	 */
	public String getPeriodend() {
		return this.periodend;
	}

	/**
	 * @param 终止存期
	 */
	public void setPeriodend(String periodend) {
		this.periodend = periodend;
	}

	/**
	 * 实例化接口
	 * @param mpParam 接收到的Map格式报文
	 */
	public static GetAppointTypeProductListRequestEntity getGetAppointTypeProductListRequestEntity(String appKey, Map<String, Object> mpParam) {
		GetAppointTypeProductListRequestEntity getAppointTypeProductListRequestEntity = new GetAppointTypeProductListRequestEntity();
		getAppointTypeProductListRequestEntity.setAppKey(appKey);
		getAppointTypeProductListRequestEntity.setGetAppointTypeProductListRequestEntityMap(mpParam);
		return getAppointTypeProductListRequestEntity;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getGetAppointTypeProductListRequestEntityMap() {

		Map<String, Object> getAppointTypeProductListRequestEntityMap = new HashMap<String, Object>();
		getAppointTypeProductListRequestEntityMap.put("header", this.getGetAppointTypeProductListRequestEntityHeaderMap());
		getAppointTypeProductListRequestEntityMap.put("body", this.getGetAppointTypeProductListRequestEntityBodyMap());
		return getAppointTypeProductListRequestEntityMap;
	}

	/**
	 * @返回报文头Map报文格式
	 */
	public Map<String, Object> getGetAppointTypeProductListRequestEntityHeaderMap() {

		return super.getReqEntityMap();
	}

	/**
	 * @返回报文体Map报文格式
	 */
	public Map<String, Object> getGetAppointTypeProductListRequestEntityBodyMap() {

		Map<String, Object> getAppointTypeProductListRequestEntityBodyMap = new HashMap<String, Object>();
		if (super.isNotEmpty(this.nonceStr)) {
			// 随机字符串
			getAppointTypeProductListRequestEntityBodyMap.put("nonceStr", this.nonceStr);
		}
		if (super.isNotEmpty(this.mchntNo)) {
			// 商户号
			getAppointTypeProductListRequestEntityBodyMap.put("mchntNo", this.mchntNo);
		}
		if (super.isNotEmpty(this.custTokenId)) {
			// 客户唯一标识
			getAppointTypeProductListRequestEntityBodyMap.put("custTokenId", this.custTokenId);
		}
		if (super.isNotEmpty(this.serviceJumpId)) {
			// 业务跳转ID
			getAppointTypeProductListRequestEntityBodyMap.put("serviceJumpId", this.serviceJumpId);
		}
		if (super.isNotEmpty(this.ori)) {
			// 来源渠道
			getAppointTypeProductListRequestEntityBodyMap.put("ori", this.ori);
		}
		if (super.isNotEmpty(this.periodbeg)) {
			// 起始存期
			getAppointTypeProductListRequestEntityBodyMap.put("periodbeg", this.periodbeg);
		}
		if (super.isNotEmpty(this.periodend)) {
			// 终止存期
			getAppointTypeProductListRequestEntityBodyMap.put("periodend", this.periodend);
		}
		return getAppointTypeProductListRequestEntityBodyMap;
	}

	/**
	 * @Map报文
	 */
	public void setGetAppointTypeProductListRequestEntityMap(Map<String, Object> getAppointTypeProductListRequestEntityMap) {

        this.setGetAppointTypeProductListRequestEntityHeaderMap((Map<String, Object>) getAppointTypeProductListRequestEntityMap.get("header"));
        this.setGetAppointTypeProductListRequestEntityBodyMap((Map<String, Object>) getAppointTypeProductListRequestEntityMap.get("body"));
	}

	/**
	 * @报文头Map报文
	 */
	public void setGetAppointTypeProductListRequestEntityHeaderMap(Map<String, Object> getAppointTypeProductListRequestEntityHeaderMap) {

        super.setReqEntityMap(getAppointTypeProductListRequestEntityHeaderMap);
	}

	/**
	 * @报文体Map报文
	 */
	public void setGetAppointTypeProductListRequestEntityBodyMap(Map<String, Object> getAppointTypeProductListRequestEntityBodyMap) {

		// 随机字符串
		if (super.isNotEmpty(getAppointTypeProductListRequestEntityBodyMap.get("nonceStr"))) {
			this.nonceStr = objToString(getAppointTypeProductListRequestEntityBodyMap.get("nonceStr"));
		}

		// 商户号
		if (super.isNotEmpty(getAppointTypeProductListRequestEntityBodyMap.get("mchntNo"))) {
			this.mchntNo = objToString(getAppointTypeProductListRequestEntityBodyMap.get("mchntNo"));
		}

		// 客户唯一标识
		if (super.isNotEmpty(getAppointTypeProductListRequestEntityBodyMap.get("custTokenId"))) {
			this.custTokenId = objToString(getAppointTypeProductListRequestEntityBodyMap.get("custTokenId"));
		}

		// 业务跳转ID
		if (super.isNotEmpty(getAppointTypeProductListRequestEntityBodyMap.get("serviceJumpId"))) {
			this.serviceJumpId = objToString(getAppointTypeProductListRequestEntityBodyMap.get("serviceJumpId"));
		}

		// 来源渠道
		if (super.isNotEmpty(getAppointTypeProductListRequestEntityBodyMap.get("ori"))) {
			this.ori = objToString(getAppointTypeProductListRequestEntityBodyMap.get("ori"));
		}

		// 起始存期
		if (super.isNotEmpty(getAppointTypeProductListRequestEntityBodyMap.get("periodbeg"))) {
			this.periodbeg = objToString(getAppointTypeProductListRequestEntityBodyMap.get("periodbeg"));
		}

		// 终止存期
		if (super.isNotEmpty(getAppointTypeProductListRequestEntityBodyMap.get("periodend"))) {
			this.periodend = objToString(getAppointTypeProductListRequestEntityBodyMap.get("periodend"));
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
		if (this.isNotEmpty(this.serviceJumpId) && this.serviceJumpId.length() > 4) {
			super.setMessage("该请求参数serviceJumpId:[" + this.serviceJumpId + "]超过规定最大长度（4位）！");
			return false;
		}
		if (this.isNotEmpty(this.ori) && this.ori.length() > 10) {
			super.setMessage("该请求参数ori:[" + this.ori + "]超过规定最大长度（10位）！");
			return false;
		}
		if (this.isNotEmpty(this.periodbeg) && this.periodbeg.length() > 10) {
			super.setMessage("该请求参数periodbeg:[" + this.periodbeg + "]超过规定最大长度（10位）！");
			return false;
		}
		if (this.isNotEmpty(this.periodend) && this.periodend.length() > 10) {
			super.setMessage("该请求参数periodend:[" + this.periodend + "]超过规定最大长度（10位）！");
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
		if(super.isNotEmpty(ori)) {
			sb.append("&ori=" + ori);
		}
		if(super.isNotEmpty(periodbeg)) {
			sb.append("&periodbeg=" + periodbeg);
		}
		if(super.isNotEmpty(periodend)) {
			sb.append("&periodend=" + periodend);
		}
		if(super.isNotEmpty(serviceJumpId)) {
			sb.append("&serviceJumpId=" + serviceJumpId);
		}
		String value = sb.toString();
		value = value.substring(1);
		return value;
	}

}
