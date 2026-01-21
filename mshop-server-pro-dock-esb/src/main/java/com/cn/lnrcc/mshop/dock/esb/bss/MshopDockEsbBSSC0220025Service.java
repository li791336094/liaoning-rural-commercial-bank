package com.cn.lnrcc.mshop.dock.esb.bss;

import org.apache.dubbo.config.annotation.Reference;
import org.apache.dubbo.config.annotation.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import com.cn.lnrcc.mshop.config.DockEsbConfig;
import com.cn.lnrcc.mshop.plug.redis.CacheInterface;

import com.cn.lnrcc.mshop.common.MessageConst;
import com.cn.lnrcc.mshop.config.DockEsbConfig;
import com.cn.lnrcc.mshop.dock.esb.entity.bss.MshopDockEsbBSSC022002501ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.bss.MshopDockEsbBSSC022002501RespEntity;
import com.cn.lnrcc.utils.http.LnrccHttpUtil;
import com.cn.lnrcc.utils.json.JsonUtil;

/**
 * @金信微金融--对接服务层--ESB代理--智能厅堂系统--网点服务--服务类
 * @author 包洪利
 */
@Service(interfaceClass = MshopDockEsbBSSC0220025Interface.class, timeout = 120000)
@Component
public class MshopDockEsbBSSC0220025Service extends MshopDockEsbBSSCommonService implements MshopDockEsbBSSC0220025Interface {

    private final static Logger logger = LoggerFactory.getLogger(MshopDockEsbBSSC0220025Service.class);

    /** 对接服务层--mshop对接服务层ESB代理服务群配置 */
    @Autowired
    private DockEsbConfig dockEsbConfig;

    /** Redis缓存服务 */
    @Reference(timeout = 120000)
    private CacheInterface cacheInterface;

    /**
     * @调用渠道实时排队机取号
     * @param mshopDockEsbBSSC022002501ReqEntity 金信微金融--对接服务层--ESB代理--智能厅堂系统--网点服务--渠道实时排队机取号--请求--实体
     * @return MshopDockEsbBSSC022002501RespEntity 金信微金融--对接服务层--ESB代理--智能厅堂系统--网点服务--渠道实时排队机取号--应答--实体
     * @throws Exception
     */
    public MshopDockEsbBSSC022002501RespEntity call01ToCQMS_Q307(MshopDockEsbBSSC022002501ReqEntity mshopDockEsbBSSC022002501ReqEntity) throws Exception {

        // 金信微金融--对接服务层--ESB代理--智能厅堂系统--网点服务--渠道实时排队机取号--应答--实体
        MshopDockEsbBSSC022002501RespEntity mshopDockEsbBSSC022002501RespEntity = new MshopDockEsbBSSC022002501RespEntity();

        // 请求报文校验
        if (mshopDockEsbBSSC022002501ReqEntity == null) {
            logger.info(MessageConst.RETURN_MSG_0000000002);
            mshopDockEsbBSSC022002501RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000002);
            return mshopDockEsbBSSC022002501RespEntity;
        }

        // 配置报文头
        mshopDockEsbBSSC022002501ReqEntity.setMshopDockEsbCommonEntityMap(
                super.getEsbMessageReqHeadInfo(
                        "C0220025", "01", dockEsbConfig.getSysName(), dockEsbConfig.getChannelNumName(), 
                        cacheInterface.getSeq(dockEsbConfig.getSysName() + ":esb"), dockEsbConfig.getSysPadd(), 
                        5, super.getKey0_Z(dockEsbConfig.getSysName(), 30)));

        // 请求报文非空字段校验
        if (!mshopDockEsbBSSC022002501ReqEntity.checkIsEmpty()) {
            logger.info(mshopDockEsbBSSC022002501ReqEntity.getMessage());
            mshopDockEsbBSSC022002501RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000006);
            return mshopDockEsbBSSC022002501RespEntity;
        }

        // 规定最大长度的字段
        if (!mshopDockEsbBSSC022002501ReqEntity.checkOverBit()) {
            logger.info(mshopDockEsbBSSC022002501ReqEntity.getMessage());
            mshopDockEsbBSSC022002501RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000009);
            return mshopDockEsbBSSC022002501RespEntity;
        }

        String reqJson = JsonUtil.mapToJson(mshopDockEsbBSSC022002501ReqEntity.getMshopDockEsbBSSC022002501ReqEntityMap());
        logger.info("金信微金融--对接服务层--ESB代理--智能厅堂系统--网点服务--渠道实时排队机取号--请求--实体--请求报文:" + reqJson);
        String respJson = LnrccHttpUtil.sendHttpEsb(dockEsbConfig.getHttpUrl(), reqJson, dockEsbConfig.getHttpEncode(), dockEsbConfig.getHttpMessageFormat(), dockEsbConfig.getHttpTimeOut());
        logger.info("金信微金融--对接服务层--ESB代理--智能厅堂系统--网点服务--渠道实时排队机取号--应答--实体--应答报文:" + respJson);
        if (super.isEmpty(respJson)) {
            return mshopDockEsbBSSC022002501RespEntity;
        }

        mshopDockEsbBSSC022002501RespEntity.setMshopDockEsbBSSC022002501RespEntityMap(JsonUtil.jsonToMap(respJson));
        return mshopDockEsbBSSC022002501RespEntity;
    }

}
