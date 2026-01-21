package com.cn.lnrcc.mshop.mapper.mobile;

import java.util.List;
import java.util.Map;

import com.cn.lnrcc.mshop.bean.mobile.TblCustMngSignin;

/**
 * @数据层--客户经理签到表--中间件
 * @author 包洪利
 * @version 1.0.0 包洪利 2022-08-31 初始版本
 */
public interface TblCustMngSigninMapper {

    /**
     * @客户经理签到表-基础查询
     * @param custMngId 客户经理ID
     * @return TblCustMngSignin 客户经理签到表
     */
    TblCustMngSignin selectByPrimaryKey(String custMngId);

    /**
     * @客户经理签到表-基础删除
     * @param custMngId 客户经理ID
     * @return int 客户经理签到表--删除条数
     */
    int deleteByPrimaryKey(String custMngId);

    /**
     * @客户经理签到表-基础插入
     * @param tblCustMngSignin 客户经理签到表-客户经理签到表
     * @return int 客户经理签到表--插入条数
     */
    int insert(TblCustMngSignin tblCustMngSignin);

    /**
     * @客户经理签到表-基础插入-null不更新
     * @param tblCustMngSignin 客户经理签到表-客户经理签到表
     * @return int 客户经理签到表--插入条数
     */
    int insertSelective(TblCustMngSignin tblCustMngSignin);

    /**
     * @客户经理签到表-基础插入批量
     * @param lstTblCustMngSignin 客户经理签到表-客户经理签到表
     * @return int 客户经理签到表--插入条数
     */
    int insertBatch(List<TblCustMngSignin> lstTblCustMngSignin);

    /**
     * @客户经理签到表-基础更新-null不更新
     * @param tblCustMngSignin 客户经理签到表-客户经理签到表
     * @return int 客户经理签到表--更新条数
     */
    int updateByPrimaryKeySelective(TblCustMngSignin tblCustMngSignin);

    /**
     * @客户经理签到表-基础更新
     * @param tblCustMngSignin 客户经理签到表-客户经理签到表
     * @return int 客户经理签到表--更新条数
     */
    int updateByPrimaryKey(TblCustMngSignin tblCustMngSignin);
    
    /**
     * @查询:客户经理签到表-根据网点机构获取客户经理签到信息
	 * @param outletsOrg 网点机构
     * @return list 分组查询结果
     */
    List<Map<String, Object>> selectCustMngSigninInfoByOutletsOrg(String outletsOrg);
}