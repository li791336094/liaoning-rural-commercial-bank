package com.cn.lnrcc.mshop.service.comprs.mng;

import java.util.Map;

/**
 * @金信微金融综合管理营销管理服务接口
 * @author 包洪利
 */
public interface MshopComprsMngMarketMngInterface {

//	/** 金信微金融综合管理营销管理服务接口 */
//	@Reference(timeout = 120000)
//	private MshopComprsMngMarketMngInterface mshopComprsMngMarketMngInterface;

	/**
	 * @整理收集营销数据
	 * @param mpParam
	 * @return
	 * @throws Exception
	 */
	public boolean arrangeCollectMarketData(Map<String, Object> mpParam) throws Exception;
	
	/**
	 * @整理营销线索客户数据
	 * @param mpParam
	 * @return
	 * @throws Exception
	 */
	public boolean arrangeMarketClueCustData(Map<String, Object> mpParam) throws Exception;
	
	/**
	 * @营销线索推送
	 * @param mpParam
	 * @return
	 * @throws Exception
	 */
	public boolean marketCluePush(Map<String, Object> mpParam) throws Exception;
}
