package com.cn.lnrcc.mshop.dock.esb.entity.pms;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/**
 * @金信微金融--对接服务层--ESB代理--产品营销平台--活动信息查询--营销平台活动明细信息查询--应答--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-G013000302-营销平台活动明细信息查询V1.4.xlsx
 */
public class MshopDockEsbPMSG013000302RespEntity extends MshopDockEsbPMSCommonRespEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 活动编号 */
    private String mark_no = null;

    /** 营销活动名称 */
    private String mark_name = null;

    /** 活动类型 */
    private String mark_type = null;

    /** 物料大类 */
    private String mark_income_type = null;

    /** 物料子类 */
    private String mark_income_subtype = null;

    /** 最高活动收益 */
    private String mark_income_max = null;

    /** 最低活动收益 */
    private String mark_income_min = null;

    /** 活动开始日期 */
    private String mark_start_date = null;

    /** 活动开始时间 */
    private String mark_start_time = null;

    /** 活动结束时间 */
    private String mark_end_time = null;

    /** 活动结束日期 */
    private String mark_end_date = null;

    /** 活动加成时长 */
    private String mark_expire_date = null;

    /** 营销活动说明 */
    private String mark_comment = null;

    /** 营销对象 */
    private String mark_object = null;

    /** 营销活动口号 */
    private String mark_slogan = null;

    /** 营销活动规则 */
    private String mark_rule = null;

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
	 * @return 营销活动名称
	 */
	public String getMark_name() {
		return this.mark_name;
	}

	/**
	 * @param 营销活动名称
	 */
	public void setMark_name(String mark_name) {
		this.mark_name = mark_name;
	}

	/**
	 * @return 活动类型
	 */
	public String getMark_type() {
		return this.mark_type;
	}

	/**
	 * @param 活动类型
	 */
	public void setMark_type(String mark_type) {
		this.mark_type = mark_type;
	}

	/**
	 * @return 物料大类
	 */
	public String getMark_income_type() {
		return this.mark_income_type;
	}

	/**
	 * @param 物料大类
	 */
	public void setMark_income_type(String mark_income_type) {
		this.mark_income_type = mark_income_type;
	}

	/**
	 * @return 物料子类
	 */
	public String getMark_income_subtype() {
		return this.mark_income_subtype;
	}

	/**
	 * @param 物料子类
	 */
	public void setMark_income_subtype(String mark_income_subtype) {
		this.mark_income_subtype = mark_income_subtype;
	}

	/**
	 * @return 最高活动收益
	 */
	public String getMark_income_max() {
		return this.mark_income_max;
	}

	/**
	 * @param 最高活动收益
	 */
	public void setMark_income_max(String mark_income_max) {
		this.mark_income_max = mark_income_max;
	}

	/**
	 * @return 最低活动收益
	 */
	public String getMark_income_min() {
		return this.mark_income_min;
	}

	/**
	 * @param 最低活动收益
	 */
	public void setMark_income_min(String mark_income_min) {
		this.mark_income_min = mark_income_min;
	}

	/**
	 * @return 活动开始日期
	 */
	public String getMark_start_date() {
		return this.mark_start_date;
	}

	/**
	 * @param 活动开始日期
	 */
	public void setMark_start_date(String mark_start_date) {
		this.mark_start_date = mark_start_date;
	}

	/**
	 * @return 活动开始时间
	 */
	public String getMark_start_time() {
		return this.mark_start_time;
	}

	/**
	 * @param 活动开始时间
	 */
	public void setMark_start_time(String mark_start_time) {
		this.mark_start_time = mark_start_time;
	}

	/**
	 * @return 活动结束时间
	 */
	public String getMark_end_time() {
		return this.mark_end_time;
	}

	/**
	 * @param 活动结束时间
	 */
	public void setMark_end_time(String mark_end_time) {
		this.mark_end_time = mark_end_time;
	}

	/**
	 * @return 活动结束日期
	 */
	public String getMark_end_date() {
		return this.mark_end_date;
	}

	/**
	 * @param 活动结束日期
	 */
	public void setMark_end_date(String mark_end_date) {
		this.mark_end_date = mark_end_date;
	}

	/**
	 * @return 活动加成时长
	 */
	public String getMark_expire_date() {
		return this.mark_expire_date;
	}

	/**
	 * @param 活动加成时长
	 */
	public void setMark_expire_date(String mark_expire_date) {
		this.mark_expire_date = mark_expire_date;
	}

	/**
	 * @return 营销活动说明
	 */
	public String getMark_comment() {
		return this.mark_comment;
	}

	/**
	 * @param 营销活动说明
	 */
	public void setMark_comment(String mark_comment) {
		this.mark_comment = mark_comment;
	}

	/**
	 * @return 营销对象
	 */
	public String getMark_object() {
		return this.mark_object;
	}

	/**
	 * @param 营销对象
	 */
	public void setMark_object(String mark_object) {
		this.mark_object = mark_object;
	}

	/**
	 * @return 营销活动口号
	 */
	public String getMark_slogan() {
		return this.mark_slogan;
	}

	/**
	 * @param 营销活动口号
	 */
	public void setMark_slogan(String mark_slogan) {
		this.mark_slogan = mark_slogan;
	}

	/**
	 * @return 营销活动规则
	 */
	public String getMark_rule() {
		return this.mark_rule;
	}

	/**
	 * @param 营销活动规则
	 */
	public void setMark_rule(String mark_rule) {
		this.mark_rule = mark_rule;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbPMSG013000302RespEntityMap() {

		Map<String, Object> mshopDockEsbPMSG013000302RespEntityMap = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbPMSG013000302RespEntityMapBody = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbPMSG013000302RespEntityMapAppHead = super.getMshopDockEsbPMSCommonRespEntityMap();
        if (mshopDockEsbPMSG013000302RespEntityMapAppHead != null
        		&& !mshopDockEsbPMSG013000302RespEntityMapAppHead.isEmpty()
        		&& mshopDockEsbPMSG013000302RespEntityMapAppHead.size() > 0) {
            mshopDockEsbPMSG013000302RespEntityMapBody.put("AppHead", mshopDockEsbPMSG013000302RespEntityMapAppHead);
        }
        // 活动编号
        if (super.isNotEmpty(this.mark_no)) {
            mshopDockEsbPMSG013000302RespEntityMapBody.put("mark_no", this.mark_no);
        }
        // 营销活动名称
        if (super.isNotEmpty(this.mark_name)) {
            mshopDockEsbPMSG013000302RespEntityMapBody.put("mark_name", this.mark_name);
        }
        // 活动类型
        if (super.isNotEmpty(this.mark_type)) {
            mshopDockEsbPMSG013000302RespEntityMapBody.put("mark_type", this.mark_type);
        }
        // 物料大类
        if (super.isNotEmpty(this.mark_income_type)) {
            mshopDockEsbPMSG013000302RespEntityMapBody.put("mark_income_type", this.mark_income_type);
        }
        // 物料子类
        if (super.isNotEmpty(this.mark_income_subtype)) {
            mshopDockEsbPMSG013000302RespEntityMapBody.put("mark_income_subtype", this.mark_income_subtype);
        }
        // 最高活动收益
        if (super.isNotEmpty(this.mark_income_max)) {
            mshopDockEsbPMSG013000302RespEntityMapBody.put("mark_income_max", this.mark_income_max);
        }
        // 最低活动收益
        if (super.isNotEmpty(this.mark_income_min)) {
            mshopDockEsbPMSG013000302RespEntityMapBody.put("mark_income_min", this.mark_income_min);
        }
        // 活动开始日期
        if (super.isNotEmpty(this.mark_start_date)) {
            mshopDockEsbPMSG013000302RespEntityMapBody.put("mark_start_date", this.mark_start_date);
        }
        // 活动开始时间
        if (super.isNotEmpty(this.mark_start_time)) {
            mshopDockEsbPMSG013000302RespEntityMapBody.put("mark_start_time", this.mark_start_time);
        }
        // 活动结束时间
        if (super.isNotEmpty(this.mark_end_time)) {
            mshopDockEsbPMSG013000302RespEntityMapBody.put("mark_end_time", this.mark_end_time);
        }
        // 活动结束日期
        if (super.isNotEmpty(this.mark_end_date)) {
            mshopDockEsbPMSG013000302RespEntityMapBody.put("mark_end_date", this.mark_end_date);
        }
        // 活动加成时长
        if (super.isNotEmpty(this.mark_expire_date)) {
            mshopDockEsbPMSG013000302RespEntityMapBody.put("mark_expire_date", this.mark_expire_date);
        }
        // 营销活动说明
        if (super.isNotEmpty(this.mark_comment)) {
            mshopDockEsbPMSG013000302RespEntityMapBody.put("mark_comment", this.mark_comment);
        }
        // 营销对象
        if (super.isNotEmpty(this.mark_object)) {
            mshopDockEsbPMSG013000302RespEntityMapBody.put("mark_object", this.mark_object);
        }
        // 营销活动口号
        if (super.isNotEmpty(this.mark_slogan)) {
            mshopDockEsbPMSG013000302RespEntityMapBody.put("mark_slogan", this.mark_slogan);
        }
        // 营销活动规则
        if (super.isNotEmpty(this.mark_rule)) {
            mshopDockEsbPMSG013000302RespEntityMapBody.put("mark_rule", this.mark_rule);
        }
        mshopDockEsbPMSG013000302RespEntityMap.put("Head", super.getMshopDockEsbCommonEntityMap());
        mshopDockEsbPMSG013000302RespEntityMap.put("Body", mshopDockEsbPMSG013000302RespEntityMapBody);
		return mshopDockEsbPMSG013000302RespEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbPMSG013000302RespEntityMap(Map<String, Object> mshopDockEsbPMSG013000302RespEntityMap) {

        Map<String, Object> mshopDockEsbPMSG013000302RespEntityMapHead = (Map<String, Object>) mshopDockEsbPMSG013000302RespEntityMap.get("Head");
        Map<String, Object> mshopDockEsbPMSG013000302RespEntityMapBody = (Map<String, Object>) mshopDockEsbPMSG013000302RespEntityMap.get("Body");
        if (mshopDockEsbPMSG013000302RespEntityMapHead != null
        		&& !mshopDockEsbPMSG013000302RespEntityMapHead.isEmpty()
        		&& mshopDockEsbPMSG013000302RespEntityMapHead.size() > 0) {
            super.setMshopDockEsbCommonEntityMap(mshopDockEsbPMSG013000302RespEntityMapHead);
        }
        if (mshopDockEsbPMSG013000302RespEntityMapBody == null
        		|| mshopDockEsbPMSG013000302RespEntityMapBody.isEmpty()
        		|| mshopDockEsbPMSG013000302RespEntityMapBody.size() == 0) {
            return;
        }
        Map<String, Object> mshopDockEsbPMSG013000302RespEntityMapAppHead = (Map<String, Object>) mshopDockEsbPMSG013000302RespEntityMapBody.get("AppHead");
        if (mshopDockEsbPMSG013000302RespEntityMapAppHead != null
        		&& !mshopDockEsbPMSG013000302RespEntityMapAppHead.isEmpty()
        		&& mshopDockEsbPMSG013000302RespEntityMapAppHead.size() > 0) {
            super.setMshopDockEsbPMSCommonRespEntityMap(mshopDockEsbPMSG013000302RespEntityMapAppHead);
        }
        // 活动编号
        if (super.isNotEmpty(mshopDockEsbPMSG013000302RespEntityMapBody.get("mark_no"))) {
            this.mark_no = (String) mshopDockEsbPMSG013000302RespEntityMapBody.get("mark_no");
        }

        // 营销活动名称
        if (super.isNotEmpty(mshopDockEsbPMSG013000302RespEntityMapBody.get("mark_name"))) {
            this.mark_name = (String) mshopDockEsbPMSG013000302RespEntityMapBody.get("mark_name");
        }

        // 活动类型
        if (super.isNotEmpty(mshopDockEsbPMSG013000302RespEntityMapBody.get("mark_type"))) {
            this.mark_type = (String) mshopDockEsbPMSG013000302RespEntityMapBody.get("mark_type");
        }

        // 物料大类
        if (super.isNotEmpty(mshopDockEsbPMSG013000302RespEntityMapBody.get("mark_income_type"))) {
            this.mark_income_type = (String) mshopDockEsbPMSG013000302RespEntityMapBody.get("mark_income_type");
        }

        // 物料子类
        if (super.isNotEmpty(mshopDockEsbPMSG013000302RespEntityMapBody.get("mark_income_subtype"))) {
            this.mark_income_subtype = (String) mshopDockEsbPMSG013000302RespEntityMapBody.get("mark_income_subtype");
        }

        // 最高活动收益
        if (super.isNotEmpty(mshopDockEsbPMSG013000302RespEntityMapBody.get("mark_income_max"))) {
            this.mark_income_max = (String) mshopDockEsbPMSG013000302RespEntityMapBody.get("mark_income_max");
        }

        // 最低活动收益
        if (super.isNotEmpty(mshopDockEsbPMSG013000302RespEntityMapBody.get("mark_income_min"))) {
            this.mark_income_min = (String) mshopDockEsbPMSG013000302RespEntityMapBody.get("mark_income_min");
        }

        // 活动开始日期
        if (super.isNotEmpty(mshopDockEsbPMSG013000302RespEntityMapBody.get("mark_start_date"))) {
            this.mark_start_date = (String) mshopDockEsbPMSG013000302RespEntityMapBody.get("mark_start_date");
        }

        // 活动开始时间
        if (super.isNotEmpty(mshopDockEsbPMSG013000302RespEntityMapBody.get("mark_start_time"))) {
            this.mark_start_time = (String) mshopDockEsbPMSG013000302RespEntityMapBody.get("mark_start_time");
        }

        // 活动结束时间
        if (super.isNotEmpty(mshopDockEsbPMSG013000302RespEntityMapBody.get("mark_end_time"))) {
            this.mark_end_time = (String) mshopDockEsbPMSG013000302RespEntityMapBody.get("mark_end_time");
        }

        // 活动结束日期
        if (super.isNotEmpty(mshopDockEsbPMSG013000302RespEntityMapBody.get("mark_end_date"))) {
            this.mark_end_date = (String) mshopDockEsbPMSG013000302RespEntityMapBody.get("mark_end_date");
        }

        // 活动加成时长
        if (super.isNotEmpty(mshopDockEsbPMSG013000302RespEntityMapBody.get("mark_expire_date"))) {
            this.mark_expire_date = (String) mshopDockEsbPMSG013000302RespEntityMapBody.get("mark_expire_date");
        }

        // 营销活动说明
        if (super.isNotEmpty(mshopDockEsbPMSG013000302RespEntityMapBody.get("mark_comment"))) {
            this.mark_comment = (String) mshopDockEsbPMSG013000302RespEntityMapBody.get("mark_comment");
        }

        // 营销对象
        if (super.isNotEmpty(mshopDockEsbPMSG013000302RespEntityMapBody.get("mark_object"))) {
            this.mark_object = (String) mshopDockEsbPMSG013000302RespEntityMapBody.get("mark_object");
        }

        // 营销活动口号
        if (super.isNotEmpty(mshopDockEsbPMSG013000302RespEntityMapBody.get("mark_slogan"))) {
            this.mark_slogan = (String) mshopDockEsbPMSG013000302RespEntityMapBody.get("mark_slogan");
        }

        // 营销活动规则
        if (super.isNotEmpty(mshopDockEsbPMSG013000302RespEntityMapBody.get("mark_rule"))) {
            this.mark_rule = (String) mshopDockEsbPMSG013000302RespEntityMapBody.get("mark_rule");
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
        if (super.isNotEmpty(this.mark_name) && this.mark_name.length() > 64) {
            super.setMessage("该请求参数mark_name:[" + this.mark_name + "]超过规定最大长度（64位）！");
            return false;
        }
        if (super.isNotEmpty(this.mark_type) && this.mark_type.length() > 4) {
            super.setMessage("该请求参数mark_type:[" + this.mark_type + "]超过规定最大长度（4位）！");
            return false;
        }
        if (super.isNotEmpty(this.mark_income_type) && this.mark_income_type.length() > 10) {
            super.setMessage("该请求参数mark_income_type:[" + this.mark_income_type + "]超过规定最大长度（10位）！");
            return false;
        }
        if (super.isNotEmpty(this.mark_income_subtype) && this.mark_income_subtype.length() > 10) {
            super.setMessage("该请求参数mark_income_subtype:[" + this.mark_income_subtype + "]超过规定最大长度（10位）！");
            return false;
        }
        if (super.isNotEmpty(this.mark_income_max) && this.mark_income_max.length() > 18) {
            super.setMessage("该请求参数mark_income_max:[" + this.mark_income_max + "]超过规定最大长度（18位）！");
            return false;
        }
        if (super.isNotEmpty(this.mark_income_min) && this.mark_income_min.length() > 18) {
            super.setMessage("该请求参数mark_income_min:[" + this.mark_income_min + "]超过规定最大长度（18位）！");
            return false;
        }
        if (super.isNotEmpty(this.mark_start_date) && this.mark_start_date.length() > 8) {
            super.setMessage("该请求参数mark_start_date:[" + this.mark_start_date + "]超过规定最大长度（8位）！");
            return false;
        }
        if (super.isNotEmpty(this.mark_start_time) && this.mark_start_time.length() > 6) {
            super.setMessage("该请求参数mark_start_time:[" + this.mark_start_time + "]超过规定最大长度（6位）！");
            return false;
        }
        if (super.isNotEmpty(this.mark_end_time) && this.mark_end_time.length() > 6) {
            super.setMessage("该请求参数mark_end_time:[" + this.mark_end_time + "]超过规定最大长度（6位）！");
            return false;
        }
        if (super.isNotEmpty(this.mark_end_date) && this.mark_end_date.length() > 8) {
            super.setMessage("该请求参数mark_end_date:[" + this.mark_end_date + "]超过规定最大长度（8位）！");
            return false;
        }
        if (super.isNotEmpty(this.mark_expire_date) && this.mark_expire_date.length() > 4) {
            super.setMessage("该请求参数mark_expire_date:[" + this.mark_expire_date + "]超过规定最大长度（4位）！");
            return false;
        }
        if (super.isNotEmpty(this.mark_comment) && this.mark_comment.length() > 1024) {
            super.setMessage("该请求参数mark_comment:[" + this.mark_comment + "]超过规定最大长度（1024位）！");
            return false;
        }
        if (super.isNotEmpty(this.mark_object) && this.mark_object.length() > 32) {
            super.setMessage("该请求参数mark_object:[" + this.mark_object + "]超过规定最大长度（32位）！");
            return false;
        }
        if (super.isNotEmpty(this.mark_slogan) && this.mark_slogan.length() > 1024) {
            super.setMessage("该请求参数mark_slogan:[" + this.mark_slogan + "]超过规定最大长度（1024位）！");
            return false;
        }
        if (super.isNotEmpty(this.mark_rule) && this.mark_rule.length() > 1024) {
            super.setMessage("该请求参数mark_rule:[" + this.mark_rule + "]超过规定最大长度（1024位）！");
            return false;
        }
		return true;
	}

}
