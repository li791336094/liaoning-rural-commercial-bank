package com.cn.lnrcc.mshop.dba.mobile.base;

import com.cn.lnrcc.mshop.bean.mobile.ImFollow;
import com.cn.lnrcc.mshop.bean.mobile.ImManager;
import com.cn.lnrcc.mshop.bean.mobile.ImNetwork;
import com.cn.lnrcc.mshop.bean.mobile.ImNetworkWithBLOBs;
import java.math.BigDecimal;
import java.util.List;

/**
 * @金信微金融数据层手机端网点管理事务基础接口
 * @author 包洪利
 */
public interface MshopDbaMobileOutletsMngTransBaseInterface {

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
     * @客户关注客户经理表-基础删除
     * @param followId 待办事项编号
     * @return int 客户关注客户经理表--删除条数
     * @throws Exception
     */
    public int deleteByPrimaryKeyImFollowMapper(BigDecimal followId) throws Exception;

    /**
     * @客户关注客户经理表-基础插入
     * @param imFollow 客户关注客户经理表-客户关注客户经理表
     * @return int 客户关注客户经理表--插入条数
     * @throws Exception
     */
    public int insertImFollowMapper(ImFollow imFollow) throws Exception;

    /**
     * @客户关注客户经理表-基础插入-null不更新
     * @param imFollow 客户关注客户经理表-客户关注客户经理表
     * @return int 客户关注客户经理表--插入条数
     * @throws Exception
     */
    public int insertSelectiveImFollowMapper(ImFollow imFollow) throws Exception;

    /**
     * @客户关注客户经理表-基础插入批量
     * @param lstImFollow 客户关注客户经理表-客户关注客户经理表
     * @return int 客户关注客户经理表--插入条数
     * @throws Exception
     */
    public int insertBatchImFollowMapper(List<ImFollow> lstImFollow) throws Exception;

    /**
     * @客户关注客户经理表-基础更新-null不更新
     * @param imFollow 客户关注客户经理表-客户关注客户经理表
     * @return int 客户关注客户经理表--更新条数
     * @throws Exception
     */
    public int updateByPrimaryKeySelectiveImFollowMapper(ImFollow imFollow) throws Exception;

    /**
     * @客户关注客户经理表-基础更新
     * @param imFollow 客户关注客户经理表-客户关注客户经理表
     * @return int 客户关注客户经理表--更新条数
     * @throws Exception
     */
    public int updateByPrimaryKeyImFollowMapper(ImFollow imFollow) throws Exception;

    /**
     * @客户经理表-基础删除
     * @param managerId 客户经理编号
     * @return int 客户经理表--删除条数
     * @throws Exception
     */
    public int deleteByPrimaryKeyImManagerMapper(BigDecimal managerId) throws Exception;

    /**
     * @客户经理表-基础插入
     * @param imManager 客户经理表-客户经理表
     * @return int 客户经理表--插入条数
     * @throws Exception
     */
    public int insertImManagerMapper(ImManager imManager) throws Exception;

    /**
     * @客户经理表-基础插入-null不更新
     * @param imManager 客户经理表-客户经理表
     * @return int 客户经理表--插入条数
     * @throws Exception
     */
    public int insertSelectiveImManagerMapper(ImManager imManager) throws Exception;

    /**
     * @客户经理表-基础插入批量
     * @param lstImManager 客户经理表-客户经理表
     * @return int 客户经理表--插入条数
     * @throws Exception
     */
    public int insertBatchImManagerMapper(List<ImManager> lstImManager) throws Exception;

    /**
     * @客户经理表-基础更新-null不更新
     * @param imManager 客户经理表-客户经理表
     * @return int 客户经理表--更新条数
     * @throws Exception
     */
    public int updateByPrimaryKeySelectiveImManagerMapper(ImManager imManager) throws Exception;

    /**
     * @客户经理表-基础更新
     * @param imManager 客户经理表-客户经理表
     * @return int 客户经理表--更新条数
     * @throws Exception
     */
    public int updateByPrimaryKeyImManagerMapper(ImManager imManager) throws Exception;

}
