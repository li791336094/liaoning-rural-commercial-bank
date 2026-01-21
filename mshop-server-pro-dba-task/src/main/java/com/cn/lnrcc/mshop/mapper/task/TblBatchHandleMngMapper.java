package com.cn.lnrcc.mshop.mapper.task;

import java.util.List;
import java.util.Map;

import com.cn.lnrcc.mshop.bean.task.TblBatchHandleMngKey;
import com.cn.lnrcc.mshop.bean.task.TblBatchHandleMngWithBLOBs;
import com.cn.lnrcc.mshop.bean.task.TblBatchHandleMng;

/**
 * @数据层--批量处理管理表--中间件
 * @author 包洪利
 * @version 1.0.0 包洪利 2023-05-17 初始版本
 */
public interface TblBatchHandleMngMapper {

    /**
     * @批量处理管理表-基础查询
     * @param tblBatchHandleMngKey 批量处理管理表--主键实体
     * @return TblBatchHandleMngWithBLOBs 批量处理管理表--数据块实体
     */
    TblBatchHandleMngWithBLOBs selectByPrimaryKey(TblBatchHandleMngKey tblBatchHandleMngKey);

    /**
     * @批量处理管理表-基础删除
     * @param tblBatchHandleMngKey 批量处理管理表--主键实体
     * @return int 批量处理管理表--删除条数
     */
    int deleteByPrimaryKey(TblBatchHandleMngKey tblBatchHandleMngKey);

    /**
     * @批量处理管理表-基础插入
     * @param tblBatchHandleMngWithBLOBs 批量处理管理表-数据块实体
     * @return int 批量处理管理表--插入条数
     */
    int insert(TblBatchHandleMngWithBLOBs tblBatchHandleMngWithBLOBs);

    /**
     * @批量处理管理表-基础插入-null不更新
     * @param tblBatchHandleMngWithBLOBs 批量处理管理表-数据块实体
     * @return int 批量处理管理表--插入条数
     */
    int insertSelective(TblBatchHandleMngWithBLOBs tblBatchHandleMngWithBLOBs);

    /**
     * @批量处理管理表-基础插入批量
     * @param lstTblBatchHandleMngWithBLOBs 批量处理管理表-数据块实体
     * @return int 批量处理管理表--插入条数
     */
    int insertBatch(List<TblBatchHandleMngWithBLOBs> lstTblBatchHandleMngWithBLOBs);

    /**
     * @批量处理管理表-基础更新-数据块实体-null不更新
     * @param tblBatchHandleMngWithBLOBs 批量处理管理表-数据块实体
     * @return int 批量处理管理表--更新条数
     */
    int updateByPrimaryKeySelective(TblBatchHandleMngWithBLOBs tblBatchHandleMngWithBLOBs);

    /**
     * @批量处理管理表-基础更新-数据块实体
     * @param tblBatchHandleMngWithBLOBs 批量处理管理表-数据块实体
     * @return int 批量处理管理表--更新条数
     */
    int updateByPrimaryKeyWithBLOBs(TblBatchHandleMngWithBLOBs tblBatchHandleMngWithBLOBs);

    /**
     * @批量处理管理表-基础更新
     * @param tblBatchHandleMng 批量处理管理表-批量处理管理表
     * @return int 批量处理管理表--更新条数
     */
    int updateByPrimaryKey(TblBatchHandleMng tblBatchHandleMng);

    /**
     * @批量处理表达式信息查询
     * @return 表达式信息
     */
    List<Map<String, Object>> selectBatchHandleExpresInfo();
}