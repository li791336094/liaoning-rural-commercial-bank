package com.cn.lnrcc.mshop.bean.mobile;

import java.io.Serializable;

/**
 * @数据层--密钥表
 * @author 包洪利
 * @date 2022-06-23 17:48:17
 */
public class TblSecret implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 密钥ID */
    private String secretKeyId = null;

    /** 密钥算法 */
    private String secretKeyAlgor = null;

    /** 密钥算法名称 */
    private String secretKeyAlgorName = null;

    /** 密钥值 */
    private String secretKeyValue = null;

    /** 预留1 */
    private String reserve1 = null;

    /** 预留2 */
    private String reserve2 = null;

    /** 1-是、2-否(或空)逻辑删除标识 */
    private String delFlag = null;

    /** 创建时间 */
    private String recCrtTs = null;

    /** 创建用户 */
    private String recCrtUsrId = null;

    /** 更新时间 */
    private String recUpdTs = null;

    /** 更新用户 */
    private String recUpdUsrId = null;

	/**
	 * @return 密钥ID
	 */
	public String getSecretKeyId() {
		return this.secretKeyId;
	}

	/**
	 * @param 密钥ID
	 */
	public void setSecretKeyId(String secretKeyId) {
		this.secretKeyId = secretKeyId;
	}

	/**
	 * @return 密钥算法
	 */
	public String getSecretKeyAlgor() {
		return this.secretKeyAlgor;
	}

	/**
	 * @param 密钥算法
	 */
	public void setSecretKeyAlgor(String secretKeyAlgor) {
		this.secretKeyAlgor = secretKeyAlgor;
	}

	/**
	 * @return 密钥算法名称
	 */
	public String getSecretKeyAlgorName() {
		return this.secretKeyAlgorName;
	}

	/**
	 * @param 密钥算法名称
	 */
	public void setSecretKeyAlgorName(String secretKeyAlgorName) {
		this.secretKeyAlgorName = secretKeyAlgorName;
	}

	/**
	 * @return 密钥值
	 */
	public String getSecretKeyValue() {
		return this.secretKeyValue;
	}

	/**
	 * @param 密钥值
	 */
	public void setSecretKeyValue(String secretKeyValue) {
		this.secretKeyValue = secretKeyValue;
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
	 * @return 1-是、2-否(或空)逻辑删除标识
	 */
	public String getDelFlag() {
		return this.delFlag;
	}

	/**
	 * @param 1-是、2-否(或空)逻辑删除标识
	 */
	public void setDelFlag(String delFlag) {
		this.delFlag = delFlag;
	}

	/**
	 * @return 创建时间
	 */
	public String getRecCrtTs() {
		return this.recCrtTs;
	}

	/**
	 * @param 创建时间
	 */
	public void setRecCrtTs(String recCrtTs) {
		this.recCrtTs = recCrtTs;
	}

	/**
	 * @return 创建用户
	 */
	public String getRecCrtUsrId() {
		return this.recCrtUsrId;
	}

	/**
	 * @param 创建用户
	 */
	public void setRecCrtUsrId(String recCrtUsrId) {
		this.recCrtUsrId = recCrtUsrId;
	}

	/**
	 * @return 更新时间
	 */
	public String getRecUpdTs() {
		return this.recUpdTs;
	}

	/**
	 * @param 更新时间
	 */
	public void setRecUpdTs(String recUpdTs) {
		this.recUpdTs = recUpdTs;
	}

	/**
	 * @return 更新用户
	 */
	public String getRecUpdUsrId() {
		return this.recUpdUsrId;
	}

	/**
	 * @param 更新用户
	 */
	public void setRecUpdUsrId(String recUpdUsrId) {
		this.recUpdUsrId = recUpdUsrId;
	}

}
