package com.cn.lnrcc.mshop.dba.flycms;

import org.apache.dubbo.config.annotation.Reference;
import org.apache.dubbo.config.annotation.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import com.cn.lnrcc.mshop.config.DbaFlycmsConfig;
import org.springframework.transaction.annotation.Transactional;
import com.cn.lnrcc.mshop.plug.redis.CacheInterface;

import com.cn.lnrcc.mshop.common.MessageConst;
import com.cn.lnrcc.mshop.config.DbaFlycmsConfig;
import com.cn.lnrcc.mshop.dba.flycms.base.*;

/**
 * @金信微金融数据层文章资讯文章管理事务业务层
 * @author 包洪利
 */
@Service(interfaceClass = MshopDbaFlycmsArticleMngTransInterface.class, timeout = 120000)
@Component
@Transactional
public class MshopDbaFlycmsArticleMngTransService extends MshopDbaFlycmsArticleMngTransBaseService implements MshopDbaFlycmsArticleMngTransInterface {

    private final static Logger logger = LoggerFactory.getLogger(MshopDbaFlycmsArticleMngTransService.class);

    /** 数据层--mshop数据层文章资讯服务群配置 */
    @Autowired
    private DbaFlycmsConfig dbaFlycmsConfig;

    /** Redis缓存服务 */
    @Reference(timeout = 120000)
    private CacheInterface cacheInterface;

}
