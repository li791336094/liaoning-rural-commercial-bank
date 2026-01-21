package com.cn.lnrcc.mshop.dock.esb.cfts;

import org.apache.dubbo.config.annotation.Reference;
import org.apache.dubbo.config.annotation.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.cn.lnrcc.mshop.common.MessageConst;
import com.cn.lnrcc.mshop.config.DockEsbConfig;
import com.cn.lnrcc.mshop.dock.esb.entity.cfts.MshopDockEsbCFTSG013002101ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.cfts.MshopDockEsbCFTSG013002101RespEntity;
import com.cn.lnrcc.mshop.plug.redis.CacheInterface;
import com.cn.lnrcc.utils.http.LnrccHttpUtil;
import com.cn.lnrcc.utils.json.JsonUtil;

/**
 * @金信微金融--对接层--ESB代理--线上营业厅--线上营业厅系统信息查询--服务类
 * @author 包洪利
 */
@Service(interfaceClass = MshopDockEsbCFTSG0130021Interface.class, timeout = 120000)
@Component
public class MshopDockEsbCFTSG0130021Service extends MshopDockEsbCFTSCommonService implements MshopDockEsbCFTSG0130021Interface {

    private final static Logger logger = LoggerFactory.getLogger(MshopDockEsbCFTSG0130021Service.class);

    /** 金信微金融对接层ESB代理服务群配置 */
    @Autowired
    private DockEsbConfig dockEsbConfig;

    /** 金信微金融插件层Redis缓存服务群--Redis缓存服务接口 */
    @Reference(timeout = 120000)
    private CacheInterface cacheInterface;

    /**
     * @调用远程银行营业时间查询
     * @param mshopDockEsbCFTSG013002101ReqEntity 金信微金融--对接层--ESB代理--线上营业厅--线上营业厅系统信息查询--远程银行营业时间查询--请求--实体
     * @return MshopDockEsbCFTSG013002101RespEntity 金信微金融--对接层--ESB代理--线上营业厅--线上营业厅系统信息查询--远程银行营业时间查询--应答--实体
     * @throws Exception
     */
    public MshopDockEsbCFTSG013002101RespEntity call01ToCFTS011(MshopDockEsbCFTSG013002101ReqEntity mshopDockEsbCFTSG013002101ReqEntity) throws Exception {

        // 金信微金融--对接层--ESB代理--线上营业厅--线上营业厅系统信息查询--远程银行营业时间查询--应答--实体
        MshopDockEsbCFTSG013002101RespEntity mshopDockEsbCFTSG013002101RespEntity = new MshopDockEsbCFTSG013002101RespEntity();

        // 请求报文校验
        if (mshopDockEsbCFTSG013002101ReqEntity == null) {
            logger.info(MessageConst.RETURN_MSG_0000000002);
            mshopDockEsbCFTSG013002101RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000002);
            return mshopDockEsbCFTSG013002101RespEntity;
        }

        // 配置报文头
        mshopDockEsbCFTSG013002101ReqEntity.setMshopDockEsbCommonEntityMap(
                super.getEsbMessageReqHeadInfo(
                        "G0130021", "01", dockEsbConfig.getSysName(), dockEsbConfig.getChannelNumName(),
                        cacheInterface.getSeq(dockEsbConfig.getSysName() + ":esb"), dockEsbConfig.getSysPadd(),
                        5, super.getKey0_Z(dockEsbConfig.getSysName(), 30)));

        // 请求报文非空字段校验
        if (!mshopDockEsbCFTSG013002101ReqEntity.checkIsEmpty()) {
            logger.info(mshopDockEsbCFTSG013002101ReqEntity.getMessage());
            mshopDockEsbCFTSG013002101RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000006);
            return mshopDockEsbCFTSG013002101RespEntity;
        }

        // 规定最大长度的字段
        if (!mshopDockEsbCFTSG013002101ReqEntity.checkOverBit()) {
            logger.info(mshopDockEsbCFTSG013002101ReqEntity.getMessage());
            mshopDockEsbCFTSG013002101RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000009);
            return mshopDockEsbCFTSG013002101RespEntity;
        }

        String reqJson = JsonUtil.mapToJson(mshopDockEsbCFTSG013002101ReqEntity.getMshopDockEsbCFTSG013002101ReqEntityMap());
        logger.info("金信微金融--对接层--ESB代理--线上营业厅--线上营业厅系统信息查询--远程银行营业时间查询--请求--实体--请求报文:" + reqJson);
        String respJson = LnrccHttpUtil.sendHttpEsb(dockEsbConfig.getHttpUrlDirectcCFTS(), reqJson, dockEsbConfig.getHttpEncode(), dockEsbConfig.getHttpMessageFormat(), dockEsbConfig.getHttpTimeOut());
        logger.info("金信微金融--对接层--ESB代理--线上营业厅--线上营业厅系统信息查询--远程银行营业时间查询--应答--实体--应答报文:" + respJson);
        if (super.isEmpty(respJson)) {
            return mshopDockEsbCFTSG013002101RespEntity;
        }

        mshopDockEsbCFTSG013002101RespEntity.setMshopDockEsbCFTSG013002101RespEntityMap(JsonUtil.jsonToMap(respJson));
        return mshopDockEsbCFTSG013002101RespEntity;
    }

}
