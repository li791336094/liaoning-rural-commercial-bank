package com.cn.lnrcc.mshop.dock.inside.directc.infs;

import java.util.Map;

/**
 * @金信微金融--对接服务层--内部直连--infs普惠金融--外呼推送模板数据--服务接口
 * @author nty
 */
public interface MshopDockInsideDirectcInfsPushOutboundInterface {

	
    /**
     * @调用开放平台--客户签约查询
     * @param mpParam 金信微金融--对接服务层--内部直连--开放平台--客户签约查询--请求--实体
     * @return rspParam 金信微金融--对接服务层--内部直连--infs普惠金融--外呼推送模板数据--应答--实体
     * @throws Exception
     */
	public Map<String, Object> PushOutbound(Map<String, Object> mpParam) throws Exception;
}
