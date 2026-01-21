package com.cn.lnrcc.mshop.mapper.mobile;

import java.util.List;
import com.cn.lnrcc.mshop.bean.mobile.TblSecret;

/**
 * @数据层--密钥表--中间件
 * @author 包洪利
 * @version 1.0.0 包洪利 2022-06-24 初始版本
 */
public interface TblSecretMapper {

    /**
     * @密钥表-基础查询
     * @param secretKeyId 密钥ID
     * @return TblSecret 密钥表
     */
    TblSecret selectByPrimaryKey(String secretKeyId);

    /**
     * @密钥表-基础删除
     * @param secretKeyId 密钥ID
     * @return int 密钥表--删除条数
     */
    int deleteByPrimaryKey(String secretKeyId);

    /**
     * @密钥表-基础插入
     * @param tblSecret 密钥表-密钥表
     * @return int 密钥表--插入条数
     */
    int insert(TblSecret tblSecret);

    /**
     * @密钥表-基础插入-null不更新
     * @param tblSecret 密钥表-密钥表
     * @return int 密钥表--插入条数
     */
    int insertSelective(TblSecret tblSecret);

    /**
     * @密钥表-基础插入批量
     * @param lstTblSecret 密钥表-密钥表
     * @return int 密钥表--插入条数
     */
    int insertBatch(List<TblSecret> lstTblSecret);

    /**
     * @密钥表-基础更新-null不更新
     * @param tblSecret 密钥表-密钥表
     * @return int 密钥表--更新条数
     */
    int updateByPrimaryKeySelective(TblSecret tblSecret);

    /**
     * @密钥表-基础更新
     * @param tblSecret 密钥表-密钥表
     * @return int 密钥表--更新条数
     */
    int updateByPrimaryKey(TblSecret tblSecret);
}