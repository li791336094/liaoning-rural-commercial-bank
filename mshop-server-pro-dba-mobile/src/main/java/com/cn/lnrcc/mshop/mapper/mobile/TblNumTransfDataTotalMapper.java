package com.cn.lnrcc.mshop.mapper.mobile;

import java.util.List;
import java.util.Map;

import com.cn.lnrcc.mshop.bean.mobile.TblNumTransfDataTotal;

/**
 * @数据层--数字转型数据统计表--中间件
 * @author 包洪利
 * @version 1.0.0 包洪利 2023-02-24 初始版本
 */
public interface TblNumTransfDataTotalMapper {

    /**
     * @数字转型数据统计表-基础查询
     * @param totalId 统计ID
     * @return TblNumTransfDataTotal 数字转型数据统计表
     */
    TblNumTransfDataTotal selectByPrimaryKey(String totalId);

    /**
     * @数字转型数据统计表-基础删除
     * @param totalId 统计ID
     * @return int 数字转型数据统计表--删除条数
     */
    int deleteByPrimaryKey(String totalId);

    /**
     * @数字转型数据统计表-基础插入
     * @param tblNumTransfDataTotal 数字转型数据统计表-数字转型数据统计表
     * @return int 数字转型数据统计表--插入条数
     */
    int insert(TblNumTransfDataTotal tblNumTransfDataTotal);

    /**
     * @数字转型数据统计表-基础插入-null不更新
     * @param tblNumTransfDataTotal 数字转型数据统计表-数字转型数据统计表
     * @return int 数字转型数据统计表--插入条数
     */
    int insertSelective(TblNumTransfDataTotal tblNumTransfDataTotal);

    /**
     * @数字转型数据统计表-基础插入批量
     * @param lstTblNumTransfDataTotal 数字转型数据统计表-数字转型数据统计表
     * @return int 数字转型数据统计表--插入条数
     */
    int insertBatch(List<TblNumTransfDataTotal> lstTblNumTransfDataTotal);

    /**
     * @数字转型数据统计表-基础更新-null不更新
     * @param tblNumTransfDataTotal 数字转型数据统计表-数字转型数据统计表
     * @return int 数字转型数据统计表--更新条数
     */
    int updateByPrimaryKeySelective(TblNumTransfDataTotal tblNumTransfDataTotal);

    /**
     * @数字转型数据统计表-基础更新
     * @param tblNumTransfDataTotal 数字转型数据统计表-数字转型数据统计表
     * @return int 数字转型数据统计表--更新条数
     */
    int updateByPrimaryKey(TblNumTransfDataTotal tblNumTransfDataTotal);
    
    /**
     * @查询:数字转型数据统计表-统计日期查询
     * @param queryMap
     * @return
     */
    int selectCountByTotalDate(Map<String, Object> queryMap);
    
    /**
     * create 牟林
     * @数字转型数据统计表-基础查询
     * @param  
     * @return 
     */
    List<Map<String, Object>> selectNumTransfTotal(Map<String, Object> queryMap);
}