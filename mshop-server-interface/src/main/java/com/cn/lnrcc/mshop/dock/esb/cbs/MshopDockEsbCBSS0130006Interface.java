package com.cn.lnrcc.mshop.dock.esb.cbs;

import com.cn.lnrcc.mshop.dock.esb.entity.cbs.MshopDockEsbCBSS013000602ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.cbs.MshopDockEsbCBSS013000602RespEntity;

/**
 * @金信微金融--对接服务层--ESB代理--核心业务系统--机构信息查询--服务接口
 * @author 包洪利
 */
public interface MshopDockEsbCBSS0130006Interface {

//    /** 金信微金融--对接服务层--ESB代理--核心业务系统--机构信息查询--服务接口 */
//    @Reference(timeout = 120000)
//    private MshopDockEsbCBSS0130006Interface mshopDockEsbCBSS0130006Interface;

    /**
     * @调用机构信息模糊查询
     * @param mshopDockEsbCBSS013000602ReqEntity 金信微金融--对接服务层--ESB代理--核心业务系统--机构信息查询--机构信息模糊查询--请求--实体
     * @return MshopDockEsbCBSS013000602RespEntity 金信微金融--对接服务层--ESB代理--核心业务系统--机构信息查询--机构信息模糊查询--应答--实体
     * @throws Exception
     */
    public MshopDockEsbCBSS013000602RespEntity call02To5314(MshopDockEsbCBSS013000602ReqEntity mshopDockEsbCBSS013000602ReqEntity) throws Exception;

}
