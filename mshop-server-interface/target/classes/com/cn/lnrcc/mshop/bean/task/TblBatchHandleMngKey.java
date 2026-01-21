package com.cn.lnrcc.mshop.bean.task;

import java.io.Serializable;

/**
 * @数据层--批量处理管理表--主键实体
 * @author 包洪利
 * @date 2022-08-21 15:53:12
 */
public class TblBatchHandleMngKey implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 批量ID */
    private String batchId = null;

    /** 业务ID */
    private String serviceId = null;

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

}
