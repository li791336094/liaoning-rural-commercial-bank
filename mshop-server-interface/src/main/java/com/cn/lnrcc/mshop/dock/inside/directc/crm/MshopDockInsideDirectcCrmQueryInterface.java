package com.cn.lnrcc.mshop.dock.inside.directc.crm;

import java.util.Map;

/**
 * @金信微金融--对接服务层--内部直连--crm--查询--服务接口
 * @author 包洪利
 */
public interface MshopDockInsideDirectcCrmQueryInterface {

//  /** 金信微金融--对接服务层--内部直连--crm--查询--服务接口 */
//  @Reference(timeout = 120000)
//  private MshopDockInsideDirectcCrmQueryInterface mshopDockInsideDirectcCrmQueryInterface;
	
	/**
     * jiang66 2022-08-29 初版
     * @调用crm--根据客户手机号或者证件号查询客户标签
     * @param mpParam 金信微金融--对接服务层--内部直连--crm--客户签约查询--请求--实体
     *                {farendma:法人行码；custInfo：客户手机号或者证件号}
     * @return rspParam 金信微金融--对接服务层--内部直连--开放平台--客户签约查询--应答--实体
     * @throws Exception
     */
    public Map<String, Object> custLabelQuery(Map<String, Object> mpParam) throws Exception;
    
}
