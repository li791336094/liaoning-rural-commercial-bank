package com.cn.lnrcc.mshop.bean.mobile;

import java.io.Serializable;

/**
 * @数据层--营销线索规则表--数据块实体
 * @author 包洪利
 * @date 2022-11-19 13:26:13
 */
public class TblMarketClueRuleWithBLOBs extends TblMarketClueRule implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 线索规则 Json格式(每种类别格式不同) */
    private String clueRule = null;

    /** 预留4 */
    private String reserve4 = null;

	/**
	 * @return 线索规则 Json格式(每种类别格式不同)
	 */
	public String getClueRule() {
		return this.clueRule;
	}

	/**
	 * @param 线索规则 Json格式(每种类别格式不同)
	 */
	public void setClueRule(String clueRule) {
		this.clueRule = clueRule;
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

}
