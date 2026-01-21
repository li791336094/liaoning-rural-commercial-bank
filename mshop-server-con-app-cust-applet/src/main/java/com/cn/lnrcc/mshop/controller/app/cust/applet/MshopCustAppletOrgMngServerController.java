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
import com.cn.lnrcc.mshop.dba.mobile.MshopDbaMobileOrgMngSelectInterface;
import com.cn.lnrcc.mshop.dba.mobile.MshopDbaMobileOutletsMngSelectInterface;
import com.cn.lnrcc.mshop.dock.inside.directc.open.MshopDockInsideDirectcOpenQueryInterface;
import com.cn.lnrcc.mshop.entity.app.cust.applet.GetAdministOrgInfoRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.GetAdministOrgInfoResponseEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.GetOrgInfoRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.GetOrgInfoResponseEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.GetOutletsInfoRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.GetOutletsInfoResponseEntity;
import com.cn.lnrcc.mshop.plug.redis.CacheInterface;

/**
 * @金信微金融客户小程序机构管理服务类
 * @author 包洪利
 */
@RestController
@RequestMapping(value = "/app/cust/applet/org")
public class MshopCustAppletOrgMngServerController extends BaseMshopController {

	private final static Logger logger = LoggerFactory.getLogger(MshopCustAppletOrgMngServerController.class);

	/** 金信微金融对接客户小程序模块参数配置类 */
	@Autowired
	private AppCustAppletConfig appCustAppletConfig;

	/** Redis缓存操作类 */
	@Reference(timeout = 120000)
	private CacheInterface cacheInterface;

    /** 金信微金融数据层手机端机构管理接口 */
    @Reference(timeout = 120000)
    private MshopDbaMobileOrgMngSelectInterface mshopDbaMobileOrgMngSelectInterface;

    /** 金信微金融数据层手机端网点管理接口 */
    @Reference(timeout = 120000)
    private MshopDbaMobileOutletsMngSelectInterface mshopDbaMobileOutletsMngSelectInterface;
    
    /** 金信微金融--对接服务层--内部直连--开放平台--查询--服务接口 */
    @Reference(timeout = 120000)
    private MshopDockInsideDirectcOpenQueryInterface mshopDockInsideDirectcOpenQueryInterface;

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

            getOrgInfoResponseEntity.setGetOrgInfoResponseEntityBodyMap(
            		mshopDbaMobileOrgMngSelectInterface.getOrgInfoByOrgNo(getOrgInfoRequestEntity.getOrgNo()));
            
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

            getOutletsInfoResponseEntity.setGetOutletsInfoResponseEntityBodyMap(
            		mshopDbaMobileOutletsMngSelectInterface.getOutletsInfoByBranchId(getOutletsInfoRequestEntity.getOrgNo()));
            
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
            // 调用 金信微金融--对接服务层--内部直连--开放平台--查询--服务接口，获取获取行政区机构信息
            Map<String, Object> rspMap = mshopDockInsideDirectcOpenQueryInterface.administOrgInfoQuery((Map<String, Object>)reqMap.get("body"));
            if(!super.isEmpty(rspMap)){
            	// 经度-longitude
            	getAdministOrgInfoResponseEntity.setLongitude((String)rspMap.get("longitude"));
            	// 纬度-latitude
            	getAdministOrgInfoResponseEntity.setLatitude((String)rspMap.get("latitude"));
            	// 机构号-orgNo
            	getAdministOrgInfoResponseEntity.setOrgNo((String)rspMap.get("orgNo"));
            	// 随机字符串
                getAdministOrgInfoResponseEntity.setNonceStr(getAdministOrgInfoRequestEntity.getNonceStr());
                getAdministOrgInfoResponseEntity.setErrorCode(MessageConst.RETURN_CODE_0);
                getAdministOrgInfoResponseEntity.setErrorMsg(MessageConst.RETURN_MSG_0000000000);
                logger.info(getAdministOrgInfoResponseEntity.getErrorMsg());
                super.responseCommitSuccess(resp, request, getAdministOrgInfoResponseEntity.getGetAdministOrgInfoResponseEntityMap());
            }else {
            	logger.info(getAdministOrgInfoResponseEntity.getErrorMsg());
            	super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000001);
            }
           
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000001);
        }
    }

}
