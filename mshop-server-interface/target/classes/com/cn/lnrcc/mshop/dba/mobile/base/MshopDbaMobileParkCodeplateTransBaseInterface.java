package com.cn.lnrcc.mshop.dba.mobile.base;

import com.cn.lnrcc.mshop.bean.mobile.TblParkCodeplateSign;
import java.util.List;

/**
 * @金信微金融数据层手机端停车码牌事务基础接口
 * @author 包洪利
 */
public interface MshopDbaMobileParkCodeplateTransBaseInterface {

    /**
     * @停车码牌签约表-基础删除
     * @param signId 签约ID
     * @return int 停车码牌签约表--删除条数
     * @throws Exception
     */
    public int deleteByPrimaryKeyTblParkCodeplateSignMapper(String signId) throws Exception;

    /**
     * @停车码牌签约表-基础插入
     * @param tblParkCodeplateSign 停车码牌签约表-停车码牌签约表
     * @return int 停车码牌签约表--插入条数
     * @throws Exception
     */
    public int insertTblParkCodeplateSignMapper(TblParkCodeplateSign tblParkCodeplateSign) throws Exception;

    /**
     * @停车码牌签约表-基础插入-null不更新
     * @param tblParkCodeplateSign 停车码牌签约表-停车码牌签约表
     * @return int 停车码牌签约表--插入条数
     * @throws Exception
     */
    public int insertSelectiveTblParkCodeplateSignMapper(TblParkCodeplateSign tblParkCodeplateSign) throws Exception;

    /**
     * @停车码牌签约表-基础插入批量
     * @param lstTblParkCodeplateSign 停车码牌签约表-停车码牌签约表
     * @return int 停车码牌签约表--插入条数
     * @throws Exception
     */
    public int insertBatchTblParkCodeplateSignMapper(List<TblParkCodeplateSign> lstTblParkCodeplateSign) throws Exception;

    /**
     * @停车码牌签约表-基础更新-null不更新
     * @param tblParkCodeplateSign 停车码牌签约表-停车码牌签约表
     * @return int 停车码牌签约表--更新条数
     * @throws Exception
     */
    public int updateByPrimaryKeySelectiveTblParkCodeplateSignMapper(TblParkCodeplateSign tblParkCodeplateSign) throws Exception;

    /**
     * @停车码牌签约表-基础更新
     * @param tblParkCodeplateSign 停车码牌签约表-停车码牌签约表
     * @return int 停车码牌签约表--更新条数
     * @throws Exception
     */
    public int updateByPrimaryKeyTblParkCodeplateSignMapper(TblParkCodeplateSign tblParkCodeplateSign) throws Exception;

}
