package com.cn.lnrcc.mshop.mapper.mobile;

import java.util.List;
import com.cn.lnrcc.mshop.bean.mobile.TblWechatAppletUserLogKey;
import com.cn.lnrcc.mshop.bean.mobile.TblWechatAppletUserLog;

/**
 * @数据层--微信小程序用户日志表--中间件
 * @author 包洪利
 * @version 1.0.0 包洪利 2022-08-10 初始版本
 */
public interface TblWechatAppletUserLogMapper {

    /**
     * @微信小程序用户日志表-基础查询
     * @param tblWechatAppletUserLogKey 微信小程序用户日志表--主键实体
     * @return TblWechatAppletUserLog 微信小程序用户日志表
     */
    TblWechatAppletUserLog selectByPrimaryKey(TblWechatAppletUserLogKey tblWechatAppletUserLogKey);

    /**
     * @微信小程序用户日志表-基础删除
     * @param tblWechatAppletUserLogKey 微信小程序用户日志表--主键实体
     * @return int 微信小程序用户日志表--删除条数
     */
    int deleteByPrimaryKey(TblWechatAppletUserLogKey tblWechatAppletUserLogKey);

    /**
     * @微信小程序用户日志表-基础插入
     * @param tblWechatAppletUserLog 微信小程序用户日志表-微信小程序用户日志表
     * @return int 微信小程序用户日志表--插入条数
     */
    int insert(TblWechatAppletUserLog tblWechatAppletUserLog);

    /**
     * @微信小程序用户日志表-基础插入-null不更新
     * @param tblWechatAppletUserLog 微信小程序用户日志表-微信小程序用户日志表
     * @return int 微信小程序用户日志表--插入条数
     */
    int insertSelective(TblWechatAppletUserLog tblWechatAppletUserLog);

    /**
     * @微信小程序用户日志表-基础插入批量
     * @param lstTblWechatAppletUserLog 微信小程序用户日志表-微信小程序用户日志表
     * @return int 微信小程序用户日志表--插入条数
     */
    int insertBatch(List<TblWechatAppletUserLog> lstTblWechatAppletUserLog);

    /**
     * @微信小程序用户日志表-基础更新-null不更新
     * @param tblWechatAppletUserLog 微信小程序用户日志表-微信小程序用户日志表
     * @return int 微信小程序用户日志表--更新条数
     */
    int updateByPrimaryKeySelective(TblWechatAppletUserLog tblWechatAppletUserLog);

    /**
     * @微信小程序用户日志表-基础更新
     * @param tblWechatAppletUserLog 微信小程序用户日志表-微信小程序用户日志表
     * @return int 微信小程序用户日志表--更新条数
     */
    int updateByPrimaryKey(TblWechatAppletUserLog tblWechatAppletUserLog);
}