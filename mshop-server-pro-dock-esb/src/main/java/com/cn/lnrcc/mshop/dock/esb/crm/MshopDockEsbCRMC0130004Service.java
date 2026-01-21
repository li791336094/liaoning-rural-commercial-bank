package com.cn.lnrcc.mshop.dock.esb.crm;

import org.apache.dubbo.config.annotation.Reference;
import org.apache.dubbo.config.annotation.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.cn.lnrcc.mshop.common.MessageConst;
import com.cn.lnrcc.mshop.config.DockEsbConfig;
import com.cn.lnrcc.mshop.dock.esb.entity.crm.MshopDockEsbCRMC013000449ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.crm.MshopDockEsbCRMC013000449RespEntity;
import com.cn.lnrcc.mshop.plug.redis.CacheInterface;
import com.cn.lnrcc.utils.http.LnrccHttpUtil;
import com.cn.lnrcc.utils.json.JsonUtil;

/**
 * @金信微金融--对接层--ESB代理--客户关系管理系统--通用客户信息查询--服务类
 * @author 包洪利
 */
@Service(interfaceClass = MshopDockEsbCRMC0130004Interface.class, timeout = 120000)
@Component
public class MshopDockEsbCRMC0130004Service extends MshopDockEsbCRMCommonService implements MshopDockEsbCRMC0130004Interface {

    private final static Logger logger = LoggerFactory.getLogger(MshopDockEsbCRMC0130004Service.class);

    /** 金信微金融对接层ESB代理服务群配置 */
    @Autowired
    private DockEsbConfig dockEsbConfig;

    /** Redis缓存服务 */
    @Reference(timeout = 120000)
    private CacheInterface cacheInterface;

    /**
     * @调用通过客户号查询CRM系统客户信息
     * @param mshopDockEsbCRMC013000449ReqEntity 金信微金融--对接层--ESB代理--客户关系管理系统--通用客户信息查询--通过客户号查询CRM系统客户信息--请求--实体
     * @return MshopDockEsbCRMC013000449RespEntity 金信微金融--对接层--ESB代理--客户关系管理系统--通用客户信息查询--通过客户号查询CRM系统客户信息--应答--实体
     * @throws Exception
     */
    public MshopDockEsbCRMC013000449RespEntity call49To2001(MshopDockEsbCRMC013000449ReqEntity mshopDockEsbCRMC013000449ReqEntity) throws Exception {

        // 金信微金融--对接层--ESB代理--客户关系管理系统--通用客户信息查询--通过客户号查询CRM系统客户信息--应答--实体
        MshopDockEsbCRMC013000449RespEntity mshopDockEsbCRMC013000449RespEntity = new MshopDockEsbCRMC013000449RespEntity();

        // 请求报文校验
        if (mshopDockEsbCRMC013000449ReqEntity == null) {
            logger.info(MessageConst.RETURN_MSG_0000000002);
            mshopDockEsbCRMC013000449RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000002);
            return mshopDockEsbCRMC013000449RespEntity;
        }

        // 配置报文头
        mshopDockEsbCRMC013000449ReqEntity.setMshopDockEsbCommonEntityMap(
                super.getEsbMessageReqHeadInfo(
                        "C0130004", "49", dockEsbConfig.getSysName(), dockEsbConfig.getChannelNumName(), 
                        cacheInterface.getSeq(dockEsbConfig.getSysName() + ":esb"), dockEsbConfig.getSysPadd(), 
                        5, super.getKey0_Z(dockEsbConfig.getSysName(), 30)));

        // 请求报文非空字段校验
        if (!mshopDockEsbCRMC013000449ReqEntity.checkIsEmpty()) {
            logger.info(mshopDockEsbCRMC013000449ReqEntity.getMessage());
            mshopDockEsbCRMC013000449RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000006);
            return mshopDockEsbCRMC013000449RespEntity;
        }

        // 规定最大长度的字段
        if (!mshopDockEsbCRMC013000449ReqEntity.checkOverBit()) {
            logger.info(mshopDockEsbCRMC013000449ReqEntity.getMessage());
            mshopDockEsbCRMC013000449RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000009);
            return mshopDockEsbCRMC013000449RespEntity;
        }

        String reqJson = JsonUtil.mapToJson(mshopDockEsbCRMC013000449ReqEntity.getMshopDockEsbCRMC013000449ReqEntityMap());
        logger.info("金信微金融--对接层--ESB代理--客户关系管理系统--通用客户信息查询--通过客户号查询CRM系统客户信息--请求--实体--请求报文:" + reqJson);
        String respJson = LnrccHttpUtil.sendHttpEsb(dockEsbConfig.getHttpUrlDirectcCRM(), reqJson, dockEsbConfig.getHttpEncode(), dockEsbConfig.getHttpMessageFormat(), dockEsbConfig.getHttpTimeOut());
        logger.info("金信微金融--对接层--ESB代理--客户关系管理系统--通用客户信息查询--通过客户号查询CRM系统客户信息--应答--实体--应答报文:" + respJson);
        if (super.isEmpty(respJson)) {
            return mshopDockEsbCRMC013000449RespEntity;
        }

        mshopDockEsbCRMC013000449RespEntity.setMshopDockEsbCRMC013000449RespEntityMap(JsonUtil.jsonToMap(respJson));
        return mshopDockEsbCRMC013000449RespEntity;
    }

}
