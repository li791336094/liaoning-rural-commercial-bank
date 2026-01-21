package com.cn.lnrcc.mshop.dock.esb.ecif;

import com.cn.lnrcc.mshop.dock.esb.entity.ecif.MshopDockEsbECIFC012000429ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.ecif.MshopDockEsbECIFC012000429RespEntity;

/**
 * @金信微金融--对接层--ESB代理--企业级客户信息管理系统--通用客户信息管理--服务接口
 * @author 包洪利
 */
public interface MshopDockEsbECIFC0120004Interface {

//    /** 金信微金融--对接层--ESB代理--企业级客户信息管理系统--通用客户信息管理--服务接口 */
//    @Reference(timeout = 120000)
//    private MshopDockEsbECIFC0120004Interface mshopDockEsbECIFC0120004Interface;

    /**
     * @调用客户UNIONID信息新增及维护
     * @param mshopDockEsbECIFC012000429ReqEntity 金信微金融--对接层--ESB代理--企业级客户信息管理系统--通用客户信息管理--客户UNIONID信息新增及维护--请求--实体
     * @return MshopDockEsbECIFC012000429RespEntity 金信微金融--对接层--ESB代理--企业级客户信息管理系统--通用客户信息管理--客户UNIONID信息新增及维护--应答--实体
     * @throws Exception
     */
    public MshopDockEsbECIFC012000429RespEntity call29ToECIF153(MshopDockEsbECIFC012000429ReqEntity mshopDockEsbECIFC012000429ReqEntity) throws Exception;

}
