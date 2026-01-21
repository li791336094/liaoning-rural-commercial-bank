package com.cn.lnrcc.mshop.dock.esb.entity.crm;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/**
 * @金信微金融--对接层--ESB代理--客户关系管理系统--通用客户信息查询--通过客户号查询CRM系统客户信息--请求--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-C013000449-通过客户号查询CRM系统客户信息V1.0.xlsx
 */
public class MshopDockEsbCRMC013000449ReqEntity extends MshopDockEsbCRMCommonReqEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 客户号 */
    private String CustId = null;

	/**
	 * @return 客户号
	 */
	public String getCustId() {
		return this.CustId;
	}

	/**
	 * @param 客户号
	 */
	public void setCustId(String CustId) {
		this.CustId = CustId;
	}

	/**
	 * 返回Map报文格式
	 */
	public Map<String, Object> getMshopDockEsbCRMC013000449ReqEntityMap() {

		Map<String, Object> mshopDockEsbCRMC013000449ReqEntityMap = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbCRMC013000449ReqEntityMapBody = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbCRMC013000449ReqEntityMapAppHead = super.getMshopDockEsbCRMCommonReqEntityMap();
        if (mshopDockEsbCRMC013000449ReqEntityMapAppHead != null) {
            mshopDockEsbCRMC013000449ReqEntityMapBody.put("AppHead", mshopDockEsbCRMC013000449ReqEntityMapAppHead);
        }
        // 客户号
        mshopDockEsbCRMC013000449ReqEntityMapBody.put("CustId", this.CustId);
        mshopDockEsbCRMC013000449ReqEntityMap.put("Head", super.getMshopDockEsbCommonEntityMap());
        mshopDockEsbCRMC013000449ReqEntityMap.put("Body", mshopDockEsbCRMC013000449ReqEntityMapBody);
		return mshopDockEsbCRMC013000449ReqEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbCRMC013000449ReqEntityMap(Map<String, Object> mshopDockEsbCRMC013000449ReqEntityMap) {

        Map<String, Object> mshopDockEsbCRMC013000449ReqEntityMapHead = (Map<String, Object>) mshopDockEsbCRMC013000449ReqEntityMap.get("Head");
        Map<String, Object> mshopDockEsbCRMC013000449ReqEntityMapBody = (Map<String, Object>) mshopDockEsbCRMC013000449ReqEntityMap.get("Body");
        if (mshopDockEsbCRMC013000449ReqEntityMapHead != null
        		&& !mshopDockEsbCRMC013000449ReqEntityMapHead.isEmpty()
        		&& mshopDockEsbCRMC013000449ReqEntityMapHead.size() > 0) {
            super.setMshopDockEsbCommonEntityMap(mshopDockEsbCRMC013000449ReqEntityMapHead);
        }
        if (mshopDockEsbCRMC013000449ReqEntityMapBody == null
        		|| mshopDockEsbCRMC013000449ReqEntityMapBody.isEmpty()
        		|| mshopDockEsbCRMC013000449ReqEntityMapBody.size() == 0) {
            return;
        }
        Map<String, Object> mshopDockEsbCRMC013000449ReqEntityMapAppHead = (Map<String, Object>) mshopDockEsbCRMC013000449ReqEntityMapBody.get("AppHead");
        if (mshopDockEsbCRMC013000449ReqEntityMapAppHead != null) {
            super.setMshopDockEsbCRMCommonReqEntityMap(mshopDockEsbCRMC013000449ReqEntityMapAppHead);
        }
        // 客户号
        this.CustId = (String) mshopDockEsbCRMC013000449ReqEntityMapBody.get("CustId");
	}

	/**
	 * 对报文中非空字段校验
	 * @return true:校验必须字段正常 false:校验必须字段异常
	 */
	public boolean checkIsEmpty() {
        if (super.isEmpty(this.CustId)) {
            super.setMessage("该请求参数CustId为空！");
            return false;
        }
		return true;
	}

	/**
	 * 对报文中规定最大长度的字段校验
	 * @return true:校验规定最大长度的字段正常 false:校验规定最大长度的字段异常
	 */
	public boolean checkOverBit() {
        if (super.isNotEmpty(this.CustId) && this.CustId.length() > 32) {
            super.setMessage("该请求参数CustId:[" + this.CustId + "]超过规定最大长度（32位）！");
            return false;
        }
		return true;
	}

}
