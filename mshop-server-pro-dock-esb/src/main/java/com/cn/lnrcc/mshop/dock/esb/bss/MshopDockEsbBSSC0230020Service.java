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
import com.cn.lnrcc.mshop.dock.esb.entity.bss.MshopDockEsbBSSC023002003ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.bss.MshopDockEsbBSSC023002003RespEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.bss.MshopDockEsbBSSC023002004ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.bss.MshopDockEsbBSSC023002004RespEntity;
import com.cn.lnrcc.utils.http.LnrccHttpUtil;
import com.cn.lnrcc.utils.json.JsonUtil;

/**
 * @金信微金融--对接服务层--ESB代理--智能厅堂系统--客户自助排队信息查询--服务类
 * @author 包洪利
 */
@Service(interfaceClass = MshopDockEsbBSSC0230020Interface.class, timeout = 120000)
@Component
public class MshopDockEsbBSSC0230020Service extends MshopDockEsbBSSCommonService implements MshopDockEsbBSSC0230020Interface {

    private final static Logger logger = LoggerFactory.getLogger(MshopDockEsbBSSC0230020Service.class);

    /** 对接服务层--mshop对接服务层ESB代理服务群配置 */
    @Autowired
    private DockEsbConfig dockEsbConfig;

    /** Redis缓存服务 */
    @Reference(timeout = 120000)
    private CacheInterface cacheInterface;

    /**
     * @调用渠道客户实时排队查询
     * @param mshopDockEsbBSSC023002003ReqEntity 金信微金融--对接服务层--ESB代理--智能厅堂系统--客户自助排队信息查询--渠道客户实时排队查询--请求--实体
     * @return MshopDockEsbBSSC023002003RespEntity 金信微金融--对接服务层--ESB代理--智能厅堂系统--客户自助排队信息查询--渠道客户实时排队查询--应答--实体
     * @throws Exception
     */
    public MshopDockEsbBSSC023002003RespEntity call03ToCQMS_Q306(MshopDockEsbBSSC023002003ReqEntity mshopDockEsbBSSC023002003ReqEntity) throws Exception {

        // 金信微金融--对接服务层--ESB代理--智能厅堂系统--客户自助排队信息查询--渠道客户实时排队查询--应答--实体
        MshopDockEsbBSSC023002003RespEntity mshopDockEsbBSSC023002003RespEntity = new MshopDockEsbBSSC023002003RespEntity();

        // 请求报文校验
        if (mshopDockEsbBSSC023002003ReqEntity == null) {
            logger.info(MessageConst.RETURN_MSG_0000000002);
            mshopDockEsbBSSC023002003RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000002);
            return mshopDockEsbBSSC023002003RespEntity;
        }

        // 配置报文头
        mshopDockEsbBSSC023002003ReqEntity.setMshopDockEsbCommonEntityMap(
                super.getEsbMessageReqHeadInfo(
                        "C0230020", "03", dockEsbConfig.getSysName(), dockEsbConfig.getChannelNumName(), 
                        cacheInterface.getSeq(dockEsbConfig.getSysName() + ":esb"), dockEsbConfig.getSysPadd(), 
                        5, super.getKey0_Z(dockEsbConfig.getSysName(), 30)));

        // 请求报文非空字段校验
        if (!mshopDockEsbBSSC023002003ReqEntity.checkIsEmpty()) {
            logger.info(mshopDockEsbBSSC023002003ReqEntity.getMessage());
            mshopDockEsbBSSC023002003RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000006);
            return mshopDockEsbBSSC023002003RespEntity;
        }

        // 规定最大长度的字段
        if (!mshopDockEsbBSSC023002003ReqEntity.checkOverBit()) {
            logger.info(mshopDockEsbBSSC023002003ReqEntity.getMessage());
            mshopDockEsbBSSC023002003RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000009);
            return mshopDockEsbBSSC023002003RespEntity;
        }

        String reqJson = JsonUtil.mapToJson(mshopDockEsbBSSC023002003ReqEntity.getMshopDockEsbBSSC023002003ReqEntityMap());
        logger.info("金信微金融--对接服务层--ESB代理--智能厅堂系统--客户自助排队信息查询--渠道客户实时排队查询--请求--实体--请求报文:" + reqJson);
        String respJson = LnrccHttpUtil.sendHttpEsb(dockEsbConfig.getHttpUrl(), reqJson, dockEsbConfig.getHttpEncode(), dockEsbConfig.getHttpMessageFormat(), dockEsbConfig.getHttpTimeOut());
        logger.info("金信微金融--对接服务层--ESB代理--智能厅堂系统--客户自助排队信息查询--渠道客户实时排队查询--应答--实体--应答报文:" + respJson);
        if (super.isEmpty(respJson)) {
            return mshopDockEsbBSSC023002003RespEntity;
        }

        mshopDockEsbBSSC023002003RespEntity.setMshopDockEsbBSSC023002003RespEntityMap(JsonUtil.jsonToMap(respJson));
        return mshopDockEsbBSSC023002003RespEntity;
    }

    /**
     * @调用渠道客户经理代叫号查询
     * @param mshopDockEsbBSSC023002004ReqEntity 金信微金融--对接服务层--ESB代理--智能厅堂系统--客户自助排队信息查询--渠道客户经理代叫号查询--请求--实体
     * @return MshopDockEsbBSSC023002004RespEntity 金信微金融--对接服务层--ESB代理--智能厅堂系统--客户自助排队信息查询--渠道客户经理代叫号查询--应答--实体
     * @throws Exception
     */
    public MshopDockEsbBSSC023002004RespEntity call04ToCQMS_Q603(MshopDockEsbBSSC023002004ReqEntity mshopDockEsbBSSC023002004ReqEntity) throws Exception {

        // 金信微金融--对接服务层--ESB代理--智能厅堂系统--客户自助排队信息查询--渠道客户经理代叫号查询--应答--实体
        MshopDockEsbBSSC023002004RespEntity mshopDockEsbBSSC023002004RespEntity = new MshopDockEsbBSSC023002004RespEntity();

        // 请求报文校验
        if (mshopDockEsbBSSC023002004ReqEntity == null) {
            logger.info(MessageConst.RETURN_MSG_0000000002);
            mshopDockEsbBSSC023002004RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000002);
            return mshopDockEsbBSSC023002004RespEntity;
        }

        // 配置报文头
        mshopDockEsbBSSC023002004ReqEntity.setMshopDockEsbCommonEntityMap(
                super.getEsbMessageReqHeadInfo(
                        "C0230020", "04", dockEsbConfig.getSysName(), dockEsbConfig.getChannelNumName(), 
                        cacheInterface.getSeq(dockEsbConfig.getSysName() + ":esb"), dockEsbConfig.getSysPadd(), 
                        5, super.getKey0_Z(dockEsbConfig.getSysName(), 30)));

        // 请求报文非空字段校验
        if (!mshopDockEsbBSSC023002004ReqEntity.checkIsEmpty()) {
            logger.info(mshopDockEsbBSSC023002004ReqEntity.getMessage());
            mshopDockEsbBSSC023002004RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000006);
            return mshopDockEsbBSSC023002004RespEntity;
        }

        // 规定最大长度的字段
        if (!mshopDockEsbBSSC023002004ReqEntity.checkOverBit()) {
            logger.info(mshopDockEsbBSSC023002004ReqEntity.getMessage());
            mshopDockEsbBSSC023002004RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000009);
            return mshopDockEsbBSSC023002004RespEntity;
        }

        String reqJson = JsonUtil.mapToJson(mshopDockEsbBSSC023002004ReqEntity.getMshopDockEsbBSSC023002004ReqEntityMap());
        logger.info("金信微金融--对接服务层--ESB代理--智能厅堂系统--客户自助排队信息查询--渠道客户经理代叫号查询--请求--实体--请求报文:" + reqJson);
        String respJson = LnrccHttpUtil.sendHttpEsb(dockEsbConfig.getHttpUrl(), reqJson, dockEsbConfig.getHttpEncode(), dockEsbConfig.getHttpMessageFormat(), dockEsbConfig.getHttpTimeOut());
        logger.info("金信微金融--对接服务层--ESB代理--智能厅堂系统--客户自助排队信息查询--渠道客户经理代叫号查询--应答--实体--应答报文:" + respJson);
        if (super.isEmpty(respJson)) {
            return mshopDockEsbBSSC023002004RespEntity;
        }

        mshopDockEsbBSSC023002004RespEntity.setMshopDockEsbBSSC023002004RespEntityMap(JsonUtil.jsonToMap(respJson));
        return mshopDockEsbBSSC023002004RespEntity;
    }

}
