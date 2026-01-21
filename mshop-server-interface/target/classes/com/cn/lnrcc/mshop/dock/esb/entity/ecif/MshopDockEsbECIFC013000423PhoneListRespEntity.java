package com.cn.lnrcc.mshop.dock.esb.entity.ecif;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import com.cn.lnrcc.framework.entity.BaseEntity;

/**
 * @金信微金融--对接层--ESB代理--企业级客户信息管理系统--通用客户信息查询--预留手机号使用个数查询--循环体--应答--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-C013000423-预留手机号使用个数查询V1.0.xlsx
 */
public class MshopDockEsbECIFC013000423PhoneListRespEntity extends BaseEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 客户编号 */
    private String CustId = null;

    /** 核查手机号 */
    private String Phne = null;

	/**
	 * @return 客户编号
	 */
	public String getCustId() {
		return this.CustId;
	}

	/**
	 * @param 客户编号
	 */
	public void setCustId(String CustId) {
		this.CustId = CustId;
	}

	/**
	 * @return 核查手机号
	 */
	public String getPhne() {
		return this.Phne;
	}

	/**
	 * @param 核查手机号
	 */
	public void setPhne(String Phne) {
		this.Phne = Phne;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbECIFC013000423PhoneListRespEntityMap() {

		Map<String, Object> mshopDockEsbECIFC013000423PhoneListRespEntityMap = new HashMap<String, Object>();
        // 客户编号
        if (super.isNotEmpty(this.CustId)) {
            mshopDockEsbECIFC013000423PhoneListRespEntityMap.put("CustId", this.CustId);
        }
        // 核查手机号
        if (super.isNotEmpty(this.Phne)) {
            mshopDockEsbECIFC013000423PhoneListRespEntityMap.put("Phne", this.Phne);
        }
		return mshopDockEsbECIFC013000423PhoneListRespEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbECIFC013000423PhoneListRespEntityMap(Map<String, Object> mshopDockEsbECIFC013000423PhoneListRespEntityMap) {

        // 客户编号
        if (super.isNotEmpty(mshopDockEsbECIFC013000423PhoneListRespEntityMap.get("CustId"))) {
            this.CustId = (String) mshopDockEsbECIFC013000423PhoneListRespEntityMap.get("CustId");
        }

        // 核查手机号
        if (super.isNotEmpty(mshopDockEsbECIFC013000423PhoneListRespEntityMap.get("Phne"))) {
            this.Phne = (String) mshopDockEsbECIFC013000423PhoneListRespEntityMap.get("Phne");
        }

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbECIFC013000423PhoneListRespEntity(MshopDockEsbECIFC013000423PhoneListRespEntity mshopDockEsbECIFC013000423PhoneListRespEntity) {

        // 客户编号
        this.CustId = mshopDockEsbECIFC013000423PhoneListRespEntity.getCustId();

        // 核查手机号
        this.Phne = mshopDockEsbECIFC013000423PhoneListRespEntity.getPhne();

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
        if (super.isNotEmpty(this.CustId) && this.CustId.length() > 60) {
            super.setMessage("该请求参数CustId:[" + this.CustId + "]超过规定最大长度（60位）！");
            return false;
        }
        if (super.isNotEmpty(this.Phne) && this.Phne.length() > 40) {
            super.setMessage("该请求参数Phne:[" + this.Phne + "]超过规定最大长度（40位）！");
            return false;
        }
		return true;
	}

}
