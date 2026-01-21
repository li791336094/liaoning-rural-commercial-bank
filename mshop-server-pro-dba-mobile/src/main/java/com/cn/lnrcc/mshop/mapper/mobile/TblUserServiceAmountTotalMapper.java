package com.cn.lnrcc.mshop.mapper.mobile;

import java.util.List;
import java.util.Map;

import com.cn.lnrcc.mshop.bean.mobile.TblUserServiceAmountTotal;

/**
 * @数据层--用户业务量统计表--中间件
 * @author 包洪利
 * @version 1.0.0 包洪利 2022-08-15 初始版本
 */
public interface TblUserServiceAmountTotalMapper {

    /**
     * @用户业务量统计表-基础查询
     * @param totalId 统计ID
     * @return TblUserServiceAmountTotal 用户业务量统计表
     */
    TblUserServiceAmountTotal selectByPrimaryKey(String totalId);

    /**
     * @用户业务量统计表-基础删除
     * @param totalId 统计ID
     * @return int 用户业务量统计表--删除条数
     */
    int deleteByPrimaryKey(String totalId);

    /**
     * @用户业务量统计表-基础插入
     * @param tblUserServiceAmountTotal 用户业务量统计表-用户业务量统计表
     * @return int 用户业务量统计表--插入条数
     */
    int insert(TblUserServiceAmountTotal tblUserServiceAmountTotal);

    /**
     * @用户业务量统计表-基础插入-null不更新
     * @param tblUserServiceAmountTotal 用户业务量统计表-用户业务量统计表
     * @return int 用户业务量统计表--插入条数
     */
    int insertSelective(TblUserServiceAmountTotal tblUserServiceAmountTotal);

    /**
     * @用户业务量统计表-基础插入批量
     * @param lstTblUserServiceAmountTotal 用户业务量统计表-用户业务量统计表
     * @return int 用户业务量统计表--插入条数
     */
    int insertBatch(List<TblUserServiceAmountTotal> lstTblUserServiceAmountTotal);

    /**
     * @用户业务量统计表-基础更新-null不更新
     * @param tblUserServiceAmountTotal 用户业务量统计表-用户业务量统计表
     * @return int 用户业务量统计表--更新条数
     */
    int updateByPrimaryKeySelective(TblUserServiceAmountTotal tblUserServiceAmountTotal);

    /**
     * @用户业务量统计表-基础更新
     * @param tblUserServiceAmountTotal 用户业务量统计表-用户业务量统计表
     * @return int 用户业务量统计表--更新条数
     */
    int updateByPrimaryKey(TblUserServiceAmountTotal tblUserServiceAmountTotal);
    
    /**
     * @查询:用户业务量统计表-分组查询
     * @param queryMap 分组查询参数
     * @return list 分组查询结果
     */
    List<Map<String, Object>> selectUserServiceTotalByGroup(Map<String, Object> queryMap);
    
    /**
     * @查询:用户业务量统计表-指定条件分组查询
     * @param queryMap 分组查询参数
     * @return list 分组查询结果
     */
    List<Map<String, Object>> selectUserServiceTotalByGroupCondit(Map<String, Object> queryMap);
    
    /**
     * @用户业务量统计表-根据统计日期查询
     * @param queryMap
     * @return
     */
    int selectCountByTotalDate(Map<String, String> queryMap);
    
    /**
     * @查询:业务统计
     * @author 牟林
     * @param queryMap 分组查询参数
     * @return list 分组查询结果
     */
    List<Map<String, Object>> selectUserServiceTotal(Map<String, Object> queryMap);
    
	/** 
     * @查询:用户业务量统计表-查询客户经理业务量列表
     * @param queryMap 查询参数 
     * @return 活跃客户数据 
     */
    List<Map<String, Object>> selectCustMngServiceAmountList(Map<String, Object> queryMap);
    
}