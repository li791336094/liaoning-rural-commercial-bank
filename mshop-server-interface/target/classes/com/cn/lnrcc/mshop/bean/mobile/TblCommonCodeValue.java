package com.cn.lnrcc.mshop.bean.mobile;

import java.io.Serializable;

/**
 * @数据层--通用码值表
 * @author 包洪利
 * @date 2022-08-30 17:59:06
 */
public class TblCommonCodeValue extends TblCommonCodeValueKey implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 应用名称 */
    private String appName = null;

    /** 类型区分名称 */
    private String typeDiffName = null;

    /** 定量名称 */
    private String constName = null;

    /** 定量值 */
    private String constValue = null;

    /** 预留1 */
    private String reserve1 = null;

    /** 预留2 */
    private String reserve2 = null;

    /** 预留3 */
    private String reserve3 = null;

    /** 预留4 */
    private String reserve4 = null;

    /** 预留5 */
    private String reserve5 = null;

    /** 创建时间 */
    private String createTime = null;

    /** 创建用户 */
    private String createUser = null;

	/**
	 * @return 应用名称
	 */
	public String getAppName() {
		return this.appName;
	}

	/**
	 * @param 应用名称
	 */
	public void setAppName(String appName) {
		this.appName = appName;
	}

	/**
	 * @return 类型区分名称
	 */
	public String getTypeDiffName() {
		return this.typeDiffName;
	}

	/**
	 * @param 类型区分名称
	 */
	public void setTypeDiffName(String typeDiffName) {
		this.typeDiffName = typeDiffName;
	}

	/**
	 * @return 定量名称
	 */
	public String getConstName() {
		return this.constName;
	}

	/**
	 * @param 定量名称
	 */
	public void setConstName(String constName) {
		this.constName = constName;
	}

	/**
	 * @return 定量值
	 */
	public String getConstValue() {
		return this.constValue;
	}

	/**
	 * @param 定量值
	 */
	public void setConstValue(String constValue) {
		this.constValue = constValue;
	}

	/**
	 * @return 预留1
	 */
	public String getReserve1() {
		return this.reserve1;
	}

	/**
	 * @param 预留1
	 */
	public void setReserve1(String reserve1) {
		this.reserve1 = reserve1;
	}

	/**
	 * @return 预留2
	 */
	public String getReserve2() {
		return this.reserve2;
	}

	/**
	 * @param 预留2
	 */
	public void setReserve2(String reserve2) {
		this.reserve2 = reserve2;
	}

	/**
	 * @return 预留3
	 */
	public String getReserve3() {
		return this.reserve3;
	}

	/**
	 * @param 预留3
	 */
	public void setReserve3(String reserve3) {
		this.reserve3 = reserve3;
	}

	/**
	 * @return 预留4
	 */
	public String getReserve4() {
		return this.reserve4;
	}

	/**
	 * @param 预留4
	 */
	public void setReserve4(String reserve4) {
		this.reserve4 = reserve4;
	}

	/**
	 * @return 预留5
	 */
	public String getReserve5() {
		return this.reserve5;
	}

	/**
	 * @param 预留5
	 */
	public void setReserve5(String reserve5) {
		this.reserve5 = reserve5;
	}

	/**
	 * @return 创建时间
	 */
	public String getCreateTime() {
		return this.createTime;
	}

	/**
	 * @param 创建时间
	 */
	public void setCreateTime(String createTime) {
		this.createTime = createTime;
	}

	/**
	 * @return 创建用户
	 */
	public String getCreateUser() {
		return this.createUser;
	}

	/**
	 * @param 创建用户
	 */
	public void setCreateUser(String createUser) {
		this.createUser = createUser;
	}

}
