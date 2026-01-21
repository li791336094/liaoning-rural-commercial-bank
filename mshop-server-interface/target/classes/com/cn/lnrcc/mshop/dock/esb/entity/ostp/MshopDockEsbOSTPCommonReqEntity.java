package com.cn.lnrcc.mshop.dock.esb.entity.ostp;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import com.cn.lnrcc.mshop.dock.esb.entity.MshopDockEsbCommonEntity;

/**
 * @金信微金融--对接层--ESB代理--自训练平台--通用--请求--实体
 * @author 包洪利
 */
public class MshopDockEsbOSTPCommonReqEntity extends MshopDockEsbCommonEntity implements Serializable {

    private static final long serialVersionUID = 1L;

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbOSTPCommonReqEntityMap() {

		Map<String, Object> mshopDockEsbOSTPCommonReqEntityMap = new HashMap<String, Object>();
		return mshopDockEsbOSTPCommonReqEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbOSTPCommonReqEntityMap(Map<String, Object> mshopDockEsbOSTPCommonReqEntityMap) {

	}

}
