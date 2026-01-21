package com.cn.lnrcc.mshop.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

/**
 * @数据层--金信微金融数据层手机端服务群模块配置
 * @author 包洪利
 */
@Configuration
public class DbaMobileConfig {

    private final static Logger logger = LoggerFactory.getLogger(DbaMobileConfig.class);

//    /** 数据层--金信微金融数据层手机端服务群模块配置 */
//    @Autowired
//    private DbaMobileConfig dbaMobileConfig;

    /** 数据层--金信微金融数据层手机端服务群--参数--样例 */
    @Value("${dba.mobile.param.sample}")
    private String sample;

    /** 数据层--金信微金融数据层手机端服务群--客户经理--最近经度 */
    @Value("${dba.mobile.custmng.longitude}")
    private String longitude;
    /** 数据层--金信微金融数据层手机端服务群--客户经理--最近纬度 */
    @Value("${dba.mobile.custmng.latitude}")
    private String latitude;
    /** 数据层--金信微金融数据层手机端服务群--数据备份--根目录 */
    @Value("${dba.mobile.databackup.filePath}")
    private String databackupFilePath;
    
    /** 数据层--金信微金融数据层手机端服务群--数据统计--应用ID */
    @Value("${dba.mobile.datastatistics.appid}")
    private String appid;
    /** 数据层--金信微金融数据层手机端服务群--数据统计--访问服务--类型区分 */
    @Value("${dba.mobile.datastatistics.visitTypeDiff}")
    private String visitTypeDiff;
    /** 数据层--金信微金融数据层手机端服务群--数据统计--营销微信推送--类型区分 */
    @Value("${dba.mobile.datastatistics.pushTypeDiff}")
    private String pushTypeDiff;
    /** 数据层--金信微金融数据层手机端服务群--数据统计--业务--类型区分 */
    @Value("${dba.mobile.datastatistics.serviceTypeDiff}")
    private String serviceTypeDiff;
    /** 数据层--金信微金融数据层手机端服务群--数据统计--凭证种类--类型区分 */
    @Value("${dba.mobile.datastatistics.voucherTypeTypeDiff}")
    private String voucherTypeTypeDiff;
    /** 数据层--金信微金融数据层手机端服务群--数据统计--时效--类型区分 */
    @Value("${dba.mobile.datastatistics.peroftmTypeDiff}")
    private String peroftmTypeDiff;
    /** 数据层--金信微金融数据层手机端服务群--数据统计--分享--类型区分 */
    @Value("${dba.mobile.datastatistics.shareTypeDiff}")
    private String shareTypeDiff;
    /** 数据层--金信微金融数据层手机端服务群--数据统计--产品超市--类型区分 */
    @Value("${dba.mobile.datastatistics.shareTypeDiff}")
    private String serviceIdent;
    
    /** 数据层--金信微金融数据层手机端服务群--数仓数据备份--表column顺序配置文件 */
    @Value("${dba.mobile.datastorage.storageConfigPath}")
    private String storageConfigPath;
    /** 数据层--金信微金融数据层手机端服务群--数仓数据备份--实时取号表--配置文件名称 */
    @Value("${dba.mobile.datastorage.rtimeConfigName}")
    private String rtimeConfigName;
    /** 数据层--金信微金融数据层手机端服务群--数仓数据备份--微信小程序用户表--配置文件名称 */
    @Value("${dba.mobile.datastorage.appletuserConfigName}")
    private String appletuserConfigName;

    /** 数据层--金信微金融数据层手机端服务群--线索规则默认值--统计时间长度 单位：分钟 */
    @Value("${dba.mobile.clueRuleDefault.totalTimeLength}")
    private int totalTimeLength;
    /** 数据层--金信微金融数据层手机端服务群--线索规则默认值--业务场景量 */
    @Value("${dba.mobile.clueRuleDefault.serviceSceneAmount}")
    private int serviceSceneAmount;
    /** 数据层--金信微金融数据层手机端服务群--线索规则默认值--业务量 */
    @Value("${dba.mobile.clueRuleDefault.serviceAmount}")
    private int serviceAmount;
    /** 数据层--金信微金融数据层手机端服务群--线索规则默认值--浏览时长 单位：秒 */
    @Value("${dba.mobile.clueRuleDefault.browseTimeLen}")
    private int browseTimeLen;
    /** 数据层--金信微金融数据层手机端服务群--线索规则默认值--营销线索处理时效 单位：天 */
    @Value("${dba.mobile.clueRuleDefault.clueHandlePeroftm}")
    private int clueHandlePeroftm;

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

	public String getLongitude() {
		return longitude;
	}

	public void setLongitude(String longitude) {
		this.longitude = longitude;
	}

	public String getLatitude() {
		return latitude;
	}

	public void setLatitude(String latitude) {
		this.latitude = latitude;
	}
	
	/**
	 * 数据备份--根目录
	 * @return
	 */
	public String getDatabackupFilePath() {
		return databackupFilePath;
	}

	/**
	 * 数据备份--根目录
	 * @param databackupFilePath
	 */
	public void setDatabackupFilePath(String databackupFilePath) {
		this.databackupFilePath = databackupFilePath;
	}
	
	/**
	 * 数据统计--应用ID
	 * @return
	 */
	public String getAppid() {
		return appid;
	}

	/**
	 * 数据统计--应用ID
	 * @param appid
	 */
	public void setAppid(String appid) {
		this.appid = appid;
	}
	
	/**
	 * 数据统计--访问服务--类型区分
	 * @return
	 */
	public String getVisitTypeDiff() {
		return visitTypeDiff;
	}

	/**
	 * 数据统计--访问服务--类型区分
	 * @param databackupFilePath
	 */
	public void setVisitTypeDiff(String visitTypeDiff) {
		this.visitTypeDiff = visitTypeDiff;
	}

	/**
	 * 数据统计--营销微信推送--类型区分
	 * @return
	 */
	public String getPushTypeDiff() {
		return pushTypeDiff;
	}

	/**
	 * 数据统计--营销微信推送--类型区分
	 * @param databackupFilePath
	 */
	public void setPushTypeDiff(String pushTypeDiff) {
		this.pushTypeDiff = pushTypeDiff;
	}
////////////////////////
	/**
	* 数据统计--业务--类型区分
	* @return
	*/
	public String getServiceTypeDiff() {
	return serviceTypeDiff;
	}
	
	/**
	* 数据统计--业务--类型区分
	* @param databackupFilePath
	*/
	public void setServiceTypeDiff(String serviceTypeDiff) {
	this.serviceTypeDiff = serviceTypeDiff;
	}

	/**
	* 数据统计--凭证种类--类型区分
	* @return
	*/
	public String getVoucherTypeTypeDiff() {
	return voucherTypeTypeDiff;
	}
	
	/**
	* 数据统计--凭证种类--类型区分
	* @param databackupFilePath
	*/
	public void setVoucherTypeTypeDiff(String voucherTypeTypeDiff) {
	this.voucherTypeTypeDiff = voucherTypeTypeDiff;
	}

	/**
	* 数据统计--时效--类型区分
	* @return
	*/
	public String getPeroftmTypeDiff() {
	return peroftmTypeDiff;
	}
	
	/**
	* 数据统计--时效--类型区分
	* @param databackupFilePath
	*/
	public void setPeroftmTypeDiff(String peroftmTypeDiff) {
	this.peroftmTypeDiff = peroftmTypeDiff;
	}
	
	/**
	* 数据统计--时效--类型区分
	* @return
	*/
	public String getShareTypeDiff() {
	return shareTypeDiff;
	}
	
	/**
	* 数据统计--时效--类型区分
	* @param databackupFilePath
	*/
	public void setShareTypeDiff(String shareTypeDiff) {
	this.shareTypeDiff = shareTypeDiff;
	}
	
	/**
	* 数据统计--产品超市--类型区分
	* @return
	*/
	public String getServiceIdent() {
	return serviceIdent;
	}
	
	/**
	* 数据统计--产品超市--类型区分
	* @param databackupFilePath
	*/
	public void setServiceIdent(String serviceIdent) {
	this.serviceIdent = serviceIdent;
	}
//////////////////////////
	/**
	 * 数据备份--数仓数据备份--表column顺序配置文件
	 * @return
	 */
	public String getStorageConfigPath() {
		return storageConfigPath;
	}

	/**
	 * 数据备份--数仓数据备份--表column顺序配置文件
	 * @param storageConfigPath
	 */
	public void setStorageConfigPath(String storageConfigPath) {
		this.storageConfigPath = storageConfigPath;
	}
	
	/**
	 * 数仓数据备份--实时取号表--配置文件名称
	 * @return
	 */
	public String getRtimeConfigName() {
		return rtimeConfigName;
	}

	/**
	 * 数仓数据备份--实时取号表--配置文件名称
	 * @param rtimeConfigName
	 */
	public void setRtimeConfigName(String rtimeConfigName) {
		this.rtimeConfigName = rtimeConfigName;
	}
	
	/**
	 * 数仓数据备份--微信小程序用户表--配置文件名称
	 * @return
	 */
	public String getAppletuserConfigName() {
		return appletuserConfigName;
	}

	/**
	 * 数仓数据备份--微信小程序用户表--配置文件名称
	 * @param appletuserConfigName
	 */
	public void setAppletuserConfigName(String appletuserConfigName) {
		this.appletuserConfigName = appletuserConfigName;
	}

	public int getTotalTimeLength() {
		return totalTimeLength;
	}

	public void setTotalTimeLength(int totalTimeLength) {
		this.totalTimeLength = totalTimeLength;
	}

	public int getServiceSceneAmount() {
		return serviceSceneAmount;
	}

	public void setServiceSceneAmount(int serviceSceneAmount) {
		this.serviceSceneAmount = serviceSceneAmount;
	}

	public int getServiceAmount() {
		return serviceAmount;
	}

	public void setServiceAmount(int serviceAmount) {
		this.serviceAmount = serviceAmount;
	}

	public int getClueHandlePeroftm() {
		return clueHandlePeroftm;
	}

	public void setClueHandlePeroftm(int clueHandlePeroftm) {
		this.clueHandlePeroftm = clueHandlePeroftm;
	}

	public int getBrowseTimeLen() {
		return browseTimeLen;
	}

	public void setBrowseTimeLen(int browseTimeLen) {
		this.browseTimeLen = browseTimeLen;
	}
	
}
