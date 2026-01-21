package com.cn.lnrcc.mshop.controller.app.cust.applet;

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

import com.cn.lnrcc.framework.controller.BaseMshopController;
import com.cn.lnrcc.mshop.common.MessageConst;
import com.cn.lnrcc.mshop.common.RedisKeyConst;
import com.cn.lnrcc.mshop.config.AppCustAppletConfig;
import com.cn.lnrcc.mshop.dock.esb.bss.MshopDockEsbBSSC0220021Interface;
import com.cn.lnrcc.mshop.dock.esb.bss.MshopDockEsbBSSC0230019Interface;
import com.cn.lnrcc.mshop.dock.esb.entity.bss.MshopDockEsbBSSC022002102ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.bss.MshopDockEsbBSSC022002102RespEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.bss.MshopDockEsbBSSC023001902ListRespEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.bss.MshopDockEsbBSSC023001902ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.bss.MshopDockEsbBSSC023001902RespEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.cbs.MshopDockEsbCBSS013000602ReqEntity;
import com.cn.lnrcc.mshop.dock.inside.directc.open.MshopDockInsideDirectcOpenQueryInterface;
import com.cn.lnrcc.mshop.plug.redis.CacheInterface;
import com.cn.lnrcc.mshop.service.comprs.mng.MshopComprsMngLiveUpMngInterface;
import com.cn.lnrcc.mshop.entity.app.cust.applet.CannelSubsRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.CannelSubsResponseEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.CustRtimeLiveUpTakenmRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.CustRtimeLiveUpTakenmResponseEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.MsgVerCodeSubsRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.MsgVerCodeSubsResponseEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.MsgVerCodeSubsVerRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.MsgVerCodeSubsVerResponseEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.ORCDistSubsRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.ORCDistSubsResponseEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.QueryCustRtimeLiveUpInfoRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.QueryCustRtimeLiveUpInfoResponseEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.QuerySubsInfoRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.QuerySubsInfoResponseEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.SubsNoRevLiveUpNoRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.SubsNoRevLiveUpNoResponseEntity;

/**
 * @金信微金融客户小程序排队管理服务类
 * @author 包洪利
 */
@RestController
@RequestMapping(value = "/app/cust/applet/liveup")
public class MshopCustAppletLiveUpMngServerController extends BaseMshopController {

	private final static Logger logger = LoggerFactory.getLogger(MshopCustAppletLiveUpMngServerController.class);

	/** 金信微金融对接客户小程序模块参数配置类 */
	@Autowired
	private AppCustAppletConfig appCustAppletConfig;

	/** Redis缓存操作类 */
	@Reference(timeout = 120000)
	private CacheInterface cacheInterface;

	/** 金信微金融综合管理排队管理服务接口 */
	@Reference(timeout = 120000)
	private MshopComprsMngLiveUpMngInterface mshopComprsMngLiveUpMngInterface;

    /** 金信微金融--对接层--ESB代理--智能厅堂系统--预约信息查询--服务接口 */
    @Reference(timeout = 120000)
    private MshopDockEsbBSSC0230019Interface mshopDockEsbBSSC0230019Interface;

    /** 金信微金融--对接层--ESB代理--智能厅堂系统--预约信息维护--服务接口 */
    @Reference(timeout = 120000)
    private MshopDockEsbBSSC0220021Interface mshopDockEsbBSSC0220021Interface;
    
    /** 金信微金融--对接服务层--内部直连--开放平台--查询--服务接口 */
    @Reference(timeout = 120000)
    private MshopDockInsideDirectcOpenQueryInterface mshopDockInsideDirectcOpenQueryInterface;

    /**
     * @客户实时排队取号
     * @param request
     * @param resp
     */
    @RequestMapping(value = "/custRtimeLiveUpTakenm/", method = RequestMethod.POST)
    public void custRtimeLiveUpTakenm(HttpServletRequest request, HttpServletResponse resp) {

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
            CustRtimeLiveUpTakenmRequestEntity custRtimeLiveUpTakenmRequestEntity = CustRtimeLiveUpTakenmRequestEntity.getCustRtimeLiveUpTakenmRequestEntity(appCustAppletConfig.getAppKey(), reqMap);

            // 应答报文
            CustRtimeLiveUpTakenmResponseEntity custRtimeLiveUpTakenmResponseEntity = new CustRtimeLiveUpTakenmResponseEntity();

            // 校验请求重复
            if (cacheInterface.checkToken(custRtimeLiveUpTakenmRequestEntity.getNonceStr())) {
                logger.info(MessageConst.RETURN_MSG_0000000003);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000003);
                return;
            }

            // 请求报文是否合法校验
            if (!appCustAppletConfig.getMchntNo().equals(custRtimeLiveUpTakenmRequestEntity.getMchntNo())) {
                logger.info(MessageConst.RETURN_MSG_1000000023);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_1000000023);
                return;
            }

            // 请求报文非空字段校验
            if (!custRtimeLiveUpTakenmRequestEntity.checkIsEmpty()) {
                logger.info(custRtimeLiveUpTakenmRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000006, custRtimeLiveUpTakenmResponseEntity.getCustRtimeLiveUpTakenmResponseEntityMap());
                return;
            }

            // 摘要
            if (!custRtimeLiveUpTakenmRequestEntity.checkDigest()) {
                logger.info(MessageConst.RETURN_MSG_0000000008);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000008, custRtimeLiveUpTakenmResponseEntity.getCustRtimeLiveUpTakenmResponseEntityMap());
                return;
            }

            // 规定最大长度的字段
            if (!custRtimeLiveUpTakenmRequestEntity.checkOverBit()) {
                logger.info(custRtimeLiveUpTakenmRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000009, custRtimeLiveUpTakenmResponseEntity.getCustRtimeLiveUpTakenmResponseEntityMap());
                return;
            }
            
            Map<String, Object> mpCustRtimeLiveUpTakenmRequestEntityBody = custRtimeLiveUpTakenmRequestEntity.getCustRtimeLiveUpTakenmRequestEntityBodyMap();
            mpCustRtimeLiveUpTakenmRequestEntityBody.put("appId", appCustAppletConfig.getAppId());

            custRtimeLiveUpTakenmResponseEntity.setCustRtimeLiveUpTakenmResponseEntityBodyMap(
            		mshopComprsMngLiveUpMngInterface.custRtimeLiveUpTakenm(mpCustRtimeLiveUpTakenmRequestEntityBody));
            
            // 随机字符串
            custRtimeLiveUpTakenmResponseEntity.setNonceStr(custRtimeLiveUpTakenmRequestEntity.getNonceStr());
            logger.info(custRtimeLiveUpTakenmResponseEntity.getErrorMsg());
            super.responseCommitSuccess(resp, request, custRtimeLiveUpTakenmResponseEntity.getCustRtimeLiveUpTakenmResponseEntityMap());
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
            QueryCustRtimeLiveUpInfoRequestEntity queryCustRtimeLiveUpInfoRequestEntity = QueryCustRtimeLiveUpInfoRequestEntity.getQueryCustRtimeLiveUpInfoRequestEntity(appCustAppletConfig.getAppKey(), reqMap);

            // 应答报文
            QueryCustRtimeLiveUpInfoResponseEntity queryCustRtimeLiveUpInfoResponseEntity = new QueryCustRtimeLiveUpInfoResponseEntity();

            // 校验请求重复
            if (cacheInterface.checkToken(queryCustRtimeLiveUpInfoRequestEntity.getNonceStr())) {
                logger.info(MessageConst.RETURN_MSG_0000000003);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000003);
                return;
            }

            // 请求报文是否合法校验
            if (!appCustAppletConfig.getMchntNo().equals(queryCustRtimeLiveUpInfoRequestEntity.getMchntNo())) {
                logger.info(MessageConst.RETURN_MSG_1000000023);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_1000000023);
                return;
            }

            // 请求报文非空字段校验
            if (!queryCustRtimeLiveUpInfoRequestEntity.checkIsEmpty()) {
                logger.info(queryCustRtimeLiveUpInfoRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000006, queryCustRtimeLiveUpInfoResponseEntity.getQueryCustRtimeLiveUpInfoResponseEntityMap());
                return;
            }

            // 摘要
            if (!queryCustRtimeLiveUpInfoRequestEntity.checkDigest()) {
                logger.info(MessageConst.RETURN_MSG_0000000008);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000008, queryCustRtimeLiveUpInfoResponseEntity.getQueryCustRtimeLiveUpInfoResponseEntityMap());
                return;
            }

            // 规定最大长度的字段
            if (!queryCustRtimeLiveUpInfoRequestEntity.checkOverBit()) {
                logger.info(queryCustRtimeLiveUpInfoRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000009, queryCustRtimeLiveUpInfoResponseEntity.getQueryCustRtimeLiveUpInfoResponseEntityMap());
                return;
            }
            
            Map<String, Object> mpQueryCustRtimeLiveUpInfoRequestEntityBody = queryCustRtimeLiveUpInfoRequestEntity.getQueryCustRtimeLiveUpInfoRequestEntityBodyMap();
            mpQueryCustRtimeLiveUpInfoRequestEntityBody.put("appId", appCustAppletConfig.getAppId());
            queryCustRtimeLiveUpInfoResponseEntity.setQueryCustRtimeLiveUpInfoResponseEntityBodyMap(
            		mshopComprsMngLiveUpMngInterface.queryCustRtimeLiveUpInfo(mpQueryCustRtimeLiveUpInfoRequestEntityBody));
            
            // 随机字符串
            queryCustRtimeLiveUpInfoResponseEntity.setNonceStr(queryCustRtimeLiveUpInfoRequestEntity.getNonceStr());
            logger.info(queryCustRtimeLiveUpInfoResponseEntity.getErrorMsg());
            super.responseCommitSuccess(resp, request, queryCustRtimeLiveUpInfoResponseEntity.getQueryCustRtimeLiveUpInfoResponseEntityMap());
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000001);
        }
    }

    /**
     * @预约号转排队号
     * @param request
     * @param resp
     */
    @RequestMapping(value = "/subsNoRevLiveUpNo/", method = RequestMethod.POST)
    public void subsNoRevLiveUpNo(HttpServletRequest request, HttpServletResponse resp) {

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
            SubsNoRevLiveUpNoRequestEntity subsNoRevLiveUpNoRequestEntity = SubsNoRevLiveUpNoRequestEntity.getSubsNoRevLiveUpNoRequestEntity(appCustAppletConfig.getAppKey(), reqMap);

            // 应答报文
            SubsNoRevLiveUpNoResponseEntity subsNoRevLiveUpNoResponseEntity = new SubsNoRevLiveUpNoResponseEntity();

            // 校验请求重复
            if (cacheInterface.checkToken(subsNoRevLiveUpNoRequestEntity.getNonceStr())) {
                logger.info(MessageConst.RETURN_MSG_0000000003);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000003);
                return;
            }

            // 请求报文是否合法校验
            if (!appCustAppletConfig.getMchntNo().equals(subsNoRevLiveUpNoRequestEntity.getMchntNo())) {
                logger.info(MessageConst.RETURN_MSG_1000000023);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_1000000023);
                return;
            }

            // 请求报文非空字段校验
            if (!subsNoRevLiveUpNoRequestEntity.checkIsEmpty()) {
                logger.info(subsNoRevLiveUpNoRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000006, subsNoRevLiveUpNoResponseEntity.getSubsNoRevLiveUpNoResponseEntityMap());
                return;
            }

            // 摘要
            if (!subsNoRevLiveUpNoRequestEntity.checkDigest()) {
                logger.info(MessageConst.RETURN_MSG_0000000008);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000008, subsNoRevLiveUpNoResponseEntity.getSubsNoRevLiveUpNoResponseEntityMap());
                return;
            }

            // 规定最大长度的字段
            if (!subsNoRevLiveUpNoRequestEntity.checkOverBit()) {
                logger.info(subsNoRevLiveUpNoRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000009, subsNoRevLiveUpNoResponseEntity.getSubsNoRevLiveUpNoResponseEntityMap());
                return;
            }
            
            Map<String, Object> mpSubsNoRevLiveUpNoRequestEntityBody = subsNoRevLiveUpNoRequestEntity.getSubsNoRevLiveUpNoRequestEntityBodyMap();
            mpSubsNoRevLiveUpNoRequestEntityBody.put("appId", appCustAppletConfig.getAppId());
            subsNoRevLiveUpNoResponseEntity.setSubsNoRevLiveUpNoResponseEntityBodyMap(
            		mshopComprsMngLiveUpMngInterface.subsNoRevLiveUpNo(mpSubsNoRevLiveUpNoRequestEntityBody));
            
            // 随机字符串
            subsNoRevLiveUpNoResponseEntity.setNonceStr(subsNoRevLiveUpNoRequestEntity.getNonceStr());
            logger.info(subsNoRevLiveUpNoResponseEntity.getErrorMsg());
            super.responseCommitSuccess(resp, request, subsNoRevLiveUpNoResponseEntity.getSubsNoRevLiveUpNoResponseEntityMap());
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000001);
        }
    }

    /**
     * @查询预约信息
     * @param request
     * @param resp
     */
    @RequestMapping(value = "/querySubsInfo/", method = RequestMethod.POST)
    public void querySubsInfo(HttpServletRequest request, HttpServletResponse resp) {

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
            QuerySubsInfoRequestEntity querySubsInfoRequestEntity = QuerySubsInfoRequestEntity.getQuerySubsInfoRequestEntity(appCustAppletConfig.getAppKey(), reqMap);

            // 应答报文
            QuerySubsInfoResponseEntity querySubsInfoResponseEntity = new QuerySubsInfoResponseEntity();

            // 校验请求重复
            if (cacheInterface.checkToken(querySubsInfoRequestEntity.getNonceStr())) {
                logger.info(MessageConst.RETURN_MSG_0000000003);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000003);
                return;
            }

            // 请求报文是否合法校验
            if (!appCustAppletConfig.getMchntNo().equals(querySubsInfoRequestEntity.getMchntNo())) {
                logger.info(MessageConst.RETURN_MSG_1000000023);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_1000000023);
                return;
            }

            // 请求报文非空字段校验
            if (!querySubsInfoRequestEntity.checkIsEmpty()) {
                logger.info(querySubsInfoRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000006, querySubsInfoResponseEntity.getQuerySubsInfoResponseEntityMap());
                return;
            }

            // 摘要
            if (!querySubsInfoRequestEntity.checkDigest()) {
                logger.info(MessageConst.RETURN_MSG_0000000008);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000008, querySubsInfoResponseEntity.getQuerySubsInfoResponseEntityMap());
                return;
            }

            // 规定最大长度的字段
            if (!querySubsInfoRequestEntity.checkOverBit()) {
                logger.info(querySubsInfoRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000009, querySubsInfoResponseEntity.getQuerySubsInfoResponseEntityMap());
                return;
            }
            
            Object obj = cacheInterface.get(RedisKeyConst.CON_APP_CUST_APPLET_SUBS_LIVEUP_KEY 
            		+ querySubsInfoRequestEntity.getMchntNo() + querySubsInfoRequestEntity.getCustTokenId());
            if (obj == null) {
                logger.info(MessageConst.RETURN_MSG_2000110015);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_2000110015, querySubsInfoResponseEntity.getQuerySubsInfoResponseEntityMap());
                return;
            }
            
            String phone = (String) obj;

    		// 判断核心机构是否是签到状态， 签到状态时允许实时取号
            MshopDockEsbBSSC023001902ReqEntity mshopDockEsbBSSC023001902ReqEntity = new MshopDockEsbBSSC023001902ReqEntity();
    		// 机构号
    		mshopDockEsbBSSC023001902ReqEntity.setReserveBrno(querySubsInfoRequestEntity.getOrgNo());
    		// 手机号
    		mshopDockEsbBSSC023001902ReqEntity.setReserveTel(phone);
    		// 预约日期
    		mshopDockEsbBSSC023001902ReqEntity.setReserveDate(querySubsInfoRequestEntity.getSubsDate());
    		// 证件类型
    		mshopDockEsbBSSC023001902ReqEntity.setReserveIdType(querySubsInfoRequestEntity.getCertType());
    		// 证件号码
    		mshopDockEsbBSSC023001902ReqEntity.setReserveCard(querySubsInfoRequestEntity.getCertNumber());
    		// 预约码
    		mshopDockEsbBSSC023001902ReqEntity.setReserveCode(querySubsInfoRequestEntity.getSubsCode());

            MshopDockEsbBSSC023001902RespEntity mshopDockEsbBSSC023001902RespEntity =
            		mshopDockEsbBSSC0230019Interface.call02ToNXYCR006(mshopDockEsbBSSC023001902ReqEntity);
            if (mshopDockEsbBSSC023001902RespEntity == null
        			|| !MessageConst.ESB_RSP_ST_S.equals(mshopDockEsbBSSC023001902RespEntity.getRspSt())) {
                logger.info(MessageConst.RETURN_MSG_2000000003 + mshopDockEsbBSSC023001902RespEntity.getRspMsg());
                querySubsInfoResponseEntity.setErrorCode(MessageConst.RETURN_CODE_2);
                querySubsInfoResponseEntity.setErrorMsg(MessageConst.RETURN_MSG_2000000003);
        	} else {
                querySubsInfoResponseEntity.setErrorCode(MessageConst.RETURN_CODE_0);
                querySubsInfoResponseEntity.setErrorMsg(MessageConst.RETURN_MSG_2000000001);
                if (mshopDockEsbBSSC023001902RespEntity.getLstMshopDockEsbBSSC023001902ListRespEntity() != null) {
                	for (MshopDockEsbBSSC023001902ListRespEntity mshopDockEsbBSSC023001902ListRespEntity 
                			: mshopDockEsbBSSC023001902RespEntity.getLstMshopDockEsbBSSC023001902ListRespEntity()) {
                        cacheInterface.hset(RedisKeyConst.CON_APP_CUST_APPLET_SUBS_LIVEUP_KEY 
                        		+ querySubsInfoRequestEntity.getMchntNo() + querySubsInfoRequestEntity.getCustTokenId()
                        		+ mshopDockEsbBSSC023001902ListRespEntity.getReserveTel(),
                        		mshopDockEsbBSSC023001902ListRespEntity.getReserveCode(),
                        		RedisKeyConst.CON_APP_CUST_APPLET_SUBS_LIVEUP_TIME_OUT);
                	}
                }
                querySubsInfoResponseEntity.setSubsInfoList(mshopDockEsbBSSC023001902RespEntity.getLstMshopDockEsbBSSC023001902ListRespEntity());
        	}
            // 随机字符串
            querySubsInfoResponseEntity.setNonceStr(querySubsInfoRequestEntity.getNonceStr());
            logger.info(querySubsInfoResponseEntity.getErrorMsg());
            super.responseCommitSuccess(resp, request, querySubsInfoResponseEntity.getQuerySubsInfoResponseEntityMap());
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000001);
        }
    }

    /**
     * @取消预约
     * @param request
     * @param resp
     */
    @RequestMapping(value = "/cannelSubs/", method = RequestMethod.POST)
    public void cannelSubs(HttpServletRequest request, HttpServletResponse resp) {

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
            CannelSubsRequestEntity cannelSubsRequestEntity = CannelSubsRequestEntity.getCannelSubsRequestEntity(appCustAppletConfig.getAppKey(), reqMap);

            // 应答报文
            CannelSubsResponseEntity cannelSubsResponseEntity = new CannelSubsResponseEntity();

            // 校验请求重复
            if (cacheInterface.checkToken(cannelSubsRequestEntity.getNonceStr())) {
                logger.info(MessageConst.RETURN_MSG_0000000003);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000003);
                return;
            }

            // 请求报文是否合法校验
            if (!appCustAppletConfig.getMchntNo().equals(cannelSubsRequestEntity.getMchntNo())) {
                logger.info(MessageConst.RETURN_MSG_1000000023);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_1000000023);
                return;
            }

            // 请求报文非空字段校验
            if (!cannelSubsRequestEntity.checkIsEmpty()) {
                logger.info(cannelSubsRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000006, cannelSubsResponseEntity.getCannelSubsResponseEntityMap());
                return;
            }

            // 摘要
            if (!cannelSubsRequestEntity.checkDigest()) {
                logger.info(MessageConst.RETURN_MSG_0000000008);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000008, cannelSubsResponseEntity.getCannelSubsResponseEntityMap());
                return;
            }

            // 规定最大长度的字段
            if (!cannelSubsRequestEntity.checkOverBit()) {
                logger.info(cannelSubsRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000009, cannelSubsResponseEntity.getCannelSubsResponseEntityMap());
                return;
            }
            
            Object obj = cacheInterface.hget(RedisKeyConst.CON_APP_CUST_APPLET_SUBS_LIVEUP_KEY 
            		+ cannelSubsRequestEntity.getMchntNo() + cannelSubsRequestEntity.getCustTokenId() + cannelSubsRequestEntity.getPhone(),
            		cannelSubsRequestEntity.getSubsCode());
            if (obj == null) {
                logger.info(MessageConst.RETURN_MSG_2000110015);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_2000110015, cannelSubsResponseEntity.getCannelSubsResponseEntityMap());
                return;
            }
            
    		// 判断核心机构是否是签到状态， 签到状态时允许实时取号
            MshopDockEsbBSSC022002102ReqEntity mshopDockEsbBSSC022002102ReqEntity = new MshopDockEsbBSSC022002102ReqEntity();
    		// 机构号
            mshopDockEsbBSSC022002102ReqEntity.setReserveBrno(cannelSubsRequestEntity.getOrgNo());
    		// 预约日期
    		mshopDockEsbBSSC022002102ReqEntity.setReserveDate(cannelSubsRequestEntity.getSubsDate());
    		// 预约码
    		mshopDockEsbBSSC022002102ReqEntity.setReserveCode(cannelSubsRequestEntity.getSubsCode());

    		MshopDockEsbBSSC022002102RespEntity mshopDockEsbBSSC022002102RespEntity =
            		mshopDockEsbBSSC0220021Interface.call02ToNXYCR007(mshopDockEsbBSSC022002102ReqEntity);
            if (mshopDockEsbBSSC022002102RespEntity == null
        			|| !MessageConst.ESB_RSP_ST_S.equals(mshopDockEsbBSSC022002102RespEntity.getRspSt())) {
                logger.info(MessageConst.RETURN_MSG_2000000006 + mshopDockEsbBSSC022002102RespEntity.getRspMsg());
                cannelSubsResponseEntity.setErrorCode(MessageConst.RETURN_CODE_2);
                cannelSubsResponseEntity.setErrorMsg(MessageConst.RETURN_MSG_2000000006);
        	} else {
        		cannelSubsResponseEntity.setErrorCode(MessageConst.RETURN_CODE_0);
                cannelSubsResponseEntity.setErrorMsg(MessageConst.RETURN_MSG_2000000004);
        	}

            // 随机字符串
            cannelSubsResponseEntity.setNonceStr(cannelSubsRequestEntity.getNonceStr());
            logger.info(cannelSubsResponseEntity.getErrorMsg());
            super.responseCommitSuccess(resp, request, cannelSubsResponseEntity.getCannelSubsResponseEntityMap());
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000001);
        }
    }

    /**
     * @ORC识别预约
     * @param request
     * @param resp
     */
    @RequestMapping(value = "/oRCDistSubs/", method = RequestMethod.POST)
    public void oRCDistSubs(HttpServletRequest request, HttpServletResponse resp) {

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
            ORCDistSubsRequestEntity oRCDistSubsRequestEntity = ORCDistSubsRequestEntity.getORCDistSubsRequestEntity(appCustAppletConfig.getAppKey(), reqMap);

            // 应答报文
            ORCDistSubsResponseEntity oRCDistSubsResponseEntity = new ORCDistSubsResponseEntity();

            // 校验请求重复
            if (cacheInterface.checkToken(oRCDistSubsRequestEntity.getNonceStr())) {
                logger.info(MessageConst.RETURN_MSG_0000000003);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000003);
                return;
            }

            // 请求报文是否合法校验
            if (!appCustAppletConfig.getMchntNo().equals(oRCDistSubsRequestEntity.getMchntNo())) {
                logger.info(MessageConst.RETURN_MSG_1000000023);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_1000000023);
                return;
            }

            // 请求报文非空字段校验
            if (!oRCDistSubsRequestEntity.checkIsEmpty()) {
                logger.info(oRCDistSubsRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000006, oRCDistSubsResponseEntity.getORCDistSubsResponseEntityMap());
                return;
            }

            // 摘要
            if (!oRCDistSubsRequestEntity.checkDigest()) {
                logger.info(MessageConst.RETURN_MSG_0000000008);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000008, oRCDistSubsResponseEntity.getORCDistSubsResponseEntityMap());
                return;
            }

            // 规定最大长度的字段
            if (!oRCDistSubsRequestEntity.checkOverBit()) {
                logger.info(oRCDistSubsRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000009, oRCDistSubsResponseEntity.getORCDistSubsResponseEntityMap());
                return;
            }

            oRCDistSubsResponseEntity.setErrorCode(MessageConst.RETURN_CODE_0);
            oRCDistSubsResponseEntity.setErrorMsg("校验成功，业务功能未开通");
            // 随机字符串
            oRCDistSubsResponseEntity.setNonceStr(oRCDistSubsRequestEntity.getNonceStr());
            logger.info(oRCDistSubsResponseEntity.getErrorMsg());
            super.responseCommitSuccess(resp, request, oRCDistSubsResponseEntity.getORCDistSubsResponseEntityMap());
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000001);
        }
    }

    /**
     * @短信验证码预约
     * @param request
     * @param resp
     */
    @RequestMapping(value = "/msgVerCodeSubs/", method = RequestMethod.POST)
    public void msgVerCodeSubs(HttpServletRequest request, HttpServletResponse resp) {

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
            MsgVerCodeSubsRequestEntity msgVerCodeSubsRequestEntity = MsgVerCodeSubsRequestEntity.getMsgVerCodeSubsRequestEntity(appCustAppletConfig.getAppKey(), reqMap);

            // 应答报文
            MsgVerCodeSubsResponseEntity msgVerCodeSubsResponseEntity = new MsgVerCodeSubsResponseEntity();

            // 校验请求重复
            if (cacheInterface.checkToken(msgVerCodeSubsRequestEntity.getNonceStr())) {
                logger.info(MessageConst.RETURN_MSG_0000000003);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000003);
                return;
            }

            // 请求报文是否合法校验
            if (!appCustAppletConfig.getMchntNo().equals(msgVerCodeSubsRequestEntity.getMchntNo())) {
                logger.info(MessageConst.RETURN_MSG_1000000023);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_1000000023);
                return;
            }

            // 请求报文非空字段校验
            if (!msgVerCodeSubsRequestEntity.checkIsEmpty()) {
                logger.info(msgVerCodeSubsRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000006, msgVerCodeSubsResponseEntity.getMsgVerCodeSubsResponseEntityMap());
                return;
            }

            // 摘要
            if (!msgVerCodeSubsRequestEntity.checkDigest()) {
                logger.info(MessageConst.RETURN_MSG_0000000008);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000008, msgVerCodeSubsResponseEntity.getMsgVerCodeSubsResponseEntityMap());
                return;
            }

            // 规定最大长度的字段
            if (!msgVerCodeSubsRequestEntity.checkOverBit()) {
                logger.info(msgVerCodeSubsRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000009, msgVerCodeSubsResponseEntity.getMsgVerCodeSubsResponseEntityMap());
                return;
            }
            
            Map<String, Object> mpParam = new HashMap<String, Object>();
            // mchntNo：商户号
            mpParam.put("mchntNo", msgVerCodeSubsRequestEntity.getMchntNo());
            //短信标识
            mpParam.put("messageFlag", msgVerCodeSubsRequestEntity.getMessageFlag());
            //发送机构
            mpParam.put("sendOrg", msgVerCodeSubsRequestEntity.getSendOrg());
            //手机号
            mpParam.put("phone", msgVerCodeSubsRequestEntity.getPhone());
            Map<String, Object> respParam = mshopDockInsideDirectcOpenQueryInterface.sendPhoneVerCode(mpParam);
            if (respParam == null) {
                logger.info(MessageConst.RETURN_MSG_2000000002);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_2000000002, msgVerCodeSubsResponseEntity.getMsgVerCodeSubsResponseEntityMap());
                return;
            } else {
            	String smsTokenId = (String) respParam.get("smsTokenId");
                msgVerCodeSubsResponseEntity.setErrorCode(MessageConst.RETURN_CODE_0);
                msgVerCodeSubsResponseEntity.setErrorMsg(MessageConst.RETURN_MSG_2000000001);
                msgVerCodeSubsResponseEntity.setSmsTokenId(smsTokenId);
                cacheInterface.set(RedisKeyConst.CON_APP_CUST_APPLET_SUBS_LIVEUP_KEY 
                		+ msgVerCodeSubsRequestEntity.getMchntNo() + msgVerCodeSubsRequestEntity.getCustTokenId()
                		+ smsTokenId, "" + msgVerCodeSubsRequestEntity.getPhone(),
                		RedisKeyConst.CON_APP_CUST_APPLET_SUBS_LIVEUP_TIME_OUT);
            }

            // 随机字符串
            msgVerCodeSubsResponseEntity.setNonceStr(msgVerCodeSubsRequestEntity.getNonceStr());
            logger.info(msgVerCodeSubsResponseEntity.getErrorMsg());
            super.responseCommitSuccess(resp, request, msgVerCodeSubsResponseEntity.getMsgVerCodeSubsResponseEntityMap());
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000001);
        }
    }

    /**
     * @短信验证码预约验证
     * @param request
     * @param resp
     */
    @RequestMapping(value = "/msgVerCodeSubsVer/", method = RequestMethod.POST)
    public void msgVerCodeSubsVer(HttpServletRequest request, HttpServletResponse resp) {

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
            MsgVerCodeSubsVerRequestEntity msgVerCodeSubsVerRequestEntity = MsgVerCodeSubsVerRequestEntity.getMsgVerCodeSubsVerRequestEntity(appCustAppletConfig.getAppKey(), reqMap);

            // 应答报文
            MsgVerCodeSubsVerResponseEntity msgVerCodeSubsVerResponseEntity = new MsgVerCodeSubsVerResponseEntity();

            // 校验请求重复
            if (cacheInterface.checkToken(msgVerCodeSubsVerRequestEntity.getNonceStr())) {
                logger.info(MessageConst.RETURN_MSG_0000000003);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000003);
                return;
            }

            // 请求报文是否合法校验
            if (!appCustAppletConfig.getMchntNo().equals(msgVerCodeSubsVerRequestEntity.getMchntNo())) {
                logger.info(MessageConst.RETURN_MSG_1000000023);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_1000000023);
                return;
            }

            // 请求报文非空字段校验
            if (!msgVerCodeSubsVerRequestEntity.checkIsEmpty()) {
                logger.info(msgVerCodeSubsVerRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000006, msgVerCodeSubsVerResponseEntity.getMsgVerCodeSubsVerResponseEntityMap());
                return;
            }

            // 摘要
            if (!msgVerCodeSubsVerRequestEntity.checkDigest()) {
                logger.info(MessageConst.RETURN_MSG_0000000008);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000008, msgVerCodeSubsVerResponseEntity.getMsgVerCodeSubsVerResponseEntityMap());
                return;
            }

            // 规定最大长度的字段
            if (!msgVerCodeSubsVerRequestEntity.checkOverBit()) {
                logger.info(msgVerCodeSubsVerRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000009, msgVerCodeSubsVerResponseEntity.getMsgVerCodeSubsVerResponseEntityMap());
                return;
            }

            Object obj = cacheInterface.get(RedisKeyConst.CON_APP_CUST_APPLET_SUBS_LIVEUP_KEY 
            		+ msgVerCodeSubsVerRequestEntity.getMchntNo() + msgVerCodeSubsVerRequestEntity.getCustTokenId()
            		+ msgVerCodeSubsVerRequestEntity.getSmsTokenId());
            if (obj == null) {
                logger.info(MessageConst.RETURN_MSG_2000110015);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_2000110015, msgVerCodeSubsVerResponseEntity.getMsgVerCodeSubsVerResponseEntityMap());
                return;
            }
            
            String phone = (String) obj;
            
            Map<String, Object> mpParam = new HashMap<String, Object>();
            // mchntNo：商户号
            mpParam.put("mchntNo", msgVerCodeSubsVerRequestEntity.getMchntNo());
            //短信标识
            mpParam.put("phone", phone);
            //发送机构
            mpParam.put("smsTokenId", msgVerCodeSubsVerRequestEntity.getSmsTokenId());
            //手机号
            mpParam.put("smsVerCode", msgVerCodeSubsVerRequestEntity.getMsgVerCode());
            Map<String, Object> respParam = mshopDockInsideDirectcOpenQueryInterface.verPhoneVerCode(mpParam);
            if (MessageConst.RETURN_CODE_0.equals((String) respParam.get("errorCode"))) {
                cacheInterface.set(RedisKeyConst.CON_APP_CUST_APPLET_SUBS_LIVEUP_KEY 
                		+ msgVerCodeSubsVerRequestEntity.getMchntNo() + msgVerCodeSubsVerRequestEntity.getCustTokenId(), "" + phone,
                		RedisKeyConst.CON_APP_CUST_APPLET_SUBS_LIVEUP_TIME_OUT);
            }
            msgVerCodeSubsVerResponseEntity.setMsgVerCodeSubsVerResponseEntityBodyMap(respParam);
            // 随机字符串
            msgVerCodeSubsVerResponseEntity.setNonceStr(msgVerCodeSubsVerRequestEntity.getNonceStr());
            logger.info(msgVerCodeSubsVerResponseEntity.getErrorMsg());
            super.responseCommitSuccess(resp, request, msgVerCodeSubsVerResponseEntity.getMsgVerCodeSubsVerResponseEntityMap());
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000001);
        }
    }

}
