package com.cn.lnrcc.mshop.dba.mobile;

import java.util.Map;

import com.cn.lnrcc.mshop.dba.mobile.base.MshopDbaMobileBuryptDataTransBaseInterface;

/**
 * @金信微金融数据层手机端埋点数据事务接口
 * @author 包洪利
 */
public interface MshopDbaMobileBuryptDataTransInterface extends MshopDbaMobileBuryptDataTransBaseInterface {

//    /** 金信微金融数据层手机端埋点数据事务接口 */
//    @Reference(timeout = 120000)
//    private MshopDbaMobileBuryptDataTransInterface mshopDbaMobileBuryptDataTransInterface;
	
	/**
     * @数据层-微信客户埋点数据上送
     * jiang66 2022-08-10 初版
	 * @param mpParam 客户埋点数据请求参数
	 * @return boolean 数据更新结果
	 * @throws Exception
	 */
	public boolean insertBuryptData(Map<String, Object> mpParam) throws Exception;
	
	/**
     * @数据层-微信用户访问量统计表 数据统计
     * jiang66 2022-08-18 初版
	 * @return boolean 数据更新结果
	 * @throws Exception
	 */
	public boolean insertWechatUserVisitTotalData(String totalDate) throws Exception;
	
	/**
     * @数据层-微信用户业务量统计表 数据统计
     * jiang66 2022-08-18 初版
	 * @return boolean 数据更新结果
	 * @throws Exception
	 */
	public boolean insertWechatUserServiceTotalData(String totalDate) throws Exception;

	/**
     * @数据层-微信用户时效数据统计表 数据统计
     * jiang66 2022-08-19 初版
	 * @return boolean 数据更新结果
	 * @throws Exception
	 */
	public boolean insertWechatUserPeroftmTotalData(String totalDate) throws Exception;
	
	/**
	 * @根据访问日期删除客户访问记录
	 * @param visitDate 访问日期
	 * @param delCount 删除数量
	 * @return
	 * @throws Exception
	 */
	public boolean delUserVisitAmountTblInfo(String visitDate, int delCount) throws Exception;
	
	/**
	 * @根据压缩文件重新导入客户访问记录
	 * @param bakDate 备份日期
	 * @return
	 * @throws Exception
	 */
	public boolean reInsertUserVisitAmountTblInfo(String bakDate) throws Exception;
	
	/**
	 * @更新:用户访问量表-性能优化
	 * @return
	 * @throws Exception
	 */
	public int userVisitPerformOptim() throws Exception;
	
	/**
	 * @根据访问日期删除客户业务记录
	 * @param visitDate 访问日期
	 * @param delCount 删除数量
	 * @return
	 * @throws Exception
	 */
	public boolean delUserServiceAmountTblInfo(String visitDate, int delCount) throws Exception;
	
	/**
	 * @更新:用户业务量表-性能优化
	 * @return
	 * @throws Exception
	 */
	public int userServicePerformOptim() throws Exception;
	
	/**
	 * @根据压缩文件重新导入客户业务记录
	 * @param bakDate 备份日期
	 * @return
	 * @throws Exception
	 */
	public boolean reInsertUserServiceAmountTblInfo(String bakDate) throws Exception;
	
	/**
	 * @获取用户时效数据统计量信息
	 * @author 牟林
	 * @param totalDate 统计日期
	 * @param wechatAppId 微信小程序ID
	 * @param artifOrg 法人机构
	 * @param outletsOrg 网点机构
	 * @param custMngId 客户经理ID
	 * @return
	 * @throws Exception
	 */
	public Map<String, Object> getUserPeroftmTotalInfo(String totalDate,String wechatAppId, String artifOrg, String outletsOrg, String custMngId) throws Exception;
	
	/**
	 * @根据统计日期删除用户时效数据表
	 * @author zhangxiang
	 * @version v1.0 2022-12-08
	 * @param totalDate 统计日期
	 * @param delCount 删除数量
	 * @return 
	 * @throws Exception
	 */
	public boolean delUserPeroftmData(String totalDate, int delCount) throws Exception;
	
	/**
	 * @更新:用户时效数据表-性能优化
	 * @return
	 */
	public int updatePeroftmDataOptim();
	
	/**
	 * @根据压缩文件重新导入客户业务记录
	 * @param bakDate 备份日期
	 * @return
	 * @throws Exception
	 */
	public boolean reInsertUserPeroftmDataTblInfo(String bakDate) throws Exception;
	
	/**
     * @数据层-数字转型数据统计表  数据统计
     * @王慧 2023-03-02 初版
	 * @return boolean 数据更新结果
	 * @throws Exception
	 */
	public boolean insertTblNumTransfDataTotal(String totalDate) throws Exception;

}
