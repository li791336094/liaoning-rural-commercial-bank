package com.cn.lnrcc.mshop.dba.mobile.base;

import org.apache.dubbo.config.annotation.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.cn.lnrcc.mshop.bean.mobile.TblMarketClueMngWithBLOBs;
import com.cn.lnrcc.mshop.bean.mobile.TblMarketClueRuleKey;
import com.cn.lnrcc.mshop.bean.mobile.TblMarketClueRuleWithBLOBs;
import com.cn.lnrcc.mshop.bean.mobile.TblMarketClueTotal;
import com.cn.lnrcc.mshop.bean.mobile.TblMarketWechatPush;
import com.cn.lnrcc.mshop.bean.mobile.TblMarketWechatPushKey;
import com.cn.lnrcc.mshop.bean.mobile.TblMarketWechatPushTotal;
import com.cn.lnrcc.mshop.dba.mobile.MshopDbaMobileCommonService;
import com.cn.lnrcc.mshop.mapper.mobile.*;

/**
 * @金信微金融数据层手机端营销管理基础业务层
 * @author 包洪利
 */
@Service(interfaceClass = MshopDbaMobileMarketMngSelectBaseInterface.class, timeout = 120000)
@Component
public class MshopDbaMobileMarketMngSelectBaseService extends MshopDbaMobileCommonService implements MshopDbaMobileMarketMngSelectBaseInterface {

    private final static Logger logger = LoggerFactory.getLogger(MshopDbaMobileMarketMngSelectBaseService.class);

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
     * @营销微信推送表-基础查询
     * @param tblMarketWechatPushKey 营销微信推送表--主键实体
     * @return TblMarketWechatPush 营销微信推送表
     * @throws Exception
     */
    public TblMarketWechatPush selectByPrimaryKeyTblMarketWechatPushMapper(TblMarketWechatPushKey tblMarketWechatPushKey) throws Exception {

        return tblMarketWechatPushMapper.selectByPrimaryKey(tblMarketWechatPushKey);
    }

    /**
     * @营销微信推送统计表-基础查询
     * @param totalId 统计ID
     * @return TblMarketWechatPushTotal 营销微信推送统计表
     * @throws Exception
     */
    public TblMarketWechatPushTotal selectByPrimaryKeyTblMarketWechatPushTotalMapper(String totalId) throws Exception {

        return tblMarketWechatPushTotalMapper.selectByPrimaryKey(totalId);
    }

    /**
     * @营销线索统计表-基础查询
     * @param totalId 统计ID
     * @return TblMarketClueTotal 营销线索统计表
     * @throws Exception
     */
    public TblMarketClueTotal selectByPrimaryKeyTblMarketClueTotalMapper(String totalId) throws Exception {

        return tblMarketClueTotalMapper.selectByPrimaryKey(totalId);
    }

    /**
     * @营销线索规则表-基础查询
     * @param tblMarketClueRuleKey 营销线索规则表--主键实体
     * @return TblMarketClueRuleWithBLOBs 营销线索规则表--数据块实体
     * @throws Exception
     */
    public TblMarketClueRuleWithBLOBs selectByPrimaryKeyTblMarketClueRuleMapper(TblMarketClueRuleKey tblMarketClueRuleKey) throws Exception {

        return tblMarketClueRuleMapper.selectByPrimaryKey(tblMarketClueRuleKey);
    }

    /**
     * @营销线索管理表-基础查询
     * @param clueId 线索ID
     * @return TblMarketClueMngWithBLOBs 营销线索管理表--数据块实体
     * @throws Exception
     */
    public TblMarketClueMngWithBLOBs selectByPrimaryKeyTblMarketClueMngMapper(String clueId) throws Exception {

        return tblMarketClueMngMapper.selectByPrimaryKey(clueId);
    }

}
