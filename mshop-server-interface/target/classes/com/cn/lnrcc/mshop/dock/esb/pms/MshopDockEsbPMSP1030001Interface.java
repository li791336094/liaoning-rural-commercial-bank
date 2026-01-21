package com.cn.lnrcc.mshop.dock.esb.pms;

import com.cn.lnrcc.mshop.dock.esb.entity.pms.MshopDockEsbPMSP103000107ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.pms.MshopDockEsbPMSP103000107RespEntity;

/**
 * @金信微金融--对接服务层--ESB代理--产品营销平台--存款产品查询--服务接口
 * @author 包洪利
 */
public interface MshopDockEsbPMSP1030001Interface {

//    /** 金信微金融--对接服务层--ESB代理--产品营销平台--存款产品查询--服务接口 */
//    @Reference(timeout = 120000)
//    private MshopDockEsbPMSP1030001Interface mshopDockEsbPMSP1030001Interface;

    /**
     * @调用营销平台产品信息查询
     * @param mshopDockEsbPMSP103000107ReqEntity 金信微金融--对接服务层--ESB代理--产品营销平台--存款产品查询--营销平台产品信息查询--请求--实体
     * @return MshopDockEsbPMSP103000107RespEntity 金信微金融--对接服务层--ESB代理--产品营销平台--存款产品查询--营销平台产品信息查询--应答--实体
     * @throws Exception
     */
    public MshopDockEsbPMSP103000107RespEntity call07ToS10020(MshopDockEsbPMSP103000107ReqEntity mshopDockEsbPMSP103000107ReqEntity) throws Exception;

}
