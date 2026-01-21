package com.cn.lnrcc.mshop.dock.esb.bss;

import com.cn.lnrcc.mshop.dock.esb.entity.bss.MshopDockEsbBSSC022002501ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.bss.MshopDockEsbBSSC022002501RespEntity;

/**
 * @金信微金融--对接层--ESB代理--智能厅堂系统--网点服务--服务接口
 * @author 包洪利
 */
public interface MshopDockEsbBSSC0220025Interface {

//    /** 金信微金融--对接层--ESB代理--智能厅堂系统--网点服务--服务接口 */
//    @Reference(timeout = 120000)
//    private MshopDockEsbBSSC0220025Interface mshopDockEsbBSSC0220025Interface;

    /**
     * @调用渠道实时排队机取号
     * @param mshopDockEsbBSSC022002501ReqEntity 金信微金融--对接层--ESB代理--智能厅堂系统--网点服务--渠道实时排队机取号--请求--实体
     * @return MshopDockEsbBSSC022002501RespEntity 金信微金融--对接层--ESB代理--智能厅堂系统--网点服务--渠道实时排队机取号--应答--实体
     * @throws Exception
     */
    public MshopDockEsbBSSC022002501RespEntity call01ToCQMS_Q307(MshopDockEsbBSSC022002501ReqEntity mshopDockEsbBSSC022002501ReqEntity) throws Exception;

}
