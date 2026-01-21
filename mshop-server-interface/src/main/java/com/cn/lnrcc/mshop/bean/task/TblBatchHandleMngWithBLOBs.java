package com.cn.lnrcc.mshop.bean.task;

import java.io.Serializable;

/**
 * @数据层--批量处理管理表--数据块实体
 * @author 包洪利
 * @date 2022-08-21 15:53:12
 */
public class TblBatchHandleMngWithBLOBs extends TblBatchHandleMng implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 批量参数Json-Map格式 */
    private String batchParam = null;

    /** 批量报错日志 */
    private String batchErrorLog = null;

	/**
	 * @return 批量参数Json-Map格式
	 */
	public String getBatchParam() {
		return this.batchParam;
	}

	/**
	 * @param 批量参数Json-Map格式
	 */
	public void setBatchParam(String batchParam) {
		this.batchParam = batchParam;
	}

	/**
	 * @return 批量报错日志
	 */
	public String getBatchErrorLog() {
		return this.batchErrorLog;
	}

	/**
	 * @param 批量报错日志
	 */
	public void setBatchErrorLog(String batchErrorLog) {
		this.batchErrorLog = batchErrorLog;
	}

}
