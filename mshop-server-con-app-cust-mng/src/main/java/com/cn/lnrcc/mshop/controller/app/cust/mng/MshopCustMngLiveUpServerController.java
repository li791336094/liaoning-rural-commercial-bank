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

import com.cn.lnrcc.framework.controller.BaseMshopController;
import com.cn.lnrcc.mshop.common.MessageConst;
import com.cn.lnrcc.mshop.config.AppCustMngConfig;
import com.cn.lnrcc.mshop.dba.mobile.MshopDbaMobileLiveUpMngSelectInterface;
import com.cn.lnrcc.mshop.plug.redis.CacheInterface;
import com.cn.lnrcc.mshop.service.comprs.mng.MshopComprsMngLiveUpMngInterface;
import com.cn.lnrcc.mshop.entity.app.cust.mng.CustMngRtimeCallNoRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.mng.CustMngRtimeCallNoResponseEntity;
import com.cn.lnrcc.mshop.entity.app.cust.mng.QueryCustMngCallNoListRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.mng.QueryCustMngCallNoListResponseEntity;
import com.cn.lnrcc.mshop.entity.app.cust.mng.QueryCustRtimeLiveUpInfoRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.mng.QueryCustRtimeLiveUpInfoResponseEntity;

/**
 * @金信微金融客户经理排队管理服务类
 * @author 包洪利
 */
@RestController
@RequestMapping(value = "/app/cust/mng/liveup")
public class MshopCustMngLiveUpServerController extends BaseMshopController {

	private final static Logger logger = LoggerFactory.getLogger(MshopCustMngLiveUpServerController.class);

	/** 金信微金融对接客户经理小程序模块参数配置类 */
	@Autowired
	private AppCustMngConfig appCustMngConfig;

	/** Redis缓存操作类 */
	@Reference(timeout = 120000)
	private CacheInterface cacheInterface;

	/** 金信微金融综合管理排队管理服务接口 */
	@Reference(timeout = 120000)
	private MshopComprsMngLiveUpMngInterface mshopComprsMngLiveUpMngInterface;

    /** 金信微金融数据层手机端排队管理接口 */
    @Reference(timeout = 120000)
    private MshopDbaMobileLiveUpMngSelectInterface mshopDbaMobileLiveUpMngSelectInterface;

    /**
     * @客户经理实时代叫号
     * @param request
     * @param resp
     */
    @RequestMapping(value = "/custMngRtimeCallNo/", method = RequestMethod.POST)
    public void custMngRtimeCallNo(HttpServletRequest request, HttpServletResponse resp) {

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
            CustMngRtimeCallNoRequestEntity custMngRtimeCallNoRequestEntity = CustMngRtimeCallNoRequestEntity.getCustMngRtimeCallNoRequestEntity(appCustMngConfig.getAppPriKey(), reqMap);

            // 应答报文
            CustMngRtimeCallNoResponseEntity custMngRtimeCallNoResponseEntity = new CustMngRtimeCallNoResponseEntity();

            // 校验请求重复
            if (cacheInterface.checkToken(custMngRtimeCallNoRequestEntity.getNonceStr())) {
                logger.info(MessageConst.RETURN_MSG_0000000003);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000003);
                return;
            }

            // 请求报文非空字段校验
            if (!custMngRtimeCallNoRequestEntity.checkIsEmpty()) {
                logger.info(custMngRtimeCallNoRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000006, custMngRtimeCallNoResponseEntity.getCustMngRtimeCallNoResponseEntityMap());
                return;
            }

            // 规定最大长度的字段
            if (!custMngRtimeCallNoRequestEntity.checkOverBit()) {
                logger.info(custMngRtimeCallNoRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000009, custMngRtimeCallNoResponseEntity.getCustMngRtimeCallNoResponseEntityMap());
                return;
            }

            Map<String, Object> mpCustMngRtimeCallNoRequestEntityBody = custMngRtimeCallNoRequestEntity.getCustMngRtimeCallNoRequestEntityBodyMap();
            mpCustMngRtimeCallNoRequestEntityBody.put("appId", appCustMngConfig.getAppId());

            custMngRtimeCallNoResponseEntity.setCustMngRtimeCallNoResponseEntityBodyMap(
            		mshopComprsMngLiveUpMngInterface.custMngRtimeLiveUpTakenm(mpCustMngRtimeCallNoRequestEntityBody));
            
            // 随机字符串
            custMngRtimeCallNoResponseEntity.setNonceStr(custMngRtimeCallNoRequestEntity.getNonceStr());
            logger.info(custMngRtimeCallNoResponseEntity.getErrorMsg());
            super.responseCommitSuccess(resp, request, custMngRtimeCallNoResponseEntity.getCustMngRtimeCallNoResponseEntityMap());
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000001);
        }
    }

    /**
     * @查询客户经理代叫号列表
     * @param request
     * @param resp
     */
    @RequestMapping(value = "/queryCustMngCallNoList/", method = RequestMethod.POST)
    public void queryCustMngCallNoList(HttpServletRequest request, HttpServletResponse resp) {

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
            QueryCustMngCallNoListRequestEntity queryCustMngCallNoListRequestEntity = QueryCustMngCallNoListRequestEntity.getQueryCustMngCallNoListRequestEntity(appCustMngConfig.getAppPriKey(), reqMap);

            // 应答报文
            QueryCustMngCallNoListResponseEntity queryCustMngCallNoListResponseEntity = new QueryCustMngCallNoListResponseEntity();

            // 校验请求重复
            if (cacheInterface.checkToken(queryCustMngCallNoListRequestEntity.getNonceStr())) {
                logger.info(MessageConst.RETURN_MSG_0000000003);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000003);
                return;
            }

            // 请求报文非空字段校验
            if (!queryCustMngCallNoListRequestEntity.checkIsEmpty()) {
                logger.info(queryCustMngCallNoListRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000006, queryCustMngCallNoListResponseEntity.getQueryCustMngCallNoListResponseEntityMap());
                return;
            }

            // 规定最大长度的字段
            if (!queryCustMngCallNoListRequestEntity.checkOverBit()) {
                logger.info(queryCustMngCallNoListRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000009, queryCustMngCallNoListResponseEntity.getQueryCustMngCallNoListResponseEntityMap());
                return;
            }

//            queryCustMngCallNoListResponseEntity.setQueryCustMngCallNoListResponseEntityBodyMap(
//            		mshopDbaMobileLiveUpMngSelectInterface.getRtimeLiveUpInfoList(queryCustMngCallNoListRequestEntity.getOrgNo(), queryCustMngCallNoListRequestEntity.getCustMngNo(), super.getDate(), null));
            queryCustMngCallNoListResponseEntity.setQueryCustMngCallNoListResponseEntityBodyMap(
            		mshopComprsMngLiveUpMngInterface.queryCustMngCallNoList(queryCustMngCallNoListRequestEntity.getQueryCustMngCallNoListRequestEntityBodyMap()));

            // 随机字符串
            queryCustMngCallNoListResponseEntity.setNonceStr(queryCustMngCallNoListRequestEntity.getNonceStr());
            logger.info(queryCustMngCallNoListResponseEntity.getErrorMsg());
            super.responseCommitSuccess(resp, request, queryCustMngCallNoListResponseEntity.getQueryCustMngCallNoListResponseEntityMap());
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000001);
        }
    }

    /**
     * @查询客户实时排队信息
     * @param request
     * @param resp
     */
    @RequestMapping(value = "/queryCustRtimeLiveUpInfo/", method = RequestMethod.POST)
    public void queryCustRtimeLiveUpInfo(HttpServletRequest request, HttpServletResponse resp) {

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
            QueryCustRtimeLiveUpInfoRequestEntity queryCustRtimeLiveUpInfoRequestEntity = QueryCustRtimeLiveUpInfoRequestEntity.getQueryCustRtimeLiveUpInfoRequestEntity(appCustMngConfig.getAppPriKey(), reqMap);

            // 应答报文
            QueryCustRtimeLiveUpInfoResponseEntity queryCustRtimeLiveUpInfoResponseEntity = new QueryCustRtimeLiveUpInfoResponseEntity();

            // 校验请求重复
            if (cacheInterface.checkToken(queryCustRtimeLiveUpInfoRequestEntity.getNonceStr())) {
                logger.info(MessageConst.RETURN_MSG_0000000003);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000003);
                return;
            }

            // 请求报文非空字段校验
            if (!queryCustRtimeLiveUpInfoRequestEntity.checkIsEmpty()) {
                logger.info(queryCustRtimeLiveUpInfoRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000006, queryCustRtimeLiveUpInfoResponseEntity.getQueryCustRtimeLiveUpInfoResponseEntityMap());
                return;
            }

            // 规定最大长度的字段
            if (!queryCustRtimeLiveUpInfoRequestEntity.checkOverBit()) {
                logger.info(queryCustRtimeLiveUpInfoRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000009, queryCustRtimeLiveUpInfoResponseEntity.getQueryCustRtimeLiveUpInfoResponseEntityMap());
                return;
            }

            Map<String, Object> mpQueryCustRtimeLiveUpInfoRequestEntityBody = queryCustRtimeLiveUpInfoRequestEntity.getQueryCustRtimeLiveUpInfoRequestEntityBodyMap();
            mpQueryCustRtimeLiveUpInfoRequestEntityBody.put("appId", appCustMngConfig.getAppId());

            queryCustRtimeLiveUpInfoResponseEntity.setQueryCustRtimeLiveUpInfoResponseEntityBodyMap(
            		mshopComprsMngLiveUpMngInterface.queryCustMngRtimeLiveUpInfo(mpQueryCustRtimeLiveUpInfoRequestEntityBody));
            
            // 随机字符串
            queryCustRtimeLiveUpInfoResponseEntity.setNonceStr(queryCustRtimeLiveUpInfoRequestEntity.getNonceStr());
            logger.info(queryCustRtimeLiveUpInfoResponseEntity.getErrorMsg());
            super.responseCommitSuccess(resp, request, queryCustRtimeLiveUpInfoResponseEntity.getQueryCustRtimeLiveUpInfoResponseEntityMap());
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000001);
        }
    }

}
