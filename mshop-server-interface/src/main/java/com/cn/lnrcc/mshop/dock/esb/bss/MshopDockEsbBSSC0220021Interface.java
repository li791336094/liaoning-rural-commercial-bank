package com.cn.lnrcc.mshop.dock.esb.bss;

import com.cn.lnrcc.mshop.dock.esb.entity.bss.MshopDockEsbBSSC022002101ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.bss.MshopDockEsbBSSC022002101RespEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.bss.MshopDockEsbBSSC022002102ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.bss.MshopDockEsbBSSC022002102RespEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.bss.MshopDockEsbBSSC022002104ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.bss.MshopDockEsbBSSC022002104RespEntity;

/**
 * @金信微金融--对接层--ESB代理--智能厅堂系统--预约信息维护--服务接口
 * @author 包洪利
 */
public interface MshopDockEsbBSSC0220021Interface {

//    /** 金信微金融--对接层--ESB代理--智能厅堂系统--预约信息维护--服务接口 */
//    @Reference(timeout = 120000)
//    private MshopDockEsbBSSC0220021Interface mshopDockEsbBSSC0220021Interface;

    /**
     * @调用预约信息登记
     * @param mshopDockEsbBSSC022002101ReqEntity 金信微金融--对接层--ESB代理--智能厅堂系统--预约信息维护--预约信息登记--请求--实体
     * @return MshopDockEsbBSSC022002101RespEntity 金信微金融--对接层--ESB代理--智能厅堂系统--预约信息维护--预约信息登记--应答--实体
     * @throws Exception
     */
    public MshopDockEsbBSSC022002101RespEntity call01ToNXYCR004(MshopDockEsbBSSC022002101ReqEntity mshopDockEsbBSSC022002101ReqEntity) throws Exception;

    /**
     * @调用预约信息删除
     * @param mshopDockEsbBSSC022002102ReqEntity 金信微金融--对接层--ESB代理--智能厅堂系统--预约信息维护--预约信息删除--请求--实体
     * @return MshopDockEsbBSSC022002102RespEntity 金信微金融--对接层--ESB代理--智能厅堂系统--预约信息维护--预约信息删除--应答--实体
     * @throws Exception
     */
    public MshopDockEsbBSSC022002102RespEntity call02ToNXYCR007(MshopDockEsbBSSC022002102ReqEntity mshopDockEsbBSSC022002102ReqEntity) throws Exception;

    /**
     * @调用渠道预约激活
     * @param mshopDockEsbBSSC022002104ReqEntity 金信微金融--对接层--ESB代理--智能厅堂系统--预约信息维护--渠道预约激活--请求--实体
     * @return MshopDockEsbBSSC022002104RespEntity 金信微金融--对接层--ESB代理--智能厅堂系统--预约信息维护--渠道预约激活--应答--实体
     * @throws Exception
     */
    public MshopDockEsbBSSC022002104RespEntity call04ToCQMS_Q303(MshopDockEsbBSSC022002104ReqEntity mshopDockEsbBSSC022002104ReqEntity) throws Exception;

}
