package com.cn.lnrcc.mshop.mapper.mobile;

import java.util.List;
import java.util.Map;

import com.cn.lnrcc.mshop.bean.mobile.TblCommonCodeValueKey;
import com.cn.lnrcc.mshop.bean.mobile.TblCommonCodeValue;

/**
 * @数据层--通用码值表--中间件
 * @author 包洪利
 * @version 1.0.0 包洪利 2022-08-30 初始版本
 */
public interface TblCommonCodeValueMapper {

    /**
     * @通用码值表-基础查询
     * @param tblCommonCodeValueKey 通用码值表--主键实体
     * @return TblCommonCodeValue 通用码值表
     */
    TblCommonCodeValue selectByPrimaryKey(TblCommonCodeValueKey tblCommonCodeValueKey);

    /**
     * @通用码值表-基础删除
     * @param tblCommonCodeValueKey 通用码值表--主键实体
     * @return int 通用码值表--删除条数
     */
    int deleteByPrimaryKey(TblCommonCodeValueKey tblCommonCodeValueKey);

    /**
     * @通用码值表-基础插入
     * @param tblCommonCodeValue 通用码值表-通用码值表
     * @return int 通用码值表--插入条数
     */
    int insert(TblCommonCodeValue tblCommonCodeValue);

    /**
     * @通用码值表-基础插入-null不更新
     * @param tblCommonCodeValue 通用码值表-通用码值表
     * @return int 通用码值表--插入条数
     */
    int insertSelective(TblCommonCodeValue tblCommonCodeValue);

    /**
     * @通用码值表-基础插入批量
     * @param lstTblCommonCodeValue 通用码值表-通用码值表
     * @return int 通用码值表--插入条数
     */
    int insertBatch(List<TblCommonCodeValue> lstTblCommonCodeValue);

    /**
     * @通用码值表-基础更新-null不更新
     * @param tblCommonCodeValue 通用码值表-通用码值表
     * @return int 通用码值表--更新条数
     */
    int updateByPrimaryKeySelective(TblCommonCodeValue tblCommonCodeValue);

    /**
     * @通用码值表-基础更新
     * @param tblCommonCodeValue 通用码值表-通用码值表
     * @return int 通用码值表--更新条数
     */
    int updateByPrimaryKey(TblCommonCodeValue tblCommonCodeValue);
    
    /**
     * @查询:通用码值表-根据类型获取码值信息
     * @param queryMap 分组查询参数
     * @return list 分组查询结果
     */
    List<Map<String, Object>> selectCodeValueInfoByTypeDiff(Map<String, Object> queryMap);
}