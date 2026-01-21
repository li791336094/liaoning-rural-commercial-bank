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
import com.cn.lnrcc.mshop.dock.esb.entity.cbs.MshopDockEsbCBSC023000507ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.cbs.MshopDockEsbCBSC023000507RespEntity;
import com.cn.lnrcc.utils.http.LnrccHttpUtil;
import com.cn.lnrcc.utils.json.JsonUtil;

/**
 * @金信微金融--对接服务层--ESB代理--核心业务系统--核心账户信息查询--服务类
 * @author 包洪利
 */
@Service(interfaceClass = MshopDockEsbCBSC0230005Interface.class, timeout = 120000)
@Component
public class MshopDockEsbCBSC0230005Service extends MshopDockEsbCBSCommonService implements MshopDockEsbCBSC0230005Interface {

    private final static Logger logger = LoggerFactory.getLogger(MshopDockEsbCBSC0230005Service.class);

    /** 对接服务层--mshop对接服务层ESB代理服务群配置 */
    @Autowired
    private DockEsbConfig dockEsbConfig;

    /** Redis缓存服务 */
    @Reference(timeout = 120000)
    private CacheInterface cacheInterface;

    /**
     * @调用账户信息查询
     * @param mshopDockEsbCBSC023000507ReqEntity 金信微金融--对接服务层--ESB代理--核心业务系统--核心账户信息查询--账户信息查询--请求--实体
     * @return MshopDockEsbCBSC023000507RespEntity 金信微金融--对接服务层--ESB代理--核心业务系统--核心账户信息查询--账户信息查询--应答--实体
     * @throws Exception
     */
    public MshopDockEsbCBSC023000507RespEntity call07To1691(MshopDockEsbCBSC023000507ReqEntity mshopDockEsbCBSC023000507ReqEntity) throws Exception {

        // 金信微金融--对接服务层--ESB代理--核心业务系统--核心账户信息查询--账户信息查询--应答--实体
        MshopDockEsbCBSC023000507RespEntity mshopDockEsbCBSC023000507RespEntity = new MshopDockEsbCBSC023000507RespEntity();

        // 请求报文校验
        if (mshopDockEsbCBSC023000507ReqEntity == null) {
            logger.info(MessageConst.RETURN_MSG_0000000002);
            mshopDockEsbCBSC023000507RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000002);
            return mshopDockEsbCBSC023000507RespEntity;
        }

        // 配置报文头
        mshopDockEsbCBSC023000507ReqEntity.setMshopDockEsbCommonEntityMap(
                super.getEsbMessageReqHeadInfo(
                        "C0230005", "07", dockEsbConfig.getSysName(), dockEsbConfig.getChannelNumName(), 
                        cacheInterface.getSeq(dockEsbConfig.getSysName() + ":esb"), dockEsbConfig.getSysPadd(), 
                        5, super.getKey0_Z(dockEsbConfig.getSysName(), 30)));

        // 配置交易柜员
        if (super.isEmpty(mshopDockEsbCBSC023000507ReqEntity.getJiaoyigy())) {
            mshopDockEsbCBSC023000507ReqEntity.setJiaoyigy(dockEsbConfig.getTransTeller());
        }

        // 配置交易机构
        if (super.isEmpty(mshopDockEsbCBSC023000507ReqEntity.getJiaoyijg())) {
            mshopDockEsbCBSC023000507ReqEntity.setJiaoyijg(dockEsbConfig.getTransOrg());
        }

        // 请求报文非空字段校验
        if (!mshopDockEsbCBSC023000507ReqEntity.checkIsEmpty()) {
            logger.info(mshopDockEsbCBSC023000507ReqEntity.getMessage());
            mshopDockEsbCBSC023000507RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000006);
            return mshopDockEsbCBSC023000507RespEntity;
        }

        // 规定最大长度的字段
        if (!mshopDockEsbCBSC023000507ReqEntity.checkOverBit()) {
            logger.info(mshopDockEsbCBSC023000507ReqEntity.getMessage());
            mshopDockEsbCBSC023000507RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000009);
            return mshopDockEsbCBSC023000507RespEntity;
        }

        String reqJson = JsonUtil.mapToJson(mshopDockEsbCBSC023000507ReqEntity.getMshopDockEsbCBSC023000507ReqEntityMap());
        logger.info("金信微金融--对接服务层--ESB代理--核心业务系统--核心账户信息查询--账户信息查询--请求--实体--请求报文:" + reqJson);
        String respJson = LnrccHttpUtil.sendHttpEsb(dockEsbConfig.getHttpUrl(), reqJson, dockEsbConfig.getHttpEncode(), dockEsbConfig.getHttpMessageFormat(), dockEsbConfig.getHttpTimeOut());
        logger.info("金信微金融--对接服务层--ESB代理--核心业务系统--核心账户信息查询--账户信息查询--应答--实体--应答报文:" + respJson);
        if (super.isEmpty(respJson)) {
            return mshopDockEsbCBSC023000507RespEntity;
        }

        mshopDockEsbCBSC023000507RespEntity.setMshopDockEsbCBSC023000507RespEntityMap(JsonUtil.jsonToMap(respJson));
        return mshopDockEsbCBSC023000507RespEntity;
    }

}
