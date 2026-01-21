package com.cn.lnrcc.mshop.dba.mobile.base;

import com.cn.lnrcc.mshop.bean.mobile.TblParkCodeplateSign;

/**
 * @金信微金融数据层手机端停车码牌基础接口
 * @author 包洪利
 */
public interface MshopDbaMobileParkCodeplateSelectBaseInterface {

    /**
     * @停车码牌签约表-基础查询
     * @param signId 签约ID
     * @return TblParkCodeplateSign 停车码牌签约表
     * @throws Exception
     */
    public TblParkCodeplateSign selectByPrimaryKeyTblParkCodeplateSignMapper(String signId) throws Exception;

}
