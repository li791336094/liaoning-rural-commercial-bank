package com.cn.lnrcc.mshop.entity.app.cust.mng;

import java.util.HashMap;
import java.util.Map;

import com.cn.lnrcc.mshop.entity.BaseRespEntity;
/** 关闭长期订阅消息模板应答报文 */
public class CloseLongtmSubscrNewsMouldResponseEntity extends BaseRespEntity {

	/** 返回状态码 */
	private String errorCode = null;

	/** 业务状态码 */
	private String errorMsg = null;

	/** 随机字符串 */
	private String nonceStr = null;

	/** 消息模板类型 0-一次性订阅 1-长期订阅 */
	private String newsMouldType = null;

	/** 消息模板业务类型 */
	private String newsMouldServiceType = null;

	/** 消息模板标题 */
	private String newsMouldTitle = null;

	/** 消息模板样例 */
	private String newsMouldSample = null;

	/** 消息模板有效次数 */
	private String newsMouldValidCount = null;

	/** 消息模板已使用次数 */
	private String newsMouldUsedCount = null;

	/** 消息模板说明 */
	private String newsMouldExplain = null;

	/** 订阅标识 0-未订阅 1-已订阅 */
	private String subscrIdent = null;

	/**
	 * @return 返回状态码
	 */
	public String getErrorCode() {
		return this.errorCode;
	}

	/**
	 * @param 返回状态码
	 */
	public void setErrorCode(String errorCode) {
		this.errorCode = errorCode;
	}

	/**
	 * @return 业务状态码
	 */
	public String getErrorMsg() {
		return this.errorMsg;
	}

	/**
	 * @param 业务状态码
	 */
	public void setErrorMsg(String errorMsg) {
		this.errorMsg = errorMsg;
	}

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
	 * @return 消息模板类型 0-一次性订阅 1-长期订阅
	 */
	public String getNewsMouldType() {
		return this.newsMouldType;
	}

	/**
	 * @param 消息模板类型 0-一次性订阅 1-长期订阅
	 */
	public void setNewsMouldType(String newsMouldType) {
		this.newsMouldType = newsMouldType;
	}

	/**
	 * @return 消息模板业务类型
	 */
	public String getNewsMouldServiceType() {
		return this.newsMouldServiceType;
	}

	/**
	 * @param 消息模板业务类型
	 */
	public void setNewsMouldServiceType(String newsMouldServiceType) {
		this.newsMouldServiceType = newsMouldServiceType;
	}

	/**
	 * @return 消息模板标题
	 */
	public String getNewsMouldTitle() {
		return this.newsMouldTitle;
	}

	/**
	 * @param 消息模板标题
	 */
	public void setNewsMouldTitle(String newsMouldTitle) {
		this.newsMouldTitle = newsMouldTitle;
	}

	/**
	 * @return 消息模板样例
	 */
	public String getNewsMouldSample() {
		return this.newsMouldSample;
	}

	/**
	 * @param 消息模板样例
	 */
	public void setNewsMouldSample(String newsMouldSample) {
		this.newsMouldSample = newsMouldSample;
	}

	/**
	 * @return 消息模板有效次数
	 */
	public String getNewsMouldValidCount() {
		return this.newsMouldValidCount;
	}

	/**
	 * @param 消息模板有效次数
	 */
	public void setNewsMouldValidCount(String newsMouldValidCount) {
		this.newsMouldValidCount = newsMouldValidCount;
	}

	/**
	 * @return 消息模板已使用次数
	 */
	public String getNewsMouldUsedCount() {
		return this.newsMouldUsedCount;
	}

	/**
	 * @param 消息模板已使用次数
	 */
	public void setNewsMouldUsedCount(String newsMouldUsedCount) {
		this.newsMouldUsedCount = newsMouldUsedCount;
	}

	/**
	 * @return 消息模板说明
	 */
	public String getNewsMouldExplain() {
		return this.newsMouldExplain;
	}

	/**
	 * @param 消息模板说明
	 */
	public void setNewsMouldExplain(String newsMouldExplain) {
		this.newsMouldExplain = newsMouldExplain;
	}

	/**
	 * @return 订阅标识 0-未订阅 1-已订阅
	 */
	public String getSubscrIdent() {
		return this.subscrIdent;
	}

	/**
	 * @param 订阅标识 0-未订阅 1-已订阅
	 */
	public void setSubscrIdent(String subscrIdent) {
		this.subscrIdent = subscrIdent;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getCloseLongtmSubscrNewsMouldResponseEntityMap() {

		Map<String, Object> closeLongtmSubscrNewsMouldResponseEntityMap = new HashMap<String, Object>();
		closeLongtmSubscrNewsMouldResponseEntityMap.put("header", this.getCloseLongtmSubscrNewsMouldResponseEntityHeaderMap());
		closeLongtmSubscrNewsMouldResponseEntityMap.put("body", this.getCloseLongtmSubscrNewsMouldResponseEntityBodyMap());
		return closeLongtmSubscrNewsMouldResponseEntityMap;
	}

	/**
	 * @返回报文头Map报文格式
	 */
	public Map<String, Object> getCloseLongtmSubscrNewsMouldResponseEntityHeaderMap() {

		return super.getRespEntityMap();
	}

	/**
	 * @返回报文体Map报文格式
	 */
	public Map<String, Object> getCloseLongtmSubscrNewsMouldResponseEntityBodyMap() {

		Map<String, Object> closeLongtmSubscrNewsMouldResponseEntityBodyMap = new HashMap<String, Object>();
		if (super.isNotEmpty(this.errorCode)) {
			// 返回状态码
			closeLongtmSubscrNewsMouldResponseEntityBodyMap.put("errorCode", this.errorCode);
		}
		if (super.isNotEmpty(this.errorMsg)) {
			// 业务状态码
			closeLongtmSubscrNewsMouldResponseEntityBodyMap.put("errorMsg", this.errorMsg);
		}
		if (super.isNotEmpty(this.nonceStr)) {
			// 随机字符串
			closeLongtmSubscrNewsMouldResponseEntityBodyMap.put("nonceStr", this.nonceStr);
		}
		if (super.isNotEmpty(this.newsMouldType)) {
			// 消息模板类型 0一次性订阅 1长期订阅
			closeLongtmSubscrNewsMouldResponseEntityBodyMap.put("newsMouldType", this.newsMouldType);
		}
		if (super.isNotEmpty(this.newsMouldServiceType)) {
			// 消息模板业务类型
			closeLongtmSubscrNewsMouldResponseEntityBodyMap.put("newsMouldServiceType", this.newsMouldServiceType);
		}
		if (super.isNotEmpty(this.newsMouldTitle)) {
			// 消息模板标题
			closeLongtmSubscrNewsMouldResponseEntityBodyMap.put("newsMouldTitle", this.newsMouldTitle);
		}
		if (super.isNotEmpty(this.newsMouldSample)) {
			// 消息模板样例
			closeLongtmSubscrNewsMouldResponseEntityBodyMap.put("newsMouldSample", this.newsMouldSample);
		}
		if (super.isNotEmpty(this.newsMouldValidCount)) {
			// 消息模板有效次数
			closeLongtmSubscrNewsMouldResponseEntityBodyMap.put("newsMouldValidCount", this.newsMouldValidCount);
		}
		if (super.isNotEmpty(this.newsMouldUsedCount)) {
			// 消息模板已使用次数
			closeLongtmSubscrNewsMouldResponseEntityBodyMap.put("newsMouldUsedCount", this.newsMouldUsedCount);
		}
		if (super.isNotEmpty(this.newsMouldExplain)) {
			// 消息模板说明
			closeLongtmSubscrNewsMouldResponseEntityBodyMap.put("newsMouldExplain", this.newsMouldExplain);
		}
		if (super.isNotEmpty(this.subscrIdent)) {
			// 订阅标识 0未订阅 1已订阅
			closeLongtmSubscrNewsMouldResponseEntityBodyMap.put("subscrIdent", this.subscrIdent);
		}
		return closeLongtmSubscrNewsMouldResponseEntityBodyMap;
	}

	/**
	 * @Map报文
	 */
	public void setCloseLongtmSubscrNewsMouldResponseEntityMap(Map<String, Object> closeLongtmSubscrNewsMouldResponseEntityMap) {

        this.setCloseLongtmSubscrNewsMouldResponseEntityHeaderMap((Map<String, Object>) closeLongtmSubscrNewsMouldResponseEntityMap.get("header"));
        this.setCloseLongtmSubscrNewsMouldResponseEntityBodyMap((Map<String, Object>) closeLongtmSubscrNewsMouldResponseEntityMap.get("body"));
	}

	/**
	 * @报文头Map报文
	 */
	public void setCloseLongtmSubscrNewsMouldResponseEntityHeaderMap(Map<String, Object> closeLongtmSubscrNewsMouldResponseEntityHeaderMap) {

        super.setRespEntityMap(closeLongtmSubscrNewsMouldResponseEntityHeaderMap);
	}

	/**
	 * @报文体Map报文
	 */
	public void setCloseLongtmSubscrNewsMouldResponseEntityBodyMap(Map<String, Object> closeLongtmSubscrNewsMouldResponseEntityBodyMap) {

		// 返回状态码
		if (super.isNotEmpty(closeLongtmSubscrNewsMouldResponseEntityBodyMap.get("errorCode"))) {
			this.errorCode = objToString(closeLongtmSubscrNewsMouldResponseEntityBodyMap.get("errorCode"));
		}

		// 业务状态码
		if (super.isNotEmpty(closeLongtmSubscrNewsMouldResponseEntityBodyMap.get("errorMsg"))) {
			this.errorMsg = objToString(closeLongtmSubscrNewsMouldResponseEntityBodyMap.get("errorMsg"));
		}

		// 随机字符串
		if (super.isNotEmpty(closeLongtmSubscrNewsMouldResponseEntityBodyMap.get("nonceStr"))) {
			this.nonceStr = objToString(closeLongtmSubscrNewsMouldResponseEntityBodyMap.get("nonceStr"));
		}

		// 消息模板类型 0一次性订阅 1长期订阅
		if (super.isNotEmpty(closeLongtmSubscrNewsMouldResponseEntityBodyMap.get("newsMouldType"))) {
			this.newsMouldType = objToString(closeLongtmSubscrNewsMouldResponseEntityBodyMap.get("newsMouldType"));
		}

		// 消息模板业务类型
		if (super.isNotEmpty(closeLongtmSubscrNewsMouldResponseEntityBodyMap.get("newsMouldServiceType"))) {
			this.newsMouldServiceType = objToString(closeLongtmSubscrNewsMouldResponseEntityBodyMap.get("newsMouldServiceType"));
		}

		// 消息模板标题
		if (super.isNotEmpty(closeLongtmSubscrNewsMouldResponseEntityBodyMap.get("newsMouldTitle"))) {
			this.newsMouldTitle = objToString(closeLongtmSubscrNewsMouldResponseEntityBodyMap.get("newsMouldTitle"));
		}

		// 消息模板样例
		if (super.isNotEmpty(closeLongtmSubscrNewsMouldResponseEntityBodyMap.get("newsMouldSample"))) {
			this.newsMouldSample = objToString(closeLongtmSubscrNewsMouldResponseEntityBodyMap.get("newsMouldSample"));
		}

		// 消息模板有效次数
		if (super.isNotEmpty(closeLongtmSubscrNewsMouldResponseEntityBodyMap.get("newsMouldValidCount"))) {
			this.newsMouldValidCount = objToString(closeLongtmSubscrNewsMouldResponseEntityBodyMap.get("newsMouldValidCount"));
		}

		// 消息模板已使用次数
		if (super.isNotEmpty(closeLongtmSubscrNewsMouldResponseEntityBodyMap.get("newsMouldUsedCount"))) {
			this.newsMouldUsedCount = objToString(closeLongtmSubscrNewsMouldResponseEntityBodyMap.get("newsMouldUsedCount"));
		}

		// 消息模板说明
		if (super.isNotEmpty(closeLongtmSubscrNewsMouldResponseEntityBodyMap.get("newsMouldExplain"))) {
			this.newsMouldExplain = objToString(closeLongtmSubscrNewsMouldResponseEntityBodyMap.get("newsMouldExplain"));
		}

		// 订阅标识 0未订阅 1已订阅
		if (super.isNotEmpty(closeLongtmSubscrNewsMouldResponseEntityBodyMap.get("subscrIdent"))) {
			this.subscrIdent = objToString(closeLongtmSubscrNewsMouldResponseEntityBodyMap.get("subscrIdent"));
		}

	}

	/**
	 * 对报文中非空字段校验
	 * @return true:校验必须字段正常 false:校验必须字段异常
	 */
	public boolean checkIsEmpty() {
		if (this.isEmpty(this.errorCode)) {
			super.setMessage("该请求参数errorCode为空！");
			return false;
		}
		if (this.isEmpty(this.errorMsg)) {
			super.setMessage("该请求参数errorMsg为空！");
			return false;
		}
		if (this.isEmpty(this.nonceStr)) {
			super.setMessage("该请求参数nonceStr为空！");
			return false;
		}
		if (this.isEmpty(this.newsMouldType)) {
			super.setMessage("该请求参数newsMouldType为空！");
			return false;
		}
		if (this.isEmpty(this.newsMouldServiceType)) {
			super.setMessage("该请求参数newsMouldServiceType为空！");
			return false;
		}
		if (this.isEmpty(this.newsMouldTitle)) {
			super.setMessage("该请求参数newsMouldTitle为空！");
			return false;
		}
		if (this.isEmpty(this.newsMouldSample)) {
			super.setMessage("该请求参数newsMouldSample为空！");
			return false;
		}
		if (this.isEmpty(this.newsMouldValidCount)) {
			super.setMessage("该请求参数newsMouldValidCount为空！");
			return false;
		}
		if (this.isEmpty(this.newsMouldUsedCount)) {
			super.setMessage("该请求参数newsMouldUsedCount为空！");
			return false;
		}
		if (this.isEmpty(this.newsMouldExplain)) {
			super.setMessage("该请求参数newsMouldExplain为空！");
			return false;
		}
		if (this.isEmpty(this.subscrIdent)) {
			super.setMessage("该请求参数subscrIdent为空！");
			return false;
		}
		return true;
	}

	/**
	 * 对报文中规定最大长度的字段校验
	 * @return true:校验规定最大长度的字段正常 false:校验规定最大长度的字段异常
	 */
	public boolean checkOverBit() {
		if (this.isNotEmpty(this.errorCode) && this.errorCode.length() > 10) {
			super.setMessage("该请求参数errorCode:[" + this.errorCode + "]超过规定最大长度（10位）！");
			return false;
		}
		if (this.isNotEmpty(this.errorMsg) && this.errorMsg.length() > 1) {
			super.setMessage("该请求参数errorMsg:[" + this.errorMsg + "]超过规定最大长度（1位）！");
			return false;
		}
		if (this.isNotEmpty(this.nonceStr) && this.nonceStr.length() > 32) {
			super.setMessage("该请求参数nonceStr:[" + this.nonceStr + "]超过规定最大长度（32位）！");
			return false;
		}
		if (this.isNotEmpty(this.newsMouldType) && this.newsMouldType.length() > 10) {
			super.setMessage("该请求参数newsMouldType:[" + this.newsMouldType + "]超过规定最大长度（10位）！");
			return false;
		}
		if (this.isNotEmpty(this.newsMouldTitle) && this.newsMouldTitle.length() > 200) {
			super.setMessage("该请求参数newsMouldTitle:[" + this.newsMouldTitle + "]超过规定最大长度（200位）！");
			return false;
		}
		if (this.isNotEmpty(this.newsMouldValidCount) && this.newsMouldValidCount.length() > 10) {
			super.setMessage("该请求参数newsMouldValidCount:[" + this.newsMouldValidCount + "]超过规定最大长度（10位）！");
			return false;
		}
		if (this.isNotEmpty(this.newsMouldUsedCount) && this.newsMouldUsedCount.length() > 20) {
			super.setMessage("该请求参数newsMouldUsedCount:[" + this.newsMouldUsedCount + "]超过规定最大长度（20位）！");
			return false;
		}
		if (this.isNotEmpty(this.subscrIdent) && this.subscrIdent.length() > 1) {
			super.setMessage("该请求参数subscrIdent:[" + this.subscrIdent + "]超过规定最大长度（1位）！");
			return false;
		}
		return true;
	}

	public String toString() {
		StringBuilder sb = new StringBuilder();
		if(super.isNotEmpty(errorCode)) {
			sb.append("&errorCode=" + errorCode);
		}
		if(super.isNotEmpty(errorMsg)) {
			sb.append("&errorMsg=" + errorMsg);
		}
		if(super.isNotEmpty(newsMouldExplain)) {
			sb.append("&newsMouldExplain=" + newsMouldExplain);
		}
		if(super.isNotEmpty(newsMouldSample)) {
			sb.append("&newsMouldSample=" + newsMouldSample);
		}
		if(super.isNotEmpty(newsMouldServiceType)) {
			sb.append("&newsMouldServiceType=" + newsMouldServiceType);
		}
		if(super.isNotEmpty(newsMouldTitle)) {
			sb.append("&newsMouldTitle=" + newsMouldTitle);
		}
		if(super.isNotEmpty(newsMouldType)) {
			sb.append("&newsMouldType=" + newsMouldType);
		}
		if(super.isNotEmpty(newsMouldUsedCount)) {
			sb.append("&newsMouldUsedCount=" + newsMouldUsedCount);
		}
		if(super.isNotEmpty(newsMouldValidCount)) {
			sb.append("&newsMouldValidCount=" + newsMouldValidCount);
		}
		if(super.isNotEmpty(nonceStr)) {
			sb.append("&nonceStr=" + nonceStr);
		}
		if(super.isNotEmpty(subscrIdent)) {
			sb.append("&subscrIdent=" + subscrIdent);
		}
		String value = sb.toString();
		value = value.substring(1);
		return value;
	}

}
