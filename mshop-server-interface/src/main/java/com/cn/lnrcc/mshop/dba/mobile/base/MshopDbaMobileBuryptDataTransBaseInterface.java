package com.cn.lnrcc.mshop.dba.mobile.base;

import com.cn.lnrcc.mshop.bean.mobile.TblNumTransfDataTotal;
import com.cn.lnrcc.mshop.bean.mobile.TblUserPeroftmData;
import com.cn.lnrcc.mshop.bean.mobile.TblUserPeroftmDataTotal;
import com.cn.lnrcc.mshop.bean.mobile.TblUserServiceAmount;
import com.cn.lnrcc.mshop.bean.mobile.TblUserServiceAmountTotal;
import com.cn.lnrcc.mshop.bean.mobile.TblUserVisitAmount;
import com.cn.lnrcc.mshop.bean.mobile.TblUserVisitAmountTotal;
import java.util.List;

/**
 * @金信微金融数据层手机端埋点数据事务基础接口
 * @author 包洪利
 */
public interface MshopDbaMobileBuryptDataTransBaseInterface {

    /**
     * @用户业务量表-基础删除
     * @param visitId 访问ID
     * @return int 用户业务量表--删除条数
     * @throws Exception
     */
    public int deleteByPrimaryKeyTblUserServiceAmountMapper(String visitId) throws Exception;

    /**
     * @用户业务量表-基础插入
     * @param tblUserServiceAmount 用户业务量表-用户业务量表
     * @return int 用户业务量表--插入条数
     * @throws Exception
     */
    public int insertTblUserServiceAmountMapper(TblUserServiceAmount tblUserServiceAmount) throws Exception;

    /**
     * @用户业务量表-基础插入-null不更新
     * @param tblUserServiceAmount 用户业务量表-用户业务量表
     * @return int 用户业务量表--插入条数
     * @throws Exception
     */
    public int insertSelectiveTblUserServiceAmountMapper(TblUserServiceAmount tblUserServiceAmount) throws Exception;

    /**
     * @用户业务量表-基础插入批量
     * @param lstTblUserServiceAmount 用户业务量表-用户业务量表
     * @return int 用户业务量表--插入条数
     * @throws Exception
     */
    public int insertBatchTblUserServiceAmountMapper(List<TblUserServiceAmount> lstTblUserServiceAmount) throws Exception;

    /**
     * @用户业务量表-基础更新-null不更新
     * @param tblUserServiceAmount 用户业务量表-用户业务量表
     * @return int 用户业务量表--更新条数
     * @throws Exception
     */
    public int updateByPrimaryKeySelectiveTblUserServiceAmountMapper(TblUserServiceAmount tblUserServiceAmount) throws Exception;

    /**
     * @用户业务量表-基础更新
     * @param tblUserServiceAmount 用户业务量表-用户业务量表
     * @return int 用户业务量表--更新条数
     * @throws Exception
     */
    public int updateByPrimaryKeyTblUserServiceAmountMapper(TblUserServiceAmount tblUserServiceAmount) throws Exception;

    /**
     * @数字转型数据统计表-基础删除
     * @param totalId 统计ID
     * @return int 数字转型数据统计表--删除条数
     * @throws Exception
     */
    public int deleteByPrimaryKeyTblNumTransfDataTotalMapper(String totalId) throws Exception;

    /**
     * @数字转型数据统计表-基础插入
     * @param tblNumTransfDataTotal 数字转型数据统计表-数字转型数据统计表
     * @return int 数字转型数据统计表--插入条数
     * @throws Exception
     */
    public int insertTblNumTransfDataTotalMapper(TblNumTransfDataTotal tblNumTransfDataTotal) throws Exception;

    /**
     * @数字转型数据统计表-基础插入-null不更新
     * @param tblNumTransfDataTotal 数字转型数据统计表-数字转型数据统计表
     * @return int 数字转型数据统计表--插入条数
     * @throws Exception
     */
    public int insertSelectiveTblNumTransfDataTotalMapper(TblNumTransfDataTotal tblNumTransfDataTotal) throws Exception;

    /**
     * @数字转型数据统计表-基础插入批量
     * @param lstTblNumTransfDataTotal 数字转型数据统计表-数字转型数据统计表
     * @return int 数字转型数据统计表--插入条数
     * @throws Exception
     */
    public int insertBatchTblNumTransfDataTotalMapper(List<TblNumTransfDataTotal> lstTblNumTransfDataTotal) throws Exception;

    /**
     * @数字转型数据统计表-基础更新-null不更新
     * @param tblNumTransfDataTotal 数字转型数据统计表-数字转型数据统计表
     * @return int 数字转型数据统计表--更新条数
     * @throws Exception
     */
    public int updateByPrimaryKeySelectiveTblNumTransfDataTotalMapper(TblNumTransfDataTotal tblNumTransfDataTotal) throws Exception;

    /**
     * @数字转型数据统计表-基础更新
     * @param tblNumTransfDataTotal 数字转型数据统计表-数字转型数据统计表
     * @return int 数字转型数据统计表--更新条数
     * @throws Exception
     */
    public int updateByPrimaryKeyTblNumTransfDataTotalMapper(TblNumTransfDataTotal tblNumTransfDataTotal) throws Exception;

    /**
     * @用户访问量表-基础删除
     * @param visitId 访问ID
     * @return int 用户访问量表--删除条数
     * @throws Exception
     */
    public int deleteByPrimaryKeyTblUserVisitAmountMapper(String visitId) throws Exception;

    /**
     * @用户访问量表-基础插入
     * @param tblUserVisitAmount 用户访问量表-用户访问量表
     * @return int 用户访问量表--插入条数
     * @throws Exception
     */
    public int insertTblUserVisitAmountMapper(TblUserVisitAmount tblUserVisitAmount) throws Exception;

    /**
     * @用户访问量表-基础插入-null不更新
     * @param tblUserVisitAmount 用户访问量表-用户访问量表
     * @return int 用户访问量表--插入条数
     * @throws Exception
     */
    public int insertSelectiveTblUserVisitAmountMapper(TblUserVisitAmount tblUserVisitAmount) throws Exception;

    /**
     * @用户访问量表-基础插入批量
     * @param lstTblUserVisitAmount 用户访问量表-用户访问量表
     * @return int 用户访问量表--插入条数
     * @throws Exception
     */
    public int insertBatchTblUserVisitAmountMapper(List<TblUserVisitAmount> lstTblUserVisitAmount) throws Exception;

    /**
     * @用户访问量表-基础更新-null不更新
     * @param tblUserVisitAmount 用户访问量表-用户访问量表
     * @return int 用户访问量表--更新条数
     * @throws Exception
     */
    public int updateByPrimaryKeySelectiveTblUserVisitAmountMapper(TblUserVisitAmount tblUserVisitAmount) throws Exception;

    /**
     * @用户访问量表-基础更新
     * @param tblUserVisitAmount 用户访问量表-用户访问量表
     * @return int 用户访问量表--更新条数
     * @throws Exception
     */
    public int updateByPrimaryKeyTblUserVisitAmountMapper(TblUserVisitAmount tblUserVisitAmount) throws Exception;

    /**
     * @用户访问量统计表-基础删除
     * @param totalId 统计ID
     * @return int 用户访问量统计表--删除条数
     * @throws Exception
     */
    public int deleteByPrimaryKeyTblUserVisitAmountTotalMapper(String totalId) throws Exception;

    /**
     * @用户访问量统计表-基础插入
     * @param tblUserVisitAmountTotal 用户访问量统计表-用户访问量统计表
     * @return int 用户访问量统计表--插入条数
     * @throws Exception
     */
    public int insertTblUserVisitAmountTotalMapper(TblUserVisitAmountTotal tblUserVisitAmountTotal) throws Exception;

    /**
     * @用户访问量统计表-基础插入-null不更新
     * @param tblUserVisitAmountTotal 用户访问量统计表-用户访问量统计表
     * @return int 用户访问量统计表--插入条数
     * @throws Exception
     */
    public int insertSelectiveTblUserVisitAmountTotalMapper(TblUserVisitAmountTotal tblUserVisitAmountTotal) throws Exception;

    /**
     * @用户访问量统计表-基础插入批量
     * @param lstTblUserVisitAmountTotal 用户访问量统计表-用户访问量统计表
     * @return int 用户访问量统计表--插入条数
     * @throws Exception
     */
    public int insertBatchTblUserVisitAmountTotalMapper(List<TblUserVisitAmountTotal> lstTblUserVisitAmountTotal) throws Exception;

    /**
     * @用户访问量统计表-基础更新-null不更新
     * @param tblUserVisitAmountTotal 用户访问量统计表-用户访问量统计表
     * @return int 用户访问量统计表--更新条数
     * @throws Exception
     */
    public int updateByPrimaryKeySelectiveTblUserVisitAmountTotalMapper(TblUserVisitAmountTotal tblUserVisitAmountTotal) throws Exception;

    /**
     * @用户访问量统计表-基础更新
     * @param tblUserVisitAmountTotal 用户访问量统计表-用户访问量统计表
     * @return int 用户访问量统计表--更新条数
     * @throws Exception
     */
    public int updateByPrimaryKeyTblUserVisitAmountTotalMapper(TblUserVisitAmountTotal tblUserVisitAmountTotal) throws Exception;

    /**
     * @用户时效数据统计表-基础删除
     * @param totalId 统计ID
     * @return int 用户时效数据统计表--删除条数
     * @throws Exception
     */
    public int deleteByPrimaryKeyTblUserPeroftmDataTotalMapper(String totalId) throws Exception;

    /**
     * @用户时效数据统计表-基础插入
     * @param tblUserPeroftmDataTotal 用户时效数据统计表-用户时效数据统计表
     * @return int 用户时效数据统计表--插入条数
     * @throws Exception
     */
    public int insertTblUserPeroftmDataTotalMapper(TblUserPeroftmDataTotal tblUserPeroftmDataTotal) throws Exception;

    /**
     * @用户时效数据统计表-基础插入-null不更新
     * @param tblUserPeroftmDataTotal 用户时效数据统计表-用户时效数据统计表
     * @return int 用户时效数据统计表--插入条数
     * @throws Exception
     */
    public int insertSelectiveTblUserPeroftmDataTotalMapper(TblUserPeroftmDataTotal tblUserPeroftmDataTotal) throws Exception;

    /**
     * @用户时效数据统计表-基础插入批量
     * @param lstTblUserPeroftmDataTotal 用户时效数据统计表-用户时效数据统计表
     * @return int 用户时效数据统计表--插入条数
     * @throws Exception
     */
    public int insertBatchTblUserPeroftmDataTotalMapper(List<TblUserPeroftmDataTotal> lstTblUserPeroftmDataTotal) throws Exception;

    /**
     * @用户时效数据统计表-基础更新-null不更新
     * @param tblUserPeroftmDataTotal 用户时效数据统计表-用户时效数据统计表
     * @return int 用户时效数据统计表--更新条数
     * @throws Exception
     */
    public int updateByPrimaryKeySelectiveTblUserPeroftmDataTotalMapper(TblUserPeroftmDataTotal tblUserPeroftmDataTotal) throws Exception;

    /**
     * @用户时效数据统计表-基础更新
     * @param tblUserPeroftmDataTotal 用户时效数据统计表-用户时效数据统计表
     * @return int 用户时效数据统计表--更新条数
     * @throws Exception
     */
    public int updateByPrimaryKeyTblUserPeroftmDataTotalMapper(TblUserPeroftmDataTotal tblUserPeroftmDataTotal) throws Exception;

    /**
     * @用户时效数据表-基础删除
     * @param visitId 访问ID
     * @return int 用户时效数据表--删除条数
     * @throws Exception
     */
    public int deleteByPrimaryKeyTblUserPeroftmDataMapper(String visitId) throws Exception;

    /**
     * @用户时效数据表-基础插入
     * @param tblUserPeroftmData 用户时效数据表-用户时效数据表
     * @return int 用户时效数据表--插入条数
     * @throws Exception
     */
    public int insertTblUserPeroftmDataMapper(TblUserPeroftmData tblUserPeroftmData) throws Exception;

    /**
     * @用户时效数据表-基础插入-null不更新
     * @param tblUserPeroftmData 用户时效数据表-用户时效数据表
     * @return int 用户时效数据表--插入条数
     * @throws Exception
     */
    public int insertSelectiveTblUserPeroftmDataMapper(TblUserPeroftmData tblUserPeroftmData) throws Exception;

    /**
     * @用户时效数据表-基础插入批量
     * @param lstTblUserPeroftmData 用户时效数据表-用户时效数据表
     * @return int 用户时效数据表--插入条数
     * @throws Exception
     */
    public int insertBatchTblUserPeroftmDataMapper(List<TblUserPeroftmData> lstTblUserPeroftmData) throws Exception;

    /**
     * @用户时效数据表-基础更新-null不更新
     * @param tblUserPeroftmData 用户时效数据表-用户时效数据表
     * @return int 用户时效数据表--更新条数
     * @throws Exception
     */
    public int updateByPrimaryKeySelectiveTblUserPeroftmDataMapper(TblUserPeroftmData tblUserPeroftmData) throws Exception;

    /**
     * @用户时效数据表-基础更新
     * @param tblUserPeroftmData 用户时效数据表-用户时效数据表
     * @return int 用户时效数据表--更新条数
     * @throws Exception
     */
    public int updateByPrimaryKeyTblUserPeroftmDataMapper(TblUserPeroftmData tblUserPeroftmData) throws Exception;

    /**
     * @用户业务量统计表-基础删除
     * @param totalId 统计ID
     * @return int 用户业务量统计表--删除条数
     * @throws Exception
     */
    public int deleteByPrimaryKeyTblUserServiceAmountTotalMapper(String totalId) throws Exception;

    /**
     * @用户业务量统计表-基础插入
     * @param tblUserServiceAmountTotal 用户业务量统计表-用户业务量统计表
     * @return int 用户业务量统计表--插入条数
     * @throws Exception
     */
    public int insertTblUserServiceAmountTotalMapper(TblUserServiceAmountTotal tblUserServiceAmountTotal) throws Exception;

    /**
     * @用户业务量统计表-基础插入-null不更新
     * @param tblUserServiceAmountTotal 用户业务量统计表-用户业务量统计表
     * @return int 用户业务量统计表--插入条数
     * @throws Exception
     */
    public int insertSelectiveTblUserServiceAmountTotalMapper(TblUserServiceAmountTotal tblUserServiceAmountTotal) throws Exception;

    /**
     * @用户业务量统计表-基础插入批量
     * @param lstTblUserServiceAmountTotal 用户业务量统计表-用户业务量统计表
     * @return int 用户业务量统计表--插入条数
     * @throws Exception
     */
    public int insertBatchTblUserServiceAmountTotalMapper(List<TblUserServiceAmountTotal> lstTblUserServiceAmountTotal) throws Exception;

    /**
     * @用户业务量统计表-基础更新-null不更新
     * @param tblUserServiceAmountTotal 用户业务量统计表-用户业务量统计表
     * @return int 用户业务量统计表--更新条数
     * @throws Exception
     */
    public int updateByPrimaryKeySelectiveTblUserServiceAmountTotalMapper(TblUserServiceAmountTotal tblUserServiceAmountTotal) throws Exception;

    /**
     * @用户业务量统计表-基础更新
     * @param tblUserServiceAmountTotal 用户业务量统计表-用户业务量统计表
     * @return int 用户业务量统计表--更新条数
     * @throws Exception
     */
    public int updateByPrimaryKeyTblUserServiceAmountTotalMapper(TblUserServiceAmountTotal tblUserServiceAmountTotal) throws Exception;

}
