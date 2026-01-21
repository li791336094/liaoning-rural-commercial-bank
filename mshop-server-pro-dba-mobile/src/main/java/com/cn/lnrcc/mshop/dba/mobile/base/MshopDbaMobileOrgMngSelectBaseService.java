package com.cn.lnrcc.mshop.dba.mobile.base;

import org.apache.dubbo.config.annotation.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.cn.lnrcc.mshop.bean.mobile.ImBranch;
import com.cn.lnrcc.mshop.bean.mobile.ImNetworkWithBLOBs;
import com.cn.lnrcc.mshop.dba.mobile.MshopDbaMobileCommonService;
import com.cn.lnrcc.mshop.mapper.mobile.*;
import java.math.BigDecimal;

/**
 * @金信微金融数据层手机端机构管理基础业务层
 * @author 包洪利
 */
@Service(interfaceClass = MshopDbaMobileOrgMngSelectBaseInterface.class, timeout = 120000)
@Component
public class MshopDbaMobileOrgMngSelectBaseService extends MshopDbaMobileCommonService implements MshopDbaMobileOrgMngSelectBaseInterface {

    private final static Logger logger = LoggerFactory.getLogger(MshopDbaMobileOrgMngSelectBaseService.class);

    /** 网点表 */
    @Autowired
    protected ImNetworkMapper imNetworkMapper;

    /** 机构表 */
    @Autowired
    protected ImBranchMapper imBranchMapper;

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
     * @机构表-基础查询
     * @param brhId 机构id
     * @return ImBranch 机构表
     * @throws Exception
     */
    public ImBranch selectByPrimaryKeyImBranchMapper(String brhId) throws Exception {

        return imBranchMapper.selectByPrimaryKey(brhId);
    }

}
