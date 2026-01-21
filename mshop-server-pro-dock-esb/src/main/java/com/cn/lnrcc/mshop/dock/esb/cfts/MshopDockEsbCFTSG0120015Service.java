package com.cn.lnrcc.mshop.dock.esb.cfts;

import org.apache.dubbo.config.annotation.Reference;
import org.apache.dubbo.config.annotation.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.cn.lnrcc.mshop.common.MessageConst;
import com.cn.lnrcc.mshop.config.DockEsbConfig;
import com.cn.lnrcc.mshop.dock.esb.entity.cfts.MshopDockEsbCFTSG012001502ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.cfts.MshopDockEsbCFTSG012001502RespEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.cfts.MshopDockEsbCFTSG012001503ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.cfts.MshopDockEsbCFTSG012001503RespEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.cfts.MshopDockEsbCFTSG012001504ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.cfts.MshopDockEsbCFTSG012001504RespEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.cfts.MshopDockEsbCFTSG012001505ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.cfts.MshopDockEsbCFTSG012001505RespEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.cfts.MshopDockEsbCFTSG012001506ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.cfts.MshopDockEsbCFTSG012001506RespEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.cfts.MshopDockEsbCFTSG012001507ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.cfts.MshopDockEsbCFTSG012001507RespEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.cfts.MshopDockEsbCFTSG012001508ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.cfts.MshopDockEsbCFTSG012001508RespEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.cfts.MshopDockEsbCFTSG012001509ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.cfts.MshopDockEsbCFTSG012001509RespEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.cfts.MshopDockEsbCFTSG012001510ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.cfts.MshopDockEsbCFTSG012001510RespEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.cfts.MshopDockEsbCFTSG012001511ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.cfts.MshopDockEsbCFTSG012001511RespEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.cfts.MshopDockEsbCFTSG012001512ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.cfts.MshopDockEsbCFTSG012001512RespEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.cfts.MshopDockEsbCFTSG012001513ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.cfts.MshopDockEsbCFTSG012001513RespEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.cfts.MshopDockEsbCFTSG012001514ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.cfts.MshopDockEsbCFTSG012001514RespEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.cfts.MshopDockEsbCFTSG012001515ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.cfts.MshopDockEsbCFTSG012001515RespEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.cfts.MshopDockEsbCFTSG012001516ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.cfts.MshopDockEsbCFTSG012001516RespEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.cfts.MshopDockEsbCFTSG012001517ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.cfts.MshopDockEsbCFTSG012001517RespEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.cfts.MshopDockEsbCFTSG012001518ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.cfts.MshopDockEsbCFTSG012001518RespEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.cfts.MshopDockEsbCFTSG012001519ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.cfts.MshopDockEsbCFTSG012001519RespEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.cfts.MshopDockEsbCFTSG012001520ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.cfts.MshopDockEsbCFTSG012001520RespEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.cfts.MshopDockEsbCFTSG012001521ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.cfts.MshopDockEsbCFTSG012001521RespEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.cfts.MshopDockEsbCFTSG012001522ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.cfts.MshopDockEsbCFTSG012001522RespEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.cfts.MshopDockEsbCFTSG012001523ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.cfts.MshopDockEsbCFTSG012001523RespEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.cfts.MshopDockEsbCFTSG012001524ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.cfts.MshopDockEsbCFTSG012001524RespEntity;
import com.cn.lnrcc.mshop.plug.redis.CacheInterface;
import com.cn.lnrcc.mshop.dock.esb.entity.cfts.MshopDockEsbCFTSG012001525ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.cfts.MshopDockEsbCFTSG012001525RespEntity;
import com.cn.lnrcc.utils.http.LnrccHttpUtil;
import com.cn.lnrcc.utils.json.JsonUtil;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @金信微金融--对接服务层--ESB代理--线上营业厅--线上营业厅业务管理--服务类
 * @author 包洪利
 */
@Service(interfaceClass = MshopDockEsbCFTSG0120015Interface.class, timeout = 120000)
@Component
public class MshopDockEsbCFTSG0120015Service extends MshopDockEsbCFTSCommonService implements MshopDockEsbCFTSG0120015Interface {

    private final static Logger logger = LoggerFactory.getLogger(MshopDockEsbCFTSG0120015Service.class);

    /** 对接服务层--mshop对接服务层ESB代理服务群配置 */
    @Autowired
    private DockEsbConfig dockEsbConfig;

    /** 金信微金融插件层Redis缓存服务群--Redis缓存服务接口 */
    @Reference(timeout = 120000)
    private CacheInterface cacheInterface;

    /**
     * @调用用户申请
     * @param mshopDockEsbCFTSG012001524ReqEntity 金信微金融--对接服务层--ESB代理--线上营业厅--线上营业厅业务管理--用户申请--请求--实体
     * @return MshopDockEsbCFTSG012001524RespEntity 金信微金融--对接服务层--ESB代理--线上营业厅--线上营业厅业务管理--用户申请--应答--实体
     * @throws Exception
     */
    public MshopDockEsbCFTSG012001524RespEntity call24ToCTFS009(MshopDockEsbCFTSG012001524ReqEntity mshopDockEsbCFTSG012001524ReqEntity) throws Exception {

        // 金信微金融--对接服务层--ESB代理--线上营业厅--线上营业厅业务管理--用户申请--应答--实体
        MshopDockEsbCFTSG012001524RespEntity mshopDockEsbCFTSG012001524RespEntity = new MshopDockEsbCFTSG012001524RespEntity();

        // 请求报文校验
        if (mshopDockEsbCFTSG012001524ReqEntity == null) {
            logger.info(MessageConst.RETURN_MSG_0000000002);
            mshopDockEsbCFTSG012001524RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000002);
            return mshopDockEsbCFTSG012001524RespEntity;
        }

        // 配置报文头
        mshopDockEsbCFTSG012001524ReqEntity.setMshopDockEsbCommonEntityMap(
                super.getEsbMessageReqHeadInfo(
                        "G0120015", "24", dockEsbConfig.getSysName(), dockEsbConfig.getChannelNumName(), 
                        cacheInterface.getSeq(dockEsbConfig.getSysName() + ":esb"), dockEsbConfig.getSysPadd(), 
                        5, super.getKey0_Z(dockEsbConfig.getSysName(), 30)));

        // 请求报文非空字段校验
        if (!mshopDockEsbCFTSG012001524ReqEntity.checkIsEmpty()) {
            logger.info(mshopDockEsbCFTSG012001524ReqEntity.getMessage());
            mshopDockEsbCFTSG012001524RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000006);
            return mshopDockEsbCFTSG012001524RespEntity;
        }

        // 规定最大长度的字段
        if (!mshopDockEsbCFTSG012001524ReqEntity.checkOverBit()) {
            logger.info(mshopDockEsbCFTSG012001524ReqEntity.getMessage());
            mshopDockEsbCFTSG012001524RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000009);
            return mshopDockEsbCFTSG012001524RespEntity;
        }

        String reqJson = JsonUtil.mapToJson(mshopDockEsbCFTSG012001524ReqEntity.getMshopDockEsbCFTSG012001524ReqEntityMap());
        logger.info("金信微金融--对接服务层--ESB代理--线上营业厅--线上营业厅业务管理--用户申请--请求--实体--请求报文:" + reqJson);
        String respJson = LnrccHttpUtil.sendHttpEsb(dockEsbConfig.getHttpUrlDirectcCFTS(), reqJson, dockEsbConfig.getHttpEncode(), dockEsbConfig.getHttpMessageFormat(), dockEsbConfig.getHttpTimeOut());
        logger.info("金信微金融--对接服务层--ESB代理--线上营业厅--线上营业厅业务管理--用户申请--应答--实体--应答报文:" + respJson);
        if (super.isEmpty(respJson)) {
            return mshopDockEsbCFTSG012001524RespEntity;
        }

        mshopDockEsbCFTSG012001524RespEntity.setMshopDockEsbCFTSG012001524RespEntityMap(JsonUtil.jsonToMap(respJson));
        return mshopDockEsbCFTSG012001524RespEntity;
    }

    /**
     * @调用客户加入会议成功
     * @param mshopDockEsbCFTSG012001502ReqEntity 金信微金融--对接服务层--ESB代理--线上营业厅--线上营业厅业务管理--客户加入会议成功--请求--实体
     * @return MshopDockEsbCFTSG012001502RespEntity 金信微金融--对接服务层--ESB代理--线上营业厅--线上营业厅业务管理--客户加入会议成功--应答--实体
     * @throws Exception
     */
    public MshopDockEsbCFTSG012001502RespEntity call02ToC003(MshopDockEsbCFTSG012001502ReqEntity mshopDockEsbCFTSG012001502ReqEntity) throws Exception {

        // 金信微金融--对接服务层--ESB代理--线上营业厅--线上营业厅业务管理--客户加入会议成功--应答--实体
        MshopDockEsbCFTSG012001502RespEntity mshopDockEsbCFTSG012001502RespEntity = new MshopDockEsbCFTSG012001502RespEntity();

        // 请求报文校验
        if (mshopDockEsbCFTSG012001502ReqEntity == null) {
            logger.info(MessageConst.RETURN_MSG_0000000002);
            mshopDockEsbCFTSG012001502RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000002);
            return mshopDockEsbCFTSG012001502RespEntity;
        }

        // 配置报文头
        mshopDockEsbCFTSG012001502ReqEntity.setMshopDockEsbCommonEntityMap(
                super.getEsbMessageReqHeadInfo(
                        "G0120015", "02", dockEsbConfig.getSysName(), dockEsbConfig.getChannelNumName(), 
                        cacheInterface.getSeq(dockEsbConfig.getSysName() + ":esb"), dockEsbConfig.getSysPadd(), 
                        5, super.getKey0_Z(dockEsbConfig.getSysName(), 30)));

        // 请求报文非空字段校验
        if (!mshopDockEsbCFTSG012001502ReqEntity.checkIsEmpty()) {
            logger.info(mshopDockEsbCFTSG012001502ReqEntity.getMessage());
            mshopDockEsbCFTSG012001502RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000006);
            return mshopDockEsbCFTSG012001502RespEntity;
        }

        // 规定最大长度的字段
        if (!mshopDockEsbCFTSG012001502ReqEntity.checkOverBit()) {
            logger.info(mshopDockEsbCFTSG012001502ReqEntity.getMessage());
            mshopDockEsbCFTSG012001502RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000009);
            return mshopDockEsbCFTSG012001502RespEntity;
        }

        String reqJson = JsonUtil.mapToJson(mshopDockEsbCFTSG012001502ReqEntity.getMshopDockEsbCFTSG012001502ReqEntityMap());
        logger.info("金信微金融--对接服务层--ESB代理--线上营业厅--线上营业厅业务管理--客户加入会议成功--请求--实体--请求报文:" + reqJson);
        String respJson = LnrccHttpUtil.sendHttpEsb(dockEsbConfig.getHttpUrlDirectcCFTS(), reqJson, dockEsbConfig.getHttpEncode(), dockEsbConfig.getHttpMessageFormat(), dockEsbConfig.getHttpTimeOut());
        logger.info("金信微金融--对接服务层--ESB代理--线上营业厅--线上营业厅业务管理--客户加入会议成功--应答--实体--应答报文:" + respJson);
        if (super.isEmpty(respJson)) {
            return mshopDockEsbCFTSG012001502RespEntity;
        }

        mshopDockEsbCFTSG012001502RespEntity.setMshopDockEsbCFTSG012001502RespEntityMap(JsonUtil.jsonToMap(respJson));
        return mshopDockEsbCFTSG012001502RespEntity;
    }

    /**
     * @调用客户离开
     * @param mshopDockEsbCFTSG012001503ReqEntity 金信微金融--对接服务层--ESB代理--线上营业厅--线上营业厅业务管理--客户离开--请求--实体
     * @return MshopDockEsbCFTSG012001503RespEntity 金信微金融--对接服务层--ESB代理--线上营业厅--线上营业厅业务管理--客户离开--应答--实体
     * @throws Exception
     */
    public MshopDockEsbCFTSG012001503RespEntity call03ToC901(MshopDockEsbCFTSG012001503ReqEntity mshopDockEsbCFTSG012001503ReqEntity) throws Exception {

        // 金信微金融--对接服务层--ESB代理--线上营业厅--线上营业厅业务管理--客户离开--应答--实体
        MshopDockEsbCFTSG012001503RespEntity mshopDockEsbCFTSG012001503RespEntity = new MshopDockEsbCFTSG012001503RespEntity();

        // 请求报文校验
        if (mshopDockEsbCFTSG012001503ReqEntity == null) {
            logger.info(MessageConst.RETURN_MSG_0000000002);
            mshopDockEsbCFTSG012001503RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000002);
            return mshopDockEsbCFTSG012001503RespEntity;
        }

        // 配置报文头
        mshopDockEsbCFTSG012001503ReqEntity.setMshopDockEsbCommonEntityMap(
                super.getEsbMessageReqHeadInfo(
                        "G0120015", "03", dockEsbConfig.getSysName(), dockEsbConfig.getChannelNumName(), 
                        cacheInterface.getSeq(dockEsbConfig.getSysName() + ":esb"), dockEsbConfig.getSysPadd(), 
                        5, super.getKey0_Z(dockEsbConfig.getSysName(), 30)));

        // 请求报文非空字段校验
        if (!mshopDockEsbCFTSG012001503ReqEntity.checkIsEmpty()) {
            logger.info(mshopDockEsbCFTSG012001503ReqEntity.getMessage());
            mshopDockEsbCFTSG012001503RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000006);
            return mshopDockEsbCFTSG012001503RespEntity;
        }

        // 规定最大长度的字段
        if (!mshopDockEsbCFTSG012001503ReqEntity.checkOverBit()) {
            logger.info(mshopDockEsbCFTSG012001503ReqEntity.getMessage());
            mshopDockEsbCFTSG012001503RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000009);
            return mshopDockEsbCFTSG012001503RespEntity;
        }

        String reqJson = JsonUtil.mapToJson(mshopDockEsbCFTSG012001503ReqEntity.getMshopDockEsbCFTSG012001503ReqEntityMap());
        logger.info("金信微金融--对接服务层--ESB代理--线上营业厅--线上营业厅业务管理--客户离开--请求--实体--请求报文:" + reqJson);
        String respJson = LnrccHttpUtil.sendHttpEsb(dockEsbConfig.getHttpUrlDirectcCFTS(), reqJson, dockEsbConfig.getHttpEncode(), dockEsbConfig.getHttpMessageFormat(), dockEsbConfig.getHttpTimeOut());
        logger.info("金信微金融--对接服务层--ESB代理--线上营业厅--线上营业厅业务管理--客户离开--应答--实体--应答报文:" + respJson);
        if (super.isEmpty(respJson)) {
            return mshopDockEsbCFTSG012001503RespEntity;
        }

        mshopDockEsbCFTSG012001503RespEntity.setMshopDockEsbCFTSG012001503RespEntityMap(JsonUtil.jsonToMap(respJson));
        return mshopDockEsbCFTSG012001503RespEntity;
    }

    /**
     * @调用现场照片信息接收
     * @param mshopDockEsbCFTSG012001504ReqEntity 金信微金融--对接服务层--ESB代理--线上营业厅--线上营业厅业务管理--现场照片信息接收--请求--实体
     * @return MshopDockEsbCFTSG012001504RespEntity 金信微金融--对接服务层--ESB代理--线上营业厅--线上营业厅业务管理--现场照片信息接收--应答--实体
     * @throws Exception
     */
    public MshopDockEsbCFTSG012001504RespEntity call04ToC004(MshopDockEsbCFTSG012001504ReqEntity mshopDockEsbCFTSG012001504ReqEntity) throws Exception {

        // 金信微金融--对接服务层--ESB代理--线上营业厅--线上营业厅业务管理--现场照片信息接收--应答--实体
        MshopDockEsbCFTSG012001504RespEntity mshopDockEsbCFTSG012001504RespEntity = new MshopDockEsbCFTSG012001504RespEntity();

        // 请求报文校验
        if (mshopDockEsbCFTSG012001504ReqEntity == null) {
            logger.info(MessageConst.RETURN_MSG_0000000002);
            mshopDockEsbCFTSG012001504RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000002);
            return mshopDockEsbCFTSG012001504RespEntity;
        }

        // 配置报文头
        mshopDockEsbCFTSG012001504ReqEntity.setMshopDockEsbCommonEntityMap(
                super.getEsbMessageReqHeadInfo(
                        "G0120015", "04", dockEsbConfig.getSysName(), dockEsbConfig.getChannelNumName(), 
                        cacheInterface.getSeq(dockEsbConfig.getSysName() + ":esb"), dockEsbConfig.getSysPadd(), 
                        5, super.getKey0_Z(dockEsbConfig.getSysName(), 30)));

        // 请求报文非空字段校验
        if (!mshopDockEsbCFTSG012001504ReqEntity.checkIsEmpty()) {
            logger.info(mshopDockEsbCFTSG012001504ReqEntity.getMessage());
            mshopDockEsbCFTSG012001504RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000006);
            return mshopDockEsbCFTSG012001504RespEntity;
        }

        // 规定最大长度的字段
        if (!mshopDockEsbCFTSG012001504ReqEntity.checkOverBit()) {
            logger.info(mshopDockEsbCFTSG012001504ReqEntity.getMessage());
            mshopDockEsbCFTSG012001504RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000009);
            return mshopDockEsbCFTSG012001504RespEntity;
        }

        String reqJson = JsonUtil.mapToJson(mshopDockEsbCFTSG012001504ReqEntity.getMshopDockEsbCFTSG012001504ReqEntityMap());
        logger.info("金信微金融--对接服务层--ESB代理--线上营业厅--线上营业厅业务管理--现场照片信息接收--请求--实体--请求报文:" + reqJson);
        String respJson = LnrccHttpUtil.sendHttpEsb(dockEsbConfig.getHttpUrlDirectcCFTS(), reqJson, dockEsbConfig.getHttpEncode(), dockEsbConfig.getHttpMessageFormat(), dockEsbConfig.getHttpTimeOut());
        logger.info("金信微金融--对接服务层--ESB代理--线上营业厅--线上营业厅业务管理--现场照片信息接收--应答--实体--应答报文:" + respJson);
        if (super.isEmpty(respJson)) {
            return mshopDockEsbCFTSG012001504RespEntity;
        }

        mshopDockEsbCFTSG012001504RespEntity.setMshopDockEsbCFTSG012001504RespEntityMap(JsonUtil.jsonToMap(respJson));
        return mshopDockEsbCFTSG012001504RespEntity;
    }

    /**
     * @调用客户端确认协议
     * @param mshopDockEsbCFTSG012001505ReqEntity 金信微金融--对接服务层--ESB代理--线上营业厅--线上营业厅业务管理--客户端确认协议--请求--实体
     * @return MshopDockEsbCFTSG012001505RespEntity 金信微金融--对接服务层--ESB代理--线上营业厅--线上营业厅业务管理--客户端确认协议--应答--实体
     * @throws Exception
     */
    public MshopDockEsbCFTSG012001505RespEntity call05ToC101(MshopDockEsbCFTSG012001505ReqEntity mshopDockEsbCFTSG012001505ReqEntity) throws Exception {

        // 金信微金融--对接服务层--ESB代理--线上营业厅--线上营业厅业务管理--客户端确认协议--应答--实体
        MshopDockEsbCFTSG012001505RespEntity mshopDockEsbCFTSG012001505RespEntity = new MshopDockEsbCFTSG012001505RespEntity();

        // 请求报文校验
        if (mshopDockEsbCFTSG012001505ReqEntity == null) {
            logger.info(MessageConst.RETURN_MSG_0000000002);
            mshopDockEsbCFTSG012001505RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000002);
            return mshopDockEsbCFTSG012001505RespEntity;
        }

        // 配置报文头
        mshopDockEsbCFTSG012001505ReqEntity.setMshopDockEsbCommonEntityMap(
                super.getEsbMessageReqHeadInfo(
                        "G0120015", "05", dockEsbConfig.getSysName(), dockEsbConfig.getChannelNumName(), 
                        cacheInterface.getSeq(dockEsbConfig.getSysName() + ":esb"), dockEsbConfig.getSysPadd(), 
                        5, super.getKey0_Z(dockEsbConfig.getSysName(), 30)));

        // 请求报文非空字段校验
        if (!mshopDockEsbCFTSG012001505ReqEntity.checkIsEmpty()) {
            logger.info(mshopDockEsbCFTSG012001505ReqEntity.getMessage());
            mshopDockEsbCFTSG012001505RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000006);
            return mshopDockEsbCFTSG012001505RespEntity;
        }

        // 规定最大长度的字段
        if (!mshopDockEsbCFTSG012001505ReqEntity.checkOverBit()) {
            logger.info(mshopDockEsbCFTSG012001505ReqEntity.getMessage());
            mshopDockEsbCFTSG012001505RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000009);
            return mshopDockEsbCFTSG012001505RespEntity;
        }

        String reqJson = JsonUtil.mapToJson(mshopDockEsbCFTSG012001505ReqEntity.getMshopDockEsbCFTSG012001505ReqEntityMap());
        logger.info("金信微金融--对接服务层--ESB代理--线上营业厅--线上营业厅业务管理--客户端确认协议--请求--实体--请求报文:" + reqJson);
        String respJson = LnrccHttpUtil.sendHttpEsb(dockEsbConfig.getHttpUrlDirectcCFTS(), reqJson, dockEsbConfig.getHttpEncode(), dockEsbConfig.getHttpMessageFormat(), dockEsbConfig.getHttpTimeOut());
        logger.info("金信微金融--对接服务层--ESB代理--线上营业厅--线上营业厅业务管理--客户端确认协议--应答--实体--应答报文:" + respJson);
        if (super.isEmpty(respJson)) {
            return mshopDockEsbCFTSG012001505RespEntity;
        }

        mshopDockEsbCFTSG012001505RespEntity.setMshopDockEsbCFTSG012001505RespEntityMap(JsonUtil.jsonToMap(respJson));
        return mshopDockEsbCFTSG012001505RespEntity;
    }

    /**
     * @调用身份证确认
     * @param mshopDockEsbCFTSG012001506ReqEntity 金信微金融--对接服务层--ESB代理--线上营业厅--线上营业厅业务管理--身份证确认--请求--实体
     * @return MshopDockEsbCFTSG012001506RespEntity 金信微金融--对接服务层--ESB代理--线上营业厅--线上营业厅业务管理--身份证确认--应答--实体
     * @throws Exception
     */
    public MshopDockEsbCFTSG012001506RespEntity call06ToC102(MshopDockEsbCFTSG012001506ReqEntity mshopDockEsbCFTSG012001506ReqEntity) throws Exception {

        // 金信微金融--对接服务层--ESB代理--线上营业厅--线上营业厅业务管理--身份证确认--应答--实体
        MshopDockEsbCFTSG012001506RespEntity mshopDockEsbCFTSG012001506RespEntity = new MshopDockEsbCFTSG012001506RespEntity();

        // 请求报文校验
        if (mshopDockEsbCFTSG012001506ReqEntity == null) {
            logger.info(MessageConst.RETURN_MSG_0000000002);
            mshopDockEsbCFTSG012001506RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000002);
            return mshopDockEsbCFTSG012001506RespEntity;
        }

        // 配置报文头
        mshopDockEsbCFTSG012001506ReqEntity.setMshopDockEsbCommonEntityMap(
                super.getEsbMessageReqHeadInfo(
                        "G0120015", "06", dockEsbConfig.getSysName(), dockEsbConfig.getChannelNumName(), 
                        cacheInterface.getSeq(dockEsbConfig.getSysName() + ":esb"), dockEsbConfig.getSysPadd(), 
                        5, super.getKey0_Z(dockEsbConfig.getSysName(), 30)));

        // 请求报文非空字段校验
        if (!mshopDockEsbCFTSG012001506ReqEntity.checkIsEmpty()) {
            logger.info(mshopDockEsbCFTSG012001506ReqEntity.getMessage());
            mshopDockEsbCFTSG012001506RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000006);
            return mshopDockEsbCFTSG012001506RespEntity;
        }

        // 规定最大长度的字段
        if (!mshopDockEsbCFTSG012001506ReqEntity.checkOverBit()) {
            logger.info(mshopDockEsbCFTSG012001506ReqEntity.getMessage());
            mshopDockEsbCFTSG012001506RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000009);
            return mshopDockEsbCFTSG012001506RespEntity;
        }

        String reqJson = JsonUtil.mapToJson(mshopDockEsbCFTSG012001506ReqEntity.getMshopDockEsbCFTSG012001506ReqEntityMap());
        logger.info("金信微金融--对接服务层--ESB代理--线上营业厅--线上营业厅业务管理--身份证确认--请求--实体--请求报文:" + reqJson);
        String respJson = LnrccHttpUtil.sendHttpEsb(dockEsbConfig.getHttpUrlDirectcCFTS(), reqJson, dockEsbConfig.getHttpEncode(), dockEsbConfig.getHttpMessageFormat(), dockEsbConfig.getHttpTimeOut());
        logger.info("金信微金融--对接服务层--ESB代理--线上营业厅--线上营业厅业务管理--身份证确认--应答--实体--应答报文:" + respJson);
        if (super.isEmpty(respJson)) {
            return mshopDockEsbCFTSG012001506RespEntity;
        }

        mshopDockEsbCFTSG012001506RespEntity.setMshopDockEsbCFTSG012001506RespEntityMap(JsonUtil.jsonToMap(respJson));
        return mshopDockEsbCFTSG012001506RespEntity;
    }

    /**
     * @调用账号信息确认
     * @param mshopDockEsbCFTSG012001507ReqEntity 金信微金融--对接服务层--ESB代理--线上营业厅--线上营业厅业务管理--账号信息确认--请求--实体
     * @return MshopDockEsbCFTSG012001507RespEntity 金信微金融--对接服务层--ESB代理--线上营业厅--线上营业厅业务管理--账号信息确认--应答--实体
     * @throws Exception
     */
    public MshopDockEsbCFTSG012001507RespEntity call07ToC103(MshopDockEsbCFTSG012001507ReqEntity mshopDockEsbCFTSG012001507ReqEntity) throws Exception {

        // 金信微金融--对接服务层--ESB代理--线上营业厅--线上营业厅业务管理--账号信息确认--应答--实体
        MshopDockEsbCFTSG012001507RespEntity mshopDockEsbCFTSG012001507RespEntity = new MshopDockEsbCFTSG012001507RespEntity();

        // 请求报文校验
        if (mshopDockEsbCFTSG012001507ReqEntity == null) {
            logger.info(MessageConst.RETURN_MSG_0000000002);
            mshopDockEsbCFTSG012001507RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000002);
            return mshopDockEsbCFTSG012001507RespEntity;
        }

        // 配置报文头
        mshopDockEsbCFTSG012001507ReqEntity.setMshopDockEsbCommonEntityMap(
                super.getEsbMessageReqHeadInfo(
                        "G0120015", "07", dockEsbConfig.getSysName(), dockEsbConfig.getChannelNumName(), 
                        cacheInterface.getSeq(dockEsbConfig.getSysName() + ":esb"), dockEsbConfig.getSysPadd(), 
                        5, super.getKey0_Z(dockEsbConfig.getSysName(), 30)));

        // 请求报文非空字段校验
        if (!mshopDockEsbCFTSG012001507ReqEntity.checkIsEmpty()) {
            logger.info(mshopDockEsbCFTSG012001507ReqEntity.getMessage());
            mshopDockEsbCFTSG012001507RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000006);
            return mshopDockEsbCFTSG012001507RespEntity;
        }

        // 规定最大长度的字段
        if (!mshopDockEsbCFTSG012001507ReqEntity.checkOverBit()) {
            logger.info(mshopDockEsbCFTSG012001507ReqEntity.getMessage());
            mshopDockEsbCFTSG012001507RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000009);
            return mshopDockEsbCFTSG012001507RespEntity;
        }

        String reqJson = JsonUtil.mapToJson(mshopDockEsbCFTSG012001507ReqEntity.getMshopDockEsbCFTSG012001507ReqEntityMap());
        logger.info("金信微金融--对接服务层--ESB代理--线上营业厅--线上营业厅业务管理--账号信息确认--请求--实体--请求报文:" + reqJson);
        String respJson = LnrccHttpUtil.sendHttpEsb(dockEsbConfig.getHttpUrlDirectcCFTS(), reqJson, dockEsbConfig.getHttpEncode(), dockEsbConfig.getHttpMessageFormat(), dockEsbConfig.getHttpTimeOut());
        logger.info("金信微金融--对接服务层--ESB代理--线上营业厅--线上营业厅业务管理--账号信息确认--应答--实体--应答报文:" + respJson);
        if (super.isEmpty(respJson)) {
            return mshopDockEsbCFTSG012001507RespEntity;
        }

        mshopDockEsbCFTSG012001507RespEntity.setMshopDockEsbCFTSG012001507RespEntityMap(JsonUtil.jsonToMap(respJson));
        return mshopDockEsbCFTSG012001507RespEntity;
    }

    /**
     * @调用密码验证确认
     * @param mshopDockEsbCFTSG012001508ReqEntity 金信微金融--对接服务层--ESB代理--线上营业厅--线上营业厅业务管理--密码验证确认--请求--实体
     * @return MshopDockEsbCFTSG012001508RespEntity 金信微金融--对接服务层--ESB代理--线上营业厅--线上营业厅业务管理--密码验证确认--应答--实体
     * @throws Exception
     */
    public MshopDockEsbCFTSG012001508RespEntity call08ToC104(MshopDockEsbCFTSG012001508ReqEntity mshopDockEsbCFTSG012001508ReqEntity) throws Exception {

        // 金信微金融--对接服务层--ESB代理--线上营业厅--线上营业厅业务管理--密码验证确认--应答--实体
        MshopDockEsbCFTSG012001508RespEntity mshopDockEsbCFTSG012001508RespEntity = new MshopDockEsbCFTSG012001508RespEntity();

        // 请求报文校验
        if (mshopDockEsbCFTSG012001508ReqEntity == null) {
            logger.info(MessageConst.RETURN_MSG_0000000002);
            mshopDockEsbCFTSG012001508RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000002);
            return mshopDockEsbCFTSG012001508RespEntity;
        }

        // 配置报文头
        mshopDockEsbCFTSG012001508ReqEntity.setMshopDockEsbCommonEntityMap(
                super.getEsbMessageReqHeadInfo(
                        "G0120015", "08", dockEsbConfig.getSysName(), dockEsbConfig.getChannelNumName(), 
                        cacheInterface.getSeq(dockEsbConfig.getSysName() + ":esb"), dockEsbConfig.getSysPadd(), 
                        5, super.getKey0_Z(dockEsbConfig.getSysName(), 30)));

        // 请求报文非空字段校验
        if (!mshopDockEsbCFTSG012001508ReqEntity.checkIsEmpty()) {
            logger.info(mshopDockEsbCFTSG012001508ReqEntity.getMessage());
            mshopDockEsbCFTSG012001508RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000006);
            return mshopDockEsbCFTSG012001508RespEntity;
        }

        // 规定最大长度的字段
        if (!mshopDockEsbCFTSG012001508ReqEntity.checkOverBit()) {
            logger.info(mshopDockEsbCFTSG012001508ReqEntity.getMessage());
            mshopDockEsbCFTSG012001508RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000009);
            return mshopDockEsbCFTSG012001508RespEntity;
        }

        String reqJson = JsonUtil.mapToJson(mshopDockEsbCFTSG012001508ReqEntity.getMshopDockEsbCFTSG012001508ReqEntityMap());
        logger.info("金信微金融--对接服务层--ESB代理--线上营业厅--线上营业厅业务管理--密码验证确认--请求--实体--请求报文:" + reqJson);
        String respJson = LnrccHttpUtil.sendHttpEsb(dockEsbConfig.getHttpUrlDirectcCFTS(), reqJson, dockEsbConfig.getHttpEncode(), dockEsbConfig.getHttpMessageFormat(), dockEsbConfig.getHttpTimeOut());
        logger.info("金信微金融--对接服务层--ESB代理--线上营业厅--线上营业厅业务管理--密码验证确认--应答--实体--应答报文:" + respJson);
        if (super.isEmpty(respJson)) {
            return mshopDockEsbCFTSG012001508RespEntity;
        }

        mshopDockEsbCFTSG012001508RespEntity.setMshopDockEsbCFTSG012001508RespEntityMap(JsonUtil.jsonToMap(respJson));
        return mshopDockEsbCFTSG012001508RespEntity;
    }

    /**
     * @调用密码重置确认
     * @param mshopDockEsbCFTSG012001509ReqEntity 金信微金融--对接服务层--ESB代理--线上营业厅--线上营业厅业务管理--密码重置确认--请求--实体
     * @return MshopDockEsbCFTSG012001509RespEntity 金信微金融--对接服务层--ESB代理--线上营业厅--线上营业厅业务管理--密码重置确认--应答--实体
     * @throws Exception
     */
    public MshopDockEsbCFTSG012001509RespEntity call09ToC105(MshopDockEsbCFTSG012001509ReqEntity mshopDockEsbCFTSG012001509ReqEntity) throws Exception {

        // 金信微金融--对接服务层--ESB代理--线上营业厅--线上营业厅业务管理--密码重置确认--应答--实体
        MshopDockEsbCFTSG012001509RespEntity mshopDockEsbCFTSG012001509RespEntity = new MshopDockEsbCFTSG012001509RespEntity();

        // 请求报文校验
        if (mshopDockEsbCFTSG012001509ReqEntity == null) {
            logger.info(MessageConst.RETURN_MSG_0000000002);
            mshopDockEsbCFTSG012001509RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000002);
            return mshopDockEsbCFTSG012001509RespEntity;
        }

        // 配置报文头
        mshopDockEsbCFTSG012001509ReqEntity.setMshopDockEsbCommonEntityMap(
                super.getEsbMessageReqHeadInfo(
                        "G0120015", "09", dockEsbConfig.getSysName(), dockEsbConfig.getChannelNumName(), 
                        cacheInterface.getSeq(dockEsbConfig.getSysName() + ":esb"), dockEsbConfig.getSysPadd(), 
                        5, super.getKey0_Z(dockEsbConfig.getSysName(), 30)));

        // 请求报文非空字段校验
        if (!mshopDockEsbCFTSG012001509ReqEntity.checkIsEmpty()) {
            logger.info(mshopDockEsbCFTSG012001509ReqEntity.getMessage());
            mshopDockEsbCFTSG012001509RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000006);
            return mshopDockEsbCFTSG012001509RespEntity;
        }

        // 规定最大长度的字段
        if (!mshopDockEsbCFTSG012001509ReqEntity.checkOverBit()) {
            logger.info(mshopDockEsbCFTSG012001509ReqEntity.getMessage());
            mshopDockEsbCFTSG012001509RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000009);
            return mshopDockEsbCFTSG012001509RespEntity;
        }

        String reqJson = JsonUtil.mapToJson(mshopDockEsbCFTSG012001509ReqEntity.getMshopDockEsbCFTSG012001509ReqEntityMap());
        logger.info("金信微金融--对接服务层--ESB代理--线上营业厅--线上营业厅业务管理--密码重置确认--请求--实体--请求报文:" + reqJson);
        String respJson = LnrccHttpUtil.sendHttpEsb(dockEsbConfig.getHttpUrlDirectcCFTS(), reqJson, dockEsbConfig.getHttpEncode(), dockEsbConfig.getHttpMessageFormat(), dockEsbConfig.getHttpTimeOut());
        logger.info("金信微金融--对接服务层--ESB代理--线上营业厅--线上营业厅业务管理--密码重置确认--应答--实体--应答报文:" + respJson);
        if (super.isEmpty(respJson)) {
            return mshopDockEsbCFTSG012001509RespEntity;
        }

        mshopDockEsbCFTSG012001509RespEntity.setMshopDockEsbCFTSG012001509RespEntityMap(JsonUtil.jsonToMap(respJson));
        return mshopDockEsbCFTSG012001509RespEntity;
    }

    /**
     * @调用手机号码确认
     * @param mshopDockEsbCFTSG012001510ReqEntity 金信微金融--对接服务层--ESB代理--线上营业厅--线上营业厅业务管理--手机号码确认--请求--实体
     * @return MshopDockEsbCFTSG012001510RespEntity 金信微金融--对接服务层--ESB代理--线上营业厅--线上营业厅业务管理--手机号码确认--应答--实体
     * @throws Exception
     */
    public MshopDockEsbCFTSG012001510RespEntity call10ToC1061(MshopDockEsbCFTSG012001510ReqEntity mshopDockEsbCFTSG012001510ReqEntity) throws Exception {

        // 金信微金融--对接服务层--ESB代理--线上营业厅--线上营业厅业务管理--手机号码确认--应答--实体
        MshopDockEsbCFTSG012001510RespEntity mshopDockEsbCFTSG012001510RespEntity = new MshopDockEsbCFTSG012001510RespEntity();

        // 请求报文校验
        if (mshopDockEsbCFTSG012001510ReqEntity == null) {
            logger.info(MessageConst.RETURN_MSG_0000000002);
            mshopDockEsbCFTSG012001510RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000002);
            return mshopDockEsbCFTSG012001510RespEntity;
        }

        // 配置报文头
        mshopDockEsbCFTSG012001510ReqEntity.setMshopDockEsbCommonEntityMap(
                super.getEsbMessageReqHeadInfo(
                        "G0120015", "10", dockEsbConfig.getSysName(), dockEsbConfig.getChannelNumName(), 
                        cacheInterface.getSeq(dockEsbConfig.getSysName() + ":esb"), dockEsbConfig.getSysPadd(), 
                        5, super.getKey0_Z(dockEsbConfig.getSysName(), 30)));

        // 请求报文非空字段校验
        if (!mshopDockEsbCFTSG012001510ReqEntity.checkIsEmpty()) {
            logger.info(mshopDockEsbCFTSG012001510ReqEntity.getMessage());
            mshopDockEsbCFTSG012001510RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000006);
            return mshopDockEsbCFTSG012001510RespEntity;
        }

        // 规定最大长度的字段
        if (!mshopDockEsbCFTSG012001510ReqEntity.checkOverBit()) {
            logger.info(mshopDockEsbCFTSG012001510ReqEntity.getMessage());
            mshopDockEsbCFTSG012001510RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000009);
            return mshopDockEsbCFTSG012001510RespEntity;
        }

        String reqJson = JsonUtil.mapToJson(mshopDockEsbCFTSG012001510ReqEntity.getMshopDockEsbCFTSG012001510ReqEntityMap());
        logger.info("金信微金融--对接服务层--ESB代理--线上营业厅--线上营业厅业务管理--手机号码确认--请求--实体--请求报文:" + reqJson);
        String respJson = LnrccHttpUtil.sendHttpEsb(dockEsbConfig.getHttpUrlDirectcCFTS(), reqJson, dockEsbConfig.getHttpEncode(), dockEsbConfig.getHttpMessageFormat(), dockEsbConfig.getHttpTimeOut());
        logger.info("金信微金融--对接服务层--ESB代理--线上营业厅--线上营业厅业务管理--手机号码确认--应答--实体--应答报文:" + respJson);
        if (super.isEmpty(respJson)) {
            return mshopDockEsbCFTSG012001510RespEntity;
        }

        mshopDockEsbCFTSG012001510RespEntity.setMshopDockEsbCFTSG012001510RespEntityMap(JsonUtil.jsonToMap(respJson));
        return mshopDockEsbCFTSG012001510RespEntity;
    }

    /**
     * @调用手机验证码确认
     * @param mshopDockEsbCFTSG012001511ReqEntity 金信微金融--对接服务层--ESB代理--线上营业厅--线上营业厅业务管理--手机验证码确认--请求--实体
     * @return MshopDockEsbCFTSG012001511RespEntity 金信微金融--对接服务层--ESB代理--线上营业厅--线上营业厅业务管理--手机验证码确认--应答--实体
     * @throws Exception
     */
    public MshopDockEsbCFTSG012001511RespEntity call11ToC1062(MshopDockEsbCFTSG012001511ReqEntity mshopDockEsbCFTSG012001511ReqEntity) throws Exception {

        // 金信微金融--对接服务层--ESB代理--线上营业厅--线上营业厅业务管理--手机验证码确认--应答--实体
        MshopDockEsbCFTSG012001511RespEntity mshopDockEsbCFTSG012001511RespEntity = new MshopDockEsbCFTSG012001511RespEntity();

        // 请求报文校验
        if (mshopDockEsbCFTSG012001511ReqEntity == null) {
            logger.info(MessageConst.RETURN_MSG_0000000002);
            mshopDockEsbCFTSG012001511RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000002);
            return mshopDockEsbCFTSG012001511RespEntity;
        }

        // 配置报文头
        mshopDockEsbCFTSG012001511ReqEntity.setMshopDockEsbCommonEntityMap(
                super.getEsbMessageReqHeadInfo(
                        "G0120015", "11", dockEsbConfig.getSysName(), dockEsbConfig.getChannelNumName(), 
                        cacheInterface.getSeq(dockEsbConfig.getSysName() + ":esb"), dockEsbConfig.getSysPadd(), 
                        5, super.getKey0_Z(dockEsbConfig.getSysName(), 30)));

        // 请求报文非空字段校验
        if (!mshopDockEsbCFTSG012001511ReqEntity.checkIsEmpty()) {
            logger.info(mshopDockEsbCFTSG012001511ReqEntity.getMessage());
            mshopDockEsbCFTSG012001511RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000006);
            return mshopDockEsbCFTSG012001511RespEntity;
        }

        // 规定最大长度的字段
        if (!mshopDockEsbCFTSG012001511ReqEntity.checkOverBit()) {
            logger.info(mshopDockEsbCFTSG012001511ReqEntity.getMessage());
            mshopDockEsbCFTSG012001511RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000009);
            return mshopDockEsbCFTSG012001511RespEntity;
        }

        String reqJson = JsonUtil.mapToJson(mshopDockEsbCFTSG012001511ReqEntity.getMshopDockEsbCFTSG012001511ReqEntityMap());
        logger.info("金信微金融--对接服务层--ESB代理--线上营业厅--线上营业厅业务管理--手机验证码确认--请求--实体--请求报文:" + reqJson);
        String respJson = LnrccHttpUtil.sendHttpEsb(dockEsbConfig.getHttpUrlDirectcCFTS(), reqJson, dockEsbConfig.getHttpEncode(), dockEsbConfig.getHttpMessageFormat(), dockEsbConfig.getHttpTimeOut());
        logger.info("金信微金融--对接服务层--ESB代理--线上营业厅--线上营业厅业务管理--手机验证码确认--应答--实体--应答报文:" + respJson);
        if (super.isEmpty(respJson)) {
            return mshopDockEsbCFTSG012001511RespEntity;
        }

        mshopDockEsbCFTSG012001511RespEntity.setMshopDockEsbCFTSG012001511RespEntityMap(JsonUtil.jsonToMap(respJson));
        return mshopDockEsbCFTSG012001511RespEntity;
    }

    /**
     * @调用交易信息确认
     * @param mshopDockEsbCFTSG012001512ReqEntity 金信微金融--对接服务层--ESB代理--线上营业厅--线上营业厅业务管理--交易信息确认--请求--实体
     * @return MshopDockEsbCFTSG012001512RespEntity 金信微金融--对接服务层--ESB代理--线上营业厅--线上营业厅业务管理--交易信息确认--应答--实体
     * @throws Exception
     */
    public MshopDockEsbCFTSG012001512RespEntity call12ToC107(MshopDockEsbCFTSG012001512ReqEntity mshopDockEsbCFTSG012001512ReqEntity) throws Exception {

        // 金信微金融--对接服务层--ESB代理--线上营业厅--线上营业厅业务管理--交易信息确认--应答--实体
        MshopDockEsbCFTSG012001512RespEntity mshopDockEsbCFTSG012001512RespEntity = new MshopDockEsbCFTSG012001512RespEntity();

        // 请求报文校验
        if (mshopDockEsbCFTSG012001512ReqEntity == null) {
            logger.info(MessageConst.RETURN_MSG_0000000002);
            mshopDockEsbCFTSG012001512RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000002);
            return mshopDockEsbCFTSG012001512RespEntity;
        }

        // 配置报文头
        mshopDockEsbCFTSG012001512ReqEntity.setMshopDockEsbCommonEntityMap(
                super.getEsbMessageReqHeadInfo(
                        "G0120015", "12", dockEsbConfig.getSysName(), dockEsbConfig.getChannelNumName(), 
                        cacheInterface.getSeq(dockEsbConfig.getSysName() + ":esb"), dockEsbConfig.getSysPadd(), 
                        5, super.getKey0_Z(dockEsbConfig.getSysName(), 30)));

        // 请求报文非空字段校验
        if (!mshopDockEsbCFTSG012001512ReqEntity.checkIsEmpty()) {
            logger.info(mshopDockEsbCFTSG012001512ReqEntity.getMessage());
            mshopDockEsbCFTSG012001512RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000006);
            return mshopDockEsbCFTSG012001512RespEntity;
        }

        // 规定最大长度的字段
        if (!mshopDockEsbCFTSG012001512ReqEntity.checkOverBit()) {
            logger.info(mshopDockEsbCFTSG012001512ReqEntity.getMessage());
            mshopDockEsbCFTSG012001512RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000009);
            return mshopDockEsbCFTSG012001512RespEntity;
        }

        String reqJson = JsonUtil.mapToJson(mshopDockEsbCFTSG012001512ReqEntity.getMshopDockEsbCFTSG012001512ReqEntityMap());
        logger.info("金信微金融--对接服务层--ESB代理--线上营业厅--线上营业厅业务管理--交易信息确认--请求--实体--请求报文:" + reqJson);
        String respJson = LnrccHttpUtil.sendHttpEsb(dockEsbConfig.getHttpUrlDirectcCFTS(), reqJson, dockEsbConfig.getHttpEncode(), dockEsbConfig.getHttpMessageFormat(), dockEsbConfig.getHttpTimeOut());
        logger.info("金信微金融--对接服务层--ESB代理--线上营业厅--线上营业厅业务管理--交易信息确认--应答--实体--应答报文:" + respJson);
        if (super.isEmpty(respJson)) {
            return mshopDockEsbCFTSG012001512RespEntity;
        }

        mshopDockEsbCFTSG012001512RespEntity.setMshopDockEsbCFTSG012001512RespEntityMap(JsonUtil.jsonToMap(respJson));
        return mshopDockEsbCFTSG012001512RespEntity;
    }

    /**
     * @调用签名信息确认
     * @param mshopDockEsbCFTSG012001513ReqEntity 金信微金融--对接服务层--ESB代理--线上营业厅--线上营业厅业务管理--签名信息确认--请求--实体
     * @return MshopDockEsbCFTSG012001513RespEntity 金信微金融--对接服务层--ESB代理--线上营业厅--线上营业厅业务管理--签名信息确认--应答--实体
     * @throws Exception
     */
    public MshopDockEsbCFTSG012001513RespEntity call13ToC108(MshopDockEsbCFTSG012001513ReqEntity mshopDockEsbCFTSG012001513ReqEntity) throws Exception {

        // 金信微金融--对接服务层--ESB代理--线上营业厅--线上营业厅业务管理--签名信息确认--应答--实体
        MshopDockEsbCFTSG012001513RespEntity mshopDockEsbCFTSG012001513RespEntity = new MshopDockEsbCFTSG012001513RespEntity();

        // 请求报文校验
        if (mshopDockEsbCFTSG012001513ReqEntity == null) {
            logger.info(MessageConst.RETURN_MSG_0000000002);
            mshopDockEsbCFTSG012001513RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000002);
            return mshopDockEsbCFTSG012001513RespEntity;
        }

        // 配置报文头
        mshopDockEsbCFTSG012001513ReqEntity.setMshopDockEsbCommonEntityMap(
                super.getEsbMessageReqHeadInfo(
                        "G0120015", "13", dockEsbConfig.getSysName(), dockEsbConfig.getChannelNumName(), 
                        cacheInterface.getSeq(dockEsbConfig.getSysName() + ":esb"), dockEsbConfig.getSysPadd(), 
                        5, super.getKey0_Z(dockEsbConfig.getSysName(), 30)));

        // 请求报文非空字段校验
        if (!mshopDockEsbCFTSG012001513ReqEntity.checkIsEmpty()) {
            logger.info(mshopDockEsbCFTSG012001513ReqEntity.getMessage());
            mshopDockEsbCFTSG012001513RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000006);
            return mshopDockEsbCFTSG012001513RespEntity;
        }

        // 规定最大长度的字段
        if (!mshopDockEsbCFTSG012001513ReqEntity.checkOverBit()) {
            logger.info(mshopDockEsbCFTSG012001513ReqEntity.getMessage());
            mshopDockEsbCFTSG012001513RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000009);
            return mshopDockEsbCFTSG012001513RespEntity;
        }

        String reqJson = JsonUtil.mapToJson(mshopDockEsbCFTSG012001513ReqEntity.getMshopDockEsbCFTSG012001513ReqEntityMap());
        logger.info("金信微金融--对接服务层--ESB代理--线上营业厅--线上营业厅业务管理--签名信息确认--请求--实体--请求报文:" + reqJson);
        String respJson = LnrccHttpUtil.sendHttpEsb(dockEsbConfig.getHttpUrlDirectcCFTS(), reqJson, dockEsbConfig.getHttpEncode(), dockEsbConfig.getHttpMessageFormat(), dockEsbConfig.getHttpTimeOut());
        logger.info("金信微金融--对接服务层--ESB代理--线上营业厅--线上营业厅业务管理--签名信息确认--应答--实体--应答报文:" + respJson);
        if (super.isEmpty(respJson)) {
            return mshopDockEsbCFTSG012001513RespEntity;
        }

        mshopDockEsbCFTSG012001513RespEntity.setMshopDockEsbCFTSG012001513RespEntityMap(JsonUtil.jsonToMap(respJson));
        return mshopDockEsbCFTSG012001513RespEntity;
    }

    /**
     * @调用客户评价
     * @param mshopDockEsbCFTSG012001514ReqEntity 金信微金融--对接服务层--ESB代理--线上营业厅--线上营业厅业务管理--客户评价--请求--实体
     * @return MshopDockEsbCFTSG012001514RespEntity 金信微金融--对接服务层--ESB代理--线上营业厅--线上营业厅业务管理--客户评价--应答--实体
     * @throws Exception
     */
    public MshopDockEsbCFTSG012001514RespEntity call14ToC109(MshopDockEsbCFTSG012001514ReqEntity mshopDockEsbCFTSG012001514ReqEntity) throws Exception {

        // 金信微金融--对接服务层--ESB代理--线上营业厅--线上营业厅业务管理--客户评价--应答--实体
        MshopDockEsbCFTSG012001514RespEntity mshopDockEsbCFTSG012001514RespEntity = new MshopDockEsbCFTSG012001514RespEntity();

        // 请求报文校验
        if (mshopDockEsbCFTSG012001514ReqEntity == null) {
            logger.info(MessageConst.RETURN_MSG_0000000002);
            mshopDockEsbCFTSG012001514RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000002);
            return mshopDockEsbCFTSG012001514RespEntity;
        }

        // 配置报文头
        mshopDockEsbCFTSG012001514ReqEntity.setMshopDockEsbCommonEntityMap(
                super.getEsbMessageReqHeadInfo(
                        "G0120015", "14", dockEsbConfig.getSysName(), dockEsbConfig.getChannelNumName(), 
                        cacheInterface.getSeq(dockEsbConfig.getSysName() + ":esb"), dockEsbConfig.getSysPadd(), 
                        5, super.getKey0_Z(dockEsbConfig.getSysName(), 30)));

        // 请求报文非空字段校验
        if (!mshopDockEsbCFTSG012001514ReqEntity.checkIsEmpty()) {
            logger.info(mshopDockEsbCFTSG012001514ReqEntity.getMessage());
            mshopDockEsbCFTSG012001514RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000006);
            return mshopDockEsbCFTSG012001514RespEntity;
        }

        // 规定最大长度的字段
        if (!mshopDockEsbCFTSG012001514ReqEntity.checkOverBit()) {
            logger.info(mshopDockEsbCFTSG012001514ReqEntity.getMessage());
            mshopDockEsbCFTSG012001514RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000009);
            return mshopDockEsbCFTSG012001514RespEntity;
        }

        String reqJson = JsonUtil.mapToJson(mshopDockEsbCFTSG012001514ReqEntity.getMshopDockEsbCFTSG012001514ReqEntityMap());
        logger.info("金信微金融--对接服务层--ESB代理--线上营业厅--线上营业厅业务管理--客户评价--请求--实体--请求报文:" + reqJson);
        String respJson = LnrccHttpUtil.sendHttpEsb(dockEsbConfig.getHttpUrlDirectcCFTS(), reqJson, dockEsbConfig.getHttpEncode(), dockEsbConfig.getHttpMessageFormat(), dockEsbConfig.getHttpTimeOut());
        logger.info("金信微金融--对接服务层--ESB代理--线上营业厅--线上营业厅业务管理--客户评价--应答--实体--应答报文:" + respJson);
        if (super.isEmpty(respJson)) {
            return mshopDockEsbCFTSG012001514RespEntity;
        }

        mshopDockEsbCFTSG012001514RespEntity.setMshopDockEsbCFTSG012001514RespEntityMap(JsonUtil.jsonToMap(respJson));
        return mshopDockEsbCFTSG012001514RespEntity;
    }

    /**
     * @调用业务信息选择确认
     * @param mshopDockEsbCFTSG012001515ReqEntity 金信微金融--对接服务层--ESB代理--线上营业厅--线上营业厅业务管理--业务信息选择确认--请求--实体
     * @return MshopDockEsbCFTSG012001515RespEntity 金信微金融--对接服务层--ESB代理--线上营业厅--线上营业厅业务管理--业务信息选择确认--应答--实体
     * @throws Exception
     */
    public MshopDockEsbCFTSG012001515RespEntity call15ToC110(MshopDockEsbCFTSG012001515ReqEntity mshopDockEsbCFTSG012001515ReqEntity) throws Exception {

        // 金信微金融--对接服务层--ESB代理--线上营业厅--线上营业厅业务管理--业务信息选择确认--应答--实体
        MshopDockEsbCFTSG012001515RespEntity mshopDockEsbCFTSG012001515RespEntity = new MshopDockEsbCFTSG012001515RespEntity();

        // 请求报文校验
        if (mshopDockEsbCFTSG012001515ReqEntity == null) {
            logger.info(MessageConst.RETURN_MSG_0000000002);
            mshopDockEsbCFTSG012001515RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000002);
            return mshopDockEsbCFTSG012001515RespEntity;
        }

        // 配置报文头
        mshopDockEsbCFTSG012001515ReqEntity.setMshopDockEsbCommonEntityMap(
                super.getEsbMessageReqHeadInfo(
                        "G0120015", "15", dockEsbConfig.getSysName(), dockEsbConfig.getChannelNumName(), 
                        cacheInterface.getSeq(dockEsbConfig.getSysName() + ":esb"), dockEsbConfig.getSysPadd(), 
                        5, super.getKey0_Z(dockEsbConfig.getSysName(), 30)));

        // 请求报文非空字段校验
        if (!mshopDockEsbCFTSG012001515ReqEntity.checkIsEmpty()) {
            logger.info(mshopDockEsbCFTSG012001515ReqEntity.getMessage());
            mshopDockEsbCFTSG012001515RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000006);
            return mshopDockEsbCFTSG012001515RespEntity;
        }

        // 规定最大长度的字段
        if (!mshopDockEsbCFTSG012001515ReqEntity.checkOverBit()) {
            logger.info(mshopDockEsbCFTSG012001515ReqEntity.getMessage());
            mshopDockEsbCFTSG012001515RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000009);
            return mshopDockEsbCFTSG012001515RespEntity;
        }
        Map<String, Object> mshopDockEsbCFTSG012001515ReqEntityMap = mshopDockEsbCFTSG012001515ReqEntity.getMshopDockEsbCFTSG012001515ReqEntityMap();
        String reqJson = JsonUtil.mapToJson(mshopDockEsbCFTSG012001515ReqEntityMap);

        logger.info("金信微金融--对接服务层--ESB代理--线上营业厅--线上营业厅业务管理--业务信息选择确认--请求--实体--请求报文:" + reqJson);
        String respJson = LnrccHttpUtil.sendHttpEsb(dockEsbConfig.getHttpUrlDirectcCFTS(), reqJson, dockEsbConfig.getHttpEncode(), dockEsbConfig.getHttpMessageFormat(), dockEsbConfig.getHttpTimeOut());
        logger.info("金信微金融--对接服务层--ESB代理--线上营业厅--线上营业厅业务管理--业务信息选择确认--应答--实体--应答报文:" + respJson);
        if (super.isEmpty(respJson)) {
            return mshopDockEsbCFTSG012001515RespEntity;
        }

        mshopDockEsbCFTSG012001515RespEntity.setMshopDockEsbCFTSG012001515RespEntityMap(JsonUtil.jsonToMap(respJson));
        return mshopDockEsbCFTSG012001515RespEntity;
    }

    /**
     * @调用用户输入信息确认
     * @param mshopDockEsbCFTSG012001516ReqEntity 金信微金融--对接服务层--ESB代理--线上营业厅--线上营业厅业务管理--用户输入信息确认--请求--实体
     * @return MshopDockEsbCFTSG012001516RespEntity 金信微金融--对接服务层--ESB代理--线上营业厅--线上营业厅业务管理--用户输入信息确认--应答--实体
     * @throws Exception
     */
    public MshopDockEsbCFTSG012001516RespEntity call16ToC111(MshopDockEsbCFTSG012001516ReqEntity mshopDockEsbCFTSG012001516ReqEntity) throws Exception {

        // 金信微金融--对接服务层--ESB代理--线上营业厅--线上营业厅业务管理--用户输入信息确认--应答--实体
        MshopDockEsbCFTSG012001516RespEntity mshopDockEsbCFTSG012001516RespEntity = new MshopDockEsbCFTSG012001516RespEntity();

        // 请求报文校验
        if (mshopDockEsbCFTSG012001516ReqEntity == null) {
            logger.info(MessageConst.RETURN_MSG_0000000002);
            mshopDockEsbCFTSG012001516RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000002);
            return mshopDockEsbCFTSG012001516RespEntity;
        }

        // 配置报文头
        mshopDockEsbCFTSG012001516ReqEntity.setMshopDockEsbCommonEntityMap(
                super.getEsbMessageReqHeadInfo(
                        "G0120015", "16", dockEsbConfig.getSysName(), dockEsbConfig.getChannelNumName(), 
                        cacheInterface.getSeq(dockEsbConfig.getSysName() + ":esb"), dockEsbConfig.getSysPadd(), 
                        5, super.getKey0_Z(dockEsbConfig.getSysName(), 30)));

        // 请求报文非空字段校验
        if (!mshopDockEsbCFTSG012001516ReqEntity.checkIsEmpty()) {
            logger.info(mshopDockEsbCFTSG012001516ReqEntity.getMessage());
            mshopDockEsbCFTSG012001516RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000006);
            return mshopDockEsbCFTSG012001516RespEntity;
        }

        // 规定最大长度的字段
        if (!mshopDockEsbCFTSG012001516ReqEntity.checkOverBit()) {
            logger.info(mshopDockEsbCFTSG012001516ReqEntity.getMessage());
            mshopDockEsbCFTSG012001516RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000009);
            return mshopDockEsbCFTSG012001516RespEntity;
        }

        String reqJson = JsonUtil.mapToJson(mshopDockEsbCFTSG012001516ReqEntity.getMshopDockEsbCFTSG012001516ReqEntityMap());
        logger.info("金信微金融--对接服务层--ESB代理--线上营业厅--线上营业厅业务管理--用户输入信息确认--请求--实体--请求报文:" + reqJson);
        String respJson = LnrccHttpUtil.sendHttpEsb(dockEsbConfig.getHttpUrlDirectcCFTS(), reqJson, dockEsbConfig.getHttpEncode(), dockEsbConfig.getHttpMessageFormat(), dockEsbConfig.getHttpTimeOut());
        logger.info("金信微金融--对接服务层--ESB代理--线上营业厅--线上营业厅业务管理--用户输入信息确认--应答--实体--应答报文:" + respJson);
        if (super.isEmpty(respJson)) {
            return mshopDockEsbCFTSG012001516RespEntity;
        }

        mshopDockEsbCFTSG012001516RespEntity.setMshopDockEsbCFTSG012001516RespEntityMap(JsonUtil.jsonToMap(respJson));
        return mshopDockEsbCFTSG012001516RespEntity;
    }

    /**
     * @调用营业网点选择数据确认
     * @param mshopDockEsbCFTSG012001517ReqEntity 金信微金融--对接服务层--ESB代理--线上营业厅--线上营业厅业务管理--营业网点选择数据确认--请求--实体
     * @return MshopDockEsbCFTSG012001517RespEntity 金信微金融--对接服务层--ESB代理--线上营业厅--线上营业厅业务管理--营业网点选择数据确认--应答--实体
     * @throws Exception
     */
    public MshopDockEsbCFTSG012001517RespEntity call17ToC114(MshopDockEsbCFTSG012001517ReqEntity mshopDockEsbCFTSG012001517ReqEntity) throws Exception {

        // 金信微金融--对接服务层--ESB代理--线上营业厅--线上营业厅业务管理--营业网点选择数据确认--应答--实体
        MshopDockEsbCFTSG012001517RespEntity mshopDockEsbCFTSG012001517RespEntity = new MshopDockEsbCFTSG012001517RespEntity();

        // 请求报文校验
        if (mshopDockEsbCFTSG012001517ReqEntity == null) {
            logger.info(MessageConst.RETURN_MSG_0000000002);
            mshopDockEsbCFTSG012001517RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000002);
            return mshopDockEsbCFTSG012001517RespEntity;
        }

        // 配置报文头
        mshopDockEsbCFTSG012001517ReqEntity.setMshopDockEsbCommonEntityMap(
                super.getEsbMessageReqHeadInfo(
                        "G0120015", "17", dockEsbConfig.getSysName(), dockEsbConfig.getChannelNumName(), 
                        cacheInterface.getSeq(dockEsbConfig.getSysName() + ":esb"), dockEsbConfig.getSysPadd(), 
                        5, super.getKey0_Z(dockEsbConfig.getSysName(), 30)));

        // 请求报文非空字段校验
        if (!mshopDockEsbCFTSG012001517ReqEntity.checkIsEmpty()) {
            logger.info(mshopDockEsbCFTSG012001517ReqEntity.getMessage());
            mshopDockEsbCFTSG012001517RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000006);
            return mshopDockEsbCFTSG012001517RespEntity;
        }

        // 规定最大长度的字段
        if (!mshopDockEsbCFTSG012001517ReqEntity.checkOverBit()) {
            logger.info(mshopDockEsbCFTSG012001517ReqEntity.getMessage());
            mshopDockEsbCFTSG012001517RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000009);
            return mshopDockEsbCFTSG012001517RespEntity;
        }

        String reqJson = JsonUtil.mapToJson(mshopDockEsbCFTSG012001517ReqEntity.getMshopDockEsbCFTSG012001517ReqEntityMap());
        logger.info("金信微金融--对接服务层--ESB代理--线上营业厅--线上营业厅业务管理--营业网点选择数据确认--请求--实体--请求报文:" + reqJson);
        String respJson = LnrccHttpUtil.sendHttpEsb(dockEsbConfig.getHttpUrlDirectcCFTS(), reqJson, dockEsbConfig.getHttpEncode(), dockEsbConfig.getHttpMessageFormat(), dockEsbConfig.getHttpTimeOut());
        logger.info("金信微金融--对接服务层--ESB代理--线上营业厅--线上营业厅业务管理--营业网点选择数据确认--应答--实体--应答报文:" + respJson);
        if (super.isEmpty(respJson)) {
            return mshopDockEsbCFTSG012001517RespEntity;
        }

        mshopDockEsbCFTSG012001517RespEntity.setMshopDockEsbCFTSG012001517RespEntityMap(JsonUtil.jsonToMap(respJson));
        return mshopDockEsbCFTSG012001517RespEntity;
    }

    /**
     * @调用预约日期选择确认
     * @param mshopDockEsbCFTSG012001518ReqEntity 金信微金融--对接服务层--ESB代理--线上营业厅--线上营业厅业务管理--预约日期选择确认--请求--实体
     * @return MshopDockEsbCFTSG012001518RespEntity 金信微金融--对接服务层--ESB代理--线上营业厅--线上营业厅业务管理--预约日期选择确认--应答--实体
     * @throws Exception
     */
    public MshopDockEsbCFTSG012001518RespEntity call18ToC116(MshopDockEsbCFTSG012001518ReqEntity mshopDockEsbCFTSG012001518ReqEntity) throws Exception {

        // 金信微金融--对接服务层--ESB代理--线上营业厅--线上营业厅业务管理--预约日期选择确认--应答--实体
        MshopDockEsbCFTSG012001518RespEntity mshopDockEsbCFTSG012001518RespEntity = new MshopDockEsbCFTSG012001518RespEntity();

        // 请求报文校验
        if (mshopDockEsbCFTSG012001518ReqEntity == null) {
            logger.info(MessageConst.RETURN_MSG_0000000002);
            mshopDockEsbCFTSG012001518RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000002);
            return mshopDockEsbCFTSG012001518RespEntity;
        }

        // 配置报文头
        mshopDockEsbCFTSG012001518ReqEntity.setMshopDockEsbCommonEntityMap(
                super.getEsbMessageReqHeadInfo(
                        "G0120015", "18", dockEsbConfig.getSysName(), dockEsbConfig.getChannelNumName(), 
                        cacheInterface.getSeq(dockEsbConfig.getSysName() + ":esb"), dockEsbConfig.getSysPadd(), 
                        5, super.getKey0_Z(dockEsbConfig.getSysName(), 30)));

        // 请求报文非空字段校验
        if (!mshopDockEsbCFTSG012001518ReqEntity.checkIsEmpty()) {
            logger.info(mshopDockEsbCFTSG012001518ReqEntity.getMessage());
            mshopDockEsbCFTSG012001518RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000006);
            return mshopDockEsbCFTSG012001518RespEntity;
        }

        // 规定最大长度的字段
        if (!mshopDockEsbCFTSG012001518ReqEntity.checkOverBit()) {
            logger.info(mshopDockEsbCFTSG012001518ReqEntity.getMessage());
            mshopDockEsbCFTSG012001518RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000009);
            return mshopDockEsbCFTSG012001518RespEntity;
        }

        String reqJson = JsonUtil.mapToJson(mshopDockEsbCFTSG012001518ReqEntity.getMshopDockEsbCFTSG012001518ReqEntityMap());
        logger.info("金信微金融--对接服务层--ESB代理--线上营业厅--线上营业厅业务管理--预约日期选择确认--请求--实体--请求报文:" + reqJson);
        String respJson = LnrccHttpUtil.sendHttpEsb(dockEsbConfig.getHttpUrlDirectcCFTS(), reqJson, dockEsbConfig.getHttpEncode(), dockEsbConfig.getHttpMessageFormat(), dockEsbConfig.getHttpTimeOut());
        logger.info("金信微金融--对接服务层--ESB代理--线上营业厅--线上营业厅业务管理--预约日期选择确认--应答--实体--应答报文:" + respJson);
        if (super.isEmpty(respJson)) {
            return mshopDockEsbCFTSG012001518RespEntity;
        }

        mshopDockEsbCFTSG012001518RespEntity.setMshopDockEsbCFTSG012001518RespEntityMap(JsonUtil.jsonToMap(respJson));
        return mshopDockEsbCFTSG012001518RespEntity;
    }

    /**
     * @调用手机端选择时间段确认
     * @param mshopDockEsbCFTSG012001519ReqEntity 金信微金融--对接服务层--ESB代理--线上营业厅--线上营业厅业务管理--手机端选择时间段确认--请求--实体
     * @return MshopDockEsbCFTSG012001519RespEntity 金信微金融--对接服务层--ESB代理--线上营业厅--线上营业厅业务管理--手机端选择时间段确认--应答--实体
     * @throws Exception
     */
    public MshopDockEsbCFTSG012001519RespEntity call19ToC117(MshopDockEsbCFTSG012001519ReqEntity mshopDockEsbCFTSG012001519ReqEntity) throws Exception {

        // 金信微金融--对接服务层--ESB代理--线上营业厅--线上营业厅业务管理--手机端选择时间段确认--应答--实体
        MshopDockEsbCFTSG012001519RespEntity mshopDockEsbCFTSG012001519RespEntity = new MshopDockEsbCFTSG012001519RespEntity();

        // 请求报文校验
        if (mshopDockEsbCFTSG012001519ReqEntity == null) {
            logger.info(MessageConst.RETURN_MSG_0000000002);
            mshopDockEsbCFTSG012001519RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000002);
            return mshopDockEsbCFTSG012001519RespEntity;
        }

        // 配置报文头
        mshopDockEsbCFTSG012001519ReqEntity.setMshopDockEsbCommonEntityMap(
                super.getEsbMessageReqHeadInfo(
                        "G0120015", "19", dockEsbConfig.getSysName(), dockEsbConfig.getChannelNumName(), 
                        cacheInterface.getSeq(dockEsbConfig.getSysName() + ":esb"), dockEsbConfig.getSysPadd(), 
                        5, super.getKey0_Z(dockEsbConfig.getSysName(), 30)));

        // 请求报文非空字段校验
        if (!mshopDockEsbCFTSG012001519ReqEntity.checkIsEmpty()) {
            logger.info(mshopDockEsbCFTSG012001519ReqEntity.getMessage());
            mshopDockEsbCFTSG012001519RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000006);
            return mshopDockEsbCFTSG012001519RespEntity;
        }

        // 规定最大长度的字段
        if (!mshopDockEsbCFTSG012001519ReqEntity.checkOverBit()) {
            logger.info(mshopDockEsbCFTSG012001519ReqEntity.getMessage());
            mshopDockEsbCFTSG012001519RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000009);
            return mshopDockEsbCFTSG012001519RespEntity;
        }

        String reqJson = JsonUtil.mapToJson(mshopDockEsbCFTSG012001519ReqEntity.getMshopDockEsbCFTSG012001519ReqEntityMap());
        logger.info("金信微金融--对接服务层--ESB代理--线上营业厅--线上营业厅业务管理--手机端选择时间段确认--请求--实体--请求报文:" + reqJson);
        String respJson = LnrccHttpUtil.sendHttpEsb(dockEsbConfig.getHttpUrlDirectcCFTS(), reqJson, dockEsbConfig.getHttpEncode(), dockEsbConfig.getHttpMessageFormat(), dockEsbConfig.getHttpTimeOut());
        logger.info("金信微金融--对接服务层--ESB代理--线上营业厅--线上营业厅业务管理--手机端选择时间段确认--应答--实体--应答报文:" + respJson);
        if (super.isEmpty(respJson)) {
            return mshopDockEsbCFTSG012001519RespEntity;
        }

        mshopDockEsbCFTSG012001519RespEntity.setMshopDockEsbCFTSG012001519RespEntityMap(JsonUtil.jsonToMap(respJson));
        return mshopDockEsbCFTSG012001519RespEntity;
    }

    /**
     * @调用企业执照信息确认
     * @param mshopDockEsbCFTSG012001520ReqEntity 金信微金融--对接服务层--ESB代理--线上营业厅--线上营业厅业务管理--企业执照信息确认--请求--实体
     * @return MshopDockEsbCFTSG012001520RespEntity 金信微金融--对接服务层--ESB代理--线上营业厅--线上营业厅业务管理--企业执照信息确认--应答--实体
     * @throws Exception
     */
    public MshopDockEsbCFTSG012001520RespEntity call20ToC112(MshopDockEsbCFTSG012001520ReqEntity mshopDockEsbCFTSG012001520ReqEntity) throws Exception {

        // 金信微金融--对接服务层--ESB代理--线上营业厅--线上营业厅业务管理--企业执照信息确认--应答--实体
        MshopDockEsbCFTSG012001520RespEntity mshopDockEsbCFTSG012001520RespEntity = new MshopDockEsbCFTSG012001520RespEntity();

        // 请求报文校验
        if (mshopDockEsbCFTSG012001520ReqEntity == null) {
            logger.info(MessageConst.RETURN_MSG_0000000002);
            mshopDockEsbCFTSG012001520RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000002);
            return mshopDockEsbCFTSG012001520RespEntity;
        }

        // 配置报文头
        mshopDockEsbCFTSG012001520ReqEntity.setMshopDockEsbCommonEntityMap(
                super.getEsbMessageReqHeadInfo(
                        "G0120015", "20", dockEsbConfig.getSysName(), dockEsbConfig.getChannelNumName(), 
                        cacheInterface.getSeq(dockEsbConfig.getSysName() + ":esb"), dockEsbConfig.getSysPadd(), 
                        5, super.getKey0_Z(dockEsbConfig.getSysName(), 30)));

        // 请求报文非空字段校验
        if (!mshopDockEsbCFTSG012001520ReqEntity.checkIsEmpty()) {
            logger.info(mshopDockEsbCFTSG012001520ReqEntity.getMessage());
            mshopDockEsbCFTSG012001520RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000006);
            return mshopDockEsbCFTSG012001520RespEntity;
        }

        // 规定最大长度的字段
        if (!mshopDockEsbCFTSG012001520ReqEntity.checkOverBit()) {
            logger.info(mshopDockEsbCFTSG012001520ReqEntity.getMessage());
            mshopDockEsbCFTSG012001520RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000009);
            return mshopDockEsbCFTSG012001520RespEntity;
        }

        String reqJson = JsonUtil.mapToJson(mshopDockEsbCFTSG012001520ReqEntity.getMshopDockEsbCFTSG012001520ReqEntityMap());
        logger.info("金信微金融--对接服务层--ESB代理--线上营业厅--线上营业厅业务管理--企业执照信息确认--请求--实体--请求报文:" + reqJson);
        String respJson = LnrccHttpUtil.sendHttpEsb(dockEsbConfig.getHttpUrlDirectcCFTS(), reqJson, dockEsbConfig.getHttpEncode(), dockEsbConfig.getHttpMessageFormat(), dockEsbConfig.getHttpTimeOut());
        logger.info("金信微金融--对接服务层--ESB代理--线上营业厅--线上营业厅业务管理--企业执照信息确认--应答--实体--应答报文:" + respJson);
        if (super.isEmpty(respJson)) {
            return mshopDockEsbCFTSG012001520RespEntity;
        }

        mshopDockEsbCFTSG012001520RespEntity.setMshopDockEsbCFTSG012001520RespEntityMap(JsonUtil.jsonToMap(respJson));
        return mshopDockEsbCFTSG012001520RespEntity;
    }

    /**
     * @调用银行卡OCR识别信息确认
     * @param mshopDockEsbCFTSG012001521ReqEntity 金信微金融--对接服务层--ESB代理--线上营业厅--线上营业厅业务管理--银行卡OCR识别信息确认--请求--实体
     * @return MshopDockEsbCFTSG012001521RespEntity 金信微金融--对接服务层--ESB代理--线上营业厅--线上营业厅业务管理--银行卡OCR识别信息确认--应答--实体
     * @throws Exception
     */
    public MshopDockEsbCFTSG012001521RespEntity call21ToC113(MshopDockEsbCFTSG012001521ReqEntity mshopDockEsbCFTSG012001521ReqEntity) throws Exception {

        // 金信微金融--对接服务层--ESB代理--线上营业厅--线上营业厅业务管理--银行卡OCR识别信息确认--应答--实体
        MshopDockEsbCFTSG012001521RespEntity mshopDockEsbCFTSG012001521RespEntity = new MshopDockEsbCFTSG012001521RespEntity();

        // 请求报文校验
        if (mshopDockEsbCFTSG012001521ReqEntity == null) {
            logger.info(MessageConst.RETURN_MSG_0000000002);
            mshopDockEsbCFTSG012001521RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000002);
            return mshopDockEsbCFTSG012001521RespEntity;
        }

        // 配置报文头
        mshopDockEsbCFTSG012001521ReqEntity.setMshopDockEsbCommonEntityMap(
                super.getEsbMessageReqHeadInfo(
                        "G0120015", "21", dockEsbConfig.getSysName(), dockEsbConfig.getChannelNumName(), 
                        cacheInterface.getSeq(dockEsbConfig.getSysName() + ":esb"), dockEsbConfig.getSysPadd(), 
                        5, super.getKey0_Z(dockEsbConfig.getSysName(), 30)));

        // 请求报文非空字段校验
        if (!mshopDockEsbCFTSG012001521ReqEntity.checkIsEmpty()) {
            logger.info(mshopDockEsbCFTSG012001521ReqEntity.getMessage());
            mshopDockEsbCFTSG012001521RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000006);
            return mshopDockEsbCFTSG012001521RespEntity;
        }

        // 规定最大长度的字段
        if (!mshopDockEsbCFTSG012001521ReqEntity.checkOverBit()) {
            logger.info(mshopDockEsbCFTSG012001521ReqEntity.getMessage());
            mshopDockEsbCFTSG012001521RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000009);
            return mshopDockEsbCFTSG012001521RespEntity;
        }

        String reqJson = JsonUtil.mapToJson(mshopDockEsbCFTSG012001521ReqEntity.getMshopDockEsbCFTSG012001521ReqEntityMap());
        logger.info("金信微金融--对接服务层--ESB代理--线上营业厅--线上营业厅业务管理--银行卡OCR识别信息确认--请求--实体--请求报文:" + reqJson);
        String respJson = LnrccHttpUtil.sendHttpEsb(dockEsbConfig.getHttpUrlDirectcCFTS(), reqJson, dockEsbConfig.getHttpEncode(), dockEsbConfig.getHttpMessageFormat(), dockEsbConfig.getHttpTimeOut());
        logger.info("金信微金融--对接服务层--ESB代理--线上营业厅--线上营业厅业务管理--银行卡OCR识别信息确认--应答--实体--应答报文:" + respJson);
        if (super.isEmpty(respJson)) {
            return mshopDockEsbCFTSG012001521RespEntity;
        }

        mshopDockEsbCFTSG012001521RespEntity.setMshopDockEsbCFTSG012001521RespEntityMap(JsonUtil.jsonToMap(respJson));
        return mshopDockEsbCFTSG012001521RespEntity;
    }

    /**
     * @调用意愿核实确认
     * @param mshopDockEsbCFTSG012001522ReqEntity 金信微金融--对接服务层--ESB代理--线上营业厅--线上营业厅业务管理--意愿核实确认--请求--实体
     * @return MshopDockEsbCFTSG012001522RespEntity 金信微金融--对接服务层--ESB代理--线上营业厅--线上营业厅业务管理--意愿核实确认--应答--实体
     * @throws Exception
     */
    public MshopDockEsbCFTSG012001522RespEntity call22ToC115(MshopDockEsbCFTSG012001522ReqEntity mshopDockEsbCFTSG012001522ReqEntity) throws Exception {

        // 金信微金融--对接服务层--ESB代理--线上营业厅--线上营业厅业务管理--意愿核实确认--应答--实体
        MshopDockEsbCFTSG012001522RespEntity mshopDockEsbCFTSG012001522RespEntity = new MshopDockEsbCFTSG012001522RespEntity();

        // 请求报文校验
        if (mshopDockEsbCFTSG012001522ReqEntity == null) {
            logger.info(MessageConst.RETURN_MSG_0000000002);
            mshopDockEsbCFTSG012001522RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000002);
            return mshopDockEsbCFTSG012001522RespEntity;
        }

        // 配置报文头
        mshopDockEsbCFTSG012001522ReqEntity.setMshopDockEsbCommonEntityMap(
                super.getEsbMessageReqHeadInfo(
                        "G0120015", "22", dockEsbConfig.getSysName(), dockEsbConfig.getChannelNumName(), 
                        cacheInterface.getSeq(dockEsbConfig.getSysName() + ":esb"), dockEsbConfig.getSysPadd(), 
                        5, super.getKey0_Z(dockEsbConfig.getSysName(), 30)));

        // 请求报文非空字段校验
        if (!mshopDockEsbCFTSG012001522ReqEntity.checkIsEmpty()) {
            logger.info(mshopDockEsbCFTSG012001522ReqEntity.getMessage());
            mshopDockEsbCFTSG012001522RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000006);
            return mshopDockEsbCFTSG012001522RespEntity;
        }

        // 规定最大长度的字段
        if (!mshopDockEsbCFTSG012001522ReqEntity.checkOverBit()) {
            logger.info(mshopDockEsbCFTSG012001522ReqEntity.getMessage());
            mshopDockEsbCFTSG012001522RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000009);
            return mshopDockEsbCFTSG012001522RespEntity;
        }

        String reqJson = JsonUtil.mapToJson(mshopDockEsbCFTSG012001522ReqEntity.getMshopDockEsbCFTSG012001522ReqEntityMap());
        logger.info("金信微金融--对接服务层--ESB代理--线上营业厅--线上营业厅业务管理--意愿核实确认--请求--实体--请求报文:" + reqJson);
        String respJson = LnrccHttpUtil.sendHttpEsb(dockEsbConfig.getHttpUrlDirectcCFTS(), reqJson, dockEsbConfig.getHttpEncode(), dockEsbConfig.getHttpMessageFormat(), dockEsbConfig.getHttpTimeOut());
        logger.info("金信微金融--对接服务层--ESB代理--线上营业厅--线上营业厅业务管理--意愿核实确认--应答--实体--应答报文:" + respJson);
        if (super.isEmpty(respJson)) {
            return mshopDockEsbCFTSG012001522RespEntity;
        }

        mshopDockEsbCFTSG012001522RespEntity.setMshopDockEsbCFTSG012001522RespEntityMap(JsonUtil.jsonToMap(respJson));
        return mshopDockEsbCFTSG012001522RespEntity;
    }

    /**
     * @调用Pad端数据上传
     * @param mshopDockEsbCFTSG012001523ReqEntity 金信微金融--对接服务层--ESB代理--线上营业厅--线上营业厅业务管理--Pad端数据上传--请求--实体
     * @return MshopDockEsbCFTSG012001523RespEntity 金信微金融--对接服务层--ESB代理--线上营业厅--线上营业厅业务管理--Pad端数据上传--应答--实体
     * @throws Exception
     */
    public MshopDockEsbCFTSG012001523RespEntity call23ToP118(MshopDockEsbCFTSG012001523ReqEntity mshopDockEsbCFTSG012001523ReqEntity) throws Exception {

        // 金信微金融--对接服务层--ESB代理--线上营业厅--线上营业厅业务管理--Pad端数据上传--应答--实体
        MshopDockEsbCFTSG012001523RespEntity mshopDockEsbCFTSG012001523RespEntity = new MshopDockEsbCFTSG012001523RespEntity();

        // 请求报文校验
        if (mshopDockEsbCFTSG012001523ReqEntity == null) {
            logger.info(MessageConst.RETURN_MSG_0000000002);
            mshopDockEsbCFTSG012001523RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000002);
            return mshopDockEsbCFTSG012001523RespEntity;
        }

        // 配置报文头
        mshopDockEsbCFTSG012001523ReqEntity.setMshopDockEsbCommonEntityMap(
                super.getEsbMessageReqHeadInfo(
                        "G0120015", "23", dockEsbConfig.getSysName(), dockEsbConfig.getChannelNumName(), 
                        cacheInterface.getSeq(dockEsbConfig.getSysName() + ":esb"), dockEsbConfig.getSysPadd(), 
                        5, super.getKey0_Z(dockEsbConfig.getSysName(), 30)));

        // 请求报文非空字段校验
        if (!mshopDockEsbCFTSG012001523ReqEntity.checkIsEmpty()) {
            logger.info(mshopDockEsbCFTSG012001523ReqEntity.getMessage());
            mshopDockEsbCFTSG012001523RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000006);
            return mshopDockEsbCFTSG012001523RespEntity;
        }

        // 规定最大长度的字段
        if (!mshopDockEsbCFTSG012001523ReqEntity.checkOverBit()) {
            logger.info(mshopDockEsbCFTSG012001523ReqEntity.getMessage());
            mshopDockEsbCFTSG012001523RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000009);
            return mshopDockEsbCFTSG012001523RespEntity;
        }

        String reqJson = JsonUtil.mapToJson(mshopDockEsbCFTSG012001523ReqEntity.getMshopDockEsbCFTSG012001523ReqEntityMap());
        logger.info("金信微金融--对接服务层--ESB代理--线上营业厅--线上营业厅业务管理--Pad端数据上传--请求--实体--请求报文:" + reqJson);
        String respJson = LnrccHttpUtil.sendHttpEsb(dockEsbConfig.getHttpUrlDirectcCFTS(), reqJson, dockEsbConfig.getHttpEncode(), dockEsbConfig.getHttpMessageFormat(), dockEsbConfig.getHttpTimeOut());
        logger.info("金信微金融--对接服务层--ESB代理--线上营业厅--线上营业厅业务管理--Pad端数据上传--应答--实体--应答报文:" + respJson);
        if (super.isEmpty(respJson)) {
            return mshopDockEsbCFTSG012001523RespEntity;
        }

        mshopDockEsbCFTSG012001523RespEntity.setMshopDockEsbCFTSG012001523RespEntityMap(JsonUtil.jsonToMap(respJson));
        return mshopDockEsbCFTSG012001523RespEntity;
    }

    /**
     * @调用进出房间回调
     * @param mshopDockEsbCFTSG012001525ReqEntity 金信微金融--对接层--ESB代理--线上营业厅--线上营业厅业务管理--进出房间回调--请求--实体
     * @return MshopDockEsbCFTSG012001525RespEntity 金信微金融--对接层--ESB代理--线上营业厅--线上营业厅业务管理--进出房间回调--应答--实体
     * @throws Exception
     */
    public MshopDockEsbCFTSG012001525RespEntity call25ToCFTS010(MshopDockEsbCFTSG012001525ReqEntity mshopDockEsbCFTSG012001525ReqEntity) throws Exception {

        // 金信微金融--对接层--ESB代理--线上营业厅--线上营业厅业务管理--进出房间回调--应答--实体
        MshopDockEsbCFTSG012001525RespEntity mshopDockEsbCFTSG012001525RespEntity = new MshopDockEsbCFTSG012001525RespEntity();

        // 请求报文校验
        if (mshopDockEsbCFTSG012001525ReqEntity == null) {
            logger.info(MessageConst.RETURN_MSG_0000000002);
            mshopDockEsbCFTSG012001525RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000002);
            return mshopDockEsbCFTSG012001525RespEntity;
        }

        // 配置报文头
        mshopDockEsbCFTSG012001525ReqEntity.setMshopDockEsbCommonEntityMap(
                super.getEsbMessageReqHeadInfo(
                        "G0120015", "25", dockEsbConfig.getSysName(), dockEsbConfig.getChannelNumName(), 
                        cacheInterface.getSeq(dockEsbConfig.getSysName() + ":esb"), dockEsbConfig.getSysPadd(), 
                        5, super.getKey0_Z(dockEsbConfig.getSysName(), 30)));

        // 请求报文非空字段校验
        if (!mshopDockEsbCFTSG012001525ReqEntity.checkIsEmpty()) {
            logger.info(mshopDockEsbCFTSG012001525ReqEntity.getMessage());
            mshopDockEsbCFTSG012001525RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000006);
            return mshopDockEsbCFTSG012001525RespEntity;
        }

        // 规定最大长度的字段
        if (!mshopDockEsbCFTSG012001525ReqEntity.checkOverBit()) {
            logger.info(mshopDockEsbCFTSG012001525ReqEntity.getMessage());
            mshopDockEsbCFTSG012001525RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000009);
            return mshopDockEsbCFTSG012001525RespEntity;
        }

        String reqJson = JsonUtil.mapToJson(mshopDockEsbCFTSG012001525ReqEntity.getMshopDockEsbCFTSG012001525ReqEntityMap());
        logger.info("金信微金融--对接层--ESB代理--线上营业厅--线上营业厅业务管理--进出房间回调--请求--实体--请求报文:" + reqJson);
        String respJson = LnrccHttpUtil.sendHttpEsb(dockEsbConfig.getHttpUrlDirectcCFTS(), reqJson, dockEsbConfig.getHttpEncode(), dockEsbConfig.getHttpMessageFormat(), dockEsbConfig.getHttpTimeOut());
        logger.info("金信微金融--对接层--ESB代理--线上营业厅--线上营业厅业务管理--进出房间回调--应答--实体--应答报文:" + respJson);
        if (super.isEmpty(respJson)) {
            return mshopDockEsbCFTSG012001525RespEntity;
        }

        mshopDockEsbCFTSG012001525RespEntity.setMshopDockEsbCFTSG012001525RespEntityMap(JsonUtil.jsonToMap(respJson));
        return mshopDockEsbCFTSG012001525RespEntity;
    }

}
