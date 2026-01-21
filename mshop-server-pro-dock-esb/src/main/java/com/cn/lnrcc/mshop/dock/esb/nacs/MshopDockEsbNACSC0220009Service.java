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
import com.cn.lnrcc.mshop.dock.esb.entity.nacs.MshopDockEsbNACSC022000912ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.nacs.MshopDockEsbNACSC022000912RespEntity;
import com.cn.lnrcc.utils.http.LnrccHttpUtil;
import com.cn.lnrcc.utils.json.JsonUtil;

/**
 * @金信微金融--对接服务层--ESB代理--农信银网联系统--客户签约管理--服务类
 * @author 包洪利
 */
@Service(interfaceClass = MshopDockEsbNACSC0220009Interface.class, timeout = 120000)
@Component
public class MshopDockEsbNACSC0220009Service extends MshopDockEsbNACSCommonService implements MshopDockEsbNACSC0220009Interface {

    private final static Logger logger = LoggerFactory.getLogger(MshopDockEsbNACSC0220009Service.class);

    /** 对接服务层--mshop对接服务层ESB代理服务群配置 */
    @Autowired
    private DockEsbConfig dockEsbConfig;

    /** Redis缓存服务 */
    @Reference(timeout = 120000)
    private CacheInterface cacheInterface;

    /**
     * @调用开户方签约
     * @param mshopDockEsbNACSC022000912ReqEntity 金信微金融--对接服务层--ESB代理--农信银网联系统--客户签约管理--开户方签约--请求--实体
     * @return MshopDockEsbNACSC022000912RespEntity 金信微金融--对接服务层--ESB代理--农信银网联系统--客户签约管理--开户方签约--应答--实体
     * @throws Exception
     */
    public MshopDockEsbNACSC022000912RespEntity call12To1200596022(MshopDockEsbNACSC022000912ReqEntity mshopDockEsbNACSC022000912ReqEntity) throws Exception {

        // 金信微金融--对接服务层--ESB代理--农信银网联系统--客户签约管理--开户方签约--应答--实体
        MshopDockEsbNACSC022000912RespEntity mshopDockEsbNACSC022000912RespEntity = new MshopDockEsbNACSC022000912RespEntity();

        // 请求报文校验
        if (mshopDockEsbNACSC022000912ReqEntity == null) {
            logger.info(MessageConst.RETURN_MSG_0000000002);
            mshopDockEsbNACSC022000912RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000002);
            return mshopDockEsbNACSC022000912RespEntity;
        }

        // 配置报文头
        mshopDockEsbNACSC022000912ReqEntity.setMshopDockEsbCommonEntityMap(
                super.getEsbMessageReqHeadInfo(
                        "C0220009", "12", dockEsbConfig.getSysName(), dockEsbConfig.getChannelNumName(), 
                        cacheInterface.getSeq(dockEsbConfig.getSysName() + ":esb"), dockEsbConfig.getSysPadd(), 
                        5, super.getKey0_Z(dockEsbConfig.getSysName(), 30)));

        // 配置柜员标识
        if (super.isEmpty(mshopDockEsbNACSC022000912ReqEntity.getTeller())) {
            mshopDockEsbNACSC022000912ReqEntity.setTeller(dockEsbConfig.getTransTeller());
        }

        // 配置分支行标识
        if (super.isEmpty(mshopDockEsbNACSC022000912ReqEntity.getBrc())) {
            mshopDockEsbNACSC022000912ReqEntity.setBrc(dockEsbConfig.getTransOrg());
        }

        // 请求报文非空字段校验
        if (!mshopDockEsbNACSC022000912ReqEntity.checkIsEmpty()) {
            logger.info(mshopDockEsbNACSC022000912ReqEntity.getMessage());
            mshopDockEsbNACSC022000912RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000006);
            return mshopDockEsbNACSC022000912RespEntity;
        }

        // 规定最大长度的字段
        if (!mshopDockEsbNACSC022000912ReqEntity.checkOverBit()) {
            logger.info(mshopDockEsbNACSC022000912ReqEntity.getMessage());
            mshopDockEsbNACSC022000912RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000009);
            return mshopDockEsbNACSC022000912RespEntity;
        }

        String reqJson = JsonUtil.mapToJson(mshopDockEsbNACSC022000912ReqEntity.getMshopDockEsbNACSC022000912ReqEntityMap());
        logger.info("金信微金融--对接服务层--ESB代理--农信银网联系统--客户签约管理--开户方签约--请求--实体--请求报文:" + reqJson);
        String respJson = LnrccHttpUtil.sendHttpEsb(dockEsbConfig.getHttpUrl(), reqJson, dockEsbConfig.getHttpEncode(), dockEsbConfig.getHttpMessageFormat(), dockEsbConfig.getHttpTimeOut());
        logger.info("金信微金融--对接服务层--ESB代理--农信银网联系统--客户签约管理--开户方签约--应答--实体--应答报文:" + respJson);
        if (super.isEmpty(respJson)) {
            return mshopDockEsbNACSC022000912RespEntity;
        }

        mshopDockEsbNACSC022000912RespEntity.setMshopDockEsbNACSC022000912RespEntityMap(JsonUtil.jsonToMap(respJson));
        return mshopDockEsbNACSC022000912RespEntity;
    }

}
