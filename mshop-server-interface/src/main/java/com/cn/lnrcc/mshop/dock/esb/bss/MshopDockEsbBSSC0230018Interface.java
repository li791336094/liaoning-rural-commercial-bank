package com.cn.lnrcc.mshop.dock.esb.bss;

import com.cn.lnrcc.mshop.dock.esb.entity.bss.MshopDockEsbBSSC023001801ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.bss.MshopDockEsbBSSC023001801RespEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.bss.MshopDockEsbBSSC023001802ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.bss.MshopDockEsbBSSC023001802RespEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.bss.MshopDockEsbBSSC023001803ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.bss.MshopDockEsbBSSC023001803RespEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.bss.MshopDockEsbBSSC023001804ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.bss.MshopDockEsbBSSC023001804RespEntity;

/**
 * @金信微金融--对接层--ESB代理--智能厅堂系统--机构信息查询--服务接口
 * @author 包洪利
 */
public interface MshopDockEsbBSSC0230018Interface {

//    /** 金信微金融--对接层--ESB代理--智能厅堂系统--机构信息查询--服务接口 */
//    @Reference(timeout = 120000)
//    private MshopDockEsbBSSC0230018Interface mshopDockEsbBSSC0230018Interface;

    /**
     * @调用机构信息查询
     * @param mshopDockEsbBSSC023001801ReqEntity 金信微金融--对接层--ESB代理--智能厅堂系统--机构信息查询--机构信息查询--请求--实体
     * @return MshopDockEsbBSSC023001801RespEntity 金信微金融--对接层--ESB代理--智能厅堂系统--机构信息查询--机构信息查询--应答--实体
     * @throws Exception
     */
    public MshopDockEsbBSSC023001801RespEntity call01ToNXYCR001(MshopDockEsbBSSC023001801ReqEntity mshopDockEsbBSSC023001801ReqEntity) throws Exception;

    /**
     * @调用机构可预约时段查询
     * @param mshopDockEsbBSSC023001802ReqEntity 金信微金融--对接层--ESB代理--智能厅堂系统--机构信息查询--机构可预约时段查询--请求--实体
     * @return MshopDockEsbBSSC023001802RespEntity 金信微金融--对接层--ESB代理--智能厅堂系统--机构信息查询--机构可预约时段查询--应答--实体
     * @throws Exception
     */
    public MshopDockEsbBSSC023001802RespEntity call02ToNXYCR002(MshopDockEsbBSSC023001802ReqEntity mshopDockEsbBSSC023001802ReqEntity) throws Exception;

    /**
     * @调用机构预约限额查询
     * @param mshopDockEsbBSSC023001803ReqEntity 金信微金融--对接层--ESB代理--智能厅堂系统--机构信息查询--机构预约限额查询--请求--实体
     * @return MshopDockEsbBSSC023001803RespEntity 金信微金融--对接层--ESB代理--智能厅堂系统--机构信息查询--机构预约限额查询--应答--实体
     * @throws Exception
     */
    public MshopDockEsbBSSC023001803RespEntity call03ToNXYCR010(MshopDockEsbBSSC023001803ReqEntity mshopDockEsbBSSC023001803ReqEntity) throws Exception;

    /**
     * @调用各业务类型预约提前时间查询
     * @param mshopDockEsbBSSC023001804ReqEntity 金信微金融--对接层--ESB代理--智能厅堂系统--机构信息查询--各业务类型预约提前时间查询--请求--实体
     * @return MshopDockEsbBSSC023001804RespEntity 金信微金融--对接层--ESB代理--智能厅堂系统--机构信息查询--各业务类型预约提前时间查询--应答--实体
     * @throws Exception
     */
    public MshopDockEsbBSSC023001804RespEntity call04ToNXYCR011(MshopDockEsbBSSC023001804ReqEntity mshopDockEsbBSSC023001804ReqEntity) throws Exception;

}
