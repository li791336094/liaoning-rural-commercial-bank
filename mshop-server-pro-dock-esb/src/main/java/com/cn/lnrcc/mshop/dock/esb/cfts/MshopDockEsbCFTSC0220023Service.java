package com.cn.lnrcc.mshop.dock.esb.cfts;

import org.apache.dubbo.config.annotation.Reference;
import org.apache.dubbo.config.annotation.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.cn.lnrcc.mshop.common.MessageConst;
import com.cn.lnrcc.mshop.config.DockEsbConfig;
import com.cn.lnrcc.mshop.dock.esb.entity.cfts.MshopDockEsbCFTSC022002301ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.cfts.MshopDockEsbCFTSC022002301RespEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.cfts.MshopDockEsbCFTSC022002302ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.cfts.MshopDockEsbCFTSC022002302RespEntity;
import com.cn.lnrcc.mshop.plug.redis.CacheInterface;
import com.cn.lnrcc.utils.http.LnrccHttpUtil;
import com.cn.lnrcc.utils.json.JsonUtil;

/**
 * @金信微金融--对接层--ESB代理--线上营业厅--客户自助排队管理--服务类
 * @author 包洪利
 */
@Service(interfaceClass = MshopDockEsbCFTSC0220023Interface.class, timeout = 120000)
@Component
public class MshopDockEsbCFTSC0220023Service extends MshopDockEsbCFTSCommonService implements MshopDockEsbCFTSC0220023Interface {

    private final static Logger logger = LoggerFactory.getLogger(MshopDockEsbCFTSC0220023Service.class);

    /** 金信微金融对接层ESB代理服务群配置 */
    @Autowired
    private DockEsbConfig dockEsbConfig;

    /** 金信微金融插件层Redis缓存服务群--Redis缓存服务接口 */
    @Reference(timeout = 120000)
    private CacheInterface cacheInterface;

    /**
     * @调用申请排队
     * @param mshopDockEsbCFTSC022002301ReqEntity 金信微金融--对接层--ESB代理--线上营业厅--客户自助排队管理--申请排队--请求--实体
     * @return MshopDockEsbCFTSC022002301RespEntity 金信微金融--对接层--ESB代理--线上营业厅--客户自助排队管理--申请排队--应答--实体
     * @throws Exception
     */
    public MshopDockEsbCFTSC022002301RespEntity call01ToCFTS002(MshopDockEsbCFTSC022002301ReqEntity mshopDockEsbCFTSC022002301ReqEntity) throws Exception {

        // 金信微金融--对接层--ESB代理--线上营业厅--客户自助排队管理--申请排队--应答--实体
        MshopDockEsbCFTSC022002301RespEntity mshopDockEsbCFTSC022002301RespEntity = new MshopDockEsbCFTSC022002301RespEntity();

        // 请求报文校验
        if (mshopDockEsbCFTSC022002301ReqEntity == null) {
            logger.info(MessageConst.RETURN_MSG_0000000002);
            mshopDockEsbCFTSC022002301RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000002);
            return mshopDockEsbCFTSC022002301RespEntity;
        }

        // 配置报文头
        mshopDockEsbCFTSC022002301ReqEntity.setMshopDockEsbCommonEntityMap(
                super.getEsbMessageReqHeadInfo(
                        "C0220023", "01", dockEsbConfig.getSysName(), dockEsbConfig.getChannelNumName(), 
                        cacheInterface.getSeq(dockEsbConfig.getSysName() + ":esb"), dockEsbConfig.getSysPadd(), 
                        5, super.getKey0_Z(dockEsbConfig.getSysName(), 30)));

        // 请求报文非空字段校验
        if (!mshopDockEsbCFTSC022002301ReqEntity.checkIsEmpty()) {
            logger.info(mshopDockEsbCFTSC022002301ReqEntity.getMessage());
            mshopDockEsbCFTSC022002301RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000006);
            return mshopDockEsbCFTSC022002301RespEntity;
        }

        // 规定最大长度的字段
        if (!mshopDockEsbCFTSC022002301ReqEntity.checkOverBit()) {
            logger.info(mshopDockEsbCFTSC022002301ReqEntity.getMessage());
            mshopDockEsbCFTSC022002301RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000009);
            return mshopDockEsbCFTSC022002301RespEntity;
        }

        String reqJson = JsonUtil.mapToJson(mshopDockEsbCFTSC022002301ReqEntity.getMshopDockEsbCFTSC022002301ReqEntityMap());
        logger.info("金信微金融--对接服务层--ESB代理--线上营业厅--客户自助排队管理--申请排队--请求--实体--请求报文:" + reqJson);
        String respJson = LnrccHttpUtil.sendHttpEsb(dockEsbConfig.getHttpUrlDirectcCFTS(), reqJson, dockEsbConfig.getHttpEncode(), dockEsbConfig.getHttpMessageFormat(), dockEsbConfig.getHttpTimeOut());
        logger.info("金信微金融--对接服务层--ESB代理--线上营业厅--客户自助排队管理--申请排队--应答--实体--应答报文:" + respJson);
        if (super.isEmpty(respJson)) {
            return mshopDockEsbCFTSC022002301RespEntity;
        }

        mshopDockEsbCFTSC022002301RespEntity.setMshopDockEsbCFTSC022002301RespEntityMap(JsonUtil.jsonToMap(respJson));
        return mshopDockEsbCFTSC022002301RespEntity;
    }

    /**
     * @调用取消排队
     * @param mshopDockEsbCFTSC022002302ReqEntity 金信微金融--对接层--ESB代理--线上营业厅--客户自助排队管理--取消排队--请求--实体
     * @return MshopDockEsbCFTSC022002302RespEntity 金信微金融--对接层--ESB代理--线上营业厅--客户自助排队管理--取消排队--应答--实体
     * @throws Exception
     */
    public MshopDockEsbCFTSC022002302RespEntity call02ToCFTS003(MshopDockEsbCFTSC022002302ReqEntity mshopDockEsbCFTSC022002302ReqEntity) throws Exception {

        // 金信微金融--对接层--ESB代理--线上营业厅--客户自助排队管理--取消排队--应答--实体
        MshopDockEsbCFTSC022002302RespEntity mshopDockEsbCFTSC022002302RespEntity = new MshopDockEsbCFTSC022002302RespEntity();

        // 请求报文校验
        if (mshopDockEsbCFTSC022002302ReqEntity == null) {
            logger.info(MessageConst.RETURN_MSG_0000000002);
            mshopDockEsbCFTSC022002302RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000002);
            return mshopDockEsbCFTSC022002302RespEntity;
        }

        // 配置报文头
        mshopDockEsbCFTSC022002302ReqEntity.setMshopDockEsbCommonEntityMap(
                super.getEsbMessageReqHeadInfo(
                        "C0220023", "02", dockEsbConfig.getSysName(), dockEsbConfig.getChannelNumName(), 
                        cacheInterface.getSeq(dockEsbConfig.getSysName() + ":esb"), dockEsbConfig.getSysPadd(), 
                        5, super.getKey0_Z(dockEsbConfig.getSysName(), 30)));

        // 请求报文非空字段校验
        if (!mshopDockEsbCFTSC022002302ReqEntity.checkIsEmpty()) {
            logger.info(mshopDockEsbCFTSC022002302ReqEntity.getMessage());
            mshopDockEsbCFTSC022002302RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000006);
            return mshopDockEsbCFTSC022002302RespEntity;
        }

        // 规定最大长度的字段
        if (!mshopDockEsbCFTSC022002302ReqEntity.checkOverBit()) {
            logger.info(mshopDockEsbCFTSC022002302ReqEntity.getMessage());
            mshopDockEsbCFTSC022002302RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000009);
            return mshopDockEsbCFTSC022002302RespEntity;
        }

        String reqJson = JsonUtil.mapToJson(mshopDockEsbCFTSC022002302ReqEntity.getMshopDockEsbCFTSC022002302ReqEntityMap());
        logger.info("金信微金融--对接层--ESB代理--线上营业厅--客户自助排队管理--取消排队--请求--实体--请求报文:" + reqJson);
        String respJson = LnrccHttpUtil.sendHttpEsb(dockEsbConfig.getHttpUrlDirectcCFTS(), reqJson, dockEsbConfig.getHttpEncode(), dockEsbConfig.getHttpMessageFormat(), dockEsbConfig.getHttpTimeOut());
        logger.info("金信微金融--对接层--ESB代理--线上营业厅--客户自助排队管理--取消排队--应答--实体--应答报文:" + respJson);
        if (super.isEmpty(respJson)) {
            return mshopDockEsbCFTSC022002302RespEntity;
        }

        mshopDockEsbCFTSC022002302RespEntity.setMshopDockEsbCFTSC022002302RespEntityMap(JsonUtil.jsonToMap(respJson));
        return mshopDockEsbCFTSC022002302RespEntity;
    }

}
