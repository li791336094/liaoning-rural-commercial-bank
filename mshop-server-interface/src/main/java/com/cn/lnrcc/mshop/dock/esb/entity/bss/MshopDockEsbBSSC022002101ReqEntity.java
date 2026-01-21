package com.cn.lnrcc.mshop.dock.esb.entity.bss;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/**
 * @金信微金融--对接层--ESB代理--智能厅堂系统--预约信息维护--预约信息登记--请求--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-C022002101-预约信息登记V1.0.xlsx
 */
public class MshopDockEsbBSSC022002101ReqEntity extends MshopDockEsbBSSCommonReqEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 机构号 */
    private String ReserveBrno = null;

    /** 预约ID */
    private String ReserveBsID = null;

    /** 预约日期 */
    private String ReserveDate = null;

    /** 预约开始时间 */
    private String ReserveStartTime = null;

    /** 预约结束时间 */
    private String ReserveEndTime = null;

    /** 客户姓名 */
    private String CustName = null;

    /** 手机号 */
    private String ReserveTelNo = null;

    /** 证件类型 */
    private String IDType = null;

    /** 证件号码 */
    private String IDCode = null;

    /** 预约金额 */
    private String jine = null;

    /** 业务类型 */
    private String BSNAME = null;

    /** 是否短信通知客户标志 */
    private String IsSmsNotifyFlag = new String("0");

    /** 预约渠道 */
    private String ReserveChannel = null;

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
	 * @return 客户姓名
	 */
	public String getCustName() {
		return this.CustName;
	}

	/**
	 * @param 客户姓名
	 */
	public void setCustName(String CustName) {
		this.CustName = CustName;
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
	 * @return 证件类型
	 */
	public String getIDType() {
		return this.IDType;
	}

	/**
	 * @param 证件类型
	 */
	public void setIDType(String IDType) {
		this.IDType = IDType;
	}

	/**
	 * @return 证件号码
	 */
	public String getIDCode() {
		return this.IDCode;
	}

	/**
	 * @param 证件号码
	 */
	public void setIDCode(String IDCode) {
		this.IDCode = IDCode;
	}

	/**
	 * @return 预约金额
	 */
	public String getJine() {
		return this.jine;
	}

	/**
	 * @param 预约金额
	 */
	public void setJine(String jine) {
		this.jine = jine;
	}

	/**
	 * @return 业务类型
	 */
	public String getBSNAME() {
		return this.BSNAME;
	}

	/**
	 * @param 业务类型
	 */
	public void setBSNAME(String BSNAME) {
		this.BSNAME = BSNAME;
	}

	/**
	 * @return 是否短信通知客户标志
	 */
	public String getIsSmsNotifyFlag() {
		return this.IsSmsNotifyFlag;
	}

	/**
	 * @param 是否短信通知客户标志
	 */
	public void setIsSmsNotifyFlag(String IsSmsNotifyFlag) {
		this.IsSmsNotifyFlag = IsSmsNotifyFlag;
	}

	/**
	 * @return 预约渠道
	 */
	public String getReserveChannel() {
		return this.ReserveChannel;
	}

	/**
	 * @param 预约渠道
	 */
	public void setReserveChannel(String ReserveChannel) {
		this.ReserveChannel = ReserveChannel;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbBSSC022002101ReqEntityMap() {

		Map<String, Object> mshopDockEsbBSSC022002101ReqEntityMap = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbBSSC022002101ReqEntityMapBody = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbBSSC022002101ReqEntityMapAppHead = super.getMshopDockEsbBSSCommonReqEntityMap();
        if (mshopDockEsbBSSC022002101ReqEntityMapAppHead != null) {
            mshopDockEsbBSSC022002101ReqEntityMapBody.put("AppHead", mshopDockEsbBSSC022002101ReqEntityMapAppHead);
        }
        // 机构号
        mshopDockEsbBSSC022002101ReqEntityMapBody.put("ReserveBrno", this.ReserveBrno);
        // 预约ID
        mshopDockEsbBSSC022002101ReqEntityMapBody.put("ReserveBsID", this.ReserveBsID);
        // 预约日期
        mshopDockEsbBSSC022002101ReqEntityMapBody.put("ReserveDate", this.ReserveDate);
        // 预约开始时间
        mshopDockEsbBSSC022002101ReqEntityMapBody.put("ReserveStartTime", this.ReserveStartTime);
        // 预约结束时间
        mshopDockEsbBSSC022002101ReqEntityMapBody.put("ReserveEndTime", this.ReserveEndTime);
        // 客户姓名
        if (super.isNotEmpty(this.CustName)) {
            mshopDockEsbBSSC022002101ReqEntityMapBody.put("CustName", this.CustName);
        }
        // 手机号
        mshopDockEsbBSSC022002101ReqEntityMapBody.put("ReserveTelNo", this.ReserveTelNo);
        // 证件类型
        if (super.isNotEmpty(this.IDType)) {
            mshopDockEsbBSSC022002101ReqEntityMapBody.put("IDType", this.IDType);
        }
        // 证件号码
        if (super.isNotEmpty(this.IDCode)) {
            mshopDockEsbBSSC022002101ReqEntityMapBody.put("IDCode", this.IDCode);
        }
        // 预约金额
        if (super.isNotEmpty(this.jine)) {
            mshopDockEsbBSSC022002101ReqEntityMapBody.put("jine", this.jine);
        }
        // 业务类型
        if (super.isNotEmpty(this.BSNAME)) {
            mshopDockEsbBSSC022002101ReqEntityMapBody.put("BSNAME", this.BSNAME);
        }
        // 是否短信通知客户标志
        if (super.isNotEmpty(this.IsSmsNotifyFlag)) {
            mshopDockEsbBSSC022002101ReqEntityMapBody.put("IsSmsNotifyFlag", this.IsSmsNotifyFlag);
        }
        // 预约渠道
        mshopDockEsbBSSC022002101ReqEntityMapBody.put("ReserveChannel", this.ReserveChannel);
        mshopDockEsbBSSC022002101ReqEntityMap.put("Head", super.getMshopDockEsbCommonEntityMap());
        mshopDockEsbBSSC022002101ReqEntityMap.put("Body", mshopDockEsbBSSC022002101ReqEntityMapBody);
		return mshopDockEsbBSSC022002101ReqEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbBSSC022002101ReqEntityMap(Map<String, Object> mshopDockEsbBSSC022002101ReqEntityMap) {

        Map<String, Object> mshopDockEsbBSSC022002101ReqEntityMapHead = (Map<String, Object>) mshopDockEsbBSSC022002101ReqEntityMap.get("Head");
        Map<String, Object> mshopDockEsbBSSC022002101ReqEntityMapBody = (Map<String, Object>) mshopDockEsbBSSC022002101ReqEntityMap.get("Body");
        if (mshopDockEsbBSSC022002101ReqEntityMapHead != null
        		&& !mshopDockEsbBSSC022002101ReqEntityMapHead.isEmpty()
        		&& mshopDockEsbBSSC022002101ReqEntityMapHead.size() > 0) {
            super.setMshopDockEsbCommonEntityMap(mshopDockEsbBSSC022002101ReqEntityMapHead);
        }
        if (mshopDockEsbBSSC022002101ReqEntityMapBody == null
        		|| mshopDockEsbBSSC022002101ReqEntityMapBody.isEmpty()
        		|| mshopDockEsbBSSC022002101ReqEntityMapBody.size() == 0) {
            return;
        }
        Map<String, Object> mshopDockEsbBSSC022002101ReqEntityMapAppHead = (Map<String, Object>) mshopDockEsbBSSC022002101ReqEntityMapBody.get("AppHead");
        if (mshopDockEsbBSSC022002101ReqEntityMapAppHead != null) {
            super.setMshopDockEsbBSSCommonReqEntityMap(mshopDockEsbBSSC022002101ReqEntityMapAppHead);
        }
        // 机构号
        this.ReserveBrno = (String) mshopDockEsbBSSC022002101ReqEntityMapBody.get("ReserveBrno");
        // 预约ID
        this.ReserveBsID = (String) mshopDockEsbBSSC022002101ReqEntityMapBody.get("ReserveBsID");
        // 预约日期
        this.ReserveDate = (String) mshopDockEsbBSSC022002101ReqEntityMapBody.get("ReserveDate");
        // 预约开始时间
        this.ReserveStartTime = (String) mshopDockEsbBSSC022002101ReqEntityMapBody.get("ReserveStartTime");
        // 预约结束时间
        this.ReserveEndTime = (String) mshopDockEsbBSSC022002101ReqEntityMapBody.get("ReserveEndTime");
        // 客户姓名
        if (super.isNotEmpty(mshopDockEsbBSSC022002101ReqEntityMapBody.get("CustName"))) {
            this.CustName = (String) mshopDockEsbBSSC022002101ReqEntityMapBody.get("CustName");
        }

        // 手机号
        this.ReserveTelNo = (String) mshopDockEsbBSSC022002101ReqEntityMapBody.get("ReserveTelNo");
        // 证件类型
        if (super.isNotEmpty(mshopDockEsbBSSC022002101ReqEntityMapBody.get("IDType"))) {
            this.IDType = (String) mshopDockEsbBSSC022002101ReqEntityMapBody.get("IDType");
        }

        // 证件号码
        if (super.isNotEmpty(mshopDockEsbBSSC022002101ReqEntityMapBody.get("IDCode"))) {
            this.IDCode = (String) mshopDockEsbBSSC022002101ReqEntityMapBody.get("IDCode");
        }

        // 预约金额
        if (super.isNotEmpty(mshopDockEsbBSSC022002101ReqEntityMapBody.get("jine"))) {
            this.jine = (String) mshopDockEsbBSSC022002101ReqEntityMapBody.get("jine");
        }

        // 业务类型
        if (super.isNotEmpty(mshopDockEsbBSSC022002101ReqEntityMapBody.get("BSNAME"))) {
            this.BSNAME = (String) mshopDockEsbBSSC022002101ReqEntityMapBody.get("BSNAME");
        }

        // 是否短信通知客户标志
        if (super.isNotEmpty(mshopDockEsbBSSC022002101ReqEntityMapBody.get("IsSmsNotifyFlag"))) {
            this.IsSmsNotifyFlag = (String) mshopDockEsbBSSC022002101ReqEntityMapBody.get("IsSmsNotifyFlag");
        }

        // 预约渠道
        this.ReserveChannel = (String) mshopDockEsbBSSC022002101ReqEntityMapBody.get("ReserveChannel");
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
        if (super.isEmpty(this.ReserveBsID)) {
            super.setMessage("该请求参数ReserveBsID为空！");
            return false;
        }
        if (super.isEmpty(this.ReserveDate)) {
            super.setMessage("该请求参数ReserveDate为空！");
            return false;
        }
        if (super.isEmpty(this.ReserveStartTime)) {
            super.setMessage("该请求参数ReserveStartTime为空！");
            return false;
        }
        if (super.isEmpty(this.ReserveEndTime)) {
            super.setMessage("该请求参数ReserveEndTime为空！");
            return false;
        }
        if (super.isEmpty(this.ReserveTelNo)) {
            super.setMessage("该请求参数ReserveTelNo为空！");
            return false;
        }
        if (super.isEmpty(this.ReserveChannel)) {
            super.setMessage("该请求参数ReserveChannel为空！");
            return false;
        }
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
        if (super.isNotEmpty(this.ReserveBsID) && this.ReserveBsID.length() > 16) {
            super.setMessage("该请求参数ReserveBsID:[" + this.ReserveBsID + "]超过规定最大长度（16位）！");
            return false;
        }
        if (super.isNotEmpty(this.ReserveDate) && this.ReserveDate.length() > 16) {
            super.setMessage("该请求参数ReserveDate:[" + this.ReserveDate + "]超过规定最大长度（16位）！");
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
        if (super.isNotEmpty(this.CustName) && this.CustName.length() > 32) {
            super.setMessage("该请求参数CustName:[" + this.CustName + "]超过规定最大长度（32位）！");
            return false;
        }
        if (super.isNotEmpty(this.ReserveTelNo) && this.ReserveTelNo.length() > 32) {
            super.setMessage("该请求参数ReserveTelNo:[" + this.ReserveTelNo + "]超过规定最大长度（32位）！");
            return false;
        }
        if (super.isNotEmpty(this.IDType) && this.IDType.length() > 32) {
            super.setMessage("该请求参数IDType:[" + this.IDType + "]超过规定最大长度（32位）！");
            return false;
        }
        if (super.isNotEmpty(this.IDCode) && this.IDCode.length() > 32) {
            super.setMessage("该请求参数IDCode:[" + this.IDCode + "]超过规定最大长度（32位）！");
            return false;
        }
        if (super.isNotEmpty(this.jine) && this.jine.length() > 32) {
            super.setMessage("该请求参数jine:[" + this.jine + "]超过规定最大长度（32位）！");
            return false;
        }
        if (super.isNotEmpty(this.BSNAME) && this.BSNAME.length() > 32) {
            super.setMessage("该请求参数BSNAME:[" + this.BSNAME + "]超过规定最大长度（32位）！");
            return false;
        }
        if (super.isNotEmpty(this.IsSmsNotifyFlag) && this.IsSmsNotifyFlag.length() > 32) {
            super.setMessage("该请求参数IsSmsNotifyFlag:[" + this.IsSmsNotifyFlag + "]超过规定最大长度（32位）！");
            return false;
        }
        if (super.isNotEmpty(this.ReserveChannel) && this.ReserveChannel.length() > 32) {
            super.setMessage("该请求参数ReserveChannel:[" + this.ReserveChannel + "]超过规定最大长度（32位）！");
            return false;
        }
		return true;
	}

}
