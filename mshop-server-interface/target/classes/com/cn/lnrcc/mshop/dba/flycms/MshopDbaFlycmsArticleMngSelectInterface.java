package com.cn.lnrcc.mshop.dba.flycms;

import java.util.Map;

import com.cn.lnrcc.mshop.dba.flycms.base.*;

/**
 * @金信微金融数据层文章资讯文章管理接口
 * @author 包洪利
 */
public interface MshopDbaFlycmsArticleMngSelectInterface extends MshopDbaFlycmsArticleMngSelectBaseInterface {

//    /** 金信微金融数据层文章资讯文章管理接口 */
//    @Reference(timeout = 120000)
//    private MshopDbaFlycmsArticleMngSelectInterface mshopDbaFlycmsArticleMngSelectInterface;

	/**
	 * @获取文章信息
	 * @param mpParam
	 * @return
	 * @throws Exception
	 */
	public Map<String, Object> getArticleInfo(Map<String, Object> mpParam) throws Exception;

	/**
	 * @获取文章贵金属信息列表
	 * @param mpParam
	 * @return
	 * @throws Exception
	 */
	public Map<String, Object> getArticleNmetalInfoList(Map<String, Object> mpParam) throws Exception;

}
