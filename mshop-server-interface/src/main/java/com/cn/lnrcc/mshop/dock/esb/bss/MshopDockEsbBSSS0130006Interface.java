package com.cn.lnrcc.mshop.dock.esb.bss;

import com.cn.lnrcc.mshop.dock.esb.entity.bss.MshopDockEsbBSSS013000608ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.bss.MshopDockEsbBSSS013000608RespEntity;

/**
 * @金信微金融--对接层--ESB代理--智能厅堂系统--机构信息查询--服务接口
 * @author 包洪利
 */
public interface MshopDockEsbBSSS0130006Interface {

//    /** 金信微金融--对接层--ESB代理--智能厅堂系统--机构信息查询--服务接口 */
//    @Reference(timeout = 120000)
//    private MshopDockEsbBSSS0130006Interface mshopDockEsbBSSS0130006Interface;

    /**
     * @调用机构经纬度信息查询
     * @param mshopDockEsbBSSS013000608ReqEntity 金信微金融--对接层--ESB代理--智能厅堂系统--机构信息查询--机构经纬度信息查询--请求--实体
     * @return MshopDockEsbBSSS013000608RespEntity 金信微金融--对接层--ESB代理--智能厅堂系统--机构信息查询--机构经纬度信息查询--应答--实体
     * @throws Exception
     */
    public MshopDockEsbBSSS013000608RespEntity call08ToYGCR008(MshopDockEsbBSSS013000608ReqEntity mshopDockEsbBSSS013000608ReqEntity) throws Exception;

}
