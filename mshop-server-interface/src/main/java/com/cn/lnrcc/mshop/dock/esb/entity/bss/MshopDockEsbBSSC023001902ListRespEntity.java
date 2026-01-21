package com.cn.lnrcc.mshop.dock.esb.entity.bss;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import com.cn.lnrcc.framework.entity.BaseEntity;

/**
 * @金信微金融--对接层--ESB代理--智能厅堂系统--预约信息查询--预约信息查询--循环体--应答--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-C023001902-预约信息查询V1.1.xlsx
 */
public class MshopDockEsbBSSC023001902ListRespEntity extends BaseEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 手机号 */
    private String ReserveTel = null;

    /** 证件类型 */
    private String ReserveIdType = null;

    /** 证件号码 */
    private String ReserveCard = null;

    /** 预约码 */
    private String ReserveCode = null;

    /** 预约日期 */
    private String ReserveDate = null;

    /** 预约开始时段 */
    private String ReserveStratTime = null;

    /** 预约结束时段 */
    private String ReserveEndTime = null;

    /** 机构号 */
    private String ReserveBrno = null;

    /** 机构名称 */
    private String ReserveBrnoName = null;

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
	 * @return 预约开始时段
	 */
	public String getReserveStratTime() {
		return this.ReserveStratTime;
	}

	/**
	 * @param 预约开始时段
	 */
	public void setReserveStratTime(String ReserveStratTime) {
		this.ReserveStratTime = ReserveStratTime;
	}

	/**
	 * @return 预约结束时段
	 */
	public String getReserveEndTime() {
		return this.ReserveEndTime;
	}

	/**
	 * @param 预约结束时段
	 */
	public void setReserveEndTime(String ReserveEndTime) {
		this.ReserveEndTime = ReserveEndTime;
	}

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
	 * @return 机构名称
	 */
	public String getReserveBrnoName() {
		return this.ReserveBrnoName;
	}

	/**
	 * @param 机构名称
	 */
	public void setReserveBrnoName(String ReserveBrnoName) {
		this.ReserveBrnoName = ReserveBrnoName;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbBSSC023001902ListRespEntityMap() {

		Map<String, Object> mshopDockEsbBSSC023001902ListRespEntityMap = new HashMap<String, Object>();
        // 手机号
        if (super.isNotEmpty(this.ReserveTel)) {
            mshopDockEsbBSSC023001902ListRespEntityMap.put("ReserveTel", this.ReserveTel);
        }
        // 证件类型
        if (super.isNotEmpty(this.ReserveIdType)) {
            mshopDockEsbBSSC023001902ListRespEntityMap.put("ReserveIdType", this.ReserveIdType);
        }
        // 证件号码
        if (super.isNotEmpty(this.ReserveCard)) {
            mshopDockEsbBSSC023001902ListRespEntityMap.put("ReserveCard", this.ReserveCard);
        }
        // 预约码
        if (super.isNotEmpty(this.ReserveCode)) {
            mshopDockEsbBSSC023001902ListRespEntityMap.put("ReserveCode", this.ReserveCode);
        }
        // 预约日期
        if (super.isNotEmpty(this.ReserveDate)) {
            mshopDockEsbBSSC023001902ListRespEntityMap.put("ReserveDate", this.ReserveDate);
        }
        // 预约开始时段
        if (super.isNotEmpty(this.ReserveStratTime)) {
            mshopDockEsbBSSC023001902ListRespEntityMap.put("ReserveStratTime", this.ReserveStratTime);
        }
        // 预约结束时段
        if (super.isNotEmpty(this.ReserveEndTime)) {
            mshopDockEsbBSSC023001902ListRespEntityMap.put("ReserveEndTime", this.ReserveEndTime);
        }
        // 机构号
        if (super.isNotEmpty(this.ReserveBrno)) {
            mshopDockEsbBSSC023001902ListRespEntityMap.put("ReserveBrno", this.ReserveBrno);
        }
        // 机构名称
        if (super.isNotEmpty(this.ReserveBrnoName)) {
            mshopDockEsbBSSC023001902ListRespEntityMap.put("ReserveBrnoName", this.ReserveBrnoName);
        }
		return mshopDockEsbBSSC023001902ListRespEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbBSSC023001902ListRespEntityMap(Map<String, Object> mshopDockEsbBSSC023001902ListRespEntityMap) {

        // 手机号
        if (super.isNotEmpty(mshopDockEsbBSSC023001902ListRespEntityMap.get("ReserveTel"))) {
            this.ReserveTel = (String) mshopDockEsbBSSC023001902ListRespEntityMap.get("ReserveTel");
        }

        // 证件类型
        if (super.isNotEmpty(mshopDockEsbBSSC023001902ListRespEntityMap.get("ReserveIdType"))) {
            this.ReserveIdType = (String) mshopDockEsbBSSC023001902ListRespEntityMap.get("ReserveIdType");
        }

        // 证件号码
        if (super.isNotEmpty(mshopDockEsbBSSC023001902ListRespEntityMap.get("ReserveCard"))) {
            this.ReserveCard = (String) mshopDockEsbBSSC023001902ListRespEntityMap.get("ReserveCard");
        }

        // 预约码
        if (super.isNotEmpty(mshopDockEsbBSSC023001902ListRespEntityMap.get("ReserveCode"))) {
            this.ReserveCode = (String) mshopDockEsbBSSC023001902ListRespEntityMap.get("ReserveCode");
        }

        // 预约日期
        if (super.isNotEmpty(mshopDockEsbBSSC023001902ListRespEntityMap.get("ReserveDate"))) {
            this.ReserveDate = (String) mshopDockEsbBSSC023001902ListRespEntityMap.get("ReserveDate");
        }

        // 预约开始时段
        if (super.isNotEmpty(mshopDockEsbBSSC023001902ListRespEntityMap.get("ReserveStratTime"))) {
            this.ReserveStratTime = (String) mshopDockEsbBSSC023001902ListRespEntityMap.get("ReserveStratTime");
        }

        // 预约结束时段
        if (super.isNotEmpty(mshopDockEsbBSSC023001902ListRespEntityMap.get("ReserveEndTime"))) {
            this.ReserveEndTime = (String) mshopDockEsbBSSC023001902ListRespEntityMap.get("ReserveEndTime");
        }

        // 机构号
        if (super.isNotEmpty(mshopDockEsbBSSC023001902ListRespEntityMap.get("ReserveBrno"))) {
            this.ReserveBrno = (String) mshopDockEsbBSSC023001902ListRespEntityMap.get("ReserveBrno");
        }

        // 机构名称
        if (super.isNotEmpty(mshopDockEsbBSSC023001902ListRespEntityMap.get("ReserveBrnoName"))) {
            this.ReserveBrnoName = (String) mshopDockEsbBSSC023001902ListRespEntityMap.get("ReserveBrnoName");
        }

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbBSSC023001902ListRespEntity(MshopDockEsbBSSC023001902ListRespEntity mshopDockEsbBSSC023001902ListRespEntity) {

        // 手机号
        this.ReserveTel = mshopDockEsbBSSC023001902ListRespEntity.getReserveTel();

        // 证件类型
        this.ReserveIdType = mshopDockEsbBSSC023001902ListRespEntity.getReserveIdType();

        // 证件号码
        this.ReserveCard = mshopDockEsbBSSC023001902ListRespEntity.getReserveCard();

        // 预约码
        this.ReserveCode = mshopDockEsbBSSC023001902ListRespEntity.getReserveCode();

        // 预约日期
        this.ReserveDate = mshopDockEsbBSSC023001902ListRespEntity.getReserveDate();

        // 预约开始时段
        this.ReserveStratTime = mshopDockEsbBSSC023001902ListRespEntity.getReserveStratTime();

        // 预约结束时段
        this.ReserveEndTime = mshopDockEsbBSSC023001902ListRespEntity.getReserveEndTime();

        // 机构号
        this.ReserveBrno = mshopDockEsbBSSC023001902ListRespEntity.getReserveBrno();

        // 机构名称
        this.ReserveBrnoName = mshopDockEsbBSSC023001902ListRespEntity.getReserveBrnoName();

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
        if (super.isNotEmpty(this.ReserveTel) && this.ReserveTel.length() > 16) {
            super.setMessage("该请求参数ReserveTel:[" + this.ReserveTel + "]超过规定最大长度（16位）！");
            return false;
        }
        if (super.isNotEmpty(this.ReserveIdType) && this.ReserveIdType.length() > 8) {
            super.setMessage("该请求参数ReserveIdType:[" + this.ReserveIdType + "]超过规定最大长度（8位）！");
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
        if (super.isNotEmpty(this.ReserveDate) && this.ReserveDate.length() > 16) {
            super.setMessage("该请求参数ReserveDate:[" + this.ReserveDate + "]超过规定最大长度（16位）！");
            return false;
        }
        if (super.isNotEmpty(this.ReserveStratTime) && this.ReserveStratTime.length() > 16) {
            super.setMessage("该请求参数ReserveStratTime:[" + this.ReserveStratTime + "]超过规定最大长度（16位）！");
            return false;
        }
        if (super.isNotEmpty(this.ReserveEndTime) && this.ReserveEndTime.length() > 16) {
            super.setMessage("该请求参数ReserveEndTime:[" + this.ReserveEndTime + "]超过规定最大长度（16位）！");
            return false;
        }
        if (super.isNotEmpty(this.ReserveBrno) && this.ReserveBrno.length() > 16) {
            super.setMessage("该请求参数ReserveBrno:[" + this.ReserveBrno + "]超过规定最大长度（16位）！");
            return false;
        }
        if (super.isNotEmpty(this.ReserveBrnoName) && this.ReserveBrnoName.length() > 32) {
            super.setMessage("该请求参数ReserveBrnoName:[" + this.ReserveBrnoName + "]超过规定最大长度（32位）！");
            return false;
        }
		return true;
	}

}
