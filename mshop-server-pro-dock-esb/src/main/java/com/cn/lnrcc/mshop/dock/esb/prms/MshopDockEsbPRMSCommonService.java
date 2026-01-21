package com.cn.lnrcc.mshop.dock.esb.prms;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.cn.lnrcc.mshop.config.DockEsbConfig;
import com.cn.lnrcc.mshop.dock.esb.MshopDockEsbCommonService;

/**
 * @金信微金融--对接服务层--ESB代理--个人零售业务营销平台--通用--服务类
 * @author 包洪利
 */
@Component
public class MshopDockEsbPRMSCommonService extends MshopDockEsbCommonService {

    private final static Logger logger = LoggerFactory.getLogger(MshopDockEsbPRMSCommonService.class);

    /** 金信微金融对接层ESB代理服务群配置 */
    @Autowired
    private DockEsbConfig dockEsbConfig;

}
