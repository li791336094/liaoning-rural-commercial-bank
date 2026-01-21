package com.cn.lnrcc.mshop.dock.inside.directc.quec;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.cn.lnrcc.framework.service.BaseDockCommonService;
import com.cn.lnrcc.mshop.config.DockInsideDirectcConfig;
import com.cn.lnrcc.mshop.dock.inside.directc.MshopDockInsideDirectcCommonService;

/**
 * @对接服务层--金信微金融对接服务层内部直连排队叫号系统服务群通用模块
 * @author 包洪利
 */
@Component
public class MshopDockInsideDirectcQuecCommonService extends MshopDockInsideDirectcCommonService {

    private final static Logger logger = LoggerFactory.getLogger(MshopDockInsideDirectcQuecCommonService.class);

    /** 对接服务层--金信微金融对接服务层内部直连服务群模块配置 */
    @Autowired
    private DockInsideDirectcConfig dockInsideDirectcConfig;

}
