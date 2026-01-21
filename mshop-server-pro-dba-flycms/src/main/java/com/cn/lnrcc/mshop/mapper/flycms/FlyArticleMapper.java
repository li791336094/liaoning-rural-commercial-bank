package com.cn.lnrcc.mshop.mapper.flycms;

import java.util.List;
import java.util.Map;

import com.cn.lnrcc.mshop.bean.flycms.FlyArticleKey;
import com.cn.lnrcc.mshop.bean.flycms.FlyArticleWithBLOBs;
import com.cn.lnrcc.mshop.bean.flycms.FlyArticle;

/**
 * @数据层--文章表--中间件
 * @author 包洪利
 * @version 1.0.0 包洪利 2022-10-08 初始版本
 */
public interface FlyArticleMapper {

    /**
     * @文章表-基础查询
     * @param flyArticleKey 文章表--主键实体
     * @return FlyArticleWithBLOBs 文章表--数据块实体
     */
    FlyArticleWithBLOBs selectByPrimaryKey(FlyArticleKey flyArticleKey);

    /**
     * @文章表-基础删除
     * @param flyArticleKey 文章表--主键实体
     * @return int 文章表--删除条数
     */
    int deleteByPrimaryKey(FlyArticleKey flyArticleKey);

    /**
     * @文章表-基础插入
     * @param flyArticleWithBLOBs 文章表-数据块实体
     * @return int 文章表--插入条数
     */
    int insert(FlyArticleWithBLOBs flyArticleWithBLOBs);

    /**
     * @文章表-基础插入-null不更新
     * @param flyArticleWithBLOBs 文章表-数据块实体
     * @return int 文章表--插入条数
     */
    int insertSelective(FlyArticleWithBLOBs flyArticleWithBLOBs);

    /**
     * @文章表-基础插入批量
     * @param lstFlyArticleWithBLOBs 文章表-数据块实体
     * @return int 文章表--插入条数
     */
    int insertBatch(List<FlyArticleWithBLOBs> lstFlyArticleWithBLOBs);

    /**
     * @文章表-基础更新-数据块实体-null不更新
     * @param flyArticleWithBLOBs 文章表-数据块实体
     * @return int 文章表--更新条数
     */
    int updateByPrimaryKeySelective(FlyArticleWithBLOBs flyArticleWithBLOBs);

    /**
     * @文章表-基础更新-数据块实体
     * @param flyArticleWithBLOBs 文章表-数据块实体
     * @return int 文章表--更新条数
     */
    int updateByPrimaryKeyWithBLOBs(FlyArticleWithBLOBs flyArticleWithBLOBs);

    /**
     * @文章表-基础更新
     * @param flyArticle 文章表-文章表
     * @return int 文章表--更新条数
     */
    int updateByPrimaryKey(FlyArticle flyArticle);
    
    /**
     * @查询:文章表-根据法人和标签查询文章信息
     * @param queryMap 分组查询参数
     * @return list 分组查询结果
     */
    List<Map<String, Object>> selectArticleInfoByArtifOrgTag(Map<String, Object> queryMap);
    
    /**
     * @查询:文章表-根据法人和标签查询文章信息列表
     * @param queryMap 分组查询参数
     * @return list 分组查询结果
     */
    List<Map<String, Object>> selectArticleInfoListByArtifOrgTag(Map<String, Object> queryMap);
}