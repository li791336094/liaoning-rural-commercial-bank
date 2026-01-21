package com.cn.lnrcc.mshop.dba.mobile;

import java.util.HashMap;
import java.util.Map;

import com.cn.lnrcc.mshop.common.MessageConst;
import com.cn.lnrcc.mshop.common.RedisKeyConst;
import com.cn.lnrcc.mshop.dba.mobile.base.*;

/**
 * @金信微金融数据层手机端机构管理接口
 * @author 包洪利
 */
public interface MshopDbaMobileOrgMngSelectInterface extends MshopDbaMobileOrgMngSelectBaseInterface {

//    /** 金信微金融数据层手机端机构管理接口 */
//    @Reference(timeout = 120000)
//    private MshopDbaMobileOrgMngSelectInterface mshopDbaMobileOrgMngSelectInterface;
	
	/**
	 * @根据机构号获取机构信息
	 * @param orgNo 机构号
	 * @return
	 * @throws Exception
	 */
	public Map<String, Object> getOrgInfoByOrgNo(String orgNo) throws Exception;
	
	/**
	 * @根据法人机构或者网点机构获取机构信息
	 * @param artifOrg 法人机构
	 * @param outletsOrg 网点机构
	 * @return
	 * @throws Exception
	 */
	public Map<String, Object> getOrgInfoByArtifAndOutletsOrg(String artifOrg, String outletsOrg) throws Exception;
	
	/**
	 * @根据所属支行编号获取网点信息
	 * @param branchId 所属支行编号
	 * @return
	 * @throws Exception
	 */
	public Map<String, Object> getOutletsInfoByBranchId(String branchId) throws Exception;

}
