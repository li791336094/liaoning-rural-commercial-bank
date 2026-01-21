package com.cn.lnrcc.mshop.dock.esb.bss;

import org.apache.dubbo.config.annotation.Reference;
import org.apache.dubbo.config.annotation.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.cn.lnrcc.mshop.common.MessageConst;
import com.cn.lnrcc.mshop.config.DockEsbConfig;
import com.cn.lnrcc.mshop.dock.esb.entity.bss.MshopDockEsbBSSS013000608ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.bss.MshopDockEsbBSSS013000608RespEntity;
import com.cn.lnrcc.mshop.plug.redis.CacheInterface;
import com.cn.lnrcc.utils.http.LnrccHttpUtil;
import com.cn.lnrcc.utils.json.JsonUtil;


/**
 * @金信微金融--对接层--ESB代理--智能厅堂系统--机构信息查询--服务类
 * @author 包洪利
 */
@Service(interfaceClass = MshopDockEsbBSSS0130006Interface.class, timeout = 120000)
@Component
public class MshopDockEsbBSSS0130006Service extends MshopDockEsbBSSCommonService implements MshopDockEsbBSSS0130006Interface {

    private final static Logger logger = LoggerFactory.getLogger(MshopDockEsbBSSS0130006Service.class);

    /** 对接服务层--mshop对接服务层ESB代理服务群配置 */
    @Autowired
    private DockEsbConfig dockEsbConfig;

    /** Redis缓存服务 */
    @Reference(timeout = 120000)
    private CacheInterface cacheInterface;

    /**
     * @调用机构经纬度信息查询
     * @param mshopDockEsbBSSS013000608ReqEntity 金信微金融--对接层--ESB代理--智能厅堂系统--机构信息查询--机构经纬度信息查询--请求--实体
     * @return MshopDockEsbBSSS013000608RespEntity 金信微金融--对接层--ESB代理--智能厅堂系统--机构信息查询--机构经纬度信息查询--应答--实体
     * @throws Exception
     */
    public MshopDockEsbBSSS013000608RespEntity call08ToYGCR008(MshopDockEsbBSSS013000608ReqEntity mshopDockEsbBSSS013000608ReqEntity) throws Exception {

        // 金信微金融--对接层--ESB代理--智能厅堂系统--机构信息查询--机构经纬度信息查询--应答--实体
        MshopDockEsbBSSS013000608RespEntity mshopDockEsbBSSS013000608RespEntity = new MshopDockEsbBSSS013000608RespEntity();

        // 请求报文校验
        if (mshopDockEsbBSSS013000608ReqEntity == null) {
            logger.info(MessageConst.RETURN_MSG_0000000002);
            mshopDockEsbBSSS013000608RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000002);
            return mshopDockEsbBSSS013000608RespEntity;
        }

        // 配置报文头
        mshopDockEsbBSSS013000608ReqEntity.setMshopDockEsbCommonEntityMap(
                super.getEsbMessageReqHeadInfo(
                        "S0130006", "08", dockEsbConfig.getSysName(), dockEsbConfig.getChannelNumName(),
                        cacheInterface.getSeq(dockEsbConfig.getSysName() + ":esb"), dockEsbConfig.getSysPadd(),
                        5, super.getKey0_Z(dockEsbConfig.getSysName(), 30)));

        // 请求报文非空字段校验
        if (!mshopDockEsbBSSS013000608ReqEntity.checkIsEmpty()) {
            logger.info(mshopDockEsbBSSS013000608ReqEntity.getMessage());
            mshopDockEsbBSSS013000608RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000006);
            return mshopDockEsbBSSS013000608RespEntity;
        }

        // 规定最大长度的字段
        if (!mshopDockEsbBSSS013000608ReqEntity.checkOverBit()) {
            logger.info(mshopDockEsbBSSS013000608ReqEntity.getMessage());
            mshopDockEsbBSSS013000608RespEntity.setMshopDockEsbCommonEntityReturn("F", "F", MessageConst.RETURN_MSG_0000000009);
            return mshopDockEsbBSSS013000608RespEntity;
        }
        String reqJson = JsonUtil.mapToJson(mshopDockEsbBSSS013000608ReqEntity.getMshopDockEsbBSSS013000608ReqEntityMap());
        logger.info("金信微金融--对接层--ESB代理--智能厅堂系统--机构信息查询--机构经纬度信息查询--请求--实体--请求报文:" + reqJson);
        String respJson = LnrccHttpUtil.sendHttpEsb(dockEsbConfig.getHttpUrlDirectcCFTS(), reqJson, dockEsbConfig.getHttpEncode(), dockEsbConfig.getHttpMessageFormat(), dockEsbConfig.getHttpTimeOut());
        logger.info("金信微金融--对接层--ESB代理--智能厅堂系统--机构信息查询--机构经纬度信息查询--应答--实体--应答报文:" + respJson);
        if (super.isEmpty(respJson)) {
            return mshopDockEsbBSSS013000608RespEntity;
        }

        mshopDockEsbBSSS013000608RespEntity.setMshopDockEsbBSSS013000608RespEntityMap(JsonUtil.jsonToMap(respJson));
        return mshopDockEsbBSSS013000608RespEntity;
    }

}
