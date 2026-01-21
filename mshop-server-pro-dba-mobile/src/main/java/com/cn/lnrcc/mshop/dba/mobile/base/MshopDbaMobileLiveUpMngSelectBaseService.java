package com.cn.lnrcc.mshop.dba.mobile.base;

import org.apache.dubbo.config.annotation.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.cn.lnrcc.mshop.bean.mobile.TblCustRtimeTakenm;
import com.cn.lnrcc.mshop.dba.mobile.MshopDbaMobileCommonService;
import com.cn.lnrcc.mshop.mapper.mobile.*;

/**
 * @金信微金融数据层手机端排队管理基础业务层
 * @author 包洪利
 */
@Service(interfaceClass = MshopDbaMobileLiveUpMngSelectBaseInterface.class, timeout = 120000)
@Component
public class MshopDbaMobileLiveUpMngSelectBaseService extends MshopDbaMobileCommonService implements MshopDbaMobileLiveUpMngSelectBaseInterface {

    private final static Logger logger = LoggerFactory.getLogger(MshopDbaMobileLiveUpMngSelectBaseService.class);

    /** 客户实时取号表 */
    @Autowired
    protected TblCustRtimeTakenmMapper tblCustRtimeTakenmMapper;

    /**
     * @客户实时取号表-基础查询
     * @param rtimeTakenmId 实时取号ID
     * @return TblCustRtimeTakenm 客户实时取号表
     * @throws Exception
     */
    public TblCustRtimeTakenm selectByPrimaryKeyTblCustRtimeTakenmMapper(String rtimeTakenmId) throws Exception {

        return tblCustRtimeTakenmMapper.selectByPrimaryKey(rtimeTakenmId);
    }

}
