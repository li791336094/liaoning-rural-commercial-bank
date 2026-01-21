package com.cn.lnrcc.mshop.dba.flycms.base;

import org.apache.dubbo.config.annotation.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.cn.lnrcc.mshop.bean.flycms.FlyArticleCategory;
import com.cn.lnrcc.mshop.bean.flycms.FlyArticleColumn;
import com.cn.lnrcc.mshop.bean.flycms.FlyArticleKey;
import com.cn.lnrcc.mshop.bean.flycms.FlyArticleWithBLOBs;
import com.cn.lnrcc.mshop.dba.flycms.MshopDbaFlycmsCommonService;
import com.cn.lnrcc.mshop.mapper.flycms.*;
import java.math.BigDecimal;

/**
 * @金信微金融数据层文章资讯文章管理基础业务层
 * @author 包洪利
 */
@Service(interfaceClass = MshopDbaFlycmsArticleMngSelectBaseInterface.class, timeout = 120000)
@Component
public class MshopDbaFlycmsArticleMngSelectBaseService extends MshopDbaFlycmsCommonService implements MshopDbaFlycmsArticleMngSelectBaseInterface {

    private final static Logger logger = LoggerFactory.getLogger(MshopDbaFlycmsArticleMngSelectBaseService.class);

    /** 文章栏目关系表 */
    @Autowired
    protected FlyArticleColumnMapper flyArticleColumnMapper;

    /** 文章表 */
    @Autowired
    protected FlyArticleMapper flyArticleMapper;

    /** 文章栏目表 */
    @Autowired
    protected FlyArticleCategoryMapper flyArticleCategoryMapper;

    /**
     * @文章栏目关系表-基础查询
     * @param id 主键
     * @return FlyArticleColumn 文章栏目关系表
     * @throws Exception
     */
    public FlyArticleColumn selectByPrimaryKeyFlyArticleColumnMapper(BigDecimal id) throws Exception {

        return flyArticleColumnMapper.selectByPrimaryKey(id);
    }

    /**
     * @文章表-基础查询
     * @param flyArticleKey 文章表--主键实体
     * @return FlyArticleWithBLOBs 文章表--数据块实体
     * @throws Exception
     */
    public FlyArticleWithBLOBs selectByPrimaryKeyFlyArticleMapper(FlyArticleKey flyArticleKey) throws Exception {

        return flyArticleMapper.selectByPrimaryKey(flyArticleKey);
    }

    /**
     * @文章栏目表-基础查询
     * @param id 栏目ID
     * @return FlyArticleCategory 文章栏目表
     * @throws Exception
     */
    public FlyArticleCategory selectByPrimaryKeyFlyArticleCategoryMapper(BigDecimal id) throws Exception {

        return flyArticleCategoryMapper.selectByPrimaryKey(id);
    }

}
