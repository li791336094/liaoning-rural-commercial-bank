package com.cn.lnrcc.mshop.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

/**
 * @对接服务层--金信微金融对接服务层内部直连服务群模块配置
 * @author 包洪利
 * @ jiang66 2022-07-08 初版更新 增加排队叫号系统-推送叫号
 *   jiang66 2022-07-14 version1.1 增加开放平台-客户签约查询
 */
@Configuration
public class DockInsideDirectcConfig {

	private final static Logger logger = LoggerFactory.getLogger(DockInsideDirectcConfig.class);

//    /** 对接服务层--金信微金融对接服务层内部直连服务群模块配置 */
//    @Autowired
//    private DockInsideDirectcConfig dockInsideDirectcConfig;

	/** 对接服务层--金信微金融对接服务层内部直连服务群--参数--样例 */
	@Value("${dock.inside.directc.param.sample}")
	private String sample;
	/** 对接服务层--金信微金融对接服务层内部直连服务群模块配置--直连--编码格式 */
	@Value("${dock.inside.directc.http.httpEncode}")
	private String httpEncode;
	/** 对接服务层--金信微金融对接服务层内部直连服务群模块配置--直连--超时时间 */
	@Value("${dock.inside.directc.http.httpTimeOut}")
	private int httpTimeOut;
	/** 对接服务层--金信微金融对接服务层内部直连服务群模块配置--直连--报文格式 */
	@Value("${dock.inside.directc.http.httpMessageFormat}")
	private String httpMessageFormat;

	/** 对接服务层--金信微金融对接服务层内部直连服务群模块配置--直连--排队叫号系统--请求ip地址 */
	@Value("${dock.inside.directc.quec.httpQuecUrl}")
	private String httpQuecUrl;
	/** 对接服务层--金信微金融对接服务层内部直连服务群模块配置--直连--排队叫号系统--请求接口--推送叫号 */
	@Value("${dock.inside.directc.quec.httpQuecCallNoService}")
	private String httpQuecCallNoService;

	/** 对接服务层--金信微金融对接服务层内部直连服务群模块配置--直连--开放平台--请求ip地址 */
	@Value("${dock.inside.directc.open.httpOpenUrl}")
	private String httpOpenUrl;
	/** 对接服务层--金信微金融对接服务层内部直连服务群模块配置--直连--开放平台--请求接口--客户签约查询 */
	@Value("${dock.inside.directc.open.httpOpenCustomerSignQuery}")
	private String httpOpenCustomerSignQuery;
	/** 对接服务层--金信微金融对接服务层内部直连服务群模块配置--直连--开放平台--版本 */
	@Value("${dock.inside.directc.open.httpOpenVersionName}")
	private String httpOpenVersionName;
	/** 对接服务层--金信微金融对接服务层内部直连服务群模块配置--直连--开放平台--渠道类型 */
	@Value("${dock.inside.directc.open.httpOpenTxnChannel}")
	private String httpOpenTxnChannel;
	/** 对接服务层--金信微金融对接服务层内部直连服务群模块配置--直连--开放平台--请求接口--获取行政区机构信息 */
	@Value("${dock.inside.directc.open.httpOpenAdministOrgInfoQuery}")
	private String httpOpenAdministOrgInfoQuery;
	/** 对接服务层--金信微金融对接服务层内部直连服务群模块配置--直连--开放平台--请求接口--发送短信验证码 */
	@Value("${dock.inside.directc.open.httpOpenSndMsgVerfNo}")
	private String httpOpenSndMsgVerfNo;
	/** 对接服务层--金信微金融对接服务层内部直连服务群模块配置--直连--开放平台--请求接口--验证短信验证码 */
	@Value("${dock.inside.directc.open.httpOpenVerfMsgVerfNo}")
	private String httpOpenVerfMsgVerfNo;
	/** 对接服务层--金信微金融对接服务层内部直连服务群模块配置--直连--开放平台--请求接口--设定行政区机构信息 */
	@Value("${dock.inside.directc.open.httpOpenAdministOrgInfoSet}")
	private String httpOpenAdministOrgInfoSet;
	/** 对接服务层--金信微金融对接服务层内部直连服务群模块配置--直连--开放平台--配置文件目录 */
	@Value("${dock.inside.directc.open.httpOpenConf}")
	private String httpOpenConf;
	/** 对接服务层--金信微金融对接服务层内部直连服务群模块配置--直连--开放平台--私钥 */
	@Value("${dock.inside.directc.open.httpOpenPriKey}")
	private String httpOpenPriKey;
	/** 对接服务层--金信微金融对接服务层内部直连服务群模块配置--直连--开放平台--操作类型 */
	@Value("${dock.inside.directc.open.httpOpenMnpltTp}")
	private String httpOpenMnpltTp;
	/** 对接服务层--金信微金融对接服务层内部直连服务群模块配置--直连--开放平台--清算日期差异数 */
	@Value("${dock.inside.directc.open.settleDateDiffDiffCount}")
	private int settleDateDiffDiffCount;

	/** 对接服务层--金信微金融对接服务层内部直连服务群模块配置--直连--crm--请求ip地址 */
	@Value("${dock.inside.directc.crm.httpCrmUrl}")
	private String httpCrmUrl;
	/** 对接服务层--金信微金融对接服务层内部直连服务群模块配置--直连--crm--请求接口--根据客户手机号或者证件号查询客户标签接口 */
	@Value("${dock.inside.directc.crm.httpCrmQueryCustLabel}")
	private String httpCrmQueryCustLabel;
	/** 对接服务层--金信微金融对接服务层内部直连服务群模块配置--直连--crm系统--请求接口--自定义标签管理--列表查询 */
	@Value("${dock.inside.directc.crm.httpCrmListQuery}")
	private String httpCrmListQuery;
	/** 对接服务层--金信微金融对接服务层内部直连服务群模块配置--直连--crm系统--请求接口--自定义标签管理--修改 */
	@Value("${dock.inside.directc.crm.httpCrmModify}")
	private String httpCrmModify;
	/** 对接服务层--金信微金融对接服务层内部直连服务群模块配置--直连--crm系统--请求接口--自定义标签管理--新增 */
	@Value("${dock.inside.directc.crm.httpCrmNewadd}")
	private String httpCrmNewadd;
	/** 对接服务层--金信微金融对接服务层内部直连服务群模块配置--直连--crm系统--请求接口--自定义标签管理--删除 */
	@Value("${dock.inside.directc.crm.httpCrmDel}")
	private String httpCrmDel;
	/** 对接服务层--金信微金融对接服务层内部直连服务群模块配置--直连--crm系统--请求接口--客户视图--自定义标签列表查询 */
	@Value("${dock.inside.directc.crm.httpCrmCustomTagListQuery}")
	private String httpCrmCustomTagListQuery;
	/** 对接服务层--金信微金融对接服务层内部直连服务群模块配置--直连--crm系统--请求接口--客户视图--给客户绑定标签 */
	@Value("${dock.inside.directc.crm.httpCrmCustBindFixTag}")
	private String httpCrmCustBindFixTag;
	/** 对接服务层--金信微金融对接服务层内部直连服务群模块配置--直连--crm系统--请求接口--客户视图--删除客户标签 */
	@Value("${dock.inside.directc.crm.httpCrmDelCustTag}")
	private String httpCrmDelCustTag;

	/** 对接服务层--金信微金融对接服务层内部直连服务群模块配置--直连--企业微信系统--企业微信系统--线索推送地址 */
	@Value("${dock.inside.directc.qws.httpQwsUrl}")
	private String httpQwsUrl;
	/** 对接服务层--金信微金融对接服务层内部直连服务群模块配置--直连--企业微信系统--推送客户营销线索信息接口 */
	@Value("${dock.inside.directc.qws.httpQwsPushCustMarketClueInfo}")
	private String httpQwsPushCustMarketClueInfo;
	/** 对接服务层--金信微金融对接服务层内部直连服务群模块配置--直连--企业微信系统--获取企微客户经理信息 */
	@Value("${dock.inside.directc.qws.httpQwsGetQwsCustMngInfo}")
	private String httpQwsGetQwsCustMngInfo;
	/** 对接服务层--金信微金融对接服务层内部直连服务群模块配置--直连--企业微信系统--超时时间 */
	@Value("${dock.inside.directc.qws.httpQwsTimeOut}")
	private int httpQwsTimeOut;

	/** 对接服务层--金信微金融对接服务层内部直连服务群模块配置--直连--加密平台--测试环境配置参数 */
	@Value("${dock.inside.directc.encryp.encrypConfigFile}")
	private String encrypConfigFile;
	/** 对接服务层--金信微金融对接服务层内部直连服务群模块配置--直连--加密平台--通讯参数--服务IP */
	@Value("${dock.inside.directc.encryp.socket.encrypHost}")
	private String encrypHost;
	/** 对接服务层--金信微金融对接服务层内部直连服务群模块配置--直连--加密平台--通讯参数--服务端口 */
	@Value("${dock.inside.directc.encryp.socket.encrypPort}")
	private String encrypPort;
	/** 对接服务层--金信微金融对接服务层内部直连服务群模块配置--直连--加密平台--通讯参数--密钥 */
	@Value("${dock.inside.directc.encryp.socket.encrypSecretKey}")
	private String encrypSecretKey;
	/** 对接服务层--金信微金融对接服务层内部直连服务群模块配置--直连--加密平台--通讯参数--系统ID */
	@Value("${dock.inside.directc.encryp.socket.encrypSysId}")
	private String encrypSysId;
	/** 对接服务层--金信微金融对接服务层内部直连服务群模块配置--直连--加密平台--通讯参数--应用ID */
	@Value("${dock.inside.directc.encryp.socket.encrypAppId}")
	private String encrypAppId;
	/** 对接服务层--金信微金融对接服务层内部直连服务群模块配置--直连--加密平台--加密服务--转加密--源PIN格式 */
	@Value("${dock.inside.directc.encryp.cssp.e142.format1}")
	private String format1E142;
	/** 对接服务层--金信微金融对接服务层内部直连服务群模块配置--直连--加密平台--加密服务--转加密--目的PIN格式 */
	@Value("${dock.inside.directc.encryp.cssp.e142.format2}")
	private String format2E142;
	/** 对接服务层--金信微金融对接服务层内部直连服务群模块配置--直连--加密平台--加密服务--转加密--检验标识 */
	@Value("${dock.inside.directc.encryp.cssp.e142.checkFlag}")
	private String checkFlagE142;
	/** 对接服务层--金信微金融对接服务层内部直连服务群模块配置--直连--加密平台--加密服务--弱密码校验--PIN格式 */
	@Value("${dock.inside.directc.encryp.cssp.e149.format}")
	private String formatE149;
	/** 对接服务层--金信微金融对接服务层内部直连服务群模块配置--直连--加密平台--加密服务--特殊PIN转换--模式标志 */
	@Value("${dock.inside.directc.encryp.cssp.e214.pinMode}")
	private String pinModeE214;
	/** 对接服务层--金信微金融对接服务层内部直连服务群模块配置--直连--加密平台--加密服务--特殊PIN转换--PIN格式 */
	@Value("${dock.inside.directc.encryp.cssp.e214.format}")
	private String formatE214;
	/** 对接服务层--金信微金融对接服务层内部直连服务群模块配置--直连--加密平台--加密服务--CFCA控件转加密接口--模式标志 */
	@Value("${dock.inside.directc.encryp.cssp.e215.mode}")
	private int modeE215;
	/** 对接服务层--金信微金融对接服务层内部直连服务群模块配置--直连--加密平台--加密服务--CFCA控件转加密接口--PIN格式 */
	@Value("${dock.inside.directc.encryp.cssp.e215.format}")
	private String formatE215;

	/** 对接服务层--金信微金融对接服务层内部直连服务群模块配置--直连--云从生物识别平台--平台地址 */
	@Value("${dock.inside.directc.ibis.httpUrlPlatf}")
	private String httpUrlPlatfIbis;
	/** 对接服务层--金信微金融对接服务层内部直连服务群模块配置--直连--云从生物识别平台--身份证引擎地址 */
	@Value("${dock.inside.directc.ibis.httpUrlPidEngine}")
	private String httpUrlPidEngineIbis;
	/** 对接服务层--金信微金融对接服务层内部直连服务群模块配置--直连--云从生物识别平台--银行卡引擎地址 */
	@Value("${dock.inside.directc.ibis.httpUrlBankCardEngine}")
	private String httpUrlBankCardEngineIbis;
	/** 对接服务层--金信微金融对接服务层内部直连服务群模块配置--直连--云从生物识别平台--渠道类型 */
	@Value("${dock.inside.directc.ibis.channelType}")
	private String channelTypeIbis;
	/** 对接服务层--金信微金融对接服务层内部直连服务群模块配置--直连--云从生物识别平台--应用访问账号 */
	@Value("${dock.inside.directc.ibis.appId}")
	private String appIdIbis;
	/** 对接服务层--金信微金融对接服务层内部直连服务群模块配置--直连--云从生物识别平台--应用访问密码 */
	@Value("${dock.inside.directc.ibis.appSecret}")
	private String appSecretIbis;

	/** 对接服务层--金信微金融对接服务层内部直连服务群模块配置--直连--网格化接口-接口地址*/
	@Value("${dock.inside.directc.wgs.httpWgsUrl}")
	private String httpWgsUrl;
	/** 对接服务层--金信微金融对接服务层内部直连服务群模块配置--直连--网格化接口-任务列表接口*/
	@Value("${dock.inside.directc.wgs.httpWghSisPCustFrontlineServlet}")
	private String httpWghSisPCustFrontlineServlet;
	/** 对接服务层--金信微金融对接服务层内部直连服务群模块配置--直连--网格化接口-超时时间*/
	@Value("${dock.inside.directc.wgs.httpWgsTimeOut}")
	private int httpWgsTimeOut;

	/** 对接服务层--金信微金融对接服务层内部直连服务群模块配置--直连--银联数据接口-socket IP地址*/
	@Value("${dock.inside.directc.ylsj.ip}")
	private String ylsjIp;
	/** 对接服务层--金信微金融对接服务层内部直连服务群模块配置--直连--银联数据接口-socket 端口号*/
	@Value("${dock.inside.directc.ylsj.port}")
	private Integer ylsjPort;
	/** 对接服务层--金信微金融对接服务层内部直连服务群模块配置--直连--银联数据接口-socket请求编码格式*/
	@Value("${dock.inside.directc.ylsj.encode}")
	private String ylsjEncode;
	/** 对接服务层--金信微金融对接服务层内部直连服务群模块配置--直连--银联数据接口-socket请求头位数*/
	@Value("${dock.inside.directc.ylsj.headLength}")
	private Integer ylsjHeadLength;
	/** 对接服务层--金信微金融对接服务层内部直连服务群模块配置--直连--银联数据接口-socket请求超时时间*/
	@Value("${dock.inside.directc.ylsj.timeout}")
	private Integer ylsjTimeout;
	/** 对接服务层--金信微金融对接服务层内部直连服务群模块配置--直连--银联数据接口-socket请求--渠道编码*/
	@Value("${dock.inside.directc.ylsj.channelId}")
	private String ylsjChannelId;
	/** 对接服务层--金信微金融对接服务层内部直连服务群模块配置--直连--银联数据接口-socket请求--银行代号*/
	@Value("${dock.inside.directc.ylsj.bnknbr}")
	private String ylsjBnknbr;
	/** 对接服务层--金信微金融对接服务层内部直连服务群模块配置--直连--银联数据接口-socket请求--来源*/
	@Value("${dock.inside.directc.ylsj.source}")
	private String ylsjSource;
	/** 对接服务层--金信微金融对接服务层内部直连服务群模块配置--直连--银联数据接口-socket请求--网点代号*/
	@Value("${dock.inside.directc.ylsj.brnNo}")
	private String ylsjBrnNo;
	/** 对接服务层--金信微金融对接服务层内部直连服务群模块配置--直连--银联数据接口-socket请求--操作员号*/
	@Value("${dock.inside.directc.ylsj.opeNo}")
	private String ylsjOpeNo;
	/** 对接服务层--金信微金融对接服务层内部直连服务群模块配置--直连--银联数据接口-socket请求--服务类别*/
	@Value("${dock.inside.directc.ylsj.serverType}")
	private String ylsjServerType;
	/** 对接服务层--金信微金融对接服务层内部直连服务群模块配置--直连--infs普惠金融-推送企微消息--服务类别*/
	@Value("${dock.inside.directc.infs.httpInfsUrl}")
	private String httpInfsUrl;
	/** 对接服务层--金信微金融对接服务层内部直连服务群模块配置--直连--infs普惠金融-推送企微消息--服务类别*/
	@Value("${dock.inside.directc.infs.httpInfsFormat}")
	private String httpInfsFormat;
	/**
	 * @return 样例
	 */
	public String getSample() {
		return this.sample;
	}

	/**
	 * @param 样例
	 */
	public void setSample(String sample) {
		this.sample = sample;
	}

	/**
	 * @return 直连--编码格式
	 */
	public String getHttpEncode() {
		return this.httpEncode;
	}

	/**
	 * @param 直连--编码格式
	 */
	public void setHttpEncode(String httpEncode) {
		this.httpEncode = httpEncode;
	}

	/**
	 * @return 直连--超时时间
	 */
	public int getHttpTimeOut() {
		return this.httpTimeOut;
	}

	/**
	 * @param 直连--超时时间
	 */
	public void setHttpTimeOut(int httpTimeOut) {
		this.httpTimeOut = httpTimeOut;
	}

	/**
	 * @return 直连--报文格式
	 */
	public String getHttpMessageFormat() {
		return this.httpMessageFormat;
	}

	/**
	 * @param 直连--报文格式
	 */
	public void setHttpMessageFormat(String httpMessageFormat) {
		this.httpMessageFormat = httpMessageFormat;
	}

	/**
	 * @return 排队叫号系统--请求ip地址
	 */
	public String getHttpQuecUrl() {
		return this.httpQuecUrl;
	}

	/**
	 * @param 排队叫号系统--请求ip地址
	 */
	public void setHttpQuecUrl(String httpQuecUrl) {
		this.httpQuecUrl = httpQuecUrl;
	}

	/**
	 * @return 排队叫号系统--请求接口--推送叫号
	 */
	public String getHttpQuecCallNoService() {
		return this.httpQuecCallNoService;
	}

	/**
	 * @param 排队叫号系统--请求接口--推送叫号
	 */
	public void setHttpQuecCallNoService(String httpQuecCallNoService) {
		this.httpQuecCallNoService = httpQuecCallNoService;
	}

	/**
	 * @return 开放平台--请求ip地址
	 */
	public String getHttpOpenUrl() {
		return this.httpOpenUrl;
	}

	/**
	 * @param 开放平台--请求ip地址
	 */
	public void setHttpOpenUrl(String httpQuecUrl) {
		this.httpQuecUrl = httpQuecUrl;
	}

	/**
	 * @return 开放平台--请求接口--客户签约查询
	 */
	public String getHttpOpenCustomerSignQuery() {
		return this.httpOpenCustomerSignQuery;
	}

	/**
	 * @param 开放平台--请求接口--客户签约查询
	 */
	public void setHttpOpenCustomerSignQuery(String httpOpenCustomerSignQuery) {
		this.httpOpenCustomerSignQuery = httpOpenCustomerSignQuery;
	}

	/**
	 * @return 开放平台-版本
	 */
	public String getHttpOpenVersionName() {
		return this.httpOpenVersionName;
	}

	/**
	 * @param 开放平台-版本
	 */
	public void setHttpOpenVersionName(String httpOpenVersionName) {
		this.httpOpenVersionName = httpOpenVersionName;
	}

	/**
	 * @return 开放平台-渠道类型
	 */
	public String getHttpOpenTxnChannel() {
		return this.httpOpenTxnChannel;
	}

	/**
	 * @param 开放平台-渠道类型
	 */
	public void setHttpOpenTxnChannel(String httpOpenTxnChannel) {
		this.httpOpenTxnChannel = httpOpenTxnChannel;
	}

	/**
	 * @return 开放平台--请求接口--获取行政区机构信息
	 */
	public String getHttpOpenAdministOrgInfoQuery() {
		return this.httpOpenAdministOrgInfoQuery;
	}

	/**
	 * @param 开放平台--请求接口--获取行政区机构信息
	 */
	public void setHttpOpenAdministOrgInfoQuery(String httpOpenAdministOrgInfoQuery) {
		this.httpOpenAdministOrgInfoQuery = httpOpenAdministOrgInfoQuery;
	}

	/**
	 * @return 开放平台--请求接口--设定行政区机构信息
	 */
	public String getHttpOpenAdministOrgInfoSet() {
		return this.httpOpenAdministOrgInfoSet;
	}

	/**
	 * @param 开放平台--请求接口--设定行政区机构信息
	 */
	public void setHttpOpenAdministOrgInfoSet(String httpOpenAdministOrgInfoSet) {
		this.httpOpenAdministOrgInfoSet = httpOpenAdministOrgInfoSet;
	}

	/**
	 * @return 开放平台--配置文件
	 */
	public String getHttpOpenConf() {
		return this.httpOpenConf;
	}

	/**
	 * @param 开放平台--配置文件
	 */
	public void setHttpOpenConf(String httpOpenConf) {
		this.httpOpenConf = httpOpenConf;
	}

	/**
	 * @return 开放平台--私钥
	 */
	public String getHttpOpenPriKey() {
		return this.httpOpenPriKey;
	}

	/**
	 * @param 开放平台--私钥
	 */
	public void setHttpOpenPriKey(String httpOpenPriKey) {
		this.httpOpenPriKey = httpOpenPriKey;
	}

	/**
	 * @return 开放平台--操作类型
	 */
	public String getHttpOpenMnpltTp() {
		return this.httpOpenMnpltTp;
	}

	/**
	 * @param 开放平台--操作类型
	 */
	public void setHttpOpenMnpltTp(String httpOpenMnpltTp) {
		this.httpOpenMnpltTp = httpOpenMnpltTp;
	}

	public int getSettleDateDiffDiffCount() {
		return settleDateDiffDiffCount;
	}

	public void setSettleDateDiffDiffCount(int settleDateDiffDiffCount) {
		this.settleDateDiffDiffCount = settleDateDiffDiffCount;
	}

	/**
	 * @return crm系统--请求ip地址
	 */
	public String getHttpCrmUrl() {
		return this.httpCrmUrl;
	}

	/**
	 * @param crm系统--请求ip地址
	 */
	public void setHttpCrmUrl(String httpCrmUrl) {
		this.httpCrmUrl = httpCrmUrl;
	}

	/**
	 * @return crm系统--请求接口--根据客户手机号或者证件号查询客户标签接口
	 */
	public String getHttpCrmQueryCustLabel() {
		return this.httpCrmQueryCustLabel;
	}

	/**
	 * @param crm系统--请求接口--根据客户手机号或者证件号查询客户标签接口
	 */
	public void setHttpCrmQueryCustLabel(String httpCrmQueryCustLabel) {
		this.httpCrmQueryCustLabel = httpCrmQueryCustLabel;
	}

	public String getHttpQwsUrl() {
		return httpQwsUrl;
	}

	public void setHttpQwsUrl(String httpQwsUrl) {
		this.httpQwsUrl = httpQwsUrl;
	}

	public String getHttpQwsPushCustMarketClueInfo() {
		return httpQwsPushCustMarketClueInfo;
	}

	public void setHttpQwsPushCustMarketClueInfo(String httpQwsPushCustMarketClueInfo) {
		this.httpQwsPushCustMarketClueInfo = httpQwsPushCustMarketClueInfo;
	}

	public int getHttpQwsTimeOut() {
		return httpQwsTimeOut;
	}

	public void setHttpQwsTimeOut(int httpQwsTimeOut) {
		this.httpQwsTimeOut = httpQwsTimeOut;
	}

	public String getHttpCrmListQuery() {
		return httpCrmListQuery;
	}

	public void setHttpCrmListQuery(String httpCrmListQuery) {
		this.httpCrmListQuery = httpCrmListQuery;
	}

	public String getHttpCrmModify() {
		return httpCrmModify;
	}

	public void setHttpCrmModify(String httpCrmModify) {
		this.httpCrmModify = httpCrmModify;
	}

	public String getHttpCrmNewadd() {
		return httpCrmNewadd;
	}

	public void setHttpCrmNewadd(String httpCrmNewadd) {
		this.httpCrmNewadd = httpCrmNewadd;
	}

	public String getHttpCrmDel() {
		return httpCrmDel;
	}

	public void setHttpCrmDel(String httpCrmDel) {
		this.httpCrmDel = httpCrmDel;
	}

	public String getHttpCrmCustomTagListQuery() {
		return httpCrmCustomTagListQuery;
	}

	public void setHttpCrmCustomTagListQuery(String httpCrmCustomTagListQuery) {
		this.httpCrmCustomTagListQuery = httpCrmCustomTagListQuery;
	}

	public String getHttpCrmCustBindFixTag() {
		return httpCrmCustBindFixTag;
	}

	public void setHttpCrmCustBindFixTag(String httpCrmCustBindFixTag) {
		this.httpCrmCustBindFixTag = httpCrmCustBindFixTag;
	}

	public String getHttpCrmDelCustTag() {
		return httpCrmDelCustTag;
	}

	public void setHttpCrmDelCustTag(String httpCrmDelCustTag) {
		this.httpCrmDelCustTag = httpCrmDelCustTag;
	}

	public String getEncrypConfigFile() {
		return encrypConfigFile;
	}

	public void setEncrypConfigFile(String encrypConfigFile) {
		this.encrypConfigFile = encrypConfigFile;
	}

	public String getEncrypHost() {
		return encrypHost;
	}

	public void setEncrypHost(String encrypHost) {
		this.encrypHost = encrypHost;
	}

	public String getEncrypPort() {
		return encrypPort;
	}

	public void setEncrypPort(String encrypPort) {
		this.encrypPort = encrypPort;
	}

	public String getEncrypSecretKey() {
		return encrypSecretKey;
	}

	public void setEncrypSecretKey(String encrypSecretKey) {
		this.encrypSecretKey = encrypSecretKey;
	}

	public String getEncrypSysId() {
		return encrypSysId;
	}

	public void setEncrypSysId(String encrypSysId) {
		this.encrypSysId = encrypSysId;
	}

	public String getEncrypAppId() {
		return encrypAppId;
	}

	public void setEncrypAppId(String encrypAppId) {
		this.encrypAppId = encrypAppId;
	}

	public String getFormat1E142() {
		return format1E142;
	}

	public void setFormat1E142(String format1e142) {
		format1E142 = format1e142;
	}

	public String getFormat2E142() {
		return format2E142;
	}

	public void setFormat2E142(String format2e142) {
		format2E142 = format2e142;
	}

	public String getCheckFlagE142() {
		return checkFlagE142;
	}

	public void setCheckFlagE142(String checkFlagE142) {
		this.checkFlagE142 = checkFlagE142;
	}

	public String getFormatE149() {
		return formatE149;
	}

	public void setFormatE149(String formatE149) {
		this.formatE149 = formatE149;
	}

	public int getModeE215() {
		return modeE215;
	}

	public void setModeE215(int modeE215) {
		this.modeE215 = modeE215;
	}

	public String getFormatE215() {
		return formatE215;
	}

	public void setFormatE215(String formatE215) {
		this.formatE215 = formatE215;
	}

	public String getPinModeE214() {
		return pinModeE214;
	}

	public void setPinModeE214(String pinModeE214) {
		this.pinModeE214 = pinModeE214;
	}

	public String getFormatE214() {
		return formatE214;
	}

	public void setFormatE214(String formatE214) {
		this.formatE214 = formatE214;
	}

	public String getChannelTypeIbis() {
		return channelTypeIbis;
	}

	public void setChannelTypeIbis(String channelTypeIbis) {
		this.channelTypeIbis = channelTypeIbis;
	}

	public String getHttpUrlPlatfIbis() {
		return httpUrlPlatfIbis;
	}

	public void setHttpUrlPlatfIbis(String httpUrlPlatfIbis) {
		this.httpUrlPlatfIbis = httpUrlPlatfIbis;
	}

	public String getHttpUrlPidEngineIbis() {
		return httpUrlPidEngineIbis;
	}

	public void setHttpUrlPidEngineIbis(String httpUrlPidEngineIbis) {
		this.httpUrlPidEngineIbis = httpUrlPidEngineIbis;
	}

	public String getHttpUrlBankCardEngineIbis() {
		return httpUrlBankCardEngineIbis;
	}

	public void setHttpUrlBankCardEngineIbis(String httpUrlBankCardEngineIbis) {
		this.httpUrlBankCardEngineIbis = httpUrlBankCardEngineIbis;
	}

	public String getAppIdIbis() {
		return appIdIbis;
	}

	public void setAppIdIbis(String appIdIbis) {
		this.appIdIbis = appIdIbis;
	}

	public String getAppSecretIbis() {
		return appSecretIbis;
	}

	public void setAppSecretIbis(String appSecretIbis) {
		this.appSecretIbis = appSecretIbis;
	}

	public String getHttpWgsUrl() {
		return httpWgsUrl;
	}

	public void setHttpWgsUrl(String httpWgsUrl) {
		this.httpWgsUrl = httpWgsUrl;
	}

	public String getHttpWghSisPCustFrontlineServlet() {
		return httpWghSisPCustFrontlineServlet;
	}

	public void setHttpWghSisPCustFrontlineServlet(String httpWghSisPCustFrontlineServlet) {
		this.httpWghSisPCustFrontlineServlet = httpWghSisPCustFrontlineServlet;
	}

	public int getHttpWgsTimeOut() {
		return httpWgsTimeOut;
	}

	public void setHttpWgsTimeOut(int httpWgsTimeOut) {
		this.httpWgsTimeOut = httpWgsTimeOut;
	}

	public String getYlsjIp() {
		return ylsjIp;
	}

	public void setYlsjIp(String ylsjIp) {
		this.ylsjIp = ylsjIp;
	}

	public Integer getYlsjPort() {
		return ylsjPort;
	}

	public void setYlsjPort(Integer ylsjPort) {
		this.ylsjPort = ylsjPort;
	}

	public Integer getYlsjTimeout() {
		return ylsjTimeout;
	}

	public void setYlsjTimeout(Integer ylsjTimeout) {
		this.ylsjTimeout = ylsjTimeout;
	}

	public String getYlsjEncode() {
		return ylsjEncode;
	}

	public void setYlsjEncode(String ylsjEncode) {
		this.ylsjEncode = ylsjEncode;
	}

	public Integer getYlsjHeadLength() {
		return ylsjHeadLength;
	}

	public void setYlsjHeadLength(Integer ylsjHeadLength) {
		this.ylsjHeadLength = ylsjHeadLength;
	}

	public String getYlsjChannelId() {
		return ylsjChannelId;
	}

	public void setYlsjChannelId(String ylsjChannelId) {
		this.ylsjChannelId = ylsjChannelId;
	}

	public String getYlsjBnknbr() {
		return ylsjBnknbr;
	}

	public void setYlsjBnknbr(String ylsjBnknbr) {
		this.ylsjBnknbr = ylsjBnknbr;
	}

	public String getYlsjSource() {
		return ylsjSource;
	}

	public void setYlsjSource(String ylsjSource) {
		this.ylsjSource = ylsjSource;
	}

	public String getYlsjBrnNo() {
		return ylsjBrnNo;
	}

	public void setYlsjBrnNo(String ylsjBrnNo) {
		this.ylsjBrnNo = ylsjBrnNo;
	}

	public String getYlsjOpeNo() {
		return ylsjOpeNo;
	}

	public void setYlsjOpeNo(String ylsjOpeNo) {
		this.ylsjOpeNo = ylsjOpeNo;
	}

	public String getYlsjServerType() {
		return ylsjServerType;
	}

	public void setYlsjServerType(String ylsjServerType) {
		this.ylsjServerType = ylsjServerType;
	}

	public String getHttpOpenSndMsgVerfNo() {
		return httpOpenSndMsgVerfNo;
	}

	public void setHttpOpenSndMsgVerfNo(String httpOpenSndMsgVerfNo) {
		this.httpOpenSndMsgVerfNo = httpOpenSndMsgVerfNo;
	}

	public String getHttpOpenVerfMsgVerfNo() {
		return httpOpenVerfMsgVerfNo;
	}

	public void setHttpOpenVerfMsgVerfNo(String httpOpenVerfMsgVerfNo) {
		this.httpOpenVerfMsgVerfNo = httpOpenVerfMsgVerfNo;
	}

	public String getHttpQwsGetQwsCustMngInfo() {
		return httpQwsGetQwsCustMngInfo;
	}

	public void setHttpQwsGetQwsCustMngInfo(String httpQwsGetQwsCustMngInfo) {
		this.httpQwsGetQwsCustMngInfo = httpQwsGetQwsCustMngInfo;
	}

	public String getHttpInfsUrl() {
		return httpInfsUrl;
	}

	public void setHttpInfsUrl(String httpInfsUrl) {
		this.httpInfsUrl = httpInfsUrl;
	}

	public String getHttpInfsFormat() {
		return httpInfsFormat;
	}

	public void setHttpInfsFormat(String httpInfsFormat) {
		this.httpInfsFormat = httpInfsFormat;
	}
}
