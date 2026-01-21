package com.cn.lnrcc.mshop.dba.task;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import com.cn.lnrcc.mshop.config.DbaTaskConfig;

import com.cn.lnrcc.framework.service.BaseService;
import com.cn.lnrcc.mshop.common.MessageConst;
import com.cn.lnrcc.mshop.config.DbaTaskConfig;

/**
 * @金信微金融数据层任务通用业务层
 * @author 包洪利
 */
@Component
public class MshopDbaTaskCommonService extends BaseService {

    private final static Logger logger = LoggerFactory.getLogger(MshopDbaTaskCommonService.class);

    /** 数据层--mshop数据层任务服务群配置 */
    @Autowired
    private DbaTaskConfig dbaTaskConfig;

}
