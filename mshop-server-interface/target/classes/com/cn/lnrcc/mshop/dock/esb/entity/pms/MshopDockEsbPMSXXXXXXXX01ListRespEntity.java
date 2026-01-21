package com.cn.lnrcc.mshop.dock.esb.entity.pms;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import com.cn.lnrcc.framework.entity.BaseEntity;

/**
 * @金信微金融--对接服务层--ESB代理--产品营销平台--产品交易统计--营销平台产品交易统计--循环体--应答--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-XXXXXXXX01-营销平台产品交易统计V1.0.xlsx
 */
public class MshopDockEsbPMSXXXXXXXX01ListRespEntity extends BaseEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 产品代码 */
    private String prod_code = null;

    /** 产品名称 */
    private String prod_name = null;

    /** 客户经理 */
    private String cust_manager = null;

    /** 法人机构 */
    private String prod_belong_org = null;

    /** 交易笔数 */
    private String total_count = null;

    /** 交易金额 */
    private String balance = null;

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
	 * @return 产品名称
	 */
	public String getProd_name() {
		return this.prod_name;
	}

	/**
	 * @param 产品名称
	 */
	public void setProd_name(String prod_name) {
		this.prod_name = prod_name;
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
	 * @return 法人机构
	 */
	public String getProd_belong_org() {
		return this.prod_belong_org;
	}

	/**
	 * @param 法人机构
	 */
	public void setProd_belong_org(String prod_belong_org) {
		this.prod_belong_org = prod_belong_org;
	}

	/**
	 * @return 交易笔数
	 */
	public String getTotal_count() {
		return this.total_count;
	}

	/**
	 * @param 交易笔数
	 */
	public void setTotal_count(String total_count) {
		this.total_count = total_count;
	}

	/**
	 * @return 交易金额
	 */
	public String getBalance() {
		return this.balance;
	}

	/**
	 * @param 交易金额
	 */
	public void setBalance(String balance) {
		this.balance = balance;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbPMSXXXXXXXX01ListRespEntityMap() {

		Map<String, Object> mshopDockEsbPMSXXXXXXXX01ListRespEntityMap = new HashMap<String, Object>();
        // 产品代码
        if (super.isNotEmpty(this.prod_code)) {
            mshopDockEsbPMSXXXXXXXX01ListRespEntityMap.put("prod_code", this.prod_code);
        }
        // 产品名称
        if (super.isNotEmpty(this.prod_name)) {
            mshopDockEsbPMSXXXXXXXX01ListRespEntityMap.put("prod_name", this.prod_name);
        }
        // 客户经理
        if (super.isNotEmpty(this.cust_manager)) {
            mshopDockEsbPMSXXXXXXXX01ListRespEntityMap.put("cust_manager", this.cust_manager);
        }
        // 法人机构
        if (super.isNotEmpty(this.prod_belong_org)) {
            mshopDockEsbPMSXXXXXXXX01ListRespEntityMap.put("prod_belong_org", this.prod_belong_org);
        }
        // 交易笔数
        if (super.isNotEmpty(this.total_count)) {
            mshopDockEsbPMSXXXXXXXX01ListRespEntityMap.put("total_count", this.total_count);
        }
        // 交易金额
        if (super.isNotEmpty(this.balance)) {
            mshopDockEsbPMSXXXXXXXX01ListRespEntityMap.put("balance", this.balance);
        }
		return mshopDockEsbPMSXXXXXXXX01ListRespEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbPMSXXXXXXXX01ListRespEntityMap(Map<String, Object> mshopDockEsbPMSXXXXXXXX01ListRespEntityMap) {

        // 产品代码
        if (super.isNotEmpty(mshopDockEsbPMSXXXXXXXX01ListRespEntityMap.get("prod_code"))) {
            this.prod_code = (String) mshopDockEsbPMSXXXXXXXX01ListRespEntityMap.get("prod_code");
        }

        // 产品名称
        if (super.isNotEmpty(mshopDockEsbPMSXXXXXXXX01ListRespEntityMap.get("prod_name"))) {
            this.prod_name = (String) mshopDockEsbPMSXXXXXXXX01ListRespEntityMap.get("prod_name");
        }

        // 客户经理
        if (super.isNotEmpty(mshopDockEsbPMSXXXXXXXX01ListRespEntityMap.get("cust_manager"))) {
            this.cust_manager = (String) mshopDockEsbPMSXXXXXXXX01ListRespEntityMap.get("cust_manager");
        }

        // 法人机构
        if (super.isNotEmpty(mshopDockEsbPMSXXXXXXXX01ListRespEntityMap.get("prod_belong_org"))) {
            this.prod_belong_org = (String) mshopDockEsbPMSXXXXXXXX01ListRespEntityMap.get("prod_belong_org");
        }

        // 交易笔数
        if (super.isNotEmpty(mshopDockEsbPMSXXXXXXXX01ListRespEntityMap.get("total_count"))) {
            this.total_count = (String) mshopDockEsbPMSXXXXXXXX01ListRespEntityMap.get("total_count");
        }

        // 交易金额
        if (super.isNotEmpty(mshopDockEsbPMSXXXXXXXX01ListRespEntityMap.get("balance"))) {
            this.balance = (String) mshopDockEsbPMSXXXXXXXX01ListRespEntityMap.get("balance");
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
        if (super.isNotEmpty(this.prod_code) && this.prod_code.length() > 16) {
            super.setMessage("该请求参数prod_code:[" + this.prod_code + "]超过规定最大长度（16位）！");
            return false;
        }
        if (super.isNotEmpty(this.prod_name) && this.prod_name.length() > 64) {
            super.setMessage("该请求参数prod_name:[" + this.prod_name + "]超过规定最大长度（64位）！");
            return false;
        }
        if (super.isNotEmpty(this.cust_manager) && this.cust_manager.length() > 6) {
            super.setMessage("该请求参数cust_manager:[" + this.cust_manager + "]超过规定最大长度（6位）！");
            return false;
        }
        if (super.isNotEmpty(this.prod_belong_org) && this.prod_belong_org.length() > 12) {
            super.setMessage("该请求参数prod_belong_org:[" + this.prod_belong_org + "]超过规定最大长度（12位）！");
            return false;
        }
        if (super.isNotEmpty(this.total_count) && this.total_count.length() > 22) {
            super.setMessage("该请求参数total_count:[" + this.total_count + "]超过规定最大长度（22位）！");
            return false;
        }
        if (super.isNotEmpty(this.balance) && this.balance.length() > 22) {
            super.setMessage("该请求参数balance:[" + this.balance + "]超过规定最大长度（22位）！");
            return false;
        }
		return true;
	}

}
