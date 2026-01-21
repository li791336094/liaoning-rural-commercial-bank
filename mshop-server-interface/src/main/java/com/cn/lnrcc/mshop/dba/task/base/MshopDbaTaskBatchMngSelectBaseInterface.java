package com.cn.lnrcc.mshop.dba.task.base;

import com.cn.lnrcc.mshop.bean.task.TblBatchHandleLog;
import com.cn.lnrcc.mshop.bean.task.TblBatchHandleMngKey;
import com.cn.lnrcc.mshop.bean.task.TblBatchHandleMngWithBLOBs;

/**
 * @金信微金融数据层任务批量管理基础接口
 * @author 包洪利
 */
public interface MshopDbaTaskBatchMngSelectBaseInterface {

    /**
     * @批量处理管理表-基础查询
     * @param tblBatchHandleMngKey 批量处理管理表--主键实体
     * @return TblBatchHandleMngWithBLOBs 批量处理管理表--数据块实体
     * @throws Exception
     */
    public TblBatchHandleMngWithBLOBs selectByPrimaryKeyTblBatchHandleMngMapper(TblBatchHandleMngKey tblBatchHandleMngKey) throws Exception;

    /**
     * @批量处理日志表-基础查询
     * @param logId 日志ID
     * @return TblBatchHandleLog 批量处理日志表
     * @throws Exception
     */
    public TblBatchHandleLog selectByPrimaryKeyTblBatchHandleLogMapper(String logId) throws Exception;

}
