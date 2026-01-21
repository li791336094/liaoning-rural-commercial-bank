package com.cn.lnrcc.mshop.task.asyn.mng;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadPoolExecutor;

import org.apache.dubbo.config.annotation.Reference;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.scheduling.annotation.Async;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.scheduling.annotation.SchedulingConfigurer;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;
import org.springframework.scheduling.config.ScheduledTaskRegistrar;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cn.lnrcc.framework.task.BaseTaskSchedulingConfigurer;
import com.cn.lnrcc.mshop.bean.task.TblBatchHandleMng;
import com.cn.lnrcc.mshop.bean.task.TblBatchHandleMngWithBLOBs;
import com.cn.lnrcc.mshop.common.CommonsConst;
import com.cn.lnrcc.mshop.config.AsynMngConfig;
import com.cn.lnrcc.mshop.dba.mobile.MshopDbaMobileCustMngSelectInterface;
import com.cn.lnrcc.mshop.dba.mobile.MshopDbaMobileLiveUpMngSelectInterface;

/**
 * @金信微金融异步管理数仓备份批量组任务
 * @author 包洪利
 * @version 2022.10.08
 */
@RestController
@RequestMapping("")
public class MshopAsynMngB0005Task extends MshopAsynMngCommonTask {

	private final static Logger logger = LoggerFactory.getLogger(MshopAsynMngB0005Task.class);

    /** 异步任务层--金信微金融异步任务层管理服务群模块配置 */
    @Autowired
    private AsynMngConfig asynMngConfig;

    /** 金信微金融数据层手机端排队管理接口*/
    @Reference(timeout = 120000)
    private MshopDbaMobileLiveUpMngSelectInterface mshopDbaMobileLiveUpMngSelectInterface;
    
    /** 金信微金融数据层手机端客户管理事务接口 */
    @Reference(timeout = 120000)
    private MshopDbaMobileCustMngSelectInterface mshopDbaMobileCustMngSelectInterface;
    
	/**
     * @默认线程池线程池-处理1分钟内任务异步线程
     * @return Executor
     */
    @Bean
    public ThreadPoolTaskExecutor mshopAsynMngB0005TaskHandle() {
		logger.info("mshopAsynMngB0005TaskHandle任务开始");
        ThreadPoolTaskExecutor threadPoolTaskExecutor = new ThreadPoolTaskExecutor();
        //核心线程数目
        threadPoolTaskExecutor.setCorePoolSize(asynMngConfig.getBaseCorePoolSizei());
        //指定最大线程数
        threadPoolTaskExecutor.setMaxPoolSize(asynMngConfig.getBaseMaxPoolSize());
        //队列中最大的数目
        threadPoolTaskExecutor.setQueueCapacity(asynMngConfig.getBaseQueueCapacity());
        //线程名称前缀
        threadPoolTaskExecutor.setThreadNamePrefix("mshopAsynMngB0005TaskHandle");
        //rejection-policy：当pool已经达到max size的时候，如何处理新任务
        //CALLER_RUNS：不在新线程中执行任务，而是由调用者所在的线程来执行
        //对拒绝task的处理策略
        threadPoolTaskExecutor.setRejectedExecutionHandler(new ThreadPoolExecutor.DiscardPolicy());
        //线程空闲后的最大存活时间
        threadPoolTaskExecutor.setKeepAliveSeconds(asynMngConfig.getBaseKeepAliveSeconds());
        //加载
        threadPoolTaskExecutor.initialize();
		logger.info("mshopAsynMngB0005TaskHandle任务结束");
        return threadPoolTaskExecutor;
    }
    
	/**
	 * @备份客户实时取号表
	 */
	@Scheduled(cron="0 10 01 ? * *")
	@Async("mshopAsynMngB0005TaskHandle")
	public void b0005S0001() throws Exception{
		super.preHandle();
		String logName = "备份客户实时取号数仓";
		boolean bl = true;
		long currentTimeMillis = System.currentTimeMillis();
		String batchId = asynMngConfig.getB0005();
		String serviceId = asynMngConfig.getB0005S0001();
		// 获取批量处理任务
		TblBatchHandleMngWithBLOBs tblBatchHandleMngWithBLOBs = null;
		try {
			logger.info(logName + "任务开始--batchId:" + batchId + "--serviceId:" + serviceId);
		
			// 校验定时任务
			if (!super.checkBatchHandleMng(batchId, serviceId)) {
				logger.error(logName + "任务--该任务出现异常--batchId:" + batchId + "--serviceId:" + serviceId);
				bl = false;
				return;
			}
			
			// 获取批量处理并开始任务
			tblBatchHandleMngWithBLOBs = super.getBatchHandleAndStartTask(batchId, serviceId);
			logger.info(logName + "任务--批量开始--执行日期:" + tblBatchHandleMngWithBLOBs.getExeDate());
			
			// 执行业务处理-TODO
			bl = mshopDbaMobileLiveUpMngSelectInterface.backUpRtimeTakenmDataStorage(tblBatchHandleMngWithBLOBs.getExeDate());
			if (bl) {
				super.batchHandleEndSuccess(tblBatchHandleMngWithBLOBs);
			} else {
				super.batchHandleEndFail(tblBatchHandleMngWithBLOBs);
			}
			logger.info(logName + "任务--批量结束--执行日期:" + tblBatchHandleMngWithBLOBs.getExeDate());
		} catch (Exception e) {
			e.printStackTrace();
			logger.error(logName + "任务结束--发生异常！" + e.getMessage(), e);
			if (!bl) {
				super.batchHandleEndFail(tblBatchHandleMngWithBLOBs, e.getMessage(), e.toString());
			}
		} finally {
			long currentTimeMillis1 = System.currentTimeMillis();
			logger.info(logName + "任务总耗时:" + (currentTimeMillis1 - currentTimeMillis) + "ms--执行状态：" + bl);
			
			// 批量模式 0-自动（连续跑到正常日期） 1-手动（一天一天跑）
			if (tblBatchHandleMngWithBLOBs != null && CommonsConst.BATCH_MODE_0.equals(tblBatchHandleMngWithBLOBs.getBatchMode())) {
				// 连续执行
				b0005S0001();
			}
		}
	}
	
	/**
	 * @备份微信小程序用户表
	 */
	@Scheduled(cron="0 15 1 ? * *")
	@Async("mshopAsynMngB0005TaskHandle")
	public void b0005S0005() throws Exception{
		super.preHandle();
		String logName = "备份微信小程序用户数仓";
		boolean bl = true;
		long currentTimeMillis = System.currentTimeMillis();
		String batchId = asynMngConfig.getB0005();
		String serviceId = asynMngConfig.getB0005S0005();
		// 获取批量处理任务
		TblBatchHandleMngWithBLOBs tblBatchHandleMngWithBLOBs = null;
		try {
			logger.info(logName + "任务开始--batchId:" + batchId + "--serviceId:" + serviceId);
		
			// 校验定时任务
			if (!super.checkBatchHandleMng(batchId, serviceId)) {
				logger.error(logName + "任务--该任务出现异常--batchId:" + batchId + "--serviceId:" + serviceId);
				bl = false;
				return;
			}
			
			// 获取批量处理并开始任务
			tblBatchHandleMngWithBLOBs = super.getBatchHandleAndStartTask(batchId, serviceId);
			logger.info(logName + "任务--批量开始--执行日期:" + tblBatchHandleMngWithBLOBs.getExeDate());
			
			// 执行业务处理-TODO
			bl = mshopDbaMobileCustMngSelectInterface.backUpAppletUserDataStorage(tblBatchHandleMngWithBLOBs.getExeDate());
			if (bl) {
				super.batchHandleEndSuccess(tblBatchHandleMngWithBLOBs);
			} else {
				super.batchHandleEndFail(tblBatchHandleMngWithBLOBs);
			}
			logger.info(logName + "任务--批量结束--执行日期:" + tblBatchHandleMngWithBLOBs.getExeDate());
		} catch (Exception e) {
			e.printStackTrace();
			logger.error(logName + "任务结束--发生异常！" + e.getMessage(), e);
			if (!bl) {
				super.batchHandleEndFail(tblBatchHandleMngWithBLOBs, e.getMessage(), e.toString());
			}
		} finally {
			long currentTimeMillis1 = System.currentTimeMillis();
			logger.info(logName + "任务总耗时:" + (currentTimeMillis1 - currentTimeMillis) + "ms--执行状态：" + bl);
			
			// 批量模式 0-自动（连续跑到正常日期） 1-手动（一天一天跑）
			if (tblBatchHandleMngWithBLOBs != null && CommonsConst.BATCH_MODE_0.equals(tblBatchHandleMngWithBLOBs.getBatchMode())) {
				// 连续执行
				b0005S0005();
			}
		}
	}
}
