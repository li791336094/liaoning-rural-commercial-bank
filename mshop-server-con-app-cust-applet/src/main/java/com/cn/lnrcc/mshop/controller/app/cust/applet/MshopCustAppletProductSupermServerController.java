package com.cn.lnrcc.mshop.controller.app.cust.applet;

import java.net.URLEncoder;
import java.util.Arrays;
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
import com.cn.lnrcc.mshop.bean.mobile.TblCustMngExtendFuncSign;
import com.cn.lnrcc.mshop.common.CommonsConst;
import com.cn.lnrcc.mshop.common.MessageConst;
import com.cn.lnrcc.mshop.config.AppCustAppletConfig;
import com.cn.lnrcc.mshop.dba.mobile.MshopDbaMobileCommonMngSelectInterface;
import com.cn.lnrcc.mshop.plug.redis.CacheInterface;
import com.cn.lnrcc.mshop.service.comprs.mng.MshopComprsMngUserQueryInterface;
import com.cn.lnrcc.utils.json.JsonUtil;
import com.cn.lnrcc.mshop.entity.app.cust.applet.GetAppointProductAddrRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.GetAppointProductAddrResponseEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.GetAppointTypeProductListRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.GetAppointTypeProductListResponseEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.GetProductSupermTypeListRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.GetProductSupermTypeListResponseEntity;

/**
 * @金信微金融客户小程序产品超市服务类
 * @author 包洪利
 */
@RestController
@RequestMapping(value = "/app/cust/applet/product/superm")
public class MshopCustAppletProductSupermServerController extends BaseMshopController {

	private final static Logger logger = LoggerFactory.getLogger(MshopCustAppletProductSupermServerController.class);

	/** 金信微金融对接客户小程序模块参数配置类 */
	@Autowired
	private AppCustAppletConfig appCustAppletConfig;

	/** Redis缓存操作类 */
	@Reference(timeout = 120000)
	private CacheInterface cacheInterface;
	
    /** 金信微金融数据层手机端通用管理接口 */
    @Reference(timeout = 120000)
    private MshopDbaMobileCommonMngSelectInterface mshopDbaMobileCommonMngSelectInterface;
    
	/** 金信微金融客户管理用户信息查询服务接口 */
	@Reference(timeout = 120000)
	private MshopComprsMngUserQueryInterface mshopComprsMngUserQueryInterface;

    /**
     * @获取产品超市类型列表
     * @param request
     * @param resp
     */
    @RequestMapping(value = "/getProductSupermTypeList/", method = RequestMethod.POST)
    public void getProductSupermTypeList(HttpServletRequest request, HttpServletResponse resp) {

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
            GetProductSupermTypeListRequestEntity getProductSupermTypeListRequestEntity = GetProductSupermTypeListRequestEntity.getGetProductSupermTypeListRequestEntity(appCustAppletConfig.getAppKey(), reqMap);

            // 应答报文
            GetProductSupermTypeListResponseEntity getProductSupermTypeListResponseEntity = new GetProductSupermTypeListResponseEntity();

            // 校验请求重复
            if (cacheInterface.checkToken(getProductSupermTypeListRequestEntity.getNonceStr())) {
                logger.info(MessageConst.RETURN_MSG_0000000003);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000003);
                return;
            }

            // 请求报文是否合法校验
            if (!appCustAppletConfig.getMchntNo().equals(getProductSupermTypeListRequestEntity.getMchntNo())) {
                logger.info(MessageConst.RETURN_MSG_1000000023);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_1000000023);
                return;
            }

            // 请求报文非空字段校验
            if (!getProductSupermTypeListRequestEntity.checkIsEmpty()) {
                logger.info(getProductSupermTypeListRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000006, getProductSupermTypeListResponseEntity.getGetProductSupermTypeListResponseEntityMap());
                return;
            }

            // 摘要
            if (!getProductSupermTypeListRequestEntity.checkDigest()) {
                logger.info(MessageConst.RETURN_MSG_0000000008);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000008, getProductSupermTypeListResponseEntity.getGetProductSupermTypeListResponseEntityMap());
                return;
            }

            // 规定最大长度的字段
            if (!getProductSupermTypeListRequestEntity.checkOverBit()) {
                logger.info(getProductSupermTypeListRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000009, getProductSupermTypeListResponseEntity.getGetProductSupermTypeListResponseEntityMap());
                return;
            }
            
            // 来源渠道
            String ori = getProductSupermTypeListRequestEntity.getOri();
            if (super.isEmpty(ori)) {
            	ori = "QWS";
            }
            Map<String, Object> mpMarketQRCodeTypeList = 
            		mshopDbaMobileCommonMngSelectInterface.getMarketQRCodeTypeList(getProductSupermTypeListRequestEntity.getTypeId(), ori);

            getProductSupermTypeListResponseEntity.setGetProductSupermTypeListResponseEntityBodyMap(mpMarketQRCodeTypeList);
			// 营销二维码类别列表
            if (mpMarketQRCodeTypeList.get("marketQRCodeTypeList") != null) {
                getProductSupermTypeListResponseEntity.setProductSupermTypeList(mpMarketQRCodeTypeList.get("marketQRCodeTypeList"));
            }
            
            // 随机字符串
            getProductSupermTypeListResponseEntity.setNonceStr(getProductSupermTypeListRequestEntity.getNonceStr());
            logger.info(getProductSupermTypeListResponseEntity.getErrorMsg());
            super.responseCommitSuccess(resp, request, getProductSupermTypeListResponseEntity.getGetProductSupermTypeListResponseEntityMap());
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000001);
        }
    }

    /**
     * @获取指定类别产品列表
     * @param request
     * @param resp
     */
    @RequestMapping(value = "/getAppointTypeProductList/", method = RequestMethod.POST)
    public void getAppointTypeProductList(HttpServletRequest request, HttpServletResponse resp) {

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
            GetAppointTypeProductListRequestEntity getAppointTypeProductListRequestEntity = GetAppointTypeProductListRequestEntity.getGetAppointTypeProductListRequestEntity(appCustAppletConfig.getAppKey(), reqMap);

            // 应答报文
            GetAppointTypeProductListResponseEntity getAppointTypeProductListResponseEntity = new GetAppointTypeProductListResponseEntity();

            // 校验请求重复
            if (cacheInterface.checkToken(getAppointTypeProductListRequestEntity.getNonceStr())) {
                logger.info(MessageConst.RETURN_MSG_0000000003);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000003);
                return;
            }

            // 请求报文是否合法校验
            if (!appCustAppletConfig.getMchntNo().equals(getAppointTypeProductListRequestEntity.getMchntNo())) {
                logger.info(MessageConst.RETURN_MSG_1000000023);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_1000000023);
                return;
            }

            // 请求报文非空字段校验
            if (!getAppointTypeProductListRequestEntity.checkIsEmpty()) {
                logger.info(getAppointTypeProductListRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000006, getAppointTypeProductListResponseEntity.getGetAppointTypeProductListResponseEntityMap());
                return;
            }

            // 摘要
            if (!getAppointTypeProductListRequestEntity.checkDigest()) {
                logger.info(MessageConst.RETURN_MSG_0000000008);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000008, getAppointTypeProductListResponseEntity.getGetAppointTypeProductListResponseEntityMap());
                return;
            }

            // 规定最大长度的字段
            if (!getAppointTypeProductListRequestEntity.checkOverBit()) {
                logger.info(getAppointTypeProductListRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000009, getAppointTypeProductListResponseEntity.getGetAppointTypeProductListResponseEntityMap());
                return;
            }

            TblCustMngExtendFuncSign tblCustMngExtendFuncSign = mshopDbaMobileCommonMngSelectInterface.getCustMngExtendFuncSignInfo(
            		"B009", appCustAppletConfig.getAppId(), getAppointTypeProductListRequestEntity.getCustTokenId());
            if (tblCustMngExtendFuncSign == null) {
                logger.info(MessageConst.RETURN_MSG_2000130002);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_2000130002, getAppointTypeProductListResponseEntity.getGetAppointTypeProductListResponseEntityMap());
                return;
            }
            Map<String, Object> mpParam = new HashMap<String, Object>();
        	// 业务跳转ID
        	mpParam.put("serviceJumpId", getAppointTypeProductListRequestEntity.getServiceJumpId());
        	// 法人机构
        	mpParam.put("artifOrg", tblCustMngExtendFuncSign.getTellerArtif());
        	// 网点机构
        	mpParam.put("outletsOrg", tblCustMngExtendFuncSign.getTellerOutlet());
        	// 客户经理柜员号
        	mpParam.put("custMngTellerNo", tblCustMngExtendFuncSign.getTellerNo());
        	// 来源渠道
        	mpParam.put("ori", getAppointTypeProductListRequestEntity.getOri());
        	// 起始存期
        	mpParam.put("periodbeg", getAppointTypeProductListRequestEntity.getPeriodbeg());
        	// 终止存期
        	mpParam.put("periodend", getAppointTypeProductListRequestEntity.getPeriodend());

            Map<String, Object> mpAppointTypeProductList = mshopComprsMngUserQueryInterface.getAppointTypeProductList(mpParam);

            getAppointTypeProductListResponseEntity.setGetAppointTypeProductListResponseEntityBodyMap(mpAppointTypeProductList);
			// 指定类别产品列表 
            if (mpAppointTypeProductList.get("productList") != null) {
            	getAppointTypeProductListResponseEntity.setAppointTypeProductList(mpAppointTypeProductList.get("productList"));
            }
        	
            // 随机字符串
            getAppointTypeProductListResponseEntity.setNonceStr(getAppointTypeProductListRequestEntity.getNonceStr());
            logger.info(getAppointTypeProductListResponseEntity.getErrorMsg());
            super.responseCommitSuccess(resp, request, getAppointTypeProductListResponseEntity.getGetAppointTypeProductListResponseEntityMap());
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000001);
        }
    }

    /**
     * @获取指定产品地址
     * @param request
     * @param resp
     */
    @RequestMapping(value = "/getAppointProductAddr/", method = RequestMethod.POST)
    public void getAppointProductAddr(HttpServletRequest request, HttpServletResponse resp) {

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
            GetAppointProductAddrRequestEntity getAppointProductAddrRequestEntity = GetAppointProductAddrRequestEntity.getGetAppointProductAddrRequestEntity(appCustAppletConfig.getAppKey(), reqMap);

            // 应答报文
            GetAppointProductAddrResponseEntity getAppointProductAddrResponseEntity = new GetAppointProductAddrResponseEntity();

            // 校验请求重复
            if (cacheInterface.checkToken(getAppointProductAddrRequestEntity.getNonceStr())) {
                logger.info(MessageConst.RETURN_MSG_0000000003);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000003);
                return;
            }

            // 请求报文是否合法校验
            if (!appCustAppletConfig.getMchntNo().equals(getAppointProductAddrRequestEntity.getMchntNo())) {
                logger.info(MessageConst.RETURN_MSG_1000000023);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_1000000023);
                return;
            }

            // 请求报文非空字段校验
            if (!getAppointProductAddrRequestEntity.checkIsEmpty()) {
                logger.info(getAppointProductAddrRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000006, getAppointProductAddrResponseEntity.getGetAppointProductAddrResponseEntityMap());
                return;
            }

            // 摘要
            if (!getAppointProductAddrRequestEntity.checkDigest()) {
                logger.info(MessageConst.RETURN_MSG_0000000008);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000008, getAppointProductAddrResponseEntity.getGetAppointProductAddrResponseEntityMap());
                return;
            }

            // 规定最大长度的字段
            if (!getAppointProductAddrRequestEntity.checkOverBit()) {
                logger.info(getAppointProductAddrRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000009, getAppointProductAddrResponseEntity.getGetAppointProductAddrResponseEntityMap());
                return;
            }
            
            TblCustMngExtendFuncSign tblCustMngExtendFuncSign = mshopDbaMobileCommonMngSelectInterface.getCustMngExtendFuncSignInfo(
            		"B009", appCustAppletConfig.getAppId(), getAppointProductAddrRequestEntity.getCustTokenId());
            if (tblCustMngExtendFuncSign == null) {
                logger.info(MessageConst.RETURN_MSG_2000130002);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_2000130002, getAppointProductAddrResponseEntity.getGetAppointProductAddrResponseEntityMap());
                return;
            }
            
            // 跳转地址
            getAppointProductAddrResponseEntity.setAddr(super.getJumpAddr(appCustAppletConfig.getAppletAddr(), CommonsConst.MARKET_TYPE_2, 
            		getAppointProductAddrRequestEntity.getServiceJumpId(), super.objToString(tblCustMngExtendFuncSign.getCustMngId()), 
            		getAppointProductAddrRequestEntity.getTargetInterface(), getAppointProductAddrRequestEntity.getDynamicParam(), getAppointProductAddrRequestEntity.getOri()));
            
            getAppointProductAddrResponseEntity.setErrorCode(MessageConst.RETURN_CODE_0);
            getAppointProductAddrResponseEntity.setErrorMsg(MessageConst.RETURN_MSG_2000000001);
            // 随机字符串
            getAppointProductAddrResponseEntity.setNonceStr(getAppointProductAddrRequestEntity.getNonceStr());
            logger.info(getAppointProductAddrResponseEntity.getErrorMsg());
            super.responseCommitSuccess(resp, request, getAppointProductAddrResponseEntity.getGetAppointProductAddrResponseEntityMap());
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000001);
        }
    }

}
