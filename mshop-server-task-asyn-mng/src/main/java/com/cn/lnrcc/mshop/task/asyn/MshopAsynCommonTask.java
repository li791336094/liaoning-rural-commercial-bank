package com.cn.lnrcc.mshop.task.asyn;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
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
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;
import org.springframework.scheduling.config.CronTask;
import org.springframework.scheduling.support.ScheduledMethodRunnable;

import com.cn.lnrcc.mshop.config.AsynMngConfig;
import com.cn.lnrcc.mshop.dba.task.MshopDbaTaskBatchMngSelectInterface;
import com.cn.lnrcc.mshop.task.MshopCommonTask;

public class MshopAsynCommonTask extends MshopCommonTask {
	
    private final static Logger logger = LoggerFactory.getLogger(MshopAsynCommonTask.class);

    /** 异步任务层--金信微金融异步任务层管理服务群模块配置 */
    @Autowired
    private AsynMngConfig asynMngConfig;
    @Autowired
    private MshopAsynBatchMngTask mshopAsynBatchMngTask;

    /** 金信微金融数据层任务批量管理接口 */
    @Reference(timeout = 120000)
    private MshopDbaTaskBatchMngSelectInterface mshopDbaTaskBatchMngSelectInterface;
    
//	/**
//     * @默认线程池线程池-处理1分钟内任务异步线程
//     * @return Executor
//     */
//    @Bean
//    public ThreadPoolTaskExecutor mshopAsynMngCommonTaskHandle() {
//		logger.info("mshopAsynMngCommonTaskHandle任务开始");
//        ThreadPoolTaskExecutor threadPoolTaskExecutor = new ThreadPoolTaskExecutor();
//        //核心线程数目
//        threadPoolTaskExecutor.setCorePoolSize(asynMngConfig.getBaseCorePoolSizei());
//        //指定最大线程数
//        threadPoolTaskExecutor.setMaxPoolSize(asynMngConfig.getBaseMaxPoolSize());
//        //队列中最大的数目
//        threadPoolTaskExecutor.setQueueCapacity(asynMngConfig.getBaseQueueCapacity());
//        //线程名称前缀
//        threadPoolTaskExecutor.setThreadNamePrefix("mshopAsynMngCommonTaskHandle");
//        //rejection-policy：当pool已经达到max size的时候，如何处理新任务
//        //CALLER_RUNS：不在新线程中执行任务，而是由调用者所在的线程来执行
//        //对拒绝task的处理策略
//        threadPoolTaskExecutor.setRejectedExecutionHandler(new ThreadPoolExecutor.DiscardPolicy());
//        //线程空闲后的最大存活时间
//        threadPoolTaskExecutor.setKeepAliveSeconds(asynMngConfig.getBaseKeepAliveSeconds());
//        //加载
//        threadPoolTaskExecutor.initialize();
//		logger.info("mshopAsynMngCommonTaskHandle任务结束");
//        return threadPoolTaskExecutor;
//    }

//	/**
//	 * @实时更新定时任务启动时间
//	 */
//	@Scheduled(cron="0 0/1 * * * *")
//	@Async("mshopAsynMngCommonTaskHandle")
//	public void b0000S0001() throws Exception{
//		long currentTimeMillis = System.currentTimeMillis();
//		super.preHandle();
//		String logName = "实时更新定时任务启动时间";
//		try {
//			logger.info(logName + "任务开始");
//	        ScheduledExecutorService executorService = Executors.newScheduledThreadPool(10);
//	        asynMngConfig.getScheduledTaskRegistrar().setScheduler(executorService);
//	        
//	        List<CronTask> lstCronTask = asynMngConfig.getScheduledTaskRegistrar().getCronTaskList();
//	
//	        List<CronTask> lstCronTask0 = new ArrayList<CronTask>();
//	        Map<String, Object> mpBatchHandleExpresInfoList = null;
//	        try {
//				mpBatchHandleExpresInfoList = mshopDbaTaskBatchMngSelectInterface.getBatchHandleExpresInfoList();
//			} catch (Exception e) {
//				e.printStackTrace();
//			}
//	        Map<String, String> mpCheck = new HashMap<String, String>();
//	        for (CronTask cronTask : lstCronTask) {
//	        	String serviceId = ((ScheduledMethodRunnable) cronTask.getRunnable()).getMethod().getName().toUpperCase();
//	        	String expression = cronTask.getExpression();
//	        	if (mpCheck.containsKey(serviceId)) {
//	        		continue;
//	        	}
//	        	mpCheck.put(serviceId, "");
//	        	if (mpBatchHandleExpresInfoList.containsKey(serviceId)) {
//	        		String expression0 = (String) mpBatchHandleExpresInfoList.get(serviceId);
//	        		if (expression.equals(expression0)) {
//	        			lstCronTask0.add(new CronTask(cronTask.getRunnable(), expression));
//	        		} else {
//	        			lstCronTask0.add(new CronTask(cronTask.getRunnable(), expression0));
//	        		}
//	        	} else {
//	        		if ("B0000S0001".equals(serviceId)) {
//	        			lstCronTask0.add(new CronTask(cronTask.getRunnable(), expression));
//	        		}
//	        	}
//	        }
//	        asynMngConfig.getScheduledTaskRegistrar().setCronTasksList(lstCronTask0);
//			logger.info(logName + "任务--批量结束");
//		} catch (Exception e) {
//			e.printStackTrace();
//			logger.error(logName + "任务结束--发生异常！" + e.getMessage(), e);
//		} finally {
//			long currentTimeMillis1 = System.currentTimeMillis();
//			logger.info(logName + "任务总耗时:" + (currentTimeMillis1 - currentTimeMillis) + "ms");
//		}
//	}

//	/**
//	 * @实时更新定时任务启动时间
//	 */
//	@Scheduled(cron="0/10 * * * * *")
//	@Async("mshopAsynMngCommonTaskHandle")
//	public void b0000S0001() throws Exception{
//		long currentTimeMillis = System.currentTimeMillis();
//		super.preHandle();
//		String logName = "实时更新定时任务启动时间";
//		try {
//			logger.info(logName + "任务开始");
//			mshopAsynBatchMngTask.configureTasks(asynMngConfig.getScheduledTaskRegistrar());
////			mshopAsynBatchMngTask.init();
//			logger.info(logName + "任务--批量结束");
//		} catch (Exception e) {
//			e.printStackTrace();
//			logger.error(logName + "任务结束--发生异常！" + e.getMessage(), e);
//		} finally {
//			long currentTimeMillis1 = System.currentTimeMillis();
//			logger.info(logName + "任务总耗时:" + (currentTimeMillis1 - currentTimeMillis) + "ms");
//		}
//	}
}
