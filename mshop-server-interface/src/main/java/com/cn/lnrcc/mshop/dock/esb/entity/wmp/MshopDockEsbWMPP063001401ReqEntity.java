package com.cn.lnrcc.mshop.dock.esb.entity.wmp;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/**
 * @金信微金融--对接服务层--ESB代理--个人财富系统--代理业务交易信息查询--产品交易统计信息查询--请求--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-P063001401-产品交易统计信息查询V1.0.xlsx
 */
public class MshopDockEsbWMPP063001401ReqEntity extends MshopDockEsbWMPCommonReqEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 业务日期 */
    private String Trans_Date = null;

    /** 业务类型 */
    private String Module_Id = null;

    /** 交易渠道 */
    private String Channel_Flag = null;

    /** 产品代码 */
    private String Prod_Code = null;

    /** 机构代码 */
    private String Branch_Code = null;

    /** 客户经理代码 */
    private String Cust_Manager = null;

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
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbWMPP063001401ReqEntityMap() {

		Map<String, Object> mshopDockEsbWMPP063001401ReqEntityMap = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbWMPP063001401ReqEntityMapBody = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbWMPP063001401ReqEntityMapAppHead = super.getMshopDockEsbWMPCommonReqEntityMap();
        if (mshopDockEsbWMPP063001401ReqEntityMapAppHead != null
        		&& !mshopDockEsbWMPP063001401ReqEntityMapAppHead.isEmpty()
        		&& mshopDockEsbWMPP063001401ReqEntityMapAppHead.size() > 0) {
            mshopDockEsbWMPP063001401ReqEntityMapBody.put("AppHead", mshopDockEsbWMPP063001401ReqEntityMapAppHead);
        }
        // 业务日期
        mshopDockEsbWMPP063001401ReqEntityMapBody.put("Trans_Date", this.Trans_Date);
        // 业务类型
        mshopDockEsbWMPP063001401ReqEntityMapBody.put("Module_Id", this.Module_Id);
        // 交易渠道
        mshopDockEsbWMPP063001401ReqEntityMapBody.put("Channel_Flag", this.Channel_Flag);
        // 产品代码
        if (super.isNotEmpty(this.Prod_Code)) {
            mshopDockEsbWMPP063001401ReqEntityMapBody.put("Prod_Code", this.Prod_Code);
        }
        // 机构代码
        if (super.isNotEmpty(this.Branch_Code)) {
            mshopDockEsbWMPP063001401ReqEntityMapBody.put("Branch_Code", this.Branch_Code);
        }
        // 客户经理代码
        if (super.isNotEmpty(this.Cust_Manager)) {
            mshopDockEsbWMPP063001401ReqEntityMapBody.put("Cust_Manager", this.Cust_Manager);
        }
        mshopDockEsbWMPP063001401ReqEntityMap.put("Head", super.getMshopDockEsbCommonEntityMap());
        mshopDockEsbWMPP063001401ReqEntityMap.put("Body", mshopDockEsbWMPP063001401ReqEntityMapBody);
		return mshopDockEsbWMPP063001401ReqEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbWMPP063001401ReqEntityMap(Map<String, Object> mshopDockEsbWMPP063001401ReqEntityMap) {

        Map<String, Object> mshopDockEsbWMPP063001401ReqEntityMapHead = (Map<String, Object>) mshopDockEsbWMPP063001401ReqEntityMap.get("Head");
        Map<String, Object> mshopDockEsbWMPP063001401ReqEntityMapBody = (Map<String, Object>) mshopDockEsbWMPP063001401ReqEntityMap.get("Body");
        if (mshopDockEsbWMPP063001401ReqEntityMapHead != null
        		&& !mshopDockEsbWMPP063001401ReqEntityMapHead.isEmpty()
        		&& mshopDockEsbWMPP063001401ReqEntityMapHead.size() > 0) {
            super.setMshopDockEsbCommonEntityMap(mshopDockEsbWMPP063001401ReqEntityMapHead);
        }
        if (mshopDockEsbWMPP063001401ReqEntityMapBody == null
        		|| mshopDockEsbWMPP063001401ReqEntityMapBody.isEmpty()
        		|| mshopDockEsbWMPP063001401ReqEntityMapBody.size() == 0) {
            return;
        }
        Map<String, Object> mshopDockEsbWMPP063001401ReqEntityMapAppHead = (Map<String, Object>) mshopDockEsbWMPP063001401ReqEntityMapBody.get("AppHead");
        if (mshopDockEsbWMPP063001401ReqEntityMapAppHead != null
        		&& !mshopDockEsbWMPP063001401ReqEntityMapAppHead.isEmpty()
        		&& mshopDockEsbWMPP063001401ReqEntityMapAppHead.size() > 0) {
            super.setMshopDockEsbWMPCommonReqEntityMap(mshopDockEsbWMPP063001401ReqEntityMapAppHead);
        }
        // 业务日期
        this.Trans_Date = (String) mshopDockEsbWMPP063001401ReqEntityMapBody.get("Trans_Date");
        // 业务类型
        this.Module_Id = (String) mshopDockEsbWMPP063001401ReqEntityMapBody.get("Module_Id");
        // 交易渠道
        this.Channel_Flag = (String) mshopDockEsbWMPP063001401ReqEntityMapBody.get("Channel_Flag");
        // 产品代码
        if (super.isNotEmpty(mshopDockEsbWMPP063001401ReqEntityMapBody.get("Prod_Code"))) {
            this.Prod_Code = (String) mshopDockEsbWMPP063001401ReqEntityMapBody.get("Prod_Code");
        }

        // 机构代码
        if (super.isNotEmpty(mshopDockEsbWMPP063001401ReqEntityMapBody.get("Branch_Code"))) {
            this.Branch_Code = (String) mshopDockEsbWMPP063001401ReqEntityMapBody.get("Branch_Code");
        }

        // 客户经理代码
        if (super.isNotEmpty(mshopDockEsbWMPP063001401ReqEntityMapBody.get("Cust_Manager"))) {
            this.Cust_Manager = (String) mshopDockEsbWMPP063001401ReqEntityMapBody.get("Cust_Manager");
        }

	}

	/**
	 * 对报文中非空字段校验
	 * @return true:校验必须字段正常 false:校验必须字段异常
	 */
	public boolean checkIsEmpty() {
        if (super.isEmpty(this.Trans_Date)) {
            super.setMessage("该请求参数Trans_Date为空！");
            return false;
        }
        if (super.isEmpty(this.Module_Id)) {
            super.setMessage("该请求参数Module_Id为空！");
            return false;
        }
        if (super.isEmpty(this.Channel_Flag)) {
            super.setMessage("该请求参数Channel_Flag为空！");
            return false;
        }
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
        if (super.isNotEmpty(this.Branch_Code) && this.Branch_Code.length() > 8) {
            super.setMessage("该请求参数Branch_Code:[" + this.Branch_Code + "]超过规定最大长度（8位）！");
            return false;
        }
        if (super.isNotEmpty(this.Cust_Manager) && this.Cust_Manager.length() > 32) {
            super.setMessage("该请求参数Cust_Manager:[" + this.Cust_Manager + "]超过规定最大长度（32位）！");
            return false;
        }
		return true;
	}

}
