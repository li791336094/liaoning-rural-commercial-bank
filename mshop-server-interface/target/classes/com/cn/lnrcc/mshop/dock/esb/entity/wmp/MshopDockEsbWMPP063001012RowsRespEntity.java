package com.cn.lnrcc.mshop.dock.esb.entity.wmp;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import com.cn.lnrcc.framework.entity.BaseEntity;
import java.util.ArrayList;
import java.util.List;
import com.cn.lnrcc.mshop.dock.esb.entity.wmp.MshopDockEsbWMPP063001012TermRespEntity;

/**
 * @金信微金融--对接服务层--ESB代理--个人财富系统--保险代销业务信息查询--保险产品列表查询--循环体--应答--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-P063001012-保险产品列表查询V1.1.xlsx
 */
public class MshopDockEsbWMPP063001012RowsRespEntity extends BaseEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 保险公司代码 */
    private String Insure_Org_Cd = null;

    /** 保险公司名称 */
    private String Insure_Org_Name = null;

    /** 保险产品代码 */
    private String Insure_Prod_Cd = null;

    /** 保险产品名称 */
    private String Insure_Prod_Name = null;

    /** 保险公司代码名称 */
    private String Insure_Org_Cd_Name = null;

    /** 保险产品代码名称 */
    private String Insure_Prod_Cd_Name = null;

    /** 主附险标识 */
    private String Mainsub_Flag = null;

    /** 是否组合险 */
    private String Iscombined = null;

    /** 是否有方案 */
    private String Isplan = null;

    /** 险种大类 */
    private String Insurance_Type = null;

    /** 险种类型 */
    private String Insurance_Type1 = null;

    /** 险种细分 */
    private String Insurance_Type2 = null;

    /** 产品风险等级 */
    private String Prd_Risklevel = null;

    /** 犹豫期天数 */
    private String Hesitate_Days = null;

    /** 缴费年期类型 */
    private String Charge_Types = null;

    /** 试算方式 */
    private String Trial_Type = null;

    /** 适用重空类型 */
    private String Certificate_Type = null;

    /** 只线下出单标志 */
    private String Offline_Order = null;

    /** 是否车险 */
    private String Is_Carins = null;

    /** 是否借意险 */
    private String Is_Loaninsurance = null;

    /** 产品状态 */
    private String Prod_Status_Cd = null;

    /** 网点销售是否需要双录 */
    private String Is_Doublerecording = null;

    /** 产品标签 */
    private String Prd_Label = null;

    /** 投保人投保起始年龄 */
    private String Policy_Start_Age = null;

    /** 投保人投保终止年龄 */
    private String Policy_End_Age = null;

    /** 被保人投保起始年龄 */
    private String Insured_Start_Age = null;

    /** 被保人投保终止年龄 */
    private String Insured_End_Age = null;

    /** 被保人投保起始年龄单位 */
    private String Insured_Start_Unit = null;

    /** 被保人投保终止年龄单位 */
    private String Insured_End_Unit = null;

    /** 是否为卡单 */
    private String Is_Card_Policy = null;

    /** 是否固定价格产品 */
    private String Is_Lock_Price = null;

    /** 产品价格 */
    private String Unit_Price = null;

    /** 每份保费金额 */
    private String Funits_Price = null;

    /** 起售金额 */
    private String First_Amount = null;

    /** 递增金额 */
    private String Additional_Amount = null;

    /** 期缴代扣签约方式 */
    private String Withhold_Type = null;

    /** 销售渠道 */
    private String Allow_Channel = null;

    /** 试算模板类型 */
    private String Trial_Model = null;

    /** 试算模板编号 */
    private String Busi_Code = null;

    /** 产品总额度 */
    private String Max_Size = null;

    /** 已售额度 */
    private String Sold_Quota = null;

    /** 剩余额度 */
    private String Surplus_Quota = null;

    /** 备注 */
    private String Remarks = null;

    /** 是否可销售 */
    private String Is_Sale = null;

    /** 金信微金融--对接服务层--ESB代理--个人财富系统--保险代销业务信息查询--保险产品列表查询--循环体--应答--实体 */
    private List<MshopDockEsbWMPP063001012TermRespEntity> lstMshopDockEsbWMPP063001012TermRespEntity = new ArrayList<MshopDockEsbWMPP063001012TermRespEntity>();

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
	 * @return 保险公司代码名称
	 */
	public String getInsure_Org_Cd_Name() {
		return this.Insure_Org_Cd_Name;
	}

	/**
	 * @param 保险公司代码名称
	 */
	public void setInsure_Org_Cd_Name(String Insure_Org_Cd_Name) {
		this.Insure_Org_Cd_Name = Insure_Org_Cd_Name;
	}

	/**
	 * @return 保险产品代码名称
	 */
	public String getInsure_Prod_Cd_Name() {
		return this.Insure_Prod_Cd_Name;
	}

	/**
	 * @param 保险产品代码名称
	 */
	public void setInsure_Prod_Cd_Name(String Insure_Prod_Cd_Name) {
		this.Insure_Prod_Cd_Name = Insure_Prod_Cd_Name;
	}

	/**
	 * @return 主附险标识
	 */
	public String getMainsub_Flag() {
		return this.Mainsub_Flag;
	}

	/**
	 * @param 主附险标识
	 */
	public void setMainsub_Flag(String Mainsub_Flag) {
		this.Mainsub_Flag = Mainsub_Flag;
	}

	/**
	 * @return 是否组合险
	 */
	public String getIscombined() {
		return this.Iscombined;
	}

	/**
	 * @param 是否组合险
	 */
	public void setIscombined(String Iscombined) {
		this.Iscombined = Iscombined;
	}

	/**
	 * @return 是否有方案
	 */
	public String getIsplan() {
		return this.Isplan;
	}

	/**
	 * @param 是否有方案
	 */
	public void setIsplan(String Isplan) {
		this.Isplan = Isplan;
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
	 * @return 产品风险等级
	 */
	public String getPrd_Risklevel() {
		return this.Prd_Risklevel;
	}

	/**
	 * @param 产品风险等级
	 */
	public void setPrd_Risklevel(String Prd_Risklevel) {
		this.Prd_Risklevel = Prd_Risklevel;
	}

	/**
	 * @return 犹豫期天数
	 */
	public String getHesitate_Days() {
		return this.Hesitate_Days;
	}

	/**
	 * @param 犹豫期天数
	 */
	public void setHesitate_Days(String Hesitate_Days) {
		this.Hesitate_Days = Hesitate_Days;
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
	 * @return 试算方式
	 */
	public String getTrial_Type() {
		return this.Trial_Type;
	}

	/**
	 * @param 试算方式
	 */
	public void setTrial_Type(String Trial_Type) {
		this.Trial_Type = Trial_Type;
	}

	/**
	 * @return 适用重空类型
	 */
	public String getCertificate_Type() {
		return this.Certificate_Type;
	}

	/**
	 * @param 适用重空类型
	 */
	public void setCertificate_Type(String Certificate_Type) {
		this.Certificate_Type = Certificate_Type;
	}

	/**
	 * @return 只线下出单标志
	 */
	public String getOffline_Order() {
		return this.Offline_Order;
	}

	/**
	 * @param 只线下出单标志
	 */
	public void setOffline_Order(String Offline_Order) {
		this.Offline_Order = Offline_Order;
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
	 * @return 网点销售是否需要双录
	 */
	public String getIs_Doublerecording() {
		return this.Is_Doublerecording;
	}

	/**
	 * @param 网点销售是否需要双录
	 */
	public void setIs_Doublerecording(String Is_Doublerecording) {
		this.Is_Doublerecording = Is_Doublerecording;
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
	 * @return 投保人投保起始年龄
	 */
	public String getPolicy_Start_Age() {
		return this.Policy_Start_Age;
	}

	/**
	 * @param 投保人投保起始年龄
	 */
	public void setPolicy_Start_Age(String Policy_Start_Age) {
		this.Policy_Start_Age = Policy_Start_Age;
	}

	/**
	 * @return 投保人投保终止年龄
	 */
	public String getPolicy_End_Age() {
		return this.Policy_End_Age;
	}

	/**
	 * @param 投保人投保终止年龄
	 */
	public void setPolicy_End_Age(String Policy_End_Age) {
		this.Policy_End_Age = Policy_End_Age;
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
	 * @return 被保人投保终止年龄单位
	 */
	public String getInsured_End_Unit() {
		return this.Insured_End_Unit;
	}

	/**
	 * @param 被保人投保终止年龄单位
	 */
	public void setInsured_End_Unit(String Insured_End_Unit) {
		this.Insured_End_Unit = Insured_End_Unit;
	}

	/**
	 * @return 是否为卡单
	 */
	public String getIs_Card_Policy() {
		return this.Is_Card_Policy;
	}

	/**
	 * @param 是否为卡单
	 */
	public void setIs_Card_Policy(String Is_Card_Policy) {
		this.Is_Card_Policy = Is_Card_Policy;
	}

	/**
	 * @return 是否固定价格产品
	 */
	public String getIs_Lock_Price() {
		return this.Is_Lock_Price;
	}

	/**
	 * @param 是否固定价格产品
	 */
	public void setIs_Lock_Price(String Is_Lock_Price) {
		this.Is_Lock_Price = Is_Lock_Price;
	}

	/**
	 * @return 产品价格
	 */
	public String getUnit_Price() {
		return this.Unit_Price;
	}

	/**
	 * @param 产品价格
	 */
	public void setUnit_Price(String Unit_Price) {
		this.Unit_Price = Unit_Price;
	}

	/**
	 * @return 每份保费金额
	 */
	public String getFunits_Price() {
		return this.Funits_Price;
	}

	/**
	 * @param 每份保费金额
	 */
	public void setFunits_Price(String Funits_Price) {
		this.Funits_Price = Funits_Price;
	}

	/**
	 * @return 起售金额
	 */
	public String getFirst_Amount() {
		return this.First_Amount;
	}

	/**
	 * @param 起售金额
	 */
	public void setFirst_Amount(String First_Amount) {
		this.First_Amount = First_Amount;
	}

	/**
	 * @return 递增金额
	 */
	public String getAdditional_Amount() {
		return this.Additional_Amount;
	}

	/**
	 * @param 递增金额
	 */
	public void setAdditional_Amount(String Additional_Amount) {
		this.Additional_Amount = Additional_Amount;
	}

	/**
	 * @return 期缴代扣签约方式
	 */
	public String getWithhold_Type() {
		return this.Withhold_Type;
	}

	/**
	 * @param 期缴代扣签约方式
	 */
	public void setWithhold_Type(String Withhold_Type) {
		this.Withhold_Type = Withhold_Type;
	}

	/**
	 * @return 销售渠道
	 */
	public String getAllow_Channel() {
		return this.Allow_Channel;
	}

	/**
	 * @param 销售渠道
	 */
	public void setAllow_Channel(String Allow_Channel) {
		this.Allow_Channel = Allow_Channel;
	}

	/**
	 * @return 试算模板类型
	 */
	public String getTrial_Model() {
		return this.Trial_Model;
	}

	/**
	 * @param 试算模板类型
	 */
	public void setTrial_Model(String Trial_Model) {
		this.Trial_Model = Trial_Model;
	}

	/**
	 * @return 试算模板编号
	 */
	public String getBusi_Code() {
		return this.Busi_Code;
	}

	/**
	 * @param 试算模板编号
	 */
	public void setBusi_Code(String Busi_Code) {
		this.Busi_Code = Busi_Code;
	}

	/**
	 * @return 产品总额度
	 */
	public String getMax_Size() {
		return this.Max_Size;
	}

	/**
	 * @param 产品总额度
	 */
	public void setMax_Size(String Max_Size) {
		this.Max_Size = Max_Size;
	}

	/**
	 * @return 已售额度
	 */
	public String getSold_Quota() {
		return this.Sold_Quota;
	}

	/**
	 * @param 已售额度
	 */
	public void setSold_Quota(String Sold_Quota) {
		this.Sold_Quota = Sold_Quota;
	}

	/**
	 * @return 剩余额度
	 */
	public String getSurplus_Quota() {
		return this.Surplus_Quota;
	}

	/**
	 * @param 剩余额度
	 */
	public void setSurplus_Quota(String Surplus_Quota) {
		this.Surplus_Quota = Surplus_Quota;
	}

	/**
	 * @return 备注
	 */
	public String getRemarks() {
		return this.Remarks;
	}

	/**
	 * @param 备注
	 */
	public void setRemarks(String Remarks) {
		this.Remarks = Remarks;
	}

	/**
	 * @return 是否可销售
	 */
	public String getIs_Sale() {
		return this.Is_Sale;
	}

	/**
	 * @param 是否可销售
	 */
	public void setIs_Sale(String Is_Sale) {
		this.Is_Sale = Is_Sale;
	}

	/**
	 * @return 金信微金融--对接服务层--ESB代理--个人财富系统--保险代销业务信息查询--保险产品列表查询--循环体--应答--实体
	 */
	public List<MshopDockEsbWMPP063001012TermRespEntity> getLstMshopDockEsbWMPP063001012TermRespEntity() {
		return this.lstMshopDockEsbWMPP063001012TermRespEntity;
	}

	/**
	 * @param 金信微金融--对接服务层--ESB代理--个人财富系统--保险代销业务信息查询--保险产品列表查询--循环体--应答--实体
	 */
	public void setLstMshopDockEsbWMPP063001012TermRespEntity(List<MshopDockEsbWMPP063001012TermRespEntity> lstMshopDockEsbWMPP063001012TermRespEntity) {
		this.lstMshopDockEsbWMPP063001012TermRespEntity = lstMshopDockEsbWMPP063001012TermRespEntity;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbWMPP063001012RowsRespEntityMap() {

		Map<String, Object> mshopDockEsbWMPP063001012RowsRespEntityMap = new HashMap<String, Object>();
        // 保险公司代码
        if (super.isNotEmpty(this.Insure_Org_Cd)) {
            mshopDockEsbWMPP063001012RowsRespEntityMap.put("Insure_Org_Cd", this.Insure_Org_Cd);
        }
        // 保险公司名称
        if (super.isNotEmpty(this.Insure_Org_Name)) {
            mshopDockEsbWMPP063001012RowsRespEntityMap.put("Insure_Org_Name", this.Insure_Org_Name);
        }
        // 保险产品代码
        if (super.isNotEmpty(this.Insure_Prod_Cd)) {
            mshopDockEsbWMPP063001012RowsRespEntityMap.put("Insure_Prod_Cd", this.Insure_Prod_Cd);
        }
        // 保险产品名称
        if (super.isNotEmpty(this.Insure_Prod_Name)) {
            mshopDockEsbWMPP063001012RowsRespEntityMap.put("Insure_Prod_Name", this.Insure_Prod_Name);
        }
        // 保险公司代码名称
        if (super.isNotEmpty(this.Insure_Org_Cd_Name)) {
            mshopDockEsbWMPP063001012RowsRespEntityMap.put("Insure_Org_Cd_Name", this.Insure_Org_Cd_Name);
        }
        // 保险产品代码名称
        if (super.isNotEmpty(this.Insure_Prod_Cd_Name)) {
            mshopDockEsbWMPP063001012RowsRespEntityMap.put("Insure_Prod_Cd_Name", this.Insure_Prod_Cd_Name);
        }
        // 主附险标识
        if (super.isNotEmpty(this.Mainsub_Flag)) {
            mshopDockEsbWMPP063001012RowsRespEntityMap.put("Mainsub_Flag", this.Mainsub_Flag);
        }
        // 是否组合险
        if (super.isNotEmpty(this.Iscombined)) {
            mshopDockEsbWMPP063001012RowsRespEntityMap.put("Iscombined", this.Iscombined);
        }
        // 是否有方案
        if (super.isNotEmpty(this.Isplan)) {
            mshopDockEsbWMPP063001012RowsRespEntityMap.put("Isplan", this.Isplan);
        }
        // 险种大类
        if (super.isNotEmpty(this.Insurance_Type)) {
            mshopDockEsbWMPP063001012RowsRespEntityMap.put("Insurance_Type", this.Insurance_Type);
        }
        // 险种类型
        if (super.isNotEmpty(this.Insurance_Type1)) {
            mshopDockEsbWMPP063001012RowsRespEntityMap.put("Insurance_Type1", this.Insurance_Type1);
        }
        // 险种细分
        if (super.isNotEmpty(this.Insurance_Type2)) {
            mshopDockEsbWMPP063001012RowsRespEntityMap.put("Insurance_Type2", this.Insurance_Type2);
        }
        // 产品风险等级
        if (super.isNotEmpty(this.Prd_Risklevel)) {
            mshopDockEsbWMPP063001012RowsRespEntityMap.put("Prd_Risklevel", this.Prd_Risklevel);
        }
        // 犹豫期天数
        if (super.isNotEmpty(this.Hesitate_Days)) {
            mshopDockEsbWMPP063001012RowsRespEntityMap.put("Hesitate_Days", this.Hesitate_Days);
        }
        // 缴费年期类型
        if (super.isNotEmpty(this.Charge_Types)) {
            mshopDockEsbWMPP063001012RowsRespEntityMap.put("Charge_Types", this.Charge_Types);
        }
        // 试算方式
        if (super.isNotEmpty(this.Trial_Type)) {
            mshopDockEsbWMPP063001012RowsRespEntityMap.put("Trial_Type", this.Trial_Type);
        }
        // 适用重空类型
        if (super.isNotEmpty(this.Certificate_Type)) {
            mshopDockEsbWMPP063001012RowsRespEntityMap.put("Certificate_Type", this.Certificate_Type);
        }
        // 只线下出单标志
        if (super.isNotEmpty(this.Offline_Order)) {
            mshopDockEsbWMPP063001012RowsRespEntityMap.put("Offline_Order", this.Offline_Order);
        }
        // 是否车险
        if (super.isNotEmpty(this.Is_Carins)) {
            mshopDockEsbWMPP063001012RowsRespEntityMap.put("Is_Carins", this.Is_Carins);
        }
        // 是否借意险
        if (super.isNotEmpty(this.Is_Loaninsurance)) {
            mshopDockEsbWMPP063001012RowsRespEntityMap.put("Is_Loaninsurance", this.Is_Loaninsurance);
        }
        // 产品状态
        if (super.isNotEmpty(this.Prod_Status_Cd)) {
            mshopDockEsbWMPP063001012RowsRespEntityMap.put("Prod_Status_Cd", this.Prod_Status_Cd);
        }
        // 网点销售是否需要双录
        if (super.isNotEmpty(this.Is_Doublerecording)) {
            mshopDockEsbWMPP063001012RowsRespEntityMap.put("Is_Doublerecording", this.Is_Doublerecording);
        }
        // 产品标签
        if (super.isNotEmpty(this.Prd_Label)) {
            mshopDockEsbWMPP063001012RowsRespEntityMap.put("Prd_Label", this.Prd_Label);
        }
        // 投保人投保起始年龄
        if (super.isNotEmpty(this.Policy_Start_Age)) {
            mshopDockEsbWMPP063001012RowsRespEntityMap.put("Policy_Start_Age", this.Policy_Start_Age);
        }
        // 投保人投保终止年龄
        if (super.isNotEmpty(this.Policy_End_Age)) {
            mshopDockEsbWMPP063001012RowsRespEntityMap.put("Policy_End_Age", this.Policy_End_Age);
        }
        // 被保人投保起始年龄
        if (super.isNotEmpty(this.Insured_Start_Age)) {
            mshopDockEsbWMPP063001012RowsRespEntityMap.put("Insured_Start_Age", this.Insured_Start_Age);
        }
        // 被保人投保终止年龄
        if (super.isNotEmpty(this.Insured_End_Age)) {
            mshopDockEsbWMPP063001012RowsRespEntityMap.put("Insured_End_Age", this.Insured_End_Age);
        }
        // 被保人投保起始年龄单位
        if (super.isNotEmpty(this.Insured_Start_Unit)) {
            mshopDockEsbWMPP063001012RowsRespEntityMap.put("Insured_Start_Unit", this.Insured_Start_Unit);
        }
        // 被保人投保终止年龄单位
        if (super.isNotEmpty(this.Insured_End_Unit)) {
            mshopDockEsbWMPP063001012RowsRespEntityMap.put("Insured_End_Unit", this.Insured_End_Unit);
        }
        // 是否为卡单
        if (super.isNotEmpty(this.Is_Card_Policy)) {
            mshopDockEsbWMPP063001012RowsRespEntityMap.put("Is_Card_Policy", this.Is_Card_Policy);
        }
        // 是否固定价格产品
        if (super.isNotEmpty(this.Is_Lock_Price)) {
            mshopDockEsbWMPP063001012RowsRespEntityMap.put("Is_Lock_Price", this.Is_Lock_Price);
        }
        // 产品价格
        if (super.isNotEmpty(this.Unit_Price)) {
            mshopDockEsbWMPP063001012RowsRespEntityMap.put("Unit_Price", this.Unit_Price);
        }
        // 每份保费金额
        if (super.isNotEmpty(this.Funits_Price)) {
            mshopDockEsbWMPP063001012RowsRespEntityMap.put("Funits_Price", this.Funits_Price);
        }
        // 起售金额
        if (super.isNotEmpty(this.First_Amount)) {
            mshopDockEsbWMPP063001012RowsRespEntityMap.put("First_Amount", this.First_Amount);
        }
        // 递增金额
        if (super.isNotEmpty(this.Additional_Amount)) {
            mshopDockEsbWMPP063001012RowsRespEntityMap.put("Additional_Amount", this.Additional_Amount);
        }
        // 期缴代扣签约方式
        if (super.isNotEmpty(this.Withhold_Type)) {
            mshopDockEsbWMPP063001012RowsRespEntityMap.put("Withhold_Type", this.Withhold_Type);
        }
        // 销售渠道
        if (super.isNotEmpty(this.Allow_Channel)) {
            mshopDockEsbWMPP063001012RowsRespEntityMap.put("Allow_Channel", this.Allow_Channel);
        }
        // 试算模板类型
        if (super.isNotEmpty(this.Trial_Model)) {
            mshopDockEsbWMPP063001012RowsRespEntityMap.put("Trial_Model", this.Trial_Model);
        }
        // 试算模板编号
        if (super.isNotEmpty(this.Busi_Code)) {
            mshopDockEsbWMPP063001012RowsRespEntityMap.put("Busi_Code", this.Busi_Code);
        }
        // 产品总额度
        if (super.isNotEmpty(this.Max_Size)) {
            mshopDockEsbWMPP063001012RowsRespEntityMap.put("Max_Size", this.Max_Size);
        }
        // 已售额度
        if (super.isNotEmpty(this.Sold_Quota)) {
            mshopDockEsbWMPP063001012RowsRespEntityMap.put("Sold_Quota", this.Sold_Quota);
        }
        // 剩余额度
        if (super.isNotEmpty(this.Surplus_Quota)) {
            mshopDockEsbWMPP063001012RowsRespEntityMap.put("Surplus_Quota", this.Surplus_Quota);
        }
        // 备注
        if (super.isNotEmpty(this.Remarks)) {
            mshopDockEsbWMPP063001012RowsRespEntityMap.put("Remarks", this.Remarks);
        }
        // 是否可销售
        if (super.isNotEmpty(this.Is_Sale)) {
            mshopDockEsbWMPP063001012RowsRespEntityMap.put("Is_Sale", this.Is_Sale);
        }
        // 金信微金融--对接服务层--ESB代理--个人财富系统--保险代销业务信息查询--保险产品列表查询--循环体--应答--实体
        if (super.isNotEmpty(this.lstMshopDockEsbWMPP063001012TermRespEntity) && this.lstMshopDockEsbWMPP063001012TermRespEntity.size() > 0) {
            List<Map<String, Object>> Term = new ArrayList<Map<String, Object>>();
            for (MshopDockEsbWMPP063001012TermRespEntity mshopDockEsbWMPP063001012TermRespEntity : this.lstMshopDockEsbWMPP063001012TermRespEntity) {
                Term.add(mshopDockEsbWMPP063001012TermRespEntity.getMshopDockEsbWMPP063001012TermRespEntityMap());
            }
             mshopDockEsbWMPP063001012RowsRespEntityMap.put("Term", Term);
        }
		return mshopDockEsbWMPP063001012RowsRespEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbWMPP063001012RowsRespEntityMap(Map<String, Object> mshopDockEsbWMPP063001012RowsRespEntityMap) {

        // 保险公司代码
        if (super.isNotEmpty(mshopDockEsbWMPP063001012RowsRespEntityMap.get("Insure_Org_Cd"))) {
            this.Insure_Org_Cd = (String) mshopDockEsbWMPP063001012RowsRespEntityMap.get("Insure_Org_Cd");
        }

        // 保险公司名称
        if (super.isNotEmpty(mshopDockEsbWMPP063001012RowsRespEntityMap.get("Insure_Org_Name"))) {
            this.Insure_Org_Name = (String) mshopDockEsbWMPP063001012RowsRespEntityMap.get("Insure_Org_Name");
        }

        // 保险产品代码
        if (super.isNotEmpty(mshopDockEsbWMPP063001012RowsRespEntityMap.get("Insure_Prod_Cd"))) {
            this.Insure_Prod_Cd = (String) mshopDockEsbWMPP063001012RowsRespEntityMap.get("Insure_Prod_Cd");
        }

        // 保险产品名称
        if (super.isNotEmpty(mshopDockEsbWMPP063001012RowsRespEntityMap.get("Insure_Prod_Name"))) {
            this.Insure_Prod_Name = (String) mshopDockEsbWMPP063001012RowsRespEntityMap.get("Insure_Prod_Name");
        }

        // 保险公司代码名称
        if (super.isNotEmpty(mshopDockEsbWMPP063001012RowsRespEntityMap.get("Insure_Org_Cd_Name"))) {
            this.Insure_Org_Cd_Name = (String) mshopDockEsbWMPP063001012RowsRespEntityMap.get("Insure_Org_Cd_Name");
        }

        // 保险产品代码名称
        if (super.isNotEmpty(mshopDockEsbWMPP063001012RowsRespEntityMap.get("Insure_Prod_Cd_Name"))) {
            this.Insure_Prod_Cd_Name = (String) mshopDockEsbWMPP063001012RowsRespEntityMap.get("Insure_Prod_Cd_Name");
        }

        // 主附险标识
        if (super.isNotEmpty(mshopDockEsbWMPP063001012RowsRespEntityMap.get("Mainsub_Flag"))) {
            this.Mainsub_Flag = (String) mshopDockEsbWMPP063001012RowsRespEntityMap.get("Mainsub_Flag");
        }

        // 是否组合险
        if (super.isNotEmpty(mshopDockEsbWMPP063001012RowsRespEntityMap.get("Iscombined"))) {
            this.Iscombined = (String) mshopDockEsbWMPP063001012RowsRespEntityMap.get("Iscombined");
        }

        // 是否有方案
        if (super.isNotEmpty(mshopDockEsbWMPP063001012RowsRespEntityMap.get("Isplan"))) {
            this.Isplan = (String) mshopDockEsbWMPP063001012RowsRespEntityMap.get("Isplan");
        }

        // 险种大类
        if (super.isNotEmpty(mshopDockEsbWMPP063001012RowsRespEntityMap.get("Insurance_Type"))) {
            this.Insurance_Type = (String) mshopDockEsbWMPP063001012RowsRespEntityMap.get("Insurance_Type");
        }

        // 险种类型
        if (super.isNotEmpty(mshopDockEsbWMPP063001012RowsRespEntityMap.get("Insurance_Type1"))) {
            this.Insurance_Type1 = (String) mshopDockEsbWMPP063001012RowsRespEntityMap.get("Insurance_Type1");
        }

        // 险种细分
        if (super.isNotEmpty(mshopDockEsbWMPP063001012RowsRespEntityMap.get("Insurance_Type2"))) {
            this.Insurance_Type2 = (String) mshopDockEsbWMPP063001012RowsRespEntityMap.get("Insurance_Type2");
        }

        // 产品风险等级
        if (super.isNotEmpty(mshopDockEsbWMPP063001012RowsRespEntityMap.get("Prd_Risklevel"))) {
            this.Prd_Risklevel = (String) mshopDockEsbWMPP063001012RowsRespEntityMap.get("Prd_Risklevel");
        }

        // 犹豫期天数
        if (super.isNotEmpty(mshopDockEsbWMPP063001012RowsRespEntityMap.get("Hesitate_Days"))) {
            this.Hesitate_Days = (String) mshopDockEsbWMPP063001012RowsRespEntityMap.get("Hesitate_Days");
        }

        // 缴费年期类型
        if (super.isNotEmpty(mshopDockEsbWMPP063001012RowsRespEntityMap.get("Charge_Types"))) {
            this.Charge_Types = (String) mshopDockEsbWMPP063001012RowsRespEntityMap.get("Charge_Types");
        }

        // 试算方式
        if (super.isNotEmpty(mshopDockEsbWMPP063001012RowsRespEntityMap.get("Trial_Type"))) {
            this.Trial_Type = (String) mshopDockEsbWMPP063001012RowsRespEntityMap.get("Trial_Type");
        }

        // 适用重空类型
        if (super.isNotEmpty(mshopDockEsbWMPP063001012RowsRespEntityMap.get("Certificate_Type"))) {
            this.Certificate_Type = (String) mshopDockEsbWMPP063001012RowsRespEntityMap.get("Certificate_Type");
        }

        // 只线下出单标志
        if (super.isNotEmpty(mshopDockEsbWMPP063001012RowsRespEntityMap.get("Offline_Order"))) {
            this.Offline_Order = (String) mshopDockEsbWMPP063001012RowsRespEntityMap.get("Offline_Order");
        }

        // 是否车险
        if (super.isNotEmpty(mshopDockEsbWMPP063001012RowsRespEntityMap.get("Is_Carins"))) {
            this.Is_Carins = (String) mshopDockEsbWMPP063001012RowsRespEntityMap.get("Is_Carins");
        }

        // 是否借意险
        if (super.isNotEmpty(mshopDockEsbWMPP063001012RowsRespEntityMap.get("Is_Loaninsurance"))) {
            this.Is_Loaninsurance = (String) mshopDockEsbWMPP063001012RowsRespEntityMap.get("Is_Loaninsurance");
        }

        // 产品状态
        if (super.isNotEmpty(mshopDockEsbWMPP063001012RowsRespEntityMap.get("Prod_Status_Cd"))) {
            this.Prod_Status_Cd = (String) mshopDockEsbWMPP063001012RowsRespEntityMap.get("Prod_Status_Cd");
        }

        // 网点销售是否需要双录
        if (super.isNotEmpty(mshopDockEsbWMPP063001012RowsRespEntityMap.get("Is_Doublerecording"))) {
            this.Is_Doublerecording = (String) mshopDockEsbWMPP063001012RowsRespEntityMap.get("Is_Doublerecording");
        }

        // 产品标签
        if (super.isNotEmpty(mshopDockEsbWMPP063001012RowsRespEntityMap.get("Prd_Label"))) {
            this.Prd_Label = (String) mshopDockEsbWMPP063001012RowsRespEntityMap.get("Prd_Label");
        }

        // 投保人投保起始年龄
        if (super.isNotEmpty(mshopDockEsbWMPP063001012RowsRespEntityMap.get("Policy_Start_Age"))) {
            this.Policy_Start_Age = (String) mshopDockEsbWMPP063001012RowsRespEntityMap.get("Policy_Start_Age");
        }

        // 投保人投保终止年龄
        if (super.isNotEmpty(mshopDockEsbWMPP063001012RowsRespEntityMap.get("Policy_End_Age"))) {
            this.Policy_End_Age = (String) mshopDockEsbWMPP063001012RowsRespEntityMap.get("Policy_End_Age");
        }

        // 被保人投保起始年龄
        if (super.isNotEmpty(mshopDockEsbWMPP063001012RowsRespEntityMap.get("Insured_Start_Age"))) {
            this.Insured_Start_Age = (String) mshopDockEsbWMPP063001012RowsRespEntityMap.get("Insured_Start_Age");
        }

        // 被保人投保终止年龄
        if (super.isNotEmpty(mshopDockEsbWMPP063001012RowsRespEntityMap.get("Insured_End_Age"))) {
            this.Insured_End_Age = (String) mshopDockEsbWMPP063001012RowsRespEntityMap.get("Insured_End_Age");
        }

        // 被保人投保起始年龄单位
        if (super.isNotEmpty(mshopDockEsbWMPP063001012RowsRespEntityMap.get("Insured_Start_Unit"))) {
            this.Insured_Start_Unit = (String) mshopDockEsbWMPP063001012RowsRespEntityMap.get("Insured_Start_Unit");
        }

        // 被保人投保终止年龄单位
        if (super.isNotEmpty(mshopDockEsbWMPP063001012RowsRespEntityMap.get("Insured_End_Unit"))) {
            this.Insured_End_Unit = (String) mshopDockEsbWMPP063001012RowsRespEntityMap.get("Insured_End_Unit");
        }

        // 是否为卡单
        if (super.isNotEmpty(mshopDockEsbWMPP063001012RowsRespEntityMap.get("Is_Card_Policy"))) {
            this.Is_Card_Policy = (String) mshopDockEsbWMPP063001012RowsRespEntityMap.get("Is_Card_Policy");
        }

        // 是否固定价格产品
        if (super.isNotEmpty(mshopDockEsbWMPP063001012RowsRespEntityMap.get("Is_Lock_Price"))) {
            this.Is_Lock_Price = (String) mshopDockEsbWMPP063001012RowsRespEntityMap.get("Is_Lock_Price");
        }

        // 产品价格
        if (super.isNotEmpty(mshopDockEsbWMPP063001012RowsRespEntityMap.get("Unit_Price"))) {
            this.Unit_Price = (String) mshopDockEsbWMPP063001012RowsRespEntityMap.get("Unit_Price");
        }

        // 每份保费金额
        if (super.isNotEmpty(mshopDockEsbWMPP063001012RowsRespEntityMap.get("Funits_Price"))) {
            this.Funits_Price = (String) mshopDockEsbWMPP063001012RowsRespEntityMap.get("Funits_Price");
        }

        // 起售金额
        if (super.isNotEmpty(mshopDockEsbWMPP063001012RowsRespEntityMap.get("First_Amount"))) {
            this.First_Amount = (String) mshopDockEsbWMPP063001012RowsRespEntityMap.get("First_Amount");
        }

        // 递增金额
        if (super.isNotEmpty(mshopDockEsbWMPP063001012RowsRespEntityMap.get("Additional_Amount"))) {
            this.Additional_Amount = (String) mshopDockEsbWMPP063001012RowsRespEntityMap.get("Additional_Amount");
        }

        // 期缴代扣签约方式
        if (super.isNotEmpty(mshopDockEsbWMPP063001012RowsRespEntityMap.get("Withhold_Type"))) {
            this.Withhold_Type = (String) mshopDockEsbWMPP063001012RowsRespEntityMap.get("Withhold_Type");
        }

        // 销售渠道
        if (super.isNotEmpty(mshopDockEsbWMPP063001012RowsRespEntityMap.get("Allow_Channel"))) {
            this.Allow_Channel = (String) mshopDockEsbWMPP063001012RowsRespEntityMap.get("Allow_Channel");
        }

        // 试算模板类型
        if (super.isNotEmpty(mshopDockEsbWMPP063001012RowsRespEntityMap.get("Trial_Model"))) {
            this.Trial_Model = (String) mshopDockEsbWMPP063001012RowsRespEntityMap.get("Trial_Model");
        }

        // 试算模板编号
        if (super.isNotEmpty(mshopDockEsbWMPP063001012RowsRespEntityMap.get("Busi_Code"))) {
            this.Busi_Code = (String) mshopDockEsbWMPP063001012RowsRespEntityMap.get("Busi_Code");
        }

        // 产品总额度
        if (super.isNotEmpty(mshopDockEsbWMPP063001012RowsRespEntityMap.get("Max_Size"))) {
            this.Max_Size = (String) mshopDockEsbWMPP063001012RowsRespEntityMap.get("Max_Size");
        }

        // 已售额度
        if (super.isNotEmpty(mshopDockEsbWMPP063001012RowsRespEntityMap.get("Sold_Quota"))) {
            this.Sold_Quota = (String) mshopDockEsbWMPP063001012RowsRespEntityMap.get("Sold_Quota");
        }

        // 剩余额度
        if (super.isNotEmpty(mshopDockEsbWMPP063001012RowsRespEntityMap.get("Surplus_Quota"))) {
            this.Surplus_Quota = (String) mshopDockEsbWMPP063001012RowsRespEntityMap.get("Surplus_Quota");
        }

        // 备注
        if (super.isNotEmpty(mshopDockEsbWMPP063001012RowsRespEntityMap.get("Remarks"))) {
            this.Remarks = (String) mshopDockEsbWMPP063001012RowsRespEntityMap.get("Remarks");
        }

        // 是否可销售
        if (super.isNotEmpty(mshopDockEsbWMPP063001012RowsRespEntityMap.get("Is_Sale"))) {
            this.Is_Sale = (String) mshopDockEsbWMPP063001012RowsRespEntityMap.get("Is_Sale");
        }

        // 金信微金融--对接服务层--ESB代理--个人财富系统--保险代销业务信息查询--保险产品列表查询--循环体--应答--实体
        if (super.isNotEmpty(mshopDockEsbWMPP063001012RowsRespEntityMap.get("Term"))) {
            List<Map<String, Object>> Term = (List<Map<String, Object>>) mshopDockEsbWMPP063001012RowsRespEntityMap.get("Term");
            List<MshopDockEsbWMPP063001012TermRespEntity> lstMshopDockEsbWMPP063001012TermRespEntity = new ArrayList<MshopDockEsbWMPP063001012TermRespEntity>();
            for (Map<String, Object> lstMshopDockEsbWMPP063001012TermRespEntityMap: Term) {
                MshopDockEsbWMPP063001012TermRespEntity mshopDockEsbWMPP063001012TermRespEntity = new MshopDockEsbWMPP063001012TermRespEntity();
                mshopDockEsbWMPP063001012TermRespEntity.setMshopDockEsbWMPP063001012TermRespEntityMap(lstMshopDockEsbWMPP063001012TermRespEntityMap);
                lstMshopDockEsbWMPP063001012TermRespEntity.add(mshopDockEsbWMPP063001012TermRespEntity);
            }
            this.lstMshopDockEsbWMPP063001012TermRespEntity = lstMshopDockEsbWMPP063001012TermRespEntity;
        }

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbWMPP063001012RowsRespEntity(MshopDockEsbWMPP063001012RowsRespEntity mshopDockEsbWMPP063001012RowsRespEntity) {

        // 保险公司代码
        this.Insure_Org_Cd = mshopDockEsbWMPP063001012RowsRespEntity.getInsure_Org_Cd();

        // 保险公司名称
        this.Insure_Org_Name = mshopDockEsbWMPP063001012RowsRespEntity.getInsure_Org_Name();

        // 保险产品代码
        this.Insure_Prod_Cd = mshopDockEsbWMPP063001012RowsRespEntity.getInsure_Prod_Cd();

        // 保险产品名称
        this.Insure_Prod_Name = mshopDockEsbWMPP063001012RowsRespEntity.getInsure_Prod_Name();

        // 保险公司代码名称
        this.Insure_Org_Cd_Name = mshopDockEsbWMPP063001012RowsRespEntity.getInsure_Org_Cd_Name();

        // 保险产品代码名称
        this.Insure_Prod_Cd_Name = mshopDockEsbWMPP063001012RowsRespEntity.getInsure_Prod_Cd_Name();

        // 主附险标识
        this.Mainsub_Flag = mshopDockEsbWMPP063001012RowsRespEntity.getMainsub_Flag();

        // 是否组合险
        this.Iscombined = mshopDockEsbWMPP063001012RowsRespEntity.getIscombined();

        // 是否有方案
        this.Isplan = mshopDockEsbWMPP063001012RowsRespEntity.getIsplan();

        // 险种大类
        this.Insurance_Type = mshopDockEsbWMPP063001012RowsRespEntity.getInsurance_Type();

        // 险种类型
        this.Insurance_Type1 = mshopDockEsbWMPP063001012RowsRespEntity.getInsurance_Type1();

        // 险种细分
        this.Insurance_Type2 = mshopDockEsbWMPP063001012RowsRespEntity.getInsurance_Type2();

        // 产品风险等级
        this.Prd_Risklevel = mshopDockEsbWMPP063001012RowsRespEntity.getPrd_Risklevel();

        // 犹豫期天数
        this.Hesitate_Days = mshopDockEsbWMPP063001012RowsRespEntity.getHesitate_Days();

        // 缴费年期类型
        this.Charge_Types = mshopDockEsbWMPP063001012RowsRespEntity.getCharge_Types();

        // 试算方式
        this.Trial_Type = mshopDockEsbWMPP063001012RowsRespEntity.getTrial_Type();

        // 适用重空类型
        this.Certificate_Type = mshopDockEsbWMPP063001012RowsRespEntity.getCertificate_Type();

        // 只线下出单标志
        this.Offline_Order = mshopDockEsbWMPP063001012RowsRespEntity.getOffline_Order();

        // 是否车险
        this.Is_Carins = mshopDockEsbWMPP063001012RowsRespEntity.getIs_Carins();

        // 是否借意险
        this.Is_Loaninsurance = mshopDockEsbWMPP063001012RowsRespEntity.getIs_Loaninsurance();

        // 产品状态
        this.Prod_Status_Cd = mshopDockEsbWMPP063001012RowsRespEntity.getProd_Status_Cd();

        // 网点销售是否需要双录
        this.Is_Doublerecording = mshopDockEsbWMPP063001012RowsRespEntity.getIs_Doublerecording();

        // 产品标签
        this.Prd_Label = mshopDockEsbWMPP063001012RowsRespEntity.getPrd_Label();

        // 投保人投保起始年龄
        this.Policy_Start_Age = mshopDockEsbWMPP063001012RowsRespEntity.getPolicy_Start_Age();

        // 投保人投保终止年龄
        this.Policy_End_Age = mshopDockEsbWMPP063001012RowsRespEntity.getPolicy_End_Age();

        // 被保人投保起始年龄
        this.Insured_Start_Age = mshopDockEsbWMPP063001012RowsRespEntity.getInsured_Start_Age();

        // 被保人投保终止年龄
        this.Insured_End_Age = mshopDockEsbWMPP063001012RowsRespEntity.getInsured_End_Age();

        // 被保人投保起始年龄单位
        this.Insured_Start_Unit = mshopDockEsbWMPP063001012RowsRespEntity.getInsured_Start_Unit();

        // 被保人投保终止年龄单位
        this.Insured_End_Unit = mshopDockEsbWMPP063001012RowsRespEntity.getInsured_End_Unit();

        // 是否为卡单
        this.Is_Card_Policy = mshopDockEsbWMPP063001012RowsRespEntity.getIs_Card_Policy();

        // 是否固定价格产品
        this.Is_Lock_Price = mshopDockEsbWMPP063001012RowsRespEntity.getIs_Lock_Price();

        // 产品价格
        this.Unit_Price = mshopDockEsbWMPP063001012RowsRespEntity.getUnit_Price();

        // 每份保费金额
        this.Funits_Price = mshopDockEsbWMPP063001012RowsRespEntity.getFunits_Price();

        // 起售金额
        this.First_Amount = mshopDockEsbWMPP063001012RowsRespEntity.getFirst_Amount();

        // 递增金额
        this.Additional_Amount = mshopDockEsbWMPP063001012RowsRespEntity.getAdditional_Amount();

        // 期缴代扣签约方式
        this.Withhold_Type = mshopDockEsbWMPP063001012RowsRespEntity.getWithhold_Type();

        // 销售渠道
        this.Allow_Channel = mshopDockEsbWMPP063001012RowsRespEntity.getAllow_Channel();

        // 试算模板类型
        this.Trial_Model = mshopDockEsbWMPP063001012RowsRespEntity.getTrial_Model();

        // 试算模板编号
        this.Busi_Code = mshopDockEsbWMPP063001012RowsRespEntity.getBusi_Code();

        // 产品总额度
        this.Max_Size = mshopDockEsbWMPP063001012RowsRespEntity.getMax_Size();

        // 已售额度
        this.Sold_Quota = mshopDockEsbWMPP063001012RowsRespEntity.getSold_Quota();

        // 剩余额度
        this.Surplus_Quota = mshopDockEsbWMPP063001012RowsRespEntity.getSurplus_Quota();

        // 备注
        this.Remarks = mshopDockEsbWMPP063001012RowsRespEntity.getRemarks();

        // 是否可销售
        this.Is_Sale = mshopDockEsbWMPP063001012RowsRespEntity.getIs_Sale();

        // 金信微金融--对接服务层--ESB代理--个人财富系统--保险代销业务信息查询--保险产品列表查询--循环体--应答--实体
        this.lstMshopDockEsbWMPP063001012TermRespEntity = mshopDockEsbWMPP063001012RowsRespEntity.getLstMshopDockEsbWMPP063001012TermRespEntity();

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
        if (super.isNotEmpty(this.Insure_Org_Cd_Name) && this.Insure_Org_Cd_Name.length() > 500) {
            super.setMessage("该请求参数Insure_Org_Cd_Name:[" + this.Insure_Org_Cd_Name + "]超过规定最大长度（500位）！");
            return false;
        }
        if (super.isNotEmpty(this.Insure_Prod_Cd_Name) && this.Insure_Prod_Cd_Name.length() > 500) {
            super.setMessage("该请求参数Insure_Prod_Cd_Name:[" + this.Insure_Prod_Cd_Name + "]超过规定最大长度（500位）！");
            return false;
        }
        if (super.isNotEmpty(this.Mainsub_Flag) && this.Mainsub_Flag.length() > 1) {
            super.setMessage("该请求参数Mainsub_Flag:[" + this.Mainsub_Flag + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.Iscombined) && this.Iscombined.length() > 1) {
            super.setMessage("该请求参数Iscombined:[" + this.Iscombined + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.Isplan) && this.Isplan.length() > 1) {
            super.setMessage("该请求参数Isplan:[" + this.Isplan + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.Insurance_Type) && this.Insurance_Type.length() > 3) {
            super.setMessage("该请求参数Insurance_Type:[" + this.Insurance_Type + "]超过规定最大长度（3位）！");
            return false;
        }
        if (super.isNotEmpty(this.Insurance_Type1) && this.Insurance_Type1.length() > 6) {
            super.setMessage("该请求参数Insurance_Type1:[" + this.Insurance_Type1 + "]超过规定最大长度（6位）！");
            return false;
        }
        if (super.isNotEmpty(this.Insurance_Type2) && this.Insurance_Type2.length() > 6) {
            super.setMessage("该请求参数Insurance_Type2:[" + this.Insurance_Type2 + "]超过规定最大长度（6位）！");
            return false;
        }
        if (super.isNotEmpty(this.Prd_Risklevel) && this.Prd_Risklevel.length() > 2) {
            super.setMessage("该请求参数Prd_Risklevel:[" + this.Prd_Risklevel + "]超过规定最大长度（2位）！");
            return false;
        }
        if (super.isNotEmpty(this.Hesitate_Days) && this.Hesitate_Days.length() > 3) {
            super.setMessage("该请求参数Hesitate_Days:[" + this.Hesitate_Days + "]超过规定最大长度（3位）！");
            return false;
        }
        if (super.isNotEmpty(this.Charge_Types) && this.Charge_Types.length() > 64) {
            super.setMessage("该请求参数Charge_Types:[" + this.Charge_Types + "]超过规定最大长度（64位）！");
            return false;
        }
        if (super.isNotEmpty(this.Trial_Type) && this.Trial_Type.length() > 1) {
            super.setMessage("该请求参数Trial_Type:[" + this.Trial_Type + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.Certificate_Type) && this.Certificate_Type.length() > 6) {
            super.setMessage("该请求参数Certificate_Type:[" + this.Certificate_Type + "]超过规定最大长度（6位）！");
            return false;
        }
        if (super.isNotEmpty(this.Offline_Order) && this.Offline_Order.length() > 1) {
            super.setMessage("该请求参数Offline_Order:[" + this.Offline_Order + "]超过规定最大长度（1位）！");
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
        if (super.isNotEmpty(this.Prod_Status_Cd) && this.Prod_Status_Cd.length() > 1) {
            super.setMessage("该请求参数Prod_Status_Cd:[" + this.Prod_Status_Cd + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.Is_Doublerecording) && this.Is_Doublerecording.length() > 1) {
            super.setMessage("该请求参数Is_Doublerecording:[" + this.Is_Doublerecording + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.Prd_Label) && this.Prd_Label.length() > 500) {
            super.setMessage("该请求参数Prd_Label:[" + this.Prd_Label + "]超过规定最大长度（500位）！");
            return false;
        }
        if (super.isNotEmpty(this.Policy_Start_Age) && this.Policy_Start_Age.length() > 3) {
            super.setMessage("该请求参数Policy_Start_Age:[" + this.Policy_Start_Age + "]超过规定最大长度（3位）！");
            return false;
        }
        if (super.isNotEmpty(this.Policy_End_Age) && this.Policy_End_Age.length() > 3) {
            super.setMessage("该请求参数Policy_End_Age:[" + this.Policy_End_Age + "]超过规定最大长度（3位）！");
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
        if (super.isNotEmpty(this.Insured_End_Unit) && this.Insured_End_Unit.length() > 6) {
            super.setMessage("该请求参数Insured_End_Unit:[" + this.Insured_End_Unit + "]超过规定最大长度（6位）！");
            return false;
        }
        if (super.isNotEmpty(this.Is_Card_Policy) && this.Is_Card_Policy.length() > 6) {
            super.setMessage("该请求参数Is_Card_Policy:[" + this.Is_Card_Policy + "]超过规定最大长度（6位）！");
            return false;
        }
        if (super.isNotEmpty(this.Is_Lock_Price) && this.Is_Lock_Price.length() > 6) {
            super.setMessage("该请求参数Is_Lock_Price:[" + this.Is_Lock_Price + "]超过规定最大长度（6位）！");
            return false;
        }
        if (super.isNotEmpty(this.Unit_Price) && this.Unit_Price.length() > 21) {
            super.setMessage("该请求参数Unit_Price:[" + this.Unit_Price + "]超过规定最大长度（21位）！");
            return false;
        }
        if (super.isNotEmpty(this.Funits_Price) && this.Funits_Price.length() > 21) {
            super.setMessage("该请求参数Funits_Price:[" + this.Funits_Price + "]超过规定最大长度（21位）！");
            return false;
        }
        if (super.isNotEmpty(this.First_Amount) && this.First_Amount.length() > 21) {
            super.setMessage("该请求参数First_Amount:[" + this.First_Amount + "]超过规定最大长度（21位）！");
            return false;
        }
        if (super.isNotEmpty(this.Additional_Amount) && this.Additional_Amount.length() > 21) {
            super.setMessage("该请求参数Additional_Amount:[" + this.Additional_Amount + "]超过规定最大长度（21位）！");
            return false;
        }
        if (super.isNotEmpty(this.Withhold_Type) && this.Withhold_Type.length() > 6) {
            super.setMessage("该请求参数Withhold_Type:[" + this.Withhold_Type + "]超过规定最大长度（6位）！");
            return false;
        }
        if (super.isNotEmpty(this.Allow_Channel) && this.Allow_Channel.length() > 500) {
            super.setMessage("该请求参数Allow_Channel:[" + this.Allow_Channel + "]超过规定最大长度（500位）！");
            return false;
        }
        if (super.isNotEmpty(this.Trial_Model) && this.Trial_Model.length() > 6) {
            super.setMessage("该请求参数Trial_Model:[" + this.Trial_Model + "]超过规定最大长度（6位）！");
            return false;
        }
        if (super.isNotEmpty(this.Busi_Code) && this.Busi_Code.length() > 64) {
            super.setMessage("该请求参数Busi_Code:[" + this.Busi_Code + "]超过规定最大长度（64位）！");
            return false;
        }
        if (super.isNotEmpty(this.Max_Size) && this.Max_Size.length() > 21) {
            super.setMessage("该请求参数Max_Size:[" + this.Max_Size + "]超过规定最大长度（21位）！");
            return false;
        }
        if (super.isNotEmpty(this.Sold_Quota) && this.Sold_Quota.length() > 21) {
            super.setMessage("该请求参数Sold_Quota:[" + this.Sold_Quota + "]超过规定最大长度（21位）！");
            return false;
        }
        if (super.isNotEmpty(this.Surplus_Quota) && this.Surplus_Quota.length() > 21) {
            super.setMessage("该请求参数Surplus_Quota:[" + this.Surplus_Quota + "]超过规定最大长度（21位）！");
            return false;
        }
        if (super.isNotEmpty(this.Remarks) && this.Remarks.length() > 128) {
            super.setMessage("该请求参数Remarks:[" + this.Remarks + "]超过规定最大长度（128位）！");
            return false;
        }
        if (super.isNotEmpty(this.Is_Sale) && this.Is_Sale.length() > 1) {
            super.setMessage("该请求参数Is_Sale:[" + this.Is_Sale + "]超过规定最大长度（1位）！");
            return false;
        }
		return true;
	}

}
