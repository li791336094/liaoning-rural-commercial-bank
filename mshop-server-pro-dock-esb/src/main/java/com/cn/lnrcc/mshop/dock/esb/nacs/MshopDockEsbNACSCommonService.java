package com.cn.lnrcc.mshop.dock.esb.nacs;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.cn.lnrcc.mshop.config.DockEsbConfig;
import com.cn.lnrcc.mshop.dock.esb.MshopDockEsbCommonService;

/**
 * @金信微金融--对接服务层--ESB代理--农信银网联系统--通用--服务类
 * @author 包洪利
 */
@Component
public class MshopDockEsbNACSCommonService extends MshopDockEsbCommonService {

    private final static Logger logger = LoggerFactory.getLogger(MshopDockEsbNACSCommonService.class);

    /** 对接服务层--mshop对接服务层ESB代理服务群配置 */
    @Autowired
    private DockEsbConfig dockEsbConfig;

}
