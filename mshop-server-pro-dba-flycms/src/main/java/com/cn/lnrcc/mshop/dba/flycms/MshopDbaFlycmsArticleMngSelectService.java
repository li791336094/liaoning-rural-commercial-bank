package com.cn.lnrcc.mshop.dba.flycms;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.dubbo.config.annotation.Reference;
import org.apache.dubbo.config.annotation.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import com.cn.lnrcc.mshop.config.DbaFlycmsConfig;
import com.cn.lnrcc.mshop.plug.redis.CacheInterface;
import com.cn.lnrcc.mshop.common.CommonsConst;
import com.cn.lnrcc.mshop.common.MessageConst;
import com.cn.lnrcc.mshop.config.DbaFlycmsConfig;
import com.cn.lnrcc.mshop.dba.flycms.base.*;

/**
 * @金信微金融数据层文章资讯文章管理业务层
 * @author 包洪利
 */
@Service(interfaceClass = MshopDbaFlycmsArticleMngSelectInterface.class, timeout = 120000)
@Component
public class MshopDbaFlycmsArticleMngSelectService extends MshopDbaFlycmsArticleMngSelectBaseService implements MshopDbaFlycmsArticleMngSelectInterface {

    private final static Logger logger = LoggerFactory.getLogger(MshopDbaFlycmsArticleMngSelectService.class);

    /** 数据层--mshop数据层文章资讯服务群配置 */
    @Autowired
    private DbaFlycmsConfig dbaFlycmsConfig;

    /** Redis缓存服务 */
    @Reference(timeout = 120000)
    private CacheInterface cacheInterface;

	/**
	 * @获取文章信息
	 * @param mpParam
	 * @return
	 * @throws Exception
	 */
	public Map<String, Object> getArticleInfo(Map<String, Object> mpParam) throws Exception {

        logger.info("获取文章信息业务开始--" + mpParam.toString());
		Map<String, Object> mpResp = new HashMap<String, Object>();

		// 商户号
		String mchntNo = (String) mpParam.get("mchntNo");
		// 客户唯一标识
		String custTokenId = (String) mpParam.get("custTokenId");
		// 业务场景 0-首页 1-客户经理首页 2-其他
		String serviceScene = (String) mpParam.get("serviceScene");
		// 机构号
		String branchId = (String) mpParam.get("branchId");
		// 客户经理编号
		String managerId = (String) mpParam.get("managerId");
		// 资源类型 10-文章 11-贵金属
		String recomResType = (String) mpParam.get("recomResType");
		// 页号
		String pageNo = (String) mpParam.get("pageNo");
		// 页件数
		String pageSize = (String) mpParam.get("pageSize");
			
		Map<String, Object> queryMap = new HashMap<String, Object>();
		queryMap.put("branchId", branchId);
		queryMap.put("recomResType", recomResType);
		if ("0".equals(serviceScene)) {
			queryMap.put("startRow", 0);
			if ("10".equals(recomResType)) {
				queryMap.put("pageSize", dbaFlycmsConfig.getHomepInformCount());
			} else {
				queryMap.put("pageSize", dbaFlycmsConfig.getHomepNmetalCount());
			}
		} else if ("1".equals(serviceScene)) {
			queryMap.put("startRow", 0);
			if ("10".equals(recomResType)) {
				queryMap.put("pageSize", dbaFlycmsConfig.getCustMngHomepInformCount());
			} else {
				queryMap.put("pageSize", dbaFlycmsConfig.getCustMngHomepNmetalCount());
			}
		} else {
			int pageNo0 = 0;
			int pageSize0 = 10;
			if (super.isNotEmpty(pageNo)) {
				pageNo0 = Integer.valueOf(pageNo);
			}
			if (super.isNotEmpty(pageSize)) {
				pageSize0 = Integer.valueOf(pageSize);
			}
			queryMap.put("startRow", super.beginRow(pageNo0, pageSize0));
			queryMap.put("pageSize", pageSize0);
		}
		List<Map<String, Object>> lstArticleInfo = super.flyArticleMapper.selectArticleInfoByArtifOrgTag(queryMap);
		// 法人查询结果为空时默认使用省社
		if (lstArticleInfo == null || lstArticleInfo.size() == 0) {
			queryMap.put("branchId", "0000");
			lstArticleInfo = super.flyArticleMapper.selectArticleInfoByArtifOrgTag(queryMap);
		}
		
        // 文章列表
        mpResp.put("articleList", lstArticleInfo);
        // 返回状态码
        mpResp.put("errorCode", MessageConst.RETURN_CODE_0);
        // 业务状态码
        mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000000001);
        logger.info("获取文章信息业务结束");
        return mpResp;
	}

	/**
	 * @获取文章贵金属信息列表
	 * @param mpParam
	 * @return
	 * @throws Exception
	 */
	public Map<String, Object> getArticleNmetalInfoList(Map<String, Object> mpParam) throws Exception {

        logger.info("获取文章贵金属信息列表业务开始--" + mpParam.toString());
		Map<String, Object> mpResp = new HashMap<String, Object>();

		// 商户号
		String mchntNo = (String) mpParam.get("mchntNo");
		// 客户唯一标识
		String custTokenId = (String) mpParam.get("custTokenId");
		// 机构号
		String branchId = (String) mpParam.get("branchId");
		// 资源类型 10-文章 11-贵金属
		String recomResType = (String) mpParam.get("recomResType");
			
		Map<String, Object> queryMap = new HashMap<String, Object>();
		queryMap.put("branchId", branchId);
		queryMap.put("recomResType", recomResType);
		List<Map<String, Object>> lstArticleInfo = super.flyArticleMapper.selectArticleInfoListByArtifOrgTag(queryMap);
		// 法人查询结果为空时默认使用省社
		if (lstArticleInfo == null || lstArticleInfo.size() == 0) {
			queryMap.put("branchId", "0000");
			lstArticleInfo = super.flyArticleMapper.selectArticleInfoListByArtifOrgTag(queryMap);
		}
		
        // 文章列表
        mpResp.put("articleList", lstArticleInfo);
        // 返回状态码
        mpResp.put("errorCode", MessageConst.RETURN_CODE_0);
        // 业务状态码
        mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000000001);
        logger.info("获取文章贵金属信息列表业务结束");
        return mpResp;
	}
}
