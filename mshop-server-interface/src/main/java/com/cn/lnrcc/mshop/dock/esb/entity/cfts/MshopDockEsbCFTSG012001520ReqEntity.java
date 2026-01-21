package com.cn.lnrcc.mshop.dock.esb.entity.cfts;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/**
 * @金信微金融--对接层--ESB代理--线上营业厅--线上营业厅业务管理--企业执照信息确认--请求--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-G012001520-企业执照信息确认V1.0.xlsx
 */
public class MshopDockEsbCFTSG012001520ReqEntity extends MshopDockEsbCFTSCommonReqEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 统一社会信用代码 */
    private String RegistNo = null;

    /** 证照编号 */
    private String CertifyNo = null;

    /** 企业名称 */
    private String FirmName = null;

    /** 类型 */
    private String BusiType = null;

    /** 住所 */
    private String Residence = null;

    /** 法定代表人 */
    private String LegalRep = null;

    /** 注册资本 */
    private String RegistCapital = null;

    /** 成立日期 */
    private String EstabDate = null;

    /** 营业期限 */
    private String DurationOper = null;

    /** 经营范围 */
    private String BusiScope = null;

    /** 登记机关 */
    private String RegistOrg = null;

    /** 发证日期 */
    private String CertifyDate = null;

    /** 营业执照照片（前） */
    private String BefBase64 = null;

    /** 设备类型 */
    private String DeviceType = null;

    /** 设备号（用户id） */
    private String DeviceNum = null;

    /** 坐席柜员号 */
    private String TellerNo = null;

    /** 交易码 */
    private String TradeCode = null;

	/**
	 * @return 统一社会信用代码
	 */
	public String getRegistNo() {
		return this.RegistNo;
	}

	/**
	 * @param 统一社会信用代码
	 */
	public void setRegistNo(String RegistNo) {
		this.RegistNo = RegistNo;
	}

	/**
	 * @return 证照编号
	 */
	public String getCertifyNo() {
		return this.CertifyNo;
	}

	/**
	 * @param 证照编号
	 */
	public void setCertifyNo(String CertifyNo) {
		this.CertifyNo = CertifyNo;
	}

	/**
	 * @return 企业名称
	 */
	public String getFirmName() {
		return this.FirmName;
	}

	/**
	 * @param 企业名称
	 */
	public void setFirmName(String FirmName) {
		this.FirmName = FirmName;
	}

	/**
	 * @return 类型
	 */
	public String getBusiType() {
		return this.BusiType;
	}

	/**
	 * @param 类型
	 */
	public void setBusiType(String BusiType) {
		this.BusiType = BusiType;
	}

	/**
	 * @return 住所
	 */
	public String getResidence() {
		return this.Residence;
	}

	/**
	 * @param 住所
	 */
	public void setResidence(String Residence) {
		this.Residence = Residence;
	}

	/**
	 * @return 法定代表人
	 */
	public String getLegalRep() {
		return this.LegalRep;
	}

	/**
	 * @param 法定代表人
	 */
	public void setLegalRep(String LegalRep) {
		this.LegalRep = LegalRep;
	}

	/**
	 * @return 注册资本
	 */
	public String getRegistCapital() {
		return this.RegistCapital;
	}

	/**
	 * @param 注册资本
	 */
	public void setRegistCapital(String RegistCapital) {
		this.RegistCapital = RegistCapital;
	}

	/**
	 * @return 成立日期
	 */
	public String getEstabDate() {
		return this.EstabDate;
	}

	/**
	 * @param 成立日期
	 */
	public void setEstabDate(String EstabDate) {
		this.EstabDate = EstabDate;
	}

	/**
	 * @return 营业期限
	 */
	public String getDurationOper() {
		return this.DurationOper;
	}

	/**
	 * @param 营业期限
	 */
	public void setDurationOper(String DurationOper) {
		this.DurationOper = DurationOper;
	}

	/**
	 * @return 经营范围
	 */
	public String getBusiScope() {
		return this.BusiScope;
	}

	/**
	 * @param 经营范围
	 */
	public void setBusiScope(String BusiScope) {
		this.BusiScope = BusiScope;
	}

	/**
	 * @return 登记机关
	 */
	public String getRegistOrg() {
		return this.RegistOrg;
	}

	/**
	 * @param 登记机关
	 */
	public void setRegistOrg(String RegistOrg) {
		this.RegistOrg = RegistOrg;
	}

	/**
	 * @return 发证日期
	 */
	public String getCertifyDate() {
		return this.CertifyDate;
	}

	/**
	 * @param 发证日期
	 */
	public void setCertifyDate(String CertifyDate) {
		this.CertifyDate = CertifyDate;
	}

	/**
	 * @return 营业执照照片（前）
	 */
	public String getBefBase64() {
		return this.BefBase64;
	}

	/**
	 * @param 营业执照照片（前）
	 */
	public void setBefBase64(String BefBase64) {
		this.BefBase64 = BefBase64;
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
	public Map<String, Object> getMshopDockEsbCFTSG012001520ReqEntityMap() {

		Map<String, Object> mshopDockEsbCFTSG012001520ReqEntityMap = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbCFTSG012001520ReqEntityMapBody = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbCFTSG012001520ReqEntityMapAppHead = super.getMshopDockEsbCFTSCommonReqEntityMap();
        if (mshopDockEsbCFTSG012001520ReqEntityMapAppHead != null) {
            mshopDockEsbCFTSG012001520ReqEntityMapBody.put("AppHead", mshopDockEsbCFTSG012001520ReqEntityMapAppHead);
        }
        // 统一社会信用代码
        mshopDockEsbCFTSG012001520ReqEntityMapBody.put("RegistNo", this.RegistNo);
        // 证照编号
        if (super.isNotEmpty(this.CertifyNo)) {
            mshopDockEsbCFTSG012001520ReqEntityMapBody.put("CertifyNo", this.CertifyNo);
        }
        // 企业名称
        if (super.isNotEmpty(this.FirmName)) {
            mshopDockEsbCFTSG012001520ReqEntityMapBody.put("FirmName", this.FirmName);
        }
        // 类型
        if (super.isNotEmpty(this.BusiType)) {
            mshopDockEsbCFTSG012001520ReqEntityMapBody.put("BusiType", this.BusiType);
        }
        // 住所
        if (super.isNotEmpty(this.Residence)) {
            mshopDockEsbCFTSG012001520ReqEntityMapBody.put("Residence", this.Residence);
        }
        // 法定代表人
        if (super.isNotEmpty(this.LegalRep)) {
            mshopDockEsbCFTSG012001520ReqEntityMapBody.put("LegalRep", this.LegalRep);
        }
        // 注册资本
        if (super.isNotEmpty(this.RegistCapital)) {
            mshopDockEsbCFTSG012001520ReqEntityMapBody.put("RegistCapital", this.RegistCapital);
        }
        // 成立日期
        if (super.isNotEmpty(this.EstabDate)) {
            mshopDockEsbCFTSG012001520ReqEntityMapBody.put("EstabDate", this.EstabDate);
        }
        // 营业期限
        if (super.isNotEmpty(this.DurationOper)) {
            mshopDockEsbCFTSG012001520ReqEntityMapBody.put("DurationOper", this.DurationOper);
        }
        // 经营范围
        if (super.isNotEmpty(this.BusiScope)) {
            mshopDockEsbCFTSG012001520ReqEntityMapBody.put("BusiScope", this.BusiScope);
        }
        // 登记机关
        if (super.isNotEmpty(this.RegistOrg)) {
            mshopDockEsbCFTSG012001520ReqEntityMapBody.put("RegistOrg", this.RegistOrg);
        }
        // 发证日期
        if (super.isNotEmpty(this.CertifyDate)) {
            mshopDockEsbCFTSG012001520ReqEntityMapBody.put("CertifyDate", this.CertifyDate);
        }
        // 营业执照照片（前）
        mshopDockEsbCFTSG012001520ReqEntityMapBody.put("BefBase64", this.BefBase64);
        // 设备类型
        mshopDockEsbCFTSG012001520ReqEntityMapBody.put("DeviceType", this.DeviceType);
        // 设备号（用户id）
        mshopDockEsbCFTSG012001520ReqEntityMapBody.put("DeviceNum", this.DeviceNum);
        // 坐席柜员号
        if (super.isNotEmpty(this.TellerNo)) {
            mshopDockEsbCFTSG012001520ReqEntityMapBody.put("TellerNo", this.TellerNo);
        }
        // 交易码
        if (super.isNotEmpty(this.TradeCode)) {
            mshopDockEsbCFTSG012001520ReqEntityMapBody.put("TradeCode", this.TradeCode);
        }
        mshopDockEsbCFTSG012001520ReqEntityMap.put("Head", super.getMshopDockEsbCommonEntityMap());
        mshopDockEsbCFTSG012001520ReqEntityMap.put("Body", mshopDockEsbCFTSG012001520ReqEntityMapBody);
		return mshopDockEsbCFTSG012001520ReqEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbCFTSG012001520ReqEntityMap(Map<String, Object> mshopDockEsbCFTSG012001520ReqEntityMap) {

        Map<String, Object> mshopDockEsbCFTSG012001520ReqEntityMapHead = (Map<String, Object>) mshopDockEsbCFTSG012001520ReqEntityMap.get("Head");
        Map<String, Object> mshopDockEsbCFTSG012001520ReqEntityMapBody = (Map<String, Object>) mshopDockEsbCFTSG012001520ReqEntityMap.get("Body");
        if (mshopDockEsbCFTSG012001520ReqEntityMapHead != null
        		&& !mshopDockEsbCFTSG012001520ReqEntityMapHead.isEmpty()
        		&& mshopDockEsbCFTSG012001520ReqEntityMapHead.size() > 0) {
            super.setMshopDockEsbCommonEntityMap(mshopDockEsbCFTSG012001520ReqEntityMapHead);
        }
        if (mshopDockEsbCFTSG012001520ReqEntityMapBody == null
        		|| mshopDockEsbCFTSG012001520ReqEntityMapBody.isEmpty()
        		|| mshopDockEsbCFTSG012001520ReqEntityMapBody.size() == 0) {
            return;
        }
        Map<String, Object> mshopDockEsbCFTSG012001520ReqEntityMapAppHead = (Map<String, Object>) mshopDockEsbCFTSG012001520ReqEntityMapBody.get("AppHead");
        if (mshopDockEsbCFTSG012001520ReqEntityMapAppHead != null) {
            super.setMshopDockEsbCFTSCommonReqEntityMap(mshopDockEsbCFTSG012001520ReqEntityMapAppHead);
        }
        // 统一社会信用代码
        this.RegistNo = (String) mshopDockEsbCFTSG012001520ReqEntityMapBody.get("RegistNo");
        // 证照编号
        if (super.isNotEmpty(mshopDockEsbCFTSG012001520ReqEntityMapBody.get("CertifyNo"))) {
            this.CertifyNo = (String) mshopDockEsbCFTSG012001520ReqEntityMapBody.get("CertifyNo");
        }

        // 企业名称
        if (super.isNotEmpty(mshopDockEsbCFTSG012001520ReqEntityMapBody.get("FirmName"))) {
            this.FirmName = (String) mshopDockEsbCFTSG012001520ReqEntityMapBody.get("FirmName");
        }

        // 类型
        if (super.isNotEmpty(mshopDockEsbCFTSG012001520ReqEntityMapBody.get("BusiType"))) {
            this.BusiType = (String) mshopDockEsbCFTSG012001520ReqEntityMapBody.get("BusiType");
        }

        // 住所
        if (super.isNotEmpty(mshopDockEsbCFTSG012001520ReqEntityMapBody.get("Residence"))) {
            this.Residence = (String) mshopDockEsbCFTSG012001520ReqEntityMapBody.get("Residence");
        }

        // 法定代表人
        if (super.isNotEmpty(mshopDockEsbCFTSG012001520ReqEntityMapBody.get("LegalRep"))) {
            this.LegalRep = (String) mshopDockEsbCFTSG012001520ReqEntityMapBody.get("LegalRep");
        }

        // 注册资本
        if (super.isNotEmpty(mshopDockEsbCFTSG012001520ReqEntityMapBody.get("RegistCapital"))) {
            this.RegistCapital = (String) mshopDockEsbCFTSG012001520ReqEntityMapBody.get("RegistCapital");
        }

        // 成立日期
        if (super.isNotEmpty(mshopDockEsbCFTSG012001520ReqEntityMapBody.get("EstabDate"))) {
            this.EstabDate = (String) mshopDockEsbCFTSG012001520ReqEntityMapBody.get("EstabDate");
        }

        // 营业期限
        if (super.isNotEmpty(mshopDockEsbCFTSG012001520ReqEntityMapBody.get("DurationOper"))) {
            this.DurationOper = (String) mshopDockEsbCFTSG012001520ReqEntityMapBody.get("DurationOper");
        }

        // 经营范围
        if (super.isNotEmpty(mshopDockEsbCFTSG012001520ReqEntityMapBody.get("BusiScope"))) {
            this.BusiScope = (String) mshopDockEsbCFTSG012001520ReqEntityMapBody.get("BusiScope");
        }

        // 登记机关
        if (super.isNotEmpty(mshopDockEsbCFTSG012001520ReqEntityMapBody.get("RegistOrg"))) {
            this.RegistOrg = (String) mshopDockEsbCFTSG012001520ReqEntityMapBody.get("RegistOrg");
        }

        // 发证日期
        if (super.isNotEmpty(mshopDockEsbCFTSG012001520ReqEntityMapBody.get("CertifyDate"))) {
            this.CertifyDate = (String) mshopDockEsbCFTSG012001520ReqEntityMapBody.get("CertifyDate");
        }

        // 营业执照照片（前）
        this.BefBase64 = (String) mshopDockEsbCFTSG012001520ReqEntityMapBody.get("BefBase64");
        // 设备类型
        this.DeviceType = (String) mshopDockEsbCFTSG012001520ReqEntityMapBody.get("DeviceType");
        // 设备号（用户id）
        this.DeviceNum = (String) mshopDockEsbCFTSG012001520ReqEntityMapBody.get("DeviceNum");
        // 坐席柜员号
        if (super.isNotEmpty(mshopDockEsbCFTSG012001520ReqEntityMapBody.get("TellerNo"))) {
            this.TellerNo = (String) mshopDockEsbCFTSG012001520ReqEntityMapBody.get("TellerNo");
        }

        // 交易码
        if (super.isNotEmpty(mshopDockEsbCFTSG012001520ReqEntityMapBody.get("TradeCode"))) {
            this.TradeCode = (String) mshopDockEsbCFTSG012001520ReqEntityMapBody.get("TradeCode");
        }

	}

	/**
	 * 对报文中非空字段校验
	 * @return true:校验必须字段正常 false:校验必须字段异常
	 */
	public boolean checkIsEmpty() {
        if (super.isEmpty(this.RegistNo)) {
            super.setMessage("该请求参数RegistNo为空！");
            return false;
        }
        if (super.isEmpty(this.BefBase64)) {
            super.setMessage("该请求参数BefBase64为空！");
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
        if (super.isNotEmpty(this.RegistNo) && this.RegistNo.length() > 64) {
            super.setMessage("该请求参数RegistNo:[" + this.RegistNo + "]超过规定最大长度（64位）！");
            return false;
        }
        if (super.isNotEmpty(this.CertifyNo) && this.CertifyNo.length() > 64) {
            super.setMessage("该请求参数CertifyNo:[" + this.CertifyNo + "]超过规定最大长度（64位）！");
            return false;
        }
        if (super.isNotEmpty(this.FirmName) && this.FirmName.length() > 200) {
            super.setMessage("该请求参数FirmName:[" + this.FirmName + "]超过规定最大长度（200位）！");
            return false;
        }
        if (super.isNotEmpty(this.BusiType) && this.BusiType.length() > 30) {
            super.setMessage("该请求参数BusiType:[" + this.BusiType + "]超过规定最大长度（30位）！");
            return false;
        }
        if (super.isNotEmpty(this.Residence) && this.Residence.length() > 200) {
            super.setMessage("该请求参数Residence:[" + this.Residence + "]超过规定最大长度（200位）！");
            return false;
        }
        if (super.isNotEmpty(this.LegalRep) && this.LegalRep.length() > 50) {
            super.setMessage("该请求参数LegalRep:[" + this.LegalRep + "]超过规定最大长度（50位）！");
            return false;
        }
        if (super.isNotEmpty(this.RegistCapital) && this.RegistCapital.length() > 50) {
            super.setMessage("该请求参数RegistCapital:[" + this.RegistCapital + "]超过规定最大长度（50位）！");
            return false;
        }
        if (super.isNotEmpty(this.EstabDate) && this.EstabDate.length() > 15) {
            super.setMessage("该请求参数EstabDate:[" + this.EstabDate + "]超过规定最大长度（15位）！");
            return false;
        }
        if (super.isNotEmpty(this.DurationOper) && this.DurationOper.length() > 500) {
            super.setMessage("该请求参数DurationOper:[" + this.DurationOper + "]超过规定最大长度（500位）！");
            return false;
        }
        if (super.isNotEmpty(this.BusiScope) && this.BusiScope.length() > 500) {
            super.setMessage("该请求参数BusiScope:[" + this.BusiScope + "]超过规定最大长度（500位）！");
            return false;
        }
        if (super.isNotEmpty(this.RegistOrg) && this.RegistOrg.length() > 500) {
            super.setMessage("该请求参数RegistOrg:[" + this.RegistOrg + "]超过规定最大长度（500位）！");
            return false;
        }
        if (super.isNotEmpty(this.CertifyDate) && this.CertifyDate.length() > 15) {
            super.setMessage("该请求参数CertifyDate:[" + this.CertifyDate + "]超过规定最大长度（15位）！");
            return false;
        }
        if (super.isNotEmpty(this.BefBase64) && this.BefBase64.length() > 200000) {
            super.setMessage("该请求参数BefBase64:[" + this.BefBase64 + "]超过规定最大长度（200000位）！");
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
        if (super.isNotEmpty(this.TradeCode) && this.TradeCode.length() > 10) {
            super.setMessage("该请求参数TradeCode:[" + this.TradeCode + "]超过规定最大长度（10位）！");
            return false;
        }
		return true;
	}

}
