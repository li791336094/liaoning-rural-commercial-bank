package com.cn.lnrcc.mshop.mapper.mobile;

import java.util.List;
import java.util.Map;

import com.cn.lnrcc.mshop.bean.mobile.TblWechatNewsMouldKey;
import com.cn.lnrcc.mshop.bean.mobile.TblWechatNewsMould;

/**
 * @数据层--微信消息模板表--中间件
 * @author 包洪利
 * @version 1.0.0 包洪利 2022-08-29 初始版本
 */
public interface TblWechatNewsMouldMapper {

    /**
     * @微信消息模板表-基础查询
     * @param tblWechatNewsMouldKey 微信消息模板表--主键实体
     * @return TblWechatNewsMould 微信消息模板表
     */
    TblWechatNewsMould selectByPrimaryKey(TblWechatNewsMouldKey tblWechatNewsMouldKey);

    /**
     * @微信消息模板表-基础删除
     * @param tblWechatNewsMouldKey 微信消息模板表--主键实体
     * @return int 微信消息模板表--删除条数
     */
    int deleteByPrimaryKey(TblWechatNewsMouldKey tblWechatNewsMouldKey);

    /**
     * @微信消息模板表-基础插入
     * @param tblWechatNewsMould 微信消息模板表-微信消息模板表
     * @return int 微信消息模板表--插入条数
     */
    int insert(TblWechatNewsMould tblWechatNewsMould);

    /**
     * @微信消息模板表-基础插入-null不更新
     * @param tblWechatNewsMould 微信消息模板表-微信消息模板表
     * @return int 微信消息模板表--插入条数
     */
    int insertSelective(TblWechatNewsMould tblWechatNewsMould);

    /**
     * @微信消息模板表-基础插入批量
     * @param lstTblWechatNewsMould 微信消息模板表-微信消息模板表
     * @return int 微信消息模板表--插入条数
     */
    int insertBatch(List<TblWechatNewsMould> lstTblWechatNewsMould);

    /**
     * @微信消息模板表-基础更新-null不更新
     * @param tblWechatNewsMould 微信消息模板表-微信消息模板表
     * @return int 微信消息模板表--更新条数
     */
    int updateByPrimaryKeySelective(TblWechatNewsMould tblWechatNewsMould);

    /**
     * @微信消息模板表-基础更新
     * @param tblWechatNewsMould 微信消息模板表-微信消息模板表
     * @return int 微信消息模板表--更新条数
     */
    int updateByPrimaryKey(TblWechatNewsMould tblWechatNewsMould);
    
    /**
     * @查询:微信消息模板表-消息模板信息
     * @param wechatAppId 微信APPID
     * @return list 分组查询结果
     */
    List<Map<String, Object>> selectNewsMouldInfoByAppId(String wechatAppId);

    /**
     * @查询:微信消息模板表-通过微信模板ID查询模板信息
     * @param queryMap
     * @return TblWechatNewsMould 微信消息模板表
     */
    List<TblWechatNewsMould> selectMouldInfoByWechatMouldId(Map<String, Object> queryMap);
}