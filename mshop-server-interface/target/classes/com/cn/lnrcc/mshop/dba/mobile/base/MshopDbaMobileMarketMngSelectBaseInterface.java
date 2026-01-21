package com.cn.lnrcc.mshop.dba.mobile.base;

import com.cn.lnrcc.mshop.bean.mobile.TblMarketClueMngWithBLOBs;
import com.cn.lnrcc.mshop.bean.mobile.TblMarketClueRuleKey;
import com.cn.lnrcc.mshop.bean.mobile.TblMarketClueRuleWithBLOBs;
import com.cn.lnrcc.mshop.bean.mobile.TblMarketClueTotal;
import com.cn.lnrcc.mshop.bean.mobile.TblMarketWechatPush;
import com.cn.lnrcc.mshop.bean.mobile.TblMarketWechatPushKey;
import com.cn.lnrcc.mshop.bean.mobile.TblMarketWechatPushTotal;

/**
 * @金信微金融数据层手机端营销管理基础接口
 * @author 包洪利
 */
public interface MshopDbaMobileMarketMngSelectBaseInterface {

    /**
     * @营销微信推送表-基础查询
     * @param tblMarketWechatPushKey 营销微信推送表--主键实体
     * @return TblMarketWechatPush 营销微信推送表
     * @throws Exception
     */
    public TblMarketWechatPush selectByPrimaryKeyTblMarketWechatPushMapper(TblMarketWechatPushKey tblMarketWechatPushKey) throws Exception;

    /**
     * @营销微信推送统计表-基础查询
     * @param totalId 统计ID
     * @return TblMarketWechatPushTotal 营销微信推送统计表
     * @throws Exception
     */
    public TblMarketWechatPushTotal selectByPrimaryKeyTblMarketWechatPushTotalMapper(String totalId) throws Exception;

    /**
     * @营销线索统计表-基础查询
     * @param totalId 统计ID
     * @return TblMarketClueTotal 营销线索统计表
     * @throws Exception
     */
    public TblMarketClueTotal selectByPrimaryKeyTblMarketClueTotalMapper(String totalId) throws Exception;

    /**
     * @营销线索规则表-基础查询
     * @param tblMarketClueRuleKey 营销线索规则表--主键实体
     * @return TblMarketClueRuleWithBLOBs 营销线索规则表--数据块实体
     * @throws Exception
     */
    public TblMarketClueRuleWithBLOBs selectByPrimaryKeyTblMarketClueRuleMapper(TblMarketClueRuleKey tblMarketClueRuleKey) throws Exception;

    /**
     * @营销线索管理表-基础查询
     * @param clueId 线索ID
     * @return TblMarketClueMngWithBLOBs 营销线索管理表--数据块实体
     * @throws Exception
     */
    public TblMarketClueMngWithBLOBs selectByPrimaryKeyTblMarketClueMngMapper(String clueId) throws Exception;

}
