package com.cn.lnrcc.mshop.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

/**
 * @数据层--金信微金融数据层文章资讯服务群模块配置
 * @author 包洪利
 */
@Configuration
public class DbaFlycmsConfig {

    private final static Logger logger = LoggerFactory.getLogger(DbaFlycmsConfig.class);

//    /** 数据层--金信微金融数据层文章资讯服务群模块配置 */
//    @Autowired
//    private DbaFlycmsConfig dbaFlycmsConfig;

    /** 数据层--金信微金融数据层文章资讯服务群--参数--样例 */
    @Value("${dba.flycms.param.sample}")
    private String sample;
    /** 数据层--金信微金融数据层文章资讯服务群--参数--首页贵金属数 */
    @Value("${dba.flycms.param.homepNmetalCount}")
    private int homepNmetalCount;
    /** 数据层--金信微金融数据层文章资讯服务群--参数--首页资讯数 */
    @Value("${dba.flycms.param.homepInformCount}")
    private int homepInformCount;
    /** 数据层--金信微金融数据层文章资讯服务群--参数--客户经理首页贵金属数 */
    @Value("${dba.flycms.param.custMngHomepNmetalCount}")
    private int custMngHomepNmetalCount;
    /** 数据层--金信微金融数据层文章资讯服务群--参数--客户经理首页资讯数 */
    @Value("${dba.flycms.param.custMngHomepInformCount}")
    private int custMngHomepInformCount;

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

	public int getHomepNmetalCount() {
		return homepNmetalCount;
	}

	public void setHomepNmetalCount(int homepNmetalCount) {
		this.homepNmetalCount = homepNmetalCount;
	}

	public int getHomepInformCount() {
		return homepInformCount;
	}

	public void setHomepInformCount(int homepInformCount) {
		this.homepInformCount = homepInformCount;
	}

	public int getCustMngHomepNmetalCount() {
		return custMngHomepNmetalCount;
	}

	public void setCustMngHomepNmetalCount(int custMngHomepNmetalCount) {
		this.custMngHomepNmetalCount = custMngHomepNmetalCount;
	}

	public int getCustMngHomepInformCount() {
		return custMngHomepInformCount;
	}

	public void setCustMngHomepInformCount(int custMngHomepInformCount) {
		this.custMngHomepInformCount = custMngHomepInformCount;
	}

}
