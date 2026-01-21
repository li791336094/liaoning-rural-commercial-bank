package com.cn.lnrcc.mshop.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

/**
 * @对接服务层--金信微金融对接服务层ESB代理服务群模块配置
 * @author 包洪利
 */
@Configuration
public class DockEsbConfig {

    private final static Logger logger = LoggerFactory.getLogger(DockEsbConfig.class);

//    /** 对接服务层--金信微金融对接服务层ESB代理服务群模块配置 */
//    @Autowired
//    private DockEsbConfig dockEsbConfig;

    /** 对接服务层--金信微金融对接服务层ESB代理服务群--参数--样例 */
    @Value("${dock.esb.param.sample}")
    private String sample;
    /** 对接服务层--金信微金融对接服务层ESB代理服务群--参数--系统名称 */
    @Value("${dock.esb.param.sysName}")
    private String sysName;
    /** 对接服务层--金信微金融对接服务层ESB代理服务群--参数--系统中文名称 */
    @Value("${dock.esb.param.sysCnName}")
    private String sysCnName;
    /** 对接服务层--金信微金融对接服务层ESB代理服务群--参数--渠道编号名称 */
    @Value("${dock.esb.param.channelNumName}")
    private String channelNumName;
    /** 对接服务层--金信微金融对接服务层ESB代理服务群--参数--渠道编号中文名称 */
    @Value("${dock.esb.param.channelNumCnName}")
    private String channelNumCnName;
    /** 对接服务层--金信微金融对接服务层ESB代理服务群--参数--系统填充 */
    @Value("${dock.esb.param.sysPadd}")
    private String sysPadd;
    /** 对接服务层--金信微金融对接服务层ESB代理服务群--参数--交易柜员 */
    @Value("${dock.esb.param.transTeller}")
    private String transTeller;
    /** 对接服务层--聚合支付对接服务层ESB代理服务群--参数--交易机构 */
    @Value("${dock.esb.param.transOrg}")
    private String transOrg;

    /** 对接服务层--金信微金融对接服务层ESB代理服务群--ESB代理--请求接口地址 */
    @Value("${dock.esb.http.httpUrl}")
    private String httpUrl;
    /** 对接服务层--金信微金融对接服务层ESB代理服务群--ESB代理--直连产品营销平台请求接口地址 */
    @Value("${dock.esb.http.httpUrlDirectcPMS}")
    private String httpUrlDirectcPMS;
    /** 对接服务层--金信微金融对接服务层ESB代理服务群--ESB代理--更改为UAT环境请求接口地址 */
    @Value("${dock.esb.http.httpUrlDirectcCFTS}")
    private String httpUrlDirectcCFTS;
    /** 对接服务层--金信微金融对接服务层ESB代理服务群--ESB代理--更改为UAT环境请求接口地址10-CCSP-法人特色服务平台 */
    @Value("${dock.esb.http.httpUrlDirectcCCSP}")
    private String httpUrlDirectcCCSP;
    /** 对接服务层--金信微金融对接服务层ESB代理服务群--ESB代理--更改为UAT环境请求接口地址CRM-客户关系管理系统 */
    @Value("${dock.esb.http.httpUrlDirectcCRM}")
    private String httpUrlDirectcCRM;
    /** 对接服务层--金信微金融对接服务层ESB代理服务群--ESB代理--更改为UAT环境请求接口地址OCRM-客户关系管理系统（旧） */
    @Value("${dock.esb.http.httpUrlDirectcOCRM}")
    private String httpUrlDirectcOCRM;
    /** 对接服务层--金信微金融对接服务层ESB代理服务群--ESB代理--编码格式 */
    @Value("${dock.esb.http.httpEncode}")
    private String httpEncode;
    /** 对接服务层--金信微金融对接服务层ESB代理服务群--ESB代理--超时时间 */
    @Value("${dock.esb.http.httpTimeOut}")
    private int httpTimeOut;
    /** 对接服务层--金信微金融对接服务层ESB代理服务群--ESB代理--报文格式 */
    @Value("${dock.esb.http.httpMessageFormat}")
    private String httpMessageFormat;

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

	public String getSysCnName() {
		return sysCnName;
	}

	public void setSysCnName(String sysCnName) {
		this.sysCnName = sysCnName;
	}

	public String getChannelNumName() {
		return channelNumName;
	}

	public void setChannelNumName(String channelNumName) {
		this.channelNumName = channelNumName;
	}

	public String getChannelNumCnName() {
		return channelNumCnName;
	}

	public void setChannelNumCnName(String channelNumCnName) {
		this.channelNumCnName = channelNumCnName;
	}

	public String getHttpUrl() {
		return httpUrl;
	}

	public void setHttpUrl(String httpUrl) {
		this.httpUrl = httpUrl;
	}

	public String getHttpEncode() {
		return httpEncode;
	}

	public void setHttpEncode(String httpEncode) {
		this.httpEncode = httpEncode;
	}

	public int getHttpTimeOut() {
		return httpTimeOut;
	}

	public void setHttpTimeOut(int httpTimeOut) {
		this.httpTimeOut = httpTimeOut;
	}

	public String getHttpMessageFormat() {
		return httpMessageFormat;
	}

	public void setHttpMessageFormat(String httpMessageFormat) {
		this.httpMessageFormat = httpMessageFormat;
	}

	public String getSysPadd() {
		return sysPadd;
	}

	public void setSysPadd(String sysPadd) {
		this.sysPadd = sysPadd;
	}

	public String getTransTeller() {
		return transTeller;
	}

	public void setTransTeller(String transTeller) {
		this.transTeller = transTeller;
	}

	public String getTransOrg() {
		return transOrg;
	}

	public void setTransOrg(String transOrg) {
		this.transOrg = transOrg;
	}

	public String getHttpUrlDirectcPMS() {
		return httpUrlDirectcPMS;
	}

	public void setHttpUrlDirectcPMS(String httpUrlDirectcPMS) {
		this.httpUrlDirectcPMS = httpUrlDirectcPMS;
	}

	public String getHttpUrlDirectcCFTS() {
		return httpUrlDirectcCFTS;
	}

	public void setHttpUrlDirectcCFTS(String httpUrlDirectcCFTS) {
		this.httpUrlDirectcCFTS = httpUrlDirectcCFTS;
	}

	public String getHttpUrlDirectcCCSP() {
		return httpUrlDirectcCCSP;
	}

	public void setHttpUrlDirectcCCSP(String httpUrlDirectcCCSP) {
		this.httpUrlDirectcCCSP = httpUrlDirectcCCSP;
	}

	public String getHttpUrlDirectcCRM() {
		return httpUrlDirectcCRM;
	}

	public void setHttpUrlDirectcCRM(String httpUrlDirectcCRM) {
		this.httpUrlDirectcCRM = httpUrlDirectcCRM;
	}

	public String getHttpUrlDirectcOCRM() {
		return httpUrlDirectcOCRM;
	}

	public void setHttpUrlDirectcOCRM(String httpUrlDirectcOCRM) {
		this.httpUrlDirectcOCRM = httpUrlDirectcOCRM;
	}


}
