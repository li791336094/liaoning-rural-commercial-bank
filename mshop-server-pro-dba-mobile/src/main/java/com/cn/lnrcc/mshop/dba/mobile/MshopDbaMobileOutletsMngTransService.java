package com.cn.lnrcc.mshop.dba.mobile;

import org.apache.dubbo.config.annotation.Reference;
import org.apache.dubbo.config.annotation.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import com.cn.lnrcc.mshop.config.DbaMobileConfig;
import org.springframework.transaction.annotation.Transactional;
import com.cn.lnrcc.mshop.plug.redis.CacheInterface;

import com.cn.lnrcc.mshop.common.MessageConst;
import com.cn.lnrcc.mshop.config.DbaMobileConfig;
import com.cn.lnrcc.mshop.dba.mobile.base.*;

/**
 * @金信微金融数据层手机端网点管理事务业务层
 * @author 包洪利
 */
@Service(interfaceClass = MshopDbaMobileOutletsMngTransInterface.class, timeout = 120000)
@Component
@Transactional
public class MshopDbaMobileOutletsMngTransService extends MshopDbaMobileOutletsMngTransBaseService implements MshopDbaMobileOutletsMngTransInterface {

    private final static Logger logger = LoggerFactory.getLogger(MshopDbaMobileOutletsMngTransService.class);

    /** 数据层--mshop数据层手机端服务群配置 */
    @Autowired
    private DbaMobileConfig dbaMobileConfig;

    /** Redis缓存服务 */
    @Reference(timeout = 120000)
    private CacheInterface cacheInterface;

}
