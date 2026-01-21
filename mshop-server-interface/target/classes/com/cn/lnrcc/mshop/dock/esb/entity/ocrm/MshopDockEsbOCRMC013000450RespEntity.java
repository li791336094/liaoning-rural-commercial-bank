package com.cn.lnrcc.mshop.dock.esb.entity.ocrm;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/**
 * @金信微金融--对接层--ESB代理--客户关系管理系统（旧）--通用客户信息查询--通过客户号查询OCRM系统客户信息--应答--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-C013000450-通过客户号查询OCRM系统客户信息V1.0.xlsx
 */
public class MshopDockEsbOCRMC013000450RespEntity extends MshopDockEsbOCRMCommonRespEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 成功标识 */
    private String Code = null;

    /** 提示信息 */
    private String Msg = null;

    /** 客户名称 */
    private String CustName = null;

    /** 机构编号 */
    private String OrgId = null;

    /** 机构名称 */
    private String OrgName = null;

    /** 客户经理编号 */
    private String MgrId = null;

    /** 客户经理名称 */
    private String MgrName = null;

	/**
	 * @return 成功标识
	 */
	public String getCode() {
		return this.Code;
	}

	/**
	 * @param 成功标识
	 */
	public void setCode(String Code) {
		this.Code = Code;
	}

	/**
	 * @return 提示信息
	 */
	public String getMsg() {
		return this.Msg;
	}

	/**
	 * @param 提示信息
	 */
	public void setMsg(String Msg) {
		this.Msg = Msg;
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
	 * @return 机构编号
	 */
	public String getOrgId() {
		return this.OrgId;
	}

	/**
	 * @param 机构编号
	 */
	public void setOrgId(String OrgId) {
		this.OrgId = OrgId;
	}

	/**
	 * @return 机构名称
	 */
	public String getOrgName() {
		return this.OrgName;
	}

	/**
	 * @param 机构名称
	 */
	public void setOrgName(String OrgName) {
		this.OrgName = OrgName;
	}

	/**
	 * @return 客户经理编号
	 */
	public String getMgrId() {
		return this.MgrId;
	}

	/**
	 * @param 客户经理编号
	 */
	public void setMgrId(String MgrId) {
		this.MgrId = MgrId;
	}

	/**
	 * @return 客户经理名称
	 */
	public String getMgrName() {
		return this.MgrName;
	}

	/**
	 * @param 客户经理名称
	 */
	public void setMgrName(String MgrName) {
		this.MgrName = MgrName;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbOCRMC013000450RespEntityMap() {

		Map<String, Object> mshopDockEsbOCRMC013000450RespEntityMap = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbOCRMC013000450RespEntityMapBody = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbOCRMC013000450RespEntityMapAppHead = super.getMshopDockEsbOCRMCommonRespEntityMap();
        if (mshopDockEsbOCRMC013000450RespEntityMapAppHead != null) {
            mshopDockEsbOCRMC013000450RespEntityMapBody.put("AppHead", mshopDockEsbOCRMC013000450RespEntityMapAppHead);
        }
        // 成功标识
        if (super.isNotEmpty(this.Code)) {
            mshopDockEsbOCRMC013000450RespEntityMapBody.put("Code", this.Code);
        }
        // 提示信息
        if (super.isNotEmpty(this.Msg)) {
            mshopDockEsbOCRMC013000450RespEntityMapBody.put("Msg", this.Msg);
        }
        // 客户名称
        if (super.isNotEmpty(this.CustName)) {
            mshopDockEsbOCRMC013000450RespEntityMapBody.put("CustName", this.CustName);
        }
        // 机构编号
        if (super.isNotEmpty(this.OrgId)) {
            mshopDockEsbOCRMC013000450RespEntityMapBody.put("OrgId", this.OrgId);
        }
        // 机构名称
        if (super.isNotEmpty(this.OrgName)) {
            mshopDockEsbOCRMC013000450RespEntityMapBody.put("OrgName", this.OrgName);
        }
        // 客户经理编号
        if (super.isNotEmpty(this.MgrId)) {
            mshopDockEsbOCRMC013000450RespEntityMapBody.put("MgrId", this.MgrId);
        }
        // 客户经理名称
        if (super.isNotEmpty(this.MgrName)) {
            mshopDockEsbOCRMC013000450RespEntityMapBody.put("MgrName", this.MgrName);
        }
        mshopDockEsbOCRMC013000450RespEntityMap.put("Head", super.getMshopDockEsbCommonEntityMap());
        mshopDockEsbOCRMC013000450RespEntityMap.put("Body", mshopDockEsbOCRMC013000450RespEntityMapBody);
		return mshopDockEsbOCRMC013000450RespEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbOCRMC013000450RespEntityMap(Map<String, Object> mshopDockEsbOCRMC013000450RespEntityMap) {

        Map<String, Object> mshopDockEsbOCRMC013000450RespEntityMapHead = (Map<String, Object>) mshopDockEsbOCRMC013000450RespEntityMap.get("Head");
        Map<String, Object> mshopDockEsbOCRMC013000450RespEntityMapBody = (Map<String, Object>) mshopDockEsbOCRMC013000450RespEntityMap.get("Body");
        if (mshopDockEsbOCRMC013000450RespEntityMapHead != null
        		&& !mshopDockEsbOCRMC013000450RespEntityMapHead.isEmpty()
        		&& mshopDockEsbOCRMC013000450RespEntityMapHead.size() > 0) {
            super.setMshopDockEsbCommonEntityMap(mshopDockEsbOCRMC013000450RespEntityMapHead);
        }
        if (mshopDockEsbOCRMC013000450RespEntityMapBody == null
        		|| mshopDockEsbOCRMC013000450RespEntityMapBody.isEmpty()
        		|| mshopDockEsbOCRMC013000450RespEntityMapBody.size() == 0) {
            return;
        }
        Map<String, Object> mshopDockEsbOCRMC013000450RespEntityMapAppHead = (Map<String, Object>) mshopDockEsbOCRMC013000450RespEntityMapBody.get("AppHead");
        if (mshopDockEsbOCRMC013000450RespEntityMapAppHead != null) {
            super.setMshopDockEsbOCRMCommonRespEntityMap(mshopDockEsbOCRMC013000450RespEntityMapAppHead);
        }
        // 成功标识
        if (super.isNotEmpty(mshopDockEsbOCRMC013000450RespEntityMapBody.get("Code"))) {
            this.Code = (String) mshopDockEsbOCRMC013000450RespEntityMapBody.get("Code");
        }

        // 提示信息
        if (super.isNotEmpty(mshopDockEsbOCRMC013000450RespEntityMapBody.get("Msg"))) {
            this.Msg = (String) mshopDockEsbOCRMC013000450RespEntityMapBody.get("Msg");
        }

        // 客户名称
        if (super.isNotEmpty(mshopDockEsbOCRMC013000450RespEntityMapBody.get("CustName"))) {
            this.CustName = (String) mshopDockEsbOCRMC013000450RespEntityMapBody.get("CustName");
        }

        // 机构编号
        if (super.isNotEmpty(mshopDockEsbOCRMC013000450RespEntityMapBody.get("OrgId"))) {
            this.OrgId = (String) mshopDockEsbOCRMC013000450RespEntityMapBody.get("OrgId");
        }

        // 机构名称
        if (super.isNotEmpty(mshopDockEsbOCRMC013000450RespEntityMapBody.get("OrgName"))) {
            this.OrgName = (String) mshopDockEsbOCRMC013000450RespEntityMapBody.get("OrgName");
        }

        // 客户经理编号
        if (super.isNotEmpty(mshopDockEsbOCRMC013000450RespEntityMapBody.get("MgrId"))) {
            this.MgrId = (String) mshopDockEsbOCRMC013000450RespEntityMapBody.get("MgrId");
        }

        // 客户经理名称
        if (super.isNotEmpty(mshopDockEsbOCRMC013000450RespEntityMapBody.get("MgrName"))) {
            this.MgrName = (String) mshopDockEsbOCRMC013000450RespEntityMapBody.get("MgrName");
        }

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
        if (super.isNotEmpty(this.Code) && this.Code.length() > 10) {
            super.setMessage("该请求参数Code:[" + this.Code + "]超过规定最大长度（10位）！");
            return false;
        }
        if (super.isNotEmpty(this.Msg) && this.Msg.length() > 500) {
            super.setMessage("该请求参数Msg:[" + this.Msg + "]超过规定最大长度（500位）！");
            return false;
        }
        if (super.isNotEmpty(this.CustName) && this.CustName.length() > 200) {
            super.setMessage("该请求参数CustName:[" + this.CustName + "]超过规定最大长度（200位）！");
            return false;
        }
        if (super.isNotEmpty(this.OrgId) && this.OrgId.length() > 32) {
            super.setMessage("该请求参数OrgId:[" + this.OrgId + "]超过规定最大长度（32位）！");
            return false;
        }
        if (super.isNotEmpty(this.OrgName) && this.OrgName.length() > 200) {
            super.setMessage("该请求参数OrgName:[" + this.OrgName + "]超过规定最大长度（200位）！");
            return false;
        }
        if (super.isNotEmpty(this.MgrId) && this.MgrId.length() > 32) {
            super.setMessage("该请求参数MgrId:[" + this.MgrId + "]超过规定最大长度（32位）！");
            return false;
        }
        if (super.isNotEmpty(this.MgrName) && this.MgrName.length() > 200) {
            super.setMessage("该请求参数MgrName:[" + this.MgrName + "]超过规定最大长度（200位）！");
            return false;
        }
		return true;
	}

}
