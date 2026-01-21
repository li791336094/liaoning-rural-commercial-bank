package com.cn.lnrcc.mshop.dock.esb.entity.wmp;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import com.cn.lnrcc.framework.entity.BaseEntity;
import java.util.ArrayList;
import java.util.List;
import com.cn.lnrcc.mshop.dock.esb.entity.wmp.MshopDockEsbWMPP053000502Img_InfosRespEntity;
import com.cn.lnrcc.mshop.dock.esb.entity.wmp.MshopDockEsbWMPP053000502Agree_InfosRespEntity;

/**
 * @金信微金融--对接服务层--ESB代理--个人财富系统--贵金属产品信息查询--贵金属产品列表查询--循环体--应答--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-P053000502-贵金属产品列表查询V2.1.xlsx
 */
public class MshopDockEsbWMPP053000502Prod_InfosRespEntity extends BaseEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 贵金属公司代码 */
    private String Company_Code = null;

    /** 贵金属公司名称 */
    private String Company_Name = null;

    /** 产品代码 */
    private String Prod_Code = null;

    /** 产品名称 */
    private String Prod_Name = null;

    /** 产品类别 */
    private String Prod_Type = null;

    /** 产品规格 */
    private String Prod_Norm = null;

    /** 产品单位 */
    private String Norm_Unit = null;

    /** 定价方式 */
    private String Price_Type = null;

    /** 产品最新单价 */
    private String Price = null;

    /** 产品纯度 */
    private String Prod_Purity = null;

    /** 产品状态 */
    private String Prod_Status = null;

    /** 销售方式 */
    private String Sale_Type = null;

    /** 产品品牌 */
    private String Prod_Brand = null;

    /** 产品材质 */
    private String Prod_Material = null;

    /** 产品标签 */
    private String Prod_Lable = null;

    /** 产品简介 */
    private String Prod_Desc = null;

    /** 产品用途 */
    private String Prod_Usage = null;

    /** 产品用途描述 */
    private String Prod_Usage_Desc = null;

    /** 是否支持对公客户预约 */
    private String Is_Support_Cbook = null;

    /** 是否允许当日撤单 */
    private String Is_Sameday_Cancel = null;

    /** 是否允许退货 */
    private String Is_Can_Return = null;

    /** 是否支持满赠 */
    private String Is_Full_Give = null;

    /** 满赠达标数量 */
    private String Fullgift_Spec = null;

    /** 满赠产品名称 */
    private String Fullgift_Prod_Name = null;

    /** 满赠数量 */
    private String Fullgift_Prod_Num = null;

    /** 产品话术 */
    private String Marketing_Script = null;

    /** 销售起始时间 */
    private String Open_Time = null;

    /** 销售结束时间 */
    private String Close_Time = null;

    /** 产品总数量 */
    private String Total_Num = null;

    /** 已销售数量 */
    private String Saled_Num = null;

    /** 剩余可销售数量 */
    private String Left_Num = null;

    /** 优惠方案编号 */
    private String Prj_No = null;

    /** 优惠方案名称 */
    private String Prj_Name = null;

    /** 方案规则 */
    private String Discount_Rule = null;

    /** 客户级别 */
    private String Discount_Cust_Level = null;

    /** 优惠类型 */
    private String Discount_Type = null;

    /** 优惠基数 */
    private String Discount_Base = null;

    /** 优惠金额上限 */
    private String Discount_Toplimit = null;

    /** 优惠数值 */
    private String Discount = null;

    /** 单客户单次购买数量 */
    private String Single_Buy_Num = null;

    /** 单客户累计购买数量 */
    private String Cumulative_Buy_Num = null;

    /** 是否允许抢购 */
    private String Is_Allow_Rush = null;

    /** 抢购开始日期 */
    private String Rush_Start_Date = null;

    /** 抢购开始时间 */
    private String Rush_Start_Time = null;

    /** 首次上架日期 */
    private String First_Onshelf_Date = null;

    /** 克重 */
    private String Gram_Weight = null;

    /** 销售价格 */
    private String Sale_Price = null;

    /** 金信微金融--对接服务层--ESB代理--个人财富系统--贵金属产品信息查询--贵金属产品列表查询--图片信息循环体--应答--实体 */
    private List<MshopDockEsbWMPP053000502Img_InfosRespEntity> lstMshopDockEsbWMPP053000502Img_InfosRespEntity = new ArrayList<MshopDockEsbWMPP053000502Img_InfosRespEntity>();

    /** 金信微金融--对接服务层--ESB代理--个人财富系统--贵金属产品信息查询--贵金属产品列表查询--协议信息循环体--应答--实体 */
    private List<MshopDockEsbWMPP053000502Agree_InfosRespEntity> lstMshopDockEsbWMPP053000502Agree_InfosRespEntity = new ArrayList<MshopDockEsbWMPP053000502Agree_InfosRespEntity>();

    /** 是否支持电子发票 */
    private String Is_Support_Elecbill = null;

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
	 * @return 贵金属公司名称
	 */
	public String getCompany_Name() {
		return this.Company_Name;
	}

	/**
	 * @param 贵金属公司名称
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
	 * @return 产品规格
	 */
	public String getProd_Norm() {
		return this.Prod_Norm;
	}

	/**
	 * @param 产品规格
	 */
	public void setProd_Norm(String Prod_Norm) {
		this.Prod_Norm = Prod_Norm;
	}

	/**
	 * @return 产品单位
	 */
	public String getNorm_Unit() {
		return this.Norm_Unit;
	}

	/**
	 * @param 产品单位
	 */
	public void setNorm_Unit(String Norm_Unit) {
		this.Norm_Unit = Norm_Unit;
	}

	/**
	 * @return 定价方式
	 */
	public String getPrice_Type() {
		return this.Price_Type;
	}

	/**
	 * @param 定价方式
	 */
	public void setPrice_Type(String Price_Type) {
		this.Price_Type = Price_Type;
	}

	/**
	 * @return 产品最新单价
	 */
	public String getPrice() {
		return this.Price;
	}

	/**
	 * @param 产品最新单价
	 */
	public void setPrice(String Price) {
		this.Price = Price;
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
	 * @return 产品品牌
	 */
	public String getProd_Brand() {
		return this.Prod_Brand;
	}

	/**
	 * @param 产品品牌
	 */
	public void setProd_Brand(String Prod_Brand) {
		this.Prod_Brand = Prod_Brand;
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
	 * @return 产品标签
	 */
	public String getProd_Lable() {
		return this.Prod_Lable;
	}

	/**
	 * @param 产品标签
	 */
	public void setProd_Lable(String Prod_Lable) {
		this.Prod_Lable = Prod_Lable;
	}

	/**
	 * @return 产品简介
	 */
	public String getProd_Desc() {
		return this.Prod_Desc;
	}

	/**
	 * @param 产品简介
	 */
	public void setProd_Desc(String Prod_Desc) {
		this.Prod_Desc = Prod_Desc;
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
	 * @return 产品用途描述
	 */
	public String getProd_Usage_Desc() {
		return this.Prod_Usage_Desc;
	}

	/**
	 * @param 产品用途描述
	 */
	public void setProd_Usage_Desc(String Prod_Usage_Desc) {
		this.Prod_Usage_Desc = Prod_Usage_Desc;
	}

	/**
	 * @return 是否支持对公客户预约
	 */
	public String getIs_Support_Cbook() {
		return this.Is_Support_Cbook;
	}

	/**
	 * @param 是否支持对公客户预约
	 */
	public void setIs_Support_Cbook(String Is_Support_Cbook) {
		this.Is_Support_Cbook = Is_Support_Cbook;
	}

	/**
	 * @return 是否允许当日撤单
	 */
	public String getIs_Sameday_Cancel() {
		return this.Is_Sameday_Cancel;
	}

	/**
	 * @param 是否允许当日撤单
	 */
	public void setIs_Sameday_Cancel(String Is_Sameday_Cancel) {
		this.Is_Sameday_Cancel = Is_Sameday_Cancel;
	}

	/**
	 * @return 是否允许退货
	 */
	public String getIs_Can_Return() {
		return this.Is_Can_Return;
	}

	/**
	 * @param 是否允许退货
	 */
	public void setIs_Can_Return(String Is_Can_Return) {
		this.Is_Can_Return = Is_Can_Return;
	}

	/**
	 * @return 是否支持满赠
	 */
	public String getIs_Full_Give() {
		return this.Is_Full_Give;
	}

	/**
	 * @param 是否支持满赠
	 */
	public void setIs_Full_Give(String Is_Full_Give) {
		this.Is_Full_Give = Is_Full_Give;
	}

	/**
	 * @return 满赠达标数量
	 */
	public String getFullgift_Spec() {
		return this.Fullgift_Spec;
	}

	/**
	 * @param 满赠达标数量
	 */
	public void setFullgift_Spec(String Fullgift_Spec) {
		this.Fullgift_Spec = Fullgift_Spec;
	}

	/**
	 * @return 满赠产品名称
	 */
	public String getFullgift_Prod_Name() {
		return this.Fullgift_Prod_Name;
	}

	/**
	 * @param 满赠产品名称
	 */
	public void setFullgift_Prod_Name(String Fullgift_Prod_Name) {
		this.Fullgift_Prod_Name = Fullgift_Prod_Name;
	}

	/**
	 * @return 满赠数量
	 */
	public String getFullgift_Prod_Num() {
		return this.Fullgift_Prod_Num;
	}

	/**
	 * @param 满赠数量
	 */
	public void setFullgift_Prod_Num(String Fullgift_Prod_Num) {
		this.Fullgift_Prod_Num = Fullgift_Prod_Num;
	}

	/**
	 * @return 产品话术
	 */
	public String getMarketing_Script() {
		return this.Marketing_Script;
	}

	/**
	 * @param 产品话术
	 */
	public void setMarketing_Script(String Marketing_Script) {
		this.Marketing_Script = Marketing_Script;
	}

	/**
	 * @return 销售起始时间
	 */
	public String getOpen_Time() {
		return this.Open_Time;
	}

	/**
	 * @param 销售起始时间
	 */
	public void setOpen_Time(String Open_Time) {
		this.Open_Time = Open_Time;
	}

	/**
	 * @return 销售结束时间
	 */
	public String getClose_Time() {
		return this.Close_Time;
	}

	/**
	 * @param 销售结束时间
	 */
	public void setClose_Time(String Close_Time) {
		this.Close_Time = Close_Time;
	}

	/**
	 * @return 产品总数量
	 */
	public String getTotal_Num() {
		return this.Total_Num;
	}

	/**
	 * @param 产品总数量
	 */
	public void setTotal_Num(String Total_Num) {
		this.Total_Num = Total_Num;
	}

	/**
	 * @return 已销售数量
	 */
	public String getSaled_Num() {
		return this.Saled_Num;
	}

	/**
	 * @param 已销售数量
	 */
	public void setSaled_Num(String Saled_Num) {
		this.Saled_Num = Saled_Num;
	}

	/**
	 * @return 剩余可销售数量
	 */
	public String getLeft_Num() {
		return this.Left_Num;
	}

	/**
	 * @param 剩余可销售数量
	 */
	public void setLeft_Num(String Left_Num) {
		this.Left_Num = Left_Num;
	}

	/**
	 * @return 优惠方案编号
	 */
	public String getPrj_No() {
		return this.Prj_No;
	}

	/**
	 * @param 优惠方案编号
	 */
	public void setPrj_No(String Prj_No) {
		this.Prj_No = Prj_No;
	}

	/**
	 * @return 优惠方案名称
	 */
	public String getPrj_Name() {
		return this.Prj_Name;
	}

	/**
	 * @param 优惠方案名称
	 */
	public void setPrj_Name(String Prj_Name) {
		this.Prj_Name = Prj_Name;
	}

	/**
	 * @return 方案规则
	 */
	public String getDiscount_Rule() {
		return this.Discount_Rule;
	}

	/**
	 * @param 方案规则
	 */
	public void setDiscount_Rule(String Discount_Rule) {
		this.Discount_Rule = Discount_Rule;
	}

	/**
	 * @return 客户级别
	 */
	public String getDiscount_Cust_Level() {
		return this.Discount_Cust_Level;
	}

	/**
	 * @param 客户级别
	 */
	public void setDiscount_Cust_Level(String Discount_Cust_Level) {
		this.Discount_Cust_Level = Discount_Cust_Level;
	}

	/**
	 * @return 优惠类型
	 */
	public String getDiscount_Type() {
		return this.Discount_Type;
	}

	/**
	 * @param 优惠类型
	 */
	public void setDiscount_Type(String Discount_Type) {
		this.Discount_Type = Discount_Type;
	}

	/**
	 * @return 优惠基数
	 */
	public String getDiscount_Base() {
		return this.Discount_Base;
	}

	/**
	 * @param 优惠基数
	 */
	public void setDiscount_Base(String Discount_Base) {
		this.Discount_Base = Discount_Base;
	}

	/**
	 * @return 优惠金额上限
	 */
	public String getDiscount_Toplimit() {
		return this.Discount_Toplimit;
	}

	/**
	 * @param 优惠金额上限
	 */
	public void setDiscount_Toplimit(String Discount_Toplimit) {
		this.Discount_Toplimit = Discount_Toplimit;
	}

	/**
	 * @return 优惠数值
	 */
	public String getDiscount() {
		return this.Discount;
	}

	/**
	 * @param 优惠数值
	 */
	public void setDiscount(String Discount) {
		this.Discount = Discount;
	}

	/**
	 * @return 单客户单次购买数量
	 */
	public String getSingle_Buy_Num() {
		return this.Single_Buy_Num;
	}

	/**
	 * @param 单客户单次购买数量
	 */
	public void setSingle_Buy_Num(String Single_Buy_Num) {
		this.Single_Buy_Num = Single_Buy_Num;
	}

	/**
	 * @return 单客户累计购买数量
	 */
	public String getCumulative_Buy_Num() {
		return this.Cumulative_Buy_Num;
	}

	/**
	 * @param 单客户累计购买数量
	 */
	public void setCumulative_Buy_Num(String Cumulative_Buy_Num) {
		this.Cumulative_Buy_Num = Cumulative_Buy_Num;
	}

	/**
	 * @return 是否允许抢购
	 */
	public String getIs_Allow_Rush() {
		return this.Is_Allow_Rush;
	}

	/**
	 * @param 是否允许抢购
	 */
	public void setIs_Allow_Rush(String Is_Allow_Rush) {
		this.Is_Allow_Rush = Is_Allow_Rush;
	}

	/**
	 * @return 抢购开始日期
	 */
	public String getRush_Start_Date() {
		return this.Rush_Start_Date;
	}

	/**
	 * @param 抢购开始日期
	 */
	public void setRush_Start_Date(String Rush_Start_Date) {
		this.Rush_Start_Date = Rush_Start_Date;
	}

	/**
	 * @return 抢购开始时间
	 */
	public String getRush_Start_Time() {
		return this.Rush_Start_Time;
	}

	/**
	 * @param 抢购开始时间
	 */
	public void setRush_Start_Time(String Rush_Start_Time) {
		this.Rush_Start_Time = Rush_Start_Time;
	}

	/**
	 * @return 首次上架日期
	 */
	public String getFirst_Onshelf_Date() {
		return this.First_Onshelf_Date;
	}

	/**
	 * @param 首次上架日期
	 */
	public void setFirst_Onshelf_Date(String First_Onshelf_Date) {
		this.First_Onshelf_Date = First_Onshelf_Date;
	}

	/**
	 * @return 克重
	 */
	public String getGram_Weight() {
		return this.Gram_Weight;
	}

	/**
	 * @param 克重
	 */
	public void setGram_Weight(String Gram_Weight) {
		this.Gram_Weight = Gram_Weight;
	}

	/**
	 * @return 销售价格
	 */
	public String getSale_Price() {
		return this.Sale_Price;
	}

	/**
	 * @param 销售价格
	 */
	public void setSale_Price(String Sale_Price) {
		this.Sale_Price = Sale_Price;
	}

	/**
	 * @return 金信微金融--对接服务层--ESB代理--个人财富系统--贵金属产品信息查询--贵金属产品列表查询--图片信息循环体--应答--实体
	 */
	public List<MshopDockEsbWMPP053000502Img_InfosRespEntity> getLstMshopDockEsbWMPP053000502Img_InfosRespEntity() {
		return this.lstMshopDockEsbWMPP053000502Img_InfosRespEntity;
	}

	/**
	 * @param 金信微金融--对接服务层--ESB代理--个人财富系统--贵金属产品信息查询--贵金属产品列表查询--图片信息循环体--应答--实体
	 */
	public void setLstMshopDockEsbWMPP053000502Img_InfosRespEntity(List<MshopDockEsbWMPP053000502Img_InfosRespEntity> lstMshopDockEsbWMPP053000502Img_InfosRespEntity) {
		this.lstMshopDockEsbWMPP053000502Img_InfosRespEntity = lstMshopDockEsbWMPP053000502Img_InfosRespEntity;
	}

	/**
	 * @return 金信微金融--对接服务层--ESB代理--个人财富系统--贵金属产品信息查询--贵金属产品列表查询--协议信息循环体--应答--实体
	 */
	public List<MshopDockEsbWMPP053000502Agree_InfosRespEntity> getLstMshopDockEsbWMPP053000502Agree_InfosRespEntity() {
		return this.lstMshopDockEsbWMPP053000502Agree_InfosRespEntity;
	}

	/**
	 * @param 金信微金融--对接服务层--ESB代理--个人财富系统--贵金属产品信息查询--贵金属产品列表查询--协议信息循环体--应答--实体
	 */
	public void setLstMshopDockEsbWMPP053000502Agree_InfosRespEntity(List<MshopDockEsbWMPP053000502Agree_InfosRespEntity> lstMshopDockEsbWMPP053000502Agree_InfosRespEntity) {
		this.lstMshopDockEsbWMPP053000502Agree_InfosRespEntity = lstMshopDockEsbWMPP053000502Agree_InfosRespEntity;
	}

	/**
	 * @return 是否支持电子发票
	 */
	public String getIs_Support_Elecbill() {
		return this.Is_Support_Elecbill;
	}

	/**
	 * @param 是否支持电子发票
	 */
	public void setIs_Support_Elecbill(String Is_Support_Elecbill) {
		this.Is_Support_Elecbill = Is_Support_Elecbill;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbWMPP053000502Prod_InfosRespEntityMap() {

		Map<String, Object> mshopDockEsbWMPP053000502Prod_InfosRespEntityMap = new HashMap<String, Object>();
        // 贵金属公司代码
        mshopDockEsbWMPP053000502Prod_InfosRespEntityMap.put("Company_Code", this.Company_Code);
        // 贵金属公司名称
        mshopDockEsbWMPP053000502Prod_InfosRespEntityMap.put("Company_Name", this.Company_Name);
        // 产品代码
        mshopDockEsbWMPP053000502Prod_InfosRespEntityMap.put("Prod_Code", this.Prod_Code);
        // 产品名称
        mshopDockEsbWMPP053000502Prod_InfosRespEntityMap.put("Prod_Name", this.Prod_Name);
        // 产品类别
        mshopDockEsbWMPP053000502Prod_InfosRespEntityMap.put("Prod_Type", this.Prod_Type);
        // 产品规格
        mshopDockEsbWMPP053000502Prod_InfosRespEntityMap.put("Prod_Norm", this.Prod_Norm);
        // 产品单位
        mshopDockEsbWMPP053000502Prod_InfosRespEntityMap.put("Norm_Unit", this.Norm_Unit);
        // 定价方式
        mshopDockEsbWMPP053000502Prod_InfosRespEntityMap.put("Price_Type", this.Price_Type);
        // 产品最新单价
        mshopDockEsbWMPP053000502Prod_InfosRespEntityMap.put("Price", this.Price);
        // 产品纯度
        if (super.isNotEmpty(this.Prod_Purity)) {
            mshopDockEsbWMPP053000502Prod_InfosRespEntityMap.put("Prod_Purity", this.Prod_Purity);
        }
        // 产品状态
        mshopDockEsbWMPP053000502Prod_InfosRespEntityMap.put("Prod_Status", this.Prod_Status);
        // 销售方式
        mshopDockEsbWMPP053000502Prod_InfosRespEntityMap.put("Sale_Type", this.Sale_Type);
        // 产品品牌
        if (super.isNotEmpty(this.Prod_Brand)) {
            mshopDockEsbWMPP053000502Prod_InfosRespEntityMap.put("Prod_Brand", this.Prod_Brand);
        }
        // 产品材质
        if (super.isNotEmpty(this.Prod_Material)) {
            mshopDockEsbWMPP053000502Prod_InfosRespEntityMap.put("Prod_Material", this.Prod_Material);
        }
        // 产品标签
        if (super.isNotEmpty(this.Prod_Lable)) {
            mshopDockEsbWMPP053000502Prod_InfosRespEntityMap.put("Prod_Lable", this.Prod_Lable);
        }
        // 产品简介
        if (super.isNotEmpty(this.Prod_Desc)) {
            mshopDockEsbWMPP053000502Prod_InfosRespEntityMap.put("Prod_Desc", this.Prod_Desc);
        }
        // 产品用途
        if (super.isNotEmpty(this.Prod_Usage)) {
            mshopDockEsbWMPP053000502Prod_InfosRespEntityMap.put("Prod_Usage", this.Prod_Usage);
        }
        // 产品用途描述
        if (super.isNotEmpty(this.Prod_Usage_Desc)) {
            mshopDockEsbWMPP053000502Prod_InfosRespEntityMap.put("Prod_Usage_Desc", this.Prod_Usage_Desc);
        }
        // 是否支持对公客户预约
        mshopDockEsbWMPP053000502Prod_InfosRespEntityMap.put("Is_Support_Cbook", this.Is_Support_Cbook);
        // 是否允许当日撤单
        mshopDockEsbWMPP053000502Prod_InfosRespEntityMap.put("Is_Sameday_Cancel", this.Is_Sameday_Cancel);
        // 是否允许退货
        mshopDockEsbWMPP053000502Prod_InfosRespEntityMap.put("Is_Can_Return", this.Is_Can_Return);
        // 是否支持满赠
        mshopDockEsbWMPP053000502Prod_InfosRespEntityMap.put("Is_Full_Give", this.Is_Full_Give);
        // 满赠达标数量
        if (super.isNotEmpty(this.Fullgift_Spec)) {
            mshopDockEsbWMPP053000502Prod_InfosRespEntityMap.put("Fullgift_Spec", this.Fullgift_Spec);
        }
        // 满赠产品名称
        if (super.isNotEmpty(this.Fullgift_Prod_Name)) {
            mshopDockEsbWMPP053000502Prod_InfosRespEntityMap.put("Fullgift_Prod_Name", this.Fullgift_Prod_Name);
        }
        // 满赠数量
        if (super.isNotEmpty(this.Fullgift_Prod_Num)) {
            mshopDockEsbWMPP053000502Prod_InfosRespEntityMap.put("Fullgift_Prod_Num", this.Fullgift_Prod_Num);
        }
        // 产品话术
        if (super.isNotEmpty(this.Marketing_Script)) {
            mshopDockEsbWMPP053000502Prod_InfosRespEntityMap.put("Marketing_Script", this.Marketing_Script);
        }
        // 销售起始时间
        if (super.isNotEmpty(this.Open_Time)) {
            mshopDockEsbWMPP053000502Prod_InfosRespEntityMap.put("Open_Time", this.Open_Time);
        }
        // 销售结束时间
        if (super.isNotEmpty(this.Close_Time)) {
            mshopDockEsbWMPP053000502Prod_InfosRespEntityMap.put("Close_Time", this.Close_Time);
        }
        // 产品总数量
        if (super.isNotEmpty(this.Total_Num)) {
            mshopDockEsbWMPP053000502Prod_InfosRespEntityMap.put("Total_Num", this.Total_Num);
        }
        // 已销售数量
        if (super.isNotEmpty(this.Saled_Num)) {
            mshopDockEsbWMPP053000502Prod_InfosRespEntityMap.put("Saled_Num", this.Saled_Num);
        }
        // 剩余可销售数量
        if (super.isNotEmpty(this.Left_Num)) {
            mshopDockEsbWMPP053000502Prod_InfosRespEntityMap.put("Left_Num", this.Left_Num);
        }
        // 优惠方案编号
        if (super.isNotEmpty(this.Prj_No)) {
            mshopDockEsbWMPP053000502Prod_InfosRespEntityMap.put("Prj_No", this.Prj_No);
        }
        // 优惠方案名称
        if (super.isNotEmpty(this.Prj_Name)) {
            mshopDockEsbWMPP053000502Prod_InfosRespEntityMap.put("Prj_Name", this.Prj_Name);
        }
        // 方案规则
        if (super.isNotEmpty(this.Discount_Rule)) {
            mshopDockEsbWMPP053000502Prod_InfosRespEntityMap.put("Discount_Rule", this.Discount_Rule);
        }
        // 客户级别
        if (super.isNotEmpty(this.Discount_Cust_Level)) {
            mshopDockEsbWMPP053000502Prod_InfosRespEntityMap.put("Discount_Cust_Level", this.Discount_Cust_Level);
        }
        // 优惠类型
        if (super.isNotEmpty(this.Discount_Type)) {
            mshopDockEsbWMPP053000502Prod_InfosRespEntityMap.put("Discount_Type", this.Discount_Type);
        }
        // 优惠基数
        if (super.isNotEmpty(this.Discount_Base)) {
            mshopDockEsbWMPP053000502Prod_InfosRespEntityMap.put("Discount_Base", this.Discount_Base);
        }
        // 优惠金额上限
        if (super.isNotEmpty(this.Discount_Toplimit)) {
            mshopDockEsbWMPP053000502Prod_InfosRespEntityMap.put("Discount_Toplimit", this.Discount_Toplimit);
        }
        // 优惠数值
        if (super.isNotEmpty(this.Discount)) {
            mshopDockEsbWMPP053000502Prod_InfosRespEntityMap.put("Discount", this.Discount);
        }
        // 单客户单次购买数量
        if (super.isNotEmpty(this.Single_Buy_Num)) {
            mshopDockEsbWMPP053000502Prod_InfosRespEntityMap.put("Single_Buy_Num", this.Single_Buy_Num);
        }
        // 单客户累计购买数量
        if (super.isNotEmpty(this.Cumulative_Buy_Num)) {
            mshopDockEsbWMPP053000502Prod_InfosRespEntityMap.put("Cumulative_Buy_Num", this.Cumulative_Buy_Num);
        }
        // 是否允许抢购
        if (super.isNotEmpty(this.Is_Allow_Rush)) {
            mshopDockEsbWMPP053000502Prod_InfosRespEntityMap.put("Is_Allow_Rush", this.Is_Allow_Rush);
        }
        // 抢购开始日期
        if (super.isNotEmpty(this.Rush_Start_Date)) {
            mshopDockEsbWMPP053000502Prod_InfosRespEntityMap.put("Rush_Start_Date", this.Rush_Start_Date);
        }
        // 抢购开始时间
        if (super.isNotEmpty(this.Rush_Start_Time)) {
            mshopDockEsbWMPP053000502Prod_InfosRespEntityMap.put("Rush_Start_Time", this.Rush_Start_Time);
        }
        // 首次上架日期
        if (super.isNotEmpty(this.First_Onshelf_Date)) {
            mshopDockEsbWMPP053000502Prod_InfosRespEntityMap.put("First_Onshelf_Date", this.First_Onshelf_Date);
        }
        // 克重
        if (super.isNotEmpty(this.Gram_Weight)) {
            mshopDockEsbWMPP053000502Prod_InfosRespEntityMap.put("Gram_Weight", this.Gram_Weight);
        }
        // 销售价格
        mshopDockEsbWMPP053000502Prod_InfosRespEntityMap.put("Sale_Price", this.Sale_Price);
        // 金信微金融--对接服务层--ESB代理--个人财富系统--贵金属产品信息查询--贵金属产品列表查询--图片信息循环体--应答--实体
        if (super.isNotEmpty(this.lstMshopDockEsbWMPP053000502Img_InfosRespEntity) && this.lstMshopDockEsbWMPP053000502Img_InfosRespEntity.size() > 0) {
            List<Map<String, Object>> Img_Infos = new ArrayList<Map<String, Object>>();
            for (MshopDockEsbWMPP053000502Img_InfosRespEntity mshopDockEsbWMPP053000502Img_InfosRespEntity : this.lstMshopDockEsbWMPP053000502Img_InfosRespEntity) {
                Img_Infos.add(mshopDockEsbWMPP053000502Img_InfosRespEntity.getMshopDockEsbWMPP053000502Img_InfosRespEntityMap());
            }
             mshopDockEsbWMPP053000502Prod_InfosRespEntityMap.put("Img_Infos", Img_Infos);
        }
        // 金信微金融--对接服务层--ESB代理--个人财富系统--贵金属产品信息查询--贵金属产品列表查询--协议信息循环体--应答--实体
        if (super.isNotEmpty(this.lstMshopDockEsbWMPP053000502Agree_InfosRespEntity) && this.lstMshopDockEsbWMPP053000502Agree_InfosRespEntity.size() > 0) {
            List<Map<String, Object>> Agree_Infos = new ArrayList<Map<String, Object>>();
            for (MshopDockEsbWMPP053000502Agree_InfosRespEntity mshopDockEsbWMPP053000502Agree_InfosRespEntity : this.lstMshopDockEsbWMPP053000502Agree_InfosRespEntity) {
                Agree_Infos.add(mshopDockEsbWMPP053000502Agree_InfosRespEntity.getMshopDockEsbWMPP053000502Agree_InfosRespEntityMap());
            }
             mshopDockEsbWMPP053000502Prod_InfosRespEntityMap.put("Agree_Infos", Agree_Infos);
        }
        // 是否支持电子发票
        if (super.isNotEmpty(this.Is_Support_Elecbill)) {
            mshopDockEsbWMPP053000502Prod_InfosRespEntityMap.put("Is_Support_Elecbill", this.Is_Support_Elecbill);
        }
		return mshopDockEsbWMPP053000502Prod_InfosRespEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbWMPP053000502Prod_InfosRespEntityMap(Map<String, Object> mshopDockEsbWMPP053000502Prod_InfosRespEntityMap) {

        // 贵金属公司代码
        this.Company_Code = (String) mshopDockEsbWMPP053000502Prod_InfosRespEntityMap.get("Company_Code");
        // 贵金属公司名称
        this.Company_Name = (String) mshopDockEsbWMPP053000502Prod_InfosRespEntityMap.get("Company_Name");
        // 产品代码
        this.Prod_Code = (String) mshopDockEsbWMPP053000502Prod_InfosRespEntityMap.get("Prod_Code");
        // 产品名称
        this.Prod_Name = (String) mshopDockEsbWMPP053000502Prod_InfosRespEntityMap.get("Prod_Name");
        // 产品类别
        this.Prod_Type = (String) mshopDockEsbWMPP053000502Prod_InfosRespEntityMap.get("Prod_Type");
        // 产品规格
        this.Prod_Norm = (String) mshopDockEsbWMPP053000502Prod_InfosRespEntityMap.get("Prod_Norm");
        // 产品单位
        this.Norm_Unit = (String) mshopDockEsbWMPP053000502Prod_InfosRespEntityMap.get("Norm_Unit");
        // 定价方式
        this.Price_Type = (String) mshopDockEsbWMPP053000502Prod_InfosRespEntityMap.get("Price_Type");
        // 产品最新单价
        this.Price = (String) mshopDockEsbWMPP053000502Prod_InfosRespEntityMap.get("Price");
        // 产品纯度
        if (super.isNotEmpty(mshopDockEsbWMPP053000502Prod_InfosRespEntityMap.get("Prod_Purity"))) {
            this.Prod_Purity = (String) mshopDockEsbWMPP053000502Prod_InfosRespEntityMap.get("Prod_Purity");
        }

        // 产品状态
        this.Prod_Status = (String) mshopDockEsbWMPP053000502Prod_InfosRespEntityMap.get("Prod_Status");
        // 销售方式
        this.Sale_Type = (String) mshopDockEsbWMPP053000502Prod_InfosRespEntityMap.get("Sale_Type");
        // 产品品牌
        if (super.isNotEmpty(mshopDockEsbWMPP053000502Prod_InfosRespEntityMap.get("Prod_Brand"))) {
            this.Prod_Brand = (String) mshopDockEsbWMPP053000502Prod_InfosRespEntityMap.get("Prod_Brand");
        }

        // 产品材质
        if (super.isNotEmpty(mshopDockEsbWMPP053000502Prod_InfosRespEntityMap.get("Prod_Material"))) {
            this.Prod_Material = (String) mshopDockEsbWMPP053000502Prod_InfosRespEntityMap.get("Prod_Material");
        }

        // 产品标签
        if (super.isNotEmpty(mshopDockEsbWMPP053000502Prod_InfosRespEntityMap.get("Prod_Lable"))) {
            this.Prod_Lable = (String) mshopDockEsbWMPP053000502Prod_InfosRespEntityMap.get("Prod_Lable");
        }

        // 产品简介
        if (super.isNotEmpty(mshopDockEsbWMPP053000502Prod_InfosRespEntityMap.get("Prod_Desc"))) {
            this.Prod_Desc = (String) mshopDockEsbWMPP053000502Prod_InfosRespEntityMap.get("Prod_Desc");
        }

        // 产品用途
        if (super.isNotEmpty(mshopDockEsbWMPP053000502Prod_InfosRespEntityMap.get("Prod_Usage"))) {
            this.Prod_Usage = (String) mshopDockEsbWMPP053000502Prod_InfosRespEntityMap.get("Prod_Usage");
        }

        // 产品用途描述
        if (super.isNotEmpty(mshopDockEsbWMPP053000502Prod_InfosRespEntityMap.get("Prod_Usage_Desc"))) {
            this.Prod_Usage_Desc = (String) mshopDockEsbWMPP053000502Prod_InfosRespEntityMap.get("Prod_Usage_Desc");
        }

        // 是否支持对公客户预约
        this.Is_Support_Cbook = (String) mshopDockEsbWMPP053000502Prod_InfosRespEntityMap.get("Is_Support_Cbook");
        // 是否允许当日撤单
        this.Is_Sameday_Cancel = (String) mshopDockEsbWMPP053000502Prod_InfosRespEntityMap.get("Is_Sameday_Cancel");
        // 是否允许退货
        this.Is_Can_Return = (String) mshopDockEsbWMPP053000502Prod_InfosRespEntityMap.get("Is_Can_Return");
        // 是否支持满赠
        this.Is_Full_Give = (String) mshopDockEsbWMPP053000502Prod_InfosRespEntityMap.get("Is_Full_Give");
        // 满赠达标数量
        if (super.isNotEmpty(mshopDockEsbWMPP053000502Prod_InfosRespEntityMap.get("Fullgift_Spec"))) {
            this.Fullgift_Spec = (String) mshopDockEsbWMPP053000502Prod_InfosRespEntityMap.get("Fullgift_Spec");
        }

        // 满赠产品名称
        if (super.isNotEmpty(mshopDockEsbWMPP053000502Prod_InfosRespEntityMap.get("Fullgift_Prod_Name"))) {
            this.Fullgift_Prod_Name = (String) mshopDockEsbWMPP053000502Prod_InfosRespEntityMap.get("Fullgift_Prod_Name");
        }

        // 满赠数量
        if (super.isNotEmpty(mshopDockEsbWMPP053000502Prod_InfosRespEntityMap.get("Fullgift_Prod_Num"))) {
            this.Fullgift_Prod_Num = (String) mshopDockEsbWMPP053000502Prod_InfosRespEntityMap.get("Fullgift_Prod_Num");
        }

        // 产品话术
        if (super.isNotEmpty(mshopDockEsbWMPP053000502Prod_InfosRespEntityMap.get("Marketing_Script"))) {
            this.Marketing_Script = (String) mshopDockEsbWMPP053000502Prod_InfosRespEntityMap.get("Marketing_Script");
        }

        // 销售起始时间
        if (super.isNotEmpty(mshopDockEsbWMPP053000502Prod_InfosRespEntityMap.get("Open_Time"))) {
            this.Open_Time = (String) mshopDockEsbWMPP053000502Prod_InfosRespEntityMap.get("Open_Time");
        }

        // 销售结束时间
        if (super.isNotEmpty(mshopDockEsbWMPP053000502Prod_InfosRespEntityMap.get("Close_Time"))) {
            this.Close_Time = (String) mshopDockEsbWMPP053000502Prod_InfosRespEntityMap.get("Close_Time");
        }

        // 产品总数量
        if (super.isNotEmpty(mshopDockEsbWMPP053000502Prod_InfosRespEntityMap.get("Total_Num"))) {
            this.Total_Num = (String) mshopDockEsbWMPP053000502Prod_InfosRespEntityMap.get("Total_Num");
        }

        // 已销售数量
        if (super.isNotEmpty(mshopDockEsbWMPP053000502Prod_InfosRespEntityMap.get("Saled_Num"))) {
            this.Saled_Num = (String) mshopDockEsbWMPP053000502Prod_InfosRespEntityMap.get("Saled_Num");
        }

        // 剩余可销售数量
        if (super.isNotEmpty(mshopDockEsbWMPP053000502Prod_InfosRespEntityMap.get("Left_Num"))) {
            this.Left_Num = (String) mshopDockEsbWMPP053000502Prod_InfosRespEntityMap.get("Left_Num");
        }

        // 优惠方案编号
        if (super.isNotEmpty(mshopDockEsbWMPP053000502Prod_InfosRespEntityMap.get("Prj_No"))) {
            this.Prj_No = (String) mshopDockEsbWMPP053000502Prod_InfosRespEntityMap.get("Prj_No");
        }

        // 优惠方案名称
        if (super.isNotEmpty(mshopDockEsbWMPP053000502Prod_InfosRespEntityMap.get("Prj_Name"))) {
            this.Prj_Name = (String) mshopDockEsbWMPP053000502Prod_InfosRespEntityMap.get("Prj_Name");
        }

        // 方案规则
        if (super.isNotEmpty(mshopDockEsbWMPP053000502Prod_InfosRespEntityMap.get("Discount_Rule"))) {
            this.Discount_Rule = (String) mshopDockEsbWMPP053000502Prod_InfosRespEntityMap.get("Discount_Rule");
        }

        // 客户级别
        if (super.isNotEmpty(mshopDockEsbWMPP053000502Prod_InfosRespEntityMap.get("Discount_Cust_Level"))) {
            this.Discount_Cust_Level = (String) mshopDockEsbWMPP053000502Prod_InfosRespEntityMap.get("Discount_Cust_Level");
        }

        // 优惠类型
        if (super.isNotEmpty(mshopDockEsbWMPP053000502Prod_InfosRespEntityMap.get("Discount_Type"))) {
            this.Discount_Type = (String) mshopDockEsbWMPP053000502Prod_InfosRespEntityMap.get("Discount_Type");
        }

        // 优惠基数
        if (super.isNotEmpty(mshopDockEsbWMPP053000502Prod_InfosRespEntityMap.get("Discount_Base"))) {
            this.Discount_Base = (String) mshopDockEsbWMPP053000502Prod_InfosRespEntityMap.get("Discount_Base");
        }

        // 优惠金额上限
        if (super.isNotEmpty(mshopDockEsbWMPP053000502Prod_InfosRespEntityMap.get("Discount_Toplimit"))) {
            this.Discount_Toplimit = (String) mshopDockEsbWMPP053000502Prod_InfosRespEntityMap.get("Discount_Toplimit");
        }

        // 优惠数值
        if (super.isNotEmpty(mshopDockEsbWMPP053000502Prod_InfosRespEntityMap.get("Discount"))) {
            this.Discount = (String) mshopDockEsbWMPP053000502Prod_InfosRespEntityMap.get("Discount");
        }

        // 单客户单次购买数量
        if (super.isNotEmpty(mshopDockEsbWMPP053000502Prod_InfosRespEntityMap.get("Single_Buy_Num"))) {
            this.Single_Buy_Num = (String) mshopDockEsbWMPP053000502Prod_InfosRespEntityMap.get("Single_Buy_Num");
        }

        // 单客户累计购买数量
        if (super.isNotEmpty(mshopDockEsbWMPP053000502Prod_InfosRespEntityMap.get("Cumulative_Buy_Num"))) {
            this.Cumulative_Buy_Num = (String) mshopDockEsbWMPP053000502Prod_InfosRespEntityMap.get("Cumulative_Buy_Num");
        }

        // 是否允许抢购
        if (super.isNotEmpty(mshopDockEsbWMPP053000502Prod_InfosRespEntityMap.get("Is_Allow_Rush"))) {
            this.Is_Allow_Rush = (String) mshopDockEsbWMPP053000502Prod_InfosRespEntityMap.get("Is_Allow_Rush");
        }

        // 抢购开始日期
        if (super.isNotEmpty(mshopDockEsbWMPP053000502Prod_InfosRespEntityMap.get("Rush_Start_Date"))) {
            this.Rush_Start_Date = (String) mshopDockEsbWMPP053000502Prod_InfosRespEntityMap.get("Rush_Start_Date");
        }

        // 抢购开始时间
        if (super.isNotEmpty(mshopDockEsbWMPP053000502Prod_InfosRespEntityMap.get("Rush_Start_Time"))) {
            this.Rush_Start_Time = (String) mshopDockEsbWMPP053000502Prod_InfosRespEntityMap.get("Rush_Start_Time");
        }

        // 首次上架日期
        if (super.isNotEmpty(mshopDockEsbWMPP053000502Prod_InfosRespEntityMap.get("First_Onshelf_Date"))) {
            this.First_Onshelf_Date = (String) mshopDockEsbWMPP053000502Prod_InfosRespEntityMap.get("First_Onshelf_Date");
        }

        // 克重
        if (super.isNotEmpty(mshopDockEsbWMPP053000502Prod_InfosRespEntityMap.get("Gram_Weight"))) {
            this.Gram_Weight = (String) mshopDockEsbWMPP053000502Prod_InfosRespEntityMap.get("Gram_Weight");
        }

        // 销售价格
        this.Sale_Price = (String) mshopDockEsbWMPP053000502Prod_InfosRespEntityMap.get("Sale_Price");
        // 金信微金融--对接服务层--ESB代理--个人财富系统--贵金属产品信息查询--贵金属产品列表查询--图片信息循环体--应答--实体
        if (super.isNotEmpty(mshopDockEsbWMPP053000502Prod_InfosRespEntityMap.get("Img_Infos"))) {
            List<Map<String, Object>> Img_Infos = (List<Map<String, Object>>) mshopDockEsbWMPP053000502Prod_InfosRespEntityMap.get("Img_Infos");
            List<MshopDockEsbWMPP053000502Img_InfosRespEntity> lstMshopDockEsbWMPP053000502Img_InfosRespEntity = new ArrayList<MshopDockEsbWMPP053000502Img_InfosRespEntity>();
            for (Map<String, Object> lstMshopDockEsbWMPP053000502Img_InfosRespEntityMap: Img_Infos) {
                MshopDockEsbWMPP053000502Img_InfosRespEntity mshopDockEsbWMPP053000502Img_InfosRespEntity = new MshopDockEsbWMPP053000502Img_InfosRespEntity();
                mshopDockEsbWMPP053000502Img_InfosRespEntity.setMshopDockEsbWMPP053000502Img_InfosRespEntityMap(lstMshopDockEsbWMPP053000502Img_InfosRespEntityMap);
                lstMshopDockEsbWMPP053000502Img_InfosRespEntity.add(mshopDockEsbWMPP053000502Img_InfosRespEntity);
            }
            this.lstMshopDockEsbWMPP053000502Img_InfosRespEntity = lstMshopDockEsbWMPP053000502Img_InfosRespEntity;
        }

        // 金信微金融--对接服务层--ESB代理--个人财富系统--贵金属产品信息查询--贵金属产品列表查询--协议信息循环体--应答--实体
        if (super.isNotEmpty(mshopDockEsbWMPP053000502Prod_InfosRespEntityMap.get("Agree_Infos"))) {
            List<Map<String, Object>> Agree_Infos = (List<Map<String, Object>>) mshopDockEsbWMPP053000502Prod_InfosRespEntityMap.get("Agree_Infos");
            List<MshopDockEsbWMPP053000502Agree_InfosRespEntity> lstMshopDockEsbWMPP053000502Agree_InfosRespEntity = new ArrayList<MshopDockEsbWMPP053000502Agree_InfosRespEntity>();
            for (Map<String, Object> lstMshopDockEsbWMPP053000502Agree_InfosRespEntityMap: Agree_Infos) {
                MshopDockEsbWMPP053000502Agree_InfosRespEntity mshopDockEsbWMPP053000502Agree_InfosRespEntity = new MshopDockEsbWMPP053000502Agree_InfosRespEntity();
                mshopDockEsbWMPP053000502Agree_InfosRespEntity.setMshopDockEsbWMPP053000502Agree_InfosRespEntityMap(lstMshopDockEsbWMPP053000502Agree_InfosRespEntityMap);
                lstMshopDockEsbWMPP053000502Agree_InfosRespEntity.add(mshopDockEsbWMPP053000502Agree_InfosRespEntity);
            }
            this.lstMshopDockEsbWMPP053000502Agree_InfosRespEntity = lstMshopDockEsbWMPP053000502Agree_InfosRespEntity;
        }

        // 是否支持电子发票
        if (super.isNotEmpty(mshopDockEsbWMPP053000502Prod_InfosRespEntityMap.get("Is_Support_Elecbill"))) {
            this.Is_Support_Elecbill = (String) mshopDockEsbWMPP053000502Prod_InfosRespEntityMap.get("Is_Support_Elecbill");
        }

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbWMPP053000502Prod_InfosRespEntity(MshopDockEsbWMPP053000502Prod_InfosRespEntity mshopDockEsbWMPP053000502Prod_InfosRespEntity) {

        // 贵金属公司代码
        this.Company_Code = mshopDockEsbWMPP053000502Prod_InfosRespEntity.getCompany_Code();

        // 贵金属公司名称
        this.Company_Name = mshopDockEsbWMPP053000502Prod_InfosRespEntity.getCompany_Name();

        // 产品代码
        this.Prod_Code = mshopDockEsbWMPP053000502Prod_InfosRespEntity.getProd_Code();

        // 产品名称
        this.Prod_Name = mshopDockEsbWMPP053000502Prod_InfosRespEntity.getProd_Name();

        // 产品类别
        this.Prod_Type = mshopDockEsbWMPP053000502Prod_InfosRespEntity.getProd_Type();

        // 产品规格
        this.Prod_Norm = mshopDockEsbWMPP053000502Prod_InfosRespEntity.getProd_Norm();

        // 产品单位
        this.Norm_Unit = mshopDockEsbWMPP053000502Prod_InfosRespEntity.getNorm_Unit();

        // 定价方式
        this.Price_Type = mshopDockEsbWMPP053000502Prod_InfosRespEntity.getPrice_Type();

        // 产品最新单价
        this.Price = mshopDockEsbWMPP053000502Prod_InfosRespEntity.getPrice();

        // 产品纯度
        this.Prod_Purity = mshopDockEsbWMPP053000502Prod_InfosRespEntity.getProd_Purity();

        // 产品状态
        this.Prod_Status = mshopDockEsbWMPP053000502Prod_InfosRespEntity.getProd_Status();

        // 销售方式
        this.Sale_Type = mshopDockEsbWMPP053000502Prod_InfosRespEntity.getSale_Type();

        // 产品品牌
        this.Prod_Brand = mshopDockEsbWMPP053000502Prod_InfosRespEntity.getProd_Brand();

        // 产品材质
        this.Prod_Material = mshopDockEsbWMPP053000502Prod_InfosRespEntity.getProd_Material();

        // 产品标签
        this.Prod_Lable = mshopDockEsbWMPP053000502Prod_InfosRespEntity.getProd_Lable();

        // 产品简介
        this.Prod_Desc = mshopDockEsbWMPP053000502Prod_InfosRespEntity.getProd_Desc();

        // 产品用途
        this.Prod_Usage = mshopDockEsbWMPP053000502Prod_InfosRespEntity.getProd_Usage();

        // 产品用途描述
        this.Prod_Usage_Desc = mshopDockEsbWMPP053000502Prod_InfosRespEntity.getProd_Usage_Desc();

        // 是否支持对公客户预约
        this.Is_Support_Cbook = mshopDockEsbWMPP053000502Prod_InfosRespEntity.getIs_Support_Cbook();

        // 是否允许当日撤单
        this.Is_Sameday_Cancel = mshopDockEsbWMPP053000502Prod_InfosRespEntity.getIs_Sameday_Cancel();

        // 是否允许退货
        this.Is_Can_Return = mshopDockEsbWMPP053000502Prod_InfosRespEntity.getIs_Can_Return();

        // 是否支持满赠
        this.Is_Full_Give = mshopDockEsbWMPP053000502Prod_InfosRespEntity.getIs_Full_Give();

        // 满赠达标数量
        this.Fullgift_Spec = mshopDockEsbWMPP053000502Prod_InfosRespEntity.getFullgift_Spec();

        // 满赠产品名称
        this.Fullgift_Prod_Name = mshopDockEsbWMPP053000502Prod_InfosRespEntity.getFullgift_Prod_Name();

        // 满赠数量
        this.Fullgift_Prod_Num = mshopDockEsbWMPP053000502Prod_InfosRespEntity.getFullgift_Prod_Num();

        // 产品话术
        this.Marketing_Script = mshopDockEsbWMPP053000502Prod_InfosRespEntity.getMarketing_Script();

        // 销售起始时间
        this.Open_Time = mshopDockEsbWMPP053000502Prod_InfosRespEntity.getOpen_Time();

        // 销售结束时间
        this.Close_Time = mshopDockEsbWMPP053000502Prod_InfosRespEntity.getClose_Time();

        // 产品总数量
        this.Total_Num = mshopDockEsbWMPP053000502Prod_InfosRespEntity.getTotal_Num();

        // 已销售数量
        this.Saled_Num = mshopDockEsbWMPP053000502Prod_InfosRespEntity.getSaled_Num();

        // 剩余可销售数量
        this.Left_Num = mshopDockEsbWMPP053000502Prod_InfosRespEntity.getLeft_Num();

        // 优惠方案编号
        this.Prj_No = mshopDockEsbWMPP053000502Prod_InfosRespEntity.getPrj_No();

        // 优惠方案名称
        this.Prj_Name = mshopDockEsbWMPP053000502Prod_InfosRespEntity.getPrj_Name();

        // 方案规则
        this.Discount_Rule = mshopDockEsbWMPP053000502Prod_InfosRespEntity.getDiscount_Rule();

        // 客户级别
        this.Discount_Cust_Level = mshopDockEsbWMPP053000502Prod_InfosRespEntity.getDiscount_Cust_Level();

        // 优惠类型
        this.Discount_Type = mshopDockEsbWMPP053000502Prod_InfosRespEntity.getDiscount_Type();

        // 优惠基数
        this.Discount_Base = mshopDockEsbWMPP053000502Prod_InfosRespEntity.getDiscount_Base();

        // 优惠金额上限
        this.Discount_Toplimit = mshopDockEsbWMPP053000502Prod_InfosRespEntity.getDiscount_Toplimit();

        // 优惠数值
        this.Discount = mshopDockEsbWMPP053000502Prod_InfosRespEntity.getDiscount();

        // 单客户单次购买数量
        this.Single_Buy_Num = mshopDockEsbWMPP053000502Prod_InfosRespEntity.getSingle_Buy_Num();

        // 单客户累计购买数量
        this.Cumulative_Buy_Num = mshopDockEsbWMPP053000502Prod_InfosRespEntity.getCumulative_Buy_Num();

        // 是否允许抢购
        this.Is_Allow_Rush = mshopDockEsbWMPP053000502Prod_InfosRespEntity.getIs_Allow_Rush();

        // 抢购开始日期
        this.Rush_Start_Date = mshopDockEsbWMPP053000502Prod_InfosRespEntity.getRush_Start_Date();

        // 抢购开始时间
        this.Rush_Start_Time = mshopDockEsbWMPP053000502Prod_InfosRespEntity.getRush_Start_Time();

        // 首次上架日期
        this.First_Onshelf_Date = mshopDockEsbWMPP053000502Prod_InfosRespEntity.getFirst_Onshelf_Date();

        // 克重
        this.Gram_Weight = mshopDockEsbWMPP053000502Prod_InfosRespEntity.getGram_Weight();

        // 销售价格
        this.Sale_Price = mshopDockEsbWMPP053000502Prod_InfosRespEntity.getSale_Price();

        // 金信微金融--对接服务层--ESB代理--个人财富系统--贵金属产品信息查询--贵金属产品列表查询--图片信息循环体--应答--实体
        this.lstMshopDockEsbWMPP053000502Img_InfosRespEntity = mshopDockEsbWMPP053000502Prod_InfosRespEntity.getLstMshopDockEsbWMPP053000502Img_InfosRespEntity();

        // 金信微金融--对接服务层--ESB代理--个人财富系统--贵金属产品信息查询--贵金属产品列表查询--协议信息循环体--应答--实体
        this.lstMshopDockEsbWMPP053000502Agree_InfosRespEntity = mshopDockEsbWMPP053000502Prod_InfosRespEntity.getLstMshopDockEsbWMPP053000502Agree_InfosRespEntity();

        // 是否支持电子发票
        this.Is_Support_Elecbill = mshopDockEsbWMPP053000502Prod_InfosRespEntity.getIs_Support_Elecbill();

	}

	/**
	 * 对报文中非空字段校验
	 * @return true:校验必须字段正常 false:校验必须字段异常
	 */
	public boolean checkIsEmpty() {
        if (super.isEmpty(this.Company_Code)) {
            super.setMessage("该请求参数Company_Code为空！");
            return false;
        }
        if (super.isEmpty(this.Company_Name)) {
            super.setMessage("该请求参数Company_Name为空！");
            return false;
        }
        if (super.isEmpty(this.Prod_Code)) {
            super.setMessage("该请求参数Prod_Code为空！");
            return false;
        }
        if (super.isEmpty(this.Prod_Name)) {
            super.setMessage("该请求参数Prod_Name为空！");
            return false;
        }
        if (super.isEmpty(this.Prod_Type)) {
            super.setMessage("该请求参数Prod_Type为空！");
            return false;
        }
        if (super.isEmpty(this.Prod_Norm)) {
            super.setMessage("该请求参数Prod_Norm为空！");
            return false;
        }
        if (super.isEmpty(this.Norm_Unit)) {
            super.setMessage("该请求参数Norm_Unit为空！");
            return false;
        }
        if (super.isEmpty(this.Price_Type)) {
            super.setMessage("该请求参数Price_Type为空！");
            return false;
        }
        if (super.isEmpty(this.Price)) {
            super.setMessage("该请求参数Price为空！");
            return false;
        }
        if (super.isEmpty(this.Prod_Status)) {
            super.setMessage("该请求参数Prod_Status为空！");
            return false;
        }
        if (super.isEmpty(this.Sale_Type)) {
            super.setMessage("该请求参数Sale_Type为空！");
            return false;
        }
        if (super.isEmpty(this.Is_Support_Cbook)) {
            super.setMessage("该请求参数Is_Support_Cbook为空！");
            return false;
        }
        if (super.isEmpty(this.Is_Sameday_Cancel)) {
            super.setMessage("该请求参数Is_Sameday_Cancel为空！");
            return false;
        }
        if (super.isEmpty(this.Is_Can_Return)) {
            super.setMessage("该请求参数Is_Can_Return为空！");
            return false;
        }
        if (super.isEmpty(this.Is_Full_Give)) {
            super.setMessage("该请求参数Is_Full_Give为空！");
            return false;
        }
        if (super.isEmpty(this.Sale_Price)) {
            super.setMessage("该请求参数Sale_Price为空！");
            return false;
        }
		return true;
	}

	/**
	 * 对报文中规定最大长度的字段校验
	 * @return true:校验规定最大长度的字段正常 false:校验规定最大长度的字段异常
	 */
	public boolean checkOverBit() {
        if (super.isNotEmpty(this.Company_Code) && this.Company_Code.length() > 10) {
            super.setMessage("该请求参数Company_Code:[" + this.Company_Code + "]超过规定最大长度（10位）！");
            return false;
        }
        if (super.isNotEmpty(this.Company_Name) && this.Company_Name.length() > 40) {
            super.setMessage("该请求参数Company_Name:[" + this.Company_Name + "]超过规定最大长度（40位）！");
            return false;
        }
        if (super.isNotEmpty(this.Prod_Code) && this.Prod_Code.length() > 32) {
            super.setMessage("该请求参数Prod_Code:[" + this.Prod_Code + "]超过规定最大长度（32位）！");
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
        if (super.isNotEmpty(this.Prod_Norm) && this.Prod_Norm.length() > 10) {
            super.setMessage("该请求参数Prod_Norm:[" + this.Prod_Norm + "]超过规定最大长度（10位）！");
            return false;
        }
        if (super.isNotEmpty(this.Norm_Unit) && this.Norm_Unit.length() > 2) {
            super.setMessage("该请求参数Norm_Unit:[" + this.Norm_Unit + "]超过规定最大长度（2位）！");
            return false;
        }
        if (super.isNotEmpty(this.Price_Type) && this.Price_Type.length() > 2) {
            super.setMessage("该请求参数Price_Type:[" + this.Price_Type + "]超过规定最大长度（2位）！");
            return false;
        }
        if (super.isNotEmpty(this.Price) && this.Price.length() > 16) {
            super.setMessage("该请求参数Price:[" + this.Price + "]超过规定最大长度（16位）！");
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
        if (super.isNotEmpty(this.Prod_Brand) && this.Prod_Brand.length() > 60) {
            super.setMessage("该请求参数Prod_Brand:[" + this.Prod_Brand + "]超过规定最大长度（60位）！");
            return false;
        }
        if (super.isNotEmpty(this.Prod_Material) && this.Prod_Material.length() > 1) {
            super.setMessage("该请求参数Prod_Material:[" + this.Prod_Material + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.Prod_Lable) && this.Prod_Lable.length() > 1) {
            super.setMessage("该请求参数Prod_Lable:[" + this.Prod_Lable + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.Prod_Desc) && this.Prod_Desc.length() > 100) {
            super.setMessage("该请求参数Prod_Desc:[" + this.Prod_Desc + "]超过规定最大长度（100位）！");
            return false;
        }
        if (super.isNotEmpty(this.Prod_Usage) && this.Prod_Usage.length() > 40) {
            super.setMessage("该请求参数Prod_Usage:[" + this.Prod_Usage + "]超过规定最大长度（40位）！");
            return false;
        }
        if (super.isNotEmpty(this.Prod_Usage_Desc) && this.Prod_Usage_Desc.length() > 100) {
            super.setMessage("该请求参数Prod_Usage_Desc:[" + this.Prod_Usage_Desc + "]超过规定最大长度（100位）！");
            return false;
        }
        if (super.isNotEmpty(this.Is_Support_Cbook) && this.Is_Support_Cbook.length() > 1) {
            super.setMessage("该请求参数Is_Support_Cbook:[" + this.Is_Support_Cbook + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.Is_Sameday_Cancel) && this.Is_Sameday_Cancel.length() > 1) {
            super.setMessage("该请求参数Is_Sameday_Cancel:[" + this.Is_Sameday_Cancel + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.Is_Can_Return) && this.Is_Can_Return.length() > 1) {
            super.setMessage("该请求参数Is_Can_Return:[" + this.Is_Can_Return + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.Is_Full_Give) && this.Is_Full_Give.length() > 1) {
            super.setMessage("该请求参数Is_Full_Give:[" + this.Is_Full_Give + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.Fullgift_Spec) && this.Fullgift_Spec.length() > 10) {
            super.setMessage("该请求参数Fullgift_Spec:[" + this.Fullgift_Spec + "]超过规定最大长度（10位）！");
            return false;
        }
        if (super.isNotEmpty(this.Fullgift_Prod_Name) && this.Fullgift_Prod_Name.length() > 64) {
            super.setMessage("该请求参数Fullgift_Prod_Name:[" + this.Fullgift_Prod_Name + "]超过规定最大长度（64位）！");
            return false;
        }
        if (super.isNotEmpty(this.Fullgift_Prod_Num) && this.Fullgift_Prod_Num.length() > 10) {
            super.setMessage("该请求参数Fullgift_Prod_Num:[" + this.Fullgift_Prod_Num + "]超过规定最大长度（10位）！");
            return false;
        }
        if (super.isNotEmpty(this.Marketing_Script) && this.Marketing_Script.length() > 300) {
            super.setMessage("该请求参数Marketing_Script:[" + this.Marketing_Script + "]超过规定最大长度（300位）！");
            return false;
        }
        if (super.isNotEmpty(this.Open_Time) && this.Open_Time.length() > 6) {
            super.setMessage("该请求参数Open_Time:[" + this.Open_Time + "]超过规定最大长度（6位）！");
            return false;
        }
        if (super.isNotEmpty(this.Close_Time) && this.Close_Time.length() > 6) {
            super.setMessage("该请求参数Close_Time:[" + this.Close_Time + "]超过规定最大长度（6位）！");
            return false;
        }
        if (super.isNotEmpty(this.Total_Num) && this.Total_Num.length() > 10) {
            super.setMessage("该请求参数Total_Num:[" + this.Total_Num + "]超过规定最大长度（10位）！");
            return false;
        }
        if (super.isNotEmpty(this.Saled_Num) && this.Saled_Num.length() > 10) {
            super.setMessage("该请求参数Saled_Num:[" + this.Saled_Num + "]超过规定最大长度（10位）！");
            return false;
        }
        if (super.isNotEmpty(this.Left_Num) && this.Left_Num.length() > 10) {
            super.setMessage("该请求参数Left_Num:[" + this.Left_Num + "]超过规定最大长度（10位）！");
            return false;
        }
        if (super.isNotEmpty(this.Prj_No) && this.Prj_No.length() > 32) {
            super.setMessage("该请求参数Prj_No:[" + this.Prj_No + "]超过规定最大长度（32位）！");
            return false;
        }
        if (super.isNotEmpty(this.Prj_Name) && this.Prj_Name.length() > 64) {
            super.setMessage("该请求参数Prj_Name:[" + this.Prj_Name + "]超过规定最大长度（64位）！");
            return false;
        }
        if (super.isNotEmpty(this.Discount_Rule) && this.Discount_Rule.length() > 1) {
            super.setMessage("该请求参数Discount_Rule:[" + this.Discount_Rule + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.Discount_Cust_Level) && this.Discount_Cust_Level.length() > 32) {
            super.setMessage("该请求参数Discount_Cust_Level:[" + this.Discount_Cust_Level + "]超过规定最大长度（32位）！");
            return false;
        }
        if (super.isNotEmpty(this.Discount_Type) && this.Discount_Type.length() > 1) {
            super.setMessage("该请求参数Discount_Type:[" + this.Discount_Type + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.Discount_Base) && this.Discount_Base.length() > 10) {
            super.setMessage("该请求参数Discount_Base:[" + this.Discount_Base + "]超过规定最大长度（10位）！");
            return false;
        }
        if (super.isNotEmpty(this.Discount_Toplimit) && this.Discount_Toplimit.length() > 16) {
            super.setMessage("该请求参数Discount_Toplimit:[" + this.Discount_Toplimit + "]超过规定最大长度（16位）！");
            return false;
        }
        if (super.isNotEmpty(this.Discount) && this.Discount.length() > 16) {
            super.setMessage("该请求参数Discount:[" + this.Discount + "]超过规定最大长度（16位）！");
            return false;
        }
        if (super.isNotEmpty(this.Single_Buy_Num) && this.Single_Buy_Num.length() > 10) {
            super.setMessage("该请求参数Single_Buy_Num:[" + this.Single_Buy_Num + "]超过规定最大长度（10位）！");
            return false;
        }
        if (super.isNotEmpty(this.Cumulative_Buy_Num) && this.Cumulative_Buy_Num.length() > 10) {
            super.setMessage("该请求参数Cumulative_Buy_Num:[" + this.Cumulative_Buy_Num + "]超过规定最大长度（10位）！");
            return false;
        }
        if (super.isNotEmpty(this.Is_Allow_Rush) && this.Is_Allow_Rush.length() > 1) {
            super.setMessage("该请求参数Is_Allow_Rush:[" + this.Is_Allow_Rush + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.Rush_Start_Date) && this.Rush_Start_Date.length() > 8) {
            super.setMessage("该请求参数Rush_Start_Date:[" + this.Rush_Start_Date + "]超过规定最大长度（8位）！");
            return false;
        }
        if (super.isNotEmpty(this.Rush_Start_Time) && this.Rush_Start_Time.length() > 6) {
            super.setMessage("该请求参数Rush_Start_Time:[" + this.Rush_Start_Time + "]超过规定最大长度（6位）！");
            return false;
        }
        if (super.isNotEmpty(this.First_Onshelf_Date) && this.First_Onshelf_Date.length() > 8) {
            super.setMessage("该请求参数First_Onshelf_Date:[" + this.First_Onshelf_Date + "]超过规定最大长度（8位）！");
            return false;
        }
        if (super.isNotEmpty(this.Gram_Weight) && this.Gram_Weight.length() > 100) {
            super.setMessage("该请求参数Gram_Weight:[" + this.Gram_Weight + "]超过规定最大长度（100位）！");
            return false;
        }
        if (super.isNotEmpty(this.Sale_Price) && this.Sale_Price.length() > 16) {
            super.setMessage("该请求参数Sale_Price:[" + this.Sale_Price + "]超过规定最大长度（16位）！");
            return false;
        }
        if (super.isNotEmpty(this.Is_Support_Elecbill) && this.Is_Support_Elecbill.length() > 1) {
            super.setMessage("该请求参数Is_Support_Elecbill:[" + this.Is_Support_Elecbill + "]超过规定最大长度（1位）！");
            return false;
        }
		return true;
	}

}
