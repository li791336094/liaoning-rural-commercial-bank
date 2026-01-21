package com.cn.lnrcc.mshop.dock.inside.directc.qws;

import java.util.HashMap;
import java.util.Map;

import org.apache.dubbo.config.annotation.Reference;
import org.apache.dubbo.config.annotation.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.cn.lnrcc.mshop.common.RedisKeyConst;
import com.cn.lnrcc.mshop.config.DockInsideDirectcConfig;
import com.cn.lnrcc.mshop.plug.redis.CacheInterface;
import com.cn.lnrcc.utils.http.LnrccHttpUtil;
import com.cn.lnrcc.utils.json.JsonUtil;

/**
 * @金信微金融--对接服务层--内部直连--qws--查询--服务类
 * @author 包洪利
 */
@Service(interfaceClass = MshopDockInsideDirectcQwsQueryInterface.class, timeout = 120000)
@Component
public class MshopDockInsideDirectcQwsQueryService extends MshopDockInsideDirectcQwsCommonService implements MshopDockInsideDirectcQwsQueryInterface {

    private final static Logger logger = LoggerFactory.getLogger(MshopDockInsideDirectcQwsQueryService.class);

    /** 对接服务层--金信微金融对接服务层内部直连服务群模块配置 */
    @Autowired
    private DockInsideDirectcConfig dockInsideDirectcConfig;

    /** Redis缓存服务 */
    @Reference(timeout = 120000)
    private CacheInterface cacheInterface;
    
    /**
     * @根据人力资源编号获取企微客户经理信息
     * @param merchantId 企业ID
     * @param hrNum 人力资源编号
     * @throws Exception
     */
    public Map<String, Object> getQwsTokenInfo(int merchantId, String hrNum) throws Exception {
        logger.info("金信微金融--对接服务层--内部直连--qws--查询--服务类--根据人力资源编号获取企微客户经理信息业务开始");

        Map<String, Object> mpCustMng = null;
        Object obj = cacheInterface.get(RedisKeyConst.DOCK_INSIDE_DIRECTC_QWS_CUST_MNG_INFO_KEY + merchantId + hrNum);
        if (obj == null) {
            Map<String, Object> mpParam = new HashMap<String, Object>();
            mpParam.put("merchantId", merchantId);
            mpParam.put("checkc", "KmVV5148Ghvhm646464dsfsdfsdfwehm9999xV8f7");
            mpParam.put("hrNum", hrNum);
    		//三方请求参数为json格式字符串
    		String reqJson = JsonUtil.mapToJson(mpParam);
    		logger.info("金信微金融--对接服务层--内部直连--qws--查询--服务类--根据人力资源编号获取企微客户经理信息业务--请求--实体--请求报文:" + reqJson);
            String respJson = LnrccHttpUtil.sendHttpEsb(dockInsideDirectcConfig.getHttpQwsUrl() + dockInsideDirectcConfig.getHttpQwsGetQwsCustMngInfo(), 
            		reqJson, dockInsideDirectcConfig.getHttpEncode(), dockInsideDirectcConfig.getHttpMessageFormat(), dockInsideDirectcConfig.getHttpQwsTimeOut());
            logger.info("金信微金融--对接服务层--内部直连--qws--查询--服务类--根据人力资源编号获取企微客户经理信息业务--应答--实体--应答报文:" + respJson);
        	if (super.isEmpty(respJson)) {
        		return mpCustMng;
        	}
        	Map<String, Object> mpResp = JsonUtil.jsonToMap(respJson);
        	if (mpResp != null && mpResp.size() > 0) {
	        	Double status = (Double) mpResp.get("status");
	        	if (status != null && status == 200L) {
	        		String payload = (String) mpResp.get("payload");
	        		mpCustMng = (Map<String, Object>) JsonUtil.jsonToMap(payload);
            		cacheInterface.set(RedisKeyConst.DOCK_INSIDE_DIRECTC_QWS_CUST_MNG_INFO_KEY + merchantId + hrNum, 
            				mpCustMng, RedisKeyConst.DOCK_INSIDE_DIRECTC_QWS_CUST_MNG_INFO_TIME_OUT);
        		}
        	}
        } else {
        	mpCustMng = (Map<String, Object>) obj;
        }

        logger.info("金信微金融--对接服务层--内部直连--qws--查询--服务类--根据人力资源编号获取企微客户经理信息业务结束--" + mpCustMng);   	
    	return mpCustMng;
    }
}


