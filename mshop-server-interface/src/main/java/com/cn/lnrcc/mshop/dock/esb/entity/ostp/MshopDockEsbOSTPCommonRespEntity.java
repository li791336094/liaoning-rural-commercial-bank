package com.cn.lnrcc.mshop.dock.esb.entity.ostp;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import com.cn.lnrcc.mshop.dock.esb.entity.MshopDockEsbCommonEntity;

/**
 * @金信微金融--对接层--ESB代理--自训练平台--通用--应答--实体
 * @author 包洪利
 */
public class MshopDockEsbOSTPCommonRespEntity extends MshopDockEsbCommonEntity implements Serializable {

    private static final long serialVersionUID = 1L;

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbOSTPCommonRespEntityMap() {

		Map<String, Object> mshopDockEsbOSTPCommonRespEntityMap = new HashMap<String, Object>();
		return mshopDockEsbOSTPCommonRespEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbOSTPCommonRespEntityMap(Map<String, Object> mshopDockEsbOSTPCommonRespEntityMap) {

	}

}
