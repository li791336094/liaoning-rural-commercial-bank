package com.cn.lnrcc.mshop.dock.inside.directc.crm;

import java.util.Map;

/**
 * @金信微金融--对接服务层--内部直连--crm--查询--服务接口
 * @author 包洪利
 */
public interface MshopDockInsideDirectcCrmTagInterface {

//  /** 金信微金融--对接服务层--内部直连--crm--查询--服务接口 */
//  @Reference(timeout = 120000)
//  private MshopDockInsideDirectcCrmTagInterface mshopDockInsideDirectcCrmTagInterface;
	
    /**
     * @author 牟林
     * @调用crm--客户自定义标签查询
     * @param mpParam 金信微金融--对接服务层--内部直连--crm--客户签约查询--请求--实体
     *                {nonceStr:随机字符串；pageNo：页号；pageSize:页件数；custId：客户Id}
     * @return rspParam 金信微金融--对接服务层--内部直连--开放平台--客户签约查询--应答--实体
     * @throws Exception
     */
    public Map<String, Object> custCustomTagQuery(Map<String, Object> mpParam) throws Exception;
    
    /**
     * @调用crm--客户自定义标签修改
     * @param mpParam 金信微金融--对接服务层--内部直连--crm--客户签约查询--请求--实体
     *                {nonceStr:随机字符串；custId：客户Id；tagIdGroup：标签Id组}
     * @return rspParam 金信微金融--对接服务层--内部直连--开放平台--客户签约查询--应答--实体
     * @throws Exception
     */
    public Map<String, Object> custCustomTagModify(Map<String, Object> mpParam) throws Exception;
    
}
