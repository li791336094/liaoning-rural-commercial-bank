package com.cn.lnrcc.mshop.dock.inside.directc.wgs;

import java.util.Map;

/**
 * @金信微金融--对接服务层--内部直连--wgs--吃货地图--服务类
 * @author 包洪利
 */
public interface MshopDockInsideDirectcWgsFoodMapInterface {

//  /** 金信微金融--对接服务层--内部直连--wgs--吃货地图--服务接口 */
//  @Reference(timeout = 120000)
//  private MshopDockInsideDirectcWgsFoodMapInterface mshopDockInsideDirectcWgsFoodMapInterface;

    /**
     * @获取附近商户列表
     * @param mpParam
     * @throws Exception
     */
    public Map<String, Object> getNearbyMchntList(Map<String, Object> mpParam) throws Exception;
    
}
