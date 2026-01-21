package com.cn.lnrcc.mshop.dock.esb.wms;

import org.apache.dubbo.config.annotation.Reference;
import org.apache.dubbo.config.annotation.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import com.cn.lnrcc.mshop.config.DockEsbConfig;
import com.cn.lnrcc.mshop.plug.redis.CacheInterface;

import com.cn.lnrcc.mshop.common.MessageConst;
import com.cn.lnrcc.mshop.dock.esb.entity.wms.MshopDockEsbWMSP053000201ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.wms.MshopDockEsbWMSP053000201RespEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.wms.MshopDockEsbWMSP053000202ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.wms.MshopDockEsbWMSP053000202RespEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.wms.MshopDockEsbWMSP053000203ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.wms.MshopDockEsbWMSP053000203RespEntity;
import com.cn.lnrcc.utils.http.LnrccHttpUtil;
import com.cn.lnrcc.utils.json.JsonUtil;

/**
 * @金信微金融--对接服务层--ESB代理--理财销售系统--理财产品信息查询--服务类
 * @author 包洪利
 */
@Service(interfaceClass = MshopDockEsbWMSP0530002Interface.class, timeout = 120000)
@Component
public class MshopDockEsbWMSP0530002Service extends MshopDockEsbWMSCommonService implements MshopDockEsbWMSP0530002Interface {

    private final static Logger logger = LoggerFactory.getLogger(MshopDockEsbWMSP0530002Service.class);

    /** 对接服务层--mshop对接服务层ESB代理服务群配置 */
    @Autowired
    private DockEsbConfig dockEsbConfig;

    /** Redis缓存服务 */
    @Reference(timeout = 120000)
    private CacheInterface cacheInterface;

    /**
     * @调用理财产品列表查询
     * @param mshopDockEsbWMSP053000201ReqEntity 金信微金融--对接服务层--ESB代理--理财销售系统--理财产品信息查询--理财产品列表查询--请求--实体
     * @return MshopDockEsbWMSP053000201RespEntity 金信微金融--对接服务层--ESB代理--理财销售系统--理财产品信息查询--理财产品列表查询--应答--实体
     * @throws Exception
     */
    public MshopDockEsbWMSP053000201RespEntity call01To859002(MshopDockEsbWMSP053000201ReqEntity mshopDockEsbWMSP053000201ReqEntity) throws Exception {

        // 金信微金融--对接服务层--ESB代理--理财销售系统--理财产品信息查询--理财产品列表查询--应答--实体
        MshopDockEsbWMSP053000201RespEntity mshopDockEsbWMSP053000201RespEntity = new MshopDockEsbWMSP053000201RespEntity();

        // 请求报文校验
        if (mshopDockEsbWMSP053000201ReqEntity == null) {
            logger.info(MessageConst.RETURN_MSG_0000000002);
            mshopDockEsbWMSP053000201RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000002);
            return mshopDockEsbWMSP053000201RespEntity;
        }

        // 配置报文头
        mshopDockEsbWMSP053000201ReqEntity.setMshopDockEsbCommonEntityMap(
                super.getEsbMessageReqHeadInfo(
                        "P0530002", "01", dockEsbConfig.getSysName(), dockEsbConfig.getChannelNumName(), 
                        cacheInterface.getSeq(dockEsbConfig.getSysName() + ":esb"), dockEsbConfig.getSysPadd(), 
                        5, super.getKey0_Z(dockEsbConfig.getSysName(), 30)));

        // 请求报文非空字段校验
        if (!mshopDockEsbWMSP053000201ReqEntity.checkIsEmpty()) {
            logger.info(mshopDockEsbWMSP053000201ReqEntity.getMessage());
            mshopDockEsbWMSP053000201RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000006);
            return mshopDockEsbWMSP053000201RespEntity;
        }

        // 规定最大长度的字段
        if (!mshopDockEsbWMSP053000201ReqEntity.checkOverBit()) {
            logger.info(mshopDockEsbWMSP053000201ReqEntity.getMessage());
            mshopDockEsbWMSP053000201RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000009);
            return mshopDockEsbWMSP053000201RespEntity;
        }

        String reqJson = JsonUtil.mapToJson(mshopDockEsbWMSP053000201ReqEntity.getMshopDockEsbWMSP053000201ReqEntityMap());
        logger.info("金信微金融--对接服务层--ESB代理--理财销售系统--理财产品信息查询--理财产品列表查询--请求--实体--请求报文:" + reqJson);
        String respJson = LnrccHttpUtil.sendHttpEsb(dockEsbConfig.getHttpUrl(), reqJson, dockEsbConfig.getHttpEncode(), dockEsbConfig.getHttpMessageFormat(), dockEsbConfig.getHttpTimeOut());
        logger.info("金信微金融--对接服务层--ESB代理--理财销售系统--理财产品信息查询--理财产品列表查询--应答--实体--应答报文:" + respJson);
        if (super.isEmpty(respJson)) {
            return mshopDockEsbWMSP053000201RespEntity;
        }

        mshopDockEsbWMSP053000201RespEntity.setMshopDockEsbWMSP053000201RespEntityMap(JsonUtil.jsonToMap(respJson));
        return mshopDockEsbWMSP053000201RespEntity;
    }

    /**
     * @调用理财产品详细信息查询
     * @param mshopDockEsbWMSP053000202ReqEntity 金信微金融--对接服务层--ESB代理--理财销售系统--理财产品信息查询--理财产品详细信息查询--请求--实体
     * @return MshopDockEsbWMSP053000202RespEntity 金信微金融--对接服务层--ESB代理--理财销售系统--理财产品信息查询--理财产品详细信息查询--应答--实体
     * @throws Exception
     */
    public MshopDockEsbWMSP053000202RespEntity call02To859003(MshopDockEsbWMSP053000202ReqEntity mshopDockEsbWMSP053000202ReqEntity) throws Exception {

        // 金信微金融--对接服务层--ESB代理--理财销售系统--理财产品信息查询--理财产品详细信息查询--应答--实体
        MshopDockEsbWMSP053000202RespEntity mshopDockEsbWMSP053000202RespEntity = new MshopDockEsbWMSP053000202RespEntity();

        // 请求报文校验
        if (mshopDockEsbWMSP053000202ReqEntity == null) {
            logger.info(MessageConst.RETURN_MSG_0000000002);
            mshopDockEsbWMSP053000202RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000002);
            return mshopDockEsbWMSP053000202RespEntity;
        }

        // 配置报文头
        mshopDockEsbWMSP053000202ReqEntity.setMshopDockEsbCommonEntityMap(
                super.getEsbMessageReqHeadInfo(
                        "P0530002", "02", dockEsbConfig.getSysName(), dockEsbConfig.getChannelNumName(), 
                        cacheInterface.getSeq(dockEsbConfig.getSysName() + ":esb"), dockEsbConfig.getSysPadd(), 
                        5, super.getKey0_Z(dockEsbConfig.getSysName(), 30)));

        // 请求报文非空字段校验
        if (!mshopDockEsbWMSP053000202ReqEntity.checkIsEmpty()) {
            logger.info(mshopDockEsbWMSP053000202ReqEntity.getMessage());
            mshopDockEsbWMSP053000202RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000006);
            return mshopDockEsbWMSP053000202RespEntity;
        }

        // 规定最大长度的字段
        if (!mshopDockEsbWMSP053000202ReqEntity.checkOverBit()) {
            logger.info(mshopDockEsbWMSP053000202ReqEntity.getMessage());
            mshopDockEsbWMSP053000202RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000009);
            return mshopDockEsbWMSP053000202RespEntity;
        }

        String reqJson = JsonUtil.mapToJson(mshopDockEsbWMSP053000202ReqEntity.getMshopDockEsbWMSP053000202ReqEntityMap());
        logger.info("金信微金融--对接服务层--ESB代理--理财销售系统--理财产品信息查询--理财产品详细信息查询--请求--实体--请求报文:" + reqJson);
        String respJson = LnrccHttpUtil.sendHttpEsb(dockEsbConfig.getHttpUrl(), reqJson, dockEsbConfig.getHttpEncode(), dockEsbConfig.getHttpMessageFormat(), dockEsbConfig.getHttpTimeOut());
        logger.info("金信微金融--对接服务层--ESB代理--理财销售系统--理财产品信息查询--理财产品详细信息查询--应答--实体--应答报文:" + respJson);
        if (super.isEmpty(respJson)) {
            return mshopDockEsbWMSP053000202RespEntity;
        }

        mshopDockEsbWMSP053000202RespEntity.setMshopDockEsbWMSP053000202RespEntityMap(JsonUtil.jsonToMap(respJson));
        return mshopDockEsbWMSP053000202RespEntity;
    }

    /**
     * @调用理财产品净值查询
     * @param mshopDockEsbWMSP053000203ReqEntity 金信微金融--对接服务层--ESB代理--理财销售系统--理财产品信息查询--理财产品净值查询--请求--实体
     * @return MshopDockEsbWMSP053000203RespEntity 金信微金融--对接服务层--ESB代理--理财销售系统--理财产品信息查询--理财产品净值查询--应答--实体
     * @throws Exception
     */
    public MshopDockEsbWMSP053000203RespEntity call03To859015(MshopDockEsbWMSP053000203ReqEntity mshopDockEsbWMSP053000203ReqEntity) throws Exception {

        // 金信微金融--对接服务层--ESB代理--理财销售系统--理财产品信息查询--理财产品净值查询--应答--实体
        MshopDockEsbWMSP053000203RespEntity mshopDockEsbWMSP053000203RespEntity = new MshopDockEsbWMSP053000203RespEntity();

        // 请求报文校验
        if (mshopDockEsbWMSP053000203ReqEntity == null) {
            logger.info(MessageConst.RETURN_MSG_0000000002);
            mshopDockEsbWMSP053000203RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000002);
            return mshopDockEsbWMSP053000203RespEntity;
        }

        // 配置报文头
        mshopDockEsbWMSP053000203ReqEntity.setMshopDockEsbCommonEntityMap(
                super.getEsbMessageReqHeadInfo(
                        "P0530002", "03", dockEsbConfig.getSysName(), dockEsbConfig.getChannelNumName(), 
                        cacheInterface.getSeq(dockEsbConfig.getSysName() + ":esb"), dockEsbConfig.getSysPadd(), 
                        5, super.getKey0_Z(dockEsbConfig.getSysName(), 30)));

        // 请求报文非空字段校验
        if (!mshopDockEsbWMSP053000203ReqEntity.checkIsEmpty()) {
            logger.info(mshopDockEsbWMSP053000203ReqEntity.getMessage());
            mshopDockEsbWMSP053000203RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000006);
            return mshopDockEsbWMSP053000203RespEntity;
        }

        // 规定最大长度的字段
        if (!mshopDockEsbWMSP053000203ReqEntity.checkOverBit()) {
            logger.info(mshopDockEsbWMSP053000203ReqEntity.getMessage());
            mshopDockEsbWMSP053000203RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000009);
            return mshopDockEsbWMSP053000203RespEntity;
        }

        String reqJson = JsonUtil.mapToJson(mshopDockEsbWMSP053000203ReqEntity.getMshopDockEsbWMSP053000203ReqEntityMap());
        logger.info("金信微金融--对接服务层--ESB代理--理财销售系统--理财产品信息查询--理财产品净值查询--请求--实体--请求报文:" + reqJson);
        String respJson = LnrccHttpUtil.sendHttpEsb(dockEsbConfig.getHttpUrl(), reqJson, dockEsbConfig.getHttpEncode(), dockEsbConfig.getHttpMessageFormat(), dockEsbConfig.getHttpTimeOut());
        logger.info("金信微金融--对接服务层--ESB代理--理财销售系统--理财产品信息查询--理财产品净值查询--应答--实体--应答报文:" + respJson);
        if (super.isEmpty(respJson)) {
            return mshopDockEsbWMSP053000203RespEntity;
        }

        mshopDockEsbWMSP053000203RespEntity.setMshopDockEsbWMSP053000203RespEntityMap(JsonUtil.jsonToMap(respJson));
        return mshopDockEsbWMSP053000203RespEntity;
    }

}
