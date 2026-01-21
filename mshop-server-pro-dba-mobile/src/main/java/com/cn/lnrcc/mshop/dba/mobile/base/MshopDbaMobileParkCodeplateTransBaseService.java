package com.cn.lnrcc.mshop.dba.mobile.base;

import org.apache.dubbo.config.annotation.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import com.cn.lnrcc.mshop.bean.mobile.TblParkCodeplateSign;
import com.cn.lnrcc.mshop.dba.mobile.MshopDbaMobileCommonService;
import com.cn.lnrcc.mshop.mapper.mobile.*;
import java.util.List;

/**
 * @金信微金融数据层手机端停车码牌事务基础业务层
 * @author 包洪利
 */
@Service(interfaceClass = MshopDbaMobileParkCodeplateTransBaseInterface.class, timeout = 120000)
@Component
@Transactional
public class MshopDbaMobileParkCodeplateTransBaseService extends MshopDbaMobileCommonService implements MshopDbaMobileParkCodeplateTransBaseInterface {

    private final static Logger logger = LoggerFactory.getLogger(MshopDbaMobileParkCodeplateTransBaseService.class);

    /** 停车码牌签约表 */
    @Autowired
    protected TblParkCodeplateSignMapper tblParkCodeplateSignMapper;

    /**
     * @停车码牌签约表-基础删除
     * @param signId 签约ID
     * @return int 停车码牌签约表--删除条数
     * @throws Exception
     */
    public int deleteByPrimaryKeyTblParkCodeplateSignMapper(String signId) throws Exception {

        return tblParkCodeplateSignMapper.deleteByPrimaryKey(signId);
    }

    /**
     * @停车码牌签约表-基础插入
     * @param tblParkCodeplateSign 停车码牌签约表-停车码牌签约表
     * @return int 停车码牌签约表--插入条数
     * @throws Exception
     */
    public int insertTblParkCodeplateSignMapper(TblParkCodeplateSign tblParkCodeplateSign) throws Exception {

        return tblParkCodeplateSignMapper.insert(tblParkCodeplateSign);
    }

    /**
     * @停车码牌签约表-基础插入-null不更新
     * @param tblParkCodeplateSign 停车码牌签约表-停车码牌签约表
     * @return int 停车码牌签约表--插入条数
     * @throws Exception
     */
    public int insertSelectiveTblParkCodeplateSignMapper(TblParkCodeplateSign tblParkCodeplateSign) throws Exception {

        return tblParkCodeplateSignMapper.insertSelective(tblParkCodeplateSign);
    }

    /**
     * @停车码牌签约表-基础插入批量
     * @param lstTblParkCodeplateSign 停车码牌签约表-停车码牌签约表
     * @return int 停车码牌签约表--插入条数
     * @throws Exception
     */
    public int insertBatchTblParkCodeplateSignMapper(List<TblParkCodeplateSign> lstTblParkCodeplateSign) throws Exception {

        return tblParkCodeplateSignMapper.insertBatch(lstTblParkCodeplateSign);
    }

    /**
     * @停车码牌签约表-基础更新-null不更新
     * @param tblParkCodeplateSign 停车码牌签约表-停车码牌签约表
     * @return int 停车码牌签约表--更新条数
     * @throws Exception
     */
    public int updateByPrimaryKeySelectiveTblParkCodeplateSignMapper(TblParkCodeplateSign tblParkCodeplateSign) throws Exception {

        return tblParkCodeplateSignMapper.updateByPrimaryKeySelective(tblParkCodeplateSign);
    }

    /**
     * @停车码牌签约表-基础更新
     * @param tblParkCodeplateSign 停车码牌签约表-停车码牌签约表
     * @return int 停车码牌签约表--更新条数
     * @throws Exception
     */
    public int updateByPrimaryKeyTblParkCodeplateSignMapper(TblParkCodeplateSign tblParkCodeplateSign) throws Exception {

        return tblParkCodeplateSignMapper.updateByPrimaryKey(tblParkCodeplateSign);
    }

}
