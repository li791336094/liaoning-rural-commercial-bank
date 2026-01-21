package com.cn.lnrcc.mshop.mapper.mobile;

import java.util.List;
import java.util.Map;

import com.cn.lnrcc.mshop.bean.mobile.TblUserServiceAmount;

/**
 * @数据层--用户业务量表--中间件
 * @author 包洪利
 * @version 1.0.0 包洪利 2022-08-09 初始版本
 */
public interface TblUserServiceAmountMapper {

    /**
     * @用户业务量表-基础查询
     * @param visitId 访问ID
     * @return TblUserServiceAmount 用户业务量表
     */
    TblUserServiceAmount selectByPrimaryKey(String visitId);

    /**
     * @用户业务量表-基础删除
     * @param visitId 访问ID
     * @return int 用户业务量表--删除条数
     */
    int deleteByPrimaryKey(String visitId);

    /**
     * @用户业务量表-基础插入
     * @param tblUserServiceAmount 用户业务量表-用户业务量表
     * @return int 用户业务量表--插入条数
     */
    int insert(TblUserServiceAmount tblUserServiceAmount);

    /**
     * @用户业务量表-基础插入-null不更新
     * @param tblUserServiceAmount 用户业务量表-用户业务量表
     * @return int 用户业务量表--插入条数
     */
    int insertSelective(TblUserServiceAmount tblUserServiceAmount);

    /**
     * @用户业务量表-基础插入批量
     * @param lstTblUserServiceAmount 用户业务量表-用户业务量表
     * @return int 用户业务量表--插入条数
     */
    int insertBatch(List<TblUserServiceAmount> lstTblUserServiceAmount);

    /**
     * @用户业务量表-基础更新-null不更新
     * @param tblUserServiceAmount 用户业务量表-用户业务量表
     * @return int 用户业务量表--更新条数
     */
    int updateByPrimaryKeySelective(TblUserServiceAmount tblUserServiceAmount);

    /**
     * @用户业务量表-基础更新
     * @param tblUserServiceAmount 用户业务量表-用户业务量表
     * @return int 用户业务量表--更新条数
     */
    int updateByPrimaryKey(TblUserServiceAmount tblUserServiceAmount);
    
    /**
     * @查询:用户业务量表-分组统计查询
     * @param queryMap 分组查询参数
     * @return list 分组查询结果
     */
    List<Map<String, Object>> selectUserServiceTotalByGroup(Map<String, Object> queryMap);
    
    /**
     * @查询:用户业务量表-指定条件分组查询
     * @param queryMap 分组查询参数
     * @return list 分组查询结果
     */
    List<Map<String, Object>> selectUserServiceTotalByGroupCondit(Map<String, Object> queryMap);
    
    /**
     * @查询:统计业务量 
     * @author 牟林
     * @param queryMap 分组查询参数
     * @return list 分组查询结果
     */
    List<Map<String, Object>> selectUserServiceTotal(Map<String, Object> queryMap);
    
	/**
	 * @author jiang66
	 * @version 1.0.0 2022-11-02
     * @用户业务量表-备份查询
     * @param queryMap 查询参数
     * @return TblUserServiceAmount 用户业务量表
     */
    List<TblUserServiceAmount> selectBackUpByRow(Map<String, Object> queryMap);
    
    /**
     * @删除:用户业务量表-根据日期删除 
     * @param mpParam
     * @return int 用户访问量表--删除条数
     */
    int deleteInfoByVisitDate(Map<String, Object> mpParam);
    
    /**
     * @更新:用户业务量表-性能优化
     */
    int updatePerformOptim();
    
    /**
     * @查询:用户业务量表-访问日期查询
     * @param queryMap
     * @return
     */
    int selectCountByVisitDate(Map<String, String> queryMap);
    
	/** 
     * @查询:用户业务量表-查询符合条件的活跃客户数据 
     * @param queryMap 查询参数 
     * @return 活跃客户数据 
     */
    List<Map<String, Object>> selectActiveCustDataByDynamicCondit(Map<String, Object> queryMap);
    
	/** 
     * @查询:用户业务量表-查询符合条件的活跃客户数据详情
     * @param queryMap 查询参数 
     * @return 活跃客户数据 
     */
    List<Map<String, Object>> selectActiveCustDataDetailsByDynamicCondit(Map<String, Object> queryMap);

    /**
     * @用户业务量表-基础插入批量备份恢复
     * @param lstTblUserServiceAmount 用户业务量表-用户业务量表
     * @return int 用户业务量表--插入条数
     */
    int insertBatchBak(List<TblUserServiceAmount> lstTblUserServiceAmount);

    /**
     * @用户业务量表-根据微信用户和业务类型查询最近一条埋点信息
     * @param mpParam 查询参数 
     * @return TblUserServiceAmount 用户业务量表
     */
    TblUserServiceAmount selectLateOneItemBuryptInfo(Map<String, Object> mpParam);
}