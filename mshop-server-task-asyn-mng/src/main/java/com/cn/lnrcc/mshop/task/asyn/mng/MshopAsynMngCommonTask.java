package com.cn.lnrcc.mshop.task.asyn.mng;

import java.util.HashMap;
import java.util.Map;

import org.apache.dubbo.config.annotation.Reference;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.MDC;

import com.cn.lnrcc.mshop.bean.task.TblBatchHandleMng;
import com.cn.lnrcc.mshop.bean.task.TblBatchHandleMngKey;
import com.cn.lnrcc.mshop.bean.task.TblBatchHandleMngWithBLOBs;
import com.cn.lnrcc.mshop.common.CommonsConst;
import com.cn.lnrcc.mshop.dba.task.MshopDbaTaskBatchMngSelectInterface;
import com.cn.lnrcc.mshop.dba.task.MshopDbaTaskBatchMngTransInterface;
import com.cn.lnrcc.mshop.task.asyn.MshopAsynCommonTask;
import com.cn.lnrcc.utils.json.JsonUtil;

public class MshopAsynMngCommonTask extends MshopAsynCommonTask {

	private final static Logger logger = LoggerFactory.getLogger(MshopAsynMngCommonTask.class);

    /** 金信微金融数据层任务批量管理接口 */
    @Reference(timeout = 120000)
    private MshopDbaTaskBatchMngSelectInterface mshopDbaTaskBatchMngSelectInterface;

    /** 金信微金融数据层任务批量管理事务接口 */
    @Reference(timeout = 120000)
    private MshopDbaTaskBatchMngTransInterface mshopDbaTaskBatchMngTransInterface;
    
    /**
     * @校验批量处理管理表定时任务
     * @param batchId
     * @param serviceId
     * @throws Exception
     */
    protected boolean checkBatchHandleMng(String batchId, String serviceId) throws Exception {
    	logger.info("校验批量处理管理表定时任务开始--batchId:" + batchId + "--serviceId:" + serviceId);

		// 获取批量处理任务
    	TblBatchHandleMngWithBLOBs tblBatchHandleMngWithBLOBs = this.getBatchHandleMng(batchId, serviceId);
		
		// 权限校验
		if (tblBatchHandleMngWithBLOBs == null) {
			logger.error("校验批量处理管理表定时任务--未找到该任务--batchId:" + batchId + "--serviceId:" + serviceId);
			return false;
		}
		
		// 批量生效 0-生效、1-失效
		if (!CommonsConst.BATCH_EFFECT_0.equals(tblBatchHandleMngWithBLOBs.getBatchEffect())) {
			logger.error("校验批量处理管理表定时任务--该任务未生效--batchId:" + batchId + "--serviceId:" + serviceId);
			return false;
		}
		
		// 批量调度模式 0-定时任务（或空） 1-外部调用 2-轮询任务
		if (CommonsConst.BATCH_DISP_MODE_2.equals(tblBatchHandleMngWithBLOBs.getBatchDispMode())) {
			// 批量状态 0-等待中，1-开始，2-报错，3-成功
			if (CommonsConst.BATCH_STATUS_3.equals(tblBatchHandleMngWithBLOBs.getBatchStatus())) {
				tblBatchHandleMngWithBLOBs.setExeDate(super.getDate());
				this.downOneDayBatchHandle(tblBatchHandleMngWithBLOBs);
			} else if (CommonsConst.BATCH_STATUS_1.equals(tblBatchHandleMngWithBLOBs.getBatchStatus())) {
				logger.warn("校验批量处理管理表定时任务--该任务正在处理--batchId:" + batchId + "--serviceId:" + serviceId);
				return false;
			} else if (CommonsConst.BATCH_STATUS_2.equals(tblBatchHandleMngWithBLOBs.getBatchStatus())) {
				logger.error("校验批量处理管理表定时任务--该任务已报错，请及时查看--batchId:" + batchId + "--serviceId:" + serviceId);
				return false;
			}
			
			// 批量状态 0-等待中，1-开始，2-报错，3-成功
			if (!CommonsConst.BATCH_STATUS_0.equals(tblBatchHandleMngWithBLOBs.getBatchStatus())) {
				logger.error("校验批量处理管理表定时任务--该任务状态不正确，请确认--batchId:" + batchId + "--serviceId:" + serviceId);
				return false;
			}
		} else if (CommonsConst.BATCH_DISP_MODE_1.equals(tblBatchHandleMngWithBLOBs.getBatchDispMode())) {
			logger.warn("校验批量处理管理表定时任务--该任务由外部调用");
			return false;
		} else {
			// 批量状态 0-等待中，1-开始，2-报错，3-成功
			if (CommonsConst.BATCH_STATUS_3.equals(tblBatchHandleMngWithBLOBs.getBatchStatus())) {
				String curDate = tblBatchHandleMngWithBLOBs.getExeDate();
				String curDate0 = super.getCompareDate(curDate, "yyyyMMdd", 4, true, 1);
				if (!this.checkBatchCondit(curDate0, tblBatchHandleMngWithBLOBs.getBatchType(), tblBatchHandleMngWithBLOBs.getBatchCondit())) {
					return false;
				}
				tblBatchHandleMngWithBLOBs.setExeDate(curDate0);
				this.downOneDayBatchHandle(tblBatchHandleMngWithBLOBs);
			} else if (CommonsConst.BATCH_STATUS_1.equals(tblBatchHandleMngWithBLOBs.getBatchStatus())) {
				logger.warn("校验批量处理管理表定时任务--该任务正在处理--batchId:" + batchId + "--serviceId:" + serviceId);
				return false;
			} else if (CommonsConst.BATCH_STATUS_2.equals(tblBatchHandleMngWithBLOBs.getBatchStatus())) {
				logger.error("校验批量处理管理表定时任务--该任务已报错，请及时查看--batchId:" + batchId + "--serviceId:" + serviceId);
				return false;
			}
			
			// 批量状态 0-等待中，1-开始，2-报错，3-成功
			if (!CommonsConst.BATCH_STATUS_0.equals(tblBatchHandleMngWithBLOBs.getBatchStatus())) {
				logger.error("校验批量处理管理表定时任务--该任务状态不正确，请确认--batchId:" + batchId + "--serviceId:" + serviceId);
				return false;
			}
			
			// 判断是否依赖上级任务
			if (super.isNotEmpty(tblBatchHandleMngWithBLOBs.getUpBatchId()) && super.isNotEmpty(tblBatchHandleMngWithBLOBs.getUpServiceId())) {
				TblBatchHandleMng tblBatchHandleMngUp = this.getBatchHandleMng(tblBatchHandleMngWithBLOBs.getUpBatchId(), tblBatchHandleMngWithBLOBs.getUpServiceId());
				if (tblBatchHandleMngUp == null) {
					logger.error("校验批量处理管理表定时任务--未发现上级任务，请确认--batchId:" + tblBatchHandleMngWithBLOBs.getUpBatchId() + "--serviceId:" + tblBatchHandleMngWithBLOBs.getUpServiceId());
					return false;
				}
				if (tblBatchHandleMngUp.getExeDate().equals(tblBatchHandleMngWithBLOBs.getExeDate())) {
					if (!CommonsConst.BATCH_STATUS_3.equals(tblBatchHandleMngUp.getBatchStatus())) {
						logger.warn("校验批量处理管理表定时任务--上级任务未执行完，请稍后再试--batchId:" + tblBatchHandleMngWithBLOBs.getUpBatchId() + "--serviceId:" + tblBatchHandleMngWithBLOBs.getUpServiceId());
						return false;
					}
				} else {
					if (super.compareDate(tblBatchHandleMngUp.getExeDate(), tblBatchHandleMngWithBLOBs.getExeDate(), "yyyyMMdd") < 0) {
						logger.error("校验批量处理管理表定时任务--任务异常，请确认--batchId:" + tblBatchHandleMngWithBLOBs.getUpBatchId() + "--serviceId:" + tblBatchHandleMngWithBLOBs.getUpServiceId());
						return false;
					}
				}
			}
			
		}

    	logger.info("校验批量处理管理表定时任务结束");
		return true;
    }
    
    /**
     * @批量处理结束-成功
     * @param tblBatchHandleMngWithBLOBs
     * @param batchParam 批量参数Json-Map格式(传入key-value)
     * @throws Exception
     */
    protected void batchHandleEndSuccess(TblBatchHandleMngWithBLOBs tblBatchHandleMngWithBLOBs, String... batchParamN) throws Exception {
    	logger.info("批量处理结束-成功--batchId:" + tblBatchHandleMngWithBLOBs.getBatchId() + "--serviceId:" + tblBatchHandleMngWithBLOBs.getServiceId() + "--batchParam:" + batchParamN);
    	if (batchParamN != null && batchParamN.length > 0) {
    		String batchErrorLog = "";
    		if (batchParamN.length % 2 == 0) {
    			Map<String, Object> mpBatchParam = new HashMap<String, Object>();
    			for (int i = 0; i < batchParamN.length; i = i + 2) {
    				mpBatchParam.put(batchParamN[i], batchParamN[i + 1]);
    			}
        		// 批量参数Json-Map格式
        		tblBatchHandleMngWithBLOBs.setBatchParam(JsonUtil.mapToJson(mpBatchParam));
    			batchErrorLog = "批量执行成功";
    		} else {
				logger.warn("批量处理结束-成功--批量参数需要key和value成对出现--batchId:" + tblBatchHandleMngWithBLOBs.getBatchId() + "--serviceId:" + tblBatchHandleMngWithBLOBs.getServiceId());
    			batchErrorLog = "批量执行成功,警告：批量参数需要key和value成对出现，参数不正确";
    		}
    		// 批量错误日志
    		tblBatchHandleMngWithBLOBs.setBatchErrorLog(batchErrorLog);
    	}
		// 批量状态 0-等待中，1-开始，2-报错，3-成功
		tblBatchHandleMngWithBLOBs.setBatchStatus(CommonsConst.BATCH_STATUS_3);
		// 执行结束时间
		tblBatchHandleMngWithBLOBs.setExeEndDate(super.getDatetime());
		this.updateBatchHandleMng(tblBatchHandleMngWithBLOBs);
    }
    
    /**
     * @获取批量处理并开始任务
     * @param batchId
     * @param serviceId
     * @throws Exception
     */
    protected TblBatchHandleMngWithBLOBs getBatchHandleAndStartTask(String batchId, String serviceId) throws Exception {
    	logger.info("获取批量处理并开始任务--batchId:" + batchId + "--serviceId:" + serviceId);
    	TblBatchHandleMngWithBLOBs tblBatchHandleMngWithBLOBs = this.getBatchHandleMng(batchId, serviceId);
		// 批量状态 0-等待中，1-开始，2-报错，3-成功
		tblBatchHandleMngWithBLOBs.setBatchStatus(CommonsConst.BATCH_STATUS_1);
		// 执行开始时间
		tblBatchHandleMngWithBLOBs.setExeStartDate(super.getDatetime());
		this.updateBatchHandleMng(tblBatchHandleMngWithBLOBs);
		return tblBatchHandleMngWithBLOBs;
    }
    
    /**
     * @批量处理结束-失败
     * @param tblBatchHandleMngWithBLOBs
     * @param batchErrorLogN 批量错误日志
     * @throws Exception
     */
    protected void batchHandleEndFail(TblBatchHandleMngWithBLOBs tblBatchHandleMngWithBLOBs, String... batchErrorLogN) throws Exception {
    	logger.info("批量处理结束-失败--batchId:" + tblBatchHandleMngWithBLOBs.getBatchId() + "--serviceId:" + tblBatchHandleMngWithBLOBs.getServiceId() + "--batchErrorLogN:" + batchErrorLogN);

		StringBuilder sbBatchErrorLog = new StringBuilder("");
    	if (batchErrorLogN != null && batchErrorLogN.length > 0) {
			sbBatchErrorLog.append("系统错误，请查看相关ERROR日志文件");
			sbBatchErrorLog.append("\n");
			sbBatchErrorLog.append("执行日志ID：" + MDC.get("traceid"));
			for (String batchErrorLog : batchErrorLogN) {
				sbBatchErrorLog.append("\n");
				sbBatchErrorLog.append(batchErrorLog);
			}
    	} else {
			sbBatchErrorLog.append("业务错误，请查看相关业务日志");
			sbBatchErrorLog.append("\n");
			sbBatchErrorLog.append("执行日志ID：" + MDC.get("traceid"));
    	}
		// 批量错误日志
		tblBatchHandleMngWithBLOBs.setBatchErrorLog(sbBatchErrorLog.toString());
		// 批量状态 0-等待中，1-开始，2-报错，3-成功
		tblBatchHandleMngWithBLOBs.setBatchStatus(CommonsConst.BATCH_STATUS_2);
		// 执行结束时间
		tblBatchHandleMngWithBLOBs.setExeEndDate(super.getDatetime());
		this.updateBatchHandleMng(tblBatchHandleMngWithBLOBs);
    }
    
    /**
     * @下一日批量处理
     * @param tblBatchHandleMngWithBLOBs
     * @throws Exception
     */
    protected void downOneDayBatchHandle(TblBatchHandleMngWithBLOBs tblBatchHandleMngWithBLOBs) throws Exception {
    	logger.info("下一日批量处理--batchId:" + tblBatchHandleMngWithBLOBs.getBatchId() + "--serviceId:" + tblBatchHandleMngWithBLOBs.getServiceId() + "--batchStatus:" + CommonsConst.BATCH_STATUS_0);
		tblBatchHandleMngWithBLOBs.setBatchStatus(CommonsConst.BATCH_STATUS_0);
		// 执行开始时间
		tblBatchHandleMngWithBLOBs.setExeStartDate("");
		// 执行结束时间
		tblBatchHandleMngWithBLOBs.setExeEndDate("");
		this.updateBatchHandleMng(tblBatchHandleMngWithBLOBs);
    }
    
    /**
     * @获取批量处理管理表定时任务
     * @param batchId
     * @param serviceId
     * @throws Exception
     */
    protected TblBatchHandleMngWithBLOBs getBatchHandleMng(String batchId, String serviceId) throws Exception {
    	logger.info("获取批量处理管理表定时任务--batchId:" + batchId + "--serviceId:" + serviceId);
    	TblBatchHandleMngKey tblBatchHandleMngKey = new TblBatchHandleMngKey();
    	tblBatchHandleMngKey.setBatchId(batchId);
    	tblBatchHandleMngKey.setServiceId(serviceId);
    	return mshopDbaTaskBatchMngSelectInterface.selectByPrimaryKeyTblBatchHandleMngMapper(tblBatchHandleMngKey);
    }
    
    /**
     * @更新批量处理管理表定时任务
     * @param tblBatchHandleMngWithBLOBs
     * @throws Exception
     */
    protected void updateBatchHandleMng(TblBatchHandleMngWithBLOBs tblBatchHandleMngWithBLOBs) throws Exception {
    	logger.info("更新批量处理管理表定时任务--batchId:" + tblBatchHandleMngWithBLOBs.getBatchId()
    			+ "--serviceId:" + tblBatchHandleMngWithBLOBs.getServiceId() + "--batchStatus:" + tblBatchHandleMngWithBLOBs.getBatchStatus());
    	tblBatchHandleMngWithBLOBs.setRecUpdTs(super.getDatetime());
    	tblBatchHandleMngWithBLOBs.setRecUpdUsrId("task-mng");
    	mshopDbaTaskBatchMngTransInterface.updateByPrimaryKeySelectiveTblBatchHandleMngMapper(tblBatchHandleMngWithBLOBs);
    }
    
    /**
     * @校验批量条件
     * @param nextDate 下一日期
     * @param batchType 批量类型 0-备份 1-删除 2-统计 3-整理数据
     * @param batchCondit 批量条件
     * @throws Exception
     */
    protected boolean checkBatchCondit(String nextDate, String batchType, String batchCondit) throws Exception {
    	logger.info("校验批量条件--nextDate:" + nextDate + "--batchType:" + batchType + "--batchCondit:" + batchCondit);
    	String curDate = "";
    	if (CommonsConst.BATCH_TYPE_0.equals(batchType) || CommonsConst.BATCH_TYPE_1.equals(batchType) || CommonsConst.BATCH_TYPE_2.equals(batchType)) {
    		curDate = super.getCompareDate(super.getDate(), "yyyyMMdd", 4, false, Integer.valueOf(batchCondit));
    	} else {
    		curDate = super.getCompareDate(super.getDate(), "yyyyMMdd", 4, false, Integer.valueOf(batchCondit));
    	}
		if (super.compareDate(nextDate, curDate, "yyyyMMdd") > 0) {
			logger.warn("校验批量条件--当前执行日期：" + nextDate + "--允许执行日期：" + curDate + "--日期节点未到，等待中");
			return false;
		}
		return true;
    }
    
}
