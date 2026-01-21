package com.cn.lnrcc.mshop.dock.esb.entity.pms;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/**
 * @金信微金融--对接服务层--ESB代理--产品营销平台--客户活动信息查询--客户持仓明细查询--应答--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-C023001704-客户持仓明细查询V1.3.xlsx
 */
public class MshopDockEsbPMSC023001704RespEntity extends MshopDockEsbPMSCommonRespEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 定期账户账号 */
    private String term_acct_no = null;

    /** 定期账户序号 */
    private String term_acct_serno = null;

    /** 产品代码 */
    private String prod_code = null;

    /** 产品名称 */
    private String prod_name = null;

    /** 账户余额 */
    private String balance = null;

    /** 开户日期 */
    private String open_date = null;

    /** 到期日 */
    private String expire_date = null;

    /** 账户利率 */
    private String rate = null;

    /** 存期 */
    private String inc_due = null;

    /** 当前利息收益 */
    private String cur_interest = null;

    /** 当前营销收益 */
    private String cur_mark = null;

    /** 预计到期利息收益 */
    private String all_interest = null;

    /** 预计到期营销收益 */
    private String all_mark = null;

    /** 持有天数 */
    private String open_days = null;

    /** 分享码 */
    private String share_code = null;

    /** 团购码 */
    private String group_code = null;

	/**
	 * @return 定期账户账号
	 */
	public String getTerm_acct_no() {
		return this.term_acct_no;
	}

	/**
	 * @param 定期账户账号
	 */
	public void setTerm_acct_no(String term_acct_no) {
		this.term_acct_no = term_acct_no;
	}

	/**
	 * @return 定期账户序号
	 */
	public String getTerm_acct_serno() {
		return this.term_acct_serno;
	}

	/**
	 * @param 定期账户序号
	 */
	public void setTerm_acct_serno(String term_acct_serno) {
		this.term_acct_serno = term_acct_serno;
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
	 * @return 账户余额
	 */
	public String getBalance() {
		return this.balance;
	}

	/**
	 * @param 账户余额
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
	 * @return 账户利率
	 */
	public String getRate() {
		return this.rate;
	}

	/**
	 * @param 账户利率
	 */
	public void setRate(String rate) {
		this.rate = rate;
	}

	/**
	 * @return 存期
	 */
	public String getInc_due() {
		return this.inc_due;
	}

	/**
	 * @param 存期
	 */
	public void setInc_due(String inc_due) {
		this.inc_due = inc_due;
	}

	/**
	 * @return 当前利息收益
	 */
	public String getCur_interest() {
		return this.cur_interest;
	}

	/**
	 * @param 当前利息收益
	 */
	public void setCur_interest(String cur_interest) {
		this.cur_interest = cur_interest;
	}

	/**
	 * @return 当前营销收益
	 */
	public String getCur_mark() {
		return this.cur_mark;
	}

	/**
	 * @param 当前营销收益
	 */
	public void setCur_mark(String cur_mark) {
		this.cur_mark = cur_mark;
	}

	/**
	 * @return 预计到期利息收益
	 */
	public String getAll_interest() {
		return this.all_interest;
	}

	/**
	 * @param 预计到期利息收益
	 */
	public void setAll_interest(String all_interest) {
		this.all_interest = all_interest;
	}

	/**
	 * @return 预计到期营销收益
	 */
	public String getAll_mark() {
		return this.all_mark;
	}

	/**
	 * @param 预计到期营销收益
	 */
	public void setAll_mark(String all_mark) {
		this.all_mark = all_mark;
	}

	/**
	 * @return 持有天数
	 */
	public String getOpen_days() {
		return this.open_days;
	}

	/**
	 * @param 持有天数
	 */
	public void setOpen_days(String open_days) {
		this.open_days = open_days;
	}

	/**
	 * @return 分享码
	 */
	public String getShare_code() {
		return this.share_code;
	}

	/**
	 * @param 分享码
	 */
	public void setShare_code(String share_code) {
		this.share_code = share_code;
	}

	/**
	 * @return 团购码
	 */
	public String getGroup_code() {
		return this.group_code;
	}

	/**
	 * @param 团购码
	 */
	public void setGroup_code(String group_code) {
		this.group_code = group_code;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbPMSC023001704RespEntityMap() {

		Map<String, Object> mshopDockEsbPMSC023001704RespEntityMap = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbPMSC023001704RespEntityMapBody = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbPMSC023001704RespEntityMapAppHead = super.getMshopDockEsbPMSCommonRespEntityMap();
        if (mshopDockEsbPMSC023001704RespEntityMapAppHead != null
        		&& !mshopDockEsbPMSC023001704RespEntityMapAppHead.isEmpty()
        		&& mshopDockEsbPMSC023001704RespEntityMapAppHead.size() > 0) {
            mshopDockEsbPMSC023001704RespEntityMapBody.put("AppHead", mshopDockEsbPMSC023001704RespEntityMapAppHead);
        }
        // 定期账户账号
        if (super.isNotEmpty(this.term_acct_no)) {
            mshopDockEsbPMSC023001704RespEntityMapBody.put("term_acct_no", this.term_acct_no);
        }
        // 定期账户序号
        if (super.isNotEmpty(this.term_acct_serno)) {
            mshopDockEsbPMSC023001704RespEntityMapBody.put("term_acct_serno", this.term_acct_serno);
        }
        // 产品代码
        if (super.isNotEmpty(this.prod_code)) {
            mshopDockEsbPMSC023001704RespEntityMapBody.put("prod_code", this.prod_code);
        }
        // 产品名称
        if (super.isNotEmpty(this.prod_name)) {
            mshopDockEsbPMSC023001704RespEntityMapBody.put("prod_name", this.prod_name);
        }
        // 账户余额
        if (super.isNotEmpty(this.balance)) {
            mshopDockEsbPMSC023001704RespEntityMapBody.put("balance", this.balance);
        }
        // 开户日期
        if (super.isNotEmpty(this.open_date)) {
            mshopDockEsbPMSC023001704RespEntityMapBody.put("open_date", this.open_date);
        }
        // 到期日
        if (super.isNotEmpty(this.expire_date)) {
            mshopDockEsbPMSC023001704RespEntityMapBody.put("expire_date", this.expire_date);
        }
        // 账户利率
        if (super.isNotEmpty(this.rate)) {
            mshopDockEsbPMSC023001704RespEntityMapBody.put("rate", this.rate);
        }
        // 存期
        if (super.isNotEmpty(this.inc_due)) {
            mshopDockEsbPMSC023001704RespEntityMapBody.put("inc_due", this.inc_due);
        }
        // 当前利息收益
        if (super.isNotEmpty(this.cur_interest)) {
            mshopDockEsbPMSC023001704RespEntityMapBody.put("cur_interest", this.cur_interest);
        }
        // 当前营销收益
        if (super.isNotEmpty(this.cur_mark)) {
            mshopDockEsbPMSC023001704RespEntityMapBody.put("cur_mark", this.cur_mark);
        }
        // 预计到期利息收益
        if (super.isNotEmpty(this.all_interest)) {
            mshopDockEsbPMSC023001704RespEntityMapBody.put("all_interest", this.all_interest);
        }
        // 预计到期营销收益
        if (super.isNotEmpty(this.all_mark)) {
            mshopDockEsbPMSC023001704RespEntityMapBody.put("all_mark", this.all_mark);
        }
        // 持有天数
        if (super.isNotEmpty(this.open_days)) {
            mshopDockEsbPMSC023001704RespEntityMapBody.put("open_days", this.open_days);
        }
        // 分享码
        if (super.isNotEmpty(this.share_code)) {
            mshopDockEsbPMSC023001704RespEntityMapBody.put("share_code", this.share_code);
        }
        // 团购码
        if (super.isNotEmpty(this.group_code)) {
            mshopDockEsbPMSC023001704RespEntityMapBody.put("group_code", this.group_code);
        }
        mshopDockEsbPMSC023001704RespEntityMap.put("Head", super.getMshopDockEsbCommonEntityMap());
        mshopDockEsbPMSC023001704RespEntityMap.put("Body", mshopDockEsbPMSC023001704RespEntityMapBody);
		return mshopDockEsbPMSC023001704RespEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbPMSC023001704RespEntityMap(Map<String, Object> mshopDockEsbPMSC023001704RespEntityMap) {

        Map<String, Object> mshopDockEsbPMSC023001704RespEntityMapHead = (Map<String, Object>) mshopDockEsbPMSC023001704RespEntityMap.get("Head");
        Map<String, Object> mshopDockEsbPMSC023001704RespEntityMapBody = (Map<String, Object>) mshopDockEsbPMSC023001704RespEntityMap.get("Body");
        if (mshopDockEsbPMSC023001704RespEntityMapHead != null
        		&& !mshopDockEsbPMSC023001704RespEntityMapHead.isEmpty()
        		&& mshopDockEsbPMSC023001704RespEntityMapHead.size() > 0) {
            super.setMshopDockEsbCommonEntityMap(mshopDockEsbPMSC023001704RespEntityMapHead);
        }
        if (mshopDockEsbPMSC023001704RespEntityMapBody == null
        		|| mshopDockEsbPMSC023001704RespEntityMapBody.isEmpty()
        		|| mshopDockEsbPMSC023001704RespEntityMapBody.size() == 0) {
            return;
        }
        Map<String, Object> mshopDockEsbPMSC023001704RespEntityMapAppHead = (Map<String, Object>) mshopDockEsbPMSC023001704RespEntityMapBody.get("AppHead");
        if (mshopDockEsbPMSC023001704RespEntityMapAppHead != null
        		&& !mshopDockEsbPMSC023001704RespEntityMapAppHead.isEmpty()
        		&& mshopDockEsbPMSC023001704RespEntityMapAppHead.size() > 0) {
            super.setMshopDockEsbPMSCommonRespEntityMap(mshopDockEsbPMSC023001704RespEntityMapAppHead);
        }
        // 定期账户账号
        if (super.isNotEmpty(mshopDockEsbPMSC023001704RespEntityMapBody.get("term_acct_no"))) {
            this.term_acct_no = (String) mshopDockEsbPMSC023001704RespEntityMapBody.get("term_acct_no");
        }

        // 定期账户序号
        if (super.isNotEmpty(mshopDockEsbPMSC023001704RespEntityMapBody.get("term_acct_serno"))) {
            this.term_acct_serno = (String) mshopDockEsbPMSC023001704RespEntityMapBody.get("term_acct_serno");
        }

        // 产品代码
        if (super.isNotEmpty(mshopDockEsbPMSC023001704RespEntityMapBody.get("prod_code"))) {
            this.prod_code = (String) mshopDockEsbPMSC023001704RespEntityMapBody.get("prod_code");
        }

        // 产品名称
        if (super.isNotEmpty(mshopDockEsbPMSC023001704RespEntityMapBody.get("prod_name"))) {
            this.prod_name = (String) mshopDockEsbPMSC023001704RespEntityMapBody.get("prod_name");
        }

        // 账户余额
        if (super.isNotEmpty(mshopDockEsbPMSC023001704RespEntityMapBody.get("balance"))) {
            this.balance = (String) mshopDockEsbPMSC023001704RespEntityMapBody.get("balance");
        }

        // 开户日期
        if (super.isNotEmpty(mshopDockEsbPMSC023001704RespEntityMapBody.get("open_date"))) {
            this.open_date = (String) mshopDockEsbPMSC023001704RespEntityMapBody.get("open_date");
        }

        // 到期日
        if (super.isNotEmpty(mshopDockEsbPMSC023001704RespEntityMapBody.get("expire_date"))) {
            this.expire_date = (String) mshopDockEsbPMSC023001704RespEntityMapBody.get("expire_date");
        }

        // 账户利率
        if (super.isNotEmpty(mshopDockEsbPMSC023001704RespEntityMapBody.get("rate"))) {
            this.rate = (String) mshopDockEsbPMSC023001704RespEntityMapBody.get("rate");
        }

        // 存期
        if (super.isNotEmpty(mshopDockEsbPMSC023001704RespEntityMapBody.get("inc_due"))) {
            this.inc_due = (String) mshopDockEsbPMSC023001704RespEntityMapBody.get("inc_due");
        }

        // 当前利息收益
        if (super.isNotEmpty(mshopDockEsbPMSC023001704RespEntityMapBody.get("cur_interest"))) {
            this.cur_interest = (String) mshopDockEsbPMSC023001704RespEntityMapBody.get("cur_interest");
        }

        // 当前营销收益
        if (super.isNotEmpty(mshopDockEsbPMSC023001704RespEntityMapBody.get("cur_mark"))) {
            this.cur_mark = (String) mshopDockEsbPMSC023001704RespEntityMapBody.get("cur_mark");
        }

        // 预计到期利息收益
        if (super.isNotEmpty(mshopDockEsbPMSC023001704RespEntityMapBody.get("all_interest"))) {
            this.all_interest = (String) mshopDockEsbPMSC023001704RespEntityMapBody.get("all_interest");
        }

        // 预计到期营销收益
        if (super.isNotEmpty(mshopDockEsbPMSC023001704RespEntityMapBody.get("all_mark"))) {
            this.all_mark = (String) mshopDockEsbPMSC023001704RespEntityMapBody.get("all_mark");
        }

        // 持有天数
        if (super.isNotEmpty(mshopDockEsbPMSC023001704RespEntityMapBody.get("open_days"))) {
            this.open_days = (String) mshopDockEsbPMSC023001704RespEntityMapBody.get("open_days");
        }

        // 分享码
        if (super.isNotEmpty(mshopDockEsbPMSC023001704RespEntityMapBody.get("share_code"))) {
            this.share_code = (String) mshopDockEsbPMSC023001704RespEntityMapBody.get("share_code");
        }

        // 团购码
        if (super.isNotEmpty(mshopDockEsbPMSC023001704RespEntityMapBody.get("group_code"))) {
            this.group_code = (String) mshopDockEsbPMSC023001704RespEntityMapBody.get("group_code");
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
        if (super.isNotEmpty(this.inc_due) && this.inc_due.length() > 4) {
            super.setMessage("该请求参数inc_due:[" + this.inc_due + "]超过规定最大长度（4位）！");
            return false;
        }
        if (super.isNotEmpty(this.cur_interest) && this.cur_interest.length() > 18) {
            super.setMessage("该请求参数cur_interest:[" + this.cur_interest + "]超过规定最大长度（18位）！");
            return false;
        }
        if (super.isNotEmpty(this.cur_mark) && this.cur_mark.length() > 18) {
            super.setMessage("该请求参数cur_mark:[" + this.cur_mark + "]超过规定最大长度（18位）！");
            return false;
        }
        if (super.isNotEmpty(this.all_interest) && this.all_interest.length() > 18) {
            super.setMessage("该请求参数all_interest:[" + this.all_interest + "]超过规定最大长度（18位）！");
            return false;
        }
        if (super.isNotEmpty(this.all_mark) && this.all_mark.length() > 18) {
            super.setMessage("该请求参数all_mark:[" + this.all_mark + "]超过规定最大长度（18位）！");
            return false;
        }
        if (super.isNotEmpty(this.open_days) && this.open_days.length() > 4) {
            super.setMessage("该请求参数open_days:[" + this.open_days + "]超过规定最大长度（4位）！");
            return false;
        }
        if (super.isNotEmpty(this.share_code) && this.share_code.length() > 32) {
            super.setMessage("该请求参数share_code:[" + this.share_code + "]超过规定最大长度（32位）！");
            return false;
        }
        if (super.isNotEmpty(this.group_code) && this.group_code.length() > 32) {
            super.setMessage("该请求参数group_code:[" + this.group_code + "]超过规定最大长度（32位）！");
            return false;
        }
		return true;
	}

}
