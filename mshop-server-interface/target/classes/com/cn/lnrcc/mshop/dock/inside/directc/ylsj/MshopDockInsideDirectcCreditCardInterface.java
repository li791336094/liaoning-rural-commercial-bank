package com.cn.lnrcc.mshop.dock.inside.directc.ylsj;

import java.util.Map;

/**
 * @金信微金融--对接服务层--内部直连--银联信用卡--服务接口
 * @author yujiao
 */
public interface MshopDockInsideDirectcCreditCardInterface {
    /**
     * .
     * Description  获取信用卡账户信息
     *
     * @param mpParam 入参
     * @return java.util.Map<java.lang.String, java.lang.Object>
     * @Author Yu Jiao
     * @Date 2024/9/5 13:29
     */
    Map<String, Object> getCreditCardAcctInfo(Map<String, Object> mpParam) throws Exception;

    /**
     * .
     * Description 获取信用卡历史账单信息
     *
     * @param mpParam 入参
     * @return java.util.Map<java.lang.String, java.lang.Object>{cardNoTokenId	签约卡号唯一标识；secCheckIdent	安全校验标识；billYearMonth 	账单年月}
     * @Author Yu Jiao
     * @Date 2024/9/6 10:47
     */
    Map<String, Object> getCreditCardHistoryBillInfo(Map<String, Object> mpParam) throws Exception;

    /**
     * .
     * Description  获取信用卡账单明细列表（分页）
     * @Author  Yu Jiao
     * @Date  2024/9/6 13:42
     * @param mpParam 入参{cardNoTokenId	签约卡号唯一标识；
     * secCheckIdent	安全校验标识；
     * billYearMonth 	账单年月；
     * pagingMark 	翻页标志；
     * entryDate 	入账日期；
     * recordDate 	记录日期；
     * conTime 	消费时间；
     * transSeqNo 	交易流水号}
     * @return java.util.Map<java.lang.String,java.lang.Object>
     */
    Map<String, Object> getCreditCardHistoryBillDetailedList(Map<String, Object> mpParam) throws Exception;
}
