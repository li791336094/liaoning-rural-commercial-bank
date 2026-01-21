package com.cn.lnrcc.mshop.dock.esb.entity.pms;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import com.cn.lnrcc.framework.entity.BaseEntity;

/**
 * @金信微金融--对接服务层--ESB代理--产品营销平台--产品列表查询--营销平台产品列表查询--循环体--应答--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-P103000901-营销平台产品列表查询V1.9.xlsx
 */
public class MshopDockEsbPMSP103000901ListRespEntity extends BaseEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 产品代码 */
    private String prod_code = null;

    /** 产品名称 */
    private String prod_name = null;

    /** 起存金额 */
    private String begin_amt = null;

    /** 所属机构 */
    private String belong_branch = null;

    /** 存期 */
    private String inc_due = null;

    /** 最高利率 */
    private String rate = null;

    /** 活动类型集合 */
    private String mark_type_list = null;

    /** 营销产品类型 */
    private String prod_kind = null;

    /** 是否白名单产品 */
    private String is_white_prod = null;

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
	 * @return 起存金额
	 */
	public String getBegin_amt() {
		return this.begin_amt;
	}

	/**
	 * @param 起存金额
	 */
	public void setBegin_amt(String begin_amt) {
		this.begin_amt = begin_amt;
	}

	/**
	 * @return 所属机构
	 */
	public String getBelong_branch() {
		return this.belong_branch;
	}

	/**
	 * @param 所属机构
	 */
	public void setBelong_branch(String belong_branch) {
		this.belong_branch = belong_branch;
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
	 * @return 最高利率
	 */
	public String getRate() {
		return this.rate;
	}

	/**
	 * @param 最高利率
	 */
	public void setRate(String rate) {
		this.rate = rate;
	}

	/**
	 * @return 活动类型集合
	 */
	public String getMark_type_list() {
		return this.mark_type_list;
	}

	/**
	 * @param 活动类型集合
	 */
	public void setMark_type_list(String mark_type_list) {
		this.mark_type_list = mark_type_list;
	}

	/**
	 * @return 营销产品类型
	 */
	public String getProd_kind() {
		return this.prod_kind;
	}

	/**
	 * @param 营销产品类型
	 */
	public void setProd_kind(String prod_kind) {
		this.prod_kind = prod_kind;
	}

	/**
	 * @return 是否白名单产品
	 */
	public String getIs_white_prod() {
		return this.is_white_prod;
	}

	/**
	 * @param 是否白名单产品
	 */
	public void setIs_white_prod(String is_white_prod) {
		this.is_white_prod = is_white_prod;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbPMSP103000901ListRespEntityMap() {

		Map<String, Object> mshopDockEsbPMSP103000901ListRespEntityMap = new HashMap<String, Object>();
        // 产品代码
        if (super.isNotEmpty(this.prod_code)) {
            mshopDockEsbPMSP103000901ListRespEntityMap.put("prod_code", this.prod_code);
        }
        // 产品名称
        if (super.isNotEmpty(this.prod_name)) {
            mshopDockEsbPMSP103000901ListRespEntityMap.put("prod_name", this.prod_name);
        }
        // 起存金额
        if (super.isNotEmpty(this.begin_amt)) {
            mshopDockEsbPMSP103000901ListRespEntityMap.put("begin_amt", this.begin_amt);
        }
        // 所属机构
        if (super.isNotEmpty(this.belong_branch)) {
            mshopDockEsbPMSP103000901ListRespEntityMap.put("belong_branch", this.belong_branch);
        }
        // 存期
        if (super.isNotEmpty(this.inc_due)) {
            mshopDockEsbPMSP103000901ListRespEntityMap.put("inc_due", this.inc_due);
        }
        // 最高利率
        if (super.isNotEmpty(this.rate)) {
            mshopDockEsbPMSP103000901ListRespEntityMap.put("rate", this.rate);
        }
        // 活动类型集合
        if (super.isNotEmpty(this.mark_type_list)) {
            mshopDockEsbPMSP103000901ListRespEntityMap.put("mark_type_list", this.mark_type_list);
        }
        // 营销产品类型
        if (super.isNotEmpty(this.prod_kind)) {
            mshopDockEsbPMSP103000901ListRespEntityMap.put("prod_kind", this.prod_kind);
        }
        // 是否白名单产品
        if (super.isNotEmpty(this.is_white_prod)) {
            mshopDockEsbPMSP103000901ListRespEntityMap.put("is_white_prod", this.is_white_prod);
        }
		return mshopDockEsbPMSP103000901ListRespEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbPMSP103000901ListRespEntityMap(Map<String, Object> mshopDockEsbPMSP103000901ListRespEntityMap) {

        // 产品代码
        if (super.isNotEmpty(mshopDockEsbPMSP103000901ListRespEntityMap.get("prod_code"))) {
            this.prod_code = (String) mshopDockEsbPMSP103000901ListRespEntityMap.get("prod_code");
        }

        // 产品名称
        if (super.isNotEmpty(mshopDockEsbPMSP103000901ListRespEntityMap.get("prod_name"))) {
            this.prod_name = (String) mshopDockEsbPMSP103000901ListRespEntityMap.get("prod_name");
        }

        // 起存金额
        if (super.isNotEmpty(mshopDockEsbPMSP103000901ListRespEntityMap.get("begin_amt"))) {
            this.begin_amt = (String) mshopDockEsbPMSP103000901ListRespEntityMap.get("begin_amt");
        }

        // 所属机构
        if (super.isNotEmpty(mshopDockEsbPMSP103000901ListRespEntityMap.get("belong_branch"))) {
            this.belong_branch = (String) mshopDockEsbPMSP103000901ListRespEntityMap.get("belong_branch");
        }

        // 存期
        if (super.isNotEmpty(mshopDockEsbPMSP103000901ListRespEntityMap.get("inc_due"))) {
            this.inc_due = (String) mshopDockEsbPMSP103000901ListRespEntityMap.get("inc_due");
        }

        // 最高利率
        if (super.isNotEmpty(mshopDockEsbPMSP103000901ListRespEntityMap.get("rate"))) {
            this.rate = (String) mshopDockEsbPMSP103000901ListRespEntityMap.get("rate");
        }

        // 活动类型集合
        if (super.isNotEmpty(mshopDockEsbPMSP103000901ListRespEntityMap.get("mark_type_list"))) {
            this.mark_type_list = (String) mshopDockEsbPMSP103000901ListRespEntityMap.get("mark_type_list");
        }

        // 营销产品类型
        if (super.isNotEmpty(mshopDockEsbPMSP103000901ListRespEntityMap.get("prod_kind"))) {
            this.prod_kind = (String) mshopDockEsbPMSP103000901ListRespEntityMap.get("prod_kind");
        }

        // 是否白名单产品
        if (super.isNotEmpty(mshopDockEsbPMSP103000901ListRespEntityMap.get("is_white_prod"))) {
            this.is_white_prod = (String) mshopDockEsbPMSP103000901ListRespEntityMap.get("is_white_prod");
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
        if (super.isNotEmpty(this.begin_amt) && this.begin_amt.length() > 18) {
            super.setMessage("该请求参数begin_amt:[" + this.begin_amt + "]超过规定最大长度（18位）！");
            return false;
        }
        if (super.isNotEmpty(this.belong_branch) && this.belong_branch.length() > 12) {
            super.setMessage("该请求参数belong_branch:[" + this.belong_branch + "]超过规定最大长度（12位）！");
            return false;
        }
        if (super.isNotEmpty(this.inc_due) && this.inc_due.length() > 4) {
            super.setMessage("该请求参数inc_due:[" + this.inc_due + "]超过规定最大长度（4位）！");
            return false;
        }
        if (super.isNotEmpty(this.rate) && this.rate.length() > 18) {
            super.setMessage("该请求参数rate:[" + this.rate + "]超过规定最大长度（18位）！");
            return false;
        }
        if (super.isNotEmpty(this.mark_type_list) && this.mark_type_list.length() > 64) {
            super.setMessage("该请求参数mark_type_list:[" + this.mark_type_list + "]超过规定最大长度（64位）！");
            return false;
        }
        if (super.isNotEmpty(this.prod_kind) && this.prod_kind.length() > 1) {
            super.setMessage("该请求参数prod_kind:[" + this.prod_kind + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.is_white_prod) && this.is_white_prod.length() > 1) {
            super.setMessage("该请求参数is_white_prod:[" + this.is_white_prod + "]超过规定最大长度（1位）！");
            return false;
        }
		return true;
	}

}
