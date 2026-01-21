package com.cn.lnrcc.mshop.service.comprs.mng;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.dubbo.config.annotation.Reference;
import org.apache.dubbo.config.annotation.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.cn.lnrcc.mshop.bean.mobile.TblNumTransfDataTotal;
import com.cn.lnrcc.mshop.bean.mobile.TblUserVisitAmountTotal;
import com.cn.lnrcc.mshop.common.CommonsConst;
import com.cn.lnrcc.mshop.common.DbTblKeyConst;
import com.cn.lnrcc.mshop.common.MessageConst;
import com.cn.lnrcc.mshop.common.RedisKeyConst;
import com.cn.lnrcc.mshop.config.ServiceComprsMngConfig;
import com.cn.lnrcc.mshop.dba.flycms.MshopDbaFlycmsArticleMngSelectInterface;
import com.cn.lnrcc.mshop.dba.mobile.MshopDbaMobileBuryptDataSelectInterface;
import com.cn.lnrcc.mshop.dba.mobile.MshopDbaMobileBuryptDataTransInterface;
import com.cn.lnrcc.mshop.dba.mobile.MshopDbaMobileCommonMngSelectInterface;
import com.cn.lnrcc.mshop.dba.mobile.MshopDbaMobileCustMngSelectInterface;
import com.cn.lnrcc.mshop.dba.mobile.MshopDbaMobileMarketMngSelectInterface;
import com.cn.lnrcc.mshop.dba.mobile.MshopDbaMobileOrgMngSelectInterface;
import com.cn.lnrcc.mshop.dba.mobile.MshopDbaMobileOutletsMngSelectInterface;
import com.cn.lnrcc.mshop.dock.esb.cbs.MshopDockEsbCBSC0230005Interface;
import com.cn.lnrcc.mshop.dock.esb.entity.cbs.MshopDockEsbCBSC023000507LstminxiRespEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.cbs.MshopDockEsbCBSC023000507ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.cbs.MshopDockEsbCBSC023000507RespEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.pms.MshopDockEsbPMSP103000901ListRespEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.pms.MshopDockEsbPMSP103000901ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.pms.MshopDockEsbPMSP103000901RespEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.pms.MshopDockEsbPMSXXXXXXXX01ListRespEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.pms.MshopDockEsbPMSXXXXXXXX01ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.pms.MshopDockEsbPMSXXXXXXXX01RespEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.wmp.MshopDockEsbWMPP053000502Img_InfosRespEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.wmp.MshopDockEsbWMPP053000502Prod_InfosRespEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.wmp.MshopDockEsbWMPP053000502ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.wmp.MshopDockEsbWMPP053000502RespEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.wmp.MshopDockEsbWMPP063001012ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.wmp.MshopDockEsbWMPP063001012RespEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.wmp.MshopDockEsbWMPP063001012RowsRespEntity;
import com.cn.lnrcc.mshop.dock.esb.pms.MshopDockEsbPMSP1030009Interface;
import com.cn.lnrcc.mshop.dock.esb.pms.MshopDockEsbPMSXXXXXXXXInterface;
import com.cn.lnrcc.mshop.dock.esb.wmp.MshopDockEsbWMPP0530005Interface;
import com.cn.lnrcc.mshop.dock.esb.wmp.MshopDockEsbWMPP0630010Interface;
import com.cn.lnrcc.mshop.dock.inside.directc.crm.MshopDockInsideDirectcCrmQueryInterface;
import com.cn.lnrcc.mshop.dock.inside.directc.open.MshopDockInsideDirectcOpenQueryInterface;
import com.cn.lnrcc.mshop.plug.redis.CacheInterface;
import com.cn.lnrcc.utils.json.JsonUtil;

/**
 * @金信微金融用户管理客户查询服务类
 * @author jiang66
 */
@Service(interfaceClass = MshopComprsMngUserQueryInterface.class)
@Component
public class MshopComprsMngUserQueryService extends MshopComprsMngCommonService implements MshopComprsMngUserQueryInterface {

	private final static Logger logger = LoggerFactory.getLogger(MshopComprsMngUserQueryService.class);

    /** 业务层--金信微金融业务层综合管理服务群模块配置 */
    @Autowired
    private ServiceComprsMngConfig serviceComprsMngConfig;

	/** Redis缓存操作类 */
	@Reference(timeout = 120000)
	private CacheInterface cacheInterface;
    
    /** 金信微金融--对接服务层--内部直连--开放平台--查询--服务接口 */
    @Reference(timeout = 120000)
    private MshopDockInsideDirectcOpenQueryInterface mshopDockInsideDirectcOpenQueryInterface;

    /** 金信微金融数据层手机端机构管理接口 */
    @Reference(timeout = 120000)
    private MshopDbaMobileOrgMngSelectInterface mshopDbaMobileOrgMngSelectInterface;

    /** 金信微金融数据层手机端埋点数据接口 */
    @Reference(timeout = 120000)
    private MshopDbaMobileBuryptDataSelectInterface mshopDbaMobileBuryptDataSelectInterface;
    
    /** 金信微金融数据层手机端客户管理接口 */
    @Reference(timeout = 120000)
    private MshopDbaMobileCustMngSelectInterface mshopDbaMobileCustMngSelectInterface;
    
    /** 金信微金融数据层手机端营销管理接口 */
    @Reference(timeout = 120000)
    private MshopDbaMobileMarketMngSelectInterface mshopDbaMobileMarketMngSelectInterface;
    
    /** 金信微金融数据层手机端网点管理接口 */
    @Reference(timeout = 120000)
    private MshopDbaMobileOutletsMngSelectInterface mshopDbaMobileOutletsMngSelectInterface;

    /** 金信微金融数据层文章资讯文章管理接口 */
    @Reference(timeout = 120000)
    private MshopDbaFlycmsArticleMngSelectInterface mshopDbaFlycmsArticleMngSelectInterface;
    
    /** 金信微金融--对接服务层--ESB代理--产品营销平台--产品列表查询--服务接口 */
    @Reference(timeout = 120000)
    private MshopDockEsbPMSP1030009Interface mshopDockEsbPMSP1030009Interface;
    
    /** 金信微金融--对接服务层--ESB代理--核心业务系统--核心账户信息查询--服务接口 */
    @Reference(timeout = 120000)
    private MshopDockEsbCBSC0230005Interface mshopDockEsbCBSC0230005Interface;

    /** 金信微金融数据层手机端通用管理接口 */
    @Reference(timeout = 120000)
    private MshopDbaMobileCommonMngSelectInterface mshopDbaMobileCommonMngSelectInterface;
    
    /** 金信微金融数据层手机端埋点数据事务接口 */
    @Reference(timeout = 120000)
    private MshopDbaMobileBuryptDataTransInterface mshopDbaMobileBuryptDataTransInterface;

    /** 金信微金融--对接服务层--ESB代理--产品营销平台--产品交易统计--服务接口 */
    @Reference(timeout = 120000)
    private MshopDockEsbPMSXXXXXXXXInterface mshopDockEsbPMSXXXXXXXXInterface;
    
    /** 金信微金融--对接服务层--ESB代理--个人财富系统--保险代销业务信息查询--服务接口 */
    @Reference(timeout = 120000)
    private MshopDockEsbWMPP0630010Interface mshopDockEsbWMPP0630010Interface;

    /** 金信微金融--对接服务层--ESB代理--个人财富系统--贵金属产品信息查询--服务接口 */
    @Reference(timeout = 120000)
    private MshopDockEsbWMPP0530005Interface mshopDockEsbWMPP0530005Interface;

    /**
     * @根据访问日期查询用户信息
     * @param visitDate 访问日期
     * @param returnCount 返回条数
     * @return
     */
	public boolean selectUserInfoByVisitDate(String visitDate, int returnCount) throws Exception {
        logger.info("根据访问日期查询用户信息业务开始--visitDate:" + visitDate + "--returnCount:" + returnCount);
        boolean bl = true;
        
        boolean blCheck = true;
        int startCount = 1;

        String wechatAppId0 = "";
        String wechatOpenId0 = "";
        String visitorRandomId0 = "";
        String outletsOrg0 = "";
        String artifOrg0 = "";
        String custMngId0 = "";
        String clientIp0 = "";
        String longitude0 = "";
        String latitude0 = "";
        
		Map<String, Object> mpCheck0 = new HashMap<String, Object>();
        
        while (blCheck) {
            logger.info("根据访问日期查询用户信息业务开始--visitDate:" + visitDate + "--startCount:" + startCount + "--returnCount:" + returnCount);
            List<Map<String, Object>> lstUserInfo = 
            		mshopDbaMobileBuryptDataSelectInterface.selectUserInfoByVisitDate(visitDate, startCount, returnCount);
            
            if (lstUserInfo != null && lstUserInfo.size() > 0) {
            	for (int i = 0; i < lstUserInfo.size(); i++) {
            		Map<String, Object> mpUserInfo = lstUserInfo.get(i);
                    String wechatAppId = (String) mpUserInfo.get("wechatAppId");
                    String wechatOpenId = (String) mpUserInfo.get("wechatOpenId");
                    String visitorRandomId = (String) mpUserInfo.get("visitorRandomId");

                    if (wechatAppId0.equals(wechatAppId) && wechatOpenId0.equals(wechatOpenId)) {
                    } else {
                    	if (super.isNotEmpty(wechatAppId0) && super.isNotEmpty(wechatOpenId0)) {
                        	// 用户类型
                        	String userType = CommonsConst.USER_TYPE_1;
                    		if (wechatOpenId0.equals(visitorRandomId0)) {
                    			userType = CommonsConst.USER_TYPE_0;
                    			if(super.isNotEmpty(visitorRandomId0)) {
                    				// 当游客转变成普通用户后，游客数据可以不进入用户表
                            		if (mpCheck0.containsKey(visitorRandomId0)) {
                            			continue;
                            		}
                    			}
                    		}
                    		super.increaseWechatCustInfoDefendQueue("MSHOP-" + CommonsConst.CUST_ORIGIN_CHANNEL_1007, wechatAppId0, wechatOpenId0, null, null, null, 
                    				null, null, null, null, null, null, outletsOrg0, artifOrg0, longitude0, latitude0, custMngId0, clientIp0, userType);
                    		
                    		mpCheck0.put(visitorRandomId0, "0");
                    	}
                		wechatAppId0 = wechatAppId;
                		wechatOpenId0 = wechatOpenId;
                		visitorRandomId0 = visitorRandomId;
                    }

                	if (super.isEmpty(outletsOrg0)) {
                		outletsOrg0 = (String) mpUserInfo.get("outletsOrg");
                	}
                	if (super.isEmpty(artifOrg0)) {
                		artifOrg0 = (String) mpUserInfo.get("artifOrg");
                	}
                	if (super.isEmpty(custMngId0)) {
                		custMngId0 = (String) mpUserInfo.get("custMngId");
                	}
                	if (super.isEmpty(clientIp0)) {
                		clientIp0 = (String) mpUserInfo.get("clientIp");
                	}
                	if (super.isEmpty(longitude0)) {
                		longitude0 = (String) mpUserInfo.get("longitude");
                	}
                	if (super.isEmpty(latitude0)) {
                		latitude0 = (String) mpUserInfo.get("latitude");
                	}
            	}
            }
    		mpCheck0 = new HashMap<String, Object>();
            // 更新最后一条
        	if (super.isNotEmpty(wechatAppId0) && super.isNotEmpty(wechatOpenId0)) {
            	// 用户类型
            	String userType = null;
        		if (wechatOpenId0.equals(visitorRandomId0)) {
        			userType = CommonsConst.USER_TYPE_0;
        		} else {
        			userType = CommonsConst.USER_TYPE_1;
        		}
        		super.increaseWechatCustInfoDefendQueue("MSHOP-" + CommonsConst.CUST_ORIGIN_CHANNEL_1007, wechatAppId0, wechatOpenId0, null, null, null, 
        				null, null, null, null, null, null, outletsOrg0, artifOrg0, longitude0, latitude0, custMngId0, clientIp0, userType);
        	}
            
            // 为空或者实际返回条数小于规定返回条数时 跳出循环
            if (lstUserInfo == null || lstUserInfo.size() < returnCount) {
            	blCheck = false;
            }
            // 下次开始行数
            startCount = startCount + returnCount;
        }

        logger.info("根据访问日期查询用户信息业务结束");
        return bl;
    }
	
	/**
	 * @获取用户统计信息
	 * @param mpParam
	 * @return
	 * @throws Exception
	 */
	public Map<String, Object> getUserTotalInfo(Map<String, Object> mpParam) throws Exception {
        logger.info("获取用户统计信息业务开始--" + mpParam.toString());
		Map<String, Object> mpResp = new HashMap<String, Object>();

    	// 微信小程序ID
    	String wechatAppId = (String) mpParam.get("wechatAppId");
    	// 法人机构
    	String artifOrg = (String) mpParam.get("artifOrg");
    	// 网点机构
    	String outletsOrg = (String) mpParam.get("outletsOrg");
    	// 客户经理ID
    	String custMngId = (String) mpParam.get("custMngId");
    	// 客户经理微信小程序ID
    	String manageWechatAppId = (String) mpParam.get("manageWechatAppId");
    	
    	String totalDate = super.getDate();

		List<Map<String, Object>> lstUserTotal = new ArrayList<Map<String, Object>>();

		// 统计类型 A0-用户数
		// 微信用户数
    	Map<String, Object> mpUserTotalInfo = mshopDbaMobileCustMngSelectInterface.getUserTotalInfo(totalDate, wechatAppId, artifOrg, outletsOrg, custMngId);
    	if (mpUserTotalInfo != null && MessageConst.RETURN_CODE_0.equals(mpUserTotalInfo.get("errorCode"))) {
    		Map<String, Object> mpWechatUserTotal = (Map<String, Object>) mpUserTotalInfo.get("userTotalInfo");
    		mpWechatUserTotal.put("totalCode", CommonsConst.TOTAL_TYPE_A0);
    		mpWechatUserTotal.put("totalName", CommonsConst.TOTAL_TYPE_NAME.get(CommonsConst.TOTAL_TYPE_A0));
        	lstUserTotal.add(mpWechatUserTotal);
    	}

		// 统计类型 A1-访问量
    	// 客户访问量
    	if (super.isEmpty(artifOrg) && super.isEmpty(outletsOrg) && super.isEmpty(custMngId)) {
        	Map<String, Object> mpUserVisitTotalInfo = mshopDbaMobileBuryptDataSelectInterface.getUserVisitTotalInfo(totalDate, wechatAppId, artifOrg, outletsOrg, custMngId);
        	if (mpUserVisitTotalInfo != null && MessageConst.RETURN_CODE_0.equals(mpUserVisitTotalInfo.get("errorCode"))) {
        		Map<String, Object> mpUserVisitTotal = (Map<String, Object>) mpUserVisitTotalInfo.get("userTotalInfo");
        		mpUserVisitTotal.put("totalCode", CommonsConst.TOTAL_TYPE_A1);
        		mpUserVisitTotal.put("totalName", CommonsConst.TOTAL_TYPE_NAME.get(CommonsConst.TOTAL_TYPE_A1));
            	lstUserTotal.add(mpUserVisitTotal);
        	}
    	}

		// 统计类型 A2-业务量
    	// 业务统计量  create by 牟林 
    	Map<String, Object> mpUserServiceTotalInfo = mshopDbaMobileBuryptDataSelectInterface.getServiceTotalInfo(totalDate, wechatAppId, artifOrg, outletsOrg, custMngId);
    	if (mpUserServiceTotalInfo != null && MessageConst.RETURN_CODE_0.equals(mpUserServiceTotalInfo.get("errorCode"))) {
    		Map<String, Object> mpUserServiceTotal = (Map<String, Object>) mpUserServiceTotalInfo.get("userTotalInfo");
    		mpUserServiceTotal.put("totalCode", CommonsConst.TOTAL_TYPE_A2);
    		mpUserServiceTotal.put("totalName", CommonsConst.TOTAL_TYPE_NAME.get(CommonsConst.TOTAL_TYPE_A2));
        	lstUserTotal.add(mpUserServiceTotal);
    	}
    	
    	// 统计类型 A4-用户时效数据统计量-TODO
    	Map<String, Object> mpUserPeroftmTotalInfo = mshopDbaMobileBuryptDataTransInterface.getUserPeroftmTotalInfo(totalDate, wechatAppId, artifOrg, outletsOrg, custMngId);
    	if (mpUserPeroftmTotalInfo != null && MessageConst.RETURN_CODE_0.equals(mpUserPeroftmTotalInfo.get("errorCode"))) {
    		Map<String, Object> mpUserPeroftmTotal = (Map<String, Object>) mpUserPeroftmTotalInfo.get("userTotalInfo");
    		mpUserPeroftmTotal.put("totalCode", CommonsConst.TOTAL_TYPE_A4);
    		mpUserPeroftmTotal.put("totalName", CommonsConst.TOTAL_TYPE_NAME.get(CommonsConst.TOTAL_TYPE_A4));
        	lstUserTotal.add(mpUserPeroftmTotal);
    	}

		// 统计类型 A5-关注客户经理客户量
		// create by 牟林 通过客户经理ID、网点机构ID、法人机构ID统计对应用户总数并计算日增
		Map<String, Object> mpUserTotalNumInfo = mshopDbaMobileOutletsMngSelectInterface.getFollowCustMngCustCount(
				totalDate, wechatAppId, artifOrg, outletsOrg, custMngId);
    	if (mpUserTotalNumInfo != null && MessageConst.RETURN_CODE_0.equals(mpUserTotalNumInfo.get("errorCode"))) {
    		Map<String, Object> mpUserTotalNum = (Map<String, Object>) mpUserTotalNumInfo.get("userTotalInfo");
    		mpUserTotalNum.put("totalCode", CommonsConst.TOTAL_TYPE_A5);
    		mpUserTotalNum.put("totalName", CommonsConst.TOTAL_TYPE_NAME.get(CommonsConst.TOTAL_TYPE_A5));
        	lstUserTotal.add(mpUserTotalNum);
    	}

		// 统计类型 A6-客户销推送量-TODO
    	
		// 统计类型 A7-客户经理营销推送量
    	if (super.isNotEmpty(manageWechatAppId)) {
        	Map<String, Object> mpCustmngTotalInfo = mshopDbaMobileMarketMngSelectInterface.getCustmngCustPushTotalInfo(totalDate, wechatAppId, manageWechatAppId, artifOrg, outletsOrg, custMngId);
    		if (mpCustmngTotalInfo != null && MessageConst.RETURN_CODE_0.equals(mpCustmngTotalInfo.get("errorCode"))) {
        		Map<String, Object> mpCustmngTotal = (Map<String, Object>) mpCustmngTotalInfo.get("userTotalInfo");
        		mpCustmngTotal.put("totalCode", CommonsConst.TOTAL_TYPE_A7);
        		mpCustmngTotal.put("totalName", CommonsConst.TOTAL_TYPE_NAME.get(CommonsConst.TOTAL_TYPE_A7));
            	lstUserTotal.add(mpCustmngTotal);
        	}
    	}
    	
		// 统计类型 A8-商户推送量-TODO

        // 用户统计
        mpResp.put("userTotal", lstUserTotal);
    	
        logger.info("获取用户统计信息业务结束--" + MessageConst.RETURN_MSG_2000000004);
        // 返回状态码
        mpResp.put("errorCode", MessageConst.RETURN_CODE_0);
        // 业务状态码
        mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000000004);
    	return mpResp;
	}
	
	/**
	 * @获取指定类别产品列表
	 * @param mpParam
	 * @return
	 * @throws Exception
	 */
	public Map<String, Object> getAppointTypeProductList(Map<String, Object> mpParam) throws Exception {
        logger.info("获取指定类别产品列表业务开始--" + mpParam.toString());
		Map<String, Object> mpResp = new HashMap<String, Object>();

    	// 业务跳转ID
    	String serviceJumpId = (String) mpParam.get("serviceJumpId");
    	// 法人机构
    	String artifOrg = (String) mpParam.get("artifOrg");
    	// 网点机构
    	String outletsOrg = (String) mpParam.get("outletsOrg");
    	// 客户经理ID
    	String custMngTellerNo = (String) mpParam.get("custMngTellerNo");
    	// 来源渠道
    	String ori = (String) mpParam.get("ori");
    	
		List<Map<String, Object>> lstProduct = new ArrayList<Map<String, Object>>();
		
		switch (serviceJumpId) {
		// 生活缴费 create by 牟林
		case CommonsConst.JUMP_ID_A007:
			Map<String, Object> mpParam2 = new HashMap<String, Object>();
			// 法人机构号 
			mpParam2.put("branchId", artifOrg);
			Map<String, Object> mpResp2 = mshopDockInsideDirectcOpenQueryInterface.getLifePaytalInfoList(mpParam2);
	        logger.info("获取指定类别产品列表业务--生活缴费-" + mpResp2.toString());
			if (MessageConst.RETURN_CODE_0.equals(mpResp2.get("errorCode"))) {
				List<Map<String, Object>> lstLifePayInfo = (List<Map<String, Object>>) mpResp2.get("lifePaytalInfoList");
				if (lstLifePayInfo != null && lstLifePayInfo.size() > 0) {
					for (Map<String, Object> mpLifePayInfo : lstLifePayInfo) {
						Map<String, Object> mpProduct = new HashMap<String, Object>();
						// 产品信息
						mpProduct.put("productInfo", JsonUtil.mapToJson(mpLifePayInfo));
						// 动态参数
						mpProduct.put("dynamicParam", JsonUtil.objectToJson(new String[] {(String) mpLifePayInfo.get("stmtId"), (String) mpLifePayInfo.get("stmtNm"), "", "", "0"}));
						// 项目ID
						String itmId = (String) mpLifePayInfo.get("itmId");
						// 图标
						Map<String, Object> mpCodeValueInfo = mshopDbaMobileCommonMngSelectInterface.getCodeValueInfo("MSHOP", "1015", itmId);
						if (mpCodeValueInfo != null && mpCodeValueInfo.size() > 0 
								&& MessageConst.RETURN_CODE_0.equals(mpCodeValueInfo.get("errorCode"))) {
							// 产品简介
							mpProduct.put("productIntrod", mpCodeValueInfo.get("constName"));
							// 产品图标
							mpProduct.put("productIcon", mpCodeValueInfo.get("constValue"));
						}
						lstProduct.add(mpProduct);
					}
				}
			}
			break;
		// 贵金属
		case CommonsConst.JUMP_ID_A011:
			
			MshopDockEsbWMPP053000502ReqEntity mshopDockEsbWMPP053000502ReqEntity = new MshopDockEsbWMPP053000502ReqEntity();
			// 交易机构编号	Tx_Org_Num 个人财富系统按照网点机构配置的营销规则
			mshopDockEsbWMPP053000502ReqEntity.setTx_Org_Num(outletsOrg);
			// 客户类型	Customer_Type 1-个人客户;2-对公客户
			mshopDockEsbWMPP053000502ReqEntity.setCustomer_Type("1");
			// Query_Start_Page	查询起始页数 起始页数为1
			mshopDockEsbWMPP053000502ReqEntity.setQuery_Start_Page("1");
			// Query_Page_Size	每页记录条数
			mshopDockEsbWMPP053000502ReqEntity.setQuery_Page_Size("500");
			// Prod_Query_Type	产品查询类型 1-全部;2-可购买;3-可预约;4-在售
			mshopDockEsbWMPP053000502ReqEntity.setProd_Query_Type("4");
			// Is_Book_Before	是否预约在前 1-是;0-否
			mshopDockEsbWMPP053000502ReqEntity.setIs_Book_Before("1");
			MshopDockEsbWMPP053000502RespEntity mshopDockEsbWMPP053000502RespEntity = mshopDockEsbWMPP0530005Interface.call02ToT900102(mshopDockEsbWMPP053000502ReqEntity);
	        logger.info("获取指定类别产品列表业务--贵金属-" + JsonUtil.objectToJson(mshopDockEsbWMPP053000502RespEntity));
			if (MessageConst.RETURN_CODE_S.equals(mshopDockEsbWMPP053000502RespEntity.getRspSt())) {
				List<MshopDockEsbWMPP053000502Prod_InfosRespEntity> lstMshopDockEsbWMPP053000502Prod_InfosRespEntity = mshopDockEsbWMPP053000502RespEntity.getLstMshopDockEsbWMPP053000502Prod_InfosRespEntity();
				if (lstMshopDockEsbWMPP053000502Prod_InfosRespEntity != null && lstMshopDockEsbWMPP053000502Prod_InfosRespEntity.size() > 0) {
					for (MshopDockEsbWMPP053000502Prod_InfosRespEntity mshopDockEsbWMPP053000502Prod_InfosRespEntity : lstMshopDockEsbWMPP053000502Prod_InfosRespEntity) {
						Map<String, Object> mpProduct = new HashMap<String, Object>();
						
						String imgCode = "";
						List<MshopDockEsbWMPP053000502Img_InfosRespEntity> lstMshopDockEsbWMPP053000502Img_InfosRespEntity =
								mshopDockEsbWMPP053000502Prod_InfosRespEntity.getLstMshopDockEsbWMPP053000502Img_InfosRespEntity();
						if (lstMshopDockEsbWMPP053000502Img_InfosRespEntity != null && lstMshopDockEsbWMPP053000502Img_InfosRespEntity.size() > 0) {
							for (MshopDockEsbWMPP053000502Img_InfosRespEntity mshopDockEsbWMPP053000502Img_InfosRespEntity : lstMshopDockEsbWMPP053000502Img_InfosRespEntity) {
								// Img_Type	图片类型 0-列表图;1-轮播图;2-详情图
								// Relative_Path	相对路径
								if ("0".equals(mshopDockEsbWMPP053000502Img_InfosRespEntity.getImg_Type())) {
									imgCode = mshopDockEsbWMPP053000502Img_InfosRespEntity.getRelative_Path();
									break;
								}
							}
						}

						Map<String, Object> mpProd_Infos = new HashMap<String, Object>();
						// Company_Code	贵金属公司代码
						mpProd_Infos.put("Company_Code", mshopDockEsbWMPP053000502Prod_InfosRespEntity.getCompany_Code());
						// Company_Name	贵金属公司名称
						mpProd_Infos.put("Company_Name", mshopDockEsbWMPP053000502Prod_InfosRespEntity.getCompany_Name());
						// Prod_Code	产品代码
						mpProd_Infos.put("Prod_Code", mshopDockEsbWMPP053000502Prod_InfosRespEntity.getProd_Code());
						// Prod_Name	产品名称
						mpProd_Infos.put("Prod_Name", mshopDockEsbWMPP053000502Prod_InfosRespEntity.getProd_Name());
						// Sale_Type	销售方式
						mpProd_Infos.put("Sale_Type", mshopDockEsbWMPP053000502Prod_InfosRespEntity.getSale_Type());
						// Sale_Price	销售价格
						mpProd_Infos.put("Sale_Price", mshopDockEsbWMPP053000502Prod_InfosRespEntity.getSale_Price());
						// 列表图片
						mpProd_Infos.put("imgCode", serviceComprsMngConfig.getNmetalImgAddr() + imgCode);
						
						// 产品信息
						mpProduct.put("productInfo", JsonUtil.mapToJson(mpProd_Infos));
						// 动态参数 贵金属详情页 路由参数 /InsuranceQRCode?type=2&value=TZ230023&imgCode=M9%2FIMAGE%2FGJS001%2FGJS001TZ2300231679016996882.jpg
						// type-产品类型、value-产品代码、imgCode-图片路径
						String[] dynamicParam = new String[] {
								outletsOrg, custMngTellerNo, ori,
								mshopDockEsbWMPP053000502Prod_InfosRespEntity.getSale_Type(), 
								mshopDockEsbWMPP053000502Prod_InfosRespEntity.getProd_Code(), imgCode};
//						mpProduct.put("dynamicParam", new String[] {super.appendKeyValue("type", mshopDockEsbWMPP053000502Prod_InfosRespEntity.getSale_Type(),
//								"value", mshopDockEsbWMPP053000502Prod_InfosRespEntity.getProd_Code(),
//								"imgCode", imgCode)});
						mpProduct.put("dynamicParam", JsonUtil.beanToJson(dynamicParam));
						lstProduct.add(mpProduct);
					}
				}
			}
			break;
		// 保险
		case CommonsConst.JUMP_ID_A013:

			MshopDockEsbWMPP063001012ReqEntity mshopDockEsbWMPP063001012ReqEntity = new MshopDockEsbWMPP063001012ReqEntity();
			// 交易机构编号	Tx_Org_Num 个人财富系统按照网点机构配置的营销规则
			mshopDockEsbWMPP063001012ReqEntity.setTx_Org_Num(outletsOrg);
			// 客户类型	Customer_Type 1-个人客户;2-对公客户
			mshopDockEsbWMPP063001012ReqEntity.setCustomer_Type("1");
			// Query_Start_Page	查询起始页数 起始页数为1
			mshopDockEsbWMPP063001012ReqEntity.setQuery_Start_Page("1");
			// Query_Page_Size	每页记录条数
			mshopDockEsbWMPP063001012ReqEntity.setQuery_Page_Size("500");
			MshopDockEsbWMPP063001012RespEntity mshopDockEsbWMPP063001012RespEntity = mshopDockEsbWMPP0630010Interface.call12ToT700055(mshopDockEsbWMPP063001012ReqEntity);
	        logger.info("获取指定类别产品列表业务--保险-" + JsonUtil.objectToJson(mshopDockEsbWMPP063001012RespEntity));
			if (MessageConst.RETURN_CODE_S.equals(mshopDockEsbWMPP063001012RespEntity.getRspSt())) {
				List<MshopDockEsbWMPP063001012RowsRespEntity> lstMshopDockEsbWMPP053000502Prod_InfosRespEntity = mshopDockEsbWMPP063001012RespEntity.getLstMshopDockEsbWMPP063001012RowsRespEntity();
				if (lstMshopDockEsbWMPP053000502Prod_InfosRespEntity != null && lstMshopDockEsbWMPP053000502Prod_InfosRespEntity.size() > 0) {
					for (MshopDockEsbWMPP063001012RowsRespEntity mshopDockEsbWMPP063001012RowsRespEntity : lstMshopDockEsbWMPP053000502Prod_InfosRespEntity) {
						Map<String, Object> mpProduct = new HashMap<String, Object>();

						Map<String, Object> mpProd_Infos = new HashMap<String, Object>();
						// Insure_Org_Cd	保险公司代码
						mpProd_Infos.put("Insure_Org_Cd", mshopDockEsbWMPP063001012RowsRespEntity.getInsure_Org_Cd());
						// Insure_Org_Name	保险公司名称
						mpProd_Infos.put("Insure_Org_Name", mshopDockEsbWMPP063001012RowsRespEntity.getInsure_Org_Name());
						// Insure_Prod_Cd	保险产品代码
						mpProd_Infos.put("Insure_Prod_Cd", mshopDockEsbWMPP063001012RowsRespEntity.getInsure_Prod_Cd());
						// Insure_Prod_Name	保险产品名称
						mpProd_Infos.put("Insure_Prod_Name", mshopDockEsbWMPP063001012RowsRespEntity.getInsure_Prod_Name());
						// Insured_Start_Age	被保人投保起始年龄
						mpProd_Infos.put("Insured_Start_Age", mshopDockEsbWMPP063001012RowsRespEntity.getInsured_Start_Age());
						// Insured_End_Age	被保人投保终止年龄
						mpProd_Infos.put("Insured_End_Age", mshopDockEsbWMPP063001012RowsRespEntity.getInsured_End_Age());
						// First_Amount	起售金额
						mpProd_Infos.put("First_Amount", mshopDockEsbWMPP063001012RowsRespEntity.getFirst_Amount());

						// 产品信息
						mpProduct.put("productInfo", JsonUtil.mapToJson(mpProd_Infos));
						// 动态参数 保险产品详情页路由参数 /InsuranceQRCode?is_plan=0&insure_prod_cd=U120000076
						// is_plan-是否有方案、insure_prod_cd-产品代码
						String[] dynamicParam = new String[] {
								outletsOrg, custMngTellerNo, ori,
								mshopDockEsbWMPP063001012RowsRespEntity.getIsplan(), 
								mshopDockEsbWMPP063001012RowsRespEntity.getInsure_Prod_Cd(), ""};
//						mpProduct.put("dynamicParam", new String[] {super.appendKeyValue("is_plan", mshopDockEsbWMPP063001012RowsRespEntity.getIsplan(),
//								"insure_prod_cd", mshopDockEsbWMPP063001012RowsRespEntity.getInsure_Prod_Cd())});
						mpProduct.put("dynamicParam", JsonUtil.beanToJson(dynamicParam));
						lstProduct.add(mpProduct);
					}
				}
			}
			break;
		// 存款产品
		case CommonsConst.JUMP_ID_B002:
			MshopDockEsbPMSP103000901ReqEntity mshopDockEsbPMSP103000901ReqEntity = new MshopDockEsbPMSP103000901ReqEntity();
			// 客户类型 I-个人;C-对公
			mshopDockEsbPMSP103000901ReqEntity.setHead_cust_type("I");
			// 交易机构
			mshopDockEsbPMSP103000901ReqEntity.setHead_sub_branch_code("3004");
			// 法人机构号
			mshopDockEsbPMSP103000901ReqEntity.setBranch_no(artifOrg);
			// 查询起始行数
			mshopDockEsbPMSP103000901ReqEntity.setQuery_begin_line("0");
			// 查询条数
			mshopDockEsbPMSP103000901ReqEntity.setQuery_num("100");
	    	// 起始存期
	    	String periodbeg = (String) mpParam.get("periodbeg");
	    	mshopDockEsbPMSP103000901ReqEntity.setPeriodbeg(periodbeg);
	    	// 终止存期
	    	String periodend = (String) mpParam.get("periodend");
	    	mshopDockEsbPMSP103000901ReqEntity.setPeriodend(periodend);
			MshopDockEsbPMSP103000901RespEntity mshopDockEsbPMSP103000901RespEntity = mshopDockEsbPMSP1030009Interface.call01ToS10010(mshopDockEsbPMSP103000901ReqEntity); 
	        logger.info("获取指定类别产品列表业务--存款产品-" + JsonUtil.objectToJson(mshopDockEsbPMSP103000901RespEntity));

			if (MessageConst.RETURN_CODE_S.equals(mshopDockEsbPMSP103000901RespEntity.getRspSt())) {
				List<MshopDockEsbPMSP103000901ListRespEntity> lstDepositProductionInfo = mshopDockEsbPMSP103000901RespEntity.getLstMshopDockEsbPMSP103000901ListRespEntity();
				if (lstDepositProductionInfo != null && lstDepositProductionInfo.size() > 0) {
					for (MshopDockEsbPMSP103000901ListRespEntity mapDepositProductionInfo : lstDepositProductionInfo) {
						Map<String, Object> mpProduct = new HashMap<String, Object>();
//							// 营销产品类型 1-基础存款产品;2-智能存款产品;3-通知存款产品
//							if ("2".equals(mapDepositProductionInfo.getProd_kind())) {
//								continue;
//							}
						
						Map<String, Object> mpCodeValue = 
								mshopDbaMobileCommonMngSelectInterface.getCodeValueInfo("MSHOP", "1008", mapDepositProductionInfo.getInc_due());
						if (MessageConst.RETURN_CODE_0.equals(mpCodeValue.get("errorCode"))) {
							mapDepositProductionInfo.setInc_due((String) mpCodeValue.get("constName"));
						}
						mapDepositProductionInfo.setRate(new BigDecimal(mapDepositProductionInfo.getRate()).stripTrailingZeros().toPlainString());
						// 产品信息
						mpProduct.put("productInfo", JsonUtil.objectToJson(mapDepositProductionInfo));
						// 动态参数
						mpProduct.put("dynamicParam", "prod_code=" + mapDepositProductionInfo.getProd_code());
						lstProduct.add(mpProduct);
					}
				}
			}
			break;
		// 贵金属
		case CommonsConst.JUMP_ID_B003:

			Map<String, Object> mpParam0 = new HashMap<String, Object>();
			// 机构号
			mpParam0.put("branchId", artifOrg);
			// 资源类型 10-文章 11-贵金属
			mpParam0.put("recomResType", "11");
			Map<String, Object> mpResp0 = mshopDbaFlycmsArticleMngSelectInterface.getArticleNmetalInfoList(mpParam0);
            logger.info("获取指定类别产品列表业务--11-贵金属--" + mpResp0.toString());
			if (MessageConst.RETURN_CODE_0.equals(mpResp0.get("errorCode"))) {
				List<Map<String, Object>> lstArticleInfo = (List<Map<String, Object>>) mpResp0.get("articleList");
				if (lstArticleInfo != null && lstArticleInfo.size() > 0) {
					for (Map<String, Object> mpArticleInfo : lstArticleInfo) {
						Map<String, Object> mpProduct = new HashMap<String, Object>();
						// 产品信息
						mpProduct.put("productInfo", JsonUtil.mapToJson(mpArticleInfo));
						// 动态参数
						mpProduct.put("dynamicParam", "articleId=" + mpArticleInfo.get("id"));
						lstProduct.add(mpProduct);
					}
				}
			}
			break;
		// 资讯
		case CommonsConst.JUMP_ID_B004:
			
			Map<String, Object> mpParam1 = new HashMap<String, Object>();
			// 机构号
			mpParam1.put("branchId", artifOrg);
			// 资源类型 10-文章 11-贵金属
			mpParam1.put("recomResType", "10");
			Map<String, Object> mpResp1 = mshopDbaFlycmsArticleMngSelectInterface.getArticleNmetalInfoList(mpParam1);
            logger.info("获取指定类别产品列表业务--10-文章--" + mpResp1.toString());
			if (MessageConst.RETURN_CODE_0.equals(mpResp1.get("errorCode"))) {
				List<Map<String, Object>> lstArticleInfo = (List<Map<String, Object>>) mpResp1.get("articleList");
				if (lstArticleInfo != null && lstArticleInfo.size() > 0) {
					for (Map<String, Object> mpArticleInfo : lstArticleInfo) {
						Map<String, Object> mpProduct = new HashMap<String, Object>();
						if (super.isNotEmpty(mpArticleInfo.get("createTime"))) {
							mpArticleInfo.put("createTime", super.formatDate((Date) mpArticleInfo.get("createTime"), "yyyy年MM月dd日"));
						}
						// 产品信息
						mpProduct.put("productInfo", JsonUtil.mapToJson(mpArticleInfo));
						// 动态参数
						mpProduct.put("dynamicParam", "articleId=" + mpArticleInfo.get("id"));
						lstProduct.add(mpProduct);
					}
				}
			}
			break;
		default:
            logger.info("获取指定类别产品列表业务结束--" + MessageConst.RETURN_MSG_2000000001);
            // 返回状态码
            mpResp.put("errorCode", MessageConst.RETURN_CODE_2);
            // 业务状态码
            mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000000002);
            return mpResp;
		}

        // 用户统计
        mpResp.put("productList", lstProduct);
    	
        // 返回状态码
        mpResp.put("errorCode", MessageConst.RETURN_CODE_0);
        // 业务状态码
        mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000000001);
        logger.info("获取指定类别产品列表业务结束--" + MessageConst.RETURN_MSG_2000000001 + mpResp.toString());
    	return mpResp;
	}
	
//	/**
//	 * @获取客户账户信息
//	 * @author 牟林、包洪利
//	 * @param mpParam
//	 * @return
//	 * @throws Exception
//	 */
//	public Map<String, Object> getCustAcctInfo(Map<String, Object> mpParam) throws Exception {
//        logger.info("获取客户账户信息业务开始--" + mpParam.toString());
//		Map<String, Object> mpResp = new HashMap<String, Object>();
//        // mchntNo：商户号
//	    boolean bl = mshopDockInsideDirectcOpenQueryInterface.invsrFuncPayPassCheck((String)mpParam.get("mchntNo"), (String)mpParam.get("custTokenId"), (String)mpParam.get("secCheckIdent"));
//	    if (!bl) {
//	    	logger.info("开放平台--获取客户定期存款列表信息--业务结束--安全校验失败");
//	    	// 返回状态码
//	        mpResp.put("errorCode", MessageConst.RETURN_CODE_1);
//	        // 业务状态码
//	        mpResp.put("errorMsg", "安全校验失败");
//			return mpResp;
//	    }
//        String mchntNo = (String)mpParam.get("mchntNo");
//        // custTokenId：客户唯一标识
//        String custTokenId = (String)mpParam.get("custTokenId");
//        // cardNoTokenId：签约卡号唯一标识
//        String cardNoTokenId = (String)mpParam.get("cardNoTokenId");
//        //step1 根据mchntNo：商户号；custTokenId：客户唯一标识；cardNoTokenId：签约卡号唯一标识 获取redis中的完整卡号
//        String acctNo = (String) cacheInterface.hget(RedisKeyConst.DOCK_INSIDE_DIRECTC_OPEN_CUST_SIGN_INFO_KEY, 
//        		RedisKeyConst.DOCK_INSIDE_DIRECTC_OPEN_CUST_SIGN_INFO_CARD_FIELD + mchntNo + ":" + custTokenId + ":" + cardNoTokenId);
//        if (super.isEmpty(acctNo)) {
//        	logger.info("获取客户账户信息业务--" + MessageConst.RETURN_MSG_2000000003);
//        	// 返回状态码
//            mpResp.put("errorCode", MessageConst.RETURN_CODE_1);
//            // 业务状态码
//            mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000000003);
//    		return mpResp;
//        }
//    	
//    	MshopDockEsbCBSC023000507ReqEntity mshopDockEsbCBSC023000507ReqEntity = new MshopDockEsbCBSC023000507ReqEntity();
//    	// 操作类别 A-查询验证; B-支取校验; C-账户确认; D-账户查询;
//    	mshopDockEsbCBSC023000507ReqEntity.setCaozleib("A");
//    	// 客户账号
//    	mshopDockEsbCBSC023000507ReqEntity.setKehuzhao(acctNo);
//    	// 起始笔数
//    	mshopDockEsbCBSC023000507ReqEntity.setQishibis("0");
//    	// 查询笔数
//    	mshopDockEsbCBSC023000507ReqEntity.setChxunbis("10");
//    	MshopDockEsbCBSC023000507RespEntity mshopDockEsbCBSC023000507RespEntity = mshopDockEsbCBSC0230005Interface.call07To1691(mshopDockEsbCBSC023000507ReqEntity); 
//		if (MessageConst.RETURN_CODE_S.equals(mshopDockEsbCBSC023000507RespEntity.getRspSt())) {
//			List<MshopDockEsbCBSC023000507LstminxiRespEntity> lstMshopDockEsbCBSC023000507LstminxiRespEntity = mshopDockEsbCBSC023000507RespEntity.getLstMshopDockEsbCBSC023000507LstminxiRespEntity();
//			if (lstMshopDockEsbCBSC023000507LstminxiRespEntity != null && lstMshopDockEsbCBSC023000507LstminxiRespEntity.size() == 1) {
//				MshopDockEsbCBSC023000507LstminxiRespEntity mshopDockEsbCBSC023000507LstminxiRespEntity = lstMshopDockEsbCBSC023000507LstminxiRespEntity.get(0);
//		        // 存期
//		        mpResp.put("depositPeriod", mshopDockEsbCBSC023000507LstminxiRespEntity.getCunqiiii());
//		        // 利率
//		        mpResp.put("interesRate", mshopDockEsbCBSC023000507LstminxiRespEntity.getLilvlilv());
//			}
//			// 账号
//	        mpResp.put("acctNo", acctNo);
//	        // 账户余额
//	        mpResp.put("acctBalance", super.getAmt(mshopDockEsbCBSC023000507RespEntity.getZhanghye()));
//	        // 开户行号
//	        mpResp.put("openAcctLineNo", mshopDockEsbCBSC023000507RespEntity.getKaihjigo());
//	        // 开户行名称
//	        mpResp.put("openAcctLineName", mshopDockEsbCBSC023000507RespEntity.getJigouzwm());
//	        // 开户日期
//	        if (super.isNotEmpty(mshopDockEsbCBSC023000507RespEntity.getKaihriqi())) {
//		        mpResp.put("openAcctDate", super.formatDate(mshopDockEsbCBSC023000507RespEntity.getKaihriqi(), "yyyyMMdd", "yyyy年MM月dd日"));
//	        }
//	        // 账户状态 A-正常; C-销户; B-不动户; D-久悬户; I-转营业外收入; F-金额冻结; E-封闭冻结; H-待启用; G-未启用; Y-预销户; J-待激活;
//	        if (super.isNotEmpty(mshopDockEsbCBSC023000507RespEntity.getZhhuztai())) {
//				Map<String, Object> mpCodeValue = 
//						mshopDbaMobileCommonMngSelectInterface.getCodeValueInfo("MSHOP", "1009", mshopDockEsbCBSC023000507RespEntity.getZhhuztai());
//				if (MessageConst.RETURN_CODE_0.equals(mpCodeValue.get("errorCode"))) {
//			        mpResp.put("acctStatus", mpCodeValue.get("constName"));
//				}
//	        }
//	        // 账户类型 0-存款; 1-贷款; 2-结算工具; 3-投资; 4-待销账; 5-库存; 6-产品组合; 9-表内外核算产品;
//	        if (super.isNotEmpty(mshopDockEsbCBSC023000507RespEntity.getZhhuleib())) {
//				Map<String, Object> mpCodeValue = 
//						mshopDbaMobileCommonMngSelectInterface.getCodeValueInfo("MSHOP", "1010", mshopDockEsbCBSC023000507RespEntity.getZhhuleib());
//				if (MessageConst.RETURN_CODE_0.equals(mpCodeValue.get("errorCode"))) {
//			        mpResp.put("acctType", mpCodeValue.get("constName"));
//				}
//	        }
//		}
//		
//		logger.info("获取客户账户信息业务结束--" + MessageConst.RETURN_MSG_2000000001);
//        // 返回状态码
//        mpResp.put("errorCode", MessageConst.RETURN_CODE_0);
//        // 业务状态码
//        mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000000001);
//		return mpResp;
//	}
	
	/**
	 * @获取客户账户信息
	 * @author 牟林、包洪利
	 * @param mpParam
	 * @return
	 * @throws Exception
	 */
	public Map<String, Object> getCustAcctInfo(Map<String, Object> mpParam) throws Exception {
        logger.info("获取客户账户信息业务开始--" + mpParam.toString());
		Map<String, Object> mpResp = new HashMap<String, Object>();
        // mchntNo：商户号
	    boolean bl = mshopDockInsideDirectcOpenQueryInterface.invsrFuncPayPassCheck((String)mpParam.get("mchntNo"), (String)mpParam.get("custTokenId"), (String)mpParam.get("secCheckIdent"));
	    if (!bl) {
	    	logger.info("开放平台--获取客户定期存款列表信息--业务结束--安全校验失败");
	    	// 返回状态码
	        mpResp.put("errorCode", MessageConst.RETURN_CODE_1);
	        // 业务状态码
	        mpResp.put("errorMsg", "安全校验失败");
			return mpResp;
	    }
        String mchntNo = (String)mpParam.get("mchntNo");
        // custTokenId：客户唯一标识
        String custTokenId = (String)mpParam.get("custTokenId");
        // cardNoTokenId：签约卡号唯一标识
        String cardNoTokenId = (String)mpParam.get("cardNoTokenId");
        //step1 根据mchntNo：商户号；custTokenId：客户唯一标识；cardNoTokenId：签约卡号唯一标识 获取redis中的完整卡号
        String acctNo = (String) cacheInterface.hget(RedisKeyConst.DOCK_INSIDE_DIRECTC_OPEN_CUST_SIGN_INFO_KEY, 
        		RedisKeyConst.DOCK_INSIDE_DIRECTC_OPEN_CUST_SIGN_INFO_CARD_FIELD + mchntNo + ":" + custTokenId + ":" + cardNoTokenId);
        if (super.isEmpty(acctNo)) {
        	logger.info("获取客户账户信息业务--" + MessageConst.RETURN_MSG_2000000003);
        	// 返回状态码
            mpResp.put("errorCode", MessageConst.RETURN_CODE_1);
            // 业务状态码
            mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000000003);
    		return mpResp;
        }
        
        Map<String, Object> mpCardInfo = mshopDockInsideDirectcOpenQueryInterface.getCardBalance(mpParam);
        if (MessageConst.RETURN_CODE_0.equals(mpCardInfo.get("errorCode"))) {

	        // 账户余额
	        mpResp.put("acctBalance", (String) mpCardInfo.get("cardBalance"));
	    	// 开户行号
	    	mpResp.put("openAcctLineNo", (String) mpCardInfo.get("openAcctLineNo"));
	    	// 开户行名称
	    	mpResp.put("openAcctLineName", (String) mpCardInfo.get("openAcctLineName"));
			// 账号
	        mpResp.put("acctNo", acctNo);
	        // 开户日期
	        if (super.isNotEmpty(mpCardInfo.get("openAcctDate"))) {
		        mpResp.put("openAcctDate", super.formatDate((String) mpCardInfo.get("openAcctDate"), "yyyyMMdd", "yyyy年MM月dd日"));
	        }
	        // 账户状态 A-正常; C-销户; B-不动户; D-久悬户; I-转营业外收入; F-金额冻结; E-封闭冻结; H-待启用; G-未启用; Y-预销户; J-待激活;
	        if (super.isNotEmpty(mpCardInfo.get("acctStatus"))) {
				Map<String, Object> mpCodeValue = 
						mshopDbaMobileCommonMngSelectInterface.getCodeValueInfo("MSHOP", "1009", (String) mpCardInfo.get("acctStatus"));
				if (MessageConst.RETURN_CODE_0.equals(mpCodeValue.get("errorCode"))) {
			        mpResp.put("acctStatus", mpCodeValue.get("constName"));
				}
	        }
	        // 账户类型 0-存款; 1-贷款; 2-结算工具; 3-投资; 4-待销账; 5-库存; 6-产品组合; 9-表内外核算产品;
	        if (super.isNotEmpty(mpCardInfo.get("acctType"))) {
				Map<String, Object> mpCodeValue = 
						mshopDbaMobileCommonMngSelectInterface.getCodeValueInfo("MSHOP", "1010", (String) mpCardInfo.get("acctType"));
				if (MessageConst.RETURN_CODE_0.equals(mpCodeValue.get("errorCode"))) {
			        mpResp.put("acctType", mpCodeValue.get("constName"));
				}
	        }
		}
		
		logger.info("获取客户账户信息业务结束--" + MessageConst.RETURN_MSG_2000000001);
        // 返回状态码
        mpResp.put("errorCode", MessageConst.RETURN_CODE_0);
        // 业务状态码
        mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000000001);
		return mpResp;
	}
	
	/**
	 * @获取数字转型统计信息
	 * @param mpParam
	 * @return
	 * @throws Exception
	 */
	public Map<String, Object> getNumTransfTotalInfo(Map<String, Object> mpParam) throws Exception {
        logger.info("获取数字转型统计信息开始--" + mpParam.toString());
		Map<String, Object> mpResp = new HashMap<String, Object>();

    	// 微信小程序ID
    	String wechatAppId = (String) mpParam.get("wechatAppId");
    	// 法人机构
    	String artifOrg = (String) mpParam.get("artifOrg");
    	// 客户经理微信小程序ID
    	String manageWechatAppId = (String) mpParam.get("manageWechatAppId");
    	// 统计标识 0-机构 1-人员 2-产品
    	String totalIdent = (String) mpParam.get("totalIdent");
    	// 开始日期
    	String startDate = (String) mpParam.get("startDate");
    	
    	String totalDate = super.getDate();
    	
    	try {

        	// 法人机构分组
        	String artifOrg0 = null;
        	// 网点机构
        	String outletsOrg = null;
        	// 客户经理ID
        	String custMngId = null;
        	// 类型名称
        	String typeName = null;
        	// 统计名称
        	String totalName = null;
    		
			if (CommonsConst.TOTAL_IDENT_0.equals(totalIdent)) {
				totalName = CommonsConst.TOTAL_IDENT_NAME_0;
				// 法人机构
				if (super.isEmpty(artifOrg)) {
					artifOrg0 = "artifOrg0";
				} else {
					outletsOrg = "outletsOrg";
				}
			} else if (CommonsConst.TOTAL_IDENT_1.equals(totalIdent)) {
				custMngId = "custMngId";
				totalName = CommonsConst.TOTAL_IDENT_NAME_1;
			} else {
				typeName = "typeName";
				totalName = CommonsConst.TOTAL_IDENT_NAME_2;
			}

			// 营销任务线索统计
            mpResp.put("marketTaskClueTotal", super.getNumTransfTotalInfoByProduct(
            		"营销任务线索统计", CommonsConst.TOTAL_CLASSIFY_1001, startDate, totalDate, 
            		wechatAppId, artifOrg, artifOrg0, outletsOrg, custMngId, typeName, totalIdent, totalName));
	
			// 存款产品统计
            mpResp.put("depositProductTotal", super.getNumTransfTotalInfoByProduct(
            		"存款产品统计", CommonsConst.TOTAL_CLASSIFY_1002, startDate, totalDate, 
            		wechatAppId, artifOrg, artifOrg0, outletsOrg, custMngId, typeName, totalIdent, totalName));
	        
			// 贷款产品统计
            mpResp.put("loanProductTotal", super.getNumTransfTotalInfoByProduct(
            		"贷款产品统计", CommonsConst.TOTAL_CLASSIFY_1003, startDate, totalDate, 
            		wechatAppId, artifOrg, artifOrg0, outletsOrg, custMngId, typeName, totalIdent, totalName));

			// 贵金属产品统计
            mpResp.put("nmetalProductTotal", super.getNumTransfTotalInfoByProduct(
            		"贵金属产品统计", CommonsConst.TOTAL_CLASSIFY_1004, startDate, totalDate, 
            		wechatAppId, artifOrg, artifOrg0, outletsOrg, custMngId, typeName, totalIdent, totalName));
            
			// 保险产品统计
            mpResp.put("insureProductTotal", super.getNumTransfTotalInfoByProduct(
            		"保险产品统计", CommonsConst.TOTAL_CLASSIFY_1005, startDate, totalDate, 
            		wechatAppId, artifOrg, artifOrg0, outletsOrg, custMngId, typeName, totalIdent, totalName));
        
    	} catch (Exception e) {
        	logger.error("获取数字转型统计信息业务异常--" + e.getMessage(), e);
            // 返回状态码
        	mpResp.put("errorCode", MessageConst.RETURN_CODE_1);
            // 业务状态码
            mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000000005);
            return mpResp;
    	}
    	logger.info("获取数字转型统计信息业务结束--数据总览" + mpResp.toString());
        logger.info("获取数字转型统计信息业务结束--" + MessageConst.RETURN_MSG_2000000004);
        // 返回状态码
        mpResp.put("errorCode", MessageConst.RETURN_CODE_0);
        // 业务状态码
        mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000000004);
    	return mpResp;
	}

    /**
     * @根据统计日期获取存款产品统计数据
     * @param totalDate 统计日期
     * @param wechatAppId 微信APPID
     * @return
     */
	public boolean getDepositProductTotalData(String totalDate, String wechatAppId) throws Exception {
        logger.info("根据统计日期获取存款产品统计数据业务开始--totalDate:" + totalDate + "--wechatAppId:" + wechatAppId);
        boolean bl = true;
        int insertCount = 0;
        
		int count = mshopDbaMobileBuryptDataSelectInterface.getNumTransfDataTotalItemCount(totalDate, CommonsConst.TOTAL_CLASSIFY_1002);
		if (count > 0) {
	        logger.info("根据统计日期获取存款产品统计数据业务结束--" + totalDate);
			return true;
		}
		
		MshopDockEsbPMSXXXXXXXX01ReqEntity mshopDockEsbPMSXXXXXXXX01ReqEntity = new MshopDockEsbPMSXXXXXXXX01ReqEntity();
		// 统计日期
		mshopDockEsbPMSXXXXXXXX01ReqEntity.setCount_date(totalDate);
		// 交易机构不校验机构
		mshopDockEsbPMSXXXXXXXX01ReqEntity.setHead_sub_branch_code("1019");
		MshopDockEsbPMSXXXXXXXX01RespEntity mshopDockEsbPMSXXXXXXXX01RespEntity = mshopDockEsbPMSXXXXXXXXInterface.call01ToB20021(mshopDockEsbPMSXXXXXXXX01ReqEntity);
		
		if (mshopDockEsbPMSXXXXXXXX01RespEntity != null) {
			if (MessageConst.ESB_RSP_ST_S.equals(mshopDockEsbPMSXXXXXXXX01RespEntity.getRspSt())) {
				List<MshopDockEsbPMSXXXXXXXX01ListRespEntity> lstMshopDockEsbPMSXXXXXXXX01ListRespEntity = mshopDockEsbPMSXXXXXXXX01RespEntity.getLstMshopDockEsbPMSXXXXXXXX01ListRespEntity();
				if (lstMshopDockEsbPMSXXXXXXXX01ListRespEntity != null && lstMshopDockEsbPMSXXXXXXXX01ListRespEntity.size() > 0) {
					//batchInsert list列表
					List<TblNumTransfDataTotal> lstTblNumTransfDataTotal = new ArrayList<TblNumTransfDataTotal>();
					// 循环
			        for(MshopDockEsbPMSXXXXXXXX01ListRespEntity mshopDockEsbPMSXXXXXXXX01ListRespEntity : lstMshopDockEsbPMSXXXXXXXX01ListRespEntity) {
			        	TblNumTransfDataTotal tblNumTransfDataTotal = new TblNumTransfDataTotal();
			        	// 统计ID
			        	tblNumTransfDataTotal.setTotalId(super.getKey0_Z(DbTblKeyConst.DB_TBL_KEY_TOTAL_ID, 32));
			        	// 微信APPID
			        	tblNumTransfDataTotal.setWechatAppId(wechatAppId);
			        	// 统计日期
			        	tblNumTransfDataTotal.setTotalDate(totalDate);
			        	// 统计分类
			        	tblNumTransfDataTotal.setTotalClassify(CommonsConst.TOTAL_CLASSIFY_1002);
			        	// 类型ID
			        	tblNumTransfDataTotal.setTypeId(mshopDockEsbPMSXXXXXXXX01ListRespEntity.getProd_code());
			        	// 类型名称
			        	tblNumTransfDataTotal.setTypeName(mshopDockEsbPMSXXXXXXXX01ListRespEntity.getProd_name());
			        	// 客户经理ID 
			        	tblNumTransfDataTotal.setCustMngId(mshopDockEsbPMSXXXXXXXX01ListRespEntity.getCust_manager());
			        	// 法人机构 
			        	tblNumTransfDataTotal.setArtifOrg(mshopDockEsbPMSXXXXXXXX01ListRespEntity.getProd_belong_org());
			        	// 交易笔数
			        	tblNumTransfDataTotal.setDayTotalCount1(mshopDockEsbPMSXXXXXXXX01ListRespEntity.getTotal_count());
			        	// 交易金额
			        	tblNumTransfDataTotal.setDayTotalCount2(mshopDockEsbPMSXXXXXXXX01ListRespEntity.getBalance());
			        	// 放入lst中
			        	lstTblNumTransfDataTotal.add(tblNumTransfDataTotal);
			        }
			        // 插入数据
			        insertCount = mshopDbaMobileBuryptDataTransInterface.insertBatchTblNumTransfDataTotalMapper(lstTblNumTransfDataTotal);
				} else {
			        logger.info("根据统计日期获取存款产品统计数据业务结束--产品营销平台数据统计为0");
				}
				bl = true;
			} else {
		        logger.info("根据统计日期获取存款产品统计数据业务结束--产品营销平台应答状态为F");
				bl = false;
			}
		} else {
	        logger.info("根据统计日期获取存款产品统计数据业务结束--产品营销平台访问异常");
			bl = false;
		}
        logger.info("根据统计日期获取存款产品统计数据业务结束--插入数据条数--insertCount：" + insertCount);
        return bl;
    }
}
