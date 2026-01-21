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
import com.cn.lnrcc.mshop.dock.esb.entity.pms.MshopDockEsbPMSC023001701ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.pms.MshopDockEsbPMSC023001701RespEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.pms.MshopDockEsbPMSC023001702ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.pms.MshopDockEsbPMSC023001702RespEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.pms.MshopDockEsbPMSC023001703ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.pms.MshopDockEsbPMSC023001703RespEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.pms.MshopDockEsbPMSC023001704ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.pms.MshopDockEsbPMSC023001704RespEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.pms.MshopDockEsbPMSC023001705ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.pms.MshopDockEsbPMSC023001705RespEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.pms.MshopDockEsbPMSC023001706ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.pms.MshopDockEsbPMSC023001706RespEntity;
import com.cn.lnrcc.utils.http.LnrccHttpUtil;
import com.cn.lnrcc.utils.json.JsonUtil;

/**
 * @金信微金融--对接服务层--ESB代理--产品营销平台--客户活动信息查询--服务类
 * @author 包洪利
 */
@Service(interfaceClass = MshopDockEsbPMSC0230017Interface.class, timeout = 120000)
@Component
public class MshopDockEsbPMSC0230017Service extends MshopDockEsbPMSCommonService implements MshopDockEsbPMSC0230017Interface {

    private final static Logger logger = LoggerFactory.getLogger(MshopDockEsbPMSC0230017Service.class);

    /** 对接服务层--mshop对接服务层ESB代理服务群配置 */
    @Autowired
    private DockEsbConfig dockEsbConfig;

    /** Redis缓存服务 */
    @Reference(timeout = 120000)
    private CacheInterface cacheInterface;

    /**
     * @调用客户活动收益历史查询
     * @param mshopDockEsbPMSC023001701ReqEntity 金信微金融--对接服务层--ESB代理--产品营销平台--客户活动信息查询--客户活动收益历史查询--请求--实体
     * @return MshopDockEsbPMSC023001701RespEntity 金信微金融--对接服务层--ESB代理--产品营销平台--客户活动信息查询--客户活动收益历史查询--应答--实体
     * @throws Exception
     */
    public MshopDockEsbPMSC023001701RespEntity call01ToS10080(MshopDockEsbPMSC023001701ReqEntity mshopDockEsbPMSC023001701ReqEntity) throws Exception {

        // 金信微金融--对接服务层--ESB代理--产品营销平台--客户活动信息查询--客户活动收益历史查询--应答--实体
        MshopDockEsbPMSC023001701RespEntity mshopDockEsbPMSC023001701RespEntity = new MshopDockEsbPMSC023001701RespEntity();

        // 请求报文校验
        if (mshopDockEsbPMSC023001701ReqEntity == null) {
            logger.info(MessageConst.RETURN_MSG_0000000002);
            mshopDockEsbPMSC023001701RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000002);
            return mshopDockEsbPMSC023001701RespEntity;
        }

        // 配置报文头
        mshopDockEsbPMSC023001701ReqEntity.setMshopDockEsbCommonEntityMap(
                super.getEsbMessageReqHeadInfo(
                        "C0230017", "01", dockEsbConfig.getSysName(), dockEsbConfig.getChannelNumName(), 
                        cacheInterface.getSeq(dockEsbConfig.getSysName() + ":esb"), dockEsbConfig.getSysPadd(), 
                        5, super.getKey0_Z(dockEsbConfig.getSysName(), 30)));

        // 配置交易柜员
        if (super.isEmpty(mshopDockEsbPMSC023001701ReqEntity.getHead_inputuser())) {
            mshopDockEsbPMSC023001701ReqEntity.setHead_inputuser(dockEsbConfig.getTransTeller());
        }

        // 配置交易机构
        if (super.isEmpty(mshopDockEsbPMSC023001701ReqEntity.getHead_sub_branch_code())) {
            mshopDockEsbPMSC023001701ReqEntity.setHead_sub_branch_code("3004");
        }

        // 请求报文非空字段校验
        if (!mshopDockEsbPMSC023001701ReqEntity.checkIsEmpty()) {
            logger.info(mshopDockEsbPMSC023001701ReqEntity.getMessage());
            mshopDockEsbPMSC023001701RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000006);
            return mshopDockEsbPMSC023001701RespEntity;
        }

        // 规定最大长度的字段
        if (!mshopDockEsbPMSC023001701ReqEntity.checkOverBit()) {
            logger.info(mshopDockEsbPMSC023001701ReqEntity.getMessage());
            mshopDockEsbPMSC023001701RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000009);
            return mshopDockEsbPMSC023001701RespEntity;
        }

        String reqJson = JsonUtil.mapToJson(mshopDockEsbPMSC023001701ReqEntity.getMshopDockEsbPMSC023001701ReqEntityMap());
        logger.info("金信微金融--对接服务层--ESB代理--产品营销平台--客户活动信息查询--客户活动收益历史查询--请求--实体--请求报文:" + reqJson);
        String respJson = LnrccHttpUtil.sendHttpEsb(dockEsbConfig.getHttpUrl(), reqJson, dockEsbConfig.getHttpEncode(), dockEsbConfig.getHttpMessageFormat(), dockEsbConfig.getHttpTimeOut());
        logger.info("金信微金融--对接服务层--ESB代理--产品营销平台--客户活动信息查询--客户活动收益历史查询--应答--实体--应答报文:" + respJson);
        if (super.isEmpty(respJson)) {
            return mshopDockEsbPMSC023001701RespEntity;
        }

        mshopDockEsbPMSC023001701RespEntity.setMshopDockEsbPMSC023001701RespEntityMap(JsonUtil.jsonToMap(respJson));
        return mshopDockEsbPMSC023001701RespEntity;
    }

    /**
     * @调用客户参与活动查询
     * @param mshopDockEsbPMSC023001702ReqEntity 金信微金融--对接服务层--ESB代理--产品营销平台--客户活动信息查询--客户参与活动查询--请求--实体
     * @return MshopDockEsbPMSC023001702RespEntity 金信微金融--对接服务层--ESB代理--产品营销平台--客户活动信息查询--客户参与活动查询--应答--实体
     * @throws Exception
     */
    public MshopDockEsbPMSC023001702RespEntity call02ToS10070(MshopDockEsbPMSC023001702ReqEntity mshopDockEsbPMSC023001702ReqEntity) throws Exception {

        // 金信微金融--对接服务层--ESB代理--产品营销平台--客户活动信息查询--客户参与活动查询--应答--实体
        MshopDockEsbPMSC023001702RespEntity mshopDockEsbPMSC023001702RespEntity = new MshopDockEsbPMSC023001702RespEntity();

        // 请求报文校验
        if (mshopDockEsbPMSC023001702ReqEntity == null) {
            logger.info(MessageConst.RETURN_MSG_0000000002);
            mshopDockEsbPMSC023001702RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000002);
            return mshopDockEsbPMSC023001702RespEntity;
        }

        // 配置报文头
        mshopDockEsbPMSC023001702ReqEntity.setMshopDockEsbCommonEntityMap(
                super.getEsbMessageReqHeadInfo(
                        "C0230017", "02", dockEsbConfig.getSysName(), dockEsbConfig.getChannelNumName(), 
                        cacheInterface.getSeq(dockEsbConfig.getSysName() + ":esb"), dockEsbConfig.getSysPadd(), 
                        5, super.getKey0_Z(dockEsbConfig.getSysName(), 30)));

        // 配置交易柜员
        if (super.isEmpty(mshopDockEsbPMSC023001702ReqEntity.getHead_inputuser())) {
            mshopDockEsbPMSC023001702ReqEntity.setHead_inputuser(dockEsbConfig.getTransTeller());
        }

        // 配置交易机构
        if (super.isEmpty(mshopDockEsbPMSC023001702ReqEntity.getHead_sub_branch_code())) {
            mshopDockEsbPMSC023001702ReqEntity.setHead_sub_branch_code("3004");
        }

        // 请求报文非空字段校验
        if (!mshopDockEsbPMSC023001702ReqEntity.checkIsEmpty()) {
            logger.info(mshopDockEsbPMSC023001702ReqEntity.getMessage());
            mshopDockEsbPMSC023001702RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000006);
            return mshopDockEsbPMSC023001702RespEntity;
        }

        // 规定最大长度的字段
        if (!mshopDockEsbPMSC023001702ReqEntity.checkOverBit()) {
            logger.info(mshopDockEsbPMSC023001702ReqEntity.getMessage());
            mshopDockEsbPMSC023001702RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000009);
            return mshopDockEsbPMSC023001702RespEntity;
        }

        String reqJson = JsonUtil.mapToJson(mshopDockEsbPMSC023001702ReqEntity.getMshopDockEsbPMSC023001702ReqEntityMap());
        logger.info("金信微金融--对接服务层--ESB代理--产品营销平台--客户活动信息查询--客户参与活动查询--请求--实体--请求报文:" + reqJson);
        String respJson = LnrccHttpUtil.sendHttpEsb(dockEsbConfig.getHttpUrl(), reqJson, dockEsbConfig.getHttpEncode(), dockEsbConfig.getHttpMessageFormat(), dockEsbConfig.getHttpTimeOut());
        logger.info("金信微金融--对接服务层--ESB代理--产品营销平台--客户活动信息查询--客户参与活动查询--应答--实体--应答报文:" + respJson);
        if (super.isEmpty(respJson)) {
            return mshopDockEsbPMSC023001702RespEntity;
        }

        mshopDockEsbPMSC023001702RespEntity.setMshopDockEsbPMSC023001702RespEntityMap(JsonUtil.jsonToMap(respJson));
        return mshopDockEsbPMSC023001702RespEntity;
    }

    /**
     * @调用客户持有权益查询
     * @param mshopDockEsbPMSC023001703ReqEntity 金信微金融--对接服务层--ESB代理--产品营销平台--客户活动信息查询--客户持有权益查询--请求--实体
     * @return MshopDockEsbPMSC023001703RespEntity 金信微金融--对接服务层--ESB代理--产品营销平台--客户活动信息查询--客户持有权益查询--应答--实体
     * @throws Exception
     */
    public MshopDockEsbPMSC023001703RespEntity call03ToS10060(MshopDockEsbPMSC023001703ReqEntity mshopDockEsbPMSC023001703ReqEntity) throws Exception {

        // 金信微金融--对接服务层--ESB代理--产品营销平台--客户活动信息查询--客户持有权益查询--应答--实体
        MshopDockEsbPMSC023001703RespEntity mshopDockEsbPMSC023001703RespEntity = new MshopDockEsbPMSC023001703RespEntity();

        // 请求报文校验
        if (mshopDockEsbPMSC023001703ReqEntity == null) {
            logger.info(MessageConst.RETURN_MSG_0000000002);
            mshopDockEsbPMSC023001703RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000002);
            return mshopDockEsbPMSC023001703RespEntity;
        }

        // 配置报文头
        mshopDockEsbPMSC023001703ReqEntity.setMshopDockEsbCommonEntityMap(
                super.getEsbMessageReqHeadInfo(
                        "C0230017", "03", dockEsbConfig.getSysName(), dockEsbConfig.getChannelNumName(), 
                        cacheInterface.getSeq(dockEsbConfig.getSysName() + ":esb"), dockEsbConfig.getSysPadd(), 
                        5, super.getKey0_Z(dockEsbConfig.getSysName(), 30)));

        // 配置交易柜员
        if (super.isEmpty(mshopDockEsbPMSC023001703ReqEntity.getHead_inputuser())) {
            mshopDockEsbPMSC023001703ReqEntity.setHead_inputuser(dockEsbConfig.getTransTeller());
        }

        // 配置交易机构
        if (super.isEmpty(mshopDockEsbPMSC023001703ReqEntity.getHead_sub_branch_code())) {
            mshopDockEsbPMSC023001703ReqEntity.setHead_sub_branch_code("3004");
        }

        // 请求报文非空字段校验
        if (!mshopDockEsbPMSC023001703ReqEntity.checkIsEmpty()) {
            logger.info(mshopDockEsbPMSC023001703ReqEntity.getMessage());
            mshopDockEsbPMSC023001703RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000006);
            return mshopDockEsbPMSC023001703RespEntity;
        }

        // 规定最大长度的字段
        if (!mshopDockEsbPMSC023001703ReqEntity.checkOverBit()) {
            logger.info(mshopDockEsbPMSC023001703ReqEntity.getMessage());
            mshopDockEsbPMSC023001703RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000009);
            return mshopDockEsbPMSC023001703RespEntity;
        }

        String reqJson = JsonUtil.mapToJson(mshopDockEsbPMSC023001703ReqEntity.getMshopDockEsbPMSC023001703ReqEntityMap());
        logger.info("金信微金融--对接服务层--ESB代理--产品营销平台--客户活动信息查询--客户持有权益查询--请求--实体--请求报文:" + reqJson);
        String respJson = LnrccHttpUtil.sendHttpEsb(dockEsbConfig.getHttpUrl(), reqJson, dockEsbConfig.getHttpEncode(), dockEsbConfig.getHttpMessageFormat(), dockEsbConfig.getHttpTimeOut());
        logger.info("金信微金融--对接服务层--ESB代理--产品营销平台--客户活动信息查询--客户持有权益查询--应答--实体--应答报文:" + respJson);
        if (super.isEmpty(respJson)) {
            return mshopDockEsbPMSC023001703RespEntity;
        }

        mshopDockEsbPMSC023001703RespEntity.setMshopDockEsbPMSC023001703RespEntityMap(JsonUtil.jsonToMap(respJson));
        return mshopDockEsbPMSC023001703RespEntity;
    }

    /**
     * @调用客户持仓明细查询
     * @param mshopDockEsbPMSC023001704ReqEntity 金信微金融--对接服务层--ESB代理--产品营销平台--客户活动信息查询--客户持仓明细查询--请求--实体
     * @return MshopDockEsbPMSC023001704RespEntity 金信微金融--对接服务层--ESB代理--产品营销平台--客户活动信息查询--客户持仓明细查询--应答--实体
     * @throws Exception
     */
    public MshopDockEsbPMSC023001704RespEntity call04ToS10050(MshopDockEsbPMSC023001704ReqEntity mshopDockEsbPMSC023001704ReqEntity) throws Exception {

        // 金信微金融--对接服务层--ESB代理--产品营销平台--客户活动信息查询--客户持仓明细查询--应答--实体
        MshopDockEsbPMSC023001704RespEntity mshopDockEsbPMSC023001704RespEntity = new MshopDockEsbPMSC023001704RespEntity();

        // 请求报文校验
        if (mshopDockEsbPMSC023001704ReqEntity == null) {
            logger.info(MessageConst.RETURN_MSG_0000000002);
            mshopDockEsbPMSC023001704RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000002);
            return mshopDockEsbPMSC023001704RespEntity;
        }

        // 配置报文头
        mshopDockEsbPMSC023001704ReqEntity.setMshopDockEsbCommonEntityMap(
                super.getEsbMessageReqHeadInfo(
                        "C0230017", "04", dockEsbConfig.getSysName(), dockEsbConfig.getChannelNumName(), 
                        cacheInterface.getSeq(dockEsbConfig.getSysName() + ":esb"), dockEsbConfig.getSysPadd(), 
                        5, super.getKey0_Z(dockEsbConfig.getSysName(), 30)));

        // 配置交易柜员
        if (super.isEmpty(mshopDockEsbPMSC023001704ReqEntity.getHead_inputuser())) {
            mshopDockEsbPMSC023001704ReqEntity.setHead_inputuser(dockEsbConfig.getTransTeller());
        }

        // 配置交易机构
        if (super.isEmpty(mshopDockEsbPMSC023001704ReqEntity.getHead_sub_branch_code())) {
            mshopDockEsbPMSC023001704ReqEntity.setHead_sub_branch_code("3004");
        }

        // 请求报文非空字段校验
        if (!mshopDockEsbPMSC023001704ReqEntity.checkIsEmpty()) {
            logger.info(mshopDockEsbPMSC023001704ReqEntity.getMessage());
            mshopDockEsbPMSC023001704RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000006);
            return mshopDockEsbPMSC023001704RespEntity;
        }

        // 规定最大长度的字段
        if (!mshopDockEsbPMSC023001704ReqEntity.checkOverBit()) {
            logger.info(mshopDockEsbPMSC023001704ReqEntity.getMessage());
            mshopDockEsbPMSC023001704RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000009);
            return mshopDockEsbPMSC023001704RespEntity;
        }

        String reqJson = JsonUtil.mapToJson(mshopDockEsbPMSC023001704ReqEntity.getMshopDockEsbPMSC023001704ReqEntityMap());
        logger.info("金信微金融--对接服务层--ESB代理--产品营销平台--客户活动信息查询--客户持仓明细查询--请求--实体--请求报文:" + reqJson);
        String respJson = LnrccHttpUtil.sendHttpEsb(dockEsbConfig.getHttpUrl(), reqJson, dockEsbConfig.getHttpEncode(), dockEsbConfig.getHttpMessageFormat(), dockEsbConfig.getHttpTimeOut());
        logger.info("金信微金融--对接服务层--ESB代理--产品营销平台--客户活动信息查询--客户持仓明细查询--应答--实体--应答报文:" + respJson);
        if (super.isEmpty(respJson)) {
            return mshopDockEsbPMSC023001704RespEntity;
        }

        mshopDockEsbPMSC023001704RespEntity.setMshopDockEsbPMSC023001704RespEntityMap(JsonUtil.jsonToMap(respJson));
        return mshopDockEsbPMSC023001704RespEntity;
    }

    /**
     * @调用客户可持有权益查询
     * @param mshopDockEsbPMSC023001705ReqEntity 金信微金融--对接服务层--ESB代理--产品营销平台--客户活动信息查询--客户可持有权益查询--请求--实体
     * @return MshopDockEsbPMSC023001705RespEntity 金信微金融--对接服务层--ESB代理--产品营销平台--客户活动信息查询--客户可持有权益查询--应答--实体
     * @throws Exception
     */
    public MshopDockEsbPMSC023001705RespEntity call05ToS10090(MshopDockEsbPMSC023001705ReqEntity mshopDockEsbPMSC023001705ReqEntity) throws Exception {

        // 金信微金融--对接服务层--ESB代理--产品营销平台--客户活动信息查询--客户可持有权益查询--应答--实体
        MshopDockEsbPMSC023001705RespEntity mshopDockEsbPMSC023001705RespEntity = new MshopDockEsbPMSC023001705RespEntity();

        // 请求报文校验
        if (mshopDockEsbPMSC023001705ReqEntity == null) {
            logger.info(MessageConst.RETURN_MSG_0000000002);
            mshopDockEsbPMSC023001705RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000002);
            return mshopDockEsbPMSC023001705RespEntity;
        }

        // 配置报文头
        mshopDockEsbPMSC023001705ReqEntity.setMshopDockEsbCommonEntityMap(
                super.getEsbMessageReqHeadInfo(
                        "C0230017", "05", dockEsbConfig.getSysName(), dockEsbConfig.getChannelNumName(), 
                        cacheInterface.getSeq(dockEsbConfig.getSysName() + ":esb"), dockEsbConfig.getSysPadd(), 
                        5, super.getKey0_Z(dockEsbConfig.getSysName(), 30)));

        // 配置交易柜员
        if (super.isEmpty(mshopDockEsbPMSC023001705ReqEntity.getHead_inputuser())) {
            mshopDockEsbPMSC023001705ReqEntity.setHead_inputuser(dockEsbConfig.getTransTeller());
        }

        // 配置交易机构
        if (super.isEmpty(mshopDockEsbPMSC023001705ReqEntity.getHead_sub_branch_code())) {
            mshopDockEsbPMSC023001705ReqEntity.setHead_sub_branch_code("3004");
        }

        // 请求报文非空字段校验
        if (!mshopDockEsbPMSC023001705ReqEntity.checkIsEmpty()) {
            logger.info(mshopDockEsbPMSC023001705ReqEntity.getMessage());
            mshopDockEsbPMSC023001705RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000006);
            return mshopDockEsbPMSC023001705RespEntity;
        }

        // 规定最大长度的字段
        if (!mshopDockEsbPMSC023001705ReqEntity.checkOverBit()) {
            logger.info(mshopDockEsbPMSC023001705ReqEntity.getMessage());
            mshopDockEsbPMSC023001705RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000009);
            return mshopDockEsbPMSC023001705RespEntity;
        }

        String reqJson = JsonUtil.mapToJson(mshopDockEsbPMSC023001705ReqEntity.getMshopDockEsbPMSC023001705ReqEntityMap());
        logger.info("金信微金融--对接服务层--ESB代理--产品营销平台--客户活动信息查询--客户可持有权益查询--请求--实体--请求报文:" + reqJson);
        String respJson = LnrccHttpUtil.sendHttpEsb(dockEsbConfig.getHttpUrl(), reqJson, dockEsbConfig.getHttpEncode(), dockEsbConfig.getHttpMessageFormat(), dockEsbConfig.getHttpTimeOut());
        logger.info("金信微金融--对接服务层--ESB代理--产品营销平台--客户活动信息查询--客户可持有权益查询--应答--实体--应答报文:" + respJson);
        if (super.isEmpty(respJson)) {
            return mshopDockEsbPMSC023001705RespEntity;
        }

        mshopDockEsbPMSC023001705RespEntity.setMshopDockEsbPMSC023001705RespEntityMap(JsonUtil.jsonToMap(respJson));
        return mshopDockEsbPMSC023001705RespEntity;
    }

    /**
     * @调用客户持仓查询(列表)
     * @param mshopDockEsbPMSC023001706ReqEntity 金信微金融--对接服务层--ESB代理--产品营销平台--客户活动信息查询--客户持仓查询(列表)--请求--实体
     * @return MshopDockEsbPMSC023001706RespEntity 金信微金融--对接服务层--ESB代理--产品营销平台--客户活动信息查询--客户持仓查询(列表)--应答--实体
     * @throws Exception
     */
    public MshopDockEsbPMSC023001706RespEntity call06ToS10051(MshopDockEsbPMSC023001706ReqEntity mshopDockEsbPMSC023001706ReqEntity) throws Exception {

        // 金信微金融--对接服务层--ESB代理--产品营销平台--客户活动信息查询--客户持仓查询(列表)--应答--实体
        MshopDockEsbPMSC023001706RespEntity mshopDockEsbPMSC023001706RespEntity = new MshopDockEsbPMSC023001706RespEntity();

        // 请求报文校验
        if (mshopDockEsbPMSC023001706ReqEntity == null) {
            logger.info(MessageConst.RETURN_MSG_0000000002);
            mshopDockEsbPMSC023001706RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000002);
            return mshopDockEsbPMSC023001706RespEntity;
        }

        // 配置报文头
        mshopDockEsbPMSC023001706ReqEntity.setMshopDockEsbCommonEntityMap(
                super.getEsbMessageReqHeadInfo(
                        "C0230017", "06", dockEsbConfig.getSysName(), dockEsbConfig.getChannelNumName(), 
                        cacheInterface.getSeq(dockEsbConfig.getSysName() + ":esb"), dockEsbConfig.getSysPadd(), 
                        5, super.getKey0_Z(dockEsbConfig.getSysName(), 30)));

        // 配置交易柜员
        if (super.isEmpty(mshopDockEsbPMSC023001706ReqEntity.getHead_inputuser())) {
            mshopDockEsbPMSC023001706ReqEntity.setHead_inputuser(dockEsbConfig.getTransTeller());
        }

        // 配置交易机构
        if (super.isEmpty(mshopDockEsbPMSC023001706ReqEntity.getHead_sub_branch_code())) {
            mshopDockEsbPMSC023001706ReqEntity.setHead_sub_branch_code("3004");
        }

        // 请求报文非空字段校验
        if (!mshopDockEsbPMSC023001706ReqEntity.checkIsEmpty()) {
            logger.info(mshopDockEsbPMSC023001706ReqEntity.getMessage());
            mshopDockEsbPMSC023001706RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000006);
            return mshopDockEsbPMSC023001706RespEntity;
        }

        // 规定最大长度的字段
        if (!mshopDockEsbPMSC023001706ReqEntity.checkOverBit()) {
            logger.info(mshopDockEsbPMSC023001706ReqEntity.getMessage());
            mshopDockEsbPMSC023001706RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000009);
            return mshopDockEsbPMSC023001706RespEntity;
        }

        String reqJson = JsonUtil.mapToJson(mshopDockEsbPMSC023001706ReqEntity.getMshopDockEsbPMSC023001706ReqEntityMap());
        logger.info("金信微金融--对接服务层--ESB代理--产品营销平台--客户活动信息查询--客户持仓查询(列表)--请求--实体--请求报文:" + reqJson);
        String respJson = LnrccHttpUtil.sendHttpEsb(dockEsbConfig.getHttpUrl(), reqJson, dockEsbConfig.getHttpEncode(), dockEsbConfig.getHttpMessageFormat(), dockEsbConfig.getHttpTimeOut());
        logger.info("金信微金融--对接服务层--ESB代理--产品营销平台--客户活动信息查询--客户持仓查询(列表)--应答--实体--应答报文:" + respJson);
        if (super.isEmpty(respJson)) {
            return mshopDockEsbPMSC023001706RespEntity;
        }

        mshopDockEsbPMSC023001706RespEntity.setMshopDockEsbPMSC023001706RespEntityMap(JsonUtil.jsonToMap(respJson));
        return mshopDockEsbPMSC023001706RespEntity;
    }

}
