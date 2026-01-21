package com.cn.lnrcc.mshop.mapper.mobile;

import java.util.List;
import java.util.Map;

import com.cn.lnrcc.mshop.bean.mobile.TblParkCodeplateSign;

/**
 * @数据层--停车码牌签约表--中间件
 * @author 包洪利
 * @version 1.0.0 包洪利 2023-01-13 初始版本
 */
public interface TblParkCodeplateSignMapper {

    /**
     * @停车码牌签约表-基础查询
     * @param signId 签约ID
     * @return TblParkCodeplateSign 停车码牌签约表
     */
    TblParkCodeplateSign selectByPrimaryKey(String signId);

    /**
     * @停车码牌签约表-基础删除
     * @param signId 签约ID
     * @return int 停车码牌签约表--删除条数
     */
    int deleteByPrimaryKey(String signId);

    /**
     * @停车码牌签约表-基础插入
     * @param tblParkCodeplateSign 停车码牌签约表-停车码牌签约表
     * @return int 停车码牌签约表--插入条数
     */
    int insert(TblParkCodeplateSign tblParkCodeplateSign);

    /**
     * @停车码牌签约表-基础插入-null不更新
     * @param tblParkCodeplateSign 停车码牌签约表-停车码牌签约表
     * @return int 停车码牌签约表--插入条数
     */
    int insertSelective(TblParkCodeplateSign tblParkCodeplateSign);

    /**
     * @停车码牌签约表-基础插入批量
     * @param lstTblParkCodeplateSign 停车码牌签约表-停车码牌签约表
     * @return int 停车码牌签约表--插入条数
     */
    int insertBatch(List<TblParkCodeplateSign> lstTblParkCodeplateSign);

    /**
     * @停车码牌签约表-基础更新-null不更新
     * @param tblParkCodeplateSign 停车码牌签约表-停车码牌签约表
     * @return int 停车码牌签约表--更新条数
     */
    int updateByPrimaryKeySelective(TblParkCodeplateSign tblParkCodeplateSign);

    /**
     * @停车码牌签约表-基础更新
     * @param tblParkCodeplateSign 停车码牌签约表-停车码牌签约表
     * @return int 停车码牌签约表--更新条数
     */
    int updateByPrimaryKey(TblParkCodeplateSign tblParkCodeplateSign);
    /**
     * @停车码牌签约表-使用列表查询
     * @param wechatAppId 微信AppId
     * @param wechatOpenId 微信OPENID
     * @return List 停车码牌签约列表
     */
    List<TblParkCodeplateSign> getVehicleMasterParkCodeplateList(String wechatAppId, String wechatOpenId);
}