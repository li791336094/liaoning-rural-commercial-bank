package com.cn.lnrcc.mshop.dock.esb.entity.ecif;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/**
 * @金信微金融--对接层--ESB代理--企业级客户信息管理系统--通用客户信息管理--客户UNIONID信息新增及维护--应答--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-C012000429-客户UNIONID信息新增及维护V1.0.xlsx
 */
public class MshopDockEsbECIFC012000429RespEntity extends MshopDockEsbECIFCommonRespEntity implements Serializable {

    private static final long serialVersionUID = 1L;

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbECIFC012000429RespEntityMap() {

		Map<String, Object> mshopDockEsbECIFC012000429RespEntityMap = new HashMap<String, Object>();
		return mshopDockEsbECIFC012000429RespEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbECIFC012000429RespEntityMap(Map<String, Object> mshopDockEsbECIFC012000429RespEntityMap) {

	}

}
