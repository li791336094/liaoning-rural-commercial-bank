package com.cn.lnrcc.mshop.dock.esb.entity.nacs;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/**
 * @金信微金融--对接服务层--ESB代理--农信银网联系统--网联综合信息查询--客户可签约账号列表查询--请求--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-P033000912-客户可签约账号列表查询V1.1.xlsx
 */
public class MshopDockEsbNACSP033000912ReqEntity extends MshopDockEsbNACSCommonReqEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 已绑定卡尾号 */
    private String ACCT_NUM = null;

    /** 证件类型 */
    private String DOCUMENT_TYPE = null;

    /** 证件号码 */
    private String DOCUMENT_NUM = null;

    /** 客户姓名 */
    private String CUSTOMER_NAME = null;

	/**
	 * @return 已绑定卡尾号
	 */
	public String getACCT_NUM() {
		return this.ACCT_NUM;
	}

	/**
	 * @param 已绑定卡尾号
	 */
	public void setACCT_NUM(String ACCT_NUM) {
		this.ACCT_NUM = ACCT_NUM;
	}

	/**
	 * @return 证件类型
	 */
	public String getDOCUMENT_TYPE() {
		return this.DOCUMENT_TYPE;
	}

	/**
	 * @param 证件类型
	 */
	public void setDOCUMENT_TYPE(String DOCUMENT_TYPE) {
		this.DOCUMENT_TYPE = DOCUMENT_TYPE;
	}

	/**
	 * @return 证件号码
	 */
	public String getDOCUMENT_NUM() {
		return this.DOCUMENT_NUM;
	}

	/**
	 * @param 证件号码
	 */
	public void setDOCUMENT_NUM(String DOCUMENT_NUM) {
		this.DOCUMENT_NUM = DOCUMENT_NUM;
	}

	/**
	 * @return 客户姓名
	 */
	public String getCUSTOMER_NAME() {
		return this.CUSTOMER_NAME;
	}

	/**
	 * @param 客户姓名
	 */
	public void setCUSTOMER_NAME(String CUSTOMER_NAME) {
		this.CUSTOMER_NAME = CUSTOMER_NAME;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbNACSP033000912ReqEntityMap() {

		Map<String, Object> mshopDockEsbNACSP033000912ReqEntityMap = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbNACSP033000912ReqEntityMapBody = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbNACSP033000912ReqEntityMapAppHead = super.getMshopDockEsbNACSCommonReqEntityMap();
        if (mshopDockEsbNACSP033000912ReqEntityMapAppHead != null
        		&& !mshopDockEsbNACSP033000912ReqEntityMapAppHead.isEmpty()
        		&& mshopDockEsbNACSP033000912ReqEntityMapAppHead.size() > 0) {
            mshopDockEsbNACSP033000912ReqEntityMapBody.put("AppHead", mshopDockEsbNACSP033000912ReqEntityMapAppHead);
        }
        // 已绑定卡尾号
        if (super.isNotEmpty(this.ACCT_NUM)) {
            mshopDockEsbNACSP033000912ReqEntityMapBody.put("ACCT_NUM", this.ACCT_NUM);
        }
        // 证件类型
        if (super.isNotEmpty(this.DOCUMENT_TYPE)) {
            mshopDockEsbNACSP033000912ReqEntityMapBody.put("DOCUMENT_TYPE", this.DOCUMENT_TYPE);
        }
        // 证件号码
        if (super.isNotEmpty(this.DOCUMENT_NUM)) {
            mshopDockEsbNACSP033000912ReqEntityMapBody.put("DOCUMENT_NUM", this.DOCUMENT_NUM);
        }
        // 客户姓名
        if (super.isNotEmpty(this.CUSTOMER_NAME)) {
            mshopDockEsbNACSP033000912ReqEntityMapBody.put("CUSTOMER_NAME", this.CUSTOMER_NAME);
        }
        mshopDockEsbNACSP033000912ReqEntityMap.put("Head", super.getMshopDockEsbCommonEntityMap());
        mshopDockEsbNACSP033000912ReqEntityMap.put("Body", mshopDockEsbNACSP033000912ReqEntityMapBody);
		return mshopDockEsbNACSP033000912ReqEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbNACSP033000912ReqEntityMap(Map<String, Object> mshopDockEsbNACSP033000912ReqEntityMap) {

        Map<String, Object> mshopDockEsbNACSP033000912ReqEntityMapHead = (Map<String, Object>) mshopDockEsbNACSP033000912ReqEntityMap.get("Head");
        Map<String, Object> mshopDockEsbNACSP033000912ReqEntityMapBody = (Map<String, Object>) mshopDockEsbNACSP033000912ReqEntityMap.get("Body");
        if (mshopDockEsbNACSP033000912ReqEntityMapHead != null
        		&& !mshopDockEsbNACSP033000912ReqEntityMapHead.isEmpty()
        		&& mshopDockEsbNACSP033000912ReqEntityMapHead.size() > 0) {
            super.setMshopDockEsbCommonEntityMap(mshopDockEsbNACSP033000912ReqEntityMapHead);
        }
        if (mshopDockEsbNACSP033000912ReqEntityMapBody == null
        		|| mshopDockEsbNACSP033000912ReqEntityMapBody.isEmpty()
        		|| mshopDockEsbNACSP033000912ReqEntityMapBody.size() == 0) {
            return;
        }
        Map<String, Object> mshopDockEsbNACSP033000912ReqEntityMapAppHead = (Map<String, Object>) mshopDockEsbNACSP033000912ReqEntityMapBody.get("AppHead");
        if (mshopDockEsbNACSP033000912ReqEntityMapAppHead != null
        		&& !mshopDockEsbNACSP033000912ReqEntityMapAppHead.isEmpty()
        		&& mshopDockEsbNACSP033000912ReqEntityMapAppHead.size() > 0) {
            super.setMshopDockEsbNACSCommonReqEntityMap(mshopDockEsbNACSP033000912ReqEntityMapAppHead);
        }
        // 已绑定卡尾号
        if (super.isNotEmpty(mshopDockEsbNACSP033000912ReqEntityMapBody.get("ACCT_NUM"))) {
            this.ACCT_NUM = (String) mshopDockEsbNACSP033000912ReqEntityMapBody.get("ACCT_NUM");
        }

        // 证件类型
        if (super.isNotEmpty(mshopDockEsbNACSP033000912ReqEntityMapBody.get("DOCUMENT_TYPE"))) {
            this.DOCUMENT_TYPE = (String) mshopDockEsbNACSP033000912ReqEntityMapBody.get("DOCUMENT_TYPE");
        }

        // 证件号码
        if (super.isNotEmpty(mshopDockEsbNACSP033000912ReqEntityMapBody.get("DOCUMENT_NUM"))) {
            this.DOCUMENT_NUM = (String) mshopDockEsbNACSP033000912ReqEntityMapBody.get("DOCUMENT_NUM");
        }

        // 客户姓名
        if (super.isNotEmpty(mshopDockEsbNACSP033000912ReqEntityMapBody.get("CUSTOMER_NAME"))) {
            this.CUSTOMER_NAME = (String) mshopDockEsbNACSP033000912ReqEntityMapBody.get("CUSTOMER_NAME");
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
        if (super.isNotEmpty(this.ACCT_NUM) && this.ACCT_NUM.length() > 300) {
            super.setMessage("该请求参数ACCT_NUM:[" + this.ACCT_NUM + "]超过规定最大长度（300位）！");
            return false;
        }
        if (super.isNotEmpty(this.DOCUMENT_TYPE) && this.DOCUMENT_TYPE.length() > 10) {
            super.setMessage("该请求参数DOCUMENT_TYPE:[" + this.DOCUMENT_TYPE + "]超过规定最大长度（10位）！");
            return false;
        }
        if (super.isNotEmpty(this.DOCUMENT_NUM) && this.DOCUMENT_NUM.length() > 60) {
            super.setMessage("该请求参数DOCUMENT_NUM:[" + this.DOCUMENT_NUM + "]超过规定最大长度（60位）！");
            return false;
        }
        if (super.isNotEmpty(this.CUSTOMER_NAME) && this.CUSTOMER_NAME.length() > 60) {
            super.setMessage("该请求参数CUSTOMER_NAME:[" + this.CUSTOMER_NAME + "]超过规定最大长度（60位）！");
            return false;
        }
		return true;
	}

}
