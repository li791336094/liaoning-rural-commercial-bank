package com.cn.lnrcc.mshop.dba.mobile;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.dubbo.config.annotation.Reference;
import org.apache.dubbo.config.annotation.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import com.cn.lnrcc.mshop.bean.mobile.TblUserPeroftmData;
import com.cn.lnrcc.mshop.bean.mobile.TblWechatAppletUser;
import com.cn.lnrcc.mshop.bean.mobile.TblWechatAppletUserKey;
import com.cn.lnrcc.mshop.bean.mobile.TblWechatAppletUserLog;
import com.cn.lnrcc.mshop.bean.mobile.TblWechatAppletUserLogKey;
import com.cn.lnrcc.mshop.bean.mobile.TblWechatNewsMould;
import com.cn.lnrcc.mshop.bean.mobile.TblWechatNewsMouldKey;
import com.cn.lnrcc.mshop.bean.mobile.TblWechatSubscrNewsMould;
import com.cn.lnrcc.mshop.bean.mobile.TblWechatSubscrNewsMouldKey;
import com.cn.lnrcc.mshop.bean.mobile.TblWechatUserTotal;
import com.cn.lnrcc.mshop.common.CommonsConst;
import com.cn.lnrcc.mshop.common.DbTblKeyConst;
import com.cn.lnrcc.mshop.common.MessageConst;
import com.cn.lnrcc.mshop.config.DbaMobileConfig;
import com.cn.lnrcc.mshop.dba.mobile.base.MshopDbaMobileCustMngTransBaseService;
import com.cn.lnrcc.mshop.plug.redis.CacheInterface;
import com.cn.lnrcc.utils.file.FileUtil;
import com.cn.lnrcc.utils.json.JsonUtil;
import com.cn.lnrcc.utils.zip.ZipUtil;

/**
 * @金信微金融数据层手机端客户管理事务业务层
 * @author 包洪利
 */
@Service(interfaceClass = MshopDbaMobileCustMngTransInterface.class, timeout = 120000)
@Component
@Transactional
public class MshopDbaMobileCustMngTransService extends MshopDbaMobileCustMngTransBaseService implements MshopDbaMobileCustMngTransInterface {

    private final static Logger logger = LoggerFactory.getLogger(MshopDbaMobileCustMngTransService.class);

    /** 数据层--mshop数据层手机端服务群配置 */
    @Autowired
    private DbaMobileConfig dbaMobileConfig;

    /** Redis缓存服务 */
    @Reference(timeout = 120000)
    private CacheInterface cacheInterface;

    /** 金信微金融数据层手机端机构管理接口 */
    @Reference(timeout = 120000)
    private MshopDbaMobileOrgMngSelectInterface mshopDbaMobileOrgMngSelectInterface;

    /** 金信微金融数据层手机端网点管理接口 */
    @Reference(timeout = 120000)
    private MshopDbaMobileOutletsMngSelectInterface mshopDbaMobileOutletsMngSelectInterface;
    
    /**
     * @数据层-微信客户信息维护
     * jiang66 2022-07-12 初版
	 * @param mpParam 客户信息请求参数
	 * @return boolean 数据更新结果
	 * @throws Exception
	 */
	public boolean modifyWechatAppletUserTblInfo(Map<String, Object> mpParam) throws Exception {
        logger.info("客户信息维护业务开始--mpParam:" + mpParam.toString());

        // 微信APPID
        String wechatAppId = (String)mpParam.get("wechatAppId");
        // 微信OPENID
        String wechatOpenId = (String)mpParam.get("wechatOpenId");
        // 手机号
        String phone = (String)mpParam.get("phone");
        // 用户姓名
        String userSname = (String)mpParam.get("userSname");
        // 签约手机号
        String signPhone = (String)mpParam.get("signPhone");
        // 身份证号
        String pidNo = (String)mpParam.get("pidNo");
        // 所属客户经理
        String belongCustMng = (String)mpParam.get("belongCustMng");
        // 最近网点机构
        String lateOutletsOrg = (String) mpParam.get("lateOutletsOrg");
        // 最近法人机构
        String lateArtifOrg = (String) mpParam.get("lateArtifOrg");
        // 最近客户端IP
        String lateClientIp = (String) mpParam.get("lateClientIp");
        // 最近经度
        String lateLongitude = (String) mpParam.get("lateLongitude");
        // 最近纬度
        String lateLatitude = (String) mpParam.get("lateLatitude");
    	// 客户变更渠道
    	String custOriginChannel = (String) mpParam.get("custOriginChannel");
        // 用户类型
        String userType = (String) mpParam.get("userType");
        
        Map<String, Object> mpCustMngOrgInfo = super.getCustMngOrgInfo(mshopDbaMobileOrgMngSelectInterface, mshopDbaMobileOutletsMngSelectInterface, belongCustMng, lateOutletsOrg, lateArtifOrg);
		if (MessageConst.RETURN_CODE_0.equals(mpCustMngOrgInfo.get("errorCode"))) {
			lateOutletsOrg = (String) mpCustMngOrgInfo.get("outletsOrg");
			lateArtifOrg = (String) mpCustMngOrgInfo.get("artifOrg");
			belongCustMng = (String) mpCustMngOrgInfo.get("custMngNo");
		}
        
        //step2.微信用户的更新参数
        TblWechatAppletUser tblWechatAppletUser = new TblWechatAppletUser();
        // 微信APPID
        tblWechatAppletUser.setWechatAppId(wechatAppId);
        // 微信OPENID
        tblWechatAppletUser.setWechatOpenId(wechatOpenId);
        // 微信号
        tblWechatAppletUser.setWechatNo((String)mpParam.get("wechatNo"));
        // 微信唯一标识客户在微信平台的唯一标识
        tblWechatAppletUser.setWechatUniqueIdent((String)mpParam.get("wechatUniqueIdent"));
        // 微信用户ID
        tblWechatAppletUser.setWechatUserId((String)mpParam.get("wechatUserId"));
        // 用户性别
        tblWechatAppletUser.setUserSex((String)mpParam.get("userSex"));
        // 最近客户端IP
        tblWechatAppletUser.setLateClientIp(lateClientIp);
        // 最近经度
        if (!dbaMobileConfig.getLongitude().equals(lateLongitude)) {
            tblWechatAppletUser.setLateLongitude(lateLongitude);
        }
        // 最近纬度
        if (!dbaMobileConfig.getLatitude().equals(lateLatitude)) {
            tblWechatAppletUser.setLateLatitude(lateLatitude);
        }
    	// 客户变更渠道
    	tblWechatAppletUser.setCustChangeChannel(custOriginChannel);
    	// 更新时间
        tblWechatAppletUser.setUpdateTime(super.getDatetime());
        // 更新用户 使用当前客户openId
    	tblWechatAppletUser.setUpdateUser(wechatOpenId);
        
        //step3.根据主键（微信APPID+微信OPENID）查询客户是否存在
        //step1.微信用户的查询参数
        TblWechatAppletUserKey tblWechatAppletUserKeyQuery = new TblWechatAppletUserKey();
        tblWechatAppletUserKeyQuery.setWechatAppId(wechatAppId);
        tblWechatAppletUserKeyQuery.setWechatOpenId(wechatOpenId);
        TblWechatAppletUser tblWechatAppletUserSelect = super.tblWechatAppletUserMapper.selectByPrimaryKey(tblWechatAppletUserKeyQuery);
        int modifyCount = 0;
        boolean modifyResult = false;

        if (tblWechatAppletUserSelect == null) {

            // 最近网点机构
            tblWechatAppletUser.setLateOutletsOrg(lateOutletsOrg);
            // 最近法人机构
            tblWechatAppletUser.setLateArtifOrg(lateArtifOrg);
            
            // 用户姓名
            tblWechatAppletUser.setUserSname(userSname);
            // 手机号
            if (super.isNotEmpty(signPhone)) {
                tblWechatAppletUser.setPhone(signPhone);
            } else {
                tblWechatAppletUser.setPhone(phone);
            }
            // 身份证号
            tblWechatAppletUser.setPidNo(pidNo);

            // 用户类型 0-游客、1-用户、2-签约客户
            if (super.isEmpty(userType)) {
    			tblWechatAppletUser.setUserType(CommonsConst.USER_TYPE_0);
            } else {
    			tblWechatAppletUser.setUserType(userType);
            }
            // 所属客户经理
            tblWechatAppletUser.setBelongCustMng(belongCustMng);
            
        	// 客户来源渠道，仅在初次保存客户信息时
        	tblWechatAppletUser.setCustOriginChannel(custOriginChannel);
        	// 创建时间，仅在初次保存客户信息时
            tblWechatAppletUser.setCreateTime(super.getDatetime());
            // 创建用户 使用当前客户openId，仅在初次保存客户信息时
        	tblWechatAppletUser.setCreateUser(wechatOpenId);
        	//step4.如果查询结果为空，则插入
        	modifyCount = super.tblWechatAppletUserMapper.insertSelective(tblWechatAppletUser);
        	logger.info("客户信息维护业务结束--新增客户信息结果：" + modifyCount);
        	if (modifyCount == 1) {
            	modifyResult = true;
        	} else {
            	modifyResult = false;
        	}
        }else {
        	
            // 最近网点机构
        	if (super.isEmpty(tblWechatAppletUserSelect.getLateOutletsOrg())) {
                tblWechatAppletUser.setLateOutletsOrg(lateOutletsOrg);
        	}
            // 最近法人机构
        	if (super.isEmpty(tblWechatAppletUserSelect.getLateArtifOrg())) {
                tblWechatAppletUser.setLateArtifOrg(lateArtifOrg);
        	}
	        // 所属客户经理
	        if (super.isEmpty(tblWechatAppletUserSelect.getBelongCustMng())) {
    	        tblWechatAppletUser.setBelongCustMng(belongCustMng);
	        }

            // 用户类型 0-游客、1-用户、2-签约客户 3-实名认证 
	        if (!CommonsConst.USER_TYPE_2.equals(tblWechatAppletUserSelect.getUserType())
	        		&& !CommonsConst.USER_TYPE_3.equals(tblWechatAppletUserSelect.getUserType())) {
	            if (super.isEmpty(userType)) {
	    			tblWechatAppletUser.setUserType(CommonsConst.USER_TYPE_0);
	            } else {
	    			tblWechatAppletUser.setUserType(userType);
	            }
                // 用户姓名
                tblWechatAppletUser.setUserSname(userSname);
                // 手机号
                if (super.isNotEmpty(signPhone)) {
                    tblWechatAppletUser.setPhone(signPhone);
                } else {
                    tblWechatAppletUser.setPhone(phone);
                }
                // 身份证号
                tblWechatAppletUser.setPidNo(pidNo);
	        }
	        
        	//step5.如果查询结果不为空，则更新
        	modifyCount = super.tblWechatAppletUserMapper.updateByPrimaryKeySelective(tblWechatAppletUser);
        	logger.info("客户信息维护业务结束--更新客户信息结果：" + modifyCount);
        	if (modifyCount == 1) {
            	modifyResult = true;
        	} else {
            	modifyResult = false;
        	}
        }
        
        if (super.isNotEmpty(phone)) {
            TblWechatAppletUserLogKey tblWechatAppletUserLogKey = new TblWechatAppletUserLogKey();
            tblWechatAppletUserLogKey.setWechatAppId(wechatAppId);
            tblWechatAppletUserLogKey.setWechatOpenId(wechatOpenId);
            tblWechatAppletUserLogKey.setPhone(phone);
            TblWechatAppletUserLog tblWechatAppletUserLog = super.tblWechatAppletUserLogMapper.selectByPrimaryKey(tblWechatAppletUserLogKey);
            if (tblWechatAppletUserLog == null ) {
            	tblWechatAppletUserLog = new TblWechatAppletUserLog();
            	tblWechatAppletUserLog.setWechatAppId(tblWechatAppletUser.getWechatAppId());
            	tblWechatAppletUserLog.setWechatOpenId(tblWechatAppletUser.getWechatOpenId());
            	tblWechatAppletUserLog.setPhone(phone);
            	tblWechatAppletUserLog.setUserSname(tblWechatAppletUser.getUserSname());
            	tblWechatAppletUserLog.setPidNo(tblWechatAppletUser.getPidNo());
            	tblWechatAppletUserLog.setUserSex(tblWechatAppletUser.getUserSex());
            	tblWechatAppletUserLog.setCustOriginChannel(tblWechatAppletUser.getCustOriginChannel());
            	tblWechatAppletUserLog.setCustChangeChannel(tblWechatAppletUser.getCustChangeChannel());
            	tblWechatAppletUserLog.setBelongCustMng(tblWechatAppletUser.getBelongCustMng());
            	tblWechatAppletUserLog.setLateClientIp(tblWechatAppletUser.getLateClientIp());
                // 最近经度
                if (!dbaMobileConfig.getLongitude().equals(lateLongitude)) {
                	tblWechatAppletUserLog.setLateLongitude(lateLongitude);
                }
                // 最近纬度
                if (!dbaMobileConfig.getLatitude().equals(lateLatitude)) {
                	tblWechatAppletUserLog.setLateLatitude(lateLatitude);
                }
            	tblWechatAppletUserLog.setLateOutletsOrg(lateOutletsOrg);
            	tblWechatAppletUserLog.setLateArtifOrg(lateArtifOrg);
            	//createTime-创建时间，仅在初次保存客户信息时
            	tblWechatAppletUserLog.setCreateTime(super.getDatetime());
                //createUser-创建用户 使用当前客户openId，仅在初次保存客户信息时
            	tblWechatAppletUserLog.setCreateUser(wechatOpenId);
                super.tblWechatAppletUserLogMapper.insertSelective(tblWechatAppletUserLog);
	        	logger.info("客户信息维护业务结束--新增客户日志信息");
            } else {

                // 用户类型 0-游客、1-用户、2-签约客户 3-实名认证 
    	        if (!CommonsConst.USER_TYPE_2.equals(tblWechatAppletUserSelect.getUserType())
    	        		&& !CommonsConst.USER_TYPE_3.equals(tblWechatAppletUserSelect.getUserType())) {
                	tblWechatAppletUserLog.setWechatAppId(tblWechatAppletUser.getWechatAppId());
                	tblWechatAppletUserLog.setWechatOpenId(tblWechatAppletUser.getWechatOpenId());
                	tblWechatAppletUserLog.setPhone(phone);
                	tblWechatAppletUserLog.setUserSname(tblWechatAppletUser.getUserSname());
                	tblWechatAppletUserLog.setPidNo(tblWechatAppletUser.getPidNo());
                	tblWechatAppletUserLog.setUserSex(tblWechatAppletUser.getUserSex());
                	tblWechatAppletUserLog.setCustOriginChannel(tblWechatAppletUser.getCustOriginChannel());
                	tblWechatAppletUserLog.setCustChangeChannel(tblWechatAppletUser.getCustChangeChannel());
                	tblWechatAppletUserLog.setBelongCustMng(tblWechatAppletUser.getBelongCustMng());
                	tblWechatAppletUserLog.setLateClientIp(tblWechatAppletUser.getLateClientIp());
                    // 最近经度
                    if (!dbaMobileConfig.getLongitude().equals(lateLongitude)) {
                    	tblWechatAppletUserLog.setLateLongitude(lateLongitude);
                    }
                    // 最近纬度
                    if (!dbaMobileConfig.getLatitude().equals(lateLatitude)) {
                    	tblWechatAppletUserLog.setLateLatitude(lateLatitude);
                    }
                	tblWechatAppletUserLog.setLateOutletsOrg(lateOutletsOrg);
                	tblWechatAppletUserLog.setLateArtifOrg(lateArtifOrg);
                    super.tblWechatAppletUserLogMapper.updateByPrimaryKeySelective(tblWechatAppletUserLog);
    	        	logger.info("客户信息维护业务结束--更新客户日志信息");
            	}
            }
        }
        
		return modifyResult;
	}

	/**
     * @数据层-微信用户统计表 数据统计
     * jiang66 2022-08-17 初版
	 * @return boolean 数据更新结果
	 * @throws Exception
	 */
	public boolean insertWechatUserTotalData(String totalDate) throws Exception {
        logger.info("微信用户统计表数据统计业务开始--");
        //step1 根据当前统计日期查询当前日期统计表中是否已有数据，如果有，跳过程序
        Map<String, String> totalQueryMap = new HashMap<String, String>();
        totalQueryMap.put("totalDate", totalDate);
        int totalQryNum = this.tblWechatUserTotalMapper.selectCountByTotalDate(totalQueryMap);
        if(totalQryNum > 0) {
        	logger.warn("微信用户统计表数据统计业务--当前统计日期：" + totalDate + "，统计表中已存在数据--存在条目数：" + totalQryNum + "，当前日期跑批跳过");
        	return true;
        }
        // 数据插入更新结果
        boolean insertResult = false;
        // 数据插入更新条数
        int insertCount = 0;
        // 原模式：按照创建时间统计每天增量信息
        // 修改为：按照创建时间统计全量信息
        // step2 获取统计时间为totalDate+000000至totalDate+235959
        String queryBeginTime = totalDate + "000000";
        String queryEndTime = totalDate + "235959";
        Map<String, Object> queryMap = new HashMap<String, Object>();
        queryMap.put("queryBeginTime", queryBeginTime);
        queryMap.put("queryEndTime", queryEndTime);
        queryMap.put("wechatAppId", "wechatAppId");
        queryMap.put("artifOrg", "artifOrg");
        queryMap.put("outletsOrg", "outletsOrg");
        queryMap.put("custMngId", "custMngId");
        // step3 select语句 group分组查询当前数据，WECHAT_APP_ID,USER_TYPE,LATE_ARTIF_ORG,LATE_OUTLETS_ORG,BELONG_CUST_MNG
        List<Map<String, Object>> lstUserTotal = this.tblWechatAppletUserMapper.selectWechatUserTotalByGroup(queryMap);
        // step4 判断查询结果list，如果为空，打印日志，当前T日期 无需统计数据，返回true
        if(lstUserTotal.size() < 1) {
        	logger.warn("微信用户统计表数据统计业务--lstUserTotal查询结果为空");
        	return true;
        }
        //batchInsert list列表
        List<TblWechatUserTotal> lstTblWechatUserTotal = new ArrayList<TblWechatUserTotal>();
        // step5 循环查询结果list，增加赋值TOTAL_ID TOTAL_DATE
        for(Map<String, Object> userTotalMap : lstUserTotal) {
        	TblWechatUserTotal tblWechatUserTotal = new TblWechatUserTotal();
        	//统计ID
        	tblWechatUserTotal.setTotalId(super.getKey0_Z(DbTblKeyConst.DB_TBL_KEY_TOTAL_ID, 32));
        	//微信APPID
        	tblWechatUserTotal.setWechatAppId((String)userTotalMap.get("wechatAppId"));
        	//统计日期-yyyyMMdd
        	tblWechatUserTotal.setTotalDate(totalDate);
        	//用户类型 0-游客、1-用户、2-签约客户 
        	tblWechatUserTotal.setUserType((String)userTotalMap.get("userType"));
        	//法人机构 为空-省社
        	tblWechatUserTotal.setArtifOrg((String)userTotalMap.get("artifOrg"));
        	//网点机构 为空-省社
        	tblWechatUserTotal.setOutletsOrg((String)userTotalMap.get("outletsOrg"));
        	//客户经理ID 为空-省社
        	tblWechatUserTotal.setCustMngId((String)userTotalMap.get("custMngId"));
        	//用户总数
        	tblWechatUserTotal.setUserTotalCount(String.valueOf(userTotalMap.get("totalCount")));
        	// 放入lst中
        	lstTblWechatUserTotal.add(tblWechatUserTotal);
        }
        // step6 插入用户统计数据 batchInsert
        insertCount = this.tblWechatUserTotalMapper.insertBatch(lstTblWechatUserTotal);
        logger.info("微信用户统计表数据统计业务--插入用户统计数据条数--insertCount：" + insertCount);
        if(insertCount > 0) {
        	insertResult = true;
        }
        logger.info("微信用户统计表数据统计业务结束--insertResult：" + insertResult);
        return insertResult;
	}

	/**
	 * @开通客户订阅消息模板
	 * @param wechatAppId 微信小程序ID
	 * @param wechatOpenId 客户经理ID
	 * @param wechatMouldIdS 消息模板ID数组
	 * @return
	 * @throws Exception
	 */
	public Map<String, Object> openCustSubscrNewsMould(String wechatAppId, String wechatOpenId, Object wechatMouldIdS) throws Exception {

        logger.info("开通客户订阅消息模板业务开始--wechatAppId:" + wechatAppId + "--wechatOpenId:" + wechatOpenId + "--wechatMouldIdS:" + wechatMouldIdS);
		Map<String, Object> mpResp = new HashMap<String, Object>();
		
		String[] wechatMouldIdN = (String[]) wechatMouldIdS;
		
		for (String wechatMouldId : wechatMouldIdN) {
	        logger.info("开通客户订阅消息模板业务--wechatAppId:" + wechatAppId + "--wechatOpenId:" + wechatOpenId + "--wechatMouldId:" + wechatMouldId);
			Map<String, Object> mpParam = new HashMap<String, Object>();
			mpParam.put("wechatAppId", wechatAppId);
			mpParam.put("wechatMouldId", wechatMouldId);
			TblWechatNewsMouldKey tblWechatNewsMouldKey = new TblWechatNewsMouldKey();
			tblWechatNewsMouldKey.setWechatAppId(wechatAppId);
			tblWechatNewsMouldKey.setNewsMouldId(wechatMouldId);
			List<TblWechatNewsMould> lstTblWechatNewsMould = super.tblWechatNewsMouldMapper.selectMouldInfoByWechatMouldId(mpParam);
			if (lstTblWechatNewsMould == null || lstTblWechatNewsMould.size() == 0) {
		        logger.info(MessageConst.RETURN_MSG_2000000003 + wechatAppId + "-" + wechatMouldId);
				continue;
			}
			TblWechatNewsMould tblWechatNewsMould = lstTblWechatNewsMould.get(0);
	
			TblWechatSubscrNewsMouldKey tblWechatSubscrNewsMouldKey = new TblWechatSubscrNewsMouldKey();
			tblWechatSubscrNewsMouldKey.setWechatAppId(wechatAppId);
			tblWechatSubscrNewsMouldKey.setWechatMouldId(wechatMouldId);
			tblWechatSubscrNewsMouldKey.setWechatOpenId(wechatOpenId);
			TblWechatSubscrNewsMould tblWechatSubscrNewsMould = super.tblWechatSubscrNewsMouldMapper.selectByPrimaryKey(tblWechatSubscrNewsMouldKey);
	
			boolean bl = true;
			if (tblWechatSubscrNewsMould == null) {
				tblWechatSubscrNewsMould = new TblWechatSubscrNewsMould();
				// 消息模板类型 0-一次性订阅 1-长期订阅
				tblWechatSubscrNewsMould.setNewsMouldType(tblWechatNewsMould.getNewsMouldType());
				// 消息模板业务类型
				tblWechatSubscrNewsMould.setNewsMouldServiceType(tblWechatNewsMould.getNewsMouldServiceType());
				// 创建时间
				tblWechatSubscrNewsMould.setCreateTime(super.getDatetime());
				// 创建用户
				tblWechatSubscrNewsMould.setCreateUser(wechatOpenId);
				bl = false;
				// 消息模板已使用次数
				tblWechatSubscrNewsMould.setNewsMouldUsedCount("0");
				// 消息模板类型 0-一次性订阅 1-长期订阅
				if (CommonsConst.NEWS_MOULD_TYPE_0.equals(tblWechatSubscrNewsMould.getNewsMouldType())) {
					// 消息模板未使用次数为0代表已关闭
					tblWechatSubscrNewsMould.setNewsMouldNotUseCount("1");
				} else {
					// 消息模板未使用次数为0代表已关闭
					tblWechatSubscrNewsMould.setNewsMouldNotUseCount("0");
				}
			} else {
				// 消息模板类型 0-一次性订阅 1-长期订阅
				if (CommonsConst.NEWS_MOULD_TYPE_0.equals(tblWechatSubscrNewsMould.getNewsMouldType())) {
					int newsMouldNotUseCount = Integer.valueOf(tblWechatSubscrNewsMould.getNewsMouldNotUseCount());
					// 消息模板未使用次数为0代表已关闭
					tblWechatSubscrNewsMould.setNewsMouldNotUseCount(String.valueOf(newsMouldNotUseCount + 1));
				}
			}
			
			// 微信APPID
			tblWechatSubscrNewsMould.setWechatAppId(wechatAppId);
			// 微信模板ID
			tblWechatSubscrNewsMould.setWechatMouldId(wechatMouldId);
			// 微信OPENID
			tblWechatSubscrNewsMould.setWechatOpenId(wechatOpenId);
			// 消息模板标识 0-停用 1-启用
			tblWechatSubscrNewsMould.setNewsMouldSubscrIdent(CommonsConst.SUBSCR_IDENT_1);
			
			// 更新时间
			tblWechatSubscrNewsMould.setUpdateTime(super.getDatetime());
			// 更新用户
			tblWechatSubscrNewsMould.setUpdateUser(wechatOpenId);
	
			if (bl) {
				super.tblWechatSubscrNewsMouldMapper.updateByPrimaryKeySelective(tblWechatSubscrNewsMould);
			} else {
				super.tblWechatSubscrNewsMouldMapper.insertSelective(tblWechatSubscrNewsMould);
			}
		}

        // 返回状态码
        mpResp.put("errorCode", MessageConst.RETURN_CODE_0);
        // 业务状态码
        mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000000004);
        logger.info("开通客户订阅消息模板业务结束");
        return mpResp;
	}

	/**
	 * @关闭客户长期订阅消息模板
	 * @param wechatAppId 微信小程序ID
	 * @param wechatOpenId 客户经理ID
	 * @param newsMouldId 消息模板ID
	 * @return
	 * @throws Exception
	 */
	public Map<String, Object> closeCustLongtmSubscrNewsMould(String wechatAppId, String wechatOpenId, String newsMouldId) throws Exception {

        logger.info("关闭客户长期订阅消息模板业务开始--wechatAppId:" + wechatAppId + "--wechatOpenId:" + wechatOpenId + "--newsMouldId:" + newsMouldId);
		Map<String, Object> mpResp = new HashMap<String, Object>();

		TblWechatNewsMouldKey tblWechatNewsMouldKey = new TblWechatNewsMouldKey();
		tblWechatNewsMouldKey.setWechatAppId(wechatAppId);
		tblWechatNewsMouldKey.setNewsMouldId(newsMouldId);
		TblWechatNewsMould tblWechatNewsMould = super.tblWechatNewsMouldMapper.selectByPrimaryKey(tblWechatNewsMouldKey);
		if (tblWechatNewsMould == null) {
	        logger.info(MessageConst.RETURN_MSG_2000000003 + wechatAppId + "-" + newsMouldId);
			mpResp.put("errorCode", MessageConst.RETURN_CODE_1);
			mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000000003);
	        return mpResp;
		}
		
		TblWechatSubscrNewsMouldKey tblWechatSubscrNewsMouldKey = new TblWechatSubscrNewsMouldKey();
		tblWechatSubscrNewsMouldKey.setWechatAppId(wechatAppId);
		tblWechatSubscrNewsMouldKey.setWechatMouldId(tblWechatNewsMould.getWechatMouldId());
		tblWechatSubscrNewsMouldKey.setWechatOpenId(wechatOpenId);
		TblWechatSubscrNewsMould tblWechatSubscrNewsMould = super.tblWechatSubscrNewsMouldMapper.selectByPrimaryKey(tblWechatSubscrNewsMouldKey);

		if (tblWechatSubscrNewsMould == null) {
	        logger.info(MessageConst.RETURN_MSG_2000000003 + wechatAppId + "-" + tblWechatNewsMould.getWechatMouldId() + "-" + newsMouldId);
			mpResp.put("errorCode", MessageConst.RETURN_CODE_1);
			mpResp.put("errorMsg", MessageConst.RETURN_MSG_2000000003);
	        return mpResp;
		}
		
		// 微信APPID
		tblWechatSubscrNewsMould.setWechatAppId(wechatAppId);
		// 微信模板ID
		tblWechatSubscrNewsMould.setWechatMouldId(tblWechatNewsMould.getWechatMouldId());
		// 微信OPENID
		tblWechatSubscrNewsMould.setWechatOpenId(wechatOpenId);
		// 消息模板标识 0-停用 1-启用
		tblWechatSubscrNewsMould.setNewsMouldSubscrIdent(CommonsConst.SUBSCR_IDENT_0);
		// 更新时间
		tblWechatSubscrNewsMould.setUpdateTime(super.getDatetime());
		// 更新用户
		tblWechatSubscrNewsMould.setUpdateUser(wechatOpenId);

		int count = super.tblWechatSubscrNewsMouldMapper.updateByPrimaryKeySelective(tblWechatSubscrNewsMould);
		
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

        logger.info("关闭客户长期订阅消息模板业务结束");
        return mpResp;
	}
	
	/**
	 * @根据压缩文件重新导入客户业务记录
	 * @param bakDate 备份日期
	 * @return
	 * @throws Exception
	 */
	public boolean reInsertWechatAppletUserTblInfo(String bakDate) throws Exception {
		logger.info("微信小程序用户表数据--重新导入--业务开始--bakDate：" + bakDate);
		
		//step1 根据当前统计日期查询当前日期统计表中是否已有数据，如果有，跳过程序
        Map<String, String> serviceQueryMap = new HashMap<String, String>();
        serviceQueryMap.put("bakDate", bakDate);
        int serviceQryNum = this.tblWechatAppletUserMapper.selectCountByVisitDate(serviceQueryMap);
        if(serviceQryNum > 0) {
        	logger.warn("微信小程序用户表数据--重新导入--业务--当前备份日期：" + bakDate + "，表中已存在数据--存在条目数：" + serviceQryNum + "，当前日期导入数据跳过");
        	return true;
        }
		// 数据导入结果
        boolean insertResult = false;
        // 数据文件-根目录 mshop/appuser/backup
        String rootFilePath = dbaMobileConfig.getDatabackupFilePath();
        String zipFilePath = rootFilePath + "/" + bakDate;
        // 数据文件前缀--prefix
        String serviceFilePrefix = "TBL_WECHAT_APPLET_USER_BACK_UP_" + bakDate;	
        String unzipFilePath = rootFilePath + "/" + bakDate + "/" + serviceFilePrefix;
        // step1 如果mshop/appuser/backup/20220823目录下，TBL_WECHAT_APPLET_USER_TOTAL_REINSERT_20220823_REINSERT_OK.txt文件存在，当前任务跳过
        String okFileName = serviceFilePrefix + "_OK.txt";
        // totalDate备份日期的ok文件路径
        String okFilePath = rootFilePath + "/" + bakDate;
        String okFilePathName = okFilePath + "/" + okFileName;
        if(!FileUtil.fileExists(okFilePathName)) {
        	logger.warn("微信小程序用户表数据--重新导入--业务--" + okFilePathName + "不存在，当前任务跳过");
        	return true;
        }
        String zipFilePathName = zipFilePath + "/" + serviceFilePrefix + ".zip";
        if(!FileUtil.fileExists(zipFilePathName)) {
        	logger.warn("微信小程序用户表数据--重新导入--业务--" + okFilePathName + "不存在，当前任务跳过");
        	return true;
        }
        FileUtil.fileMkDirs(unzipFilePath);
        ZipUtil.unzip(zipFilePathName, unzipFilePath);
        logger.info("微信小程序用户表数据--重新导入--业务--zipFilePathName：" + zipFilePathName + "--unzipFilePath：" + unzipFilePath + "文件解压完成");
        File zipFile = new File(unzipFilePath);
        File[] fileLst = zipFile.listFiles();
        for(File file : fileLst) {
        	String filePathName = file.getAbsolutePath();
        	//step1 读取txt文件，获取
    		List<String> lstBrhInfo = FileUtil.fileRead(filePathName, "UTF-8");
    		if(lstBrhInfo == null || lstBrhInfo.size() == 0) {
    			logger.info("读取文件--读取文件：" + filePathName + "--文件内容为空");
    			continue;
    		} else {
    			logger.info("读取文件--读取文件：" + filePathName + "--文件内容：" + lstBrhInfo.size());
    		}
    		List<TblWechatAppletUser> batchLst = new ArrayList<TblWechatAppletUser>();
    		//step2 
    		for(String brhInfo : lstBrhInfo) {

    			TblWechatAppletUser serviceAmount = new TblWechatAppletUser();
    			Map<String, Object> brhMap = JsonUtil.jsonToMap(brhInfo);
    			// 微信APPID
    			serviceAmount.setWechatAppId(super.objToString(brhMap.get("WECHAT_APP_ID")));
    			// 微信OPENID
    		    serviceAmount.setWechatOpenId(super.objToString(brhMap.get("WECHAT_OPEN_ID")));
    			// 微信号
    		    serviceAmount.setWechatNo(super.objToString(brhMap.get("WECHAT_NO")));
    			// 微信唯一标识客户在微信平台的唯一标识
    		    serviceAmount.setWechatUniqueIdent(super.objToString(brhMap.get("WECHAT_UNIQUE_IDENT")));
    			// 微信用户ID
    		    serviceAmount.setWechatUserId(super.objToString(brhMap.get("WECHAT_USER_ID")));
    			// 用户姓名
    		    if (super.isNotEmpty(brhMap.get("USER_SNAME"))) {
    		    	String userSname = super.objToString(brhMap.get("USER_SNAME"));
    		    	if (userSname.length() > 1) {
    		    		userSname = userSname.substring(0, 1) + "某";
    		    	}
        		    serviceAmount.setUserSname(userSname);
    		    }
    			// 手机号
    		    if (super.isNotEmpty(brhMap.get("PHONE"))) {
    		    	String phone = super.objToString(brhMap.get("PHONE"));
    		    	if (phone.length() > 8) {
    		    		phone = phone.substring(0, 2) + "9888866" + phone.substring(phone.length() - 2);
    		    	}
        		    serviceAmount.setPhone(phone);
    		    }
    			// 身份证号
    		    if (super.isNotEmpty(brhMap.get("PID_NO"))) {
    		    	String pidNo = super.objToString(brhMap.get("PID_NO"));
    		    	if (pidNo.length() > 15) {
    		    		pidNo = pidNo.substring(0, 4) + "9919900101" + pidNo.substring(pidNo.length() - 4);
    		    	}
        		    serviceAmount.setPidNo(pidNo);
    		    }
    			// 用户性别
    		    serviceAmount.setUserSex(super.objToString(brhMap.get("USER_SEX")));
    			// 用户密码
    		    serviceAmount.setUserPass(super.objToString(brhMap.get("USER_PASS")));
    			// 密钥ID
    		    serviceAmount.setSecretId(super.objToString(brhMap.get("SECRET_ID")));
    			// 密码修改时间
    		    serviceAmount.setPassModifyTime(super.objToString(brhMap.get("PASS_MODIFY_TIME")));
    			// 密码错误次数限制(默认6次)
    		    serviceAmount.setPassErrorCountLimit(super.objToString(brhMap.get("PASS_ERROR_COUNT_LIMIT")));
    			// 密码错误次数(成功后重置0)
    		    serviceAmount.setPassErrorCount(super.objToString(brhMap.get("PASS_ERROR_COUNT")));
    			// 用户密码1
    		    serviceAmount.setUserPass1(super.objToString(brhMap.get("USER_PASS_1")));
    			// 用户密码2
    		    serviceAmount.setUserPass2(super.objToString(brhMap.get("USER_PASS_2")));
    			// 用户密码3
    		    serviceAmount.setUserPass3(super.objToString(brhMap.get("USER_PASS_3")));
    			// 客户来源渠道
    		    serviceAmount.setCustOriginChannel(super.objToString(brhMap.get("CUST_ORIGIN_CHANNEL")));
    			// 客户变更渠道
    		    serviceAmount.setCustChangeChannel(super.objToString(brhMap.get("CUST_CHANGE_CHANNEL")));
    			// 所属客户经理
    		    serviceAmount.setBelongCustMng(super.objToString(brhMap.get("BELONG_CUST_MNG")));
    			// 最近经度
    		    serviceAmount.setLateLongitude(super.objToString(brhMap.get("LATE_LONGITUDE")));
    			// 最近纬度
    		    serviceAmount.setLateLatitude(super.objToString(brhMap.get("LATE_LATITUDE")));
    			// 最近网点机构
    		    serviceAmount.setLateOutletsOrg(super.objToString(brhMap.get("LATE_OUTLETS_ORG")));
    			// 最近法人机构
    		    serviceAmount.setLateArtifOrg(super.objToString(brhMap.get("LATE_ARTIF_ORG")));
    			// 最近客户端IP
    		    serviceAmount.setLateClientIp(super.objToString(brhMap.get("LATE_CLIENT_IP")));
    			// 用户类型 0-游客、1-用户、2-签约客户 3-实名认证
    		    serviceAmount.setUserType(super.objToString(brhMap.get("USER_TYPE")));
    		    /** 客户昵称 */
    		    serviceAmount.setReserve1(super.objToString(brhMap.get("RESERVE1")));
    		    /** 预留2 */
    		    serviceAmount.setReserve2(super.objToString(brhMap.get("RESERVE2")));
    		    /** 预留3 */
    		    serviceAmount.setReserve3(super.objToString(brhMap.get("RESERVE3")));
    		    /** 预留4 */
    		    serviceAmount.setReserve4(super.objToString(brhMap.get("RESERVE4")));
    		    /** 预留5 */
    		    serviceAmount.setReserve5(super.objToString(brhMap.get("RESERVE5")));
    			// 1-是、2-否(或空)逻辑删除标识
    		    serviceAmount.setDelIdent(super.objToString(brhMap.get("DEL_IDENT")));
    		    /** 更新时间 */
    		    serviceAmount.setUpdateTime(super.objToString(brhMap.get("UPDATE_TIME")));
    		    /** 更新用户 */
    		    serviceAmount.setUpdateUser(super.objToString(brhMap.get("UPDATE_USER")));
    		    /** 创建时间 */
    		    String createTime = super.objToString(brhMap.get("CREATE_TIME"));
    		    serviceAmount.setCreateTime(createTime);
    		    /** 创建用户 */
    		    serviceAmount.setCreateUser(super.objToString(brhMap.get("CREATE_USER")));
    		    if (super.isNotEmpty(createTime) && createTime.startsWith(bakDate)) {
        			batchLst.add(serviceAmount);
    		    } else {
    		    	super.tblWechatAppletUserMapper.updateByPrimaryKeySelectiveBak(serviceAmount);
    	    		logger.info("微信小程序用户表数据--重新导入--业务--本次更新1条");
    		    }
    		}
    		int batchCount = super.tblWechatAppletUserMapper.insertBatchBak(batchLst);
    		logger.info("微信小程序用户表数据--重新导入--业务--本次插入--batchCount：" + batchCount);
        }

        FileUtil.pathDelete(unzipFilePath);
     	insertResult = true;
     	logger.info("微信小程序用户表数据--重新导入--业务结束");
     	return insertResult;
	}
}
