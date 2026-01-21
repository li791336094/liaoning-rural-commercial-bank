package com.cn.lnrcc.mshop.dock.esb.wms;

import com.cn.lnrcc.mshop.dock.esb.entity.wms.MshopDockEsbWMSP053000201ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.wms.MshopDockEsbWMSP053000201RespEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.wms.MshopDockEsbWMSP053000202ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.wms.MshopDockEsbWMSP053000202RespEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.wms.MshopDockEsbWMSP053000203ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.wms.MshopDockEsbWMSP053000203RespEntity;

/**
 * @金信微金融--对接服务层--ESB代理--理财销售系统--理财产品信息查询--服务接口
 * @author 包洪利
 */
public interface MshopDockEsbWMSP0530002Interface {

//    /** 金信微金融--对接服务层--ESB代理--理财销售系统--理财产品信息查询--服务接口 */
//    @Reference(timeout = 120000)
//    private MshopDockEsbWMSP0530002Interface mshopDockEsbWMSP0530002Interface;

    /**
     * @调用理财产品列表查询
     * @param mshopDockEsbWMSP053000201ReqEntity 金信微金融--对接服务层--ESB代理--理财销售系统--理财产品信息查询--理财产品列表查询--请求--实体
     * @return MshopDockEsbWMSP053000201RespEntity 金信微金融--对接服务层--ESB代理--理财销售系统--理财产品信息查询--理财产品列表查询--应答--实体
     * @throws Exception
     */
    public MshopDockEsbWMSP053000201RespEntity call01To859002(MshopDockEsbWMSP053000201ReqEntity mshopDockEsbWMSP053000201ReqEntity) throws Exception;

    /**
     * @调用理财产品详细信息查询
     * @param mshopDockEsbWMSP053000202ReqEntity 金信微金融--对接服务层--ESB代理--理财销售系统--理财产品信息查询--理财产品详细信息查询--请求--实体
     * @return MshopDockEsbWMSP053000202RespEntity 金信微金融--对接服务层--ESB代理--理财销售系统--理财产品信息查询--理财产品详细信息查询--应答--实体
     * @throws Exception
     */
    public MshopDockEsbWMSP053000202RespEntity call02To859003(MshopDockEsbWMSP053000202ReqEntity mshopDockEsbWMSP053000202ReqEntity) throws Exception;

    /**
     * @调用理财产品净值查询
     * @param mshopDockEsbWMSP053000203ReqEntity 金信微金融--对接服务层--ESB代理--理财销售系统--理财产品信息查询--理财产品净值查询--请求--实体
     * @return MshopDockEsbWMSP053000203RespEntity 金信微金融--对接服务层--ESB代理--理财销售系统--理财产品信息查询--理财产品净值查询--应答--实体
     * @throws Exception
     */
    public MshopDockEsbWMSP053000203RespEntity call03To859015(MshopDockEsbWMSP053000203ReqEntity mshopDockEsbWMSP053000203ReqEntity) throws Exception;

}
