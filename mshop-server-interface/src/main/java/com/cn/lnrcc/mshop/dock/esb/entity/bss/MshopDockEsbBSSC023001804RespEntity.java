package com.cn.lnrcc.mshop.dock.esb.entity.bss;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/**
 * @金信微金融--对接层--ESB代理--智能厅堂系统--机构信息查询--各业务类型预约提前时间查询--应答--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-C023001804-各业务类型预约提前时间查询V1.0.xlsx
 */
public class MshopDockEsbBSSC023001804RespEntity extends MshopDockEsbBSSCommonRespEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 当日预约排队必须提前时间（分） */
    private String RESERVEMINITIME = null;

    /** 大额现金预约填单必须提前时间（分） */
    private String LARGELIMITREVE = null;

    /** 个人开户预约填单必须提前时间（分） */
    private String PERSONALACCTREVE = null;

    /** 对公开户预约填单必须提前时间（分） */
    private String COMPANYACCTREVE = null;

	/**
	 * @return 当日预约排队必须提前时间（分）
	 */
	public String getRESERVEMINITIME() {
		return this.RESERVEMINITIME;
	}

	/**
	 * @param 当日预约排队必须提前时间（分）
	 */
	public void setRESERVEMINITIME(String RESERVEMINITIME) {
		this.RESERVEMINITIME = RESERVEMINITIME;
	}

	/**
	 * @return 大额现金预约填单必须提前时间（分）
	 */
	public String getLARGELIMITREVE() {
		return this.LARGELIMITREVE;
	}

	/**
	 * @param 大额现金预约填单必须提前时间（分）
	 */
	public void setLARGELIMITREVE(String LARGELIMITREVE) {
		this.LARGELIMITREVE = LARGELIMITREVE;
	}

	/**
	 * @return 个人开户预约填单必须提前时间（分）
	 */
	public String getPERSONALACCTREVE() {
		return this.PERSONALACCTREVE;
	}

	/**
	 * @param 个人开户预约填单必须提前时间（分）
	 */
	public void setPERSONALACCTREVE(String PERSONALACCTREVE) {
		this.PERSONALACCTREVE = PERSONALACCTREVE;
	}

	/**
	 * @return 对公开户预约填单必须提前时间（分）
	 */
	public String getCOMPANYACCTREVE() {
		return this.COMPANYACCTREVE;
	}

	/**
	 * @param 对公开户预约填单必须提前时间（分）
	 */
	public void setCOMPANYACCTREVE(String COMPANYACCTREVE) {
		this.COMPANYACCTREVE = COMPANYACCTREVE;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbBSSC023001804RespEntityMap() {

		Map<String, Object> mshopDockEsbBSSC023001804RespEntityMap = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbBSSC023001804RespEntityMapBody = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbBSSC023001804RespEntityMapAppHead = super.getMshopDockEsbBSSCommonRespEntityMap();
        if (mshopDockEsbBSSC023001804RespEntityMapAppHead != null) {
            mshopDockEsbBSSC023001804RespEntityMapBody.put("AppHead", mshopDockEsbBSSC023001804RespEntityMapAppHead);
        }
        // 当日预约排队必须提前时间（分）
        if (super.isNotEmpty(this.RESERVEMINITIME)) {
            mshopDockEsbBSSC023001804RespEntityMapBody.put("RESERVEMINITIME", this.RESERVEMINITIME);
        }
        // 大额现金预约填单必须提前时间（分）
        if (super.isNotEmpty(this.LARGELIMITREVE)) {
            mshopDockEsbBSSC023001804RespEntityMapBody.put("LARGELIMITREVE", this.LARGELIMITREVE);
        }
        // 个人开户预约填单必须提前时间（分）
        if (super.isNotEmpty(this.PERSONALACCTREVE)) {
            mshopDockEsbBSSC023001804RespEntityMapBody.put("PERSONALACCTREVE", this.PERSONALACCTREVE);
        }
        // 对公开户预约填单必须提前时间（分）
        if (super.isNotEmpty(this.COMPANYACCTREVE)) {
            mshopDockEsbBSSC023001804RespEntityMapBody.put("COMPANYACCTREVE", this.COMPANYACCTREVE);
        }
        mshopDockEsbBSSC023001804RespEntityMap.put("Head", super.getMshopDockEsbCommonEntityMap());
        mshopDockEsbBSSC023001804RespEntityMap.put("Body", mshopDockEsbBSSC023001804RespEntityMapBody);
		return mshopDockEsbBSSC023001804RespEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbBSSC023001804RespEntityMap(Map<String, Object> mshopDockEsbBSSC023001804RespEntityMap) {

        Map<String, Object> mshopDockEsbBSSC023001804RespEntityMapHead = (Map<String, Object>) mshopDockEsbBSSC023001804RespEntityMap.get("Head");
        Map<String, Object> mshopDockEsbBSSC023001804RespEntityMapBody = (Map<String, Object>) mshopDockEsbBSSC023001804RespEntityMap.get("Body");
        if (mshopDockEsbBSSC023001804RespEntityMapHead != null
        		&& !mshopDockEsbBSSC023001804RespEntityMapHead.isEmpty()
        		&& mshopDockEsbBSSC023001804RespEntityMapHead.size() > 0) {
            super.setMshopDockEsbCommonEntityMap(mshopDockEsbBSSC023001804RespEntityMapHead);
        }
        if (mshopDockEsbBSSC023001804RespEntityMapBody == null
        		|| mshopDockEsbBSSC023001804RespEntityMapBody.isEmpty()
        		|| mshopDockEsbBSSC023001804RespEntityMapBody.size() == 0) {
            return;
        }
        Map<String, Object> mshopDockEsbBSSC023001804RespEntityMapAppHead = (Map<String, Object>) mshopDockEsbBSSC023001804RespEntityMapBody.get("AppHead");
        if (mshopDockEsbBSSC023001804RespEntityMapAppHead != null) {
            super.setMshopDockEsbBSSCommonRespEntityMap(mshopDockEsbBSSC023001804RespEntityMapAppHead);
        }
        // 当日预约排队必须提前时间（分）
        if (super.isNotEmpty(mshopDockEsbBSSC023001804RespEntityMapBody.get("RESERVEMINITIME"))) {
            this.RESERVEMINITIME = (String) mshopDockEsbBSSC023001804RespEntityMapBody.get("RESERVEMINITIME");
        }

        // 大额现金预约填单必须提前时间（分）
        if (super.isNotEmpty(mshopDockEsbBSSC023001804RespEntityMapBody.get("LARGELIMITREVE"))) {
            this.LARGELIMITREVE = (String) mshopDockEsbBSSC023001804RespEntityMapBody.get("LARGELIMITREVE");
        }

        // 个人开户预约填单必须提前时间（分）
        if (super.isNotEmpty(mshopDockEsbBSSC023001804RespEntityMapBody.get("PERSONALACCTREVE"))) {
            this.PERSONALACCTREVE = (String) mshopDockEsbBSSC023001804RespEntityMapBody.get("PERSONALACCTREVE");
        }

        // 对公开户预约填单必须提前时间（分）
        if (super.isNotEmpty(mshopDockEsbBSSC023001804RespEntityMapBody.get("COMPANYACCTREVE"))) {
            this.COMPANYACCTREVE = (String) mshopDockEsbBSSC023001804RespEntityMapBody.get("COMPANYACCTREVE");
        }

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
        if (super.isNotEmpty(this.RESERVEMINITIME) && this.RESERVEMINITIME.length() > 12) {
            super.setMessage("该请求参数RESERVEMINITIME:[" + this.RESERVEMINITIME + "]超过规定最大长度（12位）！");
            return false;
        }
        if (super.isNotEmpty(this.LARGELIMITREVE) && this.LARGELIMITREVE.length() > 12) {
            super.setMessage("该请求参数LARGELIMITREVE:[" + this.LARGELIMITREVE + "]超过规定最大长度（12位）！");
            return false;
        }
        if (super.isNotEmpty(this.PERSONALACCTREVE) && this.PERSONALACCTREVE.length() > 12) {
            super.setMessage("该请求参数PERSONALACCTREVE:[" + this.PERSONALACCTREVE + "]超过规定最大长度（12位）！");
            return false;
        }
        if (super.isNotEmpty(this.COMPANYACCTREVE) && this.COMPANYACCTREVE.length() > 12) {
            super.setMessage("该请求参数COMPANYACCTREVE:[" + this.COMPANYACCTREVE + "]超过规定最大长度（12位）！");
            return false;
        }
		return true;
	}

}
