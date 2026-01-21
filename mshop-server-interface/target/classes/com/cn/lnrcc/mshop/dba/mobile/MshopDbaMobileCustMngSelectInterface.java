package com.cn.lnrcc.mshop.dba.mobile;

import java.util.Map;

import com.cn.lnrcc.mshop.bean.mobile.TblWechatAppletUser;
import com.cn.lnrcc.mshop.bean.mobile.TblWechatQuestion;
import com.cn.lnrcc.mshop.dba.mobile.base.*;

/**
 * @金信微金融数据层手机端客户管理接口
 * @author 包洪利
 */
public interface MshopDbaMobileCustMngSelectInterface extends MshopDbaMobileCustMngSelectBaseInterface {

//    /** 金信微金融数据层手机端客户管理接口 */
//    @Reference(timeout = 120000)
//    private MshopDbaMobileCustMngSelectInterface mshopDbaMobileCustMngSelectInterface;

	/**
	 * @获取用户统计信息
	 * @param totalDate 统计日期
	 * @param wechatAppId 微信小程序ID
	 * @param artifOrg 法人机构
	 * @param outletsOrg 网点机构
	 * @param custMngId 客户经理ID
	 * @return
	 * @throws Exception
	 */
	public Map<String, Object> getUserTotalInfo(String totalDate, String wechatAppId, String artifOrg, String outletsOrg, String custMngId) throws Exception;

	/**
	 * @获取客户订阅消息模板信息
	 * @param wechatAppId 微信小程序ID
	 * @param wechatOpenId 客户经理ID
	 * @param newsMouldType 法人机构
	 * @param newsMouldServiceType 网点机构
	 * @return
	 * @throws Exception
	 */
	public Map<String, Object> getCustSubscrNewsMouldInfo(String wechatAppId, String wechatOpenId,
			String newsMouldType, String newsMouldServiceType) throws Exception;

	/**
	 * @获取客户订阅消息模板详情
	 * @param wechatAppId 微信小程序ID
	 * @param wechatOpenId 客户经理ID
	 * @param newsMouldId 消息模板ID
	 * @return
	 * @throws Exception
	 */
	public Map<String, Object> getCustSubscrNewsMouldDetails(String wechatAppId, String wechatOpenId, String newsMouldId) throws Exception;

	/**
	 * @根据网点机构获取客户经理签到信息
	 * @param outletsOrg 网点机构
	 * @return
	 * @throws Exception
	 */
	public Map<String, Object> getCustMngSigninInfo(String outletsOrg) throws Exception;

	/**
	 * 备份-微信小程序用户表备份
	 * @author jiang66
	 * @version v1.0 2022-10-13
	 * @param bakDate 要备份的数据日期
	 * @param bakCount 一次备份条目数
	 * @return
	 * @throws Exception
	 */
	public boolean  backUpAppletUserData(String bakDate, int bakCount) throws Exception;
	
	/**
	 * 备份-微信小程序用户表备份-数仓备份
	 * @author jiang66
	 * @version v1.0 2022-10-13
	 * @param bakDate 要备份的数据日期
	 * @return
	 * @throws Exception
	 */
	public boolean  backUpAppletUserDataStorage(String bakDate) throws Exception;

    /**
     * @微信小程序用户表-根据UnionId获取用户信息
     * @param wechatAppId 微信应用APPID
     * @param wechatUniqueIdent UnionId-微信唯一标识
     * @return TblWechatAppletUser 微信小程序用户表
     * @throws Exception
     */
    public TblWechatAppletUser getUserInfoByUnionId(String wechatAppId, String wechatUniqueIdent) throws Exception;

    /**
     * @微信调查问卷表-基础查询
     * @param wechatOpenId 主键ID
     * @return TblWechatQuestion 微信调查问卷表
     * @throws Exception
     */
    public TblWechatQuestion selectByOpenIdTblWechatQuestionMapper(String wechatOpenId) throws Exception;


    /**
     * @微信调查问卷表-基础查询
     * @param mobile mobile
     * @return TblWechatQuestion 微信调查问卷表
     * @throws Exception
     */
    public TblWechatQuestion selectByPhoneTblWechatQuestionMapper(String phone) throws Exception;
	
}
