package com.cn.lnrcc.mshop.dba.mobile;

import java.util.Map;

import com.cn.lnrcc.mshop.dba.mobile.base.*;

/**
 * @金信微金融数据层手机端客户管理事务接口
 * @author 包洪利
 */
public interface MshopDbaMobileCustMngTransInterface extends MshopDbaMobileCustMngTransBaseInterface {

//    /** 金信微金融数据层手机端客户管理事务接口 */
//    @Reference(timeout = 120000)
//    private MshopDbaMobileCustMngTransInterface mshopDbaMobileCustMngTransInterface;
	/**
	 * @数据层-微信客户信息维护
	 * jiang66 2022-07-12 初版
	 * @param mpParam 客户信息请求参数
	 * @return boolean 数据更新结果
	 * @throws Exception
	 */
	public boolean modifyWechatAppletUserTblInfo(Map<String, Object> mpParam) throws Exception;
	
	/**
     * @数据层-微信用户统计表 数据统计
     * jiang66 2022-08-17 初版
	 * @return boolean 数据更新结果
	 * @throws Exception
	 */
	public boolean insertWechatUserTotalData(String totalDate) throws Exception;

	/**
	 * @开通客户订阅消息模板
	 * @param wechatAppId 微信小程序ID
	 * @param wechatOpenId 客户经理ID
	 * @param newsMouldIdS 消息模板ID
	 * @return
	 * @throws Exception
	 */
	public Map<String, Object> openCustSubscrNewsMould(String wechatAppId, String wechatOpenId, Object newsMouldIdS) throws Exception;

	/**
	 * @关闭客户长期订阅消息模板
	 * @param wechatAppId 微信小程序ID
	 * @param wechatOpenId 客户经理ID
	 * @param newsMouldId 消息模板ID
	 * @return
	 * @throws Exception
	 */
	public Map<String, Object> closeCustLongtmSubscrNewsMould(String wechatAppId, String wechatOpenId, String newsMouldId) throws Exception;
	
	/**
	 * @根据压缩文件重新导入客户业务记录
	 * @param bakDate 备份日期
	 * @return
	 * @throws Exception
	 */
	public boolean reInsertWechatAppletUserTblInfo(String bakDate) throws Exception;
}
