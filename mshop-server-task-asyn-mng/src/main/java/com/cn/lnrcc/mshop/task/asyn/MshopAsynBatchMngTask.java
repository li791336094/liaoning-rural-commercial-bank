package com.cn.lnrcc.mshop.task.asyn;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

import org.apache.dubbo.config.annotation.Reference;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.SchedulingConfigurer;
import org.springframework.scheduling.config.CronTask;
import org.springframework.scheduling.config.ScheduledTaskRegistrar;
import org.springframework.scheduling.config.TriggerTask;
import org.springframework.scheduling.support.ScheduledMethodRunnable;
import org.springframework.stereotype.Component;

import com.cn.lnrcc.framework.task.BaseTaskTrigger;
import com.cn.lnrcc.mshop.config.AsynMngConfig;
import com.cn.lnrcc.mshop.dba.task.MshopDbaTaskBatchMngSelectInterface;

@Component
public class MshopAsynBatchMngTask implements SchedulingConfigurer {
	
    private final static Logger logger = LoggerFactory.getLogger(MshopAsynBatchMngTask.class);

    /** 异步任务层--金信微金融异步任务层管理服务群模块配置 */
    @Autowired
    private AsynMngConfig asynMngConfig;

    /** 金信微金融数据层任务批量管理接口 */
    @Reference(timeout = 120000)
    private MshopDbaTaskBatchMngSelectInterface mshopDbaTaskBatchMngSelectInterface;
    
    public void init() {
    	
    }

//    @Override
//    public void configureTasks(ScheduledTaskRegistrar scheduledTaskRegistrar) {
//    	logger.info("初始化定时任务");
//    	asynMngConfig.setScheduledTaskRegistrar(scheduledTaskRegistrar);
//    	
//        ScheduledExecutorService executorService = Executors.newScheduledThreadPool(10);
//        scheduledTaskRegistrar.setScheduler(executorService);
//
//        List<CronTask> lstCronTask = scheduledTaskRegistrar.getCronTaskList();
//
//        Map<String, Object> mpBatchHandleExpresInfoList = null;
//        try {
//			mpBatchHandleExpresInfoList = mshopDbaTaskBatchMngSelectInterface.getBatchHandleExpresInfoList();
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
//        Map<String, String> mpCheck = new HashMap<String, String>();
//        if (lstCronTask != null && lstCronTask.size() > 0) {
//            List<CronTask> lstCronTask0 = new ArrayList<CronTask>();
//            scheduledTaskRegistrar.setCronTasksList(lstCronTask0);
//            for (CronTask cronTask : lstCronTask) {
//            	String serviceId = ((ScheduledMethodRunnable) cronTask.getRunnable()).getMethod().getName().toUpperCase();
//            	String expression = cronTask.getExpression();
//            	if (mpCheck.containsKey(serviceId)) {
//            		continue;
//            	}
//            	mpCheck.put(serviceId, "");
//            	if (mpBatchHandleExpresInfoList.containsKey(serviceId)) {
//            		String expression0 = (String) mpBatchHandleExpresInfoList.get(serviceId);
//            		if (expression.equals(expression0)) {
//                        scheduledTaskRegistrar.addTriggerTask(cronTask.getRunnable(), new BaseTaskTrigger(expression));
//            		} else {
//            	    	logger.info("初始化定时任务--业务ID：" + serviceId + "--原时间：" + expression + "--现时间：" + expression0);
//                        scheduledTaskRegistrar.addTriggerTask(cronTask.getRunnable(), new BaseTaskTrigger(expression0));
//            		}
//            	} else {
//            		if ("B0000S0001".equals(serviceId)) {
//                        scheduledTaskRegistrar.addTriggerTask(cronTask.getRunnable(), new BaseTaskTrigger(expression));
//            		}
//            	}
//
//            }
//        } else {
//            List<TriggerTask> lstTriggerTask = scheduledTaskRegistrar.getTriggerTaskList();
//            if (lstTriggerTask != null && lstTriggerTask.size() > 0) {
//                List<TriggerTask> lstTriggerTask0 = new ArrayList<TriggerTask>();
//                for (TriggerTask triggerTask : lstTriggerTask) {
//                	String serviceId = ((ScheduledMethodRunnable) triggerTask.getRunnable()).getMethod().getName().toUpperCase();
//                	if (mpCheck.containsKey(serviceId)) {
//                		continue;
//                	}
//                	mpCheck.put(serviceId, "");
//                	if (mpBatchHandleExpresInfoList.containsKey(serviceId)) {
//                		String expression0 = (String) mpBatchHandleExpresInfoList.get(serviceId);
//            	    	logger.info("初始化定时任务--业务ID：" + serviceId + "--现时间：" + expression0);
//            	    	lstTriggerTask0.add(new TriggerTask(triggerTask.getRunnable(), new BaseTaskTrigger(expression0)));
//                	} else {
//                		if ("B0000S0001".equals(serviceId)) {
//                	    	lstTriggerTask0.add(triggerTask);
//                		}
//                	}
//                }
//                scheduledTaskRegistrar.setTriggerTasksList(lstTriggerTask0);
//            }
//        }
//    }

    @Override
    public void configureTasks(ScheduledTaskRegistrar scheduledTaskRegistrar) {
    	logger.info("初始化定时任务");
    	asynMngConfig.setScheduledTaskRegistrar(scheduledTaskRegistrar);
    	
        ScheduledExecutorService executorService = Executors.newScheduledThreadPool(10);
        asynMngConfig.getScheduledTaskRegistrar().setScheduler(executorService);

        List<CronTask> lstCronTask = asynMngConfig.getScheduledTaskRegistrar().getCronTaskList();

        Map<String, Object> mpBatchHandleExpresInfoList = null;
        try {
			mpBatchHandleExpresInfoList = mshopDbaTaskBatchMngSelectInterface.getBatchHandleExpresInfoList();
		} catch (Exception e) {
			e.printStackTrace();
		}
        Map<String, String> mpCheck = new HashMap<String, String>();
        if (lstCronTask != null && lstCronTask.size() > 0) {
            List<CronTask> lstCronTask0 = new ArrayList<CronTask>();
            scheduledTaskRegistrar.setCronTasksList(lstCronTask0);
            for (CronTask cronTask : lstCronTask) {
            	String serviceId = ((ScheduledMethodRunnable) cronTask.getRunnable()).getMethod().getName().toUpperCase();
            	String expression = cronTask.getExpression();
            	if (mpCheck.containsKey(serviceId)) {
            		continue;
            	}
            	mpCheck.put(serviceId, "");
            	if (mpBatchHandleExpresInfoList.containsKey(serviceId)) {
            		String expression0 = (String) mpBatchHandleExpresInfoList.get(serviceId);
            		if (expression.equals(expression0)) {
                        asynMngConfig.getScheduledTaskRegistrar().addTriggerTask(cronTask.getRunnable(), new BaseTaskTrigger(expression));
            		} else {
            	    	logger.info("初始化定时任务--业务ID：" + serviceId + "--原时间：" + expression + "--现时间：" + expression0);
                        asynMngConfig.getScheduledTaskRegistrar().addTriggerTask(cronTask.getRunnable(), new BaseTaskTrigger(expression0));
            		}
            	} else {
            		if ("B0000S0001".equals(serviceId)) {
                        asynMngConfig.getScheduledTaskRegistrar().addTriggerTask(cronTask.getRunnable(), new BaseTaskTrigger(expression));
            		}
            	}

            }
        } else {
            List<TriggerTask> lstTriggerTask = asynMngConfig.getScheduledTaskRegistrar().getTriggerTaskList();
            if (lstTriggerTask != null && lstTriggerTask.size() > 0) {
                List<TriggerTask> lstTriggerTask0 = new ArrayList<TriggerTask>();
    	    	asynMngConfig.getScheduledTaskRegistrar().setTriggerTasksList(lstTriggerTask0);
                for (TriggerTask triggerTask : lstTriggerTask) {
                	String serviceId = ((ScheduledMethodRunnable) triggerTask.getRunnable()).getMethod().getName().toUpperCase();
                	String expression = ((BaseTaskTrigger) triggerTask.getTrigger()).getCron();
                	if (mpCheck.containsKey(serviceId)) {
                		continue;
                	}
                	mpCheck.put(serviceId, "");
                	if (mpBatchHandleExpresInfoList.containsKey(serviceId)) {
                		String expression0 = (String) mpBatchHandleExpresInfoList.get(serviceId);
                		if (expression.equals(expression0)) {
                			asynMngConfig.getScheduledTaskRegistrar().addTriggerTask(triggerTask);
                		} else {
                	    	logger.info("初始化定时任务--业务ID：" + serviceId + "--现时间：" + expression0);
                	    	asynMngConfig.getScheduledTaskRegistrar().addTriggerTask(new TriggerTask(triggerTask.getRunnable(), new BaseTaskTrigger(expression0)));
                		}
                	} else {
                		if ("B0000S0001".equals(serviceId)) {
                			asynMngConfig.getScheduledTaskRegistrar().addTriggerTask(triggerTask);
                		}
                	}
                }
            }
        }
    }
}
