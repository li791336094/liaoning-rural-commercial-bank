package com.cn.lnrcc.mshop.dock.esb.cfts;

import org.apache.dubbo.config.annotation.Reference;
import org.apache.dubbo.config.annotation.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.cn.lnrcc.mshop.common.MessageConst;
import com.cn.lnrcc.mshop.config.DockEsbConfig;
import com.cn.lnrcc.mshop.dock.esb.entity.cfts.MshopDockEsbCFTSC023002001ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.cfts.MshopDockEsbCFTSC023002001RespEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.cfts.MshopDockEsbCFTSC023002002ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.cfts.MshopDockEsbCFTSC023002002RespEntity;
import com.cn.lnrcc.mshop.plug.redis.CacheInterface;
import com.cn.lnrcc.utils.http.LnrccHttpUtil;
import com.cn.lnrcc.utils.json.JsonUtil;

/**
 * @金信微金融--对接服务层--ESB代理--线上营业厅--客户自助排队信息查询--服务类
 * @author 包洪利
 */
@Service(interfaceClass = MshopDockEsbCFTSC0230020Interface.class, timeout = 120000)
@Component
public class MshopDockEsbCFTSC0230020Service extends MshopDockEsbCFTSCommonService implements MshopDockEsbCFTSC0230020Interface {

    private final static Logger logger = LoggerFactory.getLogger(MshopDockEsbCFTSC0230020Service.class);

    /** 对接服务层--mshop对接服务层ESB代理服务群配置 */
    @Autowired
    private DockEsbConfig dockEsbConfig;

    /** 金信微金融插件层Redis缓存服务群--Redis缓存服务接口 */
    @Reference(timeout = 120000)
    private CacheInterface cacheInterface;

    /**
     * @调用排队人数查询
     * @param mshopDockEsbCFTSC023002001ReqEntity 金信微金融--对接服务层--ESB代理--线上营业厅--客户自助排队信息查询--排队人数查询--请求--实体
     * @return MshopDockEsbCFTSC023002001RespEntity 金信微金融--对接服务层--ESB代理--线上营业厅--客户自助排队信息查询--排队人数查询--应答--实体
     * @throws Exception
     */
    public MshopDockEsbCFTSC023002001RespEntity call01ToCFTS004(MshopDockEsbCFTSC023002001ReqEntity mshopDockEsbCFTSC023002001ReqEntity) throws Exception {

        // 金信微金融--对接服务层--ESB代理--线上营业厅--客户自助排队信息查询--排队人数查询--应答--实体
        MshopDockEsbCFTSC023002001RespEntity mshopDockEsbCFTSC023002001RespEntity = new MshopDockEsbCFTSC023002001RespEntity();

        // 请求报文校验
        if (mshopDockEsbCFTSC023002001ReqEntity == null) {
            logger.info(MessageConst.RETURN_MSG_0000000002);
            mshopDockEsbCFTSC023002001RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000002);
            return mshopDockEsbCFTSC023002001RespEntity;
        }

        // 配置报文头
        mshopDockEsbCFTSC023002001ReqEntity.setMshopDockEsbCommonEntityMap(
                super.getEsbMessageReqHeadInfo(
                        "C0230020", "01", dockEsbConfig.getSysName(), dockEsbConfig.getChannelNumName(), 
                        cacheInterface.getSeq(dockEsbConfig.getSysName() + ":esb"), dockEsbConfig.getSysPadd(), 
                        5, super.getKey0_Z(dockEsbConfig.getSysName(), 30)));

        // 请求报文非空字段校验
        if (!mshopDockEsbCFTSC023002001ReqEntity.checkIsEmpty()) {
            logger.info(mshopDockEsbCFTSC023002001ReqEntity.getMessage());
            mshopDockEsbCFTSC023002001RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000006);
            return mshopDockEsbCFTSC023002001RespEntity;
        }

        // 规定最大长度的字段
        if (!mshopDockEsbCFTSC023002001ReqEntity.checkOverBit()) {
            logger.info(mshopDockEsbCFTSC023002001ReqEntity.getMessage());
            mshopDockEsbCFTSC023002001RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000009);
            return mshopDockEsbCFTSC023002001RespEntity;
        }

        String reqJson = JsonUtil.mapToJson(mshopDockEsbCFTSC023002001ReqEntity.getMshopDockEsbCFTSC023002001ReqEntityMap());
        logger.info("金信微金融--对接服务层--ESB代理--线上营业厅--客户自助排队信息查询--排队人数查询--请求--实体--请求报文:" + reqJson);
        String respJson = LnrccHttpUtil.sendHttpEsb(dockEsbConfig.getHttpUrlDirectcCFTS(), reqJson, dockEsbConfig.getHttpEncode(), dockEsbConfig.getHttpMessageFormat(), dockEsbConfig.getHttpTimeOut());
        logger.info("金信微金融--对接服务层--ESB代理--线上营业厅--客户自助排队信息查询--排队人数查询--应答--实体--应答报文:" + respJson);
        if (super.isEmpty(respJson)) {
            return mshopDockEsbCFTSC023002001RespEntity;
        }

        mshopDockEsbCFTSC023002001RespEntity.setMshopDockEsbCFTSC023002001RespEntityMap(JsonUtil.jsonToMap(respJson));
        return mshopDockEsbCFTSC023002001RespEntity;
    }

    /**
     * @调用可排队业务查询
     * @param mshopDockEsbCFTSC023002002ReqEntity 金信微金融--对接层--ESB代理--线上营业厅--客户自助排队信息查询--可排队业务查询--请求--实体
     * @return MshopDockEsbCFTSC023002002RespEntity 金信微金融--对接层--ESB代理--线上营业厅--客户自助排队信息查询--可排队业务查询--应答--实体
     * @throws Exception
     */
    public MshopDockEsbCFTSC023002002RespEntity call02ToCFTS001(MshopDockEsbCFTSC023002002ReqEntity mshopDockEsbCFTSC023002002ReqEntity) throws Exception {

        // 金信微金融--对接层--ESB代理--线上营业厅--客户自助排队信息查询--可排队业务查询--应答--实体
        MshopDockEsbCFTSC023002002RespEntity mshopDockEsbCFTSC023002002RespEntity = new MshopDockEsbCFTSC023002002RespEntity();

        // 请求报文校验
        if (mshopDockEsbCFTSC023002002ReqEntity == null) {
            logger.info(MessageConst.RETURN_MSG_0000000002);
            mshopDockEsbCFTSC023002002RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000002);
            return mshopDockEsbCFTSC023002002RespEntity;
        }

        // 配置报文头
        mshopDockEsbCFTSC023002002ReqEntity.setMshopDockEsbCommonEntityMap(
                super.getEsbMessageReqHeadInfo(
                        "C0230020", "02", dockEsbConfig.getSysName(), dockEsbConfig.getChannelNumName(), 
                        cacheInterface.getSeq(dockEsbConfig.getSysName() + ":esb"), dockEsbConfig.getSysPadd(), 
                        5, super.getKey0_Z(dockEsbConfig.getSysName(), 30)));

        // 请求报文非空字段校验
        if (!mshopDockEsbCFTSC023002002ReqEntity.checkIsEmpty()) {
            logger.info(mshopDockEsbCFTSC023002002ReqEntity.getMessage());
            mshopDockEsbCFTSC023002002RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000006);
            return mshopDockEsbCFTSC023002002RespEntity;
        }

        // 规定最大长度的字段
        if (!mshopDockEsbCFTSC023002002ReqEntity.checkOverBit()) {
            logger.info(mshopDockEsbCFTSC023002002ReqEntity.getMessage());
            mshopDockEsbCFTSC023002002RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000009);
            return mshopDockEsbCFTSC023002002RespEntity;
        }

        String reqJson = JsonUtil.mapToJson(mshopDockEsbCFTSC023002002ReqEntity.getMshopDockEsbCFTSC023002002ReqEntityMap());
        logger.info("金信微金融--对接层--ESB代理--线上营业厅--客户自助排队信息查询--可排队业务查询--请求--实体--请求报文:" + reqJson);
        String respJson = LnrccHttpUtil.sendHttpEsb(dockEsbConfig.getHttpUrlDirectcCFTS(), reqJson, dockEsbConfig.getHttpEncode(), dockEsbConfig.getHttpMessageFormat(), dockEsbConfig.getHttpTimeOut());
        logger.info("金信微金融--对接层--ESB代理--线上营业厅--客户自助排队信息查询--可排队业务查询--应答--实体--应答报文:" + respJson);
        if (super.isEmpty(respJson)) {
            return mshopDockEsbCFTSC023002002RespEntity;
        }

        mshopDockEsbCFTSC023002002RespEntity.setMshopDockEsbCFTSC023002002RespEntityMap(JsonUtil.jsonToMap(respJson));
        return mshopDockEsbCFTSC023002002RespEntity;
    }

}
