package com.cn.lnrcc.mshop.dock.esb.cfts;

import com.cn.lnrcc.mshop.dock.esb.entity.cfts.MshopDockEsbCFTSC023002001ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.cfts.MshopDockEsbCFTSC023002001RespEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.cfts.MshopDockEsbCFTSC023002002ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.cfts.MshopDockEsbCFTSC023002002RespEntity;

/**
 * @金信微金融--对接层--ESB代理--线上营业厅--客户自助排队信息查询--服务接口
 * @author 包洪利
 */
public interface MshopDockEsbCFTSC0230020Interface {

//    /** 金信微金融--对接层--ESB代理--线上营业厅--客户自助排队信息查询--服务接口 */
//    @Reference(timeout = 120000)
//    private MshopDockEsbCFTSC0230020Interface mshopDockEsbCFTSC0230020Interface;

    /**
     * @调用排队人数查询
     * @param mshopDockEsbCFTSC023002001ReqEntity 金信微金融--对接层--ESB代理--线上营业厅--客户自助排队信息查询--排队人数查询--请求--实体
     * @return MshopDockEsbCFTSC023002001RespEntity 金信微金融--对接层--ESB代理--线上营业厅--客户自助排队信息查询--排队人数查询--应答--实体
     * @throws Exception
     */
    public MshopDockEsbCFTSC023002001RespEntity call01ToCFTS004(MshopDockEsbCFTSC023002001ReqEntity mshopDockEsbCFTSC023002001ReqEntity) throws Exception;

    /**
     * @调用可排队业务查询
     * @param mshopDockEsbCFTSC023002002ReqEntity 金信微金融--对接层--ESB代理--线上营业厅--客户自助排队信息查询--可排队业务查询--请求--实体
     * @return MshopDockEsbCFTSC023002002RespEntity 金信微金融--对接层--ESB代理--线上营业厅--客户自助排队信息查询--可排队业务查询--应答--实体
     * @throws Exception
     */
    public MshopDockEsbCFTSC023002002RespEntity call02ToCFTS001(MshopDockEsbCFTSC023002002ReqEntity mshopDockEsbCFTSC023002002ReqEntity) throws Exception;

}
