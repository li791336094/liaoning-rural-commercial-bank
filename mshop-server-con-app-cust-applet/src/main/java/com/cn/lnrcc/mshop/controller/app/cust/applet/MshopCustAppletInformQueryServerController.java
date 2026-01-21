package com.cn.lnrcc.mshop.controller.app.cust.applet;

import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.dubbo.config.annotation.Reference;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.cn.lnrcc.framework.controller.BaseMshopController;
import com.cn.lnrcc.mshop.common.MessageConst;
import com.cn.lnrcc.mshop.config.AppCustAppletConfig;
import com.cn.lnrcc.mshop.dba.flycms.MshopDbaFlycmsArticleMngSelectInterface;
import com.cn.lnrcc.mshop.dba.mobile.MshopDbaMobileCustMngSelectInterface;
import com.cn.lnrcc.mshop.dba.mobile.MshopDbaMobileOrgMngSelectInterface;
import com.cn.lnrcc.mshop.dba.mobile.MshopDbaMobileOutletsMngSelectInterface;
import com.cn.lnrcc.mshop.plug.redis.CacheInterface;
import com.cn.lnrcc.mshop.entity.app.cust.applet.GetArticleListRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.GetArticleListResponseEntity;

/**
 * @金信微金融客户小程序资讯查询服务类
 * @author 包洪利
 */
@RestController
@RequestMapping(value = "/app/cust/applet/inform/query")
public class MshopCustAppletInformQueryServerController extends BaseMshopController {

	private final static Logger logger = LoggerFactory.getLogger(MshopCustAppletInformQueryServerController.class);

	/** 金信微金融对接客户小程序模块参数配置类 */
	@Autowired
	private AppCustAppletConfig appCustAppletConfig;

	/** Redis缓存操作类 */
	@Reference(timeout = 120000)
	private CacheInterface cacheInterface;

    /** 金信微金融数据层手机端机构管理接口 */
    @Reference(timeout = 120000)
    private MshopDbaMobileOrgMngSelectInterface mshopDbaMobileOrgMngSelectInterface;

    /** 金信微金融数据层手机端网点管理接口 */
    @Reference(timeout = 120000)
    private MshopDbaMobileOutletsMngSelectInterface mshopDbaMobileOutletsMngSelectInterface;

    /** 金信微金融数据层文章资讯文章管理接口 */
    @Reference(timeout = 120000)
    private MshopDbaFlycmsArticleMngSelectInterface mshopDbaFlycmsArticleMngSelectInterface;

    /**
     * @获取文章列表
     * @param request
     * @param resp
     */
    @RequestMapping(value = "/getArticleList/", method = RequestMethod.POST)
    public void getArticleList(HttpServletRequest request, HttpServletResponse resp) {

        try {
            // 解析请求参数
            Map<String, Object> reqMap = super.requestToMap(request);

            // 校验请求是否为空
            if (super.isEmpty(reqMap)) {
                logger.info(MessageConst.RETURN_MSG_0000000002);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000002);
                return;
            }

            // 请求报文
            GetArticleListRequestEntity getArticleListRequestEntity = GetArticleListRequestEntity.getGetArticleListRequestEntity(appCustAppletConfig.getAppKey(), reqMap);

            // 应答报文
            GetArticleListResponseEntity getArticleListResponseEntity = new GetArticleListResponseEntity();

            // 校验请求重复
            if (cacheInterface.checkToken(getArticleListRequestEntity.getNonceStr())) {
                logger.info(MessageConst.RETURN_MSG_0000000003);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000003);
                return;
            }

            // 请求报文是否合法校验
            if (!appCustAppletConfig.getMchntNo().equals(getArticleListRequestEntity.getMchntNo())) {
                logger.info(MessageConst.RETURN_MSG_1000000023);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_1000000023);
                return;
            }

            // 请求报文非空字段校验
            if (!getArticleListRequestEntity.checkIsEmpty()) {
                logger.info(getArticleListRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000006, getArticleListResponseEntity.getGetArticleListResponseEntityMap());
                return;
            }

            // 摘要
            if (!getArticleListRequestEntity.checkDigest()) {
                logger.info(MessageConst.RETURN_MSG_0000000008);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000008, getArticleListResponseEntity.getGetArticleListResponseEntityMap());
                return;
            }

            // 规定最大长度的字段
            if (!getArticleListRequestEntity.checkOverBit()) {
                logger.info(getArticleListRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000009, getArticleListResponseEntity.getGetArticleListResponseEntityMap());
                return;
            }
            
            if (super.isEmpty(getArticleListRequestEntity.getBranchId())) {
            	if (super.isNotEmpty(getArticleListRequestEntity.getManagerId())) {
                    Map<String, Object> mpCustMngOrgInfo = mshopDbaMobileOutletsMngSelectInterface.getCustMngOrgInfoByCustMngNo(getArticleListRequestEntity.getManagerId());
                    if (MessageConst.RETURN_CODE_0.equals(mpCustMngOrgInfo.get("errorCode"))) {
            			// 机构号
            			String orgNo = (String) mpCustMngOrgInfo.get("orgNo");
            			Map<String, Object> mpOrgInfo = mshopDbaMobileOrgMngSelectInterface.getOrgInfoByOrgNo(orgNo);
                        if (MessageConst.RETURN_CODE_0.equals(mpOrgInfo.get("errorCode"))) {
                			// 法人机构号
                			getArticleListRequestEntity.setBranchId((String) mpOrgInfo.get("artifOrgNo"));
                        }
                    }
            	} else {
        			// 法人机构号 当法人机构和客户经理ID都为空时默认查询省联社
        			getArticleListRequestEntity.setBranchId("0000");
            	}
            }
            
            getArticleListResponseEntity.setGetArticleListResponseEntityBodyMap(
            		mshopDbaFlycmsArticleMngSelectInterface.getArticleInfo(getArticleListRequestEntity.getGetArticleListRequestEntityBodyMap()));

            // 随机字符串
            getArticleListResponseEntity.setNonceStr(getArticleListRequestEntity.getNonceStr());
            logger.info(getArticleListResponseEntity.getErrorMsg());
            super.responseCommitSuccess(resp, request, getArticleListResponseEntity.getGetArticleListResponseEntityMap());
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000001);
        }
    }

}
