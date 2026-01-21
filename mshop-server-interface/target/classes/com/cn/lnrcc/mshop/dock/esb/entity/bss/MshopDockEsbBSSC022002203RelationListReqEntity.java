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
public class MshopDockEsbBSSC022002203RelationListReqEntity extends BaseEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 关联关系 */
    private String RelationId = null;

    /** 关联企业户名 */
    private String RelationName = null;

    /** 关联企业证件类型 */
    private String RelationIdType = null;

    /** 关联企业证件号码 */
    private String RelationIdNo = null;

    /** 关联关系类型 */
    private String RelationFlag = null;

	/**
	 * @return 关联关系
	 */
	public String getRelationId() {
		return this.RelationId;
	}

	/**
	 * @param 关联关系
	 */
	public void setRelationId(String RelationId) {
		this.RelationId = RelationId;
	}

	/**
	 * @return 关联企业户名
	 */
	public String getRelationName() {
		return this.RelationName;
	}

	/**
	 * @param 关联企业户名
	 */
	public void setRelationName(String RelationName) {
		this.RelationName = RelationName;
	}

	/**
	 * @return 关联企业证件类型
	 */
	public String getRelationIdType() {
		return this.RelationIdType;
	}

	/**
	 * @param 关联企业证件类型
	 */
	public void setRelationIdType(String RelationIdType) {
		this.RelationIdType = RelationIdType;
	}

	/**
	 * @return 关联企业证件号码
	 */
	public String getRelationIdNo() {
		return this.RelationIdNo;
	}

	/**
	 * @param 关联企业证件号码
	 */
	public void setRelationIdNo(String RelationIdNo) {
		this.RelationIdNo = RelationIdNo;
	}

	/**
	 * @return 关联关系类型
	 */
	public String getRelationFlag() {
		return this.RelationFlag;
	}

	/**
	 * @param 关联关系类型
	 */
	public void setRelationFlag(String RelationFlag) {
		this.RelationFlag = RelationFlag;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbBSSC022002203RelationListReqEntityMap() {

		Map<String, Object> mshopDockEsbBSSC022002203RelationListReqEntityMap = new HashMap<String, Object>();
        // 关联关系
        if (super.isNotEmpty(this.RelationId)) {
            mshopDockEsbBSSC022002203RelationListReqEntityMap.put("RelationId", this.RelationId);
        }
        // 关联企业户名
        if (super.isNotEmpty(this.RelationName)) {
            mshopDockEsbBSSC022002203RelationListReqEntityMap.put("RelationName", this.RelationName);
        }
        // 关联企业证件类型
        if (super.isNotEmpty(this.RelationIdType)) {
            mshopDockEsbBSSC022002203RelationListReqEntityMap.put("RelationIdType", this.RelationIdType);
        }
        // 关联企业证件号码
        if (super.isNotEmpty(this.RelationIdNo)) {
            mshopDockEsbBSSC022002203RelationListReqEntityMap.put("RelationIdNo", this.RelationIdNo);
        }
        // 关联关系类型
        if (super.isNotEmpty(this.RelationFlag)) {
            mshopDockEsbBSSC022002203RelationListReqEntityMap.put("RelationFlag", this.RelationFlag);
        }
		return mshopDockEsbBSSC022002203RelationListReqEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbBSSC022002203RelationListReqEntityMap(Map<String, Object> mshopDockEsbBSSC022002203RelationListReqEntityMap) {

        // 关联关系
        if (super.isNotEmpty(mshopDockEsbBSSC022002203RelationListReqEntityMap.get("RelationId"))) {
            this.RelationId = (String) mshopDockEsbBSSC022002203RelationListReqEntityMap.get("RelationId");
        }

        // 关联企业户名
        if (super.isNotEmpty(mshopDockEsbBSSC022002203RelationListReqEntityMap.get("RelationName"))) {
            this.RelationName = (String) mshopDockEsbBSSC022002203RelationListReqEntityMap.get("RelationName");
        }

        // 关联企业证件类型
        if (super.isNotEmpty(mshopDockEsbBSSC022002203RelationListReqEntityMap.get("RelationIdType"))) {
            this.RelationIdType = (String) mshopDockEsbBSSC022002203RelationListReqEntityMap.get("RelationIdType");
        }

        // 关联企业证件号码
        if (super.isNotEmpty(mshopDockEsbBSSC022002203RelationListReqEntityMap.get("RelationIdNo"))) {
            this.RelationIdNo = (String) mshopDockEsbBSSC022002203RelationListReqEntityMap.get("RelationIdNo");
        }

        // 关联关系类型
        if (super.isNotEmpty(mshopDockEsbBSSC022002203RelationListReqEntityMap.get("RelationFlag"))) {
            this.RelationFlag = (String) mshopDockEsbBSSC022002203RelationListReqEntityMap.get("RelationFlag");
        }

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbBSSC022002203RelationListReqEntity(MshopDockEsbBSSC022002203RelationListReqEntity mshopDockEsbBSSC022002203RelationListReqEntity) {

        // 关联关系
        this.RelationId = mshopDockEsbBSSC022002203RelationListReqEntity.getRelationId();

        // 关联企业户名
        this.RelationName = mshopDockEsbBSSC022002203RelationListReqEntity.getRelationName();

        // 关联企业证件类型
        this.RelationIdType = mshopDockEsbBSSC022002203RelationListReqEntity.getRelationIdType();

        // 关联企业证件号码
        this.RelationIdNo = mshopDockEsbBSSC022002203RelationListReqEntity.getRelationIdNo();

        // 关联关系类型
        this.RelationFlag = mshopDockEsbBSSC022002203RelationListReqEntity.getRelationFlag();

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
        if (super.isNotEmpty(this.RelationId) && this.RelationId.length() > 32) {
            super.setMessage("该请求参数RelationId:[" + this.RelationId + "]超过规定最大长度（32位）！");
            return false;
        }
        if (super.isNotEmpty(this.RelationName) && this.RelationName.length() > 500) {
            super.setMessage("该请求参数RelationName:[" + this.RelationName + "]超过规定最大长度（500位）！");
            return false;
        }
        if (super.isNotEmpty(this.RelationIdType) && this.RelationIdType.length() > 10) {
            super.setMessage("该请求参数RelationIdType:[" + this.RelationIdType + "]超过规定最大长度（10位）！");
            return false;
        }
        if (super.isNotEmpty(this.RelationIdNo) && this.RelationIdNo.length() > 80) {
            super.setMessage("该请求参数RelationIdNo:[" + this.RelationIdNo + "]超过规定最大长度（80位）！");
            return false;
        }
        if (super.isNotEmpty(this.RelationFlag) && this.RelationFlag.length() > 10) {
            super.setMessage("该请求参数RelationFlag:[" + this.RelationFlag + "]超过规定最大长度（10位）！");
            return false;
        }
		return true;
	}

}
