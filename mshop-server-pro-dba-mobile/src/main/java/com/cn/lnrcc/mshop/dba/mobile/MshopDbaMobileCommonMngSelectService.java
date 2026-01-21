package com.cn.lnrcc.mshop.dba.mobile;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.dubbo.config.annotation.Reference;
import org.apache.dubbo.config.annotation.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import com.cn.lnrcc.mshop.config.DbaMobileConfig;
import com.cn.lnrcc.mshop.plug.redis.CacheInterface;
import com.cn.lnrcc.utils.json.JsonUtil;
import com.cn.lnrcc.mshop.bean.mobile.ImBranch;
import com.cn.lnrcc.mshop.bean.mobile.TblCommonCodeValue;
import com.cn.lnrcc.mshop.bean.mobile.TblCommonCodeValueKey;
import com.cn.lnrcc.mshop.bean.mobile.TblCustMngExtendFuncSign;
import com.cn.lnrcc.mshop.bean.mobile.TblCustMngExtendFuncSignKey;
import com.cn.lnrcc.mshop.bean.mobile.TblQrcodeJumpParam;
import com.cn.lnrcc.mshop.common.MessageConst;
import com.cn.lnrcc.mshop.common.RedisKeyConst;
import com.cn.lnrcc.mshop.config.DbaMobileConfig;
import com.cn.lnrcc.mshop.dba.mobile.base.*;

/**
 * @金信微金融数据层手机端通用管理业务层
 * @author 包洪利
 */
@Service(interfaceClass = MshopDbaMobileCommonMngSelectInterface.class, timeout = 120000)
@Component
public class MshopDbaMobileCommonMngSelectService extends MshopDbaMobileCommonMngSelectBaseService implements MshopDbaMobileCommonMngSelectInterface {

    private final static Logger logger = LoggerFactory.getLogger(MshopDbaMobileCommonMngSelectService.class);

    /** 数据层--mshop数据层手机端服务群配置 */
    @Autowired
    private DbaMobileConfig dbaMobileConfig;

    /** Redis缓存服务 */
    @Reference(timeout = 120000)
    private CacheInterface cacheInterface;
	
	/**
	 * @根据定量ID获取码值信息
	 * @param appId 应用ID
	 * @param typeDiff 类型区分
	 * @return
	 * @throws Exception
	 */
	public Map<String, Object> getCodeValueInfo(String appId, String typeDiff, String constId) throws Exception {

        logger.info("根据定量ID获取码值信息业务开始--appId:" + appId + "--typeDiff:" + typeDiff + "--constId:" + constId);
		Map<String, Object> mpResp = new HashMap<String, Object>();
		
		Object obj = cacheInterface.hget(RedisKeyConst.DBA_MOBILE_CODE_VALUE_KEY + appId + typeDiff, RedisKeyConst.DBA_MOBILE_CODE_VALUE_FEILD + constId);
		if (obj == null) {
			
			if (super.isNotEmpty(constId)) {
				TblCommonCodeValueKey tblCommonCodeValueKey = new TblCommonCodeValueKey();
				tblCommonCodeValueKey.setAppId(appId);
				tblCommonCodeValueKey.setTypeDiff(typeDiff);
				tblCommonCodeValueKey.setConstId(constId);
				TblCommonCodeValue tblCommonCodeValue = super.tblCommonCodeValueMapper.selectByPrimaryKey(tblCommonCodeValueKey);
				if (tblCommonCodeValue == null) {
			        logger.info(MessageConst.RETURN_MSG_2000000003);
					mpResp.put("errorCode", MessageConst.RETURN_CODE_1);
					mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000000003);
			        return mpResp;
				} else {
					Map<String, Object> mpParam = new HashMap<String, Object>();
				    mpParam.put("typeDiff", tblCommonCodeValue.getTypeDiff());
				    mpParam.put("typeDiffName", tblCommonCodeValue.getTypeDiffName());
				    mpParam.put("constId", tblCommonCodeValue.getConstId());
				    mpParam.put("constName", tblCommonCodeValue.getConstName());
				    mpParam.put("constValue", tblCommonCodeValue.getConstValue());
					cacheInterface.hset(RedisKeyConst.DBA_MOBILE_CODE_VALUE_KEY + appId + typeDiff,
							RedisKeyConst.DBA_MOBILE_CODE_VALUE_FEILD + constId, mpParam, RedisKeyConst.DBA_MOBILE_CODE_VALUE_TIME_OUT);
					mpResp = mpParam;
				}
			} else {
				Map<String, Object> mpParam = new HashMap<String, Object>();
				mpParam.put("appId", appId);
				mpParam.put("typeDiff", typeDiff);
				List<Map<String, Object>> lstCodeValueInfo = super.tblCommonCodeValueMapper.selectCodeValueInfoByTypeDiff(mpParam);
				if (lstCodeValueInfo != null && lstCodeValueInfo.size() > 0) {
					for (Map<String, Object> mpCodeValueInfo : lstCodeValueInfo) {
						String constId0 = (String) mpCodeValueInfo.get("constId");
						if (constId.equals(constId0)) {
							mpResp = mpCodeValueInfo;
						}
						cacheInterface.hset(RedisKeyConst.DBA_MOBILE_CODE_VALUE_KEY + appId + typeDiff,
								RedisKeyConst.DBA_MOBILE_CODE_VALUE_FEILD + constId0, mpCodeValueInfo, RedisKeyConst.DBA_MOBILE_CODE_VALUE_TIME_OUT);
					}
				}
			}

		} else {
			mpResp = (Map<String, Object>) obj;
		}

        // 返回状态码
        mpResp.put("errorCode", MessageConst.RETURN_CODE_0);
        // 业务状态码
        mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000000001);
        logger.info("根据定量ID获取码值信息业务结束");
        return mpResp;
	}
	
	/**
	 * @根据跳转ID获取二维码跳转参数
	 * @param jumpId 跳转ID
	 * @return
	 * @throws Exception
	 */
	public Map<String, Object> getQRCodeJumpParam(String jumpId) throws Exception {

        logger.info("根据跳转ID获取二维码跳转参数业务开始--jumpId:" + jumpId);
		Map<String, Object> mpResp = new HashMap<String, Object>();
		
		Object obj = cacheInterface.get(RedisKeyConst.DBA_MOBILE_JUMP_QRCODE_KEY + jumpId);
		if (obj == null) {
			TblQrcodeJumpParam tblQrcodeJumpParam = super.tblQrcodeJumpParamMapper.selectByPrimaryKey(jumpId);
			if (tblQrcodeJumpParam == null) {
		        logger.info(MessageConst.RETURN_MSG_2000000003);
				mpResp.put("errorCode", MessageConst.RETURN_CODE_1);
				mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000000003);
		        return mpResp;
			} else {
				// 使用标识 0-使用
				if (!"0".equals(tblQrcodeJumpParam.getUseIdent())) {
			        logger.info(MessageConst.RETURN_MSG_2000130001);
					mpResp.put("errorCode", MessageConst.RETURN_CODE_1);
					mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000130001);
			        return mpResp;
				}
				// 业务类型 1-小程序 2-开放平台H5
				mpResp.put("serviceType", tblQrcodeJumpParam.getServiceType());
				// 跳转名称
			    mpResp.put("jumpName", tblQrcodeJumpParam.getJumpName());
				// 跳转地址
			    mpResp.put("jumpAddr", tblQrcodeJumpParam.getJumpAddr());
				// 跳转路由
			    if ("2".equals(tblQrcodeJumpParam.getServiceType())) {
				    mpResp.put("jumpRoute", tblQrcodeJumpParam.getJumpRoute());
			    }
				// 业务埋点
			    if (super.isNotEmpty(tblQrcodeJumpParam.getServiceBurypt())) {
				    Map<String, Object> mpRespCodeValue = this.getCodeValueInfo("MSHOP", "1003", tblQrcodeJumpParam.getServiceBurypt());
				    if (MessageConst.RETURN_CODE_0.equals(mpRespCodeValue.get("errorCode"))) {
					    mpResp.put("serviceBurypt", tblQrcodeJumpParam.getServiceBurypt());
					    mpResp.put("serviceName", mpRespCodeValue.get("constValue"));
				    }
			    }
				// 时效埋点
			    if (super.isNotEmpty(tblQrcodeJumpParam.getPeroftmBurypt())) {
				    Map<String, Object> mpRespCodeValue = this.getCodeValueInfo("MSHOP", "1003", tblQrcodeJumpParam.getPeroftmBurypt());
				    if (MessageConst.RETURN_CODE_0.equals(mpRespCodeValue.get("errorCode"))) {
					    mpResp.put("peroftmBurypt", tblQrcodeJumpParam.getPeroftmBurypt());
					    mpResp.put("peroftmName", mpRespCodeValue.get("constValue"));
				    }
			    }
				cacheInterface.set(RedisKeyConst.DBA_MOBILE_JUMP_QRCODE_KEY + jumpId, mpResp, RedisKeyConst.DBA_MOBILE_JUMP_QRCODE_TIME_OUT);
			}
		} else {
			mpResp = (Map<String, Object>) obj;
		}

        // 返回状态码
        mpResp.put("errorCode", MessageConst.RETURN_CODE_0);
        // 业务状态码
        mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000000001);
        logger.info("根据跳转ID获取二维码跳转参数业务结束");
        return mpResp;
	}
	
	/**
	 * @获取营销二维码类别列表
	 * @param jumpId 跳转ID
	 * @param ori 来源渠道
	 * @return
	 * @throws Exception
	 */
	public Map<String, Object> getMarketQRCodeTypeList(String jumpId, String ori) throws Exception {

        logger.info("获取营销二维码类别列表业务开始--jumpId:" + jumpId + "--ori:" + ori);
		Map<String, Object> mpResp = new HashMap<String, Object>();
		
		if (super.isEmpty(jumpId)) {
			Object obj = cacheInterface.get(RedisKeyConst.DBA_MOBILE_MARKET_QRCODE_TYPE_KEY + ori);
			if (obj == null) {
				Map<String, Object> mpParam = new HashMap<String, Object>();
				// 来源渠道
				mpParam.put("ori", ori);
				List<Map<String, Object>> lstMarketQRCodeType = super.tblQrcodeJumpParamMapper.selectMarketQRCodeTypeList(mpParam);
				if (lstMarketQRCodeType == null) {
			        logger.info(MessageConst.RETURN_MSG_2000000003);
					mpResp.put("errorCode", MessageConst.RETURN_CODE_1);
					mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000000003);
			        return mpResp;
				} else {
					cacheInterface.set(RedisKeyConst.DBA_MOBILE_MARKET_QRCODE_TYPE_KEY + ori, lstMarketQRCodeType, RedisKeyConst.DBA_MOBILE_MARKET_QRCODE_TYPE_TIME_OUT);

					// 营销二维码类别列表
			        mpResp.put("marketQRCodeTypeList", lstMarketQRCodeType);
				}
			} else {
				// 营销二维码类别列表
		        mpResp.put("marketQRCodeTypeList", (List<Map<String, Object>>) obj);
			}
		} else {
			Object obj = cacheInterface.get(RedisKeyConst.DBA_MOBILE_MARKET_QRCODE_TYPE_KEY + ori + jumpId);
			if (obj == null) {
				Map<String, Object> mpParam = new HashMap<String, Object>();
				// 跳转组ID
				mpParam.put("jumpGroup", jumpId);
				// 来源渠道
				mpParam.put("ori", ori);
				List<Map<String, Object>> lstMarketQRCodeType = super.tblQrcodeJumpParamMapper.selectMarketQRCodeTypeListByJumpGroup(mpParam);
				if (lstMarketQRCodeType == null) {
			        logger.info(MessageConst.RETURN_MSG_2000000003);
					mpResp.put("errorCode", MessageConst.RETURN_CODE_1);
					mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000000003);
			        return mpResp;
				} else {
					cacheInterface.set(RedisKeyConst.DBA_MOBILE_MARKET_QRCODE_TYPE_KEY + ori + jumpId, lstMarketQRCodeType, RedisKeyConst.DBA_MOBILE_MARKET_QRCODE_TYPE_TIME_OUT);

					// 营销二维码类别列表
			        mpResp.put("marketQRCodeTypeList", lstMarketQRCodeType);
				}
			} else {
				// 营销二维码类别列表
		        mpResp.put("marketQRCodeTypeList", (List<Map<String, Object>>) obj);
			}
		}
		
        // 返回状态码
        mpResp.put("errorCode", MessageConst.RETURN_CODE_0);
        // 业务状态码
        mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000000001);
        logger.info("获取营销二维码类别列表业务结束");
        return mpResp;
	}
	
	/**
	 * @获取客户经理扩展功能签约信息
	 * @param serviceIdent 业务标识 码值表（1012-业务标识）1-产品超市
	 * @param wechatAppId 微信APPID
	 * @param wechatOpenId 微信OPENID
	 * @return
	 * @throws Exception
	 */
	public TblCustMngExtendFuncSign getCustMngExtendFuncSignInfo(String serviceIdent, String wechatAppId, String wechatOpenId) throws Exception {

        logger.info("获取营销二维码类别列表业务开始--serviceIdent:" + serviceIdent + "--wechatAppId:" + wechatAppId + "--wechatOpenId:" + wechatOpenId);
		
		Object obj = cacheInterface.get(RedisKeyConst.DBA_MOBILE_CUST_MNG_EXTEND_FUNC_KEY + serviceIdent + wechatAppId + wechatOpenId);
		if (obj == null) {
	        TblCustMngExtendFuncSignKey tblCustMngExtendFuncSignKey = new TblCustMngExtendFuncSignKey();
	        // 业务标识 码值表（1012-业务标识）1-产品超市
	        tblCustMngExtendFuncSignKey.setServiceIdent(serviceIdent);
	        // 微信APPID
	        tblCustMngExtendFuncSignKey.setWechatAppId(wechatAppId);
	        // 微信OPENID
	        tblCustMngExtendFuncSignKey.setWechatOpenId(wechatOpenId);
	        TblCustMngExtendFuncSign tblCustMngExtendFuncSign = super.selectByPrimaryKeyTblCustMngExtendFuncSignMapper(tblCustMngExtendFuncSignKey);
	        if (tblCustMngExtendFuncSign == null) {
	            logger.info(MessageConst.RETURN_MSG_2000130002);
	            return null;
			} else {
				cacheInterface.set(RedisKeyConst.DBA_MOBILE_CUST_MNG_EXTEND_FUNC_KEY + serviceIdent + wechatAppId + wechatOpenId, 
						JsonUtil.beanToJson(tblCustMngExtendFuncSign), RedisKeyConst.DBA_MOBILE_CUST_MNG_EXTEND_FUNC_TIME_OUT);
				return tblCustMngExtendFuncSign;
			}
		} else {
			return (TblCustMngExtendFuncSign) JsonUtil.jsonToObject((String) obj, TblCustMngExtendFuncSign.class);
		}
	}
}
