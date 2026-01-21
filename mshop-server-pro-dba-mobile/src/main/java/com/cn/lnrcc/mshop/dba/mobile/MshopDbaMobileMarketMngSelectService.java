package com.cn.lnrcc.mshop.dba.mobile;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.ArrayList;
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

import com.cn.lnrcc.mshop.bean.mobile.ImManager;
import com.cn.lnrcc.mshop.bean.mobile.TblMarketClueMng;
import com.cn.lnrcc.mshop.bean.mobile.TblMarketClueMngWithBLOBs;
import com.cn.lnrcc.mshop.bean.mobile.TblMarketClueRuleWithBLOBs;
import com.cn.lnrcc.mshop.bean.mobile.TblMarketWechatPush;
import com.cn.lnrcc.mshop.common.CommonsConst;
import com.cn.lnrcc.mshop.common.MessageConst;
import com.cn.lnrcc.mshop.config.DbaMobileConfig;
import com.cn.lnrcc.mshop.dba.mobile.base.MshopDbaMobileMarketMngSelectBaseService;
import com.cn.lnrcc.mshop.dba.mobile.base.MshopDbaMobileOutletsMngSelectBaseInterface;
import com.cn.lnrcc.mshop.plug.redis.CacheInterface;
import com.cn.lnrcc.utils.file.FileUtil;
import com.cn.lnrcc.utils.json.JsonUtil;
import com.cn.lnrcc.utils.zip.ZipUtil;

/**
 * @金信微金融数据层手机端营销管理业务层
 * @author 包洪利
 */
@Service(interfaceClass = MshopDbaMobileMarketMngSelectInterface.class, timeout = 120000)
@Component
public class MshopDbaMobileMarketMngSelectService extends MshopDbaMobileMarketMngSelectBaseService implements MshopDbaMobileMarketMngSelectInterface {

    private final static Logger logger = LoggerFactory.getLogger(MshopDbaMobileMarketMngSelectService.class);

    /** 数据层--mshop数据层手机端服务群配置 */
    @Autowired
    private DbaMobileConfig dbaMobileConfig;

    /** Redis缓存服务 */
    @Reference(timeout = 120000)
    private CacheInterface cacheInterface;
    
    /** 金信微金融数据层手机端通用管理接口 */
    @Reference(timeout = 120000)
    private MshopDbaMobileCommonMngSelectInterface mshopDbaMobileCommonMngSelectInterface;

    /** 金信微金融数据层手机端网点管理接口 */
    @Reference(timeout = 120000)
    private MshopDbaMobileOutletsMngSelectInterface mshopDbaMobileOutletsMngSelectInterface;

    /** 金信微金融数据层手机端机构管理接口 */
    @Reference(timeout = 120000)
    private MshopDbaMobileOrgMngSelectInterface mshopDbaMobileOrgMngSelectInterface;

	/**
	 * @客户经理获取客户营销信息
	 * @param marketStaff 营销人员
	 * @return
	 * @throws Exception
	 */
	public Map<String, Object> getCustMarketInfo(String marketStaff) throws Exception {

        logger.info("客户经理获取客户营销信息业务开始--marketStaff:" + marketStaff);
		Map<String, Object> mpResp = new HashMap<String, Object>();
		Map<String, Object> queryMap = new HashMap<String, Object>();
		queryMap.put("marketStaff", marketStaff);
		queryMap.put("transDate", super.getDate());
		List<Map<String, Object>> lstCustMarketInfo = super.tblMarketWechatPushMapper.selectCustMarketInfoByCustMngNo(queryMap);
		if (lstCustMarketInfo != null && lstCustMarketInfo.size() > 0) {
			logger.info("客户经理获取客户营销信息--" + lstCustMarketInfo.toString());
	        // 客户营销列表
	        mpResp.put("custMarketList", lstCustMarketInfo);
		}

        // 返回状态码
        mpResp.put("errorCode", MessageConst.RETURN_CODE_0);
        // 业务状态码
        mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000000001);
        logger.info("客户经理获取客户营销信息业务结束");
        return mpResp;
	}
	
	/**
	 * 备份-营销微信推送统计表数据备份
	 * @author jiang66
	 * @version v1.0 2022-09-02
	 * @param visitDate 要备份的数据日期
	 * @param bakCount 一次备份条目数
	 * @return
	 * @throws Exception
	 */
	public boolean  backUpWechatPushData(String transDate, int bakCount) throws Exception{
		logger.info("营销微信推送统计表数据--备份--业务开始--transDate：" + transDate);
		// 数据备份结果
        boolean backUpResult = false;
        // 数据备份-根目录 mshop/appuser/backup
        String rootFilePath = dbaMobileConfig.getDatabackupFilePath();
        // 本次数据备份文件目录：根目录+/20220823/visit
        String visitFilePath = rootFilePath + "/" + transDate + "/" + "push";
        // 备份文件前缀--prefix
        String visitFilePrefix = "TBL_MARKET_WECHAT_PUSH_BACK_UP_";		
        // step1 如果mshop/appuser/backup/20220823目录下，TBL_MARKET_WECHAT_PUSH_BACK_UP_20220823_OK.txt文件存在，当前备份任务跳过
        String okFileName = visitFilePrefix + transDate + "_OK.txt";
        // visitDate备份日期的ok文件路径
        String okFilePath = rootFilePath + "/" + transDate;
        String okFilePathName = okFilePath + "/" + okFileName;
        if(FileUtil.fileExists(okFilePathName)) {
        	logger.warn("营销微信推送统计表数据--备份--业务--" + okFilePathName + "已存在，当前备份任务跳过");
        	return true;
        }
        // 循环条件
        boolean continueSearch = true;
        // 开始行 （包含当前行）
        int startCount = 0;
        // 文件数
        int fileNum = 1;
        Map<String, Object> queryMap = new HashMap<String, Object>();
        queryMap.put("transDate", transDate);
        queryMap.put("bakCount", bakCount);
        while(continueSearch) {
        	queryMap.put("startCount", startCount);
            // step2 根据transDate startCount returnCount 查询数据【orderby totalId】
        	List<TblMarketWechatPush> pushLst = super.tblMarketWechatPushMapper.selectBackUpByRow(queryMap);
            // step3 判断查询返回lst是否为空，如果为空，打印日志，返回true
        	if(pushLst.size() < 1) {
        		// 不在继续查询
        		continueSearch = false;
        		logger.warn("营销微信推送统计表数据--备份--业务--" + pushLst + "查询返回为空，循环结束");
        		break;
        	}
        	// step4 循环lst，转为json格式，存入待写lstBrhInfo中
        	//写入txt文档的每一行数据的list集合
    		List<String> writeLstBrhInfo = new ArrayList<String>();
        	for(TblMarketWechatPush pushAmount : pushLst) {
        		String writeBrhInfo = JsonUtil.beanToJson(pushAmount);
        		writeLstBrhInfo.add(writeBrhInfo);
        	}
            // step5 写入文件  文件名称：【表名+日期+序号】
        	String strPathName = visitFilePath + "/" + visitFilePrefix + transDate + "_" + fileNum + ".txt";
        	FileUtil.fileWrite(strPathName, writeLstBrhInfo);
        	startCount = bakCount * fileNum;
        	fileNum = fileNum + 1;
        }
        // step7 生成ok文件 文件名称：【表名+日期+ok】
		FileUtil.fileCreate(okFilePath, okFilePathName);
        // step8 生成压缩文件  文件名称：【表名+ 日期】
		String zipFilePath = okFilePath;
		String zipFilePathName = zipFilePath + "/" + visitFilePrefix + transDate + ".zip";
		String filePathName = visitFilePath;
		boolean zipResult = ZipUtil.zipFile(filePathName, zipFilePathName, "");
		logger.info("营销微信推送统计表数据--备份--业务--压缩文件--压缩结果zipResult：" + zipResult);
		if(zipResult) {
			// 备份成功后删除文件
			FileUtil.pathDelete(visitFilePath);
			// step9 备份成功
			backUpResult = true;
		}
        logger.info("营销微信推送统计表数据--备份--业务结束--");
		return backUpResult;
	}

	/**
	 * @获取营销微信推送统计信息
	 * @param totalDate 统计日期
	 * @param wechatAppId 微信小程序ID
	 * @param artifOrg 法人机构
	 * @param outletsOrg 网点机构
	 * @param custMngId 客户经理ID--MARKET_STAFF
	 * @return
	 * @throws Exception
	 */
	public Map<String, Object> getWechatPushTotalInfo(String totalDate, String wechatAppId, String artifOrg, String outletsOrg, String custMngId) throws Exception {
        logger.info("获取营销微信推送统计信息--开始--totalDate:" + totalDate + "--wechatAppId:" + wechatAppId + "--artifOrg:" + artifOrg + "--outletsOrg:" + outletsOrg + "--custMngId:" + custMngId);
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
			// 根据客户经理编号，查询到工号，工号作为营销人员存储的
			// 如果客户经理编号不为空
			if (super.isNotEmpty(custMngId)) {
				BigDecimal managerId = new BigDecimal(custMngId);
				ImManager imManager = mshopDbaMobileOutletsMngSelectInterface.selectByPrimaryKeyImManagerMapper(managerId);
				if(super.isEmpty(imManager)) {
					// 返回状态码
			        mpResp.put("errorCode", MessageConst.RETURN_CODE_1);
			        // 业务状态码
			        mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000000003);
			        logger.info("获取用户访问统计信息业务--结束--" + MessageConst.RETURN_MSG_2000000003);
			        return mpResp;
				}
				String marketStaff = imManager.getEmpNo();
				if (super.isEmpty(marketStaff)) {
					// 返回状态码
			        mpResp.put("errorCode", MessageConst.RETURN_CODE_1);
			        // 业务状态码
			        mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000000003);
			        logger.info("获取用户访问统计信息业务--结束--" + MessageConst.RETURN_MSG_2000000003);
			        return mpResp;
				}
				logger.info("获取营销微信推送统计信息--marketStaff:" + marketStaff);
				queryMap.put("marketStaff", marketStaff);
			}
			
			// step1. 统计表查询总数【根据业务类型分组】
			List<Map<String, Object>> wechatPushLst = super.tblMarketWechatPushTotalMapper.selectWechatPushTotalByGroupCondit(queryMap);
			// 统计表 map组合【总数：1000；日增：100；业务类型列表：[{业务类型：1， 业务名称：XXX，总数：10，新增：5}， {业务类型：2， 业务名称：XXX，总数：10，新增：5}]】
			Map<String, Object> wechatPushTotalMap = new HashMap<String, Object>();
			// 业务类型map【{业务类型：1， 业务名称：XXX，总数：10，新增：5}， {业务类型：2， 业务名称：XXX，总数：10，新增：5}】
			Map<String, Object> pushServiceTypeMap = new HashMap<String, Object>();
			// 统计表总数
			long totalCount = 0l;
			// 日增量总数
			long dateCount = 0l;
			// 应用ID
			String dataStatisticsAppId = dbaMobileConfig.getAppid();
			// 营销微信推送--类型区分
			String dataStatisticsTypeDiff = dbaMobileConfig.getPushTypeDiff();
			
			if (wechatPushLst != null && wechatPushLst.size() > 0) {
				logger.info("获取营销微信推送统计信息--用户总计:" + wechatPushLst.toString());
				for (Map<String, Object> wechatPushMap : wechatPushLst) {
					// serviceType ,wechatAppId ,artifOrg ,outletsOrg ,marketStaff ,totalCount 
					String serviceType = (String) wechatPushMap.get("serviceType");
					Double pushMaptotalCountDouble = (Double) wechatPushMap.get("totalCount");
					long pushMaptotalCountLong = new BigDecimal(pushMaptotalCountDouble.toString()).divide(new BigDecimal("1"), 0, BigDecimal.ROUND_HALF_UP).longValue();
					totalCount = totalCount + pushMaptotalCountLong;
					if (pushServiceTypeMap.containsKey(serviceType)) {
						Map<String, Object> pushServiceTypeMapSub = (Map<String, Object>) pushServiceTypeMap.get(serviceType);
						String totalCountSub = (String) pushServiceTypeMapSub.get("totalCount");
						if (super.isEmpty(totalCountSub)) {
							pushServiceTypeMapSub.put("totalCount", String.valueOf(totalCountSub));
						} else {
							pushServiceTypeMapSub.put("totalCount", String.valueOf(Long.valueOf(totalCountSub) + pushMaptotalCountLong));
						}
						pushServiceTypeMap.put(serviceType, pushServiceTypeMapSub);
					} else {
						Map<String, Object> pushServiceTypeMapSub = new HashMap<String, Object>();
						pushServiceTypeMapSub.put("userType", serviceType);
						Map<String, Object> codeMap = mshopDbaMobileCommonMngSelectInterface.getCodeValueInfo(dataStatisticsAppId, dataStatisticsTypeDiff, serviceType);
						if(MessageConst.RETURN_CODE_0.equals((String)codeMap.get("errorCode"))) {
							String serviceName = (String)codeMap.get("constValue");
							pushServiceTypeMapSub.put("userName", serviceName);
						}
						pushServiceTypeMapSub.put("totalCount", String.valueOf(pushMaptotalCountLong));
						pushServiceTypeMapSub.put("dateCount", "0");
						pushServiceTypeMap.put(serviceType, pushServiceTypeMapSub);
					}
				}
			}
			
			// 统计日期，查询trans_date=totalDate
			queryMap.put("totalDate", totalDate);
			// step2. 访问表查询日增【根据业务类型分组】
			List<Map<String, Object>> wechatPushDateLst = super.tblMarketWechatPushMapper.selectWechatPushTotalByGroupCondit(queryMap);
			
			if (wechatPushDateLst != null && wechatPushDateLst.size() > 0) {
				logger.info("获取营销微信推送统计信息--用户日增:" + wechatPushDateLst.toString());
				for (Map<String, Object> wechatPushDateMap : wechatPushDateLst) {
					String serviceType = (String) wechatPushDateMap.get("serviceType");
					long pushDateMaptotalCount = (Long) wechatPushDateMap.get("marketCount");
					dateCount = dateCount + pushDateMaptotalCount;
					if (pushServiceTypeMap.containsKey(serviceType)) {
						Map<String, Object> pushServiceTypeMapSub = (Map<String, Object>) pushServiceTypeMap.get(serviceType);
						String pushMapdateCount = (String) pushServiceTypeMapSub.get("marketCount");
						if (super.isEmpty(pushMapdateCount)) {
							pushServiceTypeMapSub.put("dateCount", String.valueOf(pushDateMaptotalCount));
						} else {
							pushServiceTypeMapSub.put("dateCount", String.valueOf(Long.valueOf(pushMapdateCount) + pushDateMaptotalCount));
						}
						String pushMaptotalCount = (String) pushServiceTypeMapSub.get("totalCount");
						if (super.isEmpty(pushMaptotalCount)) {
							pushServiceTypeMapSub.put("totalCount", String.valueOf(pushDateMaptotalCount));
						} else {
							pushServiceTypeMapSub.put("totalCount", String.valueOf(Long.valueOf(pushMaptotalCount) + pushDateMaptotalCount));
						}
						pushServiceTypeMap.put(serviceType, pushServiceTypeMapSub);
					} else {
						Map<String, Object> pushServiceTypeMapSub = new HashMap<String, Object>();
						pushServiceTypeMapSub.put("userType", serviceType);
						Map<String, Object> codeMap = mshopDbaMobileCommonMngSelectInterface.getCodeValueInfo(dataStatisticsAppId, dataStatisticsTypeDiff, serviceType);
						if(MessageConst.RETURN_CODE_0.equals((String)codeMap.get("errorCode"))) {
							String serviceName = (String)codeMap.get("constValue");
							pushServiceTypeMapSub.put("userName", serviceName);
						}
						pushServiceTypeMapSub.put("totalCount", String.valueOf(pushDateMaptotalCount));
						pushServiceTypeMapSub.put("dateCount", String.valueOf(pushDateMaptotalCount));
						pushServiceTypeMap.put(serviceType, pushServiceTypeMapSub);
					}
				}
			}
			
			// 返回页面总数为 统计表总数+日增总数
			totalCount = totalCount + dateCount;
			// 访问量总数
			wechatPushTotalMap.put("totalCount", String.valueOf(totalCount));
			// 访问量日增
			wechatPushTotalMap.put("dateCount", String.valueOf(dateCount));
			if (pushServiceTypeMap.size() > 0) {
				List<Map<String, Object>>  pushServiceTotalLst = new ArrayList<Map<String, Object>>();
				for (String key : pushServiceTypeMap.keySet()) {
					pushServiceTotalLst.add((Map<String, Object>) pushServiceTypeMap.get(key));
				}
				wechatPushTotalMap.put("subTotal", pushServiceTotalLst);  
			}
			// 用户访问统计信息
	        mpResp.put("userTotalInfo", wechatPushTotalMap);
	        // 返回状态码
	        mpResp.put("errorCode", MessageConst.RETURN_CODE_0);
	        // 业务状态码
	        mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000000001);
        } catch (Exception e) {
        	logger.error("获取用户访问统计信息业务异常--" + e.getMessage(), e);
	        // 返回状态码
	        mpResp.put("errorCode", MessageConst.RETURN_CODE_1);
	        // 业务状态码
	        mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000000002);
        }
        logger.info("获取用户访问统计信息业务--结束");
        return mpResp;
	}

	/**
	 * @获取营销线索列表
	 * @param mpParam
	 * @return
	 * @throws Exception
	 */
	public Map<String, Object> getMarketClueList(Map<String, Object> mpParam) throws Exception {
        logger.info("获取营销线索列表--开始--" + mpParam.toString());
		// 返回结果
        Map<String, Object> mpResp = new HashMap<String, Object>();
        
		// 传入参数
        Map<String, Object> queryMap = new HashMap<String, Object>();
        String pageSize = (String) mpParam.get("pageSize");
        // 手机号标识 手机号为空时查询标识 0-查询 1-不查询
        if ("1".equals(mpParam.get("phoneIdent"))) {
            queryMap.put("phoneIdent", "1");
        }
        // 客户经理柜员号
        String custMng = (String) mpParam.get("custMngTellerNo");
        queryMap.put("custMng", custMng);
        // 网点机构
	    if (super.isNotEmpty(mpParam.get("outletsOrg"))) {
	        queryMap.put("outletsOrg", mpParam.get("outletsOrg"));
	    } else {
	    	Map<String, Object> mpOrgInfo = mshopDbaMobileOutletsMngSelectInterface.getCustMngOrgInfoByCustMngTellerNo(custMng);
	    	if (MessageConst.RETURN_CODE_0.equals(mpOrgInfo.get("errorCode"))) {
		        queryMap.put("outletsOrg", mpOrgInfo.get("orgNo"));
	    	}
	    }
        // 法人机构
	    if (super.isNotEmpty(mpParam.get("artifOrg"))) {
	        queryMap.put("artifOrg", mpParam.get("artifOrg"));
	    } else {
	        String orgNo = (String) queryMap.get("outletsOrg");
	        if (super.isNotEmpty(orgNo)) {
		    	Map<String, Object> mpOrgInfo = mshopDbaMobileOrgMngSelectInterface.getOrgInfoByOrgNo(orgNo);
		    	if (MessageConst.RETURN_CODE_0.equals(mpOrgInfo.get("errorCode"))) {
			        queryMap.put("artifOrg", mpOrgInfo.get("artifOrgNo"));
		    	}
	        }
	    }
        queryMap.put("startLine", Integer.valueOf(super.beginRow((String) mpParam.get("pageNo"), pageSize)));
        queryMap.put("pageSize", Integer.valueOf(pageSize));
        if (super.isNotEmpty(mpParam.get("custSname"))) {
            queryMap.put("custSname", "%" + mpParam.get("custSname") + "%");
        }
        if (super.isNotEmpty(mpParam.get("phone"))) {
            queryMap.put("phone", "%" + mpParam.get("phone") + "%");
        }
        if (super.isNotEmpty(mpParam.get("certNo"))) {
            queryMap.put("certNo", "%" + mpParam.get("certNo") + "%");
        }
        // 线索状态 0-已办理 1-新线索 2-待领用 3-待办理 
        String clueStatus = (String) mpParam.get("clueStatus");
        // 进制查询状态为1的数据
        if (!CommonsConst.CLUE_STATUS_1.equals(clueStatus)) {
            queryMap.put("clueStatus", clueStatus);
        }
	    if (super.isNotEmpty(mpParam.get("clueDate"))) {
	        queryMap.put("clueDate", mpParam.get("clueDate"));
	    }
	    if (super.isNotEmpty(mpParam.get("collectDate"))) {
	        queryMap.put("collectDate", mpParam.get("collectDate"));
	    }
	    if (super.isNotEmpty(mpParam.get("finishHandleDate"))) {
	        queryMap.put("finishHandleDate", mpParam.get("finishHandleDate"));
	    }
        
        //返回列表
        List<Map<String, Object>> marketClueList = new ArrayList<Map<String, Object>>();
        //查询
        List<Map<String, Object>> marketClueDateCount = super.tblMarketClueMngMapper.selectMarketClueListCount(queryMap);
        long totalCount = 0;
        if (marketClueDateCount != null && marketClueDateCount.size() > 0) {
        	totalCount = (long) marketClueDateCount.get(0).get("totalCount");
    		// 总条数
            mpResp.put("totalCount", totalCount + "");
        } else {
    		// 总条数
            mpResp.put("totalCount", "0");
        }
        if (totalCount > 0) {
	        //查询
	        List<Map<String, Object>> marketClueDate = super.tblMarketClueMngMapper.selectMarketClueList(queryMap);
	        if (marketClueDate != null && marketClueDate.size() > 0) {
//	            long days = 1000 * 3600 * 24;
	            for (Map<String, Object> marketClueMap : marketClueDate) {
	            	marketClueMap.remove("totalCount");
	            	marketClueMap.put("clueOriginChannel", marketClueMap.get("clueOriginChannel"));
	            	marketClueMap.put("clueType", marketClueMap.get("clueType"));
	            	String custSname = (String) marketClueMap.get("custSname");
	            	if (super.isNotEmpty(custSname)) {
		            	marketClueMap.put("custSname", super.tuomin(marketClueMap.get("custSname")));
	            	}
	            	String phone = (String) marketClueMap.get("phone");
	            	if (super.isNotEmpty(phone)) {
		            	marketClueMap.put("phone", super.tuomin(marketClueMap.get("phone"), "3", 3, 4));
	            	}
	            	String clueStatus0 = (String) marketClueMap.get("clueStatus");
	            	marketClueMap.put("clueStatus", CommonsConst.CLUE_STATUS_NAME.get(clueStatus0));
	    			// 处理期限
	            	if (CommonsConst.CLUE_STATUS_0.equals(clueStatus0)) {
	            		marketClueMap.put("handlePeriodLimit", "已处理");
	            	} else if (CommonsConst.CLUE_STATUS_3.equals(clueStatus0)) {
	            		marketClueMap.put("handlePeriodLimit", "跟进处理");
	            	} else {
	            		marketClueMap.put("handlePeriodLimit", "未领用");
	            	}
	    			marketClueList.add(marketClueMap);
	    		}
	    		// 获取营销线索列表
	            mpResp.put("marketClueList", marketClueList);
	        }
	    }

        // 返回状态码
        mpResp.put("errorCode", MessageConst.RETURN_CODE_0);
        // 业务状态码
        mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000000001);
        logger.info("获取营销线索列表--结束");
        return mpResp;
    }

	/**
	 * @获取营销线索详情
	 * @param clueId 线索ID
	 * @param custMngTellerNo 客户经理柜员号
	 * @return
	 * @throws Exception
	 */
	public Map<String, Object> getMarketClueDetails(Map<String, Object> mpParam) throws Exception {
        logger.info("获取营销线索详情--开始--" + mpParam.toString());
		// 返回结果
        Map<String, Object> mpResp = new HashMap<String, Object>();
        // 线索ID
        String clueId = (String) mpParam.get("clueId");
        // 客户经理柜员号
        String custMngTellerNo = (String) mpParam.get("custMngTellerNo");
        TblMarketClueMngWithBLOBs tblMarketClueMngWithBLOBs = super.tblMarketClueMngMapper.selectByPrimaryKey(clueId);
        if (tblMarketClueMngWithBLOBs != null) {
        	if (super.isNotEmpty(tblMarketClueMngWithBLOBs.getCustMng()) 
        			&& !custMngTellerNo.equals(tblMarketClueMngWithBLOBs.getCustMng())) {
                logger.info("获取营销线索详情业务结束--上送的客户经理与获取的数据不匹配--"
                		+ MessageConst.RETURN_MSG_2000120004 + "-" + custMngTellerNo + "-" + tblMarketClueMngWithBLOBs.getCustMng());
                // 返回状态码
                mpResp.put("errorCode", MessageConst.RETURN_CODE_0);
                // 业务状态码
                mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000120004);
                return mpResp;
        	}
        	String clueType = tblMarketClueMngWithBLOBs.getClueType();
        	Map<String, Object> mpCodeValueInfo = mshopDbaMobileCommonMngSelectInterface.getCodeValueInfo("MSHOP", "1006", tblMarketClueMngWithBLOBs.getClueType());
        	if (MessageConst.RETURN_CODE_0.equals(mpCodeValueInfo.get("errorCode"))) {
        		String constName = (String) mpCodeValueInfo.get("constName");
        		if (super.isNotEmpty(constName)) {
        			clueType = clueType + "-" + constName;
        		}
        	}
         	// 线索ID
            mpResp.put("clueId", tblMarketClueMngWithBLOBs.getClueId());
         	// 线索来源渠道
            mpResp.put("clueOriginChannel", tblMarketClueMngWithBLOBs.getClueOriginChannel());
            // 线索类型
            mpResp.put("clueType", clueType);
            // 客户姓名
            mpResp.put("custSname", super.tuomin(tblMarketClueMngWithBLOBs.getCustSname()));
            // 手机号
            mpResp.put("phone", tblMarketClueMngWithBLOBs.getPhone());
            // 线索状态
            mpResp.put("clueStatus", tblMarketClueMngWithBLOBs.getClueStatus());
            // 线索日期
            mpResp.put("clueDate", tblMarketClueMngWithBLOBs.getClueDate());
            // 领用日期
            mpResp.put("collectDate", tblMarketClueMngWithBLOBs.getCollectDate());
            // 已办理日期
            mpResp.put("finishHandleDate", tblMarketClueMngWithBLOBs.getFinishHandleDate());
            // 处理期限
        	if (CommonsConst.CLUE_STATUS_0.equals(tblMarketClueMngWithBLOBs.getClueStatus())) {
        		mpResp.put("handlePeriodLimit", "已处理");
        	} else if (CommonsConst.CLUE_STATUS_3.equals(tblMarketClueMngWithBLOBs.getClueStatus())) {
				mpResp.put("handlePeriodLimit", "跟进处理");
        	} else {
				mpResp.put("handlePeriodLimit", "未领用");
        	}
            // 客户线索标签
            mpResp.put("custClueTag", tblMarketClueMngWithBLOBs.getCustClueTag());
         	
            logger.info("获取营销线索详情业务结束" + MessageConst.RETURN_MSG_2000000001);
            // 返回状态码
            mpResp.put("errorCode", MessageConst.RETURN_CODE_0);
            // 业务状态码
            mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000000001);
        } else {

            logger.info("获取营销线索详情业务结束" + MessageConst.RETURN_MSG_2000000003);
            // 返回状态码
            mpResp.put("errorCode", MessageConst.RETURN_CODE_0);
            // 业务状态码
            mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000000003);
        }
        return mpResp;
    }

	/**
	 * @根据线索类型获取营销线索规则列表
	 * @param clueType 线索类型
	 * @return
	 * @throws Exception
	 */
	public List<TblMarketClueRuleWithBLOBs> getMarketClueRuleList(String clueType) throws Exception {
        logger.info("获取营销线索放弃--开始--clueType:" + clueType);
        return super.tblMarketClueRuleMapper.selectMarketClueRuleListByClueType(clueType);
    }

	
	/**
	 * @获取营销线索统计量信息
	 * @author 牟林
	 * @param totalDate 统计日期
	 * @param artifOrg 法人机构
	 * @param outletsOrg 网点机构
	 * @param custMngId 客户经理ID
	 * @return
	 * @throws Exception
	 */
	public Map<String, Object> getClueTotalInfo(String totalDate, String artifOrg, String outletsOrg, String custMngId) throws Exception {
	    logger.info("获取营销线索统计量信息--开始--totalDate:" + totalDate + "--artifOrg:" + artifOrg + "--outletsOrg:" + outletsOrg + "--custMngId:" + custMngId);
		// 返回结果
        Map<String, Object> mpResp = new HashMap<String, Object>();
        try {
        	
			// 查询参数
			Map<String, Object> queryMap = new HashMap<String, Object>();
			// 法人机构
			queryMap.put("artifOrg", artifOrg);
			// 网点机构
			queryMap.put("outletsOrg", outletsOrg);
			// 客户经理
			queryMap.put("custMngId", custMngId);
			// step1. 统计表查询总数【根据线索状态分组】
			List<Map<String, Object>> userClueLst = super.tblMarketClueTotalMapper.selectUserClueTotal(queryMap);
			logger.info("不根据日期获取统计量ListMap--"+ userClueLst.toString());
			// 统计日期 
			queryMap.put("totalDate", totalDate);
			// step2. 访问表查询日增【根据线索状态分组】
			List<Map<String, Object>> userClueDateLst = super.tblMarketClueMngMapper.selectUserClueTotal(queryMap);
			logger.info("根据日期获取统计量dateListMap--" + userClueDateLst.toString());
			// 营销量统计表 map组合【总数：1000；日增：100；线索状态列表：[{线索状态：1， 状态名称：XXX，总数：10，新增：5}， {线索状态：2， 状态名称：XXX，总数：10，新增：5}]】
			Map<String, Object> userClueTotalMap = new HashMap<String, Object>();
			// 营销量线索状态map【{线索状态：1， 状态名称：XXX，总数：10，新增：5}， {线索状态：2， 状态名称：XXX，总数：10，新增：5}】
			Map<String, Object> clueStatusMap = new HashMap<String, Object>();
			// 统计表总数
			long totalCount = 0l;
			// 日增量总数
			long dateCount = 0l;
			// 应用ID
			String dataStatisticsAppId = dbaMobileConfig.getAppid();
			// 访问服务--类型区分
			String dataStatisticsTypeDiff = "1006";
			
			if (userClueLst != null && userClueLst.size() > 0) {
				logger.info("获取统计业务--基于TOTAL表:" + userClueLst.toString());
				for (Map<String, Object> userClueMap : userClueLst) {
					// clueStatus ,artifOrg ,outletsOrg ,custMngId ,totalCount 
					String clueType = (String) userClueMap.get("clueType");
					Double clueMaptotalCountDouble = (Double) userClueMap.get("totalCount");
					long clueMaptotalCountLong = new BigDecimal(clueMaptotalCountDouble.toString()).divide(new BigDecimal("1"), 0, BigDecimal.ROUND_HALF_UP).longValue();
					totalCount = totalCount + clueMaptotalCountLong;
					if (clueStatusMap.containsKey(clueType)) {
						Map<String, Object> clueStatusMapSub = (Map<String, Object>) clueStatusMap.get(clueType);
						String totalCountSub = (String) clueStatusMapSub.get("totalCount");
						if (super.isEmpty(totalCountSub)) {
							clueStatusMapSub.put("totalCount", String.valueOf(clueMaptotalCountLong));
						} else {
							clueStatusMapSub.put("totalCount", String.valueOf(Long.valueOf(totalCountSub) + clueMaptotalCountLong));
						}
						clueStatusMap.put(clueType, clueStatusMapSub);
					} else {
						Map<String, Object> clueStatusMapSub = new HashMap<String, Object>();
						clueStatusMapSub.put("clueType", clueType);
						Map<String, Object> codeMap = mshopDbaMobileCommonMngSelectInterface.getCodeValueInfo(dataStatisticsAppId, dataStatisticsTypeDiff, clueType);
						if(MessageConst.RETURN_CODE_0.equals((String)codeMap.get("errorCode"))) {
							String serviceName = (String)codeMap.get("constValue");
							clueStatusMapSub.put("userName", serviceName);
						}
						clueStatusMapSub.put("totalCount", String.valueOf(clueMaptotalCountLong));
						clueStatusMapSub.put("dateCount", "0");
						clueStatusMap.put(clueType, clueStatusMapSub);
					}
				}
			}
			
			if (userClueDateLst != null && userClueDateLst.size() > 0) {
				logger.info("获取统计业务--基于非TOTAL表:" + userClueDateLst.toString());
				for (Map<String, Object> userClueDateMap : userClueDateLst) {
					String clueType = (String) userClueDateMap.get("clueType");
					long clueMapDateCount = (Long) userClueDateMap.get("dateCount");
					dateCount = dateCount + clueMapDateCount;
					if (clueStatusMap.containsKey(clueType)) {
						Map<String, Object> clueStatusMapSub = (Map<String, Object>) clueStatusMap.get(clueType);
						String dateCountSub = (String) clueStatusMapSub.get("dateCount");
						if (super.isEmpty(dateCountSub)) {
							clueStatusMapSub.put("dateCount", String.valueOf(clueMapDateCount));
						} else {
							clueStatusMapSub.put("dateCount", String.valueOf(Long.valueOf(dateCountSub) + clueMapDateCount));
						}
						String totalCountSub = (String) clueStatusMapSub.get("totalCount");
						if (super.isEmpty(totalCountSub)) {
							clueStatusMapSub.put("totalCount", String.valueOf(clueMapDateCount));
						} else {
							clueStatusMapSub.put("totalCount", String.valueOf(Long.valueOf(totalCountSub) + clueMapDateCount));
						}
						clueStatusMap.put(clueType, clueStatusMapSub);
					} else {
						Map<String, Object> clueStatusMapSub = new HashMap<String, Object>();
						clueStatusMapSub.put("clueType", clueType);
						Map<String, Object> codeMap = mshopDbaMobileCommonMngSelectInterface.getCodeValueInfo(dataStatisticsAppId, dataStatisticsTypeDiff, clueType);
						if(MessageConst.RETURN_CODE_0.equals((String)codeMap.get("errorCode"))) {
							String serviceName = (String)codeMap.get("constValue");
							clueStatusMapSub.put("userName", serviceName);
						}
						clueStatusMapSub.put("totalCount", String.valueOf(clueMapDateCount));
						clueStatusMapSub.put("dateCount", String.valueOf(clueMapDateCount));
						clueStatusMap.put(clueType, clueStatusMapSub);
					}
				}
			}
			
			// 返回页面总数为 统计表总数+日增总数
			totalCount = totalCount + dateCount;
			// 访问量总数
			userClueTotalMap.put("totalCount", String.valueOf(totalCount));
			// 访问量日增
			userClueTotalMap.put("dateCount", String.valueOf(dateCount));
			if (clueStatusMap.size() > 0) {
				List<Map<String, Object>>  clueTotalLst = new ArrayList<Map<String, Object>>();
				for (String key : clueStatusMap.keySet()) {
					clueTotalLst.add((Map<String, Object>) clueStatusMap.get(key));
				}
				userClueTotalMap.put("subTotal", clueTotalLst);
			}

	        // 用户访问统计信息
	        mpResp.put("userTotalInfo", userClueTotalMap);
	        // 返回状态码
	        mpResp.put("errorCode", MessageConst.RETURN_CODE_0);
	        // 业务状态码
	        mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000000001);
        } catch (Exception e) {
        	logger.error("获取营销线索统计量信息业务异常--" + e.getMessage(), e);
	        // 返回状态码
	        mpResp.put("errorCode", MessageConst.RETURN_CODE_1);
	        // 业务状态码
	        mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000000002);
        }
        logger.info("获取营销线索统计量信息--结束");
        return mpResp;
	}
	/**
	 * @客户经理营销推送量
	 * @param totalDate 统计日期
	 * @param wechatAppId 微信小程序ID
	 * @param manageWechatAppId 客户经理微信小程序ID
	 * @param artifOrg 法人机构
	 * @param outletsOrg 网点机构
	 * @param custMngId 客户经理ID--MARKET_STAFF
	 * @return
	 * @throws Exception
	 */
	public Map<String, Object> getCustmngCustPushTotalInfo(String totalDate, String wechatAppId, String manageWechatAppId, String artifOrg, String outletsOrg, String custMngId) throws Exception {
	    logger.info("获取客户经理营销推送量--开始--totalDate:" + totalDate + "--wechatAppId:" + wechatAppId + "--manageWechatAppId:" + manageWechatAppId +"--artifOrg:" + artifOrg + "--outletsOrg:" + outletsOrg + "--custMngId:" + custMngId);
		// 返回结果
	    Map<String, Object> mpResp = new HashMap<String, Object>();
	    try {
			//统计信息
			List<Map<String, Object>> infoTotalLst = new ArrayList<Map<String, Object>>();
			Map<String, Object> userTotalInfo = new HashMap<String, Object>();
			long totalCount = 0;
			long dateCount = 0;
        	Map<String, Object> mpWechatPushTotalInfo = this.getWechatPushTotalInfo(totalDate, manageWechatAppId, artifOrg, outletsOrg, custMngId);
    		if (mpWechatPushTotalInfo != null && MessageConst.RETURN_CODE_0.equals(mpWechatPushTotalInfo.get("errorCode"))) {
            	Map<String, Object> mpWechatPushTotal = (Map<String, Object>) mpWechatPushTotalInfo.get("userTotalInfo");
            	if (mpWechatPushTotal != null && mpWechatPushTotal.size() > 0) {
            		logger.info("获取微信推送业务信息统计--" + mpWechatPushTotal.toString());
            		//总数
        			totalCount = Long.valueOf((String) mpWechatPushTotal.get("totalCount"));
        			//日增
        			dateCount = Long.valueOf((String) mpWechatPushTotal.get("dateCount"));
        			//微信推送List
        			List<Map<String, Object>> wechatPushTotalLst = (List<Map<String, Object>>) mpWechatPushTotal.get("subTotal");
        			if (wechatPushTotalLst != null && wechatPushTotalLst.size() > 0) {
    					infoTotalLst.addAll(wechatPushTotalLst);
        			}
            	}
    		} else {
    	    	logger.warn("获取营销微信推送信息统计为空");
    		}
    		
        	Map<String, Object> mpClueCustTotalInfo = this.getClueTotalInfo(totalDate, artifOrg, outletsOrg, custMngId);
    		if (mpClueCustTotalInfo != null && MessageConst.RETURN_CODE_0.equals(mpClueCustTotalInfo.get("errorCode"))) {
            	Map<String, Object> mpClueCustTotal = (Map<String, Object>) mpClueCustTotalInfo.get("userTotalInfo");
            	if (mpClueCustTotal != null && mpClueCustTotal.size() > 0) {
            		logger.info("获取营销线索推送信息统计--" + mpClueCustTotal.toString());
            		//总数
        			totalCount = totalCount + Long.valueOf((String) mpClueCustTotal.get("totalCount"));
        			//日增
        			dateCount = dateCount + Long.valueOf((String) mpClueCustTotal.get("dateCount"));
        			//微信推送List
        			List<Map<String, Object>> clueCustTotalLst = (List<Map<String, Object>>) mpClueCustTotal.get("subTotal");
        			if (clueCustTotalLst != null && clueCustTotalLst.size() > 0) {
    					infoTotalLst.addAll(clueCustTotalLst);
        			}
            	}
    		} else {
    	    	logger.warn("获取营销线索推送信息统计为空");
    		}
			userTotalInfo.put("totalCount", String.valueOf(totalCount));
			userTotalInfo.put("dateCount", String.valueOf(dateCount));
			userTotalInfo.put("subTotal", infoTotalLst);
			// 统计信息
	        mpResp.put("userTotalInfo", userTotalInfo);
	        // 返回状态码
	        mpResp.put("errorCode", MessageConst.RETURN_CODE_0);
	        // 业务状态码
	        mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000000001);
	    } catch (Exception e) {
	    	logger.error("获取客户经理营销推送量异常--" + e.getMessage(), e);
	        // 返回状态码
	        mpResp.put("errorCode", MessageConst.RETURN_CODE_1);
	        // 业务状态码
	        mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000000002);
	    }
	    logger.info("获取客户经理营销推送量--结束");
	    return mpResp;
	}

	/**
	 * @获取营销线索数
	 * @param mpParam
	 * @return
	 * @throws Exception
	 */
	public Map<String, Object> getMarketClueCount(Map<String, Object> mpParam) throws Exception {
        logger.info("获取营销线索数--开始--" + mpParam.toString());
		// 返回结果
        Map<String, Object> mpResp = new HashMap<String, Object>();
        
		// 传入参数
        Map<String, Object> queryMap = new HashMap<String, Object>();
        // 手机号标识 手机号为空时查询标识 0-查询 1-不查询
        if ("1".equals(mpParam.get("phoneIdent"))) {
            queryMap.put("phoneIdent", "1");
        }
        // 客户经理柜员号
        String custMng = (String) mpParam.get("custMngTellerNo");
        queryMap.put("custMng", custMng);
        // 网点机构
	    if (super.isNotEmpty(mpParam.get("outletsOrg"))) {
	        queryMap.put("outletsOrg", mpParam.get("outletsOrg"));
	    } else {
	    	Map<String, Object> mpOrgInfo = mshopDbaMobileOutletsMngSelectInterface.getCustMngOrgInfoByCustMngTellerNo(custMng);
	    	if (MessageConst.RETURN_CODE_0.equals(mpOrgInfo.get("errorCode"))) {
		        queryMap.put("outletsOrg", mpOrgInfo.get("orgNo"));
	    	}
	    }
        // 法人机构
	    if (super.isNotEmpty(mpParam.get("artifOrg"))) {
	        queryMap.put("artifOrg", mpParam.get("artifOrg"));
	    } else {
	        String orgNo = (String) queryMap.get("outletsOrg");
	        if (super.isNotEmpty(orgNo)) {
		    	Map<String, Object> mpOrgInfo = mshopDbaMobileOrgMngSelectInterface.getOrgInfoByOrgNo(orgNo);
		    	if (MessageConst.RETURN_CODE_0.equals(mpOrgInfo.get("errorCode"))) {
			        queryMap.put("artifOrg", mpOrgInfo.get("artifOrgNo"));
		    	}
	        }
	    }
        if (super.isNotEmpty(mpParam.get("custSname"))) {
            queryMap.put("custSname", "%" + mpParam.get("custSname") + "%");
        }
        if (super.isNotEmpty(mpParam.get("phone"))) {
            queryMap.put("phone", "%" + mpParam.get("phone") + "%");
        }
        if (super.isNotEmpty(mpParam.get("certNo"))) {
            queryMap.put("certNo", "%" + mpParam.get("certNo") + "%");
        }
        // 线索状态 0-已办理 1-新线索 2-待领用 3-待办理 
        String clueStatus = (String) mpParam.get("clueStatus");
        // 进制查询状态为1的数据
        if (!CommonsConst.CLUE_STATUS_1.equals(clueStatus)) {
            queryMap.put("clueStatus", clueStatus);
        }
	    if (super.isNotEmpty(mpParam.get("clueDate"))) {
	        queryMap.put("clueDate", mpParam.get("clueDate"));
	    }
	    if (super.isNotEmpty(mpParam.get("collectDate"))) {
	        queryMap.put("collectDate", mpParam.get("collectDate"));
	    }
	    if (super.isNotEmpty(mpParam.get("finishHandleDate"))) {
	        queryMap.put("finishHandleDate", mpParam.get("finishHandleDate"));
	    }
        
        //查询
        List<Map<String, Object>> marketClueDateCount = super.tblMarketClueMngMapper.selectMarketClueListCount(queryMap);
        long totalCount = 0;
        if (marketClueDateCount != null && marketClueDateCount.size() > 0) {
        	totalCount = (long) marketClueDateCount.get(0).get("totalCount");
    		// 总条数
            mpResp.put("totalCount", totalCount + "");
        } else {
    		// 总条数
            mpResp.put("totalCount", "0");
        }
        // 返回状态码
        mpResp.put("errorCode", MessageConst.RETURN_CODE_0);
        // 业务状态码
        mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000000001);
        logger.info("获取营销线索数--结束");
        return mpResp;
    }
	
	/**
	 * 备份-营销线索管理表数据
	 * @author 王慧
	 * @version v1.0 2022-12-11
	 * @param visitDate 要备份的数据日期
	 * @param bakCount 一次备份条目数
	 * @return MARKET_CLUE_MNG
	 * @throws Exception 
	 */
	public boolean backUpTblMarketClueMng(String visitDate, int bakCount) throws Exception{
		logger.info("营销线索管理表数据--备份--业务开始--visitDate：" + visitDate);
		// 数据备份结果
        boolean backUpResult = false;
        // 数据备份-根目录 mshop/appuser/backup
        String rootFilePath = dbaMobileConfig.getDatabackupFilePath();
        // 本次数据备份文件目录：根目录+/20220823/service
        String serviceFilePath = rootFilePath + "/" + visitDate + "/" + "service";
        // 备份文件前缀--prefix
        String serviceFilePrefix = "TBL_MARKET_CLUE_MNG_BACK_UP_";		
        // step1 如果mshop/appuser/backup/20220823目录下，TBL_MARKET_CLUE_MNG_BACK_UP_20220823_OK.txt文件存在，当前备份任务跳过
        String okFileName = serviceFilePrefix + visitDate + "_OK.txt";
        // visitDate备份日期的ok文件路径
        String okFilePath = rootFilePath + "/" + visitDate;
        String okFilePathName = okFilePath + "/" + okFileName;
        if (FileUtil.fileExists(okFilePathName)) {
        	logger.warn("营销线索管理表数据--备份--业务--" + okFilePathName + "已存在，当前备份任务跳过");
        	return true;
        }
        // 循环条件
        boolean continueSearch = true;
        // 开始行 （包含当前行）
        int startCount = 0;
        // 文件数
        int fileNum = 1;
        Map<String, Object> queryMap = new HashMap<String, Object>();
        queryMap.put("finishHandleDate", visitDate);
        queryMap.put("bakCount", bakCount);
        while (continueSearch) {
        	queryMap.put("startCount", startCount);
            // step2 根据visitDate startCount returnCount 查询数据【orderby totalId】
        	List<TblMarketClueMngWithBLOBs> serviceLst = super.tblMarketClueMngMapper.selectBackUpByRow(queryMap);
            // step3 判断查询返回lst是否为空，如果为空，打印日志，返回true
        	if(serviceLst.size() < 1) {
        		// 不在继续查询
        		continueSearch = false;
        		logger.warn("营销线索管理表数据--备份--业务--" + serviceLst + "查询返回为空，循环结束");
        		break;
        	}
        	// step4 循环lst，转为json格式，存入待写lstBrhInfo中
        	//写入txt文档的每一行数据的list集合
    		List<String> writeLstBrhInfo = new ArrayList<String>();
        	for (TblMarketClueMngWithBLOBs serviceAmount : serviceLst) {
        		String writeBrhInfo = JsonUtil.beanToJson(serviceAmount);
        		writeLstBrhInfo.add(writeBrhInfo);
        	}
            // step5 写入文件  文件名称：【表名+日期+序号】
        	String strPathName = serviceFilePath + "/" + serviceFilePrefix + visitDate + "_" + fileNum + ".txt";
        	FileUtil.fileWrite(strPathName, writeLstBrhInfo);
        	startCount = bakCount * fileNum;
        	fileNum = fileNum + 1;
        }
        // step7 生成ok文件 文件名称：【表名+日期+ok】
		FileUtil.fileCreate(okFilePath, okFilePathName);
        // step8 生成压缩文件  文件名称：【表名+ 日期】
		String zipFilePath = okFilePath;
		String zipFilePathName = zipFilePath + "/" + serviceFilePrefix + visitDate + ".zip";
		String filePathName = serviceFilePath;
		boolean zipResult = ZipUtil.zipFile(filePathName, zipFilePathName, "");
		logger.info("营销线索管理表数据--备份--业务--压缩文件--压缩结果zipResult：" + zipResult);
		if (zipResult) {
			// 备份成功后删除文件
			FileUtil.pathDelete(serviceFilePath);
			// step9 备份成功
			backUpResult = true;
		}
        logger.info("营销线索管理表数据--备份--业务结束");
		return backUpResult;
	}

    /**
     * @查询:营销线索管理表-数字转型统计
     * @param totalDate 统计日期
     * @param clueDate 统计方式，为空时为已完成日期
     * @param wechatAppId 微信小程序ID
     * @param wechatAppId0 微信小程序ID-分组标识
     * @param artifOrg 法人机构
     * @param artifOrg0 法人机构-机构分组标识
     * @param outletsOrg 网点机构
     * @param marketStaff 客户经理
     * @param clueType 营销类型
     * @return
     */
	public List<Map<String, Object>> getMarketClueNumTransfTotal(String totalDate, String clueDate, String wechatAppId, String wechatAppId0, 
			String artifOrg, String artifOrg0, String outletsOrg, String marketStaff, String clueType) throws Exception {
		logger.info("查询:营销线索管理表-数字转型统计业务开始--totalDate:" + totalDate + "--clueDate:" + clueDate
				+ "--wechatAppId:" + wechatAppId + "--artifOrg:" + artifOrg + "--artifOrg0:" + artifOrg0 + "--outletsOrg:" + outletsOrg
				+ "--marketStaff:" + marketStaff + "--clueType:" + clueType);
		Map<String, Object> mpParam = new HashMap<String, Object>();
		mpParam.put("totalDate", totalDate);
		if (super.isNotEmpty(clueDate)) {
			mpParam.put("clueDate", clueDate);
		}
		mpParam.put("wechatAppId", wechatAppId);
		mpParam.put("wechatAppId0", wechatAppId0);
		mpParam.put("artifOrg", artifOrg);
		mpParam.put("artifOrg0", artifOrg0);
		mpParam.put("outletsOrg", outletsOrg);
		mpParam.put("marketStaff", marketStaff);
		mpParam.put("clueType", clueType);
		mpParam.put("clueOriginChannel", "clueOriginChannel");
		return super.tblMarketClueMngMapper.selectNumTransfDataTotalByGroup(mpParam);
	}
}


