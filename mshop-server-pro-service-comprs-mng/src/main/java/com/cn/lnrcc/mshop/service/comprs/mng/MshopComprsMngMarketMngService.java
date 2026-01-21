package com.cn.lnrcc.mshop.service.comprs.mng;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.dubbo.config.annotation.Reference;
import org.apache.dubbo.config.annotation.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import com.cn.lnrcc.mshop.bean.mobile.TblCustRtimeTakenm;
import com.cn.lnrcc.mshop.bean.mobile.TblMarketClueMngWithBLOBs;
import com.cn.lnrcc.mshop.bean.mobile.TblMarketClueRuleWithBLOBs;
import com.cn.lnrcc.mshop.bean.mobile.TblMarketWechatPush;
import com.cn.lnrcc.mshop.common.CommonsConst;
import com.cn.lnrcc.mshop.common.DbTblKeyConst;
import com.cn.lnrcc.mshop.common.MessageConst;
import com.cn.lnrcc.mshop.dba.mobile.MshopDbaMobileBuryptDataSelectInterface;
import com.cn.lnrcc.mshop.dba.mobile.MshopDbaMobileCustMngSelectInterface;
import com.cn.lnrcc.mshop.dba.mobile.MshopDbaMobileMarketMngSelectInterface;
import com.cn.lnrcc.mshop.dba.mobile.MshopDbaMobileMarketMngTransInterface;
import com.cn.lnrcc.mshop.dba.mobile.MshopDbaMobileOrgMngSelectInterface;
import com.cn.lnrcc.mshop.dba.mobile.MshopDbaMobileOutletsMngSelectInterface;
import com.cn.lnrcc.mshop.dock.inside.directc.crm.MshopDockInsideDirectcCrmQueryInterface;
import com.cn.lnrcc.mshop.dock.inside.directc.qws.MshopDockInsideDirectcQwsPushInterface;
import com.cn.lnrcc.mshop.plug.kafka.MshopPlugKafkaProInterface;
import com.cn.lnrcc.mshop.plug.redis.CacheInterface;
import com.cn.lnrcc.utils.json.JsonUtil;

/**
 * @金信微金融用户管理客户查询服务类
 * @author jiang66
 */
@Service(interfaceClass = MshopComprsMngMarketMngInterface.class)
@Component
public class MshopComprsMngMarketMngService extends MshopComprsMngCommonService implements MshopComprsMngMarketMngInterface {

	private final static Logger logger = LoggerFactory.getLogger(MshopComprsMngMarketMngService.class);

	/** Redis缓存操作类 */
	@Reference(timeout = 120000)
	private CacheInterface cacheInterface;

	/** 金信微金融数据层手机端客户管理接口 */
	@Reference(timeout = 120000)
	private MshopDbaMobileCustMngSelectInterface mshopDbaMobileCustMngSelectInterface;

    /** 金信微金融--对接服务层--内部直连--crm--查询--服务接口 */
    @Reference(timeout = 120000)
    private MshopDockInsideDirectcCrmQueryInterface mshopDockInsideDirectcCrmQueryInterface;

    /** 金信微金融数据层手机端营销管理事务接口 */
    @Reference(timeout = 120000)
    private MshopDbaMobileMarketMngTransInterface mshopDbaMobileMarketMngTransInterface;

    /** 金信微金融数据层手机端机构管理接口 */
    @Reference(timeout = 120000)
    private MshopDbaMobileOrgMngSelectInterface mshopDbaMobileOrgMngSelectInterface;
    
    /** 金信微金融数据层手机端营销管理接口 */
    @Reference(timeout = 120000)
    private MshopDbaMobileMarketMngSelectInterface mshopDbaMobileMarketMngSelectInterface;

    /** 金信微金融数据层手机端埋点数据接口 */
    @Reference(timeout = 120000)
    private MshopDbaMobileBuryptDataSelectInterface mshopDbaMobileBuryptDataSelectInterface;

	/** 插件层--金信微金融插件层Kafka队列服务生产者服务接口 */
	@Reference(timeout = 120000)
	private MshopPlugKafkaProInterface mshopPlugKafkaProInterface;

    /** 金信微金融--对接服务层--内部直连--qws--推送--服务接口 */
    @Reference(timeout = 120000)
    private MshopDockInsideDirectcQwsPushInterface mshopDockInsideDirectcQwsPushInterface;

	/**
	 * @整理收集营销数据
	 * @param mpParam
	 * @return
	 * @throws Exception
	 */
	public boolean arrangeCollectMarketData(Map<String, Object> mpParam) throws Exception {
        logger.info("整理收集营销数据业务开始--" + mpParam.toString());
    	// 队列消息ID
    	String queueNewsId = (String) mpParam.get("queueNewsId");
    	// 业务类型
    	String serviceType = (String) mpParam.get("serviceType");
    	// 消息模板ID
    	String newsMouldId = (String) mpParam.get("newsMouldId");
    	// 网点机构
    	String outletsOrg = (String) mpParam.get("outletsOrg");
    	// 推送话术
    	String pushScript = (String) mpParam.get("pushScript");
    	// 手机号
    	String phone = (String) mpParam.get("phone");
    	// 证件号
    	String certNo = (String) mpParam.get("certNo");
    	
    	if (CommonsConst.MARKET_SERVICE_TYPE_1001.equals(serviceType)) {
    		
    		Map<String, Object> mpCustMngSigninInfo = mshopDbaMobileCustMngSelectInterface.getCustMngSigninInfo(outletsOrg);
			if (!MessageConst.RETURN_CODE_0.equals(mpCustMngSigninInfo.get("errorCode"))) {
				logger.error("整理收集营销数据业务--该机构没有客户经理签到数据-" + outletsOrg);
			}
	    	
	    	List<Map<String, Object>> lstCustMngSigninInfo = (List<Map<String, Object>>) mpCustMngSigninInfo.get("custMngSigninInfo");
	    	
	    	if (lstCustMngSigninInfo != null && lstCustMngSigninInfo.size() > 0) {
	    		logger.info("整理收集营销数据业务--客户经理数--" + lstCustMngSigninInfo.size());
	    		List<TblMarketWechatPush> lstTblMarketWechatPush = new ArrayList<TblMarketWechatPush>();
	    		Map<String, Object> mpCustLabel = null;
	    		for (int i = 0; i < lstCustMngSigninInfo.size(); i++) {
	    			Map<String, Object> mpCustMngSigninInfo0 = lstCustMngSigninInfo.get(i);
	    			if (i == 0) {
	    	            //请求到三方系统的参数
	    	    		Map<String, Object> mpCrm = new HashMap<String, Object>();
	    	    		//法人行码
	    	    		mpCrm.put("farendma", (String) mpCustMngSigninInfo0.get("artifCode"));
	    	    		if (super.isEmpty(certNo)) {
		    	    		//客户手机号
		    	    		mpCrm.put("mobilePhone", phone);
	    	    		} else {
		    	    		//客户证件号
		    	    		mpCrm.put("identNo", certNo);
	    	    		}
	    	    		
	    	    		mpCustLabel = mshopDockInsideDirectcCrmQueryInterface.custLabelQuery(mpCrm);
	    	    		if (mpCustLabel == null) {
	    					logger.info("整理收集营销数据业务--未查询到客户数据-" + outletsOrg);
	    	    			break;
	    	    		}
	    	    		
	    	    		if (!super.checkCustMarketInfo(mpCustLabel)) {
	    					logger.error("整理收集营销数据业务--该客户不在营销范围内");
	    	    			break;
	    	    		}
	    			}
	    			
	    			TblMarketWechatPush tblMarketWechatPush = super.getCustMngMarketDataWechatPush(
	    					queueNewsId, serviceType, newsMouldId, phone, certNo, pushScript, mpCustMngSigninInfo0, mpCustLabel);
	    			lstTblMarketWechatPush.add(tblMarketWechatPush);
	    		}
	    		
	    		if (lstTblMarketWechatPush.size() > 0) {
		    		logger.info("整理收集营销数据业务--营销数据发送客户经理数--" + lstTblMarketWechatPush.size());
			    	mshopDbaMobileMarketMngTransInterface.insertBatchTblMarketWechatPushMapper(lstTblMarketWechatPush);
		    		
		    		for (TblMarketWechatPush tblMarketWechatPush : lstTblMarketWechatPush) {
	        			super.towardsQueueCustWechatNewsPushInfo(tblMarketWechatPush.getMarketId(), tblMarketWechatPush.getWechatAppId(), 
	        					tblMarketWechatPush.getWechatOpenId(), CommonsConst.WECHAT_MOULD_ID_1002, 
	        					super.formatDate(tblMarketWechatPush.getTransDate() + tblMarketWechatPush.getTransTime(), "yyyyMMddHHmmss", "yyyy-MM-dd HH:mm:ss"), 
	        					CommonsConst.MARKET_SERVICE_TYPE_NAME.get(serviceType), tblMarketWechatPush.getPushScript());
		    		}
	    		}
	    	}
    	}
        logger.info("整理收集营销数据业务结束");
    	return true;
	}
	
	/**
	 * @整理营销线索客户数据
	 * @param mpParam
	 * @return
	 * @throws Exception
	 */
	public boolean arrangeMarketClueCustData(Map<String, Object> mpParam) throws Exception {
        logger.info("整理营销线索客户数据业务开始--" + mpParam.toString());
    	// 商户号
    	String mchntNo = (String) mpParam.get("mchntNo");
    	// 小程序APPID
    	String wechatAppId = (String) mpParam.get("wechatAppId");
    	// 系统标识
    	String sysIdent = (String) mpParam.get("sysIdent");
    	// 线索类型
    	String clueType = (String) mpParam.get("clueType");
    	// 用户ID
    	String userId = (String) mpParam.get("userId");

		List<TblMarketClueRuleWithBLOBs> lstTblMarketClueRuleWithBLOBs = mshopDbaMobileMarketMngSelectInterface.getMarketClueRuleList(clueType);
		if (lstTblMarketClueRuleWithBLOBs != null && lstTblMarketClueRuleWithBLOBs.size() > 0) {
	        logger.info("整理营销线索客户数据业务开始--线索规则数:" + lstTblMarketClueRuleWithBLOBs.size());
			for (TblMarketClueRuleWithBLOBs tblMarketClueRuleWithBLOBs : lstTblMarketClueRuleWithBLOBs) {
				String artifOrg = null;
				String outletsOrg = null;
				if (!"0001".equals(tblMarketClueRuleWithBLOBs.getArtifOrg())) {
					if (tblMarketClueRuleWithBLOBs.getArtifOrg().equals(tblMarketClueRuleWithBLOBs.getOutletsOrg())) {
						artifOrg = tblMarketClueRuleWithBLOBs.getArtifOrg();
					} else {
						artifOrg = tblMarketClueRuleWithBLOBs.getArtifOrg();
						outletsOrg = tblMarketClueRuleWithBLOBs.getOutletsOrg();
					}
				}
				Map<String, Object> mpClueRule = new HashMap<String, Object>();
				if (super.isNotEmpty(tblMarketClueRuleWithBLOBs.getClueRule())) {
					mpClueRule = JsonUtil.jsonToMap(tblMarketClueRuleWithBLOBs.getClueRule());
				}
				// 线索类型 10-活跃客户 11-营销产品
				if ("10".equals(clueType)) {
			        logger.info("整理营销线索客户数据业务开始--10-活跃客户");
					super.handleMarketClueActiveCust(mchntNo, wechatAppId, clueType, sysIdent, userId, artifOrg, outletsOrg, mpClueRule);
				} else if ("11".equals(clueType)) {
			        logger.info("整理营销线索客户数据业务开始--11-营销产品");
					super.handleMarketClueMarketProduct(mchntNo, wechatAppId, clueType, sysIdent, userId, artifOrg, outletsOrg, mpClueRule);
				}
			}
		} else {
	        logger.info("整理营销线索客户数据业务结束--未发现线索规则");
		}
    	
        logger.info("整理营销线索客户数据业务结束--" + MessageConst.RETURN_MSG_2000000001);
    	return true;
	}
	
	/**
	 * @营销线索推送
	 * @param mpParam
	 * @return
	 * @throws Exception
	 */
	public boolean marketCluePush(Map<String, Object> mpParam) throws Exception {
        logger.info("营销线索推送业务开始--" + mpParam.toString());
		// 必输项目
    	// 线索ID
    	String clueId = (String) mpParam.get("clueId");
    	
    	try {
    		
    		TblMarketClueMngWithBLOBs tblMarketClueMngWithBLOBs = mshopDbaMobileMarketMngSelectInterface.selectByPrimaryKeyTblMarketClueMngMapper(clueId);
    		
    		if (tblMarketClueMngWithBLOBs == null) {
            	logger.error("营销线索推送业务异常--未发现该线索--" + clueId);
                return false;
    		}
    		
    		Map<String, Object> mpMarkeyClue = new HashMap<String, Object>();
    		if (super.isEmpty(tblMarketClueMngWithBLOBs.getCustMng())) {
    			// 线索状态 0-已办理 1-新线索 2-待领用 3-待办理
        		mpMarkeyClue.put("clueStatus", CommonsConst.CLUE_STATUS_2);
    		} else {
    			// 线索状态 0-已办理 1-新线索 2-待领用 3-待办理
        		mpMarkeyClue.put("clueStatus", CommonsConst.CLUE_STATUS_3);
        		// 领用日期
        		mpMarkeyClue.put("collectDate", super.getDate());
        		// 客户经理列表 Json格式(客户经理ID，操作，时间)
        		List<Map<String, Object>> lstCustMng = new ArrayList<Map<String, Object>>();
        		Map<String, Object> mpCustMng = new HashMap<String, Object>();
        		mpCustMng.put("客户经理ID", tblMarketClueMngWithBLOBs.getCustMng());
        		mpCustMng.put("操作", "领用");
        		mpCustMng.put("时间", super.getDatetime());
        		lstCustMng.add(mpCustMng);
        		mpMarkeyClue.put("custMngList", JsonUtil.lstMapToJson(lstCustMng));
    		}
    		boolean result = mshopDbaMobileMarketMngTransInterface.updateMarketClueData(clueId, CommonsConst.CLUE_STATUS_1, "kafka-push", mpMarkeyClue);
    		if (result) {
    			
        		Map<String, Object> mpMarkeyClue0 = new HashMap<String, Object>();
    			// 线索ID
        		mpMarkeyClue0.put("clueId", tblMarketClueMngWithBLOBs.getClueId());
    			// 线索来源渠道
        		mpMarkeyClue0.put("clueOriginChannel", tblMarketClueMngWithBLOBs.getClueOriginChannel());
    			// 线索类型 10-活跃客户 11-营销产品
        		mpMarkeyClue0.put("clueType", tblMarketClueMngWithBLOBs.getClueType());
                // 客户姓名
        		mpMarkeyClue0.put("custSname", super.tuomin(tblMarketClueMngWithBLOBs.getCustSname()));
                // 手机号
        		mpMarkeyClue0.put("phone", super.tuomin(tblMarketClueMngWithBLOBs.getPhone(), "3", 3, 4));
                // 证件号
        		mpMarkeyClue0.put("certNo", super.tuomin(tblMarketClueMngWithBLOBs.getCertNo(), "2", 3, 4));
    			// 线索状态
        		mpMarkeyClue0.put("clueStatus", tblMarketClueMngWithBLOBs.getClueStatus());
    			// 线索日期
        		mpMarkeyClue0.put("clueDate", tblMarketClueMngWithBLOBs.getClueDate());
    			// 领用日期
        		mpMarkeyClue0.put("collectDate", tblMarketClueMngWithBLOBs.getCollectDate());
    			// 已办理日期
        		mpMarkeyClue0.put("finishHandleDate", tblMarketClueMngWithBLOBs.getFinishHandleDate());
    			// 客户线索标签
        		mpMarkeyClue0.put("custClueTag", tblMarketClueMngWithBLOBs.getCustClueTag());
        		// 微信UNIONID
        		mpMarkeyClue0.put("wechatUnionId", tblMarketClueMngWithBLOBs.getWechatUnionId());
        		// 客户经理
        		mpMarkeyClue0.put("custMng", tblMarketClueMngWithBLOBs.getCustMng());

        		// 向移动工作平台推送消息 TODO
    	        logger.info("营销线索推送业务--向移动工作平台推送消息--未提供接口");
        		
        		// 向企业微信推送消息 TODO
    	        // 线索类型 10-活跃客户 11-营销产品
    	        if ("11".equals(tblMarketClueMngWithBLOBs.getClueType())) {
                    // 客户姓名
            		mpMarkeyClue0.put("custSname", tblMarketClueMngWithBLOBs.getCustSname());
        			// 手机号
            		mpMarkeyClue0.put("phone", tblMarketClueMngWithBLOBs.getPhone());
        	        mshopDockInsideDirectcQwsPushInterface.pushCustMarketClueInfo(mpMarkeyClue0);
        	        logger.info("营销线索推送业务--向企业微信推送消息");
    	        }
    		}
    		
        } catch(Exception e){
        	logger.error("营销线索推送业务异常--" + e.getMessage(), e);
            return false;
        }
    	
        logger.info("营销线索推送业务结束--" + MessageConst.RETURN_MSG_2000000001);
    	return true;
	}

}
