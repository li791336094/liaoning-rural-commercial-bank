package com.cn.lnrcc.mshop.bean.mobile;

import java.io.Serializable;

/**
 * @数据层--通用管理日志表
 * @author 包洪利
 * @date 2023-02-20 14:31:54
 */
public class TblCommonMngLog implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 日志ID */
    private String logId = null;

    /** 日志日期 */
    private String logDate = null;

    /** 操作方式 新增、删除、修改、签约、解约、绑定、解绑 */
    private String oprMode = null;

    /** 表名 */
    private String tblName = null;

    /** 微信APPID */
    private String wechatAppId = null;

    /** 微信OPENID */
    private String wechatOpenId = null;

    /** 预留1 */
    private String reserve1 = null;

    /** 预留2 */
    private String reserve2 = null;

    /** 创建时间 */
    private String createTime = null;

    /** 创建用户 */
    private String createUser = null;

	/**
	 * @return 日志ID
	 */
	public String getLogId() {
		return this.logId;
	}

	/**
	 * @param 日志ID
	 */
	public void setLogId(String logId) {
		this.logId = logId;
	}

	/**
	 * @return 日志日期
	 */
	public String getLogDate() {
		return this.logDate;
	}

	/**
	 * @param 日志日期
	 */
	public void setLogDate(String logDate) {
		this.logDate = logDate;
	}

	/**
	 * @return 操作方式 新增、删除、修改、签约、解约、绑定、解绑
	 */
	public String getOprMode() {
		return this.oprMode;
	}

	/**
	 * @param 操作方式 新增、删除、修改、签约、解约、绑定、解绑
	 */
	public void setOprMode(String oprMode) {
		this.oprMode = oprMode;
	}

	/**
	 * @return 表名
	 */
	public String getTblName() {
		return this.tblName;
	}

	/**
	 * @param 表名
	 */
	public void setTblName(String tblName) {
		this.tblName = tblName;
	}

	/**
	 * @return 微信APPID
	 */
	public String getWechatAppId() {
		return this.wechatAppId;
	}

	/**
	 * @param 微信APPID
	 */
	public void setWechatAppId(String wechatAppId) {
		this.wechatAppId = wechatAppId;
	}

	/**
	 * @return 微信OPENID
	 */
	public String getWechatOpenId() {
		return this.wechatOpenId;
	}

	/**
	 * @param 微信OPENID
	 */
	public void setWechatOpenId(String wechatOpenId) {
		this.wechatOpenId = wechatOpenId;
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
