package com.cn.lnrcc.mshop.dock.esb.ccsp;

import com.cn.lnrcc.mshop.dock.esb.entity.ccsp.MshopDockEsbCCSPC022002306ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.ccsp.MshopDockEsbCCSPC022002306RespEntity;

/**
 * @金信微金融--对接层--ESB代理--法人特色服务平台--客户自助排队管理--服务接口
 * @author 包洪利
 */
public interface MshopDockEsbCCSPC0220023Interface {

//    /** 金信微金融--对接层--ESB代理--法人特色服务平台--客户自助排队管理--服务接口 */
//    @Reference(timeout = 120000)
//    private MshopDockEsbCCSPC0220023Interface mshopDockEsbCCSPC0220023Interface;

    /**
     * @调用实时取号消息推送
     * @param mshopDockEsbCCSPC022002306ReqEntity 金信微金融--对接层--ESB代理--法人特色服务平台--客户自助排队管理--实时取号消息推送--请求--实体
     * @return MshopDockEsbCCSPC022002306RespEntity 金信微金融--对接层--ESB代理--法人特色服务平台--客户自助排队管理--实时取号消息推送--应答--实体
     * @throws Exception
     */
    public MshopDockEsbCCSPC022002306RespEntity call06To9409(MshopDockEsbCCSPC022002306ReqEntity mshopDockEsbCCSPC022002306ReqEntity) throws Exception;

}
