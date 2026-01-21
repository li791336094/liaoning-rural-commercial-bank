package com.cn.lnrcc.mshop.dba.mobile.base;

import java.util.List;
import java.util.Map;

import org.apache.dubbo.config.annotation.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.cn.lnrcc.mshop.bean.mobile.TblParkCodeplateSign;
import com.cn.lnrcc.mshop.dba.mobile.MshopDbaMobileCommonService;
import com.cn.lnrcc.mshop.mapper.mobile.*;

/**
 * @金信微金融数据层手机端停车码牌基础业务层
 * @author 包洪利
 */
@Service(interfaceClass = MshopDbaMobileParkCodeplateSelectBaseInterface.class, timeout = 120000)
@Component
public class MshopDbaMobileParkCodeplateSelectBaseService extends MshopDbaMobileCommonService implements MshopDbaMobileParkCodeplateSelectBaseInterface {

    private final static Logger logger = LoggerFactory.getLogger(MshopDbaMobileParkCodeplateSelectBaseService.class);

    /** 停车码牌签约表 */
    @Autowired
    protected TblParkCodeplateSignMapper tblParkCodeplateSignMapper;

    /**
     * @停车码牌签约表-基础查询
     * @param signId 签约ID
     * @return TblParkCodeplateSign 停车码牌签约表
     * @throws Exception
     */
    public TblParkCodeplateSign selectByPrimaryKeyTblParkCodeplateSignMapper(String signId) throws Exception {

        return tblParkCodeplateSignMapper.selectByPrimaryKey(signId);
    }

}
