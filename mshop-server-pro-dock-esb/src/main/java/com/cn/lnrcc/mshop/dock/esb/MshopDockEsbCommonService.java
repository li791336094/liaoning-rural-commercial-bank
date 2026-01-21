package com.cn.lnrcc.mshop.dock.esb;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.cn.lnrcc.framework.service.BaseDockCommonService;
import com.cn.lnrcc.mshop.config.DockEsbConfig;

/**
 * @对接服务层--金信微金融对接服务层ESB代理服务群通用模块
 * @author 包洪利
 */
@Component
public class MshopDockEsbCommonService extends BaseDockCommonService {

    private final static Logger logger = LoggerFactory.getLogger(MshopDockEsbCommonService.class);

    /** 对接服务层--金信微金融对接服务层ESB代理服务群模块配置 */
    @Autowired
    private DockEsbConfig dockEsbConfig;

}
