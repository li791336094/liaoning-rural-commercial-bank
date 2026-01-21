package com.cn.lnrcc.mshop.controller.app.cust.applet;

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

import com.cn.lnrcc.framework.controller.BaseMshopController;
import com.cn.lnrcc.mshop.common.MessageConst;
import com.cn.lnrcc.mshop.config.AppCustAppletConfig;
import com.cn.lnrcc.mshop.plug.redis.CacheInterface;
import com.cn.lnrcc.mshop.entity.app.cust.applet.GetOrgInfoRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.GetOrgInfoResponseEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.GetOutletsInfoRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.GetOutletsInfoResponseEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.GetAdministOrgInfoRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.GetAdministOrgInfoResponseEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.GetCustOutletsInfoRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.GetCustOutletsInfoResponseEntity;

/**
 * @金信微金融客户小程序机构管理服务类
 * @author 包洪利
 */
@RestController
@RequestMapping(value = "/app/cust/applet")
public class MshopCustAppletOrgMngServerController extends BaseMshopController {

	private final static Logger logger = LoggerFactory.getLogger(MshopCustAppletOrgMngServerController.class);

	/** 金信微金融对接客户小程序模块参数配置类 */
	@Autowired
	private AppCustAppletConfig appCustAppletConfig;

	/** Redis缓存操作类 */
	@Reference(timeout = 120000)
	private CacheInterface cacheInterface;

    /**
     * @查询客户实时排队信息
     * @param request
     * @param resp
     */
    @RequestMapping(value = "/getOrgInfo/", method = RequestMethod.POST)
    public void getOrgInfo(HttpServletRequest request, HttpServletResponse resp) {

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
            GetOrgInfoRequestEntity getOrgInfoRequestEntity = GetOrgInfoRequestEntity.getGetOrgInfoRequestEntity(appCustAppletConfig.getAppKey(), reqMap);

            // 应答报文
            GetOrgInfoResponseEntity getOrgInfoResponseEntity = new GetOrgInfoResponseEntity();

            // 校验请求重复
            if (cacheInterface.checkToken(getOrgInfoRequestEntity.getNonceStr())) {
                logger.info(MessageConst.RETURN_MSG_0000000003);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000003);
                return;
            }

            // 请求报文是否合法校验
            if (!appCustAppletConfig.getMchntNo().equals(getOrgInfoRequestEntity.getMchntNo())) {
                logger.info(MessageConst.RETURN_MSG_1000000023);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_1000000023);
                return;
            }

            // 请求报文非空字段校验
            if (!getOrgInfoRequestEntity.checkIsEmpty()) {
                logger.info(getOrgInfoRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000006, getOrgInfoResponseEntity.getGetOrgInfoResponseEntityMap());
                return;
            }

            // 摘要
            if (!getOrgInfoRequestEntity.checkDigest()) {
                logger.info(MessageConst.RETURN_MSG_0000000008);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000008, getOrgInfoResponseEntity.getGetOrgInfoResponseEntityMap());
                return;
            }

            // 规定最大长度的字段
            if (!getOrgInfoRequestEntity.checkOverBit()) {
                logger.info(getOrgInfoRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000009, getOrgInfoResponseEntity.getGetOrgInfoResponseEntityMap());
                return;
            }

            getOrgInfoResponseEntity.setErrorCode(MessageConst.RETURN_CODE_0);
            getOrgInfoResponseEntity.setErrorMsg("校验成功，业务功能未开通");
            // 随机字符串
            getOrgInfoResponseEntity.setNonceStr(getOrgInfoRequestEntity.getNonceStr());
            logger.info(getOrgInfoResponseEntity.getErrorMsg());
            super.responseCommitSuccess(resp, request, getOrgInfoResponseEntity.getGetOrgInfoResponseEntityMap());
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000001);
        }
    }

    /**
     * @获取网点信息
     * @param request
     * @param resp
     */
    @RequestMapping(value = "/getOutletsInfo/", method = RequestMethod.POST)
    public void getOutletsInfo(HttpServletRequest request, HttpServletResponse resp) {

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
            GetOutletsInfoRequestEntity getOutletsInfoRequestEntity = GetOutletsInfoRequestEntity.getGetOutletsInfoRequestEntity(appCustAppletConfig.getAppKey(), reqMap);

            // 应答报文
            GetOutletsInfoResponseEntity getOutletsInfoResponseEntity = new GetOutletsInfoResponseEntity();

            // 校验请求重复
            if (cacheInterface.checkToken(getOutletsInfoRequestEntity.getNonceStr())) {
                logger.info(MessageConst.RETURN_MSG_0000000003);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000003);
                return;
            }

            // 请求报文是否合法校验
            if (!appCustAppletConfig.getMchntNo().equals(getOutletsInfoRequestEntity.getMchntNo())) {
                logger.info(MessageConst.RETURN_MSG_1000000023);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_1000000023);
                return;
            }

            // 请求报文非空字段校验
            if (!getOutletsInfoRequestEntity.checkIsEmpty()) {
                logger.info(getOutletsInfoRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000006, getOutletsInfoResponseEntity.getGetOutletsInfoResponseEntityMap());
                return;
            }

            // 摘要
            if (!getOutletsInfoRequestEntity.checkDigest()) {
                logger.info(MessageConst.RETURN_MSG_0000000008);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000008, getOutletsInfoResponseEntity.getGetOutletsInfoResponseEntityMap());
                return;
            }

            // 规定最大长度的字段
            if (!getOutletsInfoRequestEntity.checkOverBit()) {
                logger.info(getOutletsInfoRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000009, getOutletsInfoResponseEntity.getGetOutletsInfoResponseEntityMap());
                return;
            }

            getOutletsInfoResponseEntity.setErrorCode(MessageConst.RETURN_CODE_0);
            getOutletsInfoResponseEntity.setErrorMsg("校验成功，业务功能未开通");
            // 随机字符串
            getOutletsInfoResponseEntity.setNonceStr(getOutletsInfoRequestEntity.getNonceStr());
            logger.info(getOutletsInfoResponseEntity.getErrorMsg());
            super.responseCommitSuccess(resp, request, getOutletsInfoResponseEntity.getGetOutletsInfoResponseEntityMap());
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000001);
        }
    }

    /**
     * @获取行政区机构信息
     * @param request
     * @param resp
     */
    @RequestMapping(value = "/getAdministOrgInfo/", method = RequestMethod.POST)
    public void getAdministOrgInfo(HttpServletRequest request, HttpServletResponse resp) {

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
            GetAdministOrgInfoRequestEntity getAdministOrgInfoRequestEntity = GetAdministOrgInfoRequestEntity.getGetAdministOrgInfoRequestEntity(appCustAppletConfig.getAppKey(), reqMap);

            // 应答报文
            GetAdministOrgInfoResponseEntity getAdministOrgInfoResponseEntity = new GetAdministOrgInfoResponseEntity();

            // 校验请求重复
            if (cacheInterface.checkToken(getAdministOrgInfoRequestEntity.getNonceStr())) {
                logger.info(MessageConst.RETURN_MSG_0000000003);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000003);
                return;
            }

            // 请求报文是否合法校验
            if (!appCustAppletConfig.getMchntNo().equals(getAdministOrgInfoRequestEntity.getMchntNo())) {
                logger.info(MessageConst.RETURN_MSG_1000000023);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_1000000023);
                return;
            }

            // 请求报文非空字段校验
            if (!getAdministOrgInfoRequestEntity.checkIsEmpty()) {
                logger.info(getAdministOrgInfoRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000006, getAdministOrgInfoResponseEntity.getGetAdministOrgInfoResponseEntityMap());
                return;
            }

            // 摘要
            if (!getAdministOrgInfoRequestEntity.checkDigest()) {
                logger.info(MessageConst.RETURN_MSG_0000000008);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000008, getAdministOrgInfoResponseEntity.getGetAdministOrgInfoResponseEntityMap());
                return;
            }

            // 规定最大长度的字段
            if (!getAdministOrgInfoRequestEntity.checkOverBit()) {
                logger.info(getAdministOrgInfoRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000009, getAdministOrgInfoResponseEntity.getGetAdministOrgInfoResponseEntityMap());
                return;
            }

            getAdministOrgInfoResponseEntity.setErrorCode(MessageConst.RETURN_CODE_0);
            getAdministOrgInfoResponseEntity.setErrorMsg("校验成功，业务功能未开通");
            // 随机字符串
            getAdministOrgInfoResponseEntity.setNonceStr(getAdministOrgInfoRequestEntity.getNonceStr());
            logger.info(getAdministOrgInfoResponseEntity.getErrorMsg());
            super.responseCommitSuccess(resp, request, getAdministOrgInfoResponseEntity.getGetAdministOrgInfoResponseEntityMap());
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000001);
        }
    }

    /**
     * @获取客户网点信息
     * @param request
     * @param resp
     */
    @RequestMapping(value = "/getCustOutletsInfo/", method = RequestMethod.POST)
    public void getCustOutletsInfo(HttpServletRequest request, HttpServletResponse resp) {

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
            GetCustOutletsInfoRequestEntity getCustOutletsInfoRequestEntity = GetCustOutletsInfoRequestEntity.getGetCustOutletsInfoRequestEntity(appCustAppletConfig.getAppKey(), reqMap);

            // 应答报文
            GetCustOutletsInfoResponseEntity getCustOutletsInfoResponseEntity = new GetCustOutletsInfoResponseEntity();

            // 校验请求重复
            if (cacheInterface.checkToken(getCustOutletsInfoRequestEntity.getNonceStr())) {
                logger.info(MessageConst.RETURN_MSG_0000000003);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000003);
                return;
            }

            // 请求报文是否合法校验
            if (!appCustAppletConfig.getMchntNo().equals(getCustOutletsInfoRequestEntity.getMchntNo())) {
                logger.info(MessageConst.RETURN_MSG_1000000023);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_1000000023);
                return;
            }

            // 请求报文非空字段校验
            if (!getCustOutletsInfoRequestEntity.checkIsEmpty()) {
                logger.info(getCustOutletsInfoRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000006, getCustOutletsInfoResponseEntity.getGetCustOutletsInfoResponseEntityMap());
                return;
            }

            // 摘要
            if (!getCustOutletsInfoRequestEntity.checkDigest()) {
                logger.info(MessageConst.RETURN_MSG_0000000008);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000008, getCustOutletsInfoResponseEntity.getGetCustOutletsInfoResponseEntityMap());
                return;
            }

            // 规定最大长度的字段
            if (!getCustOutletsInfoRequestEntity.checkOverBit()) {
                logger.info(getCustOutletsInfoRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000009, getCustOutletsInfoResponseEntity.getGetCustOutletsInfoResponseEntityMap());
                return;
            }

            getCustOutletsInfoResponseEntity.setErrorCode(MessageConst.RETURN_CODE_0);
            getCustOutletsInfoResponseEntity.setErrorMsg("校验成功，业务功能未开通");
            // 随机字符串
            getCustOutletsInfoResponseEntity.setNonceStr(getCustOutletsInfoRequestEntity.getNonceStr());
            logger.info(getCustOutletsInfoResponseEntity.getErrorMsg());
            super.responseCommitSuccess(resp, request, getCustOutletsInfoResponseEntity.getGetCustOutletsInfoResponseEntityMap());
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000001);
        }
    }

}
