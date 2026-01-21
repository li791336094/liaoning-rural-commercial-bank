package com.cn.lnrcc.mshop.dba.mobile.base;

import com.cn.lnrcc.mshop.bean.mobile.TblNumTransfDataTotal;
import com.cn.lnrcc.mshop.bean.mobile.TblUserPeroftmData;
import com.cn.lnrcc.mshop.bean.mobile.TblUserPeroftmDataTotal;
import com.cn.lnrcc.mshop.bean.mobile.TblUserServiceAmount;
import com.cn.lnrcc.mshop.bean.mobile.TblUserServiceAmountTotal;
import com.cn.lnrcc.mshop.bean.mobile.TblUserVisitAmount;
import com.cn.lnrcc.mshop.bean.mobile.TblUserVisitAmountTotal;

/**
 * @金信微金融数据层手机端埋点数据基础接口
 * @author 包洪利
 */
public interface MshopDbaMobileBuryptDataSelectBaseInterface {

    /**
     * @用户业务量表-基础查询
     * @param visitId 访问ID
     * @return TblUserServiceAmount 用户业务量表
     * @throws Exception
     */
    public TblUserServiceAmount selectByPrimaryKeyTblUserServiceAmountMapper(String visitId) throws Exception;

    /**
     * @数字转型数据统计表-基础查询
     * @param totalId 统计ID
     * @return TblNumTransfDataTotal 数字转型数据统计表
     * @throws Exception
     */
    public TblNumTransfDataTotal selectByPrimaryKeyTblNumTransfDataTotalMapper(String totalId) throws Exception;

    /**
     * @用户访问量表-基础查询
     * @param visitId 访问ID
     * @return TblUserVisitAmount 用户访问量表
     * @throws Exception
     */
    public TblUserVisitAmount selectByPrimaryKeyTblUserVisitAmountMapper(String visitId) throws Exception;

    /**
     * @用户访问量统计表-基础查询
     * @param totalId 统计ID
     * @return TblUserVisitAmountTotal 用户访问量统计表
     * @throws Exception
     */
    public TblUserVisitAmountTotal selectByPrimaryKeyTblUserVisitAmountTotalMapper(String totalId) throws Exception;

    /**
     * @用户时效数据统计表-基础查询
     * @param totalId 统计ID
     * @return TblUserPeroftmDataTotal 用户时效数据统计表
     * @throws Exception
     */
    public TblUserPeroftmDataTotal selectByPrimaryKeyTblUserPeroftmDataTotalMapper(String totalId) throws Exception;

    /**
     * @用户时效数据表-基础查询
     * @param visitId 访问ID
     * @return TblUserPeroftmData 用户时效数据表
     * @throws Exception
     */
    public TblUserPeroftmData selectByPrimaryKeyTblUserPeroftmDataMapper(String visitId) throws Exception;

    /**
     * @用户业务量统计表-基础查询
     * @param totalId 统计ID
     * @return TblUserServiceAmountTotal 用户业务量统计表
     * @throws Exception
     */
    public TblUserServiceAmountTotal selectByPrimaryKeyTblUserServiceAmountTotalMapper(String totalId) throws Exception;

}
