package com.cn.lnrcc.mshop.dock.esb.pms;

import org.apache.dubbo.config.annotation.Reference;
import org.apache.dubbo.config.annotation.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import com.cn.lnrcc.mshop.config.DockEsbConfig;
import com.cn.lnrcc.mshop.plug.redis.CacheInterface;

import com.cn.lnrcc.mshop.common.MessageConst;
import com.cn.lnrcc.mshop.dock.esb.entity.pms.MshopDockEsbPMSG012000501ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.pms.MshopDockEsbPMSG012000501RespEntity;
import com.cn.lnrcc.utils.http.LnrccHttpUtil;
import com.cn.lnrcc.utils.json.JsonUtil;

/**
 * @金信微金融--对接服务层--ESB代理--产品营销平台--活动凭证管理--服务类
 * @author 包洪利
 */
@Service(interfaceClass = MshopDockEsbPMSG0120005Interface.class, timeout = 120000)
@Component
public class MshopDockEsbPMSG0120005Service extends MshopDockEsbPMSCommonService implements MshopDockEsbPMSG0120005Interface {

    private final static Logger logger = LoggerFactory.getLogger(MshopDockEsbPMSG0120005Service.class);

    /** 对接服务层--mshop对接服务层ESB代理服务群配置 */
    @Autowired
    private DockEsbConfig dockEsbConfig;

    /** Redis缓存服务 */
    @Reference(timeout = 120000)
    private CacheInterface cacheInterface;

    /**
     * @调用营销平台活动凭证领取
     * @param mshopDockEsbPMSG012000501ReqEntity 金信微金融--对接服务层--ESB代理--产品营销平台--活动凭证管理--营销平台活动凭证领取--请求--实体
     * @return MshopDockEsbPMSG012000501RespEntity 金信微金融--对接服务层--ESB代理--产品营销平台--活动凭证管理--营销平台活动凭证领取--应答--实体
     * @throws Exception
     */
    public MshopDockEsbPMSG012000501RespEntity call01ToS00060(MshopDockEsbPMSG012000501ReqEntity mshopDockEsbPMSG012000501ReqEntity) throws Exception {

        // 金信微金融--对接服务层--ESB代理--产品营销平台--活动凭证管理--营销平台活动凭证领取--应答--实体
        MshopDockEsbPMSG012000501RespEntity mshopDockEsbPMSG012000501RespEntity = new MshopDockEsbPMSG012000501RespEntity();

        // 请求报文校验
        if (mshopDockEsbPMSG012000501ReqEntity == null) {
            logger.info(MessageConst.RETURN_MSG_0000000002);
            mshopDockEsbPMSG012000501RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000002);
            return mshopDockEsbPMSG012000501RespEntity;
        }

        // 配置报文头
        mshopDockEsbPMSG012000501ReqEntity.setMshopDockEsbCommonEntityMap(
                super.getEsbMessageReqHeadInfo(
                        "G0120005", "01", dockEsbConfig.getSysName(), dockEsbConfig.getChannelNumName(), 
                        cacheInterface.getSeq(dockEsbConfig.getSysName() + ":esb"), dockEsbConfig.getSysPadd(), 
                        5, super.getKey0_Z(dockEsbConfig.getSysName(), 30)));

        // 配置交易柜员
        if (super.isEmpty(mshopDockEsbPMSG012000501ReqEntity.getHead_inputuser())) {
            mshopDockEsbPMSG012000501ReqEntity.setHead_inputuser(dockEsbConfig.getTransTeller());
        }

        // 配置交易机构
        if (super.isEmpty(mshopDockEsbPMSG012000501ReqEntity.getHead_sub_branch_code())) {
            mshopDockEsbPMSG012000501ReqEntity.setHead_sub_branch_code("3004");
        }

        // 请求报文非空字段校验
        if (!mshopDockEsbPMSG012000501ReqEntity.checkIsEmpty()) {
            logger.info(mshopDockEsbPMSG012000501ReqEntity.getMessage());
            mshopDockEsbPMSG012000501RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000006);
            return mshopDockEsbPMSG012000501RespEntity;
        }

        // 规定最大长度的字段
        if (!mshopDockEsbPMSG012000501ReqEntity.checkOverBit()) {
            logger.info(mshopDockEsbPMSG012000501ReqEntity.getMessage());
            mshopDockEsbPMSG012000501RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000009);
            return mshopDockEsbPMSG012000501RespEntity;
        }

        String reqJson = JsonUtil.mapToJson(mshopDockEsbPMSG012000501ReqEntity.getMshopDockEsbPMSG012000501ReqEntityMap());
        logger.info("金信微金融--对接服务层--ESB代理--产品营销平台--活动凭证管理--营销平台活动凭证领取--请求--实体--请求报文:" + reqJson);
        String respJson = LnrccHttpUtil.sendHttpEsb(dockEsbConfig.getHttpUrl(), reqJson, dockEsbConfig.getHttpEncode(), dockEsbConfig.getHttpMessageFormat(), dockEsbConfig.getHttpTimeOut());
        logger.info("金信微金融--对接服务层--ESB代理--产品营销平台--活动凭证管理--营销平台活动凭证领取--应答--实体--应答报文:" + respJson);
        if (super.isEmpty(respJson)) {
            return mshopDockEsbPMSG012000501RespEntity;
        }

        mshopDockEsbPMSG012000501RespEntity.setMshopDockEsbPMSG012000501RespEntityMap(JsonUtil.jsonToMap(respJson));
        return mshopDockEsbPMSG012000501RespEntity;
    }

}
