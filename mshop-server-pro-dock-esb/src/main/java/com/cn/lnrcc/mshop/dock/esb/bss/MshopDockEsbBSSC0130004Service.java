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
import com.cn.lnrcc.mshop.dock.esb.entity.bss.MshopDockEsbBSSC013000438ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.bss.MshopDockEsbBSSC013000438RespEntity;
import com.cn.lnrcc.utils.http.LnrccHttpUtil;
import com.cn.lnrcc.utils.json.JsonUtil;

/**
 * @金信微金融--对接服务层--ESB代理--智能厅堂系统--通用客户信息查询--服务类
 * @author 包洪利
 */
@Service(interfaceClass = MshopDockEsbBSSC0130004Interface.class, timeout = 120000)
@Component
public class MshopDockEsbBSSC0130004Service extends MshopDockEsbBSSCommonService implements MshopDockEsbBSSC0130004Interface {

    private final static Logger logger = LoggerFactory.getLogger(MshopDockEsbBSSC0130004Service.class);

    /** 对接服务层--mshop对接服务层ESB代理服务群配置 */
    @Autowired
    private DockEsbConfig dockEsbConfig;

    /** Redis缓存服务 */
    @Reference(timeout = 120000)
    private CacheInterface cacheInterface;

    /**
     * @调用智能厅堂系统客户详细信息查询
     * @param mshopDockEsbBSSC013000438ReqEntity 金信微金融--对接服务层--ESB代理--智能厅堂系统--通用客户信息查询--智能厅堂系统客户详细信息查询--请求--实体
     * @return MshopDockEsbBSSC013000438RespEntity 金信微金融--对接服务层--ESB代理--智能厅堂系统--通用客户信息查询--智能厅堂系统客户详细信息查询--应答--实体
     * @throws Exception
     */
    public MshopDockEsbBSSC013000438RespEntity call38ToXCX_Q101(MshopDockEsbBSSC013000438ReqEntity mshopDockEsbBSSC013000438ReqEntity) throws Exception {

        // 金信微金融--对接服务层--ESB代理--智能厅堂系统--通用客户信息查询--智能厅堂系统客户详细信息查询--应答--实体
        MshopDockEsbBSSC013000438RespEntity mshopDockEsbBSSC013000438RespEntity = new MshopDockEsbBSSC013000438RespEntity();

        // 请求报文校验
        if (mshopDockEsbBSSC013000438ReqEntity == null) {
            logger.info(MessageConst.RETURN_MSG_0000000002);
            mshopDockEsbBSSC013000438RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000002);
            return mshopDockEsbBSSC013000438RespEntity;
        }

        // 配置报文头
        mshopDockEsbBSSC013000438ReqEntity.setMshopDockEsbCommonEntityMap(
                super.getEsbMessageReqHeadInfo(
                        "C0130004", "38", dockEsbConfig.getSysName(), dockEsbConfig.getChannelNumName(), 
                        cacheInterface.getSeq(dockEsbConfig.getSysName() + ":esb"), dockEsbConfig.getSysPadd(), 
                        5, super.getKey0_Z(dockEsbConfig.getSysName(), 30)));

        // 请求报文非空字段校验
        if (!mshopDockEsbBSSC013000438ReqEntity.checkIsEmpty()) {
            logger.info(mshopDockEsbBSSC013000438ReqEntity.getMessage());
            mshopDockEsbBSSC013000438RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000006);
            return mshopDockEsbBSSC013000438RespEntity;
        }

        // 规定最大长度的字段
        if (!mshopDockEsbBSSC013000438ReqEntity.checkOverBit()) {
            logger.info(mshopDockEsbBSSC013000438ReqEntity.getMessage());
            mshopDockEsbBSSC013000438RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000009);
            return mshopDockEsbBSSC013000438RespEntity;
        }

        String reqJson = JsonUtil.mapToJson(mshopDockEsbBSSC013000438ReqEntity.getMshopDockEsbBSSC013000438ReqEntityMap());
        logger.info("金信微金融--对接服务层--ESB代理--智能厅堂系统--通用客户信息查询--智能厅堂系统客户详细信息查询--请求--实体--请求报文:" + reqJson);
        String respJson = LnrccHttpUtil.sendHttpEsb(dockEsbConfig.getHttpUrl(), reqJson, dockEsbConfig.getHttpEncode(), dockEsbConfig.getHttpMessageFormat(), dockEsbConfig.getHttpTimeOut());
        logger.info("金信微金融--对接服务层--ESB代理--智能厅堂系统--通用客户信息查询--智能厅堂系统客户详细信息查询--应答--实体--应答报文:" + respJson);
        if (super.isEmpty(respJson)) {
            return mshopDockEsbBSSC013000438RespEntity;
        }

        mshopDockEsbBSSC013000438RespEntity.setMshopDockEsbBSSC013000438RespEntityMap(JsonUtil.jsonToMap(respJson));
        return mshopDockEsbBSSC013000438RespEntity;
    }

}
