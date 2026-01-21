package com.cn.lnrcc.mshop.dock.esb.nacs;

import com.cn.lnrcc.mshop.dock.esb.entity.nacs.MshopDockEsbNACSC022000912ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.nacs.MshopDockEsbNACSC022000912RespEntity;

/**
 * @金信微金融--对接服务层--ESB代理--农信银网联系统--客户签约管理--服务接口
 * @author 包洪利
 */
public interface MshopDockEsbNACSC0220009Interface {

//    /** 金信微金融--对接服务层--ESB代理--农信银网联系统--客户签约管理--服务接口 */
//    @Reference(timeout = 120000)
//    private MshopDockEsbNACSC0220009Interface mshopDockEsbNACSC0220009Interface;

    /**
     * @调用开户方签约
     * @param mshopDockEsbNACSC022000912ReqEntity 金信微金融--对接服务层--ESB代理--农信银网联系统--客户签约管理--开户方签约--请求--实体
     * @return MshopDockEsbNACSC022000912RespEntity 金信微金融--对接服务层--ESB代理--农信银网联系统--客户签约管理--开户方签约--应答--实体
     * @throws Exception
     */
    public MshopDockEsbNACSC022000912RespEntity call12To1200596022(MshopDockEsbNACSC022000912ReqEntity mshopDockEsbNACSC022000912ReqEntity) throws Exception;

}
