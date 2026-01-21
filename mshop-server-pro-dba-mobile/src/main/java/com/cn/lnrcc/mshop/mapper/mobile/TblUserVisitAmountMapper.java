package com.cn.lnrcc.mshop.mapper.mobile;

import java.util.List;
import java.util.Map;

import com.cn.lnrcc.mshop.bean.mobile.TblUserVisitAmount;

/**
 * @数据层--用户访问量表--中间件
 * @author 包洪利
 * @version 1.0.0 包洪利 2022-08-09 初始版本
 */
public interface TblUserVisitAmountMapper {

    /**
     * @用户访问量表-基础查询
     * @param visitId 访问ID
     * @return TblUserVisitAmount 用户访问量表
     */
    TblUserVisitAmount selectByPrimaryKey(String visitId);

    /**
     * @用户访问量表-基础删除
     * @param visitId 访问ID
     * @return int 用户访问量表--删除条数
     */
    int deleteByPrimaryKey(String visitId);

    /**
     * @用户访问量表-基础插入
     * @param tblUserVisitAmount 用户访问量表-用户访问量表
     * @return int 用户访问量表--插入条数
     */
    int insert(TblUserVisitAmount tblUserVisitAmount);

    /**
     * @用户访问量表-基础插入-null不更新
     * @param tblUserVisitAmount 用户访问量表-用户访问量表
     * @return int 用户访问量表--插入条数
     */
    int insertSelective(TblUserVisitAmount tblUserVisitAmount);

    /**
     * @用户访问量表-基础插入批量
     * @param lstTblUserVisitAmount 用户访问量表-用户访问量表
     * @return int 用户访问量表--插入条数
     */
    int insertBatch(List<TblUserVisitAmount> lstTblUserVisitAmount);

    /**
     * @用户访问量表-基础更新-null不更新
     * @param tblUserVisitAmount 用户访问量表-用户访问量表
     * @return int 用户访问量表--更新条数
     */
    int updateByPrimaryKeySelective(TblUserVisitAmount tblUserVisitAmount);

    /**
     * @用户访问量表-基础更新
     * @param tblUserVisitAmount 用户访问量表-用户访问量表
     * @return int 用户访问量表--更新条数
     */
    int updateByPrimaryKey(TblUserVisitAmount tblUserVisitAmount);
    
    /**
     * @查询:用户访问量表-分组查询
     * @param queryMap 分组查询参数
     * @return list 分组查询结果
     */
    List<Map<String, Object>> selectUserVisitTotalByGroup(Map<String, Object> queryMap);
    
    /**
     * @查询:用户访问量表-指定条件分组查询
     * @param queryMap 分组查询参数
     * @return list 分组查询结果
     */
    List<Map<String, Object>> selectUserVisitTotalByGroupCondit(Map<String, Object> queryMap);
    
    /**
     * @查询:用户访问量表-最新用户信息
     * @param mpParam
     * @return
     */
	List<Map<String, Object>> selectUserInfoByVisitDate(Map<String, Object> mpParam);
	
	/**
     * @用户访问量表-备份查询
     * @param queryMap 查询参数
     * @return TblUserVisitAmount 用户访问量表
     */
    List<TblUserVisitAmount> selectBackUpByRow(Map<String, Object> queryMap);
    
    /**
     * @删除:用户访问量表-根据日期删除 
     * @param mpParam
     * @return int 用户访问量表--删除条数
     */
    int deleteInfoByVisitDate(Map<String, Object> mpParam);
    
    /**
     * @更新:用户访问量表-性能优化
     */
    int updatePerformOptim();
    
    /**
     * @查询:用户访问量表-访问日期查询
     * @param queryMap
     * @return
     */
    int selectCountByVisitDate(Map<String, String> queryMap);

    /**
     * @用户访问量表-基础插入批量备份恢复
     * @param lstTblUserVisitAmount 用户访问量表-用户访问量表
     * @return int 用户访问量表--插入条数
     */
    int insertBatchBak(List<TblUserVisitAmount> lstTblUserVisitAmount);
}