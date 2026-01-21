package com.cn.lnrcc.mshop.dba.mobile.base;

import com.cn.lnrcc.mshop.bean.mobile.ImFollow;
import com.cn.lnrcc.mshop.bean.mobile.ImManager;
import com.cn.lnrcc.mshop.bean.mobile.ImNetworkWithBLOBs;
import java.math.BigDecimal;

/**
 * @金信微金融数据层手机端网点管理基础接口
 * @author 包洪利
 */
public interface MshopDbaMobileOutletsMngSelectBaseInterface {

    /**
     * @网点表-基础查询
     * @param networkId 网点编号
     * @return ImNetworkWithBLOBs 网点表--数据块实体
     * @throws Exception
     */
    public ImNetworkWithBLOBs selectByPrimaryKeyImNetworkMapper(BigDecimal networkId) throws Exception;

    /**
     * @客户关注客户经理表-基础查询
     * @param followId 待办事项编号
     * @return ImFollow 客户关注客户经理表
     * @throws Exception
     */
    public ImFollow selectByPrimaryKeyImFollowMapper(BigDecimal followId) throws Exception;

    /**
     * @客户经理表-基础查询
     * @param managerId 客户经理编号
     * @return ImManager 客户经理表
     * @throws Exception
     */
    public ImManager selectByPrimaryKeyImManagerMapper(BigDecimal managerId) throws Exception;

}
