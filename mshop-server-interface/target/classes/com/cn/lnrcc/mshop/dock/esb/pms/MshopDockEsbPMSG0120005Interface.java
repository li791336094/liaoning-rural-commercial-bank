package com.cn.lnrcc.mshop.dock.esb.pms;

import com.cn.lnrcc.mshop.dock.esb.entity.pms.MshopDockEsbPMSG012000501ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.pms.MshopDockEsbPMSG012000501RespEntity;

/**
 * @金信微金融--对接服务层--ESB代理--产品营销平台--活动凭证管理--服务接口
 * @author 包洪利
 */
public interface MshopDockEsbPMSG0120005Interface {

//    /** 金信微金融--对接服务层--ESB代理--产品营销平台--活动凭证管理--服务接口 */
//    @Reference(timeout = 120000)
//    private MshopDockEsbPMSG0120005Interface mshopDockEsbPMSG0120005Interface;

    /**
     * @调用营销平台活动凭证领取
     * @param mshopDockEsbPMSG012000501ReqEntity 金信微金融--对接服务层--ESB代理--产品营销平台--活动凭证管理--营销平台活动凭证领取--请求--实体
     * @return MshopDockEsbPMSG012000501RespEntity 金信微金融--对接服务层--ESB代理--产品营销平台--活动凭证管理--营销平台活动凭证领取--应答--实体
     * @throws Exception
     */
    public MshopDockEsbPMSG012000501RespEntity call01ToS00060(MshopDockEsbPMSG012000501ReqEntity mshopDockEsbPMSG012000501ReqEntity) throws Exception;

}
