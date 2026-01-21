package com.cn.lnrcc.mshop.dock.esb.entity.pms;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/**
 * @金信微金融--对接服务层--ESB代理--产品营销平台--产品交易统计--营销平台产品交易统计--请求--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-XXXXXXXX01-营销平台产品交易统计V1.0.xlsx
 */
public class MshopDockEsbPMSXXXXXXXX01ReqEntity extends MshopDockEsbPMSCommonReqEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 客户类型 */
    private String head_cust_type = new String("I");

    /** 交易机构 */
    private String head_sub_branch_code = null;

    /** 交易柜员 */
    private String head_inputuser = null;

    /** 产品代码 */
    private String prod_code = null;

    /** 统计日期 */
    private String count_date = null;

    /** 法人机构 */
    private String legal_code = null;

    /** 网点机构 */
    private String org_code = null;

    /** 客户经理 */
    private String cust_manager = null;

	/**
	 * @return 客户类型
	 */
	public String getHead_cust_type() {
		return this.head_cust_type;
	}

	/**
	 * @param 客户类型
	 */
	public void setHead_cust_type(String head_cust_type) {
		this.head_cust_type = head_cust_type;
	}

	/**
	 * @return 交易机构
	 */
	public String getHead_sub_branch_code() {
		return this.head_sub_branch_code;
	}

	/**
	 * @param 交易机构
	 */
	public void setHead_sub_branch_code(String head_sub_branch_code) {
		this.head_sub_branch_code = head_sub_branch_code;
	}

	/**
	 * @return 交易柜员
	 */
	public String getHead_inputuser() {
		return this.head_inputuser;
	}

	/**
	 * @param 交易柜员
	 */
	public void setHead_inputuser(String head_inputuser) {
		this.head_inputuser = head_inputuser;
	}

	/**
	 * @return 产品代码
	 */
	public String getProd_code() {
		return this.prod_code;
	}

	/**
	 * @param 产品代码
	 */
	public void setProd_code(String prod_code) {
		this.prod_code = prod_code;
	}

	/**
	 * @return 统计日期
	 */
	public String getCount_date() {
		return this.count_date;
	}

	/**
	 * @param 统计日期
	 */
	public void setCount_date(String count_date) {
		this.count_date = count_date;
	}

	/**
	 * @return 法人机构
	 */
	public String getLegal_code() {
		return this.legal_code;
	}

	/**
	 * @param 法人机构
	 */
	public void setLegal_code(String legal_code) {
		this.legal_code = legal_code;
	}

	/**
	 * @return 网点机构
	 */
	public String getOrg_code() {
		return this.org_code;
	}

	/**
	 * @param 网点机构
	 */
	public void setOrg_code(String org_code) {
		this.org_code = org_code;
	}

	/**
	 * @return 客户经理
	 */
	public String getCust_manager() {
		return this.cust_manager;
	}

	/**
	 * @param 客户经理
	 */
	public void setCust_manager(String cust_manager) {
		this.cust_manager = cust_manager;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbPMSXXXXXXXX01ReqEntityMap() {

		Map<String, Object> mshopDockEsbPMSXXXXXXXX01ReqEntityMap = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbPMSXXXXXXXX01ReqEntityMapBody = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbPMSXXXXXXXX01ReqEntityMapAppHead = super.getMshopDockEsbPMSCommonReqEntityMap();
        if (mshopDockEsbPMSXXXXXXXX01ReqEntityMapAppHead != null
        		&& !mshopDockEsbPMSXXXXXXXX01ReqEntityMapAppHead.isEmpty()
        		&& mshopDockEsbPMSXXXXXXXX01ReqEntityMapAppHead.size() > 0) {
            mshopDockEsbPMSXXXXXXXX01ReqEntityMapBody.put("AppHead", mshopDockEsbPMSXXXXXXXX01ReqEntityMapAppHead);
        }
        // 客户类型
        mshopDockEsbPMSXXXXXXXX01ReqEntityMapBody.put("head_cust_type", this.head_cust_type);
        // 交易机构
        mshopDockEsbPMSXXXXXXXX01ReqEntityMapBody.put("head_sub_branch_code", this.head_sub_branch_code);
        // 交易柜员
        mshopDockEsbPMSXXXXXXXX01ReqEntityMapBody.put("head_inputuser", this.head_inputuser);
        // 产品代码
        if (super.isNotEmpty(this.prod_code)) {
            mshopDockEsbPMSXXXXXXXX01ReqEntityMapBody.put("prod_code", this.prod_code);
        }
        // 统计日期
        mshopDockEsbPMSXXXXXXXX01ReqEntityMapBody.put("count_date", this.count_date);
        // 法人机构
        if (super.isNotEmpty(this.legal_code)) {
            mshopDockEsbPMSXXXXXXXX01ReqEntityMapBody.put("legal_code", this.legal_code);
        }
        // 网点机构
        if (super.isNotEmpty(this.org_code)) {
            mshopDockEsbPMSXXXXXXXX01ReqEntityMapBody.put("org_code", this.org_code);
        }
        // 客户经理
        if (super.isNotEmpty(this.cust_manager)) {
            mshopDockEsbPMSXXXXXXXX01ReqEntityMapBody.put("cust_manager", this.cust_manager);
        }
        mshopDockEsbPMSXXXXXXXX01ReqEntityMap.put("Head", super.getMshopDockEsbCommonEntityMap());
        mshopDockEsbPMSXXXXXXXX01ReqEntityMap.put("Body", mshopDockEsbPMSXXXXXXXX01ReqEntityMapBody);
		return mshopDockEsbPMSXXXXXXXX01ReqEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbPMSXXXXXXXX01ReqEntityMap(Map<String, Object> mshopDockEsbPMSXXXXXXXX01ReqEntityMap) {

        Map<String, Object> mshopDockEsbPMSXXXXXXXX01ReqEntityMapHead = (Map<String, Object>) mshopDockEsbPMSXXXXXXXX01ReqEntityMap.get("Head");
        Map<String, Object> mshopDockEsbPMSXXXXXXXX01ReqEntityMapBody = (Map<String, Object>) mshopDockEsbPMSXXXXXXXX01ReqEntityMap.get("Body");
        if (mshopDockEsbPMSXXXXXXXX01ReqEntityMapHead != null
        		&& !mshopDockEsbPMSXXXXXXXX01ReqEntityMapHead.isEmpty()
        		&& mshopDockEsbPMSXXXXXXXX01ReqEntityMapHead.size() > 0) {
            super.setMshopDockEsbCommonEntityMap(mshopDockEsbPMSXXXXXXXX01ReqEntityMapHead);
        }
        if (mshopDockEsbPMSXXXXXXXX01ReqEntityMapBody == null
        		|| mshopDockEsbPMSXXXXXXXX01ReqEntityMapBody.isEmpty()
        		|| mshopDockEsbPMSXXXXXXXX01ReqEntityMapBody.size() == 0) {
            return;
        }
        Map<String, Object> mshopDockEsbPMSXXXXXXXX01ReqEntityMapAppHead = (Map<String, Object>) mshopDockEsbPMSXXXXXXXX01ReqEntityMapBody.get("AppHead");
        if (mshopDockEsbPMSXXXXXXXX01ReqEntityMapAppHead != null
        		&& !mshopDockEsbPMSXXXXXXXX01ReqEntityMapAppHead.isEmpty()
        		&& mshopDockEsbPMSXXXXXXXX01ReqEntityMapAppHead.size() > 0) {
            super.setMshopDockEsbPMSCommonReqEntityMap(mshopDockEsbPMSXXXXXXXX01ReqEntityMapAppHead);
        }
        // 客户类型
        this.head_cust_type = (String) mshopDockEsbPMSXXXXXXXX01ReqEntityMapBody.get("head_cust_type");
        // 交易机构
        this.head_sub_branch_code = (String) mshopDockEsbPMSXXXXXXXX01ReqEntityMapBody.get("head_sub_branch_code");
        // 交易柜员
        this.head_inputuser = (String) mshopDockEsbPMSXXXXXXXX01ReqEntityMapBody.get("head_inputuser");
        // 产品代码
        if (super.isNotEmpty(mshopDockEsbPMSXXXXXXXX01ReqEntityMapBody.get("prod_code"))) {
            this.prod_code = (String) mshopDockEsbPMSXXXXXXXX01ReqEntityMapBody.get("prod_code");
        }

        // 统计日期
        this.count_date = (String) mshopDockEsbPMSXXXXXXXX01ReqEntityMapBody.get("count_date");
        // 法人机构
        if (super.isNotEmpty(mshopDockEsbPMSXXXXXXXX01ReqEntityMapBody.get("legal_code"))) {
            this.legal_code = (String) mshopDockEsbPMSXXXXXXXX01ReqEntityMapBody.get("legal_code");
        }

        // 网点机构
        if (super.isNotEmpty(mshopDockEsbPMSXXXXXXXX01ReqEntityMapBody.get("org_code"))) {
            this.org_code = (String) mshopDockEsbPMSXXXXXXXX01ReqEntityMapBody.get("org_code");
        }

        // 客户经理
        if (super.isNotEmpty(mshopDockEsbPMSXXXXXXXX01ReqEntityMapBody.get("cust_manager"))) {
            this.cust_manager = (String) mshopDockEsbPMSXXXXXXXX01ReqEntityMapBody.get("cust_manager");
        }

	}

	/**
	 * 对报文中非空字段校验
	 * @return true:校验必须字段正常 false:校验必须字段异常
	 */
	public boolean checkIsEmpty() {
        if (super.isEmpty(this.head_cust_type)) {
            super.setMessage("该请求参数head_cust_type为空！");
            return false;
        }
        if (super.isEmpty(this.head_sub_branch_code)) {
            super.setMessage("该请求参数head_sub_branch_code为空！");
            return false;
        }
        if (super.isEmpty(this.head_inputuser)) {
            super.setMessage("该请求参数head_inputuser为空！");
            return false;
        }
        if (super.isEmpty(this.count_date)) {
            super.setMessage("该请求参数count_date为空！");
            return false;
        }
		return true;
	}

	/**
	 * 对报文中规定最大长度的字段校验
	 * @return true:校验规定最大长度的字段正常 false:校验规定最大长度的字段异常
	 */
	public boolean checkOverBit() {
        if (super.isNotEmpty(this.head_cust_type) && this.head_cust_type.length() > 1) {
            super.setMessage("该请求参数head_cust_type:[" + this.head_cust_type + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.head_sub_branch_code) && this.head_sub_branch_code.length() > 12) {
            super.setMessage("该请求参数head_sub_branch_code:[" + this.head_sub_branch_code + "]超过规定最大长度（12位）！");
            return false;
        }
        if (super.isNotEmpty(this.head_inputuser) && this.head_inputuser.length() > 12) {
            super.setMessage("该请求参数head_inputuser:[" + this.head_inputuser + "]超过规定最大长度（12位）！");
            return false;
        }
        if (super.isNotEmpty(this.prod_code) && this.prod_code.length() > 16) {
            super.setMessage("该请求参数prod_code:[" + this.prod_code + "]超过规定最大长度（16位）！");
            return false;
        }
        if (super.isNotEmpty(this.count_date) && this.count_date.length() > 8) {
            super.setMessage("该请求参数count_date:[" + this.count_date + "]超过规定最大长度（8位）！");
            return false;
        }
        if (super.isNotEmpty(this.legal_code) && this.legal_code.length() > 12) {
            super.setMessage("该请求参数legal_code:[" + this.legal_code + "]超过规定最大长度（12位）！");
            return false;
        }
        if (super.isNotEmpty(this.org_code) && this.org_code.length() > 12) {
            super.setMessage("该请求参数org_code:[" + this.org_code + "]超过规定最大长度（12位）！");
            return false;
        }
        if (super.isNotEmpty(this.cust_manager) && this.cust_manager.length() > 6) {
            super.setMessage("该请求参数cust_manager:[" + this.cust_manager + "]超过规定最大长度（6位）！");
            return false;
        }
		return true;
	}

}
