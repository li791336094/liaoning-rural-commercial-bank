package com.cn.lnrcc.mshop.entity.app.cust.applet;

import java.util.HashMap;
import java.util.Map;

import com.cn.lnrcc.mshop.entity.BaseReqEntity;
/** 远程银行会话信息请求报文 */
public class RemoteBankSessionInfoRequestEntity extends BaseReqEntity {

	/** 随机字符串 */
	private String nonceStr = null;

	/** 商户号 */
	private String mchntNo = null;

	/** 客户唯一标识 */
	private String custTokenId = null;

	/** 会话ID */
	private String mMID = null;

	/** 会话日期 */
	private String mMDATE = null;

	/** 用户IP */
	private String uSERIP = null;

	/** 用户MAC */
	private String uSERMAC = null;

	/** 柜员号 */
	private String uSERNUM = null;

	/** 机构号 */
	private String bRANHNO = null;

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
	 * @return 会话ID
	 */
	public String getMMID() {
		return this.mMID;
	}

	/**
	 * @param 会话ID
	 */
	public void setMMID(String mMID) {
		this.mMID = mMID;
	}

	/**
	 * @return 会话日期
	 */
	public String getMMDATE() {
		return this.mMDATE;
	}

	/**
	 * @param 会话日期
	 */
	public void setMMDATE(String mMDATE) {
		this.mMDATE = mMDATE;
	}

	/**
	 * @return 用户IP
	 */
	public String getUSERIP() {
		return this.uSERIP;
	}

	/**
	 * @param 用户IP
	 */
	public void setUSERIP(String uSERIP) {
		this.uSERIP = uSERIP;
	}

	/**
	 * @return 用户MAC
	 */
	public String getUSERMAC() {
		return this.uSERMAC;
	}

	/**
	 * @param 用户MAC
	 */
	public void setUSERMAC(String uSERMAC) {
		this.uSERMAC = uSERMAC;
	}

	/**
	 * @return 柜员号
	 */
	public String getUSERNUM() {
		return this.uSERNUM;
	}

	/**
	 * @param 柜员号
	 */
	public void setUSERNUM(String uSERNUM) {
		this.uSERNUM = uSERNUM;
	}

	/**
	 * @return 机构号
	 */
	public String getBRANHNO() {
		return this.bRANHNO;
	}

	/**
	 * @param 机构号
	 */
	public void setBRANHNO(String bRANHNO) {
		this.bRANHNO = bRANHNO;
	}

	/**
	 * 实例化接口
	 * @param mpParam 接收到的Map格式报文
	 */
	public static RemoteBankSessionInfoRequestEntity getRemoteBankSessionInfoRequestEntity(String appKey, Map<String, Object> mpParam) {
		RemoteBankSessionInfoRequestEntity remoteBankSessionInfoRequestEntity = new RemoteBankSessionInfoRequestEntity();
		remoteBankSessionInfoRequestEntity.setAppKey(appKey);
		remoteBankSessionInfoRequestEntity.setRemoteBankSessionInfoRequestEntityMap(mpParam);
		return remoteBankSessionInfoRequestEntity;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getRemoteBankSessionInfoRequestEntityMap() {

		Map<String, Object> remoteBankSessionInfoRequestEntityMap = new HashMap<String, Object>();
		remoteBankSessionInfoRequestEntityMap.put("header", this.getRemoteBankSessionInfoRequestEntityHeaderMap());
		remoteBankSessionInfoRequestEntityMap.put("body", this.getRemoteBankSessionInfoRequestEntityBodyMap());
		return remoteBankSessionInfoRequestEntityMap;
	}

	/**
	 * @返回报文头Map报文格式
	 */
	public Map<String, Object> getRemoteBankSessionInfoRequestEntityHeaderMap() {

		return super.getReqEntityMap();
	}

	/**
	 * @返回报文体Map报文格式
	 */
	public Map<String, Object> getRemoteBankSessionInfoRequestEntityBodyMap() {

		Map<String, Object> remoteBankSessionInfoRequestEntityBodyMap = new HashMap<String, Object>();
		if (super.isNotEmpty(this.nonceStr)) {
			// 随机字符串
			remoteBankSessionInfoRequestEntityBodyMap.put("nonceStr", this.nonceStr);
		}
		if (super.isNotEmpty(this.mchntNo)) {
			// 商户号
			remoteBankSessionInfoRequestEntityBodyMap.put("mchntNo", this.mchntNo);
		}
		if (super.isNotEmpty(this.custTokenId)) {
			// 客户唯一标识
			remoteBankSessionInfoRequestEntityBodyMap.put("custTokenId", this.custTokenId);
		}
		if (super.isNotEmpty(this.mMID)) {
			// 会话ID
			remoteBankSessionInfoRequestEntityBodyMap.put("mMID", this.mMID);
		}
		if (super.isNotEmpty(this.mMDATE)) {
			// 会话日期
			remoteBankSessionInfoRequestEntityBodyMap.put("mMDATE", this.mMDATE);
		}
		if (super.isNotEmpty(this.uSERIP)) {
			// 用户IP
			remoteBankSessionInfoRequestEntityBodyMap.put("uSERIP", this.uSERIP);
		}
		if (super.isNotEmpty(this.uSERMAC)) {
			// 用户MAC
			remoteBankSessionInfoRequestEntityBodyMap.put("uSERMAC", this.uSERMAC);
		}
		if (super.isNotEmpty(this.uSERNUM)) {
			// 柜员号
			remoteBankSessionInfoRequestEntityBodyMap.put("uSERNUM", this.uSERNUM);
		}
		if (super.isNotEmpty(this.bRANHNO)) {
			// 机构号
			remoteBankSessionInfoRequestEntityBodyMap.put("bRANHNO", this.bRANHNO);
		}
		return remoteBankSessionInfoRequestEntityBodyMap;
	}

	/**
	 * @Map报文
	 */
	public void setRemoteBankSessionInfoRequestEntityMap(Map<String, Object> remoteBankSessionInfoRequestEntityMap) {

        this.setRemoteBankSessionInfoRequestEntityHeaderMap((Map<String, Object>) remoteBankSessionInfoRequestEntityMap.get("header"));
        this.setRemoteBankSessionInfoRequestEntityBodyMap((Map<String, Object>) remoteBankSessionInfoRequestEntityMap.get("body"));
	}

	/**
	 * @报文头Map报文
	 */
	public void setRemoteBankSessionInfoRequestEntityHeaderMap(Map<String, Object> remoteBankSessionInfoRequestEntityHeaderMap) {

        super.setReqEntityMap(remoteBankSessionInfoRequestEntityHeaderMap);
	}

	/**
	 * @报文体Map报文
	 */
	public void setRemoteBankSessionInfoRequestEntityBodyMap(Map<String, Object> remoteBankSessionInfoRequestEntityBodyMap) {

		// 随机字符串
		if (super.isNotEmpty(remoteBankSessionInfoRequestEntityBodyMap.get("nonceStr"))) {
			this.nonceStr = objToString(remoteBankSessionInfoRequestEntityBodyMap.get("nonceStr"));
		}

		// 商户号
		if (super.isNotEmpty(remoteBankSessionInfoRequestEntityBodyMap.get("mchntNo"))) {
			this.mchntNo = objToString(remoteBankSessionInfoRequestEntityBodyMap.get("mchntNo"));
		}

		// 客户唯一标识
		if (super.isNotEmpty(remoteBankSessionInfoRequestEntityBodyMap.get("custTokenId"))) {
			this.custTokenId = objToString(remoteBankSessionInfoRequestEntityBodyMap.get("custTokenId"));
		}

		// 会话ID
		if (super.isNotEmpty(remoteBankSessionInfoRequestEntityBodyMap.get("mMID"))) {
			this.mMID = objToString(remoteBankSessionInfoRequestEntityBodyMap.get("mMID"));
		}

		// 会话日期
		if (super.isNotEmpty(remoteBankSessionInfoRequestEntityBodyMap.get("mMDATE"))) {
			this.mMDATE = objToString(remoteBankSessionInfoRequestEntityBodyMap.get("mMDATE"));
		}

		// 用户IP
		if (super.isNotEmpty(remoteBankSessionInfoRequestEntityBodyMap.get("uSERIP"))) {
			this.uSERIP = objToString(remoteBankSessionInfoRequestEntityBodyMap.get("uSERIP"));
		}

		// 用户MAC
		if (super.isNotEmpty(remoteBankSessionInfoRequestEntityBodyMap.get("uSERMAC"))) {
			this.uSERMAC = objToString(remoteBankSessionInfoRequestEntityBodyMap.get("uSERMAC"));
		}

		// 柜员号
		if (super.isNotEmpty(remoteBankSessionInfoRequestEntityBodyMap.get("uSERNUM"))) {
			this.uSERNUM = objToString(remoteBankSessionInfoRequestEntityBodyMap.get("uSERNUM"));
		}

		// 机构号
		if (super.isNotEmpty(remoteBankSessionInfoRequestEntityBodyMap.get("bRANHNO"))) {
			this.bRANHNO = objToString(remoteBankSessionInfoRequestEntityBodyMap.get("bRANHNO"));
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
		if (this.isNotEmpty(this.mMID) && this.mMID.length() > 40) {
			super.setMessage("该请求参数mMID:[" + this.mMID + "]超过规定最大长度（40位）！");
			return false;
		}
		if (this.isNotEmpty(this.mMDATE) && this.mMDATE.length() > 15) {
			super.setMessage("该请求参数mMDATE:[" + this.mMDATE + "]超过规定最大长度（15位）！");
			return false;
		}
		if (this.isNotEmpty(this.uSERIP) && this.uSERIP.length() > 20) {
			super.setMessage("该请求参数uSERIP:[" + this.uSERIP + "]超过规定最大长度（20位）！");
			return false;
		}
		if (this.isNotEmpty(this.uSERMAC) && this.uSERMAC.length() > 20) {
			super.setMessage("该请求参数uSERMAC:[" + this.uSERMAC + "]超过规定最大长度（20位）！");
			return false;
		}
		if (this.isNotEmpty(this.uSERNUM) && this.uSERNUM.length() > 10) {
			super.setMessage("该请求参数uSERNUM:[" + this.uSERNUM + "]超过规定最大长度（10位）！");
			return false;
		}
		if (this.isNotEmpty(this.bRANHNO) && this.bRANHNO.length() > 15) {
			super.setMessage("该请求参数bRANHNO:[" + this.bRANHNO + "]超过规定最大长度（15位）！");
			return false;
		}
		return true;
	}

	public String toString() {
		StringBuilder sb = new StringBuilder();
		if(super.isNotEmpty(bRANHNO)) {
			sb.append("&bRANHNO=" + bRANHNO);
		}
		if(super.isNotEmpty(custTokenId)) {
			sb.append("&custTokenId=" + custTokenId);
		}
		if(super.isNotEmpty(mMDATE)) {
			sb.append("&mMDATE=" + mMDATE);
		}
		if(super.isNotEmpty(mMID)) {
			sb.append("&mMID=" + mMID);
		}
		if(super.isNotEmpty(mchntNo)) {
			sb.append("&mchntNo=" + mchntNo);
		}
		if(super.isNotEmpty(nonceStr)) {
			sb.append("&nonceStr=" + nonceStr);
		}
		if(super.isNotEmpty(uSERIP)) {
			sb.append("&uSERIP=" + uSERIP);
		}
		if(super.isNotEmpty(uSERMAC)) {
			sb.append("&uSERMAC=" + uSERMAC);
		}
		if(super.isNotEmpty(uSERNUM)) {
			sb.append("&uSERNUM=" + uSERNUM);
		}
		String value = sb.toString();
		value = value.substring(1);
		return value;
	}

}
