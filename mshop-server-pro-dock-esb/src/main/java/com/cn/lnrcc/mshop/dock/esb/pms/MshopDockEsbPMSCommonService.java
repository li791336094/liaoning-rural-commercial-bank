package com.cn.lnrcc.mshop.dock.esb.pms;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.cn.lnrcc.mshop.config.DockEsbConfig;
import com.cn.lnrcc.mshop.dock.esb.MshopDockEsbCommonService;

/**
 * @金信微金融--对接服务层--ESB代理--产品营销平台--通用--服务类
 * @author 包洪利
 */
@Component
public class MshopDockEsbPMSCommonService extends MshopDockEsbCommonService {

    private final static Logger logger = LoggerFactory.getLogger(MshopDockEsbPMSCommonService.class);

    /** 对接服务层--mshop对接服务层ESB代理服务群配置 */
    @Autowired
    private DockEsbConfig dockEsbConfig;

}
