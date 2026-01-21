package com.cn.lnrcc.mshop.dba.mobile.base;

import com.cn.lnrcc.mshop.bean.mobile.ImBranch;
import com.cn.lnrcc.mshop.bean.mobile.ImNetworkWithBLOBs;
import java.math.BigDecimal;

/**
 * @金信微金融数据层手机端机构管理基础接口
 * @author 包洪利
 */
public interface MshopDbaMobileOrgMngSelectBaseInterface {

    /**
     * @网点表-基础查询
     * @param networkId 网点编号
     * @return ImNetworkWithBLOBs 网点表--数据块实体
     * @throws Exception
     */
    public ImNetworkWithBLOBs selectByPrimaryKeyImNetworkMapper(BigDecimal networkId) throws Exception;

    /**
     * @机构表-基础查询
     * @param brhId 机构id
     * @return ImBranch 机构表
     * @throws Exception
     */
    public ImBranch selectByPrimaryKeyImBranchMapper(String brhId) throws Exception;

}
