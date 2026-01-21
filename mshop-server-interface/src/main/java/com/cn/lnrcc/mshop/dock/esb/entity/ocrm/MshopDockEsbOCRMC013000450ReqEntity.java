package com.cn.lnrcc.mshop.dock.esb.entity.ocrm;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/**
 * @金信微金融--对接层--ESB代理--客户关系管理系统（旧）--通用客户信息查询--通过客户号查询OCRM系统客户信息--请求--实体
 * @author 包洪利
 * @version LNRCC-新一代核心项目群-ESB项目-场景服务定义-C013000450-通过客户号查询OCRM系统客户信息V1.0.xlsx
 */
public class MshopDockEsbOCRMC013000450ReqEntity extends MshopDockEsbOCRMCommonReqEntity implements Serializable {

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
	public Map<String, Object> getMshopDockEsbOCRMC013000450ReqEntityMap() {

		Map<String, Object> mshopDockEsbOCRMC013000450ReqEntityMap = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbOCRMC013000450ReqEntityMapBody = new HashMap<String, Object>();
        Map<String, Object> mshopDockEsbOCRMC013000450ReqEntityMapAppHead = super.getMshopDockEsbOCRMCommonReqEntityMap();
        if (mshopDockEsbOCRMC013000450ReqEntityMapAppHead != null) {
            mshopDockEsbOCRMC013000450ReqEntityMapBody.put("AppHead", mshopDockEsbOCRMC013000450ReqEntityMapAppHead);
        }
        // 客户号
        mshopDockEsbOCRMC013000450ReqEntityMapBody.put("CustId", this.CustId);
        mshopDockEsbOCRMC013000450ReqEntityMap.put("Head", super.getMshopDockEsbCommonEntityMap());
        mshopDockEsbOCRMC013000450ReqEntityMap.put("Body", mshopDockEsbOCRMC013000450ReqEntityMapBody);
		return mshopDockEsbOCRMC013000450ReqEntityMap;

	}

	/**
	 * Map报文
	 */
	public void setMshopDockEsbOCRMC013000450ReqEntityMap(Map<String, Object> mshopDockEsbOCRMC013000450ReqEntityMap) {

        Map<String, Object> mshopDockEsbOCRMC013000450ReqEntityMapHead = (Map<String, Object>) mshopDockEsbOCRMC013000450ReqEntityMap.get("Head");
        Map<String, Object> mshopDockEsbOCRMC013000450ReqEntityMapBody = (Map<String, Object>) mshopDockEsbOCRMC013000450ReqEntityMap.get("Body");
        if (mshopDockEsbOCRMC013000450ReqEntityMapHead != null
        		&& !mshopDockEsbOCRMC013000450ReqEntityMapHead.isEmpty()
        		&& mshopDockEsbOCRMC013000450ReqEntityMapHead.size() > 0) {
            super.setMshopDockEsbCommonEntityMap(mshopDockEsbOCRMC013000450ReqEntityMapHead);
        }
        if (mshopDockEsbOCRMC013000450ReqEntityMapBody == null
        		|| mshopDockEsbOCRMC013000450ReqEntityMapBody.isEmpty()
        		|| mshopDockEsbOCRMC013000450ReqEntityMapBody.size() == 0) {
            return;
        }
        Map<String, Object> mshopDockEsbOCRMC013000450ReqEntityMapAppHead = (Map<String, Object>) mshopDockEsbOCRMC013000450ReqEntityMapBody.get("AppHead");
        if (mshopDockEsbOCRMC013000450ReqEntityMapAppHead != null) {
            super.setMshopDockEsbOCRMCommonReqEntityMap(mshopDockEsbOCRMC013000450ReqEntityMapAppHead);
        }
        // 客户号
        this.CustId = (String) mshopDockEsbOCRMC013000450ReqEntityMapBody.get("CustId");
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
