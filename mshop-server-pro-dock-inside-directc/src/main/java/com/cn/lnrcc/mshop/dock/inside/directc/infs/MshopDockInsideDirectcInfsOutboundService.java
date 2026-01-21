package com.cn.lnrcc.mshop.dock.inside.directc.infs;

import com.cn.lnrcc.mshop.common.MessageConst;
import com.cn.lnrcc.mshop.config.DockInsideDirectcConfig;
import com.cn.lnrcc.mshop.dock.inside.directc.MshopDockInsideDirectcCommonService;
import com.cn.lnrcc.mshop.dock.inside.directc.ibis.MshopDockInsideDirectcIbisAuthtcInterface;
import com.cn.lnrcc.utils.http.LnrccHttpUtil;
import com.cn.lnrcc.utils.json.JsonUtil;
import org.apache.dubbo.config.annotation.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * @对接服务层--金信微金融对接服务层内部直连infs普惠金融服务群通用模块
 * @author 包洪利
 */
@Service(interfaceClass = MshopDockInsideDirectcInfsPushOutboundInterface.class, timeout = 120000)
@Component
public class MshopDockInsideDirectcInfsOutboundService extends MshopDockInsideDirectcCommonService implements MshopDockInsideDirectcInfsPushOutboundInterface{

    private final static Logger logger = LoggerFactory.getLogger(MshopDockInsideDirectcInfsOutboundService.class);

    /** 对接服务层--金信微金融对接服务层内部直连服务群模块配置 */
    @Autowired
    private DockInsideDirectcConfig dockInsideDirectcConfig;


    /**
     * @调用infs-外呼数据推送
     * @param mpParam Map<String,Object>
     * @return rspParam 金信微金融--对接服务层--内部直连--infs--外呼数据推送--应答--实体
     * @throws Exception
     */
    public Map<String, Object> PushOutbound(Map<String, Object> mpParam) throws Exception {
        logger.info("infs普惠金融--外呼推送模板消息--业务开始");
        //请求到三方系统的参数
        String reqJson = JsonUtil.mapToJson(mpParam);
        logger.info("金信微金融--对接服务层--金信微金融对接服务层内部直连服务群模块配置--infs普惠金融--外呼推送模板消息--请求--实体--请求报文:" + reqJson);
        String respJson = LnrccHttpUtil.sendHttpEsb(dockInsideDirectcConfig.getHttpInfsUrl(), reqJson, dockInsideDirectcConfig.getHttpEncode(), dockInsideDirectcConfig.getHttpInfsFormat(), dockInsideDirectcConfig.getHttpTimeOut());
        logger.info("金信微金融--对接服务层--金信微金融对接服务层内部直连服务群模块配置--infs普惠金融--外呼推送模板消息--应答--实体--应答报文:" + respJson);
        //respjson 返回 判断是否为空
        if(super.isEmpty(respJson)) {
            logger.error("infs普惠金融--外呼推送模板消息--返回respJson为空");
            return null;
        }else{
            Map<String, Object> rspParam = JsonUtil.jsonToMap(respJson);
            return rspParam;
        }
    }
}
