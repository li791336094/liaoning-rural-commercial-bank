package com.cn.lnrcc.mshop.bean.mobile;

import java.io.Serializable;

/**
 * @数据层--网点表--数据块实体
 * @author 包洪利
 * @date 2022-06-22 20:07:33
 */
public class ImNetworkWithBLOBs extends ImNetwork implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 地址 */
    private String location = null;

	/**
	 * @return 地址
	 */
	public String getLocation() {
		return this.location;
	}

	/**
	 * @param 地址
	 */
	public void setLocation(String location) {
		this.location = location;
	}

}
