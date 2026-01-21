package com.cn.lnrcc.mshop.dock.esb.entity.wmp;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/**
 * @金信微金融--对接服务层--ESB代理--个人财富系统--贵金属产品信息查询--贵金属产品列表查询--请求--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-P053000502-贵金属产品列表查询V2.1.xlsx
 */
public class MshopDockEsbWMPP053000502ReqEntity extends MshopDockEsbWMPCommonReqEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 查询起始页数 */
    private String Query_Start_Page = null;

    /** 每页记录条数 */
    private String Query_Page_Size = null;

    /** 产品查询类型 */
    private String Prod_Query_Type = null;

    /** 贵金属公司代码 */
    private String Company_Code = null;

    /** 贵金属公司名称模糊查询 */
    private String Company_Name = null;

    /** 产品代码 */
    private String Prod_Code = null;

    /** 多产品代码 */
    private String Prod_Codes = null;

    /** 模糊产品代码 */
    private String Prod_Code_Like = null;

    /** 产品名称 */
    private String Prod_Name = null;

    /** 产品类别 */
    private String Prod_Type = null;

    /** 产品纯度 */
    private String Prod_Purity = null;

    /** 产品状态 */
    private String Prod_Status = null;

    /** 销售方式 */
    private String Sale_Type = null;

    /** 排序类型 */
    private String Sort_Kind = null;

    /** 排序方式 */
    private String Sort_Type = null;

    /** 是否预约在前 */
    private String Is_Book_Before = null;

    /** 产品用途 */
    private String Prod_Usage = null;

    /** 销售价格上限 */
    private String Sale_Price_Toplimit = null;

    /** 销售价格下限 */
    private String Sale_Price_Lowerlimit = null;

    /** 产品材质 */
    private String Prod_Material = null;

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
	 * @return 产品查询类型
	 */
	public String getProd_Query_Type() {
		return this.Prod_Query_Type;
	}

	/**
	 * @param 产品查询类型
	 */
	public void setProd_Query_Type(String Prod_Query_Type) {
		this.Prod_Query_Type = Prod_Query_Type;
	}

	/**
	 * @return 贵金属公司代码
	 */
	public String getCompany_Code() {
		return this.Company_Code;
	}

	/**
	 * @param 贵金属公司代码
	 */
	public void setCompany_Code(String Company_Code) {
		this.Company_Code = Company_Code;
	}

	/**
	 * @return 贵金属公司名称模糊查询
	 */
	public String getCompany_Name() {
		return this.Company_Name;
	}

	/**
	 * @param 贵金属公司名称模糊查询
	 */
	public void setCompany_Name(String Company_Name) {
		this.Company_Name = Company_Name;
	}

	/**
	 * @return 产品代码
	 */
	public String getProd_Code() {
		return this.Prod_Code;
	}

	/**
	 * @param 产品代码
	 */
	public void setProd_Code(String Prod_Code) {
		this.Prod_Code = Prod_Code;
	}

	/**
	 * @return 多产品代码
	 */
	public String getProd_Codes() {
		return this.Prod_Codes;
	}

	/**
	 * @param 多产品代码
	 */
	public void setProd_Codes(String Prod_Codes) {
		this.Prod_Codes = Prod_Codes;
	}

	/**
	 * @return 模糊产品代码
	 */
	public String getProd_Code_Like() {
		return this.Prod_Code_Like;
	}

	/**
	 * @param 模糊产品代码
	 */
	public void setProd_Code_Like(String Prod_Code_Like) {
		this.Prod_Code_Like = Prod_Code_Like;
	}

	/**
	 * @return 产品名称
	 */
	public String getProd_Name() {
		return this.Prod_Name;
	}

	/**
	 * @param 产品名称
	 */
	public void setProd_Name(String Prod_Name) {
		this.Prod_Name = Prod_Name;
	}

	/**
	 * @return 产品类别
	 */
	public String getProd_Type() {
		return this.Prod_Type;
	}

	/**
	 * @param 产品类别
	 */
	public void setProd_Type(String Prod_Type) {
		this.Prod_Type = Prod_Type;
	}

	/**
	 * @return 产品纯度
	 */
	public String getProd_Purity() {
		return this.Prod_Purity;
	}

	/**
	 * @param 产品纯度
	 */
	public void setProd_Purity(String Prod_Purity) {
		this.Prod_Purity = Prod_Purity;
	}

	/**
	 * @return 产品状态
	 */
	public String getProd_Status() {
		return this.Prod_Status;
	}

	/**
	 * @param 产品状态
	 */
	public void setProd_Status(String Prod_Status) {
		this.Prod_Status = Prod_Status;
	}

	/**
	 * @return 销售方式
	 */
	public String getSale_Type() {
		return this.Sale_Type;
	}

	/**
	 * @param 销售方式
	 */
	public void setSale_Type(String Sale_Type) {
		this.Sale_Type = Sale_Type;
	}

	/**
	 * @return 排序类型
	 */
	public String getSort_Kind() {
		return this.Sort_Kind;
	}

	/**
	 * @param 排序类型
	 */
	public void setSort_Kind(String Sort_Kind) {
		this.Sort_Kind = Sort_Kind;
	}

	/**
	 * @return 排序方式
	 */
	public String getSort_Type() {
		return this.Sort_Type;
	}

	/**
	 * @param 排序方式
	 */
	public void setSort_Type(String Sort_Type) {
		this.Sort_Type = Sort_Type;
	}

	/**
	 * @return 是否预约在前
	 */
	public String getIs_Book_Before() {
		return this.Is_Book_Before;
	}

	/**
	 * @param 是否预约在前
	 */
	public void setIs_Book_Before(String Is_Book_Before) {
		this.Is_Book_Before = Is_Book_Before;
	}

	/**
	 * @return 产品用途
	 */
	public String getProd_Usage() {
		return this.Prod_Usage;
	}

	/**
	 * @param 产品用途
	 */
	public void setProd_Usage(String Prod_Usage) {
		this.Prod_Usage = Prod_Usage;
	}

	/**
	 * @return 销售价格上限
	 */
	public String getSale_Price_Toplimit() {
		return this.Sale_Price_Toplimit;
	}

	/**
	 * @param 销售价格上限
	 */
	public void setSale_Price_Toplimit(String Sale_Price_Toplimit) {
		this.Sale_Price_Toplimit = Sale_Price_Toplimit;
	}

	/**
	 * @return 销售价格下限
	 */
	public String getSale_Price_Lowerlimit() {
		return this.Sale_Price_Lowerlimit;
	}

	/**
	 * @param 销售价格下限
	 */
	public void setSale_Price_Lowerlimit(String Sale_Price_Lowerlimit) {
		this.Sale_Price_Lowerlimit = Sale_Price_Lowerlimit;
	}

	/**
	 * @return 产品材质
	 */
	public String getProd_Material() {
		return this.Prod_Material;
	}

	/**
	 * @param 产品材质
	 */
	public void setProd_Material(String Prod_Material) {
		this.Prod_Material = Prod_Material;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbWMPP053000502ReqEntityMap() {

		Map<String, Object> mshopDockEsbWMPP053000502ReqEntityMap = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbWMPP053000502ReqEntityMapBody = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbWMPP053000502ReqEntityMapAppHead = super.getMshopDockEsbWMPCommonReqEntityMap();
        if (mshopDockEsbWMPP053000502ReqEntityMapAppHead != null
        		&& !mshopDockEsbWMPP053000502ReqEntityMapAppHead.isEmpty()
        		&& mshopDockEsbWMPP053000502ReqEntityMapAppHead.size() > 0) {
            mshopDockEsbWMPP053000502ReqEntityMapBody.put("AppHead", mshopDockEsbWMPP053000502ReqEntityMapAppHead);
        }
        // 查询起始页数
        mshopDockEsbWMPP053000502ReqEntityMapBody.put("Query_Start_Page", this.Query_Start_Page);
        // 每页记录条数
        mshopDockEsbWMPP053000502ReqEntityMapBody.put("Query_Page_Size", this.Query_Page_Size);
        // 产品查询类型
        mshopDockEsbWMPP053000502ReqEntityMapBody.put("Prod_Query_Type", this.Prod_Query_Type);
        // 贵金属公司代码
        if (super.isNotEmpty(this.Company_Code)) {
            mshopDockEsbWMPP053000502ReqEntityMapBody.put("Company_Code", this.Company_Code);
        }
        // 贵金属公司名称模糊查询
        if (super.isNotEmpty(this.Company_Name)) {
            mshopDockEsbWMPP053000502ReqEntityMapBody.put("Company_Name", this.Company_Name);
        }
        // 产品代码
        if (super.isNotEmpty(this.Prod_Code)) {
            mshopDockEsbWMPP053000502ReqEntityMapBody.put("Prod_Code", this.Prod_Code);
        }
        // 多产品代码
        if (super.isNotEmpty(this.Prod_Codes)) {
            mshopDockEsbWMPP053000502ReqEntityMapBody.put("Prod_Codes", this.Prod_Codes);
        }
        // 模糊产品代码
        if (super.isNotEmpty(this.Prod_Code_Like)) {
            mshopDockEsbWMPP053000502ReqEntityMapBody.put("Prod_Code_Like", this.Prod_Code_Like);
        }
        // 产品名称
        if (super.isNotEmpty(this.Prod_Name)) {
            mshopDockEsbWMPP053000502ReqEntityMapBody.put("Prod_Name", this.Prod_Name);
        }
        // 产品类别
        if (super.isNotEmpty(this.Prod_Type)) {
            mshopDockEsbWMPP053000502ReqEntityMapBody.put("Prod_Type", this.Prod_Type);
        }
        // 产品纯度
        if (super.isNotEmpty(this.Prod_Purity)) {
            mshopDockEsbWMPP053000502ReqEntityMapBody.put("Prod_Purity", this.Prod_Purity);
        }
        // 产品状态
        if (super.isNotEmpty(this.Prod_Status)) {
            mshopDockEsbWMPP053000502ReqEntityMapBody.put("Prod_Status", this.Prod_Status);
        }
        // 销售方式
        if (super.isNotEmpty(this.Sale_Type)) {
            mshopDockEsbWMPP053000502ReqEntityMapBody.put("Sale_Type", this.Sale_Type);
        }
        // 排序类型
        if (super.isNotEmpty(this.Sort_Kind)) {
            mshopDockEsbWMPP053000502ReqEntityMapBody.put("Sort_Kind", this.Sort_Kind);
        }
        // 排序方式
        if (super.isNotEmpty(this.Sort_Type)) {
            mshopDockEsbWMPP053000502ReqEntityMapBody.put("Sort_Type", this.Sort_Type);
        }
        // 是否预约在前
        if (super.isNotEmpty(this.Is_Book_Before)) {
            mshopDockEsbWMPP053000502ReqEntityMapBody.put("Is_Book_Before", this.Is_Book_Before);
        }
        // 产品用途
        if (super.isNotEmpty(this.Prod_Usage)) {
            mshopDockEsbWMPP053000502ReqEntityMapBody.put("Prod_Usage", this.Prod_Usage);
        }
        // 销售价格上限
        if (super.isNotEmpty(this.Sale_Price_Toplimit)) {
            mshopDockEsbWMPP053000502ReqEntityMapBody.put("Sale_Price_Toplimit", this.Sale_Price_Toplimit);
        }
        // 销售价格下限
        if (super.isNotEmpty(this.Sale_Price_Lowerlimit)) {
            mshopDockEsbWMPP053000502ReqEntityMapBody.put("Sale_Price_Lowerlimit", this.Sale_Price_Lowerlimit);
        }
        // 产品材质
        if (super.isNotEmpty(this.Prod_Material)) {
            mshopDockEsbWMPP053000502ReqEntityMapBody.put("Prod_Material", this.Prod_Material);
        }
        mshopDockEsbWMPP053000502ReqEntityMap.put("Head", super.getMshopDockEsbCommonEntityMap());
        mshopDockEsbWMPP053000502ReqEntityMap.put("Body", mshopDockEsbWMPP053000502ReqEntityMapBody);
		return mshopDockEsbWMPP053000502ReqEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbWMPP053000502ReqEntityMap(Map<String, Object> mshopDockEsbWMPP053000502ReqEntityMap) {

        Map<String, Object> mshopDockEsbWMPP053000502ReqEntityMapHead = (Map<String, Object>) mshopDockEsbWMPP053000502ReqEntityMap.get("Head");
        Map<String, Object> mshopDockEsbWMPP053000502ReqEntityMapBody = (Map<String, Object>) mshopDockEsbWMPP053000502ReqEntityMap.get("Body");
        if (mshopDockEsbWMPP053000502ReqEntityMapHead != null
        		&& !mshopDockEsbWMPP053000502ReqEntityMapHead.isEmpty()
        		&& mshopDockEsbWMPP053000502ReqEntityMapHead.size() > 0) {
            super.setMshopDockEsbCommonEntityMap(mshopDockEsbWMPP053000502ReqEntityMapHead);
        }
        if (mshopDockEsbWMPP053000502ReqEntityMapBody == null
        		|| mshopDockEsbWMPP053000502ReqEntityMapBody.isEmpty()
        		|| mshopDockEsbWMPP053000502ReqEntityMapBody.size() == 0) {
            return;
        }
        Map<String, Object> mshopDockEsbWMPP053000502ReqEntityMapAppHead = (Map<String, Object>) mshopDockEsbWMPP053000502ReqEntityMapBody.get("AppHead");
        if (mshopDockEsbWMPP053000502ReqEntityMapAppHead != null
        		&& !mshopDockEsbWMPP053000502ReqEntityMapAppHead.isEmpty()
        		&& mshopDockEsbWMPP053000502ReqEntityMapAppHead.size() > 0) {
            super.setMshopDockEsbWMPCommonReqEntityMap(mshopDockEsbWMPP053000502ReqEntityMapAppHead);
        }
        // 查询起始页数
        this.Query_Start_Page = (String) mshopDockEsbWMPP053000502ReqEntityMapBody.get("Query_Start_Page");
        // 每页记录条数
        this.Query_Page_Size = (String) mshopDockEsbWMPP053000502ReqEntityMapBody.get("Query_Page_Size");
        // 产品查询类型
        this.Prod_Query_Type = (String) mshopDockEsbWMPP053000502ReqEntityMapBody.get("Prod_Query_Type");
        // 贵金属公司代码
        if (super.isNotEmpty(mshopDockEsbWMPP053000502ReqEntityMapBody.get("Company_Code"))) {
            this.Company_Code = (String) mshopDockEsbWMPP053000502ReqEntityMapBody.get("Company_Code");
        }

        // 贵金属公司名称模糊查询
        if (super.isNotEmpty(mshopDockEsbWMPP053000502ReqEntityMapBody.get("Company_Name"))) {
            this.Company_Name = (String) mshopDockEsbWMPP053000502ReqEntityMapBody.get("Company_Name");
        }

        // 产品代码
        if (super.isNotEmpty(mshopDockEsbWMPP053000502ReqEntityMapBody.get("Prod_Code"))) {
            this.Prod_Code = (String) mshopDockEsbWMPP053000502ReqEntityMapBody.get("Prod_Code");
        }

        // 多产品代码
        if (super.isNotEmpty(mshopDockEsbWMPP053000502ReqEntityMapBody.get("Prod_Codes"))) {
            this.Prod_Codes = (String) mshopDockEsbWMPP053000502ReqEntityMapBody.get("Prod_Codes");
        }

        // 模糊产品代码
        if (super.isNotEmpty(mshopDockEsbWMPP053000502ReqEntityMapBody.get("Prod_Code_Like"))) {
            this.Prod_Code_Like = (String) mshopDockEsbWMPP053000502ReqEntityMapBody.get("Prod_Code_Like");
        }

        // 产品名称
        if (super.isNotEmpty(mshopDockEsbWMPP053000502ReqEntityMapBody.get("Prod_Name"))) {
            this.Prod_Name = (String) mshopDockEsbWMPP053000502ReqEntityMapBody.get("Prod_Name");
        }

        // 产品类别
        if (super.isNotEmpty(mshopDockEsbWMPP053000502ReqEntityMapBody.get("Prod_Type"))) {
            this.Prod_Type = (String) mshopDockEsbWMPP053000502ReqEntityMapBody.get("Prod_Type");
        }

        // 产品纯度
        if (super.isNotEmpty(mshopDockEsbWMPP053000502ReqEntityMapBody.get("Prod_Purity"))) {
            this.Prod_Purity = (String) mshopDockEsbWMPP053000502ReqEntityMapBody.get("Prod_Purity");
        }

        // 产品状态
        if (super.isNotEmpty(mshopDockEsbWMPP053000502ReqEntityMapBody.get("Prod_Status"))) {
            this.Prod_Status = (String) mshopDockEsbWMPP053000502ReqEntityMapBody.get("Prod_Status");
        }

        // 销售方式
        if (super.isNotEmpty(mshopDockEsbWMPP053000502ReqEntityMapBody.get("Sale_Type"))) {
            this.Sale_Type = (String) mshopDockEsbWMPP053000502ReqEntityMapBody.get("Sale_Type");
        }

        // 排序类型
        if (super.isNotEmpty(mshopDockEsbWMPP053000502ReqEntityMapBody.get("Sort_Kind"))) {
            this.Sort_Kind = (String) mshopDockEsbWMPP053000502ReqEntityMapBody.get("Sort_Kind");
        }

        // 排序方式
        if (super.isNotEmpty(mshopDockEsbWMPP053000502ReqEntityMapBody.get("Sort_Type"))) {
            this.Sort_Type = (String) mshopDockEsbWMPP053000502ReqEntityMapBody.get("Sort_Type");
        }

        // 是否预约在前
        if (super.isNotEmpty(mshopDockEsbWMPP053000502ReqEntityMapBody.get("Is_Book_Before"))) {
            this.Is_Book_Before = (String) mshopDockEsbWMPP053000502ReqEntityMapBody.get("Is_Book_Before");
        }

        // 产品用途
        if (super.isNotEmpty(mshopDockEsbWMPP053000502ReqEntityMapBody.get("Prod_Usage"))) {
            this.Prod_Usage = (String) mshopDockEsbWMPP053000502ReqEntityMapBody.get("Prod_Usage");
        }

        // 销售价格上限
        if (super.isNotEmpty(mshopDockEsbWMPP053000502ReqEntityMapBody.get("Sale_Price_Toplimit"))) {
            this.Sale_Price_Toplimit = (String) mshopDockEsbWMPP053000502ReqEntityMapBody.get("Sale_Price_Toplimit");
        }

        // 销售价格下限
        if (super.isNotEmpty(mshopDockEsbWMPP053000502ReqEntityMapBody.get("Sale_Price_Lowerlimit"))) {
            this.Sale_Price_Lowerlimit = (String) mshopDockEsbWMPP053000502ReqEntityMapBody.get("Sale_Price_Lowerlimit");
        }

        // 产品材质
        if (super.isNotEmpty(mshopDockEsbWMPP053000502ReqEntityMapBody.get("Prod_Material"))) {
            this.Prod_Material = (String) mshopDockEsbWMPP053000502ReqEntityMapBody.get("Prod_Material");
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
        if (super.isEmpty(this.Prod_Query_Type)) {
            super.setMessage("该请求参数Prod_Query_Type为空！");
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
        if (super.isNotEmpty(this.Prod_Query_Type) && this.Prod_Query_Type.length() > 1) {
            super.setMessage("该请求参数Prod_Query_Type:[" + this.Prod_Query_Type + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.Company_Code) && this.Company_Code.length() > 10) {
            super.setMessage("该请求参数Company_Code:[" + this.Company_Code + "]超过规定最大长度（10位）！");
            return false;
        }
        if (super.isNotEmpty(this.Company_Name) && this.Company_Name.length() > 64) {
            super.setMessage("该请求参数Company_Name:[" + this.Company_Name + "]超过规定最大长度（64位）！");
            return false;
        }
        if (super.isNotEmpty(this.Prod_Code) && this.Prod_Code.length() > 32) {
            super.setMessage("该请求参数Prod_Code:[" + this.Prod_Code + "]超过规定最大长度（32位）！");
            return false;
        }
        if (super.isNotEmpty(this.Prod_Codes) && this.Prod_Codes.length() > 200) {
            super.setMessage("该请求参数Prod_Codes:[" + this.Prod_Codes + "]超过规定最大长度（200位）！");
            return false;
        }
        if (super.isNotEmpty(this.Prod_Code_Like) && this.Prod_Code_Like.length() > 32) {
            super.setMessage("该请求参数Prod_Code_Like:[" + this.Prod_Code_Like + "]超过规定最大长度（32位）！");
            return false;
        }
        if (super.isNotEmpty(this.Prod_Name) && this.Prod_Name.length() > 64) {
            super.setMessage("该请求参数Prod_Name:[" + this.Prod_Name + "]超过规定最大长度（64位）！");
            return false;
        }
        if (super.isNotEmpty(this.Prod_Type) && this.Prod_Type.length() > 1) {
            super.setMessage("该请求参数Prod_Type:[" + this.Prod_Type + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.Prod_Purity) && this.Prod_Purity.length() > 1) {
            super.setMessage("该请求参数Prod_Purity:[" + this.Prod_Purity + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.Prod_Status) && this.Prod_Status.length() > 1) {
            super.setMessage("该请求参数Prod_Status:[" + this.Prod_Status + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.Sale_Type) && this.Sale_Type.length() > 1) {
            super.setMessage("该请求参数Sale_Type:[" + this.Sale_Type + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.Sort_Kind) && this.Sort_Kind.length() > 1) {
            super.setMessage("该请求参数Sort_Kind:[" + this.Sort_Kind + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.Sort_Type) && this.Sort_Type.length() > 1) {
            super.setMessage("该请求参数Sort_Type:[" + this.Sort_Type + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.Is_Book_Before) && this.Is_Book_Before.length() > 1) {
            super.setMessage("该请求参数Is_Book_Before:[" + this.Is_Book_Before + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.Prod_Usage) && this.Prod_Usage.length() > 2) {
            super.setMessage("该请求参数Prod_Usage:[" + this.Prod_Usage + "]超过规定最大长度（2位）！");
            return false;
        }
        if (super.isNotEmpty(this.Sale_Price_Toplimit) && this.Sale_Price_Toplimit.length() > 16) {
            super.setMessage("该请求参数Sale_Price_Toplimit:[" + this.Sale_Price_Toplimit + "]超过规定最大长度（16位）！");
            return false;
        }
        if (super.isNotEmpty(this.Sale_Price_Lowerlimit) && this.Sale_Price_Lowerlimit.length() > 16) {
            super.setMessage("该请求参数Sale_Price_Lowerlimit:[" + this.Sale_Price_Lowerlimit + "]超过规定最大长度（16位）！");
            return false;
        }
        if (super.isNotEmpty(this.Prod_Material) && this.Prod_Material.length() > 1) {
            super.setMessage("该请求参数Prod_Material:[" + this.Prod_Material + "]超过规定最大长度（1位）！");
            return false;
        }
		return true;
	}

}
