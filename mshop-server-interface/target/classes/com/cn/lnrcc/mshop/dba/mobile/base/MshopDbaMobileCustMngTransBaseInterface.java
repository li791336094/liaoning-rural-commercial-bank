package com.cn.lnrcc.mshop.dba.mobile.base;

import com.cn.lnrcc.mshop.bean.mobile.TblCustMngSignin;
import com.cn.lnrcc.mshop.bean.mobile.TblSecret;
import com.cn.lnrcc.mshop.bean.mobile.TblWechatAppletUser;
import com.cn.lnrcc.mshop.bean.mobile.TblWechatAppletUserKey;
import com.cn.lnrcc.mshop.bean.mobile.TblWechatAppletUserLog;
import com.cn.lnrcc.mshop.bean.mobile.TblWechatAppletUserLogKey;
import com.cn.lnrcc.mshop.bean.mobile.TblWechatNewsMould;
import com.cn.lnrcc.mshop.bean.mobile.TblWechatNewsMouldKey;
import com.cn.lnrcc.mshop.bean.mobile.TblWechatQuestion;
import com.cn.lnrcc.mshop.bean.mobile.TblWechatSubscrNewsMould;
import com.cn.lnrcc.mshop.bean.mobile.TblWechatSubscrNewsMouldKey;
import com.cn.lnrcc.mshop.bean.mobile.TblWechatUserTotal;
import java.util.List;

/**
 * @金信微金融数据层手机端客户管理事务基础接口
 * @author 包洪利
 */
public interface MshopDbaMobileCustMngTransBaseInterface {

    /**
     * @密钥表-基础删除
     * @param secretKeyId 密钥ID
     * @return int 密钥表--删除条数
     * @throws Exception
     */
    public int deleteByPrimaryKeyTblSecretMapper(String secretKeyId) throws Exception;

    /**
     * @密钥表-基础插入
     * @param tblSecret 密钥表-密钥表
     * @return int 密钥表--插入条数
     * @throws Exception
     */
    public int insertTblSecretMapper(TblSecret tblSecret) throws Exception;

    /**
     * @密钥表-基础插入-null不更新
     * @param tblSecret 密钥表-密钥表
     * @return int 密钥表--插入条数
     * @throws Exception
     */
    public int insertSelectiveTblSecretMapper(TblSecret tblSecret) throws Exception;

    /**
     * @密钥表-基础插入批量
     * @param lstTblSecret 密钥表-密钥表
     * @return int 密钥表--插入条数
     * @throws Exception
     */
    public int insertBatchTblSecretMapper(List<TblSecret> lstTblSecret) throws Exception;

    /**
     * @密钥表-基础更新-null不更新
     * @param tblSecret 密钥表-密钥表
     * @return int 密钥表--更新条数
     * @throws Exception
     */
    public int updateByPrimaryKeySelectiveTblSecretMapper(TblSecret tblSecret) throws Exception;

    /**
     * @密钥表-基础更新
     * @param tblSecret 密钥表-密钥表
     * @return int 密钥表--更新条数
     * @throws Exception
     */
    public int updateByPrimaryKeyTblSecretMapper(TblSecret tblSecret) throws Exception;

    /**
     * @微信小程序用户日志表-基础删除
     * @param tblWechatAppletUserLogKey 微信小程序用户日志表--主键实体
     * @return int 微信小程序用户日志表--删除条数
     * @throws Exception
     */
    public int deleteByPrimaryKeyTblWechatAppletUserLogMapper(TblWechatAppletUserLogKey tblWechatAppletUserLogKey) throws Exception;

    /**
     * @微信小程序用户日志表-基础插入
     * @param tblWechatAppletUserLog 微信小程序用户日志表-微信小程序用户日志表
     * @return int 微信小程序用户日志表--插入条数
     * @throws Exception
     */
    public int insertTblWechatAppletUserLogMapper(TblWechatAppletUserLog tblWechatAppletUserLog) throws Exception;

    /**
     * @微信小程序用户日志表-基础插入-null不更新
     * @param tblWechatAppletUserLog 微信小程序用户日志表-微信小程序用户日志表
     * @return int 微信小程序用户日志表--插入条数
     * @throws Exception
     */
    public int insertSelectiveTblWechatAppletUserLogMapper(TblWechatAppletUserLog tblWechatAppletUserLog) throws Exception;

    /**
     * @微信小程序用户日志表-基础插入批量
     * @param lstTblWechatAppletUserLog 微信小程序用户日志表-微信小程序用户日志表
     * @return int 微信小程序用户日志表--插入条数
     * @throws Exception
     */
    public int insertBatchTblWechatAppletUserLogMapper(List<TblWechatAppletUserLog> lstTblWechatAppletUserLog) throws Exception;

    /**
     * @微信小程序用户日志表-基础更新-null不更新
     * @param tblWechatAppletUserLog 微信小程序用户日志表-微信小程序用户日志表
     * @return int 微信小程序用户日志表--更新条数
     * @throws Exception
     */
    public int updateByPrimaryKeySelectiveTblWechatAppletUserLogMapper(TblWechatAppletUserLog tblWechatAppletUserLog) throws Exception;

    /**
     * @微信小程序用户日志表-基础更新
     * @param tblWechatAppletUserLog 微信小程序用户日志表-微信小程序用户日志表
     * @return int 微信小程序用户日志表--更新条数
     * @throws Exception
     */
    public int updateByPrimaryKeyTblWechatAppletUserLogMapper(TblWechatAppletUserLog tblWechatAppletUserLog) throws Exception;

    /**
     * @客户经理签到表-基础删除
     * @param custMngId 客户经理ID
     * @return int 客户经理签到表--删除条数
     * @throws Exception
     */
    public int deleteByPrimaryKeyTblCustMngSigninMapper(String custMngId) throws Exception;

    /**
     * @客户经理签到表-基础插入
     * @param tblCustMngSignin 客户经理签到表-客户经理签到表
     * @return int 客户经理签到表--插入条数
     * @throws Exception
     */
    public int insertTblCustMngSigninMapper(TblCustMngSignin tblCustMngSignin) throws Exception;

    /**
     * @客户经理签到表-基础插入-null不更新
     * @param tblCustMngSignin 客户经理签到表-客户经理签到表
     * @return int 客户经理签到表--插入条数
     * @throws Exception
     */
    public int insertSelectiveTblCustMngSigninMapper(TblCustMngSignin tblCustMngSignin) throws Exception;

    /**
     * @客户经理签到表-基础插入批量
     * @param lstTblCustMngSignin 客户经理签到表-客户经理签到表
     * @return int 客户经理签到表--插入条数
     * @throws Exception
     */
    public int insertBatchTblCustMngSigninMapper(List<TblCustMngSignin> lstTblCustMngSignin) throws Exception;

    /**
     * @客户经理签到表-基础更新-null不更新
     * @param tblCustMngSignin 客户经理签到表-客户经理签到表
     * @return int 客户经理签到表--更新条数
     * @throws Exception
     */
    public int updateByPrimaryKeySelectiveTblCustMngSigninMapper(TblCustMngSignin tblCustMngSignin) throws Exception;

    /**
     * @客户经理签到表-基础更新
     * @param tblCustMngSignin 客户经理签到表-客户经理签到表
     * @return int 客户经理签到表--更新条数
     * @throws Exception
     */
    public int updateByPrimaryKeyTblCustMngSigninMapper(TblCustMngSignin tblCustMngSignin) throws Exception;

    /**
     * @微信用户统计表-基础删除
     * @param totalId 统计ID
     * @return int 微信用户统计表--删除条数
     * @throws Exception
     */
    public int deleteByPrimaryKeyTblWechatUserTotalMapper(String totalId) throws Exception;

    /**
     * @微信用户统计表-基础插入
     * @param tblWechatUserTotal 微信用户统计表-微信用户统计表
     * @return int 微信用户统计表--插入条数
     * @throws Exception
     */
    public int insertTblWechatUserTotalMapper(TblWechatUserTotal tblWechatUserTotal) throws Exception;

    /**
     * @微信用户统计表-基础插入-null不更新
     * @param tblWechatUserTotal 微信用户统计表-微信用户统计表
     * @return int 微信用户统计表--插入条数
     * @throws Exception
     */
    public int insertSelectiveTblWechatUserTotalMapper(TblWechatUserTotal tblWechatUserTotal) throws Exception;

    /**
     * @微信用户统计表-基础插入批量
     * @param lstTblWechatUserTotal 微信用户统计表-微信用户统计表
     * @return int 微信用户统计表--插入条数
     * @throws Exception
     */
    public int insertBatchTblWechatUserTotalMapper(List<TblWechatUserTotal> lstTblWechatUserTotal) throws Exception;

    /**
     * @微信用户统计表-基础更新-null不更新
     * @param tblWechatUserTotal 微信用户统计表-微信用户统计表
     * @return int 微信用户统计表--更新条数
     * @throws Exception
     */
    public int updateByPrimaryKeySelectiveTblWechatUserTotalMapper(TblWechatUserTotal tblWechatUserTotal) throws Exception;

    /**
     * @微信用户统计表-基础更新
     * @param tblWechatUserTotal 微信用户统计表-微信用户统计表
     * @return int 微信用户统计表--更新条数
     * @throws Exception
     */
    public int updateByPrimaryKeyTblWechatUserTotalMapper(TblWechatUserTotal tblWechatUserTotal) throws Exception;

    /**
     * @微信消息模板表-基础删除
     * @param tblWechatNewsMouldKey 微信消息模板表--主键实体
     * @return int 微信消息模板表--删除条数
     * @throws Exception
     */
    public int deleteByPrimaryKeyTblWechatNewsMouldMapper(TblWechatNewsMouldKey tblWechatNewsMouldKey) throws Exception;

    /**
     * @微信消息模板表-基础插入
     * @param tblWechatNewsMould 微信消息模板表-微信消息模板表
     * @return int 微信消息模板表--插入条数
     * @throws Exception
     */
    public int insertTblWechatNewsMouldMapper(TblWechatNewsMould tblWechatNewsMould) throws Exception;

    /**
     * @微信消息模板表-基础插入-null不更新
     * @param tblWechatNewsMould 微信消息模板表-微信消息模板表
     * @return int 微信消息模板表--插入条数
     * @throws Exception
     */
    public int insertSelectiveTblWechatNewsMouldMapper(TblWechatNewsMould tblWechatNewsMould) throws Exception;

    /**
     * @微信消息模板表-基础插入批量
     * @param lstTblWechatNewsMould 微信消息模板表-微信消息模板表
     * @return int 微信消息模板表--插入条数
     * @throws Exception
     */
    public int insertBatchTblWechatNewsMouldMapper(List<TblWechatNewsMould> lstTblWechatNewsMould) throws Exception;

    /**
     * @微信消息模板表-基础更新-null不更新
     * @param tblWechatNewsMould 微信消息模板表-微信消息模板表
     * @return int 微信消息模板表--更新条数
     * @throws Exception
     */
    public int updateByPrimaryKeySelectiveTblWechatNewsMouldMapper(TblWechatNewsMould tblWechatNewsMould) throws Exception;

    /**
     * @微信消息模板表-基础更新
     * @param tblWechatNewsMould 微信消息模板表-微信消息模板表
     * @return int 微信消息模板表--更新条数
     * @throws Exception
     */
    public int updateByPrimaryKeyTblWechatNewsMouldMapper(TblWechatNewsMould tblWechatNewsMould) throws Exception;

    /**
     * @微信小程序用户表-基础删除
     * @param tblWechatAppletUserKey 微信小程序用户表--主键实体
     * @return int 微信小程序用户表--删除条数
     * @throws Exception
     */
    public int deleteByPrimaryKeyTblWechatAppletUserMapper(TblWechatAppletUserKey tblWechatAppletUserKey) throws Exception;

    /**
     * @微信小程序用户表-基础插入
     * @param tblWechatAppletUser 微信小程序用户表-微信小程序用户表
     * @return int 微信小程序用户表--插入条数
     * @throws Exception
     */
    public int insertTblWechatAppletUserMapper(TblWechatAppletUser tblWechatAppletUser) throws Exception;

    /**
     * @微信小程序用户表-基础插入-null不更新
     * @param tblWechatAppletUser 微信小程序用户表-微信小程序用户表
     * @return int 微信小程序用户表--插入条数
     * @throws Exception
     */
    public int insertSelectiveTblWechatAppletUserMapper(TblWechatAppletUser tblWechatAppletUser) throws Exception;

    /**
     * @微信小程序用户表-基础插入批量
     * @param lstTblWechatAppletUser 微信小程序用户表-微信小程序用户表
     * @return int 微信小程序用户表--插入条数
     * @throws Exception
     */
    public int insertBatchTblWechatAppletUserMapper(List<TblWechatAppletUser> lstTblWechatAppletUser) throws Exception;

    /**
     * @微信小程序用户表-基础更新-null不更新
     * @param tblWechatAppletUser 微信小程序用户表-微信小程序用户表
     * @return int 微信小程序用户表--更新条数
     * @throws Exception
     */
    public int updateByPrimaryKeySelectiveTblWechatAppletUserMapper(TblWechatAppletUser tblWechatAppletUser) throws Exception;

    /**
     * @微信小程序用户表-基础更新
     * @param tblWechatAppletUser 微信小程序用户表-微信小程序用户表
     * @return int 微信小程序用户表--更新条数
     * @throws Exception
     */
    public int updateByPrimaryKeyTblWechatAppletUserMapper(TblWechatAppletUser tblWechatAppletUser) throws Exception;

    /**
     * @微信订阅消息模板表-基础删除
     * @param tblWechatSubscrNewsMouldKey 微信订阅消息模板表--主键实体
     * @return int 微信订阅消息模板表--删除条数
     * @throws Exception
     */
    public int deleteByPrimaryKeyTblWechatSubscrNewsMouldMapper(TblWechatSubscrNewsMouldKey tblWechatSubscrNewsMouldKey) throws Exception;

    /**
     * @微信订阅消息模板表-基础插入
     * @param tblWechatSubscrNewsMould 微信订阅消息模板表-微信订阅消息模板表
     * @return int 微信订阅消息模板表--插入条数
     * @throws Exception
     */
    public int insertTblWechatSubscrNewsMouldMapper(TblWechatSubscrNewsMould tblWechatSubscrNewsMould) throws Exception;

    /**
     * @微信订阅消息模板表-基础插入-null不更新
     * @param tblWechatSubscrNewsMould 微信订阅消息模板表-微信订阅消息模板表
     * @return int 微信订阅消息模板表--插入条数
     * @throws Exception
     */
    public int insertSelectiveTblWechatSubscrNewsMouldMapper(TblWechatSubscrNewsMould tblWechatSubscrNewsMould) throws Exception;

    /**
     * @微信订阅消息模板表-基础插入批量
     * @param lstTblWechatSubscrNewsMould 微信订阅消息模板表-微信订阅消息模板表
     * @return int 微信订阅消息模板表--插入条数
     * @throws Exception
     */
    public int insertBatchTblWechatSubscrNewsMouldMapper(List<TblWechatSubscrNewsMould> lstTblWechatSubscrNewsMould) throws Exception;

    /**
     * @微信订阅消息模板表-基础更新-null不更新
     * @param tblWechatSubscrNewsMould 微信订阅消息模板表-微信订阅消息模板表
     * @return int 微信订阅消息模板表--更新条数
     * @throws Exception
     */
    public int updateByPrimaryKeySelectiveTblWechatSubscrNewsMouldMapper(TblWechatSubscrNewsMould tblWechatSubscrNewsMould) throws Exception;

    /**
     * @微信订阅消息模板表-基础更新
     * @param tblWechatSubscrNewsMould 微信订阅消息模板表-微信订阅消息模板表
     * @return int 微信订阅消息模板表--更新条数
     * @throws Exception
     */
    public int updateByPrimaryKeyTblWechatSubscrNewsMouldMapper(TblWechatSubscrNewsMould tblWechatSubscrNewsMould) throws Exception;

    /**
     * @微信调查问卷表-基础删除
     * @param keyId 主键ID
     * @return int 微信调查问卷表--删除条数
     * @throws Exception
     */
    public int deleteByPrimaryKeyTblWechatQuestionMapper(String keyId) throws Exception;

    /**
     * @微信调查问卷表-基础插入
     * @param tblWechatQuestion 微信调查问卷表-微信调查问卷表
     * @return int 微信调查问卷表--插入条数
     * @throws Exception
     */
    public int insertTblWechatQuestionMapper(TblWechatQuestion tblWechatQuestion) throws Exception;

    /**
     * @微信调查问卷表-基础插入-null不更新
     * @param tblWechatQuestion 微信调查问卷表-微信调查问卷表
     * @return int 微信调查问卷表--插入条数
     * @throws Exception
     */
    public int insertSelectiveTblWechatQuestionMapper(TblWechatQuestion tblWechatQuestion) throws Exception;

    /**
     * @微信调查问卷表-基础插入批量
     * @param lstTblWechatQuestion 微信调查问卷表-微信调查问卷表
     * @return int 微信调查问卷表--插入条数
     * @throws Exception
     */
    public int insertBatchTblWechatQuestionMapper(List<TblWechatQuestion> lstTblWechatQuestion) throws Exception;

    /**
     * @微信调查问卷表-基础更新-null不更新
     * @param tblWechatQuestion 微信调查问卷表-微信调查问卷表
     * @return int 微信调查问卷表--更新条数
     * @throws Exception
     */
    public int updateByPrimaryKeySelectiveTblWechatQuestionMapper(TblWechatQuestion tblWechatQuestion) throws Exception;

    /**
     * @微信调查问卷表-基础更新
     * @param tblWechatQuestion 微信调查问卷表-微信调查问卷表
     * @return int 微信调查问卷表--更新条数
     * @throws Exception
     */
    public int updateByPrimaryKeyTblWechatQuestionMapper(TblWechatQuestion tblWechatQuestion) throws Exception;

}
