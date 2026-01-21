package com.cn.lnrcc.mshop.dock.esb.wmp;

import org.apache.dubbo.config.annotation.Reference;
import org.apache.dubbo.config.annotation.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import com.cn.lnrcc.mshop.config.DockEsbConfig;
import com.cn.lnrcc.mshop.plug.redis.CacheInterface;

import com.cn.lnrcc.mshop.common.MessageConst;
import com.cn.lnrcc.mshop.dock.esb.entity.wmp.MshopDockEsbWMPP063001003ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.wmp.MshopDockEsbWMPP063001003RespEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.wmp.MshopDockEsbWMPP063001012ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.wmp.MshopDockEsbWMPP063001012RespEntity;
import com.cn.lnrcc.utils.http.LnrccHttpUtil;
import com.cn.lnrcc.utils.json.JsonUtil;

/**
 * @金信微金融--对接服务层--ESB代理--个人财富系统--保险代销业务信息查询--服务类
 * @author 包洪利
 */
@Service(interfaceClass = MshopDockEsbWMPP0630010Interface.class, timeout = 120000)
@Component
public class MshopDockEsbWMPP0630010Service extends MshopDockEsbWMPCommonService implements MshopDockEsbWMPP0630010Interface {

    private final static Logger logger = LoggerFactory.getLogger(MshopDockEsbWMPP0630010Service.class);

    /** 对接服务层--mshop对接服务层ESB代理服务群配置 */
    @Autowired
    private DockEsbConfig dockEsbConfig;

    /** Redis缓存服务 */
    @Reference(timeout = 120000)
    private CacheInterface cacheInterface;

    /**
     * @调用保险产品文档查询
     * @param mshopDockEsbWMPP063001003ReqEntity 金信微金融--对接服务层--ESB代理--个人财富系统--保险代销业务信息查询--保险产品文档查询--请求--实体
     * @return MshopDockEsbWMPP063001003RespEntity 金信微金融--对接服务层--ESB代理--个人财富系统--保险代销业务信息查询--保险产品文档查询--应答--实体
     * @throws Exception
     */
    public MshopDockEsbWMPP063001003RespEntity call03ToT700050(MshopDockEsbWMPP063001003ReqEntity mshopDockEsbWMPP063001003ReqEntity) throws Exception {

        // 金信微金融--对接服务层--ESB代理--个人财富系统--保险代销业务信息查询--保险产品文档查询--应答--实体
        MshopDockEsbWMPP063001003RespEntity mshopDockEsbWMPP063001003RespEntity = new MshopDockEsbWMPP063001003RespEntity();

        // 请求报文校验
        if (mshopDockEsbWMPP063001003ReqEntity == null) {
            logger.info(MessageConst.RETURN_MSG_0000000002);
            mshopDockEsbWMPP063001003RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000002);
            return mshopDockEsbWMPP063001003RespEntity;
        }

        // 配置报文头
        mshopDockEsbWMPP063001003ReqEntity.setMshopDockEsbCommonEntityMap(
                super.getEsbMessageReqHeadInfo(
                        "P0630010", "03", dockEsbConfig.getSysName(), dockEsbConfig.getChannelNumName(), 
                        cacheInterface.getSeq(dockEsbConfig.getSysName() + ":esb"), dockEsbConfig.getSysPadd(), 
                        5, super.getKey0_Z(dockEsbConfig.getSysName(), 30)));

        // 请求报文非空字段校验
        if (!mshopDockEsbWMPP063001003ReqEntity.checkIsEmpty()) {
            logger.info(mshopDockEsbWMPP063001003ReqEntity.getMessage());
            mshopDockEsbWMPP063001003RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000006);
            return mshopDockEsbWMPP063001003RespEntity;
        }

        // 规定最大长度的字段
        if (!mshopDockEsbWMPP063001003ReqEntity.checkOverBit()) {
            logger.info(mshopDockEsbWMPP063001003ReqEntity.getMessage());
            mshopDockEsbWMPP063001003RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000009);
            return mshopDockEsbWMPP063001003RespEntity;
        }

        String reqJson = JsonUtil.mapToJson(mshopDockEsbWMPP063001003ReqEntity.getMshopDockEsbWMPP063001003ReqEntityMap());
        logger.info("金信微金融--对接服务层--ESB代理--个人财富系统--保险代销业务信息查询--保险产品文档查询--请求--实体--请求报文:" + reqJson);
        String respJson = LnrccHttpUtil.sendHttpEsb(dockEsbConfig.getHttpUrl(), reqJson, dockEsbConfig.getHttpEncode(), dockEsbConfig.getHttpMessageFormat(), dockEsbConfig.getHttpTimeOut());
        logger.info("金信微金融--对接服务层--ESB代理--个人财富系统--保险代销业务信息查询--保险产品文档查询--应答--实体--应答报文:" + respJson);
        if (super.isEmpty(respJson)) {
            return mshopDockEsbWMPP063001003RespEntity;
        }

        mshopDockEsbWMPP063001003RespEntity.setMshopDockEsbWMPP063001003RespEntityMap(JsonUtil.jsonToMap(respJson));
        return mshopDockEsbWMPP063001003RespEntity;
    }

    /**
     * @调用保险产品列表查询
     * @param mshopDockEsbWMPP063001012ReqEntity 金信微金融--对接服务层--ESB代理--个人财富系统--保险代销业务信息查询--保险产品列表查询--请求--实体
     * @return MshopDockEsbWMPP063001012RespEntity 金信微金融--对接服务层--ESB代理--个人财富系统--保险代销业务信息查询--保险产品列表查询--应答--实体
     * @throws Exception
     */
    public MshopDockEsbWMPP063001012RespEntity call12ToT700055(MshopDockEsbWMPP063001012ReqEntity mshopDockEsbWMPP063001012ReqEntity) throws Exception {

        // 金信微金融--对接服务层--ESB代理--个人财富系统--保险代销业务信息查询--保险产品列表查询--应答--实体
        MshopDockEsbWMPP063001012RespEntity mshopDockEsbWMPP063001012RespEntity = new MshopDockEsbWMPP063001012RespEntity();

        // 请求报文校验
        if (mshopDockEsbWMPP063001012ReqEntity == null) {
            logger.info(MessageConst.RETURN_MSG_0000000002);
            mshopDockEsbWMPP063001012RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000002);
            return mshopDockEsbWMPP063001012RespEntity;
        }

        // 配置报文头
        mshopDockEsbWMPP063001012ReqEntity.setMshopDockEsbCommonEntityMap(
                super.getEsbMessageReqHeadInfo(
                        "P0630010", "12", dockEsbConfig.getSysName(), dockEsbConfig.getChannelNumName(), 
                        cacheInterface.getSeq(dockEsbConfig.getSysName() + ":esb"), dockEsbConfig.getSysPadd(), 
                        5, super.getKey0_Z(dockEsbConfig.getSysName(), 30)));

        // 请求报文非空字段校验
        if (!mshopDockEsbWMPP063001012ReqEntity.checkIsEmpty()) {
            logger.info(mshopDockEsbWMPP063001012ReqEntity.getMessage());
            mshopDockEsbWMPP063001012RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000006);
            return mshopDockEsbWMPP063001012RespEntity;
        }

        // 规定最大长度的字段
        if (!mshopDockEsbWMPP063001012ReqEntity.checkOverBit()) {
            logger.info(mshopDockEsbWMPP063001012ReqEntity.getMessage());
            mshopDockEsbWMPP063001012RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000009);
            return mshopDockEsbWMPP063001012RespEntity;
        }

        String reqJson = JsonUtil.mapToJson(mshopDockEsbWMPP063001012ReqEntity.getMshopDockEsbWMPP063001012ReqEntityMap());
        logger.info("金信微金融--对接服务层--ESB代理--个人财富系统--保险代销业务信息查询--保险产品列表查询--请求--实体--请求报文:" + reqJson);
        String respJson = LnrccHttpUtil.sendHttpEsb(dockEsbConfig.getHttpUrl(), reqJson, dockEsbConfig.getHttpEncode(), dockEsbConfig.getHttpMessageFormat(), dockEsbConfig.getHttpTimeOut());
        logger.info("金信微金融--对接服务层--ESB代理--个人财富系统--保险代销业务信息查询--保险产品列表查询--应答--实体--应答报文:" + respJson);
        if (super.isEmpty(respJson)) {
            return mshopDockEsbWMPP063001012RespEntity;
        }

        mshopDockEsbWMPP063001012RespEntity.setMshopDockEsbWMPP063001012RespEntityMap(JsonUtil.jsonToMap(respJson));
        return mshopDockEsbWMPP063001012RespEntity;
    }

}
