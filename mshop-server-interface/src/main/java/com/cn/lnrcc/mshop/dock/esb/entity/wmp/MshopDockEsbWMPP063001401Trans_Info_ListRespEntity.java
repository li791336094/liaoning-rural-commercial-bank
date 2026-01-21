package com.cn.lnrcc.mshop.dock.esb.entity.wmp;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import com.cn.lnrcc.framework.entity.BaseEntity;

/**
 * @金信微金融--对接服务层--ESB代理--个人财富系统--代理业务交易信息查询--产品交易统计信息查询--产品交易信息--应答--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-P063001401-产品交易统计信息查询V1.1.xlsx
 */
public class MshopDockEsbWMPP063001401Trans_Info_ListRespEntity extends BaseEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 业务日期 */
    private String Trans_Date = null;

    /** 业务类型 */
    private String Module_Id = null;

    /** 交易渠道 */
    private String Channel_Flag = null;

    /** 产品代码 */
    private String Prod_Code = null;

    /** 产品名称 */
    private String Prod_Name = null;

    /** 机构代码 */
    private String Branch_Code = null;

    /** 法人代码 */
    private String Legal_Code = null;

    /** 客户经理代码 */
    private String Cust_Manager = null;

    /** 交易总金额 */
    private String Trans_Total_Amt = null;

    /** 交易总笔数 */
    private String Trans_Total_Count = null;

	/**
	 * @return 业务日期
	 */
	public String getTrans_Date() {
		return this.Trans_Date;
	}

	/**
	 * @param 业务日期
	 */
	public void setTrans_Date(String Trans_Date) {
		this.Trans_Date = Trans_Date;
	}

	/**
	 * @return 业务类型
	 */
	public String getModule_Id() {
		return this.Module_Id;
	}

	/**
	 * @param 业务类型
	 */
	public void setModule_Id(String Module_Id) {
		this.Module_Id = Module_Id;
	}

	/**
	 * @return 交易渠道
	 */
	public String getChannel_Flag() {
		return this.Channel_Flag;
	}

	/**
	 * @param 交易渠道
	 */
	public void setChannel_Flag(String Channel_Flag) {
		this.Channel_Flag = Channel_Flag;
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
	 * @return 机构代码
	 */
	public String getBranch_Code() {
		return this.Branch_Code;
	}

	/**
	 * @param 机构代码
	 */
	public void setBranch_Code(String Branch_Code) {
		this.Branch_Code = Branch_Code;
	}

	/**
	 * @return 法人代码
	 */
	public String getLegal_Code() {
		return this.Legal_Code;
	}

	/**
	 * @param 法人代码
	 */
	public void setLegal_Code(String Legal_Code) {
		this.Legal_Code = Legal_Code;
	}

	/**
	 * @return 客户经理代码
	 */
	public String getCust_Manager() {
		return this.Cust_Manager;
	}

	/**
	 * @param 客户经理代码
	 */
	public void setCust_Manager(String Cust_Manager) {
		this.Cust_Manager = Cust_Manager;
	}

	/**
	 * @return 交易总金额
	 */
	public String getTrans_Total_Amt() {
		return this.Trans_Total_Amt;
	}

	/**
	 * @param 交易总金额
	 */
	public void setTrans_Total_Amt(String Trans_Total_Amt) {
		this.Trans_Total_Amt = Trans_Total_Amt;
	}

	/**
	 * @return 交易总笔数
	 */
	public String getTrans_Total_Count() {
		return this.Trans_Total_Count;
	}

	/**
	 * @param 交易总笔数
	 */
	public void setTrans_Total_Count(String Trans_Total_Count) {
		this.Trans_Total_Count = Trans_Total_Count;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbWMPP063001401Trans_Info_ListRespEntityMap() {

		Map<String, Object> mshopDockEsbWMPP063001401Trans_Info_ListRespEntityMap = new HashMap<String, Object>();
        // 业务日期
        if (super.isNotEmpty(this.Trans_Date)) {
            mshopDockEsbWMPP063001401Trans_Info_ListRespEntityMap.put("Trans_Date", this.Trans_Date);
        }
        // 业务类型
        if (super.isNotEmpty(this.Module_Id)) {
            mshopDockEsbWMPP063001401Trans_Info_ListRespEntityMap.put("Module_Id", this.Module_Id);
        }
        // 交易渠道
        if (super.isNotEmpty(this.Channel_Flag)) {
            mshopDockEsbWMPP063001401Trans_Info_ListRespEntityMap.put("Channel_Flag", this.Channel_Flag);
        }
        // 产品代码
        if (super.isNotEmpty(this.Prod_Code)) {
            mshopDockEsbWMPP063001401Trans_Info_ListRespEntityMap.put("Prod_Code", this.Prod_Code);
        }
        // 产品名称
        if (super.isNotEmpty(this.Prod_Name)) {
            mshopDockEsbWMPP063001401Trans_Info_ListRespEntityMap.put("Prod_Name", this.Prod_Name);
        }
        // 机构代码
        if (super.isNotEmpty(this.Branch_Code)) {
            mshopDockEsbWMPP063001401Trans_Info_ListRespEntityMap.put("Branch_Code", this.Branch_Code);
        }
        // 法人代码
        if (super.isNotEmpty(this.Legal_Code)) {
            mshopDockEsbWMPP063001401Trans_Info_ListRespEntityMap.put("Legal_Code", this.Legal_Code);
        }
        // 客户经理代码
        if (super.isNotEmpty(this.Cust_Manager)) {
            mshopDockEsbWMPP063001401Trans_Info_ListRespEntityMap.put("Cust_Manager", this.Cust_Manager);
        }
        // 交易总金额
        if (super.isNotEmpty(this.Trans_Total_Amt)) {
            mshopDockEsbWMPP063001401Trans_Info_ListRespEntityMap.put("Trans_Total_Amt", this.Trans_Total_Amt);
        }
        // 交易总笔数
        if (super.isNotEmpty(this.Trans_Total_Count)) {
            mshopDockEsbWMPP063001401Trans_Info_ListRespEntityMap.put("Trans_Total_Count", this.Trans_Total_Count);
        }
		return mshopDockEsbWMPP063001401Trans_Info_ListRespEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbWMPP063001401Trans_Info_ListRespEntityMap(Map<String, Object> mshopDockEsbWMPP063001401Trans_Info_ListRespEntityMap) {

        // 业务日期
        if (super.isNotEmpty(mshopDockEsbWMPP063001401Trans_Info_ListRespEntityMap.get("Trans_Date"))) {
            this.Trans_Date = (String) mshopDockEsbWMPP063001401Trans_Info_ListRespEntityMap.get("Trans_Date");
        }

        // 业务类型
        if (super.isNotEmpty(mshopDockEsbWMPP063001401Trans_Info_ListRespEntityMap.get("Module_Id"))) {
            this.Module_Id = (String) mshopDockEsbWMPP063001401Trans_Info_ListRespEntityMap.get("Module_Id");
        }

        // 交易渠道
        if (super.isNotEmpty(mshopDockEsbWMPP063001401Trans_Info_ListRespEntityMap.get("Channel_Flag"))) {
            this.Channel_Flag = (String) mshopDockEsbWMPP063001401Trans_Info_ListRespEntityMap.get("Channel_Flag");
        }

        // 产品代码
        if (super.isNotEmpty(mshopDockEsbWMPP063001401Trans_Info_ListRespEntityMap.get("Prod_Code"))) {
            this.Prod_Code = (String) mshopDockEsbWMPP063001401Trans_Info_ListRespEntityMap.get("Prod_Code");
        }

        // 产品名称
        if (super.isNotEmpty(mshopDockEsbWMPP063001401Trans_Info_ListRespEntityMap.get("Prod_Name"))) {
            this.Prod_Name = (String) mshopDockEsbWMPP063001401Trans_Info_ListRespEntityMap.get("Prod_Name");
        }

        // 机构代码
        if (super.isNotEmpty(mshopDockEsbWMPP063001401Trans_Info_ListRespEntityMap.get("Branch_Code"))) {
            this.Branch_Code = (String) mshopDockEsbWMPP063001401Trans_Info_ListRespEntityMap.get("Branch_Code");
        }

        // 法人代码
        if (super.isNotEmpty(mshopDockEsbWMPP063001401Trans_Info_ListRespEntityMap.get("Legal_Code"))) {
            this.Legal_Code = (String) mshopDockEsbWMPP063001401Trans_Info_ListRespEntityMap.get("Legal_Code");
        }

        // 客户经理代码
        if (super.isNotEmpty(mshopDockEsbWMPP063001401Trans_Info_ListRespEntityMap.get("Cust_Manager"))) {
            this.Cust_Manager = (String) mshopDockEsbWMPP063001401Trans_Info_ListRespEntityMap.get("Cust_Manager");
        }

        // 交易总金额
        if (super.isNotEmpty(mshopDockEsbWMPP063001401Trans_Info_ListRespEntityMap.get("Trans_Total_Amt"))) {
            this.Trans_Total_Amt = (String) mshopDockEsbWMPP063001401Trans_Info_ListRespEntityMap.get("Trans_Total_Amt");
        }

        // 交易总笔数
        if (super.isNotEmpty(mshopDockEsbWMPP063001401Trans_Info_ListRespEntityMap.get("Trans_Total_Count"))) {
            this.Trans_Total_Count = (String) mshopDockEsbWMPP063001401Trans_Info_ListRespEntityMap.get("Trans_Total_Count");
        }

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbWMPP063001401Trans_Info_ListRespEntity(MshopDockEsbWMPP063001401Trans_Info_ListRespEntity mshopDockEsbWMPP063001401Trans_Info_ListRespEntity) {

        // 业务日期
        this.Trans_Date = mshopDockEsbWMPP063001401Trans_Info_ListRespEntity.getTrans_Date();

        // 业务类型
        this.Module_Id = mshopDockEsbWMPP063001401Trans_Info_ListRespEntity.getModule_Id();

        // 交易渠道
        this.Channel_Flag = mshopDockEsbWMPP063001401Trans_Info_ListRespEntity.getChannel_Flag();

        // 产品代码
        this.Prod_Code = mshopDockEsbWMPP063001401Trans_Info_ListRespEntity.getProd_Code();

        // 产品名称
        this.Prod_Name = mshopDockEsbWMPP063001401Trans_Info_ListRespEntity.getProd_Name();

        // 机构代码
        this.Branch_Code = mshopDockEsbWMPP063001401Trans_Info_ListRespEntity.getBranch_Code();

        // 法人代码
        this.Legal_Code = mshopDockEsbWMPP063001401Trans_Info_ListRespEntity.getLegal_Code();

        // 客户经理代码
        this.Cust_Manager = mshopDockEsbWMPP063001401Trans_Info_ListRespEntity.getCust_Manager();

        // 交易总金额
        this.Trans_Total_Amt = mshopDockEsbWMPP063001401Trans_Info_ListRespEntity.getTrans_Total_Amt();

        // 交易总笔数
        this.Trans_Total_Count = mshopDockEsbWMPP063001401Trans_Info_ListRespEntity.getTrans_Total_Count();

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
        if (super.isNotEmpty(this.Trans_Date) && this.Trans_Date.length() > 8) {
            super.setMessage("该请求参数Trans_Date:[" + this.Trans_Date + "]超过规定最大长度（8位）！");
            return false;
        }
        if (super.isNotEmpty(this.Module_Id) && this.Module_Id.length() > 1) {
            super.setMessage("该请求参数Module_Id:[" + this.Module_Id + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.Channel_Flag) && this.Channel_Flag.length() > 32) {
            super.setMessage("该请求参数Channel_Flag:[" + this.Channel_Flag + "]超过规定最大长度（32位）！");
            return false;
        }
        if (super.isNotEmpty(this.Prod_Code) && this.Prod_Code.length() > 32) {
            super.setMessage("该请求参数Prod_Code:[" + this.Prod_Code + "]超过规定最大长度（32位）！");
            return false;
        }
        if (super.isNotEmpty(this.Prod_Name) && this.Prod_Name.length() > 200) {
            super.setMessage("该请求参数Prod_Name:[" + this.Prod_Name + "]超过规定最大长度（200位）！");
            return false;
        }
        if (super.isNotEmpty(this.Branch_Code) && this.Branch_Code.length() > 8) {
            super.setMessage("该请求参数Branch_Code:[" + this.Branch_Code + "]超过规定最大长度（8位）！");
            return false;
        }
        if (super.isNotEmpty(this.Legal_Code) && this.Legal_Code.length() > 8) {
            super.setMessage("该请求参数Legal_Code:[" + this.Legal_Code + "]超过规定最大长度（8位）！");
            return false;
        }
        if (super.isNotEmpty(this.Cust_Manager) && this.Cust_Manager.length() > 32) {
            super.setMessage("该请求参数Cust_Manager:[" + this.Cust_Manager + "]超过规定最大长度（32位）！");
            return false;
        }
        if (super.isNotEmpty(this.Trans_Total_Amt) && this.Trans_Total_Amt.length() > 32) {
            super.setMessage("该请求参数Trans_Total_Amt:[" + this.Trans_Total_Amt + "]超过规定最大长度（32位）！");
            return false;
        }
        if (super.isNotEmpty(this.Trans_Total_Count) && this.Trans_Total_Count.length() > 32) {
            super.setMessage("该请求参数Trans_Total_Count:[" + this.Trans_Total_Count + "]超过规定最大长度（32位）！");
            return false;
        }
		return true;
	}

}
