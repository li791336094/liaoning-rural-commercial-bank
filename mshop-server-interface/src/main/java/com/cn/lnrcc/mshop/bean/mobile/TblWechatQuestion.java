package com.cn.lnrcc.mshop.bean.mobile;

import java.io.Serializable;

/**
 * @数据层--微信调查问卷表
 * @author 包洪利
 * @date 2025-03-18 20:35:03
 */
public class TblWechatQuestion implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 主键ID */
    private String keyId = null;

    /** 微信APPID */
    private String wechatAppId = null;

    /** 微信OPENID */
    private String wechatOpenId = null;

    /** 手机号 */
    private String phone = null;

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
	 * @return 主键ID
	 */
	public String getKeyId() {
		return this.keyId;
	}

	/**
	 * @param 主键ID
	 */
    public void setKeyId(String keyId) {
        this.keyId = keyId;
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
	 * @return 手机号
	 */
	public String getPhone() {
		return this.phone;
	}

	/**
	 * @param 手机号
	 */
    public void setPhone(String phone) {
        this.phone = phone;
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
