package com.cn.lnrcc.mshop.dock.inside.directc.qws;

import java.util.Map;

/**
 * @金信微金融--对接服务层--内部直连--qws--推送--服务类
 * @author 包洪利
 */
public interface MshopDockInsideDirectcQwsPushInterface {

//  /** 金信微金融--对接服务层--内部直连--qws--推送--服务接口 */
//  @Reference(timeout = 120000)
//  private MshopDockInsideDirectcQwsPushInterface mshopDockInsideDirectcQwsPushInterface;
    
    /**
     * @推送客户营销线索信息
     * @param mpParam 参数
     * @throws Exception
     */
    public void pushCustMarketClueInfo(Map<String, Object> mpParam) throws Exception;
    
}
