package com.cn.lnrcc.mshop.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.config.ScheduledTaskRegistrar;

/**
 * @异步任务层--金信微金融异步任务层管理服务群模块配置
 * @author 包洪利
 */
@Configuration
public class AsynMngConfig {

    private final static Logger logger = LoggerFactory.getLogger(AsynMngConfig.class);

//    /** 异步任务层--金信微金融异步任务层管理服务群模块配置 */
//    @Autowired
//    private AsynMngConfig asynMngConfig;

    /** 异步任务层--金信微金融异步任务层管理服务群--参数--样例 */
    @Value("${asyn.mng.param.sample}")
    private String sample;
    /** 异步任务层--金信微金融异步任务层管理服务群--参数--金信微金融 */
    @Value("${asyn.mng.param.sysIdent}")
    private String sysIdent;
    /** 异步任务层--金信微金融异步任务层管理服务群--参数--微信APPID */
    @Value("${asyn.mng.param.appId}")
    private String appId;
    /** 异步任务层--金信微金融异步任务层管理服务群--参数--金信微金融小程序商户号 */
    @Value("${asyn.mng.param.mchntNo}")
    private String mchntNo;

    /** 异步任务层--金信微金融异步任务层管理服务群--线程参数--核心线程数目 */
    @Value("${asyn.mng.treadPool.baseCorePoolSizei}")
    private int baseCorePoolSizei;
    /** 异步任务层--金信微金融异步任务层管理服务群--线程参数--指定最大线程数 */
    @Value("${asyn.mng.treadPool.baseMaxPoolSize}")
    private int baseMaxPoolSize;
    /** 异步任务层--金信微金融异步任务层管理服务群--线程参数--队列中最大的数目 */
    @Value("${asyn.mng.treadPool.baseQueueCapacity}")
    private int baseQueueCapacity;
    /** 异步任务层--金信微金融异步任务层管理服务群--线程参数--线程空闲后的最大存活时间 */
    @Value("${asyn.mng.treadPool.baseKeepAliveSeconds}")
    private int baseKeepAliveSeconds;
    
    /** 异步任务层--金信微金融异步任务层管理服务群--并发参数--设置并发数 */
    @Value("${asyn.mng.taskCount.baseConcurrent}")
    private int baseConcurrent;

    /** 异步任务层--金信微金融异步任务层管理服务群--数据统计--用户处理数据时间T-1日 */
    @Value("${asyn.mng.datatotal.userHandleDataTime}")
    private int userHandleDataTime;
    /** 异步任务层--金信微金融异步任务层管理服务群--数据统计--用户统计日期 */
    @Value("${asyn.mng.datatotal.userTotalDate}")
    private String userTotalDate;
    /** 异步任务层--金信微金融异步任务层管理服务群--数据统计--访问统计日期 */
    @Value("${asyn.mng.datatotal.visitTotalDate}")
    private String visitTotalDate;
    /** 异步任务层--金信微金融异步任务层管理服务群--数据统计--业务统计日期 */
    @Value("${asyn.mng.datatotal.serviceTotalDate}")
    private String serviceTotalDate;
    /** 异步任务层--金信微金融异步任务层管理服务群--数据统计--时效统计日期 */
    @Value("${asyn.mng.datatotal.peroftmTotalDate}")
    private String peroftmTotalDate;

    /** 异步任务层--金信微金融异步任务层管理服务群--条数--删除条数 */
    @Value("${asyn.mng.count.delCount}")
    private int delCount;
    /** 异步任务层--金信微金融异步任务层管理服务群--条数--备份条数 */
    @Value("${asyn.mng.count.bakCount}")
    private int bakCount;
    /** 异步任务层--金信微金融异步任务层管理服务群--条数--返回条数 */
    @Value("${asyn.mng.count.returnCount}")
    private int returnCount;

    /** 异步任务层--金信微金融异步任务层管理服务群--批量--备份批量组 */
    @Value("${asyn.mng.batch.b0001}")
    private String b0001;
    /** 异步任务层--金信微金融异步任务层管理服务群--批量--删除批量组 */
    @Value("${asyn.mng.batch.b0002}")
    private String b0002;
    /** 异步任务层--金信微金融异步任务层管理服务群--批量--统计批量组 */
    @Value("${asyn.mng.batch.b0003}")
    private String b0003;
    /** 异步任务层--金信微金融异步任务层管理服务群--批量--整理数据批量组 */
    @Value("${asyn.mng.batch.b0004}")
    private String b0004;
    /** 异步任务层--金信微金融异步任务层管理服务群--批量--数仓备份批量组 */
    @Value("${asyn.mng.batch.b0005}")
    private String b0005;
    /** 异步任务层--金信微金融异步任务层管理服务群--批量--营销线索批量组 */
    @Value("${asyn.mng.batch.b0006}")
    private String b0006;

    /** 异步任务层--金信微金融异步任务层管理服务群--业务批量--备份客户实时取号表 */
    @Value("${asyn.mng.service.b0001S0001}")
    private String b0001S0001;
    /** 异步任务层--金信微金融异步任务层管理服务群--业务批量--备份用户访问量表 */
    @Value("${asyn.mng.service.b0001S0002}")
    private String b0001S0002;
    /** 异步任务层--金信微金融异步任务层管理服务群--业务批量--备份用户业务量表 */
    @Value("${asyn.mng.service.b0001S0003}")
    private String b0001S0003;
    /** 异步任务层--金信微金融异步任务层管理服务群--业务批量--备份用户时效数据表 */
    @Value("${asyn.mng.service.b0001S0004}")
    private String b0001S0004;
    /** 异步任务层--金信微金融异步任务层管理服务群--业务批量--备份微信小程序用户表 */
    @Value("${asyn.mng.service.b0001S0005}")
    private String b0001S0005;
    /** 异步任务层--金信微金融异步任务层管理服务群--业务批量--备份营销微信推送表 */
    @Value("${asyn.mng.service.b0001S0006}")
    private String b0001S0006;
    /** 异步任务层--金信微金融异步任务层管理服务群--业务批量--备份营销线索管理表数据 */
    @Value("${asyn.mng.service.b0001S0007}")
    private String b0001S0007;
    
    /** 异步任务层--金信微金融异步任务层管理服务群--业务批量--删除客户实时取号表 */
    @Value("${asyn.mng.service.b0002S0001}")
    private String b0002S0001;
    /** 异步任务层--金信微金融异步任务层管理服务群--业务批量--删除用户访问量表 */
    @Value("${asyn.mng.service.b0002S0002}")
    private String b0002S0002;
    /** 异步任务层--金信微金融异步任务层管理服务群--业务批量--删除用户业务量表 */
    @Value("${asyn.mng.service.b0002S0003}")
    private String b0002S0003;
    /** 异步任务层--金信微金融异步任务层管理服务群--业务批量--删除用户时效数据表 */
    @Value("${asyn.mng.service.b0002S0004}")
    private String b0002S0004;
    /** 异步任务层--金信微金融异步任务层管理服务群--业务批量--删除营销微信推送表 */
    @Value("${asyn.mng.service.b0002S0006}")
    private String b0002S0006;
    /** 异步任务层--金信微金融异步任务层管理服务群--业务批量--删除营销线索管理表数据*/
    @Value("${asyn.mng.service.b0002S0007}")
    private String b0002S0007;

    /** 异步任务层--金信微金融异步任务层管理服务群--业务批量--统计客户实时取号表 */
    @Value("${asyn.mng.service.b0003S0001}")
    private String b0003S0001;
    /** 异步任务层--金信微金融异步任务层管理服务群--业务批量--统计用户访问量表 */
    @Value("${asyn.mng.service.b0003S0002}")
    private String b0003S0002;
    /** 异步任务层--金信微金融异步任务层管理服务群--业务批量--统计用户业务量表 */
    @Value("${asyn.mng.service.b0003S0003}")
    private String b0003S0003;
    /** 异步任务层--金信微金融异步任务层管理服务群--业务批量--统计用户时效数据表 */
    @Value("${asyn.mng.service.b0003S0004}")
    private String b0003S0004;
    /** 异步任务层--金信微金融异步任务层管理服务群--业务批量--统计微信小程序用户表 */
    @Value("${asyn.mng.service.b0003S0005}")
    private String b0003S0005;
    /** 异步任务层--金信微金融异步任务层管理服务群--业务批量--统计营销微信推送表 */
    @Value("${asyn.mng.service.b0003S0006}")
    private String b0003S0006;
    /** 异步任务层--金信微金融异步任务层管理服务群--业务批量--统计营销线索表 */
    @Value("${asyn.mng.service.b0003S0007}")
    private String b0003S0007;
    /** 异步任务层--金信微金融异步任务层管理服务群--业务批量--统计数字化转型营销线索数据 */
    @Value("${asyn.mng.service.b0003S1007}")
    private String b0003S1007;

    /** 异步任务层--金信微金融异步任务层管理服务群--业务批量--整理用户访问量表数据到用户表 */
    @Value("${asyn.mng.service.b0004S0001}")
    private String b0004S0001;
    /** 异步任务层--金信微金融异步任务层管理服务群--业务批量--整理未处理的线索数据到待领用状态 */
    @Value("${asyn.mng.service.b0004S0002}")
    private String b0004S0002;
    /** 异步任务层--金信微金融异步任务层管理服务群--业务批量--整理待领用和待处理的线索数据到已办理状态 */
    @Value("${asyn.mng.service.b0004S0003}")
    private String b0004S0003;
    /** 异步任务层--金信微金融异步任务层管理服务群--业务批量--从存款营销平台获取指定日期的存款笔数和金额 */
    @Value("${asyn.mng.service.b0004S0004}")
    private String b0004S0004;
    /** 异步任务层--金信微金融异步任务层管理服务群--业务批量--从快捷支付平台获取指定日期的客户签约数据 */
    @Value("${asyn.mng.service.b0004S0005}")
    private String b0004S0005;
    /** 异步任务层--金信微金融异步任务层管理服务群--业务批量--从个人财富获取指定日期的贵金属数据 */
    @Value("${asyn.mng.service.b0004S0006}")
    private String b0004S0006;
    /** 异步任务层--金信微金融异步任务层管理服务群--业务批量--从个人财富获取指定日期的保险数据 */
    @Value("${asyn.mng.service.b0004S0007}")
    private String b0004S0007;
    /** 异步任务层--金信微金融异步任务层管理服务群--业务批量--备份客户实时取号数仓 */
    @Value("${asyn.mng.service.b0004S9999}")
    private String b0004S9999;
    
    /** 异步任务层--金信微金融异步任务层管理服务群--业务批量--备份客户实时取号数仓 */
    @Value("${asyn.mng.service.b0005S0001}")
    private String b0005S0001;
    /** 异步任务层--金信微金融异步任务层管理服务群--业务批量--备份小程序用户数据数仓 */
    @Value("${asyn.mng.service.b0005S0005}")
    private String b0005S0005;
    
    /** 异步任务层--金信微金融异步任务层管理服务群--业务批量--营销线索消息发现-活跃客户 */
    @Value("${asyn.mng.service.b0006S0001}")
    private String b0006S0001;
    /** 异步任务层--金信微金融异步任务层管理服务群--业务批量--营销线索消息发现-营销产品 */
    @Value("${asyn.mng.service.b0006S0002}")
    private String b0006S0002;
    
    /** 定时任务注册 */
    private ScheduledTaskRegistrar scheduledTaskRegistrar;
    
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

	public int getBaseCorePoolSizei() {
		return baseCorePoolSizei;
	}

	public void setBaseCorePoolSizei(int baseCorePoolSizei) {
		this.baseCorePoolSizei = baseCorePoolSizei;
	}

	public int getBaseMaxPoolSize() {
		return baseMaxPoolSize;
	}

	public void setBaseMaxPoolSize(int baseMaxPoolSize) {
		this.baseMaxPoolSize = baseMaxPoolSize;
	}

	public int getBaseQueueCapacity() {
		return baseQueueCapacity;
	}

	public void setBaseQueueCapacity(int baseQueueCapacity) {
		this.baseQueueCapacity = baseQueueCapacity;
	}

	public int getBaseKeepAliveSeconds() {
		return baseKeepAliveSeconds;
	}

	public void setBaseKeepAliveSeconds(int baseKeepAliveSeconds) {
		this.baseKeepAliveSeconds = baseKeepAliveSeconds;
	}

	public int getBaseConcurrent() {
		return baseConcurrent;
	}

	public void setBaseConcurrent(int baseConcurrent) {
		this.baseConcurrent = baseConcurrent;
	}

	public int getReturnCount() {
		return returnCount;
	}

	public void setReturnCount(int returnCount) {
		this.returnCount = returnCount;
	}

	public int getUserHandleDataTime() {
		return userHandleDataTime;
	}

	public void setUserHandleDataTime(int userHandleDataTime) {
		this.userHandleDataTime = userHandleDataTime;
	}

	public String getUserTotalDate() {
		return userTotalDate;
	}

	public void setUserTotalDate(String userTotalDate) {
		this.userTotalDate = userTotalDate;
	}

	public String getVisitTotalDate() {
		return visitTotalDate;
	}

	public void setVisitTotalDate(String visitTotalDate) {
		this.visitTotalDate = visitTotalDate;
	}

	public String getServiceTotalDate() {
		return serviceTotalDate;
	}

	public void setServiceTotalDate(String serviceTotalDate) {
		this.serviceTotalDate = serviceTotalDate;
	}
	
	public String getPeroftmTotalDate() {
		return peroftmTotalDate;
	}

	public void setPeroftmTotalDate(String peroftmTotalDate) {
		this.peroftmTotalDate = peroftmTotalDate;
	}

	public String getB0001() {
		return b0001;
	}

	public void setB0001(String b0001) {
		this.b0001 = b0001;
	}

	public String getB0002() {
		return b0002;
	}

	public void setB0002(String b0002) {
		this.b0002 = b0002;
	}

	public String getB0003() {
		return b0003;
	}

	public void setB0003(String b0003) {
		this.b0003 = b0003;
	}

	public String getB0004() {
		return b0004;
	}

	public void setB0004(String b0004) {
		this.b0004 = b0004;
	}
	
	public String getB0005() {
		return b0005;
	}

	public void setB0005(String b0005) {
		this.b0005 = b0005;
	}


	public String getB0001S0001() {
		return b0001S0001;
	}

	public void setB0001S0001(String b0001s0001) {
		b0001S0001 = b0001s0001;
	}

	public String getB0001S0002() {
		return b0001S0002;
	}

	public void setB0001S0002(String b0001s0002) {
		b0001S0002 = b0001s0002;
	}

	public String getB0001S0003() {
		return b0001S0003;
	}

	public void setB0001S0003(String b0001s0003) {
		b0001S0003 = b0001s0003;
	}

	public String getB0001S0004() {
		return b0001S0004;
	}

	public void setB0001S0004(String b0001s0004) {
		b0001S0004 = b0001s0004;
	}
	
	public String getB0001S0005() {
		return b0001S0005;
	}

	public void setB0001S0005(String b0001s0005) {
		b0001S0005 = b0001s0005;
	}
	
	public String getB0001S0006() {
		return b0001S0006;
	}

	public void setB0001S0006(String b0001s0006) {
		b0001S0006 = b0001s0006;
	}

	public String getB0001S0007() {
		return b0001S0007;
	}

	public void setB0001S0007(String b0001s0007) {
		b0001S0007 = b0001s0007;
	}

	public String getB0002S0001() {
		return b0002S0001;
	}

	public void setB0002S0001(String b0002s0001) {
		b0002S0001 = b0002s0001;
	}

	public String getB0002S0002() {
		return b0002S0002;
	}

	public void setB0002S0002(String b0002s0002) {
		b0002S0002 = b0002s0002;
	}


	public String getB0002S0003() {
		return b0002S0003;
	}

	public void setB0002S0003(String b0002s0003) {
		b0002S0003 = b0002s0003;
	}

	public String getB0002S0004() {
		return b0002S0004;
	}

	public void setB0002S0004(String b0002s0004) {
		b0002S0004 = b0002s0004;
	}
	
	public String getB0002S0006() {
		return b0002S0006;
	}

	public void setB0002S0006(String b0002s0006) {
		b0002S0006 = b0002s0006;
	}
	public String getB0002S0007() {
		return b0002S0007;
	}

	public void setB0002S0007(String b0002s0007) {
		b0002S0007 = b0002s0007;
	}
	public String getB0003S0001() {
		return b0003S0001;
	}

	public void setB0003S0001(String b0003s0001) {
		b0003S0001 = b0003s0001;
	}

	public String getB0003S0002() {
		return b0003S0002;
	}

	public void setB0003S0002(String b0003s0002) {
		b0003S0002 = b0003s0002;
	}

	public String getB0003S0003() {
		return b0003S0003;
	}

	public void setB0003S0003(String b0003s0003) {
		b0003S0003 = b0003s0003;
	}

	public String getB0003S0004() {
		return b0003S0004;
	}

	public void setB0003S0004(String b0003s0004) {
		b0003S0004 = b0003s0004;
	}

	public String getB0003S0005() {
		return b0003S0005;
	}

	public void setB0003S0005(String b0003s0005) {
		b0003S0005 = b0003s0005;
	}
	
	public String getB0003S0006() {
		return b0003S0006;
	}

	public void setB0003S0006(String b0003s0006) {
		b0003S0006 = b0003s0006;
	}
	
	public String getB0003S0007() {
		return b0003S0007;
	}

	public void setB0003S0007(String b0003s0007) {
		b0003S0007 = b0003s0007;
	}

	public String getB0004S0001() {
		return b0004S0001;
	}

	public void setB0004S0001(String b0004s0001) {
		b0004S0001 = b0004s0001;
	}
	
	public String getB0005S0001() {
		return b0005S0001;
	}

	public void setB0005S0001(String b0005s0001) {
		b0005S0001 = b0005s0001;
	}
	
	public String getB0005S0005() {
		return b0005S0005;
	}

	public void setB0005S0005(String b0005s0005) {
		b0005S0005 = b0005s0005;
	}

	public int getDelCount() {
		return delCount;
	}

	public void setDelCount(int delCount) {
		this.delCount = delCount;
	}

	public int getBakCount() {
		return bakCount;
	}

	public void setBakCount(int bakCount) {
		this.bakCount = bakCount;
	}

	public ScheduledTaskRegistrar getScheduledTaskRegistrar() {
		return scheduledTaskRegistrar;
	}

	public void setScheduledTaskRegistrar(ScheduledTaskRegistrar scheduledTaskRegistrar) {
		this.scheduledTaskRegistrar = scheduledTaskRegistrar;
	}

	public String getB0006() {
		return b0006;
	}

	public void setB0006(String b0006) {
		this.b0006 = b0006;
	}

	public String getB0006S0001() {
		return b0006S0001;
	}

	public void setB0006S0001(String b0006s0001) {
		b0006S0001 = b0006s0001;
	}

	public String getB0006S0002() {
		return b0006S0002;
	}

	public void setB0006S0002(String b0006s0002) {
		b0006S0002 = b0006s0002;
	}

	public String getSysIdent() {
		return sysIdent;
	}

	public void setSysIdent(String sysIdent) {
		this.sysIdent = sysIdent;
	}

	public String getAppId() {
		return appId;
	}

	public void setAppId(String appId) {
		this.appId = appId;
	}

	public String getB0003S1007() {
		return b0003S1007;
	}

	public void setB0003S1007(String b0003s1007) {
		b0003S1007 = b0003s1007;
	}

	public String getB0004S0004() {
		return b0004S0004;
	}

	public void setB0004S0004(String b0004s0004) {
		b0004S0004 = b0004s0004;
	}

	public String getB0004S0002() {
		return b0004S0002;
	}

	public void setB0004S0002(String b0004s0002) {
		b0004S0002 = b0004s0002;
	}

	public String getB0004S0003() {
		return b0004S0003;
	}

	public void setB0004S0003(String b0004s0003) {
		b0004S0003 = b0004s0003;
	}

	public String getB0004S0005() {
		return b0004S0005;
	}

	public void setB0004S0005(String b0004s0005) {
		b0004S0005 = b0004s0005;
	}

	public String getMchntNo() {
		return mchntNo;
	}

	public void setMchntNo(String mchntNo) {
		this.mchntNo = mchntNo;
	}

	public String getB0004S0006() {
		return b0004S0006;
	}

	public void setB0004S0006(String b0004s0006) {
		b0004S0006 = b0004s0006;
	}

	public String getB0004S0007() {
		return b0004S0007;
	}

	public void setB0004S0007(String b0004s0007) {
		b0004S0007 = b0004s0007;
	}

	public String getB0004S9999() {
		return b0004S9999;
	}

	public void setB0004S9999(String b0004s9999) {
		b0004S9999 = b0004s9999;
	}

	
}
