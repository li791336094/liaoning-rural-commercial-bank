package com.cn.lnrcc.mshop.dba.mobile;

import com.cn.lnrcc.mshop.dba.mobile.base.*;

/**
 * @金信微金融数据层手机端排队管理事务接口
 * @author 包洪利
 */
public interface MshopDbaMobileLiveUpMngTransInterface extends MshopDbaMobileLiveUpMngTransBaseInterface {

//    /** 金信微金融数据层手机端排队管理事务接口 */
//    @Reference(timeout = 120000)
//    private MshopDbaMobileLiveUpMngTransInterface mshopDbaMobileLiveUpMngTransInterface;
	
	/**
	 * @根据取号日期删除客户实时取号表信息
	 * @param takenmDate 取号日期
	 * @param delCount 删除数量
	 * @return
	 * @throws Exception
	 */
	public boolean delCustRtimeTakenmTblInfo(String takenmDate, int delCount) throws Exception;
	
	/**
	 * @更新:客户实时取号表-性能优化
	 * @return
	 * @throws Exception
	 */
	public int custRtimeTakenmPerformOptim() throws Exception;
	
	/**
	 * @根据压缩文件重新导入客户实时取号表
	 * @param bakDate 备份日期
	 * @return
	 * @throws Exception
	 */
	public boolean reInsertRtimeTakenmTblInfo(String bakDate) throws Exception;

}
