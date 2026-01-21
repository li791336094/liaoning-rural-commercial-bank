package com.cn.lnrcc.mshop.bean.task;

import java.io.Serializable;

/**
 * @数据层--批量处理管理表
 * @author 包洪利
 * @date 2022-08-21 15:53:12
 */
public class TblBatchHandleMng extends TblBatchHandleMngKey implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 批量名称 */
    private String batchName = null;

    /** 业务名称 */
    private String serviceName = null;

    /** 上级批量ID */
    private String upBatchId = null;

    /** 上级业务ID */
    private String upServiceId = null;

    /** 执行日期 */
    private String exeDate = null;

    /** 批量状态 0-等待中，1-开始，2-报错，3-成功 */
    private String batchStatus = null;

    /** 执行开始时间 */
    private String exeStartDate = null;

    /** 执行结束时间 */
    private String exeEndDate = null;

    /** 批量生效 0-生效、1-失效 */
    private String batchEffect = null;

    /** 批量模式 0-自动（连续跑到正常日期） 1-手动（一天一天跑） */
    private String batchMode = null;

    /** 批量集群模式 0-非集群（或空） 1-集群 */
    private String batchCollGroupMode = null;

    /** 批量执行模式 0-单节点（或空） */
    private String batchExeMode = null;

    /** 批量调度模式 0-定时任务（或空） 1-外部调用 2-轮询任务 */
    private String batchDispMode = null;

    /** 批量执行节点 */
    private String batchExeNode = null;

    /** 批量执行表达式 */
    private String batchExeExpres = null;

    /** 批量类型 0-备份 1-删除 2-统计 3-整理数据 */
    private String batchType = null;

    /** 批量条件 */
    private String batchCondit = null;

    /** 批量说明 */
    private String batchExplain = null;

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
	 * @return 批量名称
	 */
	public String getBatchName() {
		return this.batchName;
	}

	/**
	 * @param 批量名称
	 */
	public void setBatchName(String batchName) {
		this.batchName = batchName;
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
	 * @return 上级批量ID
	 */
	public String getUpBatchId() {
		return this.upBatchId;
	}

	/**
	 * @param 上级批量ID
	 */
	public void setUpBatchId(String upBatchId) {
		this.upBatchId = upBatchId;
	}

	/**
	 * @return 上级业务ID
	 */
	public String getUpServiceId() {
		return this.upServiceId;
	}

	/**
	 * @param 上级业务ID
	 */
	public void setUpServiceId(String upServiceId) {
		this.upServiceId = upServiceId;
	}

	/**
	 * @return 执行日期
	 */
	public String getExeDate() {
		return this.exeDate;
	}

	/**
	 * @param 执行日期
	 */
	public void setExeDate(String exeDate) {
		this.exeDate = exeDate;
	}

	/**
	 * @return 批量状态 0-等待中，1-开始，2-报错，3-成功
	 */
	public String getBatchStatus() {
		return this.batchStatus;
	}

	/**
	 * @param 批量状态 0-等待中，1-开始，2-报错，3-成功
	 */
	public void setBatchStatus(String batchStatus) {
		this.batchStatus = batchStatus;
	}

	/**
	 * @return 执行开始时间
	 */
	public String getExeStartDate() {
		return this.exeStartDate;
	}

	/**
	 * @param 执行开始时间
	 */
	public void setExeStartDate(String exeStartDate) {
		this.exeStartDate = exeStartDate;
	}

	/**
	 * @return 执行结束时间
	 */
	public String getExeEndDate() {
		return this.exeEndDate;
	}

	/**
	 * @param 执行结束时间
	 */
	public void setExeEndDate(String exeEndDate) {
		this.exeEndDate = exeEndDate;
	}

	/**
	 * @return 批量生效 0-生效、1-失效
	 */
	public String getBatchEffect() {
		return this.batchEffect;
	}

	/**
	 * @param 批量生效 0-生效、1-失效
	 */
	public void setBatchEffect(String batchEffect) {
		this.batchEffect = batchEffect;
	}

	/**
	 * @return 批量模式 0-自动（连续跑到正常日期） 1-手动（一天一天跑）
	 */
	public String getBatchMode() {
		return this.batchMode;
	}

	/**
	 * @param 批量模式 0-自动（连续跑到正常日期） 1-手动（一天一天跑）
	 */
	public void setBatchMode(String batchMode) {
		this.batchMode = batchMode;
	}

	/**
	 * @return 批量集群模式 0-非集群（或空） 1-集群
	 */
	public String getBatchCollGroupMode() {
		return this.batchCollGroupMode;
	}

	/**
	 * @param 批量集群模式 0-非集群（或空） 1-集群
	 */
	public void setBatchCollGroupMode(String batchCollGroupMode) {
		this.batchCollGroupMode = batchCollGroupMode;
	}

	/**
	 * @return 批量执行模式 0-单节点（或空）
	 */
	public String getBatchExeMode() {
		return this.batchExeMode;
	}

	/**
	 * @param 批量执行模式 0-单节点（或空）
	 */
	public void setBatchExeMode(String batchExeMode) {
		this.batchExeMode = batchExeMode;
	}

	/**
	 * @return 批量调度模式 0-定时任务（或空） 1-外部调用 2-轮询任务
	 */
	public String getBatchDispMode() {
		return this.batchDispMode;
	}

	/**
	 * @param 批量调度模式 0-定时任务（或空） 1-外部调用 2-轮询任务
	 */
	public void setBatchDispMode(String batchDispMode) {
		this.batchDispMode = batchDispMode;
	}

	/**
	 * @return 批量执行节点
	 */
	public String getBatchExeNode() {
		return this.batchExeNode;
	}

	/**
	 * @param 批量执行节点
	 */
	public void setBatchExeNode(String batchExeNode) {
		this.batchExeNode = batchExeNode;
	}

	/**
	 * @return 批量执行表达式
	 */
	public String getBatchExeExpres() {
		return this.batchExeExpres;
	}

	/**
	 * @param 批量执行表达式
	 */
	public void setBatchExeExpres(String batchExeExpres) {
		this.batchExeExpres = batchExeExpres;
	}

	/**
	 * @return 批量类型 0-备份 1-删除 2-统计 3-整理数据
	 */
	public String getBatchType() {
		return this.batchType;
	}

	/**
	 * @param 批量类型 0-备份 1-删除 2-统计 3-整理数据
	 */
	public void setBatchType(String batchType) {
		this.batchType = batchType;
	}

	/**
	 * @return 批量条件
	 */
	public String getBatchCondit() {
		return this.batchCondit;
	}

	/**
	 * @param 批量条件
	 */
	public void setBatchCondit(String batchCondit) {
		this.batchCondit = batchCondit;
	}

	/**
	 * @return 批量说明
	 */
	public String getBatchExplain() {
		return this.batchExplain;
	}

	/**
	 * @param 批量说明
	 */
	public void setBatchExplain(String batchExplain) {
		this.batchExplain = batchExplain;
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
