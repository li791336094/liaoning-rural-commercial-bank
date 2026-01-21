package com.cn.lnrcc.mshop.entity.app.cust.applet;

import java.util.HashMap;
import java.util.Map;

import com.cn.lnrcc.mshop.entity.BaseReqEntity;
/** ORC识别预约请求报文 */
public class ORCDistSubsRequestEntity extends BaseReqEntity {

	/** 随机字符串 */
	private String nonceStr = null;

	/** 商户号 */
	private String mchntNo = null;

	/** 客户唯一标识 */
	private String custTokenId = null;

	/** 文件类型 */
	private String fileType = null;

	/** 文件名称 */
	private String fileName = null;

	/** 文件格式 */
	private String fileFormat = null;

	/** 文件数据流 */
	private String fileDataFlow = null;

	/** 设备唯一标识 */
	private String deviceUniqueIdent = null;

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
	 * @return 文件类型
	 */
	public String getFileType() {
		return this.fileType;
	}

	/**
	 * @return 文件名称
	 */
	public String getFileName() {
		return this.fileName;
	}

	/**
	 * @return 文件格式
	 */
	public String getFileFormat() {
		return this.fileFormat;
	}

	/**
	 * @return 文件数据流
	 */
	public String getFileDataFlow() {
		return this.fileDataFlow;
	}

	/**
	 * @return 设备唯一标识
	 */
	public String getDeviceUniqueIdent() {
		return this.deviceUniqueIdent;
	}

	/**
	 * @param 设备唯一标识
	 */
	public void setDeviceUniqueIdent(String deviceUniqueIdent) {
		this.deviceUniqueIdent = deviceUniqueIdent;
	}

	/**
	 * 实例化接口
	 * @param mpParam 接收到的Map格式报文
	 */
	public static ORCDistSubsRequestEntity getORCDistSubsRequestEntity(String appKey, Map<String, Object> mpParam) {
		ORCDistSubsRequestEntity oRCDistSubsRequestEntity = new ORCDistSubsRequestEntity();
		oRCDistSubsRequestEntity.setAppKey(appKey);
		oRCDistSubsRequestEntity.setORCDistSubsRequestEntityMap(mpParam);
		return oRCDistSubsRequestEntity;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getORCDistSubsRequestEntityMap() {

		Map<String, Object> oRCDistSubsRequestEntityMap = new HashMap<String, Object>();
		oRCDistSubsRequestEntityMap.put("header", this.getORCDistSubsRequestEntityHeaderMap());
		oRCDistSubsRequestEntityMap.put("body", this.getORCDistSubsRequestEntityBodyMap());
		return oRCDistSubsRequestEntityMap;
	}

	/**
	 * @返回报文头Map报文格式
	 */
	public Map<String, Object> getORCDistSubsRequestEntityHeaderMap() {

		return super.getReqEntityMap();
	}

	/**
	 * @返回报文体Map报文格式
	 */
	public Map<String, Object> getORCDistSubsRequestEntityBodyMap() {

		Map<String, Object> oRCDistSubsRequestEntityBodyMap = new HashMap<String, Object>();
		if (super.isNotEmpty(this.nonceStr)) {
			// 随机字符串
			oRCDistSubsRequestEntityBodyMap.put("nonceStr", this.nonceStr);
		}
		if (super.isNotEmpty(this.mchntNo)) {
			// 商户号
			oRCDistSubsRequestEntityBodyMap.put("mchntNo", this.mchntNo);
		}
		if (super.isNotEmpty(this.custTokenId)) {
			// 客户唯一标识
			oRCDistSubsRequestEntityBodyMap.put("custTokenId", this.custTokenId);
		}
		if (super.isNotEmpty(this.fileType)) {
			// 文件类型
			oRCDistSubsRequestEntityBodyMap.put("fileType", this.fileType);
		}
		if (super.isNotEmpty(this.fileName)) {
			// 文件名称
			oRCDistSubsRequestEntityBodyMap.put("fileName", this.fileName);
		}
		if (super.isNotEmpty(this.fileFormat)) {
			// 文件格式
			oRCDistSubsRequestEntityBodyMap.put("fileFormat", this.fileFormat);
		}
		if (super.isNotEmpty(this.fileDataFlow)) {
			// 文件数据流
			oRCDistSubsRequestEntityBodyMap.put("fileDataFlow", this.fileDataFlow);
		}
		if (super.isNotEmpty(this.deviceUniqueIdent)) {
			// 设备唯一标识
			oRCDistSubsRequestEntityBodyMap.put("deviceUniqueIdent", this.deviceUniqueIdent);
		}
		return oRCDistSubsRequestEntityBodyMap;
	}

	/**
	 * @Map报文
	 */
	public void setORCDistSubsRequestEntityMap(Map<String, Object> oRCDistSubsRequestEntityMap) {

        this.setORCDistSubsRequestEntityHeaderMap((Map<String, Object>) oRCDistSubsRequestEntityMap.get("header"));
        this.setORCDistSubsRequestEntityBodyMap((Map<String, Object>) oRCDistSubsRequestEntityMap.get("body"));
	}

	/**
	 * @报文头Map报文
	 */
	public void setORCDistSubsRequestEntityHeaderMap(Map<String, Object> oRCDistSubsRequestEntityHeaderMap) {

        super.setReqEntityMap(oRCDistSubsRequestEntityHeaderMap);
	}

	/**
	 * @报文体Map报文
	 */
	public void setORCDistSubsRequestEntityBodyMap(Map<String, Object> oRCDistSubsRequestEntityBodyMap) {

		// 随机字符串
		if (super.isNotEmpty(oRCDistSubsRequestEntityBodyMap.get("nonceStr"))) {
			this.nonceStr = objToString(oRCDistSubsRequestEntityBodyMap.get("nonceStr"));
		}

		// 商户号
		if (super.isNotEmpty(oRCDistSubsRequestEntityBodyMap.get("mchntNo"))) {
			this.mchntNo = objToString(oRCDistSubsRequestEntityBodyMap.get("mchntNo"));
		}

		// 客户唯一标识
		if (super.isNotEmpty(oRCDistSubsRequestEntityBodyMap.get("custTokenId"))) {
			this.custTokenId = objToString(oRCDistSubsRequestEntityBodyMap.get("custTokenId"));
		}

		// 设备唯一标识
		if (super.isNotEmpty(oRCDistSubsRequestEntityBodyMap.get("deviceUniqueIdent"))) {
			this.deviceUniqueIdent = objToString(oRCDistSubsRequestEntityBodyMap.get("deviceUniqueIdent"));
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
		if (this.isEmpty(this.fileType)) {
			super.setMessage("该请求参数fileType为空！");
			return false;
		}
		if (this.isEmpty(this.fileName)) {
			super.setMessage("该请求参数fileName为空！");
			return false;
		}
		if (this.isEmpty(this.fileFormat)) {
			super.setMessage("该请求参数fileFormat为空！");
			return false;
		}
		if (this.isEmpty(this.fileDataFlow)) {
			super.setMessage("该请求参数fileDataFlow为空！");
			return false;
		}
		if (this.isEmpty(this.deviceUniqueIdent)) {
			super.setMessage("该请求参数deviceUniqueIdent为空！");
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
		if (this.isNotEmpty(this.deviceUniqueIdent) && this.deviceUniqueIdent.length() > 30) {
			super.setMessage("该请求参数deviceUniqueIdent:[" + this.deviceUniqueIdent + "]超过规定最大长度（30位）！");
			return false;
		}
		return true;
	}

	public String toString() {
		StringBuilder sb = new StringBuilder();
		if(super.isNotEmpty(custTokenId)) {
			sb.append("&custTokenId=" + custTokenId);
		}
		if(super.isNotEmpty(deviceUniqueIdent)) {
			sb.append("&deviceUniqueIdent=" + deviceUniqueIdent);
		}
		if(super.isNotEmpty(fileDataFlow)) {
			sb.append("&fileDataFlow=" + fileDataFlow);
		}
		if(super.isNotEmpty(fileFormat)) {
			sb.append("&fileFormat=" + fileFormat);
		}
		if(super.isNotEmpty(fileName)) {
			sb.append("&fileName=" + fileName);
		}
		if(super.isNotEmpty(fileType)) {
			sb.append("&fileType=" + fileType);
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
