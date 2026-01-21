package com.cn.lnrcc.mshop.dock.esb.cbs;

import com.cn.lnrcc.mshop.dock.esb.entity.cbs.MshopDockEsbCBSC013000120ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.cbs.MshopDockEsbCBSC013000120RespEntity;

/**
 * @金信微金融--对接服务层--ESB代理--核心业务系统--对私客户信息查询--服务接口
 * @author 包洪利
 */
public interface MshopDockEsbCBSC0130001Interface {

//    /** 金信微金融--对接服务层--ESB代理--核心业务系统--对私客户信息查询--服务接口 */
//    @Reference(timeout = 120000)
//    private MshopDockEsbCBSC0130001Interface mshopDockEsbCBSC0130001Interface;

    /**
     * @调用客户余额查询
     * @param mshopDockEsbCBSC013000120ReqEntity 金信微金融--对接服务层--ESB代理--核心业务系统--对私客户信息查询--客户余额查询--请求--实体
     * @return MshopDockEsbCBSC013000120RespEntity 金信微金融--对接服务层--ESB代理--核心业务系统--对私客户信息查询--客户余额查询--应答--实体
     * @throws Exception
     */
    public MshopDockEsbCBSC013000120RespEntity call20To2127(MshopDockEsbCBSC013000120ReqEntity mshopDockEsbCBSC013000120ReqEntity) throws Exception;

}
