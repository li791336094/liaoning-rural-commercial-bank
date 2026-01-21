package com.cn.lnrcc.mshop.dba.flycms.base;

import com.cn.lnrcc.mshop.bean.flycms.FlyArticle;
import com.cn.lnrcc.mshop.bean.flycms.FlyArticleCategory;
import com.cn.lnrcc.mshop.bean.flycms.FlyArticleColumn;
import com.cn.lnrcc.mshop.bean.flycms.FlyArticleKey;
import com.cn.lnrcc.mshop.bean.flycms.FlyArticleWithBLOBs;
import java.math.BigDecimal;
import java.util.List;

/**
 * @金信微金融数据层文章资讯文章管理事务基础接口
 * @author 包洪利
 */
public interface MshopDbaFlycmsArticleMngTransBaseInterface {

    /**
     * @文章栏目关系表-基础删除
     * @param id 主键
     * @return int 文章栏目关系表--删除条数
     * @throws Exception
     */
    public int deleteByPrimaryKeyFlyArticleColumnMapper(BigDecimal id) throws Exception;

    /**
     * @文章栏目关系表-基础插入
     * @param flyArticleColumn 文章栏目关系表-文章栏目关系表
     * @return int 文章栏目关系表--插入条数
     * @throws Exception
     */
    public int insertFlyArticleColumnMapper(FlyArticleColumn flyArticleColumn) throws Exception;

    /**
     * @文章栏目关系表-基础插入-null不更新
     * @param flyArticleColumn 文章栏目关系表-文章栏目关系表
     * @return int 文章栏目关系表--插入条数
     * @throws Exception
     */
    public int insertSelectiveFlyArticleColumnMapper(FlyArticleColumn flyArticleColumn) throws Exception;

    /**
     * @文章栏目关系表-基础插入批量
     * @param lstFlyArticleColumn 文章栏目关系表-文章栏目关系表
     * @return int 文章栏目关系表--插入条数
     * @throws Exception
     */
    public int insertBatchFlyArticleColumnMapper(List<FlyArticleColumn> lstFlyArticleColumn) throws Exception;

    /**
     * @文章栏目关系表-基础更新-null不更新
     * @param flyArticleColumn 文章栏目关系表-文章栏目关系表
     * @return int 文章栏目关系表--更新条数
     * @throws Exception
     */
    public int updateByPrimaryKeySelectiveFlyArticleColumnMapper(FlyArticleColumn flyArticleColumn) throws Exception;

    /**
     * @文章栏目关系表-基础更新
     * @param flyArticleColumn 文章栏目关系表-文章栏目关系表
     * @return int 文章栏目关系表--更新条数
     * @throws Exception
     */
    public int updateByPrimaryKeyFlyArticleColumnMapper(FlyArticleColumn flyArticleColumn) throws Exception;

    /**
     * @文章表-基础删除
     * @param flyArticleKey 文章表--主键实体
     * @return int 文章表--删除条数
     * @throws Exception
     */
    public int deleteByPrimaryKeyFlyArticleMapper(FlyArticleKey flyArticleKey) throws Exception;

    /**
     * @文章表-基础插入
     * @param flyArticleWithBLOBs 文章表-数据块实体
     * @return int 文章表--插入条数
     * @throws Exception
     */
    public int insertFlyArticleMapper(FlyArticleWithBLOBs flyArticleWithBLOBs) throws Exception;

    /**
     * @文章表-基础插入-null不更新
     * @param flyArticleWithBLOBs 文章表-数据块实体
     * @return int 文章表--插入条数
     * @throws Exception
     */
    public int insertSelectiveFlyArticleMapper(FlyArticleWithBLOBs flyArticleWithBLOBs) throws Exception;

    /**
     * @文章表-基础插入批量
     * @param lstFlyArticleWithBLOBs 文章表-数据块实体
     * @return int 文章表--插入条数
     * @throws Exception
     */
    public int insertBatchFlyArticleMapper(List<FlyArticleWithBLOBs> lstFlyArticleWithBLOBs) throws Exception;

    /**
     * @文章表-基础更新-数据块实体-null不更新
     * @param flyArticleWithBLOBs 文章表-数据块实体
     * @return int 文章表--更新条数
     * @throws Exception
     */
    public int updateByPrimaryKeySelectiveFlyArticleMapper(FlyArticleWithBLOBs flyArticleWithBLOBs) throws Exception;

    /**
     * @文章表-基础更新-数据块实体
     * @param flyArticleWithBLOBs 文章表-数据块实体
     * @return int 文章表--更新条数
     * @throws Exception
     */
    public int updateByPrimaryKeyWithBLOBsFlyArticleMapper(FlyArticleWithBLOBs flyArticleWithBLOBs) throws Exception;

    /**
     * @文章表-基础更新
     * @param flyArticle 文章表-文章表
     * @return int 文章表--更新条数
     * @throws Exception
     */
    public int updateByPrimaryKeyFlyArticleMapper(FlyArticle flyArticle) throws Exception;

    /**
     * @文章栏目表-基础删除
     * @param id 栏目ID
     * @return int 文章栏目表--删除条数
     * @throws Exception
     */
    public int deleteByPrimaryKeyFlyArticleCategoryMapper(BigDecimal id) throws Exception;

    /**
     * @文章栏目表-基础插入
     * @param flyArticleCategory 文章栏目表-文章栏目表
     * @return int 文章栏目表--插入条数
     * @throws Exception
     */
    public int insertFlyArticleCategoryMapper(FlyArticleCategory flyArticleCategory) throws Exception;

    /**
     * @文章栏目表-基础插入-null不更新
     * @param flyArticleCategory 文章栏目表-文章栏目表
     * @return int 文章栏目表--插入条数
     * @throws Exception
     */
    public int insertSelectiveFlyArticleCategoryMapper(FlyArticleCategory flyArticleCategory) throws Exception;

    /**
     * @文章栏目表-基础插入批量
     * @param lstFlyArticleCategory 文章栏目表-文章栏目表
     * @return int 文章栏目表--插入条数
     * @throws Exception
     */
    public int insertBatchFlyArticleCategoryMapper(List<FlyArticleCategory> lstFlyArticleCategory) throws Exception;

    /**
     * @文章栏目表-基础更新-null不更新
     * @param flyArticleCategory 文章栏目表-文章栏目表
     * @return int 文章栏目表--更新条数
     * @throws Exception
     */
    public int updateByPrimaryKeySelectiveFlyArticleCategoryMapper(FlyArticleCategory flyArticleCategory) throws Exception;

    /**
     * @文章栏目表-基础更新
     * @param flyArticleCategory 文章栏目表-文章栏目表
     * @return int 文章栏目表--更新条数
     * @throws Exception
     */
    public int updateByPrimaryKeyFlyArticleCategoryMapper(FlyArticleCategory flyArticleCategory) throws Exception;

}
