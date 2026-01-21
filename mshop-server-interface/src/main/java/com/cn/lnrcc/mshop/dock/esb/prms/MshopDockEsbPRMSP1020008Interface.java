package com.cn.lnrcc.mshop.dock.esb.prms;

import com.cn.lnrcc.mshop.dock.esb.entity.prms.MshopDockEsbPRMSP102000802ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.prms.MshopDockEsbPRMSP102000802RespEntity;

/**
 * @金信微金融--对接层--ESB代理--个人零售业务营销平台--个人零售业务营销平台业务处理--服务接口
 * @author 包洪利
 */
public interface MshopDockEsbPRMSP1020008Interface {

//    /** 金信微金融--对接层--ESB代理--个人零售业务营销平台--个人零售业务营销平台业务处理--服务接口 */
//    @Reference(timeout = 120000)
//    private MshopDockEsbPRMSP1020008Interface mshopDockEsbPRMSP1020008Interface;

    /**
     * @调用转介关系建立
     * @param mshopDockEsbPRMSP102000802ReqEntity 金信微金融--对接层--ESB代理--个人零售业务营销平台--个人零售业务营销平台业务处理--转介关系建立--请求--实体
     * @return MshopDockEsbPRMSP102000802RespEntity 金信微金融--对接层--ESB代理--个人零售业务营销平台--个人零售业务营销平台业务处理--转介关系建立--应答--实体
     * @throws Exception
     */
    public MshopDockEsbPRMSP102000802RespEntity call02ToPoster001(MshopDockEsbPRMSP102000802ReqEntity mshopDockEsbPRMSP102000802ReqEntity) throws Exception;

}
