package com.cn.lnrcc.mshop.mapper.mobile;

import java.util.List;
import java.util.Map;

import com.cn.lnrcc.mshop.bean.mobile.TblUserVisitAmountTotal;

/**
 * @数据层--用户访问量统计表--中间件
 * @author 包洪利
 * @version 1.0.0 包洪利 2022-08-15 初始版本
 */
public interface TblUserVisitAmountTotalMapper {

    /**
     * @用户访问量统计表-基础查询
     * @param totalId 统计ID
     * @return TblUserVisitAmountTotal 用户访问量统计表
     */
    TblUserVisitAmountTotal selectByPrimaryKey(String totalId);

    /**
     * @用户访问量统计表-基础删除
     * @param totalId 统计ID
     * @return int 用户访问量统计表--删除条数
     */
    int deleteByPrimaryKey(String totalId);

    /**
     * @用户访问量统计表-基础插入
     * @param tblUserVisitAmountTotal 用户访问量统计表-用户访问量统计表
     * @return int 用户访问量统计表--插入条数
     */
    int insert(TblUserVisitAmountTotal tblUserVisitAmountTotal);

    /**
     * @用户访问量统计表-基础插入-null不更新
     * @param tblUserVisitAmountTotal 用户访问量统计表-用户访问量统计表
     * @return int 用户访问量统计表--插入条数
     */
    int insertSelective(TblUserVisitAmountTotal tblUserVisitAmountTotal);

    /**
     * @用户访问量统计表-基础插入批量
     * @param lstTblUserVisitAmountTotal 用户访问量统计表-用户访问量统计表
     * @return int 用户访问量统计表--插入条数
     */
    int insertBatch(List<TblUserVisitAmountTotal> lstTblUserVisitAmountTotal);

    /**
     * @用户访问量统计表-基础更新-null不更新
     * @param tblUserVisitAmountTotal 用户访问量统计表-用户访问量统计表
     * @return int 用户访问量统计表--更新条数
     */
    int updateByPrimaryKeySelective(TblUserVisitAmountTotal tblUserVisitAmountTotal);

    /**
     * @用户访问量统计表-基础更新
     * @param tblUserVisitAmountTotal 用户访问量统计表-用户访问量统计表
     * @return int 用户访问量统计表--更新条数
     */
    int updateByPrimaryKey(TblUserVisitAmountTotal tblUserVisitAmountTotal);
    
    /**
     * @查询:用户访问量统计表-分组查询
     * @param queryMap 分组查询参数
     * @return list 分组查询结果
     */
    List<Map<String, Object>> selectUserVisitTotalByGroup(Map<String, Object> queryMap);
    
    /**
     * @查询:用户访问量统计表-指定条件分组查询
     * @param queryMap 分组查询参数
     * @return list 分组查询结果
     */
    List<Map<String, Object>> selectUserVisitTotalByGroupCondit(Map<String, Object> queryMap);
    
    /**
     * @用户访问量统计表-根据统计日期查询
     * @param queryMap
     * @return
     */
    int selectCountByTotalDate(Map<String, String> queryMap);
}