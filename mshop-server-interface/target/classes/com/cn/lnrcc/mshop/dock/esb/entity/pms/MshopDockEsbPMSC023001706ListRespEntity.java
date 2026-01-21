package com.cn.lnrcc.mshop.dock.esb.entity.pms;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import com.cn.lnrcc.framework.entity.BaseEntity;

/**
 * @金信微金融--对接服务层--ESB代理--产品营销平台--客户活动信息查询--客户持仓查询(列表)--循环体--应答--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-C023001706-客户持仓查询(列表)V1.2.xlsx
 */
public class MshopDockEsbPMSC023001706ListRespEntity extends BaseEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 定期账户 */
    private String term_acct_no = null;

    /** 子账户序号 */
    private String term_acct_serno = null;

    /** 产品号 */
    private String prod_code = null;

    /** 产品名称 */
    private String prod_name = null;

    /** 余额 */
    private String balance = null;

    /** 开户日期 */
    private String open_date = null;

    /** 到期日 */
    private String expire_date = null;

    /** 利率 */
    private String rate = null;

    /** 开户网点 */
    private String open_org_no = null;

	/**
	 * @return 定期账户
	 */
	public String getTerm_acct_no() {
		return this.term_acct_no;
	}

	/**
	 * @param 定期账户
	 */
	public void setTerm_acct_no(String term_acct_no) {
		this.term_acct_no = term_acct_no;
	}

	/**
	 * @return 子账户序号
	 */
	public String getTerm_acct_serno() {
		return this.term_acct_serno;
	}

	/**
	 * @param 子账户序号
	 */
	public void setTerm_acct_serno(String term_acct_serno) {
		this.term_acct_serno = term_acct_serno;
	}

	/**
	 * @return 产品号
	 */
	public String getProd_code() {
		return this.prod_code;
	}

	/**
	 * @param 产品号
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
	 * @return 余额
	 */
	public String getBalance() {
		return this.balance;
	}

	/**
	 * @param 余额
	 */
	public void setBalance(String balance) {
		this.balance = balance;
	}

	/**
	 * @return 开户日期
	 */
	public String getOpen_date() {
		return this.open_date;
	}

	/**
	 * @param 开户日期
	 */
	public void setOpen_date(String open_date) {
		this.open_date = open_date;
	}

	/**
	 * @return 到期日
	 */
	public String getExpire_date() {
		return this.expire_date;
	}

	/**
	 * @param 到期日
	 */
	public void setExpire_date(String expire_date) {
		this.expire_date = expire_date;
	}

	/**
	 * @return 利率
	 */
	public String getRate() {
		return this.rate;
	}

	/**
	 * @param 利率
	 */
	public void setRate(String rate) {
		this.rate = rate;
	}

	/**
	 * @return 开户网点
	 */
	public String getOpen_org_no() {
		return this.open_org_no;
	}

	/**
	 * @param 开户网点
	 */
	public void setOpen_org_no(String open_org_no) {
		this.open_org_no = open_org_no;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbPMSC023001706ListRespEntityMap() {

		Map<String, Object> mshopDockEsbPMSC023001706ListRespEntityMap = new HashMap<String, Object>();
        // 定期账户
        if (super.isNotEmpty(this.term_acct_no)) {
            mshopDockEsbPMSC023001706ListRespEntityMap.put("term_acct_no", this.term_acct_no);
        }
        // 子账户序号
        if (super.isNotEmpty(this.term_acct_serno)) {
            mshopDockEsbPMSC023001706ListRespEntityMap.put("term_acct_serno", this.term_acct_serno);
        }
        // 产品号
        if (super.isNotEmpty(this.prod_code)) {
            mshopDockEsbPMSC023001706ListRespEntityMap.put("prod_code", this.prod_code);
        }
        // 产品名称
        if (super.isNotEmpty(this.prod_name)) {
            mshopDockEsbPMSC023001706ListRespEntityMap.put("prod_name", this.prod_name);
        }
        // 余额
        if (super.isNotEmpty(this.balance)) {
            mshopDockEsbPMSC023001706ListRespEntityMap.put("balance", this.balance);
        }
        // 开户日期
        if (super.isNotEmpty(this.open_date)) {
            mshopDockEsbPMSC023001706ListRespEntityMap.put("open_date", this.open_date);
        }
        // 到期日
        if (super.isNotEmpty(this.expire_date)) {
            mshopDockEsbPMSC023001706ListRespEntityMap.put("expire_date", this.expire_date);
        }
        // 利率
        if (super.isNotEmpty(this.rate)) {
            mshopDockEsbPMSC023001706ListRespEntityMap.put("rate", this.rate);
        }
        // 开户网点
        if (super.isNotEmpty(this.open_org_no)) {
            mshopDockEsbPMSC023001706ListRespEntityMap.put("open_org_no", this.open_org_no);
        }
		return mshopDockEsbPMSC023001706ListRespEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbPMSC023001706ListRespEntityMap(Map<String, Object> mshopDockEsbPMSC023001706ListRespEntityMap) {

        // 定期账户
        if (super.isNotEmpty(mshopDockEsbPMSC023001706ListRespEntityMap.get("term_acct_no"))) {
            this.term_acct_no = (String) mshopDockEsbPMSC023001706ListRespEntityMap.get("term_acct_no");
        }

        // 子账户序号
        if (super.isNotEmpty(mshopDockEsbPMSC023001706ListRespEntityMap.get("term_acct_serno"))) {
            this.term_acct_serno = (String) mshopDockEsbPMSC023001706ListRespEntityMap.get("term_acct_serno");
        }

        // 产品号
        if (super.isNotEmpty(mshopDockEsbPMSC023001706ListRespEntityMap.get("prod_code"))) {
            this.prod_code = (String) mshopDockEsbPMSC023001706ListRespEntityMap.get("prod_code");
        }

        // 产品名称
        if (super.isNotEmpty(mshopDockEsbPMSC023001706ListRespEntityMap.get("prod_name"))) {
            this.prod_name = (String) mshopDockEsbPMSC023001706ListRespEntityMap.get("prod_name");
        }

        // 余额
        if (super.isNotEmpty(mshopDockEsbPMSC023001706ListRespEntityMap.get("balance"))) {
            this.balance = (String) mshopDockEsbPMSC023001706ListRespEntityMap.get("balance");
        }

        // 开户日期
        if (super.isNotEmpty(mshopDockEsbPMSC023001706ListRespEntityMap.get("open_date"))) {
            this.open_date = (String) mshopDockEsbPMSC023001706ListRespEntityMap.get("open_date");
        }

        // 到期日
        if (super.isNotEmpty(mshopDockEsbPMSC023001706ListRespEntityMap.get("expire_date"))) {
            this.expire_date = (String) mshopDockEsbPMSC023001706ListRespEntityMap.get("expire_date");
        }

        // 利率
        if (super.isNotEmpty(mshopDockEsbPMSC023001706ListRespEntityMap.get("rate"))) {
            this.rate = (String) mshopDockEsbPMSC023001706ListRespEntityMap.get("rate");
        }

        // 开户网点
        if (super.isNotEmpty(mshopDockEsbPMSC023001706ListRespEntityMap.get("open_org_no"))) {
            this.open_org_no = (String) mshopDockEsbPMSC023001706ListRespEntityMap.get("open_org_no");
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
        if (super.isNotEmpty(this.term_acct_no) && this.term_acct_no.length() > 32) {
            super.setMessage("该请求参数term_acct_no:[" + this.term_acct_no + "]超过规定最大长度（32位）！");
            return false;
        }
        if (super.isNotEmpty(this.term_acct_serno) && this.term_acct_serno.length() > 8) {
            super.setMessage("该请求参数term_acct_serno:[" + this.term_acct_serno + "]超过规定最大长度（8位）！");
            return false;
        }
        if (super.isNotEmpty(this.prod_code) && this.prod_code.length() > 16) {
            super.setMessage("该请求参数prod_code:[" + this.prod_code + "]超过规定最大长度（16位）！");
            return false;
        }
        if (super.isNotEmpty(this.prod_name) && this.prod_name.length() > 64) {
            super.setMessage("该请求参数prod_name:[" + this.prod_name + "]超过规定最大长度（64位）！");
            return false;
        }
        if (super.isNotEmpty(this.balance) && this.balance.length() > 18) {
            super.setMessage("该请求参数balance:[" + this.balance + "]超过规定最大长度（18位）！");
            return false;
        }
        if (super.isNotEmpty(this.open_date) && this.open_date.length() > 8) {
            super.setMessage("该请求参数open_date:[" + this.open_date + "]超过规定最大长度（8位）！");
            return false;
        }
        if (super.isNotEmpty(this.expire_date) && this.expire_date.length() > 8) {
            super.setMessage("该请求参数expire_date:[" + this.expire_date + "]超过规定最大长度（8位）！");
            return false;
        }
        if (super.isNotEmpty(this.rate) && this.rate.length() > 18) {
            super.setMessage("该请求参数rate:[" + this.rate + "]超过规定最大长度（18位）！");
            return false;
        }
        if (super.isNotEmpty(this.open_org_no) && this.open_org_no.length() > 12) {
            super.setMessage("该请求参数open_org_no:[" + this.open_org_no + "]超过规定最大长度（12位）！");
            return false;
        }
		return true;
	}

}
