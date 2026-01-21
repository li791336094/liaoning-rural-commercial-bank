package com.cn.lnrcc.mshop.dock.esb.entity.wms;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import com.cn.lnrcc.mshop.dock.esb.entity.MshopDockEsbCommonEntity;

/**
 * @金信微金融--对接服务层--ESB代理--理财销售系统系统报文头--通用--应答--实体
 * @author 包洪利
 * @version V1.0
 */
public class MshopDockEsbWMSCommonRespEntity extends MshopDockEsbCommonEntity implements Serializable {

    private static final long serialVersionUID = 1L;

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbWMSCommonRespEntityMap() {

		Map<String, Object> mshopDockEsbWMSCommonRespEntityMap = new HashMap<String, Object>();
		return mshopDockEsbWMSCommonRespEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbWMSCommonRespEntityMap(Map<String, Object> mshopDockEsbWMSCommonRespEntityMap) {

	}

}
