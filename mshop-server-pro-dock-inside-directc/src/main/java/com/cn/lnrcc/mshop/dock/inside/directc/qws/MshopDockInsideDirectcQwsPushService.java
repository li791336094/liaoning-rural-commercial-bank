package com.cn.lnrcc.mshop.dock.inside.directc.qws;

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
 * @金信微金融--对接服务层--内部直连--qws--推送--服务类
 * @author 包洪利
 */
@Service(interfaceClass = MshopDockInsideDirectcQwsPushInterface.class, timeout = 120000)
@Component
public class MshopDockInsideDirectcQwsPushService extends MshopDockInsideDirectcQwsCommonService implements MshopDockInsideDirectcQwsPushInterface {

    private final static Logger logger = LoggerFactory.getLogger(MshopDockInsideDirectcQwsPushService.class);;

    /** 对接服务层--金信微金融对接服务层内部直连服务群模块配置 */
    @Autowired
    private DockInsideDirectcConfig dockInsideDirectcConfig;

    /** Redis缓存服务 */
    @Reference(timeout = 120000)
    private CacheInterface cacheInterface;
    
    /**
     * @推送客户营销线索信息
     * @param mpParam 参数
     * @throws Exception
     */
    public void pushCustMarketClueInfo(Map<String, Object> mpParam) throws Exception {
        logger.info("金信微金融--对接服务层--内部直连--qws--推送--服务类--推送客户营销线索信息业务开始");
		if(super.isEmpty(mpParam)) {
			logger.error("金信微金融--对接服务层--内部直连--qws--推送--服务类--推送客户营销线索信息业务请求参数为空");
			return;
		}
		
		//三方请求参数为json格式字符串
		String reqJson = JsonUtil.mapToJson(mpParam);
		
		logger.info("金信微金融--对接服务层--内部直连--qws--推送--服务类--推送客户营销线索信息业务--请求--实体--请求报文:" + reqJson);
        String respJson = LnrccHttpUtil.sendHttpEsb(dockInsideDirectcConfig.getHttpQwsUrl() + dockInsideDirectcConfig.getHttpQwsPushCustMarketClueInfo(), 
        		reqJson, dockInsideDirectcConfig.getHttpEncode(), dockInsideDirectcConfig.getHttpMessageFormat(), dockInsideDirectcConfig.getHttpQwsTimeOut());
        logger.info("金信微金融--对接服务层--内部直连--qws--推送--服务类--推送客户营销线索信息业务--应答--实体--应答报文:" + respJson);
    }
    
}


