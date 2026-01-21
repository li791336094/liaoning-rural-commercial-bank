package com.cn.lnrcc.mshop.entity.api.esb.mshop;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import com.cn.lnrcc.mshop.entity.api.esb.MshopApiEsbCommonEntity;

/**
 * @金信微金融--API接口层--ESB代理--金融微店--通用--应答--实体
 * @author 包洪利
 */
public class MshopApiEsbMSHOPCommonRespEntity extends MshopApiEsbCommonEntity implements Serializable {

    private static final long serialVersionUID = 1L;

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopApiEsbMSHOPCommonRespEntityMap() {

		Map<String, Object> mshopApiEsbMSHOPCommonRespEntityMap = new HashMap<String, Object>();
		return mshopApiEsbMSHOPCommonRespEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopApiEsbMSHOPCommonRespEntityMap(Map<String, Object> mshopApiEsbMSHOPCommonRespEntityMap) {

	}

}
