package com.cn.lnrcc.mshop.mapper.mobile;

import java.util.List;
import java.util.Map;

import com.cn.lnrcc.mshop.bean.mobile.TblMarketWechatPush;
import com.cn.lnrcc.mshop.bean.mobile.TblMarketWechatPushKey;

/**
 * @数据层--营销微信推送表--中间件
 * @author 包洪利
 * @version 1.0.0 包洪利 2022-08-30 初始版本
 */
public interface TblMarketWechatPushMapper {

    /**
     * @营销微信推送表-基础查询
     * @param tblMarketWechatPushKey 营销微信推送表--主键实体
     * @return TblMarketWechatPush 营销微信推送表
     */
    TblMarketWechatPush selectByPrimaryKey(TblMarketWechatPushKey tblMarketWechatPushKey);

    /**
     * @营销微信推送表-基础删除
     * @param tblMarketWechatPushKey 营销微信推送表--主键实体
     * @return int 营销微信推送表--删除条数
     */
    int deleteByPrimaryKey(TblMarketWechatPushKey tblMarketWechatPushKey);

    /**
     * @营销微信推送表-基础插入
     * @param tblMarketWechatPush 营销微信推送表-营销微信推送表
     * @return int 营销微信推送表--插入条数
     */
    int insert(TblMarketWechatPush tblMarketWechatPush);

    /**
     * @营销微信推送表-基础插入-null不更新
     * @param tblMarketWechatPush 营销微信推送表-营销微信推送表
     * @return int 营销微信推送表--插入条数
     */
    int insertSelective(TblMarketWechatPush tblMarketWechatPush);

    /**
     * @营销微信推送表-基础插入批量
     * @param lstTblMarketWechatPush 营销微信推送表-营销微信推送表
     * @return int 营销微信推送表--插入条数
     */
    int insertBatch(List<TblMarketWechatPush> lstTblMarketWechatPush);

    /**
     * @营销微信推送表-基础更新-null不更新
     * @param tblMarketWechatPush 营销微信推送表-营销微信推送表
     * @return int 营销微信推送表--更新条数
     */
    int updateByPrimaryKeySelective(TblMarketWechatPush tblMarketWechatPush);

    /**
     * @营销微信推送表-基础更新
     * @param tblMarketWechatPush 营销微信推送表-营销微信推送表
     * @return int 营销微信推送表--更新条数
     */
    int updateByPrimaryKey(TblMarketWechatPush tblMarketWechatPush);
    
    /**
     * @查询:营销微信推送表-客户营销信息
     * @param queryMap 分组查询参数
     * @return list
     */
    List<Map<String, Object>> selectCustMarketInfoByCustMngNo(Map<String, Object> queryMap);
    
    /**
     * @查询:营销微信推送表-分组查询
     * @param queryMap 分组查询参数
     * @return list 分组查询结果
     */
    List<Map<String, Object>> selectWechatPushTotalByGroup(Map<String, Object> queryMap);
    
    /**
     * @查询:营销微信推送表-指定条件分组查询
     * @param queryMap 分组查询参数
     * @return list 分组查询结果
     */
    List<Map<String, Object>> selectWechatPushTotalByGroupCondit(Map<String, Object> queryMap);
    
    /**
     * @查询:营销微信推送表-备份查询
     * @param queryMap 查询参数
     * @return TblMarketWechatPush 营销微信推送表
     */
    List<TblMarketWechatPush> selectBackUpByRow(Map<String, Object> queryMap);
    
    /**
     * @删除:营销微信推送表-根据日期删除 
     * @param mpParam
     * @return int 营销微信推送表--删除条数
     */
    int deleteInfoByTransDate(Map<String, Object> mpParam);
    
    /**
     * @更新:营销微信推送表-性能优化
     */
    int updatePerformOptim();
    
    /**
     * @查询:营销微信推送表-交易日期查询
     * @param queryMap
     * @return
     */
    int selectCountByTransDate(Map<String, String> queryMap);
}