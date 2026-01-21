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
import com.cn.lnrcc.mshop.dock.esb.entity.bss.MshopDockEsbBSSC022002201ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.bss.MshopDockEsbBSSC022002201RespEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.bss.MshopDockEsbBSSC022002202ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.bss.MshopDockEsbBSSC022002202RespEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.bss.MshopDockEsbBSSC022002203ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.bss.MshopDockEsbBSSC022002203RespEntity;
import com.cn.lnrcc.utils.http.LnrccHttpUtil;
import com.cn.lnrcc.utils.json.JsonUtil;

/**
 * @金信微金融--对接服务层--ESB代理--智能厅堂系统--填单信息维护--服务类
 * @author 包洪利
 */
@Service(interfaceClass = MshopDockEsbBSSC0220022Interface.class, timeout = 120000)
@Component
public class MshopDockEsbBSSC0220022Service extends MshopDockEsbBSSCommonService implements MshopDockEsbBSSC0220022Interface {

    private final static Logger logger = LoggerFactory.getLogger(MshopDockEsbBSSC0220022Service.class);

    /** 对接服务层--mshop对接服务层ESB代理服务群配置 */
    @Autowired
    private DockEsbConfig dockEsbConfig;

    /** Redis缓存服务 */
    @Reference(timeout = 120000)
    private CacheInterface cacheInterface;

    /**
     * @调用个人填单登记
     * @param mshopDockEsbBSSC022002201ReqEntity 金信微金融--对接服务层--ESB代理--智能厅堂系统--填单信息维护--个人填单登记--请求--实体
     * @return MshopDockEsbBSSC022002201RespEntity 金信微金融--对接服务层--ESB代理--智能厅堂系统--填单信息维护--个人填单登记--应答--实体
     * @throws Exception
     */
    public MshopDockEsbBSSC022002201RespEntity call01ToNXYCR005(MshopDockEsbBSSC022002201ReqEntity mshopDockEsbBSSC022002201ReqEntity) throws Exception {

        // 金信微金融--对接服务层--ESB代理--智能厅堂系统--填单信息维护--个人填单登记--应答--实体
        MshopDockEsbBSSC022002201RespEntity mshopDockEsbBSSC022002201RespEntity = new MshopDockEsbBSSC022002201RespEntity();

        // 请求报文校验
        if (mshopDockEsbBSSC022002201ReqEntity == null) {
            logger.info(MessageConst.RETURN_MSG_0000000002);
            mshopDockEsbBSSC022002201RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000002);
            return mshopDockEsbBSSC022002201RespEntity;
        }

        // 配置报文头
        mshopDockEsbBSSC022002201ReqEntity.setMshopDockEsbCommonEntityMap(
                super.getEsbMessageReqHeadInfo(
                        "C0220022", "01", dockEsbConfig.getSysName(), dockEsbConfig.getChannelNumName(), 
                        cacheInterface.getSeq(dockEsbConfig.getSysName() + ":esb"), dockEsbConfig.getSysPadd(), 
                        5, super.getKey0_Z(dockEsbConfig.getSysName(), 30)));

        // 请求报文非空字段校验
        if (!mshopDockEsbBSSC022002201ReqEntity.checkIsEmpty()) {
            logger.info(mshopDockEsbBSSC022002201ReqEntity.getMessage());
            mshopDockEsbBSSC022002201RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000006);
            return mshopDockEsbBSSC022002201RespEntity;
        }

        // 规定最大长度的字段
        if (!mshopDockEsbBSSC022002201ReqEntity.checkOverBit()) {
            logger.info(mshopDockEsbBSSC022002201ReqEntity.getMessage());
            mshopDockEsbBSSC022002201RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000009);
            return mshopDockEsbBSSC022002201RespEntity;
        }

        String reqJson = JsonUtil.mapToJson(mshopDockEsbBSSC022002201ReqEntity.getMshopDockEsbBSSC022002201ReqEntityMap());
        logger.info("金信微金融--对接服务层--ESB代理--智能厅堂系统--填单信息维护--个人填单登记--请求--实体--请求报文:" + reqJson);
        String respJson = LnrccHttpUtil.sendHttpEsb(dockEsbConfig.getHttpUrl(), reqJson, dockEsbConfig.getHttpEncode(), dockEsbConfig.getHttpMessageFormat(), dockEsbConfig.getHttpTimeOut());
        logger.info("金信微金融--对接服务层--ESB代理--智能厅堂系统--填单信息维护--个人填单登记--应答--实体--应答报文:" + respJson);
        if (super.isEmpty(respJson)) {
            return mshopDockEsbBSSC022002201RespEntity;
        }

        mshopDockEsbBSSC022002201RespEntity.setMshopDockEsbBSSC022002201RespEntityMap(JsonUtil.jsonToMap(respJson));
        return mshopDockEsbBSSC022002201RespEntity;
    }

    /**
     * @调用对公填单预约登记
     * @param mshopDockEsbBSSC022002202ReqEntity 金信微金融--对接服务层--ESB代理--智能厅堂系统--填单信息维护--对公填单预约登记--请求--实体
     * @return MshopDockEsbBSSC022002202RespEntity 金信微金融--对接服务层--ESB代理--智能厅堂系统--填单信息维护--对公填单预约登记--应答--实体
     * @throws Exception
     */
    public MshopDockEsbBSSC022002202RespEntity call02ToNXYCR009(MshopDockEsbBSSC022002202ReqEntity mshopDockEsbBSSC022002202ReqEntity) throws Exception {

        // 金信微金融--对接服务层--ESB代理--智能厅堂系统--填单信息维护--对公填单预约登记--应答--实体
        MshopDockEsbBSSC022002202RespEntity mshopDockEsbBSSC022002202RespEntity = new MshopDockEsbBSSC022002202RespEntity();

        // 请求报文校验
        if (mshopDockEsbBSSC022002202ReqEntity == null) {
            logger.info(MessageConst.RETURN_MSG_0000000002);
            mshopDockEsbBSSC022002202RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000002);
            return mshopDockEsbBSSC022002202RespEntity;
        }

        // 配置报文头
        mshopDockEsbBSSC022002202ReqEntity.setMshopDockEsbCommonEntityMap(
                super.getEsbMessageReqHeadInfo(
                        "C0220022", "02", dockEsbConfig.getSysName(), dockEsbConfig.getChannelNumName(), 
                        cacheInterface.getSeq(dockEsbConfig.getSysName() + ":esb"), dockEsbConfig.getSysPadd(), 
                        5, super.getKey0_Z(dockEsbConfig.getSysName(), 30)));

        // 请求报文非空字段校验
        if (!mshopDockEsbBSSC022002202ReqEntity.checkIsEmpty()) {
            logger.info(mshopDockEsbBSSC022002202ReqEntity.getMessage());
            mshopDockEsbBSSC022002202RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000006);
            return mshopDockEsbBSSC022002202RespEntity;
        }

        // 规定最大长度的字段
        if (!mshopDockEsbBSSC022002202ReqEntity.checkOverBit()) {
            logger.info(mshopDockEsbBSSC022002202ReqEntity.getMessage());
            mshopDockEsbBSSC022002202RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000009);
            return mshopDockEsbBSSC022002202RespEntity;
        }

        String reqJson = JsonUtil.mapToJson(mshopDockEsbBSSC022002202ReqEntity.getMshopDockEsbBSSC022002202ReqEntityMap());
        logger.info("金信微金融--对接服务层--ESB代理--智能厅堂系统--填单信息维护--对公填单预约登记--请求--实体--请求报文:" + reqJson);
        String respJson = LnrccHttpUtil.sendHttpEsb(dockEsbConfig.getHttpUrl(), reqJson, dockEsbConfig.getHttpEncode(), dockEsbConfig.getHttpMessageFormat(), dockEsbConfig.getHttpTimeOut());
        logger.info("金信微金融--对接服务层--ESB代理--智能厅堂系统--填单信息维护--对公填单预约登记--应答--实体--应答报文:" + respJson);
        if (super.isEmpty(respJson)) {
            return mshopDockEsbBSSC022002202RespEntity;
        }

        mshopDockEsbBSSC022002202RespEntity.setMshopDockEsbBSSC022002202RespEntityMap(JsonUtil.jsonToMap(respJson));
        return mshopDockEsbBSSC022002202RespEntity;
    }

    /**
     * @调用对公客户辅助信息预约预填
     * @param mshopDockEsbBSSC022002203ReqEntity 金信微金融--对接服务层--ESB代理--智能厅堂系统--填单信息维护--对公客户辅助信息预约预填--请求--实体
     * @return MshopDockEsbBSSC022002203RespEntity 金信微金融--对接服务层--ESB代理--智能厅堂系统--填单信息维护--对公客户辅助信息预约预填--应答--实体
     * @throws Exception
     */
    public MshopDockEsbBSSC022002203RespEntity call03ToNXYCR012(MshopDockEsbBSSC022002203ReqEntity mshopDockEsbBSSC022002203ReqEntity) throws Exception {

        // 金信微金融--对接服务层--ESB代理--智能厅堂系统--填单信息维护--对公客户辅助信息预约预填--应答--实体
        MshopDockEsbBSSC022002203RespEntity mshopDockEsbBSSC022002203RespEntity = new MshopDockEsbBSSC022002203RespEntity();

        // 请求报文校验
        if (mshopDockEsbBSSC022002203ReqEntity == null) {
            logger.info(MessageConst.RETURN_MSG_0000000002);
            mshopDockEsbBSSC022002203RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000002);
            return mshopDockEsbBSSC022002203RespEntity;
        }

        // 配置报文头
        mshopDockEsbBSSC022002203ReqEntity.setMshopDockEsbCommonEntityMap(
                super.getEsbMessageReqHeadInfo(
                        "C0220022", "03", dockEsbConfig.getSysName(), dockEsbConfig.getChannelNumName(), 
                        cacheInterface.getSeq(dockEsbConfig.getSysName() + ":esb"), dockEsbConfig.getSysPadd(), 
                        5, super.getKey0_Z(dockEsbConfig.getSysName(), 30)));

        // 请求报文非空字段校验
        if (!mshopDockEsbBSSC022002203ReqEntity.checkIsEmpty()) {
            logger.info(mshopDockEsbBSSC022002203ReqEntity.getMessage());
            mshopDockEsbBSSC022002203RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000006);
            return mshopDockEsbBSSC022002203RespEntity;
        }

        // 规定最大长度的字段
        if (!mshopDockEsbBSSC022002203ReqEntity.checkOverBit()) {
            logger.info(mshopDockEsbBSSC022002203ReqEntity.getMessage());
            mshopDockEsbBSSC022002203RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000009);
            return mshopDockEsbBSSC022002203RespEntity;
        }

        String reqJson = JsonUtil.mapToJson(mshopDockEsbBSSC022002203ReqEntity.getMshopDockEsbBSSC022002203ReqEntityMap());
        logger.info("金信微金融--对接服务层--ESB代理--智能厅堂系统--填单信息维护--对公客户辅助信息预约预填--请求--实体--请求报文:" + reqJson);
        String respJson = LnrccHttpUtil.sendHttpEsb(dockEsbConfig.getHttpUrl(), reqJson, dockEsbConfig.getHttpEncode(), dockEsbConfig.getHttpMessageFormat(), dockEsbConfig.getHttpTimeOut());
        logger.info("金信微金融--对接服务层--ESB代理--智能厅堂系统--填单信息维护--对公客户辅助信息预约预填--应答--实体--应答报文:" + respJson);
        if (super.isEmpty(respJson)) {
            return mshopDockEsbBSSC022002203RespEntity;
        }

        mshopDockEsbBSSC022002203RespEntity.setMshopDockEsbBSSC022002203RespEntityMap(JsonUtil.jsonToMap(respJson));
        return mshopDockEsbBSSC022002203RespEntity;
    }

}
