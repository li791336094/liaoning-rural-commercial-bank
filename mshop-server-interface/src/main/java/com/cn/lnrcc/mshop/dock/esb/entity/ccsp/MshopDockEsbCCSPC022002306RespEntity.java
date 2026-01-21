package com.cn.lnrcc.mshop.dock.esb.entity.ccsp;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/**
 * @金信微金融--对接层--ESB代理--法人特色服务平台--客户自助排队管理--实时取号消息推送--应答--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-C022002306-实时取号消息推送V1.0.xlsx
 */
public class MshopDockEsbCCSPC022002306RespEntity extends MshopDockEsbCCSPCommonRespEntity implements Serializable {

    private static final long serialVersionUID = 1L;

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbCCSPC022002306RespEntityMap() {

		Map<String, Object> mshopDockEsbCCSPC022002306RespEntityMap = new HashMap<String, Object>();
		return mshopDockEsbCCSPC022002306RespEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbCCSPC022002306RespEntityMap(Map<String, Object> mshopDockEsbCCSPC022002306RespEntityMap) {

	}

}
