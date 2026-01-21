package com.cn.lnrcc.mshop.dba.task;

import java.util.Map;

import com.cn.lnrcc.mshop.dba.task.base.*;

/**
 * @金信微金融数据层任务批量管理接口
 * @author 包洪利
 */
public interface MshopDbaTaskBatchMngSelectInterface extends MshopDbaTaskBatchMngSelectBaseInterface {

//    /** 金信微金融数据层任务批量管理接口 */
//    @Reference(timeout = 120000)
//    private MshopDbaTaskBatchMngSelectInterface mshopDbaTaskBatchMngSelectInterface;

    /**
     * @获取批量处理表达式信息列表
     * @param 批量生效 0-生效、1-失效
     * @param 批量调度模式 0-定时任务（或空） 1-外部调用
     * @return mpResp 批量处理表达式信息列表
     */
	public Map<String, Object> getBatchHandleExpresInfoList() throws Exception;

}
