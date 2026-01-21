package com.cn.lnrcc.mshop.service.comprs.mng;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.dubbo.config.annotation.Reference;
import org.apache.dubbo.config.annotation.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import com.cn.lnrcc.mshop.bean.mobile.TblCommonCodeValue;
import com.cn.lnrcc.mshop.bean.mobile.TblCommonCodeValueKey;
import com.cn.lnrcc.mshop.bean.mobile.TblNumTransfDataTotal;
import com.cn.lnrcc.mshop.common.CommonsConst;
import com.cn.lnrcc.mshop.common.DbTblKeyConst;
import com.cn.lnrcc.mshop.common.MessageConst;
import com.cn.lnrcc.mshop.common.RedisKeyConst;
import com.cn.lnrcc.mshop.dba.mobile.MshopDbaMobileBuryptDataSelectInterface;
import com.cn.lnrcc.mshop.dba.mobile.MshopDbaMobileBuryptDataTransInterface;
import com.cn.lnrcc.mshop.dba.mobile.MshopDbaMobileCommonMngSelectInterface;
import com.cn.lnrcc.mshop.dba.mobile.MshopDbaMobileOrgMngSelectInterface;
import com.cn.lnrcc.mshop.dock.esb.entity.pms.MshopDockEsbPMSC023001704ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.pms.MshopDockEsbPMSC023001704RespEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.pms.MshopDockEsbPMSC023001706ListRespEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.pms.MshopDockEsbPMSC023001706ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.pms.MshopDockEsbPMSC023001706RespEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.wmp.MshopDockEsbWMPP063001401ReqEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.wmp.MshopDockEsbWMPP063001401RespEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.wmp.MshopDockEsbWMPP063001401Trans_Info_ListRespEntity;
import com.cn.lnrcc.mshop.dock.esb.pms.MshopDockEsbPMSC0230017Interface;
import com.cn.lnrcc.mshop.dock.esb.wmp.MshopDockEsbWMPP0630014Interface;
import com.cn.lnrcc.mshop.dock.inside.directc.open.MshopDockInsideDirectcOpenQueryInterface;
import com.cn.lnrcc.mshop.plug.kafka.MshopPlugKafkaProInterface;
import com.cn.lnrcc.mshop.plug.redis.CacheInterface;




/**
 * @金信微金融客户管理客户查询服务类
 * @author jiang66
 */
@Service(interfaceClass = MshopComprsMngCustQueryInterface.class)
@Component
public class MshopComprsMngCustQueryService extends MshopComprsMngCommonService implements MshopComprsMngCustQueryInterface {

	private final static Logger logger = LoggerFactory.getLogger(MshopComprsMngCustQueryService.class);

	/** Redis缓存操作类 */
	@Reference(timeout = 120000)
	private CacheInterface cacheInterface;
    
    /** 金信微金融--对接服务层--内部直连--开放平台--查询--服务接口 */
    @Reference(timeout = 120000)
    private MshopDockInsideDirectcOpenQueryInterface mshopDockInsideDirectcOpenQueryInterface;

    /** 金信微金融数据层手机端机构管理接口 */
    @Reference(timeout = 120000)
    private MshopDbaMobileOrgMngSelectInterface mshopDbaMobileOrgMngSelectInterface;
    
	/** 插件层--金信微金融插件层Kafka队列服务生产者服务接口 */
	@Reference(timeout = 120000)
	private MshopPlugKafkaProInterface mshopPlugKafkaProInterface;
	
    /** 金信微金融--对接服务层--ESB代理--个人财富系统--代理业务交易信息查询--服务接口 */
    @Reference(timeout = 120000)
    private MshopDockEsbWMPP0630014Interface mshopDockEsbWMPP0630014Interface;
    
    /** 金信微金融数据层手机端埋点数据事务接口 */
    @Reference(timeout = 120000)
    private MshopDbaMobileBuryptDataTransInterface mshopDbaMobileBuryptDataTransInterface;

    /** 金信微金融--对接服务层--ESB代理--产品营销平台--客户活动信息查询--服务接口 */
    @Reference(timeout = 120000)
    private MshopDockEsbPMSC0230017Interface mshopDockEsbPMSC0230017Interface;
    
    /** 金信微金融数据层手机端通用管理接口 */
    @Reference(timeout = 120000)
    private MshopDbaMobileCommonMngSelectInterface mshopDbaMobileCommonMngSelectInterface;
    
    /**
     * jiang66 2022-07-29 初版
     * @调用开放平台sdk-获取获取客户签约卡列表信息
     * @param mpParam 金信微金融--对接服务层--内部直连--开放平台--获取获取客户签约卡列表信息--请求--实体
     *                {mchntNo：商户号；custTokenId：客户唯一标识}
     * @return rspParam 金信微金融--对接服务层--内部直连--开放平台--获取获取客户签约卡列表信息--应答--实体
     *                {custName：客户姓名；custSignCardInfo：客户签约卡信息}
     * @throws Exception
     */
    public Map<String, Object> getCustCardList(Map<String, Object> mpParam) throws Exception {
        logger.info("获取客户签约卡列表信息业务开始");
        // 返回响应集合
        Map<String, Object> mpResp = new HashMap<String, Object>();
        
        // 调用内部直连接口查询客户信息
        Map<String, Object> custInfo = mshopDockInsideDirectcOpenQueryInterface.getCustInfo(mpParam);
        // 如果返回的响应码为1，则获取不成功，错误信息原样返回
        if(MessageConst.RETURN_CODE_1.equals((String)custInfo.get("errorCode"))) {
    		logger.info("获取客户签约卡列表信息业务结束--" + MessageConst.RETURN_MSG_2000000003);
    		return custInfo;
        }
        
        // 商户号
        String mchntNo = (String)mpParam.get("mchntNo");
        // 客户唯一标识
		String custTokenId = (String)mpParam.get("custTokenId");
    	// custName--客户姓名，脱敏客户姓名
    	mpResp.put("custName", super.tuomin(custInfo.get("custName")));
    	// 客户签约卡信息，返回前端使用
    	List<Map<String, Object>> custSignCardInfoList = new ArrayList<Map<String, Object>>();
    	// cstSgnCardInfArr--客户签约卡信息数组
    	List<Map<String, Object>> cstSgnCardInfArr= (List<Map<String, Object>>)custInfo.get("custSignCardInfo");
    	if(super.isEmpty(cstSgnCardInfArr)) {
    		logger.info("获取客户签约卡列表信息业务--" + MessageConst.RETURN_MSG_2000120001);
    		// 返回状态码
            mpResp.put("errorCode", MessageConst.RETURN_CODE_0);
            // 业务状态码
            mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000000001);
            return mpResp;
    	} 
    	
    	for(Map<String, Object> cstSgnCardInf : cstSgnCardInfArr) {
			Map<String, Object> custSignCardInfo = new HashMap<String, Object>();
			// cardNoTokenId--签约卡号唯一标识
			String cardNoTokenId = (String)cstSgnCardInf.get("cardNoTokenId");
			custSignCardInfo.put("cardNoTokenId", cardNoTokenId);
			// cardNo--签约卡号
			String cardNo = (String)cstSgnCardInf.get("cardNo");
			// cardNo--签约卡号--脱敏
			custSignCardInfo.put("cardNo", super.tuomin(cardNo, "2", 4, 3));
			// cardAgrBr--开户机构
			custSignCardInfo.put("cardAgrBr", (String)cstSgnCardInf.get("cardAgrBr"));
			// artiBrCode--法人机构
			custSignCardInfo.put("artiBrCode", (String)cstSgnCardInf.get("artiBrCode"));
			// artiCode--法人代码
			custSignCardInfo.put("artiCode", (String)cstSgnCardInf.get("artiCode"));
			// artiAddr--法人简称
			custSignCardInfo.put("artiAddr", (String)cstSgnCardInf.get("artiAddr"));
			Map<String, Object> mpRespOrgInfo = mshopDbaMobileOrgMngSelectInterface.getOrgInfoByOrgNo((String)cstSgnCardInf.get("artiBrCode"));
			if (MessageConst.RETURN_CODE_0.equals(mpRespOrgInfo.get("errorCode"))) {
				// artiIcon--法人图标
				custSignCardInfo.put("artiIcon", mpRespOrgInfo.get("artiIcon"));
			}
			// cardType--卡类型，默认为一类户
			custSignCardInfo.put("cardType", cstSgnCardInf.get("cardType"));
			custSignCardInfoList.add(custSignCardInfo);
			cacheInterface.hset(RedisKeyConst.DOCK_INSIDE_DIRECTC_OPEN_CUST_SIGN_INFO_KEY, 
					RedisKeyConst.DOCK_INSIDE_DIRECTC_OPEN_CUST_SIGN_INFO_CARD_FIELD + mchntNo + ":" + custTokenId + ":" + cardNoTokenId, 
					cardNo, RedisKeyConst.DOCK_INSIDE_DIRECTC_OPEN_CUST_SIGN_INFO_TIME_OUT);
		}
		mpResp.put("custSignCardInfo", custSignCardInfoList);
		logger.info("获取客户签约卡列表信息业务结束--" + MessageConst.RETURN_MSG_2000000001);
        // 返回状态码
        mpResp.put("errorCode", MessageConst.RETURN_CODE_0);
        // 业务状态码
        mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000000001);
		return mpResp;
    }

    /**
     * 2023-03-15
     * @调用开放平台sdk-同步快捷支付客户签约数据
     * @param mpParam 金信微金融--对接服务层--内部直连--开放平台--同步快捷支付客户签约数据--请求--实体
     *                {mrchN：商户号；appId: appId；sysDt：同步日期}
     * @return rspParam 金信微金融--对接服务层--内部直连--开放平台--同步快捷支付客户签约数据--应答--实体
     *                {}
     * @throws Exception
     */
    public boolean getSyncQuickPayCustSignDataList(String sysDt,String appId,String mrchN) throws Exception {
	    logger.info("开放平台--同步快捷支付客户签约数据--业务开始--" + "sysDt--" + sysDt + "appId--" + appId + "mrchN--" + mrchN);
	    //boolean bl = true;
        // 返回响应集合
        Map<String, Object> mpParam = new HashMap<String, Object>();
        mpParam.put("sysDt",sysDt);
        mpParam.put("mrchN",mrchN);
        
        Map<String, Object> respMap = mshopDockInsideDirectcOpenQueryInterface.getSyncQuickPayCustSignData(mpParam);
        
        List<Map<String, Object>> syncQuickPayCustSignDataList = (List<Map<String, Object>>) respMap.get("syncQuickPayCustSignDataList");
        if (syncQuickPayCustSignDataList == null || syncQuickPayCustSignDataList.size() == 0 || super.isEmpty(syncQuickPayCustSignDataList)) {
        	logger.info("同步快捷支付客户签约数据业务结束--同步数据为空");
        } else {
        	for(Map<String, Object> syncQuickPayCustSignDataMap : syncQuickPayCustSignDataList) {
            	mshopPlugKafkaProInterface.wechatCustInfoDefend(syncQuickPayCustSignDataMap);
            	logger.info("同步快捷支付客户签约数据业务正在进行--一条数据已被修改--");
            }
        }
		logger.info("同步快捷支付客户签约数据业务结束--");
		return true;
    }
    
    /**
     * 2023-05-17 牟林
     * @从个人财富获取指定日期的指定业务类型数据 	
     * @param mpParam {Trans_Date：交易日期；appid：appid；Module_Id：业务类型}
     * @throws Exception
     */
    public boolean getAppointDateTypeDataListFromPersonalWealth(String Trans_Date, String appid, String Module_Id) throws Exception {
	    logger.info("从个人财富获取指定日期的指定业务类型数据 --业务开始--" + "Trans_Date--" + Trans_Date + "appid--" + appid +"Module_Id--" + Module_Id);
	    boolean bl = true;
	    int insertCount;
	    //入参
	    MshopDockEsbWMPP063001401ReqEntity mshopDockEsbWMPP063001401ReqEntity = new MshopDockEsbWMPP063001401ReqEntity();
	    mshopDockEsbWMPP063001401ReqEntity.setTrans_Date(Trans_Date);
	    mshopDockEsbWMPP063001401ReqEntity.setModule_Id(Module_Id);
	    mshopDockEsbWMPP063001401ReqEntity.setChannel_Flag("701039");
	    mshopDockEsbWMPP063001401ReqEntity.setCustomer_Type("1");
	    mshopDockEsbWMPP063001401ReqEntity.setTx_Org_Num("");
	    MshopDockEsbWMPP063001401RespEntity mshopDockEsbWMPP063001401RespEntity = mshopDockEsbWMPP0630014Interface.call01ToT100005(mshopDockEsbWMPP063001401ReqEntity);
    	logger.info("1111111111111111111111111111111111111111111" + mshopDockEsbWMPP063001401RespEntity.getMshopDockEsbWMPP063001401RespEntityMap().toString());
	    if (MessageConst.ESB_RSP_ST_F.equals(mshopDockEsbWMPP063001401RespEntity.getRspSt())) {
	    	bl = false;
	    	logger.info("从个人财富获取指定日期的指定业务类型数据 --业务结束--ESB应答状态为F！");
	    } else {
	    	List<MshopDockEsbWMPP063001401Trans_Info_ListRespEntity> lstMshopDockEsbWMPP063001401Trans_Info_ListRespEntity = mshopDockEsbWMPP063001401RespEntity.getLstMshopDockEsbWMPP063001401Trans_Info_ListRespEntity();
	    	if (lstMshopDockEsbWMPP063001401Trans_Info_ListRespEntity == null || lstMshopDockEsbWMPP063001401Trans_Info_ListRespEntity.size() == 0 || super.isEmpty(lstMshopDockEsbWMPP063001401Trans_Info_ListRespEntity)) {
		    	logger.info("从个人财富获取指定日期的指定业务类型数据 --业务结束--ESB返回数据无产品交易信息！");
	    	} else {
	    		List<TblNumTransfDataTotal> lstTblNumTransfDataTotal = new ArrayList<>();
	    		for (MshopDockEsbWMPP063001401Trans_Info_ListRespEntity mapMshopDockEsbWMPP063001401Trans_Info_ListRespEntity : lstMshopDockEsbWMPP063001401Trans_Info_ListRespEntity) {
	    			TblNumTransfDataTotal tblNumTransfDataTotal = new TblNumTransfDataTotal();
	    			// 统计ID
		        	tblNumTransfDataTotal.setTotalId(super.getKey0_Z(DbTblKeyConst.DB_TBL_KEY_TOTAL_ID, 32));
		        	// 微信APPID
		        	tblNumTransfDataTotal.setWechatAppId(appid);
		        	// 统计日期
		        	tblNumTransfDataTotal.setTotalDate(Trans_Date);
		        	// 统计分类
		        	if (Module_Id.equals("7")) {
			        	tblNumTransfDataTotal.setTotalClassify(CommonsConst.TOTAL_CLASSIFY_1005);
		        	} else if (Module_Id.equals("9")) {
		        		tblNumTransfDataTotal.setTotalClassify(CommonsConst.TOTAL_CLASSIFY_1004);
		        	}
		        	// 来源渠道
		        	tblNumTransfDataTotal.setOriginChannel(mapMshopDockEsbWMPP063001401Trans_Info_ListRespEntity.getChannel_Flag());
		        	// 网点机构
		        	tblNumTransfDataTotal.setOutletsOrg(mapMshopDockEsbWMPP063001401Trans_Info_ListRespEntity.getBranch_Code());
		        	// 类型ID
		        	tblNumTransfDataTotal.setTypeId(mapMshopDockEsbWMPP063001401Trans_Info_ListRespEntity.getProd_Code());
		        	// 类型名称
		        	tblNumTransfDataTotal.setTypeName(mapMshopDockEsbWMPP063001401Trans_Info_ListRespEntity.getProd_Name());
		        	// 客户经理ID 
		        	tblNumTransfDataTotal.setCustMngId(mapMshopDockEsbWMPP063001401Trans_Info_ListRespEntity.getCust_Manager());
		        	// 法人机构 
		        	tblNumTransfDataTotal.setArtifOrg(mapMshopDockEsbWMPP063001401Trans_Info_ListRespEntity.getLegal_Code());
		        	// 交易笔数
		        	tblNumTransfDataTotal.setDayTotalCount1(mapMshopDockEsbWMPP063001401Trans_Info_ListRespEntity.getTrans_Total_Count());
		        	// 交易金额
		        	tblNumTransfDataTotal.setDayTotalCount2(mapMshopDockEsbWMPP063001401Trans_Info_ListRespEntity.getTrans_Total_Amt());
		        	// 放入lst
		        	lstTblNumTransfDataTotal.add(tblNumTransfDataTotal);
	    		}
		    	logger.info("22222222222222222222222222222222222222222222222222222222222222" + lstTblNumTransfDataTotal.toString());
	    		// 插入数据
		        insertCount = mshopDbaMobileBuryptDataTransInterface.insertBatchTblNumTransfDataTotalMapper(lstTblNumTransfDataTotal);
	    	}
	    }
		return bl;
    }
    
	/**
	 * 牟林 2023-01-16 
	 * @调用开放平台SDK-获取客户定期存款列表
	 * @param mpParam 金信微金融--对接服务层--内部直连--开放平台--获取客户定期存款列表--请求--实体
	 *                {mchntNo：商户号；custTokenId：客户唯一标识}
	 * @return rspParam 金信微金融--对接服务层--内部直连--开放平台--获取客户定期存款列表--应答--实体
	 *                {custRegularDepositList：客户定期存款列表}
	 * @throws Exception
	 */
	public Map<String, Object> getCustRegularDepositList(Map<String, Object> mpParam) throws Exception {
	    logger.info("开放平台--获取客户定期存款列表--业务开始--" + mpParam.toString());

	    // 返回响应集合
	    Map<String, Object> mpResp = new HashMap<String, Object>();
		
        if ("0".equals((String)mpParam.get("channelIdent"))) {
            mpResp = this.getLocalChannelCustRegularDepositList(mpParam);
            logger.info("开放平台--获取客户定期存款列表信息--业务结束--" + mpResp.get("errorMsg") + "定期存款信息：" + mpResp.get("custRegularDepositList").toString());

        } else {
        	mpResp = mshopDockInsideDirectcOpenQueryInterface.selectAllChannelRegularDepositList((String)mpParam.get("mchntNo"), (String)mpParam.get("custTokenId"));
        	List<Map<String, Object>> custRegularDepositList = (List<Map<String, Object>>) mpResp.get("custRegularDepositList");
        	for (Map<String, Object> custRegularDepositMap : custRegularDepositList) {
        		Map<String, Object> currencCodeMap = mshopDbaMobileCommonMngSelectInterface.getCodeValueInfo("MSHOP", "1014", (String)custRegularDepositMap.get("currencCode"));
        		custRegularDepositMap.put("currencCode", currencCodeMap.get("constName"));
        		Map<String, Object> depositPeriodMap = mshopDbaMobileCommonMngSelectInterface.getCodeValueInfo("MSHOP", "1008", (String)custRegularDepositMap.get("depositPeriod"));
        		custRegularDepositMap.put("depositPeriod", depositPeriodMap.get("constName"));
        	}
    		mpResp.put("custRegularDepositList", custRegularDepositList);
    		logger.info("开放平台--获取客户定期存款列表信息--业务结束--" + mpResp.get("errorMsg") + "定期存款信息：" + mpResp.get("custRegularDepositList").toString());
        }
        return mpResp;
	}
    
    /**
     * 牟林 2023-07-11 
     * @获取本地渠道客户定期存款列表信息
     * @param mpParam {mchntNo：商户号；custTokenId：客户唯一标识}
     * @throws Exception
     */
    public Map<String, Object> getLocalChannelCustRegularDepositList(Map<String, Object> mpParam) throws Exception {
        logger.info("获取本地渠道客户定期存款列表信息业务开始--" + mpParam.toString());
        // 返回响应集合
        Map<String, Object> mpResp = new HashMap<>();
        List<Map<String, Object>> custRegularDepositList = new ArrayList<>();
        
        // 调用内部直连接口查询客户信息
        Map<String, Object> custInfo = mshopDockInsideDirectcOpenQueryInterface.getCustInfo(mpParam);
        // 如果返回的响应码为1，则获取不成功，错误信息原样返回
        if(MessageConst.RETURN_CODE_1.equals((String)custInfo.get("errorCode"))) {
    		logger.info("获取本地渠道客户定期存款列表信息业务结束--" + MessageConst.RETURN_MSG_2000000003);
    		return custInfo;
        }
    	
    	// ESB持仓列表查询
    	MshopDockEsbPMSC023001706ReqEntity mshopDockEsbPMSC023001706ReqEntity = new MshopDockEsbPMSC023001706ReqEntity();
    	mshopDockEsbPMSC023001706ReqEntity.setHead_cust_type("I");
    	mshopDockEsbPMSC023001706ReqEntity.setQuery_type("0");
    	mshopDockEsbPMSC023001706ReqEntity.setId_type("110001");
    	mshopDockEsbPMSC023001706ReqEntity.setId_code((String)custInfo.get("certNo"));
    	mshopDockEsbPMSC023001706ReqEntity.setCust_name((String)custInfo.get("custName"));
    	mshopDockEsbPMSC023001706ReqEntity.setQuery_begin_line("0");
    	mshopDockEsbPMSC023001706ReqEntity.setQuery_num("100");
    	MshopDockEsbPMSC023001706RespEntity mshopDockEsbPMSC023001706RespEntity = mshopDockEsbPMSC0230017Interface.call06ToS10051(mshopDockEsbPMSC023001706ReqEntity);
    	if ("F".equals(mshopDockEsbPMSC023001706RespEntity.getRspSt())) {
	    	logger.info("获取本地渠道客户定期存款列表信息业务--业务结束--" + mshopDockEsbPMSC023001706RespEntity.getRspMsg());
	    	// 返回状态码
	        mpResp.put("errorCode", MessageConst.RETURN_CODE_1);
	        // 错误信息
	        mpResp.put("errorMsg", mshopDockEsbPMSC023001706RespEntity.getRspMsg());
			return mpResp;
    	} 
    	logger.info("获取本地渠道客户定期存款列表信息业务--ESB持仓列表：" + mshopDockEsbPMSC023001706RespEntity.getMshopDockEsbPMSC023001706RespEntityMap().toString());
    	List<MshopDockEsbPMSC023001706ListRespEntity> lstMshopDockEsbPMSC023001706ListRespEntity = mshopDockEsbPMSC023001706RespEntity.getLstMshopDockEsbPMSC023001706ListRespEntity();
    	if (lstMshopDockEsbPMSC023001706ListRespEntity == null || lstMshopDockEsbPMSC023001706ListRespEntity.size() == 0) {
	    	logger.info("获取本地渠道客户定期存款列表信息业务--业务结束--ESB持仓列表为空");
	    	// 返回状态码
	        mpResp.put("errorCode", MessageConst.RETURN_CODE_1);
	        // 业务状态码
	        mpResp.put("errorMsg", "ESB持仓列表为空");
			return mpResp;
    	} 
    	for (MshopDockEsbPMSC023001706ListRespEntity lstMshopDockEsbPMSC023001706ListRespEntitySub : lstMshopDockEsbPMSC023001706ListRespEntity ) {
    		Map<String, Object> inputMap = new HashMap<String, Object>();
    		// 公共key
    		inputMap.put("balance", lstMshopDockEsbPMSC023001706ListRespEntitySub.getBalance());
    		inputMap.put("open_date", super.formatDate(lstMshopDockEsbPMSC023001706ListRespEntitySub.getOpen_date(), "yyyyMMdd", "yyyy-MM-dd"));
    		inputMap.put("prod_name", lstMshopDockEsbPMSC023001706ListRespEntitySub.getProd_name());
    		inputMap.put("rate", new BigDecimal(lstMshopDockEsbPMSC023001706ListRespEntitySub.getRate()).stripTrailingZeros().toPlainString());
			// 生成账户、子账户token
			String term_acct_no_token = super.getKey0_Z(40);
			String term_acct_serno_token = super.getKey0_Z(40);
			inputMap.put("term_acct_no_token", term_acct_no_token);
			inputMap.put("term_acct_serno_token", term_acct_serno_token);
			cacheInterface.set(
					RedisKeyConst.SERVICE_COMPRS_MGN_CUST_REGULAR_DEPOSIT_KEY + term_acct_no_token,
					lstMshopDockEsbPMSC023001706ListRespEntitySub.getTerm_acct_no(), RedisKeyConst.SERVICE_COMPRS_MGN_CUST_REGULAR_DEPOSIT_TIME_OUT);
			cacheInterface.set(
					RedisKeyConst.SERVICE_COMPRS_MGN_CUST_REGULAR_DEPOSIT_KEY + term_acct_serno_token,
					lstMshopDockEsbPMSC023001706ListRespEntitySub.getTerm_acct_serno(), RedisKeyConst.SERVICE_COMPRS_MGN_CUST_REGULAR_DEPOSIT_TIME_OUT);
    		custRegularDepositList.add(inputMap);
    	}
    	logger.info("获取本地渠道客户定期存款列表信息业务结束--" + custRegularDepositList.toString());
        // 定期存款列表
		mpResp.put("custRegularDepositList", custRegularDepositList);
	 	// 返回状态码
	    mpResp.put("errorCode", MessageConst.RETURN_CODE_0);
	    // 业务状态码
	    mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000000001);
    	return mpResp;
    }
          
    /**
     * 牟林 2023-07-19 
     * @获取本地渠道定期存款详情数据
     * @param mpParam  {term_acct_no_token : 账户号token; term_acct_serno_token : 子账户序号token; secCheckIdent : 安全校验标识}
     * @throws Exception
     */
    public Map<String, Object> getLocalChannelRegularDepositParticularData(Map<String, Object> mpParam) throws Exception {
    	logger.info("获取本地渠道定期存款详情数据业务开始--" + mpParam.toString());
    	Map<String, Object> mpResp = new HashMap<>();
	    String term_acct_no = (String) cacheInterface.get(RedisKeyConst.SERVICE_COMPRS_MGN_CUST_REGULAR_DEPOSIT_KEY + mpParam.get("term_acct_no_token"));
	    String term_acct_serno = (String) cacheInterface.get(RedisKeyConst.SERVICE_COMPRS_MGN_CUST_REGULAR_DEPOSIT_KEY + mpParam.get("term_acct_serno_token"));
	    if (term_acct_no == null || "".equals(term_acct_no) || term_acct_serno == null || "".equals(term_acct_serno)) {
	    	logger.info("开放平台--获取客户定期存款列表信息--业务结束--token信息失效！");
	    	// 返回状态码
	        mpResp.put("errorCode", MessageConst.RETURN_CODE_1);
	        // 业务状态码
	        mpResp.put("errorMsg", "token信息失效！");
			return mpResp;
	    }
    	MshopDockEsbPMSC023001704ReqEntity mshopDockEsbPMSC023001704ReqEntity = new MshopDockEsbPMSC023001704ReqEntity();
		mshopDockEsbPMSC023001704ReqEntity.setHead_cust_type("I");
		mshopDockEsbPMSC023001704ReqEntity.setTerm_acct_no(term_acct_no);
		mshopDockEsbPMSC023001704ReqEntity.setTerm_acct_serno(term_acct_serno);
		MshopDockEsbPMSC023001704RespEntity mshopDockEsbPMSC023001704RespEntity = mshopDockEsbPMSC0230017Interface.call04ToS10050(mshopDockEsbPMSC023001704ReqEntity);
		logger.info("获取本地渠道定期存款详情数据业务--ESB持仓列表详情：" + mshopDockEsbPMSC023001704RespEntity.getMshopDockEsbPMSC023001704RespEntityMap().toString());
    	if ("F".equals(mshopDockEsbPMSC023001704RespEntity.getRspSt())) {
	    	logger.info("获取本地渠道定期存款详情数据业务--业务结束--" + mshopDockEsbPMSC023001704RespEntity.getRspMsg());
	    	// 返回状态码
	        mpResp.put("errorCode", MessageConst.RETURN_CODE_1);
	        // 错误信息
	        mpResp.put("errorMsg", mshopDockEsbPMSC023001704RespEntity.getRspMsg());
			return mpResp;
    	}
		Map<String, Object> depositPeriodMap = mshopDbaMobileCommonMngSelectInterface.getCodeValueInfo("MSHOP", "1008", (String)mshopDockEsbPMSC023001704RespEntity.getInc_due());
		mpResp.put("depositPeriod", depositPeriodMap.get("constName"));
		mpResp.put("term_acct_no", term_acct_no);
		mpResp.put("term_acct_serno", term_acct_serno);
		mpResp.put("expire_date", super.formatDate(mshopDockEsbPMSC023001704RespEntity.getExpire_date(), "yyyyMMdd", "yyyy-MM-dd"));
		mpResp.put("prod_code", mshopDockEsbPMSC023001704RespEntity.getProd_code());
		mpResp.put("balance", mshopDockEsbPMSC023001704RespEntity.getBalance());
		mpResp.put("open_date", super.formatDate(mshopDockEsbPMSC023001704RespEntity.getOpen_date(), "yyyyMMdd", "yyyy-MM-dd"));
		mpResp.put("prod_name", mshopDockEsbPMSC023001704RespEntity.getProd_name());
		mpResp.put("rate", new BigDecimal(mshopDockEsbPMSC023001704RespEntity.getRate()).stripTrailingZeros().toPlainString());
		
	 	// 返回状态码
	    mpResp.put("errorCode", MessageConst.RETURN_CODE_0);
	    // 业务状态码
	    mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000000001);
	    logger.info("获取本地渠道定期存款详情数据业务结束--" + mpResp.toString());
    	return mpResp;
    }
    
}
