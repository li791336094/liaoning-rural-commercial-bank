package com.cn.lnrcc.mshop.mapper.mobile;

import java.util.List;
import com.cn.lnrcc.mshop.bean.mobile.TblCommonMngLogWithBLOBs;
import com.cn.lnrcc.mshop.bean.mobile.TblCommonMngLog;

/**
 * @数据层--通用管理日志表--中间件
 * @author 包洪利
 * @version 1.0.0 包洪利 2023-02-20 初始版本
 */
public interface TblCommonMngLogMapper {

    /**
     * @通用管理日志表-基础查询
     * @param logId 日志ID
     * @return TblCommonMngLogWithBLOBs 通用管理日志表--数据块实体
     */
    TblCommonMngLogWithBLOBs selectByPrimaryKey(String logId);

    /**
     * @通用管理日志表-基础删除
     * @param logId 日志ID
     * @return int 通用管理日志表--删除条数
     */
    int deleteByPrimaryKey(String logId);

    /**
     * @通用管理日志表-基础插入
     * @param tblCommonMngLogWithBLOBs 通用管理日志表-数据块实体
     * @return int 通用管理日志表--插入条数
     */
    int insert(TblCommonMngLogWithBLOBs tblCommonMngLogWithBLOBs);

    /**
     * @通用管理日志表-基础插入-null不更新
     * @param tblCommonMngLogWithBLOBs 通用管理日志表-数据块实体
     * @return int 通用管理日志表--插入条数
     */
    int insertSelective(TblCommonMngLogWithBLOBs tblCommonMngLogWithBLOBs);

    /**
     * @通用管理日志表-基础插入批量
     * @param lstTblCommonMngLogWithBLOBs 通用管理日志表-数据块实体
     * @return int 通用管理日志表--插入条数
     */
    int insertBatch(List<TblCommonMngLogWithBLOBs> lstTblCommonMngLogWithBLOBs);

    /**
     * @通用管理日志表-基础更新-数据块实体-null不更新
     * @param tblCommonMngLogWithBLOBs 通用管理日志表-数据块实体
     * @return int 通用管理日志表--更新条数
     */
    int updateByPrimaryKeySelective(TblCommonMngLogWithBLOBs tblCommonMngLogWithBLOBs);

    /**
     * @通用管理日志表-基础更新-数据块实体
     * @param tblCommonMngLogWithBLOBs 通用管理日志表-数据块实体
     * @return int 通用管理日志表--更新条数
     */
    int updateByPrimaryKeyWithBLOBs(TblCommonMngLogWithBLOBs tblCommonMngLogWithBLOBs);

    /**
     * @通用管理日志表-基础更新
     * @param tblCommonMngLog 通用管理日志表-通用管理日志表
     * @return int 通用管理日志表--更新条数
     */
    int updateByPrimaryKey(TblCommonMngLog tblCommonMngLog);
}