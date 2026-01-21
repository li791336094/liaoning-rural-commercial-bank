package com.cn.lnrcc.mshop.mapper.flycms;

import java.util.List;
import java.math.BigDecimal;
import com.cn.lnrcc.mshop.bean.flycms.FlyArticleColumn;

/**
 * @数据层--文章栏目关系表--中间件
 * @author 包洪利
 * @version 1.0.0 包洪利 2022-10-08 初始版本
 */
public interface FlyArticleColumnMapper {

    /**
     * @文章栏目关系表-基础查询
     * @param id 主键
     * @return FlyArticleColumn 文章栏目关系表
     */
    FlyArticleColumn selectByPrimaryKey(BigDecimal id);

    /**
     * @文章栏目关系表-基础删除
     * @param id 主键
     * @return int 文章栏目关系表--删除条数
     */
    int deleteByPrimaryKey(BigDecimal id);

    /**
     * @文章栏目关系表-基础插入
     * @param flyArticleColumn 文章栏目关系表-文章栏目关系表
     * @return int 文章栏目关系表--插入条数
     */
    int insert(FlyArticleColumn flyArticleColumn);

    /**
     * @文章栏目关系表-基础插入-null不更新
     * @param flyArticleColumn 文章栏目关系表-文章栏目关系表
     * @return int 文章栏目关系表--插入条数
     */
    int insertSelective(FlyArticleColumn flyArticleColumn);

    /**
     * @文章栏目关系表-基础插入批量
     * @param lstFlyArticleColumn 文章栏目关系表-文章栏目关系表
     * @return int 文章栏目关系表--插入条数
     */
    int insertBatch(List<FlyArticleColumn> lstFlyArticleColumn);

    /**
     * @文章栏目关系表-基础更新-null不更新
     * @param flyArticleColumn 文章栏目关系表-文章栏目关系表
     * @return int 文章栏目关系表--更新条数
     */
    int updateByPrimaryKeySelective(FlyArticleColumn flyArticleColumn);

    /**
     * @文章栏目关系表-基础更新
     * @param flyArticleColumn 文章栏目关系表-文章栏目关系表
     * @return int 文章栏目关系表--更新条数
     */
    int updateByPrimaryKey(FlyArticleColumn flyArticleColumn);
}