package com.cn.lnrcc.mshop.dba.mobile.base;

import org.apache.dubbo.config.annotation.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.cn.lnrcc.mshop.bean.mobile.TblNumTransfDataTotal;
import com.cn.lnrcc.mshop.bean.mobile.TblUserPeroftmData;
import com.cn.lnrcc.mshop.bean.mobile.TblUserPeroftmDataTotal;
import com.cn.lnrcc.mshop.bean.mobile.TblUserServiceAmount;
import com.cn.lnrcc.mshop.bean.mobile.TblUserServiceAmountTotal;
import com.cn.lnrcc.mshop.bean.mobile.TblUserVisitAmount;
import com.cn.lnrcc.mshop.bean.mobile.TblUserVisitAmountTotal;
import com.cn.lnrcc.mshop.dba.mobile.MshopDbaMobileCommonService;
import com.cn.lnrcc.mshop.mapper.mobile.*;

/**
 * @金信微金融数据层手机端埋点数据基础业务层
 * @author 包洪利
 */
@Service(interfaceClass = MshopDbaMobileBuryptDataSelectBaseInterface.class, timeout = 120000)
@Component
public class MshopDbaMobileBuryptDataSelectBaseService extends MshopDbaMobileCommonService implements MshopDbaMobileBuryptDataSelectBaseInterface {

    private final static Logger logger = LoggerFactory.getLogger(MshopDbaMobileBuryptDataSelectBaseService.class);

    /** 用户业务量表 */
    @Autowired
    protected TblUserServiceAmountMapper tblUserServiceAmountMapper;

    /** 数字转型数据统计表 */
    @Autowired
    protected TblNumTransfDataTotalMapper tblNumTransfDataTotalMapper;

    /** 用户访问量表 */
    @Autowired
    protected TblUserVisitAmountMapper tblUserVisitAmountMapper;

    /** 用户访问量统计表 */
    @Autowired
    protected TblUserVisitAmountTotalMapper tblUserVisitAmountTotalMapper;

    /** 用户时效数据统计表 */
    @Autowired
    protected TblUserPeroftmDataTotalMapper tblUserPeroftmDataTotalMapper;

    /** 用户时效数据表 */
    @Autowired
    protected TblUserPeroftmDataMapper tblUserPeroftmDataMapper;

    /** 用户业务量统计表 */
    @Autowired
    protected TblUserServiceAmountTotalMapper tblUserServiceAmountTotalMapper;

    /**
     * @用户业务量表-基础查询
     * @param visitId 访问ID
     * @return TblUserServiceAmount 用户业务量表
     * @throws Exception
     */
    public TblUserServiceAmount selectByPrimaryKeyTblUserServiceAmountMapper(String visitId) throws Exception {

        return tblUserServiceAmountMapper.selectByPrimaryKey(visitId);
    }

    /**
     * @数字转型数据统计表-基础查询
     * @param totalId 统计ID
     * @return TblNumTransfDataTotal 数字转型数据统计表
     * @throws Exception
     */
    public TblNumTransfDataTotal selectByPrimaryKeyTblNumTransfDataTotalMapper(String totalId) throws Exception {

        return tblNumTransfDataTotalMapper.selectByPrimaryKey(totalId);
    }

    /**
     * @用户访问量表-基础查询
     * @param visitId 访问ID
     * @return TblUserVisitAmount 用户访问量表
     * @throws Exception
     */
    public TblUserVisitAmount selectByPrimaryKeyTblUserVisitAmountMapper(String visitId) throws Exception {

        return tblUserVisitAmountMapper.selectByPrimaryKey(visitId);
    }

    /**
     * @用户访问量统计表-基础查询
     * @param totalId 统计ID
     * @return TblUserVisitAmountTotal 用户访问量统计表
     * @throws Exception
     */
    public TblUserVisitAmountTotal selectByPrimaryKeyTblUserVisitAmountTotalMapper(String totalId) throws Exception {

        return tblUserVisitAmountTotalMapper.selectByPrimaryKey(totalId);
    }

    /**
     * @用户时效数据统计表-基础查询
     * @param totalId 统计ID
     * @return TblUserPeroftmDataTotal 用户时效数据统计表
     * @throws Exception
     */
    public TblUserPeroftmDataTotal selectByPrimaryKeyTblUserPeroftmDataTotalMapper(String totalId) throws Exception {

        return tblUserPeroftmDataTotalMapper.selectByPrimaryKey(totalId);
    }

    /**
     * @用户时效数据表-基础查询
     * @param visitId 访问ID
     * @return TblUserPeroftmData 用户时效数据表
     * @throws Exception
     */
    public TblUserPeroftmData selectByPrimaryKeyTblUserPeroftmDataMapper(String visitId) throws Exception {

        return tblUserPeroftmDataMapper.selectByPrimaryKey(visitId);
    }

    /**
     * @用户业务量统计表-基础查询
     * @param totalId 统计ID
     * @return TblUserServiceAmountTotal 用户业务量统计表
     * @throws Exception
     */
    public TblUserServiceAmountTotal selectByPrimaryKeyTblUserServiceAmountTotalMapper(String totalId) throws Exception {

        return tblUserServiceAmountTotalMapper.selectByPrimaryKey(totalId);
    }

}
