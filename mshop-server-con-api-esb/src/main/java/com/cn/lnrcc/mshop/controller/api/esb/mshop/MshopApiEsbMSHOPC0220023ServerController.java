package com.cn.lnrcc.mshop.controller.api.esb.mshop;

import java.util.HashMap;
import java.util.Map;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.apache.dubbo.config.annotation.Reference;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import com.cn.lnrcc.framework.controller.BaseEsbController;
import com.cn.lnrcc.mshop.common.MessageConst;
import com.cn.lnrcc.mshop.config.ApiEsbConfig;
import com.cn.lnrcc.mshop.plug.kafka.MshopPlugKafkaProInterface;
import com.cn.lnrcc.mshop.plug.redis.CacheInterface;

import com.cn.lnrcc.mshop.entity.api.esb.mshop.MshopApiEsbMSHOPC022002304ReqEntity;
import com.cn.lnrcc.mshop.entity.api.esb.mshop.MshopApiEsbMSHOPC022002304RespEntity;

/**
 * @金信微金融--API接口层--ESB代理--金融微店--客户自助排队管理--服务类
 * @author 包洪利
 */
@RestController
public class MshopApiEsbMSHOPC0220023ServerController extends BaseEsbController {

    private final static Logger logger = LoggerFactory.getLogger(MshopApiEsbMSHOPC0220023ServerController.class);

    /** API接口层--金信微金融API接口层ESB代理服务群配置 */
    @Autowired
    private ApiEsbConfig apiEsbConfig;

    /** Redis缓存服务 */
    @Reference(timeout = 120000)
    private CacheInterface cacheInterface;

	/** 插件层--金信微金融插件层Kafka队列服务生产者服务接口 */
	@Reference(timeout = 120000)
	private MshopPlugKafkaProInterface mshopPlugKafkaProInterface;

    /**
     * @调用通知排队信息实时状态
     */
    @RequestMapping(value = "/api/esb/mshop/liveup/noticeLiveUpInfoRtimeStatus/", method = RequestMethod.POST)
    public void call04ToLiveup0001(HttpServletRequest request, HttpServletResponse resp) {

        try {
            // 解析请求参数
            Map<String, Object> reqMap = super.requestToMap(request);

            // 校验请求是否为空
            if (super.isEmpty(reqMap)) {
                logger.info(MessageConst.RETURN_MSG_0000000002);
                super.responseCommitError(apiEsbConfig.getSysName(), resp, request, MessageConst.RETURN_MSG_0000000002);
                return;
            }

            // 金信微金融--API接口层--ESB代理--金融微店--客户自助排队管理--通知排队信息实时状态--应答--实体
            MshopApiEsbMSHOPC022002304ReqEntity mshopApiEsbMSHOPC022002304ReqEntity = new MshopApiEsbMSHOPC022002304ReqEntity(reqMap, apiEsbConfig.getRespCode(), apiEsbConfig.getRespMsg());

            // 金信微金融--API接口层--ESB代理--金融微店--客户自助排队管理--通知排队信息实时状态--应答--实体
            MshopApiEsbMSHOPC022002304RespEntity mshopApiEsbMSHOPC022002304RespEntity = new MshopApiEsbMSHOPC022002304RespEntity(reqMap, apiEsbConfig.getRespCode(), apiEsbConfig.getRespMsg());

            // 校验请求IP白名单
            String requestIp = super.getIpAddress(request);
            if (!apiEsbConfig.getMpRequestIp().containsKey(requestIp)) {
                logger.info(MessageConst.RETURN_MSG_0000000010 + "--requestIp:" + requestIp);
                super.responseCommitError(apiEsbConfig.getSysName(), resp, request, MessageConst.RETURN_MSG_0000000010, mshopApiEsbMSHOPC022002304RespEntity.getMshopApiEsbMSHOPC022002304RespEntityMap());
                return;
            }

            // 校验请求重复
            if (cacheInterface.checkToken(mshopApiEsbMSHOPC022002304ReqEntity.getNonceStr())) {
                logger.info(MessageConst.RETURN_MSG_0000000003);
                super.responseCommitError(apiEsbConfig.getSysName(), resp, request, MessageConst.RETURN_MSG_0000000003, mshopApiEsbMSHOPC022002304RespEntity.getMshopApiEsbMSHOPC022002304RespEntityMap());
                return;
            }

            // 请求报文非空字段校验
            if (!mshopApiEsbMSHOPC022002304ReqEntity.checkIsEmpty()) {
                logger.info(mshopApiEsbMSHOPC022002304ReqEntity.getMessage());
                super.responseCommitError(apiEsbConfig.getSysName(), resp, request, MessageConst.RETURN_MSG_0000000006, mshopApiEsbMSHOPC022002304RespEntity.getMshopApiEsbMSHOPC022002304RespEntityMap());
                return;
            }

            // 规定最大长度的字段
            if (!mshopApiEsbMSHOPC022002304ReqEntity.checkOverBit()) {
                logger.info(mshopApiEsbMSHOPC022002304ReqEntity.getMessage());
                super.responseCommitError(apiEsbConfig.getSysName(), resp, request, MessageConst.RETURN_MSG_0000000009, mshopApiEsbMSHOPC022002304RespEntity.getMshopApiEsbMSHOPC022002304RespEntityMap());
                return;
            }
            
            Map<String, Object> mpParam = new HashMap<String, Object>();
            // 必输项目
            // orgNo-机构号
            mpParam.put("orgNo", mshopApiEsbMSHOPC022002304ReqEntity.getOrgNo());
            // liveUpNo-排队号
            mpParam.put("liveUpNo", mshopApiEsbMSHOPC022002304ReqEntity.getLiveUpNo());
            // queuenmCheckc-队列号校验码
            mpParam.put("queuenmCheckc", mshopApiEsbMSHOPC022002304ReqEntity.getQueuenmCheckc());
            // 非必输项目
            // phone-手机号
            mpParam.put("phone", mshopApiEsbMSHOPC022002304ReqEntity.getPhone());
            // takenmTime-取号时间
            mpParam.put("takenmTime", mshopApiEsbMSHOPC022002304ReqEntity.getTakenmTime());
            // 特殊控制项目
            // waitNemop-等待人数
            mpParam.put("waitNemop", mshopApiEsbMSHOPC022002304ReqEntity.getWaitNemop());
            // curHandleWindow-当前办理窗口
            mpParam.put("curHandleWindow", mshopApiEsbMSHOPC022002304ReqEntity.getCurHandleWindow());
            boolean bl = mshopPlugKafkaProInterface.rtimeTakenmNoticeNews(mpParam);
            if (bl) {
                mshopApiEsbMSHOPC022002304RespEntity.setRspCd(MessageConst.RETURN_CODE_0);
            } else {
                mshopApiEsbMSHOPC022002304RespEntity.setRspCd(MessageConst.RETURN_CODE_1000000002);
                mshopApiEsbMSHOPC022002304RespEntity.setRspMsg(MessageConst.RETURN_MSG_2000110009);
            }
            logger.info(mshopApiEsbMSHOPC022002304RespEntity.getRspMsg());
            super.responseCommitSuccess(apiEsbConfig.getSysName(), resp, request, mshopApiEsbMSHOPC022002304RespEntity.getMshopApiEsbMSHOPC022002304RespEntityMap());
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            super.responseCommitError(apiEsbConfig.getSysName(), resp, request, MessageConst.RETURN_MSG_0000000001);
        }
    }

}
