package com.cn.lnrcc.mshop.dock.esb.prms;

import org.apache.dubbo.config.annotation.Reference;
import org.apache.dubbo.config.annotation.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.cn.lnrcc.mshop.common.MessageConst;
import com.cn.lnrcc.mshop.config.DockEsbConfig;
import com.cn.lnrcc.mshop.dock.esb.entity.prms.MshopDockEsbPRMSP102000802ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.prms.MshopDockEsbPRMSP102000802RespEntity;
import com.cn.lnrcc.mshop.plug.redis.CacheInterface;
import com.cn.lnrcc.utils.http.LnrccHttpUtil;
import com.cn.lnrcc.utils.json.JsonUtil;

/**
 * @金信微金融--对接层--ESB代理--个人零售业务营销平台--个人零售业务营销平台业务处理--服务类
 * @author 包洪利
 */
@Service(interfaceClass = MshopDockEsbPRMSP1020008Interface.class, timeout = 120000)
@Component
public class MshopDockEsbPRMSP1020008Service extends MshopDockEsbPRMSCommonService implements MshopDockEsbPRMSP1020008Interface {

    private final static Logger logger = LoggerFactory.getLogger(MshopDockEsbPRMSP1020008Service.class);

    /** 金信微金融对接层ESB代理服务群配置 */
    @Autowired
    private DockEsbConfig dockEsbConfig;

    /** Redis缓存服务 */
    @Reference(timeout = 120000)
    private CacheInterface cacheInterface;

    /**
     * @调用转介关系建立
     * @param mshopDockEsbPRMSP102000802ReqEntity 金信微金融--对接层--ESB代理--个人零售业务营销平台--个人零售业务营销平台业务处理--转介关系建立--请求--实体
     * @return MshopDockEsbPRMSP102000802RespEntity 金信微金融--对接层--ESB代理--个人零售业务营销平台--个人零售业务营销平台业务处理--转介关系建立--应答--实体
     * @throws Exception
     */
    public MshopDockEsbPRMSP102000802RespEntity call02ToPoster001(MshopDockEsbPRMSP102000802ReqEntity mshopDockEsbPRMSP102000802ReqEntity) throws Exception {

        // 金信微金融--对接层--ESB代理--个人零售业务营销平台--个人零售业务营销平台业务处理--转介关系建立--应答--实体
        MshopDockEsbPRMSP102000802RespEntity mshopDockEsbPRMSP102000802RespEntity = new MshopDockEsbPRMSP102000802RespEntity();

        // 请求报文校验
        if (mshopDockEsbPRMSP102000802ReqEntity == null) {
            logger.info(MessageConst.RETURN_MSG_0000000002);
            mshopDockEsbPRMSP102000802RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000002);
            return mshopDockEsbPRMSP102000802RespEntity;
        }

        // 配置报文头
        mshopDockEsbPRMSP102000802ReqEntity.setMshopDockEsbCommonEntityMap(
                super.getEsbMessageReqHeadInfo(
                        "P1020008", "02", dockEsbConfig.getSysName(), dockEsbConfig.getChannelNumName(), 
                        cacheInterface.getSeq(dockEsbConfig.getSysName() + ":esb"), dockEsbConfig.getSysPadd(), 
                        5, super.getKey0_Z(dockEsbConfig.getSysName(), 30)));

        // 请求报文非空字段校验
        if (!mshopDockEsbPRMSP102000802ReqEntity.checkIsEmpty()) {
            logger.info(mshopDockEsbPRMSP102000802ReqEntity.getMessage());
            mshopDockEsbPRMSP102000802RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000006);
            return mshopDockEsbPRMSP102000802RespEntity;
        }

        // 规定最大长度的字段
        if (!mshopDockEsbPRMSP102000802ReqEntity.checkOverBit()) {
            logger.info(mshopDockEsbPRMSP102000802ReqEntity.getMessage());
            mshopDockEsbPRMSP102000802RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000009);
            return mshopDockEsbPRMSP102000802RespEntity;
        }

        String reqJson = JsonUtil.mapToJson(mshopDockEsbPRMSP102000802ReqEntity.getMshopDockEsbPRMSP102000802ReqEntityMap());
        logger.info("金信微金融--对接层--ESB代理--个人零售业务营销平台--个人零售业务营销平台业务处理--转介关系建立--请求--实体--请求报文:" + reqJson);
        String respJson = LnrccHttpUtil.sendHttpEsb(dockEsbConfig.getHttpUrl(), reqJson, dockEsbConfig.getHttpEncode(), dockEsbConfig.getHttpMessageFormat(), dockEsbConfig.getHttpTimeOut());
        logger.info("金信微金融--对接层--ESB代理--个人零售业务营销平台--个人零售业务营销平台业务处理--转介关系建立--应答--实体--应答报文:" + respJson);
        if (super.isEmpty(respJson)) {
            return mshopDockEsbPRMSP102000802RespEntity;
        }

        mshopDockEsbPRMSP102000802RespEntity.setMshopDockEsbPRMSP102000802RespEntityMap(JsonUtil.jsonToMap(respJson));
        return mshopDockEsbPRMSP102000802RespEntity;
    }

}
