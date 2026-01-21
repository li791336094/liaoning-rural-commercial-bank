package com.cn.lnrcc.mshop.dock.esb.cfts;

import com.cn.lnrcc.mshop.dock.esb.entity.cfts.MshopDockEsbCFTSG013002101ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.cfts.MshopDockEsbCFTSG013002101RespEntity;

/**
 * @金信微金融--对接层--ESB代理--线上营业厅--线上营业厅系统信息查询--服务接口
 * @author 包洪利
 */
public interface MshopDockEsbCFTSG0130021Interface {

//    /** 金信微金融--对接层--ESB代理--线上营业厅--线上营业厅系统信息查询--服务接口 */
//    @Reference(timeout = 120000)
//    private MshopDockEsbCFTSG0130021Interface mshopDockEsbCFTSG0130021Interface;

    /**
     * @调用远程银行营业时间查询
     * @param mshopDockEsbCFTSG013002101ReqEntity 金信微金融--对接层--ESB代理--线上营业厅--线上营业厅系统信息查询--远程银行营业时间查询--请求--实体
     * @return MshopDockEsbCFTSG013002101RespEntity 金信微金融--对接层--ESB代理--线上营业厅--线上营业厅系统信息查询--远程银行营业时间查询--应答--实体
     * @throws Exception
     */
    public MshopDockEsbCFTSG013002101RespEntity call01ToCFTS011(MshopDockEsbCFTSG013002101ReqEntity mshopDockEsbCFTSG013002101ReqEntity) throws Exception;

}
