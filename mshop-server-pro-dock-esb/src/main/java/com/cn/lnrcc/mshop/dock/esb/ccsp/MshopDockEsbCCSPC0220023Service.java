package com.cn.lnrcc.mshop.dock.esb.ccsp;

import org.apache.dubbo.config.annotation.Reference;
import org.apache.dubbo.config.annotation.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.cn.lnrcc.mshop.common.MessageConst;
import com.cn.lnrcc.mshop.config.DockEsbConfig;
import com.cn.lnrcc.mshop.dock.esb.entity.ccsp.MshopDockEsbCCSPC022002306ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.ccsp.MshopDockEsbCCSPC022002306RespEntity;
import com.cn.lnrcc.mshop.plug.redis.CacheInterface;
import com.cn.lnrcc.utils.http.LnrccHttpUtil;
import com.cn.lnrcc.utils.json.JsonUtil;

/**
 * @金信微金融--对接层--ESB代理--法人特色服务平台--客户自助排队管理--服务类
 * @author 包洪利
 */
@Service(interfaceClass = MshopDockEsbCCSPC0220023Interface.class, timeout = 120000)
@Component
public class MshopDockEsbCCSPC0220023Service extends MshopDockEsbCCSPCommonService implements MshopDockEsbCCSPC0220023Interface {

    private final static Logger logger = LoggerFactory.getLogger(MshopDockEsbCCSPC0220023Service.class);

    /** 金信微金融对接层ESB代理服务群配置 */
    @Autowired
    private DockEsbConfig dockEsbConfig;

    /** Redis缓存服务 */
    @Reference(timeout = 120000)
    private CacheInterface cacheInterface;

    /**
     * @调用实时取号消息推送
     * @param mshopDockEsbCCSPC022002306ReqEntity 金信微金融--对接层--ESB代理--法人特色服务平台--客户自助排队管理--实时取号消息推送--请求--实体
     * @return MshopDockEsbCCSPC022002306RespEntity 金信微金融--对接层--ESB代理--法人特色服务平台--客户自助排队管理--实时取号消息推送--应答--实体
     * @throws Exception
     */
    public MshopDockEsbCCSPC022002306RespEntity call06To9409(MshopDockEsbCCSPC022002306ReqEntity mshopDockEsbCCSPC022002306ReqEntity) throws Exception {

        // 金信微金融--对接层--ESB代理--法人特色服务平台--客户自助排队管理--实时取号消息推送--应答--实体
        MshopDockEsbCCSPC022002306RespEntity mshopDockEsbCCSPC022002306RespEntity = new MshopDockEsbCCSPC022002306RespEntity();

        // 请求报文校验
        if (mshopDockEsbCCSPC022002306ReqEntity == null) {
            logger.info(MessageConst.RETURN_MSG_0000000002);
            mshopDockEsbCCSPC022002306RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000002);
            return mshopDockEsbCCSPC022002306RespEntity;
        }

        // 配置报文头
        mshopDockEsbCCSPC022002306ReqEntity.setMshopDockEsbCommonEntityMap(
                super.getEsbMessageReqHeadInfo(
                        "C0220023", "06", dockEsbConfig.getSysName(), dockEsbConfig.getChannelNumName(), 
                        cacheInterface.getSeq(dockEsbConfig.getSysName() + ":esb"), dockEsbConfig.getSysPadd(), 
                        5, super.getKey0_Z(dockEsbConfig.getSysName(), 30)));

        // 请求报文非空字段校验
        if (!mshopDockEsbCCSPC022002306ReqEntity.checkIsEmpty()) {
            logger.info(mshopDockEsbCCSPC022002306ReqEntity.getMessage());
            mshopDockEsbCCSPC022002306RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000006);
            return mshopDockEsbCCSPC022002306RespEntity;
        }

        // 规定最大长度的字段
        if (!mshopDockEsbCCSPC022002306ReqEntity.checkOverBit()) {
            logger.info(mshopDockEsbCCSPC022002306ReqEntity.getMessage());
            mshopDockEsbCCSPC022002306RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000009);
            return mshopDockEsbCCSPC022002306RespEntity;
        }

        String reqJson = JsonUtil.mapToJson(mshopDockEsbCCSPC022002306ReqEntity.getMshopDockEsbCCSPC022002306ReqEntityMap());
        logger.info("金信微金融--对接层--ESB代理--法人特色服务平台--客户自助排队管理--实时取号消息推送--请求--实体--请求报文:" + reqJson);
        String respJson = LnrccHttpUtil.sendHttpEsb(dockEsbConfig.getHttpUrlDirectcCCSP(), reqJson, dockEsbConfig.getHttpEncode(), dockEsbConfig.getHttpMessageFormat(), dockEsbConfig.getHttpTimeOut());
        logger.info("金信微金融--对接层--ESB代理--法人特色服务平台--客户自助排队管理--实时取号消息推送--应答--实体--应答报文:" + respJson);
        if (super.isEmpty(respJson)) {
            return mshopDockEsbCCSPC022002306RespEntity;
        }

        mshopDockEsbCCSPC022002306RespEntity.setMshopDockEsbCCSPC022002306RespEntityMap(JsonUtil.jsonToMap(respJson));
        return mshopDockEsbCCSPC022002306RespEntity;
    }

}
