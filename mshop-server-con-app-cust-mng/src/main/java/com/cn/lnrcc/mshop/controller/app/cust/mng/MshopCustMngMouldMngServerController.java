package com.cn.lnrcc.mshop.controller.app.cust.mng;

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

import com.cn.lnrcc.framework.controller.BaseController;
import com.cn.lnrcc.mshop.common.MessageConst;
import com.cn.lnrcc.mshop.config.AppCustMngConfig;
import com.cn.lnrcc.mshop.dba.mobile.MshopDbaMobileCustMngSelectInterface;
import com.cn.lnrcc.mshop.dba.mobile.MshopDbaMobileCustMngTransInterface;
import com.cn.lnrcc.mshop.plug.redis.CacheInterface;
import com.cn.lnrcc.utils.json.JsonUtil;
import com.cn.lnrcc.mshop.entity.app.cust.mng.GetSubscrNewsMouldListRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.mng.GetSubscrNewsMouldListResponseEntity;
import com.cn.lnrcc.mshop.entity.app.cust.mng.GetSubscrNewsMouldDetailsRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.mng.GetSubscrNewsMouldDetailsResponseEntity;
import com.cn.lnrcc.mshop.entity.app.cust.mng.OpenSubscrNewsMouldRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.mng.OpenSubscrNewsMouldResponseEntity;
import com.cn.lnrcc.mshop.entity.app.cust.mng.CloseLongtmSubscrNewsMouldRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.mng.CloseLongtmSubscrNewsMouldResponseEntity;

/**
 * @金信微金融客户经理模板管理服务类
 * @author 包洪利
 */
@RestController
@RequestMapping(value = "/app/cust/mng/mould/mng")
public class MshopCustMngMouldMngServerController extends BaseController {

	private final static Logger logger = LoggerFactory.getLogger(MshopCustMngMouldMngServerController.class);

	/** 金信微金融对接客户经理小程序模块参数配置类 */
	@Autowired
	private AppCustMngConfig appCustMngConfig;

	/** Redis缓存操作类 */
	@Reference(timeout = 120000)
	private CacheInterface cacheInterface;

    /** 金信微金融数据层手机端客户管理接口 */
    @Reference(timeout = 120000)
    private MshopDbaMobileCustMngSelectInterface mshopDbaMobileCustMngSelectInterface;

    /** 金信微金融数据层手机端客户管理事务接口 */
    @Reference(timeout = 120000)
    private MshopDbaMobileCustMngTransInterface mshopDbaMobileCustMngTransInterface;

    /**
     * @获取订阅消息模板列表
     * @param request
     * @param resp
     */
    @RequestMapping(value = "/getSubscrNewsMouldList/", method = RequestMethod.POST)
    public void getSubscrNewsMouldList(HttpServletRequest request, HttpServletResponse resp) {

        try {
            // 解析请求参数
            Map<String, Object> reqMap = super.requestToMap(request);

            // 校验请求是否为空
            if (super.isEmpty(reqMap)) {
                logger.info(MessageConst.RETURN_MSG_0000000002);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000002);
                return;
            }

            // 请求报文
            GetSubscrNewsMouldListRequestEntity getSubscrNewsMouldListRequestEntity = GetSubscrNewsMouldListRequestEntity.getGetSubscrNewsMouldListRequestEntity(appCustMngConfig.getAppPriKey(), reqMap);

            // 应答报文
            GetSubscrNewsMouldListResponseEntity getSubscrNewsMouldListResponseEntity = new GetSubscrNewsMouldListResponseEntity();

            // 校验请求重复
            if (cacheInterface.checkToken(getSubscrNewsMouldListRequestEntity.getNonceStr())) {
                logger.info(MessageConst.RETURN_MSG_0000000003);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000003);
                return;
            }

            // 请求报文非空字段校验
            if (!getSubscrNewsMouldListRequestEntity.checkIsEmpty()) {
                logger.info(getSubscrNewsMouldListRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000006, getSubscrNewsMouldListResponseEntity.getGetSubscrNewsMouldListResponseEntityMap());
                return;
            }

            // 规定最大长度的字段
            if (!getSubscrNewsMouldListRequestEntity.checkOverBit()) {
                logger.info(getSubscrNewsMouldListRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000009, getSubscrNewsMouldListResponseEntity.getGetSubscrNewsMouldListResponseEntityMap());
                return;
            }

            getSubscrNewsMouldListResponseEntity.setGetSubscrNewsMouldListResponseEntityBodyMap(
            		mshopDbaMobileCustMngSelectInterface.getCustSubscrNewsMouldInfo(
            				appCustMngConfig.getAppId(), getSubscrNewsMouldListRequestEntity.getCustTokenId(), 
            				getSubscrNewsMouldListRequestEntity.getNewsMouldType(), getSubscrNewsMouldListRequestEntity.getServiceType()));

            // 随机字符串
            getSubscrNewsMouldListResponseEntity.setNonceStr(getSubscrNewsMouldListRequestEntity.getNonceStr());
            logger.info(getSubscrNewsMouldListResponseEntity.getErrorMsg());
            super.responseCommitSuccess(resp, request, getSubscrNewsMouldListResponseEntity.getGetSubscrNewsMouldListResponseEntityMap());
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000001);
        }
    }

    /**
     * @获取订阅消息模板详情
     * @param request
     * @param resp
     */
    @RequestMapping(value = "/getSubscrNewsMouldDetails/", method = RequestMethod.POST)
    public void getSubscrNewsMouldDetails(HttpServletRequest request, HttpServletResponse resp) {

        try {
            // 解析请求参数
            Map<String, Object> reqMap = super.requestToMap(request);

            // 校验请求是否为空
            if (super.isEmpty(reqMap)) {
                logger.info(MessageConst.RETURN_MSG_0000000002);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000002);
                return;
            }

            // 请求报文
            GetSubscrNewsMouldDetailsRequestEntity getSubscrNewsMouldDetailsRequestEntity = GetSubscrNewsMouldDetailsRequestEntity.getGetSubscrNewsMouldDetailsRequestEntity(appCustMngConfig.getAppPriKey(), reqMap);

            // 应答报文
            GetSubscrNewsMouldDetailsResponseEntity getSubscrNewsMouldDetailsResponseEntity = new GetSubscrNewsMouldDetailsResponseEntity();

            // 校验请求重复
            if (cacheInterface.checkToken(getSubscrNewsMouldDetailsRequestEntity.getNonceStr())) {
                logger.info(MessageConst.RETURN_MSG_0000000003);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000003);
                return;
            }

            // 请求报文非空字段校验
            if (!getSubscrNewsMouldDetailsRequestEntity.checkIsEmpty()) {
                logger.info(getSubscrNewsMouldDetailsRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000006, getSubscrNewsMouldDetailsResponseEntity.getGetSubscrNewsMouldDetailsResponseEntityMap());
                return;
            }

            // 规定最大长度的字段
            if (!getSubscrNewsMouldDetailsRequestEntity.checkOverBit()) {
                logger.info(getSubscrNewsMouldDetailsRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000009, getSubscrNewsMouldDetailsResponseEntity.getGetSubscrNewsMouldDetailsResponseEntityMap());
                return;
            }
            
            getSubscrNewsMouldDetailsResponseEntity.setGetSubscrNewsMouldDetailsResponseEntityBodyMap(
            		mshopDbaMobileCustMngSelectInterface.getCustSubscrNewsMouldDetails(
            				appCustMngConfig.getAppId(), getSubscrNewsMouldDetailsRequestEntity.getCustTokenId(), 
            				getSubscrNewsMouldDetailsRequestEntity.getNewsMouldId()));

            // 随机字符串
            getSubscrNewsMouldDetailsResponseEntity.setNonceStr(getSubscrNewsMouldDetailsRequestEntity.getNonceStr());
            logger.info(getSubscrNewsMouldDetailsResponseEntity.getErrorMsg());
            super.responseCommitSuccess(resp, request, getSubscrNewsMouldDetailsResponseEntity.getGetSubscrNewsMouldDetailsResponseEntityMap());
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000001);
        }
    }

    /**
     * @开通订阅消息模板
     * @param request
     * @param resp
     */
    @RequestMapping(value = "/openSubscrNewsMould/", method = RequestMethod.POST)
    public void openSubscrNewsMould(HttpServletRequest request, HttpServletResponse resp) {

        try {
            // 解析请求参数
            Map<String, Object> reqMap = super.requestToMap(request);

            // 校验请求是否为空
            if (super.isEmpty(reqMap)) {
                logger.info(MessageConst.RETURN_MSG_0000000002);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000002);
                return;
            }

            // 请求报文
            OpenSubscrNewsMouldRequestEntity openSubscrNewsMouldRequestEntity = OpenSubscrNewsMouldRequestEntity.getOpenSubscrNewsMouldRequestEntity(appCustMngConfig.getAppPriKey(), reqMap);

            // 应答报文
            OpenSubscrNewsMouldResponseEntity openSubscrNewsMouldResponseEntity = new OpenSubscrNewsMouldResponseEntity();

            // 校验请求重复
            if (cacheInterface.checkToken(openSubscrNewsMouldRequestEntity.getNonceStr())) {
                logger.info(MessageConst.RETURN_MSG_0000000003);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000003);
                return;
            }

            // 请求报文非空字段校验
            if (!openSubscrNewsMouldRequestEntity.checkIsEmpty()) {
                logger.info(openSubscrNewsMouldRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000006, openSubscrNewsMouldResponseEntity.getOpenSubscrNewsMouldResponseEntityMap());
                return;
            }

            // 规定最大长度的字段
            if (!openSubscrNewsMouldRequestEntity.checkOverBit()) {
                logger.info(openSubscrNewsMouldRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000009, openSubscrNewsMouldResponseEntity.getOpenSubscrNewsMouldResponseEntityMap());
                return;
            }
            
            String[] newsMouldIdS = (String[]) JsonUtil.jsonToObject(openSubscrNewsMouldRequestEntity.getNewsMouldIdS(), String[].class);
            openSubscrNewsMouldResponseEntity.setOpenSubscrNewsMouldResponseEntityBodyMap(
            		mshopDbaMobileCustMngTransInterface.openCustSubscrNewsMould(
            				appCustMngConfig.getAppId(), openSubscrNewsMouldRequestEntity.getCustTokenId(), 
            				newsMouldIdS));
            
            // 随机字符串
            openSubscrNewsMouldResponseEntity.setNonceStr(openSubscrNewsMouldRequestEntity.getNonceStr());
            logger.info(openSubscrNewsMouldResponseEntity.getErrorMsg());
            super.responseCommitSuccess(resp, request, openSubscrNewsMouldResponseEntity.getOpenSubscrNewsMouldResponseEntityMap());
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000001);
        }
    }

    /**
     * @关闭长期订阅消息模板
     * @param request
     * @param resp
     */
    @RequestMapping(value = "/closeLongtmSubscrNewsMould/", method = RequestMethod.POST)
    public void closeLongtmSubscrNewsMould(HttpServletRequest request, HttpServletResponse resp) {

        try {
            // 解析请求参数
            Map<String, Object> reqMap = super.requestToMap(request);

            // 校验请求是否为空
            if (super.isEmpty(reqMap)) {
                logger.info(MessageConst.RETURN_MSG_0000000002);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000002);
                return;
            }

            // 请求报文
            CloseLongtmSubscrNewsMouldRequestEntity closeLongtmSubscrNewsMouldRequestEntity = CloseLongtmSubscrNewsMouldRequestEntity.getCloseLongtmSubscrNewsMouldRequestEntity(appCustMngConfig.getAppPriKey(), reqMap);

            // 应答报文
            CloseLongtmSubscrNewsMouldResponseEntity closeLongtmSubscrNewsMouldResponseEntity = new CloseLongtmSubscrNewsMouldResponseEntity();

            // 校验请求重复
            if (cacheInterface.checkToken(closeLongtmSubscrNewsMouldRequestEntity.getNonceStr())) {
                logger.info(MessageConst.RETURN_MSG_0000000003);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000003);
                return;
            }

            // 请求报文非空字段校验
            if (!closeLongtmSubscrNewsMouldRequestEntity.checkIsEmpty()) {
                logger.info(closeLongtmSubscrNewsMouldRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000006, closeLongtmSubscrNewsMouldResponseEntity.getCloseLongtmSubscrNewsMouldResponseEntityMap());
                return;
            }

            // 规定最大长度的字段
            if (!closeLongtmSubscrNewsMouldRequestEntity.checkOverBit()) {
                logger.info(closeLongtmSubscrNewsMouldRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000009, closeLongtmSubscrNewsMouldResponseEntity.getCloseLongtmSubscrNewsMouldResponseEntityMap());
                return;
            }
            
            closeLongtmSubscrNewsMouldResponseEntity.setCloseLongtmSubscrNewsMouldResponseEntityBodyMap(
            		mshopDbaMobileCustMngTransInterface.closeCustLongtmSubscrNewsMould(
            				appCustMngConfig.getAppId(), closeLongtmSubscrNewsMouldRequestEntity.getCustTokenId(), 
            				closeLongtmSubscrNewsMouldRequestEntity.getNewsMouldId()));
            
            // 随机字符串
            closeLongtmSubscrNewsMouldResponseEntity.setNonceStr(closeLongtmSubscrNewsMouldRequestEntity.getNonceStr());
            logger.info(closeLongtmSubscrNewsMouldResponseEntity.getErrorMsg());
            super.responseCommitSuccess(resp, request, closeLongtmSubscrNewsMouldResponseEntity.getCloseLongtmSubscrNewsMouldResponseEntityMap());
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000001);
        }
    }

}
