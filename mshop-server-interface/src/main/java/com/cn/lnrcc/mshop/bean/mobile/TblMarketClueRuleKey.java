package com.cn.lnrcc.mshop.bean.mobile;

import java.io.Serializable;

/**
 * @数据层--营销线索规则表--主键实体
 * @author 包洪利
 * @date 2022-11-19 13:26:13
 */
public class TblMarketClueRuleKey implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 线索类型 */
    private String clueType = null;

    /** 法人机构 */
    private String artifOrg = null;

    /** 网点机构 */
    private String outletsOrg = null;

	/**
	 * @return 线索类型
	 */
	public String getClueType() {
		return this.clueType;
	}

	/**
	 * @param 线索类型
	 */
	public void setClueType(String clueType) {
		this.clueType = clueType;
	}

	/**
	 * @return 法人机构
	 */
	public String getArtifOrg() {
		return this.artifOrg;
	}

	/**
	 * @param 法人机构
	 */
	public void setArtifOrg(String artifOrg) {
		this.artifOrg = artifOrg;
	}

	/**
	 * @return 网点机构
	 */
	public String getOutletsOrg() {
		return this.outletsOrg;
	}

	/**
	 * @param 网点机构
	 */
	public void setOutletsOrg(String outletsOrg) {
		this.outletsOrg = outletsOrg;
	}

}
