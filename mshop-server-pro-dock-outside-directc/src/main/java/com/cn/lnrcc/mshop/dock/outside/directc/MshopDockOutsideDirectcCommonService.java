package com.cn.lnrcc.mshop.dock.outside.directc;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.cn.lnrcc.framework.service.BaseDockCommonService;
import com.cn.lnrcc.mshop.config.DockOutsideDirectcConfig;

/**
 * @对接服务层--金信微金融对接服务层内部直连服务群通用模块
 * @author 包洪利
 */
@Component
public class MshopDockOutsideDirectcCommonService extends BaseDockCommonService {

    private final static Logger logger = LoggerFactory.getLogger(MshopDockOutsideDirectcCommonService.class);

    /** 对接服务层--金信微金融对接服务层外部直连服务群模块配置 */
    @Autowired
    private DockOutsideDirectcConfig dockOutsideDirectcConfig;

}
