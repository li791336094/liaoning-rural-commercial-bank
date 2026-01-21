package com.cn.lnrcc.mshop.dock.esb.bss;

import com.cn.lnrcc.mshop.dock.esb.entity.bss.MshopDockEsbBSSC023002003ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.bss.MshopDockEsbBSSC023002003RespEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.bss.MshopDockEsbBSSC023002004ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.bss.MshopDockEsbBSSC023002004RespEntity;

/**
 * @金信微金融--对接层--ESB代理--智能厅堂系统--客户自助排队信息查询--服务接口
 * @author 包洪利
 */
public interface MshopDockEsbBSSC0230020Interface {

//    /** 金信微金融--对接层--ESB代理--智能厅堂系统--客户自助排队信息查询--服务接口 */
//    @Reference(timeout = 120000)
//    private MshopDockEsbBSSC0230020Interface mshopDockEsbBSSC0230020Interface;

    /**
     * @调用渠道客户实时排队查询
     * @param mshopDockEsbBSSC023002003ReqEntity 金信微金融--对接层--ESB代理--智能厅堂系统--客户自助排队信息查询--渠道客户实时排队查询--请求--实体
     * @return MshopDockEsbBSSC023002003RespEntity 金信微金融--对接层--ESB代理--智能厅堂系统--客户自助排队信息查询--渠道客户实时排队查询--应答--实体
     * @throws Exception
     */
    public MshopDockEsbBSSC023002003RespEntity call03ToCQMS_Q306(MshopDockEsbBSSC023002003ReqEntity mshopDockEsbBSSC023002003ReqEntity) throws Exception;

    /**
     * @调用渠道客户经理代叫号查询
     * @param mshopDockEsbBSSC023002004ReqEntity 金信微金融--对接层--ESB代理--智能厅堂系统--客户自助排队信息查询--渠道客户经理代叫号查询--请求--实体
     * @return MshopDockEsbBSSC023002004RespEntity 金信微金融--对接层--ESB代理--智能厅堂系统--客户自助排队信息查询--渠道客户经理代叫号查询--应答--实体
     * @throws Exception
     */
    public MshopDockEsbBSSC023002004RespEntity call04ToCQMS_Q603(MshopDockEsbBSSC023002004ReqEntity mshopDockEsbBSSC023002004ReqEntity) throws Exception;

}
