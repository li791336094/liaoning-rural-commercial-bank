package com.cn.lnrcc.mshop.dba.mobile.base;

import com.cn.lnrcc.mshop.bean.mobile.TblMarketClueMng;
import com.cn.lnrcc.mshop.bean.mobile.TblMarketClueMngWithBLOBs;
import com.cn.lnrcc.mshop.bean.mobile.TblMarketClueRule;
import com.cn.lnrcc.mshop.bean.mobile.TblMarketClueRuleKey;
import com.cn.lnrcc.mshop.bean.mobile.TblMarketClueRuleWithBLOBs;
import com.cn.lnrcc.mshop.bean.mobile.TblMarketClueTotal;
import com.cn.lnrcc.mshop.bean.mobile.TblMarketWechatPush;
import com.cn.lnrcc.mshop.bean.mobile.TblMarketWechatPushKey;
import com.cn.lnrcc.mshop.bean.mobile.TblMarketWechatPushTotal;
import java.util.List;

/**
 * @金信微金融数据层手机端营销管理事务基础接口
 * @author 包洪利
 */
public interface MshopDbaMobileMarketMngTransBaseInterface {

    /**
     * @营销微信推送表-基础删除
     * @param tblMarketWechatPushKey 营销微信推送表--主键实体
     * @return int 营销微信推送表--删除条数
     * @throws Exception
     */
    public int deleteByPrimaryKeyTblMarketWechatPushMapper(TblMarketWechatPushKey tblMarketWechatPushKey) throws Exception;

    /**
     * @营销微信推送表-基础插入
     * @param tblMarketWechatPush 营销微信推送表-营销微信推送表
     * @return int 营销微信推送表--插入条数
     * @throws Exception
     */
    public int insertTblMarketWechatPushMapper(TblMarketWechatPush tblMarketWechatPush) throws Exception;

    /**
     * @营销微信推送表-基础插入-null不更新
     * @param tblMarketWechatPush 营销微信推送表-营销微信推送表
     * @return int 营销微信推送表--插入条数
     * @throws Exception
     */
    public int insertSelectiveTblMarketWechatPushMapper(TblMarketWechatPush tblMarketWechatPush) throws Exception;

    /**
     * @营销微信推送表-基础插入批量
     * @param lstTblMarketWechatPush 营销微信推送表-营销微信推送表
     * @return int 营销微信推送表--插入条数
     * @throws Exception
     */
    public int insertBatchTblMarketWechatPushMapper(List<TblMarketWechatPush> lstTblMarketWechatPush) throws Exception;

    /**
     * @营销微信推送表-基础更新-null不更新
     * @param tblMarketWechatPush 营销微信推送表-营销微信推送表
     * @return int 营销微信推送表--更新条数
     * @throws Exception
     */
    public int updateByPrimaryKeySelectiveTblMarketWechatPushMapper(TblMarketWechatPush tblMarketWechatPush) throws Exception;

    /**
     * @营销微信推送表-基础更新
     * @param tblMarketWechatPush 营销微信推送表-营销微信推送表
     * @return int 营销微信推送表--更新条数
     * @throws Exception
     */
    public int updateByPrimaryKeyTblMarketWechatPushMapper(TblMarketWechatPush tblMarketWechatPush) throws Exception;

    /**
     * @营销微信推送统计表-基础删除
     * @param totalId 统计ID
     * @return int 营销微信推送统计表--删除条数
     * @throws Exception
     */
    public int deleteByPrimaryKeyTblMarketWechatPushTotalMapper(String totalId) throws Exception;

    /**
     * @营销微信推送统计表-基础插入
     * @param tblMarketWechatPushTotal 营销微信推送统计表-营销微信推送统计表
     * @return int 营销微信推送统计表--插入条数
     * @throws Exception
     */
    public int insertTblMarketWechatPushTotalMapper(TblMarketWechatPushTotal tblMarketWechatPushTotal) throws Exception;

    /**
     * @营销微信推送统计表-基础插入-null不更新
     * @param tblMarketWechatPushTotal 营销微信推送统计表-营销微信推送统计表
     * @return int 营销微信推送统计表--插入条数
     * @throws Exception
     */
    public int insertSelectiveTblMarketWechatPushTotalMapper(TblMarketWechatPushTotal tblMarketWechatPushTotal) throws Exception;

    /**
     * @营销微信推送统计表-基础插入批量
     * @param lstTblMarketWechatPushTotal 营销微信推送统计表-营销微信推送统计表
     * @return int 营销微信推送统计表--插入条数
     * @throws Exception
     */
    public int insertBatchTblMarketWechatPushTotalMapper(List<TblMarketWechatPushTotal> lstTblMarketWechatPushTotal) throws Exception;

    /**
     * @营销微信推送统计表-基础更新-null不更新
     * @param tblMarketWechatPushTotal 营销微信推送统计表-营销微信推送统计表
     * @return int 营销微信推送统计表--更新条数
     * @throws Exception
     */
    public int updateByPrimaryKeySelectiveTblMarketWechatPushTotalMapper(TblMarketWechatPushTotal tblMarketWechatPushTotal) throws Exception;

    /**
     * @营销微信推送统计表-基础更新
     * @param tblMarketWechatPushTotal 营销微信推送统计表-营销微信推送统计表
     * @return int 营销微信推送统计表--更新条数
     * @throws Exception
     */
    public int updateByPrimaryKeyTblMarketWechatPushTotalMapper(TblMarketWechatPushTotal tblMarketWechatPushTotal) throws Exception;

    /**
     * @营销线索统计表-基础删除
     * @param totalId 统计ID
     * @return int 营销线索统计表--删除条数
     * @throws Exception
     */
    public int deleteByPrimaryKeyTblMarketClueTotalMapper(String totalId) throws Exception;

    /**
     * @营销线索统计表-基础插入
     * @param tblMarketClueTotal 营销线索统计表-营销线索统计表
     * @return int 营销线索统计表--插入条数
     * @throws Exception
     */
    public int insertTblMarketClueTotalMapper(TblMarketClueTotal tblMarketClueTotal) throws Exception;

    /**
     * @营销线索统计表-基础插入-null不更新
     * @param tblMarketClueTotal 营销线索统计表-营销线索统计表
     * @return int 营销线索统计表--插入条数
     * @throws Exception
     */
    public int insertSelectiveTblMarketClueTotalMapper(TblMarketClueTotal tblMarketClueTotal) throws Exception;

    /**
     * @营销线索统计表-基础插入批量
     * @param lstTblMarketClueTotal 营销线索统计表-营销线索统计表
     * @return int 营销线索统计表--插入条数
     * @throws Exception
     */
    public int insertBatchTblMarketClueTotalMapper(List<TblMarketClueTotal> lstTblMarketClueTotal) throws Exception;

    /**
     * @营销线索统计表-基础更新-null不更新
     * @param tblMarketClueTotal 营销线索统计表-营销线索统计表
     * @return int 营销线索统计表--更新条数
     * @throws Exception
     */
    public int updateByPrimaryKeySelectiveTblMarketClueTotalMapper(TblMarketClueTotal tblMarketClueTotal) throws Exception;

    /**
     * @营销线索统计表-基础更新
     * @param tblMarketClueTotal 营销线索统计表-营销线索统计表
     * @return int 营销线索统计表--更新条数
     * @throws Exception
     */
    public int updateByPrimaryKeyTblMarketClueTotalMapper(TblMarketClueTotal tblMarketClueTotal) throws Exception;

    /**
     * @营销线索规则表-基础删除
     * @param tblMarketClueRuleKey 营销线索规则表--主键实体
     * @return int 营销线索规则表--删除条数
     * @throws Exception
     */
    public int deleteByPrimaryKeyTblMarketClueRuleMapper(TblMarketClueRuleKey tblMarketClueRuleKey) throws Exception;

    /**
     * @营销线索规则表-基础插入
     * @param tblMarketClueRuleWithBLOBs 营销线索规则表-数据块实体
     * @return int 营销线索规则表--插入条数
     * @throws Exception
     */
    public int insertTblMarketClueRuleMapper(TblMarketClueRuleWithBLOBs tblMarketClueRuleWithBLOBs) throws Exception;

    /**
     * @营销线索规则表-基础插入-null不更新
     * @param tblMarketClueRuleWithBLOBs 营销线索规则表-数据块实体
     * @return int 营销线索规则表--插入条数
     * @throws Exception
     */
    public int insertSelectiveTblMarketClueRuleMapper(TblMarketClueRuleWithBLOBs tblMarketClueRuleWithBLOBs) throws Exception;

    /**
     * @营销线索规则表-基础插入批量
     * @param lstTblMarketClueRuleWithBLOBs 营销线索规则表-数据块实体
     * @return int 营销线索规则表--插入条数
     * @throws Exception
     */
    public int insertBatchTblMarketClueRuleMapper(List<TblMarketClueRuleWithBLOBs> lstTblMarketClueRuleWithBLOBs) throws Exception;

    /**
     * @营销线索规则表-基础更新-数据块实体-null不更新
     * @param tblMarketClueRuleWithBLOBs 营销线索规则表-数据块实体
     * @return int 营销线索规则表--更新条数
     * @throws Exception
     */
    public int updateByPrimaryKeySelectiveTblMarketClueRuleMapper(TblMarketClueRuleWithBLOBs tblMarketClueRuleWithBLOBs) throws Exception;

    /**
     * @营销线索规则表-基础更新-数据块实体
     * @param tblMarketClueRuleWithBLOBs 营销线索规则表-数据块实体
     * @return int 营销线索规则表--更新条数
     * @throws Exception
     */
    public int updateByPrimaryKeyWithBLOBsTblMarketClueRuleMapper(TblMarketClueRuleWithBLOBs tblMarketClueRuleWithBLOBs) throws Exception;

    /**
     * @营销线索规则表-基础更新
     * @param tblMarketClueRule 营销线索规则表-营销线索规则表
     * @return int 营销线索规则表--更新条数
     * @throws Exception
     */
    public int updateByPrimaryKeyTblMarketClueRuleMapper(TblMarketClueRule tblMarketClueRule) throws Exception;

    /**
     * @营销线索管理表-基础删除
     * @param clueId 线索ID
     * @return int 营销线索管理表--删除条数
     * @throws Exception
     */
    public int deleteByPrimaryKeyTblMarketClueMngMapper(String clueId) throws Exception;

    /**
     * @营销线索管理表-基础插入
     * @param tblMarketClueMngWithBLOBs 营销线索管理表-数据块实体
     * @return int 营销线索管理表--插入条数
     * @throws Exception
     */
    public int insertTblMarketClueMngMapper(TblMarketClueMngWithBLOBs tblMarketClueMngWithBLOBs) throws Exception;

    /**
     * @营销线索管理表-基础插入-null不更新
     * @param tblMarketClueMngWithBLOBs 营销线索管理表-数据块实体
     * @return int 营销线索管理表--插入条数
     * @throws Exception
     */
    public int insertSelectiveTblMarketClueMngMapper(TblMarketClueMngWithBLOBs tblMarketClueMngWithBLOBs) throws Exception;

    /**
     * @营销线索管理表-基础插入批量
     * @param lstTblMarketClueMngWithBLOBs 营销线索管理表-数据块实体
     * @return int 营销线索管理表--插入条数
     * @throws Exception
     */
    public int insertBatchTblMarketClueMngMapper(List<TblMarketClueMngWithBLOBs> lstTblMarketClueMngWithBLOBs) throws Exception;

    /**
     * @营销线索管理表-基础更新-数据块实体-null不更新
     * @param tblMarketClueMngWithBLOBs 营销线索管理表-数据块实体
     * @return int 营销线索管理表--更新条数
     * @throws Exception
     */
    public int updateByPrimaryKeySelectiveTblMarketClueMngMapper(TblMarketClueMngWithBLOBs tblMarketClueMngWithBLOBs) throws Exception;

    /**
     * @营销线索管理表-基础更新-数据块实体
     * @param tblMarketClueMngWithBLOBs 营销线索管理表-数据块实体
     * @return int 营销线索管理表--更新条数
     * @throws Exception
     */
    public int updateByPrimaryKeyWithBLOBsTblMarketClueMngMapper(TblMarketClueMngWithBLOBs tblMarketClueMngWithBLOBs) throws Exception;

    /**
     * @营销线索管理表-基础更新
     * @param tblMarketClueMng 营销线索管理表-营销线索管理表
     * @return int 营销线索管理表--更新条数
     * @throws Exception
     */
    public int updateByPrimaryKeyTblMarketClueMngMapper(TblMarketClueMng tblMarketClueMng) throws Exception;

}
