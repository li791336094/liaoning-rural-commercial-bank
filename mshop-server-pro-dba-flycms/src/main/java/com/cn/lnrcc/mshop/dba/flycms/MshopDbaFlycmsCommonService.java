package com.cn.lnrcc.mshop.dba.flycms;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import com.cn.lnrcc.mshop.config.DbaFlycmsConfig;

import com.cn.lnrcc.framework.service.BaseService;
import com.cn.lnrcc.mshop.common.MessageConst;
import com.cn.lnrcc.mshop.config.DbaFlycmsConfig;

/**
 * @金信微金融数据层文章资讯通用业务层
 * @author 包洪利
 */
@Component
public class MshopDbaFlycmsCommonService extends BaseService {

    private final static Logger logger = LoggerFactory.getLogger(MshopDbaFlycmsCommonService.class);

    /** 数据层--mshop数据层文章资讯服务群配置 */
    @Autowired
    private DbaFlycmsConfig dbaFlycmsConfig;

}
