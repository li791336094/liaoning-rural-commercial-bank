package com.cn.lnrcc.mshop.dock.esb.entity.bss;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/**
 * @金信微金融--对接层--ESB代理--智能厅堂系统--预约信息查询--预约时间查询--请求--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-C023001901-预约时间查询V1.2.xlsx
 */
public class MshopDockEsbBSSC023001901ReqEntity extends MshopDockEsbBSSCommonReqEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 机构号 */
    private String Brno = null;

    /** 预约ID */
    private String ReserveBsID = null;

    /** 预约日期 */
    private String ReserveDate = null;

	/**
	 * @return 机构号
	 */
	public String getBrno() {
		return this.Brno;
	}

	/**
	 * @param 机构号
	 */
	public void setBrno(String Brno) {
		this.Brno = Brno;
	}

	/**
	 * @return 预约ID
	 */
	public String getReserveBsID() {
		return this.ReserveBsID;
	}

	/**
	 * @param 预约ID
	 */
	public void setReserveBsID(String ReserveBsID) {
		this.ReserveBsID = ReserveBsID;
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
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbBSSC023001901ReqEntityMap() {

		Map<String, Object> mshopDockEsbBSSC023001901ReqEntityMap = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbBSSC023001901ReqEntityMapBody = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbBSSC023001901ReqEntityMapAppHead = super.getMshopDockEsbBSSCommonReqEntityMap();
        if (mshopDockEsbBSSC023001901ReqEntityMapAppHead != null) {
            mshopDockEsbBSSC023001901ReqEntityMapBody.put("AppHead", mshopDockEsbBSSC023001901ReqEntityMapAppHead);
        }
        // 机构号
        mshopDockEsbBSSC023001901ReqEntityMapBody.put("Brno", this.Brno);
        // 预约ID
        mshopDockEsbBSSC023001901ReqEntityMapBody.put("ReserveBsID", this.ReserveBsID);
        // 预约日期
        mshopDockEsbBSSC023001901ReqEntityMapBody.put("ReserveDate", this.ReserveDate);
        mshopDockEsbBSSC023001901ReqEntityMap.put("Head", super.getMshopDockEsbCommonEntityMap());
        mshopDockEsbBSSC023001901ReqEntityMap.put("Body", mshopDockEsbBSSC023001901ReqEntityMapBody);
		return mshopDockEsbBSSC023001901ReqEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbBSSC023001901ReqEntityMap(Map<String, Object> mshopDockEsbBSSC023001901ReqEntityMap) {

        Map<String, Object> mshopDockEsbBSSC023001901ReqEntityMapHead = (Map<String, Object>) mshopDockEsbBSSC023001901ReqEntityMap.get("Head");
        Map<String, Object> mshopDockEsbBSSC023001901ReqEntityMapBody = (Map<String, Object>) mshopDockEsbBSSC023001901ReqEntityMap.get("Body");
        if (mshopDockEsbBSSC023001901ReqEntityMapHead != null
        		&& !mshopDockEsbBSSC023001901ReqEntityMapHead.isEmpty()
        		&& mshopDockEsbBSSC023001901ReqEntityMapHead.size() > 0) {
            super.setMshopDockEsbCommonEntityMap(mshopDockEsbBSSC023001901ReqEntityMapHead);
        }
        if (mshopDockEsbBSSC023001901ReqEntityMapBody == null
        		|| mshopDockEsbBSSC023001901ReqEntityMapBody.isEmpty()
        		|| mshopDockEsbBSSC023001901ReqEntityMapBody.size() == 0) {
            return;
        }
        Map<String, Object> mshopDockEsbBSSC023001901ReqEntityMapAppHead = (Map<String, Object>) mshopDockEsbBSSC023001901ReqEntityMapBody.get("AppHead");
        if (mshopDockEsbBSSC023001901ReqEntityMapAppHead != null) {
            super.setMshopDockEsbBSSCommonReqEntityMap(mshopDockEsbBSSC023001901ReqEntityMapAppHead);
        }
        // 机构号
        this.Brno = (String) mshopDockEsbBSSC023001901ReqEntityMapBody.get("Brno");
        // 预约ID
        this.ReserveBsID = (String) mshopDockEsbBSSC023001901ReqEntityMapBody.get("ReserveBsID");
        // 预约日期
        this.ReserveDate = (String) mshopDockEsbBSSC023001901ReqEntityMapBody.get("ReserveDate");
	}

	/**
	 * 对报文中非空字段校验
	 * @return true:校验必须字段正常 false:校验必须字段异常
	 */
	public boolean checkIsEmpty() {
        if (super.isEmpty(this.Brno)) {
            super.setMessage("该请求参数Brno为空！");
            return false;
        }
        if (super.isEmpty(this.ReserveBsID)) {
            super.setMessage("该请求参数ReserveBsID为空！");
            return false;
        }
        if (super.isEmpty(this.ReserveDate)) {
            super.setMessage("该请求参数ReserveDate为空！");
            return false;
        }
		return true;
	}

	/**
	 * 对报文中规定最大长度的字段校验
	 * @return true:校验规定最大长度的字段正常 false:校验规定最大长度的字段异常
	 */
	public boolean checkOverBit() {
        if (super.isNotEmpty(this.Brno) && this.Brno.length() > 10) {
            super.setMessage("该请求参数Brno:[" + this.Brno + "]超过规定最大长度（10位）！");
            return false;
        }
        if (super.isNotEmpty(this.ReserveBsID) && this.ReserveBsID.length() > 16) {
            super.setMessage("该请求参数ReserveBsID:[" + this.ReserveBsID + "]超过规定最大长度（16位）！");
            return false;
        }
        if (super.isNotEmpty(this.ReserveDate) && this.ReserveDate.length() > 16) {
            super.setMessage("该请求参数ReserveDate:[" + this.ReserveDate + "]超过规定最大长度（16位）！");
            return false;
        }
		return true;
	}

}
