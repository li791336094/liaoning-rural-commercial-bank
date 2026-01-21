package com.cn.lnrcc.mshop.dock.esb.entity.cfts;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/**
 * @金信微金融--对接层--ESB代理--线上营业厅--线上营业厅业务管理--身份证确认--请求--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-G012001506-身份证确认V1.4.xlsx
 */
public class MshopDockEsbCFTSG012001506ReqEntity extends MshopDockEsbCFTSCommonReqEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 证件号码 */
    private String IdentNo = null;

    /** 姓名 */
    private String Customname = null;

    /** 性别 */
    private String Gender = null;

    /** 民族 */
    private String Nationality = null;

    /** 出生日期 */
    private String Birthday = null;

    /** 地址 */
    private String Adr = null;

    /** 签发机关 */
    private String IdentOrg = null;

    /** 证件生效日期 */
    private String IdentEffectiveDate = null;

    /** 证件失效日期 */
    private String IdentExpiredDate = null;

    /** 证件照片（前） */
    private String BefBase64 = null;

    /** 证件照片（后） */
    private String AftBase64 = null;

    /** 证件照片（前）头像 */
    private String IdcardImgBase64 = null;

    /** 设备类型 */
    private String DeviceType = null;

    /** 设备号（用户id） */
    private String DeviceNum = null;

    /** 坐席柜员号 */
    private String TellerNo = null;

    /** 设备IP */
    private String sendDeviceIP = null;

    /** 设备指纹 */
    private String sendDeviceOID = null;

    /** 交易码 */
    private String TradeCode = null;

	/**
	 * @return 证件号码
	 */
	public String getIdentNo() {
		return this.IdentNo;
	}

	/**
	 * @param 证件号码
	 */
	public void setIdentNo(String IdentNo) {
		this.IdentNo = IdentNo;
	}

	/**
	 * @return 姓名
	 */
	public String getCustomname() {
		return this.Customname;
	}

	/**
	 * @param 姓名
	 */
	public void setCustomname(String Customname) {
		this.Customname = Customname;
	}

	/**
	 * @return 性别
	 */
	public String getGender() {
		return this.Gender;
	}

	/**
	 * @param 性别
	 */
	public void setGender(String Gender) {
		this.Gender = Gender;
	}

	/**
	 * @return 民族
	 */
	public String getNationality() {
		return this.Nationality;
	}

	/**
	 * @param 民族
	 */
	public void setNationality(String Nationality) {
		this.Nationality = Nationality;
	}

	/**
	 * @return 出生日期
	 */
	public String getBirthday() {
		return this.Birthday;
	}

	/**
	 * @param 出生日期
	 */
	public void setBirthday(String Birthday) {
		this.Birthday = Birthday;
	}

	/**
	 * @return 地址
	 */
	public String getAdr() {
		return this.Adr;
	}

	/**
	 * @param 地址
	 */
	public void setAdr(String Adr) {
		this.Adr = Adr;
	}

	/**
	 * @return 签发机关
	 */
	public String getIdentOrg() {
		return this.IdentOrg;
	}

	/**
	 * @param 签发机关
	 */
	public void setIdentOrg(String IdentOrg) {
		this.IdentOrg = IdentOrg;
	}

	/**
	 * @return 证件生效日期
	 */
	public String getIdentEffectiveDate() {
		return this.IdentEffectiveDate;
	}

	/**
	 * @param 证件生效日期
	 */
	public void setIdentEffectiveDate(String IdentEffectiveDate) {
		this.IdentEffectiveDate = IdentEffectiveDate;
	}

	/**
	 * @return 证件失效日期
	 */
	public String getIdentExpiredDate() {
		return this.IdentExpiredDate;
	}

	/**
	 * @param 证件失效日期
	 */
	public void setIdentExpiredDate(String IdentExpiredDate) {
		this.IdentExpiredDate = IdentExpiredDate;
	}

	/**
	 * @return 证件照片（前）
	 */
	public String getBefBase64() {
		return this.BefBase64;
	}

	/**
	 * @param 证件照片（前）
	 */
	public void setBefBase64(String BefBase64) {
		this.BefBase64 = BefBase64;
	}

	/**
	 * @return 证件照片（后）
	 */
	public String getAftBase64() {
		return this.AftBase64;
	}

	/**
	 * @param 证件照片（后）
	 */
	public void setAftBase64(String AftBase64) {
		this.AftBase64 = AftBase64;
	}

	/**
	 * @return 证件照片（前）头像
	 */
	public String getIdcardImgBase64() {
		return this.IdcardImgBase64;
	}

	/**
	 * @param 证件照片（前）头像
	 */
	public void setIdcardImgBase64(String IdcardImgBase64) {
		this.IdcardImgBase64 = IdcardImgBase64;
	}

	/**
	 * @return 设备类型
	 */
	public String getDeviceType() {
		return this.DeviceType;
	}

	/**
	 * @param 设备类型
	 */
	public void setDeviceType(String DeviceType) {
		this.DeviceType = DeviceType;
	}

	/**
	 * @return 设备号（用户id）
	 */
	public String getDeviceNum() {
		return this.DeviceNum;
	}

	/**
	 * @param 设备号（用户id）
	 */
	public void setDeviceNum(String DeviceNum) {
		this.DeviceNum = DeviceNum;
	}

	/**
	 * @return 坐席柜员号
	 */
	public String getTellerNo() {
		return this.TellerNo;
	}

	/**
	 * @param 坐席柜员号
	 */
	public void setTellerNo(String TellerNo) {
		this.TellerNo = TellerNo;
	}

	/**
	 * @return 设备IP
	 */
	public String getSendDeviceIP() {
		return this.sendDeviceIP;
	}

	/**
	 * @param 设备IP
	 */
	public void setSendDeviceIP(String sendDeviceIP) {
		this.sendDeviceIP = sendDeviceIP;
	}

	/**
	 * @return 设备指纹
	 */
	public String getSendDeviceOID() {
		return this.sendDeviceOID;
	}

	/**
	 * @param 设备指纹
	 */
	public void setSendDeviceOID(String sendDeviceOID) {
		this.sendDeviceOID = sendDeviceOID;
	}

	/**
	 * @return 交易码
	 */
	public String getTradeCode() {
		return this.TradeCode;
	}

	/**
	 * @param 交易码
	 */
	public void setTradeCode(String TradeCode) {
		this.TradeCode = TradeCode;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbCFTSG012001506ReqEntityMap() {

		Map<String, Object> mshopDockEsbCFTSG012001506ReqEntityMap = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbCFTSG012001506ReqEntityMapBody = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbCFTSG012001506ReqEntityMapAppHead = super.getMshopDockEsbCFTSCommonReqEntityMap();
        if (mshopDockEsbCFTSG012001506ReqEntityMapAppHead != null) {
            mshopDockEsbCFTSG012001506ReqEntityMapBody.put("AppHead", mshopDockEsbCFTSG012001506ReqEntityMapAppHead);
        }
        // 证件号码
        mshopDockEsbCFTSG012001506ReqEntityMapBody.put("IdentNo", this.IdentNo);
        // 姓名
        if (super.isNotEmpty(this.Customname)) {
            mshopDockEsbCFTSG012001506ReqEntityMapBody.put("Customname", this.Customname);
        }
        // 性别
        if (super.isNotEmpty(this.Gender)) {
            mshopDockEsbCFTSG012001506ReqEntityMapBody.put("Gender", this.Gender);
        }
        // 民族
        if (super.isNotEmpty(this.Nationality)) {
            mshopDockEsbCFTSG012001506ReqEntityMapBody.put("Nationality", this.Nationality);
        }
        // 出生日期
        if (super.isNotEmpty(this.Birthday)) {
            mshopDockEsbCFTSG012001506ReqEntityMapBody.put("Birthday", this.Birthday);
        }
        // 地址
        if (super.isNotEmpty(this.Adr)) {
            mshopDockEsbCFTSG012001506ReqEntityMapBody.put("Adr", this.Adr);
        }
        // 签发机关
        if (super.isNotEmpty(this.IdentOrg)) {
            mshopDockEsbCFTSG012001506ReqEntityMapBody.put("IdentOrg", this.IdentOrg);
        }
        // 证件生效日期
        if (super.isNotEmpty(this.IdentEffectiveDate)) {
            mshopDockEsbCFTSG012001506ReqEntityMapBody.put("IdentEffectiveDate", this.IdentEffectiveDate);
        }
        // 证件失效日期
        if (super.isNotEmpty(this.IdentExpiredDate)) {
            mshopDockEsbCFTSG012001506ReqEntityMapBody.put("IdentExpiredDate", this.IdentExpiredDate);
        }
        // 证件照片（前）
        mshopDockEsbCFTSG012001506ReqEntityMapBody.put("BefBase64", this.BefBase64);
        // 证件照片（后）
        mshopDockEsbCFTSG012001506ReqEntityMapBody.put("AftBase64", this.AftBase64);
        // 证件照片（前）头像
        mshopDockEsbCFTSG012001506ReqEntityMapBody.put("IdcardImgBase64", this.IdcardImgBase64);
        // 设备类型
        mshopDockEsbCFTSG012001506ReqEntityMapBody.put("DeviceType", this.DeviceType);
        // 设备号（用户id）
        mshopDockEsbCFTSG012001506ReqEntityMapBody.put("DeviceNum", this.DeviceNum);
        // 坐席柜员号
        if (super.isNotEmpty(this.TellerNo)) {
            mshopDockEsbCFTSG012001506ReqEntityMapBody.put("TellerNo", this.TellerNo);
        }
        // 设备IP
        if (super.isNotEmpty(this.sendDeviceIP)) {
            mshopDockEsbCFTSG012001506ReqEntityMapBody.put("sendDeviceIP", this.sendDeviceIP);
        }
        // 设备指纹
        if (super.isNotEmpty(this.sendDeviceOID)) {
            mshopDockEsbCFTSG012001506ReqEntityMapBody.put("sendDeviceOID", this.sendDeviceOID);
        }
        // 交易码
        if (super.isNotEmpty(this.TradeCode)) {
            mshopDockEsbCFTSG012001506ReqEntityMapBody.put("TradeCode", this.TradeCode);
        }
        mshopDockEsbCFTSG012001506ReqEntityMap.put("Head", super.getMshopDockEsbCommonEntityMap());
        mshopDockEsbCFTSG012001506ReqEntityMap.put("Body", mshopDockEsbCFTSG012001506ReqEntityMapBody);
		return mshopDockEsbCFTSG012001506ReqEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbCFTSG012001506ReqEntityMap(Map<String, Object> mshopDockEsbCFTSG012001506ReqEntityMap) {

        Map<String, Object> mshopDockEsbCFTSG012001506ReqEntityMapHead = (Map<String, Object>) mshopDockEsbCFTSG012001506ReqEntityMap.get("Head");
        Map<String, Object> mshopDockEsbCFTSG012001506ReqEntityMapBody = (Map<String, Object>) mshopDockEsbCFTSG012001506ReqEntityMap.get("Body");
        if (mshopDockEsbCFTSG012001506ReqEntityMapHead != null
        		&& !mshopDockEsbCFTSG012001506ReqEntityMapHead.isEmpty()
        		&& mshopDockEsbCFTSG012001506ReqEntityMapHead.size() > 0) {
            super.setMshopDockEsbCommonEntityMap(mshopDockEsbCFTSG012001506ReqEntityMapHead);
        }
        if (mshopDockEsbCFTSG012001506ReqEntityMapBody == null
        		|| mshopDockEsbCFTSG012001506ReqEntityMapBody.isEmpty()
        		|| mshopDockEsbCFTSG012001506ReqEntityMapBody.size() == 0) {
            return;
        }
        Map<String, Object> mshopDockEsbCFTSG012001506ReqEntityMapAppHead = (Map<String, Object>) mshopDockEsbCFTSG012001506ReqEntityMapBody.get("AppHead");
        if (mshopDockEsbCFTSG012001506ReqEntityMapAppHead != null) {
            super.setMshopDockEsbCFTSCommonReqEntityMap(mshopDockEsbCFTSG012001506ReqEntityMapAppHead);
        }
        // 证件号码
        this.IdentNo = (String) mshopDockEsbCFTSG012001506ReqEntityMapBody.get("IdentNo");
        // 姓名
        if (super.isNotEmpty(mshopDockEsbCFTSG012001506ReqEntityMapBody.get("Customname"))) {
            this.Customname = (String) mshopDockEsbCFTSG012001506ReqEntityMapBody.get("Customname");
        }

        // 性别
        if (super.isNotEmpty(mshopDockEsbCFTSG012001506ReqEntityMapBody.get("Gender"))) {
            this.Gender = (String) mshopDockEsbCFTSG012001506ReqEntityMapBody.get("Gender");
        }

        // 民族
        if (super.isNotEmpty(mshopDockEsbCFTSG012001506ReqEntityMapBody.get("Nationality"))) {
            this.Nationality = (String) mshopDockEsbCFTSG012001506ReqEntityMapBody.get("Nationality");
        }

        // 出生日期
        if (super.isNotEmpty(mshopDockEsbCFTSG012001506ReqEntityMapBody.get("Birthday"))) {
            this.Birthday = (String) mshopDockEsbCFTSG012001506ReqEntityMapBody.get("Birthday");
        }

        // 地址
        if (super.isNotEmpty(mshopDockEsbCFTSG012001506ReqEntityMapBody.get("Adr"))) {
            this.Adr = (String) mshopDockEsbCFTSG012001506ReqEntityMapBody.get("Adr");
        }

        // 签发机关
        if (super.isNotEmpty(mshopDockEsbCFTSG012001506ReqEntityMapBody.get("IdentOrg"))) {
            this.IdentOrg = (String) mshopDockEsbCFTSG012001506ReqEntityMapBody.get("IdentOrg");
        }

        // 证件生效日期
        if (super.isNotEmpty(mshopDockEsbCFTSG012001506ReqEntityMapBody.get("IdentEffectiveDate"))) {
            this.IdentEffectiveDate = (String) mshopDockEsbCFTSG012001506ReqEntityMapBody.get("IdentEffectiveDate");
        }

        // 证件失效日期
        if (super.isNotEmpty(mshopDockEsbCFTSG012001506ReqEntityMapBody.get("IdentExpiredDate"))) {
            this.IdentExpiredDate = (String) mshopDockEsbCFTSG012001506ReqEntityMapBody.get("IdentExpiredDate");
        }

        // 证件照片（前）
        this.BefBase64 = (String) mshopDockEsbCFTSG012001506ReqEntityMapBody.get("BefBase64");
        // 证件照片（后）
        this.AftBase64 = (String) mshopDockEsbCFTSG012001506ReqEntityMapBody.get("AftBase64");
        // 证件照片（前）头像
        this.IdcardImgBase64 = (String) mshopDockEsbCFTSG012001506ReqEntityMapBody.get("IdcardImgBase64");
        // 设备类型
        this.DeviceType = (String) mshopDockEsbCFTSG012001506ReqEntityMapBody.get("DeviceType");
        // 设备号（用户id）
        this.DeviceNum = (String) mshopDockEsbCFTSG012001506ReqEntityMapBody.get("DeviceNum");
        // 坐席柜员号
        if (super.isNotEmpty(mshopDockEsbCFTSG012001506ReqEntityMapBody.get("TellerNo"))) {
            this.TellerNo = (String) mshopDockEsbCFTSG012001506ReqEntityMapBody.get("TellerNo");
        }

        // 设备IP
        if (super.isNotEmpty(mshopDockEsbCFTSG012001506ReqEntityMapBody.get("sendDeviceIP"))) {
            this.sendDeviceIP = (String) mshopDockEsbCFTSG012001506ReqEntityMapBody.get("sendDeviceIP");
        }

        // 设备指纹
        if (super.isNotEmpty(mshopDockEsbCFTSG012001506ReqEntityMapBody.get("sendDeviceOID"))) {
            this.sendDeviceOID = (String) mshopDockEsbCFTSG012001506ReqEntityMapBody.get("sendDeviceOID");
        }

        // 交易码
        if (super.isNotEmpty(mshopDockEsbCFTSG012001506ReqEntityMapBody.get("TradeCode"))) {
            this.TradeCode = (String) mshopDockEsbCFTSG012001506ReqEntityMapBody.get("TradeCode");
        }

	}

	/**
	 * 对报文中非空字段校验
	 * @return true:校验必须字段正常 false:校验必须字段异常
	 */
	public boolean checkIsEmpty() {
        if (super.isEmpty(this.IdentNo)) {
            super.setMessage("该请求参数IdentNo为空！");
            return false;
        }
        if (super.isEmpty(this.BefBase64)) {
            super.setMessage("该请求参数BefBase64为空！");
            return false;
        }
        if (super.isEmpty(this.AftBase64)) {
            super.setMessage("该请求参数AftBase64为空！");
            return false;
        }
        if (super.isEmpty(this.IdcardImgBase64)) {
            super.setMessage("该请求参数IdcardImgBase64为空！");
            return false;
        }
        if (super.isEmpty(this.DeviceType)) {
            super.setMessage("该请求参数DeviceType为空！");
            return false;
        }
        if (super.isEmpty(this.DeviceNum)) {
            super.setMessage("该请求参数DeviceNum为空！");
            return false;
        }
		return true;
	}

	/**
	 * 对报文中规定最大长度的字段校验
	 * @return true:校验规定最大长度的字段正常 false:校验规定最大长度的字段异常
	 */
	public boolean checkOverBit() {
        if (super.isNotEmpty(this.IdentNo) && this.IdentNo.length() > 30) {
            super.setMessage("该请求参数IdentNo:[" + this.IdentNo + "]超过规定最大长度（30位）！");
            return false;
        }
        if (super.isNotEmpty(this.Customname) && this.Customname.length() > 30) {
            super.setMessage("该请求参数Customname:[" + this.Customname + "]超过规定最大长度（30位）！");
            return false;
        }
        if (super.isNotEmpty(this.Gender) && this.Gender.length() > 5) {
            super.setMessage("该请求参数Gender:[" + this.Gender + "]超过规定最大长度（5位）！");
            return false;
        }
        if (super.isNotEmpty(this.Nationality) && this.Nationality.length() > 30) {
            super.setMessage("该请求参数Nationality:[" + this.Nationality + "]超过规定最大长度（30位）！");
            return false;
        }
        if (super.isNotEmpty(this.Birthday) && this.Birthday.length() > 8) {
            super.setMessage("该请求参数Birthday:[" + this.Birthday + "]超过规定最大长度（8位）！");
            return false;
        }
        if (super.isNotEmpty(this.Adr) && this.Adr.length() > 200) {
            super.setMessage("该请求参数Adr:[" + this.Adr + "]超过规定最大长度（200位）！");
            return false;
        }
        if (super.isNotEmpty(this.IdentOrg) && this.IdentOrg.length() > 200) {
            super.setMessage("该请求参数IdentOrg:[" + this.IdentOrg + "]超过规定最大长度（200位）！");
            return false;
        }
        if (super.isNotEmpty(this.IdentEffectiveDate) && this.IdentEffectiveDate.length() > 8) {
            super.setMessage("该请求参数IdentEffectiveDate:[" + this.IdentEffectiveDate + "]超过规定最大长度（8位）！");
            return false;
        }
        if (super.isNotEmpty(this.IdentExpiredDate) && this.IdentExpiredDate.length() > 8) {
            super.setMessage("该请求参数IdentExpiredDate:[" + this.IdentExpiredDate + "]超过规定最大长度（8位）！");
            return false;
        }
        if (super.isNotEmpty(this.BefBase64) && this.BefBase64.length() > 400000) {
            super.setMessage("该请求参数BefBase64:[" + this.BefBase64 + "]超过规定最大长度（400000位）！");
            return false;
        }
        if (super.isNotEmpty(this.AftBase64) && this.AftBase64.length() > 400000) {
            super.setMessage("该请求参数AftBase64:[" + this.AftBase64 + "]超过规定最大长度（400000位）！");
            return false;
        }
        if (super.isNotEmpty(this.IdcardImgBase64) && this.IdcardImgBase64.length() > 400000) {
            super.setMessage("该请求参数IdcardImgBase64:[" + this.IdcardImgBase64 + "]超过规定最大长度（400000位）！");
            return false;
        }
        if (super.isNotEmpty(this.DeviceType) && this.DeviceType.length() > 20) {
            super.setMessage("该请求参数DeviceType:[" + this.DeviceType + "]超过规定最大长度（20位）！");
            return false;
        }
        if (super.isNotEmpty(this.DeviceNum) && this.DeviceNum.length() > 50) {
            super.setMessage("该请求参数DeviceNum:[" + this.DeviceNum + "]超过规定最大长度（50位）！");
            return false;
        }
        if (super.isNotEmpty(this.TellerNo) && this.TellerNo.length() > 10) {
            super.setMessage("该请求参数TellerNo:[" + this.TellerNo + "]超过规定最大长度（10位）！");
            return false;
        }
        if (super.isNotEmpty(this.sendDeviceIP) && this.sendDeviceIP.length() > 30) {
            super.setMessage("该请求参数sendDeviceIP:[" + this.sendDeviceIP + "]超过规定最大长度（30位）！");
            return false;
        }
        if (super.isNotEmpty(this.sendDeviceOID) && this.sendDeviceOID.length() > 200) {
            super.setMessage("该请求参数sendDeviceOID:[" + this.sendDeviceOID + "]超过规定最大长度（200位）！");
            return false;
        }
        if (super.isNotEmpty(this.TradeCode) && this.TradeCode.length() > 10) {
            super.setMessage("该请求参数TradeCode:[" + this.TradeCode + "]超过规定最大长度（10位）！");
            return false;
        }
		return true;
	}

}
