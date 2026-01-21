package com.cn.lnrcc.mshop.mapper.task;

import java.util.List;
import com.cn.lnrcc.mshop.bean.task.TblBatchHandleLog;

/**
 * @数据层--批量处理日志表--中间件
 * @author 包洪利
 * @version 1.0.0 包洪利 2022-08-21 初始版本
 */
public interface TblBatchHandleLogMapper {

    /**
     * @批量处理日志表-基础查询
     * @param logId 日志ID
     * @return TblBatchHandleLog 批量处理日志表
     */
    TblBatchHandleLog selectByPrimaryKey(String logId);

    /**
     * @批量处理日志表-基础删除
     * @param logId 日志ID
     * @return int 批量处理日志表--删除条数
     */
    int deleteByPrimaryKey(String logId);

    /**
     * @批量处理日志表-基础插入
     * @param tblBatchHandleLog 批量处理日志表-批量处理日志表
     * @return int 批量处理日志表--插入条数
     */
    int insert(TblBatchHandleLog tblBatchHandleLog);

    /**
     * @批量处理日志表-基础插入-null不更新
     * @param tblBatchHandleLog 批量处理日志表-批量处理日志表
     * @return int 批量处理日志表--插入条数
     */
    int insertSelective(TblBatchHandleLog tblBatchHandleLog);

    /**
     * @批量处理日志表-基础插入批量
     * @param lstTblBatchHandleLog 批量处理日志表-批量处理日志表
     * @return int 批量处理日志表--插入条数
     */
    int insertBatch(List<TblBatchHandleLog> lstTblBatchHandleLog);

    /**
     * @批量处理日志表-基础更新-null不更新
     * @param tblBatchHandleLog 批量处理日志表-批量处理日志表
     * @return int 批量处理日志表--更新条数
     */
    int updateByPrimaryKeySelective(TblBatchHandleLog tblBatchHandleLog);

    /**
     * @批量处理日志表-基础更新
     * @param tblBatchHandleLog 批量处理日志表-批量处理日志表
     * @return int 批量处理日志表--更新条数
     */
    int updateByPrimaryKey(TblBatchHandleLog tblBatchHandleLog);
}