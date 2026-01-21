package com.cn.lnrcc.mshop.dock.esb.entity.bss;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/**
 * @金信微金融--对接层--ESB代理--智能厅堂系统--填单信息维护--个人填单登记--应答--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-C022002201-个人填单登记V1.0.xlsx
 */
public class MshopDockEsbBSSC022002201RespEntity extends MshopDockEsbBSSCommonRespEntity implements Serializable {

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
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbBSSC022002201RespEntityMap() {

		Map<String, Object> mshopDockEsbBSSC022002201RespEntityMap = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbBSSC022002201RespEntityMapBody = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbBSSC022002201RespEntityMapAppHead = super.getMshopDockEsbBSSCommonRespEntityMap();
        if (mshopDockEsbBSSC022002201RespEntityMapAppHead != null) {
            mshopDockEsbBSSC022002201RespEntityMapBody.put("AppHead", mshopDockEsbBSSC022002201RespEntityMapAppHead);
        }
        // 机构号
        if (super.isNotEmpty(this.ReserveBrno)) {
            mshopDockEsbBSSC022002201RespEntityMapBody.put("ReserveBrno", this.ReserveBrno);
        }
        // 预约日期
        if (super.isNotEmpty(this.ReserveDate)) {
            mshopDockEsbBSSC022002201RespEntityMapBody.put("ReserveDate", this.ReserveDate);
        }
        // 预约开始时间
        if (super.isNotEmpty(this.ReserveStartTime)) {
            mshopDockEsbBSSC022002201RespEntityMapBody.put("ReserveStartTime", this.ReserveStartTime);
        }
        // 预约结束时间
        if (super.isNotEmpty(this.ReserveEndTime)) {
            mshopDockEsbBSSC022002201RespEntityMapBody.put("ReserveEndTime", this.ReserveEndTime);
        }
        // 手机号
        if (super.isNotEmpty(this.ReserveTelNo)) {
            mshopDockEsbBSSC022002201RespEntityMapBody.put("ReserveTelNo", this.ReserveTelNo);
        }
        // 预约码
        if (super.isNotEmpty(this.ReserveId)) {
            mshopDockEsbBSSC022002201RespEntityMapBody.put("ReserveId", this.ReserveId);
        }
        mshopDockEsbBSSC022002201RespEntityMap.put("Head", super.getMshopDockEsbCommonEntityMap());
        mshopDockEsbBSSC022002201RespEntityMap.put("Body", mshopDockEsbBSSC022002201RespEntityMapBody);
		return mshopDockEsbBSSC022002201RespEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbBSSC022002201RespEntityMap(Map<String, Object> mshopDockEsbBSSC022002201RespEntityMap) {

        Map<String, Object> mshopDockEsbBSSC022002201RespEntityMapHead = (Map<String, Object>) mshopDockEsbBSSC022002201RespEntityMap.get("Head");
        Map<String, Object> mshopDockEsbBSSC022002201RespEntityMapBody = (Map<String, Object>) mshopDockEsbBSSC022002201RespEntityMap.get("Body");
        if (mshopDockEsbBSSC022002201RespEntityMapHead != null
        		&& !mshopDockEsbBSSC022002201RespEntityMapHead.isEmpty()
        		&& mshopDockEsbBSSC022002201RespEntityMapHead.size() > 0) {
            super.setMshopDockEsbCommonEntityMap(mshopDockEsbBSSC022002201RespEntityMapHead);
        }
        if (mshopDockEsbBSSC022002201RespEntityMapBody == null
        		|| mshopDockEsbBSSC022002201RespEntityMapBody.isEmpty()
        		|| mshopDockEsbBSSC022002201RespEntityMapBody.size() == 0) {
            return;
        }
        Map<String, Object> mshopDockEsbBSSC022002201RespEntityMapAppHead = (Map<String, Object>) mshopDockEsbBSSC022002201RespEntityMapBody.get("AppHead");
        if (mshopDockEsbBSSC022002201RespEntityMapAppHead != null) {
            super.setMshopDockEsbBSSCommonRespEntityMap(mshopDockEsbBSSC022002201RespEntityMapAppHead);
        }
        // 机构号
        if (super.isNotEmpty(mshopDockEsbBSSC022002201RespEntityMapBody.get("ReserveBrno"))) {
            this.ReserveBrno = (String) mshopDockEsbBSSC022002201RespEntityMapBody.get("ReserveBrno");
        }

        // 预约日期
        if (super.isNotEmpty(mshopDockEsbBSSC022002201RespEntityMapBody.get("ReserveDate"))) {
            this.ReserveDate = (String) mshopDockEsbBSSC022002201RespEntityMapBody.get("ReserveDate");
        }

        // 预约开始时间
        if (super.isNotEmpty(mshopDockEsbBSSC022002201RespEntityMapBody.get("ReserveStartTime"))) {
            this.ReserveStartTime = (String) mshopDockEsbBSSC022002201RespEntityMapBody.get("ReserveStartTime");
        }

        // 预约结束时间
        if (super.isNotEmpty(mshopDockEsbBSSC022002201RespEntityMapBody.get("ReserveEndTime"))) {
            this.ReserveEndTime = (String) mshopDockEsbBSSC022002201RespEntityMapBody.get("ReserveEndTime");
        }

        // 手机号
        if (super.isNotEmpty(mshopDockEsbBSSC022002201RespEntityMapBody.get("ReserveTelNo"))) {
            this.ReserveTelNo = (String) mshopDockEsbBSSC022002201RespEntityMapBody.get("ReserveTelNo");
        }

        // 预约码
        if (super.isNotEmpty(mshopDockEsbBSSC022002201RespEntityMapBody.get("ReserveId"))) {
            this.ReserveId = (String) mshopDockEsbBSSC022002201RespEntityMapBody.get("ReserveId");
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
		return true;
	}

}
