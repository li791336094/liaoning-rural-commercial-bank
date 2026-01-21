package com.cn.lnrcc.mshop.dock.esb.wmp;

import com.cn.lnrcc.mshop.dock.esb.entity.wmp.MshopDockEsbWMPP053000502ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.wmp.MshopDockEsbWMPP053000502RespEntity;

/**
 * @金信微金融--对接服务层--ESB代理--个人财富系统--贵金属产品信息查询--服务接口
 * @author 包洪利
 */
public interface MshopDockEsbWMPP0530005Interface {

//    /** 金信微金融--对接服务层--ESB代理--个人财富系统--贵金属产品信息查询--服务接口 */
//    @Reference(timeout = 120000)
//    private MshopDockEsbWMPP0530005Interface mshopDockEsbWMPP0530005Interface;

    /**
     * @调用贵金属产品列表查询
     * @param mshopDockEsbWMPP053000502ReqEntity 金信微金融--对接服务层--ESB代理--个人财富系统--贵金属产品信息查询--贵金属产品列表查询--请求--实体
     * @return MshopDockEsbWMPP053000502RespEntity 金信微金融--对接服务层--ESB代理--个人财富系统--贵金属产品信息查询--贵金属产品列表查询--应答--实体
     * @throws Exception
     */
    public MshopDockEsbWMPP053000502RespEntity call02ToT900102(MshopDockEsbWMPP053000502ReqEntity mshopDockEsbWMPP053000502ReqEntity) throws Exception;

}
