package com.cn.lnrcc.mshop.dock.inside.directc;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.cn.lnrcc.framework.service.BaseDockCommonService;
import com.cn.lnrcc.mshop.config.DockInsideDirectcConfig;

/**
 * @对接服务层--金信微金融对接服务层内部直连服务群通用模块
 * @author 包洪利
 */
@Component
public class MshopDockInsideDirectcCommonService extends BaseDockCommonService {

    private final static Logger logger = LoggerFactory.getLogger(MshopDockInsideDirectcCommonService.class);

    /** 对接服务层--金信微金融对接服务层内部直连服务群模块配置 */
    @Autowired
    private DockInsideDirectcConfig dockInsideDirectcConfig;

}
