package com.cn.lnrcc.mshop.dock.esb.cbs;

import com.cn.lnrcc.mshop.dock.esb.entity.cbs.MshopDockEsbCBSC023000507ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.cbs.MshopDockEsbCBSC023000507RespEntity;

/**
 * @金信微金融--对接服务层--ESB代理--核心业务系统--核心账户信息查询--服务接口
 * @author 包洪利
 */
public interface MshopDockEsbCBSC0230005Interface {

//    /** 金信微金融--对接服务层--ESB代理--核心业务系统--核心账户信息查询--服务接口 */
//    @Reference(timeout = 120000)
//    private MshopDockEsbCBSC0230005Interface mshopDockEsbCBSC0230005Interface;

    /**
     * @调用账户信息查询
     * @param mshopDockEsbCBSC023000507ReqEntity 金信微金融--对接服务层--ESB代理--核心业务系统--核心账户信息查询--账户信息查询--请求--实体
     * @return MshopDockEsbCBSC023000507RespEntity 金信微金融--对接服务层--ESB代理--核心业务系统--核心账户信息查询--账户信息查询--应答--实体
     * @throws Exception
     */
    public MshopDockEsbCBSC023000507RespEntity call07To1691(MshopDockEsbCBSC023000507ReqEntity mshopDockEsbCBSC023000507ReqEntity) throws Exception;

}
