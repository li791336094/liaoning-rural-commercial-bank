package com.cn.lnrcc.mshop.dock.esb.ocrm;

import com.cn.lnrcc.mshop.dock.esb.entity.ocrm.MshopDockEsbOCRMC013000450ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.ocrm.MshopDockEsbOCRMC013000450RespEntity;

/**
 * @金信微金融--对接层--ESB代理--客户关系管理系统（旧）--通用客户信息查询--服务接口
 * @author 包洪利
 */
public interface MshopDockEsbOCRMC0130004Interface {

//    /** 金信微金融--对接层--ESB代理--客户关系管理系统（旧）--通用客户信息查询--服务接口 */
//    @Reference(timeout = 120000)
//    private MshopDockEsbOCRMC0130004Interface mshopDockEsbOCRMC0130004Interface;

    /**
     * @调用通过客户号查询OCRM系统客户信息
     * @param mshopDockEsbOCRMC013000450ReqEntity 金信微金融--对接层--ESB代理--客户关系管理系统（旧）--通用客户信息查询--通过客户号查询OCRM系统客户信息--请求--实体
     * @return MshopDockEsbOCRMC013000450RespEntity 金信微金融--对接层--ESB代理--客户关系管理系统（旧）--通用客户信息查询--通过客户号查询OCRM系统客户信息--应答--实体
     * @throws Exception
     */
    public MshopDockEsbOCRMC013000450RespEntity call50To2001(MshopDockEsbOCRMC013000450ReqEntity mshopDockEsbOCRMC013000450ReqEntity) throws Exception;

}
