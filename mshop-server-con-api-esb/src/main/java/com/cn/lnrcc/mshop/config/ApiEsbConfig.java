package com.cn.lnrcc.mshop.config;

import java.util.HashMap;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * @API接口层--金信微金融API接口层ESB代理服务群模块配置
 * @author 包洪利
 */
@Configuration
public class ApiEsbConfig {

    private final static Logger logger = LoggerFactory.getLogger(ApiEsbConfig.class);

//    /** API接口层--金信微金融API接口层ESB代理服务群模块配置 */
//    @Autowired
//    private ApiEsbConfig apiEsbConfig;

    /** API接口层--金信微金融API接口层ESB代理服务群--参数--样例 */
    @Value("${api.esb.param.sample}")
    private String sample;
    /** API接口层--金信微金融API接口层ESB代理服务群--参数--系统名称 */
    @Value("${api.esb.param.sysName}")
    private String sysName;
    /** API接口层--金信微金融API接口层ESB代理服务群--参数--请求IP白名单 */
    @Value("${api.esb.param.requestIpN}")
    private String requestIpN;
    /** API接口层--金信微金融API接口层ESB代理服务群--参数--应答码 */
    @Value("${api.esb.param.respCode}")
    private String respCode;
    /** API接口层--金信微金融API接口层ESB代理服务群--参数--应答内容 */
    @Value("${api.esb.param.respMsg}")
    private String respMsg;
    /** API接口层--金信微金融API接口层ESB代理服务群--参数--金信微金融小程序商户号 */
    @Value("${api.esb.param.mchntNo}")
    private String mchntNo;
    /** API接口层--金信微金融API接口层ESB代理服务群--参数--金信微金融小程序微信APPID */
    @Value("${api.esb.param.appId}")
    private String appId;

    /** API接口层--金信微金融API接口层ESB代理服务群--二维码信息--二维码路径 */
    @Value("${api.esb.qRCodeInfo.qRCodePath}")
    private String qRCodePath;
    /** API接口层--金信微金融API接口层ESB代理服务群--二维码信息--实时取号 */
    @Value("${api.esb.qRCodeInfo.rtimeTakenm}")
    private String rtimeTakenm;
    /** API接口层--金信微金融API接口层ESB代理服务群--二维码信息--实时取号格式 */
    @Value("${api.esb.qRCodeInfo.rtimeTakenmFormat}")
    private String rtimeTakenmFormat;
    /** API接口层--金信微金融API接口层ESB代理服务群--二维码信息--实时取号标识 */
    @Value("${api.esb.qRCodeInfo.rtimeTakenmIdent}")
    private String rtimeTakenmIdent;
    /** API接口层--金信微金融API接口层ESB代理服务群--二维码信息--二维码宽度 */
    @Value("${api.esb.qRCodeInfo.rtCodeWidth}")
    private int rtCodeWidth;
    /** API接口层--金信微金融API接口层ESB代理服务群--二维码信息--二维码高度 */
    @Value("${api.esb.qRCodeInfo.rtCodeHeight}")
    private int rtCodeHeight;
    /** API接口层--金信微金融API接口层ESB代理服务群--二维码信息--临时路径 */
    @Value("${api.esb.qRCodeInfo.rtTempPath}")
    private String rtTempPath;
    /** API接口层--金信微金融API接口层ESB代理服务群--二维码信息--logo路径文件名 */
    @Value("${api.esb.qRCodeInfo.rtLogoPathFileName}")
    private String rtLogoPathFileName;
    /** API接口层--金信微金融API接口层ESB代理服务群--二维码信息--总行logo路径文件名 */
    @Value("${api.esb.qRCodeInfo.rtLogoPathFileNameLnrcb}")
    private String rtLogoPathFileNameLnrcb;
    /** API接口层--金信微金融API接口层ESB代理服务群--二维码信息--普通二维码地址 */
    @Value("${api.esb.qRCodeInfo.rtGeneralQRCodeAddr}")
    private String rtGeneralQRCodeAddr;
    
    //create by 牟林
    /** API接口层--金信微金融API接口层ESB代理服务群--营销二维码信息--二维码宽度 */
    @Value("${api.esb.marketQRCodeInfo.codeWidth}")
    private int codeWidth;
    /** API接口层--金信微金融API接口层ESB代理服务群--营销二维码信息--二维码高度 */
    @Value("${api.esb.marketQRCodeInfo.codeHeight}")
    private int codeHeight;
    /** API接口层--金信微金融API接口层ESB代理服务群--营销二维码信息--临时路径 */
    @Value("${api.esb.marketQRCodeInfo.tempPath}")
    private String tempPath;
    /** API接口层--金信微金融API接口层ESB代理服务群--营销二维码信息--logo路径文件名 */
    @Value("${api.esb.marketQRCodeInfo.logoPathFileName}")
    private String logoPathFileName;
    /** API接口层--金信微金融API接口层ESB代理服务群--营销二维码信息--总行logo路径文件名 */
    @Value("${api.esb.marketQRCodeInfo.logoPathFileNameLnrcb}")
    private String logoPathFileNameLnrcb;
    /** API接口层--金信微金融API接口层ESB代理服务群--营销二维码信息--普通二维码地址 */
    @Value("${api.esb.marketQRCodeInfo.generalQRCodeAddr}")
    private String generalQRCodeAddr;
    /** API接口层--金信微金融API接口层ESB代理服务群--营销二维码信息--小程序地址 */
    @Value("${api.esb.marketQRCodeInfo.appletAddr}")
    private String appletAddr;
    /** API接口层--金信微金融API接口层ESB代理服务群--营销二维码信息--普通二维码格式 */
    @Value("${api.esb.marketQRCodeInfo.generalQRCodeFormat}")
    private String generalQRCodeFormat;
	/** API接口层--金信微金融API接口层ESB代理服务群--手机银行--专属客户经理Id */
	@Value("${api.esb.mobileBank.custMngId}")
	private String mobileBankCustMngId;
	/** API接口层--金信微金融API接口层ESB代理服务群--手机银行--渠道限制 */
	@Value("${api.esb.mobileBank.channNo}")
	private String channNo;

	@Value("${api.esb.marketQRCodeInfo.originalId}")
	private String originalId;

	@Value("${api.esb.marketQRCodeInfo.infoUrl}")
	private String infoUrl;

    private Map<String, String> mpRequestIp = new HashMap<String, String>();

    @Bean
    public void getMpRequestIpInstance() {
		logger.info("启动API接口层--金信微金融API接口层ESB代理服务群模块配置--请求方IP白名单初始化-start");
        try {
            // 创建实例之前可能会有一些准备性的耗时工作
            Thread.sleep(300);
            if (requestIpN == null || "".equals(requestIpN)) {
            	return;
            }
            if (mpRequestIp != null) {
        		logger.info("启动API接口层--金信微金融API接口层ESB代理服务群模块配置--请求方IP白名单初始化-requestIpN:" + requestIpN);
            	String requestIpM[] = requestIpN.split("_");
            	for (String requestIp : requestIpM) {
            		if (requestIp != null && !"".equals(requestIp)) {
                		mpRequestIp.put(requestIp, requestIp);
            		}
            	}
            } else {
        		logger.info("启动API接口层--金信微金融API接口层ESB代理服务群模块配置--请求方IP白名单初始化-requestIpN:" + requestIpN);
            	mpRequestIp = new HashMap<String, String>();
            	String requestIpM[] = requestIpN.split("_");
            	for (String requestIp : requestIpM) {
            		if (requestIp != null && !"".equals(requestIp)) {
                		mpRequestIp.put(requestIp, requestIp);
            		}
            	}
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
		logger.info("启动API接口层--金信微金融API接口层ESB代理服务群模块配置--请求方IP白名单初始化-end");
    }

	/**
	 * @return 样例
	 */
	public String getSample() {
		return this.sample;
	}

	/**
	 * @param 样例
	 */
	public void setSample(String sample) {
		this.sample = sample;
	}

	public String getSysName() {
		return sysName;
	}

	public void setSysName(String sysName) {
		this.sysName = sysName;
	}

	public String getRequestIpN() {
		return requestIpN;
	}

	public void setRequestIpN(String requestIpN) {
		this.requestIpN = requestIpN;
	}

	public Map<String, String> getMpRequestIp() {
		return mpRequestIp;
	}

	public void setMpRequestIp(Map<String, String> mpRequestIp) {
		this.mpRequestIp = mpRequestIp;
	}

	public String getRespCode() {
		return respCode;
	}

	public void setRespCode(String respCode) {
		this.respCode = respCode;
	}

	public String getRespMsg() {
		return respMsg;
	}

	public void setRespMsg(String respMsg) {
		this.respMsg = respMsg;
	}

	public String getqRCodePath() {
		return qRCodePath;
	}

	public void setqRCodePath(String qRCodePath) {
		this.qRCodePath = qRCodePath;
	}

	public String getRtimeTakenm() {
		return rtimeTakenm;
	}

	public void setRtimeTakenm(String rtimeTakenm) {
		this.rtimeTakenm = rtimeTakenm;
	}

	public String getRtimeTakenmFormat() {
		return rtimeTakenmFormat;
	}

	public void setRtimeTakenmFormat(String rtimeTakenmFormat) {
		this.rtimeTakenmFormat = rtimeTakenmFormat;
	}

	public String getRtimeTakenmIdent() {
		return rtimeTakenmIdent;
	}

	public void setRtimeTakenmIdent(String rtimeTakenmIdent) {
		this.rtimeTakenmIdent = rtimeTakenmIdent;
	}

	public int getCodeWidth() {
		return codeWidth;
	}

	public void setCodeWidth(int codeWidth) {
		this.codeWidth = codeWidth;
	}

	public int getCodeHeight() {
		return codeHeight;
	}

	public void setCodeHeight(int codeHeight) {
		this.codeHeight = codeHeight;
	}

	public String getTempPath() {
		return tempPath;
	}

	public void setTempPath(String tempPath) {
		this.tempPath = tempPath;
	}

	public String getLogoPathFileName() {
		return logoPathFileName;
	}

	public void setLogoPathFileName(String logoPathFileName) {
		this.logoPathFileName = logoPathFileName;
	}

	public String getGeneralQRCodeAddr() {
		return generalQRCodeAddr;
	}

	public void setGeneralQRCodeAddr(String generalQRCodeAddr) {
		this.generalQRCodeAddr = generalQRCodeAddr;
	}

	public String getAppletAddr() {
		return appletAddr;
	}

	public void setAppletAddr(String appletAddr) {
		this.appletAddr = appletAddr;
	}

	public String getGeneralQRCodeFormat() {
		return generalQRCodeFormat;
	}

	public void setGeneralQRCodeFormat(String generalQRCodeFormat) {
		this.generalQRCodeFormat = generalQRCodeFormat;
	}

	public String getMchntNo() {
		return mchntNo;
	}

	public void setMchntNo(String mchntNo) {
		this.mchntNo = mchntNo;
	}

	public String getAppId() {
		return appId;
	}

	public void setAppId(String appId) {
		this.appId = appId;
	}

	public String getLogoPathFileNameLnrcb() {
		return logoPathFileNameLnrcb;
	}

	public void setLogoPathFileNameLnrcb(String logoPathFileNameLnrcb) {
		this.logoPathFileNameLnrcb = logoPathFileNameLnrcb;
	}

	public int getRtCodeWidth() {
		return rtCodeWidth;
	}

	public void setRtCodeWidth(int rtCodeWidth) {
		this.rtCodeWidth = rtCodeWidth;
	}

	public int getRtCodeHeight() {
		return rtCodeHeight;
	}

	public void setRtCodeHeight(int rtCodeHeight) {
		this.rtCodeHeight = rtCodeHeight;
	}

	public String getRtTempPath() {
		return rtTempPath;
	}

	public void setRtTempPath(String rtTempPath) {
		this.rtTempPath = rtTempPath;
	}

	public String getRtLogoPathFileName() {
		return rtLogoPathFileName;
	}

	public void setRtLogoPathFileName(String rtLogoPathFileName) {
		this.rtLogoPathFileName = rtLogoPathFileName;
	}

	public String getRtLogoPathFileNameLnrcb() {
		return rtLogoPathFileNameLnrcb;
	}

	public void setRtLogoPathFileNameLnrcb(String rtLogoPathFileNameLnrcb) {
		this.rtLogoPathFileNameLnrcb = rtLogoPathFileNameLnrcb;
	}

	public String getRtGeneralQRCodeAddr() {
		return rtGeneralQRCodeAddr;
	}

	public void setRtGeneralQRCodeAddr(String rtGeneralQRCodeAddr) {
		this.rtGeneralQRCodeAddr = rtGeneralQRCodeAddr;
	}

	public String getMobileBankCustMngId() {
		return mobileBankCustMngId;
	}

	public void setMobileBankCustMngId(String mobileBankCustMngId) {
		this.mobileBankCustMngId = mobileBankCustMngId;
	}

	public String getChannNo() {
		return channNo;
	}

	public void setChannNo(String channNo) {
		this.channNo = channNo;
	}

	public String getOriginalId() {
		return originalId;
	}

	public void setOriginalId(String originalId) {
		this.originalId = originalId;
	}

	public String getInfoUrl() {
		return infoUrl;
	}

	public void setInfoUrl(String infoUrl) {
		this.infoUrl = infoUrl;
	}
}
