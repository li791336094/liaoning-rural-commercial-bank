package com.cn.lnrcc.mshop.dock.esb.entity.pms;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import com.cn.lnrcc.framework.entity.BaseEntity;

/**
 * @金信微金融--对接服务层--ESB代理--产品营销平台--客户活动信息查询--客户持有权益查询--循环体--应答--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-C023001703-客户持有权益查询V1.3.xlsx
 */
public class MshopDockEsbPMSC023001703ListRespEntity extends BaseEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 权益类型 */
    private String material_type = null;

    /** 权益开始日期 */
    private String material_start_date = null;

    /** 权益开始时间 */
    private String material_start_time = null;

    /** 权益到期日 */
    private String material_end_date = null;

    /** 权益结束时间 */
    private String material_end_time = null;

    /** 权益收益方式 */
    private String material_income_type = null;

    /** 权益收益 */
    private String material_income = null;

    /** 权益状态 */
    private String material_status = null;

    /** 权益发放条件 */
    private String use_condition = null;

    /** 条件起始 */
    private String config_dimoneb = null;

    /** 条件终止 */
    private String config_dimonee = null;

    /** 物料子类型 */
    private String material_subclass = null;

    /** 权益对应活动编号 */
    private String activitypl_id = null;

    /** 物料id */
    private String material_id = null;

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
	 * @return 权益开始时间
	 */
	public String getMaterial_start_time() {
		return this.material_start_time;
	}

	/**
	 * @param 权益开始时间
	 */
	public void setMaterial_start_time(String material_start_time) {
		this.material_start_time = material_start_time;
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
	 * @return 权益结束时间
	 */
	public String getMaterial_end_time() {
		return this.material_end_time;
	}

	/**
	 * @param 权益结束时间
	 */
	public void setMaterial_end_time(String material_end_time) {
		this.material_end_time = material_end_time;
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
	 * @return 权益收益
	 */
	public String getMaterial_income() {
		return this.material_income;
	}

	/**
	 * @param 权益收益
	 */
	public void setMaterial_income(String material_income) {
		this.material_income = material_income;
	}

	/**
	 * @return 权益状态
	 */
	public String getMaterial_status() {
		return this.material_status;
	}

	/**
	 * @param 权益状态
	 */
	public void setMaterial_status(String material_status) {
		this.material_status = material_status;
	}

	/**
	 * @return 权益发放条件
	 */
	public String getUse_condition() {
		return this.use_condition;
	}

	/**
	 * @param 权益发放条件
	 */
	public void setUse_condition(String use_condition) {
		this.use_condition = use_condition;
	}

	/**
	 * @return 条件起始
	 */
	public String getConfig_dimoneb() {
		return this.config_dimoneb;
	}

	/**
	 * @param 条件起始
	 */
	public void setConfig_dimoneb(String config_dimoneb) {
		this.config_dimoneb = config_dimoneb;
	}

	/**
	 * @return 条件终止
	 */
	public String getConfig_dimonee() {
		return this.config_dimonee;
	}

	/**
	 * @param 条件终止
	 */
	public void setConfig_dimonee(String config_dimonee) {
		this.config_dimonee = config_dimonee;
	}

	/**
	 * @return 物料子类型
	 */
	public String getMaterial_subclass() {
		return this.material_subclass;
	}

	/**
	 * @param 物料子类型
	 */
	public void setMaterial_subclass(String material_subclass) {
		this.material_subclass = material_subclass;
	}

	/**
	 * @return 权益对应活动编号
	 */
	public String getActivitypl_id() {
		return this.activitypl_id;
	}

	/**
	 * @param 权益对应活动编号
	 */
	public void setActivitypl_id(String activitypl_id) {
		this.activitypl_id = activitypl_id;
	}

	/**
	 * @return 物料id
	 */
	public String getMaterial_id() {
		return this.material_id;
	}

	/**
	 * @param 物料id
	 */
	public void setMaterial_id(String material_id) {
		this.material_id = material_id;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbPMSC023001703ListRespEntityMap() {

		Map<String, Object> mshopDockEsbPMSC023001703ListRespEntityMap = new HashMap<String, Object>();
        // 权益类型
        if (super.isNotEmpty(this.material_type)) {
            mshopDockEsbPMSC023001703ListRespEntityMap.put("material_type", this.material_type);
        }
        // 权益开始日期
        if (super.isNotEmpty(this.material_start_date)) {
            mshopDockEsbPMSC023001703ListRespEntityMap.put("material_start_date", this.material_start_date);
        }
        // 权益开始时间
        if (super.isNotEmpty(this.material_start_time)) {
            mshopDockEsbPMSC023001703ListRespEntityMap.put("material_start_time", this.material_start_time);
        }
        // 权益到期日
        if (super.isNotEmpty(this.material_end_date)) {
            mshopDockEsbPMSC023001703ListRespEntityMap.put("material_end_date", this.material_end_date);
        }
        // 权益结束时间
        if (super.isNotEmpty(this.material_end_time)) {
            mshopDockEsbPMSC023001703ListRespEntityMap.put("material_end_time", this.material_end_time);
        }
        // 权益收益方式
        if (super.isNotEmpty(this.material_income_type)) {
            mshopDockEsbPMSC023001703ListRespEntityMap.put("material_income_type", this.material_income_type);
        }
        // 权益收益
        if (super.isNotEmpty(this.material_income)) {
            mshopDockEsbPMSC023001703ListRespEntityMap.put("material_income", this.material_income);
        }
        // 权益状态
        if (super.isNotEmpty(this.material_status)) {
            mshopDockEsbPMSC023001703ListRespEntityMap.put("material_status", this.material_status);
        }
        // 权益发放条件
        if (super.isNotEmpty(this.use_condition)) {
            mshopDockEsbPMSC023001703ListRespEntityMap.put("use_condition", this.use_condition);
        }
        // 条件起始
        if (super.isNotEmpty(this.config_dimoneb)) {
            mshopDockEsbPMSC023001703ListRespEntityMap.put("config_dimoneb", this.config_dimoneb);
        }
        // 条件终止
        if (super.isNotEmpty(this.config_dimonee)) {
            mshopDockEsbPMSC023001703ListRespEntityMap.put("config_dimonee", this.config_dimonee);
        }
        // 物料子类型
        if (super.isNotEmpty(this.material_subclass)) {
            mshopDockEsbPMSC023001703ListRespEntityMap.put("material_subclass", this.material_subclass);
        }
        // 权益对应活动编号
        if (super.isNotEmpty(this.activitypl_id)) {
            mshopDockEsbPMSC023001703ListRespEntityMap.put("activitypl_id", this.activitypl_id);
        }
        // 物料id
        if (super.isNotEmpty(this.material_id)) {
            mshopDockEsbPMSC023001703ListRespEntityMap.put("material_id", this.material_id);
        }
		return mshopDockEsbPMSC023001703ListRespEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbPMSC023001703ListRespEntityMap(Map<String, Object> mshopDockEsbPMSC023001703ListRespEntityMap) {

        // 权益类型
        if (super.isNotEmpty(mshopDockEsbPMSC023001703ListRespEntityMap.get("material_type"))) {
            this.material_type = (String) mshopDockEsbPMSC023001703ListRespEntityMap.get("material_type");
        }

        // 权益开始日期
        if (super.isNotEmpty(mshopDockEsbPMSC023001703ListRespEntityMap.get("material_start_date"))) {
            this.material_start_date = (String) mshopDockEsbPMSC023001703ListRespEntityMap.get("material_start_date");
        }

        // 权益开始时间
        if (super.isNotEmpty(mshopDockEsbPMSC023001703ListRespEntityMap.get("material_start_time"))) {
            this.material_start_time = (String) mshopDockEsbPMSC023001703ListRespEntityMap.get("material_start_time");
        }

        // 权益到期日
        if (super.isNotEmpty(mshopDockEsbPMSC023001703ListRespEntityMap.get("material_end_date"))) {
            this.material_end_date = (String) mshopDockEsbPMSC023001703ListRespEntityMap.get("material_end_date");
        }

        // 权益结束时间
        if (super.isNotEmpty(mshopDockEsbPMSC023001703ListRespEntityMap.get("material_end_time"))) {
            this.material_end_time = (String) mshopDockEsbPMSC023001703ListRespEntityMap.get("material_end_time");
        }

        // 权益收益方式
        if (super.isNotEmpty(mshopDockEsbPMSC023001703ListRespEntityMap.get("material_income_type"))) {
            this.material_income_type = (String) mshopDockEsbPMSC023001703ListRespEntityMap.get("material_income_type");
        }

        // 权益收益
        if (super.isNotEmpty(mshopDockEsbPMSC023001703ListRespEntityMap.get("material_income"))) {
            this.material_income = (String) mshopDockEsbPMSC023001703ListRespEntityMap.get("material_income");
        }

        // 权益状态
        if (super.isNotEmpty(mshopDockEsbPMSC023001703ListRespEntityMap.get("material_status"))) {
            this.material_status = (String) mshopDockEsbPMSC023001703ListRespEntityMap.get("material_status");
        }

        // 权益发放条件
        if (super.isNotEmpty(mshopDockEsbPMSC023001703ListRespEntityMap.get("use_condition"))) {
            this.use_condition = (String) mshopDockEsbPMSC023001703ListRespEntityMap.get("use_condition");
        }

        // 条件起始
        if (super.isNotEmpty(mshopDockEsbPMSC023001703ListRespEntityMap.get("config_dimoneb"))) {
            this.config_dimoneb = (String) mshopDockEsbPMSC023001703ListRespEntityMap.get("config_dimoneb");
        }

        // 条件终止
        if (super.isNotEmpty(mshopDockEsbPMSC023001703ListRespEntityMap.get("config_dimonee"))) {
            this.config_dimonee = (String) mshopDockEsbPMSC023001703ListRespEntityMap.get("config_dimonee");
        }

        // 物料子类型
        if (super.isNotEmpty(mshopDockEsbPMSC023001703ListRespEntityMap.get("material_subclass"))) {
            this.material_subclass = (String) mshopDockEsbPMSC023001703ListRespEntityMap.get("material_subclass");
        }

        // 权益对应活动编号
        if (super.isNotEmpty(mshopDockEsbPMSC023001703ListRespEntityMap.get("activitypl_id"))) {
            this.activitypl_id = (String) mshopDockEsbPMSC023001703ListRespEntityMap.get("activitypl_id");
        }

        // 物料id
        if (super.isNotEmpty(mshopDockEsbPMSC023001703ListRespEntityMap.get("material_id"))) {
            this.material_id = (String) mshopDockEsbPMSC023001703ListRespEntityMap.get("material_id");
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
        if (super.isNotEmpty(this.material_type) && this.material_type.length() > 2) {
            super.setMessage("该请求参数material_type:[" + this.material_type + "]超过规定最大长度（2位）！");
            return false;
        }
        if (super.isNotEmpty(this.material_start_date) && this.material_start_date.length() > 8) {
            super.setMessage("该请求参数material_start_date:[" + this.material_start_date + "]超过规定最大长度（8位）！");
            return false;
        }
        if (super.isNotEmpty(this.material_start_time) && this.material_start_time.length() > 6) {
            super.setMessage("该请求参数material_start_time:[" + this.material_start_time + "]超过规定最大长度（6位）！");
            return false;
        }
        if (super.isNotEmpty(this.material_end_date) && this.material_end_date.length() > 8) {
            super.setMessage("该请求参数material_end_date:[" + this.material_end_date + "]超过规定最大长度（8位）！");
            return false;
        }
        if (super.isNotEmpty(this.material_end_time) && this.material_end_time.length() > 6) {
            super.setMessage("该请求参数material_end_time:[" + this.material_end_time + "]超过规定最大长度（6位）！");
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
        if (super.isNotEmpty(this.material_status) && this.material_status.length() > 2) {
            super.setMessage("该请求参数material_status:[" + this.material_status + "]超过规定最大长度（2位）！");
            return false;
        }
        if (super.isNotEmpty(this.use_condition) && this.use_condition.length() > 2) {
            super.setMessage("该请求参数use_condition:[" + this.use_condition + "]超过规定最大长度（2位）！");
            return false;
        }
        if (super.isNotEmpty(this.config_dimoneb) && this.config_dimoneb.length() > 16) {
            super.setMessage("该请求参数config_dimoneb:[" + this.config_dimoneb + "]超过规定最大长度（16位）！");
            return false;
        }
        if (super.isNotEmpty(this.config_dimonee) && this.config_dimonee.length() > 16) {
            super.setMessage("该请求参数config_dimonee:[" + this.config_dimonee + "]超过规定最大长度（16位）！");
            return false;
        }
        if (super.isNotEmpty(this.material_subclass) && this.material_subclass.length() > 16) {
            super.setMessage("该请求参数material_subclass:[" + this.material_subclass + "]超过规定最大长度（16位）！");
            return false;
        }
        if (super.isNotEmpty(this.activitypl_id) && this.activitypl_id.length() > 12) {
            super.setMessage("该请求参数activitypl_id:[" + this.activitypl_id + "]超过规定最大长度（12位）！");
            return false;
        }
        if (super.isNotEmpty(this.material_id) && this.material_id.length() > 32) {
            super.setMessage("该请求参数material_id:[" + this.material_id + "]超过规定最大长度（32位）！");
            return false;
        }
		return true;
	}

}
