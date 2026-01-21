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
import com.cn.lnrcc.mshop.dba.mobile.MshopDbaMobileParkCodeplateSelectInterface;
import com.cn.lnrcc.mshop.dba.mobile.MshopDbaMobileParkCodeplateTransInterface;
import com.cn.lnrcc.mshop.entity.app.cust.applet.DisableParkCodeplateInfoRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.DisableParkCodeplateInfoResponseEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.EnableParkCodeplateInfoRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.EnableParkCodeplateInfoResponseEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.GetVehicleMasterParkCodeplateInfoRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.GetVehicleMasterParkCodeplateInfoResponseEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.GetVehicleMasterParkCodeplateListRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.GetVehicleMasterParkCodeplateListResponseEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.ModifyParkCodeplateInfoRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.ModifyParkCodeplateInfoResponseEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.ShowParkCodeplateInfoRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.ShowParkCodeplateInfoResponseEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.SignParkCodeplateFuncRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.SignParkCodeplateFuncResponseEntity;
import com.cn.lnrcc.mshop.plug.redis.CacheInterface;

/**
 * @金信微金融客户小程序停车码牌服务类
 * @author wanghui
 */
@RestController
@RequestMapping(value = "/app/cust/applet/park/codeplate")
public class MshopCustAppletParkCodeplateServerController extends BaseMshopController {

	private final static Logger logger = LoggerFactory.getLogger(MshopCustAppletParkCodeplateServerController.class);

	/** 金信微金融对接客户小程序模块参数配置类 */
	@Autowired
	private AppCustAppletConfig appCustAppletConfig;

	/** Redis缓存操作类 */
	@Reference(timeout = 120000)
	private CacheInterface cacheInterface;
	
	/** 金信微金融数据层手机端停车码牌接口 */
	@Reference(timeout = 120000)
	private MshopDbaMobileParkCodeplateSelectInterface mshopDbaMobileParkCodeplateSelectInterface;
	
	/** 金信微金融数据层手机端停车码牌事务接口 */
	@Reference(timeout = 120000)
	private MshopDbaMobileParkCodeplateTransInterface mshopDbaMobileParkCodeplateTransInterface;
	
    /**
     * @获取车主停车码牌列表
     * @param request
     * @param resp
     */
    @RequestMapping(value = "/getVehicleMasterParkCodeplateList/", method = RequestMethod.POST)
    public void getVehicleMasterParkCodeplateList(HttpServletRequest request, HttpServletResponse resp) {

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
            GetVehicleMasterParkCodeplateListRequestEntity getVehicleMasterParkCodeplateListRequestEntity = GetVehicleMasterParkCodeplateListRequestEntity.getGetVehicleMasterParkCodeplateListRequestEntity(appCustAppletConfig.getAppKey(), reqMap);

            // 应答报文
            GetVehicleMasterParkCodeplateListResponseEntity getVehicleMasterParkCodeplateListResponseEntity = new GetVehicleMasterParkCodeplateListResponseEntity();

            // 校验请求重复
            if (cacheInterface.checkToken(getVehicleMasterParkCodeplateListRequestEntity.getNonceStr())) {
                logger.info(MessageConst.RETURN_MSG_0000000003);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000003);
                return;
            }

            // 请求报文是否合法校验
            if (!appCustAppletConfig.getMchntNo().equals(getVehicleMasterParkCodeplateListRequestEntity.getMchntNo())) {
                logger.info(MessageConst.RETURN_MSG_1000000023);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_1000000023);
                return;
            }

            // 请求报文非空字段校验
            if (!getVehicleMasterParkCodeplateListRequestEntity.checkIsEmpty()) {
                logger.info(getVehicleMasterParkCodeplateListRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000006, getVehicleMasterParkCodeplateListResponseEntity.getGetVehicleMasterParkCodeplateListResponseEntityMap());
                return;
            }

            // 摘要
            if (!getVehicleMasterParkCodeplateListRequestEntity.checkDigest()) {
                logger.info(MessageConst.RETURN_MSG_0000000008);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000008, getVehicleMasterParkCodeplateListResponseEntity.getGetVehicleMasterParkCodeplateListResponseEntityMap());
                return;
            }

            // 规定最大长度的字段
            if (!getVehicleMasterParkCodeplateListRequestEntity.checkOverBit()) {
                logger.info(getVehicleMasterParkCodeplateListRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000009, getVehicleMasterParkCodeplateListResponseEntity.getGetVehicleMasterParkCodeplateListResponseEntityMap());
                return;
            }
            
            getVehicleMasterParkCodeplateListResponseEntity.setGetVehicleMasterParkCodeplateListResponseEntityBodyMap(
            		mshopDbaMobileParkCodeplateSelectInterface.getVehicleMasterParkCodeplateList(
            				appCustAppletConfig.getAppId(), getVehicleMasterParkCodeplateListRequestEntity.getGetVehicleMasterParkCodeplateListRequestEntityBodyMap()));

            // 随机字符串
            getVehicleMasterParkCodeplateListResponseEntity.setNonceStr(getVehicleMasterParkCodeplateListRequestEntity.getNonceStr());
            logger.info(getVehicleMasterParkCodeplateListResponseEntity.getErrorMsg());
            super.responseCommitSuccess(resp, request, getVehicleMasterParkCodeplateListResponseEntity.getGetVehicleMasterParkCodeplateListResponseEntityMap());
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000001);
        }
    }

    /**
     * @签约停车码牌功能
     * @param request
     * @param resp
     */
    @RequestMapping(value = "/signParkCodeplateFunc/", method = RequestMethod.POST)
    public void signParkCodeplateFunc(HttpServletRequest request, HttpServletResponse resp) {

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
            SignParkCodeplateFuncRequestEntity signParkCodeplateFuncRequestEntity = SignParkCodeplateFuncRequestEntity.getSignParkCodeplateFuncRequestEntity(appCustAppletConfig.getAppKey(), reqMap);

            // 应答报文
            SignParkCodeplateFuncResponseEntity signParkCodeplateFuncResponseEntity = new SignParkCodeplateFuncResponseEntity();

            // 校验请求重复
            if (cacheInterface.checkToken(signParkCodeplateFuncRequestEntity.getNonceStr())) {
                logger.info(MessageConst.RETURN_MSG_0000000003);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000003);
                return;
            }

            // 请求报文是否合法校验
            if (!appCustAppletConfig.getMchntNo().equals(signParkCodeplateFuncRequestEntity.getMchntNo())) {
                logger.info(MessageConst.RETURN_MSG_1000000023);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_1000000023);
                return;
            }

            // 请求报文非空字段校验
            if (!signParkCodeplateFuncRequestEntity.checkIsEmpty()) {
                logger.info(signParkCodeplateFuncRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000006, signParkCodeplateFuncResponseEntity.getSignParkCodeplateFuncResponseEntityMap());
                return;
            }

            // 摘要
            if (!signParkCodeplateFuncRequestEntity.checkDigest()) {
                logger.info(MessageConst.RETURN_MSG_0000000008);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000008, signParkCodeplateFuncResponseEntity.getSignParkCodeplateFuncResponseEntityMap());
                return;
            }

            // 规定最大长度的字段
            if (!signParkCodeplateFuncRequestEntity.checkOverBit()) {
                logger.info(signParkCodeplateFuncRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000009, signParkCodeplateFuncResponseEntity.getSignParkCodeplateFuncResponseEntityMap());
                return;
            }

            signParkCodeplateFuncResponseEntity.setSignParkCodeplateFuncResponseEntityBodyMap(
            		mshopDbaMobileParkCodeplateTransInterface.signParkCodeplateFunc(appCustAppletConfig.getAppId(), signParkCodeplateFuncRequestEntity.getSignParkCodeplateFuncRequestEntityBodyMap()));

            // 随机字符串
            signParkCodeplateFuncResponseEntity.setNonceStr(signParkCodeplateFuncRequestEntity.getNonceStr());
            logger.info(signParkCodeplateFuncResponseEntity.getErrorMsg());
            super.responseCommitSuccess(resp, request, signParkCodeplateFuncResponseEntity.getSignParkCodeplateFuncResponseEntityMap());
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000001);
        }
    }

    /**
     * @修改停车码牌信息
     * @param request
     * @param resp
     */
    @RequestMapping(value = "/modifyParkCodeplateInfo/", method = RequestMethod.POST)
    public void modifyParkCodeplateInfo(HttpServletRequest request, HttpServletResponse resp) {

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
            ModifyParkCodeplateInfoRequestEntity modifyParkCodeplateInfoRequestEntity = ModifyParkCodeplateInfoRequestEntity.getModifyParkCodeplateInfoRequestEntity(appCustAppletConfig.getAppKey(), reqMap);

            // 应答报文
            ModifyParkCodeplateInfoResponseEntity modifyParkCodeplateInfoResponseEntity = new ModifyParkCodeplateInfoResponseEntity();

            // 校验请求重复
            if (cacheInterface.checkToken(modifyParkCodeplateInfoRequestEntity.getNonceStr())) {
                logger.info(MessageConst.RETURN_MSG_0000000003);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000003);
                return;
            }

            // 请求报文是否合法校验
            if (!appCustAppletConfig.getMchntNo().equals(modifyParkCodeplateInfoRequestEntity.getMchntNo())) {
                logger.info(MessageConst.RETURN_MSG_1000000023);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_1000000023);
                return;
            }

            // 请求报文非空字段校验
            if (!modifyParkCodeplateInfoRequestEntity.checkIsEmpty()) {
                logger.info(modifyParkCodeplateInfoRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000006, modifyParkCodeplateInfoResponseEntity.getModifyParkCodeplateInfoResponseEntityMap());
                return;
            }

            // 摘要
            if (!modifyParkCodeplateInfoRequestEntity.checkDigest()) {
                logger.info(MessageConst.RETURN_MSG_0000000008);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000008, modifyParkCodeplateInfoResponseEntity.getModifyParkCodeplateInfoResponseEntityMap());
                return;
            }

            // 规定最大长度的字段
            if (!modifyParkCodeplateInfoRequestEntity.checkOverBit()) {
                logger.info(modifyParkCodeplateInfoRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000009, modifyParkCodeplateInfoResponseEntity.getModifyParkCodeplateInfoResponseEntityMap());
                return;
            }

            modifyParkCodeplateInfoResponseEntity.setModifyParkCodeplateInfoResponseEntityBodyMap(
            		mshopDbaMobileParkCodeplateTransInterface.modifyParkCodeplateInfo(
            				modifyParkCodeplateInfoRequestEntity.getModifyParkCodeplateInfoRequestEntityBodyMap()));;
            // 随机字符串
            modifyParkCodeplateInfoResponseEntity.setNonceStr(modifyParkCodeplateInfoRequestEntity.getNonceStr());
            logger.info(modifyParkCodeplateInfoResponseEntity.getErrorMsg());
            super.responseCommitSuccess(resp, request, modifyParkCodeplateInfoResponseEntity.getModifyParkCodeplateInfoResponseEntityMap());
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000001);
        }
    }

    /**
     * @启用停车码牌信息
     * @param request
     * @param resp
     */
    @RequestMapping(value = "/enableParkCodeplateInfo/", method = RequestMethod.POST)
    public void enableParkCodeplateInfo(HttpServletRequest request, HttpServletResponse resp) {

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
            EnableParkCodeplateInfoRequestEntity enableParkCodeplateInfoRequestEntity = EnableParkCodeplateInfoRequestEntity.getEnableParkCodeplateInfoRequestEntity(appCustAppletConfig.getAppKey(), reqMap);

            // 应答报文
            EnableParkCodeplateInfoResponseEntity enableParkCodeplateInfoResponseEntity = new EnableParkCodeplateInfoResponseEntity();

            // 校验请求重复
            if (cacheInterface.checkToken(enableParkCodeplateInfoRequestEntity.getNonceStr())) {
                logger.info(MessageConst.RETURN_MSG_0000000003);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000003);
                return;
            }

            // 请求报文是否合法校验
            if (!appCustAppletConfig.getMchntNo().equals(enableParkCodeplateInfoRequestEntity.getMchntNo())) {
                logger.info(MessageConst.RETURN_MSG_1000000023);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_1000000023);
                return;
            }

            // 请求报文非空字段校验
            if (!enableParkCodeplateInfoRequestEntity.checkIsEmpty()) {
                logger.info(enableParkCodeplateInfoRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000006, enableParkCodeplateInfoResponseEntity.getEnableParkCodeplateInfoResponseEntityMap());
                return;
            }

            // 摘要
            if (!enableParkCodeplateInfoRequestEntity.checkDigest()) {
                logger.info(MessageConst.RETURN_MSG_0000000008);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000008, enableParkCodeplateInfoResponseEntity.getEnableParkCodeplateInfoResponseEntityMap());
                return;
            }

            // 规定最大长度的字段
            if (!enableParkCodeplateInfoRequestEntity.checkOverBit()) {
                logger.info(enableParkCodeplateInfoRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000009, enableParkCodeplateInfoResponseEntity.getEnableParkCodeplateInfoResponseEntityMap());
                return;
            }

            enableParkCodeplateInfoResponseEntity.setEnableParkCodeplateInfoResponseEntityBodyMap(
            		mshopDbaMobileParkCodeplateTransInterface.enableParkCodeplateInfo(
            				enableParkCodeplateInfoRequestEntity.getEnableParkCodeplateInfoRequestEntityBodyMap()));;
            
            // 随机字符串
            enableParkCodeplateInfoResponseEntity.setNonceStr(enableParkCodeplateInfoRequestEntity.getNonceStr());
            logger.info(enableParkCodeplateInfoResponseEntity.getErrorMsg());
            super.responseCommitSuccess(resp, request, enableParkCodeplateInfoResponseEntity.getEnableParkCodeplateInfoResponseEntityMap());
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000001);
        }
    }

    /**
     * @停用停车码牌信息
     * @param request
     * @param resp
     */
    @RequestMapping(value = "/disableParkCodeplateInfo/", method = RequestMethod.POST)
    public void disableParkCodeplateInfo(HttpServletRequest request, HttpServletResponse resp) {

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
            DisableParkCodeplateInfoRequestEntity disableParkCodeplateInfoRequestEntity = DisableParkCodeplateInfoRequestEntity.getDisableParkCodeplateInfoRequestEntity(appCustAppletConfig.getAppKey(), reqMap);

            // 应答报文
            DisableParkCodeplateInfoResponseEntity disableParkCodeplateInfoResponseEntity = new DisableParkCodeplateInfoResponseEntity();

            // 校验请求重复
            if (cacheInterface.checkToken(disableParkCodeplateInfoRequestEntity.getNonceStr())) {
                logger.info(MessageConst.RETURN_MSG_0000000003);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000003);
                return;
            }

            // 请求报文是否合法校验
            if (!appCustAppletConfig.getMchntNo().equals(disableParkCodeplateInfoRequestEntity.getMchntNo())) {
                logger.info(MessageConst.RETURN_MSG_1000000023);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_1000000023);
                return;
            }

            // 请求报文非空字段校验
            if (!disableParkCodeplateInfoRequestEntity.checkIsEmpty()) {
                logger.info(disableParkCodeplateInfoRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000006, disableParkCodeplateInfoResponseEntity.getDisableParkCodeplateInfoResponseEntityMap());
                return;
            }

            // 摘要
            if (!disableParkCodeplateInfoRequestEntity.checkDigest()) {
                logger.info(MessageConst.RETURN_MSG_0000000008);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000008, disableParkCodeplateInfoResponseEntity.getDisableParkCodeplateInfoResponseEntityMap());
                return;
            }

            // 规定最大长度的字段
            if (!disableParkCodeplateInfoRequestEntity.checkOverBit()) {
                logger.info(disableParkCodeplateInfoRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000009, disableParkCodeplateInfoResponseEntity.getDisableParkCodeplateInfoResponseEntityMap());
                return;
            }

            disableParkCodeplateInfoResponseEntity.setDisableParkCodeplateInfoResponseEntityBodyMap(
            		mshopDbaMobileParkCodeplateTransInterface.disableParkCodeplateInfo(
            				disableParkCodeplateInfoRequestEntity.getDisableParkCodeplateInfoRequestEntityBodyMap()));
            
            // 随机字符串
            disableParkCodeplateInfoResponseEntity.setNonceStr(disableParkCodeplateInfoRequestEntity.getNonceStr());
            logger.info(disableParkCodeplateInfoResponseEntity.getErrorMsg());
            super.responseCommitSuccess(resp, request, disableParkCodeplateInfoResponseEntity.getDisableParkCodeplateInfoResponseEntityMap());
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000001);
        }
    }

    /**
     * @展示停车码牌信息
     * @param request
     * @param resp
     */
    @RequestMapping(value = "/showParkCodeplateInfo/", method = RequestMethod.POST)
    public void showParkCodeplateInfo(HttpServletRequest request, HttpServletResponse resp) {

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
            ShowParkCodeplateInfoRequestEntity showParkCodeplateInfoRequestEntity = ShowParkCodeplateInfoRequestEntity.getShowParkCodeplateInfoRequestEntity(appCustAppletConfig.getAppKey(), reqMap);

            // 应答报文
            ShowParkCodeplateInfoResponseEntity showParkCodeplateInfoResponseEntity = new ShowParkCodeplateInfoResponseEntity();

            // 校验请求重复
            if (cacheInterface.checkToken(showParkCodeplateInfoRequestEntity.getNonceStr())) {
                logger.info(MessageConst.RETURN_MSG_0000000003);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000003);
                return;
            }

            // 请求报文是否合法校验
            if (!appCustAppletConfig.getMchntNo().equals(showParkCodeplateInfoRequestEntity.getMchntNo())) {
                logger.info(MessageConst.RETURN_MSG_1000000023);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_1000000023);
                return;
            }

            // 请求报文非空字段校验
            if (!showParkCodeplateInfoRequestEntity.checkIsEmpty()) {
                logger.info(showParkCodeplateInfoRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000006, showParkCodeplateInfoResponseEntity.getShowParkCodeplateInfoResponseEntityMap());
                return;
            }

            // 摘要
            if (!showParkCodeplateInfoRequestEntity.checkDigest()) {
                logger.info(MessageConst.RETURN_MSG_0000000008);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000008, showParkCodeplateInfoResponseEntity.getShowParkCodeplateInfoResponseEntityMap());
                return;
            }

            // 规定最大长度的字段
            if (!showParkCodeplateInfoRequestEntity.checkOverBit()) {
                logger.info(showParkCodeplateInfoRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000009, showParkCodeplateInfoResponseEntity.getShowParkCodeplateInfoResponseEntityMap());
                return;
            }

            showParkCodeplateInfoResponseEntity.setShowParkCodeplateInfoResponseEntityBodyMap(
            		mshopDbaMobileParkCodeplateSelectInterface.showParkCodeplateInfo(
            				showParkCodeplateInfoRequestEntity.getShowParkCodeplateInfoRequestEntityBodyMap()));
            // 随机字符串
            showParkCodeplateInfoResponseEntity.setNonceStr(showParkCodeplateInfoRequestEntity.getNonceStr());
            logger.info(showParkCodeplateInfoResponseEntity.getErrorMsg());
            super.responseCommitSuccess(resp, request, showParkCodeplateInfoResponseEntity.getShowParkCodeplateInfoResponseEntityMap());
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000001);
        }
    }

    /**
     * @获取车主停车码牌信息
     * @param request
     * @param resp
     */
    @RequestMapping(value = "/getVehicleMasterParkCodeplateInfo/", method = RequestMethod.POST)
    public void getVehicleMasterParkCodeplateInfo(HttpServletRequest request, HttpServletResponse resp) {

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
            GetVehicleMasterParkCodeplateInfoRequestEntity getVehicleMasterParkCodeplateInfoRequestEntity = GetVehicleMasterParkCodeplateInfoRequestEntity.getGetVehicleMasterParkCodeplateInfoRequestEntity(appCustAppletConfig.getAppKey(), reqMap);

            // 应答报文
            GetVehicleMasterParkCodeplateInfoResponseEntity getVehicleMasterParkCodeplateInfoResponseEntity = new GetVehicleMasterParkCodeplateInfoResponseEntity();

            // 校验请求重复
            if (cacheInterface.checkToken(getVehicleMasterParkCodeplateInfoRequestEntity.getNonceStr())) {
                logger.info(MessageConst.RETURN_MSG_0000000003);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000003);
                return;
            }

            // 请求报文是否合法校验
            if (!appCustAppletConfig.getMchntNo().equals(getVehicleMasterParkCodeplateInfoRequestEntity.getMchntNo())) {
                logger.info(MessageConst.RETURN_MSG_1000000023);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_1000000023);
                return;
            }

            // 请求报文非空字段校验
            if (!getVehicleMasterParkCodeplateInfoRequestEntity.checkIsEmpty()) {
                logger.info(getVehicleMasterParkCodeplateInfoRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000006, getVehicleMasterParkCodeplateInfoResponseEntity.getGetVehicleMasterParkCodeplateInfoResponseEntityMap());
                return;
            }

            // 摘要
            if (!getVehicleMasterParkCodeplateInfoRequestEntity.checkDigest()) {
                logger.info(MessageConst.RETURN_MSG_0000000008);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000008, getVehicleMasterParkCodeplateInfoResponseEntity.getGetVehicleMasterParkCodeplateInfoResponseEntityMap());
                return;
            }

            // 规定最大长度的字段
            if (!getVehicleMasterParkCodeplateInfoRequestEntity.checkOverBit()) {
                logger.info(getVehicleMasterParkCodeplateInfoRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000009, getVehicleMasterParkCodeplateInfoResponseEntity.getGetVehicleMasterParkCodeplateInfoResponseEntityMap());
                return;
            }

            getVehicleMasterParkCodeplateInfoResponseEntity.setGetVehicleMasterParkCodeplateInfoResponseEntityBodyMap(
            		mshopDbaMobileParkCodeplateSelectInterface.getVehicleMasterParkCodeplateInfo(
            				getVehicleMasterParkCodeplateInfoRequestEntity.getGetVehicleMasterParkCodeplateInfoRequestEntityBodyMap()));

            // 随机字符串
            getVehicleMasterParkCodeplateInfoResponseEntity.setNonceStr(getVehicleMasterParkCodeplateInfoRequestEntity.getNonceStr());
            logger.info(getVehicleMasterParkCodeplateInfoResponseEntity.getErrorMsg());
            super.responseCommitSuccess(resp, request, getVehicleMasterParkCodeplateInfoResponseEntity.getGetVehicleMasterParkCodeplateInfoResponseEntityMap());
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000001);
        }
    }

}
