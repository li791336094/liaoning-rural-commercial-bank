package com.cn.lnrcc.mshop.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

/**
 * @业务层--金信微金融业务层综合管理服务群模块配置
 * @author 包洪利
 */
@Configuration
public class ServiceComprsMngConfig {

    private final static Logger logger = LoggerFactory.getLogger(ServiceComprsMngConfig.class);

//    /** 业务层--金信微金融业务层综合管理服务群模块配置 */
//    @Autowired
//    private ServiceComprsMngConfig serviceComprsMngConfig;

    /** 业务层--金信微金融业务层综合管理服务群--参数--样例 */
    @Value("${service.comprs.mng.param.sample}")
    private String sample;

    /** 业务层--金信微金融业务层综合管理服务群--实时取号--是否开启机构签到校验 0-开启 1-不开启 */
    @Value("${service.comprs.mng.liveup.coreOrgCheck}")
    private String coreOrgCheck;
    /** 业务层--金信微金融业务层综合管理服务群--实时取号--网点营业开始时间 */
    @Value("${service.comprs.mng.liveup.outletsDobusiStartTime}")
    private String outletsDobusiStartTime;
    /** 业务层--金信微金融业务层综合管理服务群--实时取号--网点营业结束时间 */
    @Value("${service.comprs.mng.liveup.outletsDobusiEndTime}")
    private String outletsDobusiEndTime;
    /** 业务层--金信微金融业务层综合管理服务群--实时取号--客户设备ID */
    @Value("${service.comprs.mng.liveup.custDeviceId}")
    private String custDeviceId;
    /** 业务层--金信微金融业务层综合管理服务群--实时取号--客户经理设备ID */
    @Value("${service.comprs.mng.liveup.custMngDeviceId}")
    private String custMngDeviceId;
    /** 业务层--金信微金融业务层综合管理服务群--实时取号--客户预约激活设备ID */
    @Value("${service.comprs.mng.liveup.custSubsActivateDeviceId}")
    private String custSubsActivateDeviceId;

    /** 业务层--金信微金融业务层综合管理服务群--个人财富系统--贵金属图片地址 */
    @Value("${service.comprs.mng.wmp.nmetalImgAddr}")
    private String nmetalImgAddr;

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

	public String getCoreOrgCheck() {
		return coreOrgCheck;
	}

	public void setCoreOrgCheck(String coreOrgCheck) {
		this.coreOrgCheck = coreOrgCheck;
	}

	public String getOutletsDobusiStartTime() {
		return outletsDobusiStartTime;
	}

	public void setOutletsDobusiStartTime(String outletsDobusiStartTime) {
		this.outletsDobusiStartTime = outletsDobusiStartTime;
	}

	public String getOutletsDobusiEndTime() {
		return outletsDobusiEndTime;
	}

	public void setOutletsDobusiEndTime(String outletsDobusiEndTime) {
		this.outletsDobusiEndTime = outletsDobusiEndTime;
	}

	public String getCustDeviceId() {
		return custDeviceId;
	}

	public void setCustDeviceId(String custDeviceId) {
		this.custDeviceId = custDeviceId;
	}

	public String getCustMngDeviceId() {
		return custMngDeviceId;
	}

	public void setCustMngDeviceId(String custMngDeviceId) {
		this.custMngDeviceId = custMngDeviceId;
	}

	public String getCustSubsActivateDeviceId() {
		return custSubsActivateDeviceId;
	}

	public void setCustSubsActivateDeviceId(String custSubsActivateDeviceId) {
		this.custSubsActivateDeviceId = custSubsActivateDeviceId;
	}

	public String getNmetalImgAddr() {
		return nmetalImgAddr;
	}

	public void setNmetalImgAddr(String nmetalImgAddr) {
		this.nmetalImgAddr = nmetalImgAddr;
	}

}
