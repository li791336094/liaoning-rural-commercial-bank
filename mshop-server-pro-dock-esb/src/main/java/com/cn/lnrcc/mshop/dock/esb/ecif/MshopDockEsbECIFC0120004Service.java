package com.cn.lnrcc.mshop.dock.esb.ecif;

import org.apache.dubbo.config.annotation.Reference;
import org.apache.dubbo.config.annotation.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.cn.lnrcc.mshop.common.MessageConst;
import com.cn.lnrcc.mshop.config.DockEsbConfig;
import com.cn.lnrcc.mshop.dock.esb.entity.ecif.MshopDockEsbECIFC012000429ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.ecif.MshopDockEsbECIFC012000429RespEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.ecif.MshopDockEsbECIFCommonReqEntity;
import com.cn.lnrcc.mshop.plug.redis.CacheInterface;
import com.cn.lnrcc.utils.http.LnrccHttpUtil;
import com.cn.lnrcc.utils.json.JsonUtil;

/**
 * @金信微金融--对接层--ESB代理--企业级客户信息管理系统--通用客户信息管理--服务类
 * @author 包洪利
 */
@Service(interfaceClass = MshopDockEsbECIFC0120004Interface.class, timeout = 120000)
@Component
public class MshopDockEsbECIFC0120004Service extends MshopDockEsbECIFCommonService implements MshopDockEsbECIFC0120004Interface {

    private final static Logger logger = LoggerFactory.getLogger(MshopDockEsbECIFC0120004Service.class);

    /** 金信微金融对接层ESB代理服务群配置 */
    @Autowired
    private DockEsbConfig dockEsbConfig;

    /** Redis缓存服务 */
    @Reference(timeout = 120000)
    private CacheInterface cacheInterface;

    /**
     * @调用客户UNIONID信息新增及维护
     * @param mshopDockEsbECIFC012000429ReqEntity 金信微金融--对接层--ESB代理--企业级客户信息管理系统--通用客户信息管理--客户UNIONID信息新增及维护--请求--实体
     * @return MshopDockEsbECIFC012000429RespEntity 金信微金融--对接层--ESB代理--企业级客户信息管理系统--通用客户信息管理--客户UNIONID信息新增及维护--应答--实体
     * @throws Exception
     */
    public MshopDockEsbECIFC012000429RespEntity call29ToECIF153(MshopDockEsbECIFC012000429ReqEntity mshopDockEsbECIFC012000429ReqEntity) throws Exception {

        // 金信微金融--对接层--ESB代理--企业级客户信息管理系统--通用客户信息管理--客户UNIONID信息新增及维护--应答--实体
        MshopDockEsbECIFC012000429RespEntity mshopDockEsbECIFC012000429RespEntity = new MshopDockEsbECIFC012000429RespEntity();

        // 请求报文校验
        if (mshopDockEsbECIFC012000429ReqEntity == null) {
            logger.info(MessageConst.RETURN_MSG_0000000002);
            mshopDockEsbECIFC012000429RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000002);
            return mshopDockEsbECIFC012000429RespEntity;
        }

        // 配置报文头
        mshopDockEsbECIFC012000429ReqEntity.setMshopDockEsbCommonEntityMap(
                super.getEsbMessageReqHeadInfo(
                        "C0120004", "29", dockEsbConfig.getSysName(), dockEsbConfig.getChannelNumName(), 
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
        mshopDockEsbECIFC012000429ReqEntity.setMshopDockEsbECIFCommonReqEntity(mshopDockEsbECIFCommonReqEntity);

        // 请求报文非空字段校验
        if (!mshopDockEsbECIFC012000429ReqEntity.checkIsEmpty()) {
            logger.info(mshopDockEsbECIFC012000429ReqEntity.getMessage());
            mshopDockEsbECIFC012000429RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000006);
            return mshopDockEsbECIFC012000429RespEntity;
        }

        // 规定最大长度的字段
        if (!mshopDockEsbECIFC012000429ReqEntity.checkOverBit()) {
            logger.info(mshopDockEsbECIFC012000429ReqEntity.getMessage());
            mshopDockEsbECIFC012000429RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000009);
            return mshopDockEsbECIFC012000429RespEntity;
        }

        String reqJson = JsonUtil.mapToJson(mshopDockEsbECIFC012000429ReqEntity.getMshopDockEsbECIFC012000429ReqEntityMap());
        logger.info("金信微金融--对接层--ESB代理--企业级客户信息管理系统--通用客户信息管理--客户UNIONID信息新增及维护--请求--实体--请求报文:" + reqJson);
        String respJson = LnrccHttpUtil.sendHttpEsb(dockEsbConfig.getHttpUrl(), reqJson, dockEsbConfig.getHttpEncode(), dockEsbConfig.getHttpMessageFormat(), dockEsbConfig.getHttpTimeOut());
        logger.info("金信微金融--对接层--ESB代理--企业级客户信息管理系统--通用客户信息管理--客户UNIONID信息新增及维护--应答--实体--应答报文:" + respJson);
        if (super.isEmpty(respJson)) {
            return mshopDockEsbECIFC012000429RespEntity;
        }

        mshopDockEsbECIFC012000429RespEntity.setMshopDockEsbECIFC012000429RespEntityMap(JsonUtil.jsonToMap(respJson));
        return mshopDockEsbECIFC012000429RespEntity;
    }

}
