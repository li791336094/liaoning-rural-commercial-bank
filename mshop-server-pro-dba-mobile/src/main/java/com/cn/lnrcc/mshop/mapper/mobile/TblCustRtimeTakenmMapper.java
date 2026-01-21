package com.cn.lnrcc.mshop.mapper.mobile;

import java.util.List;
import java.util.Map;

import com.cn.lnrcc.mshop.bean.mobile.TblCustRtimeTakenm;

/**
 * @数据层--客户实时取号表--中间件
 * @author 包洪利
 * @version 1.0.0 包洪利 2022-06-24 初始版本
 */
public interface TblCustRtimeTakenmMapper {

    /**
     * @客户实时取号表-基础查询
     * @param rtimeTakenmId 实时取号ID
     * @return TblCustRtimeTakenm 客户实时取号表
     */
    TblCustRtimeTakenm selectByPrimaryKey(String rtimeTakenmId);

    /**
     * @客户实时取号表-基础删除
     * @param rtimeTakenmId 实时取号ID
     * @return int 客户实时取号表--删除条数
     */
    int deleteByPrimaryKey(String rtimeTakenmId);

    /**
     * @客户实时取号表-基础插入
     * @param tblCustRtimeTakenm 客户实时取号表-客户实时取号表
     * @return int 客户实时取号表--插入条数
     */
    int insert(TblCustRtimeTakenm tblCustRtimeTakenm);

    /**
     * @客户实时取号表-基础插入-null不更新
     * @param tblCustRtimeTakenm 客户实时取号表-客户实时取号表
     * @return int 客户实时取号表--插入条数
     */
    int insertSelective(TblCustRtimeTakenm tblCustRtimeTakenm);

    /**
     * @客户实时取号表-基础插入批量
     * @param lstTblCustRtimeTakenm 客户实时取号表-客户实时取号表
     * @return int 客户实时取号表--插入条数
     */
    int insertBatch(List<TblCustRtimeTakenm> lstTblCustRtimeTakenm);

    /**
     * @客户实时取号表-基础更新-null不更新
     * @param tblCustRtimeTakenm 客户实时取号表-客户实时取号表
     * @return int 客户实时取号表--更新条数
     */
    int updateByPrimaryKeySelective(TblCustRtimeTakenm tblCustRtimeTakenm);

    /**
     * @客户实时取号表-基础更新
     * @param tblCustRtimeTakenm 客户实时取号表-客户实时取号表
     * @return int 客户实时取号表--更新条数
     */
    int updateByPrimaryKey(TblCustRtimeTakenm tblCustRtimeTakenm);

    /**
     * @删除:客户实时取号表-根据日期删除
     * @param mpParam
     * @return int 客户实时取号表--删除条数
     */
    int deleteInfoByTakenmDate(Map<String, Object> mpParam);

    /**
     * @更新:客户实时取号表-性能优化
     */
    int updatePerformOptim();
	
    /**
     * @查询:客户实时取号表-查询客户经理排号列表
     * @param mpParam
     * @return
     */
	List<Map<String, Object>> selectOrgLiveUpInfoByOrgCustMng(Map<String, Object> mpParam);

    /**
     * @查询:客户实时取号表-根据机构号和柜面参数查询客户实时取号信息
     * @param mpParam
     * @return TblCustRtimeTakenm 客户实时取号表
     */
    TblCustRtimeTakenm selectCustRtimeTakenmInfoByOrgFtsParam(Map<String, Object> mpParam);
    
    /**
     * @查询:客户实时取号表-备份查询
     * @param queryMap 查询参数
     * @return TblCustRtimeTakenm 客户实时取号表
     */
    List<TblCustRtimeTakenm> selectBackUpByRow(Map<String, Object> queryMap);
    
    /**
     * @查询:客户实时取号表-取号日期查询
     * @param queryMap
     * @return
     */
    int selectCountByTakenmDate(Map<String, String> queryMap);
}