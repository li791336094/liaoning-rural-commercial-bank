package com.cn.lnrcc.mshop.dba.mobile.base;

import org.apache.dubbo.config.annotation.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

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
import com.cn.lnrcc.mshop.dba.mobile.MshopDbaMobileCommonService;
import com.cn.lnrcc.mshop.mapper.mobile.*;

/**
 * @金信微金融数据层手机端客户管理基础业务层
 * @author 包洪利
 */
@Service(interfaceClass = MshopDbaMobileCustMngSelectBaseInterface.class, timeout = 120000)
@Component
public class MshopDbaMobileCustMngSelectBaseService extends MshopDbaMobileCommonService implements MshopDbaMobileCustMngSelectBaseInterface {

    private final static Logger logger = LoggerFactory.getLogger(MshopDbaMobileCustMngSelectBaseService.class);

    /** 密钥表 */
    @Autowired
    protected TblSecretMapper tblSecretMapper;

    /** 微信小程序用户日志表 */
    @Autowired
    protected TblWechatAppletUserLogMapper tblWechatAppletUserLogMapper;

    /** 客户经理签到表 */
    @Autowired
    protected TblCustMngSigninMapper tblCustMngSigninMapper;

    /** 微信用户统计表 */
    @Autowired
    protected TblWechatUserTotalMapper tblWechatUserTotalMapper;

    /** 微信消息模板表 */
    @Autowired
    protected TblWechatNewsMouldMapper tblWechatNewsMouldMapper;

    /** 微信小程序用户表 */
    @Autowired
    protected TblWechatAppletUserMapper tblWechatAppletUserMapper;

    /** 微信订阅消息模板表 */
    @Autowired
    protected TblWechatSubscrNewsMouldMapper tblWechatSubscrNewsMouldMapper;

    /** 微信调查问卷表 */
    @Autowired
    protected TblWechatQuestionMapper tblWechatQuestionMapper;

    /**
     * @密钥表-基础查询
     * @param secretKeyId 密钥ID
     * @return TblSecret 密钥表
     * @throws Exception
     */
    public TblSecret selectByPrimaryKeyTblSecretMapper(String secretKeyId) throws Exception {

        return tblSecretMapper.selectByPrimaryKey(secretKeyId);
    }

    /**
     * @微信小程序用户日志表-基础查询
     * @param tblWechatAppletUserLogKey 微信小程序用户日志表--主键实体
     * @return TblWechatAppletUserLog 微信小程序用户日志表
     * @throws Exception
     */
    public TblWechatAppletUserLog selectByPrimaryKeyTblWechatAppletUserLogMapper(TblWechatAppletUserLogKey tblWechatAppletUserLogKey) throws Exception {

        return tblWechatAppletUserLogMapper.selectByPrimaryKey(tblWechatAppletUserLogKey);
    }

    /**
     * @客户经理签到表-基础查询
     * @param custMngId 客户经理ID
     * @return TblCustMngSignin 客户经理签到表
     * @throws Exception
     */
    public TblCustMngSignin selectByPrimaryKeyTblCustMngSigninMapper(String custMngId) throws Exception {

        return tblCustMngSigninMapper.selectByPrimaryKey(custMngId);
    }

    /**
     * @微信用户统计表-基础查询
     * @param totalId 统计ID
     * @return TblWechatUserTotal 微信用户统计表
     * @throws Exception
     */
    public TblWechatUserTotal selectByPrimaryKeyTblWechatUserTotalMapper(String totalId) throws Exception {

        return tblWechatUserTotalMapper.selectByPrimaryKey(totalId);
    }

    /**
     * @微信消息模板表-基础查询
     * @param tblWechatNewsMouldKey 微信消息模板表--主键实体
     * @return TblWechatNewsMould 微信消息模板表
     * @throws Exception
     */
    public TblWechatNewsMould selectByPrimaryKeyTblWechatNewsMouldMapper(TblWechatNewsMouldKey tblWechatNewsMouldKey) throws Exception {

        return tblWechatNewsMouldMapper.selectByPrimaryKey(tblWechatNewsMouldKey);
    }

    /**
     * @微信小程序用户表-基础查询
     * @param tblWechatAppletUserKey 微信小程序用户表--主键实体
     * @return TblWechatAppletUser 微信小程序用户表
     * @throws Exception
     */
    public TblWechatAppletUser selectByPrimaryKeyTblWechatAppletUserMapper(TblWechatAppletUserKey tblWechatAppletUserKey) throws Exception {

        return tblWechatAppletUserMapper.selectByPrimaryKey(tblWechatAppletUserKey);
    }

    /**
     * @微信订阅消息模板表-基础查询
     * @param tblWechatSubscrNewsMouldKey 微信订阅消息模板表--主键实体
     * @return TblWechatSubscrNewsMould 微信订阅消息模板表
     * @throws Exception
     */
    public TblWechatSubscrNewsMould selectByPrimaryKeyTblWechatSubscrNewsMouldMapper(TblWechatSubscrNewsMouldKey tblWechatSubscrNewsMouldKey) throws Exception {

        return tblWechatSubscrNewsMouldMapper.selectByPrimaryKey(tblWechatSubscrNewsMouldKey);
    }

    /**
     * @微信调查问卷表-基础查询
     * @param keyId 主键ID
     * @return TblWechatQuestion 微信调查问卷表
     * @throws Exception
     */
    public TblWechatQuestion selectByPrimaryKeyTblWechatQuestionMapper(String keyId) throws Exception {

        return tblWechatQuestionMapper.selectByPrimaryKey(keyId);
    }


}
