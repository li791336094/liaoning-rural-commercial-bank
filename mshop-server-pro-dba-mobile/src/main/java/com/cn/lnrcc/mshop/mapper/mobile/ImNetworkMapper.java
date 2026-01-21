package com.cn.lnrcc.mshop.mapper.mobile;

import java.math.BigDecimal;
import java.util.List;
import com.cn.lnrcc.mshop.bean.mobile.ImNetwork;
import com.cn.lnrcc.mshop.bean.mobile.ImNetworkWithBLOBs;

/**
 * @数据层--网点表--中间件
 * @author 包洪利
 * @version 1.0.0 包洪利 2022-06-16 初始版本
 */
public interface ImNetworkMapper {

    /**
     * @网点表
     * @param networkId 网点编号
     * @return ImNetworkWithBLOBs 网点表--数据块实体
     */
    ImNetworkWithBLOBs selectByPrimaryKey(BigDecimal networkId);

    /**
     * @网点表
     * @param networkId 网点编号
     * @return int 网点表--删除条数
     */
    int deleteByPrimaryKey(BigDecimal networkId);

    /**
     * @网点表
     * @param imNetworkWithBLOBs 网点表-数据块实体
     * @return int 网点表--插入条数
     */
    int insert(ImNetworkWithBLOBs imNetworkWithBLOBs);

    /**
     * @网点表-null不更新
     * @param imNetworkWithBLOBs 网点表-数据块实体
     * @return int 网点表--插入条数
     */
    int insertSelective(ImNetworkWithBLOBs imNetworkWithBLOBs);

    /**
     * @网点表
     * @param lstImNetworkWithBLOBs 网点表-数据块实体
     * @return int 网点表--插入条数
     */
    int insertBatch(List<ImNetworkWithBLOBs> lstImNetworkWithBLOBs);

    /**
     * @网点表-数据块实体（null不更新）
     * @param imNetworkWithBLOBs 网点表-数据块实体
     * @return int 网点表--更新条数
     */
    int updateByPrimaryKeySelective(ImNetworkWithBLOBs imNetworkWithBLOBs);

    /**
     * @网点表-数据块实体
     * @param imNetworkWithBLOBs 网点表-数据块实体
     * @return int 网点表--更新条数
     */
    int updateByPrimaryKeyWithBLOBs(ImNetworkWithBLOBs imNetworkWithBLOBs);

    /**
     * @网点表
     * @param imNetwork 网点表-网点表
     * @return int 网点表--更新条数
     */
    int updateByPrimaryKey(ImNetwork imNetwork);

    /**
     * @网点表
     * @param branchId 所属支行编号
     * @return ImNetworkWithBLOBs 网点表--数据块实体
     */
    ImNetworkWithBLOBs selectByBranchId(String branchId);
}