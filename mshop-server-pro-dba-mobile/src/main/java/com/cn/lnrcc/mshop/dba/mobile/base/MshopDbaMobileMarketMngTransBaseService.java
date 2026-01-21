package com.cn.lnrcc.mshop.dba.mobile.base;

import org.apache.dubbo.config.annotation.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import com.cn.lnrcc.mshop.bean.mobile.TblMarketClueMng;
import com.cn.lnrcc.mshop.bean.mobile.TblMarketClueMngWithBLOBs;
import com.cn.lnrcc.mshop.bean.mobile.TblMarketClueRule;
import com.cn.lnrcc.mshop.bean.mobile.TblMarketClueRuleKey;
import com.cn.lnrcc.mshop.bean.mobile.TblMarketClueRuleWithBLOBs;
import com.cn.lnrcc.mshop.bean.mobile.TblMarketClueTotal;
import com.cn.lnrcc.mshop.bean.mobile.TblMarketWechatPush;
import com.cn.lnrcc.mshop.bean.mobile.TblMarketWechatPushKey;
import com.cn.lnrcc.mshop.bean.mobile.TblMarketWechatPushTotal;
import com.cn.lnrcc.mshop.dba.mobile.MshopDbaMobileCommonService;
import com.cn.lnrcc.mshop.mapper.mobile.*;
import java.util.List;

/**
 * @金信微金融数据层手机端营销管理事务基础业务层
 * @author 包洪利
 */
@Service(interfaceClass = MshopDbaMobileMarketMngTransBaseInterface.class, timeout = 120000)
@Component
@Transactional
public class MshopDbaMobileMarketMngTransBaseService extends MshopDbaMobileCommonService implements MshopDbaMobileMarketMngTransBaseInterface {

    private final static Logger logger = LoggerFactory.getLogger(MshopDbaMobileMarketMngTransBaseService.class);

    /** 营销微信推送表 */
    @Autowired
    protected TblMarketWechatPushMapper tblMarketWechatPushMapper;

    /** 营销微信推送统计表 */
    @Autowired
    protected TblMarketWechatPushTotalMapper tblMarketWechatPushTotalMapper;

    /** 营销线索统计表 */
    @Autowired
    protected TblMarketClueTotalMapper tblMarketClueTotalMapper;

    /** 营销线索规则表 */
    @Autowired
    protected TblMarketClueRuleMapper tblMarketClueRuleMapper;

    /** 营销线索管理表 */
    @Autowired
    protected TblMarketClueMngMapper tblMarketClueMngMapper;

    /**
     * @营销微信推送表-基础删除
     * @param tblMarketWechatPushKey 营销微信推送表--主键实体
     * @return int 营销微信推送表--删除条数
     * @throws Exception
     */
    public int deleteByPrimaryKeyTblMarketWechatPushMapper(TblMarketWechatPushKey tblMarketWechatPushKey) throws Exception {

        return tblMarketWechatPushMapper.deleteByPrimaryKey(tblMarketWechatPushKey);
    }

    /**
     * @营销微信推送表-基础插入
     * @param tblMarketWechatPush 营销微信推送表-营销微信推送表
     * @return int 营销微信推送表--插入条数
     * @throws Exception
     */
    public int insertTblMarketWechatPushMapper(TblMarketWechatPush tblMarketWechatPush) throws Exception {

        return tblMarketWechatPushMapper.insert(tblMarketWechatPush);
    }

    /**
     * @营销微信推送表-基础插入-null不更新
     * @param tblMarketWechatPush 营销微信推送表-营销微信推送表
     * @return int 营销微信推送表--插入条数
     * @throws Exception
     */
    public int insertSelectiveTblMarketWechatPushMapper(TblMarketWechatPush tblMarketWechatPush) throws Exception {

        return tblMarketWechatPushMapper.insertSelective(tblMarketWechatPush);
    }

    /**
     * @营销微信推送表-基础插入批量
     * @param lstTblMarketWechatPush 营销微信推送表-营销微信推送表
     * @return int 营销微信推送表--插入条数
     * @throws Exception
     */
    public int insertBatchTblMarketWechatPushMapper(List<TblMarketWechatPush> lstTblMarketWechatPush) throws Exception {

        return tblMarketWechatPushMapper.insertBatch(lstTblMarketWechatPush);
    }

    /**
     * @营销微信推送表-基础更新-null不更新
     * @param tblMarketWechatPush 营销微信推送表-营销微信推送表
     * @return int 营销微信推送表--更新条数
     * @throws Exception
     */
    public int updateByPrimaryKeySelectiveTblMarketWechatPushMapper(TblMarketWechatPush tblMarketWechatPush) throws Exception {

        return tblMarketWechatPushMapper.updateByPrimaryKeySelective(tblMarketWechatPush);
    }

    /**
     * @营销微信推送表-基础更新
     * @param tblMarketWechatPush 营销微信推送表-营销微信推送表
     * @return int 营销微信推送表--更新条数
     * @throws Exception
     */
    public int updateByPrimaryKeyTblMarketWechatPushMapper(TblMarketWechatPush tblMarketWechatPush) throws Exception {

        return tblMarketWechatPushMapper.updateByPrimaryKey(tblMarketWechatPush);
    }

    /**
     * @营销微信推送统计表-基础删除
     * @param totalId 统计ID
     * @return int 营销微信推送统计表--删除条数
     * @throws Exception
     */
    public int deleteByPrimaryKeyTblMarketWechatPushTotalMapper(String totalId) throws Exception {

        return tblMarketWechatPushTotalMapper.deleteByPrimaryKey(totalId);
    }

    /**
     * @营销微信推送统计表-基础插入
     * @param tblMarketWechatPushTotal 营销微信推送统计表-营销微信推送统计表
     * @return int 营销微信推送统计表--插入条数
     * @throws Exception
     */
    public int insertTblMarketWechatPushTotalMapper(TblMarketWechatPushTotal tblMarketWechatPushTotal) throws Exception {

        return tblMarketWechatPushTotalMapper.insert(tblMarketWechatPushTotal);
    }

    /**
     * @营销微信推送统计表-基础插入-null不更新
     * @param tblMarketWechatPushTotal 营销微信推送统计表-营销微信推送统计表
     * @return int 营销微信推送统计表--插入条数
     * @throws Exception
     */
    public int insertSelectiveTblMarketWechatPushTotalMapper(TblMarketWechatPushTotal tblMarketWechatPushTotal) throws Exception {

        return tblMarketWechatPushTotalMapper.insertSelective(tblMarketWechatPushTotal);
    }

    /**
     * @营销微信推送统计表-基础插入批量
     * @param lstTblMarketWechatPushTotal 营销微信推送统计表-营销微信推送统计表
     * @return int 营销微信推送统计表--插入条数
     * @throws Exception
     */
    public int insertBatchTblMarketWechatPushTotalMapper(List<TblMarketWechatPushTotal> lstTblMarketWechatPushTotal) throws Exception {

        return tblMarketWechatPushTotalMapper.insertBatch(lstTblMarketWechatPushTotal);
    }

    /**
     * @营销微信推送统计表-基础更新-null不更新
     * @param tblMarketWechatPushTotal 营销微信推送统计表-营销微信推送统计表
     * @return int 营销微信推送统计表--更新条数
     * @throws Exception
     */
    public int updateByPrimaryKeySelectiveTblMarketWechatPushTotalMapper(TblMarketWechatPushTotal tblMarketWechatPushTotal) throws Exception {

        return tblMarketWechatPushTotalMapper.updateByPrimaryKeySelective(tblMarketWechatPushTotal);
    }

    /**
     * @营销微信推送统计表-基础更新
     * @param tblMarketWechatPushTotal 营销微信推送统计表-营销微信推送统计表
     * @return int 营销微信推送统计表--更新条数
     * @throws Exception
     */
    public int updateByPrimaryKeyTblMarketWechatPushTotalMapper(TblMarketWechatPushTotal tblMarketWechatPushTotal) throws Exception {

        return tblMarketWechatPushTotalMapper.updateByPrimaryKey(tblMarketWechatPushTotal);
    }

    /**
     * @营销线索统计表-基础删除
     * @param totalId 统计ID
     * @return int 营销线索统计表--删除条数
     * @throws Exception
     */
    public int deleteByPrimaryKeyTblMarketClueTotalMapper(String totalId) throws Exception {

        return tblMarketClueTotalMapper.deleteByPrimaryKey(totalId);
    }

    /**
     * @营销线索统计表-基础插入
     * @param tblMarketClueTotal 营销线索统计表-营销线索统计表
     * @return int 营销线索统计表--插入条数
     * @throws Exception
     */
    public int insertTblMarketClueTotalMapper(TblMarketClueTotal tblMarketClueTotal) throws Exception {

        return tblMarketClueTotalMapper.insert(tblMarketClueTotal);
    }

    /**
     * @营销线索统计表-基础插入-null不更新
     * @param tblMarketClueTotal 营销线索统计表-营销线索统计表
     * @return int 营销线索统计表--插入条数
     * @throws Exception
     */
    public int insertSelectiveTblMarketClueTotalMapper(TblMarketClueTotal tblMarketClueTotal) throws Exception {

        return tblMarketClueTotalMapper.insertSelective(tblMarketClueTotal);
    }

    /**
     * @营销线索统计表-基础插入批量
     * @param lstTblMarketClueTotal 营销线索统计表-营销线索统计表
     * @return int 营销线索统计表--插入条数
     * @throws Exception
     */
    public int insertBatchTblMarketClueTotalMapper(List<TblMarketClueTotal> lstTblMarketClueTotal) throws Exception {

        return tblMarketClueTotalMapper.insertBatch(lstTblMarketClueTotal);
    }

    /**
     * @营销线索统计表-基础更新-null不更新
     * @param tblMarketClueTotal 营销线索统计表-营销线索统计表
     * @return int 营销线索统计表--更新条数
     * @throws Exception
     */
    public int updateByPrimaryKeySelectiveTblMarketClueTotalMapper(TblMarketClueTotal tblMarketClueTotal) throws Exception {

        return tblMarketClueTotalMapper.updateByPrimaryKeySelective(tblMarketClueTotal);
    }

    /**
     * @营销线索统计表-基础更新
     * @param tblMarketClueTotal 营销线索统计表-营销线索统计表
     * @return int 营销线索统计表--更新条数
     * @throws Exception
     */
    public int updateByPrimaryKeyTblMarketClueTotalMapper(TblMarketClueTotal tblMarketClueTotal) throws Exception {

        return tblMarketClueTotalMapper.updateByPrimaryKey(tblMarketClueTotal);
    }

    /**
     * @营销线索规则表-基础删除
     * @param tblMarketClueRuleKey 营销线索规则表--主键实体
     * @return int 营销线索规则表--删除条数
     * @throws Exception
     */
    public int deleteByPrimaryKeyTblMarketClueRuleMapper(TblMarketClueRuleKey tblMarketClueRuleKey) throws Exception {

        return tblMarketClueRuleMapper.deleteByPrimaryKey(tblMarketClueRuleKey);
    }

    /**
     * @营销线索规则表-基础插入
     * @param tblMarketClueRuleWithBLOBs 营销线索规则表-数据块实体
     * @return int 营销线索规则表--插入条数
     * @throws Exception
     */
    public int insertTblMarketClueRuleMapper(TblMarketClueRuleWithBLOBs tblMarketClueRuleWithBLOBs) throws Exception {

        return tblMarketClueRuleMapper.insert(tblMarketClueRuleWithBLOBs);
    }

    /**
     * @营销线索规则表-基础插入-null不更新
     * @param tblMarketClueRuleWithBLOBs 营销线索规则表-数据块实体
     * @return int 营销线索规则表--插入条数
     * @throws Exception
     */
    public int insertSelectiveTblMarketClueRuleMapper(TblMarketClueRuleWithBLOBs tblMarketClueRuleWithBLOBs) throws Exception {

        return tblMarketClueRuleMapper.insertSelective(tblMarketClueRuleWithBLOBs);
    }

    /**
     * @营销线索规则表-基础插入批量
     * @param lstTblMarketClueRuleWithBLOBs 营销线索规则表-数据块实体
     * @return int 营销线索规则表--插入条数
     * @throws Exception
     */
    public int insertBatchTblMarketClueRuleMapper(List<TblMarketClueRuleWithBLOBs> lstTblMarketClueRuleWithBLOBs) throws Exception {

        return tblMarketClueRuleMapper.insertBatch(lstTblMarketClueRuleWithBLOBs);
    }

    /**
     * @营销线索规则表-基础更新-数据块实体-null不更新
     * @param tblMarketClueRuleWithBLOBs 营销线索规则表-数据块实体
     * @return int 营销线索规则表--更新条数
     * @throws Exception
     */
    public int updateByPrimaryKeySelectiveTblMarketClueRuleMapper(TblMarketClueRuleWithBLOBs tblMarketClueRuleWithBLOBs) throws Exception {

        return tblMarketClueRuleMapper.updateByPrimaryKeySelective(tblMarketClueRuleWithBLOBs);
    }

    /**
     * @营销线索规则表-基础更新-数据块实体
     * @param tblMarketClueRuleWithBLOBs 营销线索规则表-数据块实体
     * @return int 营销线索规则表--更新条数
     * @throws Exception
     */
    public int updateByPrimaryKeyWithBLOBsTblMarketClueRuleMapper(TblMarketClueRuleWithBLOBs tblMarketClueRuleWithBLOBs) throws Exception {

        return tblMarketClueRuleMapper.updateByPrimaryKeyWithBLOBs(tblMarketClueRuleWithBLOBs);
    }

    /**
     * @营销线索规则表-基础更新
     * @param tblMarketClueRule 营销线索规则表-营销线索规则表
     * @return int 营销线索规则表--更新条数
     * @throws Exception
     */
    public int updateByPrimaryKeyTblMarketClueRuleMapper(TblMarketClueRule tblMarketClueRule) throws Exception {

        return tblMarketClueRuleMapper.updateByPrimaryKey(tblMarketClueRule);
    }

    /**
     * @营销线索管理表-基础删除
     * @param clueId 线索ID
     * @return int 营销线索管理表--删除条数
     * @throws Exception
     */
    public int deleteByPrimaryKeyTblMarketClueMngMapper(String clueId) throws Exception {

        return tblMarketClueMngMapper.deleteByPrimaryKey(clueId);
    }

    /**
     * @营销线索管理表-基础插入
     * @param tblMarketClueMngWithBLOBs 营销线索管理表-数据块实体
     * @return int 营销线索管理表--插入条数
     * @throws Exception
     */
    public int insertTblMarketClueMngMapper(TblMarketClueMngWithBLOBs tblMarketClueMngWithBLOBs) throws Exception {

        return tblMarketClueMngMapper.insert(tblMarketClueMngWithBLOBs);
    }

    /**
     * @营销线索管理表-基础插入-null不更新
     * @param tblMarketClueMngWithBLOBs 营销线索管理表-数据块实体
     * @return int 营销线索管理表--插入条数
     * @throws Exception
     */
    public int insertSelectiveTblMarketClueMngMapper(TblMarketClueMngWithBLOBs tblMarketClueMngWithBLOBs) throws Exception {

        return tblMarketClueMngMapper.insertSelective(tblMarketClueMngWithBLOBs);
    }

    /**
     * @营销线索管理表-基础插入批量
     * @param lstTblMarketClueMngWithBLOBs 营销线索管理表-数据块实体
     * @return int 营销线索管理表--插入条数
     * @throws Exception
     */
    public int insertBatchTblMarketClueMngMapper(List<TblMarketClueMngWithBLOBs> lstTblMarketClueMngWithBLOBs) throws Exception {

        return tblMarketClueMngMapper.insertBatch(lstTblMarketClueMngWithBLOBs);
    }

    /**
     * @营销线索管理表-基础更新-数据块实体-null不更新
     * @param tblMarketClueMngWithBLOBs 营销线索管理表-数据块实体
     * @return int 营销线索管理表--更新条数
     * @throws Exception
     */
    public int updateByPrimaryKeySelectiveTblMarketClueMngMapper(TblMarketClueMngWithBLOBs tblMarketClueMngWithBLOBs) throws Exception {

        return tblMarketClueMngMapper.updateByPrimaryKeySelective(tblMarketClueMngWithBLOBs);
    }

    /**
     * @营销线索管理表-基础更新-数据块实体
     * @param tblMarketClueMngWithBLOBs 营销线索管理表-数据块实体
     * @return int 营销线索管理表--更新条数
     * @throws Exception
     */
    public int updateByPrimaryKeyWithBLOBsTblMarketClueMngMapper(TblMarketClueMngWithBLOBs tblMarketClueMngWithBLOBs) throws Exception {

        return tblMarketClueMngMapper.updateByPrimaryKeyWithBLOBs(tblMarketClueMngWithBLOBs);
    }

    /**
     * @营销线索管理表-基础更新
     * @param tblMarketClueMng 营销线索管理表-营销线索管理表
     * @return int 营销线索管理表--更新条数
     * @throws Exception
     */
    public int updateByPrimaryKeyTblMarketClueMngMapper(TblMarketClueMng tblMarketClueMng) throws Exception {

        return tblMarketClueMngMapper.updateByPrimaryKey(tblMarketClueMng);
    }

}
