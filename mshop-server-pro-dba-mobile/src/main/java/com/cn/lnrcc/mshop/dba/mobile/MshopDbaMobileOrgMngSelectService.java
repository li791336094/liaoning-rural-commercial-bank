package com.cn.lnrcc.mshop.dba.mobile;

import java.util.HashMap;
import java.util.Map;

import org.apache.dubbo.config.annotation.Reference;
import org.apache.dubbo.config.annotation.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import com.cn.lnrcc.mshop.config.DbaMobileConfig;
import com.cn.lnrcc.mshop.plug.redis.CacheInterface;
import com.cn.lnrcc.mshop.bean.mobile.ImBranch;
import com.cn.lnrcc.mshop.bean.mobile.ImNetworkWithBLOBs;
import com.cn.lnrcc.mshop.common.MessageConst;
import com.cn.lnrcc.mshop.common.RedisKeyConst;
import com.cn.lnrcc.mshop.config.DbaMobileConfig;
import com.cn.lnrcc.mshop.dba.mobile.base.*;

/**
 * @金信微金融数据层手机端机构管理业务层
 * @author 包洪利
 */
@Service(interfaceClass = MshopDbaMobileOrgMngSelectInterface.class, timeout = 120000)
@Component
public class MshopDbaMobileOrgMngSelectService extends MshopDbaMobileOrgMngSelectBaseService implements MshopDbaMobileOrgMngSelectInterface {

    private final static Logger logger = LoggerFactory.getLogger(MshopDbaMobileOrgMngSelectService.class);

    /** 数据层--mshop数据层手机端服务群配置 */
    @Autowired
    private DbaMobileConfig dbaMobileConfig;

    /** Redis缓存服务 */
    @Reference(timeout = 120000)
    private CacheInterface cacheInterface;
	
	/**
	 * @根据机构号获取机构信息
	 * @param orgNo 机构号
	 * @return
	 * @throws Exception
	 */
	public Map<String, Object> getOrgInfoByOrgNo(String orgNo) throws Exception {

        logger.info("根据机构号获取机构信息业务开始--orgNo:" + orgNo);
		Map<String, Object> mpResp = new HashMap<String, Object>();
		
		Object obj = cacheInterface.get(RedisKeyConst.DBA_MOBILE_ORG_INFO_KEY + orgNo);
		if (obj == null) {
			ImBranch imBranch = super.selectByPrimaryKeyImBranchMapper(orgNo);
			if (imBranch == null) {
		        logger.info(MessageConst.RETURN_MSG_2000000003);
				mpResp.put("errorCode", MessageConst.RETURN_CODE_1);
				mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000000003);
		        return mpResp;
			} else {
				// 机构中文名称
				mpResp.put("orgCnName", imBranch.getBrhName());
				// 法人机构号
				mpResp.put("artifOrgNo", imBranch.getBrhParentid());
				// 法人机构中文名称
				mpResp.put("artifOrgCnName", imBranch.getBrhFrenminc());
				// 法人代码
				mpResp.put("artifCode", imBranch.getBrhFarendma());
				// 机构网点简称
				mpResp.put("orgOutletsShortName", imBranch.getBrhShortname());
				// 机构网点地址
				mpResp.put("orgOutletsAddr", imBranch.getBrhAddress());
				// 法人图标
				mpResp.put("artiIcon", imBranch.getBrhDesc());
				cacheInterface.set(RedisKeyConst.DBA_MOBILE_ORG_INFO_KEY + orgNo,
						mpResp, RedisKeyConst.DBA_MOBILE_ORG_INFO_TIME_OUT);
			}

		} else {
			mpResp = (Map<String, Object>) obj;
		}

        // 返回状态码
        mpResp.put("errorCode", MessageConst.RETURN_CODE_0);
        // 业务状态码
        mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000000001);
        logger.info("根据机构号获取机构信息业务结束--" + mpResp.toString());
        return mpResp;
	}
	
	/**
	 * @根据法人机构或者网点机构获取机构信息
	 * @param artifOrg 法人机构
	 * @param outletsOrg 网点机构
	 * @return
	 * @throws Exception
	 */
	public Map<String, Object> getOrgInfoByArtifAndOutletsOrg(String artifOrg, String outletsOrg) throws Exception {

        logger.info("根据法人机构或者网点机构获取机构信息业务开始--artifOrg:" + artifOrg + "--outletsOrg:" + outletsOrg);
		Map<String, Object> mpResp = new HashMap<String, Object>();
		if(super.isEmpty(artifOrg) && super.isEmpty(outletsOrg)) {
			logger.error("根据法人机构或者网点机构获取机构信息业务--法人机构和网点机构不可同时为空");
	        // 返回状态码
	        mpResp.put("errorCode", MessageConst.RETURN_CODE_1);
	        // 业务状态码
	        mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000000003);
			return mpResp;
		}
		String orgNo = "";
		if (super.isEmpty(artifOrg)) {
			orgNo = outletsOrg;
		} else {
			orgNo = artifOrg;
		}
		
		Object obj = cacheInterface.get(RedisKeyConst.DBA_MOBILE_ORG_INFO_KEY + orgNo);
		if (obj == null) {
			ImBranch imBranch = super.selectByPrimaryKeyImBranchMapper(orgNo);
			if (imBranch == null) {
		        logger.info(MessageConst.RETURN_MSG_2000000003);
				mpResp.put("errorCode", MessageConst.RETURN_CODE_1);
				mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000000003);
		        return mpResp;
			} else {
				// 机构号
				mpResp.put("orgNo", imBranch.getBrhId());
				// 机构中文名称
				mpResp.put("orgCnName", imBranch.getBrhName());
				// 法人机构号
				mpResp.put("artifOrgNo", imBranch.getBrhParentid());
				// 法人机构中文名称
				mpResp.put("artifOrgCnName", imBranch.getBrhFrenminc());
				// 法人代码
				mpResp.put("artifCode", imBranch.getBrhFarendma());
				// 机构网点简称
				mpResp.put("orgOutletsShortName", imBranch.getBrhShortname());
				// 机构网点地址
				mpResp.put("orgOutletsAddr", imBranch.getBrhAddress());
				// 法人图标
				mpResp.put("artiIcon", imBranch.getBrhDesc());
				cacheInterface.set(RedisKeyConst.DBA_MOBILE_ORG_INFO_KEY + orgNo,
						mpResp, RedisKeyConst.DBA_MOBILE_ORG_INFO_TIME_OUT);
			}

		} else {
			mpResp = (Map<String, Object>) obj;
		}

        // 返回状态码
        mpResp.put("errorCode", MessageConst.RETURN_CODE_0);
        // 业务状态码
        mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000000001);
        logger.info("根据法人机构或者网点机构获取机构信息业务结束--" + mpResp.toString());
        return mpResp;
	}
	
	/**
	 * @根据所属支行编号获取网点信息
	 * @param branchId 所属支行编号
	 * @return
	 * @throws Exception
	 */
	public Map<String, Object> getOutletsInfoByBranchId(String branchId) throws Exception {

        logger.info("根据所属支行编号获取网点信息业务开始--branchId:" + branchId);
		Map<String, Object> mpResp = new HashMap<String, Object>();
		
		Object obj = cacheInterface.get(RedisKeyConst.DBA_MOBILE_OUTLETS_INFO_KEY + branchId);
		if (obj == null) {
			ImNetworkWithBLOBs imNetworkWithBLOBs = super.imNetworkMapper.selectByBranchId(branchId);
			if (imNetworkWithBLOBs == null) {
		        logger.info(MessageConst.RETURN_MSG_2000000003);
				mpResp.put("errorCode", MessageConst.RETURN_CODE_2);
				mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000000003);
		        return mpResp;
			} else {
				// 网点中文名称
				mpResp.put("outletsCnName", imNetworkWithBLOBs.getName());
				// 网点营业开始时间
				mpResp.put("outletsDobusiStartTime", imNetworkWithBLOBs.getOpeningTime());
				// 网点营业结束时间
				mpResp.put("outletsDobusiEndTime", imNetworkWithBLOBs.getClosingTime());
				// 网点服务电话
				mpResp.put("outletsServerTel", imNetworkWithBLOBs.getTel());
				// 网点网点地址
				mpResp.put("outletsOutletsAddr", imNetworkWithBLOBs.getAddress());
				cacheInterface.set(RedisKeyConst.DBA_MOBILE_OUTLETS_INFO_KEY + branchId,
						mpResp, RedisKeyConst.DBA_MOBILE_OUTLETS_INFO_TIME_OUT);
			}

		} else {
			mpResp = (Map<String, Object>) obj;
		}

        // 返回状态码
        mpResp.put("errorCode", MessageConst.RETURN_CODE_0);
        // 业务状态码
        mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000000001);
        logger.info("根据所属支行编号获取网点信息业务结束");
        return mpResp;
	}
	
}
