package com.cn.lnrcc.mshop.controller.app.cust.mng;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.dubbo.config.annotation.Reference;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.cn.lnrcc.framework.controller.BaseController;
import com.cn.lnrcc.mshop.bean.mobile.TblMarketWechatPush;
import com.cn.lnrcc.mshop.bean.mobile.TblMarketWechatPushKey;
import com.cn.lnrcc.mshop.common.CommonsConst;
import com.cn.lnrcc.mshop.common.MessageConst;
import com.cn.lnrcc.mshop.config.AppCustMngConfig;
import com.cn.lnrcc.mshop.dba.mobile.MshopDbaMobileMarketMngSelectInterface;
import com.cn.lnrcc.mshop.dba.mobile.MshopDbaMobileMarketMngTransInterface;
import com.cn.lnrcc.mshop.plug.redis.CacheInterface;
import com.cn.lnrcc.utils.json.JsonUtil;
import com.cn.lnrcc.mshop.entity.app.cust.mng.GetCustMarketListRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.mng.GetCustMarketListResponseEntity;
import com.cn.lnrcc.mshop.entity.app.cust.mng.GetCustMarketDetailsRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.mng.GetCustMarketDetailsResponseEntity;
import com.cn.lnrcc.mshop.entity.app.cust.mng.CustMngHandleMarketContentRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.mng.CustMngHandleMarketContentResponseEntity;

/**
 * @金信微金融客户经理客户营销服务类
 * @author 包洪利
 */
@RestController
@RequestMapping(value = "/app/cust/mng/cust/market")
public class MshopCustMngCustMarketServerController extends BaseController {

	private final static Logger logger = LoggerFactory.getLogger(MshopCustMngCustMarketServerController.class);

	/** 金信微金融对接客户经理小程序模块参数配置类 */
	@Autowired
	private AppCustMngConfig appCustMngConfig;

	/** Redis缓存操作类 */
	@Reference(timeout = 120000)
	private CacheInterface cacheInterface;

    /** 金信微金融数据层手机端营销管理接口 */
    @Reference(timeout = 120000)
    private MshopDbaMobileMarketMngSelectInterface mshopDbaMobileMarketMngSelectInterface;

    /** 金信微金融数据层手机端营销管理事务接口 */
    @Reference(timeout = 120000)
    private MshopDbaMobileMarketMngTransInterface mshopDbaMobileMarketMngTransInterface;

    /**
     * @获取客户营销列表
     * @param request
     * @param resp
     */
    @RequestMapping(value = "/getCustMarketList/", method = RequestMethod.POST)
    public void getCustMarketList(HttpServletRequest request, HttpServletResponse resp) {

        try {
            // 解析请求参数
            Map<String, Object> reqMap = super.requestToMap(request);

            // 校验请求是否为空
            if (super.isEmpty(reqMap)) {
                logger.info(MessageConst.RETURN_MSG_0000000002);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000002);
                return;
            }

            // 请求报文
            GetCustMarketListRequestEntity getCustMarketListRequestEntity = GetCustMarketListRequestEntity.getGetCustMarketListRequestEntity(appCustMngConfig.getAppPriKey(), reqMap);

            // 应答报文
            GetCustMarketListResponseEntity getCustMarketListResponseEntity = new GetCustMarketListResponseEntity();

            // 校验请求重复
            if (cacheInterface.checkToken(getCustMarketListRequestEntity.getNonceStr())) {
                logger.info(MessageConst.RETURN_MSG_0000000003);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000003);
                return;
            }

            // 请求报文非空字段校验
            if (!getCustMarketListRequestEntity.checkIsEmpty()) {
                logger.info(getCustMarketListRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000006, getCustMarketListResponseEntity.getGetCustMarketListResponseEntityMap());
                return;
            }

            // 规定最大长度的字段
            if (!getCustMarketListRequestEntity.checkOverBit()) {
                logger.info(getCustMarketListRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000009, getCustMarketListResponseEntity.getGetCustMarketListResponseEntityMap());
                return;
            }
            
            getCustMarketListResponseEntity.setGetCustMarketListResponseEntityBodyMap(
            		mshopDbaMobileMarketMngSelectInterface.getCustMarketInfo(getCustMarketListRequestEntity.getCustMngNo()));
            
            // 随机字符串
            getCustMarketListResponseEntity.setNonceStr(getCustMarketListRequestEntity.getNonceStr());
            logger.info(getCustMarketListResponseEntity.getErrorMsg());
            super.responseCommitSuccess(resp, request, getCustMarketListResponseEntity.getGetCustMarketListResponseEntityMap());
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000001);
        }
    }

    /**
     * @获取客户营销详情
     * @param request
     * @param resp
     */
    @RequestMapping(value = "/getCustMarketDetails/", method = RequestMethod.POST)
    public void getCustMarketDetails(HttpServletRequest request, HttpServletResponse resp) {

        try {
            // 解析请求参数
            Map<String, Object> reqMap = super.requestToMap(request);

            // 校验请求是否为空
            if (super.isEmpty(reqMap)) {
                logger.info(MessageConst.RETURN_MSG_0000000002);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000002);
                return;
            }

            // 请求报文
            GetCustMarketDetailsRequestEntity getCustMarketDetailsRequestEntity = GetCustMarketDetailsRequestEntity.getGetCustMarketDetailsRequestEntity(appCustMngConfig.getAppPriKey(), reqMap);

            // 应答报文
            GetCustMarketDetailsResponseEntity getCustMarketDetailsResponseEntity = new GetCustMarketDetailsResponseEntity();

            // 校验请求重复
            if (cacheInterface.checkToken(getCustMarketDetailsRequestEntity.getNonceStr())) {
                logger.info(MessageConst.RETURN_MSG_0000000003);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000003);
                return;
            }

            // 请求报文非空字段校验
            if (!getCustMarketDetailsRequestEntity.checkIsEmpty()) {
                logger.info(getCustMarketDetailsRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000006, getCustMarketDetailsResponseEntity.getGetCustMarketDetailsResponseEntityMap());
                return;
            }

            // 规定最大长度的字段
            if (!getCustMarketDetailsRequestEntity.checkOverBit()) {
                logger.info(getCustMarketDetailsRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000009, getCustMarketDetailsResponseEntity.getGetCustMarketDetailsResponseEntityMap());
                return;
            }
            
            TblMarketWechatPushKey tblMarketWechatPushKey = new TblMarketWechatPushKey();
            tblMarketWechatPushKey.setMarketId(getCustMarketDetailsRequestEntity.getMarketId());
            tblMarketWechatPushKey.setMarketStaff(getCustMarketDetailsRequestEntity.getCustMngNo());
            TblMarketWechatPush tblMarketWechatPush = mshopDbaMobileMarketMngSelectInterface.selectByPrimaryKeyTblMarketWechatPushMapper(tblMarketWechatPushKey);
            if (tblMarketWechatPush == null) {
                getCustMarketDetailsResponseEntity.setErrorCode(MessageConst.RETURN_CODE_2);
                getCustMarketDetailsResponseEntity.setErrorMsg(MessageConst.RETURN_MSG_2000000003);
            } else {
                // 交易日期
                getCustMarketDetailsResponseEntity.setTransDate(tblMarketWechatPush.getTransDate());
                // 交易时间
                getCustMarketDetailsResponseEntity.setTransTime(tblMarketWechatPush.getTransTime());
                // 营销ID
                getCustMarketDetailsResponseEntity.setMarketId(tblMarketWechatPush.getMarketId());
                // 业务类型 1001-叫号营销
                getCustMarketDetailsResponseEntity.setServiceType(CommonsConst.MARKET_SERVICE_TYPE_NAME.get(tblMarketWechatPush.getServiceType()));
                // 营销状态 2-已办理 2以外-未办理
                getCustMarketDetailsResponseEntity.setMarketStatus(tblMarketWechatPush.getMarketStatus());
                // 推送话术-营销内容
                getCustMarketDetailsResponseEntity.setPushScript(tblMarketWechatPush.getPushScript());
                // 客户等级 0-未评级 1-普通客户 2-金卡客户 3-白金客户 4-钻石客户
//                getCustMarketDetailsResponseEntity.setCustGrade(CommonsConst.CUST_GRADE_NAME.get(tblMarketWechatPush.getCustGrade()));
                getCustMarketDetailsResponseEntity.setCustGrade(tblMarketWechatPush.getCustGrade());
                // 三个月手机银行交易次数
        		String threemsPhoneBankTransCount = tblMarketWechatPush.getThreemsPhoneBankTransCount();
                if (super.isNotEmpty(threemsPhoneBankTransCount)) {
                	if (threemsPhoneBankTransCount.indexOf(".") > 0) {
                		String count = threemsPhoneBankTransCount.substring(0, threemsPhoneBankTransCount.indexOf("."));
                        getCustMarketDetailsResponseEntity.setThreemsPhoneBankTransCount(count);
                	} else {
                        getCustMarketDetailsResponseEntity.setThreemsPhoneBankTransCount(threemsPhoneBankTransCount);
                	}
                } else {
                    getCustMarketDetailsResponseEntity.setThreemsPhoneBankTransCount("0");
                }
                // 手机银行一年交易次数
        		String phoneBankYearTransCount = tblMarketWechatPush.getPhoneBankYearTransCount();
                if (super.isNotEmpty(phoneBankYearTransCount)) {
                	if (phoneBankYearTransCount.indexOf(".") > 0) {
                		String count = phoneBankYearTransCount.substring(0, phoneBankYearTransCount.indexOf("."));
                        getCustMarketDetailsResponseEntity.setPhoneBankOneYearTransCount(count);
                	} else {
                        getCustMarketDetailsResponseEntity.setPhoneBankOneYearTransCount(phoneBankYearTransCount);
                	}
                } else {
                    getCustMarketDetailsResponseEntity.setPhoneBankOneYearTransCount("0");
                }
                
                List<Map<String, Object>> custWaitMarketList = new ArrayList<Map<String, Object>>();
//                // 标识存款客户 0-是 1-否
//                custWaitMarketList.add(getIdent("存款客户", tblMarketWechatPush.getIdentDepositCust()));
//                // 标识贷款客户 0-是 1-否
//                custWaitMarketList.add(getIdent("贷款客户", tblMarketWechatPush.getIdentLoanCust()));
//                // 标识活期存款 0-是 1-否
//                custWaitMarketList.add(getIdent("活期存款", tblMarketWechatPush.getIdentCurrentDeposit()));
//                // 标识代发工资客户 0-是 1-否
//                custWaitMarketList.add(getIdent("代发工资客户", tblMarketWechatPush.getIdentIoboSalaryCust()));
                // 标识手机银行 0-是 1-否
                custWaitMarketList.add(getIdent("手机银行", tblMarketWechatPush.getIdentPhoneBank()));
                // 标识网银 0-是 1-否
                custWaitMarketList.add(getIdent("网银", tblMarketWechatPush.getIdentEbank()));
                // 标识短信 0-是 1-否
                custWaitMarketList.add(getIdent("短信", tblMarketWechatPush.getIdentMsg()));
                // 标识云闪付 0-是 1-否
                custWaitMarketList.add(getIdent("云闪付", tblMarketWechatPush.getIdentYunshanfu()));
                // 标识支付宝 0-是 1-否
                custWaitMarketList.add(getIdent("支付宝", tblMarketWechatPush.getIdentAlipay()));
                // 标识微信银行 0-是 1-否
                custWaitMarketList.add(getIdent("微信银行", tblMarketWechatPush.getIdentWechatBank()));
//                // 标识抖音快手 0-是 1-否
//                custWaitMarketList.add(getIdent("抖音快手", tblMarketWechatPush.getIdentDouyinKuaishou()));
                // 标识金信微金融 0-是 1-否
                custWaitMarketList.add(getIdent("金信微金融", tblMarketWechatPush.getIdentMshop()));
                // 标识借记卡 0-是 1-否
                custWaitMarketList.add(getIdent("借记卡", tblMarketWechatPush.getIdentDebitCard()));
//                // 标识收单商户 0-是 1-否
//                custWaitMarketList.add(getIdent("收单商户", tblMarketWechatPush.getIdentReceiptMchnt()));
                // 标识购买保险(全省） 0-是 1-否
                custWaitMarketList.add(getIdent("购买保险", tblMarketWechatPush.getIdentBuyInsure()));
                // 标识购买贵金属(全省） 0-是 1-否
                custWaitMarketList.add(getIdent("购买贵金属", tblMarketWechatPush.getIdentBuyNmetal()));
                // 标识一个月定期 0-是 1-否
                custWaitMarketList.add(getIdent("一个月定期", tblMarketWechatPush.getIdentOnemsRegular()));
//                // 标识已授信未用信 0-是 1-否
//                custWaitMarketList.add(getIdent("已授信未用信", tblMarketWechatPush.getIdentFinishCreditNotLetter()));
                // 客户待营销列表
                if (custWaitMarketList.size() > 0) {
                    getCustMarketDetailsResponseEntity.setCustWaitMarketList(JsonUtil.objectToJson(custWaitMarketList));
                }
                getCustMarketDetailsResponseEntity.setErrorCode(MessageConst.RETURN_CODE_0);
                getCustMarketDetailsResponseEntity.setErrorMsg(MessageConst.RETURN_MSG_2000000001);
            }
            
            // 随机字符串
            getCustMarketDetailsResponseEntity.setNonceStr(getCustMarketDetailsRequestEntity.getNonceStr());
            logger.info(getCustMarketDetailsResponseEntity.getErrorMsg());
            super.responseCommitSuccess(resp, request, getCustMarketDetailsResponseEntity.getGetCustMarketDetailsResponseEntityMap());
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000001);
        }
    }

    /**
     * @客户经理办理营销内容
     * @param request
     * @param resp
     */
    @RequestMapping(value = "/custMngHandleMarketContent/", method = RequestMethod.POST)
    public void custMngHandleMarketContent(HttpServletRequest request, HttpServletResponse resp) {

        try {
            // 解析请求参数
            Map<String, Object> reqMap = super.requestToMap(request);

            // 校验请求是否为空
            if (super.isEmpty(reqMap)) {
                logger.info(MessageConst.RETURN_MSG_0000000002);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000002);
                return;
            }

            // 请求报文
            CustMngHandleMarketContentRequestEntity custMngHandleMarketContentRequestEntity = CustMngHandleMarketContentRequestEntity.getCustMngHandleMarketContentRequestEntity(appCustMngConfig.getAppPriKey(), reqMap);

            // 应答报文
            CustMngHandleMarketContentResponseEntity custMngHandleMarketContentResponseEntity = new CustMngHandleMarketContentResponseEntity();

            // 校验请求重复
            if (cacheInterface.checkToken(custMngHandleMarketContentRequestEntity.getNonceStr())) {
                logger.info(MessageConst.RETURN_MSG_0000000003);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000003);
                return;
            }

            // 请求报文非空字段校验
            if (!custMngHandleMarketContentRequestEntity.checkIsEmpty()) {
                logger.info(custMngHandleMarketContentRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000006, custMngHandleMarketContentResponseEntity.getCustMngHandleMarketContentResponseEntityMap());
                return;
            }

            // 规定最大长度的字段
            if (!custMngHandleMarketContentRequestEntity.checkOverBit()) {
                logger.info(custMngHandleMarketContentRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000009, custMngHandleMarketContentResponseEntity.getCustMngHandleMarketContentResponseEntityMap());
                return;
            }
            
            TblMarketWechatPushKey tblMarketWechatPushKey = new TblMarketWechatPushKey();
            tblMarketWechatPushKey.setMarketId(custMngHandleMarketContentRequestEntity.getMarketId());
            tblMarketWechatPushKey.setMarketStaff(custMngHandleMarketContentRequestEntity.getCustMngNo());
            TblMarketWechatPush tblMarketWechatPush = mshopDbaMobileMarketMngSelectInterface.selectByPrimaryKeyTblMarketWechatPushMapper(tblMarketWechatPushKey);
            if (tblMarketWechatPush == null) {
            	custMngHandleMarketContentResponseEntity.setErrorCode(MessageConst.RETURN_CODE_2);
            	custMngHandleMarketContentResponseEntity.setErrorMsg(MessageConst.RETURN_MSG_2000000006);
            } else {
            	if (CommonsConst.MARKET_STATUS_2.equals(tblMarketWechatPush.getMarketStatus())) {
                	custMngHandleMarketContentResponseEntity.setErrorCode(MessageConst.RETURN_CODE_2);
                	custMngHandleMarketContentResponseEntity.setErrorMsg(MessageConst.RETURN_MSG_2000110003);
            	} else {
                	// 营销状态 2-已办理 2以外-未办理
                	tblMarketWechatPush.setMarketStatus(CommonsConst.MARKET_STATUS_2);
                	tblMarketWechatPush.setUpdateTime(super.getDatetime());
                	tblMarketWechatPush.setUpdateUser(custMngHandleMarketContentRequestEntity.getCustTokenId());
                	mshopDbaMobileMarketMngTransInterface.updateByPrimaryKeySelectiveTblMarketWechatPushMapper(tblMarketWechatPush);
                    custMngHandleMarketContentResponseEntity.setErrorCode(MessageConst.RETURN_CODE_0);
                    custMngHandleMarketContentResponseEntity.setErrorMsg(MessageConst.RETURN_MSG_2000000004);
            	}
            }

            // 随机字符串
            custMngHandleMarketContentResponseEntity.setNonceStr(custMngHandleMarketContentRequestEntity.getNonceStr());
            logger.info(custMngHandleMarketContentResponseEntity.getErrorMsg());
            super.responseCommitSuccess(resp, request, custMngHandleMarketContentResponseEntity.getCustMngHandleMarketContentResponseEntityMap());
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000001);
        }
    }
    
    private Map<String, Object> getIdent(String name, String value) {
//    	if (CommonsConst.IDENT_1.equals(value)) {
//    	}
    	Map<String, Object> mpCustWaitMarket = new HashMap<String, Object>();
      	mpCustWaitMarket.put("name", name);
      	if (super.isEmpty(value)) {
          	mpCustWaitMarket.put("value", CommonsConst.IDENT_1);
      	} else {
          	mpCustWaitMarket.put("value", value);
      	}
        return mpCustWaitMarket;
    }
}
