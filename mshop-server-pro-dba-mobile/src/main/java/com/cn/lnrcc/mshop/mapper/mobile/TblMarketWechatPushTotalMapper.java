package com.cn.lnrcc.mshop.mapper.mobile;

import java.util.List;
import java.util.Map;

import com.cn.lnrcc.mshop.bean.mobile.TblMarketWechatPushTotal;

/**
 * @数据层--营销微信推送统计表--中间件
 * @author 包洪利
 * @version 1.0.0 包洪利 2022-08-30 初始版本
 */
public interface TblMarketWechatPushTotalMapper {

    /**
     * @营销微信推送统计表-基础查询
     * @param totalId 统计ID
     * @return TblMarketWechatPushTotal 营销微信推送统计表
     */
    TblMarketWechatPushTotal selectByPrimaryKey(String totalId);

    /**
     * @营销微信推送统计表-基础删除
     * @param totalId 统计ID
     * @return int 营销微信推送统计表--删除条数
     */
    int deleteByPrimaryKey(String totalId);

    /**
     * @营销微信推送统计表-基础插入
     * @param tblMarketWechatPushTotal 营销微信推送统计表-营销微信推送统计表
     * @return int 营销微信推送统计表--插入条数
     */
    int insert(TblMarketWechatPushTotal tblMarketWechatPushTotal);

    /**
     * @营销微信推送统计表-基础插入-null不更新
     * @param tblMarketWechatPushTotal 营销微信推送统计表-营销微信推送统计表
     * @return int 营销微信推送统计表--插入条数
     */
    int insertSelective(TblMarketWechatPushTotal tblMarketWechatPushTotal);

    /**
     * @营销微信推送统计表-基础插入批量
     * @param lstTblMarketWechatPushTotal 营销微信推送统计表-营销微信推送统计表
     * @return int 营销微信推送统计表--插入条数
     */
    int insertBatch(List<TblMarketWechatPushTotal> lstTblMarketWechatPushTotal);

    /**
     * @营销微信推送统计表-基础更新-null不更新
     * @param tblMarketWechatPushTotal 营销微信推送统计表-营销微信推送统计表
     * @return int 营销微信推送统计表--更新条数
     */
    int updateByPrimaryKeySelective(TblMarketWechatPushTotal tblMarketWechatPushTotal);

    /**
     * @营销微信推送统计表-基础更新
     * @param tblMarketWechatPushTotal 营销微信推送统计表-营销微信推送统计表
     * @return int 营销微信推送统计表--更新条数
     */
    int updateByPrimaryKey(TblMarketWechatPushTotal tblMarketWechatPushTotal);
    
    /**
     * @查询:营销微信推送统计表-指定条件分组查询
     * @param queryMap 分组查询参数
     * @return list 分组查询结果
     */
    List<Map<String, Object>> selectWechatPushTotalByGroupCondit(Map<String, Object> queryMap);
    
    /**
     * @营销微信推送统计表-根据统计日期查询
     * @param queryMap
     * @return
     */
    int selectCountByTotalDate(Map<String, String> queryMap);
}