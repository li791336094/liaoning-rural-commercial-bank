package com.cn.lnrcc.mshop.service.comprs.mng;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.dubbo.config.annotation.Reference;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

import com.cn.lnrcc.framework.service.BaseService;
import com.cn.lnrcc.mshop.bean.mobile.ImBranch;
import com.cn.lnrcc.mshop.bean.mobile.ImManager;
import com.cn.lnrcc.mshop.bean.mobile.TblCustRtimeTakenm;
import com.cn.lnrcc.mshop.bean.mobile.TblMarketClueMngWithBLOBs;
import com.cn.lnrcc.mshop.bean.mobile.TblMarketWechatPush;
import com.cn.lnrcc.mshop.bean.mobile.TblWechatAppletUser;
import com.cn.lnrcc.mshop.bean.mobile.TblWechatAppletUserKey;
import com.cn.lnrcc.mshop.common.CommonsConst;
import com.cn.lnrcc.mshop.common.DbTblKeyConst;
import com.cn.lnrcc.mshop.common.MessageConst;
import com.cn.lnrcc.mshop.config.ServiceComprsMngConfig;
import com.cn.lnrcc.mshop.dba.mobile.MshopDbaMobileBuryptDataSelectInterface;
import com.cn.lnrcc.mshop.dba.mobile.MshopDbaMobileCustMngSelectInterface;
import com.cn.lnrcc.mshop.dba.mobile.MshopDbaMobileLiveUpMngTransInterface;
import com.cn.lnrcc.mshop.dba.mobile.MshopDbaMobileMarketMngSelectInterface;
import com.cn.lnrcc.mshop.dba.mobile.MshopDbaMobileMarketMngTransInterface;
import com.cn.lnrcc.mshop.dba.mobile.MshopDbaMobileOrgMngSelectInterface;
import com.cn.lnrcc.mshop.dba.mobile.MshopDbaMobileOutletsMngSelectInterface;
import com.cn.lnrcc.mshop.dock.esb.entity.pms.MshopDockEsbPMSXXXXXXXX01ListRespEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.pms.MshopDockEsbPMSXXXXXXXX01ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.pms.MshopDockEsbPMSXXXXXXXX01RespEntity;
import com.cn.lnrcc.mshop.dock.esb.pms.MshopDockEsbPMSXXXXXXXXInterface;
import com.cn.lnrcc.mshop.dock.inside.directc.open.MshopDockInsideDirectcOpenQueryInterface;
import com.cn.lnrcc.mshop.plug.kafka.MshopPlugKafkaProInterface;
import com.cn.lnrcc.mshop.plug.redis.CacheInterface;
import com.cn.lnrcc.utils.json.JsonUtil;

/**
 * @业务层--金信微金融业务层综合管理服务群通用模块
 * @author 包洪利
 */
@Component
public class MshopComprsMngCommonService extends BaseService {

    private final static Logger logger = LoggerFactory.getLogger(MshopComprsMngCommonService.class);

    /** 业务层--金信微金融业务层综合管理服务群模块配置 */
    @Autowired
    private ServiceComprsMngConfig serviceComprsMngConfig;

	/** Redis缓存操作类 */
	@Reference(timeout = 120000)
	private CacheInterface cacheInterface;

	/** 插件层--金信微金融插件层Kafka队列服务生产者服务接口 */
	@Reference(timeout = 120000)
	private MshopPlugKafkaProInterface mshopPlugKafkaProInterface;

    /** 金信微金融数据层手机端排队管理事务接口 */
    @Reference(timeout = 120000)
    private MshopDbaMobileLiveUpMngTransInterface mshopDbaMobileLiveUpMngTransInterface;

    /** 金信微金融数据层手机端客户管理接口 */
    @Reference(timeout = 120000)
    private MshopDbaMobileCustMngSelectInterface mshopDbaMobileCustMngSelectInterface;

    /** 金信微金融数据层手机端网点管理接口 */
    @Reference(timeout = 120000)
    private MshopDbaMobileOutletsMngSelectInterface mshopDbaMobileOutletsMngSelectInterface;

    /** 金信微金融数据层手机端埋点数据接口 */
    @Reference(timeout = 120000)
    private MshopDbaMobileBuryptDataSelectInterface mshopDbaMobileBuryptDataSelectInterface;

    /** 金信微金融数据层手机端营销管理事务接口 */
    @Reference(timeout = 120000)
    private MshopDbaMobileMarketMngTransInterface mshopDbaMobileMarketMngTransInterface;

    /** 金信微金融--对接服务层--ESB代理--产品营销平台--产品交易统计--服务接口 */
    @Reference(timeout = 120000)
    private MshopDockEsbPMSXXXXXXXXInterface mshopDockEsbPMSXXXXXXXXInterface;
    
    /** 金信微金融数据层手机端营销管理接口 */
    @Reference(timeout = 120000)
    private MshopDbaMobileMarketMngSelectInterface mshopDbaMobileMarketMngSelectInterface;

    /** 金信微金融数据层手机端机构管理接口 */
    @Reference(timeout = 120000)
    private MshopDbaMobileOrgMngSelectInterface mshopDbaMobileOrgMngSelectInterface;
    
    /** 金信微金融--对接服务层--内部直连--开放平台--查询--服务接口 */
    @Reference(timeout = 120000)
    private MshopDockInsideDirectcOpenQueryInterface mshopDockInsideDirectcOpenQueryInterface;
    
    /**
     * @获取营销线索日增统计数据
     * @param mpNumTransfDataTotalSub
     * @param totalCount1
     * @param totalCount2
     * @param dateCount1
     * @param dateCount2
     * @param totalDate
     * @param wechatAppId
     * @param artifOrg
     * @param artifOrg0
     * @param totalIdent
     * @return
     * @throws Exception
     */
    private Map<String, Object> getMarketClueDayAddTotalData(Map<String, Object> mpNumTransfDataTotalSub, BigDecimal totalCount1, BigDecimal totalCount2, 
    		BigDecimal dateCount1, BigDecimal dateCount2, String totalDate, String wechatAppId, String artifOrg, String artifOrg0, String outletsOrg, 
    		String custMngId, String typeName, String totalIdent) throws Exception {

        logger.info("获取数字转型统计信息业务--获取营销线索日增统计数据开始");
		Map<String, Object> mpResp = new HashMap<String, Object>();
    	
		// step2. 查询日增
        List<Map<String, Object>> lstMarketTotalClueDate = mshopDbaMobileMarketMngSelectInterface.getMarketClueNumTransfTotal(
        		totalDate, "clueDate", wechatAppId, "wechatAppId0", artifOrg, artifOrg0, outletsOrg, custMngId, typeName);
        List<Map<String, Object>> lstMarketTotalFinishDate = mshopDbaMobileMarketMngSelectInterface.getMarketClueNumTransfTotal(
        		totalDate, null, wechatAppId, "wechatAppId0", artifOrg, artifOrg0, outletsOrg, custMngId, typeName);

		if (lstMarketTotalClueDate != null && lstMarketTotalClueDate.size() > 0) {
			logger.info("获取数字转型统计信息业务--获取营销线索日增统计数据--线索日增:" + lstMarketTotalClueDate.toString());
			for (Map<String, Object> marketTotalClueDate : lstMarketTotalClueDate) {
				// 识别ID
				String identId = null;
				// 识别名称
				String identName = null;
				if (CommonsConst.TOTAL_IDENT_0.equals(totalIdent)) {
					// 法人机构
					if (super.isNotEmpty(artifOrg)) {
						identId = (String) marketTotalClueDate.get("outletsOrg");
						identName = (String) marketTotalClueDate.get("outletsOrgName");
					} else {
						identId = (String) marketTotalClueDate.get("artifOrg");
						identName = (String) marketTotalClueDate.get("artifOrgName");
					}
				} else if (CommonsConst.TOTAL_IDENT_1.equals(totalIdent)) {
					identId = (String) marketTotalClueDate.get("marketStaff");
					identName = (String) marketTotalClueDate.get("custMngName");
				} else {
					identId = (String) marketTotalClueDate.get("clueTypeName");
					identName = (String) marketTotalClueDate.get("clueTypeName");
				}
				BigDecimal dateCount1BigDecimal = new BigDecimal("0");
				if (super.isNotEmpty(marketTotalClueDate.get("marketCount"))) {
					dateCount1BigDecimal = new BigDecimal((Long) marketTotalClueDate.get("marketCount"));
				}

				totalCount1 = totalCount1.add(dateCount1BigDecimal);
				dateCount1 = dateCount1.add(dateCount1BigDecimal);
				
				if (mpNumTransfDataTotalSub.containsKey(identId)) {
					Map<String, Object> mpNumTransfDataTotalSub0 = (Map<String, Object>) mpNumTransfDataTotalSub.get(identId);
					BigDecimal totalCount1BigDecimal0 = (BigDecimal) mpNumTransfDataTotalSub0.get(CommonsConst.TOTAL_TYPE_KEYT1);
					BigDecimal dateCount1BigDecimal0 = (BigDecimal) mpNumTransfDataTotalSub0.get(CommonsConst.TOTAL_TYPE_KEYD1);
					mpNumTransfDataTotalSub0.put(CommonsConst.TOTAL_TYPE_KEYT1, dateCount1BigDecimal.add(totalCount1BigDecimal0));
					mpNumTransfDataTotalSub0.put(CommonsConst.TOTAL_TYPE_KEYD1, dateCount1BigDecimal.add(dateCount1BigDecimal0));
					mpNumTransfDataTotalSub.put(identId, mpNumTransfDataTotalSub0);
				} else {
					Map<String, Object> mpNumTransfDataTotalSub0 = new HashMap<String, Object>();
					mpNumTransfDataTotalSub0.put(CommonsConst.TOTAL_TYPE_KEYT1, dateCount1BigDecimal);
					mpNumTransfDataTotalSub0.put(CommonsConst.TOTAL_TYPE_KEYT2, new BigDecimal("0"));
					mpNumTransfDataTotalSub0.put(CommonsConst.TOTAL_TYPE_KEYD1, dateCount1BigDecimal);
					mpNumTransfDataTotalSub0.put(CommonsConst.TOTAL_TYPE_KEYD2, new BigDecimal("0"));
					mpNumTransfDataTotalSub0.put(CommonsConst.TOTAL_TYPE_KEYF, identName);
					mpNumTransfDataTotalSub.put(identId, mpNumTransfDataTotalSub0);
				}
			}
		}
		if (lstMarketTotalFinishDate != null && lstMarketTotalFinishDate.size() > 0) {
			logger.info("获取数字转型统计信息业务--获取营销线索日增统计数据--已处理日增:" + lstMarketTotalFinishDate.toString());
			for (Map<String, Object> marketTotalFinishDate : lstMarketTotalFinishDate) {
				// 识别ID
				String identId = null;
				// 识别名称
				String identName = null;
				if (CommonsConst.TOTAL_IDENT_0.equals(totalIdent)) {
					// 法人机构
					if (super.isNotEmpty(artifOrg)) {
						identId = (String) marketTotalFinishDate.get("outletsOrg");
						identName = (String) marketTotalFinishDate.get("outletsOrgName");
					} else {
						identId = (String) marketTotalFinishDate.get("artifOrg");
						identName = (String) marketTotalFinishDate.get("artifOrgName");
					}
				} else if (CommonsConst.TOTAL_IDENT_1.equals(totalIdent)) {
					identId = (String) marketTotalFinishDate.get("marketStaff");
					identName = (String) marketTotalFinishDate.get("custMngName");
				} else {
					identId = (String) marketTotalFinishDate.get("clueTypeName");
					identName = (String) marketTotalFinishDate.get("clueTypeName");
				}
				BigDecimal dateCount2BigDecimal = new BigDecimal("0");
				if (super.isNotEmpty(marketTotalFinishDate.get("marketCount"))) {
					dateCount2BigDecimal = new BigDecimal((Long) marketTotalFinishDate.get("marketCount"));
				}

				totalCount2 = totalCount2.add(dateCount2BigDecimal);
				dateCount2 = dateCount2.add(dateCount2BigDecimal);
				
				if (mpNumTransfDataTotalSub.containsKey(identId)) {
					Map<String, Object> mpNumTransfDataTotalSub0 = (Map<String, Object>) mpNumTransfDataTotalSub.get(identId);
					BigDecimal totalCount2BigDecimal0 = (BigDecimal) mpNumTransfDataTotalSub0.get(CommonsConst.TOTAL_TYPE_KEYT2);
					BigDecimal dateCount2BigDecimal0 = (BigDecimal) mpNumTransfDataTotalSub0.get(CommonsConst.TOTAL_TYPE_KEYD2);
					mpNumTransfDataTotalSub0.put(CommonsConst.TOTAL_TYPE_KEYT2, dateCount2BigDecimal.add(totalCount2BigDecimal0));
					mpNumTransfDataTotalSub0.put(CommonsConst.TOTAL_TYPE_KEYD2, dateCount2BigDecimal.add(dateCount2BigDecimal0));
					mpNumTransfDataTotalSub.put(identId, mpNumTransfDataTotalSub0);
				} else {
					Map<String, Object> mpNumTransfDataTotalSub0 = new HashMap<String, Object>();
					mpNumTransfDataTotalSub0.put(CommonsConst.TOTAL_TYPE_KEYT1, new BigDecimal("0"));
					mpNumTransfDataTotalSub0.put(CommonsConst.TOTAL_TYPE_KEYT2, dateCount2BigDecimal);
					mpNumTransfDataTotalSub0.put(CommonsConst.TOTAL_TYPE_KEYD1, new BigDecimal("0"));
					mpNumTransfDataTotalSub0.put(CommonsConst.TOTAL_TYPE_KEYD2, dateCount2BigDecimal);
					mpNumTransfDataTotalSub0.put(CommonsConst.TOTAL_TYPE_KEYF, identName);
					mpNumTransfDataTotalSub.put(identId, mpNumTransfDataTotalSub0);
				}
			}
		}

		// 总笔数1
		mpResp.put("totalCount1", totalCount1);
		// 总金额2
		mpResp.put("totalCount2", totalCount2);
		// 日笔数1
		mpResp.put("dateCount1", dateCount1);
		// 日金额2
		mpResp.put("dateCount2", dateCount2);
		mpResp.put("mpNumTransfDataTotalSub", mpNumTransfDataTotalSub);
        logger.info("获取数字转型统计信息业务--获取营销线索日增统计数据结束--" + mpResp.toString());
		return mpResp;
    }
    
    /**
     * @获取存款产品日增统计数据
     * @param mpNumTransfDataTotalSub
     * @param totalDate
     * @param artifOrg
     * @param totalIdent
     * @param totalCount1
     * @param totalCount2
     * @param dateCount1
     * @param dateCount2
     * @return
     * @throws Exception
     */
    private Map<String, Object> getDepositProductDayAddTotalData(Map<String, Object> mpNumTransfDataTotalSub, BigDecimal totalCount1, BigDecimal totalCount2, 
    		BigDecimal dateCount1, BigDecimal dateCount2, String totalDate, String artifOrg, String totalIdent) throws Exception {

        logger.info("获取数字转型统计信息业务--获取存款产品日增统计数据开始");
		Map<String, Object> mpResp = new HashMap<String, Object>();
    	
		MshopDockEsbPMSXXXXXXXX01ReqEntity mshopDockEsbPMSXXXXXXXX01ReqEntity = new MshopDockEsbPMSXXXXXXXX01ReqEntity();
		// 统计日期
		mshopDockEsbPMSXXXXXXXX01ReqEntity.setCount_date(totalDate);
		// 交易机构不校验机构
		mshopDockEsbPMSXXXXXXXX01ReqEntity.setHead_sub_branch_code("1019");
		// 法人机构
		if (super.isNotEmpty(artifOrg)) {
			mshopDockEsbPMSXXXXXXXX01ReqEntity.setLegal_code(artifOrg);
		}
		MshopDockEsbPMSXXXXXXXX01RespEntity mshopDockEsbPMSXXXXXXXX01RespEntity = mshopDockEsbPMSXXXXXXXXInterface.call01ToB20021(mshopDockEsbPMSXXXXXXXX01ReqEntity);
		if (mshopDockEsbPMSXXXXXXXX01RespEntity != null) {
			if (MessageConst.ESB_RSP_ST_S.equals(mshopDockEsbPMSXXXXXXXX01RespEntity.getRspSt())) {
				List<MshopDockEsbPMSXXXXXXXX01ListRespEntity> lstMshopDockEsbPMSXXXXXXXX01ListRespEntity = mshopDockEsbPMSXXXXXXXX01RespEntity.getLstMshopDockEsbPMSXXXXXXXX01ListRespEntity();
				if (lstMshopDockEsbPMSXXXXXXXX01ListRespEntity != null && lstMshopDockEsbPMSXXXXXXXX01ListRespEntity.size() > 0) {
					for (MshopDockEsbPMSXXXXXXXX01ListRespEntity mshopDockEsbPMSXXXXXXXX01ListRespEntity : lstMshopDockEsbPMSXXXXXXXX01ListRespEntity) {
						// 识别ID
						String identId = null;
						// 识别名称
						String identName = null;
						if (CommonsConst.TOTAL_IDENT_0.equals(totalIdent)) {
							identId = mshopDockEsbPMSXXXXXXXX01ListRespEntity.getProd_belong_org();
							ImBranch imBranch = mshopDbaMobileOrgMngSelectInterface.selectByPrimaryKeyImBranchMapper(identId);
							if (imBranch != null) {
								identName = imBranch.getBrhShortname();
							} else {
								identName = mshopDockEsbPMSXXXXXXXX01ListRespEntity.getProd_belong_org();
							}
						} else if (CommonsConst.TOTAL_IDENT_1.equals(totalIdent)) {
							identId = mshopDockEsbPMSXXXXXXXX01ListRespEntity.getCust_manager();
							Map<String, Object> mpCustMngInfo = mshopDbaMobileOutletsMngSelectInterface.getFollowCustMngIdByCustMngTellerNo(identId);
							if (MessageConst.RETURN_CODE_0.equals(mpCustMngInfo.get("errorCode")) 
									&& super.isNotEmpty(mpCustMngInfo.get("custName"))) {
								identName = (String) mpCustMngInfo.get("custName");
							} else {
								identName = mshopDockEsbPMSXXXXXXXX01ListRespEntity.getCust_manager();
							}
					        // 返回状态码
						} else {
							identId = mshopDockEsbPMSXXXXXXXX01ListRespEntity.getProd_name();
							identName = mshopDockEsbPMSXXXXXXXX01ListRespEntity.getProd_name();
						}
						BigDecimal dateCount1BigDecimal = new BigDecimal("0");
						if (super.isNotEmpty(mshopDockEsbPMSXXXXXXXX01ListRespEntity.getTotal_count())) {
							dateCount1BigDecimal = new BigDecimal(mshopDockEsbPMSXXXXXXXX01ListRespEntity.getTotal_count());
						}
						BigDecimal dateCount2BigDecimal = new BigDecimal("0");
						if (super.isNotEmpty(mshopDockEsbPMSXXXXXXXX01ListRespEntity.getBalance())) {
							dateCount2BigDecimal = new BigDecimal(mshopDockEsbPMSXXXXXXXX01ListRespEntity.getBalance());
						}

						totalCount1 = totalCount1.add(dateCount1BigDecimal);
						totalCount2 = totalCount2.add(dateCount2BigDecimal);
						dateCount1 = dateCount1.add(dateCount1BigDecimal);
						dateCount2 = dateCount2.add(dateCount2BigDecimal);
						
						if (mpNumTransfDataTotalSub.containsKey(identId)) {
							Map<String, Object> mpNumTransfDataTotalSub0 = (Map<String, Object>) mpNumTransfDataTotalSub.get(identId);
							BigDecimal totalCount1BigDecimal0 = (BigDecimal) mpNumTransfDataTotalSub0.get(CommonsConst.TOTAL_TYPE_KEYT1);
							BigDecimal totalCount2BigDecimal0 = (BigDecimal) mpNumTransfDataTotalSub0.get(CommonsConst.TOTAL_TYPE_KEYT2);
							BigDecimal dateCount1BigDecimal0 = (BigDecimal) mpNumTransfDataTotalSub0.get(CommonsConst.TOTAL_TYPE_KEYD1);
							BigDecimal dateCount2BigDecimal0 = (BigDecimal) mpNumTransfDataTotalSub0.get(CommonsConst.TOTAL_TYPE_KEYD2);
							mpNumTransfDataTotalSub0.put(CommonsConst.TOTAL_TYPE_KEYT1, dateCount1BigDecimal.add(totalCount1BigDecimal0));
							mpNumTransfDataTotalSub0.put(CommonsConst.TOTAL_TYPE_KEYT2, dateCount2BigDecimal.add(totalCount2BigDecimal0));
							mpNumTransfDataTotalSub0.put(CommonsConst.TOTAL_TYPE_KEYD1, dateCount1BigDecimal.add(dateCount1BigDecimal0));
							mpNumTransfDataTotalSub0.put(CommonsConst.TOTAL_TYPE_KEYD2, dateCount2BigDecimal.add(dateCount2BigDecimal0));
							mpNumTransfDataTotalSub.put(identId, mpNumTransfDataTotalSub0);
						} else {
							Map<String, Object> mpNumTransfDataTotalSub0 = new HashMap<String, Object>();
							mpNumTransfDataTotalSub0.put(CommonsConst.TOTAL_TYPE_KEYT1, dateCount1BigDecimal);
							mpNumTransfDataTotalSub0.put(CommonsConst.TOTAL_TYPE_KEYT2, dateCount2BigDecimal);
							mpNumTransfDataTotalSub0.put(CommonsConst.TOTAL_TYPE_KEYD1, dateCount1BigDecimal);
							mpNumTransfDataTotalSub0.put(CommonsConst.TOTAL_TYPE_KEYD2, dateCount2BigDecimal);
							mpNumTransfDataTotalSub0.put(CommonsConst.TOTAL_TYPE_KEYF, identName);
							mpNumTransfDataTotalSub.put(identId, mpNumTransfDataTotalSub0);
						}
					}
				}
			}
		}

		// 总笔数1
		mpResp.put("totalCount1", totalCount1);
		// 总金额2
		mpResp.put("totalCount2", totalCount2);
		// 日笔数1
		mpResp.put("dateCount1", dateCount1);
		// 日金额2
		mpResp.put("dateCount2", dateCount2);
		mpResp.put("mpNumTransfDataTotalSub", mpNumTransfDataTotalSub);
        logger.info("获取数字转型统计信息业务--获取存款产品日增统计数据结束--" + mpResp.toString());
		return mpResp;
    }
    
    /**
     * @根据指定产品获取数字转型统计
     * @param logName
     * @param totalClassify
     * @param startDate
     * @param totalDate
     * @param wechatAppId
     * @param artifOrg
     * @param artifOrg0
     * @param outletsOrg
     * @param custMngId
     * @param typeName
     * @param totalIdent
     * @param totalName
     * @return
     * @throws Exception
     */
    protected List<Map<String, Object>> getNumTransfTotalInfoByProduct(String logName, String totalClassify, String startDate, String totalDate, 
    		String wechatAppId, String artifOrg, String artifOrg0, String outletsOrg, String custMngId, String typeName, String totalIdent, String totalName) throws Exception {

        logger.info("获取数字转型统计信息业务--" + logName + "开始");
		List<Map<String, Object>> lstProductTotal = new ArrayList<Map<String, Object>>();
		Map<String, Object> mpProductTotalTitle = new HashMap<String, Object>();

		if (CommonsConst.TOTAL_CLASSIFY_1001.equals(totalClassify)) {
			mpProductTotalTitle.put(CommonsConst.TOTAL_TYPE_KEYT1, CommonsConst.TOTAL_TYPE_T1);
			mpProductTotalTitle.put(CommonsConst.TOTAL_TYPE_KEYT2, CommonsConst.TOTAL_TYPE_T2);
			mpProductTotalTitle.put(CommonsConst.TOTAL_TYPE_KEYD1, CommonsConst.TOTAL_TYPE_D1);
			mpProductTotalTitle.put(CommonsConst.TOTAL_TYPE_KEYD2, CommonsConst.TOTAL_TYPE_D2);
		} else {
			mpProductTotalTitle.put(CommonsConst.TOTAL_TYPE_KEYT1, CommonsConst.TOTAL_TYPE_T3);
			mpProductTotalTitle.put(CommonsConst.TOTAL_TYPE_KEYT2, CommonsConst.TOTAL_TYPE_T4);
			mpProductTotalTitle.put(CommonsConst.TOTAL_TYPE_KEYD1, CommonsConst.TOTAL_TYPE_D3);
			mpProductTotalTitle.put(CommonsConst.TOTAL_TYPE_KEYD2, CommonsConst.TOTAL_TYPE_D4);
		}
		
		if (CommonsConst.TOTAL_IDENT_0.equals(totalIdent)) {
			mpProductTotalTitle.put(CommonsConst.TOTAL_TYPE_KEYF, CommonsConst.TOTAL_TYPE_F0);
		} else if (CommonsConst.TOTAL_IDENT_1.equals(totalIdent)) {
			mpProductTotalTitle.put(CommonsConst.TOTAL_TYPE_KEYF, CommonsConst.TOTAL_TYPE_F1);
		} else {
			mpProductTotalTitle.put(CommonsConst.TOTAL_TYPE_KEYF, CommonsConst.TOTAL_TYPE_F2);
		}
		lstProductTotal.add(mpProductTotalTitle);
    	Map<String, Object> mpNumTransfDataTotalInfo = mshopDbaMobileBuryptDataSelectInterface.getNumTransfDataTotalInfo(
    			null, wechatAppId, artifOrg, outletsOrg, custMngId, typeName, totalClassify, startDate, totalIdent);
		Map<String, Object> mpNumTransfDataTotal = new HashMap<String, Object>();
		Map<String, Object> mpNumTransfDataTotalSub = new HashMap<String, Object>();
		// 总笔数1
		BigDecimal totalCount1 = new BigDecimal("0");
		// 总金额2
		BigDecimal totalCount2 = new BigDecimal("0");
		// 日笔数1
		BigDecimal dateCount1 = new BigDecimal("0");
		// 日金额2
		BigDecimal dateCount2 = new BigDecimal("0");
    	if (mpNumTransfDataTotalInfo != null && MessageConst.RETURN_CODE_0.equals(mpNumTransfDataTotalInfo.get("errorCode"))) {
	        // 子数字转型统计
    		mpNumTransfDataTotalSub = (Map<String, Object>) mpNumTransfDataTotalInfo.get("subNumTransfTotal");
	        // 统计总数1
    		totalCount1 = (BigDecimal) mpNumTransfDataTotalInfo.get("totalCount1");
	        // 统计总数2
	        totalCount2 = (BigDecimal) mpNumTransfDataTotalInfo.get("totalCount2");
    	}

        logger.info("获取数字转型统计信息业务--" + logName + "--totalCount1:" + totalCount1 + "--totalCount2:" + totalCount2 + "--subTotal:" + mpNumTransfDataTotalSub.toString());

    	Map<String, Object> mpSub = null;
		if (CommonsConst.TOTAL_CLASSIFY_1001.equals(totalClassify)) {
			mpSub = this.getMarketClueDayAddTotalData(mpNumTransfDataTotalSub, totalCount1, totalCount2, dateCount1, dateCount2, totalDate, 
					wechatAppId, artifOrg, artifOrg0, outletsOrg, custMngId, typeName, totalIdent);
		} else if (CommonsConst.TOTAL_CLASSIFY_1002.equals(totalClassify)) {
			mpSub = this.getDepositProductDayAddTotalData(mpNumTransfDataTotalSub, totalCount1, totalCount2, dateCount1, dateCount2, totalDate, artifOrg, totalIdent);
		} else if (CommonsConst.TOTAL_CLASSIFY_1003.equals(totalClassify)) {

		} else if (CommonsConst.TOTAL_CLASSIFY_1004.equals(totalClassify)) {

		} else if (CommonsConst.TOTAL_CLASSIFY_1005.equals(totalClassify)) {
			
		} else {
            logger.info("获取数字转型统计信息业务--" + logName + "--异常类型");
		}
		
		if (mpSub != null && mpSub.size() > 0) {
			mpNumTransfDataTotalSub = (Map<String, Object>) mpSub.get("mpNumTransfDataTotalSub");
			// 总笔数1
			totalCount1 = (BigDecimal) mpSub.get("totalCount1");
			// 总金额2
			totalCount2 = (BigDecimal) mpSub.get("totalCount2");
			// 日笔数1
			dateCount1 = (BigDecimal) mpSub.get("dateCount1");
			// 日金额2
			dateCount2 = (BigDecimal) mpSub.get("dateCount2");
		}
    	
		if (mpNumTransfDataTotalSub != null && mpNumTransfDataTotalSub.size() > 0) {
			List<Map<String, Object>>  lstNumTransfDataTotalSub = new ArrayList<Map<String, Object>>();
			for (String key : mpNumTransfDataTotalSub.keySet()) {
				lstNumTransfDataTotalSub.add((Map<String, Object>) mpNumTransfDataTotalSub.get(key));
			}
			mpNumTransfDataTotal.put("subTotal", lstNumTransfDataTotalSub);
		}
		mpNumTransfDataTotal.put(CommonsConst.TOTAL_TYPE_KEYT1, totalCount1);
		mpNumTransfDataTotal.put(CommonsConst.TOTAL_TYPE_KEYT2, totalCount2);
		mpNumTransfDataTotal.put(CommonsConst.TOTAL_TYPE_KEYD1, dateCount1);
		mpNumTransfDataTotal.put(CommonsConst.TOTAL_TYPE_KEYD2, dateCount2);
		mpNumTransfDataTotal.put(CommonsConst.TOTAL_TYPE_KEYF, totalName);
		lstProductTotal.add(mpNumTransfDataTotal);
        logger.info("获取数字转型统计信息业务--" + logName + "结束--" + lstProductTotal.toString());
        return lstProductTotal;
    }
    
    /**
     * @处理营销线索活跃客户
     * @throws Exception
     */
    protected void handleMarketClueActiveCust(String mchntNo, String wechatAppId, String clueType, String sysIdent, String userId,
    		String artifOrg, String outletsOrg, Map<String, Object> mpClueRule) throws Exception {
        logger.info("处理营销线索活跃客户业务开始--10-活跃客户");

		Map<String, Object> mpActiveCustData = mshopDbaMobileBuryptDataSelectInterface.getActiveCustData(wechatAppId, artifOrg, outletsOrg, mpClueRule);

		if (MessageConst.RETURN_CODE_0.equals(mpActiveCustData.get("errorCode"))
				&& mpActiveCustData.containsKey("custData")) {
	        // 活跃客户数据 
			List<Map<String, Object>> lstCustData = (List<Map<String, Object>>) mpActiveCustData.get("custData");
			if (lstCustData != null && lstCustData.size() > 0) {
		        logger.info("处理营销线索活跃客户业务--该规则下营销线索客户数:" + lstCustData.size());
				for (Map<String, Object> mpActiveCustData0 : lstCustData) {
					String wechatOpenId = (String) mpActiveCustData0.get("wechatOpenId");
					String custMngId = (String) mpActiveCustData0.get("custMngId");
					Map<String, Object> mpActiveCustDataDetails = mshopDbaMobileBuryptDataSelectInterface.getActiveCustDataDetails(
							wechatAppId, wechatOpenId, artifOrg, outletsOrg, custMngId, mpClueRule);
					List<Map<String, Object>> custDataDetails = null;
					if (MessageConst.RETURN_CODE_0.equals(mpActiveCustDataDetails.get("errorCode"))) {
						custDataDetails = (List<Map<String, Object>>) mpActiveCustDataDetails.get("custDataDetails");
					}
			    	// 标记客户营销线索标签
    	    		Map<String, Object> mpMarketClue = this.getMarketClueActiveCustData(mchntNo, clueType, mpActiveCustData0, custDataDetails);

    	    		String originChannel = (String) mpActiveCustData0.get("originChannel");
    	    		String sysIdent0 = sysIdent;
    	    		if (super.isNotEmpty(originChannel)) {
    	    			sysIdent0 = originChannel;
    	    		}
    	    		
			    	// 新增客户营销线索
    	    		TblMarketClueMngWithBLOBs tblMarketClueMngWithBLOBs = mshopDbaMobileMarketMngTransInterface.insertMarketClueData(sysIdent0, clueType, userId, mpMarketClue);
    	    		if (tblMarketClueMngWithBLOBs != null) {
						Map<String, Object> mpMarketCluePush = new HashMap<String, Object>();
						mpMarketCluePush.put("clueId", tblMarketClueMngWithBLOBs.getClueId());
				    	mshopPlugKafkaProInterface.marketCluePush(mpMarketCluePush);
    	    		}
				}
			} else {
		        logger.info("处理营销线索活跃客户业务结束--该线索规则下未发现符合场景的客户数据");
			}
		} else {
	        logger.info("处理营销线索活跃客户业务结束--该线索规则下未发现符合场景的客户数据");
		}
    }
    
    /**
     * @处理营销线索营销产品
     * @throws Exception
     */
    protected void handleMarketClueMarketProduct(String mchntNo, String wechatAppId, String clueType, String sysIdent, String userId,
    		String artifOrg, String outletsOrg, Map<String, Object> mpClueRule) throws Exception {
        logger.info("处理营销线索营销产品业务开始--11-营销产品");

		Map<String, Object> mpActiveCustData = mshopDbaMobileBuryptDataSelectInterface.getCustMarketProductData(wechatAppId, artifOrg, outletsOrg, mpClueRule);

		if (MessageConst.RETURN_CODE_0.equals(mpActiveCustData.get("errorCode"))
				&& mpActiveCustData.containsKey("custData")) {
	        // 活跃客户数据 
			List<Map<String, Object>> lstCustData = (List<Map<String, Object>>) mpActiveCustData.get("custData");
			if (lstCustData != null && lstCustData.size() > 0) {
		        logger.info("处理营销线索营销产品业务--该规则下营销线索客户数:" + lstCustData.size());
				for (Map<String, Object> mpActiveCustData0 : lstCustData) {
					String wechatOpenId = (String) mpActiveCustData0.get("wechatOpenId");
					String custMngId = (String) mpActiveCustData0.get("custMngId");
					Map<String, Object> mpActiveCustDataDetails = mshopDbaMobileBuryptDataSelectInterface.getMarketProductCustDataDetails(
							wechatAppId, wechatOpenId, artifOrg, outletsOrg, custMngId, mpClueRule);
					List<Map<String, Object>> custDataDetails = null;
					if (MessageConst.RETURN_CODE_0.equals(mpActiveCustDataDetails.get("errorCode"))) {
						custDataDetails = (List<Map<String, Object>>) mpActiveCustDataDetails.get("custDataDetails");
					}
			    	// 标记客户营销线索标签
    	    		Map<String, Object> mpMarketClue = this.getMarketProductCustData(mchntNo, clueType, mpActiveCustData0, custDataDetails);
    	    		
    	    		String originChannel = (String) mpActiveCustData0.get("originChannel");
    	    		String sysIdent0 = sysIdent;
    	    		if (super.isNotEmpty(originChannel)) {
    	    			sysIdent0 = originChannel;
    	    		}
			    	
			    	// 新增客户营销线索
    	    		TblMarketClueMngWithBLOBs tblMarketClueMngWithBLOBs = mshopDbaMobileMarketMngTransInterface.insertMarketClueData(sysIdent0, clueType, userId, mpMarketClue);
    	    		if (tblMarketClueMngWithBLOBs != null) {
						Map<String, Object> mpMarketCluePush = new HashMap<String, Object>();
						mpMarketCluePush.put("clueId", tblMarketClueMngWithBLOBs.getClueId());
				    	mshopPlugKafkaProInterface.marketCluePush(mpMarketCluePush);
    	    		}
				}
			} else {
		        logger.info("处理营销线索营销产品业务结束--该线索规则下未发现符合场景的客户数据");
			}
		} else {
	        logger.info("处理营销线索营销产品业务结束--该线索规则下未发现符合场景的客户数据");
		}
    }
    
    /**
     * @校验客户营销信息
     * @param mpCustLabel
     * @return
     * @throws Exception
     */
    protected boolean checkCustMarketInfo(Map<String, Object> mpCustLabel) throws Exception {
    	boolean bl = false;
    	
    	if (mpCustLabel != null) {
    		
    	}
    	
    	bl = true;
    	return bl;
    }
    
    /**
     * @获取营销线索活跃客户数据
     * @param mchntNo
     * @param clueType
     * @param mpActiveCustData
     * @param custDataDetails
     * @return
     * @throws Exception
     */
    protected Map<String, Object> getMarketClueActiveCustData(String mchntNo, String clueType, Map<String, Object> mpActiveCustData,
    		List<Map<String, Object>> custDataDetails) throws Exception {
		Map<String, Object> mpMarketClue = new HashMap<String, Object>();
	    // 微信APPID
		mpMarketClue.put("wechatAppId", mpActiveCustData.get("wechatAppId"));
	    // 微信OPENID
		mpMarketClue.put("wechatOpenId", mpActiveCustData.get("wechatOpenId"));
	    // 微信UNIONID
		mpMarketClue.put("wechatUnionId", mpActiveCustData.get("wechatUniqueIdent"));
	    // 用户类型 0-游客、1-用户、2-签约客户
		String userType = (String) mpActiveCustData.get("userType");
	    // 客户姓名
		String userSname = (String) mpActiveCustData.get("userSname");
		mpMarketClue.put("custSname", userSname);
	    // 手机号
		mpMarketClue.put("phone", mpActiveCustData.get("phone"));
	    // 证件号
		mpMarketClue.put("certNo", mpActiveCustData.get("pidNo"));
		if (!CommonsConst.USER_TYPE_2.equals(userType)) {

    		// 2023-04-19 增加查询客户签约情况  获取返回结果中的certNo 赋值给certNumber
    		Map<String, Object> mpParamSub = new HashMap<String, Object>();
    		// 商户号
    		mpParamSub.put("mchntNo", mchntNo);
    		// 客户唯一标识
    		mpParamSub.put("custTokenId", mpActiveCustData.get("wechatOpenId"));
    		// 调用开放平台--客户签约查询接口，获取信息
    		Map<String, Object> rspMapSub = mshopDockInsideDirectcOpenQueryInterface.customerSignQuery(mpParamSub);
    		if (super.isEmpty(rspMapSub)) {
    		    // 客户姓名
    	    	if (super.isEmpty(userSname)) {
    	    		mpMarketClue.put("custSname", mpActiveCustData.get("userNicknm"));
    	    	}
    		} else {
    		    // 客户姓名
    			mpMarketClue.put("custSname", rspMapSub.get("custName"));
    		    // 手机号
    			mpMarketClue.put("phone", rspMapSub.get("phone"));
    		    // 证件号
    			mpMarketClue.put("certNo", rspMapSub.get("certNo"));
    		}
		}
	    // 网点机构
		mpMarketClue.put("outletsOrg", mpActiveCustData.get("outletsOrg"));
	    // 法人机构
		mpMarketClue.put("artifOrg", mpActiveCustData.get("artifOrg"));
	    // 法人代码
		mpMarketClue.put("artifCode", mpActiveCustData.get("artifCode"));
	    // 客户经理
    	if (super.isNotEmpty(mpActiveCustData.get("custMngId"))) {
    		ImManager imManager = mshopDbaMobileOutletsMngSelectInterface.selectByPrimaryKeyImManagerMapper(new BigDecimal((String) mpActiveCustData.get("custMngId")));
    		if (imManager != null) {
        		mpMarketClue.put("custMng", imManager.getEmpNo());
    		}
    	}
    	// 动态标签
		if (custDataDetails == null || custDataDetails.size() == 0) {
			custDataDetails = new ArrayList<Map<String, Object>>();
		}
		Map<String, Object> custClueTag = new HashMap<String, Object>();
		custClueTag.put("serviceType", "新客");
		// 新客
    	if (mpActiveCustData.get("createTime") != null) {
    		String createTime = (String) mpActiveCustData.get("createTime");
    		if (super.getDate().equals(createTime.substring(0, 8))) {
    			custClueTag.put("productName", "是");
    		} else {
    			custClueTag.put("productName", "否");
    		}
    	} else {
    		custClueTag.put("productName", "否");
    	}
		custDataDetails.add(custClueTag);
		// 活跃度
    	custClueTag = new HashMap<String, Object>();
    	custClueTag.put("serviceType", "活跃度");
		custClueTag.put("visitCount", mpActiveCustData.get("visitCount"));
		custDataDetails.add(custClueTag);
	    // 客户线索标签 业务类型-serviceType, 产品名称productName, 访问量-visitCount
		mpMarketClue.put("custClueTag", JsonUtil.lstMapToJson(custDataDetails));
    	
		return mpMarketClue;
    }
    
    /**
     * @获取营销产品客户数据
     * @param mpActiveCustData
     * @param mpOrgInfo
     * @param mpCustLabel
     * @return
     * @throws Exception
     */
    protected Map<String, Object> getMarketProductCustData(String mchntNo, String clueType, Map<String, Object> mpActiveCustData,
    		List<Map<String, Object>> custDataDetails) throws Exception {
		Map<String, Object> mpMarketClue = new HashMap<String, Object>();
	    // 微信APPID
		mpMarketClue.put("wechatAppId", mpActiveCustData.get("wechatAppId"));
	    // 微信OPENID
		mpMarketClue.put("wechatOpenId", mpActiveCustData.get("wechatOpenId"));
	    // 微信UNIONID
		mpMarketClue.put("wechatUnionId", mpActiveCustData.get("wechatUniqueIdent"));
	    // 用户类型 0-游客、1-用户、2-签约客户
		String userType = (String) mpActiveCustData.get("userType");
	    // 客户姓名
		String userSname = (String) mpActiveCustData.get("userSname");
		mpMarketClue.put("custSname", userSname);
	    // 手机号
		mpMarketClue.put("phone", mpActiveCustData.get("phone"));
	    // 证件号
		mpMarketClue.put("certNo", mpActiveCustData.get("pidNo"));
		if (!CommonsConst.USER_TYPE_2.equals(userType)) {

    		// 2023-04-19 增加查询客户签约情况  获取返回结果中的certNo 赋值给certNumber
    		Map<String, Object> mpParamSub = new HashMap<String, Object>();
    		// 商户号
    		mpParamSub.put("mchntNo", mchntNo);
    		// 客户唯一标识
    		mpParamSub.put("custTokenId", mpActiveCustData.get("wechatOpenId"));
    		// 调用开放平台--客户签约查询接口，获取信息
    		Map<String, Object> rspMapSub = mshopDockInsideDirectcOpenQueryInterface.customerSignQuery(mpParamSub);
    		if (super.isEmpty(rspMapSub)) {
    		    // 客户姓名
    	    	if (super.isEmpty(userSname)) {
    	    		mpMarketClue.put("custSname", mpActiveCustData.get("userNicknm"));
    	    	}
    		} else {
    		    // 客户姓名
    			mpMarketClue.put("custSname", rspMapSub.get("custName"));
    		    // 手机号
    			mpMarketClue.put("phone", rspMapSub.get("phone"));
    		    // 证件号
    			mpMarketClue.put("certNo", rspMapSub.get("certNo"));
    		}
		}
	    // 网点机构
		mpMarketClue.put("outletsOrg", mpActiveCustData.get("outletsOrg"));
	    // 法人机构
		mpMarketClue.put("artifOrg", mpActiveCustData.get("artifOrg"));
	    // 法人代码
		mpMarketClue.put("artifCode", mpActiveCustData.get("artifCode"));
	    // 客户经理
    	if (super.isNotEmpty(mpActiveCustData.get("custMngId"))) {
    		ImManager imManager = mshopDbaMobileOutletsMngSelectInterface.selectByPrimaryKeyImManagerMapper(new BigDecimal((String) mpActiveCustData.get("custMngId")));
    		if (imManager != null) {
        		mpMarketClue.put("custMng", imManager.getEmpNo());
    		}
    	}
    	// 动态标签
		if (custDataDetails == null || custDataDetails.size() == 0) {
			custDataDetails = new ArrayList<Map<String, Object>>();
		}
	    // 客户线索标签 业务类型-serviceType, 产品名称productName, 访问量-visitCount, 时长-timeLen
		mpMarketClue.put("custClueTag", JsonUtil.lstMapToJson(custDataDetails));
    	
		return mpMarketClue;
    }
    
    /**
     * @获取营销线索活跃客户数据
     * @param mpActiveCustData
     * @param mpOrgInfo
     * @param mpCustLabel
     * @return
     * @throws Exception
     */
    protected Map<String, Object> getMarketClueActiveCustData(Map<String, Object> mpActiveCustData,
    		Map<String, Object> mpOrgInfo, Map<String, Object> mpCustLabel) throws Exception {
		Map<String, Object> mpMarketClue = new HashMap<String, Object>();
	    // 微信APPID
		mpMarketClue.put("wechatAppId", mpActiveCustData.get("wechatAppId"));
	    // 微信OPENID
		mpMarketClue.put("wechatOpenId", mpActiveCustData.get("wechatOpenId"));
	    // 微信UNIONID
		mpMarketClue.put("wechatUnionId", mpActiveCustData.get("wechatUniqueIdent"));
	    // 客户姓名
		mpMarketClue.put("custSname", mpActiveCustData.get("custSname"));
	    // 手机号
		mpMarketClue.put("phone", mpActiveCustData.get("phone"));
	    // 证件号
		mpMarketClue.put("certNo", mpActiveCustData.get("pidNo"));
	    // 网点机构
		mpMarketClue.put("outletsOrg", mpActiveCustData.get("outletsOrg"));
	    // 法人机构
		mpMarketClue.put("artifOrg", mpActiveCustData.get("artifOrg"));
	    // 法人代码
		mpMarketClue.put("artifCode", mpActiveCustData.get("artifCode"));
	    // 客户经理
    	if (super.isNotEmpty(mpActiveCustData.get("custMngId"))) {
    		ImManager imManager = mshopDbaMobileOutletsMngSelectInterface.selectByPrimaryKeyImManagerMapper(new BigDecimal((String) mpActiveCustData.get("custMngId")));
    		if (imManager != null) {
        		mpMarketClue.put("custMngId", imManager.getEmpNo());
    		}
    	}

		Map<String, Object> waitHandleTag = new HashMap<String, Object>();
		Map<String, Object> finishHandleTag = new HashMap<String, Object>();
    	if (mpCustLabel != null) {
			List<Map<String, Object>> lstData = (List<Map<String, Object>>) mpCustLabel.get("data");
			
			if (lstData != null && lstData.size() > 0) {
				Map<String, Object> mpMarketClue0 = new HashMap<String, Object>();
				for (Map<String, Object> mpData : lstData) {
					String custstatus = (String) mpData.get("custstatus");
					if (super.isEmpty(mpData.get("custstatus"))) {
						logger.info("获取客户经理营销数据微信推送--客户状态为空--" + mpData.toString());
						continue;
					}
					// 客户状态-00正常客户
					if (!"00".equals(custstatus)) {
						logger.info("获取客户经理营销数据微信推送--客户状态为非正常用客户--" + mpData.toString());
						continue;
					}
					
					// 预留1
					if (super.isEmpty(mpMarketClue.get("custSname"))) {
						if (super.isNotEmpty(mpData.get("custName"))) {
							mpMarketClue.put("custSname", mpData.get("custName"));
						}
					}
					// 所属客户经理
					if (super.isEmpty(mpMarketClue.get("custMngId"))) {
						if (super.isNotEmpty(mpData.get("mgrName"))) {
			        		mpMarketClue.put("custMngId", mpData.get("mgrName"));
						}
					}
					// 所属机构
					if (super.isEmpty(mpMarketClue.get("belongOrg"))) {
						if (super.isNotEmpty(mpData.get("orgName"))) {
			        		mpMarketClue.put("belongOrg", mpData.get("orgName"));
						}
					}
					
					// 开通小程序快捷支付功能
					mpMarketClue0.put("开通小程序快捷支付功能", this.getCrmIdentName(mpMarketClue0.get("开通小程序快捷支付功能"), mpData.get("isJxwjr")));
					// 开通手机银行
					mpMarketClue0.put("开通手机银行", this.getCrmIdentName(mpMarketClue0.get("开通手机银行"), mpData.get("isApp")));
					// 开通网银
					mpMarketClue0.put("开通网银", this.getCrmIdentName(mpMarketClue0.get("开通网银"), mpData.get("isNet")));
					// 开通短信银行
					mpMarketClue0.put("开通短信银行", this.getCrmIdentName(mpMarketClue0.get("开通短信银行"), mpData.get("isMsg")));
					// 开通云闪付
					mpMarketClue0.put("开通云闪付", this.getCrmIdentName(mpMarketClue0.get("开通云闪付"), mpData.get("isCloud")));
					// 支付宝签约
					mpMarketClue0.put("支付宝签约", this.getCrmIdentName(mpMarketClue0.get("支付宝签约"), mpData.get("isAlipay")));
					// 开通微信银行
					mpMarketClue0.put("开通微信银行", this.getCrmIdentName(mpMarketClue0.get("开通微信银行"), mpData.get("isWechat")));
					// 本行借记卡开户
					mpMarketClue0.put("本行借记卡开户", this.getCrmIdentName(mpMarketClue0.get("本行借记卡开户"), mpData.get("isCard")));
					// 开通收单商户
					mpMarketClue0.put("开通收单商户", this.getCrmIdentName(mpMarketClue0.get("开通收单商户"), mpData.get("isCollect")));
				}
				for (String key : mpMarketClue0.keySet()) {
					if ("是".equals(mpMarketClue0.get(key))) {
						finishHandleTag.put(key, "是");
					} else {
		        		waitHandleTag.put(key, "否");
					}
				}
			}
		}

		// 新客
    	if (mpActiveCustData.get("createTime") != null) {
    		String createTime = (String) mpActiveCustData.get("createTime");
    		if (super.getDate().equals(createTime.substring(0, 8))) {
    	    	waitHandleTag.put("新客", "是");
    		} else {
    			finishHandleTag.put("新客", "否");
    		}
    	} else {
    		finishHandleTag.put("新客", "否");
    	}
		// 活跃度
    	waitHandleTag.put("活跃度", mpActiveCustData.get("visitCount"));
	     // 待办理标签
		mpMarketClue.put("waitHandleTag", JsonUtil.mapToJson(waitHandleTag));
	     // 已办理标签
		mpMarketClue.put("finishHandleTag", JsonUtil.mapToJson(finishHandleTag));
    	
		return mpMarketClue;
    }
    
    /**
     * @获取客户经理营销数据微信推送
     * @param marketId
     * @param serviceType
     * @param marketStaff
     * @param newsMouldId
     * @param phone
     * @param certNo
     * @param pushScript
     * @param mpCustMngSigninInfo
     * @param mpCustLabel
     * @return
     * @throws Exception
     */
    protected TblMarketWechatPush getCustMngMarketDataWechatPush(String marketId, String serviceType, 
    		String newsMouldId, String phone, String certNo, String pushScript, 
    		Map<String, Object> mpCustMngSigninInfo, Map<String, Object> mpCustLabel) throws Exception {
		TblMarketWechatPush tblMarketWechatPush = new TblMarketWechatPush();
		// 营销ID
		tblMarketWechatPush.setMarketId(marketId);
		// 业务类型 1001-叫号营销
		tblMarketWechatPush.setServiceType(serviceType);
		// 营销人员
		tblMarketWechatPush.setMarketStaff((String) mpCustMngSigninInfo.get("custMngId"));
		// 营销状态 0-已发送 1-触达客户经理 2-客户经理已处理
		tblMarketWechatPush.setMarketStatus(CommonsConst.MARKET_STATUS_0);
		// 营销信息 填写错误信息
//		tblMarketWechatPush.set
		// 微信APPID
		tblMarketWechatPush.setWechatAppId((String) mpCustMngSigninInfo.get("wechatAppId"));
		// 消息模板ID
		tblMarketWechatPush.setNewsMouldId(newsMouldId);
		// 微信OPENID
		tblMarketWechatPush.setWechatOpenId((String) mpCustMngSigninInfo.get("wechatOpenId"));
		// 手机号
		tblMarketWechatPush.setPhone(phone);
		// 证件号
		tblMarketWechatPush.setCertNo(certNo);
		// 交易日期
		tblMarketWechatPush.setTransDate(super.getDate());
		// 交易时间
		tblMarketWechatPush.setTransTime(super.getHhmmss());
		// 网点机构
		tblMarketWechatPush.setOutletsOrg((String) mpCustMngSigninInfo.get("outletsOrg"));
		// 法人机构
		tblMarketWechatPush.setArtifOrg((String) mpCustMngSigninInfo.get("artifOrg"));
		// 法人代码
		tblMarketWechatPush.setArtifCode((String) mpCustMngSigninInfo.get("artifCode"));
		// 推送话术
		tblMarketWechatPush.setPushScript(pushScript);

    	if (mpCustLabel != null) {
			List<Map<String, Object>> lstData = (List<Map<String, Object>>) mpCustLabel.get("data");
			
			if (lstData != null && lstData.size() > 0) {
				for (Map<String, Object> mpData : lstData) {
					String custstatus = (String) mpData.get("custstatus");
					if (super.isEmpty(mpData.get("custstatus"))) {
						logger.info("获取客户经理营销数据微信推送--客户状态为空--" + mpData.toString());
						continue;
					}
					// 客户状态-00正常客户
					if (!"00".equals(custstatus)) {
						logger.info("获取客户经理营销数据微信推送--客户状态为非正常用客户--" + mpData.toString());
						continue;
					}
					
					// 预留1
					if (super.isEmpty(tblMarketWechatPush.getReserve1())) {
						if (super.isNotEmpty(mpData.get("custName"))) {
							tblMarketWechatPush.setReserve1((String) mpData.get("custName"));
						}
					}
					// 客户等级
					if (super.isEmpty(tblMarketWechatPush.getCustGrade())) {
						if (super.isNotEmpty(mpData.get("custLvl"))) {
							tblMarketWechatPush.setCustGrade((String) mpData.get("custLvl"));
						}
					}
					// 所属客户经理
					if (super.isEmpty(tblMarketWechatPush.getBelongCustMng())) {
						if (super.isNotEmpty(mpData.get("mgrName"))) {
							tblMarketWechatPush.setBelongCustMng((String) mpData.get("mgrName"));
						}
					}
					// 所属机构
					if (super.isEmpty(tblMarketWechatPush.getBelongOrg())) {
						if (super.isNotEmpty(mpData.get("orgName"))) {
							tblMarketWechatPush.setBelongOrg((String) mpData.get("orgName"));
						}
					}
					// 三个月手机银行交易次数
					if (super.isEmpty(tblMarketWechatPush.getThreemsPhoneBankTransCount())) {
						if (super.isNotEmpty(mpData.get("appNum"))) {
							tblMarketWechatPush.setThreemsPhoneBankTransCount(String.valueOf((Double) mpData.get("appNum")));
						}
					} else {
						if (super.isNotEmpty(mpData.get("appNum"))) {
							tblMarketWechatPush.setThreemsPhoneBankTransCount(
									String.valueOf(
											Double.valueOf(tblMarketWechatPush.getThreemsPhoneBankTransCount())
											+ (Double) mpData.get("appNum")));
						}
					}
					// 手机银行一年交易次数
					if (super.isEmpty(tblMarketWechatPush.getPhoneBankYearTransCount())) {
						if (super.isNotEmpty(mpData.get("appNumY"))) {
							tblMarketWechatPush.setPhoneBankYearTransCount(String.valueOf((Double) mpData.get("appNumY")));
						}
					} else {
						if (super.isNotEmpty(mpData.get("appNumY"))) {
							tblMarketWechatPush.setPhoneBankYearTransCount(
									String.valueOf(
											Double.valueOf(tblMarketWechatPush.getPhoneBankYearTransCount())
											+ (Double) mpData.get("appNumY")));
						}
					}
					// 标识存款客户 0-是 1-否
					tblMarketWechatPush.setIdentDepositCust(this.getCrmIdent(tblMarketWechatPush.getIdentDepositCust(), mpData.get("isDep")));
					// 标识贷款客户 0-是 1-否
					tblMarketWechatPush.setIdentLoanCust(this.getCrmIdent(tblMarketWechatPush.getIdentLoanCust(), mpData.get("isLoan")));
					// 标识活期存款 0-是 1-否
					tblMarketWechatPush.setIdentCurrentDeposit(this.getCrmIdent(tblMarketWechatPush.getIdentCurrentDeposit(), mpData.get("isOnlyDep")));
					// 标识代发工资客户 0-是 1-否
					tblMarketWechatPush.setIdentIoboSalaryCust(this.getCrmIdent(tblMarketWechatPush.getIdentIoboSalaryCust(), mpData.get("isAgent")));
					// 标识手机银行 0-是 1-否
					tblMarketWechatPush.setIdentPhoneBank(this.getCrmIdent(tblMarketWechatPush.getIdentPhoneBank(), mpData.get("isApp")));
					// 标识网银 0-是 1-否
					tblMarketWechatPush.setIdentEbank(this.getCrmIdent(tblMarketWechatPush.getIdentEbank(), mpData.get("isNet")));
					// 标识短信 0-是 1-否
					tblMarketWechatPush.setIdentMsg(this.getCrmIdent(tblMarketWechatPush.getIdentMsg(), mpData.get("isMsg")));
					// 标识云闪付 0-是 1-否
					tblMarketWechatPush.setIdentYunshanfu(this.getCrmIdent(tblMarketWechatPush.getIdentYunshanfu(), mpData.get("isCloud")));
					// 标识支付宝 0-是 1-否
					tblMarketWechatPush.setIdentAlipay(this.getCrmIdent(tblMarketWechatPush.getIdentAlipay(), mpData.get("isAlipay")));
					// 标识微信银行 0-是 1-否
					tblMarketWechatPush.setIdentWechatBank(this.getCrmIdent(tblMarketWechatPush.getIdentWechatBank(), mpData.get("isWechat")));
					// 标识抖音快手 0-是 1-否
					tblMarketWechatPush.setIdentDouyinKuaishou(this.getCrmIdent(tblMarketWechatPush.getIdentDouyinKuaishou(), mpData.get("isDyorks")));
					// 标识金信微金融 0-是 1-否
					tblMarketWechatPush.setIdentMshop(this.getCrmIdent(tblMarketWechatPush.getIdentMshop(), mpData.get("isJxwjr")));
					// 标识借记卡 0-是 1-否
					tblMarketWechatPush.setIdentDebitCard(this.getCrmIdent(tblMarketWechatPush.getIdentDebitCard(), mpData.get("isCard")));
					// 标识收单商户 0-是 1-否
					tblMarketWechatPush.setIdentReceiptMchnt(this.getCrmIdent(tblMarketWechatPush.getIdentReceiptMchnt(), mpData.get("isCollect")));
					// 标识购买保险(全省） 0-是 1-否
					tblMarketWechatPush.setIdentBuyInsure(this.getCrmIdent(tblMarketWechatPush.getIdentBuyInsure(), mpData.get("ifBx")));
					// 标识购买贵金属(全省） 0-是 1-否
					tblMarketWechatPush.setIdentBuyNmetal(this.getCrmIdent(tblMarketWechatPush.getIdentBuyNmetal(), mpData.get("ifLngjs")));
					// 标识一个月定期 0-是 1-否
					tblMarketWechatPush.setIdentOnemsRegular(this.getCrmIdent(tblMarketWechatPush.getIdentOnemsRegular(), mpData.get("depDueLm")));
				}
			}
			
		}
    	
//		// 预留2
//		tblMarketWechatPush.set
//		// 预留3
//		tblMarketWechatPush.set
//		// 预留4
//		tblMarketWechatPush.set
//		// 预留5
//		tblMarketWechatPush.set
//		// 预留6
//		tblMarketWechatPush.set
//		// 预留7
//		tblMarketWechatPush.set
//		// 预留8
//		tblMarketWechatPush.set
//		// 预留9
//		tblMarketWechatPush.set
//		// 预留10
//		tblMarketWechatPush.set
		// 创建时间
		tblMarketWechatPush.setCreateTime(super.getDatetime());
		// 创建用户
		tblMarketWechatPush.setCreateUser((String) mpCustMngSigninInfo.get("wechatOpenId"));
		// 更新时间
		tblMarketWechatPush.setUpdateTime(super.getDatetime());
		// 更新用户
		tblMarketWechatPush.setUpdateUser((String) mpCustMngSigninInfo.get("wechatOpenId"));
		return tblMarketWechatPush;
    }

	/**
	 * @向队列客户微信消息推送信息
	 * @param marketId-营销ID-必输
	 * @param appId-小程序appId-必输
	 * @param openId-小程序openId-必输
	 * @param newsMouldId-消息模板ID-必输
	 * @param transTime-交易时间-必输
	 * @param transType-交易类型-必输
	 * @param handleProposal-处理建议-必输
	 * @throws Exception
	 */
    @Async
    protected void towardsQueueCustWechatNewsPushInfo(String marketId, String appId, String openId,
			String newsMouldId, String transTime, String transType, String handleProposal) throws Exception {
    	Map<String, Object> mpParam = new HashMap<String, Object>();
		// 小程序appId
		mpParam.put("appId", appId);
		// 小程序openId
		mpParam.put("openId", openId);
		// 消息模板ID
		mpParam.put("newsMouldId", newsMouldId);
		// 营销ID
		mpParam.put("marketId", marketId);
		// 交易时间
		mpParam.put("transTime", transTime);
		// 交易类型
		mpParam.put("transType", transType);
		// 处理建议
		mpParam.put("handleProposal", handleProposal);
		
		boolean bl = mshopPlugKafkaProInterface.custWechatNewsPush(mpParam);
		if (bl) {
		} else {
			logger.error("向队列客户微信消息推送信息失败--" + mpParam.toString());
		}
	}

	/**
	 * @向队列客户微信消息推送信息
	 * @param appId-小程序appId-必输
	 * @param openId-小程序openId-必输
	 * @param newsMouldId-消息模板ID-必输
	 * @param liveUpNo-排队号-必输
	 * @param curHandleWindow-当前办理窗口-必输
	 * @throws Exception
	 */
    @Async
    protected void towardsQueueCustWechatNewsPushInfo(String appId, String openId,
			String newsMouldId, String liveUpNo, String curHandleWindow) throws Exception {
    	Map<String, Object> mpParam = new HashMap<String, Object>();
		// 小程序appId
		mpParam.put("appId", appId);
		// 小程序openId
		mpParam.put("openId", openId);
		// 消息模板ID
		mpParam.put("newsMouldId", newsMouldId);
		// 排队号
		mpParam.put("liveUpNo", liveUpNo);
		// 当前办理窗口
		mpParam.put("curHandleWindow", curHandleWindow + "号窗口");
		boolean bl = mshopPlugKafkaProInterface.custWechatNewsPush(mpParam);
		if (bl) {
		} else {
			logger.error("向队列客户微信消息推送信息失败--" + mpParam.toString());
		}
	}

	/**
	 * @向队列电视APP消息推送信息
	 * @param orgNo-机构号-必输
	 * @param liveUpNo-排队号-必输
	 * @param queuenmCheckc-队列号校验码-必输
	 * @param serviceName-业务名称
	 * @param curHandleWindow-当前办理窗口-必输
	 * @param waitNemop-等待人数
	 * @param custSname-客户姓名
	 * @throws Exception
	 */
    @Async
    protected void towardsQueueTvAppNewsPushInfo(String orgNo, String liveUpNo, String queuenmCheckc,
			String serviceName, String curHandleWindow, String waitNemop, String custSname) throws Exception {
		Map<String, Object> mpParam = new HashMap<String, Object>();
		// 机构号
		mpParam.put("orgNo", orgNo);
		// 排队号
		mpParam.put("liveUpNo", liveUpNo);
		// 队列号校验码
		mpParam.put("queuenmCheckc", queuenmCheckc);
		// 业务名称
		mpParam.put("serviceName", serviceName);
		// 当前办理窗口
		mpParam.put("curHandleWindow", curHandleWindow);
		// 等待人数
		mpParam.put("waitNemop", waitNemop);
		// 客户姓名
		mpParam.put("custSname", custSname);
		boolean bl = mshopPlugKafkaProInterface.tvAppNewsPush(mpParam);
		if (bl) {
		} else {
			logger.error("向队列电视APP消息推送信息失败--" + mpParam.toString());
		}
	}

	/**
	 * @向队列客户微信银行推送
	 * @param orgNo-机构号-必输
	 * @param phone-手机号-必输
	 * @param liveUpNo-排队号-必输
	 * @param queuenmCheckc-队列号校验码-必输
	 * @param curHandleWindow-当前办理窗口-必输
	 * @param waitNemop-等待人数
	 * @param takenmTime-取号时间
	 * @throws Exception
	 */
    @Async
    protected void towardsQueueCustWechatBankPush(String orgNo, String phone, String liveUpNo, String queuenmCheckc,
			String curHandleWindow, String waitNemop, String takenmTime) throws Exception {
		Map<String, Object> mpParam = new HashMap<String, Object>();
		// 机构号
		mpParam.put("orgNo", orgNo);
		// 手机号
		mpParam.put("phone", phone);
		// 排队号
		mpParam.put("liveUpNo", liveUpNo);
		// 队列号校验码
		mpParam.put("queuenmCheckc", queuenmCheckc);
		// 当前办理窗口
		mpParam.put("curHandleWindow", curHandleWindow);
		// 等待人数
		mpParam.put("waitNemop", waitNemop);
		// 取号时间
		mpParam.put("takenmTime", takenmTime);
		boolean bl = mshopPlugKafkaProInterface.custWechatBankPush(mpParam);
		if (bl) {
		} else {
			logger.error("向队列客户微信银行推送失败--" + mpParam.toString());
		}
	}

	/**
	 * @增加收集营销数据队列
	 * @param serviceType-业务类型-必输
	 * @param newsMouldId-消息模板ID-必输
	 * @param outletsOrg-网点机构-必输
	 * @param liveUpNo-排队号
	 * @param phone-手机号
	 * @param certNo-证件号
	 * @throws Exception
	 */
    @Async
    protected void increaseCollectMarketDataQueue(String serviceType, String newsMouldId,
    		String outletsOrg, String liveUpNo, String phone, String certNo) throws Exception {
    	logger.info("增加收集营销数据队列业务开始");
		Map<String, Object> mpParam = new HashMap<String, Object>();
		// 业务类型
		mpParam.put("serviceType", serviceType);
		// 消息模板ID
		mpParam.put("newsMouldId", newsMouldId);
		// 网点机构
		mpParam.put("outletsOrg", outletsOrg);
		// 推送话术
		String pushScript = super.replaceParam(CommonsConst.MARKET_SCRIPT_AGGR.get(CommonsConst.MARKET_SERVICE_TYPE_1001), liveUpNo);
		mpParam.put("pushScript", pushScript);
		// 手机号
		mpParam.put("phone", phone);
		// 证件号
		mpParam.put("certNo", certNo);
		boolean bl = mshopPlugKafkaProInterface.collectMarketData(mpParam);
		if (bl) {
		} else {
			logger.error("增加收集营销数据队列失败--" + mpParam.toString());
		}
 	}

	/**
	 * @增加微信客户信息维护队列
	 * @param custOriginChannel-客户来源渠道-必输
	 * @param wechatAppId-微信APPID-必输
	 * @param wechatOpenId-微信OPENID-必输
	 * @param wechatNo-微信号
	 * @param wechatUniqueIdent-微信唯一标识客户在微信平台的唯一标识
	 * @param wechatUserId-微信用户ID
	 * @param userSname-用户姓名
	 * @param phone-手机号
	 * @param pidNo-身份证号
	 * @param custCardNo-客户卡号
	 * @param userSex-微信APPID
	 * @param belongOrgNo-微信APPID
	 * @param lateOutletsOrg-最近网点机构
	 * @param lateArtifOrg-最近法人机构
	 * @param lateLongitude-最近经度
	 * @param lateLatitude-最近纬度
	 * @param belongCustMng-所属客户经理
	 * @param lateClientIp-最近客户端IP
	 * @param userType-用户类型
	 * @throws Exception
	 */
    @Async
    protected void increaseWechatCustInfoDefendQueue(String custOriginChannel, String wechatAppId, String wechatOpenId,
    		String wechatNo, String wechatUniqueIdent, String wechatUserId, String userSname, String phone, String signPhone, String pidNo, 
			String custCardNo, String userSex, String lateOutletsOrg, String lateArtifOrg, String lateLongitude, String lateLatitude,
			String belongCustMng, String lateClientIp, String userType) throws Exception {
    	logger.info("增加微信客户信息维护队列业务开始");
		Map<String, Object> mpParam = new HashMap<String, Object>();
		// 客户来源渠道
		mpParam.put("custOriginChannel", custOriginChannel);
		// 微信APPID
		mpParam.put("wechatAppId", wechatAppId);
		// 微信OPENID
		mpParam.put("wechatOpenId", wechatOpenId);
		// 微信号
		mpParam.put("wechatNo", wechatNo);
		// 微信唯一标识客户在微信平台的唯一标识
		mpParam.put("wechatUniqueIdent", wechatUniqueIdent);
		// 微信用户ID
		mpParam.put("wechatUserId", wechatUserId);
		// 用户姓名
		mpParam.put("userSname", userSname);
		// 手机号
		mpParam.put("phone", phone);
		// 签约手机号
		mpParam.put("signPhone", signPhone);
		// 身份证号
		mpParam.put("pidNo", pidNo);
		// 客户卡号
		mpParam.put("custCardNo", custCardNo);
		// 用户性别
		mpParam.put("userSex", userSex);
		// 最近网点机构
		mpParam.put("lateOutletsOrg", lateOutletsOrg);
		// 最近法人机构
		mpParam.put("lateArtifOrg", lateArtifOrg);
		// 最近经度
		mpParam.put("lateLongitude", lateLongitude);
		// 最近纬度
		mpParam.put("lateLatitude", lateLatitude);
		// 所属客户经理
		mpParam.put("belongCustMng", belongCustMng);
		// 最近客户端IP
		mpParam.put("lateClientIp", lateClientIp);
		// 用户类型
		mpParam.put("userType", userType);
		boolean bl = mshopPlugKafkaProInterface.wechatCustInfoDefend(mpParam);
		if (bl) {
		} else {
			logger.error("增加微信客户信息维护队列失败--" + mpParam.toString());
		}
 	}

    /**
     * @增加排队取号信息
     * @param wechatAppId 微信APPID
     * @param wechatOpenId 微信OPENID
     * @param orgNo 机构号
     * @param phone 手机号
     * @param serviceId 业务ID
     * @param subsChagenoIdent 预约换号标识
     * @param subsNo 预约号
     * @param deviceNum 设备编号
     * @param custName 客户名称
     * @param certNumber 设备编号
     * @param takenmChannel 取号渠道 0-客户 1-客户经理
     * @return 实时取号ID
     * @throws Exception
     */
    protected String increaseLiveUpTakenmInfo(String wechatAppId, String wechatOpenId, String orgNo, String phone, String serviceId, 
    		String subsChagenoIdent, String subsNo, String deviceNum, String custName, String certNumber, String takenmChannel) throws Exception {
        logger.info("增加排队取号信息业务开始");
    	
    	TblCustRtimeTakenm tblCustRtimeTakenm = new TblCustRtimeTakenm();
    	// 实时取号ID
    	String rtimeTakenmId = super.getKey0_Z(DbTblKeyConst.DB_TBL_KEY_RTIME_TAKENM_ID, 32);
    	tblCustRtimeTakenm.setRtimeTakenmId(rtimeTakenmId);
    	// 微信APPID
    	tblCustRtimeTakenm.setWechatAppId(wechatAppId);
    	// 微信OPENID
    	tblCustRtimeTakenm.setWechatOpenId(wechatOpenId);
    	// 机构号
    	tblCustRtimeTakenm.setOrgNo(orgNo);
    	// 手机号
    	tblCustRtimeTakenm.setPhone(phone);
    	// 取号日期yyyyMMdd
    	tblCustRtimeTakenm.setTakenmDate(super.getDate());
    	// 排队状态 0-取号中 1-等候中 2-正在办理业务 3-业务已办理
    	tblCustRtimeTakenm.setLiveupStatus(CommonsConst.LIVEUP_STATUS_0);
    	// 业务ID BS7391-个人业务;BS7392-对公业务
    	tblCustRtimeTakenm.setServiceId(serviceId);
    	// 预约换号标识 0或空-不是 1-是
    	tblCustRtimeTakenm.setSubsChagenoIdent(subsChagenoIdent);
    	// 预约号
    	tblCustRtimeTakenm.setSubsNo(subsNo);
    	// 设备编号
    	tblCustRtimeTakenm.setDeviceNum(deviceNum);
    	// 客户姓名
    	tblCustRtimeTakenm.setReserve1(custName);
    	// 身份证号
    	tblCustRtimeTakenm.setReserve2(certNumber);
    	// 取号渠道 0-客户 1-客户经理
    	tblCustRtimeTakenm.setReserve3(takenmChannel);
        // 创建时间
    	tblCustRtimeTakenm.setCreateUser(wechatOpenId);
        // 创建用户
    	tblCustRtimeTakenm.setCreateTime(super.getDatetime());
        // 1-是、2-否(或空)逻辑删除标识
        tblCustRtimeTakenm.setDelIdent(CommonsConst.DEL_IDENT_2);
        // 更新时间
        tblCustRtimeTakenm.setUpdateUser(wechatOpenId);
        // 更新用户
        tblCustRtimeTakenm.setUpdateTime(super.getDatetime());
    	int count = mshopDbaMobileLiveUpMngTransInterface.insertSelectiveTblCustRtimeTakenmMapper(tblCustRtimeTakenm);
    	if (count == 0) {
            logger.info("增加排队取号信息业务--增加异常--" + rtimeTakenmId + "-" + wechatOpenId + "-" + orgNo + "-" + phone);
    		return "";
    	}
        logger.info("增加排队取号信息业务结束");
    	return rtimeTakenmId;
    }

    /**
     * @维护排队取号信息
     * @param rtimeTakenmId 实时取号ID
     * @param wechatOpenId 微信OPENID
     * @param liveupNo 排队号
     * @param queuenmCheckc 队列号校验码
     * @param takenmTime 取号时间HHmmss
     * @param serviceId 业务ID
     * @param serviceName 业务名称
     * @param canHandleWindow 可办理窗口
     * @param waitNemop 等待人数
     * @param outletsTotalWaitNemop 网点总等待人数
     * @return 实时取号ID
     * @throws Exception
     */
    protected String defendLiveUpTakenmInfo(String rtimeTakenmId, String wechatOpenId, String liveupNo, String queuenmCheckc, String takenmTime, 
    		String serviceId, String serviceName, String canHandleWindow, String waitNemop, String outletsTotalWaitNemop) throws Exception {
        logger.info("维护排队取号信息业务开始");
    	
    	TblCustRtimeTakenm tblCustRtimeTakenm = new TblCustRtimeTakenm();
    	// 实时取号ID
    	tblCustRtimeTakenm.setRtimeTakenmId(rtimeTakenmId);
    	
    	// 排队号
    	tblCustRtimeTakenm.setLiveupNo(liveupNo);
    	// 队列号校验码
    	tblCustRtimeTakenm.setQueuenmCheckc(queuenmCheckc);
    	// 取号时间HHmmss
    	tblCustRtimeTakenm.setTakenmTime(takenmTime);
    	// 业务ID BS7391-个人业务;BS7392-对公业务
    	tblCustRtimeTakenm.setServiceId(serviceId);
    	// 业务名称
    	tblCustRtimeTakenm.setServiceName(serviceName);
    	// 可办理窗口
    	tblCustRtimeTakenm.setCanHandleWindow(canHandleWindow);
    	// 等待人数
    	tblCustRtimeTakenm.setWaitNemop(waitNemop);
    	// 网点总等待人数
    	tblCustRtimeTakenm.setOutletsTotalWaitNemop(outletsTotalWaitNemop);

    	// 排队状态 0-取号中 1-等候中 2-正在办理业务 3-业务已办理
    	tblCustRtimeTakenm.setLiveupStatus(CommonsConst.LIVEUP_STATUS_1);
        // 更新时间
        tblCustRtimeTakenm.setUpdateUser(wechatOpenId);
        // 更新用户
        tblCustRtimeTakenm.setUpdateTime(super.getDatetime());
    	int count = mshopDbaMobileLiveUpMngTransInterface.updateByPrimaryKeySelectiveTblCustRtimeTakenmMapper(tblCustRtimeTakenm);
    	if (count == 0) {
            logger.info("维护排队取号信息业务--维护异常--" + rtimeTakenmId + "-" + wechatOpenId + "-" + liveupNo + "-" + queuenmCheckc);
    		return "";
    	}
        logger.info("维护排队取号信息业务结束");
    	return rtimeTakenmId;
    }

    /**
     * @实时维护排队取号信息
     * @param rtimeTakenmId 实时取号ID
     * @param wechatOpenId 微信OPENID
     * @param waitNemop 等待人数
     * @param curHandleWindow 当前办理窗口
     * @param liveupStatus 排队状态 0-取号中 1-等候中 2-正在办理业务 3-业务已办理
     * @return 实时取号ID
     * @throws Exception
     */
    protected String rtimeDefendLiveUpTakenmInfo(String rtimeTakenmId, String wechatOpenId, 
    		String waitNemop, String curHandleWindow, String liveupStatus) throws Exception {
        logger.info("实时维护排队取号信息业务开始");
    	
    	TblCustRtimeTakenm tblCustRtimeTakenm = new TblCustRtimeTakenm();
    	// 实时取号ID
    	tblCustRtimeTakenm.setRtimeTakenmId(rtimeTakenmId);
    	
    	// 等待人数
    	tblCustRtimeTakenm.setWaitNemop(waitNemop);
    	// 当前办理窗口
    	tblCustRtimeTakenm.setCurHandleWindow(curHandleWindow);

    	// 排队状态 0-取号中 1-等候中 2-正在办理业务 3-业务已办理
    	tblCustRtimeTakenm.setLiveupStatus(liveupStatus);
    	
        // 更新时间
        tblCustRtimeTakenm.setUpdateUser(wechatOpenId);
        // 更新用户
        tblCustRtimeTakenm.setUpdateTime(super.getDatetime());
    	int count = mshopDbaMobileLiveUpMngTransInterface.updateByPrimaryKeySelectiveTblCustRtimeTakenmMapper(tblCustRtimeTakenm);
    	if (count == 0) {
            logger.info("实时维护排队取号信息业务--维护异常--" + rtimeTakenmId + "-" + wechatOpenId);
    		return "";
    	}
        logger.info("实时维护排队取号信息业务结束");
    	return rtimeTakenmId;
    }
    
    /**
     * @获取CRM标签 0-是 1-否  当原值为空或0时，不用更新；值不为空时需要更新；
     * @param oriValue 原值
     * @param value 值
     * @return
     * @throws Exception
     */
    protected String getCrmIdent(String oriValue, Object value) throws Exception {
		if (super.isEmpty(oriValue)
				|| CommonsConst.IDENT_1.equals(oriValue)) {
			if (super.isNotEmpty(value)) {
				return (String) value;
			}
		}
		return oriValue;
    }
    
    /**
     * @获取CRM标签 0-是 1-否  当原值为空或0时，不用更新；值不为空时需要更新；
     * @param oriValue 原值
     * @param value 值
     * @return
     * @throws Exception
     */
    protected Object getCrmIdentName(Object oriValue, Object value) throws Exception {
		if (super.isEmpty(oriValue)
				|| "否".equals(oriValue)) {
			if ("0".equals(value)) {
				return "是";
			} else {
				return "否";
			}
		}
		return oriValue;
    }
}
