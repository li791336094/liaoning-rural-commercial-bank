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
import com.cn.lnrcc.mshop.dba.mobile.MshopDbaMobileMarketMngSelectInterface;
import com.cn.lnrcc.mshop.plug.redis.CacheInterface;

import com.cn.lnrcc.mshop.entity.api.esb.mshop.MshopApiEsbMSHOPG013001101ReqEntity;
import com.cn.lnrcc.mshop.entity.api.esb.mshop.MshopApiEsbMSHOPG013001101RespEntity;
import com.cn.lnrcc.mshop.entity.api.esb.mshop.MshopApiEsbMSHOPG013001102ReqEntity;
import com.cn.lnrcc.mshop.entity.api.esb.mshop.MshopApiEsbMSHOPG013001102RespEntity;

/**
 * @金信微金融--API接口层--ESB代理--金融微店--营销线索信息查询--服务类
 * @author 包洪利
 */
@RestController
public class MshopApiEsbMSHOPG0130011ServerController extends BaseEsbController {

    private final static Logger logger = LoggerFactory.getLogger(MshopApiEsbMSHOPG0130011ServerController.class);

    /** API接口层--金信微金融API接口层ESB代理服务群配置 */
    @Autowired
    private ApiEsbConfig apiEsbConfig;

    /** Redis缓存服务 */
    @Reference(timeout = 120000)
    private CacheInterface cacheInterface;
    
    /** 金信微金融数据层手机端营销管理接口 */
    @Reference(timeout = 120000)
    private MshopDbaMobileMarketMngSelectInterface mshopDbaMobileMarketMngSelectInterface;

    /**
     * @调用营销线索列表查询
     */
    @RequestMapping(value = "/api/esb/mshop/market/getMarketClueList/", method = RequestMethod.POST)
    public void call01ToMarket0005(HttpServletRequest request, HttpServletResponse resp) {

        try {
            // 解析请求参数
            Map<String, Object> reqMap = super.requestToMap(request);

            // 校验请求是否为空
            if (super.isEmpty(reqMap)) {
                logger.info(MessageConst.RETURN_MSG_0000000002);
                super.responseCommitError(apiEsbConfig.getSysName(), resp, request, MessageConst.RETURN_MSG_0000000002);
                return;
            }

            // 金信微金融--API接口层--ESB代理--金融微店--营销线索信息查询--营销线索列表查询--应答--实体
            MshopApiEsbMSHOPG013001101ReqEntity mshopApiEsbMSHOPG013001101ReqEntity = new MshopApiEsbMSHOPG013001101ReqEntity(reqMap, apiEsbConfig.getRespCode(), apiEsbConfig.getRespMsg());

            // 金信微金融--API接口层--ESB代理--金融微店--营销线索信息查询--营销线索列表查询--应答--实体
            MshopApiEsbMSHOPG013001101RespEntity mshopApiEsbMSHOPG013001101RespEntity = new MshopApiEsbMSHOPG013001101RespEntity(reqMap, apiEsbConfig.getRespCode(), apiEsbConfig.getRespMsg());

//            // 校验请求IP白名单
//            String requestIp = super.getIpAddress(request);
//            if (!apiEsbConfig.getMpRequestIp().containsKey(requestIp)) {
//                logger.info(MessageConst.RETURN_MSG_0000000010 + "--requestIp:" + requestIp);
//                super.responseCommitError(apiEsbConfig.getSysName(), resp, request, MessageConst.RETURN_MSG_0000000010, mshopApiEsbMSHOPG013001101RespEntity.getMshopApiEsbMSHOPG013001101RespEntityMap());
//                return;
//            }

            // 校验请求重复
            if (cacheInterface.checkToken(mshopApiEsbMSHOPG013001101ReqEntity.getNonceStr())) {
                logger.info(MessageConst.RETURN_MSG_0000000003);
                super.responseCommitError(apiEsbConfig.getSysName(), resp, request, MessageConst.RETURN_MSG_0000000003, mshopApiEsbMSHOPG013001101RespEntity.getMshopApiEsbMSHOPG013001101RespEntityMap());
                return;
            }

            // 请求报文非空字段校验
            if (!mshopApiEsbMSHOPG013001101ReqEntity.checkIsEmpty()) {
                logger.info(mshopApiEsbMSHOPG013001101ReqEntity.getMessage());
                super.responseCommitError(apiEsbConfig.getSysName(), resp, request, MessageConst.RETURN_MSG_0000000006, mshopApiEsbMSHOPG013001101RespEntity.getMshopApiEsbMSHOPG013001101RespEntityMap());
                return;
            }

            // 规定最大长度的字段
            if (!mshopApiEsbMSHOPG013001101ReqEntity.checkOverBit()) {
                logger.info(mshopApiEsbMSHOPG013001101ReqEntity.getMessage());
                super.responseCommitError(apiEsbConfig.getSysName(), resp, request, MessageConst.RETURN_MSG_0000000009, mshopApiEsbMSHOPG013001101RespEntity.getMshopApiEsbMSHOPG013001101RespEntityMap());
                return;
            }
            
            Map<String, Object> mpParam = (Map<String, Object>) mshopApiEsbMSHOPG013001101ReqEntity.getMshopApiEsbMSHOPG013001101ReqEntityMap().get("Body");
            mshopApiEsbMSHOPG013001101RespEntity.setMshopApiEsbMSHOPG013001101RespEntityMapBody(
            		mshopDbaMobileMarketMngSelectInterface.getMarketClueList(mpParam));
        	
            logger.info(mshopApiEsbMSHOPG013001101RespEntity.getRspMsg());
            super.responseCommitSuccess(apiEsbConfig.getSysName(), resp, request, mshopApiEsbMSHOPG013001101RespEntity.getMshopApiEsbMSHOPG013001101RespEntityMap());
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            super.responseCommitError(apiEsbConfig.getSysName(), resp, request, MessageConst.RETURN_MSG_0000000001);
        }
    }

    /**
     * @调用营销线索详情查询
     */
    @RequestMapping(value = "/api/esb/mshop/market/getMarketClueDetails/", method = RequestMethod.POST)
    public void call02ToMarket0006(HttpServletRequest request, HttpServletResponse resp) {

        try {
            // 解析请求参数
            Map<String, Object> reqMap = super.requestToMap(request);

            // 校验请求是否为空
            if (super.isEmpty(reqMap)) {
                logger.info(MessageConst.RETURN_MSG_0000000002);
                super.responseCommitError(apiEsbConfig.getSysName(), resp, request, MessageConst.RETURN_MSG_0000000002);
                return;
            }

            // 金信微金融--API接口层--ESB代理--金融微店--营销线索信息查询--营销线索详情查询--应答--实体
            MshopApiEsbMSHOPG013001102ReqEntity mshopApiEsbMSHOPG013001102ReqEntity = new MshopApiEsbMSHOPG013001102ReqEntity(reqMap, apiEsbConfig.getRespCode(), apiEsbConfig.getRespMsg());

            // 金信微金融--API接口层--ESB代理--金融微店--营销线索信息查询--营销线索详情查询--应答--实体
            MshopApiEsbMSHOPG013001102RespEntity mshopApiEsbMSHOPG013001102RespEntity = new MshopApiEsbMSHOPG013001102RespEntity(reqMap, apiEsbConfig.getRespCode(), apiEsbConfig.getRespMsg());

//            // 校验请求IP白名单
//            String requestIp = super.getIpAddress(request);
//            if (!apiEsbConfig.getMpRequestIp().containsKey(requestIp)) {
//                logger.info(MessageConst.RETURN_MSG_0000000010 + "--requestIp:" + requestIp);
//                super.responseCommitError(apiEsbConfig.getSysName(), resp, request, MessageConst.RETURN_MSG_0000000010, mshopApiEsbMSHOPG013001102RespEntity.getMshopApiEsbMSHOPG013001102RespEntityMap());
//                return;
//            }

            // 校验请求重复
            if (cacheInterface.checkToken(mshopApiEsbMSHOPG013001102ReqEntity.getNonceStr())) {
                logger.info(MessageConst.RETURN_MSG_0000000003);
                super.responseCommitError(apiEsbConfig.getSysName(), resp, request, MessageConst.RETURN_MSG_0000000003, mshopApiEsbMSHOPG013001102RespEntity.getMshopApiEsbMSHOPG013001102RespEntityMap());
                return;
            }

            // 请求报文非空字段校验
            if (!mshopApiEsbMSHOPG013001102ReqEntity.checkIsEmpty()) {
                logger.info(mshopApiEsbMSHOPG013001102ReqEntity.getMessage());
                super.responseCommitError(apiEsbConfig.getSysName(), resp, request, MessageConst.RETURN_MSG_0000000006, mshopApiEsbMSHOPG013001102RespEntity.getMshopApiEsbMSHOPG013001102RespEntityMap());
                return;
            }

            // 规定最大长度的字段
            if (!mshopApiEsbMSHOPG013001102ReqEntity.checkOverBit()) {
                logger.info(mshopApiEsbMSHOPG013001102ReqEntity.getMessage());
                super.responseCommitError(apiEsbConfig.getSysName(), resp, request, MessageConst.RETURN_MSG_0000000009, mshopApiEsbMSHOPG013001102RespEntity.getMshopApiEsbMSHOPG013001102RespEntityMap());
                return;
            }
            
            Map<String, Object> mpParam = new HashMap<String, Object>();
            //线索ID
            mpParam.put("clueId", mshopApiEsbMSHOPG013001102ReqEntity.getClueId());
            //客户经理柜员号
            mpParam.put("custMngTellerNo", mshopApiEsbMSHOPG013001102ReqEntity.getCustMngTellerNo());
            mshopApiEsbMSHOPG013001102RespEntity.setMshopApiEsbMSHOPG013001102RespEntityMapBody(
            		mshopDbaMobileMarketMngSelectInterface.getMarketClueDetails(mpParam));
            
            logger.info(mshopApiEsbMSHOPG013001102RespEntity.getRspMsg());
            super.responseCommitSuccess(apiEsbConfig.getSysName(), resp, request, mshopApiEsbMSHOPG013001102RespEntity.getMshopApiEsbMSHOPG013001102RespEntityMap());
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            super.responseCommitError(apiEsbConfig.getSysName(), resp, request, MessageConst.RETURN_MSG_0000000001);
        }
    }

}
