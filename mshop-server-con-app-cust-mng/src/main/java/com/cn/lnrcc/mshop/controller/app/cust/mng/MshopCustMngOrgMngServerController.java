package com.cn.lnrcc.mshop.controller.app.cust.mng;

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
import com.cn.lnrcc.mshop.config.AppCustMngConfig;
import com.cn.lnrcc.mshop.dba.mobile.MshopDbaMobileOrgMngSelectInterface;
import com.cn.lnrcc.mshop.dba.mobile.MshopDbaMobileOutletsMngSelectInterface;
import com.cn.lnrcc.mshop.plug.redis.CacheInterface;
import com.cn.lnrcc.mshop.entity.app.cust.mng.GetCustMngOrgInfoRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.mng.GetCustMngOrgInfoResponseEntity;

/**
 * @金信微金融客户经理机构管理服务类
 * @author 包洪利
 */
@RestController
@RequestMapping(value = "/app/cust/mng/org")
public class MshopCustMngOrgMngServerController extends BaseMshopController {

	private final static Logger logger = LoggerFactory.getLogger(MshopCustMngOrgMngServerController.class);

	/** 金信微金融对接客户经理小程序模块参数配置类 */
	@Autowired
	private AppCustMngConfig appCustMngConfig;

	/** Redis缓存操作类 */
	@Reference(timeout = 120000)
	private CacheInterface cacheInterface;

    /** 金信微金融数据层手机端网点管理接口 */
    @Reference(timeout = 120000)
    private MshopDbaMobileOutletsMngSelectInterface mshopDbaMobileOutletsMngSelectInterface;

    /** 金信微金融数据层手机端机构管理接口 */
    @Reference(timeout = 120000)
    private MshopDbaMobileOrgMngSelectInterface mshopDbaMobileOrgMngSelectInterface;

    /**
     * @获取客户经理机构信息
     * @param request
     * @param resp
     */
    @RequestMapping(value = "/getCustMngOrgInfo/", method = RequestMethod.POST)
    public void getCustMngOrgInfo(HttpServletRequest request, HttpServletResponse resp) {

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
            GetCustMngOrgInfoRequestEntity getCustMngOrgInfoRequestEntity = GetCustMngOrgInfoRequestEntity.getGetCustMngOrgInfoRequestEntity(appCustMngConfig.getAppPriKey(), reqMap);

            // 应答报文
            GetCustMngOrgInfoResponseEntity getCustMngOrgInfoResponseEntity = new GetCustMngOrgInfoResponseEntity();

            // 校验请求重复
            if (cacheInterface.checkToken(getCustMngOrgInfoRequestEntity.getNonceStr())) {
                logger.info(MessageConst.RETURN_MSG_0000000003);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000003);
                return;
            }

            // 请求报文非空字段校验
            if (!getCustMngOrgInfoRequestEntity.checkIsEmpty()) {
                logger.info(getCustMngOrgInfoRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000006, getCustMngOrgInfoResponseEntity.getGetCustMngOrgInfoResponseEntityMap());
                return;
            }

            // 规定最大长度的字段
            if (!getCustMngOrgInfoRequestEntity.checkOverBit()) {
                logger.info(getCustMngOrgInfoRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000009, getCustMngOrgInfoResponseEntity.getGetCustMngOrgInfoResponseEntityMap());
                return;
            }
            
            getCustMngOrgInfoResponseEntity.setGetCustMngOrgInfoResponseEntityBodyMap(
            		mshopDbaMobileOutletsMngSelectInterface.getCustMngOrgInfoByCustMngNo(getCustMngOrgInfoRequestEntity.getCustMngNo()));
            
            getCustMngOrgInfoResponseEntity.setGetCustMngOrgInfoResponseEntityBodyMap(
            		mshopDbaMobileOrgMngSelectInterface.getOrgInfoByOrgNo(getCustMngOrgInfoResponseEntity.getOrgNo()));
            
            // 随机字符串
            getCustMngOrgInfoResponseEntity.setNonceStr(getCustMngOrgInfoRequestEntity.getNonceStr());
            logger.info(getCustMngOrgInfoResponseEntity.getErrorMsg());
            super.responseCommitSuccess(resp, request, getCustMngOrgInfoResponseEntity.getGetCustMngOrgInfoResponseEntityMap());
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000001);
        }
    }

}
