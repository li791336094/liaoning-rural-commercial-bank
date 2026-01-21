package com.cn.lnrcc.mshop.dock.esb.wmp;

import org.apache.dubbo.config.annotation.Reference;
import org.apache.dubbo.config.annotation.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import com.cn.lnrcc.mshop.config.DockEsbConfig;
import com.cn.lnrcc.mshop.plug.redis.CacheInterface;

import com.cn.lnrcc.mshop.common.MessageConst;
import com.cn.lnrcc.mshop.dock.esb.entity.wmp.MshopDockEsbWMPP053000502ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.wmp.MshopDockEsbWMPP053000502RespEntity;
import com.cn.lnrcc.utils.http.LnrccHttpUtil;
import com.cn.lnrcc.utils.json.JsonUtil;

/**
 * @金信微金融--对接服务层--ESB代理--个人财富系统--贵金属产品信息查询--服务类
 * @author 包洪利
 */
@Service(interfaceClass = MshopDockEsbWMPP0530005Interface.class, timeout = 120000)
@Component
public class MshopDockEsbWMPP0530005Service extends MshopDockEsbWMPCommonService implements MshopDockEsbWMPP0530005Interface {

    private final static Logger logger = LoggerFactory.getLogger(MshopDockEsbWMPP0530005Service.class);

    /** 对接服务层--mshop对接服务层ESB代理服务群配置 */
    @Autowired
    private DockEsbConfig dockEsbConfig;

    /** Redis缓存服务 */
    @Reference(timeout = 120000)
    private CacheInterface cacheInterface;

    /**
     * @调用贵金属产品列表查询
     * @param mshopDockEsbWMPP053000502ReqEntity 金信微金融--对接服务层--ESB代理--个人财富系统--贵金属产品信息查询--贵金属产品列表查询--请求--实体
     * @return MshopDockEsbWMPP053000502RespEntity 金信微金融--对接服务层--ESB代理--个人财富系统--贵金属产品信息查询--贵金属产品列表查询--应答--实体
     * @throws Exception
     */
    public MshopDockEsbWMPP053000502RespEntity call02ToT900102(MshopDockEsbWMPP053000502ReqEntity mshopDockEsbWMPP053000502ReqEntity) throws Exception {

        // 金信微金融--对接服务层--ESB代理--个人财富系统--贵金属产品信息查询--贵金属产品列表查询--应答--实体
        MshopDockEsbWMPP053000502RespEntity mshopDockEsbWMPP053000502RespEntity = new MshopDockEsbWMPP053000502RespEntity();

        // 请求报文校验
        if (mshopDockEsbWMPP053000502ReqEntity == null) {
            logger.info(MessageConst.RETURN_MSG_0000000002);
            mshopDockEsbWMPP053000502RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000002);
            return mshopDockEsbWMPP053000502RespEntity;
        }

        // 配置报文头
        mshopDockEsbWMPP053000502ReqEntity.setMshopDockEsbCommonEntityMap(
                super.getEsbMessageReqHeadInfo(
                        "P0530005", "02", dockEsbConfig.getSysName(), dockEsbConfig.getChannelNumName(), 
                        cacheInterface.getSeq(dockEsbConfig.getSysName() + ":esb"), dockEsbConfig.getSysPadd(), 
                        5, super.getKey0_Z(dockEsbConfig.getSysName(), 30)));

        // 请求报文非空字段校验
        if (!mshopDockEsbWMPP053000502ReqEntity.checkIsEmpty()) {
            logger.info(mshopDockEsbWMPP053000502ReqEntity.getMessage());
            mshopDockEsbWMPP053000502RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000006);
            return mshopDockEsbWMPP053000502RespEntity;
        }

        // 规定最大长度的字段
        if (!mshopDockEsbWMPP053000502ReqEntity.checkOverBit()) {
            logger.info(mshopDockEsbWMPP053000502ReqEntity.getMessage());
            mshopDockEsbWMPP053000502RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000009);
            return mshopDockEsbWMPP053000502RespEntity;
        }

        String reqJson = JsonUtil.mapToJson(mshopDockEsbWMPP053000502ReqEntity.getMshopDockEsbWMPP053000502ReqEntityMap());
        logger.info("金信微金融--对接服务层--ESB代理--个人财富系统--贵金属产品信息查询--贵金属产品列表查询--请求--实体--请求报文:" + reqJson);
        String respJson = LnrccHttpUtil.sendHttpEsb(dockEsbConfig.getHttpUrl(), reqJson, dockEsbConfig.getHttpEncode(), dockEsbConfig.getHttpMessageFormat(), dockEsbConfig.getHttpTimeOut());
        logger.info("金信微金融--对接服务层--ESB代理--个人财富系统--贵金属产品信息查询--贵金属产品列表查询--应答--实体--应答报文:" + respJson);
        if (super.isEmpty(respJson)) {
            return mshopDockEsbWMPP053000502RespEntity;
        }

        mshopDockEsbWMPP053000502RespEntity.setMshopDockEsbWMPP053000502RespEntityMap(JsonUtil.jsonToMap(respJson));
        return mshopDockEsbWMPP053000502RespEntity;
    }

}
