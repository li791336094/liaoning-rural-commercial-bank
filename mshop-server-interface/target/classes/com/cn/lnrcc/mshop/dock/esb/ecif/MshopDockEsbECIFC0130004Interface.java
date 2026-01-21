package com.cn.lnrcc.mshop.dock.esb.ecif;

import com.cn.lnrcc.mshop.dock.esb.entity.ecif.MshopDockEsbECIFC013000423ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.ecif.MshopDockEsbECIFC013000423RespEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.ecif.MshopDockEsbECIFC013000446ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.ecif.MshopDockEsbECIFC013000446RespEntity;

/**
 * @金信微金融--对接层--ESB代理--企业级客户信息管理系统--通用客户信息查询--服务接口
 * @author 包洪利
 */
public interface MshopDockEsbECIFC0130004Interface {

//    /** 金信微金融--对接层--ESB代理--企业级客户信息管理系统--通用客户信息查询--服务接口 */
//    @Reference(timeout = 120000)
//    private MshopDockEsbECIFC0130004Interface mshopDockEsbECIFC0130004Interface;

    /**
     * @调用客户UNIONID查询客户信息
     * @param mshopDockEsbECIFC013000446ReqEntity 金信微金融--对接层--ESB代理--企业级客户信息管理系统--通用客户信息查询--客户UNIONID查询客户信息--请求--实体
     * @return MshopDockEsbECIFC013000446RespEntity 金信微金融--对接层--ESB代理--企业级客户信息管理系统--通用客户信息查询--客户UNIONID查询客户信息--应答--实体
     * @throws Exception
     */
    public MshopDockEsbECIFC013000446RespEntity call46ToECIF152(MshopDockEsbECIFC013000446ReqEntity mshopDockEsbECIFC013000446ReqEntity) throws Exception;

    /**
     * @调用预留手机号使用个数查询
     * @param mshopDockEsbECIFC013000423ReqEntity 金信微金融--对接层--ESB代理--企业级客户信息管理系统--通用客户信息查询--预留手机号使用个数查询--请求--实体
     * @return MshopDockEsbECIFC013000423RespEntity 金信微金融--对接层--ESB代理--企业级客户信息管理系统--通用客户信息查询--预留手机号使用个数查询--应答--实体
     * @throws Exception
     */
    public MshopDockEsbECIFC013000423RespEntity call23ToECIF118(MshopDockEsbECIFC013000423ReqEntity mshopDockEsbECIFC013000423ReqEntity) throws Exception;

}
