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
import com.cn.lnrcc.mshop.dba.mobile.MshopDbaMobileCustMngTransInterface;
import com.cn.lnrcc.mshop.service.comprs.mng.MshopComprsMngCustQueryInterface;
import com.cn.lnrcc.mshop.service.comprs.mng.MshopComprsMngUserQueryInterface;


/**
 * @金信微金融异步管理整理数据批量组任务
 * @author 包洪利
 * @version 2021.10.20
 */
@RestController
@RequestMapping("")
public class MshopAsynMngB0004Task extends MshopAsynMngCommonTask {

	private final static Logger logger = LoggerFactory.getLogger(MshopAsynMngB0004Task.class);

    /** 异步任务层--金信微金融异步任务层管理服务群模块配置 */
    @Autowired
    private AsynMngConfig asynMngConfig;

	/** 金信微金融客户管理用户信息查询服务接口 */
	@Reference(timeout = 120000)
	private MshopComprsMngUserQueryInterface mshopComprsMngUserQueryInterface;

    /** 金信微金融数据层手机端埋点数据事务接口 */
    @Reference(timeout = 120000)
    private MshopDbaMobileBuryptDataTransInterface mshopDbaMobileBuryptDataTransInterface;
    
	/** 金信微金融客户管理客户信息查询服务接口 */
	@Reference(timeout = 120000)
	private MshopComprsMngCustQueryInterface mshopComprsMngCustQueryInterface;
	
    /** 金信微金融数据层手机端客户管理事务接口 */
    @Reference(timeout = 120000)
    private MshopDbaMobileCustMngTransInterface mshopDbaMobileCustMngTransInterface;
    
	/**
     * @默认线程池线程池-处理1分钟内任务异步线程
     * @return Executor
     */
    @Bean
    public ThreadPoolTaskExecutor mshopAsynMngB0004TaskHandle() {
		logger.info("mshopAsynMngB0004TaskHandle任务开始");
        ThreadPoolTaskExecutor executor = new ThreadPoolTaskExecutor();
        //核心线程数目
        executor.setCorePoolSize(asynMngConfig.getBaseCorePoolSizei());
        //指定最大线程数
        executor.setMaxPoolSize(asynMngConfig.getBaseMaxPoolSize());
        //队列中最大的数目
        executor.setQueueCapacity(asynMngConfig.getBaseQueueCapacity());
        //线程名称前缀
        executor.setThreadNamePrefix("mshopAsynMngB0004TaskHandle");
        //rejection-policy：当pool已经达到max size的时候，如何处理新任务
        //CALLER_RUNS：不在新线程中执行任务，而是由调用者所在的线程来执行
        //对拒绝task的处理策略
        executor.setRejectedExecutionHandler(new ThreadPoolExecutor.DiscardPolicy());
        //线程空闲后的最大存活时间
        executor.setKeepAliveSeconds(asynMngConfig.getBaseKeepAliveSeconds());
        //加载
        executor.initialize();
		logger.info("mshopAsynMngB0004TaskHandle任务结束");
        return executor;
    }
    
	/**
	 * @整理用户访问量表数据到用户表
	 */
	@Scheduled(cron="0 0 1 ? * *")
	@Async("mshopAsynMngB0004TaskHandle")
	public void b0004S0001() throws Exception{
		super.preHandle();
		boolean bl = true;
		String logName = "整理用户访问量表数据到用户表";
		long currentTimeMillis = System.currentTimeMillis();
		String batchId = asynMngConfig.getB0004();
		String serviceId = asynMngConfig.getB0004S0001();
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

			// 执行业务处理
			bl = mshopComprsMngUserQueryInterface.selectUserInfoByVisitDate(tblBatchHandleMngWithBLOBs.getExeDate(), asynMngConfig.getReturnCount());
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
			logger.info(logName + "任务结束--总耗时:" + (currentTimeMillis1 - currentTimeMillis) + "ms--执行状态：" + bl);
			
			// 批量模式 0-自动（连续跑到正常日期） 1-手动（一天一天跑）
			if (tblBatchHandleMngWithBLOBs != null && CommonsConst.BATCH_MODE_0.equals(tblBatchHandleMngWithBLOBs.getBatchMode())) {
				// 连续执行
				b0004S0001();
			}
		}
	}
    
	/**
	 * @整理未处理的线索数据到待领用状态
	 */
	@Scheduled(cron="0 05 3 ? * *")
	@Async("mshopAsynMngB0004TaskHandle")
	public void b0004S0002() throws Exception{
		super.preHandle();
		boolean bl = true;
		String logName = "整理未处理的线索数据到待领用状态";
		long currentTimeMillis = System.currentTimeMillis();
		String batchId = asynMngConfig.getB0004();
		String serviceId = asynMngConfig.getB0004S0002();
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

			// 执行业务处理
//			bl = mshopComprsMngUserQueryInterface.selectUserInfoByVisitDate(tblBatchHandleMng.getExeDate(), asynMngConfig.getReturnCount());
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
			logger.info(logName + "任务结束--总耗时:" + (currentTimeMillis1 - currentTimeMillis) + "ms--执行状态：" + bl);
			
			// 批量模式 0-自动（连续跑到正常日期） 1-手动（一天一天跑）
			if (tblBatchHandleMngWithBLOBs != null && CommonsConst.BATCH_MODE_0.equals(tblBatchHandleMngWithBLOBs.getBatchMode())) {
				// 连续执行
				b0004S0002();
			}
		}
	}
    
	/**
	 * @整理待领用和待处理的线索数据到已办理状态
	 */
	@Scheduled(cron="0 15 3 ? * *")
	@Async("mshopAsynMngB0004TaskHandle")
	public void b0004S0003() throws Exception{
		super.preHandle();
		boolean bl = true;
		String logName = "整理待领用和待处理的线索数据到已办理状态";
		long currentTimeMillis = System.currentTimeMillis();
		String batchId = asynMngConfig.getB0004();
		String serviceId = asynMngConfig.getB0004S0003();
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

			// 执行业务处理
//			bl = mshopDbaMobileBuryptDataTransInterface.insertTblNumTransfDataTotal(tblBatchHandleMng.getExeDate());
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
			logger.info(logName + "任务结束--总耗时:" + (currentTimeMillis1 - currentTimeMillis) + "ms--执行状态：" + bl);
			
			// 批量模式 0-自动（连续跑到正常日期） 1-手动（一天一天跑）
			if (tblBatchHandleMngWithBLOBs != null && CommonsConst.BATCH_MODE_0.equals(tblBatchHandleMngWithBLOBs.getBatchMode())) {
				// 连续执行
				b0004S0003();
			}
		}
	}
    
	/**
	 * @从存款营销平台获取指定日期的存款笔数和金额
	 */
	@Scheduled(cron="0 0 1 ? * *")
	@Async("mshopAsynMngB0004TaskHandle")
	public void b0004S0004() throws Exception{
		super.preHandle();
		boolean bl = true;
		String logName = "从存款营销平台获取指定日期的存款笔数和金额";
		long currentTimeMillis = System.currentTimeMillis();
		String batchId = asynMngConfig.getB0004();
		String serviceId = asynMngConfig.getB0004S0004();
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

			// 执行业务处理
			bl = mshopComprsMngUserQueryInterface.getDepositProductTotalData(tblBatchHandleMngWithBLOBs.getExeDate(), asynMngConfig.getAppId());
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
			logger.info(logName + "任务结束--总耗时:" + (currentTimeMillis1 - currentTimeMillis) + "ms--执行状态：" + bl);
			
			// 批量模式 0-自动（连续跑到正常日期） 1-手动（一天一天跑）
			if (tblBatchHandleMngWithBLOBs != null && CommonsConst.BATCH_MODE_0.equals(tblBatchHandleMngWithBLOBs.getBatchMode())) {
				// 连续执行
				b0004S0004();
			}
		}
	}
    
	/**
	 * @从快捷支付平台获取指定日期的客户签约数据
	 */
	@Scheduled(cron="0 2 1 ? * *")
	@Async("mshopAsynMngB0004TaskHandle")
	public void b0004S0005() throws Exception{
		super.preHandle();
		boolean bl = true;
		String logName = "从快捷支付平台获取指定日期的客户签约数据";
		long currentTimeMillis = System.currentTimeMillis();
		String batchId = asynMngConfig.getB0004();
		String serviceId = asynMngConfig.getB0004S0005();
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

			// 执行业务处理
  			bl = mshopComprsMngCustQueryInterface.getSyncQuickPayCustSignDataList(tblBatchHandleMngWithBLOBs.getExeDate(), asynMngConfig.getAppId(),asynMngConfig.getMchntNo());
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
			logger.info(logName + "任务结束--总耗时:" + (currentTimeMillis1 - currentTimeMillis) + "ms--执行状态：" + bl);
			
			// 批量模式 0-自动（连续跑到正常日期） 1-手动（一天一天跑）
			if (tblBatchHandleMngWithBLOBs != null && CommonsConst.BATCH_MODE_0.equals(tblBatchHandleMngWithBLOBs.getBatchMode())) {
				// 连续执行
				b0004S0005();
			}
		}
	}
    
	/**
	 * @从个人财富获取指定日期的贵金属数据
	 */
	@Scheduled(cron="0 5 1 ? * *")
	@Async("mshopAsynMngB0004TaskHandle")
	public void b0004S0006() throws Exception{
		super.preHandle();
		boolean bl = true;
		String logName = "从个人财富获取指定日期的贵金属数据";
		long currentTimeMillis = System.currentTimeMillis();
		String batchId = asynMngConfig.getB0004();
		String serviceId = asynMngConfig.getB0004S0006();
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

			// 执行业务处理TODO
//			bl = mshopComprsMngUserQueryInterface.getDepositProductTotalData(tblBatchHandleMng.getExeDate(), asynMngConfig.getAppId());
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
			logger.info(logName + "任务结束--总耗时:" + (currentTimeMillis1 - currentTimeMillis) + "ms--执行状态：" + bl);
			
			// 批量模式 0-自动（连续跑到正常日期） 1-手动（一天一天跑）
			if (tblBatchHandleMngWithBLOBs != null && CommonsConst.BATCH_MODE_0.equals(tblBatchHandleMngWithBLOBs.getBatchMode())) {
				// 连续执行
				b0004S0006();
			}
		}
	}
    
	/**
	 * @从个人财富获取指定日期的保险数据
	 */
	@Scheduled(cron="0 7 1 ? * *")
	@Async("mshopAsynMngB0004TaskHandle")
	public void b0004S0007() throws Exception{
		super.preHandle();
		boolean bl = true;
		String logName = "从个人财富获取指定日期的保险数据";
		long currentTimeMillis = System.currentTimeMillis();
		String batchId = asynMngConfig.getB0004();
		String serviceId = asynMngConfig.getB0004S0007();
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

			// 执行业务处理TODO
//			bl = mshopComprsMngUserQueryInterface.getDepositProductTotalData(tblBatchHandleMng.getExeDate(), asynMngConfig.getAppId());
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
			logger.info(logName + "任务结束--总耗时:" + (currentTimeMillis1 - currentTimeMillis) + "ms--执行状态：" + bl);
			
			// 批量模式 0-自动（连续跑到正常日期） 1-手动（一天一天跑）
			if (tblBatchHandleMngWithBLOBs != null && CommonsConst.BATCH_MODE_0.equals(tblBatchHandleMngWithBLOBs.getBatchMode())) {
				// 连续执行
				b0004S0007();
			}
		}
	}
    
	/**
	 * @备份数据恢复到表
	 */
	@Scheduled(cron="0 0/1 * * * *")
	@Async("mshopAsynMngB0004TaskHandle")
	public void b0004S9999() throws Exception{
		super.preHandle();
		boolean bl = true;
		String logName = "备份数据恢复到表";
		long currentTimeMillis = System.currentTimeMillis();
		String batchId = asynMngConfig.getB0004();
		String serviceId = asynMngConfig.getB0004S9999();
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

			// 执行业务处理TODO
			bl = mshopDbaMobileCustMngTransInterface.reInsertWechatAppletUserTblInfo(tblBatchHandleMngWithBLOBs.getExeDate());
			bl = mshopDbaMobileBuryptDataTransInterface.reInsertUserVisitAmountTblInfo(tblBatchHandleMngWithBLOBs.getExeDate());
			bl = mshopDbaMobileBuryptDataTransInterface.reInsertUserServiceAmountTblInfo(tblBatchHandleMngWithBLOBs.getExeDate());
			bl = mshopDbaMobileBuryptDataTransInterface.reInsertUserPeroftmDataTblInfo(tblBatchHandleMngWithBLOBs.getExeDate());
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
			logger.info(logName + "任务结束--总耗时:" + (currentTimeMillis1 - currentTimeMillis) + "ms--执行状态：" + bl);
			
			// 批量模式 0-自动（连续跑到正常日期） 1-手动（一天一天跑）
			if (tblBatchHandleMngWithBLOBs != null && CommonsConst.BATCH_MODE_0.equals(tblBatchHandleMngWithBLOBs.getBatchMode())) {
				// 连续执行
				b0004S9999();
			}
		}
	}
}
