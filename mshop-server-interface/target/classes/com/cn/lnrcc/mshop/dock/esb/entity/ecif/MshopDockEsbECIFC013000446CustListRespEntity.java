package com.cn.lnrcc.mshop.dock.esb.entity.ecif;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import com.cn.lnrcc.framework.entity.BaseEntity;

/**
 * @金信微金融--对接层--ESB代理--企业级客户信息管理系统--通用客户信息查询--客户UNIONID查询客户信息--循环体--应答--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-C013000446-客户UNIONID查询客户信息V1.0.xlsx
 */
public class MshopDockEsbECIFC013000446CustListRespEntity extends BaseEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 客户编号 */
    private String CustId = null;

    /** 客户UnionId */
    private String UnionId = null;

    /** 标签类型 */
    private String LableType = null;

    /** 客户名称 */
    private String IdentCustName = null;

    /** 证件类型 */
    private String IdentType = null;

    /** 证件号码 */
    private String IdentNo = null;

    /** 联系方式 */
    private String Phne = null;

	/**
	 * @return 客户编号
	 */
	public String getCustId() {
		return this.CustId;
	}

	/**
	 * @param 客户编号
	 */
	public void setCustId(String CustId) {
		this.CustId = CustId;
	}

	/**
	 * @return 客户UnionId
	 */
	public String getUnionId() {
		return this.UnionId;
	}

	/**
	 * @param 客户UnionId
	 */
	public void setUnionId(String UnionId) {
		this.UnionId = UnionId;
	}

	/**
	 * @return 标签类型
	 */
	public String getLableType() {
		return this.LableType;
	}

	/**
	 * @param 标签类型
	 */
	public void setLableType(String LableType) {
		this.LableType = LableType;
	}

	/**
	 * @return 客户名称
	 */
	public String getIdentCustName() {
		return this.IdentCustName;
	}

	/**
	 * @param 客户名称
	 */
	public void setIdentCustName(String IdentCustName) {
		this.IdentCustName = IdentCustName;
	}

	/**
	 * @return 证件类型
	 */
	public String getIdentType() {
		return this.IdentType;
	}

	/**
	 * @param 证件类型
	 */
	public void setIdentType(String IdentType) {
		this.IdentType = IdentType;
	}

	/**
	 * @return 证件号码
	 */
	public String getIdentNo() {
		return this.IdentNo;
	}

	/**
	 * @param 证件号码
	 */
	public void setIdentNo(String IdentNo) {
		this.IdentNo = IdentNo;
	}

	/**
	 * @return 联系方式
	 */
	public String getPhne() {
		return this.Phne;
	}

	/**
	 * @param 联系方式
	 */
	public void setPhne(String Phne) {
		this.Phne = Phne;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbECIFC013000446CustListRespEntityMap() {

		Map<String, Object> mshopDockEsbECIFC013000446CustListRespEntityMap = new HashMap<String, Object>();
        // 客户编号
        if (super.isNotEmpty(this.CustId)) {
            mshopDockEsbECIFC013000446CustListRespEntityMap.put("CustId", this.CustId);
        }
        // 客户UnionId
        if (super.isNotEmpty(this.UnionId)) {
            mshopDockEsbECIFC013000446CustListRespEntityMap.put("UnionId", this.UnionId);
        }
        // 标签类型
        if (super.isNotEmpty(this.LableType)) {
            mshopDockEsbECIFC013000446CustListRespEntityMap.put("LableType", this.LableType);
        }
        // 客户名称
        if (super.isNotEmpty(this.IdentCustName)) {
            mshopDockEsbECIFC013000446CustListRespEntityMap.put("IdentCustName", this.IdentCustName);
        }
        // 证件类型
        if (super.isNotEmpty(this.IdentType)) {
            mshopDockEsbECIFC013000446CustListRespEntityMap.put("IdentType", this.IdentType);
        }
        // 证件号码
        if (super.isNotEmpty(this.IdentNo)) {
            mshopDockEsbECIFC013000446CustListRespEntityMap.put("IdentNo", this.IdentNo);
        }
        // 联系方式
        if (super.isNotEmpty(this.Phne)) {
            mshopDockEsbECIFC013000446CustListRespEntityMap.put("Phne", this.Phne);
        }
		return mshopDockEsbECIFC013000446CustListRespEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbECIFC013000446CustListRespEntityMap(Map<String, Object> mshopDockEsbECIFC013000446CustListRespEntityMap) {

        // 客户编号
        if (super.isNotEmpty(mshopDockEsbECIFC013000446CustListRespEntityMap.get("CustId"))) {
            this.CustId = (String) mshopDockEsbECIFC013000446CustListRespEntityMap.get("CustId");
        }

        // 客户UnionId
        if (super.isNotEmpty(mshopDockEsbECIFC013000446CustListRespEntityMap.get("UnionId"))) {
            this.UnionId = (String) mshopDockEsbECIFC013000446CustListRespEntityMap.get("UnionId");
        }

        // 标签类型
        if (super.isNotEmpty(mshopDockEsbECIFC013000446CustListRespEntityMap.get("LableType"))) {
            this.LableType = (String) mshopDockEsbECIFC013000446CustListRespEntityMap.get("LableType");
        }

        // 客户名称
        if (super.isNotEmpty(mshopDockEsbECIFC013000446CustListRespEntityMap.get("IdentCustName"))) {
            this.IdentCustName = (String) mshopDockEsbECIFC013000446CustListRespEntityMap.get("IdentCustName");
        }

        // 证件类型
        if (super.isNotEmpty(mshopDockEsbECIFC013000446CustListRespEntityMap.get("IdentType"))) {
            this.IdentType = (String) mshopDockEsbECIFC013000446CustListRespEntityMap.get("IdentType");
        }

        // 证件号码
        if (super.isNotEmpty(mshopDockEsbECIFC013000446CustListRespEntityMap.get("IdentNo"))) {
            this.IdentNo = (String) mshopDockEsbECIFC013000446CustListRespEntityMap.get("IdentNo");
        }

        // 联系方式
        if (super.isNotEmpty(mshopDockEsbECIFC013000446CustListRespEntityMap.get("Phne"))) {
            this.Phne = (String) mshopDockEsbECIFC013000446CustListRespEntityMap.get("Phne");
        }

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbECIFC013000446CustListRespEntity(MshopDockEsbECIFC013000446CustListRespEntity mshopDockEsbECIFC013000446CustListRespEntity) {

        // 客户编号
        this.CustId = mshopDockEsbECIFC013000446CustListRespEntity.getCustId();

        // 客户UnionId
        this.UnionId = mshopDockEsbECIFC013000446CustListRespEntity.getUnionId();

        // 标签类型
        this.LableType = mshopDockEsbECIFC013000446CustListRespEntity.getLableType();

        // 客户名称
        this.IdentCustName = mshopDockEsbECIFC013000446CustListRespEntity.getIdentCustName();

        // 证件类型
        this.IdentType = mshopDockEsbECIFC013000446CustListRespEntity.getIdentType();

        // 证件号码
        this.IdentNo = mshopDockEsbECIFC013000446CustListRespEntity.getIdentNo();

        // 联系方式
        this.Phne = mshopDockEsbECIFC013000446CustListRespEntity.getPhne();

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
        if (super.isNotEmpty(this.CustId) && this.CustId.length() > 60) {
            super.setMessage("该请求参数CustId:[" + this.CustId + "]超过规定最大长度（60位）！");
            return false;
        }
        if (super.isNotEmpty(this.UnionId) && this.UnionId.length() > 80) {
            super.setMessage("该请求参数UnionId:[" + this.UnionId + "]超过规定最大长度（80位）！");
            return false;
        }
        if (super.isNotEmpty(this.LableType) && this.LableType.length() > 3) {
            super.setMessage("该请求参数LableType:[" + this.LableType + "]超过规定最大长度（3位）！");
            return false;
        }
        if (super.isNotEmpty(this.IdentCustName) && this.IdentCustName.length() > 500) {
            super.setMessage("该请求参数IdentCustName:[" + this.IdentCustName + "]超过规定最大长度（500位）！");
            return false;
        }
        if (super.isNotEmpty(this.IdentType) && this.IdentType.length() > 6) {
            super.setMessage("该请求参数IdentType:[" + this.IdentType + "]超过规定最大长度（6位）！");
            return false;
        }
        if (super.isNotEmpty(this.IdentNo) && this.IdentNo.length() > 80) {
            super.setMessage("该请求参数IdentNo:[" + this.IdentNo + "]超过规定最大长度（80位）！");
            return false;
        }
        if (super.isNotEmpty(this.Phne) && this.Phne.length() > 40) {
            super.setMessage("该请求参数Phne:[" + this.Phne + "]超过规定最大长度（40位）！");
            return false;
        }
		return true;
	}

}
