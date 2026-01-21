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
import com.cn.lnrcc.mshop.dock.esb.entity.bss.MshopDockEsbBSSC022002101ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.bss.MshopDockEsbBSSC022002101RespEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.bss.MshopDockEsbBSSC022002102ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.bss.MshopDockEsbBSSC022002102RespEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.bss.MshopDockEsbBSSC022002104ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.bss.MshopDockEsbBSSC022002104RespEntity;
import com.cn.lnrcc.utils.http.LnrccHttpUtil;
import com.cn.lnrcc.utils.json.JsonUtil;

/**
 * @金信微金融--对接服务层--ESB代理--智能厅堂系统--预约信息维护--服务类
 * @author 包洪利
 */
@Service(interfaceClass = MshopDockEsbBSSC0220021Interface.class, timeout = 120000)
@Component
public class MshopDockEsbBSSC0220021Service extends MshopDockEsbBSSCommonService implements MshopDockEsbBSSC0220021Interface {

    private final static Logger logger = LoggerFactory.getLogger(MshopDockEsbBSSC0220021Service.class);

    /** 对接服务层--mshop对接服务层ESB代理服务群配置 */
    @Autowired
    private DockEsbConfig dockEsbConfig;

    /** Redis缓存服务 */
    @Reference(timeout = 120000)
    private CacheInterface cacheInterface;

    /**
     * @调用预约信息登记
     * @param mshopDockEsbBSSC022002101ReqEntity 金信微金融--对接服务层--ESB代理--智能厅堂系统--预约信息维护--预约信息登记--请求--实体
     * @return MshopDockEsbBSSC022002101RespEntity 金信微金融--对接服务层--ESB代理--智能厅堂系统--预约信息维护--预约信息登记--应答--实体
     * @throws Exception
     */
    public MshopDockEsbBSSC022002101RespEntity call01ToNXYCR004(MshopDockEsbBSSC022002101ReqEntity mshopDockEsbBSSC022002101ReqEntity) throws Exception {

        // 金信微金融--对接服务层--ESB代理--智能厅堂系统--预约信息维护--预约信息登记--应答--实体
        MshopDockEsbBSSC022002101RespEntity mshopDockEsbBSSC022002101RespEntity = new MshopDockEsbBSSC022002101RespEntity();

        // 请求报文校验
        if (mshopDockEsbBSSC022002101ReqEntity == null) {
            logger.info(MessageConst.RETURN_MSG_0000000002);
            mshopDockEsbBSSC022002101RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000002);
            return mshopDockEsbBSSC022002101RespEntity;
        }

        // 配置报文头
        mshopDockEsbBSSC022002101ReqEntity.setMshopDockEsbCommonEntityMap(
                super.getEsbMessageReqHeadInfo(
                        "C0220021", "01", dockEsbConfig.getSysName(), dockEsbConfig.getChannelNumName(), 
                        cacheInterface.getSeq(dockEsbConfig.getSysName() + ":esb"), dockEsbConfig.getSysPadd(), 
                        5, super.getKey0_Z(dockEsbConfig.getSysName(), 30)));

        // 请求报文非空字段校验
        if (!mshopDockEsbBSSC022002101ReqEntity.checkIsEmpty()) {
            logger.info(mshopDockEsbBSSC022002101ReqEntity.getMessage());
            mshopDockEsbBSSC022002101RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000006);
            return mshopDockEsbBSSC022002101RespEntity;
        }

        // 规定最大长度的字段
        if (!mshopDockEsbBSSC022002101ReqEntity.checkOverBit()) {
            logger.info(mshopDockEsbBSSC022002101ReqEntity.getMessage());
            mshopDockEsbBSSC022002101RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000009);
            return mshopDockEsbBSSC022002101RespEntity;
        }

        String reqJson = JsonUtil.mapToJson(mshopDockEsbBSSC022002101ReqEntity.getMshopDockEsbBSSC022002101ReqEntityMap());
        logger.info("金信微金融--对接服务层--ESB代理--智能厅堂系统--预约信息维护--预约信息登记--请求--实体--请求报文:" + reqJson);
        String respJson = LnrccHttpUtil.sendHttpEsb(dockEsbConfig.getHttpUrl(), reqJson, dockEsbConfig.getHttpEncode(), dockEsbConfig.getHttpMessageFormat(), dockEsbConfig.getHttpTimeOut());
        logger.info("金信微金融--对接服务层--ESB代理--智能厅堂系统--预约信息维护--预约信息登记--应答--实体--应答报文:" + respJson);
        if (super.isEmpty(respJson)) {
            return mshopDockEsbBSSC022002101RespEntity;
        }

        mshopDockEsbBSSC022002101RespEntity.setMshopDockEsbBSSC022002101RespEntityMap(JsonUtil.jsonToMap(respJson));
        return mshopDockEsbBSSC022002101RespEntity;
    }

    /**
     * @调用预约信息删除
     * @param mshopDockEsbBSSC022002102ReqEntity 金信微金融--对接服务层--ESB代理--智能厅堂系统--预约信息维护--预约信息删除--请求--实体
     * @return MshopDockEsbBSSC022002102RespEntity 金信微金融--对接服务层--ESB代理--智能厅堂系统--预约信息维护--预约信息删除--应答--实体
     * @throws Exception
     */
    public MshopDockEsbBSSC022002102RespEntity call02ToNXYCR007(MshopDockEsbBSSC022002102ReqEntity mshopDockEsbBSSC022002102ReqEntity) throws Exception {

        // 金信微金融--对接服务层--ESB代理--智能厅堂系统--预约信息维护--预约信息删除--应答--实体
        MshopDockEsbBSSC022002102RespEntity mshopDockEsbBSSC022002102RespEntity = new MshopDockEsbBSSC022002102RespEntity();

        // 请求报文校验
        if (mshopDockEsbBSSC022002102ReqEntity == null) {
            logger.info(MessageConst.RETURN_MSG_0000000002);
            mshopDockEsbBSSC022002102RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000002);
            return mshopDockEsbBSSC022002102RespEntity;
        }

        // 配置报文头
        mshopDockEsbBSSC022002102ReqEntity.setMshopDockEsbCommonEntityMap(
                super.getEsbMessageReqHeadInfo(
                        "C0220021", "02", dockEsbConfig.getSysName(), dockEsbConfig.getChannelNumName(), 
                        cacheInterface.getSeq(dockEsbConfig.getSysName() + ":esb"), dockEsbConfig.getSysPadd(), 
                        5, super.getKey0_Z(dockEsbConfig.getSysName(), 30)));

        // 请求报文非空字段校验
        if (!mshopDockEsbBSSC022002102ReqEntity.checkIsEmpty()) {
            logger.info(mshopDockEsbBSSC022002102ReqEntity.getMessage());
            mshopDockEsbBSSC022002102RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000006);
            return mshopDockEsbBSSC022002102RespEntity;
        }

        // 规定最大长度的字段
        if (!mshopDockEsbBSSC022002102ReqEntity.checkOverBit()) {
            logger.info(mshopDockEsbBSSC022002102ReqEntity.getMessage());
            mshopDockEsbBSSC022002102RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000009);
            return mshopDockEsbBSSC022002102RespEntity;
        }

        String reqJson = JsonUtil.mapToJson(mshopDockEsbBSSC022002102ReqEntity.getMshopDockEsbBSSC022002102ReqEntityMap());
        logger.info("金信微金融--对接服务层--ESB代理--智能厅堂系统--预约信息维护--预约信息删除--请求--实体--请求报文:" + reqJson);
        String respJson = LnrccHttpUtil.sendHttpEsb(dockEsbConfig.getHttpUrl(), reqJson, dockEsbConfig.getHttpEncode(), dockEsbConfig.getHttpMessageFormat(), dockEsbConfig.getHttpTimeOut());
        logger.info("金信微金融--对接服务层--ESB代理--智能厅堂系统--预约信息维护--预约信息删除--应答--实体--应答报文:" + respJson);
        if (super.isEmpty(respJson)) {
            return mshopDockEsbBSSC022002102RespEntity;
        }

        mshopDockEsbBSSC022002102RespEntity.setMshopDockEsbBSSC022002102RespEntityMap(JsonUtil.jsonToMap(respJson));
        return mshopDockEsbBSSC022002102RespEntity;
    }

    /**
     * @调用渠道预约激活
     * @param mshopDockEsbBSSC022002104ReqEntity 金信微金融--对接服务层--ESB代理--智能厅堂系统--预约信息维护--渠道预约激活--请求--实体
     * @return MshopDockEsbBSSC022002104RespEntity 金信微金融--对接服务层--ESB代理--智能厅堂系统--预约信息维护--渠道预约激活--应答--实体
     * @throws Exception
     */
    public MshopDockEsbBSSC022002104RespEntity call04ToCQMS_Q303(MshopDockEsbBSSC022002104ReqEntity mshopDockEsbBSSC022002104ReqEntity) throws Exception {

        // 金信微金融--对接服务层--ESB代理--智能厅堂系统--预约信息维护--渠道预约激活--应答--实体
        MshopDockEsbBSSC022002104RespEntity mshopDockEsbBSSC022002104RespEntity = new MshopDockEsbBSSC022002104RespEntity();

        // 请求报文校验
        if (mshopDockEsbBSSC022002104ReqEntity == null) {
            logger.info(MessageConst.RETURN_MSG_0000000002);
            mshopDockEsbBSSC022002104RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000002);
            return mshopDockEsbBSSC022002104RespEntity;
        }

        // 配置报文头
        mshopDockEsbBSSC022002104ReqEntity.setMshopDockEsbCommonEntityMap(
                super.getEsbMessageReqHeadInfo(
                        "C0220021", "04", dockEsbConfig.getSysName(), dockEsbConfig.getChannelNumName(), 
                        cacheInterface.getSeq(dockEsbConfig.getSysName() + ":esb"), dockEsbConfig.getSysPadd(), 
                        5, super.getKey0_Z(dockEsbConfig.getSysName(), 30)));

        // 请求报文非空字段校验
        if (!mshopDockEsbBSSC022002104ReqEntity.checkIsEmpty()) {
            logger.info(mshopDockEsbBSSC022002104ReqEntity.getMessage());
            mshopDockEsbBSSC022002104RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000006);
            return mshopDockEsbBSSC022002104RespEntity;
        }

        // 规定最大长度的字段
        if (!mshopDockEsbBSSC022002104ReqEntity.checkOverBit()) {
            logger.info(mshopDockEsbBSSC022002104ReqEntity.getMessage());
            mshopDockEsbBSSC022002104RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000009);
            return mshopDockEsbBSSC022002104RespEntity;
        }

        String reqJson = JsonUtil.mapToJson(mshopDockEsbBSSC022002104ReqEntity.getMshopDockEsbBSSC022002104ReqEntityMap());
        logger.info("金信微金融--对接服务层--ESB代理--智能厅堂系统--预约信息维护--渠道预约激活--请求--实体--请求报文:" + reqJson);
        String respJson = LnrccHttpUtil.sendHttpEsb(dockEsbConfig.getHttpUrl(), reqJson, dockEsbConfig.getHttpEncode(), dockEsbConfig.getHttpMessageFormat(), dockEsbConfig.getHttpTimeOut());
        logger.info("金信微金融--对接服务层--ESB代理--智能厅堂系统--预约信息维护--渠道预约激活--应答--实体--应答报文:" + respJson);
        if (super.isEmpty(respJson)) {
            return mshopDockEsbBSSC022002104RespEntity;
        }

        mshopDockEsbBSSC022002104RespEntity.setMshopDockEsbBSSC022002104RespEntityMap(JsonUtil.jsonToMap(respJson));
        return mshopDockEsbBSSC022002104RespEntity;
    }

}
