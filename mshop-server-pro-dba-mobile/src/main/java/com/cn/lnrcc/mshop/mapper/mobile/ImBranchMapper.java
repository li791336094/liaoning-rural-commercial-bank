package com.cn.lnrcc.mshop.mapper.mobile;

import java.util.List;
import com.cn.lnrcc.mshop.bean.mobile.ImBranch;

/**
 * @数据层--机构表--中间件
 * @author 包洪利
 * @version 1.0.0 包洪利 2022-06-29 初始版本
 */
public interface ImBranchMapper {

    /**
     * @机构表-基础查询
     * @param brhId 机构id
     * @return ImBranch 机构表
     */
    ImBranch selectByPrimaryKey(String brhId);

    /**
     * @机构表-基础删除
     * @param brhId 机构id
     * @return int 机构表--删除条数
     */
    int deleteByPrimaryKey(String brhId);

    /**
     * @机构表-基础插入
     * @param imBranch 机构表-机构表
     * @return int 机构表--插入条数
     */
    int insert(ImBranch imBranch);

    /**
     * @机构表-基础插入-null不更新
     * @param imBranch 机构表-机构表
     * @return int 机构表--插入条数
     */
    int insertSelective(ImBranch imBranch);

    /**
     * @机构表-基础插入批量
     * @param lstImBranch 机构表-机构表
     * @return int 机构表--插入条数
     */
    int insertBatch(List<ImBranch> lstImBranch);

    /**
     * @机构表-基础更新-null不更新
     * @param imBranch 机构表-机构表
     * @return int 机构表--更新条数
     */
    int updateByPrimaryKeySelective(ImBranch imBranch);

    /**
     * @机构表-基础更新
     * @param imBranch 机构表-机构表
     * @return int 机构表--更新条数
     */
    int updateByPrimaryKey(ImBranch imBranch);
}