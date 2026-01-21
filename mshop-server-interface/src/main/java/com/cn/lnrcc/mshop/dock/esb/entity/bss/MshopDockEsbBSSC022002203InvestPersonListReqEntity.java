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
public class MshopDockEsbBSSC022002203InvestPersonListReqEntity extends BaseEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 出资人 */
    private String investPersonId = null;

    /** 出资人类型 */
    private String investPersonType = null;

    /** 出资人身份类别 */
    private String investPersonIdentity = null;

    /** 出资比例 */
    private String investRatio = null;

    /** 出资人名称 */
    private String investPersonName = null;

    /** 出资人证件类型 */
    private String investPersonIdType = null;

    /** 出资人证件号码 */
    private String investPersonIdNo = null;

    /** 出资人联系电话 */
    private String investPersonPhone = null;

    /** 出资人联系地址 */
    private String investPersonAddr = null;

	/**
	 * @return 出资人
	 */
	public String getInvestPersonId() {
		return this.investPersonId;
	}

	/**
	 * @param 出资人
	 */
	public void setInvestPersonId(String investPersonId) {
		this.investPersonId = investPersonId;
	}

	/**
	 * @return 出资人类型
	 */
	public String getInvestPersonType() {
		return this.investPersonType;
	}

	/**
	 * @param 出资人类型
	 */
	public void setInvestPersonType(String investPersonType) {
		this.investPersonType = investPersonType;
	}

	/**
	 * @return 出资人身份类别
	 */
	public String getInvestPersonIdentity() {
		return this.investPersonIdentity;
	}

	/**
	 * @param 出资人身份类别
	 */
	public void setInvestPersonIdentity(String investPersonIdentity) {
		this.investPersonIdentity = investPersonIdentity;
	}

	/**
	 * @return 出资比例
	 */
	public String getInvestRatio() {
		return this.investRatio;
	}

	/**
	 * @param 出资比例
	 */
	public void setInvestRatio(String investRatio) {
		this.investRatio = investRatio;
	}

	/**
	 * @return 出资人名称
	 */
	public String getInvestPersonName() {
		return this.investPersonName;
	}

	/**
	 * @param 出资人名称
	 */
	public void setInvestPersonName(String investPersonName) {
		this.investPersonName = investPersonName;
	}

	/**
	 * @return 出资人证件类型
	 */
	public String getInvestPersonIdType() {
		return this.investPersonIdType;
	}

	/**
	 * @param 出资人证件类型
	 */
	public void setInvestPersonIdType(String investPersonIdType) {
		this.investPersonIdType = investPersonIdType;
	}

	/**
	 * @return 出资人证件号码
	 */
	public String getInvestPersonIdNo() {
		return this.investPersonIdNo;
	}

	/**
	 * @param 出资人证件号码
	 */
	public void setInvestPersonIdNo(String investPersonIdNo) {
		this.investPersonIdNo = investPersonIdNo;
	}

	/**
	 * @return 出资人联系电话
	 */
	public String getInvestPersonPhone() {
		return this.investPersonPhone;
	}

	/**
	 * @param 出资人联系电话
	 */
	public void setInvestPersonPhone(String investPersonPhone) {
		this.investPersonPhone = investPersonPhone;
	}

	/**
	 * @return 出资人联系地址
	 */
	public String getInvestPersonAddr() {
		return this.investPersonAddr;
	}

	/**
	 * @param 出资人联系地址
	 */
	public void setInvestPersonAddr(String investPersonAddr) {
		this.investPersonAddr = investPersonAddr;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbBSSC022002203InvestPersonListReqEntityMap() {

		Map<String, Object> mshopDockEsbBSSC022002203InvestPersonListReqEntityMap = new HashMap<String, Object>();
        // 出资人
        if (super.isNotEmpty(this.investPersonId)) {
            mshopDockEsbBSSC022002203InvestPersonListReqEntityMap.put("investPersonId", this.investPersonId);
        }
        // 出资人类型
        if (super.isNotEmpty(this.investPersonType)) {
            mshopDockEsbBSSC022002203InvestPersonListReqEntityMap.put("investPersonType", this.investPersonType);
        }
        // 出资人身份类别
        if (super.isNotEmpty(this.investPersonIdentity)) {
            mshopDockEsbBSSC022002203InvestPersonListReqEntityMap.put("investPersonIdentity", this.investPersonIdentity);
        }
        // 出资比例
        if (super.isNotEmpty(this.investRatio)) {
            mshopDockEsbBSSC022002203InvestPersonListReqEntityMap.put("investRatio", this.investRatio);
        }
        // 出资人名称
        if (super.isNotEmpty(this.investPersonName)) {
            mshopDockEsbBSSC022002203InvestPersonListReqEntityMap.put("investPersonName", this.investPersonName);
        }
        // 出资人证件类型
        if (super.isNotEmpty(this.investPersonIdType)) {
            mshopDockEsbBSSC022002203InvestPersonListReqEntityMap.put("investPersonIdType", this.investPersonIdType);
        }
        // 出资人证件号码
        if (super.isNotEmpty(this.investPersonIdNo)) {
            mshopDockEsbBSSC022002203InvestPersonListReqEntityMap.put("investPersonIdNo", this.investPersonIdNo);
        }
        // 出资人联系电话
        if (super.isNotEmpty(this.investPersonPhone)) {
            mshopDockEsbBSSC022002203InvestPersonListReqEntityMap.put("investPersonPhone", this.investPersonPhone);
        }
        // 出资人联系地址
        if (super.isNotEmpty(this.investPersonAddr)) {
            mshopDockEsbBSSC022002203InvestPersonListReqEntityMap.put("investPersonAddr", this.investPersonAddr);
        }
		return mshopDockEsbBSSC022002203InvestPersonListReqEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbBSSC022002203InvestPersonListReqEntityMap(Map<String, Object> mshopDockEsbBSSC022002203InvestPersonListReqEntityMap) {

        // 出资人
        if (super.isNotEmpty(mshopDockEsbBSSC022002203InvestPersonListReqEntityMap.get("investPersonId"))) {
            this.investPersonId = (String) mshopDockEsbBSSC022002203InvestPersonListReqEntityMap.get("investPersonId");
        }

        // 出资人类型
        if (super.isNotEmpty(mshopDockEsbBSSC022002203InvestPersonListReqEntityMap.get("investPersonType"))) {
            this.investPersonType = (String) mshopDockEsbBSSC022002203InvestPersonListReqEntityMap.get("investPersonType");
        }

        // 出资人身份类别
        if (super.isNotEmpty(mshopDockEsbBSSC022002203InvestPersonListReqEntityMap.get("investPersonIdentity"))) {
            this.investPersonIdentity = (String) mshopDockEsbBSSC022002203InvestPersonListReqEntityMap.get("investPersonIdentity");
        }

        // 出资比例
        if (super.isNotEmpty(mshopDockEsbBSSC022002203InvestPersonListReqEntityMap.get("investRatio"))) {
            this.investRatio = (String) mshopDockEsbBSSC022002203InvestPersonListReqEntityMap.get("investRatio");
        }

        // 出资人名称
        if (super.isNotEmpty(mshopDockEsbBSSC022002203InvestPersonListReqEntityMap.get("investPersonName"))) {
            this.investPersonName = (String) mshopDockEsbBSSC022002203InvestPersonListReqEntityMap.get("investPersonName");
        }

        // 出资人证件类型
        if (super.isNotEmpty(mshopDockEsbBSSC022002203InvestPersonListReqEntityMap.get("investPersonIdType"))) {
            this.investPersonIdType = (String) mshopDockEsbBSSC022002203InvestPersonListReqEntityMap.get("investPersonIdType");
        }

        // 出资人证件号码
        if (super.isNotEmpty(mshopDockEsbBSSC022002203InvestPersonListReqEntityMap.get("investPersonIdNo"))) {
            this.investPersonIdNo = (String) mshopDockEsbBSSC022002203InvestPersonListReqEntityMap.get("investPersonIdNo");
        }

        // 出资人联系电话
        if (super.isNotEmpty(mshopDockEsbBSSC022002203InvestPersonListReqEntityMap.get("investPersonPhone"))) {
            this.investPersonPhone = (String) mshopDockEsbBSSC022002203InvestPersonListReqEntityMap.get("investPersonPhone");
        }

        // 出资人联系地址
        if (super.isNotEmpty(mshopDockEsbBSSC022002203InvestPersonListReqEntityMap.get("investPersonAddr"))) {
            this.investPersonAddr = (String) mshopDockEsbBSSC022002203InvestPersonListReqEntityMap.get("investPersonAddr");
        }

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbBSSC022002203InvestPersonListReqEntity(MshopDockEsbBSSC022002203InvestPersonListReqEntity mshopDockEsbBSSC022002203InvestPersonListReqEntity) {

        // 出资人
        this.investPersonId = mshopDockEsbBSSC022002203InvestPersonListReqEntity.getInvestPersonId();

        // 出资人类型
        this.investPersonType = mshopDockEsbBSSC022002203InvestPersonListReqEntity.getInvestPersonType();

        // 出资人身份类别
        this.investPersonIdentity = mshopDockEsbBSSC022002203InvestPersonListReqEntity.getInvestPersonIdentity();

        // 出资比例
        this.investRatio = mshopDockEsbBSSC022002203InvestPersonListReqEntity.getInvestRatio();

        // 出资人名称
        this.investPersonName = mshopDockEsbBSSC022002203InvestPersonListReqEntity.getInvestPersonName();

        // 出资人证件类型
        this.investPersonIdType = mshopDockEsbBSSC022002203InvestPersonListReqEntity.getInvestPersonIdType();

        // 出资人证件号码
        this.investPersonIdNo = mshopDockEsbBSSC022002203InvestPersonListReqEntity.getInvestPersonIdNo();

        // 出资人联系电话
        this.investPersonPhone = mshopDockEsbBSSC022002203InvestPersonListReqEntity.getInvestPersonPhone();

        // 出资人联系地址
        this.investPersonAddr = mshopDockEsbBSSC022002203InvestPersonListReqEntity.getInvestPersonAddr();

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
        if (super.isNotEmpty(this.investPersonId) && this.investPersonId.length() > 32) {
            super.setMessage("该请求参数investPersonId:[" + this.investPersonId + "]超过规定最大长度（32位）！");
            return false;
        }
        if (super.isNotEmpty(this.investPersonType) && this.investPersonType.length() > 10) {
            super.setMessage("该请求参数investPersonType:[" + this.investPersonType + "]超过规定最大长度（10位）！");
            return false;
        }
        if (super.isNotEmpty(this.investPersonIdentity) && this.investPersonIdentity.length() > 10) {
            super.setMessage("该请求参数investPersonIdentity:[" + this.investPersonIdentity + "]超过规定最大长度（10位）！");
            return false;
        }
        if (super.isNotEmpty(this.investRatio) && this.investRatio.length() > 500) {
            super.setMessage("该请求参数investRatio:[" + this.investRatio + "]超过规定最大长度（500位）！");
            return false;
        }
        if (super.isNotEmpty(this.investPersonName) && this.investPersonName.length() > 500) {
            super.setMessage("该请求参数investPersonName:[" + this.investPersonName + "]超过规定最大长度（500位）！");
            return false;
        }
        if (super.isNotEmpty(this.investPersonIdType) && this.investPersonIdType.length() > 10) {
            super.setMessage("该请求参数investPersonIdType:[" + this.investPersonIdType + "]超过规定最大长度（10位）！");
            return false;
        }
        if (super.isNotEmpty(this.investPersonIdNo) && this.investPersonIdNo.length() > 80) {
            super.setMessage("该请求参数investPersonIdNo:[" + this.investPersonIdNo + "]超过规定最大长度（80位）！");
            return false;
        }
        if (super.isNotEmpty(this.investPersonPhone) && this.investPersonPhone.length() > 80) {
            super.setMessage("该请求参数investPersonPhone:[" + this.investPersonPhone + "]超过规定最大长度（80位）！");
            return false;
        }
        if (super.isNotEmpty(this.investPersonAddr) && this.investPersonAddr.length() > 500) {
            super.setMessage("该请求参数investPersonAddr:[" + this.investPersonAddr + "]超过规定最大长度（500位）！");
            return false;
        }
		return true;
	}

}
