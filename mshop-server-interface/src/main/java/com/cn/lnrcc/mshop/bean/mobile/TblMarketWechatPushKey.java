package com.cn.lnrcc.mshop.bean.mobile;

import java.io.Serializable;

/**
 * @数据层--营销微信推送表--主键实体
 * @author 包洪利
 * @date 2022-08-30 17:59:07
 */
public class TblMarketWechatPushKey implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 营销ID */
    private String marketId = null;

    /** 营销人员 */
    private String marketStaff = null;

	/**
	 * @return 营销ID
	 */
	public String getMarketId() {
		return this.marketId;
	}

	/**
	 * @param 营销ID
	 */
	public void setMarketId(String marketId) {
		this.marketId = marketId;
	}

	/**
	 * @return 营销人员
	 */
	public String getMarketStaff() {
		return this.marketStaff;
	}

	/**
	 * @param 营销人员
	 */
	public void setMarketStaff(String marketStaff) {
		this.marketStaff = marketStaff;
	}

}
