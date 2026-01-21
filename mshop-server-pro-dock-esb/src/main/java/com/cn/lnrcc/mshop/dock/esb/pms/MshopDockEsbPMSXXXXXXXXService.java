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
import com.cn.lnrcc.mshop.dock.esb.entity.pms.MshopDockEsbPMSXXXXXXXX01ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.pms.MshopDockEsbPMSXXXXXXXX01RespEntity;
import com.cn.lnrcc.utils.http.LnrccHttpUtil;
import com.cn.lnrcc.utils.json.JsonUtil;

/**
 * @金信微金融--对接服务层--ESB代理--产品营销平台--产品交易统计--服务类
 * @author 包洪利
 */
@Service(interfaceClass = MshopDockEsbPMSXXXXXXXXInterface.class, timeout = 120000)
@Component
public class MshopDockEsbPMSXXXXXXXXService extends MshopDockEsbPMSCommonService implements MshopDockEsbPMSXXXXXXXXInterface {

    private final static Logger logger = LoggerFactory.getLogger(MshopDockEsbPMSXXXXXXXXService.class);

    /** 对接服务层--mshop对接服务层ESB代理服务群配置 */
    @Autowired
    private DockEsbConfig dockEsbConfig;

    /** Redis缓存服务 */
    @Reference(timeout = 120000)
    private CacheInterface cacheInterface;

    /**
     * @调用营销平台产品交易统计
     * @param mshopDockEsbPMSXXXXXXXX01ReqEntity 金信微金融--对接服务层--ESB代理--产品营销平台--产品交易统计--营销平台产品交易统计--请求--实体
     * @return MshopDockEsbPMSXXXXXXXX01RespEntity 金信微金融--对接服务层--ESB代理--产品营销平台--产品交易统计--营销平台产品交易统计--应答--实体
     * @throws Exception
     */
    public MshopDockEsbPMSXXXXXXXX01RespEntity call01ToB20021(MshopDockEsbPMSXXXXXXXX01ReqEntity mshopDockEsbPMSXXXXXXXX01ReqEntity) throws Exception {

        // 金信微金融--对接服务层--ESB代理--产品营销平台--产品交易统计--营销平台产品交易统计--应答--实体
        MshopDockEsbPMSXXXXXXXX01RespEntity mshopDockEsbPMSXXXXXXXX01RespEntity = new MshopDockEsbPMSXXXXXXXX01RespEntity();

        // 请求报文校验
        if (mshopDockEsbPMSXXXXXXXX01ReqEntity == null) {
            logger.info(MessageConst.RETURN_MSG_0000000002);
            mshopDockEsbPMSXXXXXXXX01RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000002);
            return mshopDockEsbPMSXXXXXXXX01RespEntity;
        }

        // 配置报文头
        mshopDockEsbPMSXXXXXXXX01ReqEntity.setMshopDockEsbCommonEntityMap(
                super.getEsbMessageReqHeadInfo(
                        "XXXXXXXX", "01", dockEsbConfig.getSysName(), dockEsbConfig.getChannelNumName(), 
                        cacheInterface.getSeq(dockEsbConfig.getSysName() + ":esb"), dockEsbConfig.getSysPadd(), 
                        5, super.getKey0_Z(dockEsbConfig.getSysName(), 30)));

        // 配置交易柜员
        if (super.isEmpty(mshopDockEsbPMSXXXXXXXX01ReqEntity.getHead_inputuser())) {
            mshopDockEsbPMSXXXXXXXX01ReqEntity.setHead_inputuser(dockEsbConfig.getTransTeller());
        }

        // 配置交易机构
        if (super.isEmpty(mshopDockEsbPMSXXXXXXXX01ReqEntity.getHead_sub_branch_code())) {
            mshopDockEsbPMSXXXXXXXX01ReqEntity.setHead_sub_branch_code("3004");
        }

        // 请求报文非空字段校验
        if (!mshopDockEsbPMSXXXXXXXX01ReqEntity.checkIsEmpty()) {
            logger.info(mshopDockEsbPMSXXXXXXXX01ReqEntity.getMessage());
            mshopDockEsbPMSXXXXXXXX01RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000006);
            return mshopDockEsbPMSXXXXXXXX01RespEntity;
        }

        // 规定最大长度的字段
        if (!mshopDockEsbPMSXXXXXXXX01ReqEntity.checkOverBit()) {
            logger.info(mshopDockEsbPMSXXXXXXXX01ReqEntity.getMessage());
            mshopDockEsbPMSXXXXXXXX01RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000009);
            return mshopDockEsbPMSXXXXXXXX01RespEntity;
        }

        String reqJson = JsonUtil.mapToJson(mshopDockEsbPMSXXXXXXXX01ReqEntity.getMshopDockEsbPMSXXXXXXXX01ReqEntityMap());
        logger.info("金信微金融--对接服务层--ESB代理--产品营销平台--产品交易统计--营销平台产品交易统计--请求--实体--请求报文:" + reqJson);
        String respJson = LnrccHttpUtil.sendHttpEsb(dockEsbConfig.getHttpUrlDirectcPMS() + "/b20021", reqJson, dockEsbConfig.getHttpEncode(), dockEsbConfig.getHttpMessageFormat(), dockEsbConfig.getHttpTimeOut());
        logger.info("金信微金融--对接服务层--ESB代理--产品营销平台--产品交易统计--营销平台产品交易统计--应答--实体--应答报文:" + respJson);
        if (super.isEmpty(respJson)) {
            return mshopDockEsbPMSXXXXXXXX01RespEntity;
        }

        mshopDockEsbPMSXXXXXXXX01RespEntity.setMshopDockEsbPMSXXXXXXXX01RespEntityMap(JsonUtil.jsonToMap(respJson));
        return mshopDockEsbPMSXXXXXXXX01RespEntity;
    }

}
