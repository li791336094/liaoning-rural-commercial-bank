package com.cn.lnrcc.mshop.mapper.mobile;

import java.util.List;
import java.util.Map;

import com.cn.lnrcc.mshop.bean.mobile.TblUserPeroftmDataTotal;

/**
 * @数据层--用户时效数据统计表--中间件
 * @author 包洪利
 * @version 1.0.0 包洪利 2022-08-15 初始版本
 */
public interface TblUserPeroftmDataTotalMapper {

    /**
     * @用户时效数据统计表-基础查询
     * @param totalId 统计ID
     * @return TblUserPeroftmDataTotal 用户时效数据统计表
     */
    TblUserPeroftmDataTotal selectByPrimaryKey(String totalId);

    /**
     * @用户时效数据统计表-基础删除
     * @param totalId 统计ID
     * @return int 用户时效数据统计表--删除条数
     */
    int deleteByPrimaryKey(String totalId);

    /**
     * @用户时效数据统计表-基础插入
     * @param tblUserPeroftmDataTotal 用户时效数据统计表-用户时效数据统计表
     * @return int 用户时效数据统计表--插入条数
     */
    int insert(TblUserPeroftmDataTotal tblUserPeroftmDataTotal);

    /**
     * @用户时效数据统计表-基础插入-null不更新
     * @param tblUserPeroftmDataTotal 用户时效数据统计表-用户时效数据统计表
     * @return int 用户时效数据统计表--插入条数
     */
    int insertSelective(TblUserPeroftmDataTotal tblUserPeroftmDataTotal);

    /**
     * @用户时效数据统计表-基础插入批量
     * @param lstTblUserPeroftmDataTotal 用户时效数据统计表-用户时效数据统计表
     * @return int 用户时效数据统计表--插入条数
     */
    int insertBatch(List<TblUserPeroftmDataTotal> lstTblUserPeroftmDataTotal);

    /**
     * @用户时效数据统计表-基础更新-null不更新
     * @param tblUserPeroftmDataTotal 用户时效数据统计表-用户时效数据统计表
     * @return int 用户时效数据统计表--更新条数
     */
    int updateByPrimaryKeySelective(TblUserPeroftmDataTotal tblUserPeroftmDataTotal);

    /**
     * @用户时效数据统计表-基础更新
     * @param tblUserPeroftmDataTotal 用户时效数据统计表-用户时效数据统计表
     * @return int 用户时效数据统计表--更新条数
     */
    int updateByPrimaryKey(TblUserPeroftmDataTotal tblUserPeroftmDataTotal);
    
    /**
     * @查询:用户时效数据统计表-分组查询
     * @param queryMap 分组查询参数
     * @return list 分组查询结果
     */
    List<Map<String, Object>> selectUserPeroftmDataTotalByGroup(Map<String, Object> queryMap);
    
    /**
     * @查询:用户时效数据统计表-指定条件分组查询
     * @param queryMap 分组查询参数
     * @return list 分组查询结果
     */
    List<Map<String, Object>> selectUserPeroftmDataTotalByGroupCondit(Map<String, Object> queryMap);
    
    /**
     * @用户时效数据统计表-根据统计日期查询
     * @param queryMap
     * @return
     */
    int selectCountByTotalDate(Map<String, String> queryMap);
    
    /**
     * @时效统计表-基础查询
	 * @param wechatAppId 微信小程序ID
	 * @param artifOrg 法人机构
	 * @param outletsOrg 网点机构
	 * @param custMngId 客户经理ID
     * @return 
     */
    List<Map<String, Object>> selectUserPeroftmTotal(Map<String, Object> queryMap);
}