package com.cn.lnrcc.mshop.mapper.mobile;

import java.util.List;
import com.cn.lnrcc.mshop.bean.mobile.TblWechatQuestion;
import java.util.Map;

/**
 * @数据层--微信调查问卷表--中间件
 * @author 包洪利
 * @version 1.0.0 包洪利 2025-03-19 初始版本
 */
public interface TblWechatQuestionMapper {

    /**
     * @微信调查问卷表-基础查询
     * @param keyId 主键ID
     * @return TblWechatQuestion 微信调查问卷表
     */
    TblWechatQuestion selectByPrimaryKey(String keyId);

    /**
     * @微信调查问卷表-基础删除
     * @param keyId 主键ID
     * @return int 微信调查问卷表--删除条数
     */
    int deleteByPrimaryKey(String keyId);

    /**
     * @微信调查问卷表-基础插入
     * @param tblWechatQuestion 微信调查问卷表-微信调查问卷表
     * @return int 微信调查问卷表--插入条数
     */
    int insert(TblWechatQuestion tblWechatQuestion);

    /**
     * @微信调查问卷表-基础插入-null不更新
     * @param tblWechatQuestion 微信调查问卷表-微信调查问卷表
     * @return int 微信调查问卷表--插入条数
     */
    int insertSelective(TblWechatQuestion tblWechatQuestion);

    /**
     * @微信调查问卷表-基础插入批量
     * @param lstTblWechatQuestion 微信调查问卷表-微信调查问卷表
     * @return int 微信调查问卷表--插入条数
     */
    int insertBatch(List<TblWechatQuestion> lstTblWechatQuestion);

    /**
     * @微信调查问卷表-基础更新-null不更新
     * @param tblWechatQuestion 微信调查问卷表-微信调查问卷表
     * @return int 微信调查问卷表--更新条数
     */
    int updateByPrimaryKeySelective(TblWechatQuestion tblWechatQuestion);

    /**
     * @微信调查问卷表-基础更新
     * @param tblWechatQuestion 微信调查问卷表-微信调查问卷表
     * @return int 微信调查问卷表--更新条数
     */
    int updateByPrimaryKey(TblWechatQuestion tblWechatQuestion);

    /**
     * @微信调查问卷表-基础查询
     * @param wechatOpenId 客户openId
     * @return TblWechatQuestion 微信调查问卷表
     */
    TblWechatQuestion selectByOpenId(String wechatOpenId);

    /**
     * @微信调查问卷表-基础查询
     * @param phone phone
     * @return TblWechatQuestion 微信调查问卷表
     */
    TblWechatQuestion selectByPhone(String phone);

}