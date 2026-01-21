package com.cn.lnrcc.mshop.mapper.mobile;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

import com.cn.lnrcc.mshop.bean.mobile.ImFollow;

/**
 * @数据层--客户关注客户经理表--中间件
 * @author 包洪利
 * @version 1.0.0 包洪利 2022-09-19 初始版本
 */
public interface ImFollowMapper {

    /**
     * @客户关注客户经理表-基础查询
     * @param followId 待办事项编号
     * @return ImFollow 客户关注客户经理表
     */
    ImFollow selectByPrimaryKey(BigDecimal followId);

    /**
     * @客户关注客户经理表-基础删除
     * @param followId 待办事项编号
     * @return int 客户关注客户经理表--删除条数
     */
    int deleteByPrimaryKey(BigDecimal followId);

    /**
     * @客户关注客户经理表-基础插入
     * @param imFollow 客户关注客户经理表-客户关注客户经理表
     * @return int 客户关注客户经理表--插入条数
     */
    int insert(ImFollow imFollow);

    /**
     * @客户关注客户经理表-基础插入-null不更新
     * @param imFollow 客户关注客户经理表-客户关注客户经理表
     * @return int 客户关注客户经理表--插入条数
     */
    int insertSelective(ImFollow imFollow);

    /**
     * @客户关注客户经理表-基础插入批量
     * @param lstImFollow 客户关注客户经理表-客户关注客户经理表
     * @return int 客户关注客户经理表--插入条数
     */
    int insertBatch(List<ImFollow> lstImFollow);

    /**
     * @客户关注客户经理表-基础更新-null不更新
     * @param imFollow 客户关注客户经理表-客户关注客户经理表
     * @return int 客户关注客户经理表--更新条数
     */
    int updateByPrimaryKeySelective(ImFollow imFollow);

    /**
     * @客户关注客户经理表-基础更新
     * @param imFollow 客户关注客户经理表-客户关注客户经理表
     * @return int 客户关注客户经理表--更新条数
     */
    int updateByPrimaryKey(ImFollow imFollow);
    
    /**
     * create 牟林
     * @客户关注客户经理表-基础查询
     * @param  managerId 客户经理编号 
     * @return long 用户总数统计
     */
    long selectUserTotalInfoByManagerId(Map<String, Object> queryMap);
    
    /**
     * create 牟林
     * @网点表-基础查询
     * @param  branchId 网点机构号 
     * @return long 用户总数统计
     */
    List<Map<String, Object>> selectUserTotalInfoByBranchId(Map<String, Object> queryMap);
    
    /**
     * create 牟林
     * @机构表-基础查询
     * @param  brhParentId 法人机构号 
     * @return 用户数量统计
     */
    List<Map<String, Object>> selectUserTotalInfoByBrhParentId(Map<String, Object> queryMap);   
}