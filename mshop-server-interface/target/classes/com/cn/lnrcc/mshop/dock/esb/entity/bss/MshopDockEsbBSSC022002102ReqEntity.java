package com.cn.lnrcc.mshop.dock.esb.entity.bss;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/**
 * @金信微金融--对接层--ESB代理--智能厅堂系统--预约信息维护--预约信息删除--请求--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-C022002102-预约信息删除V1.0.xlsx
 */
public class MshopDockEsbBSSC022002102ReqEntity extends MshopDockEsbBSSCommonReqEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 机构号 */
    private String ReserveBrno = null;

    /** 预约日期 */
    private String ReserveDate = null;

    /** 预约码 */
    private String ReserveCode = null;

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
	 * @return 预约码
	 */
	public String getReserveCode() {
		return this.ReserveCode;
	}

	/**
	 * @param 预约码
	 */
	public void setReserveCode(String ReserveCode) {
		this.ReserveCode = ReserveCode;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbBSSC022002102ReqEntityMap() {

		Map<String, Object> mshopDockEsbBSSC022002102ReqEntityMap = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbBSSC022002102ReqEntityMapBody = new HashMap<String, Object>();
//        Map<String, Object> mshopDockEsbBSSC022002102ReqEntityMapAppHead = super.getMshopDockEsbBSSCommonReqEntityMap();
//        if (mshopDockEsbBSSC022002102ReqEntityMapAppHead != null) {
//            mshopDockEsbBSSC022002102ReqEntityMapBody.put("AppHead", mshopDockEsbBSSC022002102ReqEntityMapAppHead);
//        }
        // 机构号
        mshopDockEsbBSSC022002102ReqEntityMapBody.put("ReserveBrno", this.ReserveBrno);
        // 预约日期
        mshopDockEsbBSSC022002102ReqEntityMapBody.put("ReserveDate", this.ReserveDate);
        // 预约码
        mshopDockEsbBSSC022002102ReqEntityMapBody.put("ReserveCode", this.ReserveCode);
        mshopDockEsbBSSC022002102ReqEntityMap.put("Head", super.getMshopDockEsbCommonEntityMap());
        mshopDockEsbBSSC022002102ReqEntityMap.put("Body", mshopDockEsbBSSC022002102ReqEntityMapBody);
		return mshopDockEsbBSSC022002102ReqEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbBSSC022002102ReqEntityMap(Map<String, Object> mshopDockEsbBSSC022002102ReqEntityMap) {

        Map<String, Object> mshopDockEsbBSSC022002102ReqEntityMapHead = (Map<String, Object>) mshopDockEsbBSSC022002102ReqEntityMap.get("Head");
        Map<String, Object> mshopDockEsbBSSC022002102ReqEntityMapBody = (Map<String, Object>) mshopDockEsbBSSC022002102ReqEntityMap.get("Body");
        if (mshopDockEsbBSSC022002102ReqEntityMapHead != null
        		&& !mshopDockEsbBSSC022002102ReqEntityMapHead.isEmpty()
        		&& mshopDockEsbBSSC022002102ReqEntityMapHead.size() > 0) {
            super.setMshopDockEsbCommonEntityMap(mshopDockEsbBSSC022002102ReqEntityMapHead);
        }
        if (mshopDockEsbBSSC022002102ReqEntityMapBody == null
        		|| mshopDockEsbBSSC022002102ReqEntityMapBody.isEmpty()
        		|| mshopDockEsbBSSC022002102ReqEntityMapBody.size() == 0) {
            return;
        }
        Map<String, Object> mshopDockEsbBSSC022002102ReqEntityMapAppHead = (Map<String, Object>) mshopDockEsbBSSC022002102ReqEntityMapBody.get("AppHead");
        if (mshopDockEsbBSSC022002102ReqEntityMapAppHead != null) {
            super.setMshopDockEsbBSSCommonReqEntityMap(mshopDockEsbBSSC022002102ReqEntityMapAppHead);
        }
        // 机构号
        this.ReserveBrno = (String) mshopDockEsbBSSC022002102ReqEntityMapBody.get("ReserveBrno");
        // 预约日期
        this.ReserveDate = (String) mshopDockEsbBSSC022002102ReqEntityMapBody.get("ReserveDate");
        // 预约码
        this.ReserveCode = (String) mshopDockEsbBSSC022002102ReqEntityMapBody.get("ReserveCode");
	}

	/**
	 * 对报文中非空字段校验
	 * @return true:校验必须字段正常 false:校验必须字段异常
	 */
	public boolean checkIsEmpty() {
        if (super.isEmpty(this.ReserveBrno)) {
            super.setMessage("该请求参数ReserveBrno为空！");
            return false;
        }
        if (super.isEmpty(this.ReserveDate)) {
            super.setMessage("该请求参数ReserveDate为空！");
            return false;
        }
        if (super.isEmpty(this.ReserveCode)) {
            super.setMessage("该请求参数ReserveCode为空！");
            return false;
        }
		return true;
	}

	/**
	 * 对报文中规定最大长度的字段校验
	 * @return true:校验规定最大长度的字段正常 false:校验规定最大长度的字段异常
	 */
	public boolean checkOverBit() {
        if (super.isNotEmpty(this.ReserveBrno) && this.ReserveBrno.length() > 16) {
            super.setMessage("该请求参数ReserveBrno:[" + this.ReserveBrno + "]超过规定最大长度（16位）！");
            return false;
        }
        if (super.isNotEmpty(this.ReserveDate) && this.ReserveDate.length() > 16) {
            super.setMessage("该请求参数ReserveDate:[" + this.ReserveDate + "]超过规定最大长度（16位）！");
            return false;
        }
        if (super.isNotEmpty(this.ReserveCode) && this.ReserveCode.length() > 32) {
            super.setMessage("该请求参数ReserveCode:[" + this.ReserveCode + "]超过规定最大长度（32位）！");
            return false;
        }
		return true;
	}

}
