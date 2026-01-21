package com.cn.lnrcc.mshop.dba.mobile;

import java.util.Map;

import com.cn.lnrcc.mshop.bean.mobile.TblCustMngExtendFuncSign;
import com.cn.lnrcc.mshop.dba.mobile.base.*;

/**
 * @金信微金融数据层手机端通用管理接口
 * @author 包洪利
 */
public interface MshopDbaMobileCommonMngSelectInterface extends MshopDbaMobileCommonMngSelectBaseInterface {

//    /** 金信微金融数据层手机端通用管理接口 */
//    @Reference(timeout = 120000)
//    private MshopDbaMobileCommonMngSelectInterface mshopDbaMobileCommonMngSelectInterface;
	
	/**
	 * @根据定量ID获取码值信息
	 * @param appId 应用ID
	 * @param typeDiff 类型区分
	 * @return
	 * @throws Exception
	 */
	public Map<String, Object> getCodeValueInfo(String appId, String typeDiff, String constId) throws Exception;
	
	/**
	 * @根据跳转ID获取二维码跳转参数
	 * @param jumpId 跳转ID
	 * @return
	 * @throws Exception
	 */
	public Map<String, Object> getQRCodeJumpParam(String jumpId) throws Exception;
	
	/**
	 * @获取营销二维码类别列表
	 * @param jumpId 跳转ID
	 * @param ori 来源渠道
	 * @return
	 * @throws Exception
	 */
	public Map<String, Object> getMarketQRCodeTypeList(String jumpId, String ori) throws Exception;
	
	/**
	 * @获取客户经理扩展功能签约信息
	 * @param serviceIdent 业务标识 码值表（1012-业务标识）1-产品超市
	 * @param wechatAppId 微信APPID
	 * @param wechatOpenId 微信OPENID
	 * @return
	 * @throws Exception
	 */
	public TblCustMngExtendFuncSign getCustMngExtendFuncSignInfo(String serviceIdent, String wechatAppId, String wechatOpenId) throws Exception;
}
