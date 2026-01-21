package com.cn.lnrcc.mshop.dock.esb.entity.wmp;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import com.cn.lnrcc.mshop.dock.esb.entity.MshopDockEsbCommonEntity;

/**
 * @金信微金融--对接服务层--ESB代理--个人财富系统系统报文头--通用--请求--实体
 * @author 包洪利
 * @version V1.0
 */
public class MshopDockEsbWMPCommonReqEntity extends MshopDockEsbCommonEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 交易机构编号 */
    private String Tx_Org_Num = null;

    /** 交易柜员编号 */
    private String Tx_Teller_Num = null;

    /** 交易柜员姓名 */
    private String Tx_Teller_Name = null;

    /** 复核柜员编号 */
    private String Check_Teller_Num = null;

    /** 授权柜员编号 */
    private String Empower_Teller_Num = null;

    /** 客户类型 */
    private String Customer_Type = null;

    /** 交易IP地址 */
    private String Tx_Ip_Addr = null;

    /** 交易MAC地址 */
    private String Tx_Mac_Addr = null;

    /** 国际移动设备识别码 */
    private String Imei = null;

    /** 通用统一识别码 */
    private String Uuid = null;

    /** 双录流水号 */
    private String DouRec_Trans_Serno = null;

    /** 双录模型编号 */
    private String DouRec_Trans_Model = null;

    /** 双录影像业务时间 */
    private String DouRec_Trans_Time = null;

    /** 可回溯流水号1 */
    private String TracBack_Trans_Serno = null;

    /** 可回溯流水号2 */
    private String TracBack_Trans_Serno2 = null;

	/**
	 * @return 交易机构编号
	 */
	public String getTx_Org_Num() {
		return this.Tx_Org_Num;
	}

	/**
	 * @param 交易机构编号
	 */
	public void setTx_Org_Num(String Tx_Org_Num) {
		this.Tx_Org_Num = Tx_Org_Num;
	}

	/**
	 * @return 交易柜员编号
	 */
	public String getTx_Teller_Num() {
		return this.Tx_Teller_Num;
	}

	/**
	 * @param 交易柜员编号
	 */
	public void setTx_Teller_Num(String Tx_Teller_Num) {
		this.Tx_Teller_Num = Tx_Teller_Num;
	}

	/**
	 * @return 交易柜员姓名
	 */
	public String getTx_Teller_Name() {
		return this.Tx_Teller_Name;
	}

	/**
	 * @param 交易柜员姓名
	 */
	public void setTx_Teller_Name(String Tx_Teller_Name) {
		this.Tx_Teller_Name = Tx_Teller_Name;
	}

	/**
	 * @return 复核柜员编号
	 */
	public String getCheck_Teller_Num() {
		return this.Check_Teller_Num;
	}

	/**
	 * @param 复核柜员编号
	 */
	public void setCheck_Teller_Num(String Check_Teller_Num) {
		this.Check_Teller_Num = Check_Teller_Num;
	}

	/**
	 * @return 授权柜员编号
	 */
	public String getEmpower_Teller_Num() {
		return this.Empower_Teller_Num;
	}

	/**
	 * @param 授权柜员编号
	 */
	public void setEmpower_Teller_Num(String Empower_Teller_Num) {
		this.Empower_Teller_Num = Empower_Teller_Num;
	}

	/**
	 * @return 客户类型
	 */
	public String getCustomer_Type() {
		return this.Customer_Type;
	}

	/**
	 * @param 客户类型
	 */
	public void setCustomer_Type(String Customer_Type) {
		this.Customer_Type = Customer_Type;
	}

	/**
	 * @return 交易IP地址
	 */
	public String getTx_Ip_Addr() {
		return this.Tx_Ip_Addr;
	}

	/**
	 * @param 交易IP地址
	 */
	public void setTx_Ip_Addr(String Tx_Ip_Addr) {
		this.Tx_Ip_Addr = Tx_Ip_Addr;
	}

	/**
	 * @return 交易MAC地址
	 */
	public String getTx_Mac_Addr() {
		return this.Tx_Mac_Addr;
	}

	/**
	 * @param 交易MAC地址
	 */
	public void setTx_Mac_Addr(String Tx_Mac_Addr) {
		this.Tx_Mac_Addr = Tx_Mac_Addr;
	}

	/**
	 * @return 国际移动设备识别码
	 */
	public String getImei() {
		return this.Imei;
	}

	/**
	 * @param 国际移动设备识别码
	 */
	public void setImei(String Imei) {
		this.Imei = Imei;
	}

	/**
	 * @return 通用统一识别码
	 */
	public String getUuid() {
		return this.Uuid;
	}

	/**
	 * @param 通用统一识别码
	 */
	public void setUuid(String Uuid) {
		this.Uuid = Uuid;
	}

	/**
	 * @return 双录流水号
	 */
	public String getDouRec_Trans_Serno() {
		return this.DouRec_Trans_Serno;
	}

	/**
	 * @param 双录流水号
	 */
	public void setDouRec_Trans_Serno(String DouRec_Trans_Serno) {
		this.DouRec_Trans_Serno = DouRec_Trans_Serno;
	}

	/**
	 * @return 双录模型编号
	 */
	public String getDouRec_Trans_Model() {
		return this.DouRec_Trans_Model;
	}

	/**
	 * @param 双录模型编号
	 */
	public void setDouRec_Trans_Model(String DouRec_Trans_Model) {
		this.DouRec_Trans_Model = DouRec_Trans_Model;
	}

	/**
	 * @return 双录影像业务时间
	 */
	public String getDouRec_Trans_Time() {
		return this.DouRec_Trans_Time;
	}

	/**
	 * @param 双录影像业务时间
	 */
	public void setDouRec_Trans_Time(String DouRec_Trans_Time) {
		this.DouRec_Trans_Time = DouRec_Trans_Time;
	}

	/**
	 * @return 可回溯流水号1
	 */
	public String getTracBack_Trans_Serno() {
		return this.TracBack_Trans_Serno;
	}

	/**
	 * @param 可回溯流水号1
	 */
	public void setTracBack_Trans_Serno(String TracBack_Trans_Serno) {
		this.TracBack_Trans_Serno = TracBack_Trans_Serno;
	}

	/**
	 * @return 可回溯流水号2
	 */
	public String getTracBack_Trans_Serno2() {
		return this.TracBack_Trans_Serno2;
	}

	/**
	 * @param 可回溯流水号2
	 */
	public void setTracBack_Trans_Serno2(String TracBack_Trans_Serno2) {
		this.TracBack_Trans_Serno2 = TracBack_Trans_Serno2;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbWMPCommonReqEntityMap() {

		Map<String, Object> mshopDockEsbWMPCommonReqEntityMap = new HashMap<String, Object>();
        // 交易机构编号
        if (super.isNotEmpty(this.Tx_Org_Num)) {
            mshopDockEsbWMPCommonReqEntityMap.put("Tx_Org_Num", this.Tx_Org_Num);
        }
        // 交易柜员编号
        if (super.isNotEmpty(this.Tx_Teller_Num)) {
            mshopDockEsbWMPCommonReqEntityMap.put("Tx_Teller_Num", this.Tx_Teller_Num);
        }
        // 交易柜员姓名
        if (super.isNotEmpty(this.Tx_Teller_Name)) {
            mshopDockEsbWMPCommonReqEntityMap.put("Tx_Teller_Name", this.Tx_Teller_Name);
        }
        // 复核柜员编号
        if (super.isNotEmpty(this.Check_Teller_Num)) {
            mshopDockEsbWMPCommonReqEntityMap.put("Check_Teller_Num", this.Check_Teller_Num);
        }
        // 授权柜员编号
        if (super.isNotEmpty(this.Empower_Teller_Num)) {
            mshopDockEsbWMPCommonReqEntityMap.put("Empower_Teller_Num", this.Empower_Teller_Num);
        }
        // 客户类型
        mshopDockEsbWMPCommonReqEntityMap.put("Customer_Type", this.Customer_Type);
        // 交易IP地址
        if (super.isNotEmpty(this.Tx_Ip_Addr)) {
            mshopDockEsbWMPCommonReqEntityMap.put("Tx_Ip_Addr", this.Tx_Ip_Addr);
        }
        // 交易MAC地址
        if (super.isNotEmpty(this.Tx_Mac_Addr)) {
            mshopDockEsbWMPCommonReqEntityMap.put("Tx_Mac_Addr", this.Tx_Mac_Addr);
        }
        // 国际移动设备识别码
        if (super.isNotEmpty(this.Imei)) {
            mshopDockEsbWMPCommonReqEntityMap.put("Imei", this.Imei);
        }
        // 通用统一识别码
        if (super.isNotEmpty(this.Uuid)) {
            mshopDockEsbWMPCommonReqEntityMap.put("Uuid", this.Uuid);
        }
        // 双录流水号
        if (super.isNotEmpty(this.DouRec_Trans_Serno)) {
            mshopDockEsbWMPCommonReqEntityMap.put("DouRec_Trans_Serno", this.DouRec_Trans_Serno);
        }
        // 双录模型编号
        if (super.isNotEmpty(this.DouRec_Trans_Model)) {
            mshopDockEsbWMPCommonReqEntityMap.put("DouRec_Trans_Model", this.DouRec_Trans_Model);
        }
        // 双录影像业务时间
        if (super.isNotEmpty(this.DouRec_Trans_Time)) {
            mshopDockEsbWMPCommonReqEntityMap.put("DouRec_Trans_Time", this.DouRec_Trans_Time);
        }
        // 可回溯流水号1
        if (super.isNotEmpty(this.TracBack_Trans_Serno)) {
            mshopDockEsbWMPCommonReqEntityMap.put("TracBack_Trans_Serno", this.TracBack_Trans_Serno);
        }
        // 可回溯流水号2
        if (super.isNotEmpty(this.TracBack_Trans_Serno2)) {
            mshopDockEsbWMPCommonReqEntityMap.put("TracBack_Trans_Serno2", this.TracBack_Trans_Serno2);
        }
		return mshopDockEsbWMPCommonReqEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbWMPCommonReqEntityMap(Map<String, Object> mshopDockEsbWMPCommonReqEntityMap) {

        // 交易机构编号
        if (super.isNotEmpty(mshopDockEsbWMPCommonReqEntityMap.get("Tx_Org_Num"))) {
            this.Tx_Org_Num = (String) mshopDockEsbWMPCommonReqEntityMap.get("Tx_Org_Num");
        }

        // 交易柜员编号
        if (super.isNotEmpty(mshopDockEsbWMPCommonReqEntityMap.get("Tx_Teller_Num"))) {
            this.Tx_Teller_Num = (String) mshopDockEsbWMPCommonReqEntityMap.get("Tx_Teller_Num");
        }

        // 交易柜员姓名
        if (super.isNotEmpty(mshopDockEsbWMPCommonReqEntityMap.get("Tx_Teller_Name"))) {
            this.Tx_Teller_Name = (String) mshopDockEsbWMPCommonReqEntityMap.get("Tx_Teller_Name");
        }

        // 复核柜员编号
        if (super.isNotEmpty(mshopDockEsbWMPCommonReqEntityMap.get("Check_Teller_Num"))) {
            this.Check_Teller_Num = (String) mshopDockEsbWMPCommonReqEntityMap.get("Check_Teller_Num");
        }

        // 授权柜员编号
        if (super.isNotEmpty(mshopDockEsbWMPCommonReqEntityMap.get("Empower_Teller_Num"))) {
            this.Empower_Teller_Num = (String) mshopDockEsbWMPCommonReqEntityMap.get("Empower_Teller_Num");
        }

        // 客户类型
        this.Customer_Type = (String) mshopDockEsbWMPCommonReqEntityMap.get("Customer_Type");
        // 交易IP地址
        if (super.isNotEmpty(mshopDockEsbWMPCommonReqEntityMap.get("Tx_Ip_Addr"))) {
            this.Tx_Ip_Addr = (String) mshopDockEsbWMPCommonReqEntityMap.get("Tx_Ip_Addr");
        }

        // 交易MAC地址
        if (super.isNotEmpty(mshopDockEsbWMPCommonReqEntityMap.get("Tx_Mac_Addr"))) {
            this.Tx_Mac_Addr = (String) mshopDockEsbWMPCommonReqEntityMap.get("Tx_Mac_Addr");
        }

        // 国际移动设备识别码
        if (super.isNotEmpty(mshopDockEsbWMPCommonReqEntityMap.get("Imei"))) {
            this.Imei = (String) mshopDockEsbWMPCommonReqEntityMap.get("Imei");
        }

        // 通用统一识别码
        if (super.isNotEmpty(mshopDockEsbWMPCommonReqEntityMap.get("Uuid"))) {
            this.Uuid = (String) mshopDockEsbWMPCommonReqEntityMap.get("Uuid");
        }

        // 双录流水号
        if (super.isNotEmpty(mshopDockEsbWMPCommonReqEntityMap.get("DouRec_Trans_Serno"))) {
            this.DouRec_Trans_Serno = (String) mshopDockEsbWMPCommonReqEntityMap.get("DouRec_Trans_Serno");
        }

        // 双录模型编号
        if (super.isNotEmpty(mshopDockEsbWMPCommonReqEntityMap.get("DouRec_Trans_Model"))) {
            this.DouRec_Trans_Model = (String) mshopDockEsbWMPCommonReqEntityMap.get("DouRec_Trans_Model");
        }

        // 双录影像业务时间
        if (super.isNotEmpty(mshopDockEsbWMPCommonReqEntityMap.get("DouRec_Trans_Time"))) {
            this.DouRec_Trans_Time = (String) mshopDockEsbWMPCommonReqEntityMap.get("DouRec_Trans_Time");
        }

        // 可回溯流水号1
        if (super.isNotEmpty(mshopDockEsbWMPCommonReqEntityMap.get("TracBack_Trans_Serno"))) {
            this.TracBack_Trans_Serno = (String) mshopDockEsbWMPCommonReqEntityMap.get("TracBack_Trans_Serno");
        }

        // 可回溯流水号2
        if (super.isNotEmpty(mshopDockEsbWMPCommonReqEntityMap.get("TracBack_Trans_Serno2"))) {
            this.TracBack_Trans_Serno2 = (String) mshopDockEsbWMPCommonReqEntityMap.get("TracBack_Trans_Serno2");
        }

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbWMPCommonReqEntity(MshopDockEsbWMPCommonReqEntity mshopDockEsbWMPCommonReqEntity) {

        // 交易机构编号
        this.Tx_Org_Num = mshopDockEsbWMPCommonReqEntity.getTx_Org_Num();

        // 交易柜员编号
        this.Tx_Teller_Num = mshopDockEsbWMPCommonReqEntity.getTx_Teller_Num();

        // 交易柜员姓名
        this.Tx_Teller_Name = mshopDockEsbWMPCommonReqEntity.getTx_Teller_Name();

        // 复核柜员编号
        this.Check_Teller_Num = mshopDockEsbWMPCommonReqEntity.getCheck_Teller_Num();

        // 授权柜员编号
        this.Empower_Teller_Num = mshopDockEsbWMPCommonReqEntity.getEmpower_Teller_Num();

        // 客户类型
        this.Customer_Type = mshopDockEsbWMPCommonReqEntity.getCustomer_Type();

        // 交易IP地址
        this.Tx_Ip_Addr = mshopDockEsbWMPCommonReqEntity.getTx_Ip_Addr();

        // 交易MAC地址
        this.Tx_Mac_Addr = mshopDockEsbWMPCommonReqEntity.getTx_Mac_Addr();

        // 国际移动设备识别码
        this.Imei = mshopDockEsbWMPCommonReqEntity.getImei();

        // 通用统一识别码
        this.Uuid = mshopDockEsbWMPCommonReqEntity.getUuid();

        // 双录流水号
        this.DouRec_Trans_Serno = mshopDockEsbWMPCommonReqEntity.getDouRec_Trans_Serno();

        // 双录模型编号
        this.DouRec_Trans_Model = mshopDockEsbWMPCommonReqEntity.getDouRec_Trans_Model();

        // 双录影像业务时间
        this.DouRec_Trans_Time = mshopDockEsbWMPCommonReqEntity.getDouRec_Trans_Time();

        // 可回溯流水号1
        this.TracBack_Trans_Serno = mshopDockEsbWMPCommonReqEntity.getTracBack_Trans_Serno();

        // 可回溯流水号2
        this.TracBack_Trans_Serno2 = mshopDockEsbWMPCommonReqEntity.getTracBack_Trans_Serno2();

	}

	/**
	 * 对报文中非空字段校验
	 * @return true:校验必须字段正常 false:校验必须字段异常
	 */
	public boolean checkIsEmpty() {
        if (super.isEmpty(this.Customer_Type)) {
            super.setMessage("该请求参数Customer_Type为空！");
            return false;
        }
		return true;
	}

	/**
	 * 对报文中规定最大长度的字段校验
	 * @return true:校验规定最大长度的字段正常 false:校验规定最大长度的字段异常
	 */
	public boolean checkOverBit() {
        if (super.isNotEmpty(this.Tx_Org_Num) && this.Tx_Org_Num.length() > 10) {
            super.setMessage("该请求参数Tx_Org_Num:[" + this.Tx_Org_Num + "]超过规定最大长度（10位）！");
            return false;
        }
        if (super.isNotEmpty(this.Tx_Teller_Num) && this.Tx_Teller_Num.length() > 8) {
            super.setMessage("该请求参数Tx_Teller_Num:[" + this.Tx_Teller_Num + "]超过规定最大长度（8位）！");
            return false;
        }
        if (super.isNotEmpty(this.Tx_Teller_Name) && this.Tx_Teller_Name.length() > 50) {
            super.setMessage("该请求参数Tx_Teller_Name:[" + this.Tx_Teller_Name + "]超过规定最大长度（50位）！");
            return false;
        }
        if (super.isNotEmpty(this.Check_Teller_Num) && this.Check_Teller_Num.length() > 8) {
            super.setMessage("该请求参数Check_Teller_Num:[" + this.Check_Teller_Num + "]超过规定最大长度（8位）！");
            return false;
        }
        if (super.isNotEmpty(this.Empower_Teller_Num) && this.Empower_Teller_Num.length() > 8) {
            super.setMessage("该请求参数Empower_Teller_Num:[" + this.Empower_Teller_Num + "]超过规定最大长度（8位）！");
            return false;
        }
        if (super.isNotEmpty(this.Customer_Type) && this.Customer_Type.length() > 1) {
            super.setMessage("该请求参数Customer_Type:[" + this.Customer_Type + "]超过规定最大长度（1位）！");
            return false;
        }
        if (super.isNotEmpty(this.Tx_Ip_Addr) && this.Tx_Ip_Addr.length() > 40) {
            super.setMessage("该请求参数Tx_Ip_Addr:[" + this.Tx_Ip_Addr + "]超过规定最大长度（40位）！");
            return false;
        }
        if (super.isNotEmpty(this.Tx_Mac_Addr) && this.Tx_Mac_Addr.length() > 20) {
            super.setMessage("该请求参数Tx_Mac_Addr:[" + this.Tx_Mac_Addr + "]超过规定最大长度（20位）！");
            return false;
        }
        if (super.isNotEmpty(this.Imei) && this.Imei.length() > 20) {
            super.setMessage("该请求参数Imei:[" + this.Imei + "]超过规定最大长度（20位）！");
            return false;
        }
        if (super.isNotEmpty(this.Uuid) && this.Uuid.length() > 32) {
            super.setMessage("该请求参数Uuid:[" + this.Uuid + "]超过规定最大长度（32位）！");
            return false;
        }
        if (super.isNotEmpty(this.DouRec_Trans_Serno) && this.DouRec_Trans_Serno.length() > 50) {
            super.setMessage("该请求参数DouRec_Trans_Serno:[" + this.DouRec_Trans_Serno + "]超过规定最大长度（50位）！");
            return false;
        }
        if (super.isNotEmpty(this.DouRec_Trans_Model) && this.DouRec_Trans_Model.length() > 80) {
            super.setMessage("该请求参数DouRec_Trans_Model:[" + this.DouRec_Trans_Model + "]超过规定最大长度（80位）！");
            return false;
        }
        if (super.isNotEmpty(this.DouRec_Trans_Time) && this.DouRec_Trans_Time.length() > 8) {
            super.setMessage("该请求参数DouRec_Trans_Time:[" + this.DouRec_Trans_Time + "]超过规定最大长度（8位）！");
            return false;
        }
        if (super.isNotEmpty(this.TracBack_Trans_Serno) && this.TracBack_Trans_Serno.length() > 50) {
            super.setMessage("该请求参数TracBack_Trans_Serno:[" + this.TracBack_Trans_Serno + "]超过规定最大长度（50位）！");
            return false;
        }
        if (super.isNotEmpty(this.TracBack_Trans_Serno2) && this.TracBack_Trans_Serno2.length() > 50) {
            super.setMessage("该请求参数TracBack_Trans_Serno2:[" + this.TracBack_Trans_Serno2 + "]超过规定最大长度（50位）！");
            return false;
        }
		return true;
	}

}
