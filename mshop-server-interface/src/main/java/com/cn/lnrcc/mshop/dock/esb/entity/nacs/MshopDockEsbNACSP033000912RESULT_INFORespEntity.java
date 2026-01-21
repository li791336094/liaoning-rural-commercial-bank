package com.cn.lnrcc.mshop.dock.esb.entity.nacs;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import com.cn.lnrcc.framework.entity.BaseEntity;

/**
 * @金信微金融--对接服务层--ESB代理--农信银网联系统--网联综合信息查询--客户可签约账号列表查询--结果信息--应答--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-P033000912-客户可签约账号列表查询V1.1.xlsx
 */
public class MshopDockEsbNACSP033000912RESULT_INFORespEntity extends BaseEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 证件类型 */
    private String CERT_TYPE = null;

    /** 证件号码 */
    private String CERT_NO = null;

    /** 户名 */
    private String CUST_NAME = null;

    /** 签约账号 */
    private String PAY_ACCOUNT = null;

    /** 付款人账户类型 */
    private String CUST_TYPE = null;

    /** 手机号 */
    private String MOBILE_NO = null;

	/**
	 * @return 证件类型
	 */
	public String getCERT_TYPE() {
		return this.CERT_TYPE;
	}

	/**
	 * @param 证件类型
	 */
	public void setCERT_TYPE(String CERT_TYPE) {
		this.CERT_TYPE = CERT_TYPE;
	}

	/**
	 * @return 证件号码
	 */
	public String getCERT_NO() {
		return this.CERT_NO;
	}

	/**
	 * @param 证件号码
	 */
	public void setCERT_NO(String CERT_NO) {
		this.CERT_NO = CERT_NO;
	}

	/**
	 * @return 户名
	 */
	public String getCUST_NAME() {
		return this.CUST_NAME;
	}

	/**
	 * @param 户名
	 */
	public void setCUST_NAME(String CUST_NAME) {
		this.CUST_NAME = CUST_NAME;
	}

	/**
	 * @return 签约账号
	 */
	public String getPAY_ACCOUNT() {
		return this.PAY_ACCOUNT;
	}

	/**
	 * @param 签约账号
	 */
	public void setPAY_ACCOUNT(String PAY_ACCOUNT) {
		this.PAY_ACCOUNT = PAY_ACCOUNT;
	}

	/**
	 * @return 付款人账户类型
	 */
	public String getCUST_TYPE() {
		return this.CUST_TYPE;
	}

	/**
	 * @param 付款人账户类型
	 */
	public void setCUST_TYPE(String CUST_TYPE) {
		this.CUST_TYPE = CUST_TYPE;
	}

	/**
	 * @return 手机号
	 */
	public String getMOBILE_NO() {
		return this.MOBILE_NO;
	}

	/**
	 * @param 手机号
	 */
	public void setMOBILE_NO(String MOBILE_NO) {
		this.MOBILE_NO = MOBILE_NO;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbNACSP033000912RESULT_INFORespEntityMap() {

		Map<String, Object> mshopDockEsbNACSP033000912RESULT_INFORespEntityMap = new HashMap<String, Object>();
        // 证件类型
        if (super.isNotEmpty(this.CERT_TYPE)) {
            mshopDockEsbNACSP033000912RESULT_INFORespEntityMap.put("CERT_TYPE", this.CERT_TYPE);
        }
        // 证件号码
        if (super.isNotEmpty(this.CERT_NO)) {
            mshopDockEsbNACSP033000912RESULT_INFORespEntityMap.put("CERT_NO", this.CERT_NO);
        }
        // 户名
        if (super.isNotEmpty(this.CUST_NAME)) {
            mshopDockEsbNACSP033000912RESULT_INFORespEntityMap.put("CUST_NAME", this.CUST_NAME);
        }
        // 签约账号
        if (super.isNotEmpty(this.PAY_ACCOUNT)) {
            mshopDockEsbNACSP033000912RESULT_INFORespEntityMap.put("PAY_ACCOUNT", this.PAY_ACCOUNT);
        }
        // 付款人账户类型
        if (super.isNotEmpty(this.CUST_TYPE)) {
            mshopDockEsbNACSP033000912RESULT_INFORespEntityMap.put("CUST_TYPE", this.CUST_TYPE);
        }
        // 手机号
        if (super.isNotEmpty(this.MOBILE_NO)) {
            mshopDockEsbNACSP033000912RESULT_INFORespEntityMap.put("MOBILE_NO", this.MOBILE_NO);
        }
		return mshopDockEsbNACSP033000912RESULT_INFORespEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbNACSP033000912RESULT_INFORespEntityMap(Map<String, Object> mshopDockEsbNACSP033000912RESULT_INFORespEntityMap) {

        // 证件类型
        if (super.isNotEmpty(mshopDockEsbNACSP033000912RESULT_INFORespEntityMap.get("CERT_TYPE"))) {
            this.CERT_TYPE = (String) mshopDockEsbNACSP033000912RESULT_INFORespEntityMap.get("CERT_TYPE");
        }

        // 证件号码
        if (super.isNotEmpty(mshopDockEsbNACSP033000912RESULT_INFORespEntityMap.get("CERT_NO"))) {
            this.CERT_NO = (String) mshopDockEsbNACSP033000912RESULT_INFORespEntityMap.get("CERT_NO");
        }

        // 户名
        if (super.isNotEmpty(mshopDockEsbNACSP033000912RESULT_INFORespEntityMap.get("CUST_NAME"))) {
            this.CUST_NAME = (String) mshopDockEsbNACSP033000912RESULT_INFORespEntityMap.get("CUST_NAME");
        }

        // 签约账号
        if (super.isNotEmpty(mshopDockEsbNACSP033000912RESULT_INFORespEntityMap.get("PAY_ACCOUNT"))) {
            this.PAY_ACCOUNT = (String) mshopDockEsbNACSP033000912RESULT_INFORespEntityMap.get("PAY_ACCOUNT");
        }

        // 付款人账户类型
        if (super.isNotEmpty(mshopDockEsbNACSP033000912RESULT_INFORespEntityMap.get("CUST_TYPE"))) {
            this.CUST_TYPE = (String) mshopDockEsbNACSP033000912RESULT_INFORespEntityMap.get("CUST_TYPE");
        }

        // 手机号
        if (super.isNotEmpty(mshopDockEsbNACSP033000912RESULT_INFORespEntityMap.get("MOBILE_NO"))) {
            this.MOBILE_NO = (String) mshopDockEsbNACSP033000912RESULT_INFORespEntityMap.get("MOBILE_NO");
        }

	}

	/**
	 * 对报文中非空字段校验
	 * @return true:校验必须字段正常 false:校验必须字段异常
	 */
	public boolean checkIsEmpty() {
		return true;
	}

	/**
	 * 对报文中规定最大长度的字段校验
	 * @return true:校验规定最大长度的字段正常 false:校验规定最大长度的字段异常
	 */
	public boolean checkOverBit() {
        if (super.isNotEmpty(this.CERT_TYPE) && this.CERT_TYPE.length() > 10) {
            super.setMessage("该请求参数CERT_TYPE:[" + this.CERT_TYPE + "]超过规定最大长度（10位）！");
            return false;
        }
        if (super.isNotEmpty(this.CERT_NO) && this.CERT_NO.length() > 60) {
            super.setMessage("该请求参数CERT_NO:[" + this.CERT_NO + "]超过规定最大长度（60位）！");
            return false;
        }
        if (super.isNotEmpty(this.CUST_NAME) && this.CUST_NAME.length() > 60) {
            super.setMessage("该请求参数CUST_NAME:[" + this.CUST_NAME + "]超过规定最大长度（60位）！");
            return false;
        }
        if (super.isNotEmpty(this.PAY_ACCOUNT) && this.PAY_ACCOUNT.length() > 32) {
            super.setMessage("该请求参数PAY_ACCOUNT:[" + this.PAY_ACCOUNT + "]超过规定最大长度（32位）！");
            return false;
        }
        if (super.isNotEmpty(this.CUST_TYPE) && this.CUST_TYPE.length() > 5) {
            super.setMessage("该请求参数CUST_TYPE:[" + this.CUST_TYPE + "]超过规定最大长度（5位）！");
            return false;
        }
        if (super.isNotEmpty(this.MOBILE_NO) && this.MOBILE_NO.length() > 15) {
            super.setMessage("该请求参数MOBILE_NO:[" + this.MOBILE_NO + "]超过规定最大长度（15位）！");
            return false;
        }
		return true;
	}

}
