package com.cn.lnrcc.mshop.dock.esb.nacs;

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
import com.cn.lnrcc.mshop.dock.esb.entity.nacs.MshopDockEsbNACSP033000912ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.nacs.MshopDockEsbNACSP033000912RespEntity;
import com.cn.lnrcc.utils.http.LnrccHttpUtil;
import com.cn.lnrcc.utils.json.JsonUtil;

/**
 * @金信微金融--对接服务层--ESB代理--农信银网联系统--网联综合信息查询--服务类
 * @author 包洪利
 */
@Service(interfaceClass = MshopDockEsbNACSP0330009Interface.class, timeout = 120000)
@Component
public class MshopDockEsbNACSP0330009Service extends MshopDockEsbNACSCommonService implements MshopDockEsbNACSP0330009Interface {

    private final static Logger logger = LoggerFactory.getLogger(MshopDockEsbNACSP0330009Service.class);

    /** 对接服务层--mshop对接服务层ESB代理服务群配置 */
    @Autowired
    private DockEsbConfig dockEsbConfig;

    /** Redis缓存服务 */
    @Reference(timeout = 120000)
    private CacheInterface cacheInterface;

    /**
     * @调用客户可签约账号列表查询
     * @param mshopDockEsbNACSP033000912ReqEntity 金信微金融--对接服务层--ESB代理--农信银网联系统--网联综合信息查询--客户可签约账号列表查询--请求--实体
     * @return MshopDockEsbNACSP033000912RespEntity 金信微金融--对接服务层--ESB代理--农信银网联系统--网联综合信息查询--客户可签约账号列表查询--应答--实体
     * @throws Exception
     */
    public MshopDockEsbNACSP033000912RespEntity call12To1400596087(MshopDockEsbNACSP033000912ReqEntity mshopDockEsbNACSP033000912ReqEntity) throws Exception {

        // 金信微金融--对接服务层--ESB代理--农信银网联系统--网联综合信息查询--客户可签约账号列表查询--应答--实体
        MshopDockEsbNACSP033000912RespEntity mshopDockEsbNACSP033000912RespEntity = new MshopDockEsbNACSP033000912RespEntity();

        // 请求报文校验
        if (mshopDockEsbNACSP033000912ReqEntity == null) {
            logger.info(MessageConst.RETURN_MSG_0000000002);
            mshopDockEsbNACSP033000912RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000002);
            return mshopDockEsbNACSP033000912RespEntity;
        }

        // 配置报文头
        mshopDockEsbNACSP033000912ReqEntity.setMshopDockEsbCommonEntityMap(
                super.getEsbMessageReqHeadInfo(
                        "P0330009", "12", dockEsbConfig.getSysName(), dockEsbConfig.getChannelNumName(), 
                        cacheInterface.getSeq(dockEsbConfig.getSysName() + ":esb"), dockEsbConfig.getSysPadd(), 
                        5, super.getKey0_Z(dockEsbConfig.getSysName(), 30)));

        // 配置柜员标识
        if (super.isEmpty(mshopDockEsbNACSP033000912ReqEntity.getTeller())) {
            mshopDockEsbNACSP033000912ReqEntity.setTeller(dockEsbConfig.getTransTeller());
        }

        // 配置分支行标识
        if (super.isEmpty(mshopDockEsbNACSP033000912ReqEntity.getBrc())) {
            mshopDockEsbNACSP033000912ReqEntity.setBrc(dockEsbConfig.getTransOrg());
        }

        // 请求报文非空字段校验
        if (!mshopDockEsbNACSP033000912ReqEntity.checkIsEmpty()) {
            logger.info(mshopDockEsbNACSP033000912ReqEntity.getMessage());
            mshopDockEsbNACSP033000912RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000006);
            return mshopDockEsbNACSP033000912RespEntity;
        }

        // 规定最大长度的字段
        if (!mshopDockEsbNACSP033000912ReqEntity.checkOverBit()) {
            logger.info(mshopDockEsbNACSP033000912ReqEntity.getMessage());
            mshopDockEsbNACSP033000912RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000009);
            return mshopDockEsbNACSP033000912RespEntity;
        }

        String reqJson = JsonUtil.mapToJson(mshopDockEsbNACSP033000912ReqEntity.getMshopDockEsbNACSP033000912ReqEntityMap());
        logger.info("金信微金融--对接服务层--ESB代理--农信银网联系统--网联综合信息查询--客户可签约账号列表查询--请求--实体--请求报文:" + reqJson);
        String respJson = LnrccHttpUtil.sendHttpEsb(dockEsbConfig.getHttpUrl(), reqJson, dockEsbConfig.getHttpEncode(), dockEsbConfig.getHttpMessageFormat(), dockEsbConfig.getHttpTimeOut());
        logger.info("金信微金融--对接服务层--ESB代理--农信银网联系统--网联综合信息查询--客户可签约账号列表查询--应答--实体--应答报文:" + respJson);
        if (super.isEmpty(respJson)) {
            return mshopDockEsbNACSP033000912RespEntity;
        }

        mshopDockEsbNACSP033000912RespEntity.setMshopDockEsbNACSP033000912RespEntityMap(JsonUtil.jsonToMap(respJson));
        return mshopDockEsbNACSP033000912RespEntity;
    }

}
