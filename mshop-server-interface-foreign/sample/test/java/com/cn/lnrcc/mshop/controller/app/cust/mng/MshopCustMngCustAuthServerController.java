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
import com.cn.lnrcc.mshop.entity.app.cust.mng.GetCustOpenIdRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.mng.GetCustOpenIdResponseEntity;
import com.cn.lnrcc.mshop.entity.app.cust.mng.CustMngQuitLoginRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.mng.CustMngQuitLoginResponseEntity;

/**
 * @金信微金融客户经理客户权限服务类
 * @author 包洪利
 */
@RestController
@RequestMapping(value = "/app/cust/mng")
public class MshopCustMngCustAuthServerController extends BaseController {

	private final static Logger logger = LoggerFactory.getLogger(MshopCustMngCustAuthServerController.class);

	/** 金信微金融对接客户经理小程序模块参数配置类 */
	@Autowired
	private AppCustMngConfig appCustMngConfig;

	/** Redis缓存操作类 */
	@Reference(timeout = 120000)
	private CacheInterface cacheInterface;

    /**
     * @获取客户OPENID
     * @param request
     * @param resp
     */
    @RequestMapping(value = "/getCustOpenId/", method = RequestMethod.POST)
    public void getCustOpenId(HttpServletRequest request, HttpServletResponse resp) {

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
            GetCustOpenIdRequestEntity getCustOpenIdRequestEntity = GetCustOpenIdRequestEntity.getGetCustOpenIdRequestEntity(appCustMngConfig.getAppPriKey(), reqMap);

            // 应答报文
            GetCustOpenIdResponseEntity getCustOpenIdResponseEntity = new GetCustOpenIdResponseEntity();

            // 校验请求重复
            if (cacheInterface.checkToken(getCustOpenIdRequestEntity.getNonceStr())) {
                logger.info(MessageConst.RETURN_MSG_0000000003);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000003);
                return;
            }

            // 请求报文非空字段校验
            if (!getCustOpenIdRequestEntity.checkIsEmpty()) {
                logger.info(getCustOpenIdRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000006, getCustOpenIdResponseEntity.getGetCustOpenIdResponseEntityMap());
                return;
            }

            // 规定最大长度的字段
            if (!getCustOpenIdRequestEntity.checkOverBit()) {
                logger.info(getCustOpenIdRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000009, getCustOpenIdResponseEntity.getGetCustOpenIdResponseEntityMap());
                return;
            }

            getCustOpenIdResponseEntity.setErrorCode(MessageConst.RETURN_CODE_0);
            getCustOpenIdResponseEntity.setErrorMsg("校验成功，业务功能未开通");
            // 随机字符串
            getCustOpenIdResponseEntity.setNonceStr(getCustOpenIdRequestEntity.getNonceStr());
            logger.info(getCustOpenIdResponseEntity.getErrorMsg());
            super.responseCommitSuccess(resp, request, getCustOpenIdResponseEntity.getGetCustOpenIdResponseEntityMap());
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000001);
        }
    }

    /**
     * @客户经理退出登录
     * @param request
     * @param resp
     */
    @RequestMapping(value = "/custMngQuitLogin/", method = RequestMethod.POST)
    public void custMngQuitLogin(HttpServletRequest request, HttpServletResponse resp) {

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
            CustMngQuitLoginRequestEntity custMngQuitLoginRequestEntity = CustMngQuitLoginRequestEntity.getCustMngQuitLoginRequestEntity(appCustMngConfig.getAppPriKey(), reqMap);

            // 应答报文
            CustMngQuitLoginResponseEntity custMngQuitLoginResponseEntity = new CustMngQuitLoginResponseEntity();

            // 校验请求重复
            if (cacheInterface.checkToken(custMngQuitLoginRequestEntity.getNonceStr())) {
                logger.info(MessageConst.RETURN_MSG_0000000003);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000003);
                return;
            }

            // 请求报文非空字段校验
            if (!custMngQuitLoginRequestEntity.checkIsEmpty()) {
                logger.info(custMngQuitLoginRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000006, custMngQuitLoginResponseEntity.getCustMngQuitLoginResponseEntityMap());
                return;
            }

            // 规定最大长度的字段
            if (!custMngQuitLoginRequestEntity.checkOverBit()) {
                logger.info(custMngQuitLoginRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000009, custMngQuitLoginResponseEntity.getCustMngQuitLoginResponseEntityMap());
                return;
            }

            custMngQuitLoginResponseEntity.setErrorCode(MessageConst.RETURN_CODE_0);
            custMngQuitLoginResponseEntity.setErrorMsg("校验成功，业务功能未开通");
            // 随机字符串
            custMngQuitLoginResponseEntity.setNonceStr(custMngQuitLoginRequestEntity.getNonceStr());
            logger.info(custMngQuitLoginResponseEntity.getErrorMsg());
            super.responseCommitSuccess(resp, request, custMngQuitLoginResponseEntity.getCustMngQuitLoginResponseEntityMap());
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000001);
        }
    }

}
