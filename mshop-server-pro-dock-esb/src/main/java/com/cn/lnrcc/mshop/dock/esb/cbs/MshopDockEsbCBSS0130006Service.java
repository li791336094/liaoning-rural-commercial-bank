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
import com.cn.lnrcc.mshop.dock.esb.entity.cbs.MshopDockEsbCBSS013000602ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.cbs.MshopDockEsbCBSS013000602RespEntity;
import com.cn.lnrcc.utils.http.LnrccHttpUtil;
import com.cn.lnrcc.utils.json.JsonUtil;

/**
 * @金信微金融--对接服务层--ESB代理--核心业务系统--机构信息查询--服务类
 * @author 包洪利
 */
@Service(interfaceClass = MshopDockEsbCBSS0130006Interface.class, timeout = 120000)
@Component
public class MshopDockEsbCBSS0130006Service extends MshopDockEsbCBSCommonService implements MshopDockEsbCBSS0130006Interface {

    private final static Logger logger = LoggerFactory.getLogger(MshopDockEsbCBSS0130006Service.class);

    /** 对接服务层--mshop对接服务层ESB代理服务群配置 */
    @Autowired
    private DockEsbConfig dockEsbConfig;

    /** Redis缓存服务 */
    @Reference(timeout = 120000)
    private CacheInterface cacheInterface;

    /**
     * @调用机构信息模糊查询
     * @param mshopDockEsbCBSS013000602ReqEntity 金信微金融--对接服务层--ESB代理--核心业务系统--机构信息查询--机构信息模糊查询--请求--实体
     * @return MshopDockEsbCBSS013000602RespEntity 金信微金融--对接服务层--ESB代理--核心业务系统--机构信息查询--机构信息模糊查询--应答--实体
     * @throws Exception
     */
    public MshopDockEsbCBSS013000602RespEntity call02To5314(MshopDockEsbCBSS013000602ReqEntity mshopDockEsbCBSS013000602ReqEntity) throws Exception {

        // 金信微金融--对接服务层--ESB代理--核心业务系统--机构信息查询--机构信息模糊查询--应答--实体
        MshopDockEsbCBSS013000602RespEntity mshopDockEsbCBSS013000602RespEntity = new MshopDockEsbCBSS013000602RespEntity();

        // 请求报文校验
        if (mshopDockEsbCBSS013000602ReqEntity == null) {
            logger.info(MessageConst.RETURN_MSG_0000000002);
            mshopDockEsbCBSS013000602RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000002);
            return mshopDockEsbCBSS013000602RespEntity;
        }

        // 配置报文头
        mshopDockEsbCBSS013000602ReqEntity.setMshopDockEsbCommonEntityMap(
                super.getEsbMessageReqHeadInfo(
                        "S0130006", "02", dockEsbConfig.getSysName(), dockEsbConfig.getChannelNumName(), 
                        cacheInterface.getSeq(dockEsbConfig.getSysName() + ":esb"), dockEsbConfig.getSysPadd(), 
                        5, super.getKey0_Z(dockEsbConfig.getSysName(), 30)));

        // 配置交易柜员
        if (super.isEmpty(mshopDockEsbCBSS013000602ReqEntity.getJiaoyigy())) {
            mshopDockEsbCBSS013000602ReqEntity.setJiaoyigy(dockEsbConfig.getTransTeller());
        }

        // 配置交易机构
        if (super.isEmpty(mshopDockEsbCBSS013000602ReqEntity.getJiaoyijg())) {
            mshopDockEsbCBSS013000602ReqEntity.setJiaoyijg(dockEsbConfig.getTransOrg());
        }

        // 请求报文非空字段校验
        if (!mshopDockEsbCBSS013000602ReqEntity.checkIsEmpty()) {
            logger.info(mshopDockEsbCBSS013000602ReqEntity.getMessage());
            mshopDockEsbCBSS013000602RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000006);
            return mshopDockEsbCBSS013000602RespEntity;
        }

        // 规定最大长度的字段
        if (!mshopDockEsbCBSS013000602ReqEntity.checkOverBit()) {
            logger.info(mshopDockEsbCBSS013000602ReqEntity.getMessage());
            mshopDockEsbCBSS013000602RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000009);
            return mshopDockEsbCBSS013000602RespEntity;
        }

        String reqJson = JsonUtil.mapToJson(mshopDockEsbCBSS013000602ReqEntity.getMshopDockEsbCBSS013000602ReqEntityMap());
        logger.info("金信微金融--对接服务层--ESB代理--核心业务系统--机构信息查询--机构信息模糊查询--请求--实体--请求报文:" + reqJson);
        String respJson = LnrccHttpUtil.sendHttpEsb(dockEsbConfig.getHttpUrl(), reqJson, dockEsbConfig.getHttpEncode(), dockEsbConfig.getHttpMessageFormat(), dockEsbConfig.getHttpTimeOut());
        logger.info("金信微金融--对接服务层--ESB代理--核心业务系统--机构信息查询--机构信息模糊查询--应答--实体--应答报文:" + respJson);
        if (super.isEmpty(respJson)) {
            return mshopDockEsbCBSS013000602RespEntity;
        }

        mshopDockEsbCBSS013000602RespEntity.setMshopDockEsbCBSS013000602RespEntityMap(JsonUtil.jsonToMap(respJson));
        return mshopDockEsbCBSS013000602RespEntity;
    }

}
