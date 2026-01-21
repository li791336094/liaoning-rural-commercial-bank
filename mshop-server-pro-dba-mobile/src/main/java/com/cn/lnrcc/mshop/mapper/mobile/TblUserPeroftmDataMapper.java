package com.cn.lnrcc.mshop.mapper.mobile;

import java.util.List;
import java.util.Map;

import com.cn.lnrcc.mshop.bean.mobile.TblUserPeroftmData;

/**
 * @数据层--用户时效数据表--中间件
 * @author 包洪利
 * @version 1.0.0 包洪利 2022-08-09 初始版本
 */
public interface TblUserPeroftmDataMapper {

    /**
     * @用户时效数据表-基础查询
     * @param visitId 访问ID
     * @return TblUserPeroftmData 用户时效数据表
     */
    TblUserPeroftmData selectByPrimaryKey(String visitId);

    /**
     * @用户时效数据表-基础删除
     * @param visitId 访问ID
     * @return int 用户时效数据表--删除条数
     */
    int deleteByPrimaryKey(String visitId);

    /**
     * @用户时效数据表-基础插入
     * @param tblUserPeroftmData 用户时效数据表-用户时效数据表
     * @return int 用户时效数据表--插入条数
     */
    int insert(TblUserPeroftmData tblUserPeroftmData);

    /**
     * @用户时效数据表-基础插入-null不更新
     * @param tblUserPeroftmData 用户时效数据表-用户时效数据表
     * @return int 用户时效数据表--插入条数
     */
    int insertSelective(TblUserPeroftmData tblUserPeroftmData);

    /**
     * @用户时效数据表-基础插入批量
     * @param lstTblUserPeroftmData 用户时效数据表-用户时效数据表
     * @return int 用户时效数据表--插入条数
     */
    int insertBatch(List<TblUserPeroftmData> lstTblUserPeroftmData);

    /**
     * @用户时效数据表-基础更新-null不更新
     * @param tblUserPeroftmData 用户时效数据表-用户时效数据表
     * @return int 用户时效数据表--更新条数
     */
    int updateByPrimaryKeySelective(TblUserPeroftmData tblUserPeroftmData);

    /**
     * @用户时效数据表-基础更新
     * @param tblUserPeroftmData 用户时效数据表-用户时效数据表
     * @return int 用户时效数据表--更新条数
     */
    int updateByPrimaryKey(TblUserPeroftmData tblUserPeroftmData);
    
    /**
     * @查询:用户时效数据统计表-分组统计查询
     * @param queryMap 分组查询参数
     * @return list 分组查询结果
     */
    List<Map<String, Object>> selectUserPeroftmTotalByGroup(Map<String, Object> queryMap);
    
    /**
     * @查询:用户时效数据表-指定条件分组查询
     * @param queryMap 分组查询参数
     * @return list 分组查询结果
     */
    List<Map<String, Object>> selectUserServiceTotalByGroupCondit(Map<String, Object> queryMap);
    
	/** 
     * @查询:用户时效数据表-查询符合条件的营销产品客户数据
     * @param queryMap 查询参数 
     * @return 营销产品客户数据
     */
    List<Map<String, Object>> selectMarketProductCustDataByDynamicCondit(Map<String, Object> queryMap);
    
	/** 
     * @查询:用户时效数据表-查询符合条件的营销产品客户数据详情
     * @param queryMap 查询参数 
     * @return 营销产品客户数据
     */
    List<Map<String, Object>> selectMarketProductCustDataDetailsByDynamicCondit(Map<String, Object> queryMap);
    
    /**
     * @时效统计表-基础查询
	 * @param totalDate 统计日期
	 * @param wechatAppId 微信小程序ID
	 * @param artifOrg 法人机构
	 * @param outletsOrg 网点机构
	 * @param custMngId 客户经理ID
     * @return 
     */
    List<Map<String, Object>> selectUserPeroftmTotal(Map<String, Object> queryMap);
    
    /**
     * @查询用户时效数据表-备份查询
	 * @author zhangxiang
	 * @version v1.0 2022-12-08
     * @param queryMap 查询参数
     * @return 
     */
    List<TblUserPeroftmData> selectBackUpByRow(Map<String, Object> queryMap);
    
    /**
     * @删除:用户时效数据表-根据日期删除 
 	 * @author zhangxiang
	 * @version v1.0 2022-12-08
     * @param mpParam
     * @return int 用户时效数据表--删除条数
     */
	int deleteInfoByTotalDate(Map<String, Object> mpParam);
	
	/**
	 * @更新:用户时效数据表-性能优化
	 * @author zhangxiang
	 * @version v1.0 2022-12-08
	 * @return 
	 */
	int updatePeroftmDataOptim();
    
    /**
     * @查询:用户时效数据表-访问日期查询
     * @param queryMap
     * @return
     */
    int selectCountByVisitDate(Map<String, String> queryMap);

    /**
     * @用户时效数据表-基础插入批量备份恢复
     * @param lstTblUserPeroftmData 用户时效数据表-用户时效数据表
     * @return int 用户时效数据表--插入条数
     */
    int insertBatchBak(List<TblUserPeroftmData> lstTblUserPeroftmData);
}