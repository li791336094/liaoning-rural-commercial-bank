package com.cn.lnrcc.mshop.dock.esb.entity.bss;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/**
 * @金信微金融--对接层--ESB代理--智能厅堂系统--填单信息维护--对公填单预约登记--应答--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-C022002202-对公填单预约登记V1.0.xlsx
 */
public class MshopDockEsbBSSC022002202RespEntity extends MshopDockEsbBSSCommonRespEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 机构号 */
    private String ReserveBrno = null;

    /** 预约日期 */
    private String ReserveDate = null;

    /** 预约开始时间 */
    private String ReserveStartTime = null;

    /** 预约结束时间 */
    private String ReserveEndTime = null;

    /** 手机号 */
    private String ReserveTelNo = null;

    /** 预约码 */
    private String ReserveId = null;

    /** 提示信息 */
    private String HintMessage = null;

    /** 提示结尾 */
    private String HintEnd = null;

	/**
	 * @return 机构号
	 */
	public String getReserveBrno() {
		return this.ReserveBrno;
	}

	/**
	 * @param 机构号
	 */
	public void setReserveBrno(String ReserveBrno) {
		this.ReserveBrno = ReserveBrno;
	}

	/**
	 * @return 预约日期
	 */
	public String getReserveDate() {
		return this.ReserveDate;
	}

	/**
	 * @param 预约日期
	 */
	public void setReserveDate(String ReserveDate) {
		this.ReserveDate = ReserveDate;
	}

	/**
	 * @return 预约开始时间
	 */
	public String getReserveStartTime() {
		return this.ReserveStartTime;
	}

	/**
	 * @param 预约开始时间
	 */
	public void setReserveStartTime(String ReserveStartTime) {
		this.ReserveStartTime = ReserveStartTime;
	}

	/**
	 * @return 预约结束时间
	 */
	public String getReserveEndTime() {
		return this.ReserveEndTime;
	}

	/**
	 * @param 预约结束时间
	 */
	public void setReserveEndTime(String ReserveEndTime) {
		this.ReserveEndTime = ReserveEndTime;
	}

	/**
	 * @return 手机号
	 */
	public String getReserveTelNo() {
		return this.ReserveTelNo;
	}

	/**
	 * @param 手机号
	 */
	public void setReserveTelNo(String ReserveTelNo) {
		this.ReserveTelNo = ReserveTelNo;
	}

	/**
	 * @return 预约码
	 */
	public String getReserveId() {
		return this.ReserveId;
	}

	/**
	 * @param 预约码
	 */
	public void setReserveId(String ReserveId) {
		this.ReserveId = ReserveId;
	}

	/**
	 * @return 提示信息
	 */
	public String getHintMessage() {
		return this.HintMessage;
	}

	/**
	 * @param 提示信息
	 */
	public void setHintMessage(String HintMessage) {
		this.HintMessage = HintMessage;
	}

	/**
	 * @return 提示结尾
	 */
	public String getHintEnd() {
		return this.HintEnd;
	}

	/**
	 * @param 提示结尾
	 */
	public void setHintEnd(String HintEnd) {
		this.HintEnd = HintEnd;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbBSSC022002202RespEntityMap() {

		Map<String, Object> mshopDockEsbBSSC022002202RespEntityMap = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbBSSC022002202RespEntityMapBody = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbBSSC022002202RespEntityMapAppHead = super.getMshopDockEsbBSSCommonRespEntityMap();
        if (mshopDockEsbBSSC022002202RespEntityMapAppHead != null) {
            mshopDockEsbBSSC022002202RespEntityMapBody.put("AppHead", mshopDockEsbBSSC022002202RespEntityMapAppHead);
        }
        // 机构号
        if (super.isNotEmpty(this.ReserveBrno)) {
            mshopDockEsbBSSC022002202RespEntityMapBody.put("ReserveBrno", this.ReserveBrno);
        }
        // 预约日期
        if (super.isNotEmpty(this.ReserveDate)) {
            mshopDockEsbBSSC022002202RespEntityMapBody.put("ReserveDate", this.ReserveDate);
        }
        // 预约开始时间
        if (super.isNotEmpty(this.ReserveStartTime)) {
            mshopDockEsbBSSC022002202RespEntityMapBody.put("ReserveStartTime", this.ReserveStartTime);
        }
        // 预约结束时间
        if (super.isNotEmpty(this.ReserveEndTime)) {
            mshopDockEsbBSSC022002202RespEntityMapBody.put("ReserveEndTime", this.ReserveEndTime);
        }
        // 手机号
        if (super.isNotEmpty(this.ReserveTelNo)) {
            mshopDockEsbBSSC022002202RespEntityMapBody.put("ReserveTelNo", this.ReserveTelNo);
        }
        // 预约码
        if (super.isNotEmpty(this.ReserveId)) {
            mshopDockEsbBSSC022002202RespEntityMapBody.put("ReserveId", this.ReserveId);
        }
        // 提示信息
        if (super.isNotEmpty(this.HintMessage)) {
            mshopDockEsbBSSC022002202RespEntityMapBody.put("HintMessage", this.HintMessage);
        }
        // 提示结尾
        if (super.isNotEmpty(this.HintEnd)) {
            mshopDockEsbBSSC022002202RespEntityMapBody.put("HintEnd", this.HintEnd);
        }
        mshopDockEsbBSSC022002202RespEntityMap.put("Head", super.getMshopDockEsbCommonEntityMap());
        mshopDockEsbBSSC022002202RespEntityMap.put("Body", mshopDockEsbBSSC022002202RespEntityMapBody);
		return mshopDockEsbBSSC022002202RespEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbBSSC022002202RespEntityMap(Map<String, Object> mshopDockEsbBSSC022002202RespEntityMap) {

        Map<String, Object> mshopDockEsbBSSC022002202RespEntityMapHead = (Map<String, Object>) mshopDockEsbBSSC022002202RespEntityMap.get("Head");
        Map<String, Object> mshopDockEsbBSSC022002202RespEntityMapBody = (Map<String, Object>) mshopDockEsbBSSC022002202RespEntityMap.get("Body");
        if (mshopDockEsbBSSC022002202RespEntityMapHead != null
        		&& !mshopDockEsbBSSC022002202RespEntityMapHead.isEmpty()
        		&& mshopDockEsbBSSC022002202RespEntityMapHead.size() > 0) {
            super.setMshopDockEsbCommonEntityMap(mshopDockEsbBSSC022002202RespEntityMapHead);
        }
        if (mshopDockEsbBSSC022002202RespEntityMapBody == null
        		|| mshopDockEsbBSSC022002202RespEntityMapBody.isEmpty()
        		|| mshopDockEsbBSSC022002202RespEntityMapBody.size() == 0) {
            return;
        }
        Map<String, Object> mshopDockEsbBSSC022002202RespEntityMapAppHead = (Map<String, Object>) mshopDockEsbBSSC022002202RespEntityMapBody.get("AppHead");
        if (mshopDockEsbBSSC022002202RespEntityMapAppHead != null) {
            super.setMshopDockEsbBSSCommonRespEntityMap(mshopDockEsbBSSC022002202RespEntityMapAppHead);
        }
        // 机构号
        if (super.isNotEmpty(mshopDockEsbBSSC022002202RespEntityMapBody.get("ReserveBrno"))) {
            this.ReserveBrno = (String) mshopDockEsbBSSC022002202RespEntityMapBody.get("ReserveBrno");
        }

        // 预约日期
        if (super.isNotEmpty(mshopDockEsbBSSC022002202RespEntityMapBody.get("ReserveDate"))) {
            this.ReserveDate = (String) mshopDockEsbBSSC022002202RespEntityMapBody.get("ReserveDate");
        }

        // 预约开始时间
        if (super.isNotEmpty(mshopDockEsbBSSC022002202RespEntityMapBody.get("ReserveStartTime"))) {
            this.ReserveStartTime = (String) mshopDockEsbBSSC022002202RespEntityMapBody.get("ReserveStartTime");
        }

        // 预约结束时间
        if (super.isNotEmpty(mshopDockEsbBSSC022002202RespEntityMapBody.get("ReserveEndTime"))) {
            this.ReserveEndTime = (String) mshopDockEsbBSSC022002202RespEntityMapBody.get("ReserveEndTime");
        }

        // 手机号
        if (super.isNotEmpty(mshopDockEsbBSSC022002202RespEntityMapBody.get("ReserveTelNo"))) {
            this.ReserveTelNo = (String) mshopDockEsbBSSC022002202RespEntityMapBody.get("ReserveTelNo");
        }

        // 预约码
        if (super.isNotEmpty(mshopDockEsbBSSC022002202RespEntityMapBody.get("ReserveId"))) {
            this.ReserveId = (String) mshopDockEsbBSSC022002202RespEntityMapBody.get("ReserveId");
        }

        // 提示信息
        if (super.isNotEmpty(mshopDockEsbBSSC022002202RespEntityMapBody.get("HintMessage"))) {
            this.HintMessage = (String) mshopDockEsbBSSC022002202RespEntityMapBody.get("HintMessage");
        }

        // 提示结尾
        if (super.isNotEmpty(mshopDockEsbBSSC022002202RespEntityMapBody.get("HintEnd"))) {
            this.HintEnd = (String) mshopDockEsbBSSC022002202RespEntityMapBody.get("HintEnd");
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
        if (super.isNotEmpty(this.ReserveBrno) && this.ReserveBrno.length() > 11) {
            super.setMessage("该请求参数ReserveBrno:[" + this.ReserveBrno + "]超过规定最大长度（11位）！");
            return false;
        }
        if (super.isNotEmpty(this.ReserveDate) && this.ReserveDate.length() > 32) {
            super.setMessage("该请求参数ReserveDate:[" + this.ReserveDate + "]超过规定最大长度（32位）！");
            return false;
        }
        if (super.isNotEmpty(this.ReserveStartTime) && this.ReserveStartTime.length() > 32) {
            super.setMessage("该请求参数ReserveStartTime:[" + this.ReserveStartTime + "]超过规定最大长度（32位）！");
            return false;
        }
        if (super.isNotEmpty(this.ReserveEndTime) && this.ReserveEndTime.length() > 32) {
            super.setMessage("该请求参数ReserveEndTime:[" + this.ReserveEndTime + "]超过规定最大长度（32位）！");
            return false;
        }
        if (super.isNotEmpty(this.ReserveTelNo) && this.ReserveTelNo.length() > 32) {
            super.setMessage("该请求参数ReserveTelNo:[" + this.ReserveTelNo + "]超过规定最大长度（32位）！");
            return false;
        }
        if (super.isNotEmpty(this.ReserveId) && this.ReserveId.length() > 32) {
            super.setMessage("该请求参数ReserveId:[" + this.ReserveId + "]超过规定最大长度（32位）！");
            return false;
        }
        if (super.isNotEmpty(this.HintMessage) && this.HintMessage.length() > 9999) {
            super.setMessage("该请求参数HintMessage:[" + this.HintMessage + "]超过规定最大长度（9999位）！");
            return false;
        }
        if (super.isNotEmpty(this.HintEnd) && this.HintEnd.length() > 9999) {
            super.setMessage("该请求参数HintEnd:[" + this.HintEnd + "]超过规定最大长度（9999位）！");
            return false;
        }
		return true;
	}

}
