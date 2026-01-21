package com.cn.lnrcc.mshop.dba.mobile;

import java.util.Map;

import com.cn.lnrcc.mshop.bean.mobile.TblMarketClueMngWithBLOBs;
import com.cn.lnrcc.mshop.dba.mobile.base.MshopDbaMobileMarketMngTransBaseInterface;

/**
 * @金信微金融数据层手机端营销管理事务接口
 * @author 包洪利
 */
public interface MshopDbaMobileMarketMngTransInterface extends MshopDbaMobileMarketMngTransBaseInterface {

//    /** 金信微金融数据层手机端营销管理事务接口 */
//    @Reference(timeout = 120000)
//    private MshopDbaMobileMarketMngTransInterface mshopDbaMobileMarketMngTransInterface;
	
	/**
     * @数据层-营销微信推送统计表 数据统计
     * jiang66 2022-09-01 初版
	 * @return boolean 数据更新结果
	 * @throws Exception
	 */
	public boolean insertMarketWechatPushTotalData(String totalDate) throws Exception;
	
	/**
	 * @营销微信推送表 根据交易日期删除数据
	 * @param transDate 交易日期
	 * @param delCount 删除数量
	 * @return
	 * @throws Exception
	 */
	public boolean delWechatPushTblInfo(String transDate, int delCount) throws Exception;
	
	/**
	 * @更新:营销微信推送表-性能优化
	 * @return
	 * @throws Exception
	 */
	public int wechatPushPerformOptim() throws Exception;
	
	/**
	 * @根据压缩文件重新导入营销微信推送表
	 * @param bakDate 备份日期
	 * @return
	 * @throws Exception
	 */
	public boolean reInsertWechatPushTblInfo(String bakDate) throws Exception;
    
    /**
     * @插入营销线索数据
	 * @param clueOriginChannel 线索来源渠道
	 * @param clueType 线索类型
	 * @param userId 用户ID
	 * @param mpMarkeyClue 营销线索
	 * @return TblMarketClueMngWithBLOBs 数据插入结果
	 * @throws Exception
	 */
	public TblMarketClueMngWithBLOBs insertMarketClueData(String clueOriginChannel, String clueType, String userId,
			Map<String, Object> mpMarkeyClue) throws Exception;
    
    /**
     * @处理营销线索数据
	 * @param handleIdent 处理标识 1-领用 2-办理 3-放弃
	 * @param mpMarkeyClue 营销线索
	 * @return boolean 数据更新结果
	 * @throws Exception
	 */
	public Map<String, Object> handleMarketClueData(String handleIdent, Map<String, Object> mpMarkeyClue) throws Exception;
    
    /**
     * @更新营销线索数据
	 * @param clueId 线索ID
	 * @param clueStatus 更新条件 线索状态 0-已办理 1-新线索 2-待领用 3-待办理
	 * @param userId 用户ID
	 * @param mpMarkeyClue 营销线索
	 * @return boolean 数据更新结果
	 * @throws Exception
	 */
	public boolean updateMarketClueData(String clueId, String clueStatus, String userId, Map<String, Object> mpMarkeyClue) throws Exception;

	/**
     * @数据层-营销线索统计表 数据统计
     * @牟林 2022-12-01 初版
	 * @return boolean 数据更新结果
	 * @throws Exception
	 */
	public boolean insertMarketClueTotalData(String totalDate) throws Exception;
	
	/**
	 * @营销微信推送表 根据交易日期删除数据
	 * @param transDate 交易日期
	 * @param delCount 删除数量
	 * @return
	 * @throws Exception
	 */
	public boolean delTblMarketClueMng(String exeDate, int count) throws Exception;
	
	/**
	 * @更新:营销微信推送表-性能优化
	 * @return
	 * @throws Exception
	 */
	public int updateMarketClueMngOptim() throws Exception;
}
