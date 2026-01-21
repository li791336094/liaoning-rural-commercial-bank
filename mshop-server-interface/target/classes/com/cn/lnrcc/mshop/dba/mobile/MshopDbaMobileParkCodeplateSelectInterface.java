package com.cn.lnrcc.mshop.dba.mobile;

import java.util.List;
import java.util.Map;

import com.cn.lnrcc.mshop.bean.mobile.TblParkCodeplateSign;
import com.cn.lnrcc.mshop.dba.mobile.base.*;

/**
 * @金信微金融数据层手机端停车码牌接口
 * @author 包洪利
 */
public interface MshopDbaMobileParkCodeplateSelectInterface extends MshopDbaMobileParkCodeplateSelectBaseInterface {

//    /** 金信微金融数据层手机端停车码牌接口 */
//    @Reference(timeout = 120000)
//    private MshopDbaMobileParkCodeplateSelectInterface mshopDbaMobileParkCodeplateSelectInterface;

	/**
     * @停车码牌签约表-使用列表查询
     * zhangxiang 2023-1-16
     * @param wechatAppId
     * @param wechatOpenId
     * @return 
	 * @throws Exception 
     */
	public Map<String, Object> getVehicleMasterParkCodeplateList(String wechatAppId, Map<String, Object> mpParam) throws Exception;
	/**
	 * @停车码牌签约表-展示停车码牌信息
	 * zhangxiang 2023-1-17
	 * @param signId 签约ID
	 * @return 
	 * @throws Exception 
	 */
	public Map<String, Object> showParkCodeplateInfo(Map<String, Object> mpParam) throws Exception;
	/**
	 * @停车码牌签约表-获取车主停车码牌信息
	 * zhangxiang 2023-1-17
	 * @param signId 签约ID
	 * @return 
	 * @throws Exception 
	 */
	public Map<String, Object> getVehicleMasterParkCodeplateInfo(Map<String, Object> mpParam) throws Exception;




}
