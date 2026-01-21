package com.cn.lnrcc.mshop.service.comprs.mng;

import java.util.Map;

/**
 * @金信微金融综合管理排队管理服务接口
 * @author 包洪利
 */
public interface MshopComprsMngLiveUpMngInterface {

//	/** 金信微金融综合管理排队管理服务接口 */
//	@Reference(timeout = 120000)
//	private MshopComprsMngLiveUpMngInterface mshopComprsMngLiveUpMngInterface;
	
    /**
     * @客户实时排队取号
  	 * @param mpParam 请求参数
  	 * @return
  	 * @throws Exception
     */
    public Map<String, Object> custRtimeLiveUpTakenm(Map<String, Object> mpParam) throws Exception;
	
    /**
     * @客户经理实时排队取号
  	 * @param mpParam 请求参数
  	 * @return
  	 * @throws Exception
     */
    public Map<String, Object> custMngRtimeLiveUpTakenm(Map<String, Object> mpParam) throws Exception;
	
    /**
     * @查询客户经理代叫号列表
  	 * @param mpParam 请求参数
  	 * @return
  	 * @throws Exception
     */
    public Map<String, Object> queryCustMngCallNoList(Map<String, Object> mpParam) throws Exception;
	
    /**
     * @查询客户实时排队信息
  	 * @param mpParam 请求参数
  	 * @return
  	 * @throws Exception
     */
    public Map<String, Object> queryCustRtimeLiveUpInfo(Map<String, Object> mpParam) throws Exception;
	
    /**
     * @查询客户经理实时排队信息
  	 * @param mpParam 请求参数
  	 * @return
  	 * @throws Exception
     */
    public Map<String, Object> queryCustMngRtimeLiveUpInfo(Map<String, Object> mpParam) throws Exception;
    
    /**
     * @预约号转排队号
  	 * @param mpParam 请求参数
  	 * @return
  	 * @throws Exception
     */
    public Map<String, Object> subsNoRevLiveUpNo(Map<String, Object> mpParam) throws Exception;
    
    /**
     * @分发柜面实时取号通知消息
  	 * @param mpParam 请求参数
  	 * @return
  	 * @throws Exception
     */
    public boolean distbFtsRtimeTakenmNoticeNews(Map<String, Object> mpParam) throws Exception;
}
