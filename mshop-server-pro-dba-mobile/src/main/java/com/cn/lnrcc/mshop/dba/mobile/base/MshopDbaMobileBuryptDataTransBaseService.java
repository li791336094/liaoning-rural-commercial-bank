package com.cn.lnrcc.mshop.dba.mobile.base;

import org.apache.dubbo.config.annotation.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import com.cn.lnrcc.mshop.bean.mobile.TblNumTransfDataTotal;
import com.cn.lnrcc.mshop.bean.mobile.TblUserPeroftmData;
import com.cn.lnrcc.mshop.bean.mobile.TblUserPeroftmDataTotal;
import com.cn.lnrcc.mshop.bean.mobile.TblUserServiceAmount;
import com.cn.lnrcc.mshop.bean.mobile.TblUserServiceAmountTotal;
import com.cn.lnrcc.mshop.bean.mobile.TblUserVisitAmount;
import com.cn.lnrcc.mshop.bean.mobile.TblUserVisitAmountTotal;
import com.cn.lnrcc.mshop.dba.mobile.MshopDbaMobileCommonService;
import com.cn.lnrcc.mshop.mapper.mobile.*;
import java.util.List;

/**
 * @金信微金融数据层手机端埋点数据事务基础业务层
 * @author 包洪利
 */
@Service(interfaceClass = MshopDbaMobileBuryptDataTransBaseInterface.class, timeout = 120000)
@Component
@Transactional
public class MshopDbaMobileBuryptDataTransBaseService extends MshopDbaMobileCommonService implements MshopDbaMobileBuryptDataTransBaseInterface {

    private final static Logger logger = LoggerFactory.getLogger(MshopDbaMobileBuryptDataTransBaseService.class);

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
     * @用户业务量表-基础删除
     * @param visitId 访问ID
     * @return int 用户业务量表--删除条数
     * @throws Exception
     */
    public int deleteByPrimaryKeyTblUserServiceAmountMapper(String visitId) throws Exception {

        return tblUserServiceAmountMapper.deleteByPrimaryKey(visitId);
    }

    /**
     * @用户业务量表-基础插入
     * @param tblUserServiceAmount 用户业务量表-用户业务量表
     * @return int 用户业务量表--插入条数
     * @throws Exception
     */
    public int insertTblUserServiceAmountMapper(TblUserServiceAmount tblUserServiceAmount) throws Exception {

        return tblUserServiceAmountMapper.insert(tblUserServiceAmount);
    }

    /**
     * @用户业务量表-基础插入-null不更新
     * @param tblUserServiceAmount 用户业务量表-用户业务量表
     * @return int 用户业务量表--插入条数
     * @throws Exception
     */
    public int insertSelectiveTblUserServiceAmountMapper(TblUserServiceAmount tblUserServiceAmount) throws Exception {

        return tblUserServiceAmountMapper.insertSelective(tblUserServiceAmount);
    }

    /**
     * @用户业务量表-基础插入批量
     * @param lstTblUserServiceAmount 用户业务量表-用户业务量表
     * @return int 用户业务量表--插入条数
     * @throws Exception
     */
    public int insertBatchTblUserServiceAmountMapper(List<TblUserServiceAmount> lstTblUserServiceAmount) throws Exception {

        return tblUserServiceAmountMapper.insertBatch(lstTblUserServiceAmount);
    }

    /**
     * @用户业务量表-基础更新-null不更新
     * @param tblUserServiceAmount 用户业务量表-用户业务量表
     * @return int 用户业务量表--更新条数
     * @throws Exception
     */
    public int updateByPrimaryKeySelectiveTblUserServiceAmountMapper(TblUserServiceAmount tblUserServiceAmount) throws Exception {

        return tblUserServiceAmountMapper.updateByPrimaryKeySelective(tblUserServiceAmount);
    }

    /**
     * @用户业务量表-基础更新
     * @param tblUserServiceAmount 用户业务量表-用户业务量表
     * @return int 用户业务量表--更新条数
     * @throws Exception
     */
    public int updateByPrimaryKeyTblUserServiceAmountMapper(TblUserServiceAmount tblUserServiceAmount) throws Exception {

        return tblUserServiceAmountMapper.updateByPrimaryKey(tblUserServiceAmount);
    }

    /**
     * @数字转型数据统计表-基础删除
     * @param totalId 统计ID
     * @return int 数字转型数据统计表--删除条数
     * @throws Exception
     */
    public int deleteByPrimaryKeyTblNumTransfDataTotalMapper(String totalId) throws Exception {

        return tblNumTransfDataTotalMapper.deleteByPrimaryKey(totalId);
    }

    /**
     * @数字转型数据统计表-基础插入
     * @param tblNumTransfDataTotal 数字转型数据统计表-数字转型数据统计表
     * @return int 数字转型数据统计表--插入条数
     * @throws Exception
     */
    public int insertTblNumTransfDataTotalMapper(TblNumTransfDataTotal tblNumTransfDataTotal) throws Exception {

        return tblNumTransfDataTotalMapper.insert(tblNumTransfDataTotal);
    }

    /**
     * @数字转型数据统计表-基础插入-null不更新
     * @param tblNumTransfDataTotal 数字转型数据统计表-数字转型数据统计表
     * @return int 数字转型数据统计表--插入条数
     * @throws Exception
     */
    public int insertSelectiveTblNumTransfDataTotalMapper(TblNumTransfDataTotal tblNumTransfDataTotal) throws Exception {

        return tblNumTransfDataTotalMapper.insertSelective(tblNumTransfDataTotal);
    }

    /**
     * @数字转型数据统计表-基础插入批量
     * @param lstTblNumTransfDataTotal 数字转型数据统计表-数字转型数据统计表
     * @return int 数字转型数据统计表--插入条数
     * @throws Exception
     */
    public int insertBatchTblNumTransfDataTotalMapper(List<TblNumTransfDataTotal> lstTblNumTransfDataTotal) throws Exception {

        return tblNumTransfDataTotalMapper.insertBatch(lstTblNumTransfDataTotal);
    }

    /**
     * @数字转型数据统计表-基础更新-null不更新
     * @param tblNumTransfDataTotal 数字转型数据统计表-数字转型数据统计表
     * @return int 数字转型数据统计表--更新条数
     * @throws Exception
     */
    public int updateByPrimaryKeySelectiveTblNumTransfDataTotalMapper(TblNumTransfDataTotal tblNumTransfDataTotal) throws Exception {

        return tblNumTransfDataTotalMapper.updateByPrimaryKeySelective(tblNumTransfDataTotal);
    }

    /**
     * @数字转型数据统计表-基础更新
     * @param tblNumTransfDataTotal 数字转型数据统计表-数字转型数据统计表
     * @return int 数字转型数据统计表--更新条数
     * @throws Exception
     */
    public int updateByPrimaryKeyTblNumTransfDataTotalMapper(TblNumTransfDataTotal tblNumTransfDataTotal) throws Exception {

        return tblNumTransfDataTotalMapper.updateByPrimaryKey(tblNumTransfDataTotal);
    }

    /**
     * @用户访问量表-基础删除
     * @param visitId 访问ID
     * @return int 用户访问量表--删除条数
     * @throws Exception
     */
    public int deleteByPrimaryKeyTblUserVisitAmountMapper(String visitId) throws Exception {

        return tblUserVisitAmountMapper.deleteByPrimaryKey(visitId);
    }

    /**
     * @用户访问量表-基础插入
     * @param tblUserVisitAmount 用户访问量表-用户访问量表
     * @return int 用户访问量表--插入条数
     * @throws Exception
     */
    public int insertTblUserVisitAmountMapper(TblUserVisitAmount tblUserVisitAmount) throws Exception {

        return tblUserVisitAmountMapper.insert(tblUserVisitAmount);
    }

    /**
     * @用户访问量表-基础插入-null不更新
     * @param tblUserVisitAmount 用户访问量表-用户访问量表
     * @return int 用户访问量表--插入条数
     * @throws Exception
     */
    public int insertSelectiveTblUserVisitAmountMapper(TblUserVisitAmount tblUserVisitAmount) throws Exception {

        return tblUserVisitAmountMapper.insertSelective(tblUserVisitAmount);
    }

    /**
     * @用户访问量表-基础插入批量
     * @param lstTblUserVisitAmount 用户访问量表-用户访问量表
     * @return int 用户访问量表--插入条数
     * @throws Exception
     */
    public int insertBatchTblUserVisitAmountMapper(List<TblUserVisitAmount> lstTblUserVisitAmount) throws Exception {

        return tblUserVisitAmountMapper.insertBatch(lstTblUserVisitAmount);
    }

    /**
     * @用户访问量表-基础更新-null不更新
     * @param tblUserVisitAmount 用户访问量表-用户访问量表
     * @return int 用户访问量表--更新条数
     * @throws Exception
     */
    public int updateByPrimaryKeySelectiveTblUserVisitAmountMapper(TblUserVisitAmount tblUserVisitAmount) throws Exception {

        return tblUserVisitAmountMapper.updateByPrimaryKeySelective(tblUserVisitAmount);
    }

    /**
     * @用户访问量表-基础更新
     * @param tblUserVisitAmount 用户访问量表-用户访问量表
     * @return int 用户访问量表--更新条数
     * @throws Exception
     */
    public int updateByPrimaryKeyTblUserVisitAmountMapper(TblUserVisitAmount tblUserVisitAmount) throws Exception {

        return tblUserVisitAmountMapper.updateByPrimaryKey(tblUserVisitAmount);
    }

    /**
     * @用户访问量统计表-基础删除
     * @param totalId 统计ID
     * @return int 用户访问量统计表--删除条数
     * @throws Exception
     */
    public int deleteByPrimaryKeyTblUserVisitAmountTotalMapper(String totalId) throws Exception {

        return tblUserVisitAmountTotalMapper.deleteByPrimaryKey(totalId);
    }

    /**
     * @用户访问量统计表-基础插入
     * @param tblUserVisitAmountTotal 用户访问量统计表-用户访问量统计表
     * @return int 用户访问量统计表--插入条数
     * @throws Exception
     */
    public int insertTblUserVisitAmountTotalMapper(TblUserVisitAmountTotal tblUserVisitAmountTotal) throws Exception {

        return tblUserVisitAmountTotalMapper.insert(tblUserVisitAmountTotal);
    }

    /**
     * @用户访问量统计表-基础插入-null不更新
     * @param tblUserVisitAmountTotal 用户访问量统计表-用户访问量统计表
     * @return int 用户访问量统计表--插入条数
     * @throws Exception
     */
    public int insertSelectiveTblUserVisitAmountTotalMapper(TblUserVisitAmountTotal tblUserVisitAmountTotal) throws Exception {

        return tblUserVisitAmountTotalMapper.insertSelective(tblUserVisitAmountTotal);
    }

    /**
     * @用户访问量统计表-基础插入批量
     * @param lstTblUserVisitAmountTotal 用户访问量统计表-用户访问量统计表
     * @return int 用户访问量统计表--插入条数
     * @throws Exception
     */
    public int insertBatchTblUserVisitAmountTotalMapper(List<TblUserVisitAmountTotal> lstTblUserVisitAmountTotal) throws Exception {

        return tblUserVisitAmountTotalMapper.insertBatch(lstTblUserVisitAmountTotal);
    }

    /**
     * @用户访问量统计表-基础更新-null不更新
     * @param tblUserVisitAmountTotal 用户访问量统计表-用户访问量统计表
     * @return int 用户访问量统计表--更新条数
     * @throws Exception
     */
    public int updateByPrimaryKeySelectiveTblUserVisitAmountTotalMapper(TblUserVisitAmountTotal tblUserVisitAmountTotal) throws Exception {

        return tblUserVisitAmountTotalMapper.updateByPrimaryKeySelective(tblUserVisitAmountTotal);
    }

    /**
     * @用户访问量统计表-基础更新
     * @param tblUserVisitAmountTotal 用户访问量统计表-用户访问量统计表
     * @return int 用户访问量统计表--更新条数
     * @throws Exception
     */
    public int updateByPrimaryKeyTblUserVisitAmountTotalMapper(TblUserVisitAmountTotal tblUserVisitAmountTotal) throws Exception {

        return tblUserVisitAmountTotalMapper.updateByPrimaryKey(tblUserVisitAmountTotal);
    }

    /**
     * @用户时效数据统计表-基础删除
     * @param totalId 统计ID
     * @return int 用户时效数据统计表--删除条数
     * @throws Exception
     */
    public int deleteByPrimaryKeyTblUserPeroftmDataTotalMapper(String totalId) throws Exception {

        return tblUserPeroftmDataTotalMapper.deleteByPrimaryKey(totalId);
    }

    /**
     * @用户时效数据统计表-基础插入
     * @param tblUserPeroftmDataTotal 用户时效数据统计表-用户时效数据统计表
     * @return int 用户时效数据统计表--插入条数
     * @throws Exception
     */
    public int insertTblUserPeroftmDataTotalMapper(TblUserPeroftmDataTotal tblUserPeroftmDataTotal) throws Exception {

        return tblUserPeroftmDataTotalMapper.insert(tblUserPeroftmDataTotal);
    }

    /**
     * @用户时效数据统计表-基础插入-null不更新
     * @param tblUserPeroftmDataTotal 用户时效数据统计表-用户时效数据统计表
     * @return int 用户时效数据统计表--插入条数
     * @throws Exception
     */
    public int insertSelectiveTblUserPeroftmDataTotalMapper(TblUserPeroftmDataTotal tblUserPeroftmDataTotal) throws Exception {

        return tblUserPeroftmDataTotalMapper.insertSelective(tblUserPeroftmDataTotal);
    }

    /**
     * @用户时效数据统计表-基础插入批量
     * @param lstTblUserPeroftmDataTotal 用户时效数据统计表-用户时效数据统计表
     * @return int 用户时效数据统计表--插入条数
     * @throws Exception
     */
    public int insertBatchTblUserPeroftmDataTotalMapper(List<TblUserPeroftmDataTotal> lstTblUserPeroftmDataTotal) throws Exception {

        return tblUserPeroftmDataTotalMapper.insertBatch(lstTblUserPeroftmDataTotal);
    }

    /**
     * @用户时效数据统计表-基础更新-null不更新
     * @param tblUserPeroftmDataTotal 用户时效数据统计表-用户时效数据统计表
     * @return int 用户时效数据统计表--更新条数
     * @throws Exception
     */
    public int updateByPrimaryKeySelectiveTblUserPeroftmDataTotalMapper(TblUserPeroftmDataTotal tblUserPeroftmDataTotal) throws Exception {

        return tblUserPeroftmDataTotalMapper.updateByPrimaryKeySelective(tblUserPeroftmDataTotal);
    }

    /**
     * @用户时效数据统计表-基础更新
     * @param tblUserPeroftmDataTotal 用户时效数据统计表-用户时效数据统计表
     * @return int 用户时效数据统计表--更新条数
     * @throws Exception
     */
    public int updateByPrimaryKeyTblUserPeroftmDataTotalMapper(TblUserPeroftmDataTotal tblUserPeroftmDataTotal) throws Exception {

        return tblUserPeroftmDataTotalMapper.updateByPrimaryKey(tblUserPeroftmDataTotal);
    }

    /**
     * @用户时效数据表-基础删除
     * @param visitId 访问ID
     * @return int 用户时效数据表--删除条数
     * @throws Exception
     */
    public int deleteByPrimaryKeyTblUserPeroftmDataMapper(String visitId) throws Exception {

        return tblUserPeroftmDataMapper.deleteByPrimaryKey(visitId);
    }

    /**
     * @用户时效数据表-基础插入
     * @param tblUserPeroftmData 用户时效数据表-用户时效数据表
     * @return int 用户时效数据表--插入条数
     * @throws Exception
     */
    public int insertTblUserPeroftmDataMapper(TblUserPeroftmData tblUserPeroftmData) throws Exception {

        return tblUserPeroftmDataMapper.insert(tblUserPeroftmData);
    }

    /**
     * @用户时效数据表-基础插入-null不更新
     * @param tblUserPeroftmData 用户时效数据表-用户时效数据表
     * @return int 用户时效数据表--插入条数
     * @throws Exception
     */
    public int insertSelectiveTblUserPeroftmDataMapper(TblUserPeroftmData tblUserPeroftmData) throws Exception {

        return tblUserPeroftmDataMapper.insertSelective(tblUserPeroftmData);
    }

    /**
     * @用户时效数据表-基础插入批量
     * @param lstTblUserPeroftmData 用户时效数据表-用户时效数据表
     * @return int 用户时效数据表--插入条数
     * @throws Exception
     */
    public int insertBatchTblUserPeroftmDataMapper(List<TblUserPeroftmData> lstTblUserPeroftmData) throws Exception {

        return tblUserPeroftmDataMapper.insertBatch(lstTblUserPeroftmData);
    }

    /**
     * @用户时效数据表-基础更新-null不更新
     * @param tblUserPeroftmData 用户时效数据表-用户时效数据表
     * @return int 用户时效数据表--更新条数
     * @throws Exception
     */
    public int updateByPrimaryKeySelectiveTblUserPeroftmDataMapper(TblUserPeroftmData tblUserPeroftmData) throws Exception {

        return tblUserPeroftmDataMapper.updateByPrimaryKeySelective(tblUserPeroftmData);
    }

    /**
     * @用户时效数据表-基础更新
     * @param tblUserPeroftmData 用户时效数据表-用户时效数据表
     * @return int 用户时效数据表--更新条数
     * @throws Exception
     */
    public int updateByPrimaryKeyTblUserPeroftmDataMapper(TblUserPeroftmData tblUserPeroftmData) throws Exception {

        return tblUserPeroftmDataMapper.updateByPrimaryKey(tblUserPeroftmData);
    }

    /**
     * @用户业务量统计表-基础删除
     * @param totalId 统计ID
     * @return int 用户业务量统计表--删除条数
     * @throws Exception
     */
    public int deleteByPrimaryKeyTblUserServiceAmountTotalMapper(String totalId) throws Exception {

        return tblUserServiceAmountTotalMapper.deleteByPrimaryKey(totalId);
    }

    /**
     * @用户业务量统计表-基础插入
     * @param tblUserServiceAmountTotal 用户业务量统计表-用户业务量统计表
     * @return int 用户业务量统计表--插入条数
     * @throws Exception
     */
    public int insertTblUserServiceAmountTotalMapper(TblUserServiceAmountTotal tblUserServiceAmountTotal) throws Exception {

        return tblUserServiceAmountTotalMapper.insert(tblUserServiceAmountTotal);
    }

    /**
     * @用户业务量统计表-基础插入-null不更新
     * @param tblUserServiceAmountTotal 用户业务量统计表-用户业务量统计表
     * @return int 用户业务量统计表--插入条数
     * @throws Exception
     */
    public int insertSelectiveTblUserServiceAmountTotalMapper(TblUserServiceAmountTotal tblUserServiceAmountTotal) throws Exception {

        return tblUserServiceAmountTotalMapper.insertSelective(tblUserServiceAmountTotal);
    }

    /**
     * @用户业务量统计表-基础插入批量
     * @param lstTblUserServiceAmountTotal 用户业务量统计表-用户业务量统计表
     * @return int 用户业务量统计表--插入条数
     * @throws Exception
     */
    public int insertBatchTblUserServiceAmountTotalMapper(List<TblUserServiceAmountTotal> lstTblUserServiceAmountTotal) throws Exception {

        return tblUserServiceAmountTotalMapper.insertBatch(lstTblUserServiceAmountTotal);
    }

    /**
     * @用户业务量统计表-基础更新-null不更新
     * @param tblUserServiceAmountTotal 用户业务量统计表-用户业务量统计表
     * @return int 用户业务量统计表--更新条数
     * @throws Exception
     */
    public int updateByPrimaryKeySelectiveTblUserServiceAmountTotalMapper(TblUserServiceAmountTotal tblUserServiceAmountTotal) throws Exception {

        return tblUserServiceAmountTotalMapper.updateByPrimaryKeySelective(tblUserServiceAmountTotal);
    }

    /**
     * @用户业务量统计表-基础更新
     * @param tblUserServiceAmountTotal 用户业务量统计表-用户业务量统计表
     * @return int 用户业务量统计表--更新条数
     * @throws Exception
     */
    public int updateByPrimaryKeyTblUserServiceAmountTotalMapper(TblUserServiceAmountTotal tblUserServiceAmountTotal) throws Exception {

        return tblUserServiceAmountTotalMapper.updateByPrimaryKey(tblUserServiceAmountTotal);
    }

}
