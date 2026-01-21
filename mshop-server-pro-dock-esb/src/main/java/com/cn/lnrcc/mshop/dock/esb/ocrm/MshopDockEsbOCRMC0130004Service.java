package com.cn.lnrcc.mshop.dock.esb.ocrm;

import org.apache.dubbo.config.annotation.Reference;
import org.apache.dubbo.config.annotation.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.cn.lnrcc.mshop.common.MessageConst;
import com.cn.lnrcc.mshop.config.DockEsbConfig;
import com.cn.lnrcc.mshop.dock.esb.entity.ocrm.MshopDockEsbOCRMC013000450ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.ocrm.MshopDockEsbOCRMC013000450RespEntity;
import com.cn.lnrcc.mshop.plug.redis.CacheInterface;
import com.cn.lnrcc.utils.http.LnrccHttpUtil;
import com.cn.lnrcc.utils.json.JsonUtil;

/**
 * @金信微金融--对接层--ESB代理--客户关系管理系统（旧）--通用客户信息查询--服务类
 * @author 包洪利
 */
@Service(interfaceClass = MshopDockEsbOCRMC0130004Interface.class, timeout = 120000)
@Component
public class MshopDockEsbOCRMC0130004Service extends MshopDockEsbOCRMCommonService implements MshopDockEsbOCRMC0130004Interface {

    private final static Logger logger = LoggerFactory.getLogger(MshopDockEsbOCRMC0130004Service.class);

    /** 金信微金融对接层ESB代理服务群配置 */
    @Autowired
    private DockEsbConfig dockEsbConfig;

    /** Redis缓存服务 */
    @Reference(timeout = 120000)
    private CacheInterface cacheInterface;

    /**
     * @调用通过客户号查询OCRM系统客户信息
     * @param mshopDockEsbOCRMC013000450ReqEntity 金信微金融--对接层--ESB代理--客户关系管理系统（旧）--通用客户信息查询--通过客户号查询OCRM系统客户信息--请求--实体
     * @return MshopDockEsbOCRMC013000450RespEntity 金信微金融--对接层--ESB代理--客户关系管理系统（旧）--通用客户信息查询--通过客户号查询OCRM系统客户信息--应答--实体
     * @throws Exception
     */
    public MshopDockEsbOCRMC013000450RespEntity call50To2001(MshopDockEsbOCRMC013000450ReqEntity mshopDockEsbOCRMC013000450ReqEntity) throws Exception {

        // 金信微金融--对接层--ESB代理--客户关系管理系统（旧）--通用客户信息查询--通过客户号查询OCRM系统客户信息--应答--实体
        MshopDockEsbOCRMC013000450RespEntity mshopDockEsbOCRMC013000450RespEntity = new MshopDockEsbOCRMC013000450RespEntity();

        // 请求报文校验
        if (mshopDockEsbOCRMC013000450ReqEntity == null) {
            logger.info(MessageConst.RETURN_MSG_0000000002);
            mshopDockEsbOCRMC013000450RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000002);
            return mshopDockEsbOCRMC013000450RespEntity;
        }

        // 配置报文头
        mshopDockEsbOCRMC013000450ReqEntity.setMshopDockEsbCommonEntityMap(
                super.getEsbMessageReqHeadInfo(
                        "C0130004", "50", dockEsbConfig.getSysName(), dockEsbConfig.getChannelNumName(), 
                        cacheInterface.getSeq(dockEsbConfig.getSysName() + ":esb"), dockEsbConfig.getSysPadd(), 
                        5, super.getKey0_Z(dockEsbConfig.getSysName(), 30)));

        // 请求报文非空字段校验
        if (!mshopDockEsbOCRMC013000450ReqEntity.checkIsEmpty()) {
            logger.info(mshopDockEsbOCRMC013000450ReqEntity.getMessage());
            mshopDockEsbOCRMC013000450RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000006);
            return mshopDockEsbOCRMC013000450RespEntity;
        }

        // 规定最大长度的字段
        if (!mshopDockEsbOCRMC013000450ReqEntity.checkOverBit()) {
            logger.info(mshopDockEsbOCRMC013000450ReqEntity.getMessage());
            mshopDockEsbOCRMC013000450RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000009);
            return mshopDockEsbOCRMC013000450RespEntity;
        }

        String reqJson = JsonUtil.mapToJson(mshopDockEsbOCRMC013000450ReqEntity.getMshopDockEsbOCRMC013000450ReqEntityMap());
        logger.info("金信微金融--对接层--ESB代理--客户关系管理系统（旧）--通用客户信息查询--通过客户号查询OCRM系统客户信息--请求--实体--请求报文:" + reqJson);
        String respJson = LnrccHttpUtil.sendHttpEsb(dockEsbConfig.getHttpUrlDirectcOCRM(), reqJson, dockEsbConfig.getHttpEncode(), dockEsbConfig.getHttpMessageFormat(), dockEsbConfig.getHttpTimeOut());
        logger.info("金信微金融--对接层--ESB代理--客户关系管理系统（旧）--通用客户信息查询--通过客户号查询OCRM系统客户信息--应答--实体--应答报文:" + respJson);
        if (super.isEmpty(respJson)) {
            return mshopDockEsbOCRMC013000450RespEntity;
        }

        mshopDockEsbOCRMC013000450RespEntity.setMshopDockEsbOCRMC013000450RespEntityMap(JsonUtil.jsonToMap(respJson));
        return mshopDockEsbOCRMC013000450RespEntity;
    }

}
