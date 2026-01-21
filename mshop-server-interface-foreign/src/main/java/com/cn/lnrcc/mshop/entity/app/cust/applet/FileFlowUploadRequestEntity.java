package com.cn.lnrcc.mshop.entity.app.cust.applet;

import java.util.HashMap;
import java.util.Map;

import com.cn.lnrcc.mshop.entity.BaseReqEntity;
/** 文件流上传请求报文 */
public class FileFlowUploadRequestEntity extends BaseReqEntity {

	/** 随机字符串 */
	private String nonceStr = null;

	/** 商户号 */
	private String mchntNo = null;

	/** 客户唯一标识 */
	private String custTokenId = null;

	/** 文件格式 */
	private String fileFormat = null;

	/** 客户昵称 */
	private String custNicknm = null;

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
	 * @return 文件格式
	 */
	public String getFileFormat() {
		return this.fileFormat;
	}

	/**
	 * @param 文件格式
	 */
	public void setFileFormat(String fileFormat) {
		this.fileFormat = fileFormat;
	}

	/**
	 * @return 客户昵称
	 */
	public String getCustNicknm() {
		return this.custNicknm;
	}

	/**
	 * @param 客户昵称
	 */
	public void setCustNicknm(String custNicknm) {
		this.custNicknm = custNicknm;
	}

	/**
	 * 实例化接口
	 * @param mpParam 接收到的Map格式报文
	 */
	public static FileFlowUploadRequestEntity getFileFlowUploadRequestEntity(String appKey, Map<String, Object> mpParam) {
		FileFlowUploadRequestEntity fileFlowUploadRequestEntity = new FileFlowUploadRequestEntity();
		fileFlowUploadRequestEntity.setAppKey(appKey);
		fileFlowUploadRequestEntity.setFileFlowUploadRequestEntityMap(mpParam);
		return fileFlowUploadRequestEntity;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getFileFlowUploadRequestEntityMap() {

		Map<String, Object> fileFlowUploadRequestEntityMap = new HashMap<String, Object>();
		fileFlowUploadRequestEntityMap.put("header", this.getFileFlowUploadRequestEntityHeaderMap());
		fileFlowUploadRequestEntityMap.put("body", this.getFileFlowUploadRequestEntityBodyMap());
		return fileFlowUploadRequestEntityMap;
	}

	/**
	 * @返回报文头Map报文格式
	 */
	public Map<String, Object> getFileFlowUploadRequestEntityHeaderMap() {

		return super.getReqEntityMap();
	}

	/**
	 * @返回报文体Map报文格式
	 */
	public Map<String, Object> getFileFlowUploadRequestEntityBodyMap() {

		Map<String, Object> fileFlowUploadRequestEntityBodyMap = new HashMap<String, Object>();
		if (super.isNotEmpty(this.nonceStr)) {
			// 随机字符串
			fileFlowUploadRequestEntityBodyMap.put("nonceStr", this.nonceStr);
		}
		if (super.isNotEmpty(this.mchntNo)) {
			// 商户号
			fileFlowUploadRequestEntityBodyMap.put("mchntNo", this.mchntNo);
		}
		if (super.isNotEmpty(this.custTokenId)) {
			// 客户唯一标识
			fileFlowUploadRequestEntityBodyMap.put("custTokenId", this.custTokenId);
		}
		if (super.isNotEmpty(this.fileFormat)) {
			// 文件格式
			fileFlowUploadRequestEntityBodyMap.put("fileFormat", this.fileFormat);
		}
		if (super.isNotEmpty(this.custNicknm)) {
			// 客户昵称
			fileFlowUploadRequestEntityBodyMap.put("custNicknm", this.custNicknm);
		}
		return fileFlowUploadRequestEntityBodyMap;
	}

	/**
	 * @Map报文
	 */
	public void setFileFlowUploadRequestEntityMap(Map<String, Object> fileFlowUploadRequestEntityMap) {

        this.setFileFlowUploadRequestEntityHeaderMap((Map<String, Object>) fileFlowUploadRequestEntityMap.get("header"));
        this.setFileFlowUploadRequestEntityBodyMap((Map<String, Object>) fileFlowUploadRequestEntityMap.get("body"));
	}

	/**
	 * @报文头Map报文
	 */
	public void setFileFlowUploadRequestEntityHeaderMap(Map<String, Object> fileFlowUploadRequestEntityHeaderMap) {

        super.setReqEntityMap(fileFlowUploadRequestEntityHeaderMap);
	}

	/**
	 * @报文体Map报文
	 */
	public void setFileFlowUploadRequestEntityBodyMap(Map<String, Object> fileFlowUploadRequestEntityBodyMap) {

		// 随机字符串
		if (super.isNotEmpty(fileFlowUploadRequestEntityBodyMap.get("nonceStr"))) {
			this.nonceStr = objToString(fileFlowUploadRequestEntityBodyMap.get("nonceStr"));
		}

		// 商户号
		if (super.isNotEmpty(fileFlowUploadRequestEntityBodyMap.get("mchntNo"))) {
			this.mchntNo = objToString(fileFlowUploadRequestEntityBodyMap.get("mchntNo"));
		}

		// 客户唯一标识
		if (super.isNotEmpty(fileFlowUploadRequestEntityBodyMap.get("custTokenId"))) {
			this.custTokenId = objToString(fileFlowUploadRequestEntityBodyMap.get("custTokenId"));
		}

		// 文件格式
		if (super.isNotEmpty(fileFlowUploadRequestEntityBodyMap.get("fileFormat"))) {
			this.fileFormat = objToString(fileFlowUploadRequestEntityBodyMap.get("fileFormat"));
		}

		// 客户昵称
		if (super.isNotEmpty(fileFlowUploadRequestEntityBodyMap.get("custNicknm"))) {
			this.custNicknm = objToString(fileFlowUploadRequestEntityBodyMap.get("custNicknm"));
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
		if (this.isEmpty(this.fileFormat)) {
			super.setMessage("该请求参数fileFormat为空！");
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
		if (this.isNotEmpty(this.fileFormat) && this.fileFormat.length() > 32) {
			super.setMessage("该请求参数fileFormat:[" + this.fileFormat + "]超过规定最大长度（32位）！");
			return false;
		}
		if (this.isNotEmpty(this.custNicknm) && this.custNicknm.length() > 32) {
			super.setMessage("该请求参数custNicknm:[" + this.custNicknm + "]超过规定最大长度（32位）！");
			return false;
		}
		return true;
	}

	public String toString() {
		StringBuilder sb = new StringBuilder();
		if(super.isNotEmpty(custNicknm)) {
			sb.append("&custNicknm=" + custNicknm);
		}
		if(super.isNotEmpty(custTokenId)) {
			sb.append("&custTokenId=" + custTokenId);
		}
		if(super.isNotEmpty(fileFormat)) {
			sb.append("&fileFormat=" + fileFormat);
		}
		if(super.isNotEmpty(mchntNo)) {
			sb.append("&mchntNo=" + mchntNo);
		}
		if(super.isNotEmpty(nonceStr)) {
			sb.append("&nonceStr=" + nonceStr);
		}
		String value = sb.toString();
		value = value.substring(1);
		return value;
	}

}
