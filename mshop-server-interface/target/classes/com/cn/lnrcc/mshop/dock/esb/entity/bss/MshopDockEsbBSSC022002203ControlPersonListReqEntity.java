package com.cn.lnrcc.mshop.dock.esb.entity.bss;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import com.cn.lnrcc.framework.entity.BaseEntity;

/**
 * @金信微金融--对接层--ESB代理--智能厅堂系统--填单信息维护--对公客户辅助信息预约预填--循环体--请求--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-C022002203-对公客户辅助信息预约预填V1.8.xlsx
 */
public class MshopDockEsbBSSC022002203ControlPersonListReqEntity extends BaseEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 实际控制人 */
    private String controlPersonId = null;

    /** 实际控制人身份类别 */
    private String controlPersonIdentity = null;

    /** 实际控制人名称 */
    private String controlPersonName = null;

    /** 实际控制人证件类型 */
    private String controlPersonIdType = null;

    /** 实际控制人证件号码 */
    private String controlPersonIdNo = null;

    /** 实际控制人联系地址 */
    private String controlPersonAddr = null;

    /** 实际控制人联系电话 */
    private String controlPersonPhone = null;

	/**
	 * @return 实际控制人
	 */
	public String getControlPersonId() {
		return this.controlPersonId;
	}

	/**
	 * @param 实际控制人
	 */
	public void setControlPersonId(String controlPersonId) {
		this.controlPersonId = controlPersonId;
	}

	/**
	 * @return 实际控制人身份类别
	 */
	public String getControlPersonIdentity() {
		return this.controlPersonIdentity;
	}

	/**
	 * @param 实际控制人身份类别
	 */
	public void setControlPersonIdentity(String controlPersonIdentity) {
		this.controlPersonIdentity = controlPersonIdentity;
	}

	/**
	 * @return 实际控制人名称
	 */
	public String getControlPersonName() {
		return this.controlPersonName;
	}

	/**
	 * @param 实际控制人名称
	 */
	public void setControlPersonName(String controlPersonName) {
		this.controlPersonName = controlPersonName;
	}

	/**
	 * @return 实际控制人证件类型
	 */
	public String getControlPersonIdType() {
		return this.controlPersonIdType;
	}

	/**
	 * @param 实际控制人证件类型
	 */
	public void setControlPersonIdType(String controlPersonIdType) {
		this.controlPersonIdType = controlPersonIdType;
	}

	/**
	 * @return 实际控制人证件号码
	 */
	public String getControlPersonIdNo() {
		return this.controlPersonIdNo;
	}

	/**
	 * @param 实际控制人证件号码
	 */
	public void setControlPersonIdNo(String controlPersonIdNo) {
		this.controlPersonIdNo = controlPersonIdNo;
	}

	/**
	 * @return 实际控制人联系地址
	 */
	public String getControlPersonAddr() {
		return this.controlPersonAddr;
	}

	/**
	 * @param 实际控制人联系地址
	 */
	public void setControlPersonAddr(String controlPersonAddr) {
		this.controlPersonAddr = controlPersonAddr;
	}

	/**
	 * @return 实际控制人联系电话
	 */
	public String getControlPersonPhone() {
		return this.controlPersonPhone;
	}

	/**
	 * @param 实际控制人联系电话
	 */
	public void setControlPersonPhone(String controlPersonPhone) {
		this.controlPersonPhone = controlPersonPhone;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbBSSC022002203ControlPersonListReqEntityMap() {

		Map<String, Object> mshopDockEsbBSSC022002203ControlPersonListReqEntityMap = new HashMap<String, Object>();
        // 实际控制人
        if (super.isNotEmpty(this.controlPersonId)) {
            mshopDockEsbBSSC022002203ControlPersonListReqEntityMap.put("controlPersonId", this.controlPersonId);
        }
        // 实际控制人身份类别
        if (super.isNotEmpty(this.controlPersonIdentity)) {
            mshopDockEsbBSSC022002203ControlPersonListReqEntityMap.put("controlPersonIdentity", this.controlPersonIdentity);
        }
        // 实际控制人名称
        if (super.isNotEmpty(this.controlPersonName)) {
            mshopDockEsbBSSC022002203ControlPersonListReqEntityMap.put("controlPersonName", this.controlPersonName);
        }
        // 实际控制人证件类型
        if (super.isNotEmpty(this.controlPersonIdType)) {
            mshopDockEsbBSSC022002203ControlPersonListReqEntityMap.put("controlPersonIdType", this.controlPersonIdType);
        }
        // 实际控制人证件号码
        if (super.isNotEmpty(this.controlPersonIdNo)) {
            mshopDockEsbBSSC022002203ControlPersonListReqEntityMap.put("controlPersonIdNo", this.controlPersonIdNo);
        }
        // 实际控制人联系地址
        if (super.isNotEmpty(this.controlPersonAddr)) {
            mshopDockEsbBSSC022002203ControlPersonListReqEntityMap.put("controlPersonAddr", this.controlPersonAddr);
        }
        // 实际控制人联系电话
        if (super.isNotEmpty(this.controlPersonPhone)) {
            mshopDockEsbBSSC022002203ControlPersonListReqEntityMap.put("controlPersonPhone", this.controlPersonPhone);
        }
		return mshopDockEsbBSSC022002203ControlPersonListReqEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbBSSC022002203ControlPersonListReqEntityMap(Map<String, Object> mshopDockEsbBSSC022002203ControlPersonListReqEntityMap) {

        // 实际控制人
        if (super.isNotEmpty(mshopDockEsbBSSC022002203ControlPersonListReqEntityMap.get("controlPersonId"))) {
            this.controlPersonId = (String) mshopDockEsbBSSC022002203ControlPersonListReqEntityMap.get("controlPersonId");
        }

        // 实际控制人身份类别
        if (super.isNotEmpty(mshopDockEsbBSSC022002203ControlPersonListReqEntityMap.get("controlPersonIdentity"))) {
            this.controlPersonIdentity = (String) mshopDockEsbBSSC022002203ControlPersonListReqEntityMap.get("controlPersonIdentity");
        }

        // 实际控制人名称
        if (super.isNotEmpty(mshopDockEsbBSSC022002203ControlPersonListReqEntityMap.get("controlPersonName"))) {
            this.controlPersonName = (String) mshopDockEsbBSSC022002203ControlPersonListReqEntityMap.get("controlPersonName");
        }

        // 实际控制人证件类型
        if (super.isNotEmpty(mshopDockEsbBSSC022002203ControlPersonListReqEntityMap.get("controlPersonIdType"))) {
            this.controlPersonIdType = (String) mshopDockEsbBSSC022002203ControlPersonListReqEntityMap.get("controlPersonIdType");
        }

        // 实际控制人证件号码
        if (super.isNotEmpty(mshopDockEsbBSSC022002203ControlPersonListReqEntityMap.get("controlPersonIdNo"))) {
            this.controlPersonIdNo = (String) mshopDockEsbBSSC022002203ControlPersonListReqEntityMap.get("controlPersonIdNo");
        }

        // 实际控制人联系地址
        if (super.isNotEmpty(mshopDockEsbBSSC022002203ControlPersonListReqEntityMap.get("controlPersonAddr"))) {
            this.controlPersonAddr = (String) mshopDockEsbBSSC022002203ControlPersonListReqEntityMap.get("controlPersonAddr");
        }

        // 实际控制人联系电话
        if (super.isNotEmpty(mshopDockEsbBSSC022002203ControlPersonListReqEntityMap.get("controlPersonPhone"))) {
            this.controlPersonPhone = (String) mshopDockEsbBSSC022002203ControlPersonListReqEntityMap.get("controlPersonPhone");
        }

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbBSSC022002203ControlPersonListReqEntity(MshopDockEsbBSSC022002203ControlPersonListReqEntity mshopDockEsbBSSC022002203ControlPersonListReqEntity) {

        // 实际控制人
        this.controlPersonId = mshopDockEsbBSSC022002203ControlPersonListReqEntity.getControlPersonId();

        // 实际控制人身份类别
        this.controlPersonIdentity = mshopDockEsbBSSC022002203ControlPersonListReqEntity.getControlPersonIdentity();

        // 实际控制人名称
        this.controlPersonName = mshopDockEsbBSSC022002203ControlPersonListReqEntity.getControlPersonName();

        // 实际控制人证件类型
        this.controlPersonIdType = mshopDockEsbBSSC022002203ControlPersonListReqEntity.getControlPersonIdType();

        // 实际控制人证件号码
        this.controlPersonIdNo = mshopDockEsbBSSC022002203ControlPersonListReqEntity.getControlPersonIdNo();

        // 实际控制人联系地址
        this.controlPersonAddr = mshopDockEsbBSSC022002203ControlPersonListReqEntity.getControlPersonAddr();

        // 实际控制人联系电话
        this.controlPersonPhone = mshopDockEsbBSSC022002203ControlPersonListReqEntity.getControlPersonPhone();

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
        if (super.isNotEmpty(this.controlPersonId) && this.controlPersonId.length() > 32) {
            super.setMessage("该请求参数controlPersonId:[" + this.controlPersonId + "]超过规定最大长度（32位）！");
            return false;
        }
        if (super.isNotEmpty(this.controlPersonIdentity) && this.controlPersonIdentity.length() > 10) {
            super.setMessage("该请求参数controlPersonIdentity:[" + this.controlPersonIdentity + "]超过规定最大长度（10位）！");
            return false;
        }
        if (super.isNotEmpty(this.controlPersonName) && this.controlPersonName.length() > 500) {
            super.setMessage("该请求参数controlPersonName:[" + this.controlPersonName + "]超过规定最大长度（500位）！");
            return false;
        }
        if (super.isNotEmpty(this.controlPersonIdType) && this.controlPersonIdType.length() > 10) {
            super.setMessage("该请求参数controlPersonIdType:[" + this.controlPersonIdType + "]超过规定最大长度（10位）！");
            return false;
        }
        if (super.isNotEmpty(this.controlPersonIdNo) && this.controlPersonIdNo.length() > 80) {
            super.setMessage("该请求参数controlPersonIdNo:[" + this.controlPersonIdNo + "]超过规定最大长度（80位）！");
            return false;
        }
        if (super.isNotEmpty(this.controlPersonAddr) && this.controlPersonAddr.length() > 500) {
            super.setMessage("该请求参数controlPersonAddr:[" + this.controlPersonAddr + "]超过规定最大长度（500位）！");
            return false;
        }
        if (super.isNotEmpty(this.controlPersonPhone) && this.controlPersonPhone.length() > 80) {
            super.setMessage("该请求参数controlPersonPhone:[" + this.controlPersonPhone + "]超过规定最大长度（80位）！");
            return false;
        }
		return true;
	}

}
