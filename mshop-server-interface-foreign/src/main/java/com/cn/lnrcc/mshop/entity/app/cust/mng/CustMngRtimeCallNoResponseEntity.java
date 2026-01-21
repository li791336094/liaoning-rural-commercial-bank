package com.cn.lnrcc.mshop.entity.app.cust.mng;

import java.util.HashMap;
import java.util.Map;

import com.cn.lnrcc.mshop.entity.BaseRespEntity;
/** 客户经理实时代叫号应答报文 */
public class CustMngRtimeCallNoResponseEntity extends BaseRespEntity {

	/** 返回状态码 */
	private String errorCode = null;

	/** 业务状态码 */
	private String errorMsg = null;

	/** 随机字符串 */
	private String nonceStr = null;

	/** 客户名称 */
	private String custName = null;

	/** 客户手机号 */
	private String custPhone = null;

	/** 证件号码 */
	private String certNumber = null;

	/** 业务名称 */
	private String serviceName = null;

	/** 排队号 */
	private String liveUpNo = null;

	/** 可办理窗口 */
	private String canHandleWindow = null;

	/** 等待人数 */
	private String waitNemop = null;

	/** 网点总等待人数 */
	private String outletsTotalWaitNemop = null;

	/** 取号时间 */
	private String takenmTime = null;

	/** 排队状态 0-取号中 1-等候中 2-正在办理业务 3-已办理完成 */
	private String liveUpStatus = null;

	/** 网点中文名称 */
	private String outletsCnName = null;

	/** 网点营业开始时间 */
	private String outletsDobusiStartTime = null;

	/** 网点营业结束时间 */
	private String outletsDobusiEndTime = null;

	/** 网点服务电话 */
	private String outletsServerTel = null;

	/** 网点网点地址 */
	private String outletsOutletsAddr = null;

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
	 * @return 客户名称
	 */
	public String getCustName() {
		return this.custName;
	}

	/**
	 * @param 客户名称
	 */
	public void setCustName(String custName) {
		this.custName = custName;
	}

	/**
	 * @return 客户手机号
	 */
	public String getCustPhone() {
		return this.custPhone;
	}

	/**
	 * @param 客户手机号
	 */
	public void setCustPhone(String custPhone) {
		this.custPhone = custPhone;
	}

	/**
	 * @return 证件号码
	 */
	public String getCertNumber() {
		return this.certNumber;
	}

	/**
	 * @param 证件号码
	 */
	public void setCertNumber(String certNumber) {
		this.certNumber = certNumber;
	}

	/**
	 * @return 业务名称
	 */
	public String getServiceName() {
		return this.serviceName;
	}

	/**
	 * @param 业务名称
	 */
	public void setServiceName(String serviceName) {
		this.serviceName = serviceName;
	}

	/**
	 * @return 排队号
	 */
	public String getLiveUpNo() {
		return this.liveUpNo;
	}

	/**
	 * @param 排队号
	 */
	public void setLiveUpNo(String liveUpNo) {
		this.liveUpNo = liveUpNo;
	}

	/**
	 * @return 可办理窗口
	 */
	public String getCanHandleWindow() {
		return this.canHandleWindow;
	}

	/**
	 * @param 可办理窗口
	 */
	public void setCanHandleWindow(String canHandleWindow) {
		this.canHandleWindow = canHandleWindow;
	}

	/**
	 * @return 等待人数
	 */
	public String getWaitNemop() {
		return this.waitNemop;
	}

	/**
	 * @param 等待人数
	 */
	public void setWaitNemop(String waitNemop) {
		this.waitNemop = waitNemop;
	}

	/**
	 * @return 网点总等待人数
	 */
	public String getOutletsTotalWaitNemop() {
		return this.outletsTotalWaitNemop;
	}

	/**
	 * @param 网点总等待人数
	 */
	public void setOutletsTotalWaitNemop(String outletsTotalWaitNemop) {
		this.outletsTotalWaitNemop = outletsTotalWaitNemop;
	}

	/**
	 * @return 取号时间
	 */
	public String getTakenmTime() {
		return this.takenmTime;
	}

	/**
	 * @param 取号时间
	 */
	public void setTakenmTime(String takenmTime) {
		this.takenmTime = takenmTime;
	}

	/**
	 * @return 排队状态 0-取号中 1-等候中 2-正在办理业务 3-已办理完成
	 */
	public String getLiveUpStatus() {
		return this.liveUpStatus;
	}

	/**
	 * @param 排队状态 0-取号中 1-等候中 2-正在办理业务 3-已办理完成
	 */
	public void setLiveUpStatus(String liveUpStatus) {
		this.liveUpStatus = liveUpStatus;
	}

	/**
	 * @return 网点中文名称
	 */
	public String getOutletsCnName() {
		return this.outletsCnName;
	}

	/**
	 * @param 网点中文名称
	 */
	public void setOutletsCnName(String outletsCnName) {
		this.outletsCnName = outletsCnName;
	}

	/**
	 * @return 网点营业开始时间
	 */
	public String getOutletsDobusiStartTime() {
		return this.outletsDobusiStartTime;
	}

	/**
	 * @param 网点营业开始时间
	 */
	public void setOutletsDobusiStartTime(String outletsDobusiStartTime) {
		this.outletsDobusiStartTime = outletsDobusiStartTime;
	}

	/**
	 * @return 网点营业结束时间
	 */
	public String getOutletsDobusiEndTime() {
		return this.outletsDobusiEndTime;
	}

	/**
	 * @param 网点营业结束时间
	 */
	public void setOutletsDobusiEndTime(String outletsDobusiEndTime) {
		this.outletsDobusiEndTime = outletsDobusiEndTime;
	}

	/**
	 * @return 网点服务电话
	 */
	public String getOutletsServerTel() {
		return this.outletsServerTel;
	}

	/**
	 * @param 网点服务电话
	 */
	public void setOutletsServerTel(String outletsServerTel) {
		this.outletsServerTel = outletsServerTel;
	}

	/**
	 * @return 网点网点地址
	 */
	public String getOutletsOutletsAddr() {
		return this.outletsOutletsAddr;
	}

	/**
	 * @param 网点网点地址
	 */
	public void setOutletsOutletsAddr(String outletsOutletsAddr) {
		this.outletsOutletsAddr = outletsOutletsAddr;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getCustMngRtimeCallNoResponseEntityMap() {

		Map<String, Object> custMngRtimeCallNoResponseEntityMap = new HashMap<String, Object>();
		custMngRtimeCallNoResponseEntityMap.put("header", this.getCustMngRtimeCallNoResponseEntityHeaderMap());
		custMngRtimeCallNoResponseEntityMap.put("body", this.getCustMngRtimeCallNoResponseEntityBodyMap());
		return custMngRtimeCallNoResponseEntityMap;
	}

	/**
	 * @返回报文头Map报文格式
	 */
	public Map<String, Object> getCustMngRtimeCallNoResponseEntityHeaderMap() {

		return super.getRespEntityMap();
	}

	/**
	 * @返回报文体Map报文格式
	 */
	public Map<String, Object> getCustMngRtimeCallNoResponseEntityBodyMap() {

		Map<String, Object> custMngRtimeCallNoResponseEntityBodyMap = new HashMap<String, Object>();
		if (super.isNotEmpty(this.errorCode)) {
			// 返回状态码
			custMngRtimeCallNoResponseEntityBodyMap.put("errorCode", this.errorCode);
		}
		if (super.isNotEmpty(this.errorMsg)) {
			// 业务状态码
			custMngRtimeCallNoResponseEntityBodyMap.put("errorMsg", this.errorMsg);
		}
		if (super.isNotEmpty(this.nonceStr)) {
			// 随机字符串
			custMngRtimeCallNoResponseEntityBodyMap.put("nonceStr", this.nonceStr);
		}
		if (super.isNotEmpty(this.custName)) {
			// 客户名称
			custMngRtimeCallNoResponseEntityBodyMap.put("custName", this.custName);
		}
		if (super.isNotEmpty(this.custPhone)) {
			// 客户手机号
			custMngRtimeCallNoResponseEntityBodyMap.put("custPhone", this.custPhone);
		}
		if (super.isNotEmpty(this.certNumber)) {
			// 证件号码
			custMngRtimeCallNoResponseEntityBodyMap.put("certNumber", this.certNumber);
		}
		if (super.isNotEmpty(this.serviceName)) {
			// 业务名称
			custMngRtimeCallNoResponseEntityBodyMap.put("serviceName", this.serviceName);
		}
		if (super.isNotEmpty(this.liveUpNo)) {
			// 排队号
			custMngRtimeCallNoResponseEntityBodyMap.put("liveUpNo", this.liveUpNo);
		}
		if (super.isNotEmpty(this.canHandleWindow)) {
			// 可办理窗口
			custMngRtimeCallNoResponseEntityBodyMap.put("canHandleWindow", this.canHandleWindow);
		}
		if (super.isNotEmpty(this.waitNemop)) {
			// 等待人数
			custMngRtimeCallNoResponseEntityBodyMap.put("waitNemop", this.waitNemop);
		}
		if (super.isNotEmpty(this.outletsTotalWaitNemop)) {
			// 网点总等待人数
			custMngRtimeCallNoResponseEntityBodyMap.put("outletsTotalWaitNemop", this.outletsTotalWaitNemop);
		}
		if (super.isNotEmpty(this.takenmTime)) {
			// 取号时间
			custMngRtimeCallNoResponseEntityBodyMap.put("takenmTime", this.takenmTime);
		}
		if (super.isNotEmpty(this.liveUpStatus)) {
			// 排队状态 0取号中 1等候中 2正在办理业务 3已办理完成
			custMngRtimeCallNoResponseEntityBodyMap.put("liveUpStatus", this.liveUpStatus);
		}
		if (super.isNotEmpty(this.outletsCnName)) {
			// 网点中文名称
			custMngRtimeCallNoResponseEntityBodyMap.put("outletsCnName", this.outletsCnName);
		}
		if (super.isNotEmpty(this.outletsDobusiStartTime)) {
			// 网点营业开始时间
			custMngRtimeCallNoResponseEntityBodyMap.put("outletsDobusiStartTime", this.outletsDobusiStartTime);
		}
		if (super.isNotEmpty(this.outletsDobusiEndTime)) {
			// 网点营业结束时间
			custMngRtimeCallNoResponseEntityBodyMap.put("outletsDobusiEndTime", this.outletsDobusiEndTime);
		}
		if (super.isNotEmpty(this.outletsServerTel)) {
			// 网点服务电话
			custMngRtimeCallNoResponseEntityBodyMap.put("outletsServerTel", this.outletsServerTel);
		}
		if (super.isNotEmpty(this.outletsOutletsAddr)) {
			// 网点网点地址
			custMngRtimeCallNoResponseEntityBodyMap.put("outletsOutletsAddr", this.outletsOutletsAddr);
		}
		return custMngRtimeCallNoResponseEntityBodyMap;
	}

	/**
	 * @Map报文
	 */
	public void setCustMngRtimeCallNoResponseEntityMap(Map<String, Object> custMngRtimeCallNoResponseEntityMap) {

        this.setCustMngRtimeCallNoResponseEntityHeaderMap((Map<String, Object>) custMngRtimeCallNoResponseEntityMap.get("header"));
        this.setCustMngRtimeCallNoResponseEntityBodyMap((Map<String, Object>) custMngRtimeCallNoResponseEntityMap.get("body"));
	}

	/**
	 * @报文头Map报文
	 */
	public void setCustMngRtimeCallNoResponseEntityHeaderMap(Map<String, Object> custMngRtimeCallNoResponseEntityHeaderMap) {

        super.setRespEntityMap(custMngRtimeCallNoResponseEntityHeaderMap);
	}

	/**
	 * @报文体Map报文
	 */
	public void setCustMngRtimeCallNoResponseEntityBodyMap(Map<String, Object> custMngRtimeCallNoResponseEntityBodyMap) {

		// 返回状态码
		if (super.isNotEmpty(custMngRtimeCallNoResponseEntityBodyMap.get("errorCode"))) {
			this.errorCode = objToString(custMngRtimeCallNoResponseEntityBodyMap.get("errorCode"));
		}

		// 业务状态码
		if (super.isNotEmpty(custMngRtimeCallNoResponseEntityBodyMap.get("errorMsg"))) {
			this.errorMsg = objToString(custMngRtimeCallNoResponseEntityBodyMap.get("errorMsg"));
		}

		// 随机字符串
		if (super.isNotEmpty(custMngRtimeCallNoResponseEntityBodyMap.get("nonceStr"))) {
			this.nonceStr = objToString(custMngRtimeCallNoResponseEntityBodyMap.get("nonceStr"));
		}

		// 客户名称
		if (super.isNotEmpty(custMngRtimeCallNoResponseEntityBodyMap.get("custName"))) {
			this.custName = objToString(custMngRtimeCallNoResponseEntityBodyMap.get("custName"));
		}

		// 客户手机号
		if (super.isNotEmpty(custMngRtimeCallNoResponseEntityBodyMap.get("custPhone"))) {
			this.custPhone = objToString(custMngRtimeCallNoResponseEntityBodyMap.get("custPhone"));
		}

		// 证件号码
		if (super.isNotEmpty(custMngRtimeCallNoResponseEntityBodyMap.get("certNumber"))) {
			this.certNumber = objToString(custMngRtimeCallNoResponseEntityBodyMap.get("certNumber"));
		}

		// 业务名称
		if (super.isNotEmpty(custMngRtimeCallNoResponseEntityBodyMap.get("serviceName"))) {
			this.serviceName = objToString(custMngRtimeCallNoResponseEntityBodyMap.get("serviceName"));
		}

		// 排队号
		if (super.isNotEmpty(custMngRtimeCallNoResponseEntityBodyMap.get("liveUpNo"))) {
			this.liveUpNo = objToString(custMngRtimeCallNoResponseEntityBodyMap.get("liveUpNo"));
		}

		// 可办理窗口
		if (super.isNotEmpty(custMngRtimeCallNoResponseEntityBodyMap.get("canHandleWindow"))) {
			this.canHandleWindow = objToString(custMngRtimeCallNoResponseEntityBodyMap.get("canHandleWindow"));
		}

		// 等待人数
		if (super.isNotEmpty(custMngRtimeCallNoResponseEntityBodyMap.get("waitNemop"))) {
			this.waitNemop = objToString(custMngRtimeCallNoResponseEntityBodyMap.get("waitNemop"));
		}

		// 网点总等待人数
		if (super.isNotEmpty(custMngRtimeCallNoResponseEntityBodyMap.get("outletsTotalWaitNemop"))) {
			this.outletsTotalWaitNemop = objToString(custMngRtimeCallNoResponseEntityBodyMap.get("outletsTotalWaitNemop"));
		}

		// 取号时间
		if (super.isNotEmpty(custMngRtimeCallNoResponseEntityBodyMap.get("takenmTime"))) {
			this.takenmTime = objToString(custMngRtimeCallNoResponseEntityBodyMap.get("takenmTime"));
		}

		// 排队状态 0取号中 1等候中 2正在办理业务 3已办理完成
		if (super.isNotEmpty(custMngRtimeCallNoResponseEntityBodyMap.get("liveUpStatus"))) {
			this.liveUpStatus = objToString(custMngRtimeCallNoResponseEntityBodyMap.get("liveUpStatus"));
		}

		// 网点中文名称
		if (super.isNotEmpty(custMngRtimeCallNoResponseEntityBodyMap.get("outletsCnName"))) {
			this.outletsCnName = objToString(custMngRtimeCallNoResponseEntityBodyMap.get("outletsCnName"));
		}

		// 网点营业开始时间
		if (super.isNotEmpty(custMngRtimeCallNoResponseEntityBodyMap.get("outletsDobusiStartTime"))) {
			this.outletsDobusiStartTime = objToString(custMngRtimeCallNoResponseEntityBodyMap.get("outletsDobusiStartTime"));
		}

		// 网点营业结束时间
		if (super.isNotEmpty(custMngRtimeCallNoResponseEntityBodyMap.get("outletsDobusiEndTime"))) {
			this.outletsDobusiEndTime = objToString(custMngRtimeCallNoResponseEntityBodyMap.get("outletsDobusiEndTime"));
		}

		// 网点服务电话
		if (super.isNotEmpty(custMngRtimeCallNoResponseEntityBodyMap.get("outletsServerTel"))) {
			this.outletsServerTel = objToString(custMngRtimeCallNoResponseEntityBodyMap.get("outletsServerTel"));
		}

		// 网点网点地址
		if (super.isNotEmpty(custMngRtimeCallNoResponseEntityBodyMap.get("outletsOutletsAddr"))) {
			this.outletsOutletsAddr = objToString(custMngRtimeCallNoResponseEntityBodyMap.get("outletsOutletsAddr"));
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
		if (this.isEmpty(this.custName)) {
			super.setMessage("该请求参数custName为空！");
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
		if (this.isNotEmpty(this.custName) && this.custName.length() > 20) {
			super.setMessage("该请求参数custName:[" + this.custName + "]超过规定最大长度（20位）！");
			return false;
		}
		if (this.isNotEmpty(this.custPhone) && this.custPhone.length() > 11) {
			super.setMessage("该请求参数custPhone:[" + this.custPhone + "]超过规定最大长度（11位）！");
			return false;
		}
		if (this.isNotEmpty(this.certNumber) && this.certNumber.length() > 30) {
			super.setMessage("该请求参数certNumber:[" + this.certNumber + "]超过规定最大长度（30位）！");
			return false;
		}
		if (this.isNotEmpty(this.serviceName) && this.serviceName.length() > 50) {
			super.setMessage("该请求参数serviceName:[" + this.serviceName + "]超过规定最大长度（50位）！");
			return false;
		}
		if (this.isNotEmpty(this.liveUpNo) && this.liveUpNo.length() > 36) {
			super.setMessage("该请求参数liveUpNo:[" + this.liveUpNo + "]超过规定最大长度（36位）！");
			return false;
		}
		if (this.isNotEmpty(this.canHandleWindow) && this.canHandleWindow.length() > 40) {
			super.setMessage("该请求参数canHandleWindow:[" + this.canHandleWindow + "]超过规定最大长度（40位）！");
			return false;
		}
		if (this.isNotEmpty(this.waitNemop) && this.waitNemop.length() > 5) {
			super.setMessage("该请求参数waitNemop:[" + this.waitNemop + "]超过规定最大长度（5位）！");
			return false;
		}
		if (this.isNotEmpty(this.outletsTotalWaitNemop) && this.outletsTotalWaitNemop.length() > 5) {
			super.setMessage("该请求参数outletsTotalWaitNemop:[" + this.outletsTotalWaitNemop + "]超过规定最大长度（5位）！");
			return false;
		}
		if (this.isNotEmpty(this.takenmTime) && this.takenmTime.length() > 6) {
			super.setMessage("该请求参数takenmTime:[" + this.takenmTime + "]超过规定最大长度（6位）！");
			return false;
		}
		if (this.isNotEmpty(this.liveUpStatus) && this.liveUpStatus.length() > 12) {
			super.setMessage("该请求参数liveUpStatus:[" + this.liveUpStatus + "]超过规定最大长度（12位）！");
			return false;
		}
		return true;
	}

	public String toString() {
		StringBuilder sb = new StringBuilder();
		if(super.isNotEmpty(canHandleWindow)) {
			sb.append("&canHandleWindow=" + canHandleWindow);
		}
		if(super.isNotEmpty(certNumber)) {
			sb.append("&certNumber=" + certNumber);
		}
		if(super.isNotEmpty(custName)) {
			sb.append("&custName=" + custName);
		}
		if(super.isNotEmpty(custPhone)) {
			sb.append("&custPhone=" + custPhone);
		}
		if(super.isNotEmpty(errorCode)) {
			sb.append("&errorCode=" + errorCode);
		}
		if(super.isNotEmpty(errorMsg)) {
			sb.append("&errorMsg=" + errorMsg);
		}
		if(super.isNotEmpty(liveUpNo)) {
			sb.append("&liveUpNo=" + liveUpNo);
		}
		if(super.isNotEmpty(liveUpStatus)) {
			sb.append("&liveUpStatus=" + liveUpStatus);
		}
		if(super.isNotEmpty(nonceStr)) {
			sb.append("&nonceStr=" + nonceStr);
		}
		if(super.isNotEmpty(outletsCnName)) {
			sb.append("&outletsCnName=" + outletsCnName);
		}
		if(super.isNotEmpty(outletsDobusiEndTime)) {
			sb.append("&outletsDobusiEndTime=" + outletsDobusiEndTime);
		}
		if(super.isNotEmpty(outletsDobusiStartTime)) {
			sb.append("&outletsDobusiStartTime=" + outletsDobusiStartTime);
		}
		if(super.isNotEmpty(outletsOutletsAddr)) {
			sb.append("&outletsOutletsAddr=" + outletsOutletsAddr);
		}
		if(super.isNotEmpty(outletsServerTel)) {
			sb.append("&outletsServerTel=" + outletsServerTel);
		}
		if(super.isNotEmpty(outletsTotalWaitNemop)) {
			sb.append("&outletsTotalWaitNemop=" + outletsTotalWaitNemop);
		}
		if(super.isNotEmpty(serviceName)) {
			sb.append("&serviceName=" + serviceName);
		}
		if(super.isNotEmpty(takenmTime)) {
			sb.append("&takenmTime=" + takenmTime);
		}
		if(super.isNotEmpty(waitNemop)) {
			sb.append("&waitNemop=" + waitNemop);
		}
		String value = sb.toString();
		value = value.substring(1);
		return value;
	}

}
