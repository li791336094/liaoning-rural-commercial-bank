package com.cn.lnrcc.mshop.task.asyn.mng;

import java.util.concurrent.ThreadPoolExecutor;

import org.apache.dubbo.config.annotation.Reference;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.scheduling.annotation.Async;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cn.lnrcc.mshop.bean.task.TblBatchHandleMng;
import com.cn.lnrcc.mshop.bean.task.TblBatchHandleMngWithBLOBs;
import com.cn.lnrcc.mshop.common.CommonsConst;
import com.cn.lnrcc.mshop.config.AsynMngConfig;
import com.cn.lnrcc.mshop.dba.mobile.MshopDbaMobileBuryptDataTransInterface;
import com.cn.lnrcc.mshop.dba.mobile.MshopDbaMobileLiveUpMngTransInterface;
import com.cn.lnrcc.mshop.dba.mobile.MshopDbaMobileMarketMngTransInterface;


/**
 * @金信微金融异步管理删除批量组任务
 * @author 包洪利
 * @version 2021.10.20
 */
@RestController
@RequestMapping("")
public class MshopAsynMngB0002Task extends MshopAsynMngCommonTask {

	private final static Logger logger = LoggerFactory.getLogger(MshopAsynMngB0002Task.class);

    /** 异步任务层--金信微金融异步任务层管理服务群模块配置 */
    @Autowired
    private AsynMngConfig asynMngConfig;

    /** 金信微金融数据层手机端排队管理事务接口 */
    @Reference(timeout = 120000)
    private MshopDbaMobileLiveUpMngTransInterface mshopDbaMobileLiveUpMngTransInterface;
    
    /** 金信微金融数据层手机端埋点数据事务接口 */
    @Reference(timeout = 120000)
    private MshopDbaMobileBuryptDataTransInterface mshopDbaMobileBuryptDataTransInterface;
    
    /** 金信微金融数据层手机端营销管理事务接口*/
    @Reference(timeout = 120000)
    private MshopDbaMobileMarketMngTransInterface mshopDbaMobileMarketMngTransInterface;

	/**
     * @默认线程池线程池-处理1分钟内任务异步线程
     * @return Executor
     */
    @Bean
    public ThreadPoolTaskExecutor mshopAsynMngB0002TaskHandle() {
		logger.info("mshopAsynMngB0002TaskHandle任务开始");
        ThreadPoolTaskExecutor executor = new ThreadPoolTaskExecutor();
        //核心线程数目
        executor.setCorePoolSize(asynMngConfig.getBaseCorePoolSizei());
        //指定最大线程数
        executor.setMaxPoolSize(asynMngConfig.getBaseMaxPoolSize());
        //队列中最大的数目
        executor.setQueueCapacity(asynMngConfig.getBaseQueueCapacity());
        //线程名称前缀
        executor.setThreadNamePrefix("mshopAsynMngB0002TaskHandle");
        //rejection-policy：当pool已经达到max size的时候，如何处理新任务
        //CALLER_RUNS：不在新线程中执行任务，而是由调用者所在的线程来执行
        //对拒绝task的处理策略
        executor.setRejectedExecutionHandler(new ThreadPoolExecutor.DiscardPolicy());
        //线程空闲后的最大存活时间
        executor.setKeepAliveSeconds(asynMngConfig.getBaseKeepAliveSeconds());
        //加载
        executor.initialize();
		logger.info("mshopAsynMngB0002TaskHandle任务结束");
        return executor;
    }
    
	/**
	 * @删除客户实时取号表数据
	 */
	@Scheduled(cron="0 20 4 ? * *")
	@Async("mshopAsynMngB0002TaskHandle")
	public void b0002S0001() throws Exception{
		super.preHandle();
		String logName = "删除客户实时取号表数据";
		boolean bl = true;
		long currentTimeMillis = System.currentTimeMillis();
		String batchId = asynMngConfig.getB0002();
		String serviceId = asynMngConfig.getB0002S0001();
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
			int count = asynMngConfig.getDelCount();
			mshopDbaMobileLiveUpMngTransInterface.delCustRtimeTakenmTblInfo(tblBatchHandleMngWithBLOBs.getExeDate(), count);
			if (bl) {
				super.batchHandleEndSuccess(tblBatchHandleMngWithBLOBs);
			} else {
				super.batchHandleEndFail(tblBatchHandleMngWithBLOBs);
			}
			
			// 数据表存储优化
			mshopDbaMobileLiveUpMngTransInterface.custRtimeTakenmPerformOptim();
			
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
				b0002S0001();
			}
		}
	}
	
	/**
	 * @删除用户访问量表数据
	 * @jiang66
	 * @version v1.0 2022-08-26
	 */
	@Scheduled(cron="0 0 4 ? * *")
	@Async("mshopAsynMngB0002TaskHandle")
	public void b0002S0002() throws Exception{
		super.preHandle();
		String logName = "删除用户访问量表数据";
		boolean bl = true;
		long currentTimeMillis = System.currentTimeMillis();
		String batchId = asynMngConfig.getB0002();
		String serviceId = asynMngConfig.getB0002S0002();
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
			// 一次删除条目数
			int count = asynMngConfig.getDelCount();
			bl = mshopDbaMobileBuryptDataTransInterface.delUserVisitAmountTblInfo(tblBatchHandleMngWithBLOBs.getExeDate(), count);
			if (bl) {
				super.batchHandleEndSuccess(tblBatchHandleMngWithBLOBs);
			} else {
				super.batchHandleEndFail(tblBatchHandleMngWithBLOBs);
			
			}
			// 数据表存储优化
			mshopDbaMobileBuryptDataTransInterface.userVisitPerformOptim();
						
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
				b0002S0002();
			}
		}
	}
	
	/**
	 * @删除用户业务量表数据
	 * @jiang66
	 * @version v1.0 2022-11-02
	 */
	@Scheduled(cron="0 30 4 ? * *")
	@Async("mshopAsynMngB0002TaskHandle")
	public void b0002S0003() throws Exception{
		super.preHandle();
		String logName = "删除用户业务量表数据";
		boolean bl = true;
		long currentTimeMillis = System.currentTimeMillis();
		String batchId = asynMngConfig.getB0002();
		String serviceId = asynMngConfig.getB0002S0003();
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
			// 一次删除条目数
			int count = asynMngConfig.getDelCount();
			bl = mshopDbaMobileBuryptDataTransInterface.delUserServiceAmountTblInfo(tblBatchHandleMngWithBLOBs.getExeDate(), count);
			if (bl) {
				super.batchHandleEndSuccess(tblBatchHandleMngWithBLOBs);
			} else {
				super.batchHandleEndFail(tblBatchHandleMngWithBLOBs);
			
			}
			// 数据表存储优化
			mshopDbaMobileBuryptDataTransInterface.userServicePerformOptim();
						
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
				b0002S0003();
			}
		}
	}

	/**
	 * @删除用户时效数据表
	 * @author zhangxiang
	 * @version v1.0 2022-12-08
	 */
	@Scheduled(cron = "0 40 4 ? * *")
	@Async("mshopAsynMngB0002TaskHandle")
	public void b0002S0004() throws Exception {
		super.preHandle();
		String logName = "删除用户时效数据表";
		boolean bl = true;
		long currentTimeMillis = System.currentTimeMillis();
		String batchId = asynMngConfig.getB0002();
		String serviceId = asynMngConfig.getB0002S0004();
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
			// 一次删除条目数
			int count = asynMngConfig.getDelCount();
			bl = mshopDbaMobileBuryptDataTransInterface.delUserPeroftmData(tblBatchHandleMngWithBLOBs.getExeDate(), count);
			if (bl) {
				super.batchHandleEndSuccess(tblBatchHandleMngWithBLOBs);
			} else {
				super.batchHandleEndFail(tblBatchHandleMngWithBLOBs);
			}
			// 数据表存储优化
			mshopDbaMobileBuryptDataTransInterface.updatePeroftmDataOptim();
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
				b0002S0004();
			}
		}
	}

	/**
	 * @删除营销微信推送表数据
	 * @jiang66
	 * @version v1.0 2022-09-02
	 */
	@Scheduled(cron="0 5 4 ? * *")
	@Async("mshopAsynMngB0002TaskHandle")
	public void b0002S0006() throws Exception{
		super.preHandle();
		String logName = "删除营销微信推送表数据";
		boolean bl = true;
		long currentTimeMillis = System.currentTimeMillis();
		String batchId = asynMngConfig.getB0002();
		String serviceId = asynMngConfig.getB0002S0006();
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
			// 一次删除条目数
			int count = asynMngConfig.getDelCount();
			bl = mshopDbaMobileMarketMngTransInterface.delWechatPushTblInfo(tblBatchHandleMngWithBLOBs.getExeDate(), count);
			if (bl) {
				super.batchHandleEndSuccess(tblBatchHandleMngWithBLOBs);
			} else {
				super.batchHandleEndFail(tblBatchHandleMngWithBLOBs);
			}
			
			// 数据表存储优化
			mshopDbaMobileMarketMngTransInterface.wechatPushPerformOptim();
			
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
				b0002S0006();
			}
		}
	}
	
	/**
	 * @删除营销线索管理表数据
	 * @王慧
	 * @version v1.0 2022-12-8
	 */
	@Scheduled(cron="0 10 4 ? * *")
	@Async("mshopAsynMngB0002TaskHandle")
	public void b0002S0007() throws Exception{
		super.preHandle();
		String logName = "删除营销线索管理表数据";
		boolean bl = true;
		long currentTimeMillis = System.currentTimeMillis();
		String batchId = asynMngConfig.getB0002();
		String serviceId = asynMngConfig.getB0002S0007();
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
			// 一次删除条目数
			int count = asynMngConfig.getDelCount();
			bl = mshopDbaMobileMarketMngTransInterface.delTblMarketClueMng(tblBatchHandleMngWithBLOBs.getExeDate(), count);
			if (bl) {
				super.batchHandleEndSuccess(tblBatchHandleMngWithBLOBs);
			} else {
				super.batchHandleEndFail(tblBatchHandleMngWithBLOBs);
			}
			
			// 数据表存储优化
			mshopDbaMobileMarketMngTransInterface.updateMarketClueMngOptim();
						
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
				b0002S0007();
			}
		}
	}
}
