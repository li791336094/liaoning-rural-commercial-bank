package com.cn.lnrcc.mshop.dock.inside.directc.crm;

import java.util.HashMap;
import java.util.Map;

import org.apache.dubbo.config.annotation.Reference;
import org.apache.dubbo.config.annotation.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.cn.lnrcc.mshop.common.MessageConst;
import com.cn.lnrcc.mshop.config.DockInsideDirectcConfig;
import com.cn.lnrcc.mshop.plug.redis.CacheInterface;
import com.cn.lnrcc.utils.http.LnrccHttpUtil;
import com.cn.lnrcc.utils.json.JsonUtil;

/**
 * @金信微金融--对接服务层--内部直连--crm--查询--服务类
 * @author 包洪利
 * @ jiang66 2022-08-29 初版更新  根据客户手机号或者证件号查询客户标签接口  querycustlabel
 */
@Service(interfaceClass = MshopDockInsideDirectcCrmQueryInterface.class, timeout = 120000)
@Component
public class MshopDockInsideDirectcCrmQueryService extends MshopDockInsideDirectcCrmCommonService implements MshopDockInsideDirectcCrmQueryInterface {

    private final static Logger logger = LoggerFactory.getLogger(MshopDockInsideDirectcCrmQueryService.class);;

    /** 对接服务层--金信微金融对接服务层内部直连服务群模块配置 */
    @Autowired
    private DockInsideDirectcConfig dockInsideDirectcConfig;

    /** Redis缓存服务 */
    @Reference(timeout = 120000)
    private CacheInterface cacheInterface;
    
    /**
     * jiang66 2022-08-29 初版
     * @调用crm--根据客户手机号或者证件号查询客户标签
     * @param mpParam 金信微金融--对接服务层--内部直连--crm--客户签约查询--请求--实体
     *                {farendma:法人行码；custInfo：客户手机号或者证件号}
     * @return rspParam 金信微金融--对接服务层--内部直连--开放平台--客户签约查询--应答--实体
     * @throws Exception
     */
    public Map<String, Object> custLabelQuery(Map<String, Object> mpParam) throws Exception {
        logger.info("crm--根据客户手机号或者证件号查询客户标签--业务开始");
        //请求到三方系统的参数
		Map<String, Object> openParam = new HashMap<String, Object>();
		//法人行码
		openParam.put("farendma", (String)mpParam.get("farendma"));
		String identNo = (String)mpParam.get("identNo");
		String mobilePhone = (String)mpParam.get("mobilePhone");
		if(super.isEmpty(identNo) && super.isEmpty(mobilePhone)) {
			logger.error("crm--根据客户手机号或者证件号查询客户标签--客户证件号和手机号不可同时为空");
			return null;
		}
		//客户证件号
		openParam.put("identNo", identNo);
		//客户手机号
		openParam.put("mobilePhone", mobilePhone);
		
		//三方请求参数为json格式字符串
		String reqJson = JsonUtil.mapToJson(openParam);
		
		logger.info("金信微金融--对接服务层--金信微金融对接服务层内部直连服务群模块配置--crm--根据客户手机号或者证件号查询客户标签--请求--实体--请求报文:" + reqJson);
        String respJson = LnrccHttpUtil.sendHttpEsb(dockInsideDirectcConfig.getHttpCrmUrl() + dockInsideDirectcConfig.getHttpCrmQueryCustLabel(), 
        		reqJson, dockInsideDirectcConfig.getHttpEncode(), dockInsideDirectcConfig.getHttpMessageFormat(), dockInsideDirectcConfig.getHttpTimeOut());
        logger.info("金信微金融--对接服务层--金信微金融对接服务层内部直连服务群模块配置--crm--根据客户手机号或者证件号查询客户标签--应答--实体--应答报文:" + respJson);
        //respjson 返回 判断是否为空
        if(super.isEmpty(respJson)) {
        	logger.error("crm--根据客户手机号或者证件号查询客户标签--返回respJson为空");
        	return null;
        }
        Map<String, Object> rspParam = JsonUtil.jsonToMap(respJson);
        //返回状态码
        String code = (String) rspParam.get("code");
//        Double code = (Double) rspParam.get("code");
        logger.info("crm--根据客户手机号或者证件号查询客户标签--业务结束");
//        if(MessageConst.RETURN_CODE_0.equals(code)) {
//        if(code == 0) {
        if("0".equals(code)) {
        	return rspParam;
        }else {
        	return null;
        }
    }
    
}


