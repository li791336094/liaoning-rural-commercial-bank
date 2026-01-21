package com.cn.lnrcc.mshop.dock.inside.directc.qws;

import java.util.Map;

/**
 * @金信微金融--对接服务层--内部直连--qws--查询--服务接口
 * @author 包洪利
 */
public interface MshopDockInsideDirectcQwsQueryInterface {

//  /** 金信微金融--对接服务层--内部直连--qws--查询--服务接口 */
//  @Reference(timeout = 120000)
//  private MshopDockInsideDirectcQwsQueryInterface mshopDockInsideDirectcQwsQueryInterface;
    
    /**
     * @根据人力资源编号获取企微客户经理信息
     * @param merchantId 企业ID
     * @param hrNum 人力资源编号
     * @throws Exception
     */
    public Map<String, Object> getQwsTokenInfo(int merchantId, String hrNum) throws Exception;
    
}
