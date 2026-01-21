package com.cn.lnrcc.mshop.dock.esb.entity.bss;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import com.cn.lnrcc.mshop.dock.esb.entity.MshopDockEsbCommonEntity;

/**
 * @金信微金融--对接层--ESB代理--智能厅堂系统--通用--请求--实体
 * @author 包洪利
 */
public class MshopDockEsbBSSCommonReqEntity extends MshopDockEsbCommonEntity implements Serializable {

    private static final long serialVersionUID = 1L;

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbBSSCommonReqEntityMap() {

		Map<String, Object> mshopDockEsbBSSCommonReqEntityMap = new HashMap<String, Object>();
		return mshopDockEsbBSSCommonReqEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbBSSCommonReqEntityMap(Map<String, Object> mshopDockEsbBSSCommonReqEntityMap) {

	}

}
