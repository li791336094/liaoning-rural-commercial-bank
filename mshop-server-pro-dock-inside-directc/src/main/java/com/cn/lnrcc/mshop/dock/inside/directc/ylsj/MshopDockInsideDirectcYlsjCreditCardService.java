package com.cn.lnrcc.mshop.dock.inside.directc.ylsj;

import com.cn.lnrcc.mshop.common.MessageConst;
import com.cn.lnrcc.mshop.common.RedisKeyConst;
import com.cn.lnrcc.mshop.dock.inside.directc.open.MshopDockInsideDirectcOpenQueryInterface;
import org.apache.dubbo.config.annotation.Reference;
import org.apache.dubbo.config.annotation.Service;
import com.cn.lnrcc.mshop.config.DockInsideDirectcConfig;
import com.cn.lnrcc.mshop.plug.redis.CacheInterface;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.util.ObjectUtils;

import java.text.DecimalFormat;
import java.util.*;

/**
 * @author 于蛟
 * @金信微金融--对接服务层--内部直连--银联信用卡--服务类
 */
@Service(interfaceClass = MshopDockInsideDirectcCreditCardInterface.class, timeout = 120000)
@Component
public class MshopDockInsideDirectcYlsjCreditCardService extends MshopDockInsideDirectcYlsjCommonService implements MshopDockInsideDirectcCreditCardInterface {

    private final static Logger logger = LoggerFactory.getLogger(MshopDockInsideDirectcYlsjCreditCardService.class);

    /**
     * 对接服务层--金信微金融对接服务层内部直连服务群模块配置
     */
    @Autowired
    private DockInsideDirectcConfig dockInsideDirectcConfig;

    /**
     * Redis缓存服务
     */
    @Reference(timeout = 120000)
    private CacheInterface cacheInterface;

    @Reference(timeout = 120000)
    private MshopDockInsideDirectcOpenQueryInterface mshopDockInsideDirectcOpenQueryInterface;


    /**
     * .
     * Description  @对接服务层--金信微金融--银联信用卡--3001信用卡账户查询
     *
     * @param cardNo   卡号
     * @param pinFlag  是否检查密码标志（0：不检查密码 1：检查卡片级查询密码 2：检查取款密码 3：检查客户级查询密码）
     * @param pin      密码
     * @param finvaiYn 显示最终可用额度（0：显示账户级可用额 1：显示最终可用额度）
     * @return java.util.Map<java.lang.String, java.lang.Object>{acctStatus	账户状态;
     * outstdBillAmt	未出账单金额;
     * outstdBillStartDay	未出账单开始日;
     * outstdBillEndDay	未出账单结束日;
     * outstdBillYearMonth	未出账单年月}
     * @Author Yu Jiao
     * @Date 2024/9/2 8:42
     */
    public Map<String, Object> creditCardBaseInfoShow3001(String outletsOrg, String tellerNo, String cardNo, String pinFlag, String pin, String finvaiYn) throws Exception {
        logger.info("对接服务层--金信微金融--银联信用卡--3001信用卡账户查询--开始");
        Map<String, Object> map = new HashMap<>();
        map.put("CARDNO", cardNo);
        map.put("PIN-FLAG", pinFlag);
        map.put("PIN", pin);
        map.put("FINAVAI-YN", finvaiYn);
        map.put("FAVLOVP-Y", "");
        map.put("outletsOrg", outletsOrg);
        //map.put("tellerNo", tellerNo);
        Map<String, Object> stringObjectMap = ylsjCreditCardSocketInfo("3001", map);
        logger.info("对接服务层--金信微金融--银联信用卡--3001信用卡账户查询--结束");
        return stringObjectMap;
    }

    /**
     * .
     * Description  3005信用卡账单头查询
     *
     * @param cardNo  入参
     * @param tranYm  入参
     * @param option  入参
     * @param pinFlag 入参
     * @param pin     入参
     * @return java.util.Map<java.lang.String, java.lang.Object>
     * @Author Yu Jiao
     * @Date 2024/9/2 14:41
     */
    public Map<String, Object> creditCardBillHeadQuery3005(String outletsOrg, String tellerNo, String cardNo, String tranYm, String option, String pinFlag, String pin) throws Exception {
        logger.info("对接服务层--金信微金融--银联信用卡--3005信用卡账单头查询--开始");
        Map<String, Object> map = new HashMap<>();
        map.put("CARDNBR", cardNo);
        map.put("TRAN-YM", tranYm);
        map.put("OPTION", option);
        map.put("PIN-FLAG", pinFlag);
        map.put("PIN", pin);
        map.put("outletsOrg", outletsOrg);
        //map.put("tellerNo", tellerNo);
        Map<String, Object> stringObjectMap = ylsjCreditCardSocketInfo("3005", map);
        logger.info("对接服务层--金信微金融--银联信用卡--3005信用卡账单头查询--结束");
        return stringObjectMap;
    }

    /**
     * .
     * Description  3072申请进度查询
     *
     * @param idType  入参
     * @param idNo    入参
     * @param rtnInd  入参
     * @param appSeq  入参
     * @param inputDt 入参
     * @param revs    入参
     * @return java.util.Map<java.lang.String, java.lang.Object>
     * @Author Yu Jiao
     * @Date 2024/9/2 14:41
     */
    public Map<String, Object> applySopQuery3072(String outletsOrg, String tellerNo, String idType, String idNo, String rtnInd, String appSeq, String inputDt, String revs) throws Exception {
        logger.info("对接服务层--金信微金融--银联信用卡--3072申请进度查询--开始");
        Map<String, Object> map = new HashMap<>();
        map.put("IDTYPE", idType);
        map.put("IDNO", idNo);
        map.put("RTN-IND", rtnInd);
        map.put("APP-SEQ", appSeq);
        map.put("INPUT-DT", inputDt);
        map.put("REVS", revs);
        map.put("outletsOrg", outletsOrg);
        //map.put("tellerNo", tellerNo);
        Map<String, Object> stringObjectMap = ylsjCreditCardSocketInfo("3072", map);
        logger.info("对接服务层--金信微金融--银联信用卡--3072申请进度查询--结束");
        return stringObjectMap;
    }

    /**
     * .
     * Description  3011未出账单查询
     *
     * @param cardNo                  卡号
     * @param currencOption           币种类型 （L:第一币种  I:第二币种  A:所有币种）
     * @param pagingMark              翻页标志 （只能是“空”、“0”或“1”；“空”或“0”时，表示首次查询；“1”时，表示翻页查询；）
     * @param yesNoChenkQueryPassMark 是否检查密码标志 （0：不检查密码 1：检查卡片级查询密码 2：检查取款密码 3：检查客户级查询密码）
     * @param queryCondit             查询条件 （0：返回账户交易明细，默认方式；1：按查询卡号返回交易明细）
     * @param showSortMark            显示顺序标志 （0：按日期/时间/流水号升序显示，默认方式 1：按日期/时间/流水号倒序显示）
     * @param entryDate               入账日期 (翻页控制使用；首次查询上送空；翻页查询时上送上页返回的最后一条记录入账日期)
     * @param recordDate              记录日期(翻页控制使用；首次查询上送空；翻页查询时上送上页返回的最后一条记录消费日期；)
     * @param conTime                 消费时间(翻页控制使用；首次查询上送空；翻页查询时上送上页返回的最后一条记录消费时间)
     * @param transSeqNo              交易流水号 (翻页控制使用；首次查询上送空；翻页查询时上送上页返回的最后一条记录交易流水号)
     * @param pass                    密码 (ANSI98格式，详见“信息安全处理”PIN加密部分“是否检查密码标志“为0-不检查密码时，可填写空格)
     * @return java.util.Map<java.lang.String, java.lang.Object>
     * @Author Zhang YiLong
     * @Date 2024/9/3 10:38
     */
    public Map<String, Object> outstandingBillDetailed3011(String outletsOrg, String tellerNo, String cardNo, String currencOption, String pagingMark, String queryCondit, String showSortMark, String entryDate, String recordDate, String conTime, String transSeqNo, String yesNoChenkQueryPassMark, String pass) throws Exception {
        logger.info("对接服务层--金信微金融--银联信用卡--3011未出账单查询--开始");
        Map<String, Object> map = new HashMap<>();
        map.put("CARDNBR", cardNo);
        map.put("OPTION", currencOption);
        map.put("RTN-IND", pagingMark);
        map.put("ENQ-FLAG", queryCondit);
        map.put("ORDER_FLAG", showSortMark);
        map.put("VAL-DATE", entryDate);
        map.put("PUR-DATE", recordDate);
        map.put("PUR-TIME", conTime);
        map.put("TRANNO", transSeqNo);
        map.put("PIN-FLAG", yesNoChenkQueryPassMark);
        map.put("PIN", pass);
        map.put("outletsOrg", outletsOrg);
        //map.put("tellerNo", tellerNo);
        Map<String, Object> stringObjectMap = ylsjCreditCardSocketInfo("3011", map);
        logger.info("对接服务层--金信微金融--银联信用卡--3011未出账单查询--结束");
        return stringObjectMap;
    }

    /**
     * .
     * Description  3006信用卡历史账单/未出账单明细查询
     *
     * @param cardNo                  卡号
     * @param billYearMonth           账单年月 （YYMM，当送零时，系统默认查询账户当前月份-1，即最近一期账单月的账单）
     * @param currencOption           币种选择 （L:第一币种  I:第二币种  A:所有币种）
     * @param pagingMark              翻页标志 （只能是“空”、“0”或“1”；“空”或“0”时，表示首次查询；“1”时，表示翻页查询；）
     * @param entryDate               入账日期 (翻页控制使用；首次查询上送空；翻页查询时上送上页返回的最后一条记录入账日期)
     * @param recordDate              记录日期(翻页控制使用；首次查询上送空；翻页查询时上送上页返回的最后一条记录消费日期；)
     * @param conTime                 消费时间(翻页控制使用；首次查询上送空；翻页查询时上送上页返回的最后一条记录消费时间)
     * @param transSeqNo              交易流水号 (翻页控制使用；首次查询上送空；翻页查询时上送上页返回的最后一条记录交易流水号)
     * @param yesNoChenkQueryPassMark 是否检查密码标志 （0：不检查密码 1：检查卡片级查询密码 2：检查取款密码 3：检查客户级查询密码）
     * @param pass                    密码 (ANSI98格式，详见“信息安全处理”PIN加密部分“是否检查密码标志“为0-不检查密码时，可填写空格)
     * @param queryCondit             查询条件 （0：返回账户交易明细，默认方式；1：按查询卡号返回交易明细）
     * @param showSortMark            显示顺序标志 （0：按日期/时间/流水号升序显示，默认方式 1：按日期/时间/流水号倒序显示）
     * @return java.util.Map<java.lang.String, java.lang.Object>
     * @Author Zhang YiLong
     * @Date 2024/9/3 10:38
     */
    public Map<String, Object> creditCardHisBillDetailed3006(String outletsOrg, String tellerNo, String cardNo, String billYearMonth, String currencOption, String pagingMark, String entryDate, String recordDate, String conTime, String transSeqNo, String queryCondit, String showSortMark, String yesNoChenkQueryPassMark, String pass) throws Exception {
        logger.info("对接服务层--金信微金融--银联信用卡--3006信用卡历史账单/未出账单明细查询--开始");
        Map<String, Object> map = new HashMap<>();
        map.put("CARDNBR", cardNo);
        map.put("TRAN-YM", billYearMonth);
        map.put("OPTION", currencOption);
        map.put("RTN-IND", pagingMark);
        map.put("VAL-DATE", entryDate);
        map.put("PUR-DATE", recordDate);
        map.put("PUR-TIME", conTime);
        map.put("TRANNO", transSeqNo);
        map.put("PIN-FLAG", yesNoChenkQueryPassMark);
        map.put("PIN", pass);
        map.put("ENQ-FLAG", queryCondit);
        map.put("ORDER_FLAG", showSortMark);
        map.put("outletsOrg", outletsOrg);
        //map.put("tellerNo", tellerNo);
        Map<String, Object> stringObjectMap = ylsjCreditCardSocketInfo("3006", map);
        logger.info("对接服务层--金信微金融--银联信用卡--3006信用卡历史账单/未出账单明细查询--结束");
        return stringObjectMap;
    }

    /**
     * .
     * Description  4018信用卡挂失
     *
     * @param cardNo                  卡号
     * @param yesNoChenkQueryPassMark 是否检查密码标志 （0：不检查密码 1：检查卡片级查询密码 2：检查取款密码 3：检查客户级查询密码）
     * @param pass                    密码 (ANSI98格式，详见“信息安全处理”PIN加密部分“是否检查密码标志“为0-不检查密码时，可填写空格)
     * @param lostReportCode          (下列挂失代码，发卡银行前端可以根据需要选择使用，并以发卡系统CLOCD参数定义为准，以下代码仅为参考；C账户关闭而关闭卡片 E凸字错误 F欺诈 K因为催收而关闭的卡片 L卡片丢失 M持卡人换名 N未收到卡片 P拣到的卡片挂失 S被偷 U未交费而关闭卡片 V因为服务抱怨而关闭卡片 W睡眠卡关闭 Y损坏交回 Z持卡人死亡)
     * @param lostDate                遗失日期 （YYYYMMDD根据挂失代码属性检查是否必须输入）
     * @param lostTime                遗失时间 （HHMM根据挂失代码属性检查是否必须输入）
     * @param lostType                挂失方式 （LTR信函挂失 PHN电话挂失 VTB到分行挂失 VTC到信用卡中心挂失）
     * @param queryProjectSelect      检查项目选择 (0、1、2串。系统根据银行的选择来对后续项进行检查。0为不检查，1为检查，2为复合检查。即系统要求所有1对应的选择项内容必须都符合卡系统中的值；所有2对应的选择项内容至少有一项符合卡系统中的值。
     *                                其中：
     *                                第一位：证件号码
     *                                第二位：家庭电话
     *                                1：检查后6位
     *                                2：复合检查,检查后6位
     *                                第三位：手机号码
     *                                1：全值检查
     *                                2：复合检查,检查后6位
     *                                第四位：有效期
     *                                第五位：公司电话
     *                                1：检查后6位
     *                                2：复合检查,检查后6位)
     * @param certType                证件种类 （以银行在CODES/ETHNC中参数定义为准根据检查项目选择域上送的检查项目选择必填）
     * @param certNumber              证件号码 （根据检查项目选择域上送的检查项目选择必填）
     * @param homeTel                 家庭电话 （系统将过滤以下符号(、-、)；根据检查项目选择域上送的检查项目选择必填）
     * @param phoneCode               手机号码 （根据检查项目选择域上送的检查项目选择必填）
     * @param period                  有效期 （MMYY根据检查项目选择域上送的检查项目选择必填）
     * @param companyTel              公司电话 （系统将过滤以下符号(、-、)；不包含分机号；根据检查项目选择域上送的检查项目选择必填）
     * @param logoutCardReasonCode    销卡原因代码 （以银行在CODES参数类型为CNRES的定义为准）
     * @param lossFeeMark             挂失费用收取标志 （空或0:维持系统原有挂失费收取逻辑1:收取挂失费 2:免收挂失费，）
     * @param sysRetainField          （目前填空格）
     * @return java.util.Map<java.lang.String, java.lang.Object>
     * @Author Zhang YiLong
     * @Date 2024/9/3 10:38
     */
    public Map<String, Object> creditCardLostReport4018(String outletsOrg, String tellerNo, String cardNo, String yesNoChenkQueryPassMark, String pass, String lostReportCode, String lostDate, String lostTime, String lostType, String queryProjectSelect, String certType, String certNumber, String homeTel, String phoneCode, String period, String companyTel, String logoutCardReasonCode, String lossFeeMark, String sysRetainField) throws Exception {
        logger.info("对接服务层--金信微金融--银联信用卡--4018信用卡挂失--开始");
        Map<String, Object> map = new HashMap<>();
        map.put("CARDNBR", cardNo);
        map.put("PIN-FLAG", yesNoChenkQueryPassMark);
        map.put("PIN", pass);
        map.put("CANCODE", lostReportCode);
        map.put("LOSTDATE", lostDate);
        map.put("LOSTTIME", lostTime);
        map.put("LOSTTYPE", lostType);
        map.put("OPTION", queryProjectSelect);
        map.put("IDTYPE", certType);
        map.put("IDNO", certNumber);
        map.put("HOME-TEL", homeTel);
        map.put("MPHOME", phoneCode);
        map.put("EXPIRE", period);
        map.put("BUS-TEL", companyTel);
        map.put("CANCL-REAS", logoutCardReasonCode);
        map.put("CALFEE-FLG", lossFeeMark);
        map.put("RESERV", sysRetainField);
        map.put("outletsOrg", outletsOrg);
        //map.put("tellerNo", tellerNo);
        Map<String, Object> stringObjectMap = ylsjCreditCardSocketInfo("4018", map);
        logger.info("对接服务层--金信微金融--银联信用卡--4018信用卡挂失--结束");
        return stringObjectMap;
    }

    /**
     * .
     * Description  4070信用卡激活
     *
     * @param cardNo                               卡号
     * @param queryProjectSelect                   检查项选择(0、1、2、3串。系统根据银行的选择来对后续项进行检查。0为不检查，1为检查，2、3为复合检查。即系统要求所有1对应的选择项内容必须都符合卡系统中的值；所有2、3对应的选择项内容至少有一项符合卡系统中的值。
     *                                             其中：
     *                                             第一位：证件号码后6位
     *                                             第二位：家庭电话
     *                                             1：检查后6位
     *                                             2：复合检查,检查后6位
     *                                             3：复合检查,检查后7位
     *                                             第三位：出生年月日
     *                                             第四位：手机号码
     *                                             1：全值检查
     *                                             2：复合检查,检查后6位
     *                                             3：复合检查,检查后11位
     *                                             第五位：客户预留信息
     *                                             第六位：验证卡片CVV2
     *                                             第七位：验证卡片有效期（续卡卡片验证新卡有效期）
     *                                             第八位：验证证件类型
     *                                             第九位：验证证件号码（18位）)
     * @param certNumberAfter6Bit                  证件号码后6位 不包括18位身份证号码最后的校验位，根据检查项目选择域中上送检查证件号码后6位时，必填
     * @param homeTel                              家庭电话 （系统将过滤以下符号(、-、)；根据检查项目选择域上送的检查项目选择必填）
     * @param birthYearMonthDay                    出生年月日 （YYMMDD，根据检查项目选择域上送的检查项目选择必填）
     * @param phoneCode                            手机号码 （根据检查项目选择域上送的检查项目选择必填）
     * @param custReserveAnswer                    客户预留答案 （0-9，和a-z根据检查项目选择域中上送检查客户预留答案时，必填）
     * @param callingNumber                        来电号码 （可选，渠道为TB、AG等可以上送客户来电号码，用于记录日志）
     * @param cardCVV2                             验证卡片CVV2 （3位，根据检查项目选择域上送的检查项目选择必填）
     * @param cardPeriod                           验证卡片有效期 （MMYY，续卡卡片验证新卡有效期，根据检查项目选择域上送的检查项目选择必填）
     * @param certType                             证件类型 （以银行在CODES/ETHNC中参数定义为准根据检查项目选择域中上送检查证件类型时，必填）
     * @param certNumber                           证件号码 （根据检查项目选择域上送的检查项目选择必填）
     * @param noLinkQueryMachActivateFailCountMark 不检查联机激活连续失败次数标志 （1-不检查其他-检查）
     * @param tenBitOprStaffNo                     10位操作员号
     * @param tenBitOutletsCode                    10位网点代号
     * @param noQueryCertPeriod                    不检查证件有效期标志 （1-不检查其他-检查）
     * @param retainField                          保留字段 （目前填空格）
     * @return java.util.Map<java.lang.String, java.lang.Object>
     * @Author Zhang YiLong
     * @Date 2024/9/3 10:38
     */
    public Map<String, Object> creditCardActivate4070(String outletsOrg, String tellerNo, String cardNo, String queryProjectSelect, String certNumberAfter6Bit, String homeTel, String birthYearMonthDay,
                                                      String phoneCode, String custReserveAnswer, String callingNumber, String cardCVV2,
                                                      String cardPeriod, String certType, String certNumber, String noLinkQueryMachActivateFailCountMark,
                                                      String tenBitOprStaffNo, String tenBitOutletsCode, String noQueryCertPeriod, String retainField) throws Exception {
        logger.info("对接服务层--金信微金融--银联信用卡--4070信用卡激活--开始");
        Map<String, Object> map = new HashMap<>();
        map.put("CARDNBR", cardNo);
        map.put("OPTION", queryProjectSelect);
        map.put("IDNO-6", certNumberAfter6Bit);
        map.put("HOME-TEL", homeTel);
        map.put("BIRTHDAY", birthYearMonthDay);
        map.put("MBPHONE", phoneCode);
        map.put("RESERVE", custReserveAnswer);
        map.put("TELNO", callingNumber);
        map.put("CVV2", cardCVV2);
        map.put("EXPIRY-DTE", cardPeriod);
        map.put("KEYTYPE", certType);
        map.put("CUSTID", certNumber);
        map.put("UCKACF-YN", noLinkQueryMachActivateFailCountMark);
        map.put("RCU-EMPLY", tenBitOprStaffNo);
        map.put("BRNO", tenBitOutletsCode);
        map.put("UCKIDE-YN", noQueryCertPeriod);
        map.put("REVS", retainField);
        map.put("outletsOrg", outletsOrg);
        //map.put("tellerNo", tellerNo);
        Map<String, Object> stringObjectMap = ylsjCreditCardSocketInfo("4070", map);
        logger.info("对接服务层--金信微金融--银联信用卡--4070信用卡激活--结束");
        return stringObjectMap;
    }

    /**
     * .
     * Description  4033信用卡交易密码设置
     *
     * @param certType           证件类型 （以银行在CODES/ETHNC中参数定义为准）
     * @param certType           证件号码
     * @param applyResetMark     申请重置标志 （1：申请 2：重置 3：查询）
     * @param newQueryPass       新查询密码 （ANSI98格式，详见“信息安全处理”PIN加密部分）
     * @param queryProjectSelect 检查项目选择（0、1、2串。系统根据银行的选择来对后续项进行检查。0为不检查，1为检查，2为复合检查。即系统要求所有1对应的选择项内容必须都符合卡系统中的值；所有2对应的选择项内容至少有一项符合卡系统中的值。
     *                           其中：
     *                           第一位：家庭电话
     *                           1：检查后6位
     *                           2：复合检查,检查后6位
     *                           第二位：出生年月日
     *                           第三位：手机号码
     *                           1：全值检查
     *                           2：复合检查,检查后6位）
     * @param homeTel            家庭电话 （系统将过滤以下符号(、-、)；根据检查项目选择域上送的检查项目选择必填）
     * @param birthYearMonthDay  出生年月日 （YYMMDD，根据检查项目选择域上送的检查项目选择必填）
     * @param phoneCode          手机号码 （根据检查项目选择域上送的检查项目选择必填）
     * @param cardNo             卡号 （客户级查询密码申请与重置转发至PRM系统监控时上送）
     * @return java.util.Map<java.lang.String, java.lang.Object>
     * @Author Zhang YiLong
     * @Date 2024/9/3 10:38
     */
    public Map<String, Object> transPassSetup4033(String outletsOrg, String tellerNo, String certType, String certNumber, String applyResetMark, String newQueryPass, String queryProjectSelect, String homeTel, String birthYearMonthDay, String phoneCode, String cardNo) throws Exception {
        logger.info("对接服务层--金信微金融--银联信用卡--4033信用卡交易密码设置--开始");
        Map<String, Object> map = new HashMap<>();
        map.put("IDTYPE", certType);
        map.put("CUSTR-NBR", certType);
        map.put("APP-FLAG", applyResetMark);
        map.put("NEW-PWD", newQueryPass);
        map.put("CHECKFLG", queryProjectSelect);
        map.put("HOME-TEL", homeTel);
        map.put("BIRTHDAY", birthYearMonthDay);
        map.put("MOB-PHONE", phoneCode);
        map.put("CARD-NBR", cardNo);
        map.put("outletsOrg", outletsOrg);
        //map.put("tellerNo", tellerNo);
        Map<String, Object> stringObjectMap = ylsjCreditCardSocketInfo("4033", map);
        logger.info("对接服务层--金信微金融--银联信用卡--4033信用卡交易密码设置--结束");
        return stringObjectMap;
    }

    /**
     * .
     * Description  4038信用卡查询密码设置
     *
     * @param certType           证件类型 （以银行在CODES/ETHNC中参数定义为准）
     * @param certNumber         证件号码
     * @param cardNoAfterFourBit 卡号后四位
     * @param applyResetMark     申请重置标志 （1：申请 2：重置 3：查询密码设置状态 4：清除交易密码设置）
     * @param queryProjectSelect 检查项目选择 （0、1、2串。系统根据银行的选择来对后续项进行检查。0为不检查，1为检查，2为复合检查。即系统要求所有1对应的选择项内容必须都符合卡系统中的值；所有2对应的选择项内容至少有一项符合卡系统中的值。
     *                           其中：
     *                           第一位：CVC2/CVV2
     *                           第二位：家庭电话
     *                           1：检查后6位
     *                           2：复合检查,检查后6位
     *                           第三位：出生年月日
     *                           第四位：手机号码
     *                           1：全值检查
     *                           2：复合检查,检查后6位
     *                           第五位：卡号
     *                           为1时，按卡号操作）
     * @param CVV2               因同一证件号码下卡号后四位有可能重复，CVC2/CVV2为必填项检查项目选择的第5位为1时，CVC2/CVV2为选填项
     * @param homeTel            家庭电话 （系统将过滤以下符号(、-、)；根据检查项目选择域上送的检查项目选择必填）
     * @param birthYearMonthDay  出生年月日 （YYMMDD，根据检查项目选择域上送的检查项目选择必填）
     * @param phoneCode          手机号码 （根据检查项目选择域上送的检查项目选择必填）
     * @param newPass            新查询密码 （ANSI98格式，详见“信息安全处理”PIN加密部分）
     * @param giveTransResetFee  收取交易重置手续费 (0或者空格：不收取费用；1：收取手续费；)
     * @param cardNo             卡号 （由于第17域“新密码”加密计算需要使用卡号，卡号域必填）
     * @param cardStatusQuery    卡片状态检查 （0：不检查，任何状态都允许操作 1：检查）
     * @return java.util.Map<java.lang.String, java.lang.Object>
     * @Author Zhang YiLong
     * @Date 2024/9/3 10:38
     */
    public Map<String, Object> queryPassSetup4038(String outletsOrg, String tellerNo, String certType, String certNumber, String cardNoAfterFourBit, String applyResetMark, String queryProjectSelect, String CVV2, String homeTel, String birthYearMonthDay, String phoneCode, String newPass, String giveTransResetFee, String cardNo, String cardStatusQuery) throws Exception {
        logger.info("对接服务层--金信微金融--银联信用卡--4038信用卡查询密码设置--开始");
        Map<String, Object> map = new HashMap<>();
        map.put("IDTYPE", certType);
        map.put("CUSTR-NBR", certNumber);
        map.put("CARDEND", cardNoAfterFourBit);
        map.put("APP-FLAG", applyResetMark);
        map.put("CHECKFLG", queryProjectSelect);
        map.put("CVC2", CVV2);
        map.put("HOME-TEL", homeTel);
        map.put("BIRTHDAY", birthYearMonthDay);
        map.put("MOB-PHONE", phoneCode);
        map.put("NEW-PWD", newPass);
        map.put("FEE-FLAG", giveTransResetFee);
        map.put("CARD-NBR", cardNo);
        map.put("STS-CHK", cardStatusQuery);
        map.put("outletsOrg", outletsOrg);
        //map.put("tellerNo", tellerNo);
        Map<String, Object> stringObjectMap = ylsjCreditCardSocketInfo("4038", map);
        logger.info("对接服务层--金信微金融--银联信用卡--4038信用卡查询密码设置--结束");
        return stringObjectMap;
    }

    /**
     * .
     * Description 3008通过证件号查询信用持卡人卡号
     *
     * @param certType           证件类型 （以银行在CODES/ETHNC中参数定义为准）
     * @param certNumber         证件号码
     * @param yesNoQueryPassMark 是否检查密码标志 （0：不检查密码 3：检查客户级查询密码）
     * @param pass               密码 （ANSI98格式，详见“信息安全处理”PIN加密部分“是否检查密码标志“为0-不检查密码时，可填写空格）
     * @param pagingMark         翻页标志 （首次查询上送空；翻页查询上送1；）
     * @param cardNo             卡号 （首次查询上送空；下翻页查询时上送最后一条记录中的卡号；）
     * @return java.util.Map<java.lang.String, java.lang.Object>
     * @Author Zhang YiLong
     * @Date 2024/9/10 9:13
     */
    public Map<String, Object> getCardNoByIdCard3008(String outletsOrg, String tellerNo, String certType, String certNumber, String yesNoQueryPassMark, String pass, String pagingMark, String cardNo) throws Exception {
        logger.info("对接服务层--金信微金融--银联信用卡--3008按证件号查询持卡人卡号--开始");
        Map<String, Object> map = new HashMap<>();
        map.put("KEYTYPE", certType);
        map.put("CUSTID", certNumber);
        map.put("PIN-FLAG", yesNoQueryPassMark);
        map.put("PIN", pass);
        map.put("RTN-IND", pagingMark);
        map.put("CARDNBR", cardNo);
        map.put("outletsOrg", outletsOrg);
        //map.put("tellerNo", tellerNo);
        Map<String, Object> stringObjectMap = ylsjCreditCardSocketInfo("3008", map);
        logger.info("对接服务层--金信微金融--银联信用卡--3008按证件号查询持卡人卡号--结束");
        return stringObjectMap;
    }

    /**
     * .
     * Description  获取获取信用卡基本信息
     *
     * @param mpParam 入参{cardNoTokenId	签约卡号唯一标识}
     * @return java.util.Map<java.lang.String, java.lang.Object>
     * @Author Yu Jiao
     * @Date 2024/9/9 10:11
     */
    public Map<String, Object> getCreditCardAcctInfo(Map<String, Object> mpParam) throws Exception {
        logger.info("银联信用卡--获取获取信用卡基本信息--业务开始--" + mpParam.toString());
        // 返回响应集合
        Map<String, Object> mpResp = new HashMap<String, Object>();
        // mchntNo：商户号
        String mchntNo = (String) mpParam.get("mchntNo");
        // custTokenId：客户唯一标识
        String custTokenId = (String) mpParam.get("custTokenId");
        // cardNoTokenId：签约卡号唯一标识
        String cardNoTokenId = (String) mpParam.get("cardNoTokenId");
        //网点机构
        String outletsOrg = (String) mpParam.get("outletsOrg");
        //柜员号
        String tellerNo = (String) mpParam.get("tellerNo");
        //step1 根据mchntNo：商户号；custTokenId：客户唯一标识；cardNoTokenId：签约卡号唯一标识 获取redis中的完整卡号
        String cardNo = (String) cacheInterface.hget(RedisKeyConst.DOCK_INSIDE_DIRECTC_OPEN_CUST_SIGN_INFO_KEY,
                RedisKeyConst.DOCK_INSIDE_DIRECTC_OPEN_CUST_SIGN_INFO_CARD_FIELD + mchntNo + ":" + custTokenId + ":" + cardNoTokenId);
        if (super.isEmpty(cardNo)) {
            logger.info("银联信用卡--获取获取信用卡基本信息--业务结束--" + MessageConst.RETURN_MSG_2000000003);
            // 返回状态码
            mpResp.put("errorCode", MessageConst.RETURN_CODE_1);
            // 业务状态码
            mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000000003);
            return mpResp;
        }
        // step2 获取 3001 接口信息
        logger.info("金信微金融--对接服务层--金信微金融对接服务层内部直连服务群模块配置--银联信用卡--3001信用卡账户查询--请求--实体--请求报文:" + cardNo);
        Map<String, Object> stringObjectMap1 = creditCardBaseInfoShow3001(outletsOrg, tellerNo, cardNo, "0", "", "");
        logger.info("金信微金融--对接服务层--金信微金融对接服务层内部直连服务群模块配置--银联信用卡--3001信用卡账户查询--应答--实体--应答报文:" + stringObjectMap1.toString());
        // response 返回 判断是否为空
        if (super.isEmpty(stringObjectMap1.get("body"))) {
            logger.info("银联信用卡--3001信用卡账户查询--业务结束--" + stringObjectMap1.get("errorMsg"));
            // 返回状态码
            mpResp.put("errorCode", MessageConst.RETURN_CODE_1);
            // 业务状态码
            mpResp.put("errorMsg", stringObjectMap1.get("errorMsg"));
            return mpResp;
        }
        Map<String, Object> mapWc = (Map<String, Object>) stringObjectMap1.get("body");
        mpResp.put("acctStatus", getCardStatChinese(""));
        //账户状态
        logger.info("金信微金融--对接服务层--金信微金融对接服务层内部直连服务群模块配置--银联信用卡--3002信用卡客户资料查询及更新--请求--实体--请求报文:" + mpParam);
        Map<String, Object> stringObjectMap = creditCardCustRescQuery3002(outletsOrg, tellerNo, null, cardNo);
        logger.info("金信微金融--对接服务层--金信微金融对接服务层内部直连服务群模块配置--银联信用卡--3002信用卡客户资料查询及更新--响应--实体--响应报文:" + stringObjectMap);
        Map<String, Object> map = (Map<String, Object>) stringObjectMap.get("body");

        if (!super.isEmpty(map)) {
            String custid = (String) map.get("CUSTID");
            List<Map<String, Object>> creditCardListNoPage = getCreditCardListNoPage(custid, outletsOrg);
            if (!super.isEmpty(creditCardListNoPage)) {
                for (Map<String, Object> creditCardMap : creditCardListNoPage) {
                    String cardNo1 = (String) creditCardMap.get("CARDNBR");
                    if (cardNo.equals(cardNo1)) {
                        String acctStatus = (String) creditCardMap.get("CARDSTAT");
                        logger.info("信用卡卡片状态：" + acctStatus);
                        mpResp.put("acctStatus", getCardStatChinese(acctStatus));
                    }
                }
            }
        }
        //未出账单金额，符号+未出账单金额
        String newBal = (String) mapWc.get("NEW-BAL");
        String amoutDouble = getAmoutDouble(newBal);
        mpResp.put("outstdBillAmt", super.isEmpty(newBal) ? "0" : (String) mapWc.get("NEWBALFG") + amoutDouble);

        if (!ObjectUtils.isEmpty(mapWc.get("STMT-DTE"))) {
            String stmtDte = (String) mapWc.get("STMT-DTE");
            Date formatDate = super.formatDate(stmtDte, "yyyyMMdd");
            // 业务状态码
            //上次账单日+1日
            Calendar calendar1 = Calendar.getInstance();
            calendar1.setTime(formatDate);
            calendar1.add(Calendar.DATE, 1);
            Date date1 = calendar1.getTime();
            String formatDate1 = super.formatDate(date1, "yyyyMMdd");
            mpResp.put("outstdBillStartDay", formatDate1);
            //上次账单日取年月+1月
            Calendar calendar2 = Calendar.getInstance();
            calendar2.setTime(formatDate);
            calendar2.add(Calendar.MONTH, 1);
            Date date3 = calendar2.getTime();
            String formatDate3 = super.formatDate(date3, "yyyyMM");
            String formatDate2 = super.formatDate(date3, "yyyyMMdd");
            mpResp.put("outstdBillEndDay", formatDate2);
            //上次账单日取年月+1月
            mpResp.put("outstdBillYearMonth", formatDate3);
        } else {
            //账单日
            String billDay = (String) mapWc.get("CYCL-NBR");
            //比较日期：
            if (super.isNotEmpty(billDay)) {
                Calendar calendar1 = Calendar.getInstance();
                calendar1.setTime(new Date());
                int today = calendar1.get(Calendar.DATE);
                if (today <= Integer.parseInt(billDay)) {
                    //账单结束时间为，系统当前年月+billDay
                    String curYearMonth = super.getDateFormat(System.currentTimeMillis(), "yyyyMM");
                    String endDate = curYearMonth + (billDay.length() > 1 ? billDay : "0" + billDay);
                    Calendar calendar2 = Calendar.getInstance();
                    Date formatDate = super.formatDate(endDate, "yyyyMMdd");
                    calendar2.setTime(formatDate);
                    calendar2.add(Calendar.MONTH, -1);
                    calendar2.add(Calendar.DATE, 1);
                    Date date1 = calendar2.getTime();
                    String formatDate1 = super.formatDate(date1, "yyyyMMdd");
                    mpResp.put("outstdBillStartDay", formatDate1);
                    //账单结束时间为，系统当前年月+billDay
                    mpResp.put("outstdBillEndDay", endDate);
                    mpResp.put("outstdBillYearMonth", curYearMonth);
                } else {
                    String curYearMonth = super.getDateFormat(System.currentTimeMillis(), "yyyyMM");
                    Calendar calendar2 = Calendar.getInstance();
                    Date formatDate = super.formatDate(curYearMonth, "yyyyMM");
                    calendar2.setTime(formatDate);
                    calendar2.add(Calendar.MONTH, 1);
                    Date date1 = calendar2.getTime();
                    String formatDate1 = super.formatDate(date1, "yyyyMM");
                    String endDate = formatDate1 + (billDay.length() > 1 ? billDay : "0" + billDay);
                    mpResp.put("outstdBillEndDay", endDate);
                    //账单开始时间为本月，加1日
                    Calendar calendar3 = Calendar.getInstance();
                    calendar3.setTime(formatDate);
                    calendar3.add(Calendar.MONTH, -1);
                    calendar3.add(Calendar.DATE, 1);
                    Date date2 = calendar3.getTime();
                    String formatDate2 = super.formatDate(date2, "yyyyMMdd");
                    //账单开始时间为本月，加1日
                    mpResp.put("outstdBillStartDay", formatDate2);
                    //账单开始时间为下月
                    mpResp.put("outstdBillYearMonth", endDate.substring(0, 6));
                }
            }
        }
        mpResp.put("outstdBillYearMonth", "000000");
        // step3 获取 3005 接口信息
        logger.info("金信微金融--对接服务层--金信微金融对接服务层内部直连服务群模块配置--银联信用卡--3005信用卡账单头查询--请求--实体--请求报文:" + cardNo);
        Map<String, Object> stringObjectMap2 = creditCardBillHeadQuery3005(outletsOrg, tellerNo, cardNo, "0", "L", "0", "");
        Map<String, Object> mapYc = (Map<String, Object>) stringObjectMap2.get("body");
        // response 返回 判断是否为空
        if (super.isEmpty(stringObjectMap2.get("body"))) {
            logger.info("银联信用卡--3005信用卡账单头查询--业务结束--" + stringObjectMap2.get("errorMsg"));
            // 返回状态码
            mpResp.put("errorCode", MessageConst.RETURN_CODE_1);
            // 业务状态码
            mpResp.put("errorMsg", stringObjectMap2.get("errorMsg"));
            return mpResp;
        }
        //本期应还--如果有溢缴款存在，则该值为零；
        String amount = (String) mapYc.get("AMOUNT");
        String amoutDouble2 = getAmoutDouble(amount);
        mpResp.put("sbrtAmt", super.isEmpty(amount) ? "0" : amoutDouble2);
        //已出还款日(取截止还款日期)
        mpResp.put("issuedRepaymDay", mapYc.get("DUEDATE"));
        //已出账单年月
        mpResp.put("issuedBillYearMonth", "20" + (String) mapYc.get("TRAN-YM"));

        mpResp.put("errorCode", MessageConst.RETURN_CODE_0);
        mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000000001);
        logger.info("银联信用卡--3005信用卡账单头查询--业务结束--" + mpResp.toString());
        return mpResp;
    }

    public List<Map<String, Object>> getCreditCardListNoPage(String certNo, String transOrg) throws Exception {
        logger.info("获取客户签约卡列表信息业务开始");
        //翻页标志
        String pagingMark = "";
        //卡号
        String cardNo = "";
        //证件类型
        String certType;
        //通过idNo证件号长度判断身份证类型
        if (certNo.length() == 15) {
            certType = "02";
        } else {
            certType = "01";
        }
        List<Map<String, Object>> mapWc = new ArrayList<>();
        // 循环查询 翻页标志为0时结束循环
        while (!"0".equals(pagingMark)) {
            // step2 获取 3008 接口信息
            logger.info("金信微金融--对接服务层--金信微金融对接服务层内部直连服务群模块配置--银联信用卡--3008按证件号查询持卡人卡号--请求--实体--请求报文:");
            Map<String, Object> stringObjectMap = getCardNoByIdCard3008(transOrg, null, certType, certNo, "0", " ", pagingMark, cardNo);
            logger.info("金信微金融--对接服务层--金信微金融对接服务层内部直连服务群模块配置--银联信用卡--3008按证件号查询持卡人卡号--应答--实体--应答报文:" + stringObjectMap.toString());
            //step3 处理返回数据
            Map<String, Object> getMap = (Map<String, Object>) stringObjectMap.get("body");
            List<Map<String, Object>> mapList = (List<Map<String, Object>>) getMap.get("row");
            //更新最后一条卡号
            cardNo = (String) mapList.get(mapList.size() - 1).get("CARDNBR");
            //更新翻页标志
            pagingMark = (String) getMap.get("RTN-IND");
            //添加到集合
            mapWc.addAll(mapList);
        }

        List<Map<String, Object>> cardhdCreditCardList = new ArrayList<>();
        for (Map<String, Object> map : mapWc) {
            Map<String, Object> rspMap = new HashMap<>();
            //卡片状态 正常为空
            String cardStat = (String) map.get("CARDSTAT");
            logger.info("银联信用卡--卡状态异常--" + cardStat + map.get("CARDNBR"));
            if (!super.isEmpty(cardStat)) {
                //主附卡标志 --1=主卡，2-9=附卡
                String cardMark = (String) map.get("MAFLAG");
                rspMap.put("cardType", "1".equals(cardMark) ? "04" : "05");
                // cardNo--签约卡号
                String cardNum = (String) map.get("CARDNBR");
                rspMap.put("CARDNBR", cardNum);
                rspMap.put("CARDSTAT", cardStat);
                cardhdCreditCardList.add(rspMap);
            }
        }
        logger.info("银联信用卡--卡状态异常列表--" + cardhdCreditCardList);
        return cardhdCreditCardList;
    }


    /**
     * .
     * Description  "获取信用卡账单信息 本接口只获取历史账单信息（未出账单和已出账单在账户信息中返回）"
     *
     * @param mpParam 入参
     * @return java.util.Map<java.lang.String, java.lang.Object>
     * @Author Yu Jiao
     * @Date 2024/9/6 11:06
     */
    public Map<String, Object> getCreditCardHistoryBillInfo(Map<String, Object> mpParam) throws Exception {
        // 返回响应集合
        Map<String, Object> mpResp = new HashMap<String, Object>();
        // mchntNo：商户号
        String mchntNo = (String) mpParam.get("mchntNo");
        // custTokenId：客户唯一标识
        String custTokenId = (String) mpParam.get("custTokenId");
        // cardNoTokenId：签约卡号唯一标识
        String cardNoTokenId = (String) mpParam.get("cardNoTokenId");
        //billYearMonth: 账单年月
        String billYearMonth = (String) mpParam.get("billYearMonth");
        //账单年月yyMM
        billYearMonth = billYearMonth.substring(2);
        //网点机构
        String outletsOrg = (String) mpParam.get("outletsOrg");
        //柜员号
        String tellerNo = (String) mpParam.get("tellerNo");
        //step1 根据mchntNo：商户号；custTokenId：客户唯一标识；cardNoTokenId：签约卡号唯一标识 获取redis中的完整卡号
        String cardNo = (String) cacheInterface.hget(RedisKeyConst.DOCK_INSIDE_DIRECTC_OPEN_CUST_SIGN_INFO_KEY,
                RedisKeyConst.DOCK_INSIDE_DIRECTC_OPEN_CUST_SIGN_INFO_CARD_FIELD + mchntNo + ":" + custTokenId + ":" + cardNoTokenId);
        if (super.isEmpty(cardNo)) {
            logger.info("银联信用卡--获取获取信用卡基本信息--业务结束--" + MessageConst.RETURN_MSG_2000000003);
            // 返回状态码
            mpResp.put("errorCode", MessageConst.RETURN_CODE_1);
            // 业务状态码
            mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000000003);
            return mpResp;
        }
        logger.info("金信微金融--对接服务层--金信微金融对接服务层内部直连服务群模块配置--银联信用卡--3005信用卡账单头查询--请求--实体--请求报文:" + cardNo);
        Map<String, Object> stringObjectMap = creditCardBillHeadQuery3005(outletsOrg, tellerNo, cardNo, billYearMonth, "L", "0", "");
        Map<String, Object> mapYc = (Map<String, Object>) stringObjectMap.get("body");
        // response 返回 判断是否为空
        if (super.isEmpty(mapYc)) {
            logger.info("银联信用卡--3005信用卡账单头查询--业务结束--" + stringObjectMap.get("errorMsg"));
            // 返回状态码
            mpResp.put("errorCode", MessageConst.RETURN_CODE_1);
            // 业务状态码
            mpResp.put("errorMsg", stringObjectMap.get("errorMsg"));
            return mpResp;
        }
        //本期账单金额--此金额包括上期未还、本期发生、利息、调整等金额，是账单日时的实际余额值；
        //本期应还--如果有溢缴款存在，则该值为零；
        String amount = (String) mapYc.get("AMOUNT");
        String amoutDouble2 = getAmoutDouble(amount);
        mpResp.put("billAmt", super.isEmpty(amount) ? "0.00" : amoutDouble2);
        //mpResp.put("billAmt", mapYc.get("STMTAMT"));
        String stmtdate = (String) mapYc.get("STMTDATE");
        //本次账单日-1月
        Calendar calendar = Calendar.getInstance();
        Date formatDate = super.formatDate(stmtdate, "yyyyMMdd");
        calendar.setTime(formatDate);
        calendar.add(Calendar.MONTH, -1);
        calendar.add(Calendar.DATE, 1);
        Date lastMonth = calendar.getTime();
        String yyyyMMdd = super.formatDate(lastMonth, "yyyyMMdd");
        //本期账单开始日
        mpResp.put("billStartDay", yyyyMMdd);
        //本次账单结束日
        mpResp.put("billEndDay", mapYc.get("STMTDATE"));
        //账单年月
        mpResp.put("billYearMonth", "20" + (String) mapYc.get("TRAN-YM"));

        mpResp.put("errorCode", MessageConst.RETURN_CODE_0);
        mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000000001);
        logger.info("银联信用卡--3005信用卡账单头查询--业务结束--" + MessageConst.RETURN_MSG_2000000001);
        return mpResp;
    }

    private String getAmoutDouble(Object amount) {
        if (ObjectUtils.isEmpty(amount)) {
            amount = 0;
        }
        Double i = Double.parseDouble(amount.toString());
        double j = i / 100d;
        DecimalFormat df = new DecimalFormat("0.00");
        String format = df.format(j);
        return format;
    }

    public static void main(String[] args) throws Exception {
        getCardStatChinese("L");
        System.out.println(getCardStatChinese("null"));
    }

    /**
     * .
     * Description  获取信用卡账单列表（未出账，已出账，历史账单）
     *
     * @param mpParam 入参{cardNoTokenId	签约卡号唯一标识；
     *                * secCheckIdent	安全校验标识；
     *                * billYearMonth 	账单年月；
     *                * pagingMark 	翻页标志；
     *                * entryDate 	入账日期；
     *                * recordDate 	记录日期；
     *                * conTime 	消费时间；
     *                * transSeqNo 	交易流水号}
     * @return java.util.Map<java.lang.String, java.lang.Object>
     * @Author Yu Jiao
     * @Date 2024/9/6 13:44
     */
    public Map<String, Object> getCreditCardHistoryBillDetailedList(Map<String, Object> mpParam) throws Exception {
        // 返回响应集合
        Map<String, Object> mpResp = new HashMap<String, Object>();
        // mchntNo：商户号
        String mchntNo = (String) mpParam.get("mchntNo");
        // custTokenId：客户唯一标识
        String custTokenId = (String) mpParam.get("custTokenId");
        // cardNoTokenId：签约卡号唯一标识
        String cardNoTokenId = (String) mpParam.get("cardNoTokenId");
        //billYearMonth: 账单年月
        String billYearMonth = (String) mpParam.get("billYearMonth");
        //翻页标识
        String pagingMark = objectToString(mpParam.get("pagingMark"));
        //入账日期
        String entryDate = objectToString(mpParam.get("entryDate"));
        //记录日期
        String recordDate = objectToString(mpParam.get("recordDate"));
        //消费时间
        String conTime = objectToString(mpParam.get("conTime"));
        //交易流水号
        String transSeqNo = objectToString(mpParam.get("transSeqNo"));
        //网点机构
        String outletsOrg = objectToString(mpParam.get("outletsOrg"));
        //柜员号
        String tellerNo = objectToString(mpParam.get("tellerNo"));
        //step1 根据mchntNo：商户号；custTokenId：客户唯一标识；cardNoTokenId：签约卡号唯一标识 获取redis中的完整卡号
        String cardNo = (String) cacheInterface.hget(RedisKeyConst.DOCK_INSIDE_DIRECTC_OPEN_CUST_SIGN_INFO_KEY,
                RedisKeyConst.DOCK_INSIDE_DIRECTC_OPEN_CUST_SIGN_INFO_CARD_FIELD + mchntNo + ":" + custTokenId + ":" + cardNoTokenId);
        if (super.isEmpty(cardNo)) {
            logger.info("银联信用卡--获取获取信用卡基本信息--业务结束--" + MessageConst.RETURN_MSG_2000000003);
            // 返回状态码
            mpResp.put("errorCode", MessageConst.RETURN_CODE_1);
            // 业务状态码
            mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000000003);
            return mpResp;
        }
        //step2 查询账单列表
        //获取当前系统时间--年月（yyyyMM）todo
        String curYearMonth = super.getDateFormat(System.currentTimeMillis(), "yyyyMM");
        Calendar calendar = Calendar.getInstance();
        Date formatDate = super.formatDate(curYearMonth, "yyyyMM");
        calendar.setTime(formatDate);
        calendar.add(Calendar.MONTH, 1);
        Date nextMonth = calendar.getTime();
        String yyyyMMNext = super.formatDate(nextMonth, "yyyyMM");
        if (Integer.parseInt(billYearMonth)>Integer.parseInt(yyyyMMNext)){
            logger.info("银联信用卡--获取获取信用卡基本信息--业务结束--" + MessageConst.RETURN_MSG_2000000003);
            // 返回状态码
            mpResp.put("errorCode", MessageConst.RETURN_CODE_1);
            // 业务状态码
            mpResp.put("errorMsg", "所选日期超出可查范围！");
            return mpResp;
        }
        //step2.1 查询当前系统时间是否等于或小于账单年月(等于查询未出账单，其余查询历史或已出账单)
        Map<String, Object> stringObjectMap = new HashMap<>();
        boolean flagCurrent = true;
        //step2.1 查询日期是否为当前年月
        if ("000000".equals(billYearMonth)) {
            //未出账单明细 获取 3011 接口信息
            logger.info("金信微金融--对接服务层--金信微金融对接服务层内部直连服务群模块配置--银联信用卡--3011信用卡未出账单交易明细查询--请求--实体--请求报文:" + mpParam);
            stringObjectMap = outstandingBillDetailed3011(outletsOrg, tellerNo, cardNo, "L", pagingMark,
                    "1", "1", entryDate, recordDate, conTime, transSeqNo, "0", "");
            logger.info("金信微金融--对接服务层--金信微金融对接服务层内部直连服务群模块配置--银联信用卡--3011信用卡未出账单交易明细查询--响应--实体--响应报文:" + stringObjectMap);
        } else {
            flagCurrent = false;
            //已出、历史账单明细 获取 3006 接口信息
            //账单年月yyMM
            billYearMonth = billYearMonth.substring(2);
            logger.info("金信微金融--对接服务层--金信微金融对接服务层内部直连服务群模块配置--银联信用卡--3006信用卡账单明细查询--请求--实体--请求报文:" + mpParam);
            stringObjectMap = creditCardHisBillDetailed3006(outletsOrg, tellerNo, cardNo, billYearMonth, "L", pagingMark, entryDate, recordDate,
                    conTime, transSeqNo, "1", "1", "0", "");
            logger.info("金信微金融--对接服务层--金信微金融对接服务层内部直连服务群模块配置--银联信用卡--3006信用卡账单明细查询--响应--实体--响应报文:" + stringObjectMap);
        }
        //step3 处理返回数据
        Map<String, Object> getMap = (Map<String, Object>) stringObjectMap.get("body");
        // response 返回 判断是否为空
        if (super.isEmpty(getMap)) {
            logger.info("银联信用卡--3006信用卡账单明细查询--业务结束--" + stringObjectMap.get("errorMsg"));
            // 返回状态码
            mpResp.put("errorCode", MessageConst.RETURN_CODE_1);
            // 业务状态码
            mpResp.put("errorMsg", stringObjectMap.get("errorMsg"));
            return mpResp;
        }
        List<Map<String, Object>> mapList = (List<Map<String, Object>>) getMap.get("row");
        String pagingMarkResp = (String) getMap.get("RTN-IND");
        List<Map<String, Object>> listResp = new ArrayList<>();
        if (mapList.size() > 0) {// 处理返回数据
            for (Map<String, Object> map : mapList) {
                Map<String, Object> mapResp = new HashMap<>();
                mapResp.put("entryDate", map.get("VAL-DATE"));
                mapResp.put("recordDate", map.get("PUR-DATE"));
                mapResp.put("conTime", map.get("PUR-TIME"));
                mapResp.put("transSeqNo", map.get("TRANNO"));
                //todo 待转译成汉字
                String hh24missTime = (String) map.get("PUR-TIME"); // 假设是 HH24miss 格式
                //首位补0
                if (hh24missTime.length() < 7) {
                    hh24missTime = "00" + hh24missTime;
                }
                if (hh24missTime.length() < 8){
                    hh24missTime = "0" + hh24missTime;
                }
                hh24missTime = hh24missTime.substring(0, 6);
                String ss = hh24missTime.substring(0, 2) + ":" + hh24missTime.substring(2, 4) + ":" + hh24missTime.substring(4, 6);
                mapResp.put("transType", ss);
                //AMOUNT-FL	AMT-FLAG(未出账单为AMT-FLAG，已出账单为AMOUNT-FL)
                Object amount = map.get("AMOUNT");
                if (ObjectUtils.isEmpty(amount)) {
                    amount = 0;
                }
                Double i = Double.parseDouble(amount.toString());
                double j = i / 100d;
                DecimalFormat df = new DecimalFormat("0.00");
                String format = df.format(j);
                if (flagCurrent) {
                    mapResp.put("transAmt", map.get("AMT-FLAG") + format);
                } else {
                    mapResp.put("transAmt", map.get("AMOUNT-FL") + format);
                }
                mapResp.put("transDesc", map.get("DESLINE1"));
                listResp.add(mapResp);
            }
        }
        mpResp.put("creditCardBillDetailedList", listResp);
        mpResp.put("pagingMarkResp", pagingMarkResp);
        mpResp.put("errorCode", MessageConst.RETURN_CODE_0);
        mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000000001);
        logger.info("银联信用卡--获取账单列表明细查询--业务结束--" + mpResp);
        return mpResp;
    }

    /**
     * .
     * Description  信用卡客户资料查询及更新
     *
     * @param pidNo 入参
     * @return java.util.Map<java.lang.String, java.lang.Object>
     * @Author Yu Jiao
     * @Date 2024/9/14 13:35
     */
    public Map<String, Object> creditCardCustRescQuery3002(String transOrg, String tellerNo, String pidNo, String cardNo) throws Exception {
        logger.info("对接服务层--金信微金融--银联信用卡--3002信用卡客户资料查询及更新--开始");
        Map<String, Object> map = new HashMap<>();
        if (pidNo == null) {
            //卡号
            map.put("CARDNBR", cardNo);
            //查询方式("1：按卡号查询; 2：按证件号查询; 3：按手机号查询")
            map.put("INQOPT", "1");
            //证件类型
            map.put("KEYTYPE", "");
            //证件号码
            map.put("CUSTID", "");
        } else {
            //卡号
            map.put("CARDNBR", "");
            //查询方式("1：按卡号查询; 2：按证件号查询; 3：按手机号查询")
            map.put("INQOPT", "2");
            //证件类型
            map.put("KEYTYPE", pidNo.length() == 18 ? "01" : "02");
            //证件号码
            map.put("CUSTID", pidNo);
        }
        //是否检查密码标志(0：不检查密码 1：检查卡片级查询密码  2：检查取款密码  3：检查客户级查询密码)
        map.put("PIN-FLAG", "0");
        //密码
        map.put("PWD", "");
        //选项(1:查询 2：修改  3：按位图修改 4：新增（仅北京银行）按手机号码方式查询时，只能查询不能修改，也不能按位图修改)
        map.put("OPTION", "1");
        map.put("NATION", "");
        map.put("MARRIED", "");
        map.put("EDUCATION", "");
        map.put("JOBPOSIT", "");
        map.put("HOMEPHONE", "");
        map.put("BUSIPHONE", "");
        map.put("BUSIEXT", "");
        map.put("MOBILEPHONE", "");
        map.put("EMAIL", "");
        map.put("FAXNO", "");
        map.put("RESIDEYES", "");
        map.put("RESIDESTS", "");
        map.put("BUSINAME", "");
        map.put("DEPT", "");
        map.put("TECTITLE", "");
        map.put("TRADE", "");
        map.put("BUSITYPE", "");
        map.put("JOBYES", "");
        map.put("EARNING", "");
        map.put("SPOUSERN", "");
        map.put("GENDER", "");
        map.put("LAYCODE1", "");
        map.put("LAYCODE2", "");
        map.put("FORECOMP", "");
        map.put("FJOBTIME", "");
        map.put("SMSYN", "");
        map.put("ID-DTE", "");
        map.put("HTEL-AREA", "");
        map.put("MAIL-CODE", "");
        map.put("BUSINAME2", "");
        map.put("ID-ISSDT", "");
        map.put("ISSDEPT", "");
        map.put("QQ-NBR", "");
        map.put("WX-NBR", "");
        map.put("EMAIL-IN", "");
        map.put("SIGN-FLAG", "");
        map.put("ISSDEPT-IF", "");
        map.put("POI-CODE", "");
        map.put("SCHLNM-CH", "");
        map.put("SCHLNM-EN", "");
        map.put("ENROLL-DATE", "");
        map.put("GRADU-DATE", "");
        map.put("LAYCODE3", "");
        map.put("LAYCODE4", "");
        map.put("RL-VAL", "");
        map.put("CAR-ID", "");
        map.put("BITMAP", "");
        map.put("CUST_ID19", "");
        map.put("NATION_CD", "");
        map.put("SPE_CUST", "");
        map.put("SURNAME", "");
        map.put("SMS_YN", "");
        map.put("GATNBR", "");
        map.put("FORECOMP2", "");
        map.put("ETHNIC", "");
        map.put("MO_AREA", "");
        map.put("RESI_TAXID", "");
        map.put("ID_EXP_Y", "");
        map.put("ENGNAME", "");
        map.put("OCCU_TYPE", "");
        map.put("OCCU_DES", "");
        map.put("CUSTR_REF", "");
        map.put("BIRTHDAY", "");
        map.put("CLASS_CODE", "");
        map.put("TECH_LEVEL", "");
        map.put("BUSI_LEVEL", "");
        map.put("ID_NCK_EXP", "");
        map.put("AC_NOTICE", "");
        map.put("OCPAT", "");
        map.put("transOrg", transOrg);
        //map.put("tellerNo",tellerNo );
        Map<String, Object> stringObjectMap = ylsjCreditCardSocketInfo("3002", map);
        logger.info("对接服务层--金信微金融--银联信用卡--3002信用卡客户资料查询及更新--结束");
        return stringObjectMap;
    }
}
