package com.cn.lnrcc.mshop.dba.mobile;

import java.util.Map;

import com.cn.lnrcc.mshop.dba.mobile.base.*;

/**
 * @金信微金融数据层手机端停车码牌事务接口
 * @author 包洪利
 */
public interface MshopDbaMobileParkCodeplateTransInterface extends MshopDbaMobileParkCodeplateTransBaseInterface {

//    /** 金信微金融数据层手机端停车码牌事务接口 */
//    @Reference(timeout = 120000)
//    private MshopDbaMobileParkCodeplateTransInterface mshopDbaMobileParkCodeplateTransInterface;
	
	/**
     * @停车码牌签约表-添加
     * zhangxiang 2023-1-16
     * @param wechatAppId 客户唯一标识
     * @param mpParam 请求参数   
     * @return 
     */
	public Map<String, Object> signParkCodeplateFunc(String wechatAppId, Map<String, Object> mpParam) throws Exception;
	/**
	 * @停车码牌签约表-修改停车码牌信息
	 * zhangxiang 2023-1-17
	 * @param mpParam 请求参数   
	 * @return 
	 */
	public Map<String, Object> modifyParkCodeplateInfo(Map<String, Object> mpParam) throws Exception;
	/**
	 * @停车码牌签约表-启用停车码牌信息
	 * zhangxiang 2023-1-17
	 * @param wechatAppId 客户唯一标识   
	 * @param signId 签约ID   
	 * @return 
	 */
	public Map<String, Object> enableParkCodeplateInfo(Map<String, Object> mpParam) throws Exception;
	/**
	 * @停车码牌签约表-停用停车码牌信息
	 * zhangxiang 2023-1-17
	 * @param wechatAppId 客户唯一标识  
	 * @param signId 签约ID   
	 * @return 
	 */
	public Map<String, Object> disableParkCodeplateInfo(Map<String, Object> mpParam) throws Exception;
}
