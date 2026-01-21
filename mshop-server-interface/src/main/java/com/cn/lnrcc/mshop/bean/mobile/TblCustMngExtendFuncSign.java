package com.cn.lnrcc.mshop.bean.mobile;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * @数据层--客户经理扩展功能签约表
 * @author 包洪利
 * @date 2023-02-20 14:31:55
 */
public class TblCustMngExtendFuncSign extends TblCustMngExtendFuncSignKey implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 柜员号 */
    private String tellerNo = null;

    /** 微信唯一标识客户在微信平台的唯一标识 */
    private String wechatUniqueIdent = null;

    /** 柜员名 */
    private String tellerName = null;

    /** 柜员电话 */
    private String tellerPhone = null;

    /** 柜员网点 */
    private String tellerOutlet = null;

    /** 柜员法人 */
    private String tellerArtif = null;

    /** 客户经理ID */
    private BigDecimal custMngId = null;

    /** 预留1 */
    private String reserve1 = null;

    /** 预留2 */
    private String reserve2 = null;

    /** 创建时间 */
    private String createTime = null;

    /** 创建用户 */
    private String createUser = null;

	/**
	 * @return 柜员号
	 */
	public String getTellerNo() {
		return this.tellerNo;
	}

	/**
	 * @param 柜员号
	 */
	public void setTellerNo(String tellerNo) {
		this.tellerNo = tellerNo;
	}

	/**
	 * @return 微信唯一标识客户在微信平台的唯一标识
	 */
	public String getWechatUniqueIdent() {
		return this.wechatUniqueIdent;
	}

	/**
	 * @param 微信唯一标识客户在微信平台的唯一标识
	 */
	public void setWechatUniqueIdent(String wechatUniqueIdent) {
		this.wechatUniqueIdent = wechatUniqueIdent;
	}

	/**
	 * @return 柜员名
	 */
	public String getTellerName() {
		return this.tellerName;
	}

	/**
	 * @param 柜员名
	 */
	public void setTellerName(String tellerName) {
		this.tellerName = tellerName;
	}

	/**
	 * @return 柜员电话
	 */
	public String getTellerPhone() {
		return this.tellerPhone;
	}

	/**
	 * @param 柜员电话
	 */
	public void setTellerPhone(String tellerPhone) {
		this.tellerPhone = tellerPhone;
	}

	/**
	 * @return 柜员网点
	 */
	public String getTellerOutlet() {
		return this.tellerOutlet;
	}

	/**
	 * @param 柜员网点
	 */
	public void setTellerOutlet(String tellerOutlet) {
		this.tellerOutlet = tellerOutlet;
	}

	/**
	 * @return 柜员法人
	 */
	public String getTellerArtif() {
		return this.tellerArtif;
	}

	/**
	 * @param 柜员法人
	 */
	public void setTellerArtif(String tellerArtif) {
		this.tellerArtif = tellerArtif;
	}

	/**
	 * @return 客户经理ID
	 */
	public BigDecimal getCustMngId() {
		return this.custMngId;
	}

	/**
	 * @param 客户经理ID
	 */
	public void setCustMngId(BigDecimal custMngId) {
		this.custMngId = custMngId;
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
