package com.cn.lnrcc.mshop.dock.esb.pms;

import com.cn.lnrcc.mshop.dock.esb.entity.pms.MshopDockEsbPMSXXXXXXXX01ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.pms.MshopDockEsbPMSXXXXXXXX01RespEntity;

/**
 * @金信微金融--对接服务层--ESB代理--产品营销平台--产品交易统计--服务接口
 * @author 包洪利
 */
public interface MshopDockEsbPMSXXXXXXXXInterface {

//    /** 金信微金融--对接服务层--ESB代理--产品营销平台--产品交易统计--服务接口 */
//    @Reference(timeout = 120000)
//    private MshopDockEsbPMSXXXXXXXXInterface mshopDockEsbPMSXXXXXXXXInterface;

    /**
     * @调用营销平台产品交易统计
     * @param mshopDockEsbPMSXXXXXXXX01ReqEntity 金信微金融--对接服务层--ESB代理--产品营销平台--产品交易统计--营销平台产品交易统计--请求--实体
     * @return MshopDockEsbPMSXXXXXXXX01RespEntity 金信微金融--对接服务层--ESB代理--产品营销平台--产品交易统计--营销平台产品交易统计--应答--实体
     * @throws Exception
     */
    public MshopDockEsbPMSXXXXXXXX01RespEntity call01ToB20021(MshopDockEsbPMSXXXXXXXX01ReqEntity mshopDockEsbPMSXXXXXXXX01ReqEntity) throws Exception;

}
