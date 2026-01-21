package com.cn.lnrcc.mshop.dock.esb.bss;

import com.cn.lnrcc.mshop.dock.esb.entity.bss.MshopDockEsbBSSC022002201ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.bss.MshopDockEsbBSSC022002201RespEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.bss.MshopDockEsbBSSC022002202ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.bss.MshopDockEsbBSSC022002202RespEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.bss.MshopDockEsbBSSC022002203ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.bss.MshopDockEsbBSSC022002203RespEntity;

/**
 * @金信微金融--对接层--ESB代理--智能厅堂系统--填单信息维护--服务接口
 * @author 包洪利
 */
public interface MshopDockEsbBSSC0220022Interface {

//    /** 金信微金融--对接层--ESB代理--智能厅堂系统--填单信息维护--服务接口 */
//    @Reference(timeout = 120000)
//    private MshopDockEsbBSSC0220022Interface mshopDockEsbBSSC0220022Interface;

    /**
     * @调用个人填单登记
     * @param mshopDockEsbBSSC022002201ReqEntity 金信微金融--对接层--ESB代理--智能厅堂系统--填单信息维护--个人填单登记--请求--实体
     * @return MshopDockEsbBSSC022002201RespEntity 金信微金融--对接层--ESB代理--智能厅堂系统--填单信息维护--个人填单登记--应答--实体
     * @throws Exception
     */
    public MshopDockEsbBSSC022002201RespEntity call01ToNXYCR005(MshopDockEsbBSSC022002201ReqEntity mshopDockEsbBSSC022002201ReqEntity) throws Exception;

    /**
     * @调用对公填单预约登记
     * @param mshopDockEsbBSSC022002202ReqEntity 金信微金融--对接层--ESB代理--智能厅堂系统--填单信息维护--对公填单预约登记--请求--实体
     * @return MshopDockEsbBSSC022002202RespEntity 金信微金融--对接层--ESB代理--智能厅堂系统--填单信息维护--对公填单预约登记--应答--实体
     * @throws Exception
     */
    public MshopDockEsbBSSC022002202RespEntity call02ToNXYCR009(MshopDockEsbBSSC022002202ReqEntity mshopDockEsbBSSC022002202ReqEntity) throws Exception;

    /**
     * @调用对公客户辅助信息预约预填
     * @param mshopDockEsbBSSC022002203ReqEntity 金信微金融--对接层--ESB代理--智能厅堂系统--填单信息维护--对公客户辅助信息预约预填--请求--实体
     * @return MshopDockEsbBSSC022002203RespEntity 金信微金融--对接层--ESB代理--智能厅堂系统--填单信息维护--对公客户辅助信息预约预填--应答--实体
     * @throws Exception
     */
    public MshopDockEsbBSSC022002203RespEntity call03ToNXYCR012(MshopDockEsbBSSC022002203ReqEntity mshopDockEsbBSSC022002203ReqEntity) throws Exception;

}
