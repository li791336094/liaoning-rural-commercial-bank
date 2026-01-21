package com.cn.lnrcc.mshop.dock.esb.ecif;

import com.cn.lnrcc.mshop.dock.esb.entity.ecif.MshopDockEsbECIFC013000116ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.ecif.MshopDockEsbECIFC013000116RespEntity;

/**
 * @金信微金融--对接层--ESB代理--企业级客户信息管理系统--对私客户信息查询--服务接口
 * @author 包洪利
 */
public interface MshopDockEsbECIFC0130001Interface {

//    /** 金信微金融--对接层--ESB代理--企业级客户信息管理系统--对私客户信息查询--服务接口 */
//    @Reference(timeout = 120000)
//    private MshopDockEsbECIFC0130001Interface mshopDockEsbECIFC0130001Interface;

    /**
     * @调用通过联系方式查询客户
     * @param mshopDockEsbECIFC013000116ReqEntity 金信微金融--对接层--ESB代理--企业级客户信息管理系统--对私客户信息查询--通过联系方式查询客户--请求--实体
     * @return MshopDockEsbECIFC013000116RespEntity 金信微金融--对接层--ESB代理--企业级客户信息管理系统--对私客户信息查询--通过联系方式查询客户--应答--实体
     * @throws Exception
     */
    public MshopDockEsbECIFC013000116RespEntity call16ToECIF123(MshopDockEsbECIFC013000116ReqEntity mshopDockEsbECIFC013000116ReqEntity) throws Exception;

}
