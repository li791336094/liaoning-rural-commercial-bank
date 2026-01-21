package com.cn.lnrcc.mshop.dock.inside.directc.quec;

import java.util.HashMap;
import java.util.Map;

import org.apache.dubbo.config.annotation.Reference;
import org.apache.dubbo.config.annotation.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.cn.lnrcc.mshop.config.DockInsideDirectcConfig;
import com.cn.lnrcc.mshop.plug.redis.CacheInterface;
import com.cn.lnrcc.utils.http.LnrccHttpUtil;
import com.cn.lnrcc.utils.json.JsonUtil;

/**
 * @金信微金融--对接服务层--内部直连--排队叫号系统--通知--服务类
 * @author 包洪利
 * @ jiang66 2022-07-08 初版更新
 */
@Service(interfaceClass = MshopDockInsideDirectcQuecNoticeInterface.class, timeout = 120000)
@Component
public class MshopDockInsideDirectcQuecNoticeService extends MshopDockInsideDirectcQuecCommonService implements MshopDockInsideDirectcQuecNoticeInterface {

    private final static Logger logger = LoggerFactory.getLogger(MshopDockInsideDirectcQuecNoticeService.class);;

    /** 对接服务层--金信微金融对接服务层内部直连服务群模块配置 */
    @Autowired
    private DockInsideDirectcConfig dockInsideDirectcConfig;

    /** Redis缓存服务 */
    @Reference(timeout = 120000)
    private CacheInterface cacheInterface;
    
    /**
     * jiang66 2022-07-08 初版更新
     *         2022-07-09 更新返回结果为boolean类型
     * @柜员叫号
  	 * @param mpParam 请求参数
  	 * @return
  	 * @throws Exception
     */
    public boolean callLiveUpConsumer(Map<String, Object> mpParam) throws Exception {
        logger.info("柜员叫号业务开始");
        //请求到三方系统的参数
		Map<String, Object> quecParam = new HashMap<String, Object>();
		Map<String, Object> quecParamSub = new HashMap<String, Object>();
		//机构号
		quecParamSub.put("orgNo", mpParam.get("orgNo"));
		//排队号
		quecParamSub.put("liveUpNo", mpParam.get("liveUpNo"));
		//队列号校验码
		quecParamSub.put("queuenmCheckc", mpParam.get("queuenmCheckc"));
		//等待人数
		quecParamSub.put("waitNemop", mpParam.get("waitNemop"));
		//当前办理窗口
		quecParamSub.put("curHandleWindow", mpParam.get("curHandleWindow"));
		//业务名称
		quecParamSub.put("serviceName", mpParam.get("serviceName"));
		//客户姓名
		quecParamSub.put("custSname", mpParam.get("custSname"));
		//请求流水号-用来查询日志
		quecParamSub.put("queueNewsId", mpParam.get("queueNewsId"));
		//三方请求参数为json格式字符串
		quecParam.put("Body", quecParamSub);
		String reqJson = JsonUtil.mapToJson(quecParam);
		
		logger.info("金信微金融--对接服务层--金信微金融对接服务层内部直连服务群模块配置--电视app--柜员叫号--请求--实体--请求报文:" + reqJson);
        String respJson = LnrccHttpUtil.sendHttpEsb(dockInsideDirectcConfig.getHttpQuecUrl() + dockInsideDirectcConfig.getHttpQuecCallNoService(), reqJson, dockInsideDirectcConfig.getHttpEncode(), dockInsideDirectcConfig.getHttpMessageFormat(), dockInsideDirectcConfig.getHttpTimeOut());
        logger.info("金信微金融--对接服务层--金信微金融对接服务层内部直连服务群模块配置--电视app--柜员叫号--应答--实体--应答报文:" + respJson);
        if(super.isEmpty(respJson)) {
        	logger.error("柜员叫号业务--返回respJson为空");
        	return false;
        }
        if (!"success".equals(respJson)) {
        	//如果三方接口调用返回为空，返回失败
    		logger.info("柜员叫号通知失败");
            return false;
        }
	    
		logger.info("柜员叫号业务结束");
		return true;
    }
}
