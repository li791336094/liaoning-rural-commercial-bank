package com.cn.lnrcc.mshop.dba.mobile.base;

import com.cn.lnrcc.mshop.bean.mobile.TblCustRtimeTakenm;

/**
 * @金信微金融数据层手机端排队管理基础接口
 * @author 包洪利
 */
public interface MshopDbaMobileLiveUpMngSelectBaseInterface {

    /**
     * @客户实时取号表-基础查询
     * @param rtimeTakenmId 实时取号ID
     * @return TblCustRtimeTakenm 客户实时取号表
     * @throws Exception
     */
    public TblCustRtimeTakenm selectByPrimaryKeyTblCustRtimeTakenmMapper(String rtimeTakenmId) throws Exception;

}
