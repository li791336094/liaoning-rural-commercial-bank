package com.cn.lnrcc.mshop.dba.mobile;

import java.math.BigDecimal;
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
import com.cn.lnrcc.utils.json.JsonUtil;
import com.cn.lnrcc.mshop.bean.mobile.ImBranch;
import com.cn.lnrcc.mshop.bean.mobile.ImNetwork;
import com.cn.lnrcc.mshop.bean.mobile.TblCommonMngLogWithBLOBs;
import com.cn.lnrcc.mshop.bean.mobile.TblCustMngExtendFuncSign;
import com.cn.lnrcc.mshop.bean.mobile.TblCustMngExtendFuncSignKey;
import com.cn.lnrcc.mshop.bean.mobile.TblWechatAppletUser;
import com.cn.lnrcc.mshop.bean.mobile.TblWechatAppletUserKey;
import com.cn.lnrcc.mshop.common.DbTblKeyConst;
import com.cn.lnrcc.mshop.common.MessageConst;
import com.cn.lnrcc.mshop.common.RedisKeyConst;
import com.cn.lnrcc.mshop.config.DbaMobileConfig;
import com.cn.lnrcc.mshop.dba.mobile.base.*;

/**
 * @金信微金融数据层手机端通用管理事务业务层
 * @author 包洪利
 */
@Service(interfaceClass = MshopDbaMobileCommonMngTransInterface.class, timeout = 120000)
@Component
@Transactional
public class MshopDbaMobileCommonMngTransService extends MshopDbaMobileCommonMngTransBaseService implements MshopDbaMobileCommonMngTransInterface {

    private final static Logger logger = LoggerFactory.getLogger(MshopDbaMobileCommonMngTransService.class);

    /** 数据层--mshop数据层手机端服务群配置 */
    @Autowired
    private DbaMobileConfig dbaMobileConfig;

    /** Redis缓存服务 */
    @Reference(timeout = 120000)
    private CacheInterface cacheInterface;

    /** 金信微金融数据层手机端网点管理接口 */
    @Reference(timeout = 120000)
    private MshopDbaMobileOutletsMngSelectInterface mshopDbaMobileOutletsMngSelectInterface;

    /** 金信微金融数据层手机端机构管理接口 */
    @Reference(timeout = 120000)
    private MshopDbaMobileOrgMngSelectInterface mshopDbaMobileOrgMngSelectInterface;

    /** 金信微金融数据层手机端客户管理接口 */
    @Reference(timeout = 120000)
    private MshopDbaMobileCustMngSelectInterface mshopDbaMobileCustMngSelectInterface;

	/**
	 * @签约客户经理扩展功能
	 * @param wechatAppId 微信小程序ID
	 * @param wechatOpenId 客户经理ID
	 * @param serviceIdent 业务标识
	 * @param custMngName 客户经理名称
	 * @param tellerNo 客户经理柜员号
	 * @return
	 * @throws Exception
	 */
	public Map<String, Object> signCustMngExtendFunc(String wechatAppId, String wechatOpenId,
			String serviceIdent, String custMngName, String tellerNo) throws Exception {

        logger.info("签约客户经理扩展功能业务开始--wechatAppId:" + wechatAppId + "--wechatOpenId:" + wechatOpenId
        		+ "--serviceIdent:" + serviceIdent + "--custMngName:" + custMngName + "--tellerNo:" + tellerNo);
		Map<String, Object> mpResp = new HashMap<String, Object>();
		
		Map<String, Object> mpRespCustMng = mshopDbaMobileOutletsMngSelectInterface.getFollowCustMngIdByCustMngTellerNo(tellerNo);
		if (!MessageConst.RETURN_CODE_0.equals(mpRespCustMng.get("errorCode"))) {
	        logger.info(MessageConst.RETURN_MSG_2000130004 + tellerNo);
			mpResp.put("errorCode", MessageConst.RETURN_CODE_2);
			mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000130004);
	        return mpResp;
		}
		if (!custMngName.equals(mpRespCustMng.get("custName"))) {
	        logger.info(MessageConst.RETURN_MSG_2000130005 + custMngName + "--" + mpRespCustMng.get("custName"));
			mpResp.put("errorCode", MessageConst.RETURN_CODE_2);
			mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000130005);
	        return mpResp;
		}
		
		BigDecimal networkId = new BigDecimal(String.valueOf((Long) mpRespCustMng.get("outletsId")));
		ImNetwork imNetwork = mshopDbaMobileOutletsMngSelectInterface.selectByPrimaryKeyImNetworkMapper(networkId);
		if (imNetwork == null) {
	        logger.info(MessageConst.RETURN_MSG_2000130006 + networkId);
			mpResp.put("errorCode", MessageConst.RETURN_CODE_2);
			mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000130006);
	        return mpResp;
		}
		
		ImBranch imBranch = mshopDbaMobileOrgMngSelectInterface.selectByPrimaryKeyImBranchMapper(imNetwork.getBranchId());
		if (imBranch == null) {
	        logger.info(MessageConst.RETURN_MSG_2000130006 + imNetwork.getBranchId());
			mpResp.put("errorCode", MessageConst.RETURN_CODE_2);
			mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000130006);
	        return mpResp;
		}
		
		TblWechatAppletUserKey tblWechatAppletUserKey = new TblWechatAppletUserKey();
		tblWechatAppletUserKey.setWechatAppId(wechatAppId);
		tblWechatAppletUserKey.setWechatOpenId(wechatOpenId);
		TblWechatAppletUser tblWechatAppletUser = mshopDbaMobileCustMngSelectInterface.selectByPrimaryKeyTblWechatAppletUserMapper(tblWechatAppletUserKey);
		
		TblCustMngExtendFuncSign tblCustMngExtendFuncSign = new TblCustMngExtendFuncSign();
		// 业务标识 码值表（1012-业务标识）1-产品超市
		tblCustMngExtendFuncSign.setServiceIdent(serviceIdent);
		// 微信APPID
		tblCustMngExtendFuncSign.setWechatAppId(wechatAppId);
		// 微信OPENID
		tblCustMngExtendFuncSign.setWechatOpenId(wechatOpenId);
		// 柜员号
		tblCustMngExtendFuncSign.setTellerNo(tellerNo);
		// 微信唯一标识客户在微信平台的唯一标识
		tblCustMngExtendFuncSign.setWechatUniqueIdent(tblWechatAppletUser.getWechatUniqueIdent());
		// 柜员名
		tblCustMngExtendFuncSign.setTellerName(custMngName);
		// 柜员电话
		tblCustMngExtendFuncSign.setTellerPhone((String) mpRespCustMng.get("phone"));
		// 柜员网点
		tblCustMngExtendFuncSign.setTellerOutlet(imNetwork.getBranchId());
		// 柜员法人
		tblCustMngExtendFuncSign.setTellerArtif(imBranch.getBrhParentid());
		// 客户经理ID
		tblCustMngExtendFuncSign.setCustMngId(new BigDecimal((String) mpRespCustMng.get("custMngId")));
//		// 预留1
//		tblCustMngExtendFuncSign.set
//		// 预留2
//		tblCustMngExtendFuncSign.set
		// 创建时间
		tblCustMngExtendFuncSign.setCreateTime(super.getDatetime());
		// 创建用户
		tblCustMngExtendFuncSign.setCreateUser(wechatOpenId);
		super.insertSelectiveTblCustMngExtendFuncSignMapper(tblCustMngExtendFuncSign);

		cacheInterface.del(RedisKeyConst.DBA_MOBILE_CUST_MNG_EXTEND_FUNC_KEY + serviceIdent + wechatAppId + wechatOpenId);
		
		this.insertCommonMngLog(wechatAppId, wechatOpenId, "绑定", "TBL_CUST_MNG_EXTEND_FUNC_SIGN", JsonUtil.beanToJson(tblCustMngExtendFuncSign));

		mpResp.put("errorCode", MessageConst.RETURN_CODE_0);
		mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000000004);
        logger.info("签约客户经理扩展功能业务结束");
		return mpResp;
	}

	/**
	 * @插入通用管理日志
	 * @param wechatAppId 微信小程序ID
	 * @param wechatOpenId 客户经理ID
	 * @param oprMode 操作方式 新增、删除、修改、签约、解约、绑定、解绑
	 * @param tblName 表名
	 * @param changeContent 变更内容 Json格式即可
	 * @return
	 * @throws Exception
	 */
	public boolean insertCommonMngLog(String wechatAppId, String wechatOpenId,
			String oprMode, String tblName, String changeContent) throws Exception {

        logger.info("插入通用管理日志业务开始--wechatAppId:" + wechatAppId + "--wechatOpenId:" + wechatOpenId
        		+ "--oprMode:" + oprMode + "--tblName:" + tblName + "--changeContent:" + changeContent);
		
		TblCommonMngLogWithBLOBs tblCommonMngLogWithBLOBs = new TblCommonMngLogWithBLOBs();
		// 日志ID
		tblCommonMngLogWithBLOBs.setLogId(super.getKey0_Z(DbTblKeyConst.DB_TBL_KEY_LOG_ID, 40));
		// 日志日期
		tblCommonMngLogWithBLOBs.setLogDate(super.getDate());
		// 操作方式 新增、删除、修改、签约、解约、绑定、解绑
		tblCommonMngLogWithBLOBs.setOprMode(oprMode);
		// 表名
		tblCommonMngLogWithBLOBs.setTblName(tblName);
		// 微信APPID
		tblCommonMngLogWithBLOBs.setWechatAppId(wechatAppId);
		// 微信OPENID
		tblCommonMngLogWithBLOBs.setWechatOpenId(wechatOpenId);
		// 变更内容 Json格式即可
		tblCommonMngLogWithBLOBs.setChangeContent(changeContent);
//		// 预留1
//		tblCommonMngLogWithBLOBs.set
//		// 预留2
//		tblCommonMngLogWithBLOBs.set
		// 创建时间
		tblCommonMngLogWithBLOBs.setCreateTime(super.getDatetime());
		// 创建用户
		tblCommonMngLogWithBLOBs.setCreateUser(wechatOpenId);
		int count = super.insertSelectiveTblCommonMngLogMapper(tblCommonMngLogWithBLOBs);
		if (count == 0) {
			return false;
		}
		return true;
	}

	/**
	 * @解约客户经理扩展功能
	 * @param wechatAppId 微信小程序ID
	 * @param wechatOpenId 客户经理ID
	 * @param serviceIdent 业务标识
	 * @return
	 * @throws Exception
	 */
	public Map<String, Object> dissCustMngExtendFunc(String wechatAppId, String wechatOpenId, String serviceIdent) throws Exception {

        logger.info("解约客户经理扩展功能业务开始--wechatAppId:" + wechatAppId + "--wechatOpenId:" + wechatOpenId + "--serviceIdent:" + serviceIdent);
		Map<String, Object> mpResp = new HashMap<String, Object>();
		
		TblCustMngExtendFuncSignKey tblCustMngExtendFuncSignKey = new TblCustMngExtendFuncSignKey();
		// 业务标识 码值表（1012-业务标识）1-产品超市
		tblCustMngExtendFuncSignKey.setServiceIdent(serviceIdent);
		// 微信APPID
		tblCustMngExtendFuncSignKey.setWechatAppId(wechatAppId);
		// 微信OPENID
		tblCustMngExtendFuncSignKey.setWechatOpenId(wechatOpenId);
		super.deleteByPrimaryKeyTblCustMngExtendFuncSignMapper(tblCustMngExtendFuncSignKey);
		
		cacheInterface.del(RedisKeyConst.DBA_MOBILE_CUST_MNG_EXTEND_FUNC_KEY + serviceIdent + wechatAppId + wechatOpenId);
		
		this.insertCommonMngLog(wechatAppId, wechatOpenId, "解约", "TBL_CUST_MNG_EXTEND_FUNC_SIGN", JsonUtil.beanToJson(tblCustMngExtendFuncSignKey));

		mpResp.put("errorCode", MessageConst.RETURN_CODE_0);
		mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000000004);
        logger.info("解约客户经理扩展功能业务结束");
		return mpResp;
	}
}
