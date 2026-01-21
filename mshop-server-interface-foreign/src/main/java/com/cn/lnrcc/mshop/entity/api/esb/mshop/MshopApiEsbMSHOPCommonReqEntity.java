package com.cn.lnrcc.mshop.entity.api.esb.mshop;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import com.cn.lnrcc.mshop.entity.api.esb.MshopApiEsbCommonEntity;

/**
 * @金信微金融--API接口层--ESB代理--金融微店--通用--请求--实体
 * @author 包洪利
 */
public class MshopApiEsbMSHOPCommonReqEntity extends MshopApiEsbCommonEntity implements Serializable {

    private static final long serialVersionUID = 1L;

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopApiEsbMSHOPCommonReqEntityMap() {

		Map<String, Object> mshopApiEsbMSHOPCommonReqEntityMap = new HashMap<String, Object>();
		return mshopApiEsbMSHOPCommonReqEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopApiEsbMSHOPCommonReqEntityMap(Map<String, Object> mshopApiEsbMSHOPCommonReqEntityMap) {

	}

}
