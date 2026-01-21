package com.cn.lnrcc.mshop.dock.esb.entity.bss;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import com.cn.lnrcc.mshop.dock.esb.entity.MshopDockEsbCommonEntity;

/**
 * @金信微金融--对接层--ESB代理--智能厅堂系统--通用--应答--实体
 * @author 包洪利
 */
public class MshopDockEsbBSSCommonRespEntity extends MshopDockEsbCommonEntity implements Serializable {

    private static final long serialVersionUID = 1L;

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbBSSCommonRespEntityMap() {

		Map<String, Object> mshopDockEsbBSSCommonRespEntityMap = new HashMap<String, Object>();
		return mshopDockEsbBSSCommonRespEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbBSSCommonRespEntityMap(Map<String, Object> mshopDockEsbBSSCommonRespEntityMap) {

	}

}
