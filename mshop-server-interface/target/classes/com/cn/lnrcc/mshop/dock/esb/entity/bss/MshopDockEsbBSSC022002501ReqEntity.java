package com.cn.lnrcc.mshop.dock.esb.entity.bss;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/**
 * @金信微金融--对接层--ESB代理--智能厅堂系统--网点服务--渠道实时排队机取号--请求--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-C022002501-渠道实时排队机取号V1.5.xlsx
 */
public class MshopDockEsbBSSC022002501ReqEntity extends MshopDockEsbBSSCommonReqEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 机构号 */
    private String Brno = null;

    /** 设备唯一标识 */
    private String DeviceNo = null;

    /** 业务ID */
    private String BsID = null;

    /** 综合评级 */
    private String CustGrd = null;

    /** 特征码 */
    private String FeatureCode = null;

    /** 客户号 */
    private String CustNo = null;

    /** 账号 */
    private String AcNum = null;

    /** 手机号 */
    private String TelNo = null;

    /** 证件类型 */
    private String IDType = null;

    /** 证件号码 */
    private String IDCode = null;

    /** 客户经理号 */
    private String TlrNo = null;

    /** 客户名称 */
    private String CustName = null;

    /** 金额 */
    private String bal = null;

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
	 * @return 设备唯一标识
	 */
	public String getDeviceNo() {
		return this.DeviceNo;
	}

	/**
	 * @param 设备唯一标识
	 */
	public void setDeviceNo(String DeviceNo) {
		this.DeviceNo = DeviceNo;
	}

	/**
	 * @return 业务ID
	 */
	public String getBsID() {
		return this.BsID;
	}

	/**
	 * @param 业务ID
	 */
	public void setBsID(String BsID) {
		this.BsID = BsID;
	}

	/**
	 * @return 综合评级
	 */
	public String getCustGrd() {
		return this.CustGrd;
	}

	/**
	 * @param 综合评级
	 */
	public void setCustGrd(String CustGrd) {
		this.CustGrd = CustGrd;
	}

	/**
	 * @return 特征码
	 */
	public String getFeatureCode() {
		return this.FeatureCode;
	}

	/**
	 * @param 特征码
	 */
	public void setFeatureCode(String FeatureCode) {
		this.FeatureCode = FeatureCode;
	}

	/**
	 * @return 客户号
	 */
	public String getCustNo() {
		return this.CustNo;
	}

	/**
	 * @param 客户号
	 */
	public void setCustNo(String CustNo) {
		this.CustNo = CustNo;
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
	 * @return 手机号
	 */
	public String getTelNo() {
		return this.TelNo;
	}

	/**
	 * @param 手机号
	 */
	public void setTelNo(String TelNo) {
		this.TelNo = TelNo;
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
	 * @return 客户经理号
	 */
	public String getTlrNo() {
		return this.TlrNo;
	}

	/**
	 * @param 客户经理号
	 */
	public void setTlrNo(String TlrNo) {
		this.TlrNo = TlrNo;
	}

	/**
	 * @return 客户名称
	 */
	public String getCustName() {
		return this.CustName;
	}

	/**
	 * @param 客户名称
	 */
	public void setCustName(String CustName) {
		this.CustName = CustName;
	}

	/**
	 * @return 金额
	 */
	public String getBal() {
		return this.bal;
	}

	/**
	 * @param 金额
	 */
	public void setBal(String bal) {
		this.bal = bal;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbBSSC022002501ReqEntityMap() {

		Map<String, Object> mshopDockEsbBSSC022002501ReqEntityMap = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbBSSC022002501ReqEntityMapBody = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbBSSC022002501ReqEntityMapAppHead = super.getMshopDockEsbBSSCommonReqEntityMap();
        if (mshopDockEsbBSSC022002501ReqEntityMapAppHead != null) {
            mshopDockEsbBSSC022002501ReqEntityMapBody.put("AppHead", mshopDockEsbBSSC022002501ReqEntityMapAppHead);
        }
        // 机构号
        mshopDockEsbBSSC022002501ReqEntityMapBody.put("Brno", this.Brno);
        // 设备唯一标识
        mshopDockEsbBSSC022002501ReqEntityMapBody.put("DeviceNo", this.DeviceNo);
        // 业务ID
        mshopDockEsbBSSC022002501ReqEntityMapBody.put("BsID", this.BsID);
        // 综合评级
        if (super.isNotEmpty(this.CustGrd)) {
            mshopDockEsbBSSC022002501ReqEntityMapBody.put("CustGrd", this.CustGrd);
        }
        // 特征码
        mshopDockEsbBSSC022002501ReqEntityMapBody.put("FeatureCode", this.FeatureCode);
        // 客户号
        if (super.isNotEmpty(this.CustNo)) {
            mshopDockEsbBSSC022002501ReqEntityMapBody.put("CustNo", this.CustNo);
        }
        // 账号
        if (super.isNotEmpty(this.AcNum)) {
            mshopDockEsbBSSC022002501ReqEntityMapBody.put("AcNum", this.AcNum);
        }
        // 手机号
        if (super.isNotEmpty(this.TelNo)) {
            mshopDockEsbBSSC022002501ReqEntityMapBody.put("TelNo", this.TelNo);
        }
        // 证件类型
        if (super.isNotEmpty(this.IDType)) {
            mshopDockEsbBSSC022002501ReqEntityMapBody.put("IDType", this.IDType);
        }
        // 证件号码
        if (super.isNotEmpty(this.IDCode)) {
            mshopDockEsbBSSC022002501ReqEntityMapBody.put("IDCode", this.IDCode);
        }
        // 客户经理号
        if (super.isNotEmpty(this.TlrNo)) {
            mshopDockEsbBSSC022002501ReqEntityMapBody.put("TlrNo", this.TlrNo);
        }
        // 客户名称
        if (super.isNotEmpty(this.CustName)) {
            mshopDockEsbBSSC022002501ReqEntityMapBody.put("CustName", this.CustName);
        }
        // 金额
        if (super.isNotEmpty(this.bal)) {
            mshopDockEsbBSSC022002501ReqEntityMapBody.put("bal", this.bal);
        }
        mshopDockEsbBSSC022002501ReqEntityMap.put("Head", super.getMshopDockEsbCommonEntityMap());
        mshopDockEsbBSSC022002501ReqEntityMap.put("Body", mshopDockEsbBSSC022002501ReqEntityMapBody);
		return mshopDockEsbBSSC022002501ReqEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbBSSC022002501ReqEntityMap(Map<String, Object> mshopDockEsbBSSC022002501ReqEntityMap) {

        Map<String, Object> mshopDockEsbBSSC022002501ReqEntityMapHead = (Map<String, Object>) mshopDockEsbBSSC022002501ReqEntityMap.get("Head");
        Map<String, Object> mshopDockEsbBSSC022002501ReqEntityMapBody = (Map<String, Object>) mshopDockEsbBSSC022002501ReqEntityMap.get("Body");
        if (mshopDockEsbBSSC022002501ReqEntityMapHead != null
        		&& !mshopDockEsbBSSC022002501ReqEntityMapHead.isEmpty()
        		&& mshopDockEsbBSSC022002501ReqEntityMapHead.size() > 0) {
            super.setMshopDockEsbCommonEntityMap(mshopDockEsbBSSC022002501ReqEntityMapHead);
        }
        if (mshopDockEsbBSSC022002501ReqEntityMapBody == null
        		|| mshopDockEsbBSSC022002501ReqEntityMapBody.isEmpty()
        		|| mshopDockEsbBSSC022002501ReqEntityMapBody.size() == 0) {
            return;
        }
        Map<String, Object> mshopDockEsbBSSC022002501ReqEntityMapAppHead = (Map<String, Object>) mshopDockEsbBSSC022002501ReqEntityMapBody.get("AppHead");
        if (mshopDockEsbBSSC022002501ReqEntityMapAppHead != null) {
            super.setMshopDockEsbBSSCommonReqEntityMap(mshopDockEsbBSSC022002501ReqEntityMapAppHead);
        }
        // 机构号
        this.Brno = (String) mshopDockEsbBSSC022002501ReqEntityMapBody.get("Brno");
        // 设备唯一标识
        this.DeviceNo = (String) mshopDockEsbBSSC022002501ReqEntityMapBody.get("DeviceNo");
        // 业务ID
        this.BsID = (String) mshopDockEsbBSSC022002501ReqEntityMapBody.get("BsID");
        // 综合评级
        if (super.isNotEmpty(mshopDockEsbBSSC022002501ReqEntityMapBody.get("CustGrd"))) {
            this.CustGrd = (String) mshopDockEsbBSSC022002501ReqEntityMapBody.get("CustGrd");
        }

        // 特征码
        this.FeatureCode = (String) mshopDockEsbBSSC022002501ReqEntityMapBody.get("FeatureCode");
        // 客户号
        if (super.isNotEmpty(mshopDockEsbBSSC022002501ReqEntityMapBody.get("CustNo"))) {
            this.CustNo = (String) mshopDockEsbBSSC022002501ReqEntityMapBody.get("CustNo");
        }

        // 账号
        if (super.isNotEmpty(mshopDockEsbBSSC022002501ReqEntityMapBody.get("AcNum"))) {
            this.AcNum = (String) mshopDockEsbBSSC022002501ReqEntityMapBody.get("AcNum");
        }

        // 手机号
        if (super.isNotEmpty(mshopDockEsbBSSC022002501ReqEntityMapBody.get("TelNo"))) {
            this.TelNo = (String) mshopDockEsbBSSC022002501ReqEntityMapBody.get("TelNo");
        }

        // 证件类型
        if (super.isNotEmpty(mshopDockEsbBSSC022002501ReqEntityMapBody.get("IDType"))) {
            this.IDType = (String) mshopDockEsbBSSC022002501ReqEntityMapBody.get("IDType");
        }

        // 证件号码
        if (super.isNotEmpty(mshopDockEsbBSSC022002501ReqEntityMapBody.get("IDCode"))) {
            this.IDCode = (String) mshopDockEsbBSSC022002501ReqEntityMapBody.get("IDCode");
        }

        // 客户经理号
        if (super.isNotEmpty(mshopDockEsbBSSC022002501ReqEntityMapBody.get("TlrNo"))) {
            this.TlrNo = (String) mshopDockEsbBSSC022002501ReqEntityMapBody.get("TlrNo");
        }

        // 客户名称
        if (super.isNotEmpty(mshopDockEsbBSSC022002501ReqEntityMapBody.get("CustName"))) {
            this.CustName = (String) mshopDockEsbBSSC022002501ReqEntityMapBody.get("CustName");
        }

        // 金额
        if (super.isNotEmpty(mshopDockEsbBSSC022002501ReqEntityMapBody.get("bal"))) {
            this.bal = (String) mshopDockEsbBSSC022002501ReqEntityMapBody.get("bal");
        }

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
        if (super.isEmpty(this.DeviceNo)) {
            super.setMessage("该请求参数DeviceNo为空！");
            return false;
        }
        if (super.isEmpty(this.BsID)) {
            super.setMessage("该请求参数BsID为空！");
            return false;
        }
        if (super.isEmpty(this.FeatureCode)) {
            super.setMessage("该请求参数FeatureCode为空！");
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
        if (super.isNotEmpty(this.DeviceNo) && this.DeviceNo.length() > 30) {
            super.setMessage("该请求参数DeviceNo:[" + this.DeviceNo + "]超过规定最大长度（30位）！");
            return false;
        }
        if (super.isNotEmpty(this.BsID) && this.BsID.length() > 20) {
            super.setMessage("该请求参数BsID:[" + this.BsID + "]超过规定最大长度（20位）！");
            return false;
        }
        if (super.isNotEmpty(this.CustGrd) && this.CustGrd.length() > 3) {
            super.setMessage("该请求参数CustGrd:[" + this.CustGrd + "]超过规定最大长度（3位）！");
            return false;
        }
        if (super.isNotEmpty(this.FeatureCode) && this.FeatureCode.length() > 20) {
            super.setMessage("该请求参数FeatureCode:[" + this.FeatureCode + "]超过规定最大长度（20位）！");
            return false;
        }
        if (super.isNotEmpty(this.CustNo) && this.CustNo.length() > 20) {
            super.setMessage("该请求参数CustNo:[" + this.CustNo + "]超过规定最大长度（20位）！");
            return false;
        }
        if (super.isNotEmpty(this.AcNum) && this.AcNum.length() > 20) {
            super.setMessage("该请求参数AcNum:[" + this.AcNum + "]超过规定最大长度（20位）！");
            return false;
        }
        if (super.isNotEmpty(this.TelNo) && this.TelNo.length() > 20) {
            super.setMessage("该请求参数TelNo:[" + this.TelNo + "]超过规定最大长度（20位）！");
            return false;
        }
        if (super.isNotEmpty(this.IDType) && this.IDType.length() > 5) {
            super.setMessage("该请求参数IDType:[" + this.IDType + "]超过规定最大长度（5位）！");
            return false;
        }
        if (super.isNotEmpty(this.IDCode) && this.IDCode.length() > 30) {
            super.setMessage("该请求参数IDCode:[" + this.IDCode + "]超过规定最大长度（30位）！");
            return false;
        }
        if (super.isNotEmpty(this.TlrNo) && this.TlrNo.length() > 10) {
            super.setMessage("该请求参数TlrNo:[" + this.TlrNo + "]超过规定最大长度（10位）！");
            return false;
        }
        if (super.isNotEmpty(this.CustName) && this.CustName.length() > 100) {
            super.setMessage("该请求参数CustName:[" + this.CustName + "]超过规定最大长度（100位）！");
            return false;
        }
        if (super.isNotEmpty(this.bal) && this.bal.length() > 50) {
            super.setMessage("该请求参数bal:[" + this.bal + "]超过规定最大长度（50位）！");
            return false;
        }
		return true;
	}

}
