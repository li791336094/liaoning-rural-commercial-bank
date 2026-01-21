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
import com.cn.lnrcc.mshop.dock.esb.entity.bss.MshopDockEsbBSSC023001901ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.bss.MshopDockEsbBSSC023001901RespEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.bss.MshopDockEsbBSSC023001902ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.bss.MshopDockEsbBSSC023001902RespEntity;
import com.cn.lnrcc.utils.http.LnrccHttpUtil;
import com.cn.lnrcc.utils.json.JsonUtil;

/**
 * @金信微金融--对接服务层--ESB代理--智能厅堂系统--预约信息查询--服务类
 * @author 包洪利
 */
@Service(interfaceClass = MshopDockEsbBSSC0230019Interface.class, timeout = 120000)
@Component
public class MshopDockEsbBSSC0230019Service extends MshopDockEsbBSSCommonService implements MshopDockEsbBSSC0230019Interface {

    private final static Logger logger = LoggerFactory.getLogger(MshopDockEsbBSSC0230019Service.class);

    /** 对接服务层--mshop对接服务层ESB代理服务群配置 */
    @Autowired
    private DockEsbConfig dockEsbConfig;

    /** Redis缓存服务 */
    @Reference(timeout = 120000)
    private CacheInterface cacheInterface;

    /**
     * @调用预约时间查询
     * @param mshopDockEsbBSSC023001901ReqEntity 金信微金融--对接服务层--ESB代理--智能厅堂系统--预约信息查询--预约时间查询--请求--实体
     * @return MshopDockEsbBSSC023001901RespEntity 金信微金融--对接服务层--ESB代理--智能厅堂系统--预约信息查询--预约时间查询--应答--实体
     * @throws Exception
     */
    public MshopDockEsbBSSC023001901RespEntity call01ToNXYCR003(MshopDockEsbBSSC023001901ReqEntity mshopDockEsbBSSC023001901ReqEntity) throws Exception {

        // 金信微金融--对接服务层--ESB代理--智能厅堂系统--预约信息查询--预约时间查询--应答--实体
        MshopDockEsbBSSC023001901RespEntity mshopDockEsbBSSC023001901RespEntity = new MshopDockEsbBSSC023001901RespEntity();

        // 请求报文校验
        if (mshopDockEsbBSSC023001901ReqEntity == null) {
            logger.info(MessageConst.RETURN_MSG_0000000002);
            mshopDockEsbBSSC023001901RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000002);
            return mshopDockEsbBSSC023001901RespEntity;
        }

        // 配置报文头
        mshopDockEsbBSSC023001901ReqEntity.setMshopDockEsbCommonEntityMap(
                super.getEsbMessageReqHeadInfo(
                        "C0230019", "01", dockEsbConfig.getSysName(), dockEsbConfig.getChannelNumName(), 
                        cacheInterface.getSeq(dockEsbConfig.getSysName() + ":esb"), dockEsbConfig.getSysPadd(), 
                        5, super.getKey0_Z(dockEsbConfig.getSysName(), 30)));

        // 请求报文非空字段校验
        if (!mshopDockEsbBSSC023001901ReqEntity.checkIsEmpty()) {
            logger.info(mshopDockEsbBSSC023001901ReqEntity.getMessage());
            mshopDockEsbBSSC023001901RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000006);
            return mshopDockEsbBSSC023001901RespEntity;
        }

        // 规定最大长度的字段
        if (!mshopDockEsbBSSC023001901ReqEntity.checkOverBit()) {
            logger.info(mshopDockEsbBSSC023001901ReqEntity.getMessage());
            mshopDockEsbBSSC023001901RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000009);
            return mshopDockEsbBSSC023001901RespEntity;
        }

        String reqJson = JsonUtil.mapToJson(mshopDockEsbBSSC023001901ReqEntity.getMshopDockEsbBSSC023001901ReqEntityMap());
        logger.info("金信微金融--对接服务层--ESB代理--智能厅堂系统--预约信息查询--预约时间查询--请求--实体--请求报文:" + reqJson);
        String respJson = LnrccHttpUtil.sendHttpEsb(dockEsbConfig.getHttpUrl(), reqJson, dockEsbConfig.getHttpEncode(), dockEsbConfig.getHttpMessageFormat(), dockEsbConfig.getHttpTimeOut());
        logger.info("金信微金融--对接服务层--ESB代理--智能厅堂系统--预约信息查询--预约时间查询--应答--实体--应答报文:" + respJson);
        if (super.isEmpty(respJson)) {
            return mshopDockEsbBSSC023001901RespEntity;
        }

        mshopDockEsbBSSC023001901RespEntity.setMshopDockEsbBSSC023001901RespEntityMap(JsonUtil.jsonToMap(respJson));
        return mshopDockEsbBSSC023001901RespEntity;
    }

    /**
     * @调用预约信息查询
     * @param mshopDockEsbBSSC023001902ReqEntity 金信微金融--对接服务层--ESB代理--智能厅堂系统--预约信息查询--预约信息查询--请求--实体
     * @return MshopDockEsbBSSC023001902RespEntity 金信微金融--对接服务层--ESB代理--智能厅堂系统--预约信息查询--预约信息查询--应答--实体
     * @throws Exception
     */
    public MshopDockEsbBSSC023001902RespEntity call02ToNXYCR006(MshopDockEsbBSSC023001902ReqEntity mshopDockEsbBSSC023001902ReqEntity) throws Exception {

        // 金信微金融--对接服务层--ESB代理--智能厅堂系统--预约信息查询--预约信息查询--应答--实体
        MshopDockEsbBSSC023001902RespEntity mshopDockEsbBSSC023001902RespEntity = new MshopDockEsbBSSC023001902RespEntity();

        // 请求报文校验
        if (mshopDockEsbBSSC023001902ReqEntity == null) {
            logger.info(MessageConst.RETURN_MSG_0000000002);
            mshopDockEsbBSSC023001902RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000002);
            return mshopDockEsbBSSC023001902RespEntity;
        }

        // 配置报文头
        mshopDockEsbBSSC023001902ReqEntity.setMshopDockEsbCommonEntityMap(
                super.getEsbMessageReqHeadInfo(
                        "C0230019", "02", dockEsbConfig.getSysName(), dockEsbConfig.getChannelNumName(), 
                        cacheInterface.getSeq(dockEsbConfig.getSysName() + ":esb"), dockEsbConfig.getSysPadd(), 
                        5, super.getKey0_Z(dockEsbConfig.getSysName(), 30)));

        // 请求报文非空字段校验
        if (!mshopDockEsbBSSC023001902ReqEntity.checkIsEmpty()) {
            logger.info(mshopDockEsbBSSC023001902ReqEntity.getMessage());
            mshopDockEsbBSSC023001902RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000006);
            return mshopDockEsbBSSC023001902RespEntity;
        }

        // 规定最大长度的字段
        if (!mshopDockEsbBSSC023001902ReqEntity.checkOverBit()) {
            logger.info(mshopDockEsbBSSC023001902ReqEntity.getMessage());
            mshopDockEsbBSSC023001902RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000009);
            return mshopDockEsbBSSC023001902RespEntity;
        }

        String reqJson = JsonUtil.mapToJson(mshopDockEsbBSSC023001902ReqEntity.getMshopDockEsbBSSC023001902ReqEntityMap());
        logger.info("金信微金融--对接服务层--ESB代理--智能厅堂系统--预约信息查询--预约信息查询--请求--实体--请求报文:" + reqJson);
        String respJson = LnrccHttpUtil.sendHttpEsb(dockEsbConfig.getHttpUrl(), reqJson, dockEsbConfig.getHttpEncode(), dockEsbConfig.getHttpMessageFormat(), dockEsbConfig.getHttpTimeOut());
        logger.info("金信微金融--对接服务层--ESB代理--智能厅堂系统--预约信息查询--预约信息查询--应答--实体--应答报文:" + respJson);
        if (super.isEmpty(respJson)) {
            return mshopDockEsbBSSC023001902RespEntity;
        }

        mshopDockEsbBSSC023001902RespEntity.setMshopDockEsbBSSC023001902RespEntityMap(JsonUtil.jsonToMap(respJson));
        return mshopDockEsbBSSC023001902RespEntity;
    }

}
