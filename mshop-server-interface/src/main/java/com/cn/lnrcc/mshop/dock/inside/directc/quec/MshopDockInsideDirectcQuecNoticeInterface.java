package com.cn.lnrcc.mshop.dock.inside.directc.quec;

import java.util.Map;

/**
 * @金信微金融--对接服务层--内部直连--排队叫号系统--通知--服务接口
 * @author 包洪利
 */
public interface MshopDockInsideDirectcQuecNoticeInterface {

//	/** 金信微金融--对接服务层--内部直连--排队叫号系统--通知--服务接口 */
//	@Reference(timeout = 120000)
//	private MshopDockInsideDirectcQuecNoticeInterface mshopDockInsideDirectcQuecNoticeInterface;

    /**
     * jiang66 2022-07-11 初版
     * @调用排队叫号系统-推送叫号
     * @param mpParam 金信微金融--对接服务层--内部直连--排队叫号系统--推送叫号--请求--实体
     * @return rspParam 金信微金融--对接服务层--内部直连--排队叫号系统--推送叫号--应答--实体
     * @throws Exception
     */
	public boolean callLiveUpConsumer(Map<String, Object> mpParam) throws Exception;

}
