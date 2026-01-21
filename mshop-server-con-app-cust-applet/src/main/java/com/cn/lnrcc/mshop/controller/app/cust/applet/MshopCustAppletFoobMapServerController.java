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
import com.cn.lnrcc.mshop.dock.inside.directc.wgs.MshopDockInsideDirectcWgsFoodMapInterface;
import com.cn.lnrcc.mshop.plug.redis.CacheInterface;
import com.cn.lnrcc.mshop.entity.app.cust.applet.GetNearbyMchntListRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.GetNearbyMchntListResponseEntity;

/**
 * @金信微金融客户小程序吃货地图服务类
 * @author 包洪利
 */
@RestController
@RequestMapping(value = "/app/cust/applet/foob/map")
public class MshopCustAppletFoobMapServerController extends BaseMshopController {

	private final static Logger logger = LoggerFactory.getLogger(MshopCustAppletFoobMapServerController.class);

	/** 金信微金融对接客户小程序模块参数配置类 */
	@Autowired
	private AppCustAppletConfig appCustAppletConfig;

	/** Redis缓存操作类 */
	@Reference(timeout = 120000)
	private CacheInterface cacheInterface;

    /** 金信微金融--对接服务层--内部直连--wgs--吃货地图--服务接口 */
    @Reference(timeout = 120000)
    private MshopDockInsideDirectcWgsFoodMapInterface mshopDockInsideDirectcWgsFoodMapInterface;

    /**
     * @获取附近商户列表
     * @param request
     * @param resp
     */
    @RequestMapping(value = "/getNearbyMchntList/", method = RequestMethod.POST)
    public void getNearbyMchntList(HttpServletRequest request, HttpServletResponse resp) {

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
            GetNearbyMchntListRequestEntity getNearbyMchntListRequestEntity = GetNearbyMchntListRequestEntity.getGetNearbyMchntListRequestEntity(appCustAppletConfig.getAppKey(), reqMap);

            // 应答报文
            GetNearbyMchntListResponseEntity getNearbyMchntListResponseEntity = new GetNearbyMchntListResponseEntity();

            // 校验请求重复
            if (cacheInterface.checkToken(getNearbyMchntListRequestEntity.getNonceStr())) {
                logger.info(MessageConst.RETURN_MSG_0000000003);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000003);
                return;
            }

            // 请求报文是否合法校验
            if (!appCustAppletConfig.getMchntNo().equals(getNearbyMchntListRequestEntity.getMchntNo())) {
                logger.info(MessageConst.RETURN_MSG_1000000023);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_1000000023);
                return;
            }

            // 请求报文非空字段校验
            if (!getNearbyMchntListRequestEntity.checkIsEmpty()) {
                logger.info(getNearbyMchntListRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000006, getNearbyMchntListResponseEntity.getGetNearbyMchntListResponseEntityMap());
                return;
            }

            // 摘要
            if (!getNearbyMchntListRequestEntity.checkDigest()) {
                logger.info(MessageConst.RETURN_MSG_0000000008);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000008, getNearbyMchntListResponseEntity.getGetNearbyMchntListResponseEntityMap());
                return;
            }

            // 规定最大长度的字段
            if (!getNearbyMchntListRequestEntity.checkOverBit()) {
                logger.info(getNearbyMchntListRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000009, getNearbyMchntListResponseEntity.getGetNearbyMchntListResponseEntityMap());
                return;
            }
            
            getNearbyMchntListResponseEntity.setGetNearbyMchntListResponseEntityBodyMap(
            		mshopDockInsideDirectcWgsFoodMapInterface.getNearbyMchntList(
            				getNearbyMchntListRequestEntity.getGetNearbyMchntListRequestEntityBodyMap()));

            // 随机字符串
            getNearbyMchntListResponseEntity.setNonceStr(getNearbyMchntListRequestEntity.getNonceStr());
            logger.info(getNearbyMchntListResponseEntity.getErrorMsg());
            super.responseCommitSuccess(resp, request, getNearbyMchntListResponseEntity.getGetNearbyMchntListResponseEntityMap());
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000001);
        }
    }

}
