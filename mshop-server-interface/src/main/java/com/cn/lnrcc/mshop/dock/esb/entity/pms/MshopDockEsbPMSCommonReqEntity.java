package com.cn.lnrcc.mshop.dock.esb.entity.pms;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import com.cn.lnrcc.mshop.dock.esb.entity.MshopDockEsbCommonEntity;

/**
 * @金信微金融--对接服务层--ESB代理--产品营销平台--通用--请求--实体
 * @author 包洪利
 */
public class MshopDockEsbPMSCommonReqEntity extends MshopDockEsbCommonEntity implements Serializable {

    private static final long serialVersionUID = 1L;

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbPMSCommonReqEntityMap() {

		Map<String, Object> mshopDockEsbPMSCommonReqEntityMap = new HashMap<String, Object>();
		return mshopDockEsbPMSCommonReqEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbPMSCommonReqEntityMap(Map<String, Object> mshopDockEsbPMSCommonReqEntityMap) {

	}

}
