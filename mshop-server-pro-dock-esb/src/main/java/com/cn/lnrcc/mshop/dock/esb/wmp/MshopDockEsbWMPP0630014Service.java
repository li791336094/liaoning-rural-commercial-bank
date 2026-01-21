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
import com.cn.lnrcc.mshop.dock.esb.entity.wmp.MshopDockEsbWMPP063001401ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.wmp.MshopDockEsbWMPP063001401RespEntity;
import com.cn.lnrcc.utils.http.LnrccHttpUtil;
import com.cn.lnrcc.utils.json.JsonUtil;

/**
 * @金信微金融--对接服务层--ESB代理--个人财富系统--代理业务交易信息查询--服务类
 * @author 包洪利
 */
@Service(interfaceClass = MshopDockEsbWMPP0630014Interface.class, timeout = 120000)
@Component
public class MshopDockEsbWMPP0630014Service extends MshopDockEsbWMPCommonService implements MshopDockEsbWMPP0630014Interface {

    private final static Logger logger = LoggerFactory.getLogger(MshopDockEsbWMPP0630014Service.class);

    /** 对接服务层--mshop对接服务层ESB代理服务群配置 */
    @Autowired
    private DockEsbConfig dockEsbConfig;

    /** Redis缓存服务 */
    @Reference(timeout = 120000)
    private CacheInterface cacheInterface;

    /**
     * @调用产品交易统计信息查询
     * @param mshopDockEsbWMPP063001401ReqEntity 金信微金融--对接服务层--ESB代理--个人财富系统--代理业务交易信息查询--产品交易统计信息查询--请求--实体
     * @return MshopDockEsbWMPP063001401RespEntity 金信微金融--对接服务层--ESB代理--个人财富系统--代理业务交易信息查询--产品交易统计信息查询--应答--实体
     * @throws Exception
     */
    public MshopDockEsbWMPP063001401RespEntity call01ToT100005(MshopDockEsbWMPP063001401ReqEntity mshopDockEsbWMPP063001401ReqEntity) throws Exception {

        // 金信微金融--对接服务层--ESB代理--个人财富系统--代理业务交易信息查询--产品交易统计信息查询--应答--实体
        MshopDockEsbWMPP063001401RespEntity mshopDockEsbWMPP063001401RespEntity = new MshopDockEsbWMPP063001401RespEntity();

        // 请求报文校验
        if (mshopDockEsbWMPP063001401ReqEntity == null) {
            logger.info(MessageConst.RETURN_MSG_0000000002);
            mshopDockEsbWMPP063001401RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000002);
            return mshopDockEsbWMPP063001401RespEntity;
        }

        // 配置报文头
        mshopDockEsbWMPP063001401ReqEntity.setMshopDockEsbCommonEntityMap(
                super.getEsbMessageReqHeadInfo(
                        "P0630014", "01", dockEsbConfig.getSysName(), dockEsbConfig.getChannelNumName(), 
                        cacheInterface.getSeq(dockEsbConfig.getSysName() + ":esb"), dockEsbConfig.getSysPadd(), 
                        5, super.getKey0_Z(dockEsbConfig.getSysName(), 30)));

        // 请求报文非空字段校验
        if (!mshopDockEsbWMPP063001401ReqEntity.checkIsEmpty()) {
            logger.info(mshopDockEsbWMPP063001401ReqEntity.getMessage());
            mshopDockEsbWMPP063001401RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000006);
            return mshopDockEsbWMPP063001401RespEntity;
        }

        // 规定最大长度的字段
        if (!mshopDockEsbWMPP063001401ReqEntity.checkOverBit()) {
            logger.info(mshopDockEsbWMPP063001401ReqEntity.getMessage());
            mshopDockEsbWMPP063001401RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000009);
            return mshopDockEsbWMPP063001401RespEntity;
        }

        String reqJson = JsonUtil.mapToJson(mshopDockEsbWMPP063001401ReqEntity.getMshopDockEsbWMPP063001401ReqEntityMap());
        logger.info("金信微金融--对接服务层--ESB代理--个人财富系统--代理业务交易信息查询--产品交易统计信息查询--请求--实体--请求报文:" + reqJson);
        String respJson = LnrccHttpUtil.sendHttpEsb(dockEsbConfig.getHttpUrl(), reqJson, dockEsbConfig.getHttpEncode(), dockEsbConfig.getHttpMessageFormat(), dockEsbConfig.getHttpTimeOut());
        logger.info("金信微金融--对接服务层--ESB代理--个人财富系统--代理业务交易信息查询--产品交易统计信息查询--应答--实体--应答报文:" + respJson);
        if (super.isEmpty(respJson)) {
            return mshopDockEsbWMPP063001401RespEntity;
        }

        mshopDockEsbWMPP063001401RespEntity.setMshopDockEsbWMPP063001401RespEntityMap(JsonUtil.jsonToMap(respJson));
        return mshopDockEsbWMPP063001401RespEntity;
    }

}
