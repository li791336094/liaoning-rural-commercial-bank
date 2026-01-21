package com.cn.lnrcc.mshop.bean.task;

import java.io.Serializable;

/**
 * @数据层--批量处理日志表
 * @author 包洪利
 * @date 2022-08-21 15:53:12
 */
public class TblBatchHandleLog implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 日志ID */
    private String logId = null;

    /** 日志状态 0开始 1处理中 2结束 */
    private String logStatus = null;

    /** 批量执行日期 */
    private String exeDate = null;

    /** 批量ID */
    private String batchId = null;

    /** 业务ID */
    private String serviceId = null;

    /** 日志产生IP */
    private String logMakeIp = null;

    /** 日志产生主机名 */
    private String logMakeHostName = null;

    /** 日志内容 */
    private String logNote = null;

    /** 日志产生日期 */
    private String logMakeDate = null;

    /** 日志产生时间 */
    private String logMakeTime = null;

    /** 预留1 */
    private String reserve1 = null;

    /** 预留2 */
    private String reserve2 = null;

    /** 预留3 */
    private String reserve3 = null;

    /** 预留4 */
    private String reserve4 = null;

    /** 预留5 */
    private String reserve5 = null;

    /** 更新用户 */
    private String recUpdUsrId = null;

    /** 创建用户 */
    private String recCrtUsrId = null;

    /** 更新时间 */
    private String recUpdTs = null;

    /** 创建时间 */
    private String recCrtTs = null;

	/**
	 * @return 日志ID
	 */
	public String getLogId() {
		return this.logId;
	}

	/**
	 * @param 日志ID
	 */
	public void setLogId(String logId) {
		this.logId = logId;
	}

	/**
	 * @return 日志状态 0开始 1处理中 2结束
	 */
	public String getLogStatus() {
		return this.logStatus;
	}

	/**
	 * @param 日志状态 0开始 1处理中 2结束
	 */
	public void setLogStatus(String logStatus) {
		this.logStatus = logStatus;
	}

	/**
	 * @return 批量执行日期
	 */
	public String getExeDate() {
		return this.exeDate;
	}

	/**
	 * @param 批量执行日期
	 */
	public void setExeDate(String exeDate) {
		this.exeDate = exeDate;
	}

	/**
	 * @return 批量ID
	 */
	public String getBatchId() {
		return this.batchId;
	}

	/**
	 * @param 批量ID
	 */
	public void setBatchId(String batchId) {
		this.batchId = batchId;
	}

	/**
	 * @return 业务ID
	 */
	public String getServiceId() {
		return this.serviceId;
	}

	/**
	 * @param 业务ID
	 */
	public void setServiceId(String serviceId) {
		this.serviceId = serviceId;
	}

	/**
	 * @return 日志产生IP
	 */
	public String getLogMakeIp() {
		return this.logMakeIp;
	}

	/**
	 * @param 日志产生IP
	 */
	public void setLogMakeIp(String logMakeIp) {
		this.logMakeIp = logMakeIp;
	}

	/**
	 * @return 日志产生主机名
	 */
	public String getLogMakeHostName() {
		return this.logMakeHostName;
	}

	/**
	 * @param 日志产生主机名
	 */
	public void setLogMakeHostName(String logMakeHostName) {
		this.logMakeHostName = logMakeHostName;
	}

	/**
	 * @return 日志内容
	 */
	public String getLogNote() {
		return this.logNote;
	}

	/**
	 * @param 日志内容
	 */
	public void setLogNote(String logNote) {
		this.logNote = logNote;
	}

	/**
	 * @return 日志产生日期
	 */
	public String getLogMakeDate() {
		return this.logMakeDate;
	}

	/**
	 * @param 日志产生日期
	 */
	public void setLogMakeDate(String logMakeDate) {
		this.logMakeDate = logMakeDate;
	}

	/**
	 * @return 日志产生时间
	 */
	public String getLogMakeTime() {
		return this.logMakeTime;
	}

	/**
	 * @param 日志产生时间
	 */
	public void setLogMakeTime(String logMakeTime) {
		this.logMakeTime = logMakeTime;
	}

	/**
	 * @return 预留1
	 */
	public String getReserve1() {
		return this.reserve1;
	}

	/**
	 * @param 预留1
	 */
	public void setReserve1(String reserve1) {
		this.reserve1 = reserve1;
	}

	/**
	 * @return 预留2
	 */
	public String getReserve2() {
		return this.reserve2;
	}

	/**
	 * @param 预留2
	 */
	public void setReserve2(String reserve2) {
		this.reserve2 = reserve2;
	}

	/**
	 * @return 预留3
	 */
	public String getReserve3() {
		return this.reserve3;
	}

	/**
	 * @param 预留3
	 */
	public void setReserve3(String reserve3) {
		this.reserve3 = reserve3;
	}

	/**
	 * @return 预留4
	 */
	public String getReserve4() {
		return this.reserve4;
	}

	/**
	 * @param 预留4
	 */
	public void setReserve4(String reserve4) {
		this.reserve4 = reserve4;
	}

	/**
	 * @return 预留5
	 */
	public String getReserve5() {
		return this.reserve5;
	}

	/**
	 * @param 预留5
	 */
	public void setReserve5(String reserve5) {
		this.reserve5 = reserve5;
	}

	/**
	 * @return 更新用户
	 */
	public String getRecUpdUsrId() {
		return this.recUpdUsrId;
	}

	/**
	 * @param 更新用户
	 */
	public void setRecUpdUsrId(String recUpdUsrId) {
		this.recUpdUsrId = recUpdUsrId;
	}

	/**
	 * @return 创建用户
	 */
	public String getRecCrtUsrId() {
		return this.recCrtUsrId;
	}

	/**
	 * @param 创建用户
	 */
	public void setRecCrtUsrId(String recCrtUsrId) {
		this.recCrtUsrId = recCrtUsrId;
	}

	/**
	 * @return 更新时间
	 */
	public String getRecUpdTs() {
		return this.recUpdTs;
	}

	/**
	 * @param 更新时间
	 */
	public void setRecUpdTs(String recUpdTs) {
		this.recUpdTs = recUpdTs;
	}

	/**
	 * @return 创建时间
	 */
	public String getRecCrtTs() {
		return this.recCrtTs;
	}

	/**
	 * @param 创建时间
	 */
	public void setRecCrtTs(String recCrtTs) {
		this.recCrtTs = recCrtTs;
	}

}
