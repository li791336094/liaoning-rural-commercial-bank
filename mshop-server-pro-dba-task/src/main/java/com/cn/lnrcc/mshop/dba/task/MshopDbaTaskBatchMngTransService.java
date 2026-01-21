package com.cn.lnrcc.mshop.dba.task;

import org.apache.dubbo.config.annotation.Reference;
import org.apache.dubbo.config.annotation.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import com.cn.lnrcc.mshop.config.DbaTaskConfig;
import org.springframework.transaction.annotation.Transactional;
import com.cn.lnrcc.mshop.plug.redis.CacheInterface;

import com.cn.lnrcc.mshop.common.MessageConst;
import com.cn.lnrcc.mshop.config.DbaTaskConfig;
import com.cn.lnrcc.mshop.dba.task.base.*;

/**
 * @金信微金融数据层任务批量管理事务业务层
 * @author 包洪利
 */
@Service(interfaceClass = MshopDbaTaskBatchMngTransInterface.class, timeout = 120000)
@Component
@Transactional
public class MshopDbaTaskBatchMngTransService extends MshopDbaTaskBatchMngTransBaseService implements MshopDbaTaskBatchMngTransInterface {

    private final static Logger logger = LoggerFactory.getLogger(MshopDbaTaskBatchMngTransService.class);

    /** 数据层--mshop数据层任务服务群配置 */
    @Autowired
    private DbaTaskConfig dbaTaskConfig;

    /** Redis缓存服务 */
    @Reference(timeout = 120000)
    private CacheInterface cacheInterface;

}
