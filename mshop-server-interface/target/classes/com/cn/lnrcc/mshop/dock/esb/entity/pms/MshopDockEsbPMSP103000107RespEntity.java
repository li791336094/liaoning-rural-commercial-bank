package com.cn.lnrcc.mshop.dock.esb.entity.pms;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import java.util.ArrayList;
import java.util.List;
import com.cn.lnrcc.mshop.dock.esb.entity.pms.MshopDockEsbPMSP103000107Segm_interest_ruleRespEntity;

/**
 * @金信微金融--对接服务层--ESB代理--产品营销平台--存款产品查询--营销平台产品信息查询--应答--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-P103000107-营销平台产品信息查询V2.0.xlsx
 */
public class MshopDockEsbPMSP103000107RespEntity extends MshopDockEsbPMSCommonRespEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 产品代码 */
    private String prod_code = null;

    /** 产品名称 */
    private String prod_name = null;

    /** 计息规则 */
    private String interest_rule = null;

    /** 产品示例说明 */
    private String prod_exp = null;

    /** 期限 */
    private String inc_due = null;

    /** 存款种类 */
    private String prod_type = null;

    /** 所属机构 */
    private String belong_branch = null;

    /** 利率 */
    private String rate = null;

    /** 起存金额 */
    private String begin_amt = null;

    /** 币种 */
    private String cur = null;

    /** 支取规则 */
    private String draw_rule = null;

    /** 递增减金额 */
    private String step_amt = null;

    /** 营销产品类型 */
    private String prod_kind = null;

    /** 是否能够支取 */
    private String is_can_draw = null;

    /** 是否能够转存 */
    private String is_can_transfer = null;

    /** 默认转存方式 */
    private String default_trans_method = null;

    /** 默认转存周期 */
    private String default_trans_period = null;

    /** 默认付息频率 */
    private String default_interest_frequency = null;

    /** 默认约定存入日期 */
    private String default_deposit_date = null;

    /** 金信微金融--对接服务层--ESB代理--产品营销平台--存款产品查询--营销平台产品信息查询--分段计息规则--应答--实体 */
    private List<MshopDockEsbPMSP103000107Segm_interest_ruleRespEntity> lstMshopDockEsbPMSP103000107Segm_interest_ruleRespEntity = new ArrayList<MshopDockEsbPMSP103000107Segm_interest_ruleRespEntity>();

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
	 * @return 计息规则
	 */
	public String getInterest_rule() {
		return this.interest_rule;
	}

	/**
	 * @param 计息规则
	 */
	public void setInterest_rule(String interest_rule) {
		this.interest_rule = interest_rule;
	}

	/**
	 * @return 产品示例说明
	 */
	public String getProd_exp() {
		return this.prod_exp;
	}

	/**
	 * @param 产品示例说明
	 */
	public void setProd_exp(String prod_exp) {
		this.prod_exp = prod_exp;
	}

	/**
	 * @return 期限
	 */
	public String getInc_due() {
		return this.inc_due;
	}

	/**
	 * @param 期限
	 */
	public void setInc_due(String inc_due) {
		this.inc_due = inc_due;
	}

	/**
	 * @return 存款种类
	 */
	public String getProd_type() {
		return this.prod_type;
	}

	/**
	 * @param 存款种类
	 */
	public void setProd_type(String prod_type) {
		this.prod_type = prod_type;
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
	 * @return 币种
	 */
	public String getCur() {
		return this.cur;
	}

	/**
	 * @param 币种
	 */
	public void setCur(String cur) {
		this.cur = cur;
	}

	/**
	 * @return 支取规则
	 */
	public String getDraw_rule() {
		return this.draw_rule;
	}

	/**
	 * @param 支取规则
	 */
	public void setDraw_rule(String draw_rule) {
		this.draw_rule = draw_rule;
	}

	/**
	 * @return 递增减金额
	 */
	public String getStep_amt() {
		return this.step_amt;
	}

	/**
	 * @param 递增减金额
	 */
	public void setStep_amt(String step_amt) {
		this.step_amt = step_amt;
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
	 * @return 是否能够支取
	 */
	public String getIs_can_draw() {
		return this.is_can_draw;
	}

	/**
	 * @param 是否能够支取
	 */
	public void setIs_can_draw(String is_can_draw) {
		this.is_can_draw = is_can_draw;
	}

	/**
	 * @return 是否能够转存
	 */
	public String getIs_can_transfer() {
		return this.is_can_transfer;
	}

	/**
	 * @param 是否能够转存
	 */
	public void setIs_can_transfer(String is_can_transfer) {
		this.is_can_transfer = is_can_transfer;
	}

	/**
	 * @return 默认转存方式
	 */
	public String getDefault_trans_method() {
		return this.default_trans_method;
	}

	/**
	 * @param 默认转存方式
	 */
	public void setDefault_trans_method(String default_trans_method) {
		this.default_trans_method = default_trans_method;
	}

	/**
	 * @return 默认转存周期
	 */
	public String getDefault_trans_period() {
		return this.default_trans_period;
	}

	/**
	 * @param 默认转存周期
	 */
	public void setDefault_trans_period(String default_trans_period) {
		this.default_trans_period = default_trans_period;
	}

	/**
	 * @return 默认付息频率
	 */
	public String getDefault_interest_frequency() {
		return this.default_interest_frequency;
	}

	/**
	 * @param 默认付息频率
	 */
	public void setDefault_interest_frequency(String default_interest_frequency) {
		this.default_interest_frequency = default_interest_frequency;
	}

	/**
	 * @return 默认约定存入日期
	 */
	public String getDefault_deposit_date() {
		return this.default_deposit_date;
	}

	/**
	 * @param 默认约定存入日期
	 */
	public void setDefault_deposit_date(String default_deposit_date) {
		this.default_deposit_date = default_deposit_date;
	}

	/**
	 * @return 金信微金融--对接服务层--ESB代理--产品营销平台--存款产品查询--营销平台产品信息查询--分段计息规则--应答--实体
	 */
	public List<MshopDockEsbPMSP103000107Segm_interest_ruleRespEntity> getLstMshopDockEsbPMSP103000107Segm_interest_ruleRespEntity() {
		return this.lstMshopDockEsbPMSP103000107Segm_interest_ruleRespEntity;
	}

	/**
	 * @param 金信微金融--对接服务层--ESB代理--产品营销平台--存款产品查询--营销平台产品信息查询--分段计息规则--应答--实体
	 */
	public void setLstMshopDockEsbPMSP103000107Segm_interest_ruleRespEntity(List<MshopDockEsbPMSP103000107Segm_interest_ruleRespEntity> lstMshopDockEsbPMSP103000107Segm_interest_ruleRespEntity) {
		this.lstMshopDockEsbPMSP103000107Segm_interest_ruleRespEntity = lstMshopDockEsbPMSP103000107Segm_interest_ruleRespEntity;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbPMSP103000107RespEntityMap() {

		Map<String, Object> mshopDockEsbPMSP103000107RespEntityMap = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbPMSP103000107RespEntityMapBody = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbPMSP103000107RespEntityMapAppHead = super.getMshopDockEsbPMSCommonRespEntityMap();
        if (mshopDockEsbPMSP103000107RespEntityMapAppHead != null
        		&& !mshopDockEsbPMSP103000107RespEntityMapAppHead.isEmpty()
        		&& mshopDockEsbPMSP103000107RespEntityMapAppHead.size() > 0) {
            mshopDockEsbPMSP103000107RespEntityMapBody.put("AppHead", mshopDockEsbPMSP103000107RespEntityMapAppHead);
        }
        // 产品代码
        if (super.isNotEmpty(this.prod_code)) {
            mshopDockEsbPMSP103000107RespEntityMapBody.put("prod_code", this.prod_code);
        }
        // 产品名称
        if (super.isNotEmpty(this.prod_name)) {
            mshopDockEsbPMSP103000107RespEntityMapBody.put("prod_name", this.prod_name);
        }
        // 计息规则
        if (super.isNotEmpty(this.interest_rule)) {
            mshopDockEsbPMSP103000107RespEntityMapBody.put("interest_rule", this.interest_rule);
        }
        // 产品示例说明
        if (super.isNotEmpty(this.prod_exp)) {
            mshopDockEsbPMSP103000107RespEntityMapBody.put("prod_exp", this.prod_exp);
        }
        // 期限
        if (super.isNotEmpty(this.inc_due)) {
            mshopDockEsbPMSP103000107RespEntityMapBody.put("inc_due", this.inc_due);
        }
        // 存款种类
        if (super.isNotEmpty(this.prod_type)) {
            mshopDockEsbPMSP103000107RespEntityMapBody.put("prod_type", this.prod_type);
        }
        // 所属机构
        if (super.isNotEmpty(this.belong_branch)) {
            mshopDockEsbPMSP103000107RespEntityMapBody.put("belong_branch", this.belong_branch);
        }
        // 利率
        if (super.isNotEmpty(this.rate)) {
            mshopDockEsbPMSP103000107RespEntityMapBody.put("rate", this.rate);
        }
        // 起存金额
        if (super.isNotEmpty(this.begin_amt)) {
            mshopDockEsbPMSP103000107RespEntityMapBody.put("begin_amt", this.begin_amt);
        }
        // 币种
        if (super.isNotEmpty(this.cur)) {
            mshopDockEsbPMSP103000107RespEntityMapBody.put("cur", this.cur);
        }
        // 支取规则
        if (super.isNotEmpty(this.draw_rule)) {
            mshopDockEsbPMSP103000107RespEntityMapBody.put("draw_rule", this.draw_rule);
        }
        // 递增减金额
        if (super.isNotEmpty(this.step_amt)) {
            mshopDockEsbPMSP103000107RespEntityMapBody.put("step_amt", this.step_amt);
        }
        // 营销产品类型
        if (super.isNotEmpty(this.prod_kind)) {
            mshopDockEsbPMSP103000107RespEntityMapBody.put("prod_kind", this.prod_kind);
        }
        // 是否能够支取
        if (super.isNotEmpty(this.is_can_draw)) {
            mshopDockEsbPMSP103000107RespEntityMapBody.put("is_can_draw", this.is_can_draw);
        }
        // 是否能够转存
        if (super.isNotEmpty(this.is_can_transfer)) {
            mshopDockEsbPMSP103000107RespEntityMapBody.put("is_can_transfer", this.is_can_transfer);
        }
        // 默认转存方式
        if (super.isNotEmpty(this.default_trans_method)) {
            mshopDockEsbPMSP103000107RespEntityMapBody.put("default_trans_method", this.default_trans_method);
        }
        // 默认转存周期
        if (super.isNotEmpty(this.default_trans_period)) {
            mshopDockEsbPMSP103000107RespEntityMapBody.put("default_trans_period", this.default_trans_period);
        }
        // 默认付息频率
        if (super.isNotEmpty(this.default_interest_frequency)) {
            mshopDockEsbPMSP103000107RespEntityMapBody.put("default_interest_frequency", this.default_interest_frequency);
        }
        // 默认约定存入日期
        if (super.isNotEmpty(this.default_deposit_date)) {
            mshopDockEsbPMSP103000107RespEntityMapBody.put("default_deposit_date", this.default_deposit_date);
        }
        // 金信微金融--对接服务层--ESB代理--产品营销平台--存款产品查询--营销平台产品信息查询--分段计息规则--应答--实体
        if (super.isNotEmpty(this.lstMshopDockEsbPMSP103000107Segm_interest_ruleRespEntity) && this.lstMshopDockEsbPMSP103000107Segm_interest_ruleRespEntity.size() > 0) {
            List<Map<String, Object>> segm_interest_rule = new ArrayList<Map<String, Object>>();
            for (MshopDockEsbPMSP103000107Segm_interest_ruleRespEntity mshopDockEsbPMSP103000107Segm_interest_ruleRespEntity : this.lstMshopDockEsbPMSP103000107Segm_interest_ruleRespEntity) {
                segm_interest_rule.add(mshopDockEsbPMSP103000107Segm_interest_ruleRespEntity.getMshopDockEsbPMSP103000107Segm_interest_ruleRespEntityMap());
            }
             mshopDockEsbPMSP103000107RespEntityMapBody.put("segm_interest_rule", segm_interest_rule);
        }
        mshopDockEsbPMSP103000107RespEntityMap.put("Head", super.getMshopDockEsbCommonEntityMap());
        mshopDockEsbPMSP103000107RespEntityMap.put("Body", mshopDockEsbPMSP103000107RespEntityMapBody);
		return mshopDockEsbPMSP103000107RespEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbPMSP103000107RespEntityMap(Map<String, Object> mshopDockEsbPMSP103000107RespEntityMap) {

        Map<String, Object> mshopDockEsbPMSP103000107RespEntityMapHead = (Map<String, Object>) mshopDockEsbPMSP103000107RespEntityMap.get("Head");
        Map<String, Object> mshopDockEsbPMSP103000107RespEntityMapBody = (Map<String, Object>) mshopDockEsbPMSP103000107RespEntityMap.get("Body");
        if (mshopDockEsbPMSP103000107RespEntityMapHead != null
        		&& !mshopDockEsbPMSP103000107RespEntityMapHead.isEmpty()
        		&& mshopDockEsbPMSP103000107RespEntityMapHead.size() > 0) {
            super.setMshopDockEsbCommonEntityMap(mshopDockEsbPMSP103000107RespEntityMapHead);
        }
        if (mshopDockEsbPMSP103000107RespEntityMapBody == null
        		|| mshopDockEsbPMSP103000107RespEntityMapBody.isEmpty()
        		|| mshopDockEsbPMSP103000107RespEntityMapBody.size() == 0) {
            return;
        }
        Map<String, Object> mshopDockEsbPMSP103000107RespEntityMapAppHead = (Map<String, Object>) mshopDockEsbPMSP103000107RespEntityMapBody.get("AppHead");
        if (mshopDockEsbPMSP103000107RespEntityMapAppHead != null
        		&& !mshopDockEsbPMSP103000107RespEntityMapAppHead.isEmpty()
        		&& mshopDockEsbPMSP103000107RespEntityMapAppHead.size() > 0) {
            super.setMshopDockEsbPMSCommonRespEntityMap(mshopDockEsbPMSP103000107RespEntityMapAppHead);
        }
        // 产品代码
        if (super.isNotEmpty(mshopDockEsbPMSP103000107RespEntityMapBody.get("prod_code"))) {
            this.prod_code = (String) mshopDockEsbPMSP103000107RespEntityMapBody.get("prod_code");
        }

        // 产品名称
        if (super.isNotEmpty(mshopDockEsbPMSP103000107RespEntityMapBody.get("prod_name"))) {
            this.prod_name = (String) mshopDockEsbPMSP103000107RespEntityMapBody.get("prod_name");
        }

        // 计息规则
        if (super.isNotEmpty(mshopDockEsbPMSP103000107RespEntityMapBody.get("interest_rule"))) {
            this.interest_rule = (String) mshopDockEsbPMSP103000107RespEntityMapBody.get("interest_rule");
        }

        // 产品示例说明
        if (super.isNotEmpty(mshopDockEsbPMSP103000107RespEntityMapBody.get("prod_exp"))) {
            this.prod_exp = (String) mshopDockEsbPMSP103000107RespEntityMapBody.get("prod_exp");
        }

        // 期限
        if (super.isNotEmpty(mshopDockEsbPMSP103000107RespEntityMapBody.get("inc_due"))) {
            this.inc_due = (String) mshopDockEsbPMSP103000107RespEntityMapBody.get("inc_due");
        }

        // 存款种类
        if (super.isNotEmpty(mshopDockEsbPMSP103000107RespEntityMapBody.get("prod_type"))) {
            this.prod_type = (String) mshopDockEsbPMSP103000107RespEntityMapBody.get("prod_type");
        }

        // 所属机构
        if (super.isNotEmpty(mshopDockEsbPMSP103000107RespEntityMapBody.get("belong_branch"))) {
            this.belong_branch = (String) mshopDockEsbPMSP103000107RespEntityMapBody.get("belong_branch");
        }

        // 利率
        if (super.isNotEmpty(mshopDockEsbPMSP103000107RespEntityMapBody.get("rate"))) {
            this.rate = (String) mshopDockEsbPMSP103000107RespEntityMapBody.get("rate");
        }

        // 起存金额
        if (super.isNotEmpty(mshopDockEsbPMSP103000107RespEntityMapBody.get("begin_amt"))) {
            this.begin_amt = (String) mshopDockEsbPMSP103000107RespEntityMapBody.get("begin_amt");
        }

        // 币种
        if (super.isNotEmpty(mshopDockEsbPMSP103000107RespEntityMapBody.get("cur"))) {
            this.cur = (String) mshopDockEsbPMSP103000107RespEntityMapBody.get("cur");
        }

        // 支取规则
        if (super.isNotEmpty(mshopDockEsbPMSP103000107RespEntityMapBody.get("draw_rule"))) {
            this.draw_rule = (String) mshopDockEsbPMSP103000107RespEntityMapBody.get("draw_rule");
        }

        // 递增减金额
        if (super.isNotEmpty(mshopDockEsbPMSP103000107RespEntityMapBody.get("step_amt"))) {
            this.step_amt = (String) mshopDockEsbPMSP103000107RespEntityMapBody.get("step_amt");
        }

        // 营销产品类型
        if (super.isNotEmpty(mshopDockEsbPMSP103000107RespEntityMapBody.get("prod_kind"))) {
            this.prod_kind = (String) mshopDockEsbPMSP103000107RespEntityMapBody.get("prod_kind");
        }

        // 是否能够支取
        if (super.isNotEmpty(mshopDockEsbPMSP103000107RespEntityMapBody.get("is_can_draw"))) {
            this.is_can_draw = (String) mshopDockEsbPMSP103000107RespEntityMapBody.get("is_can_draw");
        }

        // 是否能够转存
        if (super.isNotEmpty(mshopDockEsbPMSP103000107RespEntityMapBody.get("is_can_transfer"))) {
            this.is_can_transfer = (String) mshopDockEsbPMSP103000107RespEntityMapBody.get("is_can_transfer");
        }

        // 默认转存方式
        if (super.isNotEmpty(mshopDockEsbPMSP103000107RespEntityMapBody.get("default_trans_method"))) {
            this.default_trans_method = (String) mshopDockEsbPMSP103000107RespEntityMapBody.get("default_trans_method");
        }

        // 默认转存周期
        if (super.isNotEmpty(mshopDockEsbPMSP103000107RespEntityMapBody.get("default_trans_period"))) {
            this.default_trans_period = (String) mshopDockEsbPMSP103000107RespEntityMapBody.get("default_trans_period");
        }

        // 默认付息频率
        if (super.isNotEmpty(mshopDockEsbPMSP103000107RespEntityMapBody.get("default_interest_frequency"))) {
            this.default_interest_frequency = (String) mshopDockEsbPMSP103000107RespEntityMapBody.get("default_interest_frequency");
        }

        // 默认约定存入日期
        if (super.isNotEmpty(mshopDockEsbPMSP103000107RespEntityMapBody.get("default_deposit_date"))) {
            this.default_deposit_date = (String) mshopDockEsbPMSP103000107RespEntityMapBody.get("default_deposit_date");
        }

        // 金信微金融--对接服务层--ESB代理--产品营销平台--存款产品查询--营销平台产品信息查询--分段计息规则--应答--实体
        if (super.isNotEmpty(mshopDockEsbPMSP103000107RespEntityMapBody.get("segm_interest_rule"))) {
            List<Map<String, Object>> segm_interest_rule = (List<Map<String, Object>>) mshopDockEsbPMSP103000107RespEntityMapBody.get("segm_interest_rule");
            List<MshopDockEsbPMSP103000107Segm_interest_ruleRespEntity> lstMshopDockEsbPMSP103000107Segm_interest_ruleRespEntity = new ArrayList<MshopDockEsbPMSP103000107Segm_interest_ruleRespEntity>();
            for (Map<String, Object> lstMshopDockEsbPMSP103000107Segm_interest_ruleRespEntityMap: segm_interest_rule) {
                MshopDockEsbPMSP103000107Segm_interest_ruleRespEntity mshopDockEsbPMSP103000107Segm_interest_ruleRespEntity = new MshopDockEsbPMSP103000107Segm_interest_ruleRespEntity();
                mshopDockEsbPMSP103000107Segm_interest_ruleRespEntity.setMshopDockEsbPMSP103000107Segm_interest_ruleRespEntityMap(lstMshopDockEsbPMSP103000107Segm_interest_ruleRespEntityMap);
                lstMshopDockEsbPMSP103000107Segm_interest_ruleRespEntity.add(mshopDockEsbPMSP103000107Segm_interest_ruleRespEntity);
            }
            this.lstMshopDockEsbPMSP103000107Segm_interest_ruleRespEntity = lstMshopDockEsbPMSP103000107Segm_interest_ruleRespEntity;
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
        if (super.isNotEmpty(this.interest_rule) && this.interest_rule.length() > 256) {
            super.setMessage("该请求参数interest_rule:[" + this.interest_rule + "]超过规定最大长度（256位）！");
            return false;
        }
        if (super.isNotEmpty(this.prod_exp) && this.prod_exp.length() > 256) {
            super.setMessage("该请求参数prod_exp:[" + this.prod_exp + "]超过规定最大长度（256位）！");
            return false;
        }
        if (super.isNotEmpty(this.inc_due) && this.inc_due.length() > 4) {
            super.setMessage("该请求参数inc_due:[" + this.inc_due + "]超过规定最大长度（4位）！");
            return false;
        }
        if (super.isNotEmpty(this.prod_type) && this.prod_type.length() > 2) {
            super.setMessage("该请求参数prod_type:[" + this.prod_type + "]超过规定最大长度（2位）！");
            return false;
        }
        if (super.isNotEmpty(this.belong_branch) && this.belong_branch.length() > 8) {
            super.setMessage("该请求参数belong_branch:[" + this.belong_branch + "]超过规定最大长度（8位）！");
            return false;
        }
        if (super.isNotEmpty(this.rate) && this.rate.length() > 18) {
            super.setMessage("该请求参数rate:[" + this.rate + "]超过规定最大长度（18位）！");
            return false;
        }
        if (super.isNotEmpty(this.begin_amt) && this.begin_amt.length() > 18) {
            super.setMessage("该请求参数begin_amt:[" + this.begin_amt + "]超过规定最大长度（18位）！");
            return false;
        }
        if (super.isNotEmpty(this.cur) && this.cur.length() > 4) {
            super.setMessage("该请求参数cur:[" + this.cur + "]超过规定最大长度（4位）！");
            return false;
        }
        if (super.isNotEmpty(this.draw_rule) && this.draw_rule.length() > 256) {
            super.setMessage("该请求参数draw_rule:[" + this.draw_rule + "]超过规定最大长度（256位）！");
            return false;
        }
        if (super.isNotEmpty(this.step_amt) && this.step_amt.length() > 18) {
            super.setMessage("该请求参数step_amt:[" + this.step_amt + "]超过规定最大长度（18位）！");
            return false;
        }
        if (super.isNotEmpty(this.prod_kind) && this.prod_kind.length() > 1) {
            super.setMessage("该请求参数prod_kind:[" + this.prod_kind + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.is_can_draw) && this.is_can_draw.length() > 1) {
            super.setMessage("该请求参数is_can_draw:[" + this.is_can_draw + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.is_can_transfer) && this.is_can_transfer.length() > 1) {
            super.setMessage("该请求参数is_can_transfer:[" + this.is_can_transfer + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.default_trans_method) && this.default_trans_method.length() > 1) {
            super.setMessage("该请求参数default_trans_method:[" + this.default_trans_method + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.default_trans_period) && this.default_trans_period.length() > 6) {
            super.setMessage("该请求参数default_trans_period:[" + this.default_trans_period + "]超过规定最大长度（6位）！");
            return false;
        }
        if (super.isNotEmpty(this.default_interest_frequency) && this.default_interest_frequency.length() > 8) {
            super.setMessage("该请求参数default_interest_frequency:[" + this.default_interest_frequency + "]超过规定最大长度（8位）！");
            return false;
        }
        if (super.isNotEmpty(this.default_deposit_date) && this.default_deposit_date.length() > 2) {
            super.setMessage("该请求参数default_deposit_date:[" + this.default_deposit_date + "]超过规定最大长度（2位）！");
            return false;
        }
		return true;
	}

}
