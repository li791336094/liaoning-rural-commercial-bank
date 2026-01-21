package com.cn.lnrcc.mshop.dba.task;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.dubbo.config.annotation.Reference;
import org.apache.dubbo.config.annotation.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import com.cn.lnrcc.mshop.config.DbaTaskConfig;
import com.cn.lnrcc.mshop.plug.redis.CacheInterface;

import com.cn.lnrcc.mshop.dba.task.base.*;

/**
 * @金信微金融数据层任务批量管理业务层
 * @author 包洪利
 */
@Service(interfaceClass = MshopDbaTaskBatchMngSelectInterface.class, timeout = 120000)
@Component
public class MshopDbaTaskBatchMngSelectService extends MshopDbaTaskBatchMngSelectBaseService implements MshopDbaTaskBatchMngSelectInterface {

    private final static Logger logger = LoggerFactory.getLogger(MshopDbaTaskBatchMngSelectService.class);

    /** 数据层--mshop数据层任务服务群配置 */
    @Autowired
    private DbaTaskConfig dbaTaskConfig;

    /** Redis缓存服务 */
    @Reference(timeout = 120000)
    private CacheInterface cacheInterface;

    /**
     * @获取批量处理表达式信息列表
     * @param 批量生效 0-生效、1-失效
     * @param 批量调度模式 0-定时任务（或空） 1-外部调用
     * @return mpResp 批量处理表达式信息列表
     */
	public Map<String, Object> getBatchHandleExpresInfoList() throws Exception {
		logger.info("获取批量处理表达式信息列表业务开始--批量生效:0-生效--批量调度模式:0-定时任务（或空）");
		Map<String, Object> mpResp = new HashMap<String, Object>();
		List<Map<String, Object>> lstBatchHandleExpresInfo = super.tblBatchHandleMngMapper.selectBatchHandleExpresInfo();
		if (lstBatchHandleExpresInfo != null && lstBatchHandleExpresInfo.size() > 0) {
			for (Map<String, Object> mpBatchHandleExpresInfo : lstBatchHandleExpresInfo) {
				String batchId = (String) mpBatchHandleExpresInfo.get("batchId");
				String serviceId = (String) mpBatchHandleExpresInfo.get("serviceId");
				String batchExeExpres = (String) mpBatchHandleExpresInfo.get("batchExeExpres");
				mpResp.put(serviceId, batchExeExpres);
			}
		}
		logger.info("获取批量处理表达式信息列表业务结束--" + mpResp.toString());
		return mpResp;
	}

}
