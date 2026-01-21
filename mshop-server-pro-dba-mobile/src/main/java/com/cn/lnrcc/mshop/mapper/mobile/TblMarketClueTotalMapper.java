package com.cn.lnrcc.mshop.mapper.mobile;

import java.util.List;
import java.util.Map;

import com.cn.lnrcc.mshop.bean.mobile.TblMarketClueTotal;

/**
 * @数据层--营销线索统计表--中间件
 * @author 包洪利
 * @version 1.0.0 包洪利 2022-11-14 初始版本
 */
public interface TblMarketClueTotalMapper {

    /**
     * @营销线索统计表-基础查询
     * @param totalId 统计ID
     * @return TblMarketClueTotal 营销线索统计表
     */
    TblMarketClueTotal selectByPrimaryKey(String totalId);

    /**
     * @营销线索统计表-基础删除
     * @param totalId 统计ID
     * @return int 营销线索统计表--删除条数
     */
    int deleteByPrimaryKey(String totalId);

    /**
     * @营销线索统计表-基础插入
     * @param tblMarketClueTotal 营销线索统计表-营销线索统计表
     * @return int 营销线索统计表--插入条数
     */
    int insert(TblMarketClueTotal tblMarketClueTotal);

    /**
     * @营销线索统计表-基础插入-null不更新
     * @param tblMarketClueTotal 营销线索统计表-营销线索统计表
     * @return int 营销线索统计表--插入条数
     */
    int insertSelective(TblMarketClueTotal tblMarketClueTotal);

    /**
     * @营销线索统计表-基础插入批量
     * @param lstTblMarketClueTotal 营销线索统计表-营销线索统计表
     * @return int 营销线索统计表--插入条数
     */
    int insertBatch(List<TblMarketClueTotal> lstTblMarketClueTotal);

    /**
     * @营销线索统计表-基础更新-null不更新
     * @param tblMarketClueTotal 营销线索统计表-营销线索统计表
     * @return int 营销线索统计表--更新条数
     */
    int updateByPrimaryKeySelective(TblMarketClueTotal tblMarketClueTotal);

    /**
     * @营销线索统计表-基础更新
     * @param tblMarketClueTotal 营销线索统计表-营销线索统计表
     * @return int 营销线索统计表--更新条数
     */
    int updateByPrimaryKey(TblMarketClueTotal tblMarketClueTotal);
    
    /**
     * @营销线索统计表-根据统计日期查询
     * @param queryMap
     * @return
     */
    int selectCountByTotalDate(Map<String, String> queryMap);
    
    /**
     * @营销管理表-基础查询
	 * @param artifOrg 法人机构
	 * @param outletsOrg 网点机构
	 * @param custMngId 客户经理ID
     * @return 获取营销线索列表信息统计
     */
    List<Map<String, Object>> selectUserClueTotal(Map<String, Object> queryMap);
}