package com.cn.lnrcc.mshop.dba.flycms.base;

import com.cn.lnrcc.mshop.bean.flycms.FlyArticleCategory;
import com.cn.lnrcc.mshop.bean.flycms.FlyArticleColumn;
import com.cn.lnrcc.mshop.bean.flycms.FlyArticleKey;
import com.cn.lnrcc.mshop.bean.flycms.FlyArticleWithBLOBs;
import java.math.BigDecimal;

/**
 * @金信微金融数据层文章资讯文章管理基础接口
 * @author 包洪利
 */
public interface MshopDbaFlycmsArticleMngSelectBaseInterface {

    /**
     * @文章栏目关系表-基础查询
     * @param id 主键
     * @return FlyArticleColumn 文章栏目关系表
     * @throws Exception
     */
    public FlyArticleColumn selectByPrimaryKeyFlyArticleColumnMapper(BigDecimal id) throws Exception;

    /**
     * @文章表-基础查询
     * @param flyArticleKey 文章表--主键实体
     * @return FlyArticleWithBLOBs 文章表--数据块实体
     * @throws Exception
     */
    public FlyArticleWithBLOBs selectByPrimaryKeyFlyArticleMapper(FlyArticleKey flyArticleKey) throws Exception;

    /**
     * @文章栏目表-基础查询
     * @param id 栏目ID
     * @return FlyArticleCategory 文章栏目表
     * @throws Exception
     */
    public FlyArticleCategory selectByPrimaryKeyFlyArticleCategoryMapper(BigDecimal id) throws Exception;

}
