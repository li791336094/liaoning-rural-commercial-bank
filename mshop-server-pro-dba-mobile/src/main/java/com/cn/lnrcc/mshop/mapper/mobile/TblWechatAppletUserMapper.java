package com.cn.lnrcc.mshop.mapper.mobile;

import java.util.List;
import java.util.Map;

import com.cn.lnrcc.mshop.bean.mobile.TblWechatAppletUser;
import com.cn.lnrcc.mshop.bean.mobile.TblWechatAppletUserKey;

/**
 * @数据层--微信小程序用户表--中间件
 * @author 包洪利
 * @version 1.0.0 包洪利 2022-07-12 初始版本
 */
public interface TblWechatAppletUserMapper {

    /**
     * @微信小程序用户表-基础查询
     * @param tblWechatAppletUserKey 微信小程序用户表--主键实体
     * @return TblWechatAppletUser 微信小程序用户表
     */
    TblWechatAppletUser selectByPrimaryKey(TblWechatAppletUserKey tblWechatAppletUserKey);

    /**
     * @微信小程序用户表-基础删除
     * @param tblWechatAppletUserKey 微信小程序用户表--主键实体
     * @return int 微信小程序用户表--删除条数
     */
    int deleteByPrimaryKey(TblWechatAppletUserKey tblWechatAppletUserKey);

    /**
     * @微信小程序用户表-基础插入
     * @param tblWechatAppletUser 微信小程序用户表-微信小程序用户表
     * @return int 微信小程序用户表--插入条数
     */
    int insert(TblWechatAppletUser tblWechatAppletUser);

    /**
     * @微信小程序用户表-基础插入-null不更新
     * @param tblWechatAppletUser 微信小程序用户表-微信小程序用户表
     * @return int 微信小程序用户表--插入条数
     */
    int insertSelective(TblWechatAppletUser tblWechatAppletUser);

    /**
     * @微信小程序用户表-基础插入批量
     * @param lstTblWechatAppletUser 微信小程序用户表-微信小程序用户表
     * @return int 微信小程序用户表--插入条数
     */
    int insertBatch(List<TblWechatAppletUser> lstTblWechatAppletUser);

    /**
     * @微信小程序用户表-基础更新-null不更新
     * @param tblWechatAppletUser 微信小程序用户表-微信小程序用户表
     * @return int 微信小程序用户表--更新条数
     */
    int updateByPrimaryKeySelective(TblWechatAppletUser tblWechatAppletUser);

    /**
     * @微信小程序用户表-基础更新
     * @param tblWechatAppletUser 微信小程序用户表-微信小程序用户表
     * @return int 微信小程序用户表--更新条数
     */
    int updateByPrimaryKey(TblWechatAppletUser tblWechatAppletUser);
    
    /**
     * @查询:微信小程序用户表-分组统计查询 
     * @param queryMap 分组查询参数
     * @return list 分组查询结果
     */
    List<Map<String, Object>> selectWechatUserTotalByGroup(Map<String, Object> queryMap);
    
    /**
     * @查询:微信小程序用户表-分组统计查询 
     * @param queryMap 分组查询参数
     * @return list 分组查询结果
     */
    List<Map<String, Object>> selectWechatUserTotalByGroupCondit(Map<String, Object> queryMap);
    
    /**
     * @查询:微信小程序用户表-通过客户经理查询微信用户信息
     * @param queryMap 分组查询参数
     * @return list 分组查询结果
     */
    List<Map<String, Object>> selectWechatUserInfoByCustMng(Map<String, Object> queryMap);
    
    /**
     * @查询:微信小程序用户表-备份查询
     * @param queryMap 查询参数
     * @return TblMarketWechatPush 营销微信推送表
     */
    List<Map<String, Object>> selectBackUpByRow(Map<String, Object> queryMap);
    
    /**
     * @查询:微信小程序用户表-访问日期查询
     * @param queryMap
     * @return
     */
    int selectCountByVisitDate(Map<String, String> queryMap);

    /**
     * @微信小程序用户表-基础更新-null不更新
     * @param tblWechatAppletUser 微信小程序用户表-微信小程序用户表
     * @return int 微信小程序用户表--更新条数
     */
    int updateByPrimaryKeySelectiveBak(TblWechatAppletUser tblWechatAppletUser);

    /**
     * @微信小程序用户表-基础插入批量备份恢复
     * @param lstTblWechatAppletUser 微信小程序用户表-微信小程序用户表
     * @return int 微信小程序用户表--插入条数
     */
    int insertBatchBak(List<TblWechatAppletUser> lstTblWechatAppletUser);

    /**
     * @微信小程序用户表-根据UnionId查询用户信息
     * @param mpParam 
     * @return TblWechatAppletUser 微信小程序用户表
     */
    TblWechatAppletUser selectByUnionId(Map<String, Object> mpParam);
}