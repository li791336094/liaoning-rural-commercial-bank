package com.cn.lnrcc.mshop.dba.mobile.base;

import com.cn.lnrcc.mshop.bean.mobile.TblCustRtimeTakenm;
import java.util.List;

/**
 * @金信微金融数据层手机端排队管理事务基础接口
 * @author 包洪利
 */
public interface MshopDbaMobileLiveUpMngTransBaseInterface {

    /**
     * @客户实时取号表-基础删除
     * @param rtimeTakenmId 实时取号ID
     * @return int 客户实时取号表--删除条数
     * @throws Exception
     */
    public int deleteByPrimaryKeyTblCustRtimeTakenmMapper(String rtimeTakenmId) throws Exception;

    /**
     * @客户实时取号表-基础插入
     * @param tblCustRtimeTakenm 客户实时取号表-客户实时取号表
     * @return int 客户实时取号表--插入条数
     * @throws Exception
     */
    public int insertTblCustRtimeTakenmMapper(TblCustRtimeTakenm tblCustRtimeTakenm) throws Exception;

    /**
     * @客户实时取号表-基础插入-null不更新
     * @param tblCustRtimeTakenm 客户实时取号表-客户实时取号表
     * @return int 客户实时取号表--插入条数
     * @throws Exception
     */
    public int insertSelectiveTblCustRtimeTakenmMapper(TblCustRtimeTakenm tblCustRtimeTakenm) throws Exception;

    /**
     * @客户实时取号表-基础插入批量
     * @param lstTblCustRtimeTakenm 客户实时取号表-客户实时取号表
     * @return int 客户实时取号表--插入条数
     * @throws Exception
     */
    public int insertBatchTblCustRtimeTakenmMapper(List<TblCustRtimeTakenm> lstTblCustRtimeTakenm) throws Exception;

    /**
     * @客户实时取号表-基础更新-null不更新
     * @param tblCustRtimeTakenm 客户实时取号表-客户实时取号表
     * @return int 客户实时取号表--更新条数
     * @throws Exception
     */
    public int updateByPrimaryKeySelectiveTblCustRtimeTakenmMapper(TblCustRtimeTakenm tblCustRtimeTakenm) throws Exception;

    /**
     * @客户实时取号表-基础更新
     * @param tblCustRtimeTakenm 客户实时取号表-客户实时取号表
     * @return int 客户实时取号表--更新条数
     * @throws Exception
     */
    public int updateByPrimaryKeyTblCustRtimeTakenmMapper(TblCustRtimeTakenm tblCustRtimeTakenm) throws Exception;

}
