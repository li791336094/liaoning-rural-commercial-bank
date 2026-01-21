package com.cn.lnrcc.mshop.dock.esb.entity.wmp;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import com.cn.lnrcc.framework.entity.BaseEntity;

/**
 * @金信微金融--对接服务层--ESB代理--个人财富系统--保险代销业务信息查询--保险产品文档查询--循环体--应答--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-P063001003-保险产品文档查询V1.1.xlsx
 */
public class MshopDockEsbWMPP063001003RowsRespEntity extends BaseEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 保险公司代码 */
    private String Insure_Org_Cd = null;

    /** 保险公司名称 */
    private String Insure_Org_Name = null;

    /** 保险产品代码 */
    private String Insure_Prod_Cd = null;

    /** 保险产品名称 */
    private String Insure_Prod_Name = null;

    /** 文档名称 */
    private String Prod_Doc_Name = null;

    /** 文档类型 */
    private String Prod_Doc_Type = null;

    /** 文档路径 */
    private String Prod_Doc_Url = null;

	/**
	 * @return 保险公司代码
	 */
	public String getInsure_Org_Cd() {
		return this.Insure_Org_Cd;
	}

	/**
	 * @param 保险公司代码
	 */
	public void setInsure_Org_Cd(String Insure_Org_Cd) {
		this.Insure_Org_Cd = Insure_Org_Cd;
	}

	/**
	 * @return 保险公司名称
	 */
	public String getInsure_Org_Name() {
		return this.Insure_Org_Name;
	}

	/**
	 * @param 保险公司名称
	 */
	public void setInsure_Org_Name(String Insure_Org_Name) {
		this.Insure_Org_Name = Insure_Org_Name;
	}

	/**
	 * @return 保险产品代码
	 */
	public String getInsure_Prod_Cd() {
		return this.Insure_Prod_Cd;
	}

	/**
	 * @param 保险产品代码
	 */
	public void setInsure_Prod_Cd(String Insure_Prod_Cd) {
		this.Insure_Prod_Cd = Insure_Prod_Cd;
	}

	/**
	 * @return 保险产品名称
	 */
	public String getInsure_Prod_Name() {
		return this.Insure_Prod_Name;
	}

	/**
	 * @param 保险产品名称
	 */
	public void setInsure_Prod_Name(String Insure_Prod_Name) {
		this.Insure_Prod_Name = Insure_Prod_Name;
	}

	/**
	 * @return 文档名称
	 */
	public String getProd_Doc_Name() {
		return this.Prod_Doc_Name;
	}

	/**
	 * @param 文档名称
	 */
	public void setProd_Doc_Name(String Prod_Doc_Name) {
		this.Prod_Doc_Name = Prod_Doc_Name;
	}

	/**
	 * @return 文档类型
	 */
	public String getProd_Doc_Type() {
		return this.Prod_Doc_Type;
	}

	/**
	 * @param 文档类型
	 */
	public void setProd_Doc_Type(String Prod_Doc_Type) {
		this.Prod_Doc_Type = Prod_Doc_Type;
	}

	/**
	 * @return 文档路径
	 */
	public String getProd_Doc_Url() {
		return this.Prod_Doc_Url;
	}

	/**
	 * @param 文档路径
	 */
	public void setProd_Doc_Url(String Prod_Doc_Url) {
		this.Prod_Doc_Url = Prod_Doc_Url;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbWMPP063001003RowsRespEntityMap() {

		Map<String, Object> mshopDockEsbWMPP063001003RowsRespEntityMap = new HashMap<String, Object>();
        // 保险公司代码
        if (super.isNotEmpty(this.Insure_Org_Cd)) {
            mshopDockEsbWMPP063001003RowsRespEntityMap.put("Insure_Org_Cd", this.Insure_Org_Cd);
        }
        // 保险公司名称
        if (super.isNotEmpty(this.Insure_Org_Name)) {
            mshopDockEsbWMPP063001003RowsRespEntityMap.put("Insure_Org_Name", this.Insure_Org_Name);
        }
        // 保险产品代码
        if (super.isNotEmpty(this.Insure_Prod_Cd)) {
            mshopDockEsbWMPP063001003RowsRespEntityMap.put("Insure_Prod_Cd", this.Insure_Prod_Cd);
        }
        // 保险产品名称
        if (super.isNotEmpty(this.Insure_Prod_Name)) {
            mshopDockEsbWMPP063001003RowsRespEntityMap.put("Insure_Prod_Name", this.Insure_Prod_Name);
        }
        // 文档名称
        if (super.isNotEmpty(this.Prod_Doc_Name)) {
            mshopDockEsbWMPP063001003RowsRespEntityMap.put("Prod_Doc_Name", this.Prod_Doc_Name);
        }
        // 文档类型
        if (super.isNotEmpty(this.Prod_Doc_Type)) {
            mshopDockEsbWMPP063001003RowsRespEntityMap.put("Prod_Doc_Type", this.Prod_Doc_Type);
        }
        // 文档路径
        if (super.isNotEmpty(this.Prod_Doc_Url)) {
            mshopDockEsbWMPP063001003RowsRespEntityMap.put("Prod_Doc_Url", this.Prod_Doc_Url);
        }
		return mshopDockEsbWMPP063001003RowsRespEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbWMPP063001003RowsRespEntityMap(Map<String, Object> mshopDockEsbWMPP063001003RowsRespEntityMap) {

        // 保险公司代码
        if (super.isNotEmpty(mshopDockEsbWMPP063001003RowsRespEntityMap.get("Insure_Org_Cd"))) {
            this.Insure_Org_Cd = (String) mshopDockEsbWMPP063001003RowsRespEntityMap.get("Insure_Org_Cd");
        }

        // 保险公司名称
        if (super.isNotEmpty(mshopDockEsbWMPP063001003RowsRespEntityMap.get("Insure_Org_Name"))) {
            this.Insure_Org_Name = (String) mshopDockEsbWMPP063001003RowsRespEntityMap.get("Insure_Org_Name");
        }

        // 保险产品代码
        if (super.isNotEmpty(mshopDockEsbWMPP063001003RowsRespEntityMap.get("Insure_Prod_Cd"))) {
            this.Insure_Prod_Cd = (String) mshopDockEsbWMPP063001003RowsRespEntityMap.get("Insure_Prod_Cd");
        }

        // 保险产品名称
        if (super.isNotEmpty(mshopDockEsbWMPP063001003RowsRespEntityMap.get("Insure_Prod_Name"))) {
            this.Insure_Prod_Name = (String) mshopDockEsbWMPP063001003RowsRespEntityMap.get("Insure_Prod_Name");
        }

        // 文档名称
        if (super.isNotEmpty(mshopDockEsbWMPP063001003RowsRespEntityMap.get("Prod_Doc_Name"))) {
            this.Prod_Doc_Name = (String) mshopDockEsbWMPP063001003RowsRespEntityMap.get("Prod_Doc_Name");
        }

        // 文档类型
        if (super.isNotEmpty(mshopDockEsbWMPP063001003RowsRespEntityMap.get("Prod_Doc_Type"))) {
            this.Prod_Doc_Type = (String) mshopDockEsbWMPP063001003RowsRespEntityMap.get("Prod_Doc_Type");
        }

        // 文档路径
        if (super.isNotEmpty(mshopDockEsbWMPP063001003RowsRespEntityMap.get("Prod_Doc_Url"))) {
            this.Prod_Doc_Url = (String) mshopDockEsbWMPP063001003RowsRespEntityMap.get("Prod_Doc_Url");
        }

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbWMPP063001003RowsRespEntity(MshopDockEsbWMPP063001003RowsRespEntity mshopDockEsbWMPP063001003RowsRespEntity) {

        // 保险公司代码
        this.Insure_Org_Cd = mshopDockEsbWMPP063001003RowsRespEntity.getInsure_Org_Cd();

        // 保险公司名称
        this.Insure_Org_Name = mshopDockEsbWMPP063001003RowsRespEntity.getInsure_Org_Name();

        // 保险产品代码
        this.Insure_Prod_Cd = mshopDockEsbWMPP063001003RowsRespEntity.getInsure_Prod_Cd();

        // 保险产品名称
        this.Insure_Prod_Name = mshopDockEsbWMPP063001003RowsRespEntity.getInsure_Prod_Name();

        // 文档名称
        this.Prod_Doc_Name = mshopDockEsbWMPP063001003RowsRespEntity.getProd_Doc_Name();

        // 文档类型
        this.Prod_Doc_Type = mshopDockEsbWMPP063001003RowsRespEntity.getProd_Doc_Type();

        // 文档路径
        this.Prod_Doc_Url = mshopDockEsbWMPP063001003RowsRespEntity.getProd_Doc_Url();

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
        if (super.isNotEmpty(this.Insure_Org_Cd) && this.Insure_Org_Cd.length() > 16) {
            super.setMessage("该请求参数Insure_Org_Cd:[" + this.Insure_Org_Cd + "]超过规定最大长度（16位）！");
            return false;
        }
        if (super.isNotEmpty(this.Insure_Org_Name) && this.Insure_Org_Name.length() > 200) {
            super.setMessage("该请求参数Insure_Org_Name:[" + this.Insure_Org_Name + "]超过规定最大长度（200位）！");
            return false;
        }
        if (super.isNotEmpty(this.Insure_Prod_Cd) && this.Insure_Prod_Cd.length() > 30) {
            super.setMessage("该请求参数Insure_Prod_Cd:[" + this.Insure_Prod_Cd + "]超过规定最大长度（30位）！");
            return false;
        }
        if (super.isNotEmpty(this.Insure_Prod_Name) && this.Insure_Prod_Name.length() > 500) {
            super.setMessage("该请求参数Insure_Prod_Name:[" + this.Insure_Prod_Name + "]超过规定最大长度（500位）！");
            return false;
        }
        if (super.isNotEmpty(this.Prod_Doc_Name) && this.Prod_Doc_Name.length() > 500) {
            super.setMessage("该请求参数Prod_Doc_Name:[" + this.Prod_Doc_Name + "]超过规定最大长度（500位）！");
            return false;
        }
        if (super.isNotEmpty(this.Prod_Doc_Type) && this.Prod_Doc_Type.length() > 6) {
            super.setMessage("该请求参数Prod_Doc_Type:[" + this.Prod_Doc_Type + "]超过规定最大长度（6位）！");
            return false;
        }
        if (super.isNotEmpty(this.Prod_Doc_Url) && this.Prod_Doc_Url.length() > 128) {
            super.setMessage("该请求参数Prod_Doc_Url:[" + this.Prod_Doc_Url + "]超过规定最大长度（128位）！");
            return false;
        }
		return true;
	}

}
