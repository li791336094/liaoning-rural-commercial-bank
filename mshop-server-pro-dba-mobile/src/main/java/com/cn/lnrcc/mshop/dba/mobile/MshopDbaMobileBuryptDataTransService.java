package com.cn.lnrcc.mshop.dba.mobile;

import java.io.File;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.apache.dubbo.config.annotation.Reference;
import org.apache.dubbo.config.annotation.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import com.cn.lnrcc.mshop.bean.mobile.TblNumTransfDataTotal;
import com.cn.lnrcc.mshop.bean.mobile.TblUserPeroftmData;
import com.cn.lnrcc.mshop.bean.mobile.TblUserPeroftmDataTotal;
import com.cn.lnrcc.mshop.bean.mobile.TblUserServiceAmount;
import com.cn.lnrcc.mshop.bean.mobile.TblUserServiceAmountTotal;
import com.cn.lnrcc.mshop.bean.mobile.TblUserVisitAmount;
import com.cn.lnrcc.mshop.bean.mobile.TblUserVisitAmountTotal;
import com.cn.lnrcc.mshop.common.CommonsConst;
import com.cn.lnrcc.mshop.common.DbTblKeyConst;
import com.cn.lnrcc.mshop.common.MessageConst;
import com.cn.lnrcc.mshop.config.DbaMobileConfig;
import com.cn.lnrcc.mshop.dba.mobile.base.MshopDbaMobileBuryptDataTransBaseService;
import com.cn.lnrcc.mshop.plug.redis.CacheInterface;
import com.cn.lnrcc.utils.file.FileUtil;
import com.cn.lnrcc.utils.json.JsonUtil;
import com.cn.lnrcc.utils.zip.ZipUtil;

/**
 * @金信微金融数据层手机端埋点数据事务业务层
 * @author 包洪利
 */
@Service(interfaceClass = MshopDbaMobileBuryptDataTransInterface.class, timeout = 120000)
@org.springframework.stereotype.Service
@Component
@Transactional
public class MshopDbaMobileBuryptDataTransService extends MshopDbaMobileBuryptDataTransBaseService implements MshopDbaMobileBuryptDataTransInterface {

    private final static Logger logger = LoggerFactory.getLogger(MshopDbaMobileBuryptDataTransService.class);

    /** 数据层--mshop数据层手机端服务群配置 */
    @Autowired
    private DbaMobileConfig dbaMobileConfig;

    /** Redis缓存服务 */
    @Reference(timeout = 120000)
    private CacheInterface cacheInterface;

    /** 金信微金融数据层手机端机构管理接口 */
    @Reference(timeout = 120000)
    private MshopDbaMobileOrgMngSelectInterface mshopDbaMobileOrgMngSelectInterface;

    /** 金信微金融数据层手机端网点管理接口 */
    @Reference(timeout = 120000)
    private MshopDbaMobileOutletsMngSelectInterface mshopDbaMobileOutletsMngSelectInterface;

    /** 金信微金融数据层手机端通用管理接口 */
    @Reference(timeout = 120000)
    private MshopDbaMobileCommonMngSelectInterface mshopDbaMobileCommonMngSelectInterface;

    /** 金信微金融数据层手机端营销管理接口 */
    @Reference(timeout = 120000)
    private MshopDbaMobileMarketMngSelectInterface mshopDbaMobileMarketMngSelectInterface;

    /**
     * @数据层-微信客户埋点数据上送
     * jiang66 2022-08-10 初版
	 * @param mpParam 客户埋点数据请求参数
	 * @return boolean 数据更新结果
	 * @throws Exception
	 */
	public boolean insertBuryptData(Map<String, Object> mpParam) throws Exception {
        logger.info("微信客户埋点数据上送业务开始--mpParam:" + mpParam.toString());

        // 数据插入更新结果
        boolean insertResult = false;
        // 数据插入更新条数
        int insertCount = 0;

        // outletsOrg-网点机构
        String outletsOrg = (String) mpParam.get("outletsOrg");
        // artifOrg-法人机构
        String artifOrg = (String) mpParam.get("artifOrg");
        // custMngId-客户经理ID
        String custMngId = (String) mpParam.get("custMngId");

        Map<String, Object> mpCustMngOrgInfo = super.getCustMngOrgInfo(mshopDbaMobileOrgMngSelectInterface, mshopDbaMobileOutletsMngSelectInterface, custMngId, outletsOrg, artifOrg);
		if (MessageConst.RETURN_CODE_0.equals(mpCustMngOrgInfo.get("errorCode"))) {
	        outletsOrg = (String) mpCustMngOrgInfo.get("outletsOrg");
	        artifOrg = (String) mpCustMngOrgInfo.get("artifOrg");
	        custMngId = (String) mpCustMngOrgInfo.get("custMngNo");
		}

        // step1. 判断 buryptType-埋点类型 1-访问量 2-业务量 3-时效统计 根据类型不同 保存到不同表中
        String buryptType = (String)mpParam.get("buryptType");
        if ("1".equals(buryptType)) {
        	// 1-访问量
            TblUserVisitAmount tblUserVisitAmount = new TblUserVisitAmount();
            // 访问ID--visitId
            tblUserVisitAmount.setVisitId((String)mpParam.get("queueNewsId"));
            // 访问日期--visitDate yyyyMMdd
            tblUserVisitAmount.setVisitDate(super.getDate());
            // serviceType-业务类型
            tblUserVisitAmount.setServiceType((String)mpParam.get("serviceType"));
            // wechatAppId-微信APPID
            tblUserVisitAmount.setWechatAppId((String)mpParam.get("wechatAppId"));
            // custTokenId-客户唯一标识
            String custTokenId = (String)mpParam.get("custTokenId");
            // visitorRandomId-游客随机ID
            String visitorRandomId = (String)mpParam.get("visitorRandomId");
            // 如果上送的 客户唯一标识和游客随机ID 都为空，则抛出异常，返回false
            if(super.isEmpty(custTokenId) && super.isEmpty(visitorRandomId)) {
            	logger.warn("微信客户埋点数据上送业务--访问量--custTokenId为空，visitorRandomId为空。");
            	return insertResult;
            }
            // 如果wechatOpenId为空，说明是游客，去randomId赋值到custTokenId中
            tblUserVisitAmount.setWechatOpenId(super.isEmpty(custTokenId) ? visitorRandomId : custTokenId);
            // visitorRandomId-游客随机ID
            tblUserVisitAmount.setVisitorRandomId(visitorRandomId);
            // nicknm-昵称
            tblUserVisitAmount.setWechatNicknm(super.isEmpty(custTokenId) ? "游客" : (String)mpParam.get("nicknm"));
            // placePosition-所在位置
            tblUserVisitAmount.setWechatPlacePosition((String)mpParam.get("placePosition"));
            // headscp-头像
            tblUserVisitAmount.setWechatHeadscp((String)mpParam.get("headscp"));
            //signIdent-签约标识 0-已签约 1-未签约，前端上送的签约标识不为空，则认为已签约
            String signIdent = super.isEmpty((String)mpParam.get("signIdent")) ? "1" : "0";
            tblUserVisitAmount.setSignIdent(signIdent);
            // outletsOrg-网点机构
            tblUserVisitAmount.setOutletsOrg(outletsOrg);
            // artifOrg-法人机构
            tblUserVisitAmount.setArtifOrg(artifOrg);
            // custMngId-客户经理ID
            tblUserVisitAmount.setCustMngId(custMngId);
            // clientIp-客户端IP
            tblUserVisitAmount.setClientIp((String)mpParam.get("clientIp"));
            // longitude-经度
            tblUserVisitAmount.setLongitude((String)mpParam.get("longitude"));
            // latitude-纬度
            tblUserVisitAmount.setLatitude((String)mpParam.get("latitude"));
            // 来源渠道
            tblUserVisitAmount.setOriginChannel((String)mpParam.get("ori"));
            // 创建时间
            tblUserVisitAmount.setCreateTime(super.getDatetime());
            // 创建用户
            tblUserVisitAmount.setCreateUser(super.isEmpty(custTokenId) ? visitorRandomId : custTokenId);

            insertCount = super.tblUserVisitAmountMapper.insertSelective(tblUserVisitAmount);

            if(insertCount > 0) {
            	insertResult = true;
            }
            logger.info("微信客户埋点数据上送业务--访问量--插入结果--insertCount：" + insertCount + "--insertResult：" + insertResult);
    		return insertResult;
        } else if ("2".equals(buryptType)) {
        	//2-业务量
            TblUserServiceAmount tblUserServiceAmount = new TblUserServiceAmount();
            // 访问ID--visitId
            tblUserServiceAmount.setVisitId((String)mpParam.get("queueNewsId"));
            // 访问日期--visitDate
            tblUserServiceAmount.setVisitDate(super.getDate());
            // serviceType-业务类型
            tblUserServiceAmount.setServiceType((String)mpParam.get("serviceType"));
            // wechatAppId-微信APPID
            tblUserServiceAmount.setWechatAppId((String)mpParam.get("wechatAppId"));
            // custTokenId-客户唯一标识
            String custTokenId = (String)mpParam.get("custTokenId");
            // visitorRandomId-游客随机ID
            String visitorRandomId = (String)mpParam.get("visitorRandomId");
            // 如果上送的 客户唯一标识和游客随机ID 都为空，则抛出异常，返回false
            if(super.isEmpty(custTokenId) && super.isEmpty(visitorRandomId)) {
            	logger.warn("微信客户埋点数据上送业务--业务量--custTokenId为空，visitorRandomId为空。");
            	return insertResult;
            }
            // 客户唯一标识
            tblUserServiceAmount.setWechatOpenId(super.isEmpty(custTokenId) ? visitorRandomId : custTokenId);
            // 游客随机ID
            tblUserServiceAmount.setVisitorRandomId(visitorRandomId);
            // nicknm-昵称
            tblUserServiceAmount.setWechatNicknm((String)mpParam.get("nicknm"));
            // placePosition-所在位置
            tblUserServiceAmount.setWechatPlacePosition((String)mpParam.get("placePosition"));
            // headscp-头像
            tblUserServiceAmount.setWechatHeadscp((String)mpParam.get("headscp"));
            //signIdent-签约标识 0-已签约 1-未签约，前端上送的签约标识不为空，则认为已签约
            String signIdent = super.isEmpty((String)mpParam.get("signIdent")) ? "1" : "0";
            tblUserServiceAmount.setSignIdent(signIdent);
            // outletsOrg-网点机构
            tblUserServiceAmount.setOutletsOrg(outletsOrg);
            // artifOrg-法人机构
            tblUserServiceAmount.setArtifOrg(artifOrg);
            // custMngId-客户经理ID
            tblUserServiceAmount.setCustMngId(custMngId);
            // longitude-经度
            tblUserServiceAmount.setLongitude((String)mpParam.get("longitude"));
            // latitude-纬度
            tblUserServiceAmount.setLatitude((String)mpParam.get("latitude"));
            // productId-产品ID
            tblUserServiceAmount.setProductId((String)mpParam.get("productId"));
            // productType-产品类型
            tblUserServiceAmount.setProductType((String)mpParam.get("productType"));
            // productName-产品名称
            tblUserServiceAmount.setProductName((String)mpParam.get("productName"));
            // productGroup-产品组
            tblUserServiceAmount.setProductGroup((String)mpParam.get("productGroup"));
            // 来源渠道
            tblUserServiceAmount.setOriginChannel((String)mpParam.get("ori"));
            // 创建时间 -createTime
            tblUserServiceAmount.setCreateTime(super.getDatetime());
            // 创建用户-createUser
            tblUserServiceAmount.setCreateUser(custTokenId);
            // 人力资源编号-reserve1
            tblUserServiceAmount.setReserve1((String)mpParam.get("reserve1"));
            insertCount = super.tblUserServiceAmountMapper.insertSelective(tblUserServiceAmount);

            if(insertCount > 0) {
            	insertResult = true;
            }
            logger.info("微信客户埋点数据上送业务--业务量--插入结果--insertCount：" + insertCount + "--insertResult：" + insertResult);
    		return insertResult;
        } else if ("3".equals(buryptType)) {
        	//3-时效统计
            TblUserPeroftmData tblUserPeroftmData = new TblUserPeroftmData();
            // 访问ID--visitId
            tblUserPeroftmData.setVisitId((String)mpParam.get("queueNewsId"));
            // 访问日期--visitDate
            tblUserPeroftmData.setVisitDate(super.getDate());
            // serviceType-业务类型
            tblUserPeroftmData.setServiceType((String)mpParam.get("serviceType"));
            // wechatAppId-微信APPID
            tblUserPeroftmData.setWechatAppId((String)mpParam.get("wechatAppId"));
            // custTokenId-客户唯一标识
            String custTokenId = (String)mpParam.get("custTokenId");
            // visitorRandomId-游客随机ID
            String visitorRandomId = (String)mpParam.get("visitorRandomId");
            // 如果上送的 客户唯一标识和游客随机ID 都为空，则抛出异常，返回false
            if(super.isEmpty(custTokenId) && super.isEmpty(visitorRandomId)) {
            	logger.warn("微信客户埋点数据上送业务--时效统计--custTokenId为空，visitorRandomId为空。");
            	return insertResult;
            }
            // 客户唯一标识
            tblUserPeroftmData.setWechatOpenId(super.isEmpty(custTokenId) ? visitorRandomId : custTokenId);
            // 游客随机ID
            tblUserPeroftmData.setVisitorRandomId(visitorRandomId);
            // nicknm-昵称
            tblUserPeroftmData.setWechatNicknm(super.isEmpty(custTokenId) ? "游客" : (String)mpParam.get("nicknm"));
            // placePosition-所在位置
            tblUserPeroftmData.setWechatPlacePosition((String)mpParam.get("placePosition"));
            // headscp-头像
            tblUserPeroftmData.setWechatHeadscp((String)mpParam.get("headscp"));
            //signIdent-签约标识 0-已签约 1-未签约，前端上送的签约标识不为空，则认为已签约
            String signIdent = super.isEmpty((String)mpParam.get("signIdent")) ? "1" : "0";
            tblUserPeroftmData.setSignIdent(signIdent);
            // outletsOrg-网点机构
            tblUserPeroftmData.setOutletsOrg(outletsOrg);
            // artifOrg-法人机构
            tblUserPeroftmData.setArtifOrg(artifOrg);
            // custMngId-客户经理ID
            tblUserPeroftmData.setCustMngId(custMngId);
            // startTime-开始时间
            String startTime = (String)mpParam.get("startTime");
            tblUserPeroftmData.setStartTime(startTime);
            // endTime-结束时间
            String endTime = (String)mpParam.get("endTime");
        	if (super.isEmpty(endTime)) {
        		endTime = String.valueOf(System.currentTimeMillis());
        	}
            tblUserPeroftmData.setEndTime(endTime);
            // 时长-timeLen
            if (super.isNotEmpty(startTime)) {
            	long timeLen = (Long.valueOf(tblUserPeroftmData.getEndTime()) - Long.valueOf(startTime)) / 1000;
            	logger.debug("微信客户埋点数据上送业务--时效统计--custTokenId为空，visitorRandomId为空。" + timeLen);
            	if (timeLen <= 0) {
                    tblUserPeroftmData.setTimeLen("1");
            	} else {
                    tblUserPeroftmData.setTimeLen(String.valueOf(timeLen));
            	}
            } else {

                tblUserPeroftmData.setTimeLen("1");
            }
            // longitude-经度
            tblUserPeroftmData.setLongitude((String)mpParam.get("longitude"));
            // latitude-纬度
            tblUserPeroftmData.setLatitude((String)mpParam.get("latitude"));
            // productId-产品ID
            tblUserPeroftmData.setProductId((String)mpParam.get("productId"));
            // productType-产品类型
            tblUserPeroftmData.setProductType((String)mpParam.get("productType"));
            // productName-产品名称
            tblUserPeroftmData.setProductName((String)mpParam.get("productName"));
            // productGroup-产品组
            tblUserPeroftmData.setProductGroup((String)mpParam.get("productGroup"));
            // 来源渠道
            tblUserPeroftmData.setOriginChannel((String)mpParam.get("ori"));
            // 创建时间 -createTime
            tblUserPeroftmData.setCreateTime(super.getDatetime());
            // 创建用户-createUser
            tblUserPeroftmData.setCreateUser(super.isEmpty(custTokenId) ? visitorRandomId : custTokenId);

            insertCount = super.tblUserPeroftmDataMapper.insertSelective(tblUserPeroftmData);

            if(insertCount > 0) {
            	insertResult = true;
            }
            logger.info("微信客户埋点数据上送业务--时效统计--插入结果--insertCount：" + insertCount + "--insertResult：" + insertResult);
    		return insertResult;
        } else {
            // 上送埋点类型不在 1-访问量 2-业务量 3-时效统计 中时，打印错误日志，返回false
            logger.warn("微信客户埋点数据上送业务--埋点类型不存在--当前埋点类型--buryptType：" + buryptType);
    		return insertResult;
        }
	}

	/**
     * @数据层-微信用户访问量统计表 数据统计
     * jiang66 2022-08-18 初版
	 * @return boolean 数据更新结果
	 * @throws Exception
	 */
	public boolean insertWechatUserVisitTotalData(String totalDate) throws Exception {
        logger.info("微信用户访问量统计表数据统计业务开始--");
        //step1 根据当前统计日期查询当前日期统计表中是否已有数据，如果有，跳过程序
        Map<String, String> totalQueryMap = new HashMap<String, String>();
        totalQueryMap.put("totalDate", totalDate);
        int totalQryNum = this.tblUserVisitAmountTotalMapper.selectCountByTotalDate(totalQueryMap);
        if(totalQryNum > 0) {
        	logger.warn("微信用户访问量统计表数据统计业务--当前统计日期：" + totalDate + "，统计表中已存在数据--存在条目数：" + totalQryNum + "，当前日期跑批跳过");
        	return true;
        }
        // 数据插入更新结果
        boolean insertResult = false;
        // 数据插入更新条数
        int insertCount = 0;
        // step2 获取统计日期为totalDate，访问日期VISIT_DATE
        Map<String, Object> queryMap = new HashMap<String, Object>();
        queryMap.put("totalDate", totalDate);
        queryMap.put("wechatAppId", "wechatAppId");
        queryMap.put("serviceType", "serviceType");
        queryMap.put("artifOrg", "artifOrg");
        queryMap.put("outletsOrg", "outletsOrg");
        queryMap.put("custMngId", "custMngId");
        queryMap.put("originChannel", "originChannel");
        // step3 select语句 group分组查询当前数据，WECHAT_APP_ID,USER_TYPE,ARTIF_ORG,OUTLETS_ORG,CUST_MNG_ID,SERVICE_TYPE
        List<Map<String, Object>> lstUserVisitTotal = this.tblUserVisitAmountMapper.selectUserVisitTotalByGroup(queryMap);
        // step4 判断查询结果list，如果为空，打印日志，当前T日期 无需统计数据，返回true
        if(lstUserVisitTotal.size() < 1) {
        	logger.warn("微信用户访问量统计表数据统计业务--lstUserVisitTotal查询结果为空");
        	return true;
        }
        //batchInsert list列表
        List<TblUserVisitAmountTotal> lstTblWechatUserVisitTotal = new ArrayList<TblUserVisitAmountTotal>();
        // step5 循环查询结果list，增加赋值TOTAL_ID
        for(Map<String, Object> userVisitTotalMap : lstUserVisitTotal) {
        	TblUserVisitAmountTotal tblUserVisitAmountTotal = new TblUserVisitAmountTotal();
        	//统计ID
        	tblUserVisitAmountTotal.setTotalId(super.getKey0_Z(DbTblKeyConst.DB_TBL_KEY_TOTAL_ID, 32));
        	//微信APPID
        	tblUserVisitAmountTotal.setWechatAppId((String)userVisitTotalMap.get("wechatAppId"));
        	//统计日期-yyyyMMdd
        	tblUserVisitAmountTotal.setTotalDate((String)userVisitTotalMap.get("visitDate"));
        	//用户类型 0-游客、1-用户、2-签约客户
        	tblUserVisitAmountTotal.setUserType((String)userVisitTotalMap.get("userType"));
        	//法人机构 为空-省社
        	tblUserVisitAmountTotal.setArtifOrg((String)userVisitTotalMap.get("artifOrg"));
        	//网点机构 为空-省社
        	tblUserVisitAmountTotal.setOutletsOrg((String)userVisitTotalMap.get("outletsOrg"));
        	//客户经理ID 为空-省社
        	tblUserVisitAmountTotal.setCustMngId((String)userVisitTotalMap.get("custMngId"));
        	// 业务类型
        	tblUserVisitAmountTotal.setServiceType((String)userVisitTotalMap.get("serviceType"));
        	// 来源渠道
        	tblUserVisitAmountTotal.setOriginChannel((String)userVisitTotalMap.get("originChannel"));
        	//用户总数
        	tblUserVisitAmountTotal.setVisitCount(String.valueOf(userVisitTotalMap.get("visitCount")));
        	// 放入lst中
        	lstTblWechatUserVisitTotal.add(tblUserVisitAmountTotal);
        }
        // step6 插入用户统计数据 batchInsert
        insertCount = this.tblUserVisitAmountTotalMapper.insertBatch(lstTblWechatUserVisitTotal);
        logger.info("微信用户访问量统计表数据统计业务--插入用户统计数据条数--insertCount：" + insertCount);
        if(insertCount > 0) {
        	insertResult = true;
        }
        logger.info("微信用户访问量统计表数据统计业务结束--insertResult：" + insertResult);
        return insertResult;
	}

	/**
     * @数据层-微信用户业务量统计表 数据统计
     * jiang66 2022-08-18 初版
	 * @return boolean 数据更新结果
	 * @throws Exception
	 */
	public boolean insertWechatUserServiceTotalData(String totalDate) throws Exception {
        logger.info("微信用户业务量统计表数据统计业务开始--");
        //step1 根据当前统计日期查询当前日期统计表中是否已有数据，如果有，跳过程序
        Map<String, String> totalQueryMap = new HashMap<String, String>();
        totalQueryMap.put("totalDate", totalDate);
        int totalQryNum = this.tblUserServiceAmountTotalMapper.selectCountByTotalDate(totalQueryMap);
        if(totalQryNum > 0) {
        	logger.warn("微信用户业务量统计表数据统计业务--当前统计日期：" + totalDate + "，统计表中已存在数据--存在条目数：" + totalQryNum + "，当前日期跑批跳过");
        	return true;
        }
        // 数据插入更新结果
        boolean insertResult = false;
        // 数据插入更新条数
        int insertCount = 0;
        // step2 获取统计日期为totalDate，访问日期VISIT_DATE
        Map<String, Object> queryMap = new HashMap<String, Object>();
        queryMap.put("totalDate", totalDate);
        queryMap.put("wechatAppId", "wechatAppId");
        queryMap.put("serviceType", "serviceType");
        queryMap.put("artifOrg", "artifOrg");
        queryMap.put("outletsOrg", "outletsOrg");
        queryMap.put("custMngId", "custMngId");
        queryMap.put("originChannel", "originChannel");
        // step3 select语句 group分组查询当前数据，WECHAT_APP_ID,ARTIF_ORG,OUTLETS_ORG,CUST_MNG_ID,SERVICE_TYPE
        List<Map<String, Object>> lstUserServiceTotal = this.tblUserServiceAmountMapper.selectUserServiceTotalByGroup(queryMap);
        // step4 判断查询结果list，如果为空，打印日志，当前T日期 无需统计数据，返回true
        if(lstUserServiceTotal.size() < 1) {
        	logger.warn("微信用户业务量统计表数据统计业务--lstUserServiceTotal查询结果为空");
        	return true;
        }
        //batchInsert list列表
        List<TblUserServiceAmountTotal> lstTblWechatUserServiceTotal = new ArrayList<TblUserServiceAmountTotal>();
        // step5 循环查询结果list，增加赋值TOTAL_ID
        for(Map<String, Object> userServiceTotalMap : lstUserServiceTotal) {
        	TblUserServiceAmountTotal tblUserServiceAmountTotal = new TblUserServiceAmountTotal();
        	//统计ID
        	tblUserServiceAmountTotal.setTotalId(super.getKey0_Z(DbTblKeyConst.DB_TBL_KEY_TOTAL_ID, 32));
        	//微信APPID
        	tblUserServiceAmountTotal.setWechatAppId((String)userServiceTotalMap.get("wechatAppId"));
        	//统计日期-yyyyMMdd
        	tblUserServiceAmountTotal.setTotalDate((String)userServiceTotalMap.get("visitDate"));
        	//法人机构 为空-省社
        	tblUserServiceAmountTotal.setArtifOrg((String)userServiceTotalMap.get("artifOrg"));
        	//网点机构 为空-省社
        	tblUserServiceAmountTotal.setOutletsOrg((String)userServiceTotalMap.get("outletsOrg"));
        	//客户经理ID 为空-省社
        	tblUserServiceAmountTotal.setCustMngId((String)userServiceTotalMap.get("custMngId"));
        	// 业务类型
        	tblUserServiceAmountTotal.setServiceType((String)userServiceTotalMap.get("serviceType"));
        	// 来源渠道
        	tblUserServiceAmountTotal.setOriginChannel((String)userServiceTotalMap.get("originChannel"));
        	//用户总数
        	tblUserServiceAmountTotal.setVisitCount(String.valueOf(userServiceTotalMap.get("visitCount")));
        	// 放入lst中
        	lstTblWechatUserServiceTotal.add(tblUserServiceAmountTotal);
        }
        // step6 插入用户统计数据 batchInsert
        insertCount = this.tblUserServiceAmountTotalMapper.insertBatch(lstTblWechatUserServiceTotal);
        logger.info("微信用户业务量统计表数据统计业务--插入用户统计数据条数--insertCount：" + insertCount);
        if(insertCount > 0) {
        	insertResult = true;
        }
        logger.info("微信用户业务量统计表数据统计业务结束--insertResult：" + insertResult);
        return insertResult;
	}

	/**
     * @数据层-微信用户时效数据统计表 数据统计
     * jiang66 2022-08-19 初版
	 * @return boolean 数据更新结果
	 * @throws Exception
	 */
	public boolean insertWechatUserPeroftmTotalData(String totalDate) throws Exception {
        logger.info("微信用户时效数据统计表数据统计业务开始--totalDate:" + totalDate);
        //step1 根据当前统计日期查询当前日期统计表中是否已有数据，如果有，跳过程序
        Map<String, String> totalQueryMap = new HashMap<String, String>();
        totalQueryMap.put("totalDate", totalDate);
        int totalQryNum = this.tblUserPeroftmDataTotalMapper.selectCountByTotalDate(totalQueryMap);
        if (totalQryNum > 0) {
        	logger.warn("微信用户时效数据统计表数据统计业务--当前统计日期：" + totalDate + "，统计表中已存在数据--存在条目数：" + totalQryNum + "，当前日期跑批跳过");
        	return true;
        }
        // 数据插入更新结果
        boolean insertResult = false;
        // 数据插入更新条数
        int insertCount = 0;
        // step2 获取统计日期为totalDate，访问日期VISIT_DATE
        Map<String, Object> queryMap = new HashMap<String, Object>();
        queryMap.put("totalDate", totalDate);
        queryMap.put("wechatAppId", "wechatAppId");
        queryMap.put("serviceType", "serviceType");
        queryMap.put("artifOrg", "artifOrg");
        queryMap.put("outletsOrg", "outletsOrg");
        queryMap.put("custMngId", "custMngId");
        queryMap.put("originChannel", "originChannel");
        // step3 select语句 group分组查询当前数据，WECHAT_APP_ID,ARTIF_ORG,OUTLETS_ORG,CUST_MNG_ID,SERVICE_TYPE
        List<Map<String, Object>> lstUserPeroftmTotal = this.tblUserPeroftmDataMapper.selectUserPeroftmTotalByGroup(queryMap);
        // step4 判断查询结果list，如果为空，打印日志，当前T日期 无需统计数据，返回true
        if (lstUserPeroftmTotal == null || lstUserPeroftmTotal.size() < 1) {
        	logger.warn("微信用户业务量统计表数据统计业务--lstUserPeroftmTotal查询结果为空");
        	return true;
        }
        //batchInsert list列表
        List<TblUserPeroftmDataTotal> lstTblWechatUserPeroftmTotal = new ArrayList<TblUserPeroftmDataTotal>();
        // step5 循环查询结果list，增加赋值TOTAL_ID
        for (Map<String, Object> userPeroftmTotalMap : lstUserPeroftmTotal) {
        	TblUserPeroftmDataTotal tblUserPeroftmDataTotal = new TblUserPeroftmDataTotal();
        	//统计ID
        	tblUserPeroftmDataTotal.setTotalId(super.getKey0_Z(DbTblKeyConst.DB_TBL_KEY_TOTAL_ID, 32));
        	//微信APPID
        	tblUserPeroftmDataTotal.setWechatAppId((String)userPeroftmTotalMap.get("wechatAppId"));
        	//统计日期-yyyyMMdd
        	tblUserPeroftmDataTotal.setTotalDate((String)userPeroftmTotalMap.get("visitDate"));
        	//用户类型 0-游客、1-用户、2-签约客户
        	tblUserPeroftmDataTotal.setUserType((String)userPeroftmTotalMap.get("userType"));
        	//法人机构 为空-省社
        	tblUserPeroftmDataTotal.setArtifOrg((String)userPeroftmTotalMap.get("artifOrg"));
        	//网点机构 为空-省社
        	tblUserPeroftmDataTotal.setOutletsOrg((String)userPeroftmTotalMap.get("outletsOrg"));
        	//客户经理ID 为空-省社
        	tblUserPeroftmDataTotal.setCustMngId((String)userPeroftmTotalMap.get("custMngId"));
        	// 业务类型
        	tblUserPeroftmDataTotal.setServiceType((String)userPeroftmTotalMap.get("serviceType"));
        	// 来源渠道
        	tblUserPeroftmDataTotal.setOriginChannel((String)userPeroftmTotalMap.get("originChannel"));
        	//访问数
        	tblUserPeroftmDataTotal.setVisitCount(String.valueOf(userPeroftmTotalMap.get("visitCount")));
        	//总时长 单位：秒，最小1秒
        	tblUserPeroftmDataTotal.setTotalTimeLen(String.valueOf(userPeroftmTotalMap.get("totalTimeLen")));
        	//平均时长 单位：秒，最小1秒
        	tblUserPeroftmDataTotal.setAvgTimeLen(String.valueOf(userPeroftmTotalMap.get("avgTimeLen")));
        	//最大时长 单位：秒，最小1秒
        	tblUserPeroftmDataTotal.setMaxTimeLen(String.valueOf(userPeroftmTotalMap.get("maxTimeLen")));
        	// 放入lst中
        	lstTblWechatUserPeroftmTotal.add(tblUserPeroftmDataTotal);
        }
        // step6 插入用户统计数据 batchInsert
        insertCount = this.tblUserPeroftmDataTotalMapper.insertBatch(lstTblWechatUserPeroftmTotal);
        logger.info("微信用户时效数据统计表数据统计业务--插入用户统计数据条数--insertCount：" + insertCount);
        if (insertCount > 0) {
        	insertResult = true;
        }
        logger.info("微信用户时效数据统计表数据统计业务结束--insertResult：" + insertResult);
        return insertResult;
	}

	/**
	 * @根据访问日期删除客户访问记录
	 * @param visitDate 访问日期
	 * @param delCount 删除数量
	 * @return
	 * @throws Exception
	 */
	public boolean delUserVisitAmountTblInfo(String visitDate, int delCount) throws Exception {
		logger.info("用户访问量表数据--删除--业务开始--visitDate：" + visitDate);
		// 数据删除结果
        boolean delResult = false;
        // 数据删除-根目录 mshop/appuser/backup
        String rootFilePath = dbaMobileConfig.getDatabackupFilePath();
        // 删除文件前缀--prefix
        String visitFilePrefix = "TBL_USER_VISIT_AMOUNT_DEL_";
        // step1 如果mshop/appuser/backup/20220823目录下，TBL_USER_VISIT_AMOUNT_TOTAL_DEL_20220823_OK.txt文件存在，当前删除任务跳过
        String okFileName = visitFilePrefix + visitDate + "_OK.txt";
        // totalDate备份日期的ok文件路径
        String okFilePath = rootFilePath + "/" + visitDate;
        String okFilePathName = okFilePath + "/" + okFileName;
        if(FileUtil.fileExists(okFilePathName)) {
        	logger.warn("用户访问量表数据--删除--业务--" + okFilePathName + "已存在，当前删除任务跳过");
        	return true;
        }
        int count = delCount;
        Map<String, Object> mpParam = new HashMap<String, Object>();
		// 访问日期
		mpParam.put("visitDate", visitDate);
		// 删除数量
		mpParam.put("delCount", delCount);
		// step2 根据日期删除数据
        while (count >= delCount) {
			count = super.tblUserVisitAmountMapper.deleteInfoByVisitDate(mpParam);
			logger.info("用户访问量表数据--删除--业务--本次删除count：" + count);
		}
        // step3 生成ok文件 文件名称：【表名+日期+ok】
     	FileUtil.fileCreate(okFilePath, okFilePathName);
     	delResult = true;
     	logger.info("用户访问量表数据--删除--业务结束--");
     	return delResult;
	}

	/**
	 * @更新:用户访问量表-性能优化
	 * @return
	 * @throws Exception
	 */
	public int userVisitPerformOptim() throws Exception {
		return super.tblUserVisitAmountMapper.updatePerformOptim();
	}

	/**
	 * @根据压缩文件重新导入客户访问记录
	 * @param bakDate 备份日期
	 * @return
	 * @throws Exception
	 */
	public boolean reInsertUserVisitAmountTblInfo(String bakDate) throws Exception {
		logger.info("用户访问量表数据--重新导入--业务开始--bakDate：" + bakDate);

//		//step1 根据当前统计日期查询当前日期统计表中是否已有数据，如果有，跳过程序
//        Map<String, String> visitQueryMap = new HashMap<String, String>();
//        visitQueryMap.put("visitDate", bakDate);
//        int visitQryNum = this.tblUserVisitAmountMapper.selectCountByVisitDate(visitQueryMap);
//        if(visitQryNum > 0) {
//        	logger.warn("用户访问量表数据--重新导入--业务--当前备份日期：" + bakDate + "，表中已存在数据--存在条目数：" + visitQryNum + "，当前日期导入数据跳过");
//        	return true;
//        }
		// 数据导入结果
        boolean insertResult = false;
        // 数据文件-根目录 mshop/appuser/backup
        String rootFilePath = "F:\\wxbank\\12";
        String zipFilePath = rootFilePath + "\\" + bakDate;
        // 数据文件前缀--prefix
        String visitFilePrefix = "TBL_USER_VISIT_AMOUNT_BACK_UP_" + bakDate;
        String unzipFilePath = rootFilePath + "\\" + bakDate + "\\" + visitFilePrefix;
        // step1 如果mshop/appuser/backup/20220823目录下，TBL_USER_VISIT_AMOUNT_TOTAL_REINSERT_20220823_REINSERT_OK.txt文件存在，当前任务跳过
        String okFileName = visitFilePrefix + "_OK.txt";
        // totalDate备份日期的ok文件路径
        String okFilePath = rootFilePath + "\\" + bakDate;
        String okFilePathName = okFilePath + "\\" + okFileName;
        if(!FileUtil.fileExists(okFilePathName)) {
        	logger.warn("用户访问量表数据--重新导入--业务--" + okFilePathName + "不存在，当前任务跳过");
        	return true;
        }
        String zipFilePathName = zipFilePath + "\\" + visitFilePrefix + ".zip";
        if(!FileUtil.fileExists(zipFilePathName)) {
        	logger.warn("用户访问量表数据--重新导入--业务--" + okFilePathName + "不存在，当前任务跳过");
        	return true;
        }
        FileUtil.fileMkDirs(unzipFilePath);
        ZipUtil.unzip(zipFilePathName, unzipFilePath);
        logger.info("用户访问量表数据--重新导入--业务--zipFilePathName：" + zipFilePathName + "--unzipFilePath：" + unzipFilePath + "文件解压完成");
        File zipFile = new File(unzipFilePath);
        File[] fileLst = zipFile.listFiles();
        for(File file : fileLst) {
        	String filePathName = file.getAbsolutePath();
        	//step1 读取txt文件，获取
    		List<String> lstBrhInfo = FileUtil.fileRead(filePathName, "UTF-8");
    		if(lstBrhInfo == null || lstBrhInfo.size() == 0) {
    			logger.info("读取文件--读取文件：" + filePathName + "--文件内容为空");
    			continue;
    		} else {
    			logger.info("读取文件--读取文件：" + filePathName + "--文件内容：" + lstBrhInfo.size());
    		}
    		List<TblUserVisitAmount> batchLst = new ArrayList<TblUserVisitAmount>();
    		//step2
    		for(String brhInfo : lstBrhInfo) {
    			TblUserVisitAmount visitAmount = new TblUserVisitAmount();
    			Map<String, Object> brhMap = JsonUtil.jsonToMap(brhInfo);
//    			visitAmount = JsonUtil.jsonToJava(brhInfo, TblUserVisitAmount.class);
    			// 访问ID
    			visitAmount.setVisitId(super.objToString(brhMap.get("visitId")));
    		    // 访问日期
    		    visitAmount.setVisitDate(super.objToString(brhMap.get("visitDate")));
    		    // 业务类型
    		    visitAmount.setServiceType(super.objToString(brhMap.get("serviceType")));
    		    // 微信APPID
    		    visitAmount.setWechatAppId(super.objToString(brhMap.get("wechatAppId")));
    		    // 微信OPENID
    		    visitAmount.setWechatOpenId(super.objToString(brhMap.get("wechatOpenId")));
    		    // 游客随机ID
    		    visitAmount.setVisitorRandomId(super.objToString(brhMap.get("visitorRandomId")));
    		    // 微信昵称
    		    visitAmount.setWechatNicknm(super.objToString(brhMap.get("wechatNicknm")));
    		    // 微信所在位置
    		    visitAmount.setWechatPlacePosition(super.objToString(brhMap.get("wechatPlacePosition")));
    		    // 微信头像
    		    visitAmount.setWechatHeadscp(super.objToString(brhMap.get("wechatHeadscp")));
    		    // 签约标识
    		    visitAmount.setSignIdent(super.objToString(brhMap.get("signIdent")));
    		    // 网点机构
    		    visitAmount.setOutletsOrg(super.objToString(brhMap.get("outletsOrg")));
    		    // 法人机构
    		    visitAmount.setArtifOrg(super.objToString(brhMap.get("artifOrg")));
    		    // 客户经理ID
    		    visitAmount.setCustMngId(super.objToString(brhMap.get("custMngId")));
    		    // 客户端IP
    		    visitAmount.setClientIp(super.objToString(brhMap.get("clientIp")));
    		    // 经度
    		    visitAmount.setLongitude(super.objToString(brhMap.get("longitude")));
    		    // 纬度
    		    visitAmount.setLatitude(super.objToString(brhMap.get("latitude")));
    		    /** 来源渠道 */
    		    visitAmount.setOriginChannel(super.objToString(brhMap.get("originChannel")));
    		    // 预留1
    		    visitAmount.setReserve1(super.objToString(brhMap.get("reserve1")));
    		    // 预留2
    		    visitAmount.setReserve2(super.objToString(brhMap.get("reserve2")));
    		    // 预留3
    		    visitAmount.setReserve3(super.objToString(brhMap.get("reserve3")));
    		    // 预留4
    		    visitAmount.setReserve4(super.objToString(brhMap.get("reserve4")));
    		    // 预留5
    		    visitAmount.setReserve5(super.objToString(brhMap.get("reserve5")));
    		    // 创建时间
    		    visitAmount.setCreateTime(super.objToString(brhMap.get("createTime")));
    		    // 创建用户
    		    visitAmount.setCreateUser(super.objToString(brhMap.get("createUser")));

    			batchLst.add(visitAmount);
    		}
    		int batchCount = super.tblUserVisitAmountMapper.insertBatchBak(batchLst);
    		logger.info("用户访问量表数据--重新导入--业务--本次插入--batchCount：" + batchCount);
        }

        FileUtil.pathDelete(unzipFilePath);
     	insertResult = true;
     	logger.info("用户访问量表数据--重新导入--业务结束");
     	return insertResult;
	}

	/**
	 * @根据访问日期删除客户业务记录
	 * @param visitDate 访问日期
	 * @param delCount 删除数量
	 * @return
	 * @throws Exception
	 */
	public boolean delUserServiceAmountTblInfo(String visitDate, int delCount) throws Exception {
		logger.info("用户业务量表数据--删除--业务开始--visitDate：" + visitDate);
		// 数据删除结果
        boolean delResult = false;
        // 数据删除-根目录 mshop/appuser/backup
        String rootFilePath = dbaMobileConfig.getDatabackupFilePath();
        // 删除文件前缀--prefix
        String serviceFilePrefix = "TBL_USER_SERVICE_AMOUNT_DEL_";
        // step1 如果mshop/appuser/backup/20220823目录下，TBL_USER_VISIT_AMOUNT_TOTAL_DEL_20220823_OK.txt文件存在，当前删除任务跳过
        String okFileName = serviceFilePrefix + visitDate + "_OK.txt";
        // totalDate备份日期的ok文件路径
        String okFilePath = rootFilePath + "/" + visitDate;
        String okFilePathName = okFilePath + "/" + okFileName;
        if(FileUtil.fileExists(okFilePathName)) {
        	logger.warn("用户业务量表数据--删除--业务--" + okFilePathName + "已存在，当前删除任务跳过");
        	return true;
        }
        int count = delCount;
        Map<String, Object> mpParam = new HashMap<String, Object>();
		// 访问日期
		mpParam.put("visitDate", visitDate);
		// 删除数量
		mpParam.put("delCount", delCount);
		// step2 根据日期删除数据
        while (count >= delCount) {
			count = super.tblUserServiceAmountMapper.deleteInfoByVisitDate(mpParam);
			logger.info("用户业务量表数据--删除--业务--本次删除count：" + count);
		}
        // step3 生成ok文件 文件名称：【表名+日期+ok】
     	FileUtil.fileCreate(okFilePath, okFilePathName);
     	delResult = true;
     	logger.info("用户业务量表数据--删除--业务结束--");
     	return delResult;
	}

	/**
	 * @更新:用户业务量表-性能优化
	 * @return
	 * @throws Exception
	 */
	public int userServicePerformOptim() throws Exception {
		return super.tblUserServiceAmountMapper.updatePerformOptim();
	}

	/**
	 * @根据压缩文件重新导入客户业务记录
	 * @param bakDate 备份日期
	 * @return
	 * @throws Exception
	 */
	public boolean reInsertUserServiceAmountTblInfo(String bakDate) throws Exception {
		logger.info("用户业务量表数据--重新导入--业务开始--bakDate：" + bakDate);

		//step1 根据当前统计日期查询当前日期统计表中是否已有数据，如果有，跳过程序
        Map<String, String> serviceQueryMap = new HashMap<String, String>();
        serviceQueryMap.put("visitDate", bakDate);
        int serviceQryNum = this.tblUserServiceAmountMapper.selectCountByVisitDate(serviceQueryMap);
        if(serviceQryNum > 0) {
        	logger.warn("用户业务量表数据--重新导入--业务--当前备份日期：" + bakDate + "，表中已存在数据--存在条目数：" + serviceQryNum + "，当前日期导入数据跳过");
        	return true;
        }
		// 数据导入结果
        boolean insertResult = false;
        // 数据文件-根目录 mshop/appuser/backup
        String rootFilePath = dbaMobileConfig.getDatabackupFilePath();
        String zipFilePath = rootFilePath + "/" + bakDate;
        // 数据文件前缀--prefix
        String serviceFilePrefix = "TBL_USER_SERVICE_AMOUNT_BACK_UP_" + bakDate;
        String unzipFilePath = rootFilePath + "/" + bakDate + "/" + serviceFilePrefix;
        // 数据文件前缀--prefix
        // step1 如果mshop/appuser/backup/20220823目录下，TBL_USER_SERVICE_AMOUNT_TOTAL_REINSERT_20220823_REINSERT_OK.txt文件存在，当前任务跳过
        String okFileName = serviceFilePrefix + "_OK.txt";
        // totalDate备份日期的ok文件路径
        String okFilePath = rootFilePath + "/" + bakDate;
        String okFilePathName = okFilePath + "/" + okFileName;
        if(!FileUtil.fileExists(okFilePathName)) {
        	logger.warn("用户业务量表数据--重新导入--业务--" + okFilePathName + "不存在，当前任务跳过");
        	return true;
        }
        String zipFilePathName = zipFilePath + "/" + serviceFilePrefix + ".zip";
        if(!FileUtil.fileExists(zipFilePathName)) {
        	logger.warn("用户业务量表数据--重新导入--业务--" + okFilePathName + "不存在，当前任务跳过");
        	return true;
        }
        FileUtil.fileMkDirs(unzipFilePath);
        ZipUtil.unzip(zipFilePathName, unzipFilePath);
        logger.info("用户业务量表数据--重新导入--业务--zipFilePathName：" + zipFilePathName + "--unzipFilePath：" + unzipFilePath + "文件解压完成");
        File zipFile = new File(unzipFilePath);
        File[] fileLst = zipFile.listFiles();
        for(File file : fileLst) {
        	String filePathName = file.getAbsolutePath();
        	//step1 读取txt文件，获取
    		List<String> lstBrhInfo = FileUtil.fileRead(filePathName, "UTF-8");
    		if(lstBrhInfo == null || lstBrhInfo.size() == 0) {
    			logger.info("读取文件--读取文件：" + filePathName + "--文件内容为空");
    			continue;
    		} else {
    			logger.info("读取文件--读取文件：" + filePathName + "--文件内容：" + lstBrhInfo.size());
    		}
    		List<TblUserServiceAmount> batchLst = new ArrayList<TblUserServiceAmount>();
    		//step2
    		for(String brhInfo : lstBrhInfo) {
    			TblUserServiceAmount serviceAmount = new TblUserServiceAmount();
    			Map<String, Object> brhMap = JsonUtil.jsonToMap(brhInfo);
    			/** 访问ID */
    			serviceAmount.setVisitId(super.objToString(brhMap.get("visitId")));
    			/** 访问日期 */
    			serviceAmount.setVisitDate(super.objToString(brhMap.get("visitDate")));
    			/** 业务类型 1001-生活缴费、1002-云缴费、1003-存款、1004-税银缴费、1005-贷款、1006-余额查询、1007-叫号、1008-网点服务、1009-客户经理首页、1010-贵金属 */
    			serviceAmount.setServiceType(super.objToString(brhMap.get("serviceType")));
    			/** 微信APPID */
    			serviceAmount.setWechatAppId(super.objToString(brhMap.get("wechatAppId")));
    		    /** 微信OPENID */
    		    serviceAmount.setWechatOpenId(super.objToString(brhMap.get("wechatOpenId")));
    		    /** 游客随机ID */
    		    serviceAmount.setVisitorRandomId(super.objToString(brhMap.get("visitorRandomId")));
    		    /** 微信昵称 */
    		    serviceAmount.setWechatNicknm(super.objToString(brhMap.get("wechatNicknm")));
    		    /** 微信所在位置 */
    		    serviceAmount.setWechatPlacePosition(super.objToString(brhMap.get("wechatPlacePosition")));
    		    /** 微信头像 */
    		    serviceAmount.setWechatHeadscp(super.objToString(brhMap.get("wechatHeadscp")));
    		    /** 签约标识 0-已签约 1-未签约 */
    		    serviceAmount.setSignIdent(super.objToString(brhMap.get("signIdent")));
    		    /** 网点机构 */
    		    serviceAmount.setOutletsOrg(super.objToString(brhMap.get("outletsOrg")));
    		    /** 法人机构 */
    		    serviceAmount.setArtifOrg(super.objToString(brhMap.get("artifOrg")));
    		    /** 客户经理ID */
    		    serviceAmount.setCustMngId(super.objToString(brhMap.get("custMngId")));
    		    /** 经度 */
    		    serviceAmount.setLongitude(super.objToString(brhMap.get("longitude")));
    		    /** 纬度 */
    		    serviceAmount.setLatitude(super.objToString(brhMap.get("latitude")));
    		    /** 产品ID */
    		    serviceAmount.setProductId(super.objToString(brhMap.get("productId")));
    		    /** 产品类型 */
    		    serviceAmount.setProductType(super.objToString(brhMap.get("productType")));
    		    /** 产品名称 */
    		    serviceAmount.setProductName(super.objToString(brhMap.get("productName")));
    		    /** 产品组 */
    		    serviceAmount.setProductGroup(super.objToString(brhMap.get("productGroup")));
    		    /** 来源渠道 */
    		    serviceAmount.setOriginChannel(super.objToString(brhMap.get("originChannel")));
    		    /** 预留1 */
    		    serviceAmount.setReserve1(super.objToString(brhMap.get("reserve1")));
    		    /** 预留2 */
    		    serviceAmount.setReserve2(super.objToString(brhMap.get("reserve2")));
    		    /** 预留3 */
    		    serviceAmount.setReserve3(super.objToString(brhMap.get("reserve3")));
    		    /** 预留4 */
    		    serviceAmount.setReserve4(super.objToString(brhMap.get("reserve4")));
    		    /** 预留5 */
    		    serviceAmount.setReserve5(super.objToString(brhMap.get("reserve5")));
    		    /** 创建时间 */
    		    serviceAmount.setCreateTime(super.objToString(brhMap.get("createTime")));
    		    /** 创建用户 */
    		    serviceAmount.setCreateUser(super.objToString(brhMap.get("createUser")));

    			batchLst.add(serviceAmount);
    		}
    		int batchCount = super.tblUserServiceAmountMapper.insertBatchBak(batchLst);
    		logger.info("用户业务量表数据--重新导入--业务--本次插入--batchCount：" + batchCount);
        }

        FileUtil.pathDelete(unzipFilePath);
     	insertResult = true;
     	logger.info("用户业务量表数据--重新导入--业务结束");
     	return insertResult;
	}

	/**
	 * @获取用户时效数据统计量信息
	 * @author 牟林
	 * @param totalDate 统计日期
	 * @param wechatAppId 微信小程序ID
	 * @param artifOrg 法人机构
	 * @param outletsOrg 网点机构
	 * @param custMngId 客户经理ID
	 * @return
	 * @throws Exception
	 */
	public Map<String, Object> getUserPeroftmTotalInfo(String totalDate,String wechatAppId, String artifOrg, String outletsOrg, String custMngId) throws Exception {
	    logger.info("获取用户时效数据统计量信息--开始--totalDate:" + totalDate + "--wechatAppId:" + wechatAppId + "--artifOrg:" + artifOrg + "--outletsOrg:" + outletsOrg + "--custMngId:" + custMngId);
		// 返回结果
        Map<String, Object> mpResp = new HashMap<String, Object>();
        try {
			// 查询参数
			Map<String, Object> queryMap = new HashMap<String, Object>();
			// 微信APPID
			queryMap.put("wechatAppId", wechatAppId);
			// 法人机构
			queryMap.put("artifOrg", artifOrg);
			// 网点机构
			queryMap.put("outletsOrg", outletsOrg);
			// 客户经理
			queryMap.put("custMngId", custMngId);
			//  统计表查询总数【根据用户类型分组】
			List<Map<String, Object>> userPeroftmLst = super.tblUserPeroftmDataTotalMapper.selectUserPeroftmTotal(queryMap);
			// 统计表 map组合【总数：1000；日增：100；用户类型列表：[{用户类型：1， 类型名称：XXX，总数：10，新增：5}， {用户类型：2， 类型名称：XXX，总数：10，新增：5}]】
			Map<String, Object> userPeroftmTotalMap = new HashMap<String, Object>();
			// 用户类型submap【{用户类型：1， 类型名称：XXX，总数：10，新增：5}， {用户类型：2， 类型名称：XXX，总数：10，新增：5}】
			Map<String, Object> userTypeMap = new HashMap<String, Object>();
			// 统计表总数
			long totalCount = 0l;
			// 日增量总数
			long dateCount = 0l;
			// 应用ID
			String dataStatisticsAppId = dbaMobileConfig.getAppid();
			// 访问服务--类型区分
			String dataStatisticsTypeDiff = dbaMobileConfig.getServiceTypeDiff();

			if (userPeroftmLst != null && userPeroftmLst.size() > 0) {
				logger.info("获取统计业务--基于TOTAL表:" + userPeroftmLst.toString());
				for (Map<String, Object> userPeroftmMap : userPeroftmLst) {
					// userType ,artifOrg ,outletsOrg ,custMngId ,totalCount
					String serviceType = (String) userPeroftmMap.get("serviceType");
					Double userPeroftmMaptotalCountDouble = (Double) userPeroftmMap.get("totalCount");
					long userPeroftmMaptotalCountLong = new BigDecimal(userPeroftmMaptotalCountDouble.toString()).divide(new BigDecimal("1"), 0, BigDecimal.ROUND_HALF_UP).longValue();
					totalCount = totalCount + userPeroftmMaptotalCountLong;
					if (userTypeMap.containsKey(serviceType)) {
						Map<String, Object> userTypeMapSub = (Map<String, Object>) userTypeMap.get(serviceType);
						String totalCountSub = (String) userTypeMapSub.get("totalCount");
						if (super.isEmpty(totalCountSub)) {
							userTypeMapSub.put("totalCount", String.valueOf(userPeroftmMaptotalCountLong));
						} else {
							userTypeMapSub.put("totalCount", String.valueOf(Long.valueOf(totalCountSub) + userPeroftmMaptotalCountLong));
						}
						userTypeMap.put(serviceType, userTypeMapSub);
					} else {
						Map<String, Object> userTypeMapSub = new HashMap<String, Object>();
						userTypeMapSub.put("serviceType", serviceType);
						Map<String, Object> codeMap = mshopDbaMobileCommonMngSelectInterface.getCodeValueInfo(dataStatisticsAppId, dataStatisticsTypeDiff, serviceType);
						if(MessageConst.RETURN_CODE_0.equals((String)codeMap.get("errorCode"))) {
							String typeName = (String)codeMap.get("constValue");
							userTypeMapSub.put("userName", typeName);
						}
						userTypeMapSub.put("totalCount", String.valueOf(userPeroftmMaptotalCountLong));
						userTypeMapSub.put("dateCount", "0");
						userTypeMap.put(serviceType, userTypeMapSub);
					}
				}
			}

			// 统计日期
			queryMap.put("totalDate", totalDate);
			// step2. 访问表查询日增【根据线索状态分组】
			List<Map<String, Object>> userPeroftmDateLst = super.tblUserPeroftmDataMapper.selectUserPeroftmTotal(queryMap);

			if (userPeroftmDateLst != null && userPeroftmDateLst.size() > 0) {
				logger.info("获取统计业务--基于非TOTAL表:" + userPeroftmDateLst.toString());
				for (Map<String, Object> userPeroftmDateMap : userPeroftmDateLst) {
					String serviceType = (String) userPeroftmDateMap.get("serviceType");
					long peroftmMapDateCount = (Long) userPeroftmDateMap.get("dateCount");
					dateCount = dateCount + peroftmMapDateCount;
					if (userTypeMap.containsKey(serviceType)) {
						Map<String, Object> userTypeMapSub = (Map<String, Object>) userTypeMap.get(serviceType);
						String dateCountSub = (String) userTypeMapSub.get("dateCount");
						if (super.isEmpty(dateCountSub)) {
							userTypeMapSub.put("dateCount", String.valueOf(peroftmMapDateCount));
						} else {
							userTypeMapSub.put("dateCount", String.valueOf(Long.valueOf(dateCountSub) + peroftmMapDateCount));
						}
						String totalCountSub = (String) userTypeMapSub.get("totalCount");
						if (super.isEmpty(totalCountSub)) {
							userTypeMapSub.put("totalCount", String.valueOf(peroftmMapDateCount));
						} else {
							userTypeMapSub.put("totalCount", String.valueOf(Long.valueOf(totalCountSub) + peroftmMapDateCount));
						}
						userTypeMap.put(serviceType, userTypeMapSub);
					} else {
						Map<String, Object> userTypeMapSub = new HashMap<String, Object>();
						userTypeMapSub.put("serviceType", serviceType);
						Map<String, Object> codeMap = mshopDbaMobileCommonMngSelectInterface.getCodeValueInfo(dataStatisticsAppId, dataStatisticsTypeDiff, serviceType);
						if(MessageConst.RETURN_CODE_0.equals((String) codeMap.get("errorCode"))) {
							String typeName = (String) codeMap.get("constValue");
							userTypeMapSub.put("userName", typeName);
						}
						userTypeMapSub.put("totalCount", String.valueOf(peroftmMapDateCount));
						userTypeMapSub.put("dateCount", String.valueOf(peroftmMapDateCount));
						userTypeMap.put(serviceType, userTypeMapSub);
					}
				}
			}


			// 返回页面总数为 统计表总数+日增总数
			totalCount = totalCount + dateCount;
			// 访问量总数
			userPeroftmTotalMap.put("totalCount", String.valueOf(totalCount));
			// 访问量日增
			userPeroftmTotalMap.put("dateCount", String.valueOf(dateCount));
			if (userTypeMap.size() > 0) {
				List<Map<String, Object>>  userTypeTotalLst = new ArrayList<Map<String, Object>>();
				for (String key : userTypeMap.keySet()) {
					userTypeTotalLst.add((Map<String, Object>) userTypeMap.get(key));
				}
				userPeroftmTotalMap.put("subTotal", userTypeTotalLst);
			}

	        // 用户访问统计信息
	        mpResp.put("userTotalInfo", userPeroftmTotalMap);
	        // 返回状态码
	        mpResp.put("errorCode", MessageConst.RETURN_CODE_0);
	        // 业务状态码
	        mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000000001);
        } catch (Exception e) {
        	logger.error("获取用户时效数据统计量信息业务异常--" + e.getMessage(), e);
	        // 返回状态码
	        mpResp.put("errorCode", MessageConst.RETURN_CODE_1);
	        // 业务状态码
	        mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000000002);
        }
        logger.info("获取用户时效数据统计量信息--结束");
        return mpResp;
	}

	/**
	 * @根据统计日期删除用户时效数据表
	 * @author zhangxiang
	 * @version v1.0 2022-12-08
	 * @param totalDate 统计日期
	 * @param delCount 删除数量
	 * @return
	 * @throws Exception
	 */
	public boolean delUserPeroftmData(String totalDate, int delCount) throws Exception {
		logger.info("用户时效数据表数据--删除--业务开始--totalDate：" + totalDate);
		// 数据删除结果
        boolean delResult = false;
        // 数据删除-根目录 mshop/appuser/backup
        String rootFilePath = dbaMobileConfig.getDatabackupFilePath();
        // 删除文件前缀--prefix
        String serviceFilePrefix = "TBL_USER_PEROFTM_DATA_DEL_";
        // step1 如果mshop/appuser/backup/20220823目录下，TBL_USER_PEROFTM_DATA_TOTAL_DEL_20220823_OK.txt文件存在，当前删除任务跳过
        String okFileName = serviceFilePrefix + totalDate + "_OK.txt";
        // totalDate备份日期的ok文件路径
        String okFilePath = rootFilePath + "/" + totalDate;
        String okFilePathName = okFilePath + "/" + okFileName;
        if (FileUtil.fileExists(okFilePathName)) {
        	logger.warn("用户时效数据表数据--删除--业务--" + okFilePathName + "已存在，当前删除任务跳过");
        	return true;
        }
        int count = delCount;
        Map<String, Object> mpParam = new HashMap<String, Object>();
		// 访问日期
		mpParam.put("totalDate", totalDate);
		// 删除数量
		mpParam.put("delCount", delCount);
		// step2 根据日期删除数据
        while (count >= delCount) {
			count = super.tblUserPeroftmDataMapper.deleteInfoByTotalDate(mpParam);
			logger.info("用户时效数据表数据--删除--业务--本次删除count：" + count);
		}
        // step3 生成ok文件 文件名称：【表名+日期+ok】
     	FileUtil.fileCreate(okFilePath, okFilePathName);
     	delResult = true;
     	logger.info("用户时效数据表数据--删除--业务结束--");
     	return delResult;
	}

	/**
	 * @更新:用户时效数据表-性能优化
	 * @return
	 */
	public int updatePeroftmDataOptim() {
		return super.tblUserPeroftmDataMapper.updatePeroftmDataOptim();
	}

	/**
	 * @根据压缩文件重新导入客户业务记录
	 * @param bakDate 备份日期
	 * @return
	 * @throws Exception
	 */
	public boolean reInsertUserPeroftmDataTblInfo(String bakDate) throws Exception {
		logger.info("用户时效数据表数据--重新导入--业务开始--bakDate：" + bakDate);

		//step1 根据当前统计日期查询当前日期统计表中是否已有数据，如果有，跳过程序
        Map<String, String> serviceQueryMap = new HashMap<String, String>();
        serviceQueryMap.put("visitDate", bakDate);
        int serviceQryNum = this.tblUserPeroftmDataMapper.selectCountByVisitDate(serviceQueryMap);
        if(serviceQryNum > 0) {
        	logger.warn("用户时效数据表数据--重新导入--业务--当前备份日期：" + bakDate + "，表中已存在数据--存在条目数：" + serviceQryNum + "，当前日期导入数据跳过");
        	return true;
        }
		// 数据导入结果
        boolean insertResult = false;
        // 数据文件-根目录 mshop/appuser/backup
        String rootFilePath = dbaMobileConfig.getDatabackupFilePath();
        String zipFilePath = rootFilePath + "/" + bakDate;
        // 数据文件前缀--prefix
        String serviceFilePrefix = "TBL_USER_PEROFTM_DATA_BACK_UP_" + bakDate;
        String unzipFilePath = rootFilePath + "/" + bakDate + "/" + serviceFilePrefix;
        // step1 如果mshop/appuser/backup/20220823目录下，TBL_USER_PEROFTM_DATA_TOTAL_REINSERT_20220823_REINSERT_OK.txt文件存在，当前任务跳过
        String okFileName = serviceFilePrefix + "_OK.txt";
        // totalDate备份日期的ok文件路径
        String okFilePath = rootFilePath + "/" + bakDate;
        String okFilePathName = okFilePath + "/" + okFileName;
        if(!FileUtil.fileExists(okFilePathName)) {
        	logger.warn("用户时效数据表数据--重新导入--业务--" + okFilePathName + "不存在，当前任务跳过");
        	return true;
        }
        String zipFilePathName = zipFilePath + "/" + serviceFilePrefix + ".zip";
        if(!FileUtil.fileExists(zipFilePathName)) {
        	logger.warn("用户时效数据表数据--重新导入--业务--" + okFilePathName + "不存在，当前任务跳过");
        	return true;
        }
        FileUtil.fileMkDirs(unzipFilePath);
        ZipUtil.unzip(zipFilePathName, unzipFilePath);
        logger.info("用户时效数据表数据--重新导入--业务--zipFilePathName：" + zipFilePathName + "--unzipFilePath：" + unzipFilePath + "文件解压完成");
        File zipFile = new File(unzipFilePath);
        File[] fileLst = zipFile.listFiles();
        for(File file : fileLst) {
        	String filePathName = file.getAbsolutePath();
        	//step1 读取txt文件，获取
    		List<String> lstBrhInfo = FileUtil.fileRead(filePathName, "UTF-8");
    		if(lstBrhInfo == null || lstBrhInfo.size() == 0) {
    			logger.info("读取文件--读取文件：" + filePathName + "--文件内容为空");
    			continue;
    		} else {
    			logger.info("读取文件--读取文件：" + filePathName + "--文件内容：" + lstBrhInfo.size());
    		}
    		List<TblUserPeroftmData> batchLst = new ArrayList<TblUserPeroftmData>();
    		//step2
    		for(String brhInfo : lstBrhInfo) {
    			TblUserPeroftmData serviceAmount = new TblUserPeroftmData();
    			Map<String, Object> brhMap = JsonUtil.jsonToMap(brhInfo);
    			/** 访问ID */
    			serviceAmount.setVisitId(super.objToString(brhMap.get("visitId")));
    			/** 访问日期 */
    			serviceAmount.setVisitDate(super.objToString(brhMap.get("visitDate")));
    			/** 业务类型 1001-生活缴费、1002-云缴费、1003-存款、1004-税银缴费、1005-贷款、1006-余额查询、1007-叫号、1008-网点服务、1009-客户经理首页、1010-贵金属 */
    			serviceAmount.setServiceType(super.objToString(brhMap.get("serviceType")));
    			/** 微信APPID */
    			serviceAmount.setWechatAppId(super.objToString(brhMap.get("wechatAppId")));
    		    /** 微信OPENID */
    		    serviceAmount.setWechatOpenId(super.objToString(brhMap.get("wechatOpenId")));
    		    /** 游客随机ID */
    		    serviceAmount.setVisitorRandomId(super.objToString(brhMap.get("visitorRandomId")));
    		    /** 微信昵称 */
    		    serviceAmount.setWechatNicknm(super.objToString(brhMap.get("wechatNicknm")));
    		    /** 微信所在位置 */
    		    serviceAmount.setWechatPlacePosition(super.objToString(brhMap.get("wechatPlacePosition")));
    		    /** 微信头像 */
    		    serviceAmount.setWechatHeadscp(super.objToString(brhMap.get("wechatHeadscp")));
    		    /** 签约标识 0-已签约 1-未签约 */
    		    serviceAmount.setSignIdent(super.objToString(brhMap.get("signIdent")));
    		    /** 网点机构 */
    		    serviceAmount.setOutletsOrg(super.objToString(brhMap.get("outletsOrg")));
    		    /** 法人机构 */
    		    serviceAmount.setArtifOrg(super.objToString(brhMap.get("artifOrg")));
    		    /** 客户经理ID */
    		    serviceAmount.setCustMngId(super.objToString(brhMap.get("custMngId")));
    		    /** 开始时间 */
    		    serviceAmount.setStartTime(super.objToString(brhMap.get("startTime")));
    		    /** 结束时间 */
    		    serviceAmount.setEndTime(super.objToString(brhMap.get("endTime")));
    		    /** 经度 */
    		    serviceAmount.setLongitude(super.objToString(brhMap.get("longitude")));
    		    /** 纬度 */
    		    serviceAmount.setLatitude(super.objToString(brhMap.get("latitude")));
    		    /** 产品ID */
    		    serviceAmount.setProductId(super.objToString(brhMap.get("productId")));
    		    /** 产品类型 */
    		    serviceAmount.setProductType(super.objToString(brhMap.get("productType")));
    		    /** 产品名称 */
    		    serviceAmount.setProductName(super.objToString(brhMap.get("productName")));
    		    /** 产品组 */
    		    serviceAmount.setProductGroup(super.objToString(brhMap.get("productGroup")));
    		    /** 来源渠道 */
    		    serviceAmount.setOriginChannel(super.objToString(brhMap.get("originChannel")));
    		    /** 预留1 */
    		    serviceAmount.setReserve1(super.objToString(brhMap.get("reserve1")));
    		    /** 预留2 */
    		    serviceAmount.setReserve2(super.objToString(brhMap.get("reserve2")));
    		    /** 预留3 */
    		    serviceAmount.setReserve3(super.objToString(brhMap.get("reserve3")));
    		    /** 预留4 */
    		    serviceAmount.setReserve4(super.objToString(brhMap.get("reserve4")));
    		    /** 预留5 */
    		    serviceAmount.setReserve5(super.objToString(brhMap.get("reserve5")));
    		    /** 创建时间 */
    		    serviceAmount.setCreateTime(super.objToString(brhMap.get("createTime")));
    		    /** 创建用户 */
    		    serviceAmount.setCreateUser(super.objToString(brhMap.get("createUser")));

    			batchLst.add(serviceAmount);
    		}
    		int batchCount = super.tblUserPeroftmDataMapper.insertBatchBak(batchLst);
    		logger.info("用户时效数据表数据--重新导入--业务--本次插入--batchCount：" + batchCount);
        }

        FileUtil.pathDelete(unzipFilePath);
     	insertResult = true;
     	logger.info("用户时效数据表数据--重新导入--业务结束");
     	return insertResult;
	}

	/**
     * @数据层-数字转型数据统计表  数据统计
     * @王慧 2023-03-02 初版
	 * @return boolean 数据更新结果
	 * @throws Exception
	 */
	public boolean insertTblNumTransfDataTotal(String totalDate) throws Exception {
        logger.info("数字转型统计表数据--统计业务--开始--totalDate:" + totalDate);
        //step1 根据当前统计日期查询当前日期统计表中是否已有数据，如果有，跳过程序
        Map<String, Object> totalQueryMap = new HashMap<String, Object>();
        totalQueryMap.put("totalDate", totalDate);
        totalQueryMap.put("totalClassify", CommonsConst.TOTAL_CLASSIFY_1001);
        int totalQryNum = this.tblNumTransfDataTotalMapper.selectCountByTotalDate(totalQueryMap);
        if (totalQryNum > 0) {
        	logger.info("数字转型统计表数据--统计业务--当前统计日期：" + totalDate + "，统计表中已存在数据--存在条目数：" + totalQryNum + "，当前日期执行跳过");
        	return true;
        }
        // 数据插入更新结果
        boolean insertResult = false;
        // 数据插入更新条数
        int insertCount = 0;

        List<Map<String, Object>> lstNumTransfDataTotalClueDate = mshopDbaMobileMarketMngSelectInterface.getMarketClueNumTransfTotal(
        		totalDate, "clueDate", null, "wechatAppId0", null, "artifOrg0", "outletsOrg", "marketStaff", "clueType");
        List<Map<String, Object>> lstNumTransfDataTotalFinishDate = mshopDbaMobileMarketMngSelectInterface.getMarketClueNumTransfTotal(
        		totalDate, null, null, "wechatAppId0", null, "artifOrg0", "outletsOrg", "marketStaff", "clueType");
        // step4 判断查询结果list，如果为空，打印日志，当前T日期 无需统计数据，返回true
        if ((lstNumTransfDataTotalClueDate == null || lstNumTransfDataTotalClueDate.size() == 0)
        		&& (lstNumTransfDataTotalFinishDate == null || lstNumTransfDataTotalFinishDate.size() == 0)) {
        	logger.info("数字转型统计表数据--统计业务--lstNumTransfDataTotalClueDate和lstNumTransfDataTotalFinishDate查询结果都为空");
        	return true;
        }

        Map<String, TblNumTransfDataTotal> mpTblNumTransfDataTotal = new HashMap<String, TblNumTransfDataTotal>();
        if (lstNumTransfDataTotalClueDate != null && lstNumTransfDataTotalClueDate.size() > 0) {
            for (Map<String, Object> mpNumTransfDataTotalClueDate : lstNumTransfDataTotalClueDate) {
            	String clueDate = (String) mpNumTransfDataTotalClueDate.get("clueDate");
            	String wechatAppId = (String) mpNumTransfDataTotalClueDate.get("wechatAppId");
            	String artifOrg = (String) mpNumTransfDataTotalClueDate.get("artifOrg");
            	String outletsOrg = (String) mpNumTransfDataTotalClueDate.get("outletsOrg");
            	String marketStaff = (String) mpNumTransfDataTotalClueDate.get("marketStaff");
            	String clueType = (String) mpNumTransfDataTotalClueDate.get("clueType");
            	String clueOriginChannel = (String) mpNumTransfDataTotalClueDate.get("clueOriginChannel");
            	String marketCount = String.valueOf((Long) mpNumTransfDataTotalClueDate.get("marketCount"));

            	String key = super.appendPathRegex("_", clueDate, wechatAppId, artifOrg, outletsOrg, marketStaff, clueType, clueOriginChannel);
            	TblNumTransfDataTotal tblNumTransfDataTotal = null;
            	if (mpTblNumTransfDataTotal.containsKey(key)) {
            		tblNumTransfDataTotal = mpTblNumTransfDataTotal.get(key);
            	} else {
            		tblNumTransfDataTotal = new TblNumTransfDataTotal();
          	        // 统计ID
          	        tblNumTransfDataTotal.setTotalId(super.getKey0_Z(DbTblKeyConst.DB_TBL_KEY_TOTAL_ID, 32));
          	        // 线索处理数
          	        tblNumTransfDataTotal.setDayTotalCount2("0");
          	        // 微信APPID
          	        tblNumTransfDataTotal.setWechatAppId(wechatAppId);
          	        // 统计日期
          	        tblNumTransfDataTotal.setTotalDate(totalDate);
          	        // 统计分类
          	        tblNumTransfDataTotal.setTotalClassify(CommonsConst.TOTAL_CLASSIFY_1001);
          	        // 法人机构
          	        tblNumTransfDataTotal.setArtifOrg(artifOrg);
          	        // 客户经理ID
          	        tblNumTransfDataTotal.setCustMngId(marketStaff);
          	        // 类型ID
          	        tblNumTransfDataTotal.setTypeId(clueType);
          	        // 来源渠道
          	        tblNumTransfDataTotal.setOriginChannel(clueOriginChannel);
          	        // 类型名称
          	        Map<String, Object> mpCodeValueInfo =
          	    		    mshopDbaMobileCommonMngSelectInterface.getCodeValueInfo(CommonsConst.APP_ID_MSHOP, CommonsConst.TYPE_DIFF_1006, clueType);
          	        if (mpCodeValueInfo != null
          	        		&& MessageConst.RETURN_CODE_0.equals(mpCodeValueInfo.get("errorCode"))
          	        		&& mpCodeValueInfo.containsKey("constName")) {
              	        tblNumTransfDataTotal.setTypeName((String) mpCodeValueInfo.get("constName"));
          	        } else {
              	        tblNumTransfDataTotal.setTypeName(clueType);
          	        }
            	}
      	        // 线索产生数
      	        tblNumTransfDataTotal.setDayTotalCount1(marketCount);

      	        mpTblNumTransfDataTotal.put(key, tblNumTransfDataTotal);
            }
        }

        if (lstNumTransfDataTotalFinishDate != null && lstNumTransfDataTotalFinishDate.size() > 0) {
            for (Map<String, Object> mpNumTransfDataTotalFinishDate : lstNumTransfDataTotalFinishDate) {
            	String clueDate = (String) mpNumTransfDataTotalFinishDate.get("clueDate");
            	String wechatAppId = (String) mpNumTransfDataTotalFinishDate.get("wechatAppId");
            	String artifOrg = (String) mpNumTransfDataTotalFinishDate.get("artifOrg");
            	String outletsOrg = (String) mpNumTransfDataTotalFinishDate.get("outletsOrg");
            	String marketStaff = (String) mpNumTransfDataTotalFinishDate.get("marketStaff");
            	String clueType = (String) mpNumTransfDataTotalFinishDate.get("clueType");
            	String clueOriginChannel = (String) mpNumTransfDataTotalFinishDate.get("clueOriginChannel");
            	String marketCount = String.valueOf((Long) mpNumTransfDataTotalFinishDate.get("marketCount"));

            	String key = super.appendPathRegex("_", clueDate, wechatAppId, artifOrg, outletsOrg, marketStaff, clueType, clueOriginChannel);
            	TblNumTransfDataTotal tblNumTransfDataTotal = null;
            	if (mpTblNumTransfDataTotal.containsKey(key)) {
            		tblNumTransfDataTotal = mpTblNumTransfDataTotal.get(key);
            	} else {
            		tblNumTransfDataTotal = new TblNumTransfDataTotal();
          	        // 统计ID
          	        tblNumTransfDataTotal.setTotalId(super.getKey0_Z(DbTblKeyConst.DB_TBL_KEY_TOTAL_ID, 32));
          	        // 线索产生数
          	        tblNumTransfDataTotal.setDayTotalCount1("0");
          	        // 微信APPID
          	        tblNumTransfDataTotal.setWechatAppId(wechatAppId);
          	        // 统计日期
          	        tblNumTransfDataTotal.setTotalDate(totalDate);
          	        // 统计分类
          	        tblNumTransfDataTotal.setTotalClassify(CommonsConst.TOTAL_CLASSIFY_1001);
          	        // 法人机构
          	        tblNumTransfDataTotal.setArtifOrg(artifOrg);
          	        // 客户经理ID
          	        tblNumTransfDataTotal.setCustMngId(marketStaff);
          	        // 类型ID
          	        tblNumTransfDataTotal.setTypeId(clueType);
          	        // 来源渠道
          	        tblNumTransfDataTotal.setOriginChannel(clueOriginChannel);
          	        // 类型名称
          	        Map<String, Object> mpCodeValueInfo =
          	    		    mshopDbaMobileCommonMngSelectInterface.getCodeValueInfo(CommonsConst.APP_ID_MSHOP, CommonsConst.TYPE_DIFF_1006, clueType);
          	        if (mpCodeValueInfo != null
          	        		&& MessageConst.RETURN_CODE_0.equals(mpCodeValueInfo.get("errorCode"))
          	        		&& mpCodeValueInfo.containsKey("constName")) {
              	        tblNumTransfDataTotal.setTypeName((String) mpCodeValueInfo.get("constName"));
          	        } else {
              	        tblNumTransfDataTotal.setTypeName(clueType);
          	        }
            	}
      	        // 线索处理数
      	        tblNumTransfDataTotal.setDayTotalCount2(marketCount);

      	        mpTblNumTransfDataTotal.put(key, tblNumTransfDataTotal);
            }
        }

        if (mpTblNumTransfDataTotal.isEmpty() || mpTblNumTransfDataTotal.size() == 0) {
        	logger.info("数字转型统计表数据--统计业务--统计结果为空");
        	return true;
        }

        List<TblNumTransfDataTotal> lstTblNumTransfDataTotal = mpTblNumTransfDataTotal.values().stream().collect(Collectors.toList());

        if (lstTblNumTransfDataTotal == null || lstTblNumTransfDataTotal.size() == 0) {
        	logger.info("数字转型统计表数据--统计业务--统计List结果为空");
        	return true;
        }

        // step6 插入统计数据 batchInsert
        insertCount = this.insertBatchTblNumTransfDataTotalMapper(lstTblNumTransfDataTotal);
        logger.info("数字转型统计表数据--统计业务--插入统计数据条数--insertCount：" + insertCount);
        if(insertCount > 0) {
        	insertResult = true;
        }
        logger.info("数字转型统计表数据--统计业务--结束--insertResult：" + insertResult);
        return insertResult;
	}

}
