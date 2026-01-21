package com.cn.lnrcc.mshop.dock.esb.entity.pms;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import com.cn.lnrcc.framework.entity.BaseEntity;

/**
 * @金信微金融--对接服务层--ESB代理--产品营销平台--活动信息查询--营销平台活动信息查询--循环体--应答--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-G013000301-营销平台活动信息查询V1.4.xlsx
 */
public class MshopDockEsbPMSG013000301ListRespEntity extends BaseEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 营销活动编号 */
    private String mark_no = null;

    /** 营销活动名称 */
    private String mark_name = null;

    /** 活动类型 */
    private String mark_type = null;

    /** 活动开始日期 */
    private String mark_start_date = null;

    /** 活动结束日期 */
    private String mark_end_date = null;

    /** 活动开始时间 */
    private String mark_start_time = null;

    /** 活动结束时间 */
    private String mark_end_time = null;

    /** 活动口号 */
    private String mark_slogan = null;

	/**
	 * @return 营销活动编号
	 */
	public String getMark_no() {
		return this.mark_no;
	}

	/**
	 * @param 营销活动编号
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
	 * @return 活动口号
	 */
	public String getMark_slogan() {
		return this.mark_slogan;
	}

	/**
	 * @param 活动口号
	 */
	public void setMark_slogan(String mark_slogan) {
		this.mark_slogan = mark_slogan;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbPMSG013000301ListRespEntityMap() {

		Map<String, Object> mshopDockEsbPMSG013000301ListRespEntityMap = new HashMap<String, Object>();
        // 营销活动编号
        if (super.isNotEmpty(this.mark_no)) {
            mshopDockEsbPMSG013000301ListRespEntityMap.put("mark_no", this.mark_no);
        }
        // 营销活动名称
        if (super.isNotEmpty(this.mark_name)) {
            mshopDockEsbPMSG013000301ListRespEntityMap.put("mark_name", this.mark_name);
        }
        // 活动类型
        if (super.isNotEmpty(this.mark_type)) {
            mshopDockEsbPMSG013000301ListRespEntityMap.put("mark_type", this.mark_type);
        }
        // 活动开始日期
        if (super.isNotEmpty(this.mark_start_date)) {
            mshopDockEsbPMSG013000301ListRespEntityMap.put("mark_start_date", this.mark_start_date);
        }
        // 活动结束日期
        if (super.isNotEmpty(this.mark_end_date)) {
            mshopDockEsbPMSG013000301ListRespEntityMap.put("mark_end_date", this.mark_end_date);
        }
        // 活动开始时间
        if (super.isNotEmpty(this.mark_start_time)) {
            mshopDockEsbPMSG013000301ListRespEntityMap.put("mark_start_time", this.mark_start_time);
        }
        // 活动结束时间
        if (super.isNotEmpty(this.mark_end_time)) {
            mshopDockEsbPMSG013000301ListRespEntityMap.put("mark_end_time", this.mark_end_time);
        }
        // 活动口号
        if (super.isNotEmpty(this.mark_slogan)) {
            mshopDockEsbPMSG013000301ListRespEntityMap.put("mark_slogan", this.mark_slogan);
        }
		return mshopDockEsbPMSG013000301ListRespEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbPMSG013000301ListRespEntityMap(Map<String, Object> mshopDockEsbPMSG013000301ListRespEntityMap) {

        // 营销活动编号
        if (super.isNotEmpty(mshopDockEsbPMSG013000301ListRespEntityMap.get("mark_no"))) {
            this.mark_no = (String) mshopDockEsbPMSG013000301ListRespEntityMap.get("mark_no");
        }

        // 营销活动名称
        if (super.isNotEmpty(mshopDockEsbPMSG013000301ListRespEntityMap.get("mark_name"))) {
            this.mark_name = (String) mshopDockEsbPMSG013000301ListRespEntityMap.get("mark_name");
        }

        // 活动类型
        if (super.isNotEmpty(mshopDockEsbPMSG013000301ListRespEntityMap.get("mark_type"))) {
            this.mark_type = (String) mshopDockEsbPMSG013000301ListRespEntityMap.get("mark_type");
        }

        // 活动开始日期
        if (super.isNotEmpty(mshopDockEsbPMSG013000301ListRespEntityMap.get("mark_start_date"))) {
            this.mark_start_date = (String) mshopDockEsbPMSG013000301ListRespEntityMap.get("mark_start_date");
        }

        // 活动结束日期
        if (super.isNotEmpty(mshopDockEsbPMSG013000301ListRespEntityMap.get("mark_end_date"))) {
            this.mark_end_date = (String) mshopDockEsbPMSG013000301ListRespEntityMap.get("mark_end_date");
        }

        // 活动开始时间
        if (super.isNotEmpty(mshopDockEsbPMSG013000301ListRespEntityMap.get("mark_start_time"))) {
            this.mark_start_time = (String) mshopDockEsbPMSG013000301ListRespEntityMap.get("mark_start_time");
        }

        // 活动结束时间
        if (super.isNotEmpty(mshopDockEsbPMSG013000301ListRespEntityMap.get("mark_end_time"))) {
            this.mark_end_time = (String) mshopDockEsbPMSG013000301ListRespEntityMap.get("mark_end_time");
        }

        // 活动口号
        if (super.isNotEmpty(mshopDockEsbPMSG013000301ListRespEntityMap.get("mark_slogan"))) {
            this.mark_slogan = (String) mshopDockEsbPMSG013000301ListRespEntityMap.get("mark_slogan");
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
        if (super.isNotEmpty(this.mark_start_date) && this.mark_start_date.length() > 8) {
            super.setMessage("该请求参数mark_start_date:[" + this.mark_start_date + "]超过规定最大长度（8位）！");
            return false;
        }
        if (super.isNotEmpty(this.mark_end_date) && this.mark_end_date.length() > 8) {
            super.setMessage("该请求参数mark_end_date:[" + this.mark_end_date + "]超过规定最大长度（8位）！");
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
        if (super.isNotEmpty(this.mark_slogan) && this.mark_slogan.length() > 1024) {
            super.setMessage("该请求参数mark_slogan:[" + this.mark_slogan + "]超过规定最大长度（1024位）！");
            return false;
        }
		return true;
	}

}
