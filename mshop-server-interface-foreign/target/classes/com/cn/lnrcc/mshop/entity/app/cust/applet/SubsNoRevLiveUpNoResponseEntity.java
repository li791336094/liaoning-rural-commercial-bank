package com.cn.lnrcc.mshop.entity.app.cust.applet;

import java.util.HashMap;
import java.util.Map;

import com.cn.lnrcc.mshop.entity.BaseRespEntity;
/** 预约号转排队号应答报文 */
public class SubsNoRevLiveUpNoResponseEntity extends BaseRespEntity {

	/** 错误码 */
	private String errorCode = null;

	/** 错误信息 */
	private String errorMsg = null;

	/** 随机字符串 */
	private String nonceStr = null;

	/** 业务名称 */
	private String businessName = null;

	/** 排队号 */
	private String liveUpNo = null;

	/** 可办理窗口 */
	private String canHandleWindow = null;

	/** 等待人数 */
	private String waitNemop = null;

	/** 网点总等待人数 */
	private String outletsTotalWaitNemop = null;

	/** 队列号校验码 */
	private String liveUpCheckNo = null;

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
	 * @return 错误码
	 */
	public String getErrorCode() {
		return this.errorCode;
	}

	/**
	 * @param 错误码
	 */
	public void setErrorCode(String errorCode) {
		this.errorCode = errorCode;
	}

	/**
	 * @return 错误信息
	 */
	public String getErrorMsg() {
		return this.errorMsg;
	}

	/**
	 * @param 错误信息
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
	 * @return 业务名称
	 */
	public String getBusinessName() {
		return this.businessName;
	}

	/**
	 * @param 业务名称
	 */
	public void setBusinessName(String businessName) {
		this.businessName = businessName;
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
	 * @return 队列号校验码
	 */
	public String getLiveUpCheckNo() {
		return this.liveUpCheckNo;
	}

	/**
	 * @param 队列号校验码
	 */
	public void setLiveUpCheckNo(String liveUpCheckNo) {
		this.liveUpCheckNo = liveUpCheckNo;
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
	public Map<String, Object> getSubsNoRevLiveUpNoResponseEntityMap() {

		Map<String, Object> subsNoRevLiveUpNoResponseEntityMap = new HashMap<String, Object>();
		subsNoRevLiveUpNoResponseEntityMap.put("header", this.getSubsNoRevLiveUpNoResponseEntityHeaderMap());
		subsNoRevLiveUpNoResponseEntityMap.put("body", this.getSubsNoRevLiveUpNoResponseEntityBodyMap());
		return subsNoRevLiveUpNoResponseEntityMap;
	}

	/**
	 * @返回报文头Map报文格式
	 */
	public Map<String, Object> getSubsNoRevLiveUpNoResponseEntityHeaderMap() {

		return super.getRespEntityMap();
	}

	/**
	 * @返回报文体Map报文格式
	 */
	public Map<String, Object> getSubsNoRevLiveUpNoResponseEntityBodyMap() {

		Map<String, Object> subsNoRevLiveUpNoResponseEntityBodyMap = new HashMap<String, Object>();
		if (super.isNotEmpty(this.errorCode)) {
			// 错误码
			subsNoRevLiveUpNoResponseEntityBodyMap.put("errorCode", this.errorCode);
		}
		if (super.isNotEmpty(this.errorMsg)) {
			// 错误信息
			subsNoRevLiveUpNoResponseEntityBodyMap.put("errorMsg", this.errorMsg);
		}
		if (super.isNotEmpty(this.nonceStr)) {
			// 随机字符串
			subsNoRevLiveUpNoResponseEntityBodyMap.put("nonceStr", this.nonceStr);
		}
		if (super.isNotEmpty(this.businessName)) {
			// 业务名称
			subsNoRevLiveUpNoResponseEntityBodyMap.put("businessName", this.businessName);
		}
		if (super.isNotEmpty(this.liveUpNo)) {
			// 排队号
			subsNoRevLiveUpNoResponseEntityBodyMap.put("liveUpNo", this.liveUpNo);
		}
		if (super.isNotEmpty(this.canHandleWindow)) {
			// 可办理窗口
			subsNoRevLiveUpNoResponseEntityBodyMap.put("canHandleWindow", this.canHandleWindow);
		}
		if (super.isNotEmpty(this.waitNemop)) {
			// 等待人数
			subsNoRevLiveUpNoResponseEntityBodyMap.put("waitNemop", this.waitNemop);
		}
		if (super.isNotEmpty(this.outletsTotalWaitNemop)) {
			// 网点总等待人数
			subsNoRevLiveUpNoResponseEntityBodyMap.put("outletsTotalWaitNemop", this.outletsTotalWaitNemop);
		}
		if (super.isNotEmpty(this.liveUpCheckNo)) {
			// 队列号校验码
			subsNoRevLiveUpNoResponseEntityBodyMap.put("liveUpCheckNo", this.liveUpCheckNo);
		}
		if (super.isNotEmpty(this.takenmTime)) {
			// 取号时间
			subsNoRevLiveUpNoResponseEntityBodyMap.put("takenmTime", this.takenmTime);
		}
		if (super.isNotEmpty(this.liveUpStatus)) {
			// 排队状态 0取号中 1等候中 2正在办理业务 3已办理完成
			subsNoRevLiveUpNoResponseEntityBodyMap.put("liveUpStatus", this.liveUpStatus);
		}
		if (super.isNotEmpty(this.outletsCnName)) {
			// 网点中文名称
			subsNoRevLiveUpNoResponseEntityBodyMap.put("outletsCnName", this.outletsCnName);
		}
		if (super.isNotEmpty(this.outletsDobusiStartTime)) {
			// 网点营业开始时间
			subsNoRevLiveUpNoResponseEntityBodyMap.put("outletsDobusiStartTime", this.outletsDobusiStartTime);
		}
		if (super.isNotEmpty(this.outletsDobusiEndTime)) {
			// 网点营业结束时间
			subsNoRevLiveUpNoResponseEntityBodyMap.put("outletsDobusiEndTime", this.outletsDobusiEndTime);
		}
		if (super.isNotEmpty(this.outletsServerTel)) {
			// 网点服务电话
			subsNoRevLiveUpNoResponseEntityBodyMap.put("outletsServerTel", this.outletsServerTel);
		}
		if (super.isNotEmpty(this.outletsOutletsAddr)) {
			// 网点网点地址
			subsNoRevLiveUpNoResponseEntityBodyMap.put("outletsOutletsAddr", this.outletsOutletsAddr);
		}
		return subsNoRevLiveUpNoResponseEntityBodyMap;
	}

	/**
	 * @Map报文
	 */
	public void setSubsNoRevLiveUpNoResponseEntityMap(Map<String, Object> subsNoRevLiveUpNoResponseEntityMap) {

        this.setSubsNoRevLiveUpNoResponseEntityHeaderMap((Map<String, Object>) subsNoRevLiveUpNoResponseEntityMap.get("header"));
        this.setSubsNoRevLiveUpNoResponseEntityBodyMap((Map<String, Object>) subsNoRevLiveUpNoResponseEntityMap.get("body"));
	}

	/**
	 * @报文头Map报文
	 */
	public void setSubsNoRevLiveUpNoResponseEntityHeaderMap(Map<String, Object> subsNoRevLiveUpNoResponseEntityHeaderMap) {

        super.setRespEntityMap(subsNoRevLiveUpNoResponseEntityHeaderMap);
	}

	/**
	 * @报文体Map报文
	 */
	public void setSubsNoRevLiveUpNoResponseEntityBodyMap(Map<String, Object> subsNoRevLiveUpNoResponseEntityBodyMap) {

		// 错误码
		if (super.isNotEmpty(subsNoRevLiveUpNoResponseEntityBodyMap.get("errorCode"))) {
			this.errorCode = objToString(subsNoRevLiveUpNoResponseEntityBodyMap.get("errorCode"));
		}

		// 错误信息
		if (super.isNotEmpty(subsNoRevLiveUpNoResponseEntityBodyMap.get("errorMsg"))) {
			this.errorMsg = objToString(subsNoRevLiveUpNoResponseEntityBodyMap.get("errorMsg"));
		}

		// 随机字符串
		if (super.isNotEmpty(subsNoRevLiveUpNoResponseEntityBodyMap.get("nonceStr"))) {
			this.nonceStr = objToString(subsNoRevLiveUpNoResponseEntityBodyMap.get("nonceStr"));
		}

		// 业务名称
		if (super.isNotEmpty(subsNoRevLiveUpNoResponseEntityBodyMap.get("businessName"))) {
			this.businessName = objToString(subsNoRevLiveUpNoResponseEntityBodyMap.get("businessName"));
		}

		// 排队号
		if (super.isNotEmpty(subsNoRevLiveUpNoResponseEntityBodyMap.get("liveUpNo"))) {
			this.liveUpNo = objToString(subsNoRevLiveUpNoResponseEntityBodyMap.get("liveUpNo"));
		}

		// 可办理窗口
		if (super.isNotEmpty(subsNoRevLiveUpNoResponseEntityBodyMap.get("canHandleWindow"))) {
			this.canHandleWindow = objToString(subsNoRevLiveUpNoResponseEntityBodyMap.get("canHandleWindow"));
		}

		// 等待人数
		if (super.isNotEmpty(subsNoRevLiveUpNoResponseEntityBodyMap.get("waitNemop"))) {
			this.waitNemop = objToString(subsNoRevLiveUpNoResponseEntityBodyMap.get("waitNemop"));
		}

		// 网点总等待人数
		if (super.isNotEmpty(subsNoRevLiveUpNoResponseEntityBodyMap.get("outletsTotalWaitNemop"))) {
			this.outletsTotalWaitNemop = objToString(subsNoRevLiveUpNoResponseEntityBodyMap.get("outletsTotalWaitNemop"));
		}

		// 队列号校验码
		if (super.isNotEmpty(subsNoRevLiveUpNoResponseEntityBodyMap.get("liveUpCheckNo"))) {
			this.liveUpCheckNo = objToString(subsNoRevLiveUpNoResponseEntityBodyMap.get("liveUpCheckNo"));
		}

		// 取号时间
		if (super.isNotEmpty(subsNoRevLiveUpNoResponseEntityBodyMap.get("takenmTime"))) {
			this.takenmTime = objToString(subsNoRevLiveUpNoResponseEntityBodyMap.get("takenmTime"));
		}

		// 排队状态 0取号中 1等候中 2正在办理业务 3已办理完成
		if (super.isNotEmpty(subsNoRevLiveUpNoResponseEntityBodyMap.get("liveUpStatus"))) {
			this.liveUpStatus = objToString(subsNoRevLiveUpNoResponseEntityBodyMap.get("liveUpStatus"));
		}

		// 网点中文名称
		if (super.isNotEmpty(subsNoRevLiveUpNoResponseEntityBodyMap.get("outletsCnName"))) {
			this.outletsCnName = objToString(subsNoRevLiveUpNoResponseEntityBodyMap.get("outletsCnName"));
		}

		// 网点营业开始时间
		if (super.isNotEmpty(subsNoRevLiveUpNoResponseEntityBodyMap.get("outletsDobusiStartTime"))) {
			this.outletsDobusiStartTime = objToString(subsNoRevLiveUpNoResponseEntityBodyMap.get("outletsDobusiStartTime"));
		}

		// 网点营业结束时间
		if (super.isNotEmpty(subsNoRevLiveUpNoResponseEntityBodyMap.get("outletsDobusiEndTime"))) {
			this.outletsDobusiEndTime = objToString(subsNoRevLiveUpNoResponseEntityBodyMap.get("outletsDobusiEndTime"));
		}

		// 网点服务电话
		if (super.isNotEmpty(subsNoRevLiveUpNoResponseEntityBodyMap.get("outletsServerTel"))) {
			this.outletsServerTel = objToString(subsNoRevLiveUpNoResponseEntityBodyMap.get("outletsServerTel"));
		}

		// 网点网点地址
		if (super.isNotEmpty(subsNoRevLiveUpNoResponseEntityBodyMap.get("outletsOutletsAddr"))) {
			this.outletsOutletsAddr = objToString(subsNoRevLiveUpNoResponseEntityBodyMap.get("outletsOutletsAddr"));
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
		if (this.isNotEmpty(this.liveUpStatus) && this.liveUpStatus.length() > 12) {
			super.setMessage("该请求参数liveUpStatus:[" + this.liveUpStatus + "]超过规定最大长度（12位）！");
			return false;
		}
		return true;
	}

	public String toString() {
		StringBuilder sb = new StringBuilder();
		if(super.isNotEmpty(businessName)) {
			sb.append("&businessName=" + businessName);
		}
		if(super.isNotEmpty(canHandleWindow)) {
			sb.append("&canHandleWindow=" + canHandleWindow);
		}
		if(super.isNotEmpty(errorCode)) {
			sb.append("&errorCode=" + errorCode);
		}
		if(super.isNotEmpty(errorMsg)) {
			sb.append("&errorMsg=" + errorMsg);
		}
		if(super.isNotEmpty(liveUpCheckNo)) {
			sb.append("&liveUpCheckNo=" + liveUpCheckNo);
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
