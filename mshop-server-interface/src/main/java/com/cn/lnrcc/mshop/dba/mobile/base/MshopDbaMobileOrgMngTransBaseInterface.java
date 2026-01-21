package com.cn.lnrcc.mshop.dba.mobile.base;

import com.cn.lnrcc.mshop.bean.mobile.ImBranch;
import com.cn.lnrcc.mshop.bean.mobile.ImNetwork;
import com.cn.lnrcc.mshop.bean.mobile.ImNetworkWithBLOBs;
import java.math.BigDecimal;
import java.util.List;

/**
 * @金信微金融数据层手机端机构管理事务基础接口
 * @author 包洪利
 */
public interface MshopDbaMobileOrgMngTransBaseInterface {

    /**
     * @网点表-基础删除
     * @param networkId 网点编号
     * @return int 网点表--删除条数
     * @throws Exception
     */
    public int deleteByPrimaryKeyImNetworkMapper(BigDecimal networkId) throws Exception;

    /**
     * @网点表-基础插入
     * @param imNetworkWithBLOBs 网点表-数据块实体
     * @return int 网点表--插入条数
     * @throws Exception
     */
    public int insertImNetworkMapper(ImNetworkWithBLOBs imNetworkWithBLOBs) throws Exception;

    /**
     * @网点表-基础插入-null不更新
     * @param imNetworkWithBLOBs 网点表-数据块实体
     * @return int 网点表--插入条数
     * @throws Exception
     */
    public int insertSelectiveImNetworkMapper(ImNetworkWithBLOBs imNetworkWithBLOBs) throws Exception;

    /**
     * @网点表-基础插入批量
     * @param lstImNetworkWithBLOBs 网点表-数据块实体
     * @return int 网点表--插入条数
     * @throws Exception
     */
    public int insertBatchImNetworkMapper(List<ImNetworkWithBLOBs> lstImNetworkWithBLOBs) throws Exception;

    /**
     * @网点表-基础更新-数据块实体-null不更新
     * @param imNetworkWithBLOBs 网点表-数据块实体
     * @return int 网点表--更新条数
     * @throws Exception
     */
    public int updateByPrimaryKeySelectiveImNetworkMapper(ImNetworkWithBLOBs imNetworkWithBLOBs) throws Exception;

    /**
     * @网点表-基础更新-数据块实体
     * @param imNetworkWithBLOBs 网点表-数据块实体
     * @return int 网点表--更新条数
     * @throws Exception
     */
    public int updateByPrimaryKeyWithBLOBsImNetworkMapper(ImNetworkWithBLOBs imNetworkWithBLOBs) throws Exception;

    /**
     * @网点表-基础更新
     * @param imNetwork 网点表-网点表
     * @return int 网点表--更新条数
     * @throws Exception
     */
    public int updateByPrimaryKeyImNetworkMapper(ImNetwork imNetwork) throws Exception;

    /**
     * @机构表-基础删除
     * @param brhId 机构id
     * @return int 机构表--删除条数
     * @throws Exception
     */
    public int deleteByPrimaryKeyImBranchMapper(String brhId) throws Exception;

    /**
     * @机构表-基础插入
     * @param imBranch 机构表-机构表
     * @return int 机构表--插入条数
     * @throws Exception
     */
    public int insertImBranchMapper(ImBranch imBranch) throws Exception;

    /**
     * @机构表-基础插入-null不更新
     * @param imBranch 机构表-机构表
     * @return int 机构表--插入条数
     * @throws Exception
     */
    public int insertSelectiveImBranchMapper(ImBranch imBranch) throws Exception;

    /**
     * @机构表-基础插入批量
     * @param lstImBranch 机构表-机构表
     * @return int 机构表--插入条数
     * @throws Exception
     */
    public int insertBatchImBranchMapper(List<ImBranch> lstImBranch) throws Exception;

    /**
     * @机构表-基础更新-null不更新
     * @param imBranch 机构表-机构表
     * @return int 机构表--更新条数
     * @throws Exception
     */
    public int updateByPrimaryKeySelectiveImBranchMapper(ImBranch imBranch) throws Exception;

    /**
     * @机构表-基础更新
     * @param imBranch 机构表-机构表
     * @return int 机构表--更新条数
     * @throws Exception
     */
    public int updateByPrimaryKeyImBranchMapper(ImBranch imBranch) throws Exception;

}
