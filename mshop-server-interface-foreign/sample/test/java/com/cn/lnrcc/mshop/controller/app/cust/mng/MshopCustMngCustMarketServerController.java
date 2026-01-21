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
import com.cn.lnrcc.mshop.plug.redis.CacheInterface;
import com.cn.lnrcc.mshop.entity.app.cust.mng.GetCustMarketListRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.mng.GetCustMarketListResponseEntity;
import com.cn.lnrcc.mshop.entity.app.cust.mng.GetCustMarketDetailsRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.mng.GetCustMarketDetailsResponseEntity;
import com.cn.lnrcc.mshop.entity.app.cust.mng.CustMngHandleMarketContentRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.mng.CustMngHandleMarketContentResponseEntity;

/**
 * @金信微金融客户经理客户营销服务类
 * @author 包洪利
 */
@RestController
@RequestMapping(value = "/app/cust/mng")
public class MshopCustMngCustMarketServerController extends BaseController {

	private final static Logger logger = LoggerFactory.getLogger(MshopCustMngCustMarketServerController.class);

	/** 金信微金融对接客户经理小程序模块参数配置类 */
	@Autowired
	private AppCustMngConfig appCustMngConfig;

	/** Redis缓存操作类 */
	@Reference(timeout = 120000)
	private CacheInterface cacheInterface;

    /**
     * @获取客户营销列表
     * @param request
     * @param resp
     */
    @RequestMapping(value = "/getCustMarketList/", method = RequestMethod.POST)
    public void getCustMarketList(HttpServletRequest request, HttpServletResponse resp) {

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
            GetCustMarketListRequestEntity getCustMarketListRequestEntity = GetCustMarketListRequestEntity.getGetCustMarketListRequestEntity(appCustMngConfig.getAppPriKey(), reqMap);

            // 应答报文
            GetCustMarketListResponseEntity getCustMarketListResponseEntity = new GetCustMarketListResponseEntity();

            // 校验请求重复
            if (cacheInterface.checkToken(getCustMarketListRequestEntity.getNonceStr())) {
                logger.info(MessageConst.RETURN_MSG_0000000003);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000003);
                return;
            }

            // 请求报文非空字段校验
            if (!getCustMarketListRequestEntity.checkIsEmpty()) {
                logger.info(getCustMarketListRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000006, getCustMarketListResponseEntity.getGetCustMarketListResponseEntityMap());
                return;
            }

            // 规定最大长度的字段
            if (!getCustMarketListRequestEntity.checkOverBit()) {
                logger.info(getCustMarketListRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000009, getCustMarketListResponseEntity.getGetCustMarketListResponseEntityMap());
                return;
            }

            getCustMarketListResponseEntity.setErrorCode(MessageConst.RETURN_CODE_0);
            getCustMarketListResponseEntity.setErrorMsg("校验成功，业务功能未开通");
            // 随机字符串
            getCustMarketListResponseEntity.setNonceStr(getCustMarketListRequestEntity.getNonceStr());
            logger.info(getCustMarketListResponseEntity.getErrorMsg());
            super.responseCommitSuccess(resp, request, getCustMarketListResponseEntity.getGetCustMarketListResponseEntityMap());
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000001);
        }
    }

    /**
     * @获取客户营销详情
     * @param request
     * @param resp
     */
    @RequestMapping(value = "/getCustMarketDetails/", method = RequestMethod.POST)
    public void getCustMarketDetails(HttpServletRequest request, HttpServletResponse resp) {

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
            GetCustMarketDetailsRequestEntity getCustMarketDetailsRequestEntity = GetCustMarketDetailsRequestEntity.getGetCustMarketDetailsRequestEntity(appCustMngConfig.getAppPriKey(), reqMap);

            // 应答报文
            GetCustMarketDetailsResponseEntity getCustMarketDetailsResponseEntity = new GetCustMarketDetailsResponseEntity();

            // 校验请求重复
            if (cacheInterface.checkToken(getCustMarketDetailsRequestEntity.getNonceStr())) {
                logger.info(MessageConst.RETURN_MSG_0000000003);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000003);
                return;
            }

            // 请求报文非空字段校验
            if (!getCustMarketDetailsRequestEntity.checkIsEmpty()) {
                logger.info(getCustMarketDetailsRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000006, getCustMarketDetailsResponseEntity.getGetCustMarketDetailsResponseEntityMap());
                return;
            }

            // 规定最大长度的字段
            if (!getCustMarketDetailsRequestEntity.checkOverBit()) {
                logger.info(getCustMarketDetailsRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000009, getCustMarketDetailsResponseEntity.getGetCustMarketDetailsResponseEntityMap());
                return;
            }

            getCustMarketDetailsResponseEntity.setErrorCode(MessageConst.RETURN_CODE_0);
            getCustMarketDetailsResponseEntity.setErrorMsg("校验成功，业务功能未开通");
            // 随机字符串
            getCustMarketDetailsResponseEntity.setNonceStr(getCustMarketDetailsRequestEntity.getNonceStr());
            logger.info(getCustMarketDetailsResponseEntity.getErrorMsg());
            super.responseCommitSuccess(resp, request, getCustMarketDetailsResponseEntity.getGetCustMarketDetailsResponseEntityMap());
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000001);
        }
    }

    /**
     * @客户经理办理营销内容
     * @param request
     * @param resp
     */
    @RequestMapping(value = "/custMngHandleMarketContent/", method = RequestMethod.POST)
    public void custMngHandleMarketContent(HttpServletRequest request, HttpServletResponse resp) {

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
            CustMngHandleMarketContentRequestEntity custMngHandleMarketContentRequestEntity = CustMngHandleMarketContentRequestEntity.getCustMngHandleMarketContentRequestEntity(appCustMngConfig.getAppPriKey(), reqMap);

            // 应答报文
            CustMngHandleMarketContentResponseEntity custMngHandleMarketContentResponseEntity = new CustMngHandleMarketContentResponseEntity();

            // 校验请求重复
            if (cacheInterface.checkToken(custMngHandleMarketContentRequestEntity.getNonceStr())) {
                logger.info(MessageConst.RETURN_MSG_0000000003);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000003);
                return;
            }

            // 请求报文非空字段校验
            if (!custMngHandleMarketContentRequestEntity.checkIsEmpty()) {
                logger.info(custMngHandleMarketContentRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000006, custMngHandleMarketContentResponseEntity.getCustMngHandleMarketContentResponseEntityMap());
                return;
            }

            // 规定最大长度的字段
            if (!custMngHandleMarketContentRequestEntity.checkOverBit()) {
                logger.info(custMngHandleMarketContentRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000009, custMngHandleMarketContentResponseEntity.getCustMngHandleMarketContentResponseEntityMap());
                return;
            }

            custMngHandleMarketContentResponseEntity.setErrorCode(MessageConst.RETURN_CODE_0);
            custMngHandleMarketContentResponseEntity.setErrorMsg("校验成功，业务功能未开通");
            // 随机字符串
            custMngHandleMarketContentResponseEntity.setNonceStr(custMngHandleMarketContentRequestEntity.getNonceStr());
            logger.info(custMngHandleMarketContentResponseEntity.getErrorMsg());
            super.responseCommitSuccess(resp, request, custMngHandleMarketContentResponseEntity.getCustMngHandleMarketContentResponseEntityMap());
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000001);
        }
    }

}
