package com.cn.lnrcc.mshop.entity.app.cust.applet;

import java.util.HashMap;
import java.util.Map;

import com.cn.lnrcc.mshop.entity.BaseReqEntity;
/** 获取本地渠道定期存款详情数据请求报文 */
public class GetLocalChannelRegularDepositParticularDataRequestEntity extends BaseReqEntity {

	/** 随机字符串 */
	private String nonceStr = null;

	/** 商户号 */
	private String mchntNo = null;

	/** 客户唯一标识 */
	private String custTokenId = null;

	/** 账户号唯一标识 */
	private String term_acct_no_token = null;

	/** 子账户序号唯一标识 */
	private String term_acct_serno_token = null;

	/** 安全校验标识 */
	private String secCheckIdent = null;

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
	 * @return 账户号唯一标识
	 */
	public String getTerm_acct_no_token() {
		return this.term_acct_no_token;
	}

	/**
	 * @param 账户号唯一标识
	 */
	public void setTerm_acct_no_token(String term_acct_no_token) {
		this.term_acct_no_token = term_acct_no_token;
	}

	/**
	 * @return 子账户序号唯一标识
	 */
	public String getTerm_acct_serno_token() {
		return this.term_acct_serno_token;
	}

	/**
	 * @param 子账户序号唯一标识
	 */
	public void setTerm_acct_serno_token(String term_acct_serno_token) {
		this.term_acct_serno_token = term_acct_serno_token;
	}

	/**
	 * @return 安全校验标识
	 */
	public String getSecCheckIdent() {
		return this.secCheckIdent;
	}

	/**
	 * @param 安全校验标识
	 */
	public void setSecCheckIdent(String secCheckIdent) {
		this.secCheckIdent = secCheckIdent;
	}

	/**
	 * 实例化接口
	 * @param mpParam 接收到的Map格式报文
	 */
	public static GetLocalChannelRegularDepositParticularDataRequestEntity getGetLocalChannelRegularDepositParticularDataRequestEntity(String appKey, Map<String, Object> mpParam) {
		GetLocalChannelRegularDepositParticularDataRequestEntity getLocalChannelRegularDepositParticularDataRequestEntity = new GetLocalChannelRegularDepositParticularDataRequestEntity();
		getLocalChannelRegularDepositParticularDataRequestEntity.setAppKey(appKey);
		getLocalChannelRegularDepositParticularDataRequestEntity.setGetLocalChannelRegularDepositParticularDataRequestEntityMap(mpParam);
		return getLocalChannelRegularDepositParticularDataRequestEntity;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getGetLocalChannelRegularDepositParticularDataRequestEntityMap() {

		Map<String, Object> getLocalChannelRegularDepositParticularDataRequestEntityMap = new HashMap<String, Object>();
		getLocalChannelRegularDepositParticularDataRequestEntityMap.put("header", this.getGetLocalChannelRegularDepositParticularDataRequestEntityHeaderMap());
		getLocalChannelRegularDepositParticularDataRequestEntityMap.put("body", this.getGetLocalChannelRegularDepositParticularDataRequestEntityBodyMap());
		return getLocalChannelRegularDepositParticularDataRequestEntityMap;
	}

	/**
	 * @返回报文头Map报文格式
	 */
	public Map<String, Object> getGetLocalChannelRegularDepositParticularDataRequestEntityHeaderMap() {

		return super.getReqEntityMap();
	}

	/**
	 * @返回报文体Map报文格式
	 */
	public Map<String, Object> getGetLocalChannelRegularDepositParticularDataRequestEntityBodyMap() {

		Map<String, Object> getLocalChannelRegularDepositParticularDataRequestEntityBodyMap = new HashMap<String, Object>();
		if (super.isNotEmpty(this.nonceStr)) {
			// 随机字符串
			getLocalChannelRegularDepositParticularDataRequestEntityBodyMap.put("nonceStr", this.nonceStr);
		}
		if (super.isNotEmpty(this.mchntNo)) {
			// 商户号
			getLocalChannelRegularDepositParticularDataRequestEntityBodyMap.put("mchntNo", this.mchntNo);
		}
		if (super.isNotEmpty(this.custTokenId)) {
			// 客户唯一标识
			getLocalChannelRegularDepositParticularDataRequestEntityBodyMap.put("custTokenId", this.custTokenId);
		}
		if (super.isNotEmpty(this.term_acct_no_token)) {
			// 账户号唯一标识
			getLocalChannelRegularDepositParticularDataRequestEntityBodyMap.put("term_acct_no_token", this.term_acct_no_token);
		}
		if (super.isNotEmpty(this.term_acct_serno_token)) {
			// 子账户序号唯一标识
			getLocalChannelRegularDepositParticularDataRequestEntityBodyMap.put("term_acct_serno_token", this.term_acct_serno_token);
		}
		if (super.isNotEmpty(this.secCheckIdent)) {
			// 安全校验标识
			getLocalChannelRegularDepositParticularDataRequestEntityBodyMap.put("secCheckIdent", this.secCheckIdent);
		}
		return getLocalChannelRegularDepositParticularDataRequestEntityBodyMap;
	}

	/**
	 * @Map报文
	 */
	public void setGetLocalChannelRegularDepositParticularDataRequestEntityMap(Map<String, Object> getLocalChannelRegularDepositParticularDataRequestEntityMap) {

        this.setGetLocalChannelRegularDepositParticularDataRequestEntityHeaderMap((Map<String, Object>) getLocalChannelRegularDepositParticularDataRequestEntityMap.get("header"));
        this.setGetLocalChannelRegularDepositParticularDataRequestEntityBodyMap((Map<String, Object>) getLocalChannelRegularDepositParticularDataRequestEntityMap.get("body"));
	}

	/**
	 * @报文头Map报文
	 */
	public void setGetLocalChannelRegularDepositParticularDataRequestEntityHeaderMap(Map<String, Object> getLocalChannelRegularDepositParticularDataRequestEntityHeaderMap) {

        super.setReqEntityMap(getLocalChannelRegularDepositParticularDataRequestEntityHeaderMap);
	}

	/**
	 * @报文体Map报文
	 */
	public void setGetLocalChannelRegularDepositParticularDataRequestEntityBodyMap(Map<String, Object> getLocalChannelRegularDepositParticularDataRequestEntityBodyMap) {

		// 随机字符串
		if (super.isNotEmpty(getLocalChannelRegularDepositParticularDataRequestEntityBodyMap.get("nonceStr"))) {
			this.nonceStr = objToString(getLocalChannelRegularDepositParticularDataRequestEntityBodyMap.get("nonceStr"));
		}

		// 商户号
		if (super.isNotEmpty(getLocalChannelRegularDepositParticularDataRequestEntityBodyMap.get("mchntNo"))) {
			this.mchntNo = objToString(getLocalChannelRegularDepositParticularDataRequestEntityBodyMap.get("mchntNo"));
		}

		// 客户唯一标识
		if (super.isNotEmpty(getLocalChannelRegularDepositParticularDataRequestEntityBodyMap.get("custTokenId"))) {
			this.custTokenId = objToString(getLocalChannelRegularDepositParticularDataRequestEntityBodyMap.get("custTokenId"));
		}

		// 账户号唯一标识
		if (super.isNotEmpty(getLocalChannelRegularDepositParticularDataRequestEntityBodyMap.get("term_acct_no_token"))) {
			this.term_acct_no_token = objToString(getLocalChannelRegularDepositParticularDataRequestEntityBodyMap.get("term_acct_no_token"));
		}

		// 子账户序号唯一标识
		if (super.isNotEmpty(getLocalChannelRegularDepositParticularDataRequestEntityBodyMap.get("term_acct_serno_token"))) {
			this.term_acct_serno_token = objToString(getLocalChannelRegularDepositParticularDataRequestEntityBodyMap.get("term_acct_serno_token"));
		}

		// 安全校验标识
		if (super.isNotEmpty(getLocalChannelRegularDepositParticularDataRequestEntityBodyMap.get("secCheckIdent"))) {
			this.secCheckIdent = objToString(getLocalChannelRegularDepositParticularDataRequestEntityBodyMap.get("secCheckIdent"));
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
		if (this.isEmpty(this.term_acct_no_token)) {
			super.setMessage("该请求参数term_acct_no_token为空！");
			return false;
		}
		if (this.isEmpty(this.term_acct_serno_token)) {
			super.setMessage("该请求参数term_acct_serno_token为空！");
			return false;
		}
		if (this.isEmpty(this.secCheckIdent)) {
			super.setMessage("该请求参数secCheckIdent为空！");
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
		if (this.isNotEmpty(this.term_acct_no_token) && this.term_acct_no_token.length() > 50) {
			super.setMessage("该请求参数term_acct_no_token:[" + this.term_acct_no_token + "]超过规定最大长度（50位）！");
			return false;
		}
		if (this.isNotEmpty(this.term_acct_serno_token) && this.term_acct_serno_token.length() > 50) {
			super.setMessage("该请求参数term_acct_serno_token:[" + this.term_acct_serno_token + "]超过规定最大长度（50位）！");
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
		if(super.isNotEmpty(secCheckIdent)) {
			sb.append("&secCheckIdent=" + secCheckIdent);
		}
		if(super.isNotEmpty(term_acct_no_token)) {
			sb.append("&term_acct_no_token=" + term_acct_no_token);
		}
		if(super.isNotEmpty(term_acct_serno_token)) {
			sb.append("&term_acct_serno_token=" + term_acct_serno_token);
		}
		String value = sb.toString();
		value = value.substring(1);
		return value;
	}

}
