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
public class MshopDockEsbBSSC022002203SuperBranchListReqEntity extends BaseEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 上级机构 */
    private String superBranchId = null;

    /** 上级机构类型 */
    private String superBranchType = null;

    /** 上级机构名称 */
    private String superBranchName = null;

    /** 上级机构证件类型 */
    private String superBranchIdType = null;

    /** 上级机构证件号码 */
    private String superBranchIdNo = null;

	/**
	 * @return 上级机构
	 */
	public String getSuperBranchId() {
		return this.superBranchId;
	}

	/**
	 * @param 上级机构
	 */
	public void setSuperBranchId(String superBranchId) {
		this.superBranchId = superBranchId;
	}

	/**
	 * @return 上级机构类型
	 */
	public String getSuperBranchType() {
		return this.superBranchType;
	}

	/**
	 * @param 上级机构类型
	 */
	public void setSuperBranchType(String superBranchType) {
		this.superBranchType = superBranchType;
	}

	/**
	 * @return 上级机构名称
	 */
	public String getSuperBranchName() {
		return this.superBranchName;
	}

	/**
	 * @param 上级机构名称
	 */
	public void setSuperBranchName(String superBranchName) {
		this.superBranchName = superBranchName;
	}

	/**
	 * @return 上级机构证件类型
	 */
	public String getSuperBranchIdType() {
		return this.superBranchIdType;
	}

	/**
	 * @param 上级机构证件类型
	 */
	public void setSuperBranchIdType(String superBranchIdType) {
		this.superBranchIdType = superBranchIdType;
	}

	/**
	 * @return 上级机构证件号码
	 */
	public String getSuperBranchIdNo() {
		return this.superBranchIdNo;
	}

	/**
	 * @param 上级机构证件号码
	 */
	public void setSuperBranchIdNo(String superBranchIdNo) {
		this.superBranchIdNo = superBranchIdNo;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbBSSC022002203SuperBranchListReqEntityMap() {

		Map<String, Object> mshopDockEsbBSSC022002203SuperBranchListReqEntityMap = new HashMap<String, Object>();
        // 上级机构
        if (super.isNotEmpty(this.superBranchId)) {
            mshopDockEsbBSSC022002203SuperBranchListReqEntityMap.put("superBranchId", this.superBranchId);
        }
        // 上级机构类型
        if (super.isNotEmpty(this.superBranchType)) {
            mshopDockEsbBSSC022002203SuperBranchListReqEntityMap.put("superBranchType", this.superBranchType);
        }
        // 上级机构名称
        if (super.isNotEmpty(this.superBranchName)) {
            mshopDockEsbBSSC022002203SuperBranchListReqEntityMap.put("superBranchName", this.superBranchName);
        }
        // 上级机构证件类型
        if (super.isNotEmpty(this.superBranchIdType)) {
            mshopDockEsbBSSC022002203SuperBranchListReqEntityMap.put("superBranchIdType", this.superBranchIdType);
        }
        // 上级机构证件号码
        if (super.isNotEmpty(this.superBranchIdNo)) {
            mshopDockEsbBSSC022002203SuperBranchListReqEntityMap.put("superBranchIdNo", this.superBranchIdNo);
        }
		return mshopDockEsbBSSC022002203SuperBranchListReqEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbBSSC022002203SuperBranchListReqEntityMap(Map<String, Object> mshopDockEsbBSSC022002203SuperBranchListReqEntityMap) {

        // 上级机构
        if (super.isNotEmpty(mshopDockEsbBSSC022002203SuperBranchListReqEntityMap.get("superBranchId"))) {
            this.superBranchId = (String) mshopDockEsbBSSC022002203SuperBranchListReqEntityMap.get("superBranchId");
        }

        // 上级机构类型
        if (super.isNotEmpty(mshopDockEsbBSSC022002203SuperBranchListReqEntityMap.get("superBranchType"))) {
            this.superBranchType = (String) mshopDockEsbBSSC022002203SuperBranchListReqEntityMap.get("superBranchType");
        }

        // 上级机构名称
        if (super.isNotEmpty(mshopDockEsbBSSC022002203SuperBranchListReqEntityMap.get("superBranchName"))) {
            this.superBranchName = (String) mshopDockEsbBSSC022002203SuperBranchListReqEntityMap.get("superBranchName");
        }

        // 上级机构证件类型
        if (super.isNotEmpty(mshopDockEsbBSSC022002203SuperBranchListReqEntityMap.get("superBranchIdType"))) {
            this.superBranchIdType = (String) mshopDockEsbBSSC022002203SuperBranchListReqEntityMap.get("superBranchIdType");
        }

        // 上级机构证件号码
        if (super.isNotEmpty(mshopDockEsbBSSC022002203SuperBranchListReqEntityMap.get("superBranchIdNo"))) {
            this.superBranchIdNo = (String) mshopDockEsbBSSC022002203SuperBranchListReqEntityMap.get("superBranchIdNo");
        }

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbBSSC022002203SuperBranchListReqEntity(MshopDockEsbBSSC022002203SuperBranchListReqEntity mshopDockEsbBSSC022002203SuperBranchListReqEntity) {

        // 上级机构
        this.superBranchId = mshopDockEsbBSSC022002203SuperBranchListReqEntity.getSuperBranchId();

        // 上级机构类型
        this.superBranchType = mshopDockEsbBSSC022002203SuperBranchListReqEntity.getSuperBranchType();

        // 上级机构名称
        this.superBranchName = mshopDockEsbBSSC022002203SuperBranchListReqEntity.getSuperBranchName();

        // 上级机构证件类型
        this.superBranchIdType = mshopDockEsbBSSC022002203SuperBranchListReqEntity.getSuperBranchIdType();

        // 上级机构证件号码
        this.superBranchIdNo = mshopDockEsbBSSC022002203SuperBranchListReqEntity.getSuperBranchIdNo();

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
        if (super.isNotEmpty(this.superBranchId) && this.superBranchId.length() > 32) {
            super.setMessage("该请求参数superBranchId:[" + this.superBranchId + "]超过规定最大长度（32位）！");
            return false;
        }
        if (super.isNotEmpty(this.superBranchType) && this.superBranchType.length() > 10) {
            super.setMessage("该请求参数superBranchType:[" + this.superBranchType + "]超过规定最大长度（10位）！");
            return false;
        }
        if (super.isNotEmpty(this.superBranchName) && this.superBranchName.length() > 500) {
            super.setMessage("该请求参数superBranchName:[" + this.superBranchName + "]超过规定最大长度（500位）！");
            return false;
        }
        if (super.isNotEmpty(this.superBranchIdType) && this.superBranchIdType.length() > 10) {
            super.setMessage("该请求参数superBranchIdType:[" + this.superBranchIdType + "]超过规定最大长度（10位）！");
            return false;
        }
        if (super.isNotEmpty(this.superBranchIdNo) && this.superBranchIdNo.length() > 80) {
            super.setMessage("该请求参数superBranchIdNo:[" + this.superBranchIdNo + "]超过规定最大长度（80位）！");
            return false;
        }
		return true;
	}

}
