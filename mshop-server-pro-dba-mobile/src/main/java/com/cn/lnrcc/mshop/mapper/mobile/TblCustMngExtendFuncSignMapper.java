package com.cn.lnrcc.mshop.mapper.mobile;

import java.util.List;
import com.cn.lnrcc.mshop.bean.mobile.TblCustMngExtendFuncSignKey;
import com.cn.lnrcc.mshop.bean.mobile.TblCustMngExtendFuncSign;

/**
 * @数据层--客户经理扩展功能签约表--中间件
 * @author 包洪利
 * @version 1.0.0 包洪利 2023-02-24 初始版本
 */
public interface TblCustMngExtendFuncSignMapper {

    /**
     * @客户经理扩展功能签约表-基础查询
     * @param tblCustMngExtendFuncSignKey 客户经理扩展功能签约表--主键实体
     * @return TblCustMngExtendFuncSign 客户经理扩展功能签约表
     */
    TblCustMngExtendFuncSign selectByPrimaryKey(TblCustMngExtendFuncSignKey tblCustMngExtendFuncSignKey);

    /**
     * @客户经理扩展功能签约表-基础删除
     * @param tblCustMngExtendFuncSignKey 客户经理扩展功能签约表--主键实体
     * @return int 客户经理扩展功能签约表--删除条数
     */
    int deleteByPrimaryKey(TblCustMngExtendFuncSignKey tblCustMngExtendFuncSignKey);

    /**
     * @客户经理扩展功能签约表-基础插入
     * @param tblCustMngExtendFuncSign 客户经理扩展功能签约表-客户经理扩展功能签约表
     * @return int 客户经理扩展功能签约表--插入条数
     */
    int insert(TblCustMngExtendFuncSign tblCustMngExtendFuncSign);

    /**
     * @客户经理扩展功能签约表-基础插入-null不更新
     * @param tblCustMngExtendFuncSign 客户经理扩展功能签约表-客户经理扩展功能签约表
     * @return int 客户经理扩展功能签约表--插入条数
     */
    int insertSelective(TblCustMngExtendFuncSign tblCustMngExtendFuncSign);

    /**
     * @客户经理扩展功能签约表-基础插入批量
     * @param lstTblCustMngExtendFuncSign 客户经理扩展功能签约表-客户经理扩展功能签约表
     * @return int 客户经理扩展功能签约表--插入条数
     */
    int insertBatch(List<TblCustMngExtendFuncSign> lstTblCustMngExtendFuncSign);

    /**
     * @客户经理扩展功能签约表-基础更新-null不更新
     * @param tblCustMngExtendFuncSign 客户经理扩展功能签约表-客户经理扩展功能签约表
     * @return int 客户经理扩展功能签约表--更新条数
     */
    int updateByPrimaryKeySelective(TblCustMngExtendFuncSign tblCustMngExtendFuncSign);

    /**
     * @客户经理扩展功能签约表-基础更新
     * @param tblCustMngExtendFuncSign 客户经理扩展功能签约表-客户经理扩展功能签约表
     * @return int 客户经理扩展功能签约表--更新条数
     */
    int updateByPrimaryKey(TblCustMngExtendFuncSign tblCustMngExtendFuncSign);
}