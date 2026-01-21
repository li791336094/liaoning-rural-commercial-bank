package com.cn.lnrcc.mshop.common;

import java.util.HashMap;
import java.util.Map;

import com.cn.lnrcc.framework.common.BaseConst;

public class CommonsConst extends BaseConst {

	/** 应用ID MSHOP-金信微金融 */
	public static String APP_ID_MSHOP = "MSHOP";

  	/** 加密机-KEY-名称  LNNX.001.zpk 辽宁农信密钥名称 */
  	public static String ENCRYP_KEY_NAME_LNNX = "LNNX.001.zpk";
  	/** 加密机-KEY-名称  IPS.001.zpk 聚合支付密钥名称 */
  	public static String ENCRYP_KEY_NAME_IPS = "IPS.001.zpk";
  	/** 加密机-KEY-名称  OPEN.001.zpk 开放平台密钥名称 */
  	public static String ENCRYP_KEY_NAME_OPEN = "OPEN.001.zpk";

	/** 加密机-KEY-名称  CFCA.001.sm2 开放平台密钥名称 */
	public static String ENCRYP_KEY_NAME_CFCA="CFCA.001.sm2";

	/** 类型区分 1016-客户经理职务 */
	public static String TYPE_DIFF_1016 = "1016";
	/** 类型区分 1012-业务标识 */
	public static String TYPE_DIFF_1012 = "1012";
	/** 类型区分 1006-线索类型 */
	public static String TYPE_DIFF_1006 = "1006";

	/** 操作方式 NEWADD-新增、DEL-删除、MODIFY-修改、SIGN-签约、DISS-解约、BIND-绑定、UNBIND-解绑、ENABLE-启用、DISABLE-停用 */
	public static String OPR_MODE_NEWADD = "新增";
	/** 操作方式 NEWADD-新增、DEL-删除、MODIFY-修改、SIGN-签约、DISS-解约、BIND-绑定、UNBIND-解绑、ENABLE-启用、DISABLE-停用 */
	public static String OPR_MODE_DEL = "删除";
	/** 操作方式 NEWADD-新增、DEL-删除、MODIFY-修改、SIGN-签约、DISS-解约、BIND-绑定、UNBIND-解绑、ENABLE-启用、DISABLE-停用 */
	public static String OPR_MODE_MODIFY = "修改";
	/** 操作方式 NEWADD-新增、DEL-删除、MODIFY-修改、SIGN-签约、DISS-解约、BIND-绑定、UNBIND-解绑、ENABLE-启用、DISABLE-停用 */
	public static String OPR_MODE_SIGN = "签约";
	/** 操作方式 NEWADD-新增、DEL-删除、MODIFY-修改、SIGN-签约、DISS-解约、BIND-绑定、UNBIND-解绑、ENABLE-启用、DISABLE-停用 */
	public static String OPR_MODE_DISS = "解约";
	/** 操作方式 NEWADD-新增、DEL-删除、MODIFY-修改、SIGN-签约、DISS-解约、BIND-绑定、UNBIND-解绑、ENABLE-启用、DISABLE-停用 */
	public static String OPR_MODE_BIND = "绑定";
	/** 操作方式 NEWADD-新增、DEL-删除、MODIFY-修改、SIGN-签约、DISS-解约、BIND-绑定、UNBIND-解绑、ENABLE-启用、DISABLE-停用 */
	public static String OPR_MODE_UNBIND = "解绑";
	/** 操作方式 NEWADD-新增、DEL-删除、MODIFY-修改、SIGN-签约、DISS-解约、BIND-绑定、UNBIND-解绑、ENABLE-启用、DISABLE-停用 */
	public static String OPR_MODE_ENABLE = "启用";
	/** 操作方式 NEWADD-新增、DEL-删除、MODIFY-修改、SIGN-签约、DISS-解约、BIND-绑定、UNBIND-解绑、ENABLE-启用、DISABLE-停用 */
	public static String OPR_MODE_DISABLE = "停用";
	
	/** 批量类型 0-备份 1-删除 2-统计 3-整理数据 */
	public static String BATCH_TYPE_0 = "0";
	/** 批量类型 0-备份 1-删除 2-统计 3-整理数据 */
	public static String BATCH_TYPE_1 = "1";
	/** 批量类型 0-备份 1-删除 2-统计 3-整理数据 */
	public static String BATCH_TYPE_2 = "2";
	/** 批量类型 0-备份 1-删除 2-统计 3-整理数据 */
	public static String BATCH_TYPE_3 = "3";
	
	/** 批量模式 0-自动（连续跑到正常日期） 1-手动（一天一天跑） */
	public static String BATCH_MODE_0 = "0";
	/** 批量模式 0-自动（连续跑到正常日期） 1-手动（一天一天跑） */
	public static String BATCH_MODE_1 = "1";
	
	/** 批量生效 0-生效、1-失效 */
	public static String BATCH_EFFECT_0 = "0";
	/** 批量生效 0-生效、1-失效 */
	public static String BATCH_EFFECT_1 = "1";
	
	/** 批量状态 0-等待中，1-开始，2-报错，3-成功 */
	public static String BATCH_STATUS_0 = "0";
	/** 批量状态 0-等待中，1-开始，2-报错，3-成功 */
	public static String BATCH_STATUS_1 = "1";
	/** 批量状态 0-等待中，1-开始，2-报错，3-成功 */
	public static String BATCH_STATUS_2 = "2";
	/** 批量状态 0-等待中，1-开始，2-报错，3-成功 */
	public static String BATCH_STATUS_3 = "3";
	
	/** 批量调度模式 0-定时任务（或空） 1-外部调用 2-轮询任务 */
	public static String BATCH_DISP_MODE_0 = "0";
	/** 批量调度模式 0-定时任务（或空） 1-外部调用 2-轮询任务 */
	public static String BATCH_DISP_MODE_1 = "1";
	/** 批量调度模式 0-定时任务（或空） 1-外部调用 2-轮询任务 */
	public static String BATCH_DISP_MODE_2 = "2";
	
	/** 线索状态 0-已办理 1-新线索 2-待领用 3-待办理  */
	public static String CLUE_STATUS_0 = "0";
	/** 线索状态 0-已办理 1-新线索 2-待领用 3-待办理  */
	public static String CLUE_STATUS_1 = "1";
	/** 线索状态 0-已办理 1-新线索 2-待领用 3-待办理  */
	public static String CLUE_STATUS_2 = "2";
	/** 线索状态 0-已办理 1-新线索 2-待领用 3-待办理  */
	public static String CLUE_STATUS_3 = "3";
	/** 线索状态名称集合 */
	public static Map<String, String> CLUE_STATUS_NAME = new HashMap<String, String>();
	
	/** 营销类型 1-普通二维码、2-小程序 */
	public static String MARKET_TYPE_1 = "1";
	/** 营销类型 1-普通二维码、2-小程序 */
	public static String MARKET_TYPE_2 = "2";
	
	/** 逻辑删除标识 1-是、2-否(或空) */
	public static String DEL_IDENT_1 = "1";
	/** 逻辑删除标识 1-是、2-否(或空) */
	public static String DEL_IDENT_2 = "2";

	/** 排队状态 0-取号中 1-等候中 2-正在办理业务 3-业务已办理 */
	public static String LIVEUP_STATUS_0 = "0";
	/** 排队状态 0-取号中 1-等候中 2-正在办理业务 3-业务已办理 */
	public static String LIVEUP_STATUS_1 = "1";
	/** 排队状态 0-取号中 1-等候中 2-正在办理业务 3-业务已办理 */
	public static String LIVEUP_STATUS_2 = "2";
	/** 排队状态 0-取号中 1-等候中 2-正在办理业务 3-业务已办理 */
	public static String LIVEUP_STATUS_3 = "3";
	public static Map<String, String> MP_LIVEUP_STATUS_NAME = new HashMap<String, String>();

	/** 业务ID BS7391-个人业务,BS7392-对公业务，BS7714-刷卡取号 */
	public static String SERVICE_ID_BS7391 = "BS7391";
	/** 业务ID BS7391-个人业务,BS7392-对公业务，BS7714-刷卡取号 */
	public static String SERVICE_ID_BS7392 = "BS7392";
	/** 业务ID BS7391-个人业务,BS7392-对公业务，BS7714-刷卡取号 */
	public static String SERVICE_ID_BS7714 = "BS7714";

	/** 预约换号标识 0或空-不是 1-是 */
	public static String SUBS_CHAGENO_IDENT_0 = "0";
	/** 预约换号标识 0或空-不是 1-是 */
	public static String SUBS_CHAGENO_IDENT_1 = "1";

	/** 客户经理类型 1-客户经理 2-直营经理 3-公众号（无客户经理和机构信息） */
	public static String CUST_MNG_TYPE_1 = "1";
	/** 客户经理类型 1-客户经理 2-直营经理 3-公众号（无客户经理和机构信息） */
	public static String CUST_MNG_TYPE_2 = "2";
	/** 客户经理类型 1-客户经理 2-直营经理 3-公众号（无客户经理和机构信息） */
	public static String CUST_MNG_TYPE_3 = "3";

	/** 定位标识 0-开启 1-未开启 */
	public static String FIX_BIT_IDENT_0 = "0";
	/** 定位标识 0-开启 1-未开启 */
	public static String FIX_BIT_IDENT_1 = "1";

	/** 消息模板类型 0-一次性订阅 1-长期订阅 */
	public static String NEWS_MOULD_TYPE_0 = "0";
	/** 消息模板类型 0-一次性订阅 1-长期订阅 */
	public static String NEWS_MOULD_TYPE_1 = "1";

	/** 订阅标识 0-未订阅 1-已订阅 */
	public static String SUBSCR_IDENT_0 = "0";
	/** 订阅标识 0-未订阅 1-已订阅 */
	public static String SUBSCR_IDENT_1 = "1";

	/** 标识 0-是 1-否 */
	public static String IDENT_0 = "0";
	/** 标识 0-是 1-否 */
	public static String IDENT_1 = "1";

	/** 签到标识 0-签到 1-签退 */
	public static String SIGNIN_IDENT_0 = "0";
	/** 签到标识 0-签到 1-签退 */
	public static String SIGNIN_IDENT_1 = "1";

	/** 取号渠道 0-客户取号 1-客户经理取号 2-客户预约转号 */
	public static String TAKENM_CHANNEL_0 = "0";
	/** 取号渠道 0-客户取号 1-客户经理取号 2-客户预约转号 */
	public static String TAKENM_CHANNEL_1 = "1";
	/** 取号渠道 0-客户取号 1-客户经理取号 2-客户预约转号 */
	public static String TAKENM_CHANNEL_2 = "2";

	/** 统计标识 0-机构 1-人员 2-产品 */
	public static String TOTAL_IDENT_0 = "0";
	/** 统计标识 0-机构 1-人员 2-产品 */
	public static String TOTAL_IDENT_1 = "1";
	/** 统计标识 0-机构 1-人员 2-产品 */
	public static String TOTAL_IDENT_2 = "2";

	/** 产品类型 直营经理、管户经理、公众号 */
	public static String PRODUCT_TYPE_DIRECTSA_MNG = "直营经理";
	/** 产品类型 直营经理、管户经理、公众号 */
	public static String PRODUCT_TYPE_PERSONE_MNG = "管户经理";
	/** 产品类型 直营经理、管户经理、公众号 */
	public static String PRODUCT_TYPE_OFFICL_NO = "公众号";

	/** 统计标识 0-机构 1-人员 2-产品 */
	public static String TOTAL_IDENT_NAME_0 = "全部机构";
	/** 统计标识 0-机构 1-人员 2-产品 */
	public static String TOTAL_IDENT_NAME_1 = "全部客户经理";
	/** 统计标识 0-机构 1-人员 2-产品 */
	public static String TOTAL_IDENT_NAME_2 = "全部产品";
	/** 统计标识 0-机构 1-人员 2-产品 3-未指定机构 4-未指定客户经理 */
	public static String TOTAL_IDENT_NAME_3 = "未指定机构";
	/** 统计标识 0-机构 1-人员 2-产品 3-未指定机构 4-未指定客户经理 */
	public static String TOTAL_IDENT_NAME_4 = "未指定客户经理";

	/** 统计分类 1001-营销任务线索 1002-存款产品 1003贷款产品 1004贵金属产品 1005保险产品 */
	public static String TOTAL_CLASSIFY_1001 = "1001";
	/** 统计分类 1001-营销任务线索 1002-存款产品 1003贷款产品 1004贵金属产品 1005保险产品*/
	public static String TOTAL_CLASSIFY_1002 = "1002";
	/** 统计分类 1001-营销任务线索 1002-存款产品 1003贷款产品 1004贵金属产品 1005保险产品*/
	public static String TOTAL_CLASSIFY_1003 = "1003";
	/** 统计分类 1001-营销任务线索 1002-存款产品 1003贷款产品 1004贵金属产品 1005保险产品*/
	public static String TOTAL_CLASSIFY_1004 = "1004";
	/** 统计分类 1001-营销任务线索 1002-存款产品 1003贷款产品 1004贵金属产品 1005保险产品*/
	public static String TOTAL_CLASSIFY_1005 = "1005";

	/** 用户类型 0-游客、1-用户、2-签约客户 */
	public static String USER_TYPE_0 = "0";
	/** 用户类型 0-游客、1-用户、2-签约客户 */
	public static String USER_TYPE_1 = "1";
	/** 用户类型 0-游客、1-用户、2-签约客户 */
	public static String USER_TYPE_2 = "2";
	/** 用户类型 0-游客、1-用户、2-签约客户 3-实名认证 */
	public static String USER_TYPE_3 = "3";
	public static Map<String, String> USER_TYPE_NAME = new HashMap<String, String>();

	/** 统计类型 A0-用户数、A1-访问量、A2-业务量、A3-分享量、A4-时效量、A5-关注客户经理客户量、A6-客户销推送量、A7-客户经理营销推送量、A8-商户推送量 */
	public static String TOTAL_TYPE_A0 = "A0";
	/** 统计类型 A0-用户数、A1-访问量、A2-业务量、A3-分享量、A4-时效量、A5-关注客户经理客户量、A6-客户销推送量、A7-客户经理营销推送量、A8-商户推送量 */
	public static String TOTAL_TYPE_A1 = "A1";
	/** 统计类型 A0-用户数、A1-访问量、A2-业务量、A3-分享量、A4-时效量、A5-关注客户经理客户量、A6-客户销推送量、A7-客户经理营销推送量、A8-商户推送量 */
	public static String TOTAL_TYPE_A2 = "A2";
	/** 统计类型 A0-用户数、A1-访问量、A2-业务量、A3-分享量、A4-时效量、A5-关注客户经理客户量、A6-客户销推送量、A7-客户经理营销推送量、A8-商户推送量 */
	public static String TOTAL_TYPE_A3 = "A3";
	/** 统计类型 A0-用户数、A1-访问量、A2-业务量、A3-分享量、A4-时效量、A5-关注客户经理客户量、A6-客户销推送量、A7-客户经理营销推送量、A8-商户推送量 */
	public static String TOTAL_TYPE_A4 = "A4";
	/** 统计类型 A0-用户数、A1-访问量、A2-业务量、A3-分享量、A4-时效量、A5-关注客户经理客户量、A6-客户销推送量、A7-客户经理营销推送量、A8-商户推送量 */
	public static String TOTAL_TYPE_A5 = "A5";
	/** 统计类型 A0-用户数、A1-访问量、A2-业务量、A3-分享量、A4-时效量、A5-关注客户经理客户量、A6-客户销推送量、A7-客户经理营销推送量、A8-商户推送量 */
	public static String TOTAL_TYPE_A6 = "A6";
	/** 统计类型 A0-用户数、A1-访问量、A2-业务量、A3-分享量、A4-时效量、A5-关注客户经理客户量、A6-客户销推送量、A7-客户经理营销推送量、A8-商户推送量 */
	public static String TOTAL_TYPE_A7 = "A7";
	/** 统计类型 A0-用户数、A1-访问量、A2-业务量、A3-分享量、A4-时效量、A5-关注客户经理客户量、A6-客户销推送量、A7-客户经理营销推送量、A8-商户推送量 */
	public static String TOTAL_TYPE_A8 = "A8";
	public static Map<String, String> TOTAL_TYPE_NAME = new HashMap<String, String>();

	/** 统计类型 F0-机构名称、F1-客户经理、F2-产品名称 */
	public static String TOTAL_TYPE_F0 = "机构名称";
	/** 统计类型 F0-机构名称、F1-客户经理、F2-产品名称 */
	public static String TOTAL_TYPE_F1 = "客户经理";
	/** 统计类型 F0-机构名称、F1-客户经理、F2-产品名称 */
	public static String TOTAL_TYPE_F2 = "产品名称";
	/** 统计类型 T1-线索总数 T2-处理总数 T3-累计总笔数 T4-累计总金额 */
	public static String TOTAL_TYPE_T1 = "线索总数";
	/** 统计类型 T1-线索总数 T2-处理总数 T3-累计总笔数 T4-累计总金额 */
	public static String TOTAL_TYPE_T2 = "处理总数";
	/** 统计类型 T1-线索总数 T2-处理总数 T3-累计总笔数 T4-累计总金额 */
	public static String TOTAL_TYPE_T3 = "累计总笔数";
	/** 统计类型 T1-线索总数 T2-处理总数 T3-累计总笔数 T4-累计总金额 */
	public static String TOTAL_TYPE_T4 = "累计总金额";
	/** 统计类型 D1-当日新增 D2-当日处理 D3-当日笔数 D4-当日金额 */
	public static String TOTAL_TYPE_D1 = "当日新增";
	/** 统计类型 D1-当日新增 D2-当日处理 D3-当日笔数 D4-当日金额 */
	public static String TOTAL_TYPE_D2 = "当日处理";
	/** 统计类型 D1-当日新增 D2-当日处理 D3-当日笔数 D4-当日金额 */
	public static String TOTAL_TYPE_D3 = "当日笔数";
	/** 统计类型 D1-当日新增 D2-当日处理 D3-当日笔数 D4-当日金额 */
	public static String TOTAL_TYPE_D4 = "当日金额";

	/** 统计类型 keyf-类别 keyt1-总数1 keyt2-总数2 keyd1-当日新增1 keyd2-当日新增2 subTotal-子项统计 */
	public static String TOTAL_TYPE_KEYF = "keyf";
	/** 统计类型 keyf-类别 keyt1-总数1 keyt2-总数2 keyd1-当日新增1 keyd2-当日新增2 subTotal-子项统计 */
	public static String TOTAL_TYPE_KEYT1 = "keyt1";
	/** 统计类型 keyf-类别 keyt1-总数1 keyt2-总数2 keyd1-当日新增1 keyd2-当日新增2 subTotal-子项统计 */
	public static String TOTAL_TYPE_KEYT2 = "keyt2";
	/** 统计类型 keyf-类别 keyt1-总数1 keyt2-总数2 keyd1-当日新增1 keyd2-当日新增2 subTotal-子项统计 */
	public static String TOTAL_TYPE_KEYD1 = "keyd1";
	/** 统计类型 keyf-类别 keyt1-总数1 keyt2-总数2 keyd1-当日新增1 keyd2-当日新增2 subTotal-子项统计 */
	public static String TOTAL_TYPE_KEYD2 = "keyd2";
	/** 统计类型 keyf-类别 keyt1-总数1 keyt2-总数2 keyd1-当日新增1 keyd2-当日新增2 subTotal-子项统计 */
	public static String TOTAL_TYPE_KEY_SUNTOTAL = "subTotal";

	/** 客户来源渠道-金信微金融 1001-获取OpenId 1002-客户取号 1003-客户经理取号 1004-预约转排队 */
	public static String CUST_ORIGIN_CHANNEL_1001 = "1001";
	/** 客户来源渠道-金信微金融 1001-获取OpenId 1002-客户取号 1003-客户经理取号 1004-预约转排队 */
	public static String CUST_ORIGIN_CHANNEL_1002 = "1002";
	/** 客户来源渠道-金信微金融 1001-获取OpenId 1002-客户取号 1003-客户经理取号 1004-预约转排队 */
	public static String CUST_ORIGIN_CHANNEL_1003 = "1003";
	/** 客户来源渠道-金信微金融 1001-获取OpenId 1002-客户取号 1003-客户经理取号 1004-预约转排队 */
	public static String CUST_ORIGIN_CHANNEL_1004 = "1004";
	/** 客户来源渠道-金信微金融 1001-获取OpenId 1002-客户取号 1003-客户经理取号 1004-预约转排队 1005-ES数据 1006-日志 */
	public static String CUST_ORIGIN_CHANNEL_1005 = "1005";
	/** 客户来源渠道-金信微金融 1001-获取OpenId 1002-客户取号 1003-客户经理取号 1004-预约转排队 1005-ES数据 1006-日志 */
	public static String CUST_ORIGIN_CHANNEL_1006 = "1006";
	/** 客户来源渠道-金信微金融 1001-获取OpenId 1002-客户取号 1003-客户经理取号 1004-预约转排队 1005-ES数据 1006-日志 1007-埋点访问量 */
	public static String CUST_ORIGIN_CHANNEL_1007 = "1007";
	/** 客户来源渠道-金信微金融 1001-获取OpenId 1002-客户取号 1003-客户经理取号 1004-预约转排队 1005-ES数据 1006-日志 1007-埋点访问量 1008-微信一键绑卡 */
	public static String CUST_ORIGIN_CHANNEL_1008 = "1008";
	/** 客户来源渠道-聚合支付 2001-客户签约表 */
	public static String CUST_ORIGIN_CHANNEL_2001 = "2001";

	/** 微信模板ID 1001-微信到号通知模板ID */
	public static String WECHAT_MOULD_ID_1001 = "1001";
	/** 微信模板ID 1002-叫号营销客户-用卡风险提醒 */
	public static String WECHAT_MOULD_ID_1002 = "1002";

	/** 跳转ID A007-生活缴费、A011-贵金属、A013-保险、B002-存款产品、B003-贵金属、B004-资讯 */
	public final static String JUMP_ID_A007 = "A007";
	/** 跳转ID A007-生活缴费、A011-贵金属、A013-保险、B002-存款产品、B003-贵金属、B004-资讯 */
	public final static String JUMP_ID_A011 = "A011";
	/** 跳转ID A007-生活缴费、A011-贵金属、A013-保险、B002-存款产品、B003-贵金属、B004-资讯 */
	public final static String JUMP_ID_A013 = "A013";
	/** 跳转ID A007-生活缴费、A011-贵金属、A013-保险、B002-存款产品、B003-贵金属、B004-资讯 */
	public final static String JUMP_ID_B002 = "B002";
	/** 跳转ID A007-生活缴费、A011-贵金属、A013-保险、B002-存款产品、B003-贵金属、B004-资讯 */
	public final static String JUMP_ID_B003 = "B003";
	/** 跳转ID A007-生活缴费、A011-贵金属、A013-保险、B002-存款产品、B003-贵金属、B004-资讯 */
	public final static String JUMP_ID_B004 = "B004";
	

	/** 营销状态 0-已发送 1-触达客户经理 2-客户经理已处理 */
	public static String MARKET_STATUS_0 = "0";
	/** 营销状态 0-已发送 1-触达客户经理 2-客户经理已处理 */
	public static String MARKET_STATUS_1 = "1";
	/** 营销状态 0-已发送 1-触达客户经理 2-客户经理已处理 */
	public static String MARKET_STATUS_2 = "2";

	/** 客户等级 0-未评级 1-普通客户 2-金卡客户 3-白金客户 4-钻石客户 */
	public static String CUST_GRADE_0 = "0";
	/** 客户等级 0-未评级 1-普通客户 2-金卡客户 3-白金客户 4-钻石客户 */
	public static String CUST_GRADE_1 = "1";
	/** 客户等级 0-未评级 1-普通客户 2-金卡客户 3-白金客户 4-钻石客户 */
	public static String CUST_GRADE_2 = "2";
	/** 客户等级 0-未评级 1-普通客户 2-金卡客户 3-白金客户 4-钻石客户 */
	public static String CUST_GRADE_3 = "3";
	/** 客户等级 0-未评级 1-普通客户 2-金卡客户 3-白金客户 4-钻石客户 */
	public static String CUST_GRADE_4 = "4";
	/** 客户等级名称 */
	public static Map<String, String> CUST_GRADE_NAME = new HashMap<String, String>();

	/** 营销业务类型 1001-1001-叫号营销 */
	public static String MARKET_SERVICE_TYPE_1001 = "1001";
	/** 营销业务类型名称 */
	public static Map<String, String> MARKET_SERVICE_TYPE_NAME = new HashMap<String, String>();
	/** 营销话术集合 */
	public static Map<String, String> MARKET_SCRIPT_AGGR = new HashMap<String, String>();

	public static Map<String, String> MP_WECHAT_MOULD_ID = new HashMap<String, String>();
	public static Map<String, String> MP_WECHAT_APP_ID = new HashMap<String, String>();

	/** 交易类型 0-借*/
	public static String TRAN_TYPE_0 = "0";
	/** 交易类型1-贷 */
	public static String TRAN_TYPE_1 = "1";
	/** 交易类型名称默认值*/
	public static String TRAN_TYPE_NAME_DEFAULT = "--";
	/** 交易类型名称集合 */
	public static Map<String, String> TRAN_TYPE_NAME = new HashMap<String, String>();
	
	static {
		/** 排队状态 0-取号中 1-等候中 2-正在办理业务 3-业务已办理 */
	    MP_LIVEUP_STATUS_NAME.put("0", "取号中");
	    MP_LIVEUP_STATUS_NAME.put("1", "等候中");
	    MP_LIVEUP_STATUS_NAME.put("2", "正在办理业务");
	    MP_LIVEUP_STATUS_NAME.put("3", "业务已办理");

    	MP_WECHAT_MOULD_ID.put("wx33a657af85f9784a" + WECHAT_MOULD_ID_1001, "GMs1dWGEKzp-IwB1pQc1mKaJ1N0u_r_EP2dPwGNj98s");
    	MP_WECHAT_MOULD_ID.put("wxe60ac8d0cb3293c0" + WECHAT_MOULD_ID_1001, "9Nac6zu_H1hQt8Uy4LGVNPc90BrNPMWnSmCKCP7prk4");

    	MP_WECHAT_APP_ID.put("wxfdc5b40a6921a56d", "f326c7e005bbc370e1af5c0578e125bc");
    	MP_WECHAT_APP_ID.put("wx5ed9509878f7f9a8", "976679930d3a8e143f3c048c7ce10d4b");
    	MP_WECHAT_APP_ID.put("wx33a657af85f9784a", "ea07360d04ac3be5c5e746d15a6ee285");
    	MP_WECHAT_APP_ID.put("wx07477a9143f08311", "2e8cba907846f26e100f3b21c93dfcb9");
    	MP_WECHAT_APP_ID.put("wx2e8b99fda2f3904d", "c632cf12b47fe48ec9ff266f8779617c");
    	MP_WECHAT_APP_ID.put("wxdf81e8b8fb04faad", "c8c5620de85548857b54ebe0211bc0a3");
    	MP_WECHAT_APP_ID.put("wxe60ac8d0cb3293c0", "db5a16caa5ac2d781b8d5575d4e1943b");
    	MP_WECHAT_APP_ID.put("wxde1c600bb85e9b88", "1bb7587b2ddadc0abefc40c3a93fadce");
    	
    	TRAN_TYPE_NAME.put(TRAN_TYPE_0, "支出");
    	TRAN_TYPE_NAME.put(TRAN_TYPE_1, "转入");

    	USER_TYPE_NAME.put(USER_TYPE_0, "游客");
    	USER_TYPE_NAME.put(USER_TYPE_1, "普通用户");
    	USER_TYPE_NAME.put(USER_TYPE_2, "签约用户");
    	USER_TYPE_NAME.put(USER_TYPE_3, "实名认证");

    	TOTAL_TYPE_NAME.put(TOTAL_TYPE_A0, "用户数");
    	TOTAL_TYPE_NAME.put(TOTAL_TYPE_A1, "访问量");
    	TOTAL_TYPE_NAME.put(TOTAL_TYPE_A2, "业务量");
    	TOTAL_TYPE_NAME.put(TOTAL_TYPE_A3, "分享量");
    	TOTAL_TYPE_NAME.put(TOTAL_TYPE_A4, "时效量");
    	TOTAL_TYPE_NAME.put(TOTAL_TYPE_A5, "关注客户经理客户量");
    	TOTAL_TYPE_NAME.put(TOTAL_TYPE_A6, "客户销推送量");
    	TOTAL_TYPE_NAME.put(TOTAL_TYPE_A7, "客户经理营销推送量");
    	TOTAL_TYPE_NAME.put(TOTAL_TYPE_A8, "商户推送量");

    	MARKET_SERVICE_TYPE_NAME.put(MARKET_SERVICE_TYPE_1001, "叫号营销");
    	MARKET_SCRIPT_AGGR.put(MARKET_SERVICE_TYPE_1001, "请关注{0}客户营销的信息！");
    	CUST_GRADE_NAME.put(CUST_GRADE_0, "未评级");
    	CUST_GRADE_NAME.put(CUST_GRADE_1, "普通客户");
    	CUST_GRADE_NAME.put(CUST_GRADE_2, "金卡客户");
    	CUST_GRADE_NAME.put(CUST_GRADE_3, "白金客户");
    	CUST_GRADE_NAME.put(CUST_GRADE_4, "钻石客户");

    	CLUE_STATUS_NAME.put(CLUE_STATUS_0, "0-已办理");
    	CLUE_STATUS_NAME.put(CLUE_STATUS_1, "1-新线索");
    	CLUE_STATUS_NAME.put(CLUE_STATUS_2, "2-待领用");
    	CLUE_STATUS_NAME.put(CLUE_STATUS_3, "3-待办理");
	}
}
