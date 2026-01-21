package com.cn.lnrcc.mshop.dba.mobile;

import java.util.Map;

import com.cn.lnrcc.mshop.dba.mobile.base.*;

/**
 * @金信微金融数据层手机端通用管理事务接口
 * @author 包洪利
 */
public interface MshopDbaMobileCommonMngTransInterface extends MshopDbaMobileCommonMngTransBaseInterface {

//    /** 金信微金融数据层手机端通用管理事务接口 */
//    @Reference(timeout = 120000)
//    private MshopDbaMobileCommonMngTransInterface mshopDbaMobileCommonMngTransInterface;

	/**
	 * @签约客户经理扩展功能
	 * @param wechatAppId 微信小程序ID
	 * @param wechatOpenId 客户经理ID
	 * @param serviceIdent 业务标识
	 * @param custMngName 客户经理名称
	 * @param tellerNo 客户经理柜员号
	 * @return
	 * @throws Exception
	 */
	public Map<String, Object> signCustMngExtendFunc(String wechatAppId, String wechatOpenId,
			String serviceIdent, String custMngName, String tellerNo) throws Exception;

	/**
	 * @插入通用管理日志
	 * @param wechatAppId 微信小程序ID
	 * @param wechatOpenId 客户经理ID
	 * @param oprMode 操作方式 新增、删除、修改、签约、解约、绑定、解绑
	 * @param tblName 表名
	 * @param changeContent 变更内容 Json格式即可
	 * @return
	 * @throws Exception
	 */
	public boolean insertCommonMngLog(String wechatAppId, String wechatOpenId,
			String oprMode, String tblName, String changeContent) throws Exception;

	/**
	 * @解约客户经理扩展功能
	 * @param wechatAppId 微信小程序ID
	 * @param wechatOpenId 客户经理ID
	 * @param serviceIdent 业务标识
	 * @return
	 * @throws Exception
	 */
	public Map<String, Object> dissCustMngExtendFunc(String wechatAppId, String wechatOpenId, String serviceIdent) throws Exception;

}
