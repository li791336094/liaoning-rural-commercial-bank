package com.cn.lnrcc.mshop.mapper.mobile;

import java.util.List;
import com.cn.lnrcc.mshop.bean.mobile.TblMarketClueRuleKey;
import com.cn.lnrcc.mshop.bean.mobile.TblMarketClueRuleWithBLOBs;
import com.cn.lnrcc.mshop.bean.mobile.TblMarketClueRule;

/**
 * @数据层--营销线索规则表--中间件
 * @author 包洪利
 * @version 1.0.0 包洪利 2022-11-19 初始版本
 */
public interface TblMarketClueRuleMapper {

    /**
     * @营销线索规则表-基础查询
     * @param tblMarketClueRuleKey 营销线索规则表--主键实体
     * @return TblMarketClueRuleWithBLOBs 营销线索规则表--数据块实体
     */
    TblMarketClueRuleWithBLOBs selectByPrimaryKey(TblMarketClueRuleKey tblMarketClueRuleKey);

    /**
     * @营销线索规则表-基础删除
     * @param tblMarketClueRuleKey 营销线索规则表--主键实体
     * @return int 营销线索规则表--删除条数
     */
    int deleteByPrimaryKey(TblMarketClueRuleKey tblMarketClueRuleKey);

    /**
     * @营销线索规则表-基础插入
     * @param tblMarketClueRuleWithBLOBs 营销线索规则表-数据块实体
     * @return int 营销线索规则表--插入条数
     */
    int insert(TblMarketClueRuleWithBLOBs tblMarketClueRuleWithBLOBs);

    /**
     * @营销线索规则表-基础插入-null不更新
     * @param tblMarketClueRuleWithBLOBs 营销线索规则表-数据块实体
     * @return int 营销线索规则表--插入条数
     */
    int insertSelective(TblMarketClueRuleWithBLOBs tblMarketClueRuleWithBLOBs);

    /**
     * @营销线索规则表-基础插入批量
     * @param lstTblMarketClueRuleWithBLOBs 营销线索规则表-数据块实体
     * @return int 营销线索规则表--插入条数
     */
    int insertBatch(List<TblMarketClueRuleWithBLOBs> lstTblMarketClueRuleWithBLOBs);

    /**
     * @营销线索规则表-基础更新-数据块实体-null不更新
     * @param tblMarketClueRuleWithBLOBs 营销线索规则表-数据块实体
     * @return int 营销线索规则表--更新条数
     */
    int updateByPrimaryKeySelective(TblMarketClueRuleWithBLOBs tblMarketClueRuleWithBLOBs);

    /**
     * @营销线索规则表-基础更新-数据块实体
     * @param tblMarketClueRuleWithBLOBs 营销线索规则表-数据块实体
     * @return int 营销线索规则表--更新条数
     */
    int updateByPrimaryKeyWithBLOBs(TblMarketClueRuleWithBLOBs tblMarketClueRuleWithBLOBs);

    /**
     * @营销线索规则表-基础更新
     * @param tblMarketClueRule 营销线索规则表-营销线索规则表
     * @return int 营销线索规则表--更新条数
     */
    int updateByPrimaryKey(TblMarketClueRule tblMarketClueRule);

    /**
     * @查询:营销线索规则表-根据线索类型查询营销线索规则列表
     * @param clueType 线索类型
     * @return 营销线索规则列表
     */
    List<TblMarketClueRuleWithBLOBs> selectMarketClueRuleListByClueType(String clueType);
}