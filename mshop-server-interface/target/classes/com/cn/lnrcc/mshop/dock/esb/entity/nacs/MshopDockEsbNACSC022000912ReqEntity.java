package com.cn.lnrcc.mshop.dock.esb.entity.nacs;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/**
 * @金信微金融--对接服务层--ESB代理--农信银网联系统--客户签约管理--开户方签约--请求--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-C022000912-开户方签约V1.1.xlsx
 */
public class MshopDockEsbNACSC022000912ReqEntity extends MshopDockEsbNACSCommonReqEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 操作类型 */
    private String opType = null;

    /** 证件类型 */
    private String certType = null;

    /** 证件号码 */
    private String certNo = null;

    /** 户名 */
    private String custName = null;

    /** 签约账号 */
    private String payAccount = null;

    /** 付款人账户类型 */
    private String custType = null;

    /** 手机号 */
    private String mobileNo = null;

    /** 三方支付机构号 */
    private String ThrPtyBankId = null;

    /** 商户回跳地址 */
    private String callBackUrl = null;

	/**
	 * @return 操作类型
	 */
	public String getOpType() {
		return this.opType;
	}

	/**
	 * @param 操作类型
	 */
	public void setOpType(String opType) {
		this.opType = opType;
	}

	/**
	 * @return 证件类型
	 */
	public String getCertType() {
		return this.certType;
	}

	/**
	 * @param 证件类型
	 */
	public void setCertType(String certType) {
		this.certType = certType;
	}

	/**
	 * @return 证件号码
	 */
	public String getCertNo() {
		return this.certNo;
	}

	/**
	 * @param 证件号码
	 */
	public void setCertNo(String certNo) {
		this.certNo = certNo;
	}

	/**
	 * @return 户名
	 */
	public String getCustName() {
		return this.custName;
	}

	/**
	 * @param 户名
	 */
	public void setCustName(String custName) {
		this.custName = custName;
	}

	/**
	 * @return 签约账号
	 */
	public String getPayAccount() {
		return this.payAccount;
	}

	/**
	 * @param 签约账号
	 */
	public void setPayAccount(String payAccount) {
		this.payAccount = payAccount;
	}

	/**
	 * @return 付款人账户类型
	 */
	public String getCustType() {
		return this.custType;
	}

	/**
	 * @param 付款人账户类型
	 */
	public void setCustType(String custType) {
		this.custType = custType;
	}

	/**
	 * @return 手机号
	 */
	public String getMobileNo() {
		return this.mobileNo;
	}

	/**
	 * @param 手机号
	 */
	public void setMobileNo(String mobileNo) {
		this.mobileNo = mobileNo;
	}

	/**
	 * @return 三方支付机构号
	 */
	public String getThrPtyBankId() {
		return this.ThrPtyBankId;
	}

	/**
	 * @param 三方支付机构号
	 */
	public void setThrPtyBankId(String ThrPtyBankId) {
		this.ThrPtyBankId = ThrPtyBankId;
	}

	/**
	 * @return 商户回跳地址
	 */
	public String getCallBackUrl() {
		return this.callBackUrl;
	}

	/**
	 * @param 商户回跳地址
	 */
	public void setCallBackUrl(String callBackUrl) {
		this.callBackUrl = callBackUrl;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbNACSC022000912ReqEntityMap() {

		Map<String, Object> mshopDockEsbNACSC022000912ReqEntityMap = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbNACSC022000912ReqEntityMapBody = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbNACSC022000912ReqEntityMapAppHead = super.getMshopDockEsbNACSCommonReqEntityMap();
        if (mshopDockEsbNACSC022000912ReqEntityMapAppHead != null
        		&& !mshopDockEsbNACSC022000912ReqEntityMapAppHead.isEmpty()
        		&& mshopDockEsbNACSC022000912ReqEntityMapAppHead.size() > 0) {
            mshopDockEsbNACSC022000912ReqEntityMapBody.put("AppHead", mshopDockEsbNACSC022000912ReqEntityMapAppHead);
        }
        // 操作类型
        mshopDockEsbNACSC022000912ReqEntityMapBody.put("opType", this.opType);
        // 证件类型
        mshopDockEsbNACSC022000912ReqEntityMapBody.put("certType", this.certType);
        // 证件号码
        mshopDockEsbNACSC022000912ReqEntityMapBody.put("certNo", this.certNo);
        // 户名
        if (super.isNotEmpty(this.custName)) {
            mshopDockEsbNACSC022000912ReqEntityMapBody.put("custName", this.custName);
        }
        // 签约账号
        if (super.isNotEmpty(this.payAccount)) {
            mshopDockEsbNACSC022000912ReqEntityMapBody.put("payAccount", this.payAccount);
        }
        // 付款人账户类型
        mshopDockEsbNACSC022000912ReqEntityMapBody.put("custType", this.custType);
        // 手机号
        if (super.isNotEmpty(this.mobileNo)) {
            mshopDockEsbNACSC022000912ReqEntityMapBody.put("mobileNo", this.mobileNo);
        }
        // 三方支付机构号
        mshopDockEsbNACSC022000912ReqEntityMapBody.put("ThrPtyBankId", this.ThrPtyBankId);
        // 商户回跳地址
        if (super.isNotEmpty(this.callBackUrl)) {
            mshopDockEsbNACSC022000912ReqEntityMapBody.put("callBackUrl", this.callBackUrl);
        }
        mshopDockEsbNACSC022000912ReqEntityMap.put("Head", super.getMshopDockEsbCommonEntityMap());
        mshopDockEsbNACSC022000912ReqEntityMap.put("Body", mshopDockEsbNACSC022000912ReqEntityMapBody);
		return mshopDockEsbNACSC022000912ReqEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbNACSC022000912ReqEntityMap(Map<String, Object> mshopDockEsbNACSC022000912ReqEntityMap) {

        Map<String, Object> mshopDockEsbNACSC022000912ReqEntityMapHead = (Map<String, Object>) mshopDockEsbNACSC022000912ReqEntityMap.get("Head");
        Map<String, Object> mshopDockEsbNACSC022000912ReqEntityMapBody = (Map<String, Object>) mshopDockEsbNACSC022000912ReqEntityMap.get("Body");
        if (mshopDockEsbNACSC022000912ReqEntityMapHead != null
        		&& !mshopDockEsbNACSC022000912ReqEntityMapHead.isEmpty()
        		&& mshopDockEsbNACSC022000912ReqEntityMapHead.size() > 0) {
            super.setMshopDockEsbCommonEntityMap(mshopDockEsbNACSC022000912ReqEntityMapHead);
        }
        if (mshopDockEsbNACSC022000912ReqEntityMapBody == null
        		|| mshopDockEsbNACSC022000912ReqEntityMapBody.isEmpty()
        		|| mshopDockEsbNACSC022000912ReqEntityMapBody.size() == 0) {
            return;
        }
        Map<String, Object> mshopDockEsbNACSC022000912ReqEntityMapAppHead = (Map<String, Object>) mshopDockEsbNACSC022000912ReqEntityMapBody.get("AppHead");
        if (mshopDockEsbNACSC022000912ReqEntityMapAppHead != null
        		&& !mshopDockEsbNACSC022000912ReqEntityMapAppHead.isEmpty()
        		&& mshopDockEsbNACSC022000912ReqEntityMapAppHead.size() > 0) {
            super.setMshopDockEsbNACSCommonReqEntityMap(mshopDockEsbNACSC022000912ReqEntityMapAppHead);
        }
        // 操作类型
        this.opType = (String) mshopDockEsbNACSC022000912ReqEntityMapBody.get("opType");
        // 证件类型
        this.certType = (String) mshopDockEsbNACSC022000912ReqEntityMapBody.get("certType");
        // 证件号码
        this.certNo = (String) mshopDockEsbNACSC022000912ReqEntityMapBody.get("certNo");
        // 户名
        if (super.isNotEmpty(mshopDockEsbNACSC022000912ReqEntityMapBody.get("custName"))) {
            this.custName = (String) mshopDockEsbNACSC022000912ReqEntityMapBody.get("custName");
        }

        // 签约账号
        if (super.isNotEmpty(mshopDockEsbNACSC022000912ReqEntityMapBody.get("payAccount"))) {
            this.payAccount = (String) mshopDockEsbNACSC022000912ReqEntityMapBody.get("payAccount");
        }

        // 付款人账户类型
        this.custType = (String) mshopDockEsbNACSC022000912ReqEntityMapBody.get("custType");
        // 手机号
        if (super.isNotEmpty(mshopDockEsbNACSC022000912ReqEntityMapBody.get("mobileNo"))) {
            this.mobileNo = (String) mshopDockEsbNACSC022000912ReqEntityMapBody.get("mobileNo");
        }

        // 三方支付机构号
        this.ThrPtyBankId = (String) mshopDockEsbNACSC022000912ReqEntityMapBody.get("ThrPtyBankId");
        // 商户回跳地址
        if (super.isNotEmpty(mshopDockEsbNACSC022000912ReqEntityMapBody.get("callBackUrl"))) {
            this.callBackUrl = (String) mshopDockEsbNACSC022000912ReqEntityMapBody.get("callBackUrl");
        }

	}

	/**
	 * 对报文中非空字段校验
	 * @return true:校验必须字段正常 false:校验必须字段异常
	 */
	public boolean checkIsEmpty() {
        if (super.isEmpty(this.opType)) {
            super.setMessage("该请求参数opType为空！");
            return false;
        }
        if (super.isEmpty(this.certType)) {
            super.setMessage("该请求参数certType为空！");
            return false;
        }
        if (super.isEmpty(this.certNo)) {
            super.setMessage("该请求参数certNo为空！");
            return false;
        }
        if (super.isEmpty(this.custType)) {
            super.setMessage("该请求参数custType为空！");
            return false;
        }
        if (super.isEmpty(this.ThrPtyBankId)) {
            super.setMessage("该请求参数ThrPtyBankId为空！");
            return false;
        }
		return true;
	}

	/**
	 * 对报文中规定最大长度的字段校验
	 * @return true:校验规定最大长度的字段正常 false:校验规定最大长度的字段异常
	 */
	public boolean checkOverBit() {
        if (super.isNotEmpty(this.opType) && this.opType.length() > 3) {
            super.setMessage("该请求参数opType:[" + this.opType + "]超过规定最大长度（3位）！");
            return false;
        }
        if (super.isNotEmpty(this.certType) && this.certType.length() > 6) {
            super.setMessage("该请求参数certType:[" + this.certType + "]超过规定最大长度（6位）！");
            return false;
        }
        if (super.isNotEmpty(this.certNo) && this.certNo.length() > 30) {
            super.setMessage("该请求参数certNo:[" + this.certNo + "]超过规定最大长度（30位）！");
            return false;
        }
        if (super.isNotEmpty(this.custName) && this.custName.length() > 60) {
            super.setMessage("该请求参数custName:[" + this.custName + "]超过规定最大长度（60位）！");
            return false;
        }
        if (super.isNotEmpty(this.payAccount) && this.payAccount.length() > 32) {
            super.setMessage("该请求参数payAccount:[" + this.payAccount + "]超过规定最大长度（32位）！");
            return false;
        }
        if (super.isNotEmpty(this.custType) && this.custType.length() > 5) {
            super.setMessage("该请求参数custType:[" + this.custType + "]超过规定最大长度（5位）！");
            return false;
        }
        if (super.isNotEmpty(this.mobileNo) && this.mobileNo.length() > 15) {
            super.setMessage("该请求参数mobileNo:[" + this.mobileNo + "]超过规定最大长度（15位）！");
            return false;
        }
        if (super.isNotEmpty(this.ThrPtyBankId) && this.ThrPtyBankId.length() > 12) {
            super.setMessage("该请求参数ThrPtyBankId:[" + this.ThrPtyBankId + "]超过规定最大长度（12位）！");
            return false;
        }
        if (super.isNotEmpty(this.callBackUrl) && this.callBackUrl.length() > 512) {
            super.setMessage("该请求参数callBackUrl:[" + this.callBackUrl + "]超过规定最大长度（512位）！");
            return false;
        }
		return true;
	}

}
