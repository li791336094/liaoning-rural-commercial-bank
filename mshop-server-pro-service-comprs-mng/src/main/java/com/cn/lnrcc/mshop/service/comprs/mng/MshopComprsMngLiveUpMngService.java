package com.cn.lnrcc.mshop.service.comprs.mng;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.dubbo.config.annotation.Reference;
import org.apache.dubbo.config.annotation.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.cn.lnrcc.mshop.bean.mobile.TblCustRtimeTakenm;
import com.cn.lnrcc.mshop.common.CommonsConst;
import com.cn.lnrcc.mshop.common.MessageConst;
import com.cn.lnrcc.mshop.common.RedisKeyConst;
import com.cn.lnrcc.mshop.config.ServiceComprsMngConfig;
import com.cn.lnrcc.mshop.dba.mobile.MshopDbaMobileLiveUpMngSelectInterface;
import com.cn.lnrcc.mshop.dba.mobile.MshopDbaMobileOrgMngSelectInterface;
import com.cn.lnrcc.mshop.dock.esb.bss.MshopDockEsbBSSC0220021Interface;
import com.cn.lnrcc.mshop.dock.esb.bss.MshopDockEsbBSSC0220025Interface;
import com.cn.lnrcc.mshop.dock.esb.bss.MshopDockEsbBSSC0230020Interface;
import com.cn.lnrcc.mshop.dock.esb.cbs.MshopDockEsbCBSC0130001Interface;
import com.cn.lnrcc.mshop.dock.esb.cbs.MshopDockEsbCBSS0130006Interface;
import com.cn.lnrcc.mshop.dock.esb.entity.bss.MshopDockEsbBSSC022002104ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.bss.MshopDockEsbBSSC022002104RespEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.bss.MshopDockEsbBSSC022002501ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.bss.MshopDockEsbBSSC022002501RespEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.bss.MshopDockEsbBSSC023002003ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.bss.MshopDockEsbBSSC023002003RespEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.bss.MshopDockEsbBSSC023002004ListRespEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.bss.MshopDockEsbBSSC023002004ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.bss.MshopDockEsbBSSC023002004RespEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.cbs.MshopDockEsbCBSC013000120ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.cbs.MshopDockEsbCBSC013000120RespEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.cbs.MshopDockEsbCBSS013000602JigxinxmcRespEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.cbs.MshopDockEsbCBSS013000602ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.cbs.MshopDockEsbCBSS013000602RespEntity;
import com.cn.lnrcc.mshop.dock.inside.directc.open.MshopDockInsideDirectcOpenQueryInterface;
import com.cn.lnrcc.mshop.plug.redis.CacheInterface;

/**
 * @金信微金融综合管理排队管理服务类
 * @author 包洪利
 */
@Service(interfaceClass = MshopComprsMngLiveUpMngInterface.class)
@Component
public class MshopComprsMngLiveUpMngService extends MshopComprsMngCommonService implements MshopComprsMngLiveUpMngInterface {

	private final static Logger logger = LoggerFactory.getLogger(MshopComprsMngLiveUpMngService.class);

    /** 业务层--消息推送平台业务层管理服务群模块配置 */
    @Autowired
    private ServiceComprsMngConfig serviceComprsMngConfig;

	/** Redis缓存操作类 */
	@Reference(timeout = 120000)
	private CacheInterface cacheInterface;

	/** 金信微金融--对接服务层--ESB代理--智能厅堂系统--网点服务--服务接口 */
	@Reference(timeout = 120000)
	private MshopDockEsbBSSC0220025Interface mshopDockEsbBSSC0220025Interface;

	/** 金信微金融--对接服务层--ESB代理--智能厅堂系统--网点服务--服务接口 */
	@Reference(timeout = 120000)
	private MshopDockEsbBSSC0230020Interface mshopDockEsbBSSC0230020Interface;

    /** 金信微金融数据层手机端机构管理接口 */
    @Reference(timeout = 120000)
    private MshopDbaMobileOrgMngSelectInterface mshopDbaMobileOrgMngSelectInterface;
	
	/** 金信微金融--对接服务层--ESB代理--智能厅堂系统--网点服务--服务接口 */
	@Reference(timeout = 120000)
	private MshopDockEsbBSSC0220021Interface mshopDockEsbBSSC0220021Interface;

	/** 金信微金融--对接服务层--ESB代理--核心业务系统--机构信息查询--服务接口 */
	@Reference(timeout = 120000)
	private MshopDockEsbCBSS0130006Interface mshopDockEsbCBSS0130006Interface;

    /** 金信微金融数据层手机端排队管理接口 */
    @Reference(timeout = 120000)
    private MshopDbaMobileLiveUpMngSelectInterface mshopDbaMobileLiveUpMngSelectInterface;

    /** 金信微金融--对接服务层--ESB代理--核心业务系统--对私客户信息查询--服务接口 */
    @Reference(timeout = 120000)
    private MshopDockEsbCBSC0130001Interface mshopDockEsbCBSC0130001Interface;
    
    /** 金信微金融--对接服务层--内部直连--开放平台--查询--服务接口 */
    @Reference(timeout = 120000)
    private MshopDockInsideDirectcOpenQueryInterface mshopDockInsideDirectcOpenQueryInterface;
	
    /**
     * @客户实时排队取号
  	 * @param mpParam 请求参数
  	 * @return
  	 * @throws Exception
     */
    public Map<String, Object> custRtimeLiveUpTakenm(Map<String, Object> mpParam) throws Exception {
        logger.info("客户实时排队取号业务开始");
		Map<String, Object> mpResp = new HashMap<String, Object>();

    	// 商户号
    	String mchntNo = (String) mpParam.get("mchntNo");
    	// 微信APPID
    	String appId = (String) mpParam.get("appId");
    	// 客户唯一标识
    	String custTokenId = (String) mpParam.get("custTokenId");
    	// 客户手机号
    	String custPhone = (String) mpParam.get("custPhone");
    	// 机构号
    	String orgNo = (String) mpParam.get("orgNo");
    	// 设备唯一标识
//    	String deviceUniqueIdent = (String) mpParam.get("deviceUniqueIdent");
    	String deviceUniqueIdent = orgNo + serviceComprsMngConfig.getCustDeviceId();
    	// 业务ID
    	String serviceId = (String) mpParam.get("serviceId");
    	// 综合评级
    	String comprsGrade = (String) mpParam.get("comprsGrade");
    	// 客户号
    	String custNo = (String) mpParam.get("custNo");
    	// 账号
    	String acctNo = (String) mpParam.get("acctNo");
    	// 证件类型
    	String certType = (String) mpParam.get("certType");
    	// 证件号码
    	String certNumber = (String) mpParam.get("certNumber");
    	
        try {

        	Map<String, Object> mpCustRtimeLiveUpInfo = this.queryCustRtimeLiveUpInfo(mpParam);
        	
    		// 等待人数小于等于0时默认重新排队
        	if (MessageConst.RETURN_CODE_1.equals(mpCustRtimeLiveUpInfo.get("errorCode"))
        			|| MessageConst.RETURN_CODE_2.equals(mpCustRtimeLiveUpInfo.get("errorCode"))
        			|| mpCustRtimeLiveUpInfo.get("waitNemop") == null
        			|| "A".equals(mpCustRtimeLiveUpInfo.get("waitNemop").toString())
        			|| super.compareTo(mpCustRtimeLiveUpInfo.get("waitNemop").toString(), "0") <= 0) {
        		
        		// 是否开启机构签到校验 0-开启 1-不开启
        		if ("0".equals(serviceComprsMngConfig.getCoreOrgCheck())) {
        			String hhmmss = super.getHhmmss();
        			if (!super.compareCount(hhmmss, serviceComprsMngConfig.getOutletsDobusiStartTime())
        					&& super.compareCount(hhmmss, serviceComprsMngConfig.getOutletsDobusiEndTime())) {
                        logger.info(MessageConst.RETURN_MSG_2000110002);
                        // 返回状态码
                		mpResp.put("errorCode", MessageConst.RETURN_CODE_2);
                        // 业务状态码
                        mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000110002);
                        return mpResp;
        			}
        			
            		// 判断核心机构是否是签到状态， 签到状态时允许实时取号
            		MshopDockEsbCBSS013000602ReqEntity mshopDockEsbCBSS013000602ReqEntity = new MshopDockEsbCBSS013000602ReqEntity();
            		// 机构号
            		mshopDockEsbCBSS013000602ReqEntity.setJigouhao(orgNo);
            		// 起始笔数
            		mshopDockEsbCBSS013000602ReqEntity.setQishibis("0");
            		// 查询笔数
            		mshopDockEsbCBSS013000602ReqEntity.setChxunbis("20");
            		// 交易机构
            		mshopDockEsbCBSS013000602ReqEntity.setJiaoyijg(orgNo);

            		MshopDockEsbCBSS013000602RespEntity mshopDockEsbCBSS013000602RespEntity = mshopDockEsbCBSS0130006Interface.call02To5314(mshopDockEsbCBSS013000602ReqEntity);
                	if (mshopDockEsbCBSS013000602RespEntity == null
                			|| !MessageConst.ESB_RSP_ST_S.equals(mshopDockEsbCBSS013000602RespEntity.getRspSt())) {
                        logger.info(MessageConst.RETURN_MSG_2000110002);
                        // 返回状态码
                		mpResp.put("errorCode", MessageConst.RETURN_CODE_2);
                        // 业务状态码
                        mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000110002);
                        return mpResp;
                	} else {
            			List<MshopDockEsbCBSS013000602JigxinxmcRespEntity> lstMshopDockEsbCBSS013000602JigxinxmcRespEntity =
            					mshopDockEsbCBSS013000602RespEntity.getLstMshopDockEsbCBSS013000602JigxinxmcRespEntity();
            			if (lstMshopDockEsbCBSS013000602JigxinxmcRespEntity == null || lstMshopDockEsbCBSS013000602JigxinxmcRespEntity.size() == 0) {
                            logger.info(MessageConst.RETURN_MSG_2000110002);
                            // 返回状态码
                    		mpResp.put("errorCode", MessageConst.RETURN_CODE_2);
                            // 业务状态码
                            mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000110002);
                            return mpResp;
            			}
            			MshopDockEsbCBSS013000602JigxinxmcRespEntity mshopDockEsbCBSS013000602JigxinxmcRespEntity = lstMshopDockEsbCBSS013000602JigxinxmcRespEntity.get(0);
            			// 机构开机标志 0-日初准备; 1-已开机; 2-已关机; B-总行授权开机;
            			// 机构启用状态 0-已启用; 1-已停用; 2-未启用; 3-撤并中;
            			if ("1".equals(mshopDockEsbCBSS013000602JigxinxmcRespEntity.getJigkjbzh())
            					&& "0".equals(mshopDockEsbCBSS013000602JigxinxmcRespEntity.getJgouztai())) {
            			} else {
                            logger.info(MessageConst.RETURN_MSG_2000110002);
                            // 返回状态码
                    		mpResp.put("errorCode", MessageConst.RETURN_CODE_2);
                            // 业务状态码
                            mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000110002);
                            return mpResp;
            			}
                	}
        		}
        		
        		String rtimeTakenmId = super.increaseLiveUpTakenmInfo(appId, custTokenId, orgNo, custPhone, serviceId, 
        				CommonsConst.SUBS_CHAGENO_IDENT_0, null, deviceUniqueIdent, null, certNumber, CommonsConst.TAKENM_CHANNEL_0);

            	// 客户姓名
            	String custSname = null;
            	// 手机号
            	String phone = null;
            	// 用户类型
            	String userType = CommonsConst.USER_TYPE_1;
        		
            	MshopDockEsbBSSC022002501ReqEntity mshopDockEsbBSSC022002501ReqEntity = new MshopDockEsbBSSC022002501ReqEntity();
                // 业务ID
            	mshopDockEsbBSSC022002501ReqEntity.setBsID(serviceId);
            	// add by nty 20220803 BS7391-个人业务以外的业务不做客户分级
            	if (CommonsConst.SERVICE_ID_BS7391.equals(serviceId)) {
            		// 2022-07-15 增加查询客户签约情况  获取返回结果中的certNo 赋值给certNumber
            		Map<String, Object> mpParamSub = new HashMap<String, Object>();
            		// 商户号
            		mpParamSub.put("mchntNo", mchntNo);
            		// 客户唯一标识
            		mpParamSub.put("custTokenId", custTokenId);
            		// 调用开放平台--客户签约查询接口，获取信息
            		Map<String, Object> rspMapSub = mshopDockInsideDirectcOpenQueryInterface.customerSignQuery(mpParamSub);
            		if (!super.isEmpty(rspMapSub)) {
            			custSname = (String)rspMapSub.get("custName");
            			phone = (String)rspMapSub.get("phone");
            			certNumber = (String)rspMapSub.get("certNo");
            			String custSignStatus = (String)rspMapSub.get("custSignStatus");
            			if ("01".equals(custSignStatus)) {
                			userType = CommonsConst.USER_TYPE_2;
            			}
            			
            			// 客户签约卡信息
            			if (rspMapSub.get("custSignCardInfo") != null) {
            				List<Map<String, Object>> lstCustSignCardInfo = (List<Map<String, Object>>) rspMapSub.get("custSignCardInfo");
            				if (lstCustSignCardInfo != null && lstCustSignCardInfo.size() > 0) {
            					Map<String, Object> mpCustSignCardInfo = lstCustSignCardInfo.get(0);
            					if (mpCustSignCardInfo != null && mpCustSignCardInfo.size() > 0) {
                        	    	// 账号<--签约卡号
                        	    	acctNo = (String) mpCustSignCardInfo.get("cardNo");
            					}
            				}
            			}
            		}
            		
            		if (super.isNotEmpty(certNumber)) {
            			MshopDockEsbCBSC013000120ReqEntity mshopDockEsbCBSC013000120ReqEntity = new MshopDockEsbCBSC013000120ReqEntity();
                		// 交易机构
                		mshopDockEsbCBSC013000120ReqEntity.setJiaoyijg(orgNo);
            			// 证件号码
            			mshopDockEsbCBSC013000120ReqEntity.setZhjhaoma(certNumber);
            			// 证件种类 110001-居民身份证
            			mshopDockEsbCBSC013000120ReqEntity.setZhjnzlei("110001");
            			MshopDockEsbCBSC013000120RespEntity mshopDockEsbCBSC013000120RespEntity = mshopDockEsbCBSC0130001Interface.call20To2127(mshopDockEsbCBSC013000120ReqEntity);
            			if (mshopDockEsbCBSC013000120RespEntity != null
                    			&& MessageConst.ESB_RSP_ST_S.equals(mshopDockEsbCBSC013000120RespEntity.getRspSt())) {
                            // 金额
                        	mshopDockEsbBSSC022002501ReqEntity.setBal(mshopDockEsbCBSC013000120RespEntity.getShengyed());
                            // 业务ID
                        	mshopDockEsbBSSC022002501ReqEntity.setBsID(CommonsConst.SERVICE_ID_BS7714);
                    	}
            		}
            	}
        		
        		// 增加微信客户信息维护队列
        		super.increaseWechatCustInfoDefendQueue("MSHOP-" + CommonsConst.CUST_ORIGIN_CHANNEL_1002, 
        				appId, custTokenId, null, null, null, custSname, custPhone, phone, certNumber, null, null, orgNo, null, null, null, null, null, userType);
                // 机构号
            	mshopDockEsbBSSC022002501ReqEntity.setBrno(orgNo);
                // 设备唯一标识
            	mshopDockEsbBSSC022002501ReqEntity.setDeviceNo(deviceUniqueIdent);
                // 综合评级
            	mshopDockEsbBSSC022002501ReqEntity.setCustGrd(comprsGrade);
                // 特征码 默认00 格式10、11等第一位代表是否预约，第二位代表是否填单 0代表否，1代表是 00代表没有预约和填单
            	mshopDockEsbBSSC022002501ReqEntity.setFeatureCode("00");
                // 客户号
            	mshopDockEsbBSSC022002501ReqEntity.setCustNo(custNo);
                // 账号
            	mshopDockEsbBSSC022002501ReqEntity.setAcNum(acctNo);
                // 手机号
            	mshopDockEsbBSSC022002501ReqEntity.setTelNo(custPhone);
                // 证件类型
            	mshopDockEsbBSSC022002501ReqEntity.setIDType(certType);
                // 证件号码
            	mshopDockEsbBSSC022002501ReqEntity.setIDCode(certNumber);

            	MshopDockEsbBSSC022002501RespEntity mshopDockEsbBSSC022002501RespEntity = mshopDockEsbBSSC0220025Interface.call01ToCQMS_Q307(mshopDockEsbBSSC022002501ReqEntity);
            	if (mshopDockEsbBSSC022002501RespEntity != null) {
            		if (MessageConst.ESB_RSP_ST_S.equals(mshopDockEsbBSSC022002501RespEntity.getRspSt())) {
	                    // 业务名称
	                    mpResp.put("serviceName", mshopDockEsbBSSC022002501RespEntity.getBsName());
	                    // 排队号
	                    mpResp.put("liveUpNo", mshopDockEsbBSSC022002501RespEntity.getQueueNo());
	                    // 可办理窗口
	                    mpResp.put("canHandleWindow", mshopDockEsbBSSC022002501RespEntity.getTradeWin());
	                    // 等待人数
	                    mpResp.put("waitNemop", mshopDockEsbBSSC022002501RespEntity.getWaitNum());
	                    // 网点总等待人数
	                    mpResp.put("outletsTotalWaitNemop", mshopDockEsbBSSC022002501RespEntity.getTotalNum());
	                    // 队列号校验码
	                    mpResp.put("queuenmCheckc", mshopDockEsbBSSC022002501RespEntity.getQueueTpChkCode());
	                    // 取号时间
	                    mpResp.put("takenmTime", mshopDockEsbBSSC022002501RespEntity.getQueueGetTime());
	                    // 排队状态 0-取号中 1-等候中 2-正在办理业务 3-业务已办理
	                    mpResp.put("liveUpStatus", CommonsConst.MP_LIVEUP_STATUS_NAME.get(CommonsConst.LIVEUP_STATUS_1));
	                    
	                    Map<String, Object> mpOutletsInf = mshopDbaMobileOrgMngSelectInterface.getOutletsInfoByBranchId(orgNo);
	                	if (MessageConst.RETURN_CODE_0.equals(mpOutletsInf.get("errorCode"))) {
	                        // 网点中文名称
	                        mpResp.put("outletsCnName", mpOutletsInf.get("outletsCnName"));
	                        // 网点营业开始时间
	                        mpResp.put("outletsDobusiStartTime", mpOutletsInf.get("outletsDobusiStartTime"));
	                        // 网点营业结束时间
	                        mpResp.put("outletsDobusiEndTime", mpOutletsInf.get("outletsDobusiEndTime"));
	                        // 网点服务电话
	                        mpResp.put("outletsServerTel", mpOutletsInf.get("outletsServerTel"));
	                        // 网点网点地址
	                        mpResp.put("outletsOutletsAddr", mpOutletsInf.get("outletsOutletsAddr"));
	                	}
	                    
	            		Map<String, Object> mpLiveUpTakenm = new HashMap<String, Object>();
	                    // 机构号
	            		mpLiveUpTakenm.put("orgNo", orgNo);
	                    // 客户手机号
	            		mpLiveUpTakenm.put("custPhone", custPhone);
	                    // 排队号
	            		mpLiveUpTakenm.put("liveUpNo", mshopDockEsbBSSC022002501RespEntity.getQueueNo());
	                    // 队列号校验码
	            		mpLiveUpTakenm.put("queuenmCheckc", mshopDockEsbBSSC022002501RespEntity.getQueueTpChkCode());
	                	// 实时取号ID
	            		mpLiveUpTakenm.put("rtimeTakenmId", rtimeTakenmId);
	                    
	                    cacheInterface.set(RedisKeyConst.SERVICE_COMPRS_MGN_LIVEUP_TAKENM_KEY + super.getDate() + mchntNo + custTokenId,
	                    		mpLiveUpTakenm, RedisKeyConst.SERVICE_COMPRS_MGN_LIVEUP_TAKENM_TIME_OUT);
	                    
	                    super.defendLiveUpTakenmInfo(rtimeTakenmId, custTokenId, mshopDockEsbBSSC022002501RespEntity.getQueueNo(), 
	                    		mshopDockEsbBSSC022002501RespEntity.getQueueTpChkCode(), mshopDockEsbBSSC022002501RespEntity.getQueueGetTime(),
	                    		null, mshopDockEsbBSSC022002501RespEntity.getBsName(), mshopDockEsbBSSC022002501RespEntity.getTradeWin(), 
	                    		mshopDockEsbBSSC022002501RespEntity.getWaitNum(), mshopDockEsbBSSC022002501RespEntity.getTotalNum());

	                    // 增加收集营销数据队列
	                    super.increaseCollectMarketDataQueue(CommonsConst.MARKET_SERVICE_TYPE_1001, CommonsConst.WECHAT_MOULD_ID_1002, 
	                    		orgNo, mshopDockEsbBSSC022002501RespEntity.getQueueNo(), custPhone, certNumber);
	        		} else {
	        			if ("FTS0000000CQMS37".equals(mshopDockEsbBSSC022002501RespEntity.getRspCd())) {
                            logger.info(MessageConst.RETURN_MSG_2000110004);
                            // 返回状态码
                    		mpResp.put("errorCode", MessageConst.RETURN_CODE_2);
                            // 业务状态码
                            mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000110004);
                            return mpResp;
	        			} else if ("FTS0000000CQMS905".equals(mshopDockEsbBSSC022002501RespEntity.getRspCd())) {
                            
                            Object obj = cacheInterface.get(RedisKeyConst.SERVICE_COMPRS_MGN_LIVEUP_TAKENM_RECALL_KEY + super.getDate() + mchntNo + custTokenId);
                            int count = 0;
                            if (obj != null) {
                            	count = Integer.valueOf(obj.toString());
                            	if (count > 3) {
                                    logger.info(MessageConst.RETURN_MSG_2000110012);
                                    // 返回状态码
                            		mpResp.put("errorCode", MessageConst.RETURN_CODE_2);
                                    // 业务状态码
                                    mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000110012);
                                    return mpResp;
                            	}
                            }
                            count = count + 1;
                            logger.info(MessageConst.RETURN_MSG_2000110010 + count);
                            cacheInterface.set(RedisKeyConst.SERVICE_COMPRS_MGN_LIVEUP_TAKENM_RECALL_KEY + super.getDate() + mchntNo + custTokenId, count, RedisKeyConst.SERVICE_COMPRS_MGN_LIVEUP_TAKENM_RECALL_TIME_OUT);
                            Thread.sleep(1000);
                            logger.info(MessageConst.RETURN_MSG_2000110011 + count);
                            mpResp = this.custRtimeLiveUpTakenm(mpParam);
                            if (MessageConst.RETURN_CODE_0.equals(mpResp.get("errorCode"))) {
                            	cacheInterface.del(RedisKeyConst.SERVICE_COMPRS_MGN_LIVEUP_TAKENM_RECALL_KEY + super.getDate() + mchntNo + custTokenId);
                            }
                            return mpResp;
	        			} else if ("FTS0000000CQMS859".equals(mshopDockEsbBSSC022002501RespEntity.getRspCd())) {
                            logger.info(MessageConst.RETURN_MSG_2000110006);
                            // 返回状态码
                    		mpResp.put("errorCode", MessageConst.RETURN_CODE_2);
                            // 业务状态码
                            mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000110006);
                            return mpResp;
	        			} else {
                            logger.info(mshopDockEsbBSSC022002501RespEntity.getRspMsg());
		                    // 返回状态码
		            		mpResp.put("errorCode", MessageConst.RETURN_CODE_2);
		                    // 业务状态码
		                    mpResp.put("errorMsg", mshopDockEsbBSSC022002501RespEntity.getRspMsg());
		                    return mpResp;
	        			}
	        		}
            	} else {
                    logger.info(MessageConst.RETURN_MSG_2000000006);
                    // 返回状态码
            		mpResp.put("errorCode", MessageConst.RETURN_CODE_2);
                    // 业务状态码
                    mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000000006);
                    return mpResp;
            	}
        	} else {
                mpResp = mpCustRtimeLiveUpInfo;
                logger.info(MessageConst.RETURN_MSG_2000110005);
                // 返回状态码
        		mpResp.put("errorCode", MessageConst.RETURN_CODE_2);
                // 业务状态码
                mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000110005);
                return mpResp;
        	}

        } catch (Exception e) {
        	logger.error("客户实时排队取号异常--" + e.getMessage(), e);
            // 返回状态码
        	mpResp.put("errorCode", MessageConst.RETURN_CODE_1);
            // 业务状态码
            mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000000005);
            return mpResp;
        }
        logger.info("客户实时排队取号业务结束--" + MessageConst.RETURN_MSG_2000000004);
        // 返回状态码
        mpResp.put("errorCode", MessageConst.RETURN_CODE_0);
        // 业务状态码
        mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000000004);
    	return mpResp;
  	}
	
    /**
     * @客户经理实时排队取号
  	 * @param mpParam 请求参数
  	 * @return
  	 * @throws Exception
     */
    public Map<String, Object> custMngRtimeLiveUpTakenm(Map<String, Object> mpParam) throws Exception {
        logger.info("客户经理实时排队取号业务开始");
		Map<String, Object> mpResp = new HashMap<String, Object>();

    	// 机构号
    	String orgNo = (String) mpParam.get("orgNo");
    	// 微信APPID
    	String appId = (String) mpParam.get("appId");
    	// 客户经理号
    	String custMngNo = (String) mpParam.get("custMngNo");
    	// 设备唯一标识
//    	String deviceUniqueIdent = (String) mpParam.get("deviceUniqueIdent");
    	String deviceUniqueIdent = orgNo + serviceComprsMngConfig.getCustMngDeviceId();
    	// 业务ID
    	String serviceId = (String) mpParam.get("serviceId");
    	// 客户名称
    	String custName = (String) mpParam.get("custName");
    	// 客户手机号
    	String custPhone = (String) mpParam.get("custPhone");
    	// 账号
    	String acctNo = (String) mpParam.get("acctNo");
    	// 证件类型
    	String certType = (String) mpParam.get("certType");
    	// 证件号码
    	String certNumber = (String) mpParam.get("certNumber");
    	
        try {
        		
    		// 是否开启机构签到校验 0-开启 1-不开启
    		if ("0".equals(serviceComprsMngConfig.getCoreOrgCheck())) {
    			String hhmmss = super.getHhmmss();
    			if (!super.compareCount(hhmmss, serviceComprsMngConfig.getOutletsDobusiStartTime())
    					&& super.compareCount(hhmmss, serviceComprsMngConfig.getOutletsDobusiEndTime())) {
                    logger.info(MessageConst.RETURN_MSG_2000110002);
                    // 返回状态码
            		mpResp.put("errorCode", MessageConst.RETURN_CODE_2);
                    // 业务状态码
                    mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000110002);
                    return mpResp;
    			}
    			
        		// 判断核心机构是否是签到状态， 签到状态时允许实时取号
        		MshopDockEsbCBSS013000602ReqEntity mshopDockEsbCBSS013000602ReqEntity = new MshopDockEsbCBSS013000602ReqEntity();
        		// 机构号
        		mshopDockEsbCBSS013000602ReqEntity.setJigouhao(orgNo);
        		// 起始笔数
        		mshopDockEsbCBSS013000602ReqEntity.setQishibis("0");
        		// 查询笔数
        		mshopDockEsbCBSS013000602ReqEntity.setChxunbis("20");
        		// 交易机构
        		mshopDockEsbCBSS013000602ReqEntity.setJiaoyijg(orgNo);

        		MshopDockEsbCBSS013000602RespEntity mshopDockEsbCBSS013000602RespEntity = mshopDockEsbCBSS0130006Interface.call02To5314(mshopDockEsbCBSS013000602ReqEntity);
            	if (mshopDockEsbCBSS013000602RespEntity == null
            			|| !MessageConst.ESB_RSP_ST_S.equals(mshopDockEsbCBSS013000602RespEntity.getRspSt())) {
                    logger.info(MessageConst.RETURN_MSG_2000110002);
                    // 返回状态码
            		mpResp.put("errorCode", MessageConst.RETURN_CODE_2);
                    // 业务状态码
                    mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000110002);
                    return mpResp;
            	} else {
        			List<MshopDockEsbCBSS013000602JigxinxmcRespEntity> lstMshopDockEsbCBSS013000602JigxinxmcRespEntity =
        					mshopDockEsbCBSS013000602RespEntity.getLstMshopDockEsbCBSS013000602JigxinxmcRespEntity();
        			if (lstMshopDockEsbCBSS013000602JigxinxmcRespEntity == null || lstMshopDockEsbCBSS013000602JigxinxmcRespEntity.size() == 0) {
                        logger.info(MessageConst.RETURN_MSG_2000110002);
                        // 返回状态码
                		mpResp.put("errorCode", MessageConst.RETURN_CODE_2);
                        // 业务状态码
                        mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000110002);
                        return mpResp;
        			}
        			MshopDockEsbCBSS013000602JigxinxmcRespEntity mshopDockEsbCBSS013000602JigxinxmcRespEntity = lstMshopDockEsbCBSS013000602JigxinxmcRespEntity.get(0);
        			// 机构开机标志 0-日初准备; 1-已开机; 2-已关机; B-总行授权开机;
        			// 机构启用状态 0-已启用; 1-已停用; 2-未启用; 3-撤并中;
        			if ("1".equals(mshopDockEsbCBSS013000602JigxinxmcRespEntity.getJigkjbzh())
        					&& "0".equals(mshopDockEsbCBSS013000602JigxinxmcRespEntity.getJgouztai())) {
        			} else {
                        logger.info(MessageConst.RETURN_MSG_2000110002);
                        // 返回状态码
                		mpResp.put("errorCode", MessageConst.RETURN_CODE_2);
                        // 业务状态码
                        mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000110002);
                        return mpResp;
        			}
            	}
        	}
    		
    		String rtimeTakenmId = super.increaseLiveUpTakenmInfo(appId, custMngNo, orgNo, custPhone, serviceId, 
    				CommonsConst.SUBS_CHAGENO_IDENT_0, null, deviceUniqueIdent, custName, certNumber, CommonsConst.TAKENM_CHANNEL_1);

        	MshopDockEsbBSSC022002501ReqEntity mshopDockEsbBSSC022002501ReqEntity = new MshopDockEsbBSSC022002501ReqEntity();
            // 业务ID
        	mshopDockEsbBSSC022002501ReqEntity.setBsID(serviceId);
        	// BS7391-个人业务以外的业务不做客户分级
        	if (CommonsConst.SERVICE_ID_BS7391.equals(serviceId)) {
	    		if (super.isNotEmpty(certNumber)) {
	    			MshopDockEsbCBSC013000120ReqEntity mshopDockEsbCBSC013000120ReqEntity = new MshopDockEsbCBSC013000120ReqEntity();
	        		// 交易机构
	        		mshopDockEsbCBSC013000120ReqEntity.setJiaoyijg(orgNo);
	    			// 证件号码
	    			mshopDockEsbCBSC013000120ReqEntity.setZhjhaoma(certNumber);
	    			// 证件种类 110001-居民身份证
	    			mshopDockEsbCBSC013000120ReqEntity.setZhjnzlei("110001");
	    			MshopDockEsbCBSC013000120RespEntity mshopDockEsbCBSC013000120RespEntity = mshopDockEsbCBSC0130001Interface.call20To2127(mshopDockEsbCBSC013000120ReqEntity);
	            	if (mshopDockEsbCBSC013000120RespEntity != null
	            			&& MessageConst.ESB_RSP_ST_S.equals(mshopDockEsbCBSC013000120RespEntity.getRspSt())) {
	                    // 金额
	                	mshopDockEsbBSSC022002501ReqEntity.setBal(mshopDockEsbCBSC013000120RespEntity.getShengyed());
	                    // 业务ID
	                	mshopDockEsbBSSC022002501ReqEntity.setBsID(CommonsConst.SERVICE_ID_BS7714);
	            	}
	    		}
    		}
            // 机构号
        	mshopDockEsbBSSC022002501ReqEntity.setBrno(orgNo);
            // 设备唯一标识
        	mshopDockEsbBSSC022002501ReqEntity.setDeviceNo(deviceUniqueIdent);
            // 综合评级
        	mshopDockEsbBSSC022002501ReqEntity.setCustGrd(null);
            // 特征码 默认00 格式10、11等第一位代表是否预约，第二位代表是否填单 0代表否，1代表是 00代表没有预约和填单
        	mshopDockEsbBSSC022002501ReqEntity.setFeatureCode("00");
            // 客户号
        	mshopDockEsbBSSC022002501ReqEntity.setCustNo(null);
            // 账号
        	mshopDockEsbBSSC022002501ReqEntity.setAcNum(acctNo);
            // 手机号
        	mshopDockEsbBSSC022002501ReqEntity.setTelNo(custPhone);
            // 证件类型
        	mshopDockEsbBSSC022002501ReqEntity.setIDType(certType);
            // 证件号码
        	mshopDockEsbBSSC022002501ReqEntity.setIDCode(certNumber);
            // 客户经理号
        	mshopDockEsbBSSC022002501ReqEntity.setTlrNo(custMngNo);
            // 客户名称
        	mshopDockEsbBSSC022002501ReqEntity.setCustName(custName);

        	MshopDockEsbBSSC022002501RespEntity mshopDockEsbBSSC022002501RespEntity = mshopDockEsbBSSC0220025Interface.call01ToCQMS_Q307(mshopDockEsbBSSC022002501ReqEntity);
        	if (mshopDockEsbBSSC022002501RespEntity != null) {
        		if (MessageConst.ESB_RSP_ST_S.equals(mshopDockEsbBSSC022002501RespEntity.getRspSt())) {
                    // 客户名称
                    mpResp.put("custName", custName);
                    // 客户手机号
                    mpResp.put("custPhone", super.tuomin(custPhone));
                    // 证件号码
                    mpResp.put("certNumber", super.tuomin(certNumber));
                    // 业务名称
                    mpResp.put("serviceName", mshopDockEsbBSSC022002501RespEntity.getBsName());
                    // 排队号
                    mpResp.put("liveUpNo", mshopDockEsbBSSC022002501RespEntity.getQueueNo());
                    // 可办理窗口
                    mpResp.put("canHandleWindow", mshopDockEsbBSSC022002501RespEntity.getTradeWin());
                    // 等待人数
                    mpResp.put("waitNemop", mshopDockEsbBSSC022002501RespEntity.getWaitNum());
                    // 网点总等待人数
                    mpResp.put("outletsTotalWaitNemop", mshopDockEsbBSSC022002501RespEntity.getTotalNum());
                    // 队列号校验码
                    mpResp.put("queuenmCheckc", mshopDockEsbBSSC022002501RespEntity.getQueueTpChkCode());
                    // 取号时间
                    mpResp.put("takenmTime", mshopDockEsbBSSC022002501RespEntity.getQueueGetTime());
                    // 排队状态 0-取号中 1-等候中 2-正在办理业务 3-业务已办理
                    mpResp.put("liveUpStatus", CommonsConst.MP_LIVEUP_STATUS_NAME.get(CommonsConst.LIVEUP_STATUS_1));
                    
                    Map<String, Object> mpOutletsInf = mshopDbaMobileOrgMngSelectInterface.getOutletsInfoByBranchId(orgNo);
                	if (MessageConst.RETURN_CODE_0.equals(mpOutletsInf.get("errorCode"))) {
                        // 网点中文名称
                        mpResp.put("outletsCnName", mpOutletsInf.get("outletsCnName"));
                        // 网点营业开始时间
                        mpResp.put("outletsDobusiStartTime", mpOutletsInf.get("outletsDobusiStartTime"));
                        // 网点营业结束时间
                        mpResp.put("outletsDobusiEndTime", mpOutletsInf.get("outletsDobusiEndTime"));
                        // 网点服务电话
                        mpResp.put("outletsServerTel", mpOutletsInf.get("outletsServerTel"));
                        // 网点网点地址
                        mpResp.put("outletsOutletsAddr", mpOutletsInf.get("outletsOutletsAddr"));
                	}
                    
            		Map<String, Object> mpLiveUpTakenm = new HashMap<String, Object>();
                    // 机构号
            		mpLiveUpTakenm.put("orgNo", orgNo);
                    // 客户名称
            		mpLiveUpTakenm.put("custName", custName);
                    // 客户手机号
            		mpLiveUpTakenm.put("custPhone", custPhone);
                    // 证件号码
            		mpLiveUpTakenm.put("certNumber", certNumber);
                    // 排队号
            		mpLiveUpTakenm.put("liveUpNo", mshopDockEsbBSSC022002501RespEntity.getQueueNo());
                    // 队列号校验码
            		mpLiveUpTakenm.put("queuenmCheckc", mshopDockEsbBSSC022002501RespEntity.getQueueTpChkCode());
                	// 实时取号ID
            		mpLiveUpTakenm.put("rtimeTakenmId", rtimeTakenmId);
                    
                    cacheInterface.set(RedisKeyConst.SERVICE_COMPRS_MGN_LIVEUP_TAKENM_KEY + super.getDate() + orgNo + custMngNo
                    		+ mshopDockEsbBSSC022002501RespEntity.getQueueNo() + mshopDockEsbBSSC022002501RespEntity.getQueueTpChkCode(),
                    		mpLiveUpTakenm, RedisKeyConst.SERVICE_COMPRS_MGN_LIVEUP_TAKENM_TIME_OUT);
                    
                    super.defendLiveUpTakenmInfo(rtimeTakenmId, custMngNo, mshopDockEsbBSSC022002501RespEntity.getQueueNo(), 
                    		mshopDockEsbBSSC022002501RespEntity.getQueueTpChkCode(), mshopDockEsbBSSC022002501RespEntity.getQueueGetTime(),
                    		null, mshopDockEsbBSSC022002501RespEntity.getBsName(), mshopDockEsbBSSC022002501RespEntity.getTradeWin(), 
                    		mshopDockEsbBSSC022002501RespEntity.getWaitNum(), mshopDockEsbBSSC022002501RespEntity.getTotalNum());
        		} else {
        			if ("FTS0000000CQMS37".equals(mshopDockEsbBSSC022002501RespEntity.getRspCd())) {
                        logger.info(MessageConst.RETURN_MSG_2000110004);
                        // 返回状态码
                		mpResp.put("errorCode", MessageConst.RETURN_CODE_2);
                        // 业务状态码
                        mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000110004);
                        return mpResp;

        			} else if ("FTS0000000CQMS905".equals(mshopDockEsbBSSC022002501RespEntity.getRspCd())) {
                        logger.info(MessageConst.RETURN_MSG_2000110013);
                        // 返回状态码
                		mpResp.put("errorCode", MessageConst.RETURN_CODE_2);
                        // 业务状态码
                        mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000110013);
                        return mpResp;
        			} else if ("FTS0000000CQMS859".equals(mshopDockEsbBSSC022002501RespEntity.getRspCd())) {
                        logger.info(MessageConst.RETURN_MSG_2000110006);
                        // 返回状态码
                		mpResp.put("errorCode", MessageConst.RETURN_CODE_2);
                        // 业务状态码
                        mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000110006);
                        return mpResp;
        			} else {
                        logger.info(mshopDockEsbBSSC022002501RespEntity.getRspMsg());
	                    // 返回状态码
	            		mpResp.put("errorCode", MessageConst.RETURN_CODE_2);
	                    // 业务状态码
	                    mpResp.put("errorMsg", mshopDockEsbBSSC022002501RespEntity.getRspMsg());
	                    return mpResp;
        			}
        		}
        	} else {
                logger.info(MessageConst.RETURN_MSG_2000000006);
                // 返回状态码
        		mpResp.put("errorCode", MessageConst.RETURN_CODE_2);
                // 业务状态码
                mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000000006);
                return mpResp;
        	}

        } catch (Exception e) {
        	logger.error("客户经理实时排队取号异常--" + e.getMessage(), e);
            // 返回状态码
        	mpResp.put("errorCode", MessageConst.RETURN_CODE_1);
            // 业务状态码
            mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000000005);
            return mpResp;
        }
        logger.info("客户经理实时排队取号业务结束--" + MessageConst.RETURN_MSG_2000000004);
        // 返回状态码
        mpResp.put("errorCode", MessageConst.RETURN_CODE_0);
        // 业务状态码
        mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000000004);
    	return mpResp;
  	}
	
    /**
     * @查询客户经理代叫号列表
  	 * @param mpParam 请求参数
  	 * @return
  	 * @throws Exception
     */
    public Map<String, Object> queryCustMngCallNoList(Map<String, Object> mpParam) throws Exception {
        logger.info("查询客户经理代叫号列表业务开始");
		Map<String, Object> mpResp = new HashMap<String, Object>();

    	// 机构号
    	String orgNo = (String) mpParam.get("orgNo");
    	// 微信APPID
    	String appId = (String) mpParam.get("appId");
    	// 客户经理号
    	String custMngNo = (String) mpParam.get("custMngNo");
    	
        try {
        	MshopDockEsbBSSC023002004ReqEntity mshopDockEsbBSSC023002004ReqEntity = new MshopDockEsbBSSC023002004ReqEntity();
        	// 机构号
        	mshopDockEsbBSSC023002004ReqEntity.setBrno(orgNo);
        	// 客户经理号
        	mshopDockEsbBSSC023002004ReqEntity.setTlrNo(custMngNo);
        	MshopDockEsbBSSC023002004RespEntity mshopDockEsbBSSC023002004RespEntity = mshopDockEsbBSSC0230020Interface.call04ToCQMS_Q603(mshopDockEsbBSSC023002004ReqEntity);
        	if (MessageConst.ESB_RSP_ST_S.equals(mshopDockEsbBSSC023002004RespEntity.getRspSt())) {
	        	if (mshopDockEsbBSSC023002004RespEntity.getLstMshopDockEsbBSSC023002004ListRespEntity() != null 
	        			&& mshopDockEsbBSSC023002004RespEntity.getLstMshopDockEsbBSSC023002004ListRespEntity().size() > 0) {
	            	List<Map<String, Object>> lstOrgLiveUpInfo = new ArrayList<Map<String, Object>>();
	            	for (MshopDockEsbBSSC023002004ListRespEntity mshopDockEsbBSSC023002004ListRespEntity : mshopDockEsbBSSC023002004RespEntity.getLstMshopDockEsbBSSC023002004ListRespEntity()) {
	                	Map<String, Object> mpOrgLiveUpInfo = new HashMap<String, Object>();
	                	// 客户名称
	                	mpOrgLiveUpInfo.put("custName", mshopDockEsbBSSC023002004ListRespEntity.getCustName());
	                	// 业务名称
	//                    mpOrgLiveUpInfo.put("serviceName", mshopDockEsbBSSC023002004ListRespEntity.getCustName());
	                	// 排队号
	                    mpOrgLiveUpInfo.put("liveUpNo", mshopDockEsbBSSC023002004ListRespEntity.getQueueNo());
	                	// 队列号校验码
	                    mpOrgLiveUpInfo.put("queuenmCheckc", mshopDockEsbBSSC023002004ListRespEntity.getQueueTpChkCode());
	                	// 等待人数
	//                    mpOrgLiveUpInfo.put("waitNemop", mshopDockEsbBSSC023002004ListRespEntity.getCustName());
	                	// 取号时间
	//                    mpOrgLiveUpInfo.put("takenmTime", mshopDockEsbBSSC023002004ListRespEntity.getCustName());
	                	// 排队状态 0-取号中，1-正在办理中
	                    if ("1".equals(mshopDockEsbBSSC023002004ListRespEntity.getQueueTpStatus())) {
	                    	mpOrgLiveUpInfo.put("liveUpStatus", CommonsConst.LIVEUP_STATUS_2);
	                    } else {
	                    	mpOrgLiveUpInfo.put("liveUpStatus", CommonsConst.LIVEUP_STATUS_1);
	                    }
	                    lstOrgLiveUpInfo.add(mpOrgLiveUpInfo);
	            	}
	                // 客户经理代叫号列表
	                mpResp.put("custMngCallNoList", lstOrgLiveUpInfo);
	        	} else {
	    	        logger.info(MessageConst.RETURN_MSG_2000000003);
	    			mpResp.put("errorCode", MessageConst.RETURN_CODE_1);
	    			mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000000003);
	    	        return mpResp;
	        	}
        	} else {
    	        logger.info(MessageConst.RETURN_MSG_2000000003);
    			mpResp.put("errorCode", MessageConst.RETURN_CODE_1);
    			mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000000003);
    	        return mpResp;
        	}

        } catch (Exception e) {
        	logger.error("查询客户经理代叫号列表异常--" + e.getMessage(), e);
            // 返回状态码
        	mpResp.put("errorCode", MessageConst.RETURN_CODE_1);
            // 业务状态码
            mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000000005);
            return mpResp;
        }
        logger.info("查询客户经理代叫号列表业务结束--" + MessageConst.RETURN_MSG_2000000004);
        // 返回状态码
        mpResp.put("errorCode", MessageConst.RETURN_CODE_0);
        // 业务状态码
        mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000000004);
    	return mpResp;
  	}
	
    /**
     * @查询客户实时排队信息
  	 * @param mpParam 请求参数
  	 * @return
  	 * @throws Exception
     */
    public Map<String, Object> queryCustRtimeLiveUpInfo(Map<String, Object> mpParam) throws Exception {
        logger.info("查询客户实时排队信息业务开始");
		Map<String, Object> mpResp = new HashMap<String, Object>();

    	// 商户号
    	String mchntNo = (String) mpParam.get("mchntNo");
    	// 微信APPID
    	String appId = (String) mpParam.get("appId");
    	// 客户唯一标识
    	String custTokenId = (String) mpParam.get("custTokenId");
    	
        try {
        	
        	Object obj = cacheInterface.get(RedisKeyConst.SERVICE_COMPRS_MGN_LIVEUP_TAKENM_KEY + super.getDate() + mchntNo + custTokenId);
        	if (obj == null) {
                logger.info(MessageConst.RETURN_MSG_2000110001);
                // 返回状态码
        		mpResp.put("errorCode", MessageConst.RETURN_CODE_2);
                // 业务状态码
                mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000110001);
                return mpResp;
        	} else {
        		Map<String, Object> mpLiveUpTakenm = (Map<String, Object>) obj;
            	// 机构号
            	String orgNo = (String) mpLiveUpTakenm.get("orgNo");
            	// 客户手机号
            	String custPhone = (String) mpLiveUpTakenm.get("custPhone");
            	// 排队号
            	String liveUpNo = (String) mpLiveUpTakenm.get("liveUpNo");
            	// 队列号校验码
            	String queuenmCheckc = (String) mpLiveUpTakenm.get("queuenmCheckc");
            	// 实时取号ID
            	String rtimeTakenmId = (String) mpLiveUpTakenm.get("rtimeTakenmId");

            	MshopDockEsbBSSC023002003ReqEntity mshopDockEsbBSSC023002003ReqEntity = new MshopDockEsbBSSC023002003ReqEntity();
                // 机构号
            	mshopDockEsbBSSC023002003ReqEntity.setBrno(orgNo);
                // 排队号
            	mshopDockEsbBSSC023002003ReqEntity.setQueueNo(liveUpNo);
                // 队列号校验码
            	mshopDockEsbBSSC023002003ReqEntity.setQueueTpChkCode(queuenmCheckc);
            	MshopDockEsbBSSC023002003RespEntity mshopDockEsbBSSC023002003RespEntity = mshopDockEsbBSSC0230020Interface.call03ToCQMS_Q306(mshopDockEsbBSSC023002003ReqEntity);
            	if (mshopDockEsbBSSC023002003RespEntity != null) {
            		if (MessageConst.ESB_RSP_ST_S.equals(mshopDockEsbBSSC023002003RespEntity.getRspSt())) {

                		// 等待人数小于等于0时默认重新排队
//                    	if (mshopDockEsbBSSC023002003RespEntity.getWaitNum() == null
//                    			|| super.compareTo(mshopDockEsbBSSC023002003RespEntity.getWaitNum(), "0") <= 0) {
            			String liveupStatus = "";
            			// 等待人数等于 A 时，正在办理业务
                    	if (mshopDockEsbBSSC023002003RespEntity.getWaitNum() == null
                    			|| "A".equals(mshopDockEsbBSSC023002003RespEntity.getWaitNum())) {
    	                    // 排队状态 0-取号中 1-等候中 2-正在办理业务 3-业务已办理
    	                    mpResp.put("liveUpStatus", CommonsConst.MP_LIVEUP_STATUS_NAME.get(CommonsConst.LIVEUP_STATUS_2));
    	                    liveupStatus = CommonsConst.LIVEUP_STATUS_2;
    	                    // 当前办理窗口
    	                    mpResp.put("curHandleWindow", mshopDockEsbBSSC023002003RespEntity.getWinNo());
                    	} else {
    	                    // 排队状态 0-取号中 1-等候中 2-正在办理业务 3-业务已办理
    	                    mpResp.put("liveUpStatus", CommonsConst.MP_LIVEUP_STATUS_NAME.get(CommonsConst.LIVEUP_STATUS_1));
    	                    liveupStatus = CommonsConst.LIVEUP_STATUS_1;
                    	}
                        // 业务名称
                        mpResp.put("serviceName", mshopDockEsbBSSC023002003RespEntity.getBsName());
                        // 排队号
                        mpResp.put("liveUpNo", liveUpNo);
                        // 等待人数
                        mpResp.put("waitNemop", mshopDockEsbBSSC023002003RespEntity.getWaitNum());
                        // 取号时间
                        mpResp.put("takenmTime", mshopDockEsbBSSC023002003RespEntity.getQueueGetTime());
                        
                        Map<String, Object> mpOutletsInf = mshopDbaMobileOrgMngSelectInterface.getOutletsInfoByBranchId(orgNo);
                    	if (MessageConst.RETURN_CODE_0.equals(mpOutletsInf.get("errorCode"))) {
                            // 网点中文名称
                            mpResp.put("outletsCnName", mpOutletsInf.get("outletsCnName"));
                            // 网点营业开始时间
                            mpResp.put("outletsDobusiStartTime", mpOutletsInf.get("outletsDobusiStartTime"));
                            // 网点营业结束时间
                            mpResp.put("outletsDobusiEndTime", mpOutletsInf.get("outletsDobusiEndTime"));
                            // 网点服务电话
                            mpResp.put("outletsServerTel", mpOutletsInf.get("outletsServerTel"));
                            // 网点网点地址
                            mpResp.put("outletsOutletsAddr", mpOutletsInf.get("outletsOutletsAddr"));
                    	}
                    	
                    	super.rtimeDefendLiveUpTakenmInfo(rtimeTakenmId, custTokenId, mshopDockEsbBSSC023002003RespEntity.getWaitNum(), mshopDockEsbBSSC023002003RespEntity.getWinNo(), liveupStatus);
            		} else {
            			if ("FTS0000000CQMS88".equals(mshopDockEsbBSSC023002003RespEntity.getRspCd())) {
                            logger.info(MessageConst.RETURN_MSG_2000110003);
                            // 返回状态码
                    		mpResp.put("errorCode", MessageConst.RETURN_CODE_2);
                            // 业务状态码
                            mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000110003);
                            super.rtimeDefendLiveUpTakenmInfo(rtimeTakenmId, custTokenId, mshopDockEsbBSSC023002003RespEntity.getWaitNum(), mshopDockEsbBSSC023002003RespEntity.getWinNo(), CommonsConst.LIVEUP_STATUS_3);
                            return mpResp;
            			} else {
                            logger.info(mshopDockEsbBSSC023002003RespEntity.getRspMsg());
                            // 返回状态码
                    		mpResp.put("errorCode", MessageConst.RETURN_CODE_2);
                            // 业务状态码
                            mpResp.put("errorMsg", mshopDockEsbBSSC023002003RespEntity.getRspMsg());
                            return mpResp;
            			}
            		}
            	} else {
                    logger.info(MessageConst.RETURN_MSG_2000110001);
                    // 返回状态码
            		mpResp.put("errorCode", MessageConst.RETURN_CODE_2);
                    // 业务状态码
                    mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000110001);
                    return mpResp;
            	}
        	}
        	
        } catch (Exception e) {
        	logger.error("查询客户实时排队信息异常--" + e.getMessage(), e);
            // 返回状态码
        	mpResp.put("errorCode", MessageConst.RETURN_CODE_1);
            // 业务状态码
            mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000000002);
            return mpResp;
        }
        logger.info("查询客户实时排队信息业务结束--" + MessageConst.RETURN_MSG_2000000001);
        // 返回状态码
        mpResp.put("errorCode", MessageConst.RETURN_CODE_0);
        // 业务状态码
        mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000000001);
    	return mpResp;
  	}
	
    /**
     * @查询客户经理实时排队信息
  	 * @param mpParam 请求参数
  	 * @return
  	 * @throws Exception
     */
    public Map<String, Object> queryCustMngRtimeLiveUpInfo(Map<String, Object> mpParam) throws Exception {
        logger.info("查询客户经理实时排队信息业务开始");
		Map<String, Object> mpResp = new HashMap<String, Object>();

    	// 机构号
    	String orgNo = (String) mpParam.get("orgNo");
    	// 微信APPID
    	String appId = (String) mpParam.get("appId");
    	// 客户经理号
    	String custMngNo = (String) mpParam.get("custMngNo");
    	// 排队号
    	String liveUpNo = (String) mpParam.get("liveUpNo");
    	// 队列号校验码
    	String queuenmCheckc = (String) mpParam.get("queuenmCheckc");
    	
        try {
        	
        	Object obj = cacheInterface.get(RedisKeyConst.SERVICE_COMPRS_MGN_LIVEUP_TAKENM_KEY + super.getDate() + orgNo + custMngNo + liveUpNo + queuenmCheckc);
        	if (obj == null) {
                logger.info(MessageConst.RETURN_MSG_2000110001);
                // 返回状态码
        		mpResp.put("errorCode", MessageConst.RETURN_CODE_2);
                // 业务状态码
                mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000110001);
                return mpResp;
        	} else {
        		Map<String, Object> mpLiveUpTakenm = (Map<String, Object>) obj;
            	// 客户姓名
            	String custName = (String) mpLiveUpTakenm.get("custName");
            	// 客户手机号
            	String custPhone = (String) mpLiveUpTakenm.get("custPhone");
            	// 证件号码
            	String certNumber = (String) mpLiveUpTakenm.get("certNumber");
            	// 实时取号ID
            	String rtimeTakenmId = (String) mpLiveUpTakenm.get("rtimeTakenmId");

            	MshopDockEsbBSSC023002003ReqEntity mshopDockEsbBSSC023002003ReqEntity = new MshopDockEsbBSSC023002003ReqEntity();
                // 机构号
            	mshopDockEsbBSSC023002003ReqEntity.setBrno(orgNo);
                // 排队号
            	mshopDockEsbBSSC023002003ReqEntity.setQueueNo(liveUpNo);
                // 队列号校验码
            	mshopDockEsbBSSC023002003ReqEntity.setQueueTpChkCode(queuenmCheckc);
            	MshopDockEsbBSSC023002003RespEntity mshopDockEsbBSSC023002003RespEntity = mshopDockEsbBSSC0230020Interface.call03ToCQMS_Q306(mshopDockEsbBSSC023002003ReqEntity);
            	if (mshopDockEsbBSSC023002003RespEntity != null) {
            		if (MessageConst.ESB_RSP_ST_S.equals(mshopDockEsbBSSC023002003RespEntity.getRspSt())) {
            			String liveupStatus = "";
            			// 等待人数等于 A 时，正在办理业务
                    	if (mshopDockEsbBSSC023002003RespEntity.getWaitNum() == null
                    			|| "A".equals(mshopDockEsbBSSC023002003RespEntity.getWaitNum())) {
    	                    // 排队状态 0-取号中 1-等候中 2-正在办理业务 3-业务已办理
    	                    mpResp.put("liveUpStatus", CommonsConst.MP_LIVEUP_STATUS_NAME.get(CommonsConst.LIVEUP_STATUS_2));
    	                    liveupStatus = CommonsConst.LIVEUP_STATUS_2;
    	                    // 当前办理窗口
    	                    mpResp.put("curHandleWindow", mshopDockEsbBSSC023002003RespEntity.getWinNo());
                    	} else {
    	                    // 排队状态 0-取号中 1-等候中 2-正在办理业务 3-业务已办理
    	                    mpResp.put("liveUpStatus", CommonsConst.MP_LIVEUP_STATUS_NAME.get(CommonsConst.LIVEUP_STATUS_1));
    	                    liveupStatus = CommonsConst.LIVEUP_STATUS_1;
                    	}
	                    // 客户名称
	                    mpResp.put("custName", custName);
	                    // 客户手机号
	                    mpResp.put("custPhone", super.tuomin(custPhone));
	                    // 证件号码
	                    mpResp.put("certNumber", super.tuomin(certNumber));
                        // 业务名称
                        mpResp.put("serviceName", mshopDockEsbBSSC023002003RespEntity.getBsName());
                        // 排队号
                        mpResp.put("liveUpNo", liveUpNo);
                        // 等待人数
                        mpResp.put("waitNemop", mshopDockEsbBSSC023002003RespEntity.getWaitNum());
                        // 取号时间
                        mpResp.put("takenmTime", mshopDockEsbBSSC023002003RespEntity.getQueueGetTime());
                        
                        Map<String, Object> mpOutletsInf = mshopDbaMobileOrgMngSelectInterface.getOutletsInfoByBranchId(orgNo);
                    	if (MessageConst.RETURN_CODE_0.equals(mpOutletsInf.get("errorCode"))) {
                            // 网点中文名称
                            mpResp.put("outletsCnName", mpOutletsInf.get("outletsCnName"));
                            // 网点营业开始时间
                            mpResp.put("outletsDobusiStartTime", mpOutletsInf.get("outletsDobusiStartTime"));
                            // 网点营业结束时间
                            mpResp.put("outletsDobusiEndTime", mpOutletsInf.get("outletsDobusiEndTime"));
                            // 网点服务电话
                            mpResp.put("outletsServerTel", mpOutletsInf.get("outletsServerTel"));
                            // 网点网点地址
                            mpResp.put("outletsOutletsAddr", mpOutletsInf.get("outletsOutletsAddr"));
                    	}
                    	
                    	super.rtimeDefendLiveUpTakenmInfo(rtimeTakenmId, custMngNo, mshopDockEsbBSSC023002003RespEntity.getWaitNum(), mshopDockEsbBSSC023002003RespEntity.getWinNo(), liveupStatus);
            		} else {
            			if ("FTS0000000CQMS88".equals(mshopDockEsbBSSC023002003RespEntity.getRspCd())) {
                            logger.info(MessageConst.RETURN_MSG_2000110003);
                            // 返回状态码
                    		mpResp.put("errorCode", MessageConst.RETURN_CODE_2);
                            // 业务状态码
                            mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000110003);
                            super.rtimeDefendLiveUpTakenmInfo(rtimeTakenmId, custMngNo, mshopDockEsbBSSC023002003RespEntity.getWaitNum(), mshopDockEsbBSSC023002003RespEntity.getWinNo(), CommonsConst.LIVEUP_STATUS_3);
                            return mpResp;
            			} else {
                            logger.info(mshopDockEsbBSSC023002003RespEntity.getRspMsg());
                            // 返回状态码
                    		mpResp.put("errorCode", MessageConst.RETURN_CODE_2);
                            // 业务状态码
                            mpResp.put("errorMsg", mshopDockEsbBSSC023002003RespEntity.getRspMsg());
                            return mpResp;
            			}
            		}
            	} else {
                    logger.info(MessageConst.RETURN_MSG_2000110001);
                    // 返回状态码
            		mpResp.put("errorCode", MessageConst.RETURN_CODE_2);
                    // 业务状态码
                    mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000110001);
                    return mpResp;
            	}
        	}
        	
        } catch (Exception e) {
        	logger.error("查询客户经理实时排队信息异常--" + e.getMessage(), e);
            // 返回状态码
        	mpResp.put("errorCode", MessageConst.RETURN_CODE_1);
            // 业务状态码
            mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000000002);
            return mpResp;
        }
        logger.info("查询客户经理实时排队信息业务结束--" + MessageConst.RETURN_MSG_2000000001);
        // 返回状态码
        mpResp.put("errorCode", MessageConst.RETURN_CODE_0);
        // 业务状态码
        mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000000001);
    	return mpResp;
  	}
    
    /**
     * @预约号转排队号
  	 * @param mpParam 请求参数
  	 * @return
  	 * @throws Exception
     */
    public Map<String, Object> subsNoRevLiveUpNo(Map<String, Object> mpParam) throws Exception {
        logger.info("预约号转排队号业务开始");
		Map<String, Object> mpResp = new HashMap<String, Object>();

    	// 商户号
    	String mchntNo = (String) mpParam.get("mchntNo");
    	// 微信APPID
    	String appId = (String) mpParam.get("appId");
    	// 客户唯一标识
    	String custTokenId = (String) mpParam.get("custTokenId");
    	// 预约号
    	String orderNo = (String) mpParam.get("orderNo");
    	// 预约机构号
    	String orgNo = (String) mpParam.get("orgNo");
    	// 预约手机号
    	String orderPhoneNo = (String) mpParam.get("orderPhoneNo");
    	// 设备唯一标识
//    	String deviceUniqueIdent = (String) mpParam.get("deviceUniqueIdent");
    	String deviceUniqueIdent = orgNo + serviceComprsMngConfig.getCustSubsActivateDeviceId();
    	
    	try {

    		// 增加微信客户信息维护队列
    		super.increaseWechatCustInfoDefendQueue("MSHOP-" + CommonsConst.CUST_ORIGIN_CHANNEL_1004, 
    				appId, custTokenId, null, null, null, null, orderPhoneNo, null, null, null, null, orgNo, null, null, null, null, null, CommonsConst.USER_TYPE_1);
    		
    		String rtimeTakenmId = super.increaseLiveUpTakenmInfo(appId, custTokenId, orgNo, orderPhoneNo, null, 
    				CommonsConst.SUBS_CHAGENO_IDENT_1, orderNo, deviceUniqueIdent, null, null, CommonsConst.TAKENM_CHANNEL_2);
    		
    		MshopDockEsbBSSC022002104ReqEntity mshopDockEsbBSSC022002104ReqEntity = new MshopDockEsbBSSC022002104ReqEntity();
        	// 预约号
    		mshopDockEsbBSSC022002104ReqEntity.setReserveId(orderNo);
        	// 预约机构号
    		mshopDockEsbBSSC022002104ReqEntity.setBrno(orgNo);
        	// 预约手机号
    		mshopDockEsbBSSC022002104ReqEntity.setReserveTelNo(orderPhoneNo);
    		// 设备编号
    		mshopDockEsbBSSC022002104ReqEntity.setDeviceNo(deviceUniqueIdent);
    		
    		MshopDockEsbBSSC022002104RespEntity mshopDockEsbBSSC022002104RespEntity = mshopDockEsbBSSC0220021Interface.call04ToCQMS_Q303(mshopDockEsbBSSC022002104ReqEntity);
    		
    		if(mshopDockEsbBSSC022002104RespEntity != null){
    			if (MessageConst.ESB_RSP_ST_S.equals(mshopDockEsbBSSC022002104RespEntity.getRspSt())) {
                    // 业务名称
            		mpResp.put("businessName", mshopDockEsbBSSC022002104RespEntity.getBsName());
                    // 排队号
            		mpResp.put("liveUpNo", mshopDockEsbBSSC022002104RespEntity.getQueueNo());
                    // 可办理窗口
            		mpResp.put("canHandleWindow", mshopDockEsbBSSC022002104RespEntity.getTradeWin());
                    // 等待人数
            		mpResp.put("waitNemop", mshopDockEsbBSSC022002104RespEntity.getWaitNum());
                    // 网点总等待人数
            		mpResp.put("outletsTotalWaitNemop", mshopDockEsbBSSC022002104RespEntity.getTotalNum());        		
                    // 队列号校验码
            		mpResp.put("liveUpCheckNo", mshopDockEsbBSSC022002104RespEntity.getQueueTpChkCode());
                    // 取号时间
            		mpResp.put("takenmTime", mshopDockEsbBSSC022002104RespEntity.getQueueGetTime());
                    // 排队状态 0-取号中 1-等候中 2-正在办理业务 3-业务已办理
                    mpResp.put("liveUpStatus", "等候中");

                    Map<String, Object> mpOutletsInf = mshopDbaMobileOrgMngSelectInterface.getOutletsInfoByBranchId(orgNo);
                	if (MessageConst.RETURN_CODE_0.equals(mpOutletsInf.get("errorCode"))) {
                        // 网点中文名称
                        mpResp.put("outletsCnName", mpOutletsInf.get("outletsCnName"));
                        // 网点营业开始时间
                        mpResp.put("outletsDobusiStartTime", mpOutletsInf.get("outletsDobusiStartTime"));
                        // 网点营业结束时间
                        mpResp.put("outletsDobusiEndTime", mpOutletsInf.get("outletsDobusiEndTime"));
                        // 网点服务电话
                        mpResp.put("outletsServerTel", mpOutletsInf.get("outletsServerTel"));
                        // 网点网点地址
                        mpResp.put("outletsOutletsAddr", mpOutletsInf.get("outletsOutletsAddr"));
                	}
                    
            		Map<String, Object> mpLiveUpTakenm = new HashMap<String, Object>();
                    // 机构号
            		mpLiveUpTakenm.put("orgNo", orgNo);
                    // 客户手机号
            		mpLiveUpTakenm.put("custPhone", orderPhoneNo);
                    // 排队号
            		mpLiveUpTakenm.put("liveUpNo", mshopDockEsbBSSC022002104RespEntity.getQueueNo());
                    // 队列号校验码
            		mpLiveUpTakenm.put("queuenmCheckc", mshopDockEsbBSSC022002104RespEntity.getQueueTpChkCode());
                	// 实时取号ID
            		mpLiveUpTakenm.put("rtimeTakenmId", rtimeTakenmId);
                    
                    cacheInterface.set(RedisKeyConst.SERVICE_COMPRS_MGN_LIVEUP_TAKENM_KEY + super.getDate() + mchntNo + custTokenId,
                    		mpLiveUpTakenm, RedisKeyConst.SERVICE_COMPRS_MGN_LIVEUP_TAKENM_TIME_OUT);
                    
                    super.defendLiveUpTakenmInfo(rtimeTakenmId, custTokenId, mshopDockEsbBSSC022002104RespEntity.getQueueNo(), 
                    		mshopDockEsbBSSC022002104RespEntity.getQueueTpChkCode(), mshopDockEsbBSSC022002104RespEntity.getQueueGetTime(),
                    		mshopDockEsbBSSC022002104RespEntity.getBsID(), mshopDockEsbBSSC022002104RespEntity.getBsName(), mshopDockEsbBSSC022002104RespEntity.getTradeWin(), 
                    		mshopDockEsbBSSC022002104RespEntity.getWaitNum(), mshopDockEsbBSSC022002104RespEntity.getTotalNum());
    			} else {
    				if ("FTS0000000CQMS905".equals(mshopDockEsbBSSC022002104RespEntity.getRspCd())) {
                        
                        Object obj = cacheInterface.get(RedisKeyConst.SERVICE_COMPRS_MGN_LIVEUP_TAKENM_RECALL_KEY + super.getDate() + mchntNo + custTokenId + orderNo);
                        int count = 0;
                        if (obj != null) {
                        	count = Integer.valueOf(obj.toString());
                        	if (count > 3) {
                                logger.info(MessageConst.RETURN_MSG_2000110014);
                                // 返回状态码
                        		mpResp.put("errorCode", MessageConst.RETURN_CODE_2);
                                // 业务状态码
                                mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000110014);
                                return mpResp;
                        	}
                        }
                        count = count + 1;
                        logger.info(MessageConst.RETURN_MSG_2000110010 + count);
                        cacheInterface.set(RedisKeyConst.SERVICE_COMPRS_MGN_LIVEUP_TAKENM_RECALL_KEY + super.getDate() + mchntNo + custTokenId + orderNo, count, RedisKeyConst.SERVICE_COMPRS_MGN_LIVEUP_TAKENM_RECALL_TIME_OUT);
                        Thread.sleep(1000);
                        logger.info(MessageConst.RETURN_MSG_2000110011 + count);
                        mpResp = this.subsNoRevLiveUpNo(mpParam);
                        if (MessageConst.RETURN_CODE_0.equals(mpResp.get("errorCode"))) {
                        	cacheInterface.del(RedisKeyConst.SERVICE_COMPRS_MGN_LIVEUP_TAKENM_RECALL_KEY + super.getDate() + mchntNo + custTokenId + orderNo);
                        }
                        return mpResp;
        			} else {
            	        logger.info(mshopDockEsbBSSC022002104RespEntity.getRspMsg());
                        // 返回状态码
                		mpResp.put("errorCode", MessageConst.RETURN_CODE_2);
                        // 业务状态码
                        mpResp.put("errorMsg", mshopDockEsbBSSC022002104RespEntity.getRspMsg());
                        return mpResp;
        			}
    			}
    		} else {
    	        logger.info(MessageConst.RETURN_MSG_2000000006);
                // 返回状态码
        		mpResp.put("errorCode", MessageConst.RETURN_CODE_2);
                // 业务状态码
                mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000000006);
                return mpResp;
            }
        } catch(Exception e){
        	logger.error("预约号转排队号业务异常--" + e.getMessage(), e);
            // 返回状态码
        	mpResp.put("errorCode", MessageConst.RETURN_CODE_1);
            // 业务状态码
            mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000000005);
            return mpResp;
        }
        logger.info("预约号转排队号业务结束--" + MessageConst.RETURN_MSG_2000000004);
        // 返回状态码
        mpResp.put("errorCode", MessageConst.RETURN_CODE_0);
        // 业务状态码
        mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000000004);
    	return mpResp;
    }   
    
    /**
     * @分发柜面实时取号通知消息
  	 * @param mpParam 请求参数
  	 * @return true-业务正常 false-业务异常
  	 * @throws Exception
     */
    public boolean distbFtsRtimeTakenmNoticeNews(Map<String, Object> mpParam) throws Exception {
        logger.info("分发柜面实时取号通知消息业务开始");

		// 必输项目
    	// 机构号
    	String orgNo = (String) mpParam.get("orgNo");
    	// 排队号
    	String liveUpNo = (String) mpParam.get("liveUpNo");
    	// 队列号校验码
    	String queuenmCheckc = (String) mpParam.get("queuenmCheckc");
    	
    	// 非必输项目
    	// 手机号
    	String phone = (String) mpParam.get("phone");
    	
    	// 特殊控制项目-二选一必填
    	// 等待人数
    	String waitNemop = (String) mpParam.get("waitNemop");
    	// 当前办理窗口
    	String curHandleWindow = (String) mpParam.get("curHandleWindow");
    	// 取号时间
    	String takenmTime = (String) mpParam.get("takenmTime");
    	
    	try {
    		
    		TblCustRtimeTakenm tblCustRtimeTakenm = mshopDbaMobileLiveUpMngSelectInterface.getCustRtimeTakenmInfoByOrgFtsParam(orgNo, liveUpNo, queuenmCheckc);
    		if (tblCustRtimeTakenm == null) {
        		// 向队列电视APP消息推送信息
        		super.towardsQueueTvAppNewsPushInfo(orgNo, liveUpNo, queuenmCheckc, null, curHandleWindow, waitNemop, null);
    		} else {
        		
        		// 向队列电视APP消息推送信息
        		super.towardsQueueTvAppNewsPushInfo(orgNo, liveUpNo, queuenmCheckc, tblCustRtimeTakenm.getServiceName(), curHandleWindow, waitNemop, tblCustRtimeTakenm.getReserve1());

        		// 向队列客户短信消息推送信息
        		
        		// 向队列客户微信消息推送信息
        		// 取号渠道 0-客户取号 1-客户经理取号 2-客户预约转号
        		if ("0".equals(tblCustRtimeTakenm.getReserve3())
        				|| "2".equals(tblCustRtimeTakenm.getReserve3())) {
        			super.towardsQueueCustWechatNewsPushInfo(tblCustRtimeTakenm.getWechatAppId(), tblCustRtimeTakenm.getWechatOpenId(), CommonsConst.WECHAT_MOULD_ID_1001, liveUpNo, curHandleWindow);
        		}
    		}
    		
    		super.towardsQueueCustWechatBankPush(orgNo, phone, liveUpNo, queuenmCheckc, curHandleWindow, waitNemop, takenmTime);
    		
        } catch(Exception e){
        	logger.error("分发柜面实时取号通知消息业务异常--" + e.getMessage(), e);
            return false;
        }
        logger.info("分发柜面实时取号通知消息业务结束--" + MessageConst.RETURN_MSG_2000000004);
    	return true;
    }
}
