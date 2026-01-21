package com.cn.lnrcc.mshop.dock.esb.entity.ostp;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import com.cn.lnrcc.framework.entity.BaseEntity;

/**
 * @金信微金融--对接服务层--ESB代理--自训练平台--自训练平台业务处理--通用OCR识别--key-value结构列表--应答--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-M012001002-通用OCR识别V1.3.xlsx
 */
public class MshopDockEsbOSTPM012001002BookRespEntity extends BaseEntity implements Serializable {

	private static final long serialVersionUID = 1L;

	/** 地址 */
	private String address = null;

	/** 证件号码 */
	private String creditCode = null;

	/** 模式 */
	private String businessForm = null;

	/** 日期 */
	private String foundedDate = null;

	/** 法人 */
	private String corporation = null;

	/** 名称 */
	private String businessName = null;

	/** 经营类目 */
	private String businessScope = null;

	/** 类型 */
	private String businessType = null;

	/**
	 * @return 地址
	 */
	public String getAddress() {
		return this.address;
	}

	/**
	 * @param 地址
	 */
	public void setAddress(String address) {
		this.address = address;
	}

	/**
	 * @return 证件号码
	 */
	public String getCreditCode() {
		return this.creditCode;
	}

	/**
	 * @param 证件号码
	 */
	public void setCreditCode(String creditCode) {
		this.creditCode = creditCode;
	}

	/**
	 * @return 模式
	 */
	public String getBusinessForm() {
		return this.businessForm;
	}

	/**
	 * @param 模式
	 */
	public void setBusinessForm(String businessForm) {
		this.businessForm = businessForm;
	}

	/**
	 * @return 日期
	 */
	public String getFoundedDate() {
		return this.foundedDate;
	}

	/**
	 * @param 日期
	 */
	public void setFoundedDate(String foundedDate) {
		this.foundedDate = foundedDate;
	}

	/**
	 * @return 法人
	 */
	public String getCorporation() {
		return this.corporation;
	}

	/**
	 * @param 法人
	 */
	public void setCorporation(String corporation) {
		this.corporation = corporation;
	}

	/**
	 * @return 名称
	 */
	public String getBusinessName() {
		return this.businessName;
	}

	/**
	 * @param 名称
	 */
	public void setBusinessName(String businessName) {
		this.businessName = businessName;
	}

	/**
	 * @return 经营类目
	 */
	public String getBusinessScope() {
		return this.businessScope;
	}

	/**
	 * @param 经营类目
	 */
	public void setBusinessScope(String businessScope) {
		this.businessScope = businessScope;
	}

	/**
	 * @return 类型
	 */
	public String getBusinessType() {
		return this.businessType;
	}

	/**
	 * @param 类型
	 */
	public void setBusinessType(String businessType) {
		this.businessType = businessType;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbOSTPM012001002BookRespEntityMap() {

		Map<String, Object> mshopDockEsbOSTPM012001002BookRespEntityMap = new HashMap<String, Object>();
		// 地址
		if (super.isNotEmpty(this.address)) {
			mshopDockEsbOSTPM012001002BookRespEntityMap.put("address", this.address);
		}
		// 证件号码
		if (super.isNotEmpty(this.creditCode)) {
			mshopDockEsbOSTPM012001002BookRespEntityMap.put("creditCode", this.creditCode);
		}
		// 模式
		if (super.isNotEmpty(this.businessForm)) {
			mshopDockEsbOSTPM012001002BookRespEntityMap.put("businessForm", this.businessForm);
		}
		// 日期
		if (super.isNotEmpty(this.foundedDate)) {
			mshopDockEsbOSTPM012001002BookRespEntityMap.put("foundedDate", this.foundedDate);
		}
		// 法人
		if (super.isNotEmpty(this.corporation)) {
			mshopDockEsbOSTPM012001002BookRespEntityMap.put("corporation", this.corporation);
		}
		// 名称
		if (super.isNotEmpty(this.businessName)) {
			mshopDockEsbOSTPM012001002BookRespEntityMap.put("businessName", this.businessName);
		}
		// 经营类目
		if (super.isNotEmpty(this.businessScope)) {
			mshopDockEsbOSTPM012001002BookRespEntityMap.put("businessScope", this.businessScope);
		}
		// 类型
		if (super.isNotEmpty(this.businessType)) {
			mshopDockEsbOSTPM012001002BookRespEntityMap.put("businessType", this.businessType);
		}
		return mshopDockEsbOSTPM012001002BookRespEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbOSTPM012001002BookRespEntityMap(Map<String, Object> mshopDockEsbOSTPM012001002BookRespEntityMap) {

		// 地址
		if (super.isNotEmpty(mshopDockEsbOSTPM012001002BookRespEntityMap.get("address"))) {
			this.address = (String) mshopDockEsbOSTPM012001002BookRespEntityMap.get("address");
		}

		// 证件号码
		if (super.isNotEmpty(mshopDockEsbOSTPM012001002BookRespEntityMap.get("creditCode"))) {
			this.creditCode = (String) mshopDockEsbOSTPM012001002BookRespEntityMap.get("creditCode");
		}

		// 模式
		if (super.isNotEmpty(mshopDockEsbOSTPM012001002BookRespEntityMap.get("businessForm"))) {
			this.businessForm = (String) mshopDockEsbOSTPM012001002BookRespEntityMap.get("businessForm");
		}

		// 日期
		if (super.isNotEmpty(mshopDockEsbOSTPM012001002BookRespEntityMap.get("foundedDate"))) {
			this.foundedDate = (String) mshopDockEsbOSTPM012001002BookRespEntityMap.get("foundedDate");
		}

		// 法人
		if (super.isNotEmpty(mshopDockEsbOSTPM012001002BookRespEntityMap.get("corporation"))) {
			this.corporation = (String) mshopDockEsbOSTPM012001002BookRespEntityMap.get("corporation");
		}

		// 名称
		if (super.isNotEmpty(mshopDockEsbOSTPM012001002BookRespEntityMap.get("businessName"))) {
			this.businessName = (String) mshopDockEsbOSTPM012001002BookRespEntityMap.get("businessName");
		}

		// 经营类目
		if (super.isNotEmpty(mshopDockEsbOSTPM012001002BookRespEntityMap.get("businessScope"))) {
			this.businessScope = (String) mshopDockEsbOSTPM012001002BookRespEntityMap.get("businessScope");
		}

		// 类型
		if (super.isNotEmpty(mshopDockEsbOSTPM012001002BookRespEntityMap.get("businessType"))) {
			this.businessType = (String) mshopDockEsbOSTPM012001002BookRespEntityMap.get("businessType");
		}

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbOSTPM012001002BookRespEntity(MshopDockEsbOSTPM012001002BookRespEntity mshopDockEsbOSTPM012001002BookRespEntity) {

		// 地址
		this.address = mshopDockEsbOSTPM012001002BookRespEntity.getAddress();

		// 证件号码
		this.creditCode = mshopDockEsbOSTPM012001002BookRespEntity.getCreditCode();

		// 模式
		this.businessForm = mshopDockEsbOSTPM012001002BookRespEntity.getBusinessForm();

		// 日期
		this.foundedDate = mshopDockEsbOSTPM012001002BookRespEntity.getFoundedDate();

		// 法人
		this.corporation = mshopDockEsbOSTPM012001002BookRespEntity.getCorporation();

		// 名称
		this.businessName = mshopDockEsbOSTPM012001002BookRespEntity.getBusinessName();

		// 经营类目
		this.businessScope = mshopDockEsbOSTPM012001002BookRespEntity.getBusinessScope();

		// 类型
		this.businessType = mshopDockEsbOSTPM012001002BookRespEntity.getBusinessType();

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
		if (super.isNotEmpty(this.address) && this.address.length() > 64) {
			super.setMessage("该请求参数address:[" + this.address + "]超过规定最大长度（64位）！");
			return false;
		}
		if (super.isNotEmpty(this.creditCode) && this.creditCode.length() > 64) {
			super.setMessage("该请求参数creditCode:[" + this.creditCode + "]超过规定最大长度（64位）！");
			return false;
		}
		if (super.isNotEmpty(this.businessForm) && this.businessForm.length() > 64) {
			super.setMessage("该请求参数businessForm:[" + this.businessForm + "]超过规定最大长度（64位）！");
			return false;
		}
		if (super.isNotEmpty(this.foundedDate) && this.foundedDate.length() > 64) {
			super.setMessage("该请求参数foundedDate:[" + this.foundedDate + "]超过规定最大长度（64位）！");
			return false;
		}
		if (super.isNotEmpty(this.corporation) && this.corporation.length() > 64) {
			super.setMessage("该请求参数corporation:[" + this.corporation + "]超过规定最大长度（64位）！");
			return false;
		}
		if (super.isNotEmpty(this.businessName) && this.businessName.length() > 64) {
			super.setMessage("该请求参数businessName:[" + this.businessName + "]超过规定最大长度（64位）！");
			return false;
		}
		if (super.isNotEmpty(this.businessScope) && this.businessScope.length() > 64) {
			super.setMessage("该请求参数businessScope:[" + this.businessScope + "]超过规定最大长度（64位）！");
			return false;
		}
		if (super.isNotEmpty(this.businessType) && this.businessType.length() > 64) {
			super.setMessage("该请求参数businessType:[" + this.businessType + "]超过规定最大长度（64位）！");
			return false;
		}
		return true;
	}

}
