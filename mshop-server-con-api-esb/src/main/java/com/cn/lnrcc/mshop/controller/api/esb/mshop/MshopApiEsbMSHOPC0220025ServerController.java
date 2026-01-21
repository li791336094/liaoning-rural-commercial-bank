package com.cn.lnrcc.mshop.controller.api.esb.mshop;

import java.net.URLEncoder;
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
import com.cn.lnrcc.mshop.dba.mobile.MshopDbaMobileOrgMngSelectInterface;
import com.cn.lnrcc.mshop.plug.redis.CacheInterface;
import com.cn.lnrcc.utils.base.Base64Util;
import com.cn.lnrcc.utils.file.FileUtil;
import com.cn.lnrcc.utils.image.qrcode.QRCodeUtils;
import com.cn.lnrcc.utils.json.JsonUtil;
import com.cn.lnrcc.mshop.entity.api.esb.mshop.MshopApiEsbMSHOPC022002502ReqEntity;
import com.cn.lnrcc.mshop.entity.api.esb.mshop.MshopApiEsbMSHOPC022002502RespEntity;

/**
 * @金信微金融--API接口层--ESB代理--金融微店--网点服务--服务类
 * @author 包洪利
 */
@RestController
public class MshopApiEsbMSHOPC0220025ServerController extends BaseEsbController {

    private final static Logger logger = LoggerFactory.getLogger(MshopApiEsbMSHOPC0220025ServerController.class);

    /** API接口层--金信微金融API接口层ESB代理服务群配置 */
    @Autowired
    private ApiEsbConfig apiEsbConfig;

    /** Redis缓存服务 */
    @Reference(timeout = 120000)
    private CacheInterface cacheInterface;

    /** 金信微金融数据层手机端机构管理接口 */
    @Reference(timeout = 120000)
    private MshopDbaMobileOrgMngSelectInterface mshopDbaMobileOrgMngSelectInterface;

    /**
     * @调用获取实时取号二维码信息
     */
    @RequestMapping(value = "/api/esb/mshop/liveup/getRtimeTakenmQRCodeInfo/", method = RequestMethod.POST)
    public void call02ToLiveup0002(HttpServletRequest request, HttpServletResponse resp) {

        try {
            // 解析请求参数
            Map<String, Object> reqMap = super.requestToMap(request);

            // 校验请求是否为空
            if (super.isEmpty(reqMap)) {
                logger.info(MessageConst.RETURN_MSG_0000000002);
                super.responseCommitError(apiEsbConfig.getSysName(), resp, request, MessageConst.RETURN_MSG_0000000002);
                return;
            }

            // 金信微金融--API接口层--ESB代理--金融微店--网点服务--获取实时取号二维码信息--应答--实体
            MshopApiEsbMSHOPC022002502ReqEntity mshopApiEsbMSHOPC022002502ReqEntity = new MshopApiEsbMSHOPC022002502ReqEntity(reqMap, apiEsbConfig.getRespCode(), apiEsbConfig.getRespMsg());

            // 金信微金融--API接口层--ESB代理--金融微店--网点服务--获取实时取号二维码信息--应答--实体
            MshopApiEsbMSHOPC022002502RespEntity mshopApiEsbMSHOPC022002502RespEntity = new MshopApiEsbMSHOPC022002502RespEntity(reqMap, apiEsbConfig.getRespCode(), apiEsbConfig.getRespMsg());

            // 校验请求IP白名单
            String requestIp = super.getIpAddress(request);
            if (!apiEsbConfig.getMpRequestIp().containsKey(requestIp)) {
                logger.info(MessageConst.RETURN_MSG_0000000010 + "--requestIp:" + requestIp);
                super.responseCommitError(apiEsbConfig.getSysName(), resp, request, MessageConst.RETURN_MSG_0000000010, mshopApiEsbMSHOPC022002502RespEntity.getMshopApiEsbMSHOPC022002502RespEntityMap());
                return;
            }

            // 校验请求重复
            if (cacheInterface.checkToken(mshopApiEsbMSHOPC022002502ReqEntity.getNonceStr())) {
                logger.info(MessageConst.RETURN_MSG_0000000003);
                super.responseCommitError(apiEsbConfig.getSysName(), resp, request, MessageConst.RETURN_MSG_0000000003, mshopApiEsbMSHOPC022002502RespEntity.getMshopApiEsbMSHOPC022002502RespEntityMap());
                return;
            }

            // 请求报文非空字段校验
            if (!mshopApiEsbMSHOPC022002502ReqEntity.checkIsEmpty()) {
                logger.info(mshopApiEsbMSHOPC022002502ReqEntity.getMessage());
                super.responseCommitError(apiEsbConfig.getSysName(), resp, request, MessageConst.RETURN_MSG_0000000006, mshopApiEsbMSHOPC022002502RespEntity.getMshopApiEsbMSHOPC022002502RespEntityMap());
                return;
            }

            // 规定最大长度的字段
            if (!mshopApiEsbMSHOPC022002502ReqEntity.checkOverBit()) {
                logger.info(mshopApiEsbMSHOPC022002502ReqEntity.getMessage());
                super.responseCommitError(apiEsbConfig.getSysName(), resp, request, MessageConst.RETURN_MSG_0000000009, mshopApiEsbMSHOPC022002502RespEntity.getMshopApiEsbMSHOPC022002502RespEntityMap());
                return;
            }
            
            Map<String, Object> mpRespOrgInfo = mshopDbaMobileOrgMngSelectInterface.getOrgInfoByOrgNo(mshopApiEsbMSHOPC022002502ReqEntity.getOrgNo());
            if (MessageConst.RETURN_CODE_0.equals(mpRespOrgInfo.get("errorCode"))) {
            	String artifOrgNo = (String) mpRespOrgInfo.get("artifOrgNo");
            	String orgCnName = (String) mpRespOrgInfo.get("orgCnName");
            	String path = super.appendPath(apiEsbConfig.getqRCodePath(), apiEsbConfig.getRtimeTakenm(), artifOrgNo);
            	String fileName = artifOrgNo + "-" + mshopApiEsbMSHOPC022002502ReqEntity.getOrgNo() + "." + apiEsbConfig.getRtimeTakenmFormat();
            	boolean bl = true;
            	if ("0".equals(mshopApiEsbMSHOPC022002502ReqEntity.getForceGetIdent())) {
            	} else {
                	String fileName0 = artifOrgNo + "-" + mshopApiEsbMSHOPC022002502ReqEntity.getOrgNo() + "." + apiEsbConfig.getRtimeTakenmIdent();
                	if (FileUtil.fileExists(path + fileName0)) {
                        logger.info(path + fileName0);
                		FileUtil.fileDelete(path + fileName0);
                	} else {
                		bl = false;
                	}
             	}
            	if (bl) {
                	if (!FileUtil.fileExists(path + fileName)) {
                		FileUtil.fileMkDirsFile(path + fileName);
                        logger.info(MessageConst.RETURN_MSG_2000110007 + path + fileName + "--服务端自动新建叫号二维码");
						Map<String, Object> mpData = new HashMap<String, Object>();
						mpData.put("branchId", mshopApiEsbMSHOPC022002502ReqEntity.getOrgNo());
						String qrCodeInfo0 = apiEsbConfig.getRtGeneralQRCodeAddr() + URLEncoder.encode(JsonUtil.mapToJson(mpData));
				        QRCodeUtils.makeQrImage(path + fileName, apiEsbConfig.getRtCodeWidth(), 
				        		apiEsbConfig.getRtCodeHeight(), qrCodeInfo0);
                	}
                	if (FileUtil.fileExists(path + fileName)) {
                    	mshopApiEsbMSHOPC022002502RespEntity.setImgName(fileName);
                    	mshopApiEsbMSHOPC022002502RespEntity.setImgFormat(apiEsbConfig.getRtimeTakenmFormat());
                    	mshopApiEsbMSHOPC022002502RespEntity.setImgData(Base64Util.encode(FileUtil.fileReadByte(path + fileName)));
                    	mshopApiEsbMSHOPC022002502RespEntity.setImgInfo(orgCnName);
                        mshopApiEsbMSHOPC022002502RespEntity.setRspCd(MessageConst.RETURN_CODE_0);
                        mshopApiEsbMSHOPC022002502RespEntity.setRspMsg(MessageConst.RETURN_MSG_2000000001);
                	} else {
                        logger.info(MessageConst.RETURN_MSG_2000110007 + path + fileName);
                        mshopApiEsbMSHOPC022002502RespEntity.setRspCd(MessageConst.RETURN_CODE_2);
                        mshopApiEsbMSHOPC022002502RespEntity.setRspMsg(MessageConst.RETURN_MSG_2000110007);
                	}
            	} else {
                    logger.info(MessageConst.RETURN_MSG_2000110008 + path + fileName);
                    mshopApiEsbMSHOPC022002502RespEntity.setRspCd(MessageConst.RETURN_CODE_2000210008);
                    mshopApiEsbMSHOPC022002502RespEntity.setRspMsg(MessageConst.RETURN_MSG_2000110008);
            	}
            } else {
            	mshopApiEsbMSHOPC022002502RespEntity.setMshopApiEsbMSHOPC022002502RespEntityMapBody(mpRespOrgInfo);
            }

            logger.info(mshopApiEsbMSHOPC022002502RespEntity.getRspMsg());
            super.responseCommitSuccess(apiEsbConfig.getSysName(), resp, request, mshopApiEsbMSHOPC022002502RespEntity.getMshopApiEsbMSHOPC022002502RespEntityMap());
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            super.responseCommitError(apiEsbConfig.getSysName(), resp, request, MessageConst.RETURN_MSG_0000000001);
        }
    }

}
