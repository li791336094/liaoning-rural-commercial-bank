package com.cn.lnrcc.mshop.dba.task.base;

import org.apache.dubbo.config.annotation.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.cn.lnrcc.mshop.bean.task.TblBatchHandleLog;
import com.cn.lnrcc.mshop.bean.task.TblBatchHandleMngKey;
import com.cn.lnrcc.mshop.bean.task.TblBatchHandleMngWithBLOBs;
import com.cn.lnrcc.mshop.dba.task.MshopDbaTaskCommonService;
import com.cn.lnrcc.mshop.mapper.task.*;

/**
 * @金信微金融数据层任务批量管理基础业务层
 * @author 包洪利
 */
@Service(interfaceClass = MshopDbaTaskBatchMngSelectBaseInterface.class, timeout = 120000)
@Component
public class MshopDbaTaskBatchMngSelectBaseService extends MshopDbaTaskCommonService implements MshopDbaTaskBatchMngSelectBaseInterface {

    private final static Logger logger = LoggerFactory.getLogger(MshopDbaTaskBatchMngSelectBaseService.class);

    /** 批量处理管理表 */
    @Autowired
    protected TblBatchHandleMngMapper tblBatchHandleMngMapper;

    /** 批量处理日志表 */
    @Autowired
    protected TblBatchHandleLogMapper tblBatchHandleLogMapper;

    /**
     * @批量处理管理表-基础查询
     * @param tblBatchHandleMngKey 批量处理管理表--主键实体
     * @return TblBatchHandleMngWithBLOBs 批量处理管理表--数据块实体
     * @throws Exception
     */
    public TblBatchHandleMngWithBLOBs selectByPrimaryKeyTblBatchHandleMngMapper(TblBatchHandleMngKey tblBatchHandleMngKey) throws Exception {

        return tblBatchHandleMngMapper.selectByPrimaryKey(tblBatchHandleMngKey);
    }

    /**
     * @批量处理日志表-基础查询
     * @param logId 日志ID
     * @return TblBatchHandleLog 批量处理日志表
     * @throws Exception
     */
    public TblBatchHandleLog selectByPrimaryKeyTblBatchHandleLogMapper(String logId) throws Exception {

        return tblBatchHandleLogMapper.selectByPrimaryKey(logId);
    }

}
