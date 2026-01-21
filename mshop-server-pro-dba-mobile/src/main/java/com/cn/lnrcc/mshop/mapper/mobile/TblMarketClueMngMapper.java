package com.cn.lnrcc.mshop.mapper.mobile;

import java.util.List;
import java.util.Map;

import com.cn.lnrcc.mshop.bean.mobile.TblMarketClueMngWithBLOBs;
import com.cn.lnrcc.mshop.bean.mobile.TblMarketClueMng;

/**
 * @数据层--营销线索管理表--中间件
 * @author 包洪利
 * @version 1.0.0 包洪利 2022-11-14 初始版本
 */
public interface TblMarketClueMngMapper {

    /**
     * @营销线索管理表-基础查询
     * @param clueId 线索ID
     * @return TblMarketClueMngWithBLOBs 营销线索管理表--数据块实体
     */
    TblMarketClueMngWithBLOBs selectByPrimaryKey(String clueId);

    /**
     * @营销线索管理表-基础删除
     * @param clueId 线索ID
     * @return int 营销线索管理表--删除条数
     */
    int deleteByPrimaryKey(String clueId);

    /**
     * @营销线索管理表-基础插入
     * @param tblMarketClueMngWithBLOBs 营销线索管理表-数据块实体
     * @return int 营销线索管理表--插入条数
     */
    int insert(TblMarketClueMngWithBLOBs tblMarketClueMngWithBLOBs);

    /**
     * @营销线索管理表-基础插入-null不更新
     * @param tblMarketClueMngWithBLOBs 营销线索管理表-数据块实体
     * @return int 营销线索管理表--插入条数
     */
    int insertSelective(TblMarketClueMngWithBLOBs tblMarketClueMngWithBLOBs);

    /**
     * @营销线索管理表-基础插入批量
     * @param lstTblMarketClueMngWithBLOBs 营销线索管理表-数据块实体
     * @return int 营销线索管理表--插入条数
     */
    int insertBatch(List<TblMarketClueMngWithBLOBs> lstTblMarketClueMngWithBLOBs);

    /**
     * @营销线索管理表-基础更新-数据块实体-null不更新
     * @param tblMarketClueMngWithBLOBs 营销线索管理表-数据块实体
     * @return int 营销线索管理表--更新条数
     */
    int updateByPrimaryKeySelective(TblMarketClueMngWithBLOBs tblMarketClueMngWithBLOBs);

    /**
     * @营销线索管理表-基础更新-数据块实体
     * @param tblMarketClueMngWithBLOBs 营销线索管理表-数据块实体
     * @return int 营销线索管理表--更新条数
     */
    int updateByPrimaryKeyWithBLOBs(TblMarketClueMngWithBLOBs tblMarketClueMngWithBLOBs);

    /**
     * @营销线索管理表-基础更新
     * @param tblMarketClueMng 营销线索管理表-营销线索管理表
     * @return int 营销线索管理表--更新条数
     */
    int updateByPrimaryKey(TblMarketClueMng tblMarketClueMng);
    
    /**
     * @营销管理表-基础查询
	 * @param custSname 客户姓名
	 * @param phone 手机号
	 * @param certNo 证件号
	 * @param clueStatus 线索状态
	 * @param clueDate 线索日期
	 * @param collectDate 领用日期
	 * @param finishHandleDate 已办理日期
     * @return 获取营销线索列表信息统计
     */
    List<Map<String, Object>> selectMarketClueListCount(Map<String, Object> queryMap);
    
    /**
     * @营销管理表-基础查询
	 * @param custSname 客户姓名
	 * @param phone 手机号
	 * @param certNo 证件号
	 * @param clueStatus 线索状态
	 * @param clueDate 线索日期
	 * @param collectDate 领用日期
	 * @param finishHandleDate 已办理日期
     * @return 获取营销线索列表信息统计
     */
    List<Map<String, Object>> selectMarketClueList(Map<String, Object> queryMap);

    /**
     * @更新:营销线索管理表-按状态和ID更新-数据块实体-null不更新
     * @param mpParam 营销线索管理表-数据块实体
     * @return int 营销线索管理表--更新条数
     */
    int updateSelectiveByPrimaryKeyAndStatus(Map<String, Object> mpParam);
    
    /**
     * @查询:营销线索管理表-分组查询
     * @param queryMap 分组查询参数
     * @return list 分组查询结果
     */
    List<Map<String, Object>> selectMarketClueTotalByGroup(Map<String, Object> queryMap);
    
    /**
     * @营销管理表-基础查询
	 * @param totalDate 统计日期
	 * @param artifOrg 法人机构
	 * @param outletsOrg 网点机构
	 * @param custMngId 客户经理ID
     * @return 获取营销线索列表信息统计
     */
    List<Map<String, Object>> selectUserClueTotal(Map<String, Object> queryMap);
    /**
	 * @author 王慧
	 * @version 1.0.0 2022-12-09
     * @用户业务量表-备份查询
     * @param queryMap 查询参数
     * @return TBL_MARKET_CLUE_MNG 用户业务量表
     */
    List<TblMarketClueMngWithBLOBs> selectBackUpByRow(Map<String, Object> queryMap);

    /**
     * @删除:营销线索管理表-根据日期删除 
 	 * @author wanghui
	 * @version v1.0 2022-12-08
     * @param mpParam
     * @return int 营销线索管理表--删除条数
     */
	int deleteMarketClueMngByTotalDate(Map<String, Object> mpParam);

	/**
	 * @更新:营销线索管理表-性能优化
	 * @author wanghui
	 * @version v1.0 2022-12-08
	 * @return 
	 */
	int updateMarketClueMngOptim();
    
    /**
     * @查询:营销线索管理表-分组查询数字转型数据
     * @param queryMap 分组查询参数
     * @return list 分组查询结果
     */
    List<Map<String, Object>> selectNumTransfDataTotalByGroup(Map<String, Object> queryMap);
    
}