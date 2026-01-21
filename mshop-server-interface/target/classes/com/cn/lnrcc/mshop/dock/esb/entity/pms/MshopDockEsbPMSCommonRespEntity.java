package com.cn.lnrcc.mshop.dock.esb.entity.pms;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import com.cn.lnrcc.mshop.dock.esb.entity.MshopDockEsbCommonEntity;

/**
 * @金信微金融--对接服务层--ESB代理--产品营销平台--通用--应答--实体
 * @author 包洪利
 */
public class MshopDockEsbPMSCommonRespEntity extends MshopDockEsbCommonEntity implements Serializable {

    private static final long serialVersionUID = 1L;

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbPMSCommonRespEntityMap() {

		Map<String, Object> mshopDockEsbPMSCommonRespEntityMap = new HashMap<String, Object>();
		return mshopDockEsbPMSCommonRespEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbPMSCommonRespEntityMap(Map<String, Object> mshopDockEsbPMSCommonRespEntityMap) {

	}

}
