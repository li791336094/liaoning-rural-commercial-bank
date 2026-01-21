package com.cn.lnrcc.mshop.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

/**
 * @应用接口层--金信微金融应用接口层客户-小程序服务群模块配置
 * @author 包洪利
 */
@Configuration
public class AppCustAppletConfig {

    private final static Logger logger = LoggerFactory.getLogger(AppCustAppletConfig.class);

//    /** 应用接口层--金信微金融应用接口层客户-小程序服务群模块配置 */
//    @Autowired
//    private AppCustAppletConfig appCustAppletConfig;

    /** 应用接口层--金信微金融应用接口层客户-小程序服务群--参数--样例 */
    @Value("${app.cust.applet.param.sample}")
    private String sample;
    /** 应用接口层--金信微金融应用接口层客户-小程序服务群--参数--MD5密钥 */
    @Value("${app.cust.applet.param.appKey}")
    private String appKey;
    /** 应用接口层--金信微金融应用接口层客户-小程序服务群--参数--金信微金融小程序商户号 */
    @Value("${app.cust.applet.param.mchntNo}")
    private String mchntNo;
    /** 应用接口层--金信微金融应用接口层客户-小程序服务群--参数--企业微信商户ID */
    @Value("${app.cust.applet.param.merchantId}")
    private int merchantId;
    /** 应用接口层--金信微金融应用接口层客户-小程序服务群--参数--金信微金融小程序微信APPID */
    @Value("${app.cust.applet.param.appId}")
    private String appId;
    /** 应用接口层--金信微金融应用接口层客户-小程序服务群--参数--金信微金融小程序微信APPID */
    @Value("${app.cust.applet.param.appSecret}")
    private String appSecret;
    /** 应用接口层--金信微金融应用接口层客户-小程序服务群--参数--微信绑卡私钥 */
    @Value("${app.cust.applet.param.wechatBindCardPrivatekeyName}")
    private String wechatBindCardPrivatekeyName;
    /** 应用接口层--金信微金融应用接口层客户-小程序服务群--参数--头像存储路径 */
    @Value("${app.cust.applet.param.headscpStorePath}")
    private String headscpStorePath;
    /** 应用接口层--金信微金融应用接口层客户-小程序服务群--参数--头像文件头 */
    @Value("${app.cust.applet.param.headscpFileHead}")
    private String headscpFileHead;
    /** 应用接口层--金信微金融应用接口层客户-小程序服务群--参数--头像默认图标 */
    @Value("${app.cust.applet.param.headscpDefaultIcon}")
    private String headscpDefaultIcon;
    /** 应用接口层--金信微金融应用接口层客户-小程序服务群--参数--微信公众号二维码 */
    @Value("${app.cust.applet.param.wechatOfficlNoQRCode}")
    private String wechatOfficlNoQRCode;

    //create by 牟林
    /** 应用接口层--金信微金融应用接口层客户-小程序服务群--营销二维码信息--二维码宽度 */
    @Value("${app.cust.applet.marketQRCodeInfo.codeWidth}")
    private int codeWidth;
    /** 应用接口层--金信微金融应用接口层客户-小程序服务群--营销二维码信息--二维码高度 */
    @Value("${app.cust.applet.marketQRCodeInfo.codeHeight}")
    private int codeHeight;
    /** 应用接口层--金信微金融应用接口层客户-小程序服务群--营销二维码信息--临时路径 */
    @Value("${app.cust.applet.marketQRCodeInfo.tempPath}")
    private String tempPath;
    /** 应用接口层--金信微金融应用接口层客户-小程序服务群--营销二维码信息--普通二维码地址 */
    @Value("${app.cust.applet.marketQRCodeInfo.generalQRCodeAddr}")
    private String generalQRCodeAddr;
    /** 应用接口层--金信微金融应用接口层客户-小程序服务群--营销二维码信息--小程序地址 */
    @Value("${app.cust.applet.marketQRCodeInfo.appletAddr}")
    private String appletAddr;
    /** 应用接口层--金信微金融应用接口层客户-小程序服务群--营销二维码信息--普通二维码格式 */
    @Value("${app.cust.applet.marketQRCodeInfo.generalQRCodeFormat}")
    private String generalQRCodeFormat;

    /** 应用接口层--金信微金融应用接口层客户-小程序服务群--远程银行--设备类型 */
    @Value("${app.cust.applet.remoteBank.remoteBankDeviceType}")
    private String remoteBankDeviceType;
    /** 应用接口层--金信微金融应用接口层客户-小程序服务群--远程银行--应用ID */
    @Value("${app.cust.applet.remoteBank.remoteBankAppId}")
    private String remoteBankAppId;
    /** 应用接口层--金信微金融应用接口层客户-小程序服务群--远程银行--应用渠道 */
    @Value("${app.cust.applet.remoteBank.remoteBankAPPLYCHANNELCODE}")
    private String remoteBankAPPLYCHANNELCODE;
    /** 应用接口层--金信微金融应用接口层客户-小程序服务群--远程银行--视频流程标志 */
    @Value("${app.cust.applet.remoteBank.remoteBankJudgeFlag}")
    private String remoteBankJudgeFlag;
	/** 应用接口层--金信微金融应用接口层客户-小程序服务群--参数--腾讯地图SK */
	@Value("${app.cust.applet.param.tencentMapSk}")
	private String tencentMapSk;

	public String getTencentMapSk() {
		return tencentMapSk;
	}

	public void setTencentMapSk(String tencentMapSk) {
		this.tencentMapSk = tencentMapSk;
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

	public String getAppKey() {
		return appKey;
	}

	public void setAppKey(String appKey) {
		this.appKey = appKey;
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

	public String getAppSecret() {
		return appSecret;
	}

	public void setAppSecret(String appSecret) {
		this.appSecret = appSecret;
	}

	public String getWechatBindCardPrivatekeyName() {
		return wechatBindCardPrivatekeyName;
	}

	public void setWechatBindCardPrivatekeyName(String wechatBindCardPrivatekeyName) {
		this.wechatBindCardPrivatekeyName = wechatBindCardPrivatekeyName;
	}

	public String getHeadscpStorePath() {
		return headscpStorePath;
	}

	public void setHeadscpStorePath(String headscpStorePath) {
		this.headscpStorePath = headscpStorePath;
	}

	public String getHeadscpFileHead() {
		return headscpFileHead;
	}

	public void setHeadscpFileHead(String headscpFileHead) {
		this.headscpFileHead = headscpFileHead;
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

	public String getHeadscpDefaultIcon() {
		return headscpDefaultIcon;
	}

	public void setHeadscpDefaultIcon(String headscpDefaultIcon) {
		this.headscpDefaultIcon = headscpDefaultIcon;
	}

	public String getRemoteBankDeviceType() {
		return remoteBankDeviceType;
	}

	public void setRemoteBankDeviceType(String remoteBankDeviceType) {
		this.remoteBankDeviceType = remoteBankDeviceType;
	}

	public String getRemoteBankAppId() {
		return remoteBankAppId;
	}

	public void setRemoteBankAppId(String remoteBankAppId) {
		this.remoteBankAppId = remoteBankAppId;
	}

	public String getRemoteBankAPPLYCHANNELCODE() {
		return remoteBankAPPLYCHANNELCODE;
	}

	public void setRemoteBankAPPLYCHANNELCODE(String remoteBankAPPLYCHANNELCODE) {
		this.remoteBankAPPLYCHANNELCODE = remoteBankAPPLYCHANNELCODE;
	}

	public String getRemoteBankJudgeFlag() {
		return remoteBankJudgeFlag;
	}

	public void setRemoteBankJudgeFlag(String remoteBankJudgeFlag) {
		this.remoteBankJudgeFlag = remoteBankJudgeFlag;
	}

	public String getWechatOfficlNoQRCode() {
		return wechatOfficlNoQRCode;
	}

	public void setWechatOfficlNoQRCode(String wechatOfficlNoQRCode) {
		this.wechatOfficlNoQRCode = wechatOfficlNoQRCode;
	}

	public int getMerchantId() {
		return merchantId;
	}

	public void setMerchantId(int merchantId) {
		this.merchantId = merchantId;
	}

}
