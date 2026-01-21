package com.cn.lnrcc.mshop.dock.esb.ecif;

import org.apache.dubbo.config.annotation.Reference;
import org.apache.dubbo.config.annotation.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.cn.lnrcc.mshop.common.MessageConst;
import com.cn.lnrcc.mshop.config.DockEsbConfig;
import com.cn.lnrcc.mshop.dock.esb.entity.ecif.MshopDockEsbECIFC013000423ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.ecif.MshopDockEsbECIFC013000423RespEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.ecif.MshopDockEsbECIFC013000446ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.ecif.MshopDockEsbECIFC013000446RespEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.ecif.MshopDockEsbECIFCommonReqEntity;
import com.cn.lnrcc.mshop.plug.redis.CacheInterface;
import com.cn.lnrcc.utils.http.LnrccHttpUtil;
import com.cn.lnrcc.utils.json.JsonUtil;

/**
 * @金信微金融--对接层--ESB代理--企业级客户信息管理系统--通用客户信息查询--服务类
 * @author 包洪利
 */
@Service(interfaceClass = MshopDockEsbECIFC0130004Interface.class, timeout = 120000)
@Component
public class MshopDockEsbECIFC0130004Service extends MshopDockEsbECIFCommonService implements MshopDockEsbECIFC0130004Interface {

    private final static Logger logger = LoggerFactory.getLogger(MshopDockEsbECIFC0130004Service.class);

    /** 金信微金融对接层ESB代理服务群配置 */
    @Autowired
    private DockEsbConfig dockEsbConfig;

    /** Redis缓存服务 */
    @Reference(timeout = 120000)
    private CacheInterface cacheInterface;

    /**
     * @调用客户UNIONID查询客户信息
     * @param mshopDockEsbECIFC013000446ReqEntity 金信微金融--对接层--ESB代理--企业级客户信息管理系统--通用客户信息查询--客户UNIONID查询客户信息--请求--实体
     * @return MshopDockEsbECIFC013000446RespEntity 金信微金融--对接层--ESB代理--企业级客户信息管理系统--通用客户信息查询--客户UNIONID查询客户信息--应答--实体
     * @throws Exception
     */
    public MshopDockEsbECIFC013000446RespEntity call46ToECIF152(MshopDockEsbECIFC013000446ReqEntity mshopDockEsbECIFC013000446ReqEntity) throws Exception {

        // 金信微金融--对接层--ESB代理--企业级客户信息管理系统--通用客户信息查询--客户UNIONID查询客户信息--应答--实体
        MshopDockEsbECIFC013000446RespEntity mshopDockEsbECIFC013000446RespEntity = new MshopDockEsbECIFC013000446RespEntity();

        // 请求报文校验
        if (mshopDockEsbECIFC013000446ReqEntity == null) {
            logger.info(MessageConst.RETURN_MSG_0000000002);
            mshopDockEsbECIFC013000446RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000002);
            return mshopDockEsbECIFC013000446RespEntity;
        }

        // 配置报文头
        mshopDockEsbECIFC013000446ReqEntity.setMshopDockEsbCommonEntityMap(
                super.getEsbMessageReqHeadInfo(
                        "C0130004", "46", dockEsbConfig.getSysName(), dockEsbConfig.getChannelNumName(), 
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
        mshopDockEsbECIFC013000446ReqEntity.setMshopDockEsbECIFCommonReqEntity(mshopDockEsbECIFCommonReqEntity);

        // 请求报文非空字段校验
        if (!mshopDockEsbECIFC013000446ReqEntity.checkIsEmpty()) {
            logger.info(mshopDockEsbECIFC013000446ReqEntity.getMessage());
            mshopDockEsbECIFC013000446RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000006);
            return mshopDockEsbECIFC013000446RespEntity;
        }

        // 规定最大长度的字段
        if (!mshopDockEsbECIFC013000446ReqEntity.checkOverBit()) {
            logger.info(mshopDockEsbECIFC013000446ReqEntity.getMessage());
            mshopDockEsbECIFC013000446RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000009);
            return mshopDockEsbECIFC013000446RespEntity;
        }

        String reqJson = JsonUtil.mapToJson(mshopDockEsbECIFC013000446ReqEntity.getMshopDockEsbECIFC013000446ReqEntityMap());
        logger.info("金信微金融--对接层--ESB代理--企业级客户信息管理系统--通用客户信息查询--客户UNIONID查询客户信息--请求--实体--请求报文:" + reqJson);
        String respJson = LnrccHttpUtil.sendHttpEsb(dockEsbConfig.getHttpUrl(), reqJson, dockEsbConfig.getHttpEncode(), dockEsbConfig.getHttpMessageFormat(), dockEsbConfig.getHttpTimeOut());
        logger.info("金信微金融--对接层--ESB代理--企业级客户信息管理系统--通用客户信息查询--客户UNIONID查询客户信息--应答--实体--应答报文:" + respJson);
        if (super.isEmpty(respJson)) {
            return mshopDockEsbECIFC013000446RespEntity;
        }

        mshopDockEsbECIFC013000446RespEntity.setMshopDockEsbECIFC013000446RespEntityMap(JsonUtil.jsonToMap(respJson));
        return mshopDockEsbECIFC013000446RespEntity;
    }

    /**
     * @调用预留手机号使用个数查询
     * @param mshopDockEsbECIFC013000423ReqEntity 金信微金融--对接层--ESB代理--企业级客户信息管理系统--通用客户信息查询--预留手机号使用个数查询--请求--实体
     * @return MshopDockEsbECIFC013000423RespEntity 金信微金融--对接层--ESB代理--企业级客户信息管理系统--通用客户信息查询--预留手机号使用个数查询--应答--实体
     * @throws Exception
     */
    public MshopDockEsbECIFC013000423RespEntity call23ToECIF118(MshopDockEsbECIFC013000423ReqEntity mshopDockEsbECIFC013000423ReqEntity) throws Exception {

        // 金信微金融--对接层--ESB代理--企业级客户信息管理系统--通用客户信息查询--预留手机号使用个数查询--应答--实体
        MshopDockEsbECIFC013000423RespEntity mshopDockEsbECIFC013000423RespEntity = new MshopDockEsbECIFC013000423RespEntity();

        // 请求报文校验
        if (mshopDockEsbECIFC013000423ReqEntity == null) {
            logger.info(MessageConst.RETURN_MSG_0000000002);
            mshopDockEsbECIFC013000423RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000002);
            return mshopDockEsbECIFC013000423RespEntity;
        }

        // 配置报文头
        mshopDockEsbECIFC013000423ReqEntity.setMshopDockEsbCommonEntityMap(
                super.getEsbMessageReqHeadInfo(
                        "C0130004", "23", dockEsbConfig.getSysName(), dockEsbConfig.getChannelNumName(), 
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
        mshopDockEsbECIFC013000423ReqEntity.setMshopDockEsbECIFCommonReqEntity(mshopDockEsbECIFCommonReqEntity);

        // 请求报文非空字段校验
        if (!mshopDockEsbECIFC013000423ReqEntity.checkIsEmpty()) {
            logger.info(mshopDockEsbECIFC013000423ReqEntity.getMessage());
            mshopDockEsbECIFC013000423RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000006);
            return mshopDockEsbECIFC013000423RespEntity;
        }

        // 规定最大长度的字段
        if (!mshopDockEsbECIFC013000423ReqEntity.checkOverBit()) {
            logger.info(mshopDockEsbECIFC013000423ReqEntity.getMessage());
            mshopDockEsbECIFC013000423RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000009);
            return mshopDockEsbECIFC013000423RespEntity;
        }

        String reqJson = JsonUtil.mapToJson(mshopDockEsbECIFC013000423ReqEntity.getMshopDockEsbECIFC013000423ReqEntityMap());
        logger.info("金信微金融--对接层--ESB代理--企业级客户信息管理系统--通用客户信息查询--预留手机号使用个数查询--请求--实体--请求报文:" + reqJson);
        String respJson = LnrccHttpUtil.sendHttpEsb(dockEsbConfig.getHttpUrl(), reqJson, dockEsbConfig.getHttpEncode(), dockEsbConfig.getHttpMessageFormat(), dockEsbConfig.getHttpTimeOut());
        logger.info("金信微金融--对接层--ESB代理--企业级客户信息管理系统--通用客户信息查询--预留手机号使用个数查询--应答--实体--应答报文:" + respJson);
        if (super.isEmpty(respJson)) {
            return mshopDockEsbECIFC013000423RespEntity;
        }

        mshopDockEsbECIFC013000423RespEntity.setMshopDockEsbECIFC013000423RespEntityMap(JsonUtil.jsonToMap(respJson));
        return mshopDockEsbECIFC013000423RespEntity;
    }

}
