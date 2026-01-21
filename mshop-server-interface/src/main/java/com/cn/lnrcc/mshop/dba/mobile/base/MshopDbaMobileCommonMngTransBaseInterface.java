package com.cn.lnrcc.mshop.dba.mobile.base;

import com.cn.lnrcc.mshop.bean.mobile.TblCommonCodeValue;
import com.cn.lnrcc.mshop.bean.mobile.TblCommonCodeValueKey;
import com.cn.lnrcc.mshop.bean.mobile.TblCommonMngLog;
import com.cn.lnrcc.mshop.bean.mobile.TblCommonMngLogWithBLOBs;
import com.cn.lnrcc.mshop.bean.mobile.TblCustMngExtendFuncSign;
import com.cn.lnrcc.mshop.bean.mobile.TblCustMngExtendFuncSignKey;
import com.cn.lnrcc.mshop.bean.mobile.TblQrcodeJumpParam;
import java.util.List;

/**
 * @金信微金融数据层手机端通用管理事务基础接口
 * @author 包洪利
 */
public interface MshopDbaMobileCommonMngTransBaseInterface {

    /**
     * @通用管理日志表-基础删除
     * @param logId 日志ID
     * @return int 通用管理日志表--删除条数
     * @throws Exception
     */
    public int deleteByPrimaryKeyTblCommonMngLogMapper(String logId) throws Exception;

    /**
     * @通用管理日志表-基础插入
     * @param tblCommonMngLogWithBLOBs 通用管理日志表-数据块实体
     * @return int 通用管理日志表--插入条数
     * @throws Exception
     */
    public int insertTblCommonMngLogMapper(TblCommonMngLogWithBLOBs tblCommonMngLogWithBLOBs) throws Exception;

    /**
     * @通用管理日志表-基础插入-null不更新
     * @param tblCommonMngLogWithBLOBs 通用管理日志表-数据块实体
     * @return int 通用管理日志表--插入条数
     * @throws Exception
     */
    public int insertSelectiveTblCommonMngLogMapper(TblCommonMngLogWithBLOBs tblCommonMngLogWithBLOBs) throws Exception;

    /**
     * @通用管理日志表-基础插入批量
     * @param lstTblCommonMngLogWithBLOBs 通用管理日志表-数据块实体
     * @return int 通用管理日志表--插入条数
     * @throws Exception
     */
    public int insertBatchTblCommonMngLogMapper(List<TblCommonMngLogWithBLOBs> lstTblCommonMngLogWithBLOBs) throws Exception;

    /**
     * @通用管理日志表-基础更新-数据块实体-null不更新
     * @param tblCommonMngLogWithBLOBs 通用管理日志表-数据块实体
     * @return int 通用管理日志表--更新条数
     * @throws Exception
     */
    public int updateByPrimaryKeySelectiveTblCommonMngLogMapper(TblCommonMngLogWithBLOBs tblCommonMngLogWithBLOBs) throws Exception;

    /**
     * @通用管理日志表-基础更新-数据块实体
     * @param tblCommonMngLogWithBLOBs 通用管理日志表-数据块实体
     * @return int 通用管理日志表--更新条数
     * @throws Exception
     */
    public int updateByPrimaryKeyWithBLOBsTblCommonMngLogMapper(TblCommonMngLogWithBLOBs tblCommonMngLogWithBLOBs) throws Exception;

    /**
     * @通用管理日志表-基础更新
     * @param tblCommonMngLog 通用管理日志表-通用管理日志表
     * @return int 通用管理日志表--更新条数
     * @throws Exception
     */
    public int updateByPrimaryKeyTblCommonMngLogMapper(TblCommonMngLog tblCommonMngLog) throws Exception;

    /**
     * @客户经理扩展功能签约表-基础删除
     * @param tblCustMngExtendFuncSignKey 客户经理扩展功能签约表--主键实体
     * @return int 客户经理扩展功能签约表--删除条数
     * @throws Exception
     */
    public int deleteByPrimaryKeyTblCustMngExtendFuncSignMapper(TblCustMngExtendFuncSignKey tblCustMngExtendFuncSignKey) throws Exception;

    /**
     * @客户经理扩展功能签约表-基础插入
     * @param tblCustMngExtendFuncSign 客户经理扩展功能签约表-客户经理扩展功能签约表
     * @return int 客户经理扩展功能签约表--插入条数
     * @throws Exception
     */
    public int insertTblCustMngExtendFuncSignMapper(TblCustMngExtendFuncSign tblCustMngExtendFuncSign) throws Exception;

    /**
     * @客户经理扩展功能签约表-基础插入-null不更新
     * @param tblCustMngExtendFuncSign 客户经理扩展功能签约表-客户经理扩展功能签约表
     * @return int 客户经理扩展功能签约表--插入条数
     * @throws Exception
     */
    public int insertSelectiveTblCustMngExtendFuncSignMapper(TblCustMngExtendFuncSign tblCustMngExtendFuncSign) throws Exception;

    /**
     * @客户经理扩展功能签约表-基础插入批量
     * @param lstTblCustMngExtendFuncSign 客户经理扩展功能签约表-客户经理扩展功能签约表
     * @return int 客户经理扩展功能签约表--插入条数
     * @throws Exception
     */
    public int insertBatchTblCustMngExtendFuncSignMapper(List<TblCustMngExtendFuncSign> lstTblCustMngExtendFuncSign) throws Exception;

    /**
     * @客户经理扩展功能签约表-基础更新-null不更新
     * @param tblCustMngExtendFuncSign 客户经理扩展功能签约表-客户经理扩展功能签约表
     * @return int 客户经理扩展功能签约表--更新条数
     * @throws Exception
     */
    public int updateByPrimaryKeySelectiveTblCustMngExtendFuncSignMapper(TblCustMngExtendFuncSign tblCustMngExtendFuncSign) throws Exception;

    /**
     * @客户经理扩展功能签约表-基础更新
     * @param tblCustMngExtendFuncSign 客户经理扩展功能签约表-客户经理扩展功能签约表
     * @return int 客户经理扩展功能签约表--更新条数
     * @throws Exception
     */
    public int updateByPrimaryKeyTblCustMngExtendFuncSignMapper(TblCustMngExtendFuncSign tblCustMngExtendFuncSign) throws Exception;

    /**
     * @通用码值表-基础删除
     * @param tblCommonCodeValueKey 通用码值表--主键实体
     * @return int 通用码值表--删除条数
     * @throws Exception
     */
    public int deleteByPrimaryKeyTblCommonCodeValueMapper(TblCommonCodeValueKey tblCommonCodeValueKey) throws Exception;

    /**
     * @通用码值表-基础插入
     * @param tblCommonCodeValue 通用码值表-通用码值表
     * @return int 通用码值表--插入条数
     * @throws Exception
     */
    public int insertTblCommonCodeValueMapper(TblCommonCodeValue tblCommonCodeValue) throws Exception;

    /**
     * @通用码值表-基础插入-null不更新
     * @param tblCommonCodeValue 通用码值表-通用码值表
     * @return int 通用码值表--插入条数
     * @throws Exception
     */
    public int insertSelectiveTblCommonCodeValueMapper(TblCommonCodeValue tblCommonCodeValue) throws Exception;

    /**
     * @通用码值表-基础插入批量
     * @param lstTblCommonCodeValue 通用码值表-通用码值表
     * @return int 通用码值表--插入条数
     * @throws Exception
     */
    public int insertBatchTblCommonCodeValueMapper(List<TblCommonCodeValue> lstTblCommonCodeValue) throws Exception;

    /**
     * @通用码值表-基础更新-null不更新
     * @param tblCommonCodeValue 通用码值表-通用码值表
     * @return int 通用码值表--更新条数
     * @throws Exception
     */
    public int updateByPrimaryKeySelectiveTblCommonCodeValueMapper(TblCommonCodeValue tblCommonCodeValue) throws Exception;

    /**
     * @通用码值表-基础更新
     * @param tblCommonCodeValue 通用码值表-通用码值表
     * @return int 通用码值表--更新条数
     * @throws Exception
     */
    public int updateByPrimaryKeyTblCommonCodeValueMapper(TblCommonCodeValue tblCommonCodeValue) throws Exception;

    /**
     * @二维码跳转参数表-基础删除
     * @param jumpId 跳转ID
     * @return int 二维码跳转参数表--删除条数
     * @throws Exception
     */
    public int deleteByPrimaryKeyTblQrcodeJumpParamMapper(String jumpId) throws Exception;

    /**
     * @二维码跳转参数表-基础插入
     * @param tblQrcodeJumpParam 二维码跳转参数表-二维码跳转参数表
     * @return int 二维码跳转参数表--插入条数
     * @throws Exception
     */
    public int insertTblQrcodeJumpParamMapper(TblQrcodeJumpParam tblQrcodeJumpParam) throws Exception;

    /**
     * @二维码跳转参数表-基础插入-null不更新
     * @param tblQrcodeJumpParam 二维码跳转参数表-二维码跳转参数表
     * @return int 二维码跳转参数表--插入条数
     * @throws Exception
     */
    public int insertSelectiveTblQrcodeJumpParamMapper(TblQrcodeJumpParam tblQrcodeJumpParam) throws Exception;

    /**
     * @二维码跳转参数表-基础插入批量
     * @param lstTblQrcodeJumpParam 二维码跳转参数表-二维码跳转参数表
     * @return int 二维码跳转参数表--插入条数
     * @throws Exception
     */
    public int insertBatchTblQrcodeJumpParamMapper(List<TblQrcodeJumpParam> lstTblQrcodeJumpParam) throws Exception;

    /**
     * @二维码跳转参数表-基础更新-null不更新
     * @param tblQrcodeJumpParam 二维码跳转参数表-二维码跳转参数表
     * @return int 二维码跳转参数表--更新条数
     * @throws Exception
     */
    public int updateByPrimaryKeySelectiveTblQrcodeJumpParamMapper(TblQrcodeJumpParam tblQrcodeJumpParam) throws Exception;

    /**
     * @二维码跳转参数表-基础更新
     * @param tblQrcodeJumpParam 二维码跳转参数表-二维码跳转参数表
     * @return int 二维码跳转参数表--更新条数
     * @throws Exception
     */
    public int updateByPrimaryKeyTblQrcodeJumpParamMapper(TblQrcodeJumpParam tblQrcodeJumpParam) throws Exception;

}
