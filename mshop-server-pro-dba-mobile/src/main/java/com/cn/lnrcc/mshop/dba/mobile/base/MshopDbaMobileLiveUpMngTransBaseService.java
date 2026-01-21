package com.cn.lnrcc.mshop.dba.mobile.base;

import org.apache.dubbo.config.annotation.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import com.cn.lnrcc.mshop.bean.mobile.TblCustRtimeTakenm;
import com.cn.lnrcc.mshop.dba.mobile.MshopDbaMobileCommonService;
import com.cn.lnrcc.mshop.mapper.mobile.*;
import java.util.List;

/**
 * @金信微金融数据层手机端排队管理事务基础业务层
 * @author 包洪利
 */
@Service(interfaceClass = MshopDbaMobileLiveUpMngTransBaseInterface.class, timeout = 120000)
@Component
@Transactional
public class MshopDbaMobileLiveUpMngTransBaseService extends MshopDbaMobileCommonService implements MshopDbaMobileLiveUpMngTransBaseInterface {

    private final static Logger logger = LoggerFactory.getLogger(MshopDbaMobileLiveUpMngTransBaseService.class);

    /** 客户实时取号表 */
    @Autowired
    protected TblCustRtimeTakenmMapper tblCustRtimeTakenmMapper;

    /**
     * @客户实时取号表-基础删除
     * @param rtimeTakenmId 实时取号ID
     * @return int 客户实时取号表--删除条数
     * @throws Exception
     */
    public int deleteByPrimaryKeyTblCustRtimeTakenmMapper(String rtimeTakenmId) throws Exception {

        return tblCustRtimeTakenmMapper.deleteByPrimaryKey(rtimeTakenmId);
    }

    /**
     * @客户实时取号表-基础插入
     * @param tblCustRtimeTakenm 客户实时取号表-客户实时取号表
     * @return int 客户实时取号表--插入条数
     * @throws Exception
     */
    public int insertTblCustRtimeTakenmMapper(TblCustRtimeTakenm tblCustRtimeTakenm) throws Exception {

        return tblCustRtimeTakenmMapper.insert(tblCustRtimeTakenm);
    }

    /**
     * @客户实时取号表-基础插入-null不更新
     * @param tblCustRtimeTakenm 客户实时取号表-客户实时取号表
     * @return int 客户实时取号表--插入条数
     * @throws Exception
     */
    public int insertSelectiveTblCustRtimeTakenmMapper(TblCustRtimeTakenm tblCustRtimeTakenm) throws Exception {

        return tblCustRtimeTakenmMapper.insertSelective(tblCustRtimeTakenm);
    }

    /**
     * @客户实时取号表-基础插入批量
     * @param lstTblCustRtimeTakenm 客户实时取号表-客户实时取号表
     * @return int 客户实时取号表--插入条数
     * @throws Exception
     */
    public int insertBatchTblCustRtimeTakenmMapper(List<TblCustRtimeTakenm> lstTblCustRtimeTakenm) throws Exception {

        return tblCustRtimeTakenmMapper.insertBatch(lstTblCustRtimeTakenm);
    }

    /**
     * @客户实时取号表-基础更新-null不更新
     * @param tblCustRtimeTakenm 客户实时取号表-客户实时取号表
     * @return int 客户实时取号表--更新条数
     * @throws Exception
     */
    public int updateByPrimaryKeySelectiveTblCustRtimeTakenmMapper(TblCustRtimeTakenm tblCustRtimeTakenm) throws Exception {

        return tblCustRtimeTakenmMapper.updateByPrimaryKeySelective(tblCustRtimeTakenm);
    }

    /**
     * @客户实时取号表-基础更新
     * @param tblCustRtimeTakenm 客户实时取号表-客户实时取号表
     * @return int 客户实时取号表--更新条数
     * @throws Exception
     */
    public int updateByPrimaryKeyTblCustRtimeTakenmMapper(TblCustRtimeTakenm tblCustRtimeTakenm) throws Exception {

        return tblCustRtimeTakenmMapper.updateByPrimaryKey(tblCustRtimeTakenm);
    }

}
