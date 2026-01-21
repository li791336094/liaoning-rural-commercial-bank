package com.cn.lnrcc.mshop.dock.esb.ecif;

import com.cn.lnrcc.mshop.dock.esb.entity.ecif.MshopDockEsbECIFC012000803ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.ecif.MshopDockEsbECIFC012000803RespEntity;

/**
 * @金信微金融--对接层--ESB代理--企业级客户信息管理系统--特殊名单管理--服务接口
 * @author 包洪利
 */
public interface MshopDockEsbECIFC0120008Interface {

//    /** 金信微金融--对接层--ESB代理--企业级客户信息管理系统--特殊名单管理--服务接口 */
//    @Reference(timeout = 120000)
//    private MshopDockEsbECIFC0120008Interface mshopDockEsbECIFC0120008Interface;

    /**
     * @调用特殊名单信息查询是否存在
     * @param mshopDockEsbECIFC012000803ReqEntity 金信微金融--对接层--ESB代理--企业级客户信息管理系统--特殊名单管理--特殊名单信息查询是否存在--请求--实体
     * @return MshopDockEsbECIFC012000803RespEntity 金信微金融--对接层--ESB代理--企业级客户信息管理系统--特殊名单管理--特殊名单信息查询是否存在--应答--实体
     * @throws Exception
     */
    public MshopDockEsbECIFC012000803RespEntity call03ToECIF122(MshopDockEsbECIFC012000803ReqEntity mshopDockEsbECIFC012000803ReqEntity) throws Exception;

}
