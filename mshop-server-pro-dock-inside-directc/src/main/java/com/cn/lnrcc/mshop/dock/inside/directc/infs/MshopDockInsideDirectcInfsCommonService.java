package com.cn.lnrcc.mshop.dock.inside.directc.infs;

import com.cn.lnrcc.mshop.common.MessageConst;
import com.cn.lnrcc.mshop.config.DockInsideDirectcConfig;
import com.cn.lnrcc.mshop.dock.inside.directc.MshopDockInsideDirectcCommonService;
import com.cn.lnrcc.mshop.dock.inside.directc.wgs.Sm4Utils;
import com.cn.lnrcc.utils.http.LnrccHttpUtil;
import com.cn.lnrcc.utils.json.JsonUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @对接服务层--金信微金融对接服务层内部直连infs普惠金融服务群通用模块
 * @author 包洪利
 */
@Component
public class MshopDockInsideDirectcInfsCommonService extends MshopDockInsideDirectcCommonService {

    private final static Logger logger = LoggerFactory.getLogger(MshopDockInsideDirectcInfsCommonService.class);

    /** 对接服务层--金信微金融对接服务层内部直连服务群模块配置 */
    @Autowired
    private DockInsideDirectcConfig dockInsideDirectcConfig;
}
