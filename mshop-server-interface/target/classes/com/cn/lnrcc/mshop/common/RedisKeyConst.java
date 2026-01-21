package com.cn.lnrcc.mshop.common;

/**
 * @Redis参数信息
 * @author 包洪利
 */
public class RedisKeyConst {

//	/** [Dba-数据层]--[Large-高频调用服务群]--客户端证书--Key=dba:large:client:cert */
//	public static String DBA_LARGE_CLIENT_CERT_KEY = "dba:large:client:cert";
//	/** [Dba-数据层]--[Large-高频调用服务群]--客户端证书--Field=cert */
//	public static String DBA_LARGE_CLIENT_CERT_FIELD = "cert";
//	/** [Dba-数据层]--[Large-高频调用服务群]--客户端证书--过期时间（单位：秒）-7天 */
//	public static int DBA_LARGE_CLIENT_CERT_TIME_OUT = 604800;

	/** [Dba-数据层]--[Mobile-手机端服务群]--网点信息--Key=dba:mobile:outlets:info: */
	public static String DBA_MOBILE_OUTLETS_INFO_KEY = "dba:mobile:outlets:info:";
	/** [Dba-数据层]--[Mobile-手机端服务群]--网点信息--过期时间（单位：秒）-1小时 */
	public static int DBA_MOBILE_OUTLETS_INFO_TIME_OUT = 3600;

	/** [Dba-数据层]--[Mobile-手机端服务群]--网点机构号--Key=dba:mobile:outlets:org:no: */
	public static String DBA_MOBILE_OUTLETS_ORG_NO_KEY = "dba:mobile:outlets:org:no:";
	/** [Dba-数据层]--[Mobile-手机端服务群]--网点机构号--过期时间（单位：秒）-1小时 */
	public static int DBA_MOBILE_OUTLETS_ORG_NO_TIME_OUT = 3600;

	/** [Dba-数据层]--[Mobile-手机端服务群]--机构信息--Key=dba:mobile:org:info: */
	public static String DBA_MOBILE_ORG_INFO_KEY = "dba:mobile:org:info:";
	/** [Dba-数据层]--[Mobile-手机端服务群]--机构信息--过期时间（单位：秒）-1小时 */
	public static int DBA_MOBILE_ORG_INFO_TIME_OUT = 3600;

	/** [Dba-数据层]--[Mobile-手机端服务群]--消息模板--Key=dba:mobile:news:mould: */
	public static String DBA_MOBILE_NEWS_MOULD_KEY = "dba:mobile:org:news:mould:";
	/** [Dba-数据层]--[Mobile-手机端服务群]--消息模板--过期时间（单位：秒）-2小时 */
	public static int DBA_MOBILE_NEWS_MOULD_TIME_OUT = 7200;

	/** [Dba-数据层]--[Mobile-手机端服务群]--客户经理--签到--Key=dba:mobile:cust:mng:signin: */
	public static String DBA_MOBILE_CUST_MNG_SIGNIN_KEY = "dba:mobile:cust:mng:signin:";
	/** [Dba-数据层]--[Mobile-手机端服务群]--客户经理--签到--过期时间（单位：秒）-5小时 */
	public static int DBA_MOBILE_CUST_MNG_SIGNIN_TIME_OUT = 18000;
	
	/** [Dba-数据层]--[Mobile-手机端服务群]--客户经理信息--Key=dba:mobile:cust:mng:info: */
	public static String DBA_MOBILE_CUST_MNG_INFO_KEY = "dba:mobile:cust:mng:info:";
	/** [Dba-数据层]--[Mobile-手机端服务群]--客户经理信息--过期时间（单位：秒）-1小时 */
	public static int DBA_MOBILE_CUST_MNG_INFO_TIME_OUT = 3600;

	/** [Dba-数据层]--[Mobile-手机端服务群]--码值--Key=dba:mobile:code:value: */
	public static String DBA_MOBILE_CODE_VALUE_KEY = "dba:mobile:code:value:";
	/** [Dba-数据层]--[Mobile-手机端服务群]--码值--Field=feild */
	public static String DBA_MOBILE_CODE_VALUE_FEILD = "feild";
	/** [Dba-数据层]--[Mobile-手机端服务群]--码值--过期时间（单位：秒）-4小时 */
	public static int DBA_MOBILE_CODE_VALUE_TIME_OUT = 14400;

	/** [Dba-数据层]--[Mobile-手机端服务群]--跳转二维码--Key=dba:mobile:jump:qrcode: */
	public static String DBA_MOBILE_JUMP_QRCODE_KEY = "dba:mobile:jump:qrcode:";
	/** [Dba-数据层]--[Mobile-手机端服务群]--跳转二维码--过期时间（单位：秒）-5小时 */
	public static int DBA_MOBILE_JUMP_QRCODE_TIME_OUT = 18000;

	/** [Dba-数据层]--[Mobile-手机端服务群]--营销二维码类别--Key=dba:mobile:market:qrcode:type: */
	public static String DBA_MOBILE_MARKET_QRCODE_TYPE_KEY = "dba:mobile:market:qrcode:type:";
	/** [Dba-数据层]--[Mobile-手机端服务群]--营销二维码类别--过期时间（单位：秒）-5小时 */
	public static int DBA_MOBILE_MARKET_QRCODE_TYPE_TIME_OUT = 18000;

	/** [Dba-数据层]--[Mobile-手机端服务群]--客户经理扩展功能--Key=dba:mobile:cust:mng:extend:func: */
	public static String DBA_MOBILE_CUST_MNG_EXTEND_FUNC_KEY = "dba:mobile:cust:mng:extend:func:";
	/** [Dba-数据层]--[Mobile-手机端服务群]--客户经理扩展功能--过期时间（单位：秒）-2小时 */
	public static int DBA_MOBILE_CUST_MNG_EXTEND_FUNC_TIME_OUT = 7200;

	/** [Service-业务层]--[ComprsMng-综合管理服务群]--排队取号--Key=service:comprs:mng:liveup:takenm: */
	public static String SERVICE_COMPRS_MGN_LIVEUP_TAKENM_KEY = "service:comprs:mng:liveup:takenm:";
	/** [Service-业务层]--[ComprsMng-综合管理服务群]--排队取号--过期时间（单位：秒）-5小时 */
	public static int SERVICE_COMPRS_MGN_LIVEUP_TAKENM_TIME_OUT = 28800;

	/** [Service-业务层]--[ComprsMng-综合管理服务群]--排队取号--重呼--Key=service:comprs:mng:liveup:takenm: */
	public static String SERVICE_COMPRS_MGN_LIVEUP_TAKENM_RECALL_KEY = "service:comprs:mng:liveup:takenm:recall:";
	/** [Service-业务层]--[ComprsMng-综合管理服务群]--排队取号--重呼--过期时间（单位：秒）-120秒 */
	public static int SERVICE_COMPRS_MGN_LIVEUP_TAKENM_RECALL_TIME_OUT = 120;

	/** [Dock-转接层]--[OutsideDirectc-外部直连服务群]--微信--AccessToken--Key=dock:outside:directc:wechat:access:token */
	public static String DOCK_OUTSIDE_DIRECTC_WECHAT_ACCESS_TOKEN_KEY = "dock:outside:directc:wechat:access:token";
//	public static String DOCK_OUTSIDE_DIRECTC_WECHAT_ACCESS_TOKEN_KEY = "maConfig:accessToken";
	/** [Dock-转接层]--[OutsideDirectc-外部直连服务群]--微信--AccessToken--授权参数--Field=feild1 */
	public static String DOCK_OUTSIDE_DIRECTC_WECHAT_ACCESS_TOKEN_FIELD1 = "value";
	/** [Dock-转接层]--[OutsideDirectc-外部直连服务群]--微信--AccessToken--授权参数时效--Field=feild2 */
	public static String DOCK_OUTSIDE_DIRECTC_WECHAT_ACCESS_TOKEN_FIELD2 = "expire";
	/** [Dock-转接层]--[OutsideDirectc-外部直连服务群]--微信--AccessToken--过期时间（单位：秒）-5小时 */
	public static int DOCK_OUTSIDE_DIRECTC_WECHAT_ACCESS_TOKEN_TIME_OUT = 28800;
	/** [Dock-转接层]--[OutsideDirectc-外部直连服务群]--微信--AccessTokenLock--Key=dock:outside:directc:wechat:access:token:lock */
	public static String DOCK_OUTSIDE_DIRECTC_WECHAT_ACCESS_TOKEN_KEY_LOCK = "maConfig:accessTokenLock";
	
	/** [Dock-转接层]--[OutsideDirectc-外部直连服务群]--微信--OPENID--Key=dock:outside:directc:wechat:open:id: */
	public static String DOCK_OUTSIDE_DIRECTC_WECHAT_OPEN_ID_KEY = "dock:outside:directc:wechat:open:id:";
	/** [Dock-转接层]--[OutsideDirectc-外部直连服务群]--微信--OPENID--过期时间（单位：秒）-2小时 */
	public static int DOCK_OUTSIDE_DIRECTC_WECHAT_OPEN_ID_TIME_OUT = 7200;

	/** [Dock-转接层]--[InsideDirectc-内部直连服务群]--开放平台--客户签约信息--Key=dock:inside:directc:open:cust:sign:info: */
	public static String DOCK_INSIDE_DIRECTC_OPEN_CUST_SIGN_INFO_KEY = "dock:inside:directc:open:cust:sign:info:";
	/** [Dock-转接层]--[InsideDirectc-内部直连服务群]--开放平台--客户签约卡--Field=card */
	public static String DOCK_INSIDE_DIRECTC_OPEN_CUST_SIGN_INFO_CARD_FIELD = "card";
	/** [Dock-转接层]--[InsideDirectc-内部直连服务群]--开放平台--客户签约卡--过期时间（单位：秒）- 2小时*/
	public static int DOCK_INSIDE_DIRECTC_OPEN_CUST_SIGN_INFO_TIME_OUT = 7200;

	/** [Dock-转接层]--[InsideDirectc-内部直连服务群]--银联信用卡--流水号--Key=dock:inside:directc:open:cust:sign:info: */
	public static String DOCK_INSIDE_DIRECTC_UNION_CREDIT_CARD_SEQ_NO_KEY = "dock:inside:directc:union:credit:card:seq:no:";

	/** [Dock-转接层]--[InsideDirectc-内部直连服务群]--企业微信--客户经理信息--Key=dock:inside:directc:qws:cust:mng:info: */
	public static String DOCK_INSIDE_DIRECTC_QWS_CUST_MNG_INFO_KEY = "dock:inside:directc:qws:cust:mng:info:";
	/** [Dock-转接层]--[InsideDirectc-内部直连服务群]--企业微信--客户经理信息--过期时间（单位：秒）- 2小时*/
	public static int DOCK_INSIDE_DIRECTC_QWS_CUST_MNG_INFO_TIME_OUT = 7200;

	/** [Task-任务层]--[Kafka-队列服务群]--消息模板--微信APPID--Key=task:asyn:kafka:news:mould:appid: */
	public static String TASK_ASYN_KAFKA_NEWS_MOULD_APPID_KEY = "task:asyn:kafka:news:mould:appid:";
	/** [Task-任务层]--[Kafka-队列服务群]--消息模板--微信APPID--过期时间（单位：秒）-5小时 */
	public static int TASK_ASYN_KAFKA_NEWS_MOULD_APPID_TIME_OUT = 18000;

	/** [app-应用接口层]--[CustApplet-小程序服务群]--卡列表--Key=con:app:cust:applet:card:list: */
	public static String CON_APP_CUST_APPLET_CARD_LIST_KEY = "con:app:cust:applet:card:list:";
	/** [app-应用接口层]--[CustApplet-小程序服务群]--卡列表--Field=card */
	public static String CON_APP_CUST_APPLET_CARD_LIST_FIELD = "card";
	/** [app-应用接口层]--[CustApplet-小程序服务群]--卡列表--过期时间（单位：秒）- 半小时*/
	public static int CON_APP_CUST_APPLET_CARD_LIST_TIME_OUT = 1800;

	/**[app-应用接口层]--[CustApplet-小程序服务群]-服务端随机数--key=con:app:cust:applet:base:fun:server:token:*/
	public static String CON_APP_CUST_APPLET_BASE_FUN_SERVER_TOKEN_KEY = "con:app:cust:applet:base:fun:server:token:";
	/**[app-应用接口层]--[CustApplet-小程序服务群]-服务端随机数失效时间（单位：秒）-15分钟 */
	public static int CON_APP_CUST_APPLET_BASE_FUN_SERVER_TOKEN_TIME_OUT = 900;

	/** [app-应用接口层]--[CustMng-客户经理服务群]--会话信息--Key=con:app:cust:mng:session:info: */
	public static String CON_APP_CUST_MNG_SESSION_INFO_KEY = "con:app:cust:mng:session:info:";
	/** [app-应用接口层]--[CustMng-客户经理服务群]--会话信息--过期时间（单位：秒）- 一小时*/
	public static int CON_APP_CUST_MNG_SESSION_INFO_TIME_OUT = 3600;

	/** [app-应用接口层]--[CustApplet-小程序服务群]--远程银行会话信息--Key=con:app:cust:applet:remote:bank:session:info: */
	public static String CON_APP_CUST_APPLET_REMOTE_BANK_SESSION_INFO_KEY = "con:app:cust:applet:remote:bank:session:info:";
	/** [app-应用接口层]--[CustApplet-小程序服务群]--远程银行会话信息--过期时间（单位：秒）- 一小时*/
	public static int CON_APP_CUST_APPLET_REMOTE_BANK_SESSION_INFO_TIME_OUT = 3600;
	
	/** [Service-业务层]--[ComprsMng-综合管理服务群]--客户定期存款查询--Key=service:comprs:mng:cust:regular:deposit: */
	public static String SERVICE_COMPRS_MGN_CUST_REGULAR_DEPOSIT_KEY = "service:comprs:mng:cust:regular:deposit:";
	/** [Service-业务层]--[ComprsMng-综合管理服务群]--客户定期存款查询--过期时间（单位：秒）-2小时 */
	public static int SERVICE_COMPRS_MGN_CUST_REGULAR_DEPOSIT_TIME_OUT = 7200;

	/** [Service-业务层]--[CustApplet-小程序服务群]--信用卡身份证信息--Key=con:app:cust:applet:credit:card:pid:info: */
	public static String CON_APP_CUST_APPLET_CREDIT_CARD_PID_KEY = "con:app:cust:applet:credit:card:pid:info:";

	/** [Service-业务层]--[CustApplet-小程序服务群]--信用卡身份证信息--field=pidno*/
	public static String CON_APP_CUST_APPLET_CREDIT_CARD_PID_FIELD = "pidno";

	/** [Service-业务层]--[CustApplet-小程序服务群]--信用卡手机号信息--Key=con:app:cust:applet:credit:card:phone:info: */
	public static String CON_APP_CUST_APPLET_CREDIT_CARD_PHONE_KEY = "con:app:cust:applet:credit:card:phone:info:";

	/** [Service-业务层]--[CustApplet-小程序服务群]--信用卡手机号信息--field=phone*/
	public static String CON_APP_CUST_APPLET_CREDIT_CARD_PHONE_FIELD = "phone";
	public static Integer CON_APP_CUST_APPLET_CREDIT_CARD_PHONE_TIMEOUT = 120;

	/** [Service-业务层]--[CustApplet-小程序服务群]--客户身份信息--过期时间（单位：秒）-30分钟 */
	public static int CON_APP_CUST_APPLET_CREDIT_CARD_AUTHTOKENID_TIME_OUT = 1800;

	// ADD BY NYU
	/**[app-应用接口层]--[CustApplet-小程序服务群]-客户信息TOKEN--key=con:app:cust:applet:comprs:mng:custInfo:token:*/
	public static String CON_APP_CUST_APPLET_COMPRS_MNG_CUSTINFO_TOKEN_KEY = "con:app:cust:applet:comprs:mng:custInfo:token:";
	/**[app-应用接口层]--[CustApplet-小程序服务群]-客户信息TOKEN失效时间（单位：秒）-5分钟 */
	public static int CON_APP_CUST_APPLET_COMPRS_MNG_CUSTINFO_TOKEN_KEY_TIME_OUT = 3600;

	// ADD BY NYU
	/**[app-应用接口层]--[CustApplet-小程序服务群]-预约排队--key=con:app:cust:applet:subs:liveup:*/
	public static String CON_APP_CUST_APPLET_SUBS_LIVEUP_KEY = "con:app:cust:applet:subs:liveup:";
	/**[app-应用接口层]--[CustApplet-小程序服务群]-预约排队（单位：秒）-3600 */
	public static int CON_APP_CUST_APPLET_SUBS_LIVEUP_TIME_OUT = 3600;

}
