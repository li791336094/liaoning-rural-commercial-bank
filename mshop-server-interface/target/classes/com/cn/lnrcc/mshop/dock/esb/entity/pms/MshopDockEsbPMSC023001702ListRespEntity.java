package com.cn.lnrcc.mshop.dock.esb.entity.pms;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import com.cn.lnrcc.framework.entity.BaseEntity;

/**
 * @金信微金融--对接服务层--ESB代理--产品营销平台--客户活动信息查询--客户参与活动查询--循环体--应答--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-C023001702-客户参与活动查询V1.2.xlsx
 */
public class MshopDockEsbPMSC023001702ListRespEntity extends BaseEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 活动编号 */
    private String mark_no = null;

    /** 活动名称 */
    private String mark_name = null;

    /** 活动状态 */
    private String status = null;

    /** 活动参与渠道 */
    private String mark_channel = null;

    /** 活动开始日期 */
    private String mark_start_date = null;

    /** 活动开始时间 */
    private String mark_start_time = null;

    /** 活动结束日期 */
    private String mark_end_date = null;

    /** 活动结束时间 */
    private String mark_end_time = null;

    /** 口号 */
    private String mark_slogan = null;

    /** 活动类型 */
    private String mark_type = null;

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
	 * @return 活动名称
	 */
	public String getMark_name() {
		return this.mark_name;
	}

	/**
	 * @param 活动名称
	 */
	public void setMark_name(String mark_name) {
		this.mark_name = mark_name;
	}

	/**
	 * @return 活动状态
	 */
	public String getStatus() {
		return this.status;
	}

	/**
	 * @param 活动状态
	 */
	public void setStatus(String status) {
		this.status = status;
	}

	/**
	 * @return 活动参与渠道
	 */
	public String getMark_channel() {
		return this.mark_channel;
	}

	/**
	 * @param 活动参与渠道
	 */
	public void setMark_channel(String mark_channel) {
		this.mark_channel = mark_channel;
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
	 * @return 口号
	 */
	public String getMark_slogan() {
		return this.mark_slogan;
	}

	/**
	 * @param 口号
	 */
	public void setMark_slogan(String mark_slogan) {
		this.mark_slogan = mark_slogan;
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
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbPMSC023001702ListRespEntityMap() {

		Map<String, Object> mshopDockEsbPMSC023001702ListRespEntityMap = new HashMap<String, Object>();
        // 活动编号
        if (super.isNotEmpty(this.mark_no)) {
            mshopDockEsbPMSC023001702ListRespEntityMap.put("mark_no", this.mark_no);
        }
        // 活动名称
        if (super.isNotEmpty(this.mark_name)) {
            mshopDockEsbPMSC023001702ListRespEntityMap.put("mark_name", this.mark_name);
        }
        // 活动状态
        if (super.isNotEmpty(this.status)) {
            mshopDockEsbPMSC023001702ListRespEntityMap.put("status", this.status);
        }
        // 活动参与渠道
        if (super.isNotEmpty(this.mark_channel)) {
            mshopDockEsbPMSC023001702ListRespEntityMap.put("mark_channel", this.mark_channel);
        }
        // 活动开始日期
        if (super.isNotEmpty(this.mark_start_date)) {
            mshopDockEsbPMSC023001702ListRespEntityMap.put("mark_start_date", this.mark_start_date);
        }
        // 活动开始时间
        if (super.isNotEmpty(this.mark_start_time)) {
            mshopDockEsbPMSC023001702ListRespEntityMap.put("mark_start_time", this.mark_start_time);
        }
        // 活动结束日期
        if (super.isNotEmpty(this.mark_end_date)) {
            mshopDockEsbPMSC023001702ListRespEntityMap.put("mark_end_date", this.mark_end_date);
        }
        // 活动结束时间
        if (super.isNotEmpty(this.mark_end_time)) {
            mshopDockEsbPMSC023001702ListRespEntityMap.put("mark_end_time", this.mark_end_time);
        }
        // 口号
        if (super.isNotEmpty(this.mark_slogan)) {
            mshopDockEsbPMSC023001702ListRespEntityMap.put("mark_slogan", this.mark_slogan);
        }
        // 活动类型
        if (super.isNotEmpty(this.mark_type)) {
            mshopDockEsbPMSC023001702ListRespEntityMap.put("mark_type", this.mark_type);
        }
		return mshopDockEsbPMSC023001702ListRespEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbPMSC023001702ListRespEntityMap(Map<String, Object> mshopDockEsbPMSC023001702ListRespEntityMap) {

        // 活动编号
        if (super.isNotEmpty(mshopDockEsbPMSC023001702ListRespEntityMap.get("mark_no"))) {
            this.mark_no = (String) mshopDockEsbPMSC023001702ListRespEntityMap.get("mark_no");
        }

        // 活动名称
        if (super.isNotEmpty(mshopDockEsbPMSC023001702ListRespEntityMap.get("mark_name"))) {
            this.mark_name = (String) mshopDockEsbPMSC023001702ListRespEntityMap.get("mark_name");
        }

        // 活动状态
        if (super.isNotEmpty(mshopDockEsbPMSC023001702ListRespEntityMap.get("status"))) {
            this.status = (String) mshopDockEsbPMSC023001702ListRespEntityMap.get("status");
        }

        // 活动参与渠道
        if (super.isNotEmpty(mshopDockEsbPMSC023001702ListRespEntityMap.get("mark_channel"))) {
            this.mark_channel = (String) mshopDockEsbPMSC023001702ListRespEntityMap.get("mark_channel");
        }

        // 活动开始日期
        if (super.isNotEmpty(mshopDockEsbPMSC023001702ListRespEntityMap.get("mark_start_date"))) {
            this.mark_start_date = (String) mshopDockEsbPMSC023001702ListRespEntityMap.get("mark_start_date");
        }

        // 活动开始时间
        if (super.isNotEmpty(mshopDockEsbPMSC023001702ListRespEntityMap.get("mark_start_time"))) {
            this.mark_start_time = (String) mshopDockEsbPMSC023001702ListRespEntityMap.get("mark_start_time");
        }

        // 活动结束日期
        if (super.isNotEmpty(mshopDockEsbPMSC023001702ListRespEntityMap.get("mark_end_date"))) {
            this.mark_end_date = (String) mshopDockEsbPMSC023001702ListRespEntityMap.get("mark_end_date");
        }

        // 活动结束时间
        if (super.isNotEmpty(mshopDockEsbPMSC023001702ListRespEntityMap.get("mark_end_time"))) {
            this.mark_end_time = (String) mshopDockEsbPMSC023001702ListRespEntityMap.get("mark_end_time");
        }

        // 口号
        if (super.isNotEmpty(mshopDockEsbPMSC023001702ListRespEntityMap.get("mark_slogan"))) {
            this.mark_slogan = (String) mshopDockEsbPMSC023001702ListRespEntityMap.get("mark_slogan");
        }

        // 活动类型
        if (super.isNotEmpty(mshopDockEsbPMSC023001702ListRespEntityMap.get("mark_type"))) {
            this.mark_type = (String) mshopDockEsbPMSC023001702ListRespEntityMap.get("mark_type");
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
        if (super.isNotEmpty(this.status) && this.status.length() > 2) {
            super.setMessage("该请求参数status:[" + this.status + "]超过规定最大长度（2位）！");
            return false;
        }
        if (super.isNotEmpty(this.mark_channel) && this.mark_channel.length() > 12) {
            super.setMessage("该请求参数mark_channel:[" + this.mark_channel + "]超过规定最大长度（12位）！");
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
        if (super.isNotEmpty(this.mark_end_date) && this.mark_end_date.length() > 8) {
            super.setMessage("该请求参数mark_end_date:[" + this.mark_end_date + "]超过规定最大长度（8位）！");
            return false;
        }
        if (super.isNotEmpty(this.mark_end_time) && this.mark_end_time.length() > 6) {
            super.setMessage("该请求参数mark_end_time:[" + this.mark_end_time + "]超过规定最大长度（6位）！");
            return false;
        }
        if (super.isNotEmpty(this.mark_slogan) && this.mark_slogan.length() > 120) {
            super.setMessage("该请求参数mark_slogan:[" + this.mark_slogan + "]超过规定最大长度（120位）！");
            return false;
        }
        if (super.isNotEmpty(this.mark_type) && this.mark_type.length() > 4) {
            super.setMessage("该请求参数mark_type:[" + this.mark_type + "]超过规定最大长度（4位）！");
            return false;
        }
		return true;
	}

}
