package com.cn.lnrcc.mshop.dock.esb.entity.bss;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/**
 * @金信微金融--对接层--ESB代理--智能厅堂系统--填单信息维护--对公客户辅助信息预约预填--应答--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-C022002203-对公客户辅助信息预约预填V1.8.xlsx
 */
public class MshopDockEsbBSSC022002203RespEntity extends MshopDockEsbBSSCommonRespEntity implements Serializable {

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
	public Map<String, Object> getMshopDockEsbBSSC022002203RespEntityMap() {

		Map<String, Object> mshopDockEsbBSSC022002203RespEntityMap = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbBSSC022002203RespEntityMapBody = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbBSSC022002203RespEntityMapAppHead = super.getMshopDockEsbBSSCommonRespEntityMap();
        if (mshopDockEsbBSSC022002203RespEntityMapAppHead != null) {
            mshopDockEsbBSSC022002203RespEntityMapBody.put("AppHead", mshopDockEsbBSSC022002203RespEntityMapAppHead);
        }
        // 机构号
        if (super.isNotEmpty(this.ReserveBrno)) {
            mshopDockEsbBSSC022002203RespEntityMapBody.put("ReserveBrno", this.ReserveBrno);
        }
        // 预约日期
        if (super.isNotEmpty(this.ReserveDate)) {
            mshopDockEsbBSSC022002203RespEntityMapBody.put("ReserveDate", this.ReserveDate);
        }
        // 预约开始时间
        if (super.isNotEmpty(this.ReserveStartTime)) {
            mshopDockEsbBSSC022002203RespEntityMapBody.put("ReserveStartTime", this.ReserveStartTime);
        }
        // 预约结束时间
        if (super.isNotEmpty(this.ReserveEndTime)) {
            mshopDockEsbBSSC022002203RespEntityMapBody.put("ReserveEndTime", this.ReserveEndTime);
        }
        // 手机号
        if (super.isNotEmpty(this.ReserveTelNo)) {
            mshopDockEsbBSSC022002203RespEntityMapBody.put("ReserveTelNo", this.ReserveTelNo);
        }
        // 预约码
        if (super.isNotEmpty(this.ReserveId)) {
            mshopDockEsbBSSC022002203RespEntityMapBody.put("ReserveId", this.ReserveId);
        }
        mshopDockEsbBSSC022002203RespEntityMap.put("Head", super.getMshopDockEsbCommonEntityMap());
        mshopDockEsbBSSC022002203RespEntityMap.put("Body", mshopDockEsbBSSC022002203RespEntityMapBody);
		return mshopDockEsbBSSC022002203RespEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbBSSC022002203RespEntityMap(Map<String, Object> mshopDockEsbBSSC022002203RespEntityMap) {

        Map<String, Object> mshopDockEsbBSSC022002203RespEntityMapHead = (Map<String, Object>) mshopDockEsbBSSC022002203RespEntityMap.get("Head");
        Map<String, Object> mshopDockEsbBSSC022002203RespEntityMapBody = (Map<String, Object>) mshopDockEsbBSSC022002203RespEntityMap.get("Body");
        if (mshopDockEsbBSSC022002203RespEntityMapHead != null
        		&& !mshopDockEsbBSSC022002203RespEntityMapHead.isEmpty()
        		&& mshopDockEsbBSSC022002203RespEntityMapHead.size() > 0) {
            super.setMshopDockEsbCommonEntityMap(mshopDockEsbBSSC022002203RespEntityMapHead);
        }
        if (mshopDockEsbBSSC022002203RespEntityMapBody == null
        		|| mshopDockEsbBSSC022002203RespEntityMapBody.isEmpty()
        		|| mshopDockEsbBSSC022002203RespEntityMapBody.size() == 0) {
            return;
        }
        Map<String, Object> mshopDockEsbBSSC022002203RespEntityMapAppHead = (Map<String, Object>) mshopDockEsbBSSC022002203RespEntityMapBody.get("AppHead");
        if (mshopDockEsbBSSC022002203RespEntityMapAppHead != null) {
            super.setMshopDockEsbBSSCommonRespEntityMap(mshopDockEsbBSSC022002203RespEntityMapAppHead);
        }
        // 机构号
        if (super.isNotEmpty(mshopDockEsbBSSC022002203RespEntityMapBody.get("ReserveBrno"))) {
            this.ReserveBrno = (String) mshopDockEsbBSSC022002203RespEntityMapBody.get("ReserveBrno");
        }

        // 预约日期
        if (super.isNotEmpty(mshopDockEsbBSSC022002203RespEntityMapBody.get("ReserveDate"))) {
            this.ReserveDate = (String) mshopDockEsbBSSC022002203RespEntityMapBody.get("ReserveDate");
        }

        // 预约开始时间
        if (super.isNotEmpty(mshopDockEsbBSSC022002203RespEntityMapBody.get("ReserveStartTime"))) {
            this.ReserveStartTime = (String) mshopDockEsbBSSC022002203RespEntityMapBody.get("ReserveStartTime");
        }

        // 预约结束时间
        if (super.isNotEmpty(mshopDockEsbBSSC022002203RespEntityMapBody.get("ReserveEndTime"))) {
            this.ReserveEndTime = (String) mshopDockEsbBSSC022002203RespEntityMapBody.get("ReserveEndTime");
        }

        // 手机号
        if (super.isNotEmpty(mshopDockEsbBSSC022002203RespEntityMapBody.get("ReserveTelNo"))) {
            this.ReserveTelNo = (String) mshopDockEsbBSSC022002203RespEntityMapBody.get("ReserveTelNo");
        }

        // 预约码
        if (super.isNotEmpty(mshopDockEsbBSSC022002203RespEntityMapBody.get("ReserveId"))) {
            this.ReserveId = (String) mshopDockEsbBSSC022002203RespEntityMapBody.get("ReserveId");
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
        if (super.isNotEmpty(this.ReserveBrno) && this.ReserveBrno.length() > 10) {
            super.setMessage("该请求参数ReserveBrno:[" + this.ReserveBrno + "]超过规定最大长度（10位）！");
            return false;
        }
        if (super.isNotEmpty(this.ReserveDate) && this.ReserveDate.length() > 32) {
            super.setMessage("该请求参数ReserveDate:[" + this.ReserveDate + "]超过规定最大长度（32位）！");
            return false;
        }
        if (super.isNotEmpty(this.ReserveStartTime) && this.ReserveStartTime.length() > 60) {
            super.setMessage("该请求参数ReserveStartTime:[" + this.ReserveStartTime + "]超过规定最大长度（60位）！");
            return false;
        }
        if (super.isNotEmpty(this.ReserveEndTime) && this.ReserveEndTime.length() > 60) {
            super.setMessage("该请求参数ReserveEndTime:[" + this.ReserveEndTime + "]超过规定最大长度（60位）！");
            return false;
        }
        if (super.isNotEmpty(this.ReserveTelNo) && this.ReserveTelNo.length() > 20) {
            super.setMessage("该请求参数ReserveTelNo:[" + this.ReserveTelNo + "]超过规定最大长度（20位）！");
            return false;
        }
        if (super.isNotEmpty(this.ReserveId) && this.ReserveId.length() > 16) {
            super.setMessage("该请求参数ReserveId:[" + this.ReserveId + "]超过规定最大长度（16位）！");
            return false;
        }
		return true;
	}

}
