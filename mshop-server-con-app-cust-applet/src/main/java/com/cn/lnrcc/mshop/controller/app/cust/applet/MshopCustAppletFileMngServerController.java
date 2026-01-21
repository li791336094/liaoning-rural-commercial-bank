package com.cn.lnrcc.mshop.controller.app.cust.applet;

import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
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
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.multipart.MultipartHttpServletRequest;

import com.cn.lnrcc.framework.controller.BaseMshopController;
import com.cn.lnrcc.mshop.bean.mobile.TblWechatAppletUser;
import com.cn.lnrcc.mshop.bean.mobile.TblWechatAppletUserKey;
import com.cn.lnrcc.mshop.common.MessageConst;
import com.cn.lnrcc.mshop.config.AppCustAppletConfig;
import com.cn.lnrcc.mshop.dba.mobile.MshopDbaMobileCustMngTransInterface;
import com.cn.lnrcc.mshop.plug.redis.CacheInterface;
import com.cn.lnrcc.utils.base.Base64Util;
import com.cn.lnrcc.utils.file.FileUtil;
import com.cn.lnrcc.mshop.entity.app.cust.applet.FileFlowUploadRequestEntity;
import com.cn.lnrcc.mshop.entity.app.cust.applet.FileFlowUploadResponseEntity;

/**
 * @金信微金融客户小程序文件管理服务类
 * @author 包洪利
 */
@RestController
@RequestMapping(value = "/app/cust/applet/file/mng")
public class MshopCustAppletFileMngServerController extends BaseMshopController {

	private final static Logger logger = LoggerFactory.getLogger(MshopCustAppletFileMngServerController.class);

	/** 金信微金融对接客户小程序模块参数配置类 */
	@Autowired
	private AppCustAppletConfig appCustAppletConfig;

	/** Redis缓存操作类 */
	@Reference(timeout = 120000)
	private CacheInterface cacheInterface;

    /** 金信微金融数据层手机端客户管理事务接口 */
    @Reference(timeout = 120000)
    private MshopDbaMobileCustMngTransInterface mshopDbaMobileCustMngTransInterface;

    /**
     * @文件流上传
     * @param request
     * @param resp
     */
    @RequestMapping(value = "/fileFlowUpload/", method = RequestMethod.POST)
    public void fileFlowUpload(HttpServletRequest request, HttpServletResponse resp) {

        try {
            // 解析请求参数
            Map<String, Object> reqMap0 = new HashMap<String, Object>();
            Map<String, Object> reqMap = new HashMap<String, Object>();
//            Map<String, Object> reqMap = super.requestToMapHeader(request);
            // 随机字符串
            reqMap.put("nonceStr", request.getParameter("nonceStr"));
            // 商户号
            reqMap.put("mchntNo", request.getParameter("mchntNo"));
            // 客户唯一标识
            reqMap.put("custTokenId", request.getParameter("custTokenId"));
            // 文件格式
            reqMap.put("fileFormat", request.getParameter("fileFormat"));
            // 客户昵称
            reqMap.put("custNicknm", request.getParameter("custNicknm"));
            reqMap0.put("body", reqMap);
            logger.info(reqMap0.toString());

//            // 校验请求是否为空
//            if (super.isEmpty(reqMap)) {
//                logger.info(MessageConst.RETURN_MSG_0000000002);
//                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000002);
//                return;
//            }

            // 请求报文
            FileFlowUploadRequestEntity fileFlowUploadRequestEntity = FileFlowUploadRequestEntity.getFileFlowUploadRequestEntity(appCustAppletConfig.getAppKey(), reqMap0);

            // 应答报文
            FileFlowUploadResponseEntity fileFlowUploadResponseEntity = new FileFlowUploadResponseEntity();

            // 校验请求重复
            if (cacheInterface.checkToken(fileFlowUploadRequestEntity.getNonceStr())) {
                logger.info(MessageConst.RETURN_MSG_0000000003);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000003);
                return;
            }

            // 请求报文是否合法校验
            if (!appCustAppletConfig.getMchntNo().equals(fileFlowUploadRequestEntity.getMchntNo())) {
                logger.info(MessageConst.RETURN_MSG_1000000023);
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_1000000023);
                return;
            }

            // 请求报文非空字段校验
            if (!fileFlowUploadRequestEntity.checkIsEmpty()) {
                logger.info(fileFlowUploadRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000006, fileFlowUploadResponseEntity.getFileFlowUploadResponseEntityMap());
                return;
            }

//            // 摘要
//            if (!fileFlowUploadRequestEntity.checkDigest()) {
//                logger.info(MessageConst.RETURN_MSG_0000000008);
//                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000008, fileFlowUploadResponseEntity.getFileFlowUploadResponseEntityMap());
//                return;
//            }
//
            // 规定最大长度的字段
            if (!fileFlowUploadRequestEntity.checkOverBit()) {
                logger.info(fileFlowUploadRequestEntity.getMessage());
                super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000009, fileFlowUploadResponseEntity.getFileFlowUploadResponseEntityMap());
                return;
            }
            
            MultipartFile multipartFile = ((MultipartHttpServletRequest) request).getFile("fileName");
            if (multipartFile == null || multipartFile.isEmpty()) {
				logger.info(MessageConst.RETURN_MSG_2000120003);
				super.responseCommitError(resp, request, MessageConst.RETURN_MSG_2000120003);
				return;
            }
            
            String part1 = fileFlowUploadRequestEntity.getCustTokenId().substring(0, 2);
            String part2 = fileFlowUploadRequestEntity.getCustTokenId().substring(0, 4);
            String path = appCustAppletConfig.getHeadscpStorePath() + appCustAppletConfig.getAppId() + File.separator + part1 + File.separator + part2 + File.separator;
            String fileName = appCustAppletConfig.getHeadscpFileHead() + fileFlowUploadRequestEntity.getCustTokenId() + "." + fileFlowUploadRequestEntity.getFileFormat();
            logger.info(path + fileName);
            byte[] headImg = multipartFile.getBytes();
            FileUtil.fileOut(path + fileName, headImg);
            
            if (super.isNotEmpty(fileFlowUploadRequestEntity.getCustNicknm())) {
                TblWechatAppletUser tblWechatAppletUser = new TblWechatAppletUser();
                // 微信APPID
                tblWechatAppletUser.setWechatAppId(appCustAppletConfig.getAppId());
                // 微信OPENID
                tblWechatAppletUser.setWechatOpenId(fileFlowUploadRequestEntity.getCustTokenId());
                // 客户昵称
                tblWechatAppletUser.setReserve1(fileFlowUploadRequestEntity.getCustNicknm());
                // 客户头像
                tblWechatAppletUser.setReserve2(fileFlowUploadRequestEntity.getFileFormat());
                // 更新时间
                tblWechatAppletUser.setUpdateTime(super.getDatetime());
                mshopDbaMobileCustMngTransInterface.updateByPrimaryKeySelectiveTblWechatAppletUserMapper(tblWechatAppletUser);
            }

            fileFlowUploadResponseEntity.setHeadscpImg(Base64Util.encode(headImg));

            fileFlowUploadResponseEntity.setErrorCode(MessageConst.RETURN_CODE_0);
            fileFlowUploadResponseEntity.setErrorMsg(MessageConst.RETURN_MSG_2000000004);
            // 随机字符串
            fileFlowUploadResponseEntity.setNonceStr(fileFlowUploadRequestEntity.getNonceStr());
            logger.info(fileFlowUploadResponseEntity.getErrorMsg());
            super.responseCommitSuccess(resp, request, fileFlowUploadResponseEntity.getFileFlowUploadResponseEntityMap(), super.CONTENT_TYPE_JSON);
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            super.responseCommitError(resp, request, MessageConst.RETURN_MSG_0000000001);
        }
    }

}
