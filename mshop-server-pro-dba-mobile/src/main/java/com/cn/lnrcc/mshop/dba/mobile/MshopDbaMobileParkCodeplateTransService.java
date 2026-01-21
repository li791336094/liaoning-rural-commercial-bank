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
import org.springframework.transaction.annotation.Transactional;
import com.cn.lnrcc.mshop.plug.redis.CacheInterface;
import com.cn.lnrcc.mshop.bean.mobile.TblParkCodeplateSign;
import com.cn.lnrcc.mshop.common.DbTblKeyConst;
import com.cn.lnrcc.mshop.common.MessageConst;
import com.cn.lnrcc.mshop.config.DbaMobileConfig;
import com.cn.lnrcc.mshop.dba.mobile.base.*;

/**
 * @金信微金融数据层手机端停车码牌事务业务层
 * @author 包洪利
 */
@Service(interfaceClass = MshopDbaMobileParkCodeplateTransInterface.class, timeout = 120000)
@Component
@Transactional
public class MshopDbaMobileParkCodeplateTransService extends MshopDbaMobileParkCodeplateTransBaseService implements MshopDbaMobileParkCodeplateTransInterface {

    private final static Logger logger = LoggerFactory.getLogger(MshopDbaMobileParkCodeplateTransService.class);

    /** 数据层--mshop数据层手机端服务群配置 */
    @Autowired
    private DbaMobileConfig dbaMobileConfig;

    /** Redis缓存服务 */
    @Reference(timeout = 120000)
    private CacheInterface cacheInterface;

	/**
	 * @停车码牌签约表-签约
	 * zhangxiang 2023-1-16
	 * @param wechatAppId 微信小程序ID
	 * @param mpParam 请求参数
	 * @return List 停车码牌签约列表
	 */
	@Override
	public Map<String, Object> signParkCodeplateFunc(String wechatAppId, Map<String, Object> mpParam) throws Exception {
		Map<String, Object> mpResp = new HashMap<String, Object>();
		String custTokenId = (String) mpParam.get("custTokenId");
		TblParkCodeplateSign tblParkCodeplateSign = new TblParkCodeplateSign();
		tblParkCodeplateSign.setSignId(super.getKey0_Z(DbTblKeyConst.DB_TBL_KEY_SIGN_ID, 40));// 签约ID
		tblParkCodeplateSign.setWechatAppId(wechatAppId);//微信小程序ID
		tblParkCodeplateSign.setWechatOpenId(custTokenId);// 微信OPENID
		tblParkCodeplateSign.setCustNicknm((String) mpParam.get("custNicknm"));// 客户昵称
		tblParkCodeplateSign.setPhone((String) mpParam.get("phone"));//手机号
		tblParkCodeplateSign.setLicplateType((String) mpParam.get("licplateType"));// 车牌类型 0-蓝牌（默认） 1-绿牌 2-黄牌
		tblParkCodeplateSign.setLicplateNo((String) mpParam.get("licplateNo"));// 车牌号
		tblParkCodeplateSign.setUseIdent("1");// 添加默认使用
		tblParkCodeplateSign.setSignTime(super.getDatetime());// 签约时间
		tblParkCodeplateSign.setDissTime("");//
		tblParkCodeplateSign.setWechatAuth((String) mpParam.get("wechatAuth"));// 是否微信授权手机号0-否，1-是
		tblParkCodeplateSign.setReserve1("");//
		tblParkCodeplateSign.setReserve2("");//
		tblParkCodeplateSign.setReserve3("");//
		tblParkCodeplateSign.setUpdateUser(custTokenId);// 更新用户
		tblParkCodeplateSign.setCreateUser(custTokenId);// 创建用户
		tblParkCodeplateSign.setUpdateTime(super.getDatetime());// 更新时间
		tblParkCodeplateSign.setCreateTime(super.getDatetime());// 创建时间
		int count = super.insertTblParkCodeplateSignMapper(tblParkCodeplateSign);
		if (count > 0) {
	        // 返回状态码
	        mpResp.put("errorCode", MessageConst.RETURN_CODE_0);
	        // 业务状态码
	        mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000000004);
		} else {
	        // 返回状态码
	        mpResp.put("errorCode", MessageConst.RETURN_CODE_2);
	        // 业务状态码
	        mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000000006);
		}
		return mpResp;
	}
	/**
	 * @停车码牌签约表-修改停车码牌信息
	 * zhangxiang 2023-1-17
	 * @param mpParam 请求参数   
	 * @return 
	 */
	@Override
	public Map<String, Object> modifyParkCodeplateInfo(Map<String, Object> mpParam) throws Exception {
		Map<String, Object> mpResp = new HashMap<String, Object>();
		TblParkCodeplateSign tblParkCodeplateSign = new TblParkCodeplateSign();
		tblParkCodeplateSign.setSignId((String) mpParam.get("signId"));
		tblParkCodeplateSign.setCustNicknm((String) mpParam.get("custNicknm"));
		tblParkCodeplateSign.setPhone((String) mpParam.get("phone"));
		tblParkCodeplateSign.setLicplateType((String) mpParam.get("licplateType"));
		tblParkCodeplateSign.setLicplateNo((String) mpParam.get("licplateNo"));
		tblParkCodeplateSign.setWechatAuth((String) mpParam.get("wechatAuth"));
		int count =	super.updateByPrimaryKeySelectiveTblParkCodeplateSignMapper(tblParkCodeplateSign);
		if (count > 0) {
	        // 返回状态码
	        mpResp.put("errorCode", MessageConst.RETURN_CODE_0);
	        // 业务状态码
	        mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000000004);
		} else {
	        // 返回状态码
	        mpResp.put("errorCode", MessageConst.RETURN_CODE_2);
	        // 业务状态码
	        mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000000006);
		}
		return mpResp;
	}
	/**
	 * @停车码牌签约表-启用停车码牌信息
	 * zhangxiang 2023-1-17
	 * @param wechatAppId 客户唯一标识   
	 * @param signId 签约ID   
	 * @return 
	 */
	@Override
	public Map<String, Object> enableParkCodeplateInfo(Map<String, Object> mpParam) throws Exception {
		Map<String, Object> mpResp = new HashMap<String, Object>();
		TblParkCodeplateSign tblParkCodeplateSign = new TblParkCodeplateSign();
		tblParkCodeplateSign.setSignId((String) mpParam.get("signId"));
		tblParkCodeplateSign.setUseIdent("1");
		int count = super.updateByPrimaryKeySelectiveTblParkCodeplateSignMapper(tblParkCodeplateSign);
		if (count > 0) {
	        // 返回状态码
	        mpResp.put("errorCode", MessageConst.RETURN_CODE_0);
	        // 业务状态码
	        mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000000004);
		} else {
	        // 返回状态码
	        mpResp.put("errorCode", MessageConst.RETURN_CODE_2);
	        // 业务状态码
	        mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000000006);
		}
		return mpResp; 
	}
	/**
	 * @停车码牌签约表-停用停车码牌信息
	 * zhangxiang 2023-1-17
	 * @param wechatAppId 客户唯一标识  
	 * @param signId 签约ID   
	 * @return 
	 */
	@Override
	public Map<String, Object> disableParkCodeplateInfo(Map<String, Object> mpParam) throws Exception {
		Map<String, Object> mpResp = new HashMap<String, Object>();
		TblParkCodeplateSign tblParkCodeplateSign = new TblParkCodeplateSign();
		tblParkCodeplateSign.setSignId((String) mpParam.get("signId"));
		tblParkCodeplateSign.setUseIdent("0");
		int count = super.updateByPrimaryKeySelectiveTblParkCodeplateSignMapper(tblParkCodeplateSign);
		if (count > 0) {
	        // 返回状态码
	        mpResp.put("errorCode", MessageConst.RETURN_CODE_0);
	        // 业务状态码
	        mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000000004);
		} else {
	        // 返回状态码
	        mpResp.put("errorCode", MessageConst.RETURN_CODE_2);
	        // 业务状态码
	        mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000000006);
		}
		return mpResp; 
	};
}
