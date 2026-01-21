package com.cn.lnrcc.mshop.dock.inside.directc.open;

import java.math.BigDecimal;
import java.text.DecimalFormat;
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

import com.cn.lnrcc.mshop.common.MessageConst;
import com.cn.lnrcc.mshop.common.RedisKeyConst;
import com.cn.lnrcc.mshop.config.DockInsideDirectcConfig;
import com.cn.lnrcc.mshop.plug.redis.CacheInterface;
import com.cn.lnrcc.utils.http.LnrccHttpUtil;
import com.cn.lnrcc.utils.json.JsonUtil;
import com.lnrcb.open.bsc.OpenSDK;
import com.lnrcb.open.bsc.aes.utils.JsonUtils;
import com.lnrcb.open.bsn.mshop.AcctAmtQry;
import com.lnrcb.open.bsn.mshop.AcctTxnQry;
import com.lnrcb.open.bsn.mshop.CstSgnQry;
import com.lnrcb.open.bsn.mshop.GetCstCardRandomToken;
import com.lnrcb.open.bsn.mshop.GetCstDepListQry;
import com.lnrcb.open.bsn.mshop.GetPayFeeListQry;
import com.lnrcb.open.bsn.mshop.SafetyCheck;
import com.lnrcb.open.bsn.mshop.SyncQuickPayCstSignData;
import com.lnrcb.open.bsn.mshop.accttxnqry.TxnDtlArr;
import com.lnrcb.open.bsn.mshop.cstsgnqry.CstSgnCardInfArr;
import com.lnrcb.open.bsn.mshop.getpayfeelistqry.PdListArr;

/**
 * @金信微金融--对接服务层--内部直连--开放平台--查询--服务类
 * @author 包洪利
 * @ jiang66 2022-07-14 初版更新                增加客户签约查询                                     customerSignQuery
 * @ jiang66 2022-07-27 version1.1 增加行政区代码获取行政区机构信息       administOrgInfoQuery
 * @ jiang66 2022-07-29 version1.2 增加获取客户签约信息                             getCustInfo
 * @ jiang66 2022-08-01 version1.3 增加获取客户卡余额                                 getCardBalance
 *                                 增加获取客户交易明细                             getCardTransList
 */
@Service(interfaceClass = MshopDockInsideDirectcOpenQueryInterface.class, timeout = 120000)
@Component
public class MshopDockInsideDirectcOpenQueryService extends MshopDockInsideDirectcOpenCommonService implements MshopDockInsideDirectcOpenQueryInterface {

    private final static Logger logger = LoggerFactory.getLogger(MshopDockInsideDirectcOpenQueryService.class);;

    /** 对接服务层--金信微金融对接服务层内部直连服务群模块配置 */
    @Autowired
    private DockInsideDirectcConfig dockInsideDirectcConfig;

    /** Redis缓存服务 */
    @Reference(timeout = 120000)
    private CacheInterface cacheInterface;
    
    
    /**
     * jiang66 2022-07-14 初版
     * @调用开放平台--客户签约查询
     * @param mpParam 金信微金融--对接服务层--内部直连--开放平台--客户签约查询--请求--实体
     *                {mchntNo:商户号；custTokenId：客户唯一标识}
     * @return rspParam 金信微金融--对接服务层--内部直连--开放平台--客户签约查询--应答--实体
     * @throws Exception
     */
    public Map<String, Object> customerSignQuery(Map<String, Object> mpParam) throws Exception {
        logger.info("开放平台--客户签约查询--业务开始");
        //请求到三方系统的参数
		Map<String, Object> openParam = new HashMap<String, Object>();
		//版本
		openParam.put("versionName", dockInsideDirectcConfig.getHttpOpenVersionName());
		//字符编码
		openParam.put("encode", dockInsideDirectcConfig.getHttpEncode());
		//随机字符串 yyyyMMddHHmmssSSSSSS(20位)+00（2位数字、标识超时时间，单位：分钟（1分钟：01））+10位（随机数）
		openParam.put("nonceStr", super.getNonceStr("MSHOP0"));
		//渠道类型
		openParam.put("txnChannel", dockInsideDirectcConfig.getHttpOpenTxnChannel());
		//商户号
		openParam.put("mchntNo", (String)mpParam.get("mchntNo"));
		//客户唯一标识
		openParam.put("custTokenId", (String)mpParam.get("custTokenId"));
		//请求流水号-用来查询日志
		openParam.put("queueNewsId", mpParam.get("queueNewsId"));
		//三方请求参数为json格式字符串
		String reqJson = JsonUtil.mapToJson(openParam);
		
		logger.info("金信微金融--对接服务层--金信微金融对接服务层内部直连服务群模块配置--开放平台--客户签约查询--请求--实体--请求报文:" + reqJson);
        String respJson = LnrccHttpUtil.sendHttpEsb(dockInsideDirectcConfig.getHttpOpenUrl() + dockInsideDirectcConfig.getHttpOpenCustomerSignQuery(), reqJson, dockInsideDirectcConfig.getHttpEncode(), dockInsideDirectcConfig.getHttpMessageFormat(), dockInsideDirectcConfig.getHttpTimeOut());
        logger.info("金信微金融--对接服务层--金信微金融对接服务层内部直连服务群模块配置--开放平台--客户签约查询--应答--实体--应答报文:" + respJson);
        //respjson 返回 判断是否为空
        if(super.isEmpty(respJson)) {
        	logger.error("开放平台--客户签约查询--返回respJson为空");
        	return null;
        }
        Map<String, Object> rspParam = JsonUtil.jsonToMap(respJson);
        //返回状态码
        String returnCode = (String)rspParam.get("returnCode");
        //业务状态码
        String subCode = (String)rspParam.get("subCode");
        logger.info("开放平台--客户签约查询--业务结束");
        if(MessageConst.RETURN_CODE_0000000000.equals(returnCode) && MessageConst.RETURN_CODE_0.equals(subCode)) {
        	return rspParam;
        }else {
        	return null;
        }
    }
    
    /**
     * jiang66 2022-07-27 初版
     * @调用开放平台--获取行政区机构信息
     * @param mpParam 金信微金融--对接服务层--内部直连--开放平台--获取行政区机构信息--请求--实体
     *                {areaNumber：行政区代码}
     * @return rspParam 金信微金融--对接服务层--内部直连--开放平台--获取行政区机构信息--应答--实体
     * @throws Exception
     */
    public Map<String, Object> administOrgInfoQuery(Map<String, Object> mpParam) throws Exception {
        logger.info("开放平台--获取行政区机构信息--业务开始");
        //请求到三方系统的参数
		Map<String, Object> openParam = new HashMap<String, Object>();
		//版本
		openParam.put("versionName", dockInsideDirectcConfig.getHttpOpenVersionName());
		//字符编码
		openParam.put("encode", dockInsideDirectcConfig.getHttpEncode());
		//随机字符串 yyyyMMddHHmmssSSSSSS(20位)+00（2位数字、标识超时时间，单位：分钟（1分钟：01））+10位（随机数）
		openParam.put("nonceStr", super.getNonceStr("MSHOP0"));
		//渠道类型
		openParam.put("txnChannel", dockInsideDirectcConfig.getHttpOpenTxnChannel());
		//行政区代码
		openParam.put("areaNumber", (String)mpParam.get("areaNumber"));
		//请求流水号-用来查询日志
		openParam.put("queueNewsId", mpParam.get("queueNewsId"));
		//三方请求参数为json格式字符串
		String reqJson = JsonUtil.mapToJson(openParam);
		
		logger.info("金信微金融--对接服务层--金信微金融对接服务层内部直连服务群模块配置--开放平台--获取行政区机构信息--请求--实体--请求报文:" + reqJson);
        String respJson = LnrccHttpUtil.sendHttpEsb(dockInsideDirectcConfig.getHttpOpenUrl() + dockInsideDirectcConfig.getHttpOpenAdministOrgInfoQuery(), reqJson, dockInsideDirectcConfig.getHttpEncode(), dockInsideDirectcConfig.getHttpMessageFormat(), dockInsideDirectcConfig.getHttpTimeOut());
        logger.info("金信微金融--对接服务层--金信微金融对接服务层内部直连服务群模块配置--开放平台--获取行政区机构信息--应答--实体--应答报文:" + respJson);
        //respjson 返回 判断是否为空
        if(super.isEmpty(respJson)) {
        	logger.error("开放平台--获取行政区机构信息--返回respJson为空");
        	return null;
        }
        Map<String, Object> rspParam = JsonUtil.jsonToMap(respJson);
        //返回状态码
        String returnCode = (String)rspParam.get("returnCode");
        //业务状态码
        String subCode = (String)rspParam.get("subCode");
        logger.info("开放平台--获取行政区机构信息--业务结束");
        if(MessageConst.RETURN_CODE_0000000000.equals(returnCode) && MessageConst.RETURN_CODE_0.equals(subCode)) {
        	return rspParam;
        }else {
        	return null;
        }
    }
    
    /**
     * jiang66 2022-07-28 初版
     * @调用开放平台--设定行政区机构信息
     * @param mpParam 金信微金融--对接服务层--内部直连--开放平台--设定行政区机构信息--请求--实体
     *                {areaNumber：行政区代码；orgNo：机构号；longitude：经度；latitude：纬度}
     * @return rspParam 金信微金融--对接服务层--内部直连--开放平台--设定行政区机构信息--应答--实体
     * @throws Exception
     */
    public Map<String, Object> administOrgInfoSet(Map<String, Object> mpParam) throws Exception {
        logger.info("开放平台--设定行政区机构信息--业务开始");
        //请求到三方系统的参数
		Map<String, Object> openParam = new HashMap<String, Object>();
		//版本
		openParam.put("versionName", dockInsideDirectcConfig.getHttpOpenVersionName());
		//字符编码
		openParam.put("encode", dockInsideDirectcConfig.getHttpEncode());
		//随机字符串 yyyyMMddHHmmssSSSSSS(20位)+00（2位数字、标识超时时间，单位：分钟（1分钟：01））+10位（随机数）
		openParam.put("nonceStr", super.getNonceStr("MSHOP0"));
		//渠道类型
		openParam.put("txnChannel", dockInsideDirectcConfig.getHttpOpenTxnChannel());
		//行政区代码
		openParam.put("areaNumber", (String)mpParam.get("areaNumber"));
		//机构号
		openParam.put("orgNo", (String)mpParam.get("orgNo"));
		//经度
		openParam.put("longitude", (String)mpParam.get("longitude"));
		//纬度
		openParam.put("latitude", (String)mpParam.get("latitude"));
		//请求流水号-用来查询日志
		openParam.put("queueNewsId", mpParam.get("queueNewsId"));
		//三方请求参数为json格式字符串
		String reqJson = JsonUtil.mapToJson(openParam);
		
		logger.info("金信微金融--对接服务层--金信微金融对接服务层内部直连服务群模块配置--开放平台--设定行政区机构信息--请求--实体--请求报文:" + reqJson);
        String respJson = LnrccHttpUtil.sendHttpEsb(dockInsideDirectcConfig.getHttpOpenUrl() + dockInsideDirectcConfig.getHttpOpenAdministOrgInfoSet(), reqJson, dockInsideDirectcConfig.getHttpEncode(), dockInsideDirectcConfig.getHttpMessageFormat(), dockInsideDirectcConfig.getHttpTimeOut());
        logger.info("金信微金融--对接服务层--金信微金融对接服务层内部直连服务群模块配置--开放平台--设定行政区机构信息--应答--实体--应答报文:" + respJson);
        //respjson 返回 判断是否为空
        if(super.isEmpty(respJson)) {
        	logger.error("开放平台--设定行政区机构信息--返回respJson为空");
        	return null;
        }
        Map<String, Object> rspParam = JsonUtil.jsonToMap(respJson);
        //返回状态码
        String returnCode = (String)rspParam.get("returnCode");
        //业务状态码
        String subCode = (String)rspParam.get("subCode");
        logger.info("开放平台--设定行政区机构信息--业务结束");
        if(MessageConst.RETURN_CODE_0000000000.equals(returnCode) && MessageConst.RETURN_CODE_0.equals(subCode)) {
        	return rspParam;
        }else {
        	return null;
        }
    }
    
    /**
     * @jiang66 2022-08-02 v1.0 查询开放平台sdk调用模式
     * @调用开放平台--客户签约查询
     * @param mpParam 金信微金融--对接服务层--内部直连--开放平台--客户签约查询--请求--实体
     *                {mchntNo:商户号；custTokenId：客户唯一标识}
     * @return rspParam 金信微金融--对接服务层--内部直连--开放平台--客户签约查询--应答--实体
     *                {custName--客户姓名；certNo--证件号码；custSignCardInfo--客户签约卡信息}
     * @throws Exception
     */
    public Map<String, Object> getCustInfo(Map<String, Object> mpParam) throws Exception {
    	logger.info("开放平台--客户签约查询--业务开始--" + mpParam.toString());
    	// 返回响应集合
        Map<String, Object> mpResp = new HashMap<String, Object>();
        // sdk初始化
        OpenSDK.init(dockInsideDirectcConfig.getHttpOpenConf(), dockInsideDirectcConfig.getHttpOpenPriKey());
        // 客户签约卡列表查询0
        CstSgnQry cstSgnQry = new CstSgnQry();
        CstSgnQry.Request request = (CstSgnQry.Request) cstSgnQry.getReq();
        // mchntNo--商户号
        String mchntNo = (String)mpParam.get("mchntNo");
        request.setMrchNo(mchntNo);
        // custTokenId--客户唯一标识
        String custTokenId = (String)mpParam.get("custTokenId");
        request.setCstToken(custTokenId);
        //todo 查询签约卡类型（空-借记卡；02-信用卡；00全部）
        String cardType = (String) mpParam.get("cardType");
        request.setBnkCardTp(cardType);
        logger.info("金信微金融--对接服务层--金信微金融对接服务层内部直连服务群模块配置--开放平台--客户签约查询--请求--实体--请求报文:" + JsonUtils.objToJSON(request));
        OpenSDK.send(cstSgnQry);
        CstSgnQry.Response response = (CstSgnQry.Response) cstSgnQry.getResp();
        logger.info("金信微金融--对接服务层--金信微金融对接服务层内部直连服务群模块配置--开放平台--客户签约查询--应答--实体--应答报文:" + JsonUtils.objToJSON(response));
        // response 返回 判断是否为空
        if(super.isEmpty(response)) {
        	logger.error("开放平台--客户签约查询--业务结束--" + MessageConst.RETURN_MSG_2000000003);
        	// 返回状态码
            mpResp.put("errorCode", MessageConst.RETURN_CODE_1);
            // 业务状态码
            mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000000003);
    		return mpResp;
        }
        // 响应码 RspCd  000000 签约过并有卡信息
        String rspCd = response.getRspCd();
        if(!"000000".equals(rspCd)) {
        	logger.error("开放平台--客户签约查询--业务结束--" + MessageConst.RETURN_MSG_2000000003);
        	// 返回状态码
            mpResp.put("errorCode", MessageConst.RETURN_CODE_1);
            // 业务状态码
            mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000000003);
            return mpResp;
        }
    	// custName--客户姓名，脱敏客户姓名
    	mpResp.put("custName", response.getCstNm());
    	// certNo--证件号码
    	mpResp.put("certNo", response.getIdentNo());
    	// 手机号
    	mpResp.put("phone", response.getMblTel());
    	// 客户签约卡信息，返回前端使用
    	List<Map<String, Object>> custSignCardInfoList = new ArrayList<Map<String, Object>>();
    	
    	// custSignCardInfo--客户签约卡信息
    	List<CstSgnCardInfArr> cstSgnCardInfArr = response.getCstSgnCardInfArr();
		for(CstSgnCardInfArr cstSgnCardInf : cstSgnCardInfArr) {
			Map<String, Object> custSignCardInfo = new HashMap<String, Object>();
			// cardNoTokenId--签约卡号唯一标识
			String cardNoTokenId = cstSgnCardInf.getSgnCardNoToken();
			custSignCardInfo.put("cardNoTokenId", cardNoTokenId);
			// cardNo--签约卡号
			custSignCardInfo.put("cardNo", cstSgnCardInf.getSgnCardNo());
			// cardAgrBr--开户机构
			custSignCardInfo.put("cardAgrBr", cstSgnCardInf.getAcctOpnBrNo());
            // todo cardAgrBr--卡类型(04-信用卡主卡 05-信用卡附卡)
            custSignCardInfo.put("cardType", cstSgnCardInf.getBnkCardTp());
			// artiBrCode--法人机构
			custSignCardInfo.put("artiBrCode", cstSgnCardInf.getLglOrgNo());
			// artiCode--法人代码
			custSignCardInfo.put("artiCode", cstSgnCardInf.getLglCd());
			// artiAddr--法人简称
			custSignCardInfo.put("artiAddr", cstSgnCardInf.getLglShrtNm());
			// artiIcon--法人图标
			custSignCardInfo.put("artiIcon", cstSgnCardInf.getLglIcon());
			custSignCardInfoList.add(custSignCardInfo);
		}
		mpResp.put("custSignCardInfo", custSignCardInfoList);
		// 返回状态码
        mpResp.put("errorCode", MessageConst.RETURN_CODE_0);
        // 业务状态码
        mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000000001);
        logger.info("开放平台--客户签约查询--业务结束--" + MessageConst.RETURN_MSG_2000000001);
        return mpResp;
    }
    
    /**
     * jiang66 2022-08-01 初版
     * @调用开放平台sdk-获取客户卡余额
     * @param mpParam 金信微金融--对接服务层--内部直连--开放平台--获取获取客户卡余额--请求--实体
     *                {mchntNo：商户号；custTokenId：客户唯一标识；cardNoTokenId：签约卡号唯一标识}
     * @return rspParam 金信微金融--对接服务层--内部直连--开放平台--获取获取客户卡余额息--应答--实体
     *                {cardBalance：卡余额}
     * @throws Exception
     */
    public Map<String, Object> getCardBalance(Map<String, Object> mpParam) throws Exception {
        logger.info("开放平台--获取客户卡余额--业务开始--" + mpParam.toString());
        // 返回响应集合
        Map<String, Object> mpResp = new HashMap<String, Object>();
        // mchntNo：商户号
        String mchntNo = (String)mpParam.get("mchntNo");
        // custTokenId：客户唯一标识
        String custTokenId = (String)mpParam.get("custTokenId");
        // cardNoTokenId：签约卡号唯一标识 
        String cardNoTokenId = (String)mpParam.get("cardNoTokenId");
        //step1 根据mchntNo：商户号；custTokenId：客户唯一标识；cardNoTokenId：签约卡号唯一标识 获取redis中的完整卡号
        String cstAcctNo = (String) cacheInterface.hget(RedisKeyConst.DOCK_INSIDE_DIRECTC_OPEN_CUST_SIGN_INFO_KEY, 
        		RedisKeyConst.DOCK_INSIDE_DIRECTC_OPEN_CUST_SIGN_INFO_CARD_FIELD + mchntNo + ":" + custTokenId + ":" + cardNoTokenId);
        if(super.isEmpty(cstAcctNo)){
        	logger.info("开放平台--获取客户卡余额--业务结束--" + MessageConst.RETURN_MSG_2000000003);
            // 返回状态码
            mpResp.put("errorCode", MessageConst.RETURN_CODE_1);
            // 业务状态码
            mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000000003);
    		return mpResp;
        }
        // sdk初始化
        OpenSDK.init(dockInsideDirectcConfig.getHttpOpenConf(), dockInsideDirectcConfig.getHttpOpenPriKey());
        // 客户卡余额查询
        AcctAmtQry acctAmtQry = new AcctAmtQry();
        AcctAmtQry.Request request = (AcctAmtQry.Request) acctAmtQry.getReq();
        // MnpltTp--操作类型 A-查询验证
        request.setMnpltTp(dockInsideDirectcConfig.getHttpOpenMnpltTp());
        // cstAcctNo--客户账号
        request.setCstAcctNo(cstAcctNo);
        logger.info("金信微金融--对接服务层--金信微金融对接服务层内部直连服务群模块配置--开放平台--获取获取客户卡余额--请求--实体--请求报文:" + JsonUtils.objToJSON(request));
        OpenSDK.send(acctAmtQry);
        AcctAmtQry.Response response = (AcctAmtQry.Response) acctAmtQry.getResp();
        logger.info("金信微金融--对接服务层--金信微金融对接服务层内部直连服务群模块配置--开放平台--获取获取客户卡余额--应答--实体--应答报文:" + JsonUtils.objToJSON(response));
        // response 返回 判断是否为空
        if(super.isEmpty(response)) {
        	logger.info("开放平台--获取客户卡余额--业务结束--" + MessageConst.RETURN_MSG_2000000003);
        	// 返回状态码
            mpResp.put("errorCode", MessageConst.RETURN_CODE_1);
            // 业务状态码
            mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000000003);
    		return mpResp;
        }
        // 响应码 RspCd  000000 查询成功
        String rspCd = response.getRspCd();
        if(!"000000".equals(rspCd)) {
        	logger.info("开放平台--获取客户卡余额--业务结束--" + response.getRspInf());
        	// 返回状态码
            mpResp.put("errorCode", MessageConst.RETURN_CODE_1);
            // 业务状态码
            mpResp.put("errorMsg", response.getRspInf());
            return mpResp;
        }
    	// avlBal 可用余额
    	mpResp.put("cardBalance", super.getAmt(response.getAvlBal()));
    	// 开户行号
    	mpResp.put("openAcctLineNo", response.getBrNo());
    	// 开户行名称
    	mpResp.put("openAcctLineName", response.getBrNm());
    	// 开户日期
    	mpResp.put("openAcctDate", response.getAcctOpnDt());
    	// 账户状态
    	mpResp.put("acctStatus", response.getAcctSt());
    	// 账户类型
    	mpResp.put("acctType", response.getAccTp());
    	// 返回状态码
        mpResp.put("errorCode", MessageConst.RETURN_CODE_0);
        // 业务状态码
        mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000000001);
    	logger.info("开放平台--获取客户卡余额--业务结束--" + mpResp.toString());
        return mpResp;
    }
    
    /**
     * jiang66 2022-08-01 初版
     * @调用开放平台sdk-获取获取客户账户交易明细
     * @param mpParam 金信微金融--对接服务层--内部直连--开放平台--获取获取客户账户交易明细--请求--实体
     *                {mchntNo：商户号；custTokenId：客户唯一标识；cardNoTokenId：签约卡号唯一标识；timeSegmt：时间段 0-日期 1-本周 2-本月 3-近半年；pageNo：页号；pageSize：页件数}
     * @return rspParam 金信微金融--对接服务层--内部直连--开放平台--获取获取客户账户交易明细--应答--实体
     *                {transDetailedList：交易明细列表}
     * @throws Exception
     */
    public Map<String, Object> getCardTransList(Map<String, Object> mpParam) throws Exception {
        logger.info("开放平台--获取获取客户账户交易明细--业务开始--" + mpParam.toString());
        // 返回响应集合
        Map<String, Object> mpResp = new HashMap<String, Object>();
        // mchntNo：商户号
        String mchntNo = (String)mpParam.get("mchntNo");
        // custTokenId：客户唯一标识
        String custTokenId = (String)mpParam.get("custTokenId");
        // cardNoTokenId：签约卡号唯一标识
        String cardNoTokenId = (String)mpParam.get("cardNoTokenId");
        //step1 根据mchntNo：商户号；custTokenId：客户唯一标识；cardNoTokenId：签约卡号唯一标识 获取redis中的完整卡号
        String acctNo = (String) cacheInterface.hget(RedisKeyConst.DOCK_INSIDE_DIRECTC_OPEN_CUST_SIGN_INFO_KEY, 
        		RedisKeyConst.DOCK_INSIDE_DIRECTC_OPEN_CUST_SIGN_INFO_CARD_FIELD + mchntNo + ":" + custTokenId + ":" + cardNoTokenId);
        if (super.isEmpty(acctNo)) {
        	logger.info("开放平台--获取获取客户账户交易明细--业务结束--" + MessageConst.RETURN_MSG_2000000003);
        	// 返回状态码
            mpResp.put("errorCode", MessageConst.RETURN_CODE_1);
            // 业务状态码
            mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000000003);
    		return mpResp;
        }
        // step2 时间段处理，转为开始日期结束日期 0-日期 1-7天 2-近30天 3-近半年（getCompareDate）
        // strtDt--开始日期
        String strtDt = "";
        // endDt--结束日期
        String endDt = "";
        // timeSegmt：时间段 0-日期 1-本周 2-本月 3-近半年，当为0-日期时 开始日期和结束日期起作用.
        String timeSegmt = (String)mpParam.get("timeSegmt");
        if("0".equals(timeSegmt)) {
        	// strtDt--开始日期
            strtDt = (String)mpParam.get("beginDate");
            // endDt--结束日期
            endDt = (String)mpParam.get("endDate");
        }else {
            String format = "yyyyMMdd";
        	String curDate = super.getDate();
        	// 根据各个环境不同，计算核心实际日期
        	if (dockInsideDirectcConfig.getSettleDateDiffDiffCount() != 0) {
            	curDate = super.getCompareDate(curDate, format, 4, true, dockInsideDirectcConfig.getSettleDateDiffDiffCount());
        	}
            int timeOut = getTimeOut(timeSegmt);
            // strtDt--开始日期
            strtDt = super.getCompareDate(curDate, format, 4, false, timeOut);
            // endDt--结束日期
            endDt = curDate;
        }
        // step3 分页数据转为 起始笔数和查询笔数
        // 页号
        String pageNo = (String)mpParam.get("pageNo");
        // 页件数
        String pageSize = (String)mpParam.get("pageSize");
        // strtNum--起始笔数
        String strtNum = super.beginRow(pageNo, pageSize);
        // qryNum--查询笔数
        String qryNum = pageSize;
        
        // sdk初始化
        OpenSDK.init(dockInsideDirectcConfig.getHttpOpenConf(), dockInsideDirectcConfig.getHttpOpenPriKey());
        // 账户交易明细查询
        AcctTxnQry acctTxnQry = new AcctTxnQry();
        AcctTxnQry.Request request = (AcctTxnQry.Request) acctTxnQry.getReq();
        // acctNo--客户账号
        request.setAcctNo(acctNo);
        // strtDt--开始日期
        request.setStrtDt(strtDt);
        // endDt--结束日期
        request.setEndDt(endDt);
        // strtNum--起始笔数
        request.setStrtNum(strtNum);
        // qryNum--查询笔数
        request.setQryNum(qryNum);
        
        logger.info("金信微金融--对接服务层--金信微金融对接服务层内部直连服务群模块配置--开放平台--获取获取客户账户交易明细--请求--实体--请求报文:" + JsonUtils.objToJSON(request));
        OpenSDK.send(acctTxnQry);
        AcctTxnQry.Response response = (AcctTxnQry.Response) acctTxnQry.getResp();
        logger.info("金信微金融--对接服务层--金信微金融对接服务层内部直连服务群模块配置--开放平台--获取获取客户账户交易明细--应答--实体--应答报文:" + JsonUtils.objToJSON(response));
        // response 返回 判断是否为空
        if(super.isEmpty(response)) {
        	logger.info("开放平台--获取获取客户账户交易明细--业务结束--" + MessageConst.RETURN_MSG_2000000003);
        	// 返回状态码
            mpResp.put("errorCode", MessageConst.RETURN_CODE_1);
            // 业务状态码
            mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000000003);
    		return mpResp;
        }
        // 响应码 RspCd  000000 签约过并有卡信息
        String rspCd = response.getRspCd();
        if(!"000000".equals(rspCd)) {
        	logger.info("开放平台--获取获取客户账户交易明细--业务结束--" + response.getRspInf());
        	// 返回状态码
            mpResp.put("errorCode", MessageConst.RETURN_CODE_1);
            // 业务状态码
            mpResp.put("errorMsg", response.getRspInf());
            return mpResp;
        }
    	// 账户交易明细
    	List<Map<String, Object>> transDetailedList = new ArrayList<Map<String, Object>>();
    	// TxnDtlArr--交易明细数组
    	List<TxnDtlArr> txnDtlArr= response.getTxnDtlArr();
    	if(super.isEmpty(txnDtlArr)) {
        	logger.info("开放平台--获取获取客户账户交易明细--业务结束--" + MessageConst.RETURN_MSG_2000120002);
    		// 返回状态码
            mpResp.put("errorCode", MessageConst.RETURN_CODE_0);
            // 业务状态码
            mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000120002);
    		return mpResp;
    	}
    	for(TxnDtlArr txnDtlInf : txnDtlArr) {
			Map<String, Object> transDetailedInfo = new HashMap<String, Object>();
			// transDate--交易日期-清算日期
//			transDetailedInfo.put("transDate", txnDtlInf.getTxnDt());
			transDetailedInfo.put("transDate", super.formatDate(txnDtlInf.getTxnTm(), "yyyyMMddHHmmssSSS", "yyyy年MM月dd日"));
			// transTime--交易时间20220805 152121 278
			transDetailedInfo.put("transTime", super.formatDate(txnDtlInf.getTxnTm(), "yyyyMMddHHmmssSSS", "HH:mm:ss"));
			// transSeq--交易流水
			transDetailedInfo.put("transSeq", txnDtlInf.getTxnFlwNo());
			// transAmt--交易金额
			transDetailedInfo.put("transAmt", super.getAmt(txnDtlInf.getTxnAmt()));
			// 账户余额
			transDetailedInfo.put("acctBalance", super.getAmt(txnDtlInf.getAcctBal()));
			// 交易类型 拿核心的借贷标识，0-借；1-贷  更改为码值形式
//			String tranTypeName = CommonsConst.TRAN_TYPE_NAME.get(txnDtlInf.getDataFlg());
//			transDetailedInfo.put("transType", super.isEmpty(tranTypeName) ? CommonsConst.TRAN_TYPE_NAME_DEFAULT : tranTypeName);
			transDetailedInfo.put("transType", txnDtlInf.getDataFlg());
			// digestDesc--摘要描述
			transDetailedInfo.put("digestDesc", txnDtlInf.getSmyDesc());
			// otherpAcctNo--对方账号
			transDetailedInfo.put("otherpAcctNo", super.tuomin(txnDtlInf.getIntAcctNo()));
			// otherpAcctName--对方帐户名
			transDetailedInfo.put("otherpAcctName", super.tuomin(txnDtlInf.getIntAcctNm()));
			transDetailedList.add(transDetailedInfo);
		}
    	mpResp.put("transDetailedList", transDetailedList);
    	// 返回状态码
        mpResp.put("errorCode", MessageConst.RETURN_CODE_0);
        // 业务状态码
        mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000000001);
    	logger.info("开放平台--获取获取客户账户交易明细--业务结束--" + MessageConst.RETURN_MSG_2000000001);
        return mpResp;
    }
    
    /**
     * jiang66 2022-09-29 初版
     * @调用开放平台sdk-获取客户卡号随机TOKEN
     * @param mpParam 金信微金融--对接服务层--内部直连--开放平台--获取获取客户卡余额--请求--实体
     *                {mchntNo：商户号；custTokenId：客户唯一标识；cardNoTokenId：签约卡号唯一标识}
     * @return rspParam 金信微金融--对接服务层--内部直连--开放平台--获取获取客户卡余额息--应答--实体
     *                {signCardNoRandomId：签约卡号随机ID}
     * @throws Exception
     */
    public Map<String, Object> getCustCardNoRandomToken(Map<String, Object> mpParam) throws Exception {
    	logger.info("开放平台--获取客户卡号随机TOKEN--业务开始--" + mpParam.toString());
        // 返回响应集合
        Map<String, Object> mpResp = new HashMap<String, Object>();
        // mchntNo：商户号
        String mchntNo = (String)mpParam.get("mchntNo");
        // custTokenId：客户唯一标识
        String custTokenId = (String)mpParam.get("custTokenId");
        // cardNoTokenId：签约卡号唯一标识
        String cardNoTokenId = (String)mpParam.get("cardNoTokenId");

     	// 签约卡号随机ID
     	String signCardNoRandomId = "";
     	// 调用开发平台sdk 获取客户签约卡号随机ID
     	// sdk初始化
        OpenSDK.init(dockInsideDirectcConfig.getHttpOpenConf(), dockInsideDirectcConfig.getHttpOpenPriKey());
        // 获取客户卡号随机TOKEN（电子回单）
        GetCstCardRandomToken getCstCardRandomToken = new GetCstCardRandomToken();
        GetCstCardRandomToken.Request request = (GetCstCardRandomToken.Request) getCstCardRandomToken.getReq();
        // 商户号
        request.setMrchNo(mchntNo);
        // 客户唯一标识
        request.setCstToken(custTokenId);;
        // 签约卡号唯一标识
        request.setRndmFctrToken(cardNoTokenId);;
        
        logger.info("金信微金融--对接服务层--金信微金融对接服务层内部直连服务群模块配置--开放平台--获取客户卡号随机TOKEN--请求--实体--请求报文:" + JsonUtils.objToJSON(request));
        OpenSDK.send(getCstCardRandomToken);
        GetCstCardRandomToken.Response response = (GetCstCardRandomToken.Response) getCstCardRandomToken.getResp();
        logger.info("金信微金融--对接服务层--金信微金融对接服务层内部直连服务群模块配置--开放平台--获取客户卡号随机TOKEN--应答--实体--应答报文:" + JsonUtils.objToJSON(response));
        // response 返回 判断是否为空
        if(super.isEmpty(response)) {
        	logger.info("开放平台--获取客户卡号随机TOKEN--业务结束--" + MessageConst.RETURN_MSG_2000000003);
        	// 返回状态码
            mpResp.put("errorCode", MessageConst.RETURN_CODE_1);
            // 业务状态码
            mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000000003);
    		return mpResp;
        }
        //签约卡号随机ID
        signCardNoRandomId = response.getSgnCardNoId();
     	mpResp.put("signCardNoRandomId", signCardNoRandomId);
     	// 返回状态码
        mpResp.put("errorCode", MessageConst.RETURN_CODE_0);
        // 业务状态码
        mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000000001);
     	logger.info("开放平台--获取客户卡号随机TOKEN--业务结束--" + MessageConst.RETURN_MSG_2000000001);
        return mpResp;
    }
    
    /**
         * 牟林 2022-11-08 
     * @调用开放平台-获取生活缴费列表
     * @param mpParam 金信微金融--对接服务层--内部直连--开放平台--获取生活缴费列表--请求--实体
     *                {branchId：法人机构号}
     * @return rspParam 金信微金融--对接服务层--内部直连--开放平台--获取获取客户卡余额息--应答--实体
     *                {lifePayList：生活缴费列表}
     * @throws Exception
     */
    public Map<String, Object> getLifePaytalInfoList(Map<String, Object> mpParam) throws Exception {
        logger.info("开放平台--获取生活缴费列表信息--业务开始--" + mpParam.toString());
        // 返回响应集合
        Map<String, Object> mpResp = new HashMap<String, Object>();
        // branchId：法人机构号
        String branchId = (String)mpParam.get("branchId");
    	// 生活缴费列表
    	List<Map<String, Object>> lifePaytalInfoList = new ArrayList<Map<String, Object>>();
    	
     	// sdk初始化
        OpenSDK.init(dockInsideDirectcConfig.getHttpOpenConf(), dockInsideDirectcConfig.getHttpOpenPriKey());
    	GetPayFeeListQry getPayFeeListQry = new GetPayFeeListQry();
    	GetPayFeeListQry.Request request = (GetPayFeeListQry.Request) getPayFeeListQry.getReq();
    	request.setBrNo(branchId);
        logger.info("金信微金融--对接服务层--金信微金融对接服务层内部直连服务群模块配置--开放平台--获取生活缴费列表信息--请求--实体--请求报文:" + JsonUtils.objToJSON(request));
        OpenSDK.send(getPayFeeListQry);
    	GetPayFeeListQry.Response response = (GetPayFeeListQry.Response) getPayFeeListQry.getResp();
        logger.info("金信微金融--对接服务层--金信微金融对接服务层内部直连服务群模块配置--开放平台--获取生活缴费列表信息--应答--实体--应答报文:" + JsonUtils.objToJSON(response));
    	
        // response 返回 判断是否为空
        if(super.isEmpty(response)) {
        	logger.info("开放平台--获取生活缴费列表信息--业务结束--" + MessageConst.RETURN_MSG_2000000003);
        	// 返回状态码
            mpResp.put("errorCode", MessageConst.RETURN_CODE_1);
            // 业务状态码
            mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000000003);
    		return mpResp;
        }
        // 响应码 
        String rspCd = response.getRspCd();
        if(!"0000000000".equals(rspCd)) {
        	logger.info("开放平台--获取生活缴费列表信息--业务结束--" + response.getRspInf());
        	// 返回状态码
            mpResp.put("errorCode", MessageConst.RETURN_CODE_1);
            // 业务状态码
            mpResp.put("errorMsg", response.getRspInf());
            return mpResp;
        }
        List<PdListArr> pdListArr= response.getPdListArrs();
    	if(super.isEmpty(pdListArr)) {
        	logger.info("开放平台--获取生活缴费列表信息--业务结束--" + MessageConst.RETURN_MSG_2000120002);
    		// 返回状态码
            mpResp.put("errorCode", MessageConst.RETURN_CODE_0);
            // 业务状态码
            mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000120002);
    		return mpResp;
    	}
    	for(PdListArr pdListInf : pdListArr) {
			Map<String, Object> lifePaytalInfo = new HashMap<String, Object>();
			// stmtId--账单ID
			lifePaytalInfo.put("stmtId", pdListInf.getStmtId());
			// stmtNm--账单名称
			lifePaytalInfo.put("stmtNm", pdListInf.getStmtNm());
			// itmNm--项目名称
			lifePaytalInfo.put("itmNm", pdListInf.getItmNm());
			// itmId--项目ID
			lifePaytalInfo.put("itmId", pdListInf.getItmId());
			// 添加信息
			lifePaytalInfoList.add(lifePaytalInfo);
		}
    	mpResp.put("lifePaytalInfoList", lifePaytalInfoList);
     	// 返回状态码
        mpResp.put("errorCode", MessageConst.RETURN_CODE_0);
        // 业务状态码
        mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000000001);
     	logger.info("开放平台--获取生活缴费列表信息--业务结束--" + MessageConst.RETURN_MSG_2000000001);
        return mpResp;
    }
	
	/**
	 * 牟林 2023-03-14 
	 * @调用开放平台SDK-同步快捷支付客户签约数据
	 * @param mpParam 金信微金融--对接服务层--内部直连--开放平台--获取客户定期存款列表--请求--实体
	 *                {}
	 * @return rspParam 金信微金融--对接服务层--内部直连--开放平台--获取客户定期存款列表--应答--实体
	 *                {custSignDataList：客户签约数据列表}
	 * @throws Exception
	 */
	public Map<String, Object> getSyncQuickPayCustSignData(Map<String, Object> mpParam) throws Exception {
	    logger.info("开放平台--同步快捷支付客户签约数据--业务开始--" + mpParam.toString());
	    // 返回响应集合
	    Map<String, Object> mpResp = new HashMap<String, Object>();
	    List<Map<String, Object>> syncQuickPayCustSignDataList = new ArrayList<Map<String, Object>>();
	    
	 	// sdk初始化
	    OpenSDK.init(dockInsideDirectcConfig.getHttpOpenConf(), dockInsideDirectcConfig.getHttpOpenPriKey());
	    SyncQuickPayCstSignData syncQuickPayCstSignData = new SyncQuickPayCstSignData();
	    SyncQuickPayCstSignData.Request request = (SyncQuickPayCstSignData.Request) syncQuickPayCstSignData.getReq();
	    request.setMrchNo((String)mpParam.get("mrchN"));
	    request.setSysDt((String)mpParam.get("sysDt"));
	    logger.info("金信微金融--对接服务层--金信微金融对接服务层内部直连服务群模块配置--开放平台--同步快捷支付客户签约数据--请求--实体--请求报文:" + JsonUtils.objToJSON(request));
	    OpenSDK.send(syncQuickPayCstSignData);
	    SyncQuickPayCstSignData.Response response = (SyncQuickPayCstSignData.Response) syncQuickPayCstSignData.getResp();
	    logger.info("金信微金融--对接服务层--金信微金融对接服务层内部直连服务群模块配置--开放平台--同步快捷支付客户签约数据--应答--实体--应答报文:" + JsonUtils.objToJSON(response));
		
	    // response 返回 判断是否为空
	    if(super.isEmpty(response)) {
	    	logger.info("开放平台--同步快捷支付客户签约数据--业务结束--" + MessageConst.RETURN_MSG_2000000003);
	    	// 返回状态码
	        mpResp.put("errorCode", MessageConst.RETURN_CODE_1);
	        // 业务状态码
	        mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000000003);
			return mpResp;
	    }
	    // 响应码 
	    String rspCd = response.getRspCd();
	    if(!"0000000000".equals(rspCd)) {
	    	logger.info("开放平台--同步快捷支付客户签约数据--业务结束--" + response.getRspInf());
	    	// 返回状态码
	        mpResp.put("errorCode", MessageConst.RETURN_CODE_1);
	        // 业务状态码
	        mpResp.put("errorMsg", response.getRspInf());
	        return mpResp;
	    }
	    List<com.lnrcb.open.bsn.mshop.syncquickpaycstsigndata.PdListArr> pdListArr = response.getPdListArrs();
//		if(super.isEmpty(pdListArr) || pdListArr.size() == 0) {
//	    	logger.info("开放平台--同步快捷支付客户签约数据--同步数据为空--业务结束--" + MessageConst.RETURN_MSG_2000120002);
//			// 返回状态码
//	        mpResp.put("errorCode", MessageConst.RETURN_CODE_0);
//	        // 业务状态码
//	        mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000120002);
//			return mpResp;
//		}
	    
	    if(super.isNotEmpty(pdListArr) || pdListArr.size() > 0) {
			for (com.lnrcb.open.bsn.mshop.syncquickpaycstsigndata.PdListArr pdMapArr : pdListArr) {
				Map<String, Object> inputMap = new HashMap<String, Object>();
				inputMap.put("wechatUniqueIdent", pdMapArr.getId());
				inputMap.put("userSname", pdMapArr.getCstNm());
				inputMap.put("pidNo", pdMapArr.getIdentNo());
				inputMap.put("phone", pdMapArr.getMblNo());
				inputMap.put("belongCustMng", pdMapArr.getCstMngNo());;
				syncQuickPayCustSignDataList.add(inputMap);
			}
	    }

		mpResp.put("syncQuickPayCustSignDataList", syncQuickPayCustSignDataList);
	 	// 返回状态码
	    mpResp.put("errorCode", MessageConst.RETURN_CODE_0);
	    // 业务状态码
	    mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000000001);
	 	logger.info("开放平台--同步快捷支付客户签约数据--业务结束--" + MessageConst.RETURN_MSG_2000000001 + mpResp.toString());
	    return mpResp;
	}
	
	/**
	  *  牟林 2023-08-09 
	 * @调用开放平台SDK-查询全部渠道定期存款数据
	 * @param mpParam 金信微金融--对接服务层--内部直连--开放平台--涉密功能安全校验--请求--实体
	 *                {mchntNo:商户号；custTokenId：客户唯一标识}
	 * @return rspParam 金信微金融--对接服务层--内部直连--开放平台--涉密功能安全校验--应答--实体
	 *                {custRegularDepositList：客户定期存款列表}
	 * @throws Exception
	 */
	public Map<String, Object> selectAllChannelRegularDepositList(String mchntNo, String custTokenId) throws Exception {
	    logger.info("开放平台--涉密功能安全校验--业务开始--mchntNo:" + mchntNo + "--custTokenId:" + custTokenId);
	    // 返回响应集合
	    Map<String, Object> mpResp = new HashMap<String, Object>();
	    List<Map<String, Object>> custRegularDepositList = new ArrayList<>();
	    // sdk初始化
	    OpenSDK.init(dockInsideDirectcConfig.getHttpOpenConf(), dockInsideDirectcConfig.getHttpOpenPriKey());
	    GetCstDepListQry getCstDepListQry = new GetCstDepListQry();
	    GetCstDepListQry.Request request = (GetCstDepListQry.Request) getCstDepListQry.getReq();
	    request.setCstToken(custTokenId);
		request.setMrchNo(mchntNo);
	    logger.info("金信微金融--对接服务层--金信微金融对接服务层内部直连服务群模块配置--开放平台--获取客户定期存款列表信息--请求--实体--请求报文:" + JsonUtils.objToJSON(request));
	    OpenSDK.send(getCstDepListQry);
	    GetCstDepListQry.Response response = (GetCstDepListQry.Response) getCstDepListQry.getResp();
	    logger.info("金信微金融--对接服务层--金信微金融对接服务层内部直连服务群模块配置--开放平台--获取客户定期存款列表信息--应答--实体--应答报文:" + JsonUtils.objToJSON(response));
		
	    // response 返回 判断是否为空
	    if(super.isEmpty(response)) {
	    	logger.info("开放平台--获取客户定期存款列表信息--业务结束--" + MessageConst.RETURN_MSG_2000000003);
	    	// 返回状态码
	        mpResp.put("errorCode", MessageConst.RETURN_CODE_1);
	        // 业务状态码
	        mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000000003);
			return mpResp;
	    }
	    // 响应码 
	    String rspCd = response.getRspCd();
	    if(!"0000000000".equals(rspCd)) {
	    	logger.info("开放平台--获取客户定期存款列表信息--业务结束--" + response.getRspInf());
	    	// 返回状态码
	        mpResp.put("errorCode", MessageConst.RETURN_CODE_1);
	        // 业务状态码
	        mpResp.put("errorMsg", response.getRspInf());
	        return mpResp;
	    }
	    List<com.lnrcb.open.bsn.mshop.getcstdeplistqry.PdListArr> pdListArr = (List<com.lnrcb.open.bsn.mshop.getcstdeplistqry.PdListArr>)response.getPdListArrs();
		if(super.isEmpty(pdListArr) || pdListArr.size() == 0) {
	    	logger.info("开放平台--获取客户定期存款列表信息--业务结束--" + MessageConst.RETURN_MSG_2000120002);
			// 返回状态码
	        mpResp.put("errorCode", MessageConst.RETURN_CODE_0);
	        // 业务状态码
	        mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000120002);
			return mpResp;
		}
		for (com.lnrcb.open.bsn.mshop.getcstdeplistqry.PdListArr pdMapArr : pdListArr) {
			Map<String, Object> inputMap = new HashMap<String, Object>();
			// 公共key
			inputMap.put("term_acct_no", super.tuomin(pdMapArr.getCstNo()));
			inputMap.put("balance", pdMapArr.getAcctBal());
			inputMap.put("open_date", super.formatDate(pdMapArr.getBegDt(), "yyyyMMdd", "yyyy-MM-dd"));
			inputMap.put("expire_date", super.formatDate(pdMapArr.getEndDt(), "yyyyMMdd", "yyyy-MM-dd"));
			inputMap.put("term_acct_serno", super.tuomin(pdMapArr.getAcctSubNo()));
			inputMap.put("prod_code", pdMapArr.getPdCd());
			inputMap.put("prod_name", pdMapArr.getPdDsc());
			inputMap.put("open_org_no", pdMapArr.getAcctOpnBnkCd());
			inputMap.put("rate", new BigDecimal(pdMapArr.getExecIntRate()).stripTrailingZeros().toPlainString());
			// 特有key
			inputMap.put("liabilitAcctNo", super.tuomin(pdMapArr.getCardNo()));
			inputMap.put("currencCode", pdMapArr.getCode());
			inputMap.put("depositPeriod", pdMapArr.getDepTrm());
			custRegularDepositList.add(inputMap);
		}
    	logger.info("获取全部渠道客户定期存款列表信息业务结束--" + custRegularDepositList.toString());
		// 定期存款列表
        mpResp.put("custRegularDepositList", custRegularDepositList);
	 	// 返回状态码
	    mpResp.put("errorCode", MessageConst.RETURN_CODE_0);
	    // 业务状态码
	    mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000000001);
	    return mpResp;
	}
	
	/**
	  *  牟林 2023-06-16 
	 * @调用开放平台SDK-涉密功能安全校验
	 * @param mpParam 金信微金融--对接服务层--内部直连--开放平台--涉密功能安全校验--请求--实体
	 *                {mchntNo:商户号；custTokenId：客户唯一标识；secCheckIdent安全校验标识}
	 * @return rspParam 金信微金融--对接服务层--内部直连--开放平台--涉密功能安全校验--应答--实体
	 *                {True：通过；False：不通过}
	 * @throws Exception
	 */
	public boolean invsrFuncPayPassCheck(String mchntNo, String custTokenId, String secCheckIdent) throws Exception {
	    logger.info("开放平台--涉密功能安全校验--业务开始--mchntNo:" + mchntNo + "--custTokenId:" + custTokenId + "--secCheckIdent:" + secCheckIdent);
	    boolean bl = false;
	    
	 	// sdk初始化
	    OpenSDK.init(dockInsideDirectcConfig.getHttpOpenConf(), dockInsideDirectcConfig.getHttpOpenPriKey());
	    SafetyCheck safetyCheck = new SafetyCheck();
	    SafetyCheck.Request request = (SafetyCheck.Request) safetyCheck.getReq();
	    request.setMrchNo(mchntNo);
	    request.setCstToken(custTokenId);
	    request.setFlag(secCheckIdent);
	    logger.info("金信微金融--对接服务层--金信微金融对接服务层内部直连服务群模块配置--开放平台--涉密功能安全校验--请求--实体--请求报文:" + JsonUtils.objToJSON(request));
	    OpenSDK.send(safetyCheck);
	    SafetyCheck.Response response = (SafetyCheck.Response) safetyCheck.getResp();
	    logger.info("金信微金融--对接服务层--金信微金融对接服务层内部直连服务群模块配置--开放平台--涉密功能安全校验--应答--实体--应答报文:" + JsonUtils.objToJSON(response));
		
	    // response 返回 判断是否为空
	    if(super.isEmpty(response)) {
	    	logger.info("开放平台--涉密功能安全校验--业务结束--SDK应答报文为空");
			return bl;
	    }
	    
	    // 校验错误码
	    if ("000000".equals((String)response.getRspCd())) {
	    	logger.info("开放平台--获取客户定期存款列表信息--业务结束--安全校验成功");
			return true;
	    }

	 	logger.info("开放平台--涉密功能安全校验--业务结束--" + MessageConst.RETURN_MSG_2000000006);
	    return bl;
	}

    /**
     * .
     * Description  开放平台-发送客户手机号验证码
     * @Author  Yu Jiao
     * @Date  2024/9/9 13:58
     * @param mpParam 入参
     * @return java.util.Map<java.lang.String,java.lang.Object>
     */
    public Map<String, Object> sendCreditCardReservePhoneVerCode(Map<String, Object> mpParam) throws Exception {
        //手机号TokenId
        String phoneTokenId = (String) mpParam.get("phoneTokenId");
        // mchntNo：商户号
        String mchntNo = (String) mpParam.get("mchntNo");
        //短信标识
        String messageFlag = (String) mpParam.get("messageFlag");
        //发送机构
        String sendOrg = (String) mpParam.get("sendOrg");
        //获取手机号
        String phone = (String) cacheInterface.hget(RedisKeyConst.CON_APP_CUST_APPLET_CREDIT_CARD_PHONE_KEY,
                RedisKeyConst.CON_APP_CUST_APPLET_CREDIT_CARD_PHONE_FIELD + ":" + mchntNo + ":" + phoneTokenId);

        logger.info("开放平台--发送手机验证码--业务开始");
        //请求到三方系统的参数
        Map<String, Object> openParam = new HashMap<String, Object>();
        //版本
        openParam.put("versionName", dockInsideDirectcConfig.getHttpOpenVersionName());
        //字符编码
        openParam.put("encode", dockInsideDirectcConfig.getHttpEncode());
        //随机字符串 yyyyMMddHHmmssSSSSSS(20位)+00（2位数字、标识超时时间，单位：分钟（1分钟：01））+10位（随机数）
        openParam.put("nonceStr", super.getNonceStr("MSHOP0"));
        //渠道类型
        openParam.put("txnChannel", dockInsideDirectcConfig.getHttpOpenTxnChannel());
        //手机号
        openParam.put("phone", phone);
        //发送方编号
        openParam.put("sendNo", mchntNo);
        //短信标识
        openParam.put("messageFlag", messageFlag);
        //发送机构
        openParam.put("openBrc", super.isEmpty(sendOrg)? "0060" : sendOrg);
        //三方请求参数为json格式字符串
        String reqJson = JsonUtil.mapToJson(openParam);

        logger.info("金信微金融--对接服务层--金信微金融对接服务层内部直连服务群模块配置--开放平台--发送手机验证码--请求--实体--请求报文:" + reqJson);
        String respJson = LnrccHttpUtil.sendHttpEsb(dockInsideDirectcConfig.getHttpOpenUrl() + dockInsideDirectcConfig.getHttpOpenSndMsgVerfNo(), reqJson, dockInsideDirectcConfig.getHttpEncode(), dockInsideDirectcConfig.getHttpMessageFormat(), dockInsideDirectcConfig.getHttpTimeOut());
        logger.info("金信微金融--对接服务层--金信微金融对接服务层内部直连服务群模块配置--开放平台--发送手机验证码--应答--实体--应答报文:" + respJson);
        //respjson 返回 判断是否为空
        if(super.isEmpty(respJson)) {
            logger.error("开放平台--获取行政区机构信息--返回respJson为空");
            return null;
        }
        Map<String, Object> rspParam = JsonUtil.jsonToMap(respJson);
        Map<String, Object> respParam = new HashMap<>();
        //返回状态码
        String returnCode = (String)rspParam.get("returnCode");
        //业务状态码
        String subCode = (String)rspParam.get("subCode");
        logger.info("开放平台--发送手机验证码--业务结束");
        if(MessageConst.RETURN_CODE_0000000000.equals(returnCode) && MessageConst.RETURN_CODE_0.equals(subCode)) {
            respParam.put("errorCode", MessageConst.RETURN_CODE_0);
            respParam.put("errorMsg", MessageConst.RETURN_MSG_2000000001);
            respParam.put("smsTokenId", (String)rspParam.get("tokenId"));
            return respParam;
        }else {
            return null;
        }
    }

    /**
     * .
     * Description  开放平台-验证手机验证码
     * @Author  Zhang YiLong modyfu by nty 20240115
     * @Date  2024/9/10 13:58
     * @param mpParam 入参
     * @return java.util.Map<java.lang.String,java.lang.Object>
     */
    public Map<String, Object> verPhoneVerCode(Map<String, Object> mpParam) throws Exception {
        // mchntNo：商户号
        String mchntNo = (String) mpParam.get("mchntNo");
//        //手机号TokenId
//        String phoneTokenId=(String) mpParam.get("phoneTokenId");
        // 手机号
        String phone = (String) mpParam.get("phone");
        //短信唯一标识
        String smsTokenId=(String) mpParam.get("smsTokenId");
        //短信验证码
        String smsVerCode=(String) mpParam.get("smsVerCode");
//        //获取手机号
//        String phone = (String) cacheInterface.hget(RedisKeyConst.CON_APP_CUST_APPLET_COMMON_MSG_TOKEN_KEY,
//                RedisKeyConst.CON_APP_CUST_APPLET_COMMON_MSG_TOKEN_FIELD + ":" + mchntNo + ":" + smsTokenId);

        logger.info("开放平台--验证手机验证码--业务开始");
        //请求到三方系统的参数
        Map<String, Object> openParam = new HashMap<String, Object>();
        //版本
        openParam.put("versionName", dockInsideDirectcConfig.getHttpOpenVersionName());
        //字符编码
        openParam.put("encode", dockInsideDirectcConfig.getHttpEncode());
        //随机字符串 yyyyMMddHHmmssSSSSSS(20位)+00（2位数字、标识超时时间，单位：分钟（1分钟：01））+10位（随机数）
        openParam.put("nonceStr", super.getNonceStr("MSHOP0"));
        //渠道类型
        openParam.put("txnChannel", dockInsideDirectcConfig.getHttpOpenTxnChannel());
        //手机号
        openParam.put("phone", phone);
        //短信唯一标识
        openParam.put("smsTokenId", smsTokenId);
        //短信验证码
        openParam.put("smsVerCode", smsVerCode);
        //三方请求参数为json格式字符串
        String reqJson = JsonUtil.mapToJson(openParam);
        logger.info("金信微金融--对接服务层--金信微金融对接服务层内部直连服务群模块配置--开放平台--验证手机验证码--请求--实体--请求报文:" + reqJson);
        String respJson = LnrccHttpUtil.sendHttpEsb(dockInsideDirectcConfig.getHttpOpenUrl() + dockInsideDirectcConfig.getHttpOpenVerfMsgVerfNo(), reqJson, dockInsideDirectcConfig.getHttpEncode(), dockInsideDirectcConfig.getHttpMessageFormat(), dockInsideDirectcConfig.getHttpTimeOut());
        logger.info("金信微金融--对接服务层--金信微金融对接服务层内部直连服务群模块配置--开放平台--验证手机验证码--应答--实体--应答报文:" + respJson);
        //respjson 返回 判断是否为空
        if(super.isEmpty(respJson)) {
            logger.error("开放平台--获取行政区机构信息--返回respJson为空");
            return null;
        }
        Map<String, Object> rspParam = JsonUtil.jsonToMap(respJson);
        Map<String, Object> respParam = new HashMap<>();
        //返回状态码
        String returnCode = (String)rspParam.get("returnCode");
        //业务状态码
        String subCode = (String)rspParam.get("subCode");
        logger.info("开放平台--发送手机验证码--业务结束");
        if(MessageConst.RETURN_CODE_0000000000.equals(returnCode) && MessageConst.RETURN_CODE_0.equals(subCode)) {
            respParam.put("errorCode", MessageConst.RETURN_CODE_0);
            respParam.put("errorMsg", MessageConst.RETURN_MSG_2000000001);
            return respParam;
        }else {
            respParam.put("errorCode", returnCode);
            respParam.put("errorMsg", (String)rspParam.get("returnMessage"));
            return respParam;
        }
    }

    /**
     * .
     * Description  开放平台-发送客户手机号验证码
     * @Author
     * @Date
     * @param mpParam 入参
     * @return java.util.Map<java.lang.String,java.lang.Object>
     */
    public Map<String, Object> sendPhoneVerCode(Map<String, Object> mpParam) throws Exception {
        // mchntNo：商户号
        String mchntNo = (String) mpParam.get("mchntNo");
        //短信标识
        String messageFlag = (String) mpParam.get("messageFlag");
        //发送机构
        String sendOrg = (String) mpParam.get("sendOrg");
        //手机号
        String phone = (String) mpParam.get("phone");

        logger.info("开放平台--发送手机验证码--业务开始");
        //请求到三方系统的参数
        Map<String, Object> openParam = new HashMap<String, Object>();
        //版本
        openParam.put("versionName", dockInsideDirectcConfig.getHttpOpenVersionName());
        //字符编码
        openParam.put("encode", dockInsideDirectcConfig.getHttpEncode());
        //随机字符串 yyyyMMddHHmmssSSSSSS(20位)+00（2位数字、标识超时时间，单位：分钟（1分钟：01））+10位（随机数）
        openParam.put("nonceStr", super.getNonceStr("MSHOP0"));
        //渠道类型
        openParam.put("txnChannel", dockInsideDirectcConfig.getHttpOpenTxnChannel());
        //手机号
        openParam.put("phone", phone);
        //发送方编号
        openParam.put("sendNo", mchntNo);
        //短信标识
        openParam.put("messageFlag", messageFlag);
        //发送机构
        openParam.put("openBrc", super.isEmpty(sendOrg)? "0060" : sendOrg);
        //三方请求参数为json格式字符串
        String reqJson = JsonUtil.mapToJson(openParam);

        logger.info("金信微金融--对接服务层--金信微金融对接服务层内部直连服务群模块配置--开放平台--发送手机验证码--请求--实体--请求报文:" + reqJson);
        String respJson = LnrccHttpUtil.sendHttpEsb(dockInsideDirectcConfig.getHttpOpenUrl() + dockInsideDirectcConfig.getHttpOpenSndMsgVerfNo(), reqJson, dockInsideDirectcConfig.getHttpEncode(), dockInsideDirectcConfig.getHttpMessageFormat(), dockInsideDirectcConfig.getHttpTimeOut());
        logger.info("金信微金融--对接服务层--金信微金融对接服务层内部直连服务群模块配置--开放平台--发送手机验证码--应答--实体--应答报文:" + respJson);
        //respjson 返回 判断是否为空
        if(super.isEmpty(respJson)) {
            logger.error("开放平台--获取行政区机构信息--返回respJson为空");
            return null;
        }
        Map<String, Object> rspParam = JsonUtil.jsonToMap(respJson);
        Map<String, Object> respParam = new HashMap<>();
        //返回状态码
        String returnCode = (String)rspParam.get("returnCode");
        //业务状态码
        String subCode = (String)rspParam.get("subCode");
        logger.info("开放平台--发送手机验证码--业务结束");
        if(MessageConst.RETURN_CODE_0000000000.equals(returnCode) && MessageConst.RETURN_CODE_0.equals(subCode)) {
            String smsTokenId = (String)rspParam.get("tokenId");
            respParam.put("errorCode", MessageConst.RETURN_CODE_0);
            respParam.put("errorMsg", MessageConst.RETURN_MSG_2000000001);
            respParam.put("smsTokenId", smsTokenId);
            return respParam;
        }else {
            return null;
        }
    }

}


