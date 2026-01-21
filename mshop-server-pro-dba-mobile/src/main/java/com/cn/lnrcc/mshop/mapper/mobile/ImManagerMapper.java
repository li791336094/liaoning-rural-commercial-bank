package com.cn.lnrcc.mshop.mapper.mobile;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

import com.cn.lnrcc.mshop.bean.mobile.ImManager;

/**
 * @数据层--客户经理表--中间件
 * @author 包洪利
 * @version 1.0.0 包洪利 2022-07-29 初始版本
 */
public interface ImManagerMapper {

    /**
     * @客户经理表-基础查询
     * @param managerId 客户经理编号
     * @return ImManager 客户经理表
     */
    ImManager selectByPrimaryKey(BigDecimal managerId);

    /**
     * @客户经理表-基础删除
     * @param managerId 客户经理编号
     * @return int 客户经理表--删除条数
     */
    int deleteByPrimaryKey(BigDecimal managerId);

    /**
     * @客户经理表-基础插入
     * @param imManager 客户经理表-客户经理表
     * @return int 客户经理表--插入条数
     */
    int insert(ImManager imManager);

    /**
     * @客户经理表-基础插入-null不更新
     * @param imManager 客户经理表-客户经理表
     * @return int 客户经理表--插入条数
     */
    int insertSelective(ImManager imManager);

    /**
     * @客户经理表-基础插入批量
     * @param lstImManager 客户经理表-客户经理表
     * @return int 客户经理表--插入条数
     */
    int insertBatch(List<ImManager> lstImManager);

    /**
     * @客户经理表-基础更新-null不更新
     * @param imManager 客户经理表-客户经理表
     * @return int 客户经理表--更新条数
     */
    int updateByPrimaryKeySelective(ImManager imManager);

    /**
     * @客户经理表-基础更新
     * @param imManager 客户经理表-客户经理表
     * @return int 客户经理表--更新条数
     */
    int updateByPrimaryKey(ImManager imManager);
    
	/**
	 * @author 牟林
	 * @ 通过客户经理柜员号获取客户经理ID
	 * @param tellerNo 柜员号
	 * @return custMngInfo
	 * @throws Exception
	 */
    List<Map<String, Object>> selectCustMngInfoByTellerNo(String tellerNo);
    
	/**
	 * @查询:通过客户经理人力资源编号获取客户经理ID
	 * @param tellerNo 柜员号
	 * @return custMngInfo
	 * @throws Exception
	 */
    List<Map<String, Object>> selectCustMngInfoByHrNum(String tellerNo);
}