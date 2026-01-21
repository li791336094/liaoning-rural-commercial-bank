package com.cn.lnrcc.mshop.bean.mobile;

import java.io.Serializable;

/**
 * @数据层--营销线索管理表--数据块实体
 * @author 包洪利
 * @date 2022-11-14 10:18:35
 */
public class TblMarketClueMngWithBLOBs extends TblMarketClueMng implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 客户经理列表 Json格式(客户经理ID，操作，时间) */
    private String custMngList = null;

    /** 客户线索标签 */
    private String custClueTag = null;

    /** 预留9 */
    private String reserve9 = null;

    /** 预留10 */
    private String reserve10 = null;

	/**
	 * @return 客户经理列表 Json格式(客户经理ID，操作，时间)
	 */
	public String getCustMngList() {
		return this.custMngList;
	}

	/**
	 * @param 客户经理列表 Json格式(客户经理ID，操作，时间)
	 */
	public void setCustMngList(String custMngList) {
		this.custMngList = custMngList;
	}

	/**
	 * @return 客户线索标签
	 */
	public String getCustClueTag() {
		return this.custClueTag;
	}

	/**
	 * @param 客户线索标签
	 */
	public void setCustClueTag(String custClueTag) {
		this.custClueTag = custClueTag;
	}

	/**
	 * @return 预留9
	 */
	public String getReserve9() {
		return this.reserve9;
	}

	/**
	 * @param 预留9
	 */
	public void setReserve9(String reserve9) {
		this.reserve9 = reserve9;
	}

	/**
	 * @return 预留10
	 */
	public String getReserve10() {
		return this.reserve10;
	}

	/**
	 * @param 预留10
	 */
	public void setReserve10(String reserve10) {
		this.reserve10 = reserve10;
	}

}
