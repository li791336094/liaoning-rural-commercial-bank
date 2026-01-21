package com.cn.lnrcc.mshop.dock.esb.entity.crm;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/**
 * @金信微金融--对接层--ESB代理--客户关系管理系统--通用客户信息查询--通过客户号查询CRM系统客户信息--应答--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-C013000449-通过客户号查询CRM系统客户信息V1.0.xlsx
 */
public class MshopDockEsbCRMC013000449RespEntity extends MshopDockEsbCRMCommonRespEntity implements Serializable {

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
	public Map<String, Object> getMshopDockEsbCRMC013000449RespEntityMap() {

		Map<String, Object> mshopDockEsbCRMC013000449RespEntityMap = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbCRMC013000449RespEntityMapBody = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbCRMC013000449RespEntityMapAppHead = super.getMshopDockEsbCRMCommonRespEntityMap();
        if (mshopDockEsbCRMC013000449RespEntityMapAppHead != null) {
            mshopDockEsbCRMC013000449RespEntityMapBody.put("AppHead", mshopDockEsbCRMC013000449RespEntityMapAppHead);
        }
        // 成功标识
        if (super.isNotEmpty(this.Code)) {
            mshopDockEsbCRMC013000449RespEntityMapBody.put("Code", this.Code);
        }
        // 提示信息
        if (super.isNotEmpty(this.Msg)) {
            mshopDockEsbCRMC013000449RespEntityMapBody.put("Msg", this.Msg);
        }
        // 客户名称
        if (super.isNotEmpty(this.CustName)) {
            mshopDockEsbCRMC013000449RespEntityMapBody.put("CustName", this.CustName);
        }
        // 机构编号
        if (super.isNotEmpty(this.OrgId)) {
            mshopDockEsbCRMC013000449RespEntityMapBody.put("OrgId", this.OrgId);
        }
        // 机构名称
        if (super.isNotEmpty(this.OrgName)) {
            mshopDockEsbCRMC013000449RespEntityMapBody.put("OrgName", this.OrgName);
        }
        // 客户经理编号
        if (super.isNotEmpty(this.MgrId)) {
            mshopDockEsbCRMC013000449RespEntityMapBody.put("MgrId", this.MgrId);
        }
        // 客户经理名称
        if (super.isNotEmpty(this.MgrName)) {
            mshopDockEsbCRMC013000449RespEntityMapBody.put("MgrName", this.MgrName);
        }
        mshopDockEsbCRMC013000449RespEntityMap.put("Head", super.getMshopDockEsbCommonEntityMap());
        mshopDockEsbCRMC013000449RespEntityMap.put("Body", mshopDockEsbCRMC013000449RespEntityMapBody);
		return mshopDockEsbCRMC013000449RespEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbCRMC013000449RespEntityMap(Map<String, Object> mshopDockEsbCRMC013000449RespEntityMap) {

        Map<String, Object> mshopDockEsbCRMC013000449RespEntityMapHead = (Map<String, Object>) mshopDockEsbCRMC013000449RespEntityMap.get("Head");
        Map<String, Object> mshopDockEsbCRMC013000449RespEntityMapBody = (Map<String, Object>) mshopDockEsbCRMC013000449RespEntityMap.get("Body");
        if (mshopDockEsbCRMC013000449RespEntityMapHead != null
        		&& !mshopDockEsbCRMC013000449RespEntityMapHead.isEmpty()
        		&& mshopDockEsbCRMC013000449RespEntityMapHead.size() > 0) {
            super.setMshopDockEsbCommonEntityMap(mshopDockEsbCRMC013000449RespEntityMapHead);
        }
        if (mshopDockEsbCRMC013000449RespEntityMapBody == null
        		|| mshopDockEsbCRMC013000449RespEntityMapBody.isEmpty()
        		|| mshopDockEsbCRMC013000449RespEntityMapBody.size() == 0) {
            return;
        }
        Map<String, Object> mshopDockEsbCRMC013000449RespEntityMapAppHead = (Map<String, Object>) mshopDockEsbCRMC013000449RespEntityMapBody.get("AppHead");
        if (mshopDockEsbCRMC013000449RespEntityMapAppHead != null) {
            super.setMshopDockEsbCRMCommonRespEntityMap(mshopDockEsbCRMC013000449RespEntityMapAppHead);
        }
        // 成功标识
        if (super.isNotEmpty(mshopDockEsbCRMC013000449RespEntityMapBody.get("Code"))) {
            this.Code = (String) mshopDockEsbCRMC013000449RespEntityMapBody.get("Code");
        }

        // 提示信息
        if (super.isNotEmpty(mshopDockEsbCRMC013000449RespEntityMapBody.get("Msg"))) {
            this.Msg = (String) mshopDockEsbCRMC013000449RespEntityMapBody.get("Msg");
        }

        // 客户名称
        if (super.isNotEmpty(mshopDockEsbCRMC013000449RespEntityMapBody.get("CustName"))) {
            this.CustName = (String) mshopDockEsbCRMC013000449RespEntityMapBody.get("CustName");
        }

        // 机构编号
        if (super.isNotEmpty(mshopDockEsbCRMC013000449RespEntityMapBody.get("OrgId"))) {
            this.OrgId = (String) mshopDockEsbCRMC013000449RespEntityMapBody.get("OrgId");
        }

        // 机构名称
        if (super.isNotEmpty(mshopDockEsbCRMC013000449RespEntityMapBody.get("OrgName"))) {
            this.OrgName = (String) mshopDockEsbCRMC013000449RespEntityMapBody.get("OrgName");
        }

        // 客户经理编号
        if (super.isNotEmpty(mshopDockEsbCRMC013000449RespEntityMapBody.get("MgrId"))) {
            this.MgrId = (String) mshopDockEsbCRMC013000449RespEntityMapBody.get("MgrId");
        }

        // 客户经理名称
        if (super.isNotEmpty(mshopDockEsbCRMC013000449RespEntityMapBody.get("MgrName"))) {
            this.MgrName = (String) mshopDockEsbCRMC013000449RespEntityMapBody.get("MgrName");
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
