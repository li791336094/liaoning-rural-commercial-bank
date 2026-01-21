package com.cn.lnrcc.mshop.dock.esb.entity.prms;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import com.cn.lnrcc.mshop.dock.esb.entity.MshopDockEsbCommonEntity;

/**
 * @金信微金融--对接层--ESB代理--个人零售业务营销平台--通用--应答--实体
 * @author 包洪利
 */
public class MshopDockEsbPRMSCommonRespEntity extends MshopDockEsbCommonEntity implements Serializable {

    private static final long serialVersionUID = 1L;

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbPRMSCommonRespEntityMap() {

		Map<String, Object> mshopDockEsbPRMSCommonRespEntityMap = new HashMap<String, Object>();
		return mshopDockEsbPRMSCommonRespEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbPRMSCommonRespEntityMap(Map<String, Object> mshopDockEsbPRMSCommonRespEntityMap) {

	}

}
