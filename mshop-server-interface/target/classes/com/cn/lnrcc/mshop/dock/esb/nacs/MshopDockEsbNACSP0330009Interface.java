package com.cn.lnrcc.mshop.dock.esb.nacs;

import com.cn.lnrcc.mshop.dock.esb.entity.nacs.MshopDockEsbNACSP033000912ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.nacs.MshopDockEsbNACSP033000912RespEntity;

/**
 * @金信微金融--对接服务层--ESB代理--农信银网联系统--网联综合信息查询--服务接口
 * @author 包洪利
 */
public interface MshopDockEsbNACSP0330009Interface {

//    /** 金信微金融--对接服务层--ESB代理--农信银网联系统--网联综合信息查询--服务接口 */
//    @Reference(timeout = 120000)
//    private MshopDockEsbNACSP0330009Interface mshopDockEsbNACSP0330009Interface;

    /**
     * @调用客户可签约账号列表查询
     * @param mshopDockEsbNACSP033000912ReqEntity 金信微金融--对接服务层--ESB代理--农信银网联系统--网联综合信息查询--客户可签约账号列表查询--请求--实体
     * @return MshopDockEsbNACSP033000912RespEntity 金信微金融--对接服务层--ESB代理--农信银网联系统--网联综合信息查询--客户可签约账号列表查询--应答--实体
     * @throws Exception
     */
    public MshopDockEsbNACSP033000912RespEntity call12To1400596087(MshopDockEsbNACSP033000912ReqEntity mshopDockEsbNACSP033000912ReqEntity) throws Exception;

}
