package com.cn.lnrcc.mshop.dock.esb.cbs;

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
import com.cn.lnrcc.mshop.dock.esb.entity.cbs.MshopDockEsbCBSC013000120ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.cbs.MshopDockEsbCBSC013000120RespEntity;
import com.cn.lnrcc.utils.http.LnrccHttpUtil;
import com.cn.lnrcc.utils.json.JsonUtil;

/**
 * @金信微金融--对接服务层--ESB代理--核心业务系统--对私客户信息查询--服务类
 * @author 包洪利
 */
@Service(interfaceClass = MshopDockEsbCBSC0130001Interface.class, timeout = 120000)
@Component
public class MshopDockEsbCBSC0130001Service extends MshopDockEsbCBSCommonService implements MshopDockEsbCBSC0130001Interface {

    private final static Logger logger = LoggerFactory.getLogger(MshopDockEsbCBSC0130001Service.class);

    /** 对接服务层--mshop对接服务层ESB代理服务群配置 */
    @Autowired
    private DockEsbConfig dockEsbConfig;

    /** Redis缓存服务 */
    @Reference(timeout = 120000)
    private CacheInterface cacheInterface;

    /**
     * @调用客户余额查询
     * @param mshopDockEsbCBSC013000120ReqEntity 金信微金融--对接服务层--ESB代理--核心业务系统--对私客户信息查询--客户余额查询--请求--实体
     * @return MshopDockEsbCBSC013000120RespEntity 金信微金融--对接服务层--ESB代理--核心业务系统--对私客户信息查询--客户余额查询--应答--实体
     * @throws Exception
     */
    public MshopDockEsbCBSC013000120RespEntity call20To2127(MshopDockEsbCBSC013000120ReqEntity mshopDockEsbCBSC013000120ReqEntity) throws Exception {

        // 金信微金融--对接服务层--ESB代理--核心业务系统--对私客户信息查询--客户余额查询--应答--实体
        MshopDockEsbCBSC013000120RespEntity mshopDockEsbCBSC013000120RespEntity = new MshopDockEsbCBSC013000120RespEntity();

        // 请求报文校验
        if (mshopDockEsbCBSC013000120ReqEntity == null) {
            logger.info(MessageConst.RETURN_MSG_0000000002);
            mshopDockEsbCBSC013000120RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000002);
            return mshopDockEsbCBSC013000120RespEntity;
        }

        // 配置报文头
        mshopDockEsbCBSC013000120ReqEntity.setMshopDockEsbCommonEntityMap(
                super.getEsbMessageReqHeadInfo(
                        "C0130001", "20", dockEsbConfig.getSysName(), dockEsbConfig.getChannelNumName(), 
                        cacheInterface.getSeq(dockEsbConfig.getSysName() + ":esb"), dockEsbConfig.getSysPadd(), 
                        5, super.getKey0_Z(dockEsbConfig.getSysName(), 30)));

        // 配置交易柜员
        if (super.isEmpty(mshopDockEsbCBSC013000120ReqEntity.getJiaoyigy())) {
            mshopDockEsbCBSC013000120ReqEntity.setJiaoyigy(dockEsbConfig.getTransTeller());
        }

        // 配置交易机构
        if (super.isEmpty(mshopDockEsbCBSC013000120ReqEntity.getJiaoyijg())) {
            mshopDockEsbCBSC013000120ReqEntity.setJiaoyijg(dockEsbConfig.getTransOrg());
        }

        // 请求报文非空字段校验
        if (!mshopDockEsbCBSC013000120ReqEntity.checkIsEmpty()) {
            logger.info(mshopDockEsbCBSC013000120ReqEntity.getMessage());
            mshopDockEsbCBSC013000120RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000006);
            return mshopDockEsbCBSC013000120RespEntity;
        }

        // 规定最大长度的字段
        if (!mshopDockEsbCBSC013000120ReqEntity.checkOverBit()) {
            logger.info(mshopDockEsbCBSC013000120ReqEntity.getMessage());
            mshopDockEsbCBSC013000120RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000009);
            return mshopDockEsbCBSC013000120RespEntity;
        }

        String reqJson = JsonUtil.mapToJson(mshopDockEsbCBSC013000120ReqEntity.getMshopDockEsbCBSC013000120ReqEntityMap());
        logger.info("金信微金融--对接服务层--ESB代理--核心业务系统--对私客户信息查询--客户余额查询--请求--实体--请求报文:" + reqJson);
        String respJson = LnrccHttpUtil.sendHttpEsb(dockEsbConfig.getHttpUrl(), reqJson, dockEsbConfig.getHttpEncode(), dockEsbConfig.getHttpMessageFormat(), dockEsbConfig.getHttpTimeOut());
        logger.info("金信微金融--对接服务层--ESB代理--核心业务系统--对私客户信息查询--客户余额查询--应答--实体--应答报文:" + respJson);
        if (super.isEmpty(respJson)) {
            return mshopDockEsbCBSC013000120RespEntity;
        }

        mshopDockEsbCBSC013000120RespEntity.setMshopDockEsbCBSC013000120RespEntityMap(JsonUtil.jsonToMap(respJson));
        return mshopDockEsbCBSC013000120RespEntity;
    }

}
