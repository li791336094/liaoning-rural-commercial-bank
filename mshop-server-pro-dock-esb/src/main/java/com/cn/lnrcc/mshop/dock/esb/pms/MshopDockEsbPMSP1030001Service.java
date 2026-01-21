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
import com.cn.lnrcc.mshop.dock.esb.entity.pms.MshopDockEsbPMSP103000107ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.pms.MshopDockEsbPMSP103000107RespEntity;
import com.cn.lnrcc.utils.http.LnrccHttpUtil;
import com.cn.lnrcc.utils.json.JsonUtil;

/**
 * @金信微金融--对接服务层--ESB代理--产品营销平台--存款产品查询--服务类
 * @author 包洪利
 */
@Service(interfaceClass = MshopDockEsbPMSP1030001Interface.class, timeout = 120000)
@Component
public class MshopDockEsbPMSP1030001Service extends MshopDockEsbPMSCommonService implements MshopDockEsbPMSP1030001Interface {

    private final static Logger logger = LoggerFactory.getLogger(MshopDockEsbPMSP1030001Service.class);

    /** 对接服务层--mshop对接服务层ESB代理服务群配置 */
    @Autowired
    private DockEsbConfig dockEsbConfig;

    /** Redis缓存服务 */
    @Reference(timeout = 120000)
    private CacheInterface cacheInterface;

    /**
     * @调用营销平台产品信息查询
     * @param mshopDockEsbPMSP103000107ReqEntity 金信微金融--对接服务层--ESB代理--产品营销平台--存款产品查询--营销平台产品信息查询--请求--实体
     * @return MshopDockEsbPMSP103000107RespEntity 金信微金融--对接服务层--ESB代理--产品营销平台--存款产品查询--营销平台产品信息查询--应答--实体
     * @throws Exception
     */
    public MshopDockEsbPMSP103000107RespEntity call07ToS10020(MshopDockEsbPMSP103000107ReqEntity mshopDockEsbPMSP103000107ReqEntity) throws Exception {

        // 金信微金融--对接服务层--ESB代理--产品营销平台--存款产品查询--营销平台产品信息查询--应答--实体
        MshopDockEsbPMSP103000107RespEntity mshopDockEsbPMSP103000107RespEntity = new MshopDockEsbPMSP103000107RespEntity();

        // 请求报文校验
        if (mshopDockEsbPMSP103000107ReqEntity == null) {
            logger.info(MessageConst.RETURN_MSG_0000000002);
            mshopDockEsbPMSP103000107RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000002);
            return mshopDockEsbPMSP103000107RespEntity;
        }

        // 配置报文头
        mshopDockEsbPMSP103000107ReqEntity.setMshopDockEsbCommonEntityMap(
                super.getEsbMessageReqHeadInfo(
                        "P1030001", "07", dockEsbConfig.getSysName(), dockEsbConfig.getChannelNumName(), 
                        cacheInterface.getSeq(dockEsbConfig.getSysName() + ":esb"), dockEsbConfig.getSysPadd(), 
                        5, super.getKey0_Z(dockEsbConfig.getSysName(), 30)));

        // 配置交易柜员
        if (super.isEmpty(mshopDockEsbPMSP103000107ReqEntity.getHead_inputuser())) {
            mshopDockEsbPMSP103000107ReqEntity.setHead_inputuser(dockEsbConfig.getTransTeller());
        }

        // 配置交易机构
        if (super.isEmpty(mshopDockEsbPMSP103000107ReqEntity.getHead_sub_branch_code())) {
            mshopDockEsbPMSP103000107ReqEntity.setHead_sub_branch_code("3004");
        }

        // 请求报文非空字段校验
        if (!mshopDockEsbPMSP103000107ReqEntity.checkIsEmpty()) {
            logger.info(mshopDockEsbPMSP103000107ReqEntity.getMessage());
            mshopDockEsbPMSP103000107RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000006);
            return mshopDockEsbPMSP103000107RespEntity;
        }

        // 规定最大长度的字段
        if (!mshopDockEsbPMSP103000107ReqEntity.checkOverBit()) {
            logger.info(mshopDockEsbPMSP103000107ReqEntity.getMessage());
            mshopDockEsbPMSP103000107RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000009);
            return mshopDockEsbPMSP103000107RespEntity;
        }

        String reqJson = JsonUtil.mapToJson(mshopDockEsbPMSP103000107ReqEntity.getMshopDockEsbPMSP103000107ReqEntityMap());
        logger.info("金信微金融--对接服务层--ESB代理--产品营销平台--存款产品查询--营销平台产品信息查询--请求--实体--请求报文:" + reqJson);
        String respJson = LnrccHttpUtil.sendHttpEsb(dockEsbConfig.getHttpUrl(), reqJson, dockEsbConfig.getHttpEncode(), dockEsbConfig.getHttpMessageFormat(), dockEsbConfig.getHttpTimeOut());
        logger.info("金信微金融--对接服务层--ESB代理--产品营销平台--存款产品查询--营销平台产品信息查询--应答--实体--应答报文:" + respJson);
        if (super.isEmpty(respJson)) {
            return mshopDockEsbPMSP103000107RespEntity;
        }

        mshopDockEsbPMSP103000107RespEntity.setMshopDockEsbPMSP103000107RespEntityMap(JsonUtil.jsonToMap(respJson));
        return mshopDockEsbPMSP103000107RespEntity;
    }

}
