package com.cn.lnrcc.mshop.dock.esb.ostp;

import org.apache.dubbo.config.annotation.Reference;
import org.apache.dubbo.config.annotation.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.cn.lnrcc.mshop.common.MessageConst;
import com.cn.lnrcc.mshop.config.DockEsbConfig;
import com.cn.lnrcc.mshop.dock.esb.entity.ostp.MshopDockEsbOSTPM012001002ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.ostp.MshopDockEsbOSTPM012001002RespEntity;
import com.cn.lnrcc.mshop.plug.redis.CacheInterface;
import com.cn.lnrcc.utils.http.LnrccHttpUtil;
import com.cn.lnrcc.utils.json.JsonUtil;

/**
 * @金信微金融--对接服务层--ESB代理--自训练平台--自训练平台业务处理--服务类
 * @author 包洪利
 */
@Service(interfaceClass = MshopDockEsbOSTPM0120010Interface.class, timeout = 120000)
@Component
public class MshopDockEsbOSTPM0120010Service extends MshopDockEsbOSTPCommonService implements MshopDockEsbOSTPM0120010Interface {

    private final static Logger logger = LoggerFactory.getLogger(MshopDockEsbOSTPM0120010Service.class);

    /** 对接服务层--mshop对接服务层ESB代理服务群配置 */
    @Autowired
    private DockEsbConfig dockEsbConfig;

    /** 金信微金融插件层Redis缓存服务群--Redis缓存服务接口 */
    @Reference(timeout = 120000)
    private CacheInterface cacheInterface;

    /**
     * @调用通用OCR识别
     * @param mshopDockEsbOSTPM012001002ReqEntity 金信微金融--对接服务层--ESB代理--自训练平台--自训练平台业务处理--通用OCR识别--请求--实体
     * @return MshopDockEsbOSTPM012001002RespEntity 金信微金融--对接服务层--ESB代理--自训练平台--自训练平台业务处理--通用OCR识别--应答--实体
     * @throws Exception
     */
    public MshopDockEsbOSTPM012001002RespEntity call02ToOcr03(MshopDockEsbOSTPM012001002ReqEntity mshopDockEsbOSTPM012001002ReqEntity) throws Exception {

        // 金信微金融--对接服务层--ESB代理--自训练平台--自训练平台业务处理--通用OCR识别--应答--实体
        MshopDockEsbOSTPM012001002RespEntity mshopDockEsbOSTPM012001002RespEntity = new MshopDockEsbOSTPM012001002RespEntity();

        // 请求报文校验
        if (mshopDockEsbOSTPM012001002ReqEntity == null) {
            logger.info(MessageConst.RETURN_MSG_0000000002);
            mshopDockEsbOSTPM012001002RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000002);
            return mshopDockEsbOSTPM012001002RespEntity;
        }

        // 配置报文头
        mshopDockEsbOSTPM012001002ReqEntity.setMshopDockEsbCommonEntityMap(
                super.getEsbMessageReqHeadInfo(
                        "M0120010", "02", dockEsbConfig.getSysName(), dockEsbConfig.getChannelNumName(), 
                        cacheInterface.getSeq(dockEsbConfig.getSysName() + ":esb"), dockEsbConfig.getSysPadd(), 
                        5, super.getKey0_Z(dockEsbConfig.getSysName(), 30)));

        // 请求报文非空字段校验
        if (!mshopDockEsbOSTPM012001002ReqEntity.checkIsEmpty()) {
            logger.info(mshopDockEsbOSTPM012001002ReqEntity.getMessage());
            mshopDockEsbOSTPM012001002RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000006);
            return mshopDockEsbOSTPM012001002RespEntity;
        }

        // 规定最大长度的字段
        if (!mshopDockEsbOSTPM012001002ReqEntity.checkOverBit()) {
            logger.info(mshopDockEsbOSTPM012001002ReqEntity.getMessage());
            mshopDockEsbOSTPM012001002RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000009);
            return mshopDockEsbOSTPM012001002RespEntity;
        }

        String reqJson = JsonUtil.mapToJson(mshopDockEsbOSTPM012001002ReqEntity.getMshopDockEsbOSTPM012001002ReqEntityMap());
        logger.info("金信微金融--对接服务层--ESB代理--自训练平台--自训练平台业务处理--通用OCR识别--请求--实体--请求报文:" + reqJson);
        String respJson = LnrccHttpUtil.sendHttpEsb(dockEsbConfig.getHttpUrl(), reqJson, dockEsbConfig.getHttpEncode(), dockEsbConfig.getHttpMessageFormat(), dockEsbConfig.getHttpTimeOut());
        logger.info("金信微金融--对接服务层--ESB代理--自训练平台--自训练平台业务处理--通用OCR识别--应答--实体--应答报文:" + respJson);
        if (super.isEmpty(respJson)) {
            return mshopDockEsbOSTPM012001002RespEntity;
        }

        mshopDockEsbOSTPM012001002RespEntity.setMshopDockEsbOSTPM012001002RespEntityMap(JsonUtil.jsonToMap(respJson));
        return mshopDockEsbOSTPM012001002RespEntity;
    }

}
