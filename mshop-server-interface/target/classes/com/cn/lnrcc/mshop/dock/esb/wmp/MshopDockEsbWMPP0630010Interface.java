package com.cn.lnrcc.mshop.dock.esb.wmp;

import com.cn.lnrcc.mshop.dock.esb.entity.wmp.MshopDockEsbWMPP063001003ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.wmp.MshopDockEsbWMPP063001003RespEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.wmp.MshopDockEsbWMPP063001012ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.wmp.MshopDockEsbWMPP063001012RespEntity;

/**
 * @金信微金融--对接服务层--ESB代理--个人财富系统--保险代销业务信息查询--服务接口
 * @author 包洪利
 */
public interface MshopDockEsbWMPP0630010Interface {

//    /** 金信微金融--对接服务层--ESB代理--个人财富系统--保险代销业务信息查询--服务接口 */
//    @Reference(timeout = 120000)
//    private MshopDockEsbWMPP0630010Interface mshopDockEsbWMPP0630010Interface;

    /**
     * @调用保险产品文档查询
     * @param mshopDockEsbWMPP063001003ReqEntity 金信微金融--对接服务层--ESB代理--个人财富系统--保险代销业务信息查询--保险产品文档查询--请求--实体
     * @return MshopDockEsbWMPP063001003RespEntity 金信微金融--对接服务层--ESB代理--个人财富系统--保险代销业务信息查询--保险产品文档查询--应答--实体
     * @throws Exception
     */
    public MshopDockEsbWMPP063001003RespEntity call03ToT700050(MshopDockEsbWMPP063001003ReqEntity mshopDockEsbWMPP063001003ReqEntity) throws Exception;

    /**
     * @调用保险产品列表查询
     * @param mshopDockEsbWMPP063001012ReqEntity 金信微金融--对接服务层--ESB代理--个人财富系统--保险代销业务信息查询--保险产品列表查询--请求--实体
     * @return MshopDockEsbWMPP063001012RespEntity 金信微金融--对接服务层--ESB代理--个人财富系统--保险代销业务信息查询--保险产品列表查询--应答--实体
     * @throws Exception
     */
    public MshopDockEsbWMPP063001012RespEntity call12ToT700055(MshopDockEsbWMPP063001012ReqEntity mshopDockEsbWMPP063001012ReqEntity) throws Exception;

}
