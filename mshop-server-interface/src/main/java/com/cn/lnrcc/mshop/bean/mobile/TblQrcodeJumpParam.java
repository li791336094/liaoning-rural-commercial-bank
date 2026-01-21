package com.cn.lnrcc.mshop.bean.mobile;

import java.io.Serializable;

/**
 * @数据层--二维码跳转参数表
 * @author 包洪利
 * @date 2022-09-29 14:05:15
 */
public class TblQrcodeJumpParam implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 跳转ID */
    private String jumpId = null;

    /** 跳转名称 */
    private String jumpName = null;

    /** 跳转地址 */
    private String jumpAddr = null;

    /** 跳转路由 */
    private String jumpRoute = null;

    /** 跳转说明 */
    private String jumpExplain = null;

    /** 业务类型 1-小程序 2-开放平台H5 */
    private String serviceType = null;

    /** 源地址 */
    private String sourceAddr = null;

    /** 动态参数 */
    private String dynamicParam = null;

    /** 源参数说明 */
    private String sourceParamExplain = null;

    /** 跳转分组 码值表1005-小程序营销码类型 */
    private String jumpGroup = null;

    /** 列表标识 0-无列表 1-有列表 */
    private String listIdent = null;

    /** 列表排序 */
    private String listSort = null;

    /** 业务埋点 参照：业务场景码-1003 */
    private String serviceBurypt = null;

    /** 时效埋点 参照：业务场景码-1003 */
    private String peroftmBurypt = null;

    /** 产品超市标识 0-使用 */
    private String productSupermIdent = null;

    /** 使用标识 0-使用 */
    private String useIdent = null;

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
	 * @return 跳转ID
	 */
	public String getJumpId() {
		return this.jumpId;
	}

	/**
	 * @param 跳转ID
	 */
	public void setJumpId(String jumpId) {
		this.jumpId = jumpId;
	}

	/**
	 * @return 跳转名称
	 */
	public String getJumpName() {
		return this.jumpName;
	}

	/**
	 * @param 跳转名称
	 */
	public void setJumpName(String jumpName) {
		this.jumpName = jumpName;
	}

	/**
	 * @return 跳转地址
	 */
	public String getJumpAddr() {
		return this.jumpAddr;
	}

	/**
	 * @param 跳转地址
	 */
	public void setJumpAddr(String jumpAddr) {
		this.jumpAddr = jumpAddr;
	}

	/**
	 * @return 跳转路由
	 */
	public String getJumpRoute() {
		return this.jumpRoute;
	}

	/**
	 * @param 跳转路由
	 */
	public void setJumpRoute(String jumpRoute) {
		this.jumpRoute = jumpRoute;
	}

	/**
	 * @return 跳转说明
	 */
	public String getJumpExplain() {
		return this.jumpExplain;
	}

	/**
	 * @param 跳转说明
	 */
	public void setJumpExplain(String jumpExplain) {
		this.jumpExplain = jumpExplain;
	}

	/**
	 * @return 业务类型 1-小程序 2-开放平台H5
	 */
	public String getServiceType() {
		return this.serviceType;
	}

	/**
	 * @param 业务类型 1-小程序 2-开放平台H5
	 */
	public void setServiceType(String serviceType) {
		this.serviceType = serviceType;
	}

	/**
	 * @return 源地址
	 */
	public String getSourceAddr() {
		return this.sourceAddr;
	}

	/**
	 * @param 源地址
	 */
	public void setSourceAddr(String sourceAddr) {
		this.sourceAddr = sourceAddr;
	}

	/**
	 * @return 动态参数
	 */
	public String getDynamicParam() {
		return this.dynamicParam;
	}

	/**
	 * @param 动态参数
	 */
	public void setDynamicParam(String dynamicParam) {
		this.dynamicParam = dynamicParam;
	}

	/**
	 * @return 源参数说明
	 */
	public String getSourceParamExplain() {
		return this.sourceParamExplain;
	}

	/**
	 * @param 源参数说明
	 */
	public void setSourceParamExplain(String sourceParamExplain) {
		this.sourceParamExplain = sourceParamExplain;
	}

	/**
	 * @return 跳转分组 码值表1005-小程序营销码类型
	 */
	public String getJumpGroup() {
		return this.jumpGroup;
	}

	/**
	 * @param 跳转分组 码值表1005-小程序营销码类型
	 */
	public void setJumpGroup(String jumpGroup) {
		this.jumpGroup = jumpGroup;
	}

	/**
	 * @return 列表标识 0-无列表 1-有列表
	 */
	public String getListIdent() {
		return this.listIdent;
	}

	/**
	 * @param 列表标识 0-无列表 1-有列表
	 */
	public void setListIdent(String listIdent) {
		this.listIdent = listIdent;
	}

	/**
	 * @return 列表排序
	 */
	public String getListSort() {
		return this.listSort;
	}

	/**
	 * @param 列表排序
	 */
	public void setListSort(String listSort) {
		this.listSort = listSort;
	}

	/**
	 * @return 业务埋点 参照：业务场景码-1003
	 */
	public String getServiceBurypt() {
		return this.serviceBurypt;
	}

	/**
	 * @param 业务埋点 参照：业务场景码-1003
	 */
	public void setServiceBurypt(String serviceBurypt) {
		this.serviceBurypt = serviceBurypt;
	}

	/**
	 * @return 时效埋点 参照：业务场景码-1003
	 */
	public String getPeroftmBurypt() {
		return this.peroftmBurypt;
	}

	/**
	 * @param 时效埋点 参照：业务场景码-1003
	 */
	public void setPeroftmBurypt(String peroftmBurypt) {
		this.peroftmBurypt = peroftmBurypt;
	}

	/**
	 * @return 产品超市标识 0-使用
	 */
	public String getProductSupermIdent() {
		return this.productSupermIdent;
	}

	/**
	 * @param 产品超市标识 0-使用
	 */
	public void setProductSupermIdent(String productSupermIdent) {
		this.productSupermIdent = productSupermIdent;
	}

	/**
	 * @return 使用标识 0-使用
	 */
	public String getUseIdent() {
		return this.useIdent;
	}

	/**
	 * @param 使用标识 0-使用
	 */
	public void setUseIdent(String useIdent) {
		this.useIdent = useIdent;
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
