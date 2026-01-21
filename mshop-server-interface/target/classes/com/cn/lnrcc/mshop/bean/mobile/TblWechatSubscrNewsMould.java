package com.cn.lnrcc.mshop.bean.mobile;

import java.io.Serializable;

/**
 * @数据层--微信订阅消息模板表
 * @author 包洪利
 * @date 2022-08-29 16:29:48
 */
public class TblWechatSubscrNewsMould extends TblWechatSubscrNewsMouldKey implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 消息模板类型 0-一次性订阅 1-长期订阅 */
    private String newsMouldType = null;

    /** 消息模板业务类型 */
    private String newsMouldServiceType = null;

    /** 消息模板订阅标识 0-停用 1-启用 */
    private String newsMouldSubscrIdent = null;

    /** 消息模板未使用次数为0代表已关闭 */
    private String newsMouldNotUseCount = null;

    /** 消息模板已使用次数 */
    private String newsMouldUsedCount = null;

    /** 预留1 */
    private String reserve1 = null;

    /** 预留2 */
    private String reserve2 = null;

    /** 预留3 */
    private String reserve3 = null;

    /** 创建时间 */
    private String createTime = null;

    /** 创建用户 */
    private String createUser = null;

    /** 更新时间 */
    private String updateTime = null;

    /** 更新用户 */
    private String updateUser = null;

	/**
	 * @return 消息模板类型 0-一次性订阅 1-长期订阅
	 */
	public String getNewsMouldType() {
		return this.newsMouldType;
	}

	/**
	 * @param 消息模板类型 0-一次性订阅 1-长期订阅
	 */
	public void setNewsMouldType(String newsMouldType) {
		this.newsMouldType = newsMouldType;
	}

	/**
	 * @return 消息模板业务类型
	 */
	public String getNewsMouldServiceType() {
		return this.newsMouldServiceType;
	}

	/**
	 * @param 消息模板业务类型
	 */
	public void setNewsMouldServiceType(String newsMouldServiceType) {
		this.newsMouldServiceType = newsMouldServiceType;
	}

	/**
	 * @return 消息模板订阅标识 0-停用 1-启用
	 */
	public String getNewsMouldSubscrIdent() {
		return this.newsMouldSubscrIdent;
	}

	/**
	 * @param 消息模板订阅标识 0-停用 1-启用
	 */
	public void setNewsMouldSubscrIdent(String newsMouldSubscrIdent) {
		this.newsMouldSubscrIdent = newsMouldSubscrIdent;
	}

	/**
	 * @return 消息模板未使用次数为0代表已关闭
	 */
	public String getNewsMouldNotUseCount() {
		return this.newsMouldNotUseCount;
	}

	/**
	 * @param 消息模板未使用次数为0代表已关闭
	 */
	public void setNewsMouldNotUseCount(String newsMouldNotUseCount) {
		this.newsMouldNotUseCount = newsMouldNotUseCount;
	}

	/**
	 * @return 消息模板已使用次数
	 */
	public String getNewsMouldUsedCount() {
		return this.newsMouldUsedCount;
	}

	/**
	 * @param 消息模板已使用次数
	 */
	public void setNewsMouldUsedCount(String newsMouldUsedCount) {
		this.newsMouldUsedCount = newsMouldUsedCount;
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

	/**
	 * @return 更新时间
	 */
	public String getUpdateTime() {
		return this.updateTime;
	}

	/**
	 * @param 更新时间
	 */
	public void setUpdateTime(String updateTime) {
		this.updateTime = updateTime;
	}

	/**
	 * @return 更新用户
	 */
	public String getUpdateUser() {
		return this.updateUser;
	}

	/**
	 * @param 更新用户
	 */
	public void setUpdateUser(String updateUser) {
		this.updateUser = updateUser;
	}

}
