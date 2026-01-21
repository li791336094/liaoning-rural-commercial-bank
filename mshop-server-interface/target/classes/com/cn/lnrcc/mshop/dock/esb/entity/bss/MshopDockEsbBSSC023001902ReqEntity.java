package com.cn.lnrcc.mshop.dock.esb.entity.bss;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/**
 * @金信微金融--对接层--ESB代理--智能厅堂系统--预约信息查询--预约信息查询--请求--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-C023001902-预约信息查询V1.1.xlsx
 */
public class MshopDockEsbBSSC023001902ReqEntity extends MshopDockEsbBSSCommonReqEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 机构号 */
    private String ReserveBrno = null;

    /** 手机号 */
    private String ReserveTel = null;

    /** 预约日期 */
    private String ReserveDate = null;

    /** 证件类型 */
    private String ReserveIdType = null;

    /** 证件号码 */
    private String ReserveCard = null;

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
	 * @return 手机号
	 */
	public String getReserveTel() {
		return this.ReserveTel;
	}

	/**
	 * @param 手机号
	 */
	public void setReserveTel(String ReserveTel) {
		this.ReserveTel = ReserveTel;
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
	 * @return 证件类型
	 */
	public String getReserveIdType() {
		return this.ReserveIdType;
	}

	/**
	 * @param 证件类型
	 */
	public void setReserveIdType(String ReserveIdType) {
		this.ReserveIdType = ReserveIdType;
	}

	/**
	 * @return 证件号码
	 */
	public String getReserveCard() {
		return this.ReserveCard;
	}

	/**
	 * @param 证件号码
	 */
	public void setReserveCard(String ReserveCard) {
		this.ReserveCard = ReserveCard;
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
	public Map<String, Object> getMshopDockEsbBSSC023001902ReqEntityMap() {

		Map<String, Object> mshopDockEsbBSSC023001902ReqEntityMap = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbBSSC023001902ReqEntityMapBody = new HashMap<String, Object>();
//        Map<String, Object> mshopDockEsbBSSC023001902ReqEntityMapAppHead = super.getMshopDockEsbBSSCommonReqEntityMap();
//        if (mshopDockEsbBSSC023001902ReqEntityMapAppHead != null) {
//            mshopDockEsbBSSC023001902ReqEntityMapBody.put("AppHead", mshopDockEsbBSSC023001902ReqEntityMapAppHead);
//        }
        // 机构号
        if (super.isNotEmpty(this.ReserveBrno)) {
            mshopDockEsbBSSC023001902ReqEntityMapBody.put("ReserveBrno", this.ReserveBrno);
        }
        // 手机号
        mshopDockEsbBSSC023001902ReqEntityMapBody.put("ReserveTel", this.ReserveTel);
        // 预约日期
        if (super.isNotEmpty(this.ReserveDate)) {
            mshopDockEsbBSSC023001902ReqEntityMapBody.put("ReserveDate", this.ReserveDate);
        }
        // 证件类型
        if (super.isNotEmpty(this.ReserveIdType)) {
            mshopDockEsbBSSC023001902ReqEntityMapBody.put("ReserveIdType", this.ReserveIdType);
        }
        // 证件号码
        if (super.isNotEmpty(this.ReserveCard)) {
            mshopDockEsbBSSC023001902ReqEntityMapBody.put("ReserveCard", this.ReserveCard);
        }
        // 预约码
        if (super.isNotEmpty(this.ReserveCode)) {
            mshopDockEsbBSSC023001902ReqEntityMapBody.put("ReserveCode", this.ReserveCode);
        }
        mshopDockEsbBSSC023001902ReqEntityMap.put("Head", super.getMshopDockEsbCommonEntityMap());
        mshopDockEsbBSSC023001902ReqEntityMap.put("Body", mshopDockEsbBSSC023001902ReqEntityMapBody);
		return mshopDockEsbBSSC023001902ReqEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbBSSC023001902ReqEntityMap(Map<String, Object> mshopDockEsbBSSC023001902ReqEntityMap) {

        Map<String, Object> mshopDockEsbBSSC023001902ReqEntityMapHead = (Map<String, Object>) mshopDockEsbBSSC023001902ReqEntityMap.get("Head");
        Map<String, Object> mshopDockEsbBSSC023001902ReqEntityMapBody = (Map<String, Object>) mshopDockEsbBSSC023001902ReqEntityMap.get("Body");
        if (mshopDockEsbBSSC023001902ReqEntityMapHead != null
        		&& !mshopDockEsbBSSC023001902ReqEntityMapHead.isEmpty()
        		&& mshopDockEsbBSSC023001902ReqEntityMapHead.size() > 0) {
            super.setMshopDockEsbCommonEntityMap(mshopDockEsbBSSC023001902ReqEntityMapHead);
        }
        if (mshopDockEsbBSSC023001902ReqEntityMapBody == null
        		|| mshopDockEsbBSSC023001902ReqEntityMapBody.isEmpty()
        		|| mshopDockEsbBSSC023001902ReqEntityMapBody.size() == 0) {
            return;
        }
        Map<String, Object> mshopDockEsbBSSC023001902ReqEntityMapAppHead = (Map<String, Object>) mshopDockEsbBSSC023001902ReqEntityMapBody.get("AppHead");
        if (mshopDockEsbBSSC023001902ReqEntityMapAppHead != null) {
            super.setMshopDockEsbBSSCommonReqEntityMap(mshopDockEsbBSSC023001902ReqEntityMapAppHead);
        }
        // 机构号
        if (super.isNotEmpty(mshopDockEsbBSSC023001902ReqEntityMapBody.get("ReserveBrno"))) {
            this.ReserveBrno = (String) mshopDockEsbBSSC023001902ReqEntityMapBody.get("ReserveBrno");
        }

        // 手机号
        this.ReserveTel = (String) mshopDockEsbBSSC023001902ReqEntityMapBody.get("ReserveTel");
        // 预约日期
        if (super.isNotEmpty(mshopDockEsbBSSC023001902ReqEntityMapBody.get("ReserveDate"))) {
            this.ReserveDate = (String) mshopDockEsbBSSC023001902ReqEntityMapBody.get("ReserveDate");
        }

        // 证件类型
        if (super.isNotEmpty(mshopDockEsbBSSC023001902ReqEntityMapBody.get("ReserveIdType"))) {
            this.ReserveIdType = (String) mshopDockEsbBSSC023001902ReqEntityMapBody.get("ReserveIdType");
        }

        // 证件号码
        if (super.isNotEmpty(mshopDockEsbBSSC023001902ReqEntityMapBody.get("ReserveCard"))) {
            this.ReserveCard = (String) mshopDockEsbBSSC023001902ReqEntityMapBody.get("ReserveCard");
        }

        // 预约码
        if (super.isNotEmpty(mshopDockEsbBSSC023001902ReqEntityMapBody.get("ReserveCode"))) {
            this.ReserveCode = (String) mshopDockEsbBSSC023001902ReqEntityMapBody.get("ReserveCode");
        }

	}

	/**
	 * 对报文中非空字段校验
	 * @return true:校验必须字段正常 false:校验必须字段异常
	 */
	public boolean checkIsEmpty() {
        if (super.isEmpty(this.ReserveTel)) {
            super.setMessage("该请求参数ReserveTel为空！");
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
        if (super.isNotEmpty(this.ReserveTel) && this.ReserveTel.length() > 16) {
            super.setMessage("该请求参数ReserveTel:[" + this.ReserveTel + "]超过规定最大长度（16位）！");
            return false;
        }
        if (super.isNotEmpty(this.ReserveDate) && this.ReserveDate.length() > 16) {
            super.setMessage("该请求参数ReserveDate:[" + this.ReserveDate + "]超过规定最大长度（16位）！");
            return false;
        }
        if (super.isNotEmpty(this.ReserveIdType) && this.ReserveIdType.length() > 4) {
            super.setMessage("该请求参数ReserveIdType:[" + this.ReserveIdType + "]超过规定最大长度（4位）！");
            return false;
        }
        if (super.isNotEmpty(this.ReserveCard) && this.ReserveCard.length() > 32) {
            super.setMessage("该请求参数ReserveCard:[" + this.ReserveCard + "]超过规定最大长度（32位）！");
            return false;
        }
        if (super.isNotEmpty(this.ReserveCode) && this.ReserveCode.length() > 32) {
            super.setMessage("该请求参数ReserveCode:[" + this.ReserveCode + "]超过规定最大长度（32位）！");
            return false;
        }
		return true;
	}

}
