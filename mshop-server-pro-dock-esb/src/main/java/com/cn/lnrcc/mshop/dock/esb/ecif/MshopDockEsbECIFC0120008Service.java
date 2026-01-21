package com.cn.lnrcc.mshop.dock.esb.ecif;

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
import com.cn.lnrcc.mshop.dock.esb.entity.ecif.MshopDockEsbECIFC012000803ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.ecif.MshopDockEsbECIFC012000803RespEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.ecif.MshopDockEsbECIFCommonReqEntity;
import com.cn.lnrcc.utils.http.LnrccHttpUtil;
import com.cn.lnrcc.utils.json.JsonUtil;

/**
 * @金信微金融--对接层--ESB代理--企业级客户信息管理系统--特殊名单管理--服务类
 * @author 包洪利
 */
@Service(interfaceClass = MshopDockEsbECIFC0120008Interface.class, timeout = 120000)
@Component
public class MshopDockEsbECIFC0120008Service extends MshopDockEsbECIFCommonService implements MshopDockEsbECIFC0120008Interface {

    private final static Logger logger = LoggerFactory.getLogger(MshopDockEsbECIFC0120008Service.class);

    /** 金信微金融对接层ESB代理服务群配置 */
    @Autowired
    private DockEsbConfig dockEsbConfig;

    /** Redis缓存服务 */
    @Reference(timeout = 120000)
    private CacheInterface cacheInterface;

    /**
     * @调用特殊名单信息查询是否存在
     * @param mshopDockEsbECIFC012000803ReqEntity 金信微金融--对接层--ESB代理--企业级客户信息管理系统--特殊名单管理--特殊名单信息查询是否存在--请求--实体
     * @return MshopDockEsbECIFC012000803RespEntity 金信微金融--对接层--ESB代理--企业级客户信息管理系统--特殊名单管理--特殊名单信息查询是否存在--应答--实体
     * @throws Exception
     */
    public MshopDockEsbECIFC012000803RespEntity call03ToECIF122(MshopDockEsbECIFC012000803ReqEntity mshopDockEsbECIFC012000803ReqEntity) throws Exception {

        // 金信微金融--对接层--ESB代理--企业级客户信息管理系统--特殊名单管理--特殊名单信息查询是否存在--应答--实体
        MshopDockEsbECIFC012000803RespEntity mshopDockEsbECIFC012000803RespEntity = new MshopDockEsbECIFC012000803RespEntity();

        // 请求报文校验
        if (mshopDockEsbECIFC012000803ReqEntity == null) {
            logger.info(MessageConst.RETURN_MSG_0000000002);
            mshopDockEsbECIFC012000803RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000002);
            return mshopDockEsbECIFC012000803RespEntity;
        }

        // 配置报文头
        mshopDockEsbECIFC012000803ReqEntity.setMshopDockEsbCommonEntityMap(
                super.getEsbMessageReqHeadInfo(
                        "C0120008", "03", dockEsbConfig.getSysName(), dockEsbConfig.getChannelNumName(), 
                        cacheInterface.getSeq(dockEsbConfig.getSysName() + ":esb"), dockEsbConfig.getSysPadd(), 
                        5, super.getKey0_Z(dockEsbConfig.getSysName(), 30)));

        // 配置ECIF系统报文头
        MshopDockEsbECIFCommonReqEntity mshopDockEsbECIFCommonReqEntity = new MshopDockEsbECIFCommonReqEntity();
        // 配置交易柜员
        if (super.isEmpty(mshopDockEsbECIFCommonReqEntity.getTeller())) {
            mshopDockEsbECIFCommonReqEntity.setTeller(dockEsbConfig.getTransTeller());
        }
        // 配置交易机构
        if (super.isEmpty(mshopDockEsbECIFCommonReqEntity.getBrc())) {
            mshopDockEsbECIFCommonReqEntity.setBrc(dockEsbConfig.getTransOrg());
        }
        mshopDockEsbECIFC012000803ReqEntity.setMshopDockEsbECIFCommonReqEntity(mshopDockEsbECIFCommonReqEntity);

        // 请求报文非空字段校验
        if (!mshopDockEsbECIFC012000803ReqEntity.checkIsEmpty()) {
            logger.info(mshopDockEsbECIFC012000803ReqEntity.getMessage());
            mshopDockEsbECIFC012000803RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000006);
            return mshopDockEsbECIFC012000803RespEntity;
        }

        // 规定最大长度的字段
        if (!mshopDockEsbECIFC012000803ReqEntity.checkOverBit()) {
            logger.info(mshopDockEsbECIFC012000803ReqEntity.getMessage());
            mshopDockEsbECIFC012000803RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000009);
            return mshopDockEsbECIFC012000803RespEntity;
        }

        String reqJson = JsonUtil.mapToJson(mshopDockEsbECIFC012000803ReqEntity.getMshopDockEsbECIFC012000803ReqEntityMap());
        logger.info("金信微金融--对接层--ESB代理--企业级客户信息管理系统--特殊名单管理--特殊名单信息查询是否存在--请求--实体--请求报文:" + reqJson);
        String respJson = LnrccHttpUtil.sendHttpEsb(dockEsbConfig.getHttpUrl(), reqJson, dockEsbConfig.getHttpEncode(), dockEsbConfig.getHttpMessageFormat(), dockEsbConfig.getHttpTimeOut());
        logger.info("金信微金融--对接层--ESB代理--企业级客户信息管理系统--特殊名单管理--特殊名单信息查询是否存在--应答--实体--应答报文:" + respJson);
        if (super.isEmpty(respJson)) {
            return mshopDockEsbECIFC012000803RespEntity;
        }

        mshopDockEsbECIFC012000803RespEntity.setMshopDockEsbECIFC012000803RespEntityMap(JsonUtil.jsonToMap(respJson));
        return mshopDockEsbECIFC012000803RespEntity;
    }

}
