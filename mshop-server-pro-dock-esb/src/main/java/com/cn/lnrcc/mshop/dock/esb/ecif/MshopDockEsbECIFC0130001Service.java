package com.cn.lnrcc.mshop.dock.esb.ecif;

import org.apache.dubbo.config.annotation.Reference;
import org.apache.dubbo.config.annotation.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.cn.lnrcc.mshop.common.MessageConst;
import com.cn.lnrcc.mshop.config.DockEsbConfig;
import com.cn.lnrcc.mshop.dock.esb.entity.ecif.MshopDockEsbECIFC013000116ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.ecif.MshopDockEsbECIFC013000116RespEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.ecif.MshopDockEsbECIFCommonReqEntity;
import com.cn.lnrcc.mshop.plug.redis.CacheInterface;
import com.cn.lnrcc.utils.http.LnrccHttpUtil;
import com.cn.lnrcc.utils.json.JsonUtil;

/**
 * @金信微金融--对接层--ESB代理--企业级客户信息管理系统--对私客户信息查询--服务类
 * @author 包洪利
 */
@Service(interfaceClass = MshopDockEsbECIFC0130001Interface.class, timeout = 120000)
@Component
public class MshopDockEsbECIFC0130001Service extends MshopDockEsbECIFCommonService implements MshopDockEsbECIFC0130001Interface {

    private final static Logger logger = LoggerFactory.getLogger(MshopDockEsbECIFC0130001Service.class);

    /** 金信微金融对接层ESB代理服务群配置 */
    @Autowired
    private DockEsbConfig dockEsbConfig;

    /** Redis缓存服务 */
    @Reference(timeout = 120000)
    private CacheInterface cacheInterface;

    /**
     * @调用通过联系方式查询客户
     * @param mshopDockEsbECIFC013000116ReqEntity 金信微金融--对接层--ESB代理--企业级客户信息管理系统--对私客户信息查询--通过联系方式查询客户--请求--实体
     * @return MshopDockEsbECIFC013000116RespEntity 金信微金融--对接层--ESB代理--企业级客户信息管理系统--对私客户信息查询--通过联系方式查询客户--应答--实体
     * @throws Exception
     */
    public MshopDockEsbECIFC013000116RespEntity call16ToECIF123(MshopDockEsbECIFC013000116ReqEntity mshopDockEsbECIFC013000116ReqEntity) throws Exception {

        // 金信微金融--对接层--ESB代理--企业级客户信息管理系统--对私客户信息查询--通过联系方式查询客户--应答--实体
        MshopDockEsbECIFC013000116RespEntity mshopDockEsbECIFC013000116RespEntity = new MshopDockEsbECIFC013000116RespEntity();

        // 请求报文校验
        if (mshopDockEsbECIFC013000116ReqEntity == null) {
            logger.info(MessageConst.RETURN_MSG_0000000002);
            mshopDockEsbECIFC013000116RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000002);
            return mshopDockEsbECIFC013000116RespEntity;
        }

        // 配置报文头
        mshopDockEsbECIFC013000116ReqEntity.setMshopDockEsbCommonEntityMap(
                super.getEsbMessageReqHeadInfo(
                        "C0130001", "16", dockEsbConfig.getSysName(), dockEsbConfig.getChannelNumName(), 
                        cacheInterface.getSeq(dockEsbConfig.getSysName() + ":esb"), dockEsbConfig.getSysPadd(), 
                        5, super.getKey0_Z(dockEsbConfig.getSysName(), 30)));

        // 配置ECIF系统报文头
        MshopDockEsbECIFCommonReqEntity mshopDockEsbECIFCommonReqEntity = new MshopDockEsbECIFCommonReqEntity();
        // 配置交易柜员
        if (super.isEmpty(mshopDockEsbECIFCommonReqEntity.getTeller())) {
            mshopDockEsbECIFCommonReqEntity.setTeller(dockEsbConfig.getTransTeller());
        }
        // 配置交易机构
        if (super.isEmpty(mshopDockEsbECIFCommonReqEntity.getBrc())) {
            mshopDockEsbECIFCommonReqEntity.setBrc(dockEsbConfig.getTransOrg());
        }
        mshopDockEsbECIFC013000116ReqEntity.setMshopDockEsbECIFCommonReqEntity(mshopDockEsbECIFCommonReqEntity);

        // 请求报文非空字段校验
        if (!mshopDockEsbECIFC013000116ReqEntity.checkIsEmpty()) {
            logger.info(mshopDockEsbECIFC013000116ReqEntity.getMessage());
            mshopDockEsbECIFC013000116RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000006);
            return mshopDockEsbECIFC013000116RespEntity;
        }

        // 规定最大长度的字段
        if (!mshopDockEsbECIFC013000116ReqEntity.checkOverBit()) {
            logger.info(mshopDockEsbECIFC013000116ReqEntity.getMessage());
            mshopDockEsbECIFC013000116RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000009);
            return mshopDockEsbECIFC013000116RespEntity;
        }

        String reqJson = JsonUtil.mapToJson(mshopDockEsbECIFC013000116ReqEntity.getMshopDockEsbECIFC013000116ReqEntityMap());
        logger.info("金信微金融--对接层--ESB代理--企业级客户信息管理系统--对私客户信息查询--通过联系方式查询客户--请求--实体--请求报文:" + reqJson);
        String respJson = LnrccHttpUtil.sendHttpEsb(dockEsbConfig.getHttpUrl(), reqJson, dockEsbConfig.getHttpEncode(), dockEsbConfig.getHttpMessageFormat(), dockEsbConfig.getHttpTimeOut());
        logger.info("金信微金融--对接层--ESB代理--企业级客户信息管理系统--对私客户信息查询--通过联系方式查询客户--应答--实体--应答报文:" + respJson);
        if (super.isEmpty(respJson)) {
            return mshopDockEsbECIFC013000116RespEntity;
        }

        mshopDockEsbECIFC013000116RespEntity.setMshopDockEsbECIFC013000116RespEntityMap(JsonUtil.jsonToMap(respJson));
        return mshopDockEsbECIFC013000116RespEntity;
    }

}
