package com.cn.lnrcc.mshop.dock.esb.entity.wmp;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/**
 * @金信微金融--对接服务层--ESB代理--个人财富系统--保险代销业务信息查询--保险产品文档查询--请求--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-P063001003-保险产品文档查询V1.1.xlsx
 */
public class MshopDockEsbWMPP063001003ReqEntity extends MshopDockEsbWMPCommonReqEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 查询起始页数 */
    private String Query_Start_Page = null;

    /** 每页记录条数 */
    private String Query_Page_Size = null;

    /** 保险产品代码 */
    private String Insure_Prod_Cd = null;

    /** 文档名称 */
    private String Prod_Doc_Name = null;

    /** 文档类型 */
    private String Prod_Doc_Type = null;

	/**
	 * @return 查询起始页数
	 */
	public String getQuery_Start_Page() {
		return this.Query_Start_Page;
	}

	/**
	 * @param 查询起始页数
	 */
	public void setQuery_Start_Page(String Query_Start_Page) {
		this.Query_Start_Page = Query_Start_Page;
	}

	/**
	 * @return 每页记录条数
	 */
	public String getQuery_Page_Size() {
		return this.Query_Page_Size;
	}

	/**
	 * @param 每页记录条数
	 */
	public void setQuery_Page_Size(String Query_Page_Size) {
		this.Query_Page_Size = Query_Page_Size;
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
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbWMPP063001003ReqEntityMap() {

		Map<String, Object> mshopDockEsbWMPP063001003ReqEntityMap = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbWMPP063001003ReqEntityMapBody = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbWMPP063001003ReqEntityMapAppHead = super.getMshopDockEsbWMPCommonReqEntityMap();
        if (mshopDockEsbWMPP063001003ReqEntityMapAppHead != null
        		&& !mshopDockEsbWMPP063001003ReqEntityMapAppHead.isEmpty()
        		&& mshopDockEsbWMPP063001003ReqEntityMapAppHead.size() > 0) {
            mshopDockEsbWMPP063001003ReqEntityMapBody.put("AppHead", mshopDockEsbWMPP063001003ReqEntityMapAppHead);
        }
        // 查询起始页数
        mshopDockEsbWMPP063001003ReqEntityMapBody.put("Query_Start_Page", this.Query_Start_Page);
        // 每页记录条数
        mshopDockEsbWMPP063001003ReqEntityMapBody.put("Query_Page_Size", this.Query_Page_Size);
        // 保险产品代码
        if (super.isNotEmpty(this.Insure_Prod_Cd)) {
            mshopDockEsbWMPP063001003ReqEntityMapBody.put("Insure_Prod_Cd", this.Insure_Prod_Cd);
        }
        // 文档名称
        if (super.isNotEmpty(this.Prod_Doc_Name)) {
            mshopDockEsbWMPP063001003ReqEntityMapBody.put("Prod_Doc_Name", this.Prod_Doc_Name);
        }
        // 文档类型
        if (super.isNotEmpty(this.Prod_Doc_Type)) {
            mshopDockEsbWMPP063001003ReqEntityMapBody.put("Prod_Doc_Type", this.Prod_Doc_Type);
        }
        mshopDockEsbWMPP063001003ReqEntityMap.put("Head", super.getMshopDockEsbCommonEntityMap());
        mshopDockEsbWMPP063001003ReqEntityMap.put("Body", mshopDockEsbWMPP063001003ReqEntityMapBody);
		return mshopDockEsbWMPP063001003ReqEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbWMPP063001003ReqEntityMap(Map<String, Object> mshopDockEsbWMPP063001003ReqEntityMap) {

        Map<String, Object> mshopDockEsbWMPP063001003ReqEntityMapHead = (Map<String, Object>) mshopDockEsbWMPP063001003ReqEntityMap.get("Head");
        Map<String, Object> mshopDockEsbWMPP063001003ReqEntityMapBody = (Map<String, Object>) mshopDockEsbWMPP063001003ReqEntityMap.get("Body");
        if (mshopDockEsbWMPP063001003ReqEntityMapHead != null
        		&& !mshopDockEsbWMPP063001003ReqEntityMapHead.isEmpty()
        		&& mshopDockEsbWMPP063001003ReqEntityMapHead.size() > 0) {
            super.setMshopDockEsbCommonEntityMap(mshopDockEsbWMPP063001003ReqEntityMapHead);
        }
        if (mshopDockEsbWMPP063001003ReqEntityMapBody == null
        		|| mshopDockEsbWMPP063001003ReqEntityMapBody.isEmpty()
        		|| mshopDockEsbWMPP063001003ReqEntityMapBody.size() == 0) {
            return;
        }
        Map<String, Object> mshopDockEsbWMPP063001003ReqEntityMapAppHead = (Map<String, Object>) mshopDockEsbWMPP063001003ReqEntityMapBody.get("AppHead");
        if (mshopDockEsbWMPP063001003ReqEntityMapAppHead != null
        		&& !mshopDockEsbWMPP063001003ReqEntityMapAppHead.isEmpty()
        		&& mshopDockEsbWMPP063001003ReqEntityMapAppHead.size() > 0) {
            super.setMshopDockEsbWMPCommonReqEntityMap(mshopDockEsbWMPP063001003ReqEntityMapAppHead);
        }
        // 查询起始页数
        this.Query_Start_Page = (String) mshopDockEsbWMPP063001003ReqEntityMapBody.get("Query_Start_Page");
        // 每页记录条数
        this.Query_Page_Size = (String) mshopDockEsbWMPP063001003ReqEntityMapBody.get("Query_Page_Size");
        // 保险产品代码
        if (super.isNotEmpty(mshopDockEsbWMPP063001003ReqEntityMapBody.get("Insure_Prod_Cd"))) {
            this.Insure_Prod_Cd = (String) mshopDockEsbWMPP063001003ReqEntityMapBody.get("Insure_Prod_Cd");
        }

        // 文档名称
        if (super.isNotEmpty(mshopDockEsbWMPP063001003ReqEntityMapBody.get("Prod_Doc_Name"))) {
            this.Prod_Doc_Name = (String) mshopDockEsbWMPP063001003ReqEntityMapBody.get("Prod_Doc_Name");
        }

        // 文档类型
        if (super.isNotEmpty(mshopDockEsbWMPP063001003ReqEntityMapBody.get("Prod_Doc_Type"))) {
            this.Prod_Doc_Type = (String) mshopDockEsbWMPP063001003ReqEntityMapBody.get("Prod_Doc_Type");
        }

	}

	/**
	 * 对报文中非空字段校验
	 * @return true:校验必须字段正常 false:校验必须字段异常
	 */
	public boolean checkIsEmpty() {
        if (super.isEmpty(this.Query_Start_Page)) {
            super.setMessage("该请求参数Query_Start_Page为空！");
            return false;
        }
        if (super.isEmpty(this.Query_Page_Size)) {
            super.setMessage("该请求参数Query_Page_Size为空！");
            return false;
        }
		return true;
	}

	/**
	 * 对报文中规定最大长度的字段校验
	 * @return true:校验规定最大长度的字段正常 false:校验规定最大长度的字段异常
	 */
	public boolean checkOverBit() {
        if (super.isNotEmpty(this.Query_Start_Page) && this.Query_Start_Page.length() > 8) {
            super.setMessage("该请求参数Query_Start_Page:[" + this.Query_Start_Page + "]超过规定最大长度（8位）！");
            return false;
        }
        if (super.isNotEmpty(this.Query_Page_Size) && this.Query_Page_Size.length() > 8) {
            super.setMessage("该请求参数Query_Page_Size:[" + this.Query_Page_Size + "]超过规定最大长度（8位）！");
            return false;
        }
        if (super.isNotEmpty(this.Insure_Prod_Cd) && this.Insure_Prod_Cd.length() > 64) {
            super.setMessage("该请求参数Insure_Prod_Cd:[" + this.Insure_Prod_Cd + "]超过规定最大长度（64位）！");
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
		return true;
	}

}
