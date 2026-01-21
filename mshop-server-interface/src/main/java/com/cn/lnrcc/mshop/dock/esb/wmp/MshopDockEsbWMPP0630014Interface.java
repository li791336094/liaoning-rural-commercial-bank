package com.cn.lnrcc.mshop.dock.esb.wmp;

import com.cn.lnrcc.mshop.dock.esb.entity.wmp.MshopDockEsbWMPP063001401ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.wmp.MshopDockEsbWMPP063001401RespEntity;

/**
 * @金信微金融--对接服务层--ESB代理--个人财富系统--代理业务交易信息查询--服务接口
 * @author 包洪利
 */
public interface MshopDockEsbWMPP0630014Interface {

//    /** 金信微金融--对接服务层--ESB代理--个人财富系统--代理业务交易信息查询--服务接口 */
//    @Reference(timeout = 120000)
//    private MshopDockEsbWMPP0630014Interface mshopDockEsbWMPP0630014Interface;

    /**
     * @调用产品交易统计信息查询
     * @param mshopDockEsbWMPP063001401ReqEntity 金信微金融--对接服务层--ESB代理--个人财富系统--代理业务交易信息查询--产品交易统计信息查询--请求--实体
     * @return MshopDockEsbWMPP063001401RespEntity 金信微金融--对接服务层--ESB代理--个人财富系统--代理业务交易信息查询--产品交易统计信息查询--应答--实体
     * @throws Exception
     */
    public MshopDockEsbWMPP063001401RespEntity call01ToT100005(MshopDockEsbWMPP063001401ReqEntity mshopDockEsbWMPP063001401ReqEntity) throws Exception;

}
