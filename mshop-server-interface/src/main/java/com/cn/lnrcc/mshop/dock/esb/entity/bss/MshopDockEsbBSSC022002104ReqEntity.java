package com.cn.lnrcc.mshop.dock.esb.entity.bss;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/**
 * @金信微金融--对接层--ESB代理--智能厅堂系统--预约信息维护--渠道预约激活--请求--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-C022002104-渠道预约激活V1.1.xlsx
 */
public class MshopDockEsbBSSC022002104ReqEntity extends MshopDockEsbBSSCommonReqEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 预约号 */
    private String ReserveId = null;

    /** 预约机构号 */
    private String Brno = null;

    /** 预约人手机号 */
    private String ReserveTelNo = null;

    /** 预约微信号 */
    private String ReserveWechat = null;

    /** 账号 */
    private String AcNum = null;

    /** 证件号码 */
    private String IDCode = null;

    /** 激活标志 */
    private String IsCheck = null;

    /** 设备编号 */
    private String DeviceNo = null;

	/**
	 * @return 预约号
	 */
	public String getReserveId() {
		return this.ReserveId;
	}

	/**
	 * @param 预约号
	 */
	public void setReserveId(String ReserveId) {
		this.ReserveId = ReserveId;
	}

	/**
	 * @return 预约机构号
	 */
	public String getBrno() {
		return this.Brno;
	}

	/**
	 * @param 预约机构号
	 */
	public void setBrno(String Brno) {
		this.Brno = Brno;
	}

	/**
	 * @return 预约人手机号
	 */
	public String getReserveTelNo() {
		return this.ReserveTelNo;
	}

	/**
	 * @param 预约人手机号
	 */
	public void setReserveTelNo(String ReserveTelNo) {
		this.ReserveTelNo = ReserveTelNo;
	}

	/**
	 * @return 预约微信号
	 */
	public String getReserveWechat() {
		return this.ReserveWechat;
	}

	/**
	 * @param 预约微信号
	 */
	public void setReserveWechat(String ReserveWechat) {
		this.ReserveWechat = ReserveWechat;
	}

	/**
	 * @return 账号
	 */
	public String getAcNum() {
		return this.AcNum;
	}

	/**
	 * @param 账号
	 */
	public void setAcNum(String AcNum) {
		this.AcNum = AcNum;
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
	 * @return 激活标志
	 */
	public String getIsCheck() {
		return this.IsCheck;
	}

	/**
	 * @param 激活标志
	 */
	public void setIsCheck(String IsCheck) {
		this.IsCheck = IsCheck;
	}

	/**
	 * @return 设备编号
	 */
	public String getDeviceNo() {
		return this.DeviceNo;
	}

	/**
	 * @param 设备编号
	 */
	public void setDeviceNo(String DeviceNo) {
		this.DeviceNo = DeviceNo;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbBSSC022002104ReqEntityMap() {

		Map<String, Object> mshopDockEsbBSSC022002104ReqEntityMap = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbBSSC022002104ReqEntityMapBody = new HashMap<String, Object>();
//        Map<String, Object> mshopDockEsbBSSC022002104ReqEntityMapAppHead = super.getMshopDockEsbBSSCommonReqEntityMap();
//        if (mshopDockEsbBSSC022002104ReqEntityMapAppHead != null) {
//            mshopDockEsbBSSC022002104ReqEntityMapBody.put("AppHead", mshopDockEsbBSSC022002104ReqEntityMapAppHead);
//        }
        // 预约号
        mshopDockEsbBSSC022002104ReqEntityMapBody.put("ReserveId", this.ReserveId);
        // 预约机构号
        mshopDockEsbBSSC022002104ReqEntityMapBody.put("Brno", this.Brno);
        // 预约人手机号
        mshopDockEsbBSSC022002104ReqEntityMapBody.put("ReserveTelNo", this.ReserveTelNo);
        // 预约微信号
        if (super.isNotEmpty(this.ReserveWechat)) {
            mshopDockEsbBSSC022002104ReqEntityMapBody.put("ReserveWechat", this.ReserveWechat);
        }
        // 账号
        if (super.isNotEmpty(this.AcNum)) {
            mshopDockEsbBSSC022002104ReqEntityMapBody.put("AcNum", this.AcNum);
        }
        // 证件号码
        if (super.isNotEmpty(this.IDCode)) {
            mshopDockEsbBSSC022002104ReqEntityMapBody.put("IDCode", this.IDCode);
        }
        // 激活标志
        if (super.isNotEmpty(this.IsCheck)) {
            mshopDockEsbBSSC022002104ReqEntityMapBody.put("IsCheck", this.IsCheck);
        }
        // 设备编号
        if (super.isNotEmpty(this.DeviceNo)) {
            mshopDockEsbBSSC022002104ReqEntityMapBody.put("DeviceNo", this.DeviceNo);
        }
        mshopDockEsbBSSC022002104ReqEntityMap.put("Head", super.getMshopDockEsbCommonEntityMap());
        mshopDockEsbBSSC022002104ReqEntityMap.put("Body", mshopDockEsbBSSC022002104ReqEntityMapBody);
		return mshopDockEsbBSSC022002104ReqEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbBSSC022002104ReqEntityMap(Map<String, Object> mshopDockEsbBSSC022002104ReqEntityMap) {

        Map<String, Object> mshopDockEsbBSSC022002104ReqEntityMapHead = (Map<String, Object>) mshopDockEsbBSSC022002104ReqEntityMap.get("Head");
        Map<String, Object> mshopDockEsbBSSC022002104ReqEntityMapBody = (Map<String, Object>) mshopDockEsbBSSC022002104ReqEntityMap.get("Body");
        if (mshopDockEsbBSSC022002104ReqEntityMapHead != null
        		&& !mshopDockEsbBSSC022002104ReqEntityMapHead.isEmpty()
        		&& mshopDockEsbBSSC022002104ReqEntityMapHead.size() > 0) {
            super.setMshopDockEsbCommonEntityMap(mshopDockEsbBSSC022002104ReqEntityMapHead);
        }
        if (mshopDockEsbBSSC022002104ReqEntityMapBody == null
        		|| mshopDockEsbBSSC022002104ReqEntityMapBody.isEmpty()
        		|| mshopDockEsbBSSC022002104ReqEntityMapBody.size() == 0) {
            return;
        }
        Map<String, Object> mshopDockEsbBSSC022002104ReqEntityMapAppHead = (Map<String, Object>) mshopDockEsbBSSC022002104ReqEntityMapBody.get("AppHead");
        if (mshopDockEsbBSSC022002104ReqEntityMapAppHead != null) {
            super.setMshopDockEsbBSSCommonReqEntityMap(mshopDockEsbBSSC022002104ReqEntityMapAppHead);
        }
        // 预约号
        this.ReserveId = (String) mshopDockEsbBSSC022002104ReqEntityMapBody.get("ReserveId");
        // 预约机构号
        this.Brno = (String) mshopDockEsbBSSC022002104ReqEntityMapBody.get("Brno");
        // 预约人手机号
        this.ReserveTelNo = (String) mshopDockEsbBSSC022002104ReqEntityMapBody.get("ReserveTelNo");
        // 预约微信号
        if (super.isNotEmpty(mshopDockEsbBSSC022002104ReqEntityMapBody.get("ReserveWechat"))) {
            this.ReserveWechat = (String) mshopDockEsbBSSC022002104ReqEntityMapBody.get("ReserveWechat");
        }

        // 账号
        if (super.isNotEmpty(mshopDockEsbBSSC022002104ReqEntityMapBody.get("AcNum"))) {
            this.AcNum = (String) mshopDockEsbBSSC022002104ReqEntityMapBody.get("AcNum");
        }

        // 证件号码
        if (super.isNotEmpty(mshopDockEsbBSSC022002104ReqEntityMapBody.get("IDCode"))) {
            this.IDCode = (String) mshopDockEsbBSSC022002104ReqEntityMapBody.get("IDCode");
        }

        // 激活标志
        if (super.isNotEmpty(mshopDockEsbBSSC022002104ReqEntityMapBody.get("IsCheck"))) {
            this.IsCheck = (String) mshopDockEsbBSSC022002104ReqEntityMapBody.get("IsCheck");
        }

        // 设备编号
        if (super.isNotEmpty(mshopDockEsbBSSC022002104ReqEntityMapBody.get("DeviceNo"))) {
            this.DeviceNo = (String) mshopDockEsbBSSC022002104ReqEntityMapBody.get("DeviceNo");
        }

	}

	/**
	 * 对报文中非空字段校验
	 * @return true:校验必须字段正常 false:校验必须字段异常
	 */
	public boolean checkIsEmpty() {
        if (super.isEmpty(this.ReserveId)) {
            super.setMessage("该请求参数ReserveId为空！");
            return false;
        }
        if (super.isEmpty(this.Brno)) {
            super.setMessage("该请求参数Brno为空！");
            return false;
        }
        if (super.isEmpty(this.ReserveTelNo)) {
            super.setMessage("该请求参数ReserveTelNo为空！");
            return false;
        }
		return true;
	}

	/**
	 * 对报文中规定最大长度的字段校验
	 * @return true:校验规定最大长度的字段正常 false:校验规定最大长度的字段异常
	 */
	public boolean checkOverBit() {
        if (super.isNotEmpty(this.ReserveId) && this.ReserveId.length() > 16) {
            super.setMessage("该请求参数ReserveId:[" + this.ReserveId + "]超过规定最大长度（16位）！");
            return false;
        }
        if (super.isNotEmpty(this.Brno) && this.Brno.length() > 10) {
            super.setMessage("该请求参数Brno:[" + this.Brno + "]超过规定最大长度（10位）！");
            return false;
        }
        if (super.isNotEmpty(this.ReserveTelNo) && this.ReserveTelNo.length() > 13) {
            super.setMessage("该请求参数ReserveTelNo:[" + this.ReserveTelNo + "]超过规定最大长度（13位）！");
            return false;
        }
        if (super.isNotEmpty(this.ReserveWechat) && this.ReserveWechat.length() > 20) {
            super.setMessage("该请求参数ReserveWechat:[" + this.ReserveWechat + "]超过规定最大长度（20位）！");
            return false;
        }
        if (super.isNotEmpty(this.AcNum) && this.AcNum.length() > 30) {
            super.setMessage("该请求参数AcNum:[" + this.AcNum + "]超过规定最大长度（30位）！");
            return false;
        }
        if (super.isNotEmpty(this.IDCode) && this.IDCode.length() > 20) {
            super.setMessage("该请求参数IDCode:[" + this.IDCode + "]超过规定最大长度（20位）！");
            return false;
        }
        if (super.isNotEmpty(this.IsCheck) && this.IsCheck.length() > 5) {
            super.setMessage("该请求参数IsCheck:[" + this.IsCheck + "]超过规定最大长度（5位）！");
            return false;
        }
        if (super.isNotEmpty(this.DeviceNo) && this.DeviceNo.length() > 30) {
            super.setMessage("该请求参数DeviceNo:[" + this.DeviceNo + "]超过规定最大长度（30位）！");
            return false;
        }
		return true;
	}

}
