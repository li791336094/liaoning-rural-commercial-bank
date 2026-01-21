package com.cn.lnrcc.mshop.mapper.mobile;

import java.util.List;
import java.util.Map;

import com.cn.lnrcc.mshop.bean.mobile.TblWechatSubscrNewsMouldKey;
import com.cn.lnrcc.mshop.bean.mobile.TblWechatSubscrNewsMould;

/**
 * @数据层--微信订阅消息模板表--中间件
 * @author 包洪利
 * @version 1.0.0 包洪利 2022-08-29 初始版本
 */
public interface TblWechatSubscrNewsMouldMapper {

    /**
     * @微信订阅消息模板表-基础查询
     * @param tblWechatSubscrNewsMouldKey 微信订阅消息模板表--主键实体
     * @return TblWechatSubscrNewsMould 微信订阅消息模板表
     */
    TblWechatSubscrNewsMould selectByPrimaryKey(TblWechatSubscrNewsMouldKey tblWechatSubscrNewsMouldKey);

    /**
     * @微信订阅消息模板表-基础删除
     * @param tblWechatSubscrNewsMouldKey 微信订阅消息模板表--主键实体
     * @return int 微信订阅消息模板表--删除条数
     */
    int deleteByPrimaryKey(TblWechatSubscrNewsMouldKey tblWechatSubscrNewsMouldKey);

    /**
     * @微信订阅消息模板表-基础插入
     * @param tblWechatSubscrNewsMould 微信订阅消息模板表-微信订阅消息模板表
     * @return int 微信订阅消息模板表--插入条数
     */
    int insert(TblWechatSubscrNewsMould tblWechatSubscrNewsMould);

    /**
     * @微信订阅消息模板表-基础插入-null不更新
     * @param tblWechatSubscrNewsMould 微信订阅消息模板表-微信订阅消息模板表
     * @return int 微信订阅消息模板表--插入条数
     */
    int insertSelective(TblWechatSubscrNewsMould tblWechatSubscrNewsMould);

    /**
     * @微信订阅消息模板表-基础插入批量
     * @param lstTblWechatSubscrNewsMould 微信订阅消息模板表-微信订阅消息模板表
     * @return int 微信订阅消息模板表--插入条数
     */
    int insertBatch(List<TblWechatSubscrNewsMould> lstTblWechatSubscrNewsMould);

    /**
     * @微信订阅消息模板表-基础更新-null不更新
     * @param tblWechatSubscrNewsMould 微信订阅消息模板表-微信订阅消息模板表
     * @return int 微信订阅消息模板表--更新条数
     */
    int updateByPrimaryKeySelective(TblWechatSubscrNewsMould tblWechatSubscrNewsMould);

    /**
     * @微信订阅消息模板表-基础更新
     * @param tblWechatSubscrNewsMould 微信订阅消息模板表-微信订阅消息模板表
     * @return int 微信订阅消息模板表--更新条数
     */
    int updateByPrimaryKey(TblWechatSubscrNewsMould tblWechatSubscrNewsMould);
    
    /**
     * @查询:微信订阅消息模板表-订阅消息模板信息
     * @param queryMap 分组查询参数
     * @return list 分组查询结果
     */
    List<Map<String, Object>> selectSubscrNewsMouldInfoByAppId(Map<String, Object> queryMap);
}