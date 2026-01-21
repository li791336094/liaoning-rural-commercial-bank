package com.cn.lnrcc.mshop.mapper.mobile;

import java.util.List;
import java.util.Map;

import com.cn.lnrcc.mshop.bean.mobile.TblWechatUserTotal;

/**
 * @数据层--微信用户统计表--中间件
 * @author 包洪利
 * @version 1.0.0 包洪利 2022-08-15 初始版本
 */
public interface TblWechatUserTotalMapper {

    /**
     * @微信用户统计表-基础查询
     * @param totalId 统计ID
     * @return TblWechatUserTotal 微信用户统计表
     */
    TblWechatUserTotal selectByPrimaryKey(String totalId);

    /**
     * @微信用户统计表-基础删除
     * @param totalId 统计ID
     * @return int 微信用户统计表--删除条数
     */
    int deleteByPrimaryKey(String totalId);

    /**
     * @微信用户统计表-基础插入
     * @param tblWechatUserTotal 微信用户统计表-微信用户统计表
     * @return int 微信用户统计表--插入条数
     */
    int insert(TblWechatUserTotal tblWechatUserTotal);

    /**
     * @微信用户统计表-基础插入-null不更新
     * @param tblWechatUserTotal 微信用户统计表-微信用户统计表
     * @return int 微信用户统计表--插入条数
     */
    int insertSelective(TblWechatUserTotal tblWechatUserTotal);

    /**
     * @微信用户统计表-基础插入批量
     * @param lstTblWechatUserTotal 微信用户统计表-微信用户统计表
     * @return int 微信用户统计表--插入条数
     */
    int insertBatch(List<TblWechatUserTotal> lstTblWechatUserTotal);

    /**
     * @微信用户统计表-基础更新-null不更新
     * @param tblWechatUserTotal 微信用户统计表-微信用户统计表
     * @return int 微信用户统计表--更新条数
     */
    int updateByPrimaryKeySelective(TblWechatUserTotal tblWechatUserTotal);

    /**
     * @微信用户统计表-基础更新
     * @param tblWechatUserTotal 微信用户统计表-微信用户统计表
     * @return int 微信用户统计表--更新条数
     */
    int updateByPrimaryKey(TblWechatUserTotal tblWechatUserTotal);
    
    /**
     * @查询:微信用户统计表-分组查询
     * @param queryMap 分组查询参数
     * @return list 分组查询结果
     */
    List<Map<String, Object>> selectWechatUserTotalByGroup(Map<String, Object> queryMap);
    
    /**
     * @查询:微信用户统计表-指定条件分组查询
     * @param queryMap 分组查询参数
     * @return list 分组查询结果
     */
    List<Map<String, Object>> selectWechatUserTotalByGroupCondit(Map<String, Object> queryMap);

    /**
     * @微信用户统计表-根据统计日期查询
     * @param queryMap
     * @return
     */
    int selectCountByTotalDate(Map<String, String> queryMap);
}