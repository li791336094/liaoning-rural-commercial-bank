package com.cn.lnrcc.mshop.dock.esb.bss;

import com.cn.lnrcc.mshop.dock.esb.entity.bss.MshopDockEsbBSSC023001901ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.bss.MshopDockEsbBSSC023001901RespEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.bss.MshopDockEsbBSSC023001902ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.bss.MshopDockEsbBSSC023001902RespEntity;

/**
 * @金信微金融--对接层--ESB代理--智能厅堂系统--预约信息查询--服务接口
 * @author 包洪利
 */
public interface MshopDockEsbBSSC0230019Interface {

//    /** 金信微金融--对接层--ESB代理--智能厅堂系统--预约信息查询--服务接口 */
//    @Reference(timeout = 120000)
//    private MshopDockEsbBSSC0230019Interface mshopDockEsbBSSC0230019Interface;

    /**
     * @调用预约时间查询
     * @param mshopDockEsbBSSC023001901ReqEntity 金信微金融--对接层--ESB代理--智能厅堂系统--预约信息查询--预约时间查询--请求--实体
     * @return MshopDockEsbBSSC023001901RespEntity 金信微金融--对接层--ESB代理--智能厅堂系统--预约信息查询--预约时间查询--应答--实体
     * @throws Exception
     */
    public MshopDockEsbBSSC023001901RespEntity call01ToNXYCR003(MshopDockEsbBSSC023001901ReqEntity mshopDockEsbBSSC023001901ReqEntity) throws Exception;

    /**
     * @调用预约信息查询
     * @param mshopDockEsbBSSC023001902ReqEntity 金信微金融--对接层--ESB代理--智能厅堂系统--预约信息查询--预约信息查询--请求--实体
     * @return MshopDockEsbBSSC023001902RespEntity 金信微金融--对接层--ESB代理--智能厅堂系统--预约信息查询--预约信息查询--应答--实体
     * @throws Exception
     */
    public MshopDockEsbBSSC023001902RespEntity call02ToNXYCR006(MshopDockEsbBSSC023001902ReqEntity mshopDockEsbBSSC023001902ReqEntity) throws Exception;

}
