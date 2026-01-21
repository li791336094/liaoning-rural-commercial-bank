package com.cn.lnrcc.mshop.mapper.mobile;

import java.util.List;
import java.util.Map;

import com.cn.lnrcc.mshop.bean.mobile.TblQrcodeJumpParam;

/**
 * @数据层--二维码跳转参数表--中间件
 * @author 包洪利
 * @version 1.0.0 包洪利 2022-09-29 初始版本
 */
public interface TblQrcodeJumpParamMapper {

    /**
     * @二维码跳转参数表-基础查询
     * @param jumpId 跳转ID
     * @return TblQrcodeJumpParam 二维码跳转参数表
     */
    TblQrcodeJumpParam selectByPrimaryKey(String jumpId);

    /**
     * @二维码跳转参数表-基础删除
     * @param jumpId 跳转ID
     * @return int 二维码跳转参数表--删除条数
     */
    int deleteByPrimaryKey(String jumpId);

    /**
     * @二维码跳转参数表-基础插入
     * @param tblQrcodeJumpParam 二维码跳转参数表-二维码跳转参数表
     * @return int 二维码跳转参数表--插入条数
     */
    int insert(TblQrcodeJumpParam tblQrcodeJumpParam);

    /**
     * @二维码跳转参数表-基础插入-null不更新
     * @param tblQrcodeJumpParam 二维码跳转参数表-二维码跳转参数表
     * @return int 二维码跳转参数表--插入条数
     */
    int insertSelective(TblQrcodeJumpParam tblQrcodeJumpParam);

    /**
     * @二维码跳转参数表-基础插入批量
     * @param lstTblQrcodeJumpParam 二维码跳转参数表-二维码跳转参数表
     * @return int 二维码跳转参数表--插入条数
     */
    int insertBatch(List<TblQrcodeJumpParam> lstTblQrcodeJumpParam);

    /**
     * @二维码跳转参数表-基础更新-null不更新
     * @param tblQrcodeJumpParam 二维码跳转参数表-二维码跳转参数表
     * @return int 二维码跳转参数表--更新条数
     */
    int updateByPrimaryKeySelective(TblQrcodeJumpParam tblQrcodeJumpParam);

    /**
     * @二维码跳转参数表-基础更新
     * @param tblQrcodeJumpParam 二维码跳转参数表-二维码跳转参数表
     * @return int 二维码跳转参数表--更新条数
     */
    int updateByPrimaryKey(TblQrcodeJumpParam tblQrcodeJumpParam);

    /**
     * @二维码跳转参数表-查询营销二维码类别列表
     * @param mpParam 查询参数
     * @return 营销二维码类别列表
     */
    List<Map<String, Object>> selectMarketQRCodeTypeList(Map<String, Object> mpParam);

    /**
     * @查询:二维码跳转参数表-通过跳转组查询营销二维码类别列表
     * @param mpParam 查询参数
     * @return 营销二维码类别列表
     */
    List<Map<String, Object>> selectMarketQRCodeTypeListByJumpGroup(Map<String, Object> mpParam);
}