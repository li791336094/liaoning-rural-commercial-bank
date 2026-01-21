package com.cn.lnrcc.mshop.dba.mobile;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.dubbo.config.annotation.Reference;
import org.apache.dubbo.config.annotation.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import com.cn.lnrcc.mshop.config.DbaMobileConfig;
import com.cn.lnrcc.mshop.plug.redis.CacheInterface;
import com.cn.lnrcc.mshop.bean.mobile.TblParkCodeplateSign;
import com.cn.lnrcc.mshop.common.MessageConst;
import com.cn.lnrcc.mshop.config.DbaMobileConfig;
import com.cn.lnrcc.mshop.dba.mobile.base.*;

/**
 * @金信微金融数据层手机端停车码牌业务层
 * @author 包洪利
 */
@Service(interfaceClass = MshopDbaMobileParkCodeplateSelectInterface.class, timeout = 120000)
@Component
public class MshopDbaMobileParkCodeplateSelectService extends MshopDbaMobileParkCodeplateSelectBaseService implements MshopDbaMobileParkCodeplateSelectInterface {

    private final static Logger logger = LoggerFactory.getLogger(MshopDbaMobileParkCodeplateSelectService.class);

    /** 数据层--mshop数据层手机端服务群配置 */
    @Autowired
    private DbaMobileConfig dbaMobileConfig;

    /** Redis缓存服务 */
    @Reference(timeout = 120000)
    private CacheInterface cacheInterface;

    /**
     * @停车码牌签约表-签约列表查询
     * zhangxiang 2023-1-16
     * @param wechatAppId
     * @param wechatOpenId
     * @return List 停车码牌签约列表
     * @throws Exception 
     */
	@Override
	public Map<String, Object> getVehicleMasterParkCodeplateList(String wechatAppId, Map<String, Object> mpParam) throws Exception {
		Map<String, Object> mpResp = new HashMap<String, Object>();
		List<TblParkCodeplateSign> parkCodeplateList = 
				super.tblParkCodeplateSignMapper.getVehicleMasterParkCodeplateList(
						wechatAppId, (String) mpParam.get("custTokenId"));
		if (isNotEmpty(parkCodeplateList) && parkCodeplateList.size() > 0) {
			mpResp.put("vehicleMasterParkCodeplateList", parkCodeplateList);
	        // 返回状态码
	        mpResp.put("errorCode", MessageConst.RETURN_CODE_0);
	        // 业务状态码
	        mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000000001);
		} else {
	        // 返回状态码
	        mpResp.put("errorCode", MessageConst.RETURN_CODE_2);
	        // 业务状态码
	        mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000000003);
		}
		return mpResp;
	}
	/**
	 * @停车码牌签约表-展示停车码牌信息
	 * zhangxiang 2023-1-17
	 * @param signId 签约ID
	 * @return 
	 * @throws Exception 
	 */
	@Override
	public Map<String, Object> showParkCodeplateInfo(Map<String, Object> mpParam) throws Exception {
		Map<String, Object> mpResp = new HashMap<String, Object>();
		TblParkCodeplateSign tblParkCodeplateSign = super.selectByPrimaryKeyTblParkCodeplateSignMapper((String) mpParam.get("signId"));
		if (isNotEmpty(tblParkCodeplateSign)) {
			mpResp.put("custNicknm", tblParkCodeplateSign.getCustNicknm());
			mpResp.put("phone", tblParkCodeplateSign.getPhone());
			mpResp.put("licplateType", tblParkCodeplateSign.getLicplateType());
			mpResp.put("licplateNo", tblParkCodeplateSign.getLicplateNo());
			mpResp.put("wechatAuth", tblParkCodeplateSign.getWechatAuth());
			mpResp.put("useldent", tblParkCodeplateSign.getUseIdent());
	        // 返回状态码
	        mpResp.put("errorCode", MessageConst.RETURN_CODE_0);
	        // 业务状态码
	        mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000000001);
		} else {
	        // 返回状态码
	        mpResp.put("errorCode", MessageConst.RETURN_CODE_2);
	        // 业务状态码
	        mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000000003);
		}
		return mpResp;
	}
	/**
	 * @停车码牌签约表-获取车主停车码牌信息
	 * zhangxiang 2023-1-17
	 * @param signId 签约ID
	 * @return 
	 * @throws Exception 
	 */
	@Override
	public Map<String, Object> getVehicleMasterParkCodeplateInfo(Map<String, Object> mpParam) throws Exception {
		Map<String, Object> mpResp = new HashMap<String, Object>();
		TblParkCodeplateSign tblParkCodeplateSign = super.selectByPrimaryKeyTblParkCodeplateSignMapper((String) mpParam.get("signId"));
		if (tblParkCodeplateSign.getUseIdent() == "0") {
			// 返回状态码
	        mpResp.put("errorCode", MessageConst.RETURN_CODE_2);
	        // 业务状态码
	        mpResp.put("errorMsg", "该码信息已暂停使用");
		} else if (isNotEmpty(tblParkCodeplateSign)) {
			mpResp.put("custNicknm", tblParkCodeplateSign.getCustNicknm());
			mpResp.put("phone", tblParkCodeplateSign.getPhone());
			mpResp.put("licplateType", tblParkCodeplateSign.getLicplateType());
			mpResp.put("licplateNo", tblParkCodeplateSign.getLicplateNo());
	        // 返回状态码
	        mpResp.put("errorCode", MessageConst.RETURN_CODE_0);
	        // 业务状态码
	        mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000000001);
		} else {
	        // 返回状态码
	        mpResp.put("errorCode", MessageConst.RETURN_CODE_2);
	        // 业务状态码
	        mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000000003);
		}
		return mpResp;
	}
}
