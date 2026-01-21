package com.cn.lnrcc.mshop.mapper.flycms;

import java.util.List;
import java.math.BigDecimal;
import com.cn.lnrcc.mshop.bean.flycms.FlyArticleCategory;

/**
 * @数据层--文章栏目表--中间件
 * @author 包洪利
 * @version 1.0.0 包洪利 2022-10-08 初始版本
 */
public interface FlyArticleCategoryMapper {

    /**
     * @文章栏目表-基础查询
     * @param id 栏目ID
     * @return FlyArticleCategory 文章栏目表
     */
    FlyArticleCategory selectByPrimaryKey(BigDecimal id);

    /**
     * @文章栏目表-基础删除
     * @param id 栏目ID
     * @return int 文章栏目表--删除条数
     */
    int deleteByPrimaryKey(BigDecimal id);

    /**
     * @文章栏目表-基础插入
     * @param flyArticleCategory 文章栏目表-文章栏目表
     * @return int 文章栏目表--插入条数
     */
    int insert(FlyArticleCategory flyArticleCategory);

    /**
     * @文章栏目表-基础插入-null不更新
     * @param flyArticleCategory 文章栏目表-文章栏目表
     * @return int 文章栏目表--插入条数
     */
    int insertSelective(FlyArticleCategory flyArticleCategory);

    /**
     * @文章栏目表-基础插入批量
     * @param lstFlyArticleCategory 文章栏目表-文章栏目表
     * @return int 文章栏目表--插入条数
     */
    int insertBatch(List<FlyArticleCategory> lstFlyArticleCategory);

    /**
     * @文章栏目表-基础更新-null不更新
     * @param flyArticleCategory 文章栏目表-文章栏目表
     * @return int 文章栏目表--更新条数
     */
    int updateByPrimaryKeySelective(FlyArticleCategory flyArticleCategory);

    /**
     * @文章栏目表-基础更新
     * @param flyArticleCategory 文章栏目表-文章栏目表
     * @return int 文章栏目表--更新条数
     */
    int updateByPrimaryKey(FlyArticleCategory flyArticleCategory);
}