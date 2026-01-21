package com.cn.lnrcc.mshop.dock.esb.bss;

import com.cn.lnrcc.mshop.dock.esb.entity.bss.MshopDockEsbBSSC013000438ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.bss.MshopDockEsbBSSC013000438RespEntity;

/**
 * @金信微金融--对接层--ESB代理--智能厅堂系统--通用客户信息查询--服务接口
 * @author 包洪利
 */
public interface MshopDockEsbBSSC0130004Interface {

//    /** 金信微金融--对接层--ESB代理--智能厅堂系统--通用客户信息查询--服务接口 */
//    @Reference(timeout = 120000)
//    private MshopDockEsbBSSC0130004Interface mshopDockEsbBSSC0130004Interface;

    /**
     * @调用智能厅堂系统客户详细信息查询
     * @param mshopDockEsbBSSC013000438ReqEntity 金信微金融--对接层--ESB代理--智能厅堂系统--通用客户信息查询--智能厅堂系统客户详细信息查询--请求--实体
     * @return MshopDockEsbBSSC013000438RespEntity 金信微金融--对接层--ESB代理--智能厅堂系统--通用客户信息查询--智能厅堂系统客户详细信息查询--应答--实体
     * @throws Exception
     */
    public MshopDockEsbBSSC013000438RespEntity call38ToXCX_Q101(MshopDockEsbBSSC013000438ReqEntity mshopDockEsbBSSC013000438ReqEntity) throws Exception;

}
