package com.cn.lnrcc.mshop.dock.esb.pms;

import com.cn.lnrcc.mshop.dock.esb.entity.pms.MshopDockEsbPMSP103000901ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.pms.MshopDockEsbPMSP103000901RespEntity;

/**
 * @金信微金融--对接服务层--ESB代理--产品营销平台--产品列表查询--服务接口
 * @author 包洪利
 */
public interface MshopDockEsbPMSP1030009Interface {

//    /** 金信微金融--对接服务层--ESB代理--产品营销平台--产品列表查询--服务接口 */
//    @Reference(timeout = 120000)
//    private MshopDockEsbPMSP1030009Interface mshopDockEsbPMSP1030009Interface;

    /**
     * @调用营销平台产品列表查询
     * @param mshopDockEsbPMSP103000901ReqEntity 金信微金融--对接服务层--ESB代理--产品营销平台--产品列表查询--营销平台产品列表查询--请求--实体
     * @return MshopDockEsbPMSP103000901RespEntity 金信微金融--对接服务层--ESB代理--产品营销平台--产品列表查询--营销平台产品列表查询--应答--实体
     * @throws Exception
     */
    public MshopDockEsbPMSP103000901RespEntity call01ToS10010(MshopDockEsbPMSP103000901ReqEntity mshopDockEsbPMSP103000901ReqEntity) throws Exception;

}
