package com.cn.lnrcc.mshop.dock.esb.entity.pms;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import com.cn.lnrcc.framework.entity.BaseEntity;

/**
 * @金信微金融--对接服务层--ESB代理--产品营销平台--客户活动信息查询--客户活动收益历史查询--循环体--应答--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-C023001701-客户活动收益历史查询V1.2.xlsx
 */
public class MshopDockEsbPMSC023001701ListRespEntity extends BaseEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 活动编号 */
    private String mark_no = null;

    /** 收益发放日期 */
    private String income_expire_date = null;

    /** 活动收益 */
    private String mark_income = null;

    /** 营销产品代码 */
    private String prod_code = null;

    /** 产品名称 */
    private String prod_name = null;

    /** 所属机构 */
    private String branch = null;

    /** 参与渠道 */
    private String trans_channel = null;

    /** 活动名称 */
    private String activitypl_name = null;

	/**
	 * @return 活动编号
	 */
	public String getMark_no() {
		return this.mark_no;
	}

	/**
	 * @param 活动编号
	 */
	public void setMark_no(String mark_no) {
		this.mark_no = mark_no;
	}

	/**
	 * @return 收益发放日期
	 */
	public String getIncome_expire_date() {
		return this.income_expire_date;
	}

	/**
	 * @param 收益发放日期
	 */
	public void setIncome_expire_date(String income_expire_date) {
		this.income_expire_date = income_expire_date;
	}

	/**
	 * @return 活动收益
	 */
	public String getMark_income() {
		return this.mark_income;
	}

	/**
	 * @param 活动收益
	 */
	public void setMark_income(String mark_income) {
		this.mark_income = mark_income;
	}

	/**
	 * @return 营销产品代码
	 */
	public String getProd_code() {
		return this.prod_code;
	}

	/**
	 * @param 营销产品代码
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
	 * @return 所属机构
	 */
	public String getBranch() {
		return this.branch;
	}

	/**
	 * @param 所属机构
	 */
	public void setBranch(String branch) {
		this.branch = branch;
	}

	/**
	 * @return 参与渠道
	 */
	public String getTrans_channel() {
		return this.trans_channel;
	}

	/**
	 * @param 参与渠道
	 */
	public void setTrans_channel(String trans_channel) {
		this.trans_channel = trans_channel;
	}

	/**
	 * @return 活动名称
	 */
	public String getActivitypl_name() {
		return this.activitypl_name;
	}

	/**
	 * @param 活动名称
	 */
	public void setActivitypl_name(String activitypl_name) {
		this.activitypl_name = activitypl_name;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbPMSC023001701ListRespEntityMap() {

		Map<String, Object> mshopDockEsbPMSC023001701ListRespEntityMap = new HashMap<String, Object>();
        // 活动编号
        if (super.isNotEmpty(this.mark_no)) {
            mshopDockEsbPMSC023001701ListRespEntityMap.put("mark_no", this.mark_no);
        }
        // 收益发放日期
        if (super.isNotEmpty(this.income_expire_date)) {
            mshopDockEsbPMSC023001701ListRespEntityMap.put("income_expire_date", this.income_expire_date);
        }
        // 活动收益
        if (super.isNotEmpty(this.mark_income)) {
            mshopDockEsbPMSC023001701ListRespEntityMap.put("mark_income", this.mark_income);
        }
        // 营销产品代码
        if (super.isNotEmpty(this.prod_code)) {
            mshopDockEsbPMSC023001701ListRespEntityMap.put("prod_code", this.prod_code);
        }
        // 产品名称
        if (super.isNotEmpty(this.prod_name)) {
            mshopDockEsbPMSC023001701ListRespEntityMap.put("prod_name", this.prod_name);
        }
        // 所属机构
        if (super.isNotEmpty(this.branch)) {
            mshopDockEsbPMSC023001701ListRespEntityMap.put("branch", this.branch);
        }
        // 参与渠道
        if (super.isNotEmpty(this.trans_channel)) {
            mshopDockEsbPMSC023001701ListRespEntityMap.put("trans_channel", this.trans_channel);
        }
        // 活动名称
        if (super.isNotEmpty(this.activitypl_name)) {
            mshopDockEsbPMSC023001701ListRespEntityMap.put("activitypl_name", this.activitypl_name);
        }
		return mshopDockEsbPMSC023001701ListRespEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbPMSC023001701ListRespEntityMap(Map<String, Object> mshopDockEsbPMSC023001701ListRespEntityMap) {

        // 活动编号
        if (super.isNotEmpty(mshopDockEsbPMSC023001701ListRespEntityMap.get("mark_no"))) {
            this.mark_no = (String) mshopDockEsbPMSC023001701ListRespEntityMap.get("mark_no");
        }

        // 收益发放日期
        if (super.isNotEmpty(mshopDockEsbPMSC023001701ListRespEntityMap.get("income_expire_date"))) {
            this.income_expire_date = (String) mshopDockEsbPMSC023001701ListRespEntityMap.get("income_expire_date");
        }

        // 活动收益
        if (super.isNotEmpty(mshopDockEsbPMSC023001701ListRespEntityMap.get("mark_income"))) {
            this.mark_income = (String) mshopDockEsbPMSC023001701ListRespEntityMap.get("mark_income");
        }

        // 营销产品代码
        if (super.isNotEmpty(mshopDockEsbPMSC023001701ListRespEntityMap.get("prod_code"))) {
            this.prod_code = (String) mshopDockEsbPMSC023001701ListRespEntityMap.get("prod_code");
        }

        // 产品名称
        if (super.isNotEmpty(mshopDockEsbPMSC023001701ListRespEntityMap.get("prod_name"))) {
            this.prod_name = (String) mshopDockEsbPMSC023001701ListRespEntityMap.get("prod_name");
        }

        // 所属机构
        if (super.isNotEmpty(mshopDockEsbPMSC023001701ListRespEntityMap.get("branch"))) {
            this.branch = (String) mshopDockEsbPMSC023001701ListRespEntityMap.get("branch");
        }

        // 参与渠道
        if (super.isNotEmpty(mshopDockEsbPMSC023001701ListRespEntityMap.get("trans_channel"))) {
            this.trans_channel = (String) mshopDockEsbPMSC023001701ListRespEntityMap.get("trans_channel");
        }

        // 活动名称
        if (super.isNotEmpty(mshopDockEsbPMSC023001701ListRespEntityMap.get("activitypl_name"))) {
            this.activitypl_name = (String) mshopDockEsbPMSC023001701ListRespEntityMap.get("activitypl_name");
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
        if (super.isNotEmpty(this.mark_no) && this.mark_no.length() > 12) {
            super.setMessage("该请求参数mark_no:[" + this.mark_no + "]超过规定最大长度（12位）！");
            return false;
        }
        if (super.isNotEmpty(this.income_expire_date) && this.income_expire_date.length() > 8) {
            super.setMessage("该请求参数income_expire_date:[" + this.income_expire_date + "]超过规定最大长度（8位）！");
            return false;
        }
        if (super.isNotEmpty(this.mark_income) && this.mark_income.length() > 18) {
            super.setMessage("该请求参数mark_income:[" + this.mark_income + "]超过规定最大长度（18位）！");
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
        if (super.isNotEmpty(this.branch) && this.branch.length() > 8) {
            super.setMessage("该请求参数branch:[" + this.branch + "]超过规定最大长度（8位）！");
            return false;
        }
        if (super.isNotEmpty(this.trans_channel) && this.trans_channel.length() > 8) {
            super.setMessage("该请求参数trans_channel:[" + this.trans_channel + "]超过规定最大长度（8位）！");
            return false;
        }
        if (super.isNotEmpty(this.activitypl_name) && this.activitypl_name.length() > 64) {
            super.setMessage("该请求参数activitypl_name:[" + this.activitypl_name + "]超过规定最大长度（64位）！");
            return false;
        }
		return true;
	}

}
