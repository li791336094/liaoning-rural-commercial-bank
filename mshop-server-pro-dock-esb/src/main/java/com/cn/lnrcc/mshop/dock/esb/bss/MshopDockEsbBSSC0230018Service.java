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
import com.cn.lnrcc.mshop.dock.esb.entity.bss.MshopDockEsbBSSC023001801ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.bss.MshopDockEsbBSSC023001801RespEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.bss.MshopDockEsbBSSC023001802ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.bss.MshopDockEsbBSSC023001802RespEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.bss.MshopDockEsbBSSC023001803ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.bss.MshopDockEsbBSSC023001803RespEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.bss.MshopDockEsbBSSC023001804ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.bss.MshopDockEsbBSSC023001804RespEntity;
import com.cn.lnrcc.utils.http.LnrccHttpUtil;
import com.cn.lnrcc.utils.json.JsonUtil;

/**
 * @金信微金融--对接服务层--ESB代理--智能厅堂系统--机构信息查询--服务类
 * @author 包洪利
 */
@Service(interfaceClass = MshopDockEsbBSSC0230018Interface.class, timeout = 120000)
@Component
public class MshopDockEsbBSSC0230018Service extends MshopDockEsbBSSCommonService implements MshopDockEsbBSSC0230018Interface {

    private final static Logger logger = LoggerFactory.getLogger(MshopDockEsbBSSC0230018Service.class);

    /** 对接服务层--mshop对接服务层ESB代理服务群配置 */
    @Autowired
    private DockEsbConfig dockEsbConfig;

    /** Redis缓存服务 */
    @Reference(timeout = 120000)
    private CacheInterface cacheInterface;

    /**
     * @调用机构信息查询
     * @param mshopDockEsbBSSC023001801ReqEntity 金信微金融--对接服务层--ESB代理--智能厅堂系统--机构信息查询--机构信息查询--请求--实体
     * @return MshopDockEsbBSSC023001801RespEntity 金信微金融--对接服务层--ESB代理--智能厅堂系统--机构信息查询--机构信息查询--应答--实体
     * @throws Exception
     */
    public MshopDockEsbBSSC023001801RespEntity call01ToNXYCR001(MshopDockEsbBSSC023001801ReqEntity mshopDockEsbBSSC023001801ReqEntity) throws Exception {

        // 金信微金融--对接服务层--ESB代理--智能厅堂系统--机构信息查询--机构信息查询--应答--实体
        MshopDockEsbBSSC023001801RespEntity mshopDockEsbBSSC023001801RespEntity = new MshopDockEsbBSSC023001801RespEntity();

        // 请求报文校验
        if (mshopDockEsbBSSC023001801ReqEntity == null) {
            logger.info(MessageConst.RETURN_MSG_0000000002);
            mshopDockEsbBSSC023001801RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000002);
            return mshopDockEsbBSSC023001801RespEntity;
        }

        // 配置报文头
        mshopDockEsbBSSC023001801ReqEntity.setMshopDockEsbCommonEntityMap(
                super.getEsbMessageReqHeadInfo(
                        "C0230018", "01", dockEsbConfig.getSysName(), dockEsbConfig.getChannelNumName(), 
                        cacheInterface.getSeq(dockEsbConfig.getSysName() + ":esb"), dockEsbConfig.getSysPadd(), 
                        5, super.getKey0_Z(dockEsbConfig.getSysName(), 30)));

        // 请求报文非空字段校验
        if (!mshopDockEsbBSSC023001801ReqEntity.checkIsEmpty()) {
            logger.info(mshopDockEsbBSSC023001801ReqEntity.getMessage());
            mshopDockEsbBSSC023001801RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000006);
            return mshopDockEsbBSSC023001801RespEntity;
        }

        // 规定最大长度的字段
        if (!mshopDockEsbBSSC023001801ReqEntity.checkOverBit()) {
            logger.info(mshopDockEsbBSSC023001801ReqEntity.getMessage());
            mshopDockEsbBSSC023001801RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000009);
            return mshopDockEsbBSSC023001801RespEntity;
        }

        String reqJson = JsonUtil.mapToJson(mshopDockEsbBSSC023001801ReqEntity.getMshopDockEsbBSSC023001801ReqEntityMap());
        logger.info("金信微金融--对接服务层--ESB代理--智能厅堂系统--机构信息查询--机构信息查询--请求--实体--请求报文:" + reqJson);
        String respJson = LnrccHttpUtil.sendHttpEsb(dockEsbConfig.getHttpUrl(), reqJson, dockEsbConfig.getHttpEncode(), dockEsbConfig.getHttpMessageFormat(), dockEsbConfig.getHttpTimeOut());
        logger.info("金信微金融--对接服务层--ESB代理--智能厅堂系统--机构信息查询--机构信息查询--应答--实体--应答报文:" + respJson);
        if (super.isEmpty(respJson)) {
            return mshopDockEsbBSSC023001801RespEntity;
        }

        mshopDockEsbBSSC023001801RespEntity.setMshopDockEsbBSSC023001801RespEntityMap(JsonUtil.jsonToMap(respJson));
        return mshopDockEsbBSSC023001801RespEntity;
    }

    /**
     * @调用机构可预约时段查询
     * @param mshopDockEsbBSSC023001802ReqEntity 金信微金融--对接服务层--ESB代理--智能厅堂系统--机构信息查询--机构可预约时段查询--请求--实体
     * @return MshopDockEsbBSSC023001802RespEntity 金信微金融--对接服务层--ESB代理--智能厅堂系统--机构信息查询--机构可预约时段查询--应答--实体
     * @throws Exception
     */
    public MshopDockEsbBSSC023001802RespEntity call02ToNXYCR002(MshopDockEsbBSSC023001802ReqEntity mshopDockEsbBSSC023001802ReqEntity) throws Exception {

        // 金信微金融--对接服务层--ESB代理--智能厅堂系统--机构信息查询--机构可预约时段查询--应答--实体
        MshopDockEsbBSSC023001802RespEntity mshopDockEsbBSSC023001802RespEntity = new MshopDockEsbBSSC023001802RespEntity();

        // 请求报文校验
        if (mshopDockEsbBSSC023001802ReqEntity == null) {
            logger.info(MessageConst.RETURN_MSG_0000000002);
            mshopDockEsbBSSC023001802RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000002);
            return mshopDockEsbBSSC023001802RespEntity;
        }

        // 配置报文头
        mshopDockEsbBSSC023001802ReqEntity.setMshopDockEsbCommonEntityMap(
                super.getEsbMessageReqHeadInfo(
                        "C0230018", "02", dockEsbConfig.getSysName(), dockEsbConfig.getChannelNumName(), 
                        cacheInterface.getSeq(dockEsbConfig.getSysName() + ":esb"), dockEsbConfig.getSysPadd(), 
                        5, super.getKey0_Z(dockEsbConfig.getSysName(), 30)));

        // 请求报文非空字段校验
        if (!mshopDockEsbBSSC023001802ReqEntity.checkIsEmpty()) {
            logger.info(mshopDockEsbBSSC023001802ReqEntity.getMessage());
            mshopDockEsbBSSC023001802RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000006);
            return mshopDockEsbBSSC023001802RespEntity;
        }

        // 规定最大长度的字段
        if (!mshopDockEsbBSSC023001802ReqEntity.checkOverBit()) {
            logger.info(mshopDockEsbBSSC023001802ReqEntity.getMessage());
            mshopDockEsbBSSC023001802RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000009);
            return mshopDockEsbBSSC023001802RespEntity;
        }

        String reqJson = JsonUtil.mapToJson(mshopDockEsbBSSC023001802ReqEntity.getMshopDockEsbBSSC023001802ReqEntityMap());
        logger.info("金信微金融--对接服务层--ESB代理--智能厅堂系统--机构信息查询--机构可预约时段查询--请求--实体--请求报文:" + reqJson);
        String respJson = LnrccHttpUtil.sendHttpEsb(dockEsbConfig.getHttpUrl(), reqJson, dockEsbConfig.getHttpEncode(), dockEsbConfig.getHttpMessageFormat(), dockEsbConfig.getHttpTimeOut());
        logger.info("金信微金融--对接服务层--ESB代理--智能厅堂系统--机构信息查询--机构可预约时段查询--应答--实体--应答报文:" + respJson);
        if (super.isEmpty(respJson)) {
            return mshopDockEsbBSSC023001802RespEntity;
        }

        mshopDockEsbBSSC023001802RespEntity.setMshopDockEsbBSSC023001802RespEntityMap(JsonUtil.jsonToMap(respJson));
        return mshopDockEsbBSSC023001802RespEntity;
    }

    /**
     * @调用机构预约限额查询
     * @param mshopDockEsbBSSC023001803ReqEntity 金信微金融--对接服务层--ESB代理--智能厅堂系统--机构信息查询--机构预约限额查询--请求--实体
     * @return MshopDockEsbBSSC023001803RespEntity 金信微金融--对接服务层--ESB代理--智能厅堂系统--机构信息查询--机构预约限额查询--应答--实体
     * @throws Exception
     */
    public MshopDockEsbBSSC023001803RespEntity call03ToNXYCR010(MshopDockEsbBSSC023001803ReqEntity mshopDockEsbBSSC023001803ReqEntity) throws Exception {

        // 金信微金融--对接服务层--ESB代理--智能厅堂系统--机构信息查询--机构预约限额查询--应答--实体
        MshopDockEsbBSSC023001803RespEntity mshopDockEsbBSSC023001803RespEntity = new MshopDockEsbBSSC023001803RespEntity();

        // 请求报文校验
        if (mshopDockEsbBSSC023001803ReqEntity == null) {
            logger.info(MessageConst.RETURN_MSG_0000000002);
            mshopDockEsbBSSC023001803RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000002);
            return mshopDockEsbBSSC023001803RespEntity;
        }

        // 配置报文头
        mshopDockEsbBSSC023001803ReqEntity.setMshopDockEsbCommonEntityMap(
                super.getEsbMessageReqHeadInfo(
                        "C0230018", "03", dockEsbConfig.getSysName(), dockEsbConfig.getChannelNumName(), 
                        cacheInterface.getSeq(dockEsbConfig.getSysName() + ":esb"), dockEsbConfig.getSysPadd(), 
                        5, super.getKey0_Z(dockEsbConfig.getSysName(), 30)));

        // 请求报文非空字段校验
        if (!mshopDockEsbBSSC023001803ReqEntity.checkIsEmpty()) {
            logger.info(mshopDockEsbBSSC023001803ReqEntity.getMessage());
            mshopDockEsbBSSC023001803RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000006);
            return mshopDockEsbBSSC023001803RespEntity;
        }

        // 规定最大长度的字段
        if (!mshopDockEsbBSSC023001803ReqEntity.checkOverBit()) {
            logger.info(mshopDockEsbBSSC023001803ReqEntity.getMessage());
            mshopDockEsbBSSC023001803RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000009);
            return mshopDockEsbBSSC023001803RespEntity;
        }

        String reqJson = JsonUtil.mapToJson(mshopDockEsbBSSC023001803ReqEntity.getMshopDockEsbBSSC023001803ReqEntityMap());
        logger.info("金信微金融--对接服务层--ESB代理--智能厅堂系统--机构信息查询--机构预约限额查询--请求--实体--请求报文:" + reqJson);
        String respJson = LnrccHttpUtil.sendHttpEsb(dockEsbConfig.getHttpUrl(), reqJson, dockEsbConfig.getHttpEncode(), dockEsbConfig.getHttpMessageFormat(), dockEsbConfig.getHttpTimeOut());
        logger.info("金信微金融--对接服务层--ESB代理--智能厅堂系统--机构信息查询--机构预约限额查询--应答--实体--应答报文:" + respJson);
        if (super.isEmpty(respJson)) {
            return mshopDockEsbBSSC023001803RespEntity;
        }

        mshopDockEsbBSSC023001803RespEntity.setMshopDockEsbBSSC023001803RespEntityMap(JsonUtil.jsonToMap(respJson));
        return mshopDockEsbBSSC023001803RespEntity;
    }

    /**
     * @调用各业务类型预约提前时间查询
     * @param mshopDockEsbBSSC023001804ReqEntity 金信微金融--对接服务层--ESB代理--智能厅堂系统--机构信息查询--各业务类型预约提前时间查询--请求--实体
     * @return MshopDockEsbBSSC023001804RespEntity 金信微金融--对接服务层--ESB代理--智能厅堂系统--机构信息查询--各业务类型预约提前时间查询--应答--实体
     * @throws Exception
     */
    public MshopDockEsbBSSC023001804RespEntity call04ToNXYCR011(MshopDockEsbBSSC023001804ReqEntity mshopDockEsbBSSC023001804ReqEntity) throws Exception {

        // 金信微金融--对接服务层--ESB代理--智能厅堂系统--机构信息查询--各业务类型预约提前时间查询--应答--实体
        MshopDockEsbBSSC023001804RespEntity mshopDockEsbBSSC023001804RespEntity = new MshopDockEsbBSSC023001804RespEntity();

        // 请求报文校验
        if (mshopDockEsbBSSC023001804ReqEntity == null) {
            logger.info(MessageConst.RETURN_MSG_0000000002);
            mshopDockEsbBSSC023001804RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000002);
            return mshopDockEsbBSSC023001804RespEntity;
        }

        // 配置报文头
        mshopDockEsbBSSC023001804ReqEntity.setMshopDockEsbCommonEntityMap(
                super.getEsbMessageReqHeadInfo(
                        "C0230018", "04", dockEsbConfig.getSysName(), dockEsbConfig.getChannelNumName(), 
                        cacheInterface.getSeq(dockEsbConfig.getSysName() + ":esb"), dockEsbConfig.getSysPadd(), 
                        5, super.getKey0_Z(dockEsbConfig.getSysName(), 30)));

        // 请求报文非空字段校验
        if (!mshopDockEsbBSSC023001804ReqEntity.checkIsEmpty()) {
            logger.info(mshopDockEsbBSSC023001804ReqEntity.getMessage());
            mshopDockEsbBSSC023001804RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000006);
            return mshopDockEsbBSSC023001804RespEntity;
        }

        // 规定最大长度的字段
        if (!mshopDockEsbBSSC023001804ReqEntity.checkOverBit()) {
            logger.info(mshopDockEsbBSSC023001804ReqEntity.getMessage());
            mshopDockEsbBSSC023001804RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000009);
            return mshopDockEsbBSSC023001804RespEntity;
        }

        String reqJson = JsonUtil.mapToJson(mshopDockEsbBSSC023001804ReqEntity.getMshopDockEsbBSSC023001804ReqEntityMap());
        logger.info("金信微金融--对接服务层--ESB代理--智能厅堂系统--机构信息查询--各业务类型预约提前时间查询--请求--实体--请求报文:" + reqJson);
        String respJson = LnrccHttpUtil.sendHttpEsb(dockEsbConfig.getHttpUrl(), reqJson, dockEsbConfig.getHttpEncode(), dockEsbConfig.getHttpMessageFormat(), dockEsbConfig.getHttpTimeOut());
        logger.info("金信微金融--对接服务层--ESB代理--智能厅堂系统--机构信息查询--各业务类型预约提前时间查询--应答--实体--应答报文:" + respJson);
        if (super.isEmpty(respJson)) {
            return mshopDockEsbBSSC023001804RespEntity;
        }

        mshopDockEsbBSSC023001804RespEntity.setMshopDockEsbBSSC023001804RespEntityMap(JsonUtil.jsonToMap(respJson));
        return mshopDockEsbBSSC023001804RespEntity;
    }

}
