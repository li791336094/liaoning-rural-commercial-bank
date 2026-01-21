package com.cn.lnrcc.mshop.dock.esb.entity.wmp;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/**
 * @金信微金融--对接服务层--ESB代理--个人财富系统--保险代销业务信息查询--保险产品列表查询--请求--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-P063001012-保险产品列表查询V1.1.xlsx
 */
public class MshopDockEsbWMPP063001012ReqEntity extends MshopDockEsbWMPCommonReqEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 查询起始页数 */
    private String Query_Start_Page = null;

    /** 每页记录条数 */
    private String Query_Page_Size = null;

    /** 保险公司名称 */
    private String Insure_Org_Name = null;

    /** 保险产品代码 */
    private String Insure_Prod_Cd = null;

    /** 保险产品名称 */
    private String Insure_Prod_Name = null;

    /** 产品状态 */
    private String Prod_Status_Cd = null;

    /** 险种大类 */
    private String Insurance_Type = null;

    /** 险种类型 */
    private String Insurance_Type1 = null;

    /** 险种细分 */
    private String Insurance_Type2 = null;

    /** 是否车险 */
    private String Is_Carins = null;

    /** 是否借意险 */
    private String Is_Loaninsurance = null;

    /** 被保人投保起始年龄 */
    private String Insured_Start_Age = null;

    /** 被保人投保终止年龄 */
    private String Insured_End_Age = null;

    /** 被保人投保起始年龄单位 */
    private String Insured_Start_Unit = null;

    /** 保障年期 */
    private String Cperiod_Year = null;

    /** 缴费年期类型 */
    private String Charge_Types = null;

    /** 查询类型 */
    private String Query_Type = null;

    /** 产品标签 */
    private String Prd_Label = null;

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
	 * @return 产品状态
	 */
	public String getProd_Status_Cd() {
		return this.Prod_Status_Cd;
	}

	/**
	 * @param 产品状态
	 */
	public void setProd_Status_Cd(String Prod_Status_Cd) {
		this.Prod_Status_Cd = Prod_Status_Cd;
	}

	/**
	 * @return 险种大类
	 */
	public String getInsurance_Type() {
		return this.Insurance_Type;
	}

	/**
	 * @param 险种大类
	 */
	public void setInsurance_Type(String Insurance_Type) {
		this.Insurance_Type = Insurance_Type;
	}

	/**
	 * @return 险种类型
	 */
	public String getInsurance_Type1() {
		return this.Insurance_Type1;
	}

	/**
	 * @param 险种类型
	 */
	public void setInsurance_Type1(String Insurance_Type1) {
		this.Insurance_Type1 = Insurance_Type1;
	}

	/**
	 * @return 险种细分
	 */
	public String getInsurance_Type2() {
		return this.Insurance_Type2;
	}

	/**
	 * @param 险种细分
	 */
	public void setInsurance_Type2(String Insurance_Type2) {
		this.Insurance_Type2 = Insurance_Type2;
	}

	/**
	 * @return 是否车险
	 */
	public String getIs_Carins() {
		return this.Is_Carins;
	}

	/**
	 * @param 是否车险
	 */
	public void setIs_Carins(String Is_Carins) {
		this.Is_Carins = Is_Carins;
	}

	/**
	 * @return 是否借意险
	 */
	public String getIs_Loaninsurance() {
		return this.Is_Loaninsurance;
	}

	/**
	 * @param 是否借意险
	 */
	public void setIs_Loaninsurance(String Is_Loaninsurance) {
		this.Is_Loaninsurance = Is_Loaninsurance;
	}

	/**
	 * @return 被保人投保起始年龄
	 */
	public String getInsured_Start_Age() {
		return this.Insured_Start_Age;
	}

	/**
	 * @param 被保人投保起始年龄
	 */
	public void setInsured_Start_Age(String Insured_Start_Age) {
		this.Insured_Start_Age = Insured_Start_Age;
	}

	/**
	 * @return 被保人投保终止年龄
	 */
	public String getInsured_End_Age() {
		return this.Insured_End_Age;
	}

	/**
	 * @param 被保人投保终止年龄
	 */
	public void setInsured_End_Age(String Insured_End_Age) {
		this.Insured_End_Age = Insured_End_Age;
	}

	/**
	 * @return 被保人投保起始年龄单位
	 */
	public String getInsured_Start_Unit() {
		return this.Insured_Start_Unit;
	}

	/**
	 * @param 被保人投保起始年龄单位
	 */
	public void setInsured_Start_Unit(String Insured_Start_Unit) {
		this.Insured_Start_Unit = Insured_Start_Unit;
	}

	/**
	 * @return 保障年期
	 */
	public String getCperiod_Year() {
		return this.Cperiod_Year;
	}

	/**
	 * @param 保障年期
	 */
	public void setCperiod_Year(String Cperiod_Year) {
		this.Cperiod_Year = Cperiod_Year;
	}

	/**
	 * @return 缴费年期类型
	 */
	public String getCharge_Types() {
		return this.Charge_Types;
	}

	/**
	 * @param 缴费年期类型
	 */
	public void setCharge_Types(String Charge_Types) {
		this.Charge_Types = Charge_Types;
	}

	/**
	 * @return 查询类型
	 */
	public String getQuery_Type() {
		return this.Query_Type;
	}

	/**
	 * @param 查询类型
	 */
	public void setQuery_Type(String Query_Type) {
		this.Query_Type = Query_Type;
	}

	/**
	 * @return 产品标签
	 */
	public String getPrd_Label() {
		return this.Prd_Label;
	}

	/**
	 * @param 产品标签
	 */
	public void setPrd_Label(String Prd_Label) {
		this.Prd_Label = Prd_Label;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbWMPP063001012ReqEntityMap() {

		Map<String, Object> mshopDockEsbWMPP063001012ReqEntityMap = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbWMPP063001012ReqEntityMapBody = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbWMPP063001012ReqEntityMapAppHead = super.getMshopDockEsbWMPCommonReqEntityMap();
        if (mshopDockEsbWMPP063001012ReqEntityMapAppHead != null
        		&& !mshopDockEsbWMPP063001012ReqEntityMapAppHead.isEmpty()
        		&& mshopDockEsbWMPP063001012ReqEntityMapAppHead.size() > 0) {
            mshopDockEsbWMPP063001012ReqEntityMapBody.put("AppHead", mshopDockEsbWMPP063001012ReqEntityMapAppHead);
        }
        // 查询起始页数
        mshopDockEsbWMPP063001012ReqEntityMapBody.put("Query_Start_Page", this.Query_Start_Page);
        // 每页记录条数
        mshopDockEsbWMPP063001012ReqEntityMapBody.put("Query_Page_Size", this.Query_Page_Size);
        // 保险公司名称
        if (super.isNotEmpty(this.Insure_Org_Name)) {
            mshopDockEsbWMPP063001012ReqEntityMapBody.put("Insure_Org_Name", this.Insure_Org_Name);
        }
        // 保险产品代码
        if (super.isNotEmpty(this.Insure_Prod_Cd)) {
            mshopDockEsbWMPP063001012ReqEntityMapBody.put("Insure_Prod_Cd", this.Insure_Prod_Cd);
        }
        // 保险产品名称
        if (super.isNotEmpty(this.Insure_Prod_Name)) {
            mshopDockEsbWMPP063001012ReqEntityMapBody.put("Insure_Prod_Name", this.Insure_Prod_Name);
        }
        // 产品状态
        if (super.isNotEmpty(this.Prod_Status_Cd)) {
            mshopDockEsbWMPP063001012ReqEntityMapBody.put("Prod_Status_Cd", this.Prod_Status_Cd);
        }
        // 险种大类
        if (super.isNotEmpty(this.Insurance_Type)) {
            mshopDockEsbWMPP063001012ReqEntityMapBody.put("Insurance_Type", this.Insurance_Type);
        }
        // 险种类型
        if (super.isNotEmpty(this.Insurance_Type1)) {
            mshopDockEsbWMPP063001012ReqEntityMapBody.put("Insurance_Type1", this.Insurance_Type1);
        }
        // 险种细分
        if (super.isNotEmpty(this.Insurance_Type2)) {
            mshopDockEsbWMPP063001012ReqEntityMapBody.put("Insurance_Type2", this.Insurance_Type2);
        }
        // 是否车险
        if (super.isNotEmpty(this.Is_Carins)) {
            mshopDockEsbWMPP063001012ReqEntityMapBody.put("Is_Carins", this.Is_Carins);
        }
        // 是否借意险
        if (super.isNotEmpty(this.Is_Loaninsurance)) {
            mshopDockEsbWMPP063001012ReqEntityMapBody.put("Is_Loaninsurance", this.Is_Loaninsurance);
        }
        // 被保人投保起始年龄
        if (super.isNotEmpty(this.Insured_Start_Age)) {
            mshopDockEsbWMPP063001012ReqEntityMapBody.put("Insured_Start_Age", this.Insured_Start_Age);
        }
        // 被保人投保终止年龄
        if (super.isNotEmpty(this.Insured_End_Age)) {
            mshopDockEsbWMPP063001012ReqEntityMapBody.put("Insured_End_Age", this.Insured_End_Age);
        }
        // 被保人投保起始年龄单位
        if (super.isNotEmpty(this.Insured_Start_Unit)) {
            mshopDockEsbWMPP063001012ReqEntityMapBody.put("Insured_Start_Unit", this.Insured_Start_Unit);
        }
        // 保障年期
        if (super.isNotEmpty(this.Cperiod_Year)) {
            mshopDockEsbWMPP063001012ReqEntityMapBody.put("Cperiod_Year", this.Cperiod_Year);
        }
        // 缴费年期类型
        if (super.isNotEmpty(this.Charge_Types)) {
            mshopDockEsbWMPP063001012ReqEntityMapBody.put("Charge_Types", this.Charge_Types);
        }
        // 查询类型
        if (super.isNotEmpty(this.Query_Type)) {
            mshopDockEsbWMPP063001012ReqEntityMapBody.put("Query_Type", this.Query_Type);
        }
        // 产品标签
        if (super.isNotEmpty(this.Prd_Label)) {
            mshopDockEsbWMPP063001012ReqEntityMapBody.put("Prd_Label", this.Prd_Label);
        }
        mshopDockEsbWMPP063001012ReqEntityMap.put("Head", super.getMshopDockEsbCommonEntityMap());
        mshopDockEsbWMPP063001012ReqEntityMap.put("Body", mshopDockEsbWMPP063001012ReqEntityMapBody);
		return mshopDockEsbWMPP063001012ReqEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbWMPP063001012ReqEntityMap(Map<String, Object> mshopDockEsbWMPP063001012ReqEntityMap) {

        Map<String, Object> mshopDockEsbWMPP063001012ReqEntityMapHead = (Map<String, Object>) mshopDockEsbWMPP063001012ReqEntityMap.get("Head");
        Map<String, Object> mshopDockEsbWMPP063001012ReqEntityMapBody = (Map<String, Object>) mshopDockEsbWMPP063001012ReqEntityMap.get("Body");
        if (mshopDockEsbWMPP063001012ReqEntityMapHead != null
        		&& !mshopDockEsbWMPP063001012ReqEntityMapHead.isEmpty()
        		&& mshopDockEsbWMPP063001012ReqEntityMapHead.size() > 0) {
            super.setMshopDockEsbCommonEntityMap(mshopDockEsbWMPP063001012ReqEntityMapHead);
        }
        if (mshopDockEsbWMPP063001012ReqEntityMapBody == null
        		|| mshopDockEsbWMPP063001012ReqEntityMapBody.isEmpty()
        		|| mshopDockEsbWMPP063001012ReqEntityMapBody.size() == 0) {
            return;
        }
        Map<String, Object> mshopDockEsbWMPP063001012ReqEntityMapAppHead = (Map<String, Object>) mshopDockEsbWMPP063001012ReqEntityMapBody.get("AppHead");
        if (mshopDockEsbWMPP063001012ReqEntityMapAppHead != null
        		&& !mshopDockEsbWMPP063001012ReqEntityMapAppHead.isEmpty()
        		&& mshopDockEsbWMPP063001012ReqEntityMapAppHead.size() > 0) {
            super.setMshopDockEsbWMPCommonReqEntityMap(mshopDockEsbWMPP063001012ReqEntityMapAppHead);
        }
        // 查询起始页数
        this.Query_Start_Page = (String) mshopDockEsbWMPP063001012ReqEntityMapBody.get("Query_Start_Page");
        // 每页记录条数
        this.Query_Page_Size = (String) mshopDockEsbWMPP063001012ReqEntityMapBody.get("Query_Page_Size");
        // 保险公司名称
        if (super.isNotEmpty(mshopDockEsbWMPP063001012ReqEntityMapBody.get("Insure_Org_Name"))) {
            this.Insure_Org_Name = (String) mshopDockEsbWMPP063001012ReqEntityMapBody.get("Insure_Org_Name");
        }

        // 保险产品代码
        if (super.isNotEmpty(mshopDockEsbWMPP063001012ReqEntityMapBody.get("Insure_Prod_Cd"))) {
            this.Insure_Prod_Cd = (String) mshopDockEsbWMPP063001012ReqEntityMapBody.get("Insure_Prod_Cd");
        }

        // 保险产品名称
        if (super.isNotEmpty(mshopDockEsbWMPP063001012ReqEntityMapBody.get("Insure_Prod_Name"))) {
            this.Insure_Prod_Name = (String) mshopDockEsbWMPP063001012ReqEntityMapBody.get("Insure_Prod_Name");
        }

        // 产品状态
        if (super.isNotEmpty(mshopDockEsbWMPP063001012ReqEntityMapBody.get("Prod_Status_Cd"))) {
            this.Prod_Status_Cd = (String) mshopDockEsbWMPP063001012ReqEntityMapBody.get("Prod_Status_Cd");
        }

        // 险种大类
        if (super.isNotEmpty(mshopDockEsbWMPP063001012ReqEntityMapBody.get("Insurance_Type"))) {
            this.Insurance_Type = (String) mshopDockEsbWMPP063001012ReqEntityMapBody.get("Insurance_Type");
        }

        // 险种类型
        if (super.isNotEmpty(mshopDockEsbWMPP063001012ReqEntityMapBody.get("Insurance_Type1"))) {
            this.Insurance_Type1 = (String) mshopDockEsbWMPP063001012ReqEntityMapBody.get("Insurance_Type1");
        }

        // 险种细分
        if (super.isNotEmpty(mshopDockEsbWMPP063001012ReqEntityMapBody.get("Insurance_Type2"))) {
            this.Insurance_Type2 = (String) mshopDockEsbWMPP063001012ReqEntityMapBody.get("Insurance_Type2");
        }

        // 是否车险
        if (super.isNotEmpty(mshopDockEsbWMPP063001012ReqEntityMapBody.get("Is_Carins"))) {
            this.Is_Carins = (String) mshopDockEsbWMPP063001012ReqEntityMapBody.get("Is_Carins");
        }

        // 是否借意险
        if (super.isNotEmpty(mshopDockEsbWMPP063001012ReqEntityMapBody.get("Is_Loaninsurance"))) {
            this.Is_Loaninsurance = (String) mshopDockEsbWMPP063001012ReqEntityMapBody.get("Is_Loaninsurance");
        }

        // 被保人投保起始年龄
        if (super.isNotEmpty(mshopDockEsbWMPP063001012ReqEntityMapBody.get("Insured_Start_Age"))) {
            this.Insured_Start_Age = (String) mshopDockEsbWMPP063001012ReqEntityMapBody.get("Insured_Start_Age");
        }

        // 被保人投保终止年龄
        if (super.isNotEmpty(mshopDockEsbWMPP063001012ReqEntityMapBody.get("Insured_End_Age"))) {
            this.Insured_End_Age = (String) mshopDockEsbWMPP063001012ReqEntityMapBody.get("Insured_End_Age");
        }

        // 被保人投保起始年龄单位
        if (super.isNotEmpty(mshopDockEsbWMPP063001012ReqEntityMapBody.get("Insured_Start_Unit"))) {
            this.Insured_Start_Unit = (String) mshopDockEsbWMPP063001012ReqEntityMapBody.get("Insured_Start_Unit");
        }

        // 保障年期
        if (super.isNotEmpty(mshopDockEsbWMPP063001012ReqEntityMapBody.get("Cperiod_Year"))) {
            this.Cperiod_Year = (String) mshopDockEsbWMPP063001012ReqEntityMapBody.get("Cperiod_Year");
        }

        // 缴费年期类型
        if (super.isNotEmpty(mshopDockEsbWMPP063001012ReqEntityMapBody.get("Charge_Types"))) {
            this.Charge_Types = (String) mshopDockEsbWMPP063001012ReqEntityMapBody.get("Charge_Types");
        }

        // 查询类型
        if (super.isNotEmpty(mshopDockEsbWMPP063001012ReqEntityMapBody.get("Query_Type"))) {
            this.Query_Type = (String) mshopDockEsbWMPP063001012ReqEntityMapBody.get("Query_Type");
        }

        // 产品标签
        if (super.isNotEmpty(mshopDockEsbWMPP063001012ReqEntityMapBody.get("Prd_Label"))) {
            this.Prd_Label = (String) mshopDockEsbWMPP063001012ReqEntityMapBody.get("Prd_Label");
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
        if (super.isNotEmpty(this.Prod_Status_Cd) && this.Prod_Status_Cd.length() > 1) {
            super.setMessage("该请求参数Prod_Status_Cd:[" + this.Prod_Status_Cd + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.Insurance_Type) && this.Insurance_Type.length() > 3) {
            super.setMessage("该请求参数Insurance_Type:[" + this.Insurance_Type + "]超过规定最大长度（3位）！");
            return false;
        }
        if (super.isNotEmpty(this.Insurance_Type1) && this.Insurance_Type1.length() > 500) {
            super.setMessage("该请求参数Insurance_Type1:[" + this.Insurance_Type1 + "]超过规定最大长度（500位）！");
            return false;
        }
        if (super.isNotEmpty(this.Insurance_Type2) && this.Insurance_Type2.length() > 500) {
            super.setMessage("该请求参数Insurance_Type2:[" + this.Insurance_Type2 + "]超过规定最大长度（500位）！");
            return false;
        }
        if (super.isNotEmpty(this.Is_Carins) && this.Is_Carins.length() > 1) {
            super.setMessage("该请求参数Is_Carins:[" + this.Is_Carins + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.Is_Loaninsurance) && this.Is_Loaninsurance.length() > 1) {
            super.setMessage("该请求参数Is_Loaninsurance:[" + this.Is_Loaninsurance + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.Insured_Start_Age) && this.Insured_Start_Age.length() > 6) {
            super.setMessage("该请求参数Insured_Start_Age:[" + this.Insured_Start_Age + "]超过规定最大长度（6位）！");
            return false;
        }
        if (super.isNotEmpty(this.Insured_End_Age) && this.Insured_End_Age.length() > 6) {
            super.setMessage("该请求参数Insured_End_Age:[" + this.Insured_End_Age + "]超过规定最大长度（6位）！");
            return false;
        }
        if (super.isNotEmpty(this.Insured_Start_Unit) && this.Insured_Start_Unit.length() > 6) {
            super.setMessage("该请求参数Insured_Start_Unit:[" + this.Insured_Start_Unit + "]超过规定最大长度（6位）！");
            return false;
        }
        if (super.isNotEmpty(this.Cperiod_Year) && this.Cperiod_Year.length() > 6) {
            super.setMessage("该请求参数Cperiod_Year:[" + this.Cperiod_Year + "]超过规定最大长度（6位）！");
            return false;
        }
        if (super.isNotEmpty(this.Charge_Types) && this.Charge_Types.length() > 64) {
            super.setMessage("该请求参数Charge_Types:[" + this.Charge_Types + "]超过规定最大长度（64位）！");
            return false;
        }
        if (super.isNotEmpty(this.Query_Type) && this.Query_Type.length() > 1) {
            super.setMessage("该请求参数Query_Type:[" + this.Query_Type + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.Prd_Label) && this.Prd_Label.length() > 500) {
            super.setMessage("该请求参数Prd_Label:[" + this.Prd_Label + "]超过规定最大长度（500位）！");
            return false;
        }
		return true;
	}

}
