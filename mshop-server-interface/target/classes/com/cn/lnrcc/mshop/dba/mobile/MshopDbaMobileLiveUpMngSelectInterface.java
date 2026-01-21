package com.cn.lnrcc.mshop.dba.mobile;

import java.util.Map;

import com.cn.lnrcc.mshop.bean.mobile.TblCustRtimeTakenm;
import com.cn.lnrcc.mshop.dba.mobile.base.MshopDbaMobileLiveUpMngSelectBaseInterface;

/**
 * @金信微金融数据层手机端排队管理接口
 * @author 包洪利
 */
public interface MshopDbaMobileLiveUpMngSelectInterface extends MshopDbaMobileLiveUpMngSelectBaseInterface {

//    /** 金信微金融数据层手机端排队管理接口 */
//    @Reference(timeout = 120000)
//    private MshopDbaMobileLiveUpMngSelectInterface mshopDbaMobileLiveUpMngSelectInterface;
	
	/**
	 * @根据机构号获取实时排队信息列表
	 * @param orgNo 机构号
	 * @param custMngNo 客户经理号 允许为空
	 * @param takenmDate 取号日期
	 * @param liveupStatus 排队状态 为空时返回排队中和已经办理的信息
	 * @return
	 * @throws Exception
	 */
	public Map<String, Object> getRtimeLiveUpInfoList(String orgNo, String custMngNo, String takenmDate, String liveupStatus) throws Exception;
	
	/**
	 * @根据机构号和柜面参数查询客户实时取号信息
	 * @param orgNo 机构号
	 * @param liveupNo 客户经理号 允许为空
	 * @param queuenmCheckc 取号日期
	 * @return TblCustRtimeTakenm
	 * @throws Exception
	 */
	public TblCustRtimeTakenm getCustRtimeTakenmInfoByOrgFtsParam(String orgNo, String liveupNo, String queuenmCheckc) throws Exception;

	/**
	 * 备份-客户实时取号表-数据备份
	 * @author jiang66
	 * @version v1.0 2022-09-06
	 * @param visitDate 要备份的数据日期
	 * @param bakCount 一次备份条目数
	 * @return
	 * @throws Exception
	 */
	public boolean  backUpRtimeTakenmData(String takenmDate, int bakCount) throws Exception;
	
	
	/**
	 * 备份-客户实时取号表-数仓备份
	 * @author jiang66
	 * @version v1.0 2022-10-08
	 * @param visitDate 要备份的数据日期
	 * @return
	 * @throws Exception
	 */
	public boolean  backUpRtimeTakenmDataStorage(String takenmDate) throws Exception;
}
