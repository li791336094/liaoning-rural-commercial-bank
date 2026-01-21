package com.cn.lnrcc.mshop.controller.api.esb.mshop;

import java.util.HashMap;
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
import com.cn.lnrcc.framework.controller.BaseEsbController;
import com.cn.lnrcc.mshop.common.MessageConst;
import com.cn.lnrcc.mshop.config.ApiEsbConfig;
import com.cn.lnrcc.mshop.dock.inside.directc.crm.MshopDockInsideDirectcCrmTagInterface;
import com.cn.lnrcc.mshop.plug.redis.CacheInterface;

import com.cn.lnrcc.mshop.entity.api.esb.mshop.MshopApiEsbMSHOPC012000426ReqEntity;
import com.cn.lnrcc.mshop.entity.api.esb.mshop.MshopApiEsbMSHOPC012000426RespEntity;

/**
 * @金信微金融--API接口层--ESB代理--金融微店--通用客户信息管理--服务类
 * @author 包洪利
 */
@RestController
public class MshopApiEsbMSHOPC0120004ServerController extends BaseEsbController {

    private final static Logger logger = LoggerFactory.getLogger(MshopApiEsbMSHOPC0120004ServerController.class);

    /** API接口层--金信微金融API接口层ESB代理服务群配置 */
    @Autowired
    private ApiEsbConfig apiEsbConfig;
    
    /** Redis缓存服务 */
    @Reference(timeout = 120000)
    private CacheInterface cacheInterface;
    
    /** 金信微金融--对接服务层--内部直连--crm--查询--服务接口 */
    @Reference(timeout = 120000)
    private MshopDockInsideDirectcCrmTagInterface mshopDockInsideDirectcCrmTagInterface;

    /**
     * @调用客户自定义标签修改
     */
    @RequestMapping(value = "/api/esb/mshop/custTag/custCustomTagModify/", method = RequestMethod.POST)
    public void call26ToCustTag0002(HttpServletRequest request, HttpServletResponse resp) {

        try {
            // 解析请求参数
            Map<String, Object> reqMap = super.requestToMap(request);

            // 校验请求是否为空
            if (super.isEmpty(reqMap)) {
                logger.info(MessageConst.RETURN_MSG_0000000002);
                super.responseCommitError(apiEsbConfig.getSysName(), resp, request, MessageConst.RETURN_MSG_0000000002);
                return;
            }

            // 金信微金融--API接口层--ESB代理--金融微店--通用客户信息管理--客户自定义标签修改--应答--实体
            MshopApiEsbMSHOPC012000426ReqEntity mshopApiEsbMSHOPC012000426ReqEntity = new MshopApiEsbMSHOPC012000426ReqEntity(reqMap, apiEsbConfig.getRespCode(), apiEsbConfig.getRespMsg());

            // 金信微金融--API接口层--ESB代理--金融微店--通用客户信息管理--客户自定义标签修改--应答--实体
            MshopApiEsbMSHOPC012000426RespEntity mshopApiEsbMSHOPC012000426RespEntity = new MshopApiEsbMSHOPC012000426RespEntity(reqMap, apiEsbConfig.getRespCode(), apiEsbConfig.getRespMsg());

//            // 校验请求IP白名单
//            String requestIp = super.getIpAddress(request);
//            if (!apiEsbConfig.getMpRequestIp().containsKey(requestIp)) {
//                logger.info(MessageConst.RETURN_MSG_0000000010 + "--requestIp:" + requestIp);
//                super.responseCommitError(apiEsbConfig.getSysName(), resp, request, MessageConst.RETURN_MSG_0000000010, mshopApiEsbMSHOPC012000426RespEntity.getMshopApiEsbMSHOPC012000426RespEntityMap());
//                return;
//            }

            // 校验请求重复
            if (cacheInterface.checkToken(mshopApiEsbMSHOPC012000426ReqEntity.getNonceStr())) {
                logger.info(MessageConst.RETURN_MSG_0000000003);
                super.responseCommitError(apiEsbConfig.getSysName(), resp, request, MessageConst.RETURN_MSG_0000000003, mshopApiEsbMSHOPC012000426RespEntity.getMshopApiEsbMSHOPC012000426RespEntityMap());
                return;
            }

            // 请求报文非空字段校验
            if (!mshopApiEsbMSHOPC012000426ReqEntity.checkIsEmpty()) {
                logger.info(mshopApiEsbMSHOPC012000426ReqEntity.getMessage());
                super.responseCommitError(apiEsbConfig.getSysName(), resp, request, MessageConst.RETURN_MSG_0000000006, mshopApiEsbMSHOPC012000426RespEntity.getMshopApiEsbMSHOPC012000426RespEntityMap());
                return;
            }

            // 规定最大长度的字段
            if (!mshopApiEsbMSHOPC012000426ReqEntity.checkOverBit()) {
                logger.info(mshopApiEsbMSHOPC012000426ReqEntity.getMessage());
                super.responseCommitError(apiEsbConfig.getSysName(), resp, request, MessageConst.RETURN_MSG_0000000009, mshopApiEsbMSHOPC012000426RespEntity.getMshopApiEsbMSHOPC012000426RespEntityMap());
                return;
            }
            
            Map<String, Object> mpParam = new HashMap<String, Object>();
        	// 随机码
        	mpParam.put("nonceStr", mshopApiEsbMSHOPC012000426ReqEntity.getNonceStr());
        	// 客户经理柜员号
        	mpParam.put("custMngTellerNo", mshopApiEsbMSHOPC012000426ReqEntity.getCustMngTellerNo());
        	// 页号
        	mpParam.put("pageNo", mshopApiEsbMSHOPC012000426ReqEntity.getPageNo());
        	// 页件数
        	mpParam.put("pageSize", mshopApiEsbMSHOPC012000426ReqEntity.getPageSize());
        	// 客户经理ID
        	mpParam.put("custId", mshopApiEsbMSHOPC012000426ReqEntity.getCustId());
        	// 客户经理ID
        	mpParam.put("tagIdGroup", mshopApiEsbMSHOPC012000426ReqEntity.getTagIdGroup());

        	mshopApiEsbMSHOPC012000426RespEntity.setMshopApiEsbMSHOPC012000426RespEntityMapBody(
        			mshopDockInsideDirectcCrmTagInterface.custCustomTagModify(mpParam));            

            logger.info(mshopApiEsbMSHOPC012000426RespEntity.getRspMsg());
            super.responseCommitSuccess(apiEsbConfig.getSysName(), resp, request, mshopApiEsbMSHOPC012000426RespEntity.getMshopApiEsbMSHOPC012000426RespEntityMap());
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            super.responseCommitError(apiEsbConfig.getSysName(), resp, request, MessageConst.RETURN_MSG_0000000001);
        }
    }

}
