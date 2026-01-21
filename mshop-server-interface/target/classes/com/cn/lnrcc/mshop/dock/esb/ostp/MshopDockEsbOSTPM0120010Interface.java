package com.cn.lnrcc.mshop.dock.esb.ostp;

import com.cn.lnrcc.mshop.dock.esb.entity.ostp.MshopDockEsbOSTPM012001002ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.ostp.MshopDockEsbOSTPM012001002RespEntity;

/**
 * @金信微金融--对接服务层--ESB代理--自训练平台--自训练平台业务处理--服务接口
 * @author 包洪利
 */
public interface MshopDockEsbOSTPM0120010Interface {

//    /** 金信微金融--对接服务层--ESB代理--自训练平台--自训练平台业务处理--服务接口 */
//    @Reference(timeout = 120000)
//    private MshopDockEsbOSTPM0120010Interface mshopDockEsbOSTPM0120010Interface;

    /**
     * @调用通用OCR识别
     * @param mshopDockEsbOSTPM012001002ReqEntity 金信微金融--对接服务层--ESB代理--自训练平台--自训练平台业务处理--通用OCR识别--请求--实体
     * @return MshopDockEsbOSTPM012001002RespEntity 金信微金融--对接服务层--ESB代理--自训练平台--自训练平台业务处理--通用OCR识别--应答--实体
     * @throws Exception
     */
    public MshopDockEsbOSTPM012001002RespEntity call02ToOcr03(MshopDockEsbOSTPM012001002ReqEntity mshopDockEsbOSTPM012001002ReqEntity) throws Exception;

}
