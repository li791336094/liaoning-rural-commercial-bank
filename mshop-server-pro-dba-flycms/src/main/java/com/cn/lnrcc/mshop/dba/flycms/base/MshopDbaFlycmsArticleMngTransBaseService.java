package com.cn.lnrcc.mshop.dba.flycms.base;

import org.apache.dubbo.config.annotation.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import com.cn.lnrcc.mshop.bean.flycms.FlyArticle;
import com.cn.lnrcc.mshop.bean.flycms.FlyArticleCategory;
import com.cn.lnrcc.mshop.bean.flycms.FlyArticleColumn;
import com.cn.lnrcc.mshop.bean.flycms.FlyArticleKey;
import com.cn.lnrcc.mshop.bean.flycms.FlyArticleWithBLOBs;
import com.cn.lnrcc.mshop.dba.flycms.MshopDbaFlycmsCommonService;
import com.cn.lnrcc.mshop.mapper.flycms.*;
import java.math.BigDecimal;
import java.util.List;

/**
 * @金信微金融数据层文章资讯文章管理事务基础业务层
 * @author 包洪利
 */
@Service(interfaceClass = MshopDbaFlycmsArticleMngTransBaseInterface.class, timeout = 120000)
@Component
@Transactional
public class MshopDbaFlycmsArticleMngTransBaseService extends MshopDbaFlycmsCommonService implements MshopDbaFlycmsArticleMngTransBaseInterface {

    private final static Logger logger = LoggerFactory.getLogger(MshopDbaFlycmsArticleMngTransBaseService.class);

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
     * @文章栏目关系表-基础删除
     * @param id 主键
     * @return int 文章栏目关系表--删除条数
     * @throws Exception
     */
    public int deleteByPrimaryKeyFlyArticleColumnMapper(BigDecimal id) throws Exception {

        return flyArticleColumnMapper.deleteByPrimaryKey(id);
    }

    /**
     * @文章栏目关系表-基础插入
     * @param flyArticleColumn 文章栏目关系表-文章栏目关系表
     * @return int 文章栏目关系表--插入条数
     * @throws Exception
     */
    public int insertFlyArticleColumnMapper(FlyArticleColumn flyArticleColumn) throws Exception {

        return flyArticleColumnMapper.insert(flyArticleColumn);
    }

    /**
     * @文章栏目关系表-基础插入-null不更新
     * @param flyArticleColumn 文章栏目关系表-文章栏目关系表
     * @return int 文章栏目关系表--插入条数
     * @throws Exception
     */
    public int insertSelectiveFlyArticleColumnMapper(FlyArticleColumn flyArticleColumn) throws Exception {

        return flyArticleColumnMapper.insertSelective(flyArticleColumn);
    }

    /**
     * @文章栏目关系表-基础插入批量
     * @param lstFlyArticleColumn 文章栏目关系表-文章栏目关系表
     * @return int 文章栏目关系表--插入条数
     * @throws Exception
     */
    public int insertBatchFlyArticleColumnMapper(List<FlyArticleColumn> lstFlyArticleColumn) throws Exception {

        return flyArticleColumnMapper.insertBatch(lstFlyArticleColumn);
    }

    /**
     * @文章栏目关系表-基础更新-null不更新
     * @param flyArticleColumn 文章栏目关系表-文章栏目关系表
     * @return int 文章栏目关系表--更新条数
     * @throws Exception
     */
    public int updateByPrimaryKeySelectiveFlyArticleColumnMapper(FlyArticleColumn flyArticleColumn) throws Exception {

        return flyArticleColumnMapper.updateByPrimaryKeySelective(flyArticleColumn);
    }

    /**
     * @文章栏目关系表-基础更新
     * @param flyArticleColumn 文章栏目关系表-文章栏目关系表
     * @return int 文章栏目关系表--更新条数
     * @throws Exception
     */
    public int updateByPrimaryKeyFlyArticleColumnMapper(FlyArticleColumn flyArticleColumn) throws Exception {

        return flyArticleColumnMapper.updateByPrimaryKey(flyArticleColumn);
    }

    /**
     * @文章表-基础删除
     * @param flyArticleKey 文章表--主键实体
     * @return int 文章表--删除条数
     * @throws Exception
     */
    public int deleteByPrimaryKeyFlyArticleMapper(FlyArticleKey flyArticleKey) throws Exception {

        return flyArticleMapper.deleteByPrimaryKey(flyArticleKey);
    }

    /**
     * @文章表-基础插入
     * @param flyArticleWithBLOBs 文章表-数据块实体
     * @return int 文章表--插入条数
     * @throws Exception
     */
    public int insertFlyArticleMapper(FlyArticleWithBLOBs flyArticleWithBLOBs) throws Exception {

        return flyArticleMapper.insert(flyArticleWithBLOBs);
    }

    /**
     * @文章表-基础插入-null不更新
     * @param flyArticleWithBLOBs 文章表-数据块实体
     * @return int 文章表--插入条数
     * @throws Exception
     */
    public int insertSelectiveFlyArticleMapper(FlyArticleWithBLOBs flyArticleWithBLOBs) throws Exception {

        return flyArticleMapper.insertSelective(flyArticleWithBLOBs);
    }

    /**
     * @文章表-基础插入批量
     * @param lstFlyArticleWithBLOBs 文章表-数据块实体
     * @return int 文章表--插入条数
     * @throws Exception
     */
    public int insertBatchFlyArticleMapper(List<FlyArticleWithBLOBs> lstFlyArticleWithBLOBs) throws Exception {

        return flyArticleMapper.insertBatch(lstFlyArticleWithBLOBs);
    }

    /**
     * @文章表-基础更新-数据块实体-null不更新
     * @param flyArticleWithBLOBs 文章表-数据块实体
     * @return int 文章表--更新条数
     * @throws Exception
     */
    public int updateByPrimaryKeySelectiveFlyArticleMapper(FlyArticleWithBLOBs flyArticleWithBLOBs) throws Exception {

        return flyArticleMapper.updateByPrimaryKeySelective(flyArticleWithBLOBs);
    }

    /**
     * @文章表-基础更新-数据块实体
     * @param flyArticleWithBLOBs 文章表-数据块实体
     * @return int 文章表--更新条数
     * @throws Exception
     */
    public int updateByPrimaryKeyWithBLOBsFlyArticleMapper(FlyArticleWithBLOBs flyArticleWithBLOBs) throws Exception {

        return flyArticleMapper.updateByPrimaryKeyWithBLOBs(flyArticleWithBLOBs);
    }

    /**
     * @文章表-基础更新
     * @param flyArticle 文章表-文章表
     * @return int 文章表--更新条数
     * @throws Exception
     */
    public int updateByPrimaryKeyFlyArticleMapper(FlyArticle flyArticle) throws Exception {

        return flyArticleMapper.updateByPrimaryKey(flyArticle);
    }

    /**
     * @文章栏目表-基础删除
     * @param id 栏目ID
     * @return int 文章栏目表--删除条数
     * @throws Exception
     */
    public int deleteByPrimaryKeyFlyArticleCategoryMapper(BigDecimal id) throws Exception {

        return flyArticleCategoryMapper.deleteByPrimaryKey(id);
    }

    /**
     * @文章栏目表-基础插入
     * @param flyArticleCategory 文章栏目表-文章栏目表
     * @return int 文章栏目表--插入条数
     * @throws Exception
     */
    public int insertFlyArticleCategoryMapper(FlyArticleCategory flyArticleCategory) throws Exception {

        return flyArticleCategoryMapper.insert(flyArticleCategory);
    }

    /**
     * @文章栏目表-基础插入-null不更新
     * @param flyArticleCategory 文章栏目表-文章栏目表
     * @return int 文章栏目表--插入条数
     * @throws Exception
     */
    public int insertSelectiveFlyArticleCategoryMapper(FlyArticleCategory flyArticleCategory) throws Exception {

        return flyArticleCategoryMapper.insertSelective(flyArticleCategory);
    }

    /**
     * @文章栏目表-基础插入批量
     * @param lstFlyArticleCategory 文章栏目表-文章栏目表
     * @return int 文章栏目表--插入条数
     * @throws Exception
     */
    public int insertBatchFlyArticleCategoryMapper(List<FlyArticleCategory> lstFlyArticleCategory) throws Exception {

        return flyArticleCategoryMapper.insertBatch(lstFlyArticleCategory);
    }

    /**
     * @文章栏目表-基础更新-null不更新
     * @param flyArticleCategory 文章栏目表-文章栏目表
     * @return int 文章栏目表--更新条数
     * @throws Exception
     */
    public int updateByPrimaryKeySelectiveFlyArticleCategoryMapper(FlyArticleCategory flyArticleCategory) throws Exception {

        return flyArticleCategoryMapper.updateByPrimaryKeySelective(flyArticleCategory);
    }

    /**
     * @文章栏目表-基础更新
     * @param flyArticleCategory 文章栏目表-文章栏目表
     * @return int 文章栏目表--更新条数
     * @throws Exception
     */
    public int updateByPrimaryKeyFlyArticleCategoryMapper(FlyArticleCategory flyArticleCategory) throws Exception {

        return flyArticleCategoryMapper.updateByPrimaryKey(flyArticleCategory);
    }

}
