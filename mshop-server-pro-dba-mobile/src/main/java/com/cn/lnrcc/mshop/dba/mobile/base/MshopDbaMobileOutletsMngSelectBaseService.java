package com.cn.lnrcc.mshop.dba.mobile.base;

import org.apache.dubbo.config.annotation.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.cn.lnrcc.mshop.bean.mobile.ImFollow;
import com.cn.lnrcc.mshop.bean.mobile.ImManager;
import com.cn.lnrcc.mshop.bean.mobile.ImNetworkWithBLOBs;
import com.cn.lnrcc.mshop.dba.mobile.MshopDbaMobileCommonService;
import com.cn.lnrcc.mshop.mapper.mobile.*;
import java.math.BigDecimal;

/**
 * @金信微金融数据层手机端网点管理基础业务层
 * @author 包洪利
 */
@Service(interfaceClass = MshopDbaMobileOutletsMngSelectBaseInterface.class, timeout = 120000)
@Component
public class MshopDbaMobileOutletsMngSelectBaseService extends MshopDbaMobileCommonService implements MshopDbaMobileOutletsMngSelectBaseInterface {

    private final static Logger logger = LoggerFactory.getLogger(MshopDbaMobileOutletsMngSelectBaseService.class);

    /** 网点表 */
    @Autowired
    protected ImNetworkMapper imNetworkMapper;

    /** 客户关注客户经理表 */
    @Autowired
    protected ImFollowMapper imFollowMapper;

    /** 客户经理表 */
    @Autowired
    protected ImManagerMapper imManagerMapper;

    /**
     * @网点表-基础查询
     * @param networkId 网点编号
     * @return ImNetworkWithBLOBs 网点表--数据块实体
     * @throws Exception
     */
    public ImNetworkWithBLOBs selectByPrimaryKeyImNetworkMapper(BigDecimal networkId) throws Exception {

        return imNetworkMapper.selectByPrimaryKey(networkId);
    }

    /**
     * @客户关注客户经理表-基础查询
     * @param followId 待办事项编号
     * @return ImFollow 客户关注客户经理表
     * @throws Exception
     */
    public ImFollow selectByPrimaryKeyImFollowMapper(BigDecimal followId) throws Exception {

        return imFollowMapper.selectByPrimaryKey(followId);
    }

    /**
     * @客户经理表-基础查询
     * @param managerId 客户经理编号
     * @return ImManager 客户经理表
     * @throws Exception
     */
    public ImManager selectByPrimaryKeyImManagerMapper(BigDecimal managerId) throws Exception {

        return imManagerMapper.selectByPrimaryKey(managerId);
    }

}
