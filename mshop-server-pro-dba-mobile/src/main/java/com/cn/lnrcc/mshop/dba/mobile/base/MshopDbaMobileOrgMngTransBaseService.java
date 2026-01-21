package com.cn.lnrcc.mshop.dba.mobile.base;

import org.apache.dubbo.config.annotation.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import com.cn.lnrcc.mshop.bean.mobile.ImBranch;
import com.cn.lnrcc.mshop.bean.mobile.ImNetwork;
import com.cn.lnrcc.mshop.bean.mobile.ImNetworkWithBLOBs;
import com.cn.lnrcc.mshop.dba.mobile.MshopDbaMobileCommonService;
import com.cn.lnrcc.mshop.mapper.mobile.*;
import java.math.BigDecimal;
import java.util.List;

/**
 * @金信微金融数据层手机端机构管理事务基础业务层
 * @author 包洪利
 */
@Service(interfaceClass = MshopDbaMobileOrgMngTransBaseInterface.class, timeout = 120000)
@Component
@Transactional
public class MshopDbaMobileOrgMngTransBaseService extends MshopDbaMobileCommonService implements MshopDbaMobileOrgMngTransBaseInterface {

    private final static Logger logger = LoggerFactory.getLogger(MshopDbaMobileOrgMngTransBaseService.class);

    /** 网点表 */
    @Autowired
    protected ImNetworkMapper imNetworkMapper;

    /** 机构表 */
    @Autowired
    protected ImBranchMapper imBranchMapper;

    /**
     * @网点表-基础删除
     * @param networkId 网点编号
     * @return int 网点表--删除条数
     * @throws Exception
     */
    public int deleteByPrimaryKeyImNetworkMapper(BigDecimal networkId) throws Exception {

        return imNetworkMapper.deleteByPrimaryKey(networkId);
    }

    /**
     * @网点表-基础插入
     * @param imNetworkWithBLOBs 网点表-数据块实体
     * @return int 网点表--插入条数
     * @throws Exception
     */
    public int insertImNetworkMapper(ImNetworkWithBLOBs imNetworkWithBLOBs) throws Exception {

        return imNetworkMapper.insert(imNetworkWithBLOBs);
    }

    /**
     * @网点表-基础插入-null不更新
     * @param imNetworkWithBLOBs 网点表-数据块实体
     * @return int 网点表--插入条数
     * @throws Exception
     */
    public int insertSelectiveImNetworkMapper(ImNetworkWithBLOBs imNetworkWithBLOBs) throws Exception {

        return imNetworkMapper.insertSelective(imNetworkWithBLOBs);
    }

    /**
     * @网点表-基础插入批量
     * @param lstImNetworkWithBLOBs 网点表-数据块实体
     * @return int 网点表--插入条数
     * @throws Exception
     */
    public int insertBatchImNetworkMapper(List<ImNetworkWithBLOBs> lstImNetworkWithBLOBs) throws Exception {

        return imNetworkMapper.insertBatch(lstImNetworkWithBLOBs);
    }

    /**
     * @网点表-基础更新-数据块实体-null不更新
     * @param imNetworkWithBLOBs 网点表-数据块实体
     * @return int 网点表--更新条数
     * @throws Exception
     */
    public int updateByPrimaryKeySelectiveImNetworkMapper(ImNetworkWithBLOBs imNetworkWithBLOBs) throws Exception {

        return imNetworkMapper.updateByPrimaryKeySelective(imNetworkWithBLOBs);
    }

    /**
     * @网点表-基础更新-数据块实体
     * @param imNetworkWithBLOBs 网点表-数据块实体
     * @return int 网点表--更新条数
     * @throws Exception
     */
    public int updateByPrimaryKeyWithBLOBsImNetworkMapper(ImNetworkWithBLOBs imNetworkWithBLOBs) throws Exception {

        return imNetworkMapper.updateByPrimaryKeyWithBLOBs(imNetworkWithBLOBs);
    }

    /**
     * @网点表-基础更新
     * @param imNetwork 网点表-网点表
     * @return int 网点表--更新条数
     * @throws Exception
     */
    public int updateByPrimaryKeyImNetworkMapper(ImNetwork imNetwork) throws Exception {

        return imNetworkMapper.updateByPrimaryKey(imNetwork);
    }

    /**
     * @机构表-基础删除
     * @param brhId 机构id
     * @return int 机构表--删除条数
     * @throws Exception
     */
    public int deleteByPrimaryKeyImBranchMapper(String brhId) throws Exception {

        return imBranchMapper.deleteByPrimaryKey(brhId);
    }

    /**
     * @机构表-基础插入
     * @param imBranch 机构表-机构表
     * @return int 机构表--插入条数
     * @throws Exception
     */
    public int insertImBranchMapper(ImBranch imBranch) throws Exception {

        return imBranchMapper.insert(imBranch);
    }

    /**
     * @机构表-基础插入-null不更新
     * @param imBranch 机构表-机构表
     * @return int 机构表--插入条数
     * @throws Exception
     */
    public int insertSelectiveImBranchMapper(ImBranch imBranch) throws Exception {

        return imBranchMapper.insertSelective(imBranch);
    }

    /**
     * @机构表-基础插入批量
     * @param lstImBranch 机构表-机构表
     * @return int 机构表--插入条数
     * @throws Exception
     */
    public int insertBatchImBranchMapper(List<ImBranch> lstImBranch) throws Exception {

        return imBranchMapper.insertBatch(lstImBranch);
    }

    /**
     * @机构表-基础更新-null不更新
     * @param imBranch 机构表-机构表
     * @return int 机构表--更新条数
     * @throws Exception
     */
    public int updateByPrimaryKeySelectiveImBranchMapper(ImBranch imBranch) throws Exception {

        return imBranchMapper.updateByPrimaryKeySelective(imBranch);
    }

    /**
     * @机构表-基础更新
     * @param imBranch 机构表-机构表
     * @return int 机构表--更新条数
     * @throws Exception
     */
    public int updateByPrimaryKeyImBranchMapper(ImBranch imBranch) throws Exception {

        return imBranchMapper.updateByPrimaryKey(imBranch);
    }

}
