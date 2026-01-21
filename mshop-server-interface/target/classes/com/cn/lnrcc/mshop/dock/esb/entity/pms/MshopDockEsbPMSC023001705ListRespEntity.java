package com.cn.lnrcc.mshop.dock.esb.entity.pms;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import com.cn.lnrcc.framework.entity.BaseEntity;

/**
 * @金信微金融--对接服务层--ESB代理--产品营销平台--客户活动信息查询--客户可持有权益查询--循环体--应答--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-C023001705-客户可持有权益查询V1.3.xlsx
 */
public class MshopDockEsbPMSC023001705ListRespEntity extends BaseEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 权益类型 */
    private String material_type = null;

    /** 权益开始日期 */
    private String material_start_date = null;

    /** 权益到期日 */
    private String material_end_date = null;

    /** 权益收益方式 */
    private String material_income_type = null;

    /** 面额 */
    private String material_income = null;

    /** 随机最大金额 */
    private String randmax_income = null;

    /** 随机最小金额 */
    private String randmix_income = null;

    /** 发放条件 */
    private String use_condition = null;

    /** 维度1起始 */
    private String config_dimoneb = null;

    /** 维度1终止 */
    private String config_dimonee = null;

    /** 物料子类 */
    private String material_subclass = null;

    /** 活动ID */
    private String activitypl_id = null;

    /** 活动有效期 */
    private String condition_yxqx = null;

	/**
	 * @return 权益类型
	 */
	public String getMaterial_type() {
		return this.material_type;
	}

	/**
	 * @param 权益类型
	 */
	public void setMaterial_type(String material_type) {
		this.material_type = material_type;
	}

	/**
	 * @return 权益开始日期
	 */
	public String getMaterial_start_date() {
		return this.material_start_date;
	}

	/**
	 * @param 权益开始日期
	 */
	public void setMaterial_start_date(String material_start_date) {
		this.material_start_date = material_start_date;
	}

	/**
	 * @return 权益到期日
	 */
	public String getMaterial_end_date() {
		return this.material_end_date;
	}

	/**
	 * @param 权益到期日
	 */
	public void setMaterial_end_date(String material_end_date) {
		this.material_end_date = material_end_date;
	}

	/**
	 * @return 权益收益方式
	 */
	public String getMaterial_income_type() {
		return this.material_income_type;
	}

	/**
	 * @param 权益收益方式
	 */
	public void setMaterial_income_type(String material_income_type) {
		this.material_income_type = material_income_type;
	}

	/**
	 * @return 面额
	 */
	public String getMaterial_income() {
		return this.material_income;
	}

	/**
	 * @param 面额
	 */
	public void setMaterial_income(String material_income) {
		this.material_income = material_income;
	}

	/**
	 * @return 随机最大金额
	 */
	public String getRandmax_income() {
		return this.randmax_income;
	}

	/**
	 * @param 随机最大金额
	 */
	public void setRandmax_income(String randmax_income) {
		this.randmax_income = randmax_income;
	}

	/**
	 * @return 随机最小金额
	 */
	public String getRandmix_income() {
		return this.randmix_income;
	}

	/**
	 * @param 随机最小金额
	 */
	public void setRandmix_income(String randmix_income) {
		this.randmix_income = randmix_income;
	}

	/**
	 * @return 发放条件
	 */
	public String getUse_condition() {
		return this.use_condition;
	}

	/**
	 * @param 发放条件
	 */
	public void setUse_condition(String use_condition) {
		this.use_condition = use_condition;
	}

	/**
	 * @return 维度1起始
	 */
	public String getConfig_dimoneb() {
		return this.config_dimoneb;
	}

	/**
	 * @param 维度1起始
	 */
	public void setConfig_dimoneb(String config_dimoneb) {
		this.config_dimoneb = config_dimoneb;
	}

	/**
	 * @return 维度1终止
	 */
	public String getConfig_dimonee() {
		return this.config_dimonee;
	}

	/**
	 * @param 维度1终止
	 */
	public void setConfig_dimonee(String config_dimonee) {
		this.config_dimonee = config_dimonee;
	}

	/**
	 * @return 物料子类
	 */
	public String getMaterial_subclass() {
		return this.material_subclass;
	}

	/**
	 * @param 物料子类
	 */
	public void setMaterial_subclass(String material_subclass) {
		this.material_subclass = material_subclass;
	}

	/**
	 * @return 活动ID
	 */
	public String getActivitypl_id() {
		return this.activitypl_id;
	}

	/**
	 * @param 活动ID
	 */
	public void setActivitypl_id(String activitypl_id) {
		this.activitypl_id = activitypl_id;
	}

	/**
	 * @return 活动有效期
	 */
	public String getCondition_yxqx() {
		return this.condition_yxqx;
	}

	/**
	 * @param 活动有效期
	 */
	public void setCondition_yxqx(String condition_yxqx) {
		this.condition_yxqx = condition_yxqx;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbPMSC023001705ListRespEntityMap() {

		Map<String, Object> mshopDockEsbPMSC023001705ListRespEntityMap = new HashMap<String, Object>();
        // 权益类型
        if (super.isNotEmpty(this.material_type)) {
            mshopDockEsbPMSC023001705ListRespEntityMap.put("material_type", this.material_type);
        }
        // 权益开始日期
        if (super.isNotEmpty(this.material_start_date)) {
            mshopDockEsbPMSC023001705ListRespEntityMap.put("material_start_date", this.material_start_date);
        }
        // 权益到期日
        if (super.isNotEmpty(this.material_end_date)) {
            mshopDockEsbPMSC023001705ListRespEntityMap.put("material_end_date", this.material_end_date);
        }
        // 权益收益方式
        if (super.isNotEmpty(this.material_income_type)) {
            mshopDockEsbPMSC023001705ListRespEntityMap.put("material_income_type", this.material_income_type);
        }
        // 面额
        if (super.isNotEmpty(this.material_income)) {
            mshopDockEsbPMSC023001705ListRespEntityMap.put("material_income", this.material_income);
        }
        // 随机最大金额
        if (super.isNotEmpty(this.randmax_income)) {
            mshopDockEsbPMSC023001705ListRespEntityMap.put("randmax_income", this.randmax_income);
        }
        // 随机最小金额
        if (super.isNotEmpty(this.randmix_income)) {
            mshopDockEsbPMSC023001705ListRespEntityMap.put("randmix_income", this.randmix_income);
        }
        // 发放条件
        if (super.isNotEmpty(this.use_condition)) {
            mshopDockEsbPMSC023001705ListRespEntityMap.put("use_condition", this.use_condition);
        }
        // 维度1起始
        if (super.isNotEmpty(this.config_dimoneb)) {
            mshopDockEsbPMSC023001705ListRespEntityMap.put("config_dimoneb", this.config_dimoneb);
        }
        // 维度1终止
        if (super.isNotEmpty(this.config_dimonee)) {
            mshopDockEsbPMSC023001705ListRespEntityMap.put("config_dimonee", this.config_dimonee);
        }
        // 物料子类
        if (super.isNotEmpty(this.material_subclass)) {
            mshopDockEsbPMSC023001705ListRespEntityMap.put("material_subclass", this.material_subclass);
        }
        // 活动ID
        if (super.isNotEmpty(this.activitypl_id)) {
            mshopDockEsbPMSC023001705ListRespEntityMap.put("activitypl_id", this.activitypl_id);
        }
        // 活动有效期
        if (super.isNotEmpty(this.condition_yxqx)) {
            mshopDockEsbPMSC023001705ListRespEntityMap.put("condition_yxqx", this.condition_yxqx);
        }
		return mshopDockEsbPMSC023001705ListRespEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbPMSC023001705ListRespEntityMap(Map<String, Object> mshopDockEsbPMSC023001705ListRespEntityMap) {

        // 权益类型
        if (super.isNotEmpty(mshopDockEsbPMSC023001705ListRespEntityMap.get("material_type"))) {
            this.material_type = (String) mshopDockEsbPMSC023001705ListRespEntityMap.get("material_type");
        }

        // 权益开始日期
        if (super.isNotEmpty(mshopDockEsbPMSC023001705ListRespEntityMap.get("material_start_date"))) {
            this.material_start_date = (String) mshopDockEsbPMSC023001705ListRespEntityMap.get("material_start_date");
        }

        // 权益到期日
        if (super.isNotEmpty(mshopDockEsbPMSC023001705ListRespEntityMap.get("material_end_date"))) {
            this.material_end_date = (String) mshopDockEsbPMSC023001705ListRespEntityMap.get("material_end_date");
        }

        // 权益收益方式
        if (super.isNotEmpty(mshopDockEsbPMSC023001705ListRespEntityMap.get("material_income_type"))) {
            this.material_income_type = (String) mshopDockEsbPMSC023001705ListRespEntityMap.get("material_income_type");
        }

        // 面额
        if (super.isNotEmpty(mshopDockEsbPMSC023001705ListRespEntityMap.get("material_income"))) {
            this.material_income = (String) mshopDockEsbPMSC023001705ListRespEntityMap.get("material_income");
        }

        // 随机最大金额
        if (super.isNotEmpty(mshopDockEsbPMSC023001705ListRespEntityMap.get("randmax_income"))) {
            this.randmax_income = (String) mshopDockEsbPMSC023001705ListRespEntityMap.get("randmax_income");
        }

        // 随机最小金额
        if (super.isNotEmpty(mshopDockEsbPMSC023001705ListRespEntityMap.get("randmix_income"))) {
            this.randmix_income = (String) mshopDockEsbPMSC023001705ListRespEntityMap.get("randmix_income");
        }

        // 发放条件
        if (super.isNotEmpty(mshopDockEsbPMSC023001705ListRespEntityMap.get("use_condition"))) {
            this.use_condition = (String) mshopDockEsbPMSC023001705ListRespEntityMap.get("use_condition");
        }

        // 维度1起始
        if (super.isNotEmpty(mshopDockEsbPMSC023001705ListRespEntityMap.get("config_dimoneb"))) {
            this.config_dimoneb = (String) mshopDockEsbPMSC023001705ListRespEntityMap.get("config_dimoneb");
        }

        // 维度1终止
        if (super.isNotEmpty(mshopDockEsbPMSC023001705ListRespEntityMap.get("config_dimonee"))) {
            this.config_dimonee = (String) mshopDockEsbPMSC023001705ListRespEntityMap.get("config_dimonee");
        }

        // 物料子类
        if (super.isNotEmpty(mshopDockEsbPMSC023001705ListRespEntityMap.get("material_subclass"))) {
            this.material_subclass = (String) mshopDockEsbPMSC023001705ListRespEntityMap.get("material_subclass");
        }

        // 活动ID
        if (super.isNotEmpty(mshopDockEsbPMSC023001705ListRespEntityMap.get("activitypl_id"))) {
            this.activitypl_id = (String) mshopDockEsbPMSC023001705ListRespEntityMap.get("activitypl_id");
        }

        // 活动有效期
        if (super.isNotEmpty(mshopDockEsbPMSC023001705ListRespEntityMap.get("condition_yxqx"))) {
            this.condition_yxqx = (String) mshopDockEsbPMSC023001705ListRespEntityMap.get("condition_yxqx");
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
        if (super.isNotEmpty(this.material_type) && this.material_type.length() > 8) {
            super.setMessage("该请求参数material_type:[" + this.material_type + "]超过规定最大长度（8位）！");
            return false;
        }
        if (super.isNotEmpty(this.material_start_date) && this.material_start_date.length() > 8) {
            super.setMessage("该请求参数material_start_date:[" + this.material_start_date + "]超过规定最大长度（8位）！");
            return false;
        }
        if (super.isNotEmpty(this.material_end_date) && this.material_end_date.length() > 8) {
            super.setMessage("该请求参数material_end_date:[" + this.material_end_date + "]超过规定最大长度（8位）！");
            return false;
        }
        if (super.isNotEmpty(this.material_income_type) && this.material_income_type.length() > 2) {
            super.setMessage("该请求参数material_income_type:[" + this.material_income_type + "]超过规定最大长度（2位）！");
            return false;
        }
        if (super.isNotEmpty(this.material_income) && this.material_income.length() > 18) {
            super.setMessage("该请求参数material_income:[" + this.material_income + "]超过规定最大长度（18位）！");
            return false;
        }
        if (super.isNotEmpty(this.randmax_income) && this.randmax_income.length() > 18) {
            super.setMessage("该请求参数randmax_income:[" + this.randmax_income + "]超过规定最大长度（18位）！");
            return false;
        }
        if (super.isNotEmpty(this.randmix_income) && this.randmix_income.length() > 18) {
            super.setMessage("该请求参数randmix_income:[" + this.randmix_income + "]超过规定最大长度（18位）！");
            return false;
        }
        if (super.isNotEmpty(this.use_condition) && this.use_condition.length() > 32) {
            super.setMessage("该请求参数use_condition:[" + this.use_condition + "]超过规定最大长度（32位）！");
            return false;
        }
        if (super.isNotEmpty(this.config_dimoneb) && this.config_dimoneb.length() > 128) {
            super.setMessage("该请求参数config_dimoneb:[" + this.config_dimoneb + "]超过规定最大长度（128位）！");
            return false;
        }
        if (super.isNotEmpty(this.config_dimonee) && this.config_dimonee.length() > 128) {
            super.setMessage("该请求参数config_dimonee:[" + this.config_dimonee + "]超过规定最大长度（128位）！");
            return false;
        }
        if (super.isNotEmpty(this.material_subclass) && this.material_subclass.length() > 8) {
            super.setMessage("该请求参数material_subclass:[" + this.material_subclass + "]超过规定最大长度（8位）！");
            return false;
        }
        if (super.isNotEmpty(this.activitypl_id) && this.activitypl_id.length() > 12) {
            super.setMessage("该请求参数activitypl_id:[" + this.activitypl_id + "]超过规定最大长度（12位）！");
            return false;
        }
        if (super.isNotEmpty(this.condition_yxqx) && this.condition_yxqx.length() > 10) {
            super.setMessage("该请求参数condition_yxqx:[" + this.condition_yxqx + "]超过规定最大长度（10位）！");
            return false;
        }
		return true;
	}

}
