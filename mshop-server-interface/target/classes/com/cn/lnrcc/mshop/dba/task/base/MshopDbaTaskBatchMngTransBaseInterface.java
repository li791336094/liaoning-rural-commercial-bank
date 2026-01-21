package com.cn.lnrcc.mshop.dba.task.base;

import com.cn.lnrcc.mshop.bean.task.TblBatchHandleLog;
import com.cn.lnrcc.mshop.bean.task.TblBatchHandleMng;
import com.cn.lnrcc.mshop.bean.task.TblBatchHandleMngKey;
import com.cn.lnrcc.mshop.bean.task.TblBatchHandleMngWithBLOBs;
import java.util.List;

/**
 * @金信微金融数据层任务批量管理事务基础接口
 * @author 包洪利
 */
public interface MshopDbaTaskBatchMngTransBaseInterface {

    /**
     * @批量处理管理表-基础删除
     * @param tblBatchHandleMngKey 批量处理管理表--主键实体
     * @return int 批量处理管理表--删除条数
     * @throws Exception
     */
    public int deleteByPrimaryKeyTblBatchHandleMngMapper(TblBatchHandleMngKey tblBatchHandleMngKey) throws Exception;

    /**
     * @批量处理管理表-基础插入
     * @param tblBatchHandleMngWithBLOBs 批量处理管理表-数据块实体
     * @return int 批量处理管理表--插入条数
     * @throws Exception
     */
    public int insertTblBatchHandleMngMapper(TblBatchHandleMngWithBLOBs tblBatchHandleMngWithBLOBs) throws Exception;

    /**
     * @批量处理管理表-基础插入-null不更新
     * @param tblBatchHandleMngWithBLOBs 批量处理管理表-数据块实体
     * @return int 批量处理管理表--插入条数
     * @throws Exception
     */
    public int insertSelectiveTblBatchHandleMngMapper(TblBatchHandleMngWithBLOBs tblBatchHandleMngWithBLOBs) throws Exception;

    /**
     * @批量处理管理表-基础插入批量
     * @param lstTblBatchHandleMngWithBLOBs 批量处理管理表-数据块实体
     * @return int 批量处理管理表--插入条数
     * @throws Exception
     */
    public int insertBatchTblBatchHandleMngMapper(List<TblBatchHandleMngWithBLOBs> lstTblBatchHandleMngWithBLOBs) throws Exception;

    /**
     * @批量处理管理表-基础更新-数据块实体-null不更新
     * @param tblBatchHandleMngWithBLOBs 批量处理管理表-数据块实体
     * @return int 批量处理管理表--更新条数
     * @throws Exception
     */
    public int updateByPrimaryKeySelectiveTblBatchHandleMngMapper(TblBatchHandleMngWithBLOBs tblBatchHandleMngWithBLOBs) throws Exception;

    /**
     * @批量处理管理表-基础更新-数据块实体
     * @param tblBatchHandleMngWithBLOBs 批量处理管理表-数据块实体
     * @return int 批量处理管理表--更新条数
     * @throws Exception
     */
    public int updateByPrimaryKeyWithBLOBsTblBatchHandleMngMapper(TblBatchHandleMngWithBLOBs tblBatchHandleMngWithBLOBs) throws Exception;

    /**
     * @批量处理管理表-基础更新
     * @param tblBatchHandleMng 批量处理管理表-批量处理管理表
     * @return int 批量处理管理表--更新条数
     * @throws Exception
     */
    public int updateByPrimaryKeyTblBatchHandleMngMapper(TblBatchHandleMng tblBatchHandleMng) throws Exception;

    /**
     * @批量处理日志表-基础删除
     * @param logId 日志ID
     * @return int 批量处理日志表--删除条数
     * @throws Exception
     */
    public int deleteByPrimaryKeyTblBatchHandleLogMapper(String logId) throws Exception;

    /**
     * @批量处理日志表-基础插入
     * @param tblBatchHandleLog 批量处理日志表-批量处理日志表
     * @return int 批量处理日志表--插入条数
     * @throws Exception
     */
    public int insertTblBatchHandleLogMapper(TblBatchHandleLog tblBatchHandleLog) throws Exception;

    /**
     * @批量处理日志表-基础插入-null不更新
     * @param tblBatchHandleLog 批量处理日志表-批量处理日志表
     * @return int 批量处理日志表--插入条数
     * @throws Exception
     */
    public int insertSelectiveTblBatchHandleLogMapper(TblBatchHandleLog tblBatchHandleLog) throws Exception;

    /**
     * @批量处理日志表-基础插入批量
     * @param lstTblBatchHandleLog 批量处理日志表-批量处理日志表
     * @return int 批量处理日志表--插入条数
     * @throws Exception
     */
    public int insertBatchTblBatchHandleLogMapper(List<TblBatchHandleLog> lstTblBatchHandleLog) throws Exception;

    /**
     * @批量处理日志表-基础更新-null不更新
     * @param tblBatchHandleLog 批量处理日志表-批量处理日志表
     * @return int 批量处理日志表--更新条数
     * @throws Exception
     */
    public int updateByPrimaryKeySelectiveTblBatchHandleLogMapper(TblBatchHandleLog tblBatchHandleLog) throws Exception;

    /**
     * @批量处理日志表-基础更新
     * @param tblBatchHandleLog 批量处理日志表-批量处理日志表
     * @return int 批量处理日志表--更新条数
     * @throws Exception
     */
    public int updateByPrimaryKeyTblBatchHandleLogMapper(TblBatchHandleLog tblBatchHandleLog) throws Exception;

}
