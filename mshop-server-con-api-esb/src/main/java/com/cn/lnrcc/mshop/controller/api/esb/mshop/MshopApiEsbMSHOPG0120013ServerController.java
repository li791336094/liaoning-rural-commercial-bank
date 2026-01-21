package com.cn.lnrcc.mshop.controller.api.esb.mshop;

import java.math.BigDecimal;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.alibaba.fastjson.JSONObject;
import com.cn.lnrcc.mshop.common.RedisKeyConst;
import com.cn.lnrcc.mshop.dock.inside.directc.infs.MshopDockInsideDirectcInfsPushOutboundInterface;
import org.apache.dubbo.config.annotation.Reference;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import com.cn.lnrcc.framework.controller.BaseEsbController;
import com.cn.lnrcc.mshop.bean.mobile.TblUserServiceAmount;
import com.cn.lnrcc.mshop.bean.mobile.TblWechatAppletUser;
import com.cn.lnrcc.mshop.common.CommonsConst;
import com.cn.lnrcc.mshop.common.MessageConst;
import com.cn.lnrcc.mshop.config.ApiEsbConfig;
import com.cn.lnrcc.mshop.dba.mobile.MshopDbaMobileBuryptDataSelectInterface;
import com.cn.lnrcc.mshop.dba.mobile.MshopDbaMobileCommonMngSelectInterface;
import com.cn.lnrcc.mshop.dba.mobile.MshopDbaMobileCustMngSelectInterface;
import com.cn.lnrcc.mshop.dba.mobile.MshopDbaMobileMarketMngSelectInterface;
import com.cn.lnrcc.mshop.dba.mobile.MshopDbaMobileMarketMngTransInterface;
import com.cn.lnrcc.mshop.dba.mobile.MshopDbaMobileOutletsMngSelectInterface;
import com.cn.lnrcc.mshop.plug.kafka.MshopPlugKafkaProInterface;
import com.cn.lnrcc.mshop.plug.redis.CacheInterface;
import com.cn.lnrcc.mshop.service.comprs.mng.MshopComprsMngUserQueryInterface;
import com.cn.lnrcc.utils.base.Base64Util;
import com.cn.lnrcc.utils.file.FileUtil;
import com.cn.lnrcc.utils.image.qrcode.QRCodeUtils;
import com.cn.lnrcc.utils.json.JsonUtil;
import com.cn.lnrcc.mshop.entity.api.esb.mshop.MshopApiEsbMSHOPG012001301ReqEntity;
import com.cn.lnrcc.mshop.entity.api.esb.mshop.MshopApiEsbMSHOPG012001301RespEntity;
import com.cn.lnrcc.mshop.entity.api.esb.mshop.MshopApiEsbMSHOPG012001302ReqEntity;
import com.cn.lnrcc.mshop.entity.api.esb.mshop.MshopApiEsbMSHOPG012001302RespEntity;
import com.cn.lnrcc.mshop.entity.api.esb.mshop.MshopApiEsbMSHOPG012001303ReqEntity;
import com.cn.lnrcc.mshop.entity.api.esb.mshop.MshopApiEsbMSHOPG012001303RespEntity;
import com.cn.lnrcc.mshop.entity.api.esb.mshop.MshopApiEsbMSHOPG012001304ReqEntity;
import com.cn.lnrcc.mshop.entity.api.esb.mshop.MshopApiEsbMSHOPG012001304RespEntity;
import com.cn.lnrcc.mshop.entity.api.esb.mshop.MshopApiEsbMSHOPG012001305ReqEntity;
import com.cn.lnrcc.mshop.entity.api.esb.mshop.MshopApiEsbMSHOPG012001305RespEntity;
import com.cn.lnrcc.mshop.entity.api.esb.mshop.MshopApiEsbMSHOPG012001306ReqEntity;
import com.cn.lnrcc.mshop.entity.api.esb.mshop.MshopApiEsbMSHOPG012001306RespEntity;
import com.cn.lnrcc.mshop.entity.api.esb.mshop.MshopApiEsbMSHOPG012001307ReqEntity;
import com.cn.lnrcc.mshop.entity.api.esb.mshop.MshopApiEsbMSHOPG012001307RespEntity;
import com.cn.lnrcc.mshop.entity.api.esb.mshop.MshopApiEsbMSHOPG012001308ReqEntity;
import com.cn.lnrcc.mshop.entity.api.esb.mshop.MshopApiEsbMSHOPG012001308RespEntity;
import com.cn.lnrcc.mshop.entity.api.esb.mshop.MshopApiEsbMSHOPG012001309ReqEntity;
import com.cn.lnrcc.mshop.entity.api.esb.mshop.MshopApiEsbMSHOPG012001309RespEntity;
import com.cn.lnrcc.mshop.entity.api.esb.mshop.MshopApiEsbMSHOPG012001310ReqEntity;
import com.cn.lnrcc.mshop.entity.api.esb.mshop.MshopApiEsbMSHOPG012001310RespEntity;
import com.cn.lnrcc.mshop.entity.api.esb.mshop.MshopApiEsbMSHOPG012001311ReqEntity;
import com.cn.lnrcc.mshop.entity.api.esb.mshop.MshopApiEsbMSHOPG012001311RespEntity;
import com.cn.lnrcc.mshop.entity.api.esb.mshop.MshopApiEsbMSHOPG012001312ReqEntity;
import com.cn.lnrcc.mshop.entity.api.esb.mshop.MshopApiEsbMSHOPG012001312RespEntity;
import com.cn.lnrcc.mshop.entity.api.esb.mshop.MshopApiEsbMSHOPG012001313ReqEntity;
import com.cn.lnrcc.mshop.entity.api.esb.mshop.MshopApiEsbMSHOPG012001313RespEntity;
import com.cn.lnrcc.mshop.entity.api.esb.mshop.MshopApiEsbMSHOPG012001314ReqEntity;
import com.cn.lnrcc.mshop.entity.api.esb.mshop.MshopApiEsbMSHOPG012001314RespEntity;

/**
 * @金信微金融--API接口层--ESB代理--金融微店--金融微店系统业务处理--服务类
 * @author 包洪利
 */
@RestController
public class MshopApiEsbMSHOPG0120013ServerController extends BaseEsbController {

    private final static Logger logger = LoggerFactory.getLogger(MshopApiEsbMSHOPG0120013ServerController.class);

    /** API接口层--金信微金融API接口层ESB代理服务群配置 */
    @Autowired
    private ApiEsbConfig apiEsbConfig;

    /** Redis缓存服务 */
    @Reference(timeout = 120000)
    private CacheInterface cacheInterface;
    
    /** 金信微金融数据层手机端网点管理接口 */
    @Reference(timeout = 120000)
    private MshopDbaMobileOutletsMngSelectInterface mshopDbaMobileOutletsMngSelectInterface;

    /** 金信微金融数据层手机端通用管理接口 */
    @Reference(timeout = 120000)
    private MshopDbaMobileCommonMngSelectInterface mshopDbaMobileCommonMngSelectInterface;

	/** 金信微金融客户管理用户信息查询服务接口 */
	@Reference(timeout = 120000)
	private MshopComprsMngUserQueryInterface mshopComprsMngUserQueryInterface;

    /** 金信微金融数据层手机端营销管理事务接口 */
    @Reference(timeout = 120000)
    private MshopDbaMobileMarketMngTransInterface mshopDbaMobileMarketMngTransInterface;
    
    /** 金信微金融数据层手机端营销管理接口 */
    @Reference(timeout = 120000)
    private MshopDbaMobileMarketMngSelectInterface mshopDbaMobileMarketMngSelectInterface;
	
	/** 微信埋点写入kafka操作类 */
	@Reference(timeout = 120000)
	private MshopPlugKafkaProInterface mshopPlugKafkaProInterface;
	
    /** 金信微金融数据层手机端客户管理接口 */
    @Reference(timeout = 120000)
    private MshopDbaMobileCustMngSelectInterface mshopDbaMobileCustMngSelectInterface;

    /** 金信微金融数据层手机端埋点数据接口 */
    @Reference(timeout = 120000)
    private MshopDbaMobileBuryptDataSelectInterface mshopDbaMobileBuryptDataSelectInterface;

    /** 金信微金融数据层手机端埋点数据接口 */
    @Reference(timeout = 120000)
    private MshopDockInsideDirectcInfsPushOutboundInterface mshopDockInsideDirectcInfsPushOutboundInterface;

    /**
     * @调用营销地址获取
     */
    @RequestMapping(value = "/api/esb/mshop/market/getMarketAddrInfo/", method = RequestMethod.POST)
    public void call01ToMarket0001(HttpServletRequest request, HttpServletResponse resp) {

//        try {
//            // 解析请求参数
//            Map<String, Object> reqMap = super.requestToMap(request);
//
//            // 校验请求是否为空
//            if (super.isEmpty(reqMap)) {
//                logger.info(MessageConst.RETURN_MSG_0000000002);
//                super.responseCommitError(apiEsbConfig.getSysName(), resp, request, MessageConst.RETURN_MSG_0000000002);
//                return;
//            }
//
//            // 金信微金融--API接口层--ESB代理--金融微店--金融微店系统业务处理--营销地址获取--应答--实体
//            MshopApiEsbMSHOPG012001301ReqEntity mshopApiEsbMSHOPG012001301ReqEntity = new MshopApiEsbMSHOPG012001301ReqEntity(reqMap, apiEsbConfig.getRespCode(), apiEsbConfig.getRespMsg());
//
//            // 金信微金融--API接口层--ESB代理--金融微店--金融微店系统业务处理--营销地址获取--应答--实体
//            MshopApiEsbMSHOPG012001301RespEntity mshopApiEsbMSHOPG012001301RespEntity = new MshopApiEsbMSHOPG012001301RespEntity(reqMap, apiEsbConfig.getRespCode(), apiEsbConfig.getRespMsg());
//
//            // 校验请求IP白名单
////            String requestIp = super.getIpAddress(request);
////            if (!apiEsbConfig.getMpRequestIp().containsKey(requestIp)) {
////                logger.info(MessageConst.RETURN_MSG_0000000010 + "--requestIp:" + requestIp);
////                super.responseCommitError(apiEsbConfig.getSysName(), resp, request, MessageConst.RETURN_MSG_0000000010, mshopApiEsbMSHOPG012001301RespEntity.getMshopApiEsbMSHOPG012001301RespEntityMap());
////                return;
////            }
//
//            // 校验请求重复
//            if (cacheInterface.checkToken(mshopApiEsbMSHOPG012001301ReqEntity.getNonceStr())) {
//                logger.info(MessageConst.RETURN_MSG_0000000003);
//                super.responseCommitError(apiEsbConfig.getSysName(), resp, request, MessageConst.RETURN_MSG_0000000003, mshopApiEsbMSHOPG012001301RespEntity.getMshopApiEsbMSHOPG012001301RespEntityMap());
//                return;
//            }
//
//            // 请求报文非空字段校验
//            if (!mshopApiEsbMSHOPG012001301ReqEntity.checkIsEmpty()) {
//                logger.info(mshopApiEsbMSHOPG012001301ReqEntity.getMessage());
//                super.responseCommitError(apiEsbConfig.getSysName(), resp, request, MessageConst.RETURN_MSG_0000000006, mshopApiEsbMSHOPG012001301RespEntity.getMshopApiEsbMSHOPG012001301RespEntityMap());
//                return;
//            }
//
//            // 规定最大长度的字段
//            if (!mshopApiEsbMSHOPG012001301ReqEntity.checkOverBit()) {
//                logger.info(mshopApiEsbMSHOPG012001301ReqEntity.getMessage());
//                super.responseCommitError(apiEsbConfig.getSysName(), resp, request, MessageConst.RETURN_MSG_0000000009, mshopApiEsbMSHOPG012001301RespEntity.getMshopApiEsbMSHOPG012001301RespEntityMap());
//                return;
//            }
//
//      	  	// 营销类型 1-普通二维码、2-小程序
//            if (CommonsConst.MARKET_TYPE_1.equals(mshopApiEsbMSHOPG012001301ReqEntity.getMarketType())) {
////          	    Map<String, Object> mpData = new HashMap<String, Object>();
////          	    // 业务跳转ID
////        		mpData.put("ID", mshopApiEsbMSHOPG012001301ReqEntity.getServiceJumpId());
////        		// 客户经理ID
////                if (super.isNotEmpty(mshopApiEsbMSHOPG012001301ReqEntity.getCustMngTellerNo())) {
////                	Map<String, Object> mpResp = mshopDbaMobileOutletsMngSelectInterface.getFollowCustMngIdByCustMngTellerNo(mshopApiEsbMSHOPG012001301ReqEntity.getCustMngTellerNo());
////                	if (MessageConst.RETURN_CODE_0.equals(mpResp.get("errorCode"))) {
////                		mpData.put("managerId", mpResp.get("custMngId"));
////                	}
////                }
////                // 动态参数
////        		if (super.isNotEmpty(mshopApiEsbMSHOPG012001301ReqEntity.getDynamicParam())) {
////        			// 目标界面 1-小程序、2-开放平台H5
////        			if ("1".equals(mshopApiEsbMSHOPG012001301ReqEntity.getTargetInterface())) {
////                		mpData.put("PARAM", mshopApiEsbMSHOPG012001301ReqEntity.getDynamicParam());
////        			} else {
////                		mpData.put("PARAM", JsonUtil.jsonToObject(mshopApiEsbMSHOPG012001301ReqEntity.getDynamicParam(), String[].class));
////        			}
////        		}
////
////          	    mshopApiEsbMSHOPG012001301RespEntity.setAddr(apiEsbConfig.getGeneralQRCodeAddr() + URLEncoder.encode(JsonUtil.mapToJson(mpData)));
//
//            	String custMngId = null;
//                if (super.isNotEmpty(mshopApiEsbMSHOPG012001301ReqEntity.getCustMngTellerNo())) {
//                	Map<String, Object> mpResp = mshopDbaMobileOutletsMngSelectInterface.getFollowCustMngIdByCustMngTellerNo(mshopApiEsbMSHOPG012001301ReqEntity.getCustMngTellerNo());
//                	if (MessageConst.RETURN_CODE_0.equals(mpResp.get("errorCode"))) {
//                		custMngId = (String) mpResp.get("custMngId");
//                	}
//                }
//          	  	String qrCodeInfo0 = super.getJumpAddr(apiEsbConfig.getGeneralQRCodeAddr(), CommonsConst.MARKET_TYPE_1,
//          	  		    mshopApiEsbMSHOPG012001301ReqEntity.getServiceJumpId(), custMngId, mshopApiEsbMSHOPG012001301ReqEntity.getTargetInterface(),
//          	  		    mshopApiEsbMSHOPG012001301ReqEntity.getDynamicParam(), mshopApiEsbMSHOPG012001301ReqEntity.getOri());
//
//          	    mshopApiEsbMSHOPG012001301RespEntity.setAddr(qrCodeInfo0);
//            } else {
////          	    StringBuilder sbAppletAddr = new StringBuilder();
////              	sbAppletAddr.append(apiEsbConfig.getAppletAddr());
////        		// 客户经理ID
////                if (super.isNotEmpty(mshopApiEsbMSHOPG012001301ReqEntity.getCustMngTellerNo())) {
////                	Map<String, Object> mpResp = mshopDbaMobileOutletsMngSelectInterface.getFollowCustMngIdByCustMngTellerNo(mshopApiEsbMSHOPG012001301ReqEntity.getCustMngTellerNo());
////                	if (MessageConst.RETURN_CODE_0.equals(mpResp.get("errorCode"))) {
////                    	  sbAppletAddr.append("&managerId=");
////                      	  sbAppletAddr.append(mpResp.get("custMngId"));
////                	}
////                }
////                // 动态参数
////        		if (super.isNotEmpty(mshopApiEsbMSHOPG012001301ReqEntity.getDynamicParam())) {
////              	    sbAppletAddr.append("&PARAM=");
////        			// 目标界面 1-小程序、2-开放平台H5
////        			if ("1".equals(mshopApiEsbMSHOPG012001301ReqEntity.getTargetInterface())) {
////        				sbAppletAddr.append(URLEncoder.encode(mshopApiEsbMSHOPG012001301ReqEntity.getDynamicParam()));
////        			} else {
////        				sbAppletAddr.append(URLEncoder.encode(Arrays.toString((String[]) JsonUtil.jsonToObject(mshopApiEsbMSHOPG012001301ReqEntity.getDynamicParam(), String[].class))));
////        			}
////        		}
////
////          	    mshopApiEsbMSHOPG012001301RespEntity.setAddr(sbAppletAddr.toString());
//
//            	String custMngId = null;
//                if (super.isNotEmpty(mshopApiEsbMSHOPG012001301ReqEntity.getCustMngTellerNo())) {
//                	Map<String, Object> mpResp = mshopDbaMobileOutletsMngSelectInterface.getFollowCustMngIdByCustMngTellerNo(mshopApiEsbMSHOPG012001301ReqEntity.getCustMngTellerNo());
//                	if (MessageConst.RETURN_CODE_0.equals(mpResp.get("errorCode"))) {
//                		custMngId = (String) mpResp.get("custMngId");
//                	}
//                }
//          	  	String qrCodeInfo0 = super.getJumpAddr(apiEsbConfig.getAppletAddr(), CommonsConst.MARKET_TYPE_2,
//          	  		    mshopApiEsbMSHOPG012001301ReqEntity.getServiceJumpId(), custMngId, mshopApiEsbMSHOPG012001301ReqEntity.getTargetInterface(),
//          	  		    mshopApiEsbMSHOPG012001301ReqEntity.getDynamicParam(), mshopApiEsbMSHOPG012001301ReqEntity.getOri());
//
//          	    mshopApiEsbMSHOPG012001301RespEntity.setAddr(qrCodeInfo0);
//            }
//
//            mshopApiEsbMSHOPG012001301RespEntity.setRspCd(MessageConst.RETURN_CODE_0);
//            mshopApiEsbMSHOPG012001301RespEntity.setRspMsg(MessageConst.RETURN_MSG_2000000004);
//            logger.info(mshopApiEsbMSHOPG012001301RespEntity.getRspMsg());
//            super.responseCommitSuccess(apiEsbConfig.getSysName(), resp, request, mshopApiEsbMSHOPG012001301RespEntity.getMshopApiEsbMSHOPG012001301RespEntityMap());
//        } catch (Exception e) {
//            logger.error(e.getMessage(), e);
//            super.responseCommitError(apiEsbConfig.getSysName(), resp, request, MessageConst.RETURN_MSG_0000000001);
//        }

//        String fileName = "Mshop-Market-QrCode-" + super.getKey0_Z(32) + ".png";
        String fileName = "Mshop-QrCode-" + super.getKey0_Z(32) + ".png";

        try {
            // 解析请求参数
            Map<String, Object> reqMap = super.requestToMap(request);

            // 校验请求是否为空
            if (super.isEmpty(reqMap)) {
                logger.info(MessageConst.RETURN_MSG_0000000002);
                super.responseCommitError(apiEsbConfig.getSysName(), resp, request, MessageConst.RETURN_MSG_0000000002);
                return;
            }

            // 金信微金融--API接口层--ESB代理--金融微店--金融微店系统业务处理--营销二维码获取--应答--实体
            MshopApiEsbMSHOPG012001302ReqEntity mshopApiEsbMSHOPG012001302ReqEntity = new MshopApiEsbMSHOPG012001302ReqEntity(reqMap, apiEsbConfig.getRespCode(), apiEsbConfig.getRespMsg());

            // 金信微金融--API接口层--ESB代理--金融微店--金融微店系统业务处理--营销二维码获取--应答--实体
            MshopApiEsbMSHOPG012001302RespEntity mshopApiEsbMSHOPG012001302RespEntity = new MshopApiEsbMSHOPG012001302RespEntity(reqMap, apiEsbConfig.getRespCode(), apiEsbConfig.getRespMsg());

            // 校验请求IP白名单
//            String requestIp = super.getIpAddress(request);
//            if (!apiEsbConfig.getMpRequestIp().containsKey(requestIp)) {
//                logger.info(MessageConst.RETURN_MSG_0000000010 + "--requestIp:" + requestIp);
//                super.responseCommitError(apiEsbConfig.getSysName(), resp, request, MessageConst.RETURN_MSG_0000000010, mshopApiEsbMSHOPG012001302RespEntity.getMshopApiEsbMSHOPG012001302RespEntityMap());
//                return;
//            }

            // 校验请求重复
            if (cacheInterface.checkToken(mshopApiEsbMSHOPG012001302ReqEntity.getNonceStr())) {
                logger.info(MessageConst.RETURN_MSG_0000000003);
                super.responseCommitError(apiEsbConfig.getSysName(), resp, request, MessageConst.RETURN_MSG_0000000003, mshopApiEsbMSHOPG012001302RespEntity.getMshopApiEsbMSHOPG012001302RespEntityMap());
                return;
            }

            // 请求报文非空字段校验
            if (!mshopApiEsbMSHOPG012001302ReqEntity.checkIsEmpty()) {
                logger.info(mshopApiEsbMSHOPG012001302ReqEntity.getMessage());
                super.responseCommitError(apiEsbConfig.getSysName(), resp, request, MessageConst.RETURN_MSG_0000000006, mshopApiEsbMSHOPG012001302RespEntity.getMshopApiEsbMSHOPG012001302RespEntityMap());
                return;
            }

            // 规定最大长度的字段
            if (!mshopApiEsbMSHOPG012001302ReqEntity.checkOverBit()) {
                logger.info(mshopApiEsbMSHOPG012001302ReqEntity.getMessage());
                super.responseCommitError(apiEsbConfig.getSysName(), resp, request, MessageConst.RETURN_MSG_0000000009, mshopApiEsbMSHOPG012001302RespEntity.getMshopApiEsbMSHOPG012001302RespEntityMap());
                return;
            }

//      	    Map<String, Object> mpData = new HashMap<String, Object>();
//      	    // 业务跳转ID
//    		mpData.put("ID", mshopApiEsbMSHOPG012001302ReqEntity.getServiceJumpId());
//    		// 客户经理ID
//            if (super.isNotEmpty(mshopApiEsbMSHOPG012001302ReqEntity.getCustMngTellerNo())) {
//            	Map<String, Object> mpResp = mshopDbaMobileOutletsMngSelectInterface.getFollowCustMngIdByCustMngTellerNo(mshopApiEsbMSHOPG012001302ReqEntity.getCustMngTellerNo());
//            	if (MessageConst.RETURN_CODE_0.equals(mpResp.get("errorCode"))) {
//            		mpData.put("managerId", mpResp.get("custMngId"));
//            	}
//            }
//            // 动态参数
//    		if (super.isNotEmpty(mshopApiEsbMSHOPG012001302ReqEntity.getDynamicParam())) {
//    			// 目标界面 1-小程序、2-开放平台H5
//    			if ("1".equals(mshopApiEsbMSHOPG012001302ReqEntity.getTargetInterface())) {
//            		mpData.put("PARAM", mshopApiEsbMSHOPG012001302ReqEntity.getDynamicParam());
//    			} else {
//            		mpData.put("PARAM", JsonUtil.jsonToObject(mshopApiEsbMSHOPG012001302ReqEntity.getDynamicParam(), String[].class));
//    			}
//    		}
//
//      	  	String qrCodeInfo0 = apiEsbConfig.getGeneralQRCodeAddr() + URLEncoder.encode(JsonUtil.mapToJson(mpData));
            // 客户经理ID
            String custMngId = null;
            if (super.isNotEmpty(mshopApiEsbMSHOPG012001302ReqEntity.getCustMngTellerNo())) {
                Map<String, Object> mpResp = mshopDbaMobileOutletsMngSelectInterface.getFollowCustMngIdByCustMngTellerNo(mshopApiEsbMSHOPG012001302ReqEntity.getCustMngTellerNo());
                if (MessageConst.RETURN_CODE_0.equals(mpResp.get("errorCode"))) {
                    custMngId = (String) mpResp.get("custMngId");
                }
            }
            String qrCodeInfo0 = super.getJumpAddr(apiEsbConfig.getGeneralQRCodeAddr(), CommonsConst.MARKET_TYPE_1,
                    mshopApiEsbMSHOPG012001302ReqEntity.getServiceJumpId(), custMngId, mshopApiEsbMSHOPG012001302ReqEntity.getTargetInterface(),
                    mshopApiEsbMSHOPG012001302ReqEntity.getDynamicParam(), mshopApiEsbMSHOPG012001302ReqEntity.getOri());
            if(isNotEmpty(mshopApiEsbMSHOPG012001302ReqEntity.getSceneParam())){
                logger.info("场景参数:{}", mshopApiEsbMSHOPG012001302ReqEntity.getSceneParam());
                JSONObject jsonObject = JSONObject.parseObject(mshopApiEsbMSHOPG012001302ReqEntity.getSceneParam());
                jsonObject.put("employeeId", isNotEmpty(mshopApiEsbMSHOPG012001302ReqEntity.getCustMngTellerNo()) ? mshopApiEsbMSHOPG012001302ReqEntity.getCustMngTellerNo() : custMngId);
                logger.info("截取后:{}", URLDecoder.decode(qrCodeInfo0).substring(apiEsbConfig.getGeneralQRCodeAddr().length()));
                Map<String, Object> map = JsonUtil.jsonToMap(URLDecoder.decode(qrCodeInfo0).substring(apiEsbConfig.getGeneralQRCodeAddr().length()));
                map.put("SCENEPARAM",jsonObject.toJSONString());
                qrCodeInfo0 = apiEsbConfig.getGeneralQRCodeAddr() +  URLEncoder.encode(JsonUtil.mapToJson(map));
            }
            QRCodeUtils.makeQrImage(apiEsbConfig.getTempPath() + fileName, apiEsbConfig.getCodeWidth(), apiEsbConfig.getCodeHeight(), qrCodeInfo0);
            mshopApiEsbMSHOPG012001302RespEntity.setImgName(fileName);
            mshopApiEsbMSHOPG012001302RespEntity.setImgFormat(apiEsbConfig.getRtimeTakenmFormat());
            mshopApiEsbMSHOPG012001302RespEntity.setImgData(Base64Util.encode(FileUtil.fileReadByte(apiEsbConfig.getTempPath() + fileName)));
            mshopApiEsbMSHOPG012001302RespEntity.setImgInfo(qrCodeInfo0);

            mshopApiEsbMSHOPG012001302RespEntity.setRspCd(MessageConst.RETURN_CODE_0);
            mshopApiEsbMSHOPG012001302RespEntity.setRspMsg(MessageConst.RETURN_MSG_2000000004);
            logger.info(mshopApiEsbMSHOPG012001302RespEntity.getRspMsg());
            super.responseCommitSuccess(apiEsbConfig.getSysName(), resp, request, mshopApiEsbMSHOPG012001302RespEntity.getMshopApiEsbMSHOPG012001302RespEntityMap());
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            super.responseCommitError(apiEsbConfig.getSysName(), resp, request, MessageConst.RETURN_MSG_0000000001);
        } finally {
            try {
                FileUtil.fileDelete(apiEsbConfig.getTempPath() + fileName);
            } catch (Exception e) {
                logger.error(e.getMessage(), e);
                super.responseCommitError(apiEsbConfig.getSysName(), resp, request, MessageConst.RETURN_MSG_0000000001);
            }
        }
    }

    /**
     * @调用营销二维码获取
     */
    @RequestMapping(value = "/api/esb/mshop/market/getMarketQRCodeInfo/", method = RequestMethod.POST)
    public void call02ToMarket0002(HttpServletRequest request, HttpServletResponse resp) {
    	
  	  	String fileName = "Mshop-Market-QrCode-" + super.getKey0_Z(32) + ".png";

        try {
            // 解析请求参数
            Map<String, Object> reqMap = super.requestToMap(request);

            // 校验请求是否为空
            if (super.isEmpty(reqMap)) {
                logger.info(MessageConst.RETURN_MSG_0000000002);
                super.responseCommitError(apiEsbConfig.getSysName(), resp, request, MessageConst.RETURN_MSG_0000000002);
                return;
            }

            // 金信微金融--API接口层--ESB代理--金融微店--金融微店系统业务处理--营销二维码获取--应答--实体
            MshopApiEsbMSHOPG012001302ReqEntity mshopApiEsbMSHOPG012001302ReqEntity = new MshopApiEsbMSHOPG012001302ReqEntity(reqMap, apiEsbConfig.getRespCode(), apiEsbConfig.getRespMsg());

            // 金信微金融--API接口层--ESB代理--金融微店--金融微店系统业务处理--营销二维码获取--应答--实体
            MshopApiEsbMSHOPG012001302RespEntity mshopApiEsbMSHOPG012001302RespEntity = new MshopApiEsbMSHOPG012001302RespEntity(reqMap, apiEsbConfig.getRespCode(), apiEsbConfig.getRespMsg());

            // 校验请求IP白名单
//            String requestIp = super.getIpAddress(request);
//            if (!apiEsbConfig.getMpRequestIp().containsKey(requestIp)) {
//                logger.info(MessageConst.RETURN_MSG_0000000010 + "--requestIp:" + requestIp);
//                super.responseCommitError(apiEsbConfig.getSysName(), resp, request, MessageConst.RETURN_MSG_0000000010, mshopApiEsbMSHOPG012001302RespEntity.getMshopApiEsbMSHOPG012001302RespEntityMap());
//                return;
//            }

            // 校验请求重复
            if (cacheInterface.checkToken(mshopApiEsbMSHOPG012001302ReqEntity.getNonceStr())) {
                logger.info(MessageConst.RETURN_MSG_0000000003);
                super.responseCommitError(apiEsbConfig.getSysName(), resp, request, MessageConst.RETURN_MSG_0000000003, mshopApiEsbMSHOPG012001302RespEntity.getMshopApiEsbMSHOPG012001302RespEntityMap());
                return;
            }

            // 请求报文非空字段校验
            if (!mshopApiEsbMSHOPG012001302ReqEntity.checkIsEmpty()) {
                logger.info(mshopApiEsbMSHOPG012001302ReqEntity.getMessage());
                super.responseCommitError(apiEsbConfig.getSysName(), resp, request, MessageConst.RETURN_MSG_0000000006, mshopApiEsbMSHOPG012001302RespEntity.getMshopApiEsbMSHOPG012001302RespEntityMap());
                return;
            }

            // 规定最大长度的字段
            if (!mshopApiEsbMSHOPG012001302ReqEntity.checkOverBit()) {
                logger.info(mshopApiEsbMSHOPG012001302ReqEntity.getMessage());
                super.responseCommitError(apiEsbConfig.getSysName(), resp, request, MessageConst.RETURN_MSG_0000000009, mshopApiEsbMSHOPG012001302RespEntity.getMshopApiEsbMSHOPG012001302RespEntityMap());
                return;
            }
      	  	
//      	    Map<String, Object> mpData = new HashMap<String, Object>();
//      	    // 业务跳转ID
//    		mpData.put("ID", mshopApiEsbMSHOPG012001302ReqEntity.getServiceJumpId());
//    		// 客户经理ID
//            if (super.isNotEmpty(mshopApiEsbMSHOPG012001302ReqEntity.getCustMngTellerNo())) {
//            	Map<String, Object> mpResp = mshopDbaMobileOutletsMngSelectInterface.getFollowCustMngIdByCustMngTellerNo(mshopApiEsbMSHOPG012001302ReqEntity.getCustMngTellerNo());
//            	if (MessageConst.RETURN_CODE_0.equals(mpResp.get("errorCode"))) {
//            		mpData.put("managerId", mpResp.get("custMngId"));
//            	}
//            }
//            // 动态参数
//    		if (super.isNotEmpty(mshopApiEsbMSHOPG012001302ReqEntity.getDynamicParam())) {
//    			// 目标界面 1-小程序、2-开放平台H5
//    			if ("1".equals(mshopApiEsbMSHOPG012001302ReqEntity.getTargetInterface())) {
//            		mpData.put("PARAM", mshopApiEsbMSHOPG012001302ReqEntity.getDynamicParam());
//    			} else {
//            		mpData.put("PARAM", JsonUtil.jsonToObject(mshopApiEsbMSHOPG012001302ReqEntity.getDynamicParam(), String[].class));
//    			}
//    		}
//
//      	  	String qrCodeInfo0 = apiEsbConfig.getGeneralQRCodeAddr() + URLEncoder.encode(JsonUtil.mapToJson(mpData));
    		// 客户经理ID
            String custMngId = null;
            if (super.isNotEmpty(mshopApiEsbMSHOPG012001302ReqEntity.getCustMngTellerNo())) {
            	Map<String, Object> mpResp = mshopDbaMobileOutletsMngSelectInterface.getFollowCustMngIdByCustMngTellerNo(mshopApiEsbMSHOPG012001302ReqEntity.getCustMngTellerNo());
            	if (MessageConst.RETURN_CODE_0.equals(mpResp.get("errorCode"))) {
            		custMngId = (String) mpResp.get("custMngId");
            	}
            }
      	  	String qrCodeInfo0 = super.getJumpAddr(apiEsbConfig.getGeneralQRCodeAddr(), CommonsConst.MARKET_TYPE_1, 
      	  			mshopApiEsbMSHOPG012001302ReqEntity.getServiceJumpId(), custMngId, mshopApiEsbMSHOPG012001302ReqEntity.getTargetInterface(), 
      	  			mshopApiEsbMSHOPG012001302ReqEntity.getDynamicParam(), mshopApiEsbMSHOPG012001302ReqEntity.getOri());
      	  	QRCodeUtils.makeQrImage(apiEsbConfig.getTempPath() + fileName, apiEsbConfig.getCodeWidth(), apiEsbConfig.getCodeHeight(), qrCodeInfo0);
      	  	mshopApiEsbMSHOPG012001302RespEntity.setImgName(fileName);
      	  	mshopApiEsbMSHOPG012001302RespEntity.setImgFormat(apiEsbConfig.getRtimeTakenmFormat());
      	    mshopApiEsbMSHOPG012001302RespEntity.setImgData(Base64Util.encode(FileUtil.fileReadByte(apiEsbConfig.getTempPath() + fileName)));
      	  	mshopApiEsbMSHOPG012001302RespEntity.setImgInfo(qrCodeInfo0);

            mshopApiEsbMSHOPG012001302RespEntity.setRspCd(MessageConst.RETURN_CODE_0);
            mshopApiEsbMSHOPG012001302RespEntity.setRspMsg(MessageConst.RETURN_MSG_2000000004);
            logger.info(mshopApiEsbMSHOPG012001302RespEntity.getRspMsg());
            super.responseCommitSuccess(apiEsbConfig.getSysName(), resp, request, mshopApiEsbMSHOPG012001302RespEntity.getMshopApiEsbMSHOPG012001302RespEntityMap());
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            super.responseCommitError(apiEsbConfig.getSysName(), resp, request, MessageConst.RETURN_MSG_0000000001);
        } finally {
        	try {
				FileUtil.fileDelete(apiEsbConfig.getTempPath() + fileName);
			} catch (Exception e) {
	            logger.error(e.getMessage(), e);
	            super.responseCommitError(apiEsbConfig.getSysName(), resp, request, MessageConst.RETURN_MSG_0000000001);
			}
        }
    }

    /**
     * @调用营销二维码类别列表获取
     */
    @RequestMapping(value = "/api/esb/mshop/market/getMarketQRCodeTypeList/", method = RequestMethod.POST)
    public void call03ToMarket0003(HttpServletRequest request, HttpServletResponse resp) {

        try {
            // 解析请求参数
            Map<String, Object> reqMap = super.requestToMap(request);

            // 校验请求是否为空
            if (super.isEmpty(reqMap)) {
                logger.info(MessageConst.RETURN_MSG_0000000002);
                super.responseCommitError(apiEsbConfig.getSysName(), resp, request, MessageConst.RETURN_MSG_0000000002);
                return;
            }

            // 金信微金融--API接口层--ESB代理--金融微店--金融微店系统业务处理--营销二维码类别列表获取--应答--实体
            MshopApiEsbMSHOPG012001303ReqEntity mshopApiEsbMSHOPG012001303ReqEntity = new MshopApiEsbMSHOPG012001303ReqEntity(reqMap, apiEsbConfig.getRespCode(), apiEsbConfig.getRespMsg());

            // 金信微金融--API接口层--ESB代理--金融微店--金融微店系统业务处理--营销二维码类别列表获取--应答--实体
            MshopApiEsbMSHOPG012001303RespEntity mshopApiEsbMSHOPG012001303RespEntity = new MshopApiEsbMSHOPG012001303RespEntity(reqMap, apiEsbConfig.getRespCode(), apiEsbConfig.getRespMsg());

            // 校验请求IP白名单
//            String requestIp = super.getIpAddress(request);
//            if (!apiEsbConfig.getMpRequestIp().containsKey(requestIp)) {
//                logger.info(MessageConst.RETURN_MSG_0000000010 + "--requestIp:" + requestIp);
//                super.responseCommitError(apiEsbConfig.getSysName(), resp, request, MessageConst.RETURN_MSG_0000000010, mshopApiEsbMSHOPG012001303RespEntity.getMshopApiEsbMSHOPG012001303RespEntityMap());
//                return;
//            }

            // 校验请求重复
            if (cacheInterface.checkToken(mshopApiEsbMSHOPG012001303ReqEntity.getNonceStr())) {
                logger.info(MessageConst.RETURN_MSG_0000000003);
                super.responseCommitError(apiEsbConfig.getSysName(), resp, request, MessageConst.RETURN_MSG_0000000003, mshopApiEsbMSHOPG012001303RespEntity.getMshopApiEsbMSHOPG012001303RespEntityMap());
                return;
            }

            // 请求报文非空字段校验
            if (!mshopApiEsbMSHOPG012001303ReqEntity.checkIsEmpty()) {
                logger.info(mshopApiEsbMSHOPG012001303ReqEntity.getMessage());
                super.responseCommitError(apiEsbConfig.getSysName(), resp, request, MessageConst.RETURN_MSG_0000000006, mshopApiEsbMSHOPG012001303RespEntity.getMshopApiEsbMSHOPG012001303RespEntityMap());
                return;
            }

            // 规定最大长度的字段
            if (!mshopApiEsbMSHOPG012001303ReqEntity.checkOverBit()) {
                logger.info(mshopApiEsbMSHOPG012001303ReqEntity.getMessage());
                super.responseCommitError(apiEsbConfig.getSysName(), resp, request, MessageConst.RETURN_MSG_0000000009, mshopApiEsbMSHOPG012001303RespEntity.getMshopApiEsbMSHOPG012001303RespEntityMap());
                return;
            }

            // 来源渠道
            String ori = mshopApiEsbMSHOPG012001303ReqEntity.getOri();
            if (super.isEmpty(ori)) {
            	ori = "MWP";
            }
            mshopApiEsbMSHOPG012001303RespEntity.setMshopApiEsbMSHOPG012001303RespEntityMapBody(
            		mshopDbaMobileCommonMngSelectInterface.getMarketQRCodeTypeList(mshopApiEsbMSHOPG012001303ReqEntity.getTypeId(), ori));

            logger.info(mshopApiEsbMSHOPG012001303RespEntity.getRspMsg());
            super.responseCommitSuccess(apiEsbConfig.getSysName(), resp, request, mshopApiEsbMSHOPG012001303RespEntity.getMshopApiEsbMSHOPG012001303RespEntityMap());
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            super.responseCommitError(apiEsbConfig.getSysName(), resp, request, MessageConst.RETURN_MSG_0000000001);
        }
    }

    /**
     * @调用指定类别产品列表获取
     */
    @RequestMapping(value = "/api/esb/mshop/market/getAppointTypeProductList/", method = RequestMethod.POST)
    public void call04ToMarket0004(HttpServletRequest request, HttpServletResponse resp) {

        try {
            // 解析请求参数
            Map<String, Object> reqMap = super.requestToMap(request);

            // 校验请求是否为空
            if (super.isEmpty(reqMap)) {
                logger.info(MessageConst.RETURN_MSG_0000000002);
                super.responseCommitError(apiEsbConfig.getSysName(), resp, request, MessageConst.RETURN_MSG_0000000002);
                return;
            }

            // 金信微金融--API接口层--ESB代理--金融微店--金融微店系统业务处理--指定类别产品列表获取--应答--实体
            MshopApiEsbMSHOPG012001304ReqEntity mshopApiEsbMSHOPG012001304ReqEntity = new MshopApiEsbMSHOPG012001304ReqEntity(reqMap, apiEsbConfig.getRespCode(), apiEsbConfig.getRespMsg());

            // 金信微金融--API接口层--ESB代理--金融微店--金融微店系统业务处理--指定类别产品列表获取--应答--实体
            MshopApiEsbMSHOPG012001304RespEntity mshopApiEsbMSHOPG012001304RespEntity = new MshopApiEsbMSHOPG012001304RespEntity(reqMap, apiEsbConfig.getRespCode(), apiEsbConfig.getRespMsg());

            // 校验请求IP白名单
//            String requestIp = super.getIpAddress(request);
//            if (!apiEsbConfig.getMpRequestIp().containsKey(requestIp)) {
//                logger.info(MessageConst.RETURN_MSG_0000000010 + "--requestIp:" + requestIp);
//                super.responseCommitError(apiEsbConfig.getSysName(), resp, request, MessageConst.RETURN_MSG_0000000010, mshopApiEsbMSHOPG012001304RespEntity.getMshopApiEsbMSHOPG012001304RespEntityMap());
//                return;
//            }

            // 校验请求重复
            if (cacheInterface.checkToken(mshopApiEsbMSHOPG012001304ReqEntity.getNonceStr())) {
                logger.info(MessageConst.RETURN_MSG_0000000003);
                super.responseCommitError(apiEsbConfig.getSysName(), resp, request, MessageConst.RETURN_MSG_0000000003, mshopApiEsbMSHOPG012001304RespEntity.getMshopApiEsbMSHOPG012001304RespEntityMap());
                return;
            }

            // 请求报文非空字段校验
            if (!mshopApiEsbMSHOPG012001304ReqEntity.checkIsEmpty()) {
                logger.info(mshopApiEsbMSHOPG012001304ReqEntity.getMessage());
                super.responseCommitError(apiEsbConfig.getSysName(), resp, request, MessageConst.RETURN_MSG_0000000006, mshopApiEsbMSHOPG012001304RespEntity.getMshopApiEsbMSHOPG012001304RespEntityMap());
                return;
            }

            // 规定最大长度的字段
            if (!mshopApiEsbMSHOPG012001304ReqEntity.checkOverBit()) {
                logger.info(mshopApiEsbMSHOPG012001304ReqEntity.getMessage());
                super.responseCommitError(apiEsbConfig.getSysName(), resp, request, MessageConst.RETURN_MSG_0000000009, mshopApiEsbMSHOPG012001304RespEntity.getMshopApiEsbMSHOPG012001304RespEntityMap());
                return;
            }

            Map<String, Object> mpParam = new HashMap<String, Object>();
        	// 业务跳转ID
        	mpParam.put("serviceJumpId", mshopApiEsbMSHOPG012001304ReqEntity.getServiceJumpId());
        	// 法人机构
        	mpParam.put("artifOrg", mshopApiEsbMSHOPG012001304ReqEntity.getArtifOrg());
        	// 网点机构
        	mpParam.put("outletsOrg", mshopApiEsbMSHOPG012001304ReqEntity.getOutletsOrg());
        	// 客户经理ID
        	mpParam.put("custMngTellerNo", mshopApiEsbMSHOPG012001304ReqEntity.getCustMngTellerNo());
        	// 来源渠道
        	mpParam.put("ori", mshopApiEsbMSHOPG012001304ReqEntity.getOri());

            mshopApiEsbMSHOPG012001304RespEntity.setMshopApiEsbMSHOPG012001304RespEntityMapBody(
            		mshopComprsMngUserQueryInterface.getAppointTypeProductList(mpParam));

            logger.info(mshopApiEsbMSHOPG012001304RespEntity.getRspMsg());
            super.responseCommitSuccess(apiEsbConfig.getSysName(), resp, request, mshopApiEsbMSHOPG012001304RespEntity.getMshopApiEsbMSHOPG012001304RespEntityMap());
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            super.responseCommitError(apiEsbConfig.getSysName(), resp, request, MessageConst.RETURN_MSG_0000000001);
        }
    }

    /**
     * @调用营销线索领用
     */
    @RequestMapping(value = "/api/esb/mshop/market/marketClueCollect/", method = RequestMethod.POST)
    public void call05ToMarket0007(HttpServletRequest request, HttpServletResponse resp) {

        try {
            // 解析请求参数
            Map<String, Object> reqMap = super.requestToMap(request);

            // 校验请求是否为空
            if (super.isEmpty(reqMap)) {
                logger.info(MessageConst.RETURN_MSG_0000000002);
                super.responseCommitError(apiEsbConfig.getSysName(), resp, request, MessageConst.RETURN_MSG_0000000002);
                return;
            }

            // 金信微金融--API接口层--ESB代理--金融微店--金融微店系统业务处理--营销线索领用--应答--实体
            MshopApiEsbMSHOPG012001305ReqEntity mshopApiEsbMSHOPG012001305ReqEntity = new MshopApiEsbMSHOPG012001305ReqEntity(reqMap, apiEsbConfig.getRespCode(), apiEsbConfig.getRespMsg());

            // 金信微金融--API接口层--ESB代理--金融微店--金融微店系统业务处理--营销线索领用--应答--实体
            MshopApiEsbMSHOPG012001305RespEntity mshopApiEsbMSHOPG012001305RespEntity = new MshopApiEsbMSHOPG012001305RespEntity(reqMap, apiEsbConfig.getRespCode(), apiEsbConfig.getRespMsg());

//            // 校验请求IP白名单
//            String requestIp = super.getIpAddress(request);
//            if (!apiEsbConfig.getMpRequestIp().containsKey(requestIp)) {
//                logger.info(MessageConst.RETURN_MSG_0000000010 + "--requestIp:" + requestIp);
//                super.responseCommitError(apiEsbConfig.getSysName(), resp, request, MessageConst.RETURN_MSG_0000000010, mshopApiEsbMSHOPG012001305RespEntity.getMshopApiEsbMSHOPG012001305RespEntityMap());
//                return;
//            }

            // 校验请求重复
            if (cacheInterface.checkToken(mshopApiEsbMSHOPG012001305ReqEntity.getNonceStr())) {
                logger.info(MessageConst.RETURN_MSG_0000000003);
                super.responseCommitError(apiEsbConfig.getSysName(), resp, request, MessageConst.RETURN_MSG_0000000003, mshopApiEsbMSHOPG012001305RespEntity.getMshopApiEsbMSHOPG012001305RespEntityMap());
                return;
            }

            // 请求报文非空字段校验
            if (!mshopApiEsbMSHOPG012001305ReqEntity.checkIsEmpty()) {
                logger.info(mshopApiEsbMSHOPG012001305ReqEntity.getMessage());
                super.responseCommitError(apiEsbConfig.getSysName(), resp, request, MessageConst.RETURN_MSG_0000000006, mshopApiEsbMSHOPG012001305RespEntity.getMshopApiEsbMSHOPG012001305RespEntityMap());
                return;
            }

            // 规定最大长度的字段
            if (!mshopApiEsbMSHOPG012001305ReqEntity.checkOverBit()) {
                logger.info(mshopApiEsbMSHOPG012001305ReqEntity.getMessage());
                super.responseCommitError(apiEsbConfig.getSysName(), resp, request, MessageConst.RETURN_MSG_0000000009, mshopApiEsbMSHOPG012001305RespEntity.getMshopApiEsbMSHOPG012001305RespEntityMap());
                return;
            }

            Map<String, Object> mpParam = new HashMap<String, Object>();
            //线索ID
            mpParam.put("clueId", mshopApiEsbMSHOPG012001305ReqEntity.getClueId());
            //客户经理柜员号
            mpParam.put("custMngTellerNo", mshopApiEsbMSHOPG012001305ReqEntity.getCustMngTellerNo());
            //线索状态
            mpParam.put("clueStatus", mshopApiEsbMSHOPG012001305ReqEntity.getClueStatus());
            mshopApiEsbMSHOPG012001305RespEntity.setMshopApiEsbMSHOPG012001305RespEntityMapBody(
            		mshopDbaMobileMarketMngTransInterface.handleMarketClueData("1", mpParam));
            
            logger.info(mshopApiEsbMSHOPG012001305RespEntity.getRspMsg());
            super.responseCommitSuccess(apiEsbConfig.getSysName(), resp, request, mshopApiEsbMSHOPG012001305RespEntity.getMshopApiEsbMSHOPG012001305RespEntityMap());
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            super.responseCommitError(apiEsbConfig.getSysName(), resp, request, MessageConst.RETURN_MSG_0000000001);
        }
    }

    /**
     * @调用营销线索办理
     */
    @RequestMapping(value = "/api/esb/mshop/market/marketClueHandle/", method = RequestMethod.POST)
    public void call06ToMarket0008(HttpServletRequest request, HttpServletResponse resp) {

        try {
            // 解析请求参数
            Map<String, Object> reqMap = super.requestToMap(request);

            // 校验请求是否为空
            if (super.isEmpty(reqMap)) {
                logger.info(MessageConst.RETURN_MSG_0000000002);
                super.responseCommitError(apiEsbConfig.getSysName(), resp, request, MessageConst.RETURN_MSG_0000000002);
                return;
            }

            // 金信微金融--API接口层--ESB代理--金融微店--金融微店系统业务处理--营销线索办理--应答--实体
            MshopApiEsbMSHOPG012001306ReqEntity mshopApiEsbMSHOPG012001306ReqEntity = new MshopApiEsbMSHOPG012001306ReqEntity(reqMap, apiEsbConfig.getRespCode(), apiEsbConfig.getRespMsg());

            // 金信微金融--API接口层--ESB代理--金融微店--金融微店系统业务处理--营销线索办理--应答--实体
            MshopApiEsbMSHOPG012001306RespEntity mshopApiEsbMSHOPG012001306RespEntity = new MshopApiEsbMSHOPG012001306RespEntity(reqMap, apiEsbConfig.getRespCode(), apiEsbConfig.getRespMsg());

//            // 校验请求IP白名单
//            String requestIp = super.getIpAddress(request);
//            if (!apiEsbConfig.getMpRequestIp().containsKey(requestIp)) {
//                logger.info(MessageConst.RETURN_MSG_0000000010 + "--requestIp:" + requestIp);
//                super.responseCommitError(apiEsbConfig.getSysName(), resp, request, MessageConst.RETURN_MSG_0000000010, mshopApiEsbMSHOPG012001306RespEntity.getMshopApiEsbMSHOPG012001306RespEntityMap());
//                return;
//            }

            // 校验请求重复
            if (cacheInterface.checkToken(mshopApiEsbMSHOPG012001306ReqEntity.getNonceStr())) {
                logger.info(MessageConst.RETURN_MSG_0000000003);
                super.responseCommitError(apiEsbConfig.getSysName(), resp, request, MessageConst.RETURN_MSG_0000000003, mshopApiEsbMSHOPG012001306RespEntity.getMshopApiEsbMSHOPG012001306RespEntityMap());
                return;
            }

            // 请求报文非空字段校验
            if (!mshopApiEsbMSHOPG012001306ReqEntity.checkIsEmpty()) {
                logger.info(mshopApiEsbMSHOPG012001306ReqEntity.getMessage());
                super.responseCommitError(apiEsbConfig.getSysName(), resp, request, MessageConst.RETURN_MSG_0000000006, mshopApiEsbMSHOPG012001306RespEntity.getMshopApiEsbMSHOPG012001306RespEntityMap());
                return;
            }

            // 规定最大长度的字段
            if (!mshopApiEsbMSHOPG012001306ReqEntity.checkOverBit()) {
                logger.info(mshopApiEsbMSHOPG012001306ReqEntity.getMessage());
                super.responseCommitError(apiEsbConfig.getSysName(), resp, request, MessageConst.RETURN_MSG_0000000009, mshopApiEsbMSHOPG012001306RespEntity.getMshopApiEsbMSHOPG012001306RespEntityMap());
                return;
            }

            Map<String, Object> mpParam = new HashMap<String, Object>();
            //线索ID
            mpParam.put("clueId", mshopApiEsbMSHOPG012001306ReqEntity.getClueId());
            //客户经理柜员号
            mpParam.put("custMngTellerNo", mshopApiEsbMSHOPG012001306ReqEntity.getCustMngTellerNo());
            //线索状态
            mpParam.put("clueStatus", mshopApiEsbMSHOPG012001306ReqEntity.getClueStatus());
            mshopApiEsbMSHOPG012001306RespEntity.setMshopApiEsbMSHOPG012001306RespEntityMapBody(
            		mshopDbaMobileMarketMngTransInterface.handleMarketClueData("2", mpParam));
            
            logger.info(mshopApiEsbMSHOPG012001306RespEntity.getRspMsg());
            super.responseCommitSuccess(apiEsbConfig.getSysName(), resp, request, mshopApiEsbMSHOPG012001306RespEntity.getMshopApiEsbMSHOPG012001306RespEntityMap());
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            super.responseCommitError(apiEsbConfig.getSysName(), resp, request, MessageConst.RETURN_MSG_0000000001);
        }
    }

    /**
     * @调用营销线索放弃
     */
    @RequestMapping(value = "/api/esb/mshop/market/marketClueGiveup/", method = RequestMethod.POST)
    public void call07ToMarket0009(HttpServletRequest request, HttpServletResponse resp) {

        try {
            // 解析请求参数
            Map<String, Object> reqMap = super.requestToMap(request);

            // 校验请求是否为空
            if (super.isEmpty(reqMap)) {
                logger.info(MessageConst.RETURN_MSG_0000000002);
                super.responseCommitError(apiEsbConfig.getSysName(), resp, request, MessageConst.RETURN_MSG_0000000002);
                return;
            }

            // 金信微金融--API接口层--ESB代理--金融微店--金融微店系统业务处理--营销线索放弃--应答--实体
            MshopApiEsbMSHOPG012001307ReqEntity mshopApiEsbMSHOPG012001307ReqEntity = new MshopApiEsbMSHOPG012001307ReqEntity(reqMap, apiEsbConfig.getRespCode(), apiEsbConfig.getRespMsg());

            // 金信微金融--API接口层--ESB代理--金融微店--金融微店系统业务处理--营销线索放弃--应答--实体
            MshopApiEsbMSHOPG012001307RespEntity mshopApiEsbMSHOPG012001307RespEntity = new MshopApiEsbMSHOPG012001307RespEntity(reqMap, apiEsbConfig.getRespCode(), apiEsbConfig.getRespMsg());

//            // 校验请求IP白名单
//            String requestIp = super.getIpAddress(request);
//            if (!apiEsbConfig.getMpRequestIp().containsKey(requestIp)) {
//                logger.info(MessageConst.RETURN_MSG_0000000010 + "--requestIp:" + requestIp);
//                super.responseCommitError(apiEsbConfig.getSysName(), resp, request, MessageConst.RETURN_MSG_0000000010, mshopApiEsbMSHOPG012001307RespEntity.getMshopApiEsbMSHOPG012001307RespEntityMap());
//                return;
//            }

            // 校验请求重复
            if (cacheInterface.checkToken(mshopApiEsbMSHOPG012001307ReqEntity.getNonceStr())) {
                logger.info(MessageConst.RETURN_MSG_0000000003);
                super.responseCommitError(apiEsbConfig.getSysName(), resp, request, MessageConst.RETURN_MSG_0000000003, mshopApiEsbMSHOPG012001307RespEntity.getMshopApiEsbMSHOPG012001307RespEntityMap());
                return;
            }

            // 请求报文非空字段校验
            if (!mshopApiEsbMSHOPG012001307ReqEntity.checkIsEmpty()) {
                logger.info(mshopApiEsbMSHOPG012001307ReqEntity.getMessage());
                super.responseCommitError(apiEsbConfig.getSysName(), resp, request, MessageConst.RETURN_MSG_0000000006, mshopApiEsbMSHOPG012001307RespEntity.getMshopApiEsbMSHOPG012001307RespEntityMap());
                return;
            }

            // 规定最大长度的字段
            if (!mshopApiEsbMSHOPG012001307ReqEntity.checkOverBit()) {
                logger.info(mshopApiEsbMSHOPG012001307ReqEntity.getMessage());
                super.responseCommitError(apiEsbConfig.getSysName(), resp, request, MessageConst.RETURN_MSG_0000000009, mshopApiEsbMSHOPG012001307RespEntity.getMshopApiEsbMSHOPG012001307RespEntityMap());
                return;
            }

            Map<String, Object> mpParam = new HashMap<String, Object>();
            //线索ID
            mpParam.put("clueId", mshopApiEsbMSHOPG012001307ReqEntity.getClueId());
            //客户经理柜员号
            mpParam.put("custMngTellerNo", mshopApiEsbMSHOPG012001307ReqEntity.getCustMngTellerNo());
            //线索状态
            mpParam.put("clueStatus", mshopApiEsbMSHOPG012001307ReqEntity.getClueStatus());
            mshopApiEsbMSHOPG012001307RespEntity.setMshopApiEsbMSHOPG012001307RespEntityMapBody(
            		mshopDbaMobileMarketMngTransInterface.handleMarketClueData("3", mpParam));
            
            logger.info(mshopApiEsbMSHOPG012001307RespEntity.getRspMsg());
            super.responseCommitSuccess(apiEsbConfig.getSysName(), resp, request, mshopApiEsbMSHOPG012001307RespEntity.getMshopApiEsbMSHOPG012001307RespEntityMap());
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            super.responseCommitError(apiEsbConfig.getSysName(), resp, request, MessageConst.RETURN_MSG_0000000001);
        }
    }

    /**
     * @调用获取营销线索数
     */
    @RequestMapping(value = "/api/esb/mshop/market/getMarketClueCount/", method = RequestMethod.POST)
    public void call08ToMarket0010(HttpServletRequest request, HttpServletResponse resp) {

        try {
            // 解析请求参数
            Map<String, Object> reqMap = super.requestToMap(request);

            // 校验请求是否为空
            if (super.isEmpty(reqMap)) {
                logger.info(MessageConst.RETURN_MSG_0000000002);
                super.responseCommitError(apiEsbConfig.getSysName(), resp, request, MessageConst.RETURN_MSG_0000000002);
                return;
            }

            // 金信微金融--API接口层--ESB代理--金融微店--金融微店系统业务处理--获取营销线索数--应答--实体
            MshopApiEsbMSHOPG012001308ReqEntity mshopApiEsbMSHOPG012001308ReqEntity = new MshopApiEsbMSHOPG012001308ReqEntity(reqMap, apiEsbConfig.getRespCode(), apiEsbConfig.getRespMsg());

            // 金信微金融--API接口层--ESB代理--金融微店--金融微店系统业务处理--获取营销线索数--应答--实体
            MshopApiEsbMSHOPG012001308RespEntity mshopApiEsbMSHOPG012001308RespEntity = new MshopApiEsbMSHOPG012001308RespEntity(reqMap, apiEsbConfig.getRespCode(), apiEsbConfig.getRespMsg());

//            // 校验请求IP白名单
//            String requestIp = super.getIpAddress(request);
//            if (!apiEsbConfig.getMpRequestIp().containsKey(requestIp)) {
//                logger.info(MessageConst.RETURN_MSG_0000000010 + "--requestIp:" + requestIp);
//                super.responseCommitError(apiEsbConfig.getSysName(), resp, request, MessageConst.RETURN_MSG_0000000010, mshopApiEsbMSHOPG012001308RespEntity.getMshopApiEsbMSHOPG012001308RespEntityMap());
//                return;
//            }

            // 校验请求重复
            if (cacheInterface.checkToken(mshopApiEsbMSHOPG012001308ReqEntity.getNonceStr())) {
                logger.info(MessageConst.RETURN_MSG_0000000003);
                super.responseCommitError(apiEsbConfig.getSysName(), resp, request, MessageConst.RETURN_MSG_0000000003, mshopApiEsbMSHOPG012001308RespEntity.getMshopApiEsbMSHOPG012001308RespEntityMap());
                return;
            }

            // 请求报文非空字段校验
            if (!mshopApiEsbMSHOPG012001308ReqEntity.checkIsEmpty()) {
                logger.info(mshopApiEsbMSHOPG012001308ReqEntity.getMessage());
                super.responseCommitError(apiEsbConfig.getSysName(), resp, request, MessageConst.RETURN_MSG_0000000006, mshopApiEsbMSHOPG012001308RespEntity.getMshopApiEsbMSHOPG012001308RespEntityMap());
                return;
            }

            // 规定最大长度的字段
            if (!mshopApiEsbMSHOPG012001308ReqEntity.checkOverBit()) {
                logger.info(mshopApiEsbMSHOPG012001308ReqEntity.getMessage());
                super.responseCommitError(apiEsbConfig.getSysName(), resp, request, MessageConst.RETURN_MSG_0000000009, mshopApiEsbMSHOPG012001308RespEntity.getMshopApiEsbMSHOPG012001308RespEntityMap());
                return;
            }

            Map<String, Object> mpParam = (Map<String, Object>) mshopApiEsbMSHOPG012001308ReqEntity.getMshopApiEsbMSHOPG012001308ReqEntityMap().get("Body");
            mshopApiEsbMSHOPG012001308RespEntity.setMshopApiEsbMSHOPG012001308RespEntityMapBody(
            		mshopDbaMobileMarketMngSelectInterface.getMarketClueCount(mpParam));

            logger.info(mshopApiEsbMSHOPG012001308RespEntity.getRspMsg());
            super.responseCommitSuccess(apiEsbConfig.getSysName(), resp, request, mshopApiEsbMSHOPG012001308RespEntity.getMshopApiEsbMSHOPG012001308RespEntityMap());
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            super.responseCommitError(apiEsbConfig.getSysName(), resp, request, MessageConst.RETURN_MSG_0000000001);
        }
    }

    /**
     * @调用小程序埋点数据上传
     */
    @RequestMapping(value = "/api/esb/mshop/market/appletBuryptData/", method = RequestMethod.POST)
    public void call09ToMarket0011(HttpServletRequest request, HttpServletResponse resp) {

        try {
            // 解析请求参数
            Map<String, Object> reqMap = super.requestToMap(request);

            // 校验请求是否为空
            if (super.isEmpty(reqMap)) {
                logger.info(MessageConst.RETURN_MSG_0000000002);
                super.responseCommitError(apiEsbConfig.getSysName(), resp, request, MessageConst.RETURN_MSG_0000000002);
                return;
            }

            // 金信微金融--API接口层--ESB代理--金融微店--金融微店系统业务处理--小程序埋点数据上传--应答--实体
            MshopApiEsbMSHOPG012001309ReqEntity mshopApiEsbMSHOPG012001309ReqEntity = new MshopApiEsbMSHOPG012001309ReqEntity(reqMap, apiEsbConfig.getRespCode(), apiEsbConfig.getRespMsg());

            // 金信微金融--API接口层--ESB代理--金融微店--金融微店系统业务处理--小程序埋点数据上传--应答--实体
            MshopApiEsbMSHOPG012001309RespEntity mshopApiEsbMSHOPG012001309RespEntity = new MshopApiEsbMSHOPG012001309RespEntity(reqMap, apiEsbConfig.getRespCode(), apiEsbConfig.getRespMsg());

            // 校验请求IP白名单
            String requestIp = super.getIpAddress(request);
            if (!apiEsbConfig.getMpRequestIp().containsKey(requestIp)) {
                logger.info(MessageConst.RETURN_MSG_0000000010 + "--requestIp:" + requestIp);
                super.responseCommitError(apiEsbConfig.getSysName(), resp, request, MessageConst.RETURN_MSG_0000000010, mshopApiEsbMSHOPG012001309RespEntity.getMshopApiEsbMSHOPG012001309RespEntityMap());
                return;
            }

            // 校验请求重复
            if (cacheInterface.checkToken(mshopApiEsbMSHOPG012001309ReqEntity.getNonceStr())) {
                logger.info(MessageConst.RETURN_MSG_0000000003);
                super.responseCommitError(apiEsbConfig.getSysName(), resp, request, MessageConst.RETURN_MSG_0000000003, mshopApiEsbMSHOPG012001309RespEntity.getMshopApiEsbMSHOPG012001309RespEntityMap());
                return;
            }

            // 请求报文非空字段校验
            if (!mshopApiEsbMSHOPG012001309ReqEntity.checkIsEmpty()) {
                logger.info(mshopApiEsbMSHOPG012001309ReqEntity.getMessage());
                super.responseCommitError(apiEsbConfig.getSysName(), resp, request, MessageConst.RETURN_MSG_0000000006, mshopApiEsbMSHOPG012001309RespEntity.getMshopApiEsbMSHOPG012001309RespEntityMap());
                return;
            }

            // 规定最大长度的字段
            if (!mshopApiEsbMSHOPG012001309ReqEntity.checkOverBit()) {
                logger.info(mshopApiEsbMSHOPG012001309ReqEntity.getMessage());
                super.responseCommitError(apiEsbConfig.getSysName(), resp, request, MessageConst.RETURN_MSG_0000000009, mshopApiEsbMSHOPG012001309RespEntity.getMshopApiEsbMSHOPG012001309RespEntityMap());
                return;
            }
            
            // 当客户经理ID不为空时，转换柜员号到客户经理ID
            if (super.isNotEmpty(mshopApiEsbMSHOPG012001309ReqEntity.getCustMngId())) {
                //custMngId不为19位时，转换柜员号到客户经理ID
                if (mshopApiEsbMSHOPG012001309ReqEntity.getCustMngId().length() != 19) {
                    Map<String, Object> mpCustMng = mshopDbaMobileOutletsMngSelectInterface.getCustMngOrgInfoByCustMngTellerNo(mshopApiEsbMSHOPG012001309ReqEntity.getCustMngId());
                    if (MessageConst.RETURN_CODE_0.equals(mpCustMng.get("errorCode"))) {
                        // 客户经理ID
                        String custMngId = (String) mpCustMng.get("custMngId");
                        mshopApiEsbMSHOPG012001309ReqEntity.setCustMngId(custMngId);
                    } else {
                        logger.info("客户经理柜员号在金信微金融未注册--" + mshopApiEsbMSHOPG012001309ReqEntity.getCustMngId());
                        mshopApiEsbMSHOPG012001309ReqEntity.setCustMngId("");
				    }
                }
            }

            // 当游客随机ID不为空时，实际为UnionId
            // 现有功能是将UnionId替换为OpenId
            if (super.isNotEmpty(mshopApiEsbMSHOPG012001309ReqEntity.getVisitorRandomId())
            		&& ("8709".equals(mshopApiEsbMSHOPG012001309ReqEntity.getServiceType()))) {
            	TblWechatAppletUser tblWechatAppletUser = mshopDbaMobileCustMngSelectInterface.getUserInfoByUnionId(
            			apiEsbConfig.getAppId(), mshopApiEsbMSHOPG012001309ReqEntity.getVisitorRandomId());
            	if (tblWechatAppletUser == null) {
                    logger.info(MessageConst.RETURN_MSG_2000120012);
                    super.responseCommitError(apiEsbConfig.getSysName(), resp, request, MessageConst.RETURN_MSG_2000120012, mshopApiEsbMSHOPG012001309RespEntity.getMshopApiEsbMSHOPG012001309RespEntityMap());
                    return;
            	}
            	mshopApiEsbMSHOPG012001309ReqEntity.setCustTokenId(tblWechatAppletUser.getWechatOpenId());
            	TblUserServiceAmount tblUserServiceAmount = mshopDbaMobileBuryptDataSelectInterface.getLateOneItemBuryptInfo(
            			apiEsbConfig.getAppId(), mshopApiEsbMSHOPG012001309ReqEntity.getCustTokenId(), 
            			String.valueOf(Integer.valueOf(mshopApiEsbMSHOPG012001309ReqEntity.getServiceType()) - 1), super.getDate(), 
            			super.getCompareDate(super.getDate(), "yyyyMMdd", 4, false, 1));
            	if (tblUserServiceAmount == null) {
                    logger.info(MessageConst.RETURN_MSG_2000120013);
                    super.responseCommitError(apiEsbConfig.getSysName(), resp, request, MessageConst.RETURN_MSG_2000120013, mshopApiEsbMSHOPG012001309RespEntity.getMshopApiEsbMSHOPG012001309RespEntityMap());
                    return;
            	}
    	        mshopApiEsbMSHOPG012001309ReqEntity.setCustMngId(tblUserServiceAmount.getCustMngId());
            }
            Map<String, Object> mpDeliverBuryptDataRequestEntityBody = (Map<String, Object>) mshopApiEsbMSHOPG012001309ReqEntity.getMshopApiEsbMSHOPG012001309ReqEntityMap().get("Body");
            mpDeliverBuryptDataRequestEntityBody.put("wechatAppId", apiEsbConfig.getAppId());
        	boolean bl = mshopPlugKafkaProInterface.deliverBuryptData(mpDeliverBuryptDataRequestEntityBody);
        	
        	if (bl) {
                logger.info("上送埋点数据成功");
        	} else {
                logger.info("上送埋点数据失败");
        	}
        	mshopApiEsbMSHOPG012001309RespEntity.setRspCd(MessageConst.RETURN_CODE_0);
        	mshopApiEsbMSHOPG012001309RespEntity.setRspMsg(MessageConst.RETURN_MSG_0000000000);

            logger.info(mshopApiEsbMSHOPG012001309RespEntity.getRspMsg());
            super.responseCommitSuccess(apiEsbConfig.getSysName(), resp, request, mshopApiEsbMSHOPG012001309RespEntity.getMshopApiEsbMSHOPG012001309RespEntityMap());
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            super.responseCommitError(apiEsbConfig.getSysName(), resp, request, MessageConst.RETURN_MSG_0000000001);
        }
    }

    /**
     * @调用页面跳转地址获取
     */
    @RequestMapping(value = "/api/esb/mshop/market/getPageJumpAddr/", method = RequestMethod.POST)
    public void call10ToMarket0012(HttpServletRequest request, HttpServletResponse resp) {

        try {
            // 解析请求参数
            Map<String, Object> reqMap = super.requestToMap(request);

            // 校验请求是否为空
            if (super.isEmpty(reqMap)) {
                logger.info(MessageConst.RETURN_MSG_0000000002);
                super.responseCommitError(apiEsbConfig.getSysName(), resp, request, MessageConst.RETURN_MSG_0000000002);
                return;
            }

            // 金信微金融--API接口层--ESB代理--金融微店--金融微店系统业务处理--页面跳转地址获取--应答--实体
            MshopApiEsbMSHOPG012001310ReqEntity mshopApiEsbMSHOPG012001310ReqEntity = new MshopApiEsbMSHOPG012001310ReqEntity(reqMap, apiEsbConfig.getRespCode(), apiEsbConfig.getRespMsg());

            // 金信微金融--API接口层--ESB代理--金融微店--金融微店系统业务处理--页面跳转地址获取--应答--实体
            MshopApiEsbMSHOPG012001310RespEntity mshopApiEsbMSHOPG012001310RespEntity = new MshopApiEsbMSHOPG012001310RespEntity(reqMap, apiEsbConfig.getRespCode(), apiEsbConfig.getRespMsg());

            // 校验请求IP白名单
            String requestIp = super.getIpAddress(request);
            if (!apiEsbConfig.getMpRequestIp().containsKey(requestIp)) {
                logger.info(MessageConst.RETURN_MSG_0000000010 + "--requestIp:" + requestIp);
                super.responseCommitError(apiEsbConfig.getSysName(), resp, request, MessageConst.RETURN_MSG_0000000010, mshopApiEsbMSHOPG012001310RespEntity.getMshopApiEsbMSHOPG012001310RespEntityMap());
                return;
            }

            // 校验请求重复
            if (cacheInterface.checkToken(mshopApiEsbMSHOPG012001310ReqEntity.getNonceStr())) {
                logger.info(MessageConst.RETURN_MSG_0000000003);
                super.responseCommitError(apiEsbConfig.getSysName(), resp, request, MessageConst.RETURN_MSG_0000000003, mshopApiEsbMSHOPG012001310RespEntity.getMshopApiEsbMSHOPG012001310RespEntityMap());
                return;
            }

            // 请求报文非空字段校验
            if (!mshopApiEsbMSHOPG012001310ReqEntity.checkIsEmpty()) {
                logger.info(mshopApiEsbMSHOPG012001310ReqEntity.getMessage());
                super.responseCommitError(apiEsbConfig.getSysName(), resp, request, MessageConst.RETURN_MSG_0000000006, mshopApiEsbMSHOPG012001310RespEntity.getMshopApiEsbMSHOPG012001310RespEntityMap());
                return;
            }

            // 规定最大长度的字段
            if (!mshopApiEsbMSHOPG012001310ReqEntity.checkOverBit()) {
                logger.info(mshopApiEsbMSHOPG012001310ReqEntity.getMessage());
                super.responseCommitError(apiEsbConfig.getSysName(), resp, request, MessageConst.RETURN_MSG_0000000009, mshopApiEsbMSHOPG012001310RespEntity.getMshopApiEsbMSHOPG012001310RespEntityMap());
                return;
            }

            mshopApiEsbMSHOPG012001310RespEntity.setRspCd(MessageConst.RETURN_CODE_0);
            mshopApiEsbMSHOPG012001310RespEntity.setRspMsg("校验成功，业务功能未开通");
            logger.info(mshopApiEsbMSHOPG012001310RespEntity.getRspMsg());
            super.responseCommitSuccess(apiEsbConfig.getSysName(), resp, request, mshopApiEsbMSHOPG012001310RespEntity.getMshopApiEsbMSHOPG012001310RespEntityMap());
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            super.responseCommitError(apiEsbConfig.getSysName(), resp, request, MessageConst.RETURN_MSG_0000000001);
        }
    }

    /**
     * @调用根据token信息获取客户要素信息
     */
    @RequestMapping(value = "/api/esb/mshop/custTag/custInfoByTokenId/", method = RequestMethod.POST)
    public void call11ToCustTag0003(HttpServletRequest request, HttpServletResponse resp) {

        try {
            // 解析请求参数
            Map<String, Object> reqMap = super.requestToMap(request);

            // 校验请求是否为空
            if (super.isEmpty(reqMap)) {
                logger.info(MessageConst.RETURN_MSG_0000000002);
                super.responseCommitError(apiEsbConfig.getSysName(), resp, request, MessageConst.RETURN_MSG_0000000002);
                return;
            }

            // 金信微金融--API接口层--ESB代理--金融微店--金融微店系统业务处理--根据token信息获取客户要素信息--应答--实体
            MshopApiEsbMSHOPG012001311ReqEntity mshopApiEsbMSHOPG012001311ReqEntity = new MshopApiEsbMSHOPG012001311ReqEntity(reqMap, apiEsbConfig.getRespCode(), apiEsbConfig.getRespMsg());

            // 金信微金融--API接口层--ESB代理--金融微店--金融微店系统业务处理--根据token信息获取客户要素信息--应答--实体
            MshopApiEsbMSHOPG012001311RespEntity mshopApiEsbMSHOPG012001311RespEntity = new MshopApiEsbMSHOPG012001311RespEntity(reqMap, apiEsbConfig.getRespCode(), apiEsbConfig.getRespMsg());

            // 校验请求IP白名单
            String requestIp = super.getIpAddress(request);
            if (!apiEsbConfig.getMpRequestIp().containsKey(requestIp)) {
                logger.info(MessageConst.RETURN_MSG_0000000010 + "--requestIp:" + requestIp);
                super.responseCommitError(apiEsbConfig.getSysName(), resp, request, MessageConst.RETURN_MSG_0000000010, mshopApiEsbMSHOPG012001311RespEntity.getMshopApiEsbMSHOPG012001311RespEntityMap());
                return;
            }

            // 校验请求重复
            if (cacheInterface.checkToken(mshopApiEsbMSHOPG012001311ReqEntity.getNonceStr())) {
                logger.info(MessageConst.RETURN_MSG_0000000003);
                super.responseCommitError(apiEsbConfig.getSysName(), resp, request, MessageConst.RETURN_MSG_0000000003, mshopApiEsbMSHOPG012001311RespEntity.getMshopApiEsbMSHOPG012001311RespEntityMap());
                return;
            }

            // 请求报文非空字段校验
            if (!mshopApiEsbMSHOPG012001311ReqEntity.checkIsEmpty()) {
                logger.info(mshopApiEsbMSHOPG012001311ReqEntity.getMessage());
                super.responseCommitError(apiEsbConfig.getSysName(), resp, request, MessageConst.RETURN_MSG_0000000006, mshopApiEsbMSHOPG012001311RespEntity.getMshopApiEsbMSHOPG012001311RespEntityMap());
                return;
            }

            // 规定最大长度的字段
            if (!mshopApiEsbMSHOPG012001311ReqEntity.checkOverBit()) {
                logger.info(mshopApiEsbMSHOPG012001311ReqEntity.getMessage());
                super.responseCommitError(apiEsbConfig.getSysName(), resp, request, MessageConst.RETURN_MSG_0000000009, mshopApiEsbMSHOPG012001311RespEntity.getMshopApiEsbMSHOPG012001311RespEntityMap());
                return;
            }

            String tokenId = mshopApiEsbMSHOPG012001311ReqEntity.getTokenId();
            Object obj = cacheInterface.get(RedisKeyConst.CON_APP_CUST_APPLET_COMPRS_MNG_CUSTINFO_TOKEN_KEY + tokenId);
            if(obj == null){
                logger.info("redis数据过期");
                super.responseCommitError(apiEsbConfig.getSysName(), resp, request, MessageConst.RETURN_MSG_0000000014, mshopApiEsbMSHOPG012001311RespEntity.getMshopApiEsbMSHOPG012001311RespEntityMap());
                return;
            }
            Map<String, Object> mpParam = (Map<String, Object>) obj;
            String phone = (String) mpParam.get("phone");  // 手机号
            String pidNo = (String) mpParam.get("pidNo");  // 身份证号
            String identCustName = (String) mpParam.get("identCustName"); // 客户姓名
            String custId = (String) mpParam.get("custId");  // 客户号
            String custMgrId = (String) mpParam.get("custMngId"); // 客户经理Id
            String idType = (String) mpParam.get("idType");  // 手机号

            mshopApiEsbMSHOPG012001311RespEntity.setCustName(identCustName);
            mshopApiEsbMSHOPG012001311RespEntity.setPhone(phone);
            mshopApiEsbMSHOPG012001311RespEntity.setIdNo(pidNo);
            mshopApiEsbMSHOPG012001311RespEntity.setCustMgrId(custMgrId);
            mshopApiEsbMSHOPG012001311RespEntity.setCustId(custId);
            mshopApiEsbMSHOPG012001311RespEntity.setIdType(idType);
            mshopApiEsbMSHOPG012001311RespEntity.setRspCd(MessageConst.RETURN_CODE_0);
            mshopApiEsbMSHOPG012001311RespEntity.setRspMsg(MessageConst.RETURN_MSG_2000000001);
            logger.info(mshopApiEsbMSHOPG012001311RespEntity.getRspMsg());
            super.responseCommitSuccess(apiEsbConfig.getSysName(), resp, request, mshopApiEsbMSHOPG012001311RespEntity.getMshopApiEsbMSHOPG012001311RespEntityMap());
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            super.responseCommitError(apiEsbConfig.getSysName(), resp, request, MessageConst.RETURN_MSG_0000000001);
        }
    }

    /**
     * @调用根据客户要素信息获取url地址
     */
    @RequestMapping(value = "/api/esb/mshop/custTag/tokenIdByCustInfo/", method = RequestMethod.POST)
    public void call13ToCustTag0005(HttpServletRequest request, HttpServletResponse resp) {

        try {
            // 解析请求参数
            Map<String, Object> reqMap = super.requestToMap(request);

            // 校验请求是否为空
            if (super.isEmpty(reqMap)) {
                logger.info(MessageConst.RETURN_MSG_0000000002);
                super.responseCommitError(apiEsbConfig.getSysName(), resp, request, MessageConst.RETURN_MSG_0000000002);
                return;
            }

            // 金信微金融--API接口层--ESB代理--金融微店--金融微店系统业务处理--根据客户要素信息获取url地址--应答--实体
            MshopApiEsbMSHOPG012001313ReqEntity mshopApiEsbMSHOPG012001313ReqEntity = new MshopApiEsbMSHOPG012001313ReqEntity(reqMap, apiEsbConfig.getRespCode(), apiEsbConfig.getRespMsg());

            // 金信微金融--API接口层--ESB代理--金融微店--金融微店系统业务处理--根据客户要素信息获取url地址--应答--实体
            MshopApiEsbMSHOPG012001313RespEntity mshopApiEsbMSHOPG012001313RespEntity = new MshopApiEsbMSHOPG012001313RespEntity(reqMap, apiEsbConfig.getRespCode(), apiEsbConfig.getRespMsg());

            // 校验请求IP白名单
            String requestIp = super.getIpAddress(request);
            if (!apiEsbConfig.getMpRequestIp().containsKey(requestIp)) {
                logger.info(MessageConst.RETURN_MSG_0000000010 + "--requestIp:" + requestIp);
                super.responseCommitError(apiEsbConfig.getSysName(), resp, request, MessageConst.RETURN_MSG_0000000010, mshopApiEsbMSHOPG012001313RespEntity.getMshopApiEsbMSHOPG012001313RespEntityMap());
                return;
            }

            // 校验请求重复
            if (cacheInterface.checkToken(mshopApiEsbMSHOPG012001313ReqEntity.getNonceStr())) {
                logger.info(MessageConst.RETURN_MSG_0000000003);
                super.responseCommitError(apiEsbConfig.getSysName(), resp, request, MessageConst.RETURN_MSG_0000000003, mshopApiEsbMSHOPG012001313RespEntity.getMshopApiEsbMSHOPG012001313RespEntityMap());
                return;
            }

            // 请求报文非空字段校验
            if (!mshopApiEsbMSHOPG012001313ReqEntity.checkIsEmpty()) {
                logger.info(mshopApiEsbMSHOPG012001313ReqEntity.getMessage());
                super.responseCommitError(apiEsbConfig.getSysName(), resp, request, MessageConst.RETURN_MSG_0000000006, mshopApiEsbMSHOPG012001313RespEntity.getMshopApiEsbMSHOPG012001313RespEntityMap());
                return;
            }

            // 规定最大长度的字段
            if (!mshopApiEsbMSHOPG012001313ReqEntity.checkOverBit()) {
                logger.info(mshopApiEsbMSHOPG012001313ReqEntity.getMessage());
                super.responseCommitError(apiEsbConfig.getSysName(), resp, request, MessageConst.RETURN_MSG_0000000009, mshopApiEsbMSHOPG012001313RespEntity.getMshopApiEsbMSHOPG012001313RespEntityMap());
                return;
            }

            String tokenId32 = super.getTokenId32();
            // 存入redis
            Map<String, Object> mpParamRedis = new HashMap<String, Object>();
            mpParamRedis.put("phone", mshopApiEsbMSHOPG012001313ReqEntity.getPhone());
            mpParamRedis.put("pidNo", mshopApiEsbMSHOPG012001313ReqEntity.getIdNo());
            mpParamRedis.put("identCustName", mshopApiEsbMSHOPG012001313ReqEntity.getCustName());
            mpParamRedis.put("custId", mshopApiEsbMSHOPG012001313ReqEntity.getCustId());
            mpParamRedis.put("custMngId", apiEsbConfig.getMobileBankCustMngId());
            mpParamRedis.put("idType", mshopApiEsbMSHOPG012001313ReqEntity.getIdType());
            mpParamRedis.put("ori", mshopApiEsbMSHOPG012001313ReqEntity.getChannNo());
            cacheInterface.set(
                    RedisKeyConst.CON_APP_CUST_APPLET_COMPRS_MNG_CUSTINFO_TOKEN_KEY + tokenId32,
                    mpParamRedis,
                    RedisKeyConst.CON_APP_CUST_APPLET_COMPRS_MNG_CUSTINFO_TOKEN_KEY_TIME_OUT);
            mshopApiEsbMSHOPG012001313RespEntity.setOriId(apiEsbConfig.getOriginalId());
            mshopApiEsbMSHOPG012001313RespEntity.setUrl(apiEsbConfig.getInfoUrl() + "?tokenId=" + tokenId32);
            mshopApiEsbMSHOPG012001313RespEntity.setRspCd(MessageConst.RETURN_CODE_0);
            mshopApiEsbMSHOPG012001313RespEntity.setRspMsg(MessageConst.RETURN_MSG_0000000000);
            logger.info(mshopApiEsbMSHOPG012001313RespEntity.getRspMsg());
            super.responseCommitSuccess(apiEsbConfig.getSysName(), resp, request, mshopApiEsbMSHOPG012001313RespEntity.getMshopApiEsbMSHOPG012001313RespEntityMap());
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            super.responseCommitError(apiEsbConfig.getSysName(), resp, request, MessageConst.RETURN_MSG_0000000001);
        }
    }

    /**
     * @调用外呼推送客户经理消息
     */
    @RequestMapping(value = "/api/esb/mshop/outbound/pushNews/", method = RequestMethod.POST)
    public void call14ToPushNews0001(HttpServletRequest request, HttpServletResponse resp) {

        try {
            // 解析请求参数
            Map<String, Object> reqMap = super.requestToMap(request);

            // 校验请求是否为空
            if (super.isEmpty(reqMap)) {
                logger.info(MessageConst.RETURN_MSG_0000000002);
                super.responseCommitError(apiEsbConfig.getSysName(), resp, request, MessageConst.RETURN_MSG_0000000002);
                return;
            }

            // 金信微金融--API接口层--ESB代理--金融微店--金融微店系统业务处理--外呼推送客户经理消息--应答--实体
            MshopApiEsbMSHOPG012001314ReqEntity mshopApiEsbMSHOPG012001314ReqEntity = new MshopApiEsbMSHOPG012001314ReqEntity(reqMap, apiEsbConfig.getRespCode(), apiEsbConfig.getRespMsg());

            // 金信微金融--API接口层--ESB代理--金融微店--金融微店系统业务处理--外呼推送客户经理消息--应答--实体
            MshopApiEsbMSHOPG012001314RespEntity mshopApiEsbMSHOPG012001314RespEntity = new MshopApiEsbMSHOPG012001314RespEntity(reqMap, apiEsbConfig.getRespCode(), apiEsbConfig.getRespMsg());

            // 校验请求IP白名单
            String requestIp = super.getIpAddress(request);
            if (!apiEsbConfig.getMpRequestIp().containsKey(requestIp)) {
                logger.info(MessageConst.RETURN_MSG_0000000010 + "--requestIp:" + requestIp);
                super.responseCommitError(apiEsbConfig.getSysName(), resp, request, MessageConst.RETURN_MSG_0000000010, mshopApiEsbMSHOPG012001314RespEntity.getMshopApiEsbMSHOPG012001314RespEntityMap());
                return;
            }

            // 校验请求重复
            if (cacheInterface.checkToken(mshopApiEsbMSHOPG012001314ReqEntity.getNonceStr())) {
                logger.info(MessageConst.RETURN_MSG_0000000003);
                super.responseCommitError(apiEsbConfig.getSysName(), resp, request, MessageConst.RETURN_MSG_0000000003, mshopApiEsbMSHOPG012001314RespEntity.getMshopApiEsbMSHOPG012001314RespEntityMap());
                return;
            }

            // 请求报文非空字段校验
            if (!mshopApiEsbMSHOPG012001314ReqEntity.checkIsEmpty()) {
                logger.info(mshopApiEsbMSHOPG012001314ReqEntity.getMessage());
                super.responseCommitError(apiEsbConfig.getSysName(), resp, request, MessageConst.RETURN_MSG_0000000006, mshopApiEsbMSHOPG012001314RespEntity.getMshopApiEsbMSHOPG012001314RespEntityMap());
                return;
            }

            // 规定最大长度的字段
            if (!mshopApiEsbMSHOPG012001314ReqEntity.checkOverBit()) {
                logger.info(mshopApiEsbMSHOPG012001314ReqEntity.getMessage());
                super.responseCommitError(apiEsbConfig.getSysName(), resp, request, MessageConst.RETURN_MSG_0000000009, mshopApiEsbMSHOPG012001314RespEntity.getMshopApiEsbMSHOPG012001314RespEntityMap());
                return;
            }
            Map<String, Object> mapRspParam = mshopDockInsideDirectcInfsPushOutboundInterface
                    .PushOutbound(mshopApiEsbMSHOPG012001314ReqEntity.getMshopApiEsbMSHOPG012001314ReqEntityMap());
            if (mapRspParam != null){
                Map<String, Object> head = (Map<String, Object>) mapRspParam.get("Head");
                if ("S".equals(head.get("RspSt"))){
                    mshopApiEsbMSHOPG012001314RespEntity.setRspCd(MessageConst.RETURN_CODE_0);
                    mshopApiEsbMSHOPG012001314RespEntity.setRspMsg("交易成功");
                    logger.info(mshopApiEsbMSHOPG012001314RespEntity.getRspMsg());
                    super.responseCommitSuccess(apiEsbConfig.getSysName(), resp, request, mshopApiEsbMSHOPG012001314RespEntity.getMshopApiEsbMSHOPG012001314RespEntityMap());
                }else {
                    mshopApiEsbMSHOPG012001314RespEntity.setRspCd(MessageConst.RETURN_CODE_1);
                    mshopApiEsbMSHOPG012001314RespEntity.setRspMsg(head.get("RspMsg").toString());
                    logger.info(mshopApiEsbMSHOPG012001314RespEntity.getRspMsg());
                    super.responseCommitError(apiEsbConfig.getSysName(), resp, request, MessageConst.RETURN_MSG_0000000001);
                }
            }else {
                super.responseCommitError(apiEsbConfig.getSysName(), resp, request, MessageConst.RETURN_MSG_0000000001);
            }
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            super.responseCommitError(apiEsbConfig.getSysName(), resp, request, MessageConst.RETURN_MSG_0000000001);
        }
    }

}
