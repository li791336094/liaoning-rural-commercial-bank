package com.cn.lnrcc.mshop.dock.esb.entity.wmp;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import com.cn.lnrcc.framework.entity.BaseEntity;

/**
 * @金信微金融--对接服务层--ESB代理--个人财富系统--保险代销业务信息查询--保险产品列表查询--循环体--应答--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-P063001012-保险产品列表查询V1.1.xlsx
 */
public class MshopDockEsbWMPP063001012TermRespEntity extends BaseEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 缴费年期类型 */
    private String Charge_Type = null;

    /** 缴费年期 */
    private String Charge_Value = null;

    /** 保障年期类型 */
    private String Cover_Type = null;

    /** 保障年期 */
    private String Cover_Value = null;

    /** 保险产品代码 */
    private String Insure_Prod_Cd2 = null;

    /** 起售金额2 */
    private String Start_Amount = null;

    /** 递增金额2 */
    private String Incre_Amount = null;

	/**
	 * @return 缴费年期类型
	 */
	public String getCharge_Type() {
		return this.Charge_Type;
	}

	/**
	 * @param 缴费年期类型
	 */
	public void setCharge_Type(String Charge_Type) {
		this.Charge_Type = Charge_Type;
	}

	/**
	 * @return 缴费年期
	 */
	public String getCharge_Value() {
		return this.Charge_Value;
	}

	/**
	 * @param 缴费年期
	 */
	public void setCharge_Value(String Charge_Value) {
		this.Charge_Value = Charge_Value;
	}

	/**
	 * @return 保障年期类型
	 */
	public String getCover_Type() {
		return this.Cover_Type;
	}

	/**
	 * @param 保障年期类型
	 */
	public void setCover_Type(String Cover_Type) {
		this.Cover_Type = Cover_Type;
	}

	/**
	 * @return 保障年期
	 */
	public String getCover_Value() {
		return this.Cover_Value;
	}

	/**
	 * @param 保障年期
	 */
	public void setCover_Value(String Cover_Value) {
		this.Cover_Value = Cover_Value;
	}

	/**
	 * @return 保险产品代码
	 */
	public String getInsure_Prod_Cd2() {
		return this.Insure_Prod_Cd2;
	}

	/**
	 * @param 保险产品代码
	 */
	public void setInsure_Prod_Cd2(String Insure_Prod_Cd2) {
		this.Insure_Prod_Cd2 = Insure_Prod_Cd2;
	}

	/**
	 * @return 起售金额2
	 */
	public String getStart_Amount() {
		return this.Start_Amount;
	}

	/**
	 * @param 起售金额2
	 */
	public void setStart_Amount(String Start_Amount) {
		this.Start_Amount = Start_Amount;
	}

	/**
	 * @return 递增金额2
	 */
	public String getIncre_Amount() {
		return this.Incre_Amount;
	}

	/**
	 * @param 递增金额2
	 */
	public void setIncre_Amount(String Incre_Amount) {
		this.Incre_Amount = Incre_Amount;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbWMPP063001012TermRespEntityMap() {

		Map<String, Object> mshopDockEsbWMPP063001012TermRespEntityMap = new HashMap<String, Object>();
        // 缴费年期类型
        if (super.isNotEmpty(this.Charge_Type)) {
            mshopDockEsbWMPP063001012TermRespEntityMap.put("Charge_Type", this.Charge_Type);
        }
        // 缴费年期
        if (super.isNotEmpty(this.Charge_Value)) {
            mshopDockEsbWMPP063001012TermRespEntityMap.put("Charge_Value", this.Charge_Value);
        }
        // 保障年期类型
        if (super.isNotEmpty(this.Cover_Type)) {
            mshopDockEsbWMPP063001012TermRespEntityMap.put("Cover_Type", this.Cover_Type);
        }
        // 保障年期
        if (super.isNotEmpty(this.Cover_Value)) {
            mshopDockEsbWMPP063001012TermRespEntityMap.put("Cover_Value", this.Cover_Value);
        }
        // 保险产品代码
        if (super.isNotEmpty(this.Insure_Prod_Cd2)) {
            mshopDockEsbWMPP063001012TermRespEntityMap.put("Insure_Prod_Cd2", this.Insure_Prod_Cd2);
        }
        // 起售金额2
        if (super.isNotEmpty(this.Start_Amount)) {
            mshopDockEsbWMPP063001012TermRespEntityMap.put("Start_Amount", this.Start_Amount);
        }
        // 递增金额2
        if (super.isNotEmpty(this.Incre_Amount)) {
            mshopDockEsbWMPP063001012TermRespEntityMap.put("Incre_Amount", this.Incre_Amount);
        }
		return mshopDockEsbWMPP063001012TermRespEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbWMPP063001012TermRespEntityMap(Map<String, Object> mshopDockEsbWMPP063001012TermRespEntityMap) {

        // 缴费年期类型
        if (super.isNotEmpty(mshopDockEsbWMPP063001012TermRespEntityMap.get("Charge_Type"))) {
            this.Charge_Type = (String) mshopDockEsbWMPP063001012TermRespEntityMap.get("Charge_Type");
        }

        // 缴费年期
        if (super.isNotEmpty(mshopDockEsbWMPP063001012TermRespEntityMap.get("Charge_Value"))) {
            this.Charge_Value = (String) mshopDockEsbWMPP063001012TermRespEntityMap.get("Charge_Value");
        }

        // 保障年期类型
        if (super.isNotEmpty(mshopDockEsbWMPP063001012TermRespEntityMap.get("Cover_Type"))) {
            this.Cover_Type = (String) mshopDockEsbWMPP063001012TermRespEntityMap.get("Cover_Type");
        }

        // 保障年期
        if (super.isNotEmpty(mshopDockEsbWMPP063001012TermRespEntityMap.get("Cover_Value"))) {
            this.Cover_Value = (String) mshopDockEsbWMPP063001012TermRespEntityMap.get("Cover_Value");
        }

        // 保险产品代码
        if (super.isNotEmpty(mshopDockEsbWMPP063001012TermRespEntityMap.get("Insure_Prod_Cd2"))) {
            this.Insure_Prod_Cd2 = (String) mshopDockEsbWMPP063001012TermRespEntityMap.get("Insure_Prod_Cd2");
        }

        // 起售金额2
        if (super.isNotEmpty(mshopDockEsbWMPP063001012TermRespEntityMap.get("Start_Amount"))) {
            this.Start_Amount = (String) mshopDockEsbWMPP063001012TermRespEntityMap.get("Start_Amount");
        }

        // 递增金额2
        if (super.isNotEmpty(mshopDockEsbWMPP063001012TermRespEntityMap.get("Incre_Amount"))) {
            this.Incre_Amount = (String) mshopDockEsbWMPP063001012TermRespEntityMap.get("Incre_Amount");
        }

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbWMPP063001012TermRespEntity(MshopDockEsbWMPP063001012TermRespEntity mshopDockEsbWMPP063001012TermRespEntity) {

        // 缴费年期类型
        this.Charge_Type = mshopDockEsbWMPP063001012TermRespEntity.getCharge_Type();

        // 缴费年期
        this.Charge_Value = mshopDockEsbWMPP063001012TermRespEntity.getCharge_Value();

        // 保障年期类型
        this.Cover_Type = mshopDockEsbWMPP063001012TermRespEntity.getCover_Type();

        // 保障年期
        this.Cover_Value = mshopDockEsbWMPP063001012TermRespEntity.getCover_Value();

        // 保险产品代码
        this.Insure_Prod_Cd2 = mshopDockEsbWMPP063001012TermRespEntity.getInsure_Prod_Cd2();

        // 起售金额2
        this.Start_Amount = mshopDockEsbWMPP063001012TermRespEntity.getStart_Amount();

        // 递增金额2
        this.Incre_Amount = mshopDockEsbWMPP063001012TermRespEntity.getIncre_Amount();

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
        if (super.isNotEmpty(this.Charge_Type) && this.Charge_Type.length() > 2) {
            super.setMessage("该请求参数Charge_Type:[" + this.Charge_Type + "]超过规定最大长度（2位）！");
            return false;
        }
        if (super.isNotEmpty(this.Charge_Value) && this.Charge_Value.length() > 3) {
            super.setMessage("该请求参数Charge_Value:[" + this.Charge_Value + "]超过规定最大长度（3位）！");
            return false;
        }
        if (super.isNotEmpty(this.Cover_Type) && this.Cover_Type.length() > 2) {
            super.setMessage("该请求参数Cover_Type:[" + this.Cover_Type + "]超过规定最大长度（2位）！");
            return false;
        }
        if (super.isNotEmpty(this.Cover_Value) && this.Cover_Value.length() > 3) {
            super.setMessage("该请求参数Cover_Value:[" + this.Cover_Value + "]超过规定最大长度（3位）！");
            return false;
        }
        if (super.isNotEmpty(this.Insure_Prod_Cd2) && this.Insure_Prod_Cd2.length() > 30) {
            super.setMessage("该请求参数Insure_Prod_Cd2:[" + this.Insure_Prod_Cd2 + "]超过规定最大长度（30位）！");
            return false;
        }
        if (super.isNotEmpty(this.Start_Amount) && this.Start_Amount.length() > 21) {
            super.setMessage("该请求参数Start_Amount:[" + this.Start_Amount + "]超过规定最大长度（21位）！");
            return false;
        }
        if (super.isNotEmpty(this.Incre_Amount) && this.Incre_Amount.length() > 21) {
            super.setMessage("该请求参数Incre_Amount:[" + this.Incre_Amount + "]超过规定最大长度（21位）！");
            return false;
        }
		return true;
	}

}
