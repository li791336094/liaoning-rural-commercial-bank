package com.cn.lnrcc.mshop.dba.mobile.base;

import com.cn.lnrcc.mshop.bean.mobile.TblCommonCodeValue;
import com.cn.lnrcc.mshop.bean.mobile.TblCommonCodeValueKey;
import com.cn.lnrcc.mshop.bean.mobile.TblCommonMngLogWithBLOBs;
import com.cn.lnrcc.mshop.bean.mobile.TblCustMngExtendFuncSign;
import com.cn.lnrcc.mshop.bean.mobile.TblCustMngExtendFuncSignKey;
import com.cn.lnrcc.mshop.bean.mobile.TblQrcodeJumpParam;

/**
 * @金信微金融数据层手机端通用管理基础接口
 * @author 包洪利
 */
public interface MshopDbaMobileCommonMngSelectBaseInterface {

    /**
     * @通用管理日志表-基础查询
     * @param logId 日志ID
     * @return TblCommonMngLogWithBLOBs 通用管理日志表--数据块实体
     * @throws Exception
     */
    public TblCommonMngLogWithBLOBs selectByPrimaryKeyTblCommonMngLogMapper(String logId) throws Exception;

    /**
     * @客户经理扩展功能签约表-基础查询
     * @param tblCustMngExtendFuncSignKey 客户经理扩展功能签约表--主键实体
     * @return TblCustMngExtendFuncSign 客户经理扩展功能签约表
     * @throws Exception
     */
    public TblCustMngExtendFuncSign selectByPrimaryKeyTblCustMngExtendFuncSignMapper(TblCustMngExtendFuncSignKey tblCustMngExtendFuncSignKey) throws Exception;

    /**
     * @通用码值表-基础查询
     * @param tblCommonCodeValueKey 通用码值表--主键实体
     * @return TblCommonCodeValue 通用码值表
     * @throws Exception
     */
    public TblCommonCodeValue selectByPrimaryKeyTblCommonCodeValueMapper(TblCommonCodeValueKey tblCommonCodeValueKey) throws Exception;

    /**
     * @二维码跳转参数表-基础查询
     * @param jumpId 跳转ID
     * @return TblQrcodeJumpParam 二维码跳转参数表
     * @throws Exception
     */
    public TblQrcodeJumpParam selectByPrimaryKeyTblQrcodeJumpParamMapper(String jumpId) throws Exception;

}
