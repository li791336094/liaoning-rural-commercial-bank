package com.cn.lnrcc.mshop.dock.esb.pms;

import org.apache.dubbo.config.annotation.Reference;
import org.apache.dubbo.config.annotation.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import com.cn.lnrcc.mshop.config.DockEsbConfig;
import com.cn.lnrcc.mshop.plug.redis.CacheInterface;

import com.cn.lnrcc.mshop.common.MessageConst;
import com.cn.lnrcc.mshop.dock.esb.entity.pms.MshopDockEsbPMSG013000301ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.pms.MshopDockEsbPMSG013000301RespEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.pms.MshopDockEsbPMSG013000302ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.pms.MshopDockEsbPMSG013000302RespEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.pms.MshopDockEsbPMSG013000303ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.pms.MshopDockEsbPMSG013000303RespEntity;
import com.cn.lnrcc.utils.http.LnrccHttpUtil;
import com.cn.lnrcc.utils.json.JsonUtil;

/**
 * @金信微金融--对接服务层--ESB代理--产品营销平台--活动信息查询--服务类
 * @author 包洪利
 */
@Service(interfaceClass = MshopDockEsbPMSG0130003Interface.class, timeout = 120000)
@Component
public class MshopDockEsbPMSG0130003Service extends MshopDockEsbPMSCommonService implements MshopDockEsbPMSG0130003Interface {

    private final static Logger logger = LoggerFactory.getLogger(MshopDockEsbPMSG0130003Service.class);

    /** 对接服务层--mshop对接服务层ESB代理服务群配置 */
    @Autowired
    private DockEsbConfig dockEsbConfig;

    /** Redis缓存服务 */
    @Reference(timeout = 120000)
    private CacheInterface cacheInterface;

    /**
     * @调用营销平台活动信息查询
     * @param mshopDockEsbPMSG013000301ReqEntity 金信微金融--对接服务层--ESB代理--产品营销平台--活动信息查询--营销平台活动信息查询--请求--实体
     * @return MshopDockEsbPMSG013000301RespEntity 金信微金融--对接服务层--ESB代理--产品营销平台--活动信息查询--营销平台活动信息查询--应答--实体
     * @throws Exception
     */
    public MshopDockEsbPMSG013000301RespEntity call01ToS10040(MshopDockEsbPMSG013000301ReqEntity mshopDockEsbPMSG013000301ReqEntity) throws Exception {

        // 金信微金融--对接服务层--ESB代理--产品营销平台--活动信息查询--营销平台活动信息查询--应答--实体
        MshopDockEsbPMSG013000301RespEntity mshopDockEsbPMSG013000301RespEntity = new MshopDockEsbPMSG013000301RespEntity();

        // 请求报文校验
        if (mshopDockEsbPMSG013000301ReqEntity == null) {
            logger.info(MessageConst.RETURN_MSG_0000000002);
            mshopDockEsbPMSG013000301RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000002);
            return mshopDockEsbPMSG013000301RespEntity;
        }

        // 配置报文头
        mshopDockEsbPMSG013000301ReqEntity.setMshopDockEsbCommonEntityMap(
                super.getEsbMessageReqHeadInfo(
                        "G0130003", "01", dockEsbConfig.getSysName(), dockEsbConfig.getChannelNumName(), 
                        cacheInterface.getSeq(dockEsbConfig.getSysName() + ":esb"), dockEsbConfig.getSysPadd(), 
                        5, super.getKey0_Z(dockEsbConfig.getSysName(), 30)));

        // 配置交易柜员
        if (super.isEmpty(mshopDockEsbPMSG013000301ReqEntity.getHead_inputuser())) {
            mshopDockEsbPMSG013000301ReqEntity.setHead_inputuser(dockEsbConfig.getTransTeller());
        }

        // 配置交易机构
        if (super.isEmpty(mshopDockEsbPMSG013000301ReqEntity.getHead_sub_branch_code())) {
            mshopDockEsbPMSG013000301ReqEntity.setHead_sub_branch_code("3004");
        }

        // 请求报文非空字段校验
        if (!mshopDockEsbPMSG013000301ReqEntity.checkIsEmpty()) {
            logger.info(mshopDockEsbPMSG013000301ReqEntity.getMessage());
            mshopDockEsbPMSG013000301RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000006);
            return mshopDockEsbPMSG013000301RespEntity;
        }

        // 规定最大长度的字段
        if (!mshopDockEsbPMSG013000301ReqEntity.checkOverBit()) {
            logger.info(mshopDockEsbPMSG013000301ReqEntity.getMessage());
            mshopDockEsbPMSG013000301RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000009);
            return mshopDockEsbPMSG013000301RespEntity;
        }

        String reqJson = JsonUtil.mapToJson(mshopDockEsbPMSG013000301ReqEntity.getMshopDockEsbPMSG013000301ReqEntityMap());
        logger.info("金信微金融--对接服务层--ESB代理--产品营销平台--活动信息查询--营销平台活动信息查询--请求--实体--请求报文:" + reqJson);
        String respJson = LnrccHttpUtil.sendHttpEsb(dockEsbConfig.getHttpUrl(), reqJson, dockEsbConfig.getHttpEncode(), dockEsbConfig.getHttpMessageFormat(), dockEsbConfig.getHttpTimeOut());
        logger.info("金信微金融--对接服务层--ESB代理--产品营销平台--活动信息查询--营销平台活动信息查询--应答--实体--应答报文:" + respJson);
        if (super.isEmpty(respJson)) {
            return mshopDockEsbPMSG013000301RespEntity;
        }

        mshopDockEsbPMSG013000301RespEntity.setMshopDockEsbPMSG013000301RespEntityMap(JsonUtil.jsonToMap(respJson));
        return mshopDockEsbPMSG013000301RespEntity;
    }

    /**
     * @调用营销平台活动明细信息查询
     * @param mshopDockEsbPMSG013000302ReqEntity 金信微金融--对接服务层--ESB代理--产品营销平台--活动信息查询--营销平台活动明细信息查询--请求--实体
     * @return MshopDockEsbPMSG013000302RespEntity 金信微金融--对接服务层--ESB代理--产品营销平台--活动信息查询--营销平台活动明细信息查询--应答--实体
     * @throws Exception
     */
    public MshopDockEsbPMSG013000302RespEntity call02ToS10030(MshopDockEsbPMSG013000302ReqEntity mshopDockEsbPMSG013000302ReqEntity) throws Exception {

        // 金信微金融--对接服务层--ESB代理--产品营销平台--活动信息查询--营销平台活动明细信息查询--应答--实体
        MshopDockEsbPMSG013000302RespEntity mshopDockEsbPMSG013000302RespEntity = new MshopDockEsbPMSG013000302RespEntity();

        // 请求报文校验
        if (mshopDockEsbPMSG013000302ReqEntity == null) {
            logger.info(MessageConst.RETURN_MSG_0000000002);
            mshopDockEsbPMSG013000302RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000002);
            return mshopDockEsbPMSG013000302RespEntity;
        }

        // 配置报文头
        mshopDockEsbPMSG013000302ReqEntity.setMshopDockEsbCommonEntityMap(
                super.getEsbMessageReqHeadInfo(
                        "G0130003", "02", dockEsbConfig.getSysName(), dockEsbConfig.getChannelNumName(), 
                        cacheInterface.getSeq(dockEsbConfig.getSysName() + ":esb"), dockEsbConfig.getSysPadd(), 
                        5, super.getKey0_Z(dockEsbConfig.getSysName(), 30)));

        // 配置交易柜员
        if (super.isEmpty(mshopDockEsbPMSG013000302ReqEntity.getHead_inputuser())) {
            mshopDockEsbPMSG013000302ReqEntity.setHead_inputuser(dockEsbConfig.getTransTeller());
        }

        // 配置交易机构
        if (super.isEmpty(mshopDockEsbPMSG013000302ReqEntity.getHead_sub_branch_code())) {
            mshopDockEsbPMSG013000302ReqEntity.setHead_sub_branch_code("3004");
        }

        // 请求报文非空字段校验
        if (!mshopDockEsbPMSG013000302ReqEntity.checkIsEmpty()) {
            logger.info(mshopDockEsbPMSG013000302ReqEntity.getMessage());
            mshopDockEsbPMSG013000302RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000006);
            return mshopDockEsbPMSG013000302RespEntity;
        }

        // 规定最大长度的字段
        if (!mshopDockEsbPMSG013000302ReqEntity.checkOverBit()) {
            logger.info(mshopDockEsbPMSG013000302ReqEntity.getMessage());
            mshopDockEsbPMSG013000302RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000009);
            return mshopDockEsbPMSG013000302RespEntity;
        }

        String reqJson = JsonUtil.mapToJson(mshopDockEsbPMSG013000302ReqEntity.getMshopDockEsbPMSG013000302ReqEntityMap());
        logger.info("金信微金融--对接服务层--ESB代理--产品营销平台--活动信息查询--营销平台活动明细信息查询--请求--实体--请求报文:" + reqJson);
        String respJson = LnrccHttpUtil.sendHttpEsb(dockEsbConfig.getHttpUrl(), reqJson, dockEsbConfig.getHttpEncode(), dockEsbConfig.getHttpMessageFormat(), dockEsbConfig.getHttpTimeOut());
        logger.info("金信微金融--对接服务层--ESB代理--产品营销平台--活动信息查询--营销平台活动明细信息查询--应答--实体--应答报文:" + respJson);
        if (super.isEmpty(respJson)) {
            return mshopDockEsbPMSG013000302RespEntity;
        }

        mshopDockEsbPMSG013000302RespEntity.setMshopDockEsbPMSG013000302RespEntityMap(JsonUtil.jsonToMap(respJson));
        return mshopDockEsbPMSG013000302RespEntity;
    }

    /**
     * @调用营销活动明细团购信息查询
     * @param mshopDockEsbPMSG013000303ReqEntity 金信微金融--对接服务层--ESB代理--产品营销平台--活动信息查询--营销活动明细团购信息查询--请求--实体
     * @return MshopDockEsbPMSG013000303RespEntity 金信微金融--对接服务层--ESB代理--产品营销平台--活动信息查询--营销活动明细团购信息查询--应答--实体
     * @throws Exception
     */
    public MshopDockEsbPMSG013000303RespEntity call03ToS10041(MshopDockEsbPMSG013000303ReqEntity mshopDockEsbPMSG013000303ReqEntity) throws Exception {

        // 金信微金融--对接服务层--ESB代理--产品营销平台--活动信息查询--营销活动明细团购信息查询--应答--实体
        MshopDockEsbPMSG013000303RespEntity mshopDockEsbPMSG013000303RespEntity = new MshopDockEsbPMSG013000303RespEntity();

        // 请求报文校验
        if (mshopDockEsbPMSG013000303ReqEntity == null) {
            logger.info(MessageConst.RETURN_MSG_0000000002);
            mshopDockEsbPMSG013000303RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000002);
            return mshopDockEsbPMSG013000303RespEntity;
        }

        // 配置报文头
        mshopDockEsbPMSG013000303ReqEntity.setMshopDockEsbCommonEntityMap(
                super.getEsbMessageReqHeadInfo(
                        "G0130003", "03", dockEsbConfig.getSysName(), dockEsbConfig.getChannelNumName(), 
                        cacheInterface.getSeq(dockEsbConfig.getSysName() + ":esb"), dockEsbConfig.getSysPadd(), 
                        5, super.getKey0_Z(dockEsbConfig.getSysName(), 30)));

        // 配置交易柜员
        if (super.isEmpty(mshopDockEsbPMSG013000303ReqEntity.getHead_inputuser())) {
            mshopDockEsbPMSG013000303ReqEntity.setHead_inputuser(dockEsbConfig.getTransTeller());
        }

        // 配置交易机构
        if (super.isEmpty(mshopDockEsbPMSG013000303ReqEntity.getHead_sub_branch_code())) {
            mshopDockEsbPMSG013000303ReqEntity.setHead_sub_branch_code("3004");
        }

        // 请求报文非空字段校验
        if (!mshopDockEsbPMSG013000303ReqEntity.checkIsEmpty()) {
            logger.info(mshopDockEsbPMSG013000303ReqEntity.getMessage());
            mshopDockEsbPMSG013000303RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000006);
            return mshopDockEsbPMSG013000303RespEntity;
        }

        // 规定最大长度的字段
        if (!mshopDockEsbPMSG013000303ReqEntity.checkOverBit()) {
            logger.info(mshopDockEsbPMSG013000303ReqEntity.getMessage());
            mshopDockEsbPMSG013000303RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000009);
            return mshopDockEsbPMSG013000303RespEntity;
        }

        String reqJson = JsonUtil.mapToJson(mshopDockEsbPMSG013000303ReqEntity.getMshopDockEsbPMSG013000303ReqEntityMap());
        logger.info("金信微金融--对接服务层--ESB代理--产品营销平台--活动信息查询--营销活动明细团购信息查询--请求--实体--请求报文:" + reqJson);
        String respJson = LnrccHttpUtil.sendHttpEsb(dockEsbConfig.getHttpUrl(), reqJson, dockEsbConfig.getHttpEncode(), dockEsbConfig.getHttpMessageFormat(), dockEsbConfig.getHttpTimeOut());
        logger.info("金信微金融--对接服务层--ESB代理--产品营销平台--活动信息查询--营销活动明细团购信息查询--应答--实体--应答报文:" + respJson);
        if (super.isEmpty(respJson)) {
            return mshopDockEsbPMSG013000303RespEntity;
        }

        mshopDockEsbPMSG013000303RespEntity.setMshopDockEsbPMSG013000303RespEntityMap(JsonUtil.jsonToMap(respJson));
        return mshopDockEsbPMSG013000303RespEntity;
    }

}
