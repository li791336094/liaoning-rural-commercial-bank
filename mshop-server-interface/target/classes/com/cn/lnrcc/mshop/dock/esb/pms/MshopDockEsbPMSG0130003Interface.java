package com.cn.lnrcc.mshop.dock.esb.pms;

import com.cn.lnrcc.mshop.dock.esb.entity.pms.MshopDockEsbPMSG013000301ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.pms.MshopDockEsbPMSG013000301RespEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.pms.MshopDockEsbPMSG013000302ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.pms.MshopDockEsbPMSG013000302RespEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.pms.MshopDockEsbPMSG013000303ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.pms.MshopDockEsbPMSG013000303RespEntity;

/**
 * @金信微金融--对接服务层--ESB代理--产品营销平台--活动信息查询--服务接口
 * @author 包洪利
 */
public interface MshopDockEsbPMSG0130003Interface {

//    /** 金信微金融--对接服务层--ESB代理--产品营销平台--活动信息查询--服务接口 */
//    @Reference(timeout = 120000)
//    private MshopDockEsbPMSG0130003Interface mshopDockEsbPMSG0130003Interface;

    /**
     * @调用营销平台活动信息查询
     * @param mshopDockEsbPMSG013000301ReqEntity 金信微金融--对接服务层--ESB代理--产品营销平台--活动信息查询--营销平台活动信息查询--请求--实体
     * @return MshopDockEsbPMSG013000301RespEntity 金信微金融--对接服务层--ESB代理--产品营销平台--活动信息查询--营销平台活动信息查询--应答--实体
     * @throws Exception
     */
    public MshopDockEsbPMSG013000301RespEntity call01ToS10040(MshopDockEsbPMSG013000301ReqEntity mshopDockEsbPMSG013000301ReqEntity) throws Exception;

    /**
     * @调用营销平台活动明细信息查询
     * @param mshopDockEsbPMSG013000302ReqEntity 金信微金融--对接服务层--ESB代理--产品营销平台--活动信息查询--营销平台活动明细信息查询--请求--实体
     * @return MshopDockEsbPMSG013000302RespEntity 金信微金融--对接服务层--ESB代理--产品营销平台--活动信息查询--营销平台活动明细信息查询--应答--实体
     * @throws Exception
     */
    public MshopDockEsbPMSG013000302RespEntity call02ToS10030(MshopDockEsbPMSG013000302ReqEntity mshopDockEsbPMSG013000302ReqEntity) throws Exception;

    /**
     * @调用营销活动明细团购信息查询
     * @param mshopDockEsbPMSG013000303ReqEntity 金信微金融--对接服务层--ESB代理--产品营销平台--活动信息查询--营销活动明细团购信息查询--请求--实体
     * @return MshopDockEsbPMSG013000303RespEntity 金信微金融--对接服务层--ESB代理--产品营销平台--活动信息查询--营销活动明细团购信息查询--应答--实体
     * @throws Exception
     */
    public MshopDockEsbPMSG013000303RespEntity call03ToS10041(MshopDockEsbPMSG013000303ReqEntity mshopDockEsbPMSG013000303ReqEntity) throws Exception;

}
