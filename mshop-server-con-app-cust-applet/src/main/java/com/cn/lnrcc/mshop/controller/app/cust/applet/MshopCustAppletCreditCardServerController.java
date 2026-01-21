package com.cn.lnrcc.mshop.controller.app.cust.applet;

import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.cn.lnrcc.mshop.dock.inside.directc.open.MshopDockInsideDirectcOpenQueryInterface;
import com.cn.lnrcc.mshop.dock.inside.directc.ylsj.MshopDockInsideDirectcCreditCardInterface;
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
import com.cn.lnrcc.mshop.entity.app.cust.applet.GetCreditCardAcctInfoRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.GetCreditCardAcctInfoResponseEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.GetCreditCardBillInfoRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.GetCreditCardBillInfoResponseEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.GetCreditCardBillDetailedListRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.GetCreditCardBillDetailedListResponseEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.GetCreditCardCustReserveInfoRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.GetCreditCardCustReserveInfoResponseEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.SendCreditCardReservePhoneVerCodeRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.SendCreditCardReservePhoneVerCodeResponseEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.CheckCreditCardCustIdentInfoRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.CheckCreditCardCustIdentInfoResponseEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.GetCreditCardApplySopListRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.GetCreditCardApplySopListResponseEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.GetCardhdCreditCardListRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.GetCardhdCreditCardListResponseEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.RtloCardhdCreditCardRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.RtloCardhdCreditCardResponseEntity;

/**
 * @金信微金融客户小程序信用卡服务类
 * @author 包洪利
 */
@RestController
@RequestMapping(value = "/app/cust/applet/credit/card")
public class MshopCustAppletCreditCardServerController extends BaseMshopController {

	private final static Logger logger = LoggerFactory.getLogger(MshopCustAppletCreditCardServerController.class);

	/** 金信微金融对接客户小程序模块参数配置类 */
	@Autowired
	private AppCustAppletConfig appCustAppletConfig;

	/** Redis缓存操作类 */
	@Reference(timeout = 120000)
	private CacheInterface cacheInterface;

    /** 金信微金融--对接服务层--内部直连--银联信用卡--查询--服务接口 */
    @Reference(timeout = 120000)
    private MshopDockInsideDirectcCreditCardInterface mshopDockInsideDirectcCreditCardInterface;

    @Reference(timeout = 120000)
    private MshopDockInsideDirectcOpenQueryInterface mshopDockInsideDirectcOpenQueryInterface;

    /**
     * @获取信用卡账户信息
     * @param request
     * @param resp
     */
    @RequestMapping(value = "/getCreditCardAcctInfo/", method = RequestMethod.POST)
    public void getCreditCardAcctInfo(HttpServletRequest request, HttpServletResponse resp) {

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
            GetCreditCardAcctInfoRequestEntity getCreditCardAcctInfoRequestEntity = GetCreditCardAcctInfoRequestEntity.getGetCreditCardAcctInfoRequestEntity(appCustAppletConfig.getAppKey(), reqMap);

            // 应答报文
            GetCreditCardAcctInfoResponseEntity getCreditCardAcctInfoResponseEntity = new GetCreditCardAcctInfoResponseEntity();

            // 校验请求重复
            if (cacheInterface.checkToken(getCreditCardAcctInfoRequestEntity.getNonceStr())) {
                logger.info(MessageConst.RETURN_MSG_0000000003);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000003);
                return;
            }

            // 请求报文是否合法校验
            if (!appCustAppletConfig.getMchntNo().equals(getCreditCardAcctInfoRequestEntity.getMchntNo())) {
                logger.info(MessageConst.RETURN_MSG_1000000023);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_1000000023);
                return;
            }

            // 请求报文非空字段校验
            if (!getCreditCardAcctInfoRequestEntity.checkIsEmpty()) {
                logger.info(getCreditCardAcctInfoRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000006, getCreditCardAcctInfoResponseEntity.getGetCreditCardAcctInfoResponseEntityMap());
                return;
            }

            // 摘要
            if (!getCreditCardAcctInfoRequestEntity.checkDigest()) {
                logger.info(MessageConst.RETURN_MSG_0000000008);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000008, getCreditCardAcctInfoResponseEntity.getGetCreditCardAcctInfoResponseEntityMap());
                return;
            }

            // 规定最大长度的字段
            if (!getCreditCardAcctInfoRequestEntity.checkOverBit()) {
                logger.info(getCreditCardAcctInfoRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000009, getCreditCardAcctInfoResponseEntity.getGetCreditCardAcctInfoResponseEntityMap());
                return;
            }
            // 涉密功能安全校验
            boolean bl = mshopDockInsideDirectcOpenQueryInterface.invsrFuncPayPassCheck(
                    getCreditCardAcctInfoRequestEntity.getMchntNo(),
                    getCreditCardAcctInfoRequestEntity.getCustTokenId(),
                    getCreditCardAcctInfoRequestEntity.getSecCheckIdent());
            if (!bl) {
                logger.info(MessageConst.RETURN_MSG_2000120006);
                // 状态码
                getCreditCardAcctInfoResponseEntity.setErrorCode(MessageConst.RETURN_CODE_4);
                // 错误信息
                getCreditCardAcctInfoResponseEntity.setErrorMsg(MessageConst.RETURN_MSG_2000120006);
                super.responseCommitCheck(resp, request, getCreditCardAcctInfoResponseEntity.getGetCreditCardAcctInfoResponseEntityMap());
                return;
            }
            // 调用接口获取卡交易明细
            getCreditCardAcctInfoResponseEntity.setGetCreditCardAcctInfoResponseEntityBodyMap(
                    mshopDockInsideDirectcCreditCardInterface.getCreditCardAcctInfo(getCreditCardAcctInfoRequestEntity.getGetCreditCardAcctInfoRequestEntityBodyMap()));
            // 随机字符串
            getCreditCardAcctInfoResponseEntity.setNonceStr(getCreditCardAcctInfoResponseEntity.getNonceStr());
            logger.info(getCreditCardAcctInfoResponseEntity.getErrorMsg());
            super.responseCommitSuccess(resp, request, getCreditCardAcctInfoResponseEntity.getGetCreditCardAcctInfoResponseEntityMap());
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000001);
        }
    }

    /**
     * @获取信用卡账单信息
     * @param request
     * @param resp
     */
    @RequestMapping(value = "/getCreditCardBillInfo/", method = RequestMethod.POST)
    public void getCreditCardBillInfo(HttpServletRequest request, HttpServletResponse resp) {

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
            GetCreditCardBillInfoRequestEntity getCreditCardBillInfoRequestEntity = GetCreditCardBillInfoRequestEntity.getGetCreditCardBillInfoRequestEntity(appCustAppletConfig.getAppKey(), reqMap);

            // 应答报文
            GetCreditCardBillInfoResponseEntity getCreditCardBillInfoResponseEntity = new GetCreditCardBillInfoResponseEntity();

            // 校验请求重复
            if (cacheInterface.checkToken(getCreditCardBillInfoRequestEntity.getNonceStr())) {
                logger.info(MessageConst.RETURN_MSG_0000000003);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000003);
                return;
            }

            // 请求报文是否合法校验
            if (!appCustAppletConfig.getMchntNo().equals(getCreditCardBillInfoRequestEntity.getMchntNo())) {
                logger.info(MessageConst.RETURN_MSG_1000000023);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_1000000023);
                return;
            }

            // 请求报文非空字段校验
            if (!getCreditCardBillInfoRequestEntity.checkIsEmpty()) {
                logger.info(getCreditCardBillInfoRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000006, getCreditCardBillInfoResponseEntity.getGetCreditCardBillInfoResponseEntityMap());
                return;
            }

            // 摘要
            if (!getCreditCardBillInfoRequestEntity.checkDigest()) {
                logger.info(MessageConst.RETURN_MSG_0000000008);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000008, getCreditCardBillInfoResponseEntity.getGetCreditCardBillInfoResponseEntityMap());
                return;
            }

            // 规定最大长度的字段
            if (!getCreditCardBillInfoRequestEntity.checkOverBit()) {
                logger.info(getCreditCardBillInfoRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000009, getCreditCardBillInfoResponseEntity.getGetCreditCardBillInfoResponseEntityMap());
                return;
            }
            // 涉密功能安全校验
            boolean bl = mshopDockInsideDirectcOpenQueryInterface.invsrFuncPayPassCheck(
                    getCreditCardBillInfoRequestEntity.getMchntNo(),
                    getCreditCardBillInfoRequestEntity.getCustTokenId(),
                    getCreditCardBillInfoRequestEntity.getSecCheckIdent());
            if (!bl) {
                logger.info(MessageConst.RETURN_MSG_2000120006);
                // 状态码
                getCreditCardBillInfoResponseEntity.setErrorCode(MessageConst.RETURN_CODE_4);
                // 错误信息
                getCreditCardBillInfoResponseEntity.setErrorMsg(MessageConst.RETURN_MSG_2000120006);
                super.responseCommitCheck(resp, request, getCreditCardBillInfoResponseEntity.getGetCreditCardBillInfoResponseEntityMap());
                return;
            }
            // 调用接口获取卡交易明细
            getCreditCardBillInfoResponseEntity.setGetCreditCardBillInfoResponseEntityBodyMap(
                    mshopDockInsideDirectcCreditCardInterface.getCreditCardHistoryBillInfo(getCreditCardBillInfoRequestEntity.getGetCreditCardBillInfoRequestEntityBodyMap()));
            // 随机字符串
            getCreditCardBillInfoResponseEntity.setNonceStr(getCreditCardBillInfoRequestEntity.getNonceStr());
            logger.info(getCreditCardBillInfoResponseEntity.getErrorMsg());
            super.responseCommitSuccess(resp, request, getCreditCardBillInfoResponseEntity.getGetCreditCardBillInfoResponseEntityMap());
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000001);
        }
    }

    /**
     * @获取信用卡账单明细列表
     * @param request
     * @param resp
     */
    @RequestMapping(value = "/getCreditCardBillDetailedList/", method = RequestMethod.POST)
    public void getCreditCardBillDetailedList(HttpServletRequest request, HttpServletResponse resp) {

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
            GetCreditCardBillDetailedListRequestEntity getCreditCardBillDetailedListRequestEntity = GetCreditCardBillDetailedListRequestEntity.getGetCreditCardBillDetailedListRequestEntity(appCustAppletConfig.getAppKey(), reqMap);

            // 应答报文
            GetCreditCardBillDetailedListResponseEntity getCreditCardBillDetailedListResponseEntity = new GetCreditCardBillDetailedListResponseEntity();

            // 校验请求重复
            if (cacheInterface.checkToken(getCreditCardBillDetailedListRequestEntity.getNonceStr())) {
                logger.info(MessageConst.RETURN_MSG_0000000003);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000003);
                return;
            }

            // 请求报文是否合法校验
            if (!appCustAppletConfig.getMchntNo().equals(getCreditCardBillDetailedListRequestEntity.getMchntNo())) {
                logger.info(MessageConst.RETURN_MSG_1000000023);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_1000000023);
                return;
            }

            // 请求报文非空字段校验
            if (!getCreditCardBillDetailedListRequestEntity.checkIsEmpty()) {
                logger.info(getCreditCardBillDetailedListRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000006, getCreditCardBillDetailedListResponseEntity.getGetCreditCardBillDetailedListResponseEntityMap());
                return;
            }

            // 摘要
            if (!getCreditCardBillDetailedListRequestEntity.checkDigest()) {
                logger.info(MessageConst.RETURN_MSG_0000000008);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000008, getCreditCardBillDetailedListResponseEntity.getGetCreditCardBillDetailedListResponseEntityMap());
                return;
            }

            // 规定最大长度的字段
            if (!getCreditCardBillDetailedListRequestEntity.checkOverBit()) {
                logger.info(getCreditCardBillDetailedListRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000009, getCreditCardBillDetailedListResponseEntity.getGetCreditCardBillDetailedListResponseEntityMap());
                return;
            }
            if (!"1".equals(getCreditCardBillDetailedListRequestEntity.getPagingMark())){
                // 涉密功能安全校验
                boolean bl = mshopDockInsideDirectcOpenQueryInterface.invsrFuncPayPassCheck(
                        getCreditCardBillDetailedListRequestEntity.getMchntNo(),
                        getCreditCardBillDetailedListRequestEntity.getCustTokenId(),
                        getCreditCardBillDetailedListRequestEntity.getSecCheckIdent());
                if (!bl) {
                    logger.info(MessageConst.RETURN_MSG_2000120006);
                    // 状态码
                    getCreditCardBillDetailedListResponseEntity.setErrorCode(MessageConst.RETURN_CODE_4);
                    // 错误信息
                    getCreditCardBillDetailedListResponseEntity.setErrorMsg(MessageConst.RETURN_MSG_2000120006);
                    super.responseCommitCheck(resp, request, getCreditCardBillDetailedListResponseEntity.getGetCreditCardBillDetailedListResponseEntityMap());
                    return;
                }
            }
            // 调用接口获取账单明细列表
            getCreditCardBillDetailedListResponseEntity.setGetCreditCardBillDetailedListResponseEntityBodyMap(
                    mshopDockInsideDirectcCreditCardInterface.getCreditCardHistoryBillDetailedList(getCreditCardBillDetailedListRequestEntity.getGetCreditCardBillDetailedListRequestEntityBodyMap()));
            // 随机字符串
            getCreditCardBillDetailedListResponseEntity.setNonceStr(getCreditCardBillDetailedListRequestEntity.getNonceStr());
            logger.info(getCreditCardBillDetailedListResponseEntity.getErrorMsg());
            super.responseCommitSuccess(resp, request, getCreditCardBillDetailedListResponseEntity.getGetCreditCardBillDetailedListResponseEntityMap());
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000001);
        }
    }

}
