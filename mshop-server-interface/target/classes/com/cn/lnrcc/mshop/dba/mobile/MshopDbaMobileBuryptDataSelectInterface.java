package com.cn.lnrcc.mshop.dba.mobile;

import java.util.List;
import java.util.Map;

import com.cn.lnrcc.mshop.bean.mobile.TblUserServiceAmount;
import com.cn.lnrcc.mshop.dba.mobile.base.MshopDbaMobileBuryptDataSelectBaseInterface;

/**
 * @金信微金融数据层手机端埋点数据接口
 * @author 包洪利
 */
public interface MshopDbaMobileBuryptDataSelectInterface extends MshopDbaMobileBuryptDataSelectBaseInterface {

//    /** 金信微金融数据层手机端埋点数据接口 */
//    @Reference(timeout = 120000)
//    private MshopDbaMobileBuryptDataSelectInterface mshopDbaMobileBuryptDataSelectInterface;

    /**
     * @查询:用户访问量表-最新用户信息
     * @param visitDate 访问日期
     * @param startCount 开始行（大于0并且包含当前行）
     * @param returnCount 返回条数
     * @return
     */
	public List<Map<String, Object>> selectUserInfoByVisitDate(String visitDate,
			int startCount, int returnCount) throws Exception;
	
	/**
	 * 备份-用户访问数据备份
	 * @author jiang66
	 * @version v1.0
	 * @param totalDate 要备份的数据日期
	 * @param bakCount 一次备份条目数
	 * @return
	 * @throws Exception
	 */
	public boolean  backUpUserVisitData(String totalDate, int bakCount) throws Exception;
	
	/**
	 * @获取用户访问统计信息
	 * @param totalDate 统计日期
	 * @param wechatAppId 微信小程序I
	 * @param artifOrg 法人机构
	 * @param outletsOrg 网点机构
	 * @param custMngId 客户经理ID
	 * @return
	 * @throws Exception
	 */
	public Map<String, Object> getUserVisitTotalInfo(String totalDate, String wechatAppId, String artifOrg, String outletsOrg, String custMngId) throws Exception;
	
	/**
	 * @获取业务统计量信息
	 * @author 牟林
	 * @param totalDate 统计日期
	 * @param wechatAppId 微信小程序ID
	 * @param artifOrg 法人机构
	 * @param outletsOrg 网点机构
	 * @param custMngId 客户经理ID
	 * @return
	 * @throws Exception
	 */
	public Map<String, Object> getServiceTotalInfo(String totalDate, String wechatAppId, String artifOrg, String outletsOrg, String custMngId) throws Exception;
	
	/**
	 * 备份-用户业务数据备份
	 * @author jiang66 
	 * @version v1.0 2022-11-02
	 * @param visitDate 要备份的数据日期
	 * @param bakCount 一次备份条目数
	 * @return
	 * @throws Exception
	 */
	public boolean  backUpUserServiceData(String visitDate, int bakCount) throws Exception;
	
	/**
	 * @获取活跃客户数据
	 * @param wechatAppId 微信小程序ID
	 * @param artifOrg 法人机构
	 * @param outletsOrg 网点机构
	 * @param mpClueRule 线索规则
	 * @return
	 * @throws Exception
	 */
	public Map<String, Object> getActiveCustData(String wechatAppId, String artifOrg, 
			String outletsOrg, Map<String, Object> mpClueRule) throws Exception;
	
	/**
	 * @获取客户营销产品数据
	 * @param wechatAppId 微信小程序ID
	 * @param artifOrg 法人机构
	 * @param outletsOrg 网点机构
	 * @param mpClueRule 线索规则
	 * @return
	 * @throws Exception
	 */
	public Map<String, Object> getCustMarketProductData(String wechatAppId, String artifOrg, 
			String outletsOrg, Map<String, Object> mpClueRule) throws Exception;
	
	/**
	 * @获取活跃客户数据详情
	 * @param wechatAppId 微信小程序ID
	 * @param wechatOpenId 微信OPENID
	 * @param artifOrg 法人机构
	 * @param outletsOrg 网点机构
	 * @param custMngId 客户经理ID
	 * @param mpClueRule 线索规则
	 * @return
	 * @throws Exception
	 */
	public Map<String, Object> getActiveCustDataDetails(String wechatAppId, String wechatOpenId, String artifOrg, 
			String outletsOrg, String custMngId, Map<String, Object> mpClueRule) throws Exception;
	
	/**
	 * @获取营销产品客户数据详情
	 * @param wechatAppId 微信小程序ID
	 * @param wechatOpenId 微信OPENID
	 * @param artifOrg 法人机构
	 * @param outletsOrg 网点机构
	 * @param custMngId 客户经理ID
	 * @param mpClueRule 线索规则
	 * @return
	 * @throws Exception
	 */
	public Map<String, Object> getMarketProductCustDataDetails(String wechatAppId, String wechatOpenId, String artifOrg, 
			String outletsOrg, String custMngId, Map<String, Object> mpClueRule) throws Exception;
	/**
	 * @备份-用户时效数据表备份
	 * @author zhangxiang
	 * @version v1.0 2022-12-08
	 * @param visitDate 要备份的数据日期
	 * @param bakCount  一次备份条目数
	 * @return
	 * @throws IOException
	 * @throws Exception
	 */
	public boolean backUpUserPeroftmData(String visitDate, int count) throws Exception;
	
	/**
	 * @根据日期和统计分类获取数字化转型数据统计条数
	 * @param totalDate 统计日期-yyyyMMdd
	 * @param totalClassify 统计分类 1001-营销任务线索、1002-存款产品、1003贷款产品
	 * @return 统计条数
	 * @throws Exception
	 */
	public int getNumTransfDataTotalItemCount(String totalDate, String totalClassify) throws Exception;
	
	/**
	 * @获取数字转型统计信息
	 * @author 牟林
	 * @param totalDate 统计日期
	 * @param wechatAppId 微信小程序ID
	 * @param artifOrg 法人机构
	 * @param outletsOrg 网点机构
	 * @param custMngId 客户经理ID
	 * @param typeName 类别名称
	 * @param totalClassify 统计分类 1001-营销任务线索 1002-存款产品 1003贷款产品 
	 * @param startDate 开始时间 
	 * @param totalIdent 统计标识 0-机构 1-人员 2-产品
	 * @return
	 * @throws Exception
	 */
	public Map<String, Object> getNumTransfDataTotalInfo(String totalDate, String wechatAppId, String artifOrg, String outletsOrg, 
			String custMngId, String typeName, String totalClassify, String startDate, String totalIdent) throws Exception;
	
	/**
	 * @获取客户经理业务量列表
	 * @param networkId 网点ID
	 * @return
	 * @throws Exception
	 */
	public Map<String, Object> getCustMngServiceAmountList(long networkId) throws Exception;

    /**
     * @查询:用户业务量表-根据微信用户和业务类型查询最近一条埋点信息
     * @param wechatAppId 微信AppId
     * @param wechatOpenId 用户OpenId
     * @param serviceType 业务类型
     * @param startDate 统计开日日期
     * @param endDate 统计结束日期
     * @param TblUserServiceAmount
     * @return
     */
	public TblUserServiceAmount getLateOneItemBuryptInfo(String wechatAppId, 
			String wechatOpenId, String serviceType, String startDate, String endDate) throws Exception;
	
}
