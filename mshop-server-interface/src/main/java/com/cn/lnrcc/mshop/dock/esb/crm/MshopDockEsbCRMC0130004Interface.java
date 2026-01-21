package com.cn.lnrcc.mshop.dock.esb.crm;

import com.cn.lnrcc.mshop.dock.esb.entity.crm.MshopDockEsbCRMC013000449ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.crm.MshopDockEsbCRMC013000449RespEntity;

/**
 * @金信微金融--对接层--ESB代理--客户关系管理系统--通用客户信息查询--服务接口
 * @author 包洪利
 */
public interface MshopDockEsbCRMC0130004Interface {

//    /** 金信微金融--对接层--ESB代理--客户关系管理系统--通用客户信息查询--服务接口 */
//    @Reference(timeout = 120000)
//    private MshopDockEsbCRMC0130004Interface mshopDockEsbCRMC0130004Interface;

    /**
     * @调用通过客户号查询CRM系统客户信息
     * @param mshopDockEsbCRMC013000449ReqEntity 金信微金融--对接层--ESB代理--客户关系管理系统--通用客户信息查询--通过客户号查询CRM系统客户信息--请求--实体
     * @return MshopDockEsbCRMC013000449RespEntity 金信微金融--对接层--ESB代理--客户关系管理系统--通用客户信息查询--通过客户号查询CRM系统客户信息--应答--实体
     * @throws Exception
     */
    public MshopDockEsbCRMC013000449RespEntity call49To2001(MshopDockEsbCRMC013000449ReqEntity mshopDockEsbCRMC013000449ReqEntity) throws Exception;

}
