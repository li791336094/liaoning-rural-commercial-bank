package com.cn.lnrcc.mshop.dock.esb.cfts;

import com.cn.lnrcc.mshop.dock.esb.entity.cfts.MshopDockEsbCFTSC022002301ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.cfts.MshopDockEsbCFTSC022002301RespEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.cfts.MshopDockEsbCFTSC022002302ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.cfts.MshopDockEsbCFTSC022002302RespEntity;

/**
 * @金信微金融--对接层--ESB代理--线上营业厅--客户自助排队管理--服务接口
 * @author 包洪利
 */
public interface MshopDockEsbCFTSC0220023Interface {

//    /** 金信微金融--对接层--ESB代理--线上营业厅--客户自助排队管理--服务接口 */
//    @Reference(timeout = 120000)
//    private MshopDockEsbCFTSC0220023Interface mshopDockEsbCFTSC0220023Interface;

    /**
     * @调用申请排队
     * @param mshopDockEsbCFTSC022002301ReqEntity 金信微金融--对接层--ESB代理--线上营业厅--客户自助排队管理--申请排队--请求--实体
     * @return MshopDockEsbCFTSC022002301RespEntity 金信微金融--对接层--ESB代理--线上营业厅--客户自助排队管理--申请排队--应答--实体
     * @throws Exception
     */
    public MshopDockEsbCFTSC022002301RespEntity call01ToCFTS002(MshopDockEsbCFTSC022002301ReqEntity mshopDockEsbCFTSC022002301ReqEntity) throws Exception;

    /**
     * @调用取消排队
     * @param mshopDockEsbCFTSC022002302ReqEntity 金信微金融--对接层--ESB代理--线上营业厅--客户自助排队管理--取消排队--请求--实体
     * @return MshopDockEsbCFTSC022002302RespEntity 金信微金融--对接层--ESB代理--线上营业厅--客户自助排队管理--取消排队--应答--实体
     * @throws Exception
     */
    public MshopDockEsbCFTSC022002302RespEntity call02ToCFTS003(MshopDockEsbCFTSC022002302ReqEntity mshopDockEsbCFTSC022002302ReqEntity) throws Exception;

}
